package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * **参数解释**： 智能体模型配置信息。 **取值范围**： 不涉及。 
 */
public class CoreAgentProjectModelConfig {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "provider_id")

    private String providerId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "provider_name")

    private String providerName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "model_id")

    private String modelId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "model_name")

    private String modelName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "gateway_id")

    private String gatewayId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "gateway_name")

    private String gatewayName;

    public CoreAgentProjectModelConfig withProviderId(String providerId) {
        this.providerId = providerId;
        return this;
    }

    /**
     * **参数解释**： 模型供应商ID。 **取值范围**： 不涉及。 
     * @return providerId
     */
    public String getProviderId() {
        return providerId;
    }

    public void setProviderId(String providerId) {
        this.providerId = providerId;
    }

    public CoreAgentProjectModelConfig withProviderName(String providerName) {
        this.providerName = providerName;
        return this;
    }

    /**
     * **参数解释**： 模型供应商名称。 **取值范围**： 不涉及。 
     * @return providerName
     */
    public String getProviderName() {
        return providerName;
    }

    public void setProviderName(String providerName) {
        this.providerName = providerName;
    }

    public CoreAgentProjectModelConfig withModelId(String modelId) {
        this.modelId = modelId;
        return this;
    }

    /**
     * **参数解释**： 模型ID。 **取值范围**： 不涉及。 
     * @return modelId
     */
    public String getModelId() {
        return modelId;
    }

    public void setModelId(String modelId) {
        this.modelId = modelId;
    }

    public CoreAgentProjectModelConfig withModelName(String modelName) {
        this.modelName = modelName;
        return this;
    }

    /**
     * **参数解释**： 模型名称。 **取值范围**： 不涉及。 
     * @return modelName
     */
    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public CoreAgentProjectModelConfig withGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }

    /**
     * **参数解释**： 模型网关ID。 **取值范围**： 不涉及。 
     * @return gatewayId
     */
    public String getGatewayId() {
        return gatewayId;
    }

    public void setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
    }

    public CoreAgentProjectModelConfig withGatewayName(String gatewayName) {
        this.gatewayName = gatewayName;
        return this;
    }

    /**
     * **参数解释**： 模型网关名称。 **取值范围**： 不涉及。 
     * @return gatewayName
     */
    public String getGatewayName() {
        return gatewayName;
    }

    public void setGatewayName(String gatewayName) {
        this.gatewayName = gatewayName;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CoreAgentProjectModelConfig that = (CoreAgentProjectModelConfig) obj;
        return Objects.equals(this.providerId, that.providerId) && Objects.equals(this.providerName, that.providerName)
            && Objects.equals(this.modelId, that.modelId) && Objects.equals(this.modelName, that.modelName)
            && Objects.equals(this.gatewayId, that.gatewayId) && Objects.equals(this.gatewayName, that.gatewayName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(providerId, providerName, modelId, modelName, gatewayId, gatewayName);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CoreAgentProjectModelConfig {\n");
        sb.append("    providerId: ").append(toIndentedString(providerId)).append("\n");
        sb.append("    providerName: ").append(toIndentedString(providerName)).append("\n");
        sb.append("    modelId: ").append(toIndentedString(modelId)).append("\n");
        sb.append("    modelName: ").append(toIndentedString(modelName)).append("\n");
        sb.append("    gatewayId: ").append(toIndentedString(gatewayId)).append("\n");
        sb.append("    gatewayName: ").append(toIndentedString(gatewayName)).append("\n");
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
