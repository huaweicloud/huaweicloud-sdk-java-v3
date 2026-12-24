package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import com.huaweicloud.sdk.core.SdkResponse;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Consumer;

/**
 * Response Object
 */
public class UpdateCoreAgentProjectTaskStatusResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "task_id")

    private UUID taskId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "agent_project_id")

    private UUID agentProjectId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "name")

    private String name;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "description")

    private String description;

    /**
     * 任务状态。RUNNING 运行中；ABNORMAL 运行中异常；COMPLETED 已完成；FAILED 失败；STOPPED 已停止；RUNNING/ABNORMAL 为非终态。
     */
    public static final class StatusEnum {

        /**
         * Enum RUNNING for value: "RUNNING"
         */
        public static final StatusEnum RUNNING = new StatusEnum("RUNNING");

        /**
         * Enum ABNORMAL for value: "ABNORMAL"
         */
        public static final StatusEnum ABNORMAL = new StatusEnum("ABNORMAL");

        /**
         * Enum COMPLETED for value: "COMPLETED"
         */
        public static final StatusEnum COMPLETED = new StatusEnum("COMPLETED");

        /**
         * Enum FAILED for value: "FAILED"
         */
        public static final StatusEnum FAILED = new StatusEnum("FAILED");

        /**
         * Enum STOPPED for value: "STOPPED"
         */
        public static final StatusEnum STOPPED = new StatusEnum("STOPPED");

        private static final Map<String, StatusEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, StatusEnum> createStaticFields() {
            Map<String, StatusEnum> map = new HashMap<>();
            map.put("RUNNING", RUNNING);
            map.put("ABNORMAL", ABNORMAL);
            map.put("COMPLETED", COMPLETED);
            map.put("FAILED", FAILED);
            map.put("STOPPED", STOPPED);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        StatusEnum(String value) {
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
        public static StatusEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new StatusEnum(value));
        }

        public static StatusEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof StatusEnum) {
                return this.value.equals(((StatusEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "status")

    private StatusEnum status;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "abnormal_reason")

    private String abnormalReason;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "subtasks")

    private List<CoreAgentProjectTaskSubtask> subtasks = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "subtask_progress")

    private CoreAgentProjectTaskSubtaskProgress subtaskProgress;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "metadata")

    private Map<String, String> metadata = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "created_by")

    private String createdBy;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "created_at")

    private OffsetDateTime createdAt;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "updated_at")

    private OffsetDateTime updatedAt;

    public UpdateCoreAgentProjectTaskStatusResponse withTaskId(UUID taskId) {
        this.taskId = taskId;
        return this;
    }

    /**
     * 任务ID，标准UUID格式。
     * @return taskId
     */
    public UUID getTaskId() {
        return taskId;
    }

    public void setTaskId(UUID taskId) {
        this.taskId = taskId;
    }

    public UpdateCoreAgentProjectTaskStatusResponse withAgentProjectId(UUID agentProjectId) {
        this.agentProjectId = agentProjectId;
        return this;
    }

    /**
     * 项目ID，标准UUID格式。
     * @return agentProjectId
     */
    public UUID getAgentProjectId() {
        return agentProjectId;
    }

    public void setAgentProjectId(UUID agentProjectId) {
        this.agentProjectId = agentProjectId;
    }

    public UpdateCoreAgentProjectTaskStatusResponse withName(String name) {
        this.name = name;
        return this;
    }

    /**
     * 任务名称，支持中文。
     * @return name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public UpdateCoreAgentProjectTaskStatusResponse withDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * 任务描述，即下发给 Coordinator 的任务指令。
     * @return description
     */
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public UpdateCoreAgentProjectTaskStatusResponse withStatus(StatusEnum status) {
        this.status = status;
        return this;
    }

    /**
     * 任务状态。RUNNING 运行中；ABNORMAL 运行中异常；COMPLETED 已完成；FAILED 失败；STOPPED 已停止；RUNNING/ABNORMAL 为非终态。
     * @return status
     */
    public StatusEnum getStatus() {
        return status;
    }

    public void setStatus(StatusEnum status) {
        this.status = status;
    }

    public UpdateCoreAgentProjectTaskStatusResponse withAbnormalReason(String abnormalReason) {
        this.abnormalReason = abnormalReason;
        return this;
    }

    /**
     * 运行中异常原因，非 ABNORMAL 时为空。
     * @return abnormalReason
     */
    public String getAbnormalReason() {
        return abnormalReason;
    }

    public void setAbnormalReason(String abnormalReason) {
        this.abnormalReason = abnormalReason;
    }

    public UpdateCoreAgentProjectTaskStatusResponse withSubtasks(List<CoreAgentProjectTaskSubtask> subtasks) {
        this.subtasks = subtasks;
        return this;
    }

    public UpdateCoreAgentProjectTaskStatusResponse addSubtasksItem(CoreAgentProjectTaskSubtask subtasksItem) {
        if (this.subtasks == null) {
            this.subtasks = new ArrayList<>();
        }
        this.subtasks.add(subtasksItem);
        return this;
    }

    public UpdateCoreAgentProjectTaskStatusResponse withSubtasks(
        Consumer<List<CoreAgentProjectTaskSubtask>> subtasksSetter) {
        if (this.subtasks == null) {
            this.subtasks = new ArrayList<>();
        }
        subtasksSetter.accept(this.subtasks);
        return this;
    }

    /**
     * 子任务状态快照，只读，按上报顺序展示。由主 Agent 按 A2A 协议采集后随主任务状态统一上报，系统不为子任务提供单独的状态接口。
     * @return subtasks
     */
    public List<CoreAgentProjectTaskSubtask> getSubtasks() {
        return subtasks;
    }

    public void setSubtasks(List<CoreAgentProjectTaskSubtask> subtasks) {
        this.subtasks = subtasks;
    }

    public UpdateCoreAgentProjectTaskStatusResponse withSubtaskProgress(
        CoreAgentProjectTaskSubtaskProgress subtaskProgress) {
        this.subtaskProgress = subtaskProgress;
        return this;
    }

    public UpdateCoreAgentProjectTaskStatusResponse withSubtaskProgress(
        Consumer<CoreAgentProjectTaskSubtaskProgress> subtaskProgressSetter) {
        if (this.subtaskProgress == null) {
            this.subtaskProgress = new CoreAgentProjectTaskSubtaskProgress();
            subtaskProgressSetter.accept(this.subtaskProgress);
        }

        return this;
    }

    /**
     * Get subtaskProgress
     * @return subtaskProgress
     */
    public CoreAgentProjectTaskSubtaskProgress getSubtaskProgress() {
        return subtaskProgress;
    }

    public void setSubtaskProgress(CoreAgentProjectTaskSubtaskProgress subtaskProgress) {
        this.subtaskProgress = subtaskProgress;
    }

    public UpdateCoreAgentProjectTaskStatusResponse withMetadata(Map<String, String> metadata) {
        this.metadata = metadata;
        return this;
    }

    public UpdateCoreAgentProjectTaskStatusResponse putMetadataItem(String key, String metadataItem) {
        if (this.metadata == null) {
            this.metadata = new HashMap<>();
        }
        this.metadata.put(key, metadataItem);
        return this;
    }

    public UpdateCoreAgentProjectTaskStatusResponse withMetadata(Consumer<Map<String, String>> metadataSetter) {
        if (this.metadata == null) {
            this.metadata = new HashMap<>();
        }
        metadataSetter.accept(this.metadata);
        return this;
    }

    /**
     * 调用方自定义的键值对，用于记录任务来源/上下文（如来源 agent、channel、topic、外部任务 ID）；平台不解释键值含义，创建后不可修改。键 1-64 字符，值 0-1024 字符，最多 20 对。只读。
     * @return metadata
     */
    public Map<String, String> getMetadata() {
        return metadata;
    }

    public void setMetadata(Map<String, String> metadata) {
        this.metadata = metadata;
    }

    public UpdateCoreAgentProjectTaskStatusResponse withCreatedBy(String createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    /**
     * 创建者标识，取请求身份的principalUrn。
     * @return createdBy
     */
    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public UpdateCoreAgentProjectTaskStatusResponse withCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    /**
     * 创建时间，UTC时间，格式yyyy-MM-dd'T'HH:mm:ss'Z'。
     * @return createdAt
     */
    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public UpdateCoreAgentProjectTaskStatusResponse withUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    /**
     * 最近更新时间，UTC时间，格式yyyy-MM-dd'T'HH:mm:ss'Z'。
     * @return updatedAt
     */
    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UpdateCoreAgentProjectTaskStatusResponse that = (UpdateCoreAgentProjectTaskStatusResponse) obj;
        return Objects.equals(this.taskId, that.taskId) && Objects.equals(this.agentProjectId, that.agentProjectId)
            && Objects.equals(this.name, that.name) && Objects.equals(this.description, that.description)
            && Objects.equals(this.status, that.status) && Objects.equals(this.abnormalReason, that.abnormalReason)
            && Objects.equals(this.subtasks, that.subtasks)
            && Objects.equals(this.subtaskProgress, that.subtaskProgress)
            && Objects.equals(this.metadata, that.metadata) && Objects.equals(this.createdBy, that.createdBy)
            && Objects.equals(this.createdAt, that.createdAt) && Objects.equals(this.updatedAt, that.updatedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(taskId,
            agentProjectId,
            name,
            description,
            status,
            abnormalReason,
            subtasks,
            subtaskProgress,
            metadata,
            createdBy,
            createdAt,
            updatedAt);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UpdateCoreAgentProjectTaskStatusResponse {\n");
        sb.append("    taskId: ").append(toIndentedString(taskId)).append("\n");
        sb.append("    agentProjectId: ").append(toIndentedString(agentProjectId)).append("\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
        sb.append("    status: ").append(toIndentedString(status)).append("\n");
        sb.append("    abnormalReason: ").append(toIndentedString(abnormalReason)).append("\n");
        sb.append("    subtasks: ").append(toIndentedString(subtasks)).append("\n");
        sb.append("    subtaskProgress: ").append(toIndentedString(subtaskProgress)).append("\n");
        sb.append("    metadata: ").append(toIndentedString(metadata)).append("\n");
        sb.append("    createdBy: ").append(toIndentedString(createdBy)).append("\n");
        sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
        sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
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
