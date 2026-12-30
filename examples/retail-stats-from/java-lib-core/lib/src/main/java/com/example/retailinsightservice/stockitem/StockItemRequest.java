
package com.example.retailinsightservice.stockitem;

import com.example.retailinsightservice.Q;
import com.example.retailinsightservice.productcategory.ProductCategory;
import com.example.retailinsightservice.productcategory.ProductCategoryRequest;
import com.example.retailinsightservice.salesline.SalesLine;
import com.example.retailinsightservice.salesline.SalesLineRequest;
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

public class StockItemRequest<T extends StockItem> extends BaseRequest<T> {

    /**
     * @deprecated AI agents and business code must use the generated Q facade
     *             instead of constructing request builders directly.
     */
    @Deprecated
    @SuppressWarnings("unchecked")
    public StockItemRequest(Class<T> returnType){
        this(returnType, () -> (T) new StockItem());
    }

    protected StockItemRequest(Class<T> returnType, java.util.function.Supplier<? extends T> factory){
        super(returnType, factory);
        selectId();
        selectVersion();
    }

    public StockItemRequest<T> comment(String comment){
         super.internalComment(comment);
         return this;
    }

    /** Independent query graph; ordinary roll-up handles remain live. */
    @Override
    @SuppressWarnings("unchecked")
    public StockItemRequest<T> copy(){
        return (StockItemRequest<T>) super.copy();
    }

    @Override
    @SuppressWarnings("unchecked")
    protected io.teaql.core.BaseRequest<T> internalCopyTarget(){
        return new StockItemRequest<>((Class<T>) returnType(), this::internalNewEntity);
    }

    // purpose() 继承自 BaseRequest，返回 ExecutableRequest（终结方法）

    public StockItemRequest<T> returnType(Class<? extends T> returnType){
        super.setReturnType(returnType);
        return this;
    }

    public StockItemRequest<T> enableAggregationCache(long cacheExpiredMillis){
        super.enableAggregationCache();
        super.aggregateCacheTime(cacheExpiredMillis);
        return this;
    }

    public StockItemRequest<T> enableAggregationCache(){
        return enableAggregationCache(0l);
    }


    public StockItemRequest<T> propagateAggregationCache(long cacheExpiredMillis){
        super.propagateAggregationCache(cacheExpiredMillis);
        return this;
    }

    /**
     * Accept best-effort stateful seek optimization for browsing consecutive pages.
     * Do not use this for business processing that must visit every row exactly once.
     */
    public StockItemRequest<T> optimizeForContinuousPageFetch(){
        super.optimizeForContinuousPageFetch();
        return this;
    }

    public StockItemRequest<T> optimizeForContinuousPageFetch(String namespace, int ttlSeconds){
        super.optimizeForContinuousPageFetch(namespace, ttlSeconds);
        return this;
    }

    public StockItemRequest<T> optimizePaginationWithIdSet(){
        super.optimizePaginationWithIdSet();
        return this;
    }

    public StockItemRequest<T> optimizePaginationWithIdSet(
            String namespace, int ttlSeconds, int maxIds){
        super.optimizePaginationWithIdSet(namespace, ttlSeconds, maxIds);
        return this;
    }

    public StockItemRequest<T> topNProbeParentThreshold(int threshold){
        super.topNProbeParentThreshold(threshold);
        return this;
    }

    public StockItemRequest<T> appendSearchCriteria(SearchCriteria searchCriteria){
        return (StockItemRequest<T>)super.appendSearchCriteria(searchCriteria);
    }

    public StockItemRequest<T> filter(String property1, Operator operator, String property2){
        return appendSearchCriteria(new TwoOperatorCriteria(operator, new PropertyReference(property1), new PropertyReference(property2)));
    }


    public StockItemRequest<T> matchingAnyOf(StockItemRequest stockItem){
        super.internalMatchAny(stockItem);
        return this;
    }

    public StockItemRequest<T> matchingIdsOf(StockItemRequest<?> request){
        Objects.requireNonNull(request, "matching request");
        return appendSearchCriteria(new SubQuerySearchCriteria(
                StockItem.ID_PROPERTY, request, StockItem.ID_PROPERTY));
    }

    public StockItemRequest<T> enhanceChildrenIfNeeded(){
        return this;
    }

    public StockItemRequest<T> withDeletedRows(){
        super.withDeletedRows();
        return this;
    }

    public StockItemRequest<T> deletedRowsOnly(){
        super.deletedRowsOnly();
        return this;
    }

    public StockItemRequest<T> selectSelf(){
        super.selectSelf();
        return selectId().selectProductCategoryIdOnly().selectSkuCode().selectName().selectCreateTime().selectUpdateTime().selectVersion();
    }

    public StockItemRequest<T> selectSelfFields(){
        return selectSelf();
    }

    public StockItemRequest<T> selectSelfWithoutParent(){
        selectId();
        selectVersion();
        selectProperty(StockItem.ID_PROPERTY);
        selectProperty(StockItem.PRODUCT_CATEGORY_PROPERTY);
        selectProperty(StockItem.SKU_CODE_PROPERTY);
        selectProperty(StockItem.NAME_PROPERTY);
        selectProperty(StockItem.CREATE_TIME_PROPERTY);
        selectProperty(StockItem.UPDATE_TIME_PROPERTY);
        selectProperty(StockItem.VERSION_PROPERTY);
        return this;
    }

    public StockItemRequest<T> selectAll(){
        super.selectAll();
        return selectId().selectProductCategory().selectSkuCode().selectName().selectCreateTime().selectUpdateTime().selectVersion();
    }

    public StockItemRequest<T> selectChildren(){
        super.selectAny();
        selectSalesLineList();
        return selectId().selectProductCategory().selectSkuCode().selectName().selectCreateTime().selectUpdateTime().selectVersion();
    }


    public StockItemRequest<T> selectId(){
       selectProperty(StockItem.ID_PROPERTY);
       return this;
    }

