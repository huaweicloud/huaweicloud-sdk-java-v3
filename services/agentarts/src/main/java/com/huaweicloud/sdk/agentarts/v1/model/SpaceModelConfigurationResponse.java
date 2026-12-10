package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释：** 自定义模型配置（响应返回），用于指定 Space 使用的自定义的文本生成/文本向量化/重排序模型。当模型配置非空，agentarts:ModelProviderType 条件值会被赋值为builtin，不为空时为custom。 
 */
public class SpaceModelConfigurationResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "model_provider")

    private SpaceModelProviderResponse modelProvider;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "agency_name")

    private String agencyName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "llm")

    private ModelConfiguration llm;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "embedding")

    private ModelConfiguration embedding;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "rerank")

    private ModelConfiguration rerank;

    public SpaceModelConfigurationResponse withModelProvider(SpaceModelProviderResponse modelProvider) {
        this.modelProvider = modelProvider;
        return this;
    }

    public SpaceModelConfigurationResponse withModelProvider(Consumer<SpaceModelProviderResponse> modelProviderSetter) {
        if (this.modelProvider == null) {
            this.modelProvider = new SpaceModelProviderResponse();
            modelProviderSetter.accept(this.modelProvider);
        }

        return this;
    }

    /**
     * Get modelProvider
     * @return modelProvider
     */
    public SpaceModelProviderResponse getModelProvider() {
        return modelProvider;
    }

    public void setModelProvider(SpaceModelProviderResponse modelProvider) {
        this.modelProvider = modelProvider;
    }

    public SpaceModelConfigurationResponse withAgencyName(String agencyName) {
        this.agencyName = agencyName;
        return this;
    }

    /**
     * **参数解释：** IAM 委托名称。用于记忆处理或记忆搜索时获取自定义模型API Key的调用凭据。需要csms:secret:getVersion、kms:cmk:decryptDataKey和agentIdentity::getAuthorizerConfiguration权限。 
     * @return agencyName
     */
    public String getAgencyName() {
        return agencyName;
    }

    public void setAgencyName(String agencyName) {
        this.agencyName = agencyName;
    }

    public SpaceModelConfigurationResponse withLlm(ModelConfiguration llm) {
        this.llm = llm;
        return this;
    }

    public SpaceModelConfigurationResponse withLlm(Consumer<ModelConfiguration> llmSetter) {
        if (this.llm == null) {
            this.llm = new ModelConfiguration();
            llmSetter.accept(this.llm);
        }

        return this;
    }

    /**
     * Get llm
     * @return llm
     */
    public ModelConfiguration getLlm() {
        return llm;
    }

    public void setLlm(ModelConfiguration llm) {
        this.llm = llm;
    }

    public SpaceModelConfigurationResponse withEmbedding(ModelConfiguration embedding) {
        this.embedding = embedding;
        return this;
    }

    public SpaceModelConfigurationResponse withEmbedding(Consumer<ModelConfiguration> embeddingSetter) {
        if (this.embedding == null) {
            this.embedding = new ModelConfiguration();
            embeddingSetter.accept(this.embedding);
        }

        return this;
    }

    /**
     * Get embedding
     * @return embedding
     */
    public ModelConfiguration getEmbedding() {
        return embedding;
    }

    public void setEmbedding(ModelConfiguration embedding) {
        this.embedding = embedding;
    }

    public SpaceModelConfigurationResponse withRerank(ModelConfiguration rerank) {
        this.rerank = rerank;
        return this;
    }

    public SpaceModelConfigurationResponse withRerank(Consumer<ModelConfiguration> rerankSetter) {
        if (this.rerank == null) {
            this.rerank = new ModelConfiguration();
            rerankSetter.accept(this.rerank);
        }

        return this;
    }

    /**
     * Get rerank
     * @return rerank
     */
    public ModelConfiguration getRerank() {
        return rerank;
    }

    public void setRerank(ModelConfiguration rerank) {
        this.rerank = rerank;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SpaceModelConfigurationResponse that = (SpaceModelConfigurationResponse) obj;
        return Objects.equals(this.modelProvider, that.modelProvider)
            && Objects.equals(this.agencyName, that.agencyName) && Objects.equals(this.llm, that.llm)
            && Objects.equals(this.embedding, that.embedding) && Objects.equals(this.rerank, that.rerank);
    }

    @Override
    public int hashCode() {
        return Objects.hash(modelProvider, agencyName, llm, embedding, rerank);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class SpaceModelConfigurationResponse {\n");
        sb.append("    modelProvider: ").append(toIndentedString(modelProvider)).append("\n");
        sb.append("    agencyName: ").append(toIndentedString(agencyName)).append("\n");
        sb.append("    llm: ").append(toIndentedString(llm)).append("\n");
        sb.append("    embedding: ").append(toIndentedString(embedding)).append("\n");
        sb.append("    rerank: ").append(toIndentedString(rerank)).append("\n");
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
