package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * 算子参数的类型枚举，表示参数值的数据类型，枚举值： - INT - FLOAT - STRING - ENUM - LIST - BOOLEAN - LARGE_MODEL - OBS - LABEL_FILTER - DATASET - DYNAMIC_INPUT_LIST - PROMPT - OUTPUT_TASK_CATEGORY
 */
public class OperatorArgTypeEnum {

    /**
     * Enum INT for value: "INT"
     */
    public static final OperatorArgTypeEnum INT = new OperatorArgTypeEnum("INT");

    /**
     * Enum FLOAT for value: "FLOAT"
     */
    public static final OperatorArgTypeEnum FLOAT = new OperatorArgTypeEnum("FLOAT");

    /**
     * Enum STRING for value: "STRING"
     */
    public static final OperatorArgTypeEnum STRING = new OperatorArgTypeEnum("STRING");

    /**
     * Enum ENUM for value: "ENUM"
     */
    public static final OperatorArgTypeEnum ENUM = new OperatorArgTypeEnum("ENUM");

    /**
     * Enum LIST for value: "LIST"
     */
    public static final OperatorArgTypeEnum LIST = new OperatorArgTypeEnum("LIST");

    /**
     * Enum BOOLEAN for value: "BOOLEAN"
     */
    public static final OperatorArgTypeEnum BOOLEAN = new OperatorArgTypeEnum("BOOLEAN");

    /**
     * Enum LARGE_MODEL for value: "LARGE_MODEL"
     */
    public static final OperatorArgTypeEnum LARGE_MODEL = new OperatorArgTypeEnum("LARGE_MODEL");

    /**
     * Enum OBS for value: "OBS"
     */
    public static final OperatorArgTypeEnum OBS = new OperatorArgTypeEnum("OBS");

    /**
     * Enum LABEL_FILTER for value: "LABEL_FILTER"
     */
    public static final OperatorArgTypeEnum LABEL_FILTER = new OperatorArgTypeEnum("LABEL_FILTER");

    /**
     * Enum DATASET for value: "DATASET"
     */
    public static final OperatorArgTypeEnum DATASET = new OperatorArgTypeEnum("DATASET");

    /**
     * Enum DYNAMIC_INPUT_LIST for value: "DYNAMIC_INPUT_LIST"
     */
    public static final OperatorArgTypeEnum DYNAMIC_INPUT_LIST = new OperatorArgTypeEnum("DYNAMIC_INPUT_LIST");

    /**
     * Enum PROMPT for value: "PROMPT"
     */
    public static final OperatorArgTypeEnum PROMPT = new OperatorArgTypeEnum("PROMPT");

    /**
     * Enum OUTPUT_TASK_CATEGORY for value: "OUTPUT_TASK_CATEGORY"
     */
    public static final OperatorArgTypeEnum OUTPUT_TASK_CATEGORY = new OperatorArgTypeEnum("OUTPUT_TASK_CATEGORY");

    private static final Map<String, OperatorArgTypeEnum> STATIC_FIELDS = createStaticFields();

    private static Map<String, OperatorArgTypeEnum> createStaticFields() {
        Map<String, OperatorArgTypeEnum> map = new HashMap<>();
        map.put("INT", INT);
        map.put("FLOAT", FLOAT);
        map.put("STRING", STRING);
        map.put("ENUM", ENUM);
        map.put("LIST", LIST);
        map.put("BOOLEAN", BOOLEAN);
        map.put("LARGE_MODEL", LARGE_MODEL);
        map.put("OBS", OBS);
        map.put("LABEL_FILTER", LABEL_FILTER);
        map.put("DATASET", DATASET);
        map.put("DYNAMIC_INPUT_LIST", DYNAMIC_INPUT_LIST);
        map.put("PROMPT", PROMPT);
        map.put("OUTPUT_TASK_CATEGORY", OUTPUT_TASK_CATEGORY);
        return Collections.unmodifiableMap(map);
    }

    private String value;

    OperatorArgTypeEnum(String value) {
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
    public static OperatorArgTypeEnum fromValue(String value) {
        if (value == null) {
            return null;
        }
        return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new OperatorArgTypeEnum(value));
    }

    public static OperatorArgTypeEnum valueOf(String value) {
        if (value == null) {
            return null;
        }
        return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
            .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof OperatorArgTypeEnum) {
            return this.value.equals(((OperatorArgTypeEnum) obj).value);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.value.hashCode();
    }
}
