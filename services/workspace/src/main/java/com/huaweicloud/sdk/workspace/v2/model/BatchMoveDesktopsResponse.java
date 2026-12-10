package com.huaweicloud.sdk.workspace.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.huaweicloud.sdk.core.SdkResponse;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Response Object
 */
public class BatchMoveDesktopsResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "job_id")

    private String jobId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "failed_desktops")

    private List<FailedDesktop> failedDesktops = null;

    public BatchMoveDesktopsResponse withJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }

    /**
     * 异步任务ID。
     * @return jobId
     */
    public String getJobId() {
        return jobId;
    }

    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    public BatchMoveDesktopsResponse withFailedDesktops(List<FailedDesktop> failedDesktops) {
        this.failedDesktops = failedDesktops;
        return this;
    }

    public BatchMoveDesktopsResponse addFailedDesktopsItem(FailedDesktop failedDesktopsItem) {
        if (this.failedDesktops == null) {
            this.failedDesktops = new ArrayList<>();
        }
        this.failedDesktops.add(failedDesktopsItem);
        return this;
    }

    public BatchMoveDesktopsResponse withFailedDesktops(Consumer<List<FailedDesktop>> failedDesktopsSetter) {
        if (this.failedDesktops == null) {
            this.failedDesktops = new ArrayList<>();
        }
        failedDesktopsSetter.accept(this.failedDesktops);
        return this;
    }

    /**
     * 校验失败的桌面列表。
     * @return failedDesktops
     */
    public List<FailedDesktop> getFailedDesktops() {
        return failedDesktops;
    }

    public void setFailedDesktops(List<FailedDesktop> failedDesktops) {
        this.failedDesktops = failedDesktops;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BatchMoveDesktopsResponse that = (BatchMoveDesktopsResponse) obj;
        return Objects.equals(this.jobId, that.jobId) && Objects.equals(this.failedDesktops, that.failedDesktops);
    }

    @Override
    public int hashCode() {
        return Objects.hash(jobId, failedDesktops);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class BatchMoveDesktopsResponse {\n");
        sb.append("    jobId: ").append(toIndentedString(jobId)).append("\n");
        sb.append("    failedDesktops: ").append(toIndentedString(failedDesktops)).append("\n");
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
