package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Request Object
 */
public class ListNodeHealthRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cluster_id")

    private String clusterId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "limit")

    private Integer limit;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "marker")

    private String marker;

    /**
     * **参数解释**: 节点类别。 **约束限制**: 不涉及。 **取值范围**:  - NODE：单节点（非超节点下节点）。 - HYPERNODE_NODE：超节点下的节点。  **默认取值**: 不传则查询所有类别。 
     */
    public static final class NodeCategoryEnum {

        /**
         * Enum NODE for value: "NODE"
         */
        public static final NodeCategoryEnum NODE = new NodeCategoryEnum("NODE");

        /**
         * Enum HYPERNODE_NODE for value: "HYPERNODE_NODE"
         */
        public static final NodeCategoryEnum HYPERNODE_NODE = new NodeCategoryEnum("HYPERNODE_NODE");

        private static final Map<String, NodeCategoryEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, NodeCategoryEnum> createStaticFields() {
            Map<String, NodeCategoryEnum> map = new HashMap<>();
            map.put("NODE", NODE);
            map.put("HYPERNODE_NODE", HYPERNODE_NODE);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        NodeCategoryEnum(String value) {
            this.value = value;
        }

        @JsonValue
        public String getValue() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        @JsonCreator
        public static NodeCategoryEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new NodeCategoryEnum(value));
        }

        public static NodeCategoryEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof NodeCategoryEnum) {
                return this.value.equals(((NodeCategoryEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "node_category")

    private NodeCategoryEnum nodeCategory;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hypernode_id")

    private String hypernodeId;

    public ListNodeHealthRequest withClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    /**
     * **参数解释**: 集群唯一标识UUID。查询指定集群下节点的健康状态。 **约束限制**: 不涉及。 **取值范围**: UUID格式，[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}。 **默认取值**: 不涉及。 
     * @return clusterId
     */
    public String getClusterId() {
        return clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
    }

    public ListNodeHealthRequest withLimit(Integer limit) {
        this.limit = limit;
        return this;
    }

    /**
     * **参数解释**: 分页查询单页记录数量。 **约束限制**: 不涉及。 **取值范围**: 1~100。 **默认取值**: 20。 
     * minimum: 1
     * maximum: 100
     * @return limit
     */
    public Integer getLimit() {
        return limit;
    }

    public void setLimit(Integer limit) {
        this.limit = limit;
    }

    public ListNodeHealthRequest withMarker(String marker) {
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

    public ListNodeHealthRequest withNodeCategory(NodeCategoryEnum nodeCategory) {
        this.nodeCategory = nodeCategory;
        return this;
    }

    /**
     * **参数解释**: 节点类别。 **约束限制**: 不涉及。 **取值范围**:  - NODE：单节点（非超节点下节点）。 - HYPERNODE_NODE：超节点下的节点。  **默认取值**: 不传则查询所有类别。 
     * @return nodeCategory
     */
    public NodeCategoryEnum getNodeCategory() {
        return nodeCategory;
    }

    public void setNodeCategory(NodeCategoryEnum nodeCategory) {
        this.nodeCategory = nodeCategory;
    }

    public ListNodeHealthRequest withHypernodeId(String hypernodeId) {
        this.hypernodeId = hypernodeId;
        return this;
    }

    /**
     * **参数解释**: 超节点唯一标识UUID。查询指定超节点下节点的健康状态。 **约束限制**: 不涉及。 **取值范围**: UUID格式，[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}。 **默认取值**: 不涉及。 
     * @return hypernodeId
     */
    public String getHypernodeId() {
        return hypernodeId;
    }

    public void setHypernodeId(String hypernodeId) {
        this.hypernodeId = hypernodeId;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListNodeHealthRequest that = (ListNodeHealthRequest) obj;
        return Objects.equals(this.clusterId, that.clusterId) && Objects.equals(this.limit, that.limit)
            && Objects.equals(this.marker, that.marker) && Objects.equals(this.nodeCategory, that.nodeCategory)
            && Objects.equals(this.hypernodeId, that.hypernodeId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(clusterId, limit, marker, nodeCategory, hypernodeId);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListNodeHealthRequest {\n");
        sb.append("    clusterId: ").append(toIndentedString(clusterId)).append("\n");
        sb.append("    limit: ").append(toIndentedString(limit)).append("\n");
        sb.append("    marker: ").append(toIndentedString(marker)).append("\n");
        sb.append("    nodeCategory: ").append(toIndentedString(nodeCategory)).append("\n");
        sb.append("    hypernodeId: ").append(toIndentedString(hypernodeId)).append("\n");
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
