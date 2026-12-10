package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * **参数解释**： IAM入站认证配置。 **约束限制**: 不涉及。 **取值范围**： 不涉及。 **默认取值**: 不涉及。
 */
public class CoreRunIamAuthorizerConfiguration {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "is_permission_check")

    private Boolean isPermissionCheck;

    public CoreRunIamAuthorizerConfiguration withIsPermissionCheck(Boolean isPermissionCheck) {
        this.isPermissionCheck = isPermissionCheck;
        return this;
    }

    /**
     * **参数解释**: 是否支持细粒度鉴权。 - true：支持细粒度鉴权 - false：不支持细粒度鉴权 **约束限制**: 不涉及。 **取值范围**: 不涉及。 **默认取值**: false
     * @return isPermissionCheck
     */
    public Boolean getIsPermissionCheck() {
        return isPermissionCheck;
    }

    public void setIsPermissionCheck(Boolean isPermissionCheck) {
        this.isPermissionCheck = isPermissionCheck;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CoreRunIamAuthorizerConfiguration that = (CoreRunIamAuthorizerConfiguration) obj;
        return Objects.equals(this.isPermissionCheck, that.isPermissionCheck);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isPermissionCheck);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CoreRunIamAuthorizerConfiguration {\n");
        sb.append("    isPermissionCheck: ").append(toIndentedString(isPermissionCheck)).append("\n");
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
