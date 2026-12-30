
package com.example.retailinsightservice.memberaccount;

import io.teaql.core.SmartList;
import io.teaql.core.value.Expression;
import io.teaql.core.value.SmartListExpression;
import java.util.function.Function;

public class MemberAccountListExpression<T, E, U extends MemberAccount> extends SmartListExpression<T, E, U> {
    public MemberAccountListExpression(Expression<T, SmartList<U>> expression){
        super(expression);
    }

    public MemberAccountListExpression(Expression<T, E> expression, Function<E, SmartList<U>> function){
        super(expression, function);
    }

    public MemberAccountExpression<T, U, U> first() {
       return new MemberAccountExpression(super.first());
    }

    public MemberAccountExpression<T, U, U> get(int index) {
      return new MemberAccountExpression(super.get(index));
    }
}