package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * **参数解释**: CPU架构类型。 **取值范围**:  cpu架构类型枚举值：ARM。 
 */
public class ArchEnum {

    /**
     * Enum ARM for value: "ARM"
     */
    public static final ArchEnum ARM = new ArchEnum("ARM");

    private static final Map<String, ArchEnum> STATIC_FIELDS = createStaticFields();

    private static Map<String, ArchEnum> createStaticFields() {
        Map<String, ArchEnum> map = new HashMap<>();
        map.put("ARM", ARM);
        return Collections.unmodifiableMap(map);
    }

    private String value;

    ArchEnum(String value) {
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
    public static ArchEnum fromValue(String value) {
        if (value == null) {
            return null;
        }
        return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new ArchEnum(value));
    }

    public static ArchEnum valueOf(String value) {
        if (value == null) {
            return null;
        }
        return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
            .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof ArchEnum) {
            return this.value.equals(((ArchEnum) obj).value);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.value.hashCode();
    }
}
