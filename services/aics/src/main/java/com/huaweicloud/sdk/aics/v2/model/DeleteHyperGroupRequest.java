package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * Request Object
 */
public class DeleteHyperGroupRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hyper_group_id")

    private String hyperGroupId;

    public DeleteHyperGroupRequest withHyperGroupId(String hyperGroupId) {
        this.hyperGroupId = hyperGroupId;
        return this;
    }

    /**
     * **参数解释**: 超节点组唯一标识UUID。 **取值范围**: UUID格式，[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}。 
     * @return hyperGroupId
     */
    public String getHyperGroupId() {
        return hyperGroupId;
    }

    public void setHyperGroupId(String hyperGroupId) {
        this.hyperGroupId = hyperGroupId;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DeleteHyperGroupRequest that = (DeleteHyperGroupRequest) obj;
        return Objects.equals(this.hyperGroupId, that.hyperGroupId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hyperGroupId);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class DeleteHyperGroupRequest {\n");
        sb.append("    hyperGroupId: ").append(toIndentedString(hyperGroupId)).append("\n");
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
