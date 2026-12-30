
package com.example.retailinsightservice.productcategory;

import com.example.retailinsightservice.Q;
import com.example.retailinsightservice.retailgroup.RetailGroup;
import com.example.retailinsightservice.retailgroup.RetailGroupRequest;
import com.example.retailinsightservice.stockitem.StockItem;
import com.example.retailinsightservice.stockitem.StockItemRequest;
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

public class ProductCategoryRequest<T extends ProductCategory> extends BaseRequest<T> {

    /**
     * @deprecated AI agents and business code must use the generated Q facade
     *             instead of constructing request builders directly.
     */
    @Deprecated
    @SuppressWarnings("unchecked")
    public ProductCategoryRequest(Class<T> returnType){
        this(returnType, () -> (T) new ProductCategory());
    }

    protected ProductCategoryRequest(Class<T> returnType, java.util.function.Supplier<? extends T> factory){
        super(returnType, factory);
        selectId();
        selectVersion();
    }

    public ProductCategoryRequest<T> comment(String comment){
         super.internalComment(comment);
         return this;
    }

    /** Independent query graph; ordinary roll-up handles remain live. */
    @Override
    @SuppressWarnings("unchecked")
    public ProductCategoryRequest<T> copy(){
        return (ProductCategoryRequest<T>) super.copy();
    }

    @Override
    @SuppressWarnings("unchecked")
    protected io.teaql.core.BaseRequest<T> internalCopyTarget(){
        return new ProductCategoryRequest<>((Class<T>) returnType(), this::internalNewEntity);
    }

    // purpose() 继承自 BaseRequest，返回 ExecutableRequest（终结方法）

    public ProductCategoryRequest<T> returnType(Class<? extends T> returnType){
        super.setReturnType(returnType);
        return this;
    }

    public ProductCategoryRequest<T> enableAggregationCache(long cacheExpiredMillis){
        super.enableAggregationCache();
        super.aggregateCacheTime(cacheExpiredMillis);
        return this;
    }

    public ProductCategoryRequest<T> enableAggregationCache(){
        return enableAggregationCache(0l);
    }


    public ProductCategoryRequest<T> propagateAggregationCache(long cacheExpiredMillis){
        super.propagateAggregationCache(cacheExpiredMillis);
        return this;
    }

    /**
     * Accept best-effort stateful seek optimization for browsing consecutive pages.
     * Do not use this for business processing that must visit every row exactly once.
     */
    public ProductCategoryRequest<T> optimizeForContinuousPageFetch(){
        super.optimizeForContinuousPageFetch();
        return this;
    }

    public ProductCategoryRequest<T> optimizeForContinuousPageFetch(String namespace, int ttlSeconds){
        super.optimizeForContinuousPageFetch(namespace, ttlSeconds);
        return this;
    }

    public ProductCategoryRequest<T> optimizePaginationWithIdSet(){
        super.optimizePaginationWithIdSet();
        return this;
    }

    public ProductCategoryRequest<T> optimizePaginationWithIdSet(
            String namespace, int ttlSeconds, int maxIds){
        super.optimizePaginationWithIdSet(namespace, ttlSeconds, maxIds);
        return this;
    }

    public ProductCategoryRequest<T> topNProbeParentThreshold(int threshold){
        super.topNProbeParentThreshold(threshold);
        return this;
    }

    public ProductCategoryRequest<T> appendSearchCriteria(SearchCriteria searchCriteria){
        return (ProductCategoryRequest<T>)super.appendSearchCriteria(searchCriteria);
    }

    public ProductCategoryRequest<T> filter(String property1, Operator operator, String property2){
        return appendSearchCriteria(new TwoOperatorCriteria(operator, new PropertyReference(property1), new PropertyReference(property2)));
    }


    public ProductCategoryRequest<T> matchingAnyOf(ProductCategoryRequest productCategory){
        super.internalMatchAny(productCategory);
        return this;
    }

    public ProductCategoryRequest<T> matchingIdsOf(ProductCategoryRequest<?> request){
        Objects.requireNonNull(request, "matching request");
        return appendSearchCriteria(new SubQuerySearchCriteria(
                ProductCategory.ID_PROPERTY, request, ProductCategory.ID_PROPERTY));
    }

    public ProductCategoryRequest<T> enhanceChildrenIfNeeded(){
        return this;
    }

    public ProductCategoryRequest<T> withDeletedRows(){
        super.withDeletedRows();
        return this;
    }

    public ProductCategoryRequest<T> deletedRowsOnly(){
        super.deletedRowsOnly();
        return this;
    }

    public ProductCategoryRequest<T> selectSelf(){
        super.selectSelf();
        return selectId().selectRetailGroupIdOnly().selectName().selectCategoryCode().selectCreateTime().selectUpdateTime().selectVersion();
    }

    public ProductCategoryRequest<T> selectSelfFields(){
        return selectSelf();
    }

    public ProductCategoryRequest<T> selectSelfWithoutParent(){
        selectId();
        selectVersion();
        selectProperty(ProductCategory.ID_PROPERTY);
        selectProperty(ProductCategory.RETAIL_GROUP_PROPERTY);
        selectProperty(ProductCategory.NAME_PROPERTY);
        selectProperty(ProductCategory.CATEGORY_CODE_PROPERTY);
        selectProperty(ProductCategory.CREATE_TIME_PROPERTY);
        selectProperty(ProductCategory.UPDATE_TIME_PROPERTY);
        selectProperty(ProductCategory.VERSION_PROPERTY);
        return this;
    }

