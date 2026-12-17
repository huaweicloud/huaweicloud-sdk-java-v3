package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 节点的驱动状态，GPU或者NPU节点上包含该信息。
 */
public class NodeDriverStatus {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "version")

    private String version;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "phase")

    private String phase;

    public NodeDriverStatus withVersion(String version) {
        this.version = version;
        return this;
    }

    /**
     * **参数解释**：节点上驱动的版本号。 **取值范围**：不涉及。
     * @return version
     */
    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public NodeDriverStatus withPhase(String phase) {
        this.phase = phase;
        return this;
    }

    /**
     * **参数解释**：节点驱动的状态。 **取值范围**：可选值如下： - Pending：等待中，节点驱动等待安装。 - Running：运行中，节点驱动运行中。 - Updating：更新中，节点驱动正在安装或者升级中。 - Abnormal：异常，节点驱动异常。
     * @return phase
     */
    public String getPhase() {
        return phase;
    }

    public void setPhase(String phase) {
        this.phase = phase;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NodeDriverStatus that = (NodeDriverStatus) obj;
        return Objects.equals(this.version, that.version) && Objects.equals(this.phase, that.phase);
    }

    @Override
    public int hashCode() {
        return Objects.hash(version, phase);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class NodeDriverStatus {\n");
        sb.append("    version: ").append(toIndentedString(version)).append("\n");
        sb.append("    phase: ").append(toIndentedString(phase)).append("\n");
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
