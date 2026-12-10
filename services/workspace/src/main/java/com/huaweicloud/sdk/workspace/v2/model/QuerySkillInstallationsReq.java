package com.huaweicloud.sdk.workspace.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 查询技能安装状态请求。
 */
public class QuerySkillInstallationsReq {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "instance_id")

    private String instanceId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "skill_id")

    private String skillId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "package_id")

    private String packageId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "install_status")

    private InstallStatusEnum installStatus;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "start_time")

    private String startTime;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "end_time")

    private String endTime;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "offset")

    private Integer offset;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "limit")

    private Integer limit;

    public QuerySkillInstallationsReq withInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    /**
     * 实例ID，查询该实例上所有技能的安装状态。
     * @return instanceId
     */
    public String getInstanceId() {
        return instanceId;
    }

    public void setInstanceId(String instanceId) {
        this.instanceId = instanceId;
    }

    public QuerySkillInstallationsReq withSkillId(String skillId) {
        this.skillId = skillId;
        return this;
    }

    /**
     * 技能ID，查询该技能在所有实例上的安装状态。
     * @return skillId
     */
    public String getSkillId() {
        return skillId;
    }

    public void setSkillId(String skillId) {
        this.skillId = skillId;
    }

    public QuerySkillInstallationsReq withPackageId(String packageId) {
        this.packageId = packageId;
        return this;
    }

    /**
     * 技能包ID，精确匹配已安装的技能包。
     * @return packageId
     */
    public String getPackageId() {
        return packageId;
    }

    public void setPackageId(String packageId) {
        this.packageId = packageId;
    }

    public QuerySkillInstallationsReq withInstallStatus(InstallStatusEnum installStatus) {
        this.installStatus = installStatus;
        return this;
    }

    /**
     * Get installStatus
     * @return installStatus
     */
    public InstallStatusEnum getInstallStatus() {
        return installStatus;
    }

    public void setInstallStatus(InstallStatusEnum installStatus) {
        this.installStatus = installStatus;
    }

    public QuerySkillInstallationsReq withStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }

    /**
     * 安装时间起始（ISO8601格式，UTC时区，如 2026-05-01T00:00:00Z）。
     * @return startTime
     */
    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public QuerySkillInstallationsReq withEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

    /**
     * 安装时间截止（ISO8601格式，UTC时区，如 2026-05-31T23:59:59Z）。
     * @return endTime
     */
    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public QuerySkillInstallationsReq withOffset(Integer offset) {
        this.offset = offset;
        return this;
    }

    /**
     * 偏移量，默认0。
     * minimum: 0
     * maximum: 2147483647
     * @return offset
     */
    public Integer getOffset() {
        return offset;
    }

    public void setOffset(Integer offset) {
        this.offset = offset;
    }

    public QuerySkillInstallationsReq withLimit(Integer limit) {
        this.limit = limit;
        return this;
    }

    /**
     * 分页大小，默认20，最大100。
     * minimum: 1
     * maximum: 100
     * @return limit
     */
    public Integer getLimit() {
        return limit;
    }

    public void setLimit(Integer limit) {
        this.limit = limit;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        QuerySkillInstallationsReq that = (QuerySkillInstallationsReq) obj;
        return Objects.equals(this.instanceId, that.instanceId) && Objects.equals(this.skillId, that.skillId)
            && Objects.equals(this.packageId, that.packageId) && Objects.equals(this.installStatus, that.installStatus)
            && Objects.equals(this.startTime, that.startTime) && Objects.equals(this.endTime, that.endTime)
            && Objects.equals(this.offset, that.offset) && Objects.equals(this.limit, that.limit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(instanceId, skillId, packageId, installStatus, startTime, endTime, offset, limit);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class QuerySkillInstallationsReq {\n");
        sb.append("    instanceId: ").append(toIndentedString(instanceId)).append("\n");
        sb.append("    skillId: ").append(toIndentedString(skillId)).append("\n");
        sb.append("    packageId: ").append(toIndentedString(packageId)).append("\n");
        sb.append("    installStatus: ").append(toIndentedString(installStatus)).append("\n");
        sb.append("    startTime: ").append(toIndentedString(startTime)).append("\n");
        sb.append("    endTime: ").append(toIndentedString(endTime)).append("\n");
        sb.append("    offset: ").append(toIndentedString(offset)).append("\n");
        sb.append("    limit: ").append(toIndentedString(limit)).append("\n");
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
