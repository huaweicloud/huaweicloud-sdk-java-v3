package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释：** MCP网关配置。 **约束限制：** 不涉及。 **取值范围：** 不涉及。 **默认取值：** 不涉及。 
 */
public class CoreGatewayMcpProtocolConfiguration {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "search_configuration")

    private CoreGatewaySearchConfiguration searchConfiguration;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "supported_versions")

    private List<String> supportedVersions = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "session_configuration")

    private CoreGatewaySessionConfiguration sessionConfiguration;

    public CoreGatewayMcpProtocolConfiguration withSearchConfiguration(
        CoreGatewaySearchConfiguration searchConfiguration) {
        this.searchConfiguration = searchConfiguration;
        return this;
    }

    public CoreGatewayMcpProtocolConfiguration withSearchConfiguration(
        Consumer<CoreGatewaySearchConfiguration> searchConfigurationSetter) {
        if (this.searchConfiguration == null) {
            this.searchConfiguration = new CoreGatewaySearchConfiguration();
            searchConfigurationSetter.accept(this.searchConfiguration);
        }

        return this;
    }

    /**
     * Get searchConfiguration
     * @return searchConfiguration
     */
    public CoreGatewaySearchConfiguration getSearchConfiguration() {
        return searchConfiguration;
    }

    public void setSearchConfiguration(CoreGatewaySearchConfiguration searchConfiguration) {
        this.searchConfiguration = searchConfiguration;
    }

    public CoreGatewayMcpProtocolConfiguration withSupportedVersions(List<String> supportedVersions) {
        this.supportedVersions = supportedVersions;
        return this;
    }

    public CoreGatewayMcpProtocolConfiguration addSupportedVersionsItem(String supportedVersionsItem) {
        if (this.supportedVersions == null) {
            this.supportedVersions = new ArrayList<>();
        }
        this.supportedVersions.add(supportedVersionsItem);
        return this;
    }

    public CoreGatewayMcpProtocolConfiguration withSupportedVersions(Consumer<List<String>> supportedVersionsSetter) {
        if (this.supportedVersions == null) {
            this.supportedVersions = new ArrayList<>();
        }
        supportedVersionsSetter.accept(this.supportedVersions);
        return this;
    }

    /**
     * **参数解释：** MCP网关支持的协议版本列表，支持选择的MCP版本：2025-03-26、2025-06-18、2025-11-25。 **约束限制：** 不涉及。 **取值范围：** 每个元素为YYYY-MM-DD格式的MCP协议版本号。 **默认取值：** [2025-03-26]。 
     * @return supportedVersions
     */
    public List<String> getSupportedVersions() {
        return supportedVersions;
    }

    public void setSupportedVersions(List<String> supportedVersions) {
        this.supportedVersions = supportedVersions;
    }

    public CoreGatewayMcpProtocolConfiguration withSessionConfiguration(
        CoreGatewaySessionConfiguration sessionConfiguration) {
        this.sessionConfiguration = sessionConfiguration;
        return this;
    }

    public CoreGatewayMcpProtocolConfiguration withSessionConfiguration(
        Consumer<CoreGatewaySessionConfiguration> sessionConfigurationSetter) {
        if (this.sessionConfiguration == null) {
            this.sessionConfiguration = new CoreGatewaySessionConfiguration();
            sessionConfigurationSetter.accept(this.sessionConfiguration);
        }

        return this;
    }

    /**
     * Get sessionConfiguration
     * @return sessionConfiguration
     */
    public CoreGatewaySessionConfiguration getSessionConfiguration() {
        return sessionConfiguration;
    }

    public void setSessionConfiguration(CoreGatewaySessionConfiguration sessionConfiguration) {
        this.sessionConfiguration = sessionConfiguration;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CoreGatewayMcpProtocolConfiguration that = (CoreGatewayMcpProtocolConfiguration) obj;
        return Objects.equals(this.searchConfiguration, that.searchConfiguration)
            && Objects.equals(this.supportedVersions, that.supportedVersions)
            && Objects.equals(this.sessionConfiguration, that.sessionConfiguration);
    }

    @Override
    public int hashCode() {
        return Objects.hash(searchConfiguration, supportedVersions, sessionConfiguration);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CoreGatewayMcpProtocolConfiguration {\n");
        sb.append("    searchConfiguration: ").append(toIndentedString(searchConfiguration)).append("\n");
        sb.append("    supportedVersions: ").append(toIndentedString(supportedVersions)).append("\n");
        sb.append("    sessionConfiguration: ").append(toIndentedString(sessionConfiguration)).append("\n");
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
