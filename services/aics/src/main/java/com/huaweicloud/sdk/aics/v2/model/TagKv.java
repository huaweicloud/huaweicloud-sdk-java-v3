package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 标签键值对。
 */
public class TagKv {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "key")

    private String key;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "value")

    private String value;

    public TagKv withKey(String key) {
        this.key = key;
        return this;
    }

    /**
     * **参数解释**: 标签键。 **约束限制**: 不能以_sys_开头；首尾不能为空白字符。 **取值范围**: 最大128个Unicode字符。只能由大小写字母、数字、中文、空格及\"_\"、\"-\"、\".\"、\":\"、\"/\"、\"=\"、\"+\"、\"@\"组成。 **默认取值**: 不涉及。 
     * @return key
     */
    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public TagKv withValue(String value) {
        this.value = value;
        return this;
    }

    /**
     * **参数解释**: 标签值。 **约束限制**: 创建/更新标签时必填，可为空字符串（\"\"），但不能为 null 或缺省； 删除标签时可不传（删除只需 key）。 **取值范围**: 最大255个Unicode字符。只能由大小写字母、数字、中文、空格及\"_\"、\"-\"、\".\"、\":\"、\"/\"、\"=\"、\"+\"、\"@\"、\"&\"组成。 **默认取值**: 不涉及。 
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
        TagKv that = (TagKv) obj;
        return Objects.equals(this.key, that.key) && Objects.equals(this.value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(key, value);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class TagKv {\n");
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
