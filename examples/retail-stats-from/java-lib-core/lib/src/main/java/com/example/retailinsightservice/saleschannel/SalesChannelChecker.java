
package com.example.retailinsightservice.saleschannel;

import com.example.retailinsightservice.retailgroup.RetailGroup;
import com.example.retailinsightservice.retailgroup.RetailGroupChecker;
import com.example.retailinsightservice.salesorder.SalesOrder;
import com.example.retailinsightservice.salesorder.SalesOrderChecker;
import io.teaql.core.UserContext;
import io.teaql.core.checker.Checker;
import io.teaql.core.checker.ObjectLocation;
import java.math.BigDecimal;

public class SalesChannelChecker implements Checker<SalesChannel>{

    public String type(){
        return SalesChannel.INTERNAL_TYPE;
    }

    public void checkAndFix(UserContext _context, SalesChannel salesChannel, ObjectLocation _parentLocation){
        if(needCheck(_context, salesChannel)){
            markAsChecked(_context, salesChannel);
            doCheck(_context, salesChannel, _parentLocation);
        }
    }

    public void doCheck(UserContext _context, SalesChannel salesChannel, ObjectLocation _parentLocation){
      if((salesChannel == null)){
         return;
      }
      boolean _contextFixEligible = needContextFix(_context, salesChannel);
      if(salesChannel.needPersist()){
      }
      if(salesChannel.newItem()){
      }else if(salesChannel.updateItem()){
        if(!salesChannel.isPropertyLoaded("retail_group")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "retail_group"), "Mutation requires a fully loaded entity");
        }
        if(!salesChannel.isPropertyLoaded("name")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "name"), "Mutation requires a fully loaded entity");
        }
        if(!salesChannel.isPropertyLoaded("code")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "code"), "Mutation requires a fully loaded entity");
        }
        if(!salesChannel.isPropertyLoaded("color")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "color"), "Mutation requires a fully loaded entity");
        }
        if(!salesChannel.isPropertyLoaded("display_order")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "display_order"), "Mutation requires a fully loaded entity");
        }
        if(!salesChannel.isPropertyLoaded("progress")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "progress"), "Mutation requires a fully loaded entity");
        }

      }
      checkRetailGroup(_context, salesChannel.getProperty(SalesChannel.RETAIL_GROUP_PROPERTY), newLocation(_parentLocation, "retail_group"));
      checkName(_context, salesChannel.getProperty(SalesChannel.NAME_PROPERTY), newLocation(_parentLocation, "name"));
      checkCode(_context, salesChannel.getProperty(SalesChannel.CODE_PROPERTY), newLocation(_parentLocation, "code"));
      checkColor(_context, salesChannel.getProperty(SalesChannel.COLOR_PROPERTY), newLocation(_parentLocation, "color"));
      checkDisplayOrder(_context, salesChannel.getProperty(SalesChannel.DISPLAY_ORDER_PROPERTY), newLocation(_parentLocation, "display_order"));
      checkProgress(_context, salesChannel.getProperty(SalesChannel.PROGRESS_PROPERTY), newLocation(_parentLocation, "progress"));
      for(int i = 0; salesChannel.getSalesOrderList() != null && i < salesChannel.getSalesOrderList().size(); i++){
         SalesOrder salesOrder = salesChannel.getSalesOrderList().get(i);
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