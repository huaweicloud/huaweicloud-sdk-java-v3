package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * Request Object
 */
public class UpdateHypernodeMetadataRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hypernode_id")

    private String hypernodeId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "body")

    private UpdateHypernodeMetadataRequestBody body;

    public UpdateHypernodeMetadataRequest withHypernodeId(String hypernodeId) {
        this.hypernodeId = hypernodeId;
        return this;
    }

    /**
     * **参数解释**: 超节点唯一标识UUID。 **约束限制**: 不涉及。 **取值范围**: UUID格式，[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}。 **默认取值**: 不涉及。 
     * @return hypernodeId
     */
    public String getHypernodeId() {
        return hypernodeId;
    }

    public void setHypernodeId(String hypernodeId) {
        this.hypernodeId = hypernodeId;
    }

    public UpdateHypernodeMetadataRequest withBody(UpdateHypernodeMetadataRequestBody body) {
        this.body = body;
        return this;
    }

    public UpdateHypernodeMetadataRequest withBody(Consumer<UpdateHypernodeMetadataRequestBody> bodySetter) {
        if (this.body == null) {
            this.body = new UpdateHypernodeMetadataRequestBody();
            bodySetter.accept(this.body);
        }

        return this;
    }

    /**
     * Get body
     * @return body
     */
    public UpdateHypernodeMetadataRequestBody getBody() {
        return body;
    }

    public void setBody(UpdateHypernodeMetadataRequestBody body) {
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
        UpdateHypernodeMetadataRequest that = (UpdateHypernodeMetadataRequest) obj;
        return Objects.equals(this.hypernodeId, that.hypernodeId) && Objects.equals(this.body, that.body);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hypernodeId, body);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UpdateHypernodeMetadataRequest {\n");
        sb.append("    hypernodeId: ").append(toIndentedString(hypernodeId)).append("\n");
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
