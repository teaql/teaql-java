
package com.example.retailinsightservice;

import com.example.retailinsightservice.memberaccount.MemberAccount;
import com.example.retailinsightservice.memberaccount.MemberAccountExpression;
import com.example.retailinsightservice.orderstatus.OrderStatus;
import com.example.retailinsightservice.orderstatus.OrderStatusExpression;
import com.example.retailinsightservice.productcategory.ProductCategory;
import com.example.retailinsightservice.productcategory.ProductCategoryExpression;
import com.example.retailinsightservice.refundstatus.RefundStatus;
import com.example.retailinsightservice.refundstatus.RefundStatusExpression;
import com.example.retailinsightservice.retailgroup.RetailGroup;
import com.example.retailinsightservice.retailgroup.RetailGroupExpression;
import com.example.retailinsightservice.retailstore.RetailStore;
import com.example.retailinsightservice.retailstore.RetailStoreExpression;
import com.example.retailinsightservice.returncredit.ReturnCredit;
import com.example.retailinsightservice.returncredit.ReturnCreditExpression;
import com.example.retailinsightservice.saleschannel.SalesChannel;
import com.example.retailinsightservice.saleschannel.SalesChannelExpression;
import com.example.retailinsightservice.salesline.SalesLine;
import com.example.retailinsightservice.salesline.SalesLineExpression;
import com.example.retailinsightservice.salesorder.SalesOrder;
import com.example.retailinsightservice.salesorder.SalesOrderExpression;
import com.example.retailinsightservice.salesregion.SalesRegion;
import com.example.retailinsightservice.salesregion.SalesRegionExpression;
import com.example.retailinsightservice.stockitem.StockItem;
import com.example.retailinsightservice.stockitem.StockItemExpression;
import io.teaql.core.checker.JsonFieldNamingProfile;
import io.teaql.core.value.ValueExpression;

public class E  {
  public static RetailGroupExpression<RetailGroup, RetailGroup, RetailGroup> retailGroup(RetailGroup retailGroup){
      return new RetailGroupExpression(new ValueExpression(retailGroup, JsonFieldNamingProfile.fromModelValue("camelCase"), "E.retailGroup(<root>)"));
  }
  public static SalesRegionExpression<SalesRegion, SalesRegion, SalesRegion> salesRegion(SalesRegion salesRegion){
      return new SalesRegionExpression(new ValueExpression(salesRegion, JsonFieldNamingProfile.fromModelValue("camelCase"), "E.salesRegion(<root>)"));
  }
  public static RetailStoreExpression<RetailStore, RetailStore, RetailStore> retailStore(RetailStore retailStore){
      return new RetailStoreExpression(new ValueExpression(retailStore, JsonFieldNamingProfile.fromModelValue("camelCase"), "E.retailStore(<root>)"));
  }
  public static MemberAccountExpression<MemberAccount, MemberAccount, MemberAccount> memberAccount(MemberAccount memberAccount){
      return new MemberAccountExpression(new ValueExpression(memberAccount, JsonFieldNamingProfile.fromModelValue("camelCase"), "E.memberAccount(<root>)"));
  }
  public static ProductCategoryExpression<ProductCategory, ProductCategory, ProductCategory> productCategory(ProductCategory productCategory){
      return new ProductCategoryExpression(new ValueExpression(productCategory, JsonFieldNamingProfile.fromModelValue("camelCase"), "E.productCategory(<root>)"));
  }
  public static StockItemExpression<StockItem, StockItem, StockItem> stockItem(StockItem stockItem){
      return new StockItemExpression(new ValueExpression(stockItem, JsonFieldNamingProfile.fromModelValue("camelCase"), "E.stockItem(<root>)"));
  }
  public static SalesChannelExpression<SalesChannel, SalesChannel, SalesChannel> salesChannel(SalesChannel salesChannel){
      return new SalesChannelExpression(new ValueExpression(salesChannel, JsonFieldNamingProfile.fromModelValue("camelCase"), "E.salesChannel(<root>)"));
  }
  public static OrderStatusExpression<OrderStatus, OrderStatus, OrderStatus> orderStatus(OrderStatus orderStatus){
      return new OrderStatusExpression(new ValueExpression(orderStatus, JsonFieldNamingProfile.fromModelValue("camelCase"), "E.orderStatus(<root>)"));
  }
  public static SalesOrderExpression<SalesOrder, SalesOrder, SalesOrder> salesOrder(SalesOrder salesOrder){
      return new SalesOrderExpression(new ValueExpression(salesOrder, JsonFieldNamingProfile.fromModelValue("camelCase"), "E.salesOrder(<root>)"));
  }
  public static SalesLineExpression<SalesLine, SalesLine, SalesLine> salesLine(SalesLine salesLine){
      return new SalesLineExpression(new ValueExpression(salesLine, JsonFieldNamingProfile.fromModelValue("camelCase"), "E.salesLine(<root>)"));
  }
  public static RefundStatusExpression<RefundStatus, RefundStatus, RefundStatus> refundStatus(RefundStatus refundStatus){
      return new RefundStatusExpression(new ValueExpression(refundStatus, JsonFieldNamingProfile.fromModelValue("camelCase"), "E.refundStatus(<root>)"));
  }
  public static ReturnCreditExpression<ReturnCredit, ReturnCredit, ReturnCredit> returnCredit(ReturnCredit returnCredit){
      return new ReturnCreditExpression(new ValueExpression(returnCredit, JsonFieldNamingProfile.fromModelValue("camelCase"), "E.returnCredit(<root>)"));
  }
}