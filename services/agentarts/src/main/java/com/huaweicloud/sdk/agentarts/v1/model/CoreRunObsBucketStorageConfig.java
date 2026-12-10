package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * **参数解释**: OBS桶挂载配置。 **约束限制**: 不涉及。 **取值范围**: 不涉及。 **默认取值**: 不涉及。
 */
public class CoreRunObsBucketStorageConfig {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "bucket_name")

    private String bucketName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "bucket_path")

    private String bucketPath;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "mount_path")

    private String mountPath;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "read_only")

    private Boolean readOnly;

    public CoreRunObsBucketStorageConfig withBucketName(String bucketName) {
        this.bucketName = bucketName;
        return this;
    }

    /**
     * **参数解释**: OBS桶名称。 **约束限制**: 仅支持小写字母、数字、中划线（-）、英文句号（.），禁止以英文句号（.）和中划线（-）开头或结尾。必选参数。 **取值范围**: 3-63个字符。 **默认取值**: 不涉及。
     * @return bucketName
     */
    public String getBucketName() {
        return bucketName;
    }

    public void setBucketName(String bucketName) {
        this.bucketName = bucketName;
    }

    public CoreRunObsBucketStorageConfig withBucketPath(String bucketPath) {
        this.bucketPath = bucketPath;
        return this;
    }

    /**
     * **参数解释**: 桶内路径，即挂载OBS桶内的指定子路径。 **约束限制**: 可以为空，为空时挂载整个桶，若有值则必须以'/'开头，不能包含'..'。 **取值范围**: 0-1024个字符。 **默认取值**: /
     * @return bucketPath
     */
    public String getBucketPath() {
        return bucketPath;
    }

    public void setBucketPath(String bucketPath) {
        this.bucketPath = bucketPath;
    }

    public CoreRunObsBucketStorageConfig withMountPath(String mountPath) {
        this.mountPath = mountPath;
        return this;
    }

    /**
     * **参数解释**: 挂载到运行时的目录路径。 **约束限制**: 不涉及。 **取值范围**: 必须为/home, /mnt, /data, /tmp，或上述目录的子目录，不能包含'..'。不同挂载目录之间，禁止相同或存在包含关系。 **默认取值**: 不涉及。
     * @return mountPath
     */
    public String getMountPath() {
        return mountPath;
    }

    public void setMountPath(String mountPath) {
        this.mountPath = mountPath;
    }

    public CoreRunObsBucketStorageConfig withReadOnly(Boolean readOnly) {
        this.readOnly = readOnly;
        return this;
    }

    /**
     * **参数解释**: 是否以只读方式挂载。 - true：以只读方式挂载  - false：以读写方式挂载 **约束限制**: 不涉及。 **取值范围**: 不涉及。 **默认取值**: false
     * @return readOnly
     */
    public Boolean getReadOnly() {
        return readOnly;
    }

    public void setReadOnly(Boolean readOnly) {
        this.readOnly = readOnly;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CoreRunObsBucketStorageConfig that = (CoreRunObsBucketStorageConfig) obj;
        return Objects.equals(this.bucketName, that.bucketName) && Objects.equals(this.bucketPath, that.bucketPath)
            && Objects.equals(this.mountPath, that.mountPath) && Objects.equals(this.readOnly, that.readOnly);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bucketName, bucketPath, mountPath, readOnly);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CoreRunObsBucketStorageConfig {\n");
        sb.append("    bucketName: ").append(toIndentedString(bucketName)).append("\n");
        sb.append("    bucketPath: ").append(toIndentedString(bucketPath)).append("\n");
        sb.append("    mountPath: ").append(toIndentedString(mountPath)).append("\n");
        sb.append("    readOnly: ").append(toIndentedString(readOnly)).append("\n");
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
