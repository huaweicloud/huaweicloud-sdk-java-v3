package com.huaweicloud.sdk.lakeformation.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 查询权限返回结果
 */
public class CheckPermissionResult {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "check_result")

    private Boolean checkResult;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "error_message")

    private String errorMessage;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "data_filters")

    private List<String> dataFilters = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "data_masks")

    private List<DataMaskInfo> dataMasks = null;

    public CheckPermissionResult withCheckResult(Boolean checkResult) {
        this.checkResult = checkResult;
        return this;
    }

    /**
     * 对应输入策略的检查结果
     * @return checkResult
     */
    public Boolean getCheckResult() {
        return checkResult;
    }

    public void setCheckResult(Boolean checkResult) {
        this.checkResult = checkResult;
    }

    public CheckPermissionResult withErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }

    /**
     * 错误信息
     * @return errorMessage
     */
    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public CheckPermissionResult withDataFilters(List<String> dataFilters) {
        this.dataFilters = dataFilters;
        return this;
    }

    public CheckPermissionResult addDataFiltersItem(String dataFiltersItem) {
        if (this.dataFilters == null) {
            this.dataFilters = new ArrayList<>();
        }
        this.dataFilters.add(dataFiltersItem);
        return this;
    }

    public CheckPermissionResult withDataFilters(Consumer<List<String>> dataFiltersSetter) {
        if (this.dataFilters == null) {
            this.dataFilters = new ArrayList<>();
        }
        dataFiltersSetter.accept(this.dataFilters);
        return this;
    }

    /**
     * 行过滤条件列表。
     * @return dataFilters
     */
    public List<String> getDataFilters() {
        return dataFilters;
    }

    public void setDataFilters(List<String> dataFilters) {
        this.dataFilters = dataFilters;
    }

    public CheckPermissionResult withDataMasks(List<DataMaskInfo> dataMasks) {
        this.dataMasks = dataMasks;
        return this;
    }

    public CheckPermissionResult addDataMasksItem(DataMaskInfo dataMasksItem) {
        if (this.dataMasks == null) {
            this.dataMasks = new ArrayList<>();
        }
        this.dataMasks.add(dataMasksItem);
        return this;
    }

    public CheckPermissionResult withDataMasks(Consumer<List<DataMaskInfo>> dataMasksSetter) {
        if (this.dataMasks == null) {
            this.dataMasks = new ArrayList<>();
        }
        dataMasksSetter.accept(this.dataMasks);
        return this;
    }

    /**
     * 列掩码条件列表。
     * @return dataMasks
     */
    public List<DataMaskInfo> getDataMasks() {
        return dataMasks;
    }

    public void setDataMasks(List<DataMaskInfo> dataMasks) {
        this.dataMasks = dataMasks;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CheckPermissionResult that = (CheckPermissionResult) obj;
        return Objects.equals(this.checkResult, that.checkResult)
            && Objects.equals(this.errorMessage, that.errorMessage)
            && Objects.equals(this.dataFilters, that.dataFilters) && Objects.equals(this.dataMasks, that.dataMasks);
    }

    @Override
    public int hashCode() {
        return Objects.hash(checkResult, errorMessage, dataFilters, dataMasks);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CheckPermissionResult {\n");
        sb.append("    checkResult: ").append(toIndentedString(checkResult)).append("\n");
        sb.append("    errorMessage: ").append(toIndentedString(errorMessage)).append("\n");
        sb.append("    dataFilters: ").append(toIndentedString(dataFilters)).append("\n");
        sb.append("    dataMasks: ").append(toIndentedString(dataMasks)).append("\n");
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
