package io.teaql.examples.orderedit;

import io.teaql.core.BaseEntity;
import io.teaql.core.FieldLayout;
import io.teaql.core.checker.JsonFieldNamingProfile;
import io.teaql.core.meta.EntityDescriptor;
import io.teaql.core.meta.SimpleEntityMetaFactory;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class OrderItem extends BaseEntity {
    private Integer quantity;

    public int getQuantity() {
        return quantity;
    }

    public void changeQuantity(Integer value) {
        if (value == null || value <= 0) throw new IllegalArgumentException("Quantity must be positive");
        quantity = value;
    }

    @Override
    public Object __internalGet(String name) {
        return "quantity".equals(name) ? quantity : super.__internalGet(name);
    }

    @Override
    public void __internalSet(String name, Object value) {
        if ("quantity".equals(name)) {
            markPropertyLoaded(name);
            quantity = (Integer) value;
        } else {
            super.__internalSet(name, value);
        }
    }

    static SimpleEntityMetaFactory metadata() {
        FieldLayout.installGenerated(FieldLayout.generated(
                OrderItem.class, "order-line-v1", Map.of("id", 0, "version", 1, "quantity", 2),
                Map.of("id", List.of("id", "id"), "version", List.of("version", "version"),
                        "quantity", List.of("quantity", "quantity")),
                Set.of(), JsonFieldNamingProfile.CAMEL_CASE, Map.of()));
        var type = new EntityDescriptor();
        type.setType("OrderItem");
        type.setTargetType(OrderItem.class);
        type.withEntitySupplier(OrderItem::new);
        type.addSimpleProperty("id", Long.class);
        type.addSimpleProperty("version", Long.class);
        type.addSimpleProperty("quantity", Integer.class);
        var model = new SimpleEntityMetaFactory();
        model.register(type);
        return model;
    }
}
