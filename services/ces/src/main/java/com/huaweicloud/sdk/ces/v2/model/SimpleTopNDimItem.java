package com.huaweicloud.sdk.ces.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * SimpleTopNDimItem
 */
public class SimpleTopNDimItem {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "dim")

    private Map<String, String> dim = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "value")

    private BigDecimal value;

    public SimpleTopNDimItem withDim(Map<String, String> dim) {
        this.dim = dim;
        return this;
    }

    public SimpleTopNDimItem putDimItem(String key, String dimItem) {
        if (this.dim == null) {
            this.dim = new HashMap<>();
        }
        this.dim.put(key, dimItem);
        return this;
    }

    public SimpleTopNDimItem withDim(Consumer<Map<String, String>> dimSetter) {
        if (this.dim == null) {
            this.dim = new HashMap<>();
        }
        dimSetter.accept(this.dim);
        return this;
    }

    /**
     * **参数解释**： 指标的维度名和维度值。 格式：维度名:维度值。 
     * @return dim
     */
    public Map<String, String> getDim() {
        return dim;
    }

    public void setDim(Map<String, String> dim) {
        this.dim = dim;
    }

    public SimpleTopNDimItem withValue(BigDecimal value) {
        this.value = value;
        return this;
    }

    /**
     * **参数解释**： 查询的指标值 **取值范围**： 0到9999999999999.0 
     * minimum: 0
     * maximum: 9999999999999
     * @return value
     */
    public BigDecimal getValue() {
        return value;
    }

    public void setValue(BigDecimal value) {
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
        SimpleTopNDimItem that = (SimpleTopNDimItem) obj;
        return Objects.equals(this.dim, that.dim) && Objects.equals(this.value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dim, value);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class SimpleTopNDimItem {\n");
        sb.append("    dim: ").append(toIndentedString(dim)).append("\n");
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
