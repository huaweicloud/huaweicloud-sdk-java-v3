package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.huaweicloud.sdk.core.SdkResponse;

import java.util.Objects;

/**
 * Response Object
 */
public class CreateAssetFileDownLoadPathResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "signedurl")

    private String signedurl;

    public CreateAssetFileDownLoadPathResponse withSignedurl(String signedurl) {
        this.signedurl = signedurl;
        return this;
    }

    /**
     * **参数解释**：资产文件下载临时路径。
     * @return signedurl
     */
    public String getSignedurl() {
        return signedurl;
    }

    public void setSignedurl(String signedurl) {
        this.signedurl = signedurl;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CreateAssetFileDownLoadPathResponse that = (CreateAssetFileDownLoadPathResponse) obj;
        return Objects.equals(this.signedurl, that.signedurl);
    }

    @Override
    public int hashCode() {
        return Objects.hash(signedurl);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CreateAssetFileDownLoadPathResponse {\n");
        sb.append("    signedurl: ").append(toIndentedString(signedurl)).append("\n");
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
