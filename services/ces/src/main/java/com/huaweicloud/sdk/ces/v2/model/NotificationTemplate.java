package com.huaweicloud.sdk.ces.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * 通知模板信息
 */
public class NotificationTemplate {

    /**
     * **参数解释**： 通知内容模板类型。 **约束限制**： 不涉及。 **取值范围**： - sms:短信 - email: 邮件 - http(s)：http或者https - smn：SMN - welink：Welink - dingding：钉钉 - wechat：企业微信 - feishu：飞书 **默认取值**： 不涉及。 
     */
    public static final class NoticeTypeEnum {

        /**
         * Enum SMS for value: "sms"
         */
        public static final NoticeTypeEnum SMS = new NoticeTypeEnum("sms");

        /**
         * Enum EMAIL for value: "email"
         */
        public static final NoticeTypeEnum EMAIL = new NoticeTypeEnum("email");

        /**
         * Enum HTTP_S_ for value: "http(s)"
         */
        public static final NoticeTypeEnum HTTP_S_ = new NoticeTypeEnum("http(s)");

        /**
         * Enum SMN for value: "smn"
         */
        public static final NoticeTypeEnum SMN = new NoticeTypeEnum("smn");

        /**
         * Enum WELINK for value: "welink"
         */
        public static final NoticeTypeEnum WELINK = new NoticeTypeEnum("welink");

        /**
         * Enum DINGDING for value: "dingding"
         */
        public static final NoticeTypeEnum DINGDING = new NoticeTypeEnum("dingding");

        /**
         * Enum WECHAT for value: "wechat"
         */
        public static final NoticeTypeEnum WECHAT = new NoticeTypeEnum("wechat");

        /**
         * Enum FEISHU for value: "feishu"
         */
        public static final NoticeTypeEnum FEISHU = new NoticeTypeEnum("feishu");

        private static final Map<String, NoticeTypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, NoticeTypeEnum> createStaticFields() {
            Map<String, NoticeTypeEnum> map = new HashMap<>();
            map.put("sms", SMS);
            map.put("email", EMAIL);
            map.put("http(s)", HTTP_S_);
            map.put("smn", SMN);
            map.put("welink", WELINK);
            map.put("dingding", DINGDING);
            map.put("wechat", WECHAT);
            map.put("feishu", FEISHU);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        NoticeTypeEnum(String value) {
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
        public static NoticeTypeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new NoticeTypeEnum(value));
        }

        public static NoticeTypeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof NoticeTypeEnum) {
                return this.value.equals(((NoticeTypeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "notice_type")

    private NoticeTypeEnum noticeType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "alarm_notification_template_id")

    private String alarmNotificationTemplateId;

    public NotificationTemplate withNoticeType(NoticeTypeEnum noticeType) {
        this.noticeType = noticeType;
        return this;
    }

    /**
     * **参数解释**： 通知内容模板类型。 **约束限制**： 不涉及。 **取值范围**： - sms:短信 - email: 邮件 - http(s)：http或者https - smn：SMN - welink：Welink - dingding：钉钉 - wechat：企业微信 - feishu：飞书 **默认取值**： 不涉及。 
     * @return noticeType
     */
    public NoticeTypeEnum getNoticeType() {
        return noticeType;
    }

    public void setNoticeType(NoticeTypeEnum noticeType) {
        this.noticeType = noticeType;
    }

    public NotificationTemplate withAlarmNotificationTemplateId(String alarmNotificationTemplateId) {
        this.alarmNotificationTemplateId = alarmNotificationTemplateId;
        return this;
    }

    /**
     * **参数解释**： 通知内容模板ID。 **约束限制**： 不涉及。 **取值范围**： 长度0到64字符。 **默认取值**： 不涉及。 
     * @return alarmNotificationTemplateId
     */
    public String getAlarmNotificationTemplateId() {
        return alarmNotificationTemplateId;
    }

    public void setAlarmNotificationTemplateId(String alarmNotificationTemplateId) {
        this.alarmNotificationTemplateId = alarmNotificationTemplateId;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NotificationTemplate that = (NotificationTemplate) obj;
        return Objects.equals(this.noticeType, that.noticeType)
            && Objects.equals(this.alarmNotificationTemplateId, that.alarmNotificationTemplateId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(noticeType, alarmNotificationTemplateId);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class NotificationTemplate {\n");
        sb.append("    noticeType: ").append(toIndentedString(noticeType)).append("\n");
        sb.append("    alarmNotificationTemplateId: ")
            .append(toIndentedString(alarmNotificationTemplateId))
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
