package com.huaweicloud.sdk.workspace.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * Request Object
 */
public class ListClientVersionUsersRequest {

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

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "offset")

    private Integer offset;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "limit")

    private Integer limit;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "timezone")

    private String timezone;

    public ListClientVersionUsersRequest withClientVersion(String clientVersion) {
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

    public ListClientVersionUsersRequest withOsType(String osType) {
        this.osType = osType;
        return this;
    }

    /**
     * 操作系统类型（Linux/Windows/Android/Mac），代码层校验。
     * @return osType
     */
    public String getOsType() {
        return osType;
    }

    public void setOsType(String osType) {
        this.osType = osType;
    }

    public ListClientVersionUsersRequest withUserName(String userName) {
        this.userName = userName;
        return this;
    }

    /**
     * 用户名（模糊匹配，不含@domain后缀）。
     * @return userName
     */
    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public ListClientVersionUsersRequest withClientIp(String clientIp) {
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

    public ListClientVersionUsersRequest withClientMac(String clientMac) {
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

    public ListClientVersionUsersRequest withLastConnectTimeStart(String lastConnectTimeStart) {
        this.lastConnectTimeStart = lastConnectTimeStart;
        return this;
    }

    /**
     * 最后连接时间起始（UTC ISO 8601格式，如2026-07-10T03:52:37Z）。
     * @return lastConnectTimeStart
     */
    public String getLastConnectTimeStart() {
        return lastConnectTimeStart;
    }

    public void setLastConnectTimeStart(String lastConnectTimeStart) {
        this.lastConnectTimeStart = lastConnectTimeStart;
    }

    public ListClientVersionUsersRequest withLastConnectTimeEnd(String lastConnectTimeEnd) {
        this.lastConnectTimeEnd = lastConnectTimeEnd;
        return this;
    }

    /**
     * 最后连接时间结束（UTC ISO 8601格式，如2026-07-10T03:52:37Z）。
     * @return lastConnectTimeEnd
     */
    public String getLastConnectTimeEnd() {
        return lastConnectTimeEnd;
    }

    public void setLastConnectTimeEnd(String lastConnectTimeEnd) {
        this.lastConnectTimeEnd = lastConnectTimeEnd;
    }

    public ListClientVersionUsersRequest withOffset(Integer offset) {
        this.offset = offset;
        return this;
    }

    /**
     * 分页偏移量。
     * minimum: 0
     * maximum: 2147483646
     * @return offset
     */
    public Integer getOffset() {
        return offset;
    }

    public void setOffset(Integer offset) {
        this.offset = offset;
    }

    public ListClientVersionUsersRequest withLimit(Integer limit) {
        this.limit = limit;
        return this;
    }

    /**
     * 分页大小。
     * minimum: 1
     * maximum: 100
     * @return limit
     */
    public Integer getLimit() {
        return limit;
    }

    public void setLimit(Integer limit) {
        this.limit = limit;
    }

    public ListClientVersionUsersRequest withTimezone(String timezone) {
        this.timezone = timezone;
        return this;
    }

    /**
     * 时区标识（IANA时区ID，如 Asia/Shanghai；或UTC偏移，如 +08:00）。不传时last_login_time按UTC返回，传入时按指定时区转换。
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
        ListClientVersionUsersRequest that = (ListClientVersionUsersRequest) obj;
        return Objects.equals(this.clientVersion, that.clientVersion) && Objects.equals(this.osType, that.osType)
            && Objects.equals(this.userName, that.userName) && Objects.equals(this.clientIp, that.clientIp)
            && Objects.equals(this.clientMac, that.clientMac)
            && Objects.equals(this.lastConnectTimeStart, that.lastConnectTimeStart)
            && Objects.equals(this.lastConnectTimeEnd, that.lastConnectTimeEnd)
            && Objects.equals(this.offset, that.offset) && Objects.equals(this.limit, that.limit)
            && Objects.equals(this.timezone, that.timezone);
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
            offset,
            limit,
            timezone);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListClientVersionUsersRequest {\n");
        sb.append("    clientVersion: ").append(toIndentedString(clientVersion)).append("\n");
        sb.append("    osType: ").append(toIndentedString(osType)).append("\n");
        sb.append("    userName: ").append(toIndentedString(userName)).append("\n");
        sb.append("    clientIp: ").append(toIndentedString(clientIp)).append("\n");
        sb.append("    clientMac: ").append(toIndentedString(clientMac)).append("\n");
        sb.append("    lastConnectTimeStart: ").append(toIndentedString(lastConnectTimeStart)).append("\n");
        sb.append("    lastConnectTimeEnd: ").append(toIndentedString(lastConnectTimeEnd)).append("\n");
        sb.append("    offset: ").append(toIndentedString(offset)).append("\n");
        sb.append("    limit: ").append(toIndentedString(limit)).append("\n");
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
