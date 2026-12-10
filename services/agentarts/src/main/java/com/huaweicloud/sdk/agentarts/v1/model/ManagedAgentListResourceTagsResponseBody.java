package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释**: 查询指定资源标签列表响应Body体。
 */
public class ManagedAgentListResourceTagsResponseBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags")

    private List<ManagedAgentTagForTMS> tags = null;

    public ManagedAgentListResourceTagsResponseBody withTags(List<ManagedAgentTagForTMS> tags) {
        this.tags = tags;
        return this;
    }

    public ManagedAgentListResourceTagsResponseBody addTagsItem(ManagedAgentTagForTMS tagsItem) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        this.tags.add(tagsItem);
        return this;
    }

    public ManagedAgentListResourceTagsResponseBody withTags(Consumer<List<ManagedAgentTagForTMS>> tagsSetter) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        tagsSetter.accept(this.tags);
        return this;
    }

    /**
     * **参数解释**: 资源下的标签信息。 元素个数0-20。
     * @return tags
     */
    public List<ManagedAgentTagForTMS> getTags() {
        return tags;
    }

    public void setTags(List<ManagedAgentTagForTMS> tags) {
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
        ManagedAgentListResourceTagsResponseBody that = (ManagedAgentListResourceTagsResponseBody) obj;
        return Objects.equals(this.tags, that.tags);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tags);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ManagedAgentListResourceTagsResponseBody {\n");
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
