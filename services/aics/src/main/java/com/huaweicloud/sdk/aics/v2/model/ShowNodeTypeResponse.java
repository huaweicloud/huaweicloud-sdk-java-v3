package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.huaweicloud.sdk.core.SdkResponse;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * Response Object
 */
public class ShowNodeTypeResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "id")

    private String id;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "arch")

    private ArchEnum arch;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "generation")

    private GenerationEnum generation;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "product_info")

    private ProductInfo productInfo;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "node_info")

    private NodeTypeNodeInfo nodeInfo;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "npu_info")

    private NodeTypeNpuInfo npuInfo;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "network_info")

    private NetworkInfo networkInfo;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "volume_info")

    private VolumeInfo volumeInfo;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "status")

    private NodeTypeStatusEnum status;

    public ShowNodeTypeResponse withId(String id) {
        this.id = id;
        return this;
    }

    /**
     * **参数解释**: 节点规格标识，用于唯一标识一个节点规格。创建节点时需指定此标识来选择对应的规格。 **取值范围**: 长度1-64，只能由英文字母、数字及\"_\"、\"-\"、\".\"组成。 
     * @return id
     */
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public ShowNodeTypeResponse withArch(ArchEnum arch) {
        this.arch = arch;
        return this;
    }

    /**
     * Get arch
     * @return arch
     */
    public ArchEnum getArch() {
        return arch;
    }

    public void setArch(ArchEnum arch) {
        this.arch = arch;
    }

    public ShowNodeTypeResponse withGeneration(GenerationEnum generation) {
        this.generation = generation;
        return this;
    }

    /**
     * Get generation
     * @return generation
     */
    public GenerationEnum getGeneration() {
        return generation;
    }

    public void setGeneration(GenerationEnum generation) {
        this.generation = generation;
    }

    public ShowNodeTypeResponse withProductInfo(ProductInfo productInfo) {
        this.productInfo = productInfo;
        return this;
    }

    public ShowNodeTypeResponse withProductInfo(Consumer<ProductInfo> productInfoSetter) {
        if (this.productInfo == null) {
            this.productInfo = new ProductInfo();
            productInfoSetter.accept(this.productInfo);
        }

        return this;
    }

    /**
     * Get productInfo
     * @return productInfo
     */
    public ProductInfo getProductInfo() {
        return productInfo;
    }

    public void setProductInfo(ProductInfo productInfo) {
        this.productInfo = productInfo;
    }

    public ShowNodeTypeResponse withNodeInfo(NodeTypeNodeInfo nodeInfo) {
        this.nodeInfo = nodeInfo;
        return this;
    }

    public ShowNodeTypeResponse withNodeInfo(Consumer<NodeTypeNodeInfo> nodeInfoSetter) {
        if (this.nodeInfo == null) {
            this.nodeInfo = new NodeTypeNodeInfo();
            nodeInfoSetter.accept(this.nodeInfo);
        }

        return this;
    }

    /**
     * Get nodeInfo
     * @return nodeInfo
     */
    public NodeTypeNodeInfo getNodeInfo() {
        return nodeInfo;
    }

    public void setNodeInfo(NodeTypeNodeInfo nodeInfo) {
        this.nodeInfo = nodeInfo;
    }

    public ShowNodeTypeResponse withNpuInfo(NodeTypeNpuInfo npuInfo) {
        this.npuInfo = npuInfo;
        return this;
    }

    public ShowNodeTypeResponse withNpuInfo(Consumer<NodeTypeNpuInfo> npuInfoSetter) {
        if (this.npuInfo == null) {
            this.npuInfo = new NodeTypeNpuInfo();
            npuInfoSetter.accept(this.npuInfo);
        }

        return this;
    }

    /**
     * Get npuInfo
     * @return npuInfo
     */
    public NodeTypeNpuInfo getNpuInfo() {
        return npuInfo;
    }

    public void setNpuInfo(NodeTypeNpuInfo npuInfo) {
        this.npuInfo = npuInfo;
    }

    public ShowNodeTypeResponse withNetworkInfo(NetworkInfo networkInfo) {
        this.networkInfo = networkInfo;
        return this;
    }

    public ShowNodeTypeResponse withNetworkInfo(Consumer<NetworkInfo> networkInfoSetter) {
        if (this.networkInfo == null) {
            this.networkInfo = new NetworkInfo();
            networkInfoSetter.accept(this.networkInfo);
        }

        return this;
    }

    /**
     * Get networkInfo
     * @return networkInfo
     */
    public NetworkInfo getNetworkInfo() {
        return networkInfo;
    }

    public void setNetworkInfo(NetworkInfo networkInfo) {
        this.networkInfo = networkInfo;
    }

    public ShowNodeTypeResponse withVolumeInfo(VolumeInfo volumeInfo) {
        this.volumeInfo = volumeInfo;
        return this;
    }

    public ShowNodeTypeResponse withVolumeInfo(Consumer<VolumeInfo> volumeInfoSetter) {
        if (this.volumeInfo == null) {
            this.volumeInfo = new VolumeInfo();
            volumeInfoSetter.accept(this.volumeInfo);
        }

        return this;
    }

    /**
     * Get volumeInfo
     * @return volumeInfo
     */
    public VolumeInfo getVolumeInfo() {
        return volumeInfo;
    }

    public void setVolumeInfo(VolumeInfo volumeInfo) {
        this.volumeInfo = volumeInfo;
    }

    public ShowNodeTypeResponse withStatus(NodeTypeStatusEnum status) {
        this.status = status;
        return this;
    }

    /**
     * Get status
     * @return status
     */
    public NodeTypeStatusEnum getStatus() {
        return status;
    }

    public void setStatus(NodeTypeStatusEnum status) {
        this.status = status;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ShowNodeTypeResponse that = (ShowNodeTypeResponse) obj;
        return Objects.equals(this.id, that.id) && Objects.equals(this.arch, that.arch)
            && Objects.equals(this.generation, that.generation) && Objects.equals(this.productInfo, that.productInfo)
            && Objects.equals(this.nodeInfo, that.nodeInfo) && Objects.equals(this.npuInfo, that.npuInfo)
            && Objects.equals(this.networkInfo, that.networkInfo) && Objects.equals(this.volumeInfo, that.volumeInfo)
            && Objects.equals(this.status, that.status);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, arch, generation, productInfo, nodeInfo, npuInfo, networkInfo, volumeInfo, status);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ShowNodeTypeResponse {\n");
        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    arch: ").append(toIndentedString(arch)).append("\n");
        sb.append("    generation: ").append(toIndentedString(generation)).append("\n");
        sb.append("    productInfo: ").append(toIndentedString(productInfo)).append("\n");
        sb.append("    nodeInfo: ").append(toIndentedString(nodeInfo)).append("\n");
        sb.append("    npuInfo: ").append(toIndentedString(npuInfo)).append("\n");
        sb.append("    networkInfo: ").append(toIndentedString(networkInfo)).append("\n");
        sb.append("    volumeInfo: ").append(toIndentedString(volumeInfo)).append("\n");
        sb.append("    status: ").append(toIndentedString(status)).append("\n");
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
