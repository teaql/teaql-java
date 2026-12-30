
package com.example.retailinsightservice.stockitem;

import com.example.retailinsightservice.productcategory.ProductCategory;
import com.example.retailinsightservice.salesline.SalesLine;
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
public class StockItem extends BaseEntity implements RemoteInput {
    public static String INTERNAL_TYPE = "StockItem";

    // Framework metadata: complete fixed layout, independent of SQL/projection order.
    public static final String __TEAQL_FIELD_LAYOUT_REVISION = "d0ed64744d2d13524c6166abfa9b1dc0c5f9d9599201a44110953078e917f88a";
    public static final java.util.Map<String, Integer> __TEAQL_FIXED_FIELD_INDEXES =
        java.util.Map.ofEntries(java.util.Map.entry("id", 0), java.util.Map.entry("product_category", 1), java.util.Map.entry("sku_code", 2), java.util.Map.entry("name", 3), java.util.Map.entry("create_time", 4), java.util.Map.entry("update_time", 5), java.util.Map.entry("version", 6));
    public static final java.util.Map<String, java.util.List<String>> __TEAQL_FIXED_FIELD_MAPPINGS =
        java.util.Map.ofEntries(java.util.Map.entry("id", java.util.List.of("id", "id")), java.util.Map.entry("product_category", java.util.List.of("productCategory", "product_category")), java.util.Map.entry("sku_code", java.util.List.of("skuCode", "sku_code")), java.util.Map.entry("name", java.util.List.of("name", "name")), java.util.Map.entry("create_time", java.util.List.of("createTime", "create_time")), java.util.Map.entry("update_time", java.util.List.of("updateTime", "update_time")), java.util.Map.entry("version", java.util.List.of("version", "version")));
    public static final java.util.Set<String> __TEAQL_FIXED_RELATION_NAMES = java.util.Set.of(
        "sales_line_list");
    public static final FieldLayout __TEAQL_FIELD_LAYOUT =
        FieldLayout.installGenerated(FieldLayout.generated(
            StockItem.class, __TEAQL_FIELD_LAYOUT_REVISION,
            __TEAQL_FIXED_FIELD_INDEXES, __TEAQL_FIXED_FIELD_MAPPINGS, __TEAQL_FIXED_RELATION_NAMES,
            JsonFieldNamingProfile.fromModelValue("camelCase")));


    public static final String PRODUCT_CATEGORY_PROPERTY = "product_category";
    public static final String SKU_CODE_PROPERTY = "sku_code";
    public static final String NAME_PROPERTY = "name";
    public static final String CREATE_TIME_PROPERTY = "create_time";
    public static final String UPDATE_TIME_PROPERTY = "update_time";
    public static final String SALES_LINE_LIST_PROPERTY = "sales_line_list";
    private ProductCategory productCategory;

    private String skuCode;

    private String name;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    private SmartList<SalesLine> salesLineList;

    public ProductCategory getProductCategory(){
        return this.productCategory;
    }

    public String getSkuCode(){
        return this.skuCode;
    }

    public String getName(){
        return this.name;
    }

    public LocalDateTime getCreateTime(){
        return this.createTime;
    }

    public LocalDateTime getUpdateTime(){
        return this.updateTime;
    }

    public SmartList<SalesLine> getSalesLineList(){
        return this.salesLineList == null ? SmartList.unloaded() : this.salesLineList;
    }
    public StockItem updateProductCategory(ProductCategory productCategory){
        if(isPropertyLoaded(PRODUCT_CATEGORY_PROPERTY) && Objects.equals(this.productCategory, productCategory)){
            return this;
        }
        handleUpdate(PRODUCT_CATEGORY_PROPERTY, getProductCategory(), productCategory);
        this.productCategory = productCategory;
        return this;
    }

