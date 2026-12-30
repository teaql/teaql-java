
package com.example.retailinsightservice.returncredit;

import com.example.retailinsightservice.Q;
import com.example.retailinsightservice.refundstatus.RefundStatus;
import com.example.retailinsightservice.refundstatus.RefundStatusRequest;
import com.example.retailinsightservice.salesline.SalesLine;
import com.example.retailinsightservice.salesline.SalesLineRequest;
import io.teaql.core.AggrFunction;
import io.teaql.core.BaseRequest;
import io.teaql.core.PropertyReference;
import io.teaql.core.SearchCriteria;
import io.teaql.core.SubQuerySearchCriteria;
import io.teaql.core.criteria.Operator;
import io.teaql.core.criteria.TwoOperatorCriteria;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Objects;

public class ReturnCreditRequest<T extends ReturnCredit> extends BaseRequest<T> {

    /**
     * @deprecated AI agents and business code must use the generated Q facade
     *             instead of constructing request builders directly.
     */
    @Deprecated
    @SuppressWarnings("unchecked")
    public ReturnCreditRequest(Class<T> returnType){
        this(returnType, () -> (T) new ReturnCredit());
    }

    protected ReturnCreditRequest(Class<T> returnType, java.util.function.Supplier<? extends T> factory){
        super(returnType, factory);
        selectId();
        selectVersion();
    }

    public ReturnCreditRequest<T> comment(String comment){
         super.internalComment(comment);
         return this;
    }

    /** Independent query graph; ordinary roll-up handles remain live. */
    @Override
    @SuppressWarnings("unchecked")
    public ReturnCreditRequest<T> copy(){
        return (ReturnCreditRequest<T>) super.copy();
    }

    @Override
    @SuppressWarnings("unchecked")
    protected io.teaql.core.BaseRequest<T> internalCopyTarget(){
        return new ReturnCreditRequest<>((Class<T>) returnType(), this::internalNewEntity);
    }

    // purpose() 继承自 BaseRequest，返回 ExecutableRequest（终结方法）

    public ReturnCreditRequest<T> returnType(Class<? extends T> returnType){
        super.setReturnType(returnType);
        return this;
    }

    public ReturnCreditRequest<T> enableAggregationCache(long cacheExpiredMillis){
        super.enableAggregationCache();
        super.aggregateCacheTime(cacheExpiredMillis);
        return this;
    }

    public ReturnCreditRequest<T> enableAggregationCache(){
        return enableAggregationCache(0l);
    }


    public ReturnCreditRequest<T> propagateAggregationCache(long cacheExpiredMillis){
        super.propagateAggregationCache(cacheExpiredMillis);
        return this;
    }

    /**
     * Accept best-effort stateful seek optimization for browsing consecutive pages.
     * Do not use this for business processing that must visit every row exactly once.
     */
    public ReturnCreditRequest<T> optimizeForContinuousPageFetch(){
        super.optimizeForContinuousPageFetch();
        return this;
    }

    public ReturnCreditRequest<T> optimizeForContinuousPageFetch(String namespace, int ttlSeconds){
        super.optimizeForContinuousPageFetch(namespace, ttlSeconds);
        return this;
    }

    public ReturnCreditRequest<T> optimizePaginationWithIdSet(){
        super.optimizePaginationWithIdSet();
        return this;
    }

    public ReturnCreditRequest<T> optimizePaginationWithIdSet(
            String namespace, int ttlSeconds, int maxIds){
        super.optimizePaginationWithIdSet(namespace, ttlSeconds, maxIds);
        return this;
    }

    public ReturnCreditRequest<T> topNProbeParentThreshold(int threshold){
        super.topNProbeParentThreshold(threshold);
        return this;
    }

    public ReturnCreditRequest<T> appendSearchCriteria(SearchCriteria searchCriteria){
        return (ReturnCreditRequest<T>)super.appendSearchCriteria(searchCriteria);
    }

    public ReturnCreditRequest<T> filter(String property1, Operator operator, String property2){
        return appendSearchCriteria(new TwoOperatorCriteria(operator, new PropertyReference(property1), new PropertyReference(property2)));
    }


    public ReturnCreditRequest<T> matchingAnyOf(ReturnCreditRequest returnCredit){
        super.internalMatchAny(returnCredit);
        return this;
    }

    public ReturnCreditRequest<T> matchingIdsOf(ReturnCreditRequest<?> request){
        Objects.requireNonNull(request, "matching request");
        return appendSearchCriteria(new SubQuerySearchCriteria(
                ReturnCredit.ID_PROPERTY, request, ReturnCredit.ID_PROPERTY));
    }

    public ReturnCreditRequest<T> enhanceChildrenIfNeeded(){
        return this;
    }

    public ReturnCreditRequest<T> withDeletedRows(){
        super.withDeletedRows();
        return this;
    }

    public ReturnCreditRequest<T> deletedRowsOnly(){
        super.deletedRowsOnly();
        return this;
    }

    public ReturnCreditRequest<T> selectSelf(){
        super.selectSelf();
        return selectId().selectSalesLineIdOnly().selectRefundStatusIdOnly().selectCreditNumber().selectCreditDate().selectReturnedUnits().selectRefundMinor().selectRecoveredCostMinor().selectCreateTime().selectUpdateTime().selectVersion();
    }

    public ReturnCreditRequest<T> selectSelfFields(){
        return selectSelf();
    }

    public ReturnCreditRequest<T> selectSelfWithoutParent(){
        selectId();
        selectVersion();
        selectProperty(ReturnCredit.ID_PROPERTY);
        selectProperty(ReturnCredit.SALES_LINE_PROPERTY);
        selectProperty(ReturnCredit.REFUND_STATUS_PROPERTY);
        selectProperty(ReturnCredit.CREDIT_NUMBER_PROPERTY);
        selectProperty(ReturnCredit.CREDIT_DATE_PROPERTY);
        selectProperty(ReturnCredit.RETURNED_UNITS_PROPERTY);
        selectProperty(ReturnCredit.REFUND_MINOR_PROPERTY);
        selectProperty(ReturnCredit.RECOVERED_COST_MINOR_PROPERTY);
        selectProperty(ReturnCredit.CREATE_TIME_PROPERTY);
        selectProperty(ReturnCredit.UPDATE_TIME_PROPERTY);
        selectProperty(ReturnCredit.VERSION_PROPERTY);
        return this;
    }

    public ReturnCreditRequest<T> selectAll(){
        super.selectAll();
        return selectId().selectSalesLine().selectRefundStatus().selectCreditNumber().selectCreditDate().selectReturnedUnits().selectRefundMinor().selectRecoveredCostMinor().selectCreateTime().selectUpdateTime().selectVersion();
    }

    public ReturnCreditRequest<T> selectChildren(){
        super.selectAny();
        return selectId().selectSalesLine().selectRefundStatus().selectCreditNumber().selectCreditDate().selectReturnedUnits().selectRefundMinor().selectRecoveredCostMinor().selectCreateTime().selectUpdateTime().selectVersion();
    }


    public ReturnCreditRequest<T> selectId(){
       selectProperty(ReturnCredit.ID_PROPERTY);
       return this;
    }

    /**
     * fill the id with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  id) to fetch id property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public ReturnCreditRequest<T> unselectId(){
       unselectProperty(ReturnCredit.ID_PROPERTY);
       return this;
    }
    public ReturnCreditRequest<T> selectSalesLineIdOnly(){
       selectProperty(ReturnCredit.SALES_LINE_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> selectSalesLine(){
        return selectSalesLineWith(Q.salesLines().unlimited().selectSelf());
    }

    public ReturnCreditRequest<T> selectSalesLineWith(SalesLineRequest salesLine){
       selectProperty(ReturnCredit.SALES_LINE_PROPERTY);
       enhanceRelation(ReturnCredit.SALES_LINE_PROPERTY, salesLine,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectSalesLineWith", null, ReturnCredit.SALES_LINE_PROPERTY));
       return this;
    }

    public ReturnCreditRequest<T> unselectSalesLine(){
       unselectProperty(ReturnCredit.SALES_LINE_PROPERTY);
       return this;
    }
    public ReturnCreditRequest<T> selectRefundStatusIdOnly(){
       selectProperty(ReturnCredit.REFUND_STATUS_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> selectRefundStatus(){
        return selectRefundStatusWith(Q.refundStatuses().unlimited().selectSelf());
    }

    public ReturnCreditRequest<T> selectRefundStatusWith(RefundStatusRequest refundStatus){
       selectProperty(ReturnCredit.REFUND_STATUS_PROPERTY);
       enhanceRelation(ReturnCredit.REFUND_STATUS_PROPERTY, refundStatus,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectRefundStatusWith", null, ReturnCredit.REFUND_STATUS_PROPERTY));
       return this;
    }

    public ReturnCreditRequest<T> unselectRefundStatus(){
       unselectProperty(ReturnCredit.REFUND_STATUS_PROPERTY);
       return this;
    }
    public ReturnCreditRequest<T> selectCreditNumber(){
       selectProperty(ReturnCredit.CREDIT_NUMBER_PROPERTY);
       return this;
    }

    /**
     * fill the creditNumber with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  creditNumber) to fetch creditNumber property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public ReturnCreditRequest<T> unselectCreditNumber(){
       unselectProperty(ReturnCredit.CREDIT_NUMBER_PROPERTY);
       return this;
    }
    public ReturnCreditRequest<T> selectCreditDate(){
       selectProperty(ReturnCredit.CREDIT_DATE_PROPERTY);
       return this;
    }

    /**
     * fill the creditDate with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  creditDate) to fetch creditDate property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public ReturnCreditRequest<T> unselectCreditDate(){
       unselectProperty(ReturnCredit.CREDIT_DATE_PROPERTY);
       return this;
    }
    public ReturnCreditRequest<T> selectReturnedUnits(){
       selectProperty(ReturnCredit.RETURNED_UNITS_PROPERTY);
       return this;
    }

    /**
     * fill the returnedUnits with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  returnedUnits) to fetch returnedUnits property.
     * @param rawSqlSegment  customized rawSqlSegment
     */


