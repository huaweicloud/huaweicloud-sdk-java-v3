package com.huaweicloud.sdk.cloudtable.v3.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 恢复备份请求体。
 */
public class RestoreBackupRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cluster_id")

    private String clusterId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "database_mappings")

    private List<BackupDatabaseMapping> databaseMappings = null;

    public RestoreBackupRequestBody withClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    /**
     * **参数解释**：恢复的目标集群ID。 **约束限制**：可选。不传时恢复到路径参数指定的集群；传入其他集群时，目标集群须处于 ACTIVE 状态、引擎与版本同备份一致，且调用方须具备该集群的操作权限。 **取值范围**：长度 1-64 个字符。 **默认取值**：不涉及，缺省为路径参数中的集群。
     * @return clusterId
     */
    public String getClusterId() {
        return clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
    }

    public RestoreBackupRequestBody withDatabaseMappings(List<BackupDatabaseMapping> databaseMappings) {
        this.databaseMappings = databaseMappings;
        return this;
    }

    public RestoreBackupRequestBody addDatabaseMappingsItem(BackupDatabaseMapping databaseMappingsItem) {
        if (this.databaseMappings == null) {
            this.databaseMappings = new ArrayList<>();
        }
        this.databaseMappings.add(databaseMappingsItem);
        return this;
    }

    public RestoreBackupRequestBody withDatabaseMappings(Consumer<List<BackupDatabaseMapping>> databaseMappingsSetter) {
        if (this.databaseMappings == null) {
            this.databaseMappings = new ArrayList<>();
        }
        databaseMappingsSetter.accept(this.databaseMappings);
        return this;
    }

    /**
     * **参数解释**：库表恢复映射列表。 **约束限制**：可选。不传时按备份内的库表全量恢复；传入时每个源库必须在备份中存在，每个源表必须在该库的备份对象中存在； 一次恢复的库数、单库表数分别受集群配置 backupMaxDatabasesSize（默认 2000）与 backupMaxTablesSize（默认 5000）约束。 **取值范围**：数组元素个数 0-2000。 **默认取值**：不涉及，缺省恢复备份内的全部库表。
     * @return databaseMappings
     */
    public List<BackupDatabaseMapping> getDatabaseMappings() {
        return databaseMappings;
    }

    public void setDatabaseMappings(List<BackupDatabaseMapping> databaseMappings) {
        this.databaseMappings = databaseMappings;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RestoreBackupRequestBody that = (RestoreBackupRequestBody) obj;
        return Objects.equals(this.clusterId, that.clusterId)
            && Objects.equals(this.databaseMappings, that.databaseMappings);
    }

    @Override
    public int hashCode() {
        return Objects.hash(clusterId, databaseMappings);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class RestoreBackupRequestBody {\n");
        sb.append("    clusterId: ").append(toIndentedString(clusterId)).append("\n");
        sb.append("    databaseMappings: ").append(toIndentedString(databaseMappings)).append("\n");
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
