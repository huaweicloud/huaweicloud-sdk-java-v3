package com.huaweicloud.sdk.ces.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 修改告警模板与资源分组关联关系请求体
 */
public class UpdateTemplateResourceGroupRelationsRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "resource_group_ids")

    private List<String> resourceGroupIds = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "inherit_notification")

    private InheritNotification inheritNotification;

    public UpdateTemplateResourceGroupRelationsRequestBody withResourceGroupIds(List<String> resourceGroupIds) {
        this.resourceGroupIds = resourceGroupIds;
        return this;
    }

    public UpdateTemplateResourceGroupRelationsRequestBody addResourceGroupIdsItem(String resourceGroupIdsItem) {
        if (this.resourceGroupIds == null) {
            this.resourceGroupIds = new ArrayList<>();
        }
        this.resourceGroupIds.add(resourceGroupIdsItem);
        return this;
    }

    public UpdateTemplateResourceGroupRelationsRequestBody withResourceGroupIds(
        Consumer<List<String>> resourceGroupIdsSetter) {
        if (this.resourceGroupIds == null) {
            this.resourceGroupIds = new ArrayList<>();
        }
        resourceGroupIdsSetter.accept(this.resourceGroupIds);
        return this;
    }

    /**
     * **参数解释**： 资源分组ID列表。 **约束限制**： 资源分组ID最少为1个，不超过100个。 
     * @return resourceGroupIds
     */
    public List<String> getResourceGroupIds() {
        return resourceGroupIds;
    }

    public void setResourceGroupIds(List<String> resourceGroupIds) {
        this.resourceGroupIds = resourceGroupIds;
    }

    public UpdateTemplateResourceGroupRelationsRequestBody withInheritNotification(
        InheritNotification inheritNotification) {
        this.inheritNotification = inheritNotification;
        return this;
    }

    /**
     * Get inheritNotification
     * @return inheritNotification
     */
    public InheritNotification getInheritNotification() {
        return inheritNotification;
    }

    public void setInheritNotification(InheritNotification inheritNotification) {
        this.inheritNotification = inheritNotification;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UpdateTemplateResourceGroupRelationsRequestBody that = (UpdateTemplateResourceGroupRelationsRequestBody) obj;
        return Objects.equals(this.resourceGroupIds, that.resourceGroupIds)
            && Objects.equals(this.inheritNotification, that.inheritNotification);
    }

    @Override
    public int hashCode() {
        return Objects.hash(resourceGroupIds, inheritNotification);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UpdateTemplateResourceGroupRelationsRequestBody {\n");
        sb.append("    resourceGroupIds: ").append(toIndentedString(resourceGroupIds)).append("\n");
        sb.append("    inheritNotification: ").append(toIndentedString(inheritNotification)).append("\n");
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
