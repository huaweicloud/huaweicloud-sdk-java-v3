package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * ScheduledEventNodeInfo
 */
public class ScheduledEventNodeInfo {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "node_id")

    private String nodeId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "execute_options")

    private ScheduledEventNodeInfoExecuteOptions executeOptions;

    public ScheduledEventNodeInfo withNodeId(String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    /**
     * **参数解释**: 节点ID，可以从查询节点列表接口的响应中获取。 **取值范围**: UUID格式，[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}。 
     * @return nodeId
     */
    public String getNodeId() {
        return nodeId;
    }

    public void setNodeId(String nodeId) {
        this.nodeId = nodeId;
    }

    public ScheduledEventNodeInfo withExecuteOptions(ScheduledEventNodeInfoExecuteOptions executeOptions) {
        this.executeOptions = executeOptions;
        return this;
    }

    public ScheduledEventNodeInfo withExecuteOptions(
        Consumer<ScheduledEventNodeInfoExecuteOptions> executeOptionsSetter) {
        if (this.executeOptions == null) {
            this.executeOptions = new ScheduledEventNodeInfoExecuteOptions();
            executeOptionsSetter.accept(this.executeOptions);
        }

        return this;
    }

    /**
     * Get executeOptions
     * @return executeOptions
     */
    public ScheduledEventNodeInfoExecuteOptions getExecuteOptions() {
        return executeOptions;
    }

    public void setExecuteOptions(ScheduledEventNodeInfoExecuteOptions executeOptions) {
        this.executeOptions = executeOptions;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ScheduledEventNodeInfo that = (ScheduledEventNodeInfo) obj;
        return Objects.equals(this.nodeId, that.nodeId) && Objects.equals(this.executeOptions, that.executeOptions);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nodeId, executeOptions);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ScheduledEventNodeInfo {\n");
        sb.append("    nodeId: ").append(toIndentedString(nodeId)).append("\n");
        sb.append("    executeOptions: ").append(toIndentedString(executeOptions)).append("\n");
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
