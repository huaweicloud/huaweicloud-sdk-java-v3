package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * UpdateNodeMetadataRequestBody
 */
public class UpdateNodeMetadataRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "metadata")

    private List<Metadata> metadata = null;

    public UpdateNodeMetadataRequestBody withMetadata(List<Metadata> metadata) {
        this.metadata = metadata;
        return this;
    }

    public UpdateNodeMetadataRequestBody addMetadataItem(Metadata metadataItem) {
        if (this.metadata == null) {
            this.metadata = new ArrayList<>();
        }
        this.metadata.add(metadataItem);
        return this;
    }

    public UpdateNodeMetadataRequestBody withMetadata(Consumer<List<Metadata>> metadataSetter) {
        if (this.metadata == null) {
            this.metadata = new ArrayList<>();
        }
        metadataSetter.accept(this.metadata);
        return this;
    }

    /**
     * **参数解释**: 节点元数据。 **约束限制**: 不允许传入重复key、系统保留key或以_sys_开头的key。 **取值范围**: 元数据数量为1-10。 **默认取值**: 不涉及。 
     * @return metadata
     */
    public List<Metadata> getMetadata() {
        return metadata;
    }

    public void setMetadata(List<Metadata> metadata) {
        this.metadata = metadata;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UpdateNodeMetadataRequestBody that = (UpdateNodeMetadataRequestBody) obj;
        return Objects.equals(this.metadata, that.metadata);
    }

    @Override
    public int hashCode() {
        return Objects.hash(metadata);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UpdateNodeMetadataRequestBody {\n");
        sb.append("    metadata: ").append(toIndentedString(metadata)).append("\n");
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
