package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释** : VPC网口信息。 **取值范围** : 不涉及。 
 */
public class NodeNetworkInterface {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "vpc_id")

    private String vpcId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "subnet_id")

    private String subnetId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "port_id")

    private String portId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "is_primary")

    private Boolean isPrimary;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "uboe_enable")

    private Boolean uboeEnable;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "public_ip")

    private NodeNetworkInterfacePublicIp publicIp;

    public NodeNetworkInterface withVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }

    /**
     * **参数解释** : 服务器所在虚拟私有云ID。 **取值范围** : UUID格式，[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}。 
     * @return vpcId
     */
    public String getVpcId() {
        return vpcId;
    }

    public void setVpcId(String vpcId) {
        this.vpcId = vpcId;
    }

    public NodeNetworkInterface withSubnetId(String subnetId) {
        this.subnetId = subnetId;
        return this;
    }

    /**
     * **参数解释** : 子网ID。 **取值范围** : UUID格式，[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}。 
     * @return subnetId
     */
    public String getSubnetId() {
        return subnetId;
    }

    public void setSubnetId(String subnetId) {
        this.subnetId = subnetId;
    }

    public NodeNetworkInterface withPortId(String portId) {
        this.portId = portId;
        return this;
    }

    /**
     * **参数解释** : 网卡ID。 **取值范围** : 长度1-128。 
     * @return portId
     */
    public String getPortId() {
        return portId;
    }

    public void setPortId(String portId) {
        this.portId = portId;
    }

    public NodeNetworkInterface withIsPrimary(Boolean isPrimary) {
        this.isPrimary = isPrimary;
        return this;
    }

    /**
     * **参数解释** : 是否主网卡。 **取值范围** :  - true - false 
     * @return isPrimary
     */
    public Boolean getIsPrimary() {
        return isPrimary;
    }

    public void setIsPrimary(Boolean isPrimary) {
        this.isPrimary = isPrimary;
    }

    public NodeNetworkInterface withUboeEnable(Boolean uboeEnable) {
        this.uboeEnable = uboeEnable;
        return this;
    }

    /**
     * **参数解释** : 是否启用UBoE。 **取值范围** :  - true - false 
     * @return uboeEnable
     */
    public Boolean getUboeEnable() {
        return uboeEnable;
    }

    public void setUboeEnable(Boolean uboeEnable) {
        this.uboeEnable = uboeEnable;
    }

    public NodeNetworkInterface withPublicIp(NodeNetworkInterfacePublicIp publicIp) {
        this.publicIp = publicIp;
        return this;
    }

    public NodeNetworkInterface withPublicIp(Consumer<NodeNetworkInterfacePublicIp> publicIpSetter) {
        if (this.publicIp == null) {
            this.publicIp = new NodeNetworkInterfacePublicIp();
            publicIpSetter.accept(this.publicIp);
        }

        return this;
    }

    /**
     * Get publicIp
     * @return publicIp
     */
    public NodeNetworkInterfacePublicIp getPublicIp() {
        return publicIp;
    }

    public void setPublicIp(NodeNetworkInterfacePublicIp publicIp) {
        this.publicIp = publicIp;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NodeNetworkInterface that = (NodeNetworkInterface) obj;
        return Objects.equals(this.vpcId, that.vpcId) && Objects.equals(this.subnetId, that.subnetId)
            && Objects.equals(this.portId, that.portId) && Objects.equals(this.isPrimary, that.isPrimary)
            && Objects.equals(this.uboeEnable, that.uboeEnable) && Objects.equals(this.publicIp, that.publicIp);
    }

    @Override
    public int hashCode() {
        return Objects.hash(vpcId, subnetId, portId, isPrimary, uboeEnable, publicIp);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class NodeNetworkInterface {\n");
        sb.append("    vpcId: ").append(toIndentedString(vpcId)).append("\n");
        sb.append("    subnetId: ").append(toIndentedString(subnetId)).append("\n");
        sb.append("    portId: ").append(toIndentedString(portId)).append("\n");
        sb.append("    isPrimary: ").append(toIndentedString(isPrimary)).append("\n");
        sb.append("    uboeEnable: ").append(toIndentedString(uboeEnable)).append("\n");
        sb.append("    publicIp: ").append(toIndentedString(publicIp)).append("\n");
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
