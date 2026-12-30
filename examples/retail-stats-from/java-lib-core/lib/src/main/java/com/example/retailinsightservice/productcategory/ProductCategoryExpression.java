
package com.example.retailinsightservice.productcategory;

import com.example.retailinsightservice.retailgroup.RetailGroup;
import com.example.retailinsightservice.retailgroup.RetailGroupExpression;
import com.example.retailinsightservice.stockitem.StockItem;
import com.example.retailinsightservice.stockitem.StockItemListExpression;
import io.teaql.core.UserContext;
import io.teaql.core.value.BaseEntityExpression;
import io.teaql.core.value.Expression;
import io.teaql.core.value.ExpressionAdaptor;
import java.time.LocalDateTime;
import java.util.function.Function;

public class ProductCategoryExpression<T, E, U extends ProductCategory> extends ExpressionAdaptor<T, E, U> implements BaseEntityExpression<T, U> {
    public ProductCategoryExpression(Expression<T, U> expression){
        super(expression);
    }

    public ProductCategoryExpression(Expression<T, E> expression, Function<E, U> function){
        super(expression, function);
    }

     public ProductCategoryExpression<T, U, U> save(UserContext userContext){
        return new ProductCategoryExpression(this, $it -> ((ProductCategory)$it).auditAs("Saved by Expression").save(userContext));
     }

     public ProductCategoryExpression<T, U, U> save(String intent, UserContext userContext){
        return new ProductCategoryExpression(this, $it -> ((ProductCategory)$it).auditAs(intent).save(userContext));
     }

     public boolean isNull() {
        return resolve() == null;
     }


    public RetailGroupExpression<T, U, RetailGroup> getRetailGroup(){
       return new RetailGroupExpression(loaded("retail_group", "getRetailGroup", ProductCategory::getRetailGroup));
    }

    public ProductCategoryExpression<T, U, U> updateRetailGroup(RetailGroup retailGroup){
       return new ProductCategoryExpression(this, $it ->  ((ProductCategory)$it).updateRetailGroup(retailGroup));
    }

    public Expression<T, String> getName(){
       return loaded("name", "getName", ProductCategory::getName);
    }
    public ProductCategoryExpression<T, U, U> updateName(String name){
       return new ProductCategoryExpression(this, $it ->  ((ProductCategory)$it).updateName(name));
    }

    public Expression<T, String> getCategoryCode(){
       return loaded("category_code", "getCategoryCode", ProductCategory::getCategoryCode);
    }
    public ProductCategoryExpression<T, U, U> updateCategoryCode(String categoryCode){
       return new ProductCategoryExpression(this, $it ->  ((ProductCategory)$it).updateCategoryCode(categoryCode));
    }

    public Expression<T, LocalDateTime> getCreateTime(){
       return loaded("create_time", "getCreateTime", ProductCategory::getCreateTime);
    }
    public ProductCategoryExpression<T, U, U> updateCreateTime(LocalDateTime createTime){
       return new ProductCategoryExpression(this, $it ->  ((ProductCategory)$it).updateCreateTime(createTime));
    }

    public Expression<T, LocalDateTime> getUpdateTime(){
       return loaded("update_time", "getUpdateTime", ProductCategory::getUpdateTime);
    }
    public ProductCategoryExpression<T, U, U> updateUpdateTime(LocalDateTime updateTime){
       return new ProductCategoryExpression(this, $it ->  ((ProductCategory)$it).updateUpdateTime(updateTime));
    }

    public StockItemListExpression<T, U, StockItem> getStockItemList(){
        return new StockItemListExpression(loaded("stock_item_list", "getStockItemList", ProductCategory::getStockItemList));
    }
    public ProductCategoryExpression<T, U, U> addStockItem(StockItem stockItem){
       return new ProductCategoryExpression(this, $it ->  ((ProductCategory)$it).addStockItem(stockItem));
    }
}