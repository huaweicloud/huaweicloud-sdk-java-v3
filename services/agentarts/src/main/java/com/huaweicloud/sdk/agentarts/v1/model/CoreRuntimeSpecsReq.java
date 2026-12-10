package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * **参数解释**: 运行时所需的规格，包含CPU和内存规格。 **约束限制**: 传入的CPU和内存规格组合必须是调用/v1/core/runtime-specs接口返回的当前租户允许的规格范围内的值。 **取值范围**: 不涉及。 **默认取值**: 不涉及。 
 */
public class CoreRuntimeSpecsReq {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cpu_milli_cores")

    private Integer cpuMilliCores;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "memory_size")

    private Integer memorySize;

    public CoreRuntimeSpecsReq withCpuMilliCores(Integer cpuMilliCores) {
        this.cpuMilliCores = cpuMilliCores;
        return this;
    }

    /**
     * **参数解释**: CPU规格（单位：毫核 millicores，1 核 = 1000 毫核）。 **约束限制**: 必须是调用/v1/core/runtime-specs接口返回的当前租户允许的CPU规格取值之一。 **取值范围**: 1000 - 16000。 **默认取值**: 不涉及。 
     * minimum: 1000
     * maximum: 16000
     * @return cpuMilliCores
     */
    public Integer getCpuMilliCores() {
        return cpuMilliCores;
    }

    public void setCpuMilliCores(Integer cpuMilliCores) {
        this.cpuMilliCores = cpuMilliCores;
    }

    public CoreRuntimeSpecsReq withMemorySize(Integer memorySize) {
        this.memorySize = memorySize;
        return this;
    }

    /**
     * **参数解释**: 内存规格（单位：MiB，1 GB = 1024 MiB）。 **约束限制**: 必须是调用/v1/core/runtime-specs接口返回的当前租户允许的内存规格取值之一。 **取值范围**: 512 - 32768。 **默认取值**: 不涉及。 
     * minimum: 512
     * maximum: 32768
     * @return memorySize
     */
    public Integer getMemorySize() {
        return memorySize;
    }

    public void setMemorySize(Integer memorySize) {
        this.memorySize = memorySize;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CoreRuntimeSpecsReq that = (CoreRuntimeSpecsReq) obj;
        return Objects.equals(this.cpuMilliCores, that.cpuMilliCores)
            && Objects.equals(this.memorySize, that.memorySize);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cpuMilliCores, memorySize);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CoreRuntimeSpecsReq {\n");
        sb.append("    cpuMilliCores: ").append(toIndentedString(cpuMilliCores)).append("\n");
        sb.append("    memorySize: ").append(toIndentedString(memorySize)).append("\n");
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
