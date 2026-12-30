
package com.example.retailinsightservice.retailgroup;

import com.example.retailinsightservice.memberaccount.MemberAccount;
import com.example.retailinsightservice.orderstatus.OrderStatus;
import com.example.retailinsightservice.productcategory.ProductCategory;
import com.example.retailinsightservice.refundstatus.RefundStatus;
import com.example.retailinsightservice.saleschannel.SalesChannel;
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
public class RetailGroup extends BaseEntity implements RemoteInput {
    public static String INTERNAL_TYPE = "RetailGroup";

    // Framework metadata: complete fixed layout, independent of SQL/projection order.
    public static final String __TEAQL_FIELD_LAYOUT_REVISION = "182cbeeceda0496c72db8a967c286a3614dc2fa6c1d51579928d658ca6311f23";
    public static final java.util.Map<String, Integer> __TEAQL_FIXED_FIELD_INDEXES =
        java.util.Map.ofEntries(java.util.Map.entry("id", 0), java.util.Map.entry("name", 1), java.util.Map.entry("create_time", 2), java.util.Map.entry("update_time", 3), java.util.Map.entry("version", 4));
    public static final java.util.Map<String, java.util.List<String>> __TEAQL_FIXED_FIELD_MAPPINGS =
        java.util.Map.ofEntries(java.util.Map.entry("id", java.util.List.of("id", "id")), java.util.Map.entry("name", java.util.List.of("name", "name")), java.util.Map.entry("create_time", java.util.List.of("createTime", "create_time")), java.util.Map.entry("update_time", java.util.List.of("updateTime", "update_time")), java.util.Map.entry("version", java.util.List.of("version", "version")));
    public static final java.util.Set<String> __TEAQL_FIXED_RELATION_NAMES = java.util.Set.of(
        "sales_region_list", "member_account_list", "product_category_list", "sales_channel_list", "order_status_list", "refund_status_list");
    public static final FieldLayout __TEAQL_FIELD_LAYOUT =
        FieldLayout.installGenerated(FieldLayout.generated(
            RetailGroup.class, __TEAQL_FIELD_LAYOUT_REVISION,
            __TEAQL_FIXED_FIELD_INDEXES, __TEAQL_FIXED_FIELD_MAPPINGS, __TEAQL_FIXED_RELATION_NAMES,
            JsonFieldNamingProfile.fromModelValue("camelCase")));


    public static final String NAME_PROPERTY = "name";
    public static final String CREATE_TIME_PROPERTY = "create_time";
    public static final String UPDATE_TIME_PROPERTY = "update_time";
    public static final String SALES_REGION_LIST_PROPERTY = "sales_region_list";
    public static final String MEMBER_ACCOUNT_LIST_PROPERTY = "member_account_list";
    public static final String PRODUCT_CATEGORY_LIST_PROPERTY = "product_category_list";
    public static final String SALES_CHANNEL_LIST_PROPERTY = "sales_channel_list";
    public static final String ORDER_STATUS_LIST_PROPERTY = "order_status_list";
    public static final String REFUND_STATUS_LIST_PROPERTY = "refund_status_list";
    private String name;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    private SmartList<SalesRegion> salesRegionList;
    private SmartList<MemberAccount> memberAccountList;
    private SmartList<ProductCategory> productCategoryList;
    private SmartList<SalesChannel> salesChannelList;
    private SmartList<OrderStatus> orderStatusList;
    private SmartList<RefundStatus> refundStatusList;

    public String getName(){
        return this.name;
    }

    public LocalDateTime getCreateTime(){
        return this.createTime;
    }

    public LocalDateTime getUpdateTime(){
        return this.updateTime;
    }

    public SmartList<SalesRegion> getSalesRegionList(){
        return this.salesRegionList == null ? SmartList.unloaded() : this.salesRegionList;
    }
    public SmartList<MemberAccount> getMemberAccountList(){
        return this.memberAccountList == null ? SmartList.unloaded() : this.memberAccountList;
    }
    public SmartList<ProductCategory> getProductCategoryList(){
        return this.productCategoryList == null ? SmartList.unloaded() : this.productCategoryList;
    }
    public SmartList<SalesChannel> getSalesChannelList(){
        return this.salesChannelList == null ? SmartList.unloaded() : this.salesChannelList;
    }
    public SmartList<OrderStatus> getOrderStatusList(){
        return this.orderStatusList == null ? SmartList.unloaded() : this.orderStatusList;
    }
    public SmartList<RefundStatus> getRefundStatusList(){
        return this.refundStatusList == null ? SmartList.unloaded() : this.refundStatusList;
    }
    public RetailGroup updateName(String name){
        name = (name == null ? null : name.trim());
        if(isPropertyLoaded(NAME_PROPERTY) && Objects.equals(this.name, name)){
            return this;
        }
        handleUpdate(NAME_PROPERTY, getName(), name);
        this.name = name;
        return this;
    }

    public RetailGroup updateCreateTime(LocalDateTime createTime){
        if(isPropertyLoaded(CREATE_TIME_PROPERTY) && Objects.equals(this.createTime, createTime)){
            return this;
        }
        handleUpdate(CREATE_TIME_PROPERTY, getCreateTime(), createTime);
        this.createTime = createTime;
        return this;
    }

