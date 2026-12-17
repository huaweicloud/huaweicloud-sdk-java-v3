package com.huaweicloud.sdk.cloudtable.v3.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 创建备份任务请求
 */
public class CreateBackupJobRequestBody {

    /**
     * **参数解释**：任务类型。 **约束限制**：必选。 - SCHEDULED 时 start_time、interval_days、retention_count 必填； - ONE_TIME 提交后立即执行一次备份。 **取值范围**：SCHEDULED、ONE_TIME。 **默认取值**：不涉及。
     */
    public static final class TypeEnum {

        /**
         * Enum SCHEDULED for value: "SCHEDULED"
         */
        public static final TypeEnum SCHEDULED = new TypeEnum("SCHEDULED");

        /**
         * Enum ONE_TIME for value: "ONE_TIME"
         */
        public static final TypeEnum ONE_TIME = new TypeEnum("ONE_TIME");

        private static final Map<String, TypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, TypeEnum> createStaticFields() {
            Map<String, TypeEnum> map = new HashMap<>();
            map.put("SCHEDULED", SCHEDULED);
            map.put("ONE_TIME", ONE_TIME);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        TypeEnum(String value) {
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
        public static TypeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new TypeEnum(value));
        }

        public static TypeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof TypeEnum) {
                return this.value.equals(((TypeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "type")

    private TypeEnum type;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "job_name")

    private String jobName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "database_objects")

    private List<BackupDatabaseObject> databaseObjects = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "start_time")

