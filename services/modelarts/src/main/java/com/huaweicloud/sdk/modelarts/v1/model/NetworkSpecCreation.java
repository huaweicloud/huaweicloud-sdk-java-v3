package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 创建网络的期望信息。
 */
public class NetworkSpecCreation {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "ipv6enable")

    private Boolean ipv6enable;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cidr")

    private String cidr;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "extendCidrs")

    private List<String> extendCidrs = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "subnets")

    private List<Subnet> subnets = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "expressGateway")

    private ExpressGateway expressGateway;

    public NetworkSpecCreation withIpv6enable(Boolean ipv6enable) {
        this.ipv6enable = ipv6enable;
        return this;
    }

    /**
     * **参数解释**：是否启用ipv6，一旦开启，将不能关闭。 **约束限制**：不涉及。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return ipv6enable
     */
    public Boolean getIpv6enable() {
        return ipv6enable;
    }

    public void setIpv6enable(Boolean ipv6enable) {
        this.ipv6enable = ipv6enable;
    }

    public NetworkSpecCreation withCidr(String cidr) {
        this.cidr = cidr;
        return this;
    }

    /**
     * **参数解释**：网络的cidr。 **约束限制**：1 - 64字符，字母、数字和中划线。 **取值范围**：   - 172.16.0.0/12~24   - 192.168.0.0/16~24。 **默认取值**：不涉及。
     * @return cidr
     */
    public String getCidr() {
        return cidr;
    }

    public void setCidr(String cidr) {
        this.cidr = cidr;
    }

    public NetworkSpecCreation withExtendCidrs(List<String> extendCidrs) {
        this.extendCidrs = extendCidrs;
        return this;
    }

    public NetworkSpecCreation addExtendCidrsItem(String extendCidrsItem) {
        if (this.extendCidrs == null) {
            this.extendCidrs = new ArrayList<>();
        }
        this.extendCidrs.add(extendCidrsItem);
        return this;
    }

    public NetworkSpecCreation withExtendCidrs(Consumer<List<String>> extendCidrsSetter) {
        if (this.extendCidrs == null) {
            this.extendCidrs = new ArrayList<>();
        }
        extendCidrsSetter.accept(this.extendCidrs);
        return this;
    }

    /**
     * **参数解释**：扩展网段列表，主网段IP不足时可添加扩展网段扩充MA网段。 **约束限制**：最多5个；仅支持IPv4；掩码范围为3~28；不能与主网段、预留网段及其他扩展网段重叠。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return extendCidrs
     */
    public List<String> getExtendCidrs() {
        return extendCidrs;
    }

    public void setExtendCidrs(List<String> extendCidrs) {
        this.extendCidrs = extendCidrs;
    }

    public NetworkSpecCreation withSubnets(List<Subnet> subnets) {
        this.subnets = subnets;
        return this;
    }

    public NetworkSpecCreation addSubnetsItem(Subnet subnetsItem) {
        if (this.subnets == null) {
            this.subnets = new ArrayList<>();
        }
        this.subnets.add(subnetsItem);
        return this;
    }

    public NetworkSpecCreation withSubnets(Consumer<List<Subnet>> subnetsSetter) {
        if (this.subnets == null) {
            this.subnets = new ArrayList<>();
        }
        subnetsSetter.accept(this.subnets);
        return this;
    }

    /**
     * **参数解释**：子网列表。创建时若未指定，系统默认以网络的cidr生成名为default-subnet的子网。 **约束限制**：子网名称不能重复；每个子网的cidr必须包含在网络cidr或某个扩展网段内，且子网间cidr不能重叠；至少包含一个普通子网。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return subnets
     */
    public List<Subnet> getSubnets() {
        return subnets;
    }

    public void setSubnets(List<Subnet> subnets) {
        this.subnets = subnets;
    }

    public NetworkSpecCreation withExpressGateway(ExpressGateway expressGateway) {
        this.expressGateway = expressGateway;
        return this;
    }

    public NetworkSpecCreation withExpressGateway(Consumer<ExpressGateway> expressGatewaySetter) {
        if (this.expressGateway == null) {
            this.expressGateway = new ExpressGateway();
            expressGatewaySetter.accept(this.expressGateway);
        }

        return this;
    }

    /**
     * Get expressGateway
     * @return expressGateway
     */
    public ExpressGateway getExpressGateway() {
        return expressGateway;
    }

    public void setExpressGateway(ExpressGateway expressGateway) {
        this.expressGateway = expressGateway;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NetworkSpecCreation that = (NetworkSpecCreation) obj;
        return Objects.equals(this.ipv6enable, that.ipv6enable) && Objects.equals(this.cidr, that.cidr)
            && Objects.equals(this.extendCidrs, that.extendCidrs) && Objects.equals(this.subnets, that.subnets)
            && Objects.equals(this.expressGateway, that.expressGateway);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ipv6enable, cidr, extendCidrs, subnets, expressGateway);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class NetworkSpecCreation {\n");
        sb.append("    ipv6enable: ").append(toIndentedString(ipv6enable)).append("\n");
        sb.append("    cidr: ").append(toIndentedString(cidr)).append("\n");
        sb.append("    extendCidrs: ").append(toIndentedString(extendCidrs)).append("\n");
        sb.append("    subnets: ").append(toIndentedString(subnets)).append("\n");
        sb.append("    expressGateway: ").append(toIndentedString(expressGateway)).append("\n");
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
