package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.UUID;
import java.util.function.Consumer;

/**
 * Request Object
 */
public class BatchCreateCoreBrowserProfileTagsRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "profile_id")

    private UUID profileId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "body")

    private BatchCreateCoreBrowserProfileTagsRequestBody body;

    public BatchCreateCoreBrowserProfileTagsRequest withProfileId(UUID profileId) {
        this.profileId = profileId;
        return this;
    }

    /**
     * **参数解释：** 浏览器配置ID，可通过查询浏览器配置列表接口获取。 **约束限制：** 必须为有效的UUID格式。 **取值范围：** 符合UUID正则^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$的36位字符串。 **默认取值：** 不涉及。
     * @return profileId
     */
    public UUID getProfileId() {
        return profileId;
    }

    public void setProfileId(UUID profileId) {
        this.profileId = profileId;
    }

    public BatchCreateCoreBrowserProfileTagsRequest withBody(BatchCreateCoreBrowserProfileTagsRequestBody body) {
        this.body = body;
        return this;
    }

    public BatchCreateCoreBrowserProfileTagsRequest withBody(
        Consumer<BatchCreateCoreBrowserProfileTagsRequestBody> bodySetter) {
        if (this.body == null) {
            this.body = new BatchCreateCoreBrowserProfileTagsRequestBody();
            bodySetter.accept(this.body);
        }

        return this;
    }

    /**
     * Get body
     * @return body
     */
    public BatchCreateCoreBrowserProfileTagsRequestBody getBody() {
        return body;
    }

    public void setBody(BatchCreateCoreBrowserProfileTagsRequestBody body) {
        this.body = body;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BatchCreateCoreBrowserProfileTagsRequest that = (BatchCreateCoreBrowserProfileTagsRequest) obj;
        return Objects.equals(this.profileId, that.profileId) && Objects.equals(this.body, that.body);
    }

    @Override
    public int hashCode() {
        return Objects.hash(profileId, body);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class BatchCreateCoreBrowserProfileTagsRequest {\n");
        sb.append("    profileId: ").append(toIndentedString(profileId)).append("\n");
        sb.append("    body: ").append(toIndentedString(body)).append("\n");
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
