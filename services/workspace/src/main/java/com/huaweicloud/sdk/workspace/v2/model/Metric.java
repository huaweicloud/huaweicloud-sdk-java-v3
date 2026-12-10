package com.huaweicloud.sdk.workspace.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 指标。
 */
public class Metric {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "metric_name")

    private String metricName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "metric_value")

    private Double metricValue;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "string_value")

    private String stringValue;

    public Metric withMetricName(String metricName) {
        this.metricName = metricName;
        return this;
    }

    /**
     * 指标名称。
     * @return metricName
     */
    public String getMetricName() {
        return metricName;
    }

    public void setMetricName(String metricName) {
        this.metricName = metricName;
    }

    public Metric withMetricValue(Double metricValue) {
        this.metricValue = metricValue;
        return this;
    }

    /**
     * 指标值。
     * @return metricValue
     */
    public Double getMetricValue() {
        return metricValue;
    }

    public void setMetricValue(Double metricValue) {
        this.metricValue = metricValue;
    }

    public Metric withStringValue(String stringValue) {
        this.stringValue = stringValue;
        return this;
    }

    /**
     * 字符串型指标值，不同指标格式如下： cpu_top: [{\"rk\": 1, \"p\":1234, \"n\":\"chrome.exe\",\"c\":18.5}] rk：排名，p：进程ID，n：进程名称，c：CPU使用率（%）。 mem_top: [{\"rk\": 1, \"p\":1234, \"n\":\"chrome.exe\",\"m\":2048}] rk：排名，p：进程ID，n：进程名称，m：内存使用量（MB）。 disk_activity_top: [{\"rk\": 1, \"p\":1234, \"n\":\"chrome.exe\",\"r\":10485730, \"w\": 2097152}] rk：排名，p：进程ID，n：进程名称，r：读取速度（Kbps），w：写入速度（Kbps）。 disk_read_top: 同 disk_activity_top 格式。 disk_write_top: 同 disk_activity_top 格式。 net_in_top: [{\"rk\": 1, \"p\":1234, \"n\":\"chrome.exe\",\"r\":85730, \"s\":7152}] rk：排名，p：进程ID，n：进程名称，r：接收速度（Kbps），s：发送速度（Kbps）。 net_out_top: 同 net_in_top 格式。 handle_top: [{\"rk\": 1, \"p\":1234, \"n\":\"chrome.exe\",\"h\":85730}] rk：排名，p：进程ID，n：进程名称，h：句柄数（个）。 gpu_mem_top: [{\"rk\": 1, \"p\":1234, \"n\":\"chrome.exe\",\"g\":85730}] rk：排名，p：进程ID，n：进程名称，g：显存使用量（MB）。 inventory_apps: [{\"n\": \"VLC media player\", \"v\": \"3.0.8\", \"p\": \"VideoLan\", \"t\": \"2025-04-18\"}] n：应用名称，v：版本，p：发布者，t：安装时间。 inventory_services: [{\"n\": \"AJRouter\", \"d\": \"AIJoyn Router Service\", \"s\": \"Stopped\", \"st\": \"Manual\"}] n：服务名称，d：描述，s：状态（Running 运行中，Stopped 已停止，Paused 暂停），st：启动类型（Automatic 自动启动，Manual 手动启动，Disabled 禁止，Unknown 未知）。 inventory_drivers: [{\"n\": \"1394ohci\", \"d\": \"1394 OHCI Compliant Host Controller\", \"s\": \"Stopped\"}] n：驱动名称，d：描述，s：状态（Running 运行中，Stopped 已停止，Paused 暂停）。 inventory_devices: [{\"n\": \"Token 3000\", \"vid\": \"xxxx\", \"pid\": \"yyyy\", \"dr\": \"zzz.inf\"}] n：设备名称，vid：供应商编号，pid：产品编号，dr：驱动。
     * @return stringValue
     */
    public String getStringValue() {
        return stringValue;
    }

    public void setStringValue(String stringValue) {
        this.stringValue = stringValue;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Metric that = (Metric) obj;
        return Objects.equals(this.metricName, that.metricName) && Objects.equals(this.metricValue, that.metricValue)
            && Objects.equals(this.stringValue, that.stringValue);
    }

    @Override
    public int hashCode() {
        return Objects.hash(metricName, metricValue, stringValue);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class Metric {\n");
        sb.append("    metricName: ").append(toIndentedString(metricName)).append("\n");
        sb.append("    metricValue: ").append(toIndentedString(metricValue)).append("\n");
        sb.append("    stringValue: ").append(toIndentedString(stringValue)).append("\n");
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
