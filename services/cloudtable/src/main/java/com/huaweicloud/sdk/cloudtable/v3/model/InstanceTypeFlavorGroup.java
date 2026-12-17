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
 * 某一种节点类型下的规格与磁盘类型。
 */
public class InstanceTypeFlavorGroup {

    /**
     * **参数解释**：节点类型，与创建集群请求中 cluster_instance_info.instance_type 取值一致。 **约束限制**：不涉及。 **取值范围**：hbase 为 hmaster、regionserver；doris 与 starrocks 为 frontend、backend； clickhouse 为 server、zookeeper。 **默认取值**：不涉及。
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
    @JsonProperty(value = "instance_num_range")

    private String instanceNumRange;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "volume_types")

    private List<VolumeTypeDetail> volumeTypes = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "flavors")

    private List<FlavorDetail> flavors = null;

    public InstanceTypeFlavorGroup withInstanceType(InstanceTypeEnum instanceType) {
        this.instanceType = instanceType;
        return this;
    }

    /**
     * **参数解释**：节点类型，与创建集群请求中 cluster_instance_info.instance_type 取值一致。 **约束限制**：不涉及。 **取值范围**：hbase 为 hmaster、regionserver；doris 与 starrocks 为 frontend、backend； clickhouse 为 server、zookeeper。 **默认取值**：不涉及。
     * @return instanceType
     */
    public InstanceTypeEnum getInstanceType() {
        return instanceType;
    }

    public void setInstanceType(InstanceTypeEnum instanceType) {
        this.instanceType = instanceType;
    }

    public InstanceTypeFlavorGroup withInstanceNumRange(String instanceNumRange) {
        this.instanceNumRange = instanceNumRange;
        return this;
    }

    /**
     * **参数解释**：该节点类型可创建的节点数量范围，与创建集群请求中 cluster_instance_info.instance_num 对应。 **约束限制**：不涉及。范围由引擎的副本与集群规模规则决定，实际可创建数量还受租户配额限制。 **取值范围**：形如 3-100 的区间字符串。 **默认取值**：不涉及。
     * @return instanceNumRange
     */
    public String getInstanceNumRange() {
        return instanceNumRange;
    }

    public void setInstanceNumRange(String instanceNumRange) {
        this.instanceNumRange = instanceNumRange;
    }

    public InstanceTypeFlavorGroup withVolumeTypes(List<VolumeTypeDetail> volumeTypes) {
        this.volumeTypes = volumeTypes;
        return this;
    }

    public InstanceTypeFlavorGroup addVolumeTypesItem(VolumeTypeDetail volumeTypesItem) {
        if (this.volumeTypes == null) {
            this.volumeTypes = new ArrayList<>();
        }
        this.volumeTypes.add(volumeTypesItem);
        return this;
    }

    public InstanceTypeFlavorGroup withVolumeTypes(Consumer<List<VolumeTypeDetail>> volumeTypesSetter) {
        if (this.volumeTypes == null) {
            this.volumeTypes = new ArrayList<>();
        }
        volumeTypesSetter.accept(this.volumeTypes);
        return this;
    }

    /**
     * **参数解释**：该节点类型可选的磁盘类型列表，每种类型带有各可用区的售卖状态。 **约束限制**：不涉及。不同节点类型可选的磁盘类型可能不同，例如 clickhouse 的 zookeeper 节点仅支持部分磁盘类型。 **取值范围**：数组元素个数 0-32。 **默认取值**：不涉及，无可用磁盘类型时返回空数组。
     * @return volumeTypes
     */
    public List<VolumeTypeDetail> getVolumeTypes() {
        return volumeTypes;
    }

    public void setVolumeTypes(List<VolumeTypeDetail> volumeTypes) {
        this.volumeTypes = volumeTypes;
    }

    public InstanceTypeFlavorGroup withFlavors(List<FlavorDetail> flavors) {
        this.flavors = flavors;
        return this;
    }

    public InstanceTypeFlavorGroup addFlavorsItem(FlavorDetail flavorsItem) {
        if (this.flavors == null) {
            this.flavors = new ArrayList<>();
        }
        this.flavors.add(flavorsItem);
        return this;
    }

    public InstanceTypeFlavorGroup withFlavors(Consumer<List<FlavorDetail>> flavorsSetter) {
        if (this.flavors == null) {
            this.flavors = new ArrayList<>();
        }
        flavorsSetter.accept(this.flavors);
        return this;
    }

    /**
     * **参数解释**：该节点类型下的规格列表。 **约束限制**：不涉及。 **取值范围**：数组元素个数 0-1024。 **默认取值**：不涉及。
     * @return flavors
     */
    public List<FlavorDetail> getFlavors() {
        return flavors;
    }

    public void setFlavors(List<FlavorDetail> flavors) {
        this.flavors = flavors;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        InstanceTypeFlavorGroup that = (InstanceTypeFlavorGroup) obj;
        return Objects.equals(this.instanceType, that.instanceType)
            && Objects.equals(this.instanceNumRange, that.instanceNumRange)
            && Objects.equals(this.volumeTypes, that.volumeTypes) && Objects.equals(this.flavors, that.flavors);
    }

    @Override
    public int hashCode() {
        return Objects.hash(instanceType, instanceNumRange, volumeTypes, flavors);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class InstanceTypeFlavorGroup {\n");
        sb.append("    instanceType: ").append(toIndentedString(instanceType)).append("\n");
        sb.append("    instanceNumRange: ").append(toIndentedString(instanceNumRange)).append("\n");
        sb.append("    volumeTypes: ").append(toIndentedString(volumeTypes)).append("\n");
        sb.append("    flavors: ").append(toIndentedString(flavors)).append("\n");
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
