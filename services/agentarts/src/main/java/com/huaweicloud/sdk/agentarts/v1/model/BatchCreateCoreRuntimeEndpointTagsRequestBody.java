package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 批量创建运行时访问方式标签请求Body体。
 */
public class BatchCreateCoreRuntimeEndpointTagsRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags")

    private List<CoreRunTagForPostTMS> tags = null;

    public BatchCreateCoreRuntimeEndpointTagsRequestBody withTags(List<CoreRunTagForPostTMS> tags) {
        this.tags = tags;
        return this;
    }

    public BatchCreateCoreRuntimeEndpointTagsRequestBody addTagsItem(CoreRunTagForPostTMS tagsItem) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        this.tags.add(tagsItem);
        return this;
    }

    public BatchCreateCoreRuntimeEndpointTagsRequestBody withTags(Consumer<List<CoreRunTagForPostTMS>> tagsSetter) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        tagsSetter.accept(this.tags);
        return this;
    }

    /**
     * 标签键值对列表。
     * @return tags
     */
    public List<CoreRunTagForPostTMS> getTags() {
        return tags;
    }

    public void setTags(List<CoreRunTagForPostTMS> tags) {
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
        BatchCreateCoreRuntimeEndpointTagsRequestBody that = (BatchCreateCoreRuntimeEndpointTagsRequestBody) obj;
        return Objects.equals(this.tags, that.tags);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tags);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class BatchCreateCoreRuntimeEndpointTagsRequestBody {\n");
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
