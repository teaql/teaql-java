
package com.example.retailinsightservice.orderstatus;

import com.example.retailinsightservice.retailgroup.RetailGroup;
import com.example.retailinsightservice.retailgroup.RetailGroupExpression;
import com.example.retailinsightservice.salesorder.SalesOrder;
import com.example.retailinsightservice.salesorder.SalesOrderListExpression;
import io.teaql.core.UserContext;
import io.teaql.core.value.BaseEntityExpression;
import io.teaql.core.value.Expression;
import io.teaql.core.value.ExpressionAdaptor;
import java.math.BigDecimal;
import java.util.function.Function;

public class OrderStatusExpression<T, E, U extends OrderStatus> extends ExpressionAdaptor<T, E, U> implements BaseEntityExpression<T, U> {
    public OrderStatusExpression(Expression<T, U> expression){
        super(expression);
    }

    public OrderStatusExpression(Expression<T, E> expression, Function<E, U> function){
        super(expression, function);
    }

     public OrderStatusExpression<T, U, U> save(UserContext userContext){
        return new OrderStatusExpression(this, $it -> ((OrderStatus)$it).auditAs("Saved by Expression").save(userContext));
     }

     public OrderStatusExpression<T, U, U> save(String intent, UserContext userContext){
        return new OrderStatusExpression(this, $it -> ((OrderStatus)$it).auditAs(intent).save(userContext));
     }

     public boolean isNull() {
        return resolve() == null;
     }


    public RetailGroupExpression<T, U, RetailGroup> getRetailGroup(){
       return new RetailGroupExpression(loaded("retail_group", "getRetailGroup", OrderStatus::getRetailGroup));
    }

    public OrderStatusExpression<T, U, U> updateRetailGroup(RetailGroup retailGroup){
       return new OrderStatusExpression(this, $it ->  ((OrderStatus)$it).updateRetailGroup(retailGroup));
    }

    public Expression<T, String> getName(){
       return loaded("name", "getName", OrderStatus::getName);
    }
    public OrderStatusExpression<T, U, U> updateName(String name){
       return new OrderStatusExpression(this, $it ->  ((OrderStatus)$it).updateName(name));
    }

    public Expression<T, String> getCode(){
       return loaded("code", "getCode", OrderStatus::getCode);
    }
    public OrderStatusExpression<T, U, U> updateCode(String code){
       return new OrderStatusExpression(this, $it ->  ((OrderStatus)$it).updateCode(code));
    }

    public Expression<T, String> getColor(){
       return loaded("color", "getColor", OrderStatus::getColor);
    }
    public OrderStatusExpression<T, U, U> updateColor(String color){
       return new OrderStatusExpression(this, $it ->  ((OrderStatus)$it).updateColor(color));
    }

    public Expression<T, BigDecimal> getDisplayOrder(){
       return loaded("display_order", "getDisplayOrder", OrderStatus::getDisplayOrder);
    }
    public OrderStatusExpression<T, U, U> updateDisplayOrder(BigDecimal displayOrder){
       return new OrderStatusExpression(this, $it ->  ((OrderStatus)$it).updateDisplayOrder(displayOrder));
    }

    public Expression<T, BigDecimal> getProgress(){
       return loaded("progress", "getProgress", OrderStatus::getProgress);
    }
    public OrderStatusExpression<T, U, U> updateProgress(BigDecimal progress){
       return new OrderStatusExpression(this, $it ->  ((OrderStatus)$it).updateProgress(progress));
    }

    public SalesOrderListExpression<T, U, SalesOrder> getSalesOrderList(){
        return new SalesOrderListExpression(loaded("sales_order_list", "getSalesOrderList", OrderStatus::getSalesOrderList));
    }
    public OrderStatusExpression<T, U, U> addSalesOrder(SalesOrder salesOrder){
       return new OrderStatusExpression(this, $it ->  ((OrderStatus)$it).addSalesOrder(salesOrder));
    }
}