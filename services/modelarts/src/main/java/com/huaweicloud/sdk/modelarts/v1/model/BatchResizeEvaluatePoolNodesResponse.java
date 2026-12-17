package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.huaweicloud.sdk.core.SdkResponse;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Response Object
 */
public class BatchResizeEvaluatePoolNodesResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "targets")

    private List<NodeResizeEvaluationTargetCreatingStepTemplate> targets = null;

    public BatchResizeEvaluatePoolNodesResponse withTargets(
        List<NodeResizeEvaluationTargetCreatingStepTemplate> targets) {
        this.targets = targets;
        return this;
    }

    public BatchResizeEvaluatePoolNodesResponse addTargetsItem(
        NodeResizeEvaluationTargetCreatingStepTemplate targetsItem) {
        if (this.targets == null) {
            this.targets = new ArrayList<>();
        }
        this.targets.add(targetsItem);
        return this;
    }

    public BatchResizeEvaluatePoolNodesResponse withTargets(
        Consumer<List<NodeResizeEvaluationTargetCreatingStepTemplate>> targetsSetter) {
        if (this.targets == null) {
            this.targets = new ArrayList<>();
        }
        targetsSetter.accept(this.targets);
        return this;
    }

    /**
     * **参数解释**：当前超节点可以纵向扩缩容到的资源规格步长列表。
     * @return targets
     */
    public List<NodeResizeEvaluationTargetCreatingStepTemplate> getTargets() {
        return targets;
    }

    public void setTargets(List<NodeResizeEvaluationTargetCreatingStepTemplate> targets) {
        this.targets = targets;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BatchResizeEvaluatePoolNodesResponse that = (BatchResizeEvaluatePoolNodesResponse) obj;
        return Objects.equals(this.targets, that.targets);
    }

    @Override
    public int hashCode() {
        return Objects.hash(targets);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class BatchResizeEvaluatePoolNodesResponse {\n");
        sb.append("    targets: ").append(toIndentedString(targets)).append("\n");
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
