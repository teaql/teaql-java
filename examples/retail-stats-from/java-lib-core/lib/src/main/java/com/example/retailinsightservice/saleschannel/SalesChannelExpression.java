
package com.example.retailinsightservice.saleschannel;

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

public class SalesChannelExpression<T, E, U extends SalesChannel> extends ExpressionAdaptor<T, E, U> implements BaseEntityExpression<T, U> {
    public SalesChannelExpression(Expression<T, U> expression){
        super(expression);
    }

    public SalesChannelExpression(Expression<T, E> expression, Function<E, U> function){
        super(expression, function);
    }

     public SalesChannelExpression<T, U, U> save(UserContext userContext){
        return new SalesChannelExpression(this, $it -> ((SalesChannel)$it).auditAs("Saved by Expression").save(userContext));
     }

     public SalesChannelExpression<T, U, U> save(String intent, UserContext userContext){
        return new SalesChannelExpression(this, $it -> ((SalesChannel)$it).auditAs(intent).save(userContext));
     }

     public boolean isNull() {
        return resolve() == null;
     }


    public RetailGroupExpression<T, U, RetailGroup> getRetailGroup(){
       return new RetailGroupExpression(loaded("retail_group", "getRetailGroup", SalesChannel::getRetailGroup));
    }

    public SalesChannelExpression<T, U, U> updateRetailGroup(RetailGroup retailGroup){
       return new SalesChannelExpression(this, $it ->  ((SalesChannel)$it).updateRetailGroup(retailGroup));
    }

    public Expression<T, String> getName(){
       return loaded("name", "getName", SalesChannel::getName);
    }
    public SalesChannelExpression<T, U, U> updateName(String name){
       return new SalesChannelExpression(this, $it ->  ((SalesChannel)$it).updateName(name));
    }

    public Expression<T, String> getCode(){
       return loaded("code", "getCode", SalesChannel::getCode);
    }
    public SalesChannelExpression<T, U, U> updateCode(String code){
       return new SalesChannelExpression(this, $it ->  ((SalesChannel)$it).updateCode(code));
    }

    public Expression<T, String> getColor(){
       return loaded("color", "getColor", SalesChannel::getColor);
    }
    public SalesChannelExpression<T, U, U> updateColor(String color){
       return new SalesChannelExpression(this, $it ->  ((SalesChannel)$it).updateColor(color));
    }

    public Expression<T, BigDecimal> getDisplayOrder(){
       return loaded("display_order", "getDisplayOrder", SalesChannel::getDisplayOrder);
    }
    public SalesChannelExpression<T, U, U> updateDisplayOrder(BigDecimal displayOrder){
       return new SalesChannelExpression(this, $it ->  ((SalesChannel)$it).updateDisplayOrder(displayOrder));
    }

    public Expression<T, BigDecimal> getProgress(){
       return loaded("progress", "getProgress", SalesChannel::getProgress);
    }
    public SalesChannelExpression<T, U, U> updateProgress(BigDecimal progress){
       return new SalesChannelExpression(this, $it ->  ((SalesChannel)$it).updateProgress(progress));
    }

    public SalesOrderListExpression<T, U, SalesOrder> getSalesOrderList(){
        return new SalesOrderListExpression(loaded("sales_order_list", "getSalesOrderList", SalesChannel::getSalesOrderList));
    }
    public SalesChannelExpression<T, U, U> addSalesOrder(SalesOrder salesOrder){
       return new SalesChannelExpression(this, $it ->  ((SalesChannel)$it).addSalesOrder(salesOrder));
    }
}