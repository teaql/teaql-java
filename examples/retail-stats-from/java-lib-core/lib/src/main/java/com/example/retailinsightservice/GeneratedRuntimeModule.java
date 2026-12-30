package com.example.retailinsightservice;

/** Passive generated manifest. Database changes require context.ensureSchema(). */
public final class GeneratedRuntimeModule {
  private static final io.teaql.core.RuntimeModule MODULE = io.teaql.core.RuntimeModule.of(new EntityMetaRegistry())
      .withCheckers(new com.example.retailinsightservice.retailgroup.RetailGroupChecker(), new com.example.retailinsightservice.salesregion.SalesRegionChecker(), new com.example.retailinsightservice.retailstore.RetailStoreChecker(), new com.example.retailinsightservice.memberaccount.MemberAccountChecker(), new com.example.retailinsightservice.productcategory.ProductCategoryChecker(), new com.example.retailinsightservice.stockitem.StockItemChecker(), new com.example.retailinsightservice.saleschannel.SalesChannelChecker(), new com.example.retailinsightservice.orderstatus.OrderStatusChecker(), new com.example.retailinsightservice.salesorder.SalesOrderChecker(), new com.example.retailinsightservice.salesline.SalesLineChecker(), new com.example.retailinsightservice.refundstatus.RefundStatusChecker(), new com.example.retailinsightservice.returncredit.ReturnCreditChecker())
      .withCheckerPresentation(io.teaql.core.checker.CheckerPresentation.Model.fromJson(String.join("", "{\"schema\":\"teaql.checker-model/v1\",\"revision\":\"sha256:6b0a3c5861f021904a5f426b0fc5ddc65ca7b5c2ad340b452a03f9500211aab9\",\"entities\":{\"MemberAccount\":{\"labels\":{\"en\":\"Member Account\"},\"fields\":[{\"name\":\"create_time\",\"labels\":{\"en\":\"create time\"},\"aliases\":[\"CreateTime\",\"createTime\"]},{\"name\":\"id\",\"labels\":{\"en\":\"id\"},\"aliases\":[\"Id\"]},{\"name\":\"member_code\",\"labels\":{\"en\":\"member code\"},\"aliases\":[\"MemberCode\",\"memberCode\"]},{\"name\":\"retail_group\",\"targetType\":\"RetailGroup\",\"labels\":{\"en\":\"Retail Group\"},\"aliases\":[\"RetailGroup\",\"retailGroup\"]},{\"name\":\"sales_order_list\",\"targetType\":\"SalesOrder\",\"labels\":{\"en\":\"Sales Order\"},\"aliases\":[\"SalesOrderList\",\"salesOrderList\"]},{\"name\":\"update_time\",\"labels\":{\"en\":\"update time\"},\"aliases\":[\"UpdateTime\",\"updateTime\"]},{\"name\":\"version\",\"labels\":{\"en\":\"version\"},\"aliases\":[\"Version\"]}]},\"OrderStatus\":{\"labels\":{\"en\":\"Order Status\"},\"fields\":[{\"name\":\"code\",\"labels\":{\"en\":\"code\"},\"aliases\":[\"Code\"]},{\"name\":\"color\",\"labels\":{\"en\":\"color\"},\"aliases\":[\"Color\"]},{\"name\":\"display_order\",\"labels\":{\"en\":\"display order\"},\"aliases\":[\"DisplayOrder\",\"displayOrder\"]},{\"name\":\"id\",\"labels\":{\"en\":\"id\"},\"aliases\":[\"Id\"]},{\"name\":\"name\",\"labels\":{\"en\":\"name\"},\"aliases\":[\"Name\"]},{\"name\":\"progress\",\"labels\":{\"en\":\"progress\"},\"aliases\":[\"Progress\"]},{\"name\":\"retail_group\",\"targetType\":\"RetailGroup\",\"labels\":{\"en\":\"Retail Group\"},\"aliases\":[\"RetailGroup\",\"retailGroup\"]},{\"name\":\"sales_order_list\",\"targetType\":\"SalesOrder\",\"labels\":{\"en\":\"Sales Order\"},\"aliases\":[\"SalesOrderList\",\"salesOrderList\"]},{\"name\":\"version\",\"labels\":{\"en\":\"version\"},\"aliases\":[\"Version\"]}]},\"ProductCategory\":{\"labels\":{\"en\":\"Product Category\"},\"fields\":[{\"name\":\"category_code\",\"labels\":{\"en\":\"category code\"},\"aliases\":[\"CategoryCode\",\"categoryCode\"]},{\"name\":\"create_time\",\"labels\":{\"en\":\"create time\"},\"aliases\":[\"CreateTime\",\"createTime\"]},{\"name\":\"id\",\"labels\":{\"en\":\"id\"},\"aliases\":[\"Id\"]},{\"name\":\"name\",\"labels\":{\"en\":\"name\"},\"aliases\":[\"Name\"]},{\"name\":\"retail_group\",\"targetType\":\"RetailGroup\",\"labels\":{\"en\":\"Retail Group\"},\"aliases\":[\"RetailGroup\",\"retailGroup\"]},{\"name\":\"stock_item_list\",\"targetType\":\"StockItem\",\"labels\":{\"en\":\"Stock Item\"},\"aliases\":[\"StockItemList\",\"stockItemList\"]},{\"name\":\"update_time\",\"labels\":{\"en\":\"update time\"},\"aliases\":[\"UpdateTime\",\"updateTime\"]},{\"name\":\"version\",\"labels\":{\"en\":\"version\"},\"aliases\":[\"Version\"]}]},\"RefundStatus\":{\"labels\":{\"en\":\"Refund Status\"},\"fields\":[{\"name\":\"code\",\"labels\":{\"en\":\"code\"},\"aliases\":[\"Code\"]},{\"name\":\"color\",\"labels\":{\"en\":\"color\"},\"aliases\":[\"Color\"]},{\"name\":\"display_order\",\"labels\":{\"en\":\"display order\"},\"aliases\":[\"DisplayOrder\",\"displayOrder\"]},{\"name\":\"id\",\"labels\":{\"en\":\"id\"},\"aliases\":[\"Id\"]},{\"name\":\"name\",\"labels\":{\"en\":\"name\"},\"aliases\":[\"Name\"]},{\"name\":\"progress\",\"labels\":{\"en\":\"progress\"},\"aliases\":[\"Progress\"]},{\"name\":\"retail_group\",\"targetType\":\"RetailGroup\",\"labels\":{\"en\":\"Retail Group\"},\"aliases\":[\"RetailGroup\",\"retailGroup\"]},{\"name\":\"return_credit_list\",\"targetType\":\"ReturnCredit\",\"labels\":{\"en\":\"Return Credit\"},\"aliases\":[\"ReturnCreditList\",\"returnCreditList\"]},{\"name\":\"version\",\"labels\":{\"en\":\"version\"},\"aliases\":[\"Version\"]}]},\"RetailGroup\":{\"labels\":{\"en\":\"Retail Group\"},\"fields\":[{\"name\":\"create_time\",\"labels\":{\"en\":\"create time\"},\"aliases\":[\"CreateTime\",\"createTime\"]},{\"name\":\"id\",\"labels\":{\"en\":\"id\"},\"aliases\":[\"Id\"]},{\"name\":\"member_account_list\",\"targetType\":\"MemberAccount\",\"labels\":{\"en\":\"Member Account\"},\"aliases\":[\"MemberAccountList\",\"memberAccountList\"]},{\"name\":\"name\",\"labels\":{\"en\":\"name\"},\"aliases\":[\"Name\"]},{\"name\":\"order_status_list\",\"targetType\":\"OrderStatus\",\"labels\":{\"en\":\"Order Status\"},\"aliases\":[\"OrderStatusList\",\"orderStatusList\"]},{\"name\":\"product_category_list\",\"targetType\":\"ProductCategory\",\"labels\":{\"en\":\"Product Category\"},\"aliases\":[\"ProductCategoryList\",\"productCategoryList\"]},{\"name\":\"refund_status_list\",\"targetType\":\"RefundStatus\",\"labels\":{\"en\":\"Refund Status\"},\"aliases\":[\"RefundStatusList\",\"refundStatusList\"]},{\"name\":\"sales_channel_list\",\"targetType\":\"SalesChannel\",\"labels\":{\"en\":\"Sales Channel\"},\"ali", "ases\":[\"SalesChannelList\",\"salesChannelList\"]},{\"name\":\"sales_region_list\",\"targetType\":\"SalesRegion\",\"labels\":{\"en\":\"Sales Region\"},\"aliases\":[\"SalesRegionList\",\"salesRegionList\"]},{\"name\":\"update_time\",\"labels\":{\"en\":\"update time\"},\"aliases\":[\"UpdateTime\",\"updateTime\"]},{\"name\":\"version\",\"labels\":{\"en\":\"version\"},\"aliases\":[\"Version\"]}]},\"RetailStore\":{\"labels\":{\"en\":\"Retail Store\"},\"fields\":[{\"name\":\"create_time\",\"labels\":{\"en\":\"create time\"},\"aliases\":[\"CreateTime\",\"createTime\"]},{\"name\":\"floor_sqm\",\"labels\":{\"en\":\"floor sqm\"},\"aliases\":[\"FloorSqm\",\"floorSqm\"]},{\"name\":\"id\",\"labels\":{\"en\":\"id\"},\"aliases\":[\"Id\"]},{\"name\":\"name\",\"labels\":{\"en\":\"name\"},\"aliases\":[\"Name\"]},{\"name\":\"sales_order_list\",\"targetType\":\"SalesOrder\",\"labels\":{\"en\":\"Sales Order\"},\"aliases\":[\"SalesOrderList\",\"salesOrderList\"]},{\"name\":\"sales_region\",\"targetType\":\"SalesRegion\",\"labels\":{\"en\":\"Sales Region\"},\"aliases\":[\"SalesRegion\",\"salesRegion\"]},{\"name\":\"store_code\",\"labels\":{\"en\":\"store code\"},\"aliases\":[\"StoreCode\",\"storeCode\"]},{\"name\":\"update_time\",\"labels\":{\"en\":\"update time\"},\"aliases\":[\"UpdateTime\",\"updateTime\"]},{\"name\":\"version\",\"labels\":{\"en\":\"version\"},\"aliases\":[\"Version\"]}]},\"ReturnCredit\":{\"labels\":{\"en\":\"Return Credit\"},\"fields\":[{\"name\":\"create_time\",\"labels\":{\"en\":\"create time\"},\"aliases\":[\"CreateTime\",\"createTime\"]},{\"name\":\"credit_date\",\"labels\":{\"en\":\"credit date\"},\"aliases\":[\"CreditDate\",\"creditDate\"]},{\"name\":\"credit_number\",\"labels\":{\"en\":\"credit number\"},\"aliases\":[\"CreditNumber\",\"creditNumber\"]},{\"name\":\"id\",\"labels\":{\"en\":\"id\"},\"aliases\":[\"Id\"]},{\"name\":\"recovered_cost_minor\",\"labels\":{\"en\":\"recovered cost minor\"},\"aliases\":[\"RecoveredCostMinor\",\"recoveredCostMinor\"]},{\"name\":\"refund_minor\",\"labels\":{\"en\":\"refund minor\"},\"aliases\":[\"RefundMinor\",\"refundMinor\"]},{\"name\":\"refund_status\",\"targetType\":\"RefundStatus\",\"labels\":{\"en\":\"Refund Status\"},\"aliases\":[\"RefundStatus\",\"refundStatus\"]},{\"name\":\"returned_units\",\"labels\":{\"en\":\"returned units\"},\"aliases\":[\"ReturnedUnits\",\"returnedUnits\"]},{\"name\":\"sales_line\",\"targetType\":\"SalesLine\",\"labels\":{\"en\":\"Sales Line\"},\"aliases\":[\"SalesLine\",\"salesLine\"]},{\"name\":\"update_time\",\"labels\":{\"en\":\"update time\"},\"aliases\":[\"UpdateTime\",\"updateTime\"]},{\"name\":\"version\",\"labels\":{\"en\":\"version\"},\"aliases\":[\"Version\"]}]},\"SalesChannel\":{\"labels\":{\"en\":\"Sales Channel\"},\"fields\":[{\"name\":\"code\",\"labels\":{\"en\":\"code\"},\"aliases\":[\"Code\"]},{\"name\":\"color\",\"labels\":{\"en\":\"color\"},\"aliases\":[\"Color\"]},{\"name\":\"display_order\",\"labels\":{\"en\":\"display order\"},\"aliases\":[\"DisplayOrder\",\"displayOrder\"]},{\"name\":\"id\",\"labels\":{\"en\":\"id\"},\"aliases\":[\"Id\"]},{\"name\":\"name\",\"labels\":{\"en\":\"name\"},\"aliases\":[\"Name\"]},{\"name\":\"progress\",\"labels\":{\"en\":\"progress\"},\"aliases\":[\"Progress\"]},{\"name\":\"retail_group\",\"targetType\":\"RetailGroup\",\"labels\":{\"en\":\"Retail Group\"},\"aliases\":[\"RetailGroup\",\"retailGroup\"]},{\"name\":\"sales_order_list\",\"targetType\":\"SalesOrder\",\"labels\":{\"en\":\"Sales Order\"},\"aliases\":[\"SalesOrderList\",\"salesOrderList\"]},{\"name\":\"version\",\"labels\":{\"en\":\"version\"},\"aliases\":[\"Version\"]}]},\"SalesLine\":{\"labels\":{\"en\":\"Sales Line\"},\"fields\":[{\"name\":\"create_time\",\"labels\":{\"en\":\"create time\"},\"aliases\":[\"CreateTime\",\"createTime\"]},{\"name\":\"discount_minor\",\"labels\":{\"en\":\"discount minor\"},\"aliases\":[\"DiscountMinor\",\"discountMinor\"]},{\"name\":\"id\",\"labels\":{\"en\":\"id\"},\"aliases\":[\"Id\"]},{\"name\":\"line_amount_minor\",\"labels\":{\"en\":\"line amount minor\"},\"aliases\":[\"LineAmountMinor\",\"lineAmountMinor\"]},{\"name\":\"quantity\",\"labels\":{\"en\":\"quantity\"},\"aliases\":[\"Quantity\"]},{\"name\":\"return_credit_list\",\"targetType\":\"ReturnCredit\",\"labels\":{\"en\":\"Return Credit\"},\"aliases\":[\"ReturnCreditList\",\"returnCreditList\"]},{\"name\":\"sales_order\",\"targetType\":\"SalesOrder\",\"labels\":{\"en\":\"Sales Order\"},\"aliases\":[\"SalesOrder\",\"salesOrder\"]},{\"name\":\"stock_item\",\"targetType\":\"StockItem\",\"labels\":{\"en\":\"Stock Item\"},\"aliases\":[\"StockItem\",\"stockItem\"]},{\"name\":\"unit_cost_minor\",\"labels\":{\"en\":\"unit cost minor\"},\"aliases\":[\"UnitCostMinor\",\"unitCostMinor\"]},{\"name\":\"unit_price_minor\",\"labels\":{\"en\":\"unit price minor\"},\"aliases", "\":[\"UnitPriceMinor\",\"unitPriceMinor\"]},{\"name\":\"update_time\",\"labels\":{\"en\":\"update time\"},\"aliases\":[\"UpdateTime\",\"updateTime\"]},{\"name\":\"version\",\"labels\":{\"en\":\"version\"},\"aliases\":[\"Version\"]}]},\"SalesOrder\":{\"labels\":{\"en\":\"Sales Order\"},\"fields\":[{\"name\":\"business_date\",\"labels\":{\"en\":\"business date\"},\"aliases\":[\"BusinessDate\",\"businessDate\"]},{\"name\":\"cost_minor\",\"labels\":{\"en\":\"cost minor\"},\"aliases\":[\"CostMinor\",\"costMinor\"]},{\"name\":\"create_time\",\"labels\":{\"en\":\"create time\"},\"aliases\":[\"CreateTime\",\"createTime\"]},{\"name\":\"currency_code\",\"labels\":{\"en\":\"currency code\"},\"aliases\":[\"CurrencyCode\",\"currencyCode\"]},{\"name\":\"id\",\"labels\":{\"en\":\"id\"},\"aliases\":[\"Id\"]},{\"name\":\"member_account\",\"targetType\":\"MemberAccount\",\"labels\":{\"en\":\"Member Account\"},\"aliases\":[\"MemberAccount\",\"memberAccount\"]},{\"name\":\"order_number\",\"labels\":{\"en\":\"order number\"},\"aliases\":[\"OrderNumber\",\"orderNumber\"]},{\"name\":\"order_status\",\"targetType\":\"OrderStatus\",\"labels\":{\"en\":\"Order Status\"},\"aliases\":[\"OrderStatus\",\"orderStatus\"]},{\"name\":\"retail_store\",\"targetType\":\"RetailStore\",\"labels\":{\"en\":\"Retail Store\"},\"aliases\":[\"RetailStore\",\"retailStore\"]},{\"name\":\"sales_channel\",\"targetType\":\"SalesChannel\",\"labels\":{\"en\":\"Sales Channel\"},\"aliases\":[\"SalesChannel\",\"salesChannel\"]},{\"name\":\"sales_line_list\",\"targetType\":\"SalesLine\",\"labels\":{\"en\":\"Sales Line\"},\"aliases\":[\"SalesLineList\",\"salesLineList\"]},{\"name\":\"total_minor\",\"labels\":{\"en\":\"total minor\"},\"aliases\":[\"TotalMinor\",\"totalMinor\"]},{\"name\":\"update_time\",\"labels\":{\"en\":\"update time\"},\"aliases\":[\"UpdateTime\",\"updateTime\"]},{\"name\":\"version\",\"labels\":{\"en\":\"version\"},\"aliases\":[\"Version\"]}]},\"SalesRegion\":{\"labels\":{\"en\":\"Sales Region\"},\"fields\":[{\"name\":\"create_time\",\"labels\":{\"en\":\"create time\"},\"aliases\":[\"CreateTime\",\"createTime\"]},{\"name\":\"id\",\"labels\":{\"en\":\"id\"},\"aliases\":[\"Id\"]},{\"name\":\"name\",\"labels\":{\"en\":\"name\"},\"aliases\":[\"Name\"]},{\"name\":\"region_code\",\"labels\":{\"en\":\"region code\"},\"aliases\":[\"RegionCode\",\"regionCode\"]},{\"name\":\"retail_group\",\"targetType\":\"RetailGroup\",\"labels\":{\"en\":\"Retail Group\"},\"aliases\":[\"RetailGroup\",\"retailGroup\"]},{\"name\":\"retail_store_list\",\"targetType\":\"RetailStore\",\"labels\":{\"en\":\"Retail Store\"},\"aliases\":[\"RetailStoreList\",\"retailStoreList\"]},{\"name\":\"update_time\",\"labels\":{\"en\":\"update time\"},\"aliases\":[\"UpdateTime\",\"updateTime\"]},{\"name\":\"version\",\"labels\":{\"en\":\"version\"},\"aliases\":[\"Version\"]}]},\"StockItem\":{\"labels\":{\"en\":\"Stock Item\"},\"fields\":[{\"name\":\"create_time\",\"labels\":{\"en\":\"create time\"},\"aliases\":[\"CreateTime\",\"createTime\"]},{\"name\":\"id\",\"labels\":{\"en\":\"id\"},\"aliases\":[\"Id\"]},{\"name\":\"name\",\"labels\":{\"en\":\"name\"},\"aliases\":[\"Name\"]},{\"name\":\"product_category\",\"targetType\":\"ProductCategory\",\"labels\":{\"en\":\"Product Category\"},\"aliases\":[\"ProductCategory\",\"productCategory\"]},{\"name\":\"sales_line_list\",\"targetType\":\"SalesLine\",\"labels\":{\"en\":\"Sales Line\"},\"aliases\":[\"SalesLineList\",\"salesLineList\"]},{\"name\":\"sku_code\",\"labels\":{\"en\":\"sku code\"},\"aliases\":[\"SkuCode\",\"skuCode\"]},{\"name\":\"update_time\",\"labels\":{\"en\":\"update time\"},\"aliases\":[\"UpdateTime\",\"updateTime\"]},{\"name\":\"version\",\"labels\":{\"en\":\"version\"},\"aliases\":[\"Version\"]}]}}}")))
      .withBootstrap(GeneratedRuntimeModule::ensureGeneratedBootstrap);

