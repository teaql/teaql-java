
package com.example.retailinsightservice.salesorder;

import com.example.retailinsightservice.Constants;
import com.example.retailinsightservice.memberaccount.MemberAccount;
import com.example.retailinsightservice.orderstatus.OrderStatus;
import com.example.retailinsightservice.retailstore.RetailStore;
import com.example.retailinsightservice.saleschannel.SalesChannel;
import com.example.retailinsightservice.salesline.SalesLine;
import io.teaql.core.Audited;
import io.teaql.core.BaseEntity;
import io.teaql.core.EntityStatus;
import io.teaql.core.FieldLayout;
import io.teaql.core.FrameworkInternal;
import io.teaql.core.RemoteInput;
import io.teaql.core.SmartList;
import io.teaql.core.checker.JsonFieldNamingProfile;
import java.time.LocalDate;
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
public class SalesOrder extends BaseEntity implements RemoteInput {
    public static String INTERNAL_TYPE = "SalesOrder";

    // Framework metadata: complete fixed layout, independent of SQL/projection order.
    public static final String __TEAQL_FIELD_LAYOUT_REVISION = "f95c159670902f925268db2794773ec5f93f3fa8f72d3b49643628b0a0284d33";
    public static final java.util.Map<String, Integer> __TEAQL_FIXED_FIELD_INDEXES =
        java.util.Map.ofEntries(java.util.Map.entry("id", 0), java.util.Map.entry("retail_store", 1), java.util.Map.entry("member_account", 2), java.util.Map.entry("sales_channel", 3), java.util.Map.entry("order_status", 4), java.util.Map.entry("order_number", 5), java.util.Map.entry("business_date", 6), java.util.Map.entry("currency_code", 7), java.util.Map.entry("total_minor", 8), java.util.Map.entry("cost_minor", 9), java.util.Map.entry("create_time", 10), java.util.Map.entry("update_time", 11), java.util.Map.entry("version", 12));
    public static final java.util.Map<String, java.util.List<String>> __TEAQL_FIXED_FIELD_MAPPINGS =
        java.util.Map.ofEntries(java.util.Map.entry("id", java.util.List.of("id", "id")), java.util.Map.entry("retail_store", java.util.List.of("retailStore", "retail_store")), java.util.Map.entry("member_account", java.util.List.of("memberAccount", "member_account")), java.util.Map.entry("sales_channel", java.util.List.of("salesChannel", "sales_channel")), java.util.Map.entry("order_status", java.util.List.of("orderStatus", "order_status")), java.util.Map.entry("order_number", java.util.List.of("orderNumber", "order_number")), java.util.Map.entry("business_date", java.util.List.of("businessDate", "business_date")), java.util.Map.entry("currency_code", java.util.List.of("currencyCode", "currency_code")), java.util.Map.entry("total_minor", java.util.List.of("totalMinor", "total_minor")), java.util.Map.entry("cost_minor", java.util.List.of("costMinor", "cost_minor")), java.util.Map.entry("create_time", java.util.List.of("createTime", "create_time")), java.util.Map.entry("update_time", java.util.List.of("updateTime", "update_time")), java.util.Map.entry("version", java.util.List.of("version", "version")));
    public static final java.util.Set<String> __TEAQL_FIXED_RELATION_NAMES = java.util.Set.of(
        "sales_line_list");
    public static final FieldLayout __TEAQL_FIELD_LAYOUT =
        FieldLayout.installGenerated(FieldLayout.generated(
            SalesOrder.class, __TEAQL_FIELD_LAYOUT_REVISION,
            __TEAQL_FIXED_FIELD_INDEXES, __TEAQL_FIXED_FIELD_MAPPINGS, __TEAQL_FIXED_RELATION_NAMES,
            JsonFieldNamingProfile.fromModelValue("camelCase")));


