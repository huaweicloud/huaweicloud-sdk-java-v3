package com.huaweicloud.sdk.cc.v3.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * CloudConnectionSupportListCapabilityValue
 */
public class CloudConnectionSupportListCapabilityValue {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "support_list")

    private List<String> supportList = null;

    public CloudConnectionSupportListCapabilityValue withSupportList(List<String> supportList) {
        this.supportList = supportList;
        return this;
    }

    public CloudConnectionSupportListCapabilityValue addSupportListItem(String supportListItem) {
        if (this.supportList == null) {
            this.supportList = new ArrayList<>();
        }
        this.supportList.add(supportListItem);
        return this;
    }

    public CloudConnectionSupportListCapabilityValue withSupportList(Consumer<List<String>> supportListSetter) {
        if (this.supportList == null) {
            this.supportList = new ArrayList<>();
        }
        supportListSetter.accept(this.supportList);
        return this;
    }

    /**
     * 租户支持的列表。
     * @return supportList
     */
    public List<String> getSupportList() {
        return supportList;
    }

    public void setSupportList(List<String> supportList) {
        this.supportList = supportList;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CloudConnectionSupportListCapabilityValue that = (CloudConnectionSupportListCapabilityValue) obj;
        return Objects.equals(this.supportList, that.supportList);
    }

    @Override
    public int hashCode() {
        return Objects.hash(supportList);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CloudConnectionSupportListCapabilityValue {\n");
        sb.append("    supportList: ").append(toIndentedString(supportList)).append("\n");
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
