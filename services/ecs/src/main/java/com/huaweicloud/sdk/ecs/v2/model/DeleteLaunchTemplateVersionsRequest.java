package com.huaweicloud.sdk.ecs.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * Request Object
 */
public class DeleteLaunchTemplateVersionsRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "template_version_id")

    private String templateVersionId;

    public DeleteLaunchTemplateVersionsRequest withTemplateVersionId(String templateVersionId) {
        this.templateVersionId = templateVersionId;
        return this;
    }

    /**
     * 模板版本ID。
     * @return templateVersionId
     */
    public String getTemplateVersionId() {
        return templateVersionId;
    }

    public void setTemplateVersionId(String templateVersionId) {
        this.templateVersionId = templateVersionId;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DeleteLaunchTemplateVersionsRequest that = (DeleteLaunchTemplateVersionsRequest) obj;
        return Objects.equals(this.templateVersionId, that.templateVersionId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(templateVersionId);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class DeleteLaunchTemplateVersionsRequest {\n");
        sb.append("    templateVersionId: ").append(toIndentedString(templateVersionId)).append("\n");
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
