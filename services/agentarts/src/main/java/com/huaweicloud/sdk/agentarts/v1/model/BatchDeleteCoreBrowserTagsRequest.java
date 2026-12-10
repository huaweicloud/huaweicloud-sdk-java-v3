package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * Request Object
 */
public class BatchDeleteCoreBrowserTagsRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "browser_id")

    private String browserId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "body")

    private BatchDeleteCoreBrowserTagsRequestBody body;

    public BatchDeleteCoreBrowserTagsRequest withBrowserId(String browserId) {
        this.browserId = browserId;
        return this;
    }

    /**
     * **参数解释：** 浏览器标识符，用于路由和 WebSocket 路径。 **取值范围：** 不涉及。
     * @return browserId
     */
    public String getBrowserId() {
        return browserId;
    }

    public void setBrowserId(String browserId) {
        this.browserId = browserId;
    }

    public BatchDeleteCoreBrowserTagsRequest withBody(BatchDeleteCoreBrowserTagsRequestBody body) {
        this.body = body;
        return this;
    }

    public BatchDeleteCoreBrowserTagsRequest withBody(Consumer<BatchDeleteCoreBrowserTagsRequestBody> bodySetter) {
        if (this.body == null) {
            this.body = new BatchDeleteCoreBrowserTagsRequestBody();
            bodySetter.accept(this.body);
        }

        return this;
    }

    /**
     * Get body
     * @return body
     */
    public BatchDeleteCoreBrowserTagsRequestBody getBody() {
        return body;
    }

    public void setBody(BatchDeleteCoreBrowserTagsRequestBody body) {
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
        BatchDeleteCoreBrowserTagsRequest that = (BatchDeleteCoreBrowserTagsRequest) obj;
        return Objects.equals(this.browserId, that.browserId) && Objects.equals(this.body, that.body);
    }

    @Override
    public int hashCode() {
        return Objects.hash(browserId, body);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class BatchDeleteCoreBrowserTagsRequest {\n");
        sb.append("    browserId: ").append(toIndentedString(browserId)).append("\n");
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
