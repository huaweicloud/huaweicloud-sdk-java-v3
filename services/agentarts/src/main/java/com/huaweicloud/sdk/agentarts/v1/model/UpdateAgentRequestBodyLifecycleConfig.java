package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * **参数解释**： 运行时生命周期配置，用于配置空闲会话超时与最大存活时间。整体替换，不传时保持原配置不变。 **约束限制**： 不涉及。 **取值范围**： 不涉及。 **默认取值**： 不涉及。
 */
public class UpdateAgentRequestBodyLifecycleConfig {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "idle_session_timeout_sec")

    private Integer idleSessionTimeoutSec;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "max_alive_time_sec")

    private Integer maxAliveTimeSec;

    public UpdateAgentRequestBodyLifecycleConfig withIdleSessionTimeoutSec(Integer idleSessionTimeoutSec) {
        this.idleSessionTimeoutSec = idleSessionTimeoutSec;
        return this;
    }

    /**
     * **参数解释**： 空闲会话超时（秒）。 **约束限制**： 不涉及。 **取值范围**： null或[60,604800]（含边界，604800秒=7天）。 **默认取值**： 900秒（15分钟）。
     * minimum: 60
     * maximum: 604800
     * @return idleSessionTimeoutSec
     */
    public Integer getIdleSessionTimeoutSec() {
        return idleSessionTimeoutSec;
    }

    public void setIdleSessionTimeoutSec(Integer idleSessionTimeoutSec) {
        this.idleSessionTimeoutSec = idleSessionTimeoutSec;
    }

    public UpdateAgentRequestBodyLifecycleConfig withMaxAliveTimeSec(Integer maxAliveTimeSec) {
        this.maxAliveTimeSec = maxAliveTimeSec;
        return this;
    }

    /**
     * **参数解释**： 最大存活时间（秒）。 **约束限制**： 不涉及。 **取值范围**： null或[60,604800]（含边界，604800秒=7天）。 **默认取值**： 86400秒（24小时）。
     * minimum: 60
     * maximum: 604800
     * @return maxAliveTimeSec
     */
    public Integer getMaxAliveTimeSec() {
        return maxAliveTimeSec;
    }

    public void setMaxAliveTimeSec(Integer maxAliveTimeSec) {
        this.maxAliveTimeSec = maxAliveTimeSec;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UpdateAgentRequestBodyLifecycleConfig that = (UpdateAgentRequestBodyLifecycleConfig) obj;
        return Objects.equals(this.idleSessionTimeoutSec, that.idleSessionTimeoutSec)
            && Objects.equals(this.maxAliveTimeSec, that.maxAliveTimeSec);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idleSessionTimeoutSec, maxAliveTimeSec);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UpdateAgentRequestBodyLifecycleConfig {\n");
        sb.append("    idleSessionTimeoutSec: ").append(toIndentedString(idleSessionTimeoutSec)).append("\n");
        sb.append("    maxAliveTimeSec: ").append(toIndentedString(maxAliveTimeSec)).append("\n");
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
