package com.huaweicloud.sdk.bssintl.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * OfficialWebsiteRatingResult
 */
public class OfficialWebsiteRatingResult {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "official_website_amount")

    private BigDecimal officialWebsiteAmount;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "installment_official_website_amount")

    private String installmentOfficialWebsiteAmount;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "installment_period_type")

    private Integer installmentPeriodType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "measure_id")

    private Integer measureId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "product_rating_results")

    private List<PeriodProductOfficialRatingResult> productRatingResults = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "segment_installment_official_website_amounts")

    private List<SegmentInstallmentOfficialWebsiteAmount> segmentInstallmentOfficialWebsiteAmounts = null;

    public OfficialWebsiteRatingResult withOfficialWebsiteAmount(BigDecimal officialWebsiteAmount) {
        this.officialWebsiteAmount = officialWebsiteAmount;
        return this;
    }

    /**
     * 包年/包月产品的官网价。
     * @return officialWebsiteAmount
     */
    public BigDecimal getOfficialWebsiteAmount() {
        return officialWebsiteAmount;
    }

    public void setOfficialWebsiteAmount(BigDecimal officialWebsiteAmount) {
        this.officialWebsiteAmount = officialWebsiteAmount;
    }

    public OfficialWebsiteRatingResult withInstallmentOfficialWebsiteAmount(String installmentOfficialWebsiteAmount) {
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

    public OfficialWebsiteRatingResult withInstallmentPeriodType(Integer installmentPeriodType) {
        this.installmentPeriodType = installmentPeriodType;
        return this;
    }

    /**
     * 分期付款的周期类型。 2：月
     * @return installmentPeriodType
     */
    public Integer getInstallmentPeriodType() {
        return installmentPeriodType;
    }

    public void setInstallmentPeriodType(Integer installmentPeriodType) {
        this.installmentPeriodType = installmentPeriodType;
    }

    public OfficialWebsiteRatingResult withMeasureId(Integer measureId) {
        this.measureId = measureId;
        return this;
    }

    /**
     * 价格度量单位标识。 1：美元
     * @return measureId
     */
    public Integer getMeasureId() {
        return measureId;
    }

    public void setMeasureId(Integer measureId) {
        this.measureId = measureId;
    }

    public OfficialWebsiteRatingResult withProductRatingResults(
        List<PeriodProductOfficialRatingResult> productRatingResults) {
        this.productRatingResults = productRatingResults;
        return this;
    }

    public OfficialWebsiteRatingResult addProductRatingResultsItem(
        PeriodProductOfficialRatingResult productRatingResultsItem) {
        if (this.productRatingResults == null) {
            this.productRatingResults = new ArrayList<>();
        }
        this.productRatingResults.add(productRatingResultsItem);
        return this;
    }

    public OfficialWebsiteRatingResult withProductRatingResults(
        Consumer<List<PeriodProductOfficialRatingResult>> productRatingResultsSetter) {
        if (this.productRatingResults == null) {
            this.productRatingResults = new ArrayList<>();
        }
        productRatingResultsSetter.accept(this.productRatingResults);
        return this;
    }

    /**
     * 产品询价结果，具体参见PeriodProductOfficialRatingResult。
     * @return productRatingResults
     */
    public List<PeriodProductOfficialRatingResult> getProductRatingResults() {
        return productRatingResults;
    }

    public void setProductRatingResults(List<PeriodProductOfficialRatingResult> productRatingResults) {
        this.productRatingResults = productRatingResults;
    }

    public OfficialWebsiteRatingResult withSegmentInstallmentOfficialWebsiteAmounts(
        List<SegmentInstallmentOfficialWebsiteAmount> segmentInstallmentOfficialWebsiteAmounts) {
        this.segmentInstallmentOfficialWebsiteAmounts = segmentInstallmentOfficialWebsiteAmounts;
        return this;
    }

    public OfficialWebsiteRatingResult addSegmentInstallmentOfficialWebsiteAmountsItem(
        SegmentInstallmentOfficialWebsiteAmount segmentInstallmentOfficialWebsiteAmountsItem) {
        if (this.segmentInstallmentOfficialWebsiteAmounts == null) {
            this.segmentInstallmentOfficialWebsiteAmounts = new ArrayList<>();
        }
        this.segmentInstallmentOfficialWebsiteAmounts.add(segmentInstallmentOfficialWebsiteAmountsItem);
        return this;
    }

    public OfficialWebsiteRatingResult withSegmentInstallmentOfficialWebsiteAmounts(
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
        OfficialWebsiteRatingResult that = (OfficialWebsiteRatingResult) obj;
        return Objects.equals(this.officialWebsiteAmount, that.officialWebsiteAmount)
            && Objects.equals(this.installmentOfficialWebsiteAmount, that.installmentOfficialWebsiteAmount)
            && Objects.equals(this.installmentPeriodType, that.installmentPeriodType)
            && Objects.equals(this.measureId, that.measureId)
            && Objects.equals(this.productRatingResults, that.productRatingResults) && Objects
                .equals(this.segmentInstallmentOfficialWebsiteAmounts, that.segmentInstallmentOfficialWebsiteAmounts);
    }

    @Override
    public int hashCode() {
        return Objects.hash(officialWebsiteAmount,
            installmentOfficialWebsiteAmount,
            installmentPeriodType,
            measureId,
            productRatingResults,
            segmentInstallmentOfficialWebsiteAmounts);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class OfficialWebsiteRatingResult {\n");
        sb.append("    officialWebsiteAmount: ").append(toIndentedString(officialWebsiteAmount)).append("\n");
        sb.append("    installmentOfficialWebsiteAmount: ")
            .append(toIndentedString(installmentOfficialWebsiteAmount))
            .append("\n");
        sb.append("    installmentPeriodType: ").append(toIndentedString(installmentPeriodType)).append("\n");
        sb.append("    measureId: ").append(toIndentedString(measureId)).append("\n");
        sb.append("    productRatingResults: ").append(toIndentedString(productRatingResults)).append("\n");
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
