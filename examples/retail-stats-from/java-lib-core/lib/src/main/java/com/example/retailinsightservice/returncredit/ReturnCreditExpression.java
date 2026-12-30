
package com.example.retailinsightservice.returncredit;

import com.example.retailinsightservice.refundstatus.RefundStatus;
import com.example.retailinsightservice.refundstatus.RefundStatusExpression;
import com.example.retailinsightservice.salesline.SalesLine;
import com.example.retailinsightservice.salesline.SalesLineExpression;
import io.teaql.core.UserContext;
import io.teaql.core.value.BaseEntityExpression;
import io.teaql.core.value.Expression;
import io.teaql.core.value.ExpressionAdaptor;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.function.Function;

public class ReturnCreditExpression<T, E, U extends ReturnCredit> extends ExpressionAdaptor<T, E, U> implements BaseEntityExpression<T, U> {
    public ReturnCreditExpression(Expression<T, U> expression){
        super(expression);
    }

    public ReturnCreditExpression(Expression<T, E> expression, Function<E, U> function){
        super(expression, function);
    }

     public ReturnCreditExpression<T, U, U> save(UserContext userContext){
        return new ReturnCreditExpression(this, $it -> ((ReturnCredit)$it).auditAs("Saved by Expression").save(userContext));
     }

     public ReturnCreditExpression<T, U, U> save(String intent, UserContext userContext){
        return new ReturnCreditExpression(this, $it -> ((ReturnCredit)$it).auditAs(intent).save(userContext));
     }

     public boolean isNull() {
        return resolve() == null;
     }


    public SalesLineExpression<T, U, SalesLine> getSalesLine(){
       return new SalesLineExpression(loaded("sales_line", "getSalesLine", ReturnCredit::getSalesLine));
    }

    public ReturnCreditExpression<T, U, U> updateSalesLine(SalesLine salesLine){
       return new ReturnCreditExpression(this, $it ->  ((ReturnCredit)$it).updateSalesLine(salesLine));
    }

    public RefundStatusExpression<T, U, RefundStatus> getRefundStatus(){
       return new RefundStatusExpression(loaded("refund_status", "getRefundStatus", ReturnCredit::getRefundStatus));
    }

    public ReturnCreditExpression<T, U, U> updateRefundStatusToRequested(){
       return new ReturnCreditExpression(this, $it ->  ((ReturnCredit)$it).updateRefundStatusToRequested());
    }
    public ReturnCreditExpression<T, U, U> updateRefundStatusToSettled(){
       return new ReturnCreditExpression(this, $it ->  ((ReturnCredit)$it).updateRefundStatusToSettled());
    }
    public ReturnCreditExpression<T, U, U> updateRefundStatusToRejected(){
       return new ReturnCreditExpression(this, $it ->  ((ReturnCredit)$it).updateRefundStatusToRejected());
    }

    public Expression<T, String> getCreditNumber(){
       return loaded("credit_number", "getCreditNumber", ReturnCredit::getCreditNumber);
    }
    public ReturnCreditExpression<T, U, U> updateCreditNumber(String creditNumber){
       return new ReturnCreditExpression(this, $it ->  ((ReturnCredit)$it).updateCreditNumber(creditNumber));
    }

    public Expression<T, LocalDate> getCreditDate(){
       return loaded("credit_date", "getCreditDate", ReturnCredit::getCreditDate);
    }
    public ReturnCreditExpression<T, U, U> updateCreditDate(LocalDate creditDate){
       return new ReturnCreditExpression(this, $it ->  ((ReturnCredit)$it).updateCreditDate(creditDate));
    }

    public Expression<T, Integer> getReturnedUnits(){
       return loaded("returned_units", "getReturnedUnits", ReturnCredit::getReturnedUnits);
    }
    public ReturnCreditExpression<T, U, U> updateReturnedUnits(Integer returnedUnits){
       return new ReturnCreditExpression(this, $it ->  ((ReturnCredit)$it).updateReturnedUnits(returnedUnits));
    }

    public Expression<T, Integer> getRefundMinor(){
       return loaded("refund_minor", "getRefundMinor", ReturnCredit::getRefundMinor);
    }
    public ReturnCreditExpression<T, U, U> updateRefundMinor(Integer refundMinor){
       return new ReturnCreditExpression(this, $it ->  ((ReturnCredit)$it).updateRefundMinor(refundMinor));
    }

    public Expression<T, Integer> getRecoveredCostMinor(){
       return loaded("recovered_cost_minor", "getRecoveredCostMinor", ReturnCredit::getRecoveredCostMinor);
    }
    public ReturnCreditExpression<T, U, U> updateRecoveredCostMinor(Integer recoveredCostMinor){
       return new ReturnCreditExpression(this, $it ->  ((ReturnCredit)$it).updateRecoveredCostMinor(recoveredCostMinor));
    }

    public Expression<T, LocalDateTime> getCreateTime(){
       return loaded("create_time", "getCreateTime", ReturnCredit::getCreateTime);
    }
    public ReturnCreditExpression<T, U, U> updateCreateTime(LocalDateTime createTime){
       return new ReturnCreditExpression(this, $it ->  ((ReturnCredit)$it).updateCreateTime(createTime));
    }

    public Expression<T, LocalDateTime> getUpdateTime(){
       return loaded("update_time", "getUpdateTime", ReturnCredit::getUpdateTime);
    }
    public ReturnCreditExpression<T, U, U> updateUpdateTime(LocalDateTime updateTime){
       return new ReturnCreditExpression(this, $it ->  ((ReturnCredit)$it).updateUpdateTime(updateTime));
    }

}