
package com.example.retailinsightservice.productcategory;

import com.example.retailinsightservice.retailgroup.RetailGroup;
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
public class ProductCategory extends BaseEntity implements RemoteInput {
    public static String INTERNAL_TYPE = "ProductCategory";

    // Framework metadata: complete fixed layout, independent of SQL/projection order.
    public static final String __TEAQL_FIELD_LAYOUT_REVISION = "3a96934299f70e83dff22170d77b688a126c8cc43584a9e62dbe6eab66acde95";
    public static final java.util.Map<String, Integer> __TEAQL_FIXED_FIELD_INDEXES =
        java.util.Map.ofEntries(java.util.Map.entry("id", 0), java.util.Map.entry("retail_group", 1), java.util.Map.entry("name", 2), java.util.Map.entry("category_code", 3), java.util.Map.entry("create_time", 4), java.util.Map.entry("update_time", 5), java.util.Map.entry("version", 6));
    public static final java.util.Map<String, java.util.List<String>> __TEAQL_FIXED_FIELD_MAPPINGS =
        java.util.Map.ofEntries(java.util.Map.entry("id", java.util.List.of("id", "id")), java.util.Map.entry("retail_group", java.util.List.of("retailGroup", "retail_group")), java.util.Map.entry("name", java.util.List.of("name", "name")), java.util.Map.entry("category_code", java.util.List.of("categoryCode", "category_code")), java.util.Map.entry("create_time", java.util.List.of("createTime", "create_time")), java.util.Map.entry("update_time", java.util.List.of("updateTime", "update_time")), java.util.Map.entry("version", java.util.List.of("version", "version")));
    public static final java.util.Set<String> __TEAQL_FIXED_RELATION_NAMES = java.util.Set.of(
        "stock_item_list");
    public static final FieldLayout __TEAQL_FIELD_LAYOUT =
        FieldLayout.installGenerated(FieldLayout.generated(
            ProductCategory.class, __TEAQL_FIELD_LAYOUT_REVISION,
            __TEAQL_FIXED_FIELD_INDEXES, __TEAQL_FIXED_FIELD_MAPPINGS, __TEAQL_FIXED_RELATION_NAMES,
            JsonFieldNamingProfile.fromModelValue("camelCase")));


    public static final String RETAIL_GROUP_PROPERTY = "retail_group";
    public static final String NAME_PROPERTY = "name";
    public static final String CATEGORY_CODE_PROPERTY = "category_code";
    public static final String CREATE_TIME_PROPERTY = "create_time";
    public static final String UPDATE_TIME_PROPERTY = "update_time";
    public static final String STOCK_ITEM_LIST_PROPERTY = "stock_item_list";
    private RetailGroup retailGroup;

    private String name;

    private String categoryCode;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    private SmartList<StockItem> stockItemList;

    public RetailGroup getRetailGroup(){
        return this.retailGroup;
    }

    public String getName(){
        return this.name;
    }

    public String getCategoryCode(){
        return this.categoryCode;
    }

    public LocalDateTime getCreateTime(){
        return this.createTime;
    }

    public LocalDateTime getUpdateTime(){
        return this.updateTime;
    }

    public SmartList<StockItem> getStockItemList(){
        return this.stockItemList == null ? SmartList.unloaded() : this.stockItemList;
    }
    public ProductCategory updateRetailGroup(RetailGroup retailGroup){
        if(isPropertyLoaded(RETAIL_GROUP_PROPERTY) && Objects.equals(this.retailGroup, retailGroup)){
            return this;
        }
        handleUpdate(RETAIL_GROUP_PROPERTY, getRetailGroup(), retailGroup);
        this.retailGroup = retailGroup;
        return this;
    }

    public ProductCategory updateName(String name){
        name = (name == null ? null : name.trim());
        if(isPropertyLoaded(NAME_PROPERTY) && Objects.equals(this.name, name)){
            return this;
        }
        handleUpdate(NAME_PROPERTY, getName(), name);
        this.name = name;
        return this;
    }

