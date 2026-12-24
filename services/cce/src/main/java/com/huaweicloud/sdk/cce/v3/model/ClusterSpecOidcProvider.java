package com.huaweicloud.sdk.cce.v3.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * **参数解释：** 集群的OpenID Connect (OIDC) Provider配置信息。 **约束限制：** 该字段仅在获取指定的集群时返回。 **取值范围：** 不涉及 **默认取值：** 不涉及
 */
public class ClusterSpecOidcProvider {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "oidcProviderEnabled")

    private Boolean oidcProviderEnabled;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "oidcProviderUrl")

    private String oidcProviderUrl;

    public ClusterSpecOidcProvider withOidcProviderEnabled(Boolean oidcProviderEnabled) {
        this.oidcProviderEnabled = oidcProviderEnabled;
        return this;
    }

    /**
     * **参数解释：** 是否开启集群的OIDC Provider功能。 **约束限制：** 不涉及 **取值范围：** - true: 已开启 - false: 未开启 **默认取值：** 不涉及
     * @return oidcProviderEnabled
     */
    public Boolean getOidcProviderEnabled() {
        return oidcProviderEnabled;
    }

    public void setOidcProviderEnabled(Boolean oidcProviderEnabled) {
        this.oidcProviderEnabled = oidcProviderEnabled;
    }

    public ClusterSpecOidcProvider withOidcProviderUrl(String oidcProviderUrl) {
        this.oidcProviderUrl = oidcProviderUrl;
        return this;
    }

    /**
     * **参数解释：** OIDC Provider的访问地址。 **约束限制：** 不涉及 **取值范围：** 不涉及 **默认取值：** 不涉及
     * @return oidcProviderUrl
     */
    public String getOidcProviderUrl() {
        return oidcProviderUrl;
    }

    public void setOidcProviderUrl(String oidcProviderUrl) {
        this.oidcProviderUrl = oidcProviderUrl;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ClusterSpecOidcProvider that = (ClusterSpecOidcProvider) obj;
        return Objects.equals(this.oidcProviderEnabled, that.oidcProviderEnabled)
            && Objects.equals(this.oidcProviderUrl, that.oidcProviderUrl);
    }

    @Override
    public int hashCode() {
        return Objects.hash(oidcProviderEnabled, oidcProviderUrl);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ClusterSpecOidcProvider {\n");
        sb.append("    oidcProviderEnabled: ").append(toIndentedString(oidcProviderEnabled)).append("\n");
        sb.append("    oidcProviderUrl: ").append(toIndentedString(oidcProviderUrl)).append("\n");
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
