package com.huaweicloud.sdk.bssintl.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * OfficialWebsiteRatingResultV2
 */
public class OfficialWebsiteRatingResultV2 {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "official_website_amount")

    private String officialWebsiteAmount;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "installment_official_website_amount")

    private String installmentOfficialWebsiteAmount;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "installment_period_type")

    private Integer installmentPeriodType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "segment_installment_official_website_amounts")

    private List<SegmentInstallmentOfficialWebsiteAmount> segmentInstallmentOfficialWebsiteAmounts = null;

    public OfficialWebsiteRatingResultV2 withOfficialWebsiteAmount(String officialWebsiteAmount) {
        this.officialWebsiteAmount = officialWebsiteAmount;
        return this;
    }

    /**
     * 官网价格。单位为美元
     * @return officialWebsiteAmount
     */
    public String getOfficialWebsiteAmount() {
        return officialWebsiteAmount;
    }

    public void setOfficialWebsiteAmount(String officialWebsiteAmount) {
        this.officialWebsiteAmount = officialWebsiteAmount;
    }

    public OfficialWebsiteRatingResultV2 withInstallmentOfficialWebsiteAmount(String installmentOfficialWebsiteAmount) {
        this.installmentOfficialWebsiteAmount = installmentOfficialWebsiteAmount;
        return this;
    }

    /**
     * 固定分期价格场景下，分期金额的官网价。
     * @return installmentOfficialWebsiteAmount
     */
    public String getInstallmentOfficialWebsiteAmount() {
        return installmentOfficialWebsiteAmount;
    }

    public void setInstallmentOfficialWebsiteAmount(String installmentOfficialWebsiteAmount) {
        this.installmentOfficialWebsiteAmount = installmentOfficialWebsiteAmount;
    }

    public OfficialWebsiteRatingResultV2 withInstallmentPeriodType(Integer installmentPeriodType) {
        this.installmentPeriodType = installmentPeriodType;
        return this;
    }

    /**
     * 分期付款的周期类型。2：月
     * @return installmentPeriodType
     */
    public Integer getInstallmentPeriodType() {
        return installmentPeriodType;
    }

    public void setInstallmentPeriodType(Integer installmentPeriodType) {
        this.installmentPeriodType = installmentPeriodType;
    }

    public OfficialWebsiteRatingResultV2 withSegmentInstallmentOfficialWebsiteAmounts(
        List<SegmentInstallmentOfficialWebsiteAmount> segmentInstallmentOfficialWebsiteAmounts) {
        this.segmentInstallmentOfficialWebsiteAmounts = segmentInstallmentOfficialWebsiteAmounts;
        return this;
    }

    public OfficialWebsiteRatingResultV2 addSegmentInstallmentOfficialWebsiteAmountsItem(
        SegmentInstallmentOfficialWebsiteAmount segmentInstallmentOfficialWebsiteAmountsItem) {
        if (this.segmentInstallmentOfficialWebsiteAmounts == null) {
            this.segmentInstallmentOfficialWebsiteAmounts = new ArrayList<>();
        }
        this.segmentInstallmentOfficialWebsiteAmounts.add(segmentInstallmentOfficialWebsiteAmountsItem);
        return this;
    }

    public OfficialWebsiteRatingResultV2 withSegmentInstallmentOfficialWebsiteAmounts(
        Consumer<List<SegmentInstallmentOfficialWebsiteAmount>> segmentInstallmentOfficialWebsiteAmountsSetter) {
        if (this.segmentInstallmentOfficialWebsiteAmounts == null) {
            this.segmentInstallmentOfficialWebsiteAmounts = new ArrayList<>();
        }
        segmentInstallmentOfficialWebsiteAmountsSetter.accept(this.segmentInstallmentOfficialWebsiteAmounts);
        return this;
    }

    /**
     * 不固定分期价格场景下，分期金额官网价信息，具体参见表SegmentInstallmentOfficialWebsiteAmount。
     * @return segmentInstallmentOfficialWebsiteAmounts
     */
    public List<SegmentInstallmentOfficialWebsiteAmount> getSegmentInstallmentOfficialWebsiteAmounts() {
        return segmentInstallmentOfficialWebsiteAmounts;
    }

    public void setSegmentInstallmentOfficialWebsiteAmounts(
        List<SegmentInstallmentOfficialWebsiteAmount> segmentInstallmentOfficialWebsiteAmounts) {
        this.segmentInstallmentOfficialWebsiteAmounts = segmentInstallmentOfficialWebsiteAmounts;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        OfficialWebsiteRatingResultV2 that = (OfficialWebsiteRatingResultV2) obj;
        return Objects.equals(this.officialWebsiteAmount, that.officialWebsiteAmount)
            && Objects.equals(this.installmentOfficialWebsiteAmount, that.installmentOfficialWebsiteAmount)
            && Objects.equals(this.installmentPeriodType, that.installmentPeriodType) && Objects
                .equals(this.segmentInstallmentOfficialWebsiteAmounts, that.segmentInstallmentOfficialWebsiteAmounts);
    }

    @Override
    public int hashCode() {
        return Objects.hash(officialWebsiteAmount,
            installmentOfficialWebsiteAmount,
            installmentPeriodType,
            segmentInstallmentOfficialWebsiteAmounts);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class OfficialWebsiteRatingResultV2 {\n");
        sb.append("    officialWebsiteAmount: ").append(toIndentedString(officialWebsiteAmount)).append("\n");
        sb.append("    installmentOfficialWebsiteAmount: ")
            .append(toIndentedString(installmentOfficialWebsiteAmount))
            .append("\n");
        sb.append("    installmentPeriodType: ").append(toIndentedString(installmentPeriodType)).append("\n");
        sb.append("    segmentInstallmentOfficialWebsiteAmounts: ")
            .append(toIndentedString(segmentInstallmentOfficialWebsiteAmounts))
            .append("\n");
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
