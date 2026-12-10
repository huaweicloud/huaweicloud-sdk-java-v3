package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * Request Object
 */
public class ShowNodeTypeRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "node_type_id")

    private String nodeTypeId;

    public ShowNodeTypeRequest withNodeTypeId(String nodeTypeId) {
        this.nodeTypeId = nodeTypeId;
        return this;
    }

    /**
     * **参数解释**: 节点规格标识，用于唯一标识一个节点规格。 **约束限制**: 长度1-64，只能由英文字母、数字及\"_\"、\"-\"、\".\"组成。 **取值范围**: 例如：aics.a5-e.8.server。可通过查询节点规格列表获取。 **默认取值**: 不涉及。 
     * @return nodeTypeId
     */
    public String getNodeTypeId() {
        return nodeTypeId;
    }

    public void setNodeTypeId(String nodeTypeId) {
        this.nodeTypeId = nodeTypeId;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ShowNodeTypeRequest that = (ShowNodeTypeRequest) obj;
        return Objects.equals(this.nodeTypeId, that.nodeTypeId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nodeTypeId);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ShowNodeTypeRequest {\n");
        sb.append("    nodeTypeId: ").append(toIndentedString(nodeTypeId)).append("\n");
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
