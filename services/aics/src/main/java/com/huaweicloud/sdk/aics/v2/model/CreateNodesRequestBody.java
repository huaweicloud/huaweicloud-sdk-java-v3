package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * CreateNodesRequestBody
 */
public class CreateNodesRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "count")

    private Integer count;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "min_count")

    private Integer minCount;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "node_type")

    private String nodeType;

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
    @JsonProperty(value = "cluster_id")

    private String clusterId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "network_interfaces")

    private List<NodeNetworkInterfaceOption> networkInterfaces = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "root_volume")

    private NodeRootVolume rootVolume;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "data_volume")

    private List<NodeDataVolume> dataVolume = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "market_options")

    private NodeMarketOptions marketOptions;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "user_data")

    private String userData;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags")

    private List<TagKv> tags = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "metadata")

    private List<Metadata> metadata = null;

    public CreateNodesRequestBody withCount(Integer count) {
        this.count = count;
        return this;
    }

    /**
     * **参数解释**: 创建节点的数量。 **约束限制**: 单次最多创建50个。 **取值范围**: 1-50。 **默认取值**: 不涉及。 
     * minimum: 1
     * maximum: 50
     * @return count
     */
    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public CreateNodesRequestBody withMinCount(Integer minCount) {
        this.minCount = minCount;
        return this;
    }

    /**
     * **参数解释**: 要求最少成功的节点数量。当成功数量少于该值时，HPS会回退所有已创建的资源。 **约束限制**: 不能超过count的值。 **取值范围**: 1-count。 **默认取值**: 1。 
     * minimum: 1
     * maximum: 50
     * @return minCount
     */
    public Integer getMinCount() {
        return minCount;
    }

    public void setMinCount(Integer minCount) {
        this.minCount = minCount;
    }

    public CreateNodesRequestBody withNodeType(String nodeType) {
        this.nodeType = nodeType;
        return this;
    }

    /**
     * **参数解释**: 节点规格。 **约束限制**: 需要该规格保证可售卖。 **取值范围**: 长度1-64，只能由英文字母、数字及\"_\"、\"-\"、\".\"组成。可通过查询节点规格列表获取。 **默认取值**: 不涉及。 
     * @return nodeType
     */
    public String getNodeType() {
        return nodeType;
    }

    public void setNodeType(String nodeType) {
        this.nodeType = nodeType;
    }

    public CreateNodesRequestBody withImageId(String imageId) {
        this.imageId = imageId;
        return this;
    }

    /**
     * **参数解释**: 节点镜像ID。 **约束限制**: 不涉及。 **取值范围**: UUID格式，可通过镜像服务控制台获取。 **默认取值**: 不涉及。 
     * @return imageId
     */
    public String getImageId() {
        return imageId;
    }

    public void setImageId(String imageId) {
        this.imageId = imageId;
    }

    public CreateNodesRequestBody withKeypairName(String keypairName) {
        this.keypairName = keypairName;
        return this;
    }

    /**
     * **参数解释**: 节点登录密钥对名称。 **约束限制**: 与admin_password互斥，不能同时设置；如需使用私有镜像的默认密码，则两者都不设置。 **取值范围**: 长度1-64，只能由英文字母、数字及\"_\"、\"-\"、\".\"组成。可通过密钥对管理控制台获取。 **默认取值**: 不涉及。 
     * @return keypairName
     */
    public String getKeypairName() {
        return keypairName;
    }

    public void setKeypairName(String keypairName) {
        this.keypairName = keypairName;
    }

    public CreateNodesRequestBody withAdminPassword(String adminPassword) {
        this.adminPassword = adminPassword;
        return this;
    }

    /**
     * **参数解释**: 节点登录密码。 **约束限制**: 与keypair_name互斥，不能同时设置；如需使用私有镜像的默认密码，则两者都不设置。 admin_password存在时，不能设置user_data。 密码复杂度要求：8-26位，至少包含大写字母、小写字母、数字和特殊字符中的三种。 不能包含用户名或倒序的用户名（root）。 **取值范围**: 长度为8-26。 **默认取值**: 不涉及。 
     * @return adminPassword
     */
    public String getAdminPassword() {
        return adminPassword;
    }

    public void setAdminPassword(String adminPassword) {
        this.adminPassword = adminPassword;
    }

    public CreateNodesRequestBody withName(String name) {
        this.name = name;
        return this;
    }

    /**
     * **参数解释**: 节点名称。批量创建时系统自动添加序号后缀。 **约束限制**: 同一租户下名称不可重复。 **取值范围**: 长度1-58（预留6字符给批量序号后缀），只能由英文字母、数字及\"_\"、\"-\"、\".\"组成。 **默认取值**: 不涉及。 
     * @return name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CreateNodesRequestBody withClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    /**
     * **参数解释**: 集群唯一标识UUID。创建的节点将归属于该集群。 **约束限制**: 不涉及。 **取值范围**: UUID格式。可通过查询集群列表接口获取。 **默认取值**: 不涉及。 
     * @return clusterId
     */
    public String getClusterId() {
        return clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
    }

    public CreateNodesRequestBody withNetworkInterfaces(List<NodeNetworkInterfaceOption> networkInterfaces) {
        this.networkInterfaces = networkInterfaces;
        return this;
    }

    public CreateNodesRequestBody addNetworkInterfacesItem(NodeNetworkInterfaceOption networkInterfacesItem) {
        if (this.networkInterfaces == null) {
            this.networkInterfaces = new ArrayList<>();
        }
        this.networkInterfaces.add(networkInterfacesItem);
        return this;
    }

    public CreateNodesRequestBody withNetworkInterfaces(
        Consumer<List<NodeNetworkInterfaceOption>> networkInterfacesSetter) {
        if (this.networkInterfaces == null) {
            this.networkInterfaces = new ArrayList<>();
        }
        networkInterfacesSetter.accept(this.networkInterfaces);
        return this;
    }

    /**
     * **参数解释**: 子网网卡信息，主网卡为数组索引为0的子网。 **约束限制**: 创建时网卡数量上限为3个。所有网卡需归属同一个VPC。 **取值范围**: 网卡数量为1-3。 **默认取值**: 不涉及。 
     * @return networkInterfaces
     */
    public List<NodeNetworkInterfaceOption> getNetworkInterfaces() {
        return networkInterfaces;
    }

    public void setNetworkInterfaces(List<NodeNetworkInterfaceOption> networkInterfaces) {
        this.networkInterfaces = networkInterfaces;
    }

    public CreateNodesRequestBody withRootVolume(NodeRootVolume rootVolume) {
        this.rootVolume = rootVolume;
        return this;
    }

    public CreateNodesRequestBody withRootVolume(Consumer<NodeRootVolume> rootVolumeSetter) {
        if (this.rootVolume == null) {
            this.rootVolume = new NodeRootVolume();
            rootVolumeSetter.accept(this.rootVolume);
        }

        return this;
    }

    /**
     * Get rootVolume
     * @return rootVolume
     */
    public NodeRootVolume getRootVolume() {
        return rootVolume;
    }

    public void setRootVolume(NodeRootVolume rootVolume) {
        this.rootVolume = rootVolume;
    }

    public CreateNodesRequestBody withDataVolume(List<NodeDataVolume> dataVolume) {
        this.dataVolume = dataVolume;
        return this;
    }

    public CreateNodesRequestBody addDataVolumeItem(NodeDataVolume dataVolumeItem) {
        if (this.dataVolume == null) {
            this.dataVolume = new ArrayList<>();
        }
        this.dataVolume.add(dataVolumeItem);
        return this;
    }

    public CreateNodesRequestBody withDataVolume(Consumer<List<NodeDataVolume>> dataVolumeSetter) {
        if (this.dataVolume == null) {
            this.dataVolume = new ArrayList<>();
        }
        dataVolumeSetter.accept(this.dataVolume);
        return this;
    }

    /**
     * **参数解释**: 数据盘信息。 **约束限制**: 创建时数据盘数量上限为8个。 **取值范围**: 数据盘数量为0-8。 **默认取值**: 不涉及。 
     * @return dataVolume
     */
    public List<NodeDataVolume> getDataVolume() {
        return dataVolume;
    }

    public void setDataVolume(List<NodeDataVolume> dataVolume) {
        this.dataVolume = dataVolume;
    }

    public CreateNodesRequestBody withMarketOptions(NodeMarketOptions marketOptions) {
        this.marketOptions = marketOptions;
        return this;
    }

    public CreateNodesRequestBody withMarketOptions(Consumer<NodeMarketOptions> marketOptionsSetter) {
        if (this.marketOptions == null) {
            this.marketOptions = new NodeMarketOptions();
            marketOptionsSetter.accept(this.marketOptions);
        }

        return this;
    }

    /**
     * Get marketOptions
     * @return marketOptions
     */
    public NodeMarketOptions getMarketOptions() {
        return marketOptions;
    }

    public void setMarketOptions(NodeMarketOptions marketOptions) {
        this.marketOptions = marketOptions;
    }

    public CreateNodesRequestBody withUserData(String userData) {
        this.userData = userData;
        return this;
    }

    /**
     * **参数解释**: 节点初始化配置数据。注入的数据为需要base64编码后的内容。 **约束限制**: 必须base64转码，转码后长度不大于40k。 **取值范围**: 长度为0-40960。 **默认取值**: 不涉及。 
     * @return userData
     */
    public String getUserData() {
        return userData;
    }

    public void setUserData(String userData) {
        this.userData = userData;
    }

    public CreateNodesRequestBody withTags(List<TagKv> tags) {
        this.tags = tags;
        return this;
    }

    public CreateNodesRequestBody addTagsItem(TagKv tagsItem) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        this.tags.add(tagsItem);
        return this;
    }

    public CreateNodesRequestBody withTags(Consumer<List<TagKv>> tagsSetter) {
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

    public CreateNodesRequestBody withMetadata(List<Metadata> metadata) {
        this.metadata = metadata;
        return this;
    }

    public CreateNodesRequestBody addMetadataItem(Metadata metadataItem) {
        if (this.metadata == null) {
            this.metadata = new ArrayList<>();
        }
        this.metadata.add(metadataItem);
        return this;
    }

    public CreateNodesRequestBody withMetadata(Consumer<List<Metadata>> metadataSetter) {
        if (this.metadata == null) {
            this.metadata = new ArrayList<>();
        }
        metadataSetter.accept(this.metadata);
        return this;
    }

    /**
     * **参数解释**: 节点元数据。 **约束限制**: 不允许传入重复key、黑名单中的key或以_sys_开头的key。 **取值范围**: 元数据数量为0-5。 **默认取值**: 不涉及。 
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
        CreateNodesRequestBody that = (CreateNodesRequestBody) obj;
        return Objects.equals(this.count, that.count) && Objects.equals(this.minCount, that.minCount)
            && Objects.equals(this.nodeType, that.nodeType) && Objects.equals(this.imageId, that.imageId)
            && Objects.equals(this.keypairName, that.keypairName)
            && Objects.equals(this.adminPassword, that.adminPassword) && Objects.equals(this.name, that.name)
            && Objects.equals(this.clusterId, that.clusterId)
            && Objects.equals(this.networkInterfaces, that.networkInterfaces)
            && Objects.equals(this.rootVolume, that.rootVolume) && Objects.equals(this.dataVolume, that.dataVolume)
            && Objects.equals(this.marketOptions, that.marketOptions) && Objects.equals(this.userData, that.userData)
            && Objects.equals(this.tags, that.tags) && Objects.equals(this.metadata, that.metadata);
    }

    @Override
    public int hashCode() {
        return Objects.hash(count,
            minCount,
            nodeType,
            imageId,
            keypairName,
            adminPassword,
            name,
            clusterId,
            networkInterfaces,
            rootVolume,
            dataVolume,
            marketOptions,
            userData,
            tags,
            metadata);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CreateNodesRequestBody {\n");
        sb.append("    count: ").append(toIndentedString(count)).append("\n");
        sb.append("    minCount: ").append(toIndentedString(minCount)).append("\n");
        sb.append("    nodeType: ").append(toIndentedString(nodeType)).append("\n");
        sb.append("    imageId: ").append(toIndentedString(imageId)).append("\n");
        sb.append("    keypairName: ").append(toIndentedString(keypairName)).append("\n");
        sb.append("    adminPassword: ").append(toIndentedString(adminPassword)).append("\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    clusterId: ").append(toIndentedString(clusterId)).append("\n");
        sb.append("    networkInterfaces: ").append(toIndentedString(networkInterfaces)).append("\n");
        sb.append("    rootVolume: ").append(toIndentedString(rootVolume)).append("\n");
        sb.append("    dataVolume: ").append(toIndentedString(dataVolume)).append("\n");
        sb.append("    marketOptions: ").append(toIndentedString(marketOptions)).append("\n");
        sb.append("    userData: ").append(toIndentedString(userData)).append("\n");
        sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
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
