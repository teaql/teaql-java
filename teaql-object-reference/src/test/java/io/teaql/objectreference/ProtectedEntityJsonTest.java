package io.teaql.objectreference;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectReader;
import io.teaql.core.BaseEntity;
import io.teaql.core.EntityStatus;
import io.teaql.core.FieldLayout;
import io.teaql.core.SmartList;
import io.teaql.core.UserContext;
import io.teaql.core.reference.ObjectReferenceCodec;
import io.teaql.core.reference.ObjectReferenceIdentity;
import io.teaql.core.checker.JsonFieldNamingProfile;
import io.teaql.core.meta.EntityDescriptor;
import io.teaql.core.meta.SimpleEntityMetaFactory;
import io.teaql.core.reference.ObjectReferenceException;
import io.teaql.jackson.ProtectedEntityJson;
import io.teaql.jackson.ReferenceInputMode;
import io.teaql.jackson.TeaQLModule;
import io.teaql.runtime.DefaultUserContext;
import io.teaql.runtime.TeaQLRuntime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.Test;
import static org.junit.Assert.*;

public class ProtectedEntityJsonTest {
    public static class Line extends BaseEntity implements ObjectReferenceIdentity {
        @Override public long id() { return getId(); }
        @Override public long version() { return getVersion(); }
        static final FieldLayout LAYOUT = FieldLayout.installGenerated(FieldLayout.generated(Line.class, "ref-v1",
                Map.of("id", 0, "version", 1, "amount", 2),
                Map.of("id", List.of("id", "id"), "version", List.of("version", "version"),
                        "amount", List.of("amount", "amount")),
                Set.of("parent", "line_list"), JsonFieldNamingProfile.CAMEL_CASE, Map.of("rowKey", "id")));
        Integer amount;
        Line parent;
        SmartList<Line> lines;

        @Override public void __internalSet(String field, Object value) {
            markPropertyLoaded(field);
            switch (field) {
                case "amount" -> amount = (Integer) value;
                case "parent" -> parent = (Line) value;
                case "line_list" -> lines = (SmartList<Line>) value;
                default -> super.__internalSet(field, value);
            }
        }

        @Override public Object __internalGet(String field) {
            return switch (field) {
                case "amount" -> amount;
                case "parent" -> parent;
                case "line_list" -> lines;
                default -> super.__internalGet(field);
            };
        }
    }

    public record Batch(List<Line> chosen, Map<String, Object> attributes) {}

    private final SimpleEntityMetaFactory metadata = new SimpleEntityMetaFactory();
    private final DefaultUserContext ctx;
    private final ObjectMapper mapper;
    private final JavaType lineType;

    public ProtectedEntityJsonTest() {
        assertTrue(Line.LAYOUT.isGenerated());
        var d = new EntityDescriptor();
        d.setType("OrderItem");
        d.setTargetType(Line.class);
        d.withEntitySupplier(Line::new);
        d.addSimpleProperty("id", Long.class);
        d.addSimpleProperty("version", Long.class);
        d.addSimpleProperty("amount", Integer.class);
        metadata.register(d);
        d.addObjectProperty(metadata, "parent", "OrderItem", "line_list", Line.class);
        ctx = new DefaultUserContext(TeaQLRuntime.builder().metadata(metadata).enableObjectReferences().build());
        mapper = new ObjectMapper().registerModule(new TeaQLModule(ctx));
        lineType = mapper.constructType(Line.class);
    }

    private ObjectReader existing() {
        return ProtectedEntityJson.reader(mapper, ctx, lineType, pos -> ReferenceInputMode.EXISTING_ONLY);
    }

    private Line nativeLine(long id, long version) throws Exception {
        return mapper.readValue("{\"id\":\"" + id + "\",\"version\":\"" + version + "\",\"amount\":2}", Line.class);
    }

