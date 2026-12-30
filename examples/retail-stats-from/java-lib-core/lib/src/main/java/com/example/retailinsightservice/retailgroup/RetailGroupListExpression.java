
package com.example.retailinsightservice.retailgroup;

import io.teaql.core.SmartList;
import io.teaql.core.value.Expression;
import io.teaql.core.value.SmartListExpression;
import java.util.function.Function;

public class RetailGroupListExpression<T, E, U extends RetailGroup> extends SmartListExpression<T, E, U> {
    public RetailGroupListExpression(Expression<T, SmartList<U>> expression){
        super(expression);
    }

    public RetailGroupListExpression(Expression<T, E> expression, Function<E, SmartList<U>> function){
        super(expression, function);
    }

    public RetailGroupExpression<T, U, U> first() {
       return new RetailGroupExpression(super.first());
    }

    public RetailGroupExpression<T, U, U> get(int index) {
      return new RetailGroupExpression(super.get(index));
    }
}