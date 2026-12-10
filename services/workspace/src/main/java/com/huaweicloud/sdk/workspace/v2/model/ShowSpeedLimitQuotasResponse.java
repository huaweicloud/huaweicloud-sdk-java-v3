package com.huaweicloud.sdk.workspace.v2.model;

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
public class ShowSpeedLimitQuotasResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "speed_limit_quotas")

    private List<SpeedLimitQuotaItem> speedLimitQuotas = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "count")

    private Integer count;

    public ShowSpeedLimitQuotasResponse withSpeedLimitQuotas(List<SpeedLimitQuotaItem> speedLimitQuotas) {
        this.speedLimitQuotas = speedLimitQuotas;
        return this;
    }

    public ShowSpeedLimitQuotasResponse addSpeedLimitQuotasItem(SpeedLimitQuotaItem speedLimitQuotasItem) {
        if (this.speedLimitQuotas == null) {
            this.speedLimitQuotas = new ArrayList<>();
        }
        this.speedLimitQuotas.add(speedLimitQuotasItem);
        return this;
    }

    public ShowSpeedLimitQuotasResponse withSpeedLimitQuotas(
        Consumer<List<SpeedLimitQuotaItem>> speedLimitQuotasSetter) {
        if (this.speedLimitQuotas == null) {
            this.speedLimitQuotas = new ArrayList<>();
        }
        speedLimitQuotasSetter.accept(this.speedLimitQuotas);
        return this;
    }

    /**
     * 限速配额列表。
     * @return speedLimitQuotas
     */
    public List<SpeedLimitQuotaItem> getSpeedLimitQuotas() {
        return speedLimitQuotas;
    }

    public void setSpeedLimitQuotas(List<SpeedLimitQuotaItem> speedLimitQuotas) {
        this.speedLimitQuotas = speedLimitQuotas;
    }

    public ShowSpeedLimitQuotasResponse withCount(Integer count) {
        this.count = count;
        return this;
    }

    /**
     * 总数
     * minimum: 0
     * maximum: 100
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
        ShowSpeedLimitQuotasResponse that = (ShowSpeedLimitQuotasResponse) obj;
        return Objects.equals(this.speedLimitQuotas, that.speedLimitQuotas) && Objects.equals(this.count, that.count);
    }

    @Override
    public int hashCode() {
        return Objects.hash(speedLimitQuotas, count);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ShowSpeedLimitQuotasResponse {\n");
        sb.append("    speedLimitQuotas: ").append(toIndentedString(speedLimitQuotas)).append("\n");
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
