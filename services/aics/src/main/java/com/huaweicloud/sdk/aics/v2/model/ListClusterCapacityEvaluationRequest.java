package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Request Object
 */
public class ListClusterCapacityEvaluationRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "marker")

    private String marker;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "limit")

    private Integer limit;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hypernode_types")

    private List<String> hypernodeTypes = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "node_types")

    private List<String> nodeTypes = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cluster_id")

    private String clusterId;

    public ListClusterCapacityEvaluationRequest withMarker(String marker) {
        this.marker = marker;
        return this;
    }

    /**
     * **参数解释**: 分页标记，本次请求获取该标记后的资源，base64编码。 **约束限制**: 不涉及。 **取值范围**: 不涉及。 **默认取值**: 不涉及。 
     * @return marker
     */
    public String getMarker() {
        return marker;
    }

    public void setMarker(String marker) {
        this.marker = marker;
    }

    public ListClusterCapacityEvaluationRequest withLimit(Integer limit) {
        this.limit = limit;
        return this;
    }

    /**
     * **参数解释**: 分页查询单页记录数量。 **约束限制**: 不涉及。 **取值范围**: 1-10。 **默认取值**: 10。 
     * minimum: 1
     * maximum: 10
     * @return limit
     */
    public Integer getLimit() {
        return limit;
    }

    public void setLimit(Integer limit) {
        this.limit = limit;
    }

    public ListClusterCapacityEvaluationRequest withHypernodeTypes(List<String> hypernodeTypes) {
        this.hypernodeTypes = hypernodeTypes;
        return this;
    }

    public ListClusterCapacityEvaluationRequest addHypernodeTypesItem(String hypernodeTypesItem) {
        if (this.hypernodeTypes == null) {
            this.hypernodeTypes = new ArrayList<>();
        }
        this.hypernodeTypes.add(hypernodeTypesItem);
        return this;
    }

    public ListClusterCapacityEvaluationRequest withHypernodeTypes(Consumer<List<String>> hypernodeTypesSetter) {
        if (this.hypernodeTypes == null) {
            this.hypernodeTypes = new ArrayList<>();
        }
        hypernodeTypesSetter.accept(this.hypernodeTypes);
        return this;
    }

    /**
     * **参数解释**: 超节点规格列表，用于筛选指定规格的可售情况。可从查询超节点类型列表接口获取。 **约束限制**: 最多10个规格。与node_types互斥，两者只能传其中一个，不能同时传也不能都不传。 **取值范围**: 长度1-64，只能由英文字母、数字及\"_\"、\"-\"、\".\"组成。 **默认取值**: 不涉及。 
     * @return hypernodeTypes
     */
    public List<String> getHypernodeTypes() {
        return hypernodeTypes;
    }

    public void setHypernodeTypes(List<String> hypernodeTypes) {
        this.hypernodeTypes = hypernodeTypes;
    }

    public ListClusterCapacityEvaluationRequest withNodeTypes(List<String> nodeTypes) {
        this.nodeTypes = nodeTypes;
        return this;
    }

    public ListClusterCapacityEvaluationRequest addNodeTypesItem(String nodeTypesItem) {
        if (this.nodeTypes == null) {
            this.nodeTypes = new ArrayList<>();
        }
        this.nodeTypes.add(nodeTypesItem);
        return this;
    }

    public ListClusterCapacityEvaluationRequest withNodeTypes(Consumer<List<String>> nodeTypesSetter) {
        if (this.nodeTypes == null) {
            this.nodeTypes = new ArrayList<>();
        }
        nodeTypesSetter.accept(this.nodeTypes);
        return this;
    }

    /**
     * **参数解释**: 节点规格列表，用于筛选指定规格的可售情况。 **约束限制**: 最多10个规格。与hypernode_types互斥，两者只能传其中一个，不能同时传也不能都不传。 **取值范围**: 长度1-64，只能由英文字母、数字及\"_\"、\"-\"、\".\"组成。 **默认取值**: 不涉及。 
     * @return nodeTypes
     */
    public List<String> getNodeTypes() {
        return nodeTypes;
    }

    public void setNodeTypes(List<String> nodeTypes) {
        this.nodeTypes = nodeTypes;
    }

    public ListClusterCapacityEvaluationRequest withClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    /**
     * **参数解释**: 集群ID，用于筛选指定集群的可售情况。可从查询集群列表接口获取。 **约束限制**: 不涉及。 **取值范围**: UUID格式，[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}。 **默认取值**: 不涉及。 
     * @return clusterId
     */
    public String getClusterId() {
        return clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListClusterCapacityEvaluationRequest that = (ListClusterCapacityEvaluationRequest) obj;
        return Objects.equals(this.marker, that.marker) && Objects.equals(this.limit, that.limit)
            && Objects.equals(this.hypernodeTypes, that.hypernodeTypes)
            && Objects.equals(this.nodeTypes, that.nodeTypes) && Objects.equals(this.clusterId, that.clusterId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(marker, limit, hypernodeTypes, nodeTypes, clusterId);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListClusterCapacityEvaluationRequest {\n");
        sb.append("    marker: ").append(toIndentedString(marker)).append("\n");
        sb.append("    limit: ").append(toIndentedString(limit)).append("\n");
        sb.append("    hypernodeTypes: ").append(toIndentedString(hypernodeTypes)).append("\n");
        sb.append("    nodeTypes: ").append(toIndentedString(nodeTypes)).append("\n");
        sb.append("    clusterId: ").append(toIndentedString(clusterId)).append("\n");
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
