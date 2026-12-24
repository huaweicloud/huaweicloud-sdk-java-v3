package com.huaweicloud.sdk.elb.v3.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * Request Object
 */
public class CreateMemberHealthCheckJobRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "member_id")

    private String memberId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "body")

    private CreateMemberHealthCheckJobRequestBody body;

    public CreateMemberHealthCheckJobRequest withMemberId(String memberId) {
        this.memberId = memberId;
        return this;
    }

    /**
     * **参数解释**： 后端服务器ID。获取方式请参见[查询后端服务器列表](ListMembers.xml)或[后端服务器全局列表](ListAllMembers.xml)。  **约束限制**： 不涉及  **取值范围**： 不涉及  **默认取值**： 不涉及
     * @return memberId
     */
    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public CreateMemberHealthCheckJobRequest withBody(CreateMemberHealthCheckJobRequestBody body) {
        this.body = body;
        return this;
    }

    public CreateMemberHealthCheckJobRequest withBody(Consumer<CreateMemberHealthCheckJobRequestBody> bodySetter) {
        if (this.body == null) {
            this.body = new CreateMemberHealthCheckJobRequestBody();
            bodySetter.accept(this.body);
        }

        return this;
    }

    /**
     * Get body
     * @return body
     */
    public CreateMemberHealthCheckJobRequestBody getBody() {
        return body;
    }

    public void setBody(CreateMemberHealthCheckJobRequestBody body) {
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
        CreateMemberHealthCheckJobRequest that = (CreateMemberHealthCheckJobRequest) obj;
        return Objects.equals(this.memberId, that.memberId) && Objects.equals(this.body, that.body);
    }

    @Override
    public int hashCode() {
        return Objects.hash(memberId, body);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CreateMemberHealthCheckJobRequest {\n");
        sb.append("    memberId: ").append(toIndentedString(memberId)).append("\n");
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
