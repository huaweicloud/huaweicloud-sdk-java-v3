package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释** : 批量操作统一请求体。 **约束限制** : hypernode_ids和node_ids互斥，只能选择其中一种模式。 **取值范围** : 不涉及。 **默认取值** : 不涉及。 
 */
public class BatchOperateNodesRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hypernode_ids")

    private List<String> hypernodeIds = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "node_ids")

    private List<String> nodeIds = null;

    public BatchOperateNodesRequestBody withHypernodeIds(List<String> hypernodeIds) {
        this.hypernodeIds = hypernodeIds;
        return this;
    }

    public BatchOperateNodesRequestBody addHypernodeIdsItem(String hypernodeIdsItem) {
        if (this.hypernodeIds == null) {
            this.hypernodeIds = new ArrayList<>();
        }
        this.hypernodeIds.add(hypernodeIdsItem);
        return this;
    }

    public BatchOperateNodesRequestBody withHypernodeIds(Consumer<List<String>> hypernodeIdsSetter) {
        if (this.hypernodeIds == null) {
            this.hypernodeIds = new ArrayList<>();
        }
        hypernodeIdsSetter.accept(this.hypernodeIds);
        return this;
    }

    /**
     * **参数解释** : 超节点ID列表。 **约束限制** : 单次最多3个，与node_ids互斥。 **取值范围** : 不涉及。 **默认取值** : 不涉及。 
     * @return hypernodeIds
     */
    public List<String> getHypernodeIds() {
        return hypernodeIds;
    }

    public void setHypernodeIds(List<String> hypernodeIds) {
        this.hypernodeIds = hypernodeIds;
    }

    public BatchOperateNodesRequestBody withNodeIds(List<String> nodeIds) {
        this.nodeIds = nodeIds;
        return this;
    }

    public BatchOperateNodesRequestBody addNodeIdsItem(String nodeIdsItem) {
        if (this.nodeIds == null) {
            this.nodeIds = new ArrayList<>();
        }
        this.nodeIds.add(nodeIdsItem);
        return this;
    }

    public BatchOperateNodesRequestBody withNodeIds(Consumer<List<String>> nodeIdsSetter) {
        if (this.nodeIds == null) {
            this.nodeIds = new ArrayList<>();
        }
        nodeIdsSetter.accept(this.nodeIds);
        return this;
    }

    /**
     * **参数解释** : 节点ID列表。 **约束限制** : 单次最多128个，与hypernode_ids互斥。 **取值范围** : 不涉及。 **默认取值** : 不涉及。 
     * @return nodeIds
     */
    public List<String> getNodeIds() {
        return nodeIds;
    }

    public void setNodeIds(List<String> nodeIds) {
        this.nodeIds = nodeIds;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BatchOperateNodesRequestBody that = (BatchOperateNodesRequestBody) obj;
        return Objects.equals(this.hypernodeIds, that.hypernodeIds) && Objects.equals(this.nodeIds, that.nodeIds);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hypernodeIds, nodeIds);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class BatchOperateNodesRequestBody {\n");
        sb.append("    hypernodeIds: ").append(toIndentedString(hypernodeIds)).append("\n");
        sb.append("    nodeIds: ").append(toIndentedString(nodeIds)).append("\n");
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
