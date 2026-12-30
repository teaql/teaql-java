
package com.example.retailinsightservice.retailgroup;

import com.example.retailinsightservice.Q;
import com.example.retailinsightservice.memberaccount.MemberAccount;
import com.example.retailinsightservice.memberaccount.MemberAccountRequest;
import com.example.retailinsightservice.orderstatus.OrderStatus;
import com.example.retailinsightservice.orderstatus.OrderStatusRequest;
import com.example.retailinsightservice.productcategory.ProductCategory;
import com.example.retailinsightservice.productcategory.ProductCategoryRequest;
import com.example.retailinsightservice.refundstatus.RefundStatus;
import com.example.retailinsightservice.refundstatus.RefundStatusRequest;
import com.example.retailinsightservice.saleschannel.SalesChannel;
import com.example.retailinsightservice.saleschannel.SalesChannelRequest;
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

public class RetailGroupRequest<T extends RetailGroup> extends BaseRequest<T> {

    /**
     * @deprecated AI agents and business code must use the generated Q facade
     *             instead of constructing request builders directly.
     */
    @Deprecated
    @SuppressWarnings("unchecked")
    public RetailGroupRequest(Class<T> returnType){
        this(returnType, () -> (T) new RetailGroup());
    }

    protected RetailGroupRequest(Class<T> returnType, java.util.function.Supplier<? extends T> factory){
        super(returnType, factory);
        selectId();
        selectVersion();
    }

    public RetailGroupRequest<T> comment(String comment){
         super.internalComment(comment);
         return this;
    }

    /** Independent query graph; ordinary roll-up handles remain live. */
    @Override
    @SuppressWarnings("unchecked")
    public RetailGroupRequest<T> copy(){
        return (RetailGroupRequest<T>) super.copy();
    }

    @Override
    @SuppressWarnings("unchecked")
    protected io.teaql.core.BaseRequest<T> internalCopyTarget(){
        return new RetailGroupRequest<>((Class<T>) returnType(), this::internalNewEntity);
    }

    // purpose() 继承自 BaseRequest，返回 ExecutableRequest（终结方法）

    public RetailGroupRequest<T> returnType(Class<? extends T> returnType){
        super.setReturnType(returnType);
        return this;
    }

    public RetailGroupRequest<T> enableAggregationCache(long cacheExpiredMillis){
        super.enableAggregationCache();
        super.aggregateCacheTime(cacheExpiredMillis);
        return this;
    }

    public RetailGroupRequest<T> enableAggregationCache(){
        return enableAggregationCache(0l);
    }


    public RetailGroupRequest<T> propagateAggregationCache(long cacheExpiredMillis){
        super.propagateAggregationCache(cacheExpiredMillis);
        return this;
    }

    /**
     * Accept best-effort stateful seek optimization for browsing consecutive pages.
     * Do not use this for business processing that must visit every row exactly once.
     */
    public RetailGroupRequest<T> optimizeForContinuousPageFetch(){
        super.optimizeForContinuousPageFetch();
        return this;
    }

    public RetailGroupRequest<T> optimizeForContinuousPageFetch(String namespace, int ttlSeconds){
        super.optimizeForContinuousPageFetch(namespace, ttlSeconds);
        return this;
    }

    public RetailGroupRequest<T> optimizePaginationWithIdSet(){
        super.optimizePaginationWithIdSet();
        return this;
    }

    public RetailGroupRequest<T> optimizePaginationWithIdSet(
            String namespace, int ttlSeconds, int maxIds){
        super.optimizePaginationWithIdSet(namespace, ttlSeconds, maxIds);
        return this;
    }

    public RetailGroupRequest<T> topNProbeParentThreshold(int threshold){
        super.topNProbeParentThreshold(threshold);
        return this;
    }

    public RetailGroupRequest<T> appendSearchCriteria(SearchCriteria searchCriteria){
        return (RetailGroupRequest<T>)super.appendSearchCriteria(searchCriteria);
    }

    public RetailGroupRequest<T> filter(String property1, Operator operator, String property2){
        return appendSearchCriteria(new TwoOperatorCriteria(operator, new PropertyReference(property1), new PropertyReference(property2)));
    }


    public RetailGroupRequest<T> matchingAnyOf(RetailGroupRequest retailGroup){
        super.internalMatchAny(retailGroup);
        return this;
    }

    public RetailGroupRequest<T> matchingIdsOf(RetailGroupRequest<?> request){
        Objects.requireNonNull(request, "matching request");
        return appendSearchCriteria(new SubQuerySearchCriteria(
                RetailGroup.ID_PROPERTY, request, RetailGroup.ID_PROPERTY));
    }

    public RetailGroupRequest<T> enhanceChildrenIfNeeded(){
        return this;
    }

    public RetailGroupRequest<T> withDeletedRows(){
        super.withDeletedRows();
        return this;
    }

    public RetailGroupRequest<T> deletedRowsOnly(){
        super.deletedRowsOnly();
        return this;
    }

    public RetailGroupRequest<T> selectSelf(){
        super.selectSelf();
        return selectId().selectName().selectCreateTime().selectUpdateTime().selectVersion();
    }

    public RetailGroupRequest<T> selectSelfFields(){
        return selectSelf();
    }

    public RetailGroupRequest<T> selectSelfWithoutParent(){
        selectId();
        selectVersion();
        selectProperty(RetailGroup.ID_PROPERTY);
        selectProperty(RetailGroup.NAME_PROPERTY);
        selectProperty(RetailGroup.CREATE_TIME_PROPERTY);
        selectProperty(RetailGroup.UPDATE_TIME_PROPERTY);
        selectProperty(RetailGroup.VERSION_PROPERTY);
        return this;
    }

    public RetailGroupRequest<T> selectAll(){
        super.selectAll();
        return selectId().selectName().selectCreateTime().selectUpdateTime().selectVersion();
    }

    public RetailGroupRequest<T> selectChildren(){
        super.selectAny();
        selectSalesRegionList().selectMemberAccountList().selectProductCategoryList().selectSalesChannelList().selectOrderStatusList().selectRefundStatusList();
        return selectId().selectName().selectCreateTime().selectUpdateTime().selectVersion();
    }


    public RetailGroupRequest<T> selectId(){
       selectProperty(RetailGroup.ID_PROPERTY);
       return this;
    }

