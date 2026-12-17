package com.huaweicloud.sdk.cc.v3.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * 中心网络ER实例状态，有效值： - AVAILABLE: 可用 - CREATING: 创建中 - UPDATING: 更新中 - DELETING: 删除中 - RECOVERING: 恢复中 - FAILED: 失败 - DELETED: 已删除
 */
public class CentralNetworkErInstanceStateEnum {

    /**
     * Enum AVAILABLE for value: "AVAILABLE"
     */
    public static final CentralNetworkErInstanceStateEnum AVAILABLE =
        new CentralNetworkErInstanceStateEnum("AVAILABLE");

    /**
     * Enum CREATING for value: "CREATING"
     */
    public static final CentralNetworkErInstanceStateEnum CREATING = new CentralNetworkErInstanceStateEnum("CREATING");

    /**
     * Enum UPDATING for value: "UPDATING"
     */
    public static final CentralNetworkErInstanceStateEnum UPDATING = new CentralNetworkErInstanceStateEnum("UPDATING");

    /**
     * Enum DELETING for value: "DELETING"
     */
    public static final CentralNetworkErInstanceStateEnum DELETING = new CentralNetworkErInstanceStateEnum("DELETING");

    /**
     * Enum RECOVERING for value: "RECOVERING"
     */
    public static final CentralNetworkErInstanceStateEnum RECOVERING =
        new CentralNetworkErInstanceStateEnum("RECOVERING");

    /**
     * Enum FAILED for value: "FAILED"
     */
    public static final CentralNetworkErInstanceStateEnum FAILED = new CentralNetworkErInstanceStateEnum("FAILED");

    /**
     * Enum DELETED for value: "DELETED"
     */
    public static final CentralNetworkErInstanceStateEnum DELETED = new CentralNetworkErInstanceStateEnum("DELETED");

    private static final Map<String, CentralNetworkErInstanceStateEnum> STATIC_FIELDS = createStaticFields();

    private static Map<String, CentralNetworkErInstanceStateEnum> createStaticFields() {
        Map<String, CentralNetworkErInstanceStateEnum> map = new HashMap<>();
        map.put("AVAILABLE", AVAILABLE);
        map.put("CREATING", CREATING);
        map.put("UPDATING", UPDATING);
        map.put("DELETING", DELETING);
        map.put("RECOVERING", RECOVERING);
        map.put("FAILED", FAILED);
        map.put("DELETED", DELETED);
        return Collections.unmodifiableMap(map);
    }

    private String value;

    CentralNetworkErInstanceStateEnum(String value) {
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
    public static CentralNetworkErInstanceStateEnum fromValue(String value) {
        if (value == null) {
            return null;
        }
        return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
            .orElse(new CentralNetworkErInstanceStateEnum(value));
    }

    public static CentralNetworkErInstanceStateEnum valueOf(String value) {
        if (value == null) {
            return null;
        }
        return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
            .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof CentralNetworkErInstanceStateEnum) {
            return this.value.equals(((CentralNetworkErInstanceStateEnum) obj).value);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.value.hashCode();
    }
}
