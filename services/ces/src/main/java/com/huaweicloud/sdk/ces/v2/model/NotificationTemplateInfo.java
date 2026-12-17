package com.huaweicloud.sdk.ces.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释**： 通知内容模板信息。 **约束限制**： 不涉及。 **取值范围**： 不涉及。 **默认取值**： 不涉及。 
 */
public class NotificationTemplateInfo {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "metric_template_info")

    private List<NotificationTemplate> metricTemplateInfo = null;

    public NotificationTemplateInfo withMetricTemplateInfo(List<NotificationTemplate> metricTemplateInfo) {
        this.metricTemplateInfo = metricTemplateInfo;
        return this;
    }

    public NotificationTemplateInfo addMetricTemplateInfoItem(NotificationTemplate metricTemplateInfoItem) {
        if (this.metricTemplateInfo == null) {
            this.metricTemplateInfo = new ArrayList<>();
        }
        this.metricTemplateInfo.add(metricTemplateInfoItem);
        return this;
    }

    public NotificationTemplateInfo withMetricTemplateInfo(
        Consumer<List<NotificationTemplate>> metricTemplateInfoSetter) {
        if (this.metricTemplateInfo == null) {
            this.metricTemplateInfo = new ArrayList<>();
        }
        metricTemplateInfoSetter.accept(this.metricTemplateInfo);
        return this;
    }

    /**
     * **参数解释**： 指标类型通知内容模板信息。 **约束限制**： 列表对象数量为0到8。 
     * @return metricTemplateInfo
     */
    public List<NotificationTemplate> getMetricTemplateInfo() {
        return metricTemplateInfo;
    }

    public void setMetricTemplateInfo(List<NotificationTemplate> metricTemplateInfo) {
        this.metricTemplateInfo = metricTemplateInfo;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NotificationTemplateInfo that = (NotificationTemplateInfo) obj;
        return Objects.equals(this.metricTemplateInfo, that.metricTemplateInfo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(metricTemplateInfo);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class NotificationTemplateInfo {\n");
        sb.append("    metricTemplateInfo: ").append(toIndentedString(metricTemplateInfo)).append("\n");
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
