package com.huaweicloud.sdk.ces.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 修改资源分组与告警模板关联关系请求体
 */
public class UpdateResourceGroupTemplateRelationsRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "template_ids")

    private List<String> templateIds = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "inherit_notification")

    private InheritNotification inheritNotification;

    public UpdateResourceGroupTemplateRelationsRequestBody withTemplateIds(List<String> templateIds) {
        this.templateIds = templateIds;
        return this;
    }

    public UpdateResourceGroupTemplateRelationsRequestBody addTemplateIdsItem(String templateIdsItem) {
        if (this.templateIds == null) {
            this.templateIds = new ArrayList<>();
        }
        this.templateIds.add(templateIdsItem);
        return this;
    }

    public UpdateResourceGroupTemplateRelationsRequestBody withTemplateIds(Consumer<List<String>> templateIdsSetter) {
        if (this.templateIds == null) {
            this.templateIds = new ArrayList<>();
        }
        templateIdsSetter.accept(this.templateIds);
        return this;
    }

    /**
     * **参数解释**： 告警模板ID列表。 **约束限制**： 告警模板ID不超过100个。 > 当告警模板ID列表为空或不传时，会解除资源分组关联的全部告警模板。 
     * @return templateIds
     */
    public List<String> getTemplateIds() {
        return templateIds;
    }

    public void setTemplateIds(List<String> templateIds) {
        this.templateIds = templateIds;
    }

    public UpdateResourceGroupTemplateRelationsRequestBody withInheritNotification(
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
        UpdateResourceGroupTemplateRelationsRequestBody that = (UpdateResourceGroupTemplateRelationsRequestBody) obj;
        return Objects.equals(this.templateIds, that.templateIds)
            && Objects.equals(this.inheritNotification, that.inheritNotification);
    }

    @Override
    public int hashCode() {
        return Objects.hash(templateIds, inheritNotification);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UpdateResourceGroupTemplateRelationsRequestBody {\n");
        sb.append("    templateIds: ").append(toIndentedString(templateIds)).append("\n");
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
