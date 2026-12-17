package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * OsVersion
 */
public class OsVersion {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "name")

    private String name;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "endOfService")

    private String endOfService;

    public OsVersion withName(String name) {
        this.name = name;
        return this;
    }

    /**
     * **参数解释**：系统镜像的名称。 **取值范围**：不涉及。
     * @return name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public OsVersion withEndOfService(String endOfService) {
        this.endOfService = endOfService;
        return this;
    }

    /**
     * **参数解释**：系统镜像的服务到期时间。 **取值范围**：不涉及。
     * @return endOfService
     */
    public String getEndOfService() {
        return endOfService;
    }

    public void setEndOfService(String endOfService) {
        this.endOfService = endOfService;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        OsVersion that = (OsVersion) obj;
        return Objects.equals(this.name, that.name) && Objects.equals(this.endOfService, that.endOfService);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, endOfService);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class OsVersion {\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    endOfService: ").append(toIndentedString(endOfService)).append("\n");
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
