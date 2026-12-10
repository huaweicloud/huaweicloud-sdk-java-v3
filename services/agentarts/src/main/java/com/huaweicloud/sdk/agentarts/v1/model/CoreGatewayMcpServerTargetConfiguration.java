package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * **参数解释：** MCP目标服务配置。 **约束限制：** 不涉及。 **取值范围：** 不涉及。 **默认取值：** 不涉及。 
 */
public class CoreGatewayMcpServerTargetConfiguration {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "endpoint")

    private String endpoint;

    /**
     * **参数解释：** MCP 服务器类型。 **约束限制：** 不涉及。 **取值范围：** - `sse`: 使用 Server-Sent Events 长连接 - `streamable_http`: 使用可流式 HTTP 请求 **默认取值：** 不涉及。 
     */
    public static final class ServerTypeEnum {

        /**
         * Enum SSE for value: "sse"
         */
        public static final ServerTypeEnum SSE = new ServerTypeEnum("sse");

        /**
         * Enum STREAMABLE_HTTP for value: "streamable_http"
         */
        public static final ServerTypeEnum STREAMABLE_HTTP = new ServerTypeEnum("streamable_http");

        private static final Map<String, ServerTypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, ServerTypeEnum> createStaticFields() {
            Map<String, ServerTypeEnum> map = new HashMap<>();
            map.put("sse", SSE);
            map.put("streamable_http", STREAMABLE_HTTP);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        ServerTypeEnum(String value) {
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
        public static ServerTypeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new ServerTypeEnum(value));
        }

        public static ServerTypeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof ServerTypeEnum) {
                return this.value.equals(((ServerTypeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "server_type")

    private ServerTypeEnum serverType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "mcp_instance_id")

    private String mcpInstanceId;

    /**
     * **参数解释：**                                                                           MCP 实例的来源系统，决定 mcp_server 各字段的组合方式，后端据此路由到对应来源系统。               **约束限制：**                                                                           三态组合规则（违反返回参数错误）：缺省或 other（手动模式，默认）时 endpoint、server_type 必填且 mcp_instance_id 不传；studio（快速部署）时 mcp_instance_id 必填且 endpoint、server_type 不传（由后端从 MCP 公开接口取值填入）。当前版本仅支持 studio 与 other，传入 runtime返回参数错误（预留值，未来 runtime 来源接入时放行）。                     **取值范围：**                                                                           - studio: 资产中心（Agent Studio），快速部署                                                       - runtime: 平台 runtime（预留，当前返回参数错误）  - other: 手动模式（前端自填 endpoint/server_type，存量语义） **默认取值：**                                                                           缺省时按 other 处理（手动模式），存量调用零影响。 
     */
    public static final class McpInstanceSourceEnum {

        /**
         * Enum STUDIO for value: "studio"
         */
        public static final McpInstanceSourceEnum STUDIO = new McpInstanceSourceEnum("studio");

        /**
         * Enum RUNTIME for value: "runtime"
         */
        public static final McpInstanceSourceEnum RUNTIME = new McpInstanceSourceEnum("runtime");

        /**
         * Enum OTHER for value: "other"
         */
        public static final McpInstanceSourceEnum OTHER = new McpInstanceSourceEnum("other");

        private static final Map<String, McpInstanceSourceEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, McpInstanceSourceEnum> createStaticFields() {
            Map<String, McpInstanceSourceEnum> map = new HashMap<>();
            map.put("studio", STUDIO);
            map.put("runtime", RUNTIME);
            map.put("other", OTHER);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        McpInstanceSourceEnum(String value) {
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
        public static McpInstanceSourceEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new McpInstanceSourceEnum(value));
        }

        public static McpInstanceSourceEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof McpInstanceSourceEnum) {
                return this.value.equals(((McpInstanceSourceEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "mcp_instance_source")

    private McpInstanceSourceEnum mcpInstanceSource;

    public CoreGatewayMcpServerTargetConfiguration withEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    /**
     * **参数解释：** MCP服务器端点 URL。 **约束限制：** 不涉及。 **取值范围：** 长度为 1-512个字符，匹配以 https:// 开头的任意字符串，符合正则条件https://.*。 **默认取值：** 不涉及。 
     * @return endpoint
     */
    public String getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(String endpoint) {
        this.endpoint = endpoint;
    }

    public CoreGatewayMcpServerTargetConfiguration withServerType(ServerTypeEnum serverType) {
        this.serverType = serverType;
        return this;
    }

    /**
     * **参数解释：** MCP 服务器类型。 **约束限制：** 不涉及。 **取值范围：** - `sse`: 使用 Server-Sent Events 长连接 - `streamable_http`: 使用可流式 HTTP 请求 **默认取值：** 不涉及。 
     * @return serverType
     */
    public ServerTypeEnum getServerType() {
        return serverType;
    }

    public void setServerType(ServerTypeEnum serverType) {
        this.serverType = serverType;
    }

    public CoreGatewayMcpServerTargetConfiguration withMcpInstanceId(String mcpInstanceId) {
        this.mcpInstanceId = mcpInstanceId;
        return this;
    }

    /**
     * **参数解释：**                                                                           MCP 实例 ID，快速部署（\"从我的资产选择\"）时传入，后端据此自动获取该实例的鉴权凭证并创建出站身份。               **约束限制：**                                                                           mcp_instance_source 为 studio（快速部署）时必填；缺省或为 other（手动模式，默认）时不传（传入返回参数错误）。    **取值范围：**                                                                           长度为 1-64 个字符，匹配 ^[a-zA-Z0-9_()\\-]{1,64}$，取值为资产中心 MCP 实例的ID（实例列表/详情接口响应的 id 字段）。          **默认取值：**                                                                           不涉及。  
     * @return mcpInstanceId
     */
    public String getMcpInstanceId() {
        return mcpInstanceId;
    }

    public void setMcpInstanceId(String mcpInstanceId) {
        this.mcpInstanceId = mcpInstanceId;
    }

    public CoreGatewayMcpServerTargetConfiguration withMcpInstanceSource(McpInstanceSourceEnum mcpInstanceSource) {
        this.mcpInstanceSource = mcpInstanceSource;
        return this;
    }

    /**
     * **参数解释：**                                                                           MCP 实例的来源系统，决定 mcp_server 各字段的组合方式，后端据此路由到对应来源系统。               **约束限制：**                                                                           三态组合规则（违反返回参数错误）：缺省或 other（手动模式，默认）时 endpoint、server_type 必填且 mcp_instance_id 不传；studio（快速部署）时 mcp_instance_id 必填且 endpoint、server_type 不传（由后端从 MCP 公开接口取值填入）。当前版本仅支持 studio 与 other，传入 runtime返回参数错误（预留值，未来 runtime 来源接入时放行）。                     **取值范围：**                                                                           - studio: 资产中心（Agent Studio），快速部署                                                       - runtime: 平台 runtime（预留，当前返回参数错误）  - other: 手动模式（前端自填 endpoint/server_type，存量语义） **默认取值：**                                                                           缺省时按 other 处理（手动模式），存量调用零影响。 
     * @return mcpInstanceSource
     */
    public McpInstanceSourceEnum getMcpInstanceSource() {
        return mcpInstanceSource;
    }

    public void setMcpInstanceSource(McpInstanceSourceEnum mcpInstanceSource) {
        this.mcpInstanceSource = mcpInstanceSource;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CoreGatewayMcpServerTargetConfiguration that = (CoreGatewayMcpServerTargetConfiguration) obj;
        return Objects.equals(this.endpoint, that.endpoint) && Objects.equals(this.serverType, that.serverType)
            && Objects.equals(this.mcpInstanceId, that.mcpInstanceId)
            && Objects.equals(this.mcpInstanceSource, that.mcpInstanceSource);
    }

    @Override
    public int hashCode() {
        return Objects.hash(endpoint, serverType, mcpInstanceId, mcpInstanceSource);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CoreGatewayMcpServerTargetConfiguration {\n");
        sb.append("    endpoint: ").append(toIndentedString(endpoint)).append("\n");
        sb.append("    serverType: ").append(toIndentedString(serverType)).append("\n");
        sb.append("    mcpInstanceId: ").append(toIndentedString(mcpInstanceId)).append("\n");
        sb.append("    mcpInstanceSource: ").append(toIndentedString(mcpInstanceSource)).append("\n");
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
