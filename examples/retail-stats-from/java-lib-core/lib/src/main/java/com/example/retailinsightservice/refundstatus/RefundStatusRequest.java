
package com.example.retailinsightservice.refundstatus;

import com.example.retailinsightservice.Q;
import com.example.retailinsightservice.retailgroup.RetailGroup;
import com.example.retailinsightservice.retailgroup.RetailGroupRequest;
import com.example.retailinsightservice.returncredit.ReturnCredit;
import com.example.retailinsightservice.returncredit.ReturnCreditRequest;
import io.teaql.core.AggrFunction;
import io.teaql.core.BaseRequest;
import io.teaql.core.PropertyReference;
import io.teaql.core.SearchCriteria;
import io.teaql.core.SubQuerySearchCriteria;
import io.teaql.core.criteria.Operator;
import io.teaql.core.criteria.TwoOperatorCriteria;
import java.math.BigDecimal;
import java.util.Objects;

public class RefundStatusRequest<T extends RefundStatus> extends BaseRequest<T> {

    /**
     * @deprecated AI agents and business code must use the generated Q facade
     *             instead of constructing request builders directly.
     */
    @Deprecated
    @SuppressWarnings("unchecked")
    public RefundStatusRequest(Class<T> returnType){
        this(returnType, () -> (T) new RefundStatus());
    }

    protected RefundStatusRequest(Class<T> returnType, java.util.function.Supplier<? extends T> factory){
        super(returnType, factory);
        selectId();
        selectVersion();
    }

    public RefundStatusRequest<T> comment(String comment){
         super.internalComment(comment);
         return this;
    }

    /** Independent query graph; ordinary roll-up handles remain live. */
    @Override
    @SuppressWarnings("unchecked")
    public RefundStatusRequest<T> copy(){
        return (RefundStatusRequest<T>) super.copy();
    }

    @Override
    @SuppressWarnings("unchecked")
    protected io.teaql.core.BaseRequest<T> internalCopyTarget(){
        return new RefundStatusRequest<>((Class<T>) returnType(), this::internalNewEntity);
    }

    // purpose() 继承自 BaseRequest，返回 ExecutableRequest（终结方法）

    public RefundStatusRequest<T> returnType(Class<? extends T> returnType){
        super.setReturnType(returnType);
        return this;
    }

    public RefundStatusRequest<T> enableAggregationCache(long cacheExpiredMillis){
        super.enableAggregationCache();
        super.aggregateCacheTime(cacheExpiredMillis);
        return this;
    }

    public RefundStatusRequest<T> enableAggregationCache(){
        return enableAggregationCache(0l);
    }


    public RefundStatusRequest<T> propagateAggregationCache(long cacheExpiredMillis){
        super.propagateAggregationCache(cacheExpiredMillis);
        return this;
    }

    /**
     * Accept best-effort stateful seek optimization for browsing consecutive pages.
     * Do not use this for business processing that must visit every row exactly once.
     */
    public RefundStatusRequest<T> optimizeForContinuousPageFetch(){
        super.optimizeForContinuousPageFetch();
        return this;
    }

    public RefundStatusRequest<T> optimizeForContinuousPageFetch(String namespace, int ttlSeconds){
        super.optimizeForContinuousPageFetch(namespace, ttlSeconds);
        return this;
    }

    public RefundStatusRequest<T> optimizePaginationWithIdSet(){
        super.optimizePaginationWithIdSet();
        return this;
    }

    public RefundStatusRequest<T> optimizePaginationWithIdSet(
            String namespace, int ttlSeconds, int maxIds){
        super.optimizePaginationWithIdSet(namespace, ttlSeconds, maxIds);
        return this;
    }

    public RefundStatusRequest<T> topNProbeParentThreshold(int threshold){
        super.topNProbeParentThreshold(threshold);
        return this;
    }

    public RefundStatusRequest<T> appendSearchCriteria(SearchCriteria searchCriteria){
        return (RefundStatusRequest<T>)super.appendSearchCriteria(searchCriteria);
    }

    public RefundStatusRequest<T> filter(String property1, Operator operator, String property2){
        return appendSearchCriteria(new TwoOperatorCriteria(operator, new PropertyReference(property1), new PropertyReference(property2)));
    }


    public RefundStatusRequest<T> matchingAnyOf(RefundStatusRequest refundStatus){
        super.internalMatchAny(refundStatus);
        return this;
    }

    public RefundStatusRequest<T> matchingIdsOf(RefundStatusRequest<?> request){
        Objects.requireNonNull(request, "matching request");
        return appendSearchCriteria(new SubQuerySearchCriteria(
                RefundStatus.ID_PROPERTY, request, RefundStatus.ID_PROPERTY));
    }

    public RefundStatusRequest<T> enhanceChildrenIfNeeded(){
        return this;
    }

    public RefundStatusRequest<T> withDeletedRows(){
        super.withDeletedRows();
        return this;
    }

    public RefundStatusRequest<T> deletedRowsOnly(){
        super.deletedRowsOnly();
        return this;
    }

    public RefundStatusRequest<T> selectSelf(){
        super.selectSelf();
        return selectRetailGroupIdOnly().selectId().selectName().selectCode().selectColor().selectDisplayOrder().selectProgress().selectVersion();
    }

    public RefundStatusRequest<T> selectSelfFields(){
        return selectSelf();
    }

    public RefundStatusRequest<T> selectSelfWithoutParent(){
        selectId();
        selectVersion();
        selectProperty(RefundStatus.RETAIL_GROUP_PROPERTY);
        selectProperty(RefundStatus.ID_PROPERTY);
        selectProperty(RefundStatus.NAME_PROPERTY);
        selectProperty(RefundStatus.CODE_PROPERTY);
        selectProperty(RefundStatus.COLOR_PROPERTY);
        selectProperty(RefundStatus.DISPLAY_ORDER_PROPERTY);
        selectProperty(RefundStatus.PROGRESS_PROPERTY);
        selectProperty(RefundStatus.VERSION_PROPERTY);
        return this;
    }

    public RefundStatusRequest<T> selectAll(){
        super.selectAll();
        return selectRetailGroup().selectId().selectName().selectCode().selectColor().selectDisplayOrder().selectProgress().selectVersion();
    }

    public RefundStatusRequest<T> selectChildren(){
        super.selectAny();
        selectReturnCreditList();
        return selectRetailGroup().selectId().selectName().selectCode().selectColor().selectDisplayOrder().selectProgress().selectVersion();
    }


