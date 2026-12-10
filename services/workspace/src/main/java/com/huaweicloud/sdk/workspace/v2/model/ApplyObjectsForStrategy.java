package com.huaweicloud.sdk.workspace.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * 辅助认证策略应用的用户/用户组信息。
 */
public class ApplyObjectsForStrategy {

    /**
     * 绑定对象类型枚举。 - USER：用户 - USER_GROUP：用户组 - ALL: 全部用户
     */
    public static final class ObjectTypeEnum {

        /**
         * Enum USER for value: "USER"
         */
        public static final ObjectTypeEnum USER = new ObjectTypeEnum("USER");

        /**
         * Enum USER_GROUP for value: "USER_GROUP"
         */
        public static final ObjectTypeEnum USER_GROUP = new ObjectTypeEnum("USER_GROUP");

        /**
         * Enum ALL for value: "ALL"
         */
        public static final ObjectTypeEnum ALL = new ObjectTypeEnum("ALL");

        private static final Map<String, ObjectTypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, ObjectTypeEnum> createStaticFields() {
            Map<String, ObjectTypeEnum> map = new HashMap<>();
            map.put("USER", USER);
            map.put("USER_GROUP", USER_GROUP);
            map.put("ALL", ALL);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        ObjectTypeEnum(String value) {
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
        public static ObjectTypeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new ObjectTypeEnum(value));
        }

        public static ObjectTypeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof ObjectTypeEnum) {
                return this.value.equals(((ObjectTypeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "object_type")

    private ObjectTypeEnum objectType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "object_id")

    private String objectId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "object_name")

    private String objectName;

    /**
     * 生效类型 - INCLUDE 白名单 - EXCLUDE 黑名单
     */
    public static final class EffectTypeEnum {

        /**
         * Enum INCLUDE for value: "INCLUDE"
         */
        public static final EffectTypeEnum INCLUDE = new EffectTypeEnum("INCLUDE");

        /**
         * Enum EXCLUDE for value: "EXCLUDE"
         */
        public static final EffectTypeEnum EXCLUDE = new EffectTypeEnum("EXCLUDE");

        private static final Map<String, EffectTypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, EffectTypeEnum> createStaticFields() {
            Map<String, EffectTypeEnum> map = new HashMap<>();
            map.put("INCLUDE", INCLUDE);
            map.put("EXCLUDE", EXCLUDE);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        EffectTypeEnum(String value) {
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
        public static EffectTypeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new EffectTypeEnum(value));
        }

        public static EffectTypeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof EffectTypeEnum) {
                return this.value.equals(((EffectTypeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "effect_type")

    private EffectTypeEnum effectType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "config_id")

    private String configId;

    public ApplyObjectsForStrategy withObjectType(ObjectTypeEnum objectType) {
        this.objectType = objectType;
        return this;
    }

    /**
     * 绑定对象类型枚举。 - USER：用户 - USER_GROUP：用户组 - ALL: 全部用户
     * @return objectType
     */
    public ObjectTypeEnum getObjectType() {
        return objectType;
    }

    public void setObjectType(ObjectTypeEnum objectType) {
        this.objectType = objectType;
    }

    public ApplyObjectsForStrategy withObjectId(String objectId) {
        this.objectId = objectId;
        return this;
    }

    /**
     * 用户/用户组id。
     * @return objectId
     */
    public String getObjectId() {
        return objectId;
    }

    public void setObjectId(String objectId) {
        this.objectId = objectId;
    }

    public ApplyObjectsForStrategy withObjectName(String objectName) {
        this.objectName = objectName;
        return this;
    }

    /**
     * 用户/用户组名称。
     * @return objectName
     */
    public String getObjectName() {
        return objectName;
    }

    public void setObjectName(String objectName) {
        this.objectName = objectName;
    }

    public ApplyObjectsForStrategy withEffectType(EffectTypeEnum effectType) {
        this.effectType = effectType;
        return this;
    }

    /**
     * 生效类型 - INCLUDE 白名单 - EXCLUDE 黑名单
     * @return effectType
     */
    public EffectTypeEnum getEffectType() {
        return effectType;
    }

    public void setEffectType(EffectTypeEnum effectType) {
        this.effectType = effectType;
    }

    public ApplyObjectsForStrategy withConfigId(String configId) {
        this.configId = configId;
        return this;
    }

    /**
     * 策略ID
     * @return configId
     */
    public String getConfigId() {
        return configId;
    }

    public void setConfigId(String configId) {
        this.configId = configId;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ApplyObjectsForStrategy that = (ApplyObjectsForStrategy) obj;
        return Objects.equals(this.objectType, that.objectType) && Objects.equals(this.objectId, that.objectId)
            && Objects.equals(this.objectName, that.objectName) && Objects.equals(this.effectType, that.effectType)
            && Objects.equals(this.configId, that.configId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(objectType, objectId, objectName, effectType, configId);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ApplyObjectsForStrategy {\n");
        sb.append("    objectType: ").append(toIndentedString(objectType)).append("\n");
        sb.append("    objectId: ").append(toIndentedString(objectId)).append("\n");
        sb.append("    objectName: ").append(toIndentedString(objectName)).append("\n");
        sb.append("    effectType: ").append(toIndentedString(effectType)).append("\n");
        sb.append("    configId: ").append(toIndentedString(configId)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces
     * (except the first line).
     */
    private String toIndentedString(java.lang.Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }

}
