package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 下载临时路径请求
 */
public class DownLoadPathReq {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "expires")

    private Long expires;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "path")

    private String path;

    public DownLoadPathReq withExpires(Long expires) {
        this.expires = expires;
        return this;
    }

    /**
     * **参数解释**：带授权信息的URL的过期时间。 **约束限制**：0-86400。 **取值范围**：不涉及。 **默认取值**：3000。
     * minimum: 0
     * maximum: 86400
     * @return expires
     */
    public Long getExpires() {
        return expires;
    }

    public void setExpires(Long expires) {
        this.expires = expires;
    }

    public DownLoadPathReq withPath(String path) {
        this.path = path;
        return this;
    }

    /**
     * **参数解释**：要下载文件的对象名。 **约束限制**：不涉及。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return path
     */
    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DownLoadPathReq that = (DownLoadPathReq) obj;
        return Objects.equals(this.expires, that.expires) && Objects.equals(this.path, that.path);
    }

    @Override
    public int hashCode() {
        return Objects.hash(expires, path);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class DownLoadPathReq {\n");
        sb.append("    expires: ").append(toIndentedString(expires)).append("\n");
        sb.append("    path: ").append(toIndentedString(path)).append("\n");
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
