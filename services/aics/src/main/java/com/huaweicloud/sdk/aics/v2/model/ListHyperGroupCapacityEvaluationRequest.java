package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Request Object
 */
public class ListHyperGroupCapacityEvaluationRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "marker")

    private String marker;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "limit")

    private Integer limit;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hypernode_types")

    private List<String> hypernodeTypes = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hyper_group_id")

    private String hyperGroupId;

    public ListHyperGroupCapacityEvaluationRequest withMarker(String marker) {
        this.marker = marker;
        return this;
    }

    /**
     * **参数解释**: 分页标记，本次请求获取该标记后的资源，base64编码。 **约束限制**: 不涉及。 **取值范围**: 不涉及。 **默认取值**: 不涉及。 
     * @return marker
     */
    public String getMarker() {
        return marker;
    }

    public void setMarker(String marker) {
        this.marker = marker;
    }

    public ListHyperGroupCapacityEvaluationRequest withLimit(Integer limit) {
        this.limit = limit;
        return this;
    }

    /**
     * **参数解释**: 分页查询单页记录数量。 **约束限制**: 不涉及。 **取值范围**: 1-10。 **默认取值**: 10。 
     * minimum: 1
     * maximum: 10
     * @return limit
     */
    public Integer getLimit() {
        return limit;
    }

    public void setLimit(Integer limit) {
        this.limit = limit;
    }

    public ListHyperGroupCapacityEvaluationRequest withHypernodeTypes(List<String> hypernodeTypes) {
        this.hypernodeTypes = hypernodeTypes;
        return this;
    }

    public ListHyperGroupCapacityEvaluationRequest addHypernodeTypesItem(String hypernodeTypesItem) {
        if (this.hypernodeTypes == null) {
            this.hypernodeTypes = new ArrayList<>();
        }
        this.hypernodeTypes.add(hypernodeTypesItem);
        return this;
    }

    public ListHyperGroupCapacityEvaluationRequest withHypernodeTypes(Consumer<List<String>> hypernodeTypesSetter) {
        if (this.hypernodeTypes == null) {
            this.hypernodeTypes = new ArrayList<>();
        }
        hypernodeTypesSetter.accept(this.hypernodeTypes);
        return this;
    }

    /**
     * **参数解释**: 超节点规格列表，用于筛选指定规格的可售情况。可从查询超节点类型列表接口获取。 **约束限制**: 最多10个规格。 **取值范围**: 长度1-64，只能由英文字母、数字及\"_\"、\"-\"、\".\"组成。 **默认取值**: 不涉及。 
     * @return hypernodeTypes
     */
    public List<String> getHypernodeTypes() {
        return hypernodeTypes;
    }

    public void setHypernodeTypes(List<String> hypernodeTypes) {
        this.hypernodeTypes = hypernodeTypes;
    }

    public ListHyperGroupCapacityEvaluationRequest withHyperGroupId(String hyperGroupId) {
        this.hyperGroupId = hyperGroupId;
        return this;
    }

    /**
     * **参数解释**: 超节点组ID，用于筛选指定超节点组的可售情况。可从查询超节点组列表接口获取。 **约束限制**: 不涉及。 **取值范围**: UUID格式，[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}。 **默认取值**: 不涉及。 
     * @return hyperGroupId
     */
    public String getHyperGroupId() {
        return hyperGroupId;
    }

    public void setHyperGroupId(String hyperGroupId) {
        this.hyperGroupId = hyperGroupId;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListHyperGroupCapacityEvaluationRequest that = (ListHyperGroupCapacityEvaluationRequest) obj;
        return Objects.equals(this.marker, that.marker) && Objects.equals(this.limit, that.limit)
            && Objects.equals(this.hypernodeTypes, that.hypernodeTypes)
            && Objects.equals(this.hyperGroupId, that.hyperGroupId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(marker, limit, hypernodeTypes, hyperGroupId);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListHyperGroupCapacityEvaluationRequest {\n");
        sb.append("    marker: ").append(toIndentedString(marker)).append("\n");
        sb.append("    limit: ").append(toIndentedString(limit)).append("\n");
        sb.append("    hypernodeTypes: ").append(toIndentedString(hypernodeTypes)).append("\n");
        sb.append("    hyperGroupId: ").append(toIndentedString(hyperGroupId)).append("\n");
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
