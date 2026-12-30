
package com.example.retailinsightservice.salesline;

import com.example.retailinsightservice.returncredit.ReturnCredit;
import com.example.retailinsightservice.salesorder.SalesOrder;
import com.example.retailinsightservice.stockitem.StockItem;
import io.teaql.core.Audited;
import io.teaql.core.BaseEntity;
import io.teaql.core.EntityStatus;
import io.teaql.core.FieldLayout;
import io.teaql.core.FrameworkInternal;
import io.teaql.core.RemoteInput;
import io.teaql.core.SmartList;
import io.teaql.core.checker.JsonFieldNamingProfile;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * [TEAQL AI WARNING]
 * TeaQL was explicitly designed to PREVENT AI hallucinations and random guessing.
 * DO NOT GUESS METHOD NAMES!
 * The methods listed below are the ONLY valid ways to interact with this entity.
 * If you encounter compilation errors (e.g., method not found), DO NOT guess another method name.
 * Read the method signatures in this file before proceeding.
 */
public class SalesLine extends BaseEntity implements RemoteInput {
    public static String INTERNAL_TYPE = "SalesLine";

    // Framework metadata: complete fixed layout, independent of SQL/projection order.
    public static final String __TEAQL_FIELD_LAYOUT_REVISION = "2cf7b87f485c4430094ed11972f08080bcf94cda0f58c1ac806a92493f24582e";
    public static final java.util.Map<String, Integer> __TEAQL_FIXED_FIELD_INDEXES =
        java.util.Map.ofEntries(java.util.Map.entry("id", 0), java.util.Map.entry("sales_order", 1), java.util.Map.entry("stock_item", 2), java.util.Map.entry("quantity", 3), java.util.Map.entry("unit_price_minor", 4), java.util.Map.entry("discount_minor", 5), java.util.Map.entry("line_amount_minor", 6), java.util.Map.entry("unit_cost_minor", 7), java.util.Map.entry("create_time", 8), java.util.Map.entry("update_time", 9), java.util.Map.entry("version", 10));
    public static final java.util.Map<String, java.util.List<String>> __TEAQL_FIXED_FIELD_MAPPINGS =
        java.util.Map.ofEntries(java.util.Map.entry("id", java.util.List.of("id", "id")), java.util.Map.entry("sales_order", java.util.List.of("salesOrder", "sales_order")), java.util.Map.entry("stock_item", java.util.List.of("stockItem", "stock_item")), java.util.Map.entry("quantity", java.util.List.of("quantity", "quantity")), java.util.Map.entry("unit_price_minor", java.util.List.of("unitPriceMinor", "unit_price_minor")), java.util.Map.entry("discount_minor", java.util.List.of("discountMinor", "discount_minor")), java.util.Map.entry("line_amount_minor", java.util.List.of("lineAmountMinor", "line_amount_minor")), java.util.Map.entry("unit_cost_minor", java.util.List.of("unitCostMinor", "unit_cost_minor")), java.util.Map.entry("create_time", java.util.List.of("createTime", "create_time")), java.util.Map.entry("update_time", java.util.List.of("updateTime", "update_time")), java.util.Map.entry("version", java.util.List.of("version", "version")));
    public static final java.util.Set<String> __TEAQL_FIXED_RELATION_NAMES = java.util.Set.of(
        "return_credit_list");
    public static final FieldLayout __TEAQL_FIELD_LAYOUT =
        FieldLayout.installGenerated(FieldLayout.generated(
            SalesLine.class, __TEAQL_FIELD_LAYOUT_REVISION,
            __TEAQL_FIXED_FIELD_INDEXES, __TEAQL_FIXED_FIELD_MAPPINGS, __TEAQL_FIXED_RELATION_NAMES,
            JsonFieldNamingProfile.fromModelValue("camelCase")));


    public static final String SALES_ORDER_PROPERTY = "sales_order";
    public static final String STOCK_ITEM_PROPERTY = "stock_item";
    public static final String QUANTITY_PROPERTY = "quantity";
    public static final String UNIT_PRICE_MINOR_PROPERTY = "unit_price_minor";
    public static final String DISCOUNT_MINOR_PROPERTY = "discount_minor";
    public static final String LINE_AMOUNT_MINOR_PROPERTY = "line_amount_minor";
    public static final String UNIT_COST_MINOR_PROPERTY = "unit_cost_minor";
    public static final String CREATE_TIME_PROPERTY = "create_time";
    public static final String UPDATE_TIME_PROPERTY = "update_time";
    public static final String RETURN_CREDIT_LIST_PROPERTY = "return_credit_list";
    private SalesOrder salesOrder;

