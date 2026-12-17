package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * ResourceSummary
 */
public class ResourceSummary {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cpu")

    private CpuResource cpu;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "gpu")

    private List<ResourceQuantity> gpu = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "npu")

    private List<ResourceQuantity> npu = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "memory")

    private MemoryResource memory;

    public ResourceSummary withCpu(CpuResource cpu) {
        this.cpu = cpu;
        return this;
    }

    public ResourceSummary withCpu(Consumer<CpuResource> cpuSetter) {
        if (this.cpu == null) {
            this.cpu = new CpuResource();
            cpuSetter.accept(this.cpu);
        }

        return this;
    }

    /**
     * Get cpu
     * @return cpu
     */
    public CpuResource getCpu() {
        return cpu;
    }

    public void setCpu(CpuResource cpu) {
        this.cpu = cpu;
    }

    public ResourceSummary withGpu(List<ResourceQuantity> gpu) {
        this.gpu = gpu;
        return this;
    }

    public ResourceSummary addGpuItem(ResourceQuantity gpuItem) {
        if (this.gpu == null) {
            this.gpu = new ArrayList<>();
        }
        this.gpu.add(gpuItem);
        return this;
    }

    public ResourceSummary withGpu(Consumer<List<ResourceQuantity>> gpuSetter) {
        if (this.gpu == null) {
            this.gpu = new ArrayList<>();
        }
        gpuSetter.accept(this.gpu);
        return this;
    }

    /**
     * **参数解释：** GPU资源列表。 **取值范围：** 不涉及。
     * @return gpu
     */
    public List<ResourceQuantity> getGpu() {
        return gpu;
    }

    public void setGpu(List<ResourceQuantity> gpu) {
        this.gpu = gpu;
    }

    public ResourceSummary withNpu(List<ResourceQuantity> npu) {
        this.npu = npu;
        return this;
    }

    public ResourceSummary addNpuItem(ResourceQuantity npuItem) {
        if (this.npu == null) {
            this.npu = new ArrayList<>();
        }
        this.npu.add(npuItem);
        return this;
    }

    public ResourceSummary withNpu(Consumer<List<ResourceQuantity>> npuSetter) {
        if (this.npu == null) {
            this.npu = new ArrayList<>();
        }
        npuSetter.accept(this.npu);
        return this;
    }

    /**
     * **参数解释：** NPU资源列表。 **取值范围：** 不涉及。
     * @return npu
     */
    public List<ResourceQuantity> getNpu() {
        return npu;
    }

    public void setNpu(List<ResourceQuantity> npu) {
        this.npu = npu;
    }

    public ResourceSummary withMemory(MemoryResource memory) {
        this.memory = memory;
        return this;
    }

    public ResourceSummary withMemory(Consumer<MemoryResource> memorySetter) {
        if (this.memory == null) {
            this.memory = new MemoryResource();
            memorySetter.accept(this.memory);
        }

        return this;
    }

    /**
     * Get memory
     * @return memory
     */
    public MemoryResource getMemory() {
        return memory;
    }

    public void setMemory(MemoryResource memory) {
        this.memory = memory;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ResourceSummary that = (ResourceSummary) obj;
        return Objects.equals(this.cpu, that.cpu) && Objects.equals(this.gpu, that.gpu)
            && Objects.equals(this.npu, that.npu) && Objects.equals(this.memory, that.memory);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cpu, gpu, npu, memory);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ResourceSummary {\n");
        sb.append("    cpu: ").append(toIndentedString(cpu)).append("\n");
        sb.append("    gpu: ").append(toIndentedString(gpu)).append("\n");
        sb.append("    npu: ").append(toIndentedString(npu)).append("\n");
        sb.append("    memory: ").append(toIndentedString(memory)).append("\n");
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
