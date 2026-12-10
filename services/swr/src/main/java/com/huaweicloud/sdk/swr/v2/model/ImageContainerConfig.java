package com.huaweicloud.sdk.swr.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * ImageContainerConfig
 */
public class ImageContainerConfig {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "Hostname")

    private String hostname;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "Domainname")

    private String domainname;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "User")

    private String user;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "AttachStdin")

    private Boolean attachStdin;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "AttachStdout")

    private Boolean attachStdout;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "AttachStderr")

    private Boolean attachStderr;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "Tty")

    private Boolean tty;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "OpenStdin")

    private Boolean openStdin;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "StdinOnce")

    private Boolean stdinOnce;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "Env")

    private List<String> env = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "Cmd")

    private List<String> cmd = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "Image")

    private String image;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "Volumes")

    private Object volumes;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "WorkingDir")

    private String workingDir;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "Entrypoint")

    private List<String> entrypoint = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "OnBuild")

    private List<String> onBuild = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "Labels")

    private Object labels;

    public ImageContainerConfig withHostname(String hostname) {
        this.hostname = hostname;
        return this;
    }

    /**
     * 容器的主机名
     * @return hostname
     */
    public String getHostname() {
        return hostname;
    }

    public void setHostname(String hostname) {
        this.hostname = hostname;
    }

    public ImageContainerConfig withDomainname(String domainname) {
        this.domainname = domainname;
        return this;
    }

    /**
     * 容器的域名
     * @return domainname
     */
    public String getDomainname() {
        return domainname;
    }

    public void setDomainname(String domainname) {
        this.domainname = domainname;
    }

    public ImageContainerConfig withUser(String user) {
        this.user = user;
        return this;
    }

    /**
     * 容器内运行进程的用户
     * @return user
     */
    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public ImageContainerConfig withAttachStdin(Boolean attachStdin) {
        this.attachStdin = attachStdin;
        return this;
    }

    /**
     * 是否绑定标准输入
     * @return attachStdin
     */
    public Boolean getAttachStdin() {
        return attachStdin;
    }

    public void setAttachStdin(Boolean attachStdin) {
        this.attachStdin = attachStdin;
    }

    public ImageContainerConfig withAttachStdout(Boolean attachStdout) {
        this.attachStdout = attachStdout;
        return this;
    }

    /**
     * 是否绑定标准输出
     * @return attachStdout
     */
    public Boolean getAttachStdout() {
        return attachStdout;
    }

    public void setAttachStdout(Boolean attachStdout) {
        this.attachStdout = attachStdout;
    }

    public ImageContainerConfig withAttachStderr(Boolean attachStderr) {
        this.attachStderr = attachStderr;
        return this;
    }

    /**
     * 是否绑定标准错误输出
     * @return attachStderr
     */
    public Boolean getAttachStderr() {
        return attachStderr;
    }

    public void setAttachStderr(Boolean attachStderr) {
        this.attachStderr = attachStderr;
    }

    public ImageContainerConfig withTty(Boolean tty) {
        this.tty = tty;
        return this;
    }

    /**
     * 是否分配伪终端
     * @return tty
     */
    public Boolean getTty() {
        return tty;
    }

    public void setTty(Boolean tty) {
        this.tty = tty;
    }

    public ImageContainerConfig withOpenStdin(Boolean openStdin) {
        this.openStdin = openStdin;
        return this;
    }

    /**
     * 是否保持标准输入开启
     * @return openStdin
     */
    public Boolean getOpenStdin() {
        return openStdin;
    }

    public void setOpenStdin(Boolean openStdin) {
        this.openStdin = openStdin;
    }

    public ImageContainerConfig withStdinOnce(Boolean stdinOnce) {
        this.stdinOnce = stdinOnce;
        return this;
    }

    /**
     * 是否在客户端断开连接后关闭标准输入
     * @return stdinOnce
     */
    public Boolean getStdinOnce() {
        return stdinOnce;
    }

    public void setStdinOnce(Boolean stdinOnce) {
        this.stdinOnce = stdinOnce;
    }

    public ImageContainerConfig withEnv(List<String> env) {
        this.env = env;
        return this;
    }

    public ImageContainerConfig addEnvItem(String envItem) {
        if (this.env == null) {
            this.env = new ArrayList<>();
        }
        this.env.add(envItem);
        return this;
    }

    public ImageContainerConfig withEnv(Consumer<List<String>> envSetter) {
        if (this.env == null) {
            this.env = new ArrayList<>();
        }
        envSetter.accept(this.env);
        return this;
    }

    /**
     * 容器的环境变量列表
     * @return env
     */
    public List<String> getEnv() {
        return env;
    }

    public void setEnv(List<String> env) {
        this.env = env;
    }

    public ImageContainerConfig withCmd(List<String> cmd) {
        this.cmd = cmd;
        return this;
    }

    public ImageContainerConfig addCmdItem(String cmdItem) {
        if (this.cmd == null) {
            this.cmd = new ArrayList<>();
        }
        this.cmd.add(cmdItem);
        return this;
    }

    public ImageContainerConfig withCmd(Consumer<List<String>> cmdSetter) {
        if (this.cmd == null) {
            this.cmd = new ArrayList<>();
        }
        cmdSetter.accept(this.cmd);
        return this;
    }

    /**
     * 容器的启动命令
     * @return cmd
     */
    public List<String> getCmd() {
        return cmd;
    }

    public void setCmd(List<String> cmd) {
        this.cmd = cmd;
    }

    public ImageContainerConfig withImage(String image) {
        this.image = image;
        return this;
    }

    /**
     * 容器引用的镜像摘要
     * @return image
     */
    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public ImageContainerConfig withVolumes(Object volumes) {
        this.volumes = volumes;
        return this;
    }

    /**
     * 容器挂载的卷配置
     * @return volumes
     */
    public Object getVolumes() {
        return volumes;
    }

    public void setVolumes(Object volumes) {
        this.volumes = volumes;
    }

    public ImageContainerConfig withWorkingDir(String workingDir) {
        this.workingDir = workingDir;
        return this;
    }

    /**
     * 容器的工作目录
     * @return workingDir
     */
    public String getWorkingDir() {
        return workingDir;
    }

    public void setWorkingDir(String workingDir) {
        this.workingDir = workingDir;
    }

    public ImageContainerConfig withEntrypoint(List<String> entrypoint) {
        this.entrypoint = entrypoint;
        return this;
    }

    public ImageContainerConfig addEntrypointItem(String entrypointItem) {
        if (this.entrypoint == null) {
            this.entrypoint = new ArrayList<>();
        }
        this.entrypoint.add(entrypointItem);
        return this;
    }

    public ImageContainerConfig withEntrypoint(Consumer<List<String>> entrypointSetter) {
        if (this.entrypoint == null) {
            this.entrypoint = new ArrayList<>();
        }
        entrypointSetter.accept(this.entrypoint);
        return this;
    }

    /**
     * 容器的入口命令
     * @return entrypoint
     */
    public List<String> getEntrypoint() {
        return entrypoint;
    }

    public void setEntrypoint(List<String> entrypoint) {
        this.entrypoint = entrypoint;
    }

    public ImageContainerConfig withOnBuild(List<String> onBuild) {
        this.onBuild = onBuild;
        return this;
    }

    public ImageContainerConfig addOnBuildItem(String onBuildItem) {
        if (this.onBuild == null) {
            this.onBuild = new ArrayList<>();
        }
        this.onBuild.add(onBuildItem);
        return this;
    }

    public ImageContainerConfig withOnBuild(Consumer<List<String>> onBuildSetter) {
        if (this.onBuild == null) {
            this.onBuild = new ArrayList<>();
        }
        onBuildSetter.accept(this.onBuild);
        return this;
    }

    /**
     * 镜像被作为基础镜像构建时触发的命令
     * @return onBuild
     */
    public List<String> getOnBuild() {
        return onBuild;
    }

    public void setOnBuild(List<String> onBuild) {
        this.onBuild = onBuild;
    }

    public ImageContainerConfig withLabels(Object labels) {
        this.labels = labels;
        return this;
    }

    /**
     * 容器的标签
     * @return labels
     */
    public Object getLabels() {
        return labels;
    }

    public void setLabels(Object labels) {
        this.labels = labels;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ImageContainerConfig that = (ImageContainerConfig) obj;
        return Objects.equals(this.hostname, that.hostname) && Objects.equals(this.domainname, that.domainname)
            && Objects.equals(this.user, that.user) && Objects.equals(this.attachStdin, that.attachStdin)
            && Objects.equals(this.attachStdout, that.attachStdout)
            && Objects.equals(this.attachStderr, that.attachStderr) && Objects.equals(this.tty, that.tty)
            && Objects.equals(this.openStdin, that.openStdin) && Objects.equals(this.stdinOnce, that.stdinOnce)
            && Objects.equals(this.env, that.env) && Objects.equals(this.cmd, that.cmd)
            && Objects.equals(this.image, that.image) && Objects.equals(this.volumes, that.volumes)
            && Objects.equals(this.workingDir, that.workingDir) && Objects.equals(this.entrypoint, that.entrypoint)
            && Objects.equals(this.onBuild, that.onBuild) && Objects.equals(this.labels, that.labels);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hostname,
            domainname,
            user,
            attachStdin,
            attachStdout,
            attachStderr,
            tty,
            openStdin,
            stdinOnce,
            env,
            cmd,
            image,
            volumes,
            workingDir,
            entrypoint,
            onBuild,
            labels);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ImageContainerConfig {\n");
        sb.append("    hostname: ").append(toIndentedString(hostname)).append("\n");
        sb.append("    domainname: ").append(toIndentedString(domainname)).append("\n");
        sb.append("    user: ").append(toIndentedString(user)).append("\n");
        sb.append("    attachStdin: ").append(toIndentedString(attachStdin)).append("\n");
        sb.append("    attachStdout: ").append(toIndentedString(attachStdout)).append("\n");
        sb.append("    attachStderr: ").append(toIndentedString(attachStderr)).append("\n");
        sb.append("    tty: ").append(toIndentedString(tty)).append("\n");
        sb.append("    openStdin: ").append(toIndentedString(openStdin)).append("\n");
        sb.append("    stdinOnce: ").append(toIndentedString(stdinOnce)).append("\n");
        sb.append("    env: ").append(toIndentedString(env)).append("\n");
        sb.append("    cmd: ").append(toIndentedString(cmd)).append("\n");
        sb.append("    image: ").append(toIndentedString(image)).append("\n");
        sb.append("    volumes: ").append(toIndentedString(volumes)).append("\n");
        sb.append("    workingDir: ").append(toIndentedString(workingDir)).append("\n");
        sb.append("    entrypoint: ").append(toIndentedString(entrypoint)).append("\n");
        sb.append("    onBuild: ").append(toIndentedString(onBuild)).append("\n");
        sb.append("    labels: ").append(toIndentedString(labels)).append("\n");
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
