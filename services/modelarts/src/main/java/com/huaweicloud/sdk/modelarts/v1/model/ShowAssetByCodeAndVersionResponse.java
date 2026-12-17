package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import com.huaweicloud.sdk.core.SdkResponse;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Response Object
 */
public class ShowAssetByCodeAndVersionResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_id")

    private String assetId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "parent_asset_id")

    private String parentAssetId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "root_asset_id")

    private String rootAssetId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "api_version")

    private String apiVersion;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_name")

    private String assetName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_group_id")

    private String assetGroupId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "workspace_id")

    private String workspaceId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_type")

    private String assetType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "sub_asset_type")

    private String subAssetType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_desc")

    private String assetDesc;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_code")

    private String assetCode;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_version")

    private String assetVersion;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags")

    private Map<String, List<String>> tags = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "support_actions")

    private List<String> supportActions = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_location")

    private String assetLocation;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "actions")

    private List<AssetActionRsp> actions = null;

    /**
     * **参数解释**：资产状态。 **取值范围**：枚举值: - online: 上线 - offline: 下线 - waiting: 等待中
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
    @JsonProperty(value = "dataset_usage")

    private String datasetUsage;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "dataset_file_formats")

    private List<String> datasetFileFormats = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "dataset_type")

    private String datasetType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "dataset_sub_type")

    private String datasetSubType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "dataset_schema_format")

    private String datasetSchemaFormat;

    public ShowAssetByCodeAndVersionResponse withAssetId(String assetId) {
        this.assetId = assetId;
        return this;
    }

    /**
     * **参数解释**：资产id。 **取值范围**：不涉及。
     * @return assetId
     */
    public String getAssetId() {
        return assetId;
    }

    public void setAssetId(String assetId) {
        this.assetId = assetId;
    }

    public ShowAssetByCodeAndVersionResponse withParentAssetId(String parentAssetId) {
        this.parentAssetId = parentAssetId;
        return this;
    }

    /**
     * **参数解释**：父资产id。 **取值范围**：不涉及。
     * @return parentAssetId
     */
    public String getParentAssetId() {
        return parentAssetId;
    }

    public void setParentAssetId(String parentAssetId) {
        this.parentAssetId = parentAssetId;
    }

    public ShowAssetByCodeAndVersionResponse withRootAssetId(String rootAssetId) {
        this.rootAssetId = rootAssetId;
        return this;
    }

    /**
     * **参数解释**：根资产id。 **取值范围**：不涉及。
     * @return rootAssetId
     */
    public String getRootAssetId() {
        return rootAssetId;
    }

    public void setRootAssetId(String rootAssetId) {
        this.rootAssetId = rootAssetId;
    }

    public ShowAssetByCodeAndVersionResponse withApiVersion(String apiVersion) {
        this.apiVersion = apiVersion;
        return this;
    }

    /**
     * **参数解释**：资产API版本。 **取值范围**：v1,v2。
     * @return apiVersion
     */
    public String getApiVersion() {
        return apiVersion;
    }

    public void setApiVersion(String apiVersion) {
        this.apiVersion = apiVersion;
    }

    public ShowAssetByCodeAndVersionResponse withAssetName(String assetName) {
        this.assetName = assetName;
        return this;
    }

    /**
     * **参数解释**：资产名称。 **取值范围**：不涉及。
     * @return assetName
     */
    public String getAssetName() {
        return assetName;
    }

    public void setAssetName(String assetName) {
        this.assetName = assetName;
    }

    public ShowAssetByCodeAndVersionResponse withAssetGroupId(String assetGroupId) {
        this.assetGroupId = assetGroupId;
        return this;
    }

    /**
     * **参数解释**：需要加入的资产组id。 **取值范围**：0-36位字符，已存在的组id。
     * @return assetGroupId
     */
    public String getAssetGroupId() {
        return assetGroupId;
    }

    public void setAssetGroupId(String assetGroupId) {
        this.assetGroupId = assetGroupId;
    }

    public ShowAssetByCodeAndVersionResponse withWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }

    /**
     * **参数解释**：工作空间ID，[获取方法请参见[查询工作空间列表](ListWorkspace.xml)。]未创建工作空间时默认值为“0”，存在创建并使用的工作空间，以实际取值为准。 **取值范围**：1-32位字母，数字。
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return workspaceId;
    }

    public void setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
    }

    public ShowAssetByCodeAndVersionResponse withAssetType(String assetType) {
        this.assetType = assetType;
        return this;
    }

    /**
     * **参数解释**：资产类型。 **取值范围**：枚举值： - TEMPLATE: 模板资产 - DATASET: 数据集资产 - WORKFLOW: 工作流资产 - IMAGE: 镜像资产 - ALGORITHM：算法资产 - MODEL: 模型资产 - DATASET_TEMPLATE: 数据集模板资产
     * @return assetType
     */
    public String getAssetType() {
        return assetType;
    }

    public void setAssetType(String assetType) {
        this.assetType = assetType;
    }

    public ShowAssetByCodeAndVersionResponse withSubAssetType(String subAssetType) {
        this.subAssetType = subAssetType;
        return this;
    }

    /**
     * **参数解释**：资产子类型。 **取值范围**：不涉及。
     * @return subAssetType
     */
    public String getSubAssetType() {
        return subAssetType;
    }

    public void setSubAssetType(String subAssetType) {
        this.subAssetType = subAssetType;
    }

    public ShowAssetByCodeAndVersionResponse withAssetDesc(String assetDesc) {
        this.assetDesc = assetDesc;
        return this;
    }

    /**
     * **参数解释**：资产描述。 **取值范围**：不涉及。
     * @return assetDesc
     */
    public String getAssetDesc() {
        return assetDesc;
    }

    public void setAssetDesc(String assetDesc) {
        this.assetDesc = assetDesc;
    }

    public ShowAssetByCodeAndVersionResponse withAssetCode(String assetCode) {
        this.assetCode = assetCode;
        return this;
    }

    /**
     * **参数解释**：资产code。 **取值范围**：1-60字符，英文字母，数字，中划线，下划线，点。
     * @return assetCode
     */
    public String getAssetCode() {
        return assetCode;
    }

    public void setAssetCode(String assetCode) {
        this.assetCode = assetCode;
    }

    public ShowAssetByCodeAndVersionResponse withAssetVersion(String assetVersion) {
        this.assetVersion = assetVersion;
        return this;
    }

    /**
     * **参数解释**：资产版本。 **取值范围**：数字或格式为x.y.z，x,y,z为数字。
     * @return assetVersion
     */
    public String getAssetVersion() {
        return assetVersion;
    }

    public void setAssetVersion(String assetVersion) {
        this.assetVersion = assetVersion;
    }

    public ShowAssetByCodeAndVersionResponse withTags(Map<String, List<String>> tags) {
        this.tags = tags;
        return this;
    }

    public ShowAssetByCodeAndVersionResponse putTagsItem(String key, List<String> tagsItem) {
        if (this.tags == null) {
            this.tags = new HashMap<>();
        }
        this.tags.put(key, tagsItem);
        return this;
    }

    public ShowAssetByCodeAndVersionResponse withTags(Consumer<Map<String, List<String>>> tagsSetter) {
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

    public ShowAssetByCodeAndVersionResponse withSupportActions(List<String> supportActions) {
        this.supportActions = supportActions;
        return this;
    }

    public ShowAssetByCodeAndVersionResponse addSupportActionsItem(String supportActionsItem) {
        if (this.supportActions == null) {
            this.supportActions = new ArrayList<>();
        }
        this.supportActions.add(supportActionsItem);
        return this;
    }

    public ShowAssetByCodeAndVersionResponse withSupportActions(Consumer<List<String>> supportActionsSetter) {
        if (this.supportActions == null) {
            this.supportActions = new ArrayList<>();
        }
        supportActionsSetter.accept(this.supportActions);
        return this;
    }

    /**
     * **参数解释**：资产支持的操作列表，例如监督微调:SFT,LORA微调:LORA,在线部署:ONLINE-DEPLOY,强化学习:AgenticRL。 **约束限制**：不涉及。
     * @return supportActions
     */
    public List<String> getSupportActions() {
        return supportActions;
    }

    public void setSupportActions(List<String> supportActions) {
        this.supportActions = supportActions;
    }

    public ShowAssetByCodeAndVersionResponse withAssetLocation(String assetLocation) {
        this.assetLocation = assetLocation;
        return this;
    }

    /**
     * **参数解释**：资产文件存储地址,支持OBS（对象存储服务）协议的URL和相对路径。 **取值范围**：0-1024位字符。
     * @return assetLocation
     */
    public String getAssetLocation() {
        return assetLocation;
    }

    public void setAssetLocation(String assetLocation) {
        this.assetLocation = assetLocation;
    }

    public ShowAssetByCodeAndVersionResponse withActions(List<AssetActionRsp> actions) {
        this.actions = actions;
        return this;
    }

    public ShowAssetByCodeAndVersionResponse addActionsItem(AssetActionRsp actionsItem) {
        if (this.actions == null) {
            this.actions = new ArrayList<>();
        }
        this.actions.add(actionsItem);
        return this;
    }

    public ShowAssetByCodeAndVersionResponse withActions(Consumer<List<AssetActionRsp>> actionsSetter) {
        if (this.actions == null) {
            this.actions = new ArrayList<>();
        }
        actionsSetter.accept(this.actions);
        return this;
    }

    /**
     * **参数解释**：资产可执行操作详情配置。 **约束限制**：不涉及。
     * @return actions
     */
    public List<AssetActionRsp> getActions() {
        return actions;
    }

    public void setActions(List<AssetActionRsp> actions) {
        this.actions = actions;
    }

    public ShowAssetByCodeAndVersionResponse withStatus(StatusEnum status) {
        this.status = status;
        return this;
    }

    /**
     * **参数解释**：资产状态。 **取值范围**：枚举值: - online: 上线 - offline: 下线 - waiting: 等待中
     * @return status
     */
    public StatusEnum getStatus() {
        return status;
    }

    public void setStatus(StatusEnum status) {
        this.status = status;
    }

    public ShowAssetByCodeAndVersionResponse withDatasetUsage(String datasetUsage) {
        this.datasetUsage = datasetUsage;
        return this;
    }

    /**
     * **参数解释**：数据集用途。 **取值范围**：1-40位字符。
     * @return datasetUsage
     */
    public String getDatasetUsage() {
        return datasetUsage;
    }

    public void setDatasetUsage(String datasetUsage) {
        this.datasetUsage = datasetUsage;
    }

    public ShowAssetByCodeAndVersionResponse withDatasetFileFormats(List<String> datasetFileFormats) {
        this.datasetFileFormats = datasetFileFormats;
        return this;
    }

    public ShowAssetByCodeAndVersionResponse addDatasetFileFormatsItem(String datasetFileFormatsItem) {
        if (this.datasetFileFormats == null) {
            this.datasetFileFormats = new ArrayList<>();
        }
        this.datasetFileFormats.add(datasetFileFormatsItem);
        return this;
    }

    public ShowAssetByCodeAndVersionResponse withDatasetFileFormats(Consumer<List<String>> datasetFileFormatsSetter) {
        if (this.datasetFileFormats == null) {
            this.datasetFileFormats = new ArrayList<>();
        }
        datasetFileFormatsSetter.accept(this.datasetFileFormats);
        return this;
    }

    /**
     * **参数解释**：数据集存储格式，例如JSONL，TXT，MOBI，EPUB，DOCX，PDF。 **约束限制**：1-40位字符。
     * @return datasetFileFormats
     */
    public List<String> getDatasetFileFormats() {
        return datasetFileFormats;
    }

    public void setDatasetFileFormats(List<String> datasetFileFormats) {
        this.datasetFileFormats = datasetFileFormats;
    }

    public ShowAssetByCodeAndVersionResponse withDatasetType(String datasetType) {
        this.datasetType = datasetType;
        return this;
    }

    /**
     * **参数解释**：数据集模态划分，如音频，图像，视频。 **取值范围**：1-40位字符。
     * @return datasetType
     */
    public String getDatasetType() {
        return datasetType;
    }

    public void setDatasetType(String datasetType) {
        this.datasetType = datasetType;
    }

    public ShowAssetByCodeAndVersionResponse withDatasetSubType(String datasetSubType) {
        this.datasetSubType = datasetSubType;
        return this;
    }

    /**
     * **参数解释**：数据集模态细分值，如语义分割。 **取值范围**：1-40位字符。
     * @return datasetSubType
     */
    public String getDatasetSubType() {
        return datasetSubType;
    }

    public void setDatasetSubType(String datasetSubType) {
        this.datasetSubType = datasetSubType;
    }

    public ShowAssetByCodeAndVersionResponse withDatasetSchemaFormat(String datasetSchemaFormat) {
        this.datasetSchemaFormat = datasetSchemaFormat;
        return this;
    }

    /**
     * **参数解释**：数据集逻辑规范，如盘古格式。 **取值范围**：1-40位字符。
     * @return datasetSchemaFormat
     */
    public String getDatasetSchemaFormat() {
        return datasetSchemaFormat;
    }

    public void setDatasetSchemaFormat(String datasetSchemaFormat) {
        this.datasetSchemaFormat = datasetSchemaFormat;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ShowAssetByCodeAndVersionResponse that = (ShowAssetByCodeAndVersionResponse) obj;
        return Objects.equals(this.assetId, that.assetId) && Objects.equals(this.parentAssetId, that.parentAssetId)
            && Objects.equals(this.rootAssetId, that.rootAssetId) && Objects.equals(this.apiVersion, that.apiVersion)
            && Objects.equals(this.assetName, that.assetName) && Objects.equals(this.assetGroupId, that.assetGroupId)
            && Objects.equals(this.workspaceId, that.workspaceId) && Objects.equals(this.assetType, that.assetType)
            && Objects.equals(this.subAssetType, that.subAssetType) && Objects.equals(this.assetDesc, that.assetDesc)
            && Objects.equals(this.assetCode, that.assetCode) && Objects.equals(this.assetVersion, that.assetVersion)
            && Objects.equals(this.tags, that.tags) && Objects.equals(this.supportActions, that.supportActions)
            && Objects.equals(this.assetLocation, that.assetLocation) && Objects.equals(this.actions, that.actions)
            && Objects.equals(this.status, that.status) && Objects.equals(this.datasetUsage, that.datasetUsage)
            && Objects.equals(this.datasetFileFormats, that.datasetFileFormats)
            && Objects.equals(this.datasetType, that.datasetType)
            && Objects.equals(this.datasetSubType, that.datasetSubType)
            && Objects.equals(this.datasetSchemaFormat, that.datasetSchemaFormat);
    }

    @Override
    public int hashCode() {
        return Objects.hash(assetId,
            parentAssetId,
            rootAssetId,
            apiVersion,
            assetName,
            assetGroupId,
            workspaceId,
            assetType,
            subAssetType,
            assetDesc,
            assetCode,
            assetVersion,
            tags,
            supportActions,
            assetLocation,
            actions,
            status,
            datasetUsage,
            datasetFileFormats,
            datasetType,
            datasetSubType,
            datasetSchemaFormat);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ShowAssetByCodeAndVersionResponse {\n");
        sb.append("    assetId: ").append(toIndentedString(assetId)).append("\n");
        sb.append("    parentAssetId: ").append(toIndentedString(parentAssetId)).append("\n");
        sb.append("    rootAssetId: ").append(toIndentedString(rootAssetId)).append("\n");
        sb.append("    apiVersion: ").append(toIndentedString(apiVersion)).append("\n");
        sb.append("    assetName: ").append(toIndentedString(assetName)).append("\n");
        sb.append("    assetGroupId: ").append(toIndentedString(assetGroupId)).append("\n");
        sb.append("    workspaceId: ").append(toIndentedString(workspaceId)).append("\n");
        sb.append("    assetType: ").append(toIndentedString(assetType)).append("\n");
        sb.append("    subAssetType: ").append(toIndentedString(subAssetType)).append("\n");
        sb.append("    assetDesc: ").append(toIndentedString(assetDesc)).append("\n");
        sb.append("    assetCode: ").append(toIndentedString(assetCode)).append("\n");
        sb.append("    assetVersion: ").append(toIndentedString(assetVersion)).append("\n");
        sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
        sb.append("    supportActions: ").append(toIndentedString(supportActions)).append("\n");
        sb.append("    assetLocation: ").append(toIndentedString(assetLocation)).append("\n");
        sb.append("    actions: ").append(toIndentedString(actions)).append("\n");
        sb.append("    status: ").append(toIndentedString(status)).append("\n");
        sb.append("    datasetUsage: ").append(toIndentedString(datasetUsage)).append("\n");
        sb.append("    datasetFileFormats: ").append(toIndentedString(datasetFileFormats)).append("\n");
        sb.append("    datasetType: ").append(toIndentedString(datasetType)).append("\n");
        sb.append("    datasetSubType: ").append(toIndentedString(datasetSubType)).append("\n");
        sb.append("    datasetSchemaFormat: ").append(toIndentedString(datasetSchemaFormat)).append("\n");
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
