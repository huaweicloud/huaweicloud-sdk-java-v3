package com.huaweicloud.sdk.rds.v3.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.huaweicloud.sdk.core.SdkResponse;

import java.util.Objects;

/**
 * Response Object
 */
public class ShowAutoEnlargePolicyResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "switch_option")

    private Boolean switchOption;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "limit_size")

    private Integer limitSize;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "trigger_threshold")

    private Integer triggerThreshold;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "step_percent")

    private Integer stepPercent;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "consider_standby_disk")

    private Boolean considerStandbyDisk;

    public ShowAutoEnlargePolicyResponse withSwitchOption(Boolean switchOption) {
        this.switchOption = switchOption;
        return this;
    }

    /**
     * 是否已开启自动扩容，true为开启
     * @return switchOption
     */
    public Boolean getSwitchOption() {
        return switchOption;
    }

    public void setSwitchOption(Boolean switchOption) {
        this.switchOption = switchOption;
    }

    public ShowAutoEnlargePolicyResponse withLimitSize(Integer limitSize) {
        this.limitSize = limitSize;
        return this;
    }

    /**
     * 扩容上限，单位GB
     * @return limitSize
     */
    public Integer getLimitSize() {
        return limitSize;
    }

    public void setLimitSize(Integer limitSize) {
        this.limitSize = limitSize;
    }

    public ShowAutoEnlargePolicyResponse withTriggerThreshold(Integer triggerThreshold) {
        this.triggerThreshold = triggerThreshold;
        return this;
    }

    /**
     * 可用空间百分比，小于等于此值或者10GB时触发扩容
     * @return triggerThreshold
     */
    public Integer getTriggerThreshold() {
        return triggerThreshold;
    }

    public void setTriggerThreshold(Integer triggerThreshold) {
        this.triggerThreshold = triggerThreshold;
    }

    public ShowAutoEnlargePolicyResponse withStepPercent(Integer stepPercent) {
        this.stepPercent = stepPercent;
        return this;
    }

    /**
     * 每次自动扩容的百分比步长，开启自定义步长功能时返回。
     * @return stepPercent
     */
    public Integer getStepPercent() {
        return stepPercent;
    }

    public void setStepPercent(Integer stepPercent) {
        this.stepPercent = stepPercent;
    }

    public ShowAutoEnlargePolicyResponse withConsiderStandbyDisk(Boolean considerStandbyDisk) {
        this.considerStandbyDisk = considerStandbyDisk;
        return this;
    }

    /**
     * 备机磁盘使用率达到trigger_threshold字段配置的阈值时，是否触发实例扩容，仅RDS for MySQL的主备实例支持。
     * @return considerStandbyDisk
     */
    public Boolean getConsiderStandbyDisk() {
        return considerStandbyDisk;
    }

    public void setConsiderStandbyDisk(Boolean considerStandbyDisk) {
        this.considerStandbyDisk = considerStandbyDisk;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ShowAutoEnlargePolicyResponse that = (ShowAutoEnlargePolicyResponse) obj;
        return Objects.equals(this.switchOption, that.switchOption) && Objects.equals(this.limitSize, that.limitSize)
            && Objects.equals(this.triggerThreshold, that.triggerThreshold)
            && Objects.equals(this.stepPercent, that.stepPercent)
            && Objects.equals(this.considerStandbyDisk, that.considerStandbyDisk);
    }

    @Override
    public int hashCode() {
        return Objects.hash(switchOption, limitSize, triggerThreshold, stepPercent, considerStandbyDisk);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ShowAutoEnlargePolicyResponse {\n");
        sb.append("    switchOption: ").append(toIndentedString(switchOption)).append("\n");
        sb.append("    limitSize: ").append(toIndentedString(limitSize)).append("\n");
        sb.append("    triggerThreshold: ").append(toIndentedString(triggerThreshold)).append("\n");
        sb.append("    stepPercent: ").append(toIndentedString(stepPercent)).append("\n");
        sb.append("    considerStandbyDisk: ").append(toIndentedString(considerStandbyDisk)).append("\n");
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
