package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.UUID;
import java.util.function.Consumer;

/**
 * Request Object
 */
public class UpdateCoreAgentProjectTaskStatusRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "agent_project_id")

    private UUID agentProjectId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "task_id")

    private UUID taskId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "body")

    private UpdateCoreAgentProjectTaskStatusRequestBody body;

    public UpdateCoreAgentProjectTaskStatusRequest withAgentProjectId(UUID agentProjectId) {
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

    public UpdateCoreAgentProjectTaskStatusRequest withTaskId(UUID taskId) {
        this.taskId = taskId;
        return this;
    }

    /**
     * **参数解释**： 任务ID，用于唯一标识一个项目任务。可以通过AgentArts智能体运行时控制台或者项目查询接口获取。 **约束限制**： 不涉及。 **取值范围**： 匹配标准的UUID格式（8-4-4-4-12的十六进制数字串，由连字符分隔），符合正则条件`^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$`。 **默认取值**： 不涉及。
     * @return taskId
     */
    public UUID getTaskId() {
        return taskId;
    }

    public void setTaskId(UUID taskId) {
        this.taskId = taskId;
    }

    public UpdateCoreAgentProjectTaskStatusRequest withBody(UpdateCoreAgentProjectTaskStatusRequestBody body) {
        this.body = body;
        return this;
    }

    public UpdateCoreAgentProjectTaskStatusRequest withBody(
        Consumer<UpdateCoreAgentProjectTaskStatusRequestBody> bodySetter) {
        if (this.body == null) {
            this.body = new UpdateCoreAgentProjectTaskStatusRequestBody();
            bodySetter.accept(this.body);
        }

        return this;
    }

    /**
     * Get body
     * @return body
     */
    public UpdateCoreAgentProjectTaskStatusRequestBody getBody() {
        return body;
    }

    public void setBody(UpdateCoreAgentProjectTaskStatusRequestBody body) {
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
        UpdateCoreAgentProjectTaskStatusRequest that = (UpdateCoreAgentProjectTaskStatusRequest) obj;
        return Objects.equals(this.agentProjectId, that.agentProjectId) && Objects.equals(this.taskId, that.taskId)
            && Objects.equals(this.body, that.body);
    }

    @Override
    public int hashCode() {
        return Objects.hash(agentProjectId, taskId, body);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UpdateCoreAgentProjectTaskStatusRequest {\n");
        sb.append("    agentProjectId: ").append(toIndentedString(agentProjectId)).append("\n");
        sb.append("    taskId: ").append(toIndentedString(taskId)).append("\n");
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
