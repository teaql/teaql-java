package com.example.retailinsightservice;

import com.example.retailinsightservice.retailstore.RetailStore;
import io.teaql.core.SmartList;
import io.teaql.core.UserContext;

import java.time.YearMonth;

/** One store query, four independent order breakdowns. Amounts are in minor units. */
public final class NestedStoreDashboard {
    private NestedStoreDashboard() {}

    public static SmartList<RetailStore> load(UserContext context, YearMonth month, String currency) {
        var orders = Q.salesOrdersWithMinimalFields()
                .withBusinessDateGreaterThanOrEqualTo(month.atDay(1))
                .withBusinessDateBefore(month.plusMonths(1).atDay(1))
                .withCurrencyCodeIs(currency)
                .countDistinctIdAs("orders").sumTotalMinorAs("amount").limit(100);

        var byStatus = orders.copy()
                .comment("Include every order status, even drafts");
        byStatus.rollUpToOrderStatus().groupByCodeAs("status").limit(100).comment("Use the status code for each group");

        var paid = orders.copy().withOrderStatusIsPaid();
        var byChannel = paid.copy()
                .comment("Split paid orders by sales channel");
        byChannel.rollUpToSalesChannel().groupByCodeAs("channel").limit(100).comment("Use the channel code for each group");

        var byMember = paid.copy()
                .comment("Split paid orders by member");
        byMember.rollUpToMemberAccount().groupByMemberCodeAs("member").limit(100).comment("Use the member code for each group");

        var byDay = paid.copy().groupByBusinessDateAs("day")
                .comment("Split paid orders by business date");

        return Q.retailStoresWithMinimalFields().selectStoreCode()
                .statsFromSalesOrdersAs("byStatus", byStatus)
                .statsFromSalesOrdersAs("byChannel", byChannel)
                .statsFromSalesOrdersAs("byMember", byMember)
                .statsFromSalesOrdersAs("byDay", byDay)
                .orderByStoreCodeAscending().limit(100)
                .comment("Load stores with four separate order summaries")
                .purpose("Compare sales activity and paid sales without loading order lists")
                .executeForList(context);
    }
}
