package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 超节点规格&amp;节点规格的业务网络规格信息
 */
public class NetworkInfo {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "max_interface_count")

    private Integer maxInterfaceCount;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "uboe_supported")

    private Boolean uboeSupported;

    public NetworkInfo withMaxInterfaceCount(Integer maxInterfaceCount) {
        this.maxInterfaceCount = maxInterfaceCount;
        return this;
    }

    /**
     * **参数解释**: 超节点规格&节点规格最大支持挂载的业务网卡数量。该参数用于限制可挂载的业务网卡上限，影响节点的网络扩展能力。 **取值范围**: 最小1，最大1024，不允许为0或负数。 
     * minimum: 1
     * maximum: 1024
     * @return maxInterfaceCount
     */
    public Integer getMaxInterfaceCount() {
        return maxInterfaceCount;
    }

    public void setMaxInterfaceCount(Integer maxInterfaceCount) {
        this.maxInterfaceCount = maxInterfaceCount;
    }

    public NetworkInfo withUboeSupported(Boolean uboeSupported) {
        this.uboeSupported = uboeSupported;
        return this;
    }

    /**
     * **参数解释**: 超节点规格&节点规格是否支持UBoE（Universal Blade Optical Ethernet）高速网络。该参数用于标识节点是否具备UBoE高速网络接入能力，影响节点的网络通信性能。 **取值范围**:  - true: 支持UBoE - false: 不支持UBoE 
     * @return uboeSupported
     */
    public Boolean getUboeSupported() {
        return uboeSupported;
    }

    public void setUboeSupported(Boolean uboeSupported) {
        this.uboeSupported = uboeSupported;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NetworkInfo that = (NetworkInfo) obj;
        return Objects.equals(this.maxInterfaceCount, that.maxInterfaceCount)
            && Objects.equals(this.uboeSupported, that.uboeSupported);
    }

    @Override
    public int hashCode() {
        return Objects.hash(maxInterfaceCount, uboeSupported);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class NetworkInfo {\n");
        sb.append("    maxInterfaceCount: ").append(toIndentedString(maxInterfaceCount)).append("\n");
        sb.append("    uboeSupported: ").append(toIndentedString(uboeSupported)).append("\n");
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
