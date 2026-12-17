package com.huaweicloud.sdk.ces.v2.model;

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
public class ListSimpleTopNDimsResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "top")

    private List<SimpleTopNDimItem> top = null;

    public ListSimpleTopNDimsResponse withTop(List<SimpleTopNDimItem> top) {
        this.top = top;
        return this;
    }

    public ListSimpleTopNDimsResponse addTopItem(SimpleTopNDimItem topItem) {
        if (this.top == null) {
            this.top = new ArrayList<>();
        }
        this.top.add(topItem);
        return this;
    }

    public ListSimpleTopNDimsResponse withTop(Consumer<List<SimpleTopNDimItem>> topSetter) {
        if (this.top == null) {
            this.top = new ArrayList<>();
        }
        topSetter.accept(this.top);
        return this;
    }

    /**
     * **参数解释**： TopN指标的维度信息。 
     * @return top
     */
    public List<SimpleTopNDimItem> getTop() {
        return top;
    }

    public void setTop(List<SimpleTopNDimItem> top) {
        this.top = top;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListSimpleTopNDimsResponse that = (ListSimpleTopNDimsResponse) obj;
        return Objects.equals(this.top, that.top);
    }

    @Override
    public int hashCode() {
        return Objects.hash(top);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListSimpleTopNDimsResponse {\n");
        sb.append("    top: ").append(toIndentedString(top)).append("\n");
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
