package com.huaweicloud.sdk.cloudtable.v3.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * ClickHouse 分片节点信息响应体。
 */
public class ClickHouseShardInfoBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "first_node_ip")

    private String firstNodeIp;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "first_node_name")

    private String firstNodeName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "first_node_id")

    private String firstNodeId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "second_node_ip")

    private String secondNodeIp;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "second_node_name")

    private String secondNodeName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "second_node_id")

    private String secondNodeId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "last_decommissed_status")

    private String lastDecommissedStatus;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "is_last_decommissed")

    private Boolean isLastDecommissed;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "is_target_node")

    private Boolean isTargetNode;

    public ClickHouseShardInfoBody withFirstNodeIp(String firstNodeIp) {
        this.firstNodeIp = firstNodeIp;
        return this;
    }

    /**
     * **参数解释**：分片第一个节点的 IP。 **约束限制**：不涉及。 **取值范围**：IPv4 点分十进制地址。 **默认取值**：不涉及。
     * @return firstNodeIp
     */
    public String getFirstNodeIp() {
        return firstNodeIp;
    }

    public void setFirstNodeIp(String firstNodeIp) {
        this.firstNodeIp = firstNodeIp;
    }

    public ClickHouseShardInfoBody withFirstNodeName(String firstNodeName) {
        this.firstNodeName = firstNodeName;
        return this;
    }

    /**
     * **参数解释**：分片第一个节点的节点名。 **约束限制**：不涉及。 **取值范围**：长度 1-255 个字符。 **默认取值**：不涉及。
     * @return firstNodeName
     */
    public String getFirstNodeName() {
        return firstNodeName;
    }

    public void setFirstNodeName(String firstNodeName) {
        this.firstNodeName = firstNodeName;
    }

    public ClickHouseShardInfoBody withFirstNodeId(String firstNodeId) {
        this.firstNodeId = firstNodeId;
        return this;
    }

    /**
     * **参数解释**：分片第一个节点的实例ID。 **约束限制**：不涉及。 **取值范围**：长度 1-64 个字符。 **默认取值**：不涉及。
     * @return firstNodeId
     */
    public String getFirstNodeId() {
        return firstNodeId;
    }

    public void setFirstNodeId(String firstNodeId) {
        this.firstNodeId = firstNodeId;
    }

    public ClickHouseShardInfoBody withSecondNodeIp(String secondNodeIp) {
        this.secondNodeIp = secondNodeIp;
        return this;
    }

    /**
     * **参数解释**：分片第二个节点的 IP。 **约束限制**：不涉及。 **取值范围**：IPv4 点分十进制地址。 **默认取值**：不涉及，单副本部署不返回。
     * @return secondNodeIp
     */
    public String getSecondNodeIp() {
        return secondNodeIp;
    }

    public void setSecondNodeIp(String secondNodeIp) {
        this.secondNodeIp = secondNodeIp;
    }

    public ClickHouseShardInfoBody withSecondNodeName(String secondNodeName) {
        this.secondNodeName = secondNodeName;
        return this;
    }

    /**
     * **参数解释**：分片第二个节点的节点名。 **约束限制**：不涉及。 **取值范围**：长度 1-255 个字符。 **默认取值**：不涉及，单副本部署不返回。
     * @return secondNodeName
     */
    public String getSecondNodeName() {
        return secondNodeName;
    }

    public void setSecondNodeName(String secondNodeName) {
        this.secondNodeName = secondNodeName;
    }

    public ClickHouseShardInfoBody withSecondNodeId(String secondNodeId) {
        this.secondNodeId = secondNodeId;
        return this;
    }

    /**
     * **参数解释**：分片第二个节点的实例ID。 **约束限制**：不涉及。 **取值范围**：长度 1-64 个字符。 **默认取值**：不涉及，单副本部署不返回。
     * @return secondNodeId
     */
    public String getSecondNodeId() {
        return secondNodeId;
    }

    public void setSecondNodeId(String secondNodeId) {
        this.secondNodeId = secondNodeId;
    }

    public ClickHouseShardInfoBody withLastDecommissedStatus(String lastDecommissedStatus) {
        this.lastDecommissedStatus = lastDecommissedStatus;
        return this;
    }

    /**
     * **参数解释**：最近一次缩容的状态。 **约束限制**：不涉及。 **取值范围**：100（缩容中）、150（等待校验）、200（缩容成功）、300（缩容失败）。 **默认取值**：不涉及，无缩容记录时为空串。
     * @return lastDecommissedStatus
     */
    public String getLastDecommissedStatus() {
        return lastDecommissedStatus;
    }

    public void setLastDecommissedStatus(String lastDecommissedStatus) {
        this.lastDecommissedStatus = lastDecommissedStatus;
    }

    public ClickHouseShardInfoBody withIsLastDecommissed(Boolean isLastDecommissed) {
        this.isLastDecommissed = isLastDecommissed;
        return this;
    }

    /**
     * **参数解释**：该分片节点是否参与最近一次缩容。 **约束限制**：不涉及。 **取值范围**：true、false。 **默认取值**：false。
     * @return isLastDecommissed
     */
    public Boolean getIsLastDecommissed() {
        return isLastDecommissed;
    }

    public void setIsLastDecommissed(Boolean isLastDecommissed) {
        this.isLastDecommissed = isLastDecommissed;
    }

    public ClickHouseShardInfoBody withIsTargetNode(Boolean isTargetNode) {
        this.isTargetNode = isTargetNode;
        return this;
    }

    /**
     * **参数解释**：该分片节点是否为缩容的目标节点。 **约束限制**：不涉及。 **取值范围**：true、false。 **默认取值**：false。
     * @return isTargetNode
     */
    public Boolean getIsTargetNode() {
        return isTargetNode;
    }

    public void setIsTargetNode(Boolean isTargetNode) {
        this.isTargetNode = isTargetNode;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ClickHouseShardInfoBody that = (ClickHouseShardInfoBody) obj;
        return Objects.equals(this.firstNodeIp, that.firstNodeIp)
            && Objects.equals(this.firstNodeName, that.firstNodeName)
            && Objects.equals(this.firstNodeId, that.firstNodeId)
            && Objects.equals(this.secondNodeIp, that.secondNodeIp)
            && Objects.equals(this.secondNodeName, that.secondNodeName)
            && Objects.equals(this.secondNodeId, that.secondNodeId)
            && Objects.equals(this.lastDecommissedStatus, that.lastDecommissedStatus)
            && Objects.equals(this.isLastDecommissed, that.isLastDecommissed)
            && Objects.equals(this.isTargetNode, that.isTargetNode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstNodeIp,
            firstNodeName,
            firstNodeId,
            secondNodeIp,
            secondNodeName,
            secondNodeId,
            lastDecommissedStatus,
            isLastDecommissed,
            isTargetNode);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ClickHouseShardInfoBody {\n");
        sb.append("    firstNodeIp: ").append(toIndentedString(firstNodeIp)).append("\n");
        sb.append("    firstNodeName: ").append(toIndentedString(firstNodeName)).append("\n");
        sb.append("    firstNodeId: ").append(toIndentedString(firstNodeId)).append("\n");
        sb.append("    secondNodeIp: ").append(toIndentedString(secondNodeIp)).append("\n");
        sb.append("    secondNodeName: ").append(toIndentedString(secondNodeName)).append("\n");
        sb.append("    secondNodeId: ").append(toIndentedString(secondNodeId)).append("\n");
        sb.append("    lastDecommissedStatus: ").append(toIndentedString(lastDecommissedStatus)).append("\n");
        sb.append("    isLastDecommissed: ").append(toIndentedString(isLastDecommissed)).append("\n");
        sb.append("    isTargetNode: ").append(toIndentedString(isTargetNode)).append("\n");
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
