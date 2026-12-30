
package com.example.retailinsightservice.retailstore;

import com.example.retailinsightservice.Q;
import com.example.retailinsightservice.salesorder.SalesOrder;
import com.example.retailinsightservice.salesorder.SalesOrderRequest;
import com.example.retailinsightservice.salesregion.SalesRegion;
import com.example.retailinsightservice.salesregion.SalesRegionRequest;
import io.teaql.core.AggrFunction;
import io.teaql.core.BaseRequest;
import io.teaql.core.PropertyReference;
import io.teaql.core.SearchCriteria;
import io.teaql.core.SubQuerySearchCriteria;
import io.teaql.core.criteria.Operator;
import io.teaql.core.criteria.TwoOperatorCriteria;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Objects;

public class RetailStoreRequest<T extends RetailStore> extends BaseRequest<T> {

    /**
     * @deprecated AI agents and business code must use the generated Q facade
     *             instead of constructing request builders directly.
     */
    @Deprecated
    @SuppressWarnings("unchecked")
    public RetailStoreRequest(Class<T> returnType){
        this(returnType, () -> (T) new RetailStore());
    }

    protected RetailStoreRequest(Class<T> returnType, java.util.function.Supplier<? extends T> factory){
        super(returnType, factory);
        selectId();
        selectVersion();
    }

    public RetailStoreRequest<T> comment(String comment){
         super.internalComment(comment);
         return this;
    }

    /** Independent query graph; ordinary roll-up handles remain live. */
    @Override
    @SuppressWarnings("unchecked")
    public RetailStoreRequest<T> copy(){
        return (RetailStoreRequest<T>) super.copy();
    }

    @Override
    @SuppressWarnings("unchecked")
    protected io.teaql.core.BaseRequest<T> internalCopyTarget(){
        return new RetailStoreRequest<>((Class<T>) returnType(), this::internalNewEntity);
    }

    // purpose() 继承自 BaseRequest，返回 ExecutableRequest（终结方法）

    public RetailStoreRequest<T> returnType(Class<? extends T> returnType){
        super.setReturnType(returnType);
        return this;
    }

    public RetailStoreRequest<T> enableAggregationCache(long cacheExpiredMillis){
        super.enableAggregationCache();
        super.aggregateCacheTime(cacheExpiredMillis);
        return this;
    }

    public RetailStoreRequest<T> enableAggregationCache(){
        return enableAggregationCache(0l);
    }


    public RetailStoreRequest<T> propagateAggregationCache(long cacheExpiredMillis){
        super.propagateAggregationCache(cacheExpiredMillis);
        return this;
    }

    /**
     * Accept best-effort stateful seek optimization for browsing consecutive pages.
     * Do not use this for business processing that must visit every row exactly once.
     */
    public RetailStoreRequest<T> optimizeForContinuousPageFetch(){
        super.optimizeForContinuousPageFetch();
        return this;
    }

    public RetailStoreRequest<T> optimizeForContinuousPageFetch(String namespace, int ttlSeconds){
        super.optimizeForContinuousPageFetch(namespace, ttlSeconds);
        return this;
    }

    public RetailStoreRequest<T> optimizePaginationWithIdSet(){
        super.optimizePaginationWithIdSet();
        return this;
    }

    public RetailStoreRequest<T> optimizePaginationWithIdSet(
            String namespace, int ttlSeconds, int maxIds){
        super.optimizePaginationWithIdSet(namespace, ttlSeconds, maxIds);
        return this;
    }

    public RetailStoreRequest<T> topNProbeParentThreshold(int threshold){
        super.topNProbeParentThreshold(threshold);
        return this;
    }

    public RetailStoreRequest<T> appendSearchCriteria(SearchCriteria searchCriteria){
        return (RetailStoreRequest<T>)super.appendSearchCriteria(searchCriteria);
    }

    public RetailStoreRequest<T> filter(String property1, Operator operator, String property2){
        return appendSearchCriteria(new TwoOperatorCriteria(operator, new PropertyReference(property1), new PropertyReference(property2)));
    }


    public RetailStoreRequest<T> matchingAnyOf(RetailStoreRequest retailStore){
        super.internalMatchAny(retailStore);
        return this;
    }

    public RetailStoreRequest<T> matchingIdsOf(RetailStoreRequest<?> request){
        Objects.requireNonNull(request, "matching request");
        return appendSearchCriteria(new SubQuerySearchCriteria(
                RetailStore.ID_PROPERTY, request, RetailStore.ID_PROPERTY));
    }

    public RetailStoreRequest<T> enhanceChildrenIfNeeded(){
        return this;
    }

    public RetailStoreRequest<T> withDeletedRows(){
        super.withDeletedRows();
        return this;
    }

    public RetailStoreRequest<T> deletedRowsOnly(){
        super.deletedRowsOnly();
        return this;
    }

    public RetailStoreRequest<T> selectSelf(){
        super.selectSelf();
        return selectId().selectSalesRegionIdOnly().selectStoreCode().selectName().selectFloorSqm().selectCreateTime().selectUpdateTime().selectVersion();
    }

    public RetailStoreRequest<T> selectSelfFields(){
        return selectSelf();
    }

    public RetailStoreRequest<T> selectSelfWithoutParent(){
        selectId();
        selectVersion();
        selectProperty(RetailStore.ID_PROPERTY);
        selectProperty(RetailStore.SALES_REGION_PROPERTY);
        selectProperty(RetailStore.STORE_CODE_PROPERTY);
        selectProperty(RetailStore.NAME_PROPERTY);
        selectProperty(RetailStore.FLOOR_SQM_PROPERTY);
        selectProperty(RetailStore.CREATE_TIME_PROPERTY);
        selectProperty(RetailStore.UPDATE_TIME_PROPERTY);
        selectProperty(RetailStore.VERSION_PROPERTY);
        return this;
    }

    public RetailStoreRequest<T> selectAll(){
        super.selectAll();
        return selectId().selectSalesRegion().selectStoreCode().selectName().selectFloorSqm().selectCreateTime().selectUpdateTime().selectVersion();
    }

    public RetailStoreRequest<T> selectChildren(){
        super.selectAny();
        selectSalesOrderList();
        return selectId().selectSalesRegion().selectStoreCode().selectName().selectFloorSqm().selectCreateTime().selectUpdateTime().selectVersion();
    }


    public RetailStoreRequest<T> selectId(){
       selectProperty(RetailStore.ID_PROPERTY);
       return this;
    }

