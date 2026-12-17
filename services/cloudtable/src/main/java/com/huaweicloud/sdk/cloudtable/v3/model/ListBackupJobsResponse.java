package com.huaweicloud.sdk.cloudtable.v3.model;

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
public class ListBackupJobsResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "total_count")

    private Long totalCount;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "backup_jobs")

    private List<BackupJob> backupJobs = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "X-Request-Id")

    private String xRequestId;

    public ListBackupJobsResponse withTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    /**
     * **参数解释**：备份任务总数。 **约束限制**：不涉及。 **取值范围**：大于等于 0 的整数。 **默认取值**：不涉及。
     * minimum: 0
     * maximum: -9223372036854775616
     * @return totalCount
     */
    public Long getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
    }

    public ListBackupJobsResponse withBackupJobs(List<BackupJob> backupJobs) {
        this.backupJobs = backupJobs;
        return this;
    }

    public ListBackupJobsResponse addBackupJobsItem(BackupJob backupJobsItem) {
        if (this.backupJobs == null) {
            this.backupJobs = new ArrayList<>();
        }
        this.backupJobs.add(backupJobsItem);
        return this;
    }

    public ListBackupJobsResponse withBackupJobs(Consumer<List<BackupJob>> backupJobsSetter) {
        if (this.backupJobs == null) {
            this.backupJobs = new ArrayList<>();
        }
        backupJobsSetter.accept(this.backupJobs);
        return this;
    }

    /**
     * **参数解释**：备份任务列表。 **约束限制**：不涉及。 **取值范围**：数组元素个数 0-1024。 **默认取值**：不涉及，无匹配数据时返回空数组。
     * @return backupJobs
     */
    public List<BackupJob> getBackupJobs() {
        return backupJobs;
    }

    public void setBackupJobs(List<BackupJob> backupJobs) {
        this.backupJobs = backupJobs;
    }

    public ListBackupJobsResponse withXRequestId(String xRequestId) {
        this.xRequestId = xRequestId;
        return this;
    }

    /**
     * Get xRequestId
     * @return xRequestId
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "X-Request-Id")
    public String getXRequestId() {
        return xRequestId;
    }

    public void setXRequestId(String xRequestId) {
        this.xRequestId = xRequestId;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListBackupJobsResponse that = (ListBackupJobsResponse) obj;
        return Objects.equals(this.totalCount, that.totalCount) && Objects.equals(this.backupJobs, that.backupJobs)
            && Objects.equals(this.xRequestId, that.xRequestId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(totalCount, backupJobs, xRequestId);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListBackupJobsResponse {\n");
        sb.append("    totalCount: ").append(toIndentedString(totalCount)).append("\n");
        sb.append("    backupJobs: ").append(toIndentedString(backupJobs)).append("\n");
        sb.append("    xRequestId: ").append(toIndentedString(xRequestId)).append("\n");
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
