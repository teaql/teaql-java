package io.teaql.core.meta;

import org.junit.Test;
import static org.junit.Assert.*;

public class CommittedModelNamesTest {
    private static EntityDescriptor descriptor(String javaType, String ksmlName) {
        EntityDescriptor descriptor = new EntityDescriptor();
        descriptor.setType(javaType);
        descriptor.with(CommittedModelNames.ENTITY_NAME_ATTRIBUTE, ksmlName);
        return descriptor;
    }

    @Test public void usesExactGeneratorIdentityInsteadOfGuessingFromClassOrTable() {
        EntityDescriptor descriptor = descriptor("URLAccountV2", "url_account_v_2");
        descriptor.with("table", "renamed_physical_table");
        assertEquals("url_account_v_2", CommittedModelNames.entity(descriptor));
        SimpleEntityMetaFactory metadata = new SimpleEntityMetaFactory();
        metadata.register(descriptor);
        assertSame(descriptor, CommittedModelNames.index(metadata).get("url_account_v_2"));
        assertFalse(CommittedModelNames.index(metadata).containsKey("URLAccountV2"));
        assertFalse(CommittedModelNames.index(metadata).containsKey("renamed_physical_table"));
    }

    @Test public void oldMetadataKeepsItsPriorIdentityWithoutAnInventedMapping() {
        EntityDescriptor descriptor = new EntityDescriptor();
        descriptor.setType("LegacyOrder");
        assertEquals("LegacyOrder", CommittedModelNames.entity(descriptor));
    }

    @Test public void rejectsBlankDeclaredIdentityRatherThanFallingBackToJavaName() {
        for (String invalid : new String[] {"", " ", null}) {
            try { CommittedModelNames.entity(descriptor("Order", invalid)); fail("identity must fail closed"); }
            catch (IllegalArgumentException expected) { assertNotNull(expected.getMessage()); }
        }
    }

    @Test public void rejectsCollisionsIncludingOldAndNewMetadata() {
        SimpleEntityMetaFactory metadata = new SimpleEntityMetaFactory();
        metadata.register(descriptor("CustomerOrder", "customer_order"));
        EntityDescriptor old = new EntityDescriptor(); old.setType("customer_order"); metadata.register(old);
        try { CommittedModelNames.index(metadata); fail("ambiguous model must fail closed"); }
        catch (IllegalArgumentException expected) { assertNotNull(expected.getMessage()); }
    }
}
