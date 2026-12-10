package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * **参数解释**： 会话存储挂载配置。未配置时不提供Session临时存储。 **约束限制**： 不涉及。 **取值范围**： 不涉及。 **默认取值**： 不涉及。
 */
public class EnvironmentStorageConfigSessionStorage {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "mount_path")

    private String mountPath;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "uid")

    private Integer uid;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "gid")

    private Integer gid;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "umask")

    private String umask;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "default_permissions")

    private Boolean defaultPermissions;

    public EnvironmentStorageConfigSessionStorage withMountPath(String mountPath) {
        this.mountPath = mountPath;
        return this;
    }

    /**
     * **参数解释**： 会话存储挂载到运行时的目录路径。 **约束限制**： 一旦配置后不可关闭。必须为/home,/mnt,/data,/tmp，或上述目录的子目录。不能包含相对路径段（'.'或'..'），不同挂载目录之间，禁止相同或存在包含关系。 **取值范围**： 长度2-4000字符。 **默认取值**： 不涉及。
     * @return mountPath
     */
    public String getMountPath() {
        return mountPath;
    }

    public void setMountPath(String mountPath) {
        this.mountPath = mountPath;
    }

    public EnvironmentStorageConfigSessionStorage withUid(Integer uid) {
        this.uid = uid;
        return this;
    }

    /**
     * **参数解释**： 会话存储目录的用户ID（UID）。 **约束限制**： 不涉及。 **取值范围**： 0-65535。 **默认取值**： 不涉及。
     * minimum: 0
     * maximum: 65535
     * @return uid
     */
    public Integer getUid() {
        return uid;
    }

    public void setUid(Integer uid) {
        this.uid = uid;
    }

    public EnvironmentStorageConfigSessionStorage withGid(Integer gid) {
        this.gid = gid;
        return this;
    }

    /**
     * **参数解释**： 会话存储目录的用户组ID（GID）。 **约束限制**： 不涉及。 **取值范围**： 0-65535。 **默认取值**： 不涉及。
     * minimum: 0
     * maximum: 65535
     * @return gid
     */
    public Integer getGid() {
        return gid;
    }

    public void setGid(Integer gid) {
        this.gid = gid;
    }

    public EnvironmentStorageConfigSessionStorage withUmask(String umask) {
        this.umask = umask;
        return this;
    }

    /**
     * **参数解释**： 会话存储目录的umask权限掩码。 **约束限制**： 3-4位八进制数。 **取值范围**： 符合正则^[0-7]{3,4}$。 **默认取值**： 不涉及。
     * @return umask
     */
    public String getUmask() {
        return umask;
    }

    public void setUmask(String umask) {
        this.umask = umask;
    }

    public EnvironmentStorageConfigSessionStorage withDefaultPermissions(Boolean defaultPermissions) {
        this.defaultPermissions = defaultPermissions;
        return this;
    }

    /**
     * **参数解释**： 是否使用默认权限。 **约束限制**： 不涉及。 **取值范围**： - true：使用默认权限。 - false：不使用默认权限。 **默认取值**： 不涉及。
     * @return defaultPermissions
     */
    public Boolean getDefaultPermissions() {
        return defaultPermissions;
    }

    public void setDefaultPermissions(Boolean defaultPermissions) {
        this.defaultPermissions = defaultPermissions;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        EnvironmentStorageConfigSessionStorage that = (EnvironmentStorageConfigSessionStorage) obj;
        return Objects.equals(this.mountPath, that.mountPath) && Objects.equals(this.uid, that.uid)
            && Objects.equals(this.gid, that.gid) && Objects.equals(this.umask, that.umask)
            && Objects.equals(this.defaultPermissions, that.defaultPermissions);
    }

    @Override
    public int hashCode() {
        return Objects.hash(mountPath, uid, gid, umask, defaultPermissions);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class EnvironmentStorageConfigSessionStorage {\n");
        sb.append("    mountPath: ").append(toIndentedString(mountPath)).append("\n");
        sb.append("    uid: ").append(toIndentedString(uid)).append("\n");
        sb.append("    gid: ").append(toIndentedString(gid)).append("\n");
        sb.append("    umask: ").append(toIndentedString(umask)).append("\n");
        sb.append("    defaultPermissions: ").append(toIndentedString(defaultPermissions)).append("\n");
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
