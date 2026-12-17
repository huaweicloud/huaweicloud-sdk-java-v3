package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 资源池状态信息。
 */
public class NetworkStatus {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "phase")

    private String phase;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "message")

    private String message;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "ipv6enable")

    private Boolean ipv6enable;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "vpcId")

    private String vpcId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "extendCidrs")

    private List<String> extendCidrs = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "subnets")

    private List<SubnetStatus> subnets = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "expressGateway")

    private ExpressGatewayStatus expressGateway;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "connectionStatus")

    private NetworkConnectionStatus connectionStatus;

    public NetworkStatus withPhase(String phase) {
        this.phase = phase;
        return this;
    }

    /**
     * **参数解释**：网络资源的当前状态。 **取值范围**：可选值如下： - Creating：网络创建中。 - Active：网络正常。 - Abnormal：网络异常。
     * @return phase
     */
    public String getPhase() {
        return phase;
    }

    public void setPhase(String phase) {
        this.phase = phase;
    }

    public NetworkStatus withMessage(String message) {
        this.message = message;
        return this;
    }

    /**
     * **参数解释**：网络异常原因的描述信息。 **取值范围**：不涉及。
     * @return message
     */
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public NetworkStatus withIpv6enable(Boolean ipv6enable) {
        this.ipv6enable = ipv6enable;
        return this;
    }

    /**
     * **参数解释**：网络是否已启用ipv6。 **取值范围**：不涉及。
     * @return ipv6enable
     */
    public Boolean getIpv6enable() {
        return ipv6enable;
    }

    public void setIpv6enable(Boolean ipv6enable) {
        this.ipv6enable = ipv6enable;
    }

    public NetworkStatus withVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }

    /**
     * **参数解释**：网络对应的VPC ID。 **取值范围**：不涉及。
     * @return vpcId
     */
    public String getVpcId() {
        return vpcId;
    }

    public void setVpcId(String vpcId) {
        this.vpcId = vpcId;
    }

    public NetworkStatus withExtendCidrs(List<String> extendCidrs) {
        this.extendCidrs = extendCidrs;
        return this;
    }

    public NetworkStatus addExtendCidrsItem(String extendCidrsItem) {
        if (this.extendCidrs == null) {
            this.extendCidrs = new ArrayList<>();
        }
        this.extendCidrs.add(extendCidrsItem);
        return this;
    }

    public NetworkStatus withExtendCidrs(Consumer<List<String>> extendCidrsSetter) {
        if (this.extendCidrs == null) {
            this.extendCidrs = new ArrayList<>();
        }
        extendCidrsSetter.accept(this.extendCidrs);
        return this;
    }

    /**
     * **参数解释**：已添加的扩展网段列表。 **取值范围**：不涉及。
     * @return extendCidrs
     */
    public List<String> getExtendCidrs() {
        return extendCidrs;
    }

    public void setExtendCidrs(List<String> extendCidrs) {
        this.extendCidrs = extendCidrs;
    }

    public NetworkStatus withSubnets(List<SubnetStatus> subnets) {
        this.subnets = subnets;
        return this;
    }

    public NetworkStatus addSubnetsItem(SubnetStatus subnetsItem) {
        if (this.subnets == null) {
            this.subnets = new ArrayList<>();
        }
        this.subnets.add(subnetsItem);
        return this;
    }

    public NetworkStatus withSubnets(Consumer<List<SubnetStatus>> subnetsSetter) {
        if (this.subnets == null) {
            this.subnets = new ArrayList<>();
        }
        subnetsSetter.accept(this.subnets);
        return this;
    }

    /**
     * **参数解释**：网络中子网的状态信息列表。
     * @return subnets
     */
    public List<SubnetStatus> getSubnets() {
        return subnets;
    }

    public void setSubnets(List<SubnetStatus> subnets) {
        this.subnets = subnets;
    }

    public NetworkStatus withExpressGateway(ExpressGatewayStatus expressGateway) {
        this.expressGateway = expressGateway;
        return this;
    }

    public NetworkStatus withExpressGateway(Consumer<ExpressGatewayStatus> expressGatewaySetter) {
        if (this.expressGateway == null) {
            this.expressGateway = new ExpressGatewayStatus();
            expressGatewaySetter.accept(this.expressGateway);
        }

        return this;
    }

    /**
     * Get expressGateway
     * @return expressGateway
     */
    public ExpressGatewayStatus getExpressGateway() {
        return expressGateway;
    }

    public void setExpressGateway(ExpressGatewayStatus expressGateway) {
        this.expressGateway = expressGateway;
    }

    public NetworkStatus withConnectionStatus(NetworkConnectionStatus connectionStatus) {
        this.connectionStatus = connectionStatus;
        return this;
    }

    public NetworkStatus withConnectionStatus(Consumer<NetworkConnectionStatus> connectionStatusSetter) {
        if (this.connectionStatus == null) {
            this.connectionStatus = new NetworkConnectionStatus();
            connectionStatusSetter.accept(this.connectionStatus);
        }

        return this;
    }

    /**
     * Get connectionStatus
     * @return connectionStatus
     */
    public NetworkConnectionStatus getConnectionStatus() {
        return connectionStatus;
    }

    public void setConnectionStatus(NetworkConnectionStatus connectionStatus) {
        this.connectionStatus = connectionStatus;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NetworkStatus that = (NetworkStatus) obj;
        return Objects.equals(this.phase, that.phase) && Objects.equals(this.message, that.message)
            && Objects.equals(this.ipv6enable, that.ipv6enable) && Objects.equals(this.vpcId, that.vpcId)
            && Objects.equals(this.extendCidrs, that.extendCidrs) && Objects.equals(this.subnets, that.subnets)
            && Objects.equals(this.expressGateway, that.expressGateway)
            && Objects.equals(this.connectionStatus, that.connectionStatus);
    }

    @Override
    public int hashCode() {
        return Objects.hash(phase, message, ipv6enable, vpcId, extendCidrs, subnets, expressGateway, connectionStatus);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class NetworkStatus {\n");
        sb.append("    phase: ").append(toIndentedString(phase)).append("\n");
        sb.append("    message: ").append(toIndentedString(message)).append("\n");
        sb.append("    ipv6enable: ").append(toIndentedString(ipv6enable)).append("\n");
        sb.append("    vpcId: ").append(toIndentedString(vpcId)).append("\n");
        sb.append("    extendCidrs: ").append(toIndentedString(extendCidrs)).append("\n");
        sb.append("    subnets: ").append(toIndentedString(subnets)).append("\n");
        sb.append("    expressGateway: ").append(toIndentedString(expressGateway)).append("\n");
        sb.append("    connectionStatus: ").append(toIndentedString(connectionStatus)).append("\n");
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
