package com.huaweicloud.sdk.cloudtable.v3.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * 集群内核引擎。
 */
public class Datastore {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "version")

    private String version;

    /**
     * **参数解释**：集群数据库类型。 **约束限制**：必选，不允许空白；决定 feature_map 与 cluster_instance_info 中可用的属性与角色。 **取值范围**：hbase、doris、clickhouse、starrocks。 **默认取值**：不涉及。
     */
    public static final class TypeEnum {

        /**
         * Enum DORIS for value: "doris"
         */
        public static final TypeEnum DORIS = new TypeEnum("doris");

        /**
         * Enum HBASE for value: "hbase"
         */
        public static final TypeEnum HBASE = new TypeEnum("hbase");

        /**
         * Enum CLICKHOUSE for value: "clickhouse"
         */
        public static final TypeEnum CLICKHOUSE = new TypeEnum("clickhouse");

        /**
         * Enum STARROCKS for value: "starrocks"
         */
        public static final TypeEnum STARROCKS = new TypeEnum("starrocks");

        private static final Map<String, TypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, TypeEnum> createStaticFields() {
            Map<String, TypeEnum> map = new HashMap<>();
            map.put("doris", DORIS);
            map.put("hbase", HBASE);
            map.put("clickhouse", CLICKHOUSE);
            map.put("starrocks", STARROCKS);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        TypeEnum(String value) {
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
        public static TypeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new TypeEnum(value));
        }

        public static TypeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof TypeEnum) {
                return this.value.equals(((TypeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "type")

    private TypeEnum type;

    public Datastore withVersion(String version) {
        this.version = version;
        return this;
    }

    /**
     * **参数解释**：内核引擎版本号。 **约束限制**：必选，不允许空白；须为所选引擎在版本清单中可用的版本。 **取值范围**：长度 1-255 个字符，只允许字母、数字、点、下划线和连字符。 **默认取值**：不涉及。
     * @return version
     */
    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public Datastore withType(TypeEnum type) {
        this.type = type;
        return this;
    }

    /**
     * **参数解释**：集群数据库类型。 **约束限制**：必选，不允许空白；决定 feature_map 与 cluster_instance_info 中可用的属性与角色。 **取值范围**：hbase、doris、clickhouse、starrocks。 **默认取值**：不涉及。
     * @return type
     */
    public TypeEnum getType() {
        return type;
    }

    public void setType(TypeEnum type) {
        this.type = type;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Datastore that = (Datastore) obj;
        return Objects.equals(this.version, that.version) && Objects.equals(this.type, that.type);
    }

    @Override
    public int hashCode() {
        return Objects.hash(version, type);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class Datastore {\n");
        sb.append("    version: ").append(toIndentedString(version)).append("\n");
        sb.append("    type: ").append(toIndentedString(type)).append("\n");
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
