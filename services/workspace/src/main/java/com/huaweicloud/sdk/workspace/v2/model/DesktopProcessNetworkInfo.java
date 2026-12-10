package com.huaweicloud.sdk.workspace.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 进程网络信息。
 */
public class DesktopProcessNetworkInfo {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "send_bytes_per_sec")

    private Long sendBytesPerSec;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "recv_bytes_per_sec")

    private Long recvBytesPerSec;

    public DesktopProcessNetworkInfo withSendBytesPerSec(Long sendBytesPerSec) {
        this.sendBytesPerSec = sendBytesPerSec;
        return this;
    }

    /**
     * 每秒网络发送字节数。
     * minimum: 0
     * maximum: 1099511627776
     * @return sendBytesPerSec
     */
    public Long getSendBytesPerSec() {
        return sendBytesPerSec;
    }

    public void setSendBytesPerSec(Long sendBytesPerSec) {
        this.sendBytesPerSec = sendBytesPerSec;
    }

    public DesktopProcessNetworkInfo withRecvBytesPerSec(Long recvBytesPerSec) {
        this.recvBytesPerSec = recvBytesPerSec;
        return this;
    }

    /**
     * 每秒网络接收字节数。
     * minimum: 0
     * maximum: 1099511627776
     * @return recvBytesPerSec
     */
    public Long getRecvBytesPerSec() {
        return recvBytesPerSec;
    }

    public void setRecvBytesPerSec(Long recvBytesPerSec) {
        this.recvBytesPerSec = recvBytesPerSec;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DesktopProcessNetworkInfo that = (DesktopProcessNetworkInfo) obj;
        return Objects.equals(this.sendBytesPerSec, that.sendBytesPerSec)
            && Objects.equals(this.recvBytesPerSec, that.recvBytesPerSec);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sendBytesPerSec, recvBytesPerSec);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class DesktopProcessNetworkInfo {\n");
        sb.append("    sendBytesPerSec: ").append(toIndentedString(sendBytesPerSec)).append("\n");
        sb.append("    recvBytesPerSec: ").append(toIndentedString(recvBytesPerSec)).append("\n");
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
