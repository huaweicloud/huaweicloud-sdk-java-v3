package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * **参数解释：** 用于模型名称转换的前缀配置。 
 */
public class CoreGatewayTargetInferenceProviderPrefix {

    /**
     * **参数解释：** 将前缀与模型名称分隔开的单个字符（例如'.'）。 **约束限制：** 不涉及。 **取值范围：** - '.': 用'.'分隔。 - '/': 用'/'分隔。 **默认取值：** 默认值为'.'。 
     */
    public static final class SeparatorEnum {

        /**
         * Enum PERIOD for value: "."
         */
        public static final SeparatorEnum PERIOD = new SeparatorEnum(".");

        /**
         * Enum SLASH for value: "/"
         */
        public static final SeparatorEnum SLASH = new SeparatorEnum("/");

        private static final Map<String, SeparatorEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, SeparatorEnum> createStaticFields() {
            Map<String, SeparatorEnum> map = new HashMap<>();
            map.put(".", PERIOD);
            map.put("/", SLASH);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        SeparatorEnum(String value) {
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
        public static SeparatorEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new SeparatorEnum(value));
        }

        public static SeparatorEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof SeparatorEnum) {
                return this.value.equals(((SeparatorEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "separator")

    private SeparatorEnum separator;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "strip")

    private Boolean strip;

    public CoreGatewayTargetInferenceProviderPrefix withSeparator(SeparatorEnum separator) {
        this.separator = separator;
        return this;
    }

    /**
     * **参数解释：** 将前缀与模型名称分隔开的单个字符（例如'.'）。 **约束限制：** 不涉及。 **取值范围：** - '.': 用'.'分隔。 - '/': 用'/'分隔。 **默认取值：** 默认值为'.'。 
     * @return separator
     */
    public SeparatorEnum getSeparator() {
        return separator;
    }

    public void setSeparator(SeparatorEnum separator) {
        this.separator = separator;
    }

    public CoreGatewayTargetInferenceProviderPrefix withStrip(Boolean strip) {
        this.strip = strip;
        return this;
    }

    /**
     * **参数解释：** 客户端是否可以省略模型ID中的提供者前缀。 **约束限制：** 不涉及。 **取值范围：** true: 网关将接受不带前缀的模型ID，并在转发给提供者之前恢复完整的带前缀形式。 false: 网关将仅接受带前缀的模型ID。 **默认取值：** false 
     * @return strip
     */
    public Boolean getStrip() {
        return strip;
    }

    public void setStrip(Boolean strip) {
        this.strip = strip;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CoreGatewayTargetInferenceProviderPrefix that = (CoreGatewayTargetInferenceProviderPrefix) obj;
        return Objects.equals(this.separator, that.separator) && Objects.equals(this.strip, that.strip);
    }

    @Override
    public int hashCode() {
        return Objects.hash(separator, strip);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CoreGatewayTargetInferenceProviderPrefix {\n");
        sb.append("    separator: ").append(toIndentedString(separator)).append("\n");
        sb.append("    strip: ").append(toIndentedString(strip)).append("\n");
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
