package com.huaweicloud.sdk.ces.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * **参数解释**： 云服务指标列表条目，包含云服务指标的详细信息。 
 */
public class MetricItem {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "namespace")

    private String namespace;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "namespace_label")

    private String namespaceLabel;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "dim_name")

    private String dimName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "dim_name_label")

    private String dimNameLabel;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "metric_name")

    private String metricName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "metric_name_label")

    private String metricNameLabel;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "description")

    private String description;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "period")

    private Integer period;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "unit")

    private String unit;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "is_report_continuously")

    private Boolean isReportContinuously;

    public MetricItem withNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }

    /**
     * **参数解释**： 云服务命名空间。 **取值范围**： 字符串类型，长度为3-32个字符。 
     * @return namespace
     */
    public String getNamespace() {
        return namespace;
    }

    public void setNamespace(String namespace) {
        this.namespace = namespace;
    }

    public MetricItem withNamespaceLabel(String namespaceLabel) {
        this.namespaceLabel = namespaceLabel;
        return this;
    }

    /**
     * **参数解释**： 云服务命名空间国际化词条。 **取值范围**： 字符串类型，长度为1-128个字符。 
     * @return namespaceLabel
     */
    public String getNamespaceLabel() {
        return namespaceLabel;
    }

    public void setNamespaceLabel(String namespaceLabel) {
        this.namespaceLabel = namespaceLabel;
    }

    public MetricItem withDimName(String dimName) {
        this.dimName = dimName;
        return this;
    }

    /**
     * **参数解释**： 维度名：多维度场景时,维度名之间逗号分隔，例如：\"instance_id,node_id\"。 **取值范围**： 字符串类型，长度为1-131个字符。 
     * @return dimName
     */
    public String getDimName() {
        return dimName;
    }

    public void setDimName(String dimName) {
        this.dimName = dimName;
    }

    public MetricItem withDimNameLabel(String dimNameLabel) {
        this.dimNameLabel = dimNameLabel;
        return this;
    }

    /**
     * **参数解释**： 维度名国际化词条。 **取值范围**： 字符串类型，长度为1-515个字符。 
     * @return dimNameLabel
     */
    public String getDimNameLabel() {
        return dimNameLabel;
    }

    public void setDimNameLabel(String dimNameLabel) {
        this.dimNameLabel = dimNameLabel;
    }

    public MetricItem withMetricName(String metricName) {
        this.metricName = metricName;
        return this;
    }

    /**
     * **参数解释**： 系统指标名。 **取值范围**： 字符串类型，长度为1-96个字符。 
     * @return metricName
     */
    public String getMetricName() {
        return metricName;
    }

    public void setMetricName(String metricName) {
        this.metricName = metricName;
    }

    public MetricItem withMetricNameLabel(String metricNameLabel) {
        this.metricNameLabel = metricNameLabel;
        return this;
    }

    /**
     * **参数解释**： 系统指标名国际化词条。 **取值范围**： 字符串类型，长度为1-128个字符。 
     * @return metricNameLabel
     */
    public String getMetricNameLabel() {
        return metricNameLabel;
    }

    public void setMetricNameLabel(String metricNameLabel) {
        this.metricNameLabel = metricNameLabel;
    }

    public MetricItem withDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * **参数解释**： 系统指标名国际化描述词条。 **取值范围**： 字符串类型，长度为1-512个字符。 
     * @return description
     */
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public MetricItem withPeriod(Integer period) {
        this.period = period;
        return this;
    }

    /**
     * **参数解释**： 指标上周周期，单位：秒。 **取值范围**： - 5: 5秒 - 10: 10秒 - 30: 30秒 - 60: 60秒 - 240: 240秒 - 300: 300秒 - 600: 600秒 - 900: 900秒 - 1800: 1800秒 
     * minimum: 5
     * maximum: 1800
     * @return period
     */
    public Integer getPeriod() {
        return period;
    }

    public void setPeriod(Integer period) {
        this.period = period;
    }

    public MetricItem withUnit(String unit) {
        this.unit = unit;
        return this;
    }

    /**
     * **参数解释**： 指标单位。 **取值范围**： 字符串类型，长度为0-64个字符。 
     * @return unit
     */
    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public MetricItem withIsReportContinuously(Boolean isReportContinuously) {
        this.isReportContinuously = isReportContinuously;
        return this;
    }

    /**
     * **参数解释**  控制指标是否连续上报。true 表示云服务按照配置的周期连续上报监控指标；false 表示云服务非连续周期上报指标。影响监控图表连续性与告警的实时性。  **取值范围**  - true：按上报周期持续上报指标  - false：非周期上报指标 
     * @return isReportContinuously
     */
    public Boolean getIsReportContinuously() {
        return isReportContinuously;
    }

    public void setIsReportContinuously(Boolean isReportContinuously) {
        this.isReportContinuously = isReportContinuously;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MetricItem that = (MetricItem) obj;
        return Objects.equals(this.namespace, that.namespace)
            && Objects.equals(this.namespaceLabel, that.namespaceLabel) && Objects.equals(this.dimName, that.dimName)
            && Objects.equals(this.dimNameLabel, that.dimNameLabel) && Objects.equals(this.metricName, that.metricName)
            && Objects.equals(this.metricNameLabel, that.metricNameLabel)
            && Objects.equals(this.description, that.description) && Objects.equals(this.period, that.period)
            && Objects.equals(this.unit, that.unit)
            && Objects.equals(this.isReportContinuously, that.isReportContinuously);
    }

    @Override
    public int hashCode() {
        return Objects.hash(namespace,
            namespaceLabel,
            dimName,
            dimNameLabel,
            metricName,
            metricNameLabel,
            description,
            period,
            unit,
            isReportContinuously);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class MetricItem {\n");
        sb.append("    namespace: ").append(toIndentedString(namespace)).append("\n");
        sb.append("    namespaceLabel: ").append(toIndentedString(namespaceLabel)).append("\n");
        sb.append("    dimName: ").append(toIndentedString(dimName)).append("\n");
        sb.append("    dimNameLabel: ").append(toIndentedString(dimNameLabel)).append("\n");
        sb.append("    metricName: ").append(toIndentedString(metricName)).append("\n");
        sb.append("    metricNameLabel: ").append(toIndentedString(metricNameLabel)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
        sb.append("    period: ").append(toIndentedString(period)).append("\n");
        sb.append("    unit: ").append(toIndentedString(unit)).append("\n");
        sb.append("    isReportContinuously: ").append(toIndentedString(isReportContinuously)).append("\n");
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
