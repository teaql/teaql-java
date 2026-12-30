
package com.example.retailinsightservice.retailstore;

import com.example.retailinsightservice.salesorder.SalesOrder;
import com.example.retailinsightservice.salesorder.SalesOrderListExpression;
import com.example.retailinsightservice.salesregion.SalesRegion;
import com.example.retailinsightservice.salesregion.SalesRegionExpression;
import io.teaql.core.UserContext;
import io.teaql.core.value.BaseEntityExpression;
import io.teaql.core.value.Expression;
import io.teaql.core.value.ExpressionAdaptor;
import java.time.LocalDateTime;
import java.util.function.Function;

public class RetailStoreExpression<T, E, U extends RetailStore> extends ExpressionAdaptor<T, E, U> implements BaseEntityExpression<T, U> {
    public RetailStoreExpression(Expression<T, U> expression){
        super(expression);
    }

    public RetailStoreExpression(Expression<T, E> expression, Function<E, U> function){
        super(expression, function);
    }

     public RetailStoreExpression<T, U, U> save(UserContext userContext){
        return new RetailStoreExpression(this, $it -> ((RetailStore)$it).auditAs("Saved by Expression").save(userContext));
     }

     public RetailStoreExpression<T, U, U> save(String intent, UserContext userContext){
        return new RetailStoreExpression(this, $it -> ((RetailStore)$it).auditAs(intent).save(userContext));
     }

     public boolean isNull() {
        return resolve() == null;
     }


    public SalesRegionExpression<T, U, SalesRegion> getSalesRegion(){
       return new SalesRegionExpression(loaded("sales_region", "getSalesRegion", RetailStore::getSalesRegion));
    }

    public RetailStoreExpression<T, U, U> updateSalesRegion(SalesRegion salesRegion){
       return new RetailStoreExpression(this, $it ->  ((RetailStore)$it).updateSalesRegion(salesRegion));
    }

    public Expression<T, String> getStoreCode(){
       return loaded("store_code", "getStoreCode", RetailStore::getStoreCode);
    }
    public RetailStoreExpression<T, U, U> updateStoreCode(String storeCode){
       return new RetailStoreExpression(this, $it ->  ((RetailStore)$it).updateStoreCode(storeCode));
    }

    public Expression<T, String> getName(){
       return loaded("name", "getName", RetailStore::getName);
    }
    public RetailStoreExpression<T, U, U> updateName(String name){
       return new RetailStoreExpression(this, $it ->  ((RetailStore)$it).updateName(name));
    }

    public Expression<T, Integer> getFloorSqm(){
       return loaded("floor_sqm", "getFloorSqm", RetailStore::getFloorSqm);
    }
    public RetailStoreExpression<T, U, U> updateFloorSqm(Integer floorSqm){
       return new RetailStoreExpression(this, $it ->  ((RetailStore)$it).updateFloorSqm(floorSqm));
    }

    public Expression<T, LocalDateTime> getCreateTime(){
       return loaded("create_time", "getCreateTime", RetailStore::getCreateTime);
    }
    public RetailStoreExpression<T, U, U> updateCreateTime(LocalDateTime createTime){
       return new RetailStoreExpression(this, $it ->  ((RetailStore)$it).updateCreateTime(createTime));
    }

    public Expression<T, LocalDateTime> getUpdateTime(){
       return loaded("update_time", "getUpdateTime", RetailStore::getUpdateTime);
    }
    public RetailStoreExpression<T, U, U> updateUpdateTime(LocalDateTime updateTime){
       return new RetailStoreExpression(this, $it ->  ((RetailStore)$it).updateUpdateTime(updateTime));
    }

    public SalesOrderListExpression<T, U, SalesOrder> getSalesOrderList(){
        return new SalesOrderListExpression(loaded("sales_order_list", "getSalesOrderList", RetailStore::getSalesOrderList));
    }
    public RetailStoreExpression<T, U, U> addSalesOrder(SalesOrder salesOrder){
       return new RetailStoreExpression(this, $it ->  ((RetailStore)$it).addSalesOrder(salesOrder));
    }
}