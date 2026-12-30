
package com.example.retailinsightservice.salesline;

import com.example.retailinsightservice.Q;
import com.example.retailinsightservice.returncredit.ReturnCredit;
import com.example.retailinsightservice.returncredit.ReturnCreditRequest;
import com.example.retailinsightservice.salesorder.SalesOrder;
import com.example.retailinsightservice.salesorder.SalesOrderRequest;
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

public class SalesLineRequest<T extends SalesLine> extends BaseRequest<T> {

    /**
     * @deprecated AI agents and business code must use the generated Q facade
     *             instead of constructing request builders directly.
     */
    @Deprecated
    @SuppressWarnings("unchecked")
    public SalesLineRequest(Class<T> returnType){
        this(returnType, () -> (T) new SalesLine());
    }

    protected SalesLineRequest(Class<T> returnType, java.util.function.Supplier<? extends T> factory){
        super(returnType, factory);
        selectId();
        selectVersion();
    }

    public SalesLineRequest<T> comment(String comment){
         super.internalComment(comment);
         return this;
    }

    /** Independent query graph; ordinary roll-up handles remain live. */
    @Override
    @SuppressWarnings("unchecked")
    public SalesLineRequest<T> copy(){
        return (SalesLineRequest<T>) super.copy();
    }

    @Override
    @SuppressWarnings("unchecked")
    protected io.teaql.core.BaseRequest<T> internalCopyTarget(){
        return new SalesLineRequest<>((Class<T>) returnType(), this::internalNewEntity);
    }

    // purpose() 继承自 BaseRequest，返回 ExecutableRequest（终结方法）

    public SalesLineRequest<T> returnType(Class<? extends T> returnType){
        super.setReturnType(returnType);
        return this;
    }

    public SalesLineRequest<T> enableAggregationCache(long cacheExpiredMillis){
        super.enableAggregationCache();
        super.aggregateCacheTime(cacheExpiredMillis);
        return this;
    }

    public SalesLineRequest<T> enableAggregationCache(){
        return enableAggregationCache(0l);
    }


    public SalesLineRequest<T> propagateAggregationCache(long cacheExpiredMillis){
        super.propagateAggregationCache(cacheExpiredMillis);
        return this;
    }

    /**
     * Accept best-effort stateful seek optimization for browsing consecutive pages.
     * Do not use this for business processing that must visit every row exactly once.
     */
    public SalesLineRequest<T> optimizeForContinuousPageFetch(){
        super.optimizeForContinuousPageFetch();
        return this;
    }

    public SalesLineRequest<T> optimizeForContinuousPageFetch(String namespace, int ttlSeconds){
        super.optimizeForContinuousPageFetch(namespace, ttlSeconds);
        return this;
    }

    public SalesLineRequest<T> optimizePaginationWithIdSet(){
        super.optimizePaginationWithIdSet();
        return this;
    }

    public SalesLineRequest<T> optimizePaginationWithIdSet(
            String namespace, int ttlSeconds, int maxIds){
        super.optimizePaginationWithIdSet(namespace, ttlSeconds, maxIds);
        return this;
    }

    public SalesLineRequest<T> topNProbeParentThreshold(int threshold){
        super.topNProbeParentThreshold(threshold);
        return this;
    }

    public SalesLineRequest<T> appendSearchCriteria(SearchCriteria searchCriteria){
        return (SalesLineRequest<T>)super.appendSearchCriteria(searchCriteria);
    }

    public SalesLineRequest<T> filter(String property1, Operator operator, String property2){
        return appendSearchCriteria(new TwoOperatorCriteria(operator, new PropertyReference(property1), new PropertyReference(property2)));
    }


    public SalesLineRequest<T> matchingAnyOf(SalesLineRequest salesLine){
        super.internalMatchAny(salesLine);
        return this;
    }

    public SalesLineRequest<T> matchingIdsOf(SalesLineRequest<?> request){
        Objects.requireNonNull(request, "matching request");
        return appendSearchCriteria(new SubQuerySearchCriteria(
                SalesLine.ID_PROPERTY, request, SalesLine.ID_PROPERTY));
    }

    public SalesLineRequest<T> enhanceChildrenIfNeeded(){
        return this;
    }

    public SalesLineRequest<T> withDeletedRows(){
        super.withDeletedRows();
        return this;
    }

    public SalesLineRequest<T> deletedRowsOnly(){
        super.deletedRowsOnly();
        return this;
    }

    public SalesLineRequest<T> selectSelf(){
        super.selectSelf();
        return selectId().selectSalesOrderIdOnly().selectStockItemIdOnly().selectQuantity().selectUnitPriceMinor().selectDiscountMinor().selectLineAmountMinor().selectUnitCostMinor().selectCreateTime().selectUpdateTime().selectVersion();
    }

    public SalesLineRequest<T> selectSelfFields(){
        return selectSelf();
    }

    public SalesLineRequest<T> selectSelfWithoutParent(){
        selectId();
        selectVersion();
        selectProperty(SalesLine.ID_PROPERTY);
        selectProperty(SalesLine.SALES_ORDER_PROPERTY);
        selectProperty(SalesLine.STOCK_ITEM_PROPERTY);
        selectProperty(SalesLine.QUANTITY_PROPERTY);
        selectProperty(SalesLine.UNIT_PRICE_MINOR_PROPERTY);
        selectProperty(SalesLine.DISCOUNT_MINOR_PROPERTY);
        selectProperty(SalesLine.LINE_AMOUNT_MINOR_PROPERTY);
        selectProperty(SalesLine.UNIT_COST_MINOR_PROPERTY);
        selectProperty(SalesLine.CREATE_TIME_PROPERTY);
        selectProperty(SalesLine.UPDATE_TIME_PROPERTY);
        selectProperty(SalesLine.VERSION_PROPERTY);
        return this;
    }

    public SalesLineRequest<T> selectAll(){
        super.selectAll();
        return selectId().selectSalesOrder().selectStockItem().selectQuantity().selectUnitPriceMinor().selectDiscountMinor().selectLineAmountMinor().selectUnitCostMinor().selectCreateTime().selectUpdateTime().selectVersion();
    }

    public SalesLineRequest<T> selectChildren(){
        super.selectAny();
        selectReturnCreditList();
        return selectId().selectSalesOrder().selectStockItem().selectQuantity().selectUnitPriceMinor().selectDiscountMinor().selectLineAmountMinor().selectUnitCostMinor().selectCreateTime().selectUpdateTime().selectVersion();
    }


    public SalesLineRequest<T> selectId(){
       selectProperty(SalesLine.ID_PROPERTY);
       return this;
    }

    /**
     * fill the id with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  id) to fetch id property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public SalesLineRequest<T> unselectId(){
       unselectProperty(SalesLine.ID_PROPERTY);
       return this;
    }
    public SalesLineRequest<T> selectSalesOrderIdOnly(){
       selectProperty(SalesLine.SALES_ORDER_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> selectSalesOrder(){
        return selectSalesOrderWith(Q.salesOrders().unlimited().selectSelf());
    }

    public SalesLineRequest<T> selectSalesOrderWith(SalesOrderRequest salesOrder){
       selectProperty(SalesLine.SALES_ORDER_PROPERTY);
       enhanceRelation(SalesLine.SALES_ORDER_PROPERTY, salesOrder,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectSalesOrderWith", null, SalesLine.SALES_ORDER_PROPERTY));
       return this;
    }

    public SalesLineRequest<T> unselectSalesOrder(){
       unselectProperty(SalesLine.SALES_ORDER_PROPERTY);
       return this;
    }
    public SalesLineRequest<T> selectStockItemIdOnly(){
       selectProperty(SalesLine.STOCK_ITEM_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> selectStockItem(){
        return selectStockItemWith(Q.stockItems().unlimited().selectSelf());
    }

    public SalesLineRequest<T> selectStockItemWith(StockItemRequest stockItem){
       selectProperty(SalesLine.STOCK_ITEM_PROPERTY);
       enhanceRelation(SalesLine.STOCK_ITEM_PROPERTY, stockItem,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectStockItemWith", null, SalesLine.STOCK_ITEM_PROPERTY));
       return this;
    }

    public SalesLineRequest<T> unselectStockItem(){
       unselectProperty(SalesLine.STOCK_ITEM_PROPERTY);
       return this;
    }
    public SalesLineRequest<T> selectQuantity(){
       selectProperty(SalesLine.QUANTITY_PROPERTY);
       return this;
    }

    /**
     * fill the quantity with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  quantity) to fetch quantity property.
     * @param rawSqlSegment  customized rawSqlSegment
     */


    /**
     * fill the quantity with customized aggrFunction, TEAQL uses ({aggrFunction}(quantity) AS quantity to fetch quantity property.
     * @param aggrFunction  aggrFunction
     */
    public SalesLineRequest<T> selectQuantity(AggrFunction aggrFunction){
       selectProperty(SalesLine.QUANTITY_PROPERTY, aggrFunction);
       return this;
    }


    public SalesLineRequest<T> unselectQuantity(){
       unselectProperty(SalesLine.QUANTITY_PROPERTY);
       return this;
    }
    public SalesLineRequest<T> selectUnitPriceMinor(){
       selectProperty(SalesLine.UNIT_PRICE_MINOR_PROPERTY);
       return this;
    }

    /**
     * fill the unitPriceMinor with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  unitPriceMinor) to fetch unitPriceMinor property.
     * @param rawSqlSegment  customized rawSqlSegment
     */


    /**
     * fill the unitPriceMinor with customized aggrFunction, TEAQL uses ({aggrFunction}(unitPriceMinor) AS unitPriceMinor to fetch unitPriceMinor property.
     * @param aggrFunction  aggrFunction
     */
    public SalesLineRequest<T> selectUnitPriceMinor(AggrFunction aggrFunction){
       selectProperty(SalesLine.UNIT_PRICE_MINOR_PROPERTY, aggrFunction);
       return this;
    }


    public SalesLineRequest<T> unselectUnitPriceMinor(){
       unselectProperty(SalesLine.UNIT_PRICE_MINOR_PROPERTY);
       return this;
    }
    public SalesLineRequest<T> selectDiscountMinor(){
       selectProperty(SalesLine.DISCOUNT_MINOR_PROPERTY);
       return this;
    }

    /**
     * fill the discountMinor with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  discountMinor) to fetch discountMinor property.
     * @param rawSqlSegment  customized rawSqlSegment
     */


    /**
     * fill the discountMinor with customized aggrFunction, TEAQL uses ({aggrFunction}(discountMinor) AS discountMinor to fetch discountMinor property.
     * @param aggrFunction  aggrFunction
     */
    public SalesLineRequest<T> selectDiscountMinor(AggrFunction aggrFunction){
       selectProperty(SalesLine.DISCOUNT_MINOR_PROPERTY, aggrFunction);
       return this;
    }


