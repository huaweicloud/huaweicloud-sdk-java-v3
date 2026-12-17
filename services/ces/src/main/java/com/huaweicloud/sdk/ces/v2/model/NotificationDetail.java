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
 * **参数解释**： 资源分组的通知配置信息。 **约束限制**： 不涉及。 
 */
public class NotificationDetail {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "notification_enabled")

    private Boolean notificationEnabled;

    /**
     * **参数解释**： 通知方式。 **约束限制**： 不涉及。 **取值范围**： - NOTIFICATION_POLICY：通知策略 - NOTIFICATION_GROUP：联系组 - TOPIC_SUBSCRIPTION：主题订阅 **默认取值**： 不涉及。 
     */
    public static final class NotificationMannerEnum {

        /**
         * Enum NOTIFICATION_POLICY for value: "NOTIFICATION_POLICY"
         */
        public static final NotificationMannerEnum NOTIFICATION_POLICY =
            new NotificationMannerEnum("NOTIFICATION_POLICY");

        /**
         * Enum NOTIFICATION_GROUP for value: "NOTIFICATION_GROUP"
         */
        public static final NotificationMannerEnum NOTIFICATION_GROUP =
            new NotificationMannerEnum("NOTIFICATION_GROUP");

        /**
         * Enum TOPIC_SUBSCRIPTION for value: "TOPIC_SUBSCRIPTION"
         */
        public static final NotificationMannerEnum TOPIC_SUBSCRIPTION =
            new NotificationMannerEnum("TOPIC_SUBSCRIPTION");

        private static final Map<String, NotificationMannerEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, NotificationMannerEnum> createStaticFields() {
            Map<String, NotificationMannerEnum> map = new HashMap<>();
            map.put("NOTIFICATION_POLICY", NOTIFICATION_POLICY);
            map.put("NOTIFICATION_GROUP", NOTIFICATION_GROUP);
            map.put("TOPIC_SUBSCRIPTION", TOPIC_SUBSCRIPTION);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        NotificationMannerEnum(String value) {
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
        public static NotificationMannerEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new NotificationMannerEnum(value));
        }

        public static NotificationMannerEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof NotificationMannerEnum) {
                return this.value.equals(((NotificationMannerEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "notification_manner")

    private NotificationMannerEnum notificationManner;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "notification_policy_ids")

    private List<String> notificationPolicyIds = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "notification_group_config")

    private NotificationConfig notificationGroupConfig;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "topic_subscription_config")

    private NotificationConfig topicSubscriptionConfig;

    public NotificationDetail withNotificationEnabled(Boolean notificationEnabled) {
        this.notificationEnabled = notificationEnabled;
        return this;
    }

    /**
     * **参数解释**： 告警通知开关。 **约束限制**： 不涉及。 **取值范围**： - true：启用 - false：不启用 **默认取值**： 不涉及。 
     * @return notificationEnabled
     */
    public Boolean getNotificationEnabled() {
        return notificationEnabled;
    }

    public void setNotificationEnabled(Boolean notificationEnabled) {
        this.notificationEnabled = notificationEnabled;
    }

    public NotificationDetail withNotificationManner(NotificationMannerEnum notificationManner) {
        this.notificationManner = notificationManner;
        return this;
    }

    /**
     * **参数解释**： 通知方式。 **约束限制**： 不涉及。 **取值范围**： - NOTIFICATION_POLICY：通知策略 - NOTIFICATION_GROUP：联系组 - TOPIC_SUBSCRIPTION：主题订阅 **默认取值**： 不涉及。 
     * @return notificationManner
     */
    public NotificationMannerEnum getNotificationManner() {
        return notificationManner;
    }

    public void setNotificationManner(NotificationMannerEnum notificationManner) {
        this.notificationManner = notificationManner;
    }

    public NotificationDetail withNotificationPolicyIds(List<String> notificationPolicyIds) {
        this.notificationPolicyIds = notificationPolicyIds;
        return this;
    }

    public NotificationDetail addNotificationPolicyIdsItem(String notificationPolicyIdsItem) {
        if (this.notificationPolicyIds == null) {
            this.notificationPolicyIds = new ArrayList<>();
        }
        this.notificationPolicyIds.add(notificationPolicyIdsItem);
        return this;
    }

    public NotificationDetail withNotificationPolicyIds(Consumer<List<String>> notificationPolicyIdsSetter) {
        if (this.notificationPolicyIds == null) {
            this.notificationPolicyIds = new ArrayList<>();
        }
        notificationPolicyIdsSetter.accept(this.notificationPolicyIds);
        return this;
    }

    /**
     * **参数解释**： 通知策略ID列表。 **约束限制**： 当通知方式为通知策略时（NOTIFICATION_POLICY），该字段不能为空。 **取值范围**： 列表长度为0到20。 **默认取值**： 不涉及。 
     * @return notificationPolicyIds
     */
    public List<String> getNotificationPolicyIds() {
        return notificationPolicyIds;
    }

    public void setNotificationPolicyIds(List<String> notificationPolicyIds) {
        this.notificationPolicyIds = notificationPolicyIds;
    }

    public NotificationDetail withNotificationGroupConfig(NotificationConfig notificationGroupConfig) {
        this.notificationGroupConfig = notificationGroupConfig;
        return this;
    }

    public NotificationDetail withNotificationGroupConfig(Consumer<NotificationConfig> notificationGroupConfigSetter) {
        if (this.notificationGroupConfig == null) {
            this.notificationGroupConfig = new NotificationConfig();
            notificationGroupConfigSetter.accept(this.notificationGroupConfig);
        }

        return this;
    }

    /**
     * Get notificationGroupConfig
     * @return notificationGroupConfig
     */
    public NotificationConfig getNotificationGroupConfig() {
        return notificationGroupConfig;
    }

    public void setNotificationGroupConfig(NotificationConfig notificationGroupConfig) {
        this.notificationGroupConfig = notificationGroupConfig;
    }

    public NotificationDetail withTopicSubscriptionConfig(NotificationConfig topicSubscriptionConfig) {
        this.topicSubscriptionConfig = topicSubscriptionConfig;
        return this;
    }

    public NotificationDetail withTopicSubscriptionConfig(Consumer<NotificationConfig> topicSubscriptionConfigSetter) {
        if (this.topicSubscriptionConfig == null) {
            this.topicSubscriptionConfig = new NotificationConfig();
            topicSubscriptionConfigSetter.accept(this.topicSubscriptionConfig);
        }

        return this;
    }

    /**
     * Get topicSubscriptionConfig
     * @return topicSubscriptionConfig
     */
    public NotificationConfig getTopicSubscriptionConfig() {
        return topicSubscriptionConfig;
    }

    public void setTopicSubscriptionConfig(NotificationConfig topicSubscriptionConfig) {
        this.topicSubscriptionConfig = topicSubscriptionConfig;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NotificationDetail that = (NotificationDetail) obj;
        return Objects.equals(this.notificationEnabled, that.notificationEnabled)
            && Objects.equals(this.notificationManner, that.notificationManner)
            && Objects.equals(this.notificationPolicyIds, that.notificationPolicyIds)
            && Objects.equals(this.notificationGroupConfig, that.notificationGroupConfig)
            && Objects.equals(this.topicSubscriptionConfig, that.topicSubscriptionConfig);
    }

    @Override
    public int hashCode() {
        return Objects.hash(notificationEnabled,
            notificationManner,
            notificationPolicyIds,
            notificationGroupConfig,
            topicSubscriptionConfig);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class NotificationDetail {\n");
        sb.append("    notificationEnabled: ").append(toIndentedString(notificationEnabled)).append("\n");
        sb.append("    notificationManner: ").append(toIndentedString(notificationManner)).append("\n");
        sb.append("    notificationPolicyIds: ").append(toIndentedString(notificationPolicyIds)).append("\n");
        sb.append("    notificationGroupConfig: ").append(toIndentedString(notificationGroupConfig)).append("\n");
        sb.append("    topicSubscriptionConfig: ").append(toIndentedString(topicSubscriptionConfig)).append("\n");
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
