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
public class BatchDeleteInferDeploymentPodResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "total")

    private Integer total;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "success_count")

    private Integer successCount;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "failure_count")

    private Integer failureCount;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "success_items")

    private List<BatchDeletePodSuccessItem> successItems = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "failure_items")

    private List<BatchDeletePodFailureItem> failureItems = null;

    public BatchDeleteInferDeploymentPodResponse withTotal(Integer total) {
        this.total = total;
        return this;
    }

    /**
     * **参数解释：** 删除的Pod总数。 **约束限制：** 不涉及。 **取值范围：** [1, 50]。 **默认取值：** 不涉及。
     * minimum: 1
     * maximum: 50
     * @return total
     */
    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    public BatchDeleteInferDeploymentPodResponse withSuccessCount(Integer successCount) {
        this.successCount = successCount;
        return this;
    }

    /**
     * **参数解释：** 删除成功的Pod数。 **约束限制：** 不涉及。 **取值范围：** [0, 50]。 **默认取值：** 不涉及。
     * minimum: 0
     * maximum: 50
     * @return successCount
     */
    public Integer getSuccessCount() {
        return successCount;
    }

    public void setSuccessCount(Integer successCount) {
        this.successCount = successCount;
    }

    public BatchDeleteInferDeploymentPodResponse withFailureCount(Integer failureCount) {
        this.failureCount = failureCount;
        return this;
    }

    /**
     * **参数解释：** 删除失败的Pod数。 **约束限制：** 不涉及。 **取值范围：** [0, 50]。 **默认取值：** 不涉及。
     * minimum: 0
     * maximum: 50
     * @return failureCount
     */
    public Integer getFailureCount() {
        return failureCount;
    }

    public void setFailureCount(Integer failureCount) {
        this.failureCount = failureCount;
    }

    public BatchDeleteInferDeploymentPodResponse withSuccessItems(List<BatchDeletePodSuccessItem> successItems) {
        this.successItems = successItems;
        return this;
    }

    public BatchDeleteInferDeploymentPodResponse addSuccessItemsItem(BatchDeletePodSuccessItem successItemsItem) {
        if (this.successItems == null) {
            this.successItems = new ArrayList<>();
        }
        this.successItems.add(successItemsItem);
        return this;
    }

    public BatchDeleteInferDeploymentPodResponse withSuccessItems(
        Consumer<List<BatchDeletePodSuccessItem>> successItemsSetter) {
        if (this.successItems == null) {
            this.successItems = new ArrayList<>();
        }
        successItemsSetter.accept(this.successItems);
        return this;
    }

    /**
     * **参数解释：** 删除成功的pod ID列表。 **约束限制：** 不涉及。 **取值范围：** 不涉及。 **默认取值：** 不涉及。
     * @return successItems
     */
    public List<BatchDeletePodSuccessItem> getSuccessItems() {
        return successItems;
    }

    public void setSuccessItems(List<BatchDeletePodSuccessItem> successItems) {
        this.successItems = successItems;
    }

    public BatchDeleteInferDeploymentPodResponse withFailureItems(List<BatchDeletePodFailureItem> failureItems) {
        this.failureItems = failureItems;
        return this;
    }

    public BatchDeleteInferDeploymentPodResponse addFailureItemsItem(BatchDeletePodFailureItem failureItemsItem) {
        if (this.failureItems == null) {
            this.failureItems = new ArrayList<>();
        }
        this.failureItems.add(failureItemsItem);
        return this;
    }

    public BatchDeleteInferDeploymentPodResponse withFailureItems(
        Consumer<List<BatchDeletePodFailureItem>> failureItemsSetter) {
        if (this.failureItems == null) {
            this.failureItems = new ArrayList<>();
        }
        failureItemsSetter.accept(this.failureItems);
        return this;
    }

    /**
     * **参数解释：** 删除失败的pod ID列表。 **约束限制：** 不涉及。 **取值范围：** 不涉及。 **默认取值：** 不涉及。
     * @return failureItems
     */
    public List<BatchDeletePodFailureItem> getFailureItems() {
        return failureItems;
    }

    public void setFailureItems(List<BatchDeletePodFailureItem> failureItems) {
        this.failureItems = failureItems;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BatchDeleteInferDeploymentPodResponse that = (BatchDeleteInferDeploymentPodResponse) obj;
        return Objects.equals(this.total, that.total) && Objects.equals(this.successCount, that.successCount)
            && Objects.equals(this.failureCount, that.failureCount)
            && Objects.equals(this.successItems, that.successItems)
            && Objects.equals(this.failureItems, that.failureItems);
    }

    @Override
    public int hashCode() {
        return Objects.hash(total, successCount, failureCount, successItems, failureItems);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class BatchDeleteInferDeploymentPodResponse {\n");
        sb.append("    total: ").append(toIndentedString(total)).append("\n");
        sb.append("    successCount: ").append(toIndentedString(successCount)).append("\n");
        sb.append("    failureCount: ").append(toIndentedString(failureCount)).append("\n");
        sb.append("    successItems: ").append(toIndentedString(successItems)).append("\n");
        sb.append("    failureItems: ").append(toIndentedString(failureItems)).append("\n");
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
