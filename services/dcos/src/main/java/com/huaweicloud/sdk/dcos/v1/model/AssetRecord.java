package com.huaweicloud.sdk.dcos.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 资产变更记录
 */
public class AssetRecord {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "order_number")

    private String orderNumber;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "order_name")

    private String orderName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "fault_accessories_sn")

    private String faultAccessoriesSn;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "new_accessories_sn")

    private String newAccessoriesSn;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "device_sn")

    private String deviceSn;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "handle_time")

    private String handleTime;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "create_time")

    private String createTime;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "end_time")

    private String endTime;

    public AssetRecord withOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
        return this;
    }

    /**
     * 工单号
     * @return orderNumber
     */
    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

    public AssetRecord withOrderName(String orderName) {
        this.orderName = orderName;
        return this;
    }

    /**
     * 工单名称
     * @return orderName
     */
    public String getOrderName() {
        return orderName;
    }

    public void setOrderName(String orderName) {
        this.orderName = orderName;
    }

    public AssetRecord withFaultAccessoriesSn(String faultAccessoriesSn) {
        this.faultAccessoriesSn = faultAccessoriesSn;
        return this;
    }

    /**
     * 故障件序列号
     * @return faultAccessoriesSn
     */
    public String getFaultAccessoriesSn() {
        return faultAccessoriesSn;
    }

    public void setFaultAccessoriesSn(String faultAccessoriesSn) {
        this.faultAccessoriesSn = faultAccessoriesSn;
    }

    public AssetRecord withNewAccessoriesSn(String newAccessoriesSn) {
        this.newAccessoriesSn = newAccessoriesSn;
        return this;
    }

    /**
     * 新件序列号
     * @return newAccessoriesSn
     */
    public String getNewAccessoriesSn() {
        return newAccessoriesSn;
    }

    public void setNewAccessoriesSn(String newAccessoriesSn) {
        this.newAccessoriesSn = newAccessoriesSn;
    }

    public AssetRecord withDeviceSn(String deviceSn) {
        this.deviceSn = deviceSn;
        return this;
    }

    /**
     * 设备序列号
     * @return deviceSn
     */
    public String getDeviceSn() {
        return deviceSn;
    }

    public void setDeviceSn(String deviceSn) {
        this.deviceSn = deviceSn;
    }

    public AssetRecord withHandleTime(String handleTime) {
        this.handleTime = handleTime;
        return this;
    }

    /**
     * 处理时间
     * @return handleTime
     */
    public String getHandleTime() {
        return handleTime;
    }

    public void setHandleTime(String handleTime) {
        this.handleTime = handleTime;
    }

    public AssetRecord withCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }

    /**
     * 创建时间
     * @return createTime
     */
    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public AssetRecord withEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

    /**
     * 工单完成时间
     * @return endTime
     */
    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AssetRecord that = (AssetRecord) obj;
        return Objects.equals(this.orderNumber, that.orderNumber) && Objects.equals(this.orderName, that.orderName)
            && Objects.equals(this.faultAccessoriesSn, that.faultAccessoriesSn)
            && Objects.equals(this.newAccessoriesSn, that.newAccessoriesSn)
            && Objects.equals(this.deviceSn, that.deviceSn) && Objects.equals(this.handleTime, that.handleTime)
            && Objects.equals(this.createTime, that.createTime) && Objects.equals(this.endTime, that.endTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderNumber,
            orderName,
            faultAccessoriesSn,
            newAccessoriesSn,
            deviceSn,
            handleTime,
            createTime,
            endTime);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class AssetRecord {\n");
        sb.append("    orderNumber: ").append(toIndentedString(orderNumber)).append("\n");
        sb.append("    orderName: ").append(toIndentedString(orderName)).append("\n");
        sb.append("    faultAccessoriesSn: ").append(toIndentedString(faultAccessoriesSn)).append("\n");
        sb.append("    newAccessoriesSn: ").append(toIndentedString(newAccessoriesSn)).append("\n");
        sb.append("    deviceSn: ").append(toIndentedString(deviceSn)).append("\n");
        sb.append("    handleTime: ").append(toIndentedString(handleTime)).append("\n");
        sb.append("    createTime: ").append(toIndentedString(createTime)).append("\n");
        sb.append("    endTime: ").append(toIndentedString(endTime)).append("\n");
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
