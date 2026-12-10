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
public class ShowRepoTagConfigResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "architecture")

    private String architecture;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "config")

    private ImageContainerConfig config;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "container")

    private String container;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "container_config")

    private ImageContainerConfig containerConfig;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "created")

    private String created;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "docker_version")

    private String dockerVersion;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "history")

    private List<ImageConfigHistory> history = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "os")

    private String os;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "rootfs")

    private ImageConfigRootfs rootfs;

    public ShowRepoTagConfigResponse withArchitecture(String architecture) {
        this.architecture = architecture;
        return this;
    }

    /**
     * 镜像的CPU架构
     * @return architecture
     */
    public String getArchitecture() {
        return architecture;
    }

    public void setArchitecture(String architecture) {
        this.architecture = architecture;
    }

    public ShowRepoTagConfigResponse withConfig(ImageContainerConfig config) {
        this.config = config;
        return this;
    }

    public ShowRepoTagConfigResponse withConfig(Consumer<ImageContainerConfig> configSetter) {
        if (this.config == null) {
            this.config = new ImageContainerConfig();
            configSetter.accept(this.config);
        }

        return this;
    }

    /**
     * Get config
     * @return config
     */
    public ImageContainerConfig getConfig() {
        return config;
    }

    public void setConfig(ImageContainerConfig config) {
        this.config = config;
    }

    public ShowRepoTagConfigResponse withContainer(String container) {
        this.container = container;
        return this;
    }

    /**
     * 创建镜像的容器ID
     * @return container
     */
    public String getContainer() {
        return container;
    }

    public void setContainer(String container) {
        this.container = container;
    }

    public ShowRepoTagConfigResponse withContainerConfig(ImageContainerConfig containerConfig) {
        this.containerConfig = containerConfig;
        return this;
    }

    public ShowRepoTagConfigResponse withContainerConfig(Consumer<ImageContainerConfig> containerConfigSetter) {
        if (this.containerConfig == null) {
            this.containerConfig = new ImageContainerConfig();
            containerConfigSetter.accept(this.containerConfig);
        }

        return this;
    }

    /**
     * Get containerConfig
     * @return containerConfig
     */
    public ImageContainerConfig getContainerConfig() {
        return containerConfig;
    }

    public void setContainerConfig(ImageContainerConfig containerConfig) {
        this.containerConfig = containerConfig;
    }

    public ShowRepoTagConfigResponse withCreated(String created) {
        this.created = created;
        return this;
    }

    /**
     * 镜像的创建时间，UTC时间格式
     * @return created
     */
    public String getCreated() {
        return created;
    }

    public void setCreated(String created) {
        this.created = created;
    }

    public ShowRepoTagConfigResponse withDockerVersion(String dockerVersion) {
        this.dockerVersion = dockerVersion;
        return this;
    }

    /**
     * 构建镜像的Docker版本
     * @return dockerVersion
     */
    public String getDockerVersion() {
        return dockerVersion;
    }

    public void setDockerVersion(String dockerVersion) {
        this.dockerVersion = dockerVersion;
    }

    public ShowRepoTagConfigResponse withHistory(List<ImageConfigHistory> history) {
        this.history = history;
        return this;
    }

    public ShowRepoTagConfigResponse addHistoryItem(ImageConfigHistory historyItem) {
        if (this.history == null) {
            this.history = new ArrayList<>();
        }
        this.history.add(historyItem);
        return this;
    }

    public ShowRepoTagConfigResponse withHistory(Consumer<List<ImageConfigHistory>> historySetter) {
        if (this.history == null) {
            this.history = new ArrayList<>();
        }
        historySetter.accept(this.history);
        return this;
    }

    /**
     * 镜像的构建历史列表
     * @return history
     */
    public List<ImageConfigHistory> getHistory() {
        return history;
    }

    public void setHistory(List<ImageConfigHistory> history) {
        this.history = history;
    }

    public ShowRepoTagConfigResponse withOs(String os) {
        this.os = os;
        return this;
    }

    /**
     * 镜像的操作系统类型
     * @return os
     */
    public String getOs() {
        return os;
    }

    public void setOs(String os) {
        this.os = os;
    }

    public ShowRepoTagConfigResponse withRootfs(ImageConfigRootfs rootfs) {
        this.rootfs = rootfs;
        return this;
    }

    public ShowRepoTagConfigResponse withRootfs(Consumer<ImageConfigRootfs> rootfsSetter) {
        if (this.rootfs == null) {
            this.rootfs = new ImageConfigRootfs();
            rootfsSetter.accept(this.rootfs);
        }

        return this;
    }

    /**
     * Get rootfs
     * @return rootfs
     */
    public ImageConfigRootfs getRootfs() {
        return rootfs;
    }

    public void setRootfs(ImageConfigRootfs rootfs) {
        this.rootfs = rootfs;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ShowRepoTagConfigResponse that = (ShowRepoTagConfigResponse) obj;
        return Objects.equals(this.architecture, that.architecture) && Objects.equals(this.config, that.config)
            && Objects.equals(this.container, that.container)
            && Objects.equals(this.containerConfig, that.containerConfig) && Objects.equals(this.created, that.created)
            && Objects.equals(this.dockerVersion, that.dockerVersion) && Objects.equals(this.history, that.history)
            && Objects.equals(this.os, that.os) && Objects.equals(this.rootfs, that.rootfs);
    }

    @Override
    public int hashCode() {
        return Objects
            .hash(architecture, config, container, containerConfig, created, dockerVersion, history, os, rootfs);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ShowRepoTagConfigResponse {\n");
        sb.append("    architecture: ").append(toIndentedString(architecture)).append("\n");
        sb.append("    config: ").append(toIndentedString(config)).append("\n");
        sb.append("    container: ").append(toIndentedString(container)).append("\n");
        sb.append("    containerConfig: ").append(toIndentedString(containerConfig)).append("\n");
        sb.append("    created: ").append(toIndentedString(created)).append("\n");
        sb.append("    dockerVersion: ").append(toIndentedString(dockerVersion)).append("\n");
        sb.append("    history: ").append(toIndentedString(history)).append("\n");
        sb.append("    os: ").append(toIndentedString(os)).append("\n");
        sb.append("    rootfs: ").append(toIndentedString(rootfs)).append("\n");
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
