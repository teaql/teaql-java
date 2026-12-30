
package com.example.retailinsightservice.retailstore;

import com.example.retailinsightservice.salesorder.SalesOrder;
import com.example.retailinsightservice.salesregion.SalesRegion;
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
public class RetailStore extends BaseEntity implements RemoteInput {
    public static String INTERNAL_TYPE = "RetailStore";

    // Framework metadata: complete fixed layout, independent of SQL/projection order.
    public static final String __TEAQL_FIELD_LAYOUT_REVISION = "cfd15cc68b55f4f5a026654a8bf5b0d38b3a6b64a8f17f6da3d49da49e831628";
    public static final java.util.Map<String, Integer> __TEAQL_FIXED_FIELD_INDEXES =
        java.util.Map.ofEntries(java.util.Map.entry("id", 0), java.util.Map.entry("sales_region", 1), java.util.Map.entry("store_code", 2), java.util.Map.entry("name", 3), java.util.Map.entry("floor_sqm", 4), java.util.Map.entry("create_time", 5), java.util.Map.entry("update_time", 6), java.util.Map.entry("version", 7));
    public static final java.util.Map<String, java.util.List<String>> __TEAQL_FIXED_FIELD_MAPPINGS =
        java.util.Map.ofEntries(java.util.Map.entry("id", java.util.List.of("id", "id")), java.util.Map.entry("sales_region", java.util.List.of("salesRegion", "sales_region")), java.util.Map.entry("store_code", java.util.List.of("storeCode", "store_code")), java.util.Map.entry("name", java.util.List.of("name", "name")), java.util.Map.entry("floor_sqm", java.util.List.of("floorSqm", "floor_sqm")), java.util.Map.entry("create_time", java.util.List.of("createTime", "create_time")), java.util.Map.entry("update_time", java.util.List.of("updateTime", "update_time")), java.util.Map.entry("version", java.util.List.of("version", "version")));
    public static final java.util.Set<String> __TEAQL_FIXED_RELATION_NAMES = java.util.Set.of(
        "sales_order_list");
    public static final FieldLayout __TEAQL_FIELD_LAYOUT =
        FieldLayout.installGenerated(FieldLayout.generated(
            RetailStore.class, __TEAQL_FIELD_LAYOUT_REVISION,
            __TEAQL_FIXED_FIELD_INDEXES, __TEAQL_FIXED_FIELD_MAPPINGS, __TEAQL_FIXED_RELATION_NAMES,
            JsonFieldNamingProfile.fromModelValue("camelCase")));


    public static final String SALES_REGION_PROPERTY = "sales_region";
    public static final String STORE_CODE_PROPERTY = "store_code";
    public static final String NAME_PROPERTY = "name";
    public static final String FLOOR_SQM_PROPERTY = "floor_sqm";
    public static final String CREATE_TIME_PROPERTY = "create_time";
    public static final String UPDATE_TIME_PROPERTY = "update_time";
    public static final String SALES_ORDER_LIST_PROPERTY = "sales_order_list";
    private SalesRegion salesRegion;

    private String storeCode;

    private String name;

    private Integer floorSqm;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    private SmartList<SalesOrder> salesOrderList;

    public SalesRegion getSalesRegion(){
        return this.salesRegion;
    }

    public String getStoreCode(){
        return this.storeCode;
    }

    public String getName(){
        return this.name;
    }

    public Integer getFloorSqm(){
        return this.floorSqm;
    }

    public LocalDateTime getCreateTime(){
        return this.createTime;
    }

    public LocalDateTime getUpdateTime(){
        return this.updateTime;
    }

    public SmartList<SalesOrder> getSalesOrderList(){
        return this.salesOrderList == null ? SmartList.unloaded() : this.salesOrderList;
    }
    public RetailStore updateSalesRegion(SalesRegion salesRegion){
        if(isPropertyLoaded(SALES_REGION_PROPERTY) && Objects.equals(this.salesRegion, salesRegion)){
            return this;
        }
        handleUpdate(SALES_REGION_PROPERTY, getSalesRegion(), salesRegion);
        this.salesRegion = salesRegion;
        return this;
    }

    public RetailStore updateStoreCode(String storeCode){
        storeCode = (storeCode == null ? null : storeCode.trim());
        if(isPropertyLoaded(STORE_CODE_PROPERTY) && Objects.equals(this.storeCode, storeCode)){
            return this;
        }
        handleUpdate(STORE_CODE_PROPERTY, getStoreCode(), storeCode);
        this.storeCode = storeCode;
        return this;
    }

