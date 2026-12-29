package io.teaql.core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import io.teaql.core.utils.ArrayUtil;
import io.teaql.core.utils.ObjectUtil;
import io.teaql.core.meta.EntityMetaFactory;
import io.teaql.data.dynamic.DynamicFieldSelection;
import io.teaql.core.criteria.AND;
import io.teaql.core.criteria.Between;
import io.teaql.core.criteria.EQ;
import io.teaql.core.criteria.OneOperatorCriteria;
import io.teaql.core.criteria.Operator;
import io.teaql.core.criteria.TwoOperatorCriteria;
import io.teaql.core.criteria.VersionSearchCriteria;
import io.teaql.core.meta.EntityDescriptor;
import io.teaql.core.meta.PropertyDescriptor;
import io.teaql.core.meta.Relation;

public abstract class BaseRequest<T extends Entity> implements SearchRequest<T> {

    public static final String REFINEMENTS = "refinements";

    protected String comment;
    protected String purpose;
    protected Map<String, QueryOperation> queryOperations = new HashMap<>();
    protected transient Map<String, QueryOperation> rollUpOperations = new HashMap<>();
    protected QueryOperation pageCountOperation;
    @Override public Map<String, QueryOperation> queryOperations() { return Map.copyOf(queryOperations); }
    @Override public QueryOperation rollUpOperation(String relation) { return rollUpOperations.get(relation); }
    @Override public QueryOperation pageCountOperation() { return pageCountOperation; }
    @FrameworkInternal("Generator supplies the exact native count method and alias")
    @com.fasterxml.jackson.annotation.JsonIgnore
    public void setPageCountOperation(QueryOperation operation) { pageCountOperation = operation; }
    protected DynamicPropertyMetadata dynamicPropertyMetadata;

    @Override public DynamicPropertyMetadata getDynamicPropertyMetadata() { return dynamicPropertyMetadata; }
    public void setDynamicPropertyMetadata(DynamicPropertyMetadata metadata) { dynamicPropertyMetadata = metadata; }

    // select properties
    protected List<SimpleNamedExpression> projections = new ArrayList<>();

    // simple dynamic properties
    protected List<SimpleNamedExpression> simpleDynamicProperties = new ArrayList<>();

    // search conditions
    protected SearchCriteria searchCriteria;

    // Statistical result conditions are not predicates on the source rows.
    protected SearchCriteria having;

    // order by
    protected OrderBys orderBys = new OrderBys();

    // paging
    protected Slice slice = new Slice();
    protected int hardLimit = DEFAULT_HARD_LIMIT;

    protected ContinuousPageFetchOptions continuousPageFetchOptions;
    protected IdSetPaginationOptions idSetPaginationOptions;
    protected Integer topNProbeParentThreshold;

    // enhance relations
    protected Map<String, SearchRequest> enhanceRelations = new HashMap<>();

    // dynamic attributes(aggregate properties)
    protected List<SimpleAggregation> dynamicAggregateAttributes = new ArrayList<>();

    // enhance lists and partition by parent
    protected String partitionProperty;

    // basic return type
    protected Class<? extends T> returnType;
    private final Supplier<? extends T> entityFactory;
    private EntityMetaFactory boundMetadata;

    // aggregations
    protected Aggregations aggregations = new Aggregations();
    protected Map<String, SearchRequest> propagateAggregations = new HashMap<>();

    // group by, with aggregations
    protected Map<String, SearchRequest> propagateDimensions = new HashMap<>();

    protected Map<String, SearchRequest> enhanceChildren = new HashMap<>();

    protected boolean cacheAggregation;

    protected long aggregateCacheTime;

    protected boolean propagateAggregationCache;

    protected Map<String, Object> extensions = new HashMap<>();

    protected String searchForText;

    protected List<FacetRequest> facetRequests = new ArrayList<>();

    protected DynamicFieldSelection dynamicFieldSelection;

    public BaseRequest(Class<T> pReturnType) {
        this(pReturnType, null);
    }

    public BaseRequest(Class<T> pReturnType, Supplier<? extends T> entityFactory) {
        returnType = pReturnType;
        this.entityFactory = entityFactory;
    }

    /** An independent typed query graph; building or copying never accesses Context. */
    @SuppressWarnings("unchecked")
    public BaseRequest<T> copy() {
        return (BaseRequest<T>) new QueryRequestGraphCopy(QueryRequestGraphCopy.Mode.EXPLICIT).request(this, 0);
    }

    /** Generated requests override this factory without reflection. Null means no native factory. */
    @FrameworkInternal("Type-preserving allocation for an explicit query graph copy")
    protected BaseRequest<T> internalCopyTarget() {
        return null;
    }

    private static BaseRequest<?> copyAggregateTemplate(SearchRequest<?> template) {
        return new QueryRequestGraphCopy(QueryRequestGraphCopy.Mode.AGGREGATE_TEMPLATE).request(template, 0);
    }

