package com.huaweicloud.sdk.agentarts.v1.model;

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
 * 任务状态上报请求体。数据面 Agent 上报主任务状态并可携带子任务列表快照；Console 停止任务时仅上报 status&#x3D;STOPPED。
 */
public class UpdateCoreAgentProjectTaskStatusRequestBody {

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

    public UpdateCoreAgentProjectTaskStatusRequestBody withStatus(StatusEnum status) {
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

    public UpdateCoreAgentProjectTaskStatusRequestBody withAbnormalReason(String abnormalReason) {
        this.abnormalReason = abnormalReason;
        return this;
    }

    /**
     * 运行中异常原因。status=ABNORMAL 时记录；null 或不传表示不修改，空字符串表示清空；status 离开 ABNORMAL 时服务端自动清空。
     * @return abnormalReason
     */
    public String getAbnormalReason() {
        return abnormalReason;
    }

    public void setAbnormalReason(String abnormalReason) {
        this.abnormalReason = abnormalReason;
    }

    public UpdateCoreAgentProjectTaskStatusRequestBody withSubtasks(List<CoreAgentProjectTaskSubtask> subtasks) {
        this.subtasks = subtasks;
        return this;
    }

    public UpdateCoreAgentProjectTaskStatusRequestBody addSubtasksItem(CoreAgentProjectTaskSubtask subtasksItem) {
        if (this.subtasks == null) {
            this.subtasks = new ArrayList<>();
        }
        this.subtasks.add(subtasksItem);
        return this;
    }

    public UpdateCoreAgentProjectTaskStatusRequestBody withSubtasks(
        Consumer<List<CoreAgentProjectTaskSubtask>> subtasksSetter) {
        if (this.subtasks == null) {
            this.subtasks = new ArrayList<>();
        }
        subtasksSetter.accept(this.subtasks);
        return this;
    }

    /**
     * 子任务列表全量快照。null 或不传表示不修改，空数组表示清空全部子任务，非空时整体覆盖已保存的子任务列表。数组顺序即展示顺序，建议主 Agent 保持稳定顺序（如创建顺序）。
     * @return subtasks
     */
    public List<CoreAgentProjectTaskSubtask> getSubtasks() {
        return subtasks;
    }

    public void setSubtasks(List<CoreAgentProjectTaskSubtask> subtasks) {
        this.subtasks = subtasks;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UpdateCoreAgentProjectTaskStatusRequestBody that = (UpdateCoreAgentProjectTaskStatusRequestBody) obj;
        return Objects.equals(this.status, that.status) && Objects.equals(this.abnormalReason, that.abnormalReason)
            && Objects.equals(this.subtasks, that.subtasks);
    }

    @Override
    public int hashCode() {
        return Objects.hash(status, abnormalReason, subtasks);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UpdateCoreAgentProjectTaskStatusRequestBody {\n");
        sb.append("    status: ").append(toIndentedString(status)).append("\n");
        sb.append("    abnormalReason: ").append(toIndentedString(abnormalReason)).append("\n");
        sb.append("    subtasks: ").append(toIndentedString(subtasks)).append("\n");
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
