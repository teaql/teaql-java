package com.teaql.supplieronboardingservice;

/** Passive generated manifest. Database changes require context.ensureSchema(). */
public final class GeneratedRuntimeModule {
  private static final io.teaql.core.RuntimeModule MODULE = io.teaql.core.RuntimeModule.of(new EntityMetaRegistry())
      .withCheckers(new com.teaql.supplieronboardingservice.warehouse.WarehouseChecker(), new com.teaql.supplieronboardingservice.supplier.SupplierChecker())
      .withCheckerPresentation(io.teaql.core.checker.CheckerPresentation.Model.fromJson(String.join("", "{\"schema\":\"teaql.checker-model/v1\",\"revision\":\"sha256:6062a2dd181642c0ffa1b6731b1402b88272a4fa7c808eb9c90f2807b61905d3\",\"entities\":{\"Supplier\":{\"labels\":{\"en\":\"Supplier\",\"zh-CN\":\"供应商\",\"zh-TW\":\"供應商\",\"ja\":\"仕入先\",\"ko\":\"공급업체\",\"de\":\"Lieferant\",\"fr\":\"fournisseur\",\"es\":\"proveedor\",\"pt\":\"fornecedor\",\"ar\":\"المورد\",\"th\":\"ผู้จัดจำหน่าย\",\"id\":\"pemasok\",\"fil\":\"tagapagtustos\",\"uk\":\"постачальник\",\"vi\":\"nhà cung cấp\"},\"fields\":[{\"name\":\"id\",\"labels\":{\"en\":\"identifier\",\"zh-CN\":\"标识符\",\"zh-TW\":\"識別碼\",\"ja\":\"識別子\",\"ko\":\"식별자\",\"de\":\"Kennung\",\"fr\":\"identifiant\",\"es\":\"identificador\",\"pt\":\"identificador\",\"ar\":\"المعرّف\",\"th\":\"รหัส\",\"id\":\"pengenal\",\"fil\":\"pantukoy\",\"uk\":\"ідентифікатор\",\"vi\":\"mã định danh\"},\"aliases\":[\"Id\"]},{\"name\":\"minimum_order_quantity\",\"labels\":{\"en\":\"minimum order quantity\",\"zh-CN\":\"最小订购量\",\"zh-TW\":\"最小訂購量\",\"ja\":\"最小発注数量\",\"ko\":\"최소 주문 수량\",\"de\":\"Mindestbestellmenge\",\"fr\":\"quantité minimale de commande\",\"es\":\"cantidad mínima de pedido\",\"pt\":\"quantidade mínima do pedido\",\"ar\":\"الحد الأدنى لكمية الطلب\",\"th\":\"จำนวนสั่งซื้อขั้นต่ำ\",\"id\":\"jumlah pesanan minimum\",\"fil\":\"pinakamababang dami ng order\",\"uk\":\"мінімальна кількість замовлення\",\"vi\":\"số lượng đặt hàng tối thiểu\"},\"aliases\":[\"MinimumOrderQuantity\",\"minimumOrderQuantity\"]},{\"name\":\"name\",\"labels\":{\"en\":\"supplier name\",\"zh-CN\":\"供应商名称\",\"zh-TW\":\"供應商名稱\",\"ja\":\"仕入先名\",\"ko\":\"공급업체명\",\"de\":\"Lieferantenname\",\"fr\":\"nom du fournisseur\",\"es\":\"nombre del proveedor\",\"pt\":\"nome do fornecedor\",\"ar\":\"اسم المورد\",\"th\":\"ชื่อผู้จัดจำหน่าย\",\"id\":\"nama pemasok\",\"fil\":\"pangalan ng tagapagtustos\",\"uk\":\"назва постачальника\",\"vi\":\"tên nhà cung cấp\"},\"aliases\":[\"Name\"]},{\"name\":\"version\",\"labels\":{\"en\":\"version\",\"zh-CN\":\"版本\",\"zh-TW\":\"版本\",\"ja\":\"バージョン\",\"ko\":\"버전\",\"de\":\"Version\",\"fr\":\"version\",\"es\":\"versión\",\"pt\":\"versão\",\"ar\":\"الإصدار\",\"th\":\"เวอร์ชัน\",\"id\":\"versi\",\"fil\":\"bersiyon\",\"uk\":\"версія\",\"vi\":\"phiên bản\"},\"aliases\":[\"Version\"]},{\"name\":\"warehouse\",\"targetType\":\"Warehouse\",\"labels\":{\"en\":\"Warehouse\",\"zh-CN\":\"仓库\",\"zh-TW\":\"倉庫\",\"ja\":\"倉庫\",\"ko\":\"창고\",\"de\":\"Lager\",\"fr\":\"entrepôt\",\"es\":\"almacén\",\"pt\":\"armazém\",\"ar\":\"المستودع\",\"th\":\"คลังสินค้า\",\"id\":\"gudang\",\"fil\":\"bodega\",\"uk\":\"склад\",\"vi\":\"kho\"},\"aliases\":[\"Warehouse\"]}]},\"Warehouse\":{\"labels\":{\"en\":\"Warehouse\",\"zh-CN\":\"仓库\",\"zh-TW\":\"倉庫\",\"ja\":\"倉庫\",\"ko\":\"창고\",\"de\":\"Lager\",\"fr\":\"entrepôt\",\"es\":\"almacén\",\"pt\":\"armazém\",\"ar\":\"المستودع\",\"th\":\"คลังสินค้า\",\"id\":\"gudang\",\"fil\":\"bodega\",\"uk\":\"склад\",\"vi\":\"kho\"},\"fields\":[{\"name\":\"id\",\"labels\":{\"en\":\"identifier\",\"zh-CN\":\"标识符\",\"zh-TW\":\"識別碼\",\"ja\":\"識別子\",\"ko\":\"식별자\",\"de\":\"Kennung\",\"fr\":\"identifiant\",\"es\":\"identificador\",\"pt\":\"identificador\",\"ar\":\"المعرّف\",\"th\":\"รหัส\",\"id\":\"pengenal\",\"fil\":\"pantukoy\",\"uk\":\"ідентифікатор\",\"vi\":\"mã định danh\"},\"aliases\":[\"Id\"]},{\"name\":\"name\",\"labels\":{\"en\":\"warehouse name\",\"zh-CN\":\"仓库名称\",\"zh-TW\":\"倉庫名稱\",\"ja\":\"倉庫名\",\"ko\":\"창고명\",\"de\":\"Lagername\",\"fr\":\"nom de l’entrepôt\",\"es\":\"nombre del almacén\",\"pt\":\"nome do armazém\",\"ar\":\"اسم المستودع\",\"th\":\"ชื่อคลังสินค้า\",\"id\":\"nama gudang\",\"fil\":\"pangalan ng bodega\",\"uk\":\"назва складу\",\"vi\":\"tên kho\"},\"aliases\":[\"Name\"]},{\"name\":\"supplier_list\",\"targetType\":\"Supplier\",\"labels\":{\"en\":\"Supplier\",\"zh-CN\":\"供应商\",\"zh-TW\":\"供應商\",\"ja\":\"仕入先\",\"ko\":\"공급업체\",\"de\":\"Lieferant\",\"fr\":\"fournisseur\",\"es\":\"proveedor\",\"pt\":\"fornecedor\",\"ar\":\"المورد\",\"th\":\"ผู้จัดจำหน่าย\",\"id\":\"pemasok\",\"fil\":\"tagapagtustos\",\"uk\":\"постачальник\",\"vi\":\"nhà cung cấp\"},\"aliases\":[\"SupplierList\",\"supplierList\"]},{\"name\":\"version\",\"labels\":{\"en\":\"version\",\"zh-CN\":\"版本\",\"zh-TW\":\"版本\",\"ja\":\"バージョン\",\"ko\":\"버전\",\"de\":\"Version\",\"fr\":\"version\",\"es\":\"versión\",\"pt\":\"versão\",\"ar\":\"الإصدار\",\"th\":\"เวอร์ชัน\",\"id\":\"versi\",\"fil\":\"bersiyon\",\"uk\":\"версія\",\"vi\":\"phiên bản\"},\"aliases\":[\"Version\"]}]}}}")))
      .withBootstrap(GeneratedRuntimeModule::ensureGeneratedBootstrap);