    public RetailGroup updateUpdateTime(LocalDateTime updateTime){
        if(isPropertyLoaded(UPDATE_TIME_PROPERTY) && Objects.equals(this.updateTime, updateTime)){
            return this;
        }
        handleUpdate(UPDATE_TIME_PROPERTY, getUpdateTime(), updateTime);
        this.updateTime = updateTime;
        return this;
    }

    public RetailGroup addSalesRegion(SalesRegion salesRegion){
        if (salesRegion == null){
            return this;
        }

        if(null == this.salesRegionList){
            SmartList<SalesRegion> teaqlUnloadedItems = SmartList.unloaded();
            this.salesRegionList = teaqlUnloadedItems.map(value -> value);
        }

        this.salesRegionList.add(salesRegion);
        salesRegion.updateRetailGroup(this);
        return this;
    }
    public RetailGroup addMemberAccount(MemberAccount memberAccount){
        if (memberAccount == null){
            return this;
        }

        if(null == this.memberAccountList){
            SmartList<MemberAccount> teaqlUnloadedItems = SmartList.unloaded();
            this.memberAccountList = teaqlUnloadedItems.map(value -> value);
        }

        this.memberAccountList.add(memberAccount);
        memberAccount.updateRetailGroup(this);
        return this;
    }
    public RetailGroup addProductCategory(ProductCategory productCategory){
        if (productCategory == null){
            return this;
        }

        if(null == this.productCategoryList){
            SmartList<ProductCategory> teaqlUnloadedItems = SmartList.unloaded();
            this.productCategoryList = teaqlUnloadedItems.map(value -> value);
        }

        this.productCategoryList.add(productCategory);
        productCategory.updateRetailGroup(this);
        return this;
    }
    public RetailGroup addSalesChannel(SalesChannel salesChannel){
        if (salesChannel == null){
            return this;
        }

        if(null == this.salesChannelList){
            SmartList<SalesChannel> teaqlUnloadedItems = SmartList.unloaded();
            this.salesChannelList = teaqlUnloadedItems.map(value -> value);
        }

        this.salesChannelList.add(salesChannel);
        salesChannel.updateRetailGroup(this);
        return this;
    }
    public RetailGroup addOrderStatus(OrderStatus orderStatus){
        if (orderStatus == null){
            return this;
        }

        if(null == this.orderStatusList){
            SmartList<OrderStatus> teaqlUnloadedItems = SmartList.unloaded();
            this.orderStatusList = teaqlUnloadedItems.map(value -> value);
        }

        this.orderStatusList.add(orderStatus);
        orderStatus.updateRetailGroup(this);
        return this;
    }
    public RetailGroup addRefundStatus(RefundStatus refundStatus){
        if (refundStatus == null){
            return this;
        }

        if(null == this.refundStatusList){
            SmartList<RefundStatus> teaqlUnloadedItems = SmartList.unloaded();
            this.refundStatusList = teaqlUnloadedItems.map(value -> value);
        }

        this.refundStatusList.add(refundStatus);
        refundStatus.updateRetailGroup(this);
        return this;
    }

    public static RetailGroup refer(Long id){
        RetailGroup refer = new RetailGroup();
        refer.__internalSet("id", id);
        refer.set$status(EntityStatus.REFER);
        return refer;
    }
    @Override
    public String typeName(){
        return INTERNAL_TYPE;
    }

    public RetailGroup comment(String comment){
        this.setComment(comment);
        return this;
    }

    @Override
    @SuppressWarnings("unchecked")
    public Audited<RetailGroup> auditAs(String action) {
        return new Audited<>(this, action);
    }

    // ===== Framework Internal: generated switch dispatch =====
    @Override
    @FrameworkInternal
    public void __internalSet(String property, Object value) {
        markPropertyLoaded(property);
        switch (property) {
            case NAME_PROPERTY: this.name = (value == null ? null : ((String)value).trim()); break;

            case CREATE_TIME_PROPERTY: this.createTime = (LocalDateTime) value; break;

            case UPDATE_TIME_PROPERTY: this.updateTime = (LocalDateTime) value; break;

            case "sales_region_list": this.salesRegionList = (SmartList<SalesRegion>) value; break;
            case "member_account_list": this.memberAccountList = (SmartList<MemberAccount>) value; break;
            case "product_category_list": this.productCategoryList = (SmartList<ProductCategory>) value; break;
            case "sales_channel_list": this.salesChannelList = (SmartList<SalesChannel>) value; break;
            case "order_status_list": this.orderStatusList = (SmartList<OrderStatus>) value; break;
            case "refund_status_list": this.refundStatusList = (SmartList<RefundStatus>) value; break;
            default: super.__internalSet(property, value);
        }
    }

    @Override
    @FrameworkInternal
    public Object __internalGet(String property) {
        switch (property) {
            case NAME_PROPERTY: return this.name;
            case CREATE_TIME_PROPERTY: return this.createTime;
            case UPDATE_TIME_PROPERTY: return this.updateTime;
            case "sales_region_list": return this.salesRegionList;
            case "member_account_list": return this.memberAccountList;
            case "product_category_list": return this.productCategoryList;
            case "sales_channel_list": return this.salesChannelList;
            case "order_status_list": return this.orderStatusList;
            case "refund_status_list": return this.refundStatusList;
            default:
                // Presentation uses the installed Java member mapping; SQL and
                // hydration retain canonical names. These aliases only read.
                switch (property) {
                    case "name": return this.name;
                    case "createTime": return this.createTime;
                    case "updateTime": return this.updateTime;
                    default: return super.__internalGet(property);
                }
        }
    }

}