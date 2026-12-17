package com.huaweicloud.sdk.cloudtable.v3.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * 单个实例（分片）的节点信息。
 */
public class ClusterInstanceDetail {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "instance_name")

    private String instanceName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "instance_ip")

    private String instanceIp;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "instance_id")

    private String instanceId;

    /**
     * **参数解释**：节点类型。 **约束限制**：不涉及。 **取值范围**：hmaster 表示 HBase 主节点；regionserver 表示 HBase 数据节点； zookeeper 表示 ZooKeeper 协调节点（HBase 与 ClickHouse 共用）；backend 表示 Doris、StarRocks 的后端节点； frontend 表示 Doris、StarRocks 的前端节点；server 表示 ClickHouse 服务节点。 **默认取值**：不涉及。
     */
    public static final class InstanceTypeEnum {

        /**
         * Enum FRONTEND for value: "frontend"
         */
        public static final InstanceTypeEnum FRONTEND = new InstanceTypeEnum("frontend");

        /**
         * Enum BACKEND for value: "backend"
         */
        public static final InstanceTypeEnum BACKEND = new InstanceTypeEnum("backend");

        /**
         * Enum SERVER for value: "server"
         */
        public static final InstanceTypeEnum SERVER = new InstanceTypeEnum("server");

        /**
         * Enum ZOOKEEPER for value: "zookeeper"
         */
        public static final InstanceTypeEnum ZOOKEEPER = new InstanceTypeEnum("zookeeper");

        /**
         * Enum REGIONSERVER for value: "regionserver"
         */
        public static final InstanceTypeEnum REGIONSERVER = new InstanceTypeEnum("regionserver");

        /**
         * Enum HMASTER for value: "hmaster"
         */
        public static final InstanceTypeEnum HMASTER = new InstanceTypeEnum("hmaster");

        private static final Map<String, InstanceTypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, InstanceTypeEnum> createStaticFields() {
            Map<String, InstanceTypeEnum> map = new HashMap<>();
            map.put("frontend", FRONTEND);
            map.put("backend", BACKEND);
            map.put("server", SERVER);
            map.put("zookeeper", ZOOKEEPER);
            map.put("regionserver", REGIONSERVER);
            map.put("hmaster", HMASTER);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        InstanceTypeEnum(String value) {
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
        public static InstanceTypeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new InstanceTypeEnum(value));
        }

        public static InstanceTypeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof InstanceTypeEnum) {
                return this.value.equals(((InstanceTypeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "instance_type")

    private InstanceTypeEnum instanceType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "is_master_node")

    private Boolean isMasterNode;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "is_last_decommissed")

    private Boolean isLastDecommissed;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "last_decommissed_status")

    private String lastDecommissedStatus;

    public ClusterInstanceDetail withInstanceName(String instanceName) {
        this.instanceName = instanceName;
        return this;
    }

    /**
     * **参数解释**：实例名称。 **约束限制**：不涉及。 **取值范围**：长度 1-64 个字符。 **默认取值**：不涉及。
     * @return instanceName
     */
    public String getInstanceName() {
        return instanceName;
    }

    public void setInstanceName(String instanceName) {
        this.instanceName = instanceName;
    }

    public ClusterInstanceDetail withInstanceIp(String instanceIp) {
        this.instanceIp = instanceIp;
        return this;
    }

    /**
     * **参数解释**：实例业务 IP。 **约束限制**：不涉及。 **取值范围**：IPv4 点分十进制地址。 **默认取值**：不涉及。
     * @return instanceIp
     */
    public String getInstanceIp() {
        return instanceIp;
    }

    public void setInstanceIp(String instanceIp) {
        this.instanceIp = instanceIp;
    }

    public ClusterInstanceDetail withInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    /**
     * **参数解释**：实例ID。 **约束限制**：不涉及。 **取值范围**：长度 1-64 个字符。 **默认取值**：不涉及。
     * @return instanceId
     */
    public String getInstanceId() {
        return instanceId;
    }

    public void setInstanceId(String instanceId) {
        this.instanceId = instanceId;
    }

    public ClusterInstanceDetail withInstanceType(InstanceTypeEnum instanceType) {
        this.instanceType = instanceType;
        return this;
    }

    /**
     * **参数解释**：节点类型。 **约束限制**：不涉及。 **取值范围**：hmaster 表示 HBase 主节点；regionserver 表示 HBase 数据节点； zookeeper 表示 ZooKeeper 协调节点（HBase 与 ClickHouse 共用）；backend 表示 Doris、StarRocks 的后端节点； frontend 表示 Doris、StarRocks 的前端节点；server 表示 ClickHouse 服务节点。 **默认取值**：不涉及。
     * @return instanceType
     */
    public InstanceTypeEnum getInstanceType() {
        return instanceType;
    }

    public void setInstanceType(InstanceTypeEnum instanceType) {
        this.instanceType = instanceType;
    }

    public ClusterInstanceDetail withIsMasterNode(Boolean isMasterNode) {
        this.isMasterNode = isMasterNode;
        return this;
    }

    /**
     * **参数解释**：是否为主节点。 **约束限制**：不涉及。 **取值范围**：true、false。 **默认取值**：false。
     * @return isMasterNode
     */
    public Boolean getIsMasterNode() {
        return isMasterNode;
    }

    public void setIsMasterNode(Boolean isMasterNode) {
        this.isMasterNode = isMasterNode;
    }

    public ClusterInstanceDetail withIsLastDecommissed(Boolean isLastDecommissed) {
        this.isLastDecommissed = isLastDecommissed;
        return this;
    }

    /**
     * **参数解释**：是否参与最近一次缩容。 **约束限制**：不涉及。 **取值范围**：true、false。 **默认取值**：false。
     * @return isLastDecommissed
     */
    public Boolean getIsLastDecommissed() {
        return isLastDecommissed;
    }

    public void setIsLastDecommissed(Boolean isLastDecommissed) {
        this.isLastDecommissed = isLastDecommissed;
    }

    public ClusterInstanceDetail withLastDecommissedStatus(String lastDecommissedStatus) {
        this.lastDecommissedStatus = lastDecommissedStatus;
        return this;
    }

    /**
     * **参数解释**：最近一次缩容的状态。 **约束限制**：不涉及。 **取值范围**：200（缩容成功）、300（缩容失败）。 **默认取值**：不涉及。
     * @return lastDecommissedStatus
     */
    public String getLastDecommissedStatus() {
        return lastDecommissedStatus;
    }

    public void setLastDecommissedStatus(String lastDecommissedStatus) {
        this.lastDecommissedStatus = lastDecommissedStatus;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ClusterInstanceDetail that = (ClusterInstanceDetail) obj;
        return Objects.equals(this.instanceName, that.instanceName) && Objects.equals(this.instanceIp, that.instanceIp)
            && Objects.equals(this.instanceId, that.instanceId) && Objects.equals(this.instanceType, that.instanceType)
            && Objects.equals(this.isMasterNode, that.isMasterNode)
            && Objects.equals(this.isLastDecommissed, that.isLastDecommissed)
            && Objects.equals(this.lastDecommissedStatus, that.lastDecommissedStatus);
    }

    @Override
    public int hashCode() {
        return Objects.hash(instanceName,
            instanceIp,
            instanceId,
            instanceType,
            isMasterNode,
            isLastDecommissed,
            lastDecommissedStatus);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ClusterInstanceDetail {\n");
        sb.append("    instanceName: ").append(toIndentedString(instanceName)).append("\n");
        sb.append("    instanceIp: ").append(toIndentedString(instanceIp)).append("\n");
        sb.append("    instanceId: ").append(toIndentedString(instanceId)).append("\n");
        sb.append("    instanceType: ").append(toIndentedString(instanceType)).append("\n");
        sb.append("    isMasterNode: ").append(toIndentedString(isMasterNode)).append("\n");
        sb.append("    isLastDecommissed: ").append(toIndentedString(isLastDecommissed)).append("\n");
        sb.append("    lastDecommissedStatus: ").append(toIndentedString(lastDecommissedStatus)).append("\n");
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
