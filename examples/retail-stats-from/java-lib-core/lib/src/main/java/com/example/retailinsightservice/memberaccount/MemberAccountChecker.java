
package com.example.retailinsightservice.memberaccount;

import com.example.retailinsightservice.retailgroup.RetailGroup;
import com.example.retailinsightservice.retailgroup.RetailGroupChecker;
import com.example.retailinsightservice.salesorder.SalesOrder;
import com.example.retailinsightservice.salesorder.SalesOrderChecker;
import io.teaql.core.UserContext;
import io.teaql.core.checker.Checker;
import io.teaql.core.checker.ObjectLocation;
import java.time.LocalDateTime;

public class MemberAccountChecker implements Checker<MemberAccount>{

    public String type(){
        return MemberAccount.INTERNAL_TYPE;
    }

    public void checkAndFix(UserContext _context, MemberAccount memberAccount, ObjectLocation _parentLocation){
        if(needCheck(_context, memberAccount)){
            markAsChecked(_context, memberAccount);
            doCheck(_context, memberAccount, _parentLocation);
        }
    }

    public void doCheck(UserContext _context, MemberAccount memberAccount, ObjectLocation _parentLocation){
      if((memberAccount == null)){
         return;
      }
      boolean _contextFixEligible = needContextFix(_context, memberAccount);
      if(memberAccount.needPersist()){
      }
      if(memberAccount.newItem()){
        if(_contextFixEligible){
           applyContextFix(_context, newLocation(_parentLocation, "create_time"), () -> {
           memberAccount.updateCreateTime(_context.evaluate("now"));
           _context.recordFixEvidence(new io.teaql.core.checker.FixEvidence(type(), "create_time",
              "now".equalsIgnoreCase("now") ? io.teaql.core.checker.FixEvidence.Source.CLOCK : io.teaql.core.checker.FixEvidence.Source.CONTEXT,
              "now".equalsIgnoreCase("now") ? "graphClock" : "contextFunction:now"));
           });
        }if(_contextFixEligible){
           applyContextFix(_context, newLocation(_parentLocation, "update_time"), () -> {
           memberAccount.updateUpdateTime(_context.evaluate("now"));
           _context.recordFixEvidence(new io.teaql.core.checker.FixEvidence(type(), "update_time",
              "now".equalsIgnoreCase("now") ? io.teaql.core.checker.FixEvidence.Source.CLOCK : io.teaql.core.checker.FixEvidence.Source.CONTEXT,
              "now".equalsIgnoreCase("now") ? "graphClock" : "contextFunction:now"));
           });
        }
      }else if(memberAccount.updateItem()){
        if(_contextFixEligible){
           applyContextFix(_context, newLocation(_parentLocation, "update_time"), () -> {
           memberAccount.updateUpdateTime(_context.evaluate("now"));
           _context.recordFixEvidence(new io.teaql.core.checker.FixEvidence(type(), "update_time",
              "now".equalsIgnoreCase("now") ? io.teaql.core.checker.FixEvidence.Source.CLOCK : io.teaql.core.checker.FixEvidence.Source.CONTEXT,
              "now".equalsIgnoreCase("now") ? "graphClock" : "contextFunction:now"));
           });
        }
        if(!memberAccount.isPropertyLoaded("retail_group")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "retail_group"), "Mutation requires a fully loaded entity");
        }
        if(!memberAccount.isPropertyLoaded("member_code")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "member_code"), "Mutation requires a fully loaded entity");
        }
        if(!memberAccount.isPropertyLoaded("create_time")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "create_time"), "Mutation requires a fully loaded entity");
        }
        if(!memberAccount.isPropertyLoaded("update_time")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "update_time"), "Mutation requires a fully loaded entity");
        }

      }
      checkRetailGroup(_context, memberAccount.getProperty(MemberAccount.RETAIL_GROUP_PROPERTY), newLocation(_parentLocation, "retail_group"));
      checkMemberCode(_context, memberAccount.getProperty(MemberAccount.MEMBER_CODE_PROPERTY), newLocation(_parentLocation, "member_code"));
      checkCreateTime(_context, memberAccount.getProperty(MemberAccount.CREATE_TIME_PROPERTY), newLocation(_parentLocation, "create_time"));
      checkUpdateTime(_context, memberAccount.getProperty(MemberAccount.UPDATE_TIME_PROPERTY), newLocation(_parentLocation, "update_time"));
      for(int i = 0; memberAccount.getSalesOrderList() != null && i < memberAccount.getSalesOrderList().size(); i++){
         SalesOrder salesOrder = memberAccount.getSalesOrderList().get(i);
         new SalesOrderChecker().checkAndFix(_context, salesOrder, newLocation(_parentLocation, "sales_order_list", i));
      }
    }

    public void checkRetailGroup(UserContext _context, RetailGroup retailGroup, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, retailGroup);
    if((retailGroup == null)){
        return;
    }
    new RetailGroupChecker().checkAndFix(_context, retailGroup, _parentLocation);
    }
    public void checkMemberCode(UserContext _context, String memberCode, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, memberCode);
    if((memberCode == null)){
        return;
    }
    maxStringCheck(_context, _parentLocation, 100, memberCode);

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