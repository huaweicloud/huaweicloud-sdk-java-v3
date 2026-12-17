package com.huaweicloud.sdk.aad.v2.model;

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
public class BatchDeleteCnadAdvancedAlarmConfigResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "succeed_alarm_ids")

    private List<String> succeedAlarmIds = null;

    public BatchDeleteCnadAdvancedAlarmConfigResponse withSucceedAlarmIds(List<String> succeedAlarmIds) {
        this.succeedAlarmIds = succeedAlarmIds;
        return this;
    }

    public BatchDeleteCnadAdvancedAlarmConfigResponse addSucceedAlarmIdsItem(String succeedAlarmIdsItem) {
        if (this.succeedAlarmIds == null) {
            this.succeedAlarmIds = new ArrayList<>();
        }
        this.succeedAlarmIds.add(succeedAlarmIdsItem);
        return this;
    }

    public BatchDeleteCnadAdvancedAlarmConfigResponse withSucceedAlarmIds(
        Consumer<List<String>> succeedAlarmIdsSetter) {
        if (this.succeedAlarmIds == null) {
            this.succeedAlarmIds = new ArrayList<>();
        }
        succeedAlarmIdsSetter.accept(this.succeedAlarmIds);
        return this;
    }

    /**
     * 删除成功的告警配置id
     * @return succeedAlarmIds
     */
    public List<String> getSucceedAlarmIds() {
        return succeedAlarmIds;
    }

    public void setSucceedAlarmIds(List<String> succeedAlarmIds) {
        this.succeedAlarmIds = succeedAlarmIds;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BatchDeleteCnadAdvancedAlarmConfigResponse that = (BatchDeleteCnadAdvancedAlarmConfigResponse) obj;
        return Objects.equals(this.succeedAlarmIds, that.succeedAlarmIds);
    }

    @Override
    public int hashCode() {
        return Objects.hash(succeedAlarmIds);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class BatchDeleteCnadAdvancedAlarmConfigResponse {\n");
        sb.append("    succeedAlarmIds: ").append(toIndentedString(succeedAlarmIds)).append("\n");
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