  private GeneratedRuntimeModule() {}
  public static io.teaql.core.RuntimeModule module() { return MODULE; }

  /** Canonical KSML field to selected JSON wire name, consumed by HTTP/TFP adapters. */
  public static java.util.Map<String, java.util.Map<String, String>> wireFieldMappings() {
    return java.util.Map.ofEntries(
        java.util.Map.entry("RetailGroup", java.util.Map.ofEntries(java.util.Map.entry("id", "id"), java.util.Map.entry("name", "name"), java.util.Map.entry("create_time", "createTime"), java.util.Map.entry("update_time", "updateTime"), java.util.Map.entry("version", "version"))),
        java.util.Map.entry("SalesRegion", java.util.Map.ofEntries(java.util.Map.entry("id", "id"), java.util.Map.entry("retail_group", "retailGroup"), java.util.Map.entry("region_code", "regionCode"), java.util.Map.entry("name", "name"), java.util.Map.entry("create_time", "createTime"), java.util.Map.entry("update_time", "updateTime"), java.util.Map.entry("version", "version"))),
        java.util.Map.entry("RetailStore", java.util.Map.ofEntries(java.util.Map.entry("id", "id"), java.util.Map.entry("sales_region", "salesRegion"), java.util.Map.entry("store_code", "storeCode"), java.util.Map.entry("name", "name"), java.util.Map.entry("floor_sqm", "floorSqm"), java.util.Map.entry("create_time", "createTime"), java.util.Map.entry("update_time", "updateTime"), java.util.Map.entry("version", "version"))),
        java.util.Map.entry("MemberAccount", java.util.Map.ofEntries(java.util.Map.entry("id", "id"), java.util.Map.entry("retail_group", "retailGroup"), java.util.Map.entry("member_code", "memberCode"), java.util.Map.entry("create_time", "createTime"), java.util.Map.entry("update_time", "updateTime"), java.util.Map.entry("version", "version"))),
        java.util.Map.entry("ProductCategory", java.util.Map.ofEntries(java.util.Map.entry("id", "id"), java.util.Map.entry("retail_group", "retailGroup"), java.util.Map.entry("name", "name"), java.util.Map.entry("category_code", "categoryCode"), java.util.Map.entry("create_time", "createTime"), java.util.Map.entry("update_time", "updateTime"), java.util.Map.entry("version", "version"))),
        java.util.Map.entry("StockItem", java.util.Map.ofEntries(java.util.Map.entry("id", "id"), java.util.Map.entry("product_category", "productCategory"), java.util.Map.entry("sku_code", "skuCode"), java.util.Map.entry("name", "name"), java.util.Map.entry("create_time", "createTime"), java.util.Map.entry("update_time", "updateTime"), java.util.Map.entry("version", "version"))),
        java.util.Map.entry("SalesChannel", java.util.Map.ofEntries(java.util.Map.entry("retail_group", "retailGroup"), java.util.Map.entry("id", "id"), java.util.Map.entry("name", "name"), java.util.Map.entry("code", "code"), java.util.Map.entry("color", "color"), java.util.Map.entry("display_order", "displayOrder"), java.util.Map.entry("progress", "progress"), java.util.Map.entry("version", "version"))),
        java.util.Map.entry("OrderStatus", java.util.Map.ofEntries(java.util.Map.entry("retail_group", "retailGroup"), java.util.Map.entry("id", "id"), java.util.Map.entry("name", "name"), java.util.Map.entry("code", "code"), java.util.Map.entry("color", "color"), java.util.Map.entry("display_order", "displayOrder"), java.util.Map.entry("progress", "progress"), java.util.Map.entry("version", "version"))),
        java.util.Map.entry("SalesOrder", java.util.Map.ofEntries(java.util.Map.entry("id", "id"), java.util.Map.entry("retail_store", "retailStore"), java.util.Map.entry("member_account", "memberAccount"), java.util.Map.entry("sales_channel", "salesChannel"), java.util.Map.entry("order_status", "orderStatus"), java.util.Map.entry("order_number", "orderNumber"), java.util.Map.entry("business_date", "businessDate"), java.util.Map.entry("currency_code", "currencyCode"), java.util.Map.entry("total_minor", "totalMinor"), java.util.Map.entry("cost_minor", "costMinor"), java.util.Map.entry("create_time", "createTime"), java.util.Map.entry("update_time", "updateTime"), java.util.Map.entry("version", "version"))),
        java.util.Map.entry("SalesLine", java.util.Map.ofEntries(java.util.Map.entry("id", "id"), java.util.Map.entry("sales_order", "salesOrder"), java.util.Map.entry("stock_item", "stockItem"), java.util.Map.entry("quantity", "quantity"), java.util.Map.entry("unit_price_minor", "unitPriceMinor"), java.util.Map.entry("discount_minor", "discountMinor"), java.util.Map.entry("line_amount_minor", "lineAmountMinor"), java.util.Map.entry("unit_cost_minor", "unitCostMinor"), java.util.Map.entry("create_time", "createTime"), java.util.Map.entry("update_time", "updateTime"), java.util.Map.entry("version", "version"))),
        java.util.Map.entry("RefundStatus", java.util.Map.ofEntries(java.util.Map.entry("retail_group", "retailGroup"), java.util.Map.entry("id", "id"), java.util.Map.entry("name", "name"), java.util.Map.entry("code", "code"), java.util.Map.entry("color", "color"), java.util.Map.entry("display_order", "displayOrder"), java.util.Map.entry("progress", "progress"), java.util.Map.entry("version", "version"))),
        java.util.Map.entry("ReturnCredit", java.util.Map.ofEntries(java.util.Map.entry("id", "id"), java.util.Map.entry("sales_line", "salesLine"), java.util.Map.entry("refund_status", "refundStatus"), java.util.Map.entry("credit_number", "creditNumber"), java.util.Map.entry("credit_date", "creditDate"), java.util.Map.entry("returned_units", "returnedUnits"), java.util.Map.entry("refund_minor", "refundMinor"), java.util.Map.entry("recovered_cost_minor", "recoveredCostMinor"), java.util.Map.entry("create_time", "createTime"), java.util.Map.entry("update_time", "updateTime"), java.util.Map.entry("version", "version")))
    );
  }

