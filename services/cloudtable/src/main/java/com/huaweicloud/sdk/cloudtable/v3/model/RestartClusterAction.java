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
 * **参数解释**：重启动作对象。 **约束限制**：可选。不传或传空对象时按全量重启处理。 **取值范围**：对象，可为空对象，也可携带重启方式与目标节点类型。 **默认取值**：不涉及，未传入时按全量重启。
 */
public class RestartClusterAction {

    /**
     * **参数解释**：重启方式。 **约束限制**：可选。full_restart 一次性重启集群全部节点，期间集群不可用； rolling_restart 逐个重启 instance_type 指定类型的节点，重启期间其余节点继续提供读写。 各引擎支持情况：hbase、doris、starrocks、clickhouse 均支持 rolling_restart（注意与规格变更接口不同， - 规格变更时 clickhouse 不支持滚动重启）。 **取值范围**：full_restart（全量重启）、rolling_restart（滚动重启）。 **默认取值**：full_restart。
     */
    public static final class RestartModeEnum {

        /**
         * Enum FULL_RESTART for value: "full_restart"
         */
        public static final RestartModeEnum FULL_RESTART = new RestartModeEnum("full_restart");

        /**
         * Enum ROLLING_RESTART for value: "rolling_restart"
         */
        public static final RestartModeEnum ROLLING_RESTART = new RestartModeEnum("rolling_restart");

        private static final Map<String, RestartModeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, RestartModeEnum> createStaticFields() {
            Map<String, RestartModeEnum> map = new HashMap<>();
            map.put("full_restart", FULL_RESTART);
            map.put("rolling_restart", ROLLING_RESTART);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        RestartModeEnum(String value) {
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
        public static RestartModeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new RestartModeEnum(value));
        }

        public static RestartModeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof RestartModeEnum) {
                return this.value.equals(((RestartModeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "restart_mode")

    private RestartModeEnum restartMode;

    /**
     * **参数解释**：滚动重启的目标节点类型，只重启该类型的节点，不涉及其他类型。 **约束限制**：restart_mode 为 rolling_restart 时必填；为 full_restart 或不传时该字段被忽略。 **取值范围**：hbase 为 hmaster、regionserver；doris 与 starrocks 为 frontend、backend； clickhouse 为 server、zookeeper。 **默认取值**：不涉及。
     */
    public static final class InstanceTypeEnum {

        /**
         * Enum HMASTER for value: "hmaster"
         */
        public static final InstanceTypeEnum HMASTER = new InstanceTypeEnum("hmaster");

        /**
         * Enum REGIONSERVER for value: "regionserver"
         */
        public static final InstanceTypeEnum REGIONSERVER = new InstanceTypeEnum("regionserver");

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

        private static final Map<String, InstanceTypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, InstanceTypeEnum> createStaticFields() {
            Map<String, InstanceTypeEnum> map = new HashMap<>();
            map.put("hmaster", HMASTER);
            map.put("regionserver", REGIONSERVER);
            map.put("frontend", FRONTEND);
            map.put("backend", BACKEND);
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

    public RestartClusterAction withRestartMode(RestartModeEnum restartMode) {
        this.restartMode = restartMode;
        return this;
    }

    /**
     * **参数解释**：重启方式。 **约束限制**：可选。full_restart 一次性重启集群全部节点，期间集群不可用； rolling_restart 逐个重启 instance_type 指定类型的节点，重启期间其余节点继续提供读写。 各引擎支持情况：hbase、doris、starrocks、clickhouse 均支持 rolling_restart（注意与规格变更接口不同， - 规格变更时 clickhouse 不支持滚动重启）。 **取值范围**：full_restart（全量重启）、rolling_restart（滚动重启）。 **默认取值**：full_restart。
     * @return restartMode
     */
    public RestartModeEnum getRestartMode() {
        return restartMode;
    }

    public void setRestartMode(RestartModeEnum restartMode) {
        this.restartMode = restartMode;
    }

    public RestartClusterAction withInstanceType(InstanceTypeEnum instanceType) {
        this.instanceType = instanceType;
        return this;
    }

    /**
     * **参数解释**：滚动重启的目标节点类型，只重启该类型的节点，不涉及其他类型。 **约束限制**：restart_mode 为 rolling_restart 时必填；为 full_restart 或不传时该字段被忽略。 **取值范围**：hbase 为 hmaster、regionserver；doris 与 starrocks 为 frontend、backend； clickhouse 为 server、zookeeper。 **默认取值**：不涉及。
     * @return instanceType
     */
    public InstanceTypeEnum getInstanceType() {
        return instanceType;
    }

    public void setInstanceType(InstanceTypeEnum instanceType) {
        this.instanceType = instanceType;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RestartClusterAction that = (RestartClusterAction) obj;
        return Objects.equals(this.restartMode, that.restartMode)
            && Objects.equals(this.instanceType, that.instanceType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(restartMode, instanceType);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class RestartClusterAction {\n");
        sb.append("    restartMode: ").append(toIndentedString(restartMode)).append("\n");
        sb.append("    instanceType: ").append(toIndentedString(instanceType)).append("\n");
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
