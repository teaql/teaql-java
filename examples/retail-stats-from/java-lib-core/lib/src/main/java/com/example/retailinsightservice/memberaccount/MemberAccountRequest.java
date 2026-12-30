
package com.example.retailinsightservice.memberaccount;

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
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Objects;

public class MemberAccountRequest<T extends MemberAccount> extends BaseRequest<T> {

    /**
     * @deprecated AI agents and business code must use the generated Q facade
     *             instead of constructing request builders directly.
     */
    @Deprecated
    @SuppressWarnings("unchecked")
    public MemberAccountRequest(Class<T> returnType){
        this(returnType, () -> (T) new MemberAccount());
    }

    protected MemberAccountRequest(Class<T> returnType, java.util.function.Supplier<? extends T> factory){
        super(returnType, factory);
        selectId();
        selectVersion();
    }

    public MemberAccountRequest<T> comment(String comment){
         super.internalComment(comment);
         return this;
    }

    /** Independent query graph; ordinary roll-up handles remain live. */
    @Override
    @SuppressWarnings("unchecked")
    public MemberAccountRequest<T> copy(){
        return (MemberAccountRequest<T>) super.copy();
    }

    @Override
    @SuppressWarnings("unchecked")
    protected io.teaql.core.BaseRequest<T> internalCopyTarget(){
        return new MemberAccountRequest<>((Class<T>) returnType(), this::internalNewEntity);
    }

    // purpose() 继承自 BaseRequest，返回 ExecutableRequest（终结方法）

    public MemberAccountRequest<T> returnType(Class<? extends T> returnType){
        super.setReturnType(returnType);
        return this;
    }

    public MemberAccountRequest<T> enableAggregationCache(long cacheExpiredMillis){
        super.enableAggregationCache();
        super.aggregateCacheTime(cacheExpiredMillis);
        return this;
    }

    public MemberAccountRequest<T> enableAggregationCache(){
        return enableAggregationCache(0l);
    }


    public MemberAccountRequest<T> propagateAggregationCache(long cacheExpiredMillis){
        super.propagateAggregationCache(cacheExpiredMillis);
        return this;
    }

    /**
     * Accept best-effort stateful seek optimization for browsing consecutive pages.
     * Do not use this for business processing that must visit every row exactly once.
     */
    public MemberAccountRequest<T> optimizeForContinuousPageFetch(){
        super.optimizeForContinuousPageFetch();
        return this;
    }

    public MemberAccountRequest<T> optimizeForContinuousPageFetch(String namespace, int ttlSeconds){
        super.optimizeForContinuousPageFetch(namespace, ttlSeconds);
        return this;
    }

    public MemberAccountRequest<T> optimizePaginationWithIdSet(){
        super.optimizePaginationWithIdSet();
        return this;
    }

    public MemberAccountRequest<T> optimizePaginationWithIdSet(
            String namespace, int ttlSeconds, int maxIds){
        super.optimizePaginationWithIdSet(namespace, ttlSeconds, maxIds);
        return this;
    }

    public MemberAccountRequest<T> topNProbeParentThreshold(int threshold){
        super.topNProbeParentThreshold(threshold);
        return this;
    }

    public MemberAccountRequest<T> appendSearchCriteria(SearchCriteria searchCriteria){
        return (MemberAccountRequest<T>)super.appendSearchCriteria(searchCriteria);
    }

    public MemberAccountRequest<T> filter(String property1, Operator operator, String property2){
        return appendSearchCriteria(new TwoOperatorCriteria(operator, new PropertyReference(property1), new PropertyReference(property2)));
    }


    public MemberAccountRequest<T> matchingAnyOf(MemberAccountRequest memberAccount){
        super.internalMatchAny(memberAccount);
        return this;
    }

    public MemberAccountRequest<T> matchingIdsOf(MemberAccountRequest<?> request){
        Objects.requireNonNull(request, "matching request");
        return appendSearchCriteria(new SubQuerySearchCriteria(
                MemberAccount.ID_PROPERTY, request, MemberAccount.ID_PROPERTY));
    }

    public MemberAccountRequest<T> enhanceChildrenIfNeeded(){
        return this;
    }

    public MemberAccountRequest<T> withDeletedRows(){
        super.withDeletedRows();
        return this;
    }

    public MemberAccountRequest<T> deletedRowsOnly(){
        super.deletedRowsOnly();
        return this;
    }

    public MemberAccountRequest<T> selectSelf(){
        super.selectSelf();
        return selectId().selectRetailGroupIdOnly().selectMemberCode().selectCreateTime().selectUpdateTime().selectVersion();
    }

    public MemberAccountRequest<T> selectSelfFields(){
        return selectSelf();
    }

    public MemberAccountRequest<T> selectSelfWithoutParent(){
        selectId();
        selectVersion();
        selectProperty(MemberAccount.ID_PROPERTY);
        selectProperty(MemberAccount.RETAIL_GROUP_PROPERTY);
        selectProperty(MemberAccount.MEMBER_CODE_PROPERTY);
        selectProperty(MemberAccount.CREATE_TIME_PROPERTY);
        selectProperty(MemberAccount.UPDATE_TIME_PROPERTY);
        selectProperty(MemberAccount.VERSION_PROPERTY);
        return this;
    }

    public MemberAccountRequest<T> selectAll(){
        super.selectAll();
        return selectId().selectRetailGroup().selectMemberCode().selectCreateTime().selectUpdateTime().selectVersion();
    }

    public MemberAccountRequest<T> selectChildren(){
        super.selectAny();
        selectSalesOrderList();
        return selectId().selectRetailGroup().selectMemberCode().selectCreateTime().selectUpdateTime().selectVersion();
    }