    public static final String RETAIL_STORE_PROPERTY = "retail_store";
    public static final String MEMBER_ACCOUNT_PROPERTY = "member_account";
    public static final String SALES_CHANNEL_PROPERTY = "sales_channel";
    public static final String ORDER_STATUS_PROPERTY = "order_status";
    public static final String ORDER_NUMBER_PROPERTY = "order_number";
    public static final String BUSINESS_DATE_PROPERTY = "business_date";
    public static final String CURRENCY_CODE_PROPERTY = "currency_code";
    public static final String TOTAL_MINOR_PROPERTY = "total_minor";
    public static final String COST_MINOR_PROPERTY = "cost_minor";
    public static final String CREATE_TIME_PROPERTY = "create_time";
    public static final String UPDATE_TIME_PROPERTY = "update_time";
    public static final String SALES_LINE_LIST_PROPERTY = "sales_line_list";
    private RetailStore retailStore;

    private MemberAccount memberAccount;

    private SalesChannel salesChannel;

    private OrderStatus orderStatus;

    private String orderNumber;

    private LocalDate businessDate;

    private String currencyCode;

    private Integer totalMinor;

    private Integer costMinor;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    private SmartList<SalesLine> salesLineList;

    public RetailStore getRetailStore(){
        return this.retailStore;
    }

    public MemberAccount getMemberAccount(){
        return this.memberAccount;
    }

    public SalesChannel getSalesChannel(){
        return this.salesChannel;
    }

    public OrderStatus getOrderStatus(){
        return this.orderStatus;
    }

    public String getOrderNumber(){
        return this.orderNumber;
    }

    public LocalDate getBusinessDate(){
        return this.businessDate;
    }

    public String getCurrencyCode(){
        return this.currencyCode;
    }

    public Integer getTotalMinor(){
        return this.totalMinor;
    }

