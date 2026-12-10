package com.huaweicloud.sdk.workspace.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 终止进程请求项。
 */
public class BatchStopProcessReqItem {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "pid")

    private Long pid;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "start_time")

    private Long startTime;

    public BatchStopProcessReqItem withPid(Long pid) {
        this.pid = pid;
        return this;
    }

    /**
     * 进程ID。
     * minimum: 1
     * maximum: 4194304
     * @return pid
     */
    public Long getPid() {
        return pid;
    }

    public void setPid(Long pid) {
        this.pid = pid;
    }

    public BatchStopProcessReqItem withStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }

    /**
     * 进程启动时间，Unix时间戳，单位秒。用于精确定位进程，避免终止错误的进程。
     * minimum: 0
     * maximum: 9999999999
     * @return startTime
     */
    public Long getStartTime() {
        return startTime;
    }

    public void setStartTime(Long startTime) {
        this.startTime = startTime;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BatchStopProcessReqItem that = (BatchStopProcessReqItem) obj;
        return Objects.equals(this.pid, that.pid) && Objects.equals(this.startTime, that.startTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(pid, startTime);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class BatchStopProcessReqItem {\n");
        sb.append("    pid: ").append(toIndentedString(pid)).append("\n");
        sb.append("    startTime: ").append(toIndentedString(startTime)).append("\n");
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
