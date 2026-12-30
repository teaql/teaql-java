
package com.example.retailinsightservice.saleschannel;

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

public class SalesChannelRequest<T extends SalesChannel> extends BaseRequest<T> {

    /**
     * @deprecated AI agents and business code must use the generated Q facade
     *             instead of constructing request builders directly.
     */
    @Deprecated
    @SuppressWarnings("unchecked")
    public SalesChannelRequest(Class<T> returnType){
        this(returnType, () -> (T) new SalesChannel());
    }

    protected SalesChannelRequest(Class<T> returnType, java.util.function.Supplier<? extends T> factory){
        super(returnType, factory);
        selectId();
        selectVersion();
    }

    public SalesChannelRequest<T> comment(String comment){
         super.internalComment(comment);
         return this;
    }

    /** Independent query graph; ordinary roll-up handles remain live. */
    @Override
    @SuppressWarnings("unchecked")
    public SalesChannelRequest<T> copy(){
        return (SalesChannelRequest<T>) super.copy();
    }

    @Override
    @SuppressWarnings("unchecked")
    protected io.teaql.core.BaseRequest<T> internalCopyTarget(){
        return new SalesChannelRequest<>((Class<T>) returnType(), this::internalNewEntity);
    }

    // purpose() 继承自 BaseRequest，返回 ExecutableRequest（终结方法）

    public SalesChannelRequest<T> returnType(Class<? extends T> returnType){
        super.setReturnType(returnType);
        return this;
    }

    public SalesChannelRequest<T> enableAggregationCache(long cacheExpiredMillis){
        super.enableAggregationCache();
        super.aggregateCacheTime(cacheExpiredMillis);
        return this;
    }

    public SalesChannelRequest<T> enableAggregationCache(){
        return enableAggregationCache(0l);
    }


    public SalesChannelRequest<T> propagateAggregationCache(long cacheExpiredMillis){
        super.propagateAggregationCache(cacheExpiredMillis);
        return this;
    }

    /**
     * Accept best-effort stateful seek optimization for browsing consecutive pages.
     * Do not use this for business processing that must visit every row exactly once.
     */
    public SalesChannelRequest<T> optimizeForContinuousPageFetch(){
        super.optimizeForContinuousPageFetch();
        return this;
    }

    public SalesChannelRequest<T> optimizeForContinuousPageFetch(String namespace, int ttlSeconds){
        super.optimizeForContinuousPageFetch(namespace, ttlSeconds);
        return this;
    }

    public SalesChannelRequest<T> optimizePaginationWithIdSet(){
        super.optimizePaginationWithIdSet();
        return this;
    }

    public SalesChannelRequest<T> optimizePaginationWithIdSet(
            String namespace, int ttlSeconds, int maxIds){
        super.optimizePaginationWithIdSet(namespace, ttlSeconds, maxIds);
        return this;
    }

    public SalesChannelRequest<T> topNProbeParentThreshold(int threshold){
        super.topNProbeParentThreshold(threshold);
        return this;
    }

    public SalesChannelRequest<T> appendSearchCriteria(SearchCriteria searchCriteria){
        return (SalesChannelRequest<T>)super.appendSearchCriteria(searchCriteria);
    }

    public SalesChannelRequest<T> filter(String property1, Operator operator, String property2){
        return appendSearchCriteria(new TwoOperatorCriteria(operator, new PropertyReference(property1), new PropertyReference(property2)));
    }


    public SalesChannelRequest<T> matchingAnyOf(SalesChannelRequest salesChannel){
        super.internalMatchAny(salesChannel);
        return this;
    }

    public SalesChannelRequest<T> matchingIdsOf(SalesChannelRequest<?> request){
        Objects.requireNonNull(request, "matching request");
        return appendSearchCriteria(new SubQuerySearchCriteria(
                SalesChannel.ID_PROPERTY, request, SalesChannel.ID_PROPERTY));
    }

    public SalesChannelRequest<T> enhanceChildrenIfNeeded(){
        return this;
    }

    public SalesChannelRequest<T> withDeletedRows(){
        super.withDeletedRows();
        return this;
    }

    public SalesChannelRequest<T> deletedRowsOnly(){
        super.deletedRowsOnly();
        return this;
    }

    public SalesChannelRequest<T> selectSelf(){
        super.selectSelf();
        return selectRetailGroupIdOnly().selectId().selectName().selectCode().selectColor().selectDisplayOrder().selectProgress().selectVersion();
    }

    public SalesChannelRequest<T> selectSelfFields(){
        return selectSelf();
    }

    public SalesChannelRequest<T> selectSelfWithoutParent(){
        selectId();
        selectVersion();
        selectProperty(SalesChannel.RETAIL_GROUP_PROPERTY);
        selectProperty(SalesChannel.ID_PROPERTY);
        selectProperty(SalesChannel.NAME_PROPERTY);
        selectProperty(SalesChannel.CODE_PROPERTY);
        selectProperty(SalesChannel.COLOR_PROPERTY);
        selectProperty(SalesChannel.DISPLAY_ORDER_PROPERTY);
        selectProperty(SalesChannel.PROGRESS_PROPERTY);
        selectProperty(SalesChannel.VERSION_PROPERTY);
        return this;
    }

    public SalesChannelRequest<T> selectAll(){
        super.selectAll();
        return selectRetailGroup().selectId().selectName().selectCode().selectColor().selectDisplayOrder().selectProgress().selectVersion();
    }

    public SalesChannelRequest<T> selectChildren(){
        super.selectAny();
        selectSalesOrderList();
        return selectRetailGroup().selectId().selectName().selectCode().selectColor().selectDisplayOrder().selectProgress().selectVersion();
    }


