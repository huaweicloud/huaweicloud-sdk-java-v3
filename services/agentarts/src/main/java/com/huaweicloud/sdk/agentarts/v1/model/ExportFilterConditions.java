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
 * **参数解释：** 导出过滤条件，所有字段均为可选参数。创建导出的参数和搜索记忆参数保持一致。 **约束限制：** 不涉及。 
 */
public class ExportFilterConditions {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "actor_id")

    private String actorId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "session_id")

    private String sessionId;

    /**
     * **参数解释：** 按策略类型过滤导出记忆。 **约束限制：** 不涉及。 **取值范围：** - semantic: 语义记忆 - summary: 摘要记忆 - user_preference: 用户偏好 - episodic: 情景记忆 - event: 事件记忆 - custom: 自定义 - procedural: 过程记忆 **默认取值：** 不涉及。 
     */
    public static final class StrategyTypeEnum {

        /**
         * Enum SEMANTIC for value: "semantic"
         */
        public static final StrategyTypeEnum SEMANTIC = new StrategyTypeEnum("semantic");

        /**
         * Enum SUMMARY for value: "summary"
         */
        public static final StrategyTypeEnum SUMMARY = new StrategyTypeEnum("summary");

        /**
         * Enum USER_PREFERENCE for value: "user_preference"
         */
        public static final StrategyTypeEnum USER_PREFERENCE = new StrategyTypeEnum("user_preference");

        /**
         * Enum EPISODIC for value: "episodic"
         */
        public static final StrategyTypeEnum EPISODIC = new StrategyTypeEnum("episodic");

        /**
         * Enum EVENT for value: "event"
         */
        public static final StrategyTypeEnum EVENT = new StrategyTypeEnum("event");

        /**
         * Enum CUSTOM for value: "custom"
         */
        public static final StrategyTypeEnum CUSTOM = new StrategyTypeEnum("custom");

        /**
         * Enum PROCEDURAL for value: "procedural"
         */
        public static final StrategyTypeEnum PROCEDURAL = new StrategyTypeEnum("procedural");

        private static final Map<String, StrategyTypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, StrategyTypeEnum> createStaticFields() {
            Map<String, StrategyTypeEnum> map = new HashMap<>();
            map.put("semantic", SEMANTIC);
            map.put("summary", SUMMARY);
            map.put("user_preference", USER_PREFERENCE);
            map.put("episodic", EPISODIC);
            map.put("event", EVENT);
            map.put("custom", CUSTOM);
            map.put("procedural", PROCEDURAL);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        StrategyTypeEnum(String value) {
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
        public static StrategyTypeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new StrategyTypeEnum(value));
        }

        public static StrategyTypeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof StrategyTypeEnum) {
                return this.value.equals(((StrategyTypeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "strategy_type")

    private StrategyTypeEnum strategyType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "start_time")

    private Long startTime;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "end_time")

    private Long endTime;

    public ExportFilterConditions withActorId(String actorId) {
        this.actorId = actorId;
        return this;
    }

    /**
     * **参数解释：** 按用户 ID（Actor ID）过滤导出记忆。 **约束限制：** 不涉及。 **取值范围：** 长度 1-64  **默认取值：** 不涉及。 
     * @return actorId
     */
    public String getActorId() {
        return actorId;
    }

    public void setActorId(String actorId) {
        this.actorId = actorId;
    }

    public ExportFilterConditions withSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }

    /**
     * **参数解释：** 按会话 ID（Session ID）过滤导出记忆。 **约束限制：** 不涉及。 **取值范围：** 长度 1-64 字符。 **默认取值：** 不涉及。 
     * @return sessionId
     */
    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public ExportFilterConditions withStrategyType(StrategyTypeEnum strategyType) {
        this.strategyType = strategyType;
        return this;
    }

    /**
     * **参数解释：** 按策略类型过滤导出记忆。 **约束限制：** 不涉及。 **取值范围：** - semantic: 语义记忆 - summary: 摘要记忆 - user_preference: 用户偏好 - episodic: 情景记忆 - event: 事件记忆 - custom: 自定义 - procedural: 过程记忆 **默认取值：** 不涉及。 
     * @return strategyType
     */
    public StrategyTypeEnum getStrategyType() {
        return strategyType;
    }

    public void setStrategyType(StrategyTypeEnum strategyType) {
        this.strategyType = strategyType;
    }

    public ExportFilterConditions withStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }

    /**
     * **参数解释：** 起始时间戳（毫秒），按记忆创建时间过滤。 **约束限制：** 不涉及。 **取值范围：** 0-9223372036854775807。 **默认取值：** 不涉及。 
     * minimum: 0
     * maximum: 9223372036854775807
     * @return startTime
     */
    public Long getStartTime() {
        return startTime;
    }

    public void setStartTime(Long startTime) {
        this.startTime = startTime;
    }

    public ExportFilterConditions withEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }

    /**
     * **参数解释：** 结束时间戳（毫秒），按记忆创建时间过滤。 **约束限制：** 不涉及。 **取值范围：** 0-9223372036854775807。 **默认取值：** 不涉及。 
     * minimum: 0
     * maximum: 9223372036854775807
     * @return endTime
     */
    public Long getEndTime() {
        return endTime;
    }

    public void setEndTime(Long endTime) {
        this.endTime = endTime;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ExportFilterConditions that = (ExportFilterConditions) obj;
        return Objects.equals(this.actorId, that.actorId) && Objects.equals(this.sessionId, that.sessionId)
            && Objects.equals(this.strategyType, that.strategyType) && Objects.equals(this.startTime, that.startTime)
            && Objects.equals(this.endTime, that.endTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(actorId, sessionId, strategyType, startTime, endTime);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ExportFilterConditions {\n");
        sb.append("    actorId: ").append(toIndentedString(actorId)).append("\n");
        sb.append("    sessionId: ").append(toIndentedString(sessionId)).append("\n");
        sb.append("    strategyType: ").append(toIndentedString(strategyType)).append("\n");
        sb.append("    startTime: ").append(toIndentedString(startTime)).append("\n");
        sb.append("    endTime: ").append(toIndentedString(endTime)).append("\n");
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
