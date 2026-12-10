package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释**：数据集资产扩展信息。 **约束限制**：不涉及。
 */
public class Properties {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "dataset_num")

    private Integer datasetNum;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "dataset_size")

    private Long datasetSize;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "prompt_config")

    private String promptConfig;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "data_copyright")

    private String dataCopyright;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "manifest_file_path")

    private String manifestFilePath;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "arguments")

    private List<OperatorArgument> arguments = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "updater")

    private String updater;

    public Properties withDatasetNum(Integer datasetNum) {
        this.datasetNum = datasetNum;
        return this;
    }

    /**
     * **参数解释**：数据集的条数。 **约束限制**：不涉及。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return datasetNum
     */
    public Integer getDatasetNum() {
        return datasetNum;
    }

    public void setDatasetNum(Integer datasetNum) {
        this.datasetNum = datasetNum;
    }

    public Properties withDatasetSize(Long datasetSize) {
        this.datasetSize = datasetSize;
        return this;
    }

    /**
     * **参数解释**：数据集资产资源文件总大小。 **约束限制**：不涉及。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return datasetSize
     */
    public Long getDatasetSize() {
        return datasetSize;
    }

    public void setDatasetSize(Long datasetSize) {
        this.datasetSize = datasetSize;
    }

    public Properties withPromptConfig(String promptConfig) {
        this.promptConfig = promptConfig;
        return this;
    }

    /**
     * **参数解释**：数据集资产评测模版相对地址。 **约束限制**：不涉及。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return promptConfig
     */
    public String getPromptConfig() {
        return promptConfig;
    }

    public void setPromptConfig(String promptConfig) {
        this.promptConfig = promptConfig;
    }

    public Properties withDataCopyright(String dataCopyright) {
        this.dataCopyright = dataCopyright;
        return this;
    }

    /**
     * **参数解释**：数据集资产版权信息，包含数据集信息，License和地址。 **约束限制**：不涉及。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return dataCopyright
     */
    public String getDataCopyright() {
        return dataCopyright;
    }

    public void setDataCopyright(String dataCopyright) {
        this.dataCopyright = dataCopyright;
    }

    public Properties withManifestFilePath(String manifestFilePath) {
        this.manifestFilePath = manifestFilePath;
        return this;
    }

    /**
     * **参数解释**：数据集资产索引文件地址。 **约束限制**：不涉及。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return manifestFilePath
     */
    public String getManifestFilePath() {
        return manifestFilePath;
    }

    public void setManifestFilePath(String manifestFilePath) {
        this.manifestFilePath = manifestFilePath;
    }

    public Properties withArguments(List<OperatorArgument> arguments) {
        this.arguments = arguments;
        return this;
    }

    public Properties addArgumentsItem(OperatorArgument argumentsItem) {
        if (this.arguments == null) {
            this.arguments = new ArrayList<>();
        }
        this.arguments.add(argumentsItem);
        return this;
    }

    public Properties withArguments(Consumer<List<OperatorArgument>> argumentsSetter) {
        if (this.arguments == null) {
            this.arguments = new ArrayList<>();
        }
        argumentsSetter.accept(this.arguments);
        return this;
    }

    /**
     * **参数解释**：算子参数列表。 **约束限制**：不涉及。
     * @return arguments
     */
    public List<OperatorArgument> getArguments() {
        return arguments;
    }

    public void setArguments(List<OperatorArgument> arguments) {
        this.arguments = arguments;
    }

    public Properties withUpdater(String updater) {
        this.updater = updater;
        return this;
    }

    /**
     * **参数解释**：数据集资产修改人信息。 **约束限制**：不涉及。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return updater
     */
    public String getUpdater() {
        return updater;
    }

    public void setUpdater(String updater) {
        this.updater = updater;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Properties that = (Properties) obj;
        return Objects.equals(this.datasetNum, that.datasetNum) && Objects.equals(this.datasetSize, that.datasetSize)
            && Objects.equals(this.promptConfig, that.promptConfig)
            && Objects.equals(this.dataCopyright, that.dataCopyright)
            && Objects.equals(this.manifestFilePath, that.manifestFilePath)
            && Objects.equals(this.arguments, that.arguments) && Objects.equals(this.updater, that.updater);
    }

    @Override
    public int hashCode() {
        return Objects.hash(datasetNum, datasetSize, promptConfig, dataCopyright, manifestFilePath, arguments, updater);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class Properties {\n");
        sb.append("    datasetNum: ").append(toIndentedString(datasetNum)).append("\n");
        sb.append("    datasetSize: ").append(toIndentedString(datasetSize)).append("\n");
        sb.append("    promptConfig: ").append(toIndentedString(promptConfig)).append("\n");
        sb.append("    dataCopyright: ").append(toIndentedString(dataCopyright)).append("\n");
        sb.append("    manifestFilePath: ").append(toIndentedString(manifestFilePath)).append("\n");
        sb.append("    arguments: ").append(toIndentedString(arguments)).append("\n");
        sb.append("    updater: ").append(toIndentedString(updater)).append("\n");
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
