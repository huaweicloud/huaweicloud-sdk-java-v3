package com.huaweicloud.sdk.ecs.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * ChangeServerChargeModePrepaidOption
 */
public class ChangeServerChargeModePrepaidOption {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "include_data_disks")

    private Boolean includeDataDisks;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "include_publicips")

    private Boolean includePublicips;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "period_type")

    private String periodType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "period_num")

    private String periodNum;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "auto_pay")

    private Boolean autoPay;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "auto_renew")

    private Boolean autoRenew;

    /**
     * 费用分期模式。
     */
    public static final class FeeInstallModeEnum {

        /**
         * Enum ZERO_PAY for value: "zero_pay"
         */
        public static final FeeInstallModeEnum ZERO_PAY = new FeeInstallModeEnum("zero_pay");

        private static final Map<String, FeeInstallModeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, FeeInstallModeEnum> createStaticFields() {
            Map<String, FeeInstallModeEnum> map = new HashMap<>();
            map.put("zero_pay", ZERO_PAY);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        FeeInstallModeEnum(String value) {
            this.value = value;
        }

        @JsonValue
        public String getValue() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        @JsonCreator
        public static FeeInstallModeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new FeeInstallModeEnum(value));
        }

        public static FeeInstallModeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof FeeInstallModeEnum) {
                return this.value.equals(((FeeInstallModeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "fee_install_mode")

    private FeeInstallModeEnum feeInstallMode;

    public ChangeServerChargeModePrepaidOption withIncludeDataDisks(Boolean includeDataDisks) {
        this.includeDataDisks = includeDataDisks;
        return this;
    }

    /**
     * 是否连同支持的按需数据盘一起转为包周期。 当参数为true，包括按需非共享的数据盘，不包括共享云硬盘，DSS和DESS硬盘 默认值为false
     * @return includeDataDisks
     */
    public Boolean getIncludeDataDisks() {
        return includeDataDisks;
    }

    public void setIncludeDataDisks(Boolean includeDataDisks) {
        this.includeDataDisks = includeDataDisks;
    }

    public ChangeServerChargeModePrepaidOption withIncludePublicips(Boolean includePublicips) {
        this.includePublicips = includePublicips;
        return this;
    }

    /**
     * 是否连同弹性公网IP一起转为包周期 只有“独享”、“按带宽计费”的弹性公网IP才可以转换为包周期计费模式 默认值为false
     * @return includePublicips
     */
    public Boolean getIncludePublicips() {
        return includePublicips;
    }

    public void setIncludePublicips(Boolean includePublicips) {
        this.includePublicips = includePublicips;
    }

    public ChangeServerChargeModePrepaidOption withPeriodType(String periodType) {
        this.periodType = periodType;
        return this;
    }

    /**
     * 订购周期类型，取值范围： month-月 year-年
     * @return periodType
     */
    public String getPeriodType() {
        return periodType;
    }

    public void setPeriodType(String periodType) {
        this.periodType = periodType;
    }

    public ChangeServerChargeModePrepaidOption withPeriodNum(String periodNum) {
        this.periodNum = periodNum;
        return this;
    }

    /**
     * 订购周期的周期数。 取值范围： period_type=month时，取值范围为[1,9]。 period_type=year时，取值范围为[1,3]。
     * @return periodNum
     */
    public String getPeriodNum() {
        return periodNum;
    }

    public void setPeriodNum(String periodNum) {
        this.periodNum = periodNum;
    }

    public ChangeServerChargeModePrepaidOption withAutoPay(Boolean autoPay) {
        this.autoPay = autoPay;
        return this;
    }

    /**
     * 是否自动支付。 true：自动支付，需要确保账户余额充足，如果余额不足则会生成异常订单，只能作废此订单 false：只生成订单不扣费 默认值为false
     * @return autoPay
     */
    public Boolean getAutoPay() {
        return autoPay;
    }

    public void setAutoPay(Boolean autoPay) {
        this.autoPay = autoPay;
    }

    public ChangeServerChargeModePrepaidOption withAutoRenew(Boolean autoRenew) {
        this.autoRenew = autoRenew;
        return this;
    }

    /**
     * 是否自动续费。默认值：false
     * @return autoRenew
     */
    public Boolean getAutoRenew() {
        return autoRenew;
    }

    public void setAutoRenew(Boolean autoRenew) {
        this.autoRenew = autoRenew;
    }

    public ChangeServerChargeModePrepaidOption withFeeInstallMode(FeeInstallModeEnum feeInstallMode) {
        this.feeInstallMode = feeInstallMode;
        return this;
    }

    /**
     * 费用分期模式。
     * @return feeInstallMode
     */
    public FeeInstallModeEnum getFeeInstallMode() {
        return feeInstallMode;
    }

    public void setFeeInstallMode(FeeInstallModeEnum feeInstallMode) {
        this.feeInstallMode = feeInstallMode;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ChangeServerChargeModePrepaidOption that = (ChangeServerChargeModePrepaidOption) obj;
        return Objects.equals(this.includeDataDisks, that.includeDataDisks)
            && Objects.equals(this.includePublicips, that.includePublicips)
            && Objects.equals(this.periodType, that.periodType) && Objects.equals(this.periodNum, that.periodNum)
            && Objects.equals(this.autoPay, that.autoPay) && Objects.equals(this.autoRenew, that.autoRenew)
            && Objects.equals(this.feeInstallMode, that.feeInstallMode);
    }

    @Override
    public int hashCode() {
        return Objects
            .hash(includeDataDisks, includePublicips, periodType, periodNum, autoPay, autoRenew, feeInstallMode);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ChangeServerChargeModePrepaidOption {\n");
        sb.append("    includeDataDisks: ").append(toIndentedString(includeDataDisks)).append("\n");
        sb.append("    includePublicips: ").append(toIndentedString(includePublicips)).append("\n");
        sb.append("    periodType: ").append(toIndentedString(periodType)).append("\n");
        sb.append("    periodNum: ").append(toIndentedString(periodNum)).append("\n");
        sb.append("    autoPay: ").append(toIndentedString(autoPay)).append("\n");
        sb.append("    autoRenew: ").append(toIndentedString(autoRenew)).append("\n");
        sb.append("    feeInstallMode: ").append(toIndentedString(feeInstallMode)).append("\n");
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
