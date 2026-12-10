package com.huaweicloud.sdk.workspace.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 进程GPU信息。
 */
public class DesktopProcessGpuInfo {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "utilization_percent")

    private Double utilizationPercent;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "memory_bytes")

    private Long memoryBytes;

    public DesktopProcessGpuInfo withUtilizationPercent(Double utilizationPercent) {
        this.utilizationPercent = utilizationPercent;
        return this;
    }

    /**
     * GPU占用率。
     * minimum: 0
     * maximum: 1E+2
     * @return utilizationPercent
     */
    public Double getUtilizationPercent() {
        return utilizationPercent;
    }

    public void setUtilizationPercent(Double utilizationPercent) {
        this.utilizationPercent = utilizationPercent;
    }

    public DesktopProcessGpuInfo withMemoryBytes(Long memoryBytes) {
        this.memoryBytes = memoryBytes;
        return this;
    }

    /**
     * GPU显存使用量，单位字节。
     * minimum: 0
     * maximum: 1099511627776
     * @return memoryBytes
     */
    public Long getMemoryBytes() {
        return memoryBytes;
    }

    public void setMemoryBytes(Long memoryBytes) {
        this.memoryBytes = memoryBytes;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DesktopProcessGpuInfo that = (DesktopProcessGpuInfo) obj;
        return Objects.equals(this.utilizationPercent, that.utilizationPercent)
            && Objects.equals(this.memoryBytes, that.memoryBytes);
    }

    @Override
    public int hashCode() {
        return Objects.hash(utilizationPercent, memoryBytes);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class DesktopProcessGpuInfo {\n");
        sb.append("    utilizationPercent: ").append(toIndentedString(utilizationPercent)).append("\n");
        sb.append("    memoryBytes: ").append(toIndentedString(memoryBytes)).append("\n");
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
