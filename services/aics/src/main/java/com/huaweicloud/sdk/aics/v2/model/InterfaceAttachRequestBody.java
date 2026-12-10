package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释** : 绑定网卡请求体。 **约束限制** : 支持两种模式（互斥，只能选择其中一种模式）： - 模式一：传入port_id，挂载已有port - 模式二：传入subnet_id字段，其余port_name, security_groups, ip_address非必选参数，自动创建port并挂载 **取值范围** : 不涉及。 **默认取值** : 不涉及。 
 */
public class InterfaceAttachRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "port_id")

    private String portId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "port_name")

    private String portName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "subnet_id")

    private String subnetId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "ip_address")

    private String ipAddress;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "security_groups")

    private List<String> securityGroups = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "uboe_enable")

    private Boolean uboeEnable;

    public InterfaceAttachRequestBody withPortId(String portId) {
        this.portId = portId;
        return this;
    }

    /**
     * **参数解释** : 网卡ID（预先创建的port）。 **约束限制** : 与模式二互斥。 **取值范围** : UUID格式，[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}。 **默认取值** : 不涉及。 
     * @return portId
     */
    public String getPortId() {
        return portId;
    }

    public void setPortId(String portId) {
        this.portId = portId;
    }

    public InterfaceAttachRequestBody withPortName(String portName) {
        this.portName = portName;
        return this;
    }

    /**
     * **参数解释** : 网卡名称。 **约束限制** : 与模式一互斥。 **取值范围** : 长度1-64，只能由英文字母、数字及\"_\"、\"-\"、\".\"组成。 **默认取值** : 不涉及。 
     * @return portName
     */
    public String getPortName() {
        return portName;
    }

    public void setPortName(String portName) {
        this.portName = portName;
    }

    public InterfaceAttachRequestBody withSubnetId(String subnetId) {
        this.subnetId = subnetId;
        return this;
    }

    /**
     * **参数解释** : 子网ID，指定创建port所在的子网。 **约束限制** : 与模式一互斥。 **取值范围** : UUID格式，[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}。 **默认取值** : 不涉及。 
     * @return subnetId
     */
    public String getSubnetId() {
        return subnetId;
    }

    public void setSubnetId(String subnetId) {
        this.subnetId = subnetId;
    }

    public InterfaceAttachRequestBody withIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
        return this;
    }

    /**
     * **参数解释** : 指定的IP地址，不指定时由系统自动分配。 **约束限制** : 与模式一互斥。IPv4或IPv6地址；空串或不传时由系统自动分配，格式由服务端校验。 **取值范围** : 仅允许十六进制数字、冒号和点组成的IP字面量，长度不超过45。 **默认取值** : 不涉及。 
     * @return ipAddress
     */
    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public InterfaceAttachRequestBody withSecurityGroups(List<String> securityGroups) {
        this.securityGroups = securityGroups;
        return this;
    }

    public InterfaceAttachRequestBody addSecurityGroupsItem(String securityGroupsItem) {
        if (this.securityGroups == null) {
            this.securityGroups = new ArrayList<>();
        }
        this.securityGroups.add(securityGroupsItem);
        return this;
    }

    public InterfaceAttachRequestBody withSecurityGroups(Consumer<List<String>> securityGroupsSetter) {
        if (this.securityGroups == null) {
            this.securityGroups = new ArrayList<>();
        }
        securityGroupsSetter.accept(this.securityGroups);
        return this;
    }

    /**
     * **参数解释** : 安全组ID列表。 **约束限制** : 最多100个，与模式一互斥。 **取值范围** : 不涉及。 **默认取值** : 不涉及。 
     * @return securityGroups
     */
    public List<String> getSecurityGroups() {
        return securityGroups;
    }

    public void setSecurityGroups(List<String> securityGroups) {
        this.securityGroups = securityGroups;
    }

    public InterfaceAttachRequestBody withUboeEnable(Boolean uboeEnable) {
        this.uboeEnable = uboeEnable;
        return this;
    }

    /**
     * **参数解释** : 是否启用UBoE。 **约束限制** : 与port_id互斥。 **取值范围** :  - true - false - \"True\" - \"False\" - \"true\" - \"false\" - \"TRUE\" - \"FALSE\"  **默认取值** : 不涉及。 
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
        InterfaceAttachRequestBody that = (InterfaceAttachRequestBody) obj;
        return Objects.equals(this.portId, that.portId) && Objects.equals(this.portName, that.portName)
            && Objects.equals(this.subnetId, that.subnetId) && Objects.equals(this.ipAddress, that.ipAddress)
            && Objects.equals(this.securityGroups, that.securityGroups)
            && Objects.equals(this.uboeEnable, that.uboeEnable);
    }

    @Override
    public int hashCode() {
        return Objects.hash(portId, portName, subnetId, ipAddress, securityGroups, uboeEnable);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class InterfaceAttachRequestBody {\n");
        sb.append("    portId: ").append(toIndentedString(portId)).append("\n");
        sb.append("    portName: ").append(toIndentedString(portName)).append("\n");
        sb.append("    subnetId: ").append(toIndentedString(subnetId)).append("\n");
        sb.append("    ipAddress: ").append(toIndentedString(ipAddress)).append("\n");
        sb.append("    securityGroups: ").append(toIndentedString(securityGroups)).append("\n");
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
