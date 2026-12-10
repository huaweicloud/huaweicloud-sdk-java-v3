package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 超节点组容量评估记录
 */
public class HyperGroupCapacityEvaluation {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "availability_zone_id")

    private String availabilityZoneId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hypernode_type")

    private String hypernodeType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hyper_group_id")

    private String hyperGroupId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cluster_id")

    private String clusterId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "is_available")

    private Boolean isAvailable;

    public HyperGroupCapacityEvaluation withAvailabilityZoneId(String availabilityZoneId) {
        this.availabilityZoneId = availabilityZoneId;
        return this;
    }

    /**
     * **参数解释**: 可用区ID。 **取值范围**: 长度1-64，只能由英文字母、数字及\"_\"、\"-\"、\".\"组成。 
     * @return availabilityZoneId
     */
    public String getAvailabilityZoneId() {
        return availabilityZoneId;
    }

    public void setAvailabilityZoneId(String availabilityZoneId) {
        this.availabilityZoneId = availabilityZoneId;
    }

    public HyperGroupCapacityEvaluation withHypernodeType(String hypernodeType) {
        this.hypernodeType = hypernodeType;
        return this;
    }

    /**
     * **参数解释**: 超节点规格。可从查询超节点类型列表接口获取。 **取值范围**: 长度1-64，只能由英文字母、数字及\"_\"、\"-\"、\".\"组成。 
     * @return hypernodeType
     */
    public String getHypernodeType() {
        return hypernodeType;
    }

    public void setHypernodeType(String hypernodeType) {
        this.hypernodeType = hypernodeType;
    }

    public HyperGroupCapacityEvaluation withHyperGroupId(String hyperGroupId) {
        this.hyperGroupId = hyperGroupId;
        return this;
    }

    /**
     * **参数解释**: 超节点组ID。可从查询超节点组列表接口获取。 **取值范围**: UUID格式，[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}。 
     * @return hyperGroupId
     */
    public String getHyperGroupId() {
        return hyperGroupId;
    }

    public void setHyperGroupId(String hyperGroupId) {
        this.hyperGroupId = hyperGroupId;
    }

    public HyperGroupCapacityEvaluation withClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    /**
     * **参数解释**: 集群ID。可从查询集群列表接口获取。 **取值范围**: UUID格式，[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}。 
     * @return clusterId
     */
    public String getClusterId() {
        return clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
    }

    public HyperGroupCapacityEvaluation withIsAvailable(Boolean isAvailable) {
        this.isAvailable = isAvailable;
        return this;
    }

    /**
     * **参数解释**: 是否可购买。 **取值范围**:  - true：可购买。 - false：已售罄。 
     * @return isAvailable
     */
    public Boolean getIsAvailable() {
        return isAvailable;
    }

    public void setIsAvailable(Boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        HyperGroupCapacityEvaluation that = (HyperGroupCapacityEvaluation) obj;
        return Objects.equals(this.availabilityZoneId, that.availabilityZoneId)
            && Objects.equals(this.hypernodeType, that.hypernodeType)
            && Objects.equals(this.hyperGroupId, that.hyperGroupId) && Objects.equals(this.clusterId, that.clusterId)
            && Objects.equals(this.isAvailable, that.isAvailable);
    }

    @Override
    public int hashCode() {
        return Objects.hash(availabilityZoneId, hypernodeType, hyperGroupId, clusterId, isAvailable);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class HyperGroupCapacityEvaluation {\n");
        sb.append("    availabilityZoneId: ").append(toIndentedString(availabilityZoneId)).append("\n");
        sb.append("    hypernodeType: ").append(toIndentedString(hypernodeType)).append("\n");
        sb.append("    hyperGroupId: ").append(toIndentedString(hyperGroupId)).append("\n");
        sb.append("    clusterId: ").append(toIndentedString(clusterId)).append("\n");
        sb.append("    isAvailable: ").append(toIndentedString(isAvailable)).append("\n");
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
