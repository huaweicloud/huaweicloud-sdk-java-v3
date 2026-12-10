package com.huaweicloud.sdk.rds.v3.model;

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
public class ListAvailableManagementIpCidrResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "available_cidr_options")

    private List<String> availableCidrOptions = null;

    public ListAvailableManagementIpCidrResponse withAvailableCidrOptions(List<String> availableCidrOptions) {
        this.availableCidrOptions = availableCidrOptions;
        return this;
    }

    public ListAvailableManagementIpCidrResponse addAvailableCidrOptionsItem(String availableCidrOptionsItem) {
        if (this.availableCidrOptions == null) {
            this.availableCidrOptions = new ArrayList<>();
        }
        this.availableCidrOptions.add(availableCidrOptionsItem);
        return this;
    }

    public ListAvailableManagementIpCidrResponse withAvailableCidrOptions(
        Consumer<List<String>> availableCidrOptionsSetter) {
        if (this.availableCidrOptions == null) {
            this.availableCidrOptions = new ArrayList<>();
        }
        availableCidrOptionsSetter.accept(this.availableCidrOptions);
        return this;
    }

    /**
     * 可用管理IP网段列表。
     * @return availableCidrOptions
     */
    public List<String> getAvailableCidrOptions() {
        return availableCidrOptions;
    }

    public void setAvailableCidrOptions(List<String> availableCidrOptions) {
        this.availableCidrOptions = availableCidrOptions;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListAvailableManagementIpCidrResponse that = (ListAvailableManagementIpCidrResponse) obj;
        return Objects.equals(this.availableCidrOptions, that.availableCidrOptions);
    }

    @Override
    public int hashCode() {
        return Objects.hash(availableCidrOptions);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListAvailableManagementIpCidrResponse {\n");
        sb.append("    availableCidrOptions: ").append(toIndentedString(availableCidrOptions)).append("\n");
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
