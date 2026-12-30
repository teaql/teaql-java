
package com.example.retailinsightservice.retailgroup;

import com.example.retailinsightservice.memberaccount.MemberAccount;
import com.example.retailinsightservice.memberaccount.MemberAccountChecker;
import com.example.retailinsightservice.orderstatus.OrderStatus;
import com.example.retailinsightservice.orderstatus.OrderStatusChecker;
import com.example.retailinsightservice.productcategory.ProductCategory;
import com.example.retailinsightservice.productcategory.ProductCategoryChecker;
import com.example.retailinsightservice.refundstatus.RefundStatus;
import com.example.retailinsightservice.refundstatus.RefundStatusChecker;
import com.example.retailinsightservice.saleschannel.SalesChannel;
import com.example.retailinsightservice.saleschannel.SalesChannelChecker;
import com.example.retailinsightservice.salesregion.SalesRegion;
import com.example.retailinsightservice.salesregion.SalesRegionChecker;
import io.teaql.core.UserContext;
import io.teaql.core.checker.Checker;
import io.teaql.core.checker.ObjectLocation;
import java.time.LocalDateTime;

public class RetailGroupChecker implements Checker<RetailGroup>{

    public String type(){
        return RetailGroup.INTERNAL_TYPE;
    }

    public void checkAndFix(UserContext _context, RetailGroup retailGroup, ObjectLocation _parentLocation){
        if(needCheck(_context, retailGroup)){
            markAsChecked(_context, retailGroup);
            doCheck(_context, retailGroup, _parentLocation);
        }
    }

    public void doCheck(UserContext _context, RetailGroup retailGroup, ObjectLocation _parentLocation){
      if((retailGroup == null)){
         return;
      }
      boolean _contextFixEligible = needContextFix(_context, retailGroup);
      if(retailGroup.needPersist()){
      }
      if(retailGroup.newItem()){
        if(_contextFixEligible){
           applyContextFix(_context, newLocation(_parentLocation, "create_time"), () -> {
           retailGroup.updateCreateTime(_context.evaluate("now"));
           _context.recordFixEvidence(new io.teaql.core.checker.FixEvidence(type(), "create_time",
              "now".equalsIgnoreCase("now") ? io.teaql.core.checker.FixEvidence.Source.CLOCK : io.teaql.core.checker.FixEvidence.Source.CONTEXT,
              "now".equalsIgnoreCase("now") ? "graphClock" : "contextFunction:now"));
           });
        }if(_contextFixEligible){
           applyContextFix(_context, newLocation(_parentLocation, "update_time"), () -> {
           retailGroup.updateUpdateTime(_context.evaluate("now"));
           _context.recordFixEvidence(new io.teaql.core.checker.FixEvidence(type(), "update_time",
              "now".equalsIgnoreCase("now") ? io.teaql.core.checker.FixEvidence.Source.CLOCK : io.teaql.core.checker.FixEvidence.Source.CONTEXT,
              "now".equalsIgnoreCase("now") ? "graphClock" : "contextFunction:now"));
           });
        }
      }else if(retailGroup.updateItem()){
        if(_contextFixEligible){
           applyContextFix(_context, newLocation(_parentLocation, "update_time"), () -> {
           retailGroup.updateUpdateTime(_context.evaluate("now"));
           _context.recordFixEvidence(new io.teaql.core.checker.FixEvidence(type(), "update_time",
              "now".equalsIgnoreCase("now") ? io.teaql.core.checker.FixEvidence.Source.CLOCK : io.teaql.core.checker.FixEvidence.Source.CONTEXT,
              "now".equalsIgnoreCase("now") ? "graphClock" : "contextFunction:now"));
           });
        }
        if(!retailGroup.isPropertyLoaded("name")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "name"), "Mutation requires a fully loaded entity");
        }
        if(!retailGroup.isPropertyLoaded("create_time")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "create_time"), "Mutation requires a fully loaded entity");
        }
        if(!retailGroup.isPropertyLoaded("update_time")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "update_time"), "Mutation requires a fully loaded entity");
        }

      }
      checkName(_context, retailGroup.getProperty(RetailGroup.NAME_PROPERTY), newLocation(_parentLocation, "name"));
      checkCreateTime(_context, retailGroup.getProperty(RetailGroup.CREATE_TIME_PROPERTY), newLocation(_parentLocation, "create_time"));
      checkUpdateTime(_context, retailGroup.getProperty(RetailGroup.UPDATE_TIME_PROPERTY), newLocation(_parentLocation, "update_time"));
      for(int i = 0; retailGroup.getSalesRegionList() != null && i < retailGroup.getSalesRegionList().size(); i++){
         SalesRegion salesRegion = retailGroup.getSalesRegionList().get(i);
         new SalesRegionChecker().checkAndFix(_context, salesRegion, newLocation(_parentLocation, "sales_region_list", i));
      }
      for(int i = 0; retailGroup.getMemberAccountList() != null && i < retailGroup.getMemberAccountList().size(); i++){
         MemberAccount memberAccount = retailGroup.getMemberAccountList().get(i);
         new MemberAccountChecker().checkAndFix(_context, memberAccount, newLocation(_parentLocation, "member_account_list", i));
      }
      for(int i = 0; retailGroup.getProductCategoryList() != null && i < retailGroup.getProductCategoryList().size(); i++){
         ProductCategory productCategory = retailGroup.getProductCategoryList().get(i);
         new ProductCategoryChecker().checkAndFix(_context, productCategory, newLocation(_parentLocation, "product_category_list", i));
      }
      for(int i = 0; retailGroup.getSalesChannelList() != null && i < retailGroup.getSalesChannelList().size(); i++){
         SalesChannel salesChannel = retailGroup.getSalesChannelList().get(i);
         new SalesChannelChecker().checkAndFix(_context, salesChannel, newLocation(_parentLocation, "sales_channel_list", i));
      }
      for(int i = 0; retailGroup.getOrderStatusList() != null && i < retailGroup.getOrderStatusList().size(); i++){
         OrderStatus orderStatus = retailGroup.getOrderStatusList().get(i);
         new OrderStatusChecker().checkAndFix(_context, orderStatus, newLocation(_parentLocation, "order_status_list", i));
      }
      for(int i = 0; retailGroup.getRefundStatusList() != null && i < retailGroup.getRefundStatusList().size(); i++){
         RefundStatus refundStatus = retailGroup.getRefundStatusList().get(i);
         new RefundStatusChecker().checkAndFix(_context, refundStatus, newLocation(_parentLocation, "refund_status_list", i));
      }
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