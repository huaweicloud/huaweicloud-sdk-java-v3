package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 超节点规格&amp;节点规格的CPU规格信息
 */
public class CpuInfo {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "vcpus")

    private Integer vcpus;

    public CpuInfo withVcpus(Integer vcpus) {
        this.vcpus = vcpus;
        return this;
    }

    /**
     * **参数解释**: 超节点规格&节点规格的vCPU数量。该参数用于描述单个计算节点的CPU算力，影响节点的计算性能。 **取值范围**: 最小1，最大99999，不超过实际机型支持上限。 
     * minimum: 1
     * maximum: 99999
     * @return vcpus
     */
    public Integer getVcpus() {
        return vcpus;
    }

    public void setVcpus(Integer vcpus) {
        this.vcpus = vcpus;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CpuInfo that = (CpuInfo) obj;
        return Objects.equals(this.vcpus, that.vcpus);
    }

    @Override
    public int hashCode() {
        return Objects.hash(vcpus);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CpuInfo {\n");
        sb.append("    vcpus: ").append(toIndentedString(vcpus)).append("\n");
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
