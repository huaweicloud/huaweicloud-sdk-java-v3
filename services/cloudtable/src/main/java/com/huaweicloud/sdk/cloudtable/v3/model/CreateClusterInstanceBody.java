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
 * 创建集群时的实例配置。
 */
public class CreateClusterInstanceBody {

    /**
     * **参数解释**：节点类型。 **约束限制**：必选，不允许空白；取值随引擎不同，需与集群引擎匹配。 **取值范围**：hbase 取 hmaster、regionserver； - doris 与 starrocks 均取 frontend、backend； - clickhouse 取 server； 元数据节点取 zookeeper。 **默认取值**：不涉及。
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

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "instance_num")

    private Integer instanceNum;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "flavor")

    private String flavor;

    /**
     * **参数解释**：磁盘类型。 **约束限制**：条件必选，按节点类型与规格判定： HBase 的 hmaster 不需要设置该字段； ClickHouse 的 server 节点必须设置，缺失时返回 ClickHouse.4252（volume type is empty）； 命中免费规格的节点必须设置且取值固定，Doris 免费 frontend 要求 instance_num=3、volume_type=HIGH、volume_size=200， 不满足时返回 CloudTable.0255； 其余节点按该字段选择存储介质，取值与规格查询接口返回的 volume_type 一致。 **取值范围**：大写字母串，云盘取值 COMMON、HIGH、NORMALHIGH、ULTRAHIGH、EXTREMEHIGH。 **默认取值**：不涉及。
     */
    public static final class VolumeTypeEnum {

        /**
         * Enum COMMON for value: "COMMON"
         */
        public static final VolumeTypeEnum COMMON = new VolumeTypeEnum("COMMON");

        /**
         * Enum HIGH for value: "HIGH"
         */
        public static final VolumeTypeEnum HIGH = new VolumeTypeEnum("HIGH");

        /**
         * Enum NORMALHIGH for value: "NORMALHIGH"
         */
        public static final VolumeTypeEnum NORMALHIGH = new VolumeTypeEnum("NORMALHIGH");

        /**
         * Enum ULTRAHIGH for value: "ULTRAHIGH"
         */
        public static final VolumeTypeEnum ULTRAHIGH = new VolumeTypeEnum("ULTRAHIGH");

        /**
         * Enum EXTREMEHIGH for value: "EXTREMEHIGH"
         */
        public static final VolumeTypeEnum EXTREMEHIGH = new VolumeTypeEnum("EXTREMEHIGH");

        private static final Map<String, VolumeTypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, VolumeTypeEnum> createStaticFields() {
            Map<String, VolumeTypeEnum> map = new HashMap<>();
            map.put("COMMON", COMMON);
            map.put("HIGH", HIGH);
            map.put("NORMALHIGH", NORMALHIGH);
            map.put("ULTRAHIGH", ULTRAHIGH);
            map.put("EXTREMEHIGH", EXTREMEHIGH);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        VolumeTypeEnum(String value) {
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
        public static VolumeTypeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new VolumeTypeEnum(value));
        }