    @FrameworkInternal("Isolate generated aggregate requests before applying invocation-specific policies")
    public static BaseRequest<?> internalAggregateCopy(SearchRequest<?> template, QueryRequestScope scope) {
        return new QueryRequestGraphCopy(QueryRequestGraphCopy.Mode.AGGREGATE_TEMPLATE).forPolicy(template, scope);
    }

    public String getSearchForText() {
        return searchForText;
    }

    public void setSearchForText(String searchForText) {
        this.searchForText = searchForText;
    }

    protected void setReturnType(Class<? extends T> pReturnType) {
        returnType = pReturnType;
    }

    @Override
    public Class<? extends T> returnType() {
        return returnType;
    }

    @Override
    public T internalNewEntity() {
        if (entityFactory == null) {
            throw new TeaQLRuntimeException(
                    "Generated request does not provide an entity factory for " + getTypeName());
        }
        return entityFactory.get();
    }

    /**
     * Binds framework-owned model inspection to one runtime metadata snapshot.
     * Application query execution normally receives this boundary through a
     * context-aware adapter such as JSON dynamic search.
     */
    public BaseRequest<T> bindMetadata(EntityMetaFactory metadata) {
        this.boundMetadata = Objects.requireNonNull(metadata, "metadata");
        return this;
    }

    protected String prefix(String prefix, String value) {
        if (value == null || value.isEmpty()) {
            return prefix;
        }

        StringBuilder sb = new StringBuilder(prefix.length() + value.length());
        sb.append(prefix)
                .append(Character.toUpperCase(value.charAt(0)))
                .append(value, 1, value.length());

        return sb.toString();
    }

    protected String prefixSumOf(String value) {
        return prefix("sumOf", value);
    }

    protected String prefixMaxOf(String value) {
        return prefix("maxOf", value);
    }

    protected String prefixMinOf(String value) {
        return prefix("minOf", value);
    }

    protected String prefixAvgOf(String value) {
        return prefix("avarageOf", value);
    }

    // load the item self
    public BaseRequest<T> selectSelf() {
        return this;
    }

    // the item self , with one - to - one relation
    public BaseRequest<T> selectAll() {
        return this;
    }

    // the item self , with all relations
    public BaseRequest<T> selectAny() {
        return this;
    }

    public void selectProperty(String propertyName) {
        if (ObjectUtil.isEmpty(propertyName)) {
            return;
        }
        unselectProperty(propertyName);
        this.projections.add(new SimpleNamedExpression(propertyName));
    }


    public void selectProperty(String propertyName, AggrFunction aggrFunction) {
        if (ObjectUtil.isEmpty(propertyName) || ObjectUtil.isEmpty(aggrFunction)) {
            return;
        }
        unselectProperty(propertyName);
        this.projections.add(new SimpleNamedExpression(propertyName, new AggrExpression(aggrFunction, new PropertyReference(propertyName))));
    }


    public void unselectProperty(String propertyName) {
        if (ObjectUtil.isEmpty(propertyName)) {
            return;
        }
        this.projections.removeIf(p -> p.name().equals(propertyName));
        this.enhanceRelations.remove(propertyName);
    }

    public void enhanceRelation(String propertyName, SearchRequest request) {
        this.enhanceRelations.put(propertyName, request);
    }

    public void enhanceRelation(String propertyName, SearchRequest request, QueryOperation operation) {
        enhanceRelation(propertyName, request);
        queryOperations.put(propertyName, operation);
    }

    @Override
    public List<SimpleNamedExpression> getProjections() {
        return projections;
    }

    @Override
    public SearchCriteria getSearchCriteria() {
        return searchCriteria;
    }

    @Override public SearchCriteria getHaving() { return having; }

    @FrameworkInternal("Parser and derived population copies replace statistical result conditions")
    public void replaceHaving(SearchCriteria condition) { having = condition; }

    /** Append an AND condition on selected group/measure aliases. */
    public BaseRequest<T> having(SearchCriteria condition) {
        if (condition != null) having = having == null ? condition : SearchCriteria.and(having, condition);
        return this;
    }

    public BaseRequest<T> having(String alias, Operator operator, Object... values) {
        SearchCriteria condition = internalCreateSearchCriteria(alias, refineOperator(operator, values), values);
        if (condition == null) throw new TeaQLRuntimeException("unsupported HAVING operator: " + operator);
        return having(condition);
    }

    /**
     * Replaces the current criteria as one atomic parser operation. Dynamic input adapters use
     * this to roll back a partially resolved relation path when a later field segment is stale.
     */
    public void replaceSearchCriteria(SearchCriteria searchCriteria) {
        this.searchCriteria = searchCriteria;
    }

    @Override
    public OrderBys getOrderBy() {
        return orderBys;
    }

    @Override
    public Slice getSlice() {
        return slice;
    }

    public void setSlice(Slice slice) {
        this.slice = slice;
    }

    @Override
    public int hardLimit() { return hardLimit; }

    @Override
    public ContinuousPageFetchOptions continuousPageFetchOptions() {
        return continuousPageFetchOptions;
    }

