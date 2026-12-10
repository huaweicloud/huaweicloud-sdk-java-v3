package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释**： 创建环境请求体。
 */
public class CreateEnvironmentRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "name")

    private String name;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "description")

    private String description;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "container_image_url")

    private String containerImageUrl;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "network_config")

    private EnvironmentNetworkConfig networkConfig;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "storage_config")

    private EnvironmentStorageConfig storageConfig;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags")

    private List<CoreAgentTagItem> tags = null;

    public CreateEnvironmentRequestBody withName(String name) {
        this.name = name;
        return this;
    }

    /**
     * **参数解释**： 环境名称。 **约束限制**： 同一账号下名称不可重复。 **取值范围**： 长度为2-48个字符，可包含中文、字母、数字、下划线和中划线。 **默认取值**： 不涉及。
     * @return name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CreateEnvironmentRequestBody withDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * **参数解释**： 环境描述信息。 **约束限制**： 不涉及。 **取值范围**： 长度为0-4096个字符。 **默认取值**： 不涉及。
     * @return description
     */
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public CreateEnvironmentRequestBody withContainerImageUrl(String containerImageUrl) {
        this.containerImageUrl = containerImageUrl;
        return this;
    }

    /**
     * **参数解释**： 自定义镜像URL，指定运行时使用的容器镜像。 **约束限制**： 不涉及。 **取值范围**： 长度为0-512个字符。 **默认取值**： 不涉及。
     * @return containerImageUrl
     */
    public String getContainerImageUrl() {
        return containerImageUrl;
    }

    public void setContainerImageUrl(String containerImageUrl) {
        this.containerImageUrl = containerImageUrl;
    }

    public CreateEnvironmentRequestBody withNetworkConfig(EnvironmentNetworkConfig networkConfig) {
        this.networkConfig = networkConfig;
        return this;
    }

    public CreateEnvironmentRequestBody withNetworkConfig(Consumer<EnvironmentNetworkConfig> networkConfigSetter) {
        if (this.networkConfig == null) {
            this.networkConfig = new EnvironmentNetworkConfig();
            networkConfigSetter.accept(this.networkConfig);
        }

        return this;
    }

    /**
     * Get networkConfig
     * @return networkConfig
     */
    public EnvironmentNetworkConfig getNetworkConfig() {
        return networkConfig;
    }

    public void setNetworkConfig(EnvironmentNetworkConfig networkConfig) {
        this.networkConfig = networkConfig;
    }

    public CreateEnvironmentRequestBody withStorageConfig(EnvironmentStorageConfig storageConfig) {
        this.storageConfig = storageConfig;
        return this;
    }

    public CreateEnvironmentRequestBody withStorageConfig(Consumer<EnvironmentStorageConfig> storageConfigSetter) {
        if (this.storageConfig == null) {
            this.storageConfig = new EnvironmentStorageConfig();
            storageConfigSetter.accept(this.storageConfig);
        }

        return this;
    }

    /**
     * Get storageConfig
     * @return storageConfig
     */
    public EnvironmentStorageConfig getStorageConfig() {
        return storageConfig;
    }

    public void setStorageConfig(EnvironmentStorageConfig storageConfig) {
        this.storageConfig = storageConfig;
    }

    public CreateEnvironmentRequestBody withTags(List<CoreAgentTagItem> tags) {
        this.tags = tags;
        return this;
    }

    public CreateEnvironmentRequestBody addTagsItem(CoreAgentTagItem tagsItem) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        this.tags.add(tagsItem);
        return this;
    }

    public CreateEnvironmentRequestBody withTags(Consumer<List<CoreAgentTagItem>> tagsSetter) {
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
        CreateEnvironmentRequestBody that = (CreateEnvironmentRequestBody) obj;
        return Objects.equals(this.name, that.name) && Objects.equals(this.description, that.description)
            && Objects.equals(this.containerImageUrl, that.containerImageUrl)
            && Objects.equals(this.networkConfig, that.networkConfig)
            && Objects.equals(this.storageConfig, that.storageConfig) && Objects.equals(this.tags, that.tags);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, description, containerImageUrl, networkConfig, storageConfig, tags);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CreateEnvironmentRequestBody {\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
        sb.append("    containerImageUrl: ").append(toIndentedString(containerImageUrl)).append("\n");
        sb.append("    networkConfig: ").append(toIndentedString(networkConfig)).append("\n");
        sb.append("    storageConfig: ").append(toIndentedString(storageConfig)).append("\n");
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