    public ProductCategory updateCategoryCode(String categoryCode){
        categoryCode = (categoryCode == null ? null : categoryCode.trim());
        if(isPropertyLoaded(CATEGORY_CODE_PROPERTY) && Objects.equals(this.categoryCode, categoryCode)){
            return this;
        }
        handleUpdate(CATEGORY_CODE_PROPERTY, getCategoryCode(), categoryCode);
        this.categoryCode = categoryCode;
        return this;
    }

    public ProductCategory updateCreateTime(LocalDateTime createTime){
        if(isPropertyLoaded(CREATE_TIME_PROPERTY) && Objects.equals(this.createTime, createTime)){
            return this;
        }
        handleUpdate(CREATE_TIME_PROPERTY, getCreateTime(), createTime);
        this.createTime = createTime;
        return this;
    }

    public ProductCategory updateUpdateTime(LocalDateTime updateTime){
        if(isPropertyLoaded(UPDATE_TIME_PROPERTY) && Objects.equals(this.updateTime, updateTime)){
            return this;
        }
        handleUpdate(UPDATE_TIME_PROPERTY, getUpdateTime(), updateTime);
        this.updateTime = updateTime;
        return this;
    }

    public ProductCategory addStockItem(StockItem stockItem){
        if (stockItem == null){
            return this;
        }

        if(null == this.stockItemList){
            SmartList<StockItem> teaqlUnloadedItems = SmartList.unloaded();
            this.stockItemList = teaqlUnloadedItems.map(value -> value);
        }

        this.stockItemList.add(stockItem);
        stockItem.updateProductCategory(this);
        return this;
    }

    public static ProductCategory refer(Long id){
        ProductCategory refer = new ProductCategory();
        refer.__internalSet("id", id);
        refer.set$status(EntityStatus.REFER);
        return refer;
    }
    @Override
    public String typeName(){
        return INTERNAL_TYPE;
    }

    public ProductCategory comment(String comment){
        this.setComment(comment);
        return this;
    }

    @Override
    @SuppressWarnings("unchecked")
    public Audited<ProductCategory> auditAs(String action) {
        return new Audited<>(this, action);
    }

    // ===== Framework Internal: generated switch dispatch =====
    @Override
    @FrameworkInternal
    public void __internalSet(String property, Object value) {
        markPropertyLoaded(property);
        switch (property) {
            case RETAIL_GROUP_PROPERTY: this.retailGroup = (RetailGroup) value; break;

            case NAME_PROPERTY: this.name = (value == null ? null : ((String)value).trim()); break;

            case CATEGORY_CODE_PROPERTY: this.categoryCode = (value == null ? null : ((String)value).trim()); break;

            case CREATE_TIME_PROPERTY: this.createTime = (LocalDateTime) value; break;

            case UPDATE_TIME_PROPERTY: this.updateTime = (LocalDateTime) value; break;

            case "stock_item_list": this.stockItemList = (SmartList<StockItem>) value; break;
            default: super.__internalSet(property, value);
        }
    }

    @Override
    @FrameworkInternal
    public Object __internalGet(String property) {
        switch (property) {
            case RETAIL_GROUP_PROPERTY: return this.retailGroup;
            case NAME_PROPERTY: return this.name;
            case CATEGORY_CODE_PROPERTY: return this.categoryCode;
            case CREATE_TIME_PROPERTY: return this.createTime;
            case UPDATE_TIME_PROPERTY: return this.updateTime;
            case "stock_item_list": return this.stockItemList;
            default:
                // Presentation uses the installed Java member mapping; SQL and
                // hydration retain canonical names. These aliases only read.
                switch (property) {
                    case "retailGroup": return this.retailGroup;
                    case "name": return this.name;
                    case "categoryCode": return this.categoryCode;
                    case "createTime": return this.createTime;
                    case "updateTime": return this.updateTime;
                    default: return super.__internalGet(property);
                }
        }
    }

}