
package com.example.retailinsightservice.salesregion;

import io.teaql.core.SmartList;
import io.teaql.core.value.Expression;
import io.teaql.core.value.SmartListExpression;
import java.util.function.Function;

public class SalesRegionListExpression<T, E, U extends SalesRegion> extends SmartListExpression<T, E, U> {
    public SalesRegionListExpression(Expression<T, SmartList<U>> expression){
        super(expression);
    }

    public SalesRegionListExpression(Expression<T, E> expression, Function<E, SmartList<U>> function){
        super(expression, function);
    }

    public SalesRegionExpression<T, U, U> first() {
       return new SalesRegionExpression(super.first());
    }

    public SalesRegionExpression<T, U, U> get(int index) {
      return new SalesRegionExpression(super.get(index));
    }
}