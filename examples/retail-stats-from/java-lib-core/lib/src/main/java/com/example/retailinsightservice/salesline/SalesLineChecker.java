
package com.example.retailinsightservice.salesline;

import com.example.retailinsightservice.returncredit.ReturnCredit;
import com.example.retailinsightservice.returncredit.ReturnCreditChecker;
import com.example.retailinsightservice.salesorder.SalesOrder;
import com.example.retailinsightservice.salesorder.SalesOrderChecker;
import com.example.retailinsightservice.stockitem.StockItem;
import com.example.retailinsightservice.stockitem.StockItemChecker;
import io.teaql.core.UserContext;
import io.teaql.core.checker.Checker;
import io.teaql.core.checker.ObjectLocation;
import java.time.LocalDateTime;

public class SalesLineChecker implements Checker<SalesLine>{

    public String type(){
        return SalesLine.INTERNAL_TYPE;
    }

    public void checkAndFix(UserContext _context, SalesLine salesLine, ObjectLocation _parentLocation){
        if(needCheck(_context, salesLine)){
            markAsChecked(_context, salesLine);
            doCheck(_context, salesLine, _parentLocation);
        }
    }

    public void doCheck(UserContext _context, SalesLine salesLine, ObjectLocation _parentLocation){
      if((salesLine == null)){
         return;
      }
      boolean _contextFixEligible = needContextFix(_context, salesLine);
      if(salesLine.needPersist()){
      }
      if(salesLine.newItem()){
        if(_contextFixEligible){
           applyContextFix(_context, newLocation(_parentLocation, "create_time"), () -> {
           salesLine.updateCreateTime(_context.evaluate("now"));
           _context.recordFixEvidence(new io.teaql.core.checker.FixEvidence(type(), "create_time",
              "now".equalsIgnoreCase("now") ? io.teaql.core.checker.FixEvidence.Source.CLOCK : io.teaql.core.checker.FixEvidence.Source.CONTEXT,
              "now".equalsIgnoreCase("now") ? "graphClock" : "contextFunction:now"));
           });
        }if(_contextFixEligible){
           applyContextFix(_context, newLocation(_parentLocation, "update_time"), () -> {
           salesLine.updateUpdateTime(_context.evaluate("now"));
           _context.recordFixEvidence(new io.teaql.core.checker.FixEvidence(type(), "update_time",
              "now".equalsIgnoreCase("now") ? io.teaql.core.checker.FixEvidence.Source.CLOCK : io.teaql.core.checker.FixEvidence.Source.CONTEXT,
              "now".equalsIgnoreCase("now") ? "graphClock" : "contextFunction:now"));
           });
        }
      }else if(salesLine.updateItem()){
        if(_contextFixEligible){
           applyContextFix(_context, newLocation(_parentLocation, "update_time"), () -> {
           salesLine.updateUpdateTime(_context.evaluate("now"));
           _context.recordFixEvidence(new io.teaql.core.checker.FixEvidence(type(), "update_time",
              "now".equalsIgnoreCase("now") ? io.teaql.core.checker.FixEvidence.Source.CLOCK : io.teaql.core.checker.FixEvidence.Source.CONTEXT,
              "now".equalsIgnoreCase("now") ? "graphClock" : "contextFunction:now"));
           });
        }
        if(!salesLine.isPropertyLoaded("sales_order")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "sales_order"), "Mutation requires a fully loaded entity");
        }
        if(!salesLine.isPropertyLoaded("stock_item")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "stock_item"), "Mutation requires a fully loaded entity");
        }
        if(!salesLine.isPropertyLoaded("quantity")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "quantity"), "Mutation requires a fully loaded entity");
        }
        if(!salesLine.isPropertyLoaded("unit_price_minor")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "unit_price_minor"), "Mutation requires a fully loaded entity");
        }
        if(!salesLine.isPropertyLoaded("discount_minor")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "discount_minor"), "Mutation requires a fully loaded entity");
        }
        if(!salesLine.isPropertyLoaded("line_amount_minor")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "line_amount_minor"), "Mutation requires a fully loaded entity");
        }
        if(!salesLine.isPropertyLoaded("unit_cost_minor")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "unit_cost_minor"), "Mutation requires a fully loaded entity");
        }
        if(!salesLine.isPropertyLoaded("create_time")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "create_time"), "Mutation requires a fully loaded entity");
        }
        if(!salesLine.isPropertyLoaded("update_time")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "update_time"), "Mutation requires a fully loaded entity");
        }

      }
      checkSalesOrder(_context, salesLine.getProperty(SalesLine.SALES_ORDER_PROPERTY), newLocation(_parentLocation, "sales_order"));
      checkStockItem(_context, salesLine.getProperty(SalesLine.STOCK_ITEM_PROPERTY), newLocation(_parentLocation, "stock_item"));
      checkQuantity(_context, salesLine.getProperty(SalesLine.QUANTITY_PROPERTY), newLocation(_parentLocation, "quantity"));
      checkUnitPriceMinor(_context, salesLine.getProperty(SalesLine.UNIT_PRICE_MINOR_PROPERTY), newLocation(_parentLocation, "unit_price_minor"));
      checkDiscountMinor(_context, salesLine.getProperty(SalesLine.DISCOUNT_MINOR_PROPERTY), newLocation(_parentLocation, "discount_minor"));
      checkLineAmountMinor(_context, salesLine.getProperty(SalesLine.LINE_AMOUNT_MINOR_PROPERTY), newLocation(_parentLocation, "line_amount_minor"));
      checkUnitCostMinor(_context, salesLine.getProperty(SalesLine.UNIT_COST_MINOR_PROPERTY), newLocation(_parentLocation, "unit_cost_minor"));
      checkCreateTime(_context, salesLine.getProperty(SalesLine.CREATE_TIME_PROPERTY), newLocation(_parentLocation, "create_time"));
      checkUpdateTime(_context, salesLine.getProperty(SalesLine.UPDATE_TIME_PROPERTY), newLocation(_parentLocation, "update_time"));
      for(int i = 0; salesLine.getReturnCreditList() != null && i < salesLine.getReturnCreditList().size(); i++){
         ReturnCredit returnCredit = salesLine.getReturnCreditList().get(i);
         new ReturnCreditChecker().checkAndFix(_context, returnCredit, newLocation(_parentLocation, "return_credit_list", i));
      }
    }

    public void checkSalesOrder(UserContext _context, SalesOrder salesOrder, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, salesOrder);
    if((salesOrder == null)){
        return;
    }
    new SalesOrderChecker().checkAndFix(_context, salesOrder, _parentLocation);
    }
    public void checkStockItem(UserContext _context, StockItem stockItem, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, stockItem);
    if((stockItem == null)){
        return;
    }
    new StockItemChecker().checkAndFix(_context, stockItem, _parentLocation);
    }
    public void checkQuantity(UserContext _context, Integer quantity, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, quantity);
    if((quantity == null)){
        return;
    }
    }
    public void checkUnitPriceMinor(UserContext _context, Integer unitPriceMinor, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, unitPriceMinor);
    if((unitPriceMinor == null)){
        return;
    }
    }
    public void checkDiscountMinor(UserContext _context, Integer discountMinor, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, discountMinor);
    if((discountMinor == null)){
        return;
    }
    }
    public void checkLineAmountMinor(UserContext _context, Integer lineAmountMinor, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, lineAmountMinor);
    if((lineAmountMinor == null)){
        return;
    }
    }
    public void checkUnitCostMinor(UserContext _context, Integer unitCostMinor, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, unitCostMinor);
    if((unitCostMinor == null)){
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