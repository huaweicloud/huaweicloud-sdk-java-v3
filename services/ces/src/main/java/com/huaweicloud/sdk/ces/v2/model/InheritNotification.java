package com.huaweicloud.sdk.ces.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * **参数解释**： 告警规则的通知是否继承资源分组的通知配置。 **约束限制**： 不涉及 **取值范围**： - inherit: 继承。关联创建的告警规则会继承资源分组的通知配置。 - no_inherit: 不继承。关联创建的告警规则不会继承资源分组的通知配置。 **默认取值**： 不涉及 
 */
public class InheritNotification {

    /**
     * Enum INHERIT for value: "inherit"
     */
    public static final InheritNotification INHERIT = new InheritNotification("inherit");

    /**
     * Enum NO_INHERIT for value: "no_inherit"
     */
    public static final InheritNotification NO_INHERIT = new InheritNotification("no_inherit");

    private static final Map<String, InheritNotification> STATIC_FIELDS = createStaticFields();

    private static Map<String, InheritNotification> createStaticFields() {
        Map<String, InheritNotification> map = new HashMap<>();
        map.put("inherit", INHERIT);
        map.put("no_inherit", NO_INHERIT);
        return Collections.unmodifiableMap(map);
    }

    private String value;

    InheritNotification(String value) {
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
    public static InheritNotification fromValue(String value) {
        if (value == null) {
            return null;
        }
        return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new InheritNotification(value));
    }

    public static InheritNotification valueOf(String value) {
        if (value == null) {
            return null;
        }
        return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
            .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof InheritNotification) {
            return this.value.equals(((InheritNotification) obj).value);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.value.hashCode();
    }
}
