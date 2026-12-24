package com.huaweicloud.sdk.cce.v3.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * NodeProvisionOptions
 */
public class NodeProvisionOptions {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "allocationStrategy")

    private String allocationStrategy;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "availableZones")

    private List<String> availableZones = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "flavors")

    private List<String> flavors = null;

    public NodeProvisionOptions withAllocationStrategy(String allocationStrategy) {
        this.allocationStrategy = allocationStrategy;
        return this;
    }

    /**
     * **参数解释**： 多规格实例分配策略。当配置了多个规格时，弹性伸缩（AS）服务根据该策略选择实际创建的实例规格。 **约束限制**： 不涉及 **取值范围**： - capacity-optimized-prioritized：在规格容量满足范围内按用户指定的规格列表顺序排序，适用于竞价计费模式。 - price-capacity-optimized：按规格容量+价格数据排序，适用于竞价计费模式。 - capacity-optimized：按规格容量排序，适用于竞价计费模式。 - lowest-price：按规格价格排序，适用于竞价/按需计费模式。 - prioritized：按用户指定的规格列表顺序排序，适用于按需计费模式。  **默认取值**： 竞价计费时默认为lowest-price；按需计费时默认为prioritized。
     * @return allocationStrategy
     */
    public String getAllocationStrategy() {
        return allocationStrategy;
    }

    public void setAllocationStrategy(String allocationStrategy) {
        this.allocationStrategy = allocationStrategy;
    }

    public NodeProvisionOptions withAvailableZones(List<String> availableZones) {
        this.availableZones = availableZones;
        return this;
    }

    public NodeProvisionOptions addAvailableZonesItem(String availableZonesItem) {
        if (this.availableZones == null) {
            this.availableZones = new ArrayList<>();
        }
        this.availableZones.add(availableZonesItem);
        return this;
    }

    public NodeProvisionOptions withAvailableZones(Consumer<List<String>> availableZonesSetter) {
        if (this.availableZones == null) {
            this.availableZones = new ArrayList<>();
        }
        availableZonesSetter.accept(this.availableZones);
        return this;
    }

    /**
     * **参数解释**： 待创建节点可用的可用区列表，弹性伸缩（AS）服务将从该列表中为每个实例选择合适的可用区。 **约束限制**： - 至少需要指定1个可用区 - 当集群为分布式集群时，所选可用区必须归属于当前分区（partition）。  **取值范围**： [CCE支持的可用区请参考[地区和终端节点](https://console.huaweicloud.com/apiexplorer/#/endpoint/CCE)。](tag:hws) [CCE支持的可用区请参考[地区和终端节点](https://console-intl.huaweicloud.com/apiexplorer/#/endpoint/CCE)。](tag:hws_hk) **默认取值**： 不涉及
     * @return availableZones
     */
    public List<String> getAvailableZones() {
        return availableZones;
    }

    public void setAvailableZones(List<String> availableZones) {
        this.availableZones = availableZones;
    }

    public NodeProvisionOptions withFlavors(List<String> flavors) {
        this.flavors = flavors;
        return this;
    }

    public NodeProvisionOptions addFlavorsItem(String flavorsItem) {
        if (this.flavors == null) {
            this.flavors = new ArrayList<>();
        }
        this.flavors.add(flavorsItem);
        return this;
    }

    public NodeProvisionOptions withFlavors(Consumer<List<String>> flavorsSetter) {
        if (this.flavors == null) {
            this.flavors = new ArrayList<>();
        }
        flavorsSetter.accept(this.flavors);
        return this;
    }

    /**
     * **参数解释**： 待创建节点可用的规格列表，弹性伸缩（AS）服务将从该列表中为每个实例选择合适的规格。 **约束限制**： - 数量为1~10。 - 不支持按需计费规格和竞价计费规格混用 - 不支持x86和ARM规格混用 - 不支持裸金属服务器 BMS 规格  **取值范围**： 不涉及 **默认取值**： 不涉及
     * @return flavors
     */
    public List<String> getFlavors() {
        return flavors;
    }

    public void setFlavors(List<String> flavors) {
        this.flavors = flavors;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NodeProvisionOptions that = (NodeProvisionOptions) obj;
        return Objects.equals(this.allocationStrategy, that.allocationStrategy)
            && Objects.equals(this.availableZones, that.availableZones) && Objects.equals(this.flavors, that.flavors);
    }

    @Override
    public int hashCode() {
        return Objects.hash(allocationStrategy, availableZones, flavors);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class NodeProvisionOptions {\n");
        sb.append("    allocationStrategy: ").append(toIndentedString(allocationStrategy)).append("\n");
        sb.append("    availableZones: ").append(toIndentedString(availableZones)).append("\n");
        sb.append("    flavors: ").append(toIndentedString(flavors)).append("\n");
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
