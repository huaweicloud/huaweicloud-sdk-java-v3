package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 节点规格的NPU规格信息。与超节点规格的NpuInfo不同，节点规格不包含topology字段， 因为节点规格是单节点维度，不涉及NPU集群的拓扑结构。 
 */
public class NodeTypeNpuInfo {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "name")

    private String name;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "count")

    private Integer count;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cluster_network_info")

    private ClusterNetworkInfo clusterNetworkInfo;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "memory_info")

    private MemoryInfo memoryInfo;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "peak_compute")

    private List<PeakCompute> peakCompute = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "bandwidth_gbs")

    private Long bandwidthGbs;

    public NodeTypeNpuInfo withName(String name) {
        this.name = name;
        return this;
    }

    /**
     * **参数解释**: NPU设备型号，用于标识NPU的具体产品型号，决定NPU的计算能力和特性。 **取值范围**: 长度1-64，只能由英文字母、数字及\"_\"、\"-\"、\".\"组成。 
     * @return name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public NodeTypeNpuInfo withCount(Integer count) {
        this.count = count;
        return this;
    }

    /**
     * **参数解释**: 节点规格中NPU设备数量。该参数用于描述NPU算力规模。 **取值范围**: 最小1，最大64。 
     * minimum: 1
     * maximum: 64
     * @return count
     */
    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public NodeTypeNpuInfo withClusterNetworkInfo(ClusterNetworkInfo clusterNetworkInfo) {
        this.clusterNetworkInfo = clusterNetworkInfo;
        return this;
    }

    public NodeTypeNpuInfo withClusterNetworkInfo(Consumer<ClusterNetworkInfo> clusterNetworkInfoSetter) {
        if (this.clusterNetworkInfo == null) {
            this.clusterNetworkInfo = new ClusterNetworkInfo();
            clusterNetworkInfoSetter.accept(this.clusterNetworkInfo);
        }

        return this;
    }

    /**
     * Get clusterNetworkInfo
     * @return clusterNetworkInfo
     */
    public ClusterNetworkInfo getClusterNetworkInfo() {
        return clusterNetworkInfo;
    }

    public void setClusterNetworkInfo(ClusterNetworkInfo clusterNetworkInfo) {
        this.clusterNetworkInfo = clusterNetworkInfo;
    }

    public NodeTypeNpuInfo withMemoryInfo(MemoryInfo memoryInfo) {
        this.memoryInfo = memoryInfo;
        return this;
    }

    public NodeTypeNpuInfo withMemoryInfo(Consumer<MemoryInfo> memoryInfoSetter) {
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

    public NodeTypeNpuInfo withPeakCompute(List<PeakCompute> peakCompute) {
        this.peakCompute = peakCompute;
        return this;
    }

    public NodeTypeNpuInfo addPeakComputeItem(PeakCompute peakComputeItem) {
        if (this.peakCompute == null) {
            this.peakCompute = new ArrayList<>();
        }
        this.peakCompute.add(peakComputeItem);
        return this;
    }

    public NodeTypeNpuInfo withPeakCompute(Consumer<List<PeakCompute>> peakComputeSetter) {
        if (this.peakCompute == null) {
            this.peakCompute = new ArrayList<>();
        }
        peakComputeSetter.accept(this.peakCompute);
        return this;
    }

    /**
     * **参数解释**: NPU设备的峰值算力信息列表，每个元素包含一种精度类型及其对应的算力值和单位。该参数用于描述NPU在不同精度下的峰值计算性能。 **取值范围**: 列表长度1-16。 
     * @return peakCompute
     */
    public List<PeakCompute> getPeakCompute() {
        return peakCompute;
    }

    public void setPeakCompute(List<PeakCompute> peakCompute) {
        this.peakCompute = peakCompute;
    }

    public NodeTypeNpuInfo withBandwidthGbs(Long bandwidthGbs) {
        this.bandwidthGbs = bandwidthGbs;
        return this;
    }

    /**
     * **参数解释**: NPU设备的显存带宽，单位为GB/s。该参数用于描述NPU显存的数据传输速率，影响大规模模型训练时的数据吞吐能力。 **取值范围**: 以实际设备为准，数值限制为1-99999999。 
     * minimum: 1
     * maximum: 99999999
     * @return bandwidthGbs
     */
    public Long getBandwidthGbs() {
        return bandwidthGbs;
    }

    public void setBandwidthGbs(Long bandwidthGbs) {
        this.bandwidthGbs = bandwidthGbs;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NodeTypeNpuInfo that = (NodeTypeNpuInfo) obj;
        return Objects.equals(this.name, that.name) && Objects.equals(this.count, that.count)
            && Objects.equals(this.clusterNetworkInfo, that.clusterNetworkInfo)
            && Objects.equals(this.memoryInfo, that.memoryInfo) && Objects.equals(this.peakCompute, that.peakCompute)
            && Objects.equals(this.bandwidthGbs, that.bandwidthGbs);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, count, clusterNetworkInfo, memoryInfo, peakCompute, bandwidthGbs);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class NodeTypeNpuInfo {\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    count: ").append(toIndentedString(count)).append("\n");
        sb.append("    clusterNetworkInfo: ").append(toIndentedString(clusterNetworkInfo)).append("\n");
        sb.append("    memoryInfo: ").append(toIndentedString(memoryInfo)).append("\n");
        sb.append("    peakCompute: ").append(toIndentedString(peakCompute)).append("\n");
        sb.append("    bandwidthGbs: ").append(toIndentedString(bandwidthGbs)).append("\n");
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
