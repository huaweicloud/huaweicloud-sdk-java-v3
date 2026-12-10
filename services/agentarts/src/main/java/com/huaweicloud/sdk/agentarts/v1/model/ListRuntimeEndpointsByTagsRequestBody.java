package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 根据标签查询运行时访问方式资源的请求Body体。
 */
public class ListRuntimeEndpointsByTagsRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "without_any_tag")

    private Boolean withoutAnyTag;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags")

    private List<CoreRunTagValuesForTMS> tags = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "matches")

    private List<CoreRunTagForTMS> matches = null;

    public ListRuntimeEndpointsByTagsRequestBody withWithoutAnyTag(Boolean withoutAnyTag) {
        this.withoutAnyTag = withoutAnyTag;
        return this;
    }

    /**
     * 是否查询所有不带标签的资源，默认false。
     * @return withoutAnyTag
     */
    public Boolean getWithoutAnyTag() {
        return withoutAnyTag;
    }

    public void setWithoutAnyTag(Boolean withoutAnyTag) {
        this.withoutAnyTag = withoutAnyTag;
    }

    public ListRuntimeEndpointsByTagsRequestBody withTags(List<CoreRunTagValuesForTMS> tags) {
        this.tags = tags;
        return this;
    }

    public ListRuntimeEndpointsByTagsRequestBody addTagsItem(CoreRunTagValuesForTMS tagsItem) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        this.tags.add(tagsItem);
        return this;
    }

    public ListRuntimeEndpointsByTagsRequestBody withTags(Consumer<List<CoreRunTagValuesForTMS>> tagsSetter) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        tagsSetter.accept(this.tags);
        return this;
    }

    /**
     * 包含的标签列表，key之间是与的关系，value是或的关系。
     * @return tags
     */
    public List<CoreRunTagValuesForTMS> getTags() {
        return tags;
    }

    public void setTags(List<CoreRunTagValuesForTMS> tags) {
        this.tags = tags;
    }

    public ListRuntimeEndpointsByTagsRequestBody withMatches(List<CoreRunTagForTMS> matches) {
        this.matches = matches;
        return this;
    }

    public ListRuntimeEndpointsByTagsRequestBody addMatchesItem(CoreRunTagForTMS matchesItem) {
        if (this.matches == null) {
            this.matches = new ArrayList<>();
        }
        this.matches.add(matchesItem);
        return this;
    }

    public ListRuntimeEndpointsByTagsRequestBody withMatches(Consumer<List<CoreRunTagForTMS>> matchesSetter) {
        if (this.matches == null) {
            this.matches = new ArrayList<>();
        }
        matchesSetter.accept(this.matches);
        return this;
    }

    /**
     * 搜索字段，key只支持resource_name。
     * @return matches
     */
    public List<CoreRunTagForTMS> getMatches() {
        return matches;
    }

    public void setMatches(List<CoreRunTagForTMS> matches) {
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
        ListRuntimeEndpointsByTagsRequestBody that = (ListRuntimeEndpointsByTagsRequestBody) obj;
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
        sb.append("class ListRuntimeEndpointsByTagsRequestBody {\n");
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
