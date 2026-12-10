package com.huaweicloud.sdk.workspace.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.huaweicloud.sdk.core.SdkResponse;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * Response Object
 */
public class CheckStatusResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "check_kerberos_password_rsp")

    private CheckKerberosPasswordRsp checkKerberosPasswordRsp;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "invalid_code")

    private String invalidCode;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "invalid_msg")

    private String invalidMsg;

    public CheckStatusResponse withCheckKerberosPasswordRsp(CheckKerberosPasswordRsp checkKerberosPasswordRsp) {
        this.checkKerberosPasswordRsp = checkKerberosPasswordRsp;
        return this;
    }

    public CheckStatusResponse withCheckKerberosPasswordRsp(
        Consumer<CheckKerberosPasswordRsp> checkKerberosPasswordRspSetter) {
        if (this.checkKerberosPasswordRsp == null) {
            this.checkKerberosPasswordRsp = new CheckKerberosPasswordRsp();
            checkKerberosPasswordRspSetter.accept(this.checkKerberosPasswordRsp);
        }

        return this;
    }

    /**
     * Get checkKerberosPasswordRsp
     * @return checkKerberosPasswordRsp
     */
    public CheckKerberosPasswordRsp getCheckKerberosPasswordRsp() {
        return checkKerberosPasswordRsp;
    }

    public void setCheckKerberosPasswordRsp(CheckKerberosPasswordRsp checkKerberosPasswordRsp) {
        this.checkKerberosPasswordRsp = checkKerberosPasswordRsp;
    }

    public CheckStatusResponse withInvalidCode(String invalidCode) {
        this.invalidCode = invalidCode;
        return this;
    }

    /**
     * 出错时错误码。
     * @return invalidCode
     */
    public String getInvalidCode() {
        return invalidCode;
    }

    public void setInvalidCode(String invalidCode) {
        this.invalidCode = invalidCode;
    }

    public CheckStatusResponse withInvalidMsg(String invalidMsg) {
        this.invalidMsg = invalidMsg;
        return this;
    }

    /**
     * 出错时错误描述。
     * @return invalidMsg
     */
    public String getInvalidMsg() {
        return invalidMsg;
    }

    public void setInvalidMsg(String invalidMsg) {
        this.invalidMsg = invalidMsg;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CheckStatusResponse that = (CheckStatusResponse) obj;
        return Objects.equals(this.checkKerberosPasswordRsp, that.checkKerberosPasswordRsp)
            && Objects.equals(this.invalidCode, that.invalidCode) && Objects.equals(this.invalidMsg, that.invalidMsg);
    }

    @Override
    public int hashCode() {
        return Objects.hash(checkKerberosPasswordRsp, invalidCode, invalidMsg);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CheckStatusResponse {\n");
        sb.append("    checkKerberosPasswordRsp: ").append(toIndentedString(checkKerberosPasswordRsp)).append("\n");
        sb.append("    invalidCode: ").append(toIndentedString(invalidCode)).append("\n");
        sb.append("    invalidMsg: ").append(toIndentedString(invalidMsg)).append("\n");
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
