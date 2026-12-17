package com.huaweicloud.sdk.cloudtable.v3.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 某一个引擎版本下的规格与特性信息。
 */
public class DatastoreFlavors {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "datastore")

    private ClusterDatastore datastore;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "supported_features")

    private List<FeatureSpec> supportedFeatures = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "flavor_groups")

    private List<InstanceTypeFlavorGroup> flavorGroups = null;

    public DatastoreFlavors withDatastore(ClusterDatastore datastore) {
        this.datastore = datastore;
        return this;
    }

    public DatastoreFlavors withDatastore(Consumer<ClusterDatastore> datastoreSetter) {
        if (this.datastore == null) {
            this.datastore = new ClusterDatastore();
            datastoreSetter.accept(this.datastore);
        }

        return this;
    }

    /**
     * Get datastore
     * @return datastore
     */
    public ClusterDatastore getDatastore() {
        return datastore;
    }

    public void setDatastore(ClusterDatastore datastore) {
        this.datastore = datastore;
    }

    public DatastoreFlavors withSupportedFeatures(List<FeatureSpec> supportedFeatures) {
        this.supportedFeatures = supportedFeatures;
        return this;
    }

    public DatastoreFlavors addSupportedFeaturesItem(FeatureSpec supportedFeaturesItem) {
        if (this.supportedFeatures == null) {
            this.supportedFeatures = new ArrayList<>();
        }
        this.supportedFeatures.add(supportedFeaturesItem);
        return this;
    }

    public DatastoreFlavors withSupportedFeatures(Consumer<List<FeatureSpec>> supportedFeaturesSetter) {
        if (this.supportedFeatures == null) {
            this.supportedFeatures = new ArrayList<>();
        }
        supportedFeaturesSetter.accept(this.supportedFeatures);
        return this;
    }

    /**
     * **参数解释**：该引擎版本支持的 feature_map 键及其取值规则。 **约束限制**：不涉及。 **取值范围**：数组元素个数 0-64。 **默认取值**：不涉及，无特性配置时返回空数组。
     * @return supportedFeatures
     */
    public List<FeatureSpec> getSupportedFeatures() {
        return supportedFeatures;
    }

    public void setSupportedFeatures(List<FeatureSpec> supportedFeatures) {
        this.supportedFeatures = supportedFeatures;
    }

    public DatastoreFlavors withFlavorGroups(List<InstanceTypeFlavorGroup> flavorGroups) {
        this.flavorGroups = flavorGroups;
        return this;
    }

    public DatastoreFlavors addFlavorGroupsItem(InstanceTypeFlavorGroup flavorGroupsItem) {
        if (this.flavorGroups == null) {
            this.flavorGroups = new ArrayList<>();
        }
        this.flavorGroups.add(flavorGroupsItem);
        return this;
    }

    public DatastoreFlavors withFlavorGroups(Consumer<List<InstanceTypeFlavorGroup>> flavorGroupsSetter) {
        if (this.flavorGroups == null) {
            this.flavorGroups = new ArrayList<>();
        }
        flavorGroupsSetter.accept(this.flavorGroups);
        return this;
    }

    /**
     * **参数解释**：按节点类型分组的规格列表。 **约束限制**：不涉及。 **取值范围**：数组元素个数 0-16。 **默认取值**：不涉及，无匹配规格时返回空数组。
     * @return flavorGroups
     */
    public List<InstanceTypeFlavorGroup> getFlavorGroups() {
        return flavorGroups;
    }

    public void setFlavorGroups(List<InstanceTypeFlavorGroup> flavorGroups) {
        this.flavorGroups = flavorGroups;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DatastoreFlavors that = (DatastoreFlavors) obj;
        return Objects.equals(this.datastore, that.datastore)
            && Objects.equals(this.supportedFeatures, that.supportedFeatures)
            && Objects.equals(this.flavorGroups, that.flavorGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(datastore, supportedFeatures, flavorGroups);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class DatastoreFlavors {\n");
        sb.append("    datastore: ").append(toIndentedString(datastore)).append("\n");
        sb.append("    supportedFeatures: ").append(toIndentedString(supportedFeatures)).append("\n");
        sb.append("    flavorGroups: ").append(toIndentedString(flavorGroups)).append("\n");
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
