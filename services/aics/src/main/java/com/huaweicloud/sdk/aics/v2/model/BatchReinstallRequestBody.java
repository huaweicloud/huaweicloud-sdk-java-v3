package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释** : 批量重装操作系统请求体。 **约束限制** : hypernode_ids和node_ids互斥，只能选择其中一种模式。 **取值范围** : 不涉及。 **默认取值** : 不涉及。 
 */
public class BatchReinstallRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hypernode_ids")

    private List<String> hypernodeIds = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "node_ids")

    private List<String> nodeIds = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "user_data")

    private String userData;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "auto_start")

    private Boolean autoStart;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "keypair_name")

    private String keypairName;

    public BatchReinstallRequestBody withHypernodeIds(List<String> hypernodeIds) {
        this.hypernodeIds = hypernodeIds;
        return this;
    }

    public BatchReinstallRequestBody addHypernodeIdsItem(String hypernodeIdsItem) {
        if (this.hypernodeIds == null) {
            this.hypernodeIds = new ArrayList<>();
        }
        this.hypernodeIds.add(hypernodeIdsItem);
        return this;
    }

    public BatchReinstallRequestBody withHypernodeIds(Consumer<List<String>> hypernodeIdsSetter) {
        if (this.hypernodeIds == null) {
            this.hypernodeIds = new ArrayList<>();
        }
        hypernodeIdsSetter.accept(this.hypernodeIds);
        return this;
    }

    /**
     * **参数解释** : 超节点ID列表。 **约束限制** : 与node_ids互斥，最多3个超节点ID。 **取值范围** : 不涉及。 **默认取值** : 不涉及。 
     * @return hypernodeIds
     */
    public List<String> getHypernodeIds() {
        return hypernodeIds;
    }

    public void setHypernodeIds(List<String> hypernodeIds) {
        this.hypernodeIds = hypernodeIds;
    }

    public BatchReinstallRequestBody withNodeIds(List<String> nodeIds) {
        this.nodeIds = nodeIds;
        return this;
    }

    public BatchReinstallRequestBody addNodeIdsItem(String nodeIdsItem) {
        if (this.nodeIds == null) {
            this.nodeIds = new ArrayList<>();
        }
        this.nodeIds.add(nodeIdsItem);
        return this;
    }

    public BatchReinstallRequestBody withNodeIds(Consumer<List<String>> nodeIdsSetter) {
        if (this.nodeIds == null) {
            this.nodeIds = new ArrayList<>();
        }
        nodeIdsSetter.accept(this.nodeIds);
        return this;
    }

    /**
     * **参数解释** : 节点ID列表。 **约束限制** : 单次最多128个，与hypernode_ids互斥。 **取值范围** : 不涉及。 **默认取值** : 不涉及。 
     * @return nodeIds
     */
    public List<String> getNodeIds() {
        return nodeIds;
    }

    public void setNodeIds(List<String> nodeIds) {
        this.nodeIds = nodeIds;
    }

    public BatchReinstallRequestBody withUserData(String userData) {
        this.userData = userData;
        return this;
    }

    /**
     * **参数解释** : 用户数据，需要对原始信息进行Base64编码。 **约束限制** : 长度1~40960。 **取值范围** : 不涉及。 **默认取值** : 不涉及。 
     * @return userData
     */
    public String getUserData() {
        return userData;
    }

    public void setUserData(String userData) {
        this.userData = userData;
    }

    public BatchReinstallRequestBody withAutoStart(Boolean autoStart) {
        this.autoStart = autoStart;
        return this;
    }

    /**
     * **参数解释** : 是否自动启动。 **约束限制** : 不涉及。 **取值范围** :  - true - false  **默认取值** : 不涉及。 
     * @return autoStart
     */
    public Boolean getAutoStart() {
        return autoStart;
    }

    public void setAutoStart(Boolean autoStart) {
        this.autoStart = autoStart;
    }

    public BatchReinstallRequestBody withKeypairName(String keypairName) {
        this.keypairName = keypairName;
        return this;
    }

    /**
     * **参数解释** : 密钥对名称。 **约束限制** : 长度1~128。 **取值范围** : 不涉及。 **默认取值** : 不涉及。 
     * @return keypairName
     */
    public String getKeypairName() {
        return keypairName;
    }

    public void setKeypairName(String keypairName) {
        this.keypairName = keypairName;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BatchReinstallRequestBody that = (BatchReinstallRequestBody) obj;
        return Objects.equals(this.hypernodeIds, that.hypernodeIds) && Objects.equals(this.nodeIds, that.nodeIds)
            && Objects.equals(this.userData, that.userData) && Objects.equals(this.autoStart, that.autoStart)
            && Objects.equals(this.keypairName, that.keypairName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hypernodeIds, nodeIds, userData, autoStart, keypairName);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class BatchReinstallRequestBody {\n");
        sb.append("    hypernodeIds: ").append(toIndentedString(hypernodeIds)).append("\n");
        sb.append("    nodeIds: ").append(toIndentedString(nodeIds)).append("\n");
        sb.append("    userData: ").append(toIndentedString(userData)).append("\n");
        sb.append("    autoStart: ").append(toIndentedString(autoStart)).append("\n");
        sb.append("    keypairName: ").append(toIndentedString(keypairName)).append("\n");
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
