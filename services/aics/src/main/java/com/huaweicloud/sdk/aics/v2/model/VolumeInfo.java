package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 云硬盘规格信息
 */
public class VolumeInfo {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "max_volume_count")

    private Integer maxVolumeCount;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "support_volume_types")

    private List<String> supportVolumeTypes = null;

    public VolumeInfo withMaxVolumeCount(Integer maxVolumeCount) {
        this.maxVolumeCount = maxVolumeCount;
        return this;
    }

    /**
     * **参数解释**: 最大支持挂载的云硬盘数量。该参数用于限制可挂载的云硬盘上限，影响存储扩展能力。 **取值范围**: 最小1，最大1024，不允许为0或负数。 
     * minimum: 1
     * maximum: 1024
     * @return maxVolumeCount
     */
    public Integer getMaxVolumeCount() {
        return maxVolumeCount;
    }

    public void setMaxVolumeCount(Integer maxVolumeCount) {
        this.maxVolumeCount = maxVolumeCount;
    }

    public VolumeInfo withSupportVolumeTypes(List<String> supportVolumeTypes) {
        this.supportVolumeTypes = supportVolumeTypes;
        return this;
    }

    public VolumeInfo addSupportVolumeTypesItem(String supportVolumeTypesItem) {
        if (this.supportVolumeTypes == null) {
            this.supportVolumeTypes = new ArrayList<>();
        }
        this.supportVolumeTypes.add(supportVolumeTypesItem);
        return this;
    }

    public VolumeInfo withSupportVolumeTypes(Consumer<List<String>> supportVolumeTypesSetter) {
        if (this.supportVolumeTypes == null) {
            this.supportVolumeTypes = new ArrayList<>();
        }
        supportVolumeTypesSetter.accept(this.supportVolumeTypes);
        return this;
    }

    /**
     * **参数解释**: 支持的磁盘类型列表。 **取值范围**: SSD、ESSD、GPSSD、SAS、SATA等。 
     * @return supportVolumeTypes
     */
    public List<String> getSupportVolumeTypes() {
        return supportVolumeTypes;
    }

    public void setSupportVolumeTypes(List<String> supportVolumeTypes) {
        this.supportVolumeTypes = supportVolumeTypes;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        VolumeInfo that = (VolumeInfo) obj;
        return Objects.equals(this.maxVolumeCount, that.maxVolumeCount)
            && Objects.equals(this.supportVolumeTypes, that.supportVolumeTypes);
    }

    @Override
    public int hashCode() {
        return Objects.hash(maxVolumeCount, supportVolumeTypes);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class VolumeInfo {\n");
        sb.append("    maxVolumeCount: ").append(toIndentedString(maxVolumeCount)).append("\n");
        sb.append("    supportVolumeTypes: ").append(toIndentedString(supportVolumeTypes)).append("\n");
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
