package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * 超节点规格售卖状态： - obt: 公测，规格处于公测阶段。 - normal: 正常，规格对所有用户开放购买。 - sellout: 售罄，规格资源已售完，暂不可购买。 - abandon: 废弃，规格已废弃，不可购买。
 */
public class HypernodeTypeStatusEnum {

    /**
     * Enum OBT for value: "obt"
     */
    public static final HypernodeTypeStatusEnum OBT = new HypernodeTypeStatusEnum("obt");

    /**
     * Enum NORMAL for value: "normal"
     */
    public static final HypernodeTypeStatusEnum NORMAL = new HypernodeTypeStatusEnum("normal");

    /**
     * Enum SELLOUT for value: "sellout"
     */
    public static final HypernodeTypeStatusEnum SELLOUT = new HypernodeTypeStatusEnum("sellout");

    /**
     * Enum ABANDON for value: "abandon"
     */
    public static final HypernodeTypeStatusEnum ABANDON = new HypernodeTypeStatusEnum("abandon");

    private static final Map<String, HypernodeTypeStatusEnum> STATIC_FIELDS = createStaticFields();

    private static Map<String, HypernodeTypeStatusEnum> createStaticFields() {
        Map<String, HypernodeTypeStatusEnum> map = new HashMap<>();
        map.put("obt", OBT);
        map.put("normal", NORMAL);
        map.put("sellout", SELLOUT);
        map.put("abandon", ABANDON);
        return Collections.unmodifiableMap(map);
    }

    private String value;

    HypernodeTypeStatusEnum(String value) {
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
    public static HypernodeTypeStatusEnum fromValue(String value) {
        if (value == null) {
            return null;
        }
        return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new HypernodeTypeStatusEnum(value));
    }

    public static HypernodeTypeStatusEnum valueOf(String value) {
        if (value == null) {
            return null;
        }
        return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
            .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof HypernodeTypeStatusEnum) {
            return this.value.equals(((HypernodeTypeStatusEnum) obj).value);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.value.hashCode();
    }
}
