package io.teaql.core.sql;

import java.sql.ResultSet;
import java.util.List;

import io.teaql.core.utils.ListUtil;

import io.teaql.core.BaseEntity;
import io.teaql.core.Entity;
import io.teaql.core.EntityStatus;
import io.teaql.core.TeaQLRuntimeException;
import io.teaql.core.UserContext;
import io.teaql.core.meta.EntityDescriptor;
import io.teaql.core.meta.EntityMetaFactory;
import io.teaql.core.meta.Relation;

public class GenericSQLRelation extends Relation implements SQLProperty {
    private String tableName;
    private String columnName;
    private String columnType;

    @Override
    public void setName(String name) {
        super.setName(name);
        if (this.columnName == null) {
            this.columnName = io.teaql.core.utils.NamingCase.toUnderlineCase(name);
        }
    }

    @Override
    public List<SQLColumn> columns() {
        SQLColumn sqlColumn = new SQLColumn(tableName, columnName);
        sqlColumn.setType(columnType);
        return ListUtil.of(sqlColumn);
    }

    @Override
    public List<SQLData> toDBRaw(UserContext context, Entity entity, Object value) {
        SQLData d = new SQLData();
        d.setColumnName(columnName);
        d.setTableName(tableName);
        assignRelation(value, d);
        return ListUtil.of(d);
    }

    private void assignRelation(Object value, SQLData d) {
        if (value == null) {
            d.setValue(null);
            return;
        }
        if (value instanceof Entity) {
            d.setValue(((Entity) value).getId());
            return;
        }
        throw new TeaQLRuntimeException("Relation only support Entity class");
    }

    @Override
    public void setPropertyValue(UserContext context, Entity entity, ResultSet rs) {
        if (!findName(rs, getName())) {
            return;
        }
        Class targetType = getType().javaType();
        if (Entity.class.isAssignableFrom(targetType)) {
            Entity o = createRefer(context, rs);
            entity.setProperty(getName(), o);
            return;
        }
        throw new TeaQLRuntimeException("Relation only support Entity class");
    }

    protected boolean findName(ResultSet resultSet, String name) {
        try {
            int columnCount = resultSet.getMetaData().getColumnCount();
            for (int i = 0; i < columnCount; i++) {
                String columnLabel = resultSet.getMetaData().getColumnLabel(i + 1);
                if (columnLabel.equalsIgnoreCase(name)) {
                    return true;
                }
            }
        }
        catch (Exception e) {

        }
        return false;
    }

    private Entity createRefer(UserContext context, ResultSet resultSet) {
        Object referId = getValue(resultSet);

        if (referId == null) {
            return null;
        }
        BaseEntity o = (BaseEntity) createEntity(context, (Class<? extends Entity>) getType().javaType());
        o.__internalSet("id", ((Number) referId).longValue());
        o.set$status(EntityStatus.REFER);
        return o;
    }

    private Entity createEntity(UserContext context, Class<? extends Entity> entityType) {
        EntityMetaFactory metadata = EntityMetaFactory.requireFrom(context);
        for (EntityDescriptor descriptor : metadata.allEntityDescriptors()) {
            if (descriptor.getTargetType() == entityType) {
                return descriptor.createEntity();
            }
        }
        throw new IllegalStateException("No entity descriptor registered for " + entityType.getName());
    }

    protected Object getValue(ResultSet resultSet) {
        return ResultSetTool.getValue(resultSet, getName());
    }

    public String getTableName() {
        return tableName;
    }

    public void setTableName(String pTableName) {
        tableName = pTableName;
    }

    public String getColumnName() {
        return columnName;
    }

    public void setColumnName(String pColumnName) {
        columnName = pColumnName;
    }

    public String getColumnType() {
        return columnType;
    }

    public void setColumnType(String pColumnType) {
        columnType = pColumnType;
    }
}
