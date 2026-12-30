
package com.example.retailinsightservice.refundstatus;

import com.example.retailinsightservice.retailgroup.RetailGroup;
import com.example.retailinsightservice.returncredit.ReturnCredit;
import io.teaql.core.Audited;
import io.teaql.core.BaseEntity;
import io.teaql.core.EntityStatus;
import io.teaql.core.FieldLayout;
import io.teaql.core.FrameworkInternal;
import io.teaql.core.RemoteInput;
import io.teaql.core.SmartList;
import io.teaql.core.checker.JsonFieldNamingProfile;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * [TEAQL AI WARNING]
 * TeaQL was explicitly designed to PREVENT AI hallucinations and random guessing.
 * DO NOT GUESS METHOD NAMES!
 * The methods listed below are the ONLY valid ways to interact with this entity.
 * If you encounter compilation errors (e.g., method not found), DO NOT guess another method name.
 * Read the method signatures in this file before proceeding.
 */
public class RefundStatus extends BaseEntity implements RemoteInput {
    public static String INTERNAL_TYPE = "RefundStatus";

    // Framework metadata: complete fixed layout, independent of SQL/projection order.
    public static final String __TEAQL_FIELD_LAYOUT_REVISION = "fe8f08abb4aa6ac50f1469ee079684d1909a77a2e6cb93c24697ada658a0195b";
    public static final java.util.Map<String, Integer> __TEAQL_FIXED_FIELD_INDEXES =
        java.util.Map.ofEntries(java.util.Map.entry("retail_group", 0), java.util.Map.entry("id", 1), java.util.Map.entry("name", 2), java.util.Map.entry("code", 3), java.util.Map.entry("color", 4), java.util.Map.entry("display_order", 5), java.util.Map.entry("progress", 6), java.util.Map.entry("version", 7));
    public static final java.util.Map<String, java.util.List<String>> __TEAQL_FIXED_FIELD_MAPPINGS =
        java.util.Map.ofEntries(java.util.Map.entry("retail_group", java.util.List.of("retailGroup", "retail_group")), java.util.Map.entry("id", java.util.List.of("id", "id")), java.util.Map.entry("name", java.util.List.of("name", "name")), java.util.Map.entry("code", java.util.List.of("code", "code")), java.util.Map.entry("color", java.util.List.of("color", "color")), java.util.Map.entry("display_order", java.util.List.of("displayOrder", "display_order")), java.util.Map.entry("progress", java.util.List.of("progress", "progress")), java.util.Map.entry("version", java.util.List.of("version", "version")));
    public static final java.util.Set<String> __TEAQL_FIXED_RELATION_NAMES = java.util.Set.of(
        "return_credit_list");
    public static final FieldLayout __TEAQL_FIELD_LAYOUT =
        FieldLayout.installGenerated(FieldLayout.generated(
            RefundStatus.class, __TEAQL_FIELD_LAYOUT_REVISION,
            __TEAQL_FIXED_FIELD_INDEXES, __TEAQL_FIXED_FIELD_MAPPINGS, __TEAQL_FIXED_RELATION_NAMES,
            JsonFieldNamingProfile.fromModelValue("camelCase")));


    public static final String RETAIL_GROUP_PROPERTY = "retail_group";
    public static final String NAME_PROPERTY = "name";
    public static final String CODE_PROPERTY = "code";
    public static final String COLOR_PROPERTY = "color";
    public static final String DISPLAY_ORDER_PROPERTY = "display_order";
    public static final String PROGRESS_PROPERTY = "progress";
    public static final String RETURN_CREDIT_LIST_PROPERTY = "return_credit_list";
    private RetailGroup retailGroup;

    private String name;

    private String code;

    private String color;

    private BigDecimal displayOrder;

    private BigDecimal progress;

    private SmartList<ReturnCredit> returnCreditList;

    public RetailGroup getRetailGroup(){
        return this.retailGroup;
    }

    public String getName(){
        return this.name;
    }

    public String getCode(){
        return this.code;
    }

    public String getColor(){
        return this.color;
    }

    public BigDecimal getDisplayOrder(){
        return this.displayOrder;
    }

    public BigDecimal getProgress(){
        return this.progress;
    }

    public SmartList<ReturnCredit> getReturnCreditList(){
        return this.returnCreditList == null ? SmartList.unloaded() : this.returnCreditList;
    }
    public RefundStatus updateRetailGroup(RetailGroup retailGroup){
        if(isPropertyLoaded(RETAIL_GROUP_PROPERTY) && Objects.equals(this.retailGroup, retailGroup)){
            return this;
        }
        handleUpdate(RETAIL_GROUP_PROPERTY, getRetailGroup(), retailGroup);
        this.retailGroup = retailGroup;
        return this;
    }