    /**
     * Accepts best-effort Cursor state for continuous browsing. Data changes can
     * produce small overlaps or gaps; do not use this for business processing.
     */
    public BaseRequest<T> optimizeForContinuousPageFetch() {
        this.continuousPageFetchOptions = ContinuousPageFetchOptions.defaults();
        return this;
    }

    public BaseRequest<T> optimizeForContinuousPageFetch(String namespace, int ttlSeconds) {
        this.continuousPageFetchOptions = new ContinuousPageFetchOptions(namespace, ttlSeconds);
        return this;
    }

    @Override
    public IdSetPaginationOptions idSetPaginationOptions() { return idSetPaginationOptions; }

    public BaseRequest<T> optimizePaginationWithIdSet() {
        this.idSetPaginationOptions = IdSetPaginationOptions.defaults();
        return this;
    }

    public BaseRequest<T> optimizePaginationWithIdSet(
            String namespace, int ttlSeconds, int maxIds) {
        this.idSetPaginationOptions = new IdSetPaginationOptions(namespace, ttlSeconds, maxIds);
        return this;
    }

    @Override
    public Integer topNProbeParentThreshold() {
        return topNProbeParentThreshold;
    }

    /**
     * Overrides the provider's per-parent Top-N plan. Zero forces a window
     * query; a positive threshold permits bounded probes only for a parent set
     * no larger than the supplied value.
     */
    public BaseRequest<T> topNProbeParentThreshold(int threshold) {
        if (threshold < 0) {
            throw new IllegalArgumentException("topNProbeParentThreshold must not be negative");
        }
        this.topNProbeParentThreshold = threshold;
        return this;
    }

    @Override
    public Map<String, SearchRequest> enhanceRelations() {
        return enhanceRelations;
    }

    @Override
    public BaseRequest<T> appendSearchCriteria(SearchCriteria searchCriteria) {
        if (searchCriteria == null) {
            return this;
        }
        if (this.searchCriteria == null) {
            this.searchCriteria = searchCriteria;
        }
        else if (this.searchCriteria instanceof AND) {
            ((AND) this.searchCriteria).getExpressions().add(searchCriteria);
        }
        else {
            this.searchCriteria = SearchCriteria.and(this.searchCriteria, searchCriteria);
        }
        return this;
    }

    protected List<Expression> extractSearchCriteriaExcludeVersion(SearchRequest<T> anotherRequest) {
        AND andSearchCriteria = (AND) anotherRequest.getSearchCriteria();
        List<Expression> subExpression =
                andSearchCriteria.getExpressions().stream()
                        .filter(expression -> expression instanceof SearchCriteria)
                        .filter(expression -> !(expression instanceof VersionSearchCriteria))
                        .collect(Collectors.toList());
        return subExpression;
    }

    protected BaseRequest<T> buildRequest(Map<String, Object> map) {
        String typeName = getTypeName();
        BaseRequest newReq = new TempRequest(this.returnType, typeName);
        propagateMetadata(newReq);
        map.entrySet()
                .forEach(
                        stringObjectEntry -> {
                            if (!stringObjectEntry.getKey().contains(".")) {
                                // newReq.appendSearchCriteria(createBasicSearchCriteria())
                            }
                        });
        return newReq;
    }

    protected BaseRequest<T> internalMatchAny(SearchRequest<T> anotherRequest) {
        Objects.requireNonNull(anotherRequest, "matching request");
        if (anotherRequest.getSearchCriteria() == null) {
            return this;
        }

        if (anotherRequest.getSearchCriteria() instanceof VersionSearchCriteria) {
            return this;
        }

        if (!(anotherRequest.getSearchCriteria() instanceof AND)) {
            this.appendSearchCriteria(anotherRequest.getSearchCriteria());
            return this;
        }

        List<Expression> subExpress = extractSearchCriteriaExcludeVersion(anotherRequest);
        // collection search criteria other than version criteria
        int length = subExpress.size();
        if (length == 0) {
            return this;
        }
        SearchCriteria[] searchCriteriaArray = new SearchCriteria[length];
        for (int i = 0; i < length; i++) {
            searchCriteriaArray[i] = (SearchCriteria) subExpress.get(i);
        }
        return appendSearchCriteria(SearchCriteria.or(searchCriteriaArray));
    }

    protected BaseRequest<T> withDeletedRows() {
        removeTopVersionCriteria();
        return this;
    }

    protected BaseRequest<T> deletedRowsOnly() {
        removeTopVersionCriteria();
        appendSearchCriteria(
                createBasicSearchCriteria(BaseEntity.VERSION_PROPERTY, Operator.LESS_THAN, 0l));
        return this;
    }

    protected void removeTopVersionCriteria() {
        SearchCriteria searchCriteria = getSearchCriteria();
        if (searchCriteria == null) {
            return;
        }

        if (searchCriteria instanceof VersionSearchCriteria) {
            this.searchCriteria = null;
        }

        if (!(searchCriteria instanceof AND)) {
            return;
        }

        List<Expression> expressions = ((AND) searchCriteria).getExpressions();
        Iterator<Expression> iterator = expressions.iterator();
        while (iterator.hasNext()) {
            Expression next = iterator.next();
            if (next instanceof VersionSearchCriteria) {
                iterator.remove();
            }
        }
    }