  /** Accepted legacy aliases; empty until explicitly declared by the model. */
  public static java.util.Map<String, java.util.Map<String, String>> wireFieldAliases() {
    return java.util.Map.of();
  }

  private static void ensureGeneratedBootstrap(io.teaql.core.UserContext context) {
    var domainRoots = Q.retailGroups().withIdIs(1L).comment("what: locate generated Domain Root").purpose("why: idempotent runtime bootstrap").executeForList(context);
    com.example.retailinsightservice.retailgroup.RetailGroup domainRoot;
    if (domainRoots.isEmpty()) {
      domainRoot = new com.example.retailinsightservice.retailgroup.RetailGroup();
      io.teaql.core.GeneratedSchemaBootstrap.initializeFixedId(context, domainRoot, 1L);
      domainRoot.updateName("Summit Retail");
      domainRoot.auditAs("create generated Domain Root RetailGroup").save(context);
    } else { domainRoot = domainRoots.get(0); }
    context.withActiveRoot(new io.teaql.core.ContextEntityRef("RetailGroup", domainRoot.getId()));
    var constantSalesChannel1001Rows = Q.salesChannels().withIdIs(1001L).comment("what: locate generated constant").purpose("why: idempotent runtime bootstrap").executeForList(context);
    if (constantSalesChannel1001Rows.isEmpty()) {
      com.example.retailinsightservice.saleschannel.SalesChannel constantSalesChannel1001 = new com.example.retailinsightservice.saleschannel.SalesChannel();
      constantSalesChannel1001 = io.teaql.core.GeneratedSchemaBootstrap.initializeFixedId(context, constantSalesChannel1001, 1001L);
      constantSalesChannel1001.updateRetailGroup(domainRoot);
      constantSalesChannel1001.updateName("Online");
      constantSalesChannel1001.updateCode("ONLINE");
      constantSalesChannel1001.updateColor("#156A78");
      constantSalesChannel1001.updateDisplayOrder(new java.math.BigDecimal("1"));
      constantSalesChannel1001.updateProgress(new java.math.BigDecimal("0"));
      constantSalesChannel1001.auditAs("create model constant SalesChannel(1001)").save(context);
    } else {
      com.example.retailinsightservice.saleschannel.SalesChannel constantSalesChannel1001 = constantSalesChannel1001Rows.get(0);
      boolean changed = false;
      if (!(java.util.Objects.equals(constantSalesChannel1001.getRetailGroup().getId(), domainRoot.getId()))) { constantSalesChannel1001.updateRetailGroup(domainRoot); changed = true; }
      if (!(java.util.Objects.equals(constantSalesChannel1001.getName(), "Online"))) { constantSalesChannel1001.updateName("Online"); changed = true; }
      if (!(java.util.Objects.equals(constantSalesChannel1001.getCode(), "ONLINE"))) { constantSalesChannel1001.updateCode("ONLINE"); changed = true; }
      if (!(java.util.Objects.equals(constantSalesChannel1001.getColor(), "#156A78"))) { constantSalesChannel1001.updateColor("#156A78"); changed = true; }
      if (!((constantSalesChannel1001.getDisplayOrder() != null && constantSalesChannel1001.getDisplayOrder().compareTo(new java.math.BigDecimal("1")) == 0))) { constantSalesChannel1001.updateDisplayOrder(new java.math.BigDecimal("1")); changed = true; }
      if (!((constantSalesChannel1001.getProgress() != null && constantSalesChannel1001.getProgress().compareTo(new java.math.BigDecimal("0")) == 0))) { constantSalesChannel1001.updateProgress(new java.math.BigDecimal("0")); changed = true; }
      if (changed) constantSalesChannel1001.auditAs("reconcile model constant SalesChannel(1001)").save(context);
    }
    var constantSalesChannel1002Rows = Q.salesChannels().withIdIs(1002L).comment("what: locate generated constant").purpose("why: idempotent runtime bootstrap").executeForList(context);
    if (constantSalesChannel1002Rows.isEmpty()) {
      com.example.retailinsightservice.saleschannel.SalesChannel constantSalesChannel1002 = new com.example.retailinsightservice.saleschannel.SalesChannel();
      constantSalesChannel1002 = io.teaql.core.GeneratedSchemaBootstrap.initializeFixedId(context, constantSalesChannel1002, 1002L);
      constantSalesChannel1002.updateRetailGroup(domainRoot);
      constantSalesChannel1002.updateName("Counter");
      constantSalesChannel1002.updateCode("COUNTER");
      constantSalesChannel1002.updateColor("#B75F28");
      constantSalesChannel1002.updateDisplayOrder(new java.math.BigDecimal("2"));
      constantSalesChannel1002.updateProgress(new java.math.BigDecimal("0"));
      constantSalesChannel1002.auditAs("create model constant SalesChannel(1002)").save(context);
    } else {
      com.example.retailinsightservice.saleschannel.SalesChannel constantSalesChannel1002 = constantSalesChannel1002Rows.get(0);
      boolean changed = false;
      if (!(java.util.Objects.equals(constantSalesChannel1002.getRetailGroup().getId(), domainRoot.getId()))) { constantSalesChannel1002.updateRetailGroup(domainRoot); changed = true; }
      if (!(java.util.Objects.equals(constantSalesChannel1002.getName(), "Counter"))) { constantSalesChannel1002.updateName("Counter"); changed = true; }
      if (!(java.util.Objects.equals(constantSalesChannel1002.getCode(), "COUNTER"))) { constantSalesChannel1002.updateCode("COUNTER"); changed = true; }
      if (!(java.util.Objects.equals(constantSalesChannel1002.getColor(), "#B75F28"))) { constantSalesChannel1002.updateColor("#B75F28"); changed = true; }
      if (!((constantSalesChannel1002.getDisplayOrder() != null && constantSalesChannel1002.getDisplayOrder().compareTo(new java.math.BigDecimal("2")) == 0))) { constantSalesChannel1002.updateDisplayOrder(new java.math.BigDecimal("2")); changed = true; }
      if (!((constantSalesChannel1002.getProgress() != null && constantSalesChannel1002.getProgress().compareTo(new java.math.BigDecimal("0")) == 0))) { constantSalesChannel1002.updateProgress(new java.math.BigDecimal("0")); changed = true; }
      if (changed) constantSalesChannel1002.auditAs("reconcile model constant SalesChannel(1002)").save(context);
    }
    var constantOrderStatus1001Rows = Q.orderStatuses().withIdIs(1001L).comment("what: locate generated constant").purpose("why: idempotent runtime bootstrap").executeForList(context);
    if (constantOrderStatus1001Rows.isEmpty()) {
      com.example.retailinsightservice.orderstatus.OrderStatus constantOrderStatus1001 = new com.example.retailinsightservice.orderstatus.OrderStatus();
      constantOrderStatus1001 = io.teaql.core.GeneratedSchemaBootstrap.initializeFixedId(context, constantOrderStatus1001, 1001L);
      constantOrderStatus1001.updateRetailGroup(domainRoot);
      constantOrderStatus1001.updateName("Draft");
      constantOrderStatus1001.updateCode("DRAFT");
      constantOrderStatus1001.updateColor("#687386");
      constantOrderStatus1001.updateDisplayOrder(new java.math.BigDecimal("1"));
      constantOrderStatus1001.updateProgress(new java.math.BigDecimal("0"));
      constantOrderStatus1001.auditAs("create model constant OrderStatus(1001)").save(context);
    } else {
      com.example.retailinsightservice.orderstatus.OrderStatus constantOrderStatus1001 = constantOrderStatus1001Rows.get(0);
      boolean changed = false;
      if (!(java.util.Objects.equals(constantOrderStatus1001.getRetailGroup().getId(), domainRoot.getId()))) { constantOrderStatus1001.updateRetailGroup(domainRoot); changed = true; }
      if (!(java.util.Objects.equals(constantOrderStatus1001.getName(), "Draft"))) { constantOrderStatus1001.updateName("Draft"); changed = true; }
      if (!(java.util.Objects.equals(constantOrderStatus1001.getCode(), "DRAFT"))) { constantOrderStatus1001.updateCode("DRAFT"); changed = true; }
      if (!(java.util.Objects.equals(constantOrderStatus1001.getColor(), "#687386"))) { constantOrderStatus1001.updateColor("#687386"); changed = true; }
      if (!((constantOrderStatus1001.getDisplayOrder() != null && constantOrderStatus1001.getDisplayOrder().compareTo(new java.math.BigDecimal("1")) == 0))) { constantOrderStatus1001.updateDisplayOrder(new java.math.BigDecimal("1")); changed = true; }
      if (!((constantOrderStatus1001.getProgress() != null && constantOrderStatus1001.getProgress().compareTo(new java.math.BigDecimal("0")) == 0))) { constantOrderStatus1001.updateProgress(new java.math.BigDecimal("0")); changed = true; }
      if (changed) constantOrderStatus1001.auditAs("reconcile model constant OrderStatus(1001)").save(context);
    }
    var constantOrderStatus1002Rows = Q.orderStatuses().withIdIs(1002L).comment("what: locate generated constant").purpose("why: idempotent runtime bootstrap").executeForList(context);
    if (constantOrderStatus1002Rows.isEmpty()) {
      com.example.retailinsightservice.orderstatus.OrderStatus constantOrderStatus1002 = new com.example.retailinsightservice.orderstatus.OrderStatus();
      constantOrderStatus1002 = io.teaql.core.GeneratedSchemaBootstrap.initializeFixedId(context, constantOrderStatus1002, 1002L);
      constantOrderStatus1002.updateRetailGroup(domainRoot);
      constantOrderStatus1002.updateName("Confirmed");
      constantOrderStatus1002.updateCode("CONFIRMED");
      constantOrderStatus1002.updateColor("#415DC5");
      constantOrderStatus1002.updateDisplayOrder(new java.math.BigDecimal("2"));
      constantOrderStatus1002.updateProgress(new java.math.BigDecimal("50"));
      constantOrderStatus1002.auditAs("create model constant OrderStatus(1002)").save(context);
    } else {
      com.example.retailinsightservice.orderstatus.OrderStatus constantOrderStatus1002 = constantOrderStatus1002Rows.get(0);
      boolean changed = false;
      if (!(java.util.Objects.equals(constantOrderStatus1002.getRetailGroup().getId(), domainRoot.getId()))) { constantOrderStatus1002.updateRetailGroup(domainRoot); changed = true; }
      if (!(java.util.Objects.equals(constantOrderStatus1002.getName(), "Confirmed"))) { constantOrderStatus1002.updateName("Confirmed"); changed = true; }
      if (!(java.util.Objects.equals(constantOrderStatus1002.getCode(), "CONFIRMED"))) { constantOrderStatus1002.updateCode("CONFIRMED"); changed = true; }
      if (!(java.util.Objects.equals(constantOrderStatus1002.getColor(), "#415DC5"))) { constantOrderStatus1002.updateColor("#415DC5"); changed = true; }
      if (!((constantOrderStatus1002.getDisplayOrder() != null && constantOrderStatus1002.getDisplayOrder().compareTo(new java.math.BigDecimal("2")) == 0))) { constantOrderStatus1002.updateDisplayOrder(new java.math.BigDecimal("2")); changed = true; }
      if (!((constantOrderStatus1002.getProgress() != null && constantOrderStatus1002.getProgress().compareTo(new java.math.BigDecimal("50")) == 0))) { constantOrderStatus1002.updateProgress(new java.math.BigDecimal("50")); changed = true; }
      if (changed) constantOrderStatus1002.auditAs("reconcile model constant OrderStatus(1002)").save(context);
    }
    var constantOrderStatus1003Rows = Q.orderStatuses().withIdIs(1003L).comment("what: locate generated constant").purpose("why: idempotent runtime bootstrap").executeForList(context);
    if (constantOrderStatus1003Rows.isEmpty()) {
      com.example.retailinsightservice.orderstatus.OrderStatus constantOrderStatus1003 = new com.example.retailinsightservice.orderstatus.OrderStatus();
      constantOrderStatus1003 = io.teaql.core.GeneratedSchemaBootstrap.initializeFixedId(context, constantOrderStatus1003, 1003L);
      constantOrderStatus1003.updateRetailGroup(domainRoot);
      constantOrderStatus1003.updateName("Paid");
      constantOrderStatus1003.updateCode("PAID");
      constantOrderStatus1003.updateColor("#11744E");
      constantOrderStatus1003.updateDisplayOrder(new java.math.BigDecimal("3"));
      constantOrderStatus1003.updateProgress(new java.math.BigDecimal("100"));
      constantOrderStatus1003.auditAs("create model constant OrderStatus(1003)").save(context);
    } else {
      com.example.retailinsightservice.orderstatus.OrderStatus constantOrderStatus1003 = constantOrderStatus1003Rows.get(0);
      boolean changed = false;
      if (!(java.util.Objects.equals(constantOrderStatus1003.getRetailGroup().getId(), domainRoot.getId()))) { constantOrderStatus1003.updateRetailGroup(domainRoot); changed = true; }
      if (!(java.util.Objects.equals(constantOrderStatus1003.getName(), "Paid"))) { constantOrderStatus1003.updateName("Paid"); changed = true; }
      if (!(java.util.Objects.equals(constantOrderStatus1003.getCode(), "PAID"))) { constantOrderStatus1003.updateCode("PAID"); changed = true; }
      if (!(java.util.Objects.equals(constantOrderStatus1003.getColor(), "#11744E"))) { constantOrderStatus1003.updateColor("#11744E"); changed = true; }
      if (!((constantOrderStatus1003.getDisplayOrder() != null && constantOrderStatus1003.getDisplayOrder().compareTo(new java.math.BigDecimal("3")) == 0))) { constantOrderStatus1003.updateDisplayOrder(new java.math.BigDecimal("3")); changed = true; }
      if (!((constantOrderStatus1003.getProgress() != null && constantOrderStatus1003.getProgress().compareTo(new java.math.BigDecimal("100")) == 0))) { constantOrderStatus1003.updateProgress(new java.math.BigDecimal("100")); changed = true; }
      if (changed) constantOrderStatus1003.auditAs("reconcile model constant OrderStatus(1003)").save(context);
    }
    var constantOrderStatus1004Rows = Q.orderStatuses().withIdIs(1004L).comment("what: locate generated constant").purpose("why: idempotent runtime bootstrap").executeForList(context);
    if (constantOrderStatus1004Rows.isEmpty()) {
      com.example.retailinsightservice.orderstatus.OrderStatus constantOrderStatus1004 = new com.example.retailinsightservice.orderstatus.OrderStatus();
      constantOrderStatus1004 = io.teaql.core.GeneratedSchemaBootstrap.initializeFixedId(context, constantOrderStatus1004, 1004L);
      constantOrderStatus1004.updateRetailGroup(domainRoot);
      constantOrderStatus1004.updateName("Cancelled");
      constantOrderStatus1004.updateCode("CANCELLED");
      constantOrderStatus1004.updateColor("#A04B36");
      constantOrderStatus1004.updateDisplayOrder(new java.math.BigDecimal("4"));
      constantOrderStatus1004.updateProgress(new java.math.BigDecimal("0"));
      constantOrderStatus1004.auditAs("create model constant OrderStatus(1004)").save(context);
    } else {
      com.example.retailinsightservice.orderstatus.OrderStatus constantOrderStatus1004 = constantOrderStatus1004Rows.get(0);
      boolean changed = false;
      if (!(java.util.Objects.equals(constantOrderStatus1004.getRetailGroup().getId(), domainRoot.getId()))) { constantOrderStatus1004.updateRetailGroup(domainRoot); changed = true; }
      if (!(java.util.Objects.equals(constantOrderStatus1004.getName(), "Cancelled"))) { constantOrderStatus1004.updateName("Cancelled"); changed = true; }
      if (!(java.util.Objects.equals(constantOrderStatus1004.getCode(), "CANCELLED"))) { constantOrderStatus1004.updateCode("CANCELLED"); changed = true; }
      if (!(java.util.Objects.equals(constantOrderStatus1004.getColor(), "#A04B36"))) { constantOrderStatus1004.updateColor("#A04B36"); changed = true; }
      if (!((constantOrderStatus1004.getDisplayOrder() != null && constantOrderStatus1004.getDisplayOrder().compareTo(new java.math.BigDecimal("4")) == 0))) { constantOrderStatus1004.updateDisplayOrder(new java.math.BigDecimal("4")); changed = true; }
      if (!((constantOrderStatus1004.getProgress() != null && constantOrderStatus1004.getProgress().compareTo(new java.math.BigDecimal("0")) == 0))) { constantOrderStatus1004.updateProgress(new java.math.BigDecimal("0")); changed = true; }
      if (changed) constantOrderStatus1004.auditAs("reconcile model constant OrderStatus(1004)").save(context);
    }
    var constantRefundStatus1001Rows = Q.refundStatuses().withIdIs(1001L).comment("what: locate generated constant").purpose("why: idempotent runtime bootstrap").executeForList(context);
    if (constantRefundStatus1001Rows.isEmpty()) {
      com.example.retailinsightservice.refundstatus.RefundStatus constantRefundStatus1001 = new com.example.retailinsightservice.refundstatus.RefundStatus();
      constantRefundStatus1001 = io.teaql.core.GeneratedSchemaBootstrap.initializeFixedId(context, constantRefundStatus1001, 1001L);
      constantRefundStatus1001.updateRetailGroup(domainRoot);
      constantRefundStatus1001.updateName("Requested");
      constantRefundStatus1001.updateCode("REQUESTED");
      constantRefundStatus1001.updateColor("#687386");
      constantRefundStatus1001.updateDisplayOrder(new java.math.BigDecimal("1"));
      constantRefundStatus1001.updateProgress(new java.math.BigDecimal("0"));
      constantRefundStatus1001.auditAs("create model constant RefundStatus(1001)").save(context);
    } else {
      com.example.retailinsightservice.refundstatus.RefundStatus constantRefundStatus1001 = constantRefundStatus1001Rows.get(0);
      boolean changed = false;
      if (!(java.util.Objects.equals(constantRefundStatus1001.getRetailGroup().getId(), domainRoot.getId()))) { constantRefundStatus1001.updateRetailGroup(domainRoot); changed = true; }
      if (!(java.util.Objects.equals(constantRefundStatus1001.getName(), "Requested"))) { constantRefundStatus1001.updateName("Requested"); changed = true; }
      if (!(java.util.Objects.equals(constantRefundStatus1001.getCode(), "REQUESTED"))) { constantRefundStatus1001.updateCode("REQUESTED"); changed = true; }
      if (!(java.util.Objects.equals(constantRefundStatus1001.getColor(), "#687386"))) { constantRefundStatus1001.updateColor("#687386"); changed = true; }
      if (!((constantRefundStatus1001.getDisplayOrder() != null && constantRefundStatus1001.getDisplayOrder().compareTo(new java.math.BigDecimal("1")) == 0))) { constantRefundStatus1001.updateDisplayOrder(new java.math.BigDecimal("1")); changed = true; }
      if (!((constantRefundStatus1001.getProgress() != null && constantRefundStatus1001.getProgress().compareTo(new java.math.BigDecimal("0")) == 0))) { constantRefundStatus1001.updateProgress(new java.math.BigDecimal("0")); changed = true; }
      if (changed) constantRefundStatus1001.auditAs("reconcile model constant RefundStatus(1001)").save(context);
    }
    var constantRefundStatus1002Rows = Q.refundStatuses().withIdIs(1002L).comment("what: locate generated constant").purpose("why: idempotent runtime bootstrap").executeForList(context);
    if (constantRefundStatus1002Rows.isEmpty()) {
      com.example.retailinsightservice.refundstatus.RefundStatus constantRefundStatus1002 = new com.example.retailinsightservice.refundstatus.RefundStatus();
      constantRefundStatus1002 = io.teaql.core.GeneratedSchemaBootstrap.initializeFixedId(context, constantRefundStatus1002, 1002L);
      constantRefundStatus1002.updateRetailGroup(domainRoot);
      constantRefundStatus1002.updateName("Settled");
      constantRefundStatus1002.updateCode("SETTLED");
      constantRefundStatus1002.updateColor("#11744E");
      constantRefundStatus1002.updateDisplayOrder(new java.math.BigDecimal("2"));
      constantRefundStatus1002.updateProgress(new java.math.BigDecimal("100"));
      constantRefundStatus1002.auditAs("create model constant RefundStatus(1002)").save(context);
    } else {
      com.example.retailinsightservice.refundstatus.RefundStatus constantRefundStatus1002 = constantRefundStatus1002Rows.get(0);
      boolean changed = false;
      if (!(java.util.Objects.equals(constantRefundStatus1002.getRetailGroup().getId(), domainRoot.getId()))) { constantRefundStatus1002.updateRetailGroup(domainRoot); changed = true; }
      if (!(java.util.Objects.equals(constantRefundStatus1002.getName(), "Settled"))) { constantRefundStatus1002.updateName("Settled"); changed = true; }
      if (!(java.util.Objects.equals(constantRefundStatus1002.getCode(), "SETTLED"))) { constantRefundStatus1002.updateCode("SETTLED"); changed = true; }
      if (!(java.util.Objects.equals(constantRefundStatus1002.getColor(), "#11744E"))) { constantRefundStatus1002.updateColor("#11744E"); changed = true; }
      if (!((constantRefundStatus1002.getDisplayOrder() != null && constantRefundStatus1002.getDisplayOrder().compareTo(new java.math.BigDecimal("2")) == 0))) { constantRefundStatus1002.updateDisplayOrder(new java.math.BigDecimal("2")); changed = true; }
      if (!((constantRefundStatus1002.getProgress() != null && constantRefundStatus1002.getProgress().compareTo(new java.math.BigDecimal("100")) == 0))) { constantRefundStatus1002.updateProgress(new java.math.BigDecimal("100")); changed = true; }
      if (changed) constantRefundStatus1002.auditAs("reconcile model constant RefundStatus(1002)").save(context);
    }
    var constantRefundStatus1003Rows = Q.refundStatuses().withIdIs(1003L).comment("what: locate generated constant").purpose("why: idempotent runtime bootstrap").executeForList(context);
    if (constantRefundStatus1003Rows.isEmpty()) {
      com.example.retailinsightservice.refundstatus.RefundStatus constantRefundStatus1003 = new com.example.retailinsightservice.refundstatus.RefundStatus();
      constantRefundStatus1003 = io.teaql.core.GeneratedSchemaBootstrap.initializeFixedId(context, constantRefundStatus1003, 1003L);
      constantRefundStatus1003.updateRetailGroup(domainRoot);
      constantRefundStatus1003.updateName("Rejected");
      constantRefundStatus1003.updateCode("REJECTED");
      constantRefundStatus1003.updateColor("#A04B36");
      constantRefundStatus1003.updateDisplayOrder(new java.math.BigDecimal("3"));
      constantRefundStatus1003.updateProgress(new java.math.BigDecimal("0"));
      constantRefundStatus1003.auditAs("create model constant RefundStatus(1003)").save(context);
    } else {
      com.example.retailinsightservice.refundstatus.RefundStatus constantRefundStatus1003 = constantRefundStatus1003Rows.get(0);
      boolean changed = false;
      if (!(java.util.Objects.equals(constantRefundStatus1003.getRetailGroup().getId(), domainRoot.getId()))) { constantRefundStatus1003.updateRetailGroup(domainRoot); changed = true; }
      if (!(java.util.Objects.equals(constantRefundStatus1003.getName(), "Rejected"))) { constantRefundStatus1003.updateName("Rejected"); changed = true; }
      if (!(java.util.Objects.equals(constantRefundStatus1003.getCode(), "REJECTED"))) { constantRefundStatus1003.updateCode("REJECTED"); changed = true; }
      if (!(java.util.Objects.equals(constantRefundStatus1003.getColor(), "#A04B36"))) { constantRefundStatus1003.updateColor("#A04B36"); changed = true; }
      if (!((constantRefundStatus1003.getDisplayOrder() != null && constantRefundStatus1003.getDisplayOrder().compareTo(new java.math.BigDecimal("3")) == 0))) { constantRefundStatus1003.updateDisplayOrder(new java.math.BigDecimal("3")); changed = true; }
      if (!((constantRefundStatus1003.getProgress() != null && constantRefundStatus1003.getProgress().compareTo(new java.math.BigDecimal("0")) == 0))) { constantRefundStatus1003.updateProgress(new java.math.BigDecimal("0")); changed = true; }
      if (changed) constantRefundStatus1003.auditAs("reconcile model constant RefundStatus(1003)").save(context);
    }
  }
}
