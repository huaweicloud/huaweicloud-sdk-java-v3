package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * **参数解释**: 集群下的资源统计信息。 **约束限制**: 不涉及。 
 */
public class ClusterStatistics {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cluster_id")

    private String clusterId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hypernode_count")

    private Integer hypernodeCount;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hypernode_node_count")

    private Integer hypernodeNodeCount;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "faulty_hypernode_node_count")

    private Integer faultyHypernodeNodeCount;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "node_count")

    private Integer nodeCount;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "faulty_node_count")

    private Integer faultyNodeCount;

    public ClusterStatistics withClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    /**
     * **参数解释**: 集群唯一标识UUID。 **取值范围**: UUID格式，[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}。 
     * @return clusterId
     */
    public String getClusterId() {
        return clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
    }

    public ClusterStatistics withHypernodeCount(Integer hypernodeCount) {
        this.hypernodeCount = hypernodeCount;
        return this;
    }

    /**
     * **参数解释**: 集群下的超节点数量。 **取值范围**: 不涉及。 **默认取值**: 不涉及。 
     * @return hypernodeCount
     */
    public Integer getHypernodeCount() {
        return hypernodeCount;
    }

    public void setHypernodeCount(Integer hypernodeCount) {
        this.hypernodeCount = hypernodeCount;
    }

    public ClusterStatistics withHypernodeNodeCount(Integer hypernodeNodeCount) {
        this.hypernodeNodeCount = hypernodeNodeCount;
        return this;
    }

    /**
     * **参数解释**: 集群下超节点包含的子节点数量。 **取值范围**: 不涉及。 **默认取值**: 不涉及。 
     * @return hypernodeNodeCount
     */
    public Integer getHypernodeNodeCount() {
        return hypernodeNodeCount;
    }

    public void setHypernodeNodeCount(Integer hypernodeNodeCount) {
        this.hypernodeNodeCount = hypernodeNodeCount;
    }

    public ClusterStatistics withFaultyHypernodeNodeCount(Integer faultyHypernodeNodeCount) {
        this.faultyHypernodeNodeCount = faultyHypernodeNodeCount;
        return this;
    }

    /**
     * **参数解释**: 集群下超节点包含的故障子节点数量。 **取值范围**: 不涉及。 **默认取值**: 不涉及。 
     * @return faultyHypernodeNodeCount
     */
    public Integer getFaultyHypernodeNodeCount() {
        return faultyHypernodeNodeCount;
    }

    public void setFaultyHypernodeNodeCount(Integer faultyHypernodeNodeCount) {
        this.faultyHypernodeNodeCount = faultyHypernodeNodeCount;
    }

    public ClusterStatistics withNodeCount(Integer nodeCount) {
        this.nodeCount = nodeCount;
        return this;
    }

    /**
     * **参数解释**: 集群下的单计算节点数量。 **取值范围**: 不涉及。 **默认取值**: 不涉及。 
     * @return nodeCount
     */
    public Integer getNodeCount() {
        return nodeCount;
    }

    public void setNodeCount(Integer nodeCount) {
        this.nodeCount = nodeCount;
    }

    public ClusterStatistics withFaultyNodeCount(Integer faultyNodeCount) {
        this.faultyNodeCount = faultyNodeCount;
        return this;
    }

    /**
     * **参数解释**: 集群下的故障单计算节点数量。 **取值范围**: 不涉及。 **默认取值**: 不涉及。 
     * @return faultyNodeCount
     */
    public Integer getFaultyNodeCount() {
        return faultyNodeCount;
    }

    public void setFaultyNodeCount(Integer faultyNodeCount) {
        this.faultyNodeCount = faultyNodeCount;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ClusterStatistics that = (ClusterStatistics) obj;
        return Objects.equals(this.clusterId, that.clusterId)
            && Objects.equals(this.hypernodeCount, that.hypernodeCount)
            && Objects.equals(this.hypernodeNodeCount, that.hypernodeNodeCount)
            && Objects.equals(this.faultyHypernodeNodeCount, that.faultyHypernodeNodeCount)
            && Objects.equals(this.nodeCount, that.nodeCount)
            && Objects.equals(this.faultyNodeCount, that.faultyNodeCount);
    }

    @Override
    public int hashCode() {
        return Objects
            .hash(clusterId, hypernodeCount, hypernodeNodeCount, faultyHypernodeNodeCount, nodeCount, faultyNodeCount);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ClusterStatistics {\n");
        sb.append("    clusterId: ").append(toIndentedString(clusterId)).append("\n");
        sb.append("    hypernodeCount: ").append(toIndentedString(hypernodeCount)).append("\n");
        sb.append("    hypernodeNodeCount: ").append(toIndentedString(hypernodeNodeCount)).append("\n");
        sb.append("    faultyHypernodeNodeCount: ").append(toIndentedString(faultyHypernodeNodeCount)).append("\n");
        sb.append("    nodeCount: ").append(toIndentedString(nodeCount)).append("\n");
        sb.append("    faultyNodeCount: ").append(toIndentedString(faultyNodeCount)).append("\n");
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