    public BaseRequest<T> top(int topN) {
        this.slice = new Slice();
        this.slice.setSize(topN);
        return this;
    }

    public BaseRequest<T> offset(int offset, int size) {
        this.slice = new Slice();
        this.slice.setOffset(offset);
        this.slice.setSize(size);
        return this;
    }

    public void addOrderByAscending(String propertyName) {
        orderBys.addOrderBy(new OrderBy(propertyName));
    }

    public void addOrderByDescending(String propertyName) {
        orderBys.addOrderBy(new OrderBy(propertyName, "DESC"));
    }

    public void addOrderByAscendingUsingGBK(String propertyName) {
        orderBys.addOrderBy(new OrderBy(AggrFunction.GBK, propertyName, "ASC"));
    }

    public void addOrderByDescendingUsingGBK(String propertyName) {
        orderBys.addOrderBy(new OrderBy(AggrFunction.GBK, propertyName, "DESC"));
    }

    @Override
    public String getPartitionProperty() {
        return partitionProperty;
    }

    @Override
    public void setPartitionProperty(String pPartitionProperty) {
        partitionProperty = pPartitionProperty;
    }

    @Override
    public Aggregations getAggregations() {
        return aggregations;
    }

    public void setAggregations(Aggregations pAggregations) {
        aggregations = pAggregations;
    }

    public Map<String, SearchRequest> getPropagateAggregations() {
        return propagateAggregations;
    }

    public void setPropagateAggregations(Map<String, SearchRequest> pPropagateAggregations) {
        propagateAggregations = pPropagateAggregations;
    }

    public Map<String, SearchRequest> getPropagateDimensions() {
        return propagateDimensions;
    }

    public void setPropagateDimensions(Map<String, SearchRequest> pPropagateDimensions) {
        propagateDimensions = pPropagateDimensions;
    }

    @Override
    public List<SimpleNamedExpression> getSimpleDynamicProperties() {
        return simpleDynamicProperties;
    }

    public void addSimpleDynamicProperty(String name, Expression expression) {
        this.simpleDynamicProperties.add(new SimpleNamedExpression(name, expression));
    }

    public void addAggregateDynamicProperty(
            String name, SearchRequest subRequest, boolean singleValueResult) {
        if (propagateAggregationCache) {
            if (subRequest instanceof BaseRequest baseRequest) {
                baseRequest.propagateAggregationCache(this.aggregateCacheTime);
            }
        }
        this.dynamicAggregateAttributes.add(new SimpleAggregation(name, subRequest, singleValueResult));
    }

    public void addAggregateDynamicProperty(String name, SearchRequest subRequest) {
        this.addAggregateDynamicProperty(name, subRequest, false);
    }

    @FrameworkInternal("Generator passes relation metadata and native operation, not trace text")
    public void addRelationAggregate(String name, SearchRequest<?> subRequest, String partition,
            boolean singleResult, QueryOperation operation) {
        registerRelationAggregate(name, copyAggregateTemplate(subRequest), partition, singleResult, operation);
    }

    private void registerRelationAggregate(String name, BaseRequest<?> snapshot, String partition,
            boolean singleResult, QueryOperation operation) {
        snapshot.setPartitionProperty(partition);
        addAggregateDynamicProperty(name, snapshot, singleResult);
        dynamicAggregateAttributes.get(dynamicAggregateAttributes.size() - 1).setOperation(operation);
    }

    @FrameworkInternal("Relation count copies the child template before changing aggregates")
    public void addRelationCount(String name, SearchRequest<?> subRequest, String partition, QueryOperation operation) {
        var snapshot = copyAggregateTemplate(subRequest);
        snapshot.setAggregations(new Aggregations());
        snapshot.count(name);
        registerRelationAggregate(name, snapshot, partition, true, operation);
    }

    @FrameworkInternal("Scalar relation aggregates copy a child template before changing its AST")
    public void addRelationScalarAggregate(String name, SearchRequest<?> subRequest, String partition,
            String field, AggrFunction function, QueryOperation operation) {
        var snapshot = copyAggregateTemplate(subRequest);
        snapshot.setAggregations(new Aggregations());
        snapshot.addAggregate(name, field, function);
        registerRelationAggregate(name, snapshot, partition, true, operation);
    }

    public void addSingleAggregateDynamicProperty(String name, SearchRequest subRequest) {
        this.addAggregateDynamicProperty(name, subRequest, true);
    }

    /**
     * Specifies which dynamic fields should be loaded for entities returned by this query.
     * Dynamic fields are loaded in a post-load phase after the main query completes.
     */
    public BaseRequest<T> selectDynamicFieldsWith(DynamicFieldSelection selection) {
        this.dynamicFieldSelection = selection;
        return this;
    }

    @Override
    public DynamicFieldSelection getDynamicFieldSelection() {
        return dynamicFieldSelection;
    }

