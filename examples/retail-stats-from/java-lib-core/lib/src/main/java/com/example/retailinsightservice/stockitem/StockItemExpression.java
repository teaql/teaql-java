
package com.example.retailinsightservice.stockitem;

import com.example.retailinsightservice.productcategory.ProductCategory;
import com.example.retailinsightservice.productcategory.ProductCategoryExpression;
import com.example.retailinsightservice.salesline.SalesLine;
import com.example.retailinsightservice.salesline.SalesLineListExpression;
import io.teaql.core.UserContext;
import io.teaql.core.value.BaseEntityExpression;
import io.teaql.core.value.Expression;
import io.teaql.core.value.ExpressionAdaptor;
import java.time.LocalDateTime;
import java.util.function.Function;

public class StockItemExpression<T, E, U extends StockItem> extends ExpressionAdaptor<T, E, U> implements BaseEntityExpression<T, U> {
    public StockItemExpression(Expression<T, U> expression){
        super(expression);
    }

    public StockItemExpression(Expression<T, E> expression, Function<E, U> function){
        super(expression, function);
    }

     public StockItemExpression<T, U, U> save(UserContext userContext){
        return new StockItemExpression(this, $it -> ((StockItem)$it).auditAs("Saved by Expression").save(userContext));
     }

     public StockItemExpression<T, U, U> save(String intent, UserContext userContext){
        return new StockItemExpression(this, $it -> ((StockItem)$it).auditAs(intent).save(userContext));
     }

     public boolean isNull() {
        return resolve() == null;
     }


    public ProductCategoryExpression<T, U, ProductCategory> getProductCategory(){
       return new ProductCategoryExpression(loaded("product_category", "getProductCategory", StockItem::getProductCategory));
    }

    public StockItemExpression<T, U, U> updateProductCategory(ProductCategory productCategory){
       return new StockItemExpression(this, $it ->  ((StockItem)$it).updateProductCategory(productCategory));
    }

    public Expression<T, String> getSkuCode(){
       return loaded("sku_code", "getSkuCode", StockItem::getSkuCode);
    }
    public StockItemExpression<T, U, U> updateSkuCode(String skuCode){
       return new StockItemExpression(this, $it ->  ((StockItem)$it).updateSkuCode(skuCode));
    }

    public Expression<T, String> getName(){
       return loaded("name", "getName", StockItem::getName);
    }
    public StockItemExpression<T, U, U> updateName(String name){
       return new StockItemExpression(this, $it ->  ((StockItem)$it).updateName(name));
    }

    public Expression<T, LocalDateTime> getCreateTime(){
       return loaded("create_time", "getCreateTime", StockItem::getCreateTime);
    }
    public StockItemExpression<T, U, U> updateCreateTime(LocalDateTime createTime){
       return new StockItemExpression(this, $it ->  ((StockItem)$it).updateCreateTime(createTime));
    }

    public Expression<T, LocalDateTime> getUpdateTime(){
       return loaded("update_time", "getUpdateTime", StockItem::getUpdateTime);
    }
    public StockItemExpression<T, U, U> updateUpdateTime(LocalDateTime updateTime){
       return new StockItemExpression(this, $it ->  ((StockItem)$it).updateUpdateTime(updateTime));
    }

    public SalesLineListExpression<T, U, SalesLine> getSalesLineList(){
        return new SalesLineListExpression(loaded("sales_line_list", "getSalesLineList", StockItem::getSalesLineList));
    }
    public StockItemExpression<T, U, U> addSalesLine(SalesLine salesLine){
       return new StockItemExpression(this, $it ->  ((StockItem)$it).addSalesLine(salesLine));
    }
}