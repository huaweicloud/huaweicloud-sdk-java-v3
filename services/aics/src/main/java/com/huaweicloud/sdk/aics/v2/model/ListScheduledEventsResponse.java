package com.huaweicloud.sdk.aics.v2.model;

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
public class ListScheduledEventsResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "scheduled_events")

    private List<ScheduledEventDetail> scheduledEvents = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "page_info")

    private PageInfo pageInfo;

    public ListScheduledEventsResponse withScheduledEvents(List<ScheduledEventDetail> scheduledEvents) {
        this.scheduledEvents = scheduledEvents;
        return this;
    }

    public ListScheduledEventsResponse addScheduledEventsItem(ScheduledEventDetail scheduledEventsItem) {
        if (this.scheduledEvents == null) {
            this.scheduledEvents = new ArrayList<>();
        }
        this.scheduledEvents.add(scheduledEventsItem);
        return this;
    }

    public ListScheduledEventsResponse withScheduledEvents(Consumer<List<ScheduledEventDetail>> scheduledEventsSetter) {
        if (this.scheduledEvents == null) {
            this.scheduledEvents = new ArrayList<>();
        }
        scheduledEventsSetter.accept(this.scheduledEvents);
        return this;
    }

    /**
     * **参数解释**: 计划事件列表。 **取值范围**: 不涉及。 
     * @return scheduledEvents
     */
    public List<ScheduledEventDetail> getScheduledEvents() {
        return scheduledEvents;
    }

    public void setScheduledEvents(List<ScheduledEventDetail> scheduledEvents) {
        this.scheduledEvents = scheduledEvents;
    }

    public ListScheduledEventsResponse withPageInfo(PageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }

    public ListScheduledEventsResponse withPageInfo(Consumer<PageInfo> pageInfoSetter) {
        if (this.pageInfo == null) {
            this.pageInfo = new PageInfo();
            pageInfoSetter.accept(this.pageInfo);
        }

        return this;
    }

    /**
     * Get pageInfo
     * @return pageInfo
     */
    public PageInfo getPageInfo() {
        return pageInfo;
    }

    public void setPageInfo(PageInfo pageInfo) {
        this.pageInfo = pageInfo;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListScheduledEventsResponse that = (ListScheduledEventsResponse) obj;
        return Objects.equals(this.scheduledEvents, that.scheduledEvents)
            && Objects.equals(this.pageInfo, that.pageInfo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(scheduledEvents, pageInfo);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListScheduledEventsResponse {\n");
        sb.append("    scheduledEvents: ").append(toIndentedString(scheduledEvents)).append("\n");
        sb.append("    pageInfo: ").append(toIndentedString(pageInfo)).append("\n");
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
