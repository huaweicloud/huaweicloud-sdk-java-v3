package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 步长选项对外展示的名称。
 */
public class DisplayInfo {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "zh_CN")

    private String zhCN;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "en_US")

    private String enUS;

    public DisplayInfo withZhCN(String zhCN) {
        this.zhCN = zhCN;
        return this;
    }

    /**
     * **参数解释**：中文名称。 **取值范围**：不涉及。
     * @return zhCN
     */
    public String getZhCN() {
        return zhCN;
    }

    public void setZhCN(String zhCN) {
        this.zhCN = zhCN;
    }

    public DisplayInfo withEnUS(String enUS) {
        this.enUS = enUS;
        return this;
    }

    /**
     * **参数解释**：英文名称。 **取值范围**：不涉及。
     * @return enUS
     */
    public String getEnUS() {
        return enUS;
    }

    public void setEnUS(String enUS) {
        this.enUS = enUS;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DisplayInfo that = (DisplayInfo) obj;
        return Objects.equals(this.zhCN, that.zhCN) && Objects.equals(this.enUS, that.enUS);
    }

    @Override
    public int hashCode() {
        return Objects.hash(zhCN, enUS);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class DisplayInfo {\n");
        sb.append("    zhCN: ").append(toIndentedString(zhCN)).append("\n");
        sb.append("    enUS: ").append(toIndentedString(enUS)).append("\n");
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
