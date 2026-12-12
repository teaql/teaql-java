package io.teaql.examples.orderedit;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.teaql.jackson.ProtectedEntityJson;
import io.teaql.jackson.ReferenceInputMode;
import io.teaql.jackson.TeaQLModule;
import io.teaql.runtime.DefaultUserContext;
import io.teaql.runtime.TeaQLRuntime;
import java.util.Map;

public final class OrderLineEditor {
    public static void main(String[] args) throws Exception {
        if (args.length > 1) throw new IllegalArgumentException("Usage: OrderLineEditor [positive quantity]");
        int quantity = args.length == 0 ? 5 : Integer.parseInt(args[0]);
        if (quantity < 1) throw new IllegalArgumentException("Quantity must be positive");

        try (var runtime = TeaQLRuntime.builder().metadata(OrderItem.metadata()).enableObjectReferences().build()) {
            var context = new DefaultUserContext(runtime);
            var mapper = new ObjectMapper().registerModule(new TeaQLModule(context));
            var type = mapper.constructType(OrderItem.class);
            var writer = ProtectedEntityJson.writer(mapper, context, type);
            var reader = ProtectedEntityJson.reader(mapper, context, type, at -> ReferenceInputMode.EXISTING_ONLY);

            OrderItem initial = mapper.readValue("{\"id\":\"8172\",\"version\":\"3\",\"quantity\":2}", OrderItem.class);
            var orders = Map.of(initial.getId(), initial);
            String loaded = writer.writeValueAsString(orders.get(8172L));
            System.out.println("Loaded: " + loaded);

            // The editor only sees the protected response.
            var edit = (ObjectNode) mapper.readTree(loaded);
            edit.put("quantity", quantity);
            String submitted = mapper.writeValueAsString(edit);
            System.out.println("Submitted: " + submitted);

            OrderItem update = reader.readValue(submitted);
            OrderItem stored = orders.get(update.getId());
            if (stored == null) throw new IllegalStateException("Order line no longer exists");
            if (!stored.getVersion().equals(update.getVersion())) {
                throw new IllegalStateException("Order line has changed; reload before editing");
            }
            stored.changeQuantity(update.getQuantity());
            stored.updateVersion(stored.getVersion() + 1);
            System.out.println("Saved: " + writer.writeValueAsString(orders.get(update.getId())));
        }
    }
}
