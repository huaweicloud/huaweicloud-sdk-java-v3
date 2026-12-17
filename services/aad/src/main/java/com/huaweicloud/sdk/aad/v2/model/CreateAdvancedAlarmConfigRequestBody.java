package com.huaweicloud.sdk.aad.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 创建高级告警通知配置信息
 */
public class CreateAdvancedAlarmConfigRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "is_enabled")

    private Boolean isEnabled;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enterprise_project_id")

    private String enterpriseProjectId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "name")

    private String name;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "topic_urn")

    private String topicUrn;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "is_notify_ddos")

    private Boolean isNotifyDdos;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "is_notify_blackhole")

    private Boolean isNotifyBlackhole;

    public CreateAdvancedAlarmConfigRequestBody withIsEnabled(Boolean isEnabled) {
        this.isEnabled = isEnabled;
        return this;
    }

    /**
     * 是否开启，默认开启
     * @return isEnabled
     */
    public Boolean getIsEnabled() {
        return isEnabled;
    }

    public void setIsEnabled(Boolean isEnabled) {
        this.isEnabled = isEnabled;
    }

    public CreateAdvancedAlarmConfigRequestBody withEnterpriseProjectId(String enterpriseProjectId) {
        this.enterpriseProjectId = enterpriseProjectId;
        return this;
    }

    /**
     * 企业项目id
     * @return enterpriseProjectId
     */
    public String getEnterpriseProjectId() {
        return enterpriseProjectId;
    }

    public void setEnterpriseProjectId(String enterpriseProjectId) {
        this.enterpriseProjectId = enterpriseProjectId;
    }

    public CreateAdvancedAlarmConfigRequestBody withName(String name) {
        this.name = name;
        return this;
    }

    /**
     * 告警通知配置名称，只能由数字、字母、中划线、下划线和英文句点组成,且不能超过64个字符长度。
     * @return name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CreateAdvancedAlarmConfigRequestBody withTopicUrn(String topicUrn) {
        this.topicUrn = topicUrn;
        return this;
    }

    /**
     * topic
     * @return topicUrn
     */
    public String getTopicUrn() {
        return topicUrn;
    }

    public void setTopicUrn(String topicUrn) {
        this.topicUrn = topicUrn;
    }

    public CreateAdvancedAlarmConfigRequestBody withIsNotifyDdos(Boolean isNotifyDdos) {
        this.isNotifyDdos = isNotifyDdos;
        return this;
    }

    /**
     * ddos攻击事件是否通知
     * @return isNotifyDdos
     */
    public Boolean getIsNotifyDdos() {
        return isNotifyDdos;
    }

    public void setIsNotifyDdos(Boolean isNotifyDdos) {
        this.isNotifyDdos = isNotifyDdos;
    }

    public CreateAdvancedAlarmConfigRequestBody withIsNotifyBlackhole(Boolean isNotifyBlackhole) {
        this.isNotifyBlackhole = isNotifyBlackhole;
        return this;
    }

    /**
     * 黑洞事件是否通知
     * @return isNotifyBlackhole
     */
    public Boolean getIsNotifyBlackhole() {
        return isNotifyBlackhole;
    }

    public void setIsNotifyBlackhole(Boolean isNotifyBlackhole) {
        this.isNotifyBlackhole = isNotifyBlackhole;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CreateAdvancedAlarmConfigRequestBody that = (CreateAdvancedAlarmConfigRequestBody) obj;
        return Objects.equals(this.isEnabled, that.isEnabled)
            && Objects.equals(this.enterpriseProjectId, that.enterpriseProjectId)
            && Objects.equals(this.name, that.name) && Objects.equals(this.topicUrn, that.topicUrn)
            && Objects.equals(this.isNotifyDdos, that.isNotifyDdos)
            && Objects.equals(this.isNotifyBlackhole, that.isNotifyBlackhole);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isEnabled, enterpriseProjectId, name, topicUrn, isNotifyDdos, isNotifyBlackhole);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CreateAdvancedAlarmConfigRequestBody {\n");
        sb.append("    isEnabled: ").append(toIndentedString(isEnabled)).append("\n");
        sb.append("    enterpriseProjectId: ").append(toIndentedString(enterpriseProjectId)).append("\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    topicUrn: ").append(toIndentedString(topicUrn)).append("\n");
        sb.append("    isNotifyDdos: ").append(toIndentedString(isNotifyDdos)).append("\n");
        sb.append("    isNotifyBlackhole: ").append(toIndentedString(isNotifyBlackhole)).append("\n");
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
