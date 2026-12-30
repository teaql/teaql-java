
package com.example.retailinsightservice.orderstatus;

import com.example.retailinsightservice.Q;
import com.example.retailinsightservice.retailgroup.RetailGroup;
import com.example.retailinsightservice.retailgroup.RetailGroupRequest;
import com.example.retailinsightservice.salesorder.SalesOrder;
import com.example.retailinsightservice.salesorder.SalesOrderRequest;
import io.teaql.core.AggrFunction;
import io.teaql.core.BaseRequest;
import io.teaql.core.PropertyReference;
import io.teaql.core.SearchCriteria;
import io.teaql.core.SubQuerySearchCriteria;
import io.teaql.core.criteria.Operator;
import io.teaql.core.criteria.TwoOperatorCriteria;
import java.math.BigDecimal;
import java.util.Objects;

public class OrderStatusRequest<T extends OrderStatus> extends BaseRequest<T> {

    /**
     * @deprecated AI agents and business code must use the generated Q facade
     *             instead of constructing request builders directly.
     */
    @Deprecated
    @SuppressWarnings("unchecked")
    public OrderStatusRequest(Class<T> returnType){
        this(returnType, () -> (T) new OrderStatus());
    }

    protected OrderStatusRequest(Class<T> returnType, java.util.function.Supplier<? extends T> factory){
        super(returnType, factory);
        selectId();
        selectVersion();
    }

    public OrderStatusRequest<T> comment(String comment){
         super.internalComment(comment);
         return this;
    }

    /** Independent query graph; ordinary roll-up handles remain live. */
    @Override
    @SuppressWarnings("unchecked")
    public OrderStatusRequest<T> copy(){
        return (OrderStatusRequest<T>) super.copy();
    }

    @Override
    @SuppressWarnings("unchecked")
    protected io.teaql.core.BaseRequest<T> internalCopyTarget(){
        return new OrderStatusRequest<>((Class<T>) returnType(), this::internalNewEntity);
    }

    // purpose() 继承自 BaseRequest，返回 ExecutableRequest（终结方法）

    public OrderStatusRequest<T> returnType(Class<? extends T> returnType){
        super.setReturnType(returnType);
        return this;
    }

    public OrderStatusRequest<T> enableAggregationCache(long cacheExpiredMillis){
        super.enableAggregationCache();
        super.aggregateCacheTime(cacheExpiredMillis);
        return this;
    }

    public OrderStatusRequest<T> enableAggregationCache(){
        return enableAggregationCache(0l);
    }


    public OrderStatusRequest<T> propagateAggregationCache(long cacheExpiredMillis){
        super.propagateAggregationCache(cacheExpiredMillis);
        return this;
    }

    /**
     * Accept best-effort stateful seek optimization for browsing consecutive pages.
     * Do not use this for business processing that must visit every row exactly once.
     */
    public OrderStatusRequest<T> optimizeForContinuousPageFetch(){
        super.optimizeForContinuousPageFetch();
        return this;
    }

    public OrderStatusRequest<T> optimizeForContinuousPageFetch(String namespace, int ttlSeconds){
        super.optimizeForContinuousPageFetch(namespace, ttlSeconds);
        return this;
    }

    public OrderStatusRequest<T> optimizePaginationWithIdSet(){
        super.optimizePaginationWithIdSet();
        return this;
    }

    public OrderStatusRequest<T> optimizePaginationWithIdSet(
            String namespace, int ttlSeconds, int maxIds){
        super.optimizePaginationWithIdSet(namespace, ttlSeconds, maxIds);
        return this;
    }

    public OrderStatusRequest<T> topNProbeParentThreshold(int threshold){
        super.topNProbeParentThreshold(threshold);
        return this;
    }

    public OrderStatusRequest<T> appendSearchCriteria(SearchCriteria searchCriteria){
        return (OrderStatusRequest<T>)super.appendSearchCriteria(searchCriteria);
    }

    public OrderStatusRequest<T> filter(String property1, Operator operator, String property2){
        return appendSearchCriteria(new TwoOperatorCriteria(operator, new PropertyReference(property1), new PropertyReference(property2)));
    }


    public OrderStatusRequest<T> matchingAnyOf(OrderStatusRequest orderStatus){
        super.internalMatchAny(orderStatus);
        return this;
    }

    public OrderStatusRequest<T> matchingIdsOf(OrderStatusRequest<?> request){
        Objects.requireNonNull(request, "matching request");
        return appendSearchCriteria(new SubQuerySearchCriteria(
                OrderStatus.ID_PROPERTY, request, OrderStatus.ID_PROPERTY));
    }

    public OrderStatusRequest<T> enhanceChildrenIfNeeded(){
        return this;
    }

    public OrderStatusRequest<T> withDeletedRows(){
        super.withDeletedRows();
        return this;
    }

    public OrderStatusRequest<T> deletedRowsOnly(){
        super.deletedRowsOnly();
        return this;
    }

    public OrderStatusRequest<T> selectSelf(){
        super.selectSelf();
        return selectRetailGroupIdOnly().selectId().selectName().selectCode().selectColor().selectDisplayOrder().selectProgress().selectVersion();
    }

    public OrderStatusRequest<T> selectSelfFields(){
        return selectSelf();
    }

    public OrderStatusRequest<T> selectSelfWithoutParent(){
        selectId();
        selectVersion();
        selectProperty(OrderStatus.RETAIL_GROUP_PROPERTY);
        selectProperty(OrderStatus.ID_PROPERTY);
        selectProperty(OrderStatus.NAME_PROPERTY);
        selectProperty(OrderStatus.CODE_PROPERTY);
        selectProperty(OrderStatus.COLOR_PROPERTY);
        selectProperty(OrderStatus.DISPLAY_ORDER_PROPERTY);
        selectProperty(OrderStatus.PROGRESS_PROPERTY);
        selectProperty(OrderStatus.VERSION_PROPERTY);
        return this;
    }

    public OrderStatusRequest<T> selectAll(){
        super.selectAll();
        return selectRetailGroup().selectId().selectName().selectCode().selectColor().selectDisplayOrder().selectProgress().selectVersion();
    }

    public OrderStatusRequest<T> selectChildren(){
        super.selectAny();
        selectSalesOrderList();
        return selectRetailGroup().selectId().selectName().selectCode().selectColor().selectDisplayOrder().selectProgress().selectVersion();
    }