    /**
     * fill the id with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  id) to fetch id property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public StockItemRequest<T> unselectId(){
       unselectProperty(StockItem.ID_PROPERTY);
       return this;
    }
    public StockItemRequest<T> selectProductCategoryIdOnly(){
       selectProperty(StockItem.PRODUCT_CATEGORY_PROPERTY);
       return this;
    }

    public StockItemRequest<T> selectProductCategory(){
        return selectProductCategoryWith(Q.productCategories().unlimited().selectSelf());
    }

    public StockItemRequest<T> selectProductCategoryWith(ProductCategoryRequest productCategory){
       selectProperty(StockItem.PRODUCT_CATEGORY_PROPERTY);
       enhanceRelation(StockItem.PRODUCT_CATEGORY_PROPERTY, productCategory,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectProductCategoryWith", null, StockItem.PRODUCT_CATEGORY_PROPERTY));
       return this;
    }

    public StockItemRequest<T> unselectProductCategory(){
       unselectProperty(StockItem.PRODUCT_CATEGORY_PROPERTY);
       return this;
    }
    public StockItemRequest<T> selectSkuCode(){
       selectProperty(StockItem.SKU_CODE_PROPERTY);
       return this;
    }

    /**
     * fill the skuCode with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  skuCode) to fetch skuCode property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public StockItemRequest<T> unselectSkuCode(){
       unselectProperty(StockItem.SKU_CODE_PROPERTY);
       return this;
    }
    public StockItemRequest<T> selectName(){
       selectProperty(StockItem.NAME_PROPERTY);
       return this;
    }

    /**
     * fill the name with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  name) to fetch name property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public StockItemRequest<T> unselectName(){
       unselectProperty(StockItem.NAME_PROPERTY);
       return this;
    }
    public StockItemRequest<T> selectCreateTime(){
       selectProperty(StockItem.CREATE_TIME_PROPERTY);
       return this;
    }

    /**
     * fill the createTime with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  createTime) to fetch createTime property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public StockItemRequest<T> unselectCreateTime(){
       unselectProperty(StockItem.CREATE_TIME_PROPERTY);
       return this;
    }
    public StockItemRequest<T> selectUpdateTime(){
       selectProperty(StockItem.UPDATE_TIME_PROPERTY);
       return this;
    }

    /**
     * fill the updateTime with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  updateTime) to fetch updateTime property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public StockItemRequest<T> unselectUpdateTime(){
       unselectProperty(StockItem.UPDATE_TIME_PROPERTY);
       return this;
    }
    public StockItemRequest<T> selectVersion(){
       selectProperty(StockItem.VERSION_PROPERTY);
       return this;
    }

    /**
     * fill the version with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  version) to fetch version property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public StockItemRequest<T> unselectVersion(){
       unselectProperty(StockItem.VERSION_PROPERTY);
       return this;
    }
    public StockItemRequest<T> selectSalesLineList(){
       return selectSalesLineListWith(Q.salesLines().selectSelf());
    }

    public StockItemRequest<T> selectSalesLineListWith(SalesLineRequest salesLineList){
       enhanceRelation(StockItem.SALES_LINE_LIST_PROPERTY, salesLineList,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectSalesLineListWith", null, StockItem.SALES_LINE_LIST_PROPERTY));
       return this;
    }

    public StockItemRequest<T> withId(Operator operator, Object... values){
       return appendSearchCriteria(createIdCriteria(operator, values));
    }

    public SearchCriteria createIdCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(StockItem.ID_PROPERTY, operator, values);
    }

    public StockItemRequest<T> withIdIsNot(Long id){
       return withId(Operator.NOT_EQUAL, id);
    }

    public StockItemRequest<T> withIdIn(Long... id){
       return withId(Operator.IN, (Object[])id);
    }

    public StockItemRequest<T> withIdNotIn(Long... id){
       return withId(Operator.NOT_IN, (Object[])id);
    }
    public StockItemRequest<T> withIdIs(Long id){
       return withId(Operator.EQUAL, id);
    }



    public StockItemRequest<T> filterByProductCategory(ProductCategory... productCategory){
      if (productCategory == null || productCategory.length == 0) {
        throw new IllegalArgumentException("filterByProductCategory parameter productCategory cannot be empty");
      }
      return appendSearchCriteria(createProductCategoryCriteria(Operator.EQUAL, (Object[])productCategory));
    }

    public StockItemRequest<T> withProductCategory(Operator operator, Object... values){
       return appendSearchCriteria(createProductCategoryCriteria(operator, values));
    }

    public StockItemRequest<T> withProductCategoryIsUnknown(){
       return withProductCategory(Operator.IS_NULL);
    }

    public StockItemRequest<T> withProductCategoryIsKnown(){
       return withProductCategory(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createProductCategoryCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(StockItem.PRODUCT_CATEGORY_PROPERTY, operator, values);
    }

    public StockItemRequest<T> filterByProductCategory(Long productCategory){
      if(productCategory == null){
         return this;
      }
      return withProductCategory(Operator.EQUAL, productCategory);
    }
    public StockItemRequest<T> withProductCategoryMatching(ProductCategoryRequest productCategory){
       return appendSearchCriteria(new SubQuerySearchCriteria(StockItem.PRODUCT_CATEGORY_PROPERTY, productCategory, ProductCategory.ID_PROPERTY));
    }

    public StockItemRequest<T> withoutProductCategoryMatching(ProductCategoryRequest productCategory){
       return appendSearchCriteria(SearchCriteria.not(
           new SubQuerySearchCriteria(StockItem.PRODUCT_CATEGORY_PROPERTY, productCategory, ProductCategory.ID_PROPERTY)));
    }

    public StockItemRequest<T> filterBySkuCode(String... skuCode){
      if (skuCode == null || skuCode.length == 0) {
        throw new IllegalArgumentException("filterBySkuCode parameter skuCode cannot be empty");
      }
      return appendSearchCriteria(createSkuCodeCriteria(Operator.EQUAL, (Object[])skuCode));
    }

    public StockItemRequest<T> withSkuCode(Operator operator, Object... values){
       return appendSearchCriteria(createSkuCodeCriteria(operator, values));
    }

    public StockItemRequest<T> withSkuCodeIsUnknown(){
       return withSkuCode(Operator.IS_NULL);
    }

    public StockItemRequest<T> withSkuCodeIsKnown(){
       return withSkuCode(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createSkuCodeCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(StockItem.SKU_CODE_PROPERTY, operator, values);
    }

    public StockItemRequest<T> withSkuCodeIsNot(String skuCode){
       return withSkuCode(Operator.NOT_EQUAL, skuCode);
    }

    public StockItemRequest<T> withSkuCodeIn(String... skuCode){
       return withSkuCode(Operator.IN, (Object[])skuCode);
    }

    public StockItemRequest<T> withSkuCodeNotIn(String... skuCode){
       return withSkuCode(Operator.NOT_IN, (Object[])skuCode);
    }
    public StockItemRequest<T> withSkuCodeGreaterThan(String skuCode){
       return withSkuCode(Operator.GREATER_THAN, skuCode);
    }

    public StockItemRequest<T> withSkuCodeGreaterThanOrEqualTo(String skuCode){
       return withSkuCode(Operator.GREATER_THAN_OR_EQUAL, skuCode);
    }

    public StockItemRequest<T> withSkuCodeLessThan(String skuCode){
       return withSkuCode(Operator.LESS_THAN, skuCode);
    }

    public StockItemRequest<T> withSkuCodeLessThanOrEqualTo(String skuCode){
       return withSkuCode(Operator.LESS_THAN_OR_EQUAL, skuCode);
    }

    public StockItemRequest<T> withSkuCodeBetween(String startOfSkuCode, String endOfSkuCode){
       return withSkuCode(Operator.BETWEEN, startOfSkuCode, endOfSkuCode);
    }
    public StockItemRequest<T> withSkuCodeStartingWith(String skuCode){
       return withSkuCode(Operator.BEGIN_WITH, skuCode);
    }
    public StockItemRequest<T> withSkuCodeContaining(String skuCode){
       return withSkuCode(Operator.CONTAIN, skuCode);
    }

    public StockItemRequest<T> withSkuCodeNotContaining(String skuCode){
       return withSkuCode(Operator.NOT_CONTAIN, skuCode);
    }

    public StockItemRequest<T> withSkuCodeNotStartingWith(String skuCode){
       return withSkuCode(Operator.NOT_BEGIN_WITH, skuCode);
    }

    public StockItemRequest<T> withSkuCodeEndingWith(String skuCode){
       return withSkuCode(Operator.END_WITH, skuCode);
    }

    public StockItemRequest<T> withSkuCodeNotEndingWith(String skuCode){
       return withSkuCode(Operator.NOT_END_WITH, skuCode);
    }

    public StockItemRequest<T> withSkuCodeIs(String skuCode){
       return withSkuCode(Operator.EQUAL, skuCode);
    }

    public StockItemRequest<T> withSkuCodeSoundingLike(String skuCode){
       return withSkuCode(Operator.SOUNDS_LIKE, skuCode);
    }



    public StockItemRequest<T> filterByName(String... name){
      if (name == null || name.length == 0) {
        throw new IllegalArgumentException("filterByName parameter name cannot be empty");
      }
      return appendSearchCriteria(createNameCriteria(Operator.EQUAL, (Object[])name));
    }

    public StockItemRequest<T> withName(Operator operator, Object... values){
       return appendSearchCriteria(createNameCriteria(operator, values));
    }

    public StockItemRequest<T> withNameIsUnknown(){
       return withName(Operator.IS_NULL);
    }

    public StockItemRequest<T> withNameIsKnown(){
       return withName(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createNameCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(StockItem.NAME_PROPERTY, operator, values);
    }

    public StockItemRequest<T> withNameIsNot(String name){
       return withName(Operator.NOT_EQUAL, name);
    }

    public StockItemRequest<T> withNameIn(String... name){
       return withName(Operator.IN, (Object[])name);
    }

    public StockItemRequest<T> withNameNotIn(String... name){
       return withName(Operator.NOT_IN, (Object[])name);
    }
    public StockItemRequest<T> withNameGreaterThan(String name){
       return withName(Operator.GREATER_THAN, name);
    }

    public StockItemRequest<T> withNameGreaterThanOrEqualTo(String name){
       return withName(Operator.GREATER_THAN_OR_EQUAL, name);
    }

    public StockItemRequest<T> withNameLessThan(String name){
       return withName(Operator.LESS_THAN, name);
    }

    public StockItemRequest<T> withNameLessThanOrEqualTo(String name){
       return withName(Operator.LESS_THAN_OR_EQUAL, name);
    }

    public StockItemRequest<T> withNameBetween(String startOfName, String endOfName){
       return withName(Operator.BETWEEN, startOfName, endOfName);
    }
    public StockItemRequest<T> withNameStartingWith(String name){
       return withName(Operator.BEGIN_WITH, name);
    }
    public StockItemRequest<T> withNameContaining(String name){
       return withName(Operator.CONTAIN, name);
    }

    public StockItemRequest<T> withNameNotContaining(String name){
       return withName(Operator.NOT_CONTAIN, name);
    }

    public StockItemRequest<T> withNameNotStartingWith(String name){
       return withName(Operator.NOT_BEGIN_WITH, name);
    }

    public StockItemRequest<T> withNameEndingWith(String name){
       return withName(Operator.END_WITH, name);
    }

    public StockItemRequest<T> withNameNotEndingWith(String name){
       return withName(Operator.NOT_END_WITH, name);
    }

    public StockItemRequest<T> withNameIs(String name){
       return withName(Operator.EQUAL, name);
    }

    public StockItemRequest<T> withNameSoundingLike(String name){
       return withName(Operator.SOUNDS_LIKE, name);
    }



    public StockItemRequest<T> filterByCreateTime(LocalDateTime... createTime){
      if (createTime == null || createTime.length == 0) {
        throw new IllegalArgumentException("filterByCreateTime parameter createTime cannot be empty");
      }
      return appendSearchCriteria(createCreateTimeCriteria(Operator.EQUAL, (Object[])createTime));
    }

    public StockItemRequest<T> withCreateTime(Operator operator, Object... values){
       return appendSearchCriteria(createCreateTimeCriteria(operator, values));
    }

    public StockItemRequest<T> withCreateTimeIsUnknown(){
       return withCreateTime(Operator.IS_NULL);
    }

    public StockItemRequest<T> withCreateTimeIsKnown(){
       return withCreateTime(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createCreateTimeCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(StockItem.CREATE_TIME_PROPERTY, operator, values);
    }

    public StockItemRequest<T> withCreateTimeIs(LocalDateTime createTime){
       return withCreateTime(Operator.EQUAL, createTime);
    }

    public StockItemRequest<T> withCreateTimeIsNot(LocalDateTime createTime){
       return withCreateTime(Operator.NOT_EQUAL, createTime);
    }

    public StockItemRequest<T> withCreateTimeIn(LocalDateTime... createTime){
       return withCreateTime(Operator.IN, (Object[])createTime);
    }

    public StockItemRequest<T> withCreateTimeNotIn(LocalDateTime... createTime){
       return withCreateTime(Operator.NOT_IN, (Object[])createTime);
    }
    public StockItemRequest<T> withCreateTimeGreaterThan(LocalDateTime createTime){
       return withCreateTime(Operator.GREATER_THAN, createTime);
    }

    public StockItemRequest<T> withCreateTimeGreaterThanOrEqualTo(LocalDateTime createTime){
       return withCreateTime(Operator.GREATER_THAN_OR_EQUAL, createTime);
    }

    public StockItemRequest<T> withCreateTimeLessThan(LocalDateTime createTime){
       return withCreateTime(Operator.LESS_THAN, createTime);
    }

    public StockItemRequest<T> withCreateTimeLessThanOrEqualTo(LocalDateTime createTime){
       return withCreateTime(Operator.LESS_THAN_OR_EQUAL, createTime);
    }

    public StockItemRequest<T> withCreateTimeBetween(LocalDateTime startOfCreateTime, LocalDateTime endOfCreateTime){
       return withCreateTime(Operator.BETWEEN, startOfCreateTime, endOfCreateTime);
    }
    public StockItemRequest<T> withCreateTimeBefore(LocalDateTime createTime){
       return withCreateTime(Operator.LESS_THAN, createTime);
    }

    public StockItemRequest<T> withCreateTimeBefore(Date createTime){
       return withCreateTime(Operator.LESS_THAN, createTime);
    }

    public StockItemRequest<T> withCreateTimeAfter(LocalDateTime createTime){
       return withCreateTime(Operator.GREATER_THAN, createTime);
    }

    public StockItemRequest<T> withCreateTimeAfter(Date createTime){
       return withCreateTime(Operator.GREATER_THAN, createTime);
    }

    public StockItemRequest<T> withCreateTimeBetween(Date startOfCreateTime, Date endOfCreateTime){
       return withCreateTime(Operator.BETWEEN, startOfCreateTime, endOfCreateTime);
    }




    public StockItemRequest<T> filterByUpdateTime(LocalDateTime... updateTime){
      if (updateTime == null || updateTime.length == 0) {
        throw new IllegalArgumentException("filterByUpdateTime parameter updateTime cannot be empty");
      }
      return appendSearchCriteria(createUpdateTimeCriteria(Operator.EQUAL, (Object[])updateTime));
    }

    public StockItemRequest<T> withUpdateTime(Operator operator, Object... values){
       return appendSearchCriteria(createUpdateTimeCriteria(operator, values));
    }

    public StockItemRequest<T> withUpdateTimeIsUnknown(){
       return withUpdateTime(Operator.IS_NULL);
    }

    public StockItemRequest<T> withUpdateTimeIsKnown(){
       return withUpdateTime(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createUpdateTimeCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(StockItem.UPDATE_TIME_PROPERTY, operator, values);
    }

    public StockItemRequest<T> withUpdateTimeIs(LocalDateTime updateTime){
       return withUpdateTime(Operator.EQUAL, updateTime);
    }

    public StockItemRequest<T> withUpdateTimeIsNot(LocalDateTime updateTime){
       return withUpdateTime(Operator.NOT_EQUAL, updateTime);
    }

    public StockItemRequest<T> withUpdateTimeIn(LocalDateTime... updateTime){
       return withUpdateTime(Operator.IN, (Object[])updateTime);
    }

    public StockItemRequest<T> withUpdateTimeNotIn(LocalDateTime... updateTime){
       return withUpdateTime(Operator.NOT_IN, (Object[])updateTime);
    }
    public StockItemRequest<T> withUpdateTimeGreaterThan(LocalDateTime updateTime){
       return withUpdateTime(Operator.GREATER_THAN, updateTime);
    }

    public StockItemRequest<T> withUpdateTimeGreaterThanOrEqualTo(LocalDateTime updateTime){
       return withUpdateTime(Operator.GREATER_THAN_OR_EQUAL, updateTime);
    }

    public StockItemRequest<T> withUpdateTimeLessThan(LocalDateTime updateTime){
       return withUpdateTime(Operator.LESS_THAN, updateTime);
    }

    public StockItemRequest<T> withUpdateTimeLessThanOrEqualTo(LocalDateTime updateTime){
       return withUpdateTime(Operator.LESS_THAN_OR_EQUAL, updateTime);
    }

    public StockItemRequest<T> withUpdateTimeBetween(LocalDateTime startOfUpdateTime, LocalDateTime endOfUpdateTime){
       return withUpdateTime(Operator.BETWEEN, startOfUpdateTime, endOfUpdateTime);
    }
    public StockItemRequest<T> withUpdateTimeBefore(LocalDateTime updateTime){
       return withUpdateTime(Operator.LESS_THAN, updateTime);
    }

    public StockItemRequest<T> withUpdateTimeBefore(Date updateTime){
       return withUpdateTime(Operator.LESS_THAN, updateTime);
    }

    public StockItemRequest<T> withUpdateTimeAfter(LocalDateTime updateTime){
       return withUpdateTime(Operator.GREATER_THAN, updateTime);
    }

    public StockItemRequest<T> withUpdateTimeAfter(Date updateTime){
       return withUpdateTime(Operator.GREATER_THAN, updateTime);
    }

    public StockItemRequest<T> withUpdateTimeBetween(Date startOfUpdateTime, Date endOfUpdateTime){
       return withUpdateTime(Operator.BETWEEN, startOfUpdateTime, endOfUpdateTime);
    }




    public StockItemRequest<T> filterByVersion(Long... version){
      if (version == null || version.length == 0) {
        throw new IllegalArgumentException("filterByVersion parameter version cannot be empty");
      }
      return appendSearchCriteria(createVersionCriteria(Operator.EQUAL, (Object[])version));
    }

    public StockItemRequest<T> withVersion(Operator operator, Object... values){
       return appendSearchCriteria(createVersionCriteria(operator, values));
    }

    public StockItemRequest<T> withVersionIsUnknown(){
       return withVersion(Operator.IS_NULL);
    }

    public StockItemRequest<T> withVersionIsKnown(){
       return withVersion(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createVersionCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(StockItem.VERSION_PROPERTY, operator, values);
    }

    public StockItemRequest<T> withVersionIs(Long version){
       return withVersion(Operator.EQUAL, version);
    }

    public StockItemRequest<T> withVersionIsNot(Long version){
       return withVersion(Operator.NOT_EQUAL, version);
    }

    public StockItemRequest<T> withVersionIn(Long... version){
       return withVersion(Operator.IN, (Object[])version);
    }

    public StockItemRequest<T> withVersionNotIn(Long... version){
       return withVersion(Operator.NOT_IN, (Object[])version);
    }
    public StockItemRequest<T> withVersionGreaterThan(Long version){
       return withVersion(Operator.GREATER_THAN, version);
    }

    public StockItemRequest<T> withVersionGreaterThanOrEqualTo(Long version){
       return withVersion(Operator.GREATER_THAN_OR_EQUAL, version);
    }

    public StockItemRequest<T> withVersionLessThan(Long version){
       return withVersion(Operator.LESS_THAN, version);
    }

    public StockItemRequest<T> withVersionLessThanOrEqualTo(Long version){
       return withVersion(Operator.LESS_THAN_OR_EQUAL, version);
    }

    public StockItemRequest<T> withVersionBetween(Long startOfVersion, Long endOfVersion){
       return withVersion(Operator.BETWEEN, startOfVersion, endOfVersion);
    }


    public StockItemRequest<T> withSalesLineListMatching(SalesLineRequest salesLineRequest){
        return appendSearchCriteria(new SubQuerySearchCriteria(StockItem.ID_PROPERTY, salesLineRequest, SalesLine.STOCK_ITEM_PROPERTY));
    }

    public StockItemRequest<T> withoutSalesLineListMatching(SalesLineRequest salesLineRequest){
        return appendSearchCriteria(SearchCriteria.not(new SubQuerySearchCriteria(StockItem.ID_PROPERTY, salesLineRequest, SalesLine.STOCK_ITEM_PROPERTY)));
    }

    public StockItemRequest<T> haveSalesLines(){
        return withSalesLineListMatching(Q.salesLines().unlimited());
    }

    public StockItemRequest<T> haveNoSalesLines(){
        return withoutSalesLineListMatching(Q.salesLines().unlimited());
    }

    public StockItemRequest<T> count(){
        super.count();
        setPageCountOperation(io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.NAMED_COUNT, "count", null, null));
        return this;
    }
    public StockItemRequest<T> countAs(String retName){
        super.count(retName);
        setPageCountOperation(io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.NAMED_COUNT, "countAs", retName, null));
        return this;
    }
    public StockItemRequest<T> groupByProductCategoryWithDetails(){
       return groupByProductCategoryWithDetails(Q.productCategories().unlimited());
    }

    public StockItemRequest<T> groupByProductCategoryWithDetails(ProductCategoryRequest subRequest){
       aggregate(StockItem.PRODUCT_CATEGORY_PROPERTY, subRequest);
       return this;
    }






    public StockItemRequest<T> countDistinctId(){
        return countDistinctIdAs("id_distinct_count");
    }

    public StockItemRequest<T> countDistinctIdAs(String alias){
        super.countDistinctProperty(alias, StockItem.ID_PROPERTY);
        return this;
    }
    public StockItemRequest<T> countDistinctProductCategory(){
        return countDistinctProductCategoryAs("product_category_distinct_count");
    }

    public StockItemRequest<T> countDistinctProductCategoryAs(String alias){
        super.countDistinctProperty(alias, StockItem.PRODUCT_CATEGORY_PROPERTY);
        return this;
    }
    public StockItemRequest<T> countDistinctSkuCode(){
        return countDistinctSkuCodeAs("sku_code_distinct_count");
    }

    public StockItemRequest<T> countDistinctSkuCodeAs(String alias){
        super.countDistinctProperty(alias, StockItem.SKU_CODE_PROPERTY);
        return this;
    }
    public StockItemRequest<T> countDistinctName(){
        return countDistinctNameAs("name_distinct_count");
    }

    public StockItemRequest<T> countDistinctNameAs(String alias){
        super.countDistinctProperty(alias, StockItem.NAME_PROPERTY);
        return this;
    }
    public StockItemRequest<T> countDistinctCreateTime(){
        return countDistinctCreateTimeAs("create_time_distinct_count");
    }

    public StockItemRequest<T> countDistinctCreateTimeAs(String alias){
        super.countDistinctProperty(alias, StockItem.CREATE_TIME_PROPERTY);
        return this;
    }
    public StockItemRequest<T> countDistinctUpdateTime(){
        return countDistinctUpdateTimeAs("update_time_distinct_count");
    }

    public StockItemRequest<T> countDistinctUpdateTimeAs(String alias){
        super.countDistinctProperty(alias, StockItem.UPDATE_TIME_PROPERTY);
        return this;
    }
    public StockItemRequest<T> countDistinctVersion(){
        return countDistinctVersionAs("version_distinct_count");
    }

    public StockItemRequest<T> countDistinctVersionAs(String alias){
        super.countDistinctProperty(alias, StockItem.VERSION_PROPERTY);
        return this;
    }
    public StockItemRequest<T> groupBySalesLinesWithDetails(SalesLineRequest subRequest){
       aggregate(StockItem.SALES_LINE_LIST_PROPERTY, subRequest);
       return this;
    }

    public StockItemRequest<T> groupById(){
       groupBy(StockItem.ID_PROPERTY);
       return this;
    }

    public StockItemRequest<T> groupByIdAs(String retName){
       groupBy(retName, StockItem.ID_PROPERTY);
       return this;
    }

    public StockItemRequest<T> groupByIdWithFunction(String retName, AggrFunction function){
       groupBy(retName, StockItem.ID_PROPERTY, function);
       return this;
    }
    public StockItemRequest<T> groupByProductCategoryWith(ProductCategoryRequest subRequest){
       groupBy(StockItem.PRODUCT_CATEGORY_PROPERTY, subRequest,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "groupByProductCategoryWith", null, "product_category"));
       return this;
    }
    public StockItemRequest<T> groupByProductCategory(){
       groupBy(StockItem.PRODUCT_CATEGORY_PROPERTY);
       return this;
    }

    public StockItemRequest<T> groupByProductCategoryAs(String retName){
       groupBy(retName, StockItem.PRODUCT_CATEGORY_PROPERTY);
       return this;
    }

    public StockItemRequest<T> groupByProductCategoryWithFunction(String retName, AggrFunction function){
       groupBy(retName, StockItem.PRODUCT_CATEGORY_PROPERTY, function);
       return this;
    }

    public StockItemRequest<T> groupBySkuCode(){
       groupBy(StockItem.SKU_CODE_PROPERTY);
       return this;
    }

    public StockItemRequest<T> groupBySkuCodeAs(String retName){
       groupBy(retName, StockItem.SKU_CODE_PROPERTY);
       return this;
    }

    public StockItemRequest<T> groupBySkuCodeWithFunction(String retName, AggrFunction function){
       groupBy(retName, StockItem.SKU_CODE_PROPERTY, function);
       return this;
    }

    public StockItemRequest<T> groupByName(){
       groupBy(StockItem.NAME_PROPERTY);
       return this;
    }

    public StockItemRequest<T> groupByNameAs(String retName){
       groupBy(retName, StockItem.NAME_PROPERTY);
       return this;
    }

    public StockItemRequest<T> groupByNameWithFunction(String retName, AggrFunction function){
       groupBy(retName, StockItem.NAME_PROPERTY, function);
       return this;
    }

    public StockItemRequest<T> groupByCreateTime(){
       groupBy(StockItem.CREATE_TIME_PROPERTY);
       return this;
    }

    public StockItemRequest<T> groupByCreateTimeAs(String retName){
       groupBy(retName, StockItem.CREATE_TIME_PROPERTY);
       return this;
    }

    public StockItemRequest<T> groupByCreateTimeWithFunction(String retName, AggrFunction function){
       groupBy(retName, StockItem.CREATE_TIME_PROPERTY, function);
       return this;
    }

    public StockItemRequest<T> groupByUpdateTime(){
       groupBy(StockItem.UPDATE_TIME_PROPERTY);
       return this;
    }

    public StockItemRequest<T> groupByUpdateTimeAs(String retName){
       groupBy(retName, StockItem.UPDATE_TIME_PROPERTY);
       return this;
    }

    public StockItemRequest<T> groupByUpdateTimeWithFunction(String retName, AggrFunction function){
       groupBy(retName, StockItem.UPDATE_TIME_PROPERTY, function);
       return this;
    }

    public StockItemRequest<T> groupByVersion(){
       groupBy(StockItem.VERSION_PROPERTY);
       return this;
    }

    public StockItemRequest<T> groupByVersionAs(String retName){
       groupBy(retName, StockItem.VERSION_PROPERTY);
       return this;
    }

    public StockItemRequest<T> groupByVersionWithFunction(String retName, AggrFunction function){
       groupBy(retName, StockItem.VERSION_PROPERTY, function);
       return this;
    }



    public StockItemRequest<T> orderByIdAscending(){
       addOrderByAscending(StockItem.ID_PROPERTY);
       return this;
    }

    public StockItemRequest<T> orderByIdDescending(){
       addOrderByDescending(StockItem.ID_PROPERTY);
       return this;
    }

    public StockItemRequest<T> orderByProductCategoryAscending(){
       addOrderByAscending(StockItem.PRODUCT_CATEGORY_PROPERTY);
       return this;
    }

    public StockItemRequest<T> orderByProductCategoryDescending(){
       addOrderByDescending(StockItem.PRODUCT_CATEGORY_PROPERTY);
       return this;
    }

    public StockItemRequest<T> orderBySkuCodeAscending(){
       addOrderByAscending(StockItem.SKU_CODE_PROPERTY);
       return this;
    }

    public StockItemRequest<T> orderBySkuCodeDescending(){
       addOrderByDescending(StockItem.SKU_CODE_PROPERTY);
       return this;
    }
    public StockItemRequest<T> orderBySkuCodeAscendingUsingGBK(){
       addOrderByAscendingUsingGBK(StockItem.SKU_CODE_PROPERTY);
       return this;
    }

    public StockItemRequest<T> orderBySkuCodeDescendingUsingGBK(){
       addOrderByDescendingUsingGBK(StockItem.SKU_CODE_PROPERTY);
       return this;
    }
    public StockItemRequest<T> orderByNameAscending(){
       addOrderByAscending(StockItem.NAME_PROPERTY);
       return this;
    }

    public StockItemRequest<T> orderByNameDescending(){
       addOrderByDescending(StockItem.NAME_PROPERTY);
       return this;
    }
    public StockItemRequest<T> orderByNameAscendingUsingGBK(){
       addOrderByAscendingUsingGBK(StockItem.NAME_PROPERTY);
       return this;
    }

    public StockItemRequest<T> orderByNameDescendingUsingGBK(){
       addOrderByDescendingUsingGBK(StockItem.NAME_PROPERTY);
       return this;
    }
    public StockItemRequest<T> orderByCreateTimeAscending(){
       addOrderByAscending(StockItem.CREATE_TIME_PROPERTY);
       return this;
    }

    public StockItemRequest<T> orderByCreateTimeDescending(){
       addOrderByDescending(StockItem.CREATE_TIME_PROPERTY);
       return this;
    }

    public StockItemRequest<T> orderByUpdateTimeAscending(){
       addOrderByAscending(StockItem.UPDATE_TIME_PROPERTY);
       return this;
    }

    public StockItemRequest<T> orderByUpdateTimeDescending(){
       addOrderByDescending(StockItem.UPDATE_TIME_PROPERTY);
       return this;
    }

    public StockItemRequest<T> orderByVersionAscending(){
       addOrderByAscending(StockItem.VERSION_PROPERTY);
       return this;
    }

    public StockItemRequest<T> orderByVersionDescending(){
       addOrderByDescending(StockItem.VERSION_PROPERTY);
       return this;
    }


    public StockItemRequest<T> statsFromSalesLinesAs(String name, SalesLineRequest subRequest){
       return statsFromSalesLinesAs(name, subRequest, false);
    }

    public StockItemRequest<T> statsFromSalesLinesAs(String name, SalesLineRequest subRequest, boolean singleResult){
       addRelationAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY, singleResult,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "statsFromSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
       return this;
    }

    public StockItemRequest<T> statsFromSalesLines(SalesLineRequest subRequest){
       return statsFromSalesLinesAs(REFINEMENTS, subRequest);
    }
    public ProductCategoryRequest rollUpToProductCategory(){
       ProductCategoryRequest productCategory = Q.productCategories().unlimited();
       this.internalRollUpTo("product_category", productCategory,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "rollUpToProductCategory", null, "product_category"));
       return productCategory;
    }






    public StockItemRequest<T> countSalesLines(){
        addRelationCount("Count", Q.salesLines().unlimited(), SalesLine.STOCK_ITEM_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> countSalesLinesAs(String name){
        addRelationCount(name, Q.salesLines().unlimited(), SalesLine.STOCK_ITEM_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> countSalesLinesWith(String name, SalesLineRequest subRequest){
        addRelationCount(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countSalesLinesWith", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> minQuantityOfSalesLines(){
        addRelationScalarAggregate("minQuantityOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minQuantityOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> minQuantityOfSalesLinesAs(String name){
        return minQuantityOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> minQuantityOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minQuantityOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> maxQuantityOfSalesLines(){
        addRelationScalarAggregate("maxQuantityOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxQuantityOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> maxQuantityOfSalesLinesAs(String name){
        return maxQuantityOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> maxQuantityOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxQuantityOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> sumQuantityOfSalesLines(){
        addRelationScalarAggregate("sumQuantityOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumQuantityOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> sumQuantityOfSalesLinesAs(String name){
        return sumQuantityOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> sumQuantityOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumQuantityOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> avgQuantityOfSalesLines(){
        addRelationScalarAggregate("avgQuantityOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgQuantityOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> avgQuantityOfSalesLinesAs(String name){
        return avgQuantityOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> avgQuantityOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgQuantityOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> standardDeviationQuantityOfSalesLines(){
        addRelationScalarAggregate("stdDevQuantityOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationQuantityOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> standardDeviationQuantityOfSalesLinesAs(String name){
        return standardDeviationQuantityOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> standardDeviationQuantityOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationQuantityOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> squareRootOfPopulationStandardDeviationQuantityOfSalesLines(){
        addRelationScalarAggregate("stdDevPopQuantityOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationQuantityOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> squareRootOfPopulationStandardDeviationQuantityOfSalesLinesAs(String name){
        return squareRootOfPopulationStandardDeviationQuantityOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> squareRootOfPopulationStandardDeviationQuantityOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationQuantityOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> sampleVarianceQuantityOfSalesLines(){
        addRelationScalarAggregate("varSampQuantityOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceQuantityOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> sampleVarianceQuantityOfSalesLinesAs(String name){
        return sampleVarianceQuantityOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> sampleVarianceQuantityOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceQuantityOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> samplePopulationVarianceQuantityOfSalesLines(){
        addRelationScalarAggregate("varPopQuantityOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceQuantityOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> samplePopulationVarianceQuantityOfSalesLinesAs(String name){
        return samplePopulationVarianceQuantityOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> samplePopulationVarianceQuantityOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.QUANTITY_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceQuantityOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> minUnitPriceMinorOfSalesLines(){
        addRelationScalarAggregate("minUnitPriceMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minUnitPriceMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> minUnitPriceMinorOfSalesLinesAs(String name){
        return minUnitPriceMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> minUnitPriceMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minUnitPriceMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> maxUnitPriceMinorOfSalesLines(){
        addRelationScalarAggregate("maxUnitPriceMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxUnitPriceMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> maxUnitPriceMinorOfSalesLinesAs(String name){
        return maxUnitPriceMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> maxUnitPriceMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxUnitPriceMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> sumUnitPriceMinorOfSalesLines(){
        addRelationScalarAggregate("sumUnitPriceMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumUnitPriceMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> sumUnitPriceMinorOfSalesLinesAs(String name){
        return sumUnitPriceMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> sumUnitPriceMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumUnitPriceMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> avgUnitPriceMinorOfSalesLines(){
        addRelationScalarAggregate("avgUnitPriceMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgUnitPriceMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> avgUnitPriceMinorOfSalesLinesAs(String name){
        return avgUnitPriceMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> avgUnitPriceMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgUnitPriceMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> standardDeviationUnitPriceMinorOfSalesLines(){
        addRelationScalarAggregate("stdDevUnitPriceMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationUnitPriceMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> standardDeviationUnitPriceMinorOfSalesLinesAs(String name){
        return standardDeviationUnitPriceMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> standardDeviationUnitPriceMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationUnitPriceMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> squareRootOfPopulationStandardDeviationUnitPriceMinorOfSalesLines(){
        addRelationScalarAggregate("stdDevPopUnitPriceMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationUnitPriceMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> squareRootOfPopulationStandardDeviationUnitPriceMinorOfSalesLinesAs(String name){
        return squareRootOfPopulationStandardDeviationUnitPriceMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> squareRootOfPopulationStandardDeviationUnitPriceMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationUnitPriceMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> sampleVarianceUnitPriceMinorOfSalesLines(){
        addRelationScalarAggregate("varSampUnitPriceMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceUnitPriceMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> sampleVarianceUnitPriceMinorOfSalesLinesAs(String name){
        return sampleVarianceUnitPriceMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> sampleVarianceUnitPriceMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceUnitPriceMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> samplePopulationVarianceUnitPriceMinorOfSalesLines(){
        addRelationScalarAggregate("varPopUnitPriceMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceUnitPriceMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> samplePopulationVarianceUnitPriceMinorOfSalesLinesAs(String name){
        return samplePopulationVarianceUnitPriceMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> samplePopulationVarianceUnitPriceMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.UNIT_PRICE_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceUnitPriceMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> minDiscountMinorOfSalesLines(){
        addRelationScalarAggregate("minDiscountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minDiscountMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> minDiscountMinorOfSalesLinesAs(String name){
        return minDiscountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> minDiscountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minDiscountMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> maxDiscountMinorOfSalesLines(){
        addRelationScalarAggregate("maxDiscountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxDiscountMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> maxDiscountMinorOfSalesLinesAs(String name){
        return maxDiscountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> maxDiscountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxDiscountMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> sumDiscountMinorOfSalesLines(){
        addRelationScalarAggregate("sumDiscountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumDiscountMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> sumDiscountMinorOfSalesLinesAs(String name){
        return sumDiscountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> sumDiscountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumDiscountMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> avgDiscountMinorOfSalesLines(){
        addRelationScalarAggregate("avgDiscountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgDiscountMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> avgDiscountMinorOfSalesLinesAs(String name){
        return avgDiscountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> avgDiscountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgDiscountMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> standardDeviationDiscountMinorOfSalesLines(){
        addRelationScalarAggregate("stdDevDiscountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationDiscountMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> standardDeviationDiscountMinorOfSalesLinesAs(String name){
        return standardDeviationDiscountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> standardDeviationDiscountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationDiscountMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> squareRootOfPopulationStandardDeviationDiscountMinorOfSalesLines(){
        addRelationScalarAggregate("stdDevPopDiscountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationDiscountMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> squareRootOfPopulationStandardDeviationDiscountMinorOfSalesLinesAs(String name){
        return squareRootOfPopulationStandardDeviationDiscountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> squareRootOfPopulationStandardDeviationDiscountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationDiscountMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> sampleVarianceDiscountMinorOfSalesLines(){
        addRelationScalarAggregate("varSampDiscountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceDiscountMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> sampleVarianceDiscountMinorOfSalesLinesAs(String name){
        return sampleVarianceDiscountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> sampleVarianceDiscountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceDiscountMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> samplePopulationVarianceDiscountMinorOfSalesLines(){
        addRelationScalarAggregate("varPopDiscountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceDiscountMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> samplePopulationVarianceDiscountMinorOfSalesLinesAs(String name){
        return samplePopulationVarianceDiscountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> samplePopulationVarianceDiscountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.DISCOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceDiscountMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> minLineAmountMinorOfSalesLines(){
        addRelationScalarAggregate("minLineAmountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minLineAmountMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> minLineAmountMinorOfSalesLinesAs(String name){
        return minLineAmountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> minLineAmountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minLineAmountMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> maxLineAmountMinorOfSalesLines(){
        addRelationScalarAggregate("maxLineAmountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxLineAmountMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> maxLineAmountMinorOfSalesLinesAs(String name){
        return maxLineAmountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> maxLineAmountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxLineAmountMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> sumLineAmountMinorOfSalesLines(){
        addRelationScalarAggregate("sumLineAmountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumLineAmountMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> sumLineAmountMinorOfSalesLinesAs(String name){
        return sumLineAmountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> sumLineAmountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumLineAmountMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> avgLineAmountMinorOfSalesLines(){
        addRelationScalarAggregate("avgLineAmountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgLineAmountMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> avgLineAmountMinorOfSalesLinesAs(String name){
        return avgLineAmountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> avgLineAmountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgLineAmountMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> standardDeviationLineAmountMinorOfSalesLines(){
        addRelationScalarAggregate("stdDevLineAmountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationLineAmountMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> standardDeviationLineAmountMinorOfSalesLinesAs(String name){
        return standardDeviationLineAmountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> standardDeviationLineAmountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationLineAmountMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> squareRootOfPopulationStandardDeviationLineAmountMinorOfSalesLines(){
        addRelationScalarAggregate("stdDevPopLineAmountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationLineAmountMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> squareRootOfPopulationStandardDeviationLineAmountMinorOfSalesLinesAs(String name){
        return squareRootOfPopulationStandardDeviationLineAmountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> squareRootOfPopulationStandardDeviationLineAmountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationLineAmountMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> sampleVarianceLineAmountMinorOfSalesLines(){
        addRelationScalarAggregate("varSampLineAmountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceLineAmountMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> sampleVarianceLineAmountMinorOfSalesLinesAs(String name){
        return sampleVarianceLineAmountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> sampleVarianceLineAmountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceLineAmountMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> samplePopulationVarianceLineAmountMinorOfSalesLines(){
        addRelationScalarAggregate("varPopLineAmountMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceLineAmountMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> samplePopulationVarianceLineAmountMinorOfSalesLinesAs(String name){
        return samplePopulationVarianceLineAmountMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> samplePopulationVarianceLineAmountMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.LINE_AMOUNT_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceLineAmountMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> minUnitCostMinorOfSalesLines(){
        addRelationScalarAggregate("minUnitCostMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minUnitCostMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> minUnitCostMinorOfSalesLinesAs(String name){
        return minUnitCostMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> minUnitCostMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minUnitCostMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> maxUnitCostMinorOfSalesLines(){
        addRelationScalarAggregate("maxUnitCostMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxUnitCostMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> maxUnitCostMinorOfSalesLinesAs(String name){
        return maxUnitCostMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> maxUnitCostMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxUnitCostMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> sumUnitCostMinorOfSalesLines(){
        addRelationScalarAggregate("sumUnitCostMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumUnitCostMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> sumUnitCostMinorOfSalesLinesAs(String name){
        return sumUnitCostMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> sumUnitCostMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumUnitCostMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> avgUnitCostMinorOfSalesLines(){
        addRelationScalarAggregate("avgUnitCostMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgUnitCostMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> avgUnitCostMinorOfSalesLinesAs(String name){
        return avgUnitCostMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> avgUnitCostMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgUnitCostMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> standardDeviationUnitCostMinorOfSalesLines(){
        addRelationScalarAggregate("stdDevUnitCostMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationUnitCostMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> standardDeviationUnitCostMinorOfSalesLinesAs(String name){
        return standardDeviationUnitCostMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> standardDeviationUnitCostMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationUnitCostMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> squareRootOfPopulationStandardDeviationUnitCostMinorOfSalesLines(){
        addRelationScalarAggregate("stdDevPopUnitCostMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationUnitCostMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> squareRootOfPopulationStandardDeviationUnitCostMinorOfSalesLinesAs(String name){
        return squareRootOfPopulationStandardDeviationUnitCostMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> squareRootOfPopulationStandardDeviationUnitCostMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationUnitCostMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> sampleVarianceUnitCostMinorOfSalesLines(){
        addRelationScalarAggregate("varSampUnitCostMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceUnitCostMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> sampleVarianceUnitCostMinorOfSalesLinesAs(String name){
        return sampleVarianceUnitCostMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> sampleVarianceUnitCostMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceUnitCostMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }
    public StockItemRequest<T> samplePopulationVarianceUnitCostMinorOfSalesLines(){
        addRelationScalarAggregate("varPopUnitCostMinorOfSalesLines", Q.salesLines().unlimited(),
            SalesLine.STOCK_ITEM_PROPERTY, SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceUnitCostMinorOfSalesLines", null, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

    public StockItemRequest<T> samplePopulationVarianceUnitCostMinorOfSalesLinesAs(String name){
        return samplePopulationVarianceUnitCostMinorOfSalesLinesAs(name, Q.salesLines().unlimited());
    }

    public StockItemRequest<T> samplePopulationVarianceUnitCostMinorOfSalesLinesAs(String name, SalesLineRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesLine.STOCK_ITEM_PROPERTY,
            SalesLine.UNIT_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceUnitCostMinorOfSalesLinesAs", name, StockItem.SALES_LINE_LIST_PROPERTY));
        return this;
    }

   public StockItemRequest<T> facetByProductCategoryAs(String facetName, ProductCategoryRequest productCategory){
       return facetByProductCategoryAs(facetName, productCategory, true);
   }

   public StockItemRequest<T> facetByProductCategoryAs(String facetName, ProductCategoryRequest productCategory, boolean includeAllFacets){
       addFacet(facetName, StockItem.PRODUCT_CATEGORY_PROPERTY, productCategory, includeAllFacets,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.FACET, "facetByProductCategoryAs", facetName, StockItem.PRODUCT_CATEGORY_PROPERTY));
       return this;
   }


    /**
     * get topN records
     * @param topN  records number
     */
    public StockItemRequest<T> top(int topN) {
        super.top(topN);
        return this;
    }

    /** Cross-runtime bounded-query alias. */
    public StockItemRequest<T> limit(int limit) {
        return top(limit);
    }

    /**
     * get records from offset(inclusive) to offset+size(exclusive)
     * @param offset record offset
     * @param size records number
     */
    public StockItemRequest<T> offset(int offset, int size) {
        super.offset(offset, size);
        return this;
    }

    /**
     * retrieve all records
     */
    public StockItemRequest<T> unlimited() {
        super.unlimited();
        return this;
    }

    /**
     * get records of one page
     * @param pageNumber page number(1-based)
     * @param pageSize page size
     */
    public StockItemRequest<T> page(int pageNumber, int pageSize) {
        int offset = (pageNumber - 1) * pageSize;
        return offset(offset, pageSize);
   }

    /**
     * get records of one page, default page size is 10
     * @param pageNumber page number(1-based)
     */
    public StockItemRequest<T> page(int pageNumber) {
        return page(pageNumber, 10);
   }
}