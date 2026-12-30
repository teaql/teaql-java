
package com.example.retailinsightservice.salesorder;

import com.example.retailinsightservice.Q;
import com.example.retailinsightservice.memberaccount.MemberAccount;
import com.example.retailinsightservice.memberaccount.MemberAccountRequest;
import com.example.retailinsightservice.orderstatus.OrderStatus;
import com.example.retailinsightservice.orderstatus.OrderStatusRequest;
import com.example.retailinsightservice.retailstore.RetailStore;
import com.example.retailinsightservice.retailstore.RetailStoreRequest;
import com.example.retailinsightservice.saleschannel.SalesChannel;
import com.example.retailinsightservice.saleschannel.SalesChannelRequest;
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

public class SalesOrderRequest<T extends SalesOrder> extends BaseRequest<T> {

    /**
     * @deprecated AI agents and business code must use the generated Q facade
     *             instead of constructing request builders directly.
     */
    @Deprecated
    @SuppressWarnings("unchecked")
    public SalesOrderRequest(Class<T> returnType){
        this(returnType, () -> (T) new SalesOrder());
    }

    protected SalesOrderRequest(Class<T> returnType, java.util.function.Supplier<? extends T> factory){
        super(returnType, factory);
        selectId();
        selectVersion();
    }

    public SalesOrderRequest<T> comment(String comment){
         super.internalComment(comment);
         return this;
    }

    /** Independent query graph; ordinary roll-up handles remain live. */
    @Override
    @SuppressWarnings("unchecked")
    public SalesOrderRequest<T> copy(){
        return (SalesOrderRequest<T>) super.copy();
    }

    @Override
    @SuppressWarnings("unchecked")
    protected io.teaql.core.BaseRequest<T> internalCopyTarget(){
        return new SalesOrderRequest<>((Class<T>) returnType(), this::internalNewEntity);
    }

    // purpose() 继承自 BaseRequest，返回 ExecutableRequest（终结方法）

    public SalesOrderRequest<T> returnType(Class<? extends T> returnType){
        super.setReturnType(returnType);
        return this;
    }

    public SalesOrderRequest<T> enableAggregationCache(long cacheExpiredMillis){
        super.enableAggregationCache();
        super.aggregateCacheTime(cacheExpiredMillis);
        return this;
    }

    public SalesOrderRequest<T> enableAggregationCache(){
        return enableAggregationCache(0l);
    }


    public SalesOrderRequest<T> propagateAggregationCache(long cacheExpiredMillis){
        super.propagateAggregationCache(cacheExpiredMillis);
        return this;
    }

    /**
     * Accept best-effort stateful seek optimization for browsing consecutive pages.
     * Do not use this for business processing that must visit every row exactly once.
     */
    public SalesOrderRequest<T> optimizeForContinuousPageFetch(){
        super.optimizeForContinuousPageFetch();
        return this;
    }

    public SalesOrderRequest<T> optimizeForContinuousPageFetch(String namespace, int ttlSeconds){
        super.optimizeForContinuousPageFetch(namespace, ttlSeconds);
        return this;
    }

    public SalesOrderRequest<T> optimizePaginationWithIdSet(){
        super.optimizePaginationWithIdSet();
        return this;
    }

    public SalesOrderRequest<T> optimizePaginationWithIdSet(
            String namespace, int ttlSeconds, int maxIds){
        super.optimizePaginationWithIdSet(namespace, ttlSeconds, maxIds);
        return this;
    }

    public SalesOrderRequest<T> topNProbeParentThreshold(int threshold){
        super.topNProbeParentThreshold(threshold);
        return this;
    }

    public SalesOrderRequest<T> appendSearchCriteria(SearchCriteria searchCriteria){
        return (SalesOrderRequest<T>)super.appendSearchCriteria(searchCriteria);
    }

    public SalesOrderRequest<T> filter(String property1, Operator operator, String property2){
        return appendSearchCriteria(new TwoOperatorCriteria(operator, new PropertyReference(property1), new PropertyReference(property2)));
    }


    public SalesOrderRequest<T> matchingAnyOf(SalesOrderRequest salesOrder){
        super.internalMatchAny(salesOrder);
        return this;
    }

    public SalesOrderRequest<T> matchingIdsOf(SalesOrderRequest<?> request){
        Objects.requireNonNull(request, "matching request");
        return appendSearchCriteria(new SubQuerySearchCriteria(
                SalesOrder.ID_PROPERTY, request, SalesOrder.ID_PROPERTY));
    }

    public SalesOrderRequest<T> enhanceChildrenIfNeeded(){
        return this;
    }

    public SalesOrderRequest<T> withDeletedRows(){
        super.withDeletedRows();
        return this;
    }

    public SalesOrderRequest<T> deletedRowsOnly(){
        super.deletedRowsOnly();
        return this;
    }

    public SalesOrderRequest<T> selectSelf(){
        super.selectSelf();
        return selectId().selectRetailStoreIdOnly().selectMemberAccountIdOnly().selectSalesChannelIdOnly().selectOrderStatusIdOnly().selectOrderNumber().selectBusinessDate().selectCurrencyCode().selectTotalMinor().selectCostMinor().selectCreateTime().selectUpdateTime().selectVersion();
    }

    public SalesOrderRequest<T> selectSelfFields(){
        return selectSelf();
    }

    public SalesOrderRequest<T> selectSelfWithoutParent(){
        selectId();
        selectVersion();
        selectProperty(SalesOrder.ID_PROPERTY);
        selectProperty(SalesOrder.RETAIL_STORE_PROPERTY);
        selectProperty(SalesOrder.MEMBER_ACCOUNT_PROPERTY);
        selectProperty(SalesOrder.SALES_CHANNEL_PROPERTY);
        selectProperty(SalesOrder.ORDER_STATUS_PROPERTY);
        selectProperty(SalesOrder.ORDER_NUMBER_PROPERTY);
        selectProperty(SalesOrder.BUSINESS_DATE_PROPERTY);
        selectProperty(SalesOrder.CURRENCY_CODE_PROPERTY);
        selectProperty(SalesOrder.TOTAL_MINOR_PROPERTY);
        selectProperty(SalesOrder.COST_MINOR_PROPERTY);
        selectProperty(SalesOrder.CREATE_TIME_PROPERTY);
        selectProperty(SalesOrder.UPDATE_TIME_PROPERTY);
        selectProperty(SalesOrder.VERSION_PROPERTY);
        return this;
    }

    public SalesOrderRequest<T> selectAll(){
        super.selectAll();
        return selectId().selectRetailStore().selectMemberAccount().selectSalesChannel().selectOrderStatus().selectOrderNumber().selectBusinessDate().selectCurrencyCode().selectTotalMinor().selectCostMinor().selectCreateTime().selectUpdateTime().selectVersion();
    }

    public SalesOrderRequest<T> selectChildren(){
        super.selectAny();
        selectSalesLineList();
        return selectId().selectRetailStore().selectMemberAccount().selectSalesChannel().selectOrderStatus().selectOrderNumber().selectBusinessDate().selectCurrencyCode().selectTotalMinor().selectCostMinor().selectCreateTime().selectUpdateTime().selectVersion();
    }


    public SalesOrderRequest<T> selectId(){
       selectProperty(SalesOrder.ID_PROPERTY);
       return this;
    }

    /**
     * fill the id with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  id) to fetch id property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public SalesOrderRequest<T> unselectId(){
       unselectProperty(SalesOrder.ID_PROPERTY);
       return this;
    }
    public SalesOrderRequest<T> selectRetailStoreIdOnly(){
       selectProperty(SalesOrder.RETAIL_STORE_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> selectRetailStore(){
        return selectRetailStoreWith(Q.retailStores().unlimited().selectSelf());
    }

    public SalesOrderRequest<T> selectRetailStoreWith(RetailStoreRequest retailStore){
       selectProperty(SalesOrder.RETAIL_STORE_PROPERTY);
       enhanceRelation(SalesOrder.RETAIL_STORE_PROPERTY, retailStore,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectRetailStoreWith", null, SalesOrder.RETAIL_STORE_PROPERTY));
       return this;
    }

    public SalesOrderRequest<T> unselectRetailStore(){
       unselectProperty(SalesOrder.RETAIL_STORE_PROPERTY);
       return this;
    }
    public SalesOrderRequest<T> selectMemberAccountIdOnly(){
       selectProperty(SalesOrder.MEMBER_ACCOUNT_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> selectMemberAccount(){
        return selectMemberAccountWith(Q.memberAccounts().unlimited().selectSelf());
    }

    public SalesOrderRequest<T> selectMemberAccountWith(MemberAccountRequest memberAccount){
       selectProperty(SalesOrder.MEMBER_ACCOUNT_PROPERTY);
       enhanceRelation(SalesOrder.MEMBER_ACCOUNT_PROPERTY, memberAccount,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectMemberAccountWith", null, SalesOrder.MEMBER_ACCOUNT_PROPERTY));
       return this;
    }

    public SalesOrderRequest<T> unselectMemberAccount(){
       unselectProperty(SalesOrder.MEMBER_ACCOUNT_PROPERTY);
       return this;
    }
    public SalesOrderRequest<T> selectSalesChannelIdOnly(){
       selectProperty(SalesOrder.SALES_CHANNEL_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> selectSalesChannel(){
        return selectSalesChannelWith(Q.salesChannels().unlimited().selectSelf());
    }

    public SalesOrderRequest<T> selectSalesChannelWith(SalesChannelRequest salesChannel){
       selectProperty(SalesOrder.SALES_CHANNEL_PROPERTY);
       enhanceRelation(SalesOrder.SALES_CHANNEL_PROPERTY, salesChannel,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectSalesChannelWith", null, SalesOrder.SALES_CHANNEL_PROPERTY));
       return this;
    }

    public SalesOrderRequest<T> unselectSalesChannel(){
       unselectProperty(SalesOrder.SALES_CHANNEL_PROPERTY);
       return this;
    }
    public SalesOrderRequest<T> selectOrderStatusIdOnly(){
       selectProperty(SalesOrder.ORDER_STATUS_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> selectOrderStatus(){
        return selectOrderStatusWith(Q.orderStatuses().unlimited().selectSelf());
    }

    public SalesOrderRequest<T> selectOrderStatusWith(OrderStatusRequest orderStatus){
       selectProperty(SalesOrder.ORDER_STATUS_PROPERTY);
       enhanceRelation(SalesOrder.ORDER_STATUS_PROPERTY, orderStatus,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectOrderStatusWith", null, SalesOrder.ORDER_STATUS_PROPERTY));
       return this;
    }

    public SalesOrderRequest<T> unselectOrderStatus(){
       unselectProperty(SalesOrder.ORDER_STATUS_PROPERTY);
       return this;
    }
    public SalesOrderRequest<T> selectOrderNumber(){
       selectProperty(SalesOrder.ORDER_NUMBER_PROPERTY);
       return this;
    }

    /**
     * fill the orderNumber with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  orderNumber) to fetch orderNumber property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public SalesOrderRequest<T> unselectOrderNumber(){
       unselectProperty(SalesOrder.ORDER_NUMBER_PROPERTY);
       return this;
    }
    public SalesOrderRequest<T> selectBusinessDate(){
       selectProperty(SalesOrder.BUSINESS_DATE_PROPERTY);
       return this;
    }

    /**
     * fill the businessDate with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  businessDate) to fetch businessDate property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public SalesOrderRequest<T> unselectBusinessDate(){
       unselectProperty(SalesOrder.BUSINESS_DATE_PROPERTY);
       return this;
    }
    public SalesOrderRequest<T> selectCurrencyCode(){
       selectProperty(SalesOrder.CURRENCY_CODE_PROPERTY);
       return this;
    }

    /**
     * fill the currencyCode with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  currencyCode) to fetch currencyCode property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public SalesOrderRequest<T> unselectCurrencyCode(){
       unselectProperty(SalesOrder.CURRENCY_CODE_PROPERTY);
       return this;
    }
    public SalesOrderRequest<T> selectTotalMinor(){
       selectProperty(SalesOrder.TOTAL_MINOR_PROPERTY);
       return this;
    }

    /**
     * fill the totalMinor with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  totalMinor) to fetch totalMinor property.
     * @param rawSqlSegment  customized rawSqlSegment
     */


