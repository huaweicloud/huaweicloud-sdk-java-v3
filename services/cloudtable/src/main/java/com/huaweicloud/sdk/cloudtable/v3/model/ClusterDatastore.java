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
 * **参数解释**：集群内核引擎信息。 **约束限制**：不涉及。 **取值范围**：对象，包含 type 与 version 两个字段。 **默认取值**：不涉及。
 */
public class ClusterDatastore {

    /**
     * **参数解释**：引擎类型。 **约束限制**：不涉及。 **取值范围**：hbase、doris、starrocks、clickhouse。 **默认取值**：不涉及。
     */
    public static final class TypeEnum {

        /**
         * Enum HBASE for value: "hbase"
         */
        public static final TypeEnum HBASE = new TypeEnum("hbase");

        /**
         * Enum DORIS for value: "doris"
         */
        public static final TypeEnum DORIS = new TypeEnum("doris");

        /**
         * Enum STARROCKS for value: "starrocks"
         */
        public static final TypeEnum STARROCKS = new TypeEnum("starrocks");

        /**
         * Enum CLICKHOUSE for value: "clickhouse"
         */
        public static final TypeEnum CLICKHOUSE = new TypeEnum("clickhouse");

        private static final Map<String, TypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, TypeEnum> createStaticFields() {
            Map<String, TypeEnum> map = new HashMap<>();
            map.put("hbase", HBASE);
            map.put("doris", DORIS);
            map.put("starrocks", STARROCKS);
            map.put("clickhouse", CLICKHOUSE);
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

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "version")

    private String version;

    public ClusterDatastore withType(TypeEnum type) {
        this.type = type;
        return this;
    }

    /**
     * **参数解释**：引擎类型。 **约束限制**：不涉及。 **取值范围**：hbase、doris、starrocks、clickhouse。 **默认取值**：不涉及。
     * @return type
     */
    public TypeEnum getType() {
        return type;
    }

    public void setType(TypeEnum type) {
        this.type = type;
    }

    public ClusterDatastore withVersion(String version) {
        this.version = version;
        return this;
    }

    /**
     * **参数解释**：引擎版本。 **约束限制**：不涉及。 **取值范围**：长度 1-64 个字符的版本号。 **默认取值**：不涉及。
     * @return version
     */
    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ClusterDatastore that = (ClusterDatastore) obj;
        return Objects.equals(this.type, that.type) && Objects.equals(this.version, that.version);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, version);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ClusterDatastore {\n");
        sb.append("    type: ").append(toIndentedString(type)).append("\n");
        sb.append("    version: ").append(toIndentedString(version)).append("\n");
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
