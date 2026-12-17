package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * Request Object
 */
public class ShowResourceFlavorRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "resourceflavor_name")

    private String resourceflavorName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "pool")

    private String pool;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "nodePool")

    private String nodePool;

    public ShowResourceFlavorRequest withResourceflavorName(String resourceflavorName) {
        this.resourceflavorName = resourceflavorName;
        return this;
    }

    /**
     * **参数解释**：资源规格名称。 **约束限制**：不涉及。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return resourceflavorName
     */
    public String getResourceflavorName() {
        return resourceflavorName;
    }

    public void setResourceflavorName(String resourceflavorName) {
        this.resourceflavorName = resourceflavorName;
    }

    public ShowResourceFlavorRequest withPool(String pool) {
        this.pool = pool;
        return this;
    }

    /**
     * **参数解释**：使用该资源规格的资源池。 **约束限制**：可选。与nodePool参数配合使用，适用于A3资源规格。 **取值范围**：资源池id。 **默认取值**：不涉及。
     * @return pool
     */
    public String getPool() {
        return pool;
    }

    public void setPool(String pool) {
        this.pool = pool;
    }

    public ShowResourceFlavorRequest withNodePool(String nodePool) {
        this.nodePool = nodePool;
        return this;
    }

    /**
     * **参数解释**：使用该资源规格的节点池。 **约束限制**：可选。与pool参数配合使用，适用于A3资源规格。 **取值范围**：节点池名称。 **默认取值**：不涉及。
     * @return nodePool
     */
    public String getNodePool() {
        return nodePool;
    }

    public void setNodePool(String nodePool) {
        this.nodePool = nodePool;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ShowResourceFlavorRequest that = (ShowResourceFlavorRequest) obj;
        return Objects.equals(this.resourceflavorName, that.resourceflavorName) && Objects.equals(this.pool, that.pool)
            && Objects.equals(this.nodePool, that.nodePool);
    }

    @Override
    public int hashCode() {
        return Objects.hash(resourceflavorName, pool, nodePool);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ShowResourceFlavorRequest {\n");
        sb.append("    resourceflavorName: ").append(toIndentedString(resourceflavorName)).append("\n");
        sb.append("    pool: ").append(toIndentedString(pool)).append("\n");
        sb.append("    nodePool: ").append(toIndentedString(nodePool)).append("\n");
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
