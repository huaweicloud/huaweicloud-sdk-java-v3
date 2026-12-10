package com.huaweicloud.sdk.workspace.v2.model;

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
public class CountImagesByAgentVersionAndOsTypeResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "items")

    private List<ImageCountByAgentVersion> items = null;

    public CountImagesByAgentVersionAndOsTypeResponse withItems(List<ImageCountByAgentVersion> items) {
        this.items = items;
        return this;
    }

    public CountImagesByAgentVersionAndOsTypeResponse addItemsItem(ImageCountByAgentVersion itemsItem) {
        if (this.items == null) {
            this.items = new ArrayList<>();
        }
        this.items.add(itemsItem);
        return this;
    }

    public CountImagesByAgentVersionAndOsTypeResponse withItems(Consumer<List<ImageCountByAgentVersion>> itemsSetter) {
        if (this.items == null) {
            this.items = new ArrayList<>();
        }
        itemsSetter.accept(this.items);
        return this;
    }

    /**
     * 统计结果列表。
     * @return items
     */
    public List<ImageCountByAgentVersion> getItems() {
        return items;
    }

    public void setItems(List<ImageCountByAgentVersion> items) {
        this.items = items;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CountImagesByAgentVersionAndOsTypeResponse that = (CountImagesByAgentVersionAndOsTypeResponse) obj;
        return Objects.equals(this.items, that.items);
    }

    @Override
    public int hashCode() {
        return Objects.hash(items);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CountImagesByAgentVersionAndOsTypeResponse {\n");
        sb.append("    items: ").append(toIndentedString(items)).append("\n");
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