        public static VolumeTypeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof VolumeTypeEnum) {
                return this.value.equals(((VolumeTypeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "volume_type")

    private VolumeTypeEnum volumeType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "volume_size")

    private Integer volumeSize;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "flavor_type")

    private String flavorType;

    public CreateClusterInstanceBody withInstanceType(InstanceTypeEnum instanceType) {
        this.instanceType = instanceType;
        return this;
    }

    /**
     * **参数解释**：节点类型。 **约束限制**：必选，不允许空白；取值随引擎不同，需与集群引擎匹配。 **取值范围**：hbase 取 hmaster、regionserver； - doris 与 starrocks 均取 frontend、backend； - clickhouse 取 server； 元数据节点取 zookeeper。 **默认取值**：不涉及。
     * @return instanceType
     */
    public InstanceTypeEnum getInstanceType() {
        return instanceType;
    }

    public void setInstanceType(InstanceTypeEnum instanceType) {
        this.instanceType = instanceType;
    }

    public CreateClusterInstanceBody withInstanceNum(Integer instanceNum) {
        this.instanceNum = instanceNum;
        return this;
    }

    /**
     * **参数解释**：节点数量。 **约束限制**：必选，至少 1 个；具体上下限由所选引擎与节点类型决定，取值来源为规格查询接口返回的 instance_num_range。 创建时按引擎校验：Doris 与 StarRocks 的 FE、BE 下限为 3，Doris 的 BE 上限为 100，ClickHouse 的 server 下限为 2， 各引擎的上限受账号配额限制，可通过规格查询接口获取。 不同引擎对副本数有奇偶要求，不满足时创建失败。 **取值范围**：1-100，实际取值受上述引擎约束。 **默认取值**：不涉及。
     * minimum: 1
     * maximum: 100
     * @return instanceNum
     */
    public Integer getInstanceNum() {
        return instanceNum;
    }

    public void setInstanceNum(Integer instanceNum) {
        this.instanceNum = instanceNum;
    }

    public CreateClusterInstanceBody withFlavor(String flavor) {
        this.flavor = flavor;
        return this;
    }

    /**
     * **参数解释**：节点规格，例如 8U32G、16U64G。 **约束限制**：flavor_type 为 0（规格模式）时必填，需在所选引擎的规格清单内。 **取值范围**：形如 8U32G，由 CPU 核数加大写 U、内存大小加大写 G 组成，例如 8U32G、16U64G。 **默认取值**：不涉及。
     * @return flavor
     */
    public String getFlavor() {
        return flavor;
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }

    public CreateClusterInstanceBody withVolumeType(VolumeTypeEnum volumeType) {
        this.volumeType = volumeType;
        return this;
    }

    /**
     * **参数解释**：磁盘类型。 **约束限制**：条件必选，按节点类型与规格判定： HBase 的 hmaster 不需要设置该字段； ClickHouse 的 server 节点必须设置，缺失时返回 ClickHouse.4252（volume type is empty）； 命中免费规格的节点必须设置且取值固定，Doris 免费 frontend 要求 instance_num=3、volume_type=HIGH、volume_size=200， 不满足时返回 CloudTable.0255； 其余节点按该字段选择存储介质，取值与规格查询接口返回的 volume_type 一致。 **取值范围**：大写字母串，云盘取值 COMMON、HIGH、NORMALHIGH、ULTRAHIGH、EXTREMEHIGH。 **默认取值**：不涉及。
     * @return volumeType
     */
    public VolumeTypeEnum getVolumeType() {
        return volumeType;
    }

    public void setVolumeType(VolumeTypeEnum volumeType) {
        this.volumeType = volumeType;
    }

    public CreateClusterInstanceBody withVolumeSize(Integer volumeSize) {
        this.volumeSize = volumeSize;
        return this;
    }

    /**
     * **参数解释**：单节点磁盘大小，单位 GB。 **约束限制**：必填，且必须为 100 的整数倍。 创建时按引擎与节点类型校验上下限：Doris 与 StarRocks 的 FE 为 200-2000， Doris 的 BE 与 StarRocks 的 BE 均为 400 至账号配额上限，ClickHouse 的 server 不小于 500 且不超过账号配额上限， ClickHouse 的 zookeeper 不超过 1000，HBase 的 regionserver 不超过 30000； 超出范围时创建失败。 **取值范围**：1-30000，实际取值受上述引擎与节点类型约束。 **默认取值**：不涉及。
     * minimum: 1
     * maximum: 30000
     * @return volumeSize
     */
    public Integer getVolumeSize() {
        return volumeSize;
    }

    public void setVolumeSize(Integer volumeSize) {
        this.volumeSize = volumeSize;
    }

    public CreateClusterInstanceBody withFlavorType(String flavorType) {
        this.flavorType = flavorType;
        return this;
    }

    /**
     * **参数解释**：节点计费规格模式。 **约束限制**：可选。0 表示按规格（flavor）创建，1 表示按计算单元（CU）模式创建。 **取值范围**：0、1。 **默认取值**：0。
     * @return flavorType
     */
    public String getFlavorType() {
        return flavorType;
    }

    public void setFlavorType(String flavorType) {
        this.flavorType = flavorType;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CreateClusterInstanceBody that = (CreateClusterInstanceBody) obj;
        return Objects.equals(this.instanceType, that.instanceType)
            && Objects.equals(this.instanceNum, that.instanceNum) && Objects.equals(this.flavor, that.flavor)
            && Objects.equals(this.volumeType, that.volumeType) && Objects.equals(this.volumeSize, that.volumeSize)
            && Objects.equals(this.flavorType, that.flavorType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(instanceType, instanceNum, flavor, volumeType, volumeSize, flavorType);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CreateClusterInstanceBody {\n");
        sb.append("    instanceType: ").append(toIndentedString(instanceType)).append("\n");
        sb.append("    instanceNum: ").append(toIndentedString(instanceNum)).append("\n");
        sb.append("    flavor: ").append(toIndentedString(flavor)).append("\n");
        sb.append("    volumeType: ").append(toIndentedString(volumeType)).append("\n");
        sb.append("    volumeSize: ").append(toIndentedString(volumeSize)).append("\n");
        sb.append("    flavorType: ").append(toIndentedString(flavorType)).append("\n");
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
