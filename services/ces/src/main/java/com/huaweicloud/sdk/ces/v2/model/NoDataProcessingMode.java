package com.huaweicloud.sdk.ces.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * **参数解释**： 指标无数据上报时无数据处理方法（替代原参数ignore_insufficient_data）。 **取值范围**： 枚举值 - NO_ACTION：不产生无数据告警 - SEND_NO_DATA_ALARM：产生无数据告警 - RECOVER_ALARM：视为恢复 
 */
public class NoDataProcessingMode {

    /**
     * Enum NO_ACTION for value: "NO_ACTION"
     */
    public static final NoDataProcessingMode NO_ACTION = new NoDataProcessingMode("NO_ACTION");

    /**
     * Enum SEND_NO_DATA_ALARM for value: "SEND_NO_DATA_ALARM"
     */
    public static final NoDataProcessingMode SEND_NO_DATA_ALARM = new NoDataProcessingMode("SEND_NO_DATA_ALARM");

    /**
     * Enum RECOVER_ALARM for value: "RECOVER_ALARM"
     */
    public static final NoDataProcessingMode RECOVER_ALARM = new NoDataProcessingMode("RECOVER_ALARM");

    private static final Map<String, NoDataProcessingMode> STATIC_FIELDS = createStaticFields();

    private static Map<String, NoDataProcessingMode> createStaticFields() {
        Map<String, NoDataProcessingMode> map = new HashMap<>();
        map.put("NO_ACTION", NO_ACTION);
        map.put("SEND_NO_DATA_ALARM", SEND_NO_DATA_ALARM);
        map.put("RECOVER_ALARM", RECOVER_ALARM);
        return Collections.unmodifiableMap(map);
    }

    private String value;

    NoDataProcessingMode(String value) {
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
    public static NoDataProcessingMode fromValue(String value) {
        if (value == null) {
            return null;
        }
        return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new NoDataProcessingMode(value));
    }

    public static NoDataProcessingMode valueOf(String value) {
        if (value == null) {
            return null;
        }
        return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
            .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof NoDataProcessingMode) {
            return this.value.equals(((NoDataProcessingMode) obj).value);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.value.hashCode();
    }
}
