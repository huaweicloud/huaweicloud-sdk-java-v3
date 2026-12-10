package com.huaweicloud.sdk.workspace.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 辅助认证策略
 */
public class AssistAuthConfigStrategy {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "config_id")

    private String configId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "name")

    private String name;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "priority")

    private Integer priority;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "auth_type")

    private String authType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "access_mode")

    private String accessMode;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "description")

    private String description;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enabled")

    private Boolean enabled;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "object_count")

    private Integer objectCount;

    public AssistAuthConfigStrategy withConfigId(String configId) {
        this.configId = configId;
        return this;
    }

    /**
     * 策略ID
     * @return configId
     */
    public String getConfigId() {
        return configId;
    }

    public void setConfigId(String configId) {
        this.configId = configId;
    }

    public AssistAuthConfigStrategy withName(String name) {
        this.name = name;
        return this;
    }

    /**
     * 策略名称
     * @return name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public AssistAuthConfigStrategy withPriority(Integer priority) {
        this.priority = priority;
        return this;
    }

    /**
     * 优先级
     * minimum: 1
     * maximum: 999
     * @return priority
     */
    public Integer getPriority() {
        return priority;
    }

    public void setPriority(Integer priority) {
        this.priority = priority;
    }

    public AssistAuthConfigStrategy withAuthType(String authType) {
        this.authType = authType;
        return this;
    }

    /**
     * 认证类型。 - NONE：无辅助认证 - OTP：OTP辅助认证 - RADIUS_GATEWAY：一步法RADIUS辅助认证 - RADIUS：RADIUS辅助认证 - SMS_MFA：短信MFA辅助认证
     * @return authType
     */
    public String getAuthType() {
        return authType;
    }

    public void setAuthType(String authType) {
        this.authType = authType;
    }

    public AssistAuthConfigStrategy withAccessMode(String accessMode) {
        this.accessMode = accessMode;
        return this;
    }

    /**
     * 接入模式 - INTERNET：互联网接入 - DEDICATED：专线接入 - BOTH: 全部
     * @return accessMode
     */
    public String getAccessMode() {
        return accessMode;
    }

    public void setAccessMode(String accessMode) {
        this.accessMode = accessMode;
    }

    public AssistAuthConfigStrategy withDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * 策略描述
     * @return description
     */
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public AssistAuthConfigStrategy withEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    /**
     * 是否启用
     * @return enabled
     */
    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public AssistAuthConfigStrategy withObjectCount(Integer objectCount) {
        this.objectCount = objectCount;
        return this;
    }

    /**
     * 应用对象数量
     * minimum: 1
     * maximum: 255
     * @return objectCount
     */
    public Integer getObjectCount() {
        return objectCount;
    }

    public void setObjectCount(Integer objectCount) {
        this.objectCount = objectCount;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AssistAuthConfigStrategy that = (AssistAuthConfigStrategy) obj;
        return Objects.equals(this.configId, that.configId) && Objects.equals(this.name, that.name)
            && Objects.equals(this.priority, that.priority) && Objects.equals(this.authType, that.authType)
            && Objects.equals(this.accessMode, that.accessMode) && Objects.equals(this.description, that.description)
            && Objects.equals(this.enabled, that.enabled) && Objects.equals(this.objectCount, that.objectCount);
    }

    @Override
    public int hashCode() {
        return Objects.hash(configId, name, priority, authType, accessMode, description, enabled, objectCount);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class AssistAuthConfigStrategy {\n");
        sb.append("    configId: ").append(toIndentedString(configId)).append("\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    priority: ").append(toIndentedString(priority)).append("\n");
        sb.append("    authType: ").append(toIndentedString(authType)).append("\n");
        sb.append("    accessMode: ").append(toIndentedString(accessMode)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
        sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
        sb.append("    objectCount: ").append(toIndentedString(objectCount)).append("\n");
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