    public SalesChannelRequest<T> selectRetailGroupIdOnly(){
       selectProperty(SalesChannel.RETAIL_GROUP_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> selectRetailGroup(){
        return selectRetailGroupWith(Q.retailGroups().unlimited().selectSelf());
    }

    public SalesChannelRequest<T> selectRetailGroupWith(RetailGroupRequest retailGroup){
       selectProperty(SalesChannel.RETAIL_GROUP_PROPERTY);
       enhanceRelation(SalesChannel.RETAIL_GROUP_PROPERTY, retailGroup,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectRetailGroupWith", null, SalesChannel.RETAIL_GROUP_PROPERTY));
       return this;
    }

    public SalesChannelRequest<T> unselectRetailGroup(){
       unselectProperty(SalesChannel.RETAIL_GROUP_PROPERTY);
       return this;
    }
    public SalesChannelRequest<T> selectId(){
       selectProperty(SalesChannel.ID_PROPERTY);
       return this;
    }

    /**
     * fill the id with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  id) to fetch id property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public SalesChannelRequest<T> unselectId(){
       unselectProperty(SalesChannel.ID_PROPERTY);
       return this;
    }
    public SalesChannelRequest<T> selectName(){
       selectProperty(SalesChannel.NAME_PROPERTY);
       return this;
    }

    /**
     * fill the name with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  name) to fetch name property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public SalesChannelRequest<T> unselectName(){
       unselectProperty(SalesChannel.NAME_PROPERTY);
       return this;
    }
    public SalesChannelRequest<T> selectCode(){
       selectProperty(SalesChannel.CODE_PROPERTY);
       return this;
    }

    /**
     * fill the code with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  code) to fetch code property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public SalesChannelRequest<T> unselectCode(){
       unselectProperty(SalesChannel.CODE_PROPERTY);
       return this;
    }
    public SalesChannelRequest<T> selectColor(){
       selectProperty(SalesChannel.COLOR_PROPERTY);
       return this;
    }

    /**
     * fill the color with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  color) to fetch color property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public SalesChannelRequest<T> unselectColor(){
       unselectProperty(SalesChannel.COLOR_PROPERTY);
       return this;
    }
    public SalesChannelRequest<T> selectDisplayOrder(){
       selectProperty(SalesChannel.DISPLAY_ORDER_PROPERTY);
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
    public SalesChannelRequest<T> selectDisplayOrder(AggrFunction aggrFunction){
       selectProperty(SalesChannel.DISPLAY_ORDER_PROPERTY, aggrFunction);
       return this;
    }


    public SalesChannelRequest<T> unselectDisplayOrder(){
       unselectProperty(SalesChannel.DISPLAY_ORDER_PROPERTY);
       return this;
    }
    public SalesChannelRequest<T> selectProgress(){
       selectProperty(SalesChannel.PROGRESS_PROPERTY);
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
    public SalesChannelRequest<T> selectProgress(AggrFunction aggrFunction){
       selectProperty(SalesChannel.PROGRESS_PROPERTY, aggrFunction);
       return this;
    }


    public SalesChannelRequest<T> unselectProgress(){
       unselectProperty(SalesChannel.PROGRESS_PROPERTY);
       return this;
    }
    public SalesChannelRequest<T> selectVersion(){
       selectProperty(SalesChannel.VERSION_PROPERTY);
       return this;
    }

    /**
     * fill the version with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  version) to fetch version property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public SalesChannelRequest<T> unselectVersion(){
       unselectProperty(SalesChannel.VERSION_PROPERTY);
       return this;
    }
    public SalesChannelRequest<T> selectSalesOrderList(){
       return selectSalesOrderListWith(Q.salesOrders().selectSelf());
    }

    public SalesChannelRequest<T> selectSalesOrderListWith(SalesOrderRequest salesOrderList){
       enhanceRelation(SalesChannel.SALES_ORDER_LIST_PROPERTY, salesOrderList,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectSalesOrderListWith", null, SalesChannel.SALES_ORDER_LIST_PROPERTY));
       return this;
    }

    public SalesChannelRequest<T> filterByRetailGroup(RetailGroup... retailGroup){
      if (retailGroup == null || retailGroup.length == 0) {
        throw new IllegalArgumentException("filterByRetailGroup parameter retailGroup cannot be empty");
      }
      return appendSearchCriteria(createRetailGroupCriteria(Operator.EQUAL, (Object[])retailGroup));
    }

    public SalesChannelRequest<T> withRetailGroup(Operator operator, Object... values){
       return appendSearchCriteria(createRetailGroupCriteria(operator, values));
    }

    public SalesChannelRequest<T> withRetailGroupIsUnknown(){
       return withRetailGroup(Operator.IS_NULL);
    }

    public SalesChannelRequest<T> withRetailGroupIsKnown(){
       return withRetailGroup(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createRetailGroupCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesChannel.RETAIL_GROUP_PROPERTY, operator, values);
    }

    public SalesChannelRequest<T> filterByRetailGroup(Long retailGroup){
      if(retailGroup == null){
         return this;
      }
      return withRetailGroup(Operator.EQUAL, retailGroup);
    }
    public SalesChannelRequest<T> withRetailGroupMatching(RetailGroupRequest retailGroup){
       return appendSearchCriteria(new SubQuerySearchCriteria(SalesChannel.RETAIL_GROUP_PROPERTY, retailGroup, RetailGroup.ID_PROPERTY));
    }

    public SalesChannelRequest<T> withoutRetailGroupMatching(RetailGroupRequest retailGroup){
       return appendSearchCriteria(SearchCriteria.not(
           new SubQuerySearchCriteria(SalesChannel.RETAIL_GROUP_PROPERTY, retailGroup, RetailGroup.ID_PROPERTY)));
    }

    public SalesChannelRequest<T> withId(Operator operator, Object... values){
       return appendSearchCriteria(createIdCriteria(operator, values));
    }

    public SearchCriteria createIdCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesChannel.ID_PROPERTY, operator, values);
    }

    public SalesChannelRequest<T> withIdIsNot(Long id){
       return withId(Operator.NOT_EQUAL, id);
    }

    public SalesChannelRequest<T> withIdIn(Long... id){
       return withId(Operator.IN, (Object[])id);
    }

    public SalesChannelRequest<T> withIdNotIn(Long... id){
       return withId(Operator.NOT_IN, (Object[])id);
    }
    public SalesChannelRequest<T> withIdIs(Long id){
       return withId(Operator.EQUAL, id);
    }



    public SalesChannelRequest<T> filterByName(String... name){
      if (name == null || name.length == 0) {
        throw new IllegalArgumentException("filterByName parameter name cannot be empty");
      }
      return appendSearchCriteria(createNameCriteria(Operator.EQUAL, (Object[])name));
    }

    public SalesChannelRequest<T> withName(Operator operator, Object... values){
       return appendSearchCriteria(createNameCriteria(operator, values));
    }

    public SalesChannelRequest<T> withNameIsUnknown(){
       return withName(Operator.IS_NULL);
    }

    public SalesChannelRequest<T> withNameIsKnown(){
       return withName(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createNameCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesChannel.NAME_PROPERTY, operator, values);
    }

    public SalesChannelRequest<T> withNameIsNot(String name){
       return withName(Operator.NOT_EQUAL, name);
    }

    public SalesChannelRequest<T> withNameIn(String... name){
       return withName(Operator.IN, (Object[])name);
    }

    public SalesChannelRequest<T> withNameNotIn(String... name){
       return withName(Operator.NOT_IN, (Object[])name);
    }
    public SalesChannelRequest<T> withNameGreaterThan(String name){
       return withName(Operator.GREATER_THAN, name);
    }

    public SalesChannelRequest<T> withNameGreaterThanOrEqualTo(String name){
       return withName(Operator.GREATER_THAN_OR_EQUAL, name);
    }

    public SalesChannelRequest<T> withNameLessThan(String name){
       return withName(Operator.LESS_THAN, name);
    }

    public SalesChannelRequest<T> withNameLessThanOrEqualTo(String name){
       return withName(Operator.LESS_THAN_OR_EQUAL, name);
    }

    public SalesChannelRequest<T> withNameBetween(String startOfName, String endOfName){
       return withName(Operator.BETWEEN, startOfName, endOfName);
    }
    public SalesChannelRequest<T> withNameStartingWith(String name){
       return withName(Operator.BEGIN_WITH, name);
    }
    public SalesChannelRequest<T> withNameContaining(String name){
       return withName(Operator.CONTAIN, name);
    }

    public SalesChannelRequest<T> withNameNotContaining(String name){
       return withName(Operator.NOT_CONTAIN, name);
    }

    public SalesChannelRequest<T> withNameNotStartingWith(String name){
       return withName(Operator.NOT_BEGIN_WITH, name);
    }

    public SalesChannelRequest<T> withNameEndingWith(String name){
       return withName(Operator.END_WITH, name);
    }

    public SalesChannelRequest<T> withNameNotEndingWith(String name){
       return withName(Operator.NOT_END_WITH, name);
    }

    public SalesChannelRequest<T> withNameIs(String name){
       return withName(Operator.EQUAL, name);
    }

    public SalesChannelRequest<T> withNameSoundingLike(String name){
       return withName(Operator.SOUNDS_LIKE, name);
    }



    public SalesChannelRequest<T> filterByCode(String... code){
      if (code == null || code.length == 0) {
        throw new IllegalArgumentException("filterByCode parameter code cannot be empty");
      }
      return appendSearchCriteria(createCodeCriteria(Operator.EQUAL, (Object[])code));
    }

    public SalesChannelRequest<T> withCode(Operator operator, Object... values){
       return appendSearchCriteria(createCodeCriteria(operator, values));
    }

    public SalesChannelRequest<T> withCodeIsUnknown(){
       return withCode(Operator.IS_NULL);
    }

    public SalesChannelRequest<T> withCodeIsKnown(){
       return withCode(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createCodeCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesChannel.CODE_PROPERTY, operator, values);
    }

    public SalesChannelRequest<T> withCodeIsNot(String code){
       return withCode(Operator.NOT_EQUAL, code);
    }

    public SalesChannelRequest<T> withCodeIn(String... code){
       return withCode(Operator.IN, (Object[])code);
    }

    public SalesChannelRequest<T> withCodeNotIn(String... code){
       return withCode(Operator.NOT_IN, (Object[])code);
    }
    public SalesChannelRequest<T> withCodeGreaterThan(String code){
       return withCode(Operator.GREATER_THAN, code);
    }

    public SalesChannelRequest<T> withCodeGreaterThanOrEqualTo(String code){
       return withCode(Operator.GREATER_THAN_OR_EQUAL, code);
    }

    public SalesChannelRequest<T> withCodeLessThan(String code){
       return withCode(Operator.LESS_THAN, code);
    }

    public SalesChannelRequest<T> withCodeLessThanOrEqualTo(String code){
       return withCode(Operator.LESS_THAN_OR_EQUAL, code);
    }

    public SalesChannelRequest<T> withCodeBetween(String startOfCode, String endOfCode){
       return withCode(Operator.BETWEEN, startOfCode, endOfCode);
    }
    public SalesChannelRequest<T> withCodeStartingWith(String code){
       return withCode(Operator.BEGIN_WITH, code);
    }
    public SalesChannelRequest<T> withCodeContaining(String code){
       return withCode(Operator.CONTAIN, code);
    }

    public SalesChannelRequest<T> withCodeNotContaining(String code){
       return withCode(Operator.NOT_CONTAIN, code);
    }

    public SalesChannelRequest<T> withCodeNotStartingWith(String code){
       return withCode(Operator.NOT_BEGIN_WITH, code);
    }

    public SalesChannelRequest<T> withCodeEndingWith(String code){
       return withCode(Operator.END_WITH, code);
    }

    public SalesChannelRequest<T> withCodeNotEndingWith(String code){
       return withCode(Operator.NOT_END_WITH, code);
    }

    public SalesChannelRequest<T> withCodeIs(String code){
       return withCode(Operator.EQUAL, code);
    }

    public SalesChannelRequest<T> withCodeSoundingLike(String code){
       return withCode(Operator.SOUNDS_LIKE, code);
    }



    public SalesChannelRequest<T> filterByColor(String... color){
      if (color == null || color.length == 0) {
        throw new IllegalArgumentException("filterByColor parameter color cannot be empty");
      }
      return appendSearchCriteria(createColorCriteria(Operator.EQUAL, (Object[])color));
    }

    public SalesChannelRequest<T> withColor(Operator operator, Object... values){
       return appendSearchCriteria(createColorCriteria(operator, values));
    }

    public SalesChannelRequest<T> withColorIsUnknown(){
       return withColor(Operator.IS_NULL);
    }

    public SalesChannelRequest<T> withColorIsKnown(){
       return withColor(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createColorCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesChannel.COLOR_PROPERTY, operator, values);
    }

    public SalesChannelRequest<T> withColorIsNot(String color){
       return withColor(Operator.NOT_EQUAL, color);
    }

    public SalesChannelRequest<T> withColorIn(String... color){
       return withColor(Operator.IN, (Object[])color);
    }

    public SalesChannelRequest<T> withColorNotIn(String... color){
       return withColor(Operator.NOT_IN, (Object[])color);
    }
    public SalesChannelRequest<T> withColorGreaterThan(String color){
       return withColor(Operator.GREATER_THAN, color);
    }

    public SalesChannelRequest<T> withColorGreaterThanOrEqualTo(String color){
       return withColor(Operator.GREATER_THAN_OR_EQUAL, color);
    }

    public SalesChannelRequest<T> withColorLessThan(String color){
       return withColor(Operator.LESS_THAN, color);
    }

    public SalesChannelRequest<T> withColorLessThanOrEqualTo(String color){
       return withColor(Operator.LESS_THAN_OR_EQUAL, color);
    }

    public SalesChannelRequest<T> withColorBetween(String startOfColor, String endOfColor){
       return withColor(Operator.BETWEEN, startOfColor, endOfColor);
    }
    public SalesChannelRequest<T> withColorStartingWith(String color){
       return withColor(Operator.BEGIN_WITH, color);
    }
    public SalesChannelRequest<T> withColorContaining(String color){
       return withColor(Operator.CONTAIN, color);
    }

    public SalesChannelRequest<T> withColorNotContaining(String color){
       return withColor(Operator.NOT_CONTAIN, color);
    }

    public SalesChannelRequest<T> withColorNotStartingWith(String color){
       return withColor(Operator.NOT_BEGIN_WITH, color);
    }

    public SalesChannelRequest<T> withColorEndingWith(String color){
       return withColor(Operator.END_WITH, color);
    }

    public SalesChannelRequest<T> withColorNotEndingWith(String color){
       return withColor(Operator.NOT_END_WITH, color);
    }

    public SalesChannelRequest<T> withColorIs(String color){
       return withColor(Operator.EQUAL, color);
    }

    public SalesChannelRequest<T> withColorSoundingLike(String color){
       return withColor(Operator.SOUNDS_LIKE, color);
    }



    public SalesChannelRequest<T> filterByDisplayOrder(BigDecimal... displayOrder){
      if (displayOrder == null || displayOrder.length == 0) {
        throw new IllegalArgumentException("filterByDisplayOrder parameter displayOrder cannot be empty");
      }
      return appendSearchCriteria(createDisplayOrderCriteria(Operator.EQUAL, (Object[])displayOrder));
    }

    public SalesChannelRequest<T> withDisplayOrder(Operator operator, Object... values){
       return appendSearchCriteria(createDisplayOrderCriteria(operator, values));
    }

    public SalesChannelRequest<T> withDisplayOrderIsUnknown(){
       return withDisplayOrder(Operator.IS_NULL);
    }

    public SalesChannelRequest<T> withDisplayOrderIsKnown(){
       return withDisplayOrder(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createDisplayOrderCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesChannel.DISPLAY_ORDER_PROPERTY, operator, values);
    }

    public SalesChannelRequest<T> withDisplayOrderIs(BigDecimal displayOrder){
       return withDisplayOrder(Operator.EQUAL, displayOrder);
    }

    public SalesChannelRequest<T> withDisplayOrderIsNot(BigDecimal displayOrder){
       return withDisplayOrder(Operator.NOT_EQUAL, displayOrder);
    }

    public SalesChannelRequest<T> withDisplayOrderIn(BigDecimal... displayOrder){
       return withDisplayOrder(Operator.IN, (Object[])displayOrder);
    }

    public SalesChannelRequest<T> withDisplayOrderNotIn(BigDecimal... displayOrder){
       return withDisplayOrder(Operator.NOT_IN, (Object[])displayOrder);
    }
    public SalesChannelRequest<T> withDisplayOrderGreaterThan(BigDecimal displayOrder){
       return withDisplayOrder(Operator.GREATER_THAN, displayOrder);
    }

    public SalesChannelRequest<T> withDisplayOrderGreaterThanOrEqualTo(BigDecimal displayOrder){
       return withDisplayOrder(Operator.GREATER_THAN_OR_EQUAL, displayOrder);
    }

    public SalesChannelRequest<T> withDisplayOrderLessThan(BigDecimal displayOrder){
       return withDisplayOrder(Operator.LESS_THAN, displayOrder);
    }

    public SalesChannelRequest<T> withDisplayOrderLessThanOrEqualTo(BigDecimal displayOrder){
       return withDisplayOrder(Operator.LESS_THAN_OR_EQUAL, displayOrder);
    }

    public SalesChannelRequest<T> withDisplayOrderBetween(BigDecimal startOfDisplayOrder, BigDecimal endOfDisplayOrder){
       return withDisplayOrder(Operator.BETWEEN, startOfDisplayOrder, endOfDisplayOrder);
    }



    public SalesChannelRequest<T> filterByProgress(BigDecimal... progress){
      if (progress == null || progress.length == 0) {
        throw new IllegalArgumentException("filterByProgress parameter progress cannot be empty");
      }
      return appendSearchCriteria(createProgressCriteria(Operator.EQUAL, (Object[])progress));
    }

    public SalesChannelRequest<T> withProgress(Operator operator, Object... values){
       return appendSearchCriteria(createProgressCriteria(operator, values));
    }

    public SalesChannelRequest<T> withProgressIsUnknown(){
       return withProgress(Operator.IS_NULL);
    }

    public SalesChannelRequest<T> withProgressIsKnown(){
       return withProgress(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createProgressCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesChannel.PROGRESS_PROPERTY, operator, values);
    }

    public SalesChannelRequest<T> withProgressIs(BigDecimal progress){
       return withProgress(Operator.EQUAL, progress);
    }

    public SalesChannelRequest<T> withProgressIsNot(BigDecimal progress){
       return withProgress(Operator.NOT_EQUAL, progress);
    }

    public SalesChannelRequest<T> withProgressIn(BigDecimal... progress){
       return withProgress(Operator.IN, (Object[])progress);
    }

    public SalesChannelRequest<T> withProgressNotIn(BigDecimal... progress){
       return withProgress(Operator.NOT_IN, (Object[])progress);
    }
    public SalesChannelRequest<T> withProgressGreaterThan(BigDecimal progress){
       return withProgress(Operator.GREATER_THAN, progress);
    }

    public SalesChannelRequest<T> withProgressGreaterThanOrEqualTo(BigDecimal progress){
       return withProgress(Operator.GREATER_THAN_OR_EQUAL, progress);
    }

    public SalesChannelRequest<T> withProgressLessThan(BigDecimal progress){
       return withProgress(Operator.LESS_THAN, progress);
    }

    public SalesChannelRequest<T> withProgressLessThanOrEqualTo(BigDecimal progress){
       return withProgress(Operator.LESS_THAN_OR_EQUAL, progress);
    }

    public SalesChannelRequest<T> withProgressBetween(BigDecimal startOfProgress, BigDecimal endOfProgress){
       return withProgress(Operator.BETWEEN, startOfProgress, endOfProgress);
    }



    public SalesChannelRequest<T> filterByVersion(Long... version){
      if (version == null || version.length == 0) {
        throw new IllegalArgumentException("filterByVersion parameter version cannot be empty");
      }
      return appendSearchCriteria(createVersionCriteria(Operator.EQUAL, (Object[])version));
    }

    public SalesChannelRequest<T> withVersion(Operator operator, Object... values){
       return appendSearchCriteria(createVersionCriteria(operator, values));
    }

    public SalesChannelRequest<T> withVersionIsUnknown(){
       return withVersion(Operator.IS_NULL);
    }

    public SalesChannelRequest<T> withVersionIsKnown(){
       return withVersion(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createVersionCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesChannel.VERSION_PROPERTY, operator, values);
    }

    public SalesChannelRequest<T> withVersionIs(Long version){
       return withVersion(Operator.EQUAL, version);
    }

    public SalesChannelRequest<T> withVersionIsNot(Long version){
       return withVersion(Operator.NOT_EQUAL, version);
    }

    public SalesChannelRequest<T> withVersionIn(Long... version){
       return withVersion(Operator.IN, (Object[])version);
    }

    public SalesChannelRequest<T> withVersionNotIn(Long... version){
       return withVersion(Operator.NOT_IN, (Object[])version);
    }
    public SalesChannelRequest<T> withVersionGreaterThan(Long version){
       return withVersion(Operator.GREATER_THAN, version);
    }

    public SalesChannelRequest<T> withVersionGreaterThanOrEqualTo(Long version){
       return withVersion(Operator.GREATER_THAN_OR_EQUAL, version);
    }

    public SalesChannelRequest<T> withVersionLessThan(Long version){
       return withVersion(Operator.LESS_THAN, version);
    }

    public SalesChannelRequest<T> withVersionLessThanOrEqualTo(Long version){
       return withVersion(Operator.LESS_THAN_OR_EQUAL, version);
    }

    public SalesChannelRequest<T> withVersionBetween(Long startOfVersion, Long endOfVersion){
       return withVersion(Operator.BETWEEN, startOfVersion, endOfVersion);
    }


    public SalesChannelRequest<T> withSalesOrderListMatching(SalesOrderRequest salesOrderRequest){
        return appendSearchCriteria(new SubQuerySearchCriteria(SalesChannel.ID_PROPERTY, salesOrderRequest, SalesOrder.SALES_CHANNEL_PROPERTY));
    }

    public SalesChannelRequest<T> withoutSalesOrderListMatching(SalesOrderRequest salesOrderRequest){
        return appendSearchCriteria(SearchCriteria.not(new SubQuerySearchCriteria(SalesChannel.ID_PROPERTY, salesOrderRequest, SalesOrder.SALES_CHANNEL_PROPERTY)));
    }

    public SalesChannelRequest<T> haveSalesOrders(){
        return withSalesOrderListMatching(Q.salesOrders().unlimited());
    }

    public SalesChannelRequest<T> haveNoSalesOrders(){
        return withoutSalesOrderListMatching(Q.salesOrders().unlimited());
    }

    public SalesChannelRequest<T> count(){
        super.count();
        setPageCountOperation(io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.NAMED_COUNT, "count", null, null));
        return this;
    }
    public SalesChannelRequest<T> countAs(String retName){
        super.count(retName);
        setPageCountOperation(io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.NAMED_COUNT, "countAs", retName, null));
        return this;
    }
    public SalesChannelRequest minDisplayOrder(){
        return minDisplayOrderAs(prefix("minOf",SalesChannel.DISPLAY_ORDER_PROPERTY));
    }

    public SalesChannelRequest minDisplayOrderAs(String retName){
        super.min(retName, SalesChannel.DISPLAY_ORDER_PROPERTY);
        return this;
    }
    public SalesChannelRequest maxDisplayOrder(){
        return maxDisplayOrderAs(prefix("maxOf",SalesChannel.DISPLAY_ORDER_PROPERTY));
    }

    public SalesChannelRequest maxDisplayOrderAs(String retName){
        super.max(retName, SalesChannel.DISPLAY_ORDER_PROPERTY);
        return this;
    }
    public SalesChannelRequest sumDisplayOrder(){
        return sumDisplayOrderAs(prefix("sumOf",SalesChannel.DISPLAY_ORDER_PROPERTY));
    }

    public SalesChannelRequest sumDisplayOrderAs(String retName){
        super.sum(retName, SalesChannel.DISPLAY_ORDER_PROPERTY);
        return this;
    }
    public SalesChannelRequest avgDisplayOrder(){
        return avgDisplayOrderAs(prefix("avgOf",SalesChannel.DISPLAY_ORDER_PROPERTY));
    }

    public SalesChannelRequest avgDisplayOrderAs(String retName){
        super.avg(retName, SalesChannel.DISPLAY_ORDER_PROPERTY);
        return this;
    }
    public SalesChannelRequest standardDeviationDisplayOrder(){
        return standardDeviationDisplayOrderAs(prefix("standardDeviationOf",SalesChannel.DISPLAY_ORDER_PROPERTY));
    }

    public SalesChannelRequest standardDeviationDisplayOrderAs(String retName){
        super.standardDeviation(retName, SalesChannel.DISPLAY_ORDER_PROPERTY);
        return this;
    }
    public SalesChannelRequest squareRootOfPopulationStandardDeviationDisplayOrder(){
        return squareRootOfPopulationStandardDeviationDisplayOrderAs(prefix("squareRootOfPopulationStandardDeviationOf",SalesChannel.DISPLAY_ORDER_PROPERTY));
    }

    public SalesChannelRequest squareRootOfPopulationStandardDeviationDisplayOrderAs(String retName){
        super.squareRootOfPopulationStandardDeviation(retName, SalesChannel.DISPLAY_ORDER_PROPERTY);
        return this;
    }
    public SalesChannelRequest sampleVarianceDisplayOrder(){
        return sampleVarianceDisplayOrderAs(prefix("sampleVarianceOf",SalesChannel.DISPLAY_ORDER_PROPERTY));
    }

    public SalesChannelRequest sampleVarianceDisplayOrderAs(String retName){
        super.sampleVariance(retName, SalesChannel.DISPLAY_ORDER_PROPERTY);
        return this;
    }
    public SalesChannelRequest samplePopulationVarianceDisplayOrder(){
        return samplePopulationVarianceDisplayOrderAs(prefix("samplePopulationVarianceOf",SalesChannel.DISPLAY_ORDER_PROPERTY));
    }

    public SalesChannelRequest samplePopulationVarianceDisplayOrderAs(String retName){
        super.samplePopulationVariance(retName, SalesChannel.DISPLAY_ORDER_PROPERTY);
        return this;
    }
    public SalesChannelRequest minProgress(){
        return minProgressAs(prefix("minOf",SalesChannel.PROGRESS_PROPERTY));
    }

    public SalesChannelRequest minProgressAs(String retName){
        super.min(retName, SalesChannel.PROGRESS_PROPERTY);
        return this;
    }
    public SalesChannelRequest maxProgress(){
        return maxProgressAs(prefix("maxOf",SalesChannel.PROGRESS_PROPERTY));
    }

    public SalesChannelRequest maxProgressAs(String retName){
        super.max(retName, SalesChannel.PROGRESS_PROPERTY);
        return this;
    }
    public SalesChannelRequest sumProgress(){
        return sumProgressAs(prefix("sumOf",SalesChannel.PROGRESS_PROPERTY));
    }

    public SalesChannelRequest sumProgressAs(String retName){
        super.sum(retName, SalesChannel.PROGRESS_PROPERTY);
        return this;
    }
    public SalesChannelRequest avgProgress(){
        return avgProgressAs(prefix("avgOf",SalesChannel.PROGRESS_PROPERTY));
    }

    public SalesChannelRequest avgProgressAs(String retName){
        super.avg(retName, SalesChannel.PROGRESS_PROPERTY);
        return this;
    }
    public SalesChannelRequest standardDeviationProgress(){
        return standardDeviationProgressAs(prefix("standardDeviationOf",SalesChannel.PROGRESS_PROPERTY));
    }

    public SalesChannelRequest standardDeviationProgressAs(String retName){
        super.standardDeviation(retName, SalesChannel.PROGRESS_PROPERTY);
        return this;
    }
    public SalesChannelRequest squareRootOfPopulationStandardDeviationProgress(){
        return squareRootOfPopulationStandardDeviationProgressAs(prefix("squareRootOfPopulationStandardDeviationOf",SalesChannel.PROGRESS_PROPERTY));
    }

    public SalesChannelRequest squareRootOfPopulationStandardDeviationProgressAs(String retName){
        super.squareRootOfPopulationStandardDeviation(retName, SalesChannel.PROGRESS_PROPERTY);
        return this;
    }
    public SalesChannelRequest sampleVarianceProgress(){
        return sampleVarianceProgressAs(prefix("sampleVarianceOf",SalesChannel.PROGRESS_PROPERTY));
    }

    public SalesChannelRequest sampleVarianceProgressAs(String retName){
        super.sampleVariance(retName, SalesChannel.PROGRESS_PROPERTY);
        return this;
    }
    public SalesChannelRequest samplePopulationVarianceProgress(){
        return samplePopulationVarianceProgressAs(prefix("samplePopulationVarianceOf",SalesChannel.PROGRESS_PROPERTY));
    }

    public SalesChannelRequest samplePopulationVarianceProgressAs(String retName){
        super.samplePopulationVariance(retName, SalesChannel.PROGRESS_PROPERTY);
        return this;
    }
    public SalesChannelRequest<T> groupByRetailGroupWithDetails(){
       return groupByRetailGroupWithDetails(Q.retailGroups().unlimited());
    }

    public SalesChannelRequest<T> groupByRetailGroupWithDetails(RetailGroupRequest subRequest){
       aggregate(SalesChannel.RETAIL_GROUP_PROPERTY, subRequest);
       return this;
    }








    public SalesChannelRequest<T> countDistinctRetailGroup(){
        return countDistinctRetailGroupAs("retail_group_distinct_count");
    }

    public SalesChannelRequest<T> countDistinctRetailGroupAs(String alias){
        super.countDistinctProperty(alias, SalesChannel.RETAIL_GROUP_PROPERTY);
        return this;
    }
    public SalesChannelRequest<T> countDistinctId(){
        return countDistinctIdAs("id_distinct_count");
    }

    public SalesChannelRequest<T> countDistinctIdAs(String alias){
        super.countDistinctProperty(alias, SalesChannel.ID_PROPERTY);
        return this;
    }
    public SalesChannelRequest<T> countDistinctName(){
        return countDistinctNameAs("name_distinct_count");
    }

    public SalesChannelRequest<T> countDistinctNameAs(String alias){
        super.countDistinctProperty(alias, SalesChannel.NAME_PROPERTY);
        return this;
    }
    public SalesChannelRequest<T> countDistinctCode(){
        return countDistinctCodeAs("code_distinct_count");
    }

    public SalesChannelRequest<T> countDistinctCodeAs(String alias){
        super.countDistinctProperty(alias, SalesChannel.CODE_PROPERTY);
        return this;
    }
    public SalesChannelRequest<T> countDistinctColor(){
        return countDistinctColorAs("color_distinct_count");
    }

    public SalesChannelRequest<T> countDistinctColorAs(String alias){
        super.countDistinctProperty(alias, SalesChannel.COLOR_PROPERTY);
        return this;
    }
    public SalesChannelRequest<T> countDistinctDisplayOrder(){
        return countDistinctDisplayOrderAs("display_order_distinct_count");
    }

    public SalesChannelRequest<T> countDistinctDisplayOrderAs(String alias){
        super.countDistinctProperty(alias, SalesChannel.DISPLAY_ORDER_PROPERTY);
        return this;
    }
    public SalesChannelRequest<T> countDistinctProgress(){
        return countDistinctProgressAs("progress_distinct_count");
    }

    public SalesChannelRequest<T> countDistinctProgressAs(String alias){
        super.countDistinctProperty(alias, SalesChannel.PROGRESS_PROPERTY);
        return this;
    }
    public SalesChannelRequest<T> countDistinctVersion(){
        return countDistinctVersionAs("version_distinct_count");
    }

    public SalesChannelRequest<T> countDistinctVersionAs(String alias){
        super.countDistinctProperty(alias, SalesChannel.VERSION_PROPERTY);
        return this;
    }
    public SalesChannelRequest<T> groupBySalesOrdersWithDetails(SalesOrderRequest subRequest){
       aggregate(SalesChannel.SALES_ORDER_LIST_PROPERTY, subRequest);
       return this;
    }

    public SalesChannelRequest<T> groupByRetailGroupWith(RetailGroupRequest subRequest){
       groupBy(SalesChannel.RETAIL_GROUP_PROPERTY, subRequest,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "groupByRetailGroupWith", null, "retail_group"));
       return this;
    }
    public SalesChannelRequest<T> groupByRetailGroup(){
       groupBy(SalesChannel.RETAIL_GROUP_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> groupByRetailGroupAs(String retName){
       groupBy(retName, SalesChannel.RETAIL_GROUP_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> groupByRetailGroupWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesChannel.RETAIL_GROUP_PROPERTY, function);
       return this;
    }

    public SalesChannelRequest<T> groupById(){
       groupBy(SalesChannel.ID_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> groupByIdAs(String retName){
       groupBy(retName, SalesChannel.ID_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> groupByIdWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesChannel.ID_PROPERTY, function);
       return this;
    }

    public SalesChannelRequest<T> groupByName(){
       groupBy(SalesChannel.NAME_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> groupByNameAs(String retName){
       groupBy(retName, SalesChannel.NAME_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> groupByNameWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesChannel.NAME_PROPERTY, function);
       return this;
    }

    public SalesChannelRequest<T> groupByCode(){
       groupBy(SalesChannel.CODE_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> groupByCodeAs(String retName){
       groupBy(retName, SalesChannel.CODE_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> groupByCodeWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesChannel.CODE_PROPERTY, function);
       return this;
    }

    public SalesChannelRequest<T> groupByColor(){
       groupBy(SalesChannel.COLOR_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> groupByColorAs(String retName){
       groupBy(retName, SalesChannel.COLOR_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> groupByColorWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesChannel.COLOR_PROPERTY, function);
       return this;
    }

    public SalesChannelRequest<T> groupByDisplayOrder(){
       groupBy(SalesChannel.DISPLAY_ORDER_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> groupByDisplayOrderAs(String retName){
       groupBy(retName, SalesChannel.DISPLAY_ORDER_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> groupByDisplayOrderWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesChannel.DISPLAY_ORDER_PROPERTY, function);
       return this;
    }

    public SalesChannelRequest<T> groupByProgress(){
       groupBy(SalesChannel.PROGRESS_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> groupByProgressAs(String retName){
       groupBy(retName, SalesChannel.PROGRESS_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> groupByProgressWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesChannel.PROGRESS_PROPERTY, function);
       return this;
    }

    public SalesChannelRequest<T> groupByVersion(){
       groupBy(SalesChannel.VERSION_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> groupByVersionAs(String retName){
       groupBy(retName, SalesChannel.VERSION_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> groupByVersionWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesChannel.VERSION_PROPERTY, function);
       return this;
    }



    public SalesChannelRequest<T> orderByRetailGroupAscending(){
       addOrderByAscending(SalesChannel.RETAIL_GROUP_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> orderByRetailGroupDescending(){
       addOrderByDescending(SalesChannel.RETAIL_GROUP_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> orderByIdAscending(){
       addOrderByAscending(SalesChannel.ID_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> orderByIdDescending(){
       addOrderByDescending(SalesChannel.ID_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> orderByNameAscending(){
       addOrderByAscending(SalesChannel.NAME_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> orderByNameDescending(){
       addOrderByDescending(SalesChannel.NAME_PROPERTY);
       return this;
    }
    public SalesChannelRequest<T> orderByNameAscendingUsingGBK(){
       addOrderByAscendingUsingGBK(SalesChannel.NAME_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> orderByNameDescendingUsingGBK(){
       addOrderByDescendingUsingGBK(SalesChannel.NAME_PROPERTY);
       return this;
    }
    public SalesChannelRequest<T> orderByCodeAscending(){
       addOrderByAscending(SalesChannel.CODE_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> orderByCodeDescending(){
       addOrderByDescending(SalesChannel.CODE_PROPERTY);
       return this;
    }
    public SalesChannelRequest<T> orderByCodeAscendingUsingGBK(){
       addOrderByAscendingUsingGBK(SalesChannel.CODE_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> orderByCodeDescendingUsingGBK(){
       addOrderByDescendingUsingGBK(SalesChannel.CODE_PROPERTY);
       return this;
    }
    public SalesChannelRequest<T> orderByColorAscending(){
       addOrderByAscending(SalesChannel.COLOR_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> orderByColorDescending(){
       addOrderByDescending(SalesChannel.COLOR_PROPERTY);
       return this;
    }
    public SalesChannelRequest<T> orderByColorAscendingUsingGBK(){
       addOrderByAscendingUsingGBK(SalesChannel.COLOR_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> orderByColorDescendingUsingGBK(){
       addOrderByDescendingUsingGBK(SalesChannel.COLOR_PROPERTY);
       return this;
    }
    public SalesChannelRequest<T> orderByDisplayOrderAscending(){
       addOrderByAscending(SalesChannel.DISPLAY_ORDER_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> orderByDisplayOrderDescending(){
       addOrderByDescending(SalesChannel.DISPLAY_ORDER_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> orderByProgressAscending(){
       addOrderByAscending(SalesChannel.PROGRESS_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> orderByProgressDescending(){
       addOrderByDescending(SalesChannel.PROGRESS_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> orderByVersionAscending(){
       addOrderByAscending(SalesChannel.VERSION_PROPERTY);
       return this;
    }

    public SalesChannelRequest<T> orderByVersionDescending(){
       addOrderByDescending(SalesChannel.VERSION_PROPERTY);
       return this;
    }


    public SalesChannelRequest<T> statsFromSalesOrdersAs(String name, SalesOrderRequest subRequest){
       return statsFromSalesOrdersAs(name, subRequest, false);
    }

    public SalesChannelRequest<T> statsFromSalesOrdersAs(String name, SalesOrderRequest subRequest, boolean singleResult){
       addRelationAggregate(name, subRequest, SalesOrder.SALES_CHANNEL_PROPERTY, singleResult,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "statsFromSalesOrdersAs", name, SalesChannel.SALES_ORDER_LIST_PROPERTY));
       return this;
    }

    public SalesChannelRequest<T> statsFromSalesOrders(SalesOrderRequest subRequest){
       return statsFromSalesOrdersAs(REFINEMENTS, subRequest);
    }
    public RetailGroupRequest rollUpToRetailGroup(){
       RetailGroupRequest retailGroup = Q.retailGroups().unlimited();
       this.internalRollUpTo("retail_group", retailGroup,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "rollUpToRetailGroup", null, "retail_group"));
       return retailGroup;
    }








    public SalesChannelRequest<T> countSalesOrders(){
        addRelationCount("Count", Q.salesOrders().unlimited(), SalesOrder.SALES_CHANNEL_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countSalesOrders", null, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public SalesChannelRequest<T> countSalesOrdersAs(String name){
        addRelationCount(name, Q.salesOrders().unlimited(), SalesOrder.SALES_CHANNEL_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countSalesOrdersAs", name, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public SalesChannelRequest<T> countSalesOrdersWith(String name, SalesOrderRequest subRequest){
        addRelationCount(name, subRequest, SalesOrder.SALES_CHANNEL_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countSalesOrdersWith", name, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public SalesChannelRequest<T> minTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("minTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.SALES_CHANNEL_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minTotalMinorOfSalesOrders", null, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public SalesChannelRequest<T> minTotalMinorOfSalesOrdersAs(String name){
        return minTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public SalesChannelRequest<T> minTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.SALES_CHANNEL_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minTotalMinorOfSalesOrdersAs", name, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public SalesChannelRequest<T> maxTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("maxTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.SALES_CHANNEL_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxTotalMinorOfSalesOrders", null, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public SalesChannelRequest<T> maxTotalMinorOfSalesOrdersAs(String name){
        return maxTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public SalesChannelRequest<T> maxTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.SALES_CHANNEL_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxTotalMinorOfSalesOrdersAs", name, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public SalesChannelRequest<T> sumTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("sumTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.SALES_CHANNEL_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumTotalMinorOfSalesOrders", null, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public SalesChannelRequest<T> sumTotalMinorOfSalesOrdersAs(String name){
        return sumTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public SalesChannelRequest<T> sumTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.SALES_CHANNEL_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumTotalMinorOfSalesOrdersAs", name, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public SalesChannelRequest<T> avgTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("avgTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.SALES_CHANNEL_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgTotalMinorOfSalesOrders", null, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public SalesChannelRequest<T> avgTotalMinorOfSalesOrdersAs(String name){
        return avgTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public SalesChannelRequest<T> avgTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.SALES_CHANNEL_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgTotalMinorOfSalesOrdersAs", name, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public SalesChannelRequest<T> standardDeviationTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("stdDevTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.SALES_CHANNEL_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationTotalMinorOfSalesOrders", null, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public SalesChannelRequest<T> standardDeviationTotalMinorOfSalesOrdersAs(String name){
        return standardDeviationTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public SalesChannelRequest<T> standardDeviationTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.SALES_CHANNEL_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationTotalMinorOfSalesOrdersAs", name, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public SalesChannelRequest<T> squareRootOfPopulationStandardDeviationTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("stdDevPopTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.SALES_CHANNEL_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationTotalMinorOfSalesOrders", null, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public SalesChannelRequest<T> squareRootOfPopulationStandardDeviationTotalMinorOfSalesOrdersAs(String name){
        return squareRootOfPopulationStandardDeviationTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public SalesChannelRequest<T> squareRootOfPopulationStandardDeviationTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.SALES_CHANNEL_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationTotalMinorOfSalesOrdersAs", name, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public SalesChannelRequest<T> sampleVarianceTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("varSampTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.SALES_CHANNEL_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceTotalMinorOfSalesOrders", null, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public SalesChannelRequest<T> sampleVarianceTotalMinorOfSalesOrdersAs(String name){
        return sampleVarianceTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public SalesChannelRequest<T> sampleVarianceTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.SALES_CHANNEL_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceTotalMinorOfSalesOrdersAs", name, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public SalesChannelRequest<T> samplePopulationVarianceTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("varPopTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.SALES_CHANNEL_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceTotalMinorOfSalesOrders", null, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public SalesChannelRequest<T> samplePopulationVarianceTotalMinorOfSalesOrdersAs(String name){
        return samplePopulationVarianceTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public SalesChannelRequest<T> samplePopulationVarianceTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.SALES_CHANNEL_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceTotalMinorOfSalesOrdersAs", name, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public SalesChannelRequest<T> minCostMinorOfSalesOrders(){
        addRelationScalarAggregate("minCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.SALES_CHANNEL_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minCostMinorOfSalesOrders", null, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public SalesChannelRequest<T> minCostMinorOfSalesOrdersAs(String name){
        return minCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public SalesChannelRequest<T> minCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.SALES_CHANNEL_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minCostMinorOfSalesOrdersAs", name, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public SalesChannelRequest<T> maxCostMinorOfSalesOrders(){
        addRelationScalarAggregate("maxCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.SALES_CHANNEL_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxCostMinorOfSalesOrders", null, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public SalesChannelRequest<T> maxCostMinorOfSalesOrdersAs(String name){
        return maxCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public SalesChannelRequest<T> maxCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.SALES_CHANNEL_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxCostMinorOfSalesOrdersAs", name, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public SalesChannelRequest<T> sumCostMinorOfSalesOrders(){
        addRelationScalarAggregate("sumCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.SALES_CHANNEL_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumCostMinorOfSalesOrders", null, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public SalesChannelRequest<T> sumCostMinorOfSalesOrdersAs(String name){
        return sumCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public SalesChannelRequest<T> sumCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.SALES_CHANNEL_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumCostMinorOfSalesOrdersAs", name, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public SalesChannelRequest<T> avgCostMinorOfSalesOrders(){
        addRelationScalarAggregate("avgCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.SALES_CHANNEL_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgCostMinorOfSalesOrders", null, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public SalesChannelRequest<T> avgCostMinorOfSalesOrdersAs(String name){
        return avgCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public SalesChannelRequest<T> avgCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.SALES_CHANNEL_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgCostMinorOfSalesOrdersAs", name, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public SalesChannelRequest<T> standardDeviationCostMinorOfSalesOrders(){
        addRelationScalarAggregate("stdDevCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.SALES_CHANNEL_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationCostMinorOfSalesOrders", null, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public SalesChannelRequest<T> standardDeviationCostMinorOfSalesOrdersAs(String name){
        return standardDeviationCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public SalesChannelRequest<T> standardDeviationCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.SALES_CHANNEL_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationCostMinorOfSalesOrdersAs", name, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public SalesChannelRequest<T> squareRootOfPopulationStandardDeviationCostMinorOfSalesOrders(){
        addRelationScalarAggregate("stdDevPopCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.SALES_CHANNEL_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationCostMinorOfSalesOrders", null, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public SalesChannelRequest<T> squareRootOfPopulationStandardDeviationCostMinorOfSalesOrdersAs(String name){
        return squareRootOfPopulationStandardDeviationCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public SalesChannelRequest<T> squareRootOfPopulationStandardDeviationCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.SALES_CHANNEL_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationCostMinorOfSalesOrdersAs", name, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public SalesChannelRequest<T> sampleVarianceCostMinorOfSalesOrders(){
        addRelationScalarAggregate("varSampCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.SALES_CHANNEL_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceCostMinorOfSalesOrders", null, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public SalesChannelRequest<T> sampleVarianceCostMinorOfSalesOrdersAs(String name){
        return sampleVarianceCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public SalesChannelRequest<T> sampleVarianceCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.SALES_CHANNEL_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceCostMinorOfSalesOrdersAs", name, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public SalesChannelRequest<T> samplePopulationVarianceCostMinorOfSalesOrders(){
        addRelationScalarAggregate("varPopCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.SALES_CHANNEL_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceCostMinorOfSalesOrders", null, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public SalesChannelRequest<T> samplePopulationVarianceCostMinorOfSalesOrdersAs(String name){
        return samplePopulationVarianceCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public SalesChannelRequest<T> samplePopulationVarianceCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.SALES_CHANNEL_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceCostMinorOfSalesOrdersAs", name, SalesChannel.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

   public SalesChannelRequest<T> facetByRetailGroupAs(String facetName, RetailGroupRequest retailGroup){
       return facetByRetailGroupAs(facetName, retailGroup, true);
   }

   public SalesChannelRequest<T> facetByRetailGroupAs(String facetName, RetailGroupRequest retailGroup, boolean includeAllFacets){
       addFacet(facetName, SalesChannel.RETAIL_GROUP_PROPERTY, retailGroup, includeAllFacets,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.FACET, "facetByRetailGroupAs", facetName, SalesChannel.RETAIL_GROUP_PROPERTY));
       return this;
   }


    /**
     * get topN records
     * @param topN  records number
     */
    public SalesChannelRequest<T> top(int topN) {
        super.top(topN);
        return this;
    }

    /** Cross-runtime bounded-query alias. */
    public SalesChannelRequest<T> limit(int limit) {
        return top(limit);
    }

    /**
     * get records from offset(inclusive) to offset+size(exclusive)
     * @param offset record offset
     * @param size records number
     */
    public SalesChannelRequest<T> offset(int offset, int size) {
        super.offset(offset, size);
        return this;
    }

    /**
     * retrieve all records
     */
    public SalesChannelRequest<T> unlimited() {
        super.unlimited();
        return this;
    }

    /**
     * get records of one page
     * @param pageNumber page number(1-based)
     * @param pageSize page size
     */
    public SalesChannelRequest<T> page(int pageNumber, int pageSize) {
        int offset = (pageNumber - 1) * pageSize;
        return offset(offset, pageSize);
   }

    /**
     * get records of one page, default page size is 10
     * @param pageNumber page number(1-based)
     */
    public SalesChannelRequest<T> page(int pageNumber) {
        return page(pageNumber, 10);
   }
}