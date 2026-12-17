package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.huaweicloud.sdk.core.SdkResponse;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Response Object
 */
public class ShowOsConfigResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "networkCidrs")

    private List<String> networkCidrs = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "networkQuota")

    private Integer networkQuota;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "networkSubnetTypes")

    private List<String> networkSubnetTypes = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "poolQuota")

    private Integer poolQuota;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "poolHighAvailable")

    private Boolean poolHighAvailable;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "maxPoolFlavors")

    private Integer maxPoolFlavors;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "clusterFlavorSpecs")

    private String clusterFlavorSpecs;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "licenseScopeType")

    private String licenseScopeType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "nodeOSVersionSupport")

    private List<OsVersion> nodeOSVersionSupport = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "volumeTypes")

    private List<String> volumeTypes = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "poolScopePlugins")

    private List<PoolScopePlugin> poolScopePlugins = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "liteClusterSupportCceVersions")

    private List<String> liteClusterSupportCceVersions = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "autoRecoveryDefaults")

    private IdleAutoRecoveryDefaults autoRecoveryDefaults;

    public ShowOsConfigResponse withNetworkCidrs(List<String> networkCidrs) {
        this.networkCidrs = networkCidrs;
        return this;
    }

    public ShowOsConfigResponse addNetworkCidrsItem(String networkCidrsItem) {
        if (this.networkCidrs == null) {
            this.networkCidrs = new ArrayList<>();
        }
        this.networkCidrs.add(networkCidrsItem);
        return this;
    }

    public ShowOsConfigResponse withNetworkCidrs(Consumer<List<String>> networkCidrsSetter) {
        if (this.networkCidrs == null) {
            this.networkCidrs = new ArrayList<>();
        }
        networkCidrsSetter.accept(this.networkCidrs);
        return this;
    }

    /**
     * **参数解释**：网络配置项。
     * @return networkCidrs
     */
    public List<String> getNetworkCidrs() {
        return networkCidrs;
    }

    public void setNetworkCidrs(List<String> networkCidrs) {
        this.networkCidrs = networkCidrs;
    }

    public ShowOsConfigResponse withNetworkQuota(Integer networkQuota) {
        this.networkQuota = networkQuota;
        return this;
    }

    /**
     * **参数解释**：用户可创建网络个数配额。 **取值范围**：不涉及
     * @return networkQuota
     */
    public Integer getNetworkQuota() {
        return networkQuota;
    }

    public void setNetworkQuota(Integer networkQuota) {
        this.networkQuota = networkQuota;
    }

    public ShowOsConfigResponse withNetworkSubnetTypes(List<String> networkSubnetTypes) {
        this.networkSubnetTypes = networkSubnetTypes;
        return this;
    }

    public ShowOsConfigResponse addNetworkSubnetTypesItem(String networkSubnetTypesItem) {
        if (this.networkSubnetTypes == null) {
            this.networkSubnetTypes = new ArrayList<>();
        }
        this.networkSubnetTypes.add(networkSubnetTypesItem);
        return this;
    }

    public ShowOsConfigResponse withNetworkSubnetTypes(Consumer<List<String>> networkSubnetTypesSetter) {
        if (this.networkSubnetTypes == null) {
            this.networkSubnetTypes = new ArrayList<>();
        }
        networkSubnetTypesSetter.accept(this.networkSubnetTypes);
        return this;
    }

    /**
     * **参数解释**：可选的网络子网类型列表。
     * @return networkSubnetTypes
     */
    public List<String> getNetworkSubnetTypes() {
        return networkSubnetTypes;
    }

    public void setNetworkSubnetTypes(List<String> networkSubnetTypes) {
        this.networkSubnetTypes = networkSubnetTypes;
    }

    public ShowOsConfigResponse withPoolQuota(Integer poolQuota) {
        this.poolQuota = poolQuota;
        return this;
    }

    /**
     * **参数解释**：用户可创建资源池个数配额。 **取值范围**：不涉及
     * @return poolQuota
     */
    public Integer getPoolQuota() {
        return poolQuota;
    }

    public void setPoolQuota(Integer poolQuota) {
        this.poolQuota = poolQuota;
    }

    public ShowOsConfigResponse withPoolHighAvailable(Boolean poolHighAvailable) {
        this.poolHighAvailable = poolHighAvailable;
        return this;
    }

    /**
     * **参数解释**：当前环境/局点是否支持创建高可用资源池。 **取值范围**： - true：支持 - false：不支持
     * @return poolHighAvailable
     */
    public Boolean getPoolHighAvailable() {
        return poolHighAvailable;
    }

    public void setPoolHighAvailable(Boolean poolHighAvailable) {
        this.poolHighAvailable = poolHighAvailable;
    }

    public ShowOsConfigResponse withMaxPoolFlavors(Integer maxPoolFlavors) {
        this.maxPoolFlavors = maxPoolFlavors;
        return this;
    }

    /**
     * **参数解释**：资源池支持包含的最多的资源规格数量。 **取值范围**：不涉及。
     * @return maxPoolFlavors
     */
    public Integer getMaxPoolFlavors() {
        return maxPoolFlavors;
    }

    public void setMaxPoolFlavors(Integer maxPoolFlavors) {
        this.maxPoolFlavors = maxPoolFlavors;
    }

    public ShowOsConfigResponse withClusterFlavorSpecs(String clusterFlavorSpecs) {
        this.clusterFlavorSpecs = clusterFlavorSpecs;
        return this;
    }

    /**
     * **参数解释**：k8s集群管理节点规格列表。 **取值范围**：不涉及。
     * @return clusterFlavorSpecs
     */
    public String getClusterFlavorSpecs() {
        return clusterFlavorSpecs;
    }

    public void setClusterFlavorSpecs(String clusterFlavorSpecs) {
        this.clusterFlavorSpecs = clusterFlavorSpecs;
    }

    public ShowOsConfigResponse withLicenseScopeType(String licenseScopeType) {
        this.licenseScopeType = licenseScopeType;
        return this;
    }

    /**
     * **参数解释**：当前环境导入的license支持创建的作业类型。 **取值范围**：可选值如下：   - single：标识只支持创建单训练、单推理的资源池   - multi：表示支持创建训推共池。
     * @return licenseScopeType
     */
    public String getLicenseScopeType() {
        return licenseScopeType;
    }

    public void setLicenseScopeType(String licenseScopeType) {
        this.licenseScopeType = licenseScopeType;
    }

    public ShowOsConfigResponse withNodeOSVersionSupport(List<OsVersion> nodeOSVersionSupport) {
        this.nodeOSVersionSupport = nodeOSVersionSupport;
        return this;
    }

    public ShowOsConfigResponse addNodeOSVersionSupportItem(OsVersion nodeOSVersionSupportItem) {
        if (this.nodeOSVersionSupport == null) {
            this.nodeOSVersionSupport = new ArrayList<>();
        }
        this.nodeOSVersionSupport.add(nodeOSVersionSupportItem);
        return this;
    }

    public ShowOsConfigResponse withNodeOSVersionSupport(Consumer<List<OsVersion>> nodeOSVersionSupportSetter) {
        if (this.nodeOSVersionSupport == null) {
            this.nodeOSVersionSupport = new ArrayList<>();
        }
        nodeOSVersionSupportSetter.accept(this.nodeOSVersionSupport);
        return this;
    }

    /**
     * **参数解释**：支持选择的节点镜像版本列表。
     * @return nodeOSVersionSupport
     */
    public List<OsVersion> getNodeOSVersionSupport() {
        return nodeOSVersionSupport;
    }

    public void setNodeOSVersionSupport(List<OsVersion> nodeOSVersionSupport) {
        this.nodeOSVersionSupport = nodeOSVersionSupport;
    }

    public ShowOsConfigResponse withVolumeTypes(List<String> volumeTypes) {
        this.volumeTypes = volumeTypes;
        return this;
    }

    public ShowOsConfigResponse addVolumeTypesItem(String volumeTypesItem) {
        if (this.volumeTypes == null) {
            this.volumeTypes = new ArrayList<>();
        }
        this.volumeTypes.add(volumeTypesItem);
        return this;
    }

    public ShowOsConfigResponse withVolumeTypes(Consumer<List<String>> volumeTypesSetter) {
        if (this.volumeTypes == null) {
            this.volumeTypes = new ArrayList<>();
        }
        volumeTypesSetter.accept(this.volumeTypes);
        return this;
    }

    /**
     * **参数解释**：支持的磁盘类型。
     * @return volumeTypes
     */
    public List<String> getVolumeTypes() {
        return volumeTypes;
    }

    public void setVolumeTypes(List<String> volumeTypes) {
        this.volumeTypes = volumeTypes;
    }

    public ShowOsConfigResponse withPoolScopePlugins(List<PoolScopePlugin> poolScopePlugins) {
        this.poolScopePlugins = poolScopePlugins;
        return this;
    }

    public ShowOsConfigResponse addPoolScopePluginsItem(PoolScopePlugin poolScopePluginsItem) {
        if (this.poolScopePlugins == null) {
            this.poolScopePlugins = new ArrayList<>();
        }
        this.poolScopePlugins.add(poolScopePluginsItem);
        return this;
    }

    public ShowOsConfigResponse withPoolScopePlugins(Consumer<List<PoolScopePlugin>> poolScopePluginsSetter) {
        if (this.poolScopePlugins == null) {
            this.poolScopePlugins = new ArrayList<>();
        }
        poolScopePluginsSetter.accept(this.poolScopePlugins);
        return this;
    }

    /**
     * **参数解释**：资源池作业类型相关配置信息。
     * @return poolScopePlugins
     */
    public List<PoolScopePlugin> getPoolScopePlugins() {
        return poolScopePlugins;
    }

    public void setPoolScopePlugins(List<PoolScopePlugin> poolScopePlugins) {
        this.poolScopePlugins = poolScopePlugins;
    }

    public ShowOsConfigResponse withLiteClusterSupportCceVersions(List<String> liteClusterSupportCceVersions) {
        this.liteClusterSupportCceVersions = liteClusterSupportCceVersions;
        return this;
    }

    public ShowOsConfigResponse addLiteClusterSupportCceVersionsItem(String liteClusterSupportCceVersionsItem) {
        if (this.liteClusterSupportCceVersions == null) {
            this.liteClusterSupportCceVersions = new ArrayList<>();
        }
        this.liteClusterSupportCceVersions.add(liteClusterSupportCceVersionsItem);
        return this;
    }

    public ShowOsConfigResponse withLiteClusterSupportCceVersions(
        Consumer<List<String>> liteClusterSupportCceVersionsSetter) {
        if (this.liteClusterSupportCceVersions == null) {
            this.liteClusterSupportCceVersions = new ArrayList<>();
        }
        liteClusterSupportCceVersionsSetter.accept(this.liteClusterSupportCceVersions);
        return this;
    }

    /**
     * 参数解释：创建lite cluster支持选择的cce集群版本列表。 取值范围：不涉及。
     * @return liteClusterSupportCceVersions
     */
    public List<String> getLiteClusterSupportCceVersions() {
        return liteClusterSupportCceVersions;
    }

    public void setLiteClusterSupportCceVersions(List<String> liteClusterSupportCceVersions) {
        this.liteClusterSupportCceVersions = liteClusterSupportCceVersions;
    }

    public ShowOsConfigResponse withAutoRecoveryDefaults(IdleAutoRecoveryDefaults autoRecoveryDefaults) {
        this.autoRecoveryDefaults = autoRecoveryDefaults;
        return this;
    }

    public ShowOsConfigResponse withAutoRecoveryDefaults(
        Consumer<IdleAutoRecoveryDefaults> autoRecoveryDefaultsSetter) {
        if (this.autoRecoveryDefaults == null) {
            this.autoRecoveryDefaults = new IdleAutoRecoveryDefaults();
            autoRecoveryDefaultsSetter.accept(this.autoRecoveryDefaults);
        }

        return this;
    }

    /**
     * Get autoRecoveryDefaults
     * @return autoRecoveryDefaults
     */
    public IdleAutoRecoveryDefaults getAutoRecoveryDefaults() {
        return autoRecoveryDefaults;
    }

    public void setAutoRecoveryDefaults(IdleAutoRecoveryDefaults autoRecoveryDefaults) {
        this.autoRecoveryDefaults = autoRecoveryDefaults;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ShowOsConfigResponse that = (ShowOsConfigResponse) obj;
        return Objects.equals(this.networkCidrs, that.networkCidrs)
            && Objects.equals(this.networkQuota, that.networkQuota)
            && Objects.equals(this.networkSubnetTypes, that.networkSubnetTypes)
            && Objects.equals(this.poolQuota, that.poolQuota)
            && Objects.equals(this.poolHighAvailable, that.poolHighAvailable)
            && Objects.equals(this.maxPoolFlavors, that.maxPoolFlavors)
            && Objects.equals(this.clusterFlavorSpecs, that.clusterFlavorSpecs)
            && Objects.equals(this.licenseScopeType, that.licenseScopeType)
            && Objects.equals(this.nodeOSVersionSupport, that.nodeOSVersionSupport)
            && Objects.equals(this.volumeTypes, that.volumeTypes)
            && Objects.equals(this.poolScopePlugins, that.poolScopePlugins)
            && Objects.equals(this.liteClusterSupportCceVersions, that.liteClusterSupportCceVersions)
            && Objects.equals(this.autoRecoveryDefaults, that.autoRecoveryDefaults);
    }

    @Override
    public int hashCode() {
        return Objects.hash(networkCidrs,
            networkQuota,
            networkSubnetTypes,
            poolQuota,
            poolHighAvailable,
            maxPoolFlavors,
            clusterFlavorSpecs,
            licenseScopeType,
            nodeOSVersionSupport,
            volumeTypes,
            poolScopePlugins,
            liteClusterSupportCceVersions,
            autoRecoveryDefaults);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ShowOsConfigResponse {\n");
        sb.append("    networkCidrs: ").append(toIndentedString(networkCidrs)).append("\n");
        sb.append("    networkQuota: ").append(toIndentedString(networkQuota)).append("\n");
        sb.append("    networkSubnetTypes: ").append(toIndentedString(networkSubnetTypes)).append("\n");
        sb.append("    poolQuota: ").append(toIndentedString(poolQuota)).append("\n");
        sb.append("    poolHighAvailable: ").append(toIndentedString(poolHighAvailable)).append("\n");
        sb.append("    maxPoolFlavors: ").append(toIndentedString(maxPoolFlavors)).append("\n");
        sb.append("    clusterFlavorSpecs: ").append(toIndentedString(clusterFlavorSpecs)).append("\n");
        sb.append("    licenseScopeType: ").append(toIndentedString(licenseScopeType)).append("\n");
        sb.append("    nodeOSVersionSupport: ").append(toIndentedString(nodeOSVersionSupport)).append("\n");
        sb.append("    volumeTypes: ").append(toIndentedString(volumeTypes)).append("\n");
        sb.append("    poolScopePlugins: ").append(toIndentedString(poolScopePlugins)).append("\n");
        sb.append("    liteClusterSupportCceVersions: ")
            .append(toIndentedString(liteClusterSupportCceVersions))
            .append("\n");
        sb.append("    autoRecoveryDefaults: ").append(toIndentedString(autoRecoveryDefaults)).append("\n");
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
