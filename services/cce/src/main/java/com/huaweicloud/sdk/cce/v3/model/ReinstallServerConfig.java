package com.huaweicloud.sdk.cce.v3.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 节点重装场景服务器配置
 */
public class ReinstallServerConfig {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "userTags")

    private List<UserTag> userTags = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enabledCESMonitoring")

    private Boolean enabledCESMonitoring;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "rootVolume")

    private ReinstallVolumeSpec rootVolume;

    public ReinstallServerConfig withUserTags(List<UserTag> userTags) {
        this.userTags = userTags;
        return this;
    }

    public ReinstallServerConfig addUserTagsItem(UserTag userTagsItem) {
        if (this.userTags == null) {
            this.userTags = new ArrayList<>();
        }
        this.userTags.add(userTagsItem);
        return this;
    }

    public ReinstallServerConfig withUserTags(Consumer<List<UserTag>> userTagsSetter) {
        if (this.userTags == null) {
            this.userTags = new ArrayList<>();
        }
        userTagsSetter.accept(this.userTags);
        return this;
    }

    /**
     * **参数解释**： 云服务器标签（资源标签），键必须唯一，CCE支持的最大用户自定义标签数量依region而定，自定义标签数上限为8个。 **约束限制**： 不涉及 
     * @return userTags
     */
    public List<UserTag> getUserTags() {
        return userTags;
    }

    public void setUserTags(List<UserTag> userTags) {
        this.userTags = userTags;
    }

    public ReinstallServerConfig withEnabledCESMonitoring(Boolean enabledCESMonitoring) {
        this.enabledCESMonitoring = enabledCESMonitoring;
        return this;
    }

    /**
     * **参数解释**： 是否开启云监控（CES）。开启后，节点安装完成时将自动安装 CES Agent，用户可在 CES 控制台查看主机监控指标和告警。  **约束限制**： - 该配置仅在镜像已内置 UniAgent 时生效。部分公共镜像已内置，[例如 Huawei Cloud EulerOS 2.0、Ubuntu 22.04 等，](tag:hws,hws_hk)私有镜像需用户自行内置。 - 对于自定义节点池，重置或纳管节点时该参数不生效，节点将自动继承节点池配置中的对应设置。  **取值范围**： - true：开启 CES 监控 - false：关闭 CES 监控  **默认取值**： false
     * @return enabledCESMonitoring
     */
    public Boolean getEnabledCESMonitoring() {
        return enabledCESMonitoring;
    }

    public void setEnabledCESMonitoring(Boolean enabledCESMonitoring) {
        this.enabledCESMonitoring = enabledCESMonitoring;
    }

    public ReinstallServerConfig withRootVolume(ReinstallVolumeSpec rootVolume) {
        this.rootVolume = rootVolume;
        return this;
    }

    public ReinstallServerConfig withRootVolume(Consumer<ReinstallVolumeSpec> rootVolumeSetter) {
        if (this.rootVolume == null) {
            this.rootVolume = new ReinstallVolumeSpec();
            rootVolumeSetter.accept(this.rootVolume);
        }

        return this;
    }

    /**
     * Get rootVolume
     * @return rootVolume
     */
    public ReinstallVolumeSpec getRootVolume() {
        return rootVolume;
    }

    public void setRootVolume(ReinstallVolumeSpec rootVolume) {
        this.rootVolume = rootVolume;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ReinstallServerConfig that = (ReinstallServerConfig) obj;
        return Objects.equals(this.userTags, that.userTags)
            && Objects.equals(this.enabledCESMonitoring, that.enabledCESMonitoring)
            && Objects.equals(this.rootVolume, that.rootVolume);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userTags, enabledCESMonitoring, rootVolume);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ReinstallServerConfig {\n");
        sb.append("    userTags: ").append(toIndentedString(userTags)).append("\n");
        sb.append("    enabledCESMonitoring: ").append(toIndentedString(enabledCESMonitoring)).append("\n");
        sb.append("    rootVolume: ").append(toIndentedString(rootVolume)).append("\n");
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
