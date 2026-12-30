
package com.example.retailinsightservice.memberaccount;

import com.example.retailinsightservice.retailgroup.RetailGroup;
import com.example.retailinsightservice.retailgroup.RetailGroupExpression;
import com.example.retailinsightservice.salesorder.SalesOrder;
import com.example.retailinsightservice.salesorder.SalesOrderListExpression;
import io.teaql.core.UserContext;
import io.teaql.core.value.BaseEntityExpression;
import io.teaql.core.value.Expression;
import io.teaql.core.value.ExpressionAdaptor;
import java.time.LocalDateTime;
import java.util.function.Function;

public class MemberAccountExpression<T, E, U extends MemberAccount> extends ExpressionAdaptor<T, E, U> implements BaseEntityExpression<T, U> {
    public MemberAccountExpression(Expression<T, U> expression){
        super(expression);
    }

    public MemberAccountExpression(Expression<T, E> expression, Function<E, U> function){
        super(expression, function);
    }

     public MemberAccountExpression<T, U, U> save(UserContext userContext){
        return new MemberAccountExpression(this, $it -> ((MemberAccount)$it).auditAs("Saved by Expression").save(userContext));
     }

     public MemberAccountExpression<T, U, U> save(String intent, UserContext userContext){
        return new MemberAccountExpression(this, $it -> ((MemberAccount)$it).auditAs(intent).save(userContext));
     }

     public boolean isNull() {
        return resolve() == null;
     }


    public RetailGroupExpression<T, U, RetailGroup> getRetailGroup(){
       return new RetailGroupExpression(loaded("retail_group", "getRetailGroup", MemberAccount::getRetailGroup));
    }

    public MemberAccountExpression<T, U, U> updateRetailGroup(RetailGroup retailGroup){
       return new MemberAccountExpression(this, $it ->  ((MemberAccount)$it).updateRetailGroup(retailGroup));
    }

    public Expression<T, String> getMemberCode(){
       return loaded("member_code", "getMemberCode", MemberAccount::getMemberCode);
    }
    public MemberAccountExpression<T, U, U> updateMemberCode(String memberCode){
       return new MemberAccountExpression(this, $it ->  ((MemberAccount)$it).updateMemberCode(memberCode));
    }

    public Expression<T, LocalDateTime> getCreateTime(){
       return loaded("create_time", "getCreateTime", MemberAccount::getCreateTime);
    }
    public MemberAccountExpression<T, U, U> updateCreateTime(LocalDateTime createTime){
       return new MemberAccountExpression(this, $it ->  ((MemberAccount)$it).updateCreateTime(createTime));
    }

    public Expression<T, LocalDateTime> getUpdateTime(){
       return loaded("update_time", "getUpdateTime", MemberAccount::getUpdateTime);
    }
    public MemberAccountExpression<T, U, U> updateUpdateTime(LocalDateTime updateTime){
       return new MemberAccountExpression(this, $it ->  ((MemberAccount)$it).updateUpdateTime(updateTime));
    }

    public SalesOrderListExpression<T, U, SalesOrder> getSalesOrderList(){
        return new SalesOrderListExpression(loaded("sales_order_list", "getSalesOrderList", MemberAccount::getSalesOrderList));
    }
    public MemberAccountExpression<T, U, U> addSalesOrder(SalesOrder salesOrder){
       return new MemberAccountExpression(this, $it ->  ((MemberAccount)$it).addSalesOrder(salesOrder));
    }
}