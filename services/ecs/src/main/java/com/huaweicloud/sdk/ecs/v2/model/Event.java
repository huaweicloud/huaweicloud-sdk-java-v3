package com.huaweicloud.sdk.ecs.v2.model;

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
 * Event
 */
public class Event {

    /**
     * 事件类型
     */
    public static final class TypeEnum {

        /**
         * Enum INSTANCE_REBOOT for value: "instance-reboot"
         */
        public static final TypeEnum INSTANCE_REBOOT = new TypeEnum("instance-reboot");

        /**
         * Enum INSTANCE_STOP for value: "instance-stop"
         */
        public static final TypeEnum INSTANCE_STOP = new TypeEnum("instance-stop");

        /**
         * Enum INSTANCE_MIGRATE for value: "instance-migrate"
         */
        public static final TypeEnum INSTANCE_MIGRATE = new TypeEnum("instance-migrate");

        /**
         * Enum INSTANCE_REDEPLOY for value: "instance-redeploy"
         */
        public static final TypeEnum INSTANCE_REDEPLOY = new TypeEnum("instance-redeploy");

        /**
         * Enum INSTANCE_RESIZE for value: "instance-resize"
         */
        public static final TypeEnum INSTANCE_RESIZE = new TypeEnum("instance-resize");

        /**
         * Enum LOCALDISK_RECOVERY for value: "localdisk-recovery"
         */
        public static final TypeEnum LOCALDISK_RECOVERY = new TypeEnum("localdisk-recovery");

        /**
         * Enum SYSTEM_MAINTENANCE for value: "system-maintenance"
         */
        public static final TypeEnum SYSTEM_MAINTENANCE = new TypeEnum("system-maintenance");

        /**
         * Enum INSTANCE_LIVEMIGRATE for value: "instance-livemigrate"
         */
        public static final TypeEnum INSTANCE_LIVEMIGRATE = new TypeEnum("instance-livemigrate");

        /**
         * Enum INSTANCE_EVACUATE for value: "instance-evacuate"
         */
        public static final TypeEnum INSTANCE_EVACUATE = new TypeEnum("instance-evacuate");

        /**
         * Enum SYSTEM_REBOOT for value: "system-reboot"
         */
        public static final TypeEnum SYSTEM_REBOOT = new TypeEnum("system-reboot");

        private static final Map<String, TypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, TypeEnum> createStaticFields() {
            Map<String, TypeEnum> map = new HashMap<>();
            map.put("instance-reboot", INSTANCE_REBOOT);
            map.put("instance-stop", INSTANCE_STOP);
            map.put("instance-migrate", INSTANCE_MIGRATE);
            map.put("instance-redeploy", INSTANCE_REDEPLOY);
            map.put("instance-resize", INSTANCE_RESIZE);
            map.put("localdisk-recovery", LOCALDISK_RECOVERY);
            map.put("system-maintenance", SYSTEM_MAINTENANCE);
            map.put("instance-livemigrate", INSTANCE_LIVEMIGRATE);
            map.put("instance-evacuate", INSTANCE_EVACUATE);
            map.put("system-reboot", SYSTEM_REBOOT);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        TypeEnum(String value) {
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
        public static TypeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new TypeEnum(value));
        }

