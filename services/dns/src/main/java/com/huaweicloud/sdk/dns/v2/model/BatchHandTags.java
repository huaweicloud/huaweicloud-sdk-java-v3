package com.huaweicloud.sdk.dns.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释：** 批量操作标签请求体，包含待操作的标签列表及操作类型。 **约束限制：** 不涉及。
 */
public class BatchHandTags {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags")

    private List<TagReq> tags = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "action")

    private String action;

    public BatchHandTags withTags(List<TagReq> tags) {
        this.tags = tags;
        return this;
    }

    public BatchHandTags addTagsItem(TagReq tagsItem) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        this.tags.add(tagsItem);
        return this;
    }

    public BatchHandTags withTags(Consumer<List<TagReq>> tagsSetter) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        tagsSetter.accept(this.tags);
        return this;
    }

    /**
     * **参数解释：** 标签列表。 该字段为数组，每个元素包含标签键和标签值，用于资源标签的分类管理与筛选。 **约束限制：** 删除时tags结构体不能缺失。
     * @return tags
     */
    public List<TagReq> getTags() {
        return tags;
    }

    public void setTags(List<TagReq> tags) {
        this.tags = tags;
    }

    public BatchHandTags withAction(String action) {
        this.action = action;
        return this;
    }

    /**
     * **参数解释：** 操作标识（区分大小写）。 **约束限制：** 不涉及。 **取值范围：** - create：创建 - delete：删除  **默认取值：** 不涉及。
     * @return action
     */
    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BatchHandTags that = (BatchHandTags) obj;
        return Objects.equals(this.tags, that.tags) && Objects.equals(this.action, that.action);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tags, action);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class BatchHandTags {\n");
        sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
        sb.append("    action: ").append(toIndentedString(action)).append("\n");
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
