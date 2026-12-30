
package com.example.retailinsightservice.returncredit;

import com.example.retailinsightservice.Constants;
import com.example.retailinsightservice.refundstatus.RefundStatus;
import com.example.retailinsightservice.salesline.SalesLine;
import io.teaql.core.Audited;
import io.teaql.core.BaseEntity;
import io.teaql.core.EntityStatus;
import io.teaql.core.FieldLayout;
import io.teaql.core.FrameworkInternal;
import io.teaql.core.RemoteInput;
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
public class ReturnCredit extends BaseEntity implements RemoteInput {
    public static String INTERNAL_TYPE = "ReturnCredit";

    // Framework metadata: complete fixed layout, independent of SQL/projection order.
    public static final String __TEAQL_FIELD_LAYOUT_REVISION = "4e0c2c60ba71cf0203ed71d29f0c5af740ef68c2397e8f98ce562eff003cc6c2";
    public static final java.util.Map<String, Integer> __TEAQL_FIXED_FIELD_INDEXES =
        java.util.Map.ofEntries(java.util.Map.entry("id", 0), java.util.Map.entry("sales_line", 1), java.util.Map.entry("refund_status", 2), java.util.Map.entry("credit_number", 3), java.util.Map.entry("credit_date", 4), java.util.Map.entry("returned_units", 5), java.util.Map.entry("refund_minor", 6), java.util.Map.entry("recovered_cost_minor", 7), java.util.Map.entry("create_time", 8), java.util.Map.entry("update_time", 9), java.util.Map.entry("version", 10));
    public static final java.util.Map<String, java.util.List<String>> __TEAQL_FIXED_FIELD_MAPPINGS =
        java.util.Map.ofEntries(java.util.Map.entry("id", java.util.List.of("id", "id")), java.util.Map.entry("sales_line", java.util.List.of("salesLine", "sales_line")), java.util.Map.entry("refund_status", java.util.List.of("refundStatus", "refund_status")), java.util.Map.entry("credit_number", java.util.List.of("creditNumber", "credit_number")), java.util.Map.entry("credit_date", java.util.List.of("creditDate", "credit_date")), java.util.Map.entry("returned_units", java.util.List.of("returnedUnits", "returned_units")), java.util.Map.entry("refund_minor", java.util.List.of("refundMinor", "refund_minor")), java.util.Map.entry("recovered_cost_minor", java.util.List.of("recoveredCostMinor", "recovered_cost_minor")), java.util.Map.entry("create_time", java.util.List.of("createTime", "create_time")), java.util.Map.entry("update_time", java.util.List.of("updateTime", "update_time")), java.util.Map.entry("version", java.util.List.of("version", "version")));
    public static final java.util.Set<String> __TEAQL_FIXED_RELATION_NAMES = java.util.Set.of(
);
    public static final FieldLayout __TEAQL_FIELD_LAYOUT =
        FieldLayout.installGenerated(FieldLayout.generated(
            ReturnCredit.class, __TEAQL_FIELD_LAYOUT_REVISION,
            __TEAQL_FIXED_FIELD_INDEXES, __TEAQL_FIXED_FIELD_MAPPINGS, __TEAQL_FIXED_RELATION_NAMES,
            JsonFieldNamingProfile.fromModelValue("camelCase")));


    public static final String SALES_LINE_PROPERTY = "sales_line";
    public static final String REFUND_STATUS_PROPERTY = "refund_status";
    public static final String CREDIT_NUMBER_PROPERTY = "credit_number";
    public static final String CREDIT_DATE_PROPERTY = "credit_date";
    public static final String RETURNED_UNITS_PROPERTY = "returned_units";
    public static final String REFUND_MINOR_PROPERTY = "refund_minor";
    public static final String RECOVERED_COST_MINOR_PROPERTY = "recovered_cost_minor";
    public static final String CREATE_TIME_PROPERTY = "create_time";
    public static final String UPDATE_TIME_PROPERTY = "update_time";
    private SalesLine salesLine;

    private RefundStatus refundStatus;

    private String creditNumber;

    private LocalDate creditDate;

    private Integer returnedUnits;

    private Integer refundMinor;

    private Integer recoveredCostMinor;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;