    /**
     * fill the returnedUnits with customized aggrFunction, TEAQL uses ({aggrFunction}(returnedUnits) AS returnedUnits to fetch returnedUnits property.
     * @param aggrFunction  aggrFunction
     */
    public ReturnCreditRequest<T> selectReturnedUnits(AggrFunction aggrFunction){
       selectProperty(ReturnCredit.RETURNED_UNITS_PROPERTY, aggrFunction);
       return this;
    }


    public ReturnCreditRequest<T> unselectReturnedUnits(){
       unselectProperty(ReturnCredit.RETURNED_UNITS_PROPERTY);
       return this;
    }
    public ReturnCreditRequest<T> selectRefundMinor(){
       selectProperty(ReturnCredit.REFUND_MINOR_PROPERTY);
       return this;
    }

    /**
     * fill the refundMinor with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  refundMinor) to fetch refundMinor property.
     * @param rawSqlSegment  customized rawSqlSegment
     */


    /**
     * fill the refundMinor with customized aggrFunction, TEAQL uses ({aggrFunction}(refundMinor) AS refundMinor to fetch refundMinor property.
     * @param aggrFunction  aggrFunction
     */
    public ReturnCreditRequest<T> selectRefundMinor(AggrFunction aggrFunction){
       selectProperty(ReturnCredit.REFUND_MINOR_PROPERTY, aggrFunction);
       return this;
    }


    public ReturnCreditRequest<T> unselectRefundMinor(){
       unselectProperty(ReturnCredit.REFUND_MINOR_PROPERTY);
       return this;
    }
    public ReturnCreditRequest<T> selectRecoveredCostMinor(){
       selectProperty(ReturnCredit.RECOVERED_COST_MINOR_PROPERTY);
       return this;
    }

    /**
     * fill the recoveredCostMinor with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  recoveredCostMinor) to fetch recoveredCostMinor property.
     * @param rawSqlSegment  customized rawSqlSegment
     */


    /**
     * fill the recoveredCostMinor with customized aggrFunction, TEAQL uses ({aggrFunction}(recoveredCostMinor) AS recoveredCostMinor to fetch recoveredCostMinor property.
     * @param aggrFunction  aggrFunction
     */
    public ReturnCreditRequest<T> selectRecoveredCostMinor(AggrFunction aggrFunction){
       selectProperty(ReturnCredit.RECOVERED_COST_MINOR_PROPERTY, aggrFunction);
       return this;
    }


    public ReturnCreditRequest<T> unselectRecoveredCostMinor(){
       unselectProperty(ReturnCredit.RECOVERED_COST_MINOR_PROPERTY);
       return this;
    }
    public ReturnCreditRequest<T> selectCreateTime(){
       selectProperty(ReturnCredit.CREATE_TIME_PROPERTY);
       return this;
    }

