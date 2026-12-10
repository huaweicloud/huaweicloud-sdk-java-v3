package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import com.huaweicloud.sdk.core.SdkResponse;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Response Object
 */
public class ShowHypernodeTypeResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "id")

    private String id;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "family")

    private String family;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "arch")

    private ArchEnum arch;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "generation")

    private GenerationEnum generation;

    /**
     * **参数解释**: 超节点规格形态，用于区分PC16和A5-1D-POD。 **取值范围**:  - superpod: A5-1D-POD形态 - basepod: PC16形态 
     */
    public static final class HypernodeFormEnum {

        /**
         * Enum SUPERPOD for value: "superpod"
         */
        public static final HypernodeFormEnum SUPERPOD = new HypernodeFormEnum("superpod");

        /**
         * Enum BASEPOD for value: "basepod"
         */
        public static final HypernodeFormEnum BASEPOD = new HypernodeFormEnum("basepod");

        private static final Map<String, HypernodeFormEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, HypernodeFormEnum> createStaticFields() {
            Map<String, HypernodeFormEnum> map = new HashMap<>();
            map.put("superpod", SUPERPOD);
            map.put("basepod", BASEPOD);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        HypernodeFormEnum(String value) {
            this.value = value;
        }

        @JsonValue
        public String getValue() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        @JsonCreator
        public static HypernodeFormEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new HypernodeFormEnum(value));
        }

        public static HypernodeFormEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof HypernodeFormEnum) {
                return this.value.equals(((HypernodeFormEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hypernode_form")

    private HypernodeFormEnum hypernodeForm;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "product_info")

    private ProductInfo productInfo;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "node_info")

    private NodeInfo nodeInfo;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "npu_info")

    private NpuInfo npuInfo;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "network_info")

    private NetworkInfo networkInfo;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "volume_info")

    private VolumeInfo volumeInfo;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "status")

    private HypernodeTypeStatusEnum status;

    public ShowHypernodeTypeResponse withId(String id) {
        this.id = id;
        return this;
    }

    /**
     * **参数解释**: 超节点规格标识，用于唯一标识一个超节点规格。创建超节点时需指定此标识来选择对应的规格。 **取值范围**: 长度1-64，只能由英文字母、数字及\"_\"、\"-\"、\".\"组成。 
     * @return id
     */
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public ShowHypernodeTypeResponse withFamily(String family) {
        this.family = family;
        return this;
    }

    /**
     * **参数解释**: 规格族名称，用于标识超节点所属的规格族。同一规格族下的超节点具有相似的硬件配置特征。 **取值范围**: 长度1-64，只能由英文字母、数字及\"_\"、\"-\"、\".\"组成。 
     * @return family
     */
    public String getFamily() {
        return family;
    }

    public void setFamily(String family) {
        this.family = family;
    }

    public ShowHypernodeTypeResponse withArch(ArchEnum arch) {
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

    public ShowHypernodeTypeResponse withGeneration(GenerationEnum generation) {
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

    public ShowHypernodeTypeResponse withHypernodeForm(HypernodeFormEnum hypernodeForm) {
        this.hypernodeForm = hypernodeForm;
        return this;
    }

    /**
     * **参数解释**: 超节点规格形态，用于区分PC16和A5-1D-POD。 **取值范围**:  - superpod: A5-1D-POD形态 - basepod: PC16形态 
     * @return hypernodeForm
     */
    public HypernodeFormEnum getHypernodeForm() {
        return hypernodeForm;
    }

    public void setHypernodeForm(HypernodeFormEnum hypernodeForm) {
        this.hypernodeForm = hypernodeForm;
    }

    public ShowHypernodeTypeResponse withProductInfo(ProductInfo productInfo) {
        this.productInfo = productInfo;
        return this;
    }

    public ShowHypernodeTypeResponse withProductInfo(Consumer<ProductInfo> productInfoSetter) {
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

    public ShowHypernodeTypeResponse withNodeInfo(NodeInfo nodeInfo) {
        this.nodeInfo = nodeInfo;
        return this;
    }

    public ShowHypernodeTypeResponse withNodeInfo(Consumer<NodeInfo> nodeInfoSetter) {
        if (this.nodeInfo == null) {
            this.nodeInfo = new NodeInfo();
            nodeInfoSetter.accept(this.nodeInfo);
        }

        return this;
    }

    /**
     * Get nodeInfo
     * @return nodeInfo
     */
    public NodeInfo getNodeInfo() {
        return nodeInfo;
    }

    public void setNodeInfo(NodeInfo nodeInfo) {
        this.nodeInfo = nodeInfo;
    }

    public ShowHypernodeTypeResponse withNpuInfo(NpuInfo npuInfo) {
        this.npuInfo = npuInfo;
        return this;
    }

    public ShowHypernodeTypeResponse withNpuInfo(Consumer<NpuInfo> npuInfoSetter) {
        if (this.npuInfo == null) {
            this.npuInfo = new NpuInfo();
            npuInfoSetter.accept(this.npuInfo);
        }

        return this;
    }

    /**
     * Get npuInfo
     * @return npuInfo
     */
    public NpuInfo getNpuInfo() {
        return npuInfo;
    }

    public void setNpuInfo(NpuInfo npuInfo) {
        this.npuInfo = npuInfo;
    }

    public ShowHypernodeTypeResponse withNetworkInfo(NetworkInfo networkInfo) {
        this.networkInfo = networkInfo;
        return this;
    }

    public ShowHypernodeTypeResponse withNetworkInfo(Consumer<NetworkInfo> networkInfoSetter) {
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

    public ShowHypernodeTypeResponse withVolumeInfo(VolumeInfo volumeInfo) {
        this.volumeInfo = volumeInfo;
        return this;
    }

    public ShowHypernodeTypeResponse withVolumeInfo(Consumer<VolumeInfo> volumeInfoSetter) {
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

    public ShowHypernodeTypeResponse withStatus(HypernodeTypeStatusEnum status) {
        this.status = status;
        return this;
    }

    /**
     * Get status
     * @return status
     */
    public HypernodeTypeStatusEnum getStatus() {
        return status;
    }

    public void setStatus(HypernodeTypeStatusEnum status) {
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
        ShowHypernodeTypeResponse that = (ShowHypernodeTypeResponse) obj;
        return Objects.equals(this.id, that.id) && Objects.equals(this.family, that.family)
            && Objects.equals(this.arch, that.arch) && Objects.equals(this.generation, that.generation)
            && Objects.equals(this.hypernodeForm, that.hypernodeForm)
            && Objects.equals(this.productInfo, that.productInfo) && Objects.equals(this.nodeInfo, that.nodeInfo)
            && Objects.equals(this.npuInfo, that.npuInfo) && Objects.equals(this.networkInfo, that.networkInfo)
            && Objects.equals(this.volumeInfo, that.volumeInfo) && Objects.equals(this.status, that.status);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id,
            family,
            arch,
            generation,
            hypernodeForm,
            productInfo,
            nodeInfo,
            npuInfo,
            networkInfo,
            volumeInfo,
            status);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ShowHypernodeTypeResponse {\n");
        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    family: ").append(toIndentedString(family)).append("\n");
        sb.append("    arch: ").append(toIndentedString(arch)).append("\n");
        sb.append("    generation: ").append(toIndentedString(generation)).append("\n");
        sb.append("    hypernodeForm: ").append(toIndentedString(hypernodeForm)).append("\n");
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
