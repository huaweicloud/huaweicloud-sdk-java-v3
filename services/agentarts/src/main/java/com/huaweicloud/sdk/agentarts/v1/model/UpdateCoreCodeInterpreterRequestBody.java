package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 代码解释器请求体。
 */
public class UpdateCoreCodeInterpreterRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "observability")

    private CoreToolsObservability observability;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags")

    private List<CoreToolsTag> tags = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "root_ca_certificates")

    private List<RootCaCertificate> rootCaCertificates = null;

    public UpdateCoreCodeInterpreterRequestBody withObservability(CoreToolsObservability observability) {
        this.observability = observability;
        return this;
    }

    public UpdateCoreCodeInterpreterRequestBody withObservability(
        Consumer<CoreToolsObservability> observabilitySetter) {
        if (this.observability == null) {
            this.observability = new CoreToolsObservability();
            observabilitySetter.accept(this.observability);
        }

        return this;
    }

    /**
     * Get observability
     * @return observability
     */
    public CoreToolsObservability getObservability() {
        return observability;
    }

    public void setObservability(CoreToolsObservability observability) {
        this.observability = observability;
    }

    public UpdateCoreCodeInterpreterRequestBody withTags(List<CoreToolsTag> tags) {
        this.tags = tags;
        return this;
    }

    public UpdateCoreCodeInterpreterRequestBody addTagsItem(CoreToolsTag tagsItem) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        this.tags.add(tagsItem);
        return this;
    }

    public UpdateCoreCodeInterpreterRequestBody withTags(Consumer<List<CoreToolsTag>> tagsSetter) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        tagsSetter.accept(this.tags);
        return this;
    }

    /**
     * **参数解释：** 资源标签。 **约束限制：** 最多20个，且键值不能重复。
     * @return tags
     */
    public List<CoreToolsTag> getTags() {
        return tags;
    }

    public void setTags(List<CoreToolsTag> tags) {
        this.tags = tags;
    }

    public UpdateCoreCodeInterpreterRequestBody withRootCaCertificates(List<RootCaCertificate> rootCaCertificates) {
        this.rootCaCertificates = rootCaCertificates;
        return this;
    }

    public UpdateCoreCodeInterpreterRequestBody addRootCaCertificatesItem(RootCaCertificate rootCaCertificatesItem) {
        if (this.rootCaCertificates == null) {
            this.rootCaCertificates = new ArrayList<>();
        }
        this.rootCaCertificates.add(rootCaCertificatesItem);
        return this;
    }

    public UpdateCoreCodeInterpreterRequestBody withRootCaCertificates(
        Consumer<List<RootCaCertificate>> rootCaCertificatesSetter) {
        if (this.rootCaCertificates == null) {
            this.rootCaCertificates = new ArrayList<>();
        }
        rootCaCertificatesSetter.accept(this.rootCaCertificates);
        return this;
    }

    /**
     * **参数解释：** CSMS 凭据（CA 证书）引用列表，元素为对象。 **约束限制：** 最多 10 个；name 需要满足正则表达式：^[a-zA-Z0-9_-]{1,64}$。 **更新语义：** 字段缺省（不出现该键）= 保留原有配置，不是删除；显式传空数组 = 清空；非空数组 = 全量替换。 **默认取值：** 不传表示不修改既有配置。
     * @return rootCaCertificates
     */
    public List<RootCaCertificate> getRootCaCertificates() {
        return rootCaCertificates;
    }

    public void setRootCaCertificates(List<RootCaCertificate> rootCaCertificates) {
        this.rootCaCertificates = rootCaCertificates;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UpdateCoreCodeInterpreterRequestBody that = (UpdateCoreCodeInterpreterRequestBody) obj;
        return Objects.equals(this.observability, that.observability) && Objects.equals(this.tags, that.tags)
            && Objects.equals(this.rootCaCertificates, that.rootCaCertificates);
    }

    @Override
    public int hashCode() {
        return Objects.hash(observability, tags, rootCaCertificates);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UpdateCoreCodeInterpreterRequestBody {\n");
        sb.append("    observability: ").append(toIndentedString(observability)).append("\n");
        sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
        sb.append("    rootCaCertificates: ").append(toIndentedString(rootCaCertificates)).append("\n");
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
