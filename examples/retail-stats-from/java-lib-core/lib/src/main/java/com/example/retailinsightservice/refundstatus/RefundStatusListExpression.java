
package com.example.retailinsightservice.refundstatus;

import io.teaql.core.SmartList;
import io.teaql.core.value.Expression;
import io.teaql.core.value.SmartListExpression;
import java.util.function.Function;

public class RefundStatusListExpression<T, E, U extends RefundStatus> extends SmartListExpression<T, E, U> {
    public RefundStatusListExpression(Expression<T, SmartList<U>> expression){
        super(expression);
    }

    public RefundStatusListExpression(Expression<T, E> expression, Function<E, SmartList<U>> function){
        super(expression, function);
    }

    public RefundStatusExpression<T, U, U> first() {
       return new RefundStatusExpression(super.first());
    }

    public RefundStatusExpression<T, U, U> get(int index) {
      return new RefundStatusExpression(super.get(index));
    }
}