    private String startTime;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "interval_days")

    private Integer intervalDays;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "retention_count")

    private Integer retentionCount;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "is_enabled")

    private Boolean isEnabled;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "description")

    private String description;

    public CreateBackupJobRequestBody withType(TypeEnum type) {
        this.type = type;
        return this;
    }

    /**
     * **参数解释**：任务类型。 **约束限制**：必选。 - SCHEDULED 时 start_time、interval_days、retention_count 必填； - ONE_TIME 提交后立即执行一次备份。 **取值范围**：SCHEDULED、ONE_TIME。 **默认取值**：不涉及。
     * @return type
     */
    public TypeEnum getType() {
        return type;
    }

    public void setType(TypeEnum type) {
        this.type = type;
    }

    public CreateBackupJobRequestBody withJobName(String jobName) {
        this.jobName = jobName;
        return this;
    }

    /**
     * **参数解释**：任务名称。 **约束限制**：必填，不允许空白；单次备份会用它作为备份名称。 **取值范围**：长度 1-128 个字符，只允许字母、数字、中文与 _ - .。 **默认取值**：不涉及。
     * @return jobName
     */
    public String getJobName() {
        return jobName;
    }

    public void setJobName(String jobName) {
        this.jobName = jobName;
    }

    public CreateBackupJobRequestBody withDatabaseObjects(List<BackupDatabaseObject> databaseObjects) {
        this.databaseObjects = databaseObjects;
        return this;
    }

    public CreateBackupJobRequestBody addDatabaseObjectsItem(BackupDatabaseObject databaseObjectsItem) {
        if (this.databaseObjects == null) {
            this.databaseObjects = new ArrayList<>();
        }
        this.databaseObjects.add(databaseObjectsItem);
        return this;
    }

    public CreateBackupJobRequestBody withDatabaseObjects(Consumer<List<BackupDatabaseObject>> databaseObjectsSetter) {
        if (this.databaseObjects == null) {
            this.databaseObjects = new ArrayList<>();
        }
        databaseObjectsSetter.accept(this.databaseObjects);
        return this;
    }

    /**
     * **参数解释**：要备份的数据库与对象列表。 **约束限制**：可选。不传表示集群级备份；只列库不带对象表示库级备份；带对象表示表级备份。 库数、单库表数分别受集群配置 backupMaxDatabasesSize（默认 2000）与 backupMaxTablesSize（默认 5000）约束。 **取值范围**：数组元素个数 0-2000。 **默认取值**：不涉及，缺省按集群级备份。
     * @return databaseObjects
     */
    public List<BackupDatabaseObject> getDatabaseObjects() {
        return databaseObjects;
    }

    public void setDatabaseObjects(List<BackupDatabaseObject> databaseObjects) {
        this.databaseObjects = databaseObjects;
    }

    public CreateBackupJobRequestBody withStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }

    /**
     * **参数解释**：备份任务的首次执行时间，精确到秒。 **约束限制**：任务类型为 SCHEDULED 时必填，ONE_TIME 时可省略。 **取值范围**：yyyy-MM-ddTHH:mm:ss， - 可带时区后缀 Z 或 ±HH:mm， - 建议带时区， - 例如 2026-11-19T10:00:00+08:00（北京时间 10 点）。 不带时区时按 UTC 解释，例如 2026-11-19T02:00:00 等于北京时间 2026-11-19T10:00:00。 **默认取值**：不涉及。
     * @return startTime
     */
    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public CreateBackupJobRequestBody withIntervalDays(Integer intervalDays) {
        this.intervalDays = intervalDays;
        return this;
    }

    /**
     * **参数解释**：执行间隔天数。 **约束限制**：SCHEDULED 必填且必须大于 0。 **取值范围**：1-999。 **默认取值**：不涉及。
     * minimum: 1
     * maximum: 999
     * @return intervalDays
     */
    public Integer getIntervalDays() {
        return intervalDays;
    }

    public void setIntervalDays(Integer intervalDays) {
        this.intervalDays = intervalDays;
    }

    public CreateBackupJobRequestBody withRetentionCount(Integer retentionCount) {
        this.retentionCount = retentionCount;
        return this;
    }

    /**
     * **参数解释**：备份保留数量。 **约束限制**：SCHEDULED 必填；仅对该任务生成的备份生效。 **取值范围**：1-100。 **默认取值**：不涉及。
     * minimum: 1
     * maximum: 100
     * @return retentionCount
     */
    public Integer getRetentionCount() {
        return retentionCount;
    }

    public void setRetentionCount(Integer retentionCount) {
        this.retentionCount = retentionCount;
    }

    public CreateBackupJobRequestBody withIsEnabled(Boolean isEnabled) {
        this.isEnabled = isEnabled;
        return this;
    }

    /**
     * **参数解释**：任务是否启用。 **约束限制**：可选。true 按计划执行，false 暂停执行；更新时不传则保留原值。 **取值范围**：true、false。 **默认取值**：不涉及。
     * @return isEnabled
     */
    public Boolean getIsEnabled() {
        return isEnabled;
    }

    public void setIsEnabled(Boolean isEnabled) {
        this.isEnabled = isEnabled;
    }

    public CreateBackupJobRequestBody withDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * **参数解释**：任务描述。 **约束限制**：可选。 **取值范围**：长度 0-255 个字符。 **默认取值**：不涉及。
     * @return description
     */
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CreateBackupJobRequestBody that = (CreateBackupJobRequestBody) obj;
        return Objects.equals(this.type, that.type) && Objects.equals(this.jobName, that.jobName)
            && Objects.equals(this.databaseObjects, that.databaseObjects)
            && Objects.equals(this.startTime, that.startTime) && Objects.equals(this.intervalDays, that.intervalDays)
            && Objects.equals(this.retentionCount, that.retentionCount)
            && Objects.equals(this.isEnabled, that.isEnabled) && Objects.equals(this.description, that.description);
    }

    @Override
    public int hashCode() {
        return Objects
            .hash(type, jobName, databaseObjects, startTime, intervalDays, retentionCount, isEnabled, description);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CreateBackupJobRequestBody {\n");
        sb.append("    type: ").append(toIndentedString(type)).append("\n");
        sb.append("    jobName: ").append(toIndentedString(jobName)).append("\n");
        sb.append("    databaseObjects: ").append(toIndentedString(databaseObjects)).append("\n");
        sb.append("    startTime: ").append(toIndentedString(startTime)).append("\n");
        sb.append("    intervalDays: ").append(toIndentedString(intervalDays)).append("\n");
        sb.append("    retentionCount: ").append(toIndentedString(retentionCount)).append("\n");
        sb.append("    isEnabled: ").append(toIndentedString(isEnabled)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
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
