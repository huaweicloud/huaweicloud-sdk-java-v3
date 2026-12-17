package com.huaweicloud.sdk.dns.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释：** 批量修改记录集请求，包含待修改的记录集列表。 **约束限制：** 不涉及。
 */
public class BatchUpdateRecordSetWithLineRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "recordsets")

    private List<BatchUpdateRecordSet> recordsets = null;

    public BatchUpdateRecordSetWithLineRequestBody withRecordsets(List<BatchUpdateRecordSet> recordsets) {
        this.recordsets = recordsets;
        return this;
    }

    public BatchUpdateRecordSetWithLineRequestBody addRecordsetsItem(BatchUpdateRecordSet recordsetsItem) {
        if (this.recordsets == null) {
            this.recordsets = new ArrayList<>();
        }
        this.recordsets.add(recordsetsItem);
        return this;
    }

    public BatchUpdateRecordSetWithLineRequestBody withRecordsets(
        Consumer<List<BatchUpdateRecordSet>> recordsetsSetter) {
        if (this.recordsets == null) {
            this.recordsets = new ArrayList<>();
        }
        recordsetsSetter.accept(this.recordsets);
        return this;
    }

    /**
     * **参数解释：** 记录集列表。 该字段为数组，每个元素包含记录集ID、名称、类型、TTL及解析记录值列表等字段。 **约束限制：**  最多支持50个。
     * @return recordsets
     */
    public List<BatchUpdateRecordSet> getRecordsets() {
        return recordsets;
    }

    public void setRecordsets(List<BatchUpdateRecordSet> recordsets) {
        this.recordsets = recordsets;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BatchUpdateRecordSetWithLineRequestBody that = (BatchUpdateRecordSetWithLineRequestBody) obj;
        return Objects.equals(this.recordsets, that.recordsets);
    }

    @Override
    public int hashCode() {
        return Objects.hash(recordsets);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class BatchUpdateRecordSetWithLineRequestBody {\n");
        sb.append("    recordsets: ").append(toIndentedString(recordsets)).append("\n");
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
