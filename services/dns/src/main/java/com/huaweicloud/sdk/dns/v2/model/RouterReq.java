package com.huaweicloud.sdk.dns.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * **参数解释：** 关联VPC（Router）请求，包含关联VPC的ID及所在region。 **约束限制：** 不涉及。
 */
public class RouterReq {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "router_id")

    private String routerId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "router_region")

    private String routerRegion;

    public RouterReq withRouterId(String routerId) {
        this.routerId = routerId;
        return this;
    }

    /**
     * **参数解释：** 关联VPC的ID。 获取方式：通过查询虚拟私有云VPC列表接口获取。 **约束限制：** 不涉及。 **取值范围：** 不涉及。 **默认取值：** 不涉及。
     * @return routerId
     */
    public String getRouterId() {
        return routerId;
    }

    public void setRouterId(String routerId) {
        this.routerId = routerId;
    }

    public RouterReq withRouterRegion(String routerRegion) {
        this.routerRegion = routerRegion;
        return this;
    }

    /**
     * **参数解释：** 关联VPC所在的region。 获取方式：通过查询区域列表接口获取。 **约束限制：** 不涉及。 **取值范围：** 不涉及。 **默认取值：** 不涉及。
     * @return routerRegion
     */
    public String getRouterRegion() {
        return routerRegion;
    }

    public void setRouterRegion(String routerRegion) {
        this.routerRegion = routerRegion;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RouterReq that = (RouterReq) obj;
        return Objects.equals(this.routerId, that.routerId) && Objects.equals(this.routerRegion, that.routerRegion);
    }

    @Override
    public int hashCode() {
        return Objects.hash(routerId, routerRegion);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class RouterReq {\n");
        sb.append("    routerId: ").append(toIndentedString(routerId)).append("\n");
        sb.append("    routerRegion: ").append(toIndentedString(routerRegion)).append("\n");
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
