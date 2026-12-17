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
public class ListClickHouseShardsResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "node_info")

    private List<ClickHouseNodeInfoBody> nodeInfo = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "X-Request-Id")

    private String xRequestId;

    public ListClickHouseShardsResponse withNodeInfo(List<ClickHouseNodeInfoBody> nodeInfo) {
        this.nodeInfo = nodeInfo;
        return this;
    }

    public ListClickHouseShardsResponse addNodeInfoItem(ClickHouseNodeInfoBody nodeInfoItem) {
        if (this.nodeInfo == null) {
            this.nodeInfo = new ArrayList<>();
        }
        this.nodeInfo.add(nodeInfoItem);
        return this;
    }

    public ListClickHouseShardsResponse withNodeInfo(Consumer<List<ClickHouseNodeInfoBody>> nodeInfoSetter) {
        if (this.nodeInfo == null) {
            this.nodeInfo = new ArrayList<>();
        }
        nodeInfoSetter.accept(this.nodeInfo);
        return this;
    }

    /**
     * **参数解释**：逻辑集群节点信息列表。 **约束限制**：不涉及。 **取值范围**：数组元素个数 0-1024。 **默认取值**：不涉及，无数据时返回空数组。
     * @return nodeInfo
     */
    public List<ClickHouseNodeInfoBody> getNodeInfo() {
        return nodeInfo;
    }

    public void setNodeInfo(List<ClickHouseNodeInfoBody> nodeInfo) {
        this.nodeInfo = nodeInfo;
    }

    public ListClickHouseShardsResponse withXRequestId(String xRequestId) {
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
        ListClickHouseShardsResponse that = (ListClickHouseShardsResponse) obj;
        return Objects.equals(this.nodeInfo, that.nodeInfo) && Objects.equals(this.xRequestId, that.xRequestId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nodeInfo, xRequestId);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListClickHouseShardsResponse {\n");
        sb.append("    nodeInfo: ").append(toIndentedString(nodeInfo)).append("\n");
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
