package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释**：批量校验超节点可扩缩容到的步长列表请求体 **约束限制**：不涉及。 **取值范围**：不涉及。 **默认取值**：不涉及。
 */
public class BatchResizeEvaluationPoolNodesRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "nodes")

    private List<ResizeEvaluationNodeInfo> nodes = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "source")

    private NodeResizeEvaluationParams source;

    public BatchResizeEvaluationPoolNodesRequestBody withNodes(List<ResizeEvaluationNodeInfo> nodes) {
        this.nodes = nodes;
        return this;
    }

    public BatchResizeEvaluationPoolNodesRequestBody addNodesItem(ResizeEvaluationNodeInfo nodesItem) {
        if (this.nodes == null) {
            this.nodes = new ArrayList<>();
        }
        this.nodes.add(nodesItem);
        return this;
    }

    public BatchResizeEvaluationPoolNodesRequestBody withNodes(Consumer<List<ResizeEvaluationNodeInfo>> nodesSetter) {
        if (this.nodes == null) {
            this.nodes = new ArrayList<>();
        }
        nodesSetter.accept(this.nodes);
        return this;
    }

    /**
     * **参数解释**：待扩缩容评估的超节点信息。 **约束限制**：不涉及。
     * @return nodes
     */
    public List<ResizeEvaluationNodeInfo> getNodes() {
        return nodes;
    }

    public void setNodes(List<ResizeEvaluationNodeInfo> nodes) {
        this.nodes = nodes;
    }

    public BatchResizeEvaluationPoolNodesRequestBody withSource(NodeResizeEvaluationParams source) {
        this.source = source;
        return this;
    }

    public BatchResizeEvaluationPoolNodesRequestBody withSource(Consumer<NodeResizeEvaluationParams> sourceSetter) {
        if (this.source == null) {
            this.source = new NodeResizeEvaluationParams();
            sourceSetter.accept(this.source);
        }

        return this;
    }

    /**
     * Get source
     * @return source
     */
    public NodeResizeEvaluationParams getSource() {
        return source;
    }

    public void setSource(NodeResizeEvaluationParams source) {
        this.source = source;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BatchResizeEvaluationPoolNodesRequestBody that = (BatchResizeEvaluationPoolNodesRequestBody) obj;
        return Objects.equals(this.nodes, that.nodes) && Objects.equals(this.source, that.source);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nodes, source);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class BatchResizeEvaluationPoolNodesRequestBody {\n");
        sb.append("    nodes: ").append(toIndentedString(nodes)).append("\n");
        sb.append("    source: ").append(toIndentedString(source)).append("\n");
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
