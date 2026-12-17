package com.huaweicloud.sdk.ces.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.huaweicloud.sdk.core.SdkResponse;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Response Object
 */
public class ListI18nsResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "i18ns")

    private Map<String, Object> i18ns = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "count")

    private Integer count;

    public ListI18nsResponse withI18ns(Map<String, Object> i18ns) {
        this.i18ns = i18ns;
        return this;
    }

    public ListI18nsResponse putI18nsItem(String key, Object i18nsItem) {
        if (this.i18ns == null) {
            this.i18ns = new HashMap<>();
        }
        this.i18ns.put(key, i18nsItem);
        return this;
    }

    public ListI18nsResponse withI18ns(Consumer<Map<String, Object>> i18nsSetter) {
        if (this.i18ns == null) {
            this.i18ns = new HashMap<>();
        }
        i18nsSetter.accept(this.i18ns);
        return this;
    }

    /**
     * **参数解释**: 国际化词条列表。 **取值范围**: 不涉及 
     * @return i18ns
     */
    public Map<String, Object> getI18ns() {
        return i18ns;
    }

    public void setI18ns(Map<String, Object> i18ns) {
        this.i18ns = i18ns;
    }

    public ListI18nsResponse withCount(Integer count) {
        this.count = count;
        return this;
    }

    /**
     * **参数解释**: 国际化词条总数。 **取值范围**: 不涉及 
     * minimum: 0
     * maximum: 2147483647
     * @return count
     */
    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListI18nsResponse that = (ListI18nsResponse) obj;
        return Objects.equals(this.i18ns, that.i18ns) && Objects.equals(this.count, that.count);
    }

    @Override
    public int hashCode() {
        return Objects.hash(i18ns, count);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListI18nsResponse {\n");
        sb.append("    i18ns: ").append(toIndentedString(i18ns)).append("\n");
        sb.append("    count: ").append(toIndentedString(count)).append("\n");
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
