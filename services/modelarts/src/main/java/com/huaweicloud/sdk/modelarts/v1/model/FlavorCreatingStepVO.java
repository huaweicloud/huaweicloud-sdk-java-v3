package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 支持按步长批量创建节点的信息。
 */
public class FlavorCreatingStepVO {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "displayInfo")

    private DisplayInfo displayInfo;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "step")

    private Integer step;

    /**
     * **参数解释**：批量类型。 **取值范围**：不涉及。
     */
    public static final class TypeEnum {

        /**
         * Enum RACK for value: "rack"
         */
        public static final TypeEnum RACK = new TypeEnum("rack");

        /**
         * Enum HYPERINSTANCE for value: "hyperinstance"
         */
        public static final TypeEnum HYPERINSTANCE = new TypeEnum("hyperinstance");

        /**
         * Enum EMPTY for value: ""
         */
        public static final TypeEnum EMPTY = new TypeEnum("");

        private static final Map<String, TypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, TypeEnum> createStaticFields() {
            Map<String, TypeEnum> map = new HashMap<>();
            map.put("rack", RACK);
            map.put("hyperinstance", HYPERINSTANCE);
            map.put("", EMPTY);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        TypeEnum(String value) {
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
        public static TypeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new TypeEnum(value));
        }

        public static TypeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof TypeEnum) {
                return this.value.equals(((TypeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "type")

    private TypeEnum type;

    public FlavorCreatingStepVO withDisplayInfo(DisplayInfo displayInfo) {
        this.displayInfo = displayInfo;
        return this;
    }

    public FlavorCreatingStepVO withDisplayInfo(Consumer<DisplayInfo> displayInfoSetter) {
        if (this.displayInfo == null) {
            this.displayInfo = new DisplayInfo();
            displayInfoSetter.accept(this.displayInfo);
        }

        return this;
    }

    /**
     * Get displayInfo
     * @return displayInfo
     */
    public DisplayInfo getDisplayInfo() {
        return displayInfo;
    }

    public void setDisplayInfo(DisplayInfo displayInfo) {
        this.displayInfo = displayInfo;
    }

    public FlavorCreatingStepVO withStep(Integer step) {
        this.step = step;
        return this;
    }

    /**
     * **参数解释**：步长。 **取值范围**：不涉及。
     * @return step
     */
    public Integer getStep() {
        return step;
    }

    public void setStep(Integer step) {
        this.step = step;
    }

    public FlavorCreatingStepVO withType(TypeEnum type) {
        this.type = type;
        return this;
    }

    /**
     * **参数解释**：批量类型。 **取值范围**：不涉及。
     * @return type
     */
    public TypeEnum getType() {
        return type;
    }

    public void setType(TypeEnum type) {
        this.type = type;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        FlavorCreatingStepVO that = (FlavorCreatingStepVO) obj;
        return Objects.equals(this.displayInfo, that.displayInfo) && Objects.equals(this.step, that.step)
            && Objects.equals(this.type, that.type);
    }

    @Override
    public int hashCode() {
        return Objects.hash(displayInfo, step, type);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class FlavorCreatingStepVO {\n");
        sb.append("    displayInfo: ").append(toIndentedString(displayInfo)).append("\n");
        sb.append("    step: ").append(toIndentedString(step)).append("\n");
        sb.append("    type: ").append(toIndentedString(type)).append("\n");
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
