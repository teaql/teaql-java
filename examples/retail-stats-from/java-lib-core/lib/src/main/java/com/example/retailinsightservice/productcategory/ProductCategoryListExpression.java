
package com.example.retailinsightservice.productcategory;

import io.teaql.core.SmartList;
import io.teaql.core.value.Expression;
import io.teaql.core.value.SmartListExpression;
import java.util.function.Function;

public class ProductCategoryListExpression<T, E, U extends ProductCategory> extends SmartListExpression<T, E, U> {
    public ProductCategoryListExpression(Expression<T, SmartList<U>> expression){
        super(expression);
    }

    public ProductCategoryListExpression(Expression<T, E> expression, Function<E, SmartList<U>> function){
        super(expression, function);
    }

    public ProductCategoryExpression<T, U, U> first() {
       return new ProductCategoryExpression(super.first());
    }

    public ProductCategoryExpression<T, U, U> get(int index) {
      return new ProductCategoryExpression(super.get(index));
    }
}