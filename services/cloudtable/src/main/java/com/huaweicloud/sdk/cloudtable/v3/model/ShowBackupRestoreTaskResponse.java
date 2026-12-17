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
public class ShowBackupRestoreTaskResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "task_id")

    private String taskId;

    /**
     * **参数解释**：任务类型。 **约束限制**：不涉及。 **取值范围**：BACKUP（备份）、RESTORE（恢复）。 **默认取值**：不涉及。
     */
    public static final class TaskTypeEnum {

        /**
         * Enum BACKUP for value: "BACKUP"
         */
        public static final TaskTypeEnum BACKUP = new TaskTypeEnum("BACKUP");

        /**
         * Enum RESTORE for value: "RESTORE"
         */
        public static final TaskTypeEnum RESTORE = new TaskTypeEnum("RESTORE");

        private static final Map<String, TaskTypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, TaskTypeEnum> createStaticFields() {
            Map<String, TaskTypeEnum> map = new HashMap<>();
            map.put("BACKUP", BACKUP);
            map.put("RESTORE", RESTORE);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        TaskTypeEnum(String value) {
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
        public static TaskTypeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new TaskTypeEnum(value));
        }

        public static TaskTypeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof TaskTypeEnum) {
                return this.value.equals(((TaskTypeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "task_type")

    private TaskTypeEnum taskType;

    /**
     * **参数解释**：任务状态。 **约束限制**：不涉及。 **取值范围**：RUNNING（执行中）、FAILED（失败）、STOPPED（已取消）、SUCCESS（成功）。 **默认取值**：提交任务时写入 RUNNING。
     */
    public static final class TaskStatusEnum {

        /**
         * Enum RUNNING for value: "RUNNING"
         */
        public static final TaskStatusEnum RUNNING = new TaskStatusEnum("RUNNING");

        /**
         * Enum FAILED for value: "FAILED"
         */
        public static final TaskStatusEnum FAILED = new TaskStatusEnum("FAILED");

        /**
         * Enum STOPPED for value: "STOPPED"
         */
        public static final TaskStatusEnum STOPPED = new TaskStatusEnum("STOPPED");

        /**
         * Enum SUCCESS for value: "SUCCESS"
         */
        public static final TaskStatusEnum SUCCESS = new TaskStatusEnum("SUCCESS");

        private static final Map<String, TaskStatusEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, TaskStatusEnum> createStaticFields() {
            Map<String, TaskStatusEnum> map = new HashMap<>();
            map.put("RUNNING", RUNNING);
            map.put("FAILED", FAILED);
            map.put("STOPPED", STOPPED);
            map.put("SUCCESS", SUCCESS);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        TaskStatusEnum(String value) {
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
        public static TaskStatusEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new TaskStatusEnum(value));
        }

        public static TaskStatusEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof TaskStatusEnum) {
                return this.value.equals(((TaskStatusEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "task_status")

    private TaskStatusEnum taskStatus;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "task_progress")

    private String taskProgress;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "target_cluster_id")

    private String targetClusterId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "target_cluster_name")

    private String targetClusterName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "backup_id")

    private String backupId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "backup_name")

    private String backupName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "backup_job_id")

    private String backupJobId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "error_msg")

    private String errorMsg;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "start_time")

    private String startTime;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "end_time")

    private String endTime;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "metadata")

    private List<BackupDatabaseMapping> metadata = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "X-Request-Id")

    private String xRequestId;

    public ShowBackupRestoreTaskResponse withTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }

    /**
     * **参数解释**：备份或恢复任务ID。 **约束限制**：不涉及。 **取值范围**：长度 1-64 个字符。 **默认取值**：不涉及。
     * @return taskId
     */
    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public ShowBackupRestoreTaskResponse withTaskType(TaskTypeEnum taskType) {
        this.taskType = taskType;
        return this;
    }

    /**
     * **参数解释**：任务类型。 **约束限制**：不涉及。 **取值范围**：BACKUP（备份）、RESTORE（恢复）。 **默认取值**：不涉及。
     * @return taskType
     */
    public TaskTypeEnum getTaskType() {
        return taskType;
    }

    public void setTaskType(TaskTypeEnum taskType) {
        this.taskType = taskType;
    }

    public ShowBackupRestoreTaskResponse withTaskStatus(TaskStatusEnum taskStatus) {
        this.taskStatus = taskStatus;
        return this;
    }

    /**
     * **参数解释**：任务状态。 **约束限制**：不涉及。 **取值范围**：RUNNING（执行中）、FAILED（失败）、STOPPED（已取消）、SUCCESS（成功）。 **默认取值**：提交任务时写入 RUNNING。
     * @return taskStatus
     */
    public TaskStatusEnum getTaskStatus() {
        return taskStatus;
    }

    public void setTaskStatus(TaskStatusEnum taskStatus) {
        this.taskStatus = taskStatus;
    }

    public ShowBackupRestoreTaskResponse withTaskProgress(String taskProgress) {
        this.taskProgress = taskProgress;
        return this;
    }

    /**
     * **参数解释**：任务进度。 **约束限制**：不涉及。 **取值范围**：0%-100% 形式的百分比字符串。 **默认取值**：不涉及。
     * @return taskProgress
     */
    public String getTaskProgress() {
        return taskProgress;
    }

    public void setTaskProgress(String taskProgress) {
        this.taskProgress = taskProgress;
    }

    public ShowBackupRestoreTaskResponse withTargetClusterId(String targetClusterId) {
        this.targetClusterId = targetClusterId;
        return this;
    }

    /**
     * **参数解释**：目标集群ID。 **约束限制**：不涉及。 **取值范围**：长度 1-64 个字符。 **默认取值**：不涉及。
     * @return targetClusterId
     */
    public String getTargetClusterId() {
        return targetClusterId;
    }

    public void setTargetClusterId(String targetClusterId) {
        this.targetClusterId = targetClusterId;
    }

    public ShowBackupRestoreTaskResponse withTargetClusterName(String targetClusterName) {
        this.targetClusterName = targetClusterName;
        return this;
    }

    /**
     * **参数解释**：目标集群名称。 **约束限制**：不涉及。 **取值范围**：长度 1-64 个字符。 **默认取值**：不涉及。
     * @return targetClusterName
     */
    public String getTargetClusterName() {
        return targetClusterName;
    }

    public void setTargetClusterName(String targetClusterName) {
        this.targetClusterName = targetClusterName;
    }

    public ShowBackupRestoreTaskResponse withBackupId(String backupId) {
        this.backupId = backupId;
        return this;
    }

    /**
     * **参数解释**：备份ID。 **约束限制**：不涉及。 **取值范围**：长度 1-64 个字符。 **默认取值**：不涉及。
     * @return backupId
     */
    public String getBackupId() {
        return backupId;
    }

    public void setBackupId(String backupId) {
        this.backupId = backupId;
    }

    public ShowBackupRestoreTaskResponse withBackupName(String backupName) {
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

    public ShowBackupRestoreTaskResponse withBackupJobId(String backupJobId) {
        this.backupJobId = backupJobId;
        return this;
    }

    /**
     * **参数解释**：备份任务ID。 **约束限制**：不涉及。 **取值范围**：长度 1-64 个字符。 **默认取值**：不涉及。
     * @return backupJobId
     */
    public String getBackupJobId() {
        return backupJobId;
    }

    public void setBackupJobId(String backupJobId) {
        this.backupJobId = backupJobId;
    }

    public ShowBackupRestoreTaskResponse withErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }

    /**
     * **参数解释**：任务失败原因。 **约束限制**：不涉及。 **取值范围**：长度 1-255 个字符。 **默认取值**：不涉及。
     * @return errorMsg
     */
    public String getErrorMsg() {
        return errorMsg;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public ShowBackupRestoreTaskResponse withStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }

    /**
     * **参数解释**：任务开始时间。 **约束限制**：不涉及。 **取值范围**：符合 date-time 格式的 UTC 时间。 **默认取值**：不涉及。
     * @return startTime
     */
    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public ShowBackupRestoreTaskResponse withEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

    /**
     * **参数解释**：任务结束时间。 **约束限制**：不涉及。 **取值范围**：符合 date-time 格式的 UTC 时间。 **默认取值**：不涉及，任务未结束时不返回。
     * @return endTime
     */
    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public ShowBackupRestoreTaskResponse withMetadata(List<BackupDatabaseMapping> metadata) {
        this.metadata = metadata;
        return this;
    }

    public ShowBackupRestoreTaskResponse addMetadataItem(BackupDatabaseMapping metadataItem) {
        if (this.metadata == null) {
            this.metadata = new ArrayList<>();
        }
        this.metadata.add(metadataItem);
        return this;
    }

    public ShowBackupRestoreTaskResponse withMetadata(Consumer<List<BackupDatabaseMapping>> metadataSetter) {
        if (this.metadata == null) {
            this.metadata = new ArrayList<>();
        }
        metadataSetter.accept(this.metadata);
        return this;
    }

    /**
     * **参数解释**：任务携带的库表映射元数据。 **约束限制**：不涉及。 **取值范围**：数组元素个数 0-1024。 **默认取值**：不涉及，metadata 为空时返回空数组。
     * @return metadata
     */
    public List<BackupDatabaseMapping> getMetadata() {
        return metadata;
    }

    public void setMetadata(List<BackupDatabaseMapping> metadata) {
        this.metadata = metadata;
    }

    public ShowBackupRestoreTaskResponse withXRequestId(String xRequestId) {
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
        ShowBackupRestoreTaskResponse that = (ShowBackupRestoreTaskResponse) obj;
        return Objects.equals(this.taskId, that.taskId) && Objects.equals(this.taskType, that.taskType)
            && Objects.equals(this.taskStatus, that.taskStatus) && Objects.equals(this.taskProgress, that.taskProgress)
            && Objects.equals(this.targetClusterId, that.targetClusterId)
            && Objects.equals(this.targetClusterName, that.targetClusterName)
            && Objects.equals(this.backupId, that.backupId) && Objects.equals(this.backupName, that.backupName)
            && Objects.equals(this.backupJobId, that.backupJobId) && Objects.equals(this.errorMsg, that.errorMsg)
            && Objects.equals(this.startTime, that.startTime) && Objects.equals(this.endTime, that.endTime)
            && Objects.equals(this.metadata, that.metadata) && Objects.equals(this.xRequestId, that.xRequestId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(taskId,
            taskType,
            taskStatus,
            taskProgress,
            targetClusterId,
            targetClusterName,
            backupId,
            backupName,
            backupJobId,
            errorMsg,
            startTime,
            endTime,
            metadata,
            xRequestId);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ShowBackupRestoreTaskResponse {\n");
        sb.append("    taskId: ").append(toIndentedString(taskId)).append("\n");
        sb.append("    taskType: ").append(toIndentedString(taskType)).append("\n");
        sb.append("    taskStatus: ").append(toIndentedString(taskStatus)).append("\n");
        sb.append("    taskProgress: ").append(toIndentedString(taskProgress)).append("\n");
        sb.append("    targetClusterId: ").append(toIndentedString(targetClusterId)).append("\n");
        sb.append("    targetClusterName: ").append(toIndentedString(targetClusterName)).append("\n");
        sb.append("    backupId: ").append(toIndentedString(backupId)).append("\n");
        sb.append("    backupName: ").append(toIndentedString(backupName)).append("\n");
        sb.append("    backupJobId: ").append(toIndentedString(backupJobId)).append("\n");
        sb.append("    errorMsg: ").append(toIndentedString(errorMsg)).append("\n");
        sb.append("    startTime: ").append(toIndentedString(startTime)).append("\n");
        sb.append("    endTime: ").append(toIndentedString(endTime)).append("\n");
        sb.append("    metadata: ").append(toIndentedString(metadata)).append("\n");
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
