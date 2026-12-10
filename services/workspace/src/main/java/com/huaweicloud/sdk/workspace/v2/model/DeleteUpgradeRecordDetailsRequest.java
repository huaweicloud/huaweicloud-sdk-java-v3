package com.huaweicloud.sdk.workspace.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * Request Object
 */
public class DeleteUpgradeRecordDetailsRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "body")

    private DeleteUpgradeRecordDetailsReq body;

    public DeleteUpgradeRecordDetailsRequest withBody(DeleteUpgradeRecordDetailsReq body) {
        this.body = body;
        return this;
    }

    public DeleteUpgradeRecordDetailsRequest withBody(Consumer<DeleteUpgradeRecordDetailsReq> bodySetter) {
        if (this.body == null) {
            this.body = new DeleteUpgradeRecordDetailsReq();
            bodySetter.accept(this.body);
        }

        return this;
    }

    /**
     * Get body
     * @return body
     */
    public DeleteUpgradeRecordDetailsReq getBody() {
        return body;
    }

    public void setBody(DeleteUpgradeRecordDetailsReq body) {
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
        DeleteUpgradeRecordDetailsRequest that = (DeleteUpgradeRecordDetailsRequest) obj;
        return Objects.equals(this.body, that.body);
    }

    @Override
    public int hashCode() {
        return Objects.hash(body);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class DeleteUpgradeRecordDetailsRequest {\n");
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
