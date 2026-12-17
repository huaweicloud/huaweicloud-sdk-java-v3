package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.huaweicloud.sdk.core.SdkResponse;

import java.util.Objects;

/**
 * Response Object
 */
public class ShowInferServiceExecutionResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "endpoint")

    private String endpoint;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "pod_name")

    private String podName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "pod_status")

    private String podStatus;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "container_name")

    private String containerName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "namespace")

    private String namespace;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cluster_token")

    private String clusterToken;

    public ShowInferServiceExecutionResponse withEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    /**
     * **参数解释：** 资源池api-server地址。 **取值范围：** 不涉及。
     * @return endpoint
     */
    public String getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(String endpoint) {
        this.endpoint = endpoint;
    }

    public ShowInferServiceExecutionResponse withPodName(String podName) {
        this.podName = podName;
        return this;
    }

    /**
     * **参数解释：** 待登录的容器名。 **取值范围：** 不涉及。
     * @return podName
     */
    public String getPodName() {
        return podName;
    }

    public void setPodName(String podName) {
        this.podName = podName;
    }

    public ShowInferServiceExecutionResponse withPodStatus(String podStatus) {
        this.podStatus = podStatus;
        return this;
    }

    /**
     * **参数解释：** pod状态。 **取值范围：** 不涉及。
     * @return podStatus
     */
    public String getPodStatus() {
        return podStatus;
    }

    public void setPodStatus(String podStatus) {
        this.podStatus = podStatus;
    }

    public ShowInferServiceExecutionResponse withContainerName(String containerName) {
        this.containerName = containerName;
        return this;
    }

    /**
     * **参数解释：** 待登录的容器名。 **取值范围：** 不涉及。
     * @return containerName
     */
    public String getContainerName() {
        return containerName;
    }

    public void setContainerName(String containerName) {
        this.containerName = containerName;
    }

    public ShowInferServiceExecutionResponse withNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }

    /**
     * **参数解释：** pod所在的namespace。 **取值范围：** 不涉及。
     * @return namespace
     */
    public String getNamespace() {
        return namespace;
    }

    public void setNamespace(String namespace) {
        this.namespace = namespace;
    }

    public ShowInferServiceExecutionResponse withClusterToken(String clusterToken) {
        this.clusterToken = clusterToken;
        return this;
    }

    /**
     * **参数解释：** 集群所属租户token。 **取值范围：** 不涉及。
     * @return clusterToken
     */
    public String getClusterToken() {
        return clusterToken;
    }

    public void setClusterToken(String clusterToken) {
        this.clusterToken = clusterToken;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ShowInferServiceExecutionResponse that = (ShowInferServiceExecutionResponse) obj;
        return Objects.equals(this.endpoint, that.endpoint) && Objects.equals(this.podName, that.podName)
            && Objects.equals(this.podStatus, that.podStatus) && Objects.equals(this.containerName, that.containerName)
            && Objects.equals(this.namespace, that.namespace) && Objects.equals(this.clusterToken, that.clusterToken);
    }

    @Override
    public int hashCode() {
        return Objects.hash(endpoint, podName, podStatus, containerName, namespace, clusterToken);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ShowInferServiceExecutionResponse {\n");
        sb.append("    endpoint: ").append(toIndentedString(endpoint)).append("\n");
        sb.append("    podName: ").append(toIndentedString(podName)).append("\n");
        sb.append("    podStatus: ").append(toIndentedString(podStatus)).append("\n");
        sb.append("    containerName: ").append(toIndentedString(containerName)).append("\n");
        sb.append("    namespace: ").append(toIndentedString(namespace)).append("\n");
        sb.append("    clusterToken: ").append(toIndentedString(clusterToken)).append("\n");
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
