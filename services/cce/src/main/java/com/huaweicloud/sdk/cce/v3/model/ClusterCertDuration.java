package com.huaweicloud.sdk.cce.v3.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 集群证书有效期
 */
public class ClusterCertDuration {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "duration")

    private Integer duration;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "expire_at")

    private String expireAt;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "duration_minutes")

    private Integer durationMinutes;

    public ClusterCertDuration withDuration(Integer duration) {
        this.duration = duration;
        return this;
    }

    /**
     * **参数解释：** 集群证书有效时间。 **约束限制：** duration、duration_minutes和expire_at参数至少需要指定一个，参数生效的优先级为：expire_at > duration_minutes > duration。 **取值范围：** -1或[1,1827] > - 最小值为1天，最大值为5年，因此取值范围为1-1827（以天为单位，实际上限取决于5年内闰年的数量，例如5年内存在一个闰年则上限为1826天）； > - 若填-1则为最大值5年。 **默认取值：** 不涉及
     * minimum: -1
     * maximum: 1827
     * @return duration
     */
    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public ClusterCertDuration withExpireAt(String expireAt) {
        this.expireAt = expireAt;
        return this;
    }

    /**
     * **参数解释：** 集群证书到期时间。 **约束限制：** duration、duration_minutes和expire_at参数至少需要指定一个，参数生效的优先级为：expire_at > duration_minutes > duration。 **取值范围：** 证书到期时间须在当前时间后15分钟至5年之间，参数格式为：2025-01-01 16:00:00 +0000 UTC。 **默认取值：** 不涉及
     * @return expireAt
     */
    public String getExpireAt() {
        return expireAt;
    }

    public void setExpireAt(String expireAt) {
        this.expireAt = expireAt;
    }

    public ClusterCertDuration withDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
        return this;
    }

    /**
     * **参数解释：** 集群证书有效时间，单位为分钟。 **约束限制：** duration、duration_minutes和expire_at参数至少需要指定一个，参数生效的优先级为：expire_at > duration_minutes > duration。 **取值范围：** 最小值为15分钟，最大值为5年，因此取值范围为15-2630880（以分钟为单位，实际上限取决于5年内闰年的数量，例如5年内存在一个闰年则上限为2629440分钟）。 **默认取值：** 不涉及
     * minimum: 15
     * maximum: 2630880
     * @return durationMinutes
     */
    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ClusterCertDuration that = (ClusterCertDuration) obj;
        return Objects.equals(this.duration, that.duration) && Objects.equals(this.expireAt, that.expireAt)
            && Objects.equals(this.durationMinutes, that.durationMinutes);
    }

    @Override
    public int hashCode() {
        return Objects.hash(duration, expireAt, durationMinutes);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ClusterCertDuration {\n");
        sb.append("    duration: ").append(toIndentedString(duration)).append("\n");
        sb.append("    expireAt: ").append(toIndentedString(expireAt)).append("\n");
        sb.append("    durationMinutes: ").append(toIndentedString(durationMinutes)).append("\n");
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
