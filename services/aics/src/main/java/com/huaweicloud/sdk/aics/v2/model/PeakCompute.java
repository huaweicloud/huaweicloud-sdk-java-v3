package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * NPU峰值算力信息
 */
public class PeakCompute {

    /**
     * **参数解释**: 算力精度类型，用于标识算力值的计算精度。 **取值范围**:  - FP64: 双精度浮点。 - FP32: 单精度浮点。 - FP16: 半精度浮点。 - BF16: Bfloat16。 - FP8: 8位浮点 (E4M3/E5M2)。 - INT8: 8位整型。 - INT4: 4位整型。 
     */
    public static final class PrecisionEnum {

        /**
         * Enum FP64 for value: "FP64"
         */
        public static final PrecisionEnum FP64 = new PrecisionEnum("FP64");

        /**
         * Enum FP32 for value: "FP32"
         */
        public static final PrecisionEnum FP32 = new PrecisionEnum("FP32");

        /**
         * Enum FP16 for value: "FP16"
         */
        public static final PrecisionEnum FP16 = new PrecisionEnum("FP16");

        /**
         * Enum BF16 for value: "BF16"
         */
        public static final PrecisionEnum BF16 = new PrecisionEnum("BF16");

        /**
         * Enum FP8 for value: "FP8"
         */
        public static final PrecisionEnum FP8 = new PrecisionEnum("FP8");

        /**
         * Enum INT8 for value: "INT8"
         */
        public static final PrecisionEnum INT8 = new PrecisionEnum("INT8");

        /**
         * Enum INT4 for value: "INT4"
         */
        public static final PrecisionEnum INT4 = new PrecisionEnum("INT4");

        private static final Map<String, PrecisionEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, PrecisionEnum> createStaticFields() {
            Map<String, PrecisionEnum> map = new HashMap<>();
            map.put("FP64", FP64);
            map.put("FP32", FP32);
            map.put("FP16", FP16);
            map.put("BF16", BF16);
            map.put("FP8", FP8);
            map.put("INT8", INT8);
            map.put("INT4", INT4);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        PrecisionEnum(String value) {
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
        public static PrecisionEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new PrecisionEnum(value));
        }

        public static PrecisionEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof PrecisionEnum) {
                return this.value.equals(((PrecisionEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "precision")

    private PrecisionEnum precision;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "value")

    private Long value;

    /**
     * **参数解释**: 算力单位，用于标识算力值的计量单位。 **取值范围**:  - TFLOPS: 每秒万亿次浮点运算。 - PFLOPS: 每秒千万亿次浮点运算。 - TOPS: 每秒万亿次运算。 - POPS: 每秒千万亿次运算。 
     */
    public static final class UnitEnum {

        /**
         * Enum TFLOPS for value: "TFLOPS"
         */
        public static final UnitEnum TFLOPS = new UnitEnum("TFLOPS");

        /**
         * Enum PFLOPS for value: "PFLOPS"
         */
        public static final UnitEnum PFLOPS = new UnitEnum("PFLOPS");

        /**
         * Enum TOPS for value: "TOPS"
         */
        public static final UnitEnum TOPS = new UnitEnum("TOPS");

        /**
         * Enum POPS for value: "POPS"
         */
        public static final UnitEnum POPS = new UnitEnum("POPS");

        private static final Map<String, UnitEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, UnitEnum> createStaticFields() {
            Map<String, UnitEnum> map = new HashMap<>();
            map.put("TFLOPS", TFLOPS);
            map.put("PFLOPS", PFLOPS);
            map.put("TOPS", TOPS);
            map.put("POPS", POPS);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        UnitEnum(String value) {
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
        public static UnitEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new UnitEnum(value));
        }

        public static UnitEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof UnitEnum) {
                return this.value.equals(((UnitEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "unit")

    private UnitEnum unit;

    public PeakCompute withPrecision(PrecisionEnum precision) {
        this.precision = precision;
        return this;
    }

    /**
     * **参数解释**: 算力精度类型，用于标识算力值的计算精度。 **取值范围**:  - FP64: 双精度浮点。 - FP32: 单精度浮点。 - FP16: 半精度浮点。 - BF16: Bfloat16。 - FP8: 8位浮点 (E4M3/E5M2)。 - INT8: 8位整型。 - INT4: 4位整型。 
     * @return precision
     */
    public PrecisionEnum getPrecision() {
        return precision;
    }

    public void setPrecision(PrecisionEnum precision) {
        this.precision = precision;
    }

    public PeakCompute withValue(Long value) {
        this.value = value;
        return this;
    }

    /**
     * **参数解释**: 算力值，与精度和单位配合描述NPU的计算性能。 **取值范围**: 最小1，最大99999999。 
     * minimum: 1
     * maximum: 99999999
     * @return value
     */
    public Long getValue() {
        return value;
    }

    public void setValue(Long value) {
        this.value = value;
    }

    public PeakCompute withUnit(UnitEnum unit) {
        this.unit = unit;
        return this;
    }

    /**
     * **参数解释**: 算力单位，用于标识算力值的计量单位。 **取值范围**:  - TFLOPS: 每秒万亿次浮点运算。 - PFLOPS: 每秒千万亿次浮点运算。 - TOPS: 每秒万亿次运算。 - POPS: 每秒千万亿次运算。 
     * @return unit
     */
    public UnitEnum getUnit() {
        return unit;
    }

    public void setUnit(UnitEnum unit) {
        this.unit = unit;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PeakCompute that = (PeakCompute) obj;
        return Objects.equals(this.precision, that.precision) && Objects.equals(this.value, that.value)
            && Objects.equals(this.unit, that.unit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(precision, value, unit);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class PeakCompute {\n");
        sb.append("    precision: ").append(toIndentedString(precision)).append("\n");
        sb.append("    value: ").append(toIndentedString(value)).append("\n");
        sb.append("    unit: ").append(toIndentedString(unit)).append("\n");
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
