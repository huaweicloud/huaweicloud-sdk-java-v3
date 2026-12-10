package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释**： 智能体运行时入站认证配置。 **约束限制**： 不涉及。 **取值范围**： 不涉及。 **默认取值**： 不涉及。
 */
public class CoreAgentIdentityConfiguration {

    /**
     * **参数解释**： 智能体运行时所需的入站认证类型，智能体网关将根据该配置进行入站认证。 **约束限制**： 不涉及。 **取值范围**： 长度为1-10个字符。允许的值： - CUSTOM_JWT：OAuth 2.0认证方式，使用自定义JWT认证机制。 - IAM：使用IAM签名认证机制。 - API_KEY：使用自定义API Key进行认证。 **默认取值**： IAM
     */
    public static final class AuthorizerTypeEnum {

        /**
         * Enum IAM for value: "IAM"
         */
        public static final AuthorizerTypeEnum IAM = new AuthorizerTypeEnum("IAM");

        /**
         * Enum CUSTOM_JWT for value: "CUSTOM_JWT"
         */
        public static final AuthorizerTypeEnum CUSTOM_JWT = new AuthorizerTypeEnum("CUSTOM_JWT");

        /**
         * Enum API_KEY for value: "API_KEY"
         */
        public static final AuthorizerTypeEnum API_KEY = new AuthorizerTypeEnum("API_KEY");

        private static final Map<String, AuthorizerTypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, AuthorizerTypeEnum> createStaticFields() {
            Map<String, AuthorizerTypeEnum> map = new HashMap<>();
            map.put("IAM", IAM);
            map.put("CUSTOM_JWT", CUSTOM_JWT);
            map.put("API_KEY", API_KEY);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        AuthorizerTypeEnum(String value) {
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
        public static AuthorizerTypeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new AuthorizerTypeEnum(value));
        }

        public static AuthorizerTypeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof AuthorizerTypeEnum) {
                return this.value.equals(((AuthorizerTypeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "authorizer_type")

    private AuthorizerTypeEnum authorizerType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "authorizer_configuration")

    private CoreAgentIdentityConfigurationAuthorizerConfiguration authorizerConfiguration;

    public CoreAgentIdentityConfiguration withAuthorizerType(AuthorizerTypeEnum authorizerType) {
        this.authorizerType = authorizerType;
        return this;
    }

    /**
     * **参数解释**： 智能体运行时所需的入站认证类型，智能体网关将根据该配置进行入站认证。 **约束限制**： 不涉及。 **取值范围**： 长度为1-10个字符。允许的值： - CUSTOM_JWT：OAuth 2.0认证方式，使用自定义JWT认证机制。 - IAM：使用IAM签名认证机制。 - API_KEY：使用自定义API Key进行认证。 **默认取值**： IAM
     * @return authorizerType
     */
    public AuthorizerTypeEnum getAuthorizerType() {
        return authorizerType;
    }

    public void setAuthorizerType(AuthorizerTypeEnum authorizerType) {
        this.authorizerType = authorizerType;
    }

    public CoreAgentIdentityConfiguration withAuthorizerConfiguration(
        CoreAgentIdentityConfigurationAuthorizerConfiguration authorizerConfiguration) {
        this.authorizerConfiguration = authorizerConfiguration;
        return this;
    }

    public CoreAgentIdentityConfiguration withAuthorizerConfiguration(
        Consumer<CoreAgentIdentityConfigurationAuthorizerConfiguration> authorizerConfigurationSetter) {
        if (this.authorizerConfiguration == null) {
            this.authorizerConfiguration = new CoreAgentIdentityConfigurationAuthorizerConfiguration();
            authorizerConfigurationSetter.accept(this.authorizerConfiguration);
        }

        return this;
    }

    /**
     * Get authorizerConfiguration
     * @return authorizerConfiguration
     */
    public CoreAgentIdentityConfigurationAuthorizerConfiguration getAuthorizerConfiguration() {
        return authorizerConfiguration;
    }

    public void setAuthorizerConfiguration(
        CoreAgentIdentityConfigurationAuthorizerConfiguration authorizerConfiguration) {
        this.authorizerConfiguration = authorizerConfiguration;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CoreAgentIdentityConfiguration that = (CoreAgentIdentityConfiguration) obj;
        return Objects.equals(this.authorizerType, that.authorizerType)
            && Objects.equals(this.authorizerConfiguration, that.authorizerConfiguration);
    }

    @Override
    public int hashCode() {
        return Objects.hash(authorizerType, authorizerConfiguration);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CoreAgentIdentityConfiguration {\n");
        sb.append("    authorizerType: ").append(toIndentedString(authorizerType)).append("\n");
        sb.append("    authorizerConfiguration: ").append(toIndentedString(authorizerConfiguration)).append("\n");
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
