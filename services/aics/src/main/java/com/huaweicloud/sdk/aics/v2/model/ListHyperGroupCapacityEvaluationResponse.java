package com.huaweicloud.sdk.aics.v2.model;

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
public class ListHyperGroupCapacityEvaluationResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hyper_group_capacity_evaluations")

    private List<HyperGroupCapacityEvaluation> hyperGroupCapacityEvaluations = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "page_info")

    private PageInfo pageInfo;

    public ListHyperGroupCapacityEvaluationResponse withHyperGroupCapacityEvaluations(
        List<HyperGroupCapacityEvaluation> hyperGroupCapacityEvaluations) {
        this.hyperGroupCapacityEvaluations = hyperGroupCapacityEvaluations;
        return this;
    }

    public ListHyperGroupCapacityEvaluationResponse addHyperGroupCapacityEvaluationsItem(
        HyperGroupCapacityEvaluation hyperGroupCapacityEvaluationsItem) {
        if (this.hyperGroupCapacityEvaluations == null) {
            this.hyperGroupCapacityEvaluations = new ArrayList<>();
        }
        this.hyperGroupCapacityEvaluations.add(hyperGroupCapacityEvaluationsItem);
        return this;
    }

    public ListHyperGroupCapacityEvaluationResponse withHyperGroupCapacityEvaluations(
        Consumer<List<HyperGroupCapacityEvaluation>> hyperGroupCapacityEvaluationsSetter) {
        if (this.hyperGroupCapacityEvaluations == null) {
            this.hyperGroupCapacityEvaluations = new ArrayList<>();
        }
        hyperGroupCapacityEvaluationsSetter.accept(this.hyperGroupCapacityEvaluations);
        return this;
    }

    /**
     * **参数解释**: 超节点组容量评估列表。 **取值范围**: 不涉及。 
     * @return hyperGroupCapacityEvaluations
     */
    public List<HyperGroupCapacityEvaluation> getHyperGroupCapacityEvaluations() {
        return hyperGroupCapacityEvaluations;
    }

    public void setHyperGroupCapacityEvaluations(List<HyperGroupCapacityEvaluation> hyperGroupCapacityEvaluations) {
        this.hyperGroupCapacityEvaluations = hyperGroupCapacityEvaluations;
    }

    public ListHyperGroupCapacityEvaluationResponse withPageInfo(PageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }

    public ListHyperGroupCapacityEvaluationResponse withPageInfo(Consumer<PageInfo> pageInfoSetter) {
        if (this.pageInfo == null) {
            this.pageInfo = new PageInfo();
            pageInfoSetter.accept(this.pageInfo);
        }

        return this;
    }

    /**
     * Get pageInfo
     * @return pageInfo
     */
    public PageInfo getPageInfo() {
        return pageInfo;
    }

    public void setPageInfo(PageInfo pageInfo) {
        this.pageInfo = pageInfo;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListHyperGroupCapacityEvaluationResponse that = (ListHyperGroupCapacityEvaluationResponse) obj;
        return Objects.equals(this.hyperGroupCapacityEvaluations, that.hyperGroupCapacityEvaluations)
            && Objects.equals(this.pageInfo, that.pageInfo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hyperGroupCapacityEvaluations, pageInfo);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListHyperGroupCapacityEvaluationResponse {\n");
        sb.append("    hyperGroupCapacityEvaluations: ")
            .append(toIndentedString(hyperGroupCapacityEvaluations))
            .append("\n");
        sb.append("    pageInfo: ").append(toIndentedString(pageInfo)).append("\n");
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
