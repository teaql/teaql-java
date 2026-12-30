
package com.example.retailinsightservice;

import com.example.retailinsightservice.orderstatus.OrderStatus;
import com.example.retailinsightservice.refundstatus.RefundStatus;
import com.example.retailinsightservice.retailgroup.RetailGroup;
import com.example.retailinsightservice.saleschannel.SalesChannel;

public interface Constants  {
  public static final long RETAIL_GROUP_ID = 1l;
  public static final RetailGroup RETAIL_GROUP = RetailGroup.refer(RETAIL_GROUP_ID);
  public static final long SALES_CHANNEL_ONLINE_ID = 1001l ;
  public static final SalesChannel SALES_CHANNEL_ONLINE = SalesChannel.refer(SALES_CHANNEL_ONLINE_ID);public static final long SALES_CHANNEL_COUNTER_ID = 1002l ;
  public static final SalesChannel SALES_CHANNEL_COUNTER = SalesChannel.refer(SALES_CHANNEL_COUNTER_ID);
  public static final long ORDER_STATUS_DRAFT_ID = 1001l ;
  public static final OrderStatus ORDER_STATUS_DRAFT = OrderStatus.refer(ORDER_STATUS_DRAFT_ID);public static final long ORDER_STATUS_CONFIRMED_ID = 1002l ;
  public static final OrderStatus ORDER_STATUS_CONFIRMED = OrderStatus.refer(ORDER_STATUS_CONFIRMED_ID);public static final long ORDER_STATUS_PAID_ID = 1003l ;
  public static final OrderStatus ORDER_STATUS_PAID = OrderStatus.refer(ORDER_STATUS_PAID_ID);public static final long ORDER_STATUS_CANCELLED_ID = 1004l ;
  public static final OrderStatus ORDER_STATUS_CANCELLED = OrderStatus.refer(ORDER_STATUS_CANCELLED_ID);
  public static final long REFUND_STATUS_REQUESTED_ID = 1001l ;
  public static final RefundStatus REFUND_STATUS_REQUESTED = RefundStatus.refer(REFUND_STATUS_REQUESTED_ID);public static final long REFUND_STATUS_SETTLED_ID = 1002l ;
  public static final RefundStatus REFUND_STATUS_SETTLED = RefundStatus.refer(REFUND_STATUS_SETTLED_ID);public static final long REFUND_STATUS_REJECTED_ID = 1003l ;
  public static final RefundStatus REFUND_STATUS_REJECTED = RefundStatus.refer(REFUND_STATUS_REJECTED_ID);
}