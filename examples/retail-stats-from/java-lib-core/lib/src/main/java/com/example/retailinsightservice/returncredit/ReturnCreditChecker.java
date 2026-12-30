
package com.example.retailinsightservice.returncredit;

import com.example.retailinsightservice.refundstatus.RefundStatus;
import com.example.retailinsightservice.refundstatus.RefundStatusChecker;
import com.example.retailinsightservice.salesline.SalesLine;
import com.example.retailinsightservice.salesline.SalesLineChecker;
import io.teaql.core.UserContext;
import io.teaql.core.checker.Checker;
import io.teaql.core.checker.ObjectLocation;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class ReturnCreditChecker implements Checker<ReturnCredit>{

    public String type(){
        return ReturnCredit.INTERNAL_TYPE;
    }

    public void checkAndFix(UserContext _context, ReturnCredit returnCredit, ObjectLocation _parentLocation){
        if(needCheck(_context, returnCredit)){
            markAsChecked(_context, returnCredit);
            doCheck(_context, returnCredit, _parentLocation);
        }
    }

    public void doCheck(UserContext _context, ReturnCredit returnCredit, ObjectLocation _parentLocation){
      if((returnCredit == null)){
         return;
      }
      boolean _contextFixEligible = needContextFix(_context, returnCredit);
      if(returnCredit.needPersist()){
      }
      if(returnCredit.newItem()){
        if(_contextFixEligible){
           applyContextFix(_context, newLocation(_parentLocation, "create_time"), () -> {
           returnCredit.updateCreateTime(_context.evaluate("now"));
           _context.recordFixEvidence(new io.teaql.core.checker.FixEvidence(type(), "create_time",
              "now".equalsIgnoreCase("now") ? io.teaql.core.checker.FixEvidence.Source.CLOCK : io.teaql.core.checker.FixEvidence.Source.CONTEXT,
              "now".equalsIgnoreCase("now") ? "graphClock" : "contextFunction:now"));
           });
        }if(_contextFixEligible){
           applyContextFix(_context, newLocation(_parentLocation, "update_time"), () -> {
           returnCredit.updateUpdateTime(_context.evaluate("now"));
           _context.recordFixEvidence(new io.teaql.core.checker.FixEvidence(type(), "update_time",
              "now".equalsIgnoreCase("now") ? io.teaql.core.checker.FixEvidence.Source.CLOCK : io.teaql.core.checker.FixEvidence.Source.CONTEXT,
              "now".equalsIgnoreCase("now") ? "graphClock" : "contextFunction:now"));
           });
        }
      }else if(returnCredit.updateItem()){
        if(_contextFixEligible){
           applyContextFix(_context, newLocation(_parentLocation, "update_time"), () -> {
           returnCredit.updateUpdateTime(_context.evaluate("now"));
           _context.recordFixEvidence(new io.teaql.core.checker.FixEvidence(type(), "update_time",
              "now".equalsIgnoreCase("now") ? io.teaql.core.checker.FixEvidence.Source.CLOCK : io.teaql.core.checker.FixEvidence.Source.CONTEXT,
              "now".equalsIgnoreCase("now") ? "graphClock" : "contextFunction:now"));
           });
        }
        if(!returnCredit.isPropertyLoaded("sales_line")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "sales_line"), "Mutation requires a fully loaded entity");
        }
        if(!returnCredit.isPropertyLoaded("refund_status")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "refund_status"), "Mutation requires a fully loaded entity");
        }
        if(!returnCredit.isPropertyLoaded("credit_number")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "credit_number"), "Mutation requires a fully loaded entity");
        }
        if(!returnCredit.isPropertyLoaded("credit_date")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "credit_date"), "Mutation requires a fully loaded entity");
        }
        if(!returnCredit.isPropertyLoaded("returned_units")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "returned_units"), "Mutation requires a fully loaded entity");
        }
        if(!returnCredit.isPropertyLoaded("refund_minor")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "refund_minor"), "Mutation requires a fully loaded entity");
        }
        if(!returnCredit.isPropertyLoaded("recovered_cost_minor")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "recovered_cost_minor"), "Mutation requires a fully loaded entity");
        }
        if(!returnCredit.isPropertyLoaded("create_time")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "create_time"), "Mutation requires a fully loaded entity");
        }
        if(!returnCredit.isPropertyLoaded("update_time")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "update_time"), "Mutation requires a fully loaded entity");
        }

      }
      checkSalesLine(_context, returnCredit.getProperty(ReturnCredit.SALES_LINE_PROPERTY), newLocation(_parentLocation, "sales_line"));
      checkRefundStatus(_context, returnCredit.getProperty(ReturnCredit.REFUND_STATUS_PROPERTY), newLocation(_parentLocation, "refund_status"));
      checkCreditNumber(_context, returnCredit.getProperty(ReturnCredit.CREDIT_NUMBER_PROPERTY), newLocation(_parentLocation, "credit_number"));
      checkCreditDate(_context, returnCredit.getProperty(ReturnCredit.CREDIT_DATE_PROPERTY), newLocation(_parentLocation, "credit_date"));
      checkReturnedUnits(_context, returnCredit.getProperty(ReturnCredit.RETURNED_UNITS_PROPERTY), newLocation(_parentLocation, "returned_units"));
      checkRefundMinor(_context, returnCredit.getProperty(ReturnCredit.REFUND_MINOR_PROPERTY), newLocation(_parentLocation, "refund_minor"));
      checkRecoveredCostMinor(_context, returnCredit.getProperty(ReturnCredit.RECOVERED_COST_MINOR_PROPERTY), newLocation(_parentLocation, "recovered_cost_minor"));
      checkCreateTime(_context, returnCredit.getProperty(ReturnCredit.CREATE_TIME_PROPERTY), newLocation(_parentLocation, "create_time"));
      checkUpdateTime(_context, returnCredit.getProperty(ReturnCredit.UPDATE_TIME_PROPERTY), newLocation(_parentLocation, "update_time"));
    }

    public void checkSalesLine(UserContext _context, SalesLine salesLine, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, salesLine);
    if((salesLine == null)){
        return;
    }
    new SalesLineChecker().checkAndFix(_context, salesLine, _parentLocation);
    }
    public void checkRefundStatus(UserContext _context, RefundStatus refundStatus, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, refundStatus);
    if((refundStatus == null)){
        return;
    }
    new RefundStatusChecker().checkAndFix(_context, refundStatus, _parentLocation);
    }
    public void checkCreditNumber(UserContext _context, String creditNumber, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, creditNumber);
    if((creditNumber == null)){
        return;
    }
    maxStringCheck(_context, _parentLocation, 100, creditNumber);

    }
    public void checkCreditDate(UserContext _context, LocalDate creditDate, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, creditDate);
    if((creditDate == null)){
        return;
    }
    }
    public void checkReturnedUnits(UserContext _context, Integer returnedUnits, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, returnedUnits);
    if((returnedUnits == null)){
        return;
    }
    }
    public void checkRefundMinor(UserContext _context, Integer refundMinor, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, refundMinor);
    if((refundMinor == null)){
        return;
    }
    }
    public void checkRecoveredCostMinor(UserContext _context, Integer recoveredCostMinor, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, recoveredCostMinor);
    if((recoveredCostMinor == null)){
        return;
    }
    }
    public void checkCreateTime(UserContext _context, LocalDateTime createTime, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, createTime);
    if((createTime == null)){
        return;
    }
    }
    public void checkUpdateTime(UserContext _context, LocalDateTime updateTime, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, updateTime);
    if((updateTime == null)){
        return;
    }
    }
}