    public SalesLine getSalesLine(){
        return this.salesLine;
    }

    public RefundStatus getRefundStatus(){
        return this.refundStatus;
    }

    public String getCreditNumber(){
        return this.creditNumber;
    }

    public LocalDate getCreditDate(){
        return this.creditDate;
    }

    public Integer getReturnedUnits(){
        return this.returnedUnits;
    }

    public Integer getRefundMinor(){
        return this.refundMinor;
    }

    public Integer getRecoveredCostMinor(){
        return this.recoveredCostMinor;
    }

    public LocalDateTime getCreateTime(){
        return this.createTime;
    }

    public LocalDateTime getUpdateTime(){
        return this.updateTime;
    }

    public ReturnCredit updateSalesLine(SalesLine salesLine){
        if(isPropertyLoaded(SALES_LINE_PROPERTY) && Objects.equals(this.salesLine, salesLine)){
            return this;
        }
        handleUpdate(SALES_LINE_PROPERTY, getSalesLine(), salesLine);
        this.salesLine = salesLine;
        return this;
    }

    protected ReturnCredit updateRefundStatus(RefundStatus refundStatus){
        if(isPropertyLoaded(REFUND_STATUS_PROPERTY) && Objects.equals(this.refundStatus, refundStatus)){
            return this;
        }
        handleUpdate(REFUND_STATUS_PROPERTY, getRefundStatus(), refundStatus);
        this.refundStatus = refundStatus;
        return this;
    }

    public ReturnCredit updateCreditNumber(String creditNumber){
        creditNumber = (creditNumber == null ? null : creditNumber.trim());
        if(isPropertyLoaded(CREDIT_NUMBER_PROPERTY) && Objects.equals(this.creditNumber, creditNumber)){
            return this;
        }
        handleUpdate(CREDIT_NUMBER_PROPERTY, getCreditNumber(), creditNumber);
        this.creditNumber = creditNumber;
        return this;
    }

    public ReturnCredit updateCreditDate(LocalDate creditDate){
        if(isPropertyLoaded(CREDIT_DATE_PROPERTY) && Objects.equals(this.creditDate, creditDate)){
            return this;
        }
        handleUpdate(CREDIT_DATE_PROPERTY, getCreditDate(), creditDate);
        this.creditDate = creditDate;
        return this;
    }

    public ReturnCredit updateReturnedUnits(Integer returnedUnits){
        if(isPropertyLoaded(RETURNED_UNITS_PROPERTY) && Objects.equals(this.returnedUnits, returnedUnits)){
            return this;
        }
        handleUpdate(RETURNED_UNITS_PROPERTY, getReturnedUnits(), returnedUnits);
        this.returnedUnits = returnedUnits;
        return this;
    }

    public ReturnCredit updateRefundMinor(Integer refundMinor){
        if(isPropertyLoaded(REFUND_MINOR_PROPERTY) && Objects.equals(this.refundMinor, refundMinor)){
            return this;
        }
        handleUpdate(REFUND_MINOR_PROPERTY, getRefundMinor(), refundMinor);
        this.refundMinor = refundMinor;
        return this;
    }

    public ReturnCredit updateRecoveredCostMinor(Integer recoveredCostMinor){
        if(isPropertyLoaded(RECOVERED_COST_MINOR_PROPERTY) && Objects.equals(this.recoveredCostMinor, recoveredCostMinor)){
            return this;
        }
        handleUpdate(RECOVERED_COST_MINOR_PROPERTY, getRecoveredCostMinor(), recoveredCostMinor);
        this.recoveredCostMinor = recoveredCostMinor;
        return this;
    }

    public ReturnCredit updateCreateTime(LocalDateTime createTime){
        if(isPropertyLoaded(CREATE_TIME_PROPERTY) && Objects.equals(this.createTime, createTime)){
            return this;
        }
        handleUpdate(CREATE_TIME_PROPERTY, getCreateTime(), createTime);
        this.createTime = createTime;
        return this;
    }

    public ReturnCredit updateUpdateTime(LocalDateTime updateTime){
        if(isPropertyLoaded(UPDATE_TIME_PROPERTY) && Objects.equals(this.updateTime, updateTime)){
            return this;
        }
        handleUpdate(UPDATE_TIME_PROPERTY, getUpdateTime(), updateTime);
        this.updateTime = updateTime;
        return this;
    }

