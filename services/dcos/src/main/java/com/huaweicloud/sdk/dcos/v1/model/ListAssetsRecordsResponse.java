package com.huaweicloud.sdk.dcos.v1.model;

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
public class ListAssetsRecordsResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "records")

    private List<AssetRecord> records = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "pagination")

    private Pagination pagination;

    public ListAssetsRecordsResponse withRecords(List<AssetRecord> records) {
        this.records = records;
        return this;
    }

    public ListAssetsRecordsResponse addRecordsItem(AssetRecord recordsItem) {
        if (this.records == null) {
            this.records = new ArrayList<>();
        }
        this.records.add(recordsItem);
        return this;
    }

    public ListAssetsRecordsResponse withRecords(Consumer<List<AssetRecord>> recordsSetter) {
        if (this.records == null) {
            this.records = new ArrayList<>();
        }
        recordsSetter.accept(this.records);
        return this;
    }

    /**
     * 资产变更记录列表
     * @return records
     */
    public List<AssetRecord> getRecords() {
        return records;
    }

    public void setRecords(List<AssetRecord> records) {
        this.records = records;
    }

    public ListAssetsRecordsResponse withPagination(Pagination pagination) {
        this.pagination = pagination;
        return this;
    }

    public ListAssetsRecordsResponse withPagination(Consumer<Pagination> paginationSetter) {
        if (this.pagination == null) {
            this.pagination = new Pagination();
            paginationSetter.accept(this.pagination);
        }

        return this;
    }

    /**
     * Get pagination
     * @return pagination
     */
    public Pagination getPagination() {
        return pagination;
    }

    public void setPagination(Pagination pagination) {
        this.pagination = pagination;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListAssetsRecordsResponse that = (ListAssetsRecordsResponse) obj;
        return Objects.equals(this.records, that.records) && Objects.equals(this.pagination, that.pagination);
    }

    @Override
    public int hashCode() {
        return Objects.hash(records, pagination);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListAssetsRecordsResponse {\n");
        sb.append("    records: ").append(toIndentedString(records)).append("\n");
        sb.append("    pagination: ").append(toIndentedString(pagination)).append("\n");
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
