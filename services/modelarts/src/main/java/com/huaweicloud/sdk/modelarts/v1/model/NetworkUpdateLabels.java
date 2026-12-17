package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * NetworkUpdateLabels
 */
public class NetworkUpdateLabels {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "os.modelarts/workspace.id")

    private String osModelartsWorkspaceId;

    public NetworkUpdateLabels withOsModelartsWorkspaceId(String osModelartsWorkspaceId) {
        this.osModelartsWorkspaceId = osModelartsWorkspaceId;
        return this;
    }

    /**
     * **参数解释**：网络所在的工作空间ID。 **约束限制**：不涉及。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return osModelartsWorkspaceId
     */
    public String getOsModelartsWorkspaceId() {
        return osModelartsWorkspaceId;
    }

    public void setOsModelartsWorkspaceId(String osModelartsWorkspaceId) {
        this.osModelartsWorkspaceId = osModelartsWorkspaceId;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NetworkUpdateLabels that = (NetworkUpdateLabels) obj;
        return Objects.equals(this.osModelartsWorkspaceId, that.osModelartsWorkspaceId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(osModelartsWorkspaceId);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class NetworkUpdateLabels {\n");
        sb.append("    osModelartsWorkspaceId: ").append(toIndentedString(osModelartsWorkspaceId)).append("\n");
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
