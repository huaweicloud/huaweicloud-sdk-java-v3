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
public class ListSoftwareResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "page_info")

    private PageInfo pageInfo;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "software")

    private List<Software> software = null;

    public ListSoftwareResponse withPageInfo(PageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }

    public ListSoftwareResponse withPageInfo(Consumer<PageInfo> pageInfoSetter) {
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

    public ListSoftwareResponse withSoftware(List<Software> software) {
        this.software = software;
        return this;
    }

    public ListSoftwareResponse addSoftwareItem(Software softwareItem) {
        if (this.software == null) {
            this.software = new ArrayList<>();
        }
        this.software.add(softwareItem);
        return this;
    }

    public ListSoftwareResponse withSoftware(Consumer<List<Software>> softwareSetter) {
        if (this.software == null) {
            this.software = new ArrayList<>();
        }
        softwareSetter.accept(this.software);
        return this;
    }

    /**
     * **参数解释**: 软件列表。 **取值范围**: 不涉及。 
     * @return software
     */
    public List<Software> getSoftware() {
        return software;
    }

    public void setSoftware(List<Software> software) {
        this.software = software;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListSoftwareResponse that = (ListSoftwareResponse) obj;
        return Objects.equals(this.pageInfo, that.pageInfo) && Objects.equals(this.software, that.software);
    }

    @Override
    public int hashCode() {
        return Objects.hash(pageInfo, software);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListSoftwareResponse {\n");
        sb.append("    pageInfo: ").append(toIndentedString(pageInfo)).append("\n");
        sb.append("    software: ").append(toIndentedString(software)).append("\n");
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
