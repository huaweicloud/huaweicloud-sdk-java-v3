package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 资源规格描述信息。
 */
public class ResourceFlavorSpec {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "type")

    private String type;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cpuArch")

    private String cpuArch;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cpu")

    private String cpu;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "memory")

    private String memory;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "gpu")

    private ResourceFlavorXpu gpu;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "npu")

    private ResourceFlavorXpu npu;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "dataVolume")

    private List<ResourceFlavorSpecDataVolume> dataVolume = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "billingModes")

    private List<Integer> billingModes = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "billingCode")

    private String billingCode;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "jobFlavors")

    private List<String> jobFlavors = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "dataVolumes")

    private List<DataVolumeItem> dataVolumes = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "rootVolume")

    private RootVolume rootVolume;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "nodeConfigTemplate")

    private String nodeConfigTemplate;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "creatingSteps")

    private List<FlavorCreatingStepVO> creatingSteps = null;

    /**
     * **参数解释**：裸金属服务器启动源。 **取值范围**：枚举值如下： - LocalDisk：本地盘 - Volume：云硬盘（快速发放）
     */
    public static final class FlavorBootTypeEnum {

        /**
         * Enum LOCALDISK for value: "LocalDisk"
         */
        public static final FlavorBootTypeEnum LOCALDISK = new FlavorBootTypeEnum("LocalDisk");

        /**
         * Enum VOLUME for value: "Volume"
         */
        public static final FlavorBootTypeEnum VOLUME = new FlavorBootTypeEnum("Volume");

        private static final Map<String, FlavorBootTypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, FlavorBootTypeEnum> createStaticFields() {
            Map<String, FlavorBootTypeEnum> map = new HashMap<>();
            map.put("LocalDisk", LOCALDISK);
            map.put("Volume", VOLUME);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        FlavorBootTypeEnum(String value) {
            this.value = value;
        }

        @JsonValue
        public String getValue() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        @JsonCreator
        public static FlavorBootTypeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new FlavorBootTypeEnum(value));
        }

        public static FlavorBootTypeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof FlavorBootTypeEnum) {
                return this.value.equals(((FlavorBootTypeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "flavorBootType")

    private FlavorBootTypeEnum flavorBootType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "localDiskDetail")

    private String localDiskDetail;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "attachableQuantity")

    private AttachableQuantityVO attachableQuantity;

    public ResourceFlavorSpec withType(String type) {
        this.type = type;
        return this;
    }

    /**
     * **参数解释**：资源规格类型。 **取值范围**：可选值如下： - Dedicate：物理资源规格。物理资源规格可以创建节点资源。 [- Logical：逻辑资源规格。](tag:hcso)
     * @return type
     */
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public ResourceFlavorSpec withCpuArch(String cpuArch) {
        this.cpuArch = cpuArch;
        return this;
    }

    /**
     * **参数解释**：资源规格实例的计算架构。 **取值范围**：可选值如下： - x86：x86架构。 - arm64：ARM架构。
     * @return cpuArch
     */
    public String getCpuArch() {
        return cpuArch;
    }

    public void setCpuArch(String cpuArch) {
        this.cpuArch = cpuArch;
    }

    public ResourceFlavorSpec withCpu(String cpu) {
        this.cpu = cpu;
        return this;
    }

    /**
     * **参数解释**：资源规格实例的CPU核心数量。 **取值范围**：不涉及。
     * @return cpu
     */
    public String getCpu() {
        return cpu;
    }

    public void setCpu(String cpu) {
        this.cpu = cpu;
    }

    public ResourceFlavorSpec withMemory(String memory) {
        this.memory = memory;
        return this;
    }

    /**
     * **参数解释**：资源规格实例的内存大小。以Gi为单位。 **取值范围**：不涉及。
     * @return memory
     */
    public String getMemory() {
        return memory;
    }

    public void setMemory(String memory) {
        this.memory = memory;
    }

    public ResourceFlavorSpec withGpu(ResourceFlavorXpu gpu) {
        this.gpu = gpu;
        return this;
    }

    public ResourceFlavorSpec withGpu(Consumer<ResourceFlavorXpu> gpuSetter) {
        if (this.gpu == null) {
            this.gpu = new ResourceFlavorXpu();
            gpuSetter.accept(this.gpu);
        }

        return this;
    }

    /**
     * Get gpu
     * @return gpu
     */
    public ResourceFlavorXpu getGpu() {
        return gpu;
    }

    public void setGpu(ResourceFlavorXpu gpu) {
        this.gpu = gpu;
    }

    public ResourceFlavorSpec withNpu(ResourceFlavorXpu npu) {
        this.npu = npu;
        return this;
    }

    public ResourceFlavorSpec withNpu(Consumer<ResourceFlavorXpu> npuSetter) {
        if (this.npu == null) {
            this.npu = new ResourceFlavorXpu();
            npuSetter.accept(this.npu);
        }

        return this;
    }

    /**
     * Get npu
     * @return npu
     */
    public ResourceFlavorXpu getNpu() {
        return npu;
    }

    public void setNpu(ResourceFlavorXpu npu) {
        this.npu = npu;
    }

    public ResourceFlavorSpec withDataVolume(List<ResourceFlavorSpecDataVolume> dataVolume) {
        this.dataVolume = dataVolume;
        return this;
    }

    public ResourceFlavorSpec addDataVolumeItem(ResourceFlavorSpecDataVolume dataVolumeItem) {
        if (this.dataVolume == null) {
            this.dataVolume = new ArrayList<>();
        }
        this.dataVolume.add(dataVolumeItem);
        return this;
    }

    public ResourceFlavorSpec withDataVolume(Consumer<List<ResourceFlavorSpecDataVolume>> dataVolumeSetter) {
        if (this.dataVolume == null) {
            this.dataVolume = new ArrayList<>();
        }
        dataVolumeSetter.accept(this.dataVolume);
        return this;
    }

    /**
     * **参数解释**：资源规格实例的存储资源信息。
     * @return dataVolume
     */
    public List<ResourceFlavorSpecDataVolume> getDataVolume() {
        return dataVolume;
    }

    public void setDataVolume(List<ResourceFlavorSpecDataVolume> dataVolume) {
        this.dataVolume = dataVolume;
    }

    public ResourceFlavorSpec withBillingModes(List<Integer> billingModes) {
        this.billingModes = billingModes;
        return this;
    }

    public ResourceFlavorSpec addBillingModesItem(Integer billingModesItem) {
        if (this.billingModes == null) {
            this.billingModes = new ArrayList<>();
        }
        this.billingModes.add(billingModesItem);
        return this;
    }

    public ResourceFlavorSpec withBillingModes(Consumer<List<Integer>> billingModesSetter) {
        if (this.billingModes == null) {
            this.billingModes = new ArrayList<>();
        }
        billingModesSetter.accept(this.billingModes);
        return this;
    }

    /**
     * **参数解释**：资源规格支持的计费模式。
     * @return billingModes
     */
    public List<Integer> getBillingModes() {
        return billingModes;
    }

    public void setBillingModes(List<Integer> billingModes) {
        this.billingModes = billingModes;
    }

    public ResourceFlavorSpec withBillingCode(String billingCode) {
        this.billingCode = billingCode;
        return this;
    }

    /**
     * **参数解释**：资源规格计费码。 **取值范围**：不涉及。
     * @return billingCode
     */
    public String getBillingCode() {
        return billingCode;
    }

    public void setBillingCode(String billingCode) {
        this.billingCode = billingCode;
    }

    public ResourceFlavorSpec withJobFlavors(List<String> jobFlavors) {
        this.jobFlavors = jobFlavors;
        return this;
    }

    public ResourceFlavorSpec addJobFlavorsItem(String jobFlavorsItem) {
        if (this.jobFlavors == null) {
            this.jobFlavors = new ArrayList<>();
        }
        this.jobFlavors.add(jobFlavorsItem);
        return this;
    }

    public ResourceFlavorSpec withJobFlavors(Consumer<List<String>> jobFlavorsSetter) {
        if (this.jobFlavors == null) {
            this.jobFlavors = new ArrayList<>();
        }
        jobFlavorsSetter.accept(this.jobFlavors);
        return this;
    }

    /**
     * **参数解释**：资源规格支持的作业类型列表。
     * @return jobFlavors
     */
    public List<String> getJobFlavors() {
        return jobFlavors;
    }

    public void setJobFlavors(List<String> jobFlavors) {
        this.jobFlavors = jobFlavors;
    }

    public ResourceFlavorSpec withDataVolumes(List<DataVolumeItem> dataVolumes) {
        this.dataVolumes = dataVolumes;
        return this;
    }

    public ResourceFlavorSpec addDataVolumesItem(DataVolumeItem dataVolumesItem) {
        if (this.dataVolumes == null) {
            this.dataVolumes = new ArrayList<>();
        }
        this.dataVolumes.add(dataVolumesItem);
        return this;
    }

    public ResourceFlavorSpec withDataVolumes(Consumer<List<DataVolumeItem>> dataVolumesSetter) {
        if (this.dataVolumes == null) {
            this.dataVolumes = new ArrayList<>();
        }
        dataVolumesSetter.accept(this.dataVolumes);
        return this;
    }

    /**
     * **参数解释**：规格内置的数据盘列表。
     * @return dataVolumes
     */
    public List<DataVolumeItem> getDataVolumes() {
        return dataVolumes;
    }

    public void setDataVolumes(List<DataVolumeItem> dataVolumes) {
        this.dataVolumes = dataVolumes;
    }

    public ResourceFlavorSpec withRootVolume(RootVolume rootVolume) {
        this.rootVolume = rootVolume;
        return this;
    }

    public ResourceFlavorSpec withRootVolume(Consumer<RootVolume> rootVolumeSetter) {
        if (this.rootVolume == null) {
            this.rootVolume = new RootVolume();
            rootVolumeSetter.accept(this.rootVolume);
        }

        return this;
    }

    /**
     * Get rootVolume
     * @return rootVolume
     */
    public RootVolume getRootVolume() {
        return rootVolume;
    }

    public void setRootVolume(RootVolume rootVolume) {
        this.rootVolume = rootVolume;
    }

    public ResourceFlavorSpec withNodeConfigTemplate(String nodeConfigTemplate) {
        this.nodeConfigTemplate = nodeConfigTemplate;
        return this;
    }

    /**
     * **参数解释**：资源规格使用的节点配置模板。 **取值范围**：不涉及。
     * @return nodeConfigTemplate
     */
    public String getNodeConfigTemplate() {
        return nodeConfigTemplate;
    }

    public void setNodeConfigTemplate(String nodeConfigTemplate) {
        this.nodeConfigTemplate = nodeConfigTemplate;
    }

    public ResourceFlavorSpec withCreatingSteps(List<FlavorCreatingStepVO> creatingSteps) {
        this.creatingSteps = creatingSteps;
        return this;
    }

    public ResourceFlavorSpec addCreatingStepsItem(FlavorCreatingStepVO creatingStepsItem) {
        if (this.creatingSteps == null) {
            this.creatingSteps = new ArrayList<>();
        }
        this.creatingSteps.add(creatingStepsItem);
        return this;
    }

    public ResourceFlavorSpec withCreatingSteps(Consumer<List<FlavorCreatingStepVO>> creatingStepsSetter) {
        if (this.creatingSteps == null) {
            this.creatingSteps = new ArrayList<>();
        }
        creatingStepsSetter.accept(this.creatingSteps);
        return this;
    }

    /**
     * **参数解释**：资源规格支持按步长创建节点的信息。
     * @return creatingSteps
     */
    public List<FlavorCreatingStepVO> getCreatingSteps() {
        return creatingSteps;
    }

    public void setCreatingSteps(List<FlavorCreatingStepVO> creatingSteps) {
        this.creatingSteps = creatingSteps;
    }

    public ResourceFlavorSpec withFlavorBootType(FlavorBootTypeEnum flavorBootType) {
        this.flavorBootType = flavorBootType;
        return this;
    }

    /**
     * **参数解释**：裸金属服务器启动源。 **取值范围**：枚举值如下： - LocalDisk：本地盘 - Volume：云硬盘（快速发放）
     * @return flavorBootType
     */
    public FlavorBootTypeEnum getFlavorBootType() {
        return flavorBootType;
    }

    public void setFlavorBootType(FlavorBootTypeEnum flavorBootType) {
        this.flavorBootType = flavorBootType;
    }

    public ResourceFlavorSpec withLocalDiskDetail(String localDiskDetail) {
        this.localDiskDetail = localDiskDetail;
        return this;
    }

    /**
     * **参数解释**：磁盘物理规格描述信息。 **取值范围**：不涉及。
     * @return localDiskDetail
     */
    public String getLocalDiskDetail() {
        return localDiskDetail;
    }

    public void setLocalDiskDetail(String localDiskDetail) {
        this.localDiskDetail = localDiskDetail;
    }

    public ResourceFlavorSpec withAttachableQuantity(AttachableQuantityVO attachableQuantity) {
        this.attachableQuantity = attachableQuantity;
        return this;
    }

    public ResourceFlavorSpec withAttachableQuantity(Consumer<AttachableQuantityVO> attachableQuantitySetter) {
        if (this.attachableQuantity == null) {
            this.attachableQuantity = new AttachableQuantityVO();
            attachableQuantitySetter.accept(this.attachableQuantity);
        }

        return this;
    }

    /**
     * Get attachableQuantity
     * @return attachableQuantity
     */
    public AttachableQuantityVO getAttachableQuantity() {
        return attachableQuantity;
    }

    public void setAttachableQuantity(AttachableQuantityVO attachableQuantity) {
        this.attachableQuantity = attachableQuantity;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ResourceFlavorSpec that = (ResourceFlavorSpec) obj;
        return Objects.equals(this.type, that.type) && Objects.equals(this.cpuArch, that.cpuArch)
            && Objects.equals(this.cpu, that.cpu) && Objects.equals(this.memory, that.memory)
            && Objects.equals(this.gpu, that.gpu) && Objects.equals(this.npu, that.npu)
            && Objects.equals(this.dataVolume, that.dataVolume) && Objects.equals(this.billingModes, that.billingModes)
            && Objects.equals(this.billingCode, that.billingCode) && Objects.equals(this.jobFlavors, that.jobFlavors)
            && Objects.equals(this.dataVolumes, that.dataVolumes) && Objects.equals(this.rootVolume, that.rootVolume)
            && Objects.equals(this.nodeConfigTemplate, that.nodeConfigTemplate)
            && Objects.equals(this.creatingSteps, that.creatingSteps)
            && Objects.equals(this.flavorBootType, that.flavorBootType)
            && Objects.equals(this.localDiskDetail, that.localDiskDetail)
            && Objects.equals(this.attachableQuantity, that.attachableQuantity);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type,
            cpuArch,
            cpu,
            memory,
            gpu,
            npu,
            dataVolume,
            billingModes,
            billingCode,
            jobFlavors,
            dataVolumes,
            rootVolume,
            nodeConfigTemplate,
            creatingSteps,
            flavorBootType,
            localDiskDetail,
            attachableQuantity);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ResourceFlavorSpec {\n");
        sb.append("    type: ").append(toIndentedString(type)).append("\n");
        sb.append("    cpuArch: ").append(toIndentedString(cpuArch)).append("\n");
        sb.append("    cpu: ").append(toIndentedString(cpu)).append("\n");
        sb.append("    memory: ").append(toIndentedString(memory)).append("\n");
        sb.append("    gpu: ").append(toIndentedString(gpu)).append("\n");
        sb.append("    npu: ").append(toIndentedString(npu)).append("\n");
        sb.append("    dataVolume: ").append(toIndentedString(dataVolume)).append("\n");
        sb.append("    billingModes: ").append(toIndentedString(billingModes)).append("\n");
        sb.append("    billingCode: ").append(toIndentedString(billingCode)).append("\n");
        sb.append("    jobFlavors: ").append(toIndentedString(jobFlavors)).append("\n");
        sb.append("    dataVolumes: ").append(toIndentedString(dataVolumes)).append("\n");
        sb.append("    rootVolume: ").append(toIndentedString(rootVolume)).append("\n");
        sb.append("    nodeConfigTemplate: ").append(toIndentedString(nodeConfigTemplate)).append("\n");
        sb.append("    creatingSteps: ").append(toIndentedString(creatingSteps)).append("\n");
        sb.append("    flavorBootType: ").append(toIndentedString(flavorBootType)).append("\n");
        sb.append("    localDiskDetail: ").append(toIndentedString(localDiskDetail)).append("\n");
        sb.append("    attachableQuantity: ").append(toIndentedString(attachableQuantity)).append("\n");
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
