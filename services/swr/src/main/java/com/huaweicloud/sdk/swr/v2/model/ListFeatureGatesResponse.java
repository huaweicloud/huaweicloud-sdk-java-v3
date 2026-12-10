package com.huaweicloud.sdk.swr.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.huaweicloud.sdk.core.SdkResponse;

import java.util.Objects;

/**
 * Response Object
 */
public class ListFeatureGatesResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enableDomainName")

    private Boolean enableDomainName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enableCombinationRetention")

    private Boolean enableCombinationRetention;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enableArtifactScanning")

    private Boolean enableArtifactScanning;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enableArtifactGc")

    private Boolean enableArtifactGc;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enableRepositoryTag")

    private Boolean enableRepositoryTag;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enableNamespaceTag")

    private Boolean enableNamespaceTag;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enableArtifactMetadata")

    private Boolean enableArtifactMetadata;

    public ListFeatureGatesResponse withEnableDomainName(Boolean enableDomainName) {
        this.enableDomainName = enableDomainName;
        return this;
    }

    /**
     * 是否开启域名管理
     * @return enableDomainName
     */
    public Boolean getEnableDomainName() {
        return enableDomainName;
    }

    public void setEnableDomainName(Boolean enableDomainName) {
        this.enableDomainName = enableDomainName;
    }

    public ListFeatureGatesResponse withEnableCombinationRetention(Boolean enableCombinationRetention) {
        this.enableCombinationRetention = enableCombinationRetention;
        return this;
    }

    /**
     * 老化策略是否支持多条规则
     * @return enableCombinationRetention
     */
    public Boolean getEnableCombinationRetention() {
        return enableCombinationRetention;
    }

    public void setEnableCombinationRetention(Boolean enableCombinationRetention) {
        this.enableCombinationRetention = enableCombinationRetention;
    }

    public ListFeatureGatesResponse withEnableArtifactScanning(Boolean enableArtifactScanning) {
        this.enableArtifactScanning = enableArtifactScanning;
        return this;
    }

    /**
     * 是否支持制品扫描
     * @return enableArtifactScanning
     */
    public Boolean getEnableArtifactScanning() {
        return enableArtifactScanning;
    }

    public void setEnableArtifactScanning(Boolean enableArtifactScanning) {
        this.enableArtifactScanning = enableArtifactScanning;
    }

    public ListFeatureGatesResponse withEnableArtifactGc(Boolean enableArtifactGc) {
        this.enableArtifactGc = enableArtifactGc;
        return this;
    }

    /**
     * 是否支持制品清理
     * @return enableArtifactGc
     */
    public Boolean getEnableArtifactGc() {
        return enableArtifactGc;
    }

    public void setEnableArtifactGc(Boolean enableArtifactGc) {
        this.enableArtifactGc = enableArtifactGc;
    }

    public ListFeatureGatesResponse withEnableRepositoryTag(Boolean enableRepositoryTag) {
        this.enableRepositoryTag = enableRepositoryTag;
        return this;
    }

    /**
     * 仓库是否支持标签
     * @return enableRepositoryTag
     */
    public Boolean getEnableRepositoryTag() {
        return enableRepositoryTag;
    }

    public void setEnableRepositoryTag(Boolean enableRepositoryTag) {
        this.enableRepositoryTag = enableRepositoryTag;
    }

    public ListFeatureGatesResponse withEnableNamespaceTag(Boolean enableNamespaceTag) {
        this.enableNamespaceTag = enableNamespaceTag;
        return this;
    }

    /**
     * 创建命名空间时是否支持传入标签以及查询命名空间列表是否支持根据标签过滤
     * @return enableNamespaceTag
     */
    public Boolean getEnableNamespaceTag() {
        return enableNamespaceTag;
    }

    public void setEnableNamespaceTag(Boolean enableNamespaceTag) {
        this.enableNamespaceTag = enableNamespaceTag;
    }

    public ListFeatureGatesResponse withEnableArtifactMetadata(Boolean enableArtifactMetadata) {
        this.enableArtifactMetadata = enableArtifactMetadata;
        return this;
    }

    /**
     * 是否支持查询制品的Manifest信息
     * @return enableArtifactMetadata
     */
    public Boolean getEnableArtifactMetadata() {
        return enableArtifactMetadata;
    }

    public void setEnableArtifactMetadata(Boolean enableArtifactMetadata) {
        this.enableArtifactMetadata = enableArtifactMetadata;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListFeatureGatesResponse that = (ListFeatureGatesResponse) obj;
        return Objects.equals(this.enableDomainName, that.enableDomainName)
            && Objects.equals(this.enableCombinationRetention, that.enableCombinationRetention)
            && Objects.equals(this.enableArtifactScanning, that.enableArtifactScanning)
            && Objects.equals(this.enableArtifactGc, that.enableArtifactGc)
            && Objects.equals(this.enableRepositoryTag, that.enableRepositoryTag)
            && Objects.equals(this.enableNamespaceTag, that.enableNamespaceTag)
            && Objects.equals(this.enableArtifactMetadata, that.enableArtifactMetadata);
    }

    @Override
    public int hashCode() {
        return Objects.hash(enableDomainName,
            enableCombinationRetention,
            enableArtifactScanning,
            enableArtifactGc,
            enableRepositoryTag,
            enableNamespaceTag,
            enableArtifactMetadata);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListFeatureGatesResponse {\n");
        sb.append("    enableDomainName: ").append(toIndentedString(enableDomainName)).append("\n");
        sb.append("    enableCombinationRetention: ").append(toIndentedString(enableCombinationRetention)).append("\n");
        sb.append("    enableArtifactScanning: ").append(toIndentedString(enableArtifactScanning)).append("\n");
        sb.append("    enableArtifactGc: ").append(toIndentedString(enableArtifactGc)).append("\n");
        sb.append("    enableRepositoryTag: ").append(toIndentedString(enableRepositoryTag)).append("\n");
        sb.append("    enableNamespaceTag: ").append(toIndentedString(enableNamespaceTag)).append("\n");
        sb.append("    enableArtifactMetadata: ").append(toIndentedString(enableArtifactMetadata)).append("\n");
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
