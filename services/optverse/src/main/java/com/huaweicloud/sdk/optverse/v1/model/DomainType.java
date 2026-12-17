package com.huaweicloud.sdk.optverse.v1.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * **参数解释**： 领域类型。 **约束限制**： 不涉及 **取值范围**： * production-planning：生产计划 * sequence-planning：生产排程 * vrp：运输计划 * optverse：通用数学规划 **默认取值**： optverse 
 */
public class DomainType {

    /**
     * Enum PRODUCTION_PLANNING for value: "production-planning"
     */
    public static final DomainType PRODUCTION_PLANNING = new DomainType("production-planning");

    /**
     * Enum SEQUENCE_PLANNING for value: "sequence-planning"
     */
    public static final DomainType SEQUENCE_PLANNING = new DomainType("sequence-planning");

    /**
     * Enum VRP for value: "vrp"
     */
    public static final DomainType VRP = new DomainType("vrp");

    /**
     * Enum OPTVERSE for value: "optverse"
     */
    public static final DomainType OPTVERSE = new DomainType("optverse");

    private static final Map<String, DomainType> STATIC_FIELDS = createStaticFields();

    private static Map<String, DomainType> createStaticFields() {
        Map<String, DomainType> map = new HashMap<>();
        map.put("production-planning", PRODUCTION_PLANNING);
        map.put("sequence-planning", SEQUENCE_PLANNING);
        map.put("vrp", VRP);
        map.put("optverse", OPTVERSE);
        return Collections.unmodifiableMap(map);
    }

    private String value;

    DomainType(String value) {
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
    public static DomainType fromValue(String value) {
        if (value == null) {
            return null;
        }
        return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new DomainType(value));
    }

    public static DomainType valueOf(String value) {
        if (value == null) {
            return null;
        }
        return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
            .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof DomainType) {
            return this.value.equals(((DomainType) obj).value);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.value.hashCode();
    }
}
