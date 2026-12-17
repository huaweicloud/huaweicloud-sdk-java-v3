package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.huaweicloud.sdk.core.SdkResponse;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * Response Object
 */
public class ShowResourceFlavorResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "apiVersion")

    private String apiVersion;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "kind")

    private String kind;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "metadata")

    private ResourceFlavorMetadata metadata;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "spec")

    private ResourceFlavorSpec spec;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "status")

    private ResourceFlavorStatus status;

    public ShowResourceFlavorResponse withApiVersion(String apiVersion) {
        this.apiVersion = apiVersion;
        return this;
    }

    /**
     * **参数解释**：资源的API版本。 **取值范围**：可选值如下： - v1：当前资源版本为v1
     * @return apiVersion
     */
    public String getApiVersion() {
        return apiVersion;
    }

    public void setApiVersion(String apiVersion) {
        this.apiVersion = apiVersion;
    }

    public ShowResourceFlavorResponse withKind(String kind) {
        this.kind = kind;
        return this;
    }

    /**
     * **参数解释**：资源的类型。 **取值范围**：可选值如下： - ResourceFlavor：资源规格
     * @return kind
     */
    public String getKind() {
        return kind;
    }

    public void setKind(String kind) {
        this.kind = kind;
    }

    public ShowResourceFlavorResponse withMetadata(ResourceFlavorMetadata metadata) {
        this.metadata = metadata;
        return this;
    }

    public ShowResourceFlavorResponse withMetadata(Consumer<ResourceFlavorMetadata> metadataSetter) {
        if (this.metadata == null) {
            this.metadata = new ResourceFlavorMetadata();
            metadataSetter.accept(this.metadata);
        }

        return this;
    }

    /**
     * Get metadata
     * @return metadata
     */
    public ResourceFlavorMetadata getMetadata() {
        return metadata;
    }

    public void setMetadata(ResourceFlavorMetadata metadata) {
        this.metadata = metadata;
    }

    public ShowResourceFlavorResponse withSpec(ResourceFlavorSpec spec) {
        this.spec = spec;
        return this;
    }

    public ShowResourceFlavorResponse withSpec(Consumer<ResourceFlavorSpec> specSetter) {
        if (this.spec == null) {
            this.spec = new ResourceFlavorSpec();
            specSetter.accept(this.spec);
        }

        return this;
    }

    /**
     * Get spec
     * @return spec
     */
    public ResourceFlavorSpec getSpec() {
        return spec;
    }

    public void setSpec(ResourceFlavorSpec spec) {
        this.spec = spec;
    }

    public ShowResourceFlavorResponse withStatus(ResourceFlavorStatus status) {
        this.status = status;
        return this;
    }

    public ShowResourceFlavorResponse withStatus(Consumer<ResourceFlavorStatus> statusSetter) {
        if (this.status == null) {
            this.status = new ResourceFlavorStatus();
            statusSetter.accept(this.status);
        }

        return this;
    }

    /**
     * Get status
     * @return status
     */
    public ResourceFlavorStatus getStatus() {
        return status;
    }

    public void setStatus(ResourceFlavorStatus status) {
        this.status = status;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ShowResourceFlavorResponse that = (ShowResourceFlavorResponse) obj;
        return Objects.equals(this.apiVersion, that.apiVersion) && Objects.equals(this.kind, that.kind)
            && Objects.equals(this.metadata, that.metadata) && Objects.equals(this.spec, that.spec)
            && Objects.equals(this.status, that.status);
    }

    @Override
    public int hashCode() {
        return Objects.hash(apiVersion, kind, metadata, spec, status);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ShowResourceFlavorResponse {\n");
        sb.append("    apiVersion: ").append(toIndentedString(apiVersion)).append("\n");
        sb.append("    kind: ").append(toIndentedString(kind)).append("\n");
        sb.append("    metadata: ").append(toIndentedString(metadata)).append("\n");
        sb.append("    spec: ").append(toIndentedString(spec)).append("\n");
        sb.append("    status: ").append(toIndentedString(status)).append("\n");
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
