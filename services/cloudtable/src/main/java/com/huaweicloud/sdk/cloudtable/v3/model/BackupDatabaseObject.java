package com.huaweicloud.sdk.cloudtable.v3.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 备份数据库对象
 */
public class BackupDatabaseObject {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "database_name")

    private String databaseName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "objects")

    private List<BackupObject> objects = null;

    public BackupDatabaseObject withDatabaseName(String databaseName) {
        this.databaseName = databaseName;
        return this;
    }

    /**
     * **参数解释**：数据库名称。 **约束限制**：必选，创建备份任务时用于指定要备份的库；只列出库而不指定对象时备份范围记为 DATABASE。 **取值范围**：长度 1-64 个字符，须为集群中实际存在的库名，可从查询备份详情接口返回的 database_objects 中获取。 **默认取值**：不涉及。
     * @return databaseName
     */
    public String getDatabaseName() {
        return databaseName;
    }

    public void setDatabaseName(String databaseName) {
        this.databaseName = databaseName;
    }

    public BackupDatabaseObject withObjects(List<BackupObject> objects) {
        this.objects = objects;
        return this;
    }

    public BackupDatabaseObject addObjectsItem(BackupObject objectsItem) {
        if (this.objects == null) {
            this.objects = new ArrayList<>();
        }
        this.objects.add(objectsItem);
        return this;
    }

    public BackupDatabaseObject withObjects(Consumer<List<BackupObject>> objectsSetter) {
        if (this.objects == null) {
            this.objects = new ArrayList<>();
        }
        objectsSetter.accept(this.objects);
        return this;
    }

    /**
     * **参数解释**：该库内需要备份的对象列表。 **约束限制**：可选；为空表示备份整库，任一库带对象时备份范围记为 TABLES。 **取值范围**：数组元素个数 0-100000，实际上限受集群配置约束，默认上限为 5000。 **默认取值**：不涉及，缺省备份整库。
     * @return objects
     */
    public List<BackupObject> getObjects() {
        return objects;
    }

    public void setObjects(List<BackupObject> objects) {
        this.objects = objects;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BackupDatabaseObject that = (BackupDatabaseObject) obj;
        return Objects.equals(this.databaseName, that.databaseName) && Objects.equals(this.objects, that.objects);
    }

    @Override
    public int hashCode() {
        return Objects.hash(databaseName, objects);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class BackupDatabaseObject {\n");
        sb.append("    databaseName: ").append(toIndentedString(databaseName)).append("\n");
        sb.append("    objects: ").append(toIndentedString(objects)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces
     * (except the first line).
     */
    private String toIndentedString(java.lang.Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }

}