    /**
     * fill the id with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  id) to fetch id property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public RetailStoreRequest<T> unselectId(){
       unselectProperty(RetailStore.ID_PROPERTY);
       return this;
    }
    public RetailStoreRequest<T> selectSalesRegionIdOnly(){
       selectProperty(RetailStore.SALES_REGION_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> selectSalesRegion(){
        return selectSalesRegionWith(Q.salesRegions().unlimited().selectSelf());
    }

    public RetailStoreRequest<T> selectSalesRegionWith(SalesRegionRequest salesRegion){
       selectProperty(RetailStore.SALES_REGION_PROPERTY);
       enhanceRelation(RetailStore.SALES_REGION_PROPERTY, salesRegion,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectSalesRegionWith", null, RetailStore.SALES_REGION_PROPERTY));
       return this;
    }

    public RetailStoreRequest<T> unselectSalesRegion(){
       unselectProperty(RetailStore.SALES_REGION_PROPERTY);
       return this;
    }
    public RetailStoreRequest<T> selectStoreCode(){
       selectProperty(RetailStore.STORE_CODE_PROPERTY);
       return this;
    }

    /**
     * fill the storeCode with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  storeCode) to fetch storeCode property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public RetailStoreRequest<T> unselectStoreCode(){
       unselectProperty(RetailStore.STORE_CODE_PROPERTY);
       return this;
    }
    public RetailStoreRequest<T> selectName(){
       selectProperty(RetailStore.NAME_PROPERTY);
       return this;
    }

    /**
     * fill the name with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  name) to fetch name property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public RetailStoreRequest<T> unselectName(){
       unselectProperty(RetailStore.NAME_PROPERTY);
       return this;
    }
    public RetailStoreRequest<T> selectFloorSqm(){
       selectProperty(RetailStore.FLOOR_SQM_PROPERTY);
       return this;
    }

    /**
     * fill the floorSqm with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  floorSqm) to fetch floorSqm property.
     * @param rawSqlSegment  customized rawSqlSegment
     */


    /**
     * fill the floorSqm with customized aggrFunction, TEAQL uses ({aggrFunction}(floorSqm) AS floorSqm to fetch floorSqm property.
     * @param aggrFunction  aggrFunction
     */
    public RetailStoreRequest<T> selectFloorSqm(AggrFunction aggrFunction){
       selectProperty(RetailStore.FLOOR_SQM_PROPERTY, aggrFunction);
       return this;
    }


    public RetailStoreRequest<T> unselectFloorSqm(){
       unselectProperty(RetailStore.FLOOR_SQM_PROPERTY);
       return this;
    }
    public RetailStoreRequest<T> selectCreateTime(){
       selectProperty(RetailStore.CREATE_TIME_PROPERTY);
       return this;
    }

