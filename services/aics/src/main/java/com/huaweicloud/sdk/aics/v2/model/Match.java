package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 资源属性匹配条件，用于在标签过滤基础上进一步按资源名称或 ID 筛选。
 */
public class Match {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "key")

    private String key;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "value")

    private String value;

    public Match withKey(String key) {
        this.key = key;
        return this;
    }

    /**
     * **参数解释**: 匹配字段名。 **约束限制**: 仅支持 resource_name 或 resource_id；传入其他字段将返回 400。同一请求中 key 不可重复。 **取值范围**:  - resource_name：按资源名称匹配。 - resource_id：按资源ID匹配。  **默认取值**: 不涉及。 
     * @return key
     */
    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public Match withValue(String value) {
        this.value = value;
        return this;
    }

    /**
     * **参数解释**: 与 key 对应的匹配值。 **约束限制**: 支持精确匹配或正则表达式，具体规则遵循 TMS 约定。 **取值范围**: 最大 255 个字符。 **默认取值**: 不涉及。 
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
        Match that = (Match) obj;
        return Objects.equals(this.key, that.key) && Objects.equals(this.value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(key, value);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class Match {\n");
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
