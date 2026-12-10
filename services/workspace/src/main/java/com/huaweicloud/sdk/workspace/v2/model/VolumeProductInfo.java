package com.huaweicloud.sdk.workspace.v2.model;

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
 * 磁盘产品信息。
 */
public class VolumeProductInfo {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "resource_spec_code")

    private String resourceSpecCode;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "volume_type")

    private String volumeType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "volume_product_type")

    private String volumeProductType;

    /**
     * 磁盘套餐可用性状态： - CREATE_AND_EXPAND: 支持创建和扩容 - EXPAND_ONLY: 仅支持扩容（不允许新创建） - NONE: 不可用（已下架）
     */
    public static final class SupportModeEnum {

        /**
         * Enum CREATE_AND_EXPAND for value: "CREATE_AND_EXPAND"
         */
        public static final SupportModeEnum CREATE_AND_EXPAND = new SupportModeEnum("CREATE_AND_EXPAND");

        /**
         * Enum EXPAND_ONLY for value: "EXPAND_ONLY"
         */
        public static final SupportModeEnum EXPAND_ONLY = new SupportModeEnum("EXPAND_ONLY");

        /**
         * Enum NONE for value: "NONE"
         */
        public static final SupportModeEnum NONE = new SupportModeEnum("NONE");

        private static final Map<String, SupportModeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, SupportModeEnum> createStaticFields() {
            Map<String, SupportModeEnum> map = new HashMap<>();
            map.put("CREATE_AND_EXPAND", CREATE_AND_EXPAND);
            map.put("EXPAND_ONLY", EXPAND_ONLY);
            map.put("NONE", NONE);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        SupportModeEnum(String value) {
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
        public static SupportModeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new SupportModeEnum(value));
        }

        public static SupportModeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof SupportModeEnum) {
                return this.value.equals(((SupportModeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "support_mode")

    private SupportModeEnum supportMode;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "resource_type")

    private String resourceType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cloud_service_type")

    private String cloudServiceType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "domain_ids")

    private List<String> domainIds = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "name")

    private List<I18nLanguage> name = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "status")

    private String status;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "iops")

    private Iops iops;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "throughput")

    private Throughput throughput;

    public VolumeProductInfo withResourceSpecCode(String resourceSpecCode) {
        this.resourceSpecCode = resourceSpecCode;
        return this;
    }

    /**
     * 产品ID。
     * @return resourceSpecCode
     */
    public String getResourceSpecCode() {
        return resourceSpecCode;
    }

    public void setResourceSpecCode(String resourceSpecCode) {
        this.resourceSpecCode = resourceSpecCode;
    }

    public VolumeProductInfo withVolumeType(String volumeType) {
        this.volumeType = volumeType;
        return this;
    }

    /**
     * 磁盘类型： - SATA: 普通IO磁盘 - SAS：高IO磁盘 - SSD：超高IO磁盘
     * @return volumeType
     */
    public String getVolumeType() {
        return volumeType;
    }

    public void setVolumeType(String volumeType) {
        this.volumeType = volumeType;
    }

    public VolumeProductInfo withVolumeProductType(String volumeProductType) {
        this.volumeProductType = volumeProductType;
        return this;
    }

    /**
     * 产品类型：workspace。
     * @return volumeProductType
     */
    public String getVolumeProductType() {
        return volumeProductType;
    }

    public void setVolumeProductType(String volumeProductType) {
        this.volumeProductType = volumeProductType;
    }

    public VolumeProductInfo withSupportMode(SupportModeEnum supportMode) {
        this.supportMode = supportMode;
        return this;
    }

    /**
     * 磁盘套餐可用性状态： - CREATE_AND_EXPAND: 支持创建和扩容 - EXPAND_ONLY: 仅支持扩容（不允许新创建） - NONE: 不可用（已下架）
     * @return supportMode
     */
    public SupportModeEnum getSupportMode() {
        return supportMode;
    }

    public void setSupportMode(SupportModeEnum supportMode) {
        this.supportMode = supportMode;
    }

    public VolumeProductInfo withResourceType(String resourceType) {
        this.resourceType = resourceType;
        return this;
    }

    /**
     * 资源类型。
     * @return resourceType
     */
    public String getResourceType() {
        return resourceType;
    }

    public void setResourceType(String resourceType) {
        this.resourceType = resourceType;
    }

    public VolumeProductInfo withCloudServiceType(String cloudServiceType) {
        this.cloudServiceType = cloudServiceType;
        return this;
    }

    /**
     * 云服务类型。
     * @return cloudServiceType
     */
    public String getCloudServiceType() {
        return cloudServiceType;
    }

    public void setCloudServiceType(String cloudServiceType) {
        this.cloudServiceType = cloudServiceType;
    }

    public VolumeProductInfo withDomainIds(List<String> domainIds) {
        this.domainIds = domainIds;
        return this;
    }

    public VolumeProductInfo addDomainIdsItem(String domainIdsItem) {
        if (this.domainIds == null) {
            this.domainIds = new ArrayList<>();
        }
        this.domainIds.add(domainIdsItem);
        return this;
    }

    public VolumeProductInfo withDomainIds(Consumer<List<String>> domainIdsSetter) {
        if (this.domainIds == null) {
            this.domainIds = new ArrayList<>();
        }
        domainIdsSetter.accept(this.domainIds);
        return this;
    }

    /**
     * 该磁盘支持的专有域id（domainId）。
     * @return domainIds
     */
    public List<String> getDomainIds() {
        return domainIds;
    }

    public void setDomainIds(List<String> domainIds) {
        this.domainIds = domainIds;
    }

    public VolumeProductInfo withName(List<I18nLanguage> name) {
        this.name = name;
        return this;
    }

    public VolumeProductInfo addNameItem(I18nLanguage nameItem) {
        if (this.name == null) {
            this.name = new ArrayList<>();
        }
        this.name.add(nameItem);
        return this;
    }

    public VolumeProductInfo withName(Consumer<List<I18nLanguage>> nameSetter) {
        if (this.name == null) {
            this.name = new ArrayList<>();
        }
        nameSetter.accept(this.name);
        return this;
    }

    /**
     * 磁盘名称。
     * @return name
     */
    public List<I18nLanguage> getName() {
        return name;
    }

    public void setName(List<I18nLanguage> name) {
        this.name = name;
    }

    public VolumeProductInfo withStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * 产品状态，normal：正常、sellout：售空。
     * @return status
     */
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public VolumeProductInfo withIops(Iops iops) {
        this.iops = iops;
        return this;
    }

    public VolumeProductInfo withIops(Consumer<Iops> iopsSetter) {
        if (this.iops == null) {
            this.iops = new Iops();
            iopsSetter.accept(this.iops);
        }

        return this;
    }

    /**
     * Get iops
     * @return iops
     */
    public Iops getIops() {
        return iops;
    }

    public void setIops(Iops iops) {
        this.iops = iops;
    }

    public VolumeProductInfo withThroughput(Throughput throughput) {
        this.throughput = throughput;
        return this;
    }

    public VolumeProductInfo withThroughput(Consumer<Throughput> throughputSetter) {
        if (this.throughput == null) {
            this.throughput = new Throughput();
            throughputSetter.accept(this.throughput);
        }

        return this;
    }

    /**
     * Get throughput
     * @return throughput
     */
    public Throughput getThroughput() {
        return throughput;
    }

    public void setThroughput(Throughput throughput) {
        this.throughput = throughput;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        VolumeProductInfo that = (VolumeProductInfo) obj;
        return Objects.equals(this.resourceSpecCode, that.resourceSpecCode)
            && Objects.equals(this.volumeType, that.volumeType)
            && Objects.equals(this.volumeProductType, that.volumeProductType)
            && Objects.equals(this.supportMode, that.supportMode)
            && Objects.equals(this.resourceType, that.resourceType)
            && Objects.equals(this.cloudServiceType, that.cloudServiceType)
            && Objects.equals(this.domainIds, that.domainIds) && Objects.equals(this.name, that.name)
            && Objects.equals(this.status, that.status) && Objects.equals(this.iops, that.iops)
            && Objects.equals(this.throughput, that.throughput);
    }

    @Override
    public int hashCode() {
        return Objects.hash(resourceSpecCode,
            volumeType,
            volumeProductType,
            supportMode,
            resourceType,
            cloudServiceType,
            domainIds,
            name,
            status,
            iops,
            throughput);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class VolumeProductInfo {\n");
        sb.append("    resourceSpecCode: ").append(toIndentedString(resourceSpecCode)).append("\n");
        sb.append("    volumeType: ").append(toIndentedString(volumeType)).append("\n");
        sb.append("    volumeProductType: ").append(toIndentedString(volumeProductType)).append("\n");
        sb.append("    supportMode: ").append(toIndentedString(supportMode)).append("\n");
        sb.append("    resourceType: ").append(toIndentedString(resourceType)).append("\n");
        sb.append("    cloudServiceType: ").append(toIndentedString(cloudServiceType)).append("\n");
        sb.append("    domainIds: ").append(toIndentedString(domainIds)).append("\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    status: ").append(toIndentedString(status)).append("\n");
        sb.append("    iops: ").append(toIndentedString(iops)).append("\n");
        sb.append("    throughput: ").append(toIndentedString(throughput)).append("\n");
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
