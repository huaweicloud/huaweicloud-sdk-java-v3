package com.huaweicloud.sdk.cdn.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释：** 高级回源，实现根据不同的资源类型或路径回源到不同源站 **约束限制：** 最多配置20条
 */
public class FlexibleOrigins {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "match_type")

    private String matchType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "match_pattern")

    private String matchPattern;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "priority")

    private Integer priority;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "back_sources")

    private List<BackSources> backSources = null;

    public FlexibleOrigins withMatchType(String matchType) {
        this.matchType = matchType;
        return this;
    }

    /**
     * **参数解释：** URI的匹配方式 **约束限制：** 不涉及 **取值范围：** - file_extension: 文件后缀匹配 - file_path: 目录路径 - all: 匹配所有文件  **默认取值：** 不涉及
     * @return matchType
     */
    public String getMatchType() {
        return matchType;
    }

    public void setMatchType(String matchType) {
        this.matchType = matchType;
    }

    public FlexibleOrigins withMatchPattern(String matchPattern) {
        this.matchPattern = matchPattern;
        return this;
    }

    /**
     * **参数解释：** URI的匹配规则 **约束限制：** match_type为file_extension时：   - 支持所有格式的文件类型   - 输入首字符为“.”，以“;”进行分隔   - 输入的文件后缀名总数不能超过20个  match_type为file_path时：   - 要求以“/”作为首字符   - 以“;”进行分隔   - 输入的目录路径总数不能超过20个  match_type为all时：置空  > 文件名后缀英文字符大、小写代表不同资源  **取值范围：** 1-512个字符 **默认取值：** 不涉及
     * @return matchPattern
     */
    public String getMatchPattern() {
        return matchPattern;
    }

    public void setMatchPattern(String matchPattern) {
        this.matchPattern = matchPattern;
    }

    public FlexibleOrigins withPriority(Integer priority) {
        this.priority = priority;
        return this;
    }

    /**
     * **参数解释：** 优先级 > 数值越大优先级越高  **约束限制：** 不涉及 **取值范围：** 1-1000 **默认取值：** 不涉及
     * @return priority
     */
    public Integer getPriority() {
        return priority;
    }

    public void setPriority(Integer priority) {
        this.priority = priority;
    }

    public FlexibleOrigins withBackSources(List<BackSources> backSources) {
        this.backSources = backSources;
        return this;
    }

    public FlexibleOrigins addBackSourcesItem(BackSources backSourcesItem) {
        if (this.backSources == null) {
            this.backSources = new ArrayList<>();
        }
        this.backSources.add(backSourcesItem);
        return this;
    }

    public FlexibleOrigins withBackSources(Consumer<List<BackSources>> backSourcesSetter) {
        if (this.backSources == null) {
            this.backSources = new ArrayList<>();
        }
        backSourcesSetter.accept(this.backSources);
        return this;
    }

    /**
     * **参数解释：** 配置客户端请求匹配当前规则时，CDN节点回源访问的源站 **约束限制：** 每条规则的回源源站数量不超过1个 **取值范围：** 不涉及 **默认取值：** 不涉及
     * @return backSources
     */
    public List<BackSources> getBackSources() {
        return backSources;
    }

    public void setBackSources(List<BackSources> backSources) {
        this.backSources = backSources;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        FlexibleOrigins that = (FlexibleOrigins) obj;
        return Objects.equals(this.matchType, that.matchType) && Objects.equals(this.matchPattern, that.matchPattern)
            && Objects.equals(this.priority, that.priority) && Objects.equals(this.backSources, that.backSources);
    }

    @Override
    public int hashCode() {
        return Objects.hash(matchType, matchPattern, priority, backSources);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class FlexibleOrigins {\n");
        sb.append("    matchType: ").append(toIndentedString(matchType)).append("\n");
        sb.append("    matchPattern: ").append(toIndentedString(matchPattern)).append("\n");
        sb.append("    priority: ").append(toIndentedString(priority)).append("\n");
        sb.append("    backSources: ").append(toIndentedString(backSources)).append("\n");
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
