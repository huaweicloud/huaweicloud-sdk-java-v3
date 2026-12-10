package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释**： 运行时入站认证配置。 **约束限制**： 不涉及。 **取值范围**： 不涉及。 **默认取值**： 不涉及。
 */
public class CoreAgentIdentityConfigurationAuthorizerConfiguration {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "urn")

    private String urn;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "custom_jwt")

    private CoreAgentIdentityConfigurationAuthorizerConfigurationCustomJwt customJwt;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "key_auth")

    private CoreAgentIdentityConfigurationAuthorizerConfigurationKeyAuth keyAuth;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "iam_auth")

    private CoreRunIamAuthorizerConfiguration iamAuth;

    public CoreAgentIdentityConfigurationAuthorizerConfiguration withUrn(String urn) {
        this.urn = urn;
        return this;
    }

    /**
     * **参数解释**： 系统自动生成的资源标识符，用于唯一标识认证配置。 **约束限制**： 系统自动生成，请求时不传，响应时返回。 **取值范围**： 长度为0-1024个字符。 **默认取值**： 不涉及。
     * @return urn
     */
    public String getUrn() {
        return urn;
    }

    public void setUrn(String urn) {
        this.urn = urn;
    }

    public CoreAgentIdentityConfigurationAuthorizerConfiguration withCustomJwt(
        CoreAgentIdentityConfigurationAuthorizerConfigurationCustomJwt customJwt) {
        this.customJwt = customJwt;
        return this;
    }

    public CoreAgentIdentityConfigurationAuthorizerConfiguration withCustomJwt(
        Consumer<CoreAgentIdentityConfigurationAuthorizerConfigurationCustomJwt> customJwtSetter) {
        if (this.customJwt == null) {
            this.customJwt = new CoreAgentIdentityConfigurationAuthorizerConfigurationCustomJwt();
            customJwtSetter.accept(this.customJwt);
        }

        return this;
    }

    /**
     * Get customJwt
     * @return customJwt
     */
    public CoreAgentIdentityConfigurationAuthorizerConfigurationCustomJwt getCustomJwt() {
        return customJwt;
    }

    public void setCustomJwt(CoreAgentIdentityConfigurationAuthorizerConfigurationCustomJwt customJwt) {
        this.customJwt = customJwt;
    }

    public CoreAgentIdentityConfigurationAuthorizerConfiguration withKeyAuth(
        CoreAgentIdentityConfigurationAuthorizerConfigurationKeyAuth keyAuth) {
        this.keyAuth = keyAuth;
        return this;
    }

    public CoreAgentIdentityConfigurationAuthorizerConfiguration withKeyAuth(
        Consumer<CoreAgentIdentityConfigurationAuthorizerConfigurationKeyAuth> keyAuthSetter) {
        if (this.keyAuth == null) {
            this.keyAuth = new CoreAgentIdentityConfigurationAuthorizerConfigurationKeyAuth();
            keyAuthSetter.accept(this.keyAuth);
        }

        return this;
    }

    /**
     * Get keyAuth
     * @return keyAuth
     */
    public CoreAgentIdentityConfigurationAuthorizerConfigurationKeyAuth getKeyAuth() {
        return keyAuth;
    }

    public void setKeyAuth(CoreAgentIdentityConfigurationAuthorizerConfigurationKeyAuth keyAuth) {
        this.keyAuth = keyAuth;
    }

    public CoreAgentIdentityConfigurationAuthorizerConfiguration withIamAuth(
        CoreRunIamAuthorizerConfiguration iamAuth) {
        this.iamAuth = iamAuth;
        return this;
    }

    public CoreAgentIdentityConfigurationAuthorizerConfiguration withIamAuth(
        Consumer<CoreRunIamAuthorizerConfiguration> iamAuthSetter) {
        if (this.iamAuth == null) {
            this.iamAuth = new CoreRunIamAuthorizerConfiguration();
            iamAuthSetter.accept(this.iamAuth);
        }

        return this;
    }

    /**
     * Get iamAuth
     * @return iamAuth
     */
    public CoreRunIamAuthorizerConfiguration getIamAuth() {
        return iamAuth;
    }

    public void setIamAuth(CoreRunIamAuthorizerConfiguration iamAuth) {
        this.iamAuth = iamAuth;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CoreAgentIdentityConfigurationAuthorizerConfiguration that =
            (CoreAgentIdentityConfigurationAuthorizerConfiguration) obj;
        return Objects.equals(this.urn, that.urn) && Objects.equals(this.customJwt, that.customJwt)
            && Objects.equals(this.keyAuth, that.keyAuth) && Objects.equals(this.iamAuth, that.iamAuth);
    }

    @Override
    public int hashCode() {
        return Objects.hash(urn, customJwt, keyAuth, iamAuth);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CoreAgentIdentityConfigurationAuthorizerConfiguration {\n");
        sb.append("    urn: ").append(toIndentedString(urn)).append("\n");
        sb.append("    customJwt: ").append(toIndentedString(customJwt)).append("\n");
        sb.append("    keyAuth: ").append(toIndentedString(keyAuth)).append("\n");
        sb.append("    iamAuth: ").append(toIndentedString(iamAuth)).append("\n");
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
