package com.huaweicloud.sdk.ces.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * **参数解释**： 资源层级。 **取值范围**： - product：云产品。 - dimension：子维度。 
 */
public class ResourceLevelResp {

    /**
     * Enum PRODUCT for value: "product"
     */
    public static final ResourceLevelResp PRODUCT = new ResourceLevelResp("product");

    /**
     * Enum DIMENSION for value: "dimension"
     */
    public static final ResourceLevelResp DIMENSION = new ResourceLevelResp("dimension");

    private static final Map<String, ResourceLevelResp> STATIC_FIELDS = createStaticFields();

    private static Map<String, ResourceLevelResp> createStaticFields() {
        Map<String, ResourceLevelResp> map = new HashMap<>();
        map.put("product", PRODUCT);
        map.put("dimension", DIMENSION);
        return Collections.unmodifiableMap(map);
    }

    private String value;

    ResourceLevelResp(String value) {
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
    public static ResourceLevelResp fromValue(String value) {
        if (value == null) {
            return null;
        }
        return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new ResourceLevelResp(value));
    }

    public static ResourceLevelResp valueOf(String value) {
        if (value == null) {
            return null;
        }
        return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
            .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof ResourceLevelResp) {
            return this.value.equals(((ResourceLevelResp) obj).value);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.value.hashCode();
    }
}
