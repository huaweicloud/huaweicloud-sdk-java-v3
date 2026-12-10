package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Request Object
 */
public class ListAssetRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "sort_dir")

    private String sortDir;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "sort_key")

    private String sortKey;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "limit")

    private Integer limit;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "offset")

    private Integer offset;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "workspace_id")

    private String workspaceId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_name")

    private String assetName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_type")

    private List<String> assetType = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_source")

    private String assetSource;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_source_type")

    private String assetSourceType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_code")

    private String assetCode;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_version")

    private String assetVersion;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_group_id")

    private String assetGroupId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "filter_all_version")

    private Boolean filterAllVersion;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "support_actions")

    private List<String> supportActions = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tag")

    private List<String> tag = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "is_mine")

    private Boolean isMine;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "with_actions")

    private Boolean withActions;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_series")

    private String assetSeries;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_capabilities")

    private List<String> assetCapabilities = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_scenes")

    private List<String> assetScenes = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "root_asset_id")

    private String rootAssetId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "parent_asset_id")

    private String parentAssetId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "is_deleted")

    private Boolean isDeleted;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_ids")

    private List<String> assetIds = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tag_mode")

    private String tagMode;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "dataset_usage")

    private String datasetUsage;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "status")

    private String status;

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

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "creator")

    private String creator;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "data_source_id")

    private String dataSourceId;

    public ListAssetRequest withSortDir(String sortDir) {
        this.sortDir = sortDir;
        return this;
    }

    /**
     * **参数解释**：排序方向。 **约束限制**：不涉及。 **取值范围**： 枚举值： - ASC: 升序 - DESC: 降序。 **默认取值**：DESC。
     * @return sortDir
     */
    public String getSortDir() {
        return sortDir;
    }

    public void setSortDir(String sortDir) {
        this.sortDir = sortDir;
    }

    public ListAssetRequest withSortKey(String sortKey) {
        this.sortKey = sortKey;
        return this;
    }

    /**
     * **参数解释**：排序字段。 **约束限制**：不涉及。 **取值范围**：枚举值： - created_at: 创建时间 - updated_at: 更新时间。 **默认取值**：created_at。
     * @return sortKey
     */
    public String getSortKey() {
        return sortKey;
    }

    public void setSortKey(String sortKey) {
        this.sortKey = sortKey;
    }

    public ListAssetRequest withLimit(Integer limit) {
        this.limit = limit;
        return this;
    }

    /**
     * **参数解释**：限制量，单次查询总量，必须由数字组成。 **约束限制**：不涉及。 **取值范围**：1-1000。 **默认取值**：100。
     * minimum: 1
     * maximum: 1000
     * @return limit
     */
    public Integer getLimit() {
        return limit;
    }

    public void setLimit(Integer limit) {
        this.limit = limit;
    }

    public ListAssetRequest withOffset(Integer offset) {
        this.offset = offset;
        return this;
    }

    /**
     * **参数解释**：偏移量，查询起始偏移，必须由数字组成。 **约束限制**：不涉及。 **取值范围**0-100000000。 **默认取值**：0。
     * minimum: 0
     * maximum: 100000000
     * @return offset
     */
    public Integer getOffset() {
        return offset;
    }

    public void setOffset(Integer offset) {
        this.offset = offset;
    }

    public ListAssetRequest withWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }

    /**
     * 工作空间ID。[获取方法请参见[查询工作空间列表](ListWorkspace.xml)。](tag:hc)未创建工作空间时默认值为“0”，存在创建并使用的工作空间，以实际取值为准。
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return workspaceId;
    }

    public void setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
    }

    public ListAssetRequest withAssetName(String assetName) {
        this.assetName = assetName;
        return this;
    }

    /**
     * **参数解释**：资产名称,支持英文字母，数字，中划线，下划线，点，空格，中文汉字。 **约束限制**：1-128位字符。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return assetName
     */
    public String getAssetName() {
        return assetName;
    }

    public void setAssetName(String assetName) {
        this.assetName = assetName;
    }

    public ListAssetRequest withAssetType(List<String> assetType) {
        this.assetType = assetType;
        return this;
    }

    public ListAssetRequest addAssetTypeItem(String assetTypeItem) {
        if (this.assetType == null) {
            this.assetType = new ArrayList<>();
        }
        this.assetType.add(assetTypeItem);
        return this;
    }

    public ListAssetRequest withAssetType(Consumer<List<String>> assetTypeSetter) {
        if (this.assetType == null) {
            this.assetType = new ArrayList<>();
        }
        assetTypeSetter.accept(this.assetType);
        return this;
    }

    /**
     * **参数解释**: 资产类型。 **约束限制**: 枚举值: - MODEL: 模型资产 - TEMPLATE: 模板资产 - DATASET: 数据集资产 - WORKFLOW: 工作流资产 - IMAGE: 镜像资产 - ALGORITHM: 算法资产 - DATASET_TEMPLATE: 数据集模板资产 - DATA_OPERATOR: 算子镜像资产 **默认取值**: 不涉及。
     * @return assetType
     */
    public List<String> getAssetType() {
        return assetType;
    }

    public void setAssetType(List<String> assetType) {
        this.assetType = assetType;
    }

    public ListAssetRequest withAssetSource(String assetSource) {
        this.assetSource = assetSource;
        return this;
    }

    /**
     * **参数解释**：资产来源。 **约束限制**：不涉及。 **取值范围**：枚举值: - Preset: 预置资产 - Publish: 用户发布资产 - Import: 用户导入资产 **默认取值**：不涉及。
     * @return assetSource
     */
    public String getAssetSource() {
        return assetSource;
    }

    public void setAssetSource(String assetSource) {
        this.assetSource = assetSource;
    }

    public ListAssetRequest withAssetSourceType(String assetSourceType) {
        this.assetSourceType = assetSourceType;
        return this;
    }

    /**
     * **参数解释**：用户资产来源。 **约束限制**：1-60位字符，英文字母，数字，下划线、中划线。 **取值范围**：preset_train：精调，custom_train：自定义训练，AgenticRL：强化学习。 **默认取值**：不涉及。
     * @return assetSourceType
     */
    public String getAssetSourceType() {
        return assetSourceType;
    }

    public void setAssetSourceType(String assetSourceType) {
        this.assetSourceType = assetSourceType;
    }

    public ListAssetRequest withAssetCode(String assetCode) {
        this.assetCode = assetCode;
        return this;
    }

    /**
     * **参数解释**：资产编码。 **约束限制**：1-60字母，数字，中划线，下划线，点。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return assetCode
     */
    public String getAssetCode() {
        return assetCode;
    }

    public void setAssetCode(String assetCode) {
        this.assetCode = assetCode;
    }

    public ListAssetRequest withAssetVersion(String assetVersion) {
        this.assetVersion = assetVersion;
        return this;
    }

    /**
     * **参数解释**：资产版本。 **约束限制**：数字或格式为x.y.z，x,y,z为数字。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return assetVersion
     */
    public String getAssetVersion() {
        return assetVersion;
    }

    public void setAssetVersion(String assetVersion) {
        this.assetVersion = assetVersion;
    }

    public ListAssetRequest withAssetGroupId(String assetGroupId) {
        this.assetGroupId = assetGroupId;
        return this;
    }

    /**
     * **参数解释**：资产归属的资产组id，带有该字段将在同一个资产库中所有版本进行条件筛选，否则会筛选所有资产库中的主版本。 **约束限制**：1-36字母数字，下划线，中划线。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return assetGroupId
     */
    public String getAssetGroupId() {
        return assetGroupId;
    }

    public void setAssetGroupId(String assetGroupId) {
        this.assetGroupId = assetGroupId;
    }

    public ListAssetRequest withFilterAllVersion(Boolean filterAllVersion) {
        this.filterAllVersion = filterAllVersion;
        return this;
    }

    /**
     * **参数解释**：是否过滤所有版本。 **约束限制**：不涉及。 **取值范围**：不涉及。 **默认取值**：false。
     * @return filterAllVersion
     */
    public Boolean getFilterAllVersion() {
        return filterAllVersion;
    }

    public void setFilterAllVersion(Boolean filterAllVersion) {
        this.filterAllVersion = filterAllVersion;
    }

    public ListAssetRequest withSupportActions(List<String> supportActions) {
        this.supportActions = supportActions;
        return this;
    }

    public ListAssetRequest addSupportActionsItem(String supportActionsItem) {
        if (this.supportActions == null) {
            this.supportActions = new ArrayList<>();
        }
        this.supportActions.add(supportActionsItem);
        return this;
    }

    public ListAssetRequest withSupportActions(Consumer<List<String>> supportActionsSetter) {
        if (this.supportActions == null) {
            this.supportActions = new ArrayList<>();
        }
        supportActionsSetter.accept(this.supportActions);
        return this;
    }

    /**
     * **参数解释**：资产支持的操作列表，例如SFT：监督微调，LORA微调:LORA，在线部署：ONLINE-DEPLOY，强化学习：AgenticRL。 **约束限制**：每个元素1-30位字符，英文字母，数字，下划线，中划线；最多10个元素。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return supportActions
     */
    public List<String> getSupportActions() {
        return supportActions;
    }

    public void setSupportActions(List<String> supportActions) {
        this.supportActions = supportActions;
    }

    public ListAssetRequest withTag(List<String> tag) {
        this.tag = tag;
        return this;
    }

    public ListAssetRequest addTagItem(String tagItem) {
        if (this.tag == null) {
            this.tag = new ArrayList<>();
        }
        this.tag.add(tagItem);
        return this;
    }

    public ListAssetRequest withTag(Consumer<List<String>> tagSetter) {
        if (this.tag == null) {
            this.tag = new ArrayList<>();
        }
        tagSetter.accept(this.tag);
        return this;
    }

    /**
     * **参数解释**：检索资产时的标签，根据不同资产类型，条件可能不同。 - 需要匹配一个key对应一个value时格式为key=value - 需要匹配一个key对应多个value中的任意一个时格式为key=value1|value2|value3 - 需要匹配多个条件同时满足时key1=value1,key2=value2 - 如果需要实现模糊匹配格式为key1%=value2（右匹配）key2=%value2（左匹配） **约束限制**：不涉及。
     * @return tag
     */
    public List<String> getTag() {
        return tag;
    }

    public void setTag(List<String> tag) {
        this.tag = tag;
    }

    public ListAssetRequest withIsMine(Boolean isMine) {
        this.isMine = isMine;
        return this;
    }

    /**
     * **参数解释**：过滤我创建的资产，boolean类型，取值true：查询我创建的资产，取值false：查询所有资产。 **约束限制**：不涉及。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return isMine
     */
    public Boolean getIsMine() {
        return isMine;
    }

    public void setIsMine(Boolean isMine) {
        this.isMine = isMine;
    }

    public ListAssetRequest withWithActions(Boolean withActions) {
        this.withActions = withActions;
        return this;
    }

    /**
     * **参数解释**：列表查询是否包含action。 **约束限制**：不涉及。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return withActions
     */
    public Boolean getWithActions() {
        return withActions;
    }

    public void setWithActions(Boolean withActions) {
        this.withActions = withActions;
    }

    public ListAssetRequest withAssetSeries(String assetSeries) {
        this.assetSeries = assetSeries;
        return this;
    }

    /**
     * **参数解释**：资产品牌，例如DeepSeek,Qwen,Wan,GPT,Llama,GLM,ERNIE,Mistral,Kimi,Other。 **约束限制**：不涉及。 **取值范围**：0-100位。 **默认取值**：不涉及。
     * @return assetSeries
     */
    public String getAssetSeries() {
        return assetSeries;
    }

    public void setAssetSeries(String assetSeries) {
        this.assetSeries = assetSeries;
    }

    public ListAssetRequest withAssetCapabilities(List<String> assetCapabilities) {
        this.assetCapabilities = assetCapabilities;
        return this;
    }

    public ListAssetRequest addAssetCapabilitiesItem(String assetCapabilitiesItem) {
        if (this.assetCapabilities == null) {
            this.assetCapabilities = new ArrayList<>();
        }
        this.assetCapabilities.add(assetCapabilitiesItem);
        return this;
    }

    public ListAssetRequest withAssetCapabilities(Consumer<List<String>> assetCapabilitiesSetter) {
        if (this.assetCapabilities == null) {
            this.assetCapabilities = new ArrayList<>();
        }
        assetCapabilitiesSetter.accept(this.assetCapabilities);
        return this;
    }

    /**
     * **参数解释**：资产能力，为自由文本字符串列表(非严格枚举)。推荐使用以下约定值：例如TextGeneration,ImageUnderstanding,ImageGeneration,VideoGeneration,AgenticRL,Other。 **约束限制**：每个元素为1-40位字符；最多10个元素。
     * @return assetCapabilities
     */
    public List<String> getAssetCapabilities() {
        return assetCapabilities;
    }

    public void setAssetCapabilities(List<String> assetCapabilities) {
        this.assetCapabilities = assetCapabilities;
    }

    public ListAssetRequest withAssetScenes(List<String> assetScenes) {
        this.assetScenes = assetScenes;
        return this;
    }

    public ListAssetRequest addAssetScenesItem(String assetScenesItem) {
        if (this.assetScenes == null) {
            this.assetScenes = new ArrayList<>();
        }
        this.assetScenes.add(assetScenesItem);
        return this;
    }

    public ListAssetRequest withAssetScenes(Consumer<List<String>> assetScenesSetter) {
        if (this.assetScenes == null) {
            this.assetScenes = new ArrayList<>();
        }
        assetScenesSetter.accept(this.assetScenes);
        return this;
    }

    /**
     * **参数解释**：资产场景，如DeepThinking。 **约束限制**：不涉及。
     * @return assetScenes
     */
    public List<String> getAssetScenes() {
        return assetScenes;
    }

    public void setAssetScenes(List<String> assetScenes) {
        this.assetScenes = assetScenes;
    }

    public ListAssetRequest withRootAssetId(String rootAssetId) {
        this.rootAssetId = rootAssetId;
        return this;
    }

    /**
     * **参数解释**：根资产id。 **约束限制**：1-36个字符，英文字母，数字，中划线，下划线。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return rootAssetId
     */
    public String getRootAssetId() {
        return rootAssetId;
    }

    public void setRootAssetId(String rootAssetId) {
        this.rootAssetId = rootAssetId;
    }

    public ListAssetRequest withParentAssetId(String parentAssetId) {
        this.parentAssetId = parentAssetId;
        return this;
    }

    /**
     * **参数解释**：父资产id。 **约束限制**：1-36个字符，英文字母，数字，中划线，下划线。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return parentAssetId
     */
    public String getParentAssetId() {
        return parentAssetId;
    }

    public void setParentAssetId(String parentAssetId) {
        this.parentAssetId = parentAssetId;
    }

    public ListAssetRequest withIsDeleted(Boolean isDeleted) {
        this.isDeleted = isDeleted;
        return this;
    }

    /**
     * **参数解释**：是否返回软删除的资产。 **约束限制**：不涉及。 **取值范围**：不涉及。 **默认取值**：false。
     * @return isDeleted
     */
    public Boolean getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(Boolean isDeleted) {
        this.isDeleted = isDeleted;
    }

    public ListAssetRequest withAssetIds(List<String> assetIds) {
        this.assetIds = assetIds;
        return this;
    }

    public ListAssetRequest addAssetIdsItem(String assetIdsItem) {
        if (this.assetIds == null) {
            this.assetIds = new ArrayList<>();
        }
        this.assetIds.add(assetIdsItem);
        return this;
    }

    public ListAssetRequest withAssetIds(Consumer<List<String>> assetIdsSetter) {
        if (this.assetIds == null) {
            this.assetIds = new ArrayList<>();
        }
        assetIdsSetter.accept(this.assetIds);
        return this;
    }

    /**
     * **参数解释**：资产id。 **约束限制**：0-100个。
     * @return assetIds
     */
    public List<String> getAssetIds() {
        return assetIds;
    }

    public void setAssetIds(List<String> assetIds) {
        this.assetIds = assetIds;
    }

    public ListAssetRequest withTagMode(String tagMode) {
        this.tagMode = tagMode;
        return this;
    }

    /**
     * **参数解释**：tag组合方式 **约束限制**：不涉及。 **取值范围**：and：与，or：或。 **默认取值**：and。
     * @return tagMode
     */
    public String getTagMode() {
        return tagMode;
    }

    public void setTagMode(String tagMode) {
        this.tagMode = tagMode;
    }

    public ListAssetRequest withDatasetUsage(String datasetUsage) {
        this.datasetUsage = datasetUsage;
        return this;
    }

    /**
     * **参数解释**：数据集用途，例如 GENERAL：通用数据集、EVAL：评测集。 **约束限制**：1-40位字符，英文字母，数字，下划线，中划线。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return datasetUsage
     */
    public String getDatasetUsage() {
        return datasetUsage;
    }

    public void setDatasetUsage(String datasetUsage) {
        this.datasetUsage = datasetUsage;
    }

    public ListAssetRequest withStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * **参数解释**：资产状态。 **约束限制**：不涉及。 **取值范围**：枚举值: - online: 上线 - offline: 下线 - waiting: 等待中 **默认取值**：不涉及。
     * @return status
     */
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public ListAssetRequest withDatasetFileFormats(List<String> datasetFileFormats) {
        this.datasetFileFormats = datasetFileFormats;
        return this;
    }

    public ListAssetRequest addDatasetFileFormatsItem(String datasetFileFormatsItem) {
        if (this.datasetFileFormats == null) {
            this.datasetFileFormats = new ArrayList<>();
        }
        this.datasetFileFormats.add(datasetFileFormatsItem);
        return this;
    }

    public ListAssetRequest withDatasetFileFormats(Consumer<List<String>> datasetFileFormatsSetter) {
        if (this.datasetFileFormats == null) {
            this.datasetFileFormats = new ArrayList<>();
        }
        datasetFileFormatsSetter.accept(this.datasetFileFormats);
        return this;
    }

    /**
     * **参数解释**：数据集存储格式，例如JSONL，TXT，MOBI，EPUB，DOCX，PDF。 **约束限制**：不涉及。
     * @return datasetFileFormats
     */
    public List<String> getDatasetFileFormats() {
        return datasetFileFormats;
    }

    public void setDatasetFileFormats(List<String> datasetFileFormats) {
        this.datasetFileFormats = datasetFileFormats;
    }

    public ListAssetRequest withDatasetType(String datasetType) {
        this.datasetType = datasetType;
        return this;
    }

    /**
     * **参数解释**：数据集模态划分，如音频，图像，视频。 **约束限制**：1-40位字符，英文字母，数字，下划线，中划线。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return datasetType
     */
    public String getDatasetType() {
        return datasetType;
    }

    public void setDatasetType(String datasetType) {
        this.datasetType = datasetType;
    }

    public ListAssetRequest withDatasetSubType(String datasetSubType) {
        this.datasetSubType = datasetSubType;
        return this;
    }

    /**
     * **参数解释**：数据集模态细分值，如语义分割。 **约束限制**：1-40位字符。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return datasetSubType
     */
    public String getDatasetSubType() {
        return datasetSubType;
    }

    public void setDatasetSubType(String datasetSubType) {
        this.datasetSubType = datasetSubType;
    }

    public ListAssetRequest withDatasetSchemaFormat(String datasetSchemaFormat) {
        this.datasetSchemaFormat = datasetSchemaFormat;
        return this;
    }

    /**
     * **参数解释**：数据集逻辑规范，如盘古格式。 **约束限制**：1-40位字符，英文字母，数字，下划线，中划线。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return datasetSchemaFormat
     */
    public String getDatasetSchemaFormat() {
        return datasetSchemaFormat;
    }

    public void setDatasetSchemaFormat(String datasetSchemaFormat) {
        this.datasetSchemaFormat = datasetSchemaFormat;
    }

    public ListAssetRequest withCreator(String creator) {
        this.creator = creator;
        return this;
    }

    /**
     * **参数解释**：资产创建者。 **约束限制**：1-512位字符。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return creator
     */
    public String getCreator() {
        return creator;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }

    public ListAssetRequest withDataSourceId(String dataSourceId) {
        this.dataSourceId = dataSourceId;
        return this;
    }

    /**
     * **参数解释**：数据源的ID信息。 **约束限制**：1-40位字符。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return dataSourceId
     */
    public String getDataSourceId() {
        return dataSourceId;
    }

    public void setDataSourceId(String dataSourceId) {
        this.dataSourceId = dataSourceId;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListAssetRequest that = (ListAssetRequest) obj;
        return Objects.equals(this.sortDir, that.sortDir) && Objects.equals(this.sortKey, that.sortKey)
            && Objects.equals(this.limit, that.limit) && Objects.equals(this.offset, that.offset)
            && Objects.equals(this.workspaceId, that.workspaceId) && Objects.equals(this.assetName, that.assetName)
            && Objects.equals(this.assetType, that.assetType) && Objects.equals(this.assetSource, that.assetSource)
            && Objects.equals(this.assetSourceType, that.assetSourceType)
            && Objects.equals(this.assetCode, that.assetCode) && Objects.equals(this.assetVersion, that.assetVersion)
            && Objects.equals(this.assetGroupId, that.assetGroupId)
            && Objects.equals(this.filterAllVersion, that.filterAllVersion)
            && Objects.equals(this.supportActions, that.supportActions) && Objects.equals(this.tag, that.tag)
            && Objects.equals(this.isMine, that.isMine) && Objects.equals(this.withActions, that.withActions)
            && Objects.equals(this.assetSeries, that.assetSeries)
            && Objects.equals(this.assetCapabilities, that.assetCapabilities)
            && Objects.equals(this.assetScenes, that.assetScenes) && Objects.equals(this.rootAssetId, that.rootAssetId)
            && Objects.equals(this.parentAssetId, that.parentAssetId) && Objects.equals(this.isDeleted, that.isDeleted)
            && Objects.equals(this.assetIds, that.assetIds) && Objects.equals(this.tagMode, that.tagMode)
            && Objects.equals(this.datasetUsage, that.datasetUsage) && Objects.equals(this.status, that.status)
            && Objects.equals(this.datasetFileFormats, that.datasetFileFormats)
            && Objects.equals(this.datasetType, that.datasetType)
            && Objects.equals(this.datasetSubType, that.datasetSubType)
            && Objects.equals(this.datasetSchemaFormat, that.datasetSchemaFormat)
            && Objects.equals(this.creator, that.creator) && Objects.equals(this.dataSourceId, that.dataSourceId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sortDir,
            sortKey,
            limit,
            offset,
            workspaceId,
            assetName,
            assetType,
            assetSource,
            assetSourceType,
            assetCode,
            assetVersion,
            assetGroupId,
            filterAllVersion,
            supportActions,
            tag,
            isMine,
            withActions,
            assetSeries,
            assetCapabilities,
            assetScenes,
            rootAssetId,
            parentAssetId,
            isDeleted,
            assetIds,
            tagMode,
            datasetUsage,
            status,
            datasetFileFormats,
            datasetType,
            datasetSubType,
            datasetSchemaFormat,
            creator,
            dataSourceId);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListAssetRequest {\n");
        sb.append("    sortDir: ").append(toIndentedString(sortDir)).append("\n");
        sb.append("    sortKey: ").append(toIndentedString(sortKey)).append("\n");
        sb.append("    limit: ").append(toIndentedString(limit)).append("\n");
        sb.append("    offset: ").append(toIndentedString(offset)).append("\n");
        sb.append("    workspaceId: ").append(toIndentedString(workspaceId)).append("\n");
        sb.append("    assetName: ").append(toIndentedString(assetName)).append("\n");
        sb.append("    assetType: ").append(toIndentedString(assetType)).append("\n");
        sb.append("    assetSource: ").append(toIndentedString(assetSource)).append("\n");
        sb.append("    assetSourceType: ").append(toIndentedString(assetSourceType)).append("\n");
        sb.append("    assetCode: ").append(toIndentedString(assetCode)).append("\n");
        sb.append("    assetVersion: ").append(toIndentedString(assetVersion)).append("\n");
        sb.append("    assetGroupId: ").append(toIndentedString(assetGroupId)).append("\n");
        sb.append("    filterAllVersion: ").append(toIndentedString(filterAllVersion)).append("\n");
        sb.append("    supportActions: ").append(toIndentedString(supportActions)).append("\n");
        sb.append("    tag: ").append(toIndentedString(tag)).append("\n");
        sb.append("    isMine: ").append(toIndentedString(isMine)).append("\n");
        sb.append("    withActions: ").append(toIndentedString(withActions)).append("\n");
        sb.append("    assetSeries: ").append(toIndentedString(assetSeries)).append("\n");
        sb.append("    assetCapabilities: ").append(toIndentedString(assetCapabilities)).append("\n");
        sb.append("    assetScenes: ").append(toIndentedString(assetScenes)).append("\n");
        sb.append("    rootAssetId: ").append(toIndentedString(rootAssetId)).append("\n");
        sb.append("    parentAssetId: ").append(toIndentedString(parentAssetId)).append("\n");
        sb.append("    isDeleted: ").append(toIndentedString(isDeleted)).append("\n");
        sb.append("    assetIds: ").append(toIndentedString(assetIds)).append("\n");
        sb.append("    tagMode: ").append(toIndentedString(tagMode)).append("\n");
        sb.append("    datasetUsage: ").append(toIndentedString(datasetUsage)).append("\n");
        sb.append("    status: ").append(toIndentedString(status)).append("\n");
        sb.append("    datasetFileFormats: ").append(toIndentedString(datasetFileFormats)).append("\n");
        sb.append("    datasetType: ").append(toIndentedString(datasetType)).append("\n");
        sb.append("    datasetSubType: ").append(toIndentedString(datasetSubType)).append("\n");
        sb.append("    datasetSchemaFormat: ").append(toIndentedString(datasetSchemaFormat)).append("\n");
        sb.append("    creator: ").append(toIndentedString(creator)).append("\n");
        sb.append("    dataSourceId: ").append(toIndentedString(dataSourceId)).append("\n");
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
