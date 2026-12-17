package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 节点状态数据模型。
 */
public class NodeStatus {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "phase")

    private String phase;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "az")

    private String az;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "privateIp")

    private String privateIp;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "privateIpV6")

    private String privateIpV6;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "resources")

    private NodeResource resources;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "availableResources")

    private NodeResource availableResources;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "remainingResources")

    private NodeResource remainingResources;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "abnormalReason")

    private String abnormalReason;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "workloadCount")

    private Integer workloadCount;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "workloadCountByBatch")

    private Integer workloadCountByBatch;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "workloadCountBySpod")

    private Integer workloadCountBySpod;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "fragmentCards")

    private String fragmentCards;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "fragmentCardsByBatch")

    private String fragmentCardsByBatch;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "fragmentCardsBySpod")

    private String fragmentCardsBySpod;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "plugins")

    private List<NodePluginCondition> plugins = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "driver")

    private NodeDriverStatus driver;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "os")

    private Osvo os;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "taints")

    private List<Taint> taints = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "rootVolume")

    private VolumeVO rootVolume;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "dataVolumes")

    private List<VolumeVO> dataVolumes = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "unschedulable")

    private Boolean unschedulable;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "faults")

    private List<NodeFault> faults = null;

    public NodeStatus withPhase(String phase) {
        this.phase = phase;
        return this;
    }

    /**
     * **参数解释**：节点当前状态。 **取值范围**：可选值如下： - Available：节点可用。 - Creating：节点创建中。 - Deleting：节点删除中。 - Abnormal：节点异常。 - Checking: 节点自检中。
     * @return phase
     */
    public String getPhase() {
        return phase;
    }

    public void setPhase(String phase) {
        this.phase = phase;
    }

    public NodeStatus withAz(String az) {
        this.az = az;
        return this;
    }

    /**
     * **参数解释**：节点所在的az。 **取值范围**：不涉及。
     * @return az
     */
    public String getAz() {
        return az;
    }

    public void setAz(String az) {
        this.az = az;
    }

    public NodeStatus withPrivateIp(String privateIp) {
        this.privateIp = privateIp;
        return this;
    }

    /**
     * **参数解释**：节点的IP地址。 **取值范围**：不涉及。
     * @return privateIp
     */
    public String getPrivateIp() {
        return privateIp;
    }

    public void setPrivateIp(String privateIp) {
        this.privateIp = privateIp;
    }

    public NodeStatus withPrivateIpV6(String privateIpV6) {
        this.privateIpV6 = privateIpV6;
        return this;
    }

    /**
     * **参数解释**：节点的IPV6地址。 **取值范围**：不涉及。
     * @return privateIpV6
     */
    public String getPrivateIpV6() {
        return privateIpV6;
    }

    public void setPrivateIpV6(String privateIpV6) {
        this.privateIpV6 = privateIpV6;
    }

    public NodeStatus withResources(NodeResource resources) {
        this.resources = resources;
        return this;
    }

    public NodeStatus withResources(Consumer<NodeResource> resourcesSetter) {
        if (this.resources == null) {
            this.resources = new NodeResource();
            resourcesSetter.accept(this.resources);
        }

        return this;
    }

    /**
     * Get resources
     * @return resources
     */
    public NodeResource getResources() {
        return resources;
    }

    public void setResources(NodeResource resources) {
        this.resources = resources;
    }

    public NodeStatus withAvailableResources(NodeResource availableResources) {
        this.availableResources = availableResources;
        return this;
    }

    public NodeStatus withAvailableResources(Consumer<NodeResource> availableResourcesSetter) {
        if (this.availableResources == null) {
            this.availableResources = new NodeResource();
            availableResourcesSetter.accept(this.availableResources);
        }

        return this;
    }

    /**
     * Get availableResources
     * @return availableResources
     */
    public NodeResource getAvailableResources() {
        return availableResources;
    }

    public void setAvailableResources(NodeResource availableResources) {
        this.availableResources = availableResources;
    }

    public NodeStatus withRemainingResources(NodeResource remainingResources) {
        this.remainingResources = remainingResources;
        return this;
    }

    public NodeStatus withRemainingResources(Consumer<NodeResource> remainingResourcesSetter) {
        if (this.remainingResources == null) {
            this.remainingResources = new NodeResource();
            remainingResourcesSetter.accept(this.remainingResources);
        }

        return this;
    }

    /**
     * Get remainingResources
     * @return remainingResources
     */
    public NodeResource getRemainingResources() {
        return remainingResources;
    }

    public void setRemainingResources(NodeResource remainingResources) {
        this.remainingResources = remainingResources;
    }

    public NodeStatus withAbnormalReason(String abnormalReason) {
        this.abnormalReason = abnormalReason;
        return this;
    }

    /**
     * 节点异常原因。
     * @return abnormalReason
     */
    public String getAbnormalReason() {
        return abnormalReason;
    }

    public void setAbnormalReason(String abnormalReason) {
        this.abnormalReason = abnormalReason;
    }

    public NodeStatus withWorkloadCount(Integer workloadCount) {
        this.workloadCount = workloadCount;
        return this;
    }

    /**
     * 节点上运行中的工作负载数量。
     * @return workloadCount
     */
    public Integer getWorkloadCount() {
        return workloadCount;
    }

    public void setWorkloadCount(Integer workloadCount) {
        this.workloadCount = workloadCount;
    }

    public NodeStatus withWorkloadCountByBatch(Integer workloadCountByBatch) {
        this.workloadCountByBatch = workloadCountByBatch;
        return this;
    }

    /**
     * 同一批次超节点内节点上运行中的工作负载数量总和。
     * @return workloadCountByBatch
     */
    public Integer getWorkloadCountByBatch() {
        return workloadCountByBatch;
    }

    public void setWorkloadCountByBatch(Integer workloadCountByBatch) {
        this.workloadCountByBatch = workloadCountByBatch;
    }

    public NodeStatus withWorkloadCountBySpod(Integer workloadCountBySpod) {
        this.workloadCountBySpod = workloadCountBySpod;
        return this;
    }

    /**
     * 同一批次超节点内同一Slice内节点上运行中的工作负载数量总和。
     * @return workloadCountBySpod
     */
    public Integer getWorkloadCountBySpod() {
        return workloadCountBySpod;
    }

    public void setWorkloadCountBySpod(Integer workloadCountBySpod) {
        this.workloadCountBySpod = workloadCountBySpod;
    }

    public NodeStatus withFragmentCards(String fragmentCards) {
        this.fragmentCards = fragmentCards;
        return this;
    }

    /**
     * 碎片NPU/GPU卡数，节点上使用部分NPU/GPU卡，剩余未使用的卡计入碎片卡数，节点未被使用NPU/GPU的情况不计入碎片卡数。
     * @return fragmentCards
     */
    public String getFragmentCards() {
        return fragmentCards;
    }

    public void setFragmentCards(String fragmentCards) {
        this.fragmentCards = fragmentCards;
    }

    public NodeStatus withFragmentCardsByBatch(String fragmentCardsByBatch) {
        this.fragmentCardsByBatch = fragmentCardsByBatch;
        return this;
    }

    /**
     * 同一批次超节点内节点碎片总和。
     * @return fragmentCardsByBatch
     */
    public String getFragmentCardsByBatch() {
        return fragmentCardsByBatch;
    }

    public void setFragmentCardsByBatch(String fragmentCardsByBatch) {
        this.fragmentCardsByBatch = fragmentCardsByBatch;
    }

    public NodeStatus withFragmentCardsBySpod(String fragmentCardsBySpod) {
        this.fragmentCardsBySpod = fragmentCardsBySpod;
        return this;
    }

    /**
     * 同一批次超节点内同一Slice内节点碎片总和。
     * @return fragmentCardsBySpod
     */
    public String getFragmentCardsBySpod() {
        return fragmentCardsBySpod;
    }

    public void setFragmentCardsBySpod(String fragmentCardsBySpod) {
        this.fragmentCardsBySpod = fragmentCardsBySpod;
    }

    public NodeStatus withPlugins(List<NodePluginCondition> plugins) {
        this.plugins = plugins;
        return this;
    }

    public NodeStatus addPluginsItem(NodePluginCondition pluginsItem) {
        if (this.plugins == null) {
            this.plugins = new ArrayList<>();
        }
        this.plugins.add(pluginsItem);
        return this;
    }

    public NodeStatus withPlugins(Consumer<List<NodePluginCondition>> pluginsSetter) {
        if (this.plugins == null) {
            this.plugins = new ArrayList<>();
        }
        pluginsSetter.accept(this.plugins);
        return this;
    }

    /**
     * **参数解释**：节点上的插件状态信息。
     * @return plugins
     */
    public List<NodePluginCondition> getPlugins() {
        return plugins;
    }

    public void setPlugins(List<NodePluginCondition> plugins) {
        this.plugins = plugins;
    }

    public NodeStatus withDriver(NodeDriverStatus driver) {
        this.driver = driver;
        return this;
    }

    public NodeStatus withDriver(Consumer<NodeDriverStatus> driverSetter) {
        if (this.driver == null) {
            this.driver = new NodeDriverStatus();
            driverSetter.accept(this.driver);
        }

        return this;
    }

    /**
     * Get driver
     * @return driver
     */
    public NodeDriverStatus getDriver() {
        return driver;
    }

    public void setDriver(NodeDriverStatus driver) {
        this.driver = driver;
    }

    public NodeStatus withOs(Osvo os) {
        this.os = os;
        return this;
    }

    public NodeStatus withOs(Consumer<Osvo> osSetter) {
        if (this.os == null) {
            this.os = new Osvo();
            osSetter.accept(this.os);
        }

        return this;
    }

    /**
     * Get os
     * @return os
     */
    public Osvo getOs() {
        return os;
    }

    public void setOs(Osvo os) {
        this.os = os;
    }

    public NodeStatus withTaints(List<Taint> taints) {
        this.taints = taints;
        return this;
    }

    public NodeStatus addTaintsItem(Taint taintsItem) {
        if (this.taints == null) {
            this.taints = new ArrayList<>();
        }
        this.taints.add(taintsItem);
        return this;
    }

    public NodeStatus withTaints(Consumer<List<Taint>> taintsSetter) {
        if (this.taints == null) {
            this.taints = new ArrayList<>();
        }
        taintsSetter.accept(this.taints);
        return this;
    }

    /**
     * **参数解释**：节点上存在的污点。
     * @return taints
     */
    public List<Taint> getTaints() {
        return taints;
    }

    public void setTaints(List<Taint> taints) {
        this.taints = taints;
    }

    public NodeStatus withRootVolume(VolumeVO rootVolume) {
        this.rootVolume = rootVolume;
        return this;
    }

    public NodeStatus withRootVolume(Consumer<VolumeVO> rootVolumeSetter) {
        if (this.rootVolume == null) {
            this.rootVolume = new VolumeVO();
            rootVolumeSetter.accept(this.rootVolume);
        }

        return this;
    }

    /**
     * Get rootVolume
     * @return rootVolume
     */
    public VolumeVO getRootVolume() {
        return rootVolume;
    }

    public void setRootVolume(VolumeVO rootVolume) {
        this.rootVolume = rootVolume;
    }

    public NodeStatus withDataVolumes(List<VolumeVO> dataVolumes) {
        this.dataVolumes = dataVolumes;
        return this;
    }

    public NodeStatus addDataVolumesItem(VolumeVO dataVolumesItem) {
        if (this.dataVolumes == null) {
            this.dataVolumes = new ArrayList<>();
        }
        this.dataVolumes.add(dataVolumesItem);
        return this;
    }

    public NodeStatus withDataVolumes(Consumer<List<VolumeVO>> dataVolumesSetter) {
        if (this.dataVolumes == null) {
            this.dataVolumes = new ArrayList<>();
        }
        dataVolumesSetter.accept(this.dataVolumes);
        return this;
    }

    /**
     * **参数解释**：节点上挂载的数据盘。
     * @return dataVolumes
     */
    public List<VolumeVO> getDataVolumes() {
        return dataVolumes;
    }

    public void setDataVolumes(List<VolumeVO> dataVolumes) {
        this.dataVolumes = dataVolumes;
    }

    public NodeStatus withUnschedulable(Boolean unschedulable) {
        this.unschedulable = unschedulable;
        return this;
    }

    /**
     * **参数解释**：节点被调度开关，用于控制是否接受新作业调度。 **取值范围**：可选值如下： - False：默认值，节点可正常调度。 - True：节点不可调度。
     * @return unschedulable
     */
    public Boolean getUnschedulable() {
        return unschedulable;
    }

    public void setUnschedulable(Boolean unschedulable) {
        this.unschedulable = unschedulable;
    }

    public NodeStatus withFaults(List<NodeFault> faults) {
        this.faults = faults;
        return this;
    }

    public NodeStatus addFaultsItem(NodeFault faultsItem) {
        if (this.faults == null) {
            this.faults = new ArrayList<>();
        }
        this.faults.add(faultsItem);
        return this;
    }

    public NodeStatus withFaults(Consumer<List<NodeFault>> faultsSetter) {
        if (this.faults == null) {
            this.faults = new ArrayList<>();
        }
        faultsSetter.accept(this.faults);
        return this;
    }

    /**
     * **参数解释**：节点故障信息
     * @return faults
     */
    public List<NodeFault> getFaults() {
        return faults;
    }

    public void setFaults(List<NodeFault> faults) {
        this.faults = faults;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NodeStatus that = (NodeStatus) obj;
        return Objects.equals(this.phase, that.phase) && Objects.equals(this.az, that.az)
            && Objects.equals(this.privateIp, that.privateIp) && Objects.equals(this.privateIpV6, that.privateIpV6)
            && Objects.equals(this.resources, that.resources)
            && Objects.equals(this.availableResources, that.availableResources)
            && Objects.equals(this.remainingResources, that.remainingResources)
            && Objects.equals(this.abnormalReason, that.abnormalReason)
            && Objects.equals(this.workloadCount, that.workloadCount)
            && Objects.equals(this.workloadCountByBatch, that.workloadCountByBatch)
            && Objects.equals(this.workloadCountBySpod, that.workloadCountBySpod)
            && Objects.equals(this.fragmentCards, that.fragmentCards)
            && Objects.equals(this.fragmentCardsByBatch, that.fragmentCardsByBatch)
            && Objects.equals(this.fragmentCardsBySpod, that.fragmentCardsBySpod)
            && Objects.equals(this.plugins, that.plugins) && Objects.equals(this.driver, that.driver)
            && Objects.equals(this.os, that.os) && Objects.equals(this.taints, that.taints)
            && Objects.equals(this.rootVolume, that.rootVolume) && Objects.equals(this.dataVolumes, that.dataVolumes)
            && Objects.equals(this.unschedulable, that.unschedulable) && Objects.equals(this.faults, that.faults);
    }

    @Override
    public int hashCode() {
        return Objects.hash(phase,
            az,
            privateIp,
            privateIpV6,
            resources,
            availableResources,
            remainingResources,
            abnormalReason,
            workloadCount,
            workloadCountByBatch,
            workloadCountBySpod,
            fragmentCards,
            fragmentCardsByBatch,
            fragmentCardsBySpod,
            plugins,
            driver,
            os,
            taints,
            rootVolume,
            dataVolumes,
            unschedulable,
            faults);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class NodeStatus {\n");
        sb.append("    phase: ").append(toIndentedString(phase)).append("\n");
        sb.append("    az: ").append(toIndentedString(az)).append("\n");
        sb.append("    privateIp: ").append(toIndentedString(privateIp)).append("\n");
        sb.append("    privateIpV6: ").append(toIndentedString(privateIpV6)).append("\n");
        sb.append("    resources: ").append(toIndentedString(resources)).append("\n");
        sb.append("    availableResources: ").append(toIndentedString(availableResources)).append("\n");
        sb.append("    remainingResources: ").append(toIndentedString(remainingResources)).append("\n");
        sb.append("    abnormalReason: ").append(toIndentedString(abnormalReason)).append("\n");
        sb.append("    workloadCount: ").append(toIndentedString(workloadCount)).append("\n");
        sb.append("    workloadCountByBatch: ").append(toIndentedString(workloadCountByBatch)).append("\n");
        sb.append("    workloadCountBySpod: ").append(toIndentedString(workloadCountBySpod)).append("\n");
        sb.append("    fragmentCards: ").append(toIndentedString(fragmentCards)).append("\n");
        sb.append("    fragmentCardsByBatch: ").append(toIndentedString(fragmentCardsByBatch)).append("\n");
        sb.append("    fragmentCardsBySpod: ").append(toIndentedString(fragmentCardsBySpod)).append("\n");
        sb.append("    plugins: ").append(toIndentedString(plugins)).append("\n");
        sb.append("    driver: ").append(toIndentedString(driver)).append("\n");
        sb.append("    os: ").append(toIndentedString(os)).append("\n");
        sb.append("    taints: ").append(toIndentedString(taints)).append("\n");
        sb.append("    rootVolume: ").append(toIndentedString(rootVolume)).append("\n");
        sb.append("    dataVolumes: ").append(toIndentedString(dataVolumes)).append("\n");
        sb.append("    unschedulable: ").append(toIndentedString(unschedulable)).append("\n");
        sb.append("    faults: ").append(toIndentedString(faults)).append("\n");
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
