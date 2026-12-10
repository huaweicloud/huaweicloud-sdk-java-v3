package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * **参数解释**: 规格代次，表示超节点、节点的芯片代次。 **取值范围**:  规格（芯片）代次枚举值：A5（Ascend5）。 
 */
public class GenerationEnum {

    /**
     * Enum A5 for value: "A5"
     */
    public static final GenerationEnum A5 = new GenerationEnum("A5");

    private static final Map<String, GenerationEnum> STATIC_FIELDS = createStaticFields();

    private static Map<String, GenerationEnum> createStaticFields() {
        Map<String, GenerationEnum> map = new HashMap<>();
        map.put("A5", A5);
        return Collections.unmodifiableMap(map);
    }

    private String value;

    GenerationEnum(String value) {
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
    public static GenerationEnum fromValue(String value) {
        if (value == null) {
            return null;
        }
        return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new GenerationEnum(value));
    }

    public static GenerationEnum valueOf(String value) {
        if (value == null) {
            return null;
        }
        return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
            .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof GenerationEnum) {
            return this.value.equals(((GenerationEnum) obj).value);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.value.hashCode();
    }
}
