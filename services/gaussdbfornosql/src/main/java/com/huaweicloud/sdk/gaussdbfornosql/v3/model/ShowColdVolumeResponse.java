package com.huaweicloud.sdk.gaussdbfornosql.v3.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.huaweicloud.sdk.core.SdkResponse;

import java.util.Objects;

/**
 * Response Object
 */
public class ShowColdVolumeResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "total_size")

    private String totalSize;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "used_size")

    private String usedSize;

    public ShowColdVolumeResponse withTotalSize(String totalSize) {
        this.totalSize = totalSize;
        return this;
    }

    /**
     * **参数解释：** 冷数据存储总大小，单位：GB。 **取值范围：** 不涉及。
     * @return totalSize
     */
    public String getTotalSize() {
        return totalSize;
    }

    public void setTotalSize(String totalSize) {
        this.totalSize = totalSize;
    }

    public ShowColdVolumeResponse withUsedSize(String usedSize) {
        this.usedSize = usedSize;
        return this;
    }

    /**
     * **参数解释：** 冷数据存储已使用大小，单位：GB。 **取值范围：** 不涉及。
     * @return usedSize
     */
    public String getUsedSize() {
        return usedSize;
    }

    public void setUsedSize(String usedSize) {
        this.usedSize = usedSize;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ShowColdVolumeResponse that = (ShowColdVolumeResponse) obj;
        return Objects.equals(this.totalSize, that.totalSize) && Objects.equals(this.usedSize, that.usedSize);
    }

    @Override
    public int hashCode() {
        return Objects.hash(totalSize, usedSize);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ShowColdVolumeResponse {\n");
        sb.append("    totalSize: ").append(toIndentedString(totalSize)).append("\n");
        sb.append("    usedSize: ").append(toIndentedString(usedSize)).append("\n");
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
