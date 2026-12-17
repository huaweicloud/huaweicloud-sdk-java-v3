package com.huaweicloud.sdk.ces.v2.model;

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
public class ListTemplateResourceGroupRelationsResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "resource_groups")

    private List<AssociateResourceGroupResp> resourceGroups = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "count")

    private Integer count;

    public ListTemplateResourceGroupRelationsResponse withResourceGroups(
        List<AssociateResourceGroupResp> resourceGroups) {
        this.resourceGroups = resourceGroups;
        return this;
    }

    public ListTemplateResourceGroupRelationsResponse addResourceGroupsItem(
        AssociateResourceGroupResp resourceGroupsItem) {
        if (this.resourceGroups == null) {
            this.resourceGroups = new ArrayList<>();
        }
        this.resourceGroups.add(resourceGroupsItem);
        return this;
    }

    public ListTemplateResourceGroupRelationsResponse withResourceGroups(
        Consumer<List<AssociateResourceGroupResp>> resourceGroupsSetter) {
        if (this.resourceGroups == null) {
            this.resourceGroups = new ArrayList<>();
        }
        resourceGroupsSetter.accept(this.resourceGroups);
        return this;
    }

    /**
     * **参数解释**： 资源分组关联信息列表。 
     * @return resourceGroups
     */
    public List<AssociateResourceGroupResp> getResourceGroups() {
        return resourceGroups;
    }

    public void setResourceGroups(List<AssociateResourceGroupResp> resourceGroups) {
        this.resourceGroups = resourceGroups;
    }

    public ListTemplateResourceGroupRelationsResponse withCount(Integer count) {
        this.count = count;
        return this;
    }

    /**
     * 资源分组总数量
     * minimum: 0
     * maximum: 200
     * @return count
     */
    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListTemplateResourceGroupRelationsResponse that = (ListTemplateResourceGroupRelationsResponse) obj;
        return Objects.equals(this.resourceGroups, that.resourceGroups) && Objects.equals(this.count, that.count);
    }

    @Override
    public int hashCode() {
        return Objects.hash(resourceGroups, count);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListTemplateResourceGroupRelationsResponse {\n");
        sb.append("    resourceGroups: ").append(toIndentedString(resourceGroups)).append("\n");
        sb.append("    count: ").append(toIndentedString(count)).append("\n");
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
