
package com.example.retailinsightservice;

import io.teaql.core.criteria.Operator;

public class Q  {
  public static com.example.retailinsightservice.retailgroup.RetailGroupRequest<com.example.retailinsightservice.retailgroup.RetailGroup> retailGroups(){
      return new com.example.retailinsightservice.retailgroup.RetailGroupRequest(com.example.retailinsightservice.retailgroup.RetailGroup.class).selectSelf().withVersion(Operator.GREATER_THAN, 0l);
  }
  public static com.example.retailinsightservice.retailgroup.RetailGroupRequest<com.example.retailinsightservice.retailgroup.RetailGroup> retailGroupsWithMinimalFields(){
      return new com.example.retailinsightservice.retailgroup.RetailGroupRequest(com.example.retailinsightservice.retailgroup.RetailGroup.class).withVersion(Operator.GREATER_THAN, 0l);
  }



  public static com.example.retailinsightservice.salesregion.SalesRegionRequest<com.example.retailinsightservice.salesregion.SalesRegion> salesRegions(){
      return new com.example.retailinsightservice.salesregion.SalesRegionRequest(com.example.retailinsightservice.salesregion.SalesRegion.class).selectSelf().withVersion(Operator.GREATER_THAN, 0l);
  }
  public static com.example.retailinsightservice.salesregion.SalesRegionRequest<com.example.retailinsightservice.salesregion.SalesRegion> salesRegionsWithMinimalFields(){
      return new com.example.retailinsightservice.salesregion.SalesRegionRequest(com.example.retailinsightservice.salesregion.SalesRegion.class).withVersion(Operator.GREATER_THAN, 0l);
  }



  public static com.example.retailinsightservice.retailstore.RetailStoreRequest<com.example.retailinsightservice.retailstore.RetailStore> retailStores(){
      return new com.example.retailinsightservice.retailstore.RetailStoreRequest(com.example.retailinsightservice.retailstore.RetailStore.class).selectSelf().withVersion(Operator.GREATER_THAN, 0l);
  }
  public static com.example.retailinsightservice.retailstore.RetailStoreRequest<com.example.retailinsightservice.retailstore.RetailStore> retailStoresWithMinimalFields(){
      return new com.example.retailinsightservice.retailstore.RetailStoreRequest(com.example.retailinsightservice.retailstore.RetailStore.class).withVersion(Operator.GREATER_THAN, 0l);
  }



  public static com.example.retailinsightservice.memberaccount.MemberAccountRequest<com.example.retailinsightservice.memberaccount.MemberAccount> memberAccounts(){
      return new com.example.retailinsightservice.memberaccount.MemberAccountRequest(com.example.retailinsightservice.memberaccount.MemberAccount.class).selectSelf().withVersion(Operator.GREATER_THAN, 0l);
  }
  public static com.example.retailinsightservice.memberaccount.MemberAccountRequest<com.example.retailinsightservice.memberaccount.MemberAccount> memberAccountsWithMinimalFields(){
      return new com.example.retailinsightservice.memberaccount.MemberAccountRequest(com.example.retailinsightservice.memberaccount.MemberAccount.class).withVersion(Operator.GREATER_THAN, 0l);
  }



  public static com.example.retailinsightservice.productcategory.ProductCategoryRequest<com.example.retailinsightservice.productcategory.ProductCategory> productCategories(){
      return new com.example.retailinsightservice.productcategory.ProductCategoryRequest(com.example.retailinsightservice.productcategory.ProductCategory.class).selectSelf().withVersion(Operator.GREATER_THAN, 0l);
  }
  public static com.example.retailinsightservice.productcategory.ProductCategoryRequest<com.example.retailinsightservice.productcategory.ProductCategory> productCategoriesWithMinimalFields(){
      return new com.example.retailinsightservice.productcategory.ProductCategoryRequest(com.example.retailinsightservice.productcategory.ProductCategory.class).withVersion(Operator.GREATER_THAN, 0l);
  }



  public static com.example.retailinsightservice.stockitem.StockItemRequest<com.example.retailinsightservice.stockitem.StockItem> stockItems(){
      return new com.example.retailinsightservice.stockitem.StockItemRequest(com.example.retailinsightservice.stockitem.StockItem.class).selectSelf().withVersion(Operator.GREATER_THAN, 0l);
  }
  public static com.example.retailinsightservice.stockitem.StockItemRequest<com.example.retailinsightservice.stockitem.StockItem> stockItemsWithMinimalFields(){
      return new com.example.retailinsightservice.stockitem.StockItemRequest(com.example.retailinsightservice.stockitem.StockItem.class).withVersion(Operator.GREATER_THAN, 0l);
  }



