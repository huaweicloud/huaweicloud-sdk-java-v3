package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 批量删除pod请求body体
 */
public class BatchDeletePodRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "pod_ids")

    private List<String> podIds = null;

    public BatchDeletePodRequestBody withPodIds(List<String> podIds) {
        this.podIds = podIds;
        return this;
    }

    public BatchDeletePodRequestBody addPodIdsItem(String podIdsItem) {
        if (this.podIds == null) {
            this.podIds = new ArrayList<>();
        }
        this.podIds.add(podIdsItem);
        return this;
    }

    public BatchDeletePodRequestBody withPodIds(Consumer<List<String>> podIdsSetter) {
        if (this.podIds == null) {
            this.podIds = new ArrayList<>();
        }
        podIdsSetter.accept(this.podIds);
        return this;
    }

    /**
     * **参数解释：** 批量删除的pod ID列表。 **约束限制：** 0 < id个数 <= 50。 **取值范围：** 不涉及。 **默认取值：** 不涉及。
     * @return podIds
     */
    public List<String> getPodIds() {
        return podIds;
    }

    public void setPodIds(List<String> podIds) {
        this.podIds = podIds;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BatchDeletePodRequestBody that = (BatchDeletePodRequestBody) obj;
        return Objects.equals(this.podIds, that.podIds);
    }

    @Override
    public int hashCode() {
        return Objects.hash(podIds);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class BatchDeletePodRequestBody {\n");
        sb.append("    podIds: ").append(toIndentedString(podIds)).append("\n");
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
