
package com.example.retailinsightservice.salesregion;

import com.example.retailinsightservice.retailgroup.RetailGroup;
import com.example.retailinsightservice.retailgroup.RetailGroupExpression;
import com.example.retailinsightservice.retailstore.RetailStore;
import com.example.retailinsightservice.retailstore.RetailStoreListExpression;
import io.teaql.core.UserContext;
import io.teaql.core.value.BaseEntityExpression;
import io.teaql.core.value.Expression;
import io.teaql.core.value.ExpressionAdaptor;
import java.time.LocalDateTime;
import java.util.function.Function;

public class SalesRegionExpression<T, E, U extends SalesRegion> extends ExpressionAdaptor<T, E, U> implements BaseEntityExpression<T, U> {
    public SalesRegionExpression(Expression<T, U> expression){
        super(expression);
    }

    public SalesRegionExpression(Expression<T, E> expression, Function<E, U> function){
        super(expression, function);
    }

     public SalesRegionExpression<T, U, U> save(UserContext userContext){
        return new SalesRegionExpression(this, $it -> ((SalesRegion)$it).auditAs("Saved by Expression").save(userContext));
     }

     public SalesRegionExpression<T, U, U> save(String intent, UserContext userContext){
        return new SalesRegionExpression(this, $it -> ((SalesRegion)$it).auditAs(intent).save(userContext));
     }

     public boolean isNull() {
        return resolve() == null;
     }


    public RetailGroupExpression<T, U, RetailGroup> getRetailGroup(){
       return new RetailGroupExpression(loaded("retail_group", "getRetailGroup", SalesRegion::getRetailGroup));
    }

    public SalesRegionExpression<T, U, U> updateRetailGroup(RetailGroup retailGroup){
       return new SalesRegionExpression(this, $it ->  ((SalesRegion)$it).updateRetailGroup(retailGroup));
    }

    public Expression<T, String> getRegionCode(){
       return loaded("region_code", "getRegionCode", SalesRegion::getRegionCode);
    }
    public SalesRegionExpression<T, U, U> updateRegionCode(String regionCode){
       return new SalesRegionExpression(this, $it ->  ((SalesRegion)$it).updateRegionCode(regionCode));
    }

    public Expression<T, String> getName(){
       return loaded("name", "getName", SalesRegion::getName);
    }
    public SalesRegionExpression<T, U, U> updateName(String name){
       return new SalesRegionExpression(this, $it ->  ((SalesRegion)$it).updateName(name));
    }

    public Expression<T, LocalDateTime> getCreateTime(){
       return loaded("create_time", "getCreateTime", SalesRegion::getCreateTime);
    }
    public SalesRegionExpression<T, U, U> updateCreateTime(LocalDateTime createTime){
       return new SalesRegionExpression(this, $it ->  ((SalesRegion)$it).updateCreateTime(createTime));
    }

    public Expression<T, LocalDateTime> getUpdateTime(){
       return loaded("update_time", "getUpdateTime", SalesRegion::getUpdateTime);
    }
    public SalesRegionExpression<T, U, U> updateUpdateTime(LocalDateTime updateTime){
       return new SalesRegionExpression(this, $it ->  ((SalesRegion)$it).updateUpdateTime(updateTime));
    }

    public RetailStoreListExpression<T, U, RetailStore> getRetailStoreList(){
        return new RetailStoreListExpression(loaded("retail_store_list", "getRetailStoreList", SalesRegion::getRetailStoreList));
    }
    public SalesRegionExpression<T, U, U> addRetailStore(RetailStore retailStore){
       return new SalesRegionExpression(this, $it ->  ((SalesRegion)$it).addRetailStore(retailStore));
    }
}