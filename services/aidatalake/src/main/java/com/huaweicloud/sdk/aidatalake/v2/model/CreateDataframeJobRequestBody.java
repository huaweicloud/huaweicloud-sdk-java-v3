package com.huaweicloud.sdk.aidatalake.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * CreateDataframeJobRequestBody
 */
public class CreateDataframeJobRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "name")

    private String name;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "description")

    private String description;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "endpoint_name")

    private String endpointName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "worker_group_names")

    private List<String> workerGroupNames = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "agency_name")

    private String agencyName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "config")

    private DataframeJobConfig config;

    public CreateDataframeJobRequestBody withName(String name) {
        this.name = name;
        return this;
    }

    /**
     * **参数解释**：作业名称。  **约束限制**：不涉及。 **取值范围**：长度为1~128个字符，支持大小写英文字母、数字、连字符。 **默认取值**：不涉及。
     * @return name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CreateDataframeJobRequestBody withDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * **参数解释**：描述信息。 **约束限制**：不涉及。 **取值范围**：长度为0-1024的任意字符组合，不包含“!”、“<”、“>”、“=”、“&”、“\"”、“'”。 **默认取值**：不涉及。 
     * @return description
     */
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public CreateDataframeJobRequestBody withEndpointName(String endpointName) {
        this.endpointName = endpointName;
        return this;
    }

    /**
     * **参数解释**：Endpoint名称。 **约束限制**：不涉及。 **取值范围**：长度为1~128个字符，支持大小写英文字母、数字、连字符。 **默认取值**：不涉及。
     * @return endpointName
     */
    public String getEndpointName() {
        return endpointName;
    }

    public void setEndpointName(String endpointName) {
        this.endpointName = endpointName;
    }

    public CreateDataframeJobRequestBody withWorkerGroupNames(List<String> workerGroupNames) {
        this.workerGroupNames = workerGroupNames;
        return this;
    }

    public CreateDataframeJobRequestBody addWorkerGroupNamesItem(String workerGroupNamesItem) {
        if (this.workerGroupNames == null) {
            this.workerGroupNames = new ArrayList<>();
        }
        this.workerGroupNames.add(workerGroupNamesItem);
        return this;
    }

    public CreateDataframeJobRequestBody withWorkerGroupNames(Consumer<List<String>> workerGroupNamesSetter) {
        if (this.workerGroupNames == null) {
            this.workerGroupNames = new ArrayList<>();
        }
        workerGroupNamesSetter.accept(this.workerGroupNames);
        return this;
    }

    /**
     * **参数解释**：工作组名称。 **约束限制**：不涉及。 **取值范围**：长度为1~63个字符，支持字母、数字和中划线的组合。 **默认取值**：不涉及。
     * @return workerGroupNames
     */
    public List<String> getWorkerGroupNames() {
        return workerGroupNames;
    }

    public void setWorkerGroupNames(List<String> workerGroupNames) {
        this.workerGroupNames = workerGroupNames;
    }

    public CreateDataframeJobRequestBody withAgencyName(String agencyName) {
        this.agencyName = agencyName;
        return this;
    }

    /**
     * **参数解释**：委托名称。  **约束限制**：不涉及。 **取值范围**：长度为1~128个字符，支持大小写英文字母、数字、连字符。 **默认取值**：不涉及。
     * @return agencyName
     */
    public String getAgencyName() {
        return agencyName;
    }

    public void setAgencyName(String agencyName) {
        this.agencyName = agencyName;
    }

    public CreateDataframeJobRequestBody withConfig(DataframeJobConfig config) {
        this.config = config;
        return this;
    }

    public CreateDataframeJobRequestBody withConfig(Consumer<DataframeJobConfig> configSetter) {
        if (this.config == null) {
            this.config = new DataframeJobConfig();
            configSetter.accept(this.config);
        }

        return this;
    }

    /**
     * Get config
     * @return config
     */
    public DataframeJobConfig getConfig() {
        return config;
    }

    public void setConfig(DataframeJobConfig config) {
        this.config = config;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CreateDataframeJobRequestBody that = (CreateDataframeJobRequestBody) obj;
        return Objects.equals(this.name, that.name) && Objects.equals(this.description, that.description)
            && Objects.equals(this.endpointName, that.endpointName)
            && Objects.equals(this.workerGroupNames, that.workerGroupNames)
            && Objects.equals(this.agencyName, that.agencyName) && Objects.equals(this.config, that.config);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, description, endpointName, workerGroupNames, agencyName, config);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CreateDataframeJobRequestBody {\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
        sb.append("    endpointName: ").append(toIndentedString(endpointName)).append("\n");
        sb.append("    workerGroupNames: ").append(toIndentedString(workerGroupNames)).append("\n");
        sb.append("    agencyName: ").append(toIndentedString(agencyName)).append("\n");
        sb.append("    config: ").append(toIndentedString(config)).append("\n");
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
