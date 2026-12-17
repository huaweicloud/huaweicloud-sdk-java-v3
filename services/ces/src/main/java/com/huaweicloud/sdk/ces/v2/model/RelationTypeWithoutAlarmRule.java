package com.huaweicloud.sdk.ces.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * **参数解释**： 屏蔽告警通知的实现方式。 **约束限制**： 不涉及。 **取值范围**： - RESOURCE：通过资源屏蔽告警通知。 - RESOURCE_POLICY_NOTIFICATION：通过告警策略屏蔽告警通知。 - RESOURCE_POLICY_ALARM：（**已废弃**，不推荐使用）通过屏蔽告警计算来屏蔽告警通知。 - EVENT.SYS: 通过事件来屏蔽告警 **默认取值**： 不涉及。 
 */
public class RelationTypeWithoutAlarmRule {

    /**
     * Enum RESOURCE for value: "RESOURCE"
     */
    public static final RelationTypeWithoutAlarmRule RESOURCE = new RelationTypeWithoutAlarmRule("RESOURCE");

    /**
     * Enum RESOURCE_POLICY_NOTIFICATION for value: "RESOURCE_POLICY_NOTIFICATION"
     */
    public static final RelationTypeWithoutAlarmRule RESOURCE_POLICY_NOTIFICATION =
        new RelationTypeWithoutAlarmRule("RESOURCE_POLICY_NOTIFICATION");

    /**
     * Enum RESOURCE_POLICY_ALARM for value: "RESOURCE_POLICY_ALARM"
     */
    public static final RelationTypeWithoutAlarmRule RESOURCE_POLICY_ALARM =
        new RelationTypeWithoutAlarmRule("RESOURCE_POLICY_ALARM");

    /**
     * Enum EVENT_SYS for value: "EVENT.SYS"
     */
    public static final RelationTypeWithoutAlarmRule EVENT_SYS = new RelationTypeWithoutAlarmRule("EVENT.SYS");

    private static final Map<String, RelationTypeWithoutAlarmRule> STATIC_FIELDS = createStaticFields();

    private static Map<String, RelationTypeWithoutAlarmRule> createStaticFields() {
        Map<String, RelationTypeWithoutAlarmRule> map = new HashMap<>();
        map.put("RESOURCE", RESOURCE);
        map.put("RESOURCE_POLICY_NOTIFICATION", RESOURCE_POLICY_NOTIFICATION);
        map.put("RESOURCE_POLICY_ALARM", RESOURCE_POLICY_ALARM);
        map.put("EVENT.SYS", EVENT_SYS);
        return Collections.unmodifiableMap(map);
    }

    private String value;

    RelationTypeWithoutAlarmRule(String value) {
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
    public static RelationTypeWithoutAlarmRule fromValue(String value) {
        if (value == null) {
            return null;
        }
        return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new RelationTypeWithoutAlarmRule(value));
    }

    public static RelationTypeWithoutAlarmRule valueOf(String value) {
        if (value == null) {
            return null;
        }
        return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
            .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof RelationTypeWithoutAlarmRule) {
            return this.value.equals(((RelationTypeWithoutAlarmRule) obj).value);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.value.hashCode();
    }
}
