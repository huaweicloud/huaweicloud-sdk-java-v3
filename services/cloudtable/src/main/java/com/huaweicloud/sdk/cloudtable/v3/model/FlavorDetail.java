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
 * 规格详情，字段与创建集群请求中的节点配置对应。
 */
public class FlavorDetail {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "flavor")

    private String flavor;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cpu")

    private Integer cpu;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "memory_gb")

    private Integer memoryGb;

    /**
     * **参数解释**：存储类型，对应页面上的存储类型选项，与创建集群请求中 feature_map.flavor_disk_type 取值一致。 **约束限制**：不涉及。 **取值范围**：evs_type（云存储）。 **默认取值**：不涉及。
     */
    public static final class FlavorDiskTypeEnum {

        /**
         * Enum EVS_TYPE for value: "evs_type"
         */
        public static final FlavorDiskTypeEnum EVS_TYPE = new FlavorDiskTypeEnum("evs_type");

        private static final Map<String, FlavorDiskTypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, FlavorDiskTypeEnum> createStaticFields() {
            Map<String, FlavorDiskTypeEnum> map = new HashMap<>();
            map.put("evs_type", EVS_TYPE);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        FlavorDiskTypeEnum(String value) {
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
        public static FlavorDiskTypeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new FlavorDiskTypeEnum(value));
        }

        public static FlavorDiskTypeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof FlavorDiskTypeEnum) {
                return this.value.equals(((FlavorDiskTypeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "flavor_disk_type")

    private FlavorDiskTypeEnum flavorDiskType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "volume_size_range")

    private String volumeSizeRange;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "az_status")

    private List<Map<String, String>> azStatus = null;

    public FlavorDetail withFlavor(String flavor) {
        this.flavor = flavor;
        return this;
    }

    /**
     * **参数解释**：节点规格，与创建集群请求中 cluster_instance_info.flavor 取值一致，可直接展示，例如 8U32G 表示 8 核 32 GB。 **约束限制**：不涉及。 **取值范围**：长度 1-64 个字符，只允许字母与数字。 **默认取值**：不涉及。
     * @return flavor
     */
    public String getFlavor() {
        return flavor;
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }

    public FlavorDetail withCpu(Integer cpu) {
        this.cpu = cpu;
        return this;
    }

    /**
     * **参数解释**：vCPU 核数，用于按规格大小排序或筛选。 **约束限制**：不涉及。 **取值范围**：1-1024。 **默认取值**：不涉及。
     * minimum: 1
     * maximum: 1024
     * @return cpu
     */
    public Integer getCpu() {
        return cpu;
    }

    public void setCpu(Integer cpu) {
        this.cpu = cpu;
    }

    public FlavorDetail withMemoryGb(Integer memoryGb) {
        this.memoryGb = memoryGb;
        return this;
    }

    /**
     * **参数解释**：内存大小，单位 GB，与 cpu 共同构成 flavor。 **约束限制**：不涉及。 **取值范围**：1-8192。 **默认取值**：不涉及。
     * minimum: 1
     * maximum: 8192
     * @return memoryGb
     */
    public Integer getMemoryGb() {
        return memoryGb;
    }

    public void setMemoryGb(Integer memoryGb) {
        this.memoryGb = memoryGb;
    }

    public FlavorDetail withFlavorDiskType(FlavorDiskTypeEnum flavorDiskType) {
        this.flavorDiskType = flavorDiskType;
        return this;
    }

    /**
     * **参数解释**：存储类型，对应页面上的存储类型选项，与创建集群请求中 feature_map.flavor_disk_type 取值一致。 **约束限制**：不涉及。 **取值范围**：evs_type（云存储）。 **默认取值**：不涉及。
     * @return flavorDiskType
     */
    public FlavorDiskTypeEnum getFlavorDiskType() {
        return flavorDiskType;
    }

    public void setFlavorDiskType(FlavorDiskTypeEnum flavorDiskType) {
        this.flavorDiskType = flavorDiskType;
    }

    public FlavorDetail withVolumeSizeRange(String volumeSizeRange) {
        this.volumeSizeRange = volumeSizeRange;
        return this;
    }

    /**
     * **参数解释**：单节点磁盘容量的可选范围，单位 GB，与创建集群请求中 cluster_instance_info.volume_size 对应。 **约束限制**：不涉及。规格在该区间内自由取值。 **取值范围**：形如 40-32000 的区间字符串。 **默认取值**：不涉及。
     * @return volumeSizeRange
     */
    public String getVolumeSizeRange() {
        return volumeSizeRange;
    }

    public void setVolumeSizeRange(String volumeSizeRange) {
        this.volumeSizeRange = volumeSizeRange;
    }

    public FlavorDetail withAzStatus(List<Map<String, String>> azStatus) {
        this.azStatus = azStatus;
        return this;
    }

    public FlavorDetail addAzStatusItem(Map<String, String> azStatusItem) {
        if (this.azStatus == null) {
            this.azStatus = new ArrayList<>();
        }
        this.azStatus.add(azStatusItem);
        return this;
    }

    public FlavorDetail withAzStatus(Consumer<List<Map<String, String>>> azStatusSetter) {
        if (this.azStatus == null) {
            this.azStatus = new ArrayList<>();
        }
        azStatusSetter.accept(this.azStatus);
        return this;
    }

    /**
     * **参数解释**：该规格在本区域各可用区的售卖状态，每个元素是以可用区编码为键、售卖状态为值的对象。 **约束限制**：不涉及。数组覆盖本区域全部可用区，未返回该规格的可用区状态为 sellout。 **取值范围**：数组元素个数 1-64；值取 normal（可售）、sellout（当前不可售）。 **默认取值**：不涉及。
     * @return azStatus
     */
    public List<Map<String, String>> getAzStatus() {
        return azStatus;
    }

    public void setAzStatus(List<Map<String, String>> azStatus) {
        this.azStatus = azStatus;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        FlavorDetail that = (FlavorDetail) obj;
        return Objects.equals(this.flavor, that.flavor) && Objects.equals(this.cpu, that.cpu)
            && Objects.equals(this.memoryGb, that.memoryGb) && Objects.equals(this.flavorDiskType, that.flavorDiskType)
            && Objects.equals(this.volumeSizeRange, that.volumeSizeRange)
            && Objects.equals(this.azStatus, that.azStatus);
    }

    @Override
    public int hashCode() {
        return Objects.hash(flavor, cpu, memoryGb, flavorDiskType, volumeSizeRange, azStatus);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class FlavorDetail {\n");
        sb.append("    flavor: ").append(toIndentedString(flavor)).append("\n");
        sb.append("    cpu: ").append(toIndentedString(cpu)).append("\n");
        sb.append("    memoryGb: ").append(toIndentedString(memoryGb)).append("\n");
        sb.append("    flavorDiskType: ").append(toIndentedString(flavorDiskType)).append("\n");
        sb.append("    volumeSizeRange: ").append(toIndentedString(volumeSizeRange)).append("\n");
        sb.append("    azStatus: ").append(toIndentedString(azStatus)).append("\n");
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
