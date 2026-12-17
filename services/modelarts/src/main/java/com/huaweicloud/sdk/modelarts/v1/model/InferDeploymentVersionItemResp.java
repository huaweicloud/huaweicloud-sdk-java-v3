package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 部署版本概要信息
 */
public class InferDeploymentVersionItemResp {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "infer_name")

    private String inferName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "version")

    private String version;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "version_status")

    private String versionStatus;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "description")

    private String description;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "create_at")

    private Long createAt;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "update_at")

    private Long updateAt;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "deploy_type")

    private String deployType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "status")

    private String status;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "async_scheduling")

    private Boolean asyncScheduling;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "scheduler_order")

    private String schedulerOrder;

    public InferDeploymentVersionItemResp withInferName(String inferName) {
        this.inferName = inferName;
        return this;
    }

    /**
     * **参数解释：** 部署id。 **取值范围：** 不涉及。
     * @return inferName
     */
    public String getInferName() {
        return inferName;
    }

    public void setInferName(String inferName) {
        this.inferName = inferName;
    }

    public InferDeploymentVersionItemResp withVersion(String version) {
        this.version = version;
        return this;
    }

    /**
     * **参数解释：** 部署版本 **取值范围：** 不涉及。
     * @return version
     */
    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public InferDeploymentVersionItemResp withVersionStatus(String versionStatus) {
        this.versionStatus = versionStatus;
        return this;
    }

    /**
     * **参数解释：** 版本状态 **取值范围：** 不涉及。
     * @return versionStatus
     */
    public String getVersionStatus() {
        return versionStatus;
    }

    public void setVersionStatus(String versionStatus) {
        this.versionStatus = versionStatus;
    }

    public InferDeploymentVersionItemResp withDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * **参数解释：** 版本描述 **取值范围：** 不涉及。
     * @return description
     */
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public InferDeploymentVersionItemResp withCreateAt(Long createAt) {
        this.createAt = createAt;
        return this;
    }

    /**
     * **参数解释：** 创建时间 **取值范围：** 不涉及。
     * @return createAt
     */
    public Long getCreateAt() {
        return createAt;
    }

    public void setCreateAt(Long createAt) {
        this.createAt = createAt;
    }

    public InferDeploymentVersionItemResp withUpdateAt(Long updateAt) {
        this.updateAt = updateAt;
        return this;
    }

    /**
     * **参数解释：** 更新时间 **取值范围：** 不涉及。
     * @return updateAt
     */
    public Long getUpdateAt() {
        return updateAt;
    }

    public void setUpdateAt(Long updateAt) {
        this.updateAt = updateAt;
    }

    public InferDeploymentVersionItemResp withDeployType(String deployType) {
        this.deployType = deployType;
        return this;
    }

    /**
     * **参数解释：** 部署类型。 **取值范围：** - SINGLE：单机单卡。 - MULTI：多机多卡。
     * @return deployType
     */
    public String getDeployType() {
        return deployType;
    }

    public void setDeployType(String deployType) {
        this.deployType = deployType;
    }

    public InferDeploymentVersionItemResp withStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * **参数解释：** 此部署版本号下部署的状态。 **取值范围：** 不涉及。
     * @return status
     */
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public InferDeploymentVersionItemResp withAsyncScheduling(Boolean asyncScheduling) {
        this.asyncScheduling = asyncScheduling;
        return this;
    }

    /**
     * **参数解释：** 资源等待策略开关，true为排队等待，false为立即结束。 **取值范围：** 不涉及。
     * @return asyncScheduling
     */
    public Boolean getAsyncScheduling() {
        return asyncScheduling;
    }

    public void setAsyncScheduling(Boolean asyncScheduling) {
        this.asyncScheduling = asyncScheduling;
    }

    public InferDeploymentVersionItemResp withSchedulerOrder(String schedulerOrder) {
        this.schedulerOrder = schedulerOrder;
        return this;
    }

    /**
     * **参数解释：** 排队序号，有值的时候表示在队列中的排队序号。-1表示排队数量超过20 **取值范围：** 不涉及。
     * @return schedulerOrder
     */
    public String getSchedulerOrder() {
        return schedulerOrder;
    }

    public void setSchedulerOrder(String schedulerOrder) {
        this.schedulerOrder = schedulerOrder;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        InferDeploymentVersionItemResp that = (InferDeploymentVersionItemResp) obj;
        return Objects.equals(this.inferName, that.inferName) && Objects.equals(this.version, that.version)
            && Objects.equals(this.versionStatus, that.versionStatus)
            && Objects.equals(this.description, that.description) && Objects.equals(this.createAt, that.createAt)
            && Objects.equals(this.updateAt, that.updateAt) && Objects.equals(this.deployType, that.deployType)
            && Objects.equals(this.status, that.status) && Objects.equals(this.asyncScheduling, that.asyncScheduling)
            && Objects.equals(this.schedulerOrder, that.schedulerOrder);
    }

    @Override
    public int hashCode() {
        return Objects.hash(inferName,
            version,
            versionStatus,
            description,
            createAt,
            updateAt,
            deployType,
            status,
            asyncScheduling,
            schedulerOrder);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class InferDeploymentVersionItemResp {\n");
        sb.append("    inferName: ").append(toIndentedString(inferName)).append("\n");
        sb.append("    version: ").append(toIndentedString(version)).append("\n");
        sb.append("    versionStatus: ").append(toIndentedString(versionStatus)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
        sb.append("    createAt: ").append(toIndentedString(createAt)).append("\n");
        sb.append("    updateAt: ").append(toIndentedString(updateAt)).append("\n");
        sb.append("    deployType: ").append(toIndentedString(deployType)).append("\n");
        sb.append("    status: ").append(toIndentedString(status)).append("\n");
        sb.append("    asyncScheduling: ").append(toIndentedString(asyncScheduling)).append("\n");
        sb.append("    schedulerOrder: ").append(toIndentedString(schedulerOrder)).append("\n");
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
