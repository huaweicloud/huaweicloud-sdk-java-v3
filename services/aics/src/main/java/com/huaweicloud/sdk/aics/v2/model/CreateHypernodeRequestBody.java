package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * CreateHypernodeRequestBody
 */
public class CreateHypernodeRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "count")

    private Integer count;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hypernode_type")

    private String hypernodeType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "image_id")

    private String imageId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "keypair_name")

    private String keypairName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "admin_password")

    private String adminPassword;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "name")

    private String name;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "node_name_prefix")

    private String nodeNamePrefix;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cluster_id")

    private String clusterId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hyper_group_id")

    private String hyperGroupId;

    /**
     * **参数解释**: 批量创建超节点时组的创建策略。 **约束限制**: 与hyper_group_id互斥，不能同时指定。若hyper_group_id和本参数均未指定，则默认使用HYPERNODES_IN_ONE_GROUP。 **取值范围**:  - HYPERNODES_IN_ONE_GROUP: 所有超节点创建在同一个组中。 - ONE_GROUP_PER_HYPERNODE: 每个超节点单独创建一个独立的组。  **默认取值**: HYPERNODES_IN_ONE_GROUP。 
     */
    public static final class HyperGroupCreateStrategyEnum {

        /**
         * Enum HYPERNODES_IN_ONE_GROUP for value: "HYPERNODES_IN_ONE_GROUP"
         */
        public static final HyperGroupCreateStrategyEnum HYPERNODES_IN_ONE_GROUP =
            new HyperGroupCreateStrategyEnum("HYPERNODES_IN_ONE_GROUP");

        /**
         * Enum ONE_GROUP_PER_HYPERNODE for value: "ONE_GROUP_PER_HYPERNODE"
         */
        public static final HyperGroupCreateStrategyEnum ONE_GROUP_PER_HYPERNODE =
            new HyperGroupCreateStrategyEnum("ONE_GROUP_PER_HYPERNODE");

        private static final Map<String, HyperGroupCreateStrategyEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, HyperGroupCreateStrategyEnum> createStaticFields() {
            Map<String, HyperGroupCreateStrategyEnum> map = new HashMap<>();
            map.put("HYPERNODES_IN_ONE_GROUP", HYPERNODES_IN_ONE_GROUP);
            map.put("ONE_GROUP_PER_HYPERNODE", ONE_GROUP_PER_HYPERNODE);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        HyperGroupCreateStrategyEnum(String value) {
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
        public static HyperGroupCreateStrategyEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElse(new HyperGroupCreateStrategyEnum(value));
        }

        public static HyperGroupCreateStrategyEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof HyperGroupCreateStrategyEnum) {
                return this.value.equals(((HyperGroupCreateStrategyEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hyper_group_create_strategy")

    private HyperGroupCreateStrategyEnum hyperGroupCreateStrategy;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "network_interfaces")

    private List<HypernodeNetworkInterface> networkInterfaces = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "root_volume")

    private HypernodeRootVolume rootVolume;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "data_volume")

    private List<HypernodeDataVolume> dataVolume = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "market_options")

    private HypernodeMarketOptions marketOptions;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "user_data")

    private String userData;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags")

    private List<TagKv> tags = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "sync_tags_to_nodes")

    private Boolean syncTagsToNodes;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "metadata")

    private List<Metadata> metadata = null;

    public CreateHypernodeRequestBody withCount(Integer count) {
        this.count = count;
        return this;
    }

    /**
     * **参数解释**: 批量创建超节点的数量。 **约束限制**: 最多10台。 **取值范围**: 1~10。 **默认取值**: 1。 
     * minimum: 1
     * maximum: 10
     * @return count
     */
    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public CreateHypernodeRequestBody withHypernodeType(String hypernodeType) {
        this.hypernodeType = hypernodeType;
        return this;
    }

    /**
     * **参数解释**: 超节点规格。 **约束限制**: 需要该产品规格保证可售卖。 **取值范围**: 长度1-64，只能由英文字母、数字及\"_\"、\"-\"、\".\"组成。可通过查询超节点规格列表获取。 **默认取值**: 不涉及。 
     * @return hypernodeType
     */
    public String getHypernodeType() {
        return hypernodeType;
    }

    public void setHypernodeType(String hypernodeType) {
        this.hypernodeType = hypernodeType;
    }

    public CreateHypernodeRequestBody withImageId(String imageId) {
        this.imageId = imageId;
        return this;
    }

    /**
     * **参数解释**: 超节点镜像ID。 **约束限制**: 不涉及。 **取值范围**: UUID格式，可通过镜像服务控制台获取。 **默认取值**: 不涉及。 
     * @return imageId
     */
    public String getImageId() {
        return imageId;
    }

    public void setImageId(String imageId) {
        this.imageId = imageId;
    }

    public CreateHypernodeRequestBody withKeypairName(String keypairName) {
        this.keypairName = keypairName;
        return this;
    }

    /**
     * **参数解释**: 超节点登录密钥对名称。 **约束限制**: 与admin_password互斥，不能同时设置；如需使用私有镜像的默认密码，则两者都不设置。 **取值范围**: 长度1-64，只能由英文字母、数字及\"_\"、\"-\"、\".\"组成。可通过密钥对管理控制台获取。 **默认取值**: 不涉及。 
     * @return keypairName
     */
    public String getKeypairName() {
        return keypairName;
    }

    public void setKeypairName(String keypairName) {
        this.keypairName = keypairName;
    }

    public CreateHypernodeRequestBody withAdminPassword(String adminPassword) {
        this.adminPassword = adminPassword;
        return this;
    }

    /**
     * **参数解释**: 超节点登录密码。 **约束限制**: 与keypair_name互斥，不能同时设置；如需使用私有镜像的默认密码，则两者都不设置。 admin_password存在时，不能设置user_data。 密码复杂度要求：8-26位，至少包含大写字母、小写字母、数字和特殊字符中的三种。 不能包含用户名或倒序的用户名（root）。 **取值范围**: 长度为8-26。 **默认取值**: 不涉及。 
     * @return adminPassword
     */
    public String getAdminPassword() {
        return adminPassword;
    }

    public void setAdminPassword(String adminPassword) {
        this.adminPassword = adminPassword;
    }

    public CreateHypernodeRequestBody withName(String name) {
        this.name = name;
        return this;
    }

    /**
     * **参数解释**: 超节点名称。批量创建时，后缀自增，形式：name-01，name-02。 **约束限制**: 不涉及。 **取值范围**: 长度1-64，只能由英文字母、数字及\"_\"、\"-\"、\".\"组成。 **默认取值**: 不涉及。 
     * @return name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CreateHypernodeRequestBody withNodeNamePrefix(String nodeNamePrefix) {
        this.nodeNamePrefix = nodeNamePrefix;
        return this;
    }

    /**
     * **参数解释**: 节点名称前缀。 **约束限制**: 不涉及。 **取值范围**: 只能由英文字母、数字、下划线、点组成，且长度不超过56。 **默认取值**: 不涉及。 
     * @return nodeNamePrefix
     */
    public String getNodeNamePrefix() {
        return nodeNamePrefix;
    }

    public void setNodeNamePrefix(String nodeNamePrefix) {
        this.nodeNamePrefix = nodeNamePrefix;
    }

    public CreateHypernodeRequestBody withClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    /**
     * **参数解释**: 集群唯一标识UUID。 **约束限制**: cluster_id与hyper_group_id二选一，必须填写其中一个。若两个都填写，则校验hyper_group_id是否属于该cluster_id。 **取值范围**: UUID格式。可通过查询集群列表接口获取，或从集群管理控制台获取。 **默认取值**: 不涉及。 
     * @return clusterId
     */
    public String getClusterId() {
        return clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
    }

    public CreateHypernodeRequestBody withHyperGroupId(String hyperGroupId) {
        this.hyperGroupId = hyperGroupId;
        return this;
    }

    /**
     * **参数解释**: 超节点组唯一标识UUID。 **约束限制**: cluster_id与hyper_group_id二选一，必须填写其中一个。若两个都填写，则校验hyper_group_id是否属于该cluster_id。 **取值范围**: UUID格式。可通过查询超节点组列表接口获取。 **默认取值**: 不涉及。 
     * @return hyperGroupId
     */
    public String getHyperGroupId() {
        return hyperGroupId;
    }

    public void setHyperGroupId(String hyperGroupId) {
        this.hyperGroupId = hyperGroupId;
    }

    public CreateHypernodeRequestBody withHyperGroupCreateStrategy(
        HyperGroupCreateStrategyEnum hyperGroupCreateStrategy) {
        this.hyperGroupCreateStrategy = hyperGroupCreateStrategy;
        return this;
    }

    /**
     * **参数解释**: 批量创建超节点时组的创建策略。 **约束限制**: 与hyper_group_id互斥，不能同时指定。若hyper_group_id和本参数均未指定，则默认使用HYPERNODES_IN_ONE_GROUP。 **取值范围**:  - HYPERNODES_IN_ONE_GROUP: 所有超节点创建在同一个组中。 - ONE_GROUP_PER_HYPERNODE: 每个超节点单独创建一个独立的组。  **默认取值**: HYPERNODES_IN_ONE_GROUP。 
     * @return hyperGroupCreateStrategy
     */
    public HyperGroupCreateStrategyEnum getHyperGroupCreateStrategy() {
        return hyperGroupCreateStrategy;
    }

    public void setHyperGroupCreateStrategy(HyperGroupCreateStrategyEnum hyperGroupCreateStrategy) {
        this.hyperGroupCreateStrategy = hyperGroupCreateStrategy;
    }

    public CreateHypernodeRequestBody withNetworkInterfaces(List<HypernodeNetworkInterface> networkInterfaces) {
        this.networkInterfaces = networkInterfaces;
        return this;
    }

    public CreateHypernodeRequestBody addNetworkInterfacesItem(HypernodeNetworkInterface networkInterfacesItem) {
        if (this.networkInterfaces == null) {
            this.networkInterfaces = new ArrayList<>();
        }
        this.networkInterfaces.add(networkInterfacesItem);
        return this;
    }

    public CreateHypernodeRequestBody withNetworkInterfaces(
        Consumer<List<HypernodeNetworkInterface>> networkInterfacesSetter) {
        if (this.networkInterfaces == null) {
            this.networkInterfaces = new ArrayList<>();
        }
        networkInterfacesSetter.accept(this.networkInterfaces);
        return this;
    }

    /**
     * **参数解释**: 子网网卡信息，主网卡为数组索引为0的子网。 **约束限制**: 创建时网卡数量上限为3个，后续可以按需添加网卡，直到产品规格的最大网卡数量上限。 **取值范围**: 网卡数量为1-3。 **默认取值**: 不涉及。 
     * @return networkInterfaces
     */
    public List<HypernodeNetworkInterface> getNetworkInterfaces() {
        return networkInterfaces;
    }

    public void setNetworkInterfaces(List<HypernodeNetworkInterface> networkInterfaces) {
        this.networkInterfaces = networkInterfaces;
    }

    public CreateHypernodeRequestBody withRootVolume(HypernodeRootVolume rootVolume) {
        this.rootVolume = rootVolume;
        return this;
    }

    public CreateHypernodeRequestBody withRootVolume(Consumer<HypernodeRootVolume> rootVolumeSetter) {
        if (this.rootVolume == null) {
            this.rootVolume = new HypernodeRootVolume();
            rootVolumeSetter.accept(this.rootVolume);
        }

        return this;
    }

    /**
     * Get rootVolume
     * @return rootVolume
     */
    public HypernodeRootVolume getRootVolume() {
        return rootVolume;
    }

    public void setRootVolume(HypernodeRootVolume rootVolume) {
        this.rootVolume = rootVolume;
    }

    public CreateHypernodeRequestBody withDataVolume(List<HypernodeDataVolume> dataVolume) {
        this.dataVolume = dataVolume;
        return this;
    }

    public CreateHypernodeRequestBody addDataVolumeItem(HypernodeDataVolume dataVolumeItem) {
        if (this.dataVolume == null) {
            this.dataVolume = new ArrayList<>();
        }
        this.dataVolume.add(dataVolumeItem);
        return this;
    }

    public CreateHypernodeRequestBody withDataVolume(Consumer<List<HypernodeDataVolume>> dataVolumeSetter) {
        if (this.dataVolume == null) {
            this.dataVolume = new ArrayList<>();
        }
        dataVolumeSetter.accept(this.dataVolume);
        return this;
    }

    /**
     * **参数解释**: 数据盘信息。 **约束限制**: 创建时数据盘数量上限为8个，后续可以按需添加数据盘，直到产品规格的最大磁盘数量上限。 **取值范围**: 数据盘数量为0-8。 **默认取值**: 不涉及。 
     * @return dataVolume
     */
    public List<HypernodeDataVolume> getDataVolume() {
        return dataVolume;
    }

    public void setDataVolume(List<HypernodeDataVolume> dataVolume) {
        this.dataVolume = dataVolume;
    }

    public CreateHypernodeRequestBody withMarketOptions(HypernodeMarketOptions marketOptions) {
        this.marketOptions = marketOptions;
        return this;
    }

    public CreateHypernodeRequestBody withMarketOptions(Consumer<HypernodeMarketOptions> marketOptionsSetter) {
        if (this.marketOptions == null) {
            this.marketOptions = new HypernodeMarketOptions();
            marketOptionsSetter.accept(this.marketOptions);
        }

        return this;
    }

    /**
     * Get marketOptions
     * @return marketOptions
     */
    public HypernodeMarketOptions getMarketOptions() {
        return marketOptions;
    }

    public void setMarketOptions(HypernodeMarketOptions marketOptions) {
        this.marketOptions = marketOptions;
    }

    public CreateHypernodeRequestBody withUserData(String userData) {
        this.userData = userData;
        return this;
    }

    /**
     * **参数解释**: 云服务器初始化配置数据。注入的数据为需要base64编码后的内容。 **约束限制**: 必须base64转码，转码后长度不大于40k。 **取值范围**: 长度为0-40960。 **默认取值**: 不涉及。 
     * @return userData
     */
    public String getUserData() {
        return userData;
    }

    public void setUserData(String userData) {
        this.userData = userData;
    }

    public CreateHypernodeRequestBody withTags(List<TagKv> tags) {
        this.tags = tags;
        return this;
    }

    public CreateHypernodeRequestBody addTagsItem(TagKv tagsItem) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        this.tags.add(tagsItem);
        return this;
    }

    public CreateHypernodeRequestBody withTags(Consumer<List<TagKv>> tagsSetter) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        tagsSetter.accept(this.tags);
        return this;
    }

    /**
     * **参数解释**: 租户标签。 **约束限制**: 不涉及。 **取值范围**: 标签数量为0-20。 **默认取值**: 不涉及。 
     * @return tags
     */
    public List<TagKv> getTags() {
        return tags;
    }

    public void setTags(List<TagKv> tags) {
        this.tags = tags;
    }

    public CreateHypernodeRequestBody withSyncTagsToNodes(Boolean syncTagsToNodes) {
        this.syncTagsToNodes = syncTagsToNodes;
        return this;
    }

    /**
     * **参数解释**: 是否将标签同步到子节点。 **约束限制**: 不涉及。 **取值范围**: true：同步标签到子节点。 false：不同步标签到子节点。 **默认取值**: false。 
     * @return syncTagsToNodes
     */
    public Boolean getSyncTagsToNodes() {
        return syncTagsToNodes;
    }

    public void setSyncTagsToNodes(Boolean syncTagsToNodes) {
        this.syncTagsToNodes = syncTagsToNodes;
    }

    public CreateHypernodeRequestBody withMetadata(List<Metadata> metadata) {
        this.metadata = metadata;
        return this;
    }

    public CreateHypernodeRequestBody addMetadataItem(Metadata metadataItem) {
        if (this.metadata == null) {
            this.metadata = new ArrayList<>();
        }
        this.metadata.add(metadataItem);
        return this;
    }

    public CreateHypernodeRequestBody withMetadata(Consumer<List<Metadata>> metadataSetter) {
        if (this.metadata == null) {
            this.metadata = new ArrayList<>();
        }
        metadataSetter.accept(this.metadata);
        return this;
    }

    /**
     * **参数解释**: 超节点元数据。 **约束限制**: 不允许传入重复key、黑名单中的key或以_sys_开头的key。 **取值范围**: 元数据数量为0-5。 **默认取值**: 不涉及。 
     * @return metadata
     */
    public List<Metadata> getMetadata() {
        return metadata;
    }

    public void setMetadata(List<Metadata> metadata) {
        this.metadata = metadata;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CreateHypernodeRequestBody that = (CreateHypernodeRequestBody) obj;
        return Objects.equals(this.count, that.count) && Objects.equals(this.hypernodeType, that.hypernodeType)
            && Objects.equals(this.imageId, that.imageId) && Objects.equals(this.keypairName, that.keypairName)
            && Objects.equals(this.adminPassword, that.adminPassword) && Objects.equals(this.name, that.name)
            && Objects.equals(this.nodeNamePrefix, that.nodeNamePrefix)
            && Objects.equals(this.clusterId, that.clusterId) && Objects.equals(this.hyperGroupId, that.hyperGroupId)
            && Objects.equals(this.hyperGroupCreateStrategy, that.hyperGroupCreateStrategy)
            && Objects.equals(this.networkInterfaces, that.networkInterfaces)
            && Objects.equals(this.rootVolume, that.rootVolume) && Objects.equals(this.dataVolume, that.dataVolume)
            && Objects.equals(this.marketOptions, that.marketOptions) && Objects.equals(this.userData, that.userData)
            && Objects.equals(this.tags, that.tags) && Objects.equals(this.syncTagsToNodes, that.syncTagsToNodes)
            && Objects.equals(this.metadata, that.metadata);
    }

    @Override
    public int hashCode() {
        return Objects.hash(count,
            hypernodeType,
            imageId,
            keypairName,
            adminPassword,
            name,
            nodeNamePrefix,
            clusterId,
            hyperGroupId,
            hyperGroupCreateStrategy,
            networkInterfaces,
            rootVolume,
            dataVolume,
            marketOptions,
            userData,
            tags,
            syncTagsToNodes,
            metadata);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CreateHypernodeRequestBody {\n");
        sb.append("    count: ").append(toIndentedString(count)).append("\n");
        sb.append("    hypernodeType: ").append(toIndentedString(hypernodeType)).append("\n");
        sb.append("    imageId: ").append(toIndentedString(imageId)).append("\n");
        sb.append("    keypairName: ").append(toIndentedString(keypairName)).append("\n");
        sb.append("    adminPassword: ").append(toIndentedString(adminPassword)).append("\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    nodeNamePrefix: ").append(toIndentedString(nodeNamePrefix)).append("\n");
        sb.append("    clusterId: ").append(toIndentedString(clusterId)).append("\n");
        sb.append("    hyperGroupId: ").append(toIndentedString(hyperGroupId)).append("\n");
        sb.append("    hyperGroupCreateStrategy: ").append(toIndentedString(hyperGroupCreateStrategy)).append("\n");
        sb.append("    networkInterfaces: ").append(toIndentedString(networkInterfaces)).append("\n");
        sb.append("    rootVolume: ").append(toIndentedString(rootVolume)).append("\n");
        sb.append("    dataVolume: ").append(toIndentedString(dataVolume)).append("\n");
        sb.append("    marketOptions: ").append(toIndentedString(marketOptions)).append("\n");
        sb.append("    userData: ").append(toIndentedString(userData)).append("\n");
        sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
        sb.append("    syncTagsToNodes: ").append(toIndentedString(syncTagsToNodes)).append("\n");
        sb.append("    metadata: ").append(toIndentedString(metadata)).append("\n");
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