  public static com.example.retailinsightservice.saleschannel.SalesChannelRequest<com.example.retailinsightservice.saleschannel.SalesChannel> salesChannels(){
      return new com.example.retailinsightservice.saleschannel.SalesChannelRequest(com.example.retailinsightservice.saleschannel.SalesChannel.class).selectSelf().withVersion(Operator.GREATER_THAN, 0l);
  }
  public static com.example.retailinsightservice.saleschannel.SalesChannelRequest<com.example.retailinsightservice.saleschannel.SalesChannel> salesChannelsWithMinimalFields(){
      return new com.example.retailinsightservice.saleschannel.SalesChannelRequest(com.example.retailinsightservice.saleschannel.SalesChannel.class).withVersion(Operator.GREATER_THAN, 0l);
  }



  public static com.example.retailinsightservice.orderstatus.OrderStatusRequest<com.example.retailinsightservice.orderstatus.OrderStatus> orderStatuses(){
      return new com.example.retailinsightservice.orderstatus.OrderStatusRequest(com.example.retailinsightservice.orderstatus.OrderStatus.class).selectSelf().withVersion(Operator.GREATER_THAN, 0l);
  }
  public static com.example.retailinsightservice.orderstatus.OrderStatusRequest<com.example.retailinsightservice.orderstatus.OrderStatus> orderStatusesWithMinimalFields(){
      return new com.example.retailinsightservice.orderstatus.OrderStatusRequest(com.example.retailinsightservice.orderstatus.OrderStatus.class).withVersion(Operator.GREATER_THAN, 0l);
  }



  public static com.example.retailinsightservice.salesorder.SalesOrderRequest<com.example.retailinsightservice.salesorder.SalesOrder> salesOrders(){
      return new com.example.retailinsightservice.salesorder.SalesOrderRequest(com.example.retailinsightservice.salesorder.SalesOrder.class).selectSelf().withVersion(Operator.GREATER_THAN, 0l);
  }
  public static com.example.retailinsightservice.salesorder.SalesOrderRequest<com.example.retailinsightservice.salesorder.SalesOrder> salesOrdersWithMinimalFields(){
      return new com.example.retailinsightservice.salesorder.SalesOrderRequest(com.example.retailinsightservice.salesorder.SalesOrder.class).withVersion(Operator.GREATER_THAN, 0l);
  }



  public static com.example.retailinsightservice.salesline.SalesLineRequest<com.example.retailinsightservice.salesline.SalesLine> salesLines(){
      return new com.example.retailinsightservice.salesline.SalesLineRequest(com.example.retailinsightservice.salesline.SalesLine.class).selectSelf().withVersion(Operator.GREATER_THAN, 0l);
  }
  public static com.example.retailinsightservice.salesline.SalesLineRequest<com.example.retailinsightservice.salesline.SalesLine> salesLinesWithMinimalFields(){
      return new com.example.retailinsightservice.salesline.SalesLineRequest(com.example.retailinsightservice.salesline.SalesLine.class).withVersion(Operator.GREATER_THAN, 0l);
  }



  public static com.example.retailinsightservice.refundstatus.RefundStatusRequest<com.example.retailinsightservice.refundstatus.RefundStatus> refundStatuses(){
      return new com.example.retailinsightservice.refundstatus.RefundStatusRequest(com.example.retailinsightservice.refundstatus.RefundStatus.class).selectSelf().withVersion(Operator.GREATER_THAN, 0l);
  }
  public static com.example.retailinsightservice.refundstatus.RefundStatusRequest<com.example.retailinsightservice.refundstatus.RefundStatus> refundStatusesWithMinimalFields(){
      return new com.example.retailinsightservice.refundstatus.RefundStatusRequest(com.example.retailinsightservice.refundstatus.RefundStatus.class).withVersion(Operator.GREATER_THAN, 0l);
  }



  public static com.example.retailinsightservice.returncredit.ReturnCreditRequest<com.example.retailinsightservice.returncredit.ReturnCredit> returnCredits(){
      return new com.example.retailinsightservice.returncredit.ReturnCreditRequest(com.example.retailinsightservice.returncredit.ReturnCredit.class).selectSelf().withVersion(Operator.GREATER_THAN, 0l);
  }
  public static com.example.retailinsightservice.returncredit.ReturnCreditRequest<com.example.retailinsightservice.returncredit.ReturnCredit> returnCreditsWithMinimalFields(){
      return new com.example.retailinsightservice.returncredit.ReturnCreditRequest(com.example.retailinsightservice.returncredit.ReturnCredit.class).withVersion(Operator.GREATER_THAN, 0l);
  }



}