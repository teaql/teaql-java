
package com.example.retailinsightservice.salesline;

import io.teaql.core.SmartList;
import io.teaql.core.value.Expression;
import io.teaql.core.value.SmartListExpression;
import java.util.function.Function;

public class SalesLineListExpression<T, E, U extends SalesLine> extends SmartListExpression<T, E, U> {
    public SalesLineListExpression(Expression<T, SmartList<U>> expression){
        super(expression);
    }

    public SalesLineListExpression(Expression<T, E> expression, Function<E, SmartList<U>> function){
        super(expression, function);
    }

    public SalesLineExpression<T, U, U> first() {
       return new SalesLineExpression(super.first());
    }

    public SalesLineExpression<T, U, U> get(int index) {
      return new SalesLineExpression(super.get(index));
    }
}