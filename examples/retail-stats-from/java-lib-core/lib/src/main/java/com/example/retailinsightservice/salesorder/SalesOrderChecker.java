
package com.example.retailinsightservice.salesorder;

import com.example.retailinsightservice.memberaccount.MemberAccount;
import com.example.retailinsightservice.memberaccount.MemberAccountChecker;
import com.example.retailinsightservice.orderstatus.OrderStatus;
import com.example.retailinsightservice.orderstatus.OrderStatusChecker;
import com.example.retailinsightservice.retailstore.RetailStore;
import com.example.retailinsightservice.retailstore.RetailStoreChecker;
import com.example.retailinsightservice.saleschannel.SalesChannel;
import com.example.retailinsightservice.saleschannel.SalesChannelChecker;
import com.example.retailinsightservice.salesline.SalesLine;
import com.example.retailinsightservice.salesline.SalesLineChecker;
import io.teaql.core.UserContext;
import io.teaql.core.checker.Checker;
import io.teaql.core.checker.ObjectLocation;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class SalesOrderChecker implements Checker<SalesOrder>{

    public String type(){
        return SalesOrder.INTERNAL_TYPE;
    }

    public void checkAndFix(UserContext _context, SalesOrder salesOrder, ObjectLocation _parentLocation){
        if(needCheck(_context, salesOrder)){
            markAsChecked(_context, salesOrder);
            doCheck(_context, salesOrder, _parentLocation);
        }
    }

    public void doCheck(UserContext _context, SalesOrder salesOrder, ObjectLocation _parentLocation){
      if((salesOrder == null)){
         return;
      }
      boolean _contextFixEligible = needContextFix(_context, salesOrder);
      if(salesOrder.needPersist()){
      }
      if(salesOrder.newItem()){
        if(_contextFixEligible){
           applyContextFix(_context, newLocation(_parentLocation, "create_time"), () -> {
           salesOrder.updateCreateTime(_context.evaluate("now"));
           _context.recordFixEvidence(new io.teaql.core.checker.FixEvidence(type(), "create_time",
              "now".equalsIgnoreCase("now") ? io.teaql.core.checker.FixEvidence.Source.CLOCK : io.teaql.core.checker.FixEvidence.Source.CONTEXT,
              "now".equalsIgnoreCase("now") ? "graphClock" : "contextFunction:now"));
           });
        }if(_contextFixEligible){
           applyContextFix(_context, newLocation(_parentLocation, "update_time"), () -> {
           salesOrder.updateUpdateTime(_context.evaluate("now"));
           _context.recordFixEvidence(new io.teaql.core.checker.FixEvidence(type(), "update_time",
              "now".equalsIgnoreCase("now") ? io.teaql.core.checker.FixEvidence.Source.CLOCK : io.teaql.core.checker.FixEvidence.Source.CONTEXT,
              "now".equalsIgnoreCase("now") ? "graphClock" : "contextFunction:now"));
           });
        }
      }else if(salesOrder.updateItem()){
        if(_contextFixEligible){
           applyContextFix(_context, newLocation(_parentLocation, "update_time"), () -> {
           salesOrder.updateUpdateTime(_context.evaluate("now"));
           _context.recordFixEvidence(new io.teaql.core.checker.FixEvidence(type(), "update_time",
              "now".equalsIgnoreCase("now") ? io.teaql.core.checker.FixEvidence.Source.CLOCK : io.teaql.core.checker.FixEvidence.Source.CONTEXT,
              "now".equalsIgnoreCase("now") ? "graphClock" : "contextFunction:now"));
           });
        }
        if(!salesOrder.isPropertyLoaded("retail_store")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "retail_store"), "Mutation requires a fully loaded entity");
        }
        if(!salesOrder.isPropertyLoaded("member_account")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "member_account"), "Mutation requires a fully loaded entity");
        }
        if(!salesOrder.isPropertyLoaded("sales_channel")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "sales_channel"), "Mutation requires a fully loaded entity");
        }
        if(!salesOrder.isPropertyLoaded("order_status")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "order_status"), "Mutation requires a fully loaded entity");
        }
        if(!salesOrder.isPropertyLoaded("order_number")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "order_number"), "Mutation requires a fully loaded entity");
        }
        if(!salesOrder.isPropertyLoaded("business_date")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "business_date"), "Mutation requires a fully loaded entity");
        }
        if(!salesOrder.isPropertyLoaded("currency_code")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "currency_code"), "Mutation requires a fully loaded entity");
        }
        if(!salesOrder.isPropertyLoaded("total_minor")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "total_minor"), "Mutation requires a fully loaded entity");
        }
        if(!salesOrder.isPropertyLoaded("cost_minor")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "cost_minor"), "Mutation requires a fully loaded entity");
        }
        if(!salesOrder.isPropertyLoaded("create_time")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "create_time"), "Mutation requires a fully loaded entity");
        }
        if(!salesOrder.isPropertyLoaded("update_time")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "update_time"), "Mutation requires a fully loaded entity");
        }

      }
      checkRetailStore(_context, salesOrder.getProperty(SalesOrder.RETAIL_STORE_PROPERTY), newLocation(_parentLocation, "retail_store"));
      checkMemberAccount(_context, salesOrder.getProperty(SalesOrder.MEMBER_ACCOUNT_PROPERTY), newLocation(_parentLocation, "member_account"));
      checkSalesChannel(_context, salesOrder.getProperty(SalesOrder.SALES_CHANNEL_PROPERTY), newLocation(_parentLocation, "sales_channel"));
      checkOrderStatus(_context, salesOrder.getProperty(SalesOrder.ORDER_STATUS_PROPERTY), newLocation(_parentLocation, "order_status"));
      checkOrderNumber(_context, salesOrder.getProperty(SalesOrder.ORDER_NUMBER_PROPERTY), newLocation(_parentLocation, "order_number"));
      checkBusinessDate(_context, salesOrder.getProperty(SalesOrder.BUSINESS_DATE_PROPERTY), newLocation(_parentLocation, "business_date"));
      checkCurrencyCode(_context, salesOrder.getProperty(SalesOrder.CURRENCY_CODE_PROPERTY), newLocation(_parentLocation, "currency_code"));
      checkTotalMinor(_context, salesOrder.getProperty(SalesOrder.TOTAL_MINOR_PROPERTY), newLocation(_parentLocation, "total_minor"));
      checkCostMinor(_context, salesOrder.getProperty(SalesOrder.COST_MINOR_PROPERTY), newLocation(_parentLocation, "cost_minor"));
      checkCreateTime(_context, salesOrder.getProperty(SalesOrder.CREATE_TIME_PROPERTY), newLocation(_parentLocation, "create_time"));
      checkUpdateTime(_context, salesOrder.getProperty(SalesOrder.UPDATE_TIME_PROPERTY), newLocation(_parentLocation, "update_time"));
      for(int i = 0; salesOrder.getSalesLineList() != null && i < salesOrder.getSalesLineList().size(); i++){
         SalesLine salesLine = salesOrder.getSalesLineList().get(i);
         new SalesLineChecker().checkAndFix(_context, salesLine, newLocation(_parentLocation, "sales_line_list", i));
      }
    }

    public void checkRetailStore(UserContext _context, RetailStore retailStore, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, retailStore);
    if((retailStore == null)){
        return;
    }
    new RetailStoreChecker().checkAndFix(_context, retailStore, _parentLocation);
    }
    public void checkMemberAccount(UserContext _context, MemberAccount memberAccount, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, memberAccount);
    if((memberAccount == null)){
        return;
    }
    new MemberAccountChecker().checkAndFix(_context, memberAccount, _parentLocation);
    }
    public void checkSalesChannel(UserContext _context, SalesChannel salesChannel, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, salesChannel);
    if((salesChannel == null)){
        return;
    }
    new SalesChannelChecker().checkAndFix(_context, salesChannel, _parentLocation);
    }
    public void checkOrderStatus(UserContext _context, OrderStatus orderStatus, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, orderStatus);
    if((orderStatus == null)){
        return;
    }
    new OrderStatusChecker().checkAndFix(_context, orderStatus, _parentLocation);
    }
    public void checkOrderNumber(UserContext _context, String orderNumber, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, orderNumber);
    if((orderNumber == null)){
        return;
    }
    maxStringCheck(_context, _parentLocation, 100, orderNumber);

    }
    public void checkBusinessDate(UserContext _context, LocalDate businessDate, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, businessDate);
    if((businessDate == null)){
        return;
    }
    }
    public void checkCurrencyCode(UserContext _context, String currencyCode, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, currencyCode);
    if((currencyCode == null)){
        return;
    }
    maxStringCheck(_context, _parentLocation, 100, currencyCode);

    }
    public void checkTotalMinor(UserContext _context, Integer totalMinor, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, totalMinor);
    if((totalMinor == null)){
        return;
    }
    }
    public void checkCostMinor(UserContext _context, Integer costMinor, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, costMinor);
    if((costMinor == null)){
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