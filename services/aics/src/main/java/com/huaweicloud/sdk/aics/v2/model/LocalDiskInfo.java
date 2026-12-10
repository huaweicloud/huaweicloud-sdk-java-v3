package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 超节点规格&amp;节点规格的本地磁盘规格信息
 */
public class LocalDiskInfo {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "type")

    private String type;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "count")

    private Integer count;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "size_gb")

    private Integer sizeGb;

    public LocalDiskInfo withType(String type) {
        this.type = type;
        return this;
    }

    /**
     * **参数解释**: 本地盘类型，用于标识本地盘的存储介质类型，影响磁盘的IO性能。 **取值范围**: 长度1-64，只能由英文字母、数字及\"_\"、\"-\"、\".\"组成。 
     * @return type
     */
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public LocalDiskInfo withCount(Integer count) {
        this.count = count;
        return this;
    }

    /**
     * **参数解释**: 同类型本地盘的数量。该参数用于描述超节点规格&节点规格中同类型本地盘的配置数量，影响节点的本地存储能力。 **取值范围**: 最小1，最大64。 
     * minimum: 1
     * maximum: 64
     * @return count
     */
    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public LocalDiskInfo withSizeGb(Integer sizeGb) {
        this.sizeGb = sizeGb;
        return this;
    }

    /**
     * **参数解释**: 单块本地盘的容量大小，单位为GiB。该参数用于描述单块本地盘的存储容量，影响节点的本地存储空间。 **取值范围**: 最小1，最大99999，以实际设备参数为准。 
     * minimum: 1
     * maximum: 99999
     * @return sizeGb
     */
    public Integer getSizeGb() {
        return sizeGb;
    }

    public void setSizeGb(Integer sizeGb) {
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
        LocalDiskInfo that = (LocalDiskInfo) obj;
        return Objects.equals(this.type, that.type) && Objects.equals(this.count, that.count)
            && Objects.equals(this.sizeGb, that.sizeGb);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, count, sizeGb);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class LocalDiskInfo {\n");
        sb.append("    type: ").append(toIndentedString(type)).append("\n");
        sb.append("    count: ").append(toIndentedString(count)).append("\n");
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
