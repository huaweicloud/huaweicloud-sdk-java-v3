package com.huaweicloud.sdk.cce.v3.model;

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
 * 
 */
public class NodePoolStatus {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "currentNode")

    private Integer currentNode;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "creatingNode")

    private Integer creatingNode;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "deletingNode")

    private Integer deletingNode;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "activeNode")

    private Integer activeNode;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "repairingNode")

    private Integer repairingNode;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "repairFailedNode")

    private Integer repairFailedNode;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "configurationSyncedNodeCount")

    private Integer configurationSyncedNodeCount;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "postPaidNodeCount")

    private Integer postPaidNodeCount;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "prePaidNodeCount")

    private Integer prePaidNodeCount;

    /**
     * 节点池状态。 - 空值：可用（节点池当前节点数已达到预期，且无伸缩中的节点） - Synchronizing：伸缩中（节点池当前节点数未达到预期，且无伸缩中的节点） - Synchronized：伸缩等待中（节点池当前节点数未达到预期，或者存在伸缩中的节点） - SoldOut：节点池当前不可扩容（兼容字段，标记节点池资源售罄、资源配额不足等不可扩容状态） > 上述节点池状态已废弃，仅兼容保留，不建议使用，替代感知方式如下： > - 节点池扩缩状态：可通过currentNode/creatingNode/deletingNode节点状态统计信息，精确感知当前节点池扩缩状态。 > - 节点池可扩容状态：可通过conditions感知节点池详细状态，其中\"Scalable\"可替代SoldOut语义。 - Deleting：删除中 - Error：错误 
     */
    public static final class PhaseEnum {

        /**
         * Enum SYNCHRONIZING for value: "Synchronizing"
         */
        public static final PhaseEnum SYNCHRONIZING = new PhaseEnum("Synchronizing");

        /**
         * Enum SYNCHRONIZED for value: "Synchronized"
         */
        public static final PhaseEnum SYNCHRONIZED = new PhaseEnum("Synchronized");

        /**
         * Enum SOLDOUT for value: "SoldOut"
         */
        public static final PhaseEnum SOLDOUT = new PhaseEnum("SoldOut");

        /**
         * Enum DELETING for value: "Deleting"
         */
        public static final PhaseEnum DELETING = new PhaseEnum("Deleting");

        /**
         * Enum ERROR for value: "Error"
         */
        public static final PhaseEnum ERROR = new PhaseEnum("Error");

        private static final Map<String, PhaseEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, PhaseEnum> createStaticFields() {
            Map<String, PhaseEnum> map = new HashMap<>();
            map.put("Synchronizing", SYNCHRONIZING);
            map.put("Synchronized", SYNCHRONIZED);
            map.put("SoldOut", SOLDOUT);
            map.put("Deleting", DELETING);
            map.put("Error", ERROR);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        PhaseEnum(String value) {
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
        public static PhaseEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new PhaseEnum(value));
        }

        public static PhaseEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof PhaseEnum) {
                return this.value.equals(((PhaseEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "phase")

    private PhaseEnum phase;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "jobId")

    private String jobId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "conditions")

    private List<NodePoolCondition> conditions = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "scaleGroupStatuses")

    private List<ScaleGroupStatus> scaleGroupStatuses = null;

    public NodePoolStatus withCurrentNode(Integer currentNode) {
        this.currentNode = currentNode;
        return this;
    }

    /**
     * 当前节点池中所有节点数量（不含删除中的节点）。
     * @return currentNode
     */
    public Integer getCurrentNode() {
        return currentNode;
    }

    public void setCurrentNode(Integer currentNode) {
        this.currentNode = currentNode;
    }

    public NodePoolStatus withCreatingNode(Integer creatingNode) {
        this.creatingNode = creatingNode;
        return this;
    }

    /**
     * 当前节点池中处于创建流程中的节点数量。
     * @return creatingNode
     */
    public Integer getCreatingNode() {
        return creatingNode;
    }

    public void setCreatingNode(Integer creatingNode) {
        this.creatingNode = creatingNode;
    }

    public NodePoolStatus withDeletingNode(Integer deletingNode) {
        this.deletingNode = deletingNode;
        return this;
    }

    /**
     * 当前节点池中删除中的节点数量。
     * @return deletingNode
     */
    public Integer getDeletingNode() {
        return deletingNode;
    }

    public void setDeletingNode(Integer deletingNode) {
        this.deletingNode = deletingNode;
    }

    public NodePoolStatus withActiveNode(Integer activeNode) {
        this.activeNode = activeNode;
        return this;
    }

    /**
     * **参数解释**： 当前节点池中就绪的节点数量。 **取值范围**： 不涉及 **默认取值**： 不涉及
     * @return activeNode
     */
    public Integer getActiveNode() {
        return activeNode;
    }

    public void setActiveNode(Integer activeNode) {
        this.activeNode = activeNode;
    }

    public NodePoolStatus withRepairingNode(Integer repairingNode) {
        this.repairingNode = repairingNode;
        return this;
    }

    /**
     * **参数解释**： 当前节点池中修复中的节点数量。 **约束限制**： 不涉及 **取值范围**： 不涉及 **默认取值**： 不涉及
     * @return repairingNode
     */
    public Integer getRepairingNode() {
        return repairingNode;
    }

    public void setRepairingNode(Integer repairingNode) {
        this.repairingNode = repairingNode;
    }

    public NodePoolStatus withRepairFailedNode(Integer repairFailedNode) {
        this.repairFailedNode = repairFailedNode;
        return this;
    }

    /**
     * **参数解释**： 当前节点池中修复失败的节点数量。 **约束限制**： 不涉及 **取值范围**： 不涉及 **默认取值**： 不涉及
     * @return repairFailedNode
     */
    public Integer getRepairFailedNode() {
        return repairFailedNode;
    }

    public void setRepairFailedNode(Integer repairFailedNode) {
        this.repairFailedNode = repairFailedNode;
    }

    public NodePoolStatus withConfigurationSyncedNodeCount(Integer configurationSyncedNodeCount) {
        this.configurationSyncedNodeCount = configurationSyncedNodeCount;
        return this;
    }

    /**
     * **参数解释** 当前节点池中已经同步了节点池配置参数的节点数量。 **约束限制**： 不涉及 **取值范围**： 不涉及 **默认取值**： 不涉及
     * @return configurationSyncedNodeCount
     */
    public Integer getConfigurationSyncedNodeCount() {
        return configurationSyncedNodeCount;
    }

    public void setConfigurationSyncedNodeCount(Integer configurationSyncedNodeCount) {
        this.configurationSyncedNodeCount = configurationSyncedNodeCount;
    }

    public NodePoolStatus withPostPaidNodeCount(Integer postPaidNodeCount) {
        this.postPaidNodeCount = postPaidNodeCount;
        return this;
    }

    /**
     * **参数解释**： 节点池中按需计费模式的节点数量。 **约束限制**： 删除中的节点不计入该统计。 **取值范围**： 不涉及 **默认取值**： 不涉及
     * @return postPaidNodeCount
     */
    public Integer getPostPaidNodeCount() {
        return postPaidNodeCount;
    }

    public void setPostPaidNodeCount(Integer postPaidNodeCount) {
        this.postPaidNodeCount = postPaidNodeCount;
    }

    public NodePoolStatus withPrePaidNodeCount(Integer prePaidNodeCount) {
        this.prePaidNodeCount = prePaidNodeCount;
        return this;
    }

    /**
     * **参数解释**： 节点池中包周期计费模式的节点数量。 **约束限制**： 删除中的节点不计入该统计。 **取值范围**： 不涉及 **默认取值**： 不涉及
     * @return prePaidNodeCount
     */
    public Integer getPrePaidNodeCount() {
        return prePaidNodeCount;
    }

    public void setPrePaidNodeCount(Integer prePaidNodeCount) {
        this.prePaidNodeCount = prePaidNodeCount;
    }

    public NodePoolStatus withPhase(PhaseEnum phase) {
        this.phase = phase;
        return this;
    }

    /**
     * 节点池状态。 - 空值：可用（节点池当前节点数已达到预期，且无伸缩中的节点） - Synchronizing：伸缩中（节点池当前节点数未达到预期，且无伸缩中的节点） - Synchronized：伸缩等待中（节点池当前节点数未达到预期，或者存在伸缩中的节点） - SoldOut：节点池当前不可扩容（兼容字段，标记节点池资源售罄、资源配额不足等不可扩容状态） > 上述节点池状态已废弃，仅兼容保留，不建议使用，替代感知方式如下： > - 节点池扩缩状态：可通过currentNode/creatingNode/deletingNode节点状态统计信息，精确感知当前节点池扩缩状态。 > - 节点池可扩容状态：可通过conditions感知节点池详细状态，其中\"Scalable\"可替代SoldOut语义。 - Deleting：删除中 - Error：错误 
     * @return phase
     */
    public PhaseEnum getPhase() {
        return phase;
    }

    public void setPhase(PhaseEnum phase) {
        this.phase = phase;
    }

    public NodePoolStatus withJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }

    /**
     * 对节点池执行操作时的 JobID。
     * @return jobId
     */
    public String getJobId() {
        return jobId;
    }

    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    public NodePoolStatus withConditions(List<NodePoolCondition> conditions) {
        this.conditions = conditions;
        return this;
    }

    public NodePoolStatus addConditionsItem(NodePoolCondition conditionsItem) {
        if (this.conditions == null) {
            this.conditions = new ArrayList<>();
        }
        this.conditions.add(conditionsItem);
        return this;
    }

    public NodePoolStatus withConditions(Consumer<List<NodePoolCondition>> conditionsSetter) {
        if (this.conditions == null) {
            this.conditions = new ArrayList<>();
        }
        conditionsSetter.accept(this.conditions);
        return this;
    }

    /**
     * 节点池当前详细状态列表，详情参见Condition类型定义。 
     * @return conditions
     */
    public List<NodePoolCondition> getConditions() {
        return conditions;
    }

    public void setConditions(List<NodePoolCondition> conditions) {
        this.conditions = conditions;
    }

    public NodePoolStatus withScaleGroupStatuses(List<ScaleGroupStatus> scaleGroupStatuses) {
        this.scaleGroupStatuses = scaleGroupStatuses;
        return this;
    }

    public NodePoolStatus addScaleGroupStatusesItem(ScaleGroupStatus scaleGroupStatusesItem) {
        if (this.scaleGroupStatuses == null) {
            this.scaleGroupStatuses = new ArrayList<>();
        }
        this.scaleGroupStatuses.add(scaleGroupStatusesItem);
        return this;
    }

    public NodePoolStatus withScaleGroupStatuses(Consumer<List<ScaleGroupStatus>> scaleGroupStatusesSetter) {
        if (this.scaleGroupStatuses == null) {
            this.scaleGroupStatuses = new ArrayList<>();
        }
        scaleGroupStatusesSetter.accept(this.scaleGroupStatuses);
        return this;
    }

    /**
     * 伸缩组当前详细状态信息，详情参见ScaleGroupStatus类型定义
     * @return scaleGroupStatuses
     */
    public List<ScaleGroupStatus> getScaleGroupStatuses() {
        return scaleGroupStatuses;
    }

    public void setScaleGroupStatuses(List<ScaleGroupStatus> scaleGroupStatuses) {
        this.scaleGroupStatuses = scaleGroupStatuses;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NodePoolStatus that = (NodePoolStatus) obj;
        return Objects.equals(this.currentNode, that.currentNode)
            && Objects.equals(this.creatingNode, that.creatingNode)
            && Objects.equals(this.deletingNode, that.deletingNode) && Objects.equals(this.activeNode, that.activeNode)
            && Objects.equals(this.repairingNode, that.repairingNode)
            && Objects.equals(this.repairFailedNode, that.repairFailedNode)
            && Objects.equals(this.configurationSyncedNodeCount, that.configurationSyncedNodeCount)
            && Objects.equals(this.postPaidNodeCount, that.postPaidNodeCount)
            && Objects.equals(this.prePaidNodeCount, that.prePaidNodeCount) && Objects.equals(this.phase, that.phase)
            && Objects.equals(this.jobId, that.jobId) && Objects.equals(this.conditions, that.conditions)
            && Objects.equals(this.scaleGroupStatuses, that.scaleGroupStatuses);
    }

    @Override
    public int hashCode() {
        return Objects.hash(currentNode,
            creatingNode,
            deletingNode,
            activeNode,
            repairingNode,
            repairFailedNode,
            configurationSyncedNodeCount,
            postPaidNodeCount,
            prePaidNodeCount,
            phase,
            jobId,
            conditions,
            scaleGroupStatuses);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class NodePoolStatus {\n");
        sb.append("    currentNode: ").append(toIndentedString(currentNode)).append("\n");
        sb.append("    creatingNode: ").append(toIndentedString(creatingNode)).append("\n");
        sb.append("    deletingNode: ").append(toIndentedString(deletingNode)).append("\n");
        sb.append("    activeNode: ").append(toIndentedString(activeNode)).append("\n");
        sb.append("    repairingNode: ").append(toIndentedString(repairingNode)).append("\n");
        sb.append("    repairFailedNode: ").append(toIndentedString(repairFailedNode)).append("\n");
        sb.append("    configurationSyncedNodeCount: ")
            .append(toIndentedString(configurationSyncedNodeCount))
            .append("\n");
        sb.append("    postPaidNodeCount: ").append(toIndentedString(postPaidNodeCount)).append("\n");
        sb.append("    prePaidNodeCount: ").append(toIndentedString(prePaidNodeCount)).append("\n");
        sb.append("    phase: ").append(toIndentedString(phase)).append("\n");
        sb.append("    jobId: ").append(toIndentedString(jobId)).append("\n");
        sb.append("    conditions: ").append(toIndentedString(conditions)).append("\n");
        sb.append("    scaleGroupStatuses: ").append(toIndentedString(scaleGroupStatuses)).append("\n");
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
