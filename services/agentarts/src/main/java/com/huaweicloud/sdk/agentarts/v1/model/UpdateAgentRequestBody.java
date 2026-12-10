package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Consumer;

/**
 * **参数解释**： 更新智能体请求体，仅传递需要更新的字段。更新后version自动+1。 **约束限制**： - identity_configuration（入站身份认证）创建后不可修改，传递时忽略。 - environment_id可切换，切换时要求新旧环境网络配置一致。
 */
public class UpdateAgentRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "environment_id")

    private UUID environmentId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "description")

    private String description;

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
    @JsonProperty(value = "execution_agency_name")

    private String executionAgencyName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "lifecycle_config")

    private UpdateAgentRequestBodyLifecycleConfig lifecycleConfig;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "observability")

    private CoreAgentObservabilityConfiguration observability;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags")

    private List<CoreAgentTagItem> tags = null;

    public UpdateAgentRequestBody withEnvironmentId(UUID environmentId) {
        this.environmentId = environmentId;
        return this;
    }

    /**
     * **参数解释**： 切换目标环境ID，指定该智能体运行的新环境。获取方式：通过创建环境接口返回的environment_id字段获取。 **约束限制**： 切换时要求新旧环境网络配置一致。 **取值范围**： 匹配标准的UUID格式（8-4-4-4-12的十六进制数字串，由连字符分隔），例如0451ff49-3c47-4049-851c-51c23fe7fe69。 **默认取值**： 不涉及。
     * @return environmentId
     */
    public UUID getEnvironmentId() {
        return environmentId;
    }

    public void setEnvironmentId(UUID environmentId) {
        this.environmentId = environmentId;
    }

    public UpdateAgentRequestBody withDescription(String description) {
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

    public UpdateAgentRequestBody withModel(List<AgentModelConfig> model) {
        this.model = model;
        return this;
    }

    public UpdateAgentRequestBody addModelItem(AgentModelConfig modelItem) {
        if (this.model == null) {
            this.model = new ArrayList<>();
        }
        this.model.add(modelItem);
        return this;
    }

    public UpdateAgentRequestBody withModel(Consumer<List<AgentModelConfig>> modelSetter) {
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

    public UpdateAgentRequestBody withSystemPrompt(String systemPrompt) {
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

    public UpdateAgentRequestBody withAllowedTools(List<String> allowedTools) {
        this.allowedTools = allowedTools;
        return this;
    }

    public UpdateAgentRequestBody addAllowedToolsItem(String allowedToolsItem) {
        if (this.allowedTools == null) {
            this.allowedTools = new ArrayList<>();
        }
        this.allowedTools.add(allowedToolsItem);
        return this;
    }

    public UpdateAgentRequestBody withAllowedTools(Consumer<List<String>> allowedToolsSetter) {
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

    public UpdateAgentRequestBody withSkills(List<AgentSkill> skills) {
        this.skills = skills;
        return this;
    }

    public UpdateAgentRequestBody addSkillsItem(AgentSkill skillsItem) {
        if (this.skills == null) {
            this.skills = new ArrayList<>();
        }
        this.skills.add(skillsItem);
        return this;
    }

    public UpdateAgentRequestBody withSkills(Consumer<List<AgentSkill>> skillsSetter) {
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

    public UpdateAgentRequestBody withExecutionAgencyName(String executionAgencyName) {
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

    public UpdateAgentRequestBody withLifecycleConfig(UpdateAgentRequestBodyLifecycleConfig lifecycleConfig) {
        this.lifecycleConfig = lifecycleConfig;
        return this;
    }

    public UpdateAgentRequestBody withLifecycleConfig(
        Consumer<UpdateAgentRequestBodyLifecycleConfig> lifecycleConfigSetter) {
        if (this.lifecycleConfig == null) {
            this.lifecycleConfig = new UpdateAgentRequestBodyLifecycleConfig();
            lifecycleConfigSetter.accept(this.lifecycleConfig);
        }

        return this;
    }

    /**
     * Get lifecycleConfig
     * @return lifecycleConfig
     */
    public UpdateAgentRequestBodyLifecycleConfig getLifecycleConfig() {
        return lifecycleConfig;
    }

    public void setLifecycleConfig(UpdateAgentRequestBodyLifecycleConfig lifecycleConfig) {
        this.lifecycleConfig = lifecycleConfig;
    }

    public UpdateAgentRequestBody withObservability(CoreAgentObservabilityConfiguration observability) {
        this.observability = observability;
        return this;
    }

    public UpdateAgentRequestBody withObservability(Consumer<CoreAgentObservabilityConfiguration> observabilitySetter) {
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

    public UpdateAgentRequestBody withTags(List<CoreAgentTagItem> tags) {
        this.tags = tags;
        return this;
    }

    public UpdateAgentRequestBody addTagsItem(CoreAgentTagItem tagsItem) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        this.tags.add(tagsItem);
        return this;
    }

    public UpdateAgentRequestBody withTags(Consumer<List<CoreAgentTagItem>> tagsSetter) {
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
        UpdateAgentRequestBody that = (UpdateAgentRequestBody) obj;
        return Objects.equals(this.environmentId, that.environmentId)
            && Objects.equals(this.description, that.description) && Objects.equals(this.model, that.model)
            && Objects.equals(this.systemPrompt, that.systemPrompt)
            && Objects.equals(this.allowedTools, that.allowedTools) && Objects.equals(this.skills, that.skills)
            && Objects.equals(this.executionAgencyName, that.executionAgencyName)
            && Objects.equals(this.lifecycleConfig, that.lifecycleConfig)
            && Objects.equals(this.observability, that.observability) && Objects.equals(this.tags, that.tags);
    }

    @Override
    public int hashCode() {
        return Objects.hash(environmentId,
            description,
            model,
            systemPrompt,
            allowedTools,
            skills,
            executionAgencyName,
            lifecycleConfig,
            observability,
            tags);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UpdateAgentRequestBody {\n");
        sb.append("    environmentId: ").append(toIndentedString(environmentId)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
        sb.append("    model: ").append(toIndentedString(model)).append("\n");
        sb.append("    systemPrompt: ").append(toIndentedString(systemPrompt)).append("\n");
        sb.append("    allowedTools: ").append(toIndentedString(allowedTools)).append("\n");
        sb.append("    skills: ").append(toIndentedString(skills)).append("\n");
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
