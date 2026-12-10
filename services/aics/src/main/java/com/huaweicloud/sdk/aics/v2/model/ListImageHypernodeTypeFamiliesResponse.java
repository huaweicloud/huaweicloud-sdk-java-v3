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
public class ListImageHypernodeTypeFamiliesResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "page_info")

    private PageInfo pageInfo;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hypernode_type_families")

    private List<String> hypernodeTypeFamilies = null;

    public ListImageHypernodeTypeFamiliesResponse withPageInfo(PageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }

    public ListImageHypernodeTypeFamiliesResponse withPageInfo(Consumer<PageInfo> pageInfoSetter) {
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

    public ListImageHypernodeTypeFamiliesResponse withHypernodeTypeFamilies(List<String> hypernodeTypeFamilies) {
        this.hypernodeTypeFamilies = hypernodeTypeFamilies;
        return this;
    }

    public ListImageHypernodeTypeFamiliesResponse addHypernodeTypeFamiliesItem(String hypernodeTypeFamiliesItem) {
        if (this.hypernodeTypeFamilies == null) {
            this.hypernodeTypeFamilies = new ArrayList<>();
        }
        this.hypernodeTypeFamilies.add(hypernodeTypeFamiliesItem);
        return this;
    }

    public ListImageHypernodeTypeFamiliesResponse withHypernodeTypeFamilies(
        Consumer<List<String>> hypernodeTypeFamiliesSetter) {
        if (this.hypernodeTypeFamilies == null) {
            this.hypernodeTypeFamilies = new ArrayList<>();
        }
        hypernodeTypeFamiliesSetter.accept(this.hypernodeTypeFamilies);
        return this;
    }

    /**
     * **参数解释**: 镜像支持的超节点规格族列表。该参数用于描述镜像可运行的超节点规格族名称，影响镜像的适用范围。 **约束限制**: 不涉及。 **取值范围**: 列表长度取决于实际关联的规格族数量。 **默认取值**: 不涉及，以实际关联的数量为准。 
     * @return hypernodeTypeFamilies
     */
    public List<String> getHypernodeTypeFamilies() {
        return hypernodeTypeFamilies;
    }

    public void setHypernodeTypeFamilies(List<String> hypernodeTypeFamilies) {
        this.hypernodeTypeFamilies = hypernodeTypeFamilies;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListImageHypernodeTypeFamiliesResponse that = (ListImageHypernodeTypeFamiliesResponse) obj;
        return Objects.equals(this.pageInfo, that.pageInfo)
            && Objects.equals(this.hypernodeTypeFamilies, that.hypernodeTypeFamilies);
    }

    @Override
    public int hashCode() {
        return Objects.hash(pageInfo, hypernodeTypeFamilies);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListImageHypernodeTypeFamiliesResponse {\n");
        sb.append("    pageInfo: ").append(toIndentedString(pageInfo)).append("\n");
        sb.append("    hypernodeTypeFamilies: ").append(toIndentedString(hypernodeTypeFamilies)).append("\n");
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
