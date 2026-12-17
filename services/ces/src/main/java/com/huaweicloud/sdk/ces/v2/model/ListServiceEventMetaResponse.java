package com.huaweicloud.sdk.ces.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.huaweicloud.sdk.core.SdkResponse;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Response Object
 */
public class ListServiceEventMetaResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "system_events")

    private List<SystemEvent> systemEvents = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "count")

    private Integer count;

    public ListServiceEventMetaResponse withSystemEvents(List<SystemEvent> systemEvents) {
        this.systemEvents = systemEvents;
        return this;
    }

    public ListServiceEventMetaResponse addSystemEventsItem(SystemEvent systemEventsItem) {
        if (this.systemEvents == null) {
            this.systemEvents = new ArrayList<>();
        }
        this.systemEvents.add(systemEventsItem);
        return this;
    }

    public ListServiceEventMetaResponse withSystemEvents(Consumer<List<SystemEvent>> systemEventsSetter) {
        if (this.systemEvents == null) {
            this.systemEvents = new ArrayList<>();
        }
        systemEventsSetter.accept(this.systemEvents);
        return this;
    }

    /**
     * **参数解释**： 云服务事件列表响应体，包含云服务系统事件的详细信息。 
     * @return systemEvents
     */
    public List<SystemEvent> getSystemEvents() {
        return systemEvents;
    }

    public void setSystemEvents(List<SystemEvent> systemEvents) {
        this.systemEvents = systemEvents;
    }

    public ListServiceEventMetaResponse withCount(Integer count) {
        this.count = count;
        return this;
    }

    /**
     * **参数解释**： 查询记录总数。 
     * minimum: 0
     * maximum: 999999999
     * @return count
     */
    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListServiceEventMetaResponse that = (ListServiceEventMetaResponse) obj;
        return Objects.equals(this.systemEvents, that.systemEvents) && Objects.equals(this.count, that.count);
    }

    @Override
    public int hashCode() {
        return Objects.hash(systemEvents, count);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListServiceEventMetaResponse {\n");
        sb.append("    systemEvents: ").append(toIndentedString(systemEvents)).append("\n");
        sb.append("    count: ").append(toIndentedString(count)).append("\n");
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
