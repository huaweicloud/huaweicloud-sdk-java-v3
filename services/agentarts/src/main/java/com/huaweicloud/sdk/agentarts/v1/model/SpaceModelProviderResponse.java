package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释：** 模型提供商配置（响应返回）。 
 */
public class SpaceModelProviderResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "model_provider_id")

    private String modelProviderId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "network_configuration")

    private SpaceModelNetworkConfigurationResponse networkConfiguration;

    public SpaceModelProviderResponse withModelProviderId(String modelProviderId) {
        this.modelProviderId = modelProviderId;
        return this;
    }

    /**
     * **参数解释：** 模型提供商 ID。 
     * @return modelProviderId
     */
    public String getModelProviderId() {
        return modelProviderId;
    }

    public void setModelProviderId(String modelProviderId) {
        this.modelProviderId = modelProviderId;
    }

    public SpaceModelProviderResponse withNetworkConfiguration(
        SpaceModelNetworkConfigurationResponse networkConfiguration) {
        this.networkConfiguration = networkConfiguration;
        return this;
    }

    public SpaceModelProviderResponse withNetworkConfiguration(
        Consumer<SpaceModelNetworkConfigurationResponse> networkConfigurationSetter) {
        if (this.networkConfiguration == null) {
            this.networkConfiguration = new SpaceModelNetworkConfigurationResponse();
            networkConfigurationSetter.accept(this.networkConfiguration);
        }

        return this;
    }

    /**
     * Get networkConfiguration
     * @return networkConfiguration
     */
    public SpaceModelNetworkConfigurationResponse getNetworkConfiguration() {
        return networkConfiguration;
    }

    public void setNetworkConfiguration(SpaceModelNetworkConfigurationResponse networkConfiguration) {
        this.networkConfiguration = networkConfiguration;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SpaceModelProviderResponse that = (SpaceModelProviderResponse) obj;
        return Objects.equals(this.modelProviderId, that.modelProviderId)
            && Objects.equals(this.networkConfiguration, that.networkConfiguration);
    }

    @Override
    public int hashCode() {
        return Objects.hash(modelProviderId, networkConfiguration);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class SpaceModelProviderResponse {\n");
        sb.append("    modelProviderId: ").append(toIndentedString(modelProviderId)).append("\n");
        sb.append("    networkConfiguration: ").append(toIndentedString(networkConfiguration)).append("\n");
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
