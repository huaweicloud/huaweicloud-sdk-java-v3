package com.huaweicloud.sdk.ces.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * Request Object
 */
public class ListSystemMetricMetaRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "language")

    private String language;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "namespace")

    private String namespace;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "dim_name")

    private String dimName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "metric_name")

    private String metricName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "offset")

    private Integer offset;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "limit")

    private Integer limit;

    public ListSystemMetricMetaRequest withLanguage(String language) {
        this.language = language;
        return this;
    }

    /**
     * **参数解释** 语种。 **约束限制** 不涉及。 **取值范围** - zh-cn：中文简体 - en-us：英语 - pt-br：葡萄牙语 - es-us：西班牙语 **默认取值** 不涉及
     * @return language
     */
    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public ListSystemMetricMetaRequest withNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }

    /**
     * **参数解释** 云服务命名空间。 **约束限制** 不涉及 **取值范围** 长度范围[3,32]，以字母开头，中间用\".\"分隔，分隔后每部分以字母开头，由字母、数字、下划线组成。 **默认取值** 不涉及
     * @return namespace
     */
    public String getNamespace() {
        return namespace;
    }

    public void setNamespace(String namespace) {
        this.namespace = namespace;
    }

    public ListSystemMetricMetaRequest withDimName(String dimName) {
        this.dimName = dimName;
        return this;
    }

    /**
     * **参数解释** 维度名，多维度场景时维度名之间逗号分隔，例如：instance_id,node_id。 **约束限制** 不涉及 **取值范围** 多维度用\",\"分隔，只能包含0-9、a-z、A-Z、_、-、#、/、(、)，每个维度的最大长度为32。字符串总长度最小为1，最大为131。 **默认取值** 不涉及
     * @return dimName
     */
    public String getDimName() {
        return dimName;
    }

    public void setDimName(String dimName) {
        this.dimName = dimName;
    }

    public ListSystemMetricMetaRequest withMetricName(String metricName) {
        this.metricName = metricName;
        return this;
    }

    /**
     * **参数解释** 系统指标名。 **约束限制** 不涉及 **取值范围** 长度范围[1,96]，以字母开头，由字母、数字、下划线、中划线组成。 **默认取值** 不涉及
     * @return metricName
     */
    public String getMetricName() {
        return metricName;
    }

    public void setMetricName(String metricName) {
        this.metricName = metricName;
    }

    public ListSystemMetricMetaRequest withOffset(Integer offset) {
        this.offset = offset;
        return this;
    }

    /**
     * **参数解释** 分页偏移量。 **约束限制** 不涉及 **取值范围** 最小值0，最大值999999999。 **默认取值** 0
     * minimum: 0
     * maximum: 999999999
     * @return offset
     */
    public Integer getOffset() {
        return offset;
    }

    public void setOffset(Integer offset) {
        this.offset = offset;
    }

    public ListSystemMetricMetaRequest withLimit(Integer limit) {
        this.limit = limit;
        return this;
    }

    /**
     * **参数解释** 分页大小。 **约束限制** 不涉及。 **取值范围** 在[1,2000]区间内。 **默认取值** 1000
     * minimum: 1
     * maximum: 2000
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
        ListSystemMetricMetaRequest that = (ListSystemMetricMetaRequest) obj;
        return Objects.equals(this.language, that.language) && Objects.equals(this.namespace, that.namespace)
            && Objects.equals(this.dimName, that.dimName) && Objects.equals(this.metricName, that.metricName)
            && Objects.equals(this.offset, that.offset) && Objects.equals(this.limit, that.limit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(language, namespace, dimName, metricName, offset, limit);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListSystemMetricMetaRequest {\n");
        sb.append("    language: ").append(toIndentedString(language)).append("\n");
        sb.append("    namespace: ").append(toIndentedString(namespace)).append("\n");
        sb.append("    dimName: ").append(toIndentedString(dimName)).append("\n");
        sb.append("    metricName: ").append(toIndentedString(metricName)).append("\n");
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
