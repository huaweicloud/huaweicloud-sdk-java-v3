package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.huaweicloud.sdk.core.SdkResponse;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Response Object
 */
public class ListHypernodeTypesResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hypernode_types")

    private List<HypernodeType> hypernodeTypes = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "page_info")

    private PageInfo pageInfo;

    public ListHypernodeTypesResponse withHypernodeTypes(List<HypernodeType> hypernodeTypes) {
        this.hypernodeTypes = hypernodeTypes;
        return this;
    }

    public ListHypernodeTypesResponse addHypernodeTypesItem(HypernodeType hypernodeTypesItem) {
        if (this.hypernodeTypes == null) {
            this.hypernodeTypes = new ArrayList<>();
        }
        this.hypernodeTypes.add(hypernodeTypesItem);
        return this;
    }

    public ListHypernodeTypesResponse withHypernodeTypes(Consumer<List<HypernodeType>> hypernodeTypesSetter) {
        if (this.hypernodeTypes == null) {
            this.hypernodeTypes = new ArrayList<>();
        }
        hypernodeTypesSetter.accept(this.hypernodeTypes);
        return this;
    }

    /**
     * **参数解释**: 当前用户可见的超节点规格列表，列表元素为超节点规格对象。 **取值范围**: 不涉及。 
     * @return hypernodeTypes
     */
    public List<HypernodeType> getHypernodeTypes() {
        return hypernodeTypes;
    }

    public void setHypernodeTypes(List<HypernodeType> hypernodeTypes) {
        this.hypernodeTypes = hypernodeTypes;
    }

    public ListHypernodeTypesResponse withPageInfo(PageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }

    public ListHypernodeTypesResponse withPageInfo(Consumer<PageInfo> pageInfoSetter) {
        if (this.pageInfo == null) {
            this.pageInfo = new PageInfo();
            pageInfoSetter.accept(this.pageInfo);
        }

        return this;
    }

    /**
     * Get pageInfo
     * @return pageInfo
     */
    public PageInfo getPageInfo() {
        return pageInfo;
    }

    public void setPageInfo(PageInfo pageInfo) {
        this.pageInfo = pageInfo;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListHypernodeTypesResponse that = (ListHypernodeTypesResponse) obj;
        return Objects.equals(this.hypernodeTypes, that.hypernodeTypes) && Objects.equals(this.pageInfo, that.pageInfo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hypernodeTypes, pageInfo);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListHypernodeTypesResponse {\n");
        sb.append("    hypernodeTypes: ").append(toIndentedString(hypernodeTypes)).append("\n");
        sb.append("    pageInfo: ").append(toIndentedString(pageInfo)).append("\n");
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
