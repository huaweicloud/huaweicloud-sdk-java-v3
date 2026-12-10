package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * HypernodeDataVolume
 */
public class HypernodeDataVolume {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "size")

    private Integer size;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "type")

    private String type;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "count")

    private Integer count;

    public HypernodeDataVolume withSize(Integer size) {
        this.size = size;
        return this;
    }

    /**
     * **参数解释**: 数据盘大小，单位GiB。 **约束限制**: 不涉及。 **取值范围**: 10-32768。 **默认取值**: 不涉及。 
     * minimum: 10
     * maximum: 32768
     * @return size
     */
    public Integer getSize() {
        return size;
    }

    public void setSize(Integer size) {
        this.size = size;
    }

    public HypernodeDataVolume withType(String type) {
        this.type = type;
        return this;
    }

    /**
     * **参数解释**: 数据盘类型。 **约束限制**: 支持的磁盘类型列表。 **取值范围**: SSD、ESSD、GPSSD、SAS、SATA等。 **默认取值**: 不涉及。 
     * @return type
     */
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public HypernodeDataVolume withCount(Integer count) {
        this.count = count;
        return this;
    }

    /**
     * **参数解释**: 数据盘数量。 **约束限制**: 不涉及。 **取值范围**: 1-8。 **默认取值**: 1。 
     * minimum: 1
     * maximum: 8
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
        HypernodeDataVolume that = (HypernodeDataVolume) obj;
        return Objects.equals(this.size, that.size) && Objects.equals(this.type, that.type)
            && Objects.equals(this.count, that.count);
    }

    @Override
    public int hashCode() {
        return Objects.hash(size, type, count);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class HypernodeDataVolume {\n");
        sb.append("    size: ").append(toIndentedString(size)).append("\n");
        sb.append("    type: ").append(toIndentedString(type)).append("\n");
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