    /**
     * fill the totalMinor with customized aggrFunction, TEAQL uses ({aggrFunction}(totalMinor) AS totalMinor to fetch totalMinor property.
     * @param aggrFunction  aggrFunction
     */
    public SalesOrderRequest<T> selectTotalMinor(AggrFunction aggrFunction){
       selectProperty(SalesOrder.TOTAL_MINOR_PROPERTY, aggrFunction);
       return this;
    }


    public SalesOrderRequest<T> unselectTotalMinor(){
       unselectProperty(SalesOrder.TOTAL_MINOR_PROPERTY);
       return this;
    }
    public SalesOrderRequest<T> selectCostMinor(){
       selectProperty(SalesOrder.COST_MINOR_PROPERTY);
       return this;
    }

    /**
     * fill the costMinor with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  costMinor) to fetch costMinor property.
     * @param rawSqlSegment  customized rawSqlSegment
     */


    /**
     * fill the costMinor with customized aggrFunction, TEAQL uses ({aggrFunction}(costMinor) AS costMinor to fetch costMinor property.
     * @param aggrFunction  aggrFunction
     */
    public SalesOrderRequest<T> selectCostMinor(AggrFunction aggrFunction){
       selectProperty(SalesOrder.COST_MINOR_PROPERTY, aggrFunction);
       return this;
    }


    public SalesOrderRequest<T> unselectCostMinor(){
       unselectProperty(SalesOrder.COST_MINOR_PROPERTY);
       return this;
    }
    public SalesOrderRequest<T> selectCreateTime(){
       selectProperty(SalesOrder.CREATE_TIME_PROPERTY);
       return this;
    }

