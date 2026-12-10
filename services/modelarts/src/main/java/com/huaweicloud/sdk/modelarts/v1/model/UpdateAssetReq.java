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
 * 更新资产请求体
 */
public class UpdateAssetReq {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_name")

    private String assetName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_desc")

    private String assetDesc;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_group_desc")

    private String assetGroupDesc;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_series")

    private String assetSeries;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_capabilities")

    private List<String> assetCapabilities = null;

    /**
     * **参数解释**：数据集资产的上下线状态。 **约束限制**：不涉及。 **取值范围**：枚举值： - online：上线 - offline：下线 - waiting: 等待中 **默认取值**：不涉及。
     */
    public static final class StatusEnum {

        /**
         * Enum ONLINE for value: "online"
         */
        public static final StatusEnum ONLINE = new StatusEnum("online");

        /**
         * Enum OFFLINE for value: "offline"
         */
        public static final StatusEnum OFFLINE = new StatusEnum("offline");

        /**
         * Enum WAITING for value: "waiting"
         */
        public static final StatusEnum WAITING = new StatusEnum("waiting");

        private static final Map<String, StatusEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, StatusEnum> createStaticFields() {
            Map<String, StatusEnum> map = new HashMap<>();
            map.put("online", ONLINE);
            map.put("offline", OFFLINE);
            map.put("waiting", WAITING);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        StatusEnum(String value) {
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
        public static StatusEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new StatusEnum(value));
        }

