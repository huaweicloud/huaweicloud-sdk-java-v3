package com.huaweicloud.sdk.ces.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * **参数解释**： 告警类型。 **取值范围**： 枚举值。 - metric：指标。 - event：事件。 - availability：可用性。 - wan：广域网质量。 - website：站点监控。 
 */
public class RuleTypeResp {

    /**
     * Enum METRIC for value: "metric"
     */
    public static final RuleTypeResp METRIC = new RuleTypeResp("metric");

    /**
     * Enum EVENT for value: "event"
     */
    public static final RuleTypeResp EVENT = new RuleTypeResp("event");

    /**
     * Enum AVAILABILITY for value: "availability"
     */
    public static final RuleTypeResp AVAILABILITY = new RuleTypeResp("availability");

    /**
     * Enum WAN for value: "wan"
     */
    public static final RuleTypeResp WAN = new RuleTypeResp("wan");

    /**
     * Enum WEBSITE for value: "website"
     */
    public static final RuleTypeResp WEBSITE = new RuleTypeResp("website");

    private static final Map<String, RuleTypeResp> STATIC_FIELDS = createStaticFields();

    private static Map<String, RuleTypeResp> createStaticFields() {
        Map<String, RuleTypeResp> map = new HashMap<>();
        map.put("metric", METRIC);
        map.put("event", EVENT);
        map.put("availability", AVAILABILITY);
        map.put("wan", WAN);
        map.put("website", WEBSITE);
        return Collections.unmodifiableMap(map);
    }

    private String value;

    RuleTypeResp(String value) {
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
    public static RuleTypeResp fromValue(String value) {
        if (value == null) {
            return null;
        }
        return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new RuleTypeResp(value));
    }

    public static RuleTypeResp valueOf(String value) {
        if (value == null) {
            return null;
        }
        return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
            .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof RuleTypeResp) {
            return this.value.equals(((RuleTypeResp) obj).value);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.value.hashCode();
    }
}
