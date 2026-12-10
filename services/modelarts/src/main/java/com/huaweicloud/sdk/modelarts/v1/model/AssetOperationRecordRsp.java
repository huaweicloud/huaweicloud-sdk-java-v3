package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * **参数解释**：资产操作记录。
 */
public class AssetOperationRecordRsp {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "record_id")

    private String recordId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "project_id")

    private String projectId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "workspace_id")

    private String workspaceId;

    /**
     * **参数解释**：作业类型。 **取值范围**：枚举值: - PRETRAIN: 预训练 - SFT: 全量微调 - RFT: 强化微调 - RLHF: 强化学习 - QUANTIZATION: 量化 - MANUAL-EVALUATION: 人工评测 - AUTO-EVALUATION: 自动评测 - ONLINE-DEPLOY: 在线部署 - EDGE-DEPLOY: 边缘部署 - LORA: LoRA微调 - QLORA: Q-LoRA微调 - DATA-CLEANING: 数据清洗 - DATA-IMPORT: 数据导入 - DATA-ANNOTATION: 数据标注
     */
    public static final class JobTypeEnum {

        /**
         * Enum PRETRAIN for value: "PRETRAIN"
         */
        public static final JobTypeEnum PRETRAIN = new JobTypeEnum("PRETRAIN");

        /**
         * Enum SFT for value: "SFT"
         */
        public static final JobTypeEnum SFT = new JobTypeEnum("SFT");

        /**
         * Enum RFT for value: "RFT"
         */
        public static final JobTypeEnum RFT = new JobTypeEnum("RFT");

        /**
         * Enum RLHF for value: "RLHF"
         */
        public static final JobTypeEnum RLHF = new JobTypeEnum("RLHF");

        /**
         * Enum QUANTIZATION for value: "QUANTIZATION"
         */
        public static final JobTypeEnum QUANTIZATION = new JobTypeEnum("QUANTIZATION");

        /**
         * Enum MANUAL_EVALUATION for value: "MANUAL-EVALUATION"
         */
        public static final JobTypeEnum MANUAL_EVALUATION = new JobTypeEnum("MANUAL-EVALUATION");

        /**
         * Enum AUTO_EVALUATION for value: "AUTO-EVALUATION"
         */
        public static final JobTypeEnum AUTO_EVALUATION = new JobTypeEnum("AUTO-EVALUATION");

        /**
         * Enum ONLINE_DEPLOY for value: "ONLINE-DEPLOY"
         */
        public static final JobTypeEnum ONLINE_DEPLOY = new JobTypeEnum("ONLINE-DEPLOY");

        /**
         * Enum EDGE_DEPLOY for value: "EDGE-DEPLOY"
         */
        public static final JobTypeEnum EDGE_DEPLOY = new JobTypeEnum("EDGE-DEPLOY");

        /**
         * Enum LORA for value: "LORA"
         */
        public static final JobTypeEnum LORA = new JobTypeEnum("LORA");

        /**
         * Enum QLORA for value: "QLORA"
         */
        public static final JobTypeEnum QLORA = new JobTypeEnum("QLORA");

        /**
         * Enum DATA_CLEANING for value: "DATA-CLEANING"
         */
        public static final JobTypeEnum DATA_CLEANING = new JobTypeEnum("DATA-CLEANING");

        /**
         * Enum DATA_IMPORT for value: "DATA-IMPORT"
         */
        public static final JobTypeEnum DATA_IMPORT = new JobTypeEnum("DATA-IMPORT");

        /**
         * Enum DATA_ANNOTATION for value: "DATA-ANNOTATION"
         */
        public static final JobTypeEnum DATA_ANNOTATION = new JobTypeEnum("DATA-ANNOTATION");

        private static final Map<String, JobTypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, JobTypeEnum> createStaticFields() {
            Map<String, JobTypeEnum> map = new HashMap<>();
            map.put("PRETRAIN", PRETRAIN);
            map.put("SFT", SFT);
            map.put("RFT", RFT);
            map.put("RLHF", RLHF);
            map.put("QUANTIZATION", QUANTIZATION);
            map.put("MANUAL-EVALUATION", MANUAL_EVALUATION);
            map.put("AUTO-EVALUATION", AUTO_EVALUATION);
            map.put("ONLINE-DEPLOY", ONLINE_DEPLOY);
            map.put("EDGE-DEPLOY", EDGE_DEPLOY);
            map.put("LORA", LORA);
            map.put("QLORA", QLORA);
            map.put("DATA-CLEANING", DATA_CLEANING);
            map.put("DATA-IMPORT", DATA_IMPORT);
            map.put("DATA-ANNOTATION", DATA_ANNOTATION);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        JobTypeEnum(String value) {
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
        public static JobTypeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new JobTypeEnum(value));
        }

        public static JobTypeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof JobTypeEnum) {
                return this.value.equals(((JobTypeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "job_type")

    private JobTypeEnum jobType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "job_id")

    private String jobId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "job_name")

    private String jobName;

    /**
     * **参数解释**：关联任务状态。 **取值范围**：枚举值: - INIT: 初始化 - RUNNING: 运行中 - STOPPED: 已停止 - FAILED: 失败 - SUCCEED: 成功 - DELETED: 已删除
     */
    public static final class JobStatusEnum {

        /**
         * Enum INIT for value: "INIT"
         */
        public static final JobStatusEnum INIT = new JobStatusEnum("INIT");

        /**
         * Enum RUNNING for value: "RUNNING"
         */
        public static final JobStatusEnum RUNNING = new JobStatusEnum("RUNNING");

        /**
         * Enum STOPPED for value: "STOPPED"
         */
        public static final JobStatusEnum STOPPED = new JobStatusEnum("STOPPED");

        /**
         * Enum FAILED for value: "FAILED"
         */
        public static final JobStatusEnum FAILED = new JobStatusEnum("FAILED");

        /**
         * Enum SUCCEED for value: "SUCCEED"
         */
        public static final JobStatusEnum SUCCEED = new JobStatusEnum("SUCCEED");

        /**
         * Enum DELETED for value: "DELETED"
         */
        public static final JobStatusEnum DELETED = new JobStatusEnum("DELETED");

        private static final Map<String, JobStatusEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, JobStatusEnum> createStaticFields() {
            Map<String, JobStatusEnum> map = new HashMap<>();
            map.put("INIT", INIT);
            map.put("RUNNING", RUNNING);
            map.put("STOPPED", STOPPED);
            map.put("FAILED", FAILED);
            map.put("SUCCEED", SUCCEED);
            map.put("DELETED", DELETED);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        JobStatusEnum(String value) {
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
        public static JobStatusEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new JobStatusEnum(value));
        }

        public static JobStatusEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof JobStatusEnum) {
                return this.value.equals(((JobStatusEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "job_status")

    private JobStatusEnum jobStatus;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "user_id")

    private String userId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "user_name")

    private String userName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_id")

    private String assetId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "service")

    private String service;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_code")

    private String assetCode;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_name")

    private String assetName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_version")

    private String assetVersion;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "created_at")

    private OffsetDateTime createdAt;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "updated_at")

    private OffsetDateTime updatedAt;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "is_deleted")

    private Boolean isDeleted;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "details")

    private String details;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "record_extend_message")

    private String recordExtendMessage;

    public AssetOperationRecordRsp withRecordId(String recordId) {
        this.recordId = recordId;
        return this;
    }

    /**
     * **参数解释**：操作记录ID。 **取值范围**：不涉及。
     * @return recordId
     */
    public String getRecordId() {
        return recordId;
    }

    public void setRecordId(String recordId) {
        this.recordId = recordId;
    }

    public AssetOperationRecordRsp withProjectId(String projectId) {
        this.projectId = projectId;
        return this;
    }

    /**
     * **参数解释**：华为云项目ID，获取方法请参见[获取项目ID和名称](modelarts_03_0147.xml)。 **取值范围**：不涉及。
     * @return projectId
     */
    public String getProjectId() {
        return projectId;
    }

    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    public AssetOperationRecordRsp withWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }

    /**
     * **参数解释**：工作空间ID，[获取方法请参见[查询工作空间列表](ListWorkspace.xml)。]未创建工作空间时默认值为“0”，存在创建并使用的工作空间，以实际取值为准。 **取值范围**：不涉及。
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return workspaceId;
    }

    public void setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
    }

    public AssetOperationRecordRsp withJobType(JobTypeEnum jobType) {
        this.jobType = jobType;
        return this;
    }

    /**
     * **参数解释**：作业类型。 **取值范围**：枚举值: - PRETRAIN: 预训练 - SFT: 全量微调 - RFT: 强化微调 - RLHF: 强化学习 - QUANTIZATION: 量化 - MANUAL-EVALUATION: 人工评测 - AUTO-EVALUATION: 自动评测 - ONLINE-DEPLOY: 在线部署 - EDGE-DEPLOY: 边缘部署 - LORA: LoRA微调 - QLORA: Q-LoRA微调 - DATA-CLEANING: 数据清洗 - DATA-IMPORT: 数据导入 - DATA-ANNOTATION: 数据标注
     * @return jobType
     */
    public JobTypeEnum getJobType() {
        return jobType;
    }

    public void setJobType(JobTypeEnum jobType) {
        this.jobType = jobType;
    }

    public AssetOperationRecordRsp withJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }

    /**
     * **参数解释**：关联任务ID。 **取值范围**：不涉及。
     * @return jobId
     */
    public String getJobId() {
        return jobId;
    }

    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    public AssetOperationRecordRsp withJobName(String jobName) {
        this.jobName = jobName;
        return this;
    }

    /**
     * **参数解释**：关联任务名称。 **取值范围**：不涉及。
     * @return jobName
     */
    public String getJobName() {
        return jobName;
    }

    public void setJobName(String jobName) {
        this.jobName = jobName;
    }

    public AssetOperationRecordRsp withJobStatus(JobStatusEnum jobStatus) {
        this.jobStatus = jobStatus;
        return this;
    }

    /**
     * **参数解释**：关联任务状态。 **取值范围**：枚举值: - INIT: 初始化 - RUNNING: 运行中 - STOPPED: 已停止 - FAILED: 失败 - SUCCEED: 成功 - DELETED: 已删除
     * @return jobStatus
     */
    public JobStatusEnum getJobStatus() {
        return jobStatus;
    }

    public void setJobStatus(JobStatusEnum jobStatus) {
        this.jobStatus = jobStatus;
    }

    public AssetOperationRecordRsp withUserId(String userId) {
        this.userId = userId;
        return this;
    }

    /**
     * **参数解释**：操作用户ID。 **取值范围**：不涉及。
     * @return userId
     */
    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public AssetOperationRecordRsp withUserName(String userName) {
        this.userName = userName;
        return this;
    }

    /**
     * **参数解释**：操作用户的用户名。 **取值范围**：不涉及。
     * @return userName
     */
    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public AssetOperationRecordRsp withAssetId(String assetId) {
        this.assetId = assetId;
        return this;
    }

    /**
     * **参数解释**：资产ID。 **取值范围**：不涉及。
     * @return assetId
     */
    public String getAssetId() {
        return assetId;
    }

    public void setAssetId(String assetId) {
        this.assetId = assetId;
    }

    public AssetOperationRecordRsp withService(String service) {
        this.service = service;
        return this;
    }

    /**
     * **参数解释**：来源服务。 **取值范围**：不涉及。
     * @return service
     */
    public String getService() {
        return service;
    }

    public void setService(String service) {
        this.service = service;
    }

    public AssetOperationRecordRsp withAssetCode(String assetCode) {
        this.assetCode = assetCode;
        return this;
    }

    /**
     * **参数解释**：资产编码。 **取值范围**：不涉及。
     * @return assetCode
     */
    public String getAssetCode() {
        return assetCode;
    }

    public void setAssetCode(String assetCode) {
        this.assetCode = assetCode;
    }

    public AssetOperationRecordRsp withAssetName(String assetName) {
        this.assetName = assetName;
        return this;
    }

    /**
     * **参数解释**：资产名称，支持英文字母，数字，中划线，下划线，点，空格，中文汉字。 **取值范围**：不涉及。
     * @return assetName
     */
    public String getAssetName() {
        return assetName;
    }

    public void setAssetName(String assetName) {
        this.assetName = assetName;
    }

    public AssetOperationRecordRsp withAssetVersion(String assetVersion) {
        this.assetVersion = assetVersion;
        return this;
    }

    /**
     * **参数解释**：资产版本。 **取值范围**：不涉及。
     * @return assetVersion
     */
    public String getAssetVersion() {
        return assetVersion;
    }

    public void setAssetVersion(String assetVersion) {
        this.assetVersion = assetVersion;
    }

    public AssetOperationRecordRsp withCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    /**
     * **参数解释**：操作记录创建时间。
     * @return createdAt
     */
    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public AssetOperationRecordRsp withUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    /**
     * **参数解释**：操作记录更新时间。
     * @return updatedAt
     */
    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public AssetOperationRecordRsp withIsDeleted(Boolean isDeleted) {
        this.isDeleted = isDeleted;
        return this;
    }

    /**
     * **参数解释**：任务是否删除（true: 已删除，false: 未删除）。 **取值范围**：不涉及。
     * @return isDeleted
     */
    public Boolean getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(Boolean isDeleted) {
        this.isDeleted = isDeleted;
    }

    public AssetOperationRecordRsp withDetails(String details) {
        this.details = details;
        return this;
    }

    /**
     * **参数解释**：服务操作详情。 **取值范围**：不涉及。
     * @return details
     */
    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public AssetOperationRecordRsp withRecordExtendMessage(String recordExtendMessage) {
        this.recordExtendMessage = recordExtendMessage;
        return this;
    }

    /**
     * **参数解释**：预留扩展信息字段。 **取值范围**：不涉及。
     * @return recordExtendMessage
     */
    public String getRecordExtendMessage() {
        return recordExtendMessage;
    }

    public void setRecordExtendMessage(String recordExtendMessage) {
        this.recordExtendMessage = recordExtendMessage;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AssetOperationRecordRsp that = (AssetOperationRecordRsp) obj;
        return Objects.equals(this.recordId, that.recordId) && Objects.equals(this.projectId, that.projectId)
            && Objects.equals(this.workspaceId, that.workspaceId) && Objects.equals(this.jobType, that.jobType)
            && Objects.equals(this.jobId, that.jobId) && Objects.equals(this.jobName, that.jobName)
            && Objects.equals(this.jobStatus, that.jobStatus) && Objects.equals(this.userId, that.userId)
            && Objects.equals(this.userName, that.userName) && Objects.equals(this.assetId, that.assetId)
            && Objects.equals(this.service, that.service) && Objects.equals(this.assetCode, that.assetCode)
            && Objects.equals(this.assetName, that.assetName) && Objects.equals(this.assetVersion, that.assetVersion)
            && Objects.equals(this.createdAt, that.createdAt) && Objects.equals(this.updatedAt, that.updatedAt)
            && Objects.equals(this.isDeleted, that.isDeleted) && Objects.equals(this.details, that.details)
            && Objects.equals(this.recordExtendMessage, that.recordExtendMessage);
    }

    @Override
    public int hashCode() {
        return Objects.hash(recordId,
            projectId,
            workspaceId,
            jobType,
            jobId,
            jobName,
            jobStatus,
            userId,
            userName,
            assetId,
            service,
            assetCode,
            assetName,
            assetVersion,
            createdAt,
            updatedAt,
            isDeleted,
            details,
            recordExtendMessage);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class AssetOperationRecordRsp {\n");
        sb.append("    recordId: ").append(toIndentedString(recordId)).append("\n");
        sb.append("    projectId: ").append(toIndentedString(projectId)).append("\n");
        sb.append("    workspaceId: ").append(toIndentedString(workspaceId)).append("\n");
        sb.append("    jobType: ").append(toIndentedString(jobType)).append("\n");
        sb.append("    jobId: ").append(toIndentedString(jobId)).append("\n");
        sb.append("    jobName: ").append(toIndentedString(jobName)).append("\n");
        sb.append("    jobStatus: ").append(toIndentedString(jobStatus)).append("\n");
        sb.append("    userId: ").append(toIndentedString(userId)).append("\n");
        sb.append("    userName: ").append(toIndentedString(userName)).append("\n");
        sb.append("    assetId: ").append(toIndentedString(assetId)).append("\n");
        sb.append("    service: ").append(toIndentedString(service)).append("\n");
        sb.append("    assetCode: ").append(toIndentedString(assetCode)).append("\n");
        sb.append("    assetName: ").append(toIndentedString(assetName)).append("\n");
        sb.append("    assetVersion: ").append(toIndentedString(assetVersion)).append("\n");
        sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
        sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
        sb.append("    isDeleted: ").append(toIndentedString(isDeleted)).append("\n");
        sb.append("    details: ").append(toIndentedString(details)).append("\n");
        sb.append("    recordExtendMessage: ").append(toIndentedString(recordExtendMessage)).append("\n");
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
