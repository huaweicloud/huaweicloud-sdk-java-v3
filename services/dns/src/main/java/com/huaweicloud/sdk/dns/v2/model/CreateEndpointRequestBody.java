package com.huaweicloud.sdk.dns.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释：** 创建终端节点请求，包含终端节点名称、方向、所在区域及IP地址等信息。 **约束限制：** 不涉及。
 */
public class CreateEndpointRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "name")

    private String name;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "direction")

    private String direction;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "region")

    private String region;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "ipaddresses")

    private List<IpaddressInfo> ipaddresses = null;

    public CreateEndpointRequestBody withName(String name) {
        this.name = name;
        return this;
    }

    /**
     * **参数解释：** 待创建的终端节点名称。 **约束限制：** 不涉及。 **取值范围：** 1-64个字符，支持数字、字母、中文、_（下划线）、-（中划线）、.（点）。 **默认取值：** 不涉及。
     * @return name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CreateEndpointRequestBody withDirection(String direction) {
        this.direction = direction;
        return this;
    }

    /**
     * **参数解释：** 终端节点方向。 **约束限制：** 不涉及。 **取值范围：** - inbound：表示入站终端节点。 - outbound：表示出站终端节点。  **默认取值：** 不涉及。
     * @return direction
     */
    public String getDirection() {
        return direction;
    }

    public void setDirection(String direction) {
        this.direction = direction;
    }

    public CreateEndpointRequestBody withRegion(String region) {
        this.region = region;
        return this;
    }

    /**
     * **参数解释：** 当前子网所在的region。 获取方式：通过查询区域列表接口或参见地区和终端节点获取。 **约束限制：** 不涉及。 **取值范围：** 不涉及。 **默认取值：** 不涉及。
     * @return region
     */
    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public CreateEndpointRequestBody withIpaddresses(List<IpaddressInfo> ipaddresses) {
        this.ipaddresses = ipaddresses;
        return this;
    }

    public CreateEndpointRequestBody addIpaddressesItem(IpaddressInfo ipaddressesItem) {
        if (this.ipaddresses == null) {
            this.ipaddresses = new ArrayList<>();
        }
        this.ipaddresses.add(ipaddressesItem);
        return this;
    }

    public CreateEndpointRequestBody withIpaddresses(Consumer<List<IpaddressInfo>> ipaddressesSetter) {
        if (this.ipaddresses == null) {
            this.ipaddresses = new ArrayList<>();
        }
        ipaddressesSetter.accept(this.ipaddresses);
        return this;
    }

    /**
     * **参数解释：** 终端节点的IP地址和子网信息。最少需要添加2个IP地址，最多可以添加6个IP地址。 该字段为数组，每个元素包含子网ID及IP地址。 **约束限制：** 不涉及。
     * @return ipaddresses
     */
    public List<IpaddressInfo> getIpaddresses() {
        return ipaddresses;
    }

    public void setIpaddresses(List<IpaddressInfo> ipaddresses) {
        this.ipaddresses = ipaddresses;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CreateEndpointRequestBody that = (CreateEndpointRequestBody) obj;
        return Objects.equals(this.name, that.name) && Objects.equals(this.direction, that.direction)
            && Objects.equals(this.region, that.region) && Objects.equals(this.ipaddresses, that.ipaddresses);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, direction, region, ipaddresses);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CreateEndpointRequestBody {\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    direction: ").append(toIndentedString(direction)).append("\n");
        sb.append("    region: ").append(toIndentedString(region)).append("\n");
        sb.append("    ipaddresses: ").append(toIndentedString(ipaddresses)).append("\n");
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