    /**
     * fill the createTime with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  createTime) to fetch createTime property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public RetailStoreRequest<T> unselectCreateTime(){
       unselectProperty(RetailStore.CREATE_TIME_PROPERTY);
       return this;
    }
    public RetailStoreRequest<T> selectUpdateTime(){
       selectProperty(RetailStore.UPDATE_TIME_PROPERTY);
       return this;
    }

    /**
     * fill the updateTime with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  updateTime) to fetch updateTime property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public RetailStoreRequest<T> unselectUpdateTime(){
       unselectProperty(RetailStore.UPDATE_TIME_PROPERTY);
       return this;
    }
    public RetailStoreRequest<T> selectVersion(){
       selectProperty(RetailStore.VERSION_PROPERTY);
       return this;
    }

    /**
     * fill the version with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  version) to fetch version property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public RetailStoreRequest<T> unselectVersion(){
       unselectProperty(RetailStore.VERSION_PROPERTY);
       return this;
    }
    public RetailStoreRequest<T> selectSalesOrderList(){
       return selectSalesOrderListWith(Q.salesOrders().selectSelf());
    }

    public RetailStoreRequest<T> selectSalesOrderListWith(SalesOrderRequest salesOrderList){
       enhanceRelation(RetailStore.SALES_ORDER_LIST_PROPERTY, salesOrderList,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectSalesOrderListWith", null, RetailStore.SALES_ORDER_LIST_PROPERTY));
       return this;
    }

    public RetailStoreRequest<T> withId(Operator operator, Object... values){
       return appendSearchCriteria(createIdCriteria(operator, values));
    }

    public SearchCriteria createIdCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(RetailStore.ID_PROPERTY, operator, values);
    }

    public RetailStoreRequest<T> withIdIsNot(Long id){
       return withId(Operator.NOT_EQUAL, id);
    }

    public RetailStoreRequest<T> withIdIn(Long... id){
       return withId(Operator.IN, (Object[])id);
    }

    public RetailStoreRequest<T> withIdNotIn(Long... id){
       return withId(Operator.NOT_IN, (Object[])id);
    }
    public RetailStoreRequest<T> withIdIs(Long id){
       return withId(Operator.EQUAL, id);
    }



    public RetailStoreRequest<T> filterBySalesRegion(SalesRegion... salesRegion){
      if (salesRegion == null || salesRegion.length == 0) {
        throw new IllegalArgumentException("filterBySalesRegion parameter salesRegion cannot be empty");
      }
      return appendSearchCriteria(createSalesRegionCriteria(Operator.EQUAL, (Object[])salesRegion));
    }

    public RetailStoreRequest<T> withSalesRegion(Operator operator, Object... values){
       return appendSearchCriteria(createSalesRegionCriteria(operator, values));
    }

    public RetailStoreRequest<T> withSalesRegionIsUnknown(){
       return withSalesRegion(Operator.IS_NULL);
    }

    public RetailStoreRequest<T> withSalesRegionIsKnown(){
       return withSalesRegion(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createSalesRegionCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(RetailStore.SALES_REGION_PROPERTY, operator, values);
    }

    public RetailStoreRequest<T> filterBySalesRegion(Long salesRegion){
      if(salesRegion == null){
         return this;
      }
      return withSalesRegion(Operator.EQUAL, salesRegion);
    }
    public RetailStoreRequest<T> withSalesRegionMatching(SalesRegionRequest salesRegion){
       return appendSearchCriteria(new SubQuerySearchCriteria(RetailStore.SALES_REGION_PROPERTY, salesRegion, SalesRegion.ID_PROPERTY));
    }

    public RetailStoreRequest<T> withoutSalesRegionMatching(SalesRegionRequest salesRegion){
       return appendSearchCriteria(SearchCriteria.not(
           new SubQuerySearchCriteria(RetailStore.SALES_REGION_PROPERTY, salesRegion, SalesRegion.ID_PROPERTY)));
    }

    public RetailStoreRequest<T> filterByStoreCode(String... storeCode){
      if (storeCode == null || storeCode.length == 0) {
        throw new IllegalArgumentException("filterByStoreCode parameter storeCode cannot be empty");
      }
      return appendSearchCriteria(createStoreCodeCriteria(Operator.EQUAL, (Object[])storeCode));
    }

    public RetailStoreRequest<T> withStoreCode(Operator operator, Object... values){
       return appendSearchCriteria(createStoreCodeCriteria(operator, values));
    }

    public RetailStoreRequest<T> withStoreCodeIsUnknown(){
       return withStoreCode(Operator.IS_NULL);
    }

    public RetailStoreRequest<T> withStoreCodeIsKnown(){
       return withStoreCode(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createStoreCodeCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(RetailStore.STORE_CODE_PROPERTY, operator, values);
    }

    public RetailStoreRequest<T> withStoreCodeIsNot(String storeCode){
       return withStoreCode(Operator.NOT_EQUAL, storeCode);
    }

    public RetailStoreRequest<T> withStoreCodeIn(String... storeCode){
       return withStoreCode(Operator.IN, (Object[])storeCode);
    }

    public RetailStoreRequest<T> withStoreCodeNotIn(String... storeCode){
       return withStoreCode(Operator.NOT_IN, (Object[])storeCode);
    }
    public RetailStoreRequest<T> withStoreCodeGreaterThan(String storeCode){
       return withStoreCode(Operator.GREATER_THAN, storeCode);
    }

    public RetailStoreRequest<T> withStoreCodeGreaterThanOrEqualTo(String storeCode){
       return withStoreCode(Operator.GREATER_THAN_OR_EQUAL, storeCode);
    }

    public RetailStoreRequest<T> withStoreCodeLessThan(String storeCode){
       return withStoreCode(Operator.LESS_THAN, storeCode);
    }

    public RetailStoreRequest<T> withStoreCodeLessThanOrEqualTo(String storeCode){
       return withStoreCode(Operator.LESS_THAN_OR_EQUAL, storeCode);
    }

    public RetailStoreRequest<T> withStoreCodeBetween(String startOfStoreCode, String endOfStoreCode){
       return withStoreCode(Operator.BETWEEN, startOfStoreCode, endOfStoreCode);
    }
    public RetailStoreRequest<T> withStoreCodeStartingWith(String storeCode){
       return withStoreCode(Operator.BEGIN_WITH, storeCode);
    }
    public RetailStoreRequest<T> withStoreCodeContaining(String storeCode){
       return withStoreCode(Operator.CONTAIN, storeCode);
    }

    public RetailStoreRequest<T> withStoreCodeNotContaining(String storeCode){
       return withStoreCode(Operator.NOT_CONTAIN, storeCode);
    }

    public RetailStoreRequest<T> withStoreCodeNotStartingWith(String storeCode){
       return withStoreCode(Operator.NOT_BEGIN_WITH, storeCode);
    }

    public RetailStoreRequest<T> withStoreCodeEndingWith(String storeCode){
       return withStoreCode(Operator.END_WITH, storeCode);
    }

    public RetailStoreRequest<T> withStoreCodeNotEndingWith(String storeCode){
       return withStoreCode(Operator.NOT_END_WITH, storeCode);
    }

    public RetailStoreRequest<T> withStoreCodeIs(String storeCode){
       return withStoreCode(Operator.EQUAL, storeCode);
    }

    public RetailStoreRequest<T> withStoreCodeSoundingLike(String storeCode){
       return withStoreCode(Operator.SOUNDS_LIKE, storeCode);
    }



    public RetailStoreRequest<T> filterByName(String... name){
      if (name == null || name.length == 0) {
        throw new IllegalArgumentException("filterByName parameter name cannot be empty");
      }
      return appendSearchCriteria(createNameCriteria(Operator.EQUAL, (Object[])name));
    }

    public RetailStoreRequest<T> withName(Operator operator, Object... values){
       return appendSearchCriteria(createNameCriteria(operator, values));
    }

    public RetailStoreRequest<T> withNameIsUnknown(){
       return withName(Operator.IS_NULL);
    }

    public RetailStoreRequest<T> withNameIsKnown(){
       return withName(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createNameCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(RetailStore.NAME_PROPERTY, operator, values);
    }

    public RetailStoreRequest<T> withNameIsNot(String name){
       return withName(Operator.NOT_EQUAL, name);
    }

    public RetailStoreRequest<T> withNameIn(String... name){
       return withName(Operator.IN, (Object[])name);
    }

    public RetailStoreRequest<T> withNameNotIn(String... name){
       return withName(Operator.NOT_IN, (Object[])name);
    }
    public RetailStoreRequest<T> withNameGreaterThan(String name){
       return withName(Operator.GREATER_THAN, name);
    }

    public RetailStoreRequest<T> withNameGreaterThanOrEqualTo(String name){
       return withName(Operator.GREATER_THAN_OR_EQUAL, name);
    }

    public RetailStoreRequest<T> withNameLessThan(String name){
       return withName(Operator.LESS_THAN, name);
    }

    public RetailStoreRequest<T> withNameLessThanOrEqualTo(String name){
       return withName(Operator.LESS_THAN_OR_EQUAL, name);
    }

    public RetailStoreRequest<T> withNameBetween(String startOfName, String endOfName){
       return withName(Operator.BETWEEN, startOfName, endOfName);
    }
    public RetailStoreRequest<T> withNameStartingWith(String name){
       return withName(Operator.BEGIN_WITH, name);
    }
    public RetailStoreRequest<T> withNameContaining(String name){
       return withName(Operator.CONTAIN, name);
    }

    public RetailStoreRequest<T> withNameNotContaining(String name){
       return withName(Operator.NOT_CONTAIN, name);
    }

    public RetailStoreRequest<T> withNameNotStartingWith(String name){
       return withName(Operator.NOT_BEGIN_WITH, name);
    }

    public RetailStoreRequest<T> withNameEndingWith(String name){
       return withName(Operator.END_WITH, name);
    }

    public RetailStoreRequest<T> withNameNotEndingWith(String name){
       return withName(Operator.NOT_END_WITH, name);
    }

    public RetailStoreRequest<T> withNameIs(String name){
       return withName(Operator.EQUAL, name);
    }

    public RetailStoreRequest<T> withNameSoundingLike(String name){
       return withName(Operator.SOUNDS_LIKE, name);
    }



    public RetailStoreRequest<T> filterByFloorSqm(Integer... floorSqm){
      if (floorSqm == null || floorSqm.length == 0) {
        throw new IllegalArgumentException("filterByFloorSqm parameter floorSqm cannot be empty");
      }
      return appendSearchCriteria(createFloorSqmCriteria(Operator.EQUAL, (Object[])floorSqm));
    }

    public RetailStoreRequest<T> withFloorSqm(Operator operator, Object... values){
       return appendSearchCriteria(createFloorSqmCriteria(operator, values));
    }

    public RetailStoreRequest<T> withFloorSqmIsUnknown(){
       return withFloorSqm(Operator.IS_NULL);
    }

    public RetailStoreRequest<T> withFloorSqmIsKnown(){
       return withFloorSqm(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createFloorSqmCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(RetailStore.FLOOR_SQM_PROPERTY, operator, values);
    }

    public RetailStoreRequest<T> withFloorSqmIs(Integer floorSqm){
       return withFloorSqm(Operator.EQUAL, floorSqm);
    }

    public RetailStoreRequest<T> withFloorSqmIsNot(Integer floorSqm){
       return withFloorSqm(Operator.NOT_EQUAL, floorSqm);
    }

    public RetailStoreRequest<T> withFloorSqmIn(Integer... floorSqm){
       return withFloorSqm(Operator.IN, (Object[])floorSqm);
    }

    public RetailStoreRequest<T> withFloorSqmNotIn(Integer... floorSqm){
       return withFloorSqm(Operator.NOT_IN, (Object[])floorSqm);
    }
    public RetailStoreRequest<T> withFloorSqmGreaterThan(Integer floorSqm){
       return withFloorSqm(Operator.GREATER_THAN, floorSqm);
    }

    public RetailStoreRequest<T> withFloorSqmGreaterThanOrEqualTo(Integer floorSqm){
       return withFloorSqm(Operator.GREATER_THAN_OR_EQUAL, floorSqm);
    }

    public RetailStoreRequest<T> withFloorSqmLessThan(Integer floorSqm){
       return withFloorSqm(Operator.LESS_THAN, floorSqm);
    }

    public RetailStoreRequest<T> withFloorSqmLessThanOrEqualTo(Integer floorSqm){
       return withFloorSqm(Operator.LESS_THAN_OR_EQUAL, floorSqm);
    }

    public RetailStoreRequest<T> withFloorSqmBetween(Integer startOfFloorSqm, Integer endOfFloorSqm){
       return withFloorSqm(Operator.BETWEEN, startOfFloorSqm, endOfFloorSqm);
    }



    public RetailStoreRequest<T> filterByCreateTime(LocalDateTime... createTime){
      if (createTime == null || createTime.length == 0) {
        throw new IllegalArgumentException("filterByCreateTime parameter createTime cannot be empty");
      }
      return appendSearchCriteria(createCreateTimeCriteria(Operator.EQUAL, (Object[])createTime));
    }

    public RetailStoreRequest<T> withCreateTime(Operator operator, Object... values){
       return appendSearchCriteria(createCreateTimeCriteria(operator, values));
    }

    public RetailStoreRequest<T> withCreateTimeIsUnknown(){
       return withCreateTime(Operator.IS_NULL);
    }

    public RetailStoreRequest<T> withCreateTimeIsKnown(){
       return withCreateTime(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createCreateTimeCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(RetailStore.CREATE_TIME_PROPERTY, operator, values);
    }

    public RetailStoreRequest<T> withCreateTimeIs(LocalDateTime createTime){
       return withCreateTime(Operator.EQUAL, createTime);
    }

    public RetailStoreRequest<T> withCreateTimeIsNot(LocalDateTime createTime){
       return withCreateTime(Operator.NOT_EQUAL, createTime);
    }

    public RetailStoreRequest<T> withCreateTimeIn(LocalDateTime... createTime){
       return withCreateTime(Operator.IN, (Object[])createTime);
    }

    public RetailStoreRequest<T> withCreateTimeNotIn(LocalDateTime... createTime){
       return withCreateTime(Operator.NOT_IN, (Object[])createTime);
    }
    public RetailStoreRequest<T> withCreateTimeGreaterThan(LocalDateTime createTime){
       return withCreateTime(Operator.GREATER_THAN, createTime);
    }

    public RetailStoreRequest<T> withCreateTimeGreaterThanOrEqualTo(LocalDateTime createTime){
       return withCreateTime(Operator.GREATER_THAN_OR_EQUAL, createTime);
    }

    public RetailStoreRequest<T> withCreateTimeLessThan(LocalDateTime createTime){
       return withCreateTime(Operator.LESS_THAN, createTime);
    }

    public RetailStoreRequest<T> withCreateTimeLessThanOrEqualTo(LocalDateTime createTime){
       return withCreateTime(Operator.LESS_THAN_OR_EQUAL, createTime);
    }

    public RetailStoreRequest<T> withCreateTimeBetween(LocalDateTime startOfCreateTime, LocalDateTime endOfCreateTime){
       return withCreateTime(Operator.BETWEEN, startOfCreateTime, endOfCreateTime);
    }
    public RetailStoreRequest<T> withCreateTimeBefore(LocalDateTime createTime){
       return withCreateTime(Operator.LESS_THAN, createTime);
    }

    public RetailStoreRequest<T> withCreateTimeBefore(Date createTime){
       return withCreateTime(Operator.LESS_THAN, createTime);
    }

    public RetailStoreRequest<T> withCreateTimeAfter(LocalDateTime createTime){
       return withCreateTime(Operator.GREATER_THAN, createTime);
    }

    public RetailStoreRequest<T> withCreateTimeAfter(Date createTime){
       return withCreateTime(Operator.GREATER_THAN, createTime);
    }

    public RetailStoreRequest<T> withCreateTimeBetween(Date startOfCreateTime, Date endOfCreateTime){
       return withCreateTime(Operator.BETWEEN, startOfCreateTime, endOfCreateTime);
    }




    public RetailStoreRequest<T> filterByUpdateTime(LocalDateTime... updateTime){
      if (updateTime == null || updateTime.length == 0) {
        throw new IllegalArgumentException("filterByUpdateTime parameter updateTime cannot be empty");
      }
      return appendSearchCriteria(createUpdateTimeCriteria(Operator.EQUAL, (Object[])updateTime));
    }

    public RetailStoreRequest<T> withUpdateTime(Operator operator, Object... values){
       return appendSearchCriteria(createUpdateTimeCriteria(operator, values));
    }

    public RetailStoreRequest<T> withUpdateTimeIsUnknown(){
       return withUpdateTime(Operator.IS_NULL);
    }

    public RetailStoreRequest<T> withUpdateTimeIsKnown(){
       return withUpdateTime(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createUpdateTimeCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(RetailStore.UPDATE_TIME_PROPERTY, operator, values);
    }

    public RetailStoreRequest<T> withUpdateTimeIs(LocalDateTime updateTime){
       return withUpdateTime(Operator.EQUAL, updateTime);
    }

    public RetailStoreRequest<T> withUpdateTimeIsNot(LocalDateTime updateTime){
       return withUpdateTime(Operator.NOT_EQUAL, updateTime);
    }

    public RetailStoreRequest<T> withUpdateTimeIn(LocalDateTime... updateTime){
       return withUpdateTime(Operator.IN, (Object[])updateTime);
    }

    public RetailStoreRequest<T> withUpdateTimeNotIn(LocalDateTime... updateTime){
       return withUpdateTime(Operator.NOT_IN, (Object[])updateTime);
    }
    public RetailStoreRequest<T> withUpdateTimeGreaterThan(LocalDateTime updateTime){
       return withUpdateTime(Operator.GREATER_THAN, updateTime);
    }

    public RetailStoreRequest<T> withUpdateTimeGreaterThanOrEqualTo(LocalDateTime updateTime){
       return withUpdateTime(Operator.GREATER_THAN_OR_EQUAL, updateTime);
    }

    public RetailStoreRequest<T> withUpdateTimeLessThan(LocalDateTime updateTime){
       return withUpdateTime(Operator.LESS_THAN, updateTime);
    }

    public RetailStoreRequest<T> withUpdateTimeLessThanOrEqualTo(LocalDateTime updateTime){
       return withUpdateTime(Operator.LESS_THAN_OR_EQUAL, updateTime);
    }

    public RetailStoreRequest<T> withUpdateTimeBetween(LocalDateTime startOfUpdateTime, LocalDateTime endOfUpdateTime){
       return withUpdateTime(Operator.BETWEEN, startOfUpdateTime, endOfUpdateTime);
    }
    public RetailStoreRequest<T> withUpdateTimeBefore(LocalDateTime updateTime){
       return withUpdateTime(Operator.LESS_THAN, updateTime);
    }

    public RetailStoreRequest<T> withUpdateTimeBefore(Date updateTime){
       return withUpdateTime(Operator.LESS_THAN, updateTime);
    }

    public RetailStoreRequest<T> withUpdateTimeAfter(LocalDateTime updateTime){
       return withUpdateTime(Operator.GREATER_THAN, updateTime);
    }

    public RetailStoreRequest<T> withUpdateTimeAfter(Date updateTime){
       return withUpdateTime(Operator.GREATER_THAN, updateTime);
    }

    public RetailStoreRequest<T> withUpdateTimeBetween(Date startOfUpdateTime, Date endOfUpdateTime){
       return withUpdateTime(Operator.BETWEEN, startOfUpdateTime, endOfUpdateTime);
    }




    public RetailStoreRequest<T> filterByVersion(Long... version){
      if (version == null || version.length == 0) {
        throw new IllegalArgumentException("filterByVersion parameter version cannot be empty");
      }
      return appendSearchCriteria(createVersionCriteria(Operator.EQUAL, (Object[])version));
    }

    public RetailStoreRequest<T> withVersion(Operator operator, Object... values){
       return appendSearchCriteria(createVersionCriteria(operator, values));
    }

    public RetailStoreRequest<T> withVersionIsUnknown(){
       return withVersion(Operator.IS_NULL);
    }

    public RetailStoreRequest<T> withVersionIsKnown(){
       return withVersion(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createVersionCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(RetailStore.VERSION_PROPERTY, operator, values);
    }

    public RetailStoreRequest<T> withVersionIs(Long version){
       return withVersion(Operator.EQUAL, version);
    }

    public RetailStoreRequest<T> withVersionIsNot(Long version){
       return withVersion(Operator.NOT_EQUAL, version);
    }

    public RetailStoreRequest<T> withVersionIn(Long... version){
       return withVersion(Operator.IN, (Object[])version);
    }

    public RetailStoreRequest<T> withVersionNotIn(Long... version){
       return withVersion(Operator.NOT_IN, (Object[])version);
    }
    public RetailStoreRequest<T> withVersionGreaterThan(Long version){
       return withVersion(Operator.GREATER_THAN, version);
    }

    public RetailStoreRequest<T> withVersionGreaterThanOrEqualTo(Long version){
       return withVersion(Operator.GREATER_THAN_OR_EQUAL, version);
    }

    public RetailStoreRequest<T> withVersionLessThan(Long version){
       return withVersion(Operator.LESS_THAN, version);
    }

    public RetailStoreRequest<T> withVersionLessThanOrEqualTo(Long version){
       return withVersion(Operator.LESS_THAN_OR_EQUAL, version);
    }

    public RetailStoreRequest<T> withVersionBetween(Long startOfVersion, Long endOfVersion){
       return withVersion(Operator.BETWEEN, startOfVersion, endOfVersion);
    }


    public RetailStoreRequest<T> withSalesOrderListMatching(SalesOrderRequest salesOrderRequest){
        return appendSearchCriteria(new SubQuerySearchCriteria(RetailStore.ID_PROPERTY, salesOrderRequest, SalesOrder.RETAIL_STORE_PROPERTY));
    }

    public RetailStoreRequest<T> withoutSalesOrderListMatching(SalesOrderRequest salesOrderRequest){
        return appendSearchCriteria(SearchCriteria.not(new SubQuerySearchCriteria(RetailStore.ID_PROPERTY, salesOrderRequest, SalesOrder.RETAIL_STORE_PROPERTY)));
    }

    public RetailStoreRequest<T> haveSalesOrders(){
        return withSalesOrderListMatching(Q.salesOrders().unlimited());
    }

    public RetailStoreRequest<T> haveNoSalesOrders(){
        return withoutSalesOrderListMatching(Q.salesOrders().unlimited());
    }

    public RetailStoreRequest<T> count(){
        super.count();
        setPageCountOperation(io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.NAMED_COUNT, "count", null, null));
        return this;
    }
    public RetailStoreRequest<T> countAs(String retName){
        super.count(retName);
        setPageCountOperation(io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.NAMED_COUNT, "countAs", retName, null));
        return this;
    }
    public RetailStoreRequest minFloorSqm(){
        return minFloorSqmAs(prefix("minOf",RetailStore.FLOOR_SQM_PROPERTY));
    }

    public RetailStoreRequest minFloorSqmAs(String retName){
        super.min(retName, RetailStore.FLOOR_SQM_PROPERTY);
        return this;
    }
    public RetailStoreRequest maxFloorSqm(){
        return maxFloorSqmAs(prefix("maxOf",RetailStore.FLOOR_SQM_PROPERTY));
    }

    public RetailStoreRequest maxFloorSqmAs(String retName){
        super.max(retName, RetailStore.FLOOR_SQM_PROPERTY);
        return this;
    }
    public RetailStoreRequest sumFloorSqm(){
        return sumFloorSqmAs(prefix("sumOf",RetailStore.FLOOR_SQM_PROPERTY));
    }

    public RetailStoreRequest sumFloorSqmAs(String retName){
        super.sum(retName, RetailStore.FLOOR_SQM_PROPERTY);
        return this;
    }
    public RetailStoreRequest avgFloorSqm(){
        return avgFloorSqmAs(prefix("avgOf",RetailStore.FLOOR_SQM_PROPERTY));
    }

    public RetailStoreRequest avgFloorSqmAs(String retName){
        super.avg(retName, RetailStore.FLOOR_SQM_PROPERTY);
        return this;
    }
    public RetailStoreRequest standardDeviationFloorSqm(){
        return standardDeviationFloorSqmAs(prefix("standardDeviationOf",RetailStore.FLOOR_SQM_PROPERTY));
    }

    public RetailStoreRequest standardDeviationFloorSqmAs(String retName){
        super.standardDeviation(retName, RetailStore.FLOOR_SQM_PROPERTY);
        return this;
    }
    public RetailStoreRequest squareRootOfPopulationStandardDeviationFloorSqm(){
        return squareRootOfPopulationStandardDeviationFloorSqmAs(prefix("squareRootOfPopulationStandardDeviationOf",RetailStore.FLOOR_SQM_PROPERTY));
    }

    public RetailStoreRequest squareRootOfPopulationStandardDeviationFloorSqmAs(String retName){
        super.squareRootOfPopulationStandardDeviation(retName, RetailStore.FLOOR_SQM_PROPERTY);
        return this;
    }
    public RetailStoreRequest sampleVarianceFloorSqm(){
        return sampleVarianceFloorSqmAs(prefix("sampleVarianceOf",RetailStore.FLOOR_SQM_PROPERTY));
    }

    public RetailStoreRequest sampleVarianceFloorSqmAs(String retName){
        super.sampleVariance(retName, RetailStore.FLOOR_SQM_PROPERTY);
        return this;
    }
    public RetailStoreRequest samplePopulationVarianceFloorSqm(){
        return samplePopulationVarianceFloorSqmAs(prefix("samplePopulationVarianceOf",RetailStore.FLOOR_SQM_PROPERTY));
    }

    public RetailStoreRequest samplePopulationVarianceFloorSqmAs(String retName){
        super.samplePopulationVariance(retName, RetailStore.FLOOR_SQM_PROPERTY);
        return this;
    }
    public RetailStoreRequest<T> groupBySalesRegionWithDetails(){
       return groupBySalesRegionWithDetails(Q.salesRegions().unlimited());
    }

    public RetailStoreRequest<T> groupBySalesRegionWithDetails(SalesRegionRequest subRequest){
       aggregate(RetailStore.SALES_REGION_PROPERTY, subRequest);
       return this;
    }







    public RetailStoreRequest<T> countDistinctId(){
        return countDistinctIdAs("id_distinct_count");
    }

    public RetailStoreRequest<T> countDistinctIdAs(String alias){
        super.countDistinctProperty(alias, RetailStore.ID_PROPERTY);
        return this;
    }
    public RetailStoreRequest<T> countDistinctSalesRegion(){
        return countDistinctSalesRegionAs("sales_region_distinct_count");
    }

    public RetailStoreRequest<T> countDistinctSalesRegionAs(String alias){
        super.countDistinctProperty(alias, RetailStore.SALES_REGION_PROPERTY);
        return this;
    }
    public RetailStoreRequest<T> countDistinctStoreCode(){
        return countDistinctStoreCodeAs("store_code_distinct_count");
    }

    public RetailStoreRequest<T> countDistinctStoreCodeAs(String alias){
        super.countDistinctProperty(alias, RetailStore.STORE_CODE_PROPERTY);
        return this;
    }
    public RetailStoreRequest<T> countDistinctName(){
        return countDistinctNameAs("name_distinct_count");
    }

    public RetailStoreRequest<T> countDistinctNameAs(String alias){
        super.countDistinctProperty(alias, RetailStore.NAME_PROPERTY);
        return this;
    }
    public RetailStoreRequest<T> countDistinctFloorSqm(){
        return countDistinctFloorSqmAs("floor_sqm_distinct_count");
    }

    public RetailStoreRequest<T> countDistinctFloorSqmAs(String alias){
        super.countDistinctProperty(alias, RetailStore.FLOOR_SQM_PROPERTY);
        return this;
    }
    public RetailStoreRequest<T> countDistinctCreateTime(){
        return countDistinctCreateTimeAs("create_time_distinct_count");
    }

    public RetailStoreRequest<T> countDistinctCreateTimeAs(String alias){
        super.countDistinctProperty(alias, RetailStore.CREATE_TIME_PROPERTY);
        return this;
    }
    public RetailStoreRequest<T> countDistinctUpdateTime(){
        return countDistinctUpdateTimeAs("update_time_distinct_count");
    }

    public RetailStoreRequest<T> countDistinctUpdateTimeAs(String alias){
        super.countDistinctProperty(alias, RetailStore.UPDATE_TIME_PROPERTY);
        return this;
    }
    public RetailStoreRequest<T> countDistinctVersion(){
        return countDistinctVersionAs("version_distinct_count");
    }

    public RetailStoreRequest<T> countDistinctVersionAs(String alias){
        super.countDistinctProperty(alias, RetailStore.VERSION_PROPERTY);
        return this;
    }
    public RetailStoreRequest<T> groupBySalesOrdersWithDetails(SalesOrderRequest subRequest){
       aggregate(RetailStore.SALES_ORDER_LIST_PROPERTY, subRequest);
       return this;
    }

    public RetailStoreRequest<T> groupById(){
       groupBy(RetailStore.ID_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> groupByIdAs(String retName){
       groupBy(retName, RetailStore.ID_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> groupByIdWithFunction(String retName, AggrFunction function){
       groupBy(retName, RetailStore.ID_PROPERTY, function);
       return this;
    }
    public RetailStoreRequest<T> groupBySalesRegionWith(SalesRegionRequest subRequest){
       groupBy(RetailStore.SALES_REGION_PROPERTY, subRequest,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "groupBySalesRegionWith", null, "sales_region"));
       return this;
    }
    public RetailStoreRequest<T> groupBySalesRegion(){
       groupBy(RetailStore.SALES_REGION_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> groupBySalesRegionAs(String retName){
       groupBy(retName, RetailStore.SALES_REGION_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> groupBySalesRegionWithFunction(String retName, AggrFunction function){
       groupBy(retName, RetailStore.SALES_REGION_PROPERTY, function);
       return this;
    }

    public RetailStoreRequest<T> groupByStoreCode(){
       groupBy(RetailStore.STORE_CODE_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> groupByStoreCodeAs(String retName){
       groupBy(retName, RetailStore.STORE_CODE_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> groupByStoreCodeWithFunction(String retName, AggrFunction function){
       groupBy(retName, RetailStore.STORE_CODE_PROPERTY, function);
       return this;
    }

    public RetailStoreRequest<T> groupByName(){
       groupBy(RetailStore.NAME_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> groupByNameAs(String retName){
       groupBy(retName, RetailStore.NAME_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> groupByNameWithFunction(String retName, AggrFunction function){
       groupBy(retName, RetailStore.NAME_PROPERTY, function);
       return this;
    }

    public RetailStoreRequest<T> groupByFloorSqm(){
       groupBy(RetailStore.FLOOR_SQM_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> groupByFloorSqmAs(String retName){
       groupBy(retName, RetailStore.FLOOR_SQM_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> groupByFloorSqmWithFunction(String retName, AggrFunction function){
       groupBy(retName, RetailStore.FLOOR_SQM_PROPERTY, function);
       return this;
    }

    public RetailStoreRequest<T> groupByCreateTime(){
       groupBy(RetailStore.CREATE_TIME_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> groupByCreateTimeAs(String retName){
       groupBy(retName, RetailStore.CREATE_TIME_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> groupByCreateTimeWithFunction(String retName, AggrFunction function){
       groupBy(retName, RetailStore.CREATE_TIME_PROPERTY, function);
       return this;
    }

    public RetailStoreRequest<T> groupByUpdateTime(){
       groupBy(RetailStore.UPDATE_TIME_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> groupByUpdateTimeAs(String retName){
       groupBy(retName, RetailStore.UPDATE_TIME_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> groupByUpdateTimeWithFunction(String retName, AggrFunction function){
       groupBy(retName, RetailStore.UPDATE_TIME_PROPERTY, function);
       return this;
    }

    public RetailStoreRequest<T> groupByVersion(){
       groupBy(RetailStore.VERSION_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> groupByVersionAs(String retName){
       groupBy(retName, RetailStore.VERSION_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> groupByVersionWithFunction(String retName, AggrFunction function){
       groupBy(retName, RetailStore.VERSION_PROPERTY, function);
       return this;
    }



    public RetailStoreRequest<T> orderByIdAscending(){
       addOrderByAscending(RetailStore.ID_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> orderByIdDescending(){
       addOrderByDescending(RetailStore.ID_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> orderBySalesRegionAscending(){
       addOrderByAscending(RetailStore.SALES_REGION_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> orderBySalesRegionDescending(){
       addOrderByDescending(RetailStore.SALES_REGION_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> orderByStoreCodeAscending(){
       addOrderByAscending(RetailStore.STORE_CODE_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> orderByStoreCodeDescending(){
       addOrderByDescending(RetailStore.STORE_CODE_PROPERTY);
       return this;
    }
    public RetailStoreRequest<T> orderByStoreCodeAscendingUsingGBK(){
       addOrderByAscendingUsingGBK(RetailStore.STORE_CODE_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> orderByStoreCodeDescendingUsingGBK(){
       addOrderByDescendingUsingGBK(RetailStore.STORE_CODE_PROPERTY);
       return this;
    }
    public RetailStoreRequest<T> orderByNameAscending(){
       addOrderByAscending(RetailStore.NAME_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> orderByNameDescending(){
       addOrderByDescending(RetailStore.NAME_PROPERTY);
       return this;
    }
    public RetailStoreRequest<T> orderByNameAscendingUsingGBK(){
       addOrderByAscendingUsingGBK(RetailStore.NAME_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> orderByNameDescendingUsingGBK(){
       addOrderByDescendingUsingGBK(RetailStore.NAME_PROPERTY);
       return this;
    }
    public RetailStoreRequest<T> orderByFloorSqmAscending(){
       addOrderByAscending(RetailStore.FLOOR_SQM_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> orderByFloorSqmDescending(){
       addOrderByDescending(RetailStore.FLOOR_SQM_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> orderByCreateTimeAscending(){
       addOrderByAscending(RetailStore.CREATE_TIME_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> orderByCreateTimeDescending(){
       addOrderByDescending(RetailStore.CREATE_TIME_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> orderByUpdateTimeAscending(){
       addOrderByAscending(RetailStore.UPDATE_TIME_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> orderByUpdateTimeDescending(){
       addOrderByDescending(RetailStore.UPDATE_TIME_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> orderByVersionAscending(){
       addOrderByAscending(RetailStore.VERSION_PROPERTY);
       return this;
    }

    public RetailStoreRequest<T> orderByVersionDescending(){
       addOrderByDescending(RetailStore.VERSION_PROPERTY);
       return this;
    }


    public RetailStoreRequest<T> statsFromSalesOrdersAs(String name, SalesOrderRequest subRequest){
       return statsFromSalesOrdersAs(name, subRequest, false);
    }

    public RetailStoreRequest<T> statsFromSalesOrdersAs(String name, SalesOrderRequest subRequest, boolean singleResult){
       addRelationAggregate(name, subRequest, SalesOrder.RETAIL_STORE_PROPERTY, singleResult,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "statsFromSalesOrdersAs", name, RetailStore.SALES_ORDER_LIST_PROPERTY));
       return this;
    }

    public RetailStoreRequest<T> statsFromSalesOrders(SalesOrderRequest subRequest){
       return statsFromSalesOrdersAs(REFINEMENTS, subRequest);
    }
    public SalesRegionRequest rollUpToSalesRegion(){
       SalesRegionRequest salesRegion = Q.salesRegions().unlimited();
       this.internalRollUpTo("sales_region", salesRegion,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "rollUpToSalesRegion", null, "sales_region"));
       return salesRegion;
    }







    public RetailStoreRequest<T> countSalesOrders(){
        addRelationCount("Count", Q.salesOrders().unlimited(), SalesOrder.RETAIL_STORE_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countSalesOrders", null, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public RetailStoreRequest<T> countSalesOrdersAs(String name){
        addRelationCount(name, Q.salesOrders().unlimited(), SalesOrder.RETAIL_STORE_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countSalesOrdersAs", name, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public RetailStoreRequest<T> countSalesOrdersWith(String name, SalesOrderRequest subRequest){
        addRelationCount(name, subRequest, SalesOrder.RETAIL_STORE_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countSalesOrdersWith", name, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public RetailStoreRequest<T> minTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("minTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.RETAIL_STORE_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minTotalMinorOfSalesOrders", null, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public RetailStoreRequest<T> minTotalMinorOfSalesOrdersAs(String name){
        return minTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public RetailStoreRequest<T> minTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.RETAIL_STORE_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minTotalMinorOfSalesOrdersAs", name, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public RetailStoreRequest<T> maxTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("maxTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.RETAIL_STORE_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxTotalMinorOfSalesOrders", null, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public RetailStoreRequest<T> maxTotalMinorOfSalesOrdersAs(String name){
        return maxTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public RetailStoreRequest<T> maxTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.RETAIL_STORE_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxTotalMinorOfSalesOrdersAs", name, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public RetailStoreRequest<T> sumTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("sumTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.RETAIL_STORE_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumTotalMinorOfSalesOrders", null, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public RetailStoreRequest<T> sumTotalMinorOfSalesOrdersAs(String name){
        return sumTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public RetailStoreRequest<T> sumTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.RETAIL_STORE_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumTotalMinorOfSalesOrdersAs", name, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public RetailStoreRequest<T> avgTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("avgTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.RETAIL_STORE_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgTotalMinorOfSalesOrders", null, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public RetailStoreRequest<T> avgTotalMinorOfSalesOrdersAs(String name){
        return avgTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public RetailStoreRequest<T> avgTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.RETAIL_STORE_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgTotalMinorOfSalesOrdersAs", name, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public RetailStoreRequest<T> standardDeviationTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("stdDevTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.RETAIL_STORE_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationTotalMinorOfSalesOrders", null, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public RetailStoreRequest<T> standardDeviationTotalMinorOfSalesOrdersAs(String name){
        return standardDeviationTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public RetailStoreRequest<T> standardDeviationTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.RETAIL_STORE_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationTotalMinorOfSalesOrdersAs", name, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public RetailStoreRequest<T> squareRootOfPopulationStandardDeviationTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("stdDevPopTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.RETAIL_STORE_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationTotalMinorOfSalesOrders", null, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public RetailStoreRequest<T> squareRootOfPopulationStandardDeviationTotalMinorOfSalesOrdersAs(String name){
        return squareRootOfPopulationStandardDeviationTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public RetailStoreRequest<T> squareRootOfPopulationStandardDeviationTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.RETAIL_STORE_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationTotalMinorOfSalesOrdersAs", name, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public RetailStoreRequest<T> sampleVarianceTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("varSampTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.RETAIL_STORE_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceTotalMinorOfSalesOrders", null, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public RetailStoreRequest<T> sampleVarianceTotalMinorOfSalesOrdersAs(String name){
        return sampleVarianceTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public RetailStoreRequest<T> sampleVarianceTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.RETAIL_STORE_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceTotalMinorOfSalesOrdersAs", name, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public RetailStoreRequest<T> samplePopulationVarianceTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("varPopTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.RETAIL_STORE_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceTotalMinorOfSalesOrders", null, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public RetailStoreRequest<T> samplePopulationVarianceTotalMinorOfSalesOrdersAs(String name){
        return samplePopulationVarianceTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public RetailStoreRequest<T> samplePopulationVarianceTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.RETAIL_STORE_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceTotalMinorOfSalesOrdersAs", name, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public RetailStoreRequest<T> minCostMinorOfSalesOrders(){
        addRelationScalarAggregate("minCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.RETAIL_STORE_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minCostMinorOfSalesOrders", null, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public RetailStoreRequest<T> minCostMinorOfSalesOrdersAs(String name){
        return minCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public RetailStoreRequest<T> minCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.RETAIL_STORE_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minCostMinorOfSalesOrdersAs", name, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public RetailStoreRequest<T> maxCostMinorOfSalesOrders(){
        addRelationScalarAggregate("maxCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.RETAIL_STORE_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxCostMinorOfSalesOrders", null, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public RetailStoreRequest<T> maxCostMinorOfSalesOrdersAs(String name){
        return maxCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public RetailStoreRequest<T> maxCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.RETAIL_STORE_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxCostMinorOfSalesOrdersAs", name, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public RetailStoreRequest<T> sumCostMinorOfSalesOrders(){
        addRelationScalarAggregate("sumCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.RETAIL_STORE_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumCostMinorOfSalesOrders", null, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public RetailStoreRequest<T> sumCostMinorOfSalesOrdersAs(String name){
        return sumCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public RetailStoreRequest<T> sumCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.RETAIL_STORE_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumCostMinorOfSalesOrdersAs", name, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public RetailStoreRequest<T> avgCostMinorOfSalesOrders(){
        addRelationScalarAggregate("avgCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.RETAIL_STORE_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgCostMinorOfSalesOrders", null, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public RetailStoreRequest<T> avgCostMinorOfSalesOrdersAs(String name){
        return avgCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public RetailStoreRequest<T> avgCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.RETAIL_STORE_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgCostMinorOfSalesOrdersAs", name, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public RetailStoreRequest<T> standardDeviationCostMinorOfSalesOrders(){
        addRelationScalarAggregate("stdDevCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.RETAIL_STORE_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationCostMinorOfSalesOrders", null, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public RetailStoreRequest<T> standardDeviationCostMinorOfSalesOrdersAs(String name){
        return standardDeviationCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public RetailStoreRequest<T> standardDeviationCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.RETAIL_STORE_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationCostMinorOfSalesOrdersAs", name, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public RetailStoreRequest<T> squareRootOfPopulationStandardDeviationCostMinorOfSalesOrders(){
        addRelationScalarAggregate("stdDevPopCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.RETAIL_STORE_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationCostMinorOfSalesOrders", null, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public RetailStoreRequest<T> squareRootOfPopulationStandardDeviationCostMinorOfSalesOrdersAs(String name){
        return squareRootOfPopulationStandardDeviationCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public RetailStoreRequest<T> squareRootOfPopulationStandardDeviationCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.RETAIL_STORE_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationCostMinorOfSalesOrdersAs", name, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public RetailStoreRequest<T> sampleVarianceCostMinorOfSalesOrders(){
        addRelationScalarAggregate("varSampCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.RETAIL_STORE_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceCostMinorOfSalesOrders", null, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public RetailStoreRequest<T> sampleVarianceCostMinorOfSalesOrdersAs(String name){
        return sampleVarianceCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public RetailStoreRequest<T> sampleVarianceCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.RETAIL_STORE_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceCostMinorOfSalesOrdersAs", name, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public RetailStoreRequest<T> samplePopulationVarianceCostMinorOfSalesOrders(){
        addRelationScalarAggregate("varPopCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.RETAIL_STORE_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceCostMinorOfSalesOrders", null, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public RetailStoreRequest<T> samplePopulationVarianceCostMinorOfSalesOrdersAs(String name){
        return samplePopulationVarianceCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public RetailStoreRequest<T> samplePopulationVarianceCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.RETAIL_STORE_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceCostMinorOfSalesOrdersAs", name, RetailStore.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

   public RetailStoreRequest<T> facetBySalesRegionAs(String facetName, SalesRegionRequest salesRegion){
       return facetBySalesRegionAs(facetName, salesRegion, true);
   }

   public RetailStoreRequest<T> facetBySalesRegionAs(String facetName, SalesRegionRequest salesRegion, boolean includeAllFacets){
       addFacet(facetName, RetailStore.SALES_REGION_PROPERTY, salesRegion, includeAllFacets,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.FACET, "facetBySalesRegionAs", facetName, RetailStore.SALES_REGION_PROPERTY));
       return this;
   }


    /**
     * get topN records
     * @param topN  records number
     */
    public RetailStoreRequest<T> top(int topN) {
        super.top(topN);
        return this;
    }

    /** Cross-runtime bounded-query alias. */
    public RetailStoreRequest<T> limit(int limit) {
        return top(limit);
    }

    /**
     * get records from offset(inclusive) to offset+size(exclusive)
     * @param offset record offset
     * @param size records number
     */
    public RetailStoreRequest<T> offset(int offset, int size) {
        super.offset(offset, size);
        return this;
    }

    /**
     * retrieve all records
     */
    public RetailStoreRequest<T> unlimited() {
        super.unlimited();
        return this;
    }

    /**
     * get records of one page
     * @param pageNumber page number(1-based)
     * @param pageSize page size
     */
    public RetailStoreRequest<T> page(int pageNumber, int pageSize) {
        int offset = (pageNumber - 1) * pageSize;
        return offset(offset, pageSize);
   }

    /**
     * get records of one page, default page size is 10
     * @param pageNumber page number(1-based)
     */
    public RetailStoreRequest<T> page(int pageNumber) {
        return page(pageNumber, 10);
   }
}