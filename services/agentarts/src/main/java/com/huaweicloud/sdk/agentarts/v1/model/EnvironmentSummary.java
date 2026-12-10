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
 * **参数解释**： 环境摘要信息。
 */
public class EnvironmentSummary {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "environment_id")

    private UUID environmentId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "name")

    private String name;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "description")

    private String description;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "network_config")

    private EnvironmentNetworkConfig networkConfig;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "associated_agents")

    private List<EnvironmentAgentBinding> associatedAgents = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "created_at")

    private OffsetDateTime createdAt;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "updated_at")

    private OffsetDateTime updatedAt;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags")

    private List<CoreAgentTagItem> tags = null;

    public EnvironmentSummary withEnvironmentId(UUID environmentId) {
        this.environmentId = environmentId;
        return this;
    }

    /**
     * **参数解释**： 环境唯一标识，由系统自动生成。 **取值范围**： 匹配标准的UUID格式（8-4-4-4-12的十六进制数字串，由连字符分隔），例如0451ff49-3c47-4049-851c-51c23fe7fe69。
     * @return environmentId
     */
    public UUID getEnvironmentId() {
        return environmentId;
    }

    public void setEnvironmentId(UUID environmentId) {
        this.environmentId = environmentId;
    }

    public EnvironmentSummary withName(String name) {
        this.name = name;
        return this;
    }

    /**
     * **参数解释**： 环境名称。 **取值范围**： 长度为2-48个字符，可包含中文、字母、数字、下划线和中划线。
     * @return name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public EnvironmentSummary withDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * **参数解释**： 环境描述信息。 **取值范围**： 长度为0-4096个字符。
     * @return description
     */
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public EnvironmentSummary withNetworkConfig(EnvironmentNetworkConfig networkConfig) {
        this.networkConfig = networkConfig;
        return this;
    }

    public EnvironmentSummary withNetworkConfig(Consumer<EnvironmentNetworkConfig> networkConfigSetter) {
        if (this.networkConfig == null) {
            this.networkConfig = new EnvironmentNetworkConfig();
            networkConfigSetter.accept(this.networkConfig);
        }

        return this;
    }

    /**
     * Get networkConfig
     * @return networkConfig
     */
    public EnvironmentNetworkConfig getNetworkConfig() {
        return networkConfig;
    }

    public void setNetworkConfig(EnvironmentNetworkConfig networkConfig) {
        this.networkConfig = networkConfig;
    }

    public EnvironmentSummary withAssociatedAgents(List<EnvironmentAgentBinding> associatedAgents) {
        this.associatedAgents = associatedAgents;
        return this;
    }

    public EnvironmentSummary addAssociatedAgentsItem(EnvironmentAgentBinding associatedAgentsItem) {
        if (this.associatedAgents == null) {
            this.associatedAgents = new ArrayList<>();
        }
        this.associatedAgents.add(associatedAgentsItem);
        return this;
    }

    public EnvironmentSummary withAssociatedAgents(Consumer<List<EnvironmentAgentBinding>> associatedAgentsSetter) {
        if (this.associatedAgents == null) {
            this.associatedAgents = new ArrayList<>();
        }
        associatedAgentsSetter.accept(this.associatedAgents);
        return this;
    }

    /**
     * **参数解释**： 关联到此环境的智能体列表，元素个数0-100个。 **取值范围**： 不涉及。
     * @return associatedAgents
     */
    public List<EnvironmentAgentBinding> getAssociatedAgents() {
        return associatedAgents;
    }

    public void setAssociatedAgents(List<EnvironmentAgentBinding> associatedAgents) {
        this.associatedAgents = associatedAgents;
    }

    public EnvironmentSummary withCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    /**
     * **参数解释**： 创建时间，UTC时间格式，格式为YYYY-MM-DDTHH:mm:ssZ，由系统自动生成。例如：2024-05-20T14:30:00Z。 **取值范围**： 不涉及。
     * @return createdAt
     */
    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public EnvironmentSummary withUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    /**
     * **参数解释**： 更新时间，UTC时间格式，格式为YYYY-MM-DDTHH:mm:ssZ，由系统自动生成。例如：2024-05-20T14:30:00Z。 **取值范围**： 不涉及。
     * @return updatedAt
     */
    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public EnvironmentSummary withTags(List<CoreAgentTagItem> tags) {
        this.tags = tags;
        return this;
    }

    public EnvironmentSummary addTagsItem(CoreAgentTagItem tagsItem) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        this.tags.add(tagsItem);
        return this;
    }

    public EnvironmentSummary withTags(Consumer<List<CoreAgentTagItem>> tagsSetter) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        tagsSetter.accept(this.tags);
        return this;
    }

    /**
     * **参数解释**： 环境标签列表，用于资源分类和权限控制。 **取值范围**： 不涉及。
     * @return tags
     */
    public List<CoreAgentTagItem> getTags() {
        return tags;
    }

    public void setTags(List<CoreAgentTagItem> tags) {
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
        EnvironmentSummary that = (EnvironmentSummary) obj;
        return Objects.equals(this.environmentId, that.environmentId) && Objects.equals(this.name, that.name)
            && Objects.equals(this.description, that.description)
            && Objects.equals(this.networkConfig, that.networkConfig)
            && Objects.equals(this.associatedAgents, that.associatedAgents)
            && Objects.equals(this.createdAt, that.createdAt) && Objects.equals(this.updatedAt, that.updatedAt)
            && Objects.equals(this.tags, that.tags);
    }

    @Override
    public int hashCode() {
        return Objects
            .hash(environmentId, name, description, networkConfig, associatedAgents, createdAt, updatedAt, tags);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class EnvironmentSummary {\n");
        sb.append("    environmentId: ").append(toIndentedString(environmentId)).append("\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
        sb.append("    networkConfig: ").append(toIndentedString(networkConfig)).append("\n");
        sb.append("    associatedAgents: ").append(toIndentedString(associatedAgents)).append("\n");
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
