package com.huaweicloud.sdk.ddm.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * ChangeRelatedDnsReq
 */
public class ChangeRelatedDnsReq {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "source_dn_ids")

    private List<String> sourceDnIds = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "destination_dn_ids")

    private List<String> destinationDnIds = null;

    public ChangeRelatedDnsReq withSourceDnIds(List<String> sourceDnIds) {
        this.sourceDnIds = sourceDnIds;
        return this;
    }

    public ChangeRelatedDnsReq addSourceDnIdsItem(String sourceDnIdsItem) {
        if (this.sourceDnIds == null) {
            this.sourceDnIds = new ArrayList<>();
        }
        this.sourceDnIds.add(sourceDnIdsItem);
        return this;
    }

    public ChangeRelatedDnsReq withSourceDnIds(Consumer<List<String>> sourceDnIdsSetter) {
        if (this.sourceDnIds == null) {
            this.sourceDnIds = new ArrayList<>();
        }
        sourceDnIdsSetter.accept(this.sourceDnIds);
        return this;
    }

    /**
     * **参数解释**：  源DN实例ID列表，此参数是DN实例的唯一标识。  **约束限制**：  不涉及。  **取值范围**：  列表内的值只能由英文字母、数字组成，后缀为in01，长度为36个字符。  **默认取值**：  不涉及。
     * @return sourceDnIds
     */
    public List<String> getSourceDnIds() {
        return sourceDnIds;
    }

    public void setSourceDnIds(List<String> sourceDnIds) {
        this.sourceDnIds = sourceDnIds;
    }

    public ChangeRelatedDnsReq withDestinationDnIds(List<String> destinationDnIds) {
        this.destinationDnIds = destinationDnIds;
        return this;
    }

    public ChangeRelatedDnsReq addDestinationDnIdsItem(String destinationDnIdsItem) {
        if (this.destinationDnIds == null) {
            this.destinationDnIds = new ArrayList<>();
        }
        this.destinationDnIds.add(destinationDnIdsItem);
        return this;
    }

    public ChangeRelatedDnsReq withDestinationDnIds(Consumer<List<String>> destinationDnIdsSetter) {
        if (this.destinationDnIds == null) {
            this.destinationDnIds = new ArrayList<>();
        }
        destinationDnIdsSetter.accept(this.destinationDnIds);
        return this;
    }

    /**
     * **参数解释**：  目标DN实例ID列表，此参数是DN实例的唯一标识。  **约束限制**：  不涉及。  **取值范围**：  列表内的值只能由英文字母、数字组成，后缀为in01，长度为36个字符。  **默认取值**：  不涉及。
     * @return destinationDnIds
     */
    public List<String> getDestinationDnIds() {
        return destinationDnIds;
    }

    public void setDestinationDnIds(List<String> destinationDnIds) {
        this.destinationDnIds = destinationDnIds;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ChangeRelatedDnsReq that = (ChangeRelatedDnsReq) obj;
        return Objects.equals(this.sourceDnIds, that.sourceDnIds)
            && Objects.equals(this.destinationDnIds, that.destinationDnIds);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sourceDnIds, destinationDnIds);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ChangeRelatedDnsReq {\n");
        sb.append("    sourceDnIds: ").append(toIndentedString(sourceDnIds)).append("\n");
        sb.append("    destinationDnIds: ").append(toIndentedString(destinationDnIds)).append("\n");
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
