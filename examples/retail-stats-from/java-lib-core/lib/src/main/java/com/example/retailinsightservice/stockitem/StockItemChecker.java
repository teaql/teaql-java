
package com.example.retailinsightservice.stockitem;

import com.example.retailinsightservice.productcategory.ProductCategory;
import com.example.retailinsightservice.productcategory.ProductCategoryChecker;
import com.example.retailinsightservice.salesline.SalesLine;
import com.example.retailinsightservice.salesline.SalesLineChecker;
import io.teaql.core.UserContext;
import io.teaql.core.checker.Checker;
import io.teaql.core.checker.ObjectLocation;
import java.time.LocalDateTime;

public class StockItemChecker implements Checker<StockItem>{

    public String type(){
        return StockItem.INTERNAL_TYPE;
    }

    public void checkAndFix(UserContext _context, StockItem stockItem, ObjectLocation _parentLocation){
        if(needCheck(_context, stockItem)){
            markAsChecked(_context, stockItem);
            doCheck(_context, stockItem, _parentLocation);
        }
    }

    public void doCheck(UserContext _context, StockItem stockItem, ObjectLocation _parentLocation){
      if((stockItem == null)){
         return;
      }
      boolean _contextFixEligible = needContextFix(_context, stockItem);
      if(stockItem.needPersist()){
      }
      if(stockItem.newItem()){
        if(_contextFixEligible){
           applyContextFix(_context, newLocation(_parentLocation, "create_time"), () -> {
           stockItem.updateCreateTime(_context.evaluate("now"));
           _context.recordFixEvidence(new io.teaql.core.checker.FixEvidence(type(), "create_time",
              "now".equalsIgnoreCase("now") ? io.teaql.core.checker.FixEvidence.Source.CLOCK : io.teaql.core.checker.FixEvidence.Source.CONTEXT,
              "now".equalsIgnoreCase("now") ? "graphClock" : "contextFunction:now"));
           });
        }if(_contextFixEligible){
           applyContextFix(_context, newLocation(_parentLocation, "update_time"), () -> {
           stockItem.updateUpdateTime(_context.evaluate("now"));
           _context.recordFixEvidence(new io.teaql.core.checker.FixEvidence(type(), "update_time",
              "now".equalsIgnoreCase("now") ? io.teaql.core.checker.FixEvidence.Source.CLOCK : io.teaql.core.checker.FixEvidence.Source.CONTEXT,
              "now".equalsIgnoreCase("now") ? "graphClock" : "contextFunction:now"));
           });
        }
      }else if(stockItem.updateItem()){
        if(_contextFixEligible){
           applyContextFix(_context, newLocation(_parentLocation, "update_time"), () -> {
           stockItem.updateUpdateTime(_context.evaluate("now"));
           _context.recordFixEvidence(new io.teaql.core.checker.FixEvidence(type(), "update_time",
              "now".equalsIgnoreCase("now") ? io.teaql.core.checker.FixEvidence.Source.CLOCK : io.teaql.core.checker.FixEvidence.Source.CONTEXT,
              "now".equalsIgnoreCase("now") ? "graphClock" : "contextFunction:now"));
           });
        }
        if(!stockItem.isPropertyLoaded("product_category")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "product_category"), "Mutation requires a fully loaded entity");
        }
        if(!stockItem.isPropertyLoaded("sku_code")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "sku_code"), "Mutation requires a fully loaded entity");
        }
        if(!stockItem.isPropertyLoaded("name")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "name"), "Mutation requires a fully loaded entity");
        }
        if(!stockItem.isPropertyLoaded("create_time")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "create_time"), "Mutation requires a fully loaded entity");
        }
        if(!stockItem.isPropertyLoaded("update_time")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "update_time"), "Mutation requires a fully loaded entity");
        }

      }
      checkProductCategory(_context, stockItem.getProperty(StockItem.PRODUCT_CATEGORY_PROPERTY), newLocation(_parentLocation, "product_category"));
      checkSkuCode(_context, stockItem.getProperty(StockItem.SKU_CODE_PROPERTY), newLocation(_parentLocation, "sku_code"));
      checkName(_context, stockItem.getProperty(StockItem.NAME_PROPERTY), newLocation(_parentLocation, "name"));
      checkCreateTime(_context, stockItem.getProperty(StockItem.CREATE_TIME_PROPERTY), newLocation(_parentLocation, "create_time"));
      checkUpdateTime(_context, stockItem.getProperty(StockItem.UPDATE_TIME_PROPERTY), newLocation(_parentLocation, "update_time"));
      for(int i = 0; stockItem.getSalesLineList() != null && i < stockItem.getSalesLineList().size(); i++){
         SalesLine salesLine = stockItem.getSalesLineList().get(i);
         new SalesLineChecker().checkAndFix(_context, salesLine, newLocation(_parentLocation, "sales_line_list", i));
      }
    }

    public void checkProductCategory(UserContext _context, ProductCategory productCategory, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, productCategory);
    if((productCategory == null)){
        return;
    }
    new ProductCategoryChecker().checkAndFix(_context, productCategory, _parentLocation);
    }
    public void checkSkuCode(UserContext _context, String skuCode, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, skuCode);
    if((skuCode == null)){
        return;
    }
    maxStringCheck(_context, _parentLocation, 100, skuCode);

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