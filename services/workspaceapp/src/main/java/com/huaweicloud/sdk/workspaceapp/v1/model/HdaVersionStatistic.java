package com.huaweicloud.sdk.workspaceapp.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * HDA版本统计信息。
 */
public class HdaVersionStatistic {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "agent_version")

    private String agentVersion;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "os_type")

    private String osType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "server_count")

    private Long serverCount;

    public HdaVersionStatistic withAgentVersion(String agentVersion) {
        this.agentVersion = agentVersion;
        return this;
    }

    /**
     * HDA版本号。
     * @return agentVersion
     */
    public String getAgentVersion() {
        return agentVersion;
    }

    public void setAgentVersion(String agentVersion) {
        this.agentVersion = agentVersion;
    }

    public HdaVersionStatistic withOsType(String osType) {
        this.osType = osType;
        return this;
    }

    /**
     * 操作系统类型： * `Windows` - Windows操作系统 * `Linux` - Linux操作系统
     * @return osType
     */
    public String getOsType() {
        return osType;
    }

    public void setOsType(String osType) {
        this.osType = osType;
    }

    public HdaVersionStatistic withServerCount(Long serverCount) {
        this.serverCount = serverCount;
        return this;
    }

    /**
     * 该版本下的云应用服务器数量。
     * @return serverCount
     */
    public Long getServerCount() {
        return serverCount;
    }

    public void setServerCount(Long serverCount) {
        this.serverCount = serverCount;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        HdaVersionStatistic that = (HdaVersionStatistic) obj;
        return Objects.equals(this.agentVersion, that.agentVersion) && Objects.equals(this.osType, that.osType)
            && Objects.equals(this.serverCount, that.serverCount);
    }

    @Override
    public int hashCode() {
        return Objects.hash(agentVersion, osType, serverCount);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class HdaVersionStatistic {\n");
        sb.append("    agentVersion: ").append(toIndentedString(agentVersion)).append("\n");
        sb.append("    osType: ").append(toIndentedString(osType)).append("\n");
        sb.append("    serverCount: ").append(toIndentedString(serverCount)).append("\n");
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
