package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释**: 批量创建记忆库标签请求Body体。 **约束限制**: 不涉及。 **取值范围**: 不涉及。 **默认取值**: 不涉及。
 */
public class BatchCreateCoreSpaceTagsRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags")

    private List<CoreSpaceTagForPostTMS> tags = null;

    public BatchCreateCoreSpaceTagsRequestBody withTags(List<CoreSpaceTagForPostTMS> tags) {
        this.tags = tags;
        return this;
    }

    public BatchCreateCoreSpaceTagsRequestBody addTagsItem(CoreSpaceTagForPostTMS tagsItem) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        this.tags.add(tagsItem);
        return this;
    }

    public BatchCreateCoreSpaceTagsRequestBody withTags(Consumer<List<CoreSpaceTagForPostTMS>> tagsSetter) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        tagsSetter.accept(this.tags);
        return this;
    }

    /**
     * **参数解释：** 标签键值对列表，每个元素为CoreSpaceTagForPostTMS对象，包含标签键（key）和标签值（value）。 **约束限制**: 标签列表最多包含20个标签键值对。 
     * @return tags
     */
    public List<CoreSpaceTagForPostTMS> getTags() {
        return tags;
    }

    public void setTags(List<CoreSpaceTagForPostTMS> tags) {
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
        BatchCreateCoreSpaceTagsRequestBody that = (BatchCreateCoreSpaceTagsRequestBody) obj;
        return Objects.equals(this.tags, that.tags);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tags);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class BatchCreateCoreSpaceTagsRequestBody {\n");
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
