package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * **参数解释**： 标签键值对，用于资源分类和权限控制。
 */
public class CoreAgentTagItem {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "key")

    private String key;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "value")

    private String value;

    public CoreAgentTagItem withKey(String key) {
        this.key = key;
        return this;
    }

    /**
     * **参数解释**： 标签键。 **约束限制**： 不能为空，不能包含前后空格。 **取值范围**： 长度为1-128个字符，可包含字母、数字、下划线、点、冒号、斜杠、等号、加号、连字符、@符号。 **默认取值**： 不涉及。
     * @return key
     */
    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public CoreAgentTagItem withValue(String value) {
        this.value = value;
        return this;
    }

    /**
     * **参数解释**： 标签值。 **约束限制**： 可为空，不能包含前后空格。 **取值范围**： 长度为0-255个字符，可包含字母、数字、下划线、点、冒号、斜杠、等号、加号、连字符、@符号。 **默认取值**： 不涉及。
     * @return value
     */
    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CoreAgentTagItem that = (CoreAgentTagItem) obj;
        return Objects.equals(this.key, that.key) && Objects.equals(this.value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(key, value);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CoreAgentTagItem {\n");
        sb.append("    key: ").append(toIndentedString(key)).append("\n");
        sb.append("    value: ").append(toIndentedString(value)).append("\n");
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
