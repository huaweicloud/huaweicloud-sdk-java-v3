package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Consumer;

/**
 * **参数解释**： 智能体列表项（共享AgentItem字段；已绑定智能体列表使用 CoreAgentProjectBoundAgentItem，在其字段基础上追加 is_coordinator 主智能体标识）。 **取值范围**： 不涉及。 
 */
public class CoreAgentProjectAgentItem {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "agent_id")

    private UUID agentId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "name")

    private String name;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "environment_id")

    private UUID environmentId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "agent_gateway_id")

    private UUID agentGatewayId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "description")

    private String description;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "harness")

    private String harness;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "model")

    private List<CoreAgentProjectModelConfig> model = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "latest_version")

    private String latestVersion;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "created_at")

    private OffsetDateTime createdAt;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "updated_at")

    private OffsetDateTime updatedAt;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags")

    private List<CoreRunTagItemResp> tags = null;

    public CoreAgentProjectAgentItem withAgentId(UUID agentId) {
        this.agentId = agentId;
        return this;
    }

    /**
     * **参数解释**： 智能体ID。 **取值范围**： 标准UUID格式，长度为36个字符。 
     * @return agentId
     */
    public UUID getAgentId() {
        return agentId;
    }

    public void setAgentId(UUID agentId) {
        this.agentId = agentId;
    }

    public CoreAgentProjectAgentItem withName(String name) {
        this.name = name;
        return this;
    }

    /**
     * **参数解释**： 智能体名称。 **取值范围**： 不涉及。 
     * @return name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CoreAgentProjectAgentItem withEnvironmentId(UUID environmentId) {
        this.environmentId = environmentId;
        return this;
    }

    /**
     * **参数解释**： 智能体所属环境ID。 **取值范围**： 标准UUID格式。 
     * @return environmentId
     */
    public UUID getEnvironmentId() {
        return environmentId;
    }

    public void setEnvironmentId(UUID environmentId) {
        this.environmentId = environmentId;
    }

    public CoreAgentProjectAgentItem withAgentGatewayId(UUID agentGatewayId) {
        this.agentGatewayId = agentGatewayId;
        return this;
    }

    /**
     * **参数解释**： 智能体网关ID。 **取值范围**： 标准UUID格式。 
     * @return agentGatewayId
     */
    public UUID getAgentGatewayId() {
        return agentGatewayId;
    }

    public void setAgentGatewayId(UUID agentGatewayId) {
        this.agentGatewayId = agentGatewayId;
    }

    public CoreAgentProjectAgentItem withDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * **参数解释**： 智能体描述。 **取值范围**： 不涉及。 
     * @return description
     */
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public CoreAgentProjectAgentItem withHarness(String harness) {
        this.harness = harness;
        return this;
    }

    /**
     * **参数解释**： 智能体运行框架标识。 **取值范围**： 不涉及。 
     * @return harness
     */
    public String getHarness() {
        return harness;
    }

    public void setHarness(String harness) {
        this.harness = harness;
    }

    public CoreAgentProjectAgentItem withModel(List<CoreAgentProjectModelConfig> model) {
        this.model = model;
        return this;
    }

    public CoreAgentProjectAgentItem addModelItem(CoreAgentProjectModelConfig modelItem) {
        if (this.model == null) {
            this.model = new ArrayList<>();
        }
        this.model.add(modelItem);
        return this;
    }

    public CoreAgentProjectAgentItem withModel(Consumer<List<CoreAgentProjectModelConfig>> modelSetter) {
        if (this.model == null) {
            this.model = new ArrayList<>();
        }
        modelSetter.accept(this.model);
        return this;
    }

    /**
     * **参数解释**： 模型配置列表。 **取值范围**： 不涉及。 
     * @return model
     */
    public List<CoreAgentProjectModelConfig> getModel() {
        return model;
    }

    public void setModel(List<CoreAgentProjectModelConfig> model) {
        this.model = model;
    }

    public CoreAgentProjectAgentItem withLatestVersion(String latestVersion) {
        this.latestVersion = latestVersion;
        return this;
    }

    /**
     * **参数解释**： 最新版本号。 **取值范围**： 不涉及。 
     * @return latestVersion
     */
    public String getLatestVersion() {
        return latestVersion;
    }

    public void setLatestVersion(String latestVersion) {
        this.latestVersion = latestVersion;
    }

    public CoreAgentProjectAgentItem withCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    /**
     * **参数解释**： 创建时间。 **取值范围**： UTC时间，格式yyyy-MM-dd'T'HH:mm:ss'Z'。 
     * @return createdAt
     */
    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public CoreAgentProjectAgentItem withUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    /**
     * **参数解释**： 最近更新时间。 **取值范围**： UTC时间，格式yyyy-MM-dd'T'HH:mm:ss'Z'。 
     * @return updatedAt
     */
    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public CoreAgentProjectAgentItem withTags(List<CoreRunTagItemResp> tags) {
        this.tags = tags;
        return this;
    }

    public CoreAgentProjectAgentItem addTagsItem(CoreRunTagItemResp tagsItem) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        this.tags.add(tagsItem);
        return this;
    }

    public CoreAgentProjectAgentItem withTags(Consumer<List<CoreRunTagItemResp>> tagsSetter) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        tagsSetter.accept(this.tags);
        return this;
    }

    /**
     * **参数解释**： 用户标签列表（不含系统标签）。 **取值范围**： 不涉及。 
     * @return tags
     */
    public List<CoreRunTagItemResp> getTags() {
        return tags;
    }

    public void setTags(List<CoreRunTagItemResp> tags) {
        this.tags = tags;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CoreAgentProjectAgentItem that = (CoreAgentProjectAgentItem) obj;
        return Objects.equals(this.agentId, that.agentId) && Objects.equals(this.name, that.name)
            && Objects.equals(this.environmentId, that.environmentId)
            && Objects.equals(this.agentGatewayId, that.agentGatewayId)
            && Objects.equals(this.description, that.description) && Objects.equals(this.harness, that.harness)
            && Objects.equals(this.model, that.model) && Objects.equals(this.latestVersion, that.latestVersion)
            && Objects.equals(this.createdAt, that.createdAt) && Objects.equals(this.updatedAt, that.updatedAt)
            && Objects.equals(this.tags, that.tags);
    }

    @Override
    public int hashCode() {
        return Objects.hash(agentId,
            name,
            environmentId,
            agentGatewayId,
            description,
            harness,
            model,
            latestVersion,
            createdAt,
            updatedAt,
            tags);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CoreAgentProjectAgentItem {\n");
        sb.append("    agentId: ").append(toIndentedString(agentId)).append("\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    environmentId: ").append(toIndentedString(environmentId)).append("\n");
        sb.append("    agentGatewayId: ").append(toIndentedString(agentGatewayId)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
        sb.append("    harness: ").append(toIndentedString(harness)).append("\n");
        sb.append("    model: ").append(toIndentedString(model)).append("\n");
        sb.append("    latestVersion: ").append(toIndentedString(latestVersion)).append("\n");
        sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
        sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
        sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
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
