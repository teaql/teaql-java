
package com.example.retailinsightservice.salesregion;

import com.example.retailinsightservice.Q;
import com.example.retailinsightservice.retailgroup.RetailGroup;
import com.example.retailinsightservice.retailgroup.RetailGroupRequest;
import com.example.retailinsightservice.retailstore.RetailStore;
import com.example.retailinsightservice.retailstore.RetailStoreRequest;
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

public class SalesRegionRequest<T extends SalesRegion> extends BaseRequest<T> {

    /**
     * @deprecated AI agents and business code must use the generated Q facade
     *             instead of constructing request builders directly.
     */
    @Deprecated
    @SuppressWarnings("unchecked")
    public SalesRegionRequest(Class<T> returnType){
        this(returnType, () -> (T) new SalesRegion());
    }

    protected SalesRegionRequest(Class<T> returnType, java.util.function.Supplier<? extends T> factory){
        super(returnType, factory);
        selectId();
        selectVersion();
    }

    public SalesRegionRequest<T> comment(String comment){
         super.internalComment(comment);
         return this;
    }

    /** Independent query graph; ordinary roll-up handles remain live. */
    @Override
    @SuppressWarnings("unchecked")
    public SalesRegionRequest<T> copy(){
        return (SalesRegionRequest<T>) super.copy();
    }

    @Override
    @SuppressWarnings("unchecked")
    protected io.teaql.core.BaseRequest<T> internalCopyTarget(){
        return new SalesRegionRequest<>((Class<T>) returnType(), this::internalNewEntity);
    }

    // purpose() 继承自 BaseRequest，返回 ExecutableRequest（终结方法）

    public SalesRegionRequest<T> returnType(Class<? extends T> returnType){
        super.setReturnType(returnType);
        return this;
    }

    public SalesRegionRequest<T> enableAggregationCache(long cacheExpiredMillis){
        super.enableAggregationCache();
        super.aggregateCacheTime(cacheExpiredMillis);
        return this;
    }

    public SalesRegionRequest<T> enableAggregationCache(){
        return enableAggregationCache(0l);
    }


    public SalesRegionRequest<T> propagateAggregationCache(long cacheExpiredMillis){
        super.propagateAggregationCache(cacheExpiredMillis);
        return this;
    }

    /**
     * Accept best-effort stateful seek optimization for browsing consecutive pages.
     * Do not use this for business processing that must visit every row exactly once.
     */
    public SalesRegionRequest<T> optimizeForContinuousPageFetch(){
        super.optimizeForContinuousPageFetch();
        return this;
    }

    public SalesRegionRequest<T> optimizeForContinuousPageFetch(String namespace, int ttlSeconds){
        super.optimizeForContinuousPageFetch(namespace, ttlSeconds);
        return this;
    }

    public SalesRegionRequest<T> optimizePaginationWithIdSet(){
        super.optimizePaginationWithIdSet();
        return this;
    }

    public SalesRegionRequest<T> optimizePaginationWithIdSet(
            String namespace, int ttlSeconds, int maxIds){
        super.optimizePaginationWithIdSet(namespace, ttlSeconds, maxIds);
        return this;
    }

    public SalesRegionRequest<T> topNProbeParentThreshold(int threshold){
        super.topNProbeParentThreshold(threshold);
        return this;
    }

    public SalesRegionRequest<T> appendSearchCriteria(SearchCriteria searchCriteria){
        return (SalesRegionRequest<T>)super.appendSearchCriteria(searchCriteria);
    }

    public SalesRegionRequest<T> filter(String property1, Operator operator, String property2){
        return appendSearchCriteria(new TwoOperatorCriteria(operator, new PropertyReference(property1), new PropertyReference(property2)));
    }


    public SalesRegionRequest<T> matchingAnyOf(SalesRegionRequest salesRegion){
        super.internalMatchAny(salesRegion);
        return this;
    }

    public SalesRegionRequest<T> matchingIdsOf(SalesRegionRequest<?> request){
        Objects.requireNonNull(request, "matching request");
        return appendSearchCriteria(new SubQuerySearchCriteria(
                SalesRegion.ID_PROPERTY, request, SalesRegion.ID_PROPERTY));
    }

    public SalesRegionRequest<T> enhanceChildrenIfNeeded(){
        return this;
    }

    public SalesRegionRequest<T> withDeletedRows(){
        super.withDeletedRows();
        return this;
    }

    public SalesRegionRequest<T> deletedRowsOnly(){
        super.deletedRowsOnly();
        return this;
    }

    public SalesRegionRequest<T> selectSelf(){
        super.selectSelf();
        return selectId().selectRetailGroupIdOnly().selectRegionCode().selectName().selectCreateTime().selectUpdateTime().selectVersion();
    }

    public SalesRegionRequest<T> selectSelfFields(){
        return selectSelf();
    }

    public SalesRegionRequest<T> selectSelfWithoutParent(){
        selectId();
        selectVersion();
        selectProperty(SalesRegion.ID_PROPERTY);
        selectProperty(SalesRegion.RETAIL_GROUP_PROPERTY);
        selectProperty(SalesRegion.REGION_CODE_PROPERTY);
        selectProperty(SalesRegion.NAME_PROPERTY);
        selectProperty(SalesRegion.CREATE_TIME_PROPERTY);
        selectProperty(SalesRegion.UPDATE_TIME_PROPERTY);
        selectProperty(SalesRegion.VERSION_PROPERTY);
        return this;
    }

    public SalesRegionRequest<T> selectAll(){
        super.selectAll();
        return selectId().selectRetailGroup().selectRegionCode().selectName().selectCreateTime().selectUpdateTime().selectVersion();
    }

    public SalesRegionRequest<T> selectChildren(){
        super.selectAny();
        selectRetailStoreList();
        return selectId().selectRetailGroup().selectRegionCode().selectName().selectCreateTime().selectUpdateTime().selectVersion();
    }


    public SalesRegionRequest<T> selectId(){
       selectProperty(SalesRegion.ID_PROPERTY);
       return this;
    }

