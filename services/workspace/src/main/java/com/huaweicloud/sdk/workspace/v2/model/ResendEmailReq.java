package com.huaweicloud.sdk.workspace.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * ResendEmailReq
 */
public class ResendEmailReq {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "template_id")

    private String templateId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "phone_template_id")

    private String phoneTemplateId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "site_ids")

    private List<String> siteIds = null;

    public ResendEmailReq withTemplateId(String templateId) {
        this.templateId = templateId;
        return this;
    }

    /**
     * 邮件模板ID。
     * @return templateId
     */
    public String getTemplateId() {
        return templateId;
    }

    public void setTemplateId(String templateId) {
        this.templateId = templateId;
    }

    public ResendEmailReq withPhoneTemplateId(String phoneTemplateId) {
        this.phoneTemplateId = phoneTemplateId;
        return this;
    }

    /**
     * 短信模板ID。
     * @return phoneTemplateId
     */
    public String getPhoneTemplateId() {
        return phoneTemplateId;
    }

    public void setPhoneTemplateId(String phoneTemplateId) {
        this.phoneTemplateId = phoneTemplateId;
    }

    public ResendEmailReq withSiteIds(List<String> siteIds) {
        this.siteIds = siteIds;
        return this;
    }

    public ResendEmailReq addSiteIdsItem(String siteIdsItem) {
        if (this.siteIds == null) {
            this.siteIds = new ArrayList<>();
        }
        this.siteIds.add(siteIdsItem);
        return this;
    }

    public ResendEmailReq withSiteIds(Consumer<List<String>> siteIdsSetter) {
        if (this.siteIds == null) {
            this.siteIds = new ArrayList<>();
        }
        siteIdsSetter.accept(this.siteIds);
        return this;
    }

    /**
     * 站点ID列表，用于多站点场景指定接入地址。不传时默认取第一个站点。
     * @return siteIds
     */
    public List<String> getSiteIds() {
        return siteIds;
    }

    public void setSiteIds(List<String> siteIds) {
        this.siteIds = siteIds;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ResendEmailReq that = (ResendEmailReq) obj;
        return Objects.equals(this.templateId, that.templateId)
            && Objects.equals(this.phoneTemplateId, that.phoneTemplateId) && Objects.equals(this.siteIds, that.siteIds);
    }

    @Override
    public int hashCode() {
        return Objects.hash(templateId, phoneTemplateId, siteIds);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ResendEmailReq {\n");
        sb.append("    templateId: ").append(toIndentedString(templateId)).append("\n");
        sb.append("    phoneTemplateId: ").append(toIndentedString(phoneTemplateId)).append("\n");
        sb.append("    siteIds: ").append(toIndentedString(siteIds)).append("\n");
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
