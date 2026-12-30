
package com.example.retailinsightservice.retailstore;

import com.example.retailinsightservice.salesorder.SalesOrder;
import com.example.retailinsightservice.salesorder.SalesOrderChecker;
import com.example.retailinsightservice.salesregion.SalesRegion;
import com.example.retailinsightservice.salesregion.SalesRegionChecker;
import io.teaql.core.UserContext;
import io.teaql.core.checker.Checker;
import io.teaql.core.checker.ObjectLocation;
import java.time.LocalDateTime;

public class RetailStoreChecker implements Checker<RetailStore>{

    public String type(){
        return RetailStore.INTERNAL_TYPE;
    }

    public void checkAndFix(UserContext _context, RetailStore retailStore, ObjectLocation _parentLocation){
        if(needCheck(_context, retailStore)){
            markAsChecked(_context, retailStore);
            doCheck(_context, retailStore, _parentLocation);
        }
    }

    public void doCheck(UserContext _context, RetailStore retailStore, ObjectLocation _parentLocation){
      if((retailStore == null)){
         return;
      }
      boolean _contextFixEligible = needContextFix(_context, retailStore);
      if(retailStore.needPersist()){
      }
      if(retailStore.newItem()){
        if(_contextFixEligible){
           applyContextFix(_context, newLocation(_parentLocation, "create_time"), () -> {
           retailStore.updateCreateTime(_context.evaluate("now"));
           _context.recordFixEvidence(new io.teaql.core.checker.FixEvidence(type(), "create_time",
              "now".equalsIgnoreCase("now") ? io.teaql.core.checker.FixEvidence.Source.CLOCK : io.teaql.core.checker.FixEvidence.Source.CONTEXT,
              "now".equalsIgnoreCase("now") ? "graphClock" : "contextFunction:now"));
           });
        }if(_contextFixEligible){
           applyContextFix(_context, newLocation(_parentLocation, "update_time"), () -> {
           retailStore.updateUpdateTime(_context.evaluate("now"));
           _context.recordFixEvidence(new io.teaql.core.checker.FixEvidence(type(), "update_time",
              "now".equalsIgnoreCase("now") ? io.teaql.core.checker.FixEvidence.Source.CLOCK : io.teaql.core.checker.FixEvidence.Source.CONTEXT,
              "now".equalsIgnoreCase("now") ? "graphClock" : "contextFunction:now"));
           });
        }
      }else if(retailStore.updateItem()){
        if(_contextFixEligible){
           applyContextFix(_context, newLocation(_parentLocation, "update_time"), () -> {
           retailStore.updateUpdateTime(_context.evaluate("now"));
           _context.recordFixEvidence(new io.teaql.core.checker.FixEvidence(type(), "update_time",
              "now".equalsIgnoreCase("now") ? io.teaql.core.checker.FixEvidence.Source.CLOCK : io.teaql.core.checker.FixEvidence.Source.CONTEXT,
              "now".equalsIgnoreCase("now") ? "graphClock" : "contextFunction:now"));
           });
        }
        if(!retailStore.isPropertyLoaded("sales_region")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "sales_region"), "Mutation requires a fully loaded entity");
        }
        if(!retailStore.isPropertyLoaded("store_code")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "store_code"), "Mutation requires a fully loaded entity");
        }
        if(!retailStore.isPropertyLoaded("name")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "name"), "Mutation requires a fully loaded entity");
        }
        if(!retailStore.isPropertyLoaded("floor_sqm")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "floor_sqm"), "Mutation requires a fully loaded entity");
        }
        if(!retailStore.isPropertyLoaded("create_time")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "create_time"), "Mutation requires a fully loaded entity");
        }
        if(!retailStore.isPropertyLoaded("update_time")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "update_time"), "Mutation requires a fully loaded entity");
        }

      }
      checkSalesRegion(_context, retailStore.getProperty(RetailStore.SALES_REGION_PROPERTY), newLocation(_parentLocation, "sales_region"));
      checkStoreCode(_context, retailStore.getProperty(RetailStore.STORE_CODE_PROPERTY), newLocation(_parentLocation, "store_code"));
      checkName(_context, retailStore.getProperty(RetailStore.NAME_PROPERTY), newLocation(_parentLocation, "name"));
      checkFloorSqm(_context, retailStore.getProperty(RetailStore.FLOOR_SQM_PROPERTY), newLocation(_parentLocation, "floor_sqm"));
      checkCreateTime(_context, retailStore.getProperty(RetailStore.CREATE_TIME_PROPERTY), newLocation(_parentLocation, "create_time"));
      checkUpdateTime(_context, retailStore.getProperty(RetailStore.UPDATE_TIME_PROPERTY), newLocation(_parentLocation, "update_time"));
      for(int i = 0; retailStore.getSalesOrderList() != null && i < retailStore.getSalesOrderList().size(); i++){
         SalesOrder salesOrder = retailStore.getSalesOrderList().get(i);
         new SalesOrderChecker().checkAndFix(_context, salesOrder, newLocation(_parentLocation, "sales_order_list", i));
      }
    }

    public void checkSalesRegion(UserContext _context, SalesRegion salesRegion, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, salesRegion);
    if((salesRegion == null)){
        return;
    }
    new SalesRegionChecker().checkAndFix(_context, salesRegion, _parentLocation);
    }
    public void checkStoreCode(UserContext _context, String storeCode, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, storeCode);
    if((storeCode == null)){
        return;
    }
    maxStringCheck(_context, _parentLocation, 100, storeCode);

    }
    public void checkName(UserContext _context, String name, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, name);
    if((name == null)){
        return;
    }
    maxStringCheck(_context, _parentLocation, 100, name);

    }
    public void checkFloorSqm(UserContext _context, Integer floorSqm, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, floorSqm);
    if((floorSqm == null)){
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