    public ProductCategoryRequest<T> selectAll(){
        super.selectAll();
        return selectId().selectRetailGroup().selectName().selectCategoryCode().selectCreateTime().selectUpdateTime().selectVersion();
    }

    public ProductCategoryRequest<T> selectChildren(){
        super.selectAny();
        selectStockItemList();
        return selectId().selectRetailGroup().selectName().selectCategoryCode().selectCreateTime().selectUpdateTime().selectVersion();
    }


    public ProductCategoryRequest<T> selectId(){
       selectProperty(ProductCategory.ID_PROPERTY);
       return this;
    }

    /**
     * fill the id with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  id) to fetch id property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public ProductCategoryRequest<T> unselectId(){
       unselectProperty(ProductCategory.ID_PROPERTY);
       return this;
    }
    public ProductCategoryRequest<T> selectRetailGroupIdOnly(){
       selectProperty(ProductCategory.RETAIL_GROUP_PROPERTY);
       return this;
    }

    public ProductCategoryRequest<T> selectRetailGroup(){
        return selectRetailGroupWith(Q.retailGroups().unlimited().selectSelf());
    }

    public ProductCategoryRequest<T> selectRetailGroupWith(RetailGroupRequest retailGroup){
       selectProperty(ProductCategory.RETAIL_GROUP_PROPERTY);
       enhanceRelation(ProductCategory.RETAIL_GROUP_PROPERTY, retailGroup,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectRetailGroupWith", null, ProductCategory.RETAIL_GROUP_PROPERTY));
       return this;
    }

    public ProductCategoryRequest<T> unselectRetailGroup(){
       unselectProperty(ProductCategory.RETAIL_GROUP_PROPERTY);
       return this;
    }
    public ProductCategoryRequest<T> selectName(){
       selectProperty(ProductCategory.NAME_PROPERTY);
       return this;
    }

    /**
     * fill the name with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  name) to fetch name property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public ProductCategoryRequest<T> unselectName(){
       unselectProperty(ProductCategory.NAME_PROPERTY);
       return this;
    }
    public ProductCategoryRequest<T> selectCategoryCode(){
       selectProperty(ProductCategory.CATEGORY_CODE_PROPERTY);
       return this;
    }

    /**
     * fill the categoryCode with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  categoryCode) to fetch categoryCode property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public ProductCategoryRequest<T> unselectCategoryCode(){
       unselectProperty(ProductCategory.CATEGORY_CODE_PROPERTY);
       return this;
    }
    public ProductCategoryRequest<T> selectCreateTime(){
       selectProperty(ProductCategory.CREATE_TIME_PROPERTY);
       return this;
    }

    /**
     * fill the createTime with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  createTime) to fetch createTime property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public ProductCategoryRequest<T> unselectCreateTime(){
       unselectProperty(ProductCategory.CREATE_TIME_PROPERTY);
       return this;
    }
    public ProductCategoryRequest<T> selectUpdateTime(){
       selectProperty(ProductCategory.UPDATE_TIME_PROPERTY);
       return this;
    }

    /**
     * fill the updateTime with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  updateTime) to fetch updateTime property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public ProductCategoryRequest<T> unselectUpdateTime(){
       unselectProperty(ProductCategory.UPDATE_TIME_PROPERTY);
       return this;
    }
    public ProductCategoryRequest<T> selectVersion(){
       selectProperty(ProductCategory.VERSION_PROPERTY);
       return this;
    }

    /**
     * fill the version with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  version) to fetch version property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public ProductCategoryRequest<T> unselectVersion(){
       unselectProperty(ProductCategory.VERSION_PROPERTY);
       return this;
    }
    public ProductCategoryRequest<T> selectStockItemList(){
       return selectStockItemListWith(Q.stockItems().selectSelf());
    }

    public ProductCategoryRequest<T> selectStockItemListWith(StockItemRequest stockItemList){
       enhanceRelation(ProductCategory.STOCK_ITEM_LIST_PROPERTY, stockItemList,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectStockItemListWith", null, ProductCategory.STOCK_ITEM_LIST_PROPERTY));
       return this;
    }

    public ProductCategoryRequest<T> withId(Operator operator, Object... values){
       return appendSearchCriteria(createIdCriteria(operator, values));
    }

    public SearchCriteria createIdCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(ProductCategory.ID_PROPERTY, operator, values);
    }

    public ProductCategoryRequest<T> withIdIsNot(Long id){
       return withId(Operator.NOT_EQUAL, id);
    }

    public ProductCategoryRequest<T> withIdIn(Long... id){
       return withId(Operator.IN, (Object[])id);
    }

    public ProductCategoryRequest<T> withIdNotIn(Long... id){
       return withId(Operator.NOT_IN, (Object[])id);
    }
    public ProductCategoryRequest<T> withIdIs(Long id){
       return withId(Operator.EQUAL, id);
    }



    public ProductCategoryRequest<T> filterByRetailGroup(RetailGroup... retailGroup){
      if (retailGroup == null || retailGroup.length == 0) {
        throw new IllegalArgumentException("filterByRetailGroup parameter retailGroup cannot be empty");
      }
      return appendSearchCriteria(createRetailGroupCriteria(Operator.EQUAL, (Object[])retailGroup));
    }

    public ProductCategoryRequest<T> withRetailGroup(Operator operator, Object... values){
       return appendSearchCriteria(createRetailGroupCriteria(operator, values));
    }

    public ProductCategoryRequest<T> withRetailGroupIsUnknown(){
       return withRetailGroup(Operator.IS_NULL);
    }

    public ProductCategoryRequest<T> withRetailGroupIsKnown(){
       return withRetailGroup(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createRetailGroupCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(ProductCategory.RETAIL_GROUP_PROPERTY, operator, values);
    }

    public ProductCategoryRequest<T> filterByRetailGroup(Long retailGroup){
      if(retailGroup == null){
         return this;
      }
      return withRetailGroup(Operator.EQUAL, retailGroup);
    }
    public ProductCategoryRequest<T> withRetailGroupMatching(RetailGroupRequest retailGroup){
       return appendSearchCriteria(new SubQuerySearchCriteria(ProductCategory.RETAIL_GROUP_PROPERTY, retailGroup, RetailGroup.ID_PROPERTY));
    }

    public ProductCategoryRequest<T> withoutRetailGroupMatching(RetailGroupRequest retailGroup){
       return appendSearchCriteria(SearchCriteria.not(
           new SubQuerySearchCriteria(ProductCategory.RETAIL_GROUP_PROPERTY, retailGroup, RetailGroup.ID_PROPERTY)));
    }

    public ProductCategoryRequest<T> filterByName(String... name){
      if (name == null || name.length == 0) {
        throw new IllegalArgumentException("filterByName parameter name cannot be empty");
      }
      return appendSearchCriteria(createNameCriteria(Operator.EQUAL, (Object[])name));
    }

    public ProductCategoryRequest<T> withName(Operator operator, Object... values){
       return appendSearchCriteria(createNameCriteria(operator, values));
    }

    public ProductCategoryRequest<T> withNameIsUnknown(){
       return withName(Operator.IS_NULL);
    }

    public ProductCategoryRequest<T> withNameIsKnown(){
       return withName(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createNameCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(ProductCategory.NAME_PROPERTY, operator, values);
    }

    public ProductCategoryRequest<T> withNameIsNot(String name){
       return withName(Operator.NOT_EQUAL, name);
    }

    public ProductCategoryRequest<T> withNameIn(String... name){
       return withName(Operator.IN, (Object[])name);
    }

    public ProductCategoryRequest<T> withNameNotIn(String... name){
       return withName(Operator.NOT_IN, (Object[])name);
    }
    public ProductCategoryRequest<T> withNameGreaterThan(String name){
       return withName(Operator.GREATER_THAN, name);
    }

    public ProductCategoryRequest<T> withNameGreaterThanOrEqualTo(String name){
       return withName(Operator.GREATER_THAN_OR_EQUAL, name);
    }

    public ProductCategoryRequest<T> withNameLessThan(String name){
       return withName(Operator.LESS_THAN, name);
    }

    public ProductCategoryRequest<T> withNameLessThanOrEqualTo(String name){
       return withName(Operator.LESS_THAN_OR_EQUAL, name);
    }

    public ProductCategoryRequest<T> withNameBetween(String startOfName, String endOfName){
       return withName(Operator.BETWEEN, startOfName, endOfName);
    }
    public ProductCategoryRequest<T> withNameStartingWith(String name){
       return withName(Operator.BEGIN_WITH, name);
    }
    public ProductCategoryRequest<T> withNameContaining(String name){
       return withName(Operator.CONTAIN, name);
    }

    public ProductCategoryRequest<T> withNameNotContaining(String name){
       return withName(Operator.NOT_CONTAIN, name);
    }

    public ProductCategoryRequest<T> withNameNotStartingWith(String name){
       return withName(Operator.NOT_BEGIN_WITH, name);
    }

    public ProductCategoryRequest<T> withNameEndingWith(String name){
       return withName(Operator.END_WITH, name);
    }

    public ProductCategoryRequest<T> withNameNotEndingWith(String name){
       return withName(Operator.NOT_END_WITH, name);
    }

    public ProductCategoryRequest<T> withNameIs(String name){
       return withName(Operator.EQUAL, name);
    }

    public ProductCategoryRequest<T> withNameSoundingLike(String name){
       return withName(Operator.SOUNDS_LIKE, name);
    }



    public ProductCategoryRequest<T> filterByCategoryCode(String... categoryCode){
      if (categoryCode == null || categoryCode.length == 0) {
        throw new IllegalArgumentException("filterByCategoryCode parameter categoryCode cannot be empty");
      }
      return appendSearchCriteria(createCategoryCodeCriteria(Operator.EQUAL, (Object[])categoryCode));
    }

    public ProductCategoryRequest<T> withCategoryCode(Operator operator, Object... values){
       return appendSearchCriteria(createCategoryCodeCriteria(operator, values));
    }

    public ProductCategoryRequest<T> withCategoryCodeIsUnknown(){
       return withCategoryCode(Operator.IS_NULL);
    }

    public ProductCategoryRequest<T> withCategoryCodeIsKnown(){
       return withCategoryCode(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createCategoryCodeCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(ProductCategory.CATEGORY_CODE_PROPERTY, operator, values);
    }

    public ProductCategoryRequest<T> withCategoryCodeIsNot(String categoryCode){
       return withCategoryCode(Operator.NOT_EQUAL, categoryCode);
    }

    public ProductCategoryRequest<T> withCategoryCodeIn(String... categoryCode){
       return withCategoryCode(Operator.IN, (Object[])categoryCode);
    }

    public ProductCategoryRequest<T> withCategoryCodeNotIn(String... categoryCode){
       return withCategoryCode(Operator.NOT_IN, (Object[])categoryCode);
    }
    public ProductCategoryRequest<T> withCategoryCodeGreaterThan(String categoryCode){
       return withCategoryCode(Operator.GREATER_THAN, categoryCode);
    }

    public ProductCategoryRequest<T> withCategoryCodeGreaterThanOrEqualTo(String categoryCode){
       return withCategoryCode(Operator.GREATER_THAN_OR_EQUAL, categoryCode);
    }

    public ProductCategoryRequest<T> withCategoryCodeLessThan(String categoryCode){
       return withCategoryCode(Operator.LESS_THAN, categoryCode);
    }

    public ProductCategoryRequest<T> withCategoryCodeLessThanOrEqualTo(String categoryCode){
       return withCategoryCode(Operator.LESS_THAN_OR_EQUAL, categoryCode);
    }

    public ProductCategoryRequest<T> withCategoryCodeBetween(String startOfCategoryCode, String endOfCategoryCode){
       return withCategoryCode(Operator.BETWEEN, startOfCategoryCode, endOfCategoryCode);
    }
    public ProductCategoryRequest<T> withCategoryCodeStartingWith(String categoryCode){
       return withCategoryCode(Operator.BEGIN_WITH, categoryCode);
    }
    public ProductCategoryRequest<T> withCategoryCodeContaining(String categoryCode){
       return withCategoryCode(Operator.CONTAIN, categoryCode);
    }

    public ProductCategoryRequest<T> withCategoryCodeNotContaining(String categoryCode){
       return withCategoryCode(Operator.NOT_CONTAIN, categoryCode);
    }

    public ProductCategoryRequest<T> withCategoryCodeNotStartingWith(String categoryCode){
       return withCategoryCode(Operator.NOT_BEGIN_WITH, categoryCode);
    }

    public ProductCategoryRequest<T> withCategoryCodeEndingWith(String categoryCode){
       return withCategoryCode(Operator.END_WITH, categoryCode);
    }

    public ProductCategoryRequest<T> withCategoryCodeNotEndingWith(String categoryCode){
       return withCategoryCode(Operator.NOT_END_WITH, categoryCode);
    }

    public ProductCategoryRequest<T> withCategoryCodeIs(String categoryCode){
       return withCategoryCode(Operator.EQUAL, categoryCode);
    }

    public ProductCategoryRequest<T> withCategoryCodeSoundingLike(String categoryCode){
       return withCategoryCode(Operator.SOUNDS_LIKE, categoryCode);
    }



    public ProductCategoryRequest<T> filterByCreateTime(LocalDateTime... createTime){
      if (createTime == null || createTime.length == 0) {
        throw new IllegalArgumentException("filterByCreateTime parameter createTime cannot be empty");
      }
      return appendSearchCriteria(createCreateTimeCriteria(Operator.EQUAL, (Object[])createTime));
    }

    public ProductCategoryRequest<T> withCreateTime(Operator operator, Object... values){
       return appendSearchCriteria(createCreateTimeCriteria(operator, values));
    }

    public ProductCategoryRequest<T> withCreateTimeIsUnknown(){
       return withCreateTime(Operator.IS_NULL);
    }

    public ProductCategoryRequest<T> withCreateTimeIsKnown(){
       return withCreateTime(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createCreateTimeCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(ProductCategory.CREATE_TIME_PROPERTY, operator, values);
    }

    public ProductCategoryRequest<T> withCreateTimeIs(LocalDateTime createTime){
       return withCreateTime(Operator.EQUAL, createTime);
    }

    public ProductCategoryRequest<T> withCreateTimeIsNot(LocalDateTime createTime){
       return withCreateTime(Operator.NOT_EQUAL, createTime);
    }

    public ProductCategoryRequest<T> withCreateTimeIn(LocalDateTime... createTime){
       return withCreateTime(Operator.IN, (Object[])createTime);
    }

    public ProductCategoryRequest<T> withCreateTimeNotIn(LocalDateTime... createTime){
       return withCreateTime(Operator.NOT_IN, (Object[])createTime);
    }
    public ProductCategoryRequest<T> withCreateTimeGreaterThan(LocalDateTime createTime){
       return withCreateTime(Operator.GREATER_THAN, createTime);
    }

    public ProductCategoryRequest<T> withCreateTimeGreaterThanOrEqualTo(LocalDateTime createTime){
       return withCreateTime(Operator.GREATER_THAN_OR_EQUAL, createTime);
    }

    public ProductCategoryRequest<T> withCreateTimeLessThan(LocalDateTime createTime){
       return withCreateTime(Operator.LESS_THAN, createTime);
    }

    public ProductCategoryRequest<T> withCreateTimeLessThanOrEqualTo(LocalDateTime createTime){
       return withCreateTime(Operator.LESS_THAN_OR_EQUAL, createTime);
    }

    public ProductCategoryRequest<T> withCreateTimeBetween(LocalDateTime startOfCreateTime, LocalDateTime endOfCreateTime){
       return withCreateTime(Operator.BETWEEN, startOfCreateTime, endOfCreateTime);
    }
    public ProductCategoryRequest<T> withCreateTimeBefore(LocalDateTime createTime){
       return withCreateTime(Operator.LESS_THAN, createTime);
    }

    public ProductCategoryRequest<T> withCreateTimeBefore(Date createTime){
       return withCreateTime(Operator.LESS_THAN, createTime);
    }

    public ProductCategoryRequest<T> withCreateTimeAfter(LocalDateTime createTime){
       return withCreateTime(Operator.GREATER_THAN, createTime);
    }

    public ProductCategoryRequest<T> withCreateTimeAfter(Date createTime){
       return withCreateTime(Operator.GREATER_THAN, createTime);
    }

    public ProductCategoryRequest<T> withCreateTimeBetween(Date startOfCreateTime, Date endOfCreateTime){
       return withCreateTime(Operator.BETWEEN, startOfCreateTime, endOfCreateTime);
    }




    public ProductCategoryRequest<T> filterByUpdateTime(LocalDateTime... updateTime){
      if (updateTime == null || updateTime.length == 0) {
        throw new IllegalArgumentException("filterByUpdateTime parameter updateTime cannot be empty");
      }
      return appendSearchCriteria(createUpdateTimeCriteria(Operator.EQUAL, (Object[])updateTime));
    }

    public ProductCategoryRequest<T> withUpdateTime(Operator operator, Object... values){
       return appendSearchCriteria(createUpdateTimeCriteria(operator, values));
    }

    public ProductCategoryRequest<T> withUpdateTimeIsUnknown(){
       return withUpdateTime(Operator.IS_NULL);
    }

    public ProductCategoryRequest<T> withUpdateTimeIsKnown(){
       return withUpdateTime(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createUpdateTimeCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(ProductCategory.UPDATE_TIME_PROPERTY, operator, values);
    }

    public ProductCategoryRequest<T> withUpdateTimeIs(LocalDateTime updateTime){
       return withUpdateTime(Operator.EQUAL, updateTime);
    }

    public ProductCategoryRequest<T> withUpdateTimeIsNot(LocalDateTime updateTime){
       return withUpdateTime(Operator.NOT_EQUAL, updateTime);
    }

    public ProductCategoryRequest<T> withUpdateTimeIn(LocalDateTime... updateTime){
       return withUpdateTime(Operator.IN, (Object[])updateTime);
    }

    public ProductCategoryRequest<T> withUpdateTimeNotIn(LocalDateTime... updateTime){
       return withUpdateTime(Operator.NOT_IN, (Object[])updateTime);
    }
    public ProductCategoryRequest<T> withUpdateTimeGreaterThan(LocalDateTime updateTime){
       return withUpdateTime(Operator.GREATER_THAN, updateTime);
    }

    public ProductCategoryRequest<T> withUpdateTimeGreaterThanOrEqualTo(LocalDateTime updateTime){
       return withUpdateTime(Operator.GREATER_THAN_OR_EQUAL, updateTime);
    }

    public ProductCategoryRequest<T> withUpdateTimeLessThan(LocalDateTime updateTime){
       return withUpdateTime(Operator.LESS_THAN, updateTime);
    }

    public ProductCategoryRequest<T> withUpdateTimeLessThanOrEqualTo(LocalDateTime updateTime){
       return withUpdateTime(Operator.LESS_THAN_OR_EQUAL, updateTime);
    }

    public ProductCategoryRequest<T> withUpdateTimeBetween(LocalDateTime startOfUpdateTime, LocalDateTime endOfUpdateTime){
       return withUpdateTime(Operator.BETWEEN, startOfUpdateTime, endOfUpdateTime);
    }
    public ProductCategoryRequest<T> withUpdateTimeBefore(LocalDateTime updateTime){
       return withUpdateTime(Operator.LESS_THAN, updateTime);
    }

    public ProductCategoryRequest<T> withUpdateTimeBefore(Date updateTime){
       return withUpdateTime(Operator.LESS_THAN, updateTime);
    }

    public ProductCategoryRequest<T> withUpdateTimeAfter(LocalDateTime updateTime){
       return withUpdateTime(Operator.GREATER_THAN, updateTime);
    }

    public ProductCategoryRequest<T> withUpdateTimeAfter(Date updateTime){
       return withUpdateTime(Operator.GREATER_THAN, updateTime);
    }

    public ProductCategoryRequest<T> withUpdateTimeBetween(Date startOfUpdateTime, Date endOfUpdateTime){
       return withUpdateTime(Operator.BETWEEN, startOfUpdateTime, endOfUpdateTime);
    }




    public ProductCategoryRequest<T> filterByVersion(Long... version){
      if (version == null || version.length == 0) {
        throw new IllegalArgumentException("filterByVersion parameter version cannot be empty");
      }
      return appendSearchCriteria(createVersionCriteria(Operator.EQUAL, (Object[])version));
    }

    public ProductCategoryRequest<T> withVersion(Operator operator, Object... values){
       return appendSearchCriteria(createVersionCriteria(operator, values));
    }

    public ProductCategoryRequest<T> withVersionIsUnknown(){
       return withVersion(Operator.IS_NULL);
    }

    public ProductCategoryRequest<T> withVersionIsKnown(){
       return withVersion(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createVersionCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(ProductCategory.VERSION_PROPERTY, operator, values);
    }

    public ProductCategoryRequest<T> withVersionIs(Long version){
       return withVersion(Operator.EQUAL, version);
    }

    public ProductCategoryRequest<T> withVersionIsNot(Long version){
       return withVersion(Operator.NOT_EQUAL, version);
    }

    public ProductCategoryRequest<T> withVersionIn(Long... version){
       return withVersion(Operator.IN, (Object[])version);
    }

    public ProductCategoryRequest<T> withVersionNotIn(Long... version){
       return withVersion(Operator.NOT_IN, (Object[])version);
    }
    public ProductCategoryRequest<T> withVersionGreaterThan(Long version){
       return withVersion(Operator.GREATER_THAN, version);
    }

    public ProductCategoryRequest<T> withVersionGreaterThanOrEqualTo(Long version){
       return withVersion(Operator.GREATER_THAN_OR_EQUAL, version);
    }

    public ProductCategoryRequest<T> withVersionLessThan(Long version){
       return withVersion(Operator.LESS_THAN, version);
    }

    public ProductCategoryRequest<T> withVersionLessThanOrEqualTo(Long version){
       return withVersion(Operator.LESS_THAN_OR_EQUAL, version);
    }

    public ProductCategoryRequest<T> withVersionBetween(Long startOfVersion, Long endOfVersion){
       return withVersion(Operator.BETWEEN, startOfVersion, endOfVersion);
    }


    public ProductCategoryRequest<T> withStockItemListMatching(StockItemRequest stockItemRequest){
        return appendSearchCriteria(new SubQuerySearchCriteria(ProductCategory.ID_PROPERTY, stockItemRequest, StockItem.PRODUCT_CATEGORY_PROPERTY));
    }

    public ProductCategoryRequest<T> withoutStockItemListMatching(StockItemRequest stockItemRequest){
        return appendSearchCriteria(SearchCriteria.not(new SubQuerySearchCriteria(ProductCategory.ID_PROPERTY, stockItemRequest, StockItem.PRODUCT_CATEGORY_PROPERTY)));
    }

    public ProductCategoryRequest<T> haveStockItems(){
        return withStockItemListMatching(Q.stockItems().unlimited());
    }

    public ProductCategoryRequest<T> haveNoStockItems(){
        return withoutStockItemListMatching(Q.stockItems().unlimited());
    }

    public ProductCategoryRequest<T> count(){
        super.count();
        setPageCountOperation(io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.NAMED_COUNT, "count", null, null));
        return this;
    }
    public ProductCategoryRequest<T> countAs(String retName){
        super.count(retName);
        setPageCountOperation(io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.NAMED_COUNT, "countAs", retName, null));
        return this;
    }
    public ProductCategoryRequest<T> groupByRetailGroupWithDetails(){
       return groupByRetailGroupWithDetails(Q.retailGroups().unlimited());
    }

    public ProductCategoryRequest<T> groupByRetailGroupWithDetails(RetailGroupRequest subRequest){
       aggregate(ProductCategory.RETAIL_GROUP_PROPERTY, subRequest);
       return this;
    }






    public ProductCategoryRequest<T> countDistinctId(){
        return countDistinctIdAs("id_distinct_count");
    }

    public ProductCategoryRequest<T> countDistinctIdAs(String alias){
        super.countDistinctProperty(alias, ProductCategory.ID_PROPERTY);
        return this;
    }
    public ProductCategoryRequest<T> countDistinctRetailGroup(){
        return countDistinctRetailGroupAs("retail_group_distinct_count");
    }

    public ProductCategoryRequest<T> countDistinctRetailGroupAs(String alias){
        super.countDistinctProperty(alias, ProductCategory.RETAIL_GROUP_PROPERTY);
        return this;
    }
    public ProductCategoryRequest<T> countDistinctName(){
        return countDistinctNameAs("name_distinct_count");
    }

    public ProductCategoryRequest<T> countDistinctNameAs(String alias){
        super.countDistinctProperty(alias, ProductCategory.NAME_PROPERTY);
        return this;
    }
    public ProductCategoryRequest<T> countDistinctCategoryCode(){
        return countDistinctCategoryCodeAs("category_code_distinct_count");
    }

    public ProductCategoryRequest<T> countDistinctCategoryCodeAs(String alias){
        super.countDistinctProperty(alias, ProductCategory.CATEGORY_CODE_PROPERTY);
        return this;
    }
    public ProductCategoryRequest<T> countDistinctCreateTime(){
        return countDistinctCreateTimeAs("create_time_distinct_count");
    }

    public ProductCategoryRequest<T> countDistinctCreateTimeAs(String alias){
        super.countDistinctProperty(alias, ProductCategory.CREATE_TIME_PROPERTY);
        return this;
    }
    public ProductCategoryRequest<T> countDistinctUpdateTime(){
        return countDistinctUpdateTimeAs("update_time_distinct_count");
    }

    public ProductCategoryRequest<T> countDistinctUpdateTimeAs(String alias){
        super.countDistinctProperty(alias, ProductCategory.UPDATE_TIME_PROPERTY);
        return this;
    }
    public ProductCategoryRequest<T> countDistinctVersion(){
        return countDistinctVersionAs("version_distinct_count");
    }

    public ProductCategoryRequest<T> countDistinctVersionAs(String alias){
        super.countDistinctProperty(alias, ProductCategory.VERSION_PROPERTY);
        return this;
    }
    public ProductCategoryRequest<T> groupByStockItemsWithDetails(StockItemRequest subRequest){
       aggregate(ProductCategory.STOCK_ITEM_LIST_PROPERTY, subRequest);
       return this;
    }

    public ProductCategoryRequest<T> groupById(){
       groupBy(ProductCategory.ID_PROPERTY);
       return this;
    }

    public ProductCategoryRequest<T> groupByIdAs(String retName){
       groupBy(retName, ProductCategory.ID_PROPERTY);
       return this;
    }

    public ProductCategoryRequest<T> groupByIdWithFunction(String retName, AggrFunction function){
       groupBy(retName, ProductCategory.ID_PROPERTY, function);
       return this;
    }
    public ProductCategoryRequest<T> groupByRetailGroupWith(RetailGroupRequest subRequest){
       groupBy(ProductCategory.RETAIL_GROUP_PROPERTY, subRequest,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "groupByRetailGroupWith", null, "retail_group"));
       return this;
    }
    public ProductCategoryRequest<T> groupByRetailGroup(){
       groupBy(ProductCategory.RETAIL_GROUP_PROPERTY);
       return this;
    }

    public ProductCategoryRequest<T> groupByRetailGroupAs(String retName){
       groupBy(retName, ProductCategory.RETAIL_GROUP_PROPERTY);
       return this;
    }

    public ProductCategoryRequest<T> groupByRetailGroupWithFunction(String retName, AggrFunction function){
       groupBy(retName, ProductCategory.RETAIL_GROUP_PROPERTY, function);
       return this;
    }

    public ProductCategoryRequest<T> groupByName(){
       groupBy(ProductCategory.NAME_PROPERTY);
       return this;
    }

    public ProductCategoryRequest<T> groupByNameAs(String retName){
       groupBy(retName, ProductCategory.NAME_PROPERTY);
       return this;
    }

    public ProductCategoryRequest<T> groupByNameWithFunction(String retName, AggrFunction function){
       groupBy(retName, ProductCategory.NAME_PROPERTY, function);
       return this;
    }

    public ProductCategoryRequest<T> groupByCategoryCode(){
       groupBy(ProductCategory.CATEGORY_CODE_PROPERTY);
       return this;
    }

    public ProductCategoryRequest<T> groupByCategoryCodeAs(String retName){
       groupBy(retName, ProductCategory.CATEGORY_CODE_PROPERTY);
       return this;
    }

    public ProductCategoryRequest<T> groupByCategoryCodeWithFunction(String retName, AggrFunction function){
       groupBy(retName, ProductCategory.CATEGORY_CODE_PROPERTY, function);
       return this;
    }

    public ProductCategoryRequest<T> groupByCreateTime(){
       groupBy(ProductCategory.CREATE_TIME_PROPERTY);
       return this;
    }

    public ProductCategoryRequest<T> groupByCreateTimeAs(String retName){
       groupBy(retName, ProductCategory.CREATE_TIME_PROPERTY);
       return this;
    }

    public ProductCategoryRequest<T> groupByCreateTimeWithFunction(String retName, AggrFunction function){
       groupBy(retName, ProductCategory.CREATE_TIME_PROPERTY, function);
       return this;
    }

    public ProductCategoryRequest<T> groupByUpdateTime(){
       groupBy(ProductCategory.UPDATE_TIME_PROPERTY);
       return this;
    }

    public ProductCategoryRequest<T> groupByUpdateTimeAs(String retName){
       groupBy(retName, ProductCategory.UPDATE_TIME_PROPERTY);
       return this;
    }

    public ProductCategoryRequest<T> groupByUpdateTimeWithFunction(String retName, AggrFunction function){
       groupBy(retName, ProductCategory.UPDATE_TIME_PROPERTY, function);
       return this;
    }

    public ProductCategoryRequest<T> groupByVersion(){
       groupBy(ProductCategory.VERSION_PROPERTY);
       return this;
    }

    public ProductCategoryRequest<T> groupByVersionAs(String retName){
       groupBy(retName, ProductCategory.VERSION_PROPERTY);
       return this;
    }

    public ProductCategoryRequest<T> groupByVersionWithFunction(String retName, AggrFunction function){
       groupBy(retName, ProductCategory.VERSION_PROPERTY, function);
       return this;
    }



    public ProductCategoryRequest<T> orderByIdAscending(){
       addOrderByAscending(ProductCategory.ID_PROPERTY);
       return this;
    }

    public ProductCategoryRequest<T> orderByIdDescending(){
       addOrderByDescending(ProductCategory.ID_PROPERTY);
       return this;
    }

    public ProductCategoryRequest<T> orderByRetailGroupAscending(){
       addOrderByAscending(ProductCategory.RETAIL_GROUP_PROPERTY);
       return this;
    }

    public ProductCategoryRequest<T> orderByRetailGroupDescending(){
       addOrderByDescending(ProductCategory.RETAIL_GROUP_PROPERTY);
       return this;
    }

    public ProductCategoryRequest<T> orderByNameAscending(){
       addOrderByAscending(ProductCategory.NAME_PROPERTY);
       return this;
    }

    public ProductCategoryRequest<T> orderByNameDescending(){
       addOrderByDescending(ProductCategory.NAME_PROPERTY);
       return this;
    }
    public ProductCategoryRequest<T> orderByNameAscendingUsingGBK(){
       addOrderByAscendingUsingGBK(ProductCategory.NAME_PROPERTY);
       return this;
    }

    public ProductCategoryRequest<T> orderByNameDescendingUsingGBK(){
       addOrderByDescendingUsingGBK(ProductCategory.NAME_PROPERTY);
       return this;
    }
    public ProductCategoryRequest<T> orderByCategoryCodeAscending(){
       addOrderByAscending(ProductCategory.CATEGORY_CODE_PROPERTY);
       return this;
    }

    public ProductCategoryRequest<T> orderByCategoryCodeDescending(){
       addOrderByDescending(ProductCategory.CATEGORY_CODE_PROPERTY);
       return this;
    }
    public ProductCategoryRequest<T> orderByCategoryCodeAscendingUsingGBK(){
       addOrderByAscendingUsingGBK(ProductCategory.CATEGORY_CODE_PROPERTY);
       return this;
    }

    public ProductCategoryRequest<T> orderByCategoryCodeDescendingUsingGBK(){
       addOrderByDescendingUsingGBK(ProductCategory.CATEGORY_CODE_PROPERTY);
       return this;
    }
    public ProductCategoryRequest<T> orderByCreateTimeAscending(){
       addOrderByAscending(ProductCategory.CREATE_TIME_PROPERTY);
       return this;
    }

    public ProductCategoryRequest<T> orderByCreateTimeDescending(){
       addOrderByDescending(ProductCategory.CREATE_TIME_PROPERTY);
       return this;
    }

    public ProductCategoryRequest<T> orderByUpdateTimeAscending(){
       addOrderByAscending(ProductCategory.UPDATE_TIME_PROPERTY);
       return this;
    }

    public ProductCategoryRequest<T> orderByUpdateTimeDescending(){
       addOrderByDescending(ProductCategory.UPDATE_TIME_PROPERTY);
       return this;
    }

    public ProductCategoryRequest<T> orderByVersionAscending(){
       addOrderByAscending(ProductCategory.VERSION_PROPERTY);
       return this;
    }

    public ProductCategoryRequest<T> orderByVersionDescending(){
       addOrderByDescending(ProductCategory.VERSION_PROPERTY);
       return this;
    }


    public ProductCategoryRequest<T> statsFromStockItemsAs(String name, StockItemRequest subRequest){
       return statsFromStockItemsAs(name, subRequest, false);
    }

    public ProductCategoryRequest<T> statsFromStockItemsAs(String name, StockItemRequest subRequest, boolean singleResult){
       addRelationAggregate(name, subRequest, StockItem.PRODUCT_CATEGORY_PROPERTY, singleResult,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "statsFromStockItemsAs", name, ProductCategory.STOCK_ITEM_LIST_PROPERTY));
       return this;
    }

    public ProductCategoryRequest<T> statsFromStockItems(StockItemRequest subRequest){
       return statsFromStockItemsAs(REFINEMENTS, subRequest);
    }
    public RetailGroupRequest rollUpToRetailGroup(){
       RetailGroupRequest retailGroup = Q.retailGroups().unlimited();
       this.internalRollUpTo("retail_group", retailGroup,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "rollUpToRetailGroup", null, "retail_group"));
       return retailGroup;
    }






    public ProductCategoryRequest<T> countStockItems(){
        addRelationCount("Count", Q.stockItems().unlimited(), StockItem.PRODUCT_CATEGORY_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countStockItems", null, ProductCategory.STOCK_ITEM_LIST_PROPERTY));
        return this;
    }

    public ProductCategoryRequest<T> countStockItemsAs(String name){
        addRelationCount(name, Q.stockItems().unlimited(), StockItem.PRODUCT_CATEGORY_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countStockItemsAs", name, ProductCategory.STOCK_ITEM_LIST_PROPERTY));
        return this;
    }

    public ProductCategoryRequest<T> countStockItemsWith(String name, StockItemRequest subRequest){
        addRelationCount(name, subRequest, StockItem.PRODUCT_CATEGORY_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countStockItemsWith", name, ProductCategory.STOCK_ITEM_LIST_PROPERTY));
        return this;
    }

   public ProductCategoryRequest<T> facetByRetailGroupAs(String facetName, RetailGroupRequest retailGroup){
       return facetByRetailGroupAs(facetName, retailGroup, true);
   }

   public ProductCategoryRequest<T> facetByRetailGroupAs(String facetName, RetailGroupRequest retailGroup, boolean includeAllFacets){
       addFacet(facetName, ProductCategory.RETAIL_GROUP_PROPERTY, retailGroup, includeAllFacets,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.FACET, "facetByRetailGroupAs", facetName, ProductCategory.RETAIL_GROUP_PROPERTY));
       return this;
   }


    /**
     * get topN records
     * @param topN  records number
     */
    public ProductCategoryRequest<T> top(int topN) {
        super.top(topN);
        return this;
    }

    /** Cross-runtime bounded-query alias. */
    public ProductCategoryRequest<T> limit(int limit) {
        return top(limit);
    }

    /**
     * get records from offset(inclusive) to offset+size(exclusive)
     * @param offset record offset
     * @param size records number
     */
    public ProductCategoryRequest<T> offset(int offset, int size) {
        super.offset(offset, size);
        return this;
    }

    /**
     * retrieve all records
     */
    public ProductCategoryRequest<T> unlimited() {
        super.unlimited();
        return this;
    }

    /**
     * get records of one page
     * @param pageNumber page number(1-based)
     * @param pageSize page size
     */
    public ProductCategoryRequest<T> page(int pageNumber, int pageSize) {
        int offset = (pageNumber - 1) * pageSize;
        return offset(offset, pageSize);
   }

    /**
     * get records of one page, default page size is 10
     * @param pageNumber page number(1-based)
     */
    public ProductCategoryRequest<T> page(int pageNumber) {
        return page(pageNumber, 10);
   }
}