    @Test public void typedDtoAndNestedListRoundTripKeepOrdinaryJsonAndInputModes() throws Exception {
        Line root = nativeLine(Long.MAX_VALUE, 7);
        Line child = nativeLine(29L, -3L);
        root.__internalSet("line_list", SmartList.takeOwnership(List.of(child, new Line())));
        Batch original = new Batch(List.of(root), Map.of("_secureDocRef", "ordinary", "id", 4));
        var batchType = mapper.constructType(Batch.class);
        String json = ProtectedEntityJson.writer(mapper, ctx, batchType).writeValueAsString(original);
        var tree = mapper.readTree(json);
        var issued = tree.at("/chosen/0");
        assertFalse(issued.has("id"));
        assertFalse(issued.has("version"));
        assertEquals(Long.MAX_VALUE, ctx.restoreObjectReference(issued.path("_secureDocRef").asText(), "order_item").id());
        assertEquals(mapper.createObjectNode(), issued.get("lineList").get(1));
        assertEquals("ordinary", tree.at("/attributes/_secureDocRef").asText());
        var locations = new ArrayList<String>();
        var reader = ProtectedEntityJson.reader(mapper, ctx, batchType, pos -> {
            locations.add(pos.instancePath());
            return pos.instancePath().endsWith("/1") ? ReferenceInputMode.CREATE_ONLY : ReferenceInputMode.EXISTING_ONLY;
        });
        Batch result = reader.readValue(json);
        assertEquals(List.of("/chosen/0", "/chosen/0/lineList/0", "/chosen/0/lineList/1"), locations);
        Line hydrated = result.chosen().get(0);
        assertEquals(root.getId(), hydrated.getId());
        assertEquals(root.getVersion(), hydrated.getVersion());
        assertFalse(hydrated.isPropertyLoaded("parent"));
        assertFalse(hydrated.__internalHasMutationLedger());
        assertEquals(EntityStatus.PERSISTED_DELETED, hydrated.lines.getData().get(0).get$status());
        assertTrue(hydrated.lines.getData().get(1).newItem());
        assertEquals(original.attributes(), result.attributes());
        assertTrue(mapper.readTree(mapper.writeValueAsString(root)).has("id"));
    }

    @Test public void listBindingsPreserveAbsentNullAndEmptyRelations() throws Exception {
        var type = mapper.getTypeFactory().constructCollectionType(List.class, Line.class);
        var reader = ProtectedEntityJson.reader(mapper, ctx, type, p -> ReferenceInputMode.CREATE_ONLY);
        List<Line> lines = reader.readValue("[{}, {\"parent\":null,\"lineList\":[]}]");
        assertFalse(lines.get(0).isPropertyLoaded("parent"));
        assertFalse(lines.get(0).isPropertyLoaded("line_list"));
        assertTrue(lines.get(1).isPropertyLoaded("parent"));
        assertNull(lines.get(1).parent);
        assertTrue(lines.get(1).isPropertyLoaded("line_list"));
        assertTrue(lines.get(1).lines.isEmpty());
        String returned = ProtectedEntityJson.writer(mapper, ctx, type).writeValueAsString(lines);
        assertEquals(mapper.readTree("[{}, {\"parent\":null,\"lineList\":[]}]"), mapper.readTree(returned));
    }

    @Test public void rejectIdentityCombinationsAliasesAndRepeatMembersIncludingNestedInputs() throws Exception {
        var reader = existing();
        String ref = ctx.protectObjectReference("order_item", ObjectReferenceIdentities.of(3, 4));
        Map<String, String> invalid = Map.of(
                "{\"id\":null}", "REFERENCE_RAW_IDENTITY",
                "{\"rowKey\":3}", "REFERENCE_RAW_IDENTITY",
                "{\"rowKey\":3,\"id\":3}", "REFERENCE_DUPLICATE_MEMBER",
                "{\"_secureDocRef\":\"" + ref + "\",\"version\":4}", "REFERENCE_RAW_IDENTITY",
                "{\"id\":3,\"id\":4}", "REFERENCE_DUPLICATE_MEMBER",
                "{\"_secureDocRef\":null}", "REFERENCE_INVALID",
                "{\"_secureDocRef\":\"bad\"}", "REFERENCE_INVALID",
                "{}", "REFERENCE_REQUIRED",
                "{\"_secureDocRef\":\"" + ref + "\",\"parent\":{\"_secureDocRef\":\"x\",\"_secureDocRef\":\"y\"}}",
                "REFERENCE_DUPLICATE_MEMBER");
        for (var entry : invalid.entrySet()) {
            var error = assertThrows(JsonMappingException.class, () -> reader.readValue(entry.getKey()));
            assertTrue(error.toString(), error.getMessage().contains(entry.getValue()));
            assertFalse(error.getMessage().contains(ref));
        }
        var onlyNew = ProtectedEntityJson.reader(mapper, ctx, lineType, pos -> ReferenceInputMode.CREATE_ONLY);
        assertTrue(assertThrows(JsonMappingException.class,
                () -> onlyNew.readValue("{\"_secureDocRef\":\"" + ref + "\"}")).getMessage().contains("REFERENCE_INPUT_MODE"));
    }

