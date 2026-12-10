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
 * **参数解释**：创建模型资产请求体。
 */
public class CreateAssetReq {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "parent_asset_id")

    private String parentAssetId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "api_version")

    private String apiVersion;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_name")

    private String assetName;

    /**
     * **参数解释**：用户资产来源。 **约束限制**：不涉及。 **取值范围**：枚举值： - Publish：发布 - Import：导入 **默认取值**：不涉及。
     */
    public static final class AssetSourceEnum {

        /**
         * Enum PUBLISH for value: "Publish"
         */
        public static final AssetSourceEnum PUBLISH = new AssetSourceEnum("Publish");

        /**
         * Enum IMPORT for value: "Import"
         */
        public static final AssetSourceEnum IMPORT = new AssetSourceEnum("Import");

        private static final Map<String, AssetSourceEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, AssetSourceEnum> createStaticFields() {
            Map<String, AssetSourceEnum> map = new HashMap<>();
            map.put("Publish", PUBLISH);
            map.put("Import", IMPORT);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        AssetSourceEnum(String value) {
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
        public static AssetSourceEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new AssetSourceEnum(value));
        }

        public static AssetSourceEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof AssetSourceEnum) {
                return this.value.equals(((AssetSourceEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_source")

    private AssetSourceEnum assetSource;

    /**
     * **参数解释**：用户资产来源类型。 **约束限制**：不涉及。 **取值范围**：枚举值： - preset_train：预训练 - custom_train：用户训练 - AgenticRL：强化学习 - DATA_CLEANING：数据清洗 - DATA_IMPORT：数据导入 - DATA_ANNOTATION：数据标注 **默认取值**：不涉及。
     */
    public static final class AssetSourceTypeEnum {

        /**
         * Enum PRESET_TRAIN for value: "preset_train"
         */
        public static final AssetSourceTypeEnum PRESET_TRAIN = new AssetSourceTypeEnum("preset_train");

        /**
         * Enum CUSTOM_TRAIN for value: "custom_train"
         */
        public static final AssetSourceTypeEnum CUSTOM_TRAIN = new AssetSourceTypeEnum("custom_train");

        /**
         * Enum AGENTICRL for value: "AgenticRL"
         */
        public static final AssetSourceTypeEnum AGENTICRL = new AssetSourceTypeEnum("AgenticRL");

        /**
         * Enum DATA_CLEANING for value: "DATA_CLEANING"
         */
        public static final AssetSourceTypeEnum DATA_CLEANING = new AssetSourceTypeEnum("DATA_CLEANING");

        /**
         * Enum DATA_IMPORT for value: "DATA_IMPORT"
         */
        public static final AssetSourceTypeEnum DATA_IMPORT = new AssetSourceTypeEnum("DATA_IMPORT");

        /**
         * Enum DATA_ANNOTATION for value: "DATA_ANNOTATION"
         */
        public static final AssetSourceTypeEnum DATA_ANNOTATION = new AssetSourceTypeEnum("DATA_ANNOTATION");

        private static final Map<String, AssetSourceTypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, AssetSourceTypeEnum> createStaticFields() {
            Map<String, AssetSourceTypeEnum> map = new HashMap<>();
            map.put("preset_train", PRESET_TRAIN);
            map.put("custom_train", CUSTOM_TRAIN);
            map.put("AgenticRL", AGENTICRL);
            map.put("DATA_CLEANING", DATA_CLEANING);
            map.put("DATA_IMPORT", DATA_IMPORT);
            map.put("DATA_ANNOTATION", DATA_ANNOTATION);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        AssetSourceTypeEnum(String value) {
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
        public static AssetSourceTypeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new AssetSourceTypeEnum(value));
        }

        public static AssetSourceTypeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof AssetSourceTypeEnum) {
                return this.value.equals(((AssetSourceTypeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_source_type")

    private AssetSourceTypeEnum assetSourceType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_code")

    private String assetCode;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_desc")

    private String assetDesc;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_group_desc")

    private String assetGroupDesc;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_version")

    private String assetVersion;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "support_actions")

    private List<String> supportActions = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_location")

    private String assetLocation;

    /**
     * **参数解释**：资产类型。 **约束限制**：当不传parent_asset_id时必填。 **取值范围**：枚举值: - MODEL: 模型资产 - TEMPLATE: 模板资产 - DATASET: 数据集资产 - WORKFLOW: 工作流资产 - IMAGE: 镜像资产 - ALGORITHM：算法资产 - DATASET_TEMPLATE: 数据集模板资产 - DATA_OPERATOR：算子镜像资产 **默认取值**：不涉及。
     */
    public static final class AssetTypeEnum {

        /**
         * Enum MODEL for value: "MODEL"
         */
        public static final AssetTypeEnum MODEL = new AssetTypeEnum("MODEL");

        /**
         * Enum DATASET for value: "DATASET"
         */
        public static final AssetTypeEnum DATASET = new AssetTypeEnum("DATASET");

        /**
         * Enum TEMPLATE for value: "TEMPLATE"
         */
        public static final AssetTypeEnum TEMPLATE = new AssetTypeEnum("TEMPLATE");

        /**
         * Enum WORKFLOW for value: "WORKFLOW"
         */
        public static final AssetTypeEnum WORKFLOW = new AssetTypeEnum("WORKFLOW");

        /**
         * Enum IMAGE for value: "IMAGE"
         */
        public static final AssetTypeEnum IMAGE = new AssetTypeEnum("IMAGE");

        /**
         * Enum ALGORITHM for value: "ALGORITHM"
         */
        public static final AssetTypeEnum ALGORITHM = new AssetTypeEnum("ALGORITHM");

        /**
         * Enum DATASET_TEMPLATE for value: "DATASET_TEMPLATE"
         */
        public static final AssetTypeEnum DATASET_TEMPLATE = new AssetTypeEnum("DATASET_TEMPLATE");

        /**
         * Enum DATA_OPERATOR for value: "DATA_OPERATOR"
         */
        public static final AssetTypeEnum DATA_OPERATOR = new AssetTypeEnum("DATA_OPERATOR");

        private static final Map<String, AssetTypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, AssetTypeEnum> createStaticFields() {
            Map<String, AssetTypeEnum> map = new HashMap<>();
            map.put("MODEL", MODEL);
            map.put("DATASET", DATASET);
            map.put("TEMPLATE", TEMPLATE);
            map.put("WORKFLOW", WORKFLOW);
            map.put("IMAGE", IMAGE);
            map.put("ALGORITHM", ALGORITHM);
            map.put("DATASET_TEMPLATE", DATASET_TEMPLATE);
            map.put("DATA_OPERATOR", DATA_OPERATOR);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        AssetTypeEnum(String value) {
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
        public static AssetTypeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new AssetTypeEnum(value));
        }

        public static AssetTypeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof AssetTypeEnum) {
                return this.value.equals(((AssetTypeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_type")

    private AssetTypeEnum assetType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_group_id")

    private String assetGroupId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_series")

    private String assetSeries;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_capabilities")

    private List<String> assetCapabilities = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "actions")

    private List<AssetActionReq> actions = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "source_operation")

    private String sourceOperation;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "source_job_name")

    private String sourceJobName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "source_job_id")

    private String sourceJobId;

    /**
     * **参数解释**：资产状态。 **约束限制**：不涉及。 **取值范围**：枚举值: - online: 上线 - offline: 下线 - waiting: 等待中 **默认取值**：不涉及。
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

    /**
     * **参数解释**：导入文件来源。 **约束限制**：数据集资产导入时需要。 **取值范围**：枚举值: - OBS: 从OBS导入 - LOCAL: 从本地导入 **默认取值**：不涉及。
     */
    public static final class ImportFileSourceEnum {

        /**
         * Enum OBS for value: "OBS"
         */
        public static final ImportFileSourceEnum OBS = new ImportFileSourceEnum("OBS");

        /**
         * Enum LOCAL for value: "LOCAL"
         */
        public static final ImportFileSourceEnum LOCAL = new ImportFileSourceEnum("LOCAL");

        /**
         * Enum AIDATALAKE for value: "AIDATALAKE"
         */
        public static final ImportFileSourceEnum AIDATALAKE = new ImportFileSourceEnum("AIDATALAKE");

        private static final Map<String, ImportFileSourceEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, ImportFileSourceEnum> createStaticFields() {
            Map<String, ImportFileSourceEnum> map = new HashMap<>();
            map.put("OBS", OBS);
            map.put("LOCAL", LOCAL);
            map.put("AIDATALAKE", AIDATALAKE);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        ImportFileSourceEnum(String value) {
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
        public static ImportFileSourceEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new ImportFileSourceEnum(value));
        }

        public static ImportFileSourceEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof ImportFileSourceEnum) {
                return this.value.equals(((ImportFileSourceEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "import_file_source")

    private ImportFileSourceEnum importFileSource;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "data_source_id")

    private String dataSourceId;

    public CreateAssetReq withParentAssetId(String parentAssetId) {
        this.parentAssetId = parentAssetId;
        return this;
    }

    /**
     * **参数解释**：父资产id。 **约束限制**：1-36位字符，英文字母，数字，中划线。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return parentAssetId
     */
    public String getParentAssetId() {
        return parentAssetId;
    }

    public void setParentAssetId(String parentAssetId) {
        this.parentAssetId = parentAssetId;
    }

    public CreateAssetReq withApiVersion(String apiVersion) {
        this.apiVersion = apiVersion;
        return this;
    }

    /**
     * **参数解释**：资产API版本，固定v2。 **约束限制**：固定v2。 **取值范围**：v2。 **默认取值**：v2。
     * @return apiVersion
     */
    public String getApiVersion() {
        return apiVersion;
    }

    public void setApiVersion(String apiVersion) {
        this.apiVersion = apiVersion;
    }

    public CreateAssetReq withAssetName(String assetName) {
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

    public CreateAssetReq withAssetSource(AssetSourceEnum assetSource) {
        this.assetSource = assetSource;
        return this;
    }

    /**
     * **参数解释**：用户资产来源。 **约束限制**：不涉及。 **取值范围**：枚举值： - Publish：发布 - Import：导入 **默认取值**：不涉及。
     * @return assetSource
     */
    public AssetSourceEnum getAssetSource() {
        return assetSource;
    }

    public void setAssetSource(AssetSourceEnum assetSource) {
        this.assetSource = assetSource;
    }

    public CreateAssetReq withAssetSourceType(AssetSourceTypeEnum assetSourceType) {
        this.assetSourceType = assetSourceType;
        return this;
    }

    /**
     * **参数解释**：用户资产来源类型。 **约束限制**：不涉及。 **取值范围**：枚举值： - preset_train：预训练 - custom_train：用户训练 - AgenticRL：强化学习 - DATA_CLEANING：数据清洗 - DATA_IMPORT：数据导入 - DATA_ANNOTATION：数据标注 **默认取值**：不涉及。
     * @return assetSourceType
     */
    public AssetSourceTypeEnum getAssetSourceType() {
        return assetSourceType;
    }

    public void setAssetSourceType(AssetSourceTypeEnum assetSourceType) {
        this.assetSourceType = assetSourceType;
    }

    public CreateAssetReq withAssetCode(String assetCode) {
        this.assetCode = assetCode;
        return this;
    }

    /**
     * **参数解释**：资产code。 **约束限制**：1-60字符，英文字母，数字，中划线，下划线，点。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return assetCode
     */
    public String getAssetCode() {
        return assetCode;
    }

    public void setAssetCode(String assetCode) {
        this.assetCode = assetCode;
    }

    public CreateAssetReq withAssetDesc(String assetDesc) {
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

    public CreateAssetReq withAssetGroupDesc(String assetGroupDesc) {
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

    public CreateAssetReq withAssetVersion(String assetVersion) {
        this.assetVersion = assetVersion;
        return this;
    }

    /**
     * **参数解释**：资产版本号。 **约束限制**：0-99数字字符。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return assetVersion
     */
    public String getAssetVersion() {
        return assetVersion;
    }

    public void setAssetVersion(String assetVersion) {
        this.assetVersion = assetVersion;
    }

    public CreateAssetReq withSupportActions(List<String> supportActions) {
        this.supportActions = supportActions;
        return this;
    }

    public CreateAssetReq addSupportActionsItem(String supportActionsItem) {
        if (this.supportActions == null) {
            this.supportActions = new ArrayList<>();
        }
        this.supportActions.add(supportActionsItem);
        return this;
    }

    public CreateAssetReq withSupportActions(Consumer<List<String>> supportActionsSetter) {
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

    public CreateAssetReq withAssetLocation(String assetLocation) {
        this.assetLocation = assetLocation;
        return this;
    }

    /**
     * **参数解释**：资产文件存储地址,支持OBS（对象存储服务）协议的URL和相对路径。 **约束限制**：0-1024位字符。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return assetLocation
     */
    public String getAssetLocation() {
        return assetLocation;
    }

    public void setAssetLocation(String assetLocation) {
        this.assetLocation = assetLocation;
    }

    public CreateAssetReq withAssetType(AssetTypeEnum assetType) {
        this.assetType = assetType;
        return this;
    }

    /**
     * **参数解释**：资产类型。 **约束限制**：当不传parent_asset_id时必填。 **取值范围**：枚举值: - MODEL: 模型资产 - TEMPLATE: 模板资产 - DATASET: 数据集资产 - WORKFLOW: 工作流资产 - IMAGE: 镜像资产 - ALGORITHM：算法资产 - DATASET_TEMPLATE: 数据集模板资产 - DATA_OPERATOR：算子镜像资产 **默认取值**：不涉及。
     * @return assetType
     */
    public AssetTypeEnum getAssetType() {
        return assetType;
    }

    public void setAssetType(AssetTypeEnum assetType) {
        this.assetType = assetType;
    }

    public CreateAssetReq withAssetGroupId(String assetGroupId) {
        this.assetGroupId = assetGroupId;
        return this;
    }

    /**
     * **参数解释**：需要加入的资产组id。 **约束限制**：1-36位字符，已存在的组id。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return assetGroupId
     */
    public String getAssetGroupId() {
        return assetGroupId;
    }

    public void setAssetGroupId(String assetGroupId) {
        this.assetGroupId = assetGroupId;
    }

    public CreateAssetReq withAssetSeries(String assetSeries) {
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

    public CreateAssetReq withAssetCapabilities(List<String> assetCapabilities) {
        this.assetCapabilities = assetCapabilities;
        return this;
    }

    public CreateAssetReq addAssetCapabilitiesItem(String assetCapabilitiesItem) {
        if (this.assetCapabilities == null) {
            this.assetCapabilities = new ArrayList<>();
        }
        this.assetCapabilities.add(assetCapabilitiesItem);
        return this;
    }

    public CreateAssetReq withAssetCapabilities(Consumer<List<String>> assetCapabilitiesSetter) {
        if (this.assetCapabilities == null) {
            this.assetCapabilities = new ArrayList<>();
        }
        assetCapabilitiesSetter.accept(this.assetCapabilities);
        return this;
    }

    /**
     * **参数解释**：资产能力，为自由文本字符串列表(非严格枚举)。推荐使用以下约定值：例如TextGeneration,ImageUnderstanding,ImageGeneration,VideoGeneration,Other。 **约束限制**：每个元素1-40位字符，仅支持英文字母、数字、下划线和中划线；最多10个元素。
     * @return assetCapabilities
     */
    public List<String> getAssetCapabilities() {
        return assetCapabilities;
    }

    public void setAssetCapabilities(List<String> assetCapabilities) {
        this.assetCapabilities = assetCapabilities;
    }

    public CreateAssetReq withActions(List<AssetActionReq> actions) {
        this.actions = actions;
        return this;
    }

    public CreateAssetReq addActionsItem(AssetActionReq actionsItem) {
        if (this.actions == null) {
            this.actions = new ArrayList<>();
        }
        this.actions.add(actionsItem);
        return this;
    }

    public CreateAssetReq withActions(Consumer<List<AssetActionReq>> actionsSetter) {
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
    public List<AssetActionReq> getActions() {
        return actions;
    }

    public void setActions(List<AssetActionReq> actions) {
        this.actions = actions;
    }

    public CreateAssetReq withSourceOperation(String sourceOperation) {
        this.sourceOperation = sourceOperation;
        return this;
    }

    /**
     * **参数解释**：模型来源于哪个操作。 **约束限制**：不涉及。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return sourceOperation
     */
    public String getSourceOperation() {
        return sourceOperation;
    }

    public void setSourceOperation(String sourceOperation) {
        this.sourceOperation = sourceOperation;
    }

    public CreateAssetReq withSourceJobName(String sourceJobName) {
        this.sourceJobName = sourceJobName;
        return this;
    }

    /**
     * **参数解释**：模型来源作业的名称。 **约束限制**：不涉及。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return sourceJobName
     */
    public String getSourceJobName() {
        return sourceJobName;
    }

    public void setSourceJobName(String sourceJobName) {
        this.sourceJobName = sourceJobName;
    }

    public CreateAssetReq withSourceJobId(String sourceJobId) {
        this.sourceJobId = sourceJobId;
        return this;
    }

    /**
     * **参数解释**：模型来源作业的ID。 **约束限制**：不涉及。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return sourceJobId
     */
    public String getSourceJobId() {
        return sourceJobId;
    }

    public void setSourceJobId(String sourceJobId) {
        this.sourceJobId = sourceJobId;
    }

    public CreateAssetReq withStatus(StatusEnum status) {
        this.status = status;
        return this;
    }

    /**
     * **参数解释**：资产状态。 **约束限制**：不涉及。 **取值范围**：枚举值: - online: 上线 - offline: 下线 - waiting: 等待中 **默认取值**：不涉及。
     * @return status
     */
    public StatusEnum getStatus() {
        return status;
    }

    public void setStatus(StatusEnum status) {
        this.status = status;
    }

    public CreateAssetReq withDatasetUsage(String datasetUsage) {
        this.datasetUsage = datasetUsage;
        return this;
    }

    /**
     * **参数解释**：数据集用途。 **约束限制**：1-40位字符。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return datasetUsage
     */
    public String getDatasetUsage() {
        return datasetUsage;
    }

    public void setDatasetUsage(String datasetUsage) {
        this.datasetUsage = datasetUsage;
    }

    public CreateAssetReq withDatasetFileFormats(List<String> datasetFileFormats) {
        this.datasetFileFormats = datasetFileFormats;
        return this;
    }

    public CreateAssetReq addDatasetFileFormatsItem(String datasetFileFormatsItem) {
        if (this.datasetFileFormats == null) {
            this.datasetFileFormats = new ArrayList<>();
        }
        this.datasetFileFormats.add(datasetFileFormatsItem);
        return this;
    }

    public CreateAssetReq withDatasetFileFormats(Consumer<List<String>> datasetFileFormatsSetter) {
        if (this.datasetFileFormats == null) {
            this.datasetFileFormats = new ArrayList<>();
        }
        datasetFileFormatsSetter.accept(this.datasetFileFormats);
        return this;
    }

    /**
     * **参数解释**：数据集存储格式，例如JSONL，TXT，MOBI，EPUB，DOCX，PDF。 **约束限制**：0-40位字符。
     * @return datasetFileFormats
     */
    public List<String> getDatasetFileFormats() {
        return datasetFileFormats;
    }

    public void setDatasetFileFormats(List<String> datasetFileFormats) {
        this.datasetFileFormats = datasetFileFormats;
    }

    public CreateAssetReq withDatasetType(String datasetType) {
        this.datasetType = datasetType;
        return this;
    }

    /**
     * **参数解释**：数据集模态划分，如音频，图像，视频。 **约束限制**：1-40位字符。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return datasetType
     */
    public String getDatasetType() {
        return datasetType;
    }

    public void setDatasetType(String datasetType) {
        this.datasetType = datasetType;
    }

    public CreateAssetReq withDatasetSubType(String datasetSubType) {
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

    public CreateAssetReq withDatasetSchemaFormat(String datasetSchemaFormat) {
        this.datasetSchemaFormat = datasetSchemaFormat;
        return this;
    }

    /**
     * **参数解释**：数据集逻辑规范，如盘古格式。 **约束限制**：1-40位字符。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return datasetSchemaFormat
     */
    public String getDatasetSchemaFormat() {
        return datasetSchemaFormat;
    }

    public void setDatasetSchemaFormat(String datasetSchemaFormat) {
        this.datasetSchemaFormat = datasetSchemaFormat;
    }

    public CreateAssetReq withImportFileSource(ImportFileSourceEnum importFileSource) {
        this.importFileSource = importFileSource;
        return this;
    }

    /**
     * **参数解释**：导入文件来源。 **约束限制**：数据集资产导入时需要。 **取值范围**：枚举值: - OBS: 从OBS导入 - LOCAL: 从本地导入 **默认取值**：不涉及。
     * @return importFileSource
     */
    public ImportFileSourceEnum getImportFileSource() {
        return importFileSource;
    }

    public void setImportFileSource(ImportFileSourceEnum importFileSource) {
        this.importFileSource = importFileSource;
    }

    public CreateAssetReq withDataSourceId(String dataSourceId) {
        this.dataSourceId = dataSourceId;
        return this;
    }

    /**
     * **参数解释**：数据集资产数据源的ID。 **约束限制**：不涉及。 **取值范围**：不涉及。 **默认取值**：不涉及。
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
        CreateAssetReq that = (CreateAssetReq) obj;
        return Objects.equals(this.parentAssetId, that.parentAssetId)
            && Objects.equals(this.apiVersion, that.apiVersion) && Objects.equals(this.assetName, that.assetName)
            && Objects.equals(this.assetSource, that.assetSource)
            && Objects.equals(this.assetSourceType, that.assetSourceType)
            && Objects.equals(this.assetCode, that.assetCode) && Objects.equals(this.assetDesc, that.assetDesc)
            && Objects.equals(this.assetGroupDesc, that.assetGroupDesc)
            && Objects.equals(this.assetVersion, that.assetVersion)
            && Objects.equals(this.supportActions, that.supportActions)
            && Objects.equals(this.assetLocation, that.assetLocation) && Objects.equals(this.assetType, that.assetType)
            && Objects.equals(this.assetGroupId, that.assetGroupId)
            && Objects.equals(this.assetSeries, that.assetSeries)
            && Objects.equals(this.assetCapabilities, that.assetCapabilities)
            && Objects.equals(this.actions, that.actions) && Objects.equals(this.sourceOperation, that.sourceOperation)
            && Objects.equals(this.sourceJobName, that.sourceJobName)
            && Objects.equals(this.sourceJobId, that.sourceJobId) && Objects.equals(this.status, that.status)
            && Objects.equals(this.datasetUsage, that.datasetUsage)
            && Objects.equals(this.datasetFileFormats, that.datasetFileFormats)
            && Objects.equals(this.datasetType, that.datasetType)
            && Objects.equals(this.datasetSubType, that.datasetSubType)
            && Objects.equals(this.datasetSchemaFormat, that.datasetSchemaFormat)
            && Objects.equals(this.importFileSource, that.importFileSource)
            && Objects.equals(this.dataSourceId, that.dataSourceId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(parentAssetId,
            apiVersion,
            assetName,
            assetSource,
            assetSourceType,
            assetCode,
            assetDesc,
            assetGroupDesc,
            assetVersion,
            supportActions,
            assetLocation,
            assetType,
            assetGroupId,
            assetSeries,
            assetCapabilities,
            actions,
            sourceOperation,
            sourceJobName,
            sourceJobId,
            status,
            datasetUsage,
            datasetFileFormats,
            datasetType,
            datasetSubType,
            datasetSchemaFormat,
            importFileSource,
            dataSourceId);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CreateAssetReq {\n");
        sb.append("    parentAssetId: ").append(toIndentedString(parentAssetId)).append("\n");
        sb.append("    apiVersion: ").append(toIndentedString(apiVersion)).append("\n");
        sb.append("    assetName: ").append(toIndentedString(assetName)).append("\n");
        sb.append("    assetSource: ").append(toIndentedString(assetSource)).append("\n");
        sb.append("    assetSourceType: ").append(toIndentedString(assetSourceType)).append("\n");
        sb.append("    assetCode: ").append(toIndentedString(assetCode)).append("\n");
        sb.append("    assetDesc: ").append(toIndentedString(assetDesc)).append("\n");
        sb.append("    assetGroupDesc: ").append(toIndentedString(assetGroupDesc)).append("\n");
        sb.append("    assetVersion: ").append(toIndentedString(assetVersion)).append("\n");
        sb.append("    supportActions: ").append(toIndentedString(supportActions)).append("\n");
        sb.append("    assetLocation: ").append(toIndentedString(assetLocation)).append("\n");
        sb.append("    assetType: ").append(toIndentedString(assetType)).append("\n");
        sb.append("    assetGroupId: ").append(toIndentedString(assetGroupId)).append("\n");
        sb.append("    assetSeries: ").append(toIndentedString(assetSeries)).append("\n");
        sb.append("    assetCapabilities: ").append(toIndentedString(assetCapabilities)).append("\n");
        sb.append("    actions: ").append(toIndentedString(actions)).append("\n");
        sb.append("    sourceOperation: ").append(toIndentedString(sourceOperation)).append("\n");
        sb.append("    sourceJobName: ").append(toIndentedString(sourceJobName)).append("\n");
        sb.append("    sourceJobId: ").append(toIndentedString(sourceJobId)).append("\n");
        sb.append("    status: ").append(toIndentedString(status)).append("\n");
        sb.append("    datasetUsage: ").append(toIndentedString(datasetUsage)).append("\n");
        sb.append("    datasetFileFormats: ").append(toIndentedString(datasetFileFormats)).append("\n");
        sb.append("    datasetType: ").append(toIndentedString(datasetType)).append("\n");
        sb.append("    datasetSubType: ").append(toIndentedString(datasetSubType)).append("\n");
        sb.append("    datasetSchemaFormat: ").append(toIndentedString(datasetSchemaFormat)).append("\n");
        sb.append("    importFileSource: ").append(toIndentedString(importFileSource)).append("\n");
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
