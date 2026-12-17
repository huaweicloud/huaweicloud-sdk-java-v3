package com.huaweicloud.sdk.aad.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.huaweicloud.sdk.core.SdkResponse;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Response Object
 */
public class AddFrequencyControlRuleResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "name")

    private String name;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "limit_num")

    private String limitNum;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "limit_period")

    private String limitPeriod;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "lock_time")

    private String lockTime;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tag_type")

    private String tagType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tag_index")

    private String tagIndex;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "action")

    private ActionInfo action;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tag_condition")

    private TagCondition tagCondition;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "id")

    private String id;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "conditions")

    private List<FrequencyControlCondition> conditions = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "domain_aggregation")

    private Boolean domainAggregation;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "region_aggregation")

    private Boolean regionAggregation;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "captcha_lock_time")

    private Integer captchaLockTime;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "grayscale_time")

    private Boolean grayscaleTime;

    public AddFrequencyControlRuleResponse withName(String name) {
        this.name = name;
        return this;
    }

    /**
     * 规则名称。
     * @return name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public AddFrequencyControlRuleResponse withLimitNum(String limitNum) {
        this.limitNum = limitNum;
        return this;
    }

    /**
     * 限速频率。
     * @return limitNum
     */
    public String getLimitNum() {
        return limitNum;
    }

    public void setLimitNum(String limitNum) {
        this.limitNum = limitNum;
    }

    public AddFrequencyControlRuleResponse withLimitPeriod(String limitPeriod) {
        this.limitPeriod = limitPeriod;
        return this;
    }

    /**
     * 限速周期。
     * @return limitPeriod
     */
    public String getLimitPeriod() {
        return limitPeriod;
    }

    public void setLimitPeriod(String limitPeriod) {
        this.limitPeriod = limitPeriod;
    }

    public AddFrequencyControlRuleResponse withLockTime(String lockTime) {
        this.lockTime = lockTime;
        return this;
    }

    /**
     * 阻断时长。
     * @return lockTime
     */
    public String getLockTime() {
        return lockTime;
    }

    public void setLockTime(String lockTime) {
        this.lockTime = lockTime;
    }

    public AddFrequencyControlRuleResponse withTagType(String tagType) {
        this.tagType = tagType;
        return this;
    }

    /**
     * 限速模式。
     * @return tagType
     */
    public String getTagType() {
        return tagType;
    }

    public void setTagType(String tagType) {
        this.tagType = tagType;
    }

    public AddFrequencyControlRuleResponse withTagIndex(String tagIndex) {
        this.tagIndex = tagIndex;
        return this;
    }

    /**
     * 用户标识。
     * @return tagIndex
     */
    public String getTagIndex() {
        return tagIndex;
    }

    public void setTagIndex(String tagIndex) {
        this.tagIndex = tagIndex;
    }

    public AddFrequencyControlRuleResponse withAction(ActionInfo action) {
        this.action = action;
        return this;
    }

    public AddFrequencyControlRuleResponse withAction(Consumer<ActionInfo> actionSetter) {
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

    public AddFrequencyControlRuleResponse withTagCondition(TagCondition tagCondition) {
        this.tagCondition = tagCondition;
        return this;
    }

    public AddFrequencyControlRuleResponse withTagCondition(Consumer<TagCondition> tagConditionSetter) {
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

    public AddFrequencyControlRuleResponse withId(String id) {
        this.id = id;
        return this;
    }

    /**
     * 规则ID。
     * @return id
     */
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public AddFrequencyControlRuleResponse withConditions(List<FrequencyControlCondition> conditions) {
        this.conditions = conditions;
        return this;
    }

    public AddFrequencyControlRuleResponse addConditionsItem(FrequencyControlCondition conditionsItem) {
        if (this.conditions == null) {
            this.conditions = new ArrayList<>();
        }
        this.conditions.add(conditionsItem);
        return this;
    }

    public AddFrequencyControlRuleResponse withConditions(Consumer<List<FrequencyControlCondition>> conditionsSetter) {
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

    public AddFrequencyControlRuleResponse withDomainAggregation(Boolean domainAggregation) {
        this.domainAggregation = domainAggregation;
        return this;
    }

    /**
     * 域名聚合统计。
     * @return domainAggregation
     */
    public Boolean getDomainAggregation() {
        return domainAggregation;
    }

    public void setDomainAggregation(Boolean domainAggregation) {
        this.domainAggregation = domainAggregation;
    }

    public AddFrequencyControlRuleResponse withRegionAggregation(Boolean regionAggregation) {
        this.regionAggregation = regionAggregation;
        return this;
    }

    /**
     * 全局计数。
     * @return regionAggregation
     */
    public Boolean getRegionAggregation() {
        return regionAggregation;
    }

    public void setRegionAggregation(Boolean regionAggregation) {
        this.regionAggregation = regionAggregation;
    }

    public AddFrequencyControlRuleResponse withCaptchaLockTime(Integer captchaLockTime) {
        this.captchaLockTime = captchaLockTime;
        return this;
    }

    /**
     * 锁定验证。
     * @return captchaLockTime
     */
    public Integer getCaptchaLockTime() {
        return captchaLockTime;
    }

    public void setCaptchaLockTime(Integer captchaLockTime) {
        this.captchaLockTime = captchaLockTime;
    }

    public AddFrequencyControlRuleResponse withGrayscaleTime(Boolean grayscaleTime) {
        this.grayscaleTime = grayscaleTime;
        return this;
    }

    /**
     * 生效时间，是否灰度生效。 - false：立即生效。
     * @return grayscaleTime
     */
    public Boolean getGrayscaleTime() {
        return grayscaleTime;
    }

    public void setGrayscaleTime(Boolean grayscaleTime) {
        this.grayscaleTime = grayscaleTime;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AddFrequencyControlRuleResponse that = (AddFrequencyControlRuleResponse) obj;
        return Objects.equals(this.name, that.name) && Objects.equals(this.limitNum, that.limitNum)
            && Objects.equals(this.limitPeriod, that.limitPeriod) && Objects.equals(this.lockTime, that.lockTime)
            && Objects.equals(this.tagType, that.tagType) && Objects.equals(this.tagIndex, that.tagIndex)
            && Objects.equals(this.action, that.action) && Objects.equals(this.tagCondition, that.tagCondition)
            && Objects.equals(this.id, that.id) && Objects.equals(this.conditions, that.conditions)
            && Objects.equals(this.domainAggregation, that.domainAggregation)
            && Objects.equals(this.regionAggregation, that.regionAggregation)
            && Objects.equals(this.captchaLockTime, that.captchaLockTime)
            && Objects.equals(this.grayscaleTime, that.grayscaleTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name,
            limitNum,
            limitPeriod,
            lockTime,
            tagType,
            tagIndex,
            action,
            tagCondition,
            id,
            conditions,
            domainAggregation,
            regionAggregation,
            captchaLockTime,
            grayscaleTime);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class AddFrequencyControlRuleResponse {\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    limitNum: ").append(toIndentedString(limitNum)).append("\n");
        sb.append("    limitPeriod: ").append(toIndentedString(limitPeriod)).append("\n");
        sb.append("    lockTime: ").append(toIndentedString(lockTime)).append("\n");
        sb.append("    tagType: ").append(toIndentedString(tagType)).append("\n");
        sb.append("    tagIndex: ").append(toIndentedString(tagIndex)).append("\n");
        sb.append("    action: ").append(toIndentedString(action)).append("\n");
        sb.append("    tagCondition: ").append(toIndentedString(tagCondition)).append("\n");
        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    conditions: ").append(toIndentedString(conditions)).append("\n");
        sb.append("    domainAggregation: ").append(toIndentedString(domainAggregation)).append("\n");
        sb.append("    regionAggregation: ").append(toIndentedString(regionAggregation)).append("\n");
        sb.append("    captchaLockTime: ").append(toIndentedString(captchaLockTime)).append("\n");
        sb.append("    grayscaleTime: ").append(toIndentedString(grayscaleTime)).append("\n");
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
