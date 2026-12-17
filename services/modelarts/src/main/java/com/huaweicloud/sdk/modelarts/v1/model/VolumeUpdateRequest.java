package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 数据存储更新请求体
 */
public class VolumeUpdateRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "mount_options")

    private List<String> mountOptions = null;

    public VolumeUpdateRequest withMountOptions(List<String> mountOptions) {
        this.mountOptions = mountOptions;
        return this;
    }

    public VolumeUpdateRequest addMountOptionsItem(String mountOptionsItem) {
        if (this.mountOptions == null) {
            this.mountOptions = new ArrayList<>();
        }
        this.mountOptions.add(mountOptionsItem);
        return this;
    }

    public VolumeUpdateRequest withMountOptions(Consumer<List<String>> mountOptionsSetter) {
        if (this.mountOptions == null) {
            this.mountOptions = new ArrayList<>();
        }
        mountOptionsSetter.accept(this.mountOptions);
        return this;
    }

    /**
     * **参数解释**：挂载参数列表。 **约束限制**：相同文件系统（OBS桶/并行文件系统/SFS Turbo）的工作目录挂载和扩展存储挂载点，挂载参数必须一致 **取值范围**：不涉及。 **默认取值**：空。
     * @return mountOptions
     */
    public List<String> getMountOptions() {
        return mountOptions;
    }

    public void setMountOptions(List<String> mountOptions) {
        this.mountOptions = mountOptions;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        VolumeUpdateRequest that = (VolumeUpdateRequest) obj;
        return Objects.equals(this.mountOptions, that.mountOptions);
    }

    @Override
    public int hashCode() {
        return Objects.hash(mountOptions);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class VolumeUpdateRequest {\n");
        sb.append("    mountOptions: ").append(toIndentedString(mountOptions)).append("\n");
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