    public SearchCriteria createBasicSearchCriteria(
            String property, Operator operator, Object... values) {
        operator = refineOperator(operator, values);
        SearchCriteria searchCriteria = internalCreateSearchCriteria(property, operator, values);
        if (searchCriteria != null) {
            if ("version".equals(property)) {
                searchCriteria = new VersionSearchCriteria(searchCriteria);
            }
            return searchCriteria;
        }
        throw new TeaQLRuntimeException("unsupported operator:" + operator);
    }

    private SearchCriteria internalCreateSearchCriteria(
            String property, Operator operator, Object[] values) {
        if (operator == Operator.SOUNDS_LIKE) {
            return new EQ(
                    new FunctionApply(Operator.SOUNDS_LIKE, new PropertyReference(property)),
                    new FunctionApply(Operator.SOUNDS_LIKE, new Parameter(property, values, operator)));
        }
        if (operator.hasOneOperator()) {
            return new OneOperatorCriteria(operator, new PropertyReference(property));
        }
        else if (operator.hasTwoOperator()) {
            return new TwoOperatorCriteria(
                    operator, new PropertyReference(property), new Parameter(property, values, operator));
        }
        else if (operator.isBetween()) {
            if (ArrayUtil.length(values) != 2) {
                throw new TeaQLRuntimeException("Between need special lower and upper values");
            }
            return new Between(
                    new PropertyReference(property),
                    new Parameter(property, values[0], operator),
                    new Parameter(property, values[1], operator));
        }
        return null;
    }

    public Operator refineOperator(Operator pOperator, Object value) {
        int itemCount = ObjectUtil.length(Parameter.flatValues(value));
        boolean tooManyItem = itemCount > 20;
        boolean multiValue = itemCount > 1;
        switch (pOperator) {
            case EQUAL:
            case IN:
            case IN_LARGE:
                if (tooManyItem) {
                    return Operator.IN_LARGE;
                }
                else if (multiValue) {
                    return Operator.IN;
                }
                else {
                    return Operator.EQUAL;
                }
            case NOT_IN_LARGE:
            case NOT_EQUAL:
            case NOT_IN:
                if (tooManyItem) {
                    return Operator.NOT_IN_LARGE;
                }
                else if (multiValue) {
                    return Operator.NOT_IN;
                }
                else {
                    return Operator.NOT_EQUAL;
                }
        }
        return pOperator;
    }

    public void addAggregate(SimpleNamedExpression aggregate) {
        List<SimpleNamedExpression> aggregates = getAggregations().getAggregates();
        String aggregateName = aggregate.name();
        // ignore the aggregate withe if exists
        for (SimpleNamedExpression simpleNamedExpression : aggregates) {
            String name = simpleNamedExpression.name();
            if (aggregateName.equals(name)) {
                return;
            }
        }
        aggregates.add(aggregate);
    }

    public void aggregate(String property, SearchRequest subRequest) {
        this.propagateAggregations.put(property, subRequest);
    }

    public List<SimpleAggregation> getDynamicAggregateAttributes() {
        return dynamicAggregateAttributes;
    }

    public void setDynamicAggregateAttributes(List<SimpleAggregation> pDynamicAggregateAttributes) {
        dynamicAggregateAttributes = pDynamicAggregateAttributes;
    }

    public void groupBy(String propertyName) {
        groupBy(propertyName, propertyName);
    }

    public void groupBy(String retName, String propertyName) {
        groupBy(retName, propertyName, AggrFunction.SELF);
    }

    public void groupBy(String retName, String propertyName, AggrFunction function) {
        this.aggregations
                .getSimpleDimensions()
                .add(
                        new SimpleNamedExpression(
                                retName, new AggrExpression(function, new PropertyReference(propertyName))));
    }

    public void groupBy(String propertyName, SearchRequest subRequest) {
        this.aggregations
                .getComplexDimensions()
                .add(new SimpleNamedExpression(propertyName, new PropertyReference(propertyName)));
        this.propagateDimensions.put(propertyName, subRequest);
        rollUpOperations.remove(propertyName);
    }

    @FrameworkInternal("Generator supplies the exact native statistical Q method")
    public void groupBy(String propertyName, SearchRequest subRequest, QueryOperation operation) {
        groupBy(propertyName, subRequest);
        if (operation != null) rollUpOperations.put(propertyName, operation);
    }

    /** Generated navigation replaces its own binding, never an application predicate. */
    protected final void internalRollUpTo(String property, SearchRequest<?> parent) {
        internalRollUpTo(property, parent, null);
    }

    protected final void internalRollUpTo(String property, SearchRequest<?> parent, QueryOperation operation) {
        Objects.requireNonNull(property, "property"); Objects.requireNonNull(parent, "parent");
        SearchCriteria cleaned = QueryNavigation.clear(searchCriteria, property, 0);
        searchCriteria = cleaned;
        aggregations.getComplexDimensions().removeIf(dimension -> property.equals(dimension.name()));
        groupBy(property, parent, operation);
        appendSearchCriteria(new SubQuerySearchCriteria(property, parent, BaseEntity.ID_PROPERTY, true));
    }

