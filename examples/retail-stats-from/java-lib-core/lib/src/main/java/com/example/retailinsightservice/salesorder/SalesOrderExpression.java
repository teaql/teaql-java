
package com.example.retailinsightservice.salesorder;

import com.example.retailinsightservice.memberaccount.MemberAccount;
import com.example.retailinsightservice.memberaccount.MemberAccountExpression;
import com.example.retailinsightservice.orderstatus.OrderStatus;
import com.example.retailinsightservice.orderstatus.OrderStatusExpression;
import com.example.retailinsightservice.retailstore.RetailStore;
import com.example.retailinsightservice.retailstore.RetailStoreExpression;
import com.example.retailinsightservice.saleschannel.SalesChannel;
import com.example.retailinsightservice.saleschannel.SalesChannelExpression;
import com.example.retailinsightservice.salesline.SalesLine;
import com.example.retailinsightservice.salesline.SalesLineListExpression;
import io.teaql.core.UserContext;
import io.teaql.core.value.BaseEntityExpression;
import io.teaql.core.value.Expression;
import io.teaql.core.value.ExpressionAdaptor;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.function.Function;

public class SalesOrderExpression<T, E, U extends SalesOrder> extends ExpressionAdaptor<T, E, U> implements BaseEntityExpression<T, U> {
    public SalesOrderExpression(Expression<T, U> expression){
        super(expression);
    }

    public SalesOrderExpression(Expression<T, E> expression, Function<E, U> function){
        super(expression, function);
    }

     public SalesOrderExpression<T, U, U> save(UserContext userContext){
        return new SalesOrderExpression(this, $it -> ((SalesOrder)$it).auditAs("Saved by Expression").save(userContext));
     }

     public SalesOrderExpression<T, U, U> save(String intent, UserContext userContext){
        return new SalesOrderExpression(this, $it -> ((SalesOrder)$it).auditAs(intent).save(userContext));
     }

     public boolean isNull() {
        return resolve() == null;
     }


    public RetailStoreExpression<T, U, RetailStore> getRetailStore(){
       return new RetailStoreExpression(loaded("retail_store", "getRetailStore", SalesOrder::getRetailStore));
    }

    public SalesOrderExpression<T, U, U> updateRetailStore(RetailStore retailStore){
       return new SalesOrderExpression(this, $it ->  ((SalesOrder)$it).updateRetailStore(retailStore));
    }

    public MemberAccountExpression<T, U, MemberAccount> getMemberAccount(){
       return new MemberAccountExpression(loaded("member_account", "getMemberAccount", SalesOrder::getMemberAccount));
    }

    public SalesOrderExpression<T, U, U> updateMemberAccount(MemberAccount memberAccount){
       return new SalesOrderExpression(this, $it ->  ((SalesOrder)$it).updateMemberAccount(memberAccount));
    }

    public SalesChannelExpression<T, U, SalesChannel> getSalesChannel(){
       return new SalesChannelExpression(loaded("sales_channel", "getSalesChannel", SalesOrder::getSalesChannel));
    }

    public SalesOrderExpression<T, U, U> updateSalesChannelToOnline(){
       return new SalesOrderExpression(this, $it ->  ((SalesOrder)$it).updateSalesChannelToOnline());
    }
    public SalesOrderExpression<T, U, U> updateSalesChannelToCounter(){
       return new SalesOrderExpression(this, $it ->  ((SalesOrder)$it).updateSalesChannelToCounter());
    }

    public OrderStatusExpression<T, U, OrderStatus> getOrderStatus(){
       return new OrderStatusExpression(loaded("order_status", "getOrderStatus", SalesOrder::getOrderStatus));
    }

    public SalesOrderExpression<T, U, U> updateOrderStatusToDraft(){
       return new SalesOrderExpression(this, $it ->  ((SalesOrder)$it).updateOrderStatusToDraft());
    }
    public SalesOrderExpression<T, U, U> updateOrderStatusToConfirmed(){
       return new SalesOrderExpression(this, $it ->  ((SalesOrder)$it).updateOrderStatusToConfirmed());
    }
    public SalesOrderExpression<T, U, U> updateOrderStatusToPaid(){
       return new SalesOrderExpression(this, $it ->  ((SalesOrder)$it).updateOrderStatusToPaid());
    }
    public SalesOrderExpression<T, U, U> updateOrderStatusToCancelled(){
       return new SalesOrderExpression(this, $it ->  ((SalesOrder)$it).updateOrderStatusToCancelled());
    }

    public Expression<T, String> getOrderNumber(){
       return loaded("order_number", "getOrderNumber", SalesOrder::getOrderNumber);
    }
    public SalesOrderExpression<T, U, U> updateOrderNumber(String orderNumber){
       return new SalesOrderExpression(this, $it ->  ((SalesOrder)$it).updateOrderNumber(orderNumber));
    }

    public Expression<T, LocalDate> getBusinessDate(){
       return loaded("business_date", "getBusinessDate", SalesOrder::getBusinessDate);
    }
    public SalesOrderExpression<T, U, U> updateBusinessDate(LocalDate businessDate){
       return new SalesOrderExpression(this, $it ->  ((SalesOrder)$it).updateBusinessDate(businessDate));
    }

    public Expression<T, String> getCurrencyCode(){
       return loaded("currency_code", "getCurrencyCode", SalesOrder::getCurrencyCode);
    }
    public SalesOrderExpression<T, U, U> updateCurrencyCode(String currencyCode){
       return new SalesOrderExpression(this, $it ->  ((SalesOrder)$it).updateCurrencyCode(currencyCode));
    }

    public Expression<T, Integer> getTotalMinor(){
       return loaded("total_minor", "getTotalMinor", SalesOrder::getTotalMinor);
    }
    public SalesOrderExpression<T, U, U> updateTotalMinor(Integer totalMinor){
       return new SalesOrderExpression(this, $it ->  ((SalesOrder)$it).updateTotalMinor(totalMinor));
    }

    public Expression<T, Integer> getCostMinor(){
       return loaded("cost_minor", "getCostMinor", SalesOrder::getCostMinor);
    }
    public SalesOrderExpression<T, U, U> updateCostMinor(Integer costMinor){
       return new SalesOrderExpression(this, $it ->  ((SalesOrder)$it).updateCostMinor(costMinor));
    }

    public Expression<T, LocalDateTime> getCreateTime(){
       return loaded("create_time", "getCreateTime", SalesOrder::getCreateTime);
    }
    public SalesOrderExpression<T, U, U> updateCreateTime(LocalDateTime createTime){
       return new SalesOrderExpression(this, $it ->  ((SalesOrder)$it).updateCreateTime(createTime));
    }

    public Expression<T, LocalDateTime> getUpdateTime(){
       return loaded("update_time", "getUpdateTime", SalesOrder::getUpdateTime);
    }
    public SalesOrderExpression<T, U, U> updateUpdateTime(LocalDateTime updateTime){
       return new SalesOrderExpression(this, $it ->  ((SalesOrder)$it).updateUpdateTime(updateTime));
    }

    public SalesLineListExpression<T, U, SalesLine> getSalesLineList(){
        return new SalesLineListExpression(loaded("sales_line_list", "getSalesLineList", SalesOrder::getSalesLineList));
    }
    public SalesOrderExpression<T, U, U> addSalesLine(SalesLine salesLine){
       return new SalesOrderExpression(this, $it ->  ((SalesOrder)$it).addSalesLine(salesLine));
    }
}