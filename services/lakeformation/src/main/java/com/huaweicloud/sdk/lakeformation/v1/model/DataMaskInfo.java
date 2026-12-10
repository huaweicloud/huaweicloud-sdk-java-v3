package com.huaweicloud.sdk.lakeformation.v1.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * data mask info。
 */
public class DataMaskInfo {

    /**
     * data mask type：REDACT修订， HASH哈希加密，PARTIAL_MASK部分掩码，NULLIFY用NULL值替换原值，UNMASKED原样显示，DATA_ONLY_SHOW_YEAR仅显示日期字符串的年份部分，CUSTOM自定义脱敏规则。
     */
    public static final class DataMaskTypeEnum {

        /**
         * Enum REDACT for value: "REDACT"
         */
        public static final DataMaskTypeEnum REDACT = new DataMaskTypeEnum("REDACT");

        /**
         * Enum HASH for value: "HASH"
         */
        public static final DataMaskTypeEnum HASH = new DataMaskTypeEnum("HASH");

        /**
         * Enum PARTIAL_MASK for value: "PARTIAL_MASK"
         */
        public static final DataMaskTypeEnum PARTIAL_MASK = new DataMaskTypeEnum("PARTIAL_MASK");

        /**
         * Enum NULLIFY for value: "NULLIFY"
         */
        public static final DataMaskTypeEnum NULLIFY = new DataMaskTypeEnum("NULLIFY");

        /**
         * Enum UNMASKED for value: "UNMASKED"
         */
        public static final DataMaskTypeEnum UNMASKED = new DataMaskTypeEnum("UNMASKED");

        /**
         * Enum DATA_ONLY_SHOW_YEAR for value: "DATA_ONLY_SHOW_YEAR"
         */
        public static final DataMaskTypeEnum DATA_ONLY_SHOW_YEAR = new DataMaskTypeEnum("DATA_ONLY_SHOW_YEAR");

        /**
         * Enum CUSTOM for value: "CUSTOM"
         */
        public static final DataMaskTypeEnum CUSTOM = new DataMaskTypeEnum("CUSTOM");

        private static final Map<String, DataMaskTypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, DataMaskTypeEnum> createStaticFields() {
            Map<String, DataMaskTypeEnum> map = new HashMap<>();
            map.put("REDACT", REDACT);
            map.put("HASH", HASH);
            map.put("PARTIAL_MASK", PARTIAL_MASK);
            map.put("NULLIFY", NULLIFY);
            map.put("UNMASKED", UNMASKED);
            map.put("DATA_ONLY_SHOW_YEAR", DATA_ONLY_SHOW_YEAR);
            map.put("CUSTOM", CUSTOM);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        DataMaskTypeEnum(String value) {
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
        public static DataMaskTypeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new DataMaskTypeEnum(value));
        }

        public static DataMaskTypeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof DataMaskTypeEnum) {
                return this.value.equals(((DataMaskTypeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "data_mask_type")

    private DataMaskTypeEnum dataMaskType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "data_mask")

    private String dataMask;

    public DataMaskInfo withDataMaskType(DataMaskTypeEnum dataMaskType) {
        this.dataMaskType = dataMaskType;
        return this;
    }

    /**
     * data mask type：REDACT修订， HASH哈希加密，PARTIAL_MASK部分掩码，NULLIFY用NULL值替换原值，UNMASKED原样显示，DATA_ONLY_SHOW_YEAR仅显示日期字符串的年份部分，CUSTOM自定义脱敏规则。
     * @return dataMaskType
     */
    public DataMaskTypeEnum getDataMaskType() {
        return dataMaskType;
    }

    public void setDataMaskType(DataMaskTypeEnum dataMaskType) {
        this.dataMaskType = dataMaskType;
    }

    public DataMaskInfo withDataMask(String dataMask) {
        this.dataMask = dataMask;
        return this;
    }

    /**
     * 遮掩规则选项。
     * @return dataMask
     */
    public String getDataMask() {
        return dataMask;
    }

    public void setDataMask(String dataMask) {
        this.dataMask = dataMask;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DataMaskInfo that = (DataMaskInfo) obj;
        return Objects.equals(this.dataMaskType, that.dataMaskType) && Objects.equals(this.dataMask, that.dataMask);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dataMaskType, dataMask);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class DataMaskInfo {\n");
        sb.append("    dataMaskType: ").append(toIndentedString(dataMaskType)).append("\n");
        sb.append("    dataMask: ").append(toIndentedString(dataMask)).append("\n");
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
