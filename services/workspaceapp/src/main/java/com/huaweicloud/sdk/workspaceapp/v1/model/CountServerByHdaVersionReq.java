package com.huaweicloud.sdk.workspaceapp.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 按HDA版本统计云应用数量请求。
 */
public class CountServerByHdaVersionReq {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "agent_version_filters")

    private List<HdaVersionFilter> agentVersionFilters = null;

    public CountServerByHdaVersionReq withAgentVersionFilters(List<HdaVersionFilter> agentVersionFilters) {
        this.agentVersionFilters = agentVersionFilters;
        return this;
    }

    public CountServerByHdaVersionReq addAgentVersionFiltersItem(HdaVersionFilter agentVersionFiltersItem) {
        if (this.agentVersionFilters == null) {
            this.agentVersionFilters = new ArrayList<>();
        }
        this.agentVersionFilters.add(agentVersionFiltersItem);
        return this;
    }

    public CountServerByHdaVersionReq withAgentVersionFilters(
        Consumer<List<HdaVersionFilter>> agentVersionFiltersSetter) {
        if (this.agentVersionFilters == null) {
            this.agentVersionFilters = new ArrayList<>();
        }
        agentVersionFiltersSetter.accept(this.agentVersionFilters);
        return this;
    }

    /**
     * HDA版本过滤条件列表。
     * @return agentVersionFilters
     */
    public List<HdaVersionFilter> getAgentVersionFilters() {
        return agentVersionFilters;
    }

    public void setAgentVersionFilters(List<HdaVersionFilter> agentVersionFilters) {
        this.agentVersionFilters = agentVersionFilters;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CountServerByHdaVersionReq that = (CountServerByHdaVersionReq) obj;
        return Objects.equals(this.agentVersionFilters, that.agentVersionFilters);
    }

    @Override
    public int hashCode() {
        return Objects.hash(agentVersionFilters);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CountServerByHdaVersionReq {\n");
        sb.append("    agentVersionFilters: ").append(toIndentedString(agentVersionFilters)).append("\n");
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
