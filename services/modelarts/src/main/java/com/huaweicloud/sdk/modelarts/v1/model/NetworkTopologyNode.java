package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 资源池网络拓扑节点信息。
 */
public class NetworkTopologyNode {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "type")

    private String type;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "count")

    private Integer count;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "availableCount")

    private Integer availableCount;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "resourceflavor")

    private String resourceflavor;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "labelkey")

    private String labelkey;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "labelvalue")

    private String labelvalue;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "subs")

    private List<NetworkTopologyNode> subs = null;

    public NetworkTopologyNode withType(String type) {
        this.type = type;
        return this;
    }

    /**
     * 拓扑层级类型,可扩展。当前取值如下： - roce：参数面网络 - superpod：超平面网络 - rack：机柜（仅A5机型存在）
     * @return type
     */
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public NetworkTopologyNode withCount(Integer count) {
        this.count = count;
        return this;
    }

    /**
     * 该层级下所有节点总数。
     * minimum: 0
     * maximum: 3000
     * @return count
     */
    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public NetworkTopologyNode withAvailableCount(Integer availableCount) {
        this.availableCount = availableCount;
        return this;
    }

    /**
     * 该层级下可用节点数（状态为Available且非HA冗余的节点）。
     * minimum: 0
     * maximum: 3000
     * @return availableCount
     */
    public Integer getAvailableCount() {
        return availableCount;
    }

    public void setAvailableCount(Integer availableCount) {
        this.availableCount = availableCount;
    }

    public NetworkTopologyNode withResourceflavor(String resourceflavor) {
        this.resourceflavor = resourceflavor;
        return this;
    }

    /**
     * 资源规格名称。
     * @return resourceflavor
     */
    public String getResourceflavor() {
        return resourceflavor;
    }

    public void setResourceflavor(String resourceflavor) {
        this.resourceflavor = resourceflavor;
    }

    public NetworkTopologyNode withLabelkey(String labelkey) {
        this.labelkey = labelkey;
        return this;
    }

    /**
     * 对应的节点标签键。
     * @return labelkey
     */
    public String getLabelkey() {
        return labelkey;
    }

    public void setLabelkey(String labelkey) {
        this.labelkey = labelkey;
    }

    public NetworkTopologyNode withLabelvalue(String labelvalue) {
        this.labelvalue = labelvalue;
        return this;
    }

    /**
     * 对应的节点标签值。
     * @return labelvalue
     */
    public String getLabelvalue() {
        return labelvalue;
    }

    public void setLabelvalue(String labelvalue) {
        this.labelvalue = labelvalue;
    }

    public NetworkTopologyNode withSubs(List<NetworkTopologyNode> subs) {
        this.subs = subs;
        return this;
    }

    public NetworkTopologyNode addSubsItem(NetworkTopologyNode subsItem) {
        if (this.subs == null) {
            this.subs = new ArrayList<>();
        }
        this.subs.add(subsItem);
        return this;
    }

    public NetworkTopologyNode withSubs(Consumer<List<NetworkTopologyNode>> subsSetter) {
        if (this.subs == null) {
            this.subs = new ArrayList<>();
        }
        subsSetter.accept(this.subs);
        return this;
    }

    /**
     * 子拓扑节点列表。
     * @return subs
     */
    public List<NetworkTopologyNode> getSubs() {
        return subs;
    }

    public void setSubs(List<NetworkTopologyNode> subs) {
        this.subs = subs;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NetworkTopologyNode that = (NetworkTopologyNode) obj;
        return Objects.equals(this.type, that.type) && Objects.equals(this.count, that.count)
            && Objects.equals(this.availableCount, that.availableCount)
            && Objects.equals(this.resourceflavor, that.resourceflavor) && Objects.equals(this.labelkey, that.labelkey)
            && Objects.equals(this.labelvalue, that.labelvalue) && Objects.equals(this.subs, that.subs);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, count, availableCount, resourceflavor, labelkey, labelvalue, subs);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class NetworkTopologyNode {\n");
        sb.append("    type: ").append(toIndentedString(type)).append("\n");
        sb.append("    count: ").append(toIndentedString(count)).append("\n");
        sb.append("    availableCount: ").append(toIndentedString(availableCount)).append("\n");
        sb.append("    resourceflavor: ").append(toIndentedString(resourceflavor)).append("\n");
        sb.append("    labelkey: ").append(toIndentedString(labelkey)).append("\n");
        sb.append("    labelvalue: ").append(toIndentedString(labelvalue)).append("\n");
        sb.append("    subs: ").append(toIndentedString(subs)).append("\n");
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
