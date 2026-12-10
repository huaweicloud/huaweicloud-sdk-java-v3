package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * ListCoreManagedAgentByTagsRequestBody
 */
public class ListCoreManagedAgentByTagsRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "without_any_tag")

    private Boolean withoutAnyTag;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags")

    private List<ManagedAgentTagValuesForTMS> tags = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "matches")

    private List<ManagedAgentMatchForTMS> matches = null;

    public ListCoreManagedAgentByTagsRequestBody withWithoutAnyTag(Boolean withoutAnyTag) {
        this.withoutAnyTag = withoutAnyTag;
        return this;
    }

    /**
     * **参数解释**: 是否查询所有不带标签的资源。 **取值范围**: - true：查询所有不带标签的资源。 - false：查询范围包括所有带标签的资源。 **默认取值**: false
     * @return withoutAnyTag
     */
    public Boolean getWithoutAnyTag() {
        return withoutAnyTag;
    }

    public void setWithoutAnyTag(Boolean withoutAnyTag) {
        this.withoutAnyTag = withoutAnyTag;
    }

    public ListCoreManagedAgentByTagsRequestBody withTags(List<ManagedAgentTagValuesForTMS> tags) {
        this.tags = tags;
        return this;
    }

    public ListCoreManagedAgentByTagsRequestBody addTagsItem(ManagedAgentTagValuesForTMS tagsItem) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        this.tags.add(tagsItem);
        return this;
    }

    public ListCoreManagedAgentByTagsRequestBody withTags(Consumer<List<ManagedAgentTagValuesForTMS>> tagsSetter) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        tagsSetter.accept(this.tags);
        return this;
    }

    /**
     * **参数解释**: 指定查询的资源中需要包含哪些标签。结果返回包含所有标签的资源列表，key之间是与的关系，key-value结构中value是或的关系。 最多包含20个key，每个key下面的value最多20个。 **约束限制**: Key不能重复，同一个key中values不能重复。
     * @return tags
     */
    public List<ManagedAgentTagValuesForTMS> getTags() {
        return tags;
    }

    public void setTags(List<ManagedAgentTagValuesForTMS> tags) {
        this.tags = tags;
    }

    public ListCoreManagedAgentByTagsRequestBody withMatches(List<ManagedAgentMatchForTMS> matches) {
        this.matches = matches;
        return this;
    }

    public ListCoreManagedAgentByTagsRequestBody addMatchesItem(ManagedAgentMatchForTMS matchesItem) {
        if (this.matches == null) {
            this.matches = new ArrayList<>();
        }
        this.matches.add(matchesItem);
        return this;
    }

    public ListCoreManagedAgentByTagsRequestBody withMatches(Consumer<List<ManagedAgentMatchForTMS>> matchesSetter) {
        if (this.matches == null) {
            this.matches = new ArrayList<>();
        }
        matchesSetter.accept(this.matches);
        return this;
    }

    /**
     * **参数解释**: 搜索字段，key为要匹配的字段，当前只支持resource_name。key固定填写resource_name，value为资源名称，支持根据value的值做前缀搜索。 最多包含1个key。 **约束限制**: key为固定字典值，只支持resource_name，不能包含重复的key或不支持的key。
     * @return matches
     */
    public List<ManagedAgentMatchForTMS> getMatches() {
        return matches;
    }

    public void setMatches(List<ManagedAgentMatchForTMS> matches) {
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
        ListCoreManagedAgentByTagsRequestBody that = (ListCoreManagedAgentByTagsRequestBody) obj;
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
        sb.append("class ListCoreManagedAgentByTagsRequestBody {\n");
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