    public SalesLineRequest<T> unselectDiscountMinor(){
       unselectProperty(SalesLine.DISCOUNT_MINOR_PROPERTY);
       return this;
    }
    public SalesLineRequest<T> selectLineAmountMinor(){
       selectProperty(SalesLine.LINE_AMOUNT_MINOR_PROPERTY);
       return this;
    }

    /**
     * fill the lineAmountMinor with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  lineAmountMinor) to fetch lineAmountMinor property.
     * @param rawSqlSegment  customized rawSqlSegment
     */


    /**
     * fill the lineAmountMinor with customized aggrFunction, TEAQL uses ({aggrFunction}(lineAmountMinor) AS lineAmountMinor to fetch lineAmountMinor property.
     * @param aggrFunction  aggrFunction
     */
    public SalesLineRequest<T> selectLineAmountMinor(AggrFunction aggrFunction){
       selectProperty(SalesLine.LINE_AMOUNT_MINOR_PROPERTY, aggrFunction);
       return this;
    }


    public SalesLineRequest<T> unselectLineAmountMinor(){
       unselectProperty(SalesLine.LINE_AMOUNT_MINOR_PROPERTY);
       return this;
    }
    public SalesLineRequest<T> selectUnitCostMinor(){
       selectProperty(SalesLine.UNIT_COST_MINOR_PROPERTY);
       return this;
    }

    /**
     * fill the unitCostMinor with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  unitCostMinor) to fetch unitCostMinor property.
     * @param rawSqlSegment  customized rawSqlSegment
     */


    /**
     * fill the unitCostMinor with customized aggrFunction, TEAQL uses ({aggrFunction}(unitCostMinor) AS unitCostMinor to fetch unitCostMinor property.
     * @param aggrFunction  aggrFunction
     */
    public SalesLineRequest<T> selectUnitCostMinor(AggrFunction aggrFunction){
       selectProperty(SalesLine.UNIT_COST_MINOR_PROPERTY, aggrFunction);
       return this;
    }


    public SalesLineRequest<T> unselectUnitCostMinor(){
       unselectProperty(SalesLine.UNIT_COST_MINOR_PROPERTY);
       return this;
    }
    public SalesLineRequest<T> selectCreateTime(){
       selectProperty(SalesLine.CREATE_TIME_PROPERTY);
       return this;
    }

