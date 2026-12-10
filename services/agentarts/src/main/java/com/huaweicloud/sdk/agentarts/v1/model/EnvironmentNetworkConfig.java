package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释**： 环境网络配置。 **约束限制**： 不涉及。 **取值范围**： 不涉及。 **默认取值**： 不涉及。
 */
public class EnvironmentNetworkConfig {

    /**
     * **参数解释**： 网络模式。 **约束限制**： 不涉及。 **取值范围**： 允许的值为： - PUBLIC：表示公网出口。 - VPC：表示虚拟私有云出口。 **默认取值**： PUBLIC
     */
    public static final class NetworkModeEnum {

        /**
         * Enum PUBLIC for value: "PUBLIC"
         */
        public static final NetworkModeEnum PUBLIC = new NetworkModeEnum("PUBLIC");

        /**
         * Enum VPC for value: "VPC"
         */
        public static final NetworkModeEnum VPC = new NetworkModeEnum("VPC");

        private static final Map<String, NetworkModeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, NetworkModeEnum> createStaticFields() {
            Map<String, NetworkModeEnum> map = new HashMap<>();
            map.put("PUBLIC", PUBLIC);
            map.put("VPC", VPC);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        NetworkModeEnum(String value) {
            this.value = value;
        }

        @JsonValue
        public String getValue() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        @JsonCreator
        public static NetworkModeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new NetworkModeEnum(value));
        }

        public static NetworkModeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof NetworkModeEnum) {
                return this.value.equals(((NetworkModeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "network_mode")

    private NetworkModeEnum networkMode;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "vpc_config")

    private EnvironmentNetworkConfigVpcConfig vpcConfig;

    public EnvironmentNetworkConfig withNetworkMode(NetworkModeEnum networkMode) {
        this.networkMode = networkMode;
        return this;
    }

    /**
     * **参数解释**： 网络模式。 **约束限制**： 不涉及。 **取值范围**： 允许的值为： - PUBLIC：表示公网出口。 - VPC：表示虚拟私有云出口。 **默认取值**： PUBLIC
     * @return networkMode
     */
    public NetworkModeEnum getNetworkMode() {
        return networkMode;
    }

    public void setNetworkMode(NetworkModeEnum networkMode) {
        this.networkMode = networkMode;
    }

    public EnvironmentNetworkConfig withVpcConfig(EnvironmentNetworkConfigVpcConfig vpcConfig) {
        this.vpcConfig = vpcConfig;
        return this;
    }

    public EnvironmentNetworkConfig withVpcConfig(Consumer<EnvironmentNetworkConfigVpcConfig> vpcConfigSetter) {
        if (this.vpcConfig == null) {
            this.vpcConfig = new EnvironmentNetworkConfigVpcConfig();
            vpcConfigSetter.accept(this.vpcConfig);
        }

        return this;
    }

    /**
     * Get vpcConfig
     * @return vpcConfig
     */
    public EnvironmentNetworkConfigVpcConfig getVpcConfig() {
        return vpcConfig;
    }

    public void setVpcConfig(EnvironmentNetworkConfigVpcConfig vpcConfig) {
        this.vpcConfig = vpcConfig;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        EnvironmentNetworkConfig that = (EnvironmentNetworkConfig) obj;
        return Objects.equals(this.networkMode, that.networkMode) && Objects.equals(this.vpcConfig, that.vpcConfig);
    }

    @Override
    public int hashCode() {
        return Objects.hash(networkMode, vpcConfig);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class EnvironmentNetworkConfig {\n");
        sb.append("    networkMode: ").append(toIndentedString(networkMode)).append("\n");
        sb.append("    vpcConfig: ").append(toIndentedString(vpcConfig)).append("\n");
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
