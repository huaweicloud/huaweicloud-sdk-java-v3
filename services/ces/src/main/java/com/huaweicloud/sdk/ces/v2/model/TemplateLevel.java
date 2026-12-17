package com.huaweicloud.sdk.ces.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * **参数解释**： 模板级别 **取值范围**： 枚举值，为空时代表非优选 - PREFERRED：优选 
 */
public class TemplateLevel {

    /**
     * Enum PREFERRED for value: "PREFERRED"
     */
    public static final TemplateLevel PREFERRED = new TemplateLevel("PREFERRED");

    private static final Map<String, TemplateLevel> STATIC_FIELDS = createStaticFields();

    private static Map<String, TemplateLevel> createStaticFields() {
        Map<String, TemplateLevel> map = new HashMap<>();
        map.put("PREFERRED", PREFERRED);
        return Collections.unmodifiableMap(map);
    }

    private String value;

    TemplateLevel(String value) {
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
    public static TemplateLevel fromValue(String value) {
        if (value == null) {
            return null;
        }
        return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new TemplateLevel(value));
    }

    public static TemplateLevel valueOf(String value) {
        if (value == null) {
            return null;
        }
        return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
            .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof TemplateLevel) {
            return this.value.equals(((TemplateLevel) obj).value);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.value.hashCode();
    }
}
