package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.UUID;
import java.util.function.Consumer;

/**
 * Request Object
 */
public class CreateCoreAgentProjectTaskRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "agent_project_id")

    private UUID agentProjectId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "body")

    private CreateCoreAgentProjectTaskRequestBody body;

    public CreateCoreAgentProjectTaskRequest withAgentProjectId(UUID agentProjectId) {
        this.agentProjectId = agentProjectId;
        return this;
    }

    /**
     * **参数解释**： 项目ID，用于唯一标识一个项目。可以通过AgentArts智能体运行时控制台的项目列表页或者项目列表接口（ListCoreAgentProjects）获取。 **约束限制**： 不涉及。 **取值范围**： 匹配标准的UUID格式（8-4-4-4-12的十六进制数字串，由连字符分隔），符合正则条件`^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$`。 **默认取值**： 不涉及。
     * @return agentProjectId
     */
    public UUID getAgentProjectId() {
        return agentProjectId;
    }

    public void setAgentProjectId(UUID agentProjectId) {
        this.agentProjectId = agentProjectId;
    }

    public CreateCoreAgentProjectTaskRequest withBody(CreateCoreAgentProjectTaskRequestBody body) {
        this.body = body;
        return this;
    }

    public CreateCoreAgentProjectTaskRequest withBody(Consumer<CreateCoreAgentProjectTaskRequestBody> bodySetter) {
        if (this.body == null) {
            this.body = new CreateCoreAgentProjectTaskRequestBody();
            bodySetter.accept(this.body);
        }

        return this;
    }

    /**
     * Get body
     * @return body
     */
    public CreateCoreAgentProjectTaskRequestBody getBody() {
        return body;
    }

    public void setBody(CreateCoreAgentProjectTaskRequestBody body) {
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
        CreateCoreAgentProjectTaskRequest that = (CreateCoreAgentProjectTaskRequest) obj;
        return Objects.equals(this.agentProjectId, that.agentProjectId) && Objects.equals(this.body, that.body);
    }

    @Override
    public int hashCode() {
        return Objects.hash(agentProjectId, body);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CreateCoreAgentProjectTaskRequest {\n");
        sb.append("    agentProjectId: ").append(toIndentedString(agentProjectId)).append("\n");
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
