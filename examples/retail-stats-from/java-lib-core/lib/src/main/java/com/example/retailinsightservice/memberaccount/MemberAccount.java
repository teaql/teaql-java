
package com.example.retailinsightservice.memberaccount;

import com.example.retailinsightservice.retailgroup.RetailGroup;
import com.example.retailinsightservice.salesorder.SalesOrder;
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
public class MemberAccount extends BaseEntity implements RemoteInput {
    public static String INTERNAL_TYPE = "MemberAccount";

    // Framework metadata: complete fixed layout, independent of SQL/projection order.
    public static final String __TEAQL_FIELD_LAYOUT_REVISION = "e9193d91e1257e2df712bb0b66ae4603293dbb25218628f555f43c0569f64539";
    public static final java.util.Map<String, Integer> __TEAQL_FIXED_FIELD_INDEXES =
        java.util.Map.ofEntries(java.util.Map.entry("id", 0), java.util.Map.entry("retail_group", 1), java.util.Map.entry("member_code", 2), java.util.Map.entry("create_time", 3), java.util.Map.entry("update_time", 4), java.util.Map.entry("version", 5));
    public static final java.util.Map<String, java.util.List<String>> __TEAQL_FIXED_FIELD_MAPPINGS =
        java.util.Map.ofEntries(java.util.Map.entry("id", java.util.List.of("id", "id")), java.util.Map.entry("retail_group", java.util.List.of("retailGroup", "retail_group")), java.util.Map.entry("member_code", java.util.List.of("memberCode", "member_code")), java.util.Map.entry("create_time", java.util.List.of("createTime", "create_time")), java.util.Map.entry("update_time", java.util.List.of("updateTime", "update_time")), java.util.Map.entry("version", java.util.List.of("version", "version")));
    public static final java.util.Set<String> __TEAQL_FIXED_RELATION_NAMES = java.util.Set.of(
        "sales_order_list");
    public static final FieldLayout __TEAQL_FIELD_LAYOUT =
        FieldLayout.installGenerated(FieldLayout.generated(
            MemberAccount.class, __TEAQL_FIELD_LAYOUT_REVISION,
            __TEAQL_FIXED_FIELD_INDEXES, __TEAQL_FIXED_FIELD_MAPPINGS, __TEAQL_FIXED_RELATION_NAMES,
            JsonFieldNamingProfile.fromModelValue("camelCase")));


    public static final String RETAIL_GROUP_PROPERTY = "retail_group";
    public static final String MEMBER_CODE_PROPERTY = "member_code";
    public static final String CREATE_TIME_PROPERTY = "create_time";
    public static final String UPDATE_TIME_PROPERTY = "update_time";
    public static final String SALES_ORDER_LIST_PROPERTY = "sales_order_list";
    private RetailGroup retailGroup;

    private String memberCode;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    private SmartList<SalesOrder> salesOrderList;

    public RetailGroup getRetailGroup(){
        return this.retailGroup;
    }

    public String getMemberCode(){
        return this.memberCode;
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
    public MemberAccount updateRetailGroup(RetailGroup retailGroup){
        if(isPropertyLoaded(RETAIL_GROUP_PROPERTY) && Objects.equals(this.retailGroup, retailGroup)){
            return this;
        }
        handleUpdate(RETAIL_GROUP_PROPERTY, getRetailGroup(), retailGroup);
        this.retailGroup = retailGroup;
        return this;
    }

    public MemberAccount updateMemberCode(String memberCode){
        memberCode = (memberCode == null ? null : memberCode.trim());
        if(isPropertyLoaded(MEMBER_CODE_PROPERTY) && Objects.equals(this.memberCode, memberCode)){
            return this;
        }
        handleUpdate(MEMBER_CODE_PROPERTY, getMemberCode(), memberCode);
        this.memberCode = memberCode;
        return this;
    }

    public MemberAccount updateCreateTime(LocalDateTime createTime){
        if(isPropertyLoaded(CREATE_TIME_PROPERTY) && Objects.equals(this.createTime, createTime)){
            return this;
        }
        handleUpdate(CREATE_TIME_PROPERTY, getCreateTime(), createTime);
        this.createTime = createTime;
        return this;
    }

    public MemberAccount updateUpdateTime(LocalDateTime updateTime){
        if(isPropertyLoaded(UPDATE_TIME_PROPERTY) && Objects.equals(this.updateTime, updateTime)){
            return this;
        }
        handleUpdate(UPDATE_TIME_PROPERTY, getUpdateTime(), updateTime);
        this.updateTime = updateTime;
        return this;
    }

    public MemberAccount addSalesOrder(SalesOrder salesOrder){
        if (salesOrder == null){
            return this;
        }

        if(null == this.salesOrderList){
            SmartList<SalesOrder> teaqlUnloadedItems = SmartList.unloaded();
            this.salesOrderList = teaqlUnloadedItems.map(value -> value);
        }

        this.salesOrderList.add(salesOrder);
        salesOrder.updateMemberAccount(this);
        return this;
    }

    public static MemberAccount refer(Long id){
        MemberAccount refer = new MemberAccount();
        refer.__internalSet("id", id);
        refer.set$status(EntityStatus.REFER);
        return refer;
    }
    @Override
    public String typeName(){
        return INTERNAL_TYPE;
    }

    public MemberAccount comment(String comment){
        this.setComment(comment);
        return this;
    }

    @Override
    @SuppressWarnings("unchecked")
    public Audited<MemberAccount> auditAs(String action) {
        return new Audited<>(this, action);
    }

    // ===== Framework Internal: generated switch dispatch =====
    @Override
    @FrameworkInternal
    public void __internalSet(String property, Object value) {
        markPropertyLoaded(property);
        switch (property) {
            case RETAIL_GROUP_PROPERTY: this.retailGroup = (RetailGroup) value; break;

            case MEMBER_CODE_PROPERTY: this.memberCode = (value == null ? null : ((String)value).trim()); break;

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
            case RETAIL_GROUP_PROPERTY: return this.retailGroup;
            case MEMBER_CODE_PROPERTY: return this.memberCode;
            case CREATE_TIME_PROPERTY: return this.createTime;
            case UPDATE_TIME_PROPERTY: return this.updateTime;
            case "sales_order_list": return this.salesOrderList;
            default:
                // Presentation uses the installed Java member mapping; SQL and
                // hydration retain canonical names. These aliases only read.
                switch (property) {
                    case "retailGroup": return this.retailGroup;
                    case "memberCode": return this.memberCode;
                    case "createTime": return this.createTime;
                    case "updateTime": return this.updateTime;
                    default: return super.__internalGet(property);
                }
        }
    }

}