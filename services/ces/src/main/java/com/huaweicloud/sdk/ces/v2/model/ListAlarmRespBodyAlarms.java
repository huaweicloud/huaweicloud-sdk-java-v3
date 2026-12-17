package com.huaweicloud.sdk.ces.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * ListAlarmRespBodyAlarms
 */
public class ListAlarmRespBodyAlarms {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "alarm_id")

    private String alarmId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "name")

    private String name;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "description")

    private String description;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "namespace")

    private String namespace;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "policies")

    private List<PolicyResp> policies = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "resources")

    private List<ResourcesInListResp> resources = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "type")

    private AlarmTypeResp type;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "rule_type")

    private RuleTypeResp ruleType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enabled")

    private Boolean enabled;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "ignore_insufficient_data")

    private Boolean ignoreInsufficientData;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "no_data_processing_mode")

    private NoDataProcessingMode noDataProcessingMode;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "notification_enabled")

    private Boolean notificationEnabled;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "alarm_notifications")

    private List<NotificationResp> alarmNotifications = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "ok_notifications")

    private List<NotificationResp> okNotifications = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "notification_begin_time")

    private String notificationBeginTime;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "notification_end_time")

    private String notificationEndTime;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "effective_timezone")

    private String effectiveTimezone;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enterprise_project_id")

    private String enterpriseProjectId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "alarm_template_id")

    private String alarmTemplateId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "product_name")

    private String productName;

    /**
     * **参数解释**： 资源层级。 **取值范围**： - product：云产品。 - dimension：子维度。 
     */
    public static final class ResourceLevelEnum {

        /**
         * Enum PRODUCT for value: "product"
         */
        public static final ResourceLevelEnum PRODUCT = new ResourceLevelEnum("product");

        /**
         * Enum DIMENSION for value: "dimension"
         */
        public static final ResourceLevelEnum DIMENSION = new ResourceLevelEnum("dimension");

        private static final Map<String, ResourceLevelEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, ResourceLevelEnum> createStaticFields() {
            Map<String, ResourceLevelEnum> map = new HashMap<>();
            map.put("product", PRODUCT);
            map.put("dimension", DIMENSION);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        ResourceLevelEnum(String value) {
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
        public static ResourceLevelEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new ResourceLevelEnum(value));
        }

        public static ResourceLevelEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof ResourceLevelEnum) {
                return this.value.equals(((ResourceLevelEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "resource_level")

    private ResourceLevelEnum resourceLevel;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags")

    private List<ResourceTagResp> tags = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "composite_operator")

    private CompositeOperator compositeOperator;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "masked_resources")

    private List<OpenMaskedResourceResp> maskedResources = null;

    public ListAlarmRespBodyAlarms withAlarmId(String alarmId) {
        this.alarmId = alarmId;
        return this;
    }

    /**
     * **参数解释**： 告警规则id。如 al260110T163723S8DUtBVrM **取值范围**： 以al开头，只能由大写字母、小写字母、数字组成，长度为24个字符。 
     * @return alarmId
     */
    public String getAlarmId() {
        return alarmId;
    }

    public void setAlarmId(String alarmId) {
        this.alarmId = alarmId;
    }

    public ListAlarmRespBodyAlarms withName(String name) {
        this.name = name;
        return this;
    }

    /**
     * **参数解释**： 告警规则名称。     **取值范围**： 只能包含0-9/a-z/A-Z/_/-或汉字，长度1到128个字符。 
     * @return name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ListAlarmRespBodyAlarms withDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * **参数解释**： 告警规则描述信息。     **取值范围**： 长度为0到256个字符。 
     * @return description
     */
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ListAlarmRespBodyAlarms withNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }

    /**
     * **参数解释**： 查询服务的命名空间，各服务命名空间请参阅[[支持监控的服务列表](https://support.huaweicloud.com/api-ces/ces_03_0059.html)](tag:hc)[[支持监控的服务列表](https://support.huaweicloud.com/intl/zh-cn/api-ces/ces_03_0059.html)](tag:hk)[[支持监控的服务列表](https://support.huaweicloud.com/eu/en-us/api-ces/ces_03_0059.html)](tag:hws_eu)[[支持监控的服务列表](ces_03_0059.xml)](tag:ax,cmcc,ctc,dt,dt_test,hcso_dt,fcs,fcs_vm,mix,g42,hk_g42,hk_sbc,hk_tm,hk_vdf,hws_ocb,ocb,sbc,srg)。    **取值范围**： 格式为service.item，如SYS.ECS（弹性云服务器）；service和item必须是字符串，必须以字母开头，只能包含0-9/a-z/A-Z/_。字符串的长度为0到32个字符。 
     * @return namespace
     */
    public String getNamespace() {
        return namespace;
    }

    public void setNamespace(String namespace) {
        this.namespace = namespace;
    }

    public ListAlarmRespBodyAlarms withPolicies(List<PolicyResp> policies) {
        this.policies = policies;
        return this;
    }

    public ListAlarmRespBodyAlarms addPoliciesItem(PolicyResp policiesItem) {
        if (this.policies == null) {
            this.policies = new ArrayList<>();
        }
        this.policies.add(policiesItem);
        return this;
    }

    public ListAlarmRespBodyAlarms withPolicies(Consumer<List<PolicyResp>> policiesSetter) {
        if (this.policies == null) {
            this.policies = new ArrayList<>();
        }
        policiesSetter.accept(this.policies);
        return this;
    }

    /**
     * **参数解释**： 告警策略 **取值范围**： 最多包含100个策略。 
     * @return policies
     */
    public List<PolicyResp> getPolicies() {
        return policies;
    }

    public void setPolicies(List<PolicyResp> policies) {
        this.policies = policies;
    }

    public ListAlarmRespBodyAlarms withResources(List<ResourcesInListResp> resources) {
        this.resources = resources;
        return this;
    }

    public ListAlarmRespBodyAlarms addResourcesItem(ResourcesInListResp resourcesItem) {
        if (this.resources == null) {
            this.resources = new ArrayList<>();
        }
        this.resources.add(resourcesItem);
        return this;
    }

    public ListAlarmRespBodyAlarms withResources(Consumer<List<ResourcesInListResp>> resourcesSetter) {
        if (this.resources == null) {
            this.resources = new ArrayList<>();
        }
        resourcesSetter.accept(this.resources);
        return this;
    }

    /**
     * **参数解释**： 资源列表，关联资源需要使用[[查询告警规则资源列表](https://support.huaweicloud.com/api-ces/ListAlarmRuleResources.html)](tag:hc)[[查询告警规则资源列表](https://support.huaweicloud.com/intl/zh-cn/api-ces/ListAlarmRuleResources.html)](tag:hk)[[查询告警规则资源列表](https://support.huaweicloud.com/eu/en-us/api-ces/ListAlarmRuleResources.html)](tag:hws_eu)[[查询告警规则资源列表](ListAlarmRuleResources.xml)](tag:ax,cmcc,ctc,dt,dt_test,hcso_dt,fcs,fcs_vm,mix,g42,hk_g42,hk_sbc,hk_tm,hk_vdf,hws_ocb,ocb,sbc,srg)获取。 **取值范围**： 最多支持3000个资源。 
     * @return resources
     */
    public List<ResourcesInListResp> getResources() {
        return resources;
    }

    public void setResources(List<ResourcesInListResp> resources) {
        this.resources = resources;
    }

    public ListAlarmRespBodyAlarms withType(AlarmTypeResp type) {
        this.type = type;
        return this;
    }

    /**
     * Get type
     * @return type
     */
    public AlarmTypeResp getType() {
        return type;
    }

    public void setType(AlarmTypeResp type) {
        this.type = type;
    }

    public ListAlarmRespBodyAlarms withRuleType(RuleTypeResp ruleType) {
        this.ruleType = ruleType;
        return this;
    }

    /**
     * Get ruleType
     * @return ruleType
     */
    public RuleTypeResp getRuleType() {
        return ruleType;
    }

    public void setRuleType(RuleTypeResp ruleType) {
        this.ruleType = ruleType;
    }

    public ListAlarmRespBodyAlarms withEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    /**
     * **参数解释**： 是否开启告警规则。 **取值范围**： 布尔值。 - true:开启。 - false:关闭。 
     * @return enabled
     */
    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public ListAlarmRespBodyAlarms withIgnoreInsufficientData(Boolean ignoreInsufficientData) {
        this.ignoreInsufficientData = ignoreInsufficientData;
        return this;
    }

    /**
     * **参数解释**： 指标无数据上报时无数据处理方法，是否忽略数据不足状态的告警（废弃字段，请使用新参数no_data_processing_mode）。 **取值范围**： - true：忽略，不产生无数据告警。 - false：不忽略，产生无数据告警。 
     * @return ignoreInsufficientData
     */
    public Boolean getIgnoreInsufficientData() {
        return ignoreInsufficientData;
    }

    public void setIgnoreInsufficientData(Boolean ignoreInsufficientData) {
        this.ignoreInsufficientData = ignoreInsufficientData;
    }

    public ListAlarmRespBodyAlarms withNoDataProcessingMode(NoDataProcessingMode noDataProcessingMode) {
        this.noDataProcessingMode = noDataProcessingMode;
        return this;
    }

    /**
     * Get noDataProcessingMode
     * @return noDataProcessingMode
     */
    public NoDataProcessingMode getNoDataProcessingMode() {
        return noDataProcessingMode;
    }

    public void setNoDataProcessingMode(NoDataProcessingMode noDataProcessingMode) {
        this.noDataProcessingMode = noDataProcessingMode;
    }

    public ListAlarmRespBodyAlarms withNotificationEnabled(Boolean notificationEnabled) {
        this.notificationEnabled = notificationEnabled;
        return this;
    }

    /**
     * **参数解释**： 是否开启告警通知。     **取值范围**： 布尔值。 - true:开启。 - false:关闭。 
     * @return notificationEnabled
     */
    public Boolean getNotificationEnabled() {
        return notificationEnabled;
    }

    public void setNotificationEnabled(Boolean notificationEnabled) {
        this.notificationEnabled = notificationEnabled;
    }

    public ListAlarmRespBodyAlarms withAlarmNotifications(List<NotificationResp> alarmNotifications) {
        this.alarmNotifications = alarmNotifications;
        return this;
    }

    public ListAlarmRespBodyAlarms addAlarmNotificationsItem(NotificationResp alarmNotificationsItem) {
        if (this.alarmNotifications == null) {
            this.alarmNotifications = new ArrayList<>();
        }
        this.alarmNotifications.add(alarmNotificationsItem);
        return this;
    }

    public ListAlarmRespBodyAlarms withAlarmNotifications(Consumer<List<NotificationResp>> alarmNotificationsSetter) {
        if (this.alarmNotifications == null) {
            this.alarmNotifications = new ArrayList<>();
        }
        alarmNotificationsSetter.accept(this.alarmNotifications);
        return this;
    }

    /**
     * **参数解释**： 触发告警时，联系组/主题订阅的信息。 
     * @return alarmNotifications
     */
    public List<NotificationResp> getAlarmNotifications() {
        return alarmNotifications;
    }

    public void setAlarmNotifications(List<NotificationResp> alarmNotifications) {
        this.alarmNotifications = alarmNotifications;
    }

    public ListAlarmRespBodyAlarms withOkNotifications(List<NotificationResp> okNotifications) {
        this.okNotifications = okNotifications;
        return this;
    }

    public ListAlarmRespBodyAlarms addOkNotificationsItem(NotificationResp okNotificationsItem) {
        if (this.okNotifications == null) {
            this.okNotifications = new ArrayList<>();
        }
        this.okNotifications.add(okNotificationsItem);
        return this;
    }

    public ListAlarmRespBodyAlarms withOkNotifications(Consumer<List<NotificationResp>> okNotificationsSetter) {
        if (this.okNotifications == null) {
            this.okNotifications = new ArrayList<>();
        }
        okNotificationsSetter.accept(this.okNotifications);
        return this;
    }

    /**
     * **参数解释**： 告警恢复时，联系组/主题订阅的信息。 
     * @return okNotifications
     */
    public List<NotificationResp> getOkNotifications() {
        return okNotifications;
    }

    public void setOkNotifications(List<NotificationResp> okNotifications) {
        this.okNotifications = okNotifications;
    }

    public ListAlarmRespBodyAlarms withNotificationBeginTime(String notificationBeginTime) {
        this.notificationBeginTime = notificationBeginTime;
        return this;
    }

    /**
     * **参数解释**： 告警通知开启时间，如：00:00。 **取值范围**： 只能包含数字、“:”，长度为1到64个字符。 
     * @return notificationBeginTime
     */
    public String getNotificationBeginTime() {
        return notificationBeginTime;
    }

    public void setNotificationBeginTime(String notificationBeginTime) {
        this.notificationBeginTime = notificationBeginTime;
    }

    public ListAlarmRespBodyAlarms withNotificationEndTime(String notificationEndTime) {
        this.notificationEndTime = notificationEndTime;
        return this;
    }

    /**
     * **参数解释**： 告警通知关闭时间。如 08:00   **取值范围**： 只能包含数字、“:”，长度为1到64个字符。 
     * @return notificationEndTime
     */
    public String getNotificationEndTime() {
        return notificationEndTime;
    }

    public void setNotificationEndTime(String notificationEndTime) {
        this.notificationEndTime = notificationEndTime;
    }

    public ListAlarmRespBodyAlarms withEffectiveTimezone(String effectiveTimezone) {
        this.effectiveTimezone = effectiveTimezone;
        return this;
    }

    /**
     * **参数解释**： 时区，形如：\"GMT-08:00\"、\"GMT+08:00\"、\"GMT+0:00\"。    **取值范围**： 长度为1到16个字符。 
     * @return effectiveTimezone
     */
    public String getEffectiveTimezone() {
        return effectiveTimezone;
    }

    public void setEffectiveTimezone(String effectiveTimezone) {
        this.effectiveTimezone = effectiveTimezone;
    }

    public ListAlarmRespBodyAlarms withEnterpriseProjectId(String enterpriseProjectId) {
        this.enterpriseProjectId = enterpriseProjectId;
        return this;
    }

    /**
     * **参数解释**： 企业项目ID。如何查询企业项目ID，请参考[[获取企业项目ID](https://support.huaweicloud.com/api-ces/ces_03_0061.html)](tag:hc)[[获取企业项目ID](https://support.huaweicloud.com/intl/zh-cn/api-ces/ces_03_0061.html)](tag:hk)[[获取企业项目ID](https://support.huaweicloud.com/eu/en-us/api-ces/ces_03_0061.html)](tag:hws_eu)[[获取企业项目ID](ces_03_0061.xml)](tag:ax,cmcc,ctc,dt,dt_test,hcso_dt,fcs,fcs_vm,mix,g42,hk_g42,hk_sbc,hk_tm,hk_vdf,hws_ocb,ocb,sbc,srg)。     **取值范围**： 只能包含小写字母、数字、“-”。0 代表默认企业项目ID。 
     * @return enterpriseProjectId
     */
    public String getEnterpriseProjectId() {
        return enterpriseProjectId;
    }

    public void setEnterpriseProjectId(String enterpriseProjectId) {
        this.enterpriseProjectId = enterpriseProjectId;
    }

    public ListAlarmRespBodyAlarms withAlarmTemplateId(String alarmTemplateId) {
        this.alarmTemplateId = alarmTemplateId;
        return this;
    }

    /**
     * **参数解释**： 告警规则关联告警模板ID     **取值范围**： 以at开头，只包含字母、数字，长度为2到64个字符。 
     * @return alarmTemplateId
     */
    public String getAlarmTemplateId() {
        return alarmTemplateId;
    }

    public void setAlarmTemplateId(String alarmTemplateId) {
        this.alarmTemplateId = alarmTemplateId;
    }

    public ListAlarmRespBodyAlarms withProductName(String productName) {
        this.productName = productName;
        return this;
    }

    /**
     * **参数解释**： 一般由\"服务命名空间,服务首层维度名称\"组成，如\"SYS.ECS,instance_id\"。 **取值范围**： 长度为0到128个字符。 
     * @return productName
     */
    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public ListAlarmRespBodyAlarms withResourceLevel(ResourceLevelEnum resourceLevel) {
        this.resourceLevel = resourceLevel;
        return this;
    }

    /**
     * **参数解释**： 资源层级。 **取值范围**： - product：云产品。 - dimension：子维度。 
     * @return resourceLevel
     */
    public ResourceLevelEnum getResourceLevel() {
        return resourceLevel;
    }

    public void setResourceLevel(ResourceLevelEnum resourceLevel) {
        this.resourceLevel = resourceLevel;
    }

    public ListAlarmRespBodyAlarms withTags(List<ResourceTagResp> tags) {
        this.tags = tags;
        return this;
    }

    public ListAlarmRespBodyAlarms addTagsItem(ResourceTagResp tagsItem) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        this.tags.add(tagsItem);
        return this;
    }

    public ListAlarmRespBodyAlarms withTags(Consumer<List<ResourceTagResp>> tagsSetter) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        tagsSetter.accept(this.tags);
        return this;
    }

    /**
     * **参数解释**： 租户标签列表 **取值范围**： 最多支持20个标签。 
     * @return tags
     */
    public List<ResourceTagResp> getTags() {
        return tags;
    }

    public void setTags(List<ResourceTagResp> tags) {
        this.tags = tags;
    }

    public ListAlarmRespBodyAlarms withCompositeOperator(CompositeOperator compositeOperator) {
        this.compositeOperator = compositeOperator;
        return this;
    }

    /**
     * Get compositeOperator
     * @return compositeOperator
     */
    public CompositeOperator getCompositeOperator() {
        return compositeOperator;
    }

    public void setCompositeOperator(CompositeOperator compositeOperator) {
        this.compositeOperator = compositeOperator;
    }

    public ListAlarmRespBodyAlarms withMaskedResources(List<OpenMaskedResourceResp> maskedResources) {
        this.maskedResources = maskedResources;
        return this;
    }

    public ListAlarmRespBodyAlarms addMaskedResourcesItem(OpenMaskedResourceResp maskedResourcesItem) {
        if (this.maskedResources == null) {
            this.maskedResources = new ArrayList<>();
        }
        this.maskedResources.add(maskedResourcesItem);
        return this;
    }

    public ListAlarmRespBodyAlarms withMaskedResources(Consumer<List<OpenMaskedResourceResp>> maskedResourcesSetter) {
        if (this.maskedResources == null) {
            this.maskedResources = new ArrayList<>();
        }
        maskedResourcesSetter.accept(this.maskedResources);
        return this;
    }

    /**
     * **参数解释**： 排除资源列表。 **取值范围**: 默认支持100个资源，可通过[[配额申请](https://support.huaweicloud.com/usermanual-ces/zh-cn_topic_0154940152.html)](tag:hc)[[配额申请](https://support.huaweicloud.com/intl/zh-cn/usermanual-ces/zh-cn_topic_0154940152.html)](tag:hk)[[配额申请](https://support.huaweicloud.com/eu/usermanual-ces/en-us_topic_0154940152.html)](tag:hws_eu)[《云监控服务用户指南》中“配额管理”章节](tag:ax,cmcc,ctc,dt,dt_test,hcso_dt,fcs,fcs_vm,mix,g42,hk_g42,hk_sbc,hk_tm,hk_vdf,hws_ocb,ocb,sbc,srg)增加配额。 
     * @return maskedResources
     */
    public List<OpenMaskedResourceResp> getMaskedResources() {
        return maskedResources;
    }

    public void setMaskedResources(List<OpenMaskedResourceResp> maskedResources) {
        this.maskedResources = maskedResources;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListAlarmRespBodyAlarms that = (ListAlarmRespBodyAlarms) obj;
        return Objects.equals(this.alarmId, that.alarmId) && Objects.equals(this.name, that.name)
            && Objects.equals(this.description, that.description) && Objects.equals(this.namespace, that.namespace)
            && Objects.equals(this.policies, that.policies) && Objects.equals(this.resources, that.resources)
            && Objects.equals(this.type, that.type) && Objects.equals(this.ruleType, that.ruleType)
            && Objects.equals(this.enabled, that.enabled)
            && Objects.equals(this.ignoreInsufficientData, that.ignoreInsufficientData)
            && Objects.equals(this.noDataProcessingMode, that.noDataProcessingMode)
            && Objects.equals(this.notificationEnabled, that.notificationEnabled)
            && Objects.equals(this.alarmNotifications, that.alarmNotifications)
            && Objects.equals(this.okNotifications, that.okNotifications)
            && Objects.equals(this.notificationBeginTime, that.notificationBeginTime)
            && Objects.equals(this.notificationEndTime, that.notificationEndTime)
            && Objects.equals(this.effectiveTimezone, that.effectiveTimezone)
            && Objects.equals(this.enterpriseProjectId, that.enterpriseProjectId)
            && Objects.equals(this.alarmTemplateId, that.alarmTemplateId)
            && Objects.equals(this.productName, that.productName)
            && Objects.equals(this.resourceLevel, that.resourceLevel) && Objects.equals(this.tags, that.tags)
            && Objects.equals(this.compositeOperator, that.compositeOperator)
            && Objects.equals(this.maskedResources, that.maskedResources);
    }

    @Override
    public int hashCode() {
        return Objects.hash(alarmId,
            name,
            description,
            namespace,
            policies,
            resources,
            type,
            ruleType,
            enabled,
            ignoreInsufficientData,
            noDataProcessingMode,
            notificationEnabled,
            alarmNotifications,
            okNotifications,
            notificationBeginTime,
            notificationEndTime,
            effectiveTimezone,
            enterpriseProjectId,
            alarmTemplateId,
            productName,
            resourceLevel,
            tags,
            compositeOperator,
            maskedResources);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListAlarmRespBodyAlarms {\n");
        sb.append("    alarmId: ").append(toIndentedString(alarmId)).append("\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
        sb.append("    namespace: ").append(toIndentedString(namespace)).append("\n");
        sb.append("    policies: ").append(toIndentedString(policies)).append("\n");
        sb.append("    resources: ").append(toIndentedString(resources)).append("\n");
        sb.append("    type: ").append(toIndentedString(type)).append("\n");
        sb.append("    ruleType: ").append(toIndentedString(ruleType)).append("\n");
        sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
        sb.append("    ignoreInsufficientData: ").append(toIndentedString(ignoreInsufficientData)).append("\n");
        sb.append("    noDataProcessingMode: ").append(toIndentedString(noDataProcessingMode)).append("\n");
        sb.append("    notificationEnabled: ").append(toIndentedString(notificationEnabled)).append("\n");
        sb.append("    alarmNotifications: ").append(toIndentedString(alarmNotifications)).append("\n");
        sb.append("    okNotifications: ").append(toIndentedString(okNotifications)).append("\n");
        sb.append("    notificationBeginTime: ").append(toIndentedString(notificationBeginTime)).append("\n");
        sb.append("    notificationEndTime: ").append(toIndentedString(notificationEndTime)).append("\n");
        sb.append("    effectiveTimezone: ").append(toIndentedString(effectiveTimezone)).append("\n");
        sb.append("    enterpriseProjectId: ").append(toIndentedString(enterpriseProjectId)).append("\n");
        sb.append("    alarmTemplateId: ").append(toIndentedString(alarmTemplateId)).append("\n");
        sb.append("    productName: ").append(toIndentedString(productName)).append("\n");
        sb.append("    resourceLevel: ").append(toIndentedString(resourceLevel)).append("\n");
        sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
        sb.append("    compositeOperator: ").append(toIndentedString(compositeOperator)).append("\n");
        sb.append("    maskedResources: ").append(toIndentedString(maskedResources)).append("\n");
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
