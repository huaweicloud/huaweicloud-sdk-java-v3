package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import com.huaweicloud.sdk.core.SdkResponse;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Response Object
 */
public class ShowNodeResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "id")

    private String id;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "name")

    private String name;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "node_type")

    private String nodeType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "keypair_name")

    private String keypairName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "availability_zone_id")

    private String availabilityZoneId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cluster_id")

    private String clusterId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hyper_group_id")

    private String hyperGroupId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hypernode_id")

    private String hypernodeId;

    /**
     * **参数解释**: 节点状态。 **取值范围**:  - PROVISIONING：节点发放中。 - RUNNING：节点运行中。 - STOPPING：节点停止中。 - TERMINATING：节点删除中。 - TERMINATED：节点已删除。 - STOPPED：节点已停止。 - STARTING：节点启动中。 - ERROR：错误，需要运维人员干预。 - REBOOTING：节点重启中。 - REIMAGING：节点切换镜像中。 - REINSTALLING：节点重装中。 - REDEPLOYING：节点重部署中。 
     */
    public static final class StatusEnum {

        /**
         * Enum PROVISIONING for value: "PROVISIONING"
         */
        public static final StatusEnum PROVISIONING = new StatusEnum("PROVISIONING");

        /**
         * Enum RUNNING for value: "RUNNING"
         */
        public static final StatusEnum RUNNING = new StatusEnum("RUNNING");

        /**
         * Enum STOPPING for value: "STOPPING"
         */
        public static final StatusEnum STOPPING = new StatusEnum("STOPPING");

        /**
         * Enum TERMINATING for value: "TERMINATING"
         */
        public static final StatusEnum TERMINATING = new StatusEnum("TERMINATING");

        /**
         * Enum TERMINATED for value: "TERMINATED"
         */
        public static final StatusEnum TERMINATED = new StatusEnum("TERMINATED");

        /**
         * Enum STOPPED for value: "STOPPED"
         */
        public static final StatusEnum STOPPED = new StatusEnum("STOPPED");

        /**
         * Enum STARTING for value: "STARTING"
         */
        public static final StatusEnum STARTING = new StatusEnum("STARTING");

        /**
         * Enum ERROR for value: "ERROR"
         */
        public static final StatusEnum ERROR = new StatusEnum("ERROR");

        /**
         * Enum REBOOTING for value: "REBOOTING"
         */
        public static final StatusEnum REBOOTING = new StatusEnum("REBOOTING");

        /**
         * Enum REIMAGING for value: "REIMAGING"
         */
        public static final StatusEnum REIMAGING = new StatusEnum("REIMAGING");

        /**
         * Enum REINSTALLING for value: "REINSTALLING"
         */
        public static final StatusEnum REINSTALLING = new StatusEnum("REINSTALLING");

        /**
         * Enum REDEPLOYING for value: "REDEPLOYING"
         */
        public static final StatusEnum REDEPLOYING = new StatusEnum("REDEPLOYING");

        private static final Map<String, StatusEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, StatusEnum> createStaticFields() {
            Map<String, StatusEnum> map = new HashMap<>();
            map.put("PROVISIONING", PROVISIONING);
            map.put("RUNNING", RUNNING);
            map.put("STOPPING", STOPPING);
            map.put("TERMINATING", TERMINATING);
            map.put("TERMINATED", TERMINATED);
            map.put("STOPPED", STOPPED);
            map.put("STARTING", STARTING);
            map.put("ERROR", ERROR);
            map.put("REBOOTING", REBOOTING);
            map.put("REIMAGING", REIMAGING);
            map.put("REINSTALLING", REINSTALLING);
            map.put("REDEPLOYING", REDEPLOYING);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        StatusEnum(String value) {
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
        public static StatusEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new StatusEnum(value));
        }

        public static StatusEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof StatusEnum) {
                return this.value.equals(((StatusEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "status")

    private StatusEnum status;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "status_reason")

    private String statusReason;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "frozen_status")

    private List<String> frozenStatus = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "network_interfaces")

    private List<NodeNetworkInterface> networkInterfaces = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "market_info")

    private NodeResponseBodyMarketInfo marketInfo;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "created_at")

    private OffsetDateTime createdAt;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "updated_at")

    private OffsetDateTime updatedAt;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "provider_resource_info")

    private ProviderResourceInfo providerResourceInfo;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "volumes")

    private List<Volume> volumes = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags")

    private List<TagKv> tags = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "image_id")

    private String imageId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "slice_index")

    private Integer sliceIndex;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "arch")

    private ArchEnum arch;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "generation")

    private GenerationEnum generation;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "metadata")

    private List<Metadata> metadata = null;

    public ShowNodeResponse withId(String id) {
        this.id = id;
        return this;
    }

    /**
     * **参数解释** : 节点ID。 **取值范围** : UUID格式，[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}。 
     * @return id
     */
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public ShowNodeResponse withName(String name) {
        this.name = name;
        return this;
    }

    /**
     * **参数解释** : 实例名称。 **取值范围** : 长度1-64，只能由英文字母、数字及\"_\"、\"-\"、\".\"组成。 
     * @return name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ShowNodeResponse withNodeType(String nodeType) {
        this.nodeType = nodeType;
        return this;
    }

    /**
     * **参数解释** : 节点规格ID。 **取值范围** : 长度1-128。 
     * @return nodeType
     */
    public String getNodeType() {
        return nodeType;
    }

    public void setNodeType(String nodeType) {
        this.nodeType = nodeType;
    }

    public ShowNodeResponse withKeypairName(String keypairName) {
        this.keypairName = keypairName;
        return this;
    }

    /**
     * **参数解释** : 密钥对名称。 **取值范围** : 长度1-64，只能由英文字母、数字及\"_\"、\"-\"、\".\"组成。 
     * @return keypairName
     */
    public String getKeypairName() {
        return keypairName;
    }

    public void setKeypairName(String keypairName) {
        this.keypairName = keypairName;
    }

    public ShowNodeResponse withAvailabilityZoneId(String availabilityZoneId) {
        this.availabilityZoneId = availabilityZoneId;
        return this;
    }

    /**
     * **参数解释** : 可用区信息。 **取值范围** : 只能由英文字母、数字及\"_\"、\"-\"、\".\"组成。 
     * @return availabilityZoneId
     */
    public String getAvailabilityZoneId() {
        return availabilityZoneId;
    }

    public void setAvailabilityZoneId(String availabilityZoneId) {
        this.availabilityZoneId = availabilityZoneId;
    }

    public ShowNodeResponse withClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    /**
     * **参数解释** : 集群ID。 **取值范围** : UUID格式，[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}。 
     * @return clusterId
     */
    public String getClusterId() {
        return clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
    }

    public ShowNodeResponse withHyperGroupId(String hyperGroupId) {
        this.hyperGroupId = hyperGroupId;
        return this;
    }

    /**
     * **参数解释** : 超节点组ID。 **取值范围** : UUID格式，[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}。 
     * @return hyperGroupId
     */
    public String getHyperGroupId() {
        return hyperGroupId;
    }

    public void setHyperGroupId(String hyperGroupId) {
        this.hyperGroupId = hyperGroupId;
    }

    public ShowNodeResponse withHypernodeId(String hypernodeId) {
        this.hypernodeId = hypernodeId;
        return this;
    }

    /**
     * **参数解释** : 服务器所属的超节点资源ID。 **取值范围** : UUID格式，[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}。 
     * @return hypernodeId
     */
    public String getHypernodeId() {
        return hypernodeId;
    }

    public void setHypernodeId(String hypernodeId) {
        this.hypernodeId = hypernodeId;
    }

    public ShowNodeResponse withStatus(StatusEnum status) {
        this.status = status;
        return this;
    }

    /**
     * **参数解释**: 节点状态。 **取值范围**:  - PROVISIONING：节点发放中。 - RUNNING：节点运行中。 - STOPPING：节点停止中。 - TERMINATING：节点删除中。 - TERMINATED：节点已删除。 - STOPPED：节点已停止。 - STARTING：节点启动中。 - ERROR：错误，需要运维人员干预。 - REBOOTING：节点重启中。 - REIMAGING：节点切换镜像中。 - REINSTALLING：节点重装中。 - REDEPLOYING：节点重部署中。 
     * @return status
     */
    public StatusEnum getStatus() {
        return status;
    }

    public void setStatus(StatusEnum status) {
        this.status = status;
    }

    public ShowNodeResponse withStatusReason(String statusReason) {
        this.statusReason = statusReason;
        return this;
    }

    /**
     * **参数解释** : 节点处于中间态或错误状态时的原因说明，正常状态时为空。 **取值范围** : 最长256字符。 
     * @return statusReason
     */
    public String getStatusReason() {
        return statusReason;
    }

    public void setStatusReason(String statusReason) {
        this.statusReason = statusReason;
    }

    public ShowNodeResponse withFrozenStatus(List<String> frozenStatus) {
        this.frozenStatus = frozenStatus;
        return this;
    }

    public ShowNodeResponse addFrozenStatusItem(String frozenStatusItem) {
        if (this.frozenStatus == null) {
            this.frozenStatus = new ArrayList<>();
        }
        this.frozenStatus.add(frozenStatusItem);
        return this;
    }

    public ShowNodeResponse withFrozenStatus(Consumer<List<String>> frozenStatusSetter) {
        if (this.frozenStatus == null) {
            this.frozenStatus = new ArrayList<>();
        }
        frozenStatusSetter.accept(this.frozenStatus);
        return this;
    }

    /**
     * **参数解释**: 冻结状态，非冻结状态时此状态值为空。 **取值范围**:  - ARREAR,DELETABLE：处于欠费冻结可删除状态。 - POLICE,UNDELETABLE：处于公安冻结不可删除状态。 - ILLEGAL,DELETABLE：处于违规冻结可删除状态。 
     * @return frozenStatus
     */
    public List<String> getFrozenStatus() {
        return frozenStatus;
    }

    public void setFrozenStatus(List<String> frozenStatus) {
        this.frozenStatus = frozenStatus;
    }

    public ShowNodeResponse withNetworkInterfaces(List<NodeNetworkInterface> networkInterfaces) {
        this.networkInterfaces = networkInterfaces;
        return this;
    }

    public ShowNodeResponse addNetworkInterfacesItem(NodeNetworkInterface networkInterfacesItem) {
        if (this.networkInterfaces == null) {
            this.networkInterfaces = new ArrayList<>();
        }
        this.networkInterfaces.add(networkInterfacesItem);
        return this;
    }

    public ShowNodeResponse withNetworkInterfaces(Consumer<List<NodeNetworkInterface>> networkInterfacesSetter) {
        if (this.networkInterfaces == null) {
            this.networkInterfaces = new ArrayList<>();
        }
        networkInterfacesSetter.accept(this.networkInterfaces);
        return this;
    }

    /**
     * **参数解释** : VPC网口信息。 **取值范围** : 不涉及。 
     * @return networkInterfaces
     */
    public List<NodeNetworkInterface> getNetworkInterfaces() {
        return networkInterfaces;
    }

    public void setNetworkInterfaces(List<NodeNetworkInterface> networkInterfaces) {
        this.networkInterfaces = networkInterfaces;
    }

    public ShowNodeResponse withMarketInfo(NodeResponseBodyMarketInfo marketInfo) {
        this.marketInfo = marketInfo;
        return this;
    }

    public ShowNodeResponse withMarketInfo(Consumer<NodeResponseBodyMarketInfo> marketInfoSetter) {
        if (this.marketInfo == null) {
            this.marketInfo = new NodeResponseBodyMarketInfo();
            marketInfoSetter.accept(this.marketInfo);
        }

        return this;
    }

    /**
     * Get marketInfo
     * @return marketInfo
     */
    public NodeResponseBodyMarketInfo getMarketInfo() {
        return marketInfo;
    }

    public void setMarketInfo(NodeResponseBodyMarketInfo marketInfo) {
        this.marketInfo = marketInfo;
    }

    public ShowNodeResponse withCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    /**
     * **参数解释**: 资源或操作的创建时间。 **取值范围**: 格式为yyyy-MM-dd'T'HH:mm:ss.SSSXXX。例如：2026-05-22T06:30:45.123Z。 
     * @return createdAt
     */
    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public ShowNodeResponse withUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    /**
     * **参数解释**: 资源或操作的更新时间。 **取值范围**: 格式为yyyy-MM-dd'T'HH:mm:ss.SSSXXX。例如：2026-05-22T06:30:45.123Z。 
     * @return updatedAt
     */
    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public ShowNodeResponse withProviderResourceInfo(ProviderResourceInfo providerResourceInfo) {
        this.providerResourceInfo = providerResourceInfo;
        return this;
    }

    public ShowNodeResponse withProviderResourceInfo(Consumer<ProviderResourceInfo> providerResourceInfoSetter) {
        if (this.providerResourceInfo == null) {
            this.providerResourceInfo = new ProviderResourceInfo();
            providerResourceInfoSetter.accept(this.providerResourceInfo);
        }

        return this;
    }

    /**
     * Get providerResourceInfo
     * @return providerResourceInfo
     */
    public ProviderResourceInfo getProviderResourceInfo() {
        return providerResourceInfo;
    }

    public void setProviderResourceInfo(ProviderResourceInfo providerResourceInfo) {
        this.providerResourceInfo = providerResourceInfo;
    }

    public ShowNodeResponse withVolumes(List<Volume> volumes) {
        this.volumes = volumes;
        return this;
    }

    public ShowNodeResponse addVolumesItem(Volume volumesItem) {
        if (this.volumes == null) {
            this.volumes = new ArrayList<>();
        }
        this.volumes.add(volumesItem);
        return this;
    }

    public ShowNodeResponse withVolumes(Consumer<List<Volume>> volumesSetter) {
        if (this.volumes == null) {
            this.volumes = new ArrayList<>();
        }
        volumesSetter.accept(this.volumes);
        return this;
    }

    /**
     * **参数解释** : 节点服务器磁盘信息。 **取值范围** : 不涉及。 
     * @return volumes
     */
    public List<Volume> getVolumes() {
        return volumes;
    }

    public void setVolumes(List<Volume> volumes) {
        this.volumes = volumes;
    }

    public ShowNodeResponse withTags(List<TagKv> tags) {
        this.tags = tags;
        return this;
    }

    public ShowNodeResponse addTagsItem(TagKv tagsItem) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        this.tags.add(tagsItem);
        return this;
    }

    public ShowNodeResponse withTags(Consumer<List<TagKv>> tagsSetter) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        tagsSetter.accept(this.tags);
        return this;
    }

    /**
     * **参数解释** : 租户标签。 **取值范围** : 不涉及。 
     * @return tags
     */
    public List<TagKv> getTags() {
        return tags;
    }

    public void setTags(List<TagKv> tags) {
        this.tags = tags;
    }

    public ShowNodeResponse withImageId(String imageId) {
        this.imageId = imageId;
        return this;
    }

    /**
     * **参数解释** : 服务器镜像ID。 **取值范围** : UUID格式，[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}。 
     * @return imageId
     */
    public String getImageId() {
        return imageId;
    }

    public void setImageId(String imageId) {
        this.imageId = imageId;
    }

    public ShowNodeResponse withSliceIndex(Integer sliceIndex) {
        this.sliceIndex = sliceIndex;
        return this;
    }

    /**
     * **参数解释**: 超节点下节点的切片索引id，相同的索引id表示节点在同一个切片内。 **取值范围**: 不涉及。 
     * @return sliceIndex
     */
    public Integer getSliceIndex() {
        return sliceIndex;
    }

    public void setSliceIndex(Integer sliceIndex) {
        this.sliceIndex = sliceIndex;
    }

    public ShowNodeResponse withArch(ArchEnum arch) {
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

    public ShowNodeResponse withGeneration(GenerationEnum generation) {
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

    public ShowNodeResponse withMetadata(List<Metadata> metadata) {
        this.metadata = metadata;
        return this;
    }

    public ShowNodeResponse addMetadataItem(Metadata metadataItem) {
        if (this.metadata == null) {
            this.metadata = new ArrayList<>();
        }
        this.metadata.add(metadataItem);
        return this;
    }

    public ShowNodeResponse withMetadata(Consumer<List<Metadata>> metadataSetter) {
        if (this.metadata == null) {
            this.metadata = new ArrayList<>();
        }
        metadataSetter.accept(this.metadata);
        return this;
    }

    /**
     * **参数解释**: 节点元数据。 **取值范围**: 不涉及。 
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
        ShowNodeResponse that = (ShowNodeResponse) obj;
        return Objects.equals(this.id, that.id) && Objects.equals(this.name, that.name)
            && Objects.equals(this.nodeType, that.nodeType) && Objects.equals(this.keypairName, that.keypairName)
            && Objects.equals(this.availabilityZoneId, that.availabilityZoneId)
            && Objects.equals(this.clusterId, that.clusterId) && Objects.equals(this.hyperGroupId, that.hyperGroupId)
            && Objects.equals(this.hypernodeId, that.hypernodeId) && Objects.equals(this.status, that.status)
            && Objects.equals(this.statusReason, that.statusReason)
            && Objects.equals(this.frozenStatus, that.frozenStatus)
            && Objects.equals(this.networkInterfaces, that.networkInterfaces)
            && Objects.equals(this.marketInfo, that.marketInfo) && Objects.equals(this.createdAt, that.createdAt)
            && Objects.equals(this.updatedAt, that.updatedAt)
            && Objects.equals(this.providerResourceInfo, that.providerResourceInfo)
            && Objects.equals(this.volumes, that.volumes) && Objects.equals(this.tags, that.tags)
            && Objects.equals(this.imageId, that.imageId) && Objects.equals(this.sliceIndex, that.sliceIndex)
            && Objects.equals(this.arch, that.arch) && Objects.equals(this.generation, that.generation)
            && Objects.equals(this.metadata, that.metadata);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id,
            name,
            nodeType,
            keypairName,
            availabilityZoneId,
            clusterId,
            hyperGroupId,
            hypernodeId,
            status,
            statusReason,
            frozenStatus,
            networkInterfaces,
            marketInfo,
            createdAt,
            updatedAt,
            providerResourceInfo,
            volumes,
            tags,
            imageId,
            sliceIndex,
            arch,
            generation,
            metadata);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ShowNodeResponse {\n");
        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    nodeType: ").append(toIndentedString(nodeType)).append("\n");
        sb.append("    keypairName: ").append(toIndentedString(keypairName)).append("\n");
        sb.append("    availabilityZoneId: ").append(toIndentedString(availabilityZoneId)).append("\n");
        sb.append("    clusterId: ").append(toIndentedString(clusterId)).append("\n");
        sb.append("    hyperGroupId: ").append(toIndentedString(hyperGroupId)).append("\n");
        sb.append("    hypernodeId: ").append(toIndentedString(hypernodeId)).append("\n");
        sb.append("    status: ").append(toIndentedString(status)).append("\n");
        sb.append("    statusReason: ").append(toIndentedString(statusReason)).append("\n");
        sb.append("    frozenStatus: ").append(toIndentedString(frozenStatus)).append("\n");
        sb.append("    networkInterfaces: ").append(toIndentedString(networkInterfaces)).append("\n");
        sb.append("    marketInfo: ").append(toIndentedString(marketInfo)).append("\n");
        sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
        sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
        sb.append("    providerResourceInfo: ").append(toIndentedString(providerResourceInfo)).append("\n");
        sb.append("    volumes: ").append(toIndentedString(volumes)).append("\n");
        sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
        sb.append("    imageId: ").append(toIndentedString(imageId)).append("\n");
        sb.append("    sliceIndex: ").append(toIndentedString(sliceIndex)).append("\n");
        sb.append("    arch: ").append(toIndentedString(arch)).append("\n");
        sb.append("    generation: ").append(toIndentedString(generation)).append("\n");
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
