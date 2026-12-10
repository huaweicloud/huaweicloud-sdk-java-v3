package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * **参数解释**： Ingress VPC网络配置，包含VPC ID和子网ID，用于指定Ingress关联的VPC网络。 
 */
public class CoreIngressVpcConfig {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "vpc_id")

    private String vpcId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "subnet_id")

    private String subnetId;

    public CoreIngressVpcConfig withVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }

    /**
     * **参数解释**： VPC ID，用于指定Ingress关联的VPC网络。获取方式：在VPC控制台获取，具体参见[查询VPC](https://support.huaweicloud.com/usermanual-vpc/vpc_vpc_0013.html)。 **约束限制**： vpc_id和subnet_id需要同时填写或不填写。 **取值范围**： 长度为 1 - 64 个字符。 **默认取值**： 不涉及。
     * @return vpcId
     */
    public String getVpcId() {
        return vpcId;
    }

    public void setVpcId(String vpcId) {
        this.vpcId = vpcId;
    }

    public CoreIngressVpcConfig withSubnetId(String subnetId) {
        this.subnetId = subnetId;
        return this;
    }

    /**
     * **参数解释**： 子网ID，用于指定Ingress关联的子网。获取方式：在VPC控制台获取，进入子网列表页面，在子网列表中，单击目标子网名称超链接，进入子网详情页面，在子网的\"基本信息\"页签中，查看子网的\"网络ID\"。 **约束限制**： vpc_id和subnet_id需要同时填写或不填写。子网需属于指定的VPC。 **取值范围**： 长度为 1 - 64 个字符。 **默认取值**： 不涉及。
     * @return subnetId
     */
    public String getSubnetId() {
        return subnetId;
    }

    public void setSubnetId(String subnetId) {
        this.subnetId = subnetId;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CoreIngressVpcConfig that = (CoreIngressVpcConfig) obj;
        return Objects.equals(this.vpcId, that.vpcId) && Objects.equals(this.subnetId, that.subnetId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(vpcId, subnetId);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CoreIngressVpcConfig {\n");
        sb.append("    vpcId: ").append(toIndentedString(vpcId)).append("\n");
        sb.append("    subnetId: ").append(toIndentedString(subnetId)).append("\n");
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
