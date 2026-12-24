package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 子任务进度汇总（只读），由 subtasks 快照按状态计数得出：total &#x3D; running + completed + failed + stopped；total&#x3D;0 表示没有子任务。
 */
public class CoreAgentProjectTaskSubtaskProgress {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "total")

    private Integer total;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "running")

    private Integer running;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "completed")

    private Integer completed;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "failed")

    private Integer failed;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "stopped")

    private Integer stopped;

    public CoreAgentProjectTaskSubtaskProgress withTotal(Integer total) {
        this.total = total;
        return this;
    }

    /**
     * 子任务总数（含所有状态）。
     * minimum: 0
     * maximum: 100
     * @return total
     */
    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    public CoreAgentProjectTaskSubtaskProgress withRunning(Integer running) {
        this.running = running;
        return this;
    }

    /**
     * 运行中子任务数（status=RUNNING）。
     * minimum: 0
     * maximum: 100
     * @return running
     */
    public Integer getRunning() {
        return running;
    }

    public void setRunning(Integer running) {
        this.running = running;
    }

    public CoreAgentProjectTaskSubtaskProgress withCompleted(Integer completed) {
        this.completed = completed;
        return this;
    }

    /**
     * 已完成子任务数（status=COMPLETED）。
     * minimum: 0
     * maximum: 100
     * @return completed
     */
    public Integer getCompleted() {
        return completed;
    }

    public void setCompleted(Integer completed) {
        this.completed = completed;
    }

    public CoreAgentProjectTaskSubtaskProgress withFailed(Integer failed) {
        this.failed = failed;
        return this;
    }

    /**
     * 失败子任务数（status=FAILED）。
     * minimum: 0
     * maximum: 100
     * @return failed
     */
    public Integer getFailed() {
        return failed;
    }

    public void setFailed(Integer failed) {
        this.failed = failed;
    }

    public CoreAgentProjectTaskSubtaskProgress withStopped(Integer stopped) {
        this.stopped = stopped;
        return this;
    }

    /**
     * 已停止/已取消子任务数（status=STOPPED）。
     * minimum: 0
     * maximum: 100
     * @return stopped
     */
    public Integer getStopped() {
        return stopped;
    }

    public void setStopped(Integer stopped) {
        this.stopped = stopped;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CoreAgentProjectTaskSubtaskProgress that = (CoreAgentProjectTaskSubtaskProgress) obj;
        return Objects.equals(this.total, that.total) && Objects.equals(this.running, that.running)
            && Objects.equals(this.completed, that.completed) && Objects.equals(this.failed, that.failed)
            && Objects.equals(this.stopped, that.stopped);
    }

    @Override
    public int hashCode() {
        return Objects.hash(total, running, completed, failed, stopped);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CoreAgentProjectTaskSubtaskProgress {\n");
        sb.append("    total: ").append(toIndentedString(total)).append("\n");
        sb.append("    running: ").append(toIndentedString(running)).append("\n");
        sb.append("    completed: ").append(toIndentedString(completed)).append("\n");
        sb.append("    failed: ").append(toIndentedString(failed)).append("\n");
        sb.append("    stopped: ").append(toIndentedString(stopped)).append("\n");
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
