package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Request Object
 */
public class ShowWorkloadStatisticsRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "pool_name")

    private String poolName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hostip")

    private List<String> hostip = null;

    public ShowWorkloadStatisticsRequest withPoolName(String poolName) {
        this.poolName = poolName;
        return this;
    }

    /**
     * **参数解释**：作业所属的资源池。 **约束限制**：不涉及。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return poolName
     */
    public String getPoolName() {
        return poolName;
    }

    public void setPoolName(String poolName) {
        this.poolName = poolName;
    }

    public ShowWorkloadStatisticsRequest withHostip(List<String> hostip) {
        this.hostip = hostip;
        return this;
    }

    public ShowWorkloadStatisticsRequest addHostipItem(String hostipItem) {
        if (this.hostip == null) {
            this.hostip = new ArrayList<>();
        }
        this.hostip.add(hostipItem);
        return this;
    }

    public ShowWorkloadStatisticsRequest withHostip(Consumer<List<String>> hostipSetter) {
        if (this.hostip == null) {
            this.hostip = new ArrayList<>();
        }
        hostipSetter.accept(this.hostip);
        return this;
    }

    /**
     * **参数解释**：节点IP地址，用于过滤在该节点上运行的workload。支持多个IP，传递多个参数或用逗号分隔. **约束限制**：指定此参数时，不支持分页（limit/offset会被忽略）。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return hostip
     */
    public List<String> getHostip() {
        return hostip;
    }

    public void setHostip(List<String> hostip) {
        this.hostip = hostip;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ShowWorkloadStatisticsRequest that = (ShowWorkloadStatisticsRequest) obj;
        return Objects.equals(this.poolName, that.poolName) && Objects.equals(this.hostip, that.hostip);
    }

    @Override
    public int hashCode() {
        return Objects.hash(poolName, hostip);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ShowWorkloadStatisticsRequest {\n");
        sb.append("    poolName: ").append(toIndentedString(poolName)).append("\n");
        sb.append("    hostip: ").append(toIndentedString(hostip)).append("\n");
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
