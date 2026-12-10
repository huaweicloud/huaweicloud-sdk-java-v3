package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.huaweicloud.sdk.core.SdkResponse;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Response Object
 */
public class ListCoreRuntimeSpecsResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "specs")

    private List<CoreRuntimeSpecsResp> specs = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "total")

    private Integer total;

    public ListCoreRuntimeSpecsResponse withSpecs(List<CoreRuntimeSpecsResp> specs) {
        this.specs = specs;
        return this;
    }

    public ListCoreRuntimeSpecsResponse addSpecsItem(CoreRuntimeSpecsResp specsItem) {
        if (this.specs == null) {
            this.specs = new ArrayList<>();
        }
        this.specs.add(specsItem);
        return this;
    }

    public ListCoreRuntimeSpecsResponse withSpecs(Consumer<List<CoreRuntimeSpecsResp>> specsSetter) {
        if (this.specs == null) {
            this.specs = new ArrayList<>();
        }
        specsSetter.accept(this.specs);
        return this;
    }

    /**
     * **参数解释**: 运行时规格组合列表。 数组类型，元素个数限制1 - 100。 
     * @return specs
     */
    public List<CoreRuntimeSpecsResp> getSpecs() {
        return specs;
    }

    public void setSpecs(List<CoreRuntimeSpecsResp> specs) {
        this.specs = specs;
    }

    public ListCoreRuntimeSpecsResponse withTotal(Integer total) {
        this.total = total;
        return this;
    }

    /**
     * **参数解释**: 总记录数。 **取值范围**: 0 - 1000 
     * minimum: 0
     * maximum: 1000
     * @return total
     */
    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListCoreRuntimeSpecsResponse that = (ListCoreRuntimeSpecsResponse) obj;
        return Objects.equals(this.specs, that.specs) && Objects.equals(this.total, that.total);
    }

    @Override
    public int hashCode() {
        return Objects.hash(specs, total);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListCoreRuntimeSpecsResponse {\n");
        sb.append("    specs: ").append(toIndentedString(specs)).append("\n");
        sb.append("    total: ").append(toIndentedString(total)).append("\n");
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
