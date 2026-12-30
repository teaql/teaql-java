# Case 008 · Store sales in four dimensions with Java

A store manager needs to compare the order queue with paid revenue. One
typed store query returns four independent breakdowns for October 2026.
The database computes each count and sum. The application never fetches
order lists to calculate totals.

Run from the repository root with JDK 21 and Maven.

```sh
bash examples/retail-stats-from/verify.sh
```

The Maven reactor compiles [the generated model](java-lib-core/lib) and the
local runtime. [RetailStatsFromTest](src/test/java/com/example/retailinsightservice/RetailStatsFromTest.java)
uses a fresh SQLite database, writes [six audited orders](src/test/java/com/example/retailinsightservice/RetailSeed.java)
and checks all 12 groups, including the order count and amount in each group.

## How to read the report

| Alias | Orders included | Group key |
| --- | --- | --- |
| `byStatus` | All | Order status |
| `byChannel` | Paid | Sales channel |
| `byMember` | Paid | Member account |
| `byDay` | Paid | Business date |

E1 has a 10,000-fen draft and a 20,000-fen paid order. Only the status
breakdown includes the draft. E2 has two paid orders worth 120,000 fen,
split across two channels. E3 still appears with no matching groups.
The query excludes both a November 1 order and an October USD order.

[NestedStoreDashboard.load](src/test/java/com/example/retailinsightservice/NestedStoreDashboard.java)
copies a bounded order query before applying each dimension. Three `rollUpTo…`
calls group by business codes on the related status, channel and member.
The fourth child groups by business date directly. All four children use
`countDistinctIdAs("orders")` and `sumTotalMinorAs("amount")`.

Read `storeCode` with `E.retailStore(store).getStoreCode().eval()`. The named
statistics are dynamic properties. For example, a `byStatus` row contains
`order_status.status`, `orders` and `amount`. Check `hasDynamicProperty` first.
Java omits the grouped alias when a store has no matching rows.

One parent execution can issue multiple SQL statements. A separate child
request per alias keeps the four dimensions independent. A single grouping
on all four fields would instead produce their intersections.

## Find the generated methods with Assist

Run these commands in this directory with a generator that supports the
typed Java methods. The checked-in example uses [model.xml](model.xml).

```sh
cargo teaql java-assist-query/retail_store --input model.xml
cargo teaql java-assist-query/retail_store.sales_order_list --input model.xml
cargo teaql java-assist-query/sales_order.order_status --input model.xml
cargo teaql java-assist-query/sales_order.total_minor --input model.xml
```
