package com.huaweicloud.sdk.ces.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * **参数解释**： 告警类型。 **约束限制**： 不涉及。 **取值范围**： 枚举值。 - metric：指标。 - event：事件。 - availability：可用性。 - wan：广域网质量。 - website：站点监控。 **默认取值**： 不涉及。 
 */
public class RuleType {

    /**
     * Enum METRIC for value: "metric"
     */
    public static final RuleType METRIC = new RuleType("metric");

    /**
     * Enum EVENT for value: "event"
     */
    public static final RuleType EVENT = new RuleType("event");

    /**
     * Enum AVAILABILITY for value: "availability"
     */
    public static final RuleType AVAILABILITY = new RuleType("availability");

    /**
     * Enum WAN for value: "wan"
     */
    public static final RuleType WAN = new RuleType("wan");

    /**
     * Enum WEBSITE for value: "website"
     */
    public static final RuleType WEBSITE = new RuleType("website");

    private static final Map<String, RuleType> STATIC_FIELDS = createStaticFields();

    private static Map<String, RuleType> createStaticFields() {
        Map<String, RuleType> map = new HashMap<>();
        map.put("metric", METRIC);
        map.put("event", EVENT);
        map.put("availability", AVAILABILITY);
        map.put("wan", WAN);
        map.put("website", WEBSITE);
        return Collections.unmodifiableMap(map);
    }

    private String value;

    RuleType(String value) {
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
    public static RuleType fromValue(String value) {
        if (value == null) {
            return null;
        }
        return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new RuleType(value));
    }

    public static RuleType valueOf(String value) {
        if (value == null) {
            return null;
        }
        return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
            .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof RuleType) {
            return this.value.equals(((RuleType) obj).value);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.value.hashCode();
    }
}
