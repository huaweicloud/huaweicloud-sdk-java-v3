package com.huaweicloud.sdk.ecs.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * EventExecuteOptions
 */
public class EventExecuteOptions {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "host_id")

    private String hostId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "device")

    private String device;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "wwn")

    private String wwn;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "serial_number")

    private String serialNumber;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "resize_target_flavor_id")

    private String resizeTargetFlavorId;

    /**
     * Gets or Sets executor
     */
    public static final class ExecutorEnum {

        /**
         * Enum INTERNAL for value: "internal"
         */
        public static final ExecutorEnum INTERNAL = new ExecutorEnum("internal");

        /**
         * Enum EXTERNAL for value: "external"
         */
        public static final ExecutorEnum EXTERNAL = new ExecutorEnum("external");

        private static final Map<String, ExecutorEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, ExecutorEnum> createStaticFields() {
            Map<String, ExecutorEnum> map = new HashMap<>();
            map.put("internal", INTERNAL);
            map.put("external", EXTERNAL);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        ExecutorEnum(String value) {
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
        public static ExecutorEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new ExecutorEnum(value));
        }

        public static ExecutorEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof ExecutorEnum) {
                return this.value.equals(((ExecutorEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "executor")

    private ExecutorEnum executor;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "user_visible")

    private Boolean userVisible;

    public EventExecuteOptions withHostId(String hostId) {
        this.hostId = hostId;
        return this;
    }

    /**
     * 宿主机ID
     * @return hostId
     */
    public String getHostId() {
        return hostId;
    }

    public void setHostId(String hostId) {
        this.hostId = hostId;
    }

    public EventExecuteOptions withDevice(String device) {
        this.device = device;
        return this;
    }

    /**
     * 本地盘设备名
     * @return device
     */
    public String getDevice() {
        return device;
    }

    public void setDevice(String device) {
        this.device = device;
    }

    public EventExecuteOptions withWwn(String wwn) {
        this.wwn = wwn;
        return this;
    }

    /**
     * 本地盘挂载唯一标识
     * @return wwn
     */
    public String getWwn() {
        return wwn;
    }

    public void setWwn(String wwn) {
        this.wwn = wwn;
    }

    public EventExecuteOptions withSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
        return this;
    }

    /**
     * 本地盘序列号
     * @return serialNumber
     */
    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public EventExecuteOptions withResizeTargetFlavorId(String resizeTargetFlavorId) {
        this.resizeTargetFlavorId = resizeTargetFlavorId;
        return this;
    }

    /**
     * flavorID
     * @return resizeTargetFlavorId
     */
    public String getResizeTargetFlavorId() {
        return resizeTargetFlavorId;
    }

    public void setResizeTargetFlavorId(String resizeTargetFlavorId) {
        this.resizeTargetFlavorId = resizeTargetFlavorId;
    }

    public EventExecuteOptions withExecutor(ExecutorEnum executor) {
        this.executor = executor;
        return this;
    }

    /**
     * Get executor
     * @return executor
     */
    public ExecutorEnum getExecutor() {
        return executor;
    }

    public void setExecutor(ExecutorEnum executor) {
        this.executor = executor;
    }

    public EventExecuteOptions withUserVisible(Boolean userVisible) {
        this.userVisible = userVisible;
        return this;
    }

    /**
     * Get userVisible
     * @return userVisible
     */
    public Boolean getUserVisible() {
        return userVisible;
    }

    public void setUserVisible(Boolean userVisible) {
        this.userVisible = userVisible;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        EventExecuteOptions that = (EventExecuteOptions) obj;
        return Objects.equals(this.hostId, that.hostId) && Objects.equals(this.device, that.device)
            && Objects.equals(this.wwn, that.wwn) && Objects.equals(this.serialNumber, that.serialNumber)
            && Objects.equals(this.resizeTargetFlavorId, that.resizeTargetFlavorId)
            && Objects.equals(this.executor, that.executor) && Objects.equals(this.userVisible, that.userVisible);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hostId, device, wwn, serialNumber, resizeTargetFlavorId, executor, userVisible);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class EventExecuteOptions {\n");
        sb.append("    hostId: ").append(toIndentedString(hostId)).append("\n");
        sb.append("    device: ").append(toIndentedString(device)).append("\n");
        sb.append("    wwn: ").append(toIndentedString(wwn)).append("\n");
        sb.append("    serialNumber: ").append(toIndentedString(serialNumber)).append("\n");
        sb.append("    resizeTargetFlavorId: ").append(toIndentedString(resizeTargetFlavorId)).append("\n");
        sb.append("    executor: ").append(toIndentedString(executor)).append("\n");
        sb.append("    userVisible: ").append(toIndentedString(userVisible)).append("\n");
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