    /**
     * fill the createTime with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  createTime) to fetch createTime property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public SalesOrderRequest<T> unselectCreateTime(){
       unselectProperty(SalesOrder.CREATE_TIME_PROPERTY);
       return this;
    }
    public SalesOrderRequest<T> selectUpdateTime(){
       selectProperty(SalesOrder.UPDATE_TIME_PROPERTY);
       return this;
    }

    /**
     * fill the updateTime with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  updateTime) to fetch updateTime property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public SalesOrderRequest<T> unselectUpdateTime(){
       unselectProperty(SalesOrder.UPDATE_TIME_PROPERTY);
       return this;
    }
    public SalesOrderRequest<T> selectVersion(){
       selectProperty(SalesOrder.VERSION_PROPERTY);
       return this;
    }

    /**
     * fill the version with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  version) to fetch version property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public SalesOrderRequest<T> unselectVersion(){
       unselectProperty(SalesOrder.VERSION_PROPERTY);
       return this;
    }
    public SalesOrderRequest<T> selectSalesLineList(){
       return selectSalesLineListWith(Q.salesLines().selectSelf());
    }

    public SalesOrderRequest<T> selectSalesLineListWith(SalesLineRequest salesLineList){
       enhanceRelation(SalesOrder.SALES_LINE_LIST_PROPERTY, salesLineList,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectSalesLineListWith", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
       return this;
    }

    public SalesOrderRequest<T> withId(Operator operator, Object... values){
       return appendSearchCriteria(createIdCriteria(operator, values));
    }

    public SearchCriteria createIdCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesOrder.ID_PROPERTY, operator, values);
    }

    public SalesOrderRequest<T> withIdIsNot(Long id){
       return withId(Operator.NOT_EQUAL, id);
    }

    public SalesOrderRequest<T> withIdIn(Long... id){
       return withId(Operator.IN, (Object[])id);
    }

    public SalesOrderRequest<T> withIdNotIn(Long... id){
       return withId(Operator.NOT_IN, (Object[])id);
    }
    public SalesOrderRequest<T> withIdIs(Long id){
       return withId(Operator.EQUAL, id);
    }



    public SalesOrderRequest<T> filterByRetailStore(RetailStore... retailStore){
      if (retailStore == null || retailStore.length == 0) {
        throw new IllegalArgumentException("filterByRetailStore parameter retailStore cannot be empty");
      }
      return appendSearchCriteria(createRetailStoreCriteria(Operator.EQUAL, (Object[])retailStore));
    }

    public SalesOrderRequest<T> withRetailStore(Operator operator, Object... values){
       return appendSearchCriteria(createRetailStoreCriteria(operator, values));
    }

    public SalesOrderRequest<T> withRetailStoreIsUnknown(){
       return withRetailStore(Operator.IS_NULL);
    }

    public SalesOrderRequest<T> withRetailStoreIsKnown(){
       return withRetailStore(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createRetailStoreCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesOrder.RETAIL_STORE_PROPERTY, operator, values);
    }

    public SalesOrderRequest<T> filterByRetailStore(Long retailStore){
      if(retailStore == null){
         return this;
      }
      return withRetailStore(Operator.EQUAL, retailStore);
    }
    public SalesOrderRequest<T> withRetailStoreMatching(RetailStoreRequest retailStore){
       return appendSearchCriteria(new SubQuerySearchCriteria(SalesOrder.RETAIL_STORE_PROPERTY, retailStore, RetailStore.ID_PROPERTY));
    }

    public SalesOrderRequest<T> withoutRetailStoreMatching(RetailStoreRequest retailStore){
       return appendSearchCriteria(SearchCriteria.not(
           new SubQuerySearchCriteria(SalesOrder.RETAIL_STORE_PROPERTY, retailStore, RetailStore.ID_PROPERTY)));
    }

    public SalesOrderRequest<T> filterByMemberAccount(MemberAccount... memberAccount){
      if (memberAccount == null || memberAccount.length == 0) {
        throw new IllegalArgumentException("filterByMemberAccount parameter memberAccount cannot be empty");
      }
      return appendSearchCriteria(createMemberAccountCriteria(Operator.EQUAL, (Object[])memberAccount));
    }

    public SalesOrderRequest<T> withMemberAccount(Operator operator, Object... values){
       return appendSearchCriteria(createMemberAccountCriteria(operator, values));
    }

    public SalesOrderRequest<T> withMemberAccountIsUnknown(){
       return withMemberAccount(Operator.IS_NULL);
    }

    public SalesOrderRequest<T> withMemberAccountIsKnown(){
       return withMemberAccount(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createMemberAccountCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesOrder.MEMBER_ACCOUNT_PROPERTY, operator, values);
    }

    public SalesOrderRequest<T> filterByMemberAccount(Long memberAccount){
      if(memberAccount == null){
         return this;
      }
      return withMemberAccount(Operator.EQUAL, memberAccount);
    }
    public SalesOrderRequest<T> withMemberAccountMatching(MemberAccountRequest memberAccount){
       return appendSearchCriteria(new SubQuerySearchCriteria(SalesOrder.MEMBER_ACCOUNT_PROPERTY, memberAccount, MemberAccount.ID_PROPERTY));
    }

    public SalesOrderRequest<T> withoutMemberAccountMatching(MemberAccountRequest memberAccount){
       return appendSearchCriteria(SearchCriteria.not(
           new SubQuerySearchCriteria(SalesOrder.MEMBER_ACCOUNT_PROPERTY, memberAccount, MemberAccount.ID_PROPERTY)));
    }

    public SalesOrderRequest<T> filterBySalesChannel(SalesChannel... salesChannel){
      if (salesChannel == null || salesChannel.length == 0) {
        throw new IllegalArgumentException("filterBySalesChannel parameter salesChannel cannot be empty");
      }
      return appendSearchCriteria(createSalesChannelCriteria(Operator.EQUAL, (Object[])salesChannel));
    }

    public SalesOrderRequest<T> withSalesChannel(Operator operator, Object... values){
       return appendSearchCriteria(createSalesChannelCriteria(operator, values));
    }

    public SalesOrderRequest<T> withSalesChannelIsUnknown(){
       return withSalesChannel(Operator.IS_NULL);
    }

    public SalesOrderRequest<T> withSalesChannelIsKnown(){
       return withSalesChannel(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createSalesChannelCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesOrder.SALES_CHANNEL_PROPERTY, operator, values);
    }

    public SalesOrderRequest<T> filterBySalesChannel(Long salesChannel){
      if(salesChannel == null){
         return this;
      }
      return withSalesChannel(Operator.EQUAL, salesChannel);
    }
    public SalesOrderRequest<T> withSalesChannelMatching(SalesChannelRequest salesChannel){
       return appendSearchCriteria(new SubQuerySearchCriteria(SalesOrder.SALES_CHANNEL_PROPERTY, salesChannel, SalesChannel.ID_PROPERTY));
    }

    public SalesOrderRequest<T> withoutSalesChannelMatching(SalesChannelRequest salesChannel){
       return appendSearchCriteria(SearchCriteria.not(
           new SubQuerySearchCriteria(SalesOrder.SALES_CHANNEL_PROPERTY, salesChannel, SalesChannel.ID_PROPERTY)));
    }

    public SalesOrderRequest<T> filterByOrderStatus(OrderStatus... orderStatus){
      if (orderStatus == null || orderStatus.length == 0) {
        throw new IllegalArgumentException("filterByOrderStatus parameter orderStatus cannot be empty");
      }
      return appendSearchCriteria(createOrderStatusCriteria(Operator.EQUAL, (Object[])orderStatus));
    }

    public SalesOrderRequest<T> withOrderStatus(Operator operator, Object... values){
       return appendSearchCriteria(createOrderStatusCriteria(operator, values));
    }

    public SalesOrderRequest<T> withOrderStatusIsUnknown(){
       return withOrderStatus(Operator.IS_NULL);
    }

    public SalesOrderRequest<T> withOrderStatusIsKnown(){
       return withOrderStatus(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createOrderStatusCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesOrder.ORDER_STATUS_PROPERTY, operator, values);
    }

    public SalesOrderRequest<T> filterByOrderStatus(Long orderStatus){
      if(orderStatus == null){
         return this;
      }
      return withOrderStatus(Operator.EQUAL, orderStatus);
    }
    public SalesOrderRequest<T> withOrderStatusMatching(OrderStatusRequest orderStatus){
       return appendSearchCriteria(new SubQuerySearchCriteria(SalesOrder.ORDER_STATUS_PROPERTY, orderStatus, OrderStatus.ID_PROPERTY));
    }

    public SalesOrderRequest<T> withoutOrderStatusMatching(OrderStatusRequest orderStatus){
       return appendSearchCriteria(SearchCriteria.not(
           new SubQuerySearchCriteria(SalesOrder.ORDER_STATUS_PROPERTY, orderStatus, OrderStatus.ID_PROPERTY)));
    }

    public SalesOrderRequest<T> filterByOrderNumber(String... orderNumber){
      if (orderNumber == null || orderNumber.length == 0) {
        throw new IllegalArgumentException("filterByOrderNumber parameter orderNumber cannot be empty");
      }
      return appendSearchCriteria(createOrderNumberCriteria(Operator.EQUAL, (Object[])orderNumber));
    }

    public SalesOrderRequest<T> withOrderNumber(Operator operator, Object... values){
       return appendSearchCriteria(createOrderNumberCriteria(operator, values));
    }

    public SalesOrderRequest<T> withOrderNumberIsUnknown(){
       return withOrderNumber(Operator.IS_NULL);
    }

    public SalesOrderRequest<T> withOrderNumberIsKnown(){
       return withOrderNumber(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createOrderNumberCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesOrder.ORDER_NUMBER_PROPERTY, operator, values);
    }

    public SalesOrderRequest<T> withOrderNumberIsNot(String orderNumber){
       return withOrderNumber(Operator.NOT_EQUAL, orderNumber);
    }

    public SalesOrderRequest<T> withOrderNumberIn(String... orderNumber){
       return withOrderNumber(Operator.IN, (Object[])orderNumber);
    }

    public SalesOrderRequest<T> withOrderNumberNotIn(String... orderNumber){
       return withOrderNumber(Operator.NOT_IN, (Object[])orderNumber);
    }
    public SalesOrderRequest<T> withOrderNumberGreaterThan(String orderNumber){
       return withOrderNumber(Operator.GREATER_THAN, orderNumber);
    }

    public SalesOrderRequest<T> withOrderNumberGreaterThanOrEqualTo(String orderNumber){
       return withOrderNumber(Operator.GREATER_THAN_OR_EQUAL, orderNumber);
    }

    public SalesOrderRequest<T> withOrderNumberLessThan(String orderNumber){
       return withOrderNumber(Operator.LESS_THAN, orderNumber);
    }

    public SalesOrderRequest<T> withOrderNumberLessThanOrEqualTo(String orderNumber){
       return withOrderNumber(Operator.LESS_THAN_OR_EQUAL, orderNumber);
    }

    public SalesOrderRequest<T> withOrderNumberBetween(String startOfOrderNumber, String endOfOrderNumber){
       return withOrderNumber(Operator.BETWEEN, startOfOrderNumber, endOfOrderNumber);
    }
    public SalesOrderRequest<T> withOrderNumberStartingWith(String orderNumber){
       return withOrderNumber(Operator.BEGIN_WITH, orderNumber);
    }
    public SalesOrderRequest<T> withOrderNumberContaining(String orderNumber){
       return withOrderNumber(Operator.CONTAIN, orderNumber);
    }

    public SalesOrderRequest<T> withOrderNumberNotContaining(String orderNumber){
       return withOrderNumber(Operator.NOT_CONTAIN, orderNumber);
    }

    public SalesOrderRequest<T> withOrderNumberNotStartingWith(String orderNumber){
       return withOrderNumber(Operator.NOT_BEGIN_WITH, orderNumber);
    }

    public SalesOrderRequest<T> withOrderNumberEndingWith(String orderNumber){
       return withOrderNumber(Operator.END_WITH, orderNumber);
    }

    public SalesOrderRequest<T> withOrderNumberNotEndingWith(String orderNumber){
       return withOrderNumber(Operator.NOT_END_WITH, orderNumber);
    }

    public SalesOrderRequest<T> withOrderNumberIs(String orderNumber){
       return withOrderNumber(Operator.EQUAL, orderNumber);
    }

    public SalesOrderRequest<T> withOrderNumberSoundingLike(String orderNumber){
       return withOrderNumber(Operator.SOUNDS_LIKE, orderNumber);
    }



    public SalesOrderRequest<T> filterByBusinessDate(LocalDate... businessDate){
      if (businessDate == null || businessDate.length == 0) {
        throw new IllegalArgumentException("filterByBusinessDate parameter businessDate cannot be empty");
      }
      return appendSearchCriteria(createBusinessDateCriteria(Operator.EQUAL, (Object[])businessDate));
    }

    public SalesOrderRequest<T> withBusinessDate(Operator operator, Object... values){
       return appendSearchCriteria(createBusinessDateCriteria(operator, values));
    }

    public SalesOrderRequest<T> withBusinessDateIsUnknown(){
       return withBusinessDate(Operator.IS_NULL);
    }

    public SalesOrderRequest<T> withBusinessDateIsKnown(){
       return withBusinessDate(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createBusinessDateCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesOrder.BUSINESS_DATE_PROPERTY, operator, values);
    }

    public SalesOrderRequest<T> withBusinessDateIs(LocalDate businessDate){
       return withBusinessDate(Operator.EQUAL, businessDate);
    }

    public SalesOrderRequest<T> withBusinessDateIsNot(LocalDate businessDate){
       return withBusinessDate(Operator.NOT_EQUAL, businessDate);
    }

    public SalesOrderRequest<T> withBusinessDateIn(LocalDate... businessDate){
       return withBusinessDate(Operator.IN, (Object[])businessDate);
    }

    public SalesOrderRequest<T> withBusinessDateNotIn(LocalDate... businessDate){
       return withBusinessDate(Operator.NOT_IN, (Object[])businessDate);
    }
    public SalesOrderRequest<T> withBusinessDateGreaterThan(LocalDate businessDate){
       return withBusinessDate(Operator.GREATER_THAN, businessDate);
    }

    public SalesOrderRequest<T> withBusinessDateGreaterThanOrEqualTo(LocalDate businessDate){
       return withBusinessDate(Operator.GREATER_THAN_OR_EQUAL, businessDate);
    }

    public SalesOrderRequest<T> withBusinessDateLessThan(LocalDate businessDate){
       return withBusinessDate(Operator.LESS_THAN, businessDate);
    }

    public SalesOrderRequest<T> withBusinessDateLessThanOrEqualTo(LocalDate businessDate){
       return withBusinessDate(Operator.LESS_THAN_OR_EQUAL, businessDate);
    }

    public SalesOrderRequest<T> withBusinessDateBetween(LocalDate startOfBusinessDate, LocalDate endOfBusinessDate){
       return withBusinessDate(Operator.BETWEEN, startOfBusinessDate, endOfBusinessDate);
    }
    public SalesOrderRequest<T> withBusinessDateBefore(LocalDate businessDate){
       return withBusinessDate(Operator.LESS_THAN, businessDate);
    }

    public SalesOrderRequest<T> withBusinessDateBefore(Date businessDate){
       return withBusinessDate(Operator.LESS_THAN, businessDate);
    }

    public SalesOrderRequest<T> withBusinessDateAfter(LocalDate businessDate){
       return withBusinessDate(Operator.GREATER_THAN, businessDate);
    }

    public SalesOrderRequest<T> withBusinessDateAfter(Date businessDate){
       return withBusinessDate(Operator.GREATER_THAN, businessDate);
    }

    public SalesOrderRequest<T> withBusinessDateBetween(Date startOfBusinessDate, Date endOfBusinessDate){
       return withBusinessDate(Operator.BETWEEN, startOfBusinessDate, endOfBusinessDate);
    }




    public SalesOrderRequest<T> filterByCurrencyCode(String... currencyCode){
      if (currencyCode == null || currencyCode.length == 0) {
        throw new IllegalArgumentException("filterByCurrencyCode parameter currencyCode cannot be empty");
      }
      return appendSearchCriteria(createCurrencyCodeCriteria(Operator.EQUAL, (Object[])currencyCode));
    }

    public SalesOrderRequest<T> withCurrencyCode(Operator operator, Object... values){
       return appendSearchCriteria(createCurrencyCodeCriteria(operator, values));
    }

    public SalesOrderRequest<T> withCurrencyCodeIsUnknown(){
       return withCurrencyCode(Operator.IS_NULL);
    }

    public SalesOrderRequest<T> withCurrencyCodeIsKnown(){
       return withCurrencyCode(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createCurrencyCodeCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesOrder.CURRENCY_CODE_PROPERTY, operator, values);
    }

    public SalesOrderRequest<T> withCurrencyCodeIsNot(String currencyCode){
       return withCurrencyCode(Operator.NOT_EQUAL, currencyCode);
    }

    public SalesOrderRequest<T> withCurrencyCodeIn(String... currencyCode){
       return withCurrencyCode(Operator.IN, (Object[])currencyCode);
    }

    public SalesOrderRequest<T> withCurrencyCodeNotIn(String... currencyCode){
       return withCurrencyCode(Operator.NOT_IN, (Object[])currencyCode);
    }
    public SalesOrderRequest<T> withCurrencyCodeGreaterThan(String currencyCode){
       return withCurrencyCode(Operator.GREATER_THAN, currencyCode);
    }

    public SalesOrderRequest<T> withCurrencyCodeGreaterThanOrEqualTo(String currencyCode){
       return withCurrencyCode(Operator.GREATER_THAN_OR_EQUAL, currencyCode);
    }

    public SalesOrderRequest<T> withCurrencyCodeLessThan(String currencyCode){
       return withCurrencyCode(Operator.LESS_THAN, currencyCode);
    }

    public SalesOrderRequest<T> withCurrencyCodeLessThanOrEqualTo(String currencyCode){
       return withCurrencyCode(Operator.LESS_THAN_OR_EQUAL, currencyCode);
    }

    public SalesOrderRequest<T> withCurrencyCodeBetween(String startOfCurrencyCode, String endOfCurrencyCode){
       return withCurrencyCode(Operator.BETWEEN, startOfCurrencyCode, endOfCurrencyCode);
    }
    public SalesOrderRequest<T> withCurrencyCodeStartingWith(String currencyCode){
       return withCurrencyCode(Operator.BEGIN_WITH, currencyCode);
    }
    public SalesOrderRequest<T> withCurrencyCodeContaining(String currencyCode){
       return withCurrencyCode(Operator.CONTAIN, currencyCode);
    }

    public SalesOrderRequest<T> withCurrencyCodeNotContaining(String currencyCode){
       return withCurrencyCode(Operator.NOT_CONTAIN, currencyCode);
    }

    public SalesOrderRequest<T> withCurrencyCodeNotStartingWith(String currencyCode){
       return withCurrencyCode(Operator.NOT_BEGIN_WITH, currencyCode);
    }

    public SalesOrderRequest<T> withCurrencyCodeEndingWith(String currencyCode){
       return withCurrencyCode(Operator.END_WITH, currencyCode);
    }

    public SalesOrderRequest<T> withCurrencyCodeNotEndingWith(String currencyCode){
       return withCurrencyCode(Operator.NOT_END_WITH, currencyCode);
    }

    public SalesOrderRequest<T> withCurrencyCodeIs(String currencyCode){
       return withCurrencyCode(Operator.EQUAL, currencyCode);
    }

    public SalesOrderRequest<T> withCurrencyCodeSoundingLike(String currencyCode){
       return withCurrencyCode(Operator.SOUNDS_LIKE, currencyCode);
    }



    public SalesOrderRequest<T> filterByTotalMinor(Integer... totalMinor){
      if (totalMinor == null || totalMinor.length == 0) {
        throw new IllegalArgumentException("filterByTotalMinor parameter totalMinor cannot be empty");
      }
      return appendSearchCriteria(createTotalMinorCriteria(Operator.EQUAL, (Object[])totalMinor));
    }

    public SalesOrderRequest<T> withTotalMinor(Operator operator, Object... values){
       return appendSearchCriteria(createTotalMinorCriteria(operator, values));
    }

    public SalesOrderRequest<T> withTotalMinorIsUnknown(){
       return withTotalMinor(Operator.IS_NULL);
    }

    public SalesOrderRequest<T> withTotalMinorIsKnown(){
       return withTotalMinor(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createTotalMinorCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesOrder.TOTAL_MINOR_PROPERTY, operator, values);
    }

    public SalesOrderRequest<T> withTotalMinorIs(Integer totalMinor){
       return withTotalMinor(Operator.EQUAL, totalMinor);
    }

    public SalesOrderRequest<T> withTotalMinorIsNot(Integer totalMinor){
       return withTotalMinor(Operator.NOT_EQUAL, totalMinor);
    }

    public SalesOrderRequest<T> withTotalMinorIn(Integer... totalMinor){
       return withTotalMinor(Operator.IN, (Object[])totalMinor);
    }

    public SalesOrderRequest<T> withTotalMinorNotIn(Integer... totalMinor){
       return withTotalMinor(Operator.NOT_IN, (Object[])totalMinor);
    }
    public SalesOrderRequest<T> withTotalMinorGreaterThan(Integer totalMinor){
       return withTotalMinor(Operator.GREATER_THAN, totalMinor);
    }

    public SalesOrderRequest<T> withTotalMinorGreaterThanOrEqualTo(Integer totalMinor){
       return withTotalMinor(Operator.GREATER_THAN_OR_EQUAL, totalMinor);
    }

    public SalesOrderRequest<T> withTotalMinorLessThan(Integer totalMinor){
       return withTotalMinor(Operator.LESS_THAN, totalMinor);
    }

    public SalesOrderRequest<T> withTotalMinorLessThanOrEqualTo(Integer totalMinor){
       return withTotalMinor(Operator.LESS_THAN_OR_EQUAL, totalMinor);
    }

    public SalesOrderRequest<T> withTotalMinorBetween(Integer startOfTotalMinor, Integer endOfTotalMinor){
       return withTotalMinor(Operator.BETWEEN, startOfTotalMinor, endOfTotalMinor);
    }



    public SalesOrderRequest<T> filterByCostMinor(Integer... costMinor){
      if (costMinor == null || costMinor.length == 0) {
        throw new IllegalArgumentException("filterByCostMinor parameter costMinor cannot be empty");
      }
      return appendSearchCriteria(createCostMinorCriteria(Operator.EQUAL, (Object[])costMinor));
    }

    public SalesOrderRequest<T> withCostMinor(Operator operator, Object... values){
       return appendSearchCriteria(createCostMinorCriteria(operator, values));
    }

    public SalesOrderRequest<T> withCostMinorIsUnknown(){
       return withCostMinor(Operator.IS_NULL);
    }

    public SalesOrderRequest<T> withCostMinorIsKnown(){
       return withCostMinor(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createCostMinorCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesOrder.COST_MINOR_PROPERTY, operator, values);
    }

    public SalesOrderRequest<T> withCostMinorIs(Integer costMinor){
       return withCostMinor(Operator.EQUAL, costMinor);
    }

    public SalesOrderRequest<T> withCostMinorIsNot(Integer costMinor){
       return withCostMinor(Operator.NOT_EQUAL, costMinor);
    }

    public SalesOrderRequest<T> withCostMinorIn(Integer... costMinor){
       return withCostMinor(Operator.IN, (Object[])costMinor);
    }

    public SalesOrderRequest<T> withCostMinorNotIn(Integer... costMinor){
       return withCostMinor(Operator.NOT_IN, (Object[])costMinor);
    }
    public SalesOrderRequest<T> withCostMinorGreaterThan(Integer costMinor){
       return withCostMinor(Operator.GREATER_THAN, costMinor);
    }

    public SalesOrderRequest<T> withCostMinorGreaterThanOrEqualTo(Integer costMinor){
       return withCostMinor(Operator.GREATER_THAN_OR_EQUAL, costMinor);
    }

    public SalesOrderRequest<T> withCostMinorLessThan(Integer costMinor){
       return withCostMinor(Operator.LESS_THAN, costMinor);
    }

    public SalesOrderRequest<T> withCostMinorLessThanOrEqualTo(Integer costMinor){
       return withCostMinor(Operator.LESS_THAN_OR_EQUAL, costMinor);
    }

    public SalesOrderRequest<T> withCostMinorBetween(Integer startOfCostMinor, Integer endOfCostMinor){
       return withCostMinor(Operator.BETWEEN, startOfCostMinor, endOfCostMinor);
    }



    public SalesOrderRequest<T> filterByCreateTime(LocalDateTime... createTime){
      if (createTime == null || createTime.length == 0) {
        throw new IllegalArgumentException("filterByCreateTime parameter createTime cannot be empty");
      }
      return appendSearchCriteria(createCreateTimeCriteria(Operator.EQUAL, (Object[])createTime));
    }

    public SalesOrderRequest<T> withCreateTime(Operator operator, Object... values){
       return appendSearchCriteria(createCreateTimeCriteria(operator, values));
    }

    public SalesOrderRequest<T> withCreateTimeIsUnknown(){
       return withCreateTime(Operator.IS_NULL);
    }

    public SalesOrderRequest<T> withCreateTimeIsKnown(){
       return withCreateTime(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createCreateTimeCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesOrder.CREATE_TIME_PROPERTY, operator, values);
    }

    public SalesOrderRequest<T> withCreateTimeIs(LocalDateTime createTime){
       return withCreateTime(Operator.EQUAL, createTime);
    }

    public SalesOrderRequest<T> withCreateTimeIsNot(LocalDateTime createTime){
       return withCreateTime(Operator.NOT_EQUAL, createTime);
    }

    public SalesOrderRequest<T> withCreateTimeIn(LocalDateTime... createTime){
       return withCreateTime(Operator.IN, (Object[])createTime);
    }

    public SalesOrderRequest<T> withCreateTimeNotIn(LocalDateTime... createTime){
       return withCreateTime(Operator.NOT_IN, (Object[])createTime);
    }
    public SalesOrderRequest<T> withCreateTimeGreaterThan(LocalDateTime createTime){
       return withCreateTime(Operator.GREATER_THAN, createTime);
    }

    public SalesOrderRequest<T> withCreateTimeGreaterThanOrEqualTo(LocalDateTime createTime){
       return withCreateTime(Operator.GREATER_THAN_OR_EQUAL, createTime);
    }

    public SalesOrderRequest<T> withCreateTimeLessThan(LocalDateTime createTime){
       return withCreateTime(Operator.LESS_THAN, createTime);
    }

    public SalesOrderRequest<T> withCreateTimeLessThanOrEqualTo(LocalDateTime createTime){
       return withCreateTime(Operator.LESS_THAN_OR_EQUAL, createTime);
    }

    public SalesOrderRequest<T> withCreateTimeBetween(LocalDateTime startOfCreateTime, LocalDateTime endOfCreateTime){
       return withCreateTime(Operator.BETWEEN, startOfCreateTime, endOfCreateTime);
    }
    public SalesOrderRequest<T> withCreateTimeBefore(LocalDateTime createTime){
       return withCreateTime(Operator.LESS_THAN, createTime);
    }

    public SalesOrderRequest<T> withCreateTimeBefore(Date createTime){
       return withCreateTime(Operator.LESS_THAN, createTime);
    }

    public SalesOrderRequest<T> withCreateTimeAfter(LocalDateTime createTime){
       return withCreateTime(Operator.GREATER_THAN, createTime);
    }

    public SalesOrderRequest<T> withCreateTimeAfter(Date createTime){
       return withCreateTime(Operator.GREATER_THAN, createTime);
    }

    public SalesOrderRequest<T> withCreateTimeBetween(Date startOfCreateTime, Date endOfCreateTime){
       return withCreateTime(Operator.BETWEEN, startOfCreateTime, endOfCreateTime);
    }




    public SalesOrderRequest<T> filterByUpdateTime(LocalDateTime... updateTime){
      if (updateTime == null || updateTime.length == 0) {
        throw new IllegalArgumentException("filterByUpdateTime parameter updateTime cannot be empty");
      }
      return appendSearchCriteria(createUpdateTimeCriteria(Operator.EQUAL, (Object[])updateTime));
    }

    public SalesOrderRequest<T> withUpdateTime(Operator operator, Object... values){
       return appendSearchCriteria(createUpdateTimeCriteria(operator, values));
    }

    public SalesOrderRequest<T> withUpdateTimeIsUnknown(){
       return withUpdateTime(Operator.IS_NULL);
    }

    public SalesOrderRequest<T> withUpdateTimeIsKnown(){
       return withUpdateTime(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createUpdateTimeCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesOrder.UPDATE_TIME_PROPERTY, operator, values);
    }

    public SalesOrderRequest<T> withUpdateTimeIs(LocalDateTime updateTime){
       return withUpdateTime(Operator.EQUAL, updateTime);
    }

    public SalesOrderRequest<T> withUpdateTimeIsNot(LocalDateTime updateTime){
       return withUpdateTime(Operator.NOT_EQUAL, updateTime);
    }

    public SalesOrderRequest<T> withUpdateTimeIn(LocalDateTime... updateTime){
       return withUpdateTime(Operator.IN, (Object[])updateTime);
    }

    public SalesOrderRequest<T> withUpdateTimeNotIn(LocalDateTime... updateTime){
       return withUpdateTime(Operator.NOT_IN, (Object[])updateTime);
    }
    public SalesOrderRequest<T> withUpdateTimeGreaterThan(LocalDateTime updateTime){
       return withUpdateTime(Operator.GREATER_THAN, updateTime);
    }

    public SalesOrderRequest<T> withUpdateTimeGreaterThanOrEqualTo(LocalDateTime updateTime){
       return withUpdateTime(Operator.GREATER_THAN_OR_EQUAL, updateTime);
    }

    public SalesOrderRequest<T> withUpdateTimeLessThan(LocalDateTime updateTime){
       return withUpdateTime(Operator.LESS_THAN, updateTime);
    }

    public SalesOrderRequest<T> withUpdateTimeLessThanOrEqualTo(LocalDateTime updateTime){
       return withUpdateTime(Operator.LESS_THAN_OR_EQUAL, updateTime);
    }

    public SalesOrderRequest<T> withUpdateTimeBetween(LocalDateTime startOfUpdateTime, LocalDateTime endOfUpdateTime){
       return withUpdateTime(Operator.BETWEEN, startOfUpdateTime, endOfUpdateTime);
    }
    public SalesOrderRequest<T> withUpdateTimeBefore(LocalDateTime updateTime){
       return withUpdateTime(Operator.LESS_THAN, updateTime);
    }

    public SalesOrderRequest<T> withUpdateTimeBefore(Date updateTime){
       return withUpdateTime(Operator.LESS_THAN, updateTime);
    }

    public SalesOrderRequest<T> withUpdateTimeAfter(LocalDateTime updateTime){
       return withUpdateTime(Operator.GREATER_THAN, updateTime);
    }

    public SalesOrderRequest<T> withUpdateTimeAfter(Date updateTime){
       return withUpdateTime(Operator.GREATER_THAN, updateTime);
    }

    public SalesOrderRequest<T> withUpdateTimeBetween(Date startOfUpdateTime, Date endOfUpdateTime){
       return withUpdateTime(Operator.BETWEEN, startOfUpdateTime, endOfUpdateTime);
    }




    public SalesOrderRequest<T> filterByVersion(Long... version){
      if (version == null || version.length == 0) {
        throw new IllegalArgumentException("filterByVersion parameter version cannot be empty");
      }
      return appendSearchCriteria(createVersionCriteria(Operator.EQUAL, (Object[])version));
    }

    public SalesOrderRequest<T> withVersion(Operator operator, Object... values){
       return appendSearchCriteria(createVersionCriteria(operator, values));
    }

    public SalesOrderRequest<T> withVersionIsUnknown(){
       return withVersion(Operator.IS_NULL);
    }

    public SalesOrderRequest<T> withVersionIsKnown(){
       return withVersion(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createVersionCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesOrder.VERSION_PROPERTY, operator, values);
    }

    public SalesOrderRequest<T> withVersionIs(Long version){
       return withVersion(Operator.EQUAL, version);
    }

    public SalesOrderRequest<T> withVersionIsNot(Long version){
       return withVersion(Operator.NOT_EQUAL, version);
    }

    public SalesOrderRequest<T> withVersionIn(Long... version){
       return withVersion(Operator.IN, (Object[])version);
    }

    public SalesOrderRequest<T> withVersionNotIn(Long... version){
       return withVersion(Operator.NOT_IN, (Object[])version);
    }
    public SalesOrderRequest<T> withVersionGreaterThan(Long version){
       return withVersion(Operator.GREATER_THAN, version);
    }

    public SalesOrderRequest<T> withVersionGreaterThanOrEqualTo(Long version){
       return withVersion(Operator.GREATER_THAN_OR_EQUAL, version);
    }

    public SalesOrderRequest<T> withVersionLessThan(Long version){
       return withVersion(Operator.LESS_THAN, version);
    }

    public SalesOrderRequest<T> withVersionLessThanOrEqualTo(Long version){
       return withVersion(Operator.LESS_THAN_OR_EQUAL, version);
    }

    public SalesOrderRequest<T> withVersionBetween(Long startOfVersion, Long endOfVersion){
       return withVersion(Operator.BETWEEN, startOfVersion, endOfVersion);
    }


    public SalesOrderRequest<T> withSalesLineListMatching(SalesLineRequest salesLineRequest){
        return appendSearchCriteria(new SubQuerySearchCriteria(SalesOrder.ID_PROPERTY, salesLineRequest, SalesLine.SALES_ORDER_PROPERTY));
    }

    public SalesOrderRequest<T> withoutSalesLineListMatching(SalesLineRequest salesLineRequest){
        return appendSearchCriteria(SearchCriteria.not(new SubQuerySearchCriteria(SalesOrder.ID_PROPERTY, salesLineRequest, SalesLine.SALES_ORDER_PROPERTY)));
    }

    public SalesOrderRequest<T> haveSalesLines(){
        return withSalesLineListMatching(Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> haveNoSalesLines(){
        return withoutSalesLineListMatching(Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> count(){
        super.count();
        setPageCountOperation(io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.NAMED_COUNT, "count", null, null));
        return this;
    }
    public SalesOrderRequest<T> countAs(String retName){
        super.count(retName);
        setPageCountOperation(io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.NAMED_COUNT, "countAs", retName, null));
        return this;
    }
    public SalesOrderRequest minTotalMinor(){
        return minTotalMinorAs(prefix("minOf",SalesOrder.TOTAL_MINOR_PROPERTY));
    }

    public SalesOrderRequest minTotalMinorAs(String retName){
        super.min(retName, SalesOrder.TOTAL_MINOR_PROPERTY);
        return this;
    }
    public SalesOrderRequest maxTotalMinor(){
        return maxTotalMinorAs(prefix("maxOf",SalesOrder.TOTAL_MINOR_PROPERTY));
    }

    public SalesOrderRequest maxTotalMinorAs(String retName){
        super.max(retName, SalesOrder.TOTAL_MINOR_PROPERTY);
        return this;
    }
    public SalesOrderRequest sumTotalMinor(){
        return sumTotalMinorAs(prefix("sumOf",SalesOrder.TOTAL_MINOR_PROPERTY));
    }

    public SalesOrderRequest sumTotalMinorAs(String retName){
        super.sum(retName, SalesOrder.TOTAL_MINOR_PROPERTY);
        return this;
    }
    public SalesOrderRequest avgTotalMinor(){
        return avgTotalMinorAs(prefix("avgOf",SalesOrder.TOTAL_MINOR_PROPERTY));
    }

    public SalesOrderRequest avgTotalMinorAs(String retName){
        super.avg(retName, SalesOrder.TOTAL_MINOR_PROPERTY);
        return this;
    }
    public SalesOrderRequest standardDeviationTotalMinor(){
        return standardDeviationTotalMinorAs(prefix("standardDeviationOf",SalesOrder.TOTAL_MINOR_PROPERTY));
    }

    public SalesOrderRequest standardDeviationTotalMinorAs(String retName){
        super.standardDeviation(retName, SalesOrder.TOTAL_MINOR_PROPERTY);
        return this;
    }
    public SalesOrderRequest squareRootOfPopulationStandardDeviationTotalMinor(){
        return squareRootOfPopulationStandardDeviationTotalMinorAs(prefix("squareRootOfPopulationStandardDeviationOf",SalesOrder.TOTAL_MINOR_PROPERTY));
    }

    public SalesOrderRequest squareRootOfPopulationStandardDeviationTotalMinorAs(String retName){
        super.squareRootOfPopulationStandardDeviation(retName, SalesOrder.TOTAL_MINOR_PROPERTY);
        return this;
    }
    public SalesOrderRequest sampleVarianceTotalMinor(){
        return sampleVarianceTotalMinorAs(prefix("sampleVarianceOf",SalesOrder.TOTAL_MINOR_PROPERTY));
    }

    public SalesOrderRequest sampleVarianceTotalMinorAs(String retName){
        super.sampleVariance(retName, SalesOrder.TOTAL_MINOR_PROPERTY);
        return this;
    }
    public SalesOrderRequest samplePopulationVarianceTotalMinor(){
        return samplePopulationVarianceTotalMinorAs(prefix("samplePopulationVarianceOf",SalesOrder.TOTAL_MINOR_PROPERTY));
    }

    public SalesOrderRequest samplePopulationVarianceTotalMinorAs(String retName){
        super.samplePopulationVariance(retName, SalesOrder.TOTAL_MINOR_PROPERTY);
        return this;
    }
    public SalesOrderRequest minCostMinor(){
        return minCostMinorAs(prefix("minOf",SalesOrder.COST_MINOR_PROPERTY));
    }

    public SalesOrderRequest minCostMinorAs(String retName){
        super.min(retName, SalesOrder.COST_MINOR_PROPERTY);
        return this;
    }
    public SalesOrderRequest maxCostMinor(){
        return maxCostMinorAs(prefix("maxOf",SalesOrder.COST_MINOR_PROPERTY));
    }

    public SalesOrderRequest maxCostMinorAs(String retName){
        super.max(retName, SalesOrder.COST_MINOR_PROPERTY);
        return this;
    }
    public SalesOrderRequest sumCostMinor(){
        return sumCostMinorAs(prefix("sumOf",SalesOrder.COST_MINOR_PROPERTY));
    }

    public SalesOrderRequest sumCostMinorAs(String retName){
        super.sum(retName, SalesOrder.COST_MINOR_PROPERTY);
        return this;
    }
    public SalesOrderRequest avgCostMinor(){
        return avgCostMinorAs(prefix("avgOf",SalesOrder.COST_MINOR_PROPERTY));
    }

    public SalesOrderRequest avgCostMinorAs(String retName){
        super.avg(retName, SalesOrder.COST_MINOR_PROPERTY);
        return this;
    }
    public SalesOrderRequest standardDeviationCostMinor(){
        return standardDeviationCostMinorAs(prefix("standardDeviationOf",SalesOrder.COST_MINOR_PROPERTY));
    }

    public SalesOrderRequest standardDeviationCostMinorAs(String retName){
        super.standardDeviation(retName, SalesOrder.COST_MINOR_PROPERTY);
        return this;
    }
    public SalesOrderRequest squareRootOfPopulationStandardDeviationCostMinor(){
        return squareRootOfPopulationStandardDeviationCostMinorAs(prefix("squareRootOfPopulationStandardDeviationOf",SalesOrder.COST_MINOR_PROPERTY));
    }

    public SalesOrderRequest squareRootOfPopulationStandardDeviationCostMinorAs(String retName){
        super.squareRootOfPopulationStandardDeviation(retName, SalesOrder.COST_MINOR_PROPERTY);
        return this;
    }
    public SalesOrderRequest sampleVarianceCostMinor(){
        return sampleVarianceCostMinorAs(prefix("sampleVarianceOf",SalesOrder.COST_MINOR_PROPERTY));
    }

    public SalesOrderRequest sampleVarianceCostMinorAs(String retName){
        super.sampleVariance(retName, SalesOrder.COST_MINOR_PROPERTY);
        return this;
    }
    public SalesOrderRequest samplePopulationVarianceCostMinor(){
        return samplePopulationVarianceCostMinorAs(prefix("samplePopulationVarianceOf",SalesOrder.COST_MINOR_PROPERTY));
    }

    public SalesOrderRequest samplePopulationVarianceCostMinorAs(String retName){
        super.samplePopulationVariance(retName, SalesOrder.COST_MINOR_PROPERTY);
        return this;
    }
    public SalesOrderRequest<T> groupByRetailStoreWithDetails(){
       return groupByRetailStoreWithDetails(Q.retailStores().unlimited());
    }

    public SalesOrderRequest<T> groupByRetailStoreWithDetails(RetailStoreRequest subRequest){
       aggregate(SalesOrder.RETAIL_STORE_PROPERTY, subRequest);
       return this;
    }

    public SalesOrderRequest<T> groupByMemberAccountWithDetails(){
       return groupByMemberAccountWithDetails(Q.memberAccounts().unlimited());
    }

    public SalesOrderRequest<T> groupByMemberAccountWithDetails(MemberAccountRequest subRequest){
       aggregate(SalesOrder.MEMBER_ACCOUNT_PROPERTY, subRequest);
       return this;
    }

    public SalesOrderRequest<T> groupBySalesChannelWithDetails(){
       return groupBySalesChannelWithDetails(Q.salesChannels().unlimited());
    }

    public SalesOrderRequest<T> groupBySalesChannelWithDetails(SalesChannelRequest subRequest){
       aggregate(SalesOrder.SALES_CHANNEL_PROPERTY, subRequest);
       return this;
    }

    public SalesOrderRequest<T> groupByOrderStatusWithDetails(){
       return groupByOrderStatusWithDetails(Q.orderStatuses().unlimited());
    }

    public SalesOrderRequest<T> groupByOrderStatusWithDetails(OrderStatusRequest subRequest){
       aggregate(SalesOrder.ORDER_STATUS_PROPERTY, subRequest);
       return this;
    }









    public SalesOrderRequest<T> countDistinctId(){
        return countDistinctIdAs("id_distinct_count");
    }

    public SalesOrderRequest<T> countDistinctIdAs(String alias){
        super.countDistinctProperty(alias, SalesOrder.ID_PROPERTY);
        return this;
    }
    public SalesOrderRequest<T> countDistinctRetailStore(){
        return countDistinctRetailStoreAs("retail_store_distinct_count");
    }

    public SalesOrderRequest<T> countDistinctRetailStoreAs(String alias){
        super.countDistinctProperty(alias, SalesOrder.RETAIL_STORE_PROPERTY);
        return this;
    }
    public SalesOrderRequest<T> countDistinctMemberAccount(){
        return countDistinctMemberAccountAs("member_account_distinct_count");
    }

    public SalesOrderRequest<T> countDistinctMemberAccountAs(String alias){
        super.countDistinctProperty(alias, SalesOrder.MEMBER_ACCOUNT_PROPERTY);
        return this;
    }
    public SalesOrderRequest<T> countDistinctSalesChannel(){
        return countDistinctSalesChannelAs("sales_channel_distinct_count");
    }

    public SalesOrderRequest<T> countDistinctSalesChannelAs(String alias){
        super.countDistinctProperty(alias, SalesOrder.SALES_CHANNEL_PROPERTY);
        return this;
    }
    public SalesOrderRequest<T> countDistinctOrderStatus(){
        return countDistinctOrderStatusAs("order_status_distinct_count");
    }

    public SalesOrderRequest<T> countDistinctOrderStatusAs(String alias){
        super.countDistinctProperty(alias, SalesOrder.ORDER_STATUS_PROPERTY);
        return this;
    }
    public SalesOrderRequest<T> countDistinctOrderNumber(){
        return countDistinctOrderNumberAs("order_number_distinct_count");
    }

    public SalesOrderRequest<T> countDistinctOrderNumberAs(String alias){
        super.countDistinctProperty(alias, SalesOrder.ORDER_NUMBER_PROPERTY);
        return this;
    }
    public SalesOrderRequest<T> countDistinctBusinessDate(){
        return countDistinctBusinessDateAs("business_date_distinct_count");
    }

    public SalesOrderRequest<T> countDistinctBusinessDateAs(String alias){
        super.countDistinctProperty(alias, SalesOrder.BUSINESS_DATE_PROPERTY);
        return this;
    }
    public SalesOrderRequest<T> countDistinctCurrencyCode(){
        return countDistinctCurrencyCodeAs("currency_code_distinct_count");
    }

    public SalesOrderRequest<T> countDistinctCurrencyCodeAs(String alias){
        super.countDistinctProperty(alias, SalesOrder.CURRENCY_CODE_PROPERTY);
        return this;
    }
    public SalesOrderRequest<T> countDistinctTotalMinor(){
        return countDistinctTotalMinorAs("total_minor_distinct_count");
    }

    public SalesOrderRequest<T> countDistinctTotalMinorAs(String alias){
        super.countDistinctProperty(alias, SalesOrder.TOTAL_MINOR_PROPERTY);
        return this;
    }
    public SalesOrderRequest<T> countDistinctCostMinor(){
        return countDistinctCostMinorAs("cost_minor_distinct_count");
    }

    public SalesOrderRequest<T> countDistinctCostMinorAs(String alias){
        super.countDistinctProperty(alias, SalesOrder.COST_MINOR_PROPERTY);
        return this;
    }
    public SalesOrderRequest<T> countDistinctCreateTime(){
        return countDistinctCreateTimeAs("create_time_distinct_count");
    }

    public SalesOrderRequest<T> countDistinctCreateTimeAs(String alias){
        super.countDistinctProperty(alias, SalesOrder.CREATE_TIME_PROPERTY);
        return this;
    }
    public SalesOrderRequest<T> countDistinctUpdateTime(){
        return countDistinctUpdateTimeAs("update_time_distinct_count");
    }

    public SalesOrderRequest<T> countDistinctUpdateTimeAs(String alias){
        super.countDistinctProperty(alias, SalesOrder.UPDATE_TIME_PROPERTY);
        return this;
    }
    public SalesOrderRequest<T> countDistinctVersion(){
        return countDistinctVersionAs("version_distinct_count");
    }

    public SalesOrderRequest<T> countDistinctVersionAs(String alias){
        super.countDistinctProperty(alias, SalesOrder.VERSION_PROPERTY);
        return this;
    }
    public SalesOrderRequest<T> groupBySalesLinesWithDetails(SalesLineRequest subRequest){
       aggregate(SalesOrder.SALES_LINE_LIST_PROPERTY, subRequest);
       return this;
    }

    public SalesOrderRequest<T> groupById(){
       groupBy(SalesOrder.ID_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> groupByIdAs(String retName){
       groupBy(retName, SalesOrder.ID_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> groupByIdWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesOrder.ID_PROPERTY, function);
       return this;
    }
    public SalesOrderRequest<T> groupByRetailStoreWith(RetailStoreRequest subRequest){
       groupBy(SalesOrder.RETAIL_STORE_PROPERTY, subRequest,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "groupByRetailStoreWith", null, "retail_store"));
       return this;
    }
    public SalesOrderRequest<T> groupByRetailStore(){
       groupBy(SalesOrder.RETAIL_STORE_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> groupByRetailStoreAs(String retName){
       groupBy(retName, SalesOrder.RETAIL_STORE_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> groupByRetailStoreWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesOrder.RETAIL_STORE_PROPERTY, function);
       return this;
    }
    public SalesOrderRequest<T> groupByMemberAccountWith(MemberAccountRequest subRequest){
       groupBy(SalesOrder.MEMBER_ACCOUNT_PROPERTY, subRequest,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "groupByMemberAccountWith", null, "member_account"));
       return this;
    }
    public SalesOrderRequest<T> groupByMemberAccount(){
       groupBy(SalesOrder.MEMBER_ACCOUNT_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> groupByMemberAccountAs(String retName){
       groupBy(retName, SalesOrder.MEMBER_ACCOUNT_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> groupByMemberAccountWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesOrder.MEMBER_ACCOUNT_PROPERTY, function);
       return this;
    }
    public SalesOrderRequest<T> groupBySalesChannelWith(SalesChannelRequest subRequest){
       groupBy(SalesOrder.SALES_CHANNEL_PROPERTY, subRequest,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "groupBySalesChannelWith", null, "sales_channel"));
       return this;
    }
    public SalesOrderRequest<T> groupBySalesChannel(){
       groupBy(SalesOrder.SALES_CHANNEL_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> groupBySalesChannelAs(String retName){
       groupBy(retName, SalesOrder.SALES_CHANNEL_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> groupBySalesChannelWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesOrder.SALES_CHANNEL_PROPERTY, function);
       return this;
    }
    public SalesOrderRequest<T> groupByOrderStatusWith(OrderStatusRequest subRequest){
       groupBy(SalesOrder.ORDER_STATUS_PROPERTY, subRequest,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "groupByOrderStatusWith", null, "order_status"));
       return this;
    }
    public SalesOrderRequest<T> groupByOrderStatus(){
       groupBy(SalesOrder.ORDER_STATUS_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> groupByOrderStatusAs(String retName){
       groupBy(retName, SalesOrder.ORDER_STATUS_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> groupByOrderStatusWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesOrder.ORDER_STATUS_PROPERTY, function);
       return this;
    }

    public SalesOrderRequest<T> groupByOrderNumber(){
       groupBy(SalesOrder.ORDER_NUMBER_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> groupByOrderNumberAs(String retName){
       groupBy(retName, SalesOrder.ORDER_NUMBER_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> groupByOrderNumberWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesOrder.ORDER_NUMBER_PROPERTY, function);
       return this;
    }

    public SalesOrderRequest<T> groupByBusinessDate(){
       groupBy(SalesOrder.BUSINESS_DATE_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> groupByBusinessDateAs(String retName){
       groupBy(retName, SalesOrder.BUSINESS_DATE_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> groupByBusinessDateWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesOrder.BUSINESS_DATE_PROPERTY, function);
       return this;
    }

    public SalesOrderRequest<T> groupByCurrencyCode(){
       groupBy(SalesOrder.CURRENCY_CODE_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> groupByCurrencyCodeAs(String retName){
       groupBy(retName, SalesOrder.CURRENCY_CODE_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> groupByCurrencyCodeWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesOrder.CURRENCY_CODE_PROPERTY, function);
       return this;
    }

    public SalesOrderRequest<T> groupByTotalMinor(){
       groupBy(SalesOrder.TOTAL_MINOR_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> groupByTotalMinorAs(String retName){
       groupBy(retName, SalesOrder.TOTAL_MINOR_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> groupByTotalMinorWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesOrder.TOTAL_MINOR_PROPERTY, function);
       return this;
    }

    public SalesOrderRequest<T> groupByCostMinor(){
       groupBy(SalesOrder.COST_MINOR_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> groupByCostMinorAs(String retName){
       groupBy(retName, SalesOrder.COST_MINOR_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> groupByCostMinorWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesOrder.COST_MINOR_PROPERTY, function);
       return this;
    }

    public SalesOrderRequest<T> groupByCreateTime(){
       groupBy(SalesOrder.CREATE_TIME_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> groupByCreateTimeAs(String retName){
       groupBy(retName, SalesOrder.CREATE_TIME_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> groupByCreateTimeWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesOrder.CREATE_TIME_PROPERTY, function);
       return this;
    }

    public SalesOrderRequest<T> groupByUpdateTime(){
       groupBy(SalesOrder.UPDATE_TIME_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> groupByUpdateTimeAs(String retName){
       groupBy(retName, SalesOrder.UPDATE_TIME_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> groupByUpdateTimeWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesOrder.UPDATE_TIME_PROPERTY, function);
       return this;
    }

    public SalesOrderRequest<T> groupByVersion(){
       groupBy(SalesOrder.VERSION_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> groupByVersionAs(String retName){
       groupBy(retName, SalesOrder.VERSION_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> groupByVersionWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesOrder.VERSION_PROPERTY, function);
       return this;
    }

    public SalesOrderRequest<T> withSalesChannelIsOnline(){
       filterBySalesChannel(com.example.retailinsightservice.Constants.SALES_CHANNEL_ONLINE);
       return this;
    }


    public SalesOrderRequest<T> withSalesChannelIsCounter(){
       filterBySalesChannel(com.example.retailinsightservice.Constants.SALES_CHANNEL_COUNTER);
       return this;
    }


    public SalesOrderRequest<T> withOrderStatusIsDraft(){
       filterByOrderStatus(com.example.retailinsightservice.Constants.ORDER_STATUS_DRAFT);
       return this;
    }


    public SalesOrderRequest<T> withOrderStatusIsConfirmed(){
       filterByOrderStatus(com.example.retailinsightservice.Constants.ORDER_STATUS_CONFIRMED);
       return this;
    }


    public SalesOrderRequest<T> withOrderStatusIsPaid(){
       filterByOrderStatus(com.example.retailinsightservice.Constants.ORDER_STATUS_PAID);
       return this;
    }


    public SalesOrderRequest<T> withOrderStatusIsCancelled(){
       filterByOrderStatus(com.example.retailinsightservice.Constants.ORDER_STATUS_CANCELLED);
       return this;
    }




    public SalesOrderRequest<T> orderByIdAscending(){
       addOrderByAscending(SalesOrder.ID_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> orderByIdDescending(){
       addOrderByDescending(SalesOrder.ID_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> orderByRetailStoreAscending(){
       addOrderByAscending(SalesOrder.RETAIL_STORE_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> orderByRetailStoreDescending(){
       addOrderByDescending(SalesOrder.RETAIL_STORE_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> orderByMemberAccountAscending(){
       addOrderByAscending(SalesOrder.MEMBER_ACCOUNT_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> orderByMemberAccountDescending(){
       addOrderByDescending(SalesOrder.MEMBER_ACCOUNT_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> orderBySalesChannelAscending(){
       addOrderByAscending(SalesOrder.SALES_CHANNEL_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> orderBySalesChannelDescending(){
       addOrderByDescending(SalesOrder.SALES_CHANNEL_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> orderByOrderStatusAscending(){
       addOrderByAscending(SalesOrder.ORDER_STATUS_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> orderByOrderStatusDescending(){
       addOrderByDescending(SalesOrder.ORDER_STATUS_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> orderByOrderNumberAscending(){
       addOrderByAscending(SalesOrder.ORDER_NUMBER_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> orderByOrderNumberDescending(){
       addOrderByDescending(SalesOrder.ORDER_NUMBER_PROPERTY);
       return this;
    }
    public SalesOrderRequest<T> orderByOrderNumberAscendingUsingGBK(){
       addOrderByAscendingUsingGBK(SalesOrder.ORDER_NUMBER_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> orderByOrderNumberDescendingUsingGBK(){
       addOrderByDescendingUsingGBK(SalesOrder.ORDER_NUMBER_PROPERTY);
       return this;
    }
    public SalesOrderRequest<T> orderByBusinessDateAscending(){
       addOrderByAscending(SalesOrder.BUSINESS_DATE_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> orderByBusinessDateDescending(){
       addOrderByDescending(SalesOrder.BUSINESS_DATE_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> orderByCurrencyCodeAscending(){
       addOrderByAscending(SalesOrder.CURRENCY_CODE_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> orderByCurrencyCodeDescending(){
       addOrderByDescending(SalesOrder.CURRENCY_CODE_PROPERTY);
       return this;
    }
    public SalesOrderRequest<T> orderByCurrencyCodeAscendingUsingGBK(){
       addOrderByAscendingUsingGBK(SalesOrder.CURRENCY_CODE_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> orderByCurrencyCodeDescendingUsingGBK(){
       addOrderByDescendingUsingGBK(SalesOrder.CURRENCY_CODE_PROPERTY);
       return this;
    }
    public SalesOrderRequest<T> orderByTotalMinorAscending(){
       addOrderByAscending(SalesOrder.TOTAL_MINOR_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> orderByTotalMinorDescending(){
       addOrderByDescending(SalesOrder.TOTAL_MINOR_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> orderByCostMinorAscending(){
       addOrderByAscending(SalesOrder.COST_MINOR_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> orderByCostMinorDescending(){
       addOrderByDescending(SalesOrder.COST_MINOR_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> orderByCreateTimeAscending(){
       addOrderByAscending(SalesOrder.CREATE_TIME_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> orderByCreateTimeDescending(){
       addOrderByDescending(SalesOrder.CREATE_TIME_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> orderByUpdateTimeAscending(){
       addOrderByAscending(SalesOrder.UPDATE_TIME_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> orderByUpdateTimeDescending(){
       addOrderByDescending(SalesOrder.UPDATE_TIME_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> orderByVersionAscending(){
       addOrderByAscending(SalesOrder.VERSION_PROPERTY);
       return this;
    }

    public SalesOrderRequest<T> orderByVersionDescending(){
       addOrderByDescending(SalesOrder.VERSION_PROPERTY);
       return this;
    }


    public SalesOrderRequest<T> statsFromSalesLinesAs(String name, SalesLineRequest subRequest){
       return statsFromSalesLinesAs(name, subRequest, false);
    }

    public SalesOrderRequest<T> statsFromSalesLinesAs(String name, SalesLineRequest subRequest, boolean singleResult){
       addRelationAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY, singleResult,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "statsFromSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
       return this;
    }

    public SalesOrderRequest<T> statsFromSalesLines(SalesLineRequest subRequest){
       return statsFromSalesLinesAs(REFINEMENTS, subRequest);
    }
    public RetailStoreRequest rollUpToRetailStore(){
       RetailStoreRequest retailStore = Q.retailStores().unlimited();
       this.internalRollUpTo("retail_store", retailStore,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "rollUpToRetailStore", null, "retail_store"));
       return retailStore;
    }

    public MemberAccountRequest rollUpToMemberAccount(){
       MemberAccountRequest memberAccount = Q.memberAccounts().unlimited();
       this.internalRollUpTo("member_account", memberAccount,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "rollUpToMemberAccount", null, "member_account"));
       return memberAccount;
    }

    public SalesChannelRequest rollUpToSalesChannel(){
       SalesChannelRequest salesChannel = Q.salesChannels().unlimited();
       this.internalRollUpTo("sales_channel", salesChannel,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "rollUpToSalesChannel", null, "sales_channel"));
       return salesChannel;
    }

    public OrderStatusRequest rollUpToOrderStatus(){
       OrderStatusRequest orderStatus = Q.orderStatuses().unlimited();
       this.internalRollUpTo("order_status", orderStatus,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "rollUpToOrderStatus", null, "order_status"));
       return orderStatus;
    }









    public SalesOrderRequest<T> countSalesLines(){
        addRelationCount("Count", Q.salesLines().unlimited(), SalesLine.SALES_ORDER_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> countSalesLinesAs(String name){
        addRelationCount(name, Q.salesLines().unlimited(), SalesLine.SALES_ORDER_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> countSalesLinesWith(String name, SalesLineRequest subRequest){
        addRelationCount(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countSalesLinesWith", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> minQuantityOfSalesLines(){
        addRelationScalarAggregate("minQuantityOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minQuantityOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> minQuantityOfSalesLinesAs(String name){
        return minQuantityOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> minQuantityOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minQuantityOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> maxQuantityOfSalesLines(){
        addRelationScalarAggregate("maxQuantityOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxQuantityOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> maxQuantityOfSalesLinesAs(String name){
        return maxQuantityOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> maxQuantityOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxQuantityOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> sumQuantityOfSalesLines(){
        addRelationScalarAggregate("sumQuantityOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumQuantityOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> sumQuantityOfSalesLinesAs(String name){
        return sumQuantityOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> sumQuantityOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumQuantityOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> avgQuantityOfSalesLines(){
        addRelationScalarAggregate("avgQuantityOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgQuantityOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> avgQuantityOfSalesLinesAs(String name){
        return avgQuantityOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> avgQuantityOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgQuantityOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> standardDeviationQuantityOfSalesLines(){
        addRelationScalarAggregate("stdDevQuantityOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationQuantityOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> standardDeviationQuantityOfSalesLinesAs(String name){
        return standardDeviationQuantityOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> standardDeviationQuantityOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationQuantityOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> squareRootOfPopulationStandardDeviationQuantityOfSalesLines(){
        addRelationScalarAggregate("stdDevPopQuantityOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationQuantityOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> squareRootOfPopulationStandardDeviationQuantityOfSalesLinesAs(String name){
        return squareRootOfPopulationStandardDeviationQuantityOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> squareRootOfPopulationStandardDeviationQuantityOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationQuantityOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> sampleVarianceQuantityOfSalesLines(){
        addRelationScalarAggregate("varSampQuantityOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceQuantityOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> sampleVarianceQuantityOfSalesLinesAs(String name){
        return sampleVarianceQuantityOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> sampleVarianceQuantityOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceQuantityOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> samplePopulationVarianceQuantityOfSalesLines(){
        addRelationScalarAggregate("varPopQuantityOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceQuantityOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> samplePopulationVarianceQuantityOfSalesLinesAs(String name){
        return samplePopulationVarianceQuantityOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> samplePopulationVarianceQuantityOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceQuantityOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> minUnitPriceMinorOfSalesLines(){
        addRelationScalarAggregate("minUnitPriceMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minUnitPriceMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> minUnitPriceMinorOfSalesLinesAs(String name){
        return minUnitPriceMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> minUnitPriceMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minUnitPriceMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> maxUnitPriceMinorOfSalesLines(){
        addRelationScalarAggregate("maxUnitPriceMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxUnitPriceMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> maxUnitPriceMinorOfSalesLinesAs(String name){
        return maxUnitPriceMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> maxUnitPriceMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxUnitPriceMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> sumUnitPriceMinorOfSalesLines(){
        addRelationScalarAggregate("sumUnitPriceMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumUnitPriceMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> sumUnitPriceMinorOfSalesLinesAs(String name){
        return sumUnitPriceMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> sumUnitPriceMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumUnitPriceMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> avgUnitPriceMinorOfSalesLines(){
        addRelationScalarAggregate("avgUnitPriceMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgUnitPriceMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> avgUnitPriceMinorOfSalesLinesAs(String name){
        return avgUnitPriceMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> avgUnitPriceMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgUnitPriceMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> standardDeviationUnitPriceMinorOfSalesLines(){
        addRelationScalarAggregate("stdDevUnitPriceMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationUnitPriceMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> standardDeviationUnitPriceMinorOfSalesLinesAs(String name){
        return standardDeviationUnitPriceMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> standardDeviationUnitPriceMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationUnitPriceMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> squareRootOfPopulationStandardDeviationUnitPriceMinorOfSalesLines(){
        addRelationScalarAggregate("stdDevPopUnitPriceMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationUnitPriceMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> squareRootOfPopulationStandardDeviationUnitPriceMinorOfSalesLinesAs(String name){
        return squareRootOfPopulationStandardDeviationUnitPriceMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> squareRootOfPopulationStandardDeviationUnitPriceMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationUnitPriceMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> sampleVarianceUnitPriceMinorOfSalesLines(){
        addRelationScalarAggregate("varSampUnitPriceMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceUnitPriceMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> sampleVarianceUnitPriceMinorOfSalesLinesAs(String name){
        return sampleVarianceUnitPriceMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> sampleVarianceUnitPriceMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceUnitPriceMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> samplePopulationVarianceUnitPriceMinorOfSalesLines(){
        addRelationScalarAggregate("varPopUnitPriceMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceUnitPriceMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> samplePopulationVarianceUnitPriceMinorOfSalesLinesAs(String name){
        return samplePopulationVarianceUnitPriceMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> samplePopulationVarianceUnitPriceMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceUnitPriceMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> minDiscountMinorOfSalesLines(){
        addRelationScalarAggregate("minDiscountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minDiscountMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> minDiscountMinorOfSalesLinesAs(String name){
        return minDiscountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> minDiscountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minDiscountMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> maxDiscountMinorOfSalesLines(){
        addRelationScalarAggregate("maxDiscountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxDiscountMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> maxDiscountMinorOfSalesLinesAs(String name){
        return maxDiscountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> maxDiscountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxDiscountMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> sumDiscountMinorOfSalesLines(){
        addRelationScalarAggregate("sumDiscountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumDiscountMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> sumDiscountMinorOfSalesLinesAs(String name){
        return sumDiscountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> sumDiscountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumDiscountMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> avgDiscountMinorOfSalesLines(){
        addRelationScalarAggregate("avgDiscountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgDiscountMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> avgDiscountMinorOfSalesLinesAs(String name){
        return avgDiscountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> avgDiscountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgDiscountMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> standardDeviationDiscountMinorOfSalesLines(){
        addRelationScalarAggregate("stdDevDiscountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationDiscountMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> standardDeviationDiscountMinorOfSalesLinesAs(String name){
        return standardDeviationDiscountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> standardDeviationDiscountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationDiscountMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> squareRootOfPopulationStandardDeviationDiscountMinorOfSalesLines(){
        addRelationScalarAggregate("stdDevPopDiscountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationDiscountMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> squareRootOfPopulationStandardDeviationDiscountMinorOfSalesLinesAs(String name){
        return squareRootOfPopulationStandardDeviationDiscountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> squareRootOfPopulationStandardDeviationDiscountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationDiscountMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> sampleVarianceDiscountMinorOfSalesLines(){
        addRelationScalarAggregate("varSampDiscountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceDiscountMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> sampleVarianceDiscountMinorOfSalesLinesAs(String name){
        return sampleVarianceDiscountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> sampleVarianceDiscountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceDiscountMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> samplePopulationVarianceDiscountMinorOfSalesLines(){
        addRelationScalarAggregate("varPopDiscountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceDiscountMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> samplePopulationVarianceDiscountMinorOfSalesLinesAs(String name){
        return samplePopulationVarianceDiscountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> samplePopulationVarianceDiscountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceDiscountMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> minLineAmountMinorOfSalesLines(){
        addRelationScalarAggregate("minLineAmountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minLineAmountMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> minLineAmountMinorOfSalesLinesAs(String name){
        return minLineAmountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> minLineAmountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minLineAmountMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> maxLineAmountMinorOfSalesLines(){
        addRelationScalarAggregate("maxLineAmountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxLineAmountMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> maxLineAmountMinorOfSalesLinesAs(String name){
        return maxLineAmountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> maxLineAmountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxLineAmountMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> sumLineAmountMinorOfSalesLines(){
        addRelationScalarAggregate("sumLineAmountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumLineAmountMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> sumLineAmountMinorOfSalesLinesAs(String name){
        return sumLineAmountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> sumLineAmountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumLineAmountMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> avgLineAmountMinorOfSalesLines(){
        addRelationScalarAggregate("avgLineAmountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgLineAmountMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> avgLineAmountMinorOfSalesLinesAs(String name){
        return avgLineAmountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> avgLineAmountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgLineAmountMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> standardDeviationLineAmountMinorOfSalesLines(){
        addRelationScalarAggregate("stdDevLineAmountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationLineAmountMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> standardDeviationLineAmountMinorOfSalesLinesAs(String name){
        return standardDeviationLineAmountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> standardDeviationLineAmountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationLineAmountMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> squareRootOfPopulationStandardDeviationLineAmountMinorOfSalesLines(){
        addRelationScalarAggregate("stdDevPopLineAmountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationLineAmountMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> squareRootOfPopulationStandardDeviationLineAmountMinorOfSalesLinesAs(String name){
        return squareRootOfPopulationStandardDeviationLineAmountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> squareRootOfPopulationStandardDeviationLineAmountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationLineAmountMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> sampleVarianceLineAmountMinorOfSalesLines(){
        addRelationScalarAggregate("varSampLineAmountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceLineAmountMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> sampleVarianceLineAmountMinorOfSalesLinesAs(String name){
        return sampleVarianceLineAmountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> sampleVarianceLineAmountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceLineAmountMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> samplePopulationVarianceLineAmountMinorOfSalesLines(){
        addRelationScalarAggregate("varPopLineAmountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceLineAmountMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> samplePopulationVarianceLineAmountMinorOfSalesLinesAs(String name){
        return samplePopulationVarianceLineAmountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> samplePopulationVarianceLineAmountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceLineAmountMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> minUnitCostMinorOfSalesLines(){
        addRelationScalarAggregate("minUnitCostMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minUnitCostMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> minUnitCostMinorOfSalesLinesAs(String name){
        return minUnitCostMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> minUnitCostMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minUnitCostMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> maxUnitCostMinorOfSalesLines(){
        addRelationScalarAggregate("maxUnitCostMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxUnitCostMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> maxUnitCostMinorOfSalesLinesAs(String name){
        return maxUnitCostMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> maxUnitCostMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxUnitCostMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> sumUnitCostMinorOfSalesLines(){
        addRelationScalarAggregate("sumUnitCostMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumUnitCostMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> sumUnitCostMinorOfSalesLinesAs(String name){
        return sumUnitCostMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> sumUnitCostMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumUnitCostMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> avgUnitCostMinorOfSalesLines(){
        addRelationScalarAggregate("avgUnitCostMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgUnitCostMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> avgUnitCostMinorOfSalesLinesAs(String name){
        return avgUnitCostMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> avgUnitCostMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgUnitCostMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> standardDeviationUnitCostMinorOfSalesLines(){
        addRelationScalarAggregate("stdDevUnitCostMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationUnitCostMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> standardDeviationUnitCostMinorOfSalesLinesAs(String name){
        return standardDeviationUnitCostMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> standardDeviationUnitCostMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationUnitCostMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> squareRootOfPopulationStandardDeviationUnitCostMinorOfSalesLines(){
        addRelationScalarAggregate("stdDevPopUnitCostMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationUnitCostMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> squareRootOfPopulationStandardDeviationUnitCostMinorOfSalesLinesAs(String name){
        return squareRootOfPopulationStandardDeviationUnitCostMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> squareRootOfPopulationStandardDeviationUnitCostMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationUnitCostMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> sampleVarianceUnitCostMinorOfSalesLines(){
        addRelationScalarAggregate("varSampUnitCostMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceUnitCostMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> sampleVarianceUnitCostMinorOfSalesLinesAs(String name){
        return sampleVarianceUnitCostMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> sampleVarianceUnitCostMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceUnitCostMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public SalesOrderRequest<T> samplePopulationVarianceUnitCostMinorOfSalesLines(){
        addRelationScalarAggregate("varPopUnitCostMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.SALES_ORDER_PROPERTY, SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceUnitCostMinorOfSalesLines", null, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public SalesOrderRequest<T> samplePopulationVarianceUnitCostMinorOfSalesLinesAs(String name){
        return samplePopulationVarianceUnitCostMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public SalesOrderRequest<T> samplePopulationVarianceUnitCostMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.SALES_ORDER_PROPERTY,
            SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceUnitCostMinorOfSalesLinesAs", name, SalesOrder.SALES_LINE_LIST_PROPERTY));
        return this;
    }

   public SalesOrderRequest<T> facetByRetailStoreAs(String facetName, RetailStoreRequest retailStore){
       return facetByRetailStoreAs(facetName, retailStore, true);
   }

   public SalesOrderRequest<T> facetByRetailStoreAs(String facetName, RetailStoreRequest retailStore, boolean includeAllFacets){
       addFacet(facetName, SalesOrder.RETAIL_STORE_PROPERTY, retailStore, includeAllFacets,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.FACET, "facetByRetailStoreAs", facetName, SalesOrder.RETAIL_STORE_PROPERTY));
       return this;
   }
   public SalesOrderRequest<T> facetByMemberAccountAs(String facetName, MemberAccountRequest memberAccount){
       return facetByMemberAccountAs(facetName, memberAccount, true);
   }

   public SalesOrderRequest<T> facetByMemberAccountAs(String facetName, MemberAccountRequest memberAccount, boolean includeAllFacets){
       addFacet(facetName, SalesOrder.MEMBER_ACCOUNT_PROPERTY, memberAccount, includeAllFacets,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.FACET, "facetByMemberAccountAs", facetName, SalesOrder.MEMBER_ACCOUNT_PROPERTY));
       return this;
   }
   public SalesOrderRequest<T> facetBySalesChannelAs(String facetName, SalesChannelRequest salesChannel){
       return facetBySalesChannelAs(facetName, salesChannel, true);
   }

   public SalesOrderRequest<T> facetBySalesChannelAs(String facetName, SalesChannelRequest salesChannel, boolean includeAllFacets){
       addFacet(facetName, SalesOrder.SALES_CHANNEL_PROPERTY, salesChannel, includeAllFacets,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.FACET, "facetBySalesChannelAs", facetName, SalesOrder.SALES_CHANNEL_PROPERTY));
       return this;
   }
   public SalesOrderRequest<T> facetByOrderStatusAs(String facetName, OrderStatusRequest orderStatus){
       return facetByOrderStatusAs(facetName, orderStatus, true);
   }

   public SalesOrderRequest<T> facetByOrderStatusAs(String facetName, OrderStatusRequest orderStatus, boolean includeAllFacets){
       addFacet(facetName, SalesOrder.ORDER_STATUS_PROPERTY, orderStatus, includeAllFacets,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.FACET, "facetByOrderStatusAs", facetName, SalesOrder.ORDER_STATUS_PROPERTY));
       return this;
   }


    /**
     * get topN records
     * @param topN  records number
     */
    public SalesOrderRequest<T> top(int topN) {
        super.top(topN);
        return this;
    }

    /** Cross-runtime bounded-query alias. */
    public SalesOrderRequest<T> limit(int limit) {
        return top(limit);
    }

    /**
     * get records from offset(inclusive) to offset+size(exclusive)
     * @param offset record offset
     * @param size records number
     */
    public SalesOrderRequest<T> offset(int offset, int size) {
        super.offset(offset, size);
        return this;
    }

    /**
     * retrieve all records
     */
    public SalesOrderRequest<T> unlimited() {
        super.unlimited();
        return this;
    }

    /**
     * get records of one page
     * @param pageNumber page number(1-based)
     * @param pageSize page size
     */
    public SalesOrderRequest<T> page(int pageNumber, int pageSize) {
        int offset = (pageNumber - 1) * pageSize;
        return offset(offset, pageSize);
   }

    /**
     * get records of one page, default page size is 10
     * @param pageNumber page number(1-based)
     */
    public SalesOrderRequest<T> page(int pageNumber) {
        return page(pageNumber, 10);
   }
}