    @Test public void actionReceivesVerifiedVersionZeroAndInvalidTargetFails() throws Exception {
        String token = ctx.protectObjectReference("order_item", ObjectReferenceIdentities.of(2, 0));
        Line line = existing().readValue("{\"amount\":5,\"_secureDocRef\":\"" + token + "\"}");
        assertEquals(Long.valueOf(0), line.getVersion());
        assertFalse(line.newItem());
        assertEquals(5, (int) line.amount);
        String wrongType = ctx.protectObjectReference("invoice_item", ObjectReferenceIdentities.of(2, 0));
        assertTrue(assertThrows(JsonMappingException.class, () -> existing()
                .readValue("{\"_secureDocRef\":\"" + wrongType + "\"}")).getMessage().contains("REFERENCE_INVALID"));
    }

    @Test public void customCodecReceivesTheActualIdentityAndInvocationContextAcrossTheMapper() throws Exception {
        var line = nativeLine(19L, 5L);
        var calls = new ArrayList<UserContext>();
        var custom = new ObjectReferenceCodec() {
            @Override public String protect(UserContext context, String modelType, ObjectReferenceIdentity identity) {
                calls.add(context);
                assertEquals("order_item", modelType);
                assertSame(line, identity);
                return "custom-ref";
            }
            @Override public ObjectReferenceIdentity restore(UserContext context, String ref, String expectedType) {
                calls.add(context);
                assertEquals("custom-ref", ref);
                assertEquals("order_item", expectedType);
                return line;
            }
        };
        var runtime = TeaQLRuntime.builder().metadata(metadata).objectReferenceCodec(custom).build();
        var first = new DefaultUserContext(runtime);
        var second = new DefaultUserContext(runtime);
        String wire = ProtectedEntityJson.writer(mapper, first, lineType).writeValueAsString(line);
        Line restored = ProtectedEntityJson.reader(mapper, second, lineType, p -> ReferenceInputMode.EXISTING_ONLY)
                .readValue(wire);
        assertEquals(List.of(first, second), calls);
        assertEquals(line.getId(), restored.getId());
        assertEquals(line.getVersion(), restored.getVersion());
    }

    @Test public void bindingRejectsMappersThatReplacedTheModelSerializerOrReader() {
        var overrides = new com.fasterxml.jackson.databind.module.SimpleModule("override");
        overrides.addSerializer(Line.class, com.fasterxml.jackson.databind.ser.std.ToStringSerializer.instance);
        overrides.addDeserializer(Line.class, new com.fasterxml.jackson.databind.JsonDeserializer<Line>() {
            @Override public Line deserialize(com.fasterxml.jackson.core.JsonParser parser,
                    com.fasterxml.jackson.databind.DeserializationContext context) { return new Line(); }
        });
        var overridden = new ObjectMapper().registerModule(new TeaQLModule(ctx)).registerModule(overrides);
        assertThrows(ObjectReferenceException.class, () -> ProtectedEntityJson.writer(overridden, ctx, lineType));
        assertThrows(ObjectReferenceException.class, () -> ProtectedEntityJson.reader(overridden, ctx, lineType,
                p -> ReferenceInputMode.EXISTING_ONLY));
    }

    @Test public void onlyLoadedIdentitiesAreIssuedAndRawMapperBindingCannotBeUsed() throws Exception {
        var writer = ProtectedEntityJson.writer(mapper, ctx, lineType);
        Line newLine = new Line();
        newLine.__internalInitializeNewEntityId(999L);
        newLine.__internalSet("version", 0L);
        assertEquals("{}", writer.writeValueAsString(newLine));
        Line partial = nativeLine(8L, 2);
        Line stub = mapper.readValue("{\"id\":33}", Line.class);
        partial.__internalSet("parent", stub);
        assertEquals(mapper.createObjectNode(), mapper.readTree(writer.writeValueAsString(partial)).get("parent"));
        partial.addDynamicProperty("secureDocRef", "forbidden");
        assertTrue(assertThrows(JsonMappingException.class, () -> writer.writeValueAsString(partial))
                .getMessage().contains("REFERENCE_FIELD_COLLISION"));
        assertThrows(ObjectReferenceException.class, () -> ProtectedEntityJson.writer(new ObjectMapper(), ctx, lineType));
        var noCodec = new DefaultUserContext(TeaQLRuntime.builder().metadata(metadata).build());
        assertThrows(ObjectReferenceException.class, () -> ProtectedEntityJson.reader(mapper, noCodec, lineType,
                pos -> ReferenceInputMode.EXISTING_ONLY));
    }
}