    private StockItem stockItem;

    private Integer quantity;

    private Integer unitPriceMinor;

    private Integer discountMinor;

    private Integer lineAmountMinor;

    private Integer unitCostMinor;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    private SmartList<ReturnCredit> returnCreditList;

    public SalesOrder getSalesOrder(){
        return this.salesOrder;
    }

    public StockItem getStockItem(){
        return this.stockItem;
    }

    public Integer getQuantity(){
        return this.quantity;
    }

    public Integer getUnitPriceMinor(){
        return this.unitPriceMinor;
    }

    public Integer getDiscountMinor(){
        return this.discountMinor;
    }

    public Integer getLineAmountMinor(){
        return this.lineAmountMinor;
    }

    public Integer getUnitCostMinor(){
        return this.unitCostMinor;
    }

    public LocalDateTime getCreateTime(){
        return this.createTime;
    }

    public LocalDateTime getUpdateTime(){
        return this.updateTime;
    }

    public SmartList<ReturnCredit> getReturnCreditList(){
        return this.returnCreditList == null ? SmartList.unloaded() : this.returnCreditList;
    }
    public SalesLine updateSalesOrder(SalesOrder salesOrder){
        if(isPropertyLoaded(SALES_ORDER_PROPERTY) && Objects.equals(this.salesOrder, salesOrder)){
            return this;
        }
        handleUpdate(SALES_ORDER_PROPERTY, getSalesOrder(), salesOrder);
        this.salesOrder = salesOrder;
        return this;
    }

    public SalesLine updateStockItem(StockItem stockItem){
        if(isPropertyLoaded(STOCK_ITEM_PROPERTY) && Objects.equals(this.stockItem, stockItem)){
            return this;
        }
        handleUpdate(STOCK_ITEM_PROPERTY, getStockItem(), stockItem);
        this.stockItem = stockItem;
        return this;
    }

    public SalesLine updateQuantity(Integer quantity){
        if(isPropertyLoaded(QUANTITY_PROPERTY) && Objects.equals(this.quantity, quantity)){
            return this;
        }
        handleUpdate(QUANTITY_PROPERTY, getQuantity(), quantity);
        this.quantity = quantity;
        return this;
    }

    public SalesLine updateUnitPriceMinor(Integer unitPriceMinor){
        if(isPropertyLoaded(UNIT_PRICE_MINOR_PROPERTY) && Objects.equals(this.unitPriceMinor, unitPriceMinor)){
            return this;
        }
        handleUpdate(UNIT_PRICE_MINOR_PROPERTY, getUnitPriceMinor(), unitPriceMinor);
        this.unitPriceMinor = unitPriceMinor;
        return this;
    }

    public SalesLine updateDiscountMinor(Integer discountMinor){
        if(isPropertyLoaded(DISCOUNT_MINOR_PROPERTY) && Objects.equals(this.discountMinor, discountMinor)){
            return this;
        }
        handleUpdate(DISCOUNT_MINOR_PROPERTY, getDiscountMinor(), discountMinor);
        this.discountMinor = discountMinor;
        return this;
    }

    public SalesLine updateLineAmountMinor(Integer lineAmountMinor){
        if(isPropertyLoaded(LINE_AMOUNT_MINOR_PROPERTY) && Objects.equals(this.lineAmountMinor, lineAmountMinor)){
            return this;
        }
        handleUpdate(LINE_AMOUNT_MINOR_PROPERTY, getLineAmountMinor(), lineAmountMinor);
        this.lineAmountMinor = lineAmountMinor;
        return this;
    }

    public SalesLine updateUnitCostMinor(Integer unitCostMinor){
        if(isPropertyLoaded(UNIT_COST_MINOR_PROPERTY) && Objects.equals(this.unitCostMinor, unitCostMinor)){
            return this;
        }
        handleUpdate(UNIT_COST_MINOR_PROPERTY, getUnitCostMinor(), unitCostMinor);
        this.unitCostMinor = unitCostMinor;
        return this;
    }

