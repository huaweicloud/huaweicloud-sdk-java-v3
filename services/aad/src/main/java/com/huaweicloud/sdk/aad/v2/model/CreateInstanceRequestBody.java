package com.huaweicloud.sdk.aad.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * CreateInstanceRequestBody
 */
public class CreateInstanceRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "ip_type")

    private Integer ipType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "resource_region")

    private String resourceRegion;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "basic_bandwidth")

    private Integer basicBandwidth;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "elastic_bandwidth")

    private Integer elasticBandwidth;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "protection_package")

    private String protectionPackage;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "instance_access_type")

    private String instanceAccessType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "protected_domain")

    private Integer protectedDomain;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "forwarding_rule")

    private Integer forwardingRule;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "basic_qps")

    private Integer basicQps;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "duration")

    private Integer duration;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "amount")

    private Integer amount;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "instance_name")

    private String instanceName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "service_bandwidth")

    private Integer serviceBandwidth;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "period_type")

    private Integer periodType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enterprise_project_id")

    private String enterpriseProjectId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "elastic_service_bandwidth_type")

    private Integer elasticServiceBandwidthType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "elastic_service_bandwidth")

    private Integer elasticServiceBandwidth;

    public CreateInstanceRequestBody withIpType(Integer ipType) {
        this.ipType = ipType;
        return this;
    }

    /**
     * ip类型：0-IPV4,1-IPV6。当resource_region为asia_pacific时，ip_type仅支持0-IPV4。
     * minimum: 0
     * maximum: 1
     * @return ipType
     */
    public Integer getIpType() {
        return ipType;
    }

    public void setIpType(Integer ipType) {
        this.ipType = ipType;
    }

    public CreateInstanceRequestBody withResourceRegion(String resourceRegion) {
        this.resourceRegion = resourceRegion;
        return this;
    }

    /**
     * 资源区域：north_china-华北、east_china-华东、asia_pacific-亚太。
     * @return resourceRegion
     */
    public String getResourceRegion() {
        return resourceRegion;
    }

    public void setResourceRegion(String resourceRegion) {
        this.resourceRegion = resourceRegion;
    }

    public CreateInstanceRequestBody withBasicBandwidth(Integer basicBandwidth) {
        this.basicBandwidth = basicBandwidth;
        return this;
    }

    /**
     * 保底带宽。当resource_region为north_china、east_china时，basic_bandwidth不可为空；当resource_region为asia_pacific时，basic_bandwidth必须为空。
     * minimum: 10
     * maximum: 1000
     * @return basicBandwidth
     */
    public Integer getBasicBandwidth() {
        return basicBandwidth;
    }

    public void setBasicBandwidth(Integer basicBandwidth) {
        this.basicBandwidth = basicBandwidth;
    }

    public CreateInstanceRequestBody withElasticBandwidth(Integer elasticBandwidth) {
        this.elasticBandwidth = elasticBandwidth;
        return this;
    }

    /**
     * 弹性带宽。当resource_region为north_china、east_china时，elastic_bandwidth不可为空；当resource_region为asia_pacific时，elastic_bandwidth必须为空。
     * minimum: 10
     * maximum: 1000
     * @return elasticBandwidth
     */
    public Integer getElasticBandwidth() {
        return elasticBandwidth;
    }

    public void setElasticBandwidth(Integer elasticBandwidth) {
        this.elasticBandwidth = elasticBandwidth;
    }

    public CreateInstanceRequestBody withProtectionPackage(String protectionPackage) {
        this.protectionPackage = protectionPackage;
        return this;
    }

    /**
     * 防护套餐：basic-保险防护，unlimited-无限防护。当resource_region为asia_pacific时，protection_package不可为空，当resource_region不为asia_pacific时，protection_package必须为空。
     * @return protectionPackage
     */
    public String getProtectionPackage() {
        return protectionPackage;
    }

    public void setProtectionPackage(String protectionPackage) {
        this.protectionPackage = protectionPackage;
    }

    public CreateInstanceRequestBody withInstanceAccessType(String instanceAccessType) {
        this.instanceAccessType = instanceAccessType;
        return this;
    }

    /**
     * 实例接入类型：0-网站类，1-IP接入。
     * @return instanceAccessType
     */
    public String getInstanceAccessType() {
        return instanceAccessType;
    }

    public void setInstanceAccessType(String instanceAccessType) {
        this.instanceAccessType = instanceAccessType;
    }

    public CreateInstanceRequestBody withProtectedDomain(Integer protectedDomain) {
        this.protectedDomain = protectedDomain;
        return this;
    }

    /**
     * 防护域名数，步长为5。当instance_access_type为1-IP接入时，protected_domain必须为空，当instance_access_type为0-网站类时，protected_domain不可为空；当resource_region为north_china、east_china时，protected_domain取值范围[50,500]，当resource_region为asia_pacific时，protected_domain取值范围[10,200]。
     * minimum: 10
     * maximum: 500
     * @return protectedDomain
     */
    public Integer getProtectedDomain() {
        return protectedDomain;
    }

    public void setProtectedDomain(Integer protectedDomain) {
        this.protectedDomain = protectedDomain;
    }

    public CreateInstanceRequestBody withForwardingRule(Integer forwardingRule) {
        this.forwardingRule = forwardingRule;
        return this;
    }

    /**
     * 转发规则数，步长为5。当instance_access_type为1-IP接入时，forwarding_rule不可为空，当instance_access_type为0-网站类时，forwarding_rule必须为空；当resource_region为north_china、east_china时，forwarding_rule取值范围[50,500]，当resource_region为asia_pacific时，forwarding_rule取值范围[5,200]。
     * minimum: 5
     * maximum: 500
     * @return forwardingRule
     */
    public Integer getForwardingRule() {
        return forwardingRule;
    }

    public void setForwardingRule(Integer forwardingRule) {
        this.forwardingRule = forwardingRule;
    }

    public CreateInstanceRequestBody withBasicQps(Integer basicQps) {
        this.basicQps = basicQps;
        return this;
    }

    /**
     * 业务qps。当instance_access_type为1-IP接入时，basic_qps必须为空，当instance_access_type为0-网站类时，basic_qps不可为空；当resource_region为north_china、east_china时，basic_qps取值范围[3000,100000]，当resource_region为asia_pacific时，basic_qps取值范围[1000,100000]。
     * minimum: 1000
     * maximum: 100000
     * @return basicQps
     */
    public Integer getBasicQps() {
        return basicQps;
    }

    public void setBasicQps(Integer basicQps) {
        this.basicQps = basicQps;
    }

    public CreateInstanceRequestBody withDuration(Integer duration) {
        this.duration = duration;
        return this;
    }

    /**
     * 订购时长, 月：1,2,3,4,5,6,7,8,9个月，年：1年。
     * minimum: 1
     * maximum: 9
     * @return duration
     */
    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public CreateInstanceRequestBody withAmount(Integer amount) {
        this.amount = amount;
        return this;
    }

    /**
     * 购买数量。
     * minimum: 1
     * maximum: 20
     * @return amount
     */
    public Integer getAmount() {
        return amount;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
    }

    public CreateInstanceRequestBody withInstanceName(String instanceName) {
        this.instanceName = instanceName;
        return this;
    }

    /**
     * 实例名称。一次创建多个实例时，系统会自动在实例名后增加后缀，例如：CAD-0001。
     * @return instanceName
     */
    public String getInstanceName() {
        return instanceName;
    }

    public void setInstanceName(String instanceName) {
        this.instanceName = instanceName;
    }

    public CreateInstanceRequestBody withServiceBandwidth(Integer serviceBandwidth) {
        this.serviceBandwidth = serviceBandwidth;
        return this;
    }

    /**
     * 业务带宽。
     * minimum: 100
     * maximum: 2000
     * @return serviceBandwidth
     */
    public Integer getServiceBandwidth() {
        return serviceBandwidth;
    }

    public void setServiceBandwidth(Integer serviceBandwidth) {
        this.serviceBandwidth = serviceBandwidth;
    }

    public CreateInstanceRequestBody withPeriodType(Integer periodType) {
        this.periodType = periodType;
        return this;
    }

    /**
     * 订购周期类型：2：月；3：年。
     * minimum: 2
     * maximum: 3
     * @return periodType
     */
    public Integer getPeriodType() {
        return periodType;
    }

    public void setPeriodType(Integer periodType) {
        this.periodType = periodType;
    }

    public CreateInstanceRequestBody withEnterpriseProjectId(String enterpriseProjectId) {
        this.enterpriseProjectId = enterpriseProjectId;
        return this;
    }

    /**
     * 企业项目id。
     * @return enterpriseProjectId
     */
    public String getEnterpriseProjectId() {
        return enterpriseProjectId;
    }

    public void setEnterpriseProjectId(String enterpriseProjectId) {
        this.enterpriseProjectId = enterpriseProjectId;
    }

    public CreateInstanceRequestBody withElasticServiceBandwidthType(Integer elasticServiceBandwidthType) {
        this.elasticServiceBandwidthType = elasticServiceBandwidthType;
        return this;
    }

    /**
     * 弹性业务带宽类型, 置空表示不开启，2-日95，3-月95。当resource_region为north_china、east_china时，仅支持月95。
     * minimum: 0
     * maximum: 3
     * @return elasticServiceBandwidthType
     */
    public Integer getElasticServiceBandwidthType() {
        return elasticServiceBandwidthType;
    }

    public void setElasticServiceBandwidthType(Integer elasticServiceBandwidthType) {
        this.elasticServiceBandwidthType = elasticServiceBandwidthType;
    }

    public CreateInstanceRequestBody withElasticServiceBandwidth(Integer elasticServiceBandwidth) {
        this.elasticServiceBandwidth = elasticServiceBandwidth;
        return this;
    }

    /**
     * 弹性业务带宽增加值
     * minimum: 100
     * maximum: 10000
     * @return elasticServiceBandwidth
     */
    public Integer getElasticServiceBandwidth() {
        return elasticServiceBandwidth;
    }

    public void setElasticServiceBandwidth(Integer elasticServiceBandwidth) {
        this.elasticServiceBandwidth = elasticServiceBandwidth;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CreateInstanceRequestBody that = (CreateInstanceRequestBody) obj;
        return Objects.equals(this.ipType, that.ipType) && Objects.equals(this.resourceRegion, that.resourceRegion)
            && Objects.equals(this.basicBandwidth, that.basicBandwidth)
            && Objects.equals(this.elasticBandwidth, that.elasticBandwidth)
            && Objects.equals(this.protectionPackage, that.protectionPackage)
            && Objects.equals(this.instanceAccessType, that.instanceAccessType)
            && Objects.equals(this.protectedDomain, that.protectedDomain)
            && Objects.equals(this.forwardingRule, that.forwardingRule) && Objects.equals(this.basicQps, that.basicQps)
            && Objects.equals(this.duration, that.duration) && Objects.equals(this.amount, that.amount)
            && Objects.equals(this.instanceName, that.instanceName)
            && Objects.equals(this.serviceBandwidth, that.serviceBandwidth)
            && Objects.equals(this.periodType, that.periodType)
            && Objects.equals(this.enterpriseProjectId, that.enterpriseProjectId)
            && Objects.equals(this.elasticServiceBandwidthType, that.elasticServiceBandwidthType)
            && Objects.equals(this.elasticServiceBandwidth, that.elasticServiceBandwidth);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ipType,
            resourceRegion,
            basicBandwidth,
            elasticBandwidth,
            protectionPackage,
            instanceAccessType,
            protectedDomain,
            forwardingRule,
            basicQps,
            duration,
            amount,
            instanceName,
            serviceBandwidth,
            periodType,
            enterpriseProjectId,
            elasticServiceBandwidthType,
            elasticServiceBandwidth);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CreateInstanceRequestBody {\n");
        sb.append("    ipType: ").append(toIndentedString(ipType)).append("\n");
        sb.append("    resourceRegion: ").append(toIndentedString(resourceRegion)).append("\n");
        sb.append("    basicBandwidth: ").append(toIndentedString(basicBandwidth)).append("\n");
        sb.append("    elasticBandwidth: ").append(toIndentedString(elasticBandwidth)).append("\n");
        sb.append("    protectionPackage: ").append(toIndentedString(protectionPackage)).append("\n");
        sb.append("    instanceAccessType: ").append(toIndentedString(instanceAccessType)).append("\n");
        sb.append("    protectedDomain: ").append(toIndentedString(protectedDomain)).append("\n");
        sb.append("    forwardingRule: ").append(toIndentedString(forwardingRule)).append("\n");
        sb.append("    basicQps: ").append(toIndentedString(basicQps)).append("\n");
        sb.append("    duration: ").append(toIndentedString(duration)).append("\n");
        sb.append("    amount: ").append(toIndentedString(amount)).append("\n");
        sb.append("    instanceName: ").append(toIndentedString(instanceName)).append("\n");
        sb.append("    serviceBandwidth: ").append(toIndentedString(serviceBandwidth)).append("\n");
        sb.append("    periodType: ").append(toIndentedString(periodType)).append("\n");
        sb.append("    enterpriseProjectId: ").append(toIndentedString(enterpriseProjectId)).append("\n");
        sb.append("    elasticServiceBandwidthType: ")
            .append(toIndentedString(elasticServiceBandwidthType))
            .append("\n");
        sb.append("    elasticServiceBandwidth: ").append(toIndentedString(elasticServiceBandwidth)).append("\n");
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
