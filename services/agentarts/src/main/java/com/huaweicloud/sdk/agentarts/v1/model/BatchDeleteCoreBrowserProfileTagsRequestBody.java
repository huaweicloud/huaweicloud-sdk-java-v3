package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * BatchDeleteCoreBrowserProfileTagsRequestBody
 */
public class BatchDeleteCoreBrowserProfileTagsRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags")

    private List<CoreToolsTagForDeleteTMS> tags = null;

    public BatchDeleteCoreBrowserProfileTagsRequestBody withTags(List<CoreToolsTagForDeleteTMS> tags) {
        this.tags = tags;
        return this;
    }

    public BatchDeleteCoreBrowserProfileTagsRequestBody addTagsItem(CoreToolsTagForDeleteTMS tagsItem) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        this.tags.add(tagsItem);
        return this;
    }

    public BatchDeleteCoreBrowserProfileTagsRequestBody withTags(Consumer<List<CoreToolsTagForDeleteTMS>> tagsSetter) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        tagsSetter.accept(this.tags);
        return this;
    }

    /**
     * **参数解释：** 标签键值对列表。 **约束限制：** 最多20个标签，且标签键不能重复。
     * @return tags
     */
    public List<CoreToolsTagForDeleteTMS> getTags() {
        return tags;
    }

    public void setTags(List<CoreToolsTagForDeleteTMS> tags) {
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
        BatchDeleteCoreBrowserProfileTagsRequestBody that = (BatchDeleteCoreBrowserProfileTagsRequestBody) obj;
        return Objects.equals(this.tags, that.tags);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tags);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class BatchDeleteCoreBrowserProfileTagsRequestBody {\n");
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
