package com.huaweicloud.sdk.aics.v2.model;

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
 * ScheduledEvent
 */
public class ScheduledEvent {

    /**
     * **参数解释**: 事件类型。 **取值范围**:  - redeploy：重部署 - system-maintenance：系统维护 - localdisk-recovery：本地盘换盘 - unhealthy-maintenance: 亚健康维护 
     */
    public static final class TypeEnum {

        /**
         * Enum REDEPLOY for value: "redeploy"
         */
        public static final TypeEnum REDEPLOY = new TypeEnum("redeploy");

        /**
         * Enum SYSTEM_MAINTENANCE for value: "system-maintenance"
         */
        public static final TypeEnum SYSTEM_MAINTENANCE = new TypeEnum("system-maintenance");

        /**
         * Enum LOCALDISK_RECOVERY for value: "localdisk-recovery"
         */
        public static final TypeEnum LOCALDISK_RECOVERY = new TypeEnum("localdisk-recovery");

        /**
         * Enum UNHEALTHY_MAINTENANCE for value: "unhealthy-maintenance"
         */
        public static final TypeEnum UNHEALTHY_MAINTENANCE = new TypeEnum("unhealthy-maintenance");

        private static final Map<String, TypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, TypeEnum> createStaticFields() {
            Map<String, TypeEnum> map = new HashMap<>();
            map.put("redeploy", REDEPLOY);
            map.put("system-maintenance", SYSTEM_MAINTENANCE);
            map.put("localdisk-recovery", LOCALDISK_RECOVERY);
            map.put("unhealthy-maintenance", UNHEALTHY_MAINTENANCE);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        TypeEnum(String value) {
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
        public static TypeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new TypeEnum(value));
        }

        public static TypeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof TypeEnum) {
                return this.value.equals(((TypeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "type")

    private TypeEnum type;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cluster_id")

    private String clusterId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hypernode_id")

    private String hypernodeId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "node_infos")

    private List<ScheduledEventNodeInfo> nodeInfos = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "description")

    private String description;

    public ScheduledEvent withType(TypeEnum type) {
        this.type = type;
        return this;
    }

    /**
     * **参数解释**: 事件类型。 **取值范围**:  - redeploy：重部署 - system-maintenance：系统维护 - localdisk-recovery：本地盘换盘 - unhealthy-maintenance: 亚健康维护 
     * @return type
     */
    public TypeEnum getType() {
        return type;
    }

    public void setType(TypeEnum type) {
        this.type = type;
    }

    public ScheduledEvent withClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    /**
     * **参数解释**: 集群ID，可以从查询集群列表接口的响应中获取。 **取值范围**: 不涉及。 
     * @return clusterId
     */
    public String getClusterId() {
        return clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
    }

    public ScheduledEvent withHypernodeId(String hypernodeId) {
        this.hypernodeId = hypernodeId;
        return this;
    }

    /**
     * **参数解释**: 超节点ID，可以从查询超节点列表接口的响应中获取。 **取值范围**: 不涉及。 
     * @return hypernodeId
     */
    public String getHypernodeId() {
        return hypernodeId;
    }

    public void setHypernodeId(String hypernodeId) {
        this.hypernodeId = hypernodeId;
    }

    public ScheduledEvent withNodeInfos(List<ScheduledEventNodeInfo> nodeInfos) {
        this.nodeInfos = nodeInfos;
        return this;
    }

    public ScheduledEvent addNodeInfosItem(ScheduledEventNodeInfo nodeInfosItem) {
        if (this.nodeInfos == null) {
            this.nodeInfos = new ArrayList<>();
        }
        this.nodeInfos.add(nodeInfosItem);
        return this;
    }

    public ScheduledEvent withNodeInfos(Consumer<List<ScheduledEventNodeInfo>> nodeInfosSetter) {
        if (this.nodeInfos == null) {
            this.nodeInfos = new ArrayList<>();
        }
        nodeInfosSetter.accept(this.nodeInfos);
        return this;
    }

    /**
     * **参数解释**: 计划事件节点信息列表。 **取值范围**: 不涉及。 
     * @return nodeInfos
     */
    public List<ScheduledEventNodeInfo> getNodeInfos() {
        return nodeInfos;
    }

    public void setNodeInfos(List<ScheduledEventNodeInfo> nodeInfos) {
        this.nodeInfos = nodeInfos;
    }

    public ScheduledEvent withDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * **参数解释**: 事件描述。 **取值范围**: 1~256个字符。 
     * @return description
     */
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ScheduledEvent that = (ScheduledEvent) obj;
        return Objects.equals(this.type, that.type) && Objects.equals(this.clusterId, that.clusterId)
            && Objects.equals(this.hypernodeId, that.hypernodeId) && Objects.equals(this.nodeInfos, that.nodeInfos)
            && Objects.equals(this.description, that.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, clusterId, hypernodeId, nodeInfos, description);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ScheduledEvent {\n");
        sb.append("    type: ").append(toIndentedString(type)).append("\n");
        sb.append("    clusterId: ").append(toIndentedString(clusterId)).append("\n");
        sb.append("    hypernodeId: ").append(toIndentedString(hypernodeId)).append("\n");
        sb.append("    nodeInfos: ").append(toIndentedString(nodeInfos)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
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
