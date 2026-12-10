package com.huaweicloud.sdk.cdn.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释：** 客户端证书配置，实现客户端与CDN节点的双向证书认证，提高网站通信安全性 **约束限制：** 不涉及
 */
public class ClientCert {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "status")

    private String status;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "trusted_cert")

    private String trustedCert;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hosts")

    private String hosts;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "trusted_certs")

    private List<ClientCertTrustedCerts> trustedCerts = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "sm_trusted_certs")

    private List<ClientCertTrustedCerts> smTrustedCerts = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "sm_cert_hosts")

    private String smCertHosts;

    public ClientCert withStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * **参数解释：** 客户端证书配置开关 **约束限制：** 不涉及 **取值范围：** - on: 开启 - off: 关闭  **默认取值：** 不涉及
     * @return status
     */
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public ClientCert withTrustedCert(String trustedCert) {
        this.trustedCert = trustedCert;
        return this;
    }

    /**
     * **参数解释：** 客户端CA证书的内容 **约束限制：** 仅支持PEM格式 **取值范围：** 不涉及 **默认取值：** 不涉及
     * @return trustedCert
     */
    public String getTrustedCert() {
        return trustedCert;
    }

    public void setTrustedCert(String trustedCert) {
        this.trustedCert = trustedCert;
    }

    public ClientCert withHosts(String hosts) {
        this.hosts = hosts;
        return this;
    }

    /**
     * **参数解释：** 客户端CA证书指定的域名 **约束限制：** - 如果不配置域名，则CDN会放行所有持有该CA证书的客户端请求 - 最多可配置100个域名 - 多个域名用“,”或“|”分隔  **取值范围：** 不涉及 **默认取值：** 不涉及
     * @return hosts
     */
    public String getHosts() {
        return hosts;
    }

    public void setHosts(String hosts) {
        this.hosts = hosts;
    }

    public ClientCert withTrustedCerts(List<ClientCertTrustedCerts> trustedCerts) {
        this.trustedCerts = trustedCerts;
        return this;
    }

    public ClientCert addTrustedCertsItem(ClientCertTrustedCerts trustedCertsItem) {
        if (this.trustedCerts == null) {
            this.trustedCerts = new ArrayList<>();
        }
        this.trustedCerts.add(trustedCertsItem);
        return this;
    }

    public ClientCert withTrustedCerts(Consumer<List<ClientCertTrustedCerts>> trustedCertsSetter) {
        if (this.trustedCerts == null) {
            this.trustedCerts = new ArrayList<>();
        }
        trustedCertsSetter.accept(this.trustedCerts);
        return this;
    }

    /**
     * **参数解释：** 多证书场景下客户端CA证书列表 **约束限制：** 不涉及
     * @return trustedCerts
     */
    public List<ClientCertTrustedCerts> getTrustedCerts() {
        return trustedCerts;
    }

    public void setTrustedCerts(List<ClientCertTrustedCerts> trustedCerts) {
        this.trustedCerts = trustedCerts;
    }

    public ClientCert withSmTrustedCerts(List<ClientCertTrustedCerts> smTrustedCerts) {
        this.smTrustedCerts = smTrustedCerts;
        return this;
    }

    public ClientCert addSmTrustedCertsItem(ClientCertTrustedCerts smTrustedCertsItem) {
        if (this.smTrustedCerts == null) {
            this.smTrustedCerts = new ArrayList<>();
        }
        this.smTrustedCerts.add(smTrustedCertsItem);
        return this;
    }

    public ClientCert withSmTrustedCerts(Consumer<List<ClientCertTrustedCerts>> smTrustedCertsSetter) {
        if (this.smTrustedCerts == null) {
            this.smTrustedCerts = new ArrayList<>();
        }
        smTrustedCertsSetter.accept(this.smTrustedCerts);
        return this;
    }

    /**
     * **参数解释：** 国密证书场景下客户端CA证书列表 **约束限制：** - 开启国密证书后配置 - 仅支持PEM格式
     * @return smTrustedCerts
     */
    public List<ClientCertTrustedCerts> getSmTrustedCerts() {
        return smTrustedCerts;
    }

    public void setSmTrustedCerts(List<ClientCertTrustedCerts> smTrustedCerts) {
        this.smTrustedCerts = smTrustedCerts;
    }

    public ClientCert withSmCertHosts(String smCertHosts) {
        this.smCertHosts = smCertHosts;
        return this;
    }

    /**
     * **参数解释：** 国密证书指定访问的客户端域名 **约束限制：** - 开启国密证书后配置 - 最多可配置100个域名 - 多个域名用“|”分隔  **取值范围：** 不涉及 **默认取值：** 不涉及
     * @return smCertHosts
     */
    public String getSmCertHosts() {
        return smCertHosts;
    }

    public void setSmCertHosts(String smCertHosts) {
        this.smCertHosts = smCertHosts;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ClientCert that = (ClientCert) obj;
        return Objects.equals(this.status, that.status) && Objects.equals(this.trustedCert, that.trustedCert)
            && Objects.equals(this.hosts, that.hosts) && Objects.equals(this.trustedCerts, that.trustedCerts)
            && Objects.equals(this.smTrustedCerts, that.smTrustedCerts)
            && Objects.equals(this.smCertHosts, that.smCertHosts);
    }

    @Override
    public int hashCode() {
        return Objects.hash(status, trustedCert, hosts, trustedCerts, smTrustedCerts, smCertHosts);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ClientCert {\n");
        sb.append("    status: ").append(toIndentedString(status)).append("\n");
        sb.append("    trustedCert: ").append(toIndentedString(trustedCert)).append("\n");
        sb.append("    hosts: ").append(toIndentedString(hosts)).append("\n");
        sb.append("    trustedCerts: ").append(toIndentedString(trustedCerts)).append("\n");
        sb.append("    smTrustedCerts: ").append(toIndentedString(smTrustedCerts)).append("\n");
        sb.append("    smCertHosts: ").append(toIndentedString(smCertHosts)).append("\n");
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