    /**
     * fill the id with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  id) to fetch id property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public RetailGroupRequest<T> unselectId(){
       unselectProperty(RetailGroup.ID_PROPERTY);
       return this;
    }
    public RetailGroupRequest<T> selectName(){
       selectProperty(RetailGroup.NAME_PROPERTY);
       return this;
    }

    /**
     * fill the name with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  name) to fetch name property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public RetailGroupRequest<T> unselectName(){
       unselectProperty(RetailGroup.NAME_PROPERTY);
       return this;
    }
    public RetailGroupRequest<T> selectCreateTime(){
       selectProperty(RetailGroup.CREATE_TIME_PROPERTY);
       return this;
    }

    /**
     * fill the createTime with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  createTime) to fetch createTime property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public RetailGroupRequest<T> unselectCreateTime(){
       unselectProperty(RetailGroup.CREATE_TIME_PROPERTY);
       return this;
    }
    public RetailGroupRequest<T> selectUpdateTime(){
       selectProperty(RetailGroup.UPDATE_TIME_PROPERTY);
       return this;
    }

    /**
     * fill the updateTime with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  updateTime) to fetch updateTime property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public RetailGroupRequest<T> unselectUpdateTime(){
       unselectProperty(RetailGroup.UPDATE_TIME_PROPERTY);
       return this;
    }
    public RetailGroupRequest<T> selectVersion(){
       selectProperty(RetailGroup.VERSION_PROPERTY);
       return this;
    }

    /**
     * fill the version with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  version) to fetch version property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public RetailGroupRequest<T> unselectVersion(){
       unselectProperty(RetailGroup.VERSION_PROPERTY);
       return this;
    }
    public RetailGroupRequest<T> selectSalesRegionList(){
       return selectSalesRegionListWith(Q.salesRegions().selectSelf());
    }

    public RetailGroupRequest<T> selectSalesRegionListWith(SalesRegionRequest salesRegionList){
       enhanceRelation(RetailGroup.SALES_REGION_LIST_PROPERTY, salesRegionList,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectSalesRegionListWith", null, RetailGroup.SALES_REGION_LIST_PROPERTY));
       return this;
    }
    public RetailGroupRequest<T> selectMemberAccountList(){
       return selectMemberAccountListWith(Q.memberAccounts().selectSelf());
    }

    public RetailGroupRequest<T> selectMemberAccountListWith(MemberAccountRequest memberAccountList){
       enhanceRelation(RetailGroup.MEMBER_ACCOUNT_LIST_PROPERTY, memberAccountList,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectMemberAccountListWith", null, RetailGroup.MEMBER_ACCOUNT_LIST_PROPERTY));
       return this;
    }
    public RetailGroupRequest<T> selectProductCategoryList(){
       return selectProductCategoryListWith(Q.productCategories().selectSelf());
    }

    public RetailGroupRequest<T> selectProductCategoryListWith(ProductCategoryRequest productCategoryList){
       enhanceRelation(RetailGroup.PRODUCT_CATEGORY_LIST_PROPERTY, productCategoryList,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectProductCategoryListWith", null, RetailGroup.PRODUCT_CATEGORY_LIST_PROPERTY));
       return this;
    }
    public RetailGroupRequest<T> selectSalesChannelList(){
       return selectSalesChannelListWith(Q.salesChannels().selectSelf());
    }

    public RetailGroupRequest<T> selectSalesChannelListWith(SalesChannelRequest salesChannelList){
       enhanceRelation(RetailGroup.SALES_CHANNEL_LIST_PROPERTY, salesChannelList,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectSalesChannelListWith", null, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
       return this;
    }
    public RetailGroupRequest<T> selectOrderStatusList(){
       return selectOrderStatusListWith(Q.orderStatuses().selectSelf());
    }

    public RetailGroupRequest<T> selectOrderStatusListWith(OrderStatusRequest orderStatusList){
       enhanceRelation(RetailGroup.ORDER_STATUS_LIST_PROPERTY, orderStatusList,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectOrderStatusListWith", null, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
       return this;
    }
    public RetailGroupRequest<T> selectRefundStatusList(){
       return selectRefundStatusListWith(Q.refundStatuses().selectSelf());
    }

    public RetailGroupRequest<T> selectRefundStatusListWith(RefundStatusRequest refundStatusList){
       enhanceRelation(RetailGroup.REFUND_STATUS_LIST_PROPERTY, refundStatusList,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectRefundStatusListWith", null, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
       return this;
    }

    public RetailGroupRequest<T> withId(Operator operator, Object... values){
       return appendSearchCriteria(createIdCriteria(operator, values));
    }

    public SearchCriteria createIdCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(RetailGroup.ID_PROPERTY, operator, values);
    }

    public RetailGroupRequest<T> withIdIsNot(Long id){
       return withId(Operator.NOT_EQUAL, id);
    }

    public RetailGroupRequest<T> withIdIn(Long... id){
       return withId(Operator.IN, (Object[])id);
    }

    public RetailGroupRequest<T> withIdNotIn(Long... id){
       return withId(Operator.NOT_IN, (Object[])id);
    }
    public RetailGroupRequest<T> withIdIs(Long id){
       return withId(Operator.EQUAL, id);
    }



    public RetailGroupRequest<T> filterByName(String... name){
      if (name == null || name.length == 0) {
        throw new IllegalArgumentException("filterByName parameter name cannot be empty");
      }
      return appendSearchCriteria(createNameCriteria(Operator.EQUAL, (Object[])name));
    }

    public RetailGroupRequest<T> withName(Operator operator, Object... values){
       return appendSearchCriteria(createNameCriteria(operator, values));
    }

    public RetailGroupRequest<T> withNameIsUnknown(){
       return withName(Operator.IS_NULL);
    }

    public RetailGroupRequest<T> withNameIsKnown(){
       return withName(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createNameCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(RetailGroup.NAME_PROPERTY, operator, values);
    }

    public RetailGroupRequest<T> withNameIsNot(String name){
       return withName(Operator.NOT_EQUAL, name);
    }

    public RetailGroupRequest<T> withNameIn(String... name){
       return withName(Operator.IN, (Object[])name);
    }

    public RetailGroupRequest<T> withNameNotIn(String... name){
       return withName(Operator.NOT_IN, (Object[])name);
    }
    public RetailGroupRequest<T> withNameGreaterThan(String name){
       return withName(Operator.GREATER_THAN, name);
    }

    public RetailGroupRequest<T> withNameGreaterThanOrEqualTo(String name){
       return withName(Operator.GREATER_THAN_OR_EQUAL, name);
    }

    public RetailGroupRequest<T> withNameLessThan(String name){
       return withName(Operator.LESS_THAN, name);
    }

    public RetailGroupRequest<T> withNameLessThanOrEqualTo(String name){
       return withName(Operator.LESS_THAN_OR_EQUAL, name);
    }

    public RetailGroupRequest<T> withNameBetween(String startOfName, String endOfName){
       return withName(Operator.BETWEEN, startOfName, endOfName);
    }
    public RetailGroupRequest<T> withNameStartingWith(String name){
       return withName(Operator.BEGIN_WITH, name);
    }
    public RetailGroupRequest<T> withNameContaining(String name){
       return withName(Operator.CONTAIN, name);
    }

    public RetailGroupRequest<T> withNameNotContaining(String name){
       return withName(Operator.NOT_CONTAIN, name);
    }

    public RetailGroupRequest<T> withNameNotStartingWith(String name){
       return withName(Operator.NOT_BEGIN_WITH, name);
    }

    public RetailGroupRequest<T> withNameEndingWith(String name){
       return withName(Operator.END_WITH, name);
    }

    public RetailGroupRequest<T> withNameNotEndingWith(String name){
       return withName(Operator.NOT_END_WITH, name);
    }

    public RetailGroupRequest<T> withNameIs(String name){
       return withName(Operator.EQUAL, name);
    }

    public RetailGroupRequest<T> withNameSoundingLike(String name){
       return withName(Operator.SOUNDS_LIKE, name);
    }



    public RetailGroupRequest<T> filterByCreateTime(LocalDateTime... createTime){
      if (createTime == null || createTime.length == 0) {
        throw new IllegalArgumentException("filterByCreateTime parameter createTime cannot be empty");
      }
      return appendSearchCriteria(createCreateTimeCriteria(Operator.EQUAL, (Object[])createTime));
    }

    public RetailGroupRequest<T> withCreateTime(Operator operator, Object... values){
       return appendSearchCriteria(createCreateTimeCriteria(operator, values));
    }

    public RetailGroupRequest<T> withCreateTimeIsUnknown(){
       return withCreateTime(Operator.IS_NULL);
    }

    public RetailGroupRequest<T> withCreateTimeIsKnown(){
       return withCreateTime(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createCreateTimeCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(RetailGroup.CREATE_TIME_PROPERTY, operator, values);
    }

    public RetailGroupRequest<T> withCreateTimeIs(LocalDateTime createTime){
       return withCreateTime(Operator.EQUAL, createTime);
    }

    public RetailGroupRequest<T> withCreateTimeIsNot(LocalDateTime createTime){
       return withCreateTime(Operator.NOT_EQUAL, createTime);
    }

    public RetailGroupRequest<T> withCreateTimeIn(LocalDateTime... createTime){
       return withCreateTime(Operator.IN, (Object[])createTime);
    }

    public RetailGroupRequest<T> withCreateTimeNotIn(LocalDateTime... createTime){
       return withCreateTime(Operator.NOT_IN, (Object[])createTime);
    }
    public RetailGroupRequest<T> withCreateTimeGreaterThan(LocalDateTime createTime){
       return withCreateTime(Operator.GREATER_THAN, createTime);
    }

    public RetailGroupRequest<T> withCreateTimeGreaterThanOrEqualTo(LocalDateTime createTime){
       return withCreateTime(Operator.GREATER_THAN_OR_EQUAL, createTime);
    }

    public RetailGroupRequest<T> withCreateTimeLessThan(LocalDateTime createTime){
       return withCreateTime(Operator.LESS_THAN, createTime);
    }

    public RetailGroupRequest<T> withCreateTimeLessThanOrEqualTo(LocalDateTime createTime){
       return withCreateTime(Operator.LESS_THAN_OR_EQUAL, createTime);
    }

    public RetailGroupRequest<T> withCreateTimeBetween(LocalDateTime startOfCreateTime, LocalDateTime endOfCreateTime){
       return withCreateTime(Operator.BETWEEN, startOfCreateTime, endOfCreateTime);
    }
    public RetailGroupRequest<T> withCreateTimeBefore(LocalDateTime createTime){
       return withCreateTime(Operator.LESS_THAN, createTime);
    }

    public RetailGroupRequest<T> withCreateTimeBefore(Date createTime){
       return withCreateTime(Operator.LESS_THAN, createTime);
    }

    public RetailGroupRequest<T> withCreateTimeAfter(LocalDateTime createTime){
       return withCreateTime(Operator.GREATER_THAN, createTime);
    }

    public RetailGroupRequest<T> withCreateTimeAfter(Date createTime){
       return withCreateTime(Operator.GREATER_THAN, createTime);
    }

    public RetailGroupRequest<T> withCreateTimeBetween(Date startOfCreateTime, Date endOfCreateTime){
       return withCreateTime(Operator.BETWEEN, startOfCreateTime, endOfCreateTime);
    }




    public RetailGroupRequest<T> filterByUpdateTime(LocalDateTime... updateTime){
      if (updateTime == null || updateTime.length == 0) {
        throw new IllegalArgumentException("filterByUpdateTime parameter updateTime cannot be empty");
      }
      return appendSearchCriteria(createUpdateTimeCriteria(Operator.EQUAL, (Object[])updateTime));
    }

    public RetailGroupRequest<T> withUpdateTime(Operator operator, Object... values){
       return appendSearchCriteria(createUpdateTimeCriteria(operator, values));
    }

    public RetailGroupRequest<T> withUpdateTimeIsUnknown(){
       return withUpdateTime(Operator.IS_NULL);
    }

    public RetailGroupRequest<T> withUpdateTimeIsKnown(){
       return withUpdateTime(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createUpdateTimeCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(RetailGroup.UPDATE_TIME_PROPERTY, operator, values);
    }

    public RetailGroupRequest<T> withUpdateTimeIs(LocalDateTime updateTime){
       return withUpdateTime(Operator.EQUAL, updateTime);
    }

    public RetailGroupRequest<T> withUpdateTimeIsNot(LocalDateTime updateTime){
       return withUpdateTime(Operator.NOT_EQUAL, updateTime);
    }

    public RetailGroupRequest<T> withUpdateTimeIn(LocalDateTime... updateTime){
       return withUpdateTime(Operator.IN, (Object[])updateTime);
    }

    public RetailGroupRequest<T> withUpdateTimeNotIn(LocalDateTime... updateTime){
       return withUpdateTime(Operator.NOT_IN, (Object[])updateTime);
    }
    public RetailGroupRequest<T> withUpdateTimeGreaterThan(LocalDateTime updateTime){
       return withUpdateTime(Operator.GREATER_THAN, updateTime);
    }

    public RetailGroupRequest<T> withUpdateTimeGreaterThanOrEqualTo(LocalDateTime updateTime){
       return withUpdateTime(Operator.GREATER_THAN_OR_EQUAL, updateTime);
    }

    public RetailGroupRequest<T> withUpdateTimeLessThan(LocalDateTime updateTime){
       return withUpdateTime(Operator.LESS_THAN, updateTime);
    }

    public RetailGroupRequest<T> withUpdateTimeLessThanOrEqualTo(LocalDateTime updateTime){
       return withUpdateTime(Operator.LESS_THAN_OR_EQUAL, updateTime);
    }

    public RetailGroupRequest<T> withUpdateTimeBetween(LocalDateTime startOfUpdateTime, LocalDateTime endOfUpdateTime){
       return withUpdateTime(Operator.BETWEEN, startOfUpdateTime, endOfUpdateTime);
    }
    public RetailGroupRequest<T> withUpdateTimeBefore(LocalDateTime updateTime){
       return withUpdateTime(Operator.LESS_THAN, updateTime);
    }

    public RetailGroupRequest<T> withUpdateTimeBefore(Date updateTime){
       return withUpdateTime(Operator.LESS_THAN, updateTime);
    }

    public RetailGroupRequest<T> withUpdateTimeAfter(LocalDateTime updateTime){
       return withUpdateTime(Operator.GREATER_THAN, updateTime);
    }

    public RetailGroupRequest<T> withUpdateTimeAfter(Date updateTime){
       return withUpdateTime(Operator.GREATER_THAN, updateTime);
    }

    public RetailGroupRequest<T> withUpdateTimeBetween(Date startOfUpdateTime, Date endOfUpdateTime){
       return withUpdateTime(Operator.BETWEEN, startOfUpdateTime, endOfUpdateTime);
    }




    public RetailGroupRequest<T> filterByVersion(Long... version){
      if (version == null || version.length == 0) {
        throw new IllegalArgumentException("filterByVersion parameter version cannot be empty");
      }
      return appendSearchCriteria(createVersionCriteria(Operator.EQUAL, (Object[])version));
    }

    public RetailGroupRequest<T> withVersion(Operator operator, Object... values){
       return appendSearchCriteria(createVersionCriteria(operator, values));
    }

    public RetailGroupRequest<T> withVersionIsUnknown(){
       return withVersion(Operator.IS_NULL);
    }

    public RetailGroupRequest<T> withVersionIsKnown(){
       return withVersion(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createVersionCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(RetailGroup.VERSION_PROPERTY, operator, values);
    }

    public RetailGroupRequest<T> withVersionIs(Long version){
       return withVersion(Operator.EQUAL, version);
    }

    public RetailGroupRequest<T> withVersionIsNot(Long version){
       return withVersion(Operator.NOT_EQUAL, version);
    }

    public RetailGroupRequest<T> withVersionIn(Long... version){
       return withVersion(Operator.IN, (Object[])version);
    }

    public RetailGroupRequest<T> withVersionNotIn(Long... version){
       return withVersion(Operator.NOT_IN, (Object[])version);
    }
    public RetailGroupRequest<T> withVersionGreaterThan(Long version){
       return withVersion(Operator.GREATER_THAN, version);
    }

    public RetailGroupRequest<T> withVersionGreaterThanOrEqualTo(Long version){
       return withVersion(Operator.GREATER_THAN_OR_EQUAL, version);
    }

    public RetailGroupRequest<T> withVersionLessThan(Long version){
       return withVersion(Operator.LESS_THAN, version);
    }

    public RetailGroupRequest<T> withVersionLessThanOrEqualTo(Long version){
       return withVersion(Operator.LESS_THAN_OR_EQUAL, version);
    }

    public RetailGroupRequest<T> withVersionBetween(Long startOfVersion, Long endOfVersion){
       return withVersion(Operator.BETWEEN, startOfVersion, endOfVersion);
    }


    public RetailGroupRequest<T> withSalesRegionListMatching(SalesRegionRequest salesRegionRequest){
        return appendSearchCriteria(new SubQuerySearchCriteria(RetailGroup.ID_PROPERTY, salesRegionRequest, SalesRegion.RETAIL_GROUP_PROPERTY));
    }

    public RetailGroupRequest<T> withoutSalesRegionListMatching(SalesRegionRequest salesRegionRequest){
        return appendSearchCriteria(SearchCriteria.not(new SubQuerySearchCriteria(RetailGroup.ID_PROPERTY, salesRegionRequest, SalesRegion.RETAIL_GROUP_PROPERTY)));
    }

    public RetailGroupRequest<T> haveSalesRegions(){
        return withSalesRegionListMatching(Q.salesRegions().unlimited());
    }

    public RetailGroupRequest<T> haveNoSalesRegions(){
        return withoutSalesRegionListMatching(Q.salesRegions().unlimited());
    }
    public RetailGroupRequest<T> withMemberAccountListMatching(MemberAccountRequest memberAccountRequest){
        return appendSearchCriteria(new SubQuerySearchCriteria(RetailGroup.ID_PROPERTY, memberAccountRequest, MemberAccount.RETAIL_GROUP_PROPERTY));
    }

    public RetailGroupRequest<T> withoutMemberAccountListMatching(MemberAccountRequest memberAccountRequest){
        return appendSearchCriteria(SearchCriteria.not(new SubQuerySearchCriteria(RetailGroup.ID_PROPERTY, memberAccountRequest, MemberAccount.RETAIL_GROUP_PROPERTY)));
    }

    public RetailGroupRequest<T> haveMemberAccounts(){
        return withMemberAccountListMatching(Q.memberAccounts().unlimited());
    }

    public RetailGroupRequest<T> haveNoMemberAccounts(){
        return withoutMemberAccountListMatching(Q.memberAccounts().unlimited());
    }
    public RetailGroupRequest<T> withProductCategoryListMatching(ProductCategoryRequest productCategoryRequest){
        return appendSearchCriteria(new SubQuerySearchCriteria(RetailGroup.ID_PROPERTY, productCategoryRequest, ProductCategory.RETAIL_GROUP_PROPERTY));
    }

    public RetailGroupRequest<T> withoutProductCategoryListMatching(ProductCategoryRequest productCategoryRequest){
        return appendSearchCriteria(SearchCriteria.not(new SubQuerySearchCriteria(RetailGroup.ID_PROPERTY, productCategoryRequest, ProductCategory.RETAIL_GROUP_PROPERTY)));
    }

    public RetailGroupRequest<T> haveProductCategories(){
        return withProductCategoryListMatching(Q.productCategories().unlimited());
    }

    public RetailGroupRequest<T> haveNoProductCategories(){
        return withoutProductCategoryListMatching(Q.productCategories().unlimited());
    }
    public RetailGroupRequest<T> withSalesChannelListMatching(SalesChannelRequest salesChannelRequest){
        return appendSearchCriteria(new SubQuerySearchCriteria(RetailGroup.ID_PROPERTY, salesChannelRequest, SalesChannel.RETAIL_GROUP_PROPERTY));
    }

    public RetailGroupRequest<T> withoutSalesChannelListMatching(SalesChannelRequest salesChannelRequest){
        return appendSearchCriteria(SearchCriteria.not(new SubQuerySearchCriteria(RetailGroup.ID_PROPERTY, salesChannelRequest, SalesChannel.RETAIL_GROUP_PROPERTY)));
    }

    public RetailGroupRequest<T> haveSalesChannels(){
        return withSalesChannelListMatching(Q.salesChannels().unlimited());
    }

    public RetailGroupRequest<T> haveNoSalesChannels(){
        return withoutSalesChannelListMatching(Q.salesChannels().unlimited());
    }
    public RetailGroupRequest<T> withOrderStatusListMatching(OrderStatusRequest orderStatusRequest){
        return appendSearchCriteria(new SubQuerySearchCriteria(RetailGroup.ID_PROPERTY, orderStatusRequest, OrderStatus.RETAIL_GROUP_PROPERTY));
    }

    public RetailGroupRequest<T> withoutOrderStatusListMatching(OrderStatusRequest orderStatusRequest){
        return appendSearchCriteria(SearchCriteria.not(new SubQuerySearchCriteria(RetailGroup.ID_PROPERTY, orderStatusRequest, OrderStatus.RETAIL_GROUP_PROPERTY)));
    }

    public RetailGroupRequest<T> haveOrderStatuses(){
        return withOrderStatusListMatching(Q.orderStatuses().unlimited());
    }

    public RetailGroupRequest<T> haveNoOrderStatuses(){
        return withoutOrderStatusListMatching(Q.orderStatuses().unlimited());
    }
    public RetailGroupRequest<T> withRefundStatusListMatching(RefundStatusRequest refundStatusRequest){
        return appendSearchCriteria(new SubQuerySearchCriteria(RetailGroup.ID_PROPERTY, refundStatusRequest, RefundStatus.RETAIL_GROUP_PROPERTY));
    }

    public RetailGroupRequest<T> withoutRefundStatusListMatching(RefundStatusRequest refundStatusRequest){
        return appendSearchCriteria(SearchCriteria.not(new SubQuerySearchCriteria(RetailGroup.ID_PROPERTY, refundStatusRequest, RefundStatus.RETAIL_GROUP_PROPERTY)));
    }

    public RetailGroupRequest<T> haveRefundStatuses(){
        return withRefundStatusListMatching(Q.refundStatuses().unlimited());
    }

    public RetailGroupRequest<T> haveNoRefundStatuses(){
        return withoutRefundStatusListMatching(Q.refundStatuses().unlimited());
    }

    public RetailGroupRequest<T> count(){
        super.count();
        setPageCountOperation(io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.NAMED_COUNT, "count", null, null));
        return this;
    }
    public RetailGroupRequest<T> countAs(String retName){
        super.count(retName);
        setPageCountOperation(io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.NAMED_COUNT, "countAs", retName, null));
        return this;
    }
    public RetailGroupRequest<T> countDistinctId(){
        return countDistinctIdAs("id_distinct_count");
    }

    public RetailGroupRequest<T> countDistinctIdAs(String alias){
        super.countDistinctProperty(alias, RetailGroup.ID_PROPERTY);
        return this;
    }
    public RetailGroupRequest<T> countDistinctName(){
        return countDistinctNameAs("name_distinct_count");
    }

    public RetailGroupRequest<T> countDistinctNameAs(String alias){
        super.countDistinctProperty(alias, RetailGroup.NAME_PROPERTY);
        return this;
    }
    public RetailGroupRequest<T> countDistinctCreateTime(){
        return countDistinctCreateTimeAs("create_time_distinct_count");
    }

    public RetailGroupRequest<T> countDistinctCreateTimeAs(String alias){
        super.countDistinctProperty(alias, RetailGroup.CREATE_TIME_PROPERTY);
        return this;
    }
    public RetailGroupRequest<T> countDistinctUpdateTime(){
        return countDistinctUpdateTimeAs("update_time_distinct_count");
    }

    public RetailGroupRequest<T> countDistinctUpdateTimeAs(String alias){
        super.countDistinctProperty(alias, RetailGroup.UPDATE_TIME_PROPERTY);
        return this;
    }
    public RetailGroupRequest<T> countDistinctVersion(){
        return countDistinctVersionAs("version_distinct_count");
    }

    public RetailGroupRequest<T> countDistinctVersionAs(String alias){
        super.countDistinctProperty(alias, RetailGroup.VERSION_PROPERTY);
        return this;
    }
    public RetailGroupRequest<T> groupBySalesRegionsWithDetails(SalesRegionRequest subRequest){
       aggregate(RetailGroup.SALES_REGION_LIST_PROPERTY, subRequest);
       return this;
    }
    public RetailGroupRequest<T> groupByMemberAccountsWithDetails(MemberAccountRequest subRequest){
       aggregate(RetailGroup.MEMBER_ACCOUNT_LIST_PROPERTY, subRequest);
       return this;
    }
    public RetailGroupRequest<T> groupByProductCategoriesWithDetails(ProductCategoryRequest subRequest){
       aggregate(RetailGroup.PRODUCT_CATEGORY_LIST_PROPERTY, subRequest);
       return this;
    }
    public RetailGroupRequest<T> groupBySalesChannelsWithDetails(SalesChannelRequest subRequest){
       aggregate(RetailGroup.SALES_CHANNEL_LIST_PROPERTY, subRequest);
       return this;
    }
    public RetailGroupRequest<T> groupByOrderStatusesWithDetails(OrderStatusRequest subRequest){
       aggregate(RetailGroup.ORDER_STATUS_LIST_PROPERTY, subRequest);
       return this;
    }
    public RetailGroupRequest<T> groupByRefundStatusesWithDetails(RefundStatusRequest subRequest){
       aggregate(RetailGroup.REFUND_STATUS_LIST_PROPERTY, subRequest);
       return this;
    }

    public RetailGroupRequest<T> groupById(){
       groupBy(RetailGroup.ID_PROPERTY);
       return this;
    }

    public RetailGroupRequest<T> groupByIdAs(String retName){
       groupBy(retName, RetailGroup.ID_PROPERTY);
       return this;
    }

    public RetailGroupRequest<T> groupByIdWithFunction(String retName, AggrFunction function){
       groupBy(retName, RetailGroup.ID_PROPERTY, function);
       return this;
    }

    public RetailGroupRequest<T> groupByName(){
       groupBy(RetailGroup.NAME_PROPERTY);
       return this;
    }

    public RetailGroupRequest<T> groupByNameAs(String retName){
       groupBy(retName, RetailGroup.NAME_PROPERTY);
       return this;
    }

    public RetailGroupRequest<T> groupByNameWithFunction(String retName, AggrFunction function){
       groupBy(retName, RetailGroup.NAME_PROPERTY, function);
       return this;
    }

    public RetailGroupRequest<T> groupByCreateTime(){
       groupBy(RetailGroup.CREATE_TIME_PROPERTY);
       return this;
    }

    public RetailGroupRequest<T> groupByCreateTimeAs(String retName){
       groupBy(retName, RetailGroup.CREATE_TIME_PROPERTY);
       return this;
    }

    public RetailGroupRequest<T> groupByCreateTimeWithFunction(String retName, AggrFunction function){
       groupBy(retName, RetailGroup.CREATE_TIME_PROPERTY, function);
       return this;
    }

    public RetailGroupRequest<T> groupByUpdateTime(){
       groupBy(RetailGroup.UPDATE_TIME_PROPERTY);
       return this;
    }

    public RetailGroupRequest<T> groupByUpdateTimeAs(String retName){
       groupBy(retName, RetailGroup.UPDATE_TIME_PROPERTY);
       return this;
    }

    public RetailGroupRequest<T> groupByUpdateTimeWithFunction(String retName, AggrFunction function){
       groupBy(retName, RetailGroup.UPDATE_TIME_PROPERTY, function);
       return this;
    }

    public RetailGroupRequest<T> groupByVersion(){
       groupBy(RetailGroup.VERSION_PROPERTY);
       return this;
    }

    public RetailGroupRequest<T> groupByVersionAs(String retName){
       groupBy(retName, RetailGroup.VERSION_PROPERTY);
       return this;
    }

    public RetailGroupRequest<T> groupByVersionWithFunction(String retName, AggrFunction function){
       groupBy(retName, RetailGroup.VERSION_PROPERTY, function);
       return this;
    }



    public RetailGroupRequest<T> orderByIdAscending(){
       addOrderByAscending(RetailGroup.ID_PROPERTY);
       return this;
    }

    public RetailGroupRequest<T> orderByIdDescending(){
       addOrderByDescending(RetailGroup.ID_PROPERTY);
       return this;
    }

    public RetailGroupRequest<T> orderByNameAscending(){
       addOrderByAscending(RetailGroup.NAME_PROPERTY);
       return this;
    }

    public RetailGroupRequest<T> orderByNameDescending(){
       addOrderByDescending(RetailGroup.NAME_PROPERTY);
       return this;
    }
    public RetailGroupRequest<T> orderByNameAscendingUsingGBK(){
       addOrderByAscendingUsingGBK(RetailGroup.NAME_PROPERTY);
       return this;
    }

    public RetailGroupRequest<T> orderByNameDescendingUsingGBK(){
       addOrderByDescendingUsingGBK(RetailGroup.NAME_PROPERTY);
       return this;
    }
    public RetailGroupRequest<T> orderByCreateTimeAscending(){
       addOrderByAscending(RetailGroup.CREATE_TIME_PROPERTY);
       return this;
    }

    public RetailGroupRequest<T> orderByCreateTimeDescending(){
       addOrderByDescending(RetailGroup.CREATE_TIME_PROPERTY);
       return this;
    }

    public RetailGroupRequest<T> orderByUpdateTimeAscending(){
       addOrderByAscending(RetailGroup.UPDATE_TIME_PROPERTY);
       return this;
    }

    public RetailGroupRequest<T> orderByUpdateTimeDescending(){
       addOrderByDescending(RetailGroup.UPDATE_TIME_PROPERTY);
       return this;
    }

    public RetailGroupRequest<T> orderByVersionAscending(){
       addOrderByAscending(RetailGroup.VERSION_PROPERTY);
       return this;
    }

    public RetailGroupRequest<T> orderByVersionDescending(){
       addOrderByDescending(RetailGroup.VERSION_PROPERTY);
       return this;
    }


    public RetailGroupRequest<T> statsFromSalesRegionsAs(String name, SalesRegionRequest subRequest){
       return statsFromSalesRegionsAs(name, subRequest, false);
    }

    public RetailGroupRequest<T> statsFromSalesRegionsAs(String name, SalesRegionRequest subRequest, boolean singleResult){
       addRelationAggregate(name, subRequest, SalesRegion.RETAIL_GROUP_PROPERTY, singleResult,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "statsFromSalesRegionsAs", name, RetailGroup.SALES_REGION_LIST_PROPERTY));
       return this;
    }

    public RetailGroupRequest<T> statsFromSalesRegions(SalesRegionRequest subRequest){
       return statsFromSalesRegionsAs(REFINEMENTS, subRequest);
    }
    public RetailGroupRequest<T> statsFromMemberAccountsAs(String name, MemberAccountRequest subRequest){
       return statsFromMemberAccountsAs(name, subRequest, false);
    }

    public RetailGroupRequest<T> statsFromMemberAccountsAs(String name, MemberAccountRequest subRequest, boolean singleResult){
       addRelationAggregate(name, subRequest, MemberAccount.RETAIL_GROUP_PROPERTY, singleResult,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "statsFromMemberAccountsAs", name, RetailGroup.MEMBER_ACCOUNT_LIST_PROPERTY));
       return this;
    }

    public RetailGroupRequest<T> statsFromMemberAccounts(MemberAccountRequest subRequest){
       return statsFromMemberAccountsAs(REFINEMENTS, subRequest);
    }
    public RetailGroupRequest<T> statsFromProductCategoriesAs(String name, ProductCategoryRequest subRequest){
       return statsFromProductCategoriesAs(name, subRequest, false);
    }

    public RetailGroupRequest<T> statsFromProductCategoriesAs(String name, ProductCategoryRequest subRequest, boolean singleResult){
       addRelationAggregate(name, subRequest, ProductCategory.RETAIL_GROUP_PROPERTY, singleResult,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "statsFromProductCategoriesAs", name, RetailGroup.PRODUCT_CATEGORY_LIST_PROPERTY));
       return this;
    }

    public RetailGroupRequest<T> statsFromProductCategories(ProductCategoryRequest subRequest){
       return statsFromProductCategoriesAs(REFINEMENTS, subRequest);
    }
    public RetailGroupRequest<T> statsFromSalesChannelsAs(String name, SalesChannelRequest subRequest){
       return statsFromSalesChannelsAs(name, subRequest, false);
    }

    public RetailGroupRequest<T> statsFromSalesChannelsAs(String name, SalesChannelRequest subRequest, boolean singleResult){
       addRelationAggregate(name, subRequest, SalesChannel.RETAIL_GROUP_PROPERTY, singleResult,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "statsFromSalesChannelsAs", name, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
       return this;
    }

    public RetailGroupRequest<T> statsFromSalesChannels(SalesChannelRequest subRequest){
       return statsFromSalesChannelsAs(REFINEMENTS, subRequest);
    }
    public RetailGroupRequest<T> statsFromOrderStatusesAs(String name, OrderStatusRequest subRequest){
       return statsFromOrderStatusesAs(name, subRequest, false);
    }

    public RetailGroupRequest<T> statsFromOrderStatusesAs(String name, OrderStatusRequest subRequest, boolean singleResult){
       addRelationAggregate(name, subRequest, OrderStatus.RETAIL_GROUP_PROPERTY, singleResult,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "statsFromOrderStatusesAs", name, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
       return this;
    }

    public RetailGroupRequest<T> statsFromOrderStatuses(OrderStatusRequest subRequest){
       return statsFromOrderStatusesAs(REFINEMENTS, subRequest);
    }
    public RetailGroupRequest<T> statsFromRefundStatusesAs(String name, RefundStatusRequest subRequest){
       return statsFromRefundStatusesAs(name, subRequest, false);
    }

    public RetailGroupRequest<T> statsFromRefundStatusesAs(String name, RefundStatusRequest subRequest, boolean singleResult){
       addRelationAggregate(name, subRequest, RefundStatus.RETAIL_GROUP_PROPERTY, singleResult,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "statsFromRefundStatusesAs", name, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
       return this;
    }

    public RetailGroupRequest<T> statsFromRefundStatuses(RefundStatusRequest subRequest){
       return statsFromRefundStatusesAs(REFINEMENTS, subRequest);
    }
    public RetailGroupRequest<T> countSalesRegions(){
        addRelationCount("Count", Q.salesRegions().unlimited(), SalesRegion.RETAIL_GROUP_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countSalesRegions", null, RetailGroup.SALES_REGION_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> countSalesRegionsAs(String name){
        addRelationCount(name, Q.salesRegions().unlimited(), SalesRegion.RETAIL_GROUP_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countSalesRegionsAs", name, RetailGroup.SALES_REGION_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> countSalesRegionsWith(String name, SalesRegionRequest subRequest){
        addRelationCount(name, subRequest, SalesRegion.RETAIL_GROUP_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countSalesRegionsWith", name, RetailGroup.SALES_REGION_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> countMemberAccounts(){
        addRelationCount("Count", Q.memberAccounts().unlimited(), MemberAccount.RETAIL_GROUP_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countMemberAccounts", null, RetailGroup.MEMBER_ACCOUNT_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> countMemberAccountsAs(String name){
        addRelationCount(name, Q.memberAccounts().unlimited(), MemberAccount.RETAIL_GROUP_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countMemberAccountsAs", name, RetailGroup.MEMBER_ACCOUNT_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> countMemberAccountsWith(String name, MemberAccountRequest subRequest){
        addRelationCount(name, subRequest, MemberAccount.RETAIL_GROUP_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countMemberAccountsWith", name, RetailGroup.MEMBER_ACCOUNT_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> countProductCategories(){
        addRelationCount("Count", Q.productCategories().unlimited(), ProductCategory.RETAIL_GROUP_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countProductCategories", null, RetailGroup.PRODUCT_CATEGORY_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> countProductCategoriesAs(String name){
        addRelationCount(name, Q.productCategories().unlimited(), ProductCategory.RETAIL_GROUP_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countProductCategoriesAs", name, RetailGroup.PRODUCT_CATEGORY_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> countProductCategoriesWith(String name, ProductCategoryRequest subRequest){
        addRelationCount(name, subRequest, ProductCategory.RETAIL_GROUP_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countProductCategoriesWith", name, RetailGroup.PRODUCT_CATEGORY_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> countSalesChannels(){
        addRelationCount("Count", Q.salesChannels().unlimited(), SalesChannel.RETAIL_GROUP_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countSalesChannels", null, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> countSalesChannelsAs(String name){
        addRelationCount(name, Q.salesChannels().unlimited(), SalesChannel.RETAIL_GROUP_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countSalesChannelsAs", name, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> countSalesChannelsWith(String name, SalesChannelRequest subRequest){
        addRelationCount(name, subRequest, SalesChannel.RETAIL_GROUP_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countSalesChannelsWith", name, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> countOrderStatuses(){
        addRelationCount("Count", Q.orderStatuses().unlimited(), OrderStatus.RETAIL_GROUP_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countOrderStatuses", null, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> countOrderStatusesAs(String name){
        addRelationCount(name, Q.orderStatuses().unlimited(), OrderStatus.RETAIL_GROUP_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countOrderStatusesAs", name, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> countOrderStatusesWith(String name, OrderStatusRequest subRequest){
        addRelationCount(name, subRequest, OrderStatus.RETAIL_GROUP_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countOrderStatusesWith", name, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> countRefundStatuses(){
        addRelationCount("Count", Q.refundStatuses().unlimited(), RefundStatus.RETAIL_GROUP_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countRefundStatuses", null, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> countRefundStatusesAs(String name){
        addRelationCount(name, Q.refundStatuses().unlimited(), RefundStatus.RETAIL_GROUP_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countRefundStatusesAs", name, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> countRefundStatusesWith(String name, RefundStatusRequest subRequest){
        addRelationCount(name, subRequest, RefundStatus.RETAIL_GROUP_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countRefundStatusesWith", name, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> minDisplayOrderOfSalesChannels(){
        addRelationScalarAggregate("minDisplayOrderOfSalesChannels", Q.salesChannels().unlimited(),
            SalesChannel.RETAIL_GROUP_PROPERTY, SalesChannel.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minDisplayOrderOfSalesChannels", null, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> minDisplayOrderOfSalesChannelsAs(String name){
        return minDisplayOrderOfSalesChannelsAs(name, Q.salesChannels().unlimited());
    }

    public RetailGroupRequest<T> minDisplayOrderOfSalesChannelsAs(String name, SalesChannelRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesChannel.RETAIL_GROUP_PROPERTY,
            SalesChannel.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minDisplayOrderOfSalesChannelsAs", name, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> maxDisplayOrderOfSalesChannels(){
        addRelationScalarAggregate("maxDisplayOrderOfSalesChannels", Q.salesChannels().unlimited(),
            SalesChannel.RETAIL_GROUP_PROPERTY, SalesChannel.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxDisplayOrderOfSalesChannels", null, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> maxDisplayOrderOfSalesChannelsAs(String name){
        return maxDisplayOrderOfSalesChannelsAs(name, Q.salesChannels().unlimited());
    }

    public RetailGroupRequest<T> maxDisplayOrderOfSalesChannelsAs(String name, SalesChannelRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesChannel.RETAIL_GROUP_PROPERTY,
            SalesChannel.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxDisplayOrderOfSalesChannelsAs", name, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> sumDisplayOrderOfSalesChannels(){
        addRelationScalarAggregate("sumDisplayOrderOfSalesChannels", Q.salesChannels().unlimited(),
            SalesChannel.RETAIL_GROUP_PROPERTY, SalesChannel.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumDisplayOrderOfSalesChannels", null, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> sumDisplayOrderOfSalesChannelsAs(String name){
        return sumDisplayOrderOfSalesChannelsAs(name, Q.salesChannels().unlimited());
    }

    public RetailGroupRequest<T> sumDisplayOrderOfSalesChannelsAs(String name, SalesChannelRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesChannel.RETAIL_GROUP_PROPERTY,
            SalesChannel.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumDisplayOrderOfSalesChannelsAs", name, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> avgDisplayOrderOfSalesChannels(){
        addRelationScalarAggregate("avgDisplayOrderOfSalesChannels", Q.salesChannels().unlimited(),
            SalesChannel.RETAIL_GROUP_PROPERTY, SalesChannel.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgDisplayOrderOfSalesChannels", null, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> avgDisplayOrderOfSalesChannelsAs(String name){
        return avgDisplayOrderOfSalesChannelsAs(name, Q.salesChannels().unlimited());
    }

    public RetailGroupRequest<T> avgDisplayOrderOfSalesChannelsAs(String name, SalesChannelRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesChannel.RETAIL_GROUP_PROPERTY,
            SalesChannel.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgDisplayOrderOfSalesChannelsAs", name, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> standardDeviationDisplayOrderOfSalesChannels(){
        addRelationScalarAggregate("stdDevDisplayOrderOfSalesChannels", Q.salesChannels().unlimited(),
            SalesChannel.RETAIL_GROUP_PROPERTY, SalesChannel.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationDisplayOrderOfSalesChannels", null, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> standardDeviationDisplayOrderOfSalesChannelsAs(String name){
        return standardDeviationDisplayOrderOfSalesChannelsAs(name, Q.salesChannels().unlimited());
    }

    public RetailGroupRequest<T> standardDeviationDisplayOrderOfSalesChannelsAs(String name, SalesChannelRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesChannel.RETAIL_GROUP_PROPERTY,
            SalesChannel.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationDisplayOrderOfSalesChannelsAs", name, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> squareRootOfPopulationStandardDeviationDisplayOrderOfSalesChannels(){
        addRelationScalarAggregate("stdDevPopDisplayOrderOfSalesChannels", Q.salesChannels().unlimited(),
            SalesChannel.RETAIL_GROUP_PROPERTY, SalesChannel.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationDisplayOrderOfSalesChannels", null, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> squareRootOfPopulationStandardDeviationDisplayOrderOfSalesChannelsAs(String name){
        return squareRootOfPopulationStandardDeviationDisplayOrderOfSalesChannelsAs(name, Q.salesChannels().unlimited());
    }

    public RetailGroupRequest<T> squareRootOfPopulationStandardDeviationDisplayOrderOfSalesChannelsAs(String name, SalesChannelRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesChannel.RETAIL_GROUP_PROPERTY,
            SalesChannel.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationDisplayOrderOfSalesChannelsAs", name, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> sampleVarianceDisplayOrderOfSalesChannels(){
        addRelationScalarAggregate("varSampDisplayOrderOfSalesChannels", Q.salesChannels().unlimited(),
            SalesChannel.RETAIL_GROUP_PROPERTY, SalesChannel.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceDisplayOrderOfSalesChannels", null, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> sampleVarianceDisplayOrderOfSalesChannelsAs(String name){
        return sampleVarianceDisplayOrderOfSalesChannelsAs(name, Q.salesChannels().unlimited());
    }

    public RetailGroupRequest<T> sampleVarianceDisplayOrderOfSalesChannelsAs(String name, SalesChannelRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesChannel.RETAIL_GROUP_PROPERTY,
            SalesChannel.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceDisplayOrderOfSalesChannelsAs", name, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> samplePopulationVarianceDisplayOrderOfSalesChannels(){
        addRelationScalarAggregate("varPopDisplayOrderOfSalesChannels", Q.salesChannels().unlimited(),
            SalesChannel.RETAIL_GROUP_PROPERTY, SalesChannel.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceDisplayOrderOfSalesChannels", null, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> samplePopulationVarianceDisplayOrderOfSalesChannelsAs(String name){
        return samplePopulationVarianceDisplayOrderOfSalesChannelsAs(name, Q.salesChannels().unlimited());
    }

    public RetailGroupRequest<T> samplePopulationVarianceDisplayOrderOfSalesChannelsAs(String name, SalesChannelRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesChannel.RETAIL_GROUP_PROPERTY,
            SalesChannel.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceDisplayOrderOfSalesChannelsAs", name, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> minProgressOfSalesChannels(){
        addRelationScalarAggregate("minProgressOfSalesChannels", Q.salesChannels().unlimited(),
            SalesChannel.RETAIL_GROUP_PROPERTY, SalesChannel.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minProgressOfSalesChannels", null, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> minProgressOfSalesChannelsAs(String name){
        return minProgressOfSalesChannelsAs(name, Q.salesChannels().unlimited());
    }

    public RetailGroupRequest<T> minProgressOfSalesChannelsAs(String name, SalesChannelRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesChannel.RETAIL_GROUP_PROPERTY,
            SalesChannel.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minProgressOfSalesChannelsAs", name, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> maxProgressOfSalesChannels(){
        addRelationScalarAggregate("maxProgressOfSalesChannels", Q.salesChannels().unlimited(),
            SalesChannel.RETAIL_GROUP_PROPERTY, SalesChannel.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxProgressOfSalesChannels", null, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> maxProgressOfSalesChannelsAs(String name){
        return maxProgressOfSalesChannelsAs(name, Q.salesChannels().unlimited());
    }

    public RetailGroupRequest<T> maxProgressOfSalesChannelsAs(String name, SalesChannelRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesChannel.RETAIL_GROUP_PROPERTY,
            SalesChannel.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxProgressOfSalesChannelsAs", name, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> sumProgressOfSalesChannels(){
        addRelationScalarAggregate("sumProgressOfSalesChannels", Q.salesChannels().unlimited(),
            SalesChannel.RETAIL_GROUP_PROPERTY, SalesChannel.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumProgressOfSalesChannels", null, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> sumProgressOfSalesChannelsAs(String name){
        return sumProgressOfSalesChannelsAs(name, Q.salesChannels().unlimited());
    }

    public RetailGroupRequest<T> sumProgressOfSalesChannelsAs(String name, SalesChannelRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesChannel.RETAIL_GROUP_PROPERTY,
            SalesChannel.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumProgressOfSalesChannelsAs", name, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> avgProgressOfSalesChannels(){
        addRelationScalarAggregate("avgProgressOfSalesChannels", Q.salesChannels().unlimited(),
            SalesChannel.RETAIL_GROUP_PROPERTY, SalesChannel.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgProgressOfSalesChannels", null, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> avgProgressOfSalesChannelsAs(String name){
        return avgProgressOfSalesChannelsAs(name, Q.salesChannels().unlimited());
    }

    public RetailGroupRequest<T> avgProgressOfSalesChannelsAs(String name, SalesChannelRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesChannel.RETAIL_GROUP_PROPERTY,
            SalesChannel.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgProgressOfSalesChannelsAs", name, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> standardDeviationProgressOfSalesChannels(){
        addRelationScalarAggregate("stdDevProgressOfSalesChannels", Q.salesChannels().unlimited(),
            SalesChannel.RETAIL_GROUP_PROPERTY, SalesChannel.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationProgressOfSalesChannels", null, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> standardDeviationProgressOfSalesChannelsAs(String name){
        return standardDeviationProgressOfSalesChannelsAs(name, Q.salesChannels().unlimited());
    }

    public RetailGroupRequest<T> standardDeviationProgressOfSalesChannelsAs(String name, SalesChannelRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesChannel.RETAIL_GROUP_PROPERTY,
            SalesChannel.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationProgressOfSalesChannelsAs", name, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> squareRootOfPopulationStandardDeviationProgressOfSalesChannels(){
        addRelationScalarAggregate("stdDevPopProgressOfSalesChannels", Q.salesChannels().unlimited(),
            SalesChannel.RETAIL_GROUP_PROPERTY, SalesChannel.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationProgressOfSalesChannels", null, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> squareRootOfPopulationStandardDeviationProgressOfSalesChannelsAs(String name){
        return squareRootOfPopulationStandardDeviationProgressOfSalesChannelsAs(name, Q.salesChannels().unlimited());
    }

    public RetailGroupRequest<T> squareRootOfPopulationStandardDeviationProgressOfSalesChannelsAs(String name, SalesChannelRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesChannel.RETAIL_GROUP_PROPERTY,
            SalesChannel.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationProgressOfSalesChannelsAs", name, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> sampleVarianceProgressOfSalesChannels(){
        addRelationScalarAggregate("varSampProgressOfSalesChannels", Q.salesChannels().unlimited(),
            SalesChannel.RETAIL_GROUP_PROPERTY, SalesChannel.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceProgressOfSalesChannels", null, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> sampleVarianceProgressOfSalesChannelsAs(String name){
        return sampleVarianceProgressOfSalesChannelsAs(name, Q.salesChannels().unlimited());
    }

    public RetailGroupRequest<T> sampleVarianceProgressOfSalesChannelsAs(String name, SalesChannelRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesChannel.RETAIL_GROUP_PROPERTY,
            SalesChannel.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceProgressOfSalesChannelsAs", name, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> samplePopulationVarianceProgressOfSalesChannels(){
        addRelationScalarAggregate("varPopProgressOfSalesChannels", Q.salesChannels().unlimited(),
            SalesChannel.RETAIL_GROUP_PROPERTY, SalesChannel.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceProgressOfSalesChannels", null, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> samplePopulationVarianceProgressOfSalesChannelsAs(String name){
        return samplePopulationVarianceProgressOfSalesChannelsAs(name, Q.salesChannels().unlimited());
    }

    public RetailGroupRequest<T> samplePopulationVarianceProgressOfSalesChannelsAs(String name, SalesChannelRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesChannel.RETAIL_GROUP_PROPERTY,
            SalesChannel.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceProgressOfSalesChannelsAs", name, RetailGroup.SALES_CHANNEL_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> minDisplayOrderOfOrderStatuses(){
        addRelationScalarAggregate("minDisplayOrderOfOrderStatuses", Q.orderStatuses().unlimited(),
            OrderStatus.RETAIL_GROUP_PROPERTY, OrderStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minDisplayOrderOfOrderStatuses", null, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> minDisplayOrderOfOrderStatusesAs(String name){
        return minDisplayOrderOfOrderStatusesAs(name, Q.orderStatuses().unlimited());
    }

    public RetailGroupRequest<T> minDisplayOrderOfOrderStatusesAs(String name, OrderStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, OrderStatus.RETAIL_GROUP_PROPERTY,
            OrderStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minDisplayOrderOfOrderStatusesAs", name, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> maxDisplayOrderOfOrderStatuses(){
        addRelationScalarAggregate("maxDisplayOrderOfOrderStatuses", Q.orderStatuses().unlimited(),
            OrderStatus.RETAIL_GROUP_PROPERTY, OrderStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxDisplayOrderOfOrderStatuses", null, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> maxDisplayOrderOfOrderStatusesAs(String name){
        return maxDisplayOrderOfOrderStatusesAs(name, Q.orderStatuses().unlimited());
    }

    public RetailGroupRequest<T> maxDisplayOrderOfOrderStatusesAs(String name, OrderStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, OrderStatus.RETAIL_GROUP_PROPERTY,
            OrderStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxDisplayOrderOfOrderStatusesAs", name, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> sumDisplayOrderOfOrderStatuses(){
        addRelationScalarAggregate("sumDisplayOrderOfOrderStatuses", Q.orderStatuses().unlimited(),
            OrderStatus.RETAIL_GROUP_PROPERTY, OrderStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumDisplayOrderOfOrderStatuses", null, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> sumDisplayOrderOfOrderStatusesAs(String name){
        return sumDisplayOrderOfOrderStatusesAs(name, Q.orderStatuses().unlimited());
    }

    public RetailGroupRequest<T> sumDisplayOrderOfOrderStatusesAs(String name, OrderStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, OrderStatus.RETAIL_GROUP_PROPERTY,
            OrderStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumDisplayOrderOfOrderStatusesAs", name, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> avgDisplayOrderOfOrderStatuses(){
        addRelationScalarAggregate("avgDisplayOrderOfOrderStatuses", Q.orderStatuses().unlimited(),
            OrderStatus.RETAIL_GROUP_PROPERTY, OrderStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgDisplayOrderOfOrderStatuses", null, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> avgDisplayOrderOfOrderStatusesAs(String name){
        return avgDisplayOrderOfOrderStatusesAs(name, Q.orderStatuses().unlimited());
    }

    public RetailGroupRequest<T> avgDisplayOrderOfOrderStatusesAs(String name, OrderStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, OrderStatus.RETAIL_GROUP_PROPERTY,
            OrderStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgDisplayOrderOfOrderStatusesAs", name, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> standardDeviationDisplayOrderOfOrderStatuses(){
        addRelationScalarAggregate("stdDevDisplayOrderOfOrderStatuses", Q.orderStatuses().unlimited(),
            OrderStatus.RETAIL_GROUP_PROPERTY, OrderStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationDisplayOrderOfOrderStatuses", null, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> standardDeviationDisplayOrderOfOrderStatusesAs(String name){
        return standardDeviationDisplayOrderOfOrderStatusesAs(name, Q.orderStatuses().unlimited());
    }

    public RetailGroupRequest<T> standardDeviationDisplayOrderOfOrderStatusesAs(String name, OrderStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, OrderStatus.RETAIL_GROUP_PROPERTY,
            OrderStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationDisplayOrderOfOrderStatusesAs", name, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> squareRootOfPopulationStandardDeviationDisplayOrderOfOrderStatuses(){
        addRelationScalarAggregate("stdDevPopDisplayOrderOfOrderStatuses", Q.orderStatuses().unlimited(),
            OrderStatus.RETAIL_GROUP_PROPERTY, OrderStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationDisplayOrderOfOrderStatuses", null, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> squareRootOfPopulationStandardDeviationDisplayOrderOfOrderStatusesAs(String name){
        return squareRootOfPopulationStandardDeviationDisplayOrderOfOrderStatusesAs(name, Q.orderStatuses().unlimited());
    }

    public RetailGroupRequest<T> squareRootOfPopulationStandardDeviationDisplayOrderOfOrderStatusesAs(String name, OrderStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, OrderStatus.RETAIL_GROUP_PROPERTY,
            OrderStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationDisplayOrderOfOrderStatusesAs", name, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> sampleVarianceDisplayOrderOfOrderStatuses(){
        addRelationScalarAggregate("varSampDisplayOrderOfOrderStatuses", Q.orderStatuses().unlimited(),
            OrderStatus.RETAIL_GROUP_PROPERTY, OrderStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceDisplayOrderOfOrderStatuses", null, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> sampleVarianceDisplayOrderOfOrderStatusesAs(String name){
        return sampleVarianceDisplayOrderOfOrderStatusesAs(name, Q.orderStatuses().unlimited());
    }

    public RetailGroupRequest<T> sampleVarianceDisplayOrderOfOrderStatusesAs(String name, OrderStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, OrderStatus.RETAIL_GROUP_PROPERTY,
            OrderStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceDisplayOrderOfOrderStatusesAs", name, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> samplePopulationVarianceDisplayOrderOfOrderStatuses(){
        addRelationScalarAggregate("varPopDisplayOrderOfOrderStatuses", Q.orderStatuses().unlimited(),
            OrderStatus.RETAIL_GROUP_PROPERTY, OrderStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceDisplayOrderOfOrderStatuses", null, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> samplePopulationVarianceDisplayOrderOfOrderStatusesAs(String name){
        return samplePopulationVarianceDisplayOrderOfOrderStatusesAs(name, Q.orderStatuses().unlimited());
    }

    public RetailGroupRequest<T> samplePopulationVarianceDisplayOrderOfOrderStatusesAs(String name, OrderStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, OrderStatus.RETAIL_GROUP_PROPERTY,
            OrderStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceDisplayOrderOfOrderStatusesAs", name, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> minProgressOfOrderStatuses(){
        addRelationScalarAggregate("minProgressOfOrderStatuses", Q.orderStatuses().unlimited(),
            OrderStatus.RETAIL_GROUP_PROPERTY, OrderStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minProgressOfOrderStatuses", null, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> minProgressOfOrderStatusesAs(String name){
        return minProgressOfOrderStatusesAs(name, Q.orderStatuses().unlimited());
    }

    public RetailGroupRequest<T> minProgressOfOrderStatusesAs(String name, OrderStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, OrderStatus.RETAIL_GROUP_PROPERTY,
            OrderStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minProgressOfOrderStatusesAs", name, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> maxProgressOfOrderStatuses(){
        addRelationScalarAggregate("maxProgressOfOrderStatuses", Q.orderStatuses().unlimited(),
            OrderStatus.RETAIL_GROUP_PROPERTY, OrderStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxProgressOfOrderStatuses", null, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> maxProgressOfOrderStatusesAs(String name){
        return maxProgressOfOrderStatusesAs(name, Q.orderStatuses().unlimited());
    }

    public RetailGroupRequest<T> maxProgressOfOrderStatusesAs(String name, OrderStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, OrderStatus.RETAIL_GROUP_PROPERTY,
            OrderStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxProgressOfOrderStatusesAs", name, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> sumProgressOfOrderStatuses(){
        addRelationScalarAggregate("sumProgressOfOrderStatuses", Q.orderStatuses().unlimited(),
            OrderStatus.RETAIL_GROUP_PROPERTY, OrderStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumProgressOfOrderStatuses", null, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> sumProgressOfOrderStatusesAs(String name){
        return sumProgressOfOrderStatusesAs(name, Q.orderStatuses().unlimited());
    }

    public RetailGroupRequest<T> sumProgressOfOrderStatusesAs(String name, OrderStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, OrderStatus.RETAIL_GROUP_PROPERTY,
            OrderStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumProgressOfOrderStatusesAs", name, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> avgProgressOfOrderStatuses(){
        addRelationScalarAggregate("avgProgressOfOrderStatuses", Q.orderStatuses().unlimited(),
            OrderStatus.RETAIL_GROUP_PROPERTY, OrderStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgProgressOfOrderStatuses", null, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> avgProgressOfOrderStatusesAs(String name){
        return avgProgressOfOrderStatusesAs(name, Q.orderStatuses().unlimited());
    }

    public RetailGroupRequest<T> avgProgressOfOrderStatusesAs(String name, OrderStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, OrderStatus.RETAIL_GROUP_PROPERTY,
            OrderStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgProgressOfOrderStatusesAs", name, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> standardDeviationProgressOfOrderStatuses(){
        addRelationScalarAggregate("stdDevProgressOfOrderStatuses", Q.orderStatuses().unlimited(),
            OrderStatus.RETAIL_GROUP_PROPERTY, OrderStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationProgressOfOrderStatuses", null, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> standardDeviationProgressOfOrderStatusesAs(String name){
        return standardDeviationProgressOfOrderStatusesAs(name, Q.orderStatuses().unlimited());
    }

    public RetailGroupRequest<T> standardDeviationProgressOfOrderStatusesAs(String name, OrderStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, OrderStatus.RETAIL_GROUP_PROPERTY,
            OrderStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationProgressOfOrderStatusesAs", name, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> squareRootOfPopulationStandardDeviationProgressOfOrderStatuses(){
        addRelationScalarAggregate("stdDevPopProgressOfOrderStatuses", Q.orderStatuses().unlimited(),
            OrderStatus.RETAIL_GROUP_PROPERTY, OrderStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationProgressOfOrderStatuses", null, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> squareRootOfPopulationStandardDeviationProgressOfOrderStatusesAs(String name){
        return squareRootOfPopulationStandardDeviationProgressOfOrderStatusesAs(name, Q.orderStatuses().unlimited());
    }

    public RetailGroupRequest<T> squareRootOfPopulationStandardDeviationProgressOfOrderStatusesAs(String name, OrderStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, OrderStatus.RETAIL_GROUP_PROPERTY,
            OrderStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationProgressOfOrderStatusesAs", name, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> sampleVarianceProgressOfOrderStatuses(){
        addRelationScalarAggregate("varSampProgressOfOrderStatuses", Q.orderStatuses().unlimited(),
            OrderStatus.RETAIL_GROUP_PROPERTY, OrderStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceProgressOfOrderStatuses", null, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> sampleVarianceProgressOfOrderStatusesAs(String name){
        return sampleVarianceProgressOfOrderStatusesAs(name, Q.orderStatuses().unlimited());
    }

    public RetailGroupRequest<T> sampleVarianceProgressOfOrderStatusesAs(String name, OrderStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, OrderStatus.RETAIL_GROUP_PROPERTY,
            OrderStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceProgressOfOrderStatusesAs", name, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> samplePopulationVarianceProgressOfOrderStatuses(){
        addRelationScalarAggregate("varPopProgressOfOrderStatuses", Q.orderStatuses().unlimited(),
            OrderStatus.RETAIL_GROUP_PROPERTY, OrderStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceProgressOfOrderStatuses", null, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> samplePopulationVarianceProgressOfOrderStatusesAs(String name){
        return samplePopulationVarianceProgressOfOrderStatusesAs(name, Q.orderStatuses().unlimited());
    }

    public RetailGroupRequest<T> samplePopulationVarianceProgressOfOrderStatusesAs(String name, OrderStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, OrderStatus.RETAIL_GROUP_PROPERTY,
            OrderStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceProgressOfOrderStatusesAs", name, RetailGroup.ORDER_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> minDisplayOrderOfRefundStatuses(){
        addRelationScalarAggregate("minDisplayOrderOfRefundStatuses", Q.refundStatuses().unlimited(),
            RefundStatus.RETAIL_GROUP_PROPERTY, RefundStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minDisplayOrderOfRefundStatuses", null, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> minDisplayOrderOfRefundStatusesAs(String name){
        return minDisplayOrderOfRefundStatusesAs(name, Q.refundStatuses().unlimited());
    }

    public RetailGroupRequest<T> minDisplayOrderOfRefundStatusesAs(String name, RefundStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, RefundStatus.RETAIL_GROUP_PROPERTY,
            RefundStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minDisplayOrderOfRefundStatusesAs", name, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> maxDisplayOrderOfRefundStatuses(){
        addRelationScalarAggregate("maxDisplayOrderOfRefundStatuses", Q.refundStatuses().unlimited(),
            RefundStatus.RETAIL_GROUP_PROPERTY, RefundStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxDisplayOrderOfRefundStatuses", null, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> maxDisplayOrderOfRefundStatusesAs(String name){
        return maxDisplayOrderOfRefundStatusesAs(name, Q.refundStatuses().unlimited());
    }

    public RetailGroupRequest<T> maxDisplayOrderOfRefundStatusesAs(String name, RefundStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, RefundStatus.RETAIL_GROUP_PROPERTY,
            RefundStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxDisplayOrderOfRefundStatusesAs", name, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> sumDisplayOrderOfRefundStatuses(){
        addRelationScalarAggregate("sumDisplayOrderOfRefundStatuses", Q.refundStatuses().unlimited(),
            RefundStatus.RETAIL_GROUP_PROPERTY, RefundStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumDisplayOrderOfRefundStatuses", null, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> sumDisplayOrderOfRefundStatusesAs(String name){
        return sumDisplayOrderOfRefundStatusesAs(name, Q.refundStatuses().unlimited());
    }

    public RetailGroupRequest<T> sumDisplayOrderOfRefundStatusesAs(String name, RefundStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, RefundStatus.RETAIL_GROUP_PROPERTY,
            RefundStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumDisplayOrderOfRefundStatusesAs", name, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> avgDisplayOrderOfRefundStatuses(){
        addRelationScalarAggregate("avgDisplayOrderOfRefundStatuses", Q.refundStatuses().unlimited(),
            RefundStatus.RETAIL_GROUP_PROPERTY, RefundStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgDisplayOrderOfRefundStatuses", null, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> avgDisplayOrderOfRefundStatusesAs(String name){
        return avgDisplayOrderOfRefundStatusesAs(name, Q.refundStatuses().unlimited());
    }

    public RetailGroupRequest<T> avgDisplayOrderOfRefundStatusesAs(String name, RefundStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, RefundStatus.RETAIL_GROUP_PROPERTY,
            RefundStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgDisplayOrderOfRefundStatusesAs", name, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> standardDeviationDisplayOrderOfRefundStatuses(){
        addRelationScalarAggregate("stdDevDisplayOrderOfRefundStatuses", Q.refundStatuses().unlimited(),
            RefundStatus.RETAIL_GROUP_PROPERTY, RefundStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationDisplayOrderOfRefundStatuses", null, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> standardDeviationDisplayOrderOfRefundStatusesAs(String name){
        return standardDeviationDisplayOrderOfRefundStatusesAs(name, Q.refundStatuses().unlimited());
    }

    public RetailGroupRequest<T> standardDeviationDisplayOrderOfRefundStatusesAs(String name, RefundStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, RefundStatus.RETAIL_GROUP_PROPERTY,
            RefundStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationDisplayOrderOfRefundStatusesAs", name, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> squareRootOfPopulationStandardDeviationDisplayOrderOfRefundStatuses(){
        addRelationScalarAggregate("stdDevPopDisplayOrderOfRefundStatuses", Q.refundStatuses().unlimited(),
            RefundStatus.RETAIL_GROUP_PROPERTY, RefundStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationDisplayOrderOfRefundStatuses", null, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> squareRootOfPopulationStandardDeviationDisplayOrderOfRefundStatusesAs(String name){
        return squareRootOfPopulationStandardDeviationDisplayOrderOfRefundStatusesAs(name, Q.refundStatuses().unlimited());
    }

    public RetailGroupRequest<T> squareRootOfPopulationStandardDeviationDisplayOrderOfRefundStatusesAs(String name, RefundStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, RefundStatus.RETAIL_GROUP_PROPERTY,
            RefundStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationDisplayOrderOfRefundStatusesAs", name, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> sampleVarianceDisplayOrderOfRefundStatuses(){
        addRelationScalarAggregate("varSampDisplayOrderOfRefundStatuses", Q.refundStatuses().unlimited(),
            RefundStatus.RETAIL_GROUP_PROPERTY, RefundStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceDisplayOrderOfRefundStatuses", null, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> sampleVarianceDisplayOrderOfRefundStatusesAs(String name){
        return sampleVarianceDisplayOrderOfRefundStatusesAs(name, Q.refundStatuses().unlimited());
    }

    public RetailGroupRequest<T> sampleVarianceDisplayOrderOfRefundStatusesAs(String name, RefundStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, RefundStatus.RETAIL_GROUP_PROPERTY,
            RefundStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceDisplayOrderOfRefundStatusesAs", name, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> samplePopulationVarianceDisplayOrderOfRefundStatuses(){
        addRelationScalarAggregate("varPopDisplayOrderOfRefundStatuses", Q.refundStatuses().unlimited(),
            RefundStatus.RETAIL_GROUP_PROPERTY, RefundStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceDisplayOrderOfRefundStatuses", null, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> samplePopulationVarianceDisplayOrderOfRefundStatusesAs(String name){
        return samplePopulationVarianceDisplayOrderOfRefundStatusesAs(name, Q.refundStatuses().unlimited());
    }

    public RetailGroupRequest<T> samplePopulationVarianceDisplayOrderOfRefundStatusesAs(String name, RefundStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, RefundStatus.RETAIL_GROUP_PROPERTY,
            RefundStatus.DISPLAY_ORDER_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceDisplayOrderOfRefundStatusesAs", name, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> minProgressOfRefundStatuses(){
        addRelationScalarAggregate("minProgressOfRefundStatuses", Q.refundStatuses().unlimited(),
            RefundStatus.RETAIL_GROUP_PROPERTY, RefundStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minProgressOfRefundStatuses", null, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> minProgressOfRefundStatusesAs(String name){
        return minProgressOfRefundStatusesAs(name, Q.refundStatuses().unlimited());
    }

    public RetailGroupRequest<T> minProgressOfRefundStatusesAs(String name, RefundStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, RefundStatus.RETAIL_GROUP_PROPERTY,
            RefundStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minProgressOfRefundStatusesAs", name, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> maxProgressOfRefundStatuses(){
        addRelationScalarAggregate("maxProgressOfRefundStatuses", Q.refundStatuses().unlimited(),
            RefundStatus.RETAIL_GROUP_PROPERTY, RefundStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxProgressOfRefundStatuses", null, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> maxProgressOfRefundStatusesAs(String name){
        return maxProgressOfRefundStatusesAs(name, Q.refundStatuses().unlimited());
    }

    public RetailGroupRequest<T> maxProgressOfRefundStatusesAs(String name, RefundStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, RefundStatus.RETAIL_GROUP_PROPERTY,
            RefundStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxProgressOfRefundStatusesAs", name, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> sumProgressOfRefundStatuses(){
        addRelationScalarAggregate("sumProgressOfRefundStatuses", Q.refundStatuses().unlimited(),
            RefundStatus.RETAIL_GROUP_PROPERTY, RefundStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumProgressOfRefundStatuses", null, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> sumProgressOfRefundStatusesAs(String name){
        return sumProgressOfRefundStatusesAs(name, Q.refundStatuses().unlimited());
    }

    public RetailGroupRequest<T> sumProgressOfRefundStatusesAs(String name, RefundStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, RefundStatus.RETAIL_GROUP_PROPERTY,
            RefundStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumProgressOfRefundStatusesAs", name, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> avgProgressOfRefundStatuses(){
        addRelationScalarAggregate("avgProgressOfRefundStatuses", Q.refundStatuses().unlimited(),
            RefundStatus.RETAIL_GROUP_PROPERTY, RefundStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgProgressOfRefundStatuses", null, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> avgProgressOfRefundStatusesAs(String name){
        return avgProgressOfRefundStatusesAs(name, Q.refundStatuses().unlimited());
    }

    public RetailGroupRequest<T> avgProgressOfRefundStatusesAs(String name, RefundStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, RefundStatus.RETAIL_GROUP_PROPERTY,
            RefundStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgProgressOfRefundStatusesAs", name, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> standardDeviationProgressOfRefundStatuses(){
        addRelationScalarAggregate("stdDevProgressOfRefundStatuses", Q.refundStatuses().unlimited(),
            RefundStatus.RETAIL_GROUP_PROPERTY, RefundStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationProgressOfRefundStatuses", null, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> standardDeviationProgressOfRefundStatusesAs(String name){
        return standardDeviationProgressOfRefundStatusesAs(name, Q.refundStatuses().unlimited());
    }

    public RetailGroupRequest<T> standardDeviationProgressOfRefundStatusesAs(String name, RefundStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, RefundStatus.RETAIL_GROUP_PROPERTY,
            RefundStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationProgressOfRefundStatusesAs", name, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> squareRootOfPopulationStandardDeviationProgressOfRefundStatuses(){
        addRelationScalarAggregate("stdDevPopProgressOfRefundStatuses", Q.refundStatuses().unlimited(),
            RefundStatus.RETAIL_GROUP_PROPERTY, RefundStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationProgressOfRefundStatuses", null, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> squareRootOfPopulationStandardDeviationProgressOfRefundStatusesAs(String name){
        return squareRootOfPopulationStandardDeviationProgressOfRefundStatusesAs(name, Q.refundStatuses().unlimited());
    }

    public RetailGroupRequest<T> squareRootOfPopulationStandardDeviationProgressOfRefundStatusesAs(String name, RefundStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, RefundStatus.RETAIL_GROUP_PROPERTY,
            RefundStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationProgressOfRefundStatusesAs", name, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> sampleVarianceProgressOfRefundStatuses(){
        addRelationScalarAggregate("varSampProgressOfRefundStatuses", Q.refundStatuses().unlimited(),
            RefundStatus.RETAIL_GROUP_PROPERTY, RefundStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceProgressOfRefundStatuses", null, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> sampleVarianceProgressOfRefundStatusesAs(String name){
        return sampleVarianceProgressOfRefundStatusesAs(name, Q.refundStatuses().unlimited());
    }

    public RetailGroupRequest<T> sampleVarianceProgressOfRefundStatusesAs(String name, RefundStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, RefundStatus.RETAIL_GROUP_PROPERTY,
            RefundStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceProgressOfRefundStatusesAs", name, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }
    public RetailGroupRequest<T> samplePopulationVarianceProgressOfRefundStatuses(){
        addRelationScalarAggregate("varPopProgressOfRefundStatuses", Q.refundStatuses().unlimited(),
            RefundStatus.RETAIL_GROUP_PROPERTY, RefundStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceProgressOfRefundStatuses", null, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }

    public RetailGroupRequest<T> samplePopulationVarianceProgressOfRefundStatusesAs(String name){
        return samplePopulationVarianceProgressOfRefundStatusesAs(name, Q.refundStatuses().unlimited());
    }

    public RetailGroupRequest<T> samplePopulationVarianceProgressOfRefundStatusesAs(String name, RefundStatusRequest subRequest){
        addRelationScalarAggregate(name, subRequest, RefundStatus.RETAIL_GROUP_PROPERTY,
            RefundStatus.PROGRESS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceProgressOfRefundStatusesAs", name, RetailGroup.REFUND_STATUS_LIST_PROPERTY));
        return this;
    }



    /**
     * get topN records
     * @param topN  records number
     */
    public RetailGroupRequest<T> top(int topN) {
        super.top(topN);
        return this;
    }

    /** Cross-runtime bounded-query alias. */
    public RetailGroupRequest<T> limit(int limit) {
        return top(limit);
    }

    /**
     * get records from offset(inclusive) to offset+size(exclusive)
     * @param offset record offset
     * @param size records number
     */
    public RetailGroupRequest<T> offset(int offset, int size) {
        super.offset(offset, size);
        return this;
    }

    /**
     * retrieve all records
     */
    public RetailGroupRequest<T> unlimited() {
        super.unlimited();
        return this;
    }

    /**
     * get records of one page
     * @param pageNumber page number(1-based)
     * @param pageSize page size
     */
    public RetailGroupRequest<T> page(int pageNumber, int pageSize) {
        int offset = (pageNumber - 1) * pageSize;
        return offset(offset, pageSize);
   }

    /**
     * get records of one page, default page size is 10
     * @param pageNumber page number(1-based)
     */
    public RetailGroupRequest<T> page(int pageNumber) {
        return page(pageNumber, 10);
   }
}