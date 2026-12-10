package com.huaweicloud.sdk.workspace.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 创建辅助认证策略配置请求
 */
public class CreateAssistAuthMethodConfigRequestBody {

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
    @JsonProperty(value = "apply_objects")

    private List<ApplyObjectsForStrategy> applyObjects = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "description")

    private String description;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enabled")

    private Boolean enabled;

    public CreateAssistAuthMethodConfigRequestBody withName(String name) {
        this.name = name;
        return this;
    }

    /**
     * 策略名称，仅支持中英文字符、数字、- 和 _
     * @return name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CreateAssistAuthMethodConfigRequestBody withPriority(Integer priority) {
        this.priority = priority;
        return this;
    }

    /**
     * 优先级，范围 1-100
     * minimum: 1
     * maximum: 100
     * @return priority
     */
    public Integer getPriority() {
        return priority;
    }

    public void setPriority(Integer priority) {
        this.priority = priority;
    }

    public CreateAssistAuthMethodConfigRequestBody withAuthType(String authType) {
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

    public CreateAssistAuthMethodConfigRequestBody withAccessMode(String accessMode) {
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

    public CreateAssistAuthMethodConfigRequestBody withApplyObjects(List<ApplyObjectsForStrategy> applyObjects) {
        this.applyObjects = applyObjects;
        return this;
    }

    public CreateAssistAuthMethodConfigRequestBody addApplyObjectsItem(ApplyObjectsForStrategy applyObjectsItem) {
        if (this.applyObjects == null) {
            this.applyObjects = new ArrayList<>();
        }
        this.applyObjects.add(applyObjectsItem);
        return this;
    }

    public CreateAssistAuthMethodConfigRequestBody withApplyObjects(
        Consumer<List<ApplyObjectsForStrategy>> applyObjectsSetter) {
        if (this.applyObjects == null) {
            this.applyObjects = new ArrayList<>();
        }
        applyObjectsSetter.accept(this.applyObjects);
        return this;
    }

    /**
     * 要应用的用户/用户组列表。
     * @return applyObjects
     */
    public List<ApplyObjectsForStrategy> getApplyObjects() {
        return applyObjects;
    }

    public void setApplyObjects(List<ApplyObjectsForStrategy> applyObjects) {
        this.applyObjects = applyObjects;
    }

    public CreateAssistAuthMethodConfigRequestBody withDescription(String description) {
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

    public CreateAssistAuthMethodConfigRequestBody withEnabled(Boolean enabled) {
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

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CreateAssistAuthMethodConfigRequestBody that = (CreateAssistAuthMethodConfigRequestBody) obj;
        return Objects.equals(this.name, that.name) && Objects.equals(this.priority, that.priority)
            && Objects.equals(this.authType, that.authType) && Objects.equals(this.accessMode, that.accessMode)
            && Objects.equals(this.applyObjects, that.applyObjects)
            && Objects.equals(this.description, that.description) && Objects.equals(this.enabled, that.enabled);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, priority, authType, accessMode, applyObjects, description, enabled);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CreateAssistAuthMethodConfigRequestBody {\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    priority: ").append(toIndentedString(priority)).append("\n");
        sb.append("    authType: ").append(toIndentedString(authType)).append("\n");
        sb.append("    accessMode: ").append(toIndentedString(accessMode)).append("\n");
        sb.append("    applyObjects: ").append(toIndentedString(applyObjects)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
        sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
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
