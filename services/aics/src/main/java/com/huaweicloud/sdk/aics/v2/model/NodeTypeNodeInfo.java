package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 节点信息
 */
public class NodeTypeNodeInfo {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cpu_info")

    private CpuInfo cpuInfo;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "memory_info")

    private MemoryInfo memoryInfo;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "local_disk_infos")

    private List<LocalDiskInfo> localDiskInfos = null;

    public NodeTypeNodeInfo withCpuInfo(CpuInfo cpuInfo) {
        this.cpuInfo = cpuInfo;
        return this;
    }

    public NodeTypeNodeInfo withCpuInfo(Consumer<CpuInfo> cpuInfoSetter) {
        if (this.cpuInfo == null) {
            this.cpuInfo = new CpuInfo();
            cpuInfoSetter.accept(this.cpuInfo);
        }

        return this;
    }

    /**
     * Get cpuInfo
     * @return cpuInfo
     */
    public CpuInfo getCpuInfo() {
        return cpuInfo;
    }

    public void setCpuInfo(CpuInfo cpuInfo) {
        this.cpuInfo = cpuInfo;
    }

    public NodeTypeNodeInfo withMemoryInfo(MemoryInfo memoryInfo) {
        this.memoryInfo = memoryInfo;
        return this;
    }

    public NodeTypeNodeInfo withMemoryInfo(Consumer<MemoryInfo> memoryInfoSetter) {
        if (this.memoryInfo == null) {
            this.memoryInfo = new MemoryInfo();
            memoryInfoSetter.accept(this.memoryInfo);
        }

        return this;
    }

    /**
     * Get memoryInfo
     * @return memoryInfo
     */
    public MemoryInfo getMemoryInfo() {
        return memoryInfo;
    }

    public void setMemoryInfo(MemoryInfo memoryInfo) {
        this.memoryInfo = memoryInfo;
    }

    public NodeTypeNodeInfo withLocalDiskInfos(List<LocalDiskInfo> localDiskInfos) {
        this.localDiskInfos = localDiskInfos;
        return this;
    }

    public NodeTypeNodeInfo addLocalDiskInfosItem(LocalDiskInfo localDiskInfosItem) {
        if (this.localDiskInfos == null) {
            this.localDiskInfos = new ArrayList<>();
        }
        this.localDiskInfos.add(localDiskInfosItem);
        return this;
    }

    public NodeTypeNodeInfo withLocalDiskInfos(Consumer<List<LocalDiskInfo>> localDiskInfosSetter) {
        if (this.localDiskInfos == null) {
            this.localDiskInfos = new ArrayList<>();
        }
        localDiskInfosSetter.accept(this.localDiskInfos);
        return this;
    }

    /**
     * **参数解释**: 节点的本地磁盘规格信息列表，包含本地盘类型、数量和容量等配置。 **取值范围**: 列表长度1-30。 
     * @return localDiskInfos
     */
    public List<LocalDiskInfo> getLocalDiskInfos() {
        return localDiskInfos;
    }

    public void setLocalDiskInfos(List<LocalDiskInfo> localDiskInfos) {
        this.localDiskInfos = localDiskInfos;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NodeTypeNodeInfo that = (NodeTypeNodeInfo) obj;
        return Objects.equals(this.cpuInfo, that.cpuInfo) && Objects.equals(this.memoryInfo, that.memoryInfo)
            && Objects.equals(this.localDiskInfos, that.localDiskInfos);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cpuInfo, memoryInfo, localDiskInfos);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class NodeTypeNodeInfo {\n");
        sb.append("    cpuInfo: ").append(toIndentedString(cpuInfo)).append("\n");
        sb.append("    memoryInfo: ").append(toIndentedString(memoryInfo)).append("\n");
        sb.append("    localDiskInfos: ").append(toIndentedString(localDiskInfos)).append("\n");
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
