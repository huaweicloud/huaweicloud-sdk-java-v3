package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释**： APIKEY入站认证配置。 **约束限制**： 不涉及。 **取值范围**： 不涉及。 **默认取值**： 不涉及。
 */
public class CoreAgentIdentityConfigurationAuthorizerConfigurationKeyAuth {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "api_keys")

    private List<CoreAgentIdentityConfigurationAuthorizerConfigurationKeyAuthApiKeys> apiKeys = null;

    public CoreAgentIdentityConfigurationAuthorizerConfigurationKeyAuth withApiKeys(
        List<CoreAgentIdentityConfigurationAuthorizerConfigurationKeyAuthApiKeys> apiKeys) {
        this.apiKeys = apiKeys;
        return this;
    }

    public CoreAgentIdentityConfigurationAuthorizerConfigurationKeyAuth addApiKeysItem(
        CoreAgentIdentityConfigurationAuthorizerConfigurationKeyAuthApiKeys apiKeysItem) {
        if (this.apiKeys == null) {
            this.apiKeys = new ArrayList<>();
        }
        this.apiKeys.add(apiKeysItem);
        return this;
    }

    public CoreAgentIdentityConfigurationAuthorizerConfigurationKeyAuth withApiKeys(
        Consumer<List<CoreAgentIdentityConfigurationAuthorizerConfigurationKeyAuthApiKeys>> apiKeysSetter) {
        if (this.apiKeys == null) {
            this.apiKeys = new ArrayList<>();
        }
        apiKeysSetter.accept(this.apiKeys);
        return this;
    }

    /**
     * **参数解释**： 入站认证允许的所有的APIKEY密钥列表（响应中api_key脱敏），最小数量0，最大数量10。 **约束限制**： 不涉及。 **取值范围**： 不涉及。 **默认取值**： 不涉及。
     * @return apiKeys
     */
    public List<CoreAgentIdentityConfigurationAuthorizerConfigurationKeyAuthApiKeys> getApiKeys() {
        return apiKeys;
    }

    public void setApiKeys(List<CoreAgentIdentityConfigurationAuthorizerConfigurationKeyAuthApiKeys> apiKeys) {
        this.apiKeys = apiKeys;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CoreAgentIdentityConfigurationAuthorizerConfigurationKeyAuth that =
            (CoreAgentIdentityConfigurationAuthorizerConfigurationKeyAuth) obj;
        return Objects.equals(this.apiKeys, that.apiKeys);
    }

    @Override
    public int hashCode() {
        return Objects.hash(apiKeys);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CoreAgentIdentityConfigurationAuthorizerConfigurationKeyAuth {\n");
        sb.append("    apiKeys: ").append(toIndentedString(apiKeys)).append("\n");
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
