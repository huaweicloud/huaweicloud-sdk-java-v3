package com.huaweicloud.sdk.dns.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * Request Object
 */
public class DisassociateResolverQueryLogConfigRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "id")

    private String id;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "body")

    private AssociateResolverQueryLogConfigRequestBody body;

    public DisassociateResolverQueryLogConfigRequest withId(String id) {
        this.id = id;
        return this;
    }

    /**
     * **参数解释：** 访问日志ID，用于指定要操作的解析器访问日志配置，可用于查询配置详情、更新或删除配置、关联或取消关联VPC等操作。 获取方式：通过查询解析器访问日志配置列表接口获取。 **约束限制：** 不涉及。 **取值范围：** 不涉及。 **默认取值：** 不涉及。
     * @return id
     */
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public DisassociateResolverQueryLogConfigRequest withBody(AssociateResolverQueryLogConfigRequestBody body) {
        this.body = body;
        return this;
    }

    public DisassociateResolverQueryLogConfigRequest withBody(
        Consumer<AssociateResolverQueryLogConfigRequestBody> bodySetter) {
        if (this.body == null) {
            this.body = new AssociateResolverQueryLogConfigRequestBody();
            bodySetter.accept(this.body);
        }

        return this;
    }

    /**
     * Get body
     * @return body
     */
    public AssociateResolverQueryLogConfigRequestBody getBody() {
        return body;
    }

    public void setBody(AssociateResolverQueryLogConfigRequestBody body) {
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
        DisassociateResolverQueryLogConfigRequest that = (DisassociateResolverQueryLogConfigRequest) obj;
        return Objects.equals(this.id, that.id) && Objects.equals(this.body, that.body);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, body);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class DisassociateResolverQueryLogConfigRequest {\n");
        sb.append("    id: ").append(toIndentedString(id)).append("\n");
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
