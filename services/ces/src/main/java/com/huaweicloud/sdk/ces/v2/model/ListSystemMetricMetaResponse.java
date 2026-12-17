package com.huaweicloud.sdk.ces.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.huaweicloud.sdk.core.SdkResponse;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Response Object
 */
public class ListSystemMetricMetaResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "system_metrics")

    private List<MetricItem> systemMetrics = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "count")

    private Integer count;

    public ListSystemMetricMetaResponse withSystemMetrics(List<MetricItem> systemMetrics) {
        this.systemMetrics = systemMetrics;
        return this;
    }

    public ListSystemMetricMetaResponse addSystemMetricsItem(MetricItem systemMetricsItem) {
        if (this.systemMetrics == null) {
            this.systemMetrics = new ArrayList<>();
        }
        this.systemMetrics.add(systemMetricsItem);
        return this;
    }

    public ListSystemMetricMetaResponse withSystemMetrics(Consumer<List<MetricItem>> systemMetricsSetter) {
        if (this.systemMetrics == null) {
            this.systemMetrics = new ArrayList<>();
        }
        systemMetricsSetter.accept(this.systemMetrics);
        return this;
    }

    /**
     * **参数解释**： 云服务指标列表条目，包含云服务指标的详细信息。 
     * @return systemMetrics
     */
    public List<MetricItem> getSystemMetrics() {
        return systemMetrics;
    }

    public void setSystemMetrics(List<MetricItem> systemMetrics) {
        this.systemMetrics = systemMetrics;
    }

    public ListSystemMetricMetaResponse withCount(Integer count) {
        this.count = count;
        return this;
    }

    /**
     * **参数解释**： 记录总数。 
     * minimum: 0
     * maximum: 999999999
     * @return count
     */
    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListSystemMetricMetaResponse that = (ListSystemMetricMetaResponse) obj;
        return Objects.equals(this.systemMetrics, that.systemMetrics) && Objects.equals(this.count, that.count);
    }

    @Override
    public int hashCode() {
        return Objects.hash(systemMetrics, count);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListSystemMetricMetaResponse {\n");
        sb.append("    systemMetrics: ").append(toIndentedString(systemMetrics)).append("\n");
        sb.append("    count: ").append(toIndentedString(count)).append("\n");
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
