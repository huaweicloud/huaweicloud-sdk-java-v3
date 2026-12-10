package com.huaweicloud.sdk.workspace.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * Request Object
 */
public class UpdateCustomVersionConfigRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "version_config_id")

    private String versionConfigId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "body")

    private UpdateCustomVersionConfigReq body;

    public UpdateCustomVersionConfigRequest withVersionConfigId(String versionConfigId) {
        this.versionConfigId = versionConfigId;
        return this;
    }

    /**
     * 版本配置ID
     * @return versionConfigId
     */
    public String getVersionConfigId() {
        return versionConfigId;
    }

    public void setVersionConfigId(String versionConfigId) {
        this.versionConfigId = versionConfigId;
    }

    public UpdateCustomVersionConfigRequest withBody(UpdateCustomVersionConfigReq body) {
        this.body = body;
        return this;
    }

    public UpdateCustomVersionConfigRequest withBody(Consumer<UpdateCustomVersionConfigReq> bodySetter) {
        if (this.body == null) {
            this.body = new UpdateCustomVersionConfigReq();
            bodySetter.accept(this.body);
        }

        return this;
    }

    /**
     * Get body
     * @return body
     */
    public UpdateCustomVersionConfigReq getBody() {
        return body;
    }

    public void setBody(UpdateCustomVersionConfigReq body) {
        this.body = body;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UpdateCustomVersionConfigRequest that = (UpdateCustomVersionConfigRequest) obj;
        return Objects.equals(this.versionConfigId, that.versionConfigId) && Objects.equals(this.body, that.body);
    }

    @Override
    public int hashCode() {
        return Objects.hash(versionConfigId, body);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UpdateCustomVersionConfigRequest {\n");
        sb.append("    versionConfigId: ").append(toIndentedString(versionConfigId)).append("\n");
        sb.append("    body: ").append(toIndentedString(body)).append("\n");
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