        public static StatusEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof StatusEnum) {
                return this.value.equals(((StatusEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "status")

    private StatusEnum status;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enabled")

    private Boolean enabled;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "is_deleted")

    private Boolean isDeleted;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags")

    private Map<String, List<String>> tags = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "properties")

    private Properties properties;

    public UpdateAssetReq withAssetName(String assetName) {
        this.assetName = assetName;
        return this;
    }

    /**
     * **参数解释**：资产名称。 **约束限制**：1-128位字符，只包含中文、字母、数字、中划线、下划线。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return assetName
     */
    public String getAssetName() {
        return assetName;
    }

    public void setAssetName(String assetName) {
        this.assetName = assetName;
    }

    public UpdateAssetReq withAssetDesc(String assetDesc) {
        this.assetDesc = assetDesc;
        return this;
    }

    /**
     * **参数解释**：资产描述。 **约束限制**：0-512位字符，不能包含英文尖括号（即 < 或 >）。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return assetDesc
     */
    public String getAssetDesc() {
        return assetDesc;
    }

    public void setAssetDesc(String assetDesc) {
        this.assetDesc = assetDesc;
    }

    public UpdateAssetReq withAssetGroupDesc(String assetGroupDesc) {
        this.assetGroupDesc = assetGroupDesc;
        return this;
    }

    /**
     * **参数解释**：资产组描述。 **约束限制**：0-512位字符，不能包含英文尖括号（即 < 或 >）。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return assetGroupDesc
     */
    public String getAssetGroupDesc() {
        return assetGroupDesc;
    }

    public void setAssetGroupDesc(String assetGroupDesc) {
        this.assetGroupDesc = assetGroupDesc;
    }

    public UpdateAssetReq withAssetSeries(String assetSeries) {
        this.assetSeries = assetSeries;
        return this;
    }

    /**
     * **参数解释**：资产品牌，例如DeepSeek,Qwen,Wan,GPT,Llama,GLM,ERNIE,Mistral,Kimi,Other。 **约束限制**：1-40位字符，仅支持英文字母、数字、下划线和中划线。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return assetSeries
     */
    public String getAssetSeries() {
        return assetSeries;
    }

    public void setAssetSeries(String assetSeries) {
        this.assetSeries = assetSeries;
    }

    public UpdateAssetReq withAssetCapabilities(List<String> assetCapabilities) {
        this.assetCapabilities = assetCapabilities;
        return this;
    }

    public UpdateAssetReq addAssetCapabilitiesItem(String assetCapabilitiesItem) {
        if (this.assetCapabilities == null) {
            this.assetCapabilities = new ArrayList<>();
        }
        this.assetCapabilities.add(assetCapabilitiesItem);
        return this;
    }

    public UpdateAssetReq withAssetCapabilities(Consumer<List<String>> assetCapabilitiesSetter) {
        if (this.assetCapabilities == null) {
            this.assetCapabilities = new ArrayList<>();
        }
        assetCapabilitiesSetter.accept(this.assetCapabilities);
        return this;
    }

    /**
     * **参数解释**：资产能力，为自由文本字符串列表(非严格枚举)。推荐使用以下约定值：例如TextGeneration,ImageUnderstanding,ImageGeneration,VideoGeneration,AgenticRL,Other。 **约束限制**：每个元素1-40位字符，仅支持英文字母、数字、下划线和中划线；最多10个元素。
     * @return assetCapabilities
     */
    public List<String> getAssetCapabilities() {
        return assetCapabilities;
    }

    public void setAssetCapabilities(List<String> assetCapabilities) {
        this.assetCapabilities = assetCapabilities;
    }

    public UpdateAssetReq withStatus(StatusEnum status) {
        this.status = status;
        return this;
    }

    /**
     * **参数解释**：数据集资产的上下线状态。 **约束限制**：不涉及。 **取值范围**：枚举值： - online：上线 - offline：下线 - waiting: 等待中 **默认取值**：不涉及。
     * @return status
     */
    public StatusEnum getStatus() {
        return status;
    }

    public void setStatus(StatusEnum status) {
        this.status = status;
    }

    public UpdateAssetReq withEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    /**
     * **参数解释**：资产是否可用。 **约束限制**：不涉及。 **取值范围**： - true：可用 - false：不可用 **默认取值**：不涉及。
     * @return enabled
     */
    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public UpdateAssetReq withIsDeleted(Boolean isDeleted) {
        this.isDeleted = isDeleted;
        return this;
    }

    /**
     * **参数解释**：数据集资产是否被软删除。 **约束限制**：不涉及。 **取值范围**： - true：已删除 - false：未删除 **默认取值**：不涉及。
     * @return isDeleted
     */
    public Boolean getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(Boolean isDeleted) {
        this.isDeleted = isDeleted;
    }

    public UpdateAssetReq withTags(Map<String, List<String>> tags) {
        this.tags = tags;
        return this;
    }

    public UpdateAssetReq putTagsItem(String key, List<String> tagsItem) {
        if (this.tags == null) {
            this.tags = new HashMap<>();
        }
        this.tags.put(key, tagsItem);
        return this;
    }

    public UpdateAssetReq withTags(Consumer<Map<String, List<String>>> tagsSetter) {
        if (this.tags == null) {
            this.tags = new HashMap<>();
        }
        tagsSetter.accept(this.tags);
        return this;
    }

    /**
     * **参数解释**：资产tag。 **约束限制**：不涉及。
     * @return tags
     */
    public Map<String, List<String>> getTags() {
        return tags;
    }

    public void setTags(Map<String, List<String>> tags) {
        this.tags = tags;
    }

    public UpdateAssetReq withProperties(Properties properties) {
        this.properties = properties;
        return this;
    }

    public UpdateAssetReq withProperties(Consumer<Properties> propertiesSetter) {
        if (this.properties == null) {
            this.properties = new Properties();
            propertiesSetter.accept(this.properties);
        }

        return this;
    }

    /**
     * Get properties
     * @return properties
     */
    public Properties getProperties() {
        return properties;
    }

    public void setProperties(Properties properties) {
        this.properties = properties;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UpdateAssetReq that = (UpdateAssetReq) obj;
        return Objects.equals(this.assetName, that.assetName) && Objects.equals(this.assetDesc, that.assetDesc)
            && Objects.equals(this.assetGroupDesc, that.assetGroupDesc)
            && Objects.equals(this.assetSeries, that.assetSeries)
            && Objects.equals(this.assetCapabilities, that.assetCapabilities)
            && Objects.equals(this.status, that.status) && Objects.equals(this.enabled, that.enabled)
            && Objects.equals(this.isDeleted, that.isDeleted) && Objects.equals(this.tags, that.tags)
            && Objects.equals(this.properties, that.properties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(assetName,
            assetDesc,
            assetGroupDesc,
            assetSeries,
            assetCapabilities,
            status,
            enabled,
            isDeleted,
            tags,
            properties);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UpdateAssetReq {\n");
        sb.append("    assetName: ").append(toIndentedString(assetName)).append("\n");
        sb.append("    assetDesc: ").append(toIndentedString(assetDesc)).append("\n");
        sb.append("    assetGroupDesc: ").append(toIndentedString(assetGroupDesc)).append("\n");
        sb.append("    assetSeries: ").append(toIndentedString(assetSeries)).append("\n");
        sb.append("    assetCapabilities: ").append(toIndentedString(assetCapabilities)).append("\n");
        sb.append("    status: ").append(toIndentedString(status)).append("\n");
        sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
        sb.append("    isDeleted: ").append(toIndentedString(isDeleted)).append("\n");
        sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
        sb.append("    properties: ").append(toIndentedString(properties)).append("\n");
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
