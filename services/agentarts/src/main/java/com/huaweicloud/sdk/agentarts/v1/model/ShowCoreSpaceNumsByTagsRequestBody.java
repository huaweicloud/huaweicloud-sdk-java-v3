package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * ShowCoreSpaceNumsByTagsRequestBody
 */
public class ShowCoreSpaceNumsByTagsRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "without_any_tag")

    private Boolean withoutAnyTag;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags")

    private List<CoreSpaceTagValuesForTMS> tags = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "matches")

    private List<CoreSpaceTagForTMS> matches = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags_any")

    private List<CoreSpaceTagValuesForTMS> tagsAny = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "not_tags")

    private List<CoreSpaceTagValuesForTMS> notTags = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "not_tags_any")

    private List<CoreSpaceTagValuesForTMS> notTagsAny = null;

    public ShowCoreSpaceNumsByTagsRequestBody withWithoutAnyTag(Boolean withoutAnyTag) {
        this.withoutAnyTag = withoutAnyTag;
        return this;
    }

    /**
     * **参数解释：** 不包含任意一个标签，该字段为true时查询所有不带标签的资源，此时忽略 “tags”、“tags_any”、“not_tags”、“not_tags_any”字段。 **约束限制：** 不涉及。 **取值范围：** - true：不包含任意一个标签，查询所有不带标签的资源 - false：不限制标签过滤 **默认取值：** 不涉及。 
     * @return withoutAnyTag
     */
    public Boolean getWithoutAnyTag() {
        return withoutAnyTag;
    }

    public void setWithoutAnyTag(Boolean withoutAnyTag) {
        this.withoutAnyTag = withoutAnyTag;
    }

    public ShowCoreSpaceNumsByTagsRequestBody withTags(List<CoreSpaceTagValuesForTMS> tags) {
        this.tags = tags;
        return this;
    }

    public ShowCoreSpaceNumsByTagsRequestBody addTagsItem(CoreSpaceTagValuesForTMS tagsItem) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        this.tags.add(tagsItem);
        return this;
    }

    public ShowCoreSpaceNumsByTagsRequestBody withTags(Consumer<List<CoreSpaceTagValuesForTMS>> tagsSetter) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        tagsSetter.accept(this.tags);
        return this;
    }

    /**
     * **参数解释：** 包含标签。 最多包含20个key，每个key下面的value最多20个，每个key对应的value可以为空数组但结构体不能缺失。 结果返回包含所有标签的资源列表，key之间是与的关系，key-value结构中value是或的关系。 无tag过滤条件时返回全量数据。 **约束限制：** Key不能重复，同一个key中values不能重复。 
     * @return tags
     */
    public List<CoreSpaceTagValuesForTMS> getTags() {
        return tags;
    }

    public void setTags(List<CoreSpaceTagValuesForTMS> tags) {
        this.tags = tags;
    }

    public ShowCoreSpaceNumsByTagsRequestBody withMatches(List<CoreSpaceTagForTMS> matches) {
        this.matches = matches;
        return this;
    }

    public ShowCoreSpaceNumsByTagsRequestBody addMatchesItem(CoreSpaceTagForTMS matchesItem) {
        if (this.matches == null) {
            this.matches = new ArrayList<>();
        }
        this.matches.add(matchesItem);
        return this;
    }

    public ShowCoreSpaceNumsByTagsRequestBody withMatches(Consumer<List<CoreSpaceTagForTMS>> matchesSetter) {
        if (this.matches == null) {
            this.matches = new ArrayList<>();
        }
        matchesSetter.accept(this.matches);
        return this;
    }

    /**
     * **参数解释：** 标签键值匹配规则，最多包含20个key，每个key对应的value可以为空数组但结构体不能缺失。key之间是与的关系，key-value结构中value是或的关系。无matches过滤条件时返回全量数据。 当matches和tags同时存在时，表示获取同时满足matches和tags的资源。 **约束限制：** Key不能重复，同一个key中values不能重复。 
     * @return matches
     */
    public List<CoreSpaceTagForTMS> getMatches() {
        return matches;
    }

    public void setMatches(List<CoreSpaceTagForTMS> matches) {
        this.matches = matches;
    }

    public ShowCoreSpaceNumsByTagsRequestBody withTagsAny(List<CoreSpaceTagValuesForTMS> tagsAny) {
        this.tagsAny = tagsAny;
        return this;
    }

    public ShowCoreSpaceNumsByTagsRequestBody addTagsAnyItem(CoreSpaceTagValuesForTMS tagsAnyItem) {
        if (this.tagsAny == null) {
            this.tagsAny = new ArrayList<>();
        }
        this.tagsAny.add(tagsAnyItem);
        return this;
    }

    public ShowCoreSpaceNumsByTagsRequestBody withTagsAny(Consumer<List<CoreSpaceTagValuesForTMS>> tagsAnySetter) {
        if (this.tagsAny == null) {
            this.tagsAny = new ArrayList<>();
        }
        tagsAnySetter.accept(this.tagsAny);
        return this;
    }

    /**
     * **参数解释：** 包含任意标签。最多包含20个key，每个key下面的value最多20个，每个key对应的value可以为空数组但结构体不能缺失。 结果返回包含标签的资源列表，key之间是或的关系，key-value结构中value是或的关系。 无过滤条件时返回全量数据。 **约束限制：** Key不能重复，同一个key中values不能重复。 
     * @return tagsAny
     */
    public List<CoreSpaceTagValuesForTMS> getTagsAny() {
        return tagsAny;
    }

    public void setTagsAny(List<CoreSpaceTagValuesForTMS> tagsAny) {
        this.tagsAny = tagsAny;
    }

    public ShowCoreSpaceNumsByTagsRequestBody withNotTags(List<CoreSpaceTagValuesForTMS> notTags) {
        this.notTags = notTags;
        return this;
    }

    public ShowCoreSpaceNumsByTagsRequestBody addNotTagsItem(CoreSpaceTagValuesForTMS notTagsItem) {
        if (this.notTags == null) {
            this.notTags = new ArrayList<>();
        }
        this.notTags.add(notTagsItem);
        return this;
    }

    public ShowCoreSpaceNumsByTagsRequestBody withNotTags(Consumer<List<CoreSpaceTagValuesForTMS>> notTagsSetter) {
        if (this.notTags == null) {
            this.notTags = new ArrayList<>();
        }
        notTagsSetter.accept(this.notTags);
        return this;
    }

    /**
     * **参数解释：** 不包含标签。 最多包含20个key，每个key下面的value最多20个，每个key对应的value可以为空数组但结构体不能缺失。 结果返回不包含标签的资源列表，key之间是与的关系，key-value结构中value是或的关系。 无过滤条件时返回全量数据。 **约束限制：** Key不能重复，同一个key中values不能重复。 
     * @return notTags
     */
    public List<CoreSpaceTagValuesForTMS> getNotTags() {
        return notTags;
    }

    public void setNotTags(List<CoreSpaceTagValuesForTMS> notTags) {
        this.notTags = notTags;
    }

    public ShowCoreSpaceNumsByTagsRequestBody withNotTagsAny(List<CoreSpaceTagValuesForTMS> notTagsAny) {
        this.notTagsAny = notTagsAny;
        return this;
    }

    public ShowCoreSpaceNumsByTagsRequestBody addNotTagsAnyItem(CoreSpaceTagValuesForTMS notTagsAnyItem) {
        if (this.notTagsAny == null) {
            this.notTagsAny = new ArrayList<>();
        }
        this.notTagsAny.add(notTagsAnyItem);
        return this;
    }

    public ShowCoreSpaceNumsByTagsRequestBody withNotTagsAny(
        Consumer<List<CoreSpaceTagValuesForTMS>> notTagsAnySetter) {
        if (this.notTagsAny == null) {
            this.notTagsAny = new ArrayList<>();
        }
        notTagsAnySetter.accept(this.notTagsAny);
        return this;
    }

    /**
     * **参数解释：** 不包含任意标签。 最多包含20个key，每个key下面的value最多20个，每个key对应的value可以为空数组但结构体不能缺失。 结果返回不包含标签的资源列表，key之间是或的关系，key-value结构中value是或的关系。 无过滤条件时返回全量数据。 **约束限制：** Key不能重复，同一个key中values不能重复。 
     * @return notTagsAny
     */
    public List<CoreSpaceTagValuesForTMS> getNotTagsAny() {
        return notTagsAny;
    }

    public void setNotTagsAny(List<CoreSpaceTagValuesForTMS> notTagsAny) {
        this.notTagsAny = notTagsAny;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ShowCoreSpaceNumsByTagsRequestBody that = (ShowCoreSpaceNumsByTagsRequestBody) obj;
        return Objects.equals(this.withoutAnyTag, that.withoutAnyTag) && Objects.equals(this.tags, that.tags)
            && Objects.equals(this.matches, that.matches) && Objects.equals(this.tagsAny, that.tagsAny)
            && Objects.equals(this.notTags, that.notTags) && Objects.equals(this.notTagsAny, that.notTagsAny);
    }

    @Override
    public int hashCode() {
        return Objects.hash(withoutAnyTag, tags, matches, tagsAny, notTags, notTagsAny);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ShowCoreSpaceNumsByTagsRequestBody {\n");
        sb.append("    withoutAnyTag: ").append(toIndentedString(withoutAnyTag)).append("\n");
        sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
        sb.append("    matches: ").append(toIndentedString(matches)).append("\n");
        sb.append("    tagsAny: ").append(toIndentedString(tagsAny)).append("\n");
        sb.append("    notTags: ").append(toIndentedString(notTags)).append("\n");
        sb.append("    notTagsAny: ").append(toIndentedString(notTagsAny)).append("\n");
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
