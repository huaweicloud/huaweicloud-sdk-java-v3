package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.UUID;
import java.util.function.Consumer;

/**
 * Request Object
 */
public class BatchDeleteCoreRuntimeEndpointTagsRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "endpoint_id")

    private UUID endpointId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "body")

    private BatchDeleteRuntimeEndpointTagsRequestBody body;

    public BatchDeleteCoreRuntimeEndpointTagsRequest withEndpointId(UUID endpointId) {
        this.endpointId = endpointId;
        return this;
    }

    /**
     * 访问方式ID，用于唯一标识一个Agent运行时访问方式实例。
     * @return endpointId
     */
    public UUID getEndpointId() {
        return endpointId;
    }

    public void setEndpointId(UUID endpointId) {
        this.endpointId = endpointId;
    }

    public BatchDeleteCoreRuntimeEndpointTagsRequest withBody(BatchDeleteRuntimeEndpointTagsRequestBody body) {
        this.body = body;
        return this;
    }

    public BatchDeleteCoreRuntimeEndpointTagsRequest withBody(
        Consumer<BatchDeleteRuntimeEndpointTagsRequestBody> bodySetter) {
        if (this.body == null) {
            this.body = new BatchDeleteRuntimeEndpointTagsRequestBody();
            bodySetter.accept(this.body);
        }

        return this;
    }

    /**
     * Get body
     * @return body
     */
    public BatchDeleteRuntimeEndpointTagsRequestBody getBody() {
        return body;
    }

    public void setBody(BatchDeleteRuntimeEndpointTagsRequestBody body) {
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
        BatchDeleteCoreRuntimeEndpointTagsRequest that = (BatchDeleteCoreRuntimeEndpointTagsRequest) obj;
        return Objects.equals(this.endpointId, that.endpointId) && Objects.equals(this.body, that.body);
    }

    @Override
    public int hashCode() {
        return Objects.hash(endpointId, body);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class BatchDeleteCoreRuntimeEndpointTagsRequest {\n");
        sb.append("    endpointId: ").append(toIndentedString(endpointId)).append("\n");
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
