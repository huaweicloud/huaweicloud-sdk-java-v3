package com.huaweicloud.sdk.workspace.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Request Object
 */
public class ExportClientVersionUsersRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "client_version")

    private String clientVersion;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "os_type")

    private String osType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "user_name")

    private String userName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "client_ip")

    private String clientIp;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "client_mac")

    private String clientMac;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "last_connect_time_start")

    private String lastConnectTimeStart;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "last_connect_time_end")

    private String lastConnectTimeEnd;

    /**
     * 导出文件语言（zh-cn/en-us）。
     */
    public static final class LanguageEnum {

        /**
         * Enum ZH_CN for value: "zh-cn"
         */
        public static final LanguageEnum ZH_CN = new LanguageEnum("zh-cn");

        /**
         * Enum EN_US for value: "en-us"
         */
        public static final LanguageEnum EN_US = new LanguageEnum("en-us");

        private static final Map<String, LanguageEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, LanguageEnum> createStaticFields() {
            Map<String, LanguageEnum> map = new HashMap<>();
            map.put("zh-cn", ZH_CN);
            map.put("en-us", EN_US);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        LanguageEnum(String value) {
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
        public static LanguageEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new LanguageEnum(value));
        }

        public static LanguageEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof LanguageEnum) {
                return this.value.equals(((LanguageEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "language")

    private LanguageEnum language;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "timezone")

    private String timezone;

    public ExportClientVersionUsersRequest withClientVersion(String clientVersion) {
        this.clientVersion = clientVersion;
        return this;
    }

    /**
     * 客户端版本号。
     * @return clientVersion
     */
    public String getClientVersion() {
        return clientVersion;
    }

    public void setClientVersion(String clientVersion) {
        this.clientVersion = clientVersion;
    }

    public ExportClientVersionUsersRequest withOsType(String osType) {
        this.osType = osType;
        return this;
    }

    /**
     * 操作系统类型（Linux/Windows/Android/Mac）。
     * @return osType
     */
    public String getOsType() {
        return osType;
    }

    public void setOsType(String osType) {
        this.osType = osType;
    }

    public ExportClientVersionUsersRequest withUserName(String userName) {
        this.userName = userName;
        return this;
    }

    /**
     * 用户名（模糊匹配）。
     * @return userName
     */
    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public ExportClientVersionUsersRequest withClientIp(String clientIp) {
        this.clientIp = clientIp;
        return this;
    }

    /**
     * 终端IP（精确匹配）。
     * @return clientIp
     */
    public String getClientIp() {
        return clientIp;
    }

    public void setClientIp(String clientIp) {
        this.clientIp = clientIp;
    }

    public ExportClientVersionUsersRequest withClientMac(String clientMac) {
        this.clientMac = clientMac;
        return this;
    }

    /**
     * 终端MAC地址（精确匹配）。
     * @return clientMac
     */
    public String getClientMac() {
        return clientMac;
    }

    public void setClientMac(String clientMac) {
        this.clientMac = clientMac;
    }

    public ExportClientVersionUsersRequest withLastConnectTimeStart(String lastConnectTimeStart) {
        this.lastConnectTimeStart = lastConnectTimeStart;
        return this;
    }

    /**
     * 最近连接时间起始（UTC ISO 8601格式，如2026-07-10T03:52:37Z）。
     * @return lastConnectTimeStart
     */
    public String getLastConnectTimeStart() {
        return lastConnectTimeStart;
    }

    public void setLastConnectTimeStart(String lastConnectTimeStart) {
        this.lastConnectTimeStart = lastConnectTimeStart;
    }

    public ExportClientVersionUsersRequest withLastConnectTimeEnd(String lastConnectTimeEnd) {
        this.lastConnectTimeEnd = lastConnectTimeEnd;
        return this;
    }

    /**
     * 最近连接时间截止（UTC ISO 8601格式，如2026-07-10T03:52:37Z）。
     * @return lastConnectTimeEnd
     */
    public String getLastConnectTimeEnd() {
        return lastConnectTimeEnd;
    }

    public void setLastConnectTimeEnd(String lastConnectTimeEnd) {
        this.lastConnectTimeEnd = lastConnectTimeEnd;
    }

    public ExportClientVersionUsersRequest withLanguage(LanguageEnum language) {
        this.language = language;
        return this;
    }

    /**
     * 导出文件语言（zh-cn/en-us）。
     * @return language
     */
    public LanguageEnum getLanguage() {
        return language;
    }

    public void setLanguage(LanguageEnum language) {
        this.language = language;
    }

    public ExportClientVersionUsersRequest withTimezone(String timezone) {
        this.timezone = timezone;
        return this;
    }

    /**
     * 时区标识（IANA时区ID，如 Asia/Shanghai；或UTC偏移，如 +08:00）。不传时导出文件中last_login_time按UTC返回，传入时按指定时区转换。
     * @return timezone
     */
    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ExportClientVersionUsersRequest that = (ExportClientVersionUsersRequest) obj;
        return Objects.equals(this.clientVersion, that.clientVersion) && Objects.equals(this.osType, that.osType)
            && Objects.equals(this.userName, that.userName) && Objects.equals(this.clientIp, that.clientIp)
            && Objects.equals(this.clientMac, that.clientMac)
            && Objects.equals(this.lastConnectTimeStart, that.lastConnectTimeStart)
            && Objects.equals(this.lastConnectTimeEnd, that.lastConnectTimeEnd)
            && Objects.equals(this.language, that.language) && Objects.equals(this.timezone, that.timezone);
    }

    @Override
    public int hashCode() {
        return Objects.hash(clientVersion,
            osType,
            userName,
            clientIp,
            clientMac,
            lastConnectTimeStart,
            lastConnectTimeEnd,
            language,
            timezone);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ExportClientVersionUsersRequest {\n");
        sb.append("    clientVersion: ").append(toIndentedString(clientVersion)).append("\n");
        sb.append("    osType: ").append(toIndentedString(osType)).append("\n");
        sb.append("    userName: ").append(toIndentedString(userName)).append("\n");
        sb.append("    clientIp: ").append(toIndentedString(clientIp)).append("\n");
        sb.append("    clientMac: ").append(toIndentedString(clientMac)).append("\n");
        sb.append("    lastConnectTimeStart: ").append(toIndentedString(lastConnectTimeStart)).append("\n");
        sb.append("    lastConnectTimeEnd: ").append(toIndentedString(lastConnectTimeEnd)).append("\n");
        sb.append("    language: ").append(toIndentedString(language)).append("\n");
        sb.append("    timezone: ").append(toIndentedString(timezone)).append("\n");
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
