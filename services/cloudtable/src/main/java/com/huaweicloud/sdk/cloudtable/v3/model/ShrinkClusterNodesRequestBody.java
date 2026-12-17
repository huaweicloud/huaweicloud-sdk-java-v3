package com.huaweicloud.sdk.cloudtable.v3.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 缩容集群请求体。
 */
public class ShrinkClusterNodesRequestBody {

    /**
     * **参数解释**：缩容的节点类型。 **约束限制**：必填；取值大小写不敏感。 **取值范围**：frontend、backend、regionserver、server。 **默认取值**：不涉及。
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
         * Enum SERVER for value: "server"
         */
        public static final InstanceTypeEnum SERVER = new InstanceTypeEnum("server");

        private static final Map<String, InstanceTypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, InstanceTypeEnum> createStaticFields() {
            Map<String, InstanceTypeEnum> map = new HashMap<>();
            map.put("frontend", FRONTEND);
            map.put("backend", BACKEND);
            map.put("regionserver", REGIONSERVER);
            map.put("server", SERVER);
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
    @JsonProperty(value = "node_list")

    private List<String> nodeList = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "target_node_list")

    private List<String> targetNodeList = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "v_cluster_name")

    private String vClusterName;

    public ShrinkClusterNodesRequestBody withInstanceType(InstanceTypeEnum instanceType) {
        this.instanceType = instanceType;
        return this;
    }

    /**
     * **参数解释**：缩容的节点类型。 **约束限制**：必填；取值大小写不敏感。 **取值范围**：frontend、backend、regionserver、server。 **默认取值**：不涉及。
     * @return instanceType
     */
    public InstanceTypeEnum getInstanceType() {
        return instanceType;
    }

    public void setInstanceType(InstanceTypeEnum instanceType) {
        this.instanceType = instanceType;
    }

    public ShrinkClusterNodesRequestBody withNodeList(List<String> nodeList) {
        this.nodeList = nodeList;
        return this;
    }

    public ShrinkClusterNodesRequestBody addNodeListItem(String nodeListItem) {
        if (this.nodeList == null) {
            this.nodeList = new ArrayList<>();
        }
        this.nodeList.add(nodeListItem);
        return this;
    }

    public ShrinkClusterNodesRequestBody withNodeList(Consumer<List<String>> nodeListSetter) {
        if (this.nodeList == null) {
            this.nodeList = new ArrayList<>();
        }
        nodeListSetter.accept(this.nodeList);
        return this;
    }

    /**
     * **参数解释**：待缩容的实例ID列表。 **约束限制**：必填且不能为空；每个实例ID必须是集群中处于可用状态的实例；一次操作最多 50 个节点；集群需处于 ACTIVE 状态。 ClickHouse 集群的节点ID需取自查询分片信息接口（GET /v3/{project_id}/clusters/{cluster_id}/shard-info）， 在该接口返回的目标逻辑集群 node_info[].node_list 中挑选待下线节点，取其 first_node_id 或 second_node_id。 **取值范围**：数组元素个数 1-50。 **默认取值**：不涉及。
     * @return nodeList
     */
    public List<String> getNodeList() {
        return nodeList;
    }

    public void setNodeList(List<String> nodeList) {
        this.nodeList = nodeList;
    }

    public ShrinkClusterNodesRequestBody withTargetNodeList(List<String> targetNodeList) {
        this.targetNodeList = targetNodeList;
        return this;
    }

    public ShrinkClusterNodesRequestBody addTargetNodeListItem(String targetNodeListItem) {
        if (this.targetNodeList == null) {
            this.targetNodeList = new ArrayList<>();
        }
        this.targetNodeList.add(targetNodeListItem);
        return this;
    }

    public ShrinkClusterNodesRequestBody withTargetNodeList(Consumer<List<String>> targetNodeListSetter) {
        if (this.targetNodeList == null) {
            this.targetNodeList = new ArrayList<>();
        }
        targetNodeListSetter.accept(this.targetNodeList);
        return this;
    }

    /**
     * **参数解释**：缩容时用于替换的目标节点列表。 **约束限制**：条件必选。 - ClickHouse 集群缩容时必填，元素必须为该集群同组件的现有节点； - 双副本（dual）集群目标节点数还必须为偶数。 - 缺失或为空时请求会被拒绝。 - 其他引擎不要求。 ClickHouse 集群的节点ID同样取自查询分片信息接口（GET /v3/{project_id}/clusters/{cluster_id}/shard-info）返回的 node_info[].node_list， 与 node_list 取自同一目标逻辑集群且不得重叠，双副本按分片成对指定。 **取值范围**：数组元素个数 1-50。 **默认取值**：不涉及。
     * @return targetNodeList
     */
    public List<String> getTargetNodeList() {
        return targetNodeList;
    }

    public void setTargetNodeList(List<String> targetNodeList) {
        this.targetNodeList = targetNodeList;
    }

    public ShrinkClusterNodesRequestBody withVClusterName(String vClusterName) {
        this.vClusterName = vClusterName;
        return this;
    }

    /**
     * **参数解释**：ClickHouse 逻辑集群名称。 **约束限制**：条件必选。 ClickHouse 集群缩容时必填， 取值来自查询分片信息接口（GET /v3/{project_id}/clusters/{cluster_id}/shard-info）返回的 node_info[].v_cluster_name； 未传或不属于允许取值时请求会被拒绝。其他引擎不涉及该参数。 **取值范围**：长度 1-255，取自查询分片信息接口返回的 node_info[].v_cluster_name， 匹配 ^[a-zA-Z0-9\\u4e00-\\u9fa5_.+= :@!#-]{0,255}$。 **默认取值**：不涉及，必填。
     * @return vClusterName
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "v_cluster_name")
    public String getVClusterName() {
        return vClusterName;
    }

    public void setVClusterName(String vClusterName) {
        this.vClusterName = vClusterName;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ShrinkClusterNodesRequestBody that = (ShrinkClusterNodesRequestBody) obj;
        return Objects.equals(this.instanceType, that.instanceType) && Objects.equals(this.nodeList, that.nodeList)
            && Objects.equals(this.targetNodeList, that.targetNodeList)
            && Objects.equals(this.vClusterName, that.vClusterName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(instanceType, nodeList, targetNodeList, vClusterName);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ShrinkClusterNodesRequestBody {\n");
        sb.append("    instanceType: ").append(toIndentedString(instanceType)).append("\n");
        sb.append("    nodeList: ").append(toIndentedString(nodeList)).append("\n");
        sb.append("    targetNodeList: ").append(toIndentedString(targetNodeList)).append("\n");
        sb.append("    vClusterName: ").append(toIndentedString(vClusterName)).append("\n");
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
