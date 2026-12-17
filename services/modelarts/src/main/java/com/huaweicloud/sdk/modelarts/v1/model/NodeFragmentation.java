package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 资源池/节点池内的NPU/GPU节点碎片统计。
 */
public class NodeFragmentation {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "totalNodes")

    private Integer totalNodes;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "partiallyAllocatedNodes")

    private Integer partiallyAllocatedNodes;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "idleNodes")

    private Integer idleNodes;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "fullyAllocatedNodes")

    private Integer fullyAllocatedNodes;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "totalCards")

    private String totalCards;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "usedCards")

    private String usedCards;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "fragmentCards")

    private String fragmentCards;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "idleNodeCards")

    private String idleNodeCards;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "nodePool")

    private String nodePool;

    public NodeFragmentation withTotalNodes(Integer totalNodes) {
        this.totalNodes = totalNodes;
        return this;
    }

    /**
     * 参与统计的节点总数（含NPU/GPU卡的节点）。
     * @return totalNodes
     */
    public Integer getTotalNodes() {
        return totalNodes;
    }

    public void setTotalNodes(Integer totalNodes) {
        this.totalNodes = totalNodes;
    }

    public NodeFragmentation withPartiallyAllocatedNodes(Integer partiallyAllocatedNodes) {
        this.partiallyAllocatedNodes = partiallyAllocatedNodes;
        return this;
    }

    /**
     * 部分NPU/GPU被占用节点数。
     * @return partiallyAllocatedNodes
     */
    public Integer getPartiallyAllocatedNodes() {
        return partiallyAllocatedNodes;
    }

    public void setPartiallyAllocatedNodes(Integer partiallyAllocatedNodes) {
        this.partiallyAllocatedNodes = partiallyAllocatedNodes;
    }

    public NodeFragmentation withIdleNodes(Integer idleNodes) {
        this.idleNodes = idleNodes;
        return this;
    }

    /**
     * 完整资源节点数（全部卡未用）。
     * @return idleNodes
     */
    public Integer getIdleNodes() {
        return idleNodes;
    }

    public void setIdleNodes(Integer idleNodes) {
        this.idleNodes = idleNodes;
    }

    public NodeFragmentation withFullyAllocatedNodes(Integer fullyAllocatedNodes) {
        this.fullyAllocatedNodes = fullyAllocatedNodes;
        return this;
    }

    /**
     * 卡被全部使用的节点。
     * @return fullyAllocatedNodes
     */
    public Integer getFullyAllocatedNodes() {
        return fullyAllocatedNodes;
    }

    public void setFullyAllocatedNodes(Integer fullyAllocatedNodes) {
        this.fullyAllocatedNodes = fullyAllocatedNodes;
    }

    public NodeFragmentation withTotalCards(String totalCards) {
        this.totalCards = totalCards;
        return this;
    }

    /**
     * 总NPU/GPU卡数。
     * @return totalCards
     */
    public String getTotalCards() {
        return totalCards;
    }

    public void setTotalCards(String totalCards) {
        this.totalCards = totalCards;
    }

    public NodeFragmentation withUsedCards(String usedCards) {
        this.usedCards = usedCards;
        return this;
    }

    /**
     * 已用NPU/GPU卡数。
     * @return usedCards
     */
    public String getUsedCards() {
        return usedCards;
    }

    public void setUsedCards(String usedCards) {
        this.usedCards = usedCards;
    }

    public NodeFragmentation withFragmentCards(String fragmentCards) {
        this.fragmentCards = fragmentCards;
        return this;
    }

    /**
     * 碎片NPU/GPU卡数，节点上使用部分NPU/GPU卡，剩余未使用的卡计入碎片卡数，节点未被使用NPU/GPU的情况不计入碎片卡数。
     * @return fragmentCards
     */
    public String getFragmentCards() {
        return fragmentCards;
    }

    public void setFragmentCards(String fragmentCards) {
        this.fragmentCards = fragmentCards;
    }

    public NodeFragmentation withIdleNodeCards(String idleNodeCards) {
        this.idleNodeCards = idleNodeCards;
        return this;
    }

    /**
     * 完全空闲节点上的全部物理卡。
     * @return idleNodeCards
     */
    public String getIdleNodeCards() {
        return idleNodeCards;
    }

    public void setIdleNodeCards(String idleNodeCards) {
        this.idleNodeCards = idleNodeCards;
    }

    public NodeFragmentation withNodePool(String nodePool) {
        this.nodePool = nodePool;
        return this;
    }

    /**
     * 节点池名称。
     * @return nodePool
     */
    public String getNodePool() {
        return nodePool;
    }

    public void setNodePool(String nodePool) {
        this.nodePool = nodePool;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NodeFragmentation that = (NodeFragmentation) obj;
        return Objects.equals(this.totalNodes, that.totalNodes)
            && Objects.equals(this.partiallyAllocatedNodes, that.partiallyAllocatedNodes)
            && Objects.equals(this.idleNodes, that.idleNodes)
            && Objects.equals(this.fullyAllocatedNodes, that.fullyAllocatedNodes)
            && Objects.equals(this.totalCards, that.totalCards) && Objects.equals(this.usedCards, that.usedCards)
            && Objects.equals(this.fragmentCards, that.fragmentCards)
            && Objects.equals(this.idleNodeCards, that.idleNodeCards) && Objects.equals(this.nodePool, that.nodePool);
    }

    @Override
    public int hashCode() {
        return Objects.hash(totalNodes,
            partiallyAllocatedNodes,
            idleNodes,
            fullyAllocatedNodes,
            totalCards,
            usedCards,
            fragmentCards,
            idleNodeCards,
            nodePool);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class NodeFragmentation {\n");
        sb.append("    totalNodes: ").append(toIndentedString(totalNodes)).append("\n");
        sb.append("    partiallyAllocatedNodes: ").append(toIndentedString(partiallyAllocatedNodes)).append("\n");
        sb.append("    idleNodes: ").append(toIndentedString(idleNodes)).append("\n");
        sb.append("    fullyAllocatedNodes: ").append(toIndentedString(fullyAllocatedNodes)).append("\n");
        sb.append("    totalCards: ").append(toIndentedString(totalCards)).append("\n");
        sb.append("    usedCards: ").append(toIndentedString(usedCards)).append("\n");
        sb.append("    fragmentCards: ").append(toIndentedString(fragmentCards)).append("\n");
        sb.append("    idleNodeCards: ").append(toIndentedString(idleNodeCards)).append("\n");
        sb.append("    nodePool: ").append(toIndentedString(nodePool)).append("\n");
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
