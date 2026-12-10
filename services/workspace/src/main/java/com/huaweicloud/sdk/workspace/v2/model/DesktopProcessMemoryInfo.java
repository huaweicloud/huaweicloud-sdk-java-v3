package com.huaweicloud.sdk.workspace.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 进程内存信息。
 */
public class DesktopProcessMemoryInfo {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "working_set_bytes")

    private Long workingSetBytes;

    public DesktopProcessMemoryInfo withWorkingSetBytes(Long workingSetBytes) {
        this.workingSetBytes = workingSetBytes;
        return this;
    }

    /**
     * 工作集内存大小，单位字节。
     * minimum: 0
     * maximum: 1099511627776
     * @return workingSetBytes
     */
    public Long getWorkingSetBytes() {
        return workingSetBytes;
    }

    public void setWorkingSetBytes(Long workingSetBytes) {
        this.workingSetBytes = workingSetBytes;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DesktopProcessMemoryInfo that = (DesktopProcessMemoryInfo) obj;
        return Objects.equals(this.workingSetBytes, that.workingSetBytes);
    }

    @Override
    public int hashCode() {
        return Objects.hash(workingSetBytes);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class DesktopProcessMemoryInfo {\n");
        sb.append("    workingSetBytes: ").append(toIndentedString(workingSetBytes)).append("\n");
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
