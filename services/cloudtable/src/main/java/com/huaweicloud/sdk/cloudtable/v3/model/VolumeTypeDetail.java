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
 * 磁盘类型及其在各可用区的售卖状态。
 */
public class VolumeTypeDetail {

    /**
     * **参数解释**：磁盘类型，与创建集群请求中 cluster_instance_info.volume_type 取值一致。 **约束限制**：不涉及。 **取值范围**：COMMON（普通IO）、HIGH（高IO）、NORMALHIGH（通用型SSD）、ULTRAHIGH（超高IO）、EXTREMEHIGH（极速型SSD）。 **默认取值**：不涉及。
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
    @JsonProperty(value = "az_status")

    private List<Map<String, String>> azStatus = null;

    public VolumeTypeDetail withVolumeType(VolumeTypeEnum volumeType) {
        this.volumeType = volumeType;
        return this;
    }

    /**
     * **参数解释**：磁盘类型，与创建集群请求中 cluster_instance_info.volume_type 取值一致。 **约束限制**：不涉及。 **取值范围**：COMMON（普通IO）、HIGH（高IO）、NORMALHIGH（通用型SSD）、ULTRAHIGH（超高IO）、EXTREMEHIGH（极速型SSD）。 **默认取值**：不涉及。
     * @return volumeType
     */
    public VolumeTypeEnum getVolumeType() {
        return volumeType;
    }

    public void setVolumeType(VolumeTypeEnum volumeType) {
        this.volumeType = volumeType;
    }

    public VolumeTypeDetail withAzStatus(List<Map<String, String>> azStatus) {
        this.azStatus = azStatus;
        return this;
    }

    public VolumeTypeDetail addAzStatusItem(Map<String, String> azStatusItem) {
        if (this.azStatus == null) {
            this.azStatus = new ArrayList<>();
        }
        this.azStatus.add(azStatusItem);
        return this;
    }

    public VolumeTypeDetail withAzStatus(Consumer<List<Map<String, String>>> azStatusSetter) {
        if (this.azStatus == null) {
            this.azStatus = new ArrayList<>();
        }
        azStatusSetter.accept(this.azStatus);
        return this;
    }

    /**
     * **参数解释**：该磁盘类型在本区域各可用区的售卖状态，每个元素是以可用区编码为键、售卖状态为值的对象。 **约束限制**：不涉及。数组覆盖本区域全部可用区，不支持该磁盘类型的可用区状态为 sellout。 **取值范围**：数组元素个数 1-64；值取 normal（可售）、sellout（当前不可售）。 **默认取值**：不涉及。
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
        VolumeTypeDetail that = (VolumeTypeDetail) obj;
        return Objects.equals(this.volumeType, that.volumeType) && Objects.equals(this.azStatus, that.azStatus);
    }

    @Override
    public int hashCode() {
        return Objects.hash(volumeType, azStatus);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class VolumeTypeDetail {\n");
        sb.append("    volumeType: ").append(toIndentedString(volumeType)).append("\n");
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
