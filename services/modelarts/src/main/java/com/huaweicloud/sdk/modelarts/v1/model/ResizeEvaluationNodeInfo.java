package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * **参数解释**：待扩缩容评估的超节点的信息。 **约束限制**：batchUID不能为空。 **取值范围**：不涉及。 **默认取值**：不涉及。
 */
public class ResizeEvaluationNodeInfo {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "batchUID")

    private String batchUID;

    public ResizeEvaluationNodeInfo withBatchUID(String batchUID) {
        this.batchUID = batchUID;
        return this;
    }

    /**
     * **参数解释**：节点批次ID，批次变更时需要，可以从节点的os.modelarts.node/batch.uid标签中获取。 **约束限制**：不涉及。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return batchUID
     */
    public String getBatchUID() {
        return batchUID;
    }

    public void setBatchUID(String batchUID) {
        this.batchUID = batchUID;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ResizeEvaluationNodeInfo that = (ResizeEvaluationNodeInfo) obj;
        return Objects.equals(this.batchUID, that.batchUID);
    }

    @Override
    public int hashCode() {
        return Objects.hash(batchUID);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ResizeEvaluationNodeInfo {\n");
        sb.append("    batchUID: ").append(toIndentedString(batchUID)).append("\n");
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
