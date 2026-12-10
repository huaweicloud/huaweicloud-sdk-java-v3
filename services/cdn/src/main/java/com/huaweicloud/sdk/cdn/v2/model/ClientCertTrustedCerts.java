package com.huaweicloud.sdk.cdn.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * ClientCertTrustedCerts
 */
public class ClientCertTrustedCerts {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "trusted_cert")

    private String trustedCert;

    public ClientCertTrustedCerts withTrustedCert(String trustedCert) {
        this.trustedCert = trustedCert;
        return this;
    }

    /**
     * **参数解释：** 客户端CA证书的内容 **约束限制：** 仅支持PEM格式 **取值范围：** 不涉及
     * @return trustedCert
     */
    public String getTrustedCert() {
        return trustedCert;
    }

    public void setTrustedCert(String trustedCert) {
        this.trustedCert = trustedCert;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ClientCertTrustedCerts that = (ClientCertTrustedCerts) obj;
        return Objects.equals(this.trustedCert, that.trustedCert);
    }

    @Override
    public int hashCode() {
        return Objects.hash(trustedCert);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ClientCertTrustedCerts {\n");
        sb.append("    trustedCert: ").append(toIndentedString(trustedCert)).append("\n");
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
