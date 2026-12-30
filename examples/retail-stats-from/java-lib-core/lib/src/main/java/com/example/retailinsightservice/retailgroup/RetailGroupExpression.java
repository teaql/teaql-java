
package com.example.retailinsightservice.retailgroup;

import com.example.retailinsightservice.memberaccount.MemberAccount;
import com.example.retailinsightservice.memberaccount.MemberAccountListExpression;
import com.example.retailinsightservice.orderstatus.OrderStatus;
import com.example.retailinsightservice.orderstatus.OrderStatusListExpression;
import com.example.retailinsightservice.productcategory.ProductCategory;
import com.example.retailinsightservice.productcategory.ProductCategoryListExpression;
import com.example.retailinsightservice.refundstatus.RefundStatus;
import com.example.retailinsightservice.refundstatus.RefundStatusListExpression;
import com.example.retailinsightservice.saleschannel.SalesChannel;
import com.example.retailinsightservice.saleschannel.SalesChannelListExpression;
import com.example.retailinsightservice.salesregion.SalesRegion;
import com.example.retailinsightservice.salesregion.SalesRegionListExpression;
import io.teaql.core.UserContext;
import io.teaql.core.value.BaseEntityExpression;
import io.teaql.core.value.Expression;
import io.teaql.core.value.ExpressionAdaptor;
import java.time.LocalDateTime;
import java.util.function.Function;

public class RetailGroupExpression<T, E, U extends RetailGroup> extends ExpressionAdaptor<T, E, U> implements BaseEntityExpression<T, U> {
    public RetailGroupExpression(Expression<T, U> expression){
        super(expression);
    }

    public RetailGroupExpression(Expression<T, E> expression, Function<E, U> function){
        super(expression, function);
    }

     public RetailGroupExpression<T, U, U> save(UserContext userContext){
        return new RetailGroupExpression(this, $it -> ((RetailGroup)$it).auditAs("Saved by Expression").save(userContext));
     }

     public RetailGroupExpression<T, U, U> save(String intent, UserContext userContext){
        return new RetailGroupExpression(this, $it -> ((RetailGroup)$it).auditAs(intent).save(userContext));
     }

     public boolean isNull() {
        return resolve() == null;
     }


    public Expression<T, String> getName(){
       return loaded("name", "getName", RetailGroup::getName);
    }
    public RetailGroupExpression<T, U, U> updateName(String name){
       return new RetailGroupExpression(this, $it ->  ((RetailGroup)$it).updateName(name));
    }

    public Expression<T, LocalDateTime> getCreateTime(){
       return loaded("create_time", "getCreateTime", RetailGroup::getCreateTime);
    }
    public RetailGroupExpression<T, U, U> updateCreateTime(LocalDateTime createTime){
       return new RetailGroupExpression(this, $it ->  ((RetailGroup)$it).updateCreateTime(createTime));
    }

    public Expression<T, LocalDateTime> getUpdateTime(){
       return loaded("update_time", "getUpdateTime", RetailGroup::getUpdateTime);
    }
    public RetailGroupExpression<T, U, U> updateUpdateTime(LocalDateTime updateTime){
       return new RetailGroupExpression(this, $it ->  ((RetailGroup)$it).updateUpdateTime(updateTime));
    }

    public SalesRegionListExpression<T, U, SalesRegion> getSalesRegionList(){
        return new SalesRegionListExpression(loaded("sales_region_list", "getSalesRegionList", RetailGroup::getSalesRegionList));
    }
    public MemberAccountListExpression<T, U, MemberAccount> getMemberAccountList(){
        return new MemberAccountListExpression(loaded("member_account_list", "getMemberAccountList", RetailGroup::getMemberAccountList));
    }
    public ProductCategoryListExpression<T, U, ProductCategory> getProductCategoryList(){
        return new ProductCategoryListExpression(loaded("product_category_list", "getProductCategoryList", RetailGroup::getProductCategoryList));
    }
    public SalesChannelListExpression<T, U, SalesChannel> getSalesChannelList(){
        return new SalesChannelListExpression(loaded("sales_channel_list", "getSalesChannelList", RetailGroup::getSalesChannelList));
    }
    public OrderStatusListExpression<T, U, OrderStatus> getOrderStatusList(){
        return new OrderStatusListExpression(loaded("order_status_list", "getOrderStatusList", RetailGroup::getOrderStatusList));
    }
    public RefundStatusListExpression<T, U, RefundStatus> getRefundStatusList(){
        return new RefundStatusListExpression(loaded("refund_status_list", "getRefundStatusList", RetailGroup::getRefundStatusList));
    }
    public RetailGroupExpression<T, U, U> addSalesRegion(SalesRegion salesRegion){
       return new RetailGroupExpression(this, $it ->  ((RetailGroup)$it).addSalesRegion(salesRegion));
    }
    public RetailGroupExpression<T, U, U> addMemberAccount(MemberAccount memberAccount){
       return new RetailGroupExpression(this, $it ->  ((RetailGroup)$it).addMemberAccount(memberAccount));
    }
    public RetailGroupExpression<T, U, U> addProductCategory(ProductCategory productCategory){
       return new RetailGroupExpression(this, $it ->  ((RetailGroup)$it).addProductCategory(productCategory));
    }
    public RetailGroupExpression<T, U, U> addSalesChannel(SalesChannel salesChannel){
       return new RetailGroupExpression(this, $it ->  ((RetailGroup)$it).addSalesChannel(salesChannel));
    }
    public RetailGroupExpression<T, U, U> addOrderStatus(OrderStatus orderStatus){
       return new RetailGroupExpression(this, $it ->  ((RetailGroup)$it).addOrderStatus(orderStatus));
    }
    public RetailGroupExpression<T, U, U> addRefundStatus(RefundStatus refundStatus){
       return new RetailGroupExpression(this, $it ->  ((RetailGroup)$it).addRefundStatus(refundStatus));
    }
}