
package com.teaql.supplieronboardingservice;

import io.teaql.core.FieldLayout;
import io.teaql.core.meta.EntityDescriptor;
import io.teaql.core.meta.EntityMetaAssembler;
import io.teaql.core.meta.EntityMetaFactory;
import io.teaql.core.meta.PropertyDescriptor;

public class EntityMetaRegistry implements EntityMetaAssembler {
  private EntityMetaFactory $factory;

  @Override
  public void assemble(EntityMetaFactory factory) {
    this.$factory = factory;
    registerWarehouse();
    registerSupplier();
  }
  private void registerWarehouse() {
      FieldLayout.installGenerated(com.teaql.supplieronboardingservice.warehouse.Warehouse.__TEAQL_FIELD_LAYOUT);
      EntityDescriptor entityDescriptor = new EntityDescriptor();
      entityDescriptor.setType(com.teaql.supplieronboardingservice.warehouse.Warehouse.INTERNAL_TYPE);
      entityDescriptor.setTargetType(com.teaql.supplieronboardingservice.warehouse.Warehouse.class);
      entityDescriptor.setEntitySupplier(com.teaql.supplieronboardingservice.warehouse.Warehouse::new);
      entityDescriptor.with("name", "Warehouse")

      .with("zh_CN", "仓库")

      .with("message_label_en", "Warehouse")

      .with("message_label_zh_CN", "仓库")

      .with("message_label_zh_TW", "倉庫")

      .with("message_label_ja", "倉庫")

      .with("message_label_ko", "창고")

      .with("message_label_de", "Lager")

      .with("message_label_fr", "entrepôt")

      .with("message_label_es", "almacén")

      .with("message_label_pt", "armazém")

      .with("message_label_ar", "المستودع")

      .with("message_label_th", "คลังสินค้า")

      .with("message_label_id", "gudang")

      .with("message_label_fil", "bodega")

      .with("message_label_uk", "склад")

      .with("message_label_vi", "kho")
      ;

      entityDescriptor.setAuditMaskFields(java.util.List.of());
      PropertyDescriptor id = 
      entityDescriptor.addSimpleProperty(com.teaql.supplieronboardingservice.warehouse.Warehouse.ID_PROPERTY, Long.class)
      ;
      PropertyDescriptor name = 
      entityDescriptor.addSimpleProperty(com.teaql.supplieronboardingservice.warehouse.Warehouse.NAME_PROPERTY, String.class)
      ;
      PropertyDescriptor version = 
      entityDescriptor.addSimpleProperty(com.teaql.supplieronboardingservice.warehouse.Warehouse.VERSION_PROPERTY, Long.class)
      ;
      entityDescriptor.findProperty(com.teaql.supplieronboardingservice.warehouse.Warehouse.ID_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.teaql.supplieronboardingservice.warehouse.Warehouse.ID_PROPERTY).with("message_label_ar", "المعرّف")

      .with("message_label_vi", "mã định danh")

      .with("message_label_th", "รหัส")

      .with("message_label_es", "identificador")

      .with("message_label_ja", "識別子")

      .with("oracle_sqlType", "number(11)")

      .with("message_label_ko", "식별자")

      .with("isId", "true")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("message_label_en", "identifier")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("message_label_zh_TW", "識別碼")

      .with("graphqlType", "Long")

      .with("isText", "false")

      .with("isPassword", "false")

      .with("isVersion", "false")

      .with("message_label_id", "pengenal")

      .with("message_label_uk", "ідентифікатор")

      .with("javaType", "java.lang.Long")

      .with("message_label_de", "Kennung")

      .with("sqlType", "BIGINT")

      .with("message_label_zh_CN", "标识符")

      .with("message_label_pt", "identificador")

      .with("message_label_fr", "identifiant")

      .with("message_label_fil", "pantukoy")

      .with("isTime", "false")
      ;

      entityDescriptor.findProperty(com.teaql.supplieronboardingservice.warehouse.Warehouse.NAME_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.teaql.supplieronboardingservice.warehouse.Warehouse.NAME_PROPERTY).with("message_label_ar", "اسم المستودع")

      .with("message_label_vi", "tên kho")

      .with("message_label_th", "ชื่อคลังสินค้า")

      .with("message_label_es", "nombre del almacén")

      .with("message_label_ja", "倉庫名")

      .with("message_label_ko", "창고명")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("message_label_en", "warehouse name")

      .with("isString", "true")

      .with("isDate", "false")

      .with("message_label_zh_TW", "倉庫名稱")

      .with("graphqlType", "String")

      .with("isText", "false")

      .with("isPassword", "false")

      .with("max", "100")

      .with("isVersion", "false")

      .with("message_label_id", "nama gudang")

      .with("message_label_uk", "назва складу")

      .with("javaType", "java.lang.String")

      .with("message_label_de", "Lagername")

      .with("candidates", "Central Warehouse")

      .with("sqlType", "VARCHAR(<max>)")

      .with("message_label_zh_CN", "仓库名称")

      .with("message_label_pt", "nome do armazém")

      .with("message_label_fr", "nom de l’entrepôt")

      .with("message_label_fil", "pangalan ng bodega")

      .with("isTime", "false")
      ;

      entityDescriptor.findProperty(com.teaql.supplieronboardingservice.warehouse.Warehouse.VERSION_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.teaql.supplieronboardingservice.warehouse.Warehouse.VERSION_PROPERTY).with("message_label_ar", "الإصدار")

      .with("message_label_vi", "phiên bản")

      .with("message_label_th", "เวอร์ชัน")

      .with("message_label_es", "versión")

      .with("message_label_ja", "バージョン")

      .with("oracle_sqlType", "number(11)")

      .with("message_label_ko", "버전")

      .with("isId", "false")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("message_label_en", "version")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("message_label_zh_TW", "版本")

      .with("graphqlType", "Long")

      .with("isText", "false")

      .with("isPassword", "false")

      .with("isVersion", "true")

      .with("message_label_id", "versi")

      .with("message_label_uk", "версія")

      .with("javaType", "java.lang.Long")

      .with("message_label_de", "Version")

      .with("sqlType", "BIGINT")

      .with("message_label_zh_CN", "版本")

      .with("message_label_pt", "versão")

      .with("message_label_fr", "version")

      .with("message_label_fil", "bersiyon")

      .with("isTime", "false")
      ;

      $factory.register(entityDescriptor);
  }
  private void registerSupplier() {
      FieldLayout.installGenerated(com.teaql.supplieronboardingservice.supplier.Supplier.__TEAQL_FIELD_LAYOUT);
      EntityDescriptor entityDescriptor = new EntityDescriptor();
      entityDescriptor.setType(com.teaql.supplieronboardingservice.supplier.Supplier.INTERNAL_TYPE);
      entityDescriptor.setTargetType(com.teaql.supplieronboardingservice.supplier.Supplier.class);
      entityDescriptor.setEntitySupplier(com.teaql.supplieronboardingservice.supplier.Supplier::new);
      entityDescriptor.with("name", "Supplier")

      .with("zh_CN", "供应商")

      .with("message_label_en", "Supplier")

      .with("message_label_zh_CN", "供应商")

      .with("message_label_zh_TW", "供應商")

      .with("message_label_ja", "仕入先")

      .with("message_label_ko", "공급업체")

      .with("message_label_de", "Lieferant")

      .with("message_label_fr", "fournisseur")

      .with("message_label_es", "proveedor")

      .with("message_label_pt", "fornecedor")

      .with("message_label_ar", "المورد")

      .with("message_label_th", "ผู้จัดจำหน่าย")

      .with("message_label_id", "pemasok")

      .with("message_label_fil", "tagapagtustos")

      .with("message_label_uk", "постачальник")

      .with("message_label_vi", "nhà cung cấp")
      ;

      entityDescriptor.setAuditMaskFields(java.util.List.of());
      PropertyDescriptor id = 
      entityDescriptor.addSimpleProperty(com.teaql.supplieronboardingservice.supplier.Supplier.ID_PROPERTY, Long.class)
      ;
      PropertyDescriptor warehouse = 
      entityDescriptor.addObjectProperty($factory, com.teaql.supplieronboardingservice.supplier.Supplier.WAREHOUSE_PROPERTY, com.teaql.supplieronboardingservice.warehouse.Warehouse.INTERNAL_TYPE, com.teaql.supplieronboardingservice.warehouse.Warehouse.SUPPLIER_LIST_PROPERTY, com.teaql.supplieronboardingservice.warehouse.Warehouse.class)
      ;
      PropertyDescriptor name = 
      entityDescriptor.addSimpleProperty(com.teaql.supplieronboardingservice.supplier.Supplier.NAME_PROPERTY, String.class)
      ;
      PropertyDescriptor minimumOrderQuantity = 
      entityDescriptor.addSimpleProperty(com.teaql.supplieronboardingservice.supplier.Supplier.MINIMUM_ORDER_QUANTITY_PROPERTY, Integer.class)
      ;
      PropertyDescriptor version = 
      entityDescriptor.addSimpleProperty(com.teaql.supplieronboardingservice.supplier.Supplier.VERSION_PROPERTY, Long.class)
      ;
      entityDescriptor.findProperty(com.teaql.supplieronboardingservice.supplier.Supplier.ID_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.teaql.supplieronboardingservice.supplier.Supplier.ID_PROPERTY).with("message_label_ar", "المعرّف")

      .with("message_label_vi", "mã định danh")

      .with("message_label_th", "รหัส")

      .with("message_label_es", "identificador")

      .with("message_label_ja", "識別子")

      .with("oracle_sqlType", "number(11)")

      .with("message_label_ko", "식별자")

      .with("isId", "true")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("message_label_en", "identifier")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("message_label_zh_TW", "識別碼")

      .with("graphqlType", "Long")

      .with("isText", "false")

      .with("isPassword", "false")

      .with("isVersion", "false")

      .with("message_label_id", "pengenal")

      .with("message_label_uk", "ідентифікатор")

      .with("javaType", "java.lang.Long")

      .with("message_label_de", "Kennung")

      .with("sqlType", "BIGINT")

      .with("message_label_zh_CN", "标识符")

      .with("message_label_pt", "identificador")

      .with("message_label_fr", "identifiant")

      .with("message_label_fil", "pantukoy")

      .with("isTime", "false")
      ;

      entityDescriptor.findProperty(com.teaql.supplieronboardingservice.supplier.Supplier.WAREHOUSE_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.teaql.supplieronboardingservice.supplier.Supplier.WAREHOUSE_PROPERTY).with("message_label_ar", "المستودع")

      .with("message_label_vi", "kho")

      .with("message_label_th", "คลังสินค้า")

      .with("message_label_es", "almacén")

      .with("message_label_id", "gudang")

      .with("message_label_uk", "склад")

      .with("message_label_ja", "倉庫")

      .with("message_label_de", "Lager")

      .with("message_label_zh_CN", "仓库")

      .with("message_label_ko", "창고")

      .with("message_label_pt", "armazém")

      .with("message_label_en", "Warehouse")

      .with("message_label_zh_TW", "倉庫")

      .with("message_label_fr", "entrepôt")

      .with("message_label_fil", "bodega")
      ;

      entityDescriptor.findProperty(com.teaql.supplieronboardingservice.supplier.Supplier.NAME_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.teaql.supplieronboardingservice.supplier.Supplier.NAME_PROPERTY).with("message_label_ar", "اسم المورد")

      .with("message_label_vi", "tên nhà cung cấp")

      .with("message_label_th", "ชื่อผู้จัดจำหน่าย")

      .with("message_label_es", "nombre del proveedor")

      .with("message_label_ja", "仕入先名")

      .with("min", "1")

      .with("message_label_ko", "공급업체명")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("message_label_en", "supplier name")

      .with("isString", "true")

      .with("isDate", "false")

      .with("message_label_zh_TW", "供應商名稱")

      .with("graphqlType", "String")

      .with("isText", "false")

      .with("isPassword", "false")

      .with("max", "80")

      .with("isVersion", "false")

      .with("message_label_id", "nama pemasok")

      .with("message_label_uk", "назва постачальника")

      .with("javaType", "java.lang.String")

      .with("message_label_de", "Lieferantenname")

      .with("sqlType", "VARCHAR(<max>)")

      .with("message_label_zh_CN", "供应商名称")

      .with("message_label_pt", "nome do fornecedor")

      .with("message_label_fr", "nom du fournisseur")

      .with("message_label_fil", "pangalan ng tagapagtustos")

      .with("isTime", "false")
      ;

      entityDescriptor.findProperty(com.teaql.supplieronboardingservice.supplier.Supplier.MINIMUM_ORDER_QUANTITY_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.teaql.supplieronboardingservice.supplier.Supplier.MINIMUM_ORDER_QUANTITY_PROPERTY).with("message_label_ar", "الحد الأدنى لكمية الطلب")

      .with("message_label_vi", "số lượng đặt hàng tối thiểu")

      .with("message_label_th", "จำนวนสั่งซื้อขั้นต่ำ")

      .with("message_label_es", "cantidad mínima de pedido")

      .with("message_label_ja", "最小発注数量")

      .with("oracle_sqlType", "number(19,7)")

      .with("min", "10")

      .with("message_label_ko", "최소 주문 수량")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "true")

