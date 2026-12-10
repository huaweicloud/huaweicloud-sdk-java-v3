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
public class ListClusterStatisticsResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "page_info")

    private PageInfo pageInfo;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cluster_statistics")

    private List<ClusterStatistics> clusterStatistics = null;

    public ListClusterStatisticsResponse withPageInfo(PageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }

    public ListClusterStatisticsResponse withPageInfo(Consumer<PageInfo> pageInfoSetter) {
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

    public ListClusterStatisticsResponse withClusterStatistics(List<ClusterStatistics> clusterStatistics) {
        this.clusterStatistics = clusterStatistics;
        return this;
    }

    public ListClusterStatisticsResponse addClusterStatisticsItem(ClusterStatistics clusterStatisticsItem) {
        if (this.clusterStatistics == null) {
            this.clusterStatistics = new ArrayList<>();
        }
        this.clusterStatistics.add(clusterStatisticsItem);
        return this;
    }

    public ListClusterStatisticsResponse withClusterStatistics(
        Consumer<List<ClusterStatistics>> clusterStatisticsSetter) {
        if (this.clusterStatistics == null) {
            this.clusterStatistics = new ArrayList<>();
        }
        clusterStatisticsSetter.accept(this.clusterStatistics);
        return this;
    }

    /**
     * **参数解释**: 集群资源统计信息列表。 **取值范围**: 不涉及 
     * @return clusterStatistics
     */
    public List<ClusterStatistics> getClusterStatistics() {
        return clusterStatistics;
    }

    public void setClusterStatistics(List<ClusterStatistics> clusterStatistics) {
        this.clusterStatistics = clusterStatistics;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListClusterStatisticsResponse that = (ListClusterStatisticsResponse) obj;
        return Objects.equals(this.pageInfo, that.pageInfo)
            && Objects.equals(this.clusterStatistics, that.clusterStatistics);
    }

    @Override
    public int hashCode() {
        return Objects.hash(pageInfo, clusterStatistics);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListClusterStatisticsResponse {\n");
        sb.append("    pageInfo: ").append(toIndentedString(pageInfo)).append("\n");
        sb.append("    clusterStatistics: ").append(toIndentedString(clusterStatistics)).append("\n");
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
