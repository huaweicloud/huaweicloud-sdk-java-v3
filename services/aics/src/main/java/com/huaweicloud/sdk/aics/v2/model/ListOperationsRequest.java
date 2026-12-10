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
public class ListOperationsRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "batch_id")

    private String batchId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "operation_ids")

    private List<String> operationIds = null;

    /**
     * Gets or Sets types
     */
    public static final class TypesEnum {

        /**
         * Enum HYPERNODE_CREATE for value: "hypernode_create"
         */
        public static final TypesEnum HYPERNODE_CREATE = new TypesEnum("hypernode_create");

        /**
         * Enum NODE_CREATE for value: "node_create"
         */
        public static final TypesEnum NODE_CREATE = new TypesEnum("node_create");

        /**
         * Enum HYPERNODE_TERMINATE for value: "hypernode_terminate"
         */
        public static final TypesEnum HYPERNODE_TERMINATE = new TypesEnum("hypernode_terminate");

        /**
         * Enum NODE_DELETE for value: "node_delete"
         */
        public static final TypesEnum NODE_DELETE = new TypesEnum("node_delete");

        /**
         * Enum NODE_ATTACH_VOLUME for value: "node_attach_volume"
         */
        public static final TypesEnum NODE_ATTACH_VOLUME = new TypesEnum("node_attach_volume");

        /**
         * Enum NODE_DETACH_VOLUME for value: "node_detach_volume"
         */
        public static final TypesEnum NODE_DETACH_VOLUME = new TypesEnum("node_detach_volume");

        /**
         * Enum NODE_SAVE_IMAGE for value: "node_save_image"
         */
        public static final TypesEnum NODE_SAVE_IMAGE = new TypesEnum("node_save_image");

        /**
         * Enum NODE_STOP for value: "node_stop"
         */
        public static final TypesEnum NODE_STOP = new TypesEnum("node_stop");

        /**
         * Enum NODE_REBOOT for value: "node_reboot"
         */
        public static final TypesEnum NODE_REBOOT = new TypesEnum("node_reboot");

        /**
         * Enum NODE_REDEPLOY for value: "node_redeploy"
         */
        public static final TypesEnum NODE_REDEPLOY = new TypesEnum("node_redeploy");

        /**
         * Enum NODE_START for value: "node_start"
         */
        public static final TypesEnum NODE_START = new TypesEnum("node_start");

        /**
         * Enum NODE_REINSTALL for value: "node_reinstall"
         */
        public static final TypesEnum NODE_REINSTALL = new TypesEnum("node_reinstall");

        /**
         * Enum NODE_REIMAGE for value: "node_reimage"
         */
        public static final TypesEnum NODE_REIMAGE = new TypesEnum("node_reimage");

        /**
         * Enum NODE_REPAIR_ACCEPTANCE for value: "node_repair_acceptance"
         */
        public static final TypesEnum NODE_REPAIR_ACCEPTANCE = new TypesEnum("node_repair_acceptance");

        /**
         * Enum RESOURCE_CLEANUP for value: "resource_cleanup"
         */
        public static final TypesEnum RESOURCE_CLEANUP = new TypesEnum("resource_cleanup");

        private static final Map<String, TypesEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, TypesEnum> createStaticFields() {
            Map<String, TypesEnum> map = new HashMap<>();
            map.put("hypernode_create", HYPERNODE_CREATE);
            map.put("node_create", NODE_CREATE);
            map.put("hypernode_terminate", HYPERNODE_TERMINATE);
            map.put("node_delete", NODE_DELETE);
            map.put("node_attach_volume", NODE_ATTACH_VOLUME);
            map.put("node_detach_volume", NODE_DETACH_VOLUME);
            map.put("node_save_image", NODE_SAVE_IMAGE);
            map.put("node_stop", NODE_STOP);
            map.put("node_reboot", NODE_REBOOT);
            map.put("node_redeploy", NODE_REDEPLOY);
            map.put("node_start", NODE_START);
            map.put("node_reinstall", NODE_REINSTALL);
            map.put("node_reimage", NODE_REIMAGE);
            map.put("node_repair_acceptance", NODE_REPAIR_ACCEPTANCE);
            map.put("resource_cleanup", RESOURCE_CLEANUP);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        TypesEnum(String value) {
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
        public static TypesEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new TypesEnum(value));
        }

        public static TypesEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof TypesEnum) {
                return this.value.equals(((TypesEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "types")

    private List<TypesEnum> types = null;

    /**
     * Gets or Sets status
     */
    public static final class StatusEnum {

        /**
         * Enum PENDING for value: "pending"
         */
        public static final StatusEnum PENDING = new StatusEnum("pending");

        /**
         * Enum RUNNING for value: "running"
         */
        public static final StatusEnum RUNNING = new StatusEnum("running");

        /**
         * Enum SUCCESS for value: "success"
         */
        public static final StatusEnum SUCCESS = new StatusEnum("success");

        /**
         * Enum FAIL for value: "fail"
         */
        public static final StatusEnum FAIL = new StatusEnum("fail");

        private static final Map<String, StatusEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, StatusEnum> createStaticFields() {
            Map<String, StatusEnum> map = new HashMap<>();
            map.put("pending", PENDING);
            map.put("running", RUNNING);
            map.put("success", SUCCESS);
            map.put("fail", FAIL);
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

    private List<StatusEnum> status = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cluster_id")

    private String clusterId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "limit")

    private Integer limit;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "marker")

    private String marker;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "node_ids")

    private List<String> nodeIds = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hypernode_ids")

    private List<String> hypernodeIds = null;

    /**
     * **参数解释**: 操作所属资源页签，用于区分超节点自身页、超节点子节点页和节点管理页的操作。 **约束限制**: 不涉及。 **取值范围**: - HYPERNODE：超节点操作。 - HYPERNODE_NODE：超节点下的节点操作。 - NODE：单节点操作（非超节点下节点）。 **默认取值**: 不涉及。 
     */
    public static final class ResourceScopeEnum {

        /**
         * Enum HYPERNODE for value: "HYPERNODE"
         */
        public static final ResourceScopeEnum HYPERNODE = new ResourceScopeEnum("HYPERNODE");

        /**
         * Enum HYPERNODE_NODE for value: "HYPERNODE_NODE"
         */
        public static final ResourceScopeEnum HYPERNODE_NODE = new ResourceScopeEnum("HYPERNODE_NODE");

        /**
         * Enum NODE for value: "NODE"
         */
        public static final ResourceScopeEnum NODE = new ResourceScopeEnum("NODE");

        private static final Map<String, ResourceScopeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, ResourceScopeEnum> createStaticFields() {
            Map<String, ResourceScopeEnum> map = new HashMap<>();
            map.put("HYPERNODE", HYPERNODE);
            map.put("HYPERNODE_NODE", HYPERNODE_NODE);
            map.put("NODE", NODE);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        ResourceScopeEnum(String value) {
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
        public static ResourceScopeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new ResourceScopeEnum(value));
        }

        public static ResourceScopeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof ResourceScopeEnum) {
                return this.value.equals(((ResourceScopeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "resource_scope")

    private ResourceScopeEnum resourceScope;

    public ListOperationsRequest withBatchId(String batchId) {
        this.batchId = batchId;
        return this;
    }

    /**
     * **参数解释**: 批量操作任务的ID，用于筛选同一批次提交的操作记录。 **约束限制**: 不涉及。 **取值范围**: UUID格式，[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}。 **默认取值**: 不涉及。 
     * @return batchId
     */
    public String getBatchId() {
        return batchId;
    }

    public void setBatchId(String batchId) {
        this.batchId = batchId;
    }

    public ListOperationsRequest withOperationIds(List<String> operationIds) {
        this.operationIds = operationIds;
        return this;
    }

    public ListOperationsRequest addOperationIdsItem(String operationIdsItem) {
        if (this.operationIds == null) {
            this.operationIds = new ArrayList<>();
        }
        this.operationIds.add(operationIdsItem);
        return this;
    }

    public ListOperationsRequest withOperationIds(Consumer<List<String>> operationIdsSetter) {
        if (this.operationIds == null) {
            this.operationIds = new ArrayList<>();
        }
        operationIdsSetter.accept(this.operationIds);
        return this;
    }

    /**
     * **参数解释**: 操作记录ID列表。可从查询操作记录列表接口获取。 **约束限制**: 最多100个ID，多个ID以逗号分隔。 **取值范围**: UUID格式，[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}。 **默认取值**: 不涉及。 
     * @return operationIds
     */
    public List<String> getOperationIds() {
        return operationIds;
    }

    public void setOperationIds(List<String> operationIds) {
        this.operationIds = operationIds;
    }

    public ListOperationsRequest withTypes(List<TypesEnum> types) {
        this.types = types;
        return this;
    }

    public ListOperationsRequest addTypesItem(TypesEnum typesItem) {
        if (this.types == null) {
            this.types = new ArrayList<>();
        }
        this.types.add(typesItem);
        return this;
    }

    public ListOperationsRequest withTypes(Consumer<List<TypesEnum>> typesSetter) {
        if (this.types == null) {
            this.types = new ArrayList<>();
        }
        typesSetter.accept(this.types);
        return this;
    }

    /**
     * **参数解释**: 操作类型列表，用于筛选指定类型的操作记录。 **约束限制**: 类型取值仅支持以下15种，多个类型以逗号分隔。 **取值范围**:  - hypernode_create：超节点创建。 - node_create：节点创建。 - hypernode_terminate：超节点删除。 - node_delete：节点删除。 - node_attach_volume：节点挂载数据盘。 - node_detach_volume：节点卸载数据盘。 - node_save_image：节点保存镜像。 - node_stop：节点关机。 - node_reboot：节点重启。 - node_redeploy：节点重部署。 - node_start：节点开机。 - node_reinstall：节点重装操作系统。 - node_reimage：节点切换操作系统。 - node_repair_acceptance：节点维修验收检查。 - resource_cleanup：租户退租资源清理。  **默认取值**: 不涉及。 
     * @return types
     */
    public List<TypesEnum> getTypes() {
        return types;
    }

    public void setTypes(List<TypesEnum> types) {
        this.types = types;
    }

    public ListOperationsRequest withStatus(List<StatusEnum> status) {
        this.status = status;
        return this;
    }

    public ListOperationsRequest addStatusItem(StatusEnum statusItem) {
        if (this.status == null) {
            this.status = new ArrayList<>();
        }
        this.status.add(statusItem);
        return this;
    }

    public ListOperationsRequest withStatus(Consumer<List<StatusEnum>> statusSetter) {
        if (this.status == null) {
            this.status = new ArrayList<>();
        }
        statusSetter.accept(this.status);
        return this;
    }

    /**
     * **参数解释**: 操作状态列表，用于筛选指定状态的操作记录。 **约束限制**: 状态取值仅支持以下4种，多个状态以逗号分隔。 **取值范围**:  - pending：等待执行。 - running：执行中。 - success：成功完成。 - fail：失败。  **默认取值**: 不涉及。 
     * @return status
     */
    public List<StatusEnum> getStatus() {
        return status;
    }

    public void setStatus(List<StatusEnum> status) {
        this.status = status;
    }

    public ListOperationsRequest withClusterId(String clusterId) {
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

    public ListOperationsRequest withLimit(Integer limit) {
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

    public ListOperationsRequest withMarker(String marker) {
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

    public ListOperationsRequest withNodeIds(List<String> nodeIds) {
        this.nodeIds = nodeIds;
        return this;
    }

    public ListOperationsRequest addNodeIdsItem(String nodeIdsItem) {
        if (this.nodeIds == null) {
            this.nodeIds = new ArrayList<>();
        }
        this.nodeIds.add(nodeIdsItem);
        return this;
    }

    public ListOperationsRequest withNodeIds(Consumer<List<String>> nodeIdsSetter) {
        if (this.nodeIds == null) {
            this.nodeIds = new ArrayList<>();
        }
        nodeIdsSetter.accept(this.nodeIds);
        return this;
    }

    /**
     * **参数解释**: 节点ID列表，用于筛选指定节点的操作记录。可从查询节点列表接口获取。 **约束限制**: 最多100个ID，多个ID以逗号分隔。 **取值范围**: UUID格式，[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}。 **默认取值**: 不涉及。 
     * @return nodeIds
     */
    public List<String> getNodeIds() {
        return nodeIds;
    }

    public void setNodeIds(List<String> nodeIds) {
        this.nodeIds = nodeIds;
    }

    public ListOperationsRequest withHypernodeIds(List<String> hypernodeIds) {
        this.hypernodeIds = hypernodeIds;
        return this;
    }

    public ListOperationsRequest addHypernodeIdsItem(String hypernodeIdsItem) {
        if (this.hypernodeIds == null) {
            this.hypernodeIds = new ArrayList<>();
        }
        this.hypernodeIds.add(hypernodeIdsItem);
        return this;
    }

    public ListOperationsRequest withHypernodeIds(Consumer<List<String>> hypernodeIdsSetter) {
        if (this.hypernodeIds == null) {
            this.hypernodeIds = new ArrayList<>();
        }
        hypernodeIdsSetter.accept(this.hypernodeIds);
        return this;
    }

    /**
     * **参数解释**: 超节点ID列表，用于筛选指定超节点的操作记录。可从查询超节点列表接口获取。 **约束限制**: 最多100个ID，多个ID以逗号分隔。 **取值范围**: UUID格式，[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}。 **默认取值**: 不涉及。 
     * @return hypernodeIds
     */
    public List<String> getHypernodeIds() {
        return hypernodeIds;
    }

    public void setHypernodeIds(List<String> hypernodeIds) {
        this.hypernodeIds = hypernodeIds;
    }

    public ListOperationsRequest withResourceScope(ResourceScopeEnum resourceScope) {
        this.resourceScope = resourceScope;
        return this;
    }

    /**
     * **参数解释**: 操作所属资源页签，用于区分超节点自身页、超节点子节点页和节点管理页的操作。 **约束限制**: 不涉及。 **取值范围**: - HYPERNODE：超节点操作。 - HYPERNODE_NODE：超节点下的节点操作。 - NODE：单节点操作（非超节点下节点）。 **默认取值**: 不涉及。 
     * @return resourceScope
     */
    public ResourceScopeEnum getResourceScope() {
        return resourceScope;
    }

    public void setResourceScope(ResourceScopeEnum resourceScope) {
        this.resourceScope = resourceScope;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListOperationsRequest that = (ListOperationsRequest) obj;
        return Objects.equals(this.batchId, that.batchId) && Objects.equals(this.operationIds, that.operationIds)
            && Objects.equals(this.types, that.types) && Objects.equals(this.status, that.status)
            && Objects.equals(this.clusterId, that.clusterId) && Objects.equals(this.limit, that.limit)
            && Objects.equals(this.marker, that.marker) && Objects.equals(this.nodeIds, that.nodeIds)
            && Objects.equals(this.hypernodeIds, that.hypernodeIds)
            && Objects.equals(this.resourceScope, that.resourceScope);
    }

    @Override
    public int hashCode() {
        return Objects
            .hash(batchId, operationIds, types, status, clusterId, limit, marker, nodeIds, hypernodeIds, resourceScope);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListOperationsRequest {\n");
        sb.append("    batchId: ").append(toIndentedString(batchId)).append("\n");
        sb.append("    operationIds: ").append(toIndentedString(operationIds)).append("\n");
        sb.append("    types: ").append(toIndentedString(types)).append("\n");
        sb.append("    status: ").append(toIndentedString(status)).append("\n");
        sb.append("    clusterId: ").append(toIndentedString(clusterId)).append("\n");
        sb.append("    limit: ").append(toIndentedString(limit)).append("\n");
        sb.append("    marker: ").append(toIndentedString(marker)).append("\n");
        sb.append("    nodeIds: ").append(toIndentedString(nodeIds)).append("\n");
        sb.append("    hypernodeIds: ").append(toIndentedString(hypernodeIds)).append("\n");
        sb.append("    resourceScope: ").append(toIndentedString(resourceScope)).append("\n");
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
