package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.UUID;

/**
 * **参数解释**： 模型配置（请求），声明使用的模型提供商和模型。仅包含\&quot;用什么模型\&quot;的定义信息，不包含运行时调用参数（如temperature、max_tokens），运行时调用参数由平台自动管理。
 */
public class AgentModelConfig {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "provider_id")

    private UUID providerId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "model_id")

    private UUID modelId;

    public AgentModelConfig withProviderId(UUID providerId) {
        this.providerId = providerId;
        return this;
    }

    /**
     * **参数解释**： 模型提供商ID，模型网关界面打开控制台刷新后可以获取模型供应商ID。 **约束限制**： 必须为UUID格式，不能为空。 **取值范围**： 匹配标准的UUID格式（8-4-4-4-12的十六进制数字串，由连字符分隔），例如0451ff49-3c47-4049-851c-51c23fe7fe69。 **默认取值**： 不涉及。
     * @return providerId
     */
    public UUID getProviderId() {
        return providerId;
    }

    public void setProviderId(UUID providerId) {
        this.providerId = providerId;
    }

    public AgentModelConfig withModelId(UUID modelId) {
        this.modelId = modelId;
        return this;
    }

    /**
     * **参数解释**： 模型ID，在模型网关界面打开模型提供商后通过控制台刷新可以获取模型ID。 **约束限制**： 必须为UUID格式，不能为空。 **取值范围**： 匹配标准的UUID格式（8-4-4-4-12的十六进制数字串，由连字符分隔），例如0451ff49-3c47-4049-851c-51c23fe7fe69。 **默认取值**： 不涉及。
     * @return modelId
     */
    public UUID getModelId() {
        return modelId;
    }

    public void setModelId(UUID modelId) {
        this.modelId = modelId;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AgentModelConfig that = (AgentModelConfig) obj;
        return Objects.equals(this.providerId, that.providerId) && Objects.equals(this.modelId, that.modelId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(providerId, modelId);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class AgentModelConfig {\n");
        sb.append("    providerId: ").append(toIndentedString(providerId)).append("\n");
        sb.append("    modelId: ").append(toIndentedString(modelId)).append("\n");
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
