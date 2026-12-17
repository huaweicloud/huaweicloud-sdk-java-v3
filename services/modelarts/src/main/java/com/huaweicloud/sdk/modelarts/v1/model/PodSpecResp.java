package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * PodSpecResp
 */
public class PodSpecResp {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "privilege_version")

    private String privilegeVersion;

    public PodSpecResp withPrivilegeVersion(String privilegeVersion) {
        this.privilegeVersion = privilegeVersion;
        return this;
    }

    /**
     * **参数解释**：privilege容器镜像tag，存量未重启实例为空。 **取值范围**：不涉及。
     * @return privilegeVersion
     */
    public String getPrivilegeVersion() {
        return privilegeVersion;
    }

    public void setPrivilegeVersion(String privilegeVersion) {
        this.privilegeVersion = privilegeVersion;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PodSpecResp that = (PodSpecResp) obj;
        return Objects.equals(this.privilegeVersion, that.privilegeVersion);
    }

    @Override
    public int hashCode() {
        return Objects.hash(privilegeVersion);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class PodSpecResp {\n");
        sb.append("    privilegeVersion: ").append(toIndentedString(privilegeVersion)).append("\n");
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