    public RetailStore updateName(String name){
        name = (name == null ? null : name.trim());
        if(isPropertyLoaded(NAME_PROPERTY) && Objects.equals(this.name, name)){
            return this;
        }
        handleUpdate(NAME_PROPERTY, getName(), name);
        this.name = name;
        return this;
    }

    public RetailStore updateFloorSqm(Integer floorSqm){
        if(isPropertyLoaded(FLOOR_SQM_PROPERTY) && Objects.equals(this.floorSqm, floorSqm)){
            return this;
        }
        handleUpdate(FLOOR_SQM_PROPERTY, getFloorSqm(), floorSqm);
        this.floorSqm = floorSqm;
        return this;
    }

    public RetailStore updateCreateTime(LocalDateTime createTime){
        if(isPropertyLoaded(CREATE_TIME_PROPERTY) && Objects.equals(this.createTime, createTime)){
            return this;
        }
        handleUpdate(CREATE_TIME_PROPERTY, getCreateTime(), createTime);
        this.createTime = createTime;
        return this;
    }

    public RetailStore updateUpdateTime(LocalDateTime updateTime){
        if(isPropertyLoaded(UPDATE_TIME_PROPERTY) && Objects.equals(this.updateTime, updateTime)){
            return this;
        }
        handleUpdate(UPDATE_TIME_PROPERTY, getUpdateTime(), updateTime);
        this.updateTime = updateTime;
        return this;
    }

    public RetailStore addSalesOrder(SalesOrder salesOrder){
        if (salesOrder == null){
            return this;
        }

        if(null == this.salesOrderList){
            SmartList<SalesOrder> teaqlUnloadedItems = SmartList.unloaded();
            this.salesOrderList = teaqlUnloadedItems.map(value -> value);
        }

        this.salesOrderList.add(salesOrder);
        salesOrder.updateRetailStore(this);
        return this;
    }

    public static RetailStore refer(Long id){
        RetailStore refer = new RetailStore();
        refer.__internalSet("id", id);
        refer.set$status(EntityStatus.REFER);
        return refer;
    }
    @Override
    public String typeName(){
        return INTERNAL_TYPE;
    }

    public RetailStore comment(String comment){
        this.setComment(comment);
        return this;
    }

    @Override
    @SuppressWarnings("unchecked")
    public Audited<RetailStore> auditAs(String action) {
        return new Audited<>(this, action);
    }

    // ===== Framework Internal: generated switch dispatch =====
    @Override
    @FrameworkInternal
    public void __internalSet(String property, Object value) {
        markPropertyLoaded(property);
        switch (property) {
            case SALES_REGION_PROPERTY: this.salesRegion = (SalesRegion) value; break;

            case STORE_CODE_PROPERTY: this.storeCode = (value == null ? null : ((String)value).trim()); break;

            case NAME_PROPERTY: this.name = (value == null ? null : ((String)value).trim()); break;

            case FLOOR_SQM_PROPERTY: this.floorSqm = (Integer) value; break;

            case CREATE_TIME_PROPERTY: this.createTime = (LocalDateTime) value; break;

            case UPDATE_TIME_PROPERTY: this.updateTime = (LocalDateTime) value; break;

            case "sales_order_list": this.salesOrderList = (SmartList<SalesOrder>) value; break;
            default: super.__internalSet(property, value);
        }
    }

    @Override
    @FrameworkInternal
    public Object __internalGet(String property) {
        switch (property) {
            case SALES_REGION_PROPERTY: return this.salesRegion;
            case STORE_CODE_PROPERTY: return this.storeCode;
            case NAME_PROPERTY: return this.name;
            case FLOOR_SQM_PROPERTY: return this.floorSqm;
            case CREATE_TIME_PROPERTY: return this.createTime;
            case UPDATE_TIME_PROPERTY: return this.updateTime;
            case "sales_order_list": return this.salesOrderList;
            default:
                // Presentation uses the installed Java member mapping; SQL and
                // hydration retain canonical names. These aliases only read.
                switch (property) {
                    case "salesRegion": return this.salesRegion;
                    case "storeCode": return this.storeCode;
                    case "name": return this.name;
                    case "floorSqm": return this.floorSqm;
                    case "createTime": return this.createTime;
                    case "updateTime": return this.updateTime;
                    default: return super.__internalGet(property);
                }
        }
    }

}