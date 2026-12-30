
package com.example.retailinsightservice.retailstore;

import io.teaql.core.SmartList;
import io.teaql.core.value.Expression;
import io.teaql.core.value.SmartListExpression;
import java.util.function.Function;

public class RetailStoreListExpression<T, E, U extends RetailStore> extends SmartListExpression<T, E, U> {
    public RetailStoreListExpression(Expression<T, SmartList<U>> expression){
        super(expression);
    }

    public RetailStoreListExpression(Expression<T, E> expression, Function<E, SmartList<U>> function){
        super(expression, function);
    }

    public RetailStoreExpression<T, U, U> first() {
       return new RetailStoreExpression(super.first());
    }

    public RetailStoreExpression<T, U, U> get(int index) {
      return new RetailStoreExpression(super.get(index));
    }
}