    public boolean isRefundStatusRequested(){
        return Objects.equals(getRefundStatus(), Constants.REFUND_STATUS_REQUESTED);
    }

    public ReturnCredit updateRefundStatusToRequested(){
        return updateRefundStatus(Constants.REFUND_STATUS_REQUESTED);
    }
    public boolean isRefundStatusSettled(){
        return Objects.equals(getRefundStatus(), Constants.REFUND_STATUS_SETTLED);
    }

    public ReturnCredit updateRefundStatusToSettled(){
        return updateRefundStatus(Constants.REFUND_STATUS_SETTLED);
    }
    public boolean isRefundStatusRejected(){
        return Objects.equals(getRefundStatus(), Constants.REFUND_STATUS_REJECTED);
    }

    public ReturnCredit updateRefundStatusToRejected(){
        return updateRefundStatus(Constants.REFUND_STATUS_REJECTED);
    }

    public static ReturnCredit refer(Long id){
        ReturnCredit refer = new ReturnCredit();
        refer.__internalSet("id", id);
        refer.set$status(EntityStatus.REFER);
        return refer;
    }
    @Override
    public String typeName(){
        return INTERNAL_TYPE;
    }

    public ReturnCredit comment(String comment){
        this.setComment(comment);
        return this;
    }

    @Override
    @SuppressWarnings("unchecked")
    public Audited<ReturnCredit> auditAs(String action) {
        return new Audited<>(this, action);
    }

    // ===== Framework Internal: generated switch dispatch =====
    @Override
    @FrameworkInternal
    public void __internalSet(String property, Object value) {
        markPropertyLoaded(property);
        switch (property) {
            case SALES_LINE_PROPERTY: this.salesLine = (SalesLine) value; break;

            case REFUND_STATUS_PROPERTY: this.refundStatus = (RefundStatus) value; break;

            case CREDIT_NUMBER_PROPERTY: this.creditNumber = (value == null ? null : ((String)value).trim()); break;

            case CREDIT_DATE_PROPERTY: this.creditDate = (LocalDate) value; break;

            case RETURNED_UNITS_PROPERTY: this.returnedUnits = (Integer) value; break;

            case REFUND_MINOR_PROPERTY: this.refundMinor = (Integer) value; break;

            case RECOVERED_COST_MINOR_PROPERTY: this.recoveredCostMinor = (Integer) value; break;

            case CREATE_TIME_PROPERTY: this.createTime = (LocalDateTime) value; break;

            case UPDATE_TIME_PROPERTY: this.updateTime = (LocalDateTime) value; break;

            default: super.__internalSet(property, value);
        }
    }

    @Override
    @FrameworkInternal
    public Object __internalGet(String property) {
        switch (property) {
            case SALES_LINE_PROPERTY: return this.salesLine;
            case REFUND_STATUS_PROPERTY: return this.refundStatus;
            case CREDIT_NUMBER_PROPERTY: return this.creditNumber;
            case CREDIT_DATE_PROPERTY: return this.creditDate;
            case RETURNED_UNITS_PROPERTY: return this.returnedUnits;
            case REFUND_MINOR_PROPERTY: return this.refundMinor;
            case RECOVERED_COST_MINOR_PROPERTY: return this.recoveredCostMinor;
            case CREATE_TIME_PROPERTY: return this.createTime;
            case UPDATE_TIME_PROPERTY: return this.updateTime;
            default:
                // Presentation uses the installed Java member mapping; SQL and
                // hydration retain canonical names. These aliases only read.
                switch (property) {
                    case "salesLine": return this.salesLine;
                    case "refundStatus": return this.refundStatus;
                    case "creditNumber": return this.creditNumber;
                    case "creditDate": return this.creditDate;
                    case "returnedUnits": return this.returnedUnits;
                    case "refundMinor": return this.refundMinor;
                    case "recoveredCostMinor": return this.recoveredCostMinor;
                    case "createTime": return this.createTime;
                    case "updateTime": return this.updateTime;
                    default: return super.__internalGet(property);
                }
        }
    }

}