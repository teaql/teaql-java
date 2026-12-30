
package com.example.retailinsightservice.salesregion;

import com.example.retailinsightservice.retailgroup.RetailGroup;
import com.example.retailinsightservice.retailgroup.RetailGroupChecker;
import com.example.retailinsightservice.retailstore.RetailStore;
import com.example.retailinsightservice.retailstore.RetailStoreChecker;
import io.teaql.core.UserContext;
import io.teaql.core.checker.Checker;
import io.teaql.core.checker.ObjectLocation;
import java.time.LocalDateTime;

public class SalesRegionChecker implements Checker<SalesRegion>{

    public String type(){
        return SalesRegion.INTERNAL_TYPE;
    }

    public void checkAndFix(UserContext _context, SalesRegion salesRegion, ObjectLocation _parentLocation){
        if(needCheck(_context, salesRegion)){
            markAsChecked(_context, salesRegion);
            doCheck(_context, salesRegion, _parentLocation);
        }
    }

    public void doCheck(UserContext _context, SalesRegion salesRegion, ObjectLocation _parentLocation){
      if((salesRegion == null)){
         return;
      }
      boolean _contextFixEligible = needContextFix(_context, salesRegion);
      if(salesRegion.needPersist()){
      }
      if(salesRegion.newItem()){
        if(_contextFixEligible){
           applyContextFix(_context, newLocation(_parentLocation, "create_time"), () -> {
           salesRegion.updateCreateTime(_context.evaluate("now"));
           _context.recordFixEvidence(new io.teaql.core.checker.FixEvidence(type(), "create_time",
              "now".equalsIgnoreCase("now") ? io.teaql.core.checker.FixEvidence.Source.CLOCK : io.teaql.core.checker.FixEvidence.Source.CONTEXT,
              "now".equalsIgnoreCase("now") ? "graphClock" : "contextFunction:now"));
           });
        }if(_contextFixEligible){
           applyContextFix(_context, newLocation(_parentLocation, "update_time"), () -> {
           salesRegion.updateUpdateTime(_context.evaluate("now"));
           _context.recordFixEvidence(new io.teaql.core.checker.FixEvidence(type(), "update_time",
              "now".equalsIgnoreCase("now") ? io.teaql.core.checker.FixEvidence.Source.CLOCK : io.teaql.core.checker.FixEvidence.Source.CONTEXT,
              "now".equalsIgnoreCase("now") ? "graphClock" : "contextFunction:now"));
           });
        }
      }else if(salesRegion.updateItem()){
        if(_contextFixEligible){
           applyContextFix(_context, newLocation(_parentLocation, "update_time"), () -> {
           salesRegion.updateUpdateTime(_context.evaluate("now"));
           _context.recordFixEvidence(new io.teaql.core.checker.FixEvidence(type(), "update_time",
              "now".equalsIgnoreCase("now") ? io.teaql.core.checker.FixEvidence.Source.CLOCK : io.teaql.core.checker.FixEvidence.Source.CONTEXT,
              "now".equalsIgnoreCase("now") ? "graphClock" : "contextFunction:now"));
           });
        }
        if(!salesRegion.isPropertyLoaded("retail_group")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "retail_group"), "Mutation requires a fully loaded entity");
        }
        if(!salesRegion.isPropertyLoaded("region_code")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "region_code"), "Mutation requires a fully loaded entity");
        }
        if(!salesRegion.isPropertyLoaded("name")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "name"), "Mutation requires a fully loaded entity");
        }
        if(!salesRegion.isPropertyLoaded("create_time")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "create_time"), "Mutation requires a fully loaded entity");
        }
        if(!salesRegion.isPropertyLoaded("update_time")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "update_time"), "Mutation requires a fully loaded entity");
        }

      }
      checkRetailGroup(_context, salesRegion.getProperty(SalesRegion.RETAIL_GROUP_PROPERTY), newLocation(_parentLocation, "retail_group"));
      checkRegionCode(_context, salesRegion.getProperty(SalesRegion.REGION_CODE_PROPERTY), newLocation(_parentLocation, "region_code"));
      checkName(_context, salesRegion.getProperty(SalesRegion.NAME_PROPERTY), newLocation(_parentLocation, "name"));
      checkCreateTime(_context, salesRegion.getProperty(SalesRegion.CREATE_TIME_PROPERTY), newLocation(_parentLocation, "create_time"));
      checkUpdateTime(_context, salesRegion.getProperty(SalesRegion.UPDATE_TIME_PROPERTY), newLocation(_parentLocation, "update_time"));
      for(int i = 0; salesRegion.getRetailStoreList() != null && i < salesRegion.getRetailStoreList().size(); i++){
         RetailStore retailStore = salesRegion.getRetailStoreList().get(i);
         new RetailStoreChecker().checkAndFix(_context, retailStore, newLocation(_parentLocation, "retail_store_list", i));
      }
    }

    public void checkRetailGroup(UserContext _context, RetailGroup retailGroup, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, retailGroup);
    if((retailGroup == null)){
        return;
    }
    new RetailGroupChecker().checkAndFix(_context, retailGroup, _parentLocation);
    }
    public void checkRegionCode(UserContext _context, String regionCode, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, regionCode);
    if((regionCode == null)){
        return;
    }
    maxStringCheck(_context, _parentLocation, 100, regionCode);

    }
    public void checkName(UserContext _context, String name, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, name);
    if((name == null)){
        return;
    }
    maxStringCheck(_context, _parentLocation, 100, name);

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