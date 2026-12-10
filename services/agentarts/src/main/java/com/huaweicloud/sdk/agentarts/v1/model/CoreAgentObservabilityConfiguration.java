package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释**： 可观测性配置。 **约束限制**： 不涉及。 **取值范围**： 不涉及。 **默认取值**： 不涉及。
 */
public class CoreAgentObservabilityConfiguration {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "logs")

    private CoreAgentObservabilityConfigurationLogs logs;

    public CoreAgentObservabilityConfiguration withLogs(CoreAgentObservabilityConfigurationLogs logs) {
        this.logs = logs;
        return this;
    }

    public CoreAgentObservabilityConfiguration withLogs(Consumer<CoreAgentObservabilityConfigurationLogs> logsSetter) {
        if (this.logs == null) {
            this.logs = new CoreAgentObservabilityConfigurationLogs();
            logsSetter.accept(this.logs);
        }

        return this;
    }

    /**
     * Get logs
     * @return logs
     */
    public CoreAgentObservabilityConfigurationLogs getLogs() {
        return logs;
    }

    public void setLogs(CoreAgentObservabilityConfigurationLogs logs) {
        this.logs = logs;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CoreAgentObservabilityConfiguration that = (CoreAgentObservabilityConfiguration) obj;
        return Objects.equals(this.logs, that.logs);
    }

    @Override
    public int hashCode() {
        return Objects.hash(logs);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CoreAgentObservabilityConfiguration {\n");
        sb.append("    logs: ").append(toIndentedString(logs)).append("\n");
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
