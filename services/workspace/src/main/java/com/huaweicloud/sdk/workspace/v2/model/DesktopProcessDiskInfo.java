package com.huaweicloud.sdk.workspace.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 进程磁盘信息。
 */
public class DesktopProcessDiskInfo {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "io_read_bytes_per_sec")

    private Long ioReadBytesPerSec;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "io_write_bytes_per_sec")

    private Long ioWriteBytesPerSec;

    public DesktopProcessDiskInfo withIoReadBytesPerSec(Long ioReadBytesPerSec) {
        this.ioReadBytesPerSec = ioReadBytesPerSec;
        return this;
    }

    /**
     * 每秒磁盘读字节数。
     * minimum: 0
     * maximum: 1099511627776
     * @return ioReadBytesPerSec
     */
    public Long getIoReadBytesPerSec() {
        return ioReadBytesPerSec;
    }

    public void setIoReadBytesPerSec(Long ioReadBytesPerSec) {
        this.ioReadBytesPerSec = ioReadBytesPerSec;
    }

    public DesktopProcessDiskInfo withIoWriteBytesPerSec(Long ioWriteBytesPerSec) {
        this.ioWriteBytesPerSec = ioWriteBytesPerSec;
        return this;
    }

    /**
     * 每秒磁盘写字节数。
     * minimum: 0
     * maximum: 1099511627776
     * @return ioWriteBytesPerSec
     */
    public Long getIoWriteBytesPerSec() {
        return ioWriteBytesPerSec;
    }

    public void setIoWriteBytesPerSec(Long ioWriteBytesPerSec) {
        this.ioWriteBytesPerSec = ioWriteBytesPerSec;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DesktopProcessDiskInfo that = (DesktopProcessDiskInfo) obj;
        return Objects.equals(this.ioReadBytesPerSec, that.ioReadBytesPerSec)
            && Objects.equals(this.ioWriteBytesPerSec, that.ioWriteBytesPerSec);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ioReadBytesPerSec, ioWriteBytesPerSec);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class DesktopProcessDiskInfo {\n");
        sb.append("    ioReadBytesPerSec: ").append(toIndentedString(ioReadBytesPerSec)).append("\n");
        sb.append("    ioWriteBytesPerSec: ").append(toIndentedString(ioWriteBytesPerSec)).append("\n");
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
