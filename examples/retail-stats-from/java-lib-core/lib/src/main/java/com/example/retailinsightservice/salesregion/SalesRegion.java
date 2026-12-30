
package com.example.retailinsightservice.salesregion;

import com.example.retailinsightservice.retailgroup.RetailGroup;
import com.example.retailinsightservice.retailstore.RetailStore;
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
public class SalesRegion extends BaseEntity implements RemoteInput {
    public static String INTERNAL_TYPE = "SalesRegion";

    // Framework metadata: complete fixed layout, independent of SQL/projection order.
    public static final String __TEAQL_FIELD_LAYOUT_REVISION = "8ff452f63b8973b675757d7ec9f09e54d23a0c4b9847be91f4a3c2e4dfa9ec02";
    public static final java.util.Map<String, Integer> __TEAQL_FIXED_FIELD_INDEXES =
        java.util.Map.ofEntries(java.util.Map.entry("id", 0), java.util.Map.entry("retail_group", 1), java.util.Map.entry("region_code", 2), java.util.Map.entry("name", 3), java.util.Map.entry("create_time", 4), java.util.Map.entry("update_time", 5), java.util.Map.entry("version", 6));
    public static final java.util.Map<String, java.util.List<String>> __TEAQL_FIXED_FIELD_MAPPINGS =
        java.util.Map.ofEntries(java.util.Map.entry("id", java.util.List.of("id", "id")), java.util.Map.entry("retail_group", java.util.List.of("retailGroup", "retail_group")), java.util.Map.entry("region_code", java.util.List.of("regionCode", "region_code")), java.util.Map.entry("name", java.util.List.of("name", "name")), java.util.Map.entry("create_time", java.util.List.of("createTime", "create_time")), java.util.Map.entry("update_time", java.util.List.of("updateTime", "update_time")), java.util.Map.entry("version", java.util.List.of("version", "version")));
    public static final java.util.Set<String> __TEAQL_FIXED_RELATION_NAMES = java.util.Set.of(
        "retail_store_list");
    public static final FieldLayout __TEAQL_FIELD_LAYOUT =
        FieldLayout.installGenerated(FieldLayout.generated(
            SalesRegion.class, __TEAQL_FIELD_LAYOUT_REVISION,
            __TEAQL_FIXED_FIELD_INDEXES, __TEAQL_FIXED_FIELD_MAPPINGS, __TEAQL_FIXED_RELATION_NAMES,
            JsonFieldNamingProfile.fromModelValue("camelCase")));


    public static final String RETAIL_GROUP_PROPERTY = "retail_group";
    public static final String REGION_CODE_PROPERTY = "region_code";
    public static final String NAME_PROPERTY = "name";
    public static final String CREATE_TIME_PROPERTY = "create_time";
    public static final String UPDATE_TIME_PROPERTY = "update_time";
    public static final String RETAIL_STORE_LIST_PROPERTY = "retail_store_list";
    private RetailGroup retailGroup;

    private String regionCode;

    private String name;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    private SmartList<RetailStore> retailStoreList;

    public RetailGroup getRetailGroup(){
        return this.retailGroup;
    }

