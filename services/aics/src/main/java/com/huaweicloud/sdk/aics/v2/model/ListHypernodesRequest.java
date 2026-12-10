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
 * Request Object
 */
public class ListHypernodesRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cluster_id")

    private String clusterId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hyper_group_id")

    private String hyperGroupId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hypernode_ids")

    private List<String> hypernodeIds = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hypernode_type")

    private String hypernodeType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "name")

    private String name;

    /**
     * **参数解释**: CPU架构，按指定架构过滤资源。 **约束限制**: 不涉及。 **取值范围**: cpu架构类型枚举值：ARM。 **默认取值**: 不涉及。 
     */
    public static final class ArchEnum {

        /**
         * Enum ARM for value: "ARM"
         */
        public static final ArchEnum ARM = new ArchEnum("ARM");

        private static final Map<String, ArchEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, ArchEnum> createStaticFields() {
            Map<String, ArchEnum> map = new HashMap<>();
            map.put("ARM", ARM);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        ArchEnum(String value) {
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
        public static ArchEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new ArchEnum(value));
        }

        public static ArchEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof ArchEnum) {
                return this.value.equals(((ArchEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "arch")

    private ArchEnum arch;

    /**
     * **参数解释**: 规格代次，按指定代次过滤资源。 **约束限制**: 不涉及。 **取值范围**: 规格（芯片）代次枚举值：A5（Ascend5）。 **默认取值**: 不涉及。 
     */
    public static final class GenerationEnum {

        /**
         * Enum A5 for value: "A5"
         */
        public static final GenerationEnum A5 = new GenerationEnum("A5");

        private static final Map<String, GenerationEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, GenerationEnum> createStaticFields() {
            Map<String, GenerationEnum> map = new HashMap<>();
            map.put("A5", A5);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        GenerationEnum(String value) {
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
        public static GenerationEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new GenerationEnum(value));
        }

        public static GenerationEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof GenerationEnum) {
                return this.value.equals(((GenerationEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "generation")

    private GenerationEnum generation;

    /**
     * **参数解释** : 超节点状态，按状态过滤查询。 **约束限制** : 不涉及。 **取值范围**:  - PROVISIONING：超节点创建请求已被接受，但是仍在创建过程中。 - ACTIVE：超节点处于活动状态，其资源可被使用。 - ERROR：超节点创建失败。 - TERMINATING：超节点资源释放中。 - TERMINATE_ERROR：超节点资源释放失败。  **默认取值**: 不涉及。 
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
    @JsonProperty(value = "limit")

    private Integer limit;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "marker")

    private String marker;

    public ListHypernodesRequest withClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    /**
     * **参数解释**: 集群唯一标识UUID。 **约束限制**: 不涉及。 **取值范围**: UUID格式，[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}。 **默认取值**: 不涉及。 
     * @return clusterId
     */
    public String getClusterId() {
        return clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
    }

    public ListHypernodesRequest withHyperGroupId(String hyperGroupId) {
        this.hyperGroupId = hyperGroupId;
        return this;
    }

    /**
     * **参数解释**: 超节点组唯一标识UUID。 **约束限制**: 不涉及。 **取值范围**: UUID格式，[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}。 **默认取值**: 不涉及。 
     * @return hyperGroupId
     */
    public String getHyperGroupId() {
        return hyperGroupId;
    }

    public void setHyperGroupId(String hyperGroupId) {
        this.hyperGroupId = hyperGroupId;
    }

    public ListHypernodesRequest withHypernodeIds(List<String> hypernodeIds) {
        this.hypernodeIds = hypernodeIds;
        return this;
    }

    public ListHypernodesRequest addHypernodeIdsItem(String hypernodeIdsItem) {
        if (this.hypernodeIds == null) {
            this.hypernodeIds = new ArrayList<>();
        }
        this.hypernodeIds.add(hypernodeIdsItem);
        return this;
    }

    public ListHypernodesRequest withHypernodeIds(Consumer<List<String>> hypernodeIdsSetter) {
        if (this.hypernodeIds == null) {
            this.hypernodeIds = new ArrayList<>();
        }
        hypernodeIdsSetter.accept(this.hypernodeIds);
        return this;
    }

    /**
     * **参数解释**: 超节点ID列表，按指定超节点ID批量搜索。 **约束限制**: 与hypernode_id（单值）互斥，同时传入返回400。传空数组（[]）返回400 Bad Request。 **取值范围**: 1~100个超节点ID。 **默认取值**: 不涉及。 
     * @return hypernodeIds
     */
    public List<String> getHypernodeIds() {
        return hypernodeIds;
    }

    public void setHypernodeIds(List<String> hypernodeIds) {
        this.hypernodeIds = hypernodeIds;
    }

    public ListHypernodesRequest withHypernodeType(String hypernodeType) {
        this.hypernodeType = hypernodeType;
        return this;
    }

    /**
     * **参数解释**: 超节点规格。 **约束限制**: 不涉及。 **取值范围**: 长度1-64，只能由英文字母、数字及\"_\"、\"-\"、\".\"组成。 **默认取值**: 不涉及。 
     * @return hypernodeType
     */
    public String getHypernodeType() {
        return hypernodeType;
    }

    public void setHypernodeType(String hypernodeType) {
        this.hypernodeType = hypernodeType;
    }

    public ListHypernodesRequest withName(String name) {
        this.name = name;
        return this;
    }

    /**
     * **参数解释**: 超节点名称。 **约束限制**: 不涉及。 **取值范围**: 长度1-64，只能由英文字母、数字及\"_\"、\"-\"、\".\"组成。 **默认取值**: 不涉及。 
     * @return name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ListHypernodesRequest withArch(ArchEnum arch) {
        this.arch = arch;
        return this;
    }

    /**
     * **参数解释**: CPU架构，按指定架构过滤资源。 **约束限制**: 不涉及。 **取值范围**: cpu架构类型枚举值：ARM。 **默认取值**: 不涉及。 
     * @return arch
     */
    public ArchEnum getArch() {
        return arch;
    }

    public void setArch(ArchEnum arch) {
        this.arch = arch;
    }

    public ListHypernodesRequest withGeneration(GenerationEnum generation) {
        this.generation = generation;
        return this;
    }

    /**
     * **参数解释**: 规格代次，按指定代次过滤资源。 **约束限制**: 不涉及。 **取值范围**: 规格（芯片）代次枚举值：A5（Ascend5）。 **默认取值**: 不涉及。 
     * @return generation
     */
    public GenerationEnum getGeneration() {
        return generation;
    }

    public void setGeneration(GenerationEnum generation) {
        this.generation = generation;
    }

    public ListHypernodesRequest withStatus(StatusEnum status) {
        this.status = status;
        return this;
    }

    /**
     * **参数解释** : 超节点状态，按状态过滤查询。 **约束限制** : 不涉及。 **取值范围**:  - PROVISIONING：超节点创建请求已被接受，但是仍在创建过程中。 - ACTIVE：超节点处于活动状态，其资源可被使用。 - ERROR：超节点创建失败。 - TERMINATING：超节点资源释放中。 - TERMINATE_ERROR：超节点资源释放失败。  **默认取值**: 不涉及。 
     * @return status
     */
    public StatusEnum getStatus() {
        return status;
    }

    public void setStatus(StatusEnum status) {
        this.status = status;
    }

    public ListHypernodesRequest withLimit(Integer limit) {
        this.limit = limit;
        return this;
    }

    /**
     * **参数解释**: 分页查询单页记录数量。 **约束限制**: 不涉及。 **取值范围**: 1~100。 **默认取值**: 20。 
     * minimum: 1
     * maximum: 100
     * @return limit
     */
    public Integer getLimit() {
        return limit;
    }

    public void setLimit(Integer limit) {
        this.limit = limit;
    }

    public ListHypernodesRequest withMarker(String marker) {
        this.marker = marker;
        return this;
    }

    /**
     * **参数解释**: 分页标记，本次请求获取该标记后的资源，base64编码。 **约束限制**: 不涉及。 **取值范围**: 不涉及。 **默认取值**: 不涉及。 
     * @return marker
     */
    public String getMarker() {
        return marker;
    }

    public void setMarker(String marker) {
        this.marker = marker;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListHypernodesRequest that = (ListHypernodesRequest) obj;
        return Objects.equals(this.clusterId, that.clusterId) && Objects.equals(this.hyperGroupId, that.hyperGroupId)
            && Objects.equals(this.hypernodeIds, that.hypernodeIds)
            && Objects.equals(this.hypernodeType, that.hypernodeType) && Objects.equals(this.name, that.name)
            && Objects.equals(this.arch, that.arch) && Objects.equals(this.generation, that.generation)
            && Objects.equals(this.status, that.status) && Objects.equals(this.limit, that.limit)
            && Objects.equals(this.marker, that.marker);
    }

    @Override
    public int hashCode() {
        return Objects
            .hash(clusterId, hyperGroupId, hypernodeIds, hypernodeType, name, arch, generation, status, limit, marker);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListHypernodesRequest {\n");
        sb.append("    clusterId: ").append(toIndentedString(clusterId)).append("\n");
        sb.append("    hyperGroupId: ").append(toIndentedString(hyperGroupId)).append("\n");
        sb.append("    hypernodeIds: ").append(toIndentedString(hypernodeIds)).append("\n");
        sb.append("    hypernodeType: ").append(toIndentedString(hypernodeType)).append("\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    arch: ").append(toIndentedString(arch)).append("\n");
        sb.append("    generation: ").append(toIndentedString(generation)).append("\n");
        sb.append("    status: ").append(toIndentedString(status)).append("\n");
        sb.append("    limit: ").append(toIndentedString(limit)).append("\n");
        sb.append("    marker: ").append(toIndentedString(marker)).append("\n");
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
