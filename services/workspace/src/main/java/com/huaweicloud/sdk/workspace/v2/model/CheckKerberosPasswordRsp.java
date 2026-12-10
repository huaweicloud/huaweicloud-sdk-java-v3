package com.huaweicloud.sdk.workspace.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 检查AD密码正确性和有效期响应。
 */
public class CheckKerberosPasswordRsp {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "user_name")

    private String userName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "pwd_last_set_time")

    private String pwdLastSetTime;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "pwd_never_expired")

    private Boolean pwdNeverExpired;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "pwd_valid_days")

    private Integer pwdValidDays;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "pwd_valid")

    private Boolean pwdValid;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "account_never_expired")

    private Boolean accountNeverExpired;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "account_expired_time")

    private String accountExpiredTime;

    public CheckKerberosPasswordRsp withUserName(String userName) {
        this.userName = userName;
        return this;
    }

    /**
     * AD ldap连接账号。
     * @return userName
     */
    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public CheckKerberosPasswordRsp withPwdLastSetTime(String pwdLastSetTime) {
        this.pwdLastSetTime = pwdLastSetTime;
        return this;
    }

    /**
     * 上次修改密码时间。
     * @return pwdLastSetTime
     */
    public String getPwdLastSetTime() {
        return pwdLastSetTime;
    }

    public void setPwdLastSetTime(String pwdLastSetTime) {
        this.pwdLastSetTime = pwdLastSetTime;
    }

    public CheckKerberosPasswordRsp withPwdNeverExpired(Boolean pwdNeverExpired) {
        this.pwdNeverExpired = pwdNeverExpired;
        return this;
    }

    /**
     * 密码永不过期。
     * @return pwdNeverExpired
     */
    public Boolean getPwdNeverExpired() {
        return pwdNeverExpired;
    }

    public void setPwdNeverExpired(Boolean pwdNeverExpired) {
        this.pwdNeverExpired = pwdNeverExpired;
    }

    public CheckKerberosPasswordRsp withPwdValidDays(Integer pwdValidDays) {
        this.pwdValidDays = pwdValidDays;
        return this;
    }

    /**
     * 密码有效天数。
     * @return pwdValidDays
     */
    public Integer getPwdValidDays() {
        return pwdValidDays;
    }

    public void setPwdValidDays(Integer pwdValidDays) {
        this.pwdValidDays = pwdValidDays;
    }

    public CheckKerberosPasswordRsp withPwdValid(Boolean pwdValid) {
        this.pwdValid = pwdValid;
        return this;
    }

    /**
     * 密码正确性。
     * @return pwdValid
     */
    public Boolean getPwdValid() {
        return pwdValid;
    }

    public void setPwdValid(Boolean pwdValid) {
        this.pwdValid = pwdValid;
    }

    public CheckKerberosPasswordRsp withAccountNeverExpired(Boolean accountNeverExpired) {
        this.accountNeverExpired = accountNeverExpired;
        return this;
    }

    /**
     * 账户永不过期。
     * @return accountNeverExpired
     */
    public Boolean getAccountNeverExpired() {
        return accountNeverExpired;
    }

    public void setAccountNeverExpired(Boolean accountNeverExpired) {
        this.accountNeverExpired = accountNeverExpired;
    }

    public CheckKerberosPasswordRsp withAccountExpiredTime(String accountExpiredTime) {
        this.accountExpiredTime = accountExpiredTime;
        return this;
    }

    /**
     * 账户过期时间。
     * @return accountExpiredTime
     */
    public String getAccountExpiredTime() {
        return accountExpiredTime;
    }

    public void setAccountExpiredTime(String accountExpiredTime) {
        this.accountExpiredTime = accountExpiredTime;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CheckKerberosPasswordRsp that = (CheckKerberosPasswordRsp) obj;
        return Objects.equals(this.userName, that.userName) && Objects.equals(this.pwdLastSetTime, that.pwdLastSetTime)
            && Objects.equals(this.pwdNeverExpired, that.pwdNeverExpired)
            && Objects.equals(this.pwdValidDays, that.pwdValidDays) && Objects.equals(this.pwdValid, that.pwdValid)
            && Objects.equals(this.accountNeverExpired, that.accountNeverExpired)
            && Objects.equals(this.accountExpiredTime, that.accountExpiredTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userName,
            pwdLastSetTime,
            pwdNeverExpired,
            pwdValidDays,
            pwdValid,
            accountNeverExpired,
            accountExpiredTime);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CheckKerberosPasswordRsp {\n");
        sb.append("    userName: ").append(toIndentedString(userName)).append("\n");
        sb.append("    pwdLastSetTime: ").append(toIndentedString(pwdLastSetTime)).append("\n");
        sb.append("    pwdNeverExpired: ").append(toIndentedString(pwdNeverExpired)).append("\n");
        sb.append("    pwdValidDays: ").append(toIndentedString(pwdValidDays)).append("\n");
        sb.append("    pwdValid: ").append(toIndentedString(pwdValid)).append("\n");
        sb.append("    accountNeverExpired: ").append(toIndentedString(accountNeverExpired)).append("\n");
        sb.append("    accountExpiredTime: ").append(toIndentedString(accountExpiredTime)).append("\n");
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
