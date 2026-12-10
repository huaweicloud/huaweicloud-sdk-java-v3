package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 超节点规格&amp;节点规格的内存规格信息
 */
public class MemoryInfo {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "size_gb")

    private Long sizeGb;

    public MemoryInfo withSizeGb(Long sizeGb) {
        this.sizeGb = sizeGb;
        return this;
    }

    /**
     * **参数解释**: 内存大小，单位为GB。该参数用于描述计算节点或NPU的内存容量，影响节点的数据处理能力。 **取值范围**: 最小1，最大99999，以实际设备参数为准。 
     * minimum: 1
     * maximum: 99999
     * @return sizeGb
     */
    public Long getSizeGb() {
        return sizeGb;
    }

    public void setSizeGb(Long sizeGb) {
        this.sizeGb = sizeGb;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MemoryInfo that = (MemoryInfo) obj;
        return Objects.equals(this.sizeGb, that.sizeGb);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sizeGb);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class MemoryInfo {\n");
        sb.append("    sizeGb: ").append(toIndentedString(sizeGb)).append("\n");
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
