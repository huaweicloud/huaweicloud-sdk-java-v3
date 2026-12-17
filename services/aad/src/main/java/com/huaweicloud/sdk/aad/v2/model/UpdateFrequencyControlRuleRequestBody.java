package com.huaweicloud.sdk.aad.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * UpdateFrequencyControlRuleRequestBody
 */
public class UpdateFrequencyControlRuleRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "name")

    private String name;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "limit_num")

    private Integer limitNum;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "limit_period")

    private Integer limitPeriod;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "lock_time")

    private Integer lockTime;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tag_type")

    private String tagType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tag_index")

    private String tagIndex;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tag_condition")

    private TagCondition tagCondition;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "action")

    private ActionInfo action;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "conditions")

    private List<FrequencyControlCondition> conditions = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "unlock_num")

    private Integer unlockNum;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "domain_aggregation")

    private Boolean domainAggregation;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "region_aggregation")

    private Boolean regionAggregation;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "captcha_lock_time")

    private Integer captchaLockTime;

    public UpdateFrequencyControlRuleRequestBody withName(String name) {
        this.name = name;
        return this;
    }

    /**
     * 规则名称。只能由中文、字母、数字、下划线、连字符、冒号和英文句号组成，且不能超过128个字符长度。
     * @return name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public UpdateFrequencyControlRuleRequestBody withLimitNum(Integer limitNum) {
        this.limitNum = limitNum;
        return this;
    }

    /**
     * 限速频率，单位为次，范围为1~2147483647（即2^31-1）。
     * @return limitNum
     */
    public Integer getLimitNum() {
        return limitNum;
    }

    public void setLimitNum(Integer limitNum) {
        this.limitNum = limitNum;
    }

    public UpdateFrequencyControlRuleRequestBody withLimitPeriod(Integer limitPeriod) {
        this.limitPeriod = limitPeriod;
        return this;
    }

    /**
     * 限速周期，单位为秒，范围1~3600。
     * @return limitPeriod
     */
    public Integer getLimitPeriod() {
        return limitPeriod;
    }

    public void setLimitPeriod(Integer limitPeriod) {
        this.limitPeriod = limitPeriod;
    }

    public UpdateFrequencyControlRuleRequestBody withLockTime(Integer lockTime) {
        this.lockTime = lockTime;
        return this;
    }

    /**
     * 阻断时长，单位为秒，范围0~65535。仅防护动作为阻断（BLOCK）时生效。
     * @return lockTime
     */
    public Integer getLockTime() {
        return lockTime;
    }

    public void setLockTime(Integer lockTime) {
        this.lockTime = lockTime;
    }

    public UpdateFrequencyControlRuleRequestBody withTagType(String tagType) {
        this.tagType = tagType;
        return this;
    }

    /**
     * 限速模式：源限速、目的限速。 源限速： - ip：IP限速，根据IP区分单个Web访问者。 - cookie：用户限速，根据Cookie键值区分单个Web访问者。 - header：用户限速，根据Header区分单个Web访问者。 - other：根据Referer（自定义请求访问的来源）字段区分单个Web访问者。  目的限速： - policy：策略限速。 - domain：域名限速。 - url：url限速。
     * @return tagType
     */
    public String getTagType() {
        return tagType;
    }

    public void setTagType(String tagType) {
        this.tagType = tagType;
    }

    public UpdateFrequencyControlRuleRequestBody withTagIndex(String tagIndex) {
        this.tagIndex = tagIndex;
        return this;
    }

    /**
     * 用户标识，当限速模式为用户限速（cookie或header）时，需要传该参数。只能由字母、数字、下划线、连字符和英文句号组成，且不能超过2048个字符长度。 选择cookie时，设置cookie字段名，即用户需要根据网站实际情况配置唯一可识别Web访问者的cookie中的某属性变量名。用户标识的cookie，不支持正则，必须完全匹配。例如：如果网站使用cookie中的某个字段name唯一标识用户，那么可以选取name字段来区分Web访问者。 选择header时，设置需要防护的自定义HTTP首部，即用户需要根据网站实际情况配置可识别Web访问者的HTTP首部。
     * @return tagIndex
     */
    public String getTagIndex() {
        return tagIndex;
    }

    public void setTagIndex(String tagIndex) {
        this.tagIndex = tagIndex;
    }

    public UpdateFrequencyControlRuleRequestBody withTagCondition(TagCondition tagCondition) {
        this.tagCondition = tagCondition;
        return this;
    }

    public UpdateFrequencyControlRuleRequestBody withTagCondition(Consumer<TagCondition> tagConditionSetter) {
        if (this.tagCondition == null) {
            this.tagCondition = new TagCondition();
            tagConditionSetter.accept(this.tagCondition);
        }

        return this;
    }

    /**
     * Get tagCondition
     * @return tagCondition
     */
    public TagCondition getTagCondition() {
        return tagCondition;
    }

    public void setTagCondition(TagCondition tagCondition) {
        this.tagCondition = tagCondition;
    }

    public UpdateFrequencyControlRuleRequestBody withAction(ActionInfo action) {
        this.action = action;
        return this;
    }

    public UpdateFrequencyControlRuleRequestBody withAction(Consumer<ActionInfo> actionSetter) {
        if (this.action == null) {
            this.action = new ActionInfo();
            actionSetter.accept(this.action);
        }

        return this;
    }

    /**
     * Get action
     * @return action
     */
    public ActionInfo getAction() {
        return action;
    }

    public void setAction(ActionInfo action) {
        this.action = action;
    }

    public UpdateFrequencyControlRuleRequestBody withConditions(List<FrequencyControlCondition> conditions) {
        this.conditions = conditions;
        return this;
    }

    public UpdateFrequencyControlRuleRequestBody addConditionsItem(FrequencyControlCondition conditionsItem) {
        if (this.conditions == null) {
            this.conditions = new ArrayList<>();
        }
        this.conditions.add(conditionsItem);
        return this;
    }

    public UpdateFrequencyControlRuleRequestBody withConditions(
        Consumer<List<FrequencyControlCondition>> conditionsSetter) {
        if (this.conditions == null) {
            this.conditions = new ArrayList<>();
        }
        conditionsSetter.accept(this.conditions);
        return this;
    }

    /**
     * 限速条件。
     * @return conditions
     */
    public List<FrequencyControlCondition> getConditions() {
        return conditions;
    }

    public void setConditions(List<FrequencyControlCondition> conditions) {
        this.conditions = conditions;
    }

    public UpdateFrequencyControlRuleRequestBody withUnlockNum(Integer unlockNum) {
        this.unlockNum = unlockNum;
        return this;
    }

    /**
     * 放行频率，单位为次，范围为0~limit_num值，周期同限速周期。当防护动作类型为dynamic_block（动态阻断）时，传该字段必填数。
     * @return unlockNum
     */
    public Integer getUnlockNum() {
        return unlockNum;
    }

    public void setUnlockNum(Integer unlockNum) {
        this.unlockNum = unlockNum;
    }

    public UpdateFrequencyControlRuleRequestBody withDomainAggregation(Boolean domainAggregation) {
        this.domainAggregation = domainAggregation;
        return this;
    }

    /**
     * 域名聚合统计。不支持策略限速。 - true：开启。 - false：关闭。
     * @return domainAggregation
     */
    public Boolean getDomainAggregation() {
        return domainAggregation;
    }

    public void setDomainAggregation(Boolean domainAggregation) {
        this.domainAggregation = domainAggregation;
    }

    public UpdateFrequencyControlRuleRequestBody withRegionAggregation(Boolean regionAggregation) {
        this.regionAggregation = regionAggregation;
        return this;
    }

    /**
     * 全局计数。仅支持源限速，目的限速模式下默认开启。 - true：开启。 - false：关闭。
     * @return regionAggregation
     */
    public Boolean getRegionAggregation() {
        return regionAggregation;
    }

    public void setRegionAggregation(Boolean regionAggregation) {
        this.regionAggregation = regionAggregation;
    }

    public UpdateFrequencyControlRuleRequestBody withCaptchaLockTime(Integer captchaLockTime) {
        this.captchaLockTime = captchaLockTime;
        return this;
    }

    /**
     * 锁定验证。防护动作为人机验证时，可设置锁定验证时间。当人机验证未通过，在设定时间内的访问都要进行验证。 输入值必须在0到3600之间，当值大于0时，不能小于limit_period限速周期。
     * minimum: 0
     * maximum: 3600
     * @return captchaLockTime
     */
    public Integer getCaptchaLockTime() {
        return captchaLockTime;
    }

    public void setCaptchaLockTime(Integer captchaLockTime) {
        this.captchaLockTime = captchaLockTime;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UpdateFrequencyControlRuleRequestBody that = (UpdateFrequencyControlRuleRequestBody) obj;
        return Objects.equals(this.name, that.name) && Objects.equals(this.limitNum, that.limitNum)
            && Objects.equals(this.limitPeriod, that.limitPeriod) && Objects.equals(this.lockTime, that.lockTime)
            && Objects.equals(this.tagType, that.tagType) && Objects.equals(this.tagIndex, that.tagIndex)
            && Objects.equals(this.tagCondition, that.tagCondition) && Objects.equals(this.action, that.action)
            && Objects.equals(this.conditions, that.conditions) && Objects.equals(this.unlockNum, that.unlockNum)
            && Objects.equals(this.domainAggregation, that.domainAggregation)
            && Objects.equals(this.regionAggregation, that.regionAggregation)
            && Objects.equals(this.captchaLockTime, that.captchaLockTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name,
            limitNum,
            limitPeriod,
            lockTime,
            tagType,
            tagIndex,
            tagCondition,
            action,
            conditions,
            unlockNum,
            domainAggregation,
            regionAggregation,
            captchaLockTime);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UpdateFrequencyControlRuleRequestBody {\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    limitNum: ").append(toIndentedString(limitNum)).append("\n");
        sb.append("    limitPeriod: ").append(toIndentedString(limitPeriod)).append("\n");
        sb.append("    lockTime: ").append(toIndentedString(lockTime)).append("\n");
        sb.append("    tagType: ").append(toIndentedString(tagType)).append("\n");
        sb.append("    tagIndex: ").append(toIndentedString(tagIndex)).append("\n");
        sb.append("    tagCondition: ").append(toIndentedString(tagCondition)).append("\n");
        sb.append("    action: ").append(toIndentedString(action)).append("\n");
        sb.append("    conditions: ").append(toIndentedString(conditions)).append("\n");
        sb.append("    unlockNum: ").append(toIndentedString(unlockNum)).append("\n");
        sb.append("    domainAggregation: ").append(toIndentedString(domainAggregation)).append("\n");
        sb.append("    regionAggregation: ").append(toIndentedString(regionAggregation)).append("\n");
        sb.append("    captchaLockTime: ").append(toIndentedString(captchaLockTime)).append("\n");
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
