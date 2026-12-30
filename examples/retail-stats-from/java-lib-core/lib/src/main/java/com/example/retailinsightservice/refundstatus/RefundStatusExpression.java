
package com.example.retailinsightservice.refundstatus;

import com.example.retailinsightservice.retailgroup.RetailGroup;
import com.example.retailinsightservice.retailgroup.RetailGroupExpression;
import com.example.retailinsightservice.returncredit.ReturnCredit;
import com.example.retailinsightservice.returncredit.ReturnCreditListExpression;
import io.teaql.core.UserContext;
import io.teaql.core.value.BaseEntityExpression;
import io.teaql.core.value.Expression;
import io.teaql.core.value.ExpressionAdaptor;
import java.math.BigDecimal;
import java.util.function.Function;

public class RefundStatusExpression<T, E, U extends RefundStatus> extends ExpressionAdaptor<T, E, U> implements BaseEntityExpression<T, U> {
    public RefundStatusExpression(Expression<T, U> expression){
        super(expression);
    }

    public RefundStatusExpression(Expression<T, E> expression, Function<E, U> function){
        super(expression, function);
    }

     public RefundStatusExpression<T, U, U> save(UserContext userContext){
        return new RefundStatusExpression(this, $it -> ((RefundStatus)$it).auditAs("Saved by Expression").save(userContext));
     }

     public RefundStatusExpression<T, U, U> save(String intent, UserContext userContext){
        return new RefundStatusExpression(this, $it -> ((RefundStatus)$it).auditAs(intent).save(userContext));
     }

     public boolean isNull() {
        return resolve() == null;
     }


    public RetailGroupExpression<T, U, RetailGroup> getRetailGroup(){
       return new RetailGroupExpression(loaded("retail_group", "getRetailGroup", RefundStatus::getRetailGroup));
    }

    public RefundStatusExpression<T, U, U> updateRetailGroup(RetailGroup retailGroup){
       return new RefundStatusExpression(this, $it ->  ((RefundStatus)$it).updateRetailGroup(retailGroup));
    }

    public Expression<T, String> getName(){
       return loaded("name", "getName", RefundStatus::getName);
    }
    public RefundStatusExpression<T, U, U> updateName(String name){
       return new RefundStatusExpression(this, $it ->  ((RefundStatus)$it).updateName(name));
    }

    public Expression<T, String> getCode(){
       return loaded("code", "getCode", RefundStatus::getCode);
    }
    public RefundStatusExpression<T, U, U> updateCode(String code){
       return new RefundStatusExpression(this, $it ->  ((RefundStatus)$it).updateCode(code));
    }

    public Expression<T, String> getColor(){
       return loaded("color", "getColor", RefundStatus::getColor);
    }
    public RefundStatusExpression<T, U, U> updateColor(String color){
       return new RefundStatusExpression(this, $it ->  ((RefundStatus)$it).updateColor(color));
    }

    public Expression<T, BigDecimal> getDisplayOrder(){
       return loaded("display_order", "getDisplayOrder", RefundStatus::getDisplayOrder);
    }
    public RefundStatusExpression<T, U, U> updateDisplayOrder(BigDecimal displayOrder){
       return new RefundStatusExpression(this, $it ->  ((RefundStatus)$it).updateDisplayOrder(displayOrder));
    }

    public Expression<T, BigDecimal> getProgress(){
       return loaded("progress", "getProgress", RefundStatus::getProgress);
    }
    public RefundStatusExpression<T, U, U> updateProgress(BigDecimal progress){
       return new RefundStatusExpression(this, $it ->  ((RefundStatus)$it).updateProgress(progress));
    }

    public ReturnCreditListExpression<T, U, ReturnCredit> getReturnCreditList(){
        return new ReturnCreditListExpression(loaded("return_credit_list", "getReturnCreditList", RefundStatus::getReturnCreditList));
    }
    public RefundStatusExpression<T, U, U> addReturnCredit(ReturnCredit returnCredit){
       return new RefundStatusExpression(this, $it ->  ((RefundStatus)$it).addReturnCredit(returnCredit));
    }
}