package com.huaweicloud.sdk.cloudtable.v3.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import com.huaweicloud.sdk.core.SdkResponse;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Response Object
 */
public class ShowBackupResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "backup_id")

    private String backupId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "backup_name")

    private String backupName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "description")

    private String description;

    /**
     * **参数解释**：备份状态。 **约束限制**：不涉及。 **取值范围**：BACKUPING（备份中）、AVAILABLE（已就绪）、UNAVAILABLE（不可用）。 **默认取值**：创建备份时写入 BACKUPING。
     */
    public static final class BackupStatusEnum {

        /**
         * Enum AVAILABLE for value: "AVAILABLE"
         */
        public static final BackupStatusEnum AVAILABLE = new BackupStatusEnum("AVAILABLE");

        /**
         * Enum UNAVAILABLE for value: "UNAVAILABLE"
         */
        public static final BackupStatusEnum UNAVAILABLE = new BackupStatusEnum("UNAVAILABLE");

        /**
         * Enum BACKUPING for value: "BACKUPING"
         */
        public static final BackupStatusEnum BACKUPING = new BackupStatusEnum("BACKUPING");

        private static final Map<String, BackupStatusEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, BackupStatusEnum> createStaticFields() {
            Map<String, BackupStatusEnum> map = new HashMap<>();
            map.put("AVAILABLE", AVAILABLE);
            map.put("UNAVAILABLE", UNAVAILABLE);
            map.put("BACKUPING", BACKUPING);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        BackupStatusEnum(String value) {
            this.value = value;
        }

        @JsonValue
        public String getValue() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        @JsonCreator
        public static BackupStatusEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new BackupStatusEnum(value));
        }

        public static BackupStatusEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof BackupStatusEnum) {
                return this.value.equals(((BackupStatusEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "backup_status")

    private BackupStatusEnum backupStatus;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "backup_size")

    private Long backupSize;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "create_time")

    private String createTime;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "end_time")

    private String endTime;

    /**
     * **参数解释**：备份来源。 **约束限制**：不涉及。 **取值范围**：AUTO、MANUAL。 **默认取值**：不涉及。
     */
    public static final class BackupSourceEnum {

        /**
         * Enum AUTO for value: "AUTO"
         */
        public static final BackupSourceEnum AUTO = new BackupSourceEnum("AUTO");

        /**
         * Enum MANUAL for value: "MANUAL"
         */
        public static final BackupSourceEnum MANUAL = new BackupSourceEnum("MANUAL");

        private static final Map<String, BackupSourceEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, BackupSourceEnum> createStaticFields() {
            Map<String, BackupSourceEnum> map = new HashMap<>();
            map.put("AUTO", AUTO);
            map.put("MANUAL", MANUAL);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        BackupSourceEnum(String value) {
            this.value = value;
        }

        @JsonValue
        public String getValue() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        @JsonCreator
        public static BackupSourceEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new BackupSourceEnum(value));
        }

        public static BackupSourceEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof BackupSourceEnum) {
                return this.value.equals(((BackupSourceEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "backup_source")

    private BackupSourceEnum backupSource;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "task_id")

    private String taskId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "database_objects")

    private List<BackupDatabaseObject> databaseObjects = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "X-Request-Id")

    private String xRequestId;

    public ShowBackupResponse withBackupId(String backupId) {
        this.backupId = backupId;
        return this;
    }

    /**
     * **参数解释**：备份ID，取自查询备份列表接口返回的 backup_list[].backup_id。 **约束限制**：不涉及。 **取值范围**：长度 1-64 个字符。 **默认取值**：不涉及。
     * @return backupId
     */
    public String getBackupId() {
        return backupId;
    }

    public void setBackupId(String backupId) {
        this.backupId = backupId;
    }

    public ShowBackupResponse withBackupName(String backupName) {
        this.backupName = backupName;
        return this;
    }

    /**
     * **参数解释**：备份名称。 **约束限制**：不涉及。 **取值范围**：长度 1-128 个字符。 **默认取值**：不涉及。
     * @return backupName
     */
    public String getBackupName() {
        return backupName;
    }

    public void setBackupName(String backupName) {
        this.backupName = backupName;
    }

    public ShowBackupResponse withDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * **参数解释**：备份描述。 **约束限制**：不涉及。 **取值范围**：长度 0-255 个字符。 **默认取值**：不涉及。
     * @return description
     */
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ShowBackupResponse withBackupStatus(BackupStatusEnum backupStatus) {
        this.backupStatus = backupStatus;
        return this;
    }

    /**
     * **参数解释**：备份状态。 **约束限制**：不涉及。 **取值范围**：BACKUPING（备份中）、AVAILABLE（已就绪）、UNAVAILABLE（不可用）。 **默认取值**：创建备份时写入 BACKUPING。
     * @return backupStatus
     */
    public BackupStatusEnum getBackupStatus() {
        return backupStatus;
    }

    public void setBackupStatus(BackupStatusEnum backupStatus) {
        this.backupStatus = backupStatus;
    }

    public ShowBackupResponse withBackupSize(Long backupSize) {
        this.backupSize = backupSize;
        return this;
    }

    /**
     * **参数解释**：备份占用大小，单位字节。 **约束限制**：不涉及。 **取值范围**：大于等于 0 的整数，由各备份对象大小累加得出。 **默认取值**：不涉及，非 AVAILABLE 状态不返回。
     * minimum: 0
     * maximum: -9223372036854775616
     * @return backupSize
     */
    public Long getBackupSize() {
        return backupSize;
    }

    public void setBackupSize(Long backupSize) {
        this.backupSize = backupSize;
    }

    public ShowBackupResponse withCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }

    /**
     * **参数解释**：备份创建时间。 **约束限制**：不涉及。 **取值范围**：符合 date-time 格式的 UTC 时间。 **默认取值**：不涉及。
     * @return createTime
     */
    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public ShowBackupResponse withEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

    /**
     * **参数解释**：备份完成时间。 **约束限制**：不涉及。 **取值范围**：符合 date-time 格式的 UTC 时间。 **默认取值**：不涉及，备份未完成时不返回该字段。
     * @return endTime
     */
    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public ShowBackupResponse withBackupSource(BackupSourceEnum backupSource) {
        this.backupSource = backupSource;
        return this;
    }

    /**
     * **参数解释**：备份来源。 **约束限制**：不涉及。 **取值范围**：AUTO、MANUAL。 **默认取值**：不涉及。
     * @return backupSource
     */
    public BackupSourceEnum getBackupSource() {
        return backupSource;
    }

    public void setBackupSource(BackupSourceEnum backupSource) {
        this.backupSource = backupSource;
    }

    public ShowBackupResponse withTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }

    /**
     * **参数解释**：关联的备份任务ID。 **约束限制**：不涉及。 **取值范围**：长度 1-64 个字符。 **默认取值**：不涉及。
     * @return taskId
     */
    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public ShowBackupResponse withDatabaseObjects(List<BackupDatabaseObject> databaseObjects) {
        this.databaseObjects = databaseObjects;
        return this;
    }

    public ShowBackupResponse addDatabaseObjectsItem(BackupDatabaseObject databaseObjectsItem) {
        if (this.databaseObjects == null) {
            this.databaseObjects = new ArrayList<>();
        }
        this.databaseObjects.add(databaseObjectsItem);
        return this;
    }

    public ShowBackupResponse withDatabaseObjects(Consumer<List<BackupDatabaseObject>> databaseObjectsSetter) {
        if (this.databaseObjects == null) {
            this.databaseObjects = new ArrayList<>();
        }
        databaseObjectsSetter.accept(this.databaseObjects);
        return this;
    }

    /**
     * **参数解释**：备份包含的数据库对象列表。 **约束限制**：不涉及。 **取值范围**：数组元素个数 0-2000。 **默认取值**：不涉及。
     * @return databaseObjects
     */
    public List<BackupDatabaseObject> getDatabaseObjects() {
        return databaseObjects;
    }

    public void setDatabaseObjects(List<BackupDatabaseObject> databaseObjects) {
        this.databaseObjects = databaseObjects;
    }

    public ShowBackupResponse withXRequestId(String xRequestId) {
        this.xRequestId = xRequestId;
        return this;
    }

    /**
     * Get xRequestId
     * @return xRequestId
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "X-Request-Id")
    public String getXRequestId() {
        return xRequestId;
    }

    public void setXRequestId(String xRequestId) {
        this.xRequestId = xRequestId;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ShowBackupResponse that = (ShowBackupResponse) obj;
        return Objects.equals(this.backupId, that.backupId) && Objects.equals(this.backupName, that.backupName)
            && Objects.equals(this.description, that.description)
            && Objects.equals(this.backupStatus, that.backupStatus) && Objects.equals(this.backupSize, that.backupSize)
            && Objects.equals(this.createTime, that.createTime) && Objects.equals(this.endTime, that.endTime)
            && Objects.equals(this.backupSource, that.backupSource) && Objects.equals(this.taskId, that.taskId)
            && Objects.equals(this.databaseObjects, that.databaseObjects)
            && Objects.equals(this.xRequestId, that.xRequestId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(backupId,
            backupName,
            description,
            backupStatus,
            backupSize,
            createTime,
            endTime,
            backupSource,
            taskId,
            databaseObjects,
            xRequestId);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ShowBackupResponse {\n");
        sb.append("    backupId: ").append(toIndentedString(backupId)).append("\n");
        sb.append("    backupName: ").append(toIndentedString(backupName)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
        sb.append("    backupStatus: ").append(toIndentedString(backupStatus)).append("\n");
        sb.append("    backupSize: ").append(toIndentedString(backupSize)).append("\n");
        sb.append("    createTime: ").append(toIndentedString(createTime)).append("\n");
        sb.append("    endTime: ").append(toIndentedString(endTime)).append("\n");
        sb.append("    backupSource: ").append(toIndentedString(backupSource)).append("\n");
        sb.append("    taskId: ").append(toIndentedString(taskId)).append("\n");
        sb.append("    databaseObjects: ").append(toIndentedString(databaseObjects)).append("\n");
        sb.append("    xRequestId: ").append(toIndentedString(xRequestId)).append("\n");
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
