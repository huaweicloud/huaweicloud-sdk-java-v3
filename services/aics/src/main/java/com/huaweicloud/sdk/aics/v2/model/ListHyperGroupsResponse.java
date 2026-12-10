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
public class ListHyperGroupsResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "page_info")

    private PageInfo pageInfo;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hyper_groups")

    private List<HyperGroup> hyperGroups = null;

    public ListHyperGroupsResponse withPageInfo(PageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }

    public ListHyperGroupsResponse withPageInfo(Consumer<PageInfo> pageInfoSetter) {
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

    public ListHyperGroupsResponse withHyperGroups(List<HyperGroup> hyperGroups) {
        this.hyperGroups = hyperGroups;
        return this;
    }

    public ListHyperGroupsResponse addHyperGroupsItem(HyperGroup hyperGroupsItem) {
        if (this.hyperGroups == null) {
            this.hyperGroups = new ArrayList<>();
        }
        this.hyperGroups.add(hyperGroupsItem);
        return this;
    }

    public ListHyperGroupsResponse withHyperGroups(Consumer<List<HyperGroup>> hyperGroupsSetter) {
        if (this.hyperGroups == null) {
            this.hyperGroups = new ArrayList<>();
        }
        hyperGroupsSetter.accept(this.hyperGroups);
        return this;
    }

    /**
     * **参数解释**: 超节点组列表。 
     * @return hyperGroups
     */
    public List<HyperGroup> getHyperGroups() {
        return hyperGroups;
    }

    public void setHyperGroups(List<HyperGroup> hyperGroups) {
        this.hyperGroups = hyperGroups;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListHyperGroupsResponse that = (ListHyperGroupsResponse) obj;
        return Objects.equals(this.pageInfo, that.pageInfo) && Objects.equals(this.hyperGroups, that.hyperGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(pageInfo, hyperGroups);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListHyperGroupsResponse {\n");
        sb.append("    pageInfo: ").append(toIndentedString(pageInfo)).append("\n");
        sb.append("    hyperGroups: ").append(toIndentedString(hyperGroups)).append("\n");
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
