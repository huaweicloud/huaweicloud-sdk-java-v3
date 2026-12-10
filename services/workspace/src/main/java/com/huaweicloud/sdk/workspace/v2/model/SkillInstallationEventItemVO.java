package com.huaweicloud.sdk.workspace.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 技能安装事件流水列表项。
 */
public class SkillInstallationEventItemVO {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "id")

    private String id;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "instance_id")

    private String instanceId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "instance_name")

    private String instanceName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "skill_id")

    private String skillId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "display_name")

    private String displayName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "slug")

    private String slug;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "action")

    private String action;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "result")

    private String result;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "from_package_id")

    private String fromPackageId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "from_version")

    private String fromVersion;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "to_package_id")

    private String toPackageId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "version")

    private String version;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "error_message")

    private String errorMessage;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "operated_by")

    private String operatedBy;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "operated_role")

    private String operatedRole;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "operated_at")

    private String operatedAt;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "finished_at")

    private String finishedAt;

    public SkillInstallationEventItemVO withId(String id) {
        this.id = id;
        return this;
    }

    /**
     * 事件ID。
     * @return id
     */
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public SkillInstallationEventItemVO withInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    /**
     * 实例ID。
     * @return instanceId
     */
    public String getInstanceId() {
        return instanceId;
    }

    public void setInstanceId(String instanceId) {
        this.instanceId = instanceId;
    }

    public SkillInstallationEventItemVO withInstanceName(String instanceName) {
        this.instanceName = instanceName;
        return this;
    }

    /**
     * 实例名称。
     * @return instanceName
     */
    public String getInstanceName() {
        return instanceName;
    }

    public void setInstanceName(String instanceName) {
        this.instanceName = instanceName;
    }

    public SkillInstallationEventItemVO withSkillId(String skillId) {
        this.skillId = skillId;
        return this;
    }

    /**
     * 技能ID。
     * @return skillId
     */
    public String getSkillId() {
        return skillId;
    }

    public void setSkillId(String skillId) {
        this.skillId = skillId;
    }

    public SkillInstallationEventItemVO withDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }

    /**
     * 技能名称。
     * @return displayName
     */
    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public SkillInstallationEventItemVO withSlug(String slug) {
        this.slug = slug;
        return this;
    }

    /**
     * 技能slug。
     * @return slug
     */
    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public SkillInstallationEventItemVO withAction(String action) {
        this.action = action;
        return this;
    }

    /**
     * 操作类型：INSTALL/UNINSTALL/UPGRADE/ROLLBACK。
     * @return action
     */
    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public SkillInstallationEventItemVO withResult(String result) {
        this.result = result;
        return this;
    }

    /**
     * 操作结果：SUCCESS/FAILED。
     * @return result
     */
    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public SkillInstallationEventItemVO withFromPackageId(String fromPackageId) {
        this.fromPackageId = fromPackageId;
        return this;
    }

    /**
     * 原技能包ID（升级/回滚时有值）。
     * @return fromPackageId
     */
    public String getFromPackageId() {
        return fromPackageId;
    }

    public void setFromPackageId(String fromPackageId) {
        this.fromPackageId = fromPackageId;
    }

    public SkillInstallationEventItemVO withFromVersion(String fromVersion) {
        this.fromVersion = fromVersion;
        return this;
    }

    /**
     * 原技能包版本号。
     * @return fromVersion
     */
    public String getFromVersion() {
        return fromVersion;
    }

    public void setFromVersion(String fromVersion) {
        this.fromVersion = fromVersion;
    }

    public SkillInstallationEventItemVO withToPackageId(String toPackageId) {
        this.toPackageId = toPackageId;
        return this;
    }

    /**
     * 目标技能包ID。
     * @return toPackageId
     */
    public String getToPackageId() {
        return toPackageId;
    }

    public void setToPackageId(String toPackageId) {
        this.toPackageId = toPackageId;
    }

    public SkillInstallationEventItemVO withVersion(String version) {
        this.version = version;
        return this;
    }

    /**
     * 目标技能包版本号。
     * @return version
     */
    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public SkillInstallationEventItemVO withErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }

    /**
     * 失败时的错误信息。
     * @return errorMessage
     */
    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public SkillInstallationEventItemVO withOperatedBy(String operatedBy) {
        this.operatedBy = operatedBy;
        return this;
    }

    /**
     * 操作人。
     * @return operatedBy
     */
    public String getOperatedBy() {
        return operatedBy;
    }

    public void setOperatedBy(String operatedBy) {
        this.operatedBy = operatedBy;
    }

    public SkillInstallationEventItemVO withOperatedRole(String operatedRole) {
        this.operatedRole = operatedRole;
        return this;
    }

    /**
     * 操作人角色：COMMON/TENANT。
     * @return operatedRole
     */
    public String getOperatedRole() {
        return operatedRole;
    }

    public void setOperatedRole(String operatedRole) {
        this.operatedRole = operatedRole;
    }

    public SkillInstallationEventItemVO withOperatedAt(String operatedAt) {
        this.operatedAt = operatedAt;
        return this;
    }

    /**
     * 操作发起时间（ISO8601格式，UTC时区）。
     * @return operatedAt
     */
    public String getOperatedAt() {
        return operatedAt;
    }

    public void setOperatedAt(String operatedAt) {
        this.operatedAt = operatedAt;
    }

    public SkillInstallationEventItemVO withFinishedAt(String finishedAt) {
        this.finishedAt = finishedAt;
        return this;
    }

    /**
     * 操作完成时间（ISO8601格式，UTC时区）。
     * @return finishedAt
     */
    public String getFinishedAt() {
        return finishedAt;
    }

    public void setFinishedAt(String finishedAt) {
        this.finishedAt = finishedAt;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SkillInstallationEventItemVO that = (SkillInstallationEventItemVO) obj;
        return Objects.equals(this.id, that.id) && Objects.equals(this.instanceId, that.instanceId)
            && Objects.equals(this.instanceName, that.instanceName) && Objects.equals(this.skillId, that.skillId)
            && Objects.equals(this.displayName, that.displayName) && Objects.equals(this.slug, that.slug)
            && Objects.equals(this.action, that.action) && Objects.equals(this.result, that.result)
            && Objects.equals(this.fromPackageId, that.fromPackageId)
            && Objects.equals(this.fromVersion, that.fromVersion) && Objects.equals(this.toPackageId, that.toPackageId)
            && Objects.equals(this.version, that.version) && Objects.equals(this.errorMessage, that.errorMessage)
            && Objects.equals(this.operatedBy, that.operatedBy) && Objects.equals(this.operatedRole, that.operatedRole)
            && Objects.equals(this.operatedAt, that.operatedAt) && Objects.equals(this.finishedAt, that.finishedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id,
            instanceId,
            instanceName,
            skillId,
            displayName,
            slug,
            action,
            result,
            fromPackageId,
            fromVersion,
            toPackageId,
            version,
            errorMessage,
            operatedBy,
            operatedRole,
            operatedAt,
            finishedAt);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class SkillInstallationEventItemVO {\n");
        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    instanceId: ").append(toIndentedString(instanceId)).append("\n");
        sb.append("    instanceName: ").append(toIndentedString(instanceName)).append("\n");
        sb.append("    skillId: ").append(toIndentedString(skillId)).append("\n");
        sb.append("    displayName: ").append(toIndentedString(displayName)).append("\n");
        sb.append("    slug: ").append(toIndentedString(slug)).append("\n");
        sb.append("    action: ").append(toIndentedString(action)).append("\n");
        sb.append("    result: ").append(toIndentedString(result)).append("\n");
        sb.append("    fromPackageId: ").append(toIndentedString(fromPackageId)).append("\n");
        sb.append("    fromVersion: ").append(toIndentedString(fromVersion)).append("\n");
        sb.append("    toPackageId: ").append(toIndentedString(toPackageId)).append("\n");
        sb.append("    version: ").append(toIndentedString(version)).append("\n");
        sb.append("    errorMessage: ").append(toIndentedString(errorMessage)).append("\n");
        sb.append("    operatedBy: ").append(toIndentedString(operatedBy)).append("\n");
        sb.append("    operatedRole: ").append(toIndentedString(operatedRole)).append("\n");
        sb.append("    operatedAt: ").append(toIndentedString(operatedAt)).append("\n");
        sb.append("    finishedAt: ").append(toIndentedString(finishedAt)).append("\n");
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
