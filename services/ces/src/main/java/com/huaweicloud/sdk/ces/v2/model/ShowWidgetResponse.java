package com.huaweicloud.sdk.ces.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import com.huaweicloud.sdk.core.SdkResponse;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Response Object
 */
public class ShowWidgetResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "widget_id")

    private String widgetId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "group_id")

    private String groupId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "metrics")

    private List<WidgetMetricResp> metrics = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "title")

    private String title;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "threshold")

    private Double threshold;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "threshold_enabled")

    private Boolean thresholdEnabled;

    /**
     * **参数解释**： 监控视图图表类型。 **取值范围**： - bar：条形图 - line：折线图 - bar_chart：柱状图 - table：表格 - circular_bar：环形柱状图 - area_chart：面积图 - gauge：仪表盘 - stat：数字 
     */
    public static final class ViewEnum {

        /**
         * Enum BAR for value: "bar"
         */
        public static final ViewEnum BAR = new ViewEnum("bar");

        /**
         * Enum LINE for value: "line"
         */
        public static final ViewEnum LINE = new ViewEnum("line");

        /**
         * Enum BAR_CHART for value: "bar_chart"
         */
        public static final ViewEnum BAR_CHART = new ViewEnum("bar_chart");

        /**
         * Enum TABLE for value: "table"
         */
        public static final ViewEnum TABLE = new ViewEnum("table");

        /**
         * Enum CIRCULAR_BAR for value: "circular_bar"
         */
        public static final ViewEnum CIRCULAR_BAR = new ViewEnum("circular_bar");

        /**
         * Enum AREA_CHART for value: "area_chart"
         */
        public static final ViewEnum AREA_CHART = new ViewEnum("area_chart");

        /**
         * Enum GAUGE for value: "gauge"
         */
        public static final ViewEnum GAUGE = new ViewEnum("gauge");

        /**
         * Enum STAT for value: "stat"
         */
        public static final ViewEnum STAT = new ViewEnum("stat");

        private static final Map<String, ViewEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, ViewEnum> createStaticFields() {
            Map<String, ViewEnum> map = new HashMap<>();
            map.put("bar", BAR);
            map.put("line", LINE);
            map.put("bar_chart", BAR_CHART);
            map.put("table", TABLE);
            map.put("circular_bar", CIRCULAR_BAR);
            map.put("area_chart", AREA_CHART);
            map.put("gauge", GAUGE);
            map.put("stat", STAT);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        ViewEnum(String value) {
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
        public static ViewEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new ViewEnum(value));
        }

        public static ViewEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof ViewEnum) {
                return this.value.equals(((ViewEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "view")

    private ViewEnum view;

    /**
     * **参数解释**： 指标展示类型。 **取值范围**： - single：单指标展示 - multiple：多指标展示 
     */
    public static final class MetricDisplayModeEnum {

        /**
         * Enum SINGLE for value: "single"
         */
        public static final MetricDisplayModeEnum SINGLE = new MetricDisplayModeEnum("single");

        /**
         * Enum MULTIPLE for value: "multiple"
         */
        public static final MetricDisplayModeEnum MULTIPLE = new MetricDisplayModeEnum("multiple");

        private static final Map<String, MetricDisplayModeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, MetricDisplayModeEnum> createStaticFields() {
            Map<String, MetricDisplayModeEnum> map = new HashMap<>();
            map.put("single", SINGLE);
            map.put("multiple", MULTIPLE);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        MetricDisplayModeEnum(String value) {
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
        public static MetricDisplayModeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new MetricDisplayModeEnum(value));
        }

        public static MetricDisplayModeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof MetricDisplayModeEnum) {
                return this.value.equals(((MetricDisplayModeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "metric_display_mode")

    private MetricDisplayModeEnum metricDisplayMode;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "properties")

    private BaseWidgetInfoRespProperties properties;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "location")

    private BaseWidgetInfoRespLocation location;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "unit")

    private String unit;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "create_time")

    private Long createTime;

    public ShowWidgetResponse withWidgetId(String widgetId) {
        this.widgetId = widgetId;
        return this;
    }

    /**
     * **参数解释**： 视图ID。 **取值范围**： 字符串必须以wg开头，后跟22个字母和数字，总长度为24个字符。 
     * @return widgetId
     */
    public String getWidgetId() {
        return widgetId;
    }

    public void setWidgetId(String widgetId) {
        this.widgetId = widgetId;
    }

    public ShowWidgetResponse withGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }

    /**
     * **参数解释**： 视图分组id。 **取值范围**： 字符串必须以dg开头，包含22个字母和数字，长度为24个字符或者为default，default代表不分组。 
     * @return groupId
     */
    public String getGroupId() {
        return groupId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public ShowWidgetResponse withMetrics(List<WidgetMetricResp> metrics) {
        this.metrics = metrics;
        return this;
    }

    public ShowWidgetResponse addMetricsItem(WidgetMetricResp metricsItem) {
        if (this.metrics == null) {
            this.metrics = new ArrayList<>();
        }
        this.metrics.add(metricsItem);
        return this;
    }

    public ShowWidgetResponse withMetrics(Consumer<List<WidgetMetricResp>> metricsSetter) {
        if (this.metrics == null) {
            this.metrics = new ArrayList<>();
        }
        metricsSetter.accept(this.metrics);
        return this;
    }

    /**
     * **参数解释**： 指标列表。 
     * @return metrics
     */
    public List<WidgetMetricResp> getMetrics() {
        return metrics;
    }

    public void setMetrics(List<WidgetMetricResp> metrics) {
        this.metrics = metrics;
    }

    public ShowWidgetResponse withTitle(String title) {
        this.title = title;
        return this;
    }

    /**
     * **参数解释**： 监控视图标题。 **取值范围**： 长度为1到128个字符，允许包括以下内容：1、中文汉字；2、拉丁字母；3、英文大小写字母；4、数字(0-9)；5、符号： ” \" ≤ < > & % _ : / ; “ ' ? + , ~ ， （ ） º ( ) [ . -。 
     * @return title
     */
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public ShowWidgetResponse withThreshold(Double threshold) {
        this.threshold = threshold;
        return this;
    }

    /**
     * **参数解释**： 监控视图指标的阈值。 **取值范围**： 最小值为0，最大值为1.7976931348623157e+308。 
     * minimum: 0
     * maximum: 1.7976931348623157E+308
     * @return threshold
     */
    public Double getThreshold() {
        return threshold;
    }

    public void setThreshold(Double threshold) {
        this.threshold = threshold;
    }

    public ShowWidgetResponse withThresholdEnabled(Boolean thresholdEnabled) {
        this.thresholdEnabled = thresholdEnabled;
        return this;
    }

    /**
     * **参数解释**： 阈值是否展示。 **取值范围**： - true：展示 - false：不展示 
     * @return thresholdEnabled
     */
    public Boolean getThresholdEnabled() {
        return thresholdEnabled;
    }

    public void setThresholdEnabled(Boolean thresholdEnabled) {
        this.thresholdEnabled = thresholdEnabled;
    }

    public ShowWidgetResponse withView(ViewEnum view) {
        this.view = view;
        return this;
    }

    /**
     * **参数解释**： 监控视图图表类型。 **取值范围**： - bar：条形图 - line：折线图 - bar_chart：柱状图 - table：表格 - circular_bar：环形柱状图 - area_chart：面积图 - gauge：仪表盘 - stat：数字 
     * @return view
     */
    public ViewEnum getView() {
        return view;
    }

    public void setView(ViewEnum view) {
        this.view = view;
    }

    public ShowWidgetResponse withMetricDisplayMode(MetricDisplayModeEnum metricDisplayMode) {
        this.metricDisplayMode = metricDisplayMode;
        return this;
    }

    /**
     * **参数解释**： 指标展示类型。 **取值范围**： - single：单指标展示 - multiple：多指标展示 
     * @return metricDisplayMode
     */
    public MetricDisplayModeEnum getMetricDisplayMode() {
        return metricDisplayMode;
    }

    public void setMetricDisplayMode(MetricDisplayModeEnum metricDisplayMode) {
        this.metricDisplayMode = metricDisplayMode;
    }

    public ShowWidgetResponse withProperties(BaseWidgetInfoRespProperties properties) {
        this.properties = properties;
        return this;
    }

    public ShowWidgetResponse withProperties(Consumer<BaseWidgetInfoRespProperties> propertiesSetter) {
        if (this.properties == null) {
            this.properties = new BaseWidgetInfoRespProperties();
            propertiesSetter.accept(this.properties);
        }

        return this;
    }

    /**
     * Get properties
     * @return properties
     */
    public BaseWidgetInfoRespProperties getProperties() {
        return properties;
    }

    public void setProperties(BaseWidgetInfoRespProperties properties) {
        this.properties = properties;
    }

    public ShowWidgetResponse withLocation(BaseWidgetInfoRespLocation location) {
        this.location = location;
        return this;
    }

    public ShowWidgetResponse withLocation(Consumer<BaseWidgetInfoRespLocation> locationSetter) {
        if (this.location == null) {
            this.location = new BaseWidgetInfoRespLocation();
            locationSetter.accept(this.location);
        }

        return this;
    }

    /**
     * Get location
     * @return location
     */
    public BaseWidgetInfoRespLocation getLocation() {
        return location;
    }

    public void setLocation(BaseWidgetInfoRespLocation location) {
        this.location = location;
    }

    public ShowWidgetResponse withUnit(String unit) {
        this.unit = unit;
        return this;
    }

    /**
     * **参数解释**： 单位。 **取值范围**： 长度为0到32个字符。 
     * @return unit
     */
    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public ShowWidgetResponse withCreateTime(Long createTime) {
        this.createTime = createTime;
        return this;
    }

    /**
     * **参数解释**： 监控看板创建时间。 **取值范围**： 最小值为1111111111111，最大值为9999999999999。 
     * minimum: 1111111111111
     * maximum: 9999999999999
     * @return createTime
     */
    public Long getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Long createTime) {
        this.createTime = createTime;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ShowWidgetResponse that = (ShowWidgetResponse) obj;
        return Objects.equals(this.widgetId, that.widgetId) && Objects.equals(this.groupId, that.groupId)
            && Objects.equals(this.metrics, that.metrics) && Objects.equals(this.title, that.title)
            && Objects.equals(this.threshold, that.threshold)
            && Objects.equals(this.thresholdEnabled, that.thresholdEnabled) && Objects.equals(this.view, that.view)
            && Objects.equals(this.metricDisplayMode, that.metricDisplayMode)
            && Objects.equals(this.properties, that.properties) && Objects.equals(this.location, that.location)
            && Objects.equals(this.unit, that.unit) && Objects.equals(this.createTime, that.createTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(widgetId,
            groupId,
            metrics,
            title,
            threshold,
            thresholdEnabled,
            view,
            metricDisplayMode,
            properties,
            location,
            unit,
            createTime);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ShowWidgetResponse {\n");
        sb.append("    widgetId: ").append(toIndentedString(widgetId)).append("\n");
        sb.append("    groupId: ").append(toIndentedString(groupId)).append("\n");
        sb.append("    metrics: ").append(toIndentedString(metrics)).append("\n");
        sb.append("    title: ").append(toIndentedString(title)).append("\n");
        sb.append("    threshold: ").append(toIndentedString(threshold)).append("\n");
        sb.append("    thresholdEnabled: ").append(toIndentedString(thresholdEnabled)).append("\n");
        sb.append("    view: ").append(toIndentedString(view)).append("\n");
        sb.append("    metricDisplayMode: ").append(toIndentedString(metricDisplayMode)).append("\n");
        sb.append("    properties: ").append(toIndentedString(properties)).append("\n");
        sb.append("    location: ").append(toIndentedString(location)).append("\n");
        sb.append("    unit: ").append(toIndentedString(unit)).append("\n");
        sb.append("    createTime: ").append(toIndentedString(createTime)).append("\n");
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
