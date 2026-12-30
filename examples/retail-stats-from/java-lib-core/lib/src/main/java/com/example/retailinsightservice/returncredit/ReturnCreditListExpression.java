
package com.example.retailinsightservice.returncredit;

import io.teaql.core.SmartList;
import io.teaql.core.value.Expression;
import io.teaql.core.value.SmartListExpression;
import java.util.function.Function;

public class ReturnCreditListExpression<T, E, U extends ReturnCredit> extends SmartListExpression<T, E, U> {
    public ReturnCreditListExpression(Expression<T, SmartList<U>> expression){
        super(expression);
    }

    public ReturnCreditListExpression(Expression<T, E> expression, Function<E, SmartList<U>> function){
        super(expression, function);
    }

    public ReturnCreditExpression<T, U, U> first() {
       return new ReturnCreditExpression(super.first());
    }

    public ReturnCreditExpression<T, U, U> get(int index) {
      return new ReturnCreditExpression(super.get(index));
    }
}