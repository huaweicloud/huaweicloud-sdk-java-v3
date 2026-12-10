package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * **参数解释** : 网卡信息。 **取值范围** : 不涉及。 
 */
public class InterfaceAttachResponseBodyPort {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "port_id")

    private String portId;

    /**
     * **参数解释**: 网卡状态。 **取值范围**:  - ACTIVE：网卡状态正常。 - INACTIVE：网卡状态异常。 
     */
    public static final class PortStatusEnum {

        /**
         * Enum ACTIVE for value: "ACTIVE"
         */
        public static final PortStatusEnum ACTIVE = new PortStatusEnum("ACTIVE");

        /**
         * Enum INACTIVE for value: "INACTIVE"
         */
        public static final PortStatusEnum INACTIVE = new PortStatusEnum("INACTIVE");

        private static final Map<String, PortStatusEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, PortStatusEnum> createStaticFields() {
            Map<String, PortStatusEnum> map = new HashMap<>();
            map.put("ACTIVE", ACTIVE);
            map.put("INACTIVE", INACTIVE);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        PortStatusEnum(String value) {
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
        public static PortStatusEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new PortStatusEnum(value));
        }

        public static PortStatusEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof PortStatusEnum) {
                return this.value.equals(((PortStatusEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "port_status")

    private PortStatusEnum portStatus;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "subnet_id")

    private String subnetId;

    public InterfaceAttachResponseBodyPort withPortId(String portId) {
        this.portId = portId;
        return this;
    }

    /**
     * **参数解释** : 网卡ID。 **取值范围** : 不涉及。 
     * @return portId
     */
    public String getPortId() {
        return portId;
    }

    public void setPortId(String portId) {
        this.portId = portId;
    }

    public InterfaceAttachResponseBodyPort withPortStatus(PortStatusEnum portStatus) {
        this.portStatus = portStatus;
        return this;
    }

    /**
     * **参数解释**: 网卡状态。 **取值范围**:  - ACTIVE：网卡状态正常。 - INACTIVE：网卡状态异常。 
     * @return portStatus
     */
    public PortStatusEnum getPortStatus() {
        return portStatus;
    }

    public void setPortStatus(PortStatusEnum portStatus) {
        this.portStatus = portStatus;
    }

    public InterfaceAttachResponseBodyPort withSubnetId(String subnetId) {
        this.subnetId = subnetId;
        return this;
    }

    /**
     * **参数解释** : 子网ID。 **取值范围** : 不涉及。 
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
        InterfaceAttachResponseBodyPort that = (InterfaceAttachResponseBodyPort) obj;
        return Objects.equals(this.portId, that.portId) && Objects.equals(this.portStatus, that.portStatus)
            && Objects.equals(this.subnetId, that.subnetId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(portId, portStatus, subnetId);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class InterfaceAttachResponseBodyPort {\n");
        sb.append("    portId: ").append(toIndentedString(portId)).append("\n");
        sb.append("    portStatus: ").append(toIndentedString(portStatus)).append("\n");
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
