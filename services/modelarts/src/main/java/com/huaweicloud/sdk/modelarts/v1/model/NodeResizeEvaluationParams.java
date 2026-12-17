package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * 节点规格变更参数
 */
public class NodeResizeEvaluationParams {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "nodePool")

    private String nodePool;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "flavor")

    private String flavor;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "creatingStep")

    private SuperCreatingStep creatingStep;

    public NodeResizeEvaluationParams withNodePool(String nodePool) {
        this.nodePool = nodePool;
        return this;
    }

    /**
     * **参数解释**：节点池id。 **约束限制**：不涉及。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return nodePool
     */
    public String getNodePool() {
        return nodePool;
    }

    public void setNodePool(String nodePool) {
        this.nodePool = nodePool;
    }

    public NodeResizeEvaluationParams withFlavor(String flavor) {
        this.flavor = flavor;
        return this;
    }

    /**
     * **参数解释**：超节点的规格。 **约束限制**：不涉及。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return flavor
     */
    public String getFlavor() {
        return flavor;
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }

    public NodeResizeEvaluationParams withCreatingStep(SuperCreatingStep creatingStep) {
        this.creatingStep = creatingStep;
        return this;
    }

    public NodeResizeEvaluationParams withCreatingStep(Consumer<SuperCreatingStep> creatingStepSetter) {
        if (this.creatingStep == null) {
            this.creatingStep = new SuperCreatingStep();
            creatingStepSetter.accept(this.creatingStep);
        }

        return this;
    }

    /**
     * Get creatingStep
     * @return creatingStep
     */
    public SuperCreatingStep getCreatingStep() {
        return creatingStep;
    }

    public void setCreatingStep(SuperCreatingStep creatingStep) {
        this.creatingStep = creatingStep;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NodeResizeEvaluationParams that = (NodeResizeEvaluationParams) obj;
        return Objects.equals(this.nodePool, that.nodePool) && Objects.equals(this.flavor, that.flavor)
            && Objects.equals(this.creatingStep, that.creatingStep);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nodePool, flavor, creatingStep);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class NodeResizeEvaluationParams {\n");
        sb.append("    nodePool: ").append(toIndentedString(nodePool)).append("\n");
        sb.append("    flavor: ").append(toIndentedString(flavor)).append("\n");
        sb.append("    creatingStep: ").append(toIndentedString(creatingStep)).append("\n");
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
