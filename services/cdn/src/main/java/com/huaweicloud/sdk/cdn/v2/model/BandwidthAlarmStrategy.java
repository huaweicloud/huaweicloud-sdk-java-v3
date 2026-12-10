package com.huaweicloud.sdk.cdn.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * **参数解释：** 带宽告警策略，当带宽达到告警阈值时，发送告警通知 **约束限制：** 不涉及
 */
public class BandwidthAlarmStrategy {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "status")

    private String status;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "value")

    private Long value;

    public BandwidthAlarmStrategy withStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * **参数解释：** 带宽告警开关 **约束限制：** 不涉及 **取值范围：** - on: 开启 - off: 关闭  **默认取值：** off: 关闭
     * @return status
     */
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public BandwidthAlarmStrategy withValue(Long value) {
        this.value = value;
        return this;
    }

    /**
     * **参数解释：** 带宽告警阈值，单位：bit/s **约束限制：** - status为on时必填  **取值范围：** 1000000-10000000000000 **默认取值：** 不涉及
     * @return value
     */
    public Long getValue() {
        return value;
    }

    public void setValue(Long value) {
        this.value = value;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BandwidthAlarmStrategy that = (BandwidthAlarmStrategy) obj;
        return Objects.equals(this.status, that.status) && Objects.equals(this.value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(status, value);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class BandwidthAlarmStrategy {\n");
        sb.append("    status: ").append(toIndentedString(status)).append("\n");
        sb.append("    value: ").append(toIndentedString(value)).append("\n");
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
