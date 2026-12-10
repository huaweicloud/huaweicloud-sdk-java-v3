package com.huaweicloud.sdk.workspace.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 查询客户端版本用户统计请求。
 */
public class ListClientVersionStatisticsReq {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "client_version_filters")

    private List<ClientVersionOsType> clientVersionFilters = null;

    public ListClientVersionStatisticsReq withClientVersionFilters(List<ClientVersionOsType> clientVersionFilters) {
        this.clientVersionFilters = clientVersionFilters;
        return this;
    }

    public ListClientVersionStatisticsReq addClientVersionFiltersItem(ClientVersionOsType clientVersionFiltersItem) {
        if (this.clientVersionFilters == null) {
            this.clientVersionFilters = new ArrayList<>();
        }
        this.clientVersionFilters.add(clientVersionFiltersItem);
        return this;
    }

    public ListClientVersionStatisticsReq withClientVersionFilters(
        Consumer<List<ClientVersionOsType>> clientVersionFiltersSetter) {
        if (this.clientVersionFilters == null) {
            this.clientVersionFilters = new ArrayList<>();
        }
        clientVersionFiltersSetter.accept(this.clientVersionFilters);
        return this;
    }

    /**
     * 客户端版本号与操作系统类型组合列表。
     * @return clientVersionFilters
     */
    public List<ClientVersionOsType> getClientVersionFilters() {
        return clientVersionFilters;
    }

    public void setClientVersionFilters(List<ClientVersionOsType> clientVersionFilters) {
        this.clientVersionFilters = clientVersionFilters;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListClientVersionStatisticsReq that = (ListClientVersionStatisticsReq) obj;
        return Objects.equals(this.clientVersionFilters, that.clientVersionFilters);
    }

    @Override
    public int hashCode() {
        return Objects.hash(clientVersionFilters);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListClientVersionStatisticsReq {\n");
        sb.append("    clientVersionFilters: ").append(toIndentedString(clientVersionFilters)).append("\n");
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
