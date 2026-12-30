
package com.example.retailinsightservice.refundstatus;

import com.example.retailinsightservice.retailgroup.RetailGroup;
import com.example.retailinsightservice.retailgroup.RetailGroupChecker;
import com.example.retailinsightservice.returncredit.ReturnCredit;
import com.example.retailinsightservice.returncredit.ReturnCreditChecker;
import io.teaql.core.UserContext;
import io.teaql.core.checker.Checker;
import io.teaql.core.checker.ObjectLocation;
import java.math.BigDecimal;

public class RefundStatusChecker implements Checker<RefundStatus>{

    public String type(){
        return RefundStatus.INTERNAL_TYPE;
    }

    public void checkAndFix(UserContext _context, RefundStatus refundStatus, ObjectLocation _parentLocation){
        if(needCheck(_context, refundStatus)){
            markAsChecked(_context, refundStatus);
            doCheck(_context, refundStatus, _parentLocation);
        }
    }

    public void doCheck(UserContext _context, RefundStatus refundStatus, ObjectLocation _parentLocation){
      if((refundStatus == null)){
         return;
      }
      boolean _contextFixEligible = needContextFix(_context, refundStatus);
      if(refundStatus.needPersist()){
      }
      if(refundStatus.newItem()){
      }else if(refundStatus.updateItem()){
        if(!refundStatus.isPropertyLoaded("retail_group")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "retail_group"), "Mutation requires a fully loaded entity");
        }
        if(!refundStatus.isPropertyLoaded("name")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "name"), "Mutation requires a fully loaded entity");
        }
        if(!refundStatus.isPropertyLoaded("code")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "code"), "Mutation requires a fully loaded entity");
        }
        if(!refundStatus.isPropertyLoaded("color")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "color"), "Mutation requires a fully loaded entity");
        }
        if(!refundStatus.isPropertyLoaded("display_order")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "display_order"), "Mutation requires a fully loaded entity");
        }
        if(!refundStatus.isPropertyLoaded("progress")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "progress"), "Mutation requires a fully loaded entity");
        }

      }
      checkRetailGroup(_context, refundStatus.getProperty(RefundStatus.RETAIL_GROUP_PROPERTY), newLocation(_parentLocation, "retail_group"));
      checkName(_context, refundStatus.getProperty(RefundStatus.NAME_PROPERTY), newLocation(_parentLocation, "name"));
      checkCode(_context, refundStatus.getProperty(RefundStatus.CODE_PROPERTY), newLocation(_parentLocation, "code"));
      checkColor(_context, refundStatus.getProperty(RefundStatus.COLOR_PROPERTY), newLocation(_parentLocation, "color"));
      checkDisplayOrder(_context, refundStatus.getProperty(RefundStatus.DISPLAY_ORDER_PROPERTY), newLocation(_parentLocation, "display_order"));
      checkProgress(_context, refundStatus.getProperty(RefundStatus.PROGRESS_PROPERTY), newLocation(_parentLocation, "progress"));
      for(int i = 0; refundStatus.getReturnCreditList() != null && i < refundStatus.getReturnCreditList().size(); i++){
         ReturnCredit returnCredit = refundStatus.getReturnCreditList().get(i);
         new ReturnCreditChecker().checkAndFix(_context, returnCredit, newLocation(_parentLocation, "return_credit_list", i));
      }
    }

    public void checkRetailGroup(UserContext _context, RetailGroup retailGroup, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, retailGroup);
    if((retailGroup == null)){
        return;
    }
    new RetailGroupChecker().checkAndFix(_context, retailGroup, _parentLocation);
    }
    public void checkName(UserContext _context, String name, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, name);
    if((name == null)){
        return;
    }
    maxStringCheck(_context, _parentLocation, 100, name);

    }
    public void checkCode(UserContext _context, String code, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, code);
    if((code == null)){
        return;
    }
    maxStringCheck(_context, _parentLocation, 100, code);

    }
    public void checkColor(UserContext _context, String color, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, color);
    if((color == null)){
        return;
    }
    maxStringCheck(_context, _parentLocation, 100, color);

    }
    public void checkDisplayOrder(UserContext _context, BigDecimal displayOrder, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, displayOrder);
    if((displayOrder == null)){
        return;
    }
    }
    public void checkProgress(UserContext _context, BigDecimal progress, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, progress);
    if((progress == null)){
        return;
    }
    }
}