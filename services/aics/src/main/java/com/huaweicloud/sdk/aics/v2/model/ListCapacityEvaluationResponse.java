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
public class ListCapacityEvaluationResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "capacity_evaluations")

    private List<CapacityEvaluation> capacityEvaluations = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "page_info")

    private PageInfo pageInfo;

    public ListCapacityEvaluationResponse withCapacityEvaluations(List<CapacityEvaluation> capacityEvaluations) {
        this.capacityEvaluations = capacityEvaluations;
        return this;
    }

    public ListCapacityEvaluationResponse addCapacityEvaluationsItem(CapacityEvaluation capacityEvaluationsItem) {
        if (this.capacityEvaluations == null) {
            this.capacityEvaluations = new ArrayList<>();
        }
        this.capacityEvaluations.add(capacityEvaluationsItem);
        return this;
    }

    public ListCapacityEvaluationResponse withCapacityEvaluations(
        Consumer<List<CapacityEvaluation>> capacityEvaluationsSetter) {
        if (this.capacityEvaluations == null) {
            this.capacityEvaluations = new ArrayList<>();
        }
        capacityEvaluationsSetter.accept(this.capacityEvaluations);
        return this;
    }

    /**
     * **参数解释**: 容量评估列表。 **取值范围**: 不涉及。 
     * @return capacityEvaluations
     */
    public List<CapacityEvaluation> getCapacityEvaluations() {
        return capacityEvaluations;
    }

    public void setCapacityEvaluations(List<CapacityEvaluation> capacityEvaluations) {
        this.capacityEvaluations = capacityEvaluations;
    }

    public ListCapacityEvaluationResponse withPageInfo(PageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }

    public ListCapacityEvaluationResponse withPageInfo(Consumer<PageInfo> pageInfoSetter) {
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
        ListCapacityEvaluationResponse that = (ListCapacityEvaluationResponse) obj;
        return Objects.equals(this.capacityEvaluations, that.capacityEvaluations)
            && Objects.equals(this.pageInfo, that.pageInfo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(capacityEvaluations, pageInfo);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListCapacityEvaluationResponse {\n");
        sb.append("    capacityEvaluations: ").append(toIndentedString(capacityEvaluations)).append("\n");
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
