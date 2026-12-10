package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释：** 特定推理操作的配置，包括其请求路径以及该操作支持的模型。 
 */
public class CoreGatewayTargetInferenceOperationConfiguration {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "path")

    private String path;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "provider_path")

    private String providerPath;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "models")

    private List<CoreGatewayTargetInferenceModelEntry> models = null;

    public CoreGatewayTargetInferenceOperationConfiguration withPath(String path) {
        this.path = path;
        return this;
    }

    /**
     * **参数解释：** 该操作请求路径（例如：/v1/messages或/v1/responses）。 **约束限制：** 不涉及。 **取值范围：** 长度为1-256个字符。由字母、数字、连字符（-）、点（.）、下划线（_）和正斜杠（/）组成的一个或多个字符的连续串。 **默认取值：** 不涉及。 
     * @return path
     */
    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public CoreGatewayTargetInferenceOperationConfiguration withProviderPath(String providerPath) {
        this.providerPath = providerPath;
        return this;
    }

    /**
     * **参数解释：** 如果提供者路径与请求路径不同，则用于转发请求的提供者路径。例如，当提供者期望的路径与面向客户端的/v1/messages不同时，可以使用/anthropic/v1/messages。 **约束限制：** 不涉及。 **取值范围：** 长度为1-256个字符。由字母、数字、连字符（-）、点（.）、下划线（_）和正斜杠（/）组成的一个或多个字符的连续串。 **默认取值：** 不涉及。 
     * @return providerPath
     */
    public String getProviderPath() {
        return providerPath;
    }

    public void setProviderPath(String providerPath) {
        this.providerPath = providerPath;
    }

    public CoreGatewayTargetInferenceOperationConfiguration withModels(
        List<CoreGatewayTargetInferenceModelEntry> models) {
        this.models = models;
        return this;
    }

    public CoreGatewayTargetInferenceOperationConfiguration addModelsItem(
        CoreGatewayTargetInferenceModelEntry modelsItem) {
        if (this.models == null) {
            this.models = new ArrayList<>();
        }
        this.models.add(modelsItem);
        return this;
    }

    public CoreGatewayTargetInferenceOperationConfiguration withModels(
        Consumer<List<CoreGatewayTargetInferenceModelEntry>> modelsSetter) {
        if (this.models == null) {
            this.models = new ArrayList<>();
        }
        modelsSetter.accept(this.models);
        return this;
    }

    /**
     * **参数解释：** 支持此操作的模型列表。 **约束限制：** 不涉及。 **取值范围：** 数组长度为1-100个。 **默认取值：** 不涉及。 
     * @return models
     */
    public List<CoreGatewayTargetInferenceModelEntry> getModels() {
        return models;
    }

    public void setModels(List<CoreGatewayTargetInferenceModelEntry> models) {
        this.models = models;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CoreGatewayTargetInferenceOperationConfiguration that = (CoreGatewayTargetInferenceOperationConfiguration) obj;
        return Objects.equals(this.path, that.path) && Objects.equals(this.providerPath, that.providerPath)
            && Objects.equals(this.models, that.models);
    }

    @Override
    public int hashCode() {
        return Objects.hash(path, providerPath, models);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CoreGatewayTargetInferenceOperationConfiguration {\n");
        sb.append("    path: ").append(toIndentedString(path)).append("\n");
        sb.append("    providerPath: ").append(toIndentedString(providerPath)).append("\n");
        sb.append("    models: ").append(toIndentedString(models)).append("\n");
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
