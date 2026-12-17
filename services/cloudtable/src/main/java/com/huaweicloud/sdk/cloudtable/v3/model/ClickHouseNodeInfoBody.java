package com.huaweicloud.sdk.cloudtable.v3.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * ClickHouse 逻辑集群节点信息响应体。
 */
public class ClickHouseNodeInfoBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "v_cluster_name")

    private String vClusterName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "node_list")

    private List<ClickHouseShardInfoBody> nodeList = null;

    public ClickHouseNodeInfoBody withVClusterName(String vClusterName) {
        this.vClusterName = vClusterName;
        return this;
    }

    /**
     * **参数解释**：ClickHouse 逻辑集群名称。 **约束限制**：不涉及。 **取值范围**：逻辑集群名称，与查询分片信息接口返回的 node_info[].v_cluster_name 一致。 **默认取值**：不涉及。
     * @return vClusterName
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "v_cluster_name")
    public String getVClusterName() {
        return vClusterName;
    }

    public void setVClusterName(String vClusterName) {
        this.vClusterName = vClusterName;
    }

    public ClickHouseNodeInfoBody withNodeList(List<ClickHouseShardInfoBody> nodeList) {
        this.nodeList = nodeList;
        return this;
    }

    public ClickHouseNodeInfoBody addNodeListItem(ClickHouseShardInfoBody nodeListItem) {
        if (this.nodeList == null) {
            this.nodeList = new ArrayList<>();
        }
        this.nodeList.add(nodeListItem);
        return this;
    }

    public ClickHouseNodeInfoBody withNodeList(Consumer<List<ClickHouseShardInfoBody>> nodeListSetter) {
        if (this.nodeList == null) {
            this.nodeList = new ArrayList<>();
        }
        nodeListSetter.accept(this.nodeList);
        return this;
    }

    /**
     * **参数解释**：该逻辑集群下的分片节点列表。 **约束限制**：不涉及。 **取值范围**：数组元素个数 1-1024。 **默认取值**：不涉及。
     * @return nodeList
     */
    public List<ClickHouseShardInfoBody> getNodeList() {
        return nodeList;
    }

    public void setNodeList(List<ClickHouseShardInfoBody> nodeList) {
        this.nodeList = nodeList;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ClickHouseNodeInfoBody that = (ClickHouseNodeInfoBody) obj;
        return Objects.equals(this.vClusterName, that.vClusterName) && Objects.equals(this.nodeList, that.nodeList);
    }

    @Override
    public int hashCode() {
        return Objects.hash(vClusterName, nodeList);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ClickHouseNodeInfoBody {\n");
        sb.append("    vClusterName: ").append(toIndentedString(vClusterName)).append("\n");
        sb.append("    nodeList: ").append(toIndentedString(nodeList)).append("\n");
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
