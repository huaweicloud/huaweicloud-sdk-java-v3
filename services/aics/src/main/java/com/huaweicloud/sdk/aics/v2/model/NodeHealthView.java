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
 * 节点健康状态视图
 */
public class NodeHealthView {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "node_id")

    private String nodeId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hypernode_id")

    private String hypernodeId;

    /**
     * **参数解释**: 节点健康状态 **取值范围**:  - healthy：健康 - sub_healthy：亚健康 - faulty：故障 - maintaining：运维中 
     */
    public static final class HealthStatusEnum {

        /**
         * Enum HEALTHY for value: "healthy"
         */
        public static final HealthStatusEnum HEALTHY = new HealthStatusEnum("healthy");

        /**
         * Enum SUB_HEALTHY for value: "sub_healthy"
         */
        public static final HealthStatusEnum SUB_HEALTHY = new HealthStatusEnum("sub_healthy");

        /**
         * Enum FAULTY for value: "faulty"
         */
        public static final HealthStatusEnum FAULTY = new HealthStatusEnum("faulty");

        /**
         * Enum MAINTAINING for value: "maintaining"
         */
        public static final HealthStatusEnum MAINTAINING = new HealthStatusEnum("maintaining");

        private static final Map<String, HealthStatusEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, HealthStatusEnum> createStaticFields() {
            Map<String, HealthStatusEnum> map = new HashMap<>();
            map.put("healthy", HEALTHY);
            map.put("sub_healthy", SUB_HEALTHY);
            map.put("faulty", FAULTY);
            map.put("maintaining", MAINTAINING);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        HealthStatusEnum(String value) {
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
        public static HealthStatusEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new HealthStatusEnum(value));
        }

        public static HealthStatusEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof HealthStatusEnum) {
                return this.value.equals(((HealthStatusEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "health_status")

    private HealthStatusEnum healthStatus;

    public NodeHealthView withNodeId(String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    /**
     * **参数解释**: 节点唯一标识UUID。 **约束限制**: 不涉及。 **取值范围**: UUID格式，[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}。 **默认取值**: 不涉及。 
     * @return nodeId
     */
    public String getNodeId() {
        return nodeId;
    }

    public void setNodeId(String nodeId) {
        this.nodeId = nodeId;
    }

    public NodeHealthView withHypernodeId(String hypernodeId) {
        this.hypernodeId = hypernodeId;
        return this;
    }

    /**
     * **参数解释**: 超节点唯一标识UUID。 **约束限制**: A5 Server节点（昇腾节点模式）无超节点归属，该字段返回null。 **取值范围**: UUID格式，[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}。 **默认取值**: 不涉及。 
     * @return hypernodeId
     */
    public String getHypernodeId() {
        return hypernodeId;
    }

    public void setHypernodeId(String hypernodeId) {
        this.hypernodeId = hypernodeId;
    }

    public NodeHealthView withHealthStatus(HealthStatusEnum healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    /**
     * **参数解释**: 节点健康状态 **取值范围**:  - healthy：健康 - sub_healthy：亚健康 - faulty：故障 - maintaining：运维中 
     * @return healthStatus
     */
    public HealthStatusEnum getHealthStatus() {
        return healthStatus;
    }

    public void setHealthStatus(HealthStatusEnum healthStatus) {
        this.healthStatus = healthStatus;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NodeHealthView that = (NodeHealthView) obj;
        return Objects.equals(this.nodeId, that.nodeId) && Objects.equals(this.hypernodeId, that.hypernodeId)
            && Objects.equals(this.healthStatus, that.healthStatus);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nodeId, hypernodeId, healthStatus);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class NodeHealthView {\n");
        sb.append("    nodeId: ").append(toIndentedString(nodeId)).append("\n");
        sb.append("    hypernodeId: ").append(toIndentedString(hypernodeId)).append("\n");
        sb.append("    healthStatus: ").append(toIndentedString(healthStatus)).append("\n");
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
