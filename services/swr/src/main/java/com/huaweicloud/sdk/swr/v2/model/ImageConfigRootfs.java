package com.huaweicloud.sdk.swr.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * ImageConfigRootfs
 */
public class ImageConfigRootfs {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "type")

    private String type;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "diff_ids")

    private List<String> diffIds = null;

    public ImageConfigRootfs withType(String type) {
        this.type = type;
        return this;
    }

    /**
     * 根文件系统的类型，当前取值为layers
     * @return type
     */
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public ImageConfigRootfs withDiffIds(List<String> diffIds) {
        this.diffIds = diffIds;
        return this;
    }

    public ImageConfigRootfs addDiffIdsItem(String diffIdsItem) {
        if (this.diffIds == null) {
            this.diffIds = new ArrayList<>();
        }
        this.diffIds.add(diffIdsItem);
        return this;
    }

    public ImageConfigRootfs withDiffIds(Consumer<List<String>> diffIdsSetter) {
        if (this.diffIds == null) {
            this.diffIds = new ArrayList<>();
        }
        diffIdsSetter.accept(this.diffIds);
        return this;
    }

    /**
     * 镜像层的摘要列表
     * @return diffIds
     */
    public List<String> getDiffIds() {
        return diffIds;
    }

    public void setDiffIds(List<String> diffIds) {
        this.diffIds = diffIds;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ImageConfigRootfs that = (ImageConfigRootfs) obj;
        return Objects.equals(this.type, that.type) && Objects.equals(this.diffIds, that.diffIds);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, diffIds);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ImageConfigRootfs {\n");
        sb.append("    type: ").append(toIndentedString(type)).append("\n");
        sb.append("    diffIds: ").append(toIndentedString(diffIds)).append("\n");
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
