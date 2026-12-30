
package com.example.retailinsightservice.productcategory;

import com.example.retailinsightservice.retailgroup.RetailGroup;
import com.example.retailinsightservice.retailgroup.RetailGroupChecker;
import com.example.retailinsightservice.stockitem.StockItem;
import com.example.retailinsightservice.stockitem.StockItemChecker;
import io.teaql.core.UserContext;
import io.teaql.core.checker.Checker;
import io.teaql.core.checker.ObjectLocation;
import java.time.LocalDateTime;

public class ProductCategoryChecker implements Checker<ProductCategory>{

    public String type(){
        return ProductCategory.INTERNAL_TYPE;
    }

    public void checkAndFix(UserContext _context, ProductCategory productCategory, ObjectLocation _parentLocation){
        if(needCheck(_context, productCategory)){
            markAsChecked(_context, productCategory);
            doCheck(_context, productCategory, _parentLocation);
        }
    }

    public void doCheck(UserContext _context, ProductCategory productCategory, ObjectLocation _parentLocation){
      if((productCategory == null)){
         return;
      }
      boolean _contextFixEligible = needContextFix(_context, productCategory);
      if(productCategory.needPersist()){
      }
      if(productCategory.newItem()){
        if(_contextFixEligible){
           applyContextFix(_context, newLocation(_parentLocation, "create_time"), () -> {
           productCategory.updateCreateTime(_context.evaluate("now"));
           _context.recordFixEvidence(new io.teaql.core.checker.FixEvidence(type(), "create_time",
              "now".equalsIgnoreCase("now") ? io.teaql.core.checker.FixEvidence.Source.CLOCK : io.teaql.core.checker.FixEvidence.Source.CONTEXT,
              "now".equalsIgnoreCase("now") ? "graphClock" : "contextFunction:now"));
           });
        }if(_contextFixEligible){
           applyContextFix(_context, newLocation(_parentLocation, "update_time"), () -> {
           productCategory.updateUpdateTime(_context.evaluate("now"));
           _context.recordFixEvidence(new io.teaql.core.checker.FixEvidence(type(), "update_time",
              "now".equalsIgnoreCase("now") ? io.teaql.core.checker.FixEvidence.Source.CLOCK : io.teaql.core.checker.FixEvidence.Source.CONTEXT,
              "now".equalsIgnoreCase("now") ? "graphClock" : "contextFunction:now"));
           });
        }
      }else if(productCategory.updateItem()){
        if(_contextFixEligible){
           applyContextFix(_context, newLocation(_parentLocation, "update_time"), () -> {
           productCategory.updateUpdateTime(_context.evaluate("now"));
           _context.recordFixEvidence(new io.teaql.core.checker.FixEvidence(type(), "update_time",
              "now".equalsIgnoreCase("now") ? io.teaql.core.checker.FixEvidence.Source.CLOCK : io.teaql.core.checker.FixEvidence.Source.CONTEXT,
              "now".equalsIgnoreCase("now") ? "graphClock" : "contextFunction:now"));
           });
        }
        if(!productCategory.isPropertyLoaded("retail_group")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "retail_group"), "Mutation requires a fully loaded entity");
        }
        if(!productCategory.isPropertyLoaded("name")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "name"), "Mutation requires a fully loaded entity");
        }
        if(!productCategory.isPropertyLoaded("category_code")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "category_code"), "Mutation requires a fully loaded entity");
        }
        if(!productCategory.isPropertyLoaded("create_time")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "create_time"), "Mutation requires a fully loaded entity");
        }
        if(!productCategory.isPropertyLoaded("update_time")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "update_time"), "Mutation requires a fully loaded entity");
        }

      }
      checkRetailGroup(_context, productCategory.getProperty(ProductCategory.RETAIL_GROUP_PROPERTY), newLocation(_parentLocation, "retail_group"));
      checkName(_context, productCategory.getProperty(ProductCategory.NAME_PROPERTY), newLocation(_parentLocation, "name"));
      checkCategoryCode(_context, productCategory.getProperty(ProductCategory.CATEGORY_CODE_PROPERTY), newLocation(_parentLocation, "category_code"));
      checkCreateTime(_context, productCategory.getProperty(ProductCategory.CREATE_TIME_PROPERTY), newLocation(_parentLocation, "create_time"));
      checkUpdateTime(_context, productCategory.getProperty(ProductCategory.UPDATE_TIME_PROPERTY), newLocation(_parentLocation, "update_time"));
      for(int i = 0; productCategory.getStockItemList() != null && i < productCategory.getStockItemList().size(); i++){
         StockItem stockItem = productCategory.getStockItemList().get(i);
         new StockItemChecker().checkAndFix(_context, stockItem, newLocation(_parentLocation, "stock_item_list", i));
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
    public void checkCategoryCode(UserContext _context, String categoryCode, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, categoryCode);
    if((categoryCode == null)){
        return;
    }
    maxStringCheck(_context, _parentLocation, 100, categoryCode);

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