    public RefundStatusRequest<T> selectRetailGroupIdOnly(){
       selectProperty(RefundStatus.RETAIL_GROUP_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> selectRetailGroup(){
        return selectRetailGroupWith(Q.retailGroups().unlimited().selectSelf());
    }

    public RefundStatusRequest<T> selectRetailGroupWith(RetailGroupRequest retailGroup){
       selectProperty(RefundStatus.RETAIL_GROUP_PROPERTY);
       enhanceRelation(RefundStatus.RETAIL_GROUP_PROPERTY, retailGroup,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectRetailGroupWith", null, RefundStatus.RETAIL_GROUP_PROPERTY));
       return this;
    }

    public RefundStatusRequest<T> unselectRetailGroup(){
       unselectProperty(RefundStatus.RETAIL_GROUP_PROPERTY);
       return this;
    }
    public RefundStatusRequest<T> selectId(){
       selectProperty(RefundStatus.ID_PROPERTY);
       return this;
    }

    /**
     * fill the id with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  id) to fetch id property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public RefundStatusRequest<T> unselectId(){
       unselectProperty(RefundStatus.ID_PROPERTY);
       return this;
    }
    public RefundStatusRequest<T> selectName(){
       selectProperty(RefundStatus.NAME_PROPERTY);
       return this;
    }

    /**
     * fill the name with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  name) to fetch name property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public RefundStatusRequest<T> unselectName(){
       unselectProperty(RefundStatus.NAME_PROPERTY);
       return this;
    }
    public RefundStatusRequest<T> selectCode(){
       selectProperty(RefundStatus.CODE_PROPERTY);
       return this;
    }

    /**
     * fill the code with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  code) to fetch code property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public RefundStatusRequest<T> unselectCode(){
       unselectProperty(RefundStatus.CODE_PROPERTY);
       return this;
    }
    public RefundStatusRequest<T> selectColor(){
       selectProperty(RefundStatus.COLOR_PROPERTY);
       return this;
    }

    /**
     * fill the color with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  color) to fetch color property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public RefundStatusRequest<T> unselectColor(){
       unselectProperty(RefundStatus.COLOR_PROPERTY);
       return this;
    }
    public RefundStatusRequest<T> selectDisplayOrder(){
       selectProperty(RefundStatus.DISPLAY_ORDER_PROPERTY);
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
    public RefundStatusRequest<T> selectDisplayOrder(AggrFunction aggrFunction){
       selectProperty(RefundStatus.DISPLAY_ORDER_PROPERTY, aggrFunction);
       return this;
    }


    public RefundStatusRequest<T> unselectDisplayOrder(){
       unselectProperty(RefundStatus.DISPLAY_ORDER_PROPERTY);
       return this;
    }
    public RefundStatusRequest<T> selectProgress(){
       selectProperty(RefundStatus.PROGRESS_PROPERTY);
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
    public RefundStatusRequest<T> selectProgress(AggrFunction aggrFunction){
       selectProperty(RefundStatus.PROGRESS_PROPERTY, aggrFunction);
       return this;
    }


    public RefundStatusRequest<T> unselectProgress(){
       unselectProperty(RefundStatus.PROGRESS_PROPERTY);
       return this;
    }
    public RefundStatusRequest<T> selectVersion(){
       selectProperty(RefundStatus.VERSION_PROPERTY);
       return this;
    }

    /**
     * fill the version with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  version) to fetch version property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public RefundStatusRequest<T> unselectVersion(){
       unselectProperty(RefundStatus.VERSION_PROPERTY);
       return this;
    }
    public RefundStatusRequest<T> selectReturnCreditList(){
       return selectReturnCreditListWith(Q.returnCredits().selectSelf());
    }

    public RefundStatusRequest<T> selectReturnCreditListWith(ReturnCreditRequest returnCreditList){
       enhanceRelation(RefundStatus.RETURN_CREDIT_LIST_PROPERTY, returnCreditList,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectReturnCreditListWith", null, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
       return this;
    }

    public RefundStatusRequest<T> filterByRetailGroup(RetailGroup... retailGroup){
      if (retailGroup == null || retailGroup.length == 0) {
        throw new IllegalArgumentException("filterByRetailGroup parameter retailGroup cannot be empty");
      }
      return appendSearchCriteria(createRetailGroupCriteria(Operator.EQUAL, (Object[])retailGroup));
    }

    public RefundStatusRequest<T> withRetailGroup(Operator operator, Object... values){
       return appendSearchCriteria(createRetailGroupCriteria(operator, values));
    }

    public RefundStatusRequest<T> withRetailGroupIsUnknown(){
       return withRetailGroup(Operator.IS_NULL);
    }

    public RefundStatusRequest<T> withRetailGroupIsKnown(){
       return withRetailGroup(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createRetailGroupCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(RefundStatus.RETAIL_GROUP_PROPERTY, operator, values);
    }

    public RefundStatusRequest<T> filterByRetailGroup(Long retailGroup){
      if(retailGroup == null){
         return this;
      }
      return withRetailGroup(Operator.EQUAL, retailGroup);
    }
    public RefundStatusRequest<T> withRetailGroupMatching(RetailGroupRequest retailGroup){
       return appendSearchCriteria(new SubQuerySearchCriteria(RefundStatus.RETAIL_GROUP_PROPERTY, retailGroup, RetailGroup.ID_PROPERTY));
    }

    public RefundStatusRequest<T> withoutRetailGroupMatching(RetailGroupRequest retailGroup){
       return appendSearchCriteria(SearchCriteria.not(
           new SubQuerySearchCriteria(RefundStatus.RETAIL_GROUP_PROPERTY, retailGroup, RetailGroup.ID_PROPERTY)));
    }

    public RefundStatusRequest<T> withId(Operator operator, Object... values){
       return appendSearchCriteria(createIdCriteria(operator, values));
    }

    public SearchCriteria createIdCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(RefundStatus.ID_PROPERTY, operator, values);
    }

    public RefundStatusRequest<T> withIdIsNot(Long id){
       return withId(Operator.NOT_EQUAL, id);
    }

    public RefundStatusRequest<T> withIdIn(Long... id){
       return withId(Operator.IN, (Object[])id);
    }

    public RefundStatusRequest<T> withIdNotIn(Long... id){
       return withId(Operator.NOT_IN, (Object[])id);
    }
    public RefundStatusRequest<T> withIdIs(Long id){
       return withId(Operator.EQUAL, id);
    }



    public RefundStatusRequest<T> filterByName(String... name){
      if (name == null || name.length == 0) {
        throw new IllegalArgumentException("filterByName parameter name cannot be empty");
      }
      return appendSearchCriteria(createNameCriteria(Operator.EQUAL, (Object[])name));
    }

    public RefundStatusRequest<T> withName(Operator operator, Object... values){
       return appendSearchCriteria(createNameCriteria(operator, values));
    }

    public RefundStatusRequest<T> withNameIsUnknown(){
       return withName(Operator.IS_NULL);
    }

    public RefundStatusRequest<T> withNameIsKnown(){
       return withName(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createNameCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(RefundStatus.NAME_PROPERTY, operator, values);
    }

    public RefundStatusRequest<T> withNameIsNot(String name){
       return withName(Operator.NOT_EQUAL, name);
    }

    public RefundStatusRequest<T> withNameIn(String... name){
       return withName(Operator.IN, (Object[])name);
    }

    public RefundStatusRequest<T> withNameNotIn(String... name){
       return withName(Operator.NOT_IN, (Object[])name);
    }
    public RefundStatusRequest<T> withNameGreaterThan(String name){
       return withName(Operator.GREATER_THAN, name);
    }

    public RefundStatusRequest<T> withNameGreaterThanOrEqualTo(String name){
       return withName(Operator.GREATER_THAN_OR_EQUAL, name);
    }

    public RefundStatusRequest<T> withNameLessThan(String name){
       return withName(Operator.LESS_THAN, name);
    }

    public RefundStatusRequest<T> withNameLessThanOrEqualTo(String name){
       return withName(Operator.LESS_THAN_OR_EQUAL, name);
    }

    public RefundStatusRequest<T> withNameBetween(String startOfName, String endOfName){
       return withName(Operator.BETWEEN, startOfName, endOfName);
    }
    public RefundStatusRequest<T> withNameStartingWith(String name){
       return withName(Operator.BEGIN_WITH, name);
    }
    public RefundStatusRequest<T> withNameContaining(String name){
       return withName(Operator.CONTAIN, name);
    }

    public RefundStatusRequest<T> withNameNotContaining(String name){
       return withName(Operator.NOT_CONTAIN, name);
    }

    public RefundStatusRequest<T> withNameNotStartingWith(String name){
       return withName(Operator.NOT_BEGIN_WITH, name);
    }

    public RefundStatusRequest<T> withNameEndingWith(String name){
       return withName(Operator.END_WITH, name);
    }

    public RefundStatusRequest<T> withNameNotEndingWith(String name){
       return withName(Operator.NOT_END_WITH, name);
    }

    public RefundStatusRequest<T> withNameIs(String name){
       return withName(Operator.EQUAL, name);
    }

    public RefundStatusRequest<T> withNameSoundingLike(String name){
       return withName(Operator.SOUNDS_LIKE, name);
    }



    public RefundStatusRequest<T> filterByCode(String... code){
      if (code == null || code.length == 0) {
        throw new IllegalArgumentException("filterByCode parameter code cannot be empty");
      }
      return appendSearchCriteria(createCodeCriteria(Operator.EQUAL, (Object[])code));
    }

    public RefundStatusRequest<T> withCode(Operator operator, Object... values){
       return appendSearchCriteria(createCodeCriteria(operator, values));
    }

    public RefundStatusRequest<T> withCodeIsUnknown(){
       return withCode(Operator.IS_NULL);
    }

    public RefundStatusRequest<T> withCodeIsKnown(){
       return withCode(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createCodeCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(RefundStatus.CODE_PROPERTY, operator, values);
    }

    public RefundStatusRequest<T> withCodeIsNot(String code){
       return withCode(Operator.NOT_EQUAL, code);
    }

    public RefundStatusRequest<T> withCodeIn(String... code){
       return withCode(Operator.IN, (Object[])code);
    }

    public RefundStatusRequest<T> withCodeNotIn(String... code){
       return withCode(Operator.NOT_IN, (Object[])code);
    }
    public RefundStatusRequest<T> withCodeGreaterThan(String code){
       return withCode(Operator.GREATER_THAN, code);
    }

    public RefundStatusRequest<T> withCodeGreaterThanOrEqualTo(String code){
       return withCode(Operator.GREATER_THAN_OR_EQUAL, code);
    }

    public RefundStatusRequest<T> withCodeLessThan(String code){
       return withCode(Operator.LESS_THAN, code);
    }

    public RefundStatusRequest<T> withCodeLessThanOrEqualTo(String code){
       return withCode(Operator.LESS_THAN_OR_EQUAL, code);
    }

    public RefundStatusRequest<T> withCodeBetween(String startOfCode, String endOfCode){
       return withCode(Operator.BETWEEN, startOfCode, endOfCode);
    }
    public RefundStatusRequest<T> withCodeStartingWith(String code){
       return withCode(Operator.BEGIN_WITH, code);
    }
    public RefundStatusRequest<T> withCodeContaining(String code){
       return withCode(Operator.CONTAIN, code);
    }

    public RefundStatusRequest<T> withCodeNotContaining(String code){
       return withCode(Operator.NOT_CONTAIN, code);
    }

    public RefundStatusRequest<T> withCodeNotStartingWith(String code){
       return withCode(Operator.NOT_BEGIN_WITH, code);
    }

    public RefundStatusRequest<T> withCodeEndingWith(String code){
       return withCode(Operator.END_WITH, code);
    }

    public RefundStatusRequest<T> withCodeNotEndingWith(String code){
       return withCode(Operator.NOT_END_WITH, code);
    }

    public RefundStatusRequest<T> withCodeIs(String code){
       return withCode(Operator.EQUAL, code);
    }

    public RefundStatusRequest<T> withCodeSoundingLike(String code){
       return withCode(Operator.SOUNDS_LIKE, code);
    }



    public RefundStatusRequest<T> filterByColor(String... color){
      if (color == null || color.length == 0) {
        throw new IllegalArgumentException("filterByColor parameter color cannot be empty");
      }
      return appendSearchCriteria(createColorCriteria(Operator.EQUAL, (Object[])color));
    }

    public RefundStatusRequest<T> withColor(Operator operator, Object... values){
       return appendSearchCriteria(createColorCriteria(operator, values));
    }

    public RefundStatusRequest<T> withColorIsUnknown(){
       return withColor(Operator.IS_NULL);
    }

    public RefundStatusRequest<T> withColorIsKnown(){
       return withColor(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createColorCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(RefundStatus.COLOR_PROPERTY, operator, values);
    }

    public RefundStatusRequest<T> withColorIsNot(String color){
       return withColor(Operator.NOT_EQUAL, color);
    }

    public RefundStatusRequest<T> withColorIn(String... color){
       return withColor(Operator.IN, (Object[])color);
    }

    public RefundStatusRequest<T> withColorNotIn(String... color){
       return withColor(Operator.NOT_IN, (Object[])color);
    }
    public RefundStatusRequest<T> withColorGreaterThan(String color){
       return withColor(Operator.GREATER_THAN, color);
    }

    public RefundStatusRequest<T> withColorGreaterThanOrEqualTo(String color){
       return withColor(Operator.GREATER_THAN_OR_EQUAL, color);
    }

    public RefundStatusRequest<T> withColorLessThan(String color){
       return withColor(Operator.LESS_THAN, color);
    }

    public RefundStatusRequest<T> withColorLessThanOrEqualTo(String color){
       return withColor(Operator.LESS_THAN_OR_EQUAL, color);
    }

    public RefundStatusRequest<T> withColorBetween(String startOfColor, String endOfColor){
       return withColor(Operator.BETWEEN, startOfColor, endOfColor);
    }
    public RefundStatusRequest<T> withColorStartingWith(String color){
       return withColor(Operator.BEGIN_WITH, color);
    }
    public RefundStatusRequest<T> withColorContaining(String color){
       return withColor(Operator.CONTAIN, color);
    }

    public RefundStatusRequest<T> withColorNotContaining(String color){
       return withColor(Operator.NOT_CONTAIN, color);
    }

    public RefundStatusRequest<T> withColorNotStartingWith(String color){
       return withColor(Operator.NOT_BEGIN_WITH, color);
    }

    public RefundStatusRequest<T> withColorEndingWith(String color){
       return withColor(Operator.END_WITH, color);
    }

    public RefundStatusRequest<T> withColorNotEndingWith(String color){
       return withColor(Operator.NOT_END_WITH, color);
    }

    public RefundStatusRequest<T> withColorIs(String color){
       return withColor(Operator.EQUAL, color);
    }

    public RefundStatusRequest<T> withColorSoundingLike(String color){
       return withColor(Operator.SOUNDS_LIKE, color);
    }



    public RefundStatusRequest<T> filterByDisplayOrder(BigDecimal... displayOrder){
      if (displayOrder == null || displayOrder.length == 0) {
        throw new IllegalArgumentException("filterByDisplayOrder parameter displayOrder cannot be empty");
      }
      return appendSearchCriteria(createDisplayOrderCriteria(Operator.EQUAL, (Object[])displayOrder));
    }

    public RefundStatusRequest<T> withDisplayOrder(Operator operator, Object... values){
       return appendSearchCriteria(createDisplayOrderCriteria(operator, values));
    }

    public RefundStatusRequest<T> withDisplayOrderIsUnknown(){
       return withDisplayOrder(Operator.IS_NULL);
    }

    public RefundStatusRequest<T> withDisplayOrderIsKnown(){
       return withDisplayOrder(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createDisplayOrderCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(RefundStatus.DISPLAY_ORDER_PROPERTY, operator, values);
    }

    public RefundStatusRequest<T> withDisplayOrderIs(BigDecimal displayOrder){
       return withDisplayOrder(Operator.EQUAL, displayOrder);
    }

    public RefundStatusRequest<T> withDisplayOrderIsNot(BigDecimal displayOrder){
       return withDisplayOrder(Operator.NOT_EQUAL, displayOrder);
    }

    public RefundStatusRequest<T> withDisplayOrderIn(BigDecimal... displayOrder){
       return withDisplayOrder(Operator.IN, (Object[])displayOrder);
    }

    public RefundStatusRequest<T> withDisplayOrderNotIn(BigDecimal... displayOrder){
       return withDisplayOrder(Operator.NOT_IN, (Object[])displayOrder);
    }
    public RefundStatusRequest<T> withDisplayOrderGreaterThan(BigDecimal displayOrder){
       return withDisplayOrder(Operator.GREATER_THAN, displayOrder);
    }

    public RefundStatusRequest<T> withDisplayOrderGreaterThanOrEqualTo(BigDecimal displayOrder){
       return withDisplayOrder(Operator.GREATER_THAN_OR_EQUAL, displayOrder);
    }

    public RefundStatusRequest<T> withDisplayOrderLessThan(BigDecimal displayOrder){
       return withDisplayOrder(Operator.LESS_THAN, displayOrder);
    }

    public RefundStatusRequest<T> withDisplayOrderLessThanOrEqualTo(BigDecimal displayOrder){
       return withDisplayOrder(Operator.LESS_THAN_OR_EQUAL, displayOrder);
    }

    public RefundStatusRequest<T> withDisplayOrderBetween(BigDecimal startOfDisplayOrder, BigDecimal endOfDisplayOrder){
       return withDisplayOrder(Operator.BETWEEN, startOfDisplayOrder, endOfDisplayOrder);
    }



    public RefundStatusRequest<T> filterByProgress(BigDecimal... progress){
      if (progress == null || progress.length == 0) {
        throw new IllegalArgumentException("filterByProgress parameter progress cannot be empty");
      }
      return appendSearchCriteria(createProgressCriteria(Operator.EQUAL, (Object[])progress));
    }

    public RefundStatusRequest<T> withProgress(Operator operator, Object... values){
       return appendSearchCriteria(createProgressCriteria(operator, values));
    }

    public RefundStatusRequest<T> withProgressIsUnknown(){
       return withProgress(Operator.IS_NULL);
    }

    public RefundStatusRequest<T> withProgressIsKnown(){
       return withProgress(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createProgressCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(RefundStatus.PROGRESS_PROPERTY, operator, values);
    }

    public RefundStatusRequest<T> withProgressIs(BigDecimal progress){
       return withProgress(Operator.EQUAL, progress);
    }

    public RefundStatusRequest<T> withProgressIsNot(BigDecimal progress){
       return withProgress(Operator.NOT_EQUAL, progress);
    }

    public RefundStatusRequest<T> withProgressIn(BigDecimal... progress){
       return withProgress(Operator.IN, (Object[])progress);
    }

    public RefundStatusRequest<T> withProgressNotIn(BigDecimal... progress){
       return withProgress(Operator.NOT_IN, (Object[])progress);
    }
    public RefundStatusRequest<T> withProgressGreaterThan(BigDecimal progress){
       return withProgress(Operator.GREATER_THAN, progress);
    }

    public RefundStatusRequest<T> withProgressGreaterThanOrEqualTo(BigDecimal progress){
       return withProgress(Operator.GREATER_THAN_OR_EQUAL, progress);
    }

    public RefundStatusRequest<T> withProgressLessThan(BigDecimal progress){
       return withProgress(Operator.LESS_THAN, progress);
    }

    public RefundStatusRequest<T> withProgressLessThanOrEqualTo(BigDecimal progress){
       return withProgress(Operator.LESS_THAN_OR_EQUAL, progress);
    }

    public RefundStatusRequest<T> withProgressBetween(BigDecimal startOfProgress, BigDecimal endOfProgress){
       return withProgress(Operator.BETWEEN, startOfProgress, endOfProgress);
    }



    public RefundStatusRequest<T> filterByVersion(Long... version){
      if (version == null || version.length == 0) {
        throw new IllegalArgumentException("filterByVersion parameter version cannot be empty");
      }
      return appendSearchCriteria(createVersionCriteria(Operator.EQUAL, (Object[])version));
    }

    public RefundStatusRequest<T> withVersion(Operator operator, Object... values){
       return appendSearchCriteria(createVersionCriteria(operator, values));
    }

    public RefundStatusRequest<T> withVersionIsUnknown(){
       return withVersion(Operator.IS_NULL);
    }

    public RefundStatusRequest<T> withVersionIsKnown(){
       return withVersion(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createVersionCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(RefundStatus.VERSION_PROPERTY, operator, values);
    }

    public RefundStatusRequest<T> withVersionIs(Long version){
       return withVersion(Operator.EQUAL, version);
    }

    public RefundStatusRequest<T> withVersionIsNot(Long version){
       return withVersion(Operator.NOT_EQUAL, version);
    }

    public RefundStatusRequest<T> withVersionIn(Long... version){
       return withVersion(Operator.IN, (Object[])version);
    }

    public RefundStatusRequest<T> withVersionNotIn(Long... version){
       return withVersion(Operator.NOT_IN, (Object[])version);
    }
    public RefundStatusRequest<T> withVersionGreaterThan(Long version){
       return withVersion(Operator.GREATER_THAN, version);
    }

    public RefundStatusRequest<T> withVersionGreaterThanOrEqualTo(Long version){
       return withVersion(Operator.GREATER_THAN_OR_EQUAL, version);
    }

    public RefundStatusRequest<T> withVersionLessThan(Long version){
       return withVersion(Operator.LESS_THAN, version);
    }

    public RefundStatusRequest<T> withVersionLessThanOrEqualTo(Long version){
       return withVersion(Operator.LESS_THAN_OR_EQUAL, version);
    }

    public RefundStatusRequest<T> withVersionBetween(Long startOfVersion, Long endOfVersion){
       return withVersion(Operator.BETWEEN, startOfVersion, endOfVersion);
    }


    public RefundStatusRequest<T> withReturnCreditListMatching(ReturnCreditRequest returnCreditRequest){
        return appendSearchCriteria(new SubQuerySearchCriteria(RefundStatus.ID_PROPERTY, returnCreditRequest, ReturnCredit.REFUND_STATUS_PROPERTY));
    }

    public RefundStatusRequest<T> withoutReturnCreditListMatching(ReturnCreditRequest returnCreditRequest){
        return appendSearchCriteria(SearchCriteria.not(new SubQuerySearchCriteria(RefundStatus.ID_PROPERTY, returnCreditRequest, ReturnCredit.REFUND_STATUS_PROPERTY)));
    }

    public RefundStatusRequest<T> haveReturnCredits(){
        return withReturnCreditListMatching(Q.returnCredits().unlimited());
    }

    public RefundStatusRequest<T> haveNoReturnCredits(){
        return withoutReturnCreditListMatching(Q.returnCredits().unlimited());
    }

    public RefundStatusRequest<T> count(){
        super.count();
        setPageCountOperation(io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.NAMED_COUNT, "count", null, null));
        return this;
    }
    public RefundStatusRequest<T> countAs(String retName){
        super.count(retName);
        setPageCountOperation(io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.NAMED_COUNT, "countAs", retName, null));
        return this;
    }
    public RefundStatusRequest minDisplayOrder(){
        return minDisplayOrderAs(prefix("minOf",RefundStatus.DISPLAY_ORDER_PROPERTY));
    }

    public RefundStatusRequest minDisplayOrderAs(String retName){
        super.min(retName, RefundStatus.DISPLAY_ORDER_PROPERTY);
        return this;
    }
    public RefundStatusRequest maxDisplayOrder(){
        return maxDisplayOrderAs(prefix("maxOf",RefundStatus.DISPLAY_ORDER_PROPERTY));
    }

    public RefundStatusRequest maxDisplayOrderAs(String retName){
        super.max(retName, RefundStatus.DISPLAY_ORDER_PROPERTY);
        return this;
    }
    public RefundStatusRequest sumDisplayOrder(){
        return sumDisplayOrderAs(prefix("sumOf",RefundStatus.DISPLAY_ORDER_PROPERTY));
    }

    public RefundStatusRequest sumDisplayOrderAs(String retName){
        super.sum(retName, RefundStatus.DISPLAY_ORDER_PROPERTY);
        return this;
    }
    public RefundStatusRequest avgDisplayOrder(){
        return avgDisplayOrderAs(prefix("avgOf",RefundStatus.DISPLAY_ORDER_PROPERTY));
    }

    public RefundStatusRequest avgDisplayOrderAs(String retName){
        super.avg(retName, RefundStatus.DISPLAY_ORDER_PROPERTY);
        return this;
    }
    public RefundStatusRequest standardDeviationDisplayOrder(){
        return standardDeviationDisplayOrderAs(prefix("standardDeviationOf",RefundStatus.DISPLAY_ORDER_PROPERTY));
    }

    public RefundStatusRequest standardDeviationDisplayOrderAs(String retName){
        super.standardDeviation(retName, RefundStatus.DISPLAY_ORDER_PROPERTY);
        return this;
    }
    public RefundStatusRequest squareRootOfPopulationStandardDeviationDisplayOrder(){
        return squareRootOfPopulationStandardDeviationDisplayOrderAs(prefix("squareRootOfPopulationStandardDeviationOf",RefundStatus.DISPLAY_ORDER_PROPERTY));
    }

    public RefundStatusRequest squareRootOfPopulationStandardDeviationDisplayOrderAs(String retName){
        super.squareRootOfPopulationStandardDeviation(retName, RefundStatus.DISPLAY_ORDER_PROPERTY);
        return this;
    }
    public RefundStatusRequest sampleVarianceDisplayOrder(){
        return sampleVarianceDisplayOrderAs(prefix("sampleVarianceOf",RefundStatus.DISPLAY_ORDER_PROPERTY));
    }

    public RefundStatusRequest sampleVarianceDisplayOrderAs(String retName){
        super.sampleVariance(retName, RefundStatus.DISPLAY_ORDER_PROPERTY);
        return this;
    }
    public RefundStatusRequest samplePopulationVarianceDisplayOrder(){
        return samplePopulationVarianceDisplayOrderAs(prefix("samplePopulationVarianceOf",RefundStatus.DISPLAY_ORDER_PROPERTY));
    }

    public RefundStatusRequest samplePopulationVarianceDisplayOrderAs(String retName){
        super.samplePopulationVariance(retName, RefundStatus.DISPLAY_ORDER_PROPERTY);
        return this;
    }
    public RefundStatusRequest minProgress(){
        return minProgressAs(prefix("minOf",RefundStatus.PROGRESS_PROPERTY));
    }

    public RefundStatusRequest minProgressAs(String retName){
        super.min(retName, RefundStatus.PROGRESS_PROPERTY);
        return this;
    }
    public RefundStatusRequest maxProgress(){
        return maxProgressAs(prefix("maxOf",RefundStatus.PROGRESS_PROPERTY));
    }

    public RefundStatusRequest maxProgressAs(String retName){
        super.max(retName, RefundStatus.PROGRESS_PROPERTY);
        return this;
    }
    public RefundStatusRequest sumProgress(){
        return sumProgressAs(prefix("sumOf",RefundStatus.PROGRESS_PROPERTY));
    }

    public RefundStatusRequest sumProgressAs(String retName){
        super.sum(retName, RefundStatus.PROGRESS_PROPERTY);
        return this;
    }
    public RefundStatusRequest avgProgress(){
        return avgProgressAs(prefix("avgOf",RefundStatus.PROGRESS_PROPERTY));
    }

    public RefundStatusRequest avgProgressAs(String retName){
        super.avg(retName, RefundStatus.PROGRESS_PROPERTY);
        return this;
    }
    public RefundStatusRequest standardDeviationProgress(){
        return standardDeviationProgressAs(prefix("standardDeviationOf",RefundStatus.PROGRESS_PROPERTY));
    }

    public RefundStatusRequest standardDeviationProgressAs(String retName){
        super.standardDeviation(retName, RefundStatus.PROGRESS_PROPERTY);
        return this;
    }
    public RefundStatusRequest squareRootOfPopulationStandardDeviationProgress(){
        return squareRootOfPopulationStandardDeviationProgressAs(prefix("squareRootOfPopulationStandardDeviationOf",RefundStatus.PROGRESS_PROPERTY));
    }

    public RefundStatusRequest squareRootOfPopulationStandardDeviationProgressAs(String retName){
        super.squareRootOfPopulationStandardDeviation(retName, RefundStatus.PROGRESS_PROPERTY);
        return this;
    }
    public RefundStatusRequest sampleVarianceProgress(){
        return sampleVarianceProgressAs(prefix("sampleVarianceOf",RefundStatus.PROGRESS_PROPERTY));
    }

    public RefundStatusRequest sampleVarianceProgressAs(String retName){
        super.sampleVariance(retName, RefundStatus.PROGRESS_PROPERTY);
        return this;
    }
    public RefundStatusRequest samplePopulationVarianceProgress(){
        return samplePopulationVarianceProgressAs(prefix("samplePopulationVarianceOf",RefundStatus.PROGRESS_PROPERTY));
    }

    public RefundStatusRequest samplePopulationVarianceProgressAs(String retName){
        super.samplePopulationVariance(retName, RefundStatus.PROGRESS_PROPERTY);
        return this;
    }
    public RefundStatusRequest<T> groupByRetailGroupWithDetails(){
       return groupByRetailGroupWithDetails(Q.retailGroups().unlimited());
    }

    public RefundStatusRequest<T> groupByRetailGroupWithDetails(RetailGroupRequest subRequest){
       aggregate(RefundStatus.RETAIL_GROUP_PROPERTY, subRequest);
       return this;
    }








    public RefundStatusRequest<T> countDistinctRetailGroup(){
        return countDistinctRetailGroupAs("retail_group_distinct_count");
    }

    public RefundStatusRequest<T> countDistinctRetailGroupAs(String alias){
        super.countDistinctProperty(alias, RefundStatus.RETAIL_GROUP_PROPERTY);
        return this;
    }
    public RefundStatusRequest<T> countDistinctId(){
        return countDistinctIdAs("id_distinct_count");
    }

    public RefundStatusRequest<T> countDistinctIdAs(String alias){
        super.countDistinctProperty(alias, RefundStatus.ID_PROPERTY);
        return this;
    }
    public RefundStatusRequest<T> countDistinctName(){
        return countDistinctNameAs("name_distinct_count");
    }

    public RefundStatusRequest<T> countDistinctNameAs(String alias){
        super.countDistinctProperty(alias, RefundStatus.NAME_PROPERTY);
        return this;
    }
    public RefundStatusRequest<T> countDistinctCode(){
        return countDistinctCodeAs("code_distinct_count");
    }

    public RefundStatusRequest<T> countDistinctCodeAs(String alias){
        super.countDistinctProperty(alias, RefundStatus.CODE_PROPERTY);
        return this;
    }
    public RefundStatusRequest<T> countDistinctColor(){
        return countDistinctColorAs("color_distinct_count");
    }

    public RefundStatusRequest<T> countDistinctColorAs(String alias){
        super.countDistinctProperty(alias, RefundStatus.COLOR_PROPERTY);
        return this;
    }
    public RefundStatusRequest<T> countDistinctDisplayOrder(){
        return countDistinctDisplayOrderAs("display_order_distinct_count");
    }

    public RefundStatusRequest<T> countDistinctDisplayOrderAs(String alias){
        super.countDistinctProperty(alias, RefundStatus.DISPLAY_ORDER_PROPERTY);
        return this;
    }
    public RefundStatusRequest<T> countDistinctProgress(){
        return countDistinctProgressAs("progress_distinct_count");
    }

    public RefundStatusRequest<T> countDistinctProgressAs(String alias){
        super.countDistinctProperty(alias, RefundStatus.PROGRESS_PROPERTY);
        return this;
    }
    public RefundStatusRequest<T> countDistinctVersion(){
        return countDistinctVersionAs("version_distinct_count");
    }

    public RefundStatusRequest<T> countDistinctVersionAs(String alias){
        super.countDistinctProperty(alias, RefundStatus.VERSION_PROPERTY);
        return this;
    }
    public RefundStatusRequest<T> groupByReturnCreditsWithDetails(ReturnCreditRequest subRequest){
       aggregate(RefundStatus.RETURN_CREDIT_LIST_PROPERTY, subRequest);
       return this;
    }

    public RefundStatusRequest<T> groupByRetailGroupWith(RetailGroupRequest subRequest){
       groupBy(RefundStatus.RETAIL_GROUP_PROPERTY, subRequest,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "groupByRetailGroupWith", null, "retail_group"));
       return this;
    }
    public RefundStatusRequest<T> groupByRetailGroup(){
       groupBy(RefundStatus.RETAIL_GROUP_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> groupByRetailGroupAs(String retName){
       groupBy(retName, RefundStatus.RETAIL_GROUP_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> groupByRetailGroupWithFunction(String retName, AggrFunction function){
       groupBy(retName, RefundStatus.RETAIL_GROUP_PROPERTY, function);
       return this;
    }

    public RefundStatusRequest<T> groupById(){
       groupBy(RefundStatus.ID_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> groupByIdAs(String retName){
       groupBy(retName, RefundStatus.ID_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> groupByIdWithFunction(String retName, AggrFunction function){
       groupBy(retName, RefundStatus.ID_PROPERTY, function);
       return this;
    }

    public RefundStatusRequest<T> groupByName(){
       groupBy(RefundStatus.NAME_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> groupByNameAs(String retName){
       groupBy(retName, RefundStatus.NAME_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> groupByNameWithFunction(String retName, AggrFunction function){
       groupBy(retName, RefundStatus.NAME_PROPERTY, function);
       return this;
    }

    public RefundStatusRequest<T> groupByCode(){
       groupBy(RefundStatus.CODE_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> groupByCodeAs(String retName){
       groupBy(retName, RefundStatus.CODE_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> groupByCodeWithFunction(String retName, AggrFunction function){
       groupBy(retName, RefundStatus.CODE_PROPERTY, function);
       return this;
    }

    public RefundStatusRequest<T> groupByColor(){
       groupBy(RefundStatus.COLOR_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> groupByColorAs(String retName){
       groupBy(retName, RefundStatus.COLOR_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> groupByColorWithFunction(String retName, AggrFunction function){
       groupBy(retName, RefundStatus.COLOR_PROPERTY, function);
       return this;
    }

    public RefundStatusRequest<T> groupByDisplayOrder(){
       groupBy(RefundStatus.DISPLAY_ORDER_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> groupByDisplayOrderAs(String retName){
       groupBy(retName, RefundStatus.DISPLAY_ORDER_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> groupByDisplayOrderWithFunction(String retName, AggrFunction function){
       groupBy(retName, RefundStatus.DISPLAY_ORDER_PROPERTY, function);
       return this;
    }

    public RefundStatusRequest<T> groupByProgress(){
       groupBy(RefundStatus.PROGRESS_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> groupByProgressAs(String retName){
       groupBy(retName, RefundStatus.PROGRESS_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> groupByProgressWithFunction(String retName, AggrFunction function){
       groupBy(retName, RefundStatus.PROGRESS_PROPERTY, function);
       return this;
    }

    public RefundStatusRequest<T> groupByVersion(){
       groupBy(RefundStatus.VERSION_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> groupByVersionAs(String retName){
       groupBy(retName, RefundStatus.VERSION_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> groupByVersionWithFunction(String retName, AggrFunction function){
       groupBy(retName, RefundStatus.VERSION_PROPERTY, function);
       return this;
    }



    public RefundStatusRequest<T> orderByRetailGroupAscending(){
       addOrderByAscending(RefundStatus.RETAIL_GROUP_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> orderByRetailGroupDescending(){
       addOrderByDescending(RefundStatus.RETAIL_GROUP_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> orderByIdAscending(){
       addOrderByAscending(RefundStatus.ID_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> orderByIdDescending(){
       addOrderByDescending(RefundStatus.ID_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> orderByNameAscending(){
       addOrderByAscending(RefundStatus.NAME_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> orderByNameDescending(){
       addOrderByDescending(RefundStatus.NAME_PROPERTY);
       return this;
    }
    public RefundStatusRequest<T> orderByNameAscendingUsingGBK(){
       addOrderByAscendingUsingGBK(RefundStatus.NAME_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> orderByNameDescendingUsingGBK(){
       addOrderByDescendingUsingGBK(RefundStatus.NAME_PROPERTY);
       return this;
    }
    public RefundStatusRequest<T> orderByCodeAscending(){
       addOrderByAscending(RefundStatus.CODE_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> orderByCodeDescending(){
       addOrderByDescending(RefundStatus.CODE_PROPERTY);
       return this;
    }
    public RefundStatusRequest<T> orderByCodeAscendingUsingGBK(){
       addOrderByAscendingUsingGBK(RefundStatus.CODE_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> orderByCodeDescendingUsingGBK(){
       addOrderByDescendingUsingGBK(RefundStatus.CODE_PROPERTY);
       return this;
    }
    public RefundStatusRequest<T> orderByColorAscending(){
       addOrderByAscending(RefundStatus.COLOR_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> orderByColorDescending(){
       addOrderByDescending(RefundStatus.COLOR_PROPERTY);
       return this;
    }
    public RefundStatusRequest<T> orderByColorAscendingUsingGBK(){
       addOrderByAscendingUsingGBK(RefundStatus.COLOR_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> orderByColorDescendingUsingGBK(){
       addOrderByDescendingUsingGBK(RefundStatus.COLOR_PROPERTY);
       return this;
    }
    public RefundStatusRequest<T> orderByDisplayOrderAscending(){
       addOrderByAscending(RefundStatus.DISPLAY_ORDER_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> orderByDisplayOrderDescending(){
       addOrderByDescending(RefundStatus.DISPLAY_ORDER_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> orderByProgressAscending(){
       addOrderByAscending(RefundStatus.PROGRESS_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> orderByProgressDescending(){
       addOrderByDescending(RefundStatus.PROGRESS_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> orderByVersionAscending(){
       addOrderByAscending(RefundStatus.VERSION_PROPERTY);
       return this;
    }

    public RefundStatusRequest<T> orderByVersionDescending(){
       addOrderByDescending(RefundStatus.VERSION_PROPERTY);
       return this;
    }


    public RefundStatusRequest<T> statsFromReturnCreditsAs(String name, ReturnCreditRequest subRequest){
       return statsFromReturnCreditsAs(name, subRequest, false);
    }

    public RefundStatusRequest<T> statsFromReturnCreditsAs(String name, ReturnCreditRequest subRequest, boolean singleResult){
       addRelationAggregate(name, subRequest, ReturnCredit.REFUND_STATUS_PROPERTY, singleResult,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "statsFromReturnCreditsAs", name, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
       return this;
    }

    public RefundStatusRequest<T> statsFromReturnCredits(ReturnCreditRequest subRequest){
       return statsFromReturnCreditsAs(REFINEMENTS, subRequest);
    }
    public RetailGroupRequest rollUpToRetailGroup(){
       RetailGroupRequest retailGroup = Q.retailGroups().unlimited();
       this.internalRollUpTo("retail_group", retailGroup,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "rollUpToRetailGroup", null, "retail_group"));
       return retailGroup;
    }








    public RefundStatusRequest<T> countReturnCredits(){
        addRelationCount("Count", Q.returnCredits().unlimited(), ReturnCredit.REFUND_STATUS_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countReturnCredits", null, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public RefundStatusRequest<T> countReturnCreditsAs(String name){
        addRelationCount(name, Q.returnCredits().unlimited(), ReturnCredit.REFUND_STATUS_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countReturnCreditsAs", name, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public RefundStatusRequest<T> countReturnCreditsWith(String name, ReturnCreditRequest subRequest){
        addRelationCount(name, subRequest, ReturnCredit.REFUND_STATUS_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countReturnCreditsWith", name, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public RefundStatusRequest<T> minReturnedUnitsOfReturnCredits(){
        addRelationScalarAggregate("minReturnedUnitsOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.REFUND_STATUS_PROPERTY, ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minReturnedUnitsOfReturnCredits", null, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public RefundStatusRequest<T> minReturnedUnitsOfReturnCreditsAs(String name){
        return minReturnedUnitsOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public RefundStatusRequest<T> minReturnedUnitsOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.REFUND_STATUS_PROPERTY,
            ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minReturnedUnitsOfReturnCreditsAs", name, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public RefundStatusRequest<T> maxReturnedUnitsOfReturnCredits(){
        addRelationScalarAggregate("maxReturnedUnitsOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.REFUND_STATUS_PROPERTY, ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxReturnedUnitsOfReturnCredits", null, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public RefundStatusRequest<T> maxReturnedUnitsOfReturnCreditsAs(String name){
        return maxReturnedUnitsOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public RefundStatusRequest<T> maxReturnedUnitsOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.REFUND_STATUS_PROPERTY,
            ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxReturnedUnitsOfReturnCreditsAs", name, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public RefundStatusRequest<T> sumReturnedUnitsOfReturnCredits(){
        addRelationScalarAggregate("sumReturnedUnitsOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.REFUND_STATUS_PROPERTY, ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumReturnedUnitsOfReturnCredits", null, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public RefundStatusRequest<T> sumReturnedUnitsOfReturnCreditsAs(String name){
        return sumReturnedUnitsOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public RefundStatusRequest<T> sumReturnedUnitsOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.REFUND_STATUS_PROPERTY,
            ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumReturnedUnitsOfReturnCreditsAs", name, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public RefundStatusRequest<T> avgReturnedUnitsOfReturnCredits(){
        addRelationScalarAggregate("avgReturnedUnitsOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.REFUND_STATUS_PROPERTY, ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgReturnedUnitsOfReturnCredits", null, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public RefundStatusRequest<T> avgReturnedUnitsOfReturnCreditsAs(String name){
        return avgReturnedUnitsOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public RefundStatusRequest<T> avgReturnedUnitsOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.REFUND_STATUS_PROPERTY,
            ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgReturnedUnitsOfReturnCreditsAs", name, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public RefundStatusRequest<T> standardDeviationReturnedUnitsOfReturnCredits(){
        addRelationScalarAggregate("stdDevReturnedUnitsOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.REFUND_STATUS_PROPERTY, ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationReturnedUnitsOfReturnCredits", null, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public RefundStatusRequest<T> standardDeviationReturnedUnitsOfReturnCreditsAs(String name){
        return standardDeviationReturnedUnitsOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public RefundStatusRequest<T> standardDeviationReturnedUnitsOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.REFUND_STATUS_PROPERTY,
            ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationReturnedUnitsOfReturnCreditsAs", name, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public RefundStatusRequest<T> squareRootOfPopulationStandardDeviationReturnedUnitsOfReturnCredits(){
        addRelationScalarAggregate("stdDevPopReturnedUnitsOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.REFUND_STATUS_PROPERTY, ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationReturnedUnitsOfReturnCredits", null, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public RefundStatusRequest<T> squareRootOfPopulationStandardDeviationReturnedUnitsOfReturnCreditsAs(String name){
        return squareRootOfPopulationStandardDeviationReturnedUnitsOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public RefundStatusRequest<T> squareRootOfPopulationStandardDeviationReturnedUnitsOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.REFUND_STATUS_PROPERTY,
            ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationReturnedUnitsOfReturnCreditsAs", name, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public RefundStatusRequest<T> sampleVarianceReturnedUnitsOfReturnCredits(){
        addRelationScalarAggregate("varSampReturnedUnitsOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.REFUND_STATUS_PROPERTY, ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceReturnedUnitsOfReturnCredits", null, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public RefundStatusRequest<T> sampleVarianceReturnedUnitsOfReturnCreditsAs(String name){
        return sampleVarianceReturnedUnitsOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public RefundStatusRequest<T> sampleVarianceReturnedUnitsOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.REFUND_STATUS_PROPERTY,
            ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceReturnedUnitsOfReturnCreditsAs", name, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public RefundStatusRequest<T> samplePopulationVarianceReturnedUnitsOfReturnCredits(){
        addRelationScalarAggregate("varPopReturnedUnitsOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.REFUND_STATUS_PROPERTY, ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceReturnedUnitsOfReturnCredits", null, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public RefundStatusRequest<T> samplePopulationVarianceReturnedUnitsOfReturnCreditsAs(String name){
        return samplePopulationVarianceReturnedUnitsOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public RefundStatusRequest<T> samplePopulationVarianceReturnedUnitsOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.REFUND_STATUS_PROPERTY,
            ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceReturnedUnitsOfReturnCreditsAs", name, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public RefundStatusRequest<T> minRefundMinorOfReturnCredits(){
        addRelationScalarAggregate("minRefundMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.REFUND_STATUS_PROPERTY, ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minRefundMinorOfReturnCredits", null, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public RefundStatusRequest<T> minRefundMinorOfReturnCreditsAs(String name){
        return minRefundMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public RefundStatusRequest<T> minRefundMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.REFUND_STATUS_PROPERTY,
            ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minRefundMinorOfReturnCreditsAs", name, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public RefundStatusRequest<T> maxRefundMinorOfReturnCredits(){
        addRelationScalarAggregate("maxRefundMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.REFUND_STATUS_PROPERTY, ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxRefundMinorOfReturnCredits", null, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public RefundStatusRequest<T> maxRefundMinorOfReturnCreditsAs(String name){
        return maxRefundMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public RefundStatusRequest<T> maxRefundMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.REFUND_STATUS_PROPERTY,
            ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxRefundMinorOfReturnCreditsAs", name, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public RefundStatusRequest<T> sumRefundMinorOfReturnCredits(){
        addRelationScalarAggregate("sumRefundMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.REFUND_STATUS_PROPERTY, ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumRefundMinorOfReturnCredits", null, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public RefundStatusRequest<T> sumRefundMinorOfReturnCreditsAs(String name){
        return sumRefundMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public RefundStatusRequest<T> sumRefundMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.REFUND_STATUS_PROPERTY,
            ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumRefundMinorOfReturnCreditsAs", name, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public RefundStatusRequest<T> avgRefundMinorOfReturnCredits(){
        addRelationScalarAggregate("avgRefundMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.REFUND_STATUS_PROPERTY, ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgRefundMinorOfReturnCredits", null, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public RefundStatusRequest<T> avgRefundMinorOfReturnCreditsAs(String name){
        return avgRefundMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public RefundStatusRequest<T> avgRefundMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.REFUND_STATUS_PROPERTY,
            ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgRefundMinorOfReturnCreditsAs", name, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public RefundStatusRequest<T> standardDeviationRefundMinorOfReturnCredits(){
        addRelationScalarAggregate("stdDevRefundMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.REFUND_STATUS_PROPERTY, ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationRefundMinorOfReturnCredits", null, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public RefundStatusRequest<T> standardDeviationRefundMinorOfReturnCreditsAs(String name){
        return standardDeviationRefundMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public RefundStatusRequest<T> standardDeviationRefundMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.REFUND_STATUS_PROPERTY,
            ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationRefundMinorOfReturnCreditsAs", name, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public RefundStatusRequest<T> squareRootOfPopulationStandardDeviationRefundMinorOfReturnCredits(){
        addRelationScalarAggregate("stdDevPopRefundMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.REFUND_STATUS_PROPERTY, ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationRefundMinorOfReturnCredits", null, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public RefundStatusRequest<T> squareRootOfPopulationStandardDeviationRefundMinorOfReturnCreditsAs(String name){
        return squareRootOfPopulationStandardDeviationRefundMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public RefundStatusRequest<T> squareRootOfPopulationStandardDeviationRefundMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.REFUND_STATUS_PROPERTY,
            ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationRefundMinorOfReturnCreditsAs", name, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public RefundStatusRequest<T> sampleVarianceRefundMinorOfReturnCredits(){
        addRelationScalarAggregate("varSampRefundMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.REFUND_STATUS_PROPERTY, ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceRefundMinorOfReturnCredits", null, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public RefundStatusRequest<T> sampleVarianceRefundMinorOfReturnCreditsAs(String name){
        return sampleVarianceRefundMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public RefundStatusRequest<T> sampleVarianceRefundMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.REFUND_STATUS_PROPERTY,
            ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceRefundMinorOfReturnCreditsAs", name, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public RefundStatusRequest<T> samplePopulationVarianceRefundMinorOfReturnCredits(){
        addRelationScalarAggregate("varPopRefundMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.REFUND_STATUS_PROPERTY, ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceRefundMinorOfReturnCredits", null, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public RefundStatusRequest<T> samplePopulationVarianceRefundMinorOfReturnCreditsAs(String name){
        return samplePopulationVarianceRefundMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public RefundStatusRequest<T> samplePopulationVarianceRefundMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.REFUND_STATUS_PROPERTY,
            ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceRefundMinorOfReturnCreditsAs", name, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public RefundStatusRequest<T> minRecoveredCostMinorOfReturnCredits(){
        addRelationScalarAggregate("minRecoveredCostMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.REFUND_STATUS_PROPERTY, ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minRecoveredCostMinorOfReturnCredits", null, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public RefundStatusRequest<T> minRecoveredCostMinorOfReturnCreditsAs(String name){
        return minRecoveredCostMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public RefundStatusRequest<T> minRecoveredCostMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.REFUND_STATUS_PROPERTY,
            ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minRecoveredCostMinorOfReturnCreditsAs", name, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public RefundStatusRequest<T> maxRecoveredCostMinorOfReturnCredits(){
        addRelationScalarAggregate("maxRecoveredCostMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.REFUND_STATUS_PROPERTY, ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxRecoveredCostMinorOfReturnCredits", null, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public RefundStatusRequest<T> maxRecoveredCostMinorOfReturnCreditsAs(String name){
        return maxRecoveredCostMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public RefundStatusRequest<T> maxRecoveredCostMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.REFUND_STATUS_PROPERTY,
            ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxRecoveredCostMinorOfReturnCreditsAs", name, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public RefundStatusRequest<T> sumRecoveredCostMinorOfReturnCredits(){
        addRelationScalarAggregate("sumRecoveredCostMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.REFUND_STATUS_PROPERTY, ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumRecoveredCostMinorOfReturnCredits", null, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public RefundStatusRequest<T> sumRecoveredCostMinorOfReturnCreditsAs(String name){
        return sumRecoveredCostMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public RefundStatusRequest<T> sumRecoveredCostMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.REFUND_STATUS_PROPERTY,
            ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumRecoveredCostMinorOfReturnCreditsAs", name, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public RefundStatusRequest<T> avgRecoveredCostMinorOfReturnCredits(){
        addRelationScalarAggregate("avgRecoveredCostMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.REFUND_STATUS_PROPERTY, ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgRecoveredCostMinorOfReturnCredits", null, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public RefundStatusRequest<T> avgRecoveredCostMinorOfReturnCreditsAs(String name){
        return avgRecoveredCostMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public RefundStatusRequest<T> avgRecoveredCostMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.REFUND_STATUS_PROPERTY,
            ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgRecoveredCostMinorOfReturnCreditsAs", name, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public RefundStatusRequest<T> standardDeviationRecoveredCostMinorOfReturnCredits(){
        addRelationScalarAggregate("stdDevRecoveredCostMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.REFUND_STATUS_PROPERTY, ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationRecoveredCostMinorOfReturnCredits", null, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public RefundStatusRequest<T> standardDeviationRecoveredCostMinorOfReturnCreditsAs(String name){
        return standardDeviationRecoveredCostMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public RefundStatusRequest<T> standardDeviationRecoveredCostMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.REFUND_STATUS_PROPERTY,
            ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationRecoveredCostMinorOfReturnCreditsAs", name, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public RefundStatusRequest<T> squareRootOfPopulationStandardDeviationRecoveredCostMinorOfReturnCredits(){
        addRelationScalarAggregate("stdDevPopRecoveredCostMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.REFUND_STATUS_PROPERTY, ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationRecoveredCostMinorOfReturnCredits", null, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public RefundStatusRequest<T> squareRootOfPopulationStandardDeviationRecoveredCostMinorOfReturnCreditsAs(String name){
        return squareRootOfPopulationStandardDeviationRecoveredCostMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public RefundStatusRequest<T> squareRootOfPopulationStandardDeviationRecoveredCostMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.REFUND_STATUS_PROPERTY,
            ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationRecoveredCostMinorOfReturnCreditsAs", name, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public RefundStatusRequest<T> sampleVarianceRecoveredCostMinorOfReturnCredits(){
        addRelationScalarAggregate("varSampRecoveredCostMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.REFUND_STATUS_PROPERTY, ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceRecoveredCostMinorOfReturnCredits", null, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public RefundStatusRequest<T> sampleVarianceRecoveredCostMinorOfReturnCreditsAs(String name){
        return sampleVarianceRecoveredCostMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public RefundStatusRequest<T> sampleVarianceRecoveredCostMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.REFUND_STATUS_PROPERTY,
            ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceRecoveredCostMinorOfReturnCreditsAs", name, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public RefundStatusRequest<T> samplePopulationVarianceRecoveredCostMinorOfReturnCredits(){
        addRelationScalarAggregate("varPopRecoveredCostMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.REFUND_STATUS_PROPERTY, ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceRecoveredCostMinorOfReturnCredits", null, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public RefundStatusRequest<T> samplePopulationVarianceRecoveredCostMinorOfReturnCreditsAs(String name){
        return samplePopulationVarianceRecoveredCostMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public RefundStatusRequest<T> samplePopulationVarianceRecoveredCostMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.REFUND_STATUS_PROPERTY,
            ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceRecoveredCostMinorOfReturnCreditsAs", name, RefundStatus.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

   public RefundStatusRequest<T> facetByRetailGroupAs(String facetName, RetailGroupRequest retailGroup){
       return facetByRetailGroupAs(facetName, retailGroup, true);
   }

   public RefundStatusRequest<T> facetByRetailGroupAs(String facetName, RetailGroupRequest retailGroup, boolean includeAllFacets){
       addFacet(facetName, RefundStatus.RETAIL_GROUP_PROPERTY, retailGroup, includeAllFacets,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.FACET, "facetByRetailGroupAs", facetName, RefundStatus.RETAIL_GROUP_PROPERTY));
       return this;
   }


    /**
     * get topN records
     * @param topN  records number
     */
    public RefundStatusRequest<T> top(int topN) {
        super.top(topN);
        return this;
    }

    /** Cross-runtime bounded-query alias. */
    public RefundStatusRequest<T> limit(int limit) {
        return top(limit);
    }

    /**
     * get records from offset(inclusive) to offset+size(exclusive)
     * @param offset record offset
     * @param size records number
     */
    public RefundStatusRequest<T> offset(int offset, int size) {
        super.offset(offset, size);
        return this;
    }

    /**
     * retrieve all records
     */
    public RefundStatusRequest<T> unlimited() {
        super.unlimited();
        return this;
    }

    /**
     * get records of one page
     * @param pageNumber page number(1-based)
     * @param pageSize page size
     */
    public RefundStatusRequest<T> page(int pageNumber, int pageSize) {
        int offset = (pageNumber - 1) * pageSize;
        return offset(offset, pageSize);
   }

    /**
     * get records of one page, default page size is 10
     * @param pageNumber page number(1-based)
     */
    public RefundStatusRequest<T> page(int pageNumber) {
        return page(pageNumber, 10);
   }
}