package com.huaweicloud.sdk.vpcep.v1.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * 升级终端节点服务接口请求结构体
 */
public class UpgradeEndpointServiceRequestBody {

    /**
     * 请求动作，取值：upgrade - 升级；rollback - 升级回滚。
     */
    public static final class ActionEnum {

        /**
         * Enum UPGRADE for value: "upgrade"
         */
        public static final ActionEnum UPGRADE = new ActionEnum("upgrade");

        /**
         * Enum ROLLBACK for value: "rollback"
         */
        public static final ActionEnum ROLLBACK = new ActionEnum("rollback");

        private static final Map<String, ActionEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, ActionEnum> createStaticFields() {
            Map<String, ActionEnum> map = new HashMap<>();
            map.put("upgrade", UPGRADE);
            map.put("rollback", ROLLBACK);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        ActionEnum(String value) {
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
        public static ActionEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new ActionEnum(value));
        }

        public static ActionEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof ActionEnum) {
                return this.value.equals(((ActionEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "action")

    private ActionEnum action;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enable_multi_server")

    private Boolean enableMultiServer;

    public UpgradeEndpointServiceRequestBody withAction(ActionEnum action) {
        this.action = action;
        return this;
    }

    /**
     * 请求动作，取值：upgrade - 升级；rollback - 升级回滚。
     * @return action
     */
    public ActionEnum getAction() {
        return action;
    }

    public void setAction(ActionEnum action) {
        this.action = action;
    }

    public UpgradeEndpointServiceRequestBody withEnableMultiServer(Boolean enableMultiServer) {
        this.enableMultiServer = enableMultiServer;
        return this;
    }

    /**
     * 升级后是否开启多后端服务模式，开启后EPS不支持端口映射功能。 false, 关闭，默认。 true, 打开。 说明： 如需使用“多后端服务模式”功能，请提交工单申请开通使用。
     * @return enableMultiServer
     */
    public Boolean getEnableMultiServer() {
        return enableMultiServer;
    }

    public void setEnableMultiServer(Boolean enableMultiServer) {
        this.enableMultiServer = enableMultiServer;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UpgradeEndpointServiceRequestBody that = (UpgradeEndpointServiceRequestBody) obj;
        return Objects.equals(this.action, that.action)
            && Objects.equals(this.enableMultiServer, that.enableMultiServer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(action, enableMultiServer);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UpgradeEndpointServiceRequestBody {\n");
        sb.append("    action: ").append(toIndentedString(action)).append("\n");
        sb.append("    enableMultiServer: ").append(toIndentedString(enableMultiServer)).append("\n");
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
