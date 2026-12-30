
package com.example.retailinsightservice.salesline;

import com.example.retailinsightservice.returncredit.ReturnCredit;
import com.example.retailinsightservice.returncredit.ReturnCreditListExpression;
import com.example.retailinsightservice.salesorder.SalesOrder;
import com.example.retailinsightservice.salesorder.SalesOrderExpression;
import com.example.retailinsightservice.stockitem.StockItem;
import com.example.retailinsightservice.stockitem.StockItemExpression;
import io.teaql.core.UserContext;
import io.teaql.core.value.BaseEntityExpression;
import io.teaql.core.value.Expression;
import io.teaql.core.value.ExpressionAdaptor;
import java.time.LocalDateTime;
import java.util.function.Function;

public class SalesLineExpression<T, E, U extends SalesLine> extends ExpressionAdaptor<T, E, U> implements BaseEntityExpression<T, U> {
    public SalesLineExpression(Expression<T, U> expression){
        super(expression);
    }

    public SalesLineExpression(Expression<T, E> expression, Function<E, U> function){
        super(expression, function);
    }

     public SalesLineExpression<T, U, U> save(UserContext userContext){
        return new SalesLineExpression(this, $it -> ((SalesLine)$it).auditAs("Saved by Expression").save(userContext));
     }

     public SalesLineExpression<T, U, U> save(String intent, UserContext userContext){
        return new SalesLineExpression(this, $it -> ((SalesLine)$it).auditAs(intent).save(userContext));
     }

     public boolean isNull() {
        return resolve() == null;
     }


    public SalesOrderExpression<T, U, SalesOrder> getSalesOrder(){
       return new SalesOrderExpression(loaded("sales_order", "getSalesOrder", SalesLine::getSalesOrder));
    }

    public SalesLineExpression<T, U, U> updateSalesOrder(SalesOrder salesOrder){
       return new SalesLineExpression(this, $it ->  ((SalesLine)$it).updateSalesOrder(salesOrder));
    }

    public StockItemExpression<T, U, StockItem> getStockItem(){
       return new StockItemExpression(loaded("stock_item", "getStockItem", SalesLine::getStockItem));
    }

    public SalesLineExpression<T, U, U> updateStockItem(StockItem stockItem){
       return new SalesLineExpression(this, $it ->  ((SalesLine)$it).updateStockItem(stockItem));
    }

    public Expression<T, Integer> getQuantity(){
       return loaded("quantity", "getQuantity", SalesLine::getQuantity);
    }
    public SalesLineExpression<T, U, U> updateQuantity(Integer quantity){
       return new SalesLineExpression(this, $it ->  ((SalesLine)$it).updateQuantity(quantity));
    }

    public Expression<T, Integer> getUnitPriceMinor(){
       return loaded("unit_price_minor", "getUnitPriceMinor", SalesLine::getUnitPriceMinor);
    }
    public SalesLineExpression<T, U, U> updateUnitPriceMinor(Integer unitPriceMinor){
       return new SalesLineExpression(this, $it ->  ((SalesLine)$it).updateUnitPriceMinor(unitPriceMinor));
    }

    public Expression<T, Integer> getDiscountMinor(){
       return loaded("discount_minor", "getDiscountMinor", SalesLine::getDiscountMinor);
    }
    public SalesLineExpression<T, U, U> updateDiscountMinor(Integer discountMinor){
       return new SalesLineExpression(this, $it ->  ((SalesLine)$it).updateDiscountMinor(discountMinor));
    }

    public Expression<T, Integer> getLineAmountMinor(){
       return loaded("line_amount_minor", "getLineAmountMinor", SalesLine::getLineAmountMinor);
    }
    public SalesLineExpression<T, U, U> updateLineAmountMinor(Integer lineAmountMinor){
       return new SalesLineExpression(this, $it ->  ((SalesLine)$it).updateLineAmountMinor(lineAmountMinor));
    }

    public Expression<T, Integer> getUnitCostMinor(){
       return loaded("unit_cost_minor", "getUnitCostMinor", SalesLine::getUnitCostMinor);
    }
    public SalesLineExpression<T, U, U> updateUnitCostMinor(Integer unitCostMinor){
       return new SalesLineExpression(this, $it ->  ((SalesLine)$it).updateUnitCostMinor(unitCostMinor));
    }

    public Expression<T, LocalDateTime> getCreateTime(){
       return loaded("create_time", "getCreateTime", SalesLine::getCreateTime);
    }
    public SalesLineExpression<T, U, U> updateCreateTime(LocalDateTime createTime){
       return new SalesLineExpression(this, $it ->  ((SalesLine)$it).updateCreateTime(createTime));
    }

    public Expression<T, LocalDateTime> getUpdateTime(){
       return loaded("update_time", "getUpdateTime", SalesLine::getUpdateTime);
    }
    public SalesLineExpression<T, U, U> updateUpdateTime(LocalDateTime updateTime){
       return new SalesLineExpression(this, $it ->  ((SalesLine)$it).updateUpdateTime(updateTime));
    }

    public ReturnCreditListExpression<T, U, ReturnCredit> getReturnCreditList(){
        return new ReturnCreditListExpression(loaded("return_credit_list", "getReturnCreditList", SalesLine::getReturnCreditList));
    }
    public SalesLineExpression<T, U, U> addReturnCredit(ReturnCredit returnCredit){
       return new SalesLineExpression(this, $it ->  ((SalesLine)$it).addReturnCredit(returnCredit));
    }
}