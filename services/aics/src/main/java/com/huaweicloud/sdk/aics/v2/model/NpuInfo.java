package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 超节点规格&amp;节点规格的NPU规格信息
 */
public class NpuInfo {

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
    @JsonProperty(value = "topology")

    private String topology;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "memory_info")

    private MemoryInfo memoryInfo;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "peak_compute")

    private List<PeakCompute> peakCompute = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "bandwidth_gbs")

    private Long bandwidthGbs;

    public NpuInfo withName(String name) {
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

    public NpuInfo withCount(Integer count) {
        this.count = count;
        return this;
    }

    /**
     * **参数解释**: 超节点规格&节点规格中NPU设备数量。该参数用于描述NPU算力规模。 **取值范围**: 最小1，最大64。 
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

    public NpuInfo withClusterNetworkInfo(ClusterNetworkInfo clusterNetworkInfo) {
        this.clusterNetworkInfo = clusterNetworkInfo;
        return this;
    }

    public NpuInfo withClusterNetworkInfo(Consumer<ClusterNetworkInfo> clusterNetworkInfoSetter) {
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

    public NpuInfo withTopology(String topology) {
        this.topology = topology;
        return this;
    }

    /**
     * **参数解释**: NPU集群的拓扑结构，形式为MxN，其中M表示行数，N表示列数。该参数用于描述NPU设备之间的互联拓扑关系，影响NPU集群的通信效率。 **取值范围**: 格式为MxN，M和N均为正整数。 
     * @return topology
     */
    public String getTopology() {
        return topology;
    }

    public void setTopology(String topology) {
        this.topology = topology;
    }

    public NpuInfo withMemoryInfo(MemoryInfo memoryInfo) {
        this.memoryInfo = memoryInfo;
        return this;
    }

    public NpuInfo withMemoryInfo(Consumer<MemoryInfo> memoryInfoSetter) {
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

    public NpuInfo withPeakCompute(List<PeakCompute> peakCompute) {
        this.peakCompute = peakCompute;
        return this;
    }

    public NpuInfo addPeakComputeItem(PeakCompute peakComputeItem) {
        if (this.peakCompute == null) {
            this.peakCompute = new ArrayList<>();
        }
        this.peakCompute.add(peakComputeItem);
        return this;
    }

    public NpuInfo withPeakCompute(Consumer<List<PeakCompute>> peakComputeSetter) {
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

    public NpuInfo withBandwidthGbs(Long bandwidthGbs) {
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
        NpuInfo that = (NpuInfo) obj;
        return Objects.equals(this.name, that.name) && Objects.equals(this.count, that.count)
            && Objects.equals(this.clusterNetworkInfo, that.clusterNetworkInfo)
            && Objects.equals(this.topology, that.topology) && Objects.equals(this.memoryInfo, that.memoryInfo)
            && Objects.equals(this.peakCompute, that.peakCompute)
            && Objects.equals(this.bandwidthGbs, that.bandwidthGbs);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, count, clusterNetworkInfo, topology, memoryInfo, peakCompute, bandwidthGbs);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class NpuInfo {\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    count: ").append(toIndentedString(count)).append("\n");
        sb.append("    clusterNetworkInfo: ").append(toIndentedString(clusterNetworkInfo)).append("\n");
        sb.append("    topology: ").append(toIndentedString(topology)).append("\n");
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
