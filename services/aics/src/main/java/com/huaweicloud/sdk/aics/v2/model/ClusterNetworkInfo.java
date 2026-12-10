package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 集群网络信息
 */
public class ClusterNetworkInfo {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cluster_network_interface_count")

    private Integer clusterNetworkInterfaceCount;

    public ClusterNetworkInfo withClusterNetworkInterfaceCount(Integer clusterNetworkInterfaceCount) {
        this.clusterNetworkInterfaceCount = clusterNetworkInterfaceCount;
        return this;
    }

    /**
     * **参数解释**: 参数面网络接口数量。该参数用于描述NPU集群参数面通信的网络接口数量，影响NPU集群间的通信带宽。 **取值范围**: 0-1024。 
     * minimum: 0
     * maximum: 1024
     * @return clusterNetworkInterfaceCount
     */
    public Integer getClusterNetworkInterfaceCount() {
        return clusterNetworkInterfaceCount;
    }

    public void setClusterNetworkInterfaceCount(Integer clusterNetworkInterfaceCount) {
        this.clusterNetworkInterfaceCount = clusterNetworkInterfaceCount;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ClusterNetworkInfo that = (ClusterNetworkInfo) obj;
        return Objects.equals(this.clusterNetworkInterfaceCount, that.clusterNetworkInterfaceCount);
    }

    @Override
    public int hashCode() {
        return Objects.hash(clusterNetworkInterfaceCount);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ClusterNetworkInfo {\n");
        sb.append("    clusterNetworkInterfaceCount: ")
            .append(toIndentedString(clusterNetworkInterfaceCount))
            .append("\n");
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
