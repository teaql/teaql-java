package com.example.retailinsightservice;

import com.example.retailinsightservice.memberaccount.MemberAccount;
import com.example.retailinsightservice.retailgroup.RetailGroup;
import com.example.retailinsightservice.retailstore.RetailStore;
import com.example.retailinsightservice.salesregion.SalesRegion;
import io.teaql.core.UserContext;
import java.time.LocalDate;

/** Synthetic retail history for a fresh database after ensureSchema(). All amounts are minor units. */
final class RetailSeed {
    private enum Channel { ONLINE, COUNTER }
    private enum Status { DRAFT, PAID }

    private final UserContext context;

    private RetailSeed(UserContext context) { this.context = context; }

    static void seed(UserContext context) {
        var fixture = new RetailSeed(context);
        var group = fixture.retailGroup();
        var east = fixture.region(group, "EAST", "East District");
        var e1 = fixture.store(east, "E1", "Riverside", 800);
        var e2 = fixture.store(east, "E2", "City Center", 800);
        var e3 = fixture.store(east, "E3", "Harbor", 800);
        var a = fixture.member(group, "A");
        var b = fixture.member(group, "B");
        fixture.order("O1", "2026-10-02", e1, a, Channel.ONLINE, Status.PAID, "CNY", 20000);
        fixture.order("O2", "2026-10-02", e1, a, Channel.ONLINE, Status.DRAFT, "CNY", 10000);
        fixture.order("O3", "2026-10-03", e2, b, Channel.ONLINE, Status.PAID, "CNY", 30000);
        fixture.order("O4", "2026-10-04", e2, a, Channel.COUNTER, Status.PAID, "CNY", 90000);
        fixture.order("O5", "2026-11-01", e3, a, Channel.ONLINE, Status.PAID, "CNY", 777);
        fixture.order("O6", "2026-10-02", e3, b, Channel.ONLINE, Status.PAID, "USD", 888);
    }

    private RetailGroup retailGroup() {
        var roots = Q.retailGroupsWithMinimalFields().orderByIdAscending().limit(2)
                .comment("Find the retail group initialized by the schema")
                .purpose("Attach the sample network to a single retail group")
                .executeForList(context);
        RetailGroup existing = null;
        for (var root : roots) {
            if (existing != null) throw new IllegalStateException("Ambiguous retail group");
            existing = root;
        }
        if (existing != null) return existing;
        var group = Q.retailGroups().comment("Initialize the missing retail group")
                .purpose("Provide the owner of the sample network").newEntity(context);
        group.updateName("Summit Retail");
        group.auditAs("Create the sample network root").save(context);
        return group;
    }

    private SalesRegion region(RetailGroup group, String code, String name) {
        var region = Q.salesRegions().comment("Create a sales region")
                .purpose("Group stores for regional reporting").newEntity(context);
        region.updateRetailGroup(group);
        region.updateRegionCode(code);
        region.updateName(name);
        region.auditAs("Register a reporting region").save(context);
        return region;
    }

    private RetailStore store(SalesRegion region, String code, String name, int area) {
        var store = Q.retailStores().comment("Create a retail store")
                .purpose("Include every store in floor area comparisons").newEntity(context);
        store.updateSalesRegion(region);
        store.updateStoreCode(code);
        store.updateName(name);
        store.updateFloorSqm(area);
        store.auditAs("Register store floor area").save(context);
        return store;
    }

    private MemberAccount member(RetailGroup group, String code) {
        var member = Q.memberAccounts().comment("Create a synthetic member account")
                .purpose("Identify one buyer across multiple stores").newEntity(context);
        member.updateRetailGroup(group);
        member.updateMemberCode(code);
        member.auditAs("Register a sample buyer").save(context);
        return member;
    }

    private void order(String number, String day, RetailStore store, MemberAccount member,
                       Channel channel, Status status, String currency, int amount) {
        var order = Q.salesOrders().comment("Create a sales order")
                .purpose("Compare payment status and sales channels").newEntity(context);
        order.updateOrderNumber(number);
        order.updateBusinessDate(LocalDate.parse(day));
        order.updateCurrencyCode(currency);
        order.updateRetailStore(store);
        order.updateMemberAccount(member);
        switch (channel) {
            case ONLINE -> order.updateSalesChannelToOnline();
            case COUNTER -> order.updateSalesChannelToCounter();
        }
        switch (status) {
            case DRAFT -> order.updateOrderStatusToDraft();
            case PAID -> order.updateOrderStatusToPaid();
        }

        order.updateTotalMinor(amount);
        order.updateCostMinor(0);
        order.auditAs("Seed the order breakdown example").save(context);
    }
}
