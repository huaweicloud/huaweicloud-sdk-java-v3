package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * **参数解释：** 策略引擎配置，用于定义网关的策略引擎参数。 
 */
public class CoreGatewayPolicyEngineConfiguration {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "policy_engine_id")

    private UUID policyEngineId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "policy_engine_name")

    private String policyEngineName;

    /**
     * **参数解释：** 策略引擎运行模式。 **取值范围：** - `LOG_ONLY`: 仅记录日志，不执行策略拦截。 - `ENFORCE`: 强制执行策略拦截。 
     */
    public static final class ModeEnum {

        /**
         * Enum LOG_ONLY for value: "LOG_ONLY"
         */
        public static final ModeEnum LOG_ONLY = new ModeEnum("LOG_ONLY");

        /**
         * Enum ENFORCE for value: "ENFORCE"
         */
        public static final ModeEnum ENFORCE = new ModeEnum("ENFORCE");

        private static final Map<String, ModeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, ModeEnum> createStaticFields() {
            Map<String, ModeEnum> map = new HashMap<>();
            map.put("LOG_ONLY", LOG_ONLY);
            map.put("ENFORCE", ENFORCE);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        ModeEnum(String value) {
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
        public static ModeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new ModeEnum(value));
        }

        public static ModeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof ModeEnum) {
                return this.value.equals(((ModeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "mode")

    private ModeEnum mode;

    public CoreGatewayPolicyEngineConfiguration withPolicyEngineId(UUID policyEngineId) {
        this.policyEngineId = policyEngineId;
        return this;
    }

    /**
     * **参数解释：** 策略引擎ID。 **取值范围：** 匹配标准的UUID格式（8-4-4-4-12的十六进制数字串，由连字符分隔），符合正则条件^[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}$。 
     * @return policyEngineId
     */
    public UUID getPolicyEngineId() {
        return policyEngineId;
    }

    public void setPolicyEngineId(UUID policyEngineId) {
        this.policyEngineId = policyEngineId;
    }

    public CoreGatewayPolicyEngineConfiguration withPolicyEngineName(String policyEngineName) {
        this.policyEngineName = policyEngineName;
        return this;
    }

    /**
     * **参数解释：** 策略引擎名称。 **取值范围：** 长度为 1-128 个字符。 
     * @return policyEngineName
     */
    public String getPolicyEngineName() {
        return policyEngineName;
    }

    public void setPolicyEngineName(String policyEngineName) {
        this.policyEngineName = policyEngineName;
    }

    public CoreGatewayPolicyEngineConfiguration withMode(ModeEnum mode) {
        this.mode = mode;
        return this;
    }

    /**
     * **参数解释：** 策略引擎运行模式。 **取值范围：** - `LOG_ONLY`: 仅记录日志，不执行策略拦截。 - `ENFORCE`: 强制执行策略拦截。 
     * @return mode
     */
    public ModeEnum getMode() {
        return mode;
    }

    public void setMode(ModeEnum mode) {
        this.mode = mode;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CoreGatewayPolicyEngineConfiguration that = (CoreGatewayPolicyEngineConfiguration) obj;
        return Objects.equals(this.policyEngineId, that.policyEngineId)
            && Objects.equals(this.policyEngineName, that.policyEngineName) && Objects.equals(this.mode, that.mode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(policyEngineId, policyEngineName, mode);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CoreGatewayPolicyEngineConfiguration {\n");
        sb.append("    policyEngineId: ").append(toIndentedString(policyEngineId)).append("\n");
        sb.append("    policyEngineName: ").append(toIndentedString(policyEngineName)).append("\n");
        sb.append("    mode: ").append(toIndentedString(mode)).append("\n");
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
