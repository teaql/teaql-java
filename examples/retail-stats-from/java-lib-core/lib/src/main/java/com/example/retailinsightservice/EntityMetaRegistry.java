
package com.example.retailinsightservice;

import io.teaql.core.FieldLayout;
import io.teaql.core.meta.EntityDescriptor;
import io.teaql.core.meta.EntityMetaAssembler;
import io.teaql.core.meta.EntityMetaFactory;
import io.teaql.core.meta.PropertyDescriptor;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class EntityMetaRegistry implements EntityMetaAssembler {
  private EntityMetaFactory $factory;

  @Override
  public void assemble(EntityMetaFactory factory) {
    this.$factory = factory;
    registerRetailGroup();
    registerSalesRegion();
    registerRetailStore();
    registerMemberAccount();
    registerProductCategory();
    registerStockItem();
    registerSalesChannel();
    registerOrderStatus();
    registerSalesOrder();
    registerSalesLine();
    registerRefundStatus();
    registerReturnCredit();
  }
  private void registerRetailGroup() {
      FieldLayout.installGenerated(com.example.retailinsightservice.retailgroup.RetailGroup.__TEAQL_FIELD_LAYOUT);
      EntityDescriptor entityDescriptor = new EntityDescriptor();
      entityDescriptor.setType(com.example.retailinsightservice.retailgroup.RetailGroup.INTERNAL_TYPE);
      entityDescriptor.setTargetType(com.example.retailinsightservice.retailgroup.RetailGroup.class);
      entityDescriptor.setEntitySupplier(com.example.retailinsightservice.retailgroup.RetailGroup::new);
      entityDescriptor.with("name", "Retail Group")

      .with("module", "Network")

      .with("module_key", "network")
      ;

      entityDescriptor.setAuditMaskFields(java.util.List.of());
      PropertyDescriptor id = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.retailgroup.RetailGroup.ID_PROPERTY, Long.class)
      ;
      PropertyDescriptor name = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.retailgroup.RetailGroup.NAME_PROPERTY, String.class)
      ;
      PropertyDescriptor createTime = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.retailgroup.RetailGroup.CREATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor updateTime = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.retailgroup.RetailGroup.UPDATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor version = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.retailgroup.RetailGroup.VERSION_PROPERTY, Long.class)
      ;
      entityDescriptor.findProperty(com.example.retailinsightservice.retailgroup.RetailGroup.ID_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.retailgroup.RetailGroup.ID_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("sqlType", "BIGINT")

      .with("isId", "true")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.retailgroup.RetailGroup.NAME_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.retailgroup.RetailGroup.NAME_PROPERTY).with("isPassword", "false")

      .with("max", "100")

      .with("isVersion", "false")

      .with("javaType", "java.lang.String")

      .with("candidates", "Summit Retail")

      .with("sqlType", "VARCHAR(<max>)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("isString", "true")

      .with("isDate", "false")

      .with("graphqlType", "String")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.retailgroup.RetailGroup.CREATE_TIME_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.retailgroup.RetailGroup.CREATE_TIME_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("javaType", "java.time.LocalDateTime")

      .with("candidates", "createTime()")

      .with("sqlType", "TIMESTAMP")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("mssql_sqlType", "dateTime")

      .with("isDateTime", "true")

      .with("createFunction", "now")

      .with("isDate", "true")

      .with("isString", "false")

      .with("graphqlType", "LocalTime")

      .with("isTime", "true")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.retailgroup.RetailGroup.UPDATE_TIME_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.retailgroup.RetailGroup.UPDATE_TIME_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("updateFunction", "now")

      .with("javaType", "java.time.LocalDateTime")

      .with("candidates", "updateTime()")

      .with("sqlType", "TIMESTAMP")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("mssql_sqlType", "dateTime")

      .with("isDateTime", "true")

      .with("createFunction", "now")

      .with("isDate", "true")

      .with("isString", "false")

      .with("graphqlType", "LocalTime")

      .with("isTime", "true")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.retailgroup.RetailGroup.VERSION_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.retailgroup.RetailGroup.VERSION_PROPERTY).with("isPassword", "false")

      .with("isVersion", "true")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("sqlType", "BIGINT")

      .with("isId", "false")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      $factory.register(entityDescriptor);
  }
  private void registerSalesRegion() {
      FieldLayout.installGenerated(com.example.retailinsightservice.salesregion.SalesRegion.__TEAQL_FIELD_LAYOUT);
      EntityDescriptor entityDescriptor = new EntityDescriptor();
      entityDescriptor.setType(com.example.retailinsightservice.salesregion.SalesRegion.INTERNAL_TYPE);
      entityDescriptor.setTargetType(com.example.retailinsightservice.salesregion.SalesRegion.class);
      entityDescriptor.setEntitySupplier(com.example.retailinsightservice.salesregion.SalesRegion::new);
      entityDescriptor.with("name", "Sales Region")

      .with("module", "Network")

      .with("module_key", "network")
      ;

      entityDescriptor.setAuditMaskFields(java.util.List.of());
      PropertyDescriptor id = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.salesregion.SalesRegion.ID_PROPERTY, Long.class)
      ;
      PropertyDescriptor retailGroup = 
      entityDescriptor.addObjectProperty($factory, com.example.retailinsightservice.salesregion.SalesRegion.RETAIL_GROUP_PROPERTY, com.example.retailinsightservice.retailgroup.RetailGroup.INTERNAL_TYPE, com.example.retailinsightservice.retailgroup.RetailGroup.SALES_REGION_LIST_PROPERTY, com.example.retailinsightservice.retailgroup.RetailGroup.class)
      ;
      PropertyDescriptor regionCode = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.salesregion.SalesRegion.REGION_CODE_PROPERTY, String.class)
      ;
      PropertyDescriptor name = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.salesregion.SalesRegion.NAME_PROPERTY, String.class)
      ;
      PropertyDescriptor createTime = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.salesregion.SalesRegion.CREATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor updateTime = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.salesregion.SalesRegion.UPDATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor version = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.salesregion.SalesRegion.VERSION_PROPERTY, Long.class)
      ;
      entityDescriptor.findProperty(com.example.retailinsightservice.salesregion.SalesRegion.ID_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.salesregion.SalesRegion.ID_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("sqlType", "BIGINT")

      .with("isId", "true")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.salesregion.SalesRegion.RETAIL_GROUP_PROPERTY).with("required", "true");

      entityDescriptor.findProperty(com.example.retailinsightservice.salesregion.SalesRegion.REGION_CODE_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.salesregion.SalesRegion.REGION_CODE_PROPERTY).with("isPassword", "false")

      .with("max", "100")

      .with("isVersion", "false")

      .with("javaType", "java.lang.String")

      .with("sqlType", "VARCHAR(<max>)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("isString", "true")

      .with("isDate", "false")

      .with("graphqlType", "String")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.salesregion.SalesRegion.NAME_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.salesregion.SalesRegion.NAME_PROPERTY).with("isPassword", "false")

      .with("max", "100")

      .with("isVersion", "false")

      .with("javaType", "java.lang.String")

      .with("sqlType", "VARCHAR(<max>)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("isString", "true")

      .with("isDate", "false")

      .with("graphqlType", "String")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.salesregion.SalesRegion.CREATE_TIME_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.salesregion.SalesRegion.CREATE_TIME_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("javaType", "java.time.LocalDateTime")

      .with("sqlType", "TIMESTAMP")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("mssql_sqlType", "dateTime")

      .with("isDateTime", "true")

      .with("createFunction", "now")

      .with("isDate", "true")

      .with("isString", "false")

      .with("graphqlType", "LocalTime")

      .with("isTime", "true")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.salesregion.SalesRegion.UPDATE_TIME_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.salesregion.SalesRegion.UPDATE_TIME_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("updateFunction", "now")

      .with("javaType", "java.time.LocalDateTime")

      .with("sqlType", "TIMESTAMP")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("mssql_sqlType", "dateTime")

      .with("isDateTime", "true")

      .with("createFunction", "now")

      .with("isDate", "true")

      .with("isString", "false")

      .with("graphqlType", "LocalTime")

      .with("isTime", "true")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.salesregion.SalesRegion.VERSION_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.salesregion.SalesRegion.VERSION_PROPERTY).with("isPassword", "false")

      .with("isVersion", "true")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("sqlType", "BIGINT")

      .with("isId", "false")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      $factory.register(entityDescriptor);
  }
  private void registerRetailStore() {
      FieldLayout.installGenerated(com.example.retailinsightservice.retailstore.RetailStore.__TEAQL_FIELD_LAYOUT);
      EntityDescriptor entityDescriptor = new EntityDescriptor();
      entityDescriptor.setType(com.example.retailinsightservice.retailstore.RetailStore.INTERNAL_TYPE);
      entityDescriptor.setTargetType(com.example.retailinsightservice.retailstore.RetailStore.class);
      entityDescriptor.setEntitySupplier(com.example.retailinsightservice.retailstore.RetailStore::new);
      entityDescriptor.with("name", "Retail Store")

      .with("module", "Network")

      .with("module_key", "network")
      ;

      entityDescriptor.setAuditMaskFields(java.util.List.of());
      PropertyDescriptor id = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.retailstore.RetailStore.ID_PROPERTY, Long.class)
      ;
      PropertyDescriptor salesRegion = 
      entityDescriptor.addObjectProperty($factory, com.example.retailinsightservice.retailstore.RetailStore.SALES_REGION_PROPERTY, com.example.retailinsightservice.salesregion.SalesRegion.INTERNAL_TYPE, com.example.retailinsightservice.salesregion.SalesRegion.RETAIL_STORE_LIST_PROPERTY, com.example.retailinsightservice.salesregion.SalesRegion.class)
      ;
      PropertyDescriptor storeCode = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.retailstore.RetailStore.STORE_CODE_PROPERTY, String.class)
      ;
      PropertyDescriptor name = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.retailstore.RetailStore.NAME_PROPERTY, String.class)
      ;
      PropertyDescriptor floorSqm = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.retailstore.RetailStore.FLOOR_SQM_PROPERTY, Integer.class)
      ;
      PropertyDescriptor createTime = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.retailstore.RetailStore.CREATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor updateTime = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.retailstore.RetailStore.UPDATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor version = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.retailstore.RetailStore.VERSION_PROPERTY, Long.class)
      ;
      entityDescriptor.findProperty(com.example.retailinsightservice.retailstore.RetailStore.ID_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.retailstore.RetailStore.ID_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("sqlType", "BIGINT")

      .with("isId", "true")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.retailstore.RetailStore.SALES_REGION_PROPERTY).with("required", "true");

      entityDescriptor.findProperty(com.example.retailinsightservice.retailstore.RetailStore.STORE_CODE_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.retailstore.RetailStore.STORE_CODE_PROPERTY).with("isPassword", "false")

      .with("max", "100")

      .with("isVersion", "false")

      .with("javaType", "java.lang.String")

      .with("sqlType", "VARCHAR(<max>)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("isString", "true")

      .with("isDate", "false")

      .with("graphqlType", "String")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.retailstore.RetailStore.NAME_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.retailstore.RetailStore.NAME_PROPERTY).with("isPassword", "false")

      .with("max", "100")

      .with("isVersion", "false")

      .with("javaType", "java.lang.String")

      .with("sqlType", "VARCHAR(<max>)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("isString", "true")

      .with("isDate", "false")

      .with("graphqlType", "String")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.retailstore.RetailStore.FLOOR_SQM_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.retailstore.RetailStore.FLOOR_SQM_PROPERTY).with("isPassword", "false")

      .with("db2_sqlType", "decimal(19,7)")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(19,7)")

      .with("javaType", "java.lang.Integer")

      .with("sqlType", "INTEGER")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "true")

      .with("isInt", "true")

      .with("isString", "false")

      .with("isDate", "false")

      .with("graphqlType", "Int")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.retailstore.RetailStore.CREATE_TIME_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.retailstore.RetailStore.CREATE_TIME_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("javaType", "java.time.LocalDateTime")

      .with("sqlType", "TIMESTAMP")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("mssql_sqlType", "dateTime")

      .with("isDateTime", "true")

      .with("createFunction", "now")

      .with("isDate", "true")

      .with("isString", "false")

      .with("graphqlType", "LocalTime")

      .with("isTime", "true")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.retailstore.RetailStore.UPDATE_TIME_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.retailstore.RetailStore.UPDATE_TIME_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("updateFunction", "now")

      .with("javaType", "java.time.LocalDateTime")

      .with("sqlType", "TIMESTAMP")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("mssql_sqlType", "dateTime")

      .with("isDateTime", "true")

      .with("createFunction", "now")

      .with("isDate", "true")

      .with("isString", "false")

      .with("graphqlType", "LocalTime")

      .with("isTime", "true")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.retailstore.RetailStore.VERSION_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.retailstore.RetailStore.VERSION_PROPERTY).with("isPassword", "false")

      .with("isVersion", "true")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("sqlType", "BIGINT")

      .with("isId", "false")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      $factory.register(entityDescriptor);
  }
  private void registerMemberAccount() {
      FieldLayout.installGenerated(com.example.retailinsightservice.memberaccount.MemberAccount.__TEAQL_FIELD_LAYOUT);
      EntityDescriptor entityDescriptor = new EntityDescriptor();
      entityDescriptor.setType(com.example.retailinsightservice.memberaccount.MemberAccount.INTERNAL_TYPE);
      entityDescriptor.setTargetType(com.example.retailinsightservice.memberaccount.MemberAccount.class);
      entityDescriptor.setEntitySupplier(com.example.retailinsightservice.memberaccount.MemberAccount::new);
      entityDescriptor.with("name", "Member Account")

      .with("module", "Network")

      .with("module_key", "network")

      .with("audit_mask_fields", "member_code")
      ;

      entityDescriptor.setAuditMaskFields(java.util.List.of(com.example.retailinsightservice.memberaccount.MemberAccount.MEMBER_CODE_PROPERTY));
      PropertyDescriptor id = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.memberaccount.MemberAccount.ID_PROPERTY, Long.class)
      ;
      PropertyDescriptor retailGroup = 
      entityDescriptor.addObjectProperty($factory, com.example.retailinsightservice.memberaccount.MemberAccount.RETAIL_GROUP_PROPERTY, com.example.retailinsightservice.retailgroup.RetailGroup.INTERNAL_TYPE, com.example.retailinsightservice.retailgroup.RetailGroup.MEMBER_ACCOUNT_LIST_PROPERTY, com.example.retailinsightservice.retailgroup.RetailGroup.class)
      ;
      PropertyDescriptor memberCode = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.memberaccount.MemberAccount.MEMBER_CODE_PROPERTY, String.class)
      ;
      PropertyDescriptor createTime = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.memberaccount.MemberAccount.CREATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor updateTime = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.memberaccount.MemberAccount.UPDATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor version = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.memberaccount.MemberAccount.VERSION_PROPERTY, Long.class)
      ;
      entityDescriptor.findProperty(com.example.retailinsightservice.memberaccount.MemberAccount.ID_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.memberaccount.MemberAccount.ID_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("sqlType", "BIGINT")

      .with("isId", "true")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.memberaccount.MemberAccount.RETAIL_GROUP_PROPERTY).with("required", "true");

      entityDescriptor.findProperty(com.example.retailinsightservice.memberaccount.MemberAccount.MEMBER_CODE_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.memberaccount.MemberAccount.MEMBER_CODE_PROPERTY).with("isPassword", "false")

      .with("max", "100")

      .with("isVersion", "false")

      .with("javaType", "java.lang.String")

      .with("sqlType", "VARCHAR(<max>)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("isString", "true")

      .with("isDate", "false")

      .with("graphqlType", "String")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.memberaccount.MemberAccount.CREATE_TIME_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.memberaccount.MemberAccount.CREATE_TIME_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("javaType", "java.time.LocalDateTime")

      .with("sqlType", "TIMESTAMP")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("mssql_sqlType", "dateTime")

      .with("isDateTime", "true")

      .with("createFunction", "now")

      .with("isDate", "true")

      .with("isString", "false")

      .with("graphqlType", "LocalTime")

      .with("isTime", "true")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.memberaccount.MemberAccount.UPDATE_TIME_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.memberaccount.MemberAccount.UPDATE_TIME_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("updateFunction", "now")

      .with("javaType", "java.time.LocalDateTime")

      .with("sqlType", "TIMESTAMP")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("mssql_sqlType", "dateTime")

      .with("isDateTime", "true")

      .with("createFunction", "now")

      .with("isDate", "true")

      .with("isString", "false")

      .with("graphqlType", "LocalTime")

      .with("isTime", "true")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.memberaccount.MemberAccount.VERSION_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.memberaccount.MemberAccount.VERSION_PROPERTY).with("isPassword", "false")

      .with("isVersion", "true")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("sqlType", "BIGINT")

      .with("isId", "false")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      $factory.register(entityDescriptor);
  }
  private void registerProductCategory() {
      FieldLayout.installGenerated(com.example.retailinsightservice.productcategory.ProductCategory.__TEAQL_FIELD_LAYOUT);
      EntityDescriptor entityDescriptor = new EntityDescriptor();
      entityDescriptor.setType(com.example.retailinsightservice.productcategory.ProductCategory.INTERNAL_TYPE);
      entityDescriptor.setTargetType(com.example.retailinsightservice.productcategory.ProductCategory.class);
      entityDescriptor.setEntitySupplier(com.example.retailinsightservice.productcategory.ProductCategory::new);
      entityDescriptor.with("name", "Product Category")

      .with("module", "Catalog")

      .with("module_key", "catalog")
      ;

      entityDescriptor.setAuditMaskFields(java.util.List.of());
      PropertyDescriptor id = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.productcategory.ProductCategory.ID_PROPERTY, Long.class)
      ;
      PropertyDescriptor retailGroup = 
      entityDescriptor.addObjectProperty($factory, com.example.retailinsightservice.productcategory.ProductCategory.RETAIL_GROUP_PROPERTY, com.example.retailinsightservice.retailgroup.RetailGroup.INTERNAL_TYPE, com.example.retailinsightservice.retailgroup.RetailGroup.PRODUCT_CATEGORY_LIST_PROPERTY, com.example.retailinsightservice.retailgroup.RetailGroup.class)
      ;
      PropertyDescriptor name = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.productcategory.ProductCategory.NAME_PROPERTY, String.class)
      ;
      PropertyDescriptor categoryCode = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.productcategory.ProductCategory.CATEGORY_CODE_PROPERTY, String.class)
      ;
      PropertyDescriptor createTime = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.productcategory.ProductCategory.CREATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor updateTime = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.productcategory.ProductCategory.UPDATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor version = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.productcategory.ProductCategory.VERSION_PROPERTY, Long.class)
      ;
      entityDescriptor.findProperty(com.example.retailinsightservice.productcategory.ProductCategory.ID_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.productcategory.ProductCategory.ID_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("sqlType", "BIGINT")

      .with("isId", "true")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.productcategory.ProductCategory.RETAIL_GROUP_PROPERTY).with("required", "true");

      entityDescriptor.findProperty(com.example.retailinsightservice.productcategory.ProductCategory.NAME_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.productcategory.ProductCategory.NAME_PROPERTY).with("isPassword", "false")

      .with("max", "100")

      .with("isVersion", "false")

      .with("javaType", "java.lang.String")

      .with("sqlType", "VARCHAR(<max>)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("isString", "true")

      .with("isDate", "false")

      .with("graphqlType", "String")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.productcategory.ProductCategory.CATEGORY_CODE_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.productcategory.ProductCategory.CATEGORY_CODE_PROPERTY).with("isPassword", "false")

      .with("max", "100")

      .with("isVersion", "false")

      .with("javaType", "java.lang.String")

      .with("sqlType", "VARCHAR(<max>)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("isString", "true")

      .with("isDate", "false")

      .with("graphqlType", "String")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.productcategory.ProductCategory.CREATE_TIME_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.productcategory.ProductCategory.CREATE_TIME_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("javaType", "java.time.LocalDateTime")

      .with("sqlType", "TIMESTAMP")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("mssql_sqlType", "dateTime")

      .with("isDateTime", "true")

      .with("createFunction", "now")

      .with("isDate", "true")

      .with("isString", "false")

      .with("graphqlType", "LocalTime")

      .with("isTime", "true")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.productcategory.ProductCategory.UPDATE_TIME_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.productcategory.ProductCategory.UPDATE_TIME_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("updateFunction", "now")

      .with("javaType", "java.time.LocalDateTime")

      .with("sqlType", "TIMESTAMP")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("mssql_sqlType", "dateTime")

      .with("isDateTime", "true")

      .with("createFunction", "now")

      .with("isDate", "true")

      .with("isString", "false")

      .with("graphqlType", "LocalTime")

      .with("isTime", "true")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.productcategory.ProductCategory.VERSION_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.productcategory.ProductCategory.VERSION_PROPERTY).with("isPassword", "false")

      .with("isVersion", "true")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("sqlType", "BIGINT")

      .with("isId", "false")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      $factory.register(entityDescriptor);
  }
  private void registerStockItem() {
      FieldLayout.installGenerated(com.example.retailinsightservice.stockitem.StockItem.__TEAQL_FIELD_LAYOUT);
      EntityDescriptor entityDescriptor = new EntityDescriptor();
      entityDescriptor.setType(com.example.retailinsightservice.stockitem.StockItem.INTERNAL_TYPE);
      entityDescriptor.setTargetType(com.example.retailinsightservice.stockitem.StockItem.class);
      entityDescriptor.setEntitySupplier(com.example.retailinsightservice.stockitem.StockItem::new);
      entityDescriptor.with("name", "Stock Item")

      .with("module", "Catalog")

      .with("module_key", "catalog")
      ;

      entityDescriptor.setAuditMaskFields(java.util.List.of());
      PropertyDescriptor id = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.stockitem.StockItem.ID_PROPERTY, Long.class)
      ;
      PropertyDescriptor productCategory = 
      entityDescriptor.addObjectProperty($factory, com.example.retailinsightservice.stockitem.StockItem.PRODUCT_CATEGORY_PROPERTY, com.example.retailinsightservice.productcategory.ProductCategory.INTERNAL_TYPE, com.example.retailinsightservice.productcategory.ProductCategory.STOCK_ITEM_LIST_PROPERTY, com.example.retailinsightservice.productcategory.ProductCategory.class)
      ;
      PropertyDescriptor skuCode = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.stockitem.StockItem.SKU_CODE_PROPERTY, String.class)
      ;
      PropertyDescriptor name = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.stockitem.StockItem.NAME_PROPERTY, String.class)
      ;
      PropertyDescriptor createTime = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.stockitem.StockItem.CREATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor updateTime = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.stockitem.StockItem.UPDATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor version = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.stockitem.StockItem.VERSION_PROPERTY, Long.class)
      ;
      entityDescriptor.findProperty(com.example.retailinsightservice.stockitem.StockItem.ID_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.stockitem.StockItem.ID_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("sqlType", "BIGINT")

      .with("isId", "true")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.stockitem.StockItem.PRODUCT_CATEGORY_PROPERTY).with("required", "true");

      entityDescriptor.findProperty(com.example.retailinsightservice.stockitem.StockItem.SKU_CODE_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.stockitem.StockItem.SKU_CODE_PROPERTY).with("isPassword", "false")

      .with("max", "100")

      .with("isVersion", "false")

      .with("javaType", "java.lang.String")

      .with("sqlType", "VARCHAR(<max>)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("isString", "true")

      .with("isDate", "false")

      .with("graphqlType", "String")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.stockitem.StockItem.NAME_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.stockitem.StockItem.NAME_PROPERTY).with("isPassword", "false")

      .with("max", "100")

      .with("isVersion", "false")

      .with("javaType", "java.lang.String")

      .with("sqlType", "VARCHAR(<max>)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("isString", "true")

      .with("isDate", "false")

      .with("graphqlType", "String")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.stockitem.StockItem.CREATE_TIME_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.stockitem.StockItem.CREATE_TIME_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("javaType", "java.time.LocalDateTime")

      .with("sqlType", "TIMESTAMP")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("mssql_sqlType", "dateTime")

      .with("isDateTime", "true")

      .with("createFunction", "now")

      .with("isDate", "true")

      .with("isString", "false")

      .with("graphqlType", "LocalTime")

      .with("isTime", "true")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.stockitem.StockItem.UPDATE_TIME_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.stockitem.StockItem.UPDATE_TIME_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("updateFunction", "now")

      .with("javaType", "java.time.LocalDateTime")

      .with("sqlType", "TIMESTAMP")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("mssql_sqlType", "dateTime")

      .with("isDateTime", "true")

      .with("createFunction", "now")

      .with("isDate", "true")

      .with("isString", "false")

      .with("graphqlType", "LocalTime")

      .with("isTime", "true")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.stockitem.StockItem.VERSION_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.stockitem.StockItem.VERSION_PROPERTY).with("isPassword", "false")

      .with("isVersion", "true")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("sqlType", "BIGINT")

      .with("isId", "false")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      $factory.register(entityDescriptor);
  }
  private void registerSalesChannel() {
      FieldLayout.installGenerated(com.example.retailinsightservice.saleschannel.SalesChannel.__TEAQL_FIELD_LAYOUT);
      EntityDescriptor entityDescriptor = new EntityDescriptor();
      entityDescriptor.setType(com.example.retailinsightservice.saleschannel.SalesChannel.INTERNAL_TYPE);
      entityDescriptor.setTargetType(com.example.retailinsightservice.saleschannel.SalesChannel.class);
      entityDescriptor.setEntitySupplier(com.example.retailinsightservice.saleschannel.SalesChannel::new);
      entityDescriptor.with("name", "Sales Channel")

      .with("module", "Sales")

      .with("module_key", "sales")

      .with("constant", "true")

      .with("identifier", "code")
      ;

      entityDescriptor.setAuditMaskFields(java.util.List.of());
      PropertyDescriptor retailGroup = 
      entityDescriptor.addObjectProperty($factory, com.example.retailinsightservice.saleschannel.SalesChannel.RETAIL_GROUP_PROPERTY, com.example.retailinsightservice.retailgroup.RetailGroup.INTERNAL_TYPE, com.example.retailinsightservice.retailgroup.RetailGroup.SALES_CHANNEL_LIST_PROPERTY, com.example.retailinsightservice.retailgroup.RetailGroup.class)
      ;
      PropertyDescriptor id = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.saleschannel.SalesChannel.ID_PROPERTY, Long.class)
      ;
      PropertyDescriptor name = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.saleschannel.SalesChannel.NAME_PROPERTY, String.class)
      ;
      PropertyDescriptor code = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.saleschannel.SalesChannel.CODE_PROPERTY, String.class)
      ;
      PropertyDescriptor color = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.saleschannel.SalesChannel.COLOR_PROPERTY, String.class)
      ;
      PropertyDescriptor displayOrder = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.saleschannel.SalesChannel.DISPLAY_ORDER_PROPERTY, BigDecimal.class)
      ;
      PropertyDescriptor progress = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.saleschannel.SalesChannel.PROGRESS_PROPERTY, BigDecimal.class)
      ;
      PropertyDescriptor version = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.saleschannel.SalesChannel.VERSION_PROPERTY, Long.class)
      ;
      entityDescriptor.findProperty(com.example.retailinsightservice.saleschannel.SalesChannel.RETAIL_GROUP_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.saleschannel.SalesChannel.RETAIL_GROUP_PROPERTY).with("candidates", "retail_group()")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.saleschannel.SalesChannel.ID_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.saleschannel.SalesChannel.ID_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("candidates", "1001,1002")

      .with("sqlType", "BIGINT")

      .with("isId", "true")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.saleschannel.SalesChannel.NAME_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.saleschannel.SalesChannel.NAME_PROPERTY).with("isPassword", "false")

      .with("max", "100")

      .with("isVersion", "false")

      .with("javaType", "java.lang.String")

      .with("candidates", "Online,Counter")

      .with("sqlType", "VARCHAR(<max>)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("isString", "true")

      .with("isDate", "false")

      .with("graphqlType", "String")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.saleschannel.SalesChannel.CODE_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.saleschannel.SalesChannel.CODE_PROPERTY).with("identifier", "true")

      .with("isPassword", "false")

      .with("max", "100")

      .with("isVersion", "false")

      .with("javaType", "java.lang.String")

      .with("candidates", "ONLINE,COUNTER")

      .with("sqlType", "VARCHAR(<max>)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("isString", "true")

      .with("isDate", "false")

      .with("graphqlType", "String")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.saleschannel.SalesChannel.COLOR_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.saleschannel.SalesChannel.COLOR_PROPERTY).with("isPassword", "false")

      .with("max", "100")

      .with("isVersion", "false")

      .with("javaType", "java.lang.String")

      .with("candidates", "#156A78,#B75F28")

      .with("sqlType", "VARCHAR(<max>)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("isString", "true")

      .with("isDate", "false")

      .with("graphqlType", "String")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.saleschannel.SalesChannel.DISPLAY_ORDER_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.saleschannel.SalesChannel.DISPLAY_ORDER_PROPERTY).with("isPassword", "false")

      .with("db2_sqlType", "decimal(19,7)")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(19,7)")

      .with("javaType", "java.math.BigDecimal")

      .with("candidates", "1,2")

      .with("sqlType", "NUMERIC(19,7)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "true")

      .with("isString", "false")

      .with("isDate", "false")

      .with("graphqlType", "BigDecimal")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.saleschannel.SalesChannel.PROGRESS_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.saleschannel.SalesChannel.PROGRESS_PROPERTY).with("isPassword", "false")

      .with("db2_sqlType", "decimal(19,7)")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(19,7)")

      .with("javaType", "java.math.BigDecimal")

      .with("candidates", "0,0")

      .with("sqlType", "NUMERIC(19,7)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "true")

      .with("isString", "false")

      .with("isDate", "false")

      .with("graphqlType", "BigDecimal")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.saleschannel.SalesChannel.VERSION_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.saleschannel.SalesChannel.VERSION_PROPERTY).with("isPassword", "false")

      .with("isVersion", "true")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("sqlType", "BIGINT")

      .with("isId", "false")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      $factory.register(entityDescriptor);
  }
  private void registerOrderStatus() {
      FieldLayout.installGenerated(com.example.retailinsightservice.orderstatus.OrderStatus.__TEAQL_FIELD_LAYOUT);
      EntityDescriptor entityDescriptor = new EntityDescriptor();
      entityDescriptor.setType(com.example.retailinsightservice.orderstatus.OrderStatus.INTERNAL_TYPE);
      entityDescriptor.setTargetType(com.example.retailinsightservice.orderstatus.OrderStatus.class);
      entityDescriptor.setEntitySupplier(com.example.retailinsightservice.orderstatus.OrderStatus::new);
      entityDescriptor.with("name", "Order Status")

      .with("module", "Sales")

      .with("module_key", "sales")

      .with("constant", "true")

      .with("identifier", "code")
      ;

      entityDescriptor.setAuditMaskFields(java.util.List.of());
      PropertyDescriptor retailGroup = 
      entityDescriptor.addObjectProperty($factory, com.example.retailinsightservice.orderstatus.OrderStatus.RETAIL_GROUP_PROPERTY, com.example.retailinsightservice.retailgroup.RetailGroup.INTERNAL_TYPE, com.example.retailinsightservice.retailgroup.RetailGroup.ORDER_STATUS_LIST_PROPERTY, com.example.retailinsightservice.retailgroup.RetailGroup.class)
      ;
      PropertyDescriptor id = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.orderstatus.OrderStatus.ID_PROPERTY, Long.class)
      ;
      PropertyDescriptor name = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.orderstatus.OrderStatus.NAME_PROPERTY, String.class)
      ;
      PropertyDescriptor code = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.orderstatus.OrderStatus.CODE_PROPERTY, String.class)
      ;
      PropertyDescriptor color = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.orderstatus.OrderStatus.COLOR_PROPERTY, String.class)
      ;
      PropertyDescriptor displayOrder = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.orderstatus.OrderStatus.DISPLAY_ORDER_PROPERTY, BigDecimal.class)
      ;
      PropertyDescriptor progress = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.orderstatus.OrderStatus.PROGRESS_PROPERTY, BigDecimal.class)
      ;
      PropertyDescriptor version = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.orderstatus.OrderStatus.VERSION_PROPERTY, Long.class)
      ;
      entityDescriptor.findProperty(com.example.retailinsightservice.orderstatus.OrderStatus.RETAIL_GROUP_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.orderstatus.OrderStatus.RETAIL_GROUP_PROPERTY).with("candidates", "retail_group()")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.orderstatus.OrderStatus.ID_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.orderstatus.OrderStatus.ID_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("candidates", "1001,1002,1003,1004")

      .with("sqlType", "BIGINT")

      .with("isId", "true")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.orderstatus.OrderStatus.NAME_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.orderstatus.OrderStatus.NAME_PROPERTY).with("isPassword", "false")

      .with("max", "100")

      .with("isVersion", "false")

      .with("javaType", "java.lang.String")

      .with("candidates", "Draft,Confirmed,Paid,Cancelled")

      .with("sqlType", "VARCHAR(<max>)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("isString", "true")

      .with("isDate", "false")

      .with("graphqlType", "String")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.orderstatus.OrderStatus.CODE_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.orderstatus.OrderStatus.CODE_PROPERTY).with("identifier", "true")

      .with("isPassword", "false")

      .with("max", "100")

      .with("isVersion", "false")

      .with("javaType", "java.lang.String")

      .with("candidates", "DRAFT,CONFIRMED,PAID,CANCELLED")

      .with("sqlType", "VARCHAR(<max>)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("isString", "true")

      .with("isDate", "false")

      .with("graphqlType", "String")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.orderstatus.OrderStatus.COLOR_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.orderstatus.OrderStatus.COLOR_PROPERTY).with("isPassword", "false")

      .with("max", "100")

      .with("isVersion", "false")

      .with("javaType", "java.lang.String")

      .with("candidates", "#687386,#415DC5,#11744E,#A04B36")

      .with("sqlType", "VARCHAR(<max>)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("isString", "true")

      .with("isDate", "false")

      .with("graphqlType", "String")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.orderstatus.OrderStatus.DISPLAY_ORDER_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.orderstatus.OrderStatus.DISPLAY_ORDER_PROPERTY).with("isPassword", "false")

      .with("db2_sqlType", "decimal(19,7)")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(19,7)")

      .with("javaType", "java.math.BigDecimal")

      .with("candidates", "1,2,3,4")

      .with("sqlType", "NUMERIC(19,7)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "true")

      .with("isString", "false")

      .with("isDate", "false")

      .with("graphqlType", "BigDecimal")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.orderstatus.OrderStatus.PROGRESS_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.orderstatus.OrderStatus.PROGRESS_PROPERTY).with("isPassword", "false")

      .with("db2_sqlType", "decimal(19,7)")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(19,7)")

      .with("javaType", "java.math.BigDecimal")

      .with("candidates", "0,50,100,0")

      .with("sqlType", "NUMERIC(19,7)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "true")

      .with("isString", "false")

      .with("isDate", "false")

      .with("graphqlType", "BigDecimal")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.orderstatus.OrderStatus.VERSION_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.orderstatus.OrderStatus.VERSION_PROPERTY).with("isPassword", "false")

      .with("isVersion", "true")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("sqlType", "BIGINT")

      .with("isId", "false")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      $factory.register(entityDescriptor);
  }
  private void registerSalesOrder() {
      FieldLayout.installGenerated(com.example.retailinsightservice.salesorder.SalesOrder.__TEAQL_FIELD_LAYOUT);
      EntityDescriptor entityDescriptor = new EntityDescriptor();
      entityDescriptor.setType(com.example.retailinsightservice.salesorder.SalesOrder.INTERNAL_TYPE);
      entityDescriptor.setTargetType(com.example.retailinsightservice.salesorder.SalesOrder.class);
      entityDescriptor.setEntitySupplier(com.example.retailinsightservice.salesorder.SalesOrder::new);
      entityDescriptor.with("name", "Sales Order")

      .with("module", "Sales")

      .with("module_key", "sales")
      ;

      entityDescriptor.setAuditMaskFields(java.util.List.of());
      PropertyDescriptor id = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.salesorder.SalesOrder.ID_PROPERTY, Long.class)
      ;
      PropertyDescriptor retailStore = 
      entityDescriptor.addObjectProperty($factory, com.example.retailinsightservice.salesorder.SalesOrder.RETAIL_STORE_PROPERTY, com.example.retailinsightservice.retailstore.RetailStore.INTERNAL_TYPE, com.example.retailinsightservice.retailstore.RetailStore.SALES_ORDER_LIST_PROPERTY, com.example.retailinsightservice.retailstore.RetailStore.class)
      ;
      PropertyDescriptor memberAccount = 
      entityDescriptor.addObjectProperty($factory, com.example.retailinsightservice.salesorder.SalesOrder.MEMBER_ACCOUNT_PROPERTY, com.example.retailinsightservice.memberaccount.MemberAccount.INTERNAL_TYPE, com.example.retailinsightservice.memberaccount.MemberAccount.SALES_ORDER_LIST_PROPERTY, com.example.retailinsightservice.memberaccount.MemberAccount.class)
      ;
      PropertyDescriptor salesChannel = 
      entityDescriptor.addObjectProperty($factory, com.example.retailinsightservice.salesorder.SalesOrder.SALES_CHANNEL_PROPERTY, com.example.retailinsightservice.saleschannel.SalesChannel.INTERNAL_TYPE, com.example.retailinsightservice.saleschannel.SalesChannel.SALES_ORDER_LIST_PROPERTY, com.example.retailinsightservice.saleschannel.SalesChannel.class)
      ;
      PropertyDescriptor orderStatus = 
      entityDescriptor.addObjectProperty($factory, com.example.retailinsightservice.salesorder.SalesOrder.ORDER_STATUS_PROPERTY, com.example.retailinsightservice.orderstatus.OrderStatus.INTERNAL_TYPE, com.example.retailinsightservice.orderstatus.OrderStatus.SALES_ORDER_LIST_PROPERTY, com.example.retailinsightservice.orderstatus.OrderStatus.class)
      ;
      PropertyDescriptor orderNumber = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.salesorder.SalesOrder.ORDER_NUMBER_PROPERTY, String.class)
      ;
      PropertyDescriptor businessDate = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.salesorder.SalesOrder.BUSINESS_DATE_PROPERTY, LocalDate.class)
      ;
      PropertyDescriptor currencyCode = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.salesorder.SalesOrder.CURRENCY_CODE_PROPERTY, String.class)
      ;
      PropertyDescriptor totalMinor = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.salesorder.SalesOrder.TOTAL_MINOR_PROPERTY, Integer.class)
      ;
      PropertyDescriptor costMinor = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.salesorder.SalesOrder.COST_MINOR_PROPERTY, Integer.class)
      ;
      PropertyDescriptor createTime = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.salesorder.SalesOrder.CREATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor updateTime = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.salesorder.SalesOrder.UPDATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor version = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.salesorder.SalesOrder.VERSION_PROPERTY, Long.class)
      ;
      entityDescriptor.findProperty(com.example.retailinsightservice.salesorder.SalesOrder.ID_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.salesorder.SalesOrder.ID_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("sqlType", "BIGINT")

      .with("isId", "true")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.salesorder.SalesOrder.RETAIL_STORE_PROPERTY).with("required", "true");

      entityDescriptor.findProperty(com.example.retailinsightservice.salesorder.SalesOrder.MEMBER_ACCOUNT_PROPERTY).with("required", "true");

      entityDescriptor.findProperty(com.example.retailinsightservice.salesorder.SalesOrder.SALES_CHANNEL_PROPERTY).with("required", "true");

      entityDescriptor.findProperty(com.example.retailinsightservice.salesorder.SalesOrder.ORDER_STATUS_PROPERTY).with("required", "true");

      entityDescriptor.findProperty(com.example.retailinsightservice.salesorder.SalesOrder.ORDER_NUMBER_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.salesorder.SalesOrder.ORDER_NUMBER_PROPERTY).with("isPassword", "false")

      .with("max", "100")

      .with("isVersion", "false")

      .with("javaType", "java.lang.String")

      .with("sqlType", "VARCHAR(<max>)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("isString", "true")

      .with("isDate", "false")

      .with("graphqlType", "String")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.salesorder.SalesOrder.BUSINESS_DATE_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.salesorder.SalesOrder.BUSINESS_DATE_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("javaType", "java.time.LocalDate")

      .with("sqlType", "DATE")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("isDate", "true")

      .with("isString", "false")

      .with("graphqlType", "Date")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.salesorder.SalesOrder.CURRENCY_CODE_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.salesorder.SalesOrder.CURRENCY_CODE_PROPERTY).with("isPassword", "false")

      .with("max", "100")

      .with("isVersion", "false")

      .with("javaType", "java.lang.String")

      .with("sqlType", "VARCHAR(<max>)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("isString", "true")

      .with("isDate", "false")

      .with("graphqlType", "String")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.salesorder.SalesOrder.TOTAL_MINOR_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.salesorder.SalesOrder.TOTAL_MINOR_PROPERTY).with("isPassword", "false")

      .with("db2_sqlType", "decimal(19,7)")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(19,7)")

      .with("javaType", "java.lang.Integer")

      .with("sqlType", "INTEGER")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "true")

      .with("isInt", "true")

      .with("isString", "false")

      .with("isDate", "false")

      .with("graphqlType", "Int")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.salesorder.SalesOrder.COST_MINOR_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.salesorder.SalesOrder.COST_MINOR_PROPERTY).with("isPassword", "false")

      .with("db2_sqlType", "decimal(19,7)")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(19,7)")

      .with("javaType", "java.lang.Integer")

      .with("sqlType", "INTEGER")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "true")

      .with("isInt", "true")

      .with("isString", "false")

      .with("isDate", "false")

      .with("graphqlType", "Int")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.salesorder.SalesOrder.CREATE_TIME_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.salesorder.SalesOrder.CREATE_TIME_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("javaType", "java.time.LocalDateTime")

      .with("sqlType", "TIMESTAMP")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("mssql_sqlType", "dateTime")

      .with("isDateTime", "true")

      .with("createFunction", "now")

      .with("isDate", "true")

      .with("isString", "false")

      .with("graphqlType", "LocalTime")

      .with("isTime", "true")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.salesorder.SalesOrder.UPDATE_TIME_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.salesorder.SalesOrder.UPDATE_TIME_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("updateFunction", "now")

      .with("javaType", "java.time.LocalDateTime")

      .with("sqlType", "TIMESTAMP")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("mssql_sqlType", "dateTime")

      .with("isDateTime", "true")

      .with("createFunction", "now")

      .with("isDate", "true")

      .with("isString", "false")

      .with("graphqlType", "LocalTime")

      .with("isTime", "true")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.salesorder.SalesOrder.VERSION_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.salesorder.SalesOrder.VERSION_PROPERTY).with("isPassword", "false")

      .with("isVersion", "true")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("sqlType", "BIGINT")

      .with("isId", "false")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      $factory.register(entityDescriptor);
  }
  private void registerSalesLine() {
      FieldLayout.installGenerated(com.example.retailinsightservice.salesline.SalesLine.__TEAQL_FIELD_LAYOUT);
      EntityDescriptor entityDescriptor = new EntityDescriptor();
      entityDescriptor.setType(com.example.retailinsightservice.salesline.SalesLine.INTERNAL_TYPE);
      entityDescriptor.setTargetType(com.example.retailinsightservice.salesline.SalesLine.class);
      entityDescriptor.setEntitySupplier(com.example.retailinsightservice.salesline.SalesLine::new);
      entityDescriptor.with("name", "Sales Line")

      .with("module", "Sales")

      .with("module_key", "sales")
      ;

      entityDescriptor.setAuditMaskFields(java.util.List.of());
      PropertyDescriptor id = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.salesline.SalesLine.ID_PROPERTY, Long.class)
      ;
      PropertyDescriptor salesOrder = 
      entityDescriptor.addObjectProperty($factory, com.example.retailinsightservice.salesline.SalesLine.SALES_ORDER_PROPERTY, com.example.retailinsightservice.salesorder.SalesOrder.INTERNAL_TYPE, com.example.retailinsightservice.salesorder.SalesOrder.SALES_LINE_LIST_PROPERTY, com.example.retailinsightservice.salesorder.SalesOrder.class)
      ;
      PropertyDescriptor stockItem = 
      entityDescriptor.addObjectProperty($factory, com.example.retailinsightservice.salesline.SalesLine.STOCK_ITEM_PROPERTY, com.example.retailinsightservice.stockitem.StockItem.INTERNAL_TYPE, com.example.retailinsightservice.stockitem.StockItem.SALES_LINE_LIST_PROPERTY, com.example.retailinsightservice.stockitem.StockItem.class)
      ;
      PropertyDescriptor quantity = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.salesline.SalesLine.QUANTITY_PROPERTY, Integer.class)
      ;
      PropertyDescriptor unitPriceMinor = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.salesline.SalesLine.UNIT_PRICE_MINOR_PROPERTY, Integer.class)
      ;
      PropertyDescriptor discountMinor = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.salesline.SalesLine.DISCOUNT_MINOR_PROPERTY, Integer.class)
      ;
      PropertyDescriptor lineAmountMinor = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.salesline.SalesLine.LINE_AMOUNT_MINOR_PROPERTY, Integer.class)
      ;
      PropertyDescriptor unitCostMinor = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.salesline.SalesLine.UNIT_COST_MINOR_PROPERTY, Integer.class)
      ;
      PropertyDescriptor createTime = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.salesline.SalesLine.CREATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor updateTime = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.salesline.SalesLine.UPDATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor version = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.salesline.SalesLine.VERSION_PROPERTY, Long.class)
      ;
      entityDescriptor.findProperty(com.example.retailinsightservice.salesline.SalesLine.ID_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.salesline.SalesLine.ID_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("sqlType", "BIGINT")

      .with("isId", "true")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.salesline.SalesLine.SALES_ORDER_PROPERTY).with("required", "true");

      entityDescriptor.findProperty(com.example.retailinsightservice.salesline.SalesLine.STOCK_ITEM_PROPERTY).with("required", "true");

      entityDescriptor.findProperty(com.example.retailinsightservice.salesline.SalesLine.QUANTITY_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.salesline.SalesLine.QUANTITY_PROPERTY).with("isPassword", "false")

      .with("db2_sqlType", "decimal(19,7)")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(19,7)")

      .with("javaType", "java.lang.Integer")

      .with("sqlType", "INTEGER")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "true")

      .with("isInt", "true")

      .with("isString", "false")

      .with("isDate", "false")

      .with("graphqlType", "Int")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.salesline.SalesLine.UNIT_PRICE_MINOR_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.salesline.SalesLine.UNIT_PRICE_MINOR_PROPERTY).with("isPassword", "false")

      .with("db2_sqlType", "decimal(19,7)")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(19,7)")

      .with("javaType", "java.lang.Integer")

      .with("sqlType", "INTEGER")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "true")

      .with("isInt", "true")

      .with("isString", "false")

      .with("isDate", "false")

      .with("graphqlType", "Int")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.salesline.SalesLine.DISCOUNT_MINOR_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.salesline.SalesLine.DISCOUNT_MINOR_PROPERTY).with("isPassword", "false")

      .with("db2_sqlType", "decimal(19,7)")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(19,7)")

      .with("javaType", "java.lang.Integer")

      .with("sqlType", "INTEGER")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "true")

      .with("isInt", "true")

      .with("isString", "false")

      .with("isDate", "false")

      .with("graphqlType", "Int")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.salesline.SalesLine.LINE_AMOUNT_MINOR_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.salesline.SalesLine.LINE_AMOUNT_MINOR_PROPERTY).with("isPassword", "false")

      .with("db2_sqlType", "decimal(19,7)")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(19,7)")

      .with("javaType", "java.lang.Integer")

      .with("sqlType", "INTEGER")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "true")

      .with("isInt", "true")

      .with("isString", "false")

      .with("isDate", "false")

      .with("graphqlType", "Int")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.salesline.SalesLine.UNIT_COST_MINOR_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.salesline.SalesLine.UNIT_COST_MINOR_PROPERTY).with("isPassword", "false")

      .with("db2_sqlType", "decimal(19,7)")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(19,7)")

      .with("javaType", "java.lang.Integer")

      .with("sqlType", "INTEGER")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "true")

      .with("isInt", "true")

      .with("isString", "false")

      .with("isDate", "false")

      .with("graphqlType", "Int")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.salesline.SalesLine.CREATE_TIME_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.salesline.SalesLine.CREATE_TIME_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("javaType", "java.time.LocalDateTime")

      .with("sqlType", "TIMESTAMP")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("mssql_sqlType", "dateTime")

      .with("isDateTime", "true")

      .with("createFunction", "now")

      .with("isDate", "true")

      .with("isString", "false")

      .with("graphqlType", "LocalTime")

      .with("isTime", "true")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.salesline.SalesLine.UPDATE_TIME_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.salesline.SalesLine.UPDATE_TIME_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("updateFunction", "now")

      .with("javaType", "java.time.LocalDateTime")

      .with("sqlType", "TIMESTAMP")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("mssql_sqlType", "dateTime")

      .with("isDateTime", "true")

      .with("createFunction", "now")

      .with("isDate", "true")

      .with("isString", "false")

      .with("graphqlType", "LocalTime")

      .with("isTime", "true")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.salesline.SalesLine.VERSION_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.salesline.SalesLine.VERSION_PROPERTY).with("isPassword", "false")

      .with("isVersion", "true")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("sqlType", "BIGINT")

      .with("isId", "false")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      $factory.register(entityDescriptor);
  }
  private void registerRefundStatus() {
      FieldLayout.installGenerated(com.example.retailinsightservice.refundstatus.RefundStatus.__TEAQL_FIELD_LAYOUT);
      EntityDescriptor entityDescriptor = new EntityDescriptor();
      entityDescriptor.setType(com.example.retailinsightservice.refundstatus.RefundStatus.INTERNAL_TYPE);
      entityDescriptor.setTargetType(com.example.retailinsightservice.refundstatus.RefundStatus.class);
      entityDescriptor.setEntitySupplier(com.example.retailinsightservice.refundstatus.RefundStatus::new);
      entityDescriptor.with("name", "Refund Status")

      .with("module", "Returns")

      .with("module_key", "returns")

      .with("constant", "true")

      .with("identifier", "code")
      ;

      entityDescriptor.setAuditMaskFields(java.util.List.of());
      PropertyDescriptor retailGroup = 
      entityDescriptor.addObjectProperty($factory, com.example.retailinsightservice.refundstatus.RefundStatus.RETAIL_GROUP_PROPERTY, com.example.retailinsightservice.retailgroup.RetailGroup.INTERNAL_TYPE, com.example.retailinsightservice.retailgroup.RetailGroup.REFUND_STATUS_LIST_PROPERTY, com.example.retailinsightservice.retailgroup.RetailGroup.class)
      ;
      PropertyDescriptor id = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.refundstatus.RefundStatus.ID_PROPERTY, Long.class)
      ;
      PropertyDescriptor name = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.refundstatus.RefundStatus.NAME_PROPERTY, String.class)
      ;
      PropertyDescriptor code = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.refundstatus.RefundStatus.CODE_PROPERTY, String.class)
      ;
      PropertyDescriptor color = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.refundstatus.RefundStatus.COLOR_PROPERTY, String.class)
      ;
      PropertyDescriptor displayOrder = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.refundstatus.RefundStatus.DISPLAY_ORDER_PROPERTY, BigDecimal.class)
      ;
      PropertyDescriptor progress = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.refundstatus.RefundStatus.PROGRESS_PROPERTY, BigDecimal.class)
      ;
      PropertyDescriptor version = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.refundstatus.RefundStatus.VERSION_PROPERTY, Long.class)
      ;
      entityDescriptor.findProperty(com.example.retailinsightservice.refundstatus.RefundStatus.RETAIL_GROUP_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.refundstatus.RefundStatus.RETAIL_GROUP_PROPERTY).with("candidates", "retail_group()")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.refundstatus.RefundStatus.ID_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.refundstatus.RefundStatus.ID_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("candidates", "1001,1002,1003")

      .with("sqlType", "BIGINT")

      .with("isId", "true")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.refundstatus.RefundStatus.NAME_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.refundstatus.RefundStatus.NAME_PROPERTY).with("isPassword", "false")

      .with("max", "100")

      .with("isVersion", "false")

      .with("javaType", "java.lang.String")

      .with("candidates", "Requested,Settled,Rejected")

      .with("sqlType", "VARCHAR(<max>)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("isString", "true")

      .with("isDate", "false")

      .with("graphqlType", "String")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.refundstatus.RefundStatus.CODE_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.refundstatus.RefundStatus.CODE_PROPERTY).with("identifier", "true")

      .with("isPassword", "false")

      .with("max", "100")

      .with("isVersion", "false")

      .with("javaType", "java.lang.String")

      .with("candidates", "REQUESTED,SETTLED,REJECTED")

      .with("sqlType", "VARCHAR(<max>)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("isString", "true")

      .with("isDate", "false")

      .with("graphqlType", "String")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.refundstatus.RefundStatus.COLOR_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.refundstatus.RefundStatus.COLOR_PROPERTY).with("isPassword", "false")

      .with("max", "100")

      .with("isVersion", "false")

      .with("javaType", "java.lang.String")

      .with("candidates", "#687386,#11744E,#A04B36")

      .with("sqlType", "VARCHAR(<max>)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("isString", "true")

      .with("isDate", "false")

      .with("graphqlType", "String")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.refundstatus.RefundStatus.DISPLAY_ORDER_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.refundstatus.RefundStatus.DISPLAY_ORDER_PROPERTY).with("isPassword", "false")

      .with("db2_sqlType", "decimal(19,7)")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(19,7)")

      .with("javaType", "java.math.BigDecimal")

      .with("candidates", "1,2,3")

      .with("sqlType", "NUMERIC(19,7)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "true")

      .with("isString", "false")

      .with("isDate", "false")

      .with("graphqlType", "BigDecimal")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.refundstatus.RefundStatus.PROGRESS_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.refundstatus.RefundStatus.PROGRESS_PROPERTY).with("isPassword", "false")

      .with("db2_sqlType", "decimal(19,7)")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(19,7)")

      .with("javaType", "java.math.BigDecimal")

      .with("candidates", "0,100,0")

      .with("sqlType", "NUMERIC(19,7)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "true")

      .with("isString", "false")

      .with("isDate", "false")

      .with("graphqlType", "BigDecimal")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.refundstatus.RefundStatus.VERSION_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.refundstatus.RefundStatus.VERSION_PROPERTY).with("isPassword", "false")

      .with("isVersion", "true")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("sqlType", "BIGINT")

      .with("isId", "false")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      $factory.register(entityDescriptor);
  }
  private void registerReturnCredit() {
      FieldLayout.installGenerated(com.example.retailinsightservice.returncredit.ReturnCredit.__TEAQL_FIELD_LAYOUT);
      EntityDescriptor entityDescriptor = new EntityDescriptor();
      entityDescriptor.setType(com.example.retailinsightservice.returncredit.ReturnCredit.INTERNAL_TYPE);
      entityDescriptor.setTargetType(com.example.retailinsightservice.returncredit.ReturnCredit.class);
      entityDescriptor.setEntitySupplier(com.example.retailinsightservice.returncredit.ReturnCredit::new);
      entityDescriptor.with("name", "Return Credit")

      .with("module", "Returns")

      .with("module_key", "returns")
      ;

      entityDescriptor.setAuditMaskFields(java.util.List.of());
      PropertyDescriptor id = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.returncredit.ReturnCredit.ID_PROPERTY, Long.class)
      ;
      PropertyDescriptor salesLine = 
      entityDescriptor.addObjectProperty($factory, com.example.retailinsightservice.returncredit.ReturnCredit.SALES_LINE_PROPERTY, com.example.retailinsightservice.salesline.SalesLine.INTERNAL_TYPE, com.example.retailinsightservice.salesline.SalesLine.RETURN_CREDIT_LIST_PROPERTY, com.example.retailinsightservice.salesline.SalesLine.class)
      ;
      PropertyDescriptor refundStatus = 
      entityDescriptor.addObjectProperty($factory, com.example.retailinsightservice.returncredit.ReturnCredit.REFUND_STATUS_PROPERTY, com.example.retailinsightservice.refundstatus.RefundStatus.INTERNAL_TYPE, com.example.retailinsightservice.refundstatus.RefundStatus.RETURN_CREDIT_LIST_PROPERTY, com.example.retailinsightservice.refundstatus.RefundStatus.class)
      ;
      PropertyDescriptor creditNumber = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.returncredit.ReturnCredit.CREDIT_NUMBER_PROPERTY, String.class)
      ;
      PropertyDescriptor creditDate = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.returncredit.ReturnCredit.CREDIT_DATE_PROPERTY, LocalDate.class)
      ;
      PropertyDescriptor returnedUnits = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.returncredit.ReturnCredit.RETURNED_UNITS_PROPERTY, Integer.class)
      ;
      PropertyDescriptor refundMinor = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.returncredit.ReturnCredit.REFUND_MINOR_PROPERTY, Integer.class)
      ;
      PropertyDescriptor recoveredCostMinor = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.returncredit.ReturnCredit.RECOVERED_COST_MINOR_PROPERTY, Integer.class)
      ;
      PropertyDescriptor createTime = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.returncredit.ReturnCredit.CREATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor updateTime = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.returncredit.ReturnCredit.UPDATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor version = 
      entityDescriptor.addSimpleProperty(com.example.retailinsightservice.returncredit.ReturnCredit.VERSION_PROPERTY, Long.class)
      ;
      entityDescriptor.findProperty(com.example.retailinsightservice.returncredit.ReturnCredit.ID_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.returncredit.ReturnCredit.ID_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("sqlType", "BIGINT")

      .with("isId", "true")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.returncredit.ReturnCredit.SALES_LINE_PROPERTY).with("required", "true");

      entityDescriptor.findProperty(com.example.retailinsightservice.returncredit.ReturnCredit.REFUND_STATUS_PROPERTY).with("required", "true");

      entityDescriptor.findProperty(com.example.retailinsightservice.returncredit.ReturnCredit.CREDIT_NUMBER_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.returncredit.ReturnCredit.CREDIT_NUMBER_PROPERTY).with("isPassword", "false")

      .with("max", "100")

      .with("isVersion", "false")

      .with("javaType", "java.lang.String")

      .with("sqlType", "VARCHAR(<max>)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("isString", "true")

      .with("isDate", "false")

      .with("graphqlType", "String")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.returncredit.ReturnCredit.CREDIT_DATE_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.returncredit.ReturnCredit.CREDIT_DATE_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("javaType", "java.time.LocalDate")

      .with("sqlType", "DATE")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("isDate", "true")

      .with("isString", "false")

      .with("graphqlType", "Date")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.returncredit.ReturnCredit.RETURNED_UNITS_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.returncredit.ReturnCredit.RETURNED_UNITS_PROPERTY).with("isPassword", "false")

      .with("db2_sqlType", "decimal(19,7)")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(19,7)")

      .with("javaType", "java.lang.Integer")

      .with("sqlType", "INTEGER")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "true")

      .with("isInt", "true")

      .with("isString", "false")

      .with("isDate", "false")

      .with("graphqlType", "Int")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.returncredit.ReturnCredit.REFUND_MINOR_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.returncredit.ReturnCredit.REFUND_MINOR_PROPERTY).with("isPassword", "false")

      .with("db2_sqlType", "decimal(19,7)")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(19,7)")

      .with("javaType", "java.lang.Integer")

      .with("sqlType", "INTEGER")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "true")

      .with("isInt", "true")

      .with("isString", "false")

      .with("isDate", "false")

      .with("graphqlType", "Int")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.returncredit.ReturnCredit.RECOVERED_COST_MINOR_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.returncredit.ReturnCredit.RECOVERED_COST_MINOR_PROPERTY).with("isPassword", "false")

      .with("db2_sqlType", "decimal(19,7)")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(19,7)")

      .with("javaType", "java.lang.Integer")

      .with("sqlType", "INTEGER")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "true")

      .with("isInt", "true")

      .with("isString", "false")

      .with("isDate", "false")

      .with("graphqlType", "Int")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.returncredit.ReturnCredit.CREATE_TIME_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.returncredit.ReturnCredit.CREATE_TIME_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("javaType", "java.time.LocalDateTime")

      .with("sqlType", "TIMESTAMP")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("mssql_sqlType", "dateTime")

      .with("isDateTime", "true")

      .with("createFunction", "now")

      .with("isDate", "true")

      .with("isString", "false")

      .with("graphqlType", "LocalTime")

      .with("isTime", "true")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.returncredit.ReturnCredit.UPDATE_TIME_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.returncredit.ReturnCredit.UPDATE_TIME_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("updateFunction", "now")

      .with("javaType", "java.time.LocalDateTime")

      .with("sqlType", "TIMESTAMP")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("mssql_sqlType", "dateTime")

      .with("isDateTime", "true")

      .with("createFunction", "now")

      .with("isDate", "true")

      .with("isString", "false")

      .with("graphqlType", "LocalTime")

      .with("isTime", "true")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.example.retailinsightservice.returncredit.ReturnCredit.VERSION_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.example.retailinsightservice.returncredit.ReturnCredit.VERSION_PROPERTY).with("isPassword", "false")

      .with("isVersion", "true")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("sqlType", "BIGINT")

      .with("isId", "false")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      $factory.register(entityDescriptor);
  }
}