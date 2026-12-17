package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释**：超节点可选的目标规格步长信息。 **约束限制**：不涉及。 **取值范围**：不涉及。 **默认取值**：不涉及。
 */
public class NodeResizeEvaluationTargetCreatingStepTemplate {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "flavor")

    private String flavor;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "creatingSteps")

    private List<SuperCreatingStep> creatingSteps = null;

    public NodeResizeEvaluationTargetCreatingStepTemplate withFlavor(String flavor) {
        this.flavor = flavor;
        return this;
    }

    /**
     * **参数解释**：超节点的规格。 **取值范围**：不涉及。
     * @return flavor
     */
    public String getFlavor() {
        return flavor;
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }

    public NodeResizeEvaluationTargetCreatingStepTemplate withCreatingSteps(List<SuperCreatingStep> creatingSteps) {
        this.creatingSteps = creatingSteps;
        return this;
    }

    public NodeResizeEvaluationTargetCreatingStepTemplate addCreatingStepsItem(SuperCreatingStep creatingStepsItem) {
        if (this.creatingSteps == null) {
            this.creatingSteps = new ArrayList<>();
        }
        this.creatingSteps.add(creatingStepsItem);
        return this;
    }

    public NodeResizeEvaluationTargetCreatingStepTemplate withCreatingSteps(
        Consumer<List<SuperCreatingStep>> creatingStepsSetter) {
        if (this.creatingSteps == null) {
            this.creatingSteps = new ArrayList<>();
        }
        creatingStepsSetter.accept(this.creatingSteps);
        return this;
    }

    /**
     * **参数解释**：超节点的步长信息。
     * @return creatingSteps
     */
    public List<SuperCreatingStep> getCreatingSteps() {
        return creatingSteps;
    }

    public void setCreatingSteps(List<SuperCreatingStep> creatingSteps) {
        this.creatingSteps = creatingSteps;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NodeResizeEvaluationTargetCreatingStepTemplate that = (NodeResizeEvaluationTargetCreatingStepTemplate) obj;
        return Objects.equals(this.flavor, that.flavor) && Objects.equals(this.creatingSteps, that.creatingSteps);
    }

    @Override
    public int hashCode() {
        return Objects.hash(flavor, creatingSteps);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class NodeResizeEvaluationTargetCreatingStepTemplate {\n");
        sb.append("    flavor: ").append(toIndentedString(flavor)).append("\n");
        sb.append("    creatingSteps: ").append(toIndentedString(creatingSteps)).append("\n");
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
