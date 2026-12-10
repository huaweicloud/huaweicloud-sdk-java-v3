package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 按标签检索资源实例时的过滤条件，用于统计与分页列表接口。
 */
public class ResourceInstanceListQueryRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "without_any_tag")

    private Boolean withoutAnyTag;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags")

    private List<FilterTag> tags = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "matches")

    private List<Match> matches = null;

    public ResourceInstanceListQueryRequestBody withWithoutAnyTag(Boolean withoutAnyTag) {
        this.withoutAnyTag = withoutAnyTag;
        return this;
    }

    /**
     * **参数解释**: 是否仅查询未绑定任何标签的资源。 **约束限制**: 为 true 时返回所有不带标签的资源，此时忽略 tags 字段；为 false 或未指定时该条件不生效。 **取值范围**:  - true：仅查询未绑定任何标签的资源。 - false：查询所有资源。  **默认取值**: false。 
     * @return withoutAnyTag
     */
    public Boolean getWithoutAnyTag() {
        return withoutAnyTag;
    }

    public void setWithoutAnyTag(Boolean withoutAnyTag) {
        this.withoutAnyTag = withoutAnyTag;
    }

    public ResourceInstanceListQueryRequestBody withTags(List<FilterTag> tags) {
        this.tags = tags;
        return this;
    }

    public ResourceInstanceListQueryRequestBody addTagsItem(FilterTag tagsItem) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        this.tags.add(tagsItem);
        return this;
    }

    public ResourceInstanceListQueryRequestBody withTags(Consumer<List<FilterTag>> tagsSetter) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        tagsSetter.accept(this.tags);
        return this;
    }

    /**
     * **参数解释**: 按标签过滤资源。 **约束限制**: 最多指定 20 个标签键，每个键下最多 64 个取值；多个标签键之间为“与”关系，同一键下多个取值为“或”关系；若某键的 values 为空数组，表示仅按该键是否存在进行过滤。 **取值范围**: 不涉及。 **默认取值**: 不涉及。 
     * @return tags
     */
    public List<FilterTag> getTags() {
        return tags;
    }

    public void setTags(List<FilterTag> tags) {
        this.tags = tags;
    }

    public ResourceInstanceListQueryRequestBody withMatches(List<Match> matches) {
        this.matches = matches;
        return this;
    }

    public ResourceInstanceListQueryRequestBody addMatchesItem(Match matchesItem) {
        if (this.matches == null) {
            this.matches = new ArrayList<>();
        }
        this.matches.add(matchesItem);
        return this;
    }

    public ResourceInstanceListQueryRequestBody withMatches(Consumer<List<Match>> matchesSetter) {
        if (this.matches == null) {
            this.matches = new ArrayList<>();
        }
        matchesSetter.accept(this.matches);
        return this;
    }

    /**
     * **参数解释**: 按资源名称或资源 ID 等属性进行附加匹配，可与标签条件组合使用。 **约束限制**: key 仅支持 resource_name 或 resource_id，且不可重复（resource_name、resource_id 各自最多出现一次）。 **取值范围**: 不涉及。 **默认取值**: 不涉及。 
     * @return matches
     */
    public List<Match> getMatches() {
        return matches;
    }

    public void setMatches(List<Match> matches) {
        this.matches = matches;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ResourceInstanceListQueryRequestBody that = (ResourceInstanceListQueryRequestBody) obj;
        return Objects.equals(this.withoutAnyTag, that.withoutAnyTag) && Objects.equals(this.tags, that.tags)
            && Objects.equals(this.matches, that.matches);
    }

    @Override
    public int hashCode() {
        return Objects.hash(withoutAnyTag, tags, matches);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ResourceInstanceListQueryRequestBody {\n");
        sb.append("    withoutAnyTag: ").append(toIndentedString(withoutAnyTag)).append("\n");
        sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
        sb.append("    matches: ").append(toIndentedString(matches)).append("\n");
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