    public String getRegionCode(){
        return this.regionCode;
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

    public SmartList<RetailStore> getRetailStoreList(){
        return this.retailStoreList == null ? SmartList.unloaded() : this.retailStoreList;
    }
    public SalesRegion updateRetailGroup(RetailGroup retailGroup){
        if(isPropertyLoaded(RETAIL_GROUP_PROPERTY) && Objects.equals(this.retailGroup, retailGroup)){
            return this;
        }
        handleUpdate(RETAIL_GROUP_PROPERTY, getRetailGroup(), retailGroup);
        this.retailGroup = retailGroup;
        return this;
    }

    public SalesRegion updateRegionCode(String regionCode){
        regionCode = (regionCode == null ? null : regionCode.trim());
        if(isPropertyLoaded(REGION_CODE_PROPERTY) && Objects.equals(this.regionCode, regionCode)){
            return this;
        }
        handleUpdate(REGION_CODE_PROPERTY, getRegionCode(), regionCode);
        this.regionCode = regionCode;
        return this;
    }

    public SalesRegion updateName(String name){
        name = (name == null ? null : name.trim());
        if(isPropertyLoaded(NAME_PROPERTY) && Objects.equals(this.name, name)){
            return this;
        }
        handleUpdate(NAME_PROPERTY, getName(), name);
        this.name = name;
        return this;
    }

    public SalesRegion updateCreateTime(LocalDateTime createTime){
        if(isPropertyLoaded(CREATE_TIME_PROPERTY) && Objects.equals(this.createTime, createTime)){
            return this;
        }
        handleUpdate(CREATE_TIME_PROPERTY, getCreateTime(), createTime);
        this.createTime = createTime;
        return this;
    }

    public SalesRegion updateUpdateTime(LocalDateTime updateTime){
        if(isPropertyLoaded(UPDATE_TIME_PROPERTY) && Objects.equals(this.updateTime, updateTime)){
            return this;
        }
        handleUpdate(UPDATE_TIME_PROPERTY, getUpdateTime(), updateTime);
        this.updateTime = updateTime;
        return this;
    }

    public SalesRegion addRetailStore(RetailStore retailStore){
        if (retailStore == null){
            return this;
        }

        if(null == this.retailStoreList){
            SmartList<RetailStore> teaqlUnloadedItems = SmartList.unloaded();
            this.retailStoreList = teaqlUnloadedItems.map(value -> value);
        }

        this.retailStoreList.add(retailStore);
        retailStore.updateSalesRegion(this);
        return this;
    }

    public static SalesRegion refer(Long id){
        SalesRegion refer = new SalesRegion();
        refer.__internalSet("id", id);
        refer.set$status(EntityStatus.REFER);
        return refer;
    }
    @Override
    public String typeName(){
        return INTERNAL_TYPE;
    }

    public SalesRegion comment(String comment){
        this.setComment(comment);
        return this;
    }

    @Override
    @SuppressWarnings("unchecked")
    public Audited<SalesRegion> auditAs(String action) {
        return new Audited<>(this, action);
    }

    // ===== Framework Internal: generated switch dispatch =====
    @Override
    @FrameworkInternal
    public void __internalSet(String property, Object value) {
        markPropertyLoaded(property);
        switch (property) {
            case RETAIL_GROUP_PROPERTY: this.retailGroup = (RetailGroup) value; break;

            case REGION_CODE_PROPERTY: this.regionCode = (value == null ? null : ((String)value).trim()); break;

            case NAME_PROPERTY: this.name = (value == null ? null : ((String)value).trim()); break;

            case CREATE_TIME_PROPERTY: this.createTime = (LocalDateTime) value; break;

            case UPDATE_TIME_PROPERTY: this.updateTime = (LocalDateTime) value; break;

            case "retail_store_list": this.retailStoreList = (SmartList<RetailStore>) value; break;
            default: super.__internalSet(property, value);
        }
    }

    @Override
    @FrameworkInternal
    public Object __internalGet(String property) {
        switch (property) {
            case RETAIL_GROUP_PROPERTY: return this.retailGroup;
            case REGION_CODE_PROPERTY: return this.regionCode;
            case NAME_PROPERTY: return this.name;
            case CREATE_TIME_PROPERTY: return this.createTime;
            case UPDATE_TIME_PROPERTY: return this.updateTime;
            case "retail_store_list": return this.retailStoreList;
            default:
                // Presentation uses the installed Java member mapping; SQL and
                // hydration retain canonical names. These aliases only read.
                switch (property) {
                    case "retailGroup": return this.retailGroup;
                    case "regionCode": return this.regionCode;
                    case "name": return this.name;
                    case "createTime": return this.createTime;
                    case "updateTime": return this.updateTime;
                    default: return super.__internalGet(property);
                }
        }
    }

}