        public static TypeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof TypeEnum) {
                return this.value.equals(((TypeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "type")

    private TypeEnum type;

    /**
     * 事件状态
     */
    public static final class StateEnum {

        /**
         * Enum INQUIRING for value: "inquiring"
         */
        public static final StateEnum INQUIRING = new StateEnum("inquiring");

        /**
         * Enum SCHEDULED for value: "scheduled"
         */
        public static final StateEnum SCHEDULED = new StateEnum("scheduled");

        /**
         * Enum EXECUTING for value: "executing"
         */
        public static final StateEnum EXECUTING = new StateEnum("executing");

        /**
         * Enum COMPLETED for value: "completed"
         */
        public static final StateEnum COMPLETED = new StateEnum("completed");

        /**
         * Enum FAILED for value: "failed"
         */
        public static final StateEnum FAILED = new StateEnum("failed");

        /**
         * Enum CANCELED for value: "canceled"
         */
        public static final StateEnum CANCELED = new StateEnum("canceled");

        private static final Map<String, StateEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, StateEnum> createStaticFields() {
            Map<String, StateEnum> map = new HashMap<>();
            map.put("inquiring", INQUIRING);
            map.put("scheduled", SCHEDULED);
            map.put("executing", EXECUTING);
            map.put("completed", COMPLETED);
            map.put("failed", FAILED);
            map.put("canceled", CANCELED);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        StateEnum(String value) {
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
        public static StateEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new StateEnum(value));
        }

        public static StateEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof StateEnum) {
                return this.value.equals(((StateEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "state")

    private StateEnum state;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "not_before")

    private String notBefore;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "not_after")

    private String notAfter;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "not_before_deadline")

    private String notBeforeDeadline;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "description")

    private String description;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "execute_options")

    private EventExecuteOptions executeOptions;

    public Event withType(TypeEnum type) {
        this.type = type;
        return this;
    }

    /**
     * 事件类型
     * @return type
     */
    public TypeEnum getType() {
        return type;
    }

    public void setType(TypeEnum type) {
        this.type = type;
    }

    public Event withState(StateEnum state) {
        this.state = state;
        return this;
    }

    /**
     * 事件状态
     * @return state
     */
    public StateEnum getState() {
        return state;
    }

    public void setState(StateEnum state) {
        this.state = state;
    }

    public Event withNotBefore(String notBefore) {
        this.notBefore = notBefore;
        return this;
    }

    /**
     * 事件计划执行开始时间
     * @return notBefore
     */
    public String getNotBefore() {
        return notBefore;
    }

    public void setNotBefore(String notBefore) {
        this.notBefore = notBefore;
    }

    public Event withNotAfter(String notAfter) {
        this.notAfter = notAfter;
        return this;
    }

    /**
     * 事件计划执行完成时间
     * @return notAfter
     */
    public String getNotAfter() {
        return notAfter;
    }

    public void setNotAfter(String notAfter) {
        this.notAfter = notAfter;
    }

    public Event withNotBeforeDeadline(String notBeforeDeadline) {
        this.notBeforeDeadline = notBeforeDeadline;
        return this;
    }

    /**
     * 事件计划执行开始时间deadline
     * @return notBeforeDeadline
     */
    public String getNotBeforeDeadline() {
        return notBeforeDeadline;
    }

    public void setNotBeforeDeadline(String notBeforeDeadline) {
        this.notBeforeDeadline = notBeforeDeadline;
    }

    public Event withDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * 事件描述
     * @return description
     */
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Event withExecuteOptions(EventExecuteOptions executeOptions) {
        this.executeOptions = executeOptions;
        return this;
    }

    public Event withExecuteOptions(Consumer<EventExecuteOptions> executeOptionsSetter) {
        if (this.executeOptions == null) {
            this.executeOptions = new EventExecuteOptions();
            executeOptionsSetter.accept(this.executeOptions);
        }

        return this;
    }

    /**
     * Get executeOptions
     * @return executeOptions
     */
    public EventExecuteOptions getExecuteOptions() {
        return executeOptions;
    }

    public void setExecuteOptions(EventExecuteOptions executeOptions) {
        this.executeOptions = executeOptions;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Event that = (Event) obj;
        return Objects.equals(this.type, that.type) && Objects.equals(this.state, that.state)
            && Objects.equals(this.notBefore, that.notBefore) && Objects.equals(this.notAfter, that.notAfter)
            && Objects.equals(this.notBeforeDeadline, that.notBeforeDeadline)
            && Objects.equals(this.description, that.description)
            && Objects.equals(this.executeOptions, that.executeOptions);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, state, notBefore, notAfter, notBeforeDeadline, description, executeOptions);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class Event {\n");
        sb.append("    type: ").append(toIndentedString(type)).append("\n");
        sb.append("    state: ").append(toIndentedString(state)).append("\n");
        sb.append("    notBefore: ").append(toIndentedString(notBefore)).append("\n");
        sb.append("    notAfter: ").append(toIndentedString(notAfter)).append("\n");
        sb.append("    notBeforeDeadline: ").append(toIndentedString(notBeforeDeadline)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
        sb.append("    executeOptions: ").append(toIndentedString(executeOptions)).append("\n");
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
