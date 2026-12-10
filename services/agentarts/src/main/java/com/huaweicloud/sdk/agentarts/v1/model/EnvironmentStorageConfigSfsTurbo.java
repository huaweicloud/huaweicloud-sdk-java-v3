package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.UUID;

/**
 * EnvironmentStorageConfigSfsTurbo
 */
public class EnvironmentStorageConfigSfsTurbo {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "sfs_turbo_id")

    private UUID sfsTurboId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "sfs_path")

    private String sfsPath;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "user_id")

    private Long userId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "group_id")

    private Long groupId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "mount_path")

    private String mountPath;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "read_only")

    private Boolean readOnly;

    public EnvironmentStorageConfigSfsTurbo withSfsTurboId(UUID sfsTurboId) {
        this.sfsTurboId = sfsTurboId;
        return this;
    }

    /**
     * **参数解释**： SFSTurbo实例ID。可以通过SFSTurbo控制台或SFS查询接口获取。 **约束限制**： 不涉及。 **取值范围**： 匹配标准的UUID格式（8-4-4-4-12的十六进制数字串，由连字符分隔），例如0451ff49-3c47-4049-851c-51c23fe7fe69。 **默认取值**： 不涉及。
     * @return sfsTurboId
     */
    public UUID getSfsTurboId() {
        return sfsTurboId;
    }

    public void setSfsTurboId(UUID sfsTurboId) {
        this.sfsTurboId = sfsTurboId;
    }

    public EnvironmentStorageConfigSfsTurbo withSfsPath(String sfsPath) {
        this.sfsPath = sfsPath;
        return this;
    }

    /**
     * **参数解释**： SFSTurbo存储的目录路径。 **约束限制**： 若有值则必须以'/'开头，不能包含'..'。 **取值范围**： 长度为0-4096个字符。 **默认取值**： /
     * @return sfsPath
     */
    public String getSfsPath() {
        return sfsPath;
    }

    public void setSfsPath(String sfsPath) {
        this.sfsPath = sfsPath;
    }

    public EnvironmentStorageConfigSfsTurbo withUserId(Long userId) {
        this.userId = userId;
        return this;
    }

    /**
     * **参数解释**： 挂载目录的用户ID（UID）。 **约束限制**： 不涉及。 **取值范围**： 0-4294967295。 **默认取值**： 1000
     * minimum: 0
     * maximum: 4294967295
     * @return userId
     */
    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public EnvironmentStorageConfigSfsTurbo withGroupId(Long groupId) {
        this.groupId = groupId;
        return this;
    }

    /**
     * **参数解释**： 挂载目录的用户组ID（GID）。 **约束限制**： 不涉及。 **取值范围**： 0-4294967295。 **默认取值**： 1000
     * minimum: 0
     * maximum: 4294967295
     * @return groupId
     */
    public Long getGroupId() {
        return groupId;
    }

    public void setGroupId(Long groupId) {
        this.groupId = groupId;
    }

    public EnvironmentStorageConfigSfsTurbo withMountPath(String mountPath) {
        this.mountPath = mountPath;
        return this;
    }

    /**
     * **参数解释**： 挂载到运行时的目录路径。 **约束限制**： 不同挂载目录之间，禁止相同或存在包含关系。 **取值范围**： 必须为/home,/mnt,/data,/tmp，或上述目录的子目录，不能包含'..'。 **默认取值**： 不涉及。
     * @return mountPath
     */
    public String getMountPath() {
        return mountPath;
    }

    public void setMountPath(String mountPath) {
        this.mountPath = mountPath;
    }

    public EnvironmentStorageConfigSfsTurbo withReadOnly(Boolean readOnly) {
        this.readOnly = readOnly;
        return this;
    }

    /**
     * **参数解释**： 是否以只读方式挂载。 **约束限制**： 不涉及。 **取值范围**： - true：以只读方式挂载。 - false：以读写方式挂载。 **默认取值**： false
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
        EnvironmentStorageConfigSfsTurbo that = (EnvironmentStorageConfigSfsTurbo) obj;
        return Objects.equals(this.sfsTurboId, that.sfsTurboId) && Objects.equals(this.sfsPath, that.sfsPath)
            && Objects.equals(this.userId, that.userId) && Objects.equals(this.groupId, that.groupId)
            && Objects.equals(this.mountPath, that.mountPath) && Objects.equals(this.readOnly, that.readOnly);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sfsTurboId, sfsPath, userId, groupId, mountPath, readOnly);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class EnvironmentStorageConfigSfsTurbo {\n");
        sb.append("    sfsTurboId: ").append(toIndentedString(sfsTurboId)).append("\n");
        sb.append("    sfsPath: ").append(toIndentedString(sfsPath)).append("\n");
        sb.append("    userId: ").append(toIndentedString(userId)).append("\n");
        sb.append("    groupId: ").append(toIndentedString(groupId)).append("\n");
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
