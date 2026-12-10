package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.UUID;
import java.util.function.Consumer;

/**
 * Request Object
 */
public class UpdateCoreEnvironmentRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "environment_id")

    private UUID environmentId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "body")

    private UpdateEnvironmentRequestBody body;

    public UpdateCoreEnvironmentRequest withEnvironmentId(UUID environmentId) {
        this.environmentId = environmentId;
        return this;
    }

    /**
     * **参数解释**： 环境ID，用于唯一标识一个环境实例。获取方式：通过创建环境接口返回的environment_id字段获取，或通过查询环境列表接口获取，具体参见[查询环境列表](ListCoreEnvironments.xml)。 **约束限制**： 不涉及。 **取值范围**： 匹配标准的UUID格式（8-4-4-4-12的十六进制数字串，由连字符分隔），例如0451ff49-3c47-4049-851c-51c23fe7fe69。 **默认取值**： 不涉及。
     * @return environmentId
     */
    public UUID getEnvironmentId() {
        return environmentId;
    }

    public void setEnvironmentId(UUID environmentId) {
        this.environmentId = environmentId;
    }

    public UpdateCoreEnvironmentRequest withBody(UpdateEnvironmentRequestBody body) {
        this.body = body;
        return this;
    }

    public UpdateCoreEnvironmentRequest withBody(Consumer<UpdateEnvironmentRequestBody> bodySetter) {
        if (this.body == null) {
            this.body = new UpdateEnvironmentRequestBody();
            bodySetter.accept(this.body);
        }

        return this;
    }

    /**
     * Get body
     * @return body
     */
    public UpdateEnvironmentRequestBody getBody() {
        return body;
    }

    public void setBody(UpdateEnvironmentRequestBody body) {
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
        UpdateCoreEnvironmentRequest that = (UpdateCoreEnvironmentRequest) obj;
        return Objects.equals(this.environmentId, that.environmentId) && Objects.equals(this.body, that.body);
    }

    @Override
    public int hashCode() {
        return Objects.hash(environmentId, body);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UpdateCoreEnvironmentRequest {\n");
        sb.append("    environmentId: ").append(toIndentedString(environmentId)).append("\n");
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
