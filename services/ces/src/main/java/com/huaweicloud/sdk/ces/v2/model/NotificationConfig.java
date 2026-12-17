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
 * NotificationConfig
 */
public class NotificationConfig {

    /**
     * Gets or Sets notificationActionTypes
     */
    public static final class NotificationActionTypesEnum {

        /**
         * Enum ALARM for value: "alarm"
         */
        public static final NotificationActionTypesEnum ALARM = new NotificationActionTypesEnum("alarm");

        /**
         * Enum OK for value: "ok"
         */
        public static final NotificationActionTypesEnum OK = new NotificationActionTypesEnum("ok");

        private static final Map<String, NotificationActionTypesEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, NotificationActionTypesEnum> createStaticFields() {
            Map<String, NotificationActionTypesEnum> map = new HashMap<>();
            map.put("alarm", ALARM);
            map.put("ok", OK);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        NotificationActionTypesEnum(String value) {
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
        public static NotificationActionTypesEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElse(new NotificationActionTypesEnum(value));
        }

        public static NotificationActionTypesEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof NotificationActionTypesEnum) {
                return this.value.equals(((NotificationActionTypesEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "notification_action_types")

    private List<NotificationActionTypesEnum> notificationActionTypes = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "validate_start_time")

    private String validateStartTime;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "validate_end_time")

    private String validateEndTime;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "effective_timezone")

    private String effectiveTimezone;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "notification_actions")

