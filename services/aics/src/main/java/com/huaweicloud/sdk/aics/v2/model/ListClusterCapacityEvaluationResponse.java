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
public class ListClusterCapacityEvaluationResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cluster_capacity_evaluations")

    private List<ClusterCapacityEvaluation> clusterCapacityEvaluations = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "page_info")

    private PageInfo pageInfo;

    public ListClusterCapacityEvaluationResponse withClusterCapacityEvaluations(
        List<ClusterCapacityEvaluation> clusterCapacityEvaluations) {
        this.clusterCapacityEvaluations = clusterCapacityEvaluations;
        return this;
    }

    public ListClusterCapacityEvaluationResponse addClusterCapacityEvaluationsItem(
        ClusterCapacityEvaluation clusterCapacityEvaluationsItem) {
        if (this.clusterCapacityEvaluations == null) {
            this.clusterCapacityEvaluations = new ArrayList<>();
        }
        this.clusterCapacityEvaluations.add(clusterCapacityEvaluationsItem);
        return this;
    }

    public ListClusterCapacityEvaluationResponse withClusterCapacityEvaluations(
        Consumer<List<ClusterCapacityEvaluation>> clusterCapacityEvaluationsSetter) {
        if (this.clusterCapacityEvaluations == null) {
            this.clusterCapacityEvaluations = new ArrayList<>();
        }
        clusterCapacityEvaluationsSetter.accept(this.clusterCapacityEvaluations);
        return this;
    }

    /**
     * **参数解释**: 集群容量评估列表。 **取值范围**: 不涉及。 
     * @return clusterCapacityEvaluations
     */
    public List<ClusterCapacityEvaluation> getClusterCapacityEvaluations() {
        return clusterCapacityEvaluations;
    }

    public void setClusterCapacityEvaluations(List<ClusterCapacityEvaluation> clusterCapacityEvaluations) {
        this.clusterCapacityEvaluations = clusterCapacityEvaluations;
    }

    public ListClusterCapacityEvaluationResponse withPageInfo(PageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }

    public ListClusterCapacityEvaluationResponse withPageInfo(Consumer<PageInfo> pageInfoSetter) {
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
        ListClusterCapacityEvaluationResponse that = (ListClusterCapacityEvaluationResponse) obj;
        return Objects.equals(this.clusterCapacityEvaluations, that.clusterCapacityEvaluations)
            && Objects.equals(this.pageInfo, that.pageInfo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(clusterCapacityEvaluations, pageInfo);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListClusterCapacityEvaluationResponse {\n");
        sb.append("    clusterCapacityEvaluations: ").append(toIndentedString(clusterCapacityEvaluations)).append("\n");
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
