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
public class ShowCoreAgentVersionResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "agent_id")

    private UUID agentId;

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

    private List<AgentModelConfigResp> model = null;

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
    @JsonProperty(value = "workload_identity_urn")

    private String workloadIdentityUrn;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "access_endpoint")

    private String accessEndpoint;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "execution_agency_name")

    private String executionAgencyName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "lifecycle_config")

    private AgentResponseBodyLifecycleConfig lifecycleConfig;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "observability")

    private CoreAgentObservabilityConfiguration observability;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "latest_version")

    private String latestVersion;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "created_by")

    private String createdBy;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "created_at")

    private OffsetDateTime createdAt;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "updated_at")

    private OffsetDateTime updatedAt;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags")

    private List<CoreAgentTagItem> tags = null;

    public ShowCoreAgentVersionResponse withAgentId(UUID agentId) {
        this.agentId = agentId;
        return this;
    }

    /**
     * **参数解释**： 智能体唯一标识，由系统自动生成。 **取值范围**： 匹配标准的UUID格式（8-4-4-4-12的十六进制数字串，由连字符分隔），例如0451ff49-3c47-4049-851c-51c23fe7fe69。
     * @return agentId
     */
    public UUID getAgentId() {
        return agentId;
    }

    public void setAgentId(UUID agentId) {
        this.agentId = agentId;
    }

    public ShowCoreAgentVersionResponse withName(String name) {
        this.name = name;
        return this;
    }

    /**
     * **参数解释**： 智能体名称。 **取值范围**： 长度为2-40个字符，必须以小写字母开头、以小写字母或数字结尾，只能包含小写字母、数字和中划线。
     * @return name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ShowCoreAgentVersionResponse withDescription(String description) {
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

    public ShowCoreAgentVersionResponse withEnvironmentId(UUID environmentId) {
        this.environmentId = environmentId;
        return this;
    }

    /**
     * **参数解释**： 关联的环境ID，创建后不可修改。 **取值范围**： 匹配标准的UUID格式（8-4-4-4-12的十六进制数字串，由连字符分隔），例如0451ff49-3c47-4049-851c-51c23fe7fe69。
     * @return environmentId
     */
    public UUID getEnvironmentId() {
        return environmentId;
    }

    public void setEnvironmentId(UUID environmentId) {
        this.environmentId = environmentId;
    }

    public ShowCoreAgentVersionResponse withAgentGatewayId(UUID agentGatewayId) {
        this.agentGatewayId = agentGatewayId;
        return this;
    }

    /**
     * **参数解释**： 智能体网关的唯一ID，用于智能体的入站流量路由。获取方式：通过AgentGateway的查询网关实例列表接口获取。 **取值范围**： 匹配标准的UUID格式（8-4-4-4-12的十六进制数字串，由连字符分隔），例如0451ff49-3c47-4049-851c-51c23fe7fe69。
     * @return agentGatewayId
     */
    public UUID getAgentGatewayId() {
        return agentGatewayId;
    }

    public void setAgentGatewayId(UUID agentGatewayId) {
        this.agentGatewayId = agentGatewayId;
    }

    public ShowCoreAgentVersionResponse withModel(List<AgentModelConfigResp> model) {
        this.model = model;
        return this;
    }

    public ShowCoreAgentVersionResponse addModelItem(AgentModelConfigResp modelItem) {
        if (this.model == null) {
            this.model = new ArrayList<>();
        }
        this.model.add(modelItem);
        return this;
    }

    public ShowCoreAgentVersionResponse withModel(Consumer<List<AgentModelConfigResp>> modelSetter) {
        if (this.model == null) {
            this.model = new ArrayList<>();
        }
        modelSetter.accept(this.model);
        return this;
    }

    /**
     * **参数解释**： 模型配置列表，包含模型提供商和模型的详细信息，元素个数1个。 **取值范围**： 不涉及。
     * @return model
     */
    public List<AgentModelConfigResp> getModel() {
        return model;
    }

    public void setModel(List<AgentModelConfigResp> model) {
        this.model = model;
    }

    public ShowCoreAgentVersionResponse withSystemPrompt(String systemPrompt) {
        this.systemPrompt = systemPrompt;
        return this;
    }

    /**
     * **参数解释**： 系统提示词。 **取值范围**： 长度为0-32768个字符。
     * @return systemPrompt
     */
    public String getSystemPrompt() {
        return systemPrompt;
    }

    public void setSystemPrompt(String systemPrompt) {
        this.systemPrompt = systemPrompt;
    }

    public ShowCoreAgentVersionResponse withAllowedTools(List<String> allowedTools) {
        this.allowedTools = allowedTools;
        return this;
    }

    public ShowCoreAgentVersionResponse addAllowedToolsItem(String allowedToolsItem) {
        if (this.allowedTools == null) {
            this.allowedTools = new ArrayList<>();
        }
        this.allowedTools.add(allowedToolsItem);
        return this;
    }

    public ShowCoreAgentVersionResponse withAllowedTools(Consumer<List<String>> allowedToolsSetter) {
        if (this.allowedTools == null) {
            this.allowedTools = new ArrayList<>();
        }
        allowedToolsSetter.accept(this.allowedTools);
        return this;
    }

    /**
     * **参数解释**： 允许智能体使用的工具列表。*表示允许所有工具，也可指定具体工具名称（如bash、write_file、read_file、glob、edit_file、list_files、grep），元素个数0-100个，每个工具名的长度为1-128个字符。 **取值范围**： 不涉及。
     * @return allowedTools
     */
    public List<String> getAllowedTools() {
        return allowedTools;
    }

    public void setAllowedTools(List<String> allowedTools) {
        this.allowedTools = allowedTools;
    }

    public ShowCoreAgentVersionResponse withSkills(List<AgentSkill> skills) {
        this.skills = skills;
        return this;
    }

    public ShowCoreAgentVersionResponse addSkillsItem(AgentSkill skillsItem) {
        if (this.skills == null) {
            this.skills = new ArrayList<>();
        }
        this.skills.add(skillsItem);
        return this;
    }

    public ShowCoreAgentVersionResponse withSkills(Consumer<List<AgentSkill>> skillsSetter) {
        if (this.skills == null) {
            this.skills = new ArrayList<>();
        }
        skillsSetter.accept(this.skills);
        return this;
    }

    /**
     * **参数解释**： 技能列表，来源于我的资产，上限50个。 **取值范围**： 不涉及。
     * @return skills
     */
    public List<AgentSkill> getSkills() {
        return skills;
    }

    public void setSkills(List<AgentSkill> skills) {
        this.skills = skills;
    }

    public ShowCoreAgentVersionResponse withIdentityConfiguration(
        CoreAgentIdentityConfiguration identityConfiguration) {
        this.identityConfiguration = identityConfiguration;
        return this;
    }

    public ShowCoreAgentVersionResponse withIdentityConfiguration(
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

    public ShowCoreAgentVersionResponse withWorkloadIdentityUrn(String workloadIdentityUrn) {
        this.workloadIdentityUrn = workloadIdentityUrn;
        return this;
    }

    /**
     * **参数解释**： 工作负载身份URN，由系统自动生成，用于运行时身份认证。未配置时为null。 **取值范围**： 长度为0-512个字符，可包含小写字母、数字、冒号、下划线和中划线（IAMURN格式）。
     * @return workloadIdentityUrn
     */
    public String getWorkloadIdentityUrn() {
        return workloadIdentityUrn;
    }

    public void setWorkloadIdentityUrn(String workloadIdentityUrn) {
        this.workloadIdentityUrn = workloadIdentityUrn;
    }

    public ShowCoreAgentVersionResponse withAccessEndpoint(String accessEndpoint) {
        this.accessEndpoint = accessEndpoint;
        return this;
    }

    /**
     * **参数解释**： 智能体的访问端点URL，由系统自动生成。未配置时为null。 **取值范围**： 长度为0-512个字符。
     * @return accessEndpoint
     */
    public String getAccessEndpoint() {
        return accessEndpoint;
    }

    public void setAccessEndpoint(String accessEndpoint) {
        this.accessEndpoint = accessEndpoint;
    }

    public ShowCoreAgentVersionResponse withExecutionAgencyName(String executionAgencyName) {
        this.executionAgencyName = executionAgencyName;
        return this;
    }

    /**
     * **参数解释**： 执行委托名称（华为云IAM委托格式），运行时以此委托身份访问云资源。未配置时为null。 **取值范围**： 长度为1-64个字符。
     * @return executionAgencyName
     */
    public String getExecutionAgencyName() {
        return executionAgencyName;
    }

    public void setExecutionAgencyName(String executionAgencyName) {
        this.executionAgencyName = executionAgencyName;
    }

    public ShowCoreAgentVersionResponse withLifecycleConfig(AgentResponseBodyLifecycleConfig lifecycleConfig) {
        this.lifecycleConfig = lifecycleConfig;
        return this;
    }

    public ShowCoreAgentVersionResponse withLifecycleConfig(
        Consumer<AgentResponseBodyLifecycleConfig> lifecycleConfigSetter) {
        if (this.lifecycleConfig == null) {
            this.lifecycleConfig = new AgentResponseBodyLifecycleConfig();
            lifecycleConfigSetter.accept(this.lifecycleConfig);
        }

        return this;
    }

    /**
     * Get lifecycleConfig
     * @return lifecycleConfig
     */
    public AgentResponseBodyLifecycleConfig getLifecycleConfig() {
        return lifecycleConfig;
    }

    public void setLifecycleConfig(AgentResponseBodyLifecycleConfig lifecycleConfig) {
        this.lifecycleConfig = lifecycleConfig;
    }

    public ShowCoreAgentVersionResponse withObservability(CoreAgentObservabilityConfiguration observability) {
        this.observability = observability;
        return this;
    }

    public ShowCoreAgentVersionResponse withObservability(
        Consumer<CoreAgentObservabilityConfiguration> observabilitySetter) {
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

    public ShowCoreAgentVersionResponse withLatestVersion(String latestVersion) {
        this.latestVersion = latestVersion;
        return this;
    }

    /**
     * **参数解释**： 最新版本号。创建时为v1，每次更新由平台自动递增。 **取值范围**： 匹配小写字母开头、数字结尾的版本号格式，如v1、v2。
     * @return latestVersion
     */
    public String getLatestVersion() {
        return latestVersion;
    }

    public void setLatestVersion(String latestVersion) {
        this.latestVersion = latestVersion;
    }

    public ShowCoreAgentVersionResponse withCreatedBy(String createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    /**
     * **参数解释**： 创建者用户ID，由系统自动记录。 **取值范围**： 长度为0-128个字符。
     * @return createdBy
     */
    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public ShowCoreAgentVersionResponse withCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    /**
     * **参数解释**： 创建时间，UTC时间格式，格式为YYYY-MM-DDTHH:mm:ssZ，由系统自动生成。 **取值范围**： 不涉及。
     * @return createdAt
     */
    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public ShowCoreAgentVersionResponse withUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    /**
     * **参数解释**： 更新时间，UTC时间格式，格式为YYYY-MM-DDTHH:mm:ssZ，由系统自动生成。 **取值范围**： 不涉及。
     * @return updatedAt
     */
    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public ShowCoreAgentVersionResponse withTags(List<CoreAgentTagItem> tags) {
        this.tags = tags;
        return this;
    }

    public ShowCoreAgentVersionResponse addTagsItem(CoreAgentTagItem tagsItem) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        this.tags.add(tagsItem);
        return this;
    }

    public ShowCoreAgentVersionResponse withTags(Consumer<List<CoreAgentTagItem>> tagsSetter) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        tagsSetter.accept(this.tags);
        return this;
    }

    /**
     * **参数解释**： 智能体标签列表，用于资源分类和权限控制，支持通过TMS标签系统统一管理。 **约束限制**： 最多20个用户标签，系统标签（_sys_前缀）由系统自动创建。 **取值范围**： 不涉及。 **默认取值**： 不涉及。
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
        ShowCoreAgentVersionResponse that = (ShowCoreAgentVersionResponse) obj;
        return Objects.equals(this.agentId, that.agentId) && Objects.equals(this.name, that.name)
            && Objects.equals(this.description, that.description)
            && Objects.equals(this.environmentId, that.environmentId)
            && Objects.equals(this.agentGatewayId, that.agentGatewayId) && Objects.equals(this.model, that.model)
            && Objects.equals(this.systemPrompt, that.systemPrompt)
            && Objects.equals(this.allowedTools, that.allowedTools) && Objects.equals(this.skills, that.skills)
            && Objects.equals(this.identityConfiguration, that.identityConfiguration)
            && Objects.equals(this.workloadIdentityUrn, that.workloadIdentityUrn)
            && Objects.equals(this.accessEndpoint, that.accessEndpoint)
            && Objects.equals(this.executionAgencyName, that.executionAgencyName)
            && Objects.equals(this.lifecycleConfig, that.lifecycleConfig)
            && Objects.equals(this.observability, that.observability)
            && Objects.equals(this.latestVersion, that.latestVersion) && Objects.equals(this.createdBy, that.createdBy)
            && Objects.equals(this.createdAt, that.createdAt) && Objects.equals(this.updatedAt, that.updatedAt)
            && Objects.equals(this.tags, that.tags);
    }

    @Override
    public int hashCode() {
        return Objects.hash(agentId,
            name,
            description,
            environmentId,
            agentGatewayId,
            model,
            systemPrompt,
            allowedTools,
            skills,
            identityConfiguration,
            workloadIdentityUrn,
            accessEndpoint,
            executionAgencyName,
            lifecycleConfig,
            observability,
            latestVersion,
            createdBy,
            createdAt,
            updatedAt,
            tags);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ShowCoreAgentVersionResponse {\n");
        sb.append("    agentId: ").append(toIndentedString(agentId)).append("\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
        sb.append("    environmentId: ").append(toIndentedString(environmentId)).append("\n");
        sb.append("    agentGatewayId: ").append(toIndentedString(agentGatewayId)).append("\n");
        sb.append("    model: ").append(toIndentedString(model)).append("\n");
        sb.append("    systemPrompt: ").append(toIndentedString(systemPrompt)).append("\n");
        sb.append("    allowedTools: ").append(toIndentedString(allowedTools)).append("\n");
        sb.append("    skills: ").append(toIndentedString(skills)).append("\n");
        sb.append("    identityConfiguration: ").append(toIndentedString(identityConfiguration)).append("\n");
        sb.append("    workloadIdentityUrn: ").append(toIndentedString(workloadIdentityUrn)).append("\n");
        sb.append("    accessEndpoint: ").append(toIndentedString(accessEndpoint)).append("\n");
        sb.append("    executionAgencyName: ").append(toIndentedString(executionAgencyName)).append("\n");
        sb.append("    lifecycleConfig: ").append(toIndentedString(lifecycleConfig)).append("\n");
        sb.append("    observability: ").append(toIndentedString(observability)).append("\n");
        sb.append("    latestVersion: ").append(toIndentedString(latestVersion)).append("\n");
        sb.append("    createdBy: ").append(toIndentedString(createdBy)).append("\n");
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
