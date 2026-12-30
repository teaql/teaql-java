
package com.example.retailinsightservice.stockitem;

import io.teaql.core.SmartList;
import io.teaql.core.value.Expression;
import io.teaql.core.value.SmartListExpression;
import java.util.function.Function;

public class StockItemListExpression<T, E, U extends StockItem> extends SmartListExpression<T, E, U> {
    public StockItemListExpression(Expression<T, SmartList<U>> expression){
        super(expression);
    }

    public StockItemListExpression(Expression<T, E> expression, Function<E, SmartList<U>> function){
        super(expression, function);
    }

    public StockItemExpression<T, U, U> first() {
       return new StockItemExpression(super.first());
    }

    public StockItemExpression<T, U, U> get(int index) {
      return new StockItemExpression(super.get(index));
    }
}