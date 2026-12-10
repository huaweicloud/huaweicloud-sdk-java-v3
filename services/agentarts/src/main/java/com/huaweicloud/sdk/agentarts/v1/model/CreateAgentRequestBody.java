package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Consumer;

/**
 * **参数解释**： 创建智能体请求体。智能体为最外层实体，整合模型、工具、技能、环境、身份、记忆等配置。 **约束限制**： - identity_configuration（入站身份认证）创建后不可修改。 - environment_id创建后可通过更新智能体接口切换，切换时要求新旧环境网络配置一致。 - skills上限50个，来源于我的资产。 - 模型依赖模型网关，选用等内容遵循模型管理模块定义。
 */
public class CreateAgentRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "name")

    private String name;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "description")

    private String description;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "environment_id")

    private UUID environmentId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "agent_gateway_id")

    private UUID agentGatewayId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "model")

    private List<AgentModelConfig> model = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "system_prompt")

    private String systemPrompt;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "allowed_tools")

    private List<String> allowedTools = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "skills")

    private List<AgentSkill> skills = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "identity_configuration")

    private CoreAgentIdentityConfiguration identityConfiguration;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "execution_agency_name")

    private String executionAgencyName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "lifecycle_config")

    private CreateAgentRequestBodyLifecycleConfig lifecycleConfig;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "observability")

    private CoreAgentObservabilityConfiguration observability;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags")

    private List<CoreAgentTagItem> tags = null;

    public CreateAgentRequestBody withName(String name) {
        this.name = name;
        return this;
    }

    /**
     * **参数解释**： 智能体名称。 **约束限制**： 同一账号下名称不可重复。 **取值范围**： 长度为2-40个字符，必须以小写字母开头、以小写字母或数字结尾，只能包含小写字母、数字和中划线。 **默认取值**： 不涉及。
     * @return name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CreateAgentRequestBody withDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * **参数解释**： 智能体描述信息。 **约束限制**： 不涉及。 **取值范围**： 长度为0-4096个字符。 **默认取值**： 不涉及。
     * @return description
     */
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public CreateAgentRequestBody withEnvironmentId(UUID environmentId) {
        this.environmentId = environmentId;
        return this;
    }

    /**
     * **参数解释**： 关联的环境ID，指定该智能体运行的环境。获取方式：通过创建环境接口返回的environment_id字段获取。 **约束限制**： 创建后可通过更新智能体接口切换，切换时要求新旧环境网络配置一致。 **取值范围**： 匹配标准的UUID格式（8-4-4-4-12的十六进制数字串，由连字符分隔），例如0451ff49-3c47-4049-851c-51c23fe7fe69。 **默认取值**： 不涉及。
     * @return environmentId
     */
    public UUID getEnvironmentId() {
        return environmentId;
    }

    public void setEnvironmentId(UUID environmentId) {
        this.environmentId = environmentId;
    }

    public CreateAgentRequestBody withAgentGatewayId(UUID agentGatewayId) {
        this.agentGatewayId = agentGatewayId;
        return this;
    }

    /**
     * **参数解释**： 智能体网关的唯一ID，用于智能体的入站流量路由。获取方式：通过AgentGateway的查询网关实例列表接口获取。 **约束限制**： 不涉及。 **取值范围**： 匹配标准的UUID格式（8-4-4-4-12的十六进制数字串，由连字符分隔），例如0451ff49-3c47-4049-851c-51c23fe7fe69。 **默认取值**： 不涉及。
     * @return agentGatewayId
     */
    public UUID getAgentGatewayId() {
        return agentGatewayId;
    }

    public void setAgentGatewayId(UUID agentGatewayId) {
        this.agentGatewayId = agentGatewayId;
    }

    public CreateAgentRequestBody withModel(List<AgentModelConfig> model) {
        this.model = model;
        return this;
    }

    public CreateAgentRequestBody addModelItem(AgentModelConfig modelItem) {
        if (this.model == null) {
            this.model = new ArrayList<>();
        }
        this.model.add(modelItem);
        return this;
    }

    public CreateAgentRequestBody withModel(Consumer<List<AgentModelConfig>> modelSetter) {
        if (this.model == null) {
            this.model = new ArrayList<>();
        }
        modelSetter.accept(this.model);
        return this;
    }

    /**
     * **参数解释**： 模型配置列表。 **约束限制**： - 必须配置1个模型。 **取值范围**： 不涉及。
     * @return model
     */
    public List<AgentModelConfig> getModel() {
        return model;
    }

    public void setModel(List<AgentModelConfig> model) {
        this.model = model;
    }

    public CreateAgentRequestBody withSystemPrompt(String systemPrompt) {
        this.systemPrompt = systemPrompt;
        return this;
    }

    /**
     * **参数解释**： 系统提示词。 **约束限制**： 不涉及。 **取值范围**： 长度为0-32768个字符。 **默认取值**： 不涉及。
     * @return systemPrompt
     */
    public String getSystemPrompt() {
        return systemPrompt;
    }

    public void setSystemPrompt(String systemPrompt) {
        this.systemPrompt = systemPrompt;
    }

    public CreateAgentRequestBody withAllowedTools(List<String> allowedTools) {
        this.allowedTools = allowedTools;
        return this;
    }

    public CreateAgentRequestBody addAllowedToolsItem(String allowedToolsItem) {
        if (this.allowedTools == null) {
            this.allowedTools = new ArrayList<>();
        }
        this.allowedTools.add(allowedToolsItem);
        return this;
    }

    public CreateAgentRequestBody withAllowedTools(Consumer<List<String>> allowedToolsSetter) {
        if (this.allowedTools == null) {
            this.allowedTools = new ArrayList<>();
        }
        allowedToolsSetter.accept(this.allowedTools);
        return this;
    }

    /**
     * **参数解释**： 允许智能体使用的工具列表。*表示允许所有工具，也可指定具体工具名称（如bash、write_file、read_file、glob、edit_file、list_files、grep），元素个数0-100个，每个工具名的长度为1-128个字符。 **约束限制**： 不涉及。 **取值范围**： 不涉及。 **默认取值**： 不涉及。
     * @return allowedTools
     */
    public List<String> getAllowedTools() {
        return allowedTools;
    }

    public void setAllowedTools(List<String> allowedTools) {
        this.allowedTools = allowedTools;
    }

    public CreateAgentRequestBody withSkills(List<AgentSkill> skills) {
        this.skills = skills;
        return this;
    }

    public CreateAgentRequestBody addSkillsItem(AgentSkill skillsItem) {
        if (this.skills == null) {
            this.skills = new ArrayList<>();
        }
        this.skills.add(skillsItem);
        return this;
    }

    public CreateAgentRequestBody withSkills(Consumer<List<AgentSkill>> skillsSetter) {
        if (this.skills == null) {
            this.skills = new ArrayList<>();
        }
        skillsSetter.accept(this.skills);
        return this;
    }

    /**
     * **参数解释**： 技能列表，来源于我的资产。上限50个。 **约束限制**： 不涉及。 **取值范围**： 不涉及。 **默认取值**： 不涉及。
     * @return skills
     */
    public List<AgentSkill> getSkills() {
        return skills;
    }

    public void setSkills(List<AgentSkill> skills) {
        this.skills = skills;
    }

    public CreateAgentRequestBody withIdentityConfiguration(CoreAgentIdentityConfiguration identityConfiguration) {
        this.identityConfiguration = identityConfiguration;
        return this;
    }

    public CreateAgentRequestBody withIdentityConfiguration(
        Consumer<CoreAgentIdentityConfiguration> identityConfigurationSetter) {
        if (this.identityConfiguration == null) {
            this.identityConfiguration = new CoreAgentIdentityConfiguration();
            identityConfigurationSetter.accept(this.identityConfiguration);
        }

        return this;
    }

    /**
     * Get identityConfiguration
     * @return identityConfiguration
     */
    public CoreAgentIdentityConfiguration getIdentityConfiguration() {
        return identityConfiguration;
    }

    public void setIdentityConfiguration(CoreAgentIdentityConfiguration identityConfiguration) {
        this.identityConfiguration = identityConfiguration;
    }

    public CreateAgentRequestBody withExecutionAgencyName(String executionAgencyName) {
        this.executionAgencyName = executionAgencyName;
        return this;
    }

    /**
     * **参数解释**： 执行委托名称（华为云IAM委托格式），运行时以此委托身份访问云资源。 **约束限制**： 不涉及。 **取值范围**： 长度为1-64个字符。 **默认取值**： 不涉及。
     * @return executionAgencyName
     */
    public String getExecutionAgencyName() {
        return executionAgencyName;
    }

    public void setExecutionAgencyName(String executionAgencyName) {
        this.executionAgencyName = executionAgencyName;
    }

    public CreateAgentRequestBody withLifecycleConfig(CreateAgentRequestBodyLifecycleConfig lifecycleConfig) {
        this.lifecycleConfig = lifecycleConfig;
        return this;
    }

    public CreateAgentRequestBody withLifecycleConfig(
        Consumer<CreateAgentRequestBodyLifecycleConfig> lifecycleConfigSetter) {
        if (this.lifecycleConfig == null) {
            this.lifecycleConfig = new CreateAgentRequestBodyLifecycleConfig();
            lifecycleConfigSetter.accept(this.lifecycleConfig);
        }

        return this;
    }

    /**
     * Get lifecycleConfig
     * @return lifecycleConfig
     */
    public CreateAgentRequestBodyLifecycleConfig getLifecycleConfig() {
        return lifecycleConfig;
    }

    public void setLifecycleConfig(CreateAgentRequestBodyLifecycleConfig lifecycleConfig) {
        this.lifecycleConfig = lifecycleConfig;
    }

    public CreateAgentRequestBody withObservability(CoreAgentObservabilityConfiguration observability) {
        this.observability = observability;
        return this;
    }

    public CreateAgentRequestBody withObservability(Consumer<CoreAgentObservabilityConfiguration> observabilitySetter) {
        if (this.observability == null) {
            this.observability = new CoreAgentObservabilityConfiguration();
            observabilitySetter.accept(this.observability);
        }

        return this;
    }

    /**
     * Get observability
     * @return observability
     */
    public CoreAgentObservabilityConfiguration getObservability() {
        return observability;
    }

    public void setObservability(CoreAgentObservabilityConfiguration observability) {
        this.observability = observability;
    }

    public CreateAgentRequestBody withTags(List<CoreAgentTagItem> tags) {
        this.tags = tags;
        return this;
    }

    public CreateAgentRequestBody addTagsItem(CoreAgentTagItem tagsItem) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        this.tags.add(tagsItem);
        return this;
    }

    public CreateAgentRequestBody withTags(Consumer<List<CoreAgentTagItem>> tagsSetter) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        tagsSetter.accept(this.tags);
        return this;
    }

    /**
     * **参数解释**： 标签列表，用于资源分类和权限控制。 **约束限制**： 最多50个标签。 **取值范围**： 不涉及。 **默认取值**： 不涉及。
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
        CreateAgentRequestBody that = (CreateAgentRequestBody) obj;
        return Objects.equals(this.name, that.name) && Objects.equals(this.description, that.description)
            && Objects.equals(this.environmentId, that.environmentId)
            && Objects.equals(this.agentGatewayId, that.agentGatewayId) && Objects.equals(this.model, that.model)
            && Objects.equals(this.systemPrompt, that.systemPrompt)
            && Objects.equals(this.allowedTools, that.allowedTools) && Objects.equals(this.skills, that.skills)
            && Objects.equals(this.identityConfiguration, that.identityConfiguration)
            && Objects.equals(this.executionAgencyName, that.executionAgencyName)
            && Objects.equals(this.lifecycleConfig, that.lifecycleConfig)
            && Objects.equals(this.observability, that.observability) && Objects.equals(this.tags, that.tags);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name,
            description,
            environmentId,
            agentGatewayId,
            model,
            systemPrompt,
            allowedTools,
            skills,
            identityConfiguration,
            executionAgencyName,
            lifecycleConfig,
            observability,
            tags);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CreateAgentRequestBody {\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
        sb.append("    environmentId: ").append(toIndentedString(environmentId)).append("\n");
        sb.append("    agentGatewayId: ").append(toIndentedString(agentGatewayId)).append("\n");
        sb.append("    model: ").append(toIndentedString(model)).append("\n");
        sb.append("    systemPrompt: ").append(toIndentedString(systemPrompt)).append("\n");
        sb.append("    allowedTools: ").append(toIndentedString(allowedTools)).append("\n");
        sb.append("    skills: ").append(toIndentedString(skills)).append("\n");
        sb.append("    identityConfiguration: ").append(toIndentedString(identityConfiguration)).append("\n");
        sb.append("    executionAgencyName: ").append(toIndentedString(executionAgencyName)).append("\n");
        sb.append("    lifecycleConfig: ").append(toIndentedString(lifecycleConfig)).append("\n");
        sb.append("    observability: ").append(toIndentedString(observability)).append("\n");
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
