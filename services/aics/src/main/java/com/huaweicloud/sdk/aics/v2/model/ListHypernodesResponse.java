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
public class ListHypernodesResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hypernodes")

    private List<HypernodeResponseBody> hypernodes = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "page_info")

    private PageInfo pageInfo;

    public ListHypernodesResponse withHypernodes(List<HypernodeResponseBody> hypernodes) {
        this.hypernodes = hypernodes;
        return this;
    }

    public ListHypernodesResponse addHypernodesItem(HypernodeResponseBody hypernodesItem) {
        if (this.hypernodes == null) {
            this.hypernodes = new ArrayList<>();
        }
        this.hypernodes.add(hypernodesItem);
        return this;
    }

    public ListHypernodesResponse withHypernodes(Consumer<List<HypernodeResponseBody>> hypernodesSetter) {
        if (this.hypernodes == null) {
            this.hypernodes = new ArrayList<>();
        }
        hypernodesSetter.accept(this.hypernodes);
        return this;
    }

    /**
     * **参数解释**: 超节点列表。 **取值范围**: 不涉及。 
     * @return hypernodes
     */
    public List<HypernodeResponseBody> getHypernodes() {
        return hypernodes;
    }

    public void setHypernodes(List<HypernodeResponseBody> hypernodes) {
        this.hypernodes = hypernodes;
    }

    public ListHypernodesResponse withPageInfo(PageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }

    public ListHypernodesResponse withPageInfo(Consumer<PageInfo> pageInfoSetter) {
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
        ListHypernodesResponse that = (ListHypernodesResponse) obj;
        return Objects.equals(this.hypernodes, that.hypernodes) && Objects.equals(this.pageInfo, that.pageInfo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hypernodes, pageInfo);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListHypernodesResponse {\n");
        sb.append("    hypernodes: ").append(toIndentedString(hypernodes)).append("\n");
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