    public void addAggregate(String retName, String propertyName, AggrFunction function) {
        addAggregate(
                new SimpleNamedExpression(
                        retName, new AggrExpression(function, new PropertyReference(propertyName))));
    }

    public BaseRequest<T> count() {
        countProperty(TeaQLConstants.ROOT_LIST_PARAMETER_NAME, BaseEntity.ID_PROPERTY);
        setPageCountOperation(QueryOperation.nativeMethod(QueryOperation.Kind.NAMED_COUNT, "count", null, null));
        return this;
    }

    public BaseRequest<T> count(String retName) {
        countProperty(retName, BaseEntity.ID_PROPERTY);
        setPageCountOperation(QueryOperation.nativeMethod(QueryOperation.Kind.NAMED_COUNT, "count", retName, null));
        return this;
    }

    /** Framework-owned count snapshot created after trusted policy enforcement. */
    public SearchRequest<?> internalCountRequest() {
        return internalCountRequest(TeaQLConstants.ROOT_LIST_PARAMETER_NAME);
    }
    public SearchRequest<?> internalCountRequest(String alias) {
        TempRequest countRequest = new TempRequest(returnType, getTypeName(), entityFactory);
        propagateMetadata(countRequest);
        countRequest.comment = comment;
        countRequest.purpose = purpose;
        countRequest.searchCriteria = searchCriteria;
        countRequest.extensions.putAll(extensions);
        countRequest.count(alias);
        return countRequest;
    }

    public void countProperty(String propertyName) {
        countProperty(propertyName, propertyName);
    }

    public void countProperty(String retName, String propertyName) {
        addAggregate(retName, propertyName, AggrFunction.COUNT);
    }

    public void countDistinctProperty(String propertyName) {
        countDistinctProperty(propertyName, propertyName);
    }

    public void countDistinctProperty(String retName, String propertyName) {
        if ("*".equals(propertyName)) {
            throw new IllegalArgumentException("COUNT DISTINCT requires a field, not all rows");
        }
        addAggregate(retName, propertyName, AggrFunction.COUNT_DISTINCT);
    }

    public void sum(String propertyName) {
        sum(propertyName, propertyName);
    }

    public void sum(String retName, String propertyName) {
        addAggregate(retName, propertyName, AggrFunction.SUM);
    }

    public void min(String propertyName) {
        min(propertyName, propertyName);
    }

    public void min(String retName, String propertyName) {
        addAggregate(retName, propertyName, AggrFunction.MIN);
    }

    public void max(String propertyName) {
        max(propertyName, propertyName);
    }

    public void max(String retName, String propertyName) {
        addAggregate(retName, propertyName, AggrFunction.MAX);
    }

    public void avg(String propertyName) {
        avg(propertyName, propertyName);
    }

    public void avg(String retName, String propertyName) {
        addAggregate(retName, propertyName, AggrFunction.AVG);
    }

    public void standardDeviation(String retName, String propertyName) {
        addAggregate(retName, propertyName, AggrFunction.STDDEV);
    }

    public void squareRootOfPopulationStandardDeviation(String retName, String propertyName) {
        addAggregate(retName, propertyName, AggrFunction.STDDEV_POP);
    }

    public void sampleVariance(String retName, String propertyName) {
        addAggregate(retName, propertyName, AggrFunction.VAR_SAMP);
    }

    public void samplePopulationVariance(String retName, String propertyName) {
        addAggregate(retName, propertyName, AggrFunction.VAR_POP);
    }

    public void standardDeviation(String propertyName) {
        standardDeviation(propertyName, propertyName);
    }

    public void squareRootOfPopulationStandardDeviation(String propertyName) {
        squareRootOfPopulationStandardDeviation(propertyName, propertyName);
    }

    public void sampleVariance(String propertyName) {
        sampleVariance(propertyName, propertyName);
    }

    public void samplePopulationVariance(String propertyName) {
        samplePopulationVariance(propertyName, propertyName);
    }

    protected BaseRequest<T> matchType(String... types) {
        appendSearchCriteria(new TypeCriteria(new Parameter("subTypes", types, Operator.IN)));
        return this;
    }

    protected BaseRequest<T> withTypeGroup() {
        this.aggregations
                .getSimpleDimensions()
                .add(new SimpleNamedExpression("_type", new PropertyReference("_child_type")));
        return this;
    }

    protected Optional<PropertyDescriptor> getProperty(String property) {
        EntityDescriptor entityDescriptor = getEntityDescriptor();
        while (entityDescriptor != null) {
            PropertyDescriptor propertyDescriptor = entityDescriptor.findProperty(property);
            if (propertyDescriptor != null) {
                return Optional.of(propertyDescriptor);
            }
            entityDescriptor = entityDescriptor.getParent();
        }
        return Optional.empty();
    }

    protected EntityDescriptor getEntityDescriptor() {
        EntityMetaFactory factory = metadataFactory();
        if (factory == null) {
            throw new TeaQLRuntimeException("No EntityMetaFactory registered");
        }
        return factory.resolveEntityDescriptor(getTypeName());
    }

