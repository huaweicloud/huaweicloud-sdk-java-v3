package com.huaweicloud.sdk.workspaceapp.v1.model;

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
 * VolumeTypeInfo
 */
public class VolumeTypeInfo {

    /**
     * 磁盘套餐可用性状态: * `CREATE_AND_EXPAND` - 创建和扩容 * `EXPAND_ONLY` - 仅扩容 * `NONE` - 不支持任何操作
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
    @JsonProperty(value = "resource_spec_code")

    private String resourceSpecCode;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "volume_type")

    private String volumeType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "volume_product_type")

    private String volumeProductType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "resource_type")

    private String resourceType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cloud_service_type")

    private String cloudServiceType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "name")

    private List<Map<String, String>> name = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "volume_type_extra_specs")

    private VolumeTypeExtraSpecs volumeTypeExtraSpecs;

    public VolumeTypeInfo withSupportMode(SupportModeEnum supportMode) {
        this.supportMode = supportMode;
        return this;
    }

    /**
     * 磁盘套餐可用性状态: * `CREATE_AND_EXPAND` - 创建和扩容 * `EXPAND_ONLY` - 仅扩容 * `NONE` - 不支持任何操作
     * @return supportMode
     */
    public SupportModeEnum getSupportMode() {
        return supportMode;
    }

    public void setSupportMode(SupportModeEnum supportMode) {
        this.supportMode = supportMode;
    }

    public VolumeTypeInfo withResourceSpecCode(String resourceSpecCode) {
        this.resourceSpecCode = resourceSpecCode;
        return this;
    }

    /**
     * 资源规格编码。
     * @return resourceSpecCode
     */
    public String getResourceSpecCode() {
        return resourceSpecCode;
    }

    public void setResourceSpecCode(String resourceSpecCode) {
        this.resourceSpecCode = resourceSpecCode;
    }

    public VolumeTypeInfo withVolumeType(String volumeType) {
        this.volumeType = volumeType;
        return this;
    }

    /**
     * 磁盘类型： - SSD：超高IO磁盘 - SAS：高IO磁盘
     * @return volumeType
     */
    public String getVolumeType() {
        return volumeType;
    }

    public void setVolumeType(String volumeType) {
        this.volumeType = volumeType;
    }

    public VolumeTypeInfo withVolumeProductType(String volumeProductType) {
        this.volumeProductType = volumeProductType;
        return this;
    }

    /**
     * 磁盘产品类型： - workspace
     * @return volumeProductType
     */
    public String getVolumeProductType() {
        return volumeProductType;
    }

    public void setVolumeProductType(String volumeProductType) {
        this.volumeProductType = volumeProductType;
    }

    public VolumeTypeInfo withResourceType(String resourceType) {
        this.resourceType = resourceType;
        return this;
    }

    /**
     * 资源类型: -hws.resource.type.workspace.volume： 云办公桌面磁盘 -hws.resource.type.workspace.desktop： 云办公桌面 -hws.resource.type.workspace.appstream： 云应用 -hws.resource.type.workspace.appstreamsession： 云应用多会话
     * @return resourceType
     */
    public String getResourceType() {
        return resourceType;
    }

    public void setResourceType(String resourceType) {
        this.resourceType = resourceType;
    }

    public VolumeTypeInfo withCloudServiceType(String cloudServiceType) {
        this.cloudServiceType = cloudServiceType;
        return this;
    }

    /**
     * 资源所属云服务类型编码： - hws.service.type.vdi - hws.service.type.marketplace
     * @return cloudServiceType
     */
    public String getCloudServiceType() {
        return cloudServiceType;
    }

    public void setCloudServiceType(String cloudServiceType) {
        this.cloudServiceType = cloudServiceType;
    }

    public VolumeTypeInfo withName(List<Map<String, String>> name) {
        this.name = name;
        return this;
    }

    public VolumeTypeInfo addNameItem(Map<String, String> nameItem) {
        if (this.name == null) {
            this.name = new ArrayList<>();
        }
        this.name.add(nameItem);
        return this;
    }

    public VolumeTypeInfo withName(Consumer<List<Map<String, String>>> nameSetter) {
        if (this.name == null) {
            this.name = new ArrayList<>();
        }
        nameSetter.accept(this.name);
        return this;
    }

    /**
     * 磁盘中英文名称。
     * @return name
     */
    public List<Map<String, String>> getName() {
        return name;
    }

    public void setName(List<Map<String, String>> name) {
        this.name = name;
    }

    public VolumeTypeInfo withVolumeTypeExtraSpecs(VolumeTypeExtraSpecs volumeTypeExtraSpecs) {
        this.volumeTypeExtraSpecs = volumeTypeExtraSpecs;
        return this;
    }

    public VolumeTypeInfo withVolumeTypeExtraSpecs(Consumer<VolumeTypeExtraSpecs> volumeTypeExtraSpecsSetter) {
        if (this.volumeTypeExtraSpecs == null) {
            this.volumeTypeExtraSpecs = new VolumeTypeExtraSpecs();
            volumeTypeExtraSpecsSetter.accept(this.volumeTypeExtraSpecs);
        }

        return this;
    }

    /**
     * Get volumeTypeExtraSpecs
     * @return volumeTypeExtraSpecs
     */
    public VolumeTypeExtraSpecs getVolumeTypeExtraSpecs() {
        return volumeTypeExtraSpecs;
    }

    public void setVolumeTypeExtraSpecs(VolumeTypeExtraSpecs volumeTypeExtraSpecs) {
        this.volumeTypeExtraSpecs = volumeTypeExtraSpecs;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        VolumeTypeInfo that = (VolumeTypeInfo) obj;
        return Objects.equals(this.supportMode, that.supportMode)
            && Objects.equals(this.resourceSpecCode, that.resourceSpecCode)
            && Objects.equals(this.volumeType, that.volumeType)
            && Objects.equals(this.volumeProductType, that.volumeProductType)
            && Objects.equals(this.resourceType, that.resourceType)
            && Objects.equals(this.cloudServiceType, that.cloudServiceType) && Objects.equals(this.name, that.name)
            && Objects.equals(this.volumeTypeExtraSpecs, that.volumeTypeExtraSpecs);
    }

    @Override
    public int hashCode() {
        return Objects.hash(supportMode,
            resourceSpecCode,
            volumeType,
            volumeProductType,
            resourceType,
            cloudServiceType,
            name,
            volumeTypeExtraSpecs);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class VolumeTypeInfo {\n");
        sb.append("    supportMode: ").append(toIndentedString(supportMode)).append("\n");
        sb.append("    resourceSpecCode: ").append(toIndentedString(resourceSpecCode)).append("\n");
        sb.append("    volumeType: ").append(toIndentedString(volumeType)).append("\n");
        sb.append("    volumeProductType: ").append(toIndentedString(volumeProductType)).append("\n");
        sb.append("    resourceType: ").append(toIndentedString(resourceType)).append("\n");
        sb.append("    cloudServiceType: ").append(toIndentedString(cloudServiceType)).append("\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    volumeTypeExtraSpecs: ").append(toIndentedString(volumeTypeExtraSpecs)).append("\n");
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
