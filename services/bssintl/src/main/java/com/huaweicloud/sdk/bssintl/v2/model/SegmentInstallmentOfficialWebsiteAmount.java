package com.huaweicloud.sdk.bssintl.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * SegmentInstallmentOfficialWebsiteAmount
 */
public class SegmentInstallmentOfficialWebsiteAmount {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "installment_official_website_amount")

    private String installmentOfficialWebsiteAmount;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "start_period")

    private Integer startPeriod;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "end_period")

    private Integer endPeriod;

    public SegmentInstallmentOfficialWebsiteAmount withInstallmentOfficialWebsiteAmount(
        String installmentOfficialWebsiteAmount) {
        this.installmentOfficialWebsiteAmount = installmentOfficialWebsiteAmount;
        return this;
    }

    /**
     * 分期金额的官网价
     * @return installmentOfficialWebsiteAmount
     */
    public String getInstallmentOfficialWebsiteAmount() {
        return installmentOfficialWebsiteAmount;
    }

    public void setInstallmentOfficialWebsiteAmount(String installmentOfficialWebsiteAmount) {
        this.installmentOfficialWebsiteAmount = installmentOfficialWebsiteAmount;
    }

    public SegmentInstallmentOfficialWebsiteAmount withStartPeriod(Integer startPeriod) {
        this.startPeriod = startPeriod;
        return this;
    }

    /**
     * 分段起始周期
     * @return startPeriod
     */
    public Integer getStartPeriod() {
        return startPeriod;
    }

    public void setStartPeriod(Integer startPeriod) {
        this.startPeriod = startPeriod;
    }

    public SegmentInstallmentOfficialWebsiteAmount withEndPeriod(Integer endPeriod) {
        this.endPeriod = endPeriod;
        return this;
    }

    /**
     * 分段结束周期
     * @return endPeriod
     */
    public Integer getEndPeriod() {
        return endPeriod;
    }

    public void setEndPeriod(Integer endPeriod) {
        this.endPeriod = endPeriod;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SegmentInstallmentOfficialWebsiteAmount that = (SegmentInstallmentOfficialWebsiteAmount) obj;
        return Objects.equals(this.installmentOfficialWebsiteAmount, that.installmentOfficialWebsiteAmount)
            && Objects.equals(this.startPeriod, that.startPeriod) && Objects.equals(this.endPeriod, that.endPeriod);
    }

    @Override
    public int hashCode() {
        return Objects.hash(installmentOfficialWebsiteAmount, startPeriod, endPeriod);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class SegmentInstallmentOfficialWebsiteAmount {\n");
        sb.append("    installmentOfficialWebsiteAmount: ")
            .append(toIndentedString(installmentOfficialWebsiteAmount))
            .append("\n");
        sb.append("    startPeriod: ").append(toIndentedString(startPeriod)).append("\n");
        sb.append("    endPeriod: ").append(toIndentedString(endPeriod)).append("\n");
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
