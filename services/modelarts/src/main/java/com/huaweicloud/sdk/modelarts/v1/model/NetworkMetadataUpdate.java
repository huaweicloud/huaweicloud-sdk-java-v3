package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * 更新网络资源时的metadata信息。
 */
public class NetworkMetadataUpdate {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "annotations")

    private NetworkMetadataAnnotations annotations;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "labels")

    private NetworkUpdateLabels labels;

    public NetworkMetadataUpdate withAnnotations(NetworkMetadataAnnotations annotations) {
        this.annotations = annotations;
        return this;
    }

    public NetworkMetadataUpdate withAnnotations(Consumer<NetworkMetadataAnnotations> annotationsSetter) {
        if (this.annotations == null) {
            this.annotations = new NetworkMetadataAnnotations();
            annotationsSetter.accept(this.annotations);
        }

        return this;
    }

    /**
     * Get annotations
     * @return annotations
     */
    public NetworkMetadataAnnotations getAnnotations() {
        return annotations;
    }

    public void setAnnotations(NetworkMetadataAnnotations annotations) {
        this.annotations = annotations;
    }

    public NetworkMetadataUpdate withLabels(NetworkUpdateLabels labels) {
        this.labels = labels;
        return this;
    }

    public NetworkMetadataUpdate withLabels(Consumer<NetworkUpdateLabels> labelsSetter) {
        if (this.labels == null) {
            this.labels = new NetworkUpdateLabels();
            labelsSetter.accept(this.labels);
        }

        return this;
    }

    /**
     * Get labels
     * @return labels
     */
    public NetworkUpdateLabels getLabels() {
        return labels;
    }

    public void setLabels(NetworkUpdateLabels labels) {
        this.labels = labels;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NetworkMetadataUpdate that = (NetworkMetadataUpdate) obj;
        return Objects.equals(this.annotations, that.annotations) && Objects.equals(this.labels, that.labels);
    }

    @Override
    public int hashCode() {
        return Objects.hash(annotations, labels);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class NetworkMetadataUpdate {\n");
        sb.append("    annotations: ").append(toIndentedString(annotations)).append("\n");
        sb.append("    labels: ").append(toIndentedString(labels)).append("\n");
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
