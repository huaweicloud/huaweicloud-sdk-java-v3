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
 * feature_map 中单个键的定义。
 */
public class FeatureSpec {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "feature_key")

    private String featureKey;

    /**
     * **参数解释**：该键的必选性。 **约束限制**：不涉及。 **取值范围**：required（创建时必须传）、conditional（满足条件时必传）、optional（可选）。 **默认取值**：不涉及。
     */
    public static final class RequiredEnum {

        /**
         * Enum REQUIRED for value: "required"
         */
        public static final RequiredEnum REQUIRED = new RequiredEnum("required");

        /**
         * Enum CONDITIONAL for value: "conditional"
         */
        public static final RequiredEnum CONDITIONAL = new RequiredEnum("conditional");

        /**
         * Enum OPTIONAL for value: "optional"
         */
        public static final RequiredEnum OPTIONAL = new RequiredEnum("optional");

        private static final Map<String, RequiredEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, RequiredEnum> createStaticFields() {
            Map<String, RequiredEnum> map = new HashMap<>();
            map.put("required", REQUIRED);
            map.put("conditional", CONDITIONAL);
            map.put("optional", OPTIONAL);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        RequiredEnum(String value) {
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
        public static RequiredEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new RequiredEnum(value));
        }

        public static RequiredEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof RequiredEnum) {
                return this.value.equals(((RequiredEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "required")

    private RequiredEnum required;

    /**
     * **参数解释**：该键的取值类型。 **约束限制**：不涉及。 **取值范围**：enum（枚举）、boolean（布尔字符串）、string（自由字符串）、integer（整数字符串）。 **默认取值**：不涉及。
     */
    public static final class ValueTypeEnum {

        /**
         * Enum ENUM for value: "enum"
         */
        public static final ValueTypeEnum ENUM = new ValueTypeEnum("enum");

        /**
         * Enum BOOLEAN for value: "boolean"
         */
        public static final ValueTypeEnum BOOLEAN = new ValueTypeEnum("boolean");

        /**
         * Enum STRING for value: "string"
         */
        public static final ValueTypeEnum STRING = new ValueTypeEnum("string");

        /**
         * Enum INTEGER for value: "integer"
         */
        public static final ValueTypeEnum INTEGER = new ValueTypeEnum("integer");

        private static final Map<String, ValueTypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, ValueTypeEnum> createStaticFields() {
            Map<String, ValueTypeEnum> map = new HashMap<>();
            map.put("enum", ENUM);
            map.put("boolean", BOOLEAN);
            map.put("string", STRING);
            map.put("integer", INTEGER);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        ValueTypeEnum(String value) {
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
        public static ValueTypeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new ValueTypeEnum(value));
        }

        public static ValueTypeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof ValueTypeEnum) {
                return this.value.equals(((ValueTypeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "value_type")

    private ValueTypeEnum valueType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "allowed_values")

    private List<String> allowedValues = null;

    public FeatureSpec withFeatureKey(String featureKey) {
        this.featureKey = featureKey;
        return this;
    }

    /**
     * **参数解释**：feature_map 的键名。 **约束限制**：不涉及。 **取值范围**：长度 1-64 个字符。 **默认取值**：不涉及。
     * @return featureKey
     */
    public String getFeatureKey() {
        return featureKey;
    }

    public void setFeatureKey(String featureKey) {
        this.featureKey = featureKey;
    }

    public FeatureSpec withRequired(RequiredEnum required) {
        this.required = required;
        return this;
    }

    /**
     * **参数解释**：该键的必选性。 **约束限制**：不涉及。 **取值范围**：required（创建时必须传）、conditional（满足条件时必传）、optional（可选）。 **默认取值**：不涉及。
     * @return required
     */
    public RequiredEnum getRequired() {
        return required;
    }

    public void setRequired(RequiredEnum required) {
        this.required = required;
    }

    public FeatureSpec withValueType(ValueTypeEnum valueType) {
        this.valueType = valueType;
        return this;
    }

    /**
     * **参数解释**：该键的取值类型。 **约束限制**：不涉及。 **取值范围**：enum（枚举）、boolean（布尔字符串）、string（自由字符串）、integer（整数字符串）。 **默认取值**：不涉及。
     * @return valueType
     */
    public ValueTypeEnum getValueType() {
        return valueType;
    }

    public void setValueType(ValueTypeEnum valueType) {
        this.valueType = valueType;
    }

    public FeatureSpec withAllowedValues(List<String> allowedValues) {
        this.allowedValues = allowedValues;
        return this;
    }

    public FeatureSpec addAllowedValuesItem(String allowedValuesItem) {
        if (this.allowedValues == null) {
            this.allowedValues = new ArrayList<>();
        }
        this.allowedValues.add(allowedValuesItem);
        return this;
    }

    public FeatureSpec withAllowedValues(Consumer<List<String>> allowedValuesSetter) {
        if (this.allowedValues == null) {
            this.allowedValues = new ArrayList<>();
        }
        allowedValuesSetter.accept(this.allowedValues);
        return this;
    }

    /**
     * **参数解释**：value_type 为 enum 或 boolean 时的全部可选值。 **约束限制**：不涉及。 **取值范围**：数组元素个数 0-32；value_type 为 string 或 integer 时返回空数组。 **默认取值**：不涉及。
     * @return allowedValues
     */
    public List<String> getAllowedValues() {
        return allowedValues;
    }

    public void setAllowedValues(List<String> allowedValues) {
        this.allowedValues = allowedValues;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        FeatureSpec that = (FeatureSpec) obj;
        return Objects.equals(this.featureKey, that.featureKey) && Objects.equals(this.required, that.required)
            && Objects.equals(this.valueType, that.valueType) && Objects.equals(this.allowedValues, that.allowedValues);
    }

    @Override
    public int hashCode() {
        return Objects.hash(featureKey, required, valueType, allowedValues);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class FeatureSpec {\n");
        sb.append("    featureKey: ").append(toIndentedString(featureKey)).append("\n");
        sb.append("    required: ").append(toIndentedString(required)).append("\n");
        sb.append("    valueType: ").append(toIndentedString(valueType)).append("\n");
        sb.append("    allowedValues: ").append(toIndentedString(allowedValues)).append("\n");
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
