package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释：** 匹配值，支持单个字符串或字符串列表。 **约束限制：** 不涉及。 **取值范围：** 不涉及。 **默认取值：** 不涉及。 
 */
public class CoreGatewayMatchValue {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "match_value_string")

    private String matchValueString;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "match_value_string_list")

    private List<String> matchValueStringList = null;

    public CoreGatewayMatchValue withMatchValueString(String matchValueString) {
        this.matchValueString = matchValueString;
        return this;
    }

    /**
     * **参数解释：** 单个匹配值。 **约束限制：** 不涉及。 **取值范围：** 长度为 1-255 个字符，由字母、数字、下划线、点或短横线组成的一个或多个字符的完整字符串，符合正则条件^[A-Za-z0-9_.\\-]+$。 **默认取值：** 不涉及。 
     * @return matchValueString
     */
    public String getMatchValueString() {
        return matchValueString;
    }

    public void setMatchValueString(String matchValueString) {
        this.matchValueString = matchValueString;
    }

    public CoreGatewayMatchValue withMatchValueStringList(List<String> matchValueStringList) {
        this.matchValueStringList = matchValueStringList;
        return this;
    }

    public CoreGatewayMatchValue addMatchValueStringListItem(String matchValueStringListItem) {
        if (this.matchValueStringList == null) {
            this.matchValueStringList = new ArrayList<>();
        }
        this.matchValueStringList.add(matchValueStringListItem);
        return this;
    }

    public CoreGatewayMatchValue withMatchValueStringList(Consumer<List<String>> matchValueStringListSetter) {
        if (this.matchValueStringList == null) {
            this.matchValueStringList = new ArrayList<>();
        }
        matchValueStringListSetter.accept(this.matchValueStringList);
        return this;
    }

    /**
     * **参数解释：** 匹配值列表。 **约束限制：** 不涉及。 **取值范围：** 数组长度为 1-20。 **默认取值：** 不涉及。 
     * @return matchValueStringList
     */
    public List<String> getMatchValueStringList() {
        return matchValueStringList;
    }

    public void setMatchValueStringList(List<String> matchValueStringList) {
        this.matchValueStringList = matchValueStringList;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CoreGatewayMatchValue that = (CoreGatewayMatchValue) obj;
        return Objects.equals(this.matchValueString, that.matchValueString)
            && Objects.equals(this.matchValueStringList, that.matchValueStringList);
    }

    @Override
    public int hashCode() {
        return Objects.hash(matchValueString, matchValueStringList);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CoreGatewayMatchValue {\n");
        sb.append("    matchValueString: ").append(toIndentedString(matchValueString)).append("\n");
        sb.append("    matchValueStringList: ").append(toIndentedString(matchValueStringList)).append("\n");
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