  private GeneratedRuntimeModule() {}
  public static io.teaql.core.RuntimeModule module() { return MODULE; }

  /** Canonical KSML field to selected JSON wire name, consumed by HTTP/TFP adapters. */
  public static java.util.Map<String, java.util.Map<String, String>> wireFieldMappings() {
    return java.util.Map.ofEntries(
        java.util.Map.entry("Warehouse", java.util.Map.ofEntries(java.util.Map.entry("id", "id"), java.util.Map.entry("name", "name"), java.util.Map.entry("version", "version"))),
        java.util.Map.entry("Supplier", java.util.Map.ofEntries(java.util.Map.entry("id", "id"), java.util.Map.entry("warehouse", "warehouse"), java.util.Map.entry("name", "name"), java.util.Map.entry("minimum_order_quantity", "minimumOrderQuantity"), java.util.Map.entry("version", "version")))
    );
  }

  /** Accepted legacy aliases; empty until explicitly declared by the model. */
  public static java.util.Map<String, java.util.Map<String, String>> wireFieldAliases() {
    return java.util.Map.of();
  }

  private static void ensureGeneratedBootstrap(io.teaql.core.UserContext context) {
    var domainRoots = Q.warehouses().withIdIs(1L).comment("what: locate generated Domain Root").purpose("why: idempotent runtime bootstrap").executeForList(context);
    com.teaql.supplieronboardingservice.warehouse.Warehouse domainRoot;
    if (domainRoots.isEmpty()) {
      domainRoot = new com.teaql.supplieronboardingservice.warehouse.Warehouse();
      io.teaql.core.GeneratedSchemaBootstrap.initializeFixedId(context, domainRoot, 1L);
      domainRoot.updateName("Central Warehouse");
      domainRoot.auditAs("create generated Domain Root Warehouse").save(context);
    } else { domainRoot = domainRoots.get(0); }
    context.withActiveRoot(new io.teaql.core.ContextEntityRef("Warehouse", domainRoot.getId()));
  }
}
