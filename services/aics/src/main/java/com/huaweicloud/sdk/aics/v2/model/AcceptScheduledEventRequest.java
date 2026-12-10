package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * Request Object
 */
public class AcceptScheduledEventRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "scheduled_event_id")

    private String scheduledEventId;

    public AcceptScheduledEventRequest withScheduledEventId(String scheduledEventId) {
        this.scheduledEventId = scheduledEventId;
        return this;
    }

    /**
     * **参数解释**: 计划事件ID，可以从查询计划事件列表接口的响应中获取。 **约束限制**: 不涉及。 **取值范围**: 不涉及。 **默认取值**: 不涉及。 
     * @return scheduledEventId
     */
    public String getScheduledEventId() {
        return scheduledEventId;
    }

    public void setScheduledEventId(String scheduledEventId) {
        this.scheduledEventId = scheduledEventId;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AcceptScheduledEventRequest that = (AcceptScheduledEventRequest) obj;
        return Objects.equals(this.scheduledEventId, that.scheduledEventId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(scheduledEventId);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class AcceptScheduledEventRequest {\n");
        sb.append("    scheduledEventId: ").append(toIndentedString(scheduledEventId)).append("\n");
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
