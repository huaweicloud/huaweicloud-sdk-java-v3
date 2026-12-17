package com.huaweicloud.sdk.dns.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.huaweicloud.sdk.core.SdkResponse;

import java.util.Objects;

/**
 * Response Object
 */
public class EnableDnssecConfigResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "zone_name")

    private String zoneName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "key_tag")

    private Integer keyTag;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "flag")

    private Integer flag;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "digest_algorithm")

    private String digestAlgorithm;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "digest_type")

    private Integer digestType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "digest")

    private String digest;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "signature")

    private String signature;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "signature_type")

    private Integer signatureType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "ksk_public_key")

    private String kskPublicKey;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "ds_record")

    private String dsRecord;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "created_at")

    private String createdAt;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "updated_at")

    private String updatedAt;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "status")

    private String status;

    public EnableDnssecConfigResponse withZoneName(String zoneName) {
        this.zoneName = zoneName;
        return this;
    }

    /**
     * **参数解释：** 域名。DNSSEC配置所属的公网域名。 **取值范围：** 不涉及。
     * @return zoneName
     */
    public String getZoneName() {
        return zoneName;
    }

    public void setZoneName(String zoneName) {
        this.zoneName = zoneName;
    }

    public EnableDnssecConfigResponse withKeyTag(Integer keyTag) {
        this.keyTag = keyTag;
        return this;
    }

    /**
     * **参数解释：** 密钥标签。用于标识DNSSEC签名所使用的密钥。 **取值范围：** 不涉及。
     * @return keyTag
     */
    public Integer getKeyTag() {
        return keyTag;
    }

    public void setKeyTag(Integer keyTag) {
        this.keyTag = keyTag;
    }

    public EnableDnssecConfigResponse withFlag(Integer flag) {
        this.flag = flag;
        return this;
    }

    /**
     * **参数解释：** 旗标。DNSKEY记录的标志位，用于标识密钥的用途和属性。 **取值范围：** 不涉及。
     * @return flag
     */
    public Integer getFlag() {
        return flag;
    }

    public void setFlag(Integer flag) {
        this.flag = flag;
    }

    public EnableDnssecConfigResponse withDigestAlgorithm(String digestAlgorithm) {
        this.digestAlgorithm = digestAlgorithm;
        return this;
    }

    /**
     * **参数解释：** 摘要算法。用于计算DS记录中公钥的摘要。 **取值范围：** 不涉及。
     * @return digestAlgorithm
     */
    public String getDigestAlgorithm() {
        return digestAlgorithm;
    }

    public void setDigestAlgorithm(String digestAlgorithm) {
        this.digestAlgorithm = digestAlgorithm;
    }

    public EnableDnssecConfigResponse withDigestType(Integer digestType) {
        this.digestType = digestType;
        return this;
    }

    /**
     * **参数解释：** 摘要算法类型。用于标识DS记录中计算摘要所用的算法。 **取值范围：** 不涉及。
     * @return digestType
     */
    public Integer getDigestType() {
        return digestType;
    }

    public void setDigestType(Integer digestType) {
        this.digestType = digestType;
    }

    public EnableDnssecConfigResponse withDigest(String digest) {
        this.digest = digest;
        return this;
    }

    /**
     * **参数解释：** 摘要。根据摘要算法对公钥计算得到的摘要数据。 **取值范围：** 不涉及。
     * @return digest
     */
    public String getDigest() {
        return digest;
    }

    public void setDigest(String digest) {
        this.digest = digest;
    }

    public EnableDnssecConfigResponse withSignature(String signature) {
        this.signature = signature;
        return this;
    }

    /**
     * **参数解释：** 签名算法。用于标识生成DNSSEC签名所用的算法（如ECDSAP256SHA256）。 **取值范围：** 不涉及。
     * @return signature
     */
    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public EnableDnssecConfigResponse withSignatureType(Integer signatureType) {
        this.signatureType = signatureType;
        return this;
    }

    /**
     * **参数解释：** 签名算法类型。用于标识生成签名所用的算法的编号（如13对应ECDSAP256SHA256）。 **取值范围：** 不涉及。
     * @return signatureType
     */
    public Integer getSignatureType() {
        return signatureType;
    }

    public void setSignatureType(Integer signatureType) {
        this.signatureType = signatureType;
    }

    public EnableDnssecConfigResponse withKskPublicKey(String kskPublicKey) {
        this.kskPublicKey = kskPublicKey;
        return this;
    }

    /**
     * **参数解释：** 公有密钥。密钥签名密钥(KSK)的公钥，用于签名其他密钥并参与信任链构建。 **取值范围：** 不涉及。
     * @return kskPublicKey
     */
    public String getKskPublicKey() {
        return kskPublicKey;
    }

    public void setKskPublicKey(String kskPublicKey) {
        this.kskPublicKey = kskPublicKey;
    }

    public EnableDnssecConfigResponse withDsRecord(String dsRecord) {
        this.dsRecord = dsRecord;
        return this;
    }

    /**
     * **参数解释：** DS记录。DS(Delegation Signer)记录，用于在父域与子域之间传递信任链。 **取值范围：** 不涉及。
     * @return dsRecord
     */
    public String getDsRecord() {
        return dsRecord;
    }

    public void setDsRecord(String dsRecord) {
        this.dsRecord = dsRecord;
    }

    public EnableDnssecConfigResponse withCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    /**
     * **参数解释：** 创建时间。 使用UTC+0时间格式，格式为yyyy-MM-dd'T'HH:mm:ss.SSS，例如：2023-01-01T12:00:00.000。 **取值范围：** 不涉及。
     * @return createdAt
     */
    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public EnableDnssecConfigResponse withUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    /**
     * **参数解释：** 更新时间。 使用UTC+0时间格式，格式为yyyy-MM-dd'T'HH:mm:ss.SSS，例如：2023-01-01T12:00:00.000。 **取值范围：** 不涉及。
     * @return updatedAt
     */
    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    public EnableDnssecConfigResponse withStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * **参数解释：** DNSSEC配置状态。 **取值范围：** - ENABLE：启用 - DISABLE：关闭
     * @return status
     */
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        EnableDnssecConfigResponse that = (EnableDnssecConfigResponse) obj;
        return Objects.equals(this.zoneName, that.zoneName) && Objects.equals(this.keyTag, that.keyTag)
            && Objects.equals(this.flag, that.flag) && Objects.equals(this.digestAlgorithm, that.digestAlgorithm)
            && Objects.equals(this.digestType, that.digestType) && Objects.equals(this.digest, that.digest)
            && Objects.equals(this.signature, that.signature) && Objects.equals(this.signatureType, that.signatureType)
            && Objects.equals(this.kskPublicKey, that.kskPublicKey) && Objects.equals(this.dsRecord, that.dsRecord)
            && Objects.equals(this.createdAt, that.createdAt) && Objects.equals(this.updatedAt, that.updatedAt)
            && Objects.equals(this.status, that.status);
    }

    @Override
    public int hashCode() {
        return Objects.hash(zoneName,
            keyTag,
            flag,
            digestAlgorithm,
            digestType,
            digest,
            signature,
            signatureType,
            kskPublicKey,
            dsRecord,
            createdAt,
            updatedAt,
            status);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class EnableDnssecConfigResponse {\n");
        sb.append("    zoneName: ").append(toIndentedString(zoneName)).append("\n");
        sb.append("    keyTag: ").append(toIndentedString(keyTag)).append("\n");
        sb.append("    flag: ").append(toIndentedString(flag)).append("\n");
        sb.append("    digestAlgorithm: ").append(toIndentedString(digestAlgorithm)).append("\n");
        sb.append("    digestType: ").append(toIndentedString(digestType)).append("\n");
        sb.append("    digest: ").append(toIndentedString(digest)).append("\n");
        sb.append("    signature: ").append(toIndentedString(signature)).append("\n");
        sb.append("    signatureType: ").append(toIndentedString(signatureType)).append("\n");
        sb.append("    kskPublicKey: ").append(toIndentedString(kskPublicKey)).append("\n");
        sb.append("    dsRecord: ").append(toIndentedString(dsRecord)).append("\n");
        sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
        sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
        sb.append("    status: ").append(toIndentedString(status)).append("\n");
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
