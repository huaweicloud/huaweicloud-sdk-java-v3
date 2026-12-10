package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 节点健康状态统计
 */
public class ShowNodeHealthSummaryResponseBodyHealthSummary {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "healthy")

    private Integer healthy;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "sub_healthy")

    private Integer subHealthy;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "faulty")

    private Integer faulty;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "maintaining")

    private Integer maintaining;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "total")

    private Integer total;

    public ShowNodeHealthSummaryResponseBodyHealthSummary withHealthy(Integer healthy) {
        this.healthy = healthy;
        return this;
    }

    /**
     * 健康节点数量
     * minimum: 0
     * maximum: 99999999
     * @return healthy
     */
    public Integer getHealthy() {
        return healthy;
    }

    public void setHealthy(Integer healthy) {
        this.healthy = healthy;
    }

    public ShowNodeHealthSummaryResponseBodyHealthSummary withSubHealthy(Integer subHealthy) {
        this.subHealthy = subHealthy;
        return this;
    }

    /**
     * 亚健康节点数量
     * minimum: 0
     * maximum: 99999999
     * @return subHealthy
     */
    public Integer getSubHealthy() {
        return subHealthy;
    }

    public void setSubHealthy(Integer subHealthy) {
        this.subHealthy = subHealthy;
    }

    public ShowNodeHealthSummaryResponseBodyHealthSummary withFaulty(Integer faulty) {
        this.faulty = faulty;
        return this;
    }

    /**
     * 故障节点数量
     * minimum: 0
     * maximum: 99999999
     * @return faulty
     */
    public Integer getFaulty() {
        return faulty;
    }

    public void setFaulty(Integer faulty) {
        this.faulty = faulty;
    }

    public ShowNodeHealthSummaryResponseBodyHealthSummary withMaintaining(Integer maintaining) {
        this.maintaining = maintaining;
        return this;
    }

    /**
     * 运维中节点数量
     * minimum: 0
     * maximum: 99999999
     * @return maintaining
     */
    public Integer getMaintaining() {
        return maintaining;
    }

    public void setMaintaining(Integer maintaining) {
        this.maintaining = maintaining;
    }

    public ShowNodeHealthSummaryResponseBodyHealthSummary withTotal(Integer total) {
        this.total = total;
        return this;
    }

    /**
     * 节点总数
     * minimum: 0
     * maximum: 99999999
     * @return total
     */
    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ShowNodeHealthSummaryResponseBodyHealthSummary that = (ShowNodeHealthSummaryResponseBodyHealthSummary) obj;
        return Objects.equals(this.healthy, that.healthy) && Objects.equals(this.subHealthy, that.subHealthy)
            && Objects.equals(this.faulty, that.faulty) && Objects.equals(this.maintaining, that.maintaining)
            && Objects.equals(this.total, that.total);
    }

    @Override
    public int hashCode() {
        return Objects.hash(healthy, subHealthy, faulty, maintaining, total);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ShowNodeHealthSummaryResponseBodyHealthSummary {\n");
        sb.append("    healthy: ").append(toIndentedString(healthy)).append("\n");
        sb.append("    subHealthy: ").append(toIndentedString(subHealthy)).append("\n");
        sb.append("    faulty: ").append(toIndentedString(faulty)).append("\n");
        sb.append("    maintaining: ").append(toIndentedString(maintaining)).append("\n");
        sb.append("    total: ").append(toIndentedString(total)).append("\n");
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
