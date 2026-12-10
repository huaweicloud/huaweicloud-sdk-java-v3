package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * NodeNetworkInterfaceOption
 */
public class NodeNetworkInterfaceOption {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "ipv6_enable")

    private Boolean ipv6Enable;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "security_groups")

    private List<String> securityGroups = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "subnet_id")

    private String subnetId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "uboe_enable")

    private Boolean uboeEnable;

    public NodeNetworkInterfaceOption withIpv6Enable(Boolean ipv6Enable) {
        this.ipv6Enable = ipv6Enable;
        return this;
    }

    /**
     * **参数解释**: 是否开启IPv6。 **约束限制**: 不涉及。 **取值范围**:  - true: 开启IPv6。 - false: 不开启IPv6。  **默认取值**: false。 
     * @return ipv6Enable
     */
    public Boolean getIpv6Enable() {
        return ipv6Enable;
    }

    public void setIpv6Enable(Boolean ipv6Enable) {
        this.ipv6Enable = ipv6Enable;
    }

    public NodeNetworkInterfaceOption withSecurityGroups(List<String> securityGroups) {
        this.securityGroups = securityGroups;
        return this;
    }

    public NodeNetworkInterfaceOption addSecurityGroupsItem(String securityGroupsItem) {
        if (this.securityGroups == null) {
            this.securityGroups = new ArrayList<>();
        }
        this.securityGroups.add(securityGroupsItem);
        return this;
    }

    public NodeNetworkInterfaceOption withSecurityGroups(Consumer<List<String>> securityGroupsSetter) {
        if (this.securityGroups == null) {
            this.securityGroups = new ArrayList<>();
        }
        securityGroupsSetter.accept(this.securityGroups);
        return this;
    }

    /**
     * **参数解释**: 安全组ID列表。 **约束限制**: 不涉及。 **取值范围**: 安全组数量为0-20。可通过VPC安全组控制台获取。 **默认取值**: 不涉及。 
     * @return securityGroups
     */
    public List<String> getSecurityGroups() {
        return securityGroups;
    }

    public void setSecurityGroups(List<String> securityGroups) {
        this.securityGroups = securityGroups;
    }

    public NodeNetworkInterfaceOption withSubnetId(String subnetId) {
        this.subnetId = subnetId;
        return this;
    }

    /**
     * **参数解释**: 子网ID。 **约束限制**: 所有的subnet_id需要归属同一个VPC。 **取值范围**: UUID格式。可通过VPC子网控制台获取。 **默认取值**: 不涉及。 
     * @return subnetId
     */
    public String getSubnetId() {
        return subnetId;
    }

    public void setSubnetId(String subnetId) {
        this.subnetId = subnetId;
    }

    public NodeNetworkInterfaceOption withUboeEnable(Boolean uboeEnable) {
        this.uboeEnable = uboeEnable;
        return this;
    }

    /**
     * **参数解释**: 是否使能UBoE。如果为true，节点将创建并挂载UBoE高速port。 **约束限制**: 第一个interface（主网卡）无法使能UBoE。 **取值范围**:  - true: 使能UBoE。 - false: 不使能UBoE。  **默认取值**: false。 
     * @return uboeEnable
     */
    public Boolean getUboeEnable() {
        return uboeEnable;
    }

    public void setUboeEnable(Boolean uboeEnable) {
        this.uboeEnable = uboeEnable;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NodeNetworkInterfaceOption that = (NodeNetworkInterfaceOption) obj;
        return Objects.equals(this.ipv6Enable, that.ipv6Enable)
            && Objects.equals(this.securityGroups, that.securityGroups) && Objects.equals(this.subnetId, that.subnetId)
            && Objects.equals(this.uboeEnable, that.uboeEnable);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ipv6Enable, securityGroups, subnetId, uboeEnable);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class NodeNetworkInterfaceOption {\n");
        sb.append("    ipv6Enable: ").append(toIndentedString(ipv6Enable)).append("\n");
        sb.append("    securityGroups: ").append(toIndentedString(securityGroups)).append("\n");
        sb.append("    subnetId: ").append(toIndentedString(subnetId)).append("\n");
        sb.append("    uboeEnable: ").append(toIndentedString(uboeEnable)).append("\n");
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
