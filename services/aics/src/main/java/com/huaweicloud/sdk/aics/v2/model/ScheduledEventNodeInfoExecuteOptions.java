package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释**: 执行选项。 **取值范围**: 不涉及。 
 */
public class ScheduledEventNodeInfoExecuteOptions {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "serial_number")

    private List<String> serialNumber = null;

    public ScheduledEventNodeInfoExecuteOptions withSerialNumber(List<String> serialNumber) {
        this.serialNumber = serialNumber;
        return this;
    }

    public ScheduledEventNodeInfoExecuteOptions addSerialNumberItem(String serialNumberItem) {
        if (this.serialNumber == null) {
            this.serialNumber = new ArrayList<>();
        }
        this.serialNumber.add(serialNumberItem);
        return this;
    }

    public ScheduledEventNodeInfoExecuteOptions withSerialNumber(Consumer<List<String>> serialNumberSetter) {
        if (this.serialNumber == null) {
            this.serialNumber = new ArrayList<>();
        }
        serialNumberSetter.accept(this.serialNumber);
        return this;
    }

    /**
     * **参数解释**: 本地盘序列号。本地盘换盘（localdisk-recovery）类型的计划事件前提条件是有一个告警，本地盘序列号可以从该告警中获取，当计划事件类型为\"localdisk-recovery\"时，serial_number为必选字段。 **约束限制**: 数组元素个数不超过32个，每个元素长度范围为1~255个字符。 **取值范围**: 不涉及。 
     * @return serialNumber
     */
    public List<String> getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(List<String> serialNumber) {
        this.serialNumber = serialNumber;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ScheduledEventNodeInfoExecuteOptions that = (ScheduledEventNodeInfoExecuteOptions) obj;
        return Objects.equals(this.serialNumber, that.serialNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(serialNumber);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ScheduledEventNodeInfoExecuteOptions {\n");
        sb.append("    serialNumber: ").append(toIndentedString(serialNumber)).append("\n");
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
