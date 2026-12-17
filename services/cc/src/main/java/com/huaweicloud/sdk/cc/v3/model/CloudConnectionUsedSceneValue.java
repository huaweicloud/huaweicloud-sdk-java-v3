package com.huaweicloud.sdk.cc.v3.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * CloudConnectionUsedSceneValue
 */
public class CloudConnectionUsedSceneValue {

    /**
     * - 参数解释：云连接实例的使用场景，用于标识云连接实例主要服务的业务类型。 - 约束限制：不涉及。 - 取值范围：   - vpc: 虚拟私有云，用于连接VPC网络，实现跨区域VPC互联   - er: 企业路由器 - 默认取值：vpc。
     */
    public static final class UsedSceneEnum {

        /**
         * Enum VPC for value: "vpc"
         */
        public static final UsedSceneEnum VPC = new UsedSceneEnum("vpc");

        /**
         * Enum ER for value: "er"
         */
        public static final UsedSceneEnum ER = new UsedSceneEnum("er");

        private static final Map<String, UsedSceneEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, UsedSceneEnum> createStaticFields() {
            Map<String, UsedSceneEnum> map = new HashMap<>();
            map.put("vpc", VPC);
            map.put("er", ER);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        UsedSceneEnum(String value) {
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
        public static UsedSceneEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new UsedSceneEnum(value));
        }

        public static UsedSceneEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof UsedSceneEnum) {
                return this.value.equals(((UsedSceneEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "used_scene")

    private UsedSceneEnum usedScene;

    public CloudConnectionUsedSceneValue withUsedScene(UsedSceneEnum usedScene) {
        this.usedScene = usedScene;
        return this;
    }

    /**
     * - 参数解释：云连接实例的使用场景，用于标识云连接实例主要服务的业务类型。 - 约束限制：不涉及。 - 取值范围：   - vpc: 虚拟私有云，用于连接VPC网络，实现跨区域VPC互联   - er: 企业路由器 - 默认取值：vpc。
     * @return usedScene
     */
    public UsedSceneEnum getUsedScene() {
        return usedScene;
    }

    public void setUsedScene(UsedSceneEnum usedScene) {
        this.usedScene = usedScene;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CloudConnectionUsedSceneValue that = (CloudConnectionUsedSceneValue) obj;
        return Objects.equals(this.usedScene, that.usedScene);
    }

    @Override
    public int hashCode() {
        return Objects.hash(usedScene);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CloudConnectionUsedSceneValue {\n");
        sb.append("    usedScene: ").append(toIndentedString(usedScene)).append("\n");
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
