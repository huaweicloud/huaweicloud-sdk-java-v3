package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 标签过滤条件。
 */
public class FilterTag {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "key")

    private String key;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "values")

    private List<String> values = null;

    public FilterTag withKey(String key) {
        this.key = key;
        return this;
    }

    /**
     * **参数解释**: 标签键。 **约束限制**: 不能以_sys_开头；首尾不能为空白字符。 **取值范围**: 最大128个Unicode字符，只能由大小写字母、数字、中文、空格及\"_\"、\"-\"、\".\"、\":\"、\"/\"、\"=\"、\"+\"、\"@\"组成。 **默认取值**: 不涉及。 
     * @return key
     */
    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public FilterTag withValues(List<String> values) {
        this.values = values;
        return this;
    }

    public FilterTag addValuesItem(String valuesItem) {
        if (this.values == null) {
            this.values = new ArrayList<>();
        }
        this.values.add(valuesItem);
        return this;
    }

    public FilterTag withValues(Consumer<List<String>> valuesSetter) {
        if (this.values == null) {
            this.values = new ArrayList<>();
        }
        valuesSetter.accept(this.values);
        return this;
    }

    /**
     * **参数解释**: 标签取值列表。 **约束限制**: 为空数组时表示仅匹配存在该标签键的资源，不限定取值。 **取值范围**: 每个取值最大255个Unicode字符；最多64个取值，只能由大小写字母、数字、中文、空格及\"_\"、\"-\"、\".\"、\":\"、\"/\"、\"=\"、\"+\"、\"@\"组成。 **默认取值**: 不涉及。 
     * @return values
     */
    public List<String> getValues() {
        return values;
    }

    public void setValues(List<String> values) {
        this.values = values;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        FilterTag that = (FilterTag) obj;
        return Objects.equals(this.key, that.key) && Objects.equals(this.values, that.values);
    }

    @Override
    public int hashCode() {
        return Objects.hash(key, values);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class FilterTag {\n");
        sb.append("    key: ").append(toIndentedString(key)).append("\n");
        sb.append("    values: ").append(toIndentedString(values)).append("\n");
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