    public MemberAccountRequest<T> selectId(){
       selectProperty(MemberAccount.ID_PROPERTY);
       return this;
    }

    /**
     * fill the id with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  id) to fetch id property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public MemberAccountRequest<T> unselectId(){
       unselectProperty(MemberAccount.ID_PROPERTY);
       return this;
    }
    public MemberAccountRequest<T> selectRetailGroupIdOnly(){
       selectProperty(MemberAccount.RETAIL_GROUP_PROPERTY);
       return this;
    }

    public MemberAccountRequest<T> selectRetailGroup(){
        return selectRetailGroupWith(Q.retailGroups().unlimited().selectSelf());
    }

    public MemberAccountRequest<T> selectRetailGroupWith(RetailGroupRequest retailGroup){
       selectProperty(MemberAccount.RETAIL_GROUP_PROPERTY);
       enhanceRelation(MemberAccount.RETAIL_GROUP_PROPERTY, retailGroup,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectRetailGroupWith", null, MemberAccount.RETAIL_GROUP_PROPERTY));
       return this;
    }

    public MemberAccountRequest<T> unselectRetailGroup(){
       unselectProperty(MemberAccount.RETAIL_GROUP_PROPERTY);
       return this;
    }
    public MemberAccountRequest<T> selectMemberCode(){
       selectProperty(MemberAccount.MEMBER_CODE_PROPERTY);
       return this;
    }

    /**
     * fill the memberCode with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  memberCode) to fetch memberCode property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public MemberAccountRequest<T> unselectMemberCode(){
       unselectProperty(MemberAccount.MEMBER_CODE_PROPERTY);
       return this;
    }
    public MemberAccountRequest<T> selectCreateTime(){
       selectProperty(MemberAccount.CREATE_TIME_PROPERTY);
       return this;
    }

    /**
     * fill the createTime with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  createTime) to fetch createTime property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public MemberAccountRequest<T> unselectCreateTime(){
       unselectProperty(MemberAccount.CREATE_TIME_PROPERTY);
       return this;
    }
    public MemberAccountRequest<T> selectUpdateTime(){
       selectProperty(MemberAccount.UPDATE_TIME_PROPERTY);
       return this;
    }

    /**
     * fill the updateTime with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  updateTime) to fetch updateTime property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public MemberAccountRequest<T> unselectUpdateTime(){
       unselectProperty(MemberAccount.UPDATE_TIME_PROPERTY);
       return this;
    }
    public MemberAccountRequest<T> selectVersion(){
       selectProperty(MemberAccount.VERSION_PROPERTY);
       return this;
    }

    /**
     * fill the version with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  version) to fetch version property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public MemberAccountRequest<T> unselectVersion(){
       unselectProperty(MemberAccount.VERSION_PROPERTY);
       return this;
    }
    public MemberAccountRequest<T> selectSalesOrderList(){
       return selectSalesOrderListWith(Q.salesOrders().selectSelf());
    }

    public MemberAccountRequest<T> selectSalesOrderListWith(SalesOrderRequest salesOrderList){
       enhanceRelation(MemberAccount.SALES_ORDER_LIST_PROPERTY, salesOrderList,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectSalesOrderListWith", null, MemberAccount.SALES_ORDER_LIST_PROPERTY));
       return this;
    }

    public MemberAccountRequest<T> withId(Operator operator, Object... values){
       return appendSearchCriteria(createIdCriteria(operator, values));
    }

    public SearchCriteria createIdCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(MemberAccount.ID_PROPERTY, operator, values);
    }

    public MemberAccountRequest<T> withIdIsNot(Long id){
       return withId(Operator.NOT_EQUAL, id);
    }

    public MemberAccountRequest<T> withIdIn(Long... id){
       return withId(Operator.IN, (Object[])id);
    }

    public MemberAccountRequest<T> withIdNotIn(Long... id){
       return withId(Operator.NOT_IN, (Object[])id);
    }
    public MemberAccountRequest<T> withIdIs(Long id){
       return withId(Operator.EQUAL, id);
    }



    public MemberAccountRequest<T> filterByRetailGroup(RetailGroup... retailGroup){
      if (retailGroup == null || retailGroup.length == 0) {
        throw new IllegalArgumentException("filterByRetailGroup parameter retailGroup cannot be empty");
      }
      return appendSearchCriteria(createRetailGroupCriteria(Operator.EQUAL, (Object[])retailGroup));
    }

    public MemberAccountRequest<T> withRetailGroup(Operator operator, Object... values){
       return appendSearchCriteria(createRetailGroupCriteria(operator, values));
    }

    public MemberAccountRequest<T> withRetailGroupIsUnknown(){
       return withRetailGroup(Operator.IS_NULL);
    }

    public MemberAccountRequest<T> withRetailGroupIsKnown(){
       return withRetailGroup(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createRetailGroupCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(MemberAccount.RETAIL_GROUP_PROPERTY, operator, values);
    }

    public MemberAccountRequest<T> filterByRetailGroup(Long retailGroup){
      if(retailGroup == null){
         return this;
      }
      return withRetailGroup(Operator.EQUAL, retailGroup);
    }
    public MemberAccountRequest<T> withRetailGroupMatching(RetailGroupRequest retailGroup){
       return appendSearchCriteria(new SubQuerySearchCriteria(MemberAccount.RETAIL_GROUP_PROPERTY, retailGroup, RetailGroup.ID_PROPERTY));
    }

    public MemberAccountRequest<T> withoutRetailGroupMatching(RetailGroupRequest retailGroup){
       return appendSearchCriteria(SearchCriteria.not(
           new SubQuerySearchCriteria(MemberAccount.RETAIL_GROUP_PROPERTY, retailGroup, RetailGroup.ID_PROPERTY)));
    }

    public MemberAccountRequest<T> filterByMemberCode(String... memberCode){
      if (memberCode == null || memberCode.length == 0) {
        throw new IllegalArgumentException("filterByMemberCode parameter memberCode cannot be empty");
      }
      return appendSearchCriteria(createMemberCodeCriteria(Operator.EQUAL, (Object[])memberCode));
    }

    public MemberAccountRequest<T> withMemberCode(Operator operator, Object... values){
       return appendSearchCriteria(createMemberCodeCriteria(operator, values));
    }

    public MemberAccountRequest<T> withMemberCodeIsUnknown(){
       return withMemberCode(Operator.IS_NULL);
    }

    public MemberAccountRequest<T> withMemberCodeIsKnown(){
       return withMemberCode(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createMemberCodeCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(MemberAccount.MEMBER_CODE_PROPERTY, operator, values);
    }

    public MemberAccountRequest<T> withMemberCodeIsNot(String memberCode){
       return withMemberCode(Operator.NOT_EQUAL, memberCode);
    }

    public MemberAccountRequest<T> withMemberCodeIn(String... memberCode){
       return withMemberCode(Operator.IN, (Object[])memberCode);
    }

    public MemberAccountRequest<T> withMemberCodeNotIn(String... memberCode){
       return withMemberCode(Operator.NOT_IN, (Object[])memberCode);
    }
    public MemberAccountRequest<T> withMemberCodeGreaterThan(String memberCode){
       return withMemberCode(Operator.GREATER_THAN, memberCode);
    }

    public MemberAccountRequest<T> withMemberCodeGreaterThanOrEqualTo(String memberCode){
       return withMemberCode(Operator.GREATER_THAN_OR_EQUAL, memberCode);
    }

    public MemberAccountRequest<T> withMemberCodeLessThan(String memberCode){
       return withMemberCode(Operator.LESS_THAN, memberCode);
    }

    public MemberAccountRequest<T> withMemberCodeLessThanOrEqualTo(String memberCode){
       return withMemberCode(Operator.LESS_THAN_OR_EQUAL, memberCode);
    }

    public MemberAccountRequest<T> withMemberCodeBetween(String startOfMemberCode, String endOfMemberCode){
       return withMemberCode(Operator.BETWEEN, startOfMemberCode, endOfMemberCode);
    }
    public MemberAccountRequest<T> withMemberCodeStartingWith(String memberCode){
       return withMemberCode(Operator.BEGIN_WITH, memberCode);
    }
    public MemberAccountRequest<T> withMemberCodeContaining(String memberCode){
       return withMemberCode(Operator.CONTAIN, memberCode);
    }

    public MemberAccountRequest<T> withMemberCodeNotContaining(String memberCode){
       return withMemberCode(Operator.NOT_CONTAIN, memberCode);
    }

    public MemberAccountRequest<T> withMemberCodeNotStartingWith(String memberCode){
       return withMemberCode(Operator.NOT_BEGIN_WITH, memberCode);
    }

    public MemberAccountRequest<T> withMemberCodeEndingWith(String memberCode){
       return withMemberCode(Operator.END_WITH, memberCode);
    }

    public MemberAccountRequest<T> withMemberCodeNotEndingWith(String memberCode){
       return withMemberCode(Operator.NOT_END_WITH, memberCode);
    }

    public MemberAccountRequest<T> withMemberCodeIs(String memberCode){
       return withMemberCode(Operator.EQUAL, memberCode);
    }

    public MemberAccountRequest<T> withMemberCodeSoundingLike(String memberCode){
       return withMemberCode(Operator.SOUNDS_LIKE, memberCode);
    }



    public MemberAccountRequest<T> filterByCreateTime(LocalDateTime... createTime){
      if (createTime == null || createTime.length == 0) {
        throw new IllegalArgumentException("filterByCreateTime parameter createTime cannot be empty");
      }
      return appendSearchCriteria(createCreateTimeCriteria(Operator.EQUAL, (Object[])createTime));
    }

    public MemberAccountRequest<T> withCreateTime(Operator operator, Object... values){
       return appendSearchCriteria(createCreateTimeCriteria(operator, values));
    }

    public MemberAccountRequest<T> withCreateTimeIsUnknown(){
       return withCreateTime(Operator.IS_NULL);
    }

    public MemberAccountRequest<T> withCreateTimeIsKnown(){
       return withCreateTime(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createCreateTimeCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(MemberAccount.CREATE_TIME_PROPERTY, operator, values);
    }

    public MemberAccountRequest<T> withCreateTimeIs(LocalDateTime createTime){
       return withCreateTime(Operator.EQUAL, createTime);
    }

    public MemberAccountRequest<T> withCreateTimeIsNot(LocalDateTime createTime){
       return withCreateTime(Operator.NOT_EQUAL, createTime);
    }

    public MemberAccountRequest<T> withCreateTimeIn(LocalDateTime... createTime){
       return withCreateTime(Operator.IN, (Object[])createTime);
    }

    public MemberAccountRequest<T> withCreateTimeNotIn(LocalDateTime... createTime){
       return withCreateTime(Operator.NOT_IN, (Object[])createTime);
    }
    public MemberAccountRequest<T> withCreateTimeGreaterThan(LocalDateTime createTime){
       return withCreateTime(Operator.GREATER_THAN, createTime);
    }

    public MemberAccountRequest<T> withCreateTimeGreaterThanOrEqualTo(LocalDateTime createTime){
       return withCreateTime(Operator.GREATER_THAN_OR_EQUAL, createTime);
    }

    public MemberAccountRequest<T> withCreateTimeLessThan(LocalDateTime createTime){
       return withCreateTime(Operator.LESS_THAN, createTime);
    }

    public MemberAccountRequest<T> withCreateTimeLessThanOrEqualTo(LocalDateTime createTime){
       return withCreateTime(Operator.LESS_THAN_OR_EQUAL, createTime);
    }

    public MemberAccountRequest<T> withCreateTimeBetween(LocalDateTime startOfCreateTime, LocalDateTime endOfCreateTime){
       return withCreateTime(Operator.BETWEEN, startOfCreateTime, endOfCreateTime);
    }
    public MemberAccountRequest<T> withCreateTimeBefore(LocalDateTime createTime){
       return withCreateTime(Operator.LESS_THAN, createTime);
    }

    public MemberAccountRequest<T> withCreateTimeBefore(Date createTime){
       return withCreateTime(Operator.LESS_THAN, createTime);
    }

    public MemberAccountRequest<T> withCreateTimeAfter(LocalDateTime createTime){
       return withCreateTime(Operator.GREATER_THAN, createTime);
    }

    public MemberAccountRequest<T> withCreateTimeAfter(Date createTime){
       return withCreateTime(Operator.GREATER_THAN, createTime);
    }

    public MemberAccountRequest<T> withCreateTimeBetween(Date startOfCreateTime, Date endOfCreateTime){
       return withCreateTime(Operator.BETWEEN, startOfCreateTime, endOfCreateTime);
    }




    public MemberAccountRequest<T> filterByUpdateTime(LocalDateTime... updateTime){
      if (updateTime == null || updateTime.length == 0) {
        throw new IllegalArgumentException("filterByUpdateTime parameter updateTime cannot be empty");
      }
      return appendSearchCriteria(createUpdateTimeCriteria(Operator.EQUAL, (Object[])updateTime));
    }

    public MemberAccountRequest<T> withUpdateTime(Operator operator, Object... values){
       return appendSearchCriteria(createUpdateTimeCriteria(operator, values));
    }

    public MemberAccountRequest<T> withUpdateTimeIsUnknown(){
       return withUpdateTime(Operator.IS_NULL);
    }

    public MemberAccountRequest<T> withUpdateTimeIsKnown(){
       return withUpdateTime(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createUpdateTimeCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(MemberAccount.UPDATE_TIME_PROPERTY, operator, values);
    }

    public MemberAccountRequest<T> withUpdateTimeIs(LocalDateTime updateTime){
       return withUpdateTime(Operator.EQUAL, updateTime);
    }

    public MemberAccountRequest<T> withUpdateTimeIsNot(LocalDateTime updateTime){
       return withUpdateTime(Operator.NOT_EQUAL, updateTime);
    }

    public MemberAccountRequest<T> withUpdateTimeIn(LocalDateTime... updateTime){
       return withUpdateTime(Operator.IN, (Object[])updateTime);
    }

    public MemberAccountRequest<T> withUpdateTimeNotIn(LocalDateTime... updateTime){
       return withUpdateTime(Operator.NOT_IN, (Object[])updateTime);
    }
    public MemberAccountRequest<T> withUpdateTimeGreaterThan(LocalDateTime updateTime){
       return withUpdateTime(Operator.GREATER_THAN, updateTime);
    }

    public MemberAccountRequest<T> withUpdateTimeGreaterThanOrEqualTo(LocalDateTime updateTime){
       return withUpdateTime(Operator.GREATER_THAN_OR_EQUAL, updateTime);
    }

    public MemberAccountRequest<T> withUpdateTimeLessThan(LocalDateTime updateTime){
       return withUpdateTime(Operator.LESS_THAN, updateTime);
    }

    public MemberAccountRequest<T> withUpdateTimeLessThanOrEqualTo(LocalDateTime updateTime){
       return withUpdateTime(Operator.LESS_THAN_OR_EQUAL, updateTime);
    }

    public MemberAccountRequest<T> withUpdateTimeBetween(LocalDateTime startOfUpdateTime, LocalDateTime endOfUpdateTime){
       return withUpdateTime(Operator.BETWEEN, startOfUpdateTime, endOfUpdateTime);
    }
    public MemberAccountRequest<T> withUpdateTimeBefore(LocalDateTime updateTime){
       return withUpdateTime(Operator.LESS_THAN, updateTime);
    }

    public MemberAccountRequest<T> withUpdateTimeBefore(Date updateTime){
       return withUpdateTime(Operator.LESS_THAN, updateTime);
    }

    public MemberAccountRequest<T> withUpdateTimeAfter(LocalDateTime updateTime){
       return withUpdateTime(Operator.GREATER_THAN, updateTime);
    }

    public MemberAccountRequest<T> withUpdateTimeAfter(Date updateTime){
       return withUpdateTime(Operator.GREATER_THAN, updateTime);
    }

    public MemberAccountRequest<T> withUpdateTimeBetween(Date startOfUpdateTime, Date endOfUpdateTime){
       return withUpdateTime(Operator.BETWEEN, startOfUpdateTime, endOfUpdateTime);
    }




    public MemberAccountRequest<T> filterByVersion(Long... version){
      if (version == null || version.length == 0) {
        throw new IllegalArgumentException("filterByVersion parameter version cannot be empty");
      }
      return appendSearchCriteria(createVersionCriteria(Operator.EQUAL, (Object[])version));
    }

    public MemberAccountRequest<T> withVersion(Operator operator, Object... values){
       return appendSearchCriteria(createVersionCriteria(operator, values));
    }

    public MemberAccountRequest<T> withVersionIsUnknown(){
       return withVersion(Operator.IS_NULL);
    }

    public MemberAccountRequest<T> withVersionIsKnown(){
       return withVersion(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createVersionCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(MemberAccount.VERSION_PROPERTY, operator, values);
    }

    public MemberAccountRequest<T> withVersionIs(Long version){
       return withVersion(Operator.EQUAL, version);
    }

    public MemberAccountRequest<T> withVersionIsNot(Long version){
       return withVersion(Operator.NOT_EQUAL, version);
    }

    public MemberAccountRequest<T> withVersionIn(Long... version){
       return withVersion(Operator.IN, (Object[])version);
    }

    public MemberAccountRequest<T> withVersionNotIn(Long... version){
       return withVersion(Operator.NOT_IN, (Object[])version);
    }
    public MemberAccountRequest<T> withVersionGreaterThan(Long version){
       return withVersion(Operator.GREATER_THAN, version);
    }

    public MemberAccountRequest<T> withVersionGreaterThanOrEqualTo(Long version){
       return withVersion(Operator.GREATER_THAN_OR_EQUAL, version);
    }

    public MemberAccountRequest<T> withVersionLessThan(Long version){
       return withVersion(Operator.LESS_THAN, version);
    }

    public MemberAccountRequest<T> withVersionLessThanOrEqualTo(Long version){
       return withVersion(Operator.LESS_THAN_OR_EQUAL, version);
    }

    public MemberAccountRequest<T> withVersionBetween(Long startOfVersion, Long endOfVersion){
       return withVersion(Operator.BETWEEN, startOfVersion, endOfVersion);
    }


    public MemberAccountRequest<T> withSalesOrderListMatching(SalesOrderRequest salesOrderRequest){
        return appendSearchCriteria(new SubQuerySearchCriteria(MemberAccount.ID_PROPERTY, salesOrderRequest, SalesOrder.MEMBER_ACCOUNT_PROPERTY));
    }

    public MemberAccountRequest<T> withoutSalesOrderListMatching(SalesOrderRequest salesOrderRequest){
        return appendSearchCriteria(SearchCriteria.not(new SubQuerySearchCriteria(MemberAccount.ID_PROPERTY, salesOrderRequest, SalesOrder.MEMBER_ACCOUNT_PROPERTY)));
    }

    public MemberAccountRequest<T> haveSalesOrders(){
        return withSalesOrderListMatching(Q.salesOrders().unlimited());
    }

    public MemberAccountRequest<T> haveNoSalesOrders(){
        return withoutSalesOrderListMatching(Q.salesOrders().unlimited());
    }

    public MemberAccountRequest<T> count(){
        super.count();
        setPageCountOperation(io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.NAMED_COUNT, "count", null, null));
        return this;
    }
    public MemberAccountRequest<T> countAs(String retName){
        super.count(retName);
        setPageCountOperation(io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.NAMED_COUNT, "countAs", retName, null));
        return this;
    }
    public MemberAccountRequest<T> groupByRetailGroupWithDetails(){
       return groupByRetailGroupWithDetails(Q.retailGroups().unlimited());
    }

    public MemberAccountRequest<T> groupByRetailGroupWithDetails(RetailGroupRequest subRequest){
       aggregate(MemberAccount.RETAIL_GROUP_PROPERTY, subRequest);
       return this;
    }





    public MemberAccountRequest<T> countDistinctId(){
        return countDistinctIdAs("id_distinct_count");
    }

    public MemberAccountRequest<T> countDistinctIdAs(String alias){
        super.countDistinctProperty(alias, MemberAccount.ID_PROPERTY);
        return this;
    }
    public MemberAccountRequest<T> countDistinctRetailGroup(){
        return countDistinctRetailGroupAs("retail_group_distinct_count");
    }

    public MemberAccountRequest<T> countDistinctRetailGroupAs(String alias){
        super.countDistinctProperty(alias, MemberAccount.RETAIL_GROUP_PROPERTY);
        return this;
    }
    public MemberAccountRequest<T> countDistinctMemberCode(){
        return countDistinctMemberCodeAs("member_code_distinct_count");
    }

    public MemberAccountRequest<T> countDistinctMemberCodeAs(String alias){
        super.countDistinctProperty(alias, MemberAccount.MEMBER_CODE_PROPERTY);
        return this;
    }
    public MemberAccountRequest<T> countDistinctCreateTime(){
        return countDistinctCreateTimeAs("create_time_distinct_count");
    }

    public MemberAccountRequest<T> countDistinctCreateTimeAs(String alias){
        super.countDistinctProperty(alias, MemberAccount.CREATE_TIME_PROPERTY);
        return this;
    }
    public MemberAccountRequest<T> countDistinctUpdateTime(){
        return countDistinctUpdateTimeAs("update_time_distinct_count");
    }

    public MemberAccountRequest<T> countDistinctUpdateTimeAs(String alias){
        super.countDistinctProperty(alias, MemberAccount.UPDATE_TIME_PROPERTY);
        return this;
    }
    public MemberAccountRequest<T> countDistinctVersion(){
        return countDistinctVersionAs("version_distinct_count");
    }

    public MemberAccountRequest<T> countDistinctVersionAs(String alias){
        super.countDistinctProperty(alias, MemberAccount.VERSION_PROPERTY);
        return this;
    }
    public MemberAccountRequest<T> groupBySalesOrdersWithDetails(SalesOrderRequest subRequest){
       aggregate(MemberAccount.SALES_ORDER_LIST_PROPERTY, subRequest);
       return this;
    }

    public MemberAccountRequest<T> groupById(){
       groupBy(MemberAccount.ID_PROPERTY);
       return this;
    }

    public MemberAccountRequest<T> groupByIdAs(String retName){
       groupBy(retName, MemberAccount.ID_PROPERTY);
       return this;
    }

    public MemberAccountRequest<T> groupByIdWithFunction(String retName, AggrFunction function){
       groupBy(retName, MemberAccount.ID_PROPERTY, function);
       return this;
    }
    public MemberAccountRequest<T> groupByRetailGroupWith(RetailGroupRequest subRequest){
       groupBy(MemberAccount.RETAIL_GROUP_PROPERTY, subRequest,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "groupByRetailGroupWith", null, "retail_group"));
       return this;
    }
    public MemberAccountRequest<T> groupByRetailGroup(){
       groupBy(MemberAccount.RETAIL_GROUP_PROPERTY);
       return this;
    }

    public MemberAccountRequest<T> groupByRetailGroupAs(String retName){
       groupBy(retName, MemberAccount.RETAIL_GROUP_PROPERTY);
       return this;
    }

    public MemberAccountRequest<T> groupByRetailGroupWithFunction(String retName, AggrFunction function){
       groupBy(retName, MemberAccount.RETAIL_GROUP_PROPERTY, function);
       return this;
    }

    public MemberAccountRequest<T> groupByMemberCode(){
       groupBy(MemberAccount.MEMBER_CODE_PROPERTY);
       return this;
    }

    public MemberAccountRequest<T> groupByMemberCodeAs(String retName){
       groupBy(retName, MemberAccount.MEMBER_CODE_PROPERTY);
       return this;
    }

    public MemberAccountRequest<T> groupByMemberCodeWithFunction(String retName, AggrFunction function){
       groupBy(retName, MemberAccount.MEMBER_CODE_PROPERTY, function);
       return this;
    }

    public MemberAccountRequest<T> groupByCreateTime(){
       groupBy(MemberAccount.CREATE_TIME_PROPERTY);
       return this;
    }

    public MemberAccountRequest<T> groupByCreateTimeAs(String retName){
       groupBy(retName, MemberAccount.CREATE_TIME_PROPERTY);
       return this;
    }

    public MemberAccountRequest<T> groupByCreateTimeWithFunction(String retName, AggrFunction function){
       groupBy(retName, MemberAccount.CREATE_TIME_PROPERTY, function);
       return this;
    }

    public MemberAccountRequest<T> groupByUpdateTime(){
       groupBy(MemberAccount.UPDATE_TIME_PROPERTY);
       return this;
    }

    public MemberAccountRequest<T> groupByUpdateTimeAs(String retName){
       groupBy(retName, MemberAccount.UPDATE_TIME_PROPERTY);
       return this;
    }

    public MemberAccountRequest<T> groupByUpdateTimeWithFunction(String retName, AggrFunction function){
       groupBy(retName, MemberAccount.UPDATE_TIME_PROPERTY, function);
       return this;
    }

    public MemberAccountRequest<T> groupByVersion(){
       groupBy(MemberAccount.VERSION_PROPERTY);
       return this;
    }

    public MemberAccountRequest<T> groupByVersionAs(String retName){
       groupBy(retName, MemberAccount.VERSION_PROPERTY);
       return this;
    }

    public MemberAccountRequest<T> groupByVersionWithFunction(String retName, AggrFunction function){
       groupBy(retName, MemberAccount.VERSION_PROPERTY, function);
       return this;
    }



    public MemberAccountRequest<T> orderByIdAscending(){
       addOrderByAscending(MemberAccount.ID_PROPERTY);
       return this;
    }

    public MemberAccountRequest<T> orderByIdDescending(){
       addOrderByDescending(MemberAccount.ID_PROPERTY);
       return this;
    }

    public MemberAccountRequest<T> orderByRetailGroupAscending(){
       addOrderByAscending(MemberAccount.RETAIL_GROUP_PROPERTY);
       return this;
    }

    public MemberAccountRequest<T> orderByRetailGroupDescending(){
       addOrderByDescending(MemberAccount.RETAIL_GROUP_PROPERTY);
       return this;
    }

    public MemberAccountRequest<T> orderByMemberCodeAscending(){
       addOrderByAscending(MemberAccount.MEMBER_CODE_PROPERTY);
       return this;
    }

    public MemberAccountRequest<T> orderByMemberCodeDescending(){
       addOrderByDescending(MemberAccount.MEMBER_CODE_PROPERTY);
       return this;
    }
    public MemberAccountRequest<T> orderByMemberCodeAscendingUsingGBK(){
       addOrderByAscendingUsingGBK(MemberAccount.MEMBER_CODE_PROPERTY);
       return this;
    }

    public MemberAccountRequest<T> orderByMemberCodeDescendingUsingGBK(){
       addOrderByDescendingUsingGBK(MemberAccount.MEMBER_CODE_PROPERTY);
       return this;
    }
    public MemberAccountRequest<T> orderByCreateTimeAscending(){
       addOrderByAscending(MemberAccount.CREATE_TIME_PROPERTY);
       return this;
    }

    public MemberAccountRequest<T> orderByCreateTimeDescending(){
       addOrderByDescending(MemberAccount.CREATE_TIME_PROPERTY);
       return this;
    }

    public MemberAccountRequest<T> orderByUpdateTimeAscending(){
       addOrderByAscending(MemberAccount.UPDATE_TIME_PROPERTY);
       return this;
    }

    public MemberAccountRequest<T> orderByUpdateTimeDescending(){
       addOrderByDescending(MemberAccount.UPDATE_TIME_PROPERTY);
       return this;
    }

    public MemberAccountRequest<T> orderByVersionAscending(){
       addOrderByAscending(MemberAccount.VERSION_PROPERTY);
       return this;
    }

    public MemberAccountRequest<T> orderByVersionDescending(){
       addOrderByDescending(MemberAccount.VERSION_PROPERTY);
       return this;
    }


    public MemberAccountRequest<T> statsFromSalesOrdersAs(String name, SalesOrderRequest subRequest){
       return statsFromSalesOrdersAs(name, subRequest, false);
    }

    public MemberAccountRequest<T> statsFromSalesOrdersAs(String name, SalesOrderRequest subRequest, boolean singleResult){
       addRelationAggregate(name, subRequest, SalesOrder.MEMBER_ACCOUNT_PROPERTY, singleResult,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "statsFromSalesOrdersAs", name, MemberAccount.SALES_ORDER_LIST_PROPERTY));
       return this;
    }

    public MemberAccountRequest<T> statsFromSalesOrders(SalesOrderRequest subRequest){
       return statsFromSalesOrdersAs(REFINEMENTS, subRequest);
    }
    public RetailGroupRequest rollUpToRetailGroup(){
       RetailGroupRequest retailGroup = Q.retailGroups().unlimited();
       this.internalRollUpTo("retail_group", retailGroup,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "rollUpToRetailGroup", null, "retail_group"));
       return retailGroup;
    }





    public MemberAccountRequest<T> countSalesOrders(){
        addRelationCount("Count", Q.salesOrders().unlimited(), SalesOrder.MEMBER_ACCOUNT_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countSalesOrders", null, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public MemberAccountRequest<T> countSalesOrdersAs(String name){
        addRelationCount(name, Q.salesOrders().unlimited(), SalesOrder.MEMBER_ACCOUNT_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countSalesOrdersAs", name, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public MemberAccountRequest<T> countSalesOrdersWith(String name, SalesOrderRequest subRequest){
        addRelationCount(name, subRequest, SalesOrder.MEMBER_ACCOUNT_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countSalesOrdersWith", name, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public MemberAccountRequest<T> minTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("minTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.MEMBER_ACCOUNT_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minTotalMinorOfSalesOrders", null, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public MemberAccountRequest<T> minTotalMinorOfSalesOrdersAs(String name){
        return minTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public MemberAccountRequest<T> minTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.MEMBER_ACCOUNT_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minTotalMinorOfSalesOrdersAs", name, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public MemberAccountRequest<T> maxTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("maxTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.MEMBER_ACCOUNT_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxTotalMinorOfSalesOrders", null, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public MemberAccountRequest<T> maxTotalMinorOfSalesOrdersAs(String name){
        return maxTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public MemberAccountRequest<T> maxTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.MEMBER_ACCOUNT_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxTotalMinorOfSalesOrdersAs", name, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public MemberAccountRequest<T> sumTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("sumTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.MEMBER_ACCOUNT_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumTotalMinorOfSalesOrders", null, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public MemberAccountRequest<T> sumTotalMinorOfSalesOrdersAs(String name){
        return sumTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public MemberAccountRequest<T> sumTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.MEMBER_ACCOUNT_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumTotalMinorOfSalesOrdersAs", name, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public MemberAccountRequest<T> avgTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("avgTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.MEMBER_ACCOUNT_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgTotalMinorOfSalesOrders", null, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public MemberAccountRequest<T> avgTotalMinorOfSalesOrdersAs(String name){
        return avgTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public MemberAccountRequest<T> avgTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.MEMBER_ACCOUNT_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgTotalMinorOfSalesOrdersAs", name, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public MemberAccountRequest<T> standardDeviationTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("stdDevTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.MEMBER_ACCOUNT_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationTotalMinorOfSalesOrders", null, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public MemberAccountRequest<T> standardDeviationTotalMinorOfSalesOrdersAs(String name){
        return standardDeviationTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public MemberAccountRequest<T> standardDeviationTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.MEMBER_ACCOUNT_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationTotalMinorOfSalesOrdersAs", name, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public MemberAccountRequest<T> squareRootOfPopulationStandardDeviationTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("stdDevPopTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.MEMBER_ACCOUNT_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationTotalMinorOfSalesOrders", null, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public MemberAccountRequest<T> squareRootOfPopulationStandardDeviationTotalMinorOfSalesOrdersAs(String name){
        return squareRootOfPopulationStandardDeviationTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public MemberAccountRequest<T> squareRootOfPopulationStandardDeviationTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.MEMBER_ACCOUNT_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationTotalMinorOfSalesOrdersAs", name, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public MemberAccountRequest<T> sampleVarianceTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("varSampTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.MEMBER_ACCOUNT_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceTotalMinorOfSalesOrders", null, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public MemberAccountRequest<T> sampleVarianceTotalMinorOfSalesOrdersAs(String name){
        return sampleVarianceTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public MemberAccountRequest<T> sampleVarianceTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.MEMBER_ACCOUNT_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceTotalMinorOfSalesOrdersAs", name, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public MemberAccountRequest<T> samplePopulationVarianceTotalMinorOfSalesOrders(){
        addRelationScalarAggregate("varPopTotalMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.MEMBER_ACCOUNT_PROPERTY, SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceTotalMinorOfSalesOrders", null, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public MemberAccountRequest<T> samplePopulationVarianceTotalMinorOfSalesOrdersAs(String name){
        return samplePopulationVarianceTotalMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public MemberAccountRequest<T> samplePopulationVarianceTotalMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.MEMBER_ACCOUNT_PROPERTY,
            SalesOrder.TOTAL_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceTotalMinorOfSalesOrdersAs", name, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public MemberAccountRequest<T> minCostMinorOfSalesOrders(){
        addRelationScalarAggregate("minCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.MEMBER_ACCOUNT_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minCostMinorOfSalesOrders", null, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public MemberAccountRequest<T> minCostMinorOfSalesOrdersAs(String name){
        return minCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public MemberAccountRequest<T> minCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.MEMBER_ACCOUNT_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minCostMinorOfSalesOrdersAs", name, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public MemberAccountRequest<T> maxCostMinorOfSalesOrders(){
        addRelationScalarAggregate("maxCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.MEMBER_ACCOUNT_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxCostMinorOfSalesOrders", null, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public MemberAccountRequest<T> maxCostMinorOfSalesOrdersAs(String name){
        return maxCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public MemberAccountRequest<T> maxCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.MEMBER_ACCOUNT_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxCostMinorOfSalesOrdersAs", name, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public MemberAccountRequest<T> sumCostMinorOfSalesOrders(){
        addRelationScalarAggregate("sumCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.MEMBER_ACCOUNT_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumCostMinorOfSalesOrders", null, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public MemberAccountRequest<T> sumCostMinorOfSalesOrdersAs(String name){
        return sumCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public MemberAccountRequest<T> sumCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.MEMBER_ACCOUNT_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumCostMinorOfSalesOrdersAs", name, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public MemberAccountRequest<T> avgCostMinorOfSalesOrders(){
        addRelationScalarAggregate("avgCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.MEMBER_ACCOUNT_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgCostMinorOfSalesOrders", null, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public MemberAccountRequest<T> avgCostMinorOfSalesOrdersAs(String name){
        return avgCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public MemberAccountRequest<T> avgCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.MEMBER_ACCOUNT_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgCostMinorOfSalesOrdersAs", name, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public MemberAccountRequest<T> standardDeviationCostMinorOfSalesOrders(){
        addRelationScalarAggregate("stdDevCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.MEMBER_ACCOUNT_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationCostMinorOfSalesOrders", null, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public MemberAccountRequest<T> standardDeviationCostMinorOfSalesOrdersAs(String name){
        return standardDeviationCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public MemberAccountRequest<T> standardDeviationCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.MEMBER_ACCOUNT_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationCostMinorOfSalesOrdersAs", name, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public MemberAccountRequest<T> squareRootOfPopulationStandardDeviationCostMinorOfSalesOrders(){
        addRelationScalarAggregate("stdDevPopCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.MEMBER_ACCOUNT_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationCostMinorOfSalesOrders", null, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public MemberAccountRequest<T> squareRootOfPopulationStandardDeviationCostMinorOfSalesOrdersAs(String name){
        return squareRootOfPopulationStandardDeviationCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public MemberAccountRequest<T> squareRootOfPopulationStandardDeviationCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.MEMBER_ACCOUNT_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationCostMinorOfSalesOrdersAs", name, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public MemberAccountRequest<T> sampleVarianceCostMinorOfSalesOrders(){
        addRelationScalarAggregate("varSampCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.MEMBER_ACCOUNT_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceCostMinorOfSalesOrders", null, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public MemberAccountRequest<T> sampleVarianceCostMinorOfSalesOrdersAs(String name){
        return sampleVarianceCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public MemberAccountRequest<T> sampleVarianceCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.MEMBER_ACCOUNT_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceCostMinorOfSalesOrdersAs", name, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }
    public MemberAccountRequest<T> samplePopulationVarianceCostMinorOfSalesOrders(){
        addRelationScalarAggregate("varPopCostMinorOfSalesOrders", Q.salesOrders().unlimited(),
            SalesOrder.MEMBER_ACCOUNT_PROPERTY, SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceCostMinorOfSalesOrders", null, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

    public MemberAccountRequest<T> samplePopulationVarianceCostMinorOfSalesOrdersAs(String name){
        return samplePopulationVarianceCostMinorOfSalesOrdersAs(name, Q.salesOrders().unlimited());
    }

    public MemberAccountRequest<T> samplePopulationVarianceCostMinorOfSalesOrdersAs(String name, SalesOrderRequest subRequest){
        addRelationScalarAggregate(name, subRequest, SalesOrder.MEMBER_ACCOUNT_PROPERTY,
            SalesOrder.COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceCostMinorOfSalesOrdersAs", name, MemberAccount.SALES_ORDER_LIST_PROPERTY));
        return this;
    }

   public MemberAccountRequest<T> facetByRetailGroupAs(String facetName, RetailGroupRequest retailGroup){
       return facetByRetailGroupAs(facetName, retailGroup, true);
   }

   public MemberAccountRequest<T> facetByRetailGroupAs(String facetName, RetailGroupRequest retailGroup, boolean includeAllFacets){
       addFacet(facetName, MemberAccount.RETAIL_GROUP_PROPERTY, retailGroup, includeAllFacets,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.FACET, "facetByRetailGroupAs", facetName, MemberAccount.RETAIL_GROUP_PROPERTY));
       return this;
   }


    /**
     * get topN records
     * @param topN  records number
     */
    public MemberAccountRequest<T> top(int topN) {
        super.top(topN);
        return this;
    }

    /** Cross-runtime bounded-query alias. */
    public MemberAccountRequest<T> limit(int limit) {
        return top(limit);
    }

    /**
     * get records from offset(inclusive) to offset+size(exclusive)
     * @param offset record offset
     * @param size records number
     */
    public MemberAccountRequest<T> offset(int offset, int size) {
        super.offset(offset, size);
        return this;
    }

    /**
     * retrieve all records
     */
    public MemberAccountRequest<T> unlimited() {
        super.unlimited();
        return this;
    }

    /**
     * get records of one page
     * @param pageNumber page number(1-based)
     * @param pageSize page size
     */
    public MemberAccountRequest<T> page(int pageNumber, int pageSize) {
        int offset = (pageNumber - 1) * pageSize;
        return offset(offset, pageSize);
   }

    /**
     * get records of one page, default page size is 10
     * @param pageNumber page number(1-based)
     */
    public MemberAccountRequest<T> page(int pageNumber) {
        return page(pageNumber, 10);
   }
}