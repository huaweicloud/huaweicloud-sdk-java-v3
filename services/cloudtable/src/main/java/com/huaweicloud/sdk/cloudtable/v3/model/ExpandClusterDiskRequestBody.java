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
 * **参数解释**：磁盘容量扩容请求体。 **约束限制**：instance_type 与 disk_size 必填；不支持 disk_num。 **取值范围**：见各属性说明。 **默认取值**：不涉及。
 */
public class ExpandClusterDiskRequestBody {

    /**
     * **参数解释**：扩容磁盘的节点类型。 **约束限制**：必填；取值大小写不敏感。HBase 集群仅 regionserver 支持磁盘容量扩容，hmaster 不支持。 **取值范围**：frontend、backend、regionserver、server、zookeeper。 **默认取值**：不涉及。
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
    @JsonProperty(value = "disk_size")

    private Integer diskSize;

    public ExpandClusterDiskRequestBody withInstanceType(InstanceTypeEnum instanceType) {
        this.instanceType = instanceType;
        return this;
    }

    /**
     * **参数解释**：扩容磁盘的节点类型。 **约束限制**：必填；取值大小写不敏感。HBase 集群仅 regionserver 支持磁盘容量扩容，hmaster 不支持。 **取值范围**：frontend、backend、regionserver、server、zookeeper。 **默认取值**：不涉及。
     * @return instanceType
     */
    public InstanceTypeEnum getInstanceType() {
        return instanceType;
    }

    public void setInstanceType(InstanceTypeEnum instanceType) {
        this.instanceType = instanceType;
    }

    public ExpandClusterDiskRequestBody withDiskSize(Integer diskSize) {
        this.diskSize = diskSize;
        return this;
    }

    /**
     * **参数解释**：扩容后的单盘容量，单位 GB。 **约束限制**：必填，必须大于当前单盘容量，且必须为 100 的整数倍（已开启增加磁盘能力的集群为 10 的整数倍）。 上限按节点类型区分：frontend 不超过 2000 GB，ClickHouse 的 zookeeper 不超过 1000 GB， HBase 的 regionserver 不超过 30000 GB，Doris 的 backend、StarRocks 的 backend、 ClickHouse 的 server 不超过账号对应的配额上限。 **取值范围**：1-30000，实际取值受上述引擎与节点类型约束。 **默认取值**：不涉及。
     * minimum: 1
     * maximum: 30000
     * @return diskSize
     */
    public Integer getDiskSize() {
        return diskSize;
    }

    public void setDiskSize(Integer diskSize) {
        this.diskSize = diskSize;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ExpandClusterDiskRequestBody that = (ExpandClusterDiskRequestBody) obj;
        return Objects.equals(this.instanceType, that.instanceType) && Objects.equals(this.diskSize, that.diskSize);
    }

    @Override
    public int hashCode() {
        return Objects.hash(instanceType, diskSize);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ExpandClusterDiskRequestBody {\n");
        sb.append("    instanceType: ").append(toIndentedString(instanceType)).append("\n");
        sb.append("    diskSize: ").append(toIndentedString(diskSize)).append("\n");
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