    /**
     * fill the createTime with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  createTime) to fetch createTime property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public SalesLineRequest<T> unselectCreateTime(){
       unselectProperty(SalesLine.CREATE_TIME_PROPERTY);
       return this;
    }
    public SalesLineRequest<T> selectUpdateTime(){
       selectProperty(SalesLine.UPDATE_TIME_PROPERTY);
       return this;
    }

    /**
     * fill the updateTime with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  updateTime) to fetch updateTime property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public SalesLineRequest<T> unselectUpdateTime(){
       unselectProperty(SalesLine.UPDATE_TIME_PROPERTY);
       return this;
    }
    public SalesLineRequest<T> selectVersion(){
       selectProperty(SalesLine.VERSION_PROPERTY);
       return this;
    }

    /**
     * fill the version with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  version) to fetch version property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public SalesLineRequest<T> unselectVersion(){
       unselectProperty(SalesLine.VERSION_PROPERTY);
       return this;
    }
    public SalesLineRequest<T> selectReturnCreditList(){
       return selectReturnCreditListWith(Q.returnCredits().selectSelf());
    }

    public SalesLineRequest<T> selectReturnCreditListWith(ReturnCreditRequest returnCreditList){
       enhanceRelation(SalesLine.RETURN_CREDIT_LIST_PROPERTY, returnCreditList,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectReturnCreditListWith", null, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
       return this;
    }

    public SalesLineRequest<T> withId(Operator operator, Object... values){
       return appendSearchCriteria(createIdCriteria(operator, values));
    }

    public SearchCriteria createIdCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesLine.ID_PROPERTY, operator, values);
    }

    public SalesLineRequest<T> withIdIsNot(Long id){
       return withId(Operator.NOT_EQUAL, id);
    }

    public SalesLineRequest<T> withIdIn(Long... id){
       return withId(Operator.IN, (Object[])id);
    }

    public SalesLineRequest<T> withIdNotIn(Long... id){
       return withId(Operator.NOT_IN, (Object[])id);
    }
    public SalesLineRequest<T> withIdIs(Long id){
       return withId(Operator.EQUAL, id);
    }



    public SalesLineRequest<T> filterBySalesOrder(SalesOrder... salesOrder){
      if (salesOrder == null || salesOrder.length == 0) {
        throw new IllegalArgumentException("filterBySalesOrder parameter salesOrder cannot be empty");
      }
      return appendSearchCriteria(createSalesOrderCriteria(Operator.EQUAL, (Object[])salesOrder));
    }

    public SalesLineRequest<T> withSalesOrder(Operator operator, Object... values){
       return appendSearchCriteria(createSalesOrderCriteria(operator, values));
    }

    public SalesLineRequest<T> withSalesOrderIsUnknown(){
       return withSalesOrder(Operator.IS_NULL);
    }

    public SalesLineRequest<T> withSalesOrderIsKnown(){
       return withSalesOrder(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createSalesOrderCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesLine.SALES_ORDER_PROPERTY, operator, values);
    }

    public SalesLineRequest<T> filterBySalesOrder(Long salesOrder){
      if(salesOrder == null){
         return this;
      }
      return withSalesOrder(Operator.EQUAL, salesOrder);
    }
    public SalesLineRequest<T> withSalesOrderMatching(SalesOrderRequest salesOrder){
       return appendSearchCriteria(new SubQuerySearchCriteria(SalesLine.SALES_ORDER_PROPERTY, salesOrder, SalesOrder.ID_PROPERTY));
    }

    public SalesLineRequest<T> withoutSalesOrderMatching(SalesOrderRequest salesOrder){
       return appendSearchCriteria(SearchCriteria.not(
           new SubQuerySearchCriteria(SalesLine.SALES_ORDER_PROPERTY, salesOrder, SalesOrder.ID_PROPERTY)));
    }

    public SalesLineRequest<T> filterByStockItem(StockItem... stockItem){
      if (stockItem == null || stockItem.length == 0) {
        throw new IllegalArgumentException("filterByStockItem parameter stockItem cannot be empty");
      }
      return appendSearchCriteria(createStockItemCriteria(Operator.EQUAL, (Object[])stockItem));
    }

    public SalesLineRequest<T> withStockItem(Operator operator, Object... values){
       return appendSearchCriteria(createStockItemCriteria(operator, values));
    }

    public SalesLineRequest<T> withStockItemIsUnknown(){
       return withStockItem(Operator.IS_NULL);
    }

    public SalesLineRequest<T> withStockItemIsKnown(){
       return withStockItem(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createStockItemCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesLine.STOCK_ITEM_PROPERTY, operator, values);
    }

    public SalesLineRequest<T> filterByStockItem(Long stockItem){
      if(stockItem == null){
         return this;
      }
      return withStockItem(Operator.EQUAL, stockItem);
    }
    public SalesLineRequest<T> withStockItemMatching(StockItemRequest stockItem){
       return appendSearchCriteria(new SubQuerySearchCriteria(SalesLine.STOCK_ITEM_PROPERTY, stockItem, StockItem.ID_PROPERTY));
    }

    public SalesLineRequest<T> withoutStockItemMatching(StockItemRequest stockItem){
       return appendSearchCriteria(SearchCriteria.not(
           new SubQuerySearchCriteria(SalesLine.STOCK_ITEM_PROPERTY, stockItem, StockItem.ID_PROPERTY)));
    }

    public SalesLineRequest<T> filterByQuantity(Integer... quantity){
      if (quantity == null || quantity.length == 0) {
        throw new IllegalArgumentException("filterByQuantity parameter quantity cannot be empty");
      }
      return appendSearchCriteria(createQuantityCriteria(Operator.EQUAL, (Object[])quantity));
    }

    public SalesLineRequest<T> withQuantity(Operator operator, Object... values){
       return appendSearchCriteria(createQuantityCriteria(operator, values));
    }

    public SalesLineRequest<T> withQuantityIsUnknown(){
       return withQuantity(Operator.IS_NULL);
    }

    public SalesLineRequest<T> withQuantityIsKnown(){
       return withQuantity(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createQuantityCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesLine.QUANTITY_PROPERTY, operator, values);
    }

    public SalesLineRequest<T> withQuantityIs(Integer quantity){
       return withQuantity(Operator.EQUAL, quantity);
    }

    public SalesLineRequest<T> withQuantityIsNot(Integer quantity){
       return withQuantity(Operator.NOT_EQUAL, quantity);
    }

    public SalesLineRequest<T> withQuantityIn(Integer... quantity){
       return withQuantity(Operator.IN, (Object[])quantity);
    }

    public SalesLineRequest<T> withQuantityNotIn(Integer... quantity){
       return withQuantity(Operator.NOT_IN, (Object[])quantity);
    }
    public SalesLineRequest<T> withQuantityGreaterThan(Integer quantity){
       return withQuantity(Operator.GREATER_THAN, quantity);
    }

    public SalesLineRequest<T> withQuantityGreaterThanOrEqualTo(Integer quantity){
       return withQuantity(Operator.GREATER_THAN_OR_EQUAL, quantity);
    }

    public SalesLineRequest<T> withQuantityLessThan(Integer quantity){
       return withQuantity(Operator.LESS_THAN, quantity);
    }

    public SalesLineRequest<T> withQuantityLessThanOrEqualTo(Integer quantity){
       return withQuantity(Operator.LESS_THAN_OR_EQUAL, quantity);
    }

    public SalesLineRequest<T> withQuantityBetween(Integer startOfQuantity, Integer endOfQuantity){
       return withQuantity(Operator.BETWEEN, startOfQuantity, endOfQuantity);
    }



    public SalesLineRequest<T> filterByUnitPriceMinor(Integer... unitPriceMinor){
      if (unitPriceMinor == null || unitPriceMinor.length == 0) {
        throw new IllegalArgumentException("filterByUnitPriceMinor parameter unitPriceMinor cannot be empty");
      }
      return appendSearchCriteria(createUnitPriceMinorCriteria(Operator.EQUAL, (Object[])unitPriceMinor));
    }

    public SalesLineRequest<T> withUnitPriceMinor(Operator operator, Object... values){
       return appendSearchCriteria(createUnitPriceMinorCriteria(operator, values));
    }

    public SalesLineRequest<T> withUnitPriceMinorIsUnknown(){
       return withUnitPriceMinor(Operator.IS_NULL);
    }

    public SalesLineRequest<T> withUnitPriceMinorIsKnown(){
       return withUnitPriceMinor(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createUnitPriceMinorCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesLine.UNIT_PRICE_MINOR_PROPERTY, operator, values);
    }

    public SalesLineRequest<T> withUnitPriceMinorIs(Integer unitPriceMinor){
       return withUnitPriceMinor(Operator.EQUAL, unitPriceMinor);
    }

    public SalesLineRequest<T> withUnitPriceMinorIsNot(Integer unitPriceMinor){
       return withUnitPriceMinor(Operator.NOT_EQUAL, unitPriceMinor);
    }

    public SalesLineRequest<T> withUnitPriceMinorIn(Integer... unitPriceMinor){
       return withUnitPriceMinor(Operator.IN, (Object[])unitPriceMinor);
    }

    public SalesLineRequest<T> withUnitPriceMinorNotIn(Integer... unitPriceMinor){
       return withUnitPriceMinor(Operator.NOT_IN, (Object[])unitPriceMinor);
    }
    public SalesLineRequest<T> withUnitPriceMinorGreaterThan(Integer unitPriceMinor){
       return withUnitPriceMinor(Operator.GREATER_THAN, unitPriceMinor);
    }

    public SalesLineRequest<T> withUnitPriceMinorGreaterThanOrEqualTo(Integer unitPriceMinor){
       return withUnitPriceMinor(Operator.GREATER_THAN_OR_EQUAL, unitPriceMinor);
    }

    public SalesLineRequest<T> withUnitPriceMinorLessThan(Integer unitPriceMinor){
       return withUnitPriceMinor(Operator.LESS_THAN, unitPriceMinor);
    }

    public SalesLineRequest<T> withUnitPriceMinorLessThanOrEqualTo(Integer unitPriceMinor){
       return withUnitPriceMinor(Operator.LESS_THAN_OR_EQUAL, unitPriceMinor);
    }

    public SalesLineRequest<T> withUnitPriceMinorBetween(Integer startOfUnitPriceMinor, Integer endOfUnitPriceMinor){
       return withUnitPriceMinor(Operator.BETWEEN, startOfUnitPriceMinor, endOfUnitPriceMinor);
    }



    public SalesLineRequest<T> filterByDiscountMinor(Integer... discountMinor){
      if (discountMinor == null || discountMinor.length == 0) {
        throw new IllegalArgumentException("filterByDiscountMinor parameter discountMinor cannot be empty");
      }
      return appendSearchCriteria(createDiscountMinorCriteria(Operator.EQUAL, (Object[])discountMinor));
    }

    public SalesLineRequest<T> withDiscountMinor(Operator operator, Object... values){
       return appendSearchCriteria(createDiscountMinorCriteria(operator, values));
    }

    public SalesLineRequest<T> withDiscountMinorIsUnknown(){
       return withDiscountMinor(Operator.IS_NULL);
    }

    public SalesLineRequest<T> withDiscountMinorIsKnown(){
       return withDiscountMinor(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createDiscountMinorCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesLine.DISCOUNT_MINOR_PROPERTY, operator, values);
    }

    public SalesLineRequest<T> withDiscountMinorIs(Integer discountMinor){
       return withDiscountMinor(Operator.EQUAL, discountMinor);
    }

    public SalesLineRequest<T> withDiscountMinorIsNot(Integer discountMinor){
       return withDiscountMinor(Operator.NOT_EQUAL, discountMinor);
    }

    public SalesLineRequest<T> withDiscountMinorIn(Integer... discountMinor){
       return withDiscountMinor(Operator.IN, (Object[])discountMinor);
    }

    public SalesLineRequest<T> withDiscountMinorNotIn(Integer... discountMinor){
       return withDiscountMinor(Operator.NOT_IN, (Object[])discountMinor);
    }
    public SalesLineRequest<T> withDiscountMinorGreaterThan(Integer discountMinor){
       return withDiscountMinor(Operator.GREATER_THAN, discountMinor);
    }

    public SalesLineRequest<T> withDiscountMinorGreaterThanOrEqualTo(Integer discountMinor){
       return withDiscountMinor(Operator.GREATER_THAN_OR_EQUAL, discountMinor);
    }

    public SalesLineRequest<T> withDiscountMinorLessThan(Integer discountMinor){
       return withDiscountMinor(Operator.LESS_THAN, discountMinor);
    }

    public SalesLineRequest<T> withDiscountMinorLessThanOrEqualTo(Integer discountMinor){
       return withDiscountMinor(Operator.LESS_THAN_OR_EQUAL, discountMinor);
    }

    public SalesLineRequest<T> withDiscountMinorBetween(Integer startOfDiscountMinor, Integer endOfDiscountMinor){
       return withDiscountMinor(Operator.BETWEEN, startOfDiscountMinor, endOfDiscountMinor);
    }



    public SalesLineRequest<T> filterByLineAmountMinor(Integer... lineAmountMinor){
      if (lineAmountMinor == null || lineAmountMinor.length == 0) {
        throw new IllegalArgumentException("filterByLineAmountMinor parameter lineAmountMinor cannot be empty");
      }
      return appendSearchCriteria(createLineAmountMinorCriteria(Operator.EQUAL, (Object[])lineAmountMinor));
    }

    public SalesLineRequest<T> withLineAmountMinor(Operator operator, Object... values){
       return appendSearchCriteria(createLineAmountMinorCriteria(operator, values));
    }

    public SalesLineRequest<T> withLineAmountMinorIsUnknown(){
       return withLineAmountMinor(Operator.IS_NULL);
    }

    public SalesLineRequest<T> withLineAmountMinorIsKnown(){
       return withLineAmountMinor(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createLineAmountMinorCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesLine.LINE_AMOUNT_MINOR_PROPERTY, operator, values);
    }

    public SalesLineRequest<T> withLineAmountMinorIs(Integer lineAmountMinor){
       return withLineAmountMinor(Operator.EQUAL, lineAmountMinor);
    }

    public SalesLineRequest<T> withLineAmountMinorIsNot(Integer lineAmountMinor){
       return withLineAmountMinor(Operator.NOT_EQUAL, lineAmountMinor);
    }

    public SalesLineRequest<T> withLineAmountMinorIn(Integer... lineAmountMinor){
       return withLineAmountMinor(Operator.IN, (Object[])lineAmountMinor);
    }

    public SalesLineRequest<T> withLineAmountMinorNotIn(Integer... lineAmountMinor){
       return withLineAmountMinor(Operator.NOT_IN, (Object[])lineAmountMinor);
    }
    public SalesLineRequest<T> withLineAmountMinorGreaterThan(Integer lineAmountMinor){
       return withLineAmountMinor(Operator.GREATER_THAN, lineAmountMinor);
    }

    public SalesLineRequest<T> withLineAmountMinorGreaterThanOrEqualTo(Integer lineAmountMinor){
       return withLineAmountMinor(Operator.GREATER_THAN_OR_EQUAL, lineAmountMinor);
    }

    public SalesLineRequest<T> withLineAmountMinorLessThan(Integer lineAmountMinor){
       return withLineAmountMinor(Operator.LESS_THAN, lineAmountMinor);
    }

    public SalesLineRequest<T> withLineAmountMinorLessThanOrEqualTo(Integer lineAmountMinor){
       return withLineAmountMinor(Operator.LESS_THAN_OR_EQUAL, lineAmountMinor);
    }

    public SalesLineRequest<T> withLineAmountMinorBetween(Integer startOfLineAmountMinor, Integer endOfLineAmountMinor){
       return withLineAmountMinor(Operator.BETWEEN, startOfLineAmountMinor, endOfLineAmountMinor);
    }



    public SalesLineRequest<T> filterByUnitCostMinor(Integer... unitCostMinor){
      if (unitCostMinor == null || unitCostMinor.length == 0) {
        throw new IllegalArgumentException("filterByUnitCostMinor parameter unitCostMinor cannot be empty");
      }
      return appendSearchCriteria(createUnitCostMinorCriteria(Operator.EQUAL, (Object[])unitCostMinor));
    }

    public SalesLineRequest<T> withUnitCostMinor(Operator operator, Object... values){
       return appendSearchCriteria(createUnitCostMinorCriteria(operator, values));
    }

    public SalesLineRequest<T> withUnitCostMinorIsUnknown(){
       return withUnitCostMinor(Operator.IS_NULL);
    }

    public SalesLineRequest<T> withUnitCostMinorIsKnown(){
       return withUnitCostMinor(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createUnitCostMinorCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesLine.UNIT_COST_MINOR_PROPERTY, operator, values);
    }

    public SalesLineRequest<T> withUnitCostMinorIs(Integer unitCostMinor){
       return withUnitCostMinor(Operator.EQUAL, unitCostMinor);
    }

    public SalesLineRequest<T> withUnitCostMinorIsNot(Integer unitCostMinor){
       return withUnitCostMinor(Operator.NOT_EQUAL, unitCostMinor);
    }

    public SalesLineRequest<T> withUnitCostMinorIn(Integer... unitCostMinor){
       return withUnitCostMinor(Operator.IN, (Object[])unitCostMinor);
    }

    public SalesLineRequest<T> withUnitCostMinorNotIn(Integer... unitCostMinor){
       return withUnitCostMinor(Operator.NOT_IN, (Object[])unitCostMinor);
    }
    public SalesLineRequest<T> withUnitCostMinorGreaterThan(Integer unitCostMinor){
       return withUnitCostMinor(Operator.GREATER_THAN, unitCostMinor);
    }

    public SalesLineRequest<T> withUnitCostMinorGreaterThanOrEqualTo(Integer unitCostMinor){
       return withUnitCostMinor(Operator.GREATER_THAN_OR_EQUAL, unitCostMinor);
    }

    public SalesLineRequest<T> withUnitCostMinorLessThan(Integer unitCostMinor){
       return withUnitCostMinor(Operator.LESS_THAN, unitCostMinor);
    }

    public SalesLineRequest<T> withUnitCostMinorLessThanOrEqualTo(Integer unitCostMinor){
       return withUnitCostMinor(Operator.LESS_THAN_OR_EQUAL, unitCostMinor);
    }

    public SalesLineRequest<T> withUnitCostMinorBetween(Integer startOfUnitCostMinor, Integer endOfUnitCostMinor){
       return withUnitCostMinor(Operator.BETWEEN, startOfUnitCostMinor, endOfUnitCostMinor);
    }



    public SalesLineRequest<T> filterByCreateTime(LocalDateTime... createTime){
      if (createTime == null || createTime.length == 0) {
        throw new IllegalArgumentException("filterByCreateTime parameter createTime cannot be empty");
      }
      return appendSearchCriteria(createCreateTimeCriteria(Operator.EQUAL, (Object[])createTime));
    }

    public SalesLineRequest<T> withCreateTime(Operator operator, Object... values){
       return appendSearchCriteria(createCreateTimeCriteria(operator, values));
    }

    public SalesLineRequest<T> withCreateTimeIsUnknown(){
       return withCreateTime(Operator.IS_NULL);
    }

    public SalesLineRequest<T> withCreateTimeIsKnown(){
       return withCreateTime(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createCreateTimeCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesLine.CREATE_TIME_PROPERTY, operator, values);
    }

    public SalesLineRequest<T> withCreateTimeIs(LocalDateTime createTime){
       return withCreateTime(Operator.EQUAL, createTime);
    }

    public SalesLineRequest<T> withCreateTimeIsNot(LocalDateTime createTime){
       return withCreateTime(Operator.NOT_EQUAL, createTime);
    }

    public SalesLineRequest<T> withCreateTimeIn(LocalDateTime... createTime){
       return withCreateTime(Operator.IN, (Object[])createTime);
    }

    public SalesLineRequest<T> withCreateTimeNotIn(LocalDateTime... createTime){
       return withCreateTime(Operator.NOT_IN, (Object[])createTime);
    }
    public SalesLineRequest<T> withCreateTimeGreaterThan(LocalDateTime createTime){
       return withCreateTime(Operator.GREATER_THAN, createTime);
    }

    public SalesLineRequest<T> withCreateTimeGreaterThanOrEqualTo(LocalDateTime createTime){
       return withCreateTime(Operator.GREATER_THAN_OR_EQUAL, createTime);
    }

    public SalesLineRequest<T> withCreateTimeLessThan(LocalDateTime createTime){
       return withCreateTime(Operator.LESS_THAN, createTime);
    }

    public SalesLineRequest<T> withCreateTimeLessThanOrEqualTo(LocalDateTime createTime){
       return withCreateTime(Operator.LESS_THAN_OR_EQUAL, createTime);
    }

    public SalesLineRequest<T> withCreateTimeBetween(LocalDateTime startOfCreateTime, LocalDateTime endOfCreateTime){
       return withCreateTime(Operator.BETWEEN, startOfCreateTime, endOfCreateTime);
    }
    public SalesLineRequest<T> withCreateTimeBefore(LocalDateTime createTime){
       return withCreateTime(Operator.LESS_THAN, createTime);
    }

    public SalesLineRequest<T> withCreateTimeBefore(Date createTime){
       return withCreateTime(Operator.LESS_THAN, createTime);
    }

    public SalesLineRequest<T> withCreateTimeAfter(LocalDateTime createTime){
       return withCreateTime(Operator.GREATER_THAN, createTime);
    }

    public SalesLineRequest<T> withCreateTimeAfter(Date createTime){
       return withCreateTime(Operator.GREATER_THAN, createTime);
    }

    public SalesLineRequest<T> withCreateTimeBetween(Date startOfCreateTime, Date endOfCreateTime){
       return withCreateTime(Operator.BETWEEN, startOfCreateTime, endOfCreateTime);
    }




    public SalesLineRequest<T> filterByUpdateTime(LocalDateTime... updateTime){
      if (updateTime == null || updateTime.length == 0) {
        throw new IllegalArgumentException("filterByUpdateTime parameter updateTime cannot be empty");
      }
      return appendSearchCriteria(createUpdateTimeCriteria(Operator.EQUAL, (Object[])updateTime));
    }

    public SalesLineRequest<T> withUpdateTime(Operator operator, Object... values){
       return appendSearchCriteria(createUpdateTimeCriteria(operator, values));
    }

    public SalesLineRequest<T> withUpdateTimeIsUnknown(){
       return withUpdateTime(Operator.IS_NULL);
    }

    public SalesLineRequest<T> withUpdateTimeIsKnown(){
       return withUpdateTime(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createUpdateTimeCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesLine.UPDATE_TIME_PROPERTY, operator, values);
    }

    public SalesLineRequest<T> withUpdateTimeIs(LocalDateTime updateTime){
       return withUpdateTime(Operator.EQUAL, updateTime);
    }

    public SalesLineRequest<T> withUpdateTimeIsNot(LocalDateTime updateTime){
       return withUpdateTime(Operator.NOT_EQUAL, updateTime);
    }

    public SalesLineRequest<T> withUpdateTimeIn(LocalDateTime... updateTime){
       return withUpdateTime(Operator.IN, (Object[])updateTime);
    }

    public SalesLineRequest<T> withUpdateTimeNotIn(LocalDateTime... updateTime){
       return withUpdateTime(Operator.NOT_IN, (Object[])updateTime);
    }
    public SalesLineRequest<T> withUpdateTimeGreaterThan(LocalDateTime updateTime){
       return withUpdateTime(Operator.GREATER_THAN, updateTime);
    }

    public SalesLineRequest<T> withUpdateTimeGreaterThanOrEqualTo(LocalDateTime updateTime){
       return withUpdateTime(Operator.GREATER_THAN_OR_EQUAL, updateTime);
    }

    public SalesLineRequest<T> withUpdateTimeLessThan(LocalDateTime updateTime){
       return withUpdateTime(Operator.LESS_THAN, updateTime);
    }

    public SalesLineRequest<T> withUpdateTimeLessThanOrEqualTo(LocalDateTime updateTime){
       return withUpdateTime(Operator.LESS_THAN_OR_EQUAL, updateTime);
    }

    public SalesLineRequest<T> withUpdateTimeBetween(LocalDateTime startOfUpdateTime, LocalDateTime endOfUpdateTime){
       return withUpdateTime(Operator.BETWEEN, startOfUpdateTime, endOfUpdateTime);
    }
    public SalesLineRequest<T> withUpdateTimeBefore(LocalDateTime updateTime){
       return withUpdateTime(Operator.LESS_THAN, updateTime);
    }

    public SalesLineRequest<T> withUpdateTimeBefore(Date updateTime){
       return withUpdateTime(Operator.LESS_THAN, updateTime);
    }

    public SalesLineRequest<T> withUpdateTimeAfter(LocalDateTime updateTime){
       return withUpdateTime(Operator.GREATER_THAN, updateTime);
    }

    public SalesLineRequest<T> withUpdateTimeAfter(Date updateTime){
       return withUpdateTime(Operator.GREATER_THAN, updateTime);
    }

    public SalesLineRequest<T> withUpdateTimeBetween(Date startOfUpdateTime, Date endOfUpdateTime){
       return withUpdateTime(Operator.BETWEEN, startOfUpdateTime, endOfUpdateTime);
    }




    public SalesLineRequest<T> filterByVersion(Long... version){
      if (version == null || version.length == 0) {
        throw new IllegalArgumentException("filterByVersion parameter version cannot be empty");
      }
      return appendSearchCriteria(createVersionCriteria(Operator.EQUAL, (Object[])version));
    }

    public SalesLineRequest<T> withVersion(Operator operator, Object... values){
       return appendSearchCriteria(createVersionCriteria(operator, values));
    }

    public SalesLineRequest<T> withVersionIsUnknown(){
       return withVersion(Operator.IS_NULL);
    }

    public SalesLineRequest<T> withVersionIsKnown(){
       return withVersion(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createVersionCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(SalesLine.VERSION_PROPERTY, operator, values);
    }

    public SalesLineRequest<T> withVersionIs(Long version){
       return withVersion(Operator.EQUAL, version);
    }

    public SalesLineRequest<T> withVersionIsNot(Long version){
       return withVersion(Operator.NOT_EQUAL, version);
    }

    public SalesLineRequest<T> withVersionIn(Long... version){
       return withVersion(Operator.IN, (Object[])version);
    }

    public SalesLineRequest<T> withVersionNotIn(Long... version){
       return withVersion(Operator.NOT_IN, (Object[])version);
    }
    public SalesLineRequest<T> withVersionGreaterThan(Long version){
       return withVersion(Operator.GREATER_THAN, version);
    }

    public SalesLineRequest<T> withVersionGreaterThanOrEqualTo(Long version){
       return withVersion(Operator.GREATER_THAN_OR_EQUAL, version);
    }

    public SalesLineRequest<T> withVersionLessThan(Long version){
       return withVersion(Operator.LESS_THAN, version);
    }

    public SalesLineRequest<T> withVersionLessThanOrEqualTo(Long version){
       return withVersion(Operator.LESS_THAN_OR_EQUAL, version);
    }

    public SalesLineRequest<T> withVersionBetween(Long startOfVersion, Long endOfVersion){
       return withVersion(Operator.BETWEEN, startOfVersion, endOfVersion);
    }


    public SalesLineRequest<T> withReturnCreditListMatching(ReturnCreditRequest returnCreditRequest){
        return appendSearchCriteria(new SubQuerySearchCriteria(SalesLine.ID_PROPERTY, returnCreditRequest, ReturnCredit.SALES_LINE_PROPERTY));
    }

    public SalesLineRequest<T> withoutReturnCreditListMatching(ReturnCreditRequest returnCreditRequest){
        return appendSearchCriteria(SearchCriteria.not(new SubQuerySearchCriteria(SalesLine.ID_PROPERTY, returnCreditRequest, ReturnCredit.SALES_LINE_PROPERTY)));
    }

    public SalesLineRequest<T> haveReturnCredits(){
        return withReturnCreditListMatching(Q.returnCredits().unlimited());
    }

    public SalesLineRequest<T> haveNoReturnCredits(){
        return withoutReturnCreditListMatching(Q.returnCredits().unlimited());
    }

    public SalesLineRequest<T> count(){
        super.count();
        setPageCountOperation(io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.NAMED_COUNT, "count", null, null));
        return this;
    }
    public SalesLineRequest<T> countAs(String retName){
        super.count(retName);
        setPageCountOperation(io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.NAMED_COUNT, "countAs", retName, null));
        return this;
    }
    public SalesLineRequest minQuantity(){
        return minQuantityAs(prefix("minOf",SalesLine.QUANTITY_PROPERTY));
    }

    public SalesLineRequest minQuantityAs(String retName){
        super.min(retName, SalesLine.QUANTITY_PROPERTY);
        return this;
    }
    public SalesLineRequest maxQuantity(){
        return maxQuantityAs(prefix("maxOf",SalesLine.QUANTITY_PROPERTY));
    }

    public SalesLineRequest maxQuantityAs(String retName){
        super.max(retName, SalesLine.QUANTITY_PROPERTY);
        return this;
    }
    public SalesLineRequest sumQuantity(){
        return sumQuantityAs(prefix("sumOf",SalesLine.QUANTITY_PROPERTY));
    }

    public SalesLineRequest sumQuantityAs(String retName){
        super.sum(retName, SalesLine.QUANTITY_PROPERTY);
        return this;
    }
    public SalesLineRequest avgQuantity(){
        return avgQuantityAs(prefix("avgOf",SalesLine.QUANTITY_PROPERTY));
    }

    public SalesLineRequest avgQuantityAs(String retName){
        super.avg(retName, SalesLine.QUANTITY_PROPERTY);
        return this;
    }
    public SalesLineRequest standardDeviationQuantity(){
        return standardDeviationQuantityAs(prefix("standardDeviationOf",SalesLine.QUANTITY_PROPERTY));
    }

    public SalesLineRequest standardDeviationQuantityAs(String retName){
        super.standardDeviation(retName, SalesLine.QUANTITY_PROPERTY);
        return this;
    }
    public SalesLineRequest squareRootOfPopulationStandardDeviationQuantity(){
        return squareRootOfPopulationStandardDeviationQuantityAs(prefix("squareRootOfPopulationStandardDeviationOf",SalesLine.QUANTITY_PROPERTY));
    }

    public SalesLineRequest squareRootOfPopulationStandardDeviationQuantityAs(String retName){
        super.squareRootOfPopulationStandardDeviation(retName, SalesLine.QUANTITY_PROPERTY);
        return this;
    }
    public SalesLineRequest sampleVarianceQuantity(){
        return sampleVarianceQuantityAs(prefix("sampleVarianceOf",SalesLine.QUANTITY_PROPERTY));
    }

    public SalesLineRequest sampleVarianceQuantityAs(String retName){
        super.sampleVariance(retName, SalesLine.QUANTITY_PROPERTY);
        return this;
    }
    public SalesLineRequest samplePopulationVarianceQuantity(){
        return samplePopulationVarianceQuantityAs(prefix("samplePopulationVarianceOf",SalesLine.QUANTITY_PROPERTY));
    }

    public SalesLineRequest samplePopulationVarianceQuantityAs(String retName){
        super.samplePopulationVariance(retName, SalesLine.QUANTITY_PROPERTY);
        return this;
    }
    public SalesLineRequest minUnitPriceMinor(){
        return minUnitPriceMinorAs(prefix("minOf",SalesLine.UNIT_PRICE_MINOR_PROPERTY));
    }

    public SalesLineRequest minUnitPriceMinorAs(String retName){
        super.min(retName, SalesLine.UNIT_PRICE_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest maxUnitPriceMinor(){
        return maxUnitPriceMinorAs(prefix("maxOf",SalesLine.UNIT_PRICE_MINOR_PROPERTY));
    }

    public SalesLineRequest maxUnitPriceMinorAs(String retName){
        super.max(retName, SalesLine.UNIT_PRICE_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest sumUnitPriceMinor(){
        return sumUnitPriceMinorAs(prefix("sumOf",SalesLine.UNIT_PRICE_MINOR_PROPERTY));
    }

    public SalesLineRequest sumUnitPriceMinorAs(String retName){
        super.sum(retName, SalesLine.UNIT_PRICE_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest avgUnitPriceMinor(){
        return avgUnitPriceMinorAs(prefix("avgOf",SalesLine.UNIT_PRICE_MINOR_PROPERTY));
    }

    public SalesLineRequest avgUnitPriceMinorAs(String retName){
        super.avg(retName, SalesLine.UNIT_PRICE_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest standardDeviationUnitPriceMinor(){
        return standardDeviationUnitPriceMinorAs(prefix("standardDeviationOf",SalesLine.UNIT_PRICE_MINOR_PROPERTY));
    }

    public SalesLineRequest standardDeviationUnitPriceMinorAs(String retName){
        super.standardDeviation(retName, SalesLine.UNIT_PRICE_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest squareRootOfPopulationStandardDeviationUnitPriceMinor(){
        return squareRootOfPopulationStandardDeviationUnitPriceMinorAs(prefix("squareRootOfPopulationStandardDeviationOf",SalesLine.UNIT_PRICE_MINOR_PROPERTY));
    }

    public SalesLineRequest squareRootOfPopulationStandardDeviationUnitPriceMinorAs(String retName){
        super.squareRootOfPopulationStandardDeviation(retName, SalesLine.UNIT_PRICE_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest sampleVarianceUnitPriceMinor(){
        return sampleVarianceUnitPriceMinorAs(prefix("sampleVarianceOf",SalesLine.UNIT_PRICE_MINOR_PROPERTY));
    }

    public SalesLineRequest sampleVarianceUnitPriceMinorAs(String retName){
        super.sampleVariance(retName, SalesLine.UNIT_PRICE_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest samplePopulationVarianceUnitPriceMinor(){
        return samplePopulationVarianceUnitPriceMinorAs(prefix("samplePopulationVarianceOf",SalesLine.UNIT_PRICE_MINOR_PROPERTY));
    }

    public SalesLineRequest samplePopulationVarianceUnitPriceMinorAs(String retName){
        super.samplePopulationVariance(retName, SalesLine.UNIT_PRICE_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest minDiscountMinor(){
        return minDiscountMinorAs(prefix("minOf",SalesLine.DISCOUNT_MINOR_PROPERTY));
    }

    public SalesLineRequest minDiscountMinorAs(String retName){
        super.min(retName, SalesLine.DISCOUNT_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest maxDiscountMinor(){
        return maxDiscountMinorAs(prefix("maxOf",SalesLine.DISCOUNT_MINOR_PROPERTY));
    }

    public SalesLineRequest maxDiscountMinorAs(String retName){
        super.max(retName, SalesLine.DISCOUNT_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest sumDiscountMinor(){
        return sumDiscountMinorAs(prefix("sumOf",SalesLine.DISCOUNT_MINOR_PROPERTY));
    }

    public SalesLineRequest sumDiscountMinorAs(String retName){
        super.sum(retName, SalesLine.DISCOUNT_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest avgDiscountMinor(){
        return avgDiscountMinorAs(prefix("avgOf",SalesLine.DISCOUNT_MINOR_PROPERTY));
    }

    public SalesLineRequest avgDiscountMinorAs(String retName){
        super.avg(retName, SalesLine.DISCOUNT_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest standardDeviationDiscountMinor(){
        return standardDeviationDiscountMinorAs(prefix("standardDeviationOf",SalesLine.DISCOUNT_MINOR_PROPERTY));
    }

    public SalesLineRequest standardDeviationDiscountMinorAs(String retName){
        super.standardDeviation(retName, SalesLine.DISCOUNT_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest squareRootOfPopulationStandardDeviationDiscountMinor(){
        return squareRootOfPopulationStandardDeviationDiscountMinorAs(prefix("squareRootOfPopulationStandardDeviationOf",SalesLine.DISCOUNT_MINOR_PROPERTY));
    }

    public SalesLineRequest squareRootOfPopulationStandardDeviationDiscountMinorAs(String retName){
        super.squareRootOfPopulationStandardDeviation(retName, SalesLine.DISCOUNT_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest sampleVarianceDiscountMinor(){
        return sampleVarianceDiscountMinorAs(prefix("sampleVarianceOf",SalesLine.DISCOUNT_MINOR_PROPERTY));
    }

    public SalesLineRequest sampleVarianceDiscountMinorAs(String retName){
        super.sampleVariance(retName, SalesLine.DISCOUNT_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest samplePopulationVarianceDiscountMinor(){
        return samplePopulationVarianceDiscountMinorAs(prefix("samplePopulationVarianceOf",SalesLine.DISCOUNT_MINOR_PROPERTY));
    }

    public SalesLineRequest samplePopulationVarianceDiscountMinorAs(String retName){
        super.samplePopulationVariance(retName, SalesLine.DISCOUNT_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest minLineAmountMinor(){
        return minLineAmountMinorAs(prefix("minOf",SalesLine.LINE_AMOUNT_MINOR_PROPERTY));
    }

    public SalesLineRequest minLineAmountMinorAs(String retName){
        super.min(retName, SalesLine.LINE_AMOUNT_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest maxLineAmountMinor(){
        return maxLineAmountMinorAs(prefix("maxOf",SalesLine.LINE_AMOUNT_MINOR_PROPERTY));
    }

    public SalesLineRequest maxLineAmountMinorAs(String retName){
        super.max(retName, SalesLine.LINE_AMOUNT_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest sumLineAmountMinor(){
        return sumLineAmountMinorAs(prefix("sumOf",SalesLine.LINE_AMOUNT_MINOR_PROPERTY));
    }

    public SalesLineRequest sumLineAmountMinorAs(String retName){
        super.sum(retName, SalesLine.LINE_AMOUNT_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest avgLineAmountMinor(){
        return avgLineAmountMinorAs(prefix("avgOf",SalesLine.LINE_AMOUNT_MINOR_PROPERTY));
    }

    public SalesLineRequest avgLineAmountMinorAs(String retName){
        super.avg(retName, SalesLine.LINE_AMOUNT_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest standardDeviationLineAmountMinor(){
        return standardDeviationLineAmountMinorAs(prefix("standardDeviationOf",SalesLine.LINE_AMOUNT_MINOR_PROPERTY));
    }

    public SalesLineRequest standardDeviationLineAmountMinorAs(String retName){
        super.standardDeviation(retName, SalesLine.LINE_AMOUNT_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest squareRootOfPopulationStandardDeviationLineAmountMinor(){
        return squareRootOfPopulationStandardDeviationLineAmountMinorAs(prefix("squareRootOfPopulationStandardDeviationOf",SalesLine.LINE_AMOUNT_MINOR_PROPERTY));
    }

    public SalesLineRequest squareRootOfPopulationStandardDeviationLineAmountMinorAs(String retName){
        super.squareRootOfPopulationStandardDeviation(retName, SalesLine.LINE_AMOUNT_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest sampleVarianceLineAmountMinor(){
        return sampleVarianceLineAmountMinorAs(prefix("sampleVarianceOf",SalesLine.LINE_AMOUNT_MINOR_PROPERTY));
    }

    public SalesLineRequest sampleVarianceLineAmountMinorAs(String retName){
        super.sampleVariance(retName, SalesLine.LINE_AMOUNT_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest samplePopulationVarianceLineAmountMinor(){
        return samplePopulationVarianceLineAmountMinorAs(prefix("samplePopulationVarianceOf",SalesLine.LINE_AMOUNT_MINOR_PROPERTY));
    }

    public SalesLineRequest samplePopulationVarianceLineAmountMinorAs(String retName){
        super.samplePopulationVariance(retName, SalesLine.LINE_AMOUNT_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest minUnitCostMinor(){
        return minUnitCostMinorAs(prefix("minOf",SalesLine.UNIT_COST_MINOR_PROPERTY));
    }

    public SalesLineRequest minUnitCostMinorAs(String retName){
        super.min(retName, SalesLine.UNIT_COST_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest maxUnitCostMinor(){
        return maxUnitCostMinorAs(prefix("maxOf",SalesLine.UNIT_COST_MINOR_PROPERTY));
    }

    public SalesLineRequest maxUnitCostMinorAs(String retName){
        super.max(retName, SalesLine.UNIT_COST_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest sumUnitCostMinor(){
        return sumUnitCostMinorAs(prefix("sumOf",SalesLine.UNIT_COST_MINOR_PROPERTY));
    }

    public SalesLineRequest sumUnitCostMinorAs(String retName){
        super.sum(retName, SalesLine.UNIT_COST_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest avgUnitCostMinor(){
        return avgUnitCostMinorAs(prefix("avgOf",SalesLine.UNIT_COST_MINOR_PROPERTY));
    }

    public SalesLineRequest avgUnitCostMinorAs(String retName){
        super.avg(retName, SalesLine.UNIT_COST_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest standardDeviationUnitCostMinor(){
        return standardDeviationUnitCostMinorAs(prefix("standardDeviationOf",SalesLine.UNIT_COST_MINOR_PROPERTY));
    }

    public SalesLineRequest standardDeviationUnitCostMinorAs(String retName){
        super.standardDeviation(retName, SalesLine.UNIT_COST_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest squareRootOfPopulationStandardDeviationUnitCostMinor(){
        return squareRootOfPopulationStandardDeviationUnitCostMinorAs(prefix("squareRootOfPopulationStandardDeviationOf",SalesLine.UNIT_COST_MINOR_PROPERTY));
    }

    public SalesLineRequest squareRootOfPopulationStandardDeviationUnitCostMinorAs(String retName){
        super.squareRootOfPopulationStandardDeviation(retName, SalesLine.UNIT_COST_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest sampleVarianceUnitCostMinor(){
        return sampleVarianceUnitCostMinorAs(prefix("sampleVarianceOf",SalesLine.UNIT_COST_MINOR_PROPERTY));
    }

    public SalesLineRequest sampleVarianceUnitCostMinorAs(String retName){
        super.sampleVariance(retName, SalesLine.UNIT_COST_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest samplePopulationVarianceUnitCostMinor(){
        return samplePopulationVarianceUnitCostMinorAs(prefix("samplePopulationVarianceOf",SalesLine.UNIT_COST_MINOR_PROPERTY));
    }

    public SalesLineRequest samplePopulationVarianceUnitCostMinorAs(String retName){
        super.samplePopulationVariance(retName, SalesLine.UNIT_COST_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest<T> groupBySalesOrderWithDetails(){
       return groupBySalesOrderWithDetails(Q.salesOrders().unlimited());
    }

    public SalesLineRequest<T> groupBySalesOrderWithDetails(SalesOrderRequest subRequest){
       aggregate(SalesLine.SALES_ORDER_PROPERTY, subRequest);
       return this;
    }

    public SalesLineRequest<T> groupByStockItemWithDetails(){
       return groupByStockItemWithDetails(Q.stockItems().unlimited());
    }

    public SalesLineRequest<T> groupByStockItemWithDetails(StockItemRequest subRequest){
       aggregate(SalesLine.STOCK_ITEM_PROPERTY, subRequest);
       return this;
    }









    public SalesLineRequest<T> countDistinctId(){
        return countDistinctIdAs("id_distinct_count");
    }

    public SalesLineRequest<T> countDistinctIdAs(String alias){
        super.countDistinctProperty(alias, SalesLine.ID_PROPERTY);
        return this;
    }
    public SalesLineRequest<T> countDistinctSalesOrder(){
        return countDistinctSalesOrderAs("sales_order_distinct_count");
    }

    public SalesLineRequest<T> countDistinctSalesOrderAs(String alias){
        super.countDistinctProperty(alias, SalesLine.SALES_ORDER_PROPERTY);
        return this;
    }
    public SalesLineRequest<T> countDistinctStockItem(){
        return countDistinctStockItemAs("stock_item_distinct_count");
    }

    public SalesLineRequest<T> countDistinctStockItemAs(String alias){
        super.countDistinctProperty(alias, SalesLine.STOCK_ITEM_PROPERTY);
        return this;
    }
    public SalesLineRequest<T> countDistinctQuantity(){
        return countDistinctQuantityAs("quantity_distinct_count");
    }

    public SalesLineRequest<T> countDistinctQuantityAs(String alias){
        super.countDistinctProperty(alias, SalesLine.QUANTITY_PROPERTY);
        return this;
    }
    public SalesLineRequest<T> countDistinctUnitPriceMinor(){
        return countDistinctUnitPriceMinorAs("unit_price_minor_distinct_count");
    }

    public SalesLineRequest<T> countDistinctUnitPriceMinorAs(String alias){
        super.countDistinctProperty(alias, SalesLine.UNIT_PRICE_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest<T> countDistinctDiscountMinor(){
        return countDistinctDiscountMinorAs("discount_minor_distinct_count");
    }

    public SalesLineRequest<T> countDistinctDiscountMinorAs(String alias){
        super.countDistinctProperty(alias, SalesLine.DISCOUNT_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest<T> countDistinctLineAmountMinor(){
        return countDistinctLineAmountMinorAs("line_amount_minor_distinct_count");
    }

    public SalesLineRequest<T> countDistinctLineAmountMinorAs(String alias){
        super.countDistinctProperty(alias, SalesLine.LINE_AMOUNT_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest<T> countDistinctUnitCostMinor(){
        return countDistinctUnitCostMinorAs("unit_cost_minor_distinct_count");
    }

    public SalesLineRequest<T> countDistinctUnitCostMinorAs(String alias){
        super.countDistinctProperty(alias, SalesLine.UNIT_COST_MINOR_PROPERTY);
        return this;
    }
    public SalesLineRequest<T> countDistinctCreateTime(){
        return countDistinctCreateTimeAs("create_time_distinct_count");
    }

    public SalesLineRequest<T> countDistinctCreateTimeAs(String alias){
        super.countDistinctProperty(alias, SalesLine.CREATE_TIME_PROPERTY);
        return this;
    }
    public SalesLineRequest<T> countDistinctUpdateTime(){
        return countDistinctUpdateTimeAs("update_time_distinct_count");
    }

    public SalesLineRequest<T> countDistinctUpdateTimeAs(String alias){
        super.countDistinctProperty(alias, SalesLine.UPDATE_TIME_PROPERTY);
        return this;
    }
    public SalesLineRequest<T> countDistinctVersion(){
        return countDistinctVersionAs("version_distinct_count");
    }

    public SalesLineRequest<T> countDistinctVersionAs(String alias){
        super.countDistinctProperty(alias, SalesLine.VERSION_PROPERTY);
        return this;
    }
    public SalesLineRequest<T> groupByReturnCreditsWithDetails(ReturnCreditRequest subRequest){
       aggregate(SalesLine.RETURN_CREDIT_LIST_PROPERTY, subRequest);
       return this;
    }

    public SalesLineRequest<T> groupById(){
       groupBy(SalesLine.ID_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> groupByIdAs(String retName){
       groupBy(retName, SalesLine.ID_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> groupByIdWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesLine.ID_PROPERTY, function);
       return this;
    }
    public SalesLineRequest<T> groupBySalesOrderWith(SalesOrderRequest subRequest){
       groupBy(SalesLine.SALES_ORDER_PROPERTY, subRequest,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "groupBySalesOrderWith", null, "sales_order"));
       return this;
    }
    public SalesLineRequest<T> groupBySalesOrder(){
       groupBy(SalesLine.SALES_ORDER_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> groupBySalesOrderAs(String retName){
       groupBy(retName, SalesLine.SALES_ORDER_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> groupBySalesOrderWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesLine.SALES_ORDER_PROPERTY, function);
       return this;
    }
    public SalesLineRequest<T> groupByStockItemWith(StockItemRequest subRequest){
       groupBy(SalesLine.STOCK_ITEM_PROPERTY, subRequest,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "groupByStockItemWith", null, "stock_item"));
       return this;
    }
    public SalesLineRequest<T> groupByStockItem(){
       groupBy(SalesLine.STOCK_ITEM_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> groupByStockItemAs(String retName){
       groupBy(retName, SalesLine.STOCK_ITEM_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> groupByStockItemWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesLine.STOCK_ITEM_PROPERTY, function);
       return this;
    }

    public SalesLineRequest<T> groupByQuantity(){
       groupBy(SalesLine.QUANTITY_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> groupByQuantityAs(String retName){
       groupBy(retName, SalesLine.QUANTITY_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> groupByQuantityWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesLine.QUANTITY_PROPERTY, function);
       return this;
    }

    public SalesLineRequest<T> groupByUnitPriceMinor(){
       groupBy(SalesLine.UNIT_PRICE_MINOR_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> groupByUnitPriceMinorAs(String retName){
       groupBy(retName, SalesLine.UNIT_PRICE_MINOR_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> groupByUnitPriceMinorWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesLine.UNIT_PRICE_MINOR_PROPERTY, function);
       return this;
    }

    public SalesLineRequest<T> groupByDiscountMinor(){
       groupBy(SalesLine.DISCOUNT_MINOR_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> groupByDiscountMinorAs(String retName){
       groupBy(retName, SalesLine.DISCOUNT_MINOR_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> groupByDiscountMinorWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesLine.DISCOUNT_MINOR_PROPERTY, function);
       return this;
    }

    public SalesLineRequest<T> groupByLineAmountMinor(){
       groupBy(SalesLine.LINE_AMOUNT_MINOR_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> groupByLineAmountMinorAs(String retName){
       groupBy(retName, SalesLine.LINE_AMOUNT_MINOR_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> groupByLineAmountMinorWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesLine.LINE_AMOUNT_MINOR_PROPERTY, function);
       return this;
    }

    public SalesLineRequest<T> groupByUnitCostMinor(){
       groupBy(SalesLine.UNIT_COST_MINOR_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> groupByUnitCostMinorAs(String retName){
       groupBy(retName, SalesLine.UNIT_COST_MINOR_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> groupByUnitCostMinorWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesLine.UNIT_COST_MINOR_PROPERTY, function);
       return this;
    }

    public SalesLineRequest<T> groupByCreateTime(){
       groupBy(SalesLine.CREATE_TIME_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> groupByCreateTimeAs(String retName){
       groupBy(retName, SalesLine.CREATE_TIME_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> groupByCreateTimeWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesLine.CREATE_TIME_PROPERTY, function);
       return this;
    }

    public SalesLineRequest<T> groupByUpdateTime(){
       groupBy(SalesLine.UPDATE_TIME_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> groupByUpdateTimeAs(String retName){
       groupBy(retName, SalesLine.UPDATE_TIME_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> groupByUpdateTimeWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesLine.UPDATE_TIME_PROPERTY, function);
       return this;
    }

    public SalesLineRequest<T> groupByVersion(){
       groupBy(SalesLine.VERSION_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> groupByVersionAs(String retName){
       groupBy(retName, SalesLine.VERSION_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> groupByVersionWithFunction(String retName, AggrFunction function){
       groupBy(retName, SalesLine.VERSION_PROPERTY, function);
       return this;
    }



    public SalesLineRequest<T> orderByIdAscending(){
       addOrderByAscending(SalesLine.ID_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> orderByIdDescending(){
       addOrderByDescending(SalesLine.ID_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> orderBySalesOrderAscending(){
       addOrderByAscending(SalesLine.SALES_ORDER_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> orderBySalesOrderDescending(){
       addOrderByDescending(SalesLine.SALES_ORDER_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> orderByStockItemAscending(){
       addOrderByAscending(SalesLine.STOCK_ITEM_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> orderByStockItemDescending(){
       addOrderByDescending(SalesLine.STOCK_ITEM_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> orderByQuantityAscending(){
       addOrderByAscending(SalesLine.QUANTITY_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> orderByQuantityDescending(){
       addOrderByDescending(SalesLine.QUANTITY_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> orderByUnitPriceMinorAscending(){
       addOrderByAscending(SalesLine.UNIT_PRICE_MINOR_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> orderByUnitPriceMinorDescending(){
       addOrderByDescending(SalesLine.UNIT_PRICE_MINOR_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> orderByDiscountMinorAscending(){
       addOrderByAscending(SalesLine.DISCOUNT_MINOR_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> orderByDiscountMinorDescending(){
       addOrderByDescending(SalesLine.DISCOUNT_MINOR_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> orderByLineAmountMinorAscending(){
       addOrderByAscending(SalesLine.LINE_AMOUNT_MINOR_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> orderByLineAmountMinorDescending(){
       addOrderByDescending(SalesLine.LINE_AMOUNT_MINOR_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> orderByUnitCostMinorAscending(){
       addOrderByAscending(SalesLine.UNIT_COST_MINOR_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> orderByUnitCostMinorDescending(){
       addOrderByDescending(SalesLine.UNIT_COST_MINOR_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> orderByCreateTimeAscending(){
       addOrderByAscending(SalesLine.CREATE_TIME_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> orderByCreateTimeDescending(){
       addOrderByDescending(SalesLine.CREATE_TIME_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> orderByUpdateTimeAscending(){
       addOrderByAscending(SalesLine.UPDATE_TIME_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> orderByUpdateTimeDescending(){
       addOrderByDescending(SalesLine.UPDATE_TIME_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> orderByVersionAscending(){
       addOrderByAscending(SalesLine.VERSION_PROPERTY);
       return this;
    }

    public SalesLineRequest<T> orderByVersionDescending(){
       addOrderByDescending(SalesLine.VERSION_PROPERTY);
       return this;
    }


    public SalesLineRequest<T> statsFromReturnCreditsAs(String name, ReturnCreditRequest subRequest){
       return statsFromReturnCreditsAs(name, subRequest, false);
    }

    public SalesLineRequest<T> statsFromReturnCreditsAs(String name, ReturnCreditRequest subRequest, boolean singleResult){
       addRelationAggregate(name, subRequest, ReturnCredit.SALES_LINE_PROPERTY, singleResult,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "statsFromReturnCreditsAs", name, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
       return this;
    }

    public SalesLineRequest<T> statsFromReturnCredits(ReturnCreditRequest subRequest){
       return statsFromReturnCreditsAs(REFINEMENTS, subRequest);
    }
    public SalesOrderRequest rollUpToSalesOrder(){
       SalesOrderRequest salesOrder = Q.salesOrders().unlimited();
       this.internalRollUpTo("sales_order", salesOrder,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "rollUpToSalesOrder", null, "sales_order"));
       return salesOrder;
    }

    public StockItemRequest rollUpToStockItem(){
       StockItemRequest stockItem = Q.stockItems().unlimited();
       this.internalRollUpTo("stock_item", stockItem,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "rollUpToStockItem", null, "stock_item"));
       return stockItem;
    }









    public SalesLineRequest<T> countReturnCredits(){
        addRelationCount("Count", Q.returnCredits().unlimited(), ReturnCredit.SALES_LINE_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countReturnCredits", null, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public SalesLineRequest<T> countReturnCreditsAs(String name){
        addRelationCount(name, Q.returnCredits().unlimited(), ReturnCredit.SALES_LINE_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countReturnCreditsAs", name, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public SalesLineRequest<T> countReturnCreditsWith(String name, ReturnCreditRequest subRequest){
        addRelationCount(name, subRequest, ReturnCredit.SALES_LINE_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countReturnCreditsWith", name, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public SalesLineRequest<T> minReturnedUnitsOfReturnCredits(){
        addRelationScalarAggregate("minReturnedUnitsOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.SALES_LINE_PROPERTY, ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minReturnedUnitsOfReturnCredits", null, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public SalesLineRequest<T> minReturnedUnitsOfReturnCreditsAs(String name){
        return minReturnedUnitsOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public SalesLineRequest<T> minReturnedUnitsOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.SALES_LINE_PROPERTY,
            ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minReturnedUnitsOfReturnCreditsAs", name, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public SalesLineRequest<T> maxReturnedUnitsOfReturnCredits(){
        addRelationScalarAggregate("maxReturnedUnitsOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.SALES_LINE_PROPERTY, ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxReturnedUnitsOfReturnCredits", null, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public SalesLineRequest<T> maxReturnedUnitsOfReturnCreditsAs(String name){
        return maxReturnedUnitsOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public SalesLineRequest<T> maxReturnedUnitsOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.SALES_LINE_PROPERTY,
            ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxReturnedUnitsOfReturnCreditsAs", name, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public SalesLineRequest<T> sumReturnedUnitsOfReturnCredits(){
        addRelationScalarAggregate("sumReturnedUnitsOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.SALES_LINE_PROPERTY, ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumReturnedUnitsOfReturnCredits", null, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public SalesLineRequest<T> sumReturnedUnitsOfReturnCreditsAs(String name){
        return sumReturnedUnitsOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public SalesLineRequest<T> sumReturnedUnitsOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.SALES_LINE_PROPERTY,
            ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumReturnedUnitsOfReturnCreditsAs", name, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public SalesLineRequest<T> avgReturnedUnitsOfReturnCredits(){
        addRelationScalarAggregate("avgReturnedUnitsOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.SALES_LINE_PROPERTY, ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgReturnedUnitsOfReturnCredits", null, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public SalesLineRequest<T> avgReturnedUnitsOfReturnCreditsAs(String name){
        return avgReturnedUnitsOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public SalesLineRequest<T> avgReturnedUnitsOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.SALES_LINE_PROPERTY,
            ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgReturnedUnitsOfReturnCreditsAs", name, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public SalesLineRequest<T> standardDeviationReturnedUnitsOfReturnCredits(){
        addRelationScalarAggregate("stdDevReturnedUnitsOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.SALES_LINE_PROPERTY, ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationReturnedUnitsOfReturnCredits", null, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public SalesLineRequest<T> standardDeviationReturnedUnitsOfReturnCreditsAs(String name){
        return standardDeviationReturnedUnitsOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public SalesLineRequest<T> standardDeviationReturnedUnitsOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.SALES_LINE_PROPERTY,
            ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationReturnedUnitsOfReturnCreditsAs", name, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public SalesLineRequest<T> squareRootOfPopulationStandardDeviationReturnedUnitsOfReturnCredits(){
        addRelationScalarAggregate("stdDevPopReturnedUnitsOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.SALES_LINE_PROPERTY, ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationReturnedUnitsOfReturnCredits", null, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public SalesLineRequest<T> squareRootOfPopulationStandardDeviationReturnedUnitsOfReturnCreditsAs(String name){
        return squareRootOfPopulationStandardDeviationReturnedUnitsOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public SalesLineRequest<T> squareRootOfPopulationStandardDeviationReturnedUnitsOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.SALES_LINE_PROPERTY,
            ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationReturnedUnitsOfReturnCreditsAs", name, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public SalesLineRequest<T> sampleVarianceReturnedUnitsOfReturnCredits(){
        addRelationScalarAggregate("varSampReturnedUnitsOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.SALES_LINE_PROPERTY, ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceReturnedUnitsOfReturnCredits", null, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public SalesLineRequest<T> sampleVarianceReturnedUnitsOfReturnCreditsAs(String name){
        return sampleVarianceReturnedUnitsOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public SalesLineRequest<T> sampleVarianceReturnedUnitsOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.SALES_LINE_PROPERTY,
            ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceReturnedUnitsOfReturnCreditsAs", name, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public SalesLineRequest<T> samplePopulationVarianceReturnedUnitsOfReturnCredits(){
        addRelationScalarAggregate("varPopReturnedUnitsOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.SALES_LINE_PROPERTY, ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceReturnedUnitsOfReturnCredits", null, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public SalesLineRequest<T> samplePopulationVarianceReturnedUnitsOfReturnCreditsAs(String name){
        return samplePopulationVarianceReturnedUnitsOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public SalesLineRequest<T> samplePopulationVarianceReturnedUnitsOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.SALES_LINE_PROPERTY,
            ReturnCredit.RETURNED_UNITS_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceReturnedUnitsOfReturnCreditsAs", name, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public SalesLineRequest<T> minRefundMinorOfReturnCredits(){
        addRelationScalarAggregate("minRefundMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.SALES_LINE_PROPERTY, ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minRefundMinorOfReturnCredits", null, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public SalesLineRequest<T> minRefundMinorOfReturnCreditsAs(String name){
        return minRefundMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public SalesLineRequest<T> minRefundMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.SALES_LINE_PROPERTY,
            ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minRefundMinorOfReturnCreditsAs", name, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public SalesLineRequest<T> maxRefundMinorOfReturnCredits(){
        addRelationScalarAggregate("maxRefundMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.SALES_LINE_PROPERTY, ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxRefundMinorOfReturnCredits", null, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public SalesLineRequest<T> maxRefundMinorOfReturnCreditsAs(String name){
        return maxRefundMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public SalesLineRequest<T> maxRefundMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.SALES_LINE_PROPERTY,
            ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxRefundMinorOfReturnCreditsAs", name, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public SalesLineRequest<T> sumRefundMinorOfReturnCredits(){
        addRelationScalarAggregate("sumRefundMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.SALES_LINE_PROPERTY, ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumRefundMinorOfReturnCredits", null, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public SalesLineRequest<T> sumRefundMinorOfReturnCreditsAs(String name){
        return sumRefundMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public SalesLineRequest<T> sumRefundMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.SALES_LINE_PROPERTY,
            ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumRefundMinorOfReturnCreditsAs", name, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public SalesLineRequest<T> avgRefundMinorOfReturnCredits(){
        addRelationScalarAggregate("avgRefundMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.SALES_LINE_PROPERTY, ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgRefundMinorOfReturnCredits", null, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public SalesLineRequest<T> avgRefundMinorOfReturnCreditsAs(String name){
        return avgRefundMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public SalesLineRequest<T> avgRefundMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.SALES_LINE_PROPERTY,
            ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgRefundMinorOfReturnCreditsAs", name, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public SalesLineRequest<T> standardDeviationRefundMinorOfReturnCredits(){
        addRelationScalarAggregate("stdDevRefundMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.SALES_LINE_PROPERTY, ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationRefundMinorOfReturnCredits", null, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public SalesLineRequest<T> standardDeviationRefundMinorOfReturnCreditsAs(String name){
        return standardDeviationRefundMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public SalesLineRequest<T> standardDeviationRefundMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.SALES_LINE_PROPERTY,
            ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationRefundMinorOfReturnCreditsAs", name, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public SalesLineRequest<T> squareRootOfPopulationStandardDeviationRefundMinorOfReturnCredits(){
        addRelationScalarAggregate("stdDevPopRefundMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.SALES_LINE_PROPERTY, ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationRefundMinorOfReturnCredits", null, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public SalesLineRequest<T> squareRootOfPopulationStandardDeviationRefundMinorOfReturnCreditsAs(String name){
        return squareRootOfPopulationStandardDeviationRefundMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public SalesLineRequest<T> squareRootOfPopulationStandardDeviationRefundMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.SALES_LINE_PROPERTY,
            ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationRefundMinorOfReturnCreditsAs", name, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public SalesLineRequest<T> sampleVarianceRefundMinorOfReturnCredits(){
        addRelationScalarAggregate("varSampRefundMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.SALES_LINE_PROPERTY, ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceRefundMinorOfReturnCredits", null, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public SalesLineRequest<T> sampleVarianceRefundMinorOfReturnCreditsAs(String name){
        return sampleVarianceRefundMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public SalesLineRequest<T> sampleVarianceRefundMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.SALES_LINE_PROPERTY,
            ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceRefundMinorOfReturnCreditsAs", name, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public SalesLineRequest<T> samplePopulationVarianceRefundMinorOfReturnCredits(){
        addRelationScalarAggregate("varPopRefundMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.SALES_LINE_PROPERTY, ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceRefundMinorOfReturnCredits", null, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public SalesLineRequest<T> samplePopulationVarianceRefundMinorOfReturnCreditsAs(String name){
        return samplePopulationVarianceRefundMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public SalesLineRequest<T> samplePopulationVarianceRefundMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.SALES_LINE_PROPERTY,
            ReturnCredit.REFUND_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceRefundMinorOfReturnCreditsAs", name, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public SalesLineRequest<T> minRecoveredCostMinorOfReturnCredits(){
        addRelationScalarAggregate("minRecoveredCostMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.SALES_LINE_PROPERTY, ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minRecoveredCostMinorOfReturnCredits", null, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public SalesLineRequest<T> minRecoveredCostMinorOfReturnCreditsAs(String name){
        return minRecoveredCostMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public SalesLineRequest<T> minRecoveredCostMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.SALES_LINE_PROPERTY,
            ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("min".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "minRecoveredCostMinorOfReturnCreditsAs", name, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public SalesLineRequest<T> maxRecoveredCostMinorOfReturnCredits(){
        addRelationScalarAggregate("maxRecoveredCostMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.SALES_LINE_PROPERTY, ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxRecoveredCostMinorOfReturnCredits", null, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public SalesLineRequest<T> maxRecoveredCostMinorOfReturnCreditsAs(String name){
        return maxRecoveredCostMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public SalesLineRequest<T> maxRecoveredCostMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.SALES_LINE_PROPERTY,
            ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("max".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "maxRecoveredCostMinorOfReturnCreditsAs", name, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public SalesLineRequest<T> sumRecoveredCostMinorOfReturnCredits(){
        addRelationScalarAggregate("sumRecoveredCostMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.SALES_LINE_PROPERTY, ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumRecoveredCostMinorOfReturnCredits", null, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public SalesLineRequest<T> sumRecoveredCostMinorOfReturnCreditsAs(String name){
        return sumRecoveredCostMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public SalesLineRequest<T> sumRecoveredCostMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.SALES_LINE_PROPERTY,
            ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("sum".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sumRecoveredCostMinorOfReturnCreditsAs", name, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public SalesLineRequest<T> avgRecoveredCostMinorOfReturnCredits(){
        addRelationScalarAggregate("avgRecoveredCostMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.SALES_LINE_PROPERTY, ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgRecoveredCostMinorOfReturnCredits", null, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public SalesLineRequest<T> avgRecoveredCostMinorOfReturnCreditsAs(String name){
        return avgRecoveredCostMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public SalesLineRequest<T> avgRecoveredCostMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.SALES_LINE_PROPERTY,
            ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("avg".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "avgRecoveredCostMinorOfReturnCreditsAs", name, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public SalesLineRequest<T> standardDeviationRecoveredCostMinorOfReturnCredits(){
        addRelationScalarAggregate("stdDevRecoveredCostMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.SALES_LINE_PROPERTY, ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationRecoveredCostMinorOfReturnCredits", null, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public SalesLineRequest<T> standardDeviationRecoveredCostMinorOfReturnCreditsAs(String name){
        return standardDeviationRecoveredCostMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public SalesLineRequest<T> standardDeviationRecoveredCostMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.SALES_LINE_PROPERTY,
            ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "standardDeviationRecoveredCostMinorOfReturnCreditsAs", name, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public SalesLineRequest<T> squareRootOfPopulationStandardDeviationRecoveredCostMinorOfReturnCredits(){
        addRelationScalarAggregate("stdDevPopRecoveredCostMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.SALES_LINE_PROPERTY, ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationRecoveredCostMinorOfReturnCredits", null, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public SalesLineRequest<T> squareRootOfPopulationStandardDeviationRecoveredCostMinorOfReturnCreditsAs(String name){
        return squareRootOfPopulationStandardDeviationRecoveredCostMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public SalesLineRequest<T> squareRootOfPopulationStandardDeviationRecoveredCostMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.SALES_LINE_PROPERTY,
            ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("stddev_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "squareRootOfPopulationStandardDeviationRecoveredCostMinorOfReturnCreditsAs", name, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public SalesLineRequest<T> sampleVarianceRecoveredCostMinorOfReturnCredits(){
        addRelationScalarAggregate("varSampRecoveredCostMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.SALES_LINE_PROPERTY, ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceRecoveredCostMinorOfReturnCredits", null, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public SalesLineRequest<T> sampleVarianceRecoveredCostMinorOfReturnCreditsAs(String name){
        return sampleVarianceRecoveredCostMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public SalesLineRequest<T> sampleVarianceRecoveredCostMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.SALES_LINE_PROPERTY,
            ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_samp".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "sampleVarianceRecoveredCostMinorOfReturnCreditsAs", name, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }
    public SalesLineRequest<T> samplePopulationVarianceRecoveredCostMinorOfReturnCredits(){
        addRelationScalarAggregate("varPopRecoveredCostMinorOfReturnCredits", Q.returnCredits().unlimited(),
            ReturnCredit.SALES_LINE_PROPERTY, ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceRecoveredCostMinorOfReturnCredits", null, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

    public SalesLineRequest<T> samplePopulationVarianceRecoveredCostMinorOfReturnCreditsAs(String name){
        return samplePopulationVarianceRecoveredCostMinorOfReturnCreditsAs(name, Q.returnCredits().unlimited());
    }

    public SalesLineRequest<T> samplePopulationVarianceRecoveredCostMinorOfReturnCreditsAs(String name, ReturnCreditRequest subRequest){
        addRelationScalarAggregate(name, subRequest, ReturnCredit.SALES_LINE_PROPERTY,
            ReturnCredit.RECOVERED_COST_MINOR_PROPERTY,
            io.teaql.core.AggrFunction.valueOf("var_pop".toUpperCase(java.util.Locale.ROOT)),
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "samplePopulationVarianceRecoveredCostMinorOfReturnCreditsAs", name, SalesLine.RETURN_CREDIT_LIST_PROPERTY));
        return this;
    }

   public SalesLineRequest<T> facetBySalesOrderAs(String facetName, SalesOrderRequest salesOrder){
       return facetBySalesOrderAs(facetName, salesOrder, true);
   }

   public SalesLineRequest<T> facetBySalesOrderAs(String facetName, SalesOrderRequest salesOrder, boolean includeAllFacets){
       addFacet(facetName, SalesLine.SALES_ORDER_PROPERTY, salesOrder, includeAllFacets,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.FACET, "facetBySalesOrderAs", facetName, SalesLine.SALES_ORDER_PROPERTY));
       return this;
   }
   public SalesLineRequest<T> facetByStockItemAs(String facetName, StockItemRequest stockItem){
       return facetByStockItemAs(facetName, stockItem, true);
   }

   public SalesLineRequest<T> facetByStockItemAs(String facetName, StockItemRequest stockItem, boolean includeAllFacets){
       addFacet(facetName, SalesLine.STOCK_ITEM_PROPERTY, stockItem, includeAllFacets,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.FACET, "facetByStockItemAs", facetName, SalesLine.STOCK_ITEM_PROPERTY));
       return this;
   }


    /**
     * get topN records
     * @param topN  records number
     */
    public SalesLineRequest<T> top(int topN) {
        super.top(topN);
        return this;
    }

    /** Cross-runtime bounded-query alias. */
    public SalesLineRequest<T> limit(int limit) {
        return top(limit);
    }

    /**
     * get records from offset(inclusive) to offset+size(exclusive)
     * @param offset record offset
     * @param size records number
     */
    public SalesLineRequest<T> offset(int offset, int size) {
        super.offset(offset, size);
        return this;
    }

    /**
     * retrieve all records
     */
    public SalesLineRequest<T> unlimited() {
        super.unlimited();
        return this;
    }

    /**
     * get records of one page
     * @param pageNumber page number(1-based)
     * @param pageSize page size
     */
    public SalesLineRequest<T> page(int pageNumber, int pageSize) {
        int offset = (pageNumber - 1) * pageSize;
        return offset(offset, pageSize);
   }

    /**
     * get records of one page, default page size is 10
     * @param pageNumber page number(1-based)
     */
    public SalesLineRequest<T> page(int pageNumber) {
        return page(pageNumber, 10);
   }
}