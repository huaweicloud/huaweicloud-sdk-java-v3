package com.huaweicloud.sdk.workspace.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * 桌面实时进程信息。
 */
public class DesktopProcessInfo {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "pid")

    private Long pid;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "name")

    private String name;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "status")

    private String status;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "commandline")

    private String commandline;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "session_id")

    private Integer sessionId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cpu_percent")

    private Double cpuPercent;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "arch")

    private String arch;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "group_id")

    private Integer groupId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "group_name")

    private String groupName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "huawei_cloud_process")

    private Integer huaweiCloudProcess;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "memory")

    private DesktopProcessMemoryInfo memory;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "disk")

    private DesktopProcessDiskInfo disk;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "network")

    private DesktopProcessNetworkInfo network;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "gpu")

    private DesktopProcessGpuInfo gpu;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "thread_count")

    private Integer threadCount;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "handle_count")

    private Integer handleCount;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "user")

    private String user;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "start_time")

    private Long startTime;

    public DesktopProcessInfo withPid(Long pid) {
        this.pid = pid;
        return this;
    }

    /**
     * 进程ID。
     * minimum: 1
     * maximum: 4194304
     * @return pid
     */
    public Long getPid() {
        return pid;
    }

    public void setPid(Long pid) {
        this.pid = pid;
    }

    public DesktopProcessInfo withName(String name) {
        this.name = name;
        return this;
    }

    /**
     * 进程名称。
     * @return name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public DesktopProcessInfo withStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * 进程状态。running 运行中，stopped 已停止。
     * @return status
     */
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public DesktopProcessInfo withCommandline(String commandline) {
        this.commandline = commandline;
        return this;
    }

    /**
     * 进程命令行。
     * @return commandline
     */
    public String getCommandline() {
        return commandline;
    }

    public void setCommandline(String commandline) {
        this.commandline = commandline;
    }

    public DesktopProcessInfo withSessionId(Integer sessionId) {
        this.sessionId = sessionId;
        return this;
    }

    /**
     * 会话ID。
     * minimum: 0
     * maximum: 65535
     * @return sessionId
     */
    public Integer getSessionId() {
        return sessionId;
    }

    public void setSessionId(Integer sessionId) {
        this.sessionId = sessionId;
    }

    public DesktopProcessInfo withCpuPercent(Double cpuPercent) {
        this.cpuPercent = cpuPercent;
        return this;
    }

    /**
     * CPU占用率。
     * minimum: 0
     * maximum: 1E+2
     * @return cpuPercent
     */
    public Double getCpuPercent() {
        return cpuPercent;
    }

    public void setCpuPercent(Double cpuPercent) {
        this.cpuPercent = cpuPercent;
    }

    public DesktopProcessInfo withArch(String arch) {
        this.arch = arch;
        return this;
    }

    /**
     * 进程架构。
     * @return arch
     */
    public String getArch() {
        return arch;
    }

    public void setArch(String arch) {
        this.arch = arch;
    }

    public DesktopProcessInfo withGroupId(Integer groupId) {
        this.groupId = groupId;
        return this;
    }

    /**
     * 进程组ID。
     * minimum: 0
     * maximum: 4194304
     * @return groupId
     */
    public Integer getGroupId() {
        return groupId;
    }

    public void setGroupId(Integer groupId) {
        this.groupId = groupId;
    }

    public DesktopProcessInfo withGroupName(String groupName) {
        this.groupName = groupName;
        return this;
    }

    /**
     * 进程组名称。
     * @return groupName
     */
    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public DesktopProcessInfo withHuaweiCloudProcess(Integer huaweiCloudProcess) {
        this.huaweiCloudProcess = huaweiCloudProcess;
        return this;
    }

    /**
     * 是否为云桌面关键进程，1表示是，0表示否。
     * minimum: 0
     * maximum: 1
     * @return huaweiCloudProcess
     */
    public Integer getHuaweiCloudProcess() {
        return huaweiCloudProcess;
    }

    public void setHuaweiCloudProcess(Integer huaweiCloudProcess) {
        this.huaweiCloudProcess = huaweiCloudProcess;
    }

    public DesktopProcessInfo withMemory(DesktopProcessMemoryInfo memory) {
        this.memory = memory;
        return this;
    }

    public DesktopProcessInfo withMemory(Consumer<DesktopProcessMemoryInfo> memorySetter) {
        if (this.memory == null) {
            this.memory = new DesktopProcessMemoryInfo();
            memorySetter.accept(this.memory);
        }

        return this;
    }

    /**
     * Get memory
     * @return memory
     */
    public DesktopProcessMemoryInfo getMemory() {
        return memory;
    }

    public void setMemory(DesktopProcessMemoryInfo memory) {
        this.memory = memory;
    }

    public DesktopProcessInfo withDisk(DesktopProcessDiskInfo disk) {
        this.disk = disk;
        return this;
    }

    public DesktopProcessInfo withDisk(Consumer<DesktopProcessDiskInfo> diskSetter) {
        if (this.disk == null) {
            this.disk = new DesktopProcessDiskInfo();
            diskSetter.accept(this.disk);
        }

        return this;
    }

    /**
     * Get disk
     * @return disk
     */
    public DesktopProcessDiskInfo getDisk() {
        return disk;
    }

    public void setDisk(DesktopProcessDiskInfo disk) {
        this.disk = disk;
    }

    public DesktopProcessInfo withNetwork(DesktopProcessNetworkInfo network) {
        this.network = network;
        return this;
    }

    public DesktopProcessInfo withNetwork(Consumer<DesktopProcessNetworkInfo> networkSetter) {
        if (this.network == null) {
            this.network = new DesktopProcessNetworkInfo();
            networkSetter.accept(this.network);
        }

        return this;
    }

    /**
     * Get network
     * @return network
     */
    public DesktopProcessNetworkInfo getNetwork() {
        return network;
    }

    public void setNetwork(DesktopProcessNetworkInfo network) {
        this.network = network;
    }

    public DesktopProcessInfo withGpu(DesktopProcessGpuInfo gpu) {
        this.gpu = gpu;
        return this;
    }

    public DesktopProcessInfo withGpu(Consumer<DesktopProcessGpuInfo> gpuSetter) {
        if (this.gpu == null) {
            this.gpu = new DesktopProcessGpuInfo();
            gpuSetter.accept(this.gpu);
        }

        return this;
    }

    /**
     * Get gpu
     * @return gpu
     */
    public DesktopProcessGpuInfo getGpu() {
        return gpu;
    }

    public void setGpu(DesktopProcessGpuInfo gpu) {
        this.gpu = gpu;
    }

    public DesktopProcessInfo withThreadCount(Integer threadCount) {
        this.threadCount = threadCount;
        return this;
    }

    /**
     * 线程数。
     * minimum: 0
     * maximum: 100000
     * @return threadCount
     */
    public Integer getThreadCount() {
        return threadCount;
    }

    public void setThreadCount(Integer threadCount) {
        this.threadCount = threadCount;
    }

    public DesktopProcessInfo withHandleCount(Integer handleCount) {
        this.handleCount = handleCount;
        return this;
    }

    /**
     * 句柄数。
     * minimum: 0
     * maximum: 100000
     * @return handleCount
     */
    public Integer getHandleCount() {
        return handleCount;
    }

    public void setHandleCount(Integer handleCount) {
        this.handleCount = handleCount;
    }

    public DesktopProcessInfo withUser(String user) {
        this.user = user;
        return this;
    }

    /**
     * 进程所属用户。
     * @return user
     */
    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public DesktopProcessInfo withStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }

    /**
     * 进程启动时间，Unix时间戳，单位秒。
     * minimum: 0
     * maximum: 9999999999
     * @return startTime
     */
    public Long getStartTime() {
        return startTime;
    }

    public void setStartTime(Long startTime) {
        this.startTime = startTime;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DesktopProcessInfo that = (DesktopProcessInfo) obj;
        return Objects.equals(this.pid, that.pid) && Objects.equals(this.name, that.name)
            && Objects.equals(this.status, that.status) && Objects.equals(this.commandline, that.commandline)
            && Objects.equals(this.sessionId, that.sessionId) && Objects.equals(this.cpuPercent, that.cpuPercent)
            && Objects.equals(this.arch, that.arch) && Objects.equals(this.groupId, that.groupId)
            && Objects.equals(this.groupName, that.groupName)
            && Objects.equals(this.huaweiCloudProcess, that.huaweiCloudProcess)
            && Objects.equals(this.memory, that.memory) && Objects.equals(this.disk, that.disk)
            && Objects.equals(this.network, that.network) && Objects.equals(this.gpu, that.gpu)
            && Objects.equals(this.threadCount, that.threadCount) && Objects.equals(this.handleCount, that.handleCount)
            && Objects.equals(this.user, that.user) && Objects.equals(this.startTime, that.startTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(pid,
            name,
            status,
            commandline,
            sessionId,
            cpuPercent,
            arch,
            groupId,
            groupName,
            huaweiCloudProcess,
            memory,
            disk,
            network,
            gpu,
            threadCount,
            handleCount,
            user,
            startTime);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class DesktopProcessInfo {\n");
        sb.append("    pid: ").append(toIndentedString(pid)).append("\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    status: ").append(toIndentedString(status)).append("\n");
        sb.append("    commandline: ").append(toIndentedString(commandline)).append("\n");
        sb.append("    sessionId: ").append(toIndentedString(sessionId)).append("\n");
        sb.append("    cpuPercent: ").append(toIndentedString(cpuPercent)).append("\n");
        sb.append("    arch: ").append(toIndentedString(arch)).append("\n");
        sb.append("    groupId: ").append(toIndentedString(groupId)).append("\n");
        sb.append("    groupName: ").append(toIndentedString(groupName)).append("\n");
        sb.append("    huaweiCloudProcess: ").append(toIndentedString(huaweiCloudProcess)).append("\n");
        sb.append("    memory: ").append(toIndentedString(memory)).append("\n");
        sb.append("    disk: ").append(toIndentedString(disk)).append("\n");
        sb.append("    network: ").append(toIndentedString(network)).append("\n");
        sb.append("    gpu: ").append(toIndentedString(gpu)).append("\n");
        sb.append("    threadCount: ").append(toIndentedString(threadCount)).append("\n");
        sb.append("    handleCount: ").append(toIndentedString(handleCount)).append("\n");
        sb.append("    user: ").append(toIndentedString(user)).append("\n");
        sb.append("    startTime: ").append(toIndentedString(startTime)).append("\n");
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
