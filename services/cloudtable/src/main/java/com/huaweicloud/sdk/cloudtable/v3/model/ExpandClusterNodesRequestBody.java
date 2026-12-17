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
 * 节点扩容请求体。
 */
public class ExpandClusterNodesRequestBody {

    /**
     * **参数解释**：扩容的节点类型。 **约束限制**：必填；取值大小写不敏感。 **取值范围**：frontend、backend、regionserver、hmaster、server、zookeeper。 **默认取值**：不涉及。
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
         * Enum REGIONSERVER for value: "regionserver"
         */
        public static final InstanceTypeEnum REGIONSERVER = new InstanceTypeEnum("regionserver");

        /**
         * Enum HMASTER for value: "hmaster"
         */
        public static final InstanceTypeEnum HMASTER = new InstanceTypeEnum("hmaster");

        /**
         * Enum SERVER for value: "server"
         */
        public static final InstanceTypeEnum SERVER = new InstanceTypeEnum("server");

        /**
         * Enum ZOOKEEPER for value: "zookeeper"
         */
        public static final InstanceTypeEnum ZOOKEEPER = new InstanceTypeEnum("zookeeper");

        private static final Map<String, InstanceTypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, InstanceTypeEnum> createStaticFields() {
            Map<String, InstanceTypeEnum> map = new HashMap<>();
            map.put("frontend", FRONTEND);
            map.put("backend", BACKEND);
            map.put("regionserver", REGIONSERVER);
            map.put("hmaster", HMASTER);
            map.put("server", SERVER);
            map.put("zookeeper", ZOOKEEPER);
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
    @JsonProperty(value = "node_num")

    private Integer nodeNum;

    public ExpandClusterNodesRequestBody withInstanceType(InstanceTypeEnum instanceType) {
        this.instanceType = instanceType;
        return this;
    }

    /**
     * **参数解释**：扩容的节点类型。 **约束限制**：必填；取值大小写不敏感。 **取值范围**：frontend、backend、regionserver、hmaster、server、zookeeper。 **默认取值**：不涉及。
     * @return instanceType
     */
    public InstanceTypeEnum getInstanceType() {
        return instanceType;
    }

    public void setInstanceType(InstanceTypeEnum instanceType) {
        this.instanceType = instanceType;
    }

    public ExpandClusterNodesRequestBody withNodeNum(Integer nodeNum) {
        this.nodeNum = nodeNum;
        return this;
    }

    /**
     * **参数解释**：扩容后该组件类型的节点总数，不是本次新增的数量。 **约束限制**：必填，且必须大于当前节点数，否则请求会被拒绝。 上限由引擎决定：HBase 不超过 100，ClickHouse 的 server 节点不超过账号配额允许的节点数上限，Doris 与 StarRocks 的 FE、 BE 分别不超过各自账号配额允许的节点数上限； Doris 与 StarRocks 的 FE 节点数必须为奇数。 **取值范围**：1-100，实际上限受上述引擎约束。 **默认取值**：不涉及。
     * minimum: 1
     * maximum: 100
     * @return nodeNum
     */
    public Integer getNodeNum() {
        return nodeNum;
    }

    public void setNodeNum(Integer nodeNum) {
        this.nodeNum = nodeNum;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ExpandClusterNodesRequestBody that = (ExpandClusterNodesRequestBody) obj;
        return Objects.equals(this.instanceType, that.instanceType) && Objects.equals(this.nodeNum, that.nodeNum);
    }

    @Override
    public int hashCode() {
        return Objects.hash(instanceType, nodeNum);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ExpandClusterNodesRequestBody {\n");
        sb.append("    instanceType: ").append(toIndentedString(instanceType)).append("\n");
        sb.append("    nodeNum: ").append(toIndentedString(nodeNum)).append("\n");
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
