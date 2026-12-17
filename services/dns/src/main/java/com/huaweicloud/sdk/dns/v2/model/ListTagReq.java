package com.huaweicloud.sdk.dns.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释：** 使用标签查询资源实例的请求体，包含标签过滤条件、分页参数及操作类型。 **约束限制：** 不涉及。
 */
public class ListTagReq {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags")

    private List<TagValuesReq> tags = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags_any")

    private List<TagValuesReq> tagsAny = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "not_tags")

    private List<TagValuesReq> notTags = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "not_tags_any")

    private List<TagValuesReq> notTagsAny = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "limit")

    private Integer limit;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "offset")

    private Integer offset;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "action")

    private String action;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "matches")

    private List<Match> matches = null;

    public ListTagReq withTags(List<TagValuesReq> tags) {
        this.tags = tags;
        return this;
    }

    public ListTagReq addTagsItem(TagValuesReq tagsItem) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        this.tags.add(tagsItem);
        return this;
    }

    public ListTagReq withTags(Consumer<List<TagValuesReq>> tagsSetter) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        tagsSetter.accept(this.tags);
        return this;
    }

    /**
     * **参数解释：** 包含标签。 该字段为数组，每个元素包含标签键和标签值，用于资源标签的分类管理与筛选。 **约束限制：** 最多包含10个key，每个key下面的value最多10个，结构体不能缺失，key不能为空或者空字符串。Key不能重复，同一个key中values不能重复。
     * @return tags
     */
    public List<TagValuesReq> getTags() {
        return tags;
    }

    public void setTags(List<TagValuesReq> tags) {
        this.tags = tags;
    }

    public ListTagReq withTagsAny(List<TagValuesReq> tagsAny) {
        this.tagsAny = tagsAny;
        return this;
    }

    public ListTagReq addTagsAnyItem(TagValuesReq tagsAnyItem) {
        if (this.tagsAny == null) {
            this.tagsAny = new ArrayList<>();
        }
        this.tagsAny.add(tagsAnyItem);
        return this;
    }

    public ListTagReq withTagsAny(Consumer<List<TagValuesReq>> tagsAnySetter) {
        if (this.tagsAny == null) {
            this.tagsAny = new ArrayList<>();
        }
        tagsAnySetter.accept(this.tagsAny);
        return this;
    }

    /**
     * **参数解释：** 包含任意标签。 该字段为数组，每个元素包含标签键和标签值数组，用于按\"任意匹配\"筛选含指定任意标签的资源。 **约束限制：** 最多包含10个key，每个key下面的value最多10个，结构体不能缺失，key不能为空或者空字符串。Key不能重复，同一个key中values不能重复。
     * @return tagsAny
     */
    public List<TagValuesReq> getTagsAny() {
        return tagsAny;
    }

    public void setTagsAny(List<TagValuesReq> tagsAny) {
        this.tagsAny = tagsAny;
    }

    public ListTagReq withNotTags(List<TagValuesReq> notTags) {
        this.notTags = notTags;
        return this;
    }

    public ListTagReq addNotTagsItem(TagValuesReq notTagsItem) {
        if (this.notTags == null) {
            this.notTags = new ArrayList<>();
        }
        this.notTags.add(notTagsItem);
        return this;
    }

    public ListTagReq withNotTags(Consumer<List<TagValuesReq>> notTagsSetter) {
        if (this.notTags == null) {
            this.notTags = new ArrayList<>();
        }
        notTagsSetter.accept(this.notTags);
        return this;
    }

    /**
     * **参数解释：** 不包含标签。 该字段为数组，每个元素包含标签键和标签值数组，用于反向筛选不含指定全部标签的资源。 **约束限制：** 最多包含10个key，每个key下面的value最多10个，结构体不能缺失，key不能为空或者空字符串。Key不能重复，同一个key中values不能重复。
     * @return notTags
     */
    public List<TagValuesReq> getNotTags() {
        return notTags;
    }

    public void setNotTags(List<TagValuesReq> notTags) {
        this.notTags = notTags;
    }

    public ListTagReq withNotTagsAny(List<TagValuesReq> notTagsAny) {
        this.notTagsAny = notTagsAny;
        return this;
    }

    public ListTagReq addNotTagsAnyItem(TagValuesReq notTagsAnyItem) {
        if (this.notTagsAny == null) {
            this.notTagsAny = new ArrayList<>();
        }
        this.notTagsAny.add(notTagsAnyItem);
        return this;
    }

    public ListTagReq withNotTagsAny(Consumer<List<TagValuesReq>> notTagsAnySetter) {
        if (this.notTagsAny == null) {
            this.notTagsAny = new ArrayList<>();
        }
        notTagsAnySetter.accept(this.notTagsAny);
        return this;
    }

    /**
     * **参数解释：** 不包含任意标签。 该字段为数组，每个元素包含标签键和标签值数组，用于按\"任意匹配\"反向筛选不含指定任意标签的资源。 **约束限制：** 最多包含10个key，每个key下面的value最多10个，结构体不能缺失，key不能为空或者空字符串。Key不能重复，同一个key中values不能重复。
     * @return notTagsAny
     */
    public List<TagValuesReq> getNotTagsAny() {
        return notTagsAny;
    }

    public void setNotTagsAny(List<TagValuesReq> notTagsAny) {
        this.notTagsAny = notTagsAny;
    }

    public ListTagReq withLimit(Integer limit) {
        this.limit = limit;
        return this;
    }

    /**
     * **参数解释：** 分页查询时配置每页返回的资源个数。 **约束限制：** 如果action为count时，无此参数。 **取值范围：** 1~1000。 **默认取值：** 1000（action为filter时）。
     * @return limit
     */
    public Integer getLimit() {
        return limit;
    }

    public void setLimit(Integer limit) {
        this.limit = limit;
    }

    public ListTagReq withOffset(Integer offset) {
        this.offset = offset;
        return this;
    }

    /**
     * **参数解释：** 分页查询起始偏移量，表示从偏移量的下一个资源开始查询。 **约束限制：** - 查询第一页数据时，不需要传入此参数。 - 查询后续页码数据时，将查询前一页数据时响应体中的值带入此参数。 - 如果action为filter时，默认为0，必须为数字，不能为负数。如果action为count时，无此参数。  **取值范围：** 0~2147483647。 **默认取值：** 0
     * @return offset
     */
    public Integer getOffset() {
        return offset;
    }

    public void setOffset(Integer offset) {
        this.offset = offset;
    }

    public ListTagReq withAction(String action) {
        this.action = action;
        return this;
    }

    /**
     * **参数解释：** 操作标识（区分大小写）。 **约束限制：** 不涉及。 **取值范围：** - filter：分页过滤查询 - count：查询总条数  **默认取值：** 不涉及。
     * @return action
     */
    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public ListTagReq withMatches(List<Match> matches) {
        this.matches = matches;
        return this;
    }

    public ListTagReq addMatchesItem(Match matchesItem) {
        if (this.matches == null) {
            this.matches = new ArrayList<>();
        }
        this.matches.add(matchesItem);
        return this;
    }

    public ListTagReq withMatches(Consumer<List<Match>> matchesSetter) {
        if (this.matches == null) {
            this.matches = new ArrayList<>();
        }
        matchesSetter.accept(this.matches);
        return this;
    }

    /**
     * **参数解释：** 搜索字段。key为要匹配的字段，value为匹配的值。 该字段为数组，每个元素包含待匹配的字段名及匹配值。 **约束限制：** 如果value为空字符串则精确匹配，否则模糊匹配。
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
        ListTagReq that = (ListTagReq) obj;
        return Objects.equals(this.tags, that.tags) && Objects.equals(this.tagsAny, that.tagsAny)
            && Objects.equals(this.notTags, that.notTags) && Objects.equals(this.notTagsAny, that.notTagsAny)
            && Objects.equals(this.limit, that.limit) && Objects.equals(this.offset, that.offset)
            && Objects.equals(this.action, that.action) && Objects.equals(this.matches, that.matches);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tags, tagsAny, notTags, notTagsAny, limit, offset, action, matches);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListTagReq {\n");
        sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
        sb.append("    tagsAny: ").append(toIndentedString(tagsAny)).append("\n");
        sb.append("    notTags: ").append(toIndentedString(notTags)).append("\n");
        sb.append("    notTagsAny: ").append(toIndentedString(notTagsAny)).append("\n");
        sb.append("    limit: ").append(toIndentedString(limit)).append("\n");
        sb.append("    offset: ").append(toIndentedString(offset)).append("\n");
        sb.append("    action: ").append(toIndentedString(action)).append("\n");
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
