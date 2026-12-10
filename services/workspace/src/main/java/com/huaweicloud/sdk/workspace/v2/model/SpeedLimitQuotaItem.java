package com.huaweicloud.sdk.workspace.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.UUID;

/**
 * 限速配额项。
 */
public class SpeedLimitQuotaItem {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "id")

    private UUID id;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "site_id")

    private String siteId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "site_name")

    private String siteName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "upload_speed_limit")

    private Long uploadSpeedLimit;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "download_speed_limit")

    private Long downloadSpeedLimit;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enabled")

    private Boolean enabled;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "create_time")

    private String createTime;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "update_time")

    private String updateTime;

    public SpeedLimitQuotaItem withId(UUID id) {
        this.id = id;
        return this;
    }

    /**
     * 配额记录ID。
     * @return id
     */
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public SpeedLimitQuotaItem withSiteId(String siteId) {
        this.siteId = siteId;
        return this;
    }

    /**
     * 站点ID。
     * @return siteId
     */
    public String getSiteId() {
        return siteId;
    }

    public void setSiteId(String siteId) {
        this.siteId = siteId;
    }

    public SpeedLimitQuotaItem withSiteName(String siteName) {
        this.siteName = siteName;
        return this;
    }

    /**
     * 站点名称。
     * @return siteName
     */
    public String getSiteName() {
        return siteName;
    }

    public void setSiteName(String siteName) {
        this.siteName = siteName;
    }

    public SpeedLimitQuotaItem withUploadSpeedLimit(Long uploadSpeedLimit) {
        this.uploadSpeedLimit = uploadSpeedLimit;
        return this;
    }

    /**
     * 上传限速值（Mb/s）。
     * minimum: 10
     * maximum: 10240
     * @return uploadSpeedLimit
     */
    public Long getUploadSpeedLimit() {
        return uploadSpeedLimit;
    }

    public void setUploadSpeedLimit(Long uploadSpeedLimit) {
        this.uploadSpeedLimit = uploadSpeedLimit;
    }

    public SpeedLimitQuotaItem withDownloadSpeedLimit(Long downloadSpeedLimit) {
        this.downloadSpeedLimit = downloadSpeedLimit;
        return this;
    }

    /**
     * 下载限速值（Mb/s）。
     * minimum: 10
     * maximum: 10240
     * @return downloadSpeedLimit
     */
    public Long getDownloadSpeedLimit() {
        return downloadSpeedLimit;
    }

    public void setDownloadSpeedLimit(Long downloadSpeedLimit) {
        this.downloadSpeedLimit = downloadSpeedLimit;
    }

    public SpeedLimitQuotaItem withEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    /**
     * 是否启用限速。
     * @return enabled
     */
    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public SpeedLimitQuotaItem withCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }

    /**
     * 创建时间，UTC时间，格式为RFC3339，例如2024-01-01T00:00:00Z。
     * @return createTime
     */
    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public SpeedLimitQuotaItem withUpdateTime(String updateTime) {
        this.updateTime = updateTime;
        return this;
    }

    /**
     * 更新时间，UTC时间，格式为RFC3339，例如2024-01-01T00:00:00Z。
     * @return updateTime
     */
    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SpeedLimitQuotaItem that = (SpeedLimitQuotaItem) obj;
        return Objects.equals(this.id, that.id) && Objects.equals(this.siteId, that.siteId)
            && Objects.equals(this.siteName, that.siteName)
            && Objects.equals(this.uploadSpeedLimit, that.uploadSpeedLimit)
            && Objects.equals(this.downloadSpeedLimit, that.downloadSpeedLimit)
            && Objects.equals(this.enabled, that.enabled) && Objects.equals(this.createTime, that.createTime)
            && Objects.equals(this.updateTime, that.updateTime);
    }

    @Override
    public int hashCode() {
        return Objects
            .hash(id, siteId, siteName, uploadSpeedLimit, downloadSpeedLimit, enabled, createTime, updateTime);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class SpeedLimitQuotaItem {\n");
        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    siteId: ").append(toIndentedString(siteId)).append("\n");
        sb.append("    siteName: ").append(toIndentedString(siteName)).append("\n");
        sb.append("    uploadSpeedLimit: ").append(toIndentedString(uploadSpeedLimit)).append("\n");
        sb.append("    downloadSpeedLimit: ").append(toIndentedString(downloadSpeedLimit)).append("\n");
        sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
        sb.append("    createTime: ").append(toIndentedString(createTime)).append("\n");
        sb.append("    updateTime: ").append(toIndentedString(updateTime)).append("\n");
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