    public OrderStatusRequest<T> selectRetailGroupIdOnly(){
       selectProperty(OrderStatus.RETAIL_GROUP_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> selectRetailGroup(){
        return selectRetailGroupWith(Q.retailGroups().unlimited().selectSelf());
    }

    public OrderStatusRequest<T> selectRetailGroupWith(RetailGroupRequest retailGroup){
       selectProperty(OrderStatus.RETAIL_GROUP_PROPERTY);
       enhanceRelation(OrderStatus.RETAIL_GROUP_PROPERTY, retailGroup,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectRetailGroupWith", null, OrderStatus.RETAIL_GROUP_PROPERTY));
       return this;
    }

    public OrderStatusRequest<T> unselectRetailGroup(){
       unselectProperty(OrderStatus.RETAIL_GROUP_PROPERTY);
       return this;
    }
    public OrderStatusRequest<T> selectId(){
       selectProperty(OrderStatus.ID_PROPERTY);
       return this;
    }

    /**
     * fill the id with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  id) to fetch id property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public OrderStatusRequest<T> unselectId(){
       unselectProperty(OrderStatus.ID_PROPERTY);
       return this;
    }
    public OrderStatusRequest<T> selectName(){
       selectProperty(OrderStatus.NAME_PROPERTY);
       return this;
    }

    /**
     * fill the name with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  name) to fetch name property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public OrderStatusRequest<T> unselectName(){
       unselectProperty(OrderStatus.NAME_PROPERTY);
       return this;
    }
    public OrderStatusRequest<T> selectCode(){
       selectProperty(OrderStatus.CODE_PROPERTY);
       return this;
    }

    /**
     * fill the code with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  code) to fetch code property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public OrderStatusRequest<T> unselectCode(){
       unselectProperty(OrderStatus.CODE_PROPERTY);
       return this;
    }
    public OrderStatusRequest<T> selectColor(){
       selectProperty(OrderStatus.COLOR_PROPERTY);
       return this;
    }

    /**
     * fill the color with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  color) to fetch color property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public OrderStatusRequest<T> unselectColor(){
       unselectProperty(OrderStatus.COLOR_PROPERTY);
       return this;
    }
    public OrderStatusRequest<T> selectDisplayOrder(){
       selectProperty(OrderStatus.DISPLAY_ORDER_PROPERTY);
       return this;
    }

    /**
     * fill the displayOrder with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  displayOrder) to fetch displayOrder property.
     * @param rawSqlSegment  customized rawSqlSegment
     */


    /**
     * fill the displayOrder with customized aggrFunction, TEAQL uses ({aggrFunction}(displayOrder) AS displayOrder to fetch displayOrder property.
     * @param aggrFunction  aggrFunction
     */
    public OrderStatusRequest<T> selectDisplayOrder(AggrFunction aggrFunction){
       selectProperty(OrderStatus.DISPLAY_ORDER_PROPERTY, aggrFunction);
       return this;
    }


    public OrderStatusRequest<T> unselectDisplayOrder(){
       unselectProperty(OrderStatus.DISPLAY_ORDER_PROPERTY);
       return this;
    }
    public OrderStatusRequest<T> selectProgress(){
       selectProperty(OrderStatus.PROGRESS_PROPERTY);
       return this;
    }

    /**
     * fill the progress with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  progress) to fetch progress property.
     * @param rawSqlSegment  customized rawSqlSegment
     */


    /**
     * fill the progress with customized aggrFunction, TEAQL uses ({aggrFunction}(progress) AS progress to fetch progress property.
     * @param aggrFunction  aggrFunction
     */
    public OrderStatusRequest<T> selectProgress(AggrFunction aggrFunction){
       selectProperty(OrderStatus.PROGRESS_PROPERTY, aggrFunction);
       return this;
    }


    public OrderStatusRequest<T> unselectProgress(){
       unselectProperty(OrderStatus.PROGRESS_PROPERTY);
       return this;
    }
    public OrderStatusRequest<T> selectVersion(){
       selectProperty(OrderStatus.VERSION_PROPERTY);
       return this;
    }

    /**
     * fill the version with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  version) to fetch version property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public OrderStatusRequest<T> unselectVersion(){
       unselectProperty(OrderStatus.VERSION_PROPERTY);
       return this;
    }
    public OrderStatusRequest<T> selectSalesOrderList(){
       return selectSalesOrderListWith(Q.salesOrders().selectSelf());
    }

    public OrderStatusRequest<T> selectSalesOrderListWith(SalesOrderRequest salesOrderList){
       enhanceRelation(OrderStatus.SALES_ORDER_LIST_PROPERTY, salesOrderList,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectSalesOrderListWith", null, OrderStatus.SALES_ORDER_LIST_PROPERTY));
       return this;
    }

    public OrderStatusRequest<T> filterByRetailGroup(RetailGroup... retailGroup){
      if (retailGroup == null || retailGroup.length == 0) {
        throw new IllegalArgumentException("filterByRetailGroup parameter retailGroup cannot be empty");
      }
      return appendSearchCriteria(createRetailGroupCriteria(Operator.EQUAL, (Object[])retailGroup));
    }

    public OrderStatusRequest<T> withRetailGroup(Operator operator, Object... values){
       return appendSearchCriteria(createRetailGroupCriteria(operator, values));
    }

    public OrderStatusRequest<T> withRetailGroupIsUnknown(){
       return withRetailGroup(Operator.IS_NULL);
    }

    public OrderStatusRequest<T> withRetailGroupIsKnown(){
       return withRetailGroup(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createRetailGroupCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(OrderStatus.RETAIL_GROUP_PROPERTY, operator, values);
    }

    public OrderStatusRequest<T> filterByRetailGroup(Long retailGroup){
      if(retailGroup == null){
         return this;
      }
      return withRetailGroup(Operator.EQUAL, retailGroup);
    }
    public OrderStatusRequest<T> withRetailGroupMatching(RetailGroupRequest retailGroup){
       return appendSearchCriteria(new SubQuerySearchCriteria(OrderStatus.RETAIL_GROUP_PROPERTY, retailGroup, RetailGroup.ID_PROPERTY));
    }

    public OrderStatusRequest<T> withoutRetailGroupMatching(RetailGroupRequest retailGroup){
       return appendSearchCriteria(SearchCriteria.not(
           new SubQuerySearchCriteria(OrderStatus.RETAIL_GROUP_PROPERTY, retailGroup, RetailGroup.ID_PROPERTY)));
    }

    public OrderStatusRequest<T> withId(Operator operator, Object... values){
       return appendSearchCriteria(createIdCriteria(operator, values));
    }

    public SearchCriteria createIdCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(OrderStatus.ID_PROPERTY, operator, values);
    }

    public OrderStatusRequest<T> withIdIsNot(Long id){
       return withId(Operator.NOT_EQUAL, id);
    }

    public OrderStatusRequest<T> withIdIn(Long... id){
       return withId(Operator.IN, (Object[])id);
    }

    public OrderStatusRequest<T> withIdNotIn(Long... id){
       return withId(Operator.NOT_IN, (Object[])id);
    }
    public OrderStatusRequest<T> withIdIs(Long id){
       return withId(Operator.EQUAL, id);
    }



    public OrderStatusRequest<T> filterByName(String... name){
      if (name == null || name.length == 0) {
        throw new IllegalArgumentException("filterByName parameter name cannot be empty");
      }
      return appendSearchCriteria(createNameCriteria(Operator.EQUAL, (Object[])name));
    }

    public OrderStatusRequest<T> withName(Operator operator, Object... values){
       return appendSearchCriteria(createNameCriteria(operator, values));
    }

    public OrderStatusRequest<T> withNameIsUnknown(){
       return withName(Operator.IS_NULL);
    }

    public OrderStatusRequest<T> withNameIsKnown(){
       return withName(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createNameCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(OrderStatus.NAME_PROPERTY, operator, values);
    }

    public OrderStatusRequest<T> withNameIsNot(String name){
       return withName(Operator.NOT_EQUAL, name);
    }

    public OrderStatusRequest<T> withNameIn(String... name){
       return withName(Operator.IN, (Object[])name);
    }

    public OrderStatusRequest<T> withNameNotIn(String... name){
       return withName(Operator.NOT_IN, (Object[])name);
    }
    public OrderStatusRequest<T> withNameGreaterThan(String name){
       return withName(Operator.GREATER_THAN, name);
    }

    public OrderStatusRequest<T> withNameGreaterThanOrEqualTo(String name){
       return withName(Operator.GREATER_THAN_OR_EQUAL, name);
    }

    public OrderStatusRequest<T> withNameLessThan(String name){
       return withName(Operator.LESS_THAN, name);
    }

    public OrderStatusRequest<T> withNameLessThanOrEqualTo(String name){
       return withName(Operator.LESS_THAN_OR_EQUAL, name);
    }

    public OrderStatusRequest<T> withNameBetween(String startOfName, String endOfName){
       return withName(Operator.BETWEEN, startOfName, endOfName);
    }
    public OrderStatusRequest<T> withNameStartingWith(String name){
       return withName(Operator.BEGIN_WITH, name);
    }
    public OrderStatusRequest<T> withNameContaining(String name){
       return withName(Operator.CONTAIN, name);
    }

    public OrderStatusRequest<T> withNameNotContaining(String name){
       return withName(Operator.NOT_CONTAIN, name);
    }

    public OrderStatusRequest<T> withNameNotStartingWith(String name){
       return withName(Operator.NOT_BEGIN_WITH, name);
    }

    public OrderStatusRequest<T> withNameEndingWith(String name){
       return withName(Operator.END_WITH, name);
    }

    public OrderStatusRequest<T> withNameNotEndingWith(String name){
       return withName(Operator.NOT_END_WITH, name);
    }

    public OrderStatusRequest<T> withNameIs(String name){
       return withName(Operator.EQUAL, name);
    }

    public OrderStatusRequest<T> withNameSoundingLike(String name){
       return withName(Operator.SOUNDS_LIKE, name);
    }



    public OrderStatusRequest<T> filterByCode(String... code){
      if (code == null || code.length == 0) {
        throw new IllegalArgumentException("filterByCode parameter code cannot be empty");
      }
      return appendSearchCriteria(createCodeCriteria(Operator.EQUAL, (Object[])code));
    }

    public OrderStatusRequest<T> withCode(Operator operator, Object... values){
       return appendSearchCriteria(createCodeCriteria(operator, values));
    }

    public OrderStatusRequest<T> withCodeIsUnknown(){
       return withCode(Operator.IS_NULL);
    }

    public OrderStatusRequest<T> withCodeIsKnown(){
       return withCode(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createCodeCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(OrderStatus.CODE_PROPERTY, operator, values);
    }

    public OrderStatusRequest<T> withCodeIsNot(String code){
       return withCode(Operator.NOT_EQUAL, code);
    }

    public OrderStatusRequest<T> withCodeIn(String... code){
       return withCode(Operator.IN, (Object[])code);
    }

    public OrderStatusRequest<T> withCodeNotIn(String... code){
       return withCode(Operator.NOT_IN, (Object[])code);
    }
    public OrderStatusRequest<T> withCodeGreaterThan(String code){
       return withCode(Operator.GREATER_THAN, code);
    }

    public OrderStatusRequest<T> withCodeGreaterThanOrEqualTo(String code){
       return withCode(Operator.GREATER_THAN_OR_EQUAL, code);
    }

    public OrderStatusRequest<T> withCodeLessThan(String code){
       return withCode(Operator.LESS_THAN, code);
    }

    public OrderStatusRequest<T> withCodeLessThanOrEqualTo(String code){
       return withCode(Operator.LESS_THAN_OR_EQUAL, code);
    }

    public OrderStatusRequest<T> withCodeBetween(String startOfCode, String endOfCode){
       return withCode(Operator.BETWEEN, startOfCode, endOfCode);
    }
    public OrderStatusRequest<T> withCodeStartingWith(String code){
       return withCode(Operator.BEGIN_WITH, code);
    }
    public OrderStatusRequest<T> withCodeContaining(String code){
       return withCode(Operator.CONTAIN, code);
    }

    public OrderStatusRequest<T> withCodeNotContaining(String code){
       return withCode(Operator.NOT_CONTAIN, code);
    }

    public OrderStatusRequest<T> withCodeNotStartingWith(String code){
       return withCode(Operator.NOT_BEGIN_WITH, code);
    }

    public OrderStatusRequest<T> withCodeEndingWith(String code){
       return withCode(Operator.END_WITH, code);
    }

    public OrderStatusRequest<T> withCodeNotEndingWith(String code){
       return withCode(Operator.NOT_END_WITH, code);
    }

    public OrderStatusRequest<T> withCodeIs(String code){
       return withCode(Operator.EQUAL, code);
    }

    public OrderStatusRequest<T> withCodeSoundingLike(String code){
       return withCode(Operator.SOUNDS_LIKE, code);
    }



    public OrderStatusRequest<T> filterByColor(String... color){
      if (color == null || color.length == 0) {
        throw new IllegalArgumentException("filterByColor parameter color cannot be empty");
      }
      return appendSearchCriteria(createColorCriteria(Operator.EQUAL, (Object[])color));
    }

    public OrderStatusRequest<T> withColor(Operator operator, Object... values){
       return appendSearchCriteria(createColorCriteria(operator, values));
    }

    public OrderStatusRequest<T> withColorIsUnknown(){
       return withColor(Operator.IS_NULL);
    }

    public OrderStatusRequest<T> withColorIsKnown(){
       return withColor(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createColorCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(OrderStatus.COLOR_PROPERTY, operator, values);
    }

    public OrderStatusRequest<T> withColorIsNot(String color){
       return withColor(Operator.NOT_EQUAL, color);
    }

    public OrderStatusRequest<T> withColorIn(String... color){
       return withColor(Operator.IN, (Object[])color);
    }

    public OrderStatusRequest<T> withColorNotIn(String... color){
       return withColor(Operator.NOT_IN, (Object[])color);
    }
    public OrderStatusRequest<T> withColorGreaterThan(String color){
       return withColor(Operator.GREATER_THAN, color);
    }

    public OrderStatusRequest<T> withColorGreaterThanOrEqualTo(String color){
       return withColor(Operator.GREATER_THAN_OR_EQUAL, color);
    }

    public OrderStatusRequest<T> withColorLessThan(String color){
       return withColor(Operator.LESS_THAN, color);
    }

    public OrderStatusRequest<T> withColorLessThanOrEqualTo(String color){
       return withColor(Operator.LESS_THAN_OR_EQUAL, color);
    }

    public OrderStatusRequest<T> withColorBetween(String startOfColor, String endOfColor){
       return withColor(Operator.BETWEEN, startOfColor, endOfColor);
    }
    public OrderStatusRequest<T> withColorStartingWith(String color){
       return withColor(Operator.BEGIN_WITH, color);
    }
    public OrderStatusRequest<T> withColorContaining(String color){
       return withColor(Operator.CONTAIN, color);
    }

    public OrderStatusRequest<T> withColorNotContaining(String color){
       return withColor(Operator.NOT_CONTAIN, color);
    }

    public OrderStatusRequest<T> withColorNotStartingWith(String color){
       return withColor(Operator.NOT_BEGIN_WITH, color);
    }

    public OrderStatusRequest<T> withColorEndingWith(String color){
       return withColor(Operator.END_WITH, color);
    }

    public OrderStatusRequest<T> withColorNotEndingWith(String color){
       return withColor(Operator.NOT_END_WITH, color);
    }

    public OrderStatusRequest<T> withColorIs(String color){
       return withColor(Operator.EQUAL, color);
    }

    public OrderStatusRequest<T> withColorSoundingLike(String color){
       return withColor(Operator.SOUNDS_LIKE, color);
    }



    public OrderStatusRequest<T> filterByDisplayOrder(BigDecimal... displayOrder){
      if (displayOrder == null || displayOrder.length == 0) {
        throw new IllegalArgumentException("filterByDisplayOrder parameter displayOrder cannot be empty");
      }
      return appendSearchCriteria(createDisplayOrderCriteria(Operator.EQUAL, (Object[])displayOrder));
    }

    public OrderStatusRequest<T> withDisplayOrder(Operator operator, Object... values){
       return appendSearchCriteria(createDisplayOrderCriteria(operator, values));
    }

    public OrderStatusRequest<T> withDisplayOrderIsUnknown(){
       return withDisplayOrder(Operator.IS_NULL);
    }

    public OrderStatusRequest<T> withDisplayOrderIsKnown(){
       return withDisplayOrder(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createDisplayOrderCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(OrderStatus.DISPLAY_ORDER_PROPERTY, operator, values);
    }

    public OrderStatusRequest<T> withDisplayOrderIs(BigDecimal displayOrder){
       return withDisplayOrder(Operator.EQUAL, displayOrder);
    }

    public OrderStatusRequest<T> withDisplayOrderIsNot(BigDecimal displayOrder){
       return withDisplayOrder(Operator.NOT_EQUAL, displayOrder);
    }

    public OrderStatusRequest<T> withDisplayOrderIn(BigDecimal... displayOrder){
       return withDisplayOrder(Operator.IN, (Object[])displayOrder);
    }

    public OrderStatusRequest<T> withDisplayOrderNotIn(BigDecimal... displayOrder){
       return withDisplayOrder(Operator.NOT_IN, (Object[])displayOrder);
    }
    public OrderStatusRequest<T> withDisplayOrderGreaterThan(BigDecimal displayOrder){
       return withDisplayOrder(Operator.GREATER_THAN, displayOrder);
    }

    public OrderStatusRequest<T> withDisplayOrderGreaterThanOrEqualTo(BigDecimal displayOrder){
       return withDisplayOrder(Operator.GREATER_THAN_OR_EQUAL, displayOrder);
    }

    public OrderStatusRequest<T> withDisplayOrderLessThan(BigDecimal displayOrder){
       return withDisplayOrder(Operator.LESS_THAN, displayOrder);
    }

    public OrderStatusRequest<T> withDisplayOrderLessThanOrEqualTo(BigDecimal displayOrder){
       return withDisplayOrder(Operator.LESS_THAN_OR_EQUAL, displayOrder);
    }

    public OrderStatusRequest<T> withDisplayOrderBetween(BigDecimal startOfDisplayOrder, BigDecimal endOfDisplayOrder){
       return withDisplayOrder(Operator.BETWEEN, startOfDisplayOrder, endOfDisplayOrder);
    }



    public OrderStatusRequest<T> filterByProgress(BigDecimal... progress){
      if (progress == null || progress.length == 0) {
        throw new IllegalArgumentException("filterByProgress parameter progress cannot be empty");
      }
      return appendSearchCriteria(createProgressCriteria(Operator.EQUAL, (Object[])progress));
    }

    public OrderStatusRequest<T> withProgress(Operator operator, Object... values){
       return appendSearchCriteria(createProgressCriteria(operator, values));
    }

    public OrderStatusRequest<T> withProgressIsUnknown(){
       return withProgress(Operator.IS_NULL);
    }

    public OrderStatusRequest<T> withProgressIsKnown(){
       return withProgress(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createProgressCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(OrderStatus.PROGRESS_PROPERTY, operator, values);
    }

    public OrderStatusRequest<T> withProgressIs(BigDecimal progress){
       return withProgress(Operator.EQUAL, progress);
    }

    public OrderStatusRequest<T> withProgressIsNot(BigDecimal progress){
       return withProgress(Operator.NOT_EQUAL, progress);
    }

    public OrderStatusRequest<T> withProgressIn(BigDecimal... progress){
       return withProgress(Operator.IN, (Object[])progress);
    }

    public OrderStatusRequest<T> withProgressNotIn(BigDecimal... progress){
       return withProgress(Operator.NOT_IN, (Object[])progress);
    }
    public OrderStatusRequest<T> withProgressGreaterThan(BigDecimal progress){
       return withProgress(Operator.GREATER_THAN, progress);
    }

    public OrderStatusRequest<T> withProgressGreaterThanOrEqualTo(BigDecimal progress){
       return withProgress(Operator.GREATER_THAN_OR_EQUAL, progress);
    }

    public OrderStatusRequest<T> withProgressLessThan(BigDecimal progress){
       return withProgress(Operator.LESS_THAN, progress);
    }

    public OrderStatusRequest<T> withProgressLessThanOrEqualTo(BigDecimal progress){
       return withProgress(Operator.LESS_THAN_OR_EQUAL, progress);
    }

    public OrderStatusRequest<T> withProgressBetween(BigDecimal startOfProgress, BigDecimal endOfProgress){
       return withProgress(Operator.BETWEEN, startOfProgress, endOfProgress);
    }



    public OrderStatusRequest<T> filterByVersion(Long... version){
      if (version == null || version.length == 0) {
        throw new IllegalArgumentException("filterByVersion parameter version cannot be empty");
      }
      return appendSearchCriteria(createVersionCriteria(Operator.EQUAL, (Object[])version));
    }

    public OrderStatusRequest<T> withVersion(Operator operator, Object... values){
       return appendSearchCriteria(createVersionCriteria(operator, values));
    }

    public OrderStatusRequest<T> withVersionIsUnknown(){
       return withVersion(Operator.IS_NULL);
    }

    public OrderStatusRequest<T> withVersionIsKnown(){
       return withVersion(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createVersionCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(OrderStatus.VERSION_PROPERTY, operator, values);
    }

    public OrderStatusRequest<T> withVersionIs(Long version){
       return withVersion(Operator.EQUAL, version);
    }

    public OrderStatusRequest<T> withVersionIsNot(Long version){
       return withVersion(Operator.NOT_EQUAL, version);
    }

    public OrderStatusRequest<T> withVersionIn(Long... version){
       return withVersion(Operator.IN, (Object[])version);
    }

    public OrderStatusRequest<T> withVersionNotIn(Long... version){
       return withVersion(Operator.NOT_IN, (Object[])version);
    }
    public OrderStatusRequest<T> withVersionGreaterThan(Long version){
       return withVersion(Operator.GREATER_THAN, version);
    }

    public OrderStatusRequest<T> withVersionGreaterThanOrEqualTo(Long version){
       return withVersion(Operator.GREATER_THAN_OR_EQUAL, version);
    }

    public OrderStatusRequest<T> withVersionLessThan(Long version){
       return withVersion(Operator.LESS_THAN, version);
    }

    public OrderStatusRequest<T> withVersionLessThanOrEqualTo(Long version){
       return withVersion(Operator.LESS_THAN_OR_EQUAL, version);
    }

    public OrderStatusRequest<T> withVersionBetween(Long startOfVersion, Long endOfVersion){
       return withVersion(Operator.BETWEEN, startOfVersion, endOfVersion);
    }


    public OrderStatusRequest<T> withSalesOrderListMatching(SalesOrderRequest salesOrderRequest){
        return appendSearchCriteria(new SubQuerySearchCriteria(OrderStatus.ID_PROPERTY, salesOrderRequest, SalesOrder.ORDER_STATUS_PROPERTY));
    }

    public OrderStatusRequest<T> withoutSalesOrderListMatching(SalesOrderRequest salesOrderRequest){
        return appendSearchCriteria(SearchCriteria.not(new SubQuerySearchCriteria(OrderStatus.ID_PROPERTY, salesOrderRequest, SalesOrder.ORDER_STATUS_PROPERTY)));
    }

    public OrderStatusRequest<T> haveSalesOrders(){
        return withSalesOrderListMatching(Q.salesOrders().unlimited());
    }

    public OrderStatusRequest<T> haveNoSalesOrders(){
        return withoutSalesOrderListMatching(Q.salesOrders().unlimited());
    }

    public OrderStatusRequest<T> count(){
        super.count();
        setPageCountOperation(io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.NAMED_COUNT, "count", null, null));
        return this;
    }
    public OrderStatusRequest<T> countAs(String retName){
        super.count(retName);
        setPageCountOperation(io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.NAMED_COUNT, "countAs", retName, null));
        return this;
    }
    public OrderStatusRequest minDisplayOrder(){
        return minDisplayOrderAs(prefix("minOf",OrderStatus.DISPLAY_ORDER_PROPERTY));
    }

    public OrderStatusRequest minDisplayOrderAs(String retName){
        super.min(retName, OrderStatus.DISPLAY_ORDER_PROPERTY);
        return this;
    }
    public OrderStatusRequest maxDisplayOrder(){
        return maxDisplayOrderAs(prefix("maxOf",OrderStatus.DISPLAY_ORDER_PROPERTY));
    }

    public OrderStatusRequest maxDisplayOrderAs(String retName){
        super.max(retName, OrderStatus.DISPLAY_ORDER_PROPERTY);
        return this;
    }
    public OrderStatusRequest sumDisplayOrder(){
        return sumDisplayOrderAs(prefix("sumOf",OrderStatus.DISPLAY_ORDER_PROPERTY));
    }

    public OrderStatusRequest sumDisplayOrderAs(String retName){
        super.sum(retName, OrderStatus.DISPLAY_ORDER_PROPERTY);
        return this;
    }
    public OrderStatusRequest avgDisplayOrder(){
        return avgDisplayOrderAs(prefix("avgOf",OrderStatus.DISPLAY_ORDER_PROPERTY));
    }

    public OrderStatusRequest avgDisplayOrderAs(String retName){
        super.avg(retName, OrderStatus.DISPLAY_ORDER_PROPERTY);
        return this;
    }
    public OrderStatusRequest standardDeviationDisplayOrder(){
        return standardDeviationDisplayOrderAs(prefix("standardDeviationOf",OrderStatus.DISPLAY_ORDER_PROPERTY));
    }

    public OrderStatusRequest standardDeviationDisplayOrderAs(String retName){
        super.standardDeviation(retName, OrderStatus.DISPLAY_ORDER_PROPERTY);
        return this;
    }
    public OrderStatusRequest squareRootOfPopulationStandardDeviationDisplayOrder(){
        return squareRootOfPopulationStandardDeviationDisplayOrderAs(prefix("squareRootOfPopulationStandardDeviationOf",OrderStatus.DISPLAY_ORDER_PROPERTY));
    }

    public OrderStatusRequest squareRootOfPopulationStandardDeviationDisplayOrderAs(String retName){
        super.squareRootOfPopulationStandardDeviation(retName, OrderStatus.DISPLAY_ORDER_PROPERTY);
        return this;
    }
    public OrderStatusRequest sampleVarianceDisplayOrder(){
        return sampleVarianceDisplayOrderAs(prefix("sampleVarianceOf",OrderStatus.DISPLAY_ORDER_PROPERTY));
    }

    public OrderStatusRequest sampleVarianceDisplayOrderAs(String retName){
        super.sampleVariance(retName, OrderStatus.DISPLAY_ORDER_PROPERTY);
        return this;
    }
    public OrderStatusRequest samplePopulationVarianceDisplayOrder(){
        return samplePopulationVarianceDisplayOrderAs(prefix("samplePopulationVarianceOf",OrderStatus.DISPLAY_ORDER_PROPERTY));
    }

    public OrderStatusRequest samplePopulationVarianceDisplayOrderAs(String retName){
        super.samplePopulationVariance(retName, OrderStatus.DISPLAY_ORDER_PROPERTY);
        return this;
    }
    public OrderStatusRequest minProgress(){
        return minProgressAs(prefix("minOf",OrderStatus.PROGRESS_PROPERTY));
    }

    public OrderStatusRequest minProgressAs(String retName){
        super.min(retName, OrderStatus.PROGRESS_PROPERTY);
        return this;
    }
    public OrderStatusRequest maxProgress(){
        return maxProgressAs(prefix("maxOf",OrderStatus.PROGRESS_PROPERTY));
    }

    public OrderStatusRequest maxProgressAs(String retName){
        super.max(retName, OrderStatus.PROGRESS_PROPERTY);
        return this;
    }
    public OrderStatusRequest sumProgress(){
        return sumProgressAs(prefix("sumOf",OrderStatus.PROGRESS_PROPERTY));
    }

    public OrderStatusRequest sumProgressAs(String retName){
        super.sum(retName, OrderStatus.PROGRESS_PROPERTY);
        return this;
    }
    public OrderStatusRequest avgProgress(){
        return avgProgressAs(prefix("avgOf",OrderStatus.PROGRESS_PROPERTY));
    }

    public OrderStatusRequest avgProgressAs(String retName){
        super.avg(retName, OrderStatus.PROGRESS_PROPERTY);
        return this;
    }
    public OrderStatusRequest standardDeviationProgress(){
        return standardDeviationProgressAs(prefix("standardDeviationOf",OrderStatus.PROGRESS_PROPERTY));
    }

    public OrderStatusRequest standardDeviationProgressAs(String retName){
        super.standardDeviation(retName, OrderStatus.PROGRESS_PROPERTY);
        return this;
    }
    public OrderStatusRequest squareRootOfPopulationStandardDeviationProgress(){
        return squareRootOfPopulationStandardDeviationProgressAs(prefix("squareRootOfPopulationStandardDeviationOf",OrderStatus.PROGRESS_PROPERTY));
    }

    public OrderStatusRequest squareRootOfPopulationStandardDeviationProgressAs(String retName){
        super.squareRootOfPopulationStandardDeviation(retName, OrderStatus.PROGRESS_PROPERTY);
        return this;
    }
    public OrderStatusRequest sampleVarianceProgress(){
        return sampleVarianceProgressAs(prefix("sampleVarianceOf",OrderStatus.PROGRESS_PROPERTY));
    }

    public OrderStatusRequest sampleVarianceProgressAs(String retName){
        super.sampleVariance(retName, OrderStatus.PROGRESS_PROPERTY);
        return this;
    }
    public OrderStatusRequest samplePopulationVarianceProgress(){
        return samplePopulationVarianceProgressAs(prefix("samplePopulationVarianceOf",OrderStatus.PROGRESS_PROPERTY));
    }

    public OrderStatusRequest samplePopulationVarianceProgressAs(String retName){
        super.samplePopulationVariance(retName, OrderStatus.PROGRESS_PROPERTY);
        return this;
    }
    public OrderStatusRequest<T> groupByRetailGroupWithDetails(){
       return groupByRetailGroupWithDetails(Q.retailGroups().unlimited());
    }

    public OrderStatusRequest<T> groupByRetailGroupWithDetails(RetailGroupRequest subRequest){
       aggregate(OrderStatus.RETAIL_GROUP_PROPERTY, subRequest);
       return this;
    }








    public OrderStatusRequest<T> countDistinctRetailGroup(){
        return countDistinctRetailGroupAs("retail_group_distinct_count");
    }

    public OrderStatusRequest<T> countDistinctRetailGroupAs(String alias){
        super.countDistinctProperty(alias, OrderStatus.RETAIL_GROUP_PROPERTY);
        return this;
    }
    public OrderStatusRequest<T> countDistinctId(){
        return countDistinctIdAs("id_distinct_count");
    }

    public OrderStatusRequest<T> countDistinctIdAs(String alias){
        super.countDistinctProperty(alias, OrderStatus.ID_PROPERTY);
        return this;
    }
    public OrderStatusRequest<T> countDistinctName(){
        return countDistinctNameAs("name_distinct_count");
    }

    public OrderStatusRequest<T> countDistinctNameAs(String alias){
        super.countDistinctProperty(alias, OrderStatus.NAME_PROPERTY);
        return this;
    }
    public OrderStatusRequest<T> countDistinctCode(){
        return countDistinctCodeAs("code_distinct_count");
    }

    public OrderStatusRequest<T> countDistinctCodeAs(String alias){
        super.countDistinctProperty(alias, OrderStatus.CODE_PROPERTY);
        return this;
    }
    public OrderStatusRequest<T> countDistinctColor(){
        return countDistinctColorAs("color_distinct_count");
    }

    public OrderStatusRequest<T> countDistinctColorAs(String alias){
        super.countDistinctProperty(alias, OrderStatus.COLOR_PROPERTY);
        return this;
    }
    public OrderStatusRequest<T> countDistinctDisplayOrder(){
        return countDistinctDisplayOrderAs("display_order_distinct_count");
    }

    public OrderStatusRequest<T> countDistinctDisplayOrderAs(String alias){
        super.countDistinctProperty(alias, OrderStatus.DISPLAY_ORDER_PROPERTY);
        return this;
    }
    public OrderStatusRequest<T> countDistinctProgress(){
        return countDistinctProgressAs("progress_distinct_count");
    }

    public OrderStatusRequest<T> countDistinctProgressAs(String alias){
        super.countDistinctProperty(alias, OrderStatus.PROGRESS_PROPERTY);
        return this;
    }
    public OrderStatusRequest<T> countDistinctVersion(){
        return countDistinctVersionAs("version_distinct_count");
    }

    public OrderStatusRequest<T> countDistinctVersionAs(String alias){
        super.countDistinctProperty(alias, OrderStatus.VERSION_PROPERTY);
        return this;
    }
    public OrderStatusRequest<T> groupBySalesOrdersWithDetails(SalesOrderRequest subRequest){
       aggregate(OrderStatus.SALES_ORDER_LIST_PROPERTY, subRequest);
       return this;
    }

    public OrderStatusRequest<T> groupByRetailGroupWith(RetailGroupRequest subRequest){
       groupBy(OrderStatus.RETAIL_GROUP_PROPERTY, subRequest,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "groupByRetailGroupWith", null, "retail_group"));
       return this;
    }
    public OrderStatusRequest<T> groupByRetailGroup(){
       groupBy(OrderStatus.RETAIL_GROUP_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> groupByRetailGroupAs(String retName){
       groupBy(retName, OrderStatus.RETAIL_GROUP_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> groupByRetailGroupWithFunction(String retName, AggrFunction function){
       groupBy(retName, OrderStatus.RETAIL_GROUP_PROPERTY, function);
       return this;
    }

    public OrderStatusRequest<T> groupById(){
       groupBy(OrderStatus.ID_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> groupByIdAs(String retName){
       groupBy(retName, OrderStatus.ID_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> groupByIdWithFunction(String retName, AggrFunction function){
       groupBy(retName, OrderStatus.ID_PROPERTY, function);
       return this;
    }

    public OrderStatusRequest<T> groupByName(){
       groupBy(OrderStatus.NAME_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> groupByNameAs(String retName){
       groupBy(retName, OrderStatus.NAME_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> groupByNameWithFunction(String retName, AggrFunction function){
       groupBy(retName, OrderStatus.NAME_PROPERTY, function);
       return this;
    }

    public OrderStatusRequest<T> groupByCode(){
       groupBy(OrderStatus.CODE_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> groupByCodeAs(String retName){
       groupBy(retName, OrderStatus.CODE_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> groupByCodeWithFunction(String retName, AggrFunction function){
       groupBy(retName, OrderStatus.CODE_PROPERTY, function);
       return this;
    }

    public OrderStatusRequest<T> groupByColor(){
       groupBy(OrderStatus.COLOR_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> groupByColorAs(String retName){
       groupBy(retName, OrderStatus.COLOR_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> groupByColorWithFunction(String retName, AggrFunction function){
       groupBy(retName, OrderStatus.COLOR_PROPERTY, function);
       return this;
    }

    public OrderStatusRequest<T> groupByDisplayOrder(){
       groupBy(OrderStatus.DISPLAY_ORDER_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> groupByDisplayOrderAs(String retName){
       groupBy(retName, OrderStatus.DISPLAY_ORDER_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> groupByDisplayOrderWithFunction(String retName, AggrFunction function){
       groupBy(retName, OrderStatus.DISPLAY_ORDER_PROPERTY, function);
       return this;
    }

    public OrderStatusRequest<T> groupByProgress(){
       groupBy(OrderStatus.PROGRESS_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> groupByProgressAs(String retName){
       groupBy(retName, OrderStatus.PROGRESS_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> groupByProgressWithFunction(String retName, AggrFunction function){
       groupBy(retName, OrderStatus.PROGRESS_PROPERTY, function);
       return this;
    }

    public OrderStatusRequest<T> groupByVersion(){
       groupBy(OrderStatus.VERSION_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> groupByVersionAs(String retName){
       groupBy(retName, OrderStatus.VERSION_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> groupByVersionWithFunction(String retName, AggrFunction function){
       groupBy(retName, OrderStatus.VERSION_PROPERTY, function);
       return this;
    }



    public OrderStatusRequest<T> orderByRetailGroupAscending(){
       addOrderByAscending(OrderStatus.RETAIL_GROUP_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> orderByRetailGroupDescending(){
       addOrderByDescending(OrderStatus.RETAIL_GROUP_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> orderByIdAscending(){
       addOrderByAscending(OrderStatus.ID_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> orderByIdDescending(){
       addOrderByDescending(OrderStatus.ID_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> orderByNameAscending(){
       addOrderByAscending(OrderStatus.NAME_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> orderByNameDescending(){
       addOrderByDescending(OrderStatus.NAME_PROPERTY);
       return this;
    }
    public OrderStatusRequest<T> orderByNameAscendingUsingGBK(){
       addOrderByAscendingUsingGBK(OrderStatus.NAME_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> orderByNameDescendingUsingGBK(){
       addOrderByDescendingUsingGBK(OrderStatus.NAME_PROPERTY);
       return this;
    }
    public OrderStatusRequest<T> orderByCodeAscending(){
       addOrderByAscending(OrderStatus.CODE_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> orderByCodeDescending(){
       addOrderByDescending(OrderStatus.CODE_PROPERTY);
       return this;
    }
    public OrderStatusRequest<T> orderByCodeAscendingUsingGBK(){
       addOrderByAscendingUsingGBK(OrderStatus.CODE_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> orderByCodeDescendingUsingGBK(){
       addOrderByDescendingUsingGBK(OrderStatus.CODE_PROPERTY);
       return this;
    }
    public OrderStatusRequest<T> orderByColorAscending(){
       addOrderByAscending(OrderStatus.COLOR_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> orderByColorDescending(){
       addOrderByDescending(OrderStatus.COLOR_PROPERTY);
       return this;
    }
    public OrderStatusRequest<T> orderByColorAscendingUsingGBK(){
       addOrderByAscendingUsingGBK(OrderStatus.COLOR_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> orderByColorDescendingUsingGBK(){
       addOrderByDescendingUsingGBK(OrderStatus.COLOR_PROPERTY);
       return this;
    }
    public OrderStatusRequest<T> orderByDisplayOrderAscending(){
       addOrderByAscending(OrderStatus.DISPLAY_ORDER_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> orderByDisplayOrderDescending(){
       addOrderByDescending(OrderStatus.DISPLAY_ORDER_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> orderByProgressAscending(){
       addOrderByAscending(OrderStatus.PROGRESS_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> orderByProgressDescending(){
       addOrderByDescending(OrderStatus.PROGRESS_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> orderByVersionAscending(){
       addOrderByAscending(OrderStatus.VERSION_PROPERTY);
       return this;
    }

    public OrderStatusRequest<T> orderByVersionDescending(){
       addOrderByDescending(OrderStatus.VERSION_PROPERTY);
       return this;
    }


    public OrderStatusRequest<T> statsFromSalesOrdersAs(String name, SalesOrderRequest subRequest){
       return statsFromSalesOrdersAs(name, subRequest, false);
    }

    public OrderStatusRequest<T> statsFromSalesOrdersAs(String name, SalesOrderRequest subRequest, boolean singleResult){
       addRelationAggregate(name, subRequest, SalesOrder.ORDER_STATUS_PROPERTY, singleResult,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "statsFromSalesOrdersAs", name, OrderStatus.SALES_ORDER_LIST_PROPERTY));
       return this;
    }

    public OrderStatusRequest<T> statsFromSalesOrders(SalesOrderRequest subRequest){
       return statsFromSalesOrdersAs(REFINEMENTS, subRequest);
    }
    public RetailGroupRequest rollUpToRetailGroup(){
       RetailGroupRequest retailGroup = Q.retailGroups().unlimited();
       this.internalRollUpTo("retail_group", retailGroup,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "rollUpToRetailGroup", null, "retail_group"));
       return retailGroup;
    }








    public OrderStatusRequest<T> countSalesOrders(){
        addRelationCount("Count", Q.salesOrders().unlimited(), SalesOrder.ORDER_STATUS_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countSalesOrders", null, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public OrderStatusRequest<T> countSalesOrdersAs(String name){
        addRelationCount(name, Q.salesOrders().unlimited(), SalesOrder.ORDER_STATUS_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countSalesOrdersAs", name, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public OrderStatusRequest<T> countSalesOrdersWith(String name, SalesOrderRequest subRequest){
        addRelationCount(name, subRequest, SalesOrder.ORDER_STATUS_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countSalesOrdersWith", name, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public OrderStatusRequest<T> minTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("minTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.ORDER_STATUS_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minTotalMinorOfSalesOrders", null, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public OrderStatusRequest<T> minTotalMinorOfSalesOrdersAs(String name){
        return minTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public OrderStatusRequest<T> minTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.ORDER_STATUS_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minTotalMinorOfSalesOrdersAs", name, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public OrderStatusRequest<T> maxTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("maxTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.ORDER_STATUS_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxTotalMinorOfSalesOrders", null, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public OrderStatusRequest<T> maxTotalMinorOfSalesOrdersAs(String name){
        return maxTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public OrderStatusRequest<T> maxTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.ORDER_STATUS_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxTotalMinorOfSalesOrdersAs", name, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public OrderStatusRequest<T> sumTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("sumTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.ORDER_STATUS_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumTotalMinorOfSalesOrders", null, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public OrderStatusRequest<T> sumTotalMinorOfSalesOrdersAs(String name){
        return sumTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public OrderStatusRequest<T> sumTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.ORDER_STATUS_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumTotalMinorOfSalesOrdersAs", name, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public OrderStatusRequest<T> avgTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("avgTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.ORDER_STATUS_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgTotalMinorOfSalesOrders", null, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public OrderStatusRequest<T> avgTotalMinorOfSalesOrdersAs(String name){
        return avgTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public OrderStatusRequest<T> avgTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.ORDER_STATUS_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgTotalMinorOfSalesOrdersAs", name, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public OrderStatusRequest<T> standardDeviationTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("stdDevTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.ORDER_STATUS_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationTotalMinorOfSalesOrders", null, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public OrderStatusRequest<T> standardDeviationTotalMinorOfSalesOrdersAs(String name){
        return standardDeviationTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public OrderStatusRequest<T> standardDeviationTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.ORDER_STATUS_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationTotalMinorOfSalesOrdersAs", name, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public OrderStatusRequest<T> squareRootOfPopulationStandardDeviationTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("stdDevPopTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.ORDER_STATUS_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationTotalMinorOfSalesOrders", null, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public OrderStatusRequest<T> squareRootOfPopulationStandardDeviationTotalMinorOfSalesOrdersAs(String name){
        return squareRootOfPopulationStandardDeviationTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public OrderStatusRequest<T> squareRootOfPopulationStandardDeviationTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.ORDER_STATUS_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationTotalMinorOfSalesOrdersAs", name, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public OrderStatusRequest<T> sampleVarianceTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("varSampTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.ORDER_STATUS_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceTotalMinorOfSalesOrders", null, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public OrderStatusRequest<T> sampleVarianceTotalMinorOfSalesOrdersAs(String name){
        return sampleVarianceTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public OrderStatusRequest<T> sampleVarianceTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.ORDER_STATUS_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceTotalMinorOfSalesOrdersAs", name, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public OrderStatusRequest<T> samplePopulationVarianceTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("varPopTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.ORDER_STATUS_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceTotalMinorOfSalesOrders", null, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public OrderStatusRequest<T> samplePopulationVarianceTotalMinorOfSalesOrdersAs(String name){
        return samplePopulationVarianceTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public OrderStatusRequest<T> samplePopulationVarianceTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.ORDER_STATUS_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceTotalMinorOfSalesOrdersAs", name, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public OrderStatusRequest<T> minCostMinorOfSalesOrders(){
        addRelationScalarAggregate("minCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.ORDER_STATUS_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minCostMinorOfSalesOrders", null, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public OrderStatusRequest<T> minCostMinorOfSalesOrdersAs(String name){
        return minCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public OrderStatusRequest<T> minCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.ORDER_STATUS_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minCostMinorOfSalesOrdersAs", name, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public OrderStatusRequest<T> maxCostMinorOfSalesOrders(){
        addRelationScalarAggregate("maxCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.ORDER_STATUS_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxCostMinorOfSalesOrders", null, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public OrderStatusRequest<T> maxCostMinorOfSalesOrdersAs(String name){
        return maxCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public OrderStatusRequest<T> maxCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.ORDER_STATUS_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxCostMinorOfSalesOrdersAs", name, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public OrderStatusRequest<T> sumCostMinorOfSalesOrders(){
        addRelationScalarAggregate("sumCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.ORDER_STATUS_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumCostMinorOfSalesOrders", null, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public OrderStatusRequest<T> sumCostMinorOfSalesOrdersAs(String name){
        return sumCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public OrderStatusRequest<T> sumCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.ORDER_STATUS_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumCostMinorOfSalesOrdersAs", name, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public OrderStatusRequest<T> avgCostMinorOfSalesOrders(){
        addRelationScalarAggregate("avgCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.ORDER_STATUS_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgCostMinorOfSalesOrders", null, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public OrderStatusRequest<T> avgCostMinorOfSalesOrdersAs(String name){
        return avgCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public OrderStatusRequest<T> avgCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.ORDER_STATUS_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgCostMinorOfSalesOrdersAs", name, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public OrderStatusRequest<T> standardDeviationCostMinorOfSalesOrders(){
        addRelationScalarAggregate("stdDevCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.ORDER_STATUS_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationCostMinorOfSalesOrders", null, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public OrderStatusRequest<T> standardDeviationCostMinorOfSalesOrdersAs(String name){
        return standardDeviationCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public OrderStatusRequest<T> standardDeviationCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.ORDER_STATUS_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationCostMinorOfSalesOrdersAs", name, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public OrderStatusRequest<T> squareRootOfPopulationStandardDeviationCostMinorOfSalesOrders(){
        addRelationScalarAggregate("stdDevPopCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.ORDER_STATUS_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationCostMinorOfSalesOrders", null, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public OrderStatusRequest<T> squareRootOfPopulationStandardDeviationCostMinorOfSalesOrdersAs(String name){
        return squareRootOfPopulationStandardDeviationCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public OrderStatusRequest<T> squareRootOfPopulationStandardDeviationCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.ORDER_STATUS_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationCostMinorOfSalesOrdersAs", name, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public OrderStatusRequest<T> sampleVarianceCostMinorOfSalesOrders(){
        addRelationScalarAggregate("varSampCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.ORDER_STATUS_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceCostMinorOfSalesOrders", null, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public OrderStatusRequest<T> sampleVarianceCostMinorOfSalesOrdersAs(String name){
        return sampleVarianceCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public OrderStatusRequest<T> sampleVarianceCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.ORDER_STATUS_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceCostMinorOfSalesOrdersAs", name, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public OrderStatusRequest<T> samplePopulationVarianceCostMinorOfSalesOrders(){
        addRelationScalarAggregate("varPopCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.ORDER_STATUS_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceCostMinorOfSalesOrders", null, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public OrderStatusRequest<T> samplePopulationVarianceCostMinorOfSalesOrdersAs(String name){
        return samplePopulationVarianceCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public OrderStatusRequest<T> samplePopulationVarianceCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.ORDER_STATUS_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceCostMinorOfSalesOrdersAs", name, OrderStatus.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

   public OrderStatusRequest<T> facetByRetailGroupAs(String facetName, RetailGroupRequest retailGroup){
       return facetByRetailGroupAs(facetName, retailGroup, true);
   }

   public OrderStatusRequest<T> facetByRetailGroupAs(String facetName, RetailGroupRequest retailGroup, boolean includeAllFacets){
       addFacet(facetName, OrderStatus.RETAIL_GROUP_PROPERTY, retailGroup, includeAllFacets,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.FACET, "facetByRetailGroupAs", facetName, OrderStatus.RETAIL_GROUP_PROPERTY));
       return this;
   }


    /**
     * get topN records
     * @param topN  records number
     */
    public OrderStatusRequest<T> top(int topN) {
        super.top(topN);
        return this;
    }

    /** Cross-runtime bounded-query alias. */
    public OrderStatusRequest<T> limit(int limit) {
        return top(limit);
    }

    /**
     * get records from offset(inclusive) to offset+size(exclusive)
     * @param offset record offset
     * @param size records number
     */
    public OrderStatusRequest<T> offset(int offset, int size) {
        super.offset(offset, size);
        return this;
    }

    /**
     * retrieve all records
     */
    public OrderStatusRequest<T> unlimited() {
        super.unlimited();
        return this;
    }

    /**
     * get records of one page
     * @param pageNumber page number(1-based)
     * @param pageSize page size
     */
    public OrderStatusRequest<T> page(int pageNumber, int pageSize) {
        int offset = (pageNumber - 1) * pageSize;
        return offset(offset, pageSize);
   }

    /**
     * get records of one page, default page size is 10
     * @param pageNumber page number(1-based)
     */
    public OrderStatusRequest<T> page(int pageNumber) {
        return page(pageNumber, 10);
   }
}