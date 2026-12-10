package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * Request Object
 */
public class ShowHypernodeTypeRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hypernode_type_id")

    private String hypernodeTypeId;

    public ShowHypernodeTypeRequest withHypernodeTypeId(String hypernodeTypeId) {
        this.hypernodeTypeId = hypernodeTypeId;
        return this;
    }

    /**
     * **参数解释**: 超节点规格标识，用于唯一标识一个超节点规格。 **约束限制**: 不涉及。 **取值范围**: 长度1-64，只能由英文字母、数字及\"_\"、\"-\"、\".\"组成。可通过查询超节点规格列表获取。 **默认取值**: 不涉及。 
     * @return hypernodeTypeId
     */
    public String getHypernodeTypeId() {
        return hypernodeTypeId;
    }

    public void setHypernodeTypeId(String hypernodeTypeId) {
        this.hypernodeTypeId = hypernodeTypeId;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ShowHypernodeTypeRequest that = (ShowHypernodeTypeRequest) obj;
        return Objects.equals(this.hypernodeTypeId, that.hypernodeTypeId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hypernodeTypeId);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ShowHypernodeTypeRequest {\n");
        sb.append("    hypernodeTypeId: ").append(toIndentedString(hypernodeTypeId)).append("\n");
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