    private EntityMetaFactory metadataFactory() {
        return boundMetadata != null ? boundMetadata : EntityMetaFactory.get();
    }

    protected void propagateMetadata(BaseRequest<?> request) {
        if (boundMetadata != null) {
            request.bindMetadata(boundMetadata);
        }
    }

    public boolean isOneOfSelfField(String propertyName) {
        return getProperty(propertyName).isPresent();
    }

    public void setOffset(int offset) {
        if (slice == null) {
            slice = new Slice();
        }
        slice.setOffset(offset);
    }

    public int getSize() {
        if (slice == null) {
            slice = new Slice();
        }
        return slice.getSize();
    }

    public void setSize(int size) {
        if (slice == null) {
            slice = new Slice();
        }
        slice.setSize(size);
    }

    @Override
    public Map<String, Object> getExtensions() {
        return extensions;
    }

    public void setExtensions(Map<String, Object> extensions) {
        this.extensions = extensions != null ? extensions : new HashMap<>();
    }

    public void putExtension(String key, Object value) {
        this.extensions.remove(key);
        if (value != null) {
            this.extensions.put(key, value);
        }
    }

    public void addOrderBy(String property, boolean asc) {
        if (asc) {
            addOrderByAscending(property);
        }
        else {
            addOrderByDescending(property);
        }
    }

    public boolean isDateTimeField(String fieldName) {
        PropertyDescriptor propertyDescriptor = getProperty(fieldName).get();
        return "true".equals(propertyDescriptor.getAdditionalInfo().get("isDate"));
    }

    public BaseRequest<T> unlimited() {
        this.slice = null;
        return this;
    }

    public Optional<BaseRequest> subRequestOfFieldName(String fieldName) {
        Optional<PropertyDescriptor> propertyDescriptorOp = getProperty(fieldName);
        if (propertyDescriptorOp.isEmpty()) {
            throw new IllegalArgumentException(
                    String.format(
                            "The field '%s' of request type '%s' do not exists", fieldName, this.getTypeName()));
        }
        PropertyDescriptor propertyDescriptor = propertyDescriptorOp.get();
        if (!(propertyDescriptor instanceof Relation relation)) {
            throw new IllegalArgumentException(
                    String.format(
                            "The field '%s' of request type '%s' is not a relation",
                            fieldName, this.getTypeName()));
        }
        Class returnType = propertyDescriptor.getType().javaType();
        EntityDescriptor targetDescriptor = relation.getReverseProperty() == null
                ? null
                : relation.getReverseProperty().getOwner();
        TempRequest tempRequest = targetDescriptor == null
                ? new TempRequest(returnType, returnType.getSimpleName())
                : new TempRequest(targetDescriptor);
        propagateMetadata(tempRequest);
        tempRequest.selectProperty(BaseEntity.ID_PROPERTY);
        tempRequest.selectProperty(BaseEntity.VERSION_PROPERTY);
        tempRequest.appendSearchCriteria(
                createBasicSearchCriteria(BaseEntity.VERSION_PROPERTY, Operator.GREATER_THAN, 0l));
        tempRequest.unlimited();
        if (relation.getRelationKeeper() == getEntityDescriptor()) {
            this.appendSearchCriteria(
                    new SubQuerySearchCriteria(fieldName, tempRequest, BaseEntity.ID_PROPERTY));
            return Optional.of(tempRequest);
        }

        this.appendSearchCriteria(
                new SubQuerySearchCriteria(
                        BaseEntity.ID_PROPERTY, tempRequest, relation.getReverseProperty().getName()));

        return Optional.of(tempRequest);
    }

    @Override
    public Map<String, SearchRequest> enhanceChildren() {
        return enhanceChildren;
    }

    public void enhanceSelf(BaseRequest<T> childRequest) {
        if (childRequest.getTypeName().equals(this.getTypeName())) {
            return;
        }
        enhanceChildren.put(childRequest.getTypeName(), childRequest);
    }

    @Override
    public String comment() {
        return comment;
    }

    protected BaseRequest internalComment(String comment) {
        this.comment = comment;
        return this;
    }

    @Override
    public String purpose() {
        return purpose;
    }

    protected BaseRequest internalPurpose(String purpose) {
        this.purpose = purpose;
        return this;
    }

    /**
     * Declare query purpose and build an executable query.
     * This is the terminal method of the query chain, returns ExecutableRequest.
     * Requires comment to be declared.
     *
     * Usage:
     *   Q.tasks().filterByName("xxx").comment("Load tasks").purpose("Display board").executeForList(context);
     */
    public ExecutableRequest<T> purpose(String purpose) {
        QueryIntent.of(comment, purpose);
        this.purpose = purpose;
        return new ExecutableRequest<>((SearchRequest<T>) this);
    }

