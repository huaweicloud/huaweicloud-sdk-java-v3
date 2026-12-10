package com.huaweicloud.sdk.dcos.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * Request Object
 */
public class ListAssetsRecordsRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "start_completed_time")

    private String startCompletedTime;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "end_completed_time")

    private String endCompletedTime;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "offset")

    private Integer offset;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "limit")

    private Integer limit;

    public ListAssetsRecordsRequest withStartCompletedTime(String startCompletedTime) {
        this.startCompletedTime = startCompletedTime;
        return this;
    }

    /**
     * 工单完成起始时间，ISO-8601 UTC 时间（带时区），格式如 2024-12-01T16:00:00.000Z。不传时默认取当前时间往前6个月；传入时不能早于当前时间往前6个月（仅支持查询近6个月数据）
     * @return startCompletedTime
     */
    public String getStartCompletedTime() {
        return startCompletedTime;
    }

    public void setStartCompletedTime(String startCompletedTime) {
        this.startCompletedTime = startCompletedTime;
    }

    public ListAssetsRecordsRequest withEndCompletedTime(String endCompletedTime) {
        this.endCompletedTime = endCompletedTime;
        return this;
    }

    /**
     * 工单完成结束时间，ISO-8601 UTC 时间（带时区），格式如 2024-12-01T16:00:00.000Z
     * @return endCompletedTime
     */
    public String getEndCompletedTime() {
        return endCompletedTime;
    }

    public void setEndCompletedTime(String endCompletedTime) {
        this.endCompletedTime = endCompletedTime;
    }

    public ListAssetsRecordsRequest withOffset(Integer offset) {
        this.offset = offset;
        return this;
    }

    /**
     * 偏移量，从 0 开始
     * minimum: 0
     * maximum: 1000000
     * @return offset
     */
    public Integer getOffset() {
        return offset;
    }

    public void setOffset(Integer offset) {
        this.offset = offset;
    }

    public ListAssetsRecordsRequest withLimit(Integer limit) {
        this.limit = limit;
        return this;
    }

    /**
     * 每页条目数量
     * minimum: 1
     * maximum: 2000
     * @return limit
     */
    public Integer getLimit() {
        return limit;
    }

    public void setLimit(Integer limit) {
        this.limit = limit;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListAssetsRecordsRequest that = (ListAssetsRecordsRequest) obj;
        return Objects.equals(this.startCompletedTime, that.startCompletedTime)
            && Objects.equals(this.endCompletedTime, that.endCompletedTime) && Objects.equals(this.offset, that.offset)
            && Objects.equals(this.limit, that.limit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(startCompletedTime, endCompletedTime, offset, limit);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListAssetsRecordsRequest {\n");
        sb.append("    startCompletedTime: ").append(toIndentedString(startCompletedTime)).append("\n");
        sb.append("    endCompletedTime: ").append(toIndentedString(endCompletedTime)).append("\n");
        sb.append("    offset: ").append(toIndentedString(offset)).append("\n");
        sb.append("    limit: ").append(toIndentedString(limit)).append("\n");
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
