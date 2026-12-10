package com.huaweicloud.sdk.workspace.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 保存租户版本配置请求
 */
public class UpdateCustomVersionConfigReq {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "custom_release_note")

    private String customReleaseNote;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "version_download_url")

    private String versionDownloadUrl;

    public UpdateCustomVersionConfigReq withCustomReleaseNote(String customReleaseNote) {
        this.customReleaseNote = customReleaseNote;
        return this;
    }

    /**
     * 自定义描述
     * @return customReleaseNote
     */
    public String getCustomReleaseNote() {
        return customReleaseNote;
    }

    public void setCustomReleaseNote(String customReleaseNote) {
        this.customReleaseNote = customReleaseNote;
    }

    public UpdateCustomVersionConfigReq withVersionDownloadUrl(String versionDownloadUrl) {
        this.versionDownloadUrl = versionDownloadUrl;
        return this;
    }

    /**
     * 版本下载地址
     * @return versionDownloadUrl
     */
    public String getVersionDownloadUrl() {
        return versionDownloadUrl;
    }

    public void setVersionDownloadUrl(String versionDownloadUrl) {
        this.versionDownloadUrl = versionDownloadUrl;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UpdateCustomVersionConfigReq that = (UpdateCustomVersionConfigReq) obj;
        return Objects.equals(this.customReleaseNote, that.customReleaseNote)
            && Objects.equals(this.versionDownloadUrl, that.versionDownloadUrl);
    }

    @Override
    public int hashCode() {
        return Objects.hash(customReleaseNote, versionDownloadUrl);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UpdateCustomVersionConfigReq {\n");
        sb.append("    customReleaseNote: ").append(toIndentedString(customReleaseNote)).append("\n");
        sb.append("    versionDownloadUrl: ").append(toIndentedString(versionDownloadUrl)).append("\n");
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
