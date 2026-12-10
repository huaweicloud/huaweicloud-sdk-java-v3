package com.huaweicloud.sdk.swr.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.huaweicloud.sdk.core.SdkResponse;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Response Object
 */
public class ShowInstanceArtifactManifestResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "schemaVersion")

    private Integer schemaVersion;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "mediaType")

    private String mediaType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "config")

    private ManifestDescriptor config;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "layers")

    private List<ManifestDescriptor> layers = null;

    public ShowInstanceArtifactManifestResponse withSchemaVersion(Integer schemaVersion) {
        this.schemaVersion = schemaVersion;
        return this;
    }

    /**
     * Manifest的schema版本号
     * @return schemaVersion
     */
    public Integer getSchemaVersion() {
        return schemaVersion;
    }

    public void setSchemaVersion(Integer schemaVersion) {
        this.schemaVersion = schemaVersion;
    }

    public ShowInstanceArtifactManifestResponse withMediaType(String mediaType) {
        this.mediaType = mediaType;
        return this;
    }

    /**
     * Manifest的MIME类型
     * @return mediaType
     */
    public String getMediaType() {
        return mediaType;
    }

    public void setMediaType(String mediaType) {
        this.mediaType = mediaType;
    }

    public ShowInstanceArtifactManifestResponse withConfig(ManifestDescriptor config) {
        this.config = config;
        return this;
    }

    public ShowInstanceArtifactManifestResponse withConfig(Consumer<ManifestDescriptor> configSetter) {
        if (this.config == null) {
            this.config = new ManifestDescriptor();
            configSetter.accept(this.config);
        }

        return this;
    }

    /**
     * Get config
     * @return config
     */
    public ManifestDescriptor getConfig() {
        return config;
    }

    public void setConfig(ManifestDescriptor config) {
        this.config = config;
    }

    public ShowInstanceArtifactManifestResponse withLayers(List<ManifestDescriptor> layers) {
        this.layers = layers;
        return this;
    }

    public ShowInstanceArtifactManifestResponse addLayersItem(ManifestDescriptor layersItem) {
        if (this.layers == null) {
            this.layers = new ArrayList<>();
        }
        this.layers.add(layersItem);
        return this;
    }

    public ShowInstanceArtifactManifestResponse withLayers(Consumer<List<ManifestDescriptor>> layersSetter) {
        if (this.layers == null) {
            this.layers = new ArrayList<>();
        }
        layersSetter.accept(this.layers);
        return this;
    }

    /**
     * Manifest引用的镜像层描述信息列表
     * @return layers
     */
    public List<ManifestDescriptor> getLayers() {
        return layers;
    }

    public void setLayers(List<ManifestDescriptor> layers) {
        this.layers = layers;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ShowInstanceArtifactManifestResponse that = (ShowInstanceArtifactManifestResponse) obj;
        return Objects.equals(this.schemaVersion, that.schemaVersion) && Objects.equals(this.mediaType, that.mediaType)
            && Objects.equals(this.config, that.config) && Objects.equals(this.layers, that.layers);
    }

    @Override
    public int hashCode() {
        return Objects.hash(schemaVersion, mediaType, config, layers);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ShowInstanceArtifactManifestResponse {\n");
        sb.append("    schemaVersion: ").append(toIndentedString(schemaVersion)).append("\n");
        sb.append("    mediaType: ").append(toIndentedString(mediaType)).append("\n");
        sb.append("    config: ").append(toIndentedString(config)).append("\n");
        sb.append("    layers: ").append(toIndentedString(layers)).append("\n");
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