    @Override
    public boolean equals(Object pO) {
        if (this == pO) return true;
        if (!(pO instanceof BaseRequest<?> that)) return false;
        return Objects.equals(getProjections(), that.getProjections())
                && Objects.equals(getSimpleDynamicProperties(), that.getSimpleDynamicProperties())
                && Objects.equals(getDynamicPropertyMetadata(), that.getDynamicPropertyMetadata())
                && Objects.equals(getSearchCriteria(), that.getSearchCriteria())
                && Objects.equals(getHaving(), that.getHaving())
                && Objects.equals(orderBys, that.orderBys)
                && Objects.equals(getSlice(), that.getSlice())
                && Objects.equals(enhanceRelations, that.enhanceRelations)
                && Objects.equals(getDynamicAggregateAttributes(), that.getDynamicAggregateAttributes())
                && Objects.equals(getPartitionProperty(), that.getPartitionProperty())
                && Objects.equals(topNProbeParentThreshold(), that.topNProbeParentThreshold())
                && Objects.equals(returnType(), that.returnType())
                && Objects.equals(getAggregations(), that.getAggregations())
                && Objects.equals(getPropagateAggregations(), that.getPropagateAggregations())
                && Objects.equals(getPropagateDimensions(), that.getPropagateDimensions())
                && Objects.equals(enhanceChildren, that.enhanceChildren)
                && Objects.equals(cacheAggregation, that.cacheAggregation)
                && Objects.equals(aggregateCacheTime, that.aggregateCacheTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                getProjections(),
                getSimpleDynamicProperties(),
                getDynamicPropertyMetadata(),
                getSearchCriteria(),
                getHaving(),
                orderBys,
                getSlice(),
                enhanceRelations,
                getDynamicAggregateAttributes(),
                getPartitionProperty(),
                topNProbeParentThreshold(),
                returnType,
                getAggregations(),
                getPropagateAggregations(),
                getPropagateDimensions(),
                enhanceChildren,
                cacheAggregation,
                aggregateCacheTime);
    }

    public BaseRequest enableAggregationCache() {
        cacheAggregation = true;
        return this;
    }

    public BaseRequest disableAggregationCache() {
        cacheAggregation = false;
        return this;
    }

    @Override
    public boolean tryCacheAggregation() {
        return cacheAggregation;
    }

    @Override
    public long getAggregateCacheTime() {
        return aggregateCacheTime;
    }

    public BaseRequest aggregateCacheTime(long aggregateCacheMillis) {
        this.aggregateCacheTime = aggregateCacheMillis;
        return this;
    }

    public BaseRequest propagateAggregationCache(long aggregateCacheMillis) {
        enableAggregationCache();
        aggregateCacheTime(aggregateCacheMillis);
        for (SimpleAggregation dynamicAggregateAttribute : this.dynamicAggregateAttributes) {
            SearchRequest aggregateRequest = dynamicAggregateAttribute.getAggregateRequest();
            if (aggregateRequest instanceof BaseRequest baseRequest) {
                baseRequest.propagateAggregationCache(aggregateCacheMillis);
            }
        }
        return this;
    }

    public BaseRequest addFacet(String facetName, String relationName, SearchRequest request, boolean includeAllFacets) {
        FacetRequest facetRequest = new FacetRequest();
        facetRequest.setFacetName(facetName);
        facetRequest.setRequest(request);
        facetRequest.setRelationName(relationName);
        facetRequest.setMergeCriteria(!includeAllFacets);
        facetRequests.add(facetRequest);
        return this;
    }

    public BaseRequest addFacet(String facetName, String relationName, SearchRequest request,
            boolean includeAllFacets, QueryOperation operation) {
        addFacet(facetName, relationName, request, includeAllFacets);
        facetRequests.get(facetRequests.size() - 1).setOperation(operation);
        return this;
    }

    @Override
    public List<FacetRequest> getFacetRequests() {
        return facetRequests;
    }

    public static class TempRequest extends BaseRequest<Entity> {
        private final String type;
        private final EntityDescriptor entityDescriptor;
        @SuppressWarnings("unchecked")
        public TempRequest(Class<? extends Entity> returnType, String typeName) {
            super((Class<Entity>) returnType);
            this.type = typeName;
            this.entityDescriptor = null;
        }
        @SuppressWarnings("unchecked")
        public TempRequest(EntityDescriptor entityDescriptor) {
            super((Class<Entity>) java.util.Objects.requireNonNull(
                    entityDescriptor, "entityDescriptor").getTargetType());
            this.type = entityDescriptor.getType();
            this.entityDescriptor = entityDescriptor;
        }
        @SuppressWarnings("unchecked")
        public TempRequest(
                Class<? extends Entity> returnType,
                String typeName,
                Supplier<? extends Entity> entityFactory) {
            super((Class<Entity>) returnType, entityFactory);
            this.type = typeName;
            this.entityDescriptor = null;
        }
        @Override
        public String getTypeName() {
            return type;
        }

        @Override protected BaseRequest<Entity> internalCopyTarget() {
            return entityDescriptor == null ? new TempRequest(returnType(), type, this::internalNewEntity)
                    : new TempRequest(entityDescriptor);
        }

        @Override
        protected EntityDescriptor getEntityDescriptor() {
            return entityDescriptor != null ? entityDescriptor : super.getEntityDescriptor();
        }
    }
}
