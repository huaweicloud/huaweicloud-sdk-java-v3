package com.huaweicloud.sdk.swr.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.huaweicloud.sdk.core.SdkResponse;

import java.util.Objects;

/**
 * Response Object
 */
public class ShowShareFeatureGatesResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enable_experience")

    private Boolean enableExperience;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enable_hss_service")

    private Boolean enableHssService;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enable_image_scan")

    private Boolean enableImageScan;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enable_sm3")

    private Boolean enableSm3;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enable_image_sync")

    private Boolean enableImageSync;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enable_cci_service")

    private Boolean enableCciService;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enable_image_label")

    private Boolean enableImageLabel;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enable_pipeline")

    private Boolean enablePipeline;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enable_authorization_token")

    private Boolean enableAuthorizationToken;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enable_resource")

    private Boolean enableResource;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enable_list_v3")

    private Boolean enableListV3;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enable_image_quota")

    private Boolean enableImageQuota;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enable_cosign_signature")

    private Boolean enableCosignSignature;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enable_enterprise_edition_link")

    private Boolean enableEnterpriseEditionLink;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enable_customize_validity_period")

    private Boolean enableCustomizeValidityPeriod;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "swr_util_download_url")

    private String swrUtilDownloadUrl;

    public ShowShareFeatureGatesResponse withEnableExperience(Boolean enableExperience) {
        this.enableExperience = enableExperience;
        return this;
    }

    /**
     * 是否支持体验馆
     * @return enableExperience
     */
    public Boolean getEnableExperience() {
        return enableExperience;
    }

    public void setEnableExperience(Boolean enableExperience) {
        this.enableExperience = enableExperience;
    }

    public ShowShareFeatureGatesResponse withEnableHssService(Boolean enableHssService) {
        this.enableHssService = enableHssService;
        return this;
    }

    /**
     * 是否支持对接hss服务
     * @return enableHssService
     */
    public Boolean getEnableHssService() {
        return enableHssService;
    }

    public void setEnableHssService(Boolean enableHssService) {
        this.enableHssService = enableHssService;
    }

    public ShowShareFeatureGatesResponse withEnableImageScan(Boolean enableImageScan) {
        this.enableImageScan = enableImageScan;
        return this;
    }

    /**
     * 是否支持镜像扫描
     * @return enableImageScan
     */
    public Boolean getEnableImageScan() {
        return enableImageScan;
    }

    public void setEnableImageScan(Boolean enableImageScan) {
        this.enableImageScan = enableImageScan;
    }

    public ShowShareFeatureGatesResponse withEnableSm3(Boolean enableSm3) {
        this.enableSm3 = enableSm3;
        return this;
    }

    /**
     * 是否支持国密场景
     * @return enableSm3
     */
    public Boolean getEnableSm3() {
        return enableSm3;
    }

    public void setEnableSm3(Boolean enableSm3) {
        this.enableSm3 = enableSm3;
    }

    public ShowShareFeatureGatesResponse withEnableImageSync(Boolean enableImageSync) {
        this.enableImageSync = enableImageSync;
        return this;
    }

    /**
     * 是否支持镜像同步
     * @return enableImageSync
     */
    public Boolean getEnableImageSync() {
        return enableImageSync;
    }

    public void setEnableImageSync(Boolean enableImageSync) {
        this.enableImageSync = enableImageSync;
    }

    public ShowShareFeatureGatesResponse withEnableCciService(Boolean enableCciService) {
        this.enableCciService = enableCciService;
        return this;
    }

    /**
     * 是否支持对接cci服务
     * @return enableCciService
     */
    public Boolean getEnableCciService() {
        return enableCciService;
    }

    public void setEnableCciService(Boolean enableCciService) {
        this.enableCciService = enableCciService;
    }

    public ShowShareFeatureGatesResponse withEnableImageLabel(Boolean enableImageLabel) {
        this.enableImageLabel = enableImageLabel;
        return this;
    }

    /**
     * 是否支持镜像标签
     * @return enableImageLabel
     */
    public Boolean getEnableImageLabel() {
        return enableImageLabel;
    }

    public void setEnableImageLabel(Boolean enableImageLabel) {
        this.enableImageLabel = enableImageLabel;
    }

    public ShowShareFeatureGatesResponse withEnablePipeline(Boolean enablePipeline) {
        this.enablePipeline = enablePipeline;
        return this;
    }

    /**
     * 是否支持流水线服务
     * @return enablePipeline
     */
    public Boolean getEnablePipeline() {
        return enablePipeline;
    }

    public void setEnablePipeline(Boolean enablePipeline) {
        this.enablePipeline = enablePipeline;
    }

    public ShowShareFeatureGatesResponse withEnableAuthorizationToken(Boolean enableAuthorizationToken) {
        this.enableAuthorizationToken = enableAuthorizationToken;
        return this;
    }

    /**
     * 是否支持增强型临时登录指令。设置为true时，前端获取登录指令时可以选择获取增强型登录指令。
     * @return enableAuthorizationToken
     */
    public Boolean getEnableAuthorizationToken() {
        return enableAuthorizationToken;
    }

    public void setEnableAuthorizationToken(Boolean enableAuthorizationToken) {
        this.enableAuthorizationToken = enableAuthorizationToken;
    }

    public ShowShareFeatureGatesResponse withEnableResource(Boolean enableResource) {
        this.enableResource = enableResource;
        return this;
    }

    /**
     * 是否支持镜像资源。设置为true时，前端界面显示“镜像资源”页签，可查看镜像中心。
     * @return enableResource
     */
    public Boolean getEnableResource() {
        return enableResource;
    }

    public void setEnableResource(Boolean enableResource) {
        this.enableResource = enableResource;
    }

    public ShowShareFeatureGatesResponse withEnableListV3(Boolean enableListV3) {
        this.enableListV3 = enableListV3;
        return this;
    }

    /**
     * 是否支持list v3接口
     * @return enableListV3
     */
    public Boolean getEnableListV3() {
        return enableListV3;
    }

    public void setEnableListV3(Boolean enableListV3) {
        this.enableListV3 = enableListV3;
    }

    public ShowShareFeatureGatesResponse withEnableImageQuota(Boolean enableImageQuota) {
        this.enableImageQuota = enableImageQuota;
        return this;
    }

    /**
     * 是否启用镜像配额
     * @return enableImageQuota
     */
    public Boolean getEnableImageQuota() {
        return enableImageQuota;
    }

    public void setEnableImageQuota(Boolean enableImageQuota) {
        this.enableImageQuota = enableImageQuota;
    }

    public ShowShareFeatureGatesResponse withEnableCosignSignature(Boolean enableCosignSignature) {
        this.enableCosignSignature = enableCosignSignature;
        return this;
    }

    /**
     * 是否支持展示镜像签名关系
     * @return enableCosignSignature
     */
    public Boolean getEnableCosignSignature() {
        return enableCosignSignature;
    }

    public void setEnableCosignSignature(Boolean enableCosignSignature) {
        this.enableCosignSignature = enableCosignSignature;
    }

    public ShowShareFeatureGatesResponse withEnableEnterpriseEditionLink(Boolean enableEnterpriseEditionLink) {
        this.enableEnterpriseEditionLink = enableEnterpriseEditionLink;
        return this;
    }

    /**
     * 是否支持展示跳转到企业版的链接
     * @return enableEnterpriseEditionLink
     */
    public Boolean getEnableEnterpriseEditionLink() {
        return enableEnterpriseEditionLink;
    }

    public void setEnableEnterpriseEditionLink(Boolean enableEnterpriseEditionLink) {
        this.enableEnterpriseEditionLink = enableEnterpriseEditionLink;
    }

    public ShowShareFeatureGatesResponse withEnableCustomizeValidityPeriod(Boolean enableCustomizeValidityPeriod) {
        this.enableCustomizeValidityPeriod = enableCustomizeValidityPeriod;
        return this;
    }

    /**
     * 是否支持自定义有效期
     * @return enableCustomizeValidityPeriod
     */
    public Boolean getEnableCustomizeValidityPeriod() {
        return enableCustomizeValidityPeriod;
    }

    public void setEnableCustomizeValidityPeriod(Boolean enableCustomizeValidityPeriod) {
        this.enableCustomizeValidityPeriod = enableCustomizeValidityPeriod;
    }

    public ShowShareFeatureGatesResponse withSwrUtilDownloadUrl(String swrUtilDownloadUrl) {
        this.swrUtilDownloadUrl = swrUtilDownloadUrl;
        return this;
    }

    /**
     * swr-utils工具下载链接地址
     * @return swrUtilDownloadUrl
     */
    public String getSwrUtilDownloadUrl() {
        return swrUtilDownloadUrl;
    }

    public void setSwrUtilDownloadUrl(String swrUtilDownloadUrl) {
        this.swrUtilDownloadUrl = swrUtilDownloadUrl;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ShowShareFeatureGatesResponse that = (ShowShareFeatureGatesResponse) obj;
        return Objects.equals(this.enableExperience, that.enableExperience)
            && Objects.equals(this.enableHssService, that.enableHssService)
            && Objects.equals(this.enableImageScan, that.enableImageScan)
            && Objects.equals(this.enableSm3, that.enableSm3)
            && Objects.equals(this.enableImageSync, that.enableImageSync)
            && Objects.equals(this.enableCciService, that.enableCciService)
            && Objects.equals(this.enableImageLabel, that.enableImageLabel)
            && Objects.equals(this.enablePipeline, that.enablePipeline)
            && Objects.equals(this.enableAuthorizationToken, that.enableAuthorizationToken)
            && Objects.equals(this.enableResource, that.enableResource)
            && Objects.equals(this.enableListV3, that.enableListV3)
            && Objects.equals(this.enableImageQuota, that.enableImageQuota)
            && Objects.equals(this.enableCosignSignature, that.enableCosignSignature)
            && Objects.equals(this.enableEnterpriseEditionLink, that.enableEnterpriseEditionLink)
            && Objects.equals(this.enableCustomizeValidityPeriod, that.enableCustomizeValidityPeriod)
            && Objects.equals(this.swrUtilDownloadUrl, that.swrUtilDownloadUrl);
    }

    @Override
    public int hashCode() {
        return Objects.hash(enableExperience,
            enableHssService,
            enableImageScan,
            enableSm3,
            enableImageSync,
            enableCciService,
            enableImageLabel,
            enablePipeline,
            enableAuthorizationToken,
            enableResource,
            enableListV3,
            enableImageQuota,
            enableCosignSignature,
            enableEnterpriseEditionLink,
            enableCustomizeValidityPeriod,
            swrUtilDownloadUrl);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ShowShareFeatureGatesResponse {\n");
        sb.append("    enableExperience: ").append(toIndentedString(enableExperience)).append("\n");
        sb.append("    enableHssService: ").append(toIndentedString(enableHssService)).append("\n");
        sb.append("    enableImageScan: ").append(toIndentedString(enableImageScan)).append("\n");
        sb.append("    enableSm3: ").append(toIndentedString(enableSm3)).append("\n");
        sb.append("    enableImageSync: ").append(toIndentedString(enableImageSync)).append("\n");
        sb.append("    enableCciService: ").append(toIndentedString(enableCciService)).append("\n");
        sb.append("    enableImageLabel: ").append(toIndentedString(enableImageLabel)).append("\n");
        sb.append("    enablePipeline: ").append(toIndentedString(enablePipeline)).append("\n");
        sb.append("    enableAuthorizationToken: ").append(toIndentedString(enableAuthorizationToken)).append("\n");
        sb.append("    enableResource: ").append(toIndentedString(enableResource)).append("\n");
        sb.append("    enableListV3: ").append(toIndentedString(enableListV3)).append("\n");
        sb.append("    enableImageQuota: ").append(toIndentedString(enableImageQuota)).append("\n");
        sb.append("    enableCosignSignature: ").append(toIndentedString(enableCosignSignature)).append("\n");
        sb.append("    enableEnterpriseEditionLink: ")
            .append(toIndentedString(enableEnterpriseEditionLink))
            .append("\n");
        sb.append("    enableCustomizeValidityPeriod: ")
            .append(toIndentedString(enableCustomizeValidityPeriod))
            .append("\n");
        sb.append("    swrUtilDownloadUrl: ").append(toIndentedString(swrUtilDownloadUrl)).append("\n");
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