    /**
     * fill the createTime with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  createTime) to fetch createTime property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public ReturnCreditRequest<T> unselectCreateTime(){
       unselectProperty(ReturnCredit.CREATE_TIME_PROPERTY);
       return this;
    }
    public ReturnCreditRequest<T> selectUpdateTime(){
       selectProperty(ReturnCredit.UPDATE_TIME_PROPERTY);
       return this;
    }

    /**
     * fill the updateTime with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  updateTime) to fetch updateTime property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public ReturnCreditRequest<T> unselectUpdateTime(){
       unselectProperty(ReturnCredit.UPDATE_TIME_PROPERTY);
       return this;
    }
    public ReturnCreditRequest<T> selectVersion(){
       selectProperty(ReturnCredit.VERSION_PROPERTY);
       return this;
    }

    /**
     * fill the version with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  version) to fetch version property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public ReturnCreditRequest<T> unselectVersion(){
       unselectProperty(ReturnCredit.VERSION_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> withId(Operator operator, Object... values){
       return appendSearchCriteria(createIdCriteria(operator, values));
    }

    public SearchCriteria createIdCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(ReturnCredit.ID_PROPERTY, operator, values);
    }

    public ReturnCreditRequest<T> withIdIsNot(Long id){
       return withId(Operator.NOT_EQUAL, id);
    }

    public ReturnCreditRequest<T> withIdIn(Long... id){
       return withId(Operator.IN, (Object[])id);
    }

    public ReturnCreditRequest<T> withIdNotIn(Long... id){
       return withId(Operator.NOT_IN, (Object[])id);
    }
    public ReturnCreditRequest<T> withIdIs(Long id){
       return withId(Operator.EQUAL, id);
    }



    public ReturnCreditRequest<T> filterBySalesLine(SalesLine... salesLine){
      if (salesLine == null || salesLine.length == 0) {
        throw new IllegalArgumentException("filterBySalesLine parameter salesLine cannot be empty");
      }
      return appendSearchCriteria(createSalesLineCriteria(Operator.EQUAL, (Object[])salesLine));
    }

    public ReturnCreditRequest<T> withSalesLine(Operator operator, Object... values){
       return appendSearchCriteria(createSalesLineCriteria(operator, values));
    }

    public ReturnCreditRequest<T> withSalesLineIsUnknown(){
       return withSalesLine(Operator.IS_NULL);
    }

    public ReturnCreditRequest<T> withSalesLineIsKnown(){
       return withSalesLine(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createSalesLineCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(ReturnCredit.SALES_LINE_PROPERTY, operator, values);
    }

    public ReturnCreditRequest<T> filterBySalesLine(Long salesLine){
      if(salesLine == null){
         return this;
      }
      return withSalesLine(Operator.EQUAL, salesLine);
    }
    public ReturnCreditRequest<T> withSalesLineMatching(SalesLineRequest salesLine){
       return appendSearchCriteria(new SubQuerySearchCriteria(ReturnCredit.SALES_LINE_PROPERTY, salesLine, SalesLine.ID_PROPERTY));
    }

    public ReturnCreditRequest<T> withoutSalesLineMatching(SalesLineRequest salesLine){
       return appendSearchCriteria(SearchCriteria.not(
           new SubQuerySearchCriteria(ReturnCredit.SALES_LINE_PROPERTY, salesLine, SalesLine.ID_PROPERTY)));
    }

    public ReturnCreditRequest<T> filterByRefundStatus(RefundStatus... refundStatus){
      if (refundStatus == null || refundStatus.length == 0) {
        throw new IllegalArgumentException("filterByRefundStatus parameter refundStatus cannot be empty");
      }
      return appendSearchCriteria(createRefundStatusCriteria(Operator.EQUAL, (Object[])refundStatus));
    }

    public ReturnCreditRequest<T> withRefundStatus(Operator operator, Object... values){
       return appendSearchCriteria(createRefundStatusCriteria(operator, values));
    }

    public ReturnCreditRequest<T> withRefundStatusIsUnknown(){
       return withRefundStatus(Operator.IS_NULL);
    }

    public ReturnCreditRequest<T> withRefundStatusIsKnown(){
       return withRefundStatus(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createRefundStatusCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(ReturnCredit.REFUND_STATUS_PROPERTY, operator, values);
    }

    public ReturnCreditRequest<T> filterByRefundStatus(Long refundStatus){
      if(refundStatus == null){
         return this;
      }
      return withRefundStatus(Operator.EQUAL, refundStatus);
    }
    public ReturnCreditRequest<T> withRefundStatusMatching(RefundStatusRequest refundStatus){
       return appendSearchCriteria(new SubQuerySearchCriteria(ReturnCredit.REFUND_STATUS_PROPERTY, refundStatus, RefundStatus.ID_PROPERTY));
    }

    public ReturnCreditRequest<T> withoutRefundStatusMatching(RefundStatusRequest refundStatus){
       return appendSearchCriteria(SearchCriteria.not(
           new SubQuerySearchCriteria(ReturnCredit.REFUND_STATUS_PROPERTY, refundStatus, RefundStatus.ID_PROPERTY)));
    }

    public ReturnCreditRequest<T> filterByCreditNumber(String... creditNumber){
      if (creditNumber == null || creditNumber.length == 0) {
        throw new IllegalArgumentException("filterByCreditNumber parameter creditNumber cannot be empty");
      }
      return appendSearchCriteria(createCreditNumberCriteria(Operator.EQUAL, (Object[])creditNumber));
    }

    public ReturnCreditRequest<T> withCreditNumber(Operator operator, Object... values){
       return appendSearchCriteria(createCreditNumberCriteria(operator, values));
    }

    public ReturnCreditRequest<T> withCreditNumberIsUnknown(){
       return withCreditNumber(Operator.IS_NULL);
    }

    public ReturnCreditRequest<T> withCreditNumberIsKnown(){
       return withCreditNumber(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createCreditNumberCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(ReturnCredit.CREDIT_NUMBER_PROPERTY, operator, values);
    }

    public ReturnCreditRequest<T> withCreditNumberIsNot(String creditNumber){
       return withCreditNumber(Operator.NOT_EQUAL, creditNumber);
    }

    public ReturnCreditRequest<T> withCreditNumberIn(String... creditNumber){
       return withCreditNumber(Operator.IN, (Object[])creditNumber);
    }

    public ReturnCreditRequest<T> withCreditNumberNotIn(String... creditNumber){
       return withCreditNumber(Operator.NOT_IN, (Object[])creditNumber);
    }
    public ReturnCreditRequest<T> withCreditNumberGreaterThan(String creditNumber){
       return withCreditNumber(Operator.GREATER_THAN, creditNumber);
    }

    public ReturnCreditRequest<T> withCreditNumberGreaterThanOrEqualTo(String creditNumber){
       return withCreditNumber(Operator.GREATER_THAN_OR_EQUAL, creditNumber);
    }

    public ReturnCreditRequest<T> withCreditNumberLessThan(String creditNumber){
       return withCreditNumber(Operator.LESS_THAN, creditNumber);
    }

    public ReturnCreditRequest<T> withCreditNumberLessThanOrEqualTo(String creditNumber){
       return withCreditNumber(Operator.LESS_THAN_OR_EQUAL, creditNumber);
    }

    public ReturnCreditRequest<T> withCreditNumberBetween(String startOfCreditNumber, String endOfCreditNumber){
       return withCreditNumber(Operator.BETWEEN, startOfCreditNumber, endOfCreditNumber);
    }
    public ReturnCreditRequest<T> withCreditNumberStartingWith(String creditNumber){
       return withCreditNumber(Operator.BEGIN_WITH, creditNumber);
    }
    public ReturnCreditRequest<T> withCreditNumberContaining(String creditNumber){
       return withCreditNumber(Operator.CONTAIN, creditNumber);
    }

    public ReturnCreditRequest<T> withCreditNumberNotContaining(String creditNumber){
       return withCreditNumber(Operator.NOT_CONTAIN, creditNumber);
    }

    public ReturnCreditRequest<T> withCreditNumberNotStartingWith(String creditNumber){
       return withCreditNumber(Operator.NOT_BEGIN_WITH, creditNumber);
    }

    public ReturnCreditRequest<T> withCreditNumberEndingWith(String creditNumber){
       return withCreditNumber(Operator.END_WITH, creditNumber);
    }

    public ReturnCreditRequest<T> withCreditNumberNotEndingWith(String creditNumber){
       return withCreditNumber(Operator.NOT_END_WITH, creditNumber);
    }

    public ReturnCreditRequest<T> withCreditNumberIs(String creditNumber){
       return withCreditNumber(Operator.EQUAL, creditNumber);
    }

    public ReturnCreditRequest<T> withCreditNumberSoundingLike(String creditNumber){
       return withCreditNumber(Operator.SOUNDS_LIKE, creditNumber);
    }



    public ReturnCreditRequest<T> filterByCreditDate(LocalDate... creditDate){
      if (creditDate == null || creditDate.length == 0) {
        throw new IllegalArgumentException("filterByCreditDate parameter creditDate cannot be empty");
      }
      return appendSearchCriteria(createCreditDateCriteria(Operator.EQUAL, (Object[])creditDate));
    }

    public ReturnCreditRequest<T> withCreditDate(Operator operator, Object... values){
       return appendSearchCriteria(createCreditDateCriteria(operator, values));
    }

    public ReturnCreditRequest<T> withCreditDateIsUnknown(){
       return withCreditDate(Operator.IS_NULL);
    }

    public ReturnCreditRequest<T> withCreditDateIsKnown(){
       return withCreditDate(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createCreditDateCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(ReturnCredit.CREDIT_DATE_PROPERTY, operator, values);
    }

    public ReturnCreditRequest<T> withCreditDateIs(LocalDate creditDate){
       return withCreditDate(Operator.EQUAL, creditDate);
    }

    public ReturnCreditRequest<T> withCreditDateIsNot(LocalDate creditDate){
       return withCreditDate(Operator.NOT_EQUAL, creditDate);
    }

    public ReturnCreditRequest<T> withCreditDateIn(LocalDate... creditDate){
       return withCreditDate(Operator.IN, (Object[])creditDate);
    }

    public ReturnCreditRequest<T> withCreditDateNotIn(LocalDate... creditDate){
       return withCreditDate(Operator.NOT_IN, (Object[])creditDate);
    }
    public ReturnCreditRequest<T> withCreditDateGreaterThan(LocalDate creditDate){
       return withCreditDate(Operator.GREATER_THAN, creditDate);
    }

    public ReturnCreditRequest<T> withCreditDateGreaterThanOrEqualTo(LocalDate creditDate){
       return withCreditDate(Operator.GREATER_THAN_OR_EQUAL, creditDate);
    }

    public ReturnCreditRequest<T> withCreditDateLessThan(LocalDate creditDate){
       return withCreditDate(Operator.LESS_THAN, creditDate);
    }

    public ReturnCreditRequest<T> withCreditDateLessThanOrEqualTo(LocalDate creditDate){
       return withCreditDate(Operator.LESS_THAN_OR_EQUAL, creditDate);
    }

    public ReturnCreditRequest<T> withCreditDateBetween(LocalDate startOfCreditDate, LocalDate endOfCreditDate){
       return withCreditDate(Operator.BETWEEN, startOfCreditDate, endOfCreditDate);
    }
    public ReturnCreditRequest<T> withCreditDateBefore(LocalDate creditDate){
       return withCreditDate(Operator.LESS_THAN, creditDate);
    }

    public ReturnCreditRequest<T> withCreditDateBefore(Date creditDate){
       return withCreditDate(Operator.LESS_THAN, creditDate);
    }

    public ReturnCreditRequest<T> withCreditDateAfter(LocalDate creditDate){
       return withCreditDate(Operator.GREATER_THAN, creditDate);
    }

    public ReturnCreditRequest<T> withCreditDateAfter(Date creditDate){
       return withCreditDate(Operator.GREATER_THAN, creditDate);
    }

    public ReturnCreditRequest<T> withCreditDateBetween(Date startOfCreditDate, Date endOfCreditDate){
       return withCreditDate(Operator.BETWEEN, startOfCreditDate, endOfCreditDate);
    }




    public ReturnCreditRequest<T> filterByReturnedUnits(Integer... returnedUnits){
      if (returnedUnits == null || returnedUnits.length == 0) {
        throw new IllegalArgumentException("filterByReturnedUnits parameter returnedUnits cannot be empty");
      }
      return appendSearchCriteria(createReturnedUnitsCriteria(Operator.EQUAL, (Object[])returnedUnits));
    }

    public ReturnCreditRequest<T> withReturnedUnits(Operator operator, Object... values){
       return appendSearchCriteria(createReturnedUnitsCriteria(operator, values));
    }

    public ReturnCreditRequest<T> withReturnedUnitsIsUnknown(){
       return withReturnedUnits(Operator.IS_NULL);
    }

    public ReturnCreditRequest<T> withReturnedUnitsIsKnown(){
       return withReturnedUnits(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createReturnedUnitsCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(ReturnCredit.RETURNED_UNITS_PROPERTY, operator, values);
    }

    public ReturnCreditRequest<T> withReturnedUnitsIs(Integer returnedUnits){
       return withReturnedUnits(Operator.EQUAL, returnedUnits);
    }

    public ReturnCreditRequest<T> withReturnedUnitsIsNot(Integer returnedUnits){
       return withReturnedUnits(Operator.NOT_EQUAL, returnedUnits);
    }

    public ReturnCreditRequest<T> withReturnedUnitsIn(Integer... returnedUnits){
       return withReturnedUnits(Operator.IN, (Object[])returnedUnits);
    }

    public ReturnCreditRequest<T> withReturnedUnitsNotIn(Integer... returnedUnits){
       return withReturnedUnits(Operator.NOT_IN, (Object[])returnedUnits);
    }
    public ReturnCreditRequest<T> withReturnedUnitsGreaterThan(Integer returnedUnits){
       return withReturnedUnits(Operator.GREATER_THAN, returnedUnits);
    }

    public ReturnCreditRequest<T> withReturnedUnitsGreaterThanOrEqualTo(Integer returnedUnits){
       return withReturnedUnits(Operator.GREATER_THAN_OR_EQUAL, returnedUnits);
    }

    public ReturnCreditRequest<T> withReturnedUnitsLessThan(Integer returnedUnits){
       return withReturnedUnits(Operator.LESS_THAN, returnedUnits);
    }

    public ReturnCreditRequest<T> withReturnedUnitsLessThanOrEqualTo(Integer returnedUnits){
       return withReturnedUnits(Operator.LESS_THAN_OR_EQUAL, returnedUnits);
    }

    public ReturnCreditRequest<T> withReturnedUnitsBetween(Integer startOfReturnedUnits, Integer endOfReturnedUnits){
       return withReturnedUnits(Operator.BETWEEN, startOfReturnedUnits, endOfReturnedUnits);
    }



    public ReturnCreditRequest<T> filterByRefundMinor(Integer... refundMinor){
      if (refundMinor == null || refundMinor.length == 0) {
        throw new IllegalArgumentException("filterByRefundMinor parameter refundMinor cannot be empty");
      }
      return appendSearchCriteria(createRefundMinorCriteria(Operator.EQUAL, (Object[])refundMinor));
    }

    public ReturnCreditRequest<T> withRefundMinor(Operator operator, Object... values){
       return appendSearchCriteria(createRefundMinorCriteria(operator, values));
    }

    public ReturnCreditRequest<T> withRefundMinorIsUnknown(){
       return withRefundMinor(Operator.IS_NULL);
    }

    public ReturnCreditRequest<T> withRefundMinorIsKnown(){
       return withRefundMinor(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createRefundMinorCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(ReturnCredit.REFUND_MINOR_PROPERTY, operator, values);
    }

    public ReturnCreditRequest<T> withRefundMinorIs(Integer refundMinor){
       return withRefundMinor(Operator.EQUAL, refundMinor);
    }

    public ReturnCreditRequest<T> withRefundMinorIsNot(Integer refundMinor){
       return withRefundMinor(Operator.NOT_EQUAL, refundMinor);
    }

    public ReturnCreditRequest<T> withRefundMinorIn(Integer... refundMinor){
       return withRefundMinor(Operator.IN, (Object[])refundMinor);
    }

    public ReturnCreditRequest<T> withRefundMinorNotIn(Integer... refundMinor){
       return withRefundMinor(Operator.NOT_IN, (Object[])refundMinor);
    }
    public ReturnCreditRequest<T> withRefundMinorGreaterThan(Integer refundMinor){
       return withRefundMinor(Operator.GREATER_THAN, refundMinor);
    }

    public ReturnCreditRequest<T> withRefundMinorGreaterThanOrEqualTo(Integer refundMinor){
       return withRefundMinor(Operator.GREATER_THAN_OR_EQUAL, refundMinor);
    }

    public ReturnCreditRequest<T> withRefundMinorLessThan(Integer refundMinor){
       return withRefundMinor(Operator.LESS_THAN, refundMinor);
    }

    public ReturnCreditRequest<T> withRefundMinorLessThanOrEqualTo(Integer refundMinor){
       return withRefundMinor(Operator.LESS_THAN_OR_EQUAL, refundMinor);
    }

    public ReturnCreditRequest<T> withRefundMinorBetween(Integer startOfRefundMinor, Integer endOfRefundMinor){
       return withRefundMinor(Operator.BETWEEN, startOfRefundMinor, endOfRefundMinor);
    }



    public ReturnCreditRequest<T> filterByRecoveredCostMinor(Integer... recoveredCostMinor){
      if (recoveredCostMinor == null || recoveredCostMinor.length == 0) {
        throw new IllegalArgumentException("filterByRecoveredCostMinor parameter recoveredCostMinor cannot be empty");
      }
      return appendSearchCriteria(createRecoveredCostMinorCriteria(Operator.EQUAL, (Object[])recoveredCostMinor));
    }

    public ReturnCreditRequest<T> withRecoveredCostMinor(Operator operator, Object... values){
       return appendSearchCriteria(createRecoveredCostMinorCriteria(operator, values));
    }

    public ReturnCreditRequest<T> withRecoveredCostMinorIsUnknown(){
       return withRecoveredCostMinor(Operator.IS_NULL);
    }

    public ReturnCreditRequest<T> withRecoveredCostMinorIsKnown(){
       return withRecoveredCostMinor(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createRecoveredCostMinorCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(ReturnCredit.RECOVERED_COST_MINOR_PROPERTY, operator, values);
    }

    public ReturnCreditRequest<T> withRecoveredCostMinorIs(Integer recoveredCostMinor){
       return withRecoveredCostMinor(Operator.EQUAL, recoveredCostMinor);
    }

    public ReturnCreditRequest<T> withRecoveredCostMinorIsNot(Integer recoveredCostMinor){
       return withRecoveredCostMinor(Operator.NOT_EQUAL, recoveredCostMinor);
    }

    public ReturnCreditRequest<T> withRecoveredCostMinorIn(Integer... recoveredCostMinor){
       return withRecoveredCostMinor(Operator.IN, (Object[])recoveredCostMinor);
    }

    public ReturnCreditRequest<T> withRecoveredCostMinorNotIn(Integer... recoveredCostMinor){
       return withRecoveredCostMinor(Operator.NOT_IN, (Object[])recoveredCostMinor);
    }
    public ReturnCreditRequest<T> withRecoveredCostMinorGreaterThan(Integer recoveredCostMinor){
       return withRecoveredCostMinor(Operator.GREATER_THAN, recoveredCostMinor);
    }

    public ReturnCreditRequest<T> withRecoveredCostMinorGreaterThanOrEqualTo(Integer recoveredCostMinor){
       return withRecoveredCostMinor(Operator.GREATER_THAN_OR_EQUAL, recoveredCostMinor);
    }

    public ReturnCreditRequest<T> withRecoveredCostMinorLessThan(Integer recoveredCostMinor){
       return withRecoveredCostMinor(Operator.LESS_THAN, recoveredCostMinor);
    }

    public ReturnCreditRequest<T> withRecoveredCostMinorLessThanOrEqualTo(Integer recoveredCostMinor){
       return withRecoveredCostMinor(Operator.LESS_THAN_OR_EQUAL, recoveredCostMinor);
    }

    public ReturnCreditRequest<T> withRecoveredCostMinorBetween(Integer startOfRecoveredCostMinor, Integer endOfRecoveredCostMinor){
       return withRecoveredCostMinor(Operator.BETWEEN, startOfRecoveredCostMinor, endOfRecoveredCostMinor);
    }



    public ReturnCreditRequest<T> filterByCreateTime(LocalDateTime... createTime){
      if (createTime == null || createTime.length == 0) {
        throw new IllegalArgumentException("filterByCreateTime parameter createTime cannot be empty");
      }
      return appendSearchCriteria(createCreateTimeCriteria(Operator.EQUAL, (Object[])createTime));
    }

    public ReturnCreditRequest<T> withCreateTime(Operator operator, Object... values){
       return appendSearchCriteria(createCreateTimeCriteria(operator, values));
    }

    public ReturnCreditRequest<T> withCreateTimeIsUnknown(){
       return withCreateTime(Operator.IS_NULL);
    }

    public ReturnCreditRequest<T> withCreateTimeIsKnown(){
       return withCreateTime(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createCreateTimeCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(ReturnCredit.CREATE_TIME_PROPERTY, operator, values);
    }

    public ReturnCreditRequest<T> withCreateTimeIs(LocalDateTime createTime){
       return withCreateTime(Operator.EQUAL, createTime);
    }

    public ReturnCreditRequest<T> withCreateTimeIsNot(LocalDateTime createTime){
       return withCreateTime(Operator.NOT_EQUAL, createTime);
    }

    public ReturnCreditRequest<T> withCreateTimeIn(LocalDateTime... createTime){
       return withCreateTime(Operator.IN, (Object[])createTime);
    }

    public ReturnCreditRequest<T> withCreateTimeNotIn(LocalDateTime... createTime){
       return withCreateTime(Operator.NOT_IN, (Object[])createTime);
    }
    public ReturnCreditRequest<T> withCreateTimeGreaterThan(LocalDateTime createTime){
       return withCreateTime(Operator.GREATER_THAN, createTime);
    }

    public ReturnCreditRequest<T> withCreateTimeGreaterThanOrEqualTo(LocalDateTime createTime){
       return withCreateTime(Operator.GREATER_THAN_OR_EQUAL, createTime);
    }

    public ReturnCreditRequest<T> withCreateTimeLessThan(LocalDateTime createTime){
       return withCreateTime(Operator.LESS_THAN, createTime);
    }

    public ReturnCreditRequest<T> withCreateTimeLessThanOrEqualTo(LocalDateTime createTime){
       return withCreateTime(Operator.LESS_THAN_OR_EQUAL, createTime);
    }

    public ReturnCreditRequest<T> withCreateTimeBetween(LocalDateTime startOfCreateTime, LocalDateTime endOfCreateTime){
       return withCreateTime(Operator.BETWEEN, startOfCreateTime, endOfCreateTime);
    }
    public ReturnCreditRequest<T> withCreateTimeBefore(LocalDateTime createTime){
       return withCreateTime(Operator.LESS_THAN, createTime);
    }

    public ReturnCreditRequest<T> withCreateTimeBefore(Date createTime){
       return withCreateTime(Operator.LESS_THAN, createTime);
    }

    public ReturnCreditRequest<T> withCreateTimeAfter(LocalDateTime createTime){
       return withCreateTime(Operator.GREATER_THAN, createTime);
    }

    public ReturnCreditRequest<T> withCreateTimeAfter(Date createTime){
       return withCreateTime(Operator.GREATER_THAN, createTime);
    }

    public ReturnCreditRequest<T> withCreateTimeBetween(Date startOfCreateTime, Date endOfCreateTime){
       return withCreateTime(Operator.BETWEEN, startOfCreateTime, endOfCreateTime);
    }




    public ReturnCreditRequest<T> filterByUpdateTime(LocalDateTime... updateTime){
      if (updateTime == null || updateTime.length == 0) {
        throw new IllegalArgumentException("filterByUpdateTime parameter updateTime cannot be empty");
      }
      return appendSearchCriteria(createUpdateTimeCriteria(Operator.EQUAL, (Object[])updateTime));
    }

    public ReturnCreditRequest<T> withUpdateTime(Operator operator, Object... values){
       return appendSearchCriteria(createUpdateTimeCriteria(operator, values));
    }

    public ReturnCreditRequest<T> withUpdateTimeIsUnknown(){
       return withUpdateTime(Operator.IS_NULL);
    }

    public ReturnCreditRequest<T> withUpdateTimeIsKnown(){
       return withUpdateTime(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createUpdateTimeCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(ReturnCredit.UPDATE_TIME_PROPERTY, operator, values);
    }

    public ReturnCreditRequest<T> withUpdateTimeIs(LocalDateTime updateTime){
       return withUpdateTime(Operator.EQUAL, updateTime);
    }

    public ReturnCreditRequest<T> withUpdateTimeIsNot(LocalDateTime updateTime){
       return withUpdateTime(Operator.NOT_EQUAL, updateTime);
    }

    public ReturnCreditRequest<T> withUpdateTimeIn(LocalDateTime... updateTime){
       return withUpdateTime(Operator.IN, (Object[])updateTime);
    }

    public ReturnCreditRequest<T> withUpdateTimeNotIn(LocalDateTime... updateTime){
       return withUpdateTime(Operator.NOT_IN, (Object[])updateTime);
    }
    public ReturnCreditRequest<T> withUpdateTimeGreaterThan(LocalDateTime updateTime){
       return withUpdateTime(Operator.GREATER_THAN, updateTime);
    }

    public ReturnCreditRequest<T> withUpdateTimeGreaterThanOrEqualTo(LocalDateTime updateTime){
       return withUpdateTime(Operator.GREATER_THAN_OR_EQUAL, updateTime);
    }

    public ReturnCreditRequest<T> withUpdateTimeLessThan(LocalDateTime updateTime){
       return withUpdateTime(Operator.LESS_THAN, updateTime);
    }

    public ReturnCreditRequest<T> withUpdateTimeLessThanOrEqualTo(LocalDateTime updateTime){
       return withUpdateTime(Operator.LESS_THAN_OR_EQUAL, updateTime);
    }

    public ReturnCreditRequest<T> withUpdateTimeBetween(LocalDateTime startOfUpdateTime, LocalDateTime endOfUpdateTime){
       return withUpdateTime(Operator.BETWEEN, startOfUpdateTime, endOfUpdateTime);
    }
    public ReturnCreditRequest<T> withUpdateTimeBefore(LocalDateTime updateTime){
       return withUpdateTime(Operator.LESS_THAN, updateTime);
    }

    public ReturnCreditRequest<T> withUpdateTimeBefore(Date updateTime){
       return withUpdateTime(Operator.LESS_THAN, updateTime);
    }

    public ReturnCreditRequest<T> withUpdateTimeAfter(LocalDateTime updateTime){
       return withUpdateTime(Operator.GREATER_THAN, updateTime);
    }

    public ReturnCreditRequest<T> withUpdateTimeAfter(Date updateTime){
       return withUpdateTime(Operator.GREATER_THAN, updateTime);
    }

    public ReturnCreditRequest<T> withUpdateTimeBetween(Date startOfUpdateTime, Date endOfUpdateTime){
       return withUpdateTime(Operator.BETWEEN, startOfUpdateTime, endOfUpdateTime);
    }




    public ReturnCreditRequest<T> filterByVersion(Long... version){
      if (version == null || version.length == 0) {
        throw new IllegalArgumentException("filterByVersion parameter version cannot be empty");
      }
      return appendSearchCriteria(createVersionCriteria(Operator.EQUAL, (Object[])version));
    }

    public ReturnCreditRequest<T> withVersion(Operator operator, Object... values){
       return appendSearchCriteria(createVersionCriteria(operator, values));
    }

    public ReturnCreditRequest<T> withVersionIsUnknown(){
       return withVersion(Operator.IS_NULL);
    }

    public ReturnCreditRequest<T> withVersionIsKnown(){
       return withVersion(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createVersionCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(ReturnCredit.VERSION_PROPERTY, operator, values);
    }

    public ReturnCreditRequest<T> withVersionIs(Long version){
       return withVersion(Operator.EQUAL, version);
    }

    public ReturnCreditRequest<T> withVersionIsNot(Long version){
       return withVersion(Operator.NOT_EQUAL, version);
    }

    public ReturnCreditRequest<T> withVersionIn(Long... version){
       return withVersion(Operator.IN, (Object[])version);
    }

    public ReturnCreditRequest<T> withVersionNotIn(Long... version){
       return withVersion(Operator.NOT_IN, (Object[])version);
    }
    public ReturnCreditRequest<T> withVersionGreaterThan(Long version){
       return withVersion(Operator.GREATER_THAN, version);
    }

    public ReturnCreditRequest<T> withVersionGreaterThanOrEqualTo(Long version){
       return withVersion(Operator.GREATER_THAN_OR_EQUAL, version);
    }

    public ReturnCreditRequest<T> withVersionLessThan(Long version){
       return withVersion(Operator.LESS_THAN, version);
    }

    public ReturnCreditRequest<T> withVersionLessThanOrEqualTo(Long version){
       return withVersion(Operator.LESS_THAN_OR_EQUAL, version);
    }

    public ReturnCreditRequest<T> withVersionBetween(Long startOfVersion, Long endOfVersion){
       return withVersion(Operator.BETWEEN, startOfVersion, endOfVersion);
    }



    public ReturnCreditRequest<T> count(){
        super.count();
        setPageCountOperation(io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.NAMED_COUNT, "count", null, null));
        return this;
    }
    public ReturnCreditRequest<T> countAs(String retName){
        super.count(retName);
        setPageCountOperation(io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.NAMED_COUNT, "countAs", retName, null));
        return this;
    }
    public ReturnCreditRequest minReturnedUnits(){
        return minReturnedUnitsAs(prefix("minOf",ReturnCredit.RETURNED_UNITS_PROPERTY));
    }

    public ReturnCreditRequest minReturnedUnitsAs(String retName){
        super.min(retName, ReturnCredit.RETURNED_UNITS_PROPERTY);
        return this;
    }
    public ReturnCreditRequest maxReturnedUnits(){
        return maxReturnedUnitsAs(prefix("maxOf",ReturnCredit.RETURNED_UNITS_PROPERTY));
    }

    public ReturnCreditRequest maxReturnedUnitsAs(String retName){
        super.max(retName, ReturnCredit.RETURNED_UNITS_PROPERTY);
        return this;
    }
    public ReturnCreditRequest sumReturnedUnits(){
        return sumReturnedUnitsAs(prefix("sumOf",ReturnCredit.RETURNED_UNITS_PROPERTY));
    }

    public ReturnCreditRequest sumReturnedUnitsAs(String retName){
        super.sum(retName, ReturnCredit.RETURNED_UNITS_PROPERTY);
        return this;
    }
    public ReturnCreditRequest avgReturnedUnits(){
        return avgReturnedUnitsAs(prefix("avgOf",ReturnCredit.RETURNED_UNITS_PROPERTY));
    }

    public ReturnCreditRequest avgReturnedUnitsAs(String retName){
        super.avg(retName, ReturnCredit.RETURNED_UNITS_PROPERTY);
        return this;
    }
    public ReturnCreditRequest standardDeviationReturnedUnits(){
        return standardDeviationReturnedUnitsAs(prefix("standardDeviationOf",ReturnCredit.RETURNED_UNITS_PROPERTY));
    }

    public ReturnCreditRequest standardDeviationReturnedUnitsAs(String retName){
        super.standardDeviation(retName, ReturnCredit.RETURNED_UNITS_PROPERTY);
        return this;
    }
    public ReturnCreditRequest squareRootOfPopulationStandardDeviationReturnedUnits(){
        return squareRootOfPopulationStandardDeviationReturnedUnitsAs(prefix("squareRootOfPopulationStandardDeviationOf",ReturnCredit.RETURNED_UNITS_PROPERTY));
    }

    public ReturnCreditRequest squareRootOfPopulationStandardDeviationReturnedUnitsAs(String retName){
        super.squareRootOfPopulationStandardDeviation(retName, ReturnCredit.RETURNED_UNITS_PROPERTY);
        return this;
    }
    public ReturnCreditRequest sampleVarianceReturnedUnits(){
        return sampleVarianceReturnedUnitsAs(prefix("sampleVarianceOf",ReturnCredit.RETURNED_UNITS_PROPERTY));
    }

    public ReturnCreditRequest sampleVarianceReturnedUnitsAs(String retName){
        super.sampleVariance(retName, ReturnCredit.RETURNED_UNITS_PROPERTY);
        return this;
    }
    public ReturnCreditRequest samplePopulationVarianceReturnedUnits(){
        return samplePopulationVarianceReturnedUnitsAs(prefix("samplePopulationVarianceOf",ReturnCredit.RETURNED_UNITS_PROPERTY));
    }

    public ReturnCreditRequest samplePopulationVarianceReturnedUnitsAs(String retName){
        super.samplePopulationVariance(retName, ReturnCredit.RETURNED_UNITS_PROPERTY);
        return this;
    }
    public ReturnCreditRequest minRefundMinor(){
        return minRefundMinorAs(prefix("minOf",ReturnCredit.REFUND_MINOR_PROPERTY));
    }

    public ReturnCreditRequest minRefundMinorAs(String retName){
        super.min(retName, ReturnCredit.REFUND_MINOR_PROPERTY);
        return this;
    }
    public ReturnCreditRequest maxRefundMinor(){
        return maxRefundMinorAs(prefix("maxOf",ReturnCredit.REFUND_MINOR_PROPERTY));
    }

    public ReturnCreditRequest maxRefundMinorAs(String retName){
        super.max(retName, ReturnCredit.REFUND_MINOR_PROPERTY);
        return this;
    }
    public ReturnCreditRequest sumRefundMinor(){
        return sumRefundMinorAs(prefix("sumOf",ReturnCredit.REFUND_MINOR_PROPERTY));
    }

    public ReturnCreditRequest sumRefundMinorAs(String retName){
        super.sum(retName, ReturnCredit.REFUND_MINOR_PROPERTY);
        return this;
    }
    public ReturnCreditRequest avgRefundMinor(){
        return avgRefundMinorAs(prefix("avgOf",ReturnCredit.REFUND_MINOR_PROPERTY));
    }

    public ReturnCreditRequest avgRefundMinorAs(String retName){
        super.avg(retName, ReturnCredit.REFUND_MINOR_PROPERTY);
        return this;
    }
    public ReturnCreditRequest standardDeviationRefundMinor(){
        return standardDeviationRefundMinorAs(prefix("standardDeviationOf",ReturnCredit.REFUND_MINOR_PROPERTY));
    }

    public ReturnCreditRequest standardDeviationRefundMinorAs(String retName){
        super.standardDeviation(retName, ReturnCredit.REFUND_MINOR_PROPERTY);
        return this;
    }
    public ReturnCreditRequest squareRootOfPopulationStandardDeviationRefundMinor(){
        return squareRootOfPopulationStandardDeviationRefundMinorAs(prefix("squareRootOfPopulationStandardDeviationOf",ReturnCredit.REFUND_MINOR_PROPERTY));
    }

    public ReturnCreditRequest squareRootOfPopulationStandardDeviationRefundMinorAs(String retName){
        super.squareRootOfPopulationStandardDeviation(retName, ReturnCredit.REFUND_MINOR_PROPERTY);
        return this;
    }
    public ReturnCreditRequest sampleVarianceRefundMinor(){
        return sampleVarianceRefundMinorAs(prefix("sampleVarianceOf",ReturnCredit.REFUND_MINOR_PROPERTY));
    }

    public ReturnCreditRequest sampleVarianceRefundMinorAs(String retName){
        super.sampleVariance(retName, ReturnCredit.REFUND_MINOR_PROPERTY);
        return this;
    }
    public ReturnCreditRequest samplePopulationVarianceRefundMinor(){
        return samplePopulationVarianceRefundMinorAs(prefix("samplePopulationVarianceOf",ReturnCredit.REFUND_MINOR_PROPERTY));
    }

    public ReturnCreditRequest samplePopulationVarianceRefundMinorAs(String retName){
        super.samplePopulationVariance(retName, ReturnCredit.REFUND_MINOR_PROPERTY);
        return this;
    }
    public ReturnCreditRequest minRecoveredCostMinor(){
        return minRecoveredCostMinorAs(prefix("minOf",ReturnCredit.RECOVERED_COST_MINOR_PROPERTY));
    }

    public ReturnCreditRequest minRecoveredCostMinorAs(String retName){
        super.min(retName, ReturnCredit.RECOVERED_COST_MINOR_PROPERTY);
        return this;
    }
    public ReturnCreditRequest maxRecoveredCostMinor(){
        return maxRecoveredCostMinorAs(prefix("maxOf",ReturnCredit.RECOVERED_COST_MINOR_PROPERTY));
    }

    public ReturnCreditRequest maxRecoveredCostMinorAs(String retName){
        super.max(retName, ReturnCredit.RECOVERED_COST_MINOR_PROPERTY);
        return this;
    }
    public ReturnCreditRequest sumRecoveredCostMinor(){
        return sumRecoveredCostMinorAs(prefix("sumOf",ReturnCredit.RECOVERED_COST_MINOR_PROPERTY));
    }

    public ReturnCreditRequest sumRecoveredCostMinorAs(String retName){
        super.sum(retName, ReturnCredit.RECOVERED_COST_MINOR_PROPERTY);
        return this;
    }
    public ReturnCreditRequest avgRecoveredCostMinor(){
        return avgRecoveredCostMinorAs(prefix("avgOf",ReturnCredit.RECOVERED_COST_MINOR_PROPERTY));
    }

    public ReturnCreditRequest avgRecoveredCostMinorAs(String retName){
        super.avg(retName, ReturnCredit.RECOVERED_COST_MINOR_PROPERTY);
        return this;
    }
    public ReturnCreditRequest standardDeviationRecoveredCostMinor(){
        return standardDeviationRecoveredCostMinorAs(prefix("standardDeviationOf",ReturnCredit.RECOVERED_COST_MINOR_PROPERTY));
    }

    public ReturnCreditRequest standardDeviationRecoveredCostMinorAs(String retName){
        super.standardDeviation(retName, ReturnCredit.RECOVERED_COST_MINOR_PROPERTY);
        return this;
    }
    public ReturnCreditRequest squareRootOfPopulationStandardDeviationRecoveredCostMinor(){
        return squareRootOfPopulationStandardDeviationRecoveredCostMinorAs(prefix("squareRootOfPopulationStandardDeviationOf",ReturnCredit.RECOVERED_COST_MINOR_PROPERTY));
    }

    public ReturnCreditRequest squareRootOfPopulationStandardDeviationRecoveredCostMinorAs(String retName){
        super.squareRootOfPopulationStandardDeviation(retName, ReturnCredit.RECOVERED_COST_MINOR_PROPERTY);
        return this;
    }
    public ReturnCreditRequest sampleVarianceRecoveredCostMinor(){
        return sampleVarianceRecoveredCostMinorAs(prefix("sampleVarianceOf",ReturnCredit.RECOVERED_COST_MINOR_PROPERTY));
    }

    public ReturnCreditRequest sampleVarianceRecoveredCostMinorAs(String retName){
        super.sampleVariance(retName, ReturnCredit.RECOVERED_COST_MINOR_PROPERTY);
        return this;
    }
    public ReturnCreditRequest samplePopulationVarianceRecoveredCostMinor(){
        return samplePopulationVarianceRecoveredCostMinorAs(prefix("samplePopulationVarianceOf",ReturnCredit.RECOVERED_COST_MINOR_PROPERTY));
    }

    public ReturnCreditRequest samplePopulationVarianceRecoveredCostMinorAs(String retName){
        super.samplePopulationVariance(retName, ReturnCredit.RECOVERED_COST_MINOR_PROPERTY);
        return this;
    }
    public ReturnCreditRequest<T> groupBySalesLineWithDetails(){
       return groupBySalesLineWithDetails(Q.salesLines().unlimited());
    }

    public ReturnCreditRequest<T> groupBySalesLineWithDetails(SalesLineRequest subRequest){
       aggregate(ReturnCredit.SALES_LINE_PROPERTY, subRequest);
       return this;
    }

    public ReturnCreditRequest<T> groupByRefundStatusWithDetails(){
       return groupByRefundStatusWithDetails(Q.refundStatuses().unlimited());
    }

    public ReturnCreditRequest<T> groupByRefundStatusWithDetails(RefundStatusRequest subRequest){
       aggregate(ReturnCredit.REFUND_STATUS_PROPERTY, subRequest);
       return this;
    }









    public ReturnCreditRequest<T> countDistinctId(){
        return countDistinctIdAs("id_distinct_count");
    }

    public ReturnCreditRequest<T> countDistinctIdAs(String alias){
        super.countDistinctProperty(alias, ReturnCredit.ID_PROPERTY);
        return this;
    }
    public ReturnCreditRequest<T> countDistinctSalesLine(){
        return countDistinctSalesLineAs("sales_line_distinct_count");
    }

    public ReturnCreditRequest<T> countDistinctSalesLineAs(String alias){
        super.countDistinctProperty(alias, ReturnCredit.SALES_LINE_PROPERTY);
        return this;
    }
    public ReturnCreditRequest<T> countDistinctRefundStatus(){
        return countDistinctRefundStatusAs("refund_status_distinct_count");
    }

    public ReturnCreditRequest<T> countDistinctRefundStatusAs(String alias){
        super.countDistinctProperty(alias, ReturnCredit.REFUND_STATUS_PROPERTY);
        return this;
    }
    public ReturnCreditRequest<T> countDistinctCreditNumber(){
        return countDistinctCreditNumberAs("credit_number_distinct_count");
    }

    public ReturnCreditRequest<T> countDistinctCreditNumberAs(String alias){
        super.countDistinctProperty(alias, ReturnCredit.CREDIT_NUMBER_PROPERTY);
        return this;
    }
    public ReturnCreditRequest<T> countDistinctCreditDate(){
        return countDistinctCreditDateAs("credit_date_distinct_count");
    }

    public ReturnCreditRequest<T> countDistinctCreditDateAs(String alias){
        super.countDistinctProperty(alias, ReturnCredit.CREDIT_DATE_PROPERTY);
        return this;
    }
    public ReturnCreditRequest<T> countDistinctReturnedUnits(){
        return countDistinctReturnedUnitsAs("returned_units_distinct_count");
    }

    public ReturnCreditRequest<T> countDistinctReturnedUnitsAs(String alias){
        super.countDistinctProperty(alias, ReturnCredit.RETURNED_UNITS_PROPERTY);
        return this;
    }
    public ReturnCreditRequest<T> countDistinctRefundMinor(){
        return countDistinctRefundMinorAs("refund_minor_distinct_count");
    }

    public ReturnCreditRequest<T> countDistinctRefundMinorAs(String alias){
        super.countDistinctProperty(alias, ReturnCredit.REFUND_MINOR_PROPERTY);
        return this;
    }
    public ReturnCreditRequest<T> countDistinctRecoveredCostMinor(){
        return countDistinctRecoveredCostMinorAs("recovered_cost_minor_distinct_count");
    }

    public ReturnCreditRequest<T> countDistinctRecoveredCostMinorAs(String alias){
        super.countDistinctProperty(alias, ReturnCredit.RECOVERED_COST_MINOR_PROPERTY);
        return this;
    }
    public ReturnCreditRequest<T> countDistinctCreateTime(){
        return countDistinctCreateTimeAs("create_time_distinct_count");
    }

    public ReturnCreditRequest<T> countDistinctCreateTimeAs(String alias){
        super.countDistinctProperty(alias, ReturnCredit.CREATE_TIME_PROPERTY);
        return this;
    }
    public ReturnCreditRequest<T> countDistinctUpdateTime(){
        return countDistinctUpdateTimeAs("update_time_distinct_count");
    }

    public ReturnCreditRequest<T> countDistinctUpdateTimeAs(String alias){
        super.countDistinctProperty(alias, ReturnCredit.UPDATE_TIME_PROPERTY);
        return this;
    }
    public ReturnCreditRequest<T> countDistinctVersion(){
        return countDistinctVersionAs("version_distinct_count");
    }

    public ReturnCreditRequest<T> countDistinctVersionAs(String alias){
        super.countDistinctProperty(alias, ReturnCredit.VERSION_PROPERTY);
        return this;
    }

    public ReturnCreditRequest<T> groupById(){
       groupBy(ReturnCredit.ID_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> groupByIdAs(String retName){
       groupBy(retName, ReturnCredit.ID_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> groupByIdWithFunction(String retName, AggrFunction function){
       groupBy(retName, ReturnCredit.ID_PROPERTY, function);
       return this;
    }
    public ReturnCreditRequest<T> groupBySalesLineWith(SalesLineRequest subRequest){
       groupBy(ReturnCredit.SALES_LINE_PROPERTY, subRequest,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "groupBySalesLineWith", null, "sales_line"));
       return this;
    }
    public ReturnCreditRequest<T> groupBySalesLine(){
       groupBy(ReturnCredit.SALES_LINE_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> groupBySalesLineAs(String retName){
       groupBy(retName, ReturnCredit.SALES_LINE_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> groupBySalesLineWithFunction(String retName, AggrFunction function){
       groupBy(retName, ReturnCredit.SALES_LINE_PROPERTY, function);
       return this;
    }
    public ReturnCreditRequest<T> groupByRefundStatusWith(RefundStatusRequest subRequest){
       groupBy(ReturnCredit.REFUND_STATUS_PROPERTY, subRequest,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "groupByRefundStatusWith", null, "refund_status"));
       return this;
    }
    public ReturnCreditRequest<T> groupByRefundStatus(){
       groupBy(ReturnCredit.REFUND_STATUS_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> groupByRefundStatusAs(String retName){
       groupBy(retName, ReturnCredit.REFUND_STATUS_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> groupByRefundStatusWithFunction(String retName, AggrFunction function){
       groupBy(retName, ReturnCredit.REFUND_STATUS_PROPERTY, function);
       return this;
    }

    public ReturnCreditRequest<T> groupByCreditNumber(){
       groupBy(ReturnCredit.CREDIT_NUMBER_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> groupByCreditNumberAs(String retName){
       groupBy(retName, ReturnCredit.CREDIT_NUMBER_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> groupByCreditNumberWithFunction(String retName, AggrFunction function){
       groupBy(retName, ReturnCredit.CREDIT_NUMBER_PROPERTY, function);
       return this;
    }

    public ReturnCreditRequest<T> groupByCreditDate(){
       groupBy(ReturnCredit.CREDIT_DATE_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> groupByCreditDateAs(String retName){
       groupBy(retName, ReturnCredit.CREDIT_DATE_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> groupByCreditDateWithFunction(String retName, AggrFunction function){
       groupBy(retName, ReturnCredit.CREDIT_DATE_PROPERTY, function);
       return this;
    }

    public ReturnCreditRequest<T> groupByReturnedUnits(){
       groupBy(ReturnCredit.RETURNED_UNITS_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> groupByReturnedUnitsAs(String retName){
       groupBy(retName, ReturnCredit.RETURNED_UNITS_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> groupByReturnedUnitsWithFunction(String retName, AggrFunction function){
       groupBy(retName, ReturnCredit.RETURNED_UNITS_PROPERTY, function);
       return this;
    }

    public ReturnCreditRequest<T> groupByRefundMinor(){
       groupBy(ReturnCredit.REFUND_MINOR_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> groupByRefundMinorAs(String retName){
       groupBy(retName, ReturnCredit.REFUND_MINOR_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> groupByRefundMinorWithFunction(String retName, AggrFunction function){
       groupBy(retName, ReturnCredit.REFUND_MINOR_PROPERTY, function);
       return this;
    }

    public ReturnCreditRequest<T> groupByRecoveredCostMinor(){
       groupBy(ReturnCredit.RECOVERED_COST_MINOR_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> groupByRecoveredCostMinorAs(String retName){
       groupBy(retName, ReturnCredit.RECOVERED_COST_MINOR_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> groupByRecoveredCostMinorWithFunction(String retName, AggrFunction function){
       groupBy(retName, ReturnCredit.RECOVERED_COST_MINOR_PROPERTY, function);
       return this;
    }

    public ReturnCreditRequest<T> groupByCreateTime(){
       groupBy(ReturnCredit.CREATE_TIME_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> groupByCreateTimeAs(String retName){
       groupBy(retName, ReturnCredit.CREATE_TIME_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> groupByCreateTimeWithFunction(String retName, AggrFunction function){
       groupBy(retName, ReturnCredit.CREATE_TIME_PROPERTY, function);
       return this;
    }

    public ReturnCreditRequest<T> groupByUpdateTime(){
       groupBy(ReturnCredit.UPDATE_TIME_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> groupByUpdateTimeAs(String retName){
       groupBy(retName, ReturnCredit.UPDATE_TIME_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> groupByUpdateTimeWithFunction(String retName, AggrFunction function){
       groupBy(retName, ReturnCredit.UPDATE_TIME_PROPERTY, function);
       return this;
    }

    public ReturnCreditRequest<T> groupByVersion(){
       groupBy(ReturnCredit.VERSION_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> groupByVersionAs(String retName){
       groupBy(retName, ReturnCredit.VERSION_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> groupByVersionWithFunction(String retName, AggrFunction function){
       groupBy(retName, ReturnCredit.VERSION_PROPERTY, function);
       return this;
    }

    public ReturnCreditRequest<T> withRefundStatusIsRequested(){
       filterByRefundStatus(com.example.retailinsightservice.Constants.REFUND_STATUS_REQUESTED);
       return this;
    }


    public ReturnCreditRequest<T> withRefundStatusIsSettled(){
       filterByRefundStatus(com.example.retailinsightservice.Constants.REFUND_STATUS_SETTLED);
       return this;
    }


    public ReturnCreditRequest<T> withRefundStatusIsRejected(){
       filterByRefundStatus(com.example.retailinsightservice.Constants.REFUND_STATUS_REJECTED);
       return this;
    }




    public ReturnCreditRequest<T> orderByIdAscending(){
       addOrderByAscending(ReturnCredit.ID_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> orderByIdDescending(){
       addOrderByDescending(ReturnCredit.ID_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> orderBySalesLineAscending(){
       addOrderByAscending(ReturnCredit.SALES_LINE_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> orderBySalesLineDescending(){
       addOrderByDescending(ReturnCredit.SALES_LINE_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> orderByRefundStatusAscending(){
       addOrderByAscending(ReturnCredit.REFUND_STATUS_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> orderByRefundStatusDescending(){
       addOrderByDescending(ReturnCredit.REFUND_STATUS_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> orderByCreditNumberAscending(){
       addOrderByAscending(ReturnCredit.CREDIT_NUMBER_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> orderByCreditNumberDescending(){
       addOrderByDescending(ReturnCredit.CREDIT_NUMBER_PROPERTY);
       return this;
    }
    public ReturnCreditRequest<T> orderByCreditNumberAscendingUsingGBK(){
       addOrderByAscendingUsingGBK(ReturnCredit.CREDIT_NUMBER_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> orderByCreditNumberDescendingUsingGBK(){
       addOrderByDescendingUsingGBK(ReturnCredit.CREDIT_NUMBER_PROPERTY);
       return this;
    }
    public ReturnCreditRequest<T> orderByCreditDateAscending(){
       addOrderByAscending(ReturnCredit.CREDIT_DATE_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> orderByCreditDateDescending(){
       addOrderByDescending(ReturnCredit.CREDIT_DATE_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> orderByReturnedUnitsAscending(){
       addOrderByAscending(ReturnCredit.RETURNED_UNITS_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> orderByReturnedUnitsDescending(){
       addOrderByDescending(ReturnCredit.RETURNED_UNITS_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> orderByRefundMinorAscending(){
       addOrderByAscending(ReturnCredit.REFUND_MINOR_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> orderByRefundMinorDescending(){
       addOrderByDescending(ReturnCredit.REFUND_MINOR_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> orderByRecoveredCostMinorAscending(){
       addOrderByAscending(ReturnCredit.RECOVERED_COST_MINOR_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> orderByRecoveredCostMinorDescending(){
       addOrderByDescending(ReturnCredit.RECOVERED_COST_MINOR_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> orderByCreateTimeAscending(){
       addOrderByAscending(ReturnCredit.CREATE_TIME_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> orderByCreateTimeDescending(){
       addOrderByDescending(ReturnCredit.CREATE_TIME_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> orderByUpdateTimeAscending(){
       addOrderByAscending(ReturnCredit.UPDATE_TIME_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> orderByUpdateTimeDescending(){
       addOrderByDescending(ReturnCredit.UPDATE_TIME_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> orderByVersionAscending(){
       addOrderByAscending(ReturnCredit.VERSION_PROPERTY);
       return this;
    }

    public ReturnCreditRequest<T> orderByVersionDescending(){
       addOrderByDescending(ReturnCredit.VERSION_PROPERTY);
       return this;
    }


    public SalesLineRequest rollUpToSalesLine(){
       SalesLineRequest salesLine = Q.salesLines().unlimited();
       this.internalRollUpTo("sales_line", salesLine,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "rollUpToSalesLine", null, "sales_line"));
       return salesLine;
    }

    public RefundStatusRequest rollUpToRefundStatus(){
       RefundStatusRequest refundStatus = Q.refundStatuses().unlimited();
       this.internalRollUpTo("refund_status", refundStatus,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "rollUpToRefundStatus", null, "refund_status"));
       return refundStatus;
    }










   public ReturnCreditRequest<T> facetBySalesLineAs(String facetName, SalesLineRequest salesLine){
       return facetBySalesLineAs(facetName, salesLine, true);
   }

   public ReturnCreditRequest<T> facetBySalesLineAs(String facetName, SalesLineRequest salesLine, boolean includeAllFacets){
       addFacet(facetName, ReturnCredit.SALES_LINE_PROPERTY, salesLine, includeAllFacets,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.FACET, "facetBySalesLineAs", facetName, ReturnCredit.SALES_LINE_PROPERTY));
       return this;
   }
   public ReturnCreditRequest<T> facetByRefundStatusAs(String facetName, RefundStatusRequest refundStatus){
       return facetByRefundStatusAs(facetName, refundStatus, true);
   }

   public ReturnCreditRequest<T> facetByRefundStatusAs(String facetName, RefundStatusRequest refundStatus, boolean includeAllFacets){
       addFacet(facetName, ReturnCredit.REFUND_STATUS_PROPERTY, refundStatus, includeAllFacets,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.FACET, "facetByRefundStatusAs", facetName, ReturnCredit.REFUND_STATUS_PROPERTY));
       return this;
   }


    /**
     * get topN records
     * @param topN  records number
     */
    public ReturnCreditRequest<T> top(int topN) {
        super.top(topN);
        return this;
    }

    /** Cross-runtime bounded-query alias. */
    public ReturnCreditRequest<T> limit(int limit) {
        return top(limit);
    }

    /**
     * get records from offset(inclusive) to offset+size(exclusive)
     * @param offset record offset
     * @param size records number
     */
    public ReturnCreditRequest<T> offset(int offset, int size) {
        super.offset(offset, size);
        return this;
    }

    /**
     * retrieve all records
     */
    public ReturnCreditRequest<T> unlimited() {
        super.unlimited();
        return this;
    }

    /**
     * get records of one page
     * @param pageNumber page number(1-based)
     * @param pageSize page size
     */
    public ReturnCreditRequest<T> page(int pageNumber, int pageSize) {
        int offset = (pageNumber - 1) * pageSize;
        return offset(offset, pageSize);
   }

    /**
     * get records of one page, default page size is 10
     * @param pageNumber page number(1-based)
     */
    public ReturnCreditRequest<T> page(int pageNumber) {
        return page(pageNumber, 10);
   }
}