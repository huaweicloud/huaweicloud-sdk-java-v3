package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * ShowCoreCodeInterpreterNumsByTagsRequestBody
 */
public class ShowCoreCodeInterpreterNumsByTagsRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "without_any_tag")

    private Boolean withoutAnyTag;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags")

    private List<CoreToolsTagValuesForTMS> tags = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "matches")

    private List<CoreToolsTagForTMS> matches = null;

    public ShowCoreCodeInterpreterNumsByTagsRequestBody withWithoutAnyTag(Boolean withoutAnyTag) {
        this.withoutAnyTag = withoutAnyTag;
        return this;
    }

    /**
     * **参数解释：** 是否查询所有不带标签的资源。 **约束限制：** 不涉及。 **取值范围：** - true：查询所有不带标签的资源，此时忽略\"tags\"字段。 - false：该条件不生效，返回所有资源或按\"tags\"、\"matches\"等条件过滤。 **默认取值：** false。
     * @return withoutAnyTag
     */
    public Boolean getWithoutAnyTag() {
        return withoutAnyTag;
    }

    public void setWithoutAnyTag(Boolean withoutAnyTag) {
        this.withoutAnyTag = withoutAnyTag;
    }

    public ShowCoreCodeInterpreterNumsByTagsRequestBody withTags(List<CoreToolsTagValuesForTMS> tags) {
        this.tags = tags;
        return this;
    }

    public ShowCoreCodeInterpreterNumsByTagsRequestBody addTagsItem(CoreToolsTagValuesForTMS tagsItem) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        this.tags.add(tagsItem);
        return this;
    }

    public ShowCoreCodeInterpreterNumsByTagsRequestBody withTags(Consumer<List<CoreToolsTagValuesForTMS>> tagsSetter) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        tagsSetter.accept(this.tags);
        return this;
    }

    /**
     * **参数解释：** 包含标签，结果返回包含所有标签的资源列表。无tag过滤条件时返回全量数据。 **约束限制：** 最多包含20个key，每个key下面的value最多20个。Key不能重复，同一个key中values不能重复。每个key对应的value可以为空数组但结构体不能缺失。数组长度0-20。
     * @return tags
     */
    public List<CoreToolsTagValuesForTMS> getTags() {
        return tags;
    }

    public void setTags(List<CoreToolsTagValuesForTMS> tags) {
        this.tags = tags;
    }

    public ShowCoreCodeInterpreterNumsByTagsRequestBody withMatches(List<CoreToolsTagForTMS> matches) {
        this.matches = matches;
        return this;
    }

    public ShowCoreCodeInterpreterNumsByTagsRequestBody addMatchesItem(CoreToolsTagForTMS matchesItem) {
        if (this.matches == null) {
            this.matches = new ArrayList<>();
        }
        this.matches.add(matchesItem);
        return this;
    }

    public ShowCoreCodeInterpreterNumsByTagsRequestBody withMatches(Consumer<List<CoreToolsTagForTMS>> matchesSetter) {
        if (this.matches == null) {
            this.matches = new ArrayList<>();
        }
        matchesSetter.accept(this.matches);
        return this;
    }

    /**
     * **参数解释：** 标签键值匹配规则，key之间是与的关系，key-value结构中value是或的关系。无matches过滤条件时返回全量数据，当matches和tags同时存在时表示获取同时满足matches和tags的资源。 **约束限制：** Key不能重复，同一个key中values不能重复，每个key对应的value可以为空数组但结构体不能缺失。数组长度最大为1。
     * @return matches
     */
    public List<CoreToolsTagForTMS> getMatches() {
        return matches;
    }

    public void setMatches(List<CoreToolsTagForTMS> matches) {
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
        ShowCoreCodeInterpreterNumsByTagsRequestBody that = (ShowCoreCodeInterpreterNumsByTagsRequestBody) obj;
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
        sb.append("class ShowCoreCodeInterpreterNumsByTagsRequestBody {\n");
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
