package com.huaweicloud.sdk.ces.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * **参数解释**： 复合运算符。 **取值范围**: 当字段为空时，取值为**DEFAULT*** 枚举值： - AND：“与”运算。满足“全部”策略则发送告警。 - DEFAULT：“默认”运算。满足“任意”策略则发送告警。 - OR: 【已废弃】“或”运算。 
 */
public class CompositeOperator {

    /**
     * Enum OR for value: "OR"
     */
    public static final CompositeOperator OR = new CompositeOperator("OR");

    /**
     * Enum AND for value: "AND"
     */
    public static final CompositeOperator AND = new CompositeOperator("AND");

    /**
     * Enum DEFAULT for value: "DEFAULT"
     */
    public static final CompositeOperator DEFAULT = new CompositeOperator("DEFAULT");

    private static final Map<String, CompositeOperator> STATIC_FIELDS = createStaticFields();

    private static Map<String, CompositeOperator> createStaticFields() {
        Map<String, CompositeOperator> map = new HashMap<>();
        map.put("OR", OR);
        map.put("AND", AND);
        map.put("DEFAULT", DEFAULT);
        return Collections.unmodifiableMap(map);
    }

    private String value;

    CompositeOperator(String value) {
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
    public static CompositeOperator fromValue(String value) {
        if (value == null) {
            return null;
        }
        return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new CompositeOperator(value));
    }

    public static CompositeOperator valueOf(String value) {
        if (value == null) {
            return null;
        }
        return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
            .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof CompositeOperator) {
            return this.value.equals(((CompositeOperator) obj).value);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.value.hashCode();
    }
}