    public SalesLine updateCreateTime(LocalDateTime createTime){
        if(isPropertyLoaded(CREATE_TIME_PROPERTY) && Objects.equals(this.createTime, createTime)){
            return this;
        }
        handleUpdate(CREATE_TIME_PROPERTY, getCreateTime(), createTime);
        this.createTime = createTime;
        return this;
    }

    public SalesLine updateUpdateTime(LocalDateTime updateTime){
        if(isPropertyLoaded(UPDATE_TIME_PROPERTY) && Objects.equals(this.updateTime, updateTime)){
            return this;
        }
        handleUpdate(UPDATE_TIME_PROPERTY, getUpdateTime(), updateTime);
        this.updateTime = updateTime;
        return this;
    }

    public SalesLine addReturnCredit(ReturnCredit returnCredit){
        if (returnCredit == null){
            return this;
        }

        if(null == this.returnCreditList){
            SmartList<ReturnCredit> teaqlUnloadedItems = SmartList.unloaded();
            this.returnCreditList = teaqlUnloadedItems.map(value -> value);
        }

        this.returnCreditList.add(returnCredit);
        returnCredit.updateSalesLine(this);
        return this;
    }

    public static SalesLine refer(Long id){
        SalesLine refer = new SalesLine();
        refer.__internalSet("id", id);
        refer.set$status(EntityStatus.REFER);
        return refer;
    }
    @Override
    public String typeName(){
        return INTERNAL_TYPE;
    }

    public SalesLine comment(String comment){
        this.setComment(comment);
        return this;
    }

    @Override
    @SuppressWarnings("unchecked")
    public Audited<SalesLine> auditAs(String action) {
        return new Audited<>(this, action);
    }

    // ===== Framework Internal: generated switch dispatch =====
    @Override
    @FrameworkInternal
    public void __internalSet(String property, Object value) {
        markPropertyLoaded(property);
        switch (property) {
            case SALES_ORDER_PROPERTY: this.salesOrder = (SalesOrder) value; break;

            case STOCK_ITEM_PROPERTY: this.stockItem = (StockItem) value; break;

            case QUANTITY_PROPERTY: this.quantity = (Integer) value; break;

            case UNIT_PRICE_MINOR_PROPERTY: this.unitPriceMinor = (Integer) value; break;

            case DISCOUNT_MINOR_PROPERTY: this.discountMinor = (Integer) value; break;

            case LINE_AMOUNT_MINOR_PROPERTY: this.lineAmountMinor = (Integer) value; break;

            case UNIT_COST_MINOR_PROPERTY: this.unitCostMinor = (Integer) value; break;

            case CREATE_TIME_PROPERTY: this.createTime = (LocalDateTime) value; break;

            case UPDATE_TIME_PROPERTY: this.updateTime = (LocalDateTime) value; break;

            case "return_credit_list": this.returnCreditList = (SmartList<ReturnCredit>) value; break;
            default: super.__internalSet(property, value);
        }
    }

    @Override
    @FrameworkInternal
    public Object __internalGet(String property) {
        switch (property) {
            case SALES_ORDER_PROPERTY: return this.salesOrder;
            case STOCK_ITEM_PROPERTY: return this.stockItem;
            case QUANTITY_PROPERTY: return this.quantity;
            case UNIT_PRICE_MINOR_PROPERTY: return this.unitPriceMinor;
            case DISCOUNT_MINOR_PROPERTY: return this.discountMinor;
            case LINE_AMOUNT_MINOR_PROPERTY: return this.lineAmountMinor;
            case UNIT_COST_MINOR_PROPERTY: return this.unitCostMinor;
            case CREATE_TIME_PROPERTY: return this.createTime;
            case UPDATE_TIME_PROPERTY: return this.updateTime;
            case "return_credit_list": return this.returnCreditList;
            default:
                // Presentation uses the installed Java member mapping; SQL and
                // hydration retain canonical names. These aliases only read.
                switch (property) {
                    case "salesOrder": return this.salesOrder;
                    case "stockItem": return this.stockItem;
                    case "quantity": return this.quantity;
                    case "unitPriceMinor": return this.unitPriceMinor;
                    case "discountMinor": return this.discountMinor;
                    case "lineAmountMinor": return this.lineAmountMinor;
                    case "unitCostMinor": return this.unitCostMinor;
                    case "createTime": return this.createTime;
                    case "updateTime": return this.updateTime;
                    default: return super.__internalGet(property);
                }
        }
    }

}