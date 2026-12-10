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
public class ListCapacityEvaluationRequest {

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
    @JsonProperty(value = "availability_zone_id")

    private String availabilityZoneId;

    public ListCapacityEvaluationRequest withMarker(String marker) {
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

    public ListCapacityEvaluationRequest withLimit(Integer limit) {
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

    public ListCapacityEvaluationRequest withHypernodeTypes(List<String> hypernodeTypes) {
        this.hypernodeTypes = hypernodeTypes;
        return this;
    }

    public ListCapacityEvaluationRequest addHypernodeTypesItem(String hypernodeTypesItem) {
        if (this.hypernodeTypes == null) {
            this.hypernodeTypes = new ArrayList<>();
        }
        this.hypernodeTypes.add(hypernodeTypesItem);
        return this;
    }

    public ListCapacityEvaluationRequest withHypernodeTypes(Consumer<List<String>> hypernodeTypesSetter) {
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

    public ListCapacityEvaluationRequest withNodeTypes(List<String> nodeTypes) {
        this.nodeTypes = nodeTypes;
        return this;
    }

    public ListCapacityEvaluationRequest addNodeTypesItem(String nodeTypesItem) {
        if (this.nodeTypes == null) {
            this.nodeTypes = new ArrayList<>();
        }
        this.nodeTypes.add(nodeTypesItem);
        return this;
    }

    public ListCapacityEvaluationRequest withNodeTypes(Consumer<List<String>> nodeTypesSetter) {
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

    public ListCapacityEvaluationRequest withAvailabilityZoneId(String availabilityZoneId) {
        this.availabilityZoneId = availabilityZoneId;
        return this;
    }

    /**
     * **参数解释**: 可用区ID，用于筛选指定可用区的可售情况。 **约束限制**: 不涉及。 **取值范围**: 长度1-64，只能由英文字母、数字及\"_\"、\"-\"、\".\"组成。 **默认取值**: 不涉及。 
     * @return availabilityZoneId
     */
    public String getAvailabilityZoneId() {
        return availabilityZoneId;
    }

    public void setAvailabilityZoneId(String availabilityZoneId) {
        this.availabilityZoneId = availabilityZoneId;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListCapacityEvaluationRequest that = (ListCapacityEvaluationRequest) obj;
        return Objects.equals(this.marker, that.marker) && Objects.equals(this.limit, that.limit)
            && Objects.equals(this.hypernodeTypes, that.hypernodeTypes)
            && Objects.equals(this.nodeTypes, that.nodeTypes)
            && Objects.equals(this.availabilityZoneId, that.availabilityZoneId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(marker, limit, hypernodeTypes, nodeTypes, availabilityZoneId);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListCapacityEvaluationRequest {\n");
        sb.append("    marker: ").append(toIndentedString(marker)).append("\n");
        sb.append("    limit: ").append(toIndentedString(limit)).append("\n");
        sb.append("    hypernodeTypes: ").append(toIndentedString(hypernodeTypes)).append("\n");
        sb.append("    nodeTypes: ").append(toIndentedString(nodeTypes)).append("\n");
        sb.append("    availabilityZoneId: ").append(toIndentedString(availabilityZoneId)).append("\n");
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
