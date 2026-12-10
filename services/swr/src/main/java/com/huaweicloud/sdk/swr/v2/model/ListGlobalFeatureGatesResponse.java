package com.huaweicloud.sdk.swr.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.huaweicloud.sdk.core.SdkResponse;

import java.util.Objects;

/**
 * Response Object
 */
public class ListGlobalFeatureGatesResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enableUserDefObs")

    private Boolean enableUserDefObs;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enableEnterprise")

    private Boolean enableEnterprise;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cerAvailable")

    private Boolean cerAvailable;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enableIntranetAccessSwitch")

    private Boolean enableIntranetAccessSwitch;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enableConsoleAgency")

    private Boolean enableConsoleAgency;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enableV5CustomAgency")

    private Boolean enableV5CustomAgency;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "agencyName")

    private String agencyName;

    public ListGlobalFeatureGatesResponse withEnableUserDefObs(Boolean enableUserDefObs) {
        this.enableUserDefObs = enableUserDefObs;
        return this;
    }

    /**
     * 是否支持使用用户的obs桶
     * @return enableUserDefObs
     */
    public Boolean getEnableUserDefObs() {
        return enableUserDefObs;
    }

    public void setEnableUserDefObs(Boolean enableUserDefObs) {
        this.enableUserDefObs = enableUserDefObs;
    }

    public ListGlobalFeatureGatesResponse withEnableEnterprise(Boolean enableEnterprise) {
        this.enableEnterprise = enableEnterprise;
        return this;
    }

    /**
     * 是否支持支持企业项目
     * @return enableEnterprise
     */
    public Boolean getEnableEnterprise() {
        return enableEnterprise;
    }

    public void setEnableEnterprise(Boolean enableEnterprise) {
        this.enableEnterprise = enableEnterprise;
    }

    public ListGlobalFeatureGatesResponse withCerAvailable(Boolean cerAvailable) {
        this.cerAvailable = cerAvailable;
        return this;
    }

    /**
     * 是否支持SWR企业版功能
     * @return cerAvailable
     */
    public Boolean getCerAvailable() {
        return cerAvailable;
    }

    public void setCerAvailable(Boolean cerAvailable) {
        this.cerAvailable = cerAvailable;
    }

    public ListGlobalFeatureGatesResponse withEnableIntranetAccessSwitch(Boolean enableIntranetAccessSwitch) {
        this.enableIntranetAccessSwitch = enableIntranetAccessSwitch;
        return this;
    }

    /**
     * 是否展示创建内网访问的开关按钮
     * @return enableIntranetAccessSwitch
     */
    public Boolean getEnableIntranetAccessSwitch() {
        return enableIntranetAccessSwitch;
    }

    public void setEnableIntranetAccessSwitch(Boolean enableIntranetAccessSwitch) {
        this.enableIntranetAccessSwitch = enableIntranetAccessSwitch;
    }

    public ListGlobalFeatureGatesResponse withEnableConsoleAgency(Boolean enableConsoleAgency) {
        this.enableConsoleAgency = enableConsoleAgency;
        return this;
    }

    /**
     * 是否支持Console侧的一键委托
     * @return enableConsoleAgency
     */
    public Boolean getEnableConsoleAgency() {
        return enableConsoleAgency;
    }

    public void setEnableConsoleAgency(Boolean enableConsoleAgency) {
        this.enableConsoleAgency = enableConsoleAgency;
    }

    public ListGlobalFeatureGatesResponse withEnableV5CustomAgency(Boolean enableV5CustomAgency) {
        this.enableV5CustomAgency = enableV5CustomAgency;
        return this;
    }

    /**
     * 是否支持IAM新平面的信任委托
     * @return enableV5CustomAgency
     */
    public Boolean getEnableV5CustomAgency() {
        return enableV5CustomAgency;
    }

    public void setEnableV5CustomAgency(Boolean enableV5CustomAgency) {
        this.enableV5CustomAgency = enableV5CustomAgency;
    }

    public ListGlobalFeatureGatesResponse withAgencyName(String agencyName) {
        this.agencyName = agencyName;
        return this;
    }

    /**
     * 委托名称
     * @return agencyName
     */
    public String getAgencyName() {
        return agencyName;
    }

    public void setAgencyName(String agencyName) {
        this.agencyName = agencyName;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListGlobalFeatureGatesResponse that = (ListGlobalFeatureGatesResponse) obj;
        return Objects.equals(this.enableUserDefObs, that.enableUserDefObs)
            && Objects.equals(this.enableEnterprise, that.enableEnterprise)
            && Objects.equals(this.cerAvailable, that.cerAvailable)
            && Objects.equals(this.enableIntranetAccessSwitch, that.enableIntranetAccessSwitch)
            && Objects.equals(this.enableConsoleAgency, that.enableConsoleAgency)
            && Objects.equals(this.enableV5CustomAgency, that.enableV5CustomAgency)
            && Objects.equals(this.agencyName, that.agencyName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(enableUserDefObs,
            enableEnterprise,
            cerAvailable,
            enableIntranetAccessSwitch,
            enableConsoleAgency,
            enableV5CustomAgency,
            agencyName);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListGlobalFeatureGatesResponse {\n");
        sb.append("    enableUserDefObs: ").append(toIndentedString(enableUserDefObs)).append("\n");
        sb.append("    enableEnterprise: ").append(toIndentedString(enableEnterprise)).append("\n");
        sb.append("    cerAvailable: ").append(toIndentedString(cerAvailable)).append("\n");
        sb.append("    enableIntranetAccessSwitch: ").append(toIndentedString(enableIntranetAccessSwitch)).append("\n");
        sb.append("    enableConsoleAgency: ").append(toIndentedString(enableConsoleAgency)).append("\n");
        sb.append("    enableV5CustomAgency: ").append(toIndentedString(enableV5CustomAgency)).append("\n");
        sb.append("    agencyName: ").append(toIndentedString(agencyName)).append("\n");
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