    public StockItem updateSkuCode(String skuCode){
        skuCode = (skuCode == null ? null : skuCode.trim());
        if(isPropertyLoaded(SKU_CODE_PROPERTY) && Objects.equals(this.skuCode, skuCode)){
            return this;
        }
        handleUpdate(SKU_CODE_PROPERTY, getSkuCode(), skuCode);
        this.skuCode = skuCode;
        return this;
    }

    public StockItem updateName(String name){
        name = (name == null ? null : name.trim());
        if(isPropertyLoaded(NAME_PROPERTY) && Objects.equals(this.name, name)){
            return this;
        }
        handleUpdate(NAME_PROPERTY, getName(), name);
        this.name = name;
        return this;
    }

    public StockItem updateCreateTime(LocalDateTime createTime){
        if(isPropertyLoaded(CREATE_TIME_PROPERTY) && Objects.equals(this.createTime, createTime)){
            return this;
        }
        handleUpdate(CREATE_TIME_PROPERTY, getCreateTime(), createTime);
        this.createTime = createTime;
        return this;
    }

    public StockItem updateUpdateTime(LocalDateTime updateTime){
        if(isPropertyLoaded(UPDATE_TIME_PROPERTY) && Objects.equals(this.updateTime, updateTime)){
            return this;
        }
        handleUpdate(UPDATE_TIME_PROPERTY, getUpdateTime(), updateTime);
        this.updateTime = updateTime;
        return this;
    }

    public StockItem addSalesLine(SalesLine salesLine){
        if (salesLine == null){
            return this;
        }

        if(null == this.salesLineList){
            SmartList<SalesLine> teaqlUnloadedItems = SmartList.unloaded();
            this.salesLineList = teaqlUnloadedItems.map(value -> value);
        }

        this.salesLineList.add(salesLine);
        salesLine.updateStockItem(this);
        return this;
    }

    public static StockItem refer(Long id){
        StockItem refer = new StockItem();
        refer.__internalSet("id", id);
        refer.set$status(EntityStatus.REFER);
        return refer;
    }
    @Override
    public String typeName(){
        return INTERNAL_TYPE;
    }

    public StockItem comment(String comment){
        this.setComment(comment);
        return this;
    }

    @Override
    @SuppressWarnings("unchecked")
    public Audited<StockItem> auditAs(String action) {
        return new Audited<>(this, action);
    }

    // ===== Framework Internal: generated switch dispatch =====
    @Override
    @FrameworkInternal
    public void __internalSet(String property, Object value) {
        markPropertyLoaded(property);
        switch (property) {
            case PRODUCT_CATEGORY_PROPERTY: this.productCategory = (ProductCategory) value; break;

            case SKU_CODE_PROPERTY: this.skuCode = (value == null ? null : ((String)value).trim()); break;

            case NAME_PROPERTY: this.name = (value == null ? null : ((String)value).trim()); break;

            case CREATE_TIME_PROPERTY: this.createTime = (LocalDateTime) value; break;

            case UPDATE_TIME_PROPERTY: this.updateTime = (LocalDateTime) value; break;

            case "sales_line_list": this.salesLineList = (SmartList<SalesLine>) value; break;
            default: super.__internalSet(property, value);
        }
    }

    @Override
    @FrameworkInternal
    public Object __internalGet(String property) {
        switch (property) {
            case PRODUCT_CATEGORY_PROPERTY: return this.productCategory;
            case SKU_CODE_PROPERTY: return this.skuCode;
            case NAME_PROPERTY: return this.name;
            case CREATE_TIME_PROPERTY: return this.createTime;
            case UPDATE_TIME_PROPERTY: return this.updateTime;
            case "sales_line_list": return this.salesLineList;
            default:
                // Presentation uses the installed Java member mapping; SQL and
                // hydration retain canonical names. These aliases only read.
                switch (property) {
                    case "productCategory": return this.productCategory;
                    case "skuCode": return this.skuCode;
                    case "name": return this.name;
                    case "createTime": return this.createTime;
                    case "updateTime": return this.updateTime;
                    default: return super.__internalGet(property);
                }
        }
    }

}