    public Integer getCostMinor(){
        return this.costMinor;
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
    public SalesOrder updateRetailStore(RetailStore retailStore){
        if(isPropertyLoaded(RETAIL_STORE_PROPERTY) && Objects.equals(this.retailStore, retailStore)){
            return this;
        }
        handleUpdate(RETAIL_STORE_PROPERTY, getRetailStore(), retailStore);
        this.retailStore = retailStore;
        return this;
    }

    public SalesOrder updateMemberAccount(MemberAccount memberAccount){
        if(isPropertyLoaded(MEMBER_ACCOUNT_PROPERTY) && Objects.equals(this.memberAccount, memberAccount)){
            return this;
        }
        handleUpdate(MEMBER_ACCOUNT_PROPERTY, getMemberAccount(), memberAccount);
        this.memberAccount = memberAccount;
        return this;
    }

    protected SalesOrder updateSalesChannel(SalesChannel salesChannel){
        if(isPropertyLoaded(SALES_CHANNEL_PROPERTY) && Objects.equals(this.salesChannel, salesChannel)){
            return this;
        }
        handleUpdate(SALES_CHANNEL_PROPERTY, getSalesChannel(), salesChannel);
        this.salesChannel = salesChannel;
        return this;
    }

    protected SalesOrder updateOrderStatus(OrderStatus orderStatus){
        if(isPropertyLoaded(ORDER_STATUS_PROPERTY) && Objects.equals(this.orderStatus, orderStatus)){
            return this;
        }
        handleUpdate(ORDER_STATUS_PROPERTY, getOrderStatus(), orderStatus);
        this.orderStatus = orderStatus;
        return this;
    }

    public SalesOrder updateOrderNumber(String orderNumber){
        orderNumber = (orderNumber == null ? null : orderNumber.trim());
        if(isPropertyLoaded(ORDER_NUMBER_PROPERTY) && Objects.equals(this.orderNumber, orderNumber)){
            return this;
        }
        handleUpdate(ORDER_NUMBER_PROPERTY, getOrderNumber(), orderNumber);
        this.orderNumber = orderNumber;
        return this;
    }

    public SalesOrder updateBusinessDate(LocalDate businessDate){
        if(isPropertyLoaded(BUSINESS_DATE_PROPERTY) && Objects.equals(this.businessDate, businessDate)){
            return this;
        }
        handleUpdate(BUSINESS_DATE_PROPERTY, getBusinessDate(), businessDate);
        this.businessDate = businessDate;
        return this;
    }

    public SalesOrder updateCurrencyCode(String currencyCode){
        currencyCode = (currencyCode == null ? null : currencyCode.trim());
        if(isPropertyLoaded(CURRENCY_CODE_PROPERTY) && Objects.equals(this.currencyCode, currencyCode)){
            return this;
        }
        handleUpdate(CURRENCY_CODE_PROPERTY, getCurrencyCode(), currencyCode);
        this.currencyCode = currencyCode;
        return this;
    }

    public SalesOrder updateTotalMinor(Integer totalMinor){
        if(isPropertyLoaded(TOTAL_MINOR_PROPERTY) && Objects.equals(this.totalMinor, totalMinor)){
            return this;
        }
        handleUpdate(TOTAL_MINOR_PROPERTY, getTotalMinor(), totalMinor);
        this.totalMinor = totalMinor;
        return this;
    }

    public SalesOrder updateCostMinor(Integer costMinor){
        if(isPropertyLoaded(COST_MINOR_PROPERTY) && Objects.equals(this.costMinor, costMinor)){
            return this;
        }
        handleUpdate(COST_MINOR_PROPERTY, getCostMinor(), costMinor);
        this.costMinor = costMinor;
        return this;
    }

    public SalesOrder updateCreateTime(LocalDateTime createTime){
        if(isPropertyLoaded(CREATE_TIME_PROPERTY) && Objects.equals(this.createTime, createTime)){
            return this;
        }
        handleUpdate(CREATE_TIME_PROPERTY, getCreateTime(), createTime);
        this.createTime = createTime;
        return this;
    }

    public SalesOrder updateUpdateTime(LocalDateTime updateTime){
        if(isPropertyLoaded(UPDATE_TIME_PROPERTY) && Objects.equals(this.updateTime, updateTime)){
            return this;
        }
        handleUpdate(UPDATE_TIME_PROPERTY, getUpdateTime(), updateTime);
        this.updateTime = updateTime;
        return this;
    }

    public SalesOrder addSalesLine(SalesLine salesLine){
        if (salesLine == null){
            return this;
        }

        if(null == this.salesLineList){
            SmartList<SalesLine> teaqlUnloadedItems = SmartList.unloaded();
            this.salesLineList = teaqlUnloadedItems.map(value -> value);
        }

        this.salesLineList.add(salesLine);
        salesLine.updateSalesOrder(this);
        return this;
    }
    public boolean isSalesChannelOnline(){
        return Objects.equals(getSalesChannel(), Constants.SALES_CHANNEL_ONLINE);
    }

    public SalesOrder updateSalesChannelToOnline(){
        return updateSalesChannel(Constants.SALES_CHANNEL_ONLINE);
    }
    public boolean isSalesChannelCounter(){
        return Objects.equals(getSalesChannel(), Constants.SALES_CHANNEL_COUNTER);
    }

    public SalesOrder updateSalesChannelToCounter(){
        return updateSalesChannel(Constants.SALES_CHANNEL_COUNTER);
    }
    public boolean isOrderStatusDraft(){
        return Objects.equals(getOrderStatus(), Constants.ORDER_STATUS_DRAFT);
    }

    public SalesOrder updateOrderStatusToDraft(){
        return updateOrderStatus(Constants.ORDER_STATUS_DRAFT);
    }
    public boolean isOrderStatusConfirmed(){
        return Objects.equals(getOrderStatus(), Constants.ORDER_STATUS_CONFIRMED);
    }

    public SalesOrder updateOrderStatusToConfirmed(){
        return updateOrderStatus(Constants.ORDER_STATUS_CONFIRMED);
    }
    public boolean isOrderStatusPaid(){
        return Objects.equals(getOrderStatus(), Constants.ORDER_STATUS_PAID);
    }

    public SalesOrder updateOrderStatusToPaid(){
        return updateOrderStatus(Constants.ORDER_STATUS_PAID);
    }
    public boolean isOrderStatusCancelled(){
        return Objects.equals(getOrderStatus(), Constants.ORDER_STATUS_CANCELLED);
    }

    public SalesOrder updateOrderStatusToCancelled(){
        return updateOrderStatus(Constants.ORDER_STATUS_CANCELLED);
    }

    public static SalesOrder refer(Long id){
        SalesOrder refer = new SalesOrder();
        refer.__internalSet("id", id);
        refer.set$status(EntityStatus.REFER);
        return refer;
    }
    @Override
    public String typeName(){
        return INTERNAL_TYPE;
    }

    public SalesOrder comment(String comment){
        this.setComment(comment);
        return this;
    }

    @Override
    @SuppressWarnings("unchecked")
    public Audited<SalesOrder> auditAs(String action) {
        return new Audited<>(this, action);
    }

    // ===== Framework Internal: generated switch dispatch =====
    @Override
    @FrameworkInternal
    public void __internalSet(String property, Object value) {
        markPropertyLoaded(property);
        switch (property) {
            case RETAIL_STORE_PROPERTY: this.retailStore = (RetailStore) value; break;

            case MEMBER_ACCOUNT_PROPERTY: this.memberAccount = (MemberAccount) value; break;

            case SALES_CHANNEL_PROPERTY: this.salesChannel = (SalesChannel) value; break;

            case ORDER_STATUS_PROPERTY: this.orderStatus = (OrderStatus) value; break;

            case ORDER_NUMBER_PROPERTY: this.orderNumber = (value == null ? null : ((String)value).trim()); break;

            case BUSINESS_DATE_PROPERTY: this.businessDate = (LocalDate) value; break;

            case CURRENCY_CODE_PROPERTY: this.currencyCode = (value == null ? null : ((String)value).trim()); break;

            case TOTAL_MINOR_PROPERTY: this.totalMinor = (Integer) value; break;

            case COST_MINOR_PROPERTY: this.costMinor = (Integer) value; break;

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
            case RETAIL_STORE_PROPERTY: return this.retailStore;
            case MEMBER_ACCOUNT_PROPERTY: return this.memberAccount;
            case SALES_CHANNEL_PROPERTY: return this.salesChannel;
            case ORDER_STATUS_PROPERTY: return this.orderStatus;
            case ORDER_NUMBER_PROPERTY: return this.orderNumber;
            case BUSINESS_DATE_PROPERTY: return this.businessDate;
            case CURRENCY_CODE_PROPERTY: return this.currencyCode;
            case TOTAL_MINOR_PROPERTY: return this.totalMinor;
            case COST_MINOR_PROPERTY: return this.costMinor;
            case CREATE_TIME_PROPERTY: return this.createTime;
            case UPDATE_TIME_PROPERTY: return this.updateTime;
            case "sales_line_list": return this.salesLineList;
            default:
                // Presentation uses the installed Java member mapping; SQL and
                // hydration retain canonical names. These aliases only read.
                switch (property) {
                    case "retailStore": return this.retailStore;
                    case "memberAccount": return this.memberAccount;
                    case "salesChannel": return this.salesChannel;
                    case "orderStatus": return this.orderStatus;
                    case "orderNumber": return this.orderNumber;
                    case "businessDate": return this.businessDate;
                    case "currencyCode": return this.currencyCode;
                    case "totalMinor": return this.totalMinor;
                    case "costMinor": return this.costMinor;
                    case "createTime": return this.createTime;
                    case "updateTime": return this.updateTime;
                    default: return super.__internalGet(property);
                }
        }
    }

}