package com.huaweicloud.sdk.workspace.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * Request Object
 */
public class RetryUpgradeRecordDetailRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "record_id")

    private Long recordId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "body")

    private RetryUpgradeRecordDetailRequestBody body;

    public RetryUpgradeRecordDetailRequest withRecordId(Long recordId) {
        this.recordId = recordId;
        return this;
    }

    /**
     * 记录ID
     * minimum: 0
     * maximum: 9007199254740992
     * @return recordId
     */
    public Long getRecordId() {
        return recordId;
    }

    public void setRecordId(Long recordId) {
        this.recordId = recordId;
    }

    public RetryUpgradeRecordDetailRequest withBody(RetryUpgradeRecordDetailRequestBody body) {
        this.body = body;
        return this;
    }

    public RetryUpgradeRecordDetailRequest withBody(Consumer<RetryUpgradeRecordDetailRequestBody> bodySetter) {
        if (this.body == null) {
            this.body = new RetryUpgradeRecordDetailRequestBody();
            bodySetter.accept(this.body);
        }

        return this;
    }

    /**
     * Get body
     * @return body
     */
    public RetryUpgradeRecordDetailRequestBody getBody() {
        return body;
    }

    public void setBody(RetryUpgradeRecordDetailRequestBody body) {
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
        RetryUpgradeRecordDetailRequest that = (RetryUpgradeRecordDetailRequest) obj;
        return Objects.equals(this.recordId, that.recordId) && Objects.equals(this.body, that.body);
    }

    @Override
    public int hashCode() {
        return Objects.hash(recordId, body);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class RetryUpgradeRecordDetailRequest {\n");
        sb.append("    recordId: ").append(toIndentedString(recordId)).append("\n");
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
