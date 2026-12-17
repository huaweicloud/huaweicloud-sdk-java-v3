package com.huaweicloud.sdk.dns.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释：** 解关联Router请求，包含待解关联的VPC（Router）信息。 **约束限制：** 不涉及。
 */
public class DisassociaterouterRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "router")

    private RouterReq router;

    public DisassociaterouterRequestBody withRouter(RouterReq router) {
        this.router = router;
        return this;
    }

    public DisassociaterouterRequestBody withRouter(Consumer<RouterReq> routerSetter) {
        if (this.router == null) {
            this.router = new RouterReq();
            routerSetter.accept(this.router);
        }

        return this;
    }

    /**
     * Get router
     * @return router
     */
    public RouterReq getRouter() {
        return router;
    }

    public void setRouter(RouterReq router) {
        this.router = router;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DisassociaterouterRequestBody that = (DisassociaterouterRequestBody) obj;
        return Objects.equals(this.router, that.router);
    }

    @Override
    public int hashCode() {
        return Objects.hash(router);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class DisassociaterouterRequestBody {\n");
        sb.append("    router: ").append(toIndentedString(router)).append("\n");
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
