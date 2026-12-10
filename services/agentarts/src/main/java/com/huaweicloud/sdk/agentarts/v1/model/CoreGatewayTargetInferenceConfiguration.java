package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释：** 推理目标的配置。要调用推理目标，请向网关的/inference/{path}路径发送请求，{path}替换为推理操作路径，如/inference/v1/chat/completions。 
 */
public class CoreGatewayTargetInferenceConfiguration {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "endpoint")

    private String endpoint;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "operations")

    private List<CoreGatewayTargetInferenceOperationConfiguration> operations = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "model_mapping")

    private CoreGatewayTargetInferenceModelMapping modelMapping;

    public CoreGatewayTargetInferenceConfiguration withEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    /**
     * **参数解释：** 网关转发请求时，推理提供者的HTTPS端点。 **约束限制：** 不涉及。 **取值范围：** 长度为1-2048个字符。以https://开头的完整URL。 **默认取值：** 不涉及。 
     * @return endpoint
     */
    public String getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(String endpoint) {
        this.endpoint = endpoint;
    }

    public CoreGatewayTargetInferenceConfiguration withOperations(
        List<CoreGatewayTargetInferenceOperationConfiguration> operations) {
        this.operations = operations;
        return this;
    }

    public CoreGatewayTargetInferenceConfiguration addOperationsItem(
        CoreGatewayTargetInferenceOperationConfiguration operationsItem) {
        if (this.operations == null) {
            this.operations = new ArrayList<>();
        }
        this.operations.add(operationsItem);
        return this;
    }

    public CoreGatewayTargetInferenceConfiguration withOperations(
        Consumer<List<CoreGatewayTargetInferenceOperationConfiguration>> operationsSetter) {
        if (this.operations == null) {
            this.operations = new ArrayList<>();
        }
        operationsSetter.accept(this.operations);
        return this;
    }

    /**
     * **参数解释：** 特定推理操作的配置，包括其请求路径以及该操作支持的模型。 **约束限制：** 不涉及。 **取值范围：** 数组长度为1-10个，可联系技术调整配额。 **默认取值：** 不涉及。 
     * @return operations
     */
    public List<CoreGatewayTargetInferenceOperationConfiguration> getOperations() {
        return operations;
    }

    public void setOperations(List<CoreGatewayTargetInferenceOperationConfiguration> operations) {
        this.operations = operations;
    }

    public CoreGatewayTargetInferenceConfiguration withModelMapping(
        CoreGatewayTargetInferenceModelMapping modelMapping) {
        this.modelMapping = modelMapping;
        return this;
    }

    public CoreGatewayTargetInferenceConfiguration withModelMapping(
        Consumer<CoreGatewayTargetInferenceModelMapping> modelMappingSetter) {
        if (this.modelMapping == null) {
            this.modelMapping = new CoreGatewayTargetInferenceModelMapping();
            modelMappingSetter.accept(this.modelMapping);
        }

        return this;
    }

    /**
     * Get modelMapping
     * @return modelMapping
     */
    public CoreGatewayTargetInferenceModelMapping getModelMapping() {
        return modelMapping;
    }

    public void setModelMapping(CoreGatewayTargetInferenceModelMapping modelMapping) {
        this.modelMapping = modelMapping;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CoreGatewayTargetInferenceConfiguration that = (CoreGatewayTargetInferenceConfiguration) obj;
        return Objects.equals(this.endpoint, that.endpoint) && Objects.equals(this.operations, that.operations)
            && Objects.equals(this.modelMapping, that.modelMapping);
    }

    @Override
    public int hashCode() {
        return Objects.hash(endpoint, operations, modelMapping);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CoreGatewayTargetInferenceConfiguration {\n");
        sb.append("    endpoint: ").append(toIndentedString(endpoint)).append("\n");
        sb.append("    operations: ").append(toIndentedString(operations)).append("\n");
        sb.append("    modelMapping: ").append(toIndentedString(modelMapping)).append("\n");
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
