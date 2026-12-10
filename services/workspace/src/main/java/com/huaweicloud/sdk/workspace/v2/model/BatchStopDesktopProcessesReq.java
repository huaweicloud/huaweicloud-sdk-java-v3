package com.huaweicloud.sdk.workspace.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 批量终止桌面进程请求体。
 */
public class BatchStopDesktopProcessesReq {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "process_list")

    private List<BatchStopProcessReqItem> processList = null;

    public BatchStopDesktopProcessesReq withProcessList(List<BatchStopProcessReqItem> processList) {
        this.processList = processList;
        return this;
    }

    public BatchStopDesktopProcessesReq addProcessListItem(BatchStopProcessReqItem processListItem) {
        if (this.processList == null) {
            this.processList = new ArrayList<>();
        }
        this.processList.add(processListItem);
        return this;
    }

    public BatchStopDesktopProcessesReq withProcessList(Consumer<List<BatchStopProcessReqItem>> processListSetter) {
        if (this.processList == null) {
            this.processList = new ArrayList<>();
        }
        processListSetter.accept(this.processList);
        return this;
    }

    /**
     * 终止桌面进程列表。
     * @return processList
     */
    public List<BatchStopProcessReqItem> getProcessList() {
        return processList;
    }

    public void setProcessList(List<BatchStopProcessReqItem> processList) {
        this.processList = processList;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BatchStopDesktopProcessesReq that = (BatchStopDesktopProcessesReq) obj;
        return Objects.equals(this.processList, that.processList);
    }

    @Override
    public int hashCode() {
        return Objects.hash(processList);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class BatchStopDesktopProcessesReq {\n");
        sb.append("    processList: ").append(toIndentedString(processList)).append("\n");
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