      .with("message_label_en", "minimum order quantity")

      .with("isInt", "true")

      .with("isString", "false")

      .with("isDate", "false")

      .with("message_label_zh_TW", "最小訂購量")

      .with("graphqlType", "Int")

      .with("isText", "false")

      .with("isPassword", "false")

      .with("max", "10000")

      .with("db2_sqlType", "decimal(19,7)")

      .with("isVersion", "false")

      .with("message_label_id", "jumlah pesanan minimum")

      .with("message_label_uk", "мінімальна кількість замовлення")

      .with("javaType", "java.lang.Integer")

      .with("message_label_de", "Mindestbestellmenge")

      .with("sqlType", "INTEGER")

      .with("message_label_zh_CN", "最小订购量")

      .with("message_label_pt", "quantidade mínima do pedido")

      .with("message_label_fr", "quantité minimale de commande")

      .with("message_label_fil", "pinakamababang dami ng order")

      .with("isTime", "false")
      ;

      entityDescriptor.findProperty(com.teaql.supplieronboardingservice.supplier.Supplier.VERSION_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.teaql.supplieronboardingservice.supplier.Supplier.VERSION_PROPERTY).with("message_label_ar", "الإصدار")

      .with("message_label_vi", "phiên bản")

      .with("message_label_th", "เวอร์ชัน")

      .with("message_label_es", "versión")

      .with("message_label_ja", "バージョン")

      .with("oracle_sqlType", "number(11)")

      .with("message_label_ko", "버전")

      .with("isId", "false")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("message_label_en", "version")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("message_label_zh_TW", "版本")

      .with("graphqlType", "Long")

      .with("isText", "false")

      .with("isPassword", "false")

      .with("isVersion", "true")

      .with("message_label_id", "versi")

      .with("message_label_uk", "версія")

      .with("javaType", "java.lang.Long")

      .with("message_label_de", "Version")

      .with("sqlType", "BIGINT")

      .with("message_label_zh_CN", "版本")

      .with("message_label_pt", "versão")

      .with("message_label_fr", "version")

      .with("message_label_fil", "bersiyon")

      .with("isTime", "false")
      ;

      $factory.register(entityDescriptor);
  }
}