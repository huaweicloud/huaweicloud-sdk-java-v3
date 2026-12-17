package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 节点故障信息
 */
public class NodeFault {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "code")

    private String code;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "anomalyName")

    private String anomalyName;

    public NodeFault withCode(String code) {
        this.code = code;
        return this;
    }

    /**
     * **参数解释**：故障码
     * @return code
     */
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public NodeFault withAnomalyName(String anomalyName) {
        this.anomalyName = anomalyName;
        return this;
    }

    /**
     * **参数解释**：故障实例名称
     * @return anomalyName
     */
    public String getAnomalyName() {
        return anomalyName;
    }

    public void setAnomalyName(String anomalyName) {
        this.anomalyName = anomalyName;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NodeFault that = (NodeFault) obj;
        return Objects.equals(this.code, that.code) && Objects.equals(this.anomalyName, that.anomalyName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, anomalyName);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class NodeFault {\n");
        sb.append("    code: ").append(toIndentedString(code)).append("\n");
        sb.append("    anomalyName: ").append(toIndentedString(anomalyName)).append("\n");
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
