package com.huaweicloud.sdk.cloudtable.v3.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 数据库映射
 */
public class BackupDatabaseMapping {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "database_name")

    private String databaseName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "target_database")

    private String targetDatabase;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "objects")

    private List<BackupObjectMapping> objects = null;

    public BackupDatabaseMapping withDatabaseName(String databaseName) {
        this.databaseName = databaseName;
        return this;
    }

    /**
     * **参数解释**：源数据库名称，恢复时按名称在备份包含的数据库中匹配。 **约束限制**：必选；必须存在于该备份的数据库集合中，否则返回参数错误。 **取值范围**：长度 1-255 个字符，须与备份中的库名完全一致。 **默认取值**：不涉及。
     * @return databaseName
     */
    public String getDatabaseName() {
        return databaseName;
    }

    public void setDatabaseName(String databaseName) {
        this.databaseName = databaseName;
    }

    public BackupDatabaseMapping withTargetDatabase(String targetDatabase) {
        this.targetDatabase = targetDatabase;
        return this;
    }

    /**
     * **参数解释**：恢复后的目标数据库名称，用于恢复时改名。 **约束限制**：可选；为空时沿用源数据库名。 **取值范围**：长度 1-256 个字符，匹配正则 ^[a-zA-Z_][a-zA-Z0-9_~!@#$%^&<>=+-]{0,255}$。 **默认取值**：不涉及，缺省使用源数据库名。
     * @return targetDatabase
     */
    public String getTargetDatabase() {
        return targetDatabase;
    }

    public void setTargetDatabase(String targetDatabase) {
        this.targetDatabase = targetDatabase;
    }

    public BackupDatabaseMapping withObjects(List<BackupObjectMapping> objects) {
        this.objects = objects;
        return this;
    }

    public BackupDatabaseMapping addObjectsItem(BackupObjectMapping objectsItem) {
        if (this.objects == null) {
            this.objects = new ArrayList<>();
        }
        this.objects.add(objectsItem);
        return this;
    }

    public BackupDatabaseMapping withObjects(Consumer<List<BackupObjectMapping>> objectsSetter) {
        if (this.objects == null) {
            this.objects = new ArrayList<>();
        }
        objectsSetter.accept(this.objects);
        return this;
    }

    /**
     * **参数解释**：该库内需要恢复的对象映射列表。 **约束限制**：可选；为空表示恢复该库下全部对象，非空时每个对象名必须在备份中存在。 **取值范围**：数组元素个数 0-100000，实际上限受集群配置约束，默认上限为 5000。 **默认取值**：不涉及，未传时恢复整库。
     * @return objects
     */
    public List<BackupObjectMapping> getObjects() {
        return objects;
    }

    public void setObjects(List<BackupObjectMapping> objects) {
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
        BackupDatabaseMapping that = (BackupDatabaseMapping) obj;
        return Objects.equals(this.databaseName, that.databaseName)
            && Objects.equals(this.targetDatabase, that.targetDatabase) && Objects.equals(this.objects, that.objects);
    }

    @Override
    public int hashCode() {
        return Objects.hash(databaseName, targetDatabase, objects);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class BackupDatabaseMapping {\n");
        sb.append("    databaseName: ").append(toIndentedString(databaseName)).append("\n");
        sb.append("    targetDatabase: ").append(toIndentedString(targetDatabase)).append("\n");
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
