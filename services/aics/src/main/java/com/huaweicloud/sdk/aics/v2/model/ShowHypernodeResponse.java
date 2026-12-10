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
public class ShowHypernodeResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "created_at")

    private OffsetDateTime createdAt;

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

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hypernode_image_id")

    private String hypernodeImageId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hypernode_type")

    private String hypernodeType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "name")

    private String name;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "market_info")

    private HypernodeResponseBodyMarketInfo marketInfo;

    /**
     * **参数解释**: 超节点状态。 **取值范围**:  - PROVISIONING: 超节点创建请求已被接受，但是仍在创建过程中。 - ACTIVE: 超节点处于活动状态，其资源可被使用。 - ERROR: 超节点创建失败。 - TERMINATING: 超节点资源释放中。 - TERMINATED: 超节点资源已经被释放，其资源不再可用。 - TERMINATE_ERROR: 超节点资源释放失败。 
     */
    public static final class StatusEnum {

        /**
         * Enum PROVISIONING for value: "PROVISIONING"
         */
        public static final StatusEnum PROVISIONING = new StatusEnum("PROVISIONING");

        /**
         * Enum ACTIVE for value: "ACTIVE"
         */
        public static final StatusEnum ACTIVE = new StatusEnum("ACTIVE");

        /**
         * Enum ERROR for value: "ERROR"
         */
        public static final StatusEnum ERROR = new StatusEnum("ERROR");

        /**
         * Enum TERMINATING for value: "TERMINATING"
         */
        public static final StatusEnum TERMINATING = new StatusEnum("TERMINATING");

        /**
         * Enum TERMINATED for value: "TERMINATED"
         */
        public static final StatusEnum TERMINATED = new StatusEnum("TERMINATED");

        /**
         * Enum TERMINATE_ERROR for value: "TERMINATE_ERROR"
         */
        public static final StatusEnum TERMINATE_ERROR = new StatusEnum("TERMINATE_ERROR");

        private static final Map<String, StatusEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, StatusEnum> createStaticFields() {
            Map<String, StatusEnum> map = new HashMap<>();
            map.put("PROVISIONING", PROVISIONING);
            map.put("ACTIVE", ACTIVE);
            map.put("ERROR", ERROR);
            map.put("TERMINATING", TERMINATING);
            map.put("TERMINATED", TERMINATED);
            map.put("TERMINATE_ERROR", TERMINATE_ERROR);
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
    @JsonProperty(value = "frozen_status")

    private List<String> frozenStatus = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags")

    private List<TagKv> tags = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "updated_at")

    private OffsetDateTime updatedAt;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "arch")

    private ArchEnum arch;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "generation")

    private GenerationEnum generation;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "metadata")

    private List<Metadata> metadata = null;

    public ShowHypernodeResponse withCreatedAt(OffsetDateTime createdAt) {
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

    public ShowHypernodeResponse withAvailabilityZoneId(String availabilityZoneId) {
        this.availabilityZoneId = availabilityZoneId;
        return this;
    }

    /**
     * **参数解释**: 可用区标识。 **取值范围**: 长度1-256，只能由英文字母、数字及\"_\"、\"-\"、\".\"组成。 
     * @return availabilityZoneId
     */
    public String getAvailabilityZoneId() {
        return availabilityZoneId;
    }

    public void setAvailabilityZoneId(String availabilityZoneId) {
        this.availabilityZoneId = availabilityZoneId;
    }

    public ShowHypernodeResponse withClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    /**
     * **参数解释**: 集群唯一标识UUID。 **取值范围**: UUID格式，[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}。 
     * @return clusterId
     */
    public String getClusterId() {
        return clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
    }

    public ShowHypernodeResponse withHyperGroupId(String hyperGroupId) {
        this.hyperGroupId = hyperGroupId;
        return this;
    }

    /**
     * **参数解释**: 超节点组唯一标识UUID。 **取值范围**: UUID格式，[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}。 
     * @return hyperGroupId
     */
    public String getHyperGroupId() {
        return hyperGroupId;
    }

    public void setHyperGroupId(String hyperGroupId) {
        this.hyperGroupId = hyperGroupId;
    }

    public ShowHypernodeResponse withHypernodeId(String hypernodeId) {
        this.hypernodeId = hypernodeId;
        return this;
    }

    /**
     * **参数解释**: 超节点唯一标识UUID。 **取值范围**: UUID格式，[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}。 
     * @return hypernodeId
     */
    public String getHypernodeId() {
        return hypernodeId;
    }

    public void setHypernodeId(String hypernodeId) {
        this.hypernodeId = hypernodeId;
    }

    public ShowHypernodeResponse withHypernodeImageId(String hypernodeImageId) {
        this.hypernodeImageId = hypernodeImageId;
        return this;
    }

    /**
     * **参数解释**: 超节点镜像ID。 **取值范围**: UUID格式，[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}。 
     * @return hypernodeImageId
     */
    public String getHypernodeImageId() {
        return hypernodeImageId;
    }

    public void setHypernodeImageId(String hypernodeImageId) {
        this.hypernodeImageId = hypernodeImageId;
    }

    public ShowHypernodeResponse withHypernodeType(String hypernodeType) {
        this.hypernodeType = hypernodeType;
        return this;
    }

    /**
     * **参数解释**: 超节点规格。 **取值范围**: 长度1-64，只能由英文字母、数字及\"_\"、\"-\"、\".\"组成。 
     * @return hypernodeType
     */
    public String getHypernodeType() {
        return hypernodeType;
    }

    public void setHypernodeType(String hypernodeType) {
        this.hypernodeType = hypernodeType;
    }

    public ShowHypernodeResponse withName(String name) {
        this.name = name;
        return this;
    }

    /**
     * **参数解释**: 超节点名称。 **取值范围**: 长度1-64，只能由英文字母、数字及\"_\"、\"-\"、\".\"组成。 
     * @return name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ShowHypernodeResponse withMarketInfo(HypernodeResponseBodyMarketInfo marketInfo) {
        this.marketInfo = marketInfo;
        return this;
    }

    public ShowHypernodeResponse withMarketInfo(Consumer<HypernodeResponseBodyMarketInfo> marketInfoSetter) {
        if (this.marketInfo == null) {
            this.marketInfo = new HypernodeResponseBodyMarketInfo();
            marketInfoSetter.accept(this.marketInfo);
        }

        return this;
    }

    /**
     * Get marketInfo
     * @return marketInfo
     */
    public HypernodeResponseBodyMarketInfo getMarketInfo() {
        return marketInfo;
    }

    public void setMarketInfo(HypernodeResponseBodyMarketInfo marketInfo) {
        this.marketInfo = marketInfo;
    }

    public ShowHypernodeResponse withStatus(StatusEnum status) {
        this.status = status;
        return this;
    }

    /**
     * **参数解释**: 超节点状态。 **取值范围**:  - PROVISIONING: 超节点创建请求已被接受，但是仍在创建过程中。 - ACTIVE: 超节点处于活动状态，其资源可被使用。 - ERROR: 超节点创建失败。 - TERMINATING: 超节点资源释放中。 - TERMINATED: 超节点资源已经被释放，其资源不再可用。 - TERMINATE_ERROR: 超节点资源释放失败。 
     * @return status
     */
    public StatusEnum getStatus() {
        return status;
    }

    public void setStatus(StatusEnum status) {
        this.status = status;
    }

    public ShowHypernodeResponse withFrozenStatus(List<String> frozenStatus) {
        this.frozenStatus = frozenStatus;
        return this;
    }

    public ShowHypernodeResponse addFrozenStatusItem(String frozenStatusItem) {
        if (this.frozenStatus == null) {
            this.frozenStatus = new ArrayList<>();
        }
        this.frozenStatus.add(frozenStatusItem);
        return this;
    }

    public ShowHypernodeResponse withFrozenStatus(Consumer<List<String>> frozenStatusSetter) {
        if (this.frozenStatus == null) {
            this.frozenStatus = new ArrayList<>();
        }
        frozenStatusSetter.accept(this.frozenStatus);
        return this;
    }

    /**
     * **参数解释**: 冻结状态，非冻结状态时，此状态值为空。 **取值范围**: - ARREAR,DELETABLE: 超节点处于欠费冻结可删除状态。 - POLICE,UNDELETABLE: 超节点处于公安冻结不可删除状态。 - ILLEGAL,DELETABLE: 超节点处于违规冻结可删除状态。 - VERIFY,DELETABLE: 超节点处于未实名冻结可删除状态。 
     * @return frozenStatus
     */
    public List<String> getFrozenStatus() {
        return frozenStatus;
    }

    public void setFrozenStatus(List<String> frozenStatus) {
        this.frozenStatus = frozenStatus;
    }

    public ShowHypernodeResponse withTags(List<TagKv> tags) {
        this.tags = tags;
        return this;
    }

    public ShowHypernodeResponse addTagsItem(TagKv tagsItem) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        this.tags.add(tagsItem);
        return this;
    }

    public ShowHypernodeResponse withTags(Consumer<List<TagKv>> tagsSetter) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        tagsSetter.accept(this.tags);
        return this;
    }

    /**
     * **参数解释**: 租户标签。 **取值范围**: 标签数量为0-20。 
     * @return tags
     */
    public List<TagKv> getTags() {
        return tags;
    }

    public void setTags(List<TagKv> tags) {
        this.tags = tags;
    }

    public ShowHypernodeResponse withUpdatedAt(OffsetDateTime updatedAt) {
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

    public ShowHypernodeResponse withArch(ArchEnum arch) {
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

    public ShowHypernodeResponse withGeneration(GenerationEnum generation) {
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

    public ShowHypernodeResponse withMetadata(List<Metadata> metadata) {
        this.metadata = metadata;
        return this;
    }

    public ShowHypernodeResponse addMetadataItem(Metadata metadataItem) {
        if (this.metadata == null) {
            this.metadata = new ArrayList<>();
        }
        this.metadata.add(metadataItem);
        return this;
    }

    public ShowHypernodeResponse withMetadata(Consumer<List<Metadata>> metadataSetter) {
        if (this.metadata == null) {
            this.metadata = new ArrayList<>();
        }
        metadataSetter.accept(this.metadata);
        return this;
    }

    /**
     * **参数解释**: 超节点元数据。 **取值范围**: 元数据数量为0-80。 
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
        ShowHypernodeResponse that = (ShowHypernodeResponse) obj;
        return Objects.equals(this.createdAt, that.createdAt)
            && Objects.equals(this.availabilityZoneId, that.availabilityZoneId)
            && Objects.equals(this.clusterId, that.clusterId) && Objects.equals(this.hyperGroupId, that.hyperGroupId)
            && Objects.equals(this.hypernodeId, that.hypernodeId)
            && Objects.equals(this.hypernodeImageId, that.hypernodeImageId)
            && Objects.equals(this.hypernodeType, that.hypernodeType) && Objects.equals(this.name, that.name)
            && Objects.equals(this.marketInfo, that.marketInfo) && Objects.equals(this.status, that.status)
            && Objects.equals(this.frozenStatus, that.frozenStatus) && Objects.equals(this.tags, that.tags)
            && Objects.equals(this.updatedAt, that.updatedAt) && Objects.equals(this.arch, that.arch)
            && Objects.equals(this.generation, that.generation) && Objects.equals(this.metadata, that.metadata);
    }

    @Override
    public int hashCode() {
        return Objects.hash(createdAt,
            availabilityZoneId,
            clusterId,
            hyperGroupId,
            hypernodeId,
            hypernodeImageId,
            hypernodeType,
            name,
            marketInfo,
            status,
            frozenStatus,
            tags,
            updatedAt,
            arch,
            generation,
            metadata);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ShowHypernodeResponse {\n");
        sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
        sb.append("    availabilityZoneId: ").append(toIndentedString(availabilityZoneId)).append("\n");
        sb.append("    clusterId: ").append(toIndentedString(clusterId)).append("\n");
        sb.append("    hyperGroupId: ").append(toIndentedString(hyperGroupId)).append("\n");
        sb.append("    hypernodeId: ").append(toIndentedString(hypernodeId)).append("\n");
        sb.append("    hypernodeImageId: ").append(toIndentedString(hypernodeImageId)).append("\n");
        sb.append("    hypernodeType: ").append(toIndentedString(hypernodeType)).append("\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    marketInfo: ").append(toIndentedString(marketInfo)).append("\n");
        sb.append("    status: ").append(toIndentedString(status)).append("\n");
        sb.append("    frozenStatus: ").append(toIndentedString(frozenStatus)).append("\n");
        sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
        sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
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