    private List<NotificationAction> notificationActions = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "notification_template_info")

    private NotificationTemplateInfo notificationTemplateInfo;

    public NotificationConfig withNotificationActionTypes(List<NotificationActionTypesEnum> notificationActionTypes) {
        this.notificationActionTypes = notificationActionTypes;
        return this;
    }

    public NotificationConfig addNotificationActionTypesItem(NotificationActionTypesEnum notificationActionTypesItem) {
        if (this.notificationActionTypes == null) {
            this.notificationActionTypes = new ArrayList<>();
        }
        this.notificationActionTypes.add(notificationActionTypesItem);
        return this;
    }

    public NotificationConfig withNotificationActionTypes(
        Consumer<List<NotificationActionTypesEnum>> notificationActionTypesSetter) {
        if (this.notificationActionTypes == null) {
            this.notificationActionTypes = new ArrayList<>();
        }
        notificationActionTypesSetter.accept(this.notificationActionTypes);
        return this;
    }

    /**
     * **参数解释**： 通知支持的动作类型配置（alarm：触发，ok：恢复）。 **约束限制**： 列表元素取值只能是alarm和ok。 **取值范围**： 列表长度为1到2。 **默认取值**： 不涉及。 
     * @return notificationActionTypes
     */
    public List<NotificationActionTypesEnum> getNotificationActionTypes() {
        return notificationActionTypes;
    }

    public void setNotificationActionTypes(List<NotificationActionTypesEnum> notificationActionTypes) {
        this.notificationActionTypes = notificationActionTypes;
    }

    public NotificationConfig withValidateStartTime(String validateStartTime) {
        this.validateStartTime = validateStartTime;
        return this;
    }

    /**
     * **参数解释**： 通知生效开始时间。 **约束限制**： 必须为时间值格式（00:00-23:59）。 **取值范围**： 时间范围为00:00到23:59。 **默认取值**： 不涉及。 
     * @return validateStartTime
     */
    public String getValidateStartTime() {
        return validateStartTime;
    }

    public void setValidateStartTime(String validateStartTime) {
        this.validateStartTime = validateStartTime;
    }

    public NotificationConfig withValidateEndTime(String validateEndTime) {
        this.validateEndTime = validateEndTime;
        return this;
    }

    /**
     * **参数解释**： 通知生效截止时间。 **约束限制**： 必须为时间值格式（00:00-23:59）。 **取值范围**： 时间范围为00:00到23:59。 **默认取值**： 不涉及。 
     * @return validateEndTime
     */
    public String getValidateEndTime() {
        return validateEndTime;
    }

    public void setValidateEndTime(String validateEndTime) {
        this.validateEndTime = validateEndTime;
    }

    public NotificationConfig withEffectiveTimezone(String effectiveTimezone) {
        this.effectiveTimezone = effectiveTimezone;
        return this;
    }

    /**
     * **参数解释**： 生效时间时区定义。 **约束限制**： 必须为时区格式。 **取值范围**： 不涉及。 **默认取值**： 不涉及。 
     * @return effectiveTimezone
     */
    public String getEffectiveTimezone() {
        return effectiveTimezone;
    }

    public void setEffectiveTimezone(String effectiveTimezone) {
        this.effectiveTimezone = effectiveTimezone;
    }

    public NotificationConfig withNotificationActions(List<NotificationAction> notificationActions) {
        this.notificationActions = notificationActions;
        return this;
    }

    public NotificationConfig addNotificationActionsItem(NotificationAction notificationActionsItem) {
        if (this.notificationActions == null) {
            this.notificationActions = new ArrayList<>();
        }
        this.notificationActions.add(notificationActionsItem);
        return this;
    }

    public NotificationConfig withNotificationActions(Consumer<List<NotificationAction>> notificationActionsSetter) {
        if (this.notificationActions == null) {
            this.notificationActions = new ArrayList<>();
        }
        notificationActionsSetter.accept(this.notificationActions);
        return this;
    }

    /**
     * **参数解释**： 通知终端列表。 **约束限制**： 不涉及。 **取值范围**： 列表对象数量为1到20。 **默认取值**： 不涉及。 
     * @return notificationActions
     */
    public List<NotificationAction> getNotificationActions() {
        return notificationActions;
    }

    public void setNotificationActions(List<NotificationAction> notificationActions) {
        this.notificationActions = notificationActions;
    }

    public NotificationConfig withNotificationTemplateInfo(NotificationTemplateInfo notificationTemplateInfo) {
        this.notificationTemplateInfo = notificationTemplateInfo;
        return this;
    }

    public NotificationConfig withNotificationTemplateInfo(
        Consumer<NotificationTemplateInfo> notificationTemplateInfoSetter) {
        if (this.notificationTemplateInfo == null) {
            this.notificationTemplateInfo = new NotificationTemplateInfo();
            notificationTemplateInfoSetter.accept(this.notificationTemplateInfo);
        }

        return this;
    }

    /**
     * Get notificationTemplateInfo
     * @return notificationTemplateInfo
     */
    public NotificationTemplateInfo getNotificationTemplateInfo() {
        return notificationTemplateInfo;
    }

    public void setNotificationTemplateInfo(NotificationTemplateInfo notificationTemplateInfo) {
        this.notificationTemplateInfo = notificationTemplateInfo;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NotificationConfig that = (NotificationConfig) obj;
        return Objects.equals(this.notificationActionTypes, that.notificationActionTypes)
            && Objects.equals(this.validateStartTime, that.validateStartTime)
            && Objects.equals(this.validateEndTime, that.validateEndTime)
            && Objects.equals(this.effectiveTimezone, that.effectiveTimezone)
            && Objects.equals(this.notificationActions, that.notificationActions)
            && Objects.equals(this.notificationTemplateInfo, that.notificationTemplateInfo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(notificationActionTypes,
            validateStartTime,
            validateEndTime,
            effectiveTimezone,
            notificationActions,
            notificationTemplateInfo);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class NotificationConfig {\n");
        sb.append("    notificationActionTypes: ").append(toIndentedString(notificationActionTypes)).append("\n");
        sb.append("    validateStartTime: ").append(toIndentedString(validateStartTime)).append("\n");
        sb.append("    validateEndTime: ").append(toIndentedString(validateEndTime)).append("\n");
        sb.append("    effectiveTimezone: ").append(toIndentedString(effectiveTimezone)).append("\n");
        sb.append("    notificationActions: ").append(toIndentedString(notificationActions)).append("\n");
        sb.append("    notificationTemplateInfo: ").append(toIndentedString(notificationTemplateInfo)).append("\n");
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
