package com.huaweicloud.sdk.cloudtable.v3.model;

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
public class ListClusterInstancesResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cluster_instance_details")

    private List<ClusterInstanceDetail> clusterInstanceDetails = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "X-Request-Id")

    private String xRequestId;

    public ListClusterInstancesResponse withClusterInstanceDetails(List<ClusterInstanceDetail> clusterInstanceDetails) {
        this.clusterInstanceDetails = clusterInstanceDetails;
        return this;
    }

    public ListClusterInstancesResponse addClusterInstanceDetailsItem(
        ClusterInstanceDetail clusterInstanceDetailsItem) {
        if (this.clusterInstanceDetails == null) {
            this.clusterInstanceDetails = new ArrayList<>();
        }
        this.clusterInstanceDetails.add(clusterInstanceDetailsItem);
        return this;
    }

    public ListClusterInstancesResponse withClusterInstanceDetails(
        Consumer<List<ClusterInstanceDetail>> clusterInstanceDetailsSetter) {
        if (this.clusterInstanceDetails == null) {
            this.clusterInstanceDetails = new ArrayList<>();
        }
        clusterInstanceDetailsSetter.accept(this.clusterInstanceDetails);
        return this;
    }

    /**
     * **参数解释**：集群实例明细列表。 **约束限制**：不涉及。 **取值范围**：数组元素个数 0-1024。 **默认取值**：不涉及，无实例时返回空数组。
     * @return clusterInstanceDetails
     */
    public List<ClusterInstanceDetail> getClusterInstanceDetails() {
        return clusterInstanceDetails;
    }

    public void setClusterInstanceDetails(List<ClusterInstanceDetail> clusterInstanceDetails) {
        this.clusterInstanceDetails = clusterInstanceDetails;
    }

    public ListClusterInstancesResponse withXRequestId(String xRequestId) {
        this.xRequestId = xRequestId;
        return this;
    }

    /**
     * Get xRequestId
     * @return xRequestId
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "X-Request-Id")
    public String getXRequestId() {
        return xRequestId;
    }

    public void setXRequestId(String xRequestId) {
        this.xRequestId = xRequestId;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListClusterInstancesResponse that = (ListClusterInstancesResponse) obj;
        return Objects.equals(this.clusterInstanceDetails, that.clusterInstanceDetails)
            && Objects.equals(this.xRequestId, that.xRequestId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(clusterInstanceDetails, xRequestId);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListClusterInstancesResponse {\n");
        sb.append("    clusterInstanceDetails: ").append(toIndentedString(clusterInstanceDetails)).append("\n");
        sb.append("    xRequestId: ").append(toIndentedString(xRequestId)).append("\n");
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