    public RefundStatus updateName(String name){
        name = (name == null ? null : name.trim());
        if(isPropertyLoaded(NAME_PROPERTY) && Objects.equals(this.name, name)){
            return this;
        }
        handleUpdate(NAME_PROPERTY, getName(), name);
        this.name = name;
        return this;
    }

    public RefundStatus updateCode(String code){
        code = (code == null ? null : code.trim());
        if(isPropertyLoaded(CODE_PROPERTY) && Objects.equals(this.code, code)){
            return this;
        }
        handleUpdate(CODE_PROPERTY, getCode(), code);
        this.code = code;
        return this;
    }

    public RefundStatus updateColor(String color){
        color = (color == null ? null : color.trim());
        if(isPropertyLoaded(COLOR_PROPERTY) && Objects.equals(this.color, color)){
            return this;
        }
        handleUpdate(COLOR_PROPERTY, getColor(), color);
        this.color = color;
        return this;
    }

    public RefundStatus updateDisplayOrder(BigDecimal displayOrder){
        if(isPropertyLoaded(DISPLAY_ORDER_PROPERTY) && Objects.equals(this.displayOrder, displayOrder)){
            return this;
        }
        handleUpdate(DISPLAY_ORDER_PROPERTY, getDisplayOrder(), displayOrder);
        this.displayOrder = displayOrder;
        return this;
    }

    public RefundStatus updateProgress(BigDecimal progress){
        if(isPropertyLoaded(PROGRESS_PROPERTY) && Objects.equals(this.progress, progress)){
            return this;
        }
        handleUpdate(PROGRESS_PROPERTY, getProgress(), progress);
        this.progress = progress;
        return this;
    }

    public RefundStatus addReturnCredit(ReturnCredit returnCredit){
        if (returnCredit == null){
            return this;
        }

        if(null == this.returnCreditList){
            SmartList<ReturnCredit> teaqlUnloadedItems = SmartList.unloaded();
            this.returnCreditList = teaqlUnloadedItems.map(value -> value);
        }

        this.returnCreditList.add(returnCredit);
        returnCredit.updateProperty(ReturnCredit.REFUND_STATUS_PROPERTY, this);
        return this;
    }

    public static RefundStatus refer(Long id){
        RefundStatus refer = new RefundStatus();
        refer.__internalSet("id", id);
        refer.set$status(EntityStatus.REFER);
        return refer;
    }
    @Override
    public String typeName(){
        return INTERNAL_TYPE;
    }

    public RefundStatus comment(String comment){
        this.setComment(comment);
        return this;
    }

    @Override
    @SuppressWarnings("unchecked")
    public Audited<RefundStatus> auditAs(String action) {
        return new Audited<>(this, action);
    }

    // ===== Framework Internal: generated switch dispatch =====
    @Override
    @FrameworkInternal
    public void __internalSet(String property, Object value) {
        markPropertyLoaded(property);
        switch (property) {
            case RETAIL_GROUP_PROPERTY: this.retailGroup = (RetailGroup) value; break;

            case NAME_PROPERTY: this.name = (value == null ? null : ((String)value).trim()); break;

            case CODE_PROPERTY: this.code = (value == null ? null : ((String)value).trim()); break;

            case COLOR_PROPERTY: this.color = (value == null ? null : ((String)value).trim()); break;

            case DISPLAY_ORDER_PROPERTY: this.displayOrder = (BigDecimal) value; break;

            case PROGRESS_PROPERTY: this.progress = (BigDecimal) value; break;

            case "return_credit_list": this.returnCreditList = (SmartList<ReturnCredit>) value; break;
            default: super.__internalSet(property, value);
        }
    }

    @Override
    @FrameworkInternal
    public Object __internalGet(String property) {
        switch (property) {
            case RETAIL_GROUP_PROPERTY: return this.retailGroup;
            case NAME_PROPERTY: return this.name;
            case CODE_PROPERTY: return this.code;
            case COLOR_PROPERTY: return this.color;
            case DISPLAY_ORDER_PROPERTY: return this.displayOrder;
            case PROGRESS_PROPERTY: return this.progress;
            case "return_credit_list": return this.returnCreditList;
            default:
                // Presentation uses the installed Java member mapping; SQL and
                // hydration retain canonical names. These aliases only read.
                switch (property) {
                    case "retailGroup": return this.retailGroup;
                    case "name": return this.name;
                    case "code": return this.code;
                    case "color": return this.color;
                    case "displayOrder": return this.displayOrder;
                    case "progress": return this.progress;
                    default: return super.__internalGet(property);
                }
        }
    }

}