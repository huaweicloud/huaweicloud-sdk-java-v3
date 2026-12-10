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
public class ListNodeHealthResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "node_health")

    private List<NodeHealthView> nodeHealth = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "page_info")

    private PageInfo pageInfo;

    public ListNodeHealthResponse withNodeHealth(List<NodeHealthView> nodeHealth) {
        this.nodeHealth = nodeHealth;
        return this;
    }

    public ListNodeHealthResponse addNodeHealthItem(NodeHealthView nodeHealthItem) {
        if (this.nodeHealth == null) {
            this.nodeHealth = new ArrayList<>();
        }
        this.nodeHealth.add(nodeHealthItem);
        return this;
    }

    public ListNodeHealthResponse withNodeHealth(Consumer<List<NodeHealthView>> nodeHealthSetter) {
        if (this.nodeHealth == null) {
            this.nodeHealth = new ArrayList<>();
        }
        nodeHealthSetter.accept(this.nodeHealth);
        return this;
    }

    /**
     * **参数解释**: 节点健康状态列表。 **取值范围**: 不涉及。 
     * @return nodeHealth
     */
    public List<NodeHealthView> getNodeHealth() {
        return nodeHealth;
    }

    public void setNodeHealth(List<NodeHealthView> nodeHealth) {
        this.nodeHealth = nodeHealth;
    }

    public ListNodeHealthResponse withPageInfo(PageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }

    public ListNodeHealthResponse withPageInfo(Consumer<PageInfo> pageInfoSetter) {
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
        ListNodeHealthResponse that = (ListNodeHealthResponse) obj;
        return Objects.equals(this.nodeHealth, that.nodeHealth) && Objects.equals(this.pageInfo, that.pageInfo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nodeHealth, pageInfo);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListNodeHealthResponse {\n");
        sb.append("    nodeHealth: ").append(toIndentedString(nodeHealth)).append("\n");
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