    /**
     * fill the id with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  id) to fetch id property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public SalesRegionRequest<T> unselectId(){
       unselectProperty(SalesRegion.ID_PROPERTY);
       return this;
    }
    public SalesRegionRequest<T> selectRetailGroupIdOnly(){
       selectProperty(SalesRegion.RETAIL_GROUP_PROPERTY);
       return this;
    }

    public SalesRegionRequest<T> selectRetailGroup(){
        return selectRetailGroupWith(Q.retailGroups().unlimited().selectSelf());
    }

    public SalesRegionRequest<T> selectRetailGroupWith(RetailGroupRequest retailGroup){
       selectProperty(SalesRegion.RETAIL_GROUP_PROPERTY);
       enhanceRelation(SalesRegion.RETAIL_GROUP_PROPERTY, retailGroup,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectRetailGroupWith", null, SalesRegion.RETAIL_GROUP_PROPERTY));
       return this;
    }

    public SalesRegionRequest<T> unselectRetailGroup(){
       unselectProperty(SalesRegion.RETAIL_GROUP_PROPERTY);
       return this;
    }
    public SalesRegionRequest<T> selectRegionCode(){
       selectProperty(SalesRegion.REGION_CODE_PROPERTY);
       return this;
    }

    /**
     * fill the regionCode with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  regionCode) to fetch regionCode property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public SalesRegionRequest<T> unselectRegionCode(){
       unselectProperty(SalesRegion.REGION_CODE_PROPERTY);
       return this;
    }
    public SalesRegionRequest<T> selectName(){
       selectProperty(SalesRegion.NAME_PROPERTY);
       return this;
    }

    /**
     * fill the name with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  name) to fetch name property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public SalesRegionRequest<T> unselectName(){
       unselectProperty(SalesRegion.NAME_PROPERTY);
       return this;
    }
    public SalesRegionRequest<T> selectCreateTime(){
       selectProperty(SalesRegion.CREATE_TIME_PROPERTY);
       return this;
    }

    /**
     * fill the createTime with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  createTime) to fetch createTime property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public SalesRegionRequest<T> unselectCreateTime(){
       unselectProperty(SalesRegion.CREATE_TIME_PROPERTY);
       return this;
    }
    public SalesRegionRequest<T> selectUpdateTime(){
       selectProperty(SalesRegion.UPDATE_TIME_PROPERTY);
       return this;
    }

    /**
     * fill the updateTime with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  updateTime) to fetch updateTime property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public SalesRegionRequest<T> unselectUpdateTime(){
       unselectProperty(SalesRegion.UPDATE_TIME_PROPERTY);
       return this;
    }
    public SalesRegionRequest<T> selectVersion(){
       selectProperty(SalesRegion.VERSION_PROPERTY);
       return this;
    }

    /**
     * fill the version with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  version) to fetch version property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public SalesRegionRequest<T> unselectVersion(){
       unselectProperty(SalesRegion.VERSION_PROPERTY);
       return this;
    }
    public SalesRegionRequest<T> selectRetailStoreList(){
       return selectRetailStoreListWith(Q.retailStores().selectSelf());
    }

    public SalesRegionRequest<T> selectRetailStoreListWith(RetailStoreRequest retailStoreList){
       enhanceRelation(SalesRegion.RETAIL_STORE_LIST_PROPERTY, retailStoreList,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectRetailStoreListWith", null, SalesRegion.RETAIL_STORE_LIST_PROPERTY));
       return this;
    }

    public SalesRegionRequest<T> withId(Operator operator, Object... values){
       return appendSearchCriteria(createIdCriteria(operator, values));
    }

    public SearchCriteria createIdCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesRegion.ID_PROPERTY, operator, values);
    }

    public SalesRegionRequest<T> withIdIsNot(Long id){
       return withId(Operator.NOT_EQUAL, id);
    }

    public SalesRegionRequest<T> withIdIn(Long... id){
       return withId(Operator.IN, (Object[])id);
    }

    public SalesRegionRequest<T> withIdNotIn(Long... id){
       return withId(Operator.NOT_IN, (Object[])id);
    }
    public SalesRegionRequest<T> withIdIs(Long id){
       return withId(Operator.EQUAL, id);
    }



    public SalesRegionRequest<T> filterByRetailGroup(RetailGroup... retailGroup){
      if (retailGroup == null || retailGroup.length == 0) {
        throw new IllegalArgumentException("filterByRetailGroup parameter retailGroup cannot be empty");
      }
      return appendSearchCriteria(createRetailGroupCriteria(Operator.EQUAL, (Object[])retailGroup));
    }

    public SalesRegionRequest<T> withRetailGroup(Operator operator, Object... values){
       return appendSearchCriteria(createRetailGroupCriteria(operator, values));
    }

    public SalesRegionRequest<T> withRetailGroupIsUnknown(){
       return withRetailGroup(Operator.IS_NULL);
    }

    public SalesRegionRequest<T> withRetailGroupIsKnown(){
       return withRetailGroup(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createRetailGroupCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesRegion.RETAIL_GROUP_PROPERTY, operator, values);
    }

    public SalesRegionRequest<T> filterByRetailGroup(Long retailGroup){
      if(retailGroup == null){
         return this;
      }
      return withRetailGroup(Operator.EQUAL, retailGroup);
    }
    public SalesRegionRequest<T> withRetailGroupMatching(RetailGroupRequest retailGroup){
       return appendSearchCriteria(new SubQuerySearchCriteria(SalesRegion.RETAIL_GROUP_PROPERTY, retailGroup, RetailGroup.ID_PROPERTY));
    }

    public SalesRegionRequest<T> withoutRetailGroupMatching(RetailGroupRequest retailGroup){
       return appendSearchCriteria(SearchCriteria.not(
           new SubQuerySearchCriteria(SalesRegion.RETAIL_GROUP_PROPERTY, retailGroup, RetailGroup.ID_PROPERTY)));
    }

    public SalesRegionRequest<T> filterByRegionCode(String... regionCode){
      if (regionCode == null || regionCode.length == 0) {
        throw new IllegalArgumentException("filterByRegionCode parameter regionCode cannot be empty");
      }
      return appendSearchCriteria(createRegionCodeCriteria(Operator.EQUAL, (Object[])regionCode));
    }

    public SalesRegionRequest<T> withRegionCode(Operator operator, Object... values){
       return appendSearchCriteria(createRegionCodeCriteria(operator, values));
    }

    public SalesRegionRequest<T> withRegionCodeIsUnknown(){
       return withRegionCode(Operator.IS_NULL);
    }

    public SalesRegionRequest<T> withRegionCodeIsKnown(){
       return withRegionCode(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createRegionCodeCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesRegion.REGION_CODE_PROPERTY, operator, values);
    }

    public SalesRegionRequest<T> withRegionCodeIsNot(String regionCode){
       return withRegionCode(Operator.NOT_EQUAL, regionCode);
    }

    public SalesRegionRequest<T> withRegionCodeIn(String... regionCode){
       return withRegionCode(Operator.IN, (Object[])regionCode);
    }

    public SalesRegionRequest<T> withRegionCodeNotIn(String... regionCode){
       return withRegionCode(Operator.NOT_IN, (Object[])regionCode);
    }
    public SalesRegionRequest<T> withRegionCodeGreaterThan(String regionCode){
       return withRegionCode(Operator.GREATER_THAN, regionCode);
    }

    public SalesRegionRequest<T> withRegionCodeGreaterThanOrEqualTo(String regionCode){
       return withRegionCode(Operator.GREATER_THAN_OR_EQUAL, regionCode);
    }

    public SalesRegionRequest<T> withRegionCodeLessThan(String regionCode){
       return withRegionCode(Operator.LESS_THAN, regionCode);
    }

    public SalesRegionRequest<T> withRegionCodeLessThanOrEqualTo(String regionCode){
       return withRegionCode(Operator.LESS_THAN_OR_EQUAL, regionCode);
    }

    public SalesRegionRequest<T> withRegionCodeBetween(String startOfRegionCode, String endOfRegionCode){
       return withRegionCode(Operator.BETWEEN, startOfRegionCode, endOfRegionCode);
    }
    public SalesRegionRequest<T> withRegionCodeStartingWith(String regionCode){
       return withRegionCode(Operator.BEGIN_WITH, regionCode);
    }
    public SalesRegionRequest<T> withRegionCodeContaining(String regionCode){
       return withRegionCode(Operator.CONTAIN, regionCode);
    }

    public SalesRegionRequest<T> withRegionCodeNotContaining(String regionCode){
       return withRegionCode(Operator.NOT_CONTAIN, regionCode);
    }

    public SalesRegionRequest<T> withRegionCodeNotStartingWith(String regionCode){
       return withRegionCode(Operator.NOT_BEGIN_WITH, regionCode);
    }

    public SalesRegionRequest<T> withRegionCodeEndingWith(String regionCode){
       return withRegionCode(Operator.END_WITH, regionCode);
    }

    public SalesRegionRequest<T> withRegionCodeNotEndingWith(String regionCode){
       return withRegionCode(Operator.NOT_END_WITH, regionCode);
    }

    public SalesRegionRequest<T> withRegionCodeIs(String regionCode){
       return withRegionCode(Operator.EQUAL, regionCode);
    }

    public SalesRegionRequest<T> withRegionCodeSoundingLike(String regionCode){
       return withRegionCode(Operator.SOUNDS_LIKE, regionCode);
    }



    public SalesRegionRequest<T> filterByName(String... name){
      if (name == null || name.length == 0) {
        throw new IllegalArgumentException("filterByName parameter name cannot be empty");
      }
      return appendSearchCriteria(createNameCriteria(Operator.EQUAL, (Object[])name));
    }

    public SalesRegionRequest<T> withName(Operator operator, Object... values){
       return appendSearchCriteria(createNameCriteria(operator, values));
    }

    public SalesRegionRequest<T> withNameIsUnknown(){
       return withName(Operator.IS_NULL);
    }

    public SalesRegionRequest<T> withNameIsKnown(){
       return withName(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createNameCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesRegion.NAME_PROPERTY, operator, values);
    }

    public SalesRegionRequest<T> withNameIsNot(String name){
       return withName(Operator.NOT_EQUAL, name);
    }

    public SalesRegionRequest<T> withNameIn(String... name){
       return withName(Operator.IN, (Object[])name);
    }

    public SalesRegionRequest<T> withNameNotIn(String... name){
       return withName(Operator.NOT_IN, (Object[])name);
    }
    public SalesRegionRequest<T> withNameGreaterThan(String name){
       return withName(Operator.GREATER_THAN, name);
    }

    public SalesRegionRequest<T> withNameGreaterThanOrEqualTo(String name){
       return withName(Operator.GREATER_THAN_OR_EQUAL, name);
    }

    public SalesRegionRequest<T> withNameLessThan(String name){
       return withName(Operator.LESS_THAN, name);
    }

    public SalesRegionRequest<T> withNameLessThanOrEqualTo(String name){
       return withName(Operator.LESS_THAN_OR_EQUAL, name);
    }

    public SalesRegionRequest<T> withNameBetween(String startOfName, String endOfName){
       return withName(Operator.BETWEEN, startOfName, endOfName);
    }
    public SalesRegionRequest<T> withNameStartingWith(String name){
       return withName(Operator.BEGIN_WITH, name);
    }
    public SalesRegionRequest<T> withNameContaining(String name){
       return withName(Operator.CONTAIN, name);
    }

    public SalesRegionRequest<T> withNameNotContaining(String name){
       return withName(Operator.NOT_CONTAIN, name);
    }

    public SalesRegionRequest<T> withNameNotStartingWith(String name){
       return withName(Operator.NOT_BEGIN_WITH, name);
    }

    public SalesRegionRequest<T> withNameEndingWith(String name){
       return withName(Operator.END_WITH, name);
    }

    public SalesRegionRequest<T> withNameNotEndingWith(String name){
       return withName(Operator.NOT_END_WITH, name);
    }

    public SalesRegionRequest<T> withNameIs(String name){
       return withName(Operator.EQUAL, name);
    }

    public SalesRegionRequest<T> withNameSoundingLike(String name){
       return withName(Operator.SOUNDS_LIKE, name);
    }



    public SalesRegionRequest<T> filterByCreateTime(LocalDateTime... createTime){
      if (createTime == null || createTime.length == 0) {
        throw new IllegalArgumentException("filterByCreateTime parameter createTime cannot be empty");
      }
      return appendSearchCriteria(createCreateTimeCriteria(Operator.EQUAL, (Object[])createTime));
    }

    public SalesRegionRequest<T> withCreateTime(Operator operator, Object... values){
       return appendSearchCriteria(createCreateTimeCriteria(operator, values));
    }

    public SalesRegionRequest<T> withCreateTimeIsUnknown(){
       return withCreateTime(Operator.IS_NULL);
    }

    public SalesRegionRequest<T> withCreateTimeIsKnown(){
       return withCreateTime(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createCreateTimeCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesRegion.CREATE_TIME_PROPERTY, operator, values);
    }

    public SalesRegionRequest<T> withCreateTimeIs(LocalDateTime createTime){
       return withCreateTime(Operator.EQUAL, createTime);
    }

    public SalesRegionRequest<T> withCreateTimeIsNot(LocalDateTime createTime){
       return withCreateTime(Operator.NOT_EQUAL, createTime);
    }

    public SalesRegionRequest<T> withCreateTimeIn(LocalDateTime... createTime){
       return withCreateTime(Operator.IN, (Object[])createTime);
    }

    public SalesRegionRequest<T> withCreateTimeNotIn(LocalDateTime... createTime){
       return withCreateTime(Operator.NOT_IN, (Object[])createTime);
    }
    public SalesRegionRequest<T> withCreateTimeGreaterThan(LocalDateTime createTime){
       return withCreateTime(Operator.GREATER_THAN, createTime);
    }

    public SalesRegionRequest<T> withCreateTimeGreaterThanOrEqualTo(LocalDateTime createTime){
       return withCreateTime(Operator.GREATER_THAN_OR_EQUAL, createTime);
    }

    public SalesRegionRequest<T> withCreateTimeLessThan(LocalDateTime createTime){
       return withCreateTime(Operator.LESS_THAN, createTime);
    }

    public SalesRegionRequest<T> withCreateTimeLessThanOrEqualTo(LocalDateTime createTime){
       return withCreateTime(Operator.LESS_THAN_OR_EQUAL, createTime);
    }

    public SalesRegionRequest<T> withCreateTimeBetween(LocalDateTime startOfCreateTime, LocalDateTime endOfCreateTime){
       return withCreateTime(Operator.BETWEEN, startOfCreateTime, endOfCreateTime);
    }
    public SalesRegionRequest<T> withCreateTimeBefore(LocalDateTime createTime){
       return withCreateTime(Operator.LESS_THAN, createTime);
    }

    public SalesRegionRequest<T> withCreateTimeBefore(Date createTime){
       return withCreateTime(Operator.LESS_THAN, createTime);
    }

    public SalesRegionRequest<T> withCreateTimeAfter(LocalDateTime createTime){
       return withCreateTime(Operator.GREATER_THAN, createTime);
    }

    public SalesRegionRequest<T> withCreateTimeAfter(Date createTime){
       return withCreateTime(Operator.GREATER_THAN, createTime);
    }

    public SalesRegionRequest<T> withCreateTimeBetween(Date startOfCreateTime, Date endOfCreateTime){
       return withCreateTime(Operator.BETWEEN, startOfCreateTime, endOfCreateTime);
    }




    public SalesRegionRequest<T> filterByUpdateTime(LocalDateTime... updateTime){
      if (updateTime == null || updateTime.length == 0) {
        throw new IllegalArgumentException("filterByUpdateTime parameter updateTime cannot be empty");
      }
      return appendSearchCriteria(createUpdateTimeCriteria(Operator.EQUAL, (Object[])updateTime));
    }

    public SalesRegionRequest<T> withUpdateTime(Operator operator, Object... values){
       return appendSearchCriteria(createUpdateTimeCriteria(operator, values));
    }

    public SalesRegionRequest<T> withUpdateTimeIsUnknown(){
       return withUpdateTime(Operator.IS_NULL);
    }

    public SalesRegionRequest<T> withUpdateTimeIsKnown(){
       return withUpdateTime(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createUpdateTimeCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesRegion.UPDATE_TIME_PROPERTY, operator, values);
    }

    public SalesRegionRequest<T> withUpdateTimeIs(LocalDateTime updateTime){
       return withUpdateTime(Operator.EQUAL, updateTime);
    }

    public SalesRegionRequest<T> withUpdateTimeIsNot(LocalDateTime updateTime){
       return withUpdateTime(Operator.NOT_EQUAL, updateTime);
    }

    public SalesRegionRequest<T> withUpdateTimeIn(LocalDateTime... updateTime){
       return withUpdateTime(Operator.IN, (Object[])updateTime);
    }

    public SalesRegionRequest<T> withUpdateTimeNotIn(LocalDateTime... updateTime){
       return withUpdateTime(Operator.NOT_IN, (Object[])updateTime);
    }
    public SalesRegionRequest<T> withUpdateTimeGreaterThan(LocalDateTime updateTime){
       return withUpdateTime(Operator.GREATER_THAN, updateTime);
    }

    public SalesRegionRequest<T> withUpdateTimeGreaterThanOrEqualTo(LocalDateTime updateTime){
       return withUpdateTime(Operator.GREATER_THAN_OR_EQUAL, updateTime);
    }

    public SalesRegionRequest<T> withUpdateTimeLessThan(LocalDateTime updateTime){
       return withUpdateTime(Operator.LESS_THAN, updateTime);
    }

    public SalesRegionRequest<T> withUpdateTimeLessThanOrEqualTo(LocalDateTime updateTime){
       return withUpdateTime(Operator.LESS_THAN_OR_EQUAL, updateTime);
    }

    public SalesRegionRequest<T> withUpdateTimeBetween(LocalDateTime startOfUpdateTime, LocalDateTime endOfUpdateTime){
       return withUpdateTime(Operator.BETWEEN, startOfUpdateTime, endOfUpdateTime);
    }
    public SalesRegionRequest<T> withUpdateTimeBefore(LocalDateTime updateTime){
       return withUpdateTime(Operator.LESS_THAN, updateTime);
    }

    public SalesRegionRequest<T> withUpdateTimeBefore(Date updateTime){
       return withUpdateTime(Operator.LESS_THAN, updateTime);
    }

    public SalesRegionRequest<T> withUpdateTimeAfter(LocalDateTime updateTime){
       return withUpdateTime(Operator.GREATER_THAN, updateTime);
    }

    public SalesRegionRequest<T> withUpdateTimeAfter(Date updateTime){
       return withUpdateTime(Operator.GREATER_THAN, updateTime);
    }

    public SalesRegionRequest<T> withUpdateTimeBetween(Date startOfUpdateTime, Date endOfUpdateTime){
       return withUpdateTime(Operator.BETWEEN, startOfUpdateTime, endOfUpdateTime);
    }




    public SalesRegionRequest<T> filterByVersion(Long... version){
      if (version == null || version.length == 0) {
        throw new IllegalArgumentException("filterByVersion parameter version cannot be empty");
      }
      return appendSearchCriteria(createVersionCriteria(Operator.EQUAL, (Object[])version));
    }

    public SalesRegionRequest<T> withVersion(Operator operator, Object... values){
       return appendSearchCriteria(createVersionCriteria(operator, values));
    }

    public SalesRegionRequest<T> withVersionIsUnknown(){
       return withVersion(Operator.IS_NULL);
    }

    public SalesRegionRequest<T> withVersionIsKnown(){
       return withVersion(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createVersionCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesRegion.VERSION_PROPERTY, operator, values);
    }

    public SalesRegionRequest<T> withVersionIs(Long version){
       return withVersion(Operator.EQUAL, version);
    }

    public SalesRegionRequest<T> withVersionIsNot(Long version){
       return withVersion(Operator.NOT_EQUAL, version);
    }

    public SalesRegionRequest<T> withVersionIn(Long... version){
       return withVersion(Operator.IN, (Object[])version);
    }

    public SalesRegionRequest<T> withVersionNotIn(Long... version){
       return withVersion(Operator.NOT_IN, (Object[])version);
    }
    public SalesRegionRequest<T> withVersionGreaterThan(Long version){
       return withVersion(Operator.GREATER_THAN, version);
    }

    public SalesRegionRequest<T> withVersionGreaterThanOrEqualTo(Long version){
       return withVersion(Operator.GREATER_THAN_OR_EQUAL, version);
    }

    public SalesRegionRequest<T> withVersionLessThan(Long version){
       return withVersion(Operator.LESS_THAN, version);
    }

    public SalesRegionRequest<T> withVersionLessThanOrEqualTo(Long version){
       return withVersion(Operator.LESS_THAN_OR_EQUAL, version);
    }

    public SalesRegionRequest<T> withVersionBetween(Long startOfVersion, Long endOfVersion){
       return withVersion(Operator.BETWEEN, startOfVersion, endOfVersion);
    }


    public SalesRegionRequest<T> withRetailStoreListMatching(RetailStoreRequest retailStoreRequest){
        return appendSearchCriteria(new SubQuerySearchCriteria(SalesRegion.ID_PROPERTY, retailStoreRequest, RetailStore.SALES_REGION_PROPERTY));
    }

    public SalesRegionRequest<T> withoutRetailStoreListMatching(RetailStoreRequest retailStoreRequest){
        return appendSearchCriteria(SearchCriteria.not(new SubQuerySearchCriteria(SalesRegion.ID_PROPERTY, retailStoreRequest, RetailStore.SALES_REGION_PROPERTY)));
    }

    public SalesRegionRequest<T> haveRetailStores(){
        return withRetailStoreListMatching(Q.retailStores().unlimited());
    }

    public SalesRegionRequest<T> haveNoRetailStores(){
        return withoutRetailStoreListMatching(Q.retailStores().unlimited());
    }

    public SalesRegionRequest<T> count(){
        super.count();
        setPageCountOperation(io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.NAMED_COUNT, "count", null, null));
        return this;
    }
    public SalesRegionRequest<T> countAs(String retName){
        super.count(retName);
        setPageCountOperation(io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.NAMED_COUNT, "countAs", retName, null));
        return this;
    }
    public SalesRegionRequest<T> groupByRetailGroupWithDetails(){
       return groupByRetailGroupWithDetails(Q.retailGroups().unlimited());
    }

    public SalesRegionRequest<T> groupByRetailGroupWithDetails(RetailGroupRequest subRequest){
       aggregate(SalesRegion.RETAIL_GROUP_PROPERTY, subRequest);
       return this;
    }






    public SalesRegionRequest<T> countDistinctId(){
        return countDistinctIdAs("id_distinct_count");
    }

    public SalesRegionRequest<T> countDistinctIdAs(String alias){
        super.countDistinctProperty(alias, SalesRegion.ID_PROPERTY);
        return this;
    }
    public SalesRegionRequest<T> countDistinctRetailGroup(){
        return countDistinctRetailGroupAs("retail_group_distinct_count");
    }

    public SalesRegionRequest<T> countDistinctRetailGroupAs(String alias){
        super.countDistinctProperty(alias, SalesRegion.RETAIL_GROUP_PROPERTY);
        return this;
    }
    public SalesRegionRequest<T> countDistinctRegionCode(){
        return countDistinctRegionCodeAs("region_code_distinct_count");
    }

    public SalesRegionRequest<T> countDistinctRegionCodeAs(String alias){
        super.countDistinctProperty(alias, SalesRegion.REGION_CODE_PROPERTY);
        return this;
    }
    public SalesRegionRequest<T> countDistinctName(){
        return countDistinctNameAs("name_distinct_count");
    }

    public SalesRegionRequest<T> countDistinctNameAs(String alias){
        super.countDistinctProperty(alias, SalesRegion.NAME_PROPERTY);
        return this;
    }
    public SalesRegionRequest<T> countDistinctCreateTime(){
        return countDistinctCreateTimeAs("create_time_distinct_count");
    }

    public SalesRegionRequest<T> countDistinctCreateTimeAs(String alias){
        super.countDistinctProperty(alias, SalesRegion.CREATE_TIME_PROPERTY);
        return this;
    }
    public SalesRegionRequest<T> countDistinctUpdateTime(){
        return countDistinctUpdateTimeAs("update_time_distinct_count");
    }

    public SalesRegionRequest<T> countDistinctUpdateTimeAs(String alias){
        super.countDistinctProperty(alias, SalesRegion.UPDATE_TIME_PROPERTY);
        return this;
    }
    public SalesRegionRequest<T> countDistinctVersion(){
        return countDistinctVersionAs("version_distinct_count");
    }

    public SalesRegionRequest<T> countDistinctVersionAs(String alias){
        super.countDistinctProperty(alias, SalesRegion.VERSION_PROPERTY);
        return this;
    }
    public SalesRegionRequest<T> groupByRetailStoresWithDetails(RetailStoreRequest subRequest){
       aggregate(SalesRegion.RETAIL_STORE_LIST_PROPERTY, subRequest);
       return this;
    }

    public SalesRegionRequest<T> groupById(){
       groupBy(SalesRegion.ID_PROPERTY);
       return this;
    }

    public SalesRegionRequest<T> groupByIdAs(String retName){
       groupBy(retName, SalesRegion.ID_PROPERTY);
       return this;
    }

    public SalesRegionRequest<T> groupByIdWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesRegion.ID_PROPERTY, function);
       return this;
    }
    public SalesRegionRequest<T> groupByRetailGroupWith(RetailGroupRequest subRequest){
       groupBy(SalesRegion.RETAIL_GROUP_PROPERTY, subRequest,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "groupByRetailGroupWith", null, "retail_group"));
       return this;
    }
    public SalesRegionRequest<T> groupByRetailGroup(){
       groupBy(SalesRegion.RETAIL_GROUP_PROPERTY);
       return this;
    }

    public SalesRegionRequest<T> groupByRetailGroupAs(String retName){
       groupBy(retName, SalesRegion.RETAIL_GROUP_PROPERTY);
       return this;
    }

    public SalesRegionRequest<T> groupByRetailGroupWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesRegion.RETAIL_GROUP_PROPERTY, function);
       return this;
    }

    public SalesRegionRequest<T> groupByRegionCode(){
       groupBy(SalesRegion.REGION_CODE_PROPERTY);
       return this;
    }

    public SalesRegionRequest<T> groupByRegionCodeAs(String retName){
       groupBy(retName, SalesRegion.REGION_CODE_PROPERTY);
       return this;
    }

    public SalesRegionRequest<T> groupByRegionCodeWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesRegion.REGION_CODE_PROPERTY, function);
       return this;
    }

    public SalesRegionRequest<T> groupByName(){
       groupBy(SalesRegion.NAME_PROPERTY);
       return this;
    }

    public SalesRegionRequest<T> groupByNameAs(String retName){
       groupBy(retName, SalesRegion.NAME_PROPERTY);
       return this;
    }

    public SalesRegionRequest<T> groupByNameWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesRegion.NAME_PROPERTY, function);
       return this;
    }

    public SalesRegionRequest<T> groupByCreateTime(){
       groupBy(SalesRegion.CREATE_TIME_PROPERTY);
       return this;
    }

    public SalesRegionRequest<T> groupByCreateTimeAs(String retName){
       groupBy(retName, SalesRegion.CREATE_TIME_PROPERTY);
       return this;
    }

    public SalesRegionRequest<T> groupByCreateTimeWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesRegion.CREATE_TIME_PROPERTY, function);
       return this;
    }

    public SalesRegionRequest<T> groupByUpdateTime(){
       groupBy(SalesRegion.UPDATE_TIME_PROPERTY);
       return this;
    }

    public SalesRegionRequest<T> groupByUpdateTimeAs(String retName){
       groupBy(retName, SalesRegion.UPDATE_TIME_PROPERTY);
       return this;
    }

    public SalesRegionRequest<T> groupByUpdateTimeWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesRegion.UPDATE_TIME_PROPERTY, function);
       return this;
    }

    public SalesRegionRequest<T> groupByVersion(){
       groupBy(SalesRegion.VERSION_PROPERTY);
       return this;
    }

    public SalesRegionRequest<T> groupByVersionAs(String retName){
       groupBy(retName, SalesRegion.VERSION_PROPERTY);
       return this;
    }

    public SalesRegionRequest<T> groupByVersionWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesRegion.VERSION_PROPERTY, function);
       return this;
    }



    public SalesRegionRequest<T> orderByIdAscending(){
       addOrderByAscending(SalesRegion.ID_PROPERTY);
       return this;
    }

    public SalesRegionRequest<T> orderByIdDescending(){
       addOrderByDescending(SalesRegion.ID_PROPERTY);
       return this;
    }

    public SalesRegionRequest<T> orderByRetailGroupAscending(){
       addOrderByAscending(SalesRegion.RETAIL_GROUP_PROPERTY);
       return this;
    }

    public SalesRegionRequest<T> orderByRetailGroupDescending(){
       addOrderByDescending(SalesRegion.RETAIL_GROUP_PROPERTY);
       return this;
    }

    public SalesRegionRequest<T> orderByRegionCodeAscending(){
       addOrderByAscending(SalesRegion.REGION_CODE_PROPERTY);
       return this;
    }

    public SalesRegionRequest<T> orderByRegionCodeDescending(){
       addOrderByDescending(SalesRegion.REGION_CODE_PROPERTY);
       return this;
    }
    public SalesRegionRequest<T> orderByRegionCodeAscendingUsingGBK(){
       addOrderByAscendingUsingGBK(SalesRegion.REGION_CODE_PROPERTY);
       return this;
    }

    public SalesRegionRequest<T> orderByRegionCodeDescendingUsingGBK(){
       addOrderByDescendingUsingGBK(SalesRegion.REGION_CODE_PROPERTY);
       return this;
    }
    public SalesRegionRequest<T> orderByNameAscending(){
       addOrderByAscending(SalesRegion.NAME_PROPERTY);
       return this;
    }

    public SalesRegionRequest<T> orderByNameDescending(){
       addOrderByDescending(SalesRegion.NAME_PROPERTY);
       return this;
    }
    public SalesRegionRequest<T> orderByNameAscendingUsingGBK(){
       addOrderByAscendingUsingGBK(SalesRegion.NAME_PROPERTY);
       return this;
    }

    public SalesRegionRequest<T> orderByNameDescendingUsingGBK(){
       addOrderByDescendingUsingGBK(SalesRegion.NAME_PROPERTY);
       return this;
    }
    public SalesRegionRequest<T> orderByCreateTimeAscending(){
       addOrderByAscending(SalesRegion.CREATE_TIME_PROPERTY);
       return this;
    }

    public SalesRegionRequest<T> orderByCreateTimeDescending(){
       addOrderByDescending(SalesRegion.CREATE_TIME_PROPERTY);
       return this;
    }

    public SalesRegionRequest<T> orderByUpdateTimeAscending(){
       addOrderByAscending(SalesRegion.UPDATE_TIME_PROPERTY);
       return this;
    }

    public SalesRegionRequest<T> orderByUpdateTimeDescending(){
       addOrderByDescending(SalesRegion.UPDATE_TIME_PROPERTY);
       return this;
    }

    public SalesRegionRequest<T> orderByVersionAscending(){
       addOrderByAscending(SalesRegion.VERSION_PROPERTY);
       return this;
    }

    public SalesRegionRequest<T> orderByVersionDescending(){
       addOrderByDescending(SalesRegion.VERSION_PROPERTY);
       return this;
    }


    public SalesRegionRequest<T> statsFromRetailStoresAs(String name, RetailStoreRequest subRequest){
       return statsFromRetailStoresAs(name, subRequest, false);
    }

    public SalesRegionRequest<T> statsFromRetailStoresAs(String name, RetailStoreRequest subRequest, boolean singleResult){
       addRelationAggregate(name, subRequest, RetailStore.SALES_REGION_PROPERTY, singleResult,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "statsFromRetailStoresAs", name, SalesRegion.RETAIL_STORE_LIST_PROPERTY));
       return this;
    }

    public SalesRegionRequest<T> statsFromRetailStores(RetailStoreRequest subRequest){
       return statsFromRetailStoresAs(REFINEMENTS, subRequest);
    }
    public RetailGroupRequest rollUpToRetailGroup(){
       RetailGroupRequest retailGroup = Q.retailGroups().unlimited();
       this.internalRollUpTo("retail_group", retailGroup,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "rollUpToRetailGroup", null, "retail_group"));
       return retailGroup;
    }






    public SalesRegionRequest<T> countRetailStores(){
        addRelationCount("Count", Q.retailStores().unlimited(), RetailStore.SALES_REGION_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countRetailStores", null, SalesRegion.RETAIL_STORE_LIST_PROPERTY));
        return this;
    }

    public SalesRegionRequest<T> countRetailStoresAs(String name){
        addRelationCount(name, Q.retailStores().unlimited(), RetailStore.SALES_REGION_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countRetailStoresAs", name, SalesRegion.RETAIL_STORE_LIST_PROPERTY));
        return this;
    }

    public SalesRegionRequest<T> countRetailStoresWith(String name, RetailStoreRequest subRequest){
        addRelationCount(name, subRequest, RetailStore.SALES_REGION_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countRetailStoresWith", name, SalesRegion.RETAIL_STORE_LIST_PROPERTY));
        return this;
    }
    public SalesRegionRequest<T> minFloorSqmOfRetailStores(){
        addRelationScalarAggregate("minFloorSqmOfRetailStores", Q.retailStores().unlimited(),
            RetailStore.SALES_REGION_PROPERTY, RetailStore.FLOOR_SQM_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minFloorSqmOfRetailStores", null, SalesRegion.RETAIL_STORE_LIST_PROPERTY));
        return this;
    }

    public SalesRegionRequest<T> minFloorSqmOfRetailStoresAs(String name){
        return minFloorSqmOfRetailStoresAs(name, Q.retailStores().unlimited());
    }

    public SalesRegionRequest<T> minFloorSqmOfRetailStoresAs(String name, RetailStoreRequest subRequest){
        addRelationScalarAggregate(name, subRequest, RetailStore.SALES_REGION_PROPERTY,
            RetailStore.FLOOR_SQM_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minFloorSqmOfRetailStoresAs", name, SalesRegion.RETAIL_STORE_LIST_PROPERTY));
        return this;
    }
    public SalesRegionRequest<T> maxFloorSqmOfRetailStores(){
        addRelationScalarAggregate("maxFloorSqmOfRetailStores", Q.retailStores().unlimited(),
            RetailStore.SALES_REGION_PROPERTY, RetailStore.FLOOR_SQM_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxFloorSqmOfRetailStores", null, SalesRegion.RETAIL_STORE_LIST_PROPERTY));
        return this;
    }

    public SalesRegionRequest<T> maxFloorSqmOfRetailStoresAs(String name){
        return maxFloorSqmOfRetailStoresAs(name, Q.retailStores().unlimited());
    }

    public SalesRegionRequest<T> maxFloorSqmOfRetailStoresAs(String name, RetailStoreRequest subRequest){
        addRelationScalarAggregate(name, subRequest, RetailStore.SALES_REGION_PROPERTY,
            RetailStore.FLOOR_SQM_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxFloorSqmOfRetailStoresAs", name, SalesRegion.RETAIL_STORE_LIST_PROPERTY));
        return this;
    }
    public SalesRegionRequest<T> sumFloorSqmOfRetailStores(){
        addRelationScalarAggregate("sumFloorSqmOfRetailStores", Q.retailStores().unlimited(),
            RetailStore.SALES_REGION_PROPERTY, RetailStore.FLOOR_SQM_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumFloorSqmOfRetailStores", null, SalesRegion.RETAIL_STORE_LIST_PROPERTY));
        return this;
    }

    public SalesRegionRequest<T> sumFloorSqmOfRetailStoresAs(String name){
        return sumFloorSqmOfRetailStoresAs(name, Q.retailStores().unlimited());
    }

    public SalesRegionRequest<T> sumFloorSqmOfRetailStoresAs(String name, RetailStoreRequest subRequest){
        addRelationScalarAggregate(name, subRequest, RetailStore.SALES_REGION_PROPERTY,
            RetailStore.FLOOR_SQM_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumFloorSqmOfRetailStoresAs", name, SalesRegion.RETAIL_STORE_LIST_PROPERTY));
        return this;
    }
    public SalesRegionRequest<T> avgFloorSqmOfRetailStores(){
        addRelationScalarAggregate("avgFloorSqmOfRetailStores", Q.retailStores().unlimited(),
            RetailStore.SALES_REGION_PROPERTY, RetailStore.FLOOR_SQM_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgFloorSqmOfRetailStores", null, SalesRegion.RETAIL_STORE_LIST_PROPERTY));
        return this;
    }

    public SalesRegionRequest<T> avgFloorSqmOfRetailStoresAs(String name){
        return avgFloorSqmOfRetailStoresAs(name, Q.retailStores().unlimited());
    }

    public SalesRegionRequest<T> avgFloorSqmOfRetailStoresAs(String name, RetailStoreRequest subRequest){
        addRelationScalarAggregate(name, subRequest, RetailStore.SALES_REGION_PROPERTY,
            RetailStore.FLOOR_SQM_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgFloorSqmOfRetailStoresAs", name, SalesRegion.RETAIL_STORE_LIST_PROPERTY));
        return this;
    }
    public SalesRegionRequest<T> standardDeviationFloorSqmOfRetailStores(){
        addRelationScalarAggregate("stdDevFloorSqmOfRetailStores", Q.retailStores().unlimited(),
            RetailStore.SALES_REGION_PROPERTY, RetailStore.FLOOR_SQM_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationFloorSqmOfRetailStores", null, SalesRegion.RETAIL_STORE_LIST_PROPERTY));
        return this;
    }

    public SalesRegionRequest<T> standardDeviationFloorSqmOfRetailStoresAs(String name){
        return standardDeviationFloorSqmOfRetailStoresAs(name, Q.retailStores().unlimited());
    }

    public SalesRegionRequest<T> standardDeviationFloorSqmOfRetailStoresAs(String name, RetailStoreRequest subRequest){
        addRelationScalarAggregate(name, subRequest, RetailStore.SALES_REGION_PROPERTY,
            RetailStore.FLOOR_SQM_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationFloorSqmOfRetailStoresAs", name, SalesRegion.RETAIL_STORE_LIST_PROPERTY));
        return this;
    }
    public SalesRegionRequest<T> squareRootOfPopulationStandardDeviationFloorSqmOfRetailStores(){
        addRelationScalarAggregate("stdDevPopFloorSqmOfRetailStores", Q.retailStores().unlimited(),
            RetailStore.SALES_REGION_PROPERTY, RetailStore.FLOOR_SQM_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationFloorSqmOfRetailStores", null, SalesRegion.RETAIL_STORE_LIST_PROPERTY));
        return this;
    }

    public SalesRegionRequest<T> squareRootOfPopulationStandardDeviationFloorSqmOfRetailStoresAs(String name){
        return squareRootOfPopulationStandardDeviationFloorSqmOfRetailStoresAs(name, Q.retailStores().unlimited());
    }

    public SalesRegionRequest<T> squareRootOfPopulationStandardDeviationFloorSqmOfRetailStoresAs(String name, RetailStoreRequest subRequest){
        addRelationScalarAggregate(name, subRequest, RetailStore.SALES_REGION_PROPERTY,
            RetailStore.FLOOR_SQM_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationFloorSqmOfRetailStoresAs", name, SalesRegion.RETAIL_STORE_LIST_PROPERTY));
        return this;
    }
    public SalesRegionRequest<T> sampleVarianceFloorSqmOfRetailStores(){
        addRelationScalarAggregate("varSampFloorSqmOfRetailStores", Q.retailStores().unlimited(),
            RetailStore.SALES_REGION_PROPERTY, RetailStore.FLOOR_SQM_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceFloorSqmOfRetailStores", null, SalesRegion.RETAIL_STORE_LIST_PROPERTY));
        return this;
    }

    public SalesRegionRequest<T> sampleVarianceFloorSqmOfRetailStoresAs(String name){
        return sampleVarianceFloorSqmOfRetailStoresAs(name, Q.retailStores().unlimited());
    }

    public SalesRegionRequest<T> sampleVarianceFloorSqmOfRetailStoresAs(String name, RetailStoreRequest subRequest){
        addRelationScalarAggregate(name, subRequest, RetailStore.SALES_REGION_PROPERTY,
            RetailStore.FLOOR_SQM_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceFloorSqmOfRetailStoresAs", name, SalesRegion.RETAIL_STORE_LIST_PROPERTY));
        return this;
    }
    public SalesRegionRequest<T> samplePopulationVarianceFloorSqmOfRetailStores(){
        addRelationScalarAggregate("varPopFloorSqmOfRetailStores", Q.retailStores().unlimited(),
            RetailStore.SALES_REGION_PROPERTY, RetailStore.FLOOR_SQM_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceFloorSqmOfRetailStores", null, SalesRegion.RETAIL_STORE_LIST_PROPERTY));
        return this;
    }

    public SalesRegionRequest<T> samplePopulationVarianceFloorSqmOfRetailStoresAs(String name){
        return samplePopulationVarianceFloorSqmOfRetailStoresAs(name, Q.retailStores().unlimited());
    }

    public SalesRegionRequest<T> samplePopulationVarianceFloorSqmOfRetailStoresAs(String name, RetailStoreRequest subRequest){
        addRelationScalarAggregate(name, subRequest, RetailStore.SALES_REGION_PROPERTY,
            RetailStore.FLOOR_SQM_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceFloorSqmOfRetailStoresAs", name, SalesRegion.RETAIL_STORE_LIST_PROPERTY));
        return this;
    }

   public SalesRegionRequest<T> facetByRetailGroupAs(String facetName, RetailGroupRequest retailGroup){
       return facetByRetailGroupAs(facetName, retailGroup, true);
   }

   public SalesRegionRequest<T> facetByRetailGroupAs(String facetName, RetailGroupRequest retailGroup, boolean includeAllFacets){
       addFacet(facetName, SalesRegion.RETAIL_GROUP_PROPERTY, retailGroup, includeAllFacets,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.FACET, "facetByRetailGroupAs", facetName, SalesRegion.RETAIL_GROUP_PROPERTY));
       return this;
   }


    /**
     * get topN records
     * @param topN  records number
     */
    public SalesRegionRequest<T> top(int topN) {
        super.top(topN);
        return this;
    }

    /** Cross-runtime bounded-query alias. */
    public SalesRegionRequest<T> limit(int limit) {
        return top(limit);
    }

    /**
     * get records from offset(inclusive) to offset+size(exclusive)
     * @param offset record offset
     * @param size records number
     */
    public SalesRegionRequest<T> offset(int offset, int size) {
        super.offset(offset, size);
        return this;
    }

    /**
     * retrieve all records
     */
    public SalesRegionRequest<T> unlimited() {
        super.unlimited();
        return this;
    }

    /**
     * get records of one page
     * @param pageNumber page number(1-based)
     * @param pageSize page size
     */
    public SalesRegionRequest<T> page(int pageNumber, int pageSize) {
        int offset = (pageNumber - 1) * pageSize;
        return offset(offset, pageSize);
   }

    /**
     * get records of one page, default page size is 10
     * @param pageNumber page number(1-based)
     */
    public SalesRegionRequest<T> page(int pageNumber) {
        return page(pageNumber, 10);
   }
}