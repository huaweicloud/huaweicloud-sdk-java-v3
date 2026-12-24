package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.huaweicloud.sdk.core.SdkResponse;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Consumer;

/**
 * Response Object
 */
public class ShowCoreAgentProjectResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "agent_project_id")

    private UUID agentProjectId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "name")

    private String name;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "description")

    private String description;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags")

    private List<CoreRunTagItemResp> tags = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "created_at")

    private OffsetDateTime createdAt;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "updated_at")

    private OffsetDateTime updatedAt;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "agents")

    private List<CoreAgentProjectBoundAgentItem> agents = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "registry_id")

    private UUID registryId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "coordinator_agent_id")

    private UUID coordinatorAgentId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "knowledge_base_ids")

    private List<UUID> knowledgeBaseIds = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "memory_ids")

    private List<UUID> memoryIds = null;

    public ShowCoreAgentProjectResponse withAgentProjectId(UUID agentProjectId) {
        this.agentProjectId = agentProjectId;
        return this;
    }

    /**
     * **参数解释**： 项目ID，创建时由服务端生成。 **约束限制**： 不涉及。 **取值范围**： 标准UUID格式（8-4-4-4-12，由连字符分隔），长度为36个字符。 **默认取值**： 不涉及。 
     * @return agentProjectId
     */
    public UUID getAgentProjectId() {
        return agentProjectId;
    }

    public void setAgentProjectId(UUID agentProjectId) {
        this.agentProjectId = agentProjectId;
    }

    public ShowCoreAgentProjectResponse withName(String name) {
        this.name = name;
        return this;
    }

    /**
     * **参数解释**： 项目名称，当前租户内唯一。 **约束限制**： 不能包含半角冒号(:)。 **取值范围**： 长度为1-48个字符，支持中文。 **默认取值**： 不涉及。 
     * @return name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ShowCoreAgentProjectResponse withDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * **参数解释**： 项目描述。 **约束限制**： 不涉及。 **取值范围**： 长度为0-1000个字符。 **默认取值**： 不涉及。 
     * @return description
     */
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ShowCoreAgentProjectResponse withTags(List<CoreRunTagItemResp> tags) {
        this.tags = tags;
        return this;
    }

    public ShowCoreAgentProjectResponse addTagsItem(CoreRunTagItemResp tagsItem) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        this.tags.add(tagsItem);
        return this;
    }

    public ShowCoreAgentProjectResponse withTags(Consumer<List<CoreRunTagItemResp>> tagsSetter) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        tagsSetter.accept(this.tags);
        return this;
    }

    /**
     * **参数解释**： 用户标签列表（不含系统标签）。 **约束限制**： 元素个数为0-20个。 **取值范围**： 不涉及。 **默认取值**： 不涉及。 
     * @return tags
     */
    public List<CoreRunTagItemResp> getTags() {
        return tags;
    }

    public void setTags(List<CoreRunTagItemResp> tags) {
        this.tags = tags;
    }

    public ShowCoreAgentProjectResponse withCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    /**
     * **参数解释**： 创建时间。 **约束限制**： 不涉及。 **取值范围**： UTC时间，格式yyyy-MM-dd'T'HH:mm:ss'Z'。 **默认取值**： 不涉及。 
     * @return createdAt
     */
    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public ShowCoreAgentProjectResponse withUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    /**
     * **参数解释**： 最近更新时间。 **约束限制**： 不涉及。 **取值范围**： UTC时间，格式yyyy-MM-dd'T'HH:mm:ss'Z'。 **默认取值**： 不涉及。 
     * @return updatedAt
     */
    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public ShowCoreAgentProjectResponse withAgents(List<CoreAgentProjectBoundAgentItem> agents) {
        this.agents = agents;
        return this;
    }

    public ShowCoreAgentProjectResponse addAgentsItem(CoreAgentProjectBoundAgentItem agentsItem) {
        if (this.agents == null) {
            this.agents = new ArrayList<>();
        }
        this.agents.add(agentsItem);
        return this;
    }

    public ShowCoreAgentProjectResponse withAgents(Consumer<List<CoreAgentProjectBoundAgentItem>> agentsSetter) {
        if (this.agents == null) {
            this.agents = new ArrayList<>();
        }
        agentsSetter.accept(this.agents);
        return this;
    }

    /**
     * **参数解释**： 项目已绑定的全部智能体详情，字段与已绑定智能体列表接口一致，含is_coordinator主智能体标识。按绑定时间倒序排列，时间相同时按ID升序；仅返回智能体本体仍存在的绑定，可见范围与已绑定智能体列表接口一致。is_coordinator与coordinator_agent_id取值一致，同一响应内恰有一个条目为true（未设置主智能体时全部为false）。 **约束限制**： 不涉及。 **取值范围**： 元素为已绑定智能体列表项；无绑定时为空数组。 **默认取值**： 不涉及。 
     * @return agents
     */
    public List<CoreAgentProjectBoundAgentItem> getAgents() {
        return agents;
    }

    public void setAgents(List<CoreAgentProjectBoundAgentItem> agents) {
        this.agents = agents;
    }

    public ShowCoreAgentProjectResponse withRegistryId(UUID registryId) {
        this.registryId = registryId;
        return this;
    }

    /**
     * **参数解释**： 项目关联的注册表ID（项目至多关联一个注册表），创建时必填，创建后可经PUT更新修改。 **约束限制**： 不涉及。 **取值范围**： 标准UUID格式；未设置时不返回该字段。 **默认取值**： 不涉及。 
     * @return registryId
     */
    public UUID getRegistryId() {
        return registryId;
    }

    public void setRegistryId(UUID registryId) {
        this.registryId = registryId;
    }

    public ShowCoreAgentProjectResponse withCoordinatorAgentId(UUID coordinatorAgentId) {
        this.coordinatorAgentId = coordinatorAgentId;
        return this;
    }

    /**
     * **参数解释**： 项目主智能体（coordinator）ID（项目内至多一个，由项目单列标识；仅当指向的智能体本体仍存在时返回）。创建响应在请求指定主智能体时返回该字段；详情、更新与PATCH响应中，该字段与agents条目的is_coordinator标识保持一致。 **约束限制**： 不涉及。 **取值范围**： 标准UUID格式；未设置主智能体或主智能体已删除时不返回该字段。 **默认取值**： 不涉及。 
     * @return coordinatorAgentId
     */
    public UUID getCoordinatorAgentId() {
        return coordinatorAgentId;
    }

    public void setCoordinatorAgentId(UUID coordinatorAgentId) {
        this.coordinatorAgentId = coordinatorAgentId;
    }

    public ShowCoreAgentProjectResponse withKnowledgeBaseIds(List<UUID> knowledgeBaseIds) {
        this.knowledgeBaseIds = knowledgeBaseIds;
        return this;
    }

    public ShowCoreAgentProjectResponse addKnowledgeBaseIdsItem(UUID knowledgeBaseIdsItem) {
        if (this.knowledgeBaseIds == null) {
            this.knowledgeBaseIds = new ArrayList<>();
        }
        this.knowledgeBaseIds.add(knowledgeBaseIdsItem);
        return this;
    }

    public ShowCoreAgentProjectResponse withKnowledgeBaseIds(Consumer<List<UUID>> knowledgeBaseIdsSetter) {
        if (this.knowledgeBaseIds == null) {
            this.knowledgeBaseIds = new ArrayList<>();
        }
        knowledgeBaseIdsSetter.accept(this.knowledgeBaseIds);
        return this;
    }

    /**
     * **参数解释**： 项目关联的全部知识库ID（规范化小写，按ID升序）。 **约束限制**： 不涉及。 **取值范围**： 元素为标准UUID格式；无关联时为空数组。 **默认取值**： 不涉及。 
     * @return knowledgeBaseIds
     */
    public List<UUID> getKnowledgeBaseIds() {
        return knowledgeBaseIds;
    }

    public void setKnowledgeBaseIds(List<UUID> knowledgeBaseIds) {
        this.knowledgeBaseIds = knowledgeBaseIds;
    }

    public ShowCoreAgentProjectResponse withMemoryIds(List<UUID> memoryIds) {
        this.memoryIds = memoryIds;
        return this;
    }

    public ShowCoreAgentProjectResponse addMemoryIdsItem(UUID memoryIdsItem) {
        if (this.memoryIds == null) {
            this.memoryIds = new ArrayList<>();
        }
        this.memoryIds.add(memoryIdsItem);
        return this;
    }

    public ShowCoreAgentProjectResponse withMemoryIds(Consumer<List<UUID>> memoryIdsSetter) {
        if (this.memoryIds == null) {
            this.memoryIds = new ArrayList<>();
        }
        memoryIdsSetter.accept(this.memoryIds);
        return this;
    }

    /**
     * **参数解释**： 项目关联的全部记忆库ID（memory-core space_id），按关联时间倒序排列，时间相同时按ID升序，排序规则与记忆库关联列表接口一致。 **约束限制**： 项目与记忆库1:1，至多1个元素。 **取值范围**： 元素为标准UUID格式；无关联时为空数组。 **默认取值**： 不涉及。 
     * @return memoryIds
     */
    public List<UUID> getMemoryIds() {
        return memoryIds;
    }

    public void setMemoryIds(List<UUID> memoryIds) {
        this.memoryIds = memoryIds;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ShowCoreAgentProjectResponse that = (ShowCoreAgentProjectResponse) obj;
        return Objects.equals(this.agentProjectId, that.agentProjectId) && Objects.equals(this.name, that.name)
            && Objects.equals(this.description, that.description) && Objects.equals(this.tags, that.tags)
            && Objects.equals(this.createdAt, that.createdAt) && Objects.equals(this.updatedAt, that.updatedAt)
            && Objects.equals(this.agents, that.agents) && Objects.equals(this.registryId, that.registryId)
            && Objects.equals(this.coordinatorAgentId, that.coordinatorAgentId)
            && Objects.equals(this.knowledgeBaseIds, that.knowledgeBaseIds)
            && Objects.equals(this.memoryIds, that.memoryIds);
    }

    @Override
    public int hashCode() {
        return Objects.hash(agentProjectId,
            name,
            description,
            tags,
            createdAt,
            updatedAt,
            agents,
            registryId,
            coordinatorAgentId,
            knowledgeBaseIds,
            memoryIds);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ShowCoreAgentProjectResponse {\n");
        sb.append("    agentProjectId: ").append(toIndentedString(agentProjectId)).append("\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
        sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
        sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
        sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
        sb.append("    agents: ").append(toIndentedString(agents)).append("\n");
        sb.append("    registryId: ").append(toIndentedString(registryId)).append("\n");
        sb.append("    coordinatorAgentId: ").append(toIndentedString(coordinatorAgentId)).append("\n");
        sb.append("    knowledgeBaseIds: ").append(toIndentedString(knowledgeBaseIds)).append("\n");
        sb.append("    memoryIds: ").append(toIndentedString(memoryIds)).append("\n");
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
