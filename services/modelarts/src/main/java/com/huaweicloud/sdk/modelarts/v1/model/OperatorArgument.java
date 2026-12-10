package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * OperatorArgument
 */
public class OperatorArgument {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "key")

    private String key;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "name")

    private String name;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "type")

    private OperatorArgTypeEnum type;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tips")

    private String tips;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "min")

    private Float min;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "max")

    private Float max;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "between")

    private Boolean between;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "items")

    private List<OperatorArgItem> items = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "default_value")

    private String defaultValue;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "required")

    private Boolean required;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "visible")

    private Boolean visible;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "arg_display_type")

    private String argDisplayType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "task_category")

    private List<String> taskCategory = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "dataset_catalog")

    private List<String> datasetCatalog = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_types")

    private String assetTypes;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "asset_codes")

    private String assetCodes;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "sub_asset_type")

    private String subAssetType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "depend_args")

    private List<DependArg> dependArgs = null;

    public OperatorArgument withKey(String key) {
        this.key = key;
        return this;
    }

    /**
     * **参数解释**：参数键
     * @return key
     */
    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public OperatorArgument withName(String name) {
        this.name = name;
        return this;
    }

    /**
     * **参数解释**：参数名称
     * @return name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public OperatorArgument withType(OperatorArgTypeEnum type) {
        this.type = type;
        return this;
    }

    /**
     * Get type
     * @return type
     */
    public OperatorArgTypeEnum getType() {
        return type;
    }

    public void setType(OperatorArgTypeEnum type) {
        this.type = type;
    }

    public OperatorArgument withTips(String tips) {
        this.tips = tips;
        return this;
    }

    /**
     * **参数解释**：参数说明
     * @return tips
     */
    public String getTips() {
        return tips;
    }

    public void setTips(String tips) {
        this.tips = tips;
    }

    public OperatorArgument withMin(Float min) {
        this.min = min;
        return this;
    }

    /**
     * **参数解释**：参数最小值，数值型参数必填
     * @return min
     */
    public Float getMin() {
        return min;
    }

    public void setMin(Float min) {
        this.min = min;
    }

    public OperatorArgument withMax(Float max) {
        this.max = max;
        return this;
    }

    /**
     * **参数解释**：参数最大值，数值型参数必填
     * @return max
     */
    public Float getMax() {
        return max;
    }

    public void setMax(Float max) {
        this.max = max;
    }

    public OperatorArgument withBetween(Boolean between) {
        this.between = between;
        return this;
    }

    /**
     * **参数解释**：是否为区间型数值
     * @return between
     */
    public Boolean getBetween() {
        return between;
    }

    public void setBetween(Boolean between) {
        this.between = between;
    }

    public OperatorArgument withItems(List<OperatorArgItem> items) {
        this.items = items;
        return this;
    }

    public OperatorArgument addItemsItem(OperatorArgItem itemsItem) {
        if (this.items == null) {
            this.items = new ArrayList<>();
        }
        this.items.add(itemsItem);
        return this;
    }

    public OperatorArgument withItems(Consumer<List<OperatorArgItem>> itemsSetter) {
        if (this.items == null) {
            this.items = new ArrayList<>();
        }
        itemsSetter.accept(this.items);
        return this;
    }

    /**
     * **参数解释**：参数选项列表
     * @return items
     */
    public List<OperatorArgItem> getItems() {
        return items;
    }

    public void setItems(List<OperatorArgItem> items) {
        this.items = items;
    }

    public OperatorArgument withDefaultValue(String defaultValue) {
        this.defaultValue = defaultValue;
        return this;
    }

    /**
     * **参数解释**：参数默认值，用户不可见且必填的参数必须提供默认值
     * @return defaultValue
     */
    public String getDefaultValue() {
        return defaultValue;
    }

    public void setDefaultValue(String defaultValue) {
        this.defaultValue = defaultValue;
    }

    public OperatorArgument withRequired(Boolean required) {
        this.required = required;
        return this;
    }

    /**
     * **参数解释**：参数是否必填，默认false
     * @return required
     */
    public Boolean getRequired() {
        return required;
    }

    public void setRequired(Boolean required) {
        this.required = required;
    }

    public OperatorArgument withVisible(Boolean visible) {
        this.visible = visible;
        return this;
    }

    /**
     * **参数解释**：该参数界面是否展示给用户配置，默认true
     * @return visible
     */
    public Boolean getVisible() {
        return visible;
    }

    public void setVisible(Boolean visible) {
        this.visible = visible;
    }

    public OperatorArgument withArgDisplayType(String argDisplayType) {
        this.argDisplayType = argDisplayType;
        return this;
    }

    /**
     * **参数解释**：参数前端组件类型
     * @return argDisplayType
     */
    public String getArgDisplayType() {
        return argDisplayType;
    }

    public void setArgDisplayType(String argDisplayType) {
        this.argDisplayType = argDisplayType;
    }

    public OperatorArgument withTaskCategory(List<String> taskCategory) {
        this.taskCategory = taskCategory;
        return this;
    }

    public OperatorArgument addTaskCategoryItem(String taskCategoryItem) {
        if (this.taskCategory == null) {
            this.taskCategory = new ArrayList<>();
        }
        this.taskCategory.add(taskCategoryItem);
        return this;
    }

    public OperatorArgument withTaskCategory(Consumer<List<String>> taskCategorySetter) {
        if (this.taskCategory == null) {
            this.taskCategory = new ArrayList<>();
        }
        taskCategorySetter.accept(this.taskCategory);
        return this;
    }

    /**
     * **参数解释**：数据集支持的任务类型，type为dataset时可用
     * @return taskCategory
     */
    public List<String> getTaskCategory() {
        return taskCategory;
    }

    public void setTaskCategory(List<String> taskCategory) {
        this.taskCategory = taskCategory;
    }

    public OperatorArgument withDatasetCatalog(List<String> datasetCatalog) {
        this.datasetCatalog = datasetCatalog;
        return this;
    }

    public OperatorArgument addDatasetCatalogItem(String datasetCatalogItem) {
        if (this.datasetCatalog == null) {
            this.datasetCatalog = new ArrayList<>();
        }
        this.datasetCatalog.add(datasetCatalogItem);
        return this;
    }

    public OperatorArgument withDatasetCatalog(Consumer<List<String>> datasetCatalogSetter) {
        if (this.datasetCatalog == null) {
            this.datasetCatalog = new ArrayList<>();
        }
        datasetCatalogSetter.accept(this.datasetCatalog);
        return this;
    }

    /**
     * **参数解释**：数据集来源，type为dataset时可用
     * @return datasetCatalog
     */
    public List<String> getDatasetCatalog() {
        return datasetCatalog;
    }

    public void setDatasetCatalog(List<String> datasetCatalog) {
        this.datasetCatalog = datasetCatalog;
    }

    public OperatorArgument withAssetTypes(String assetTypes) {
        this.assetTypes = assetTypes;
        return this;
    }

    /**
     * **参数解释**：资产类型,type为large_model时可用,多个以','分隔
     * @return assetTypes
     */
    public String getAssetTypes() {
        return assetTypes;
    }

    public void setAssetTypes(String assetTypes) {
        this.assetTypes = assetTypes;
    }

    public OperatorArgument withAssetCodes(String assetCodes) {
        this.assetCodes = assetCodes;
        return this;
    }

    /**
     * **参数解释**：资产代码,type为large_model时可用,多个以','分隔
     * @return assetCodes
     */
    public String getAssetCodes() {
        return assetCodes;
    }

    public void setAssetCodes(String assetCodes) {
        this.assetCodes = assetCodes;
    }

    public OperatorArgument withSubAssetType(String subAssetType) {
        this.subAssetType = subAssetType;
        return this;
    }

    /**
     * **参数解释**：模型的子资产类型,type为large_model时可用
     * @return subAssetType
     */
    public String getSubAssetType() {
        return subAssetType;
    }

    public void setSubAssetType(String subAssetType) {
        this.subAssetType = subAssetType;
    }

    public OperatorArgument withDependArgs(List<DependArg> dependArgs) {
        this.dependArgs = dependArgs;
        return this;
    }

    public OperatorArgument addDependArgsItem(DependArg dependArgsItem) {
        if (this.dependArgs == null) {
            this.dependArgs = new ArrayList<>();
        }
        this.dependArgs.add(dependArgsItem);
        return this;
    }

    public OperatorArgument withDependArgs(Consumer<List<DependArg>> dependArgsSetter) {
        if (this.dependArgs == null) {
            this.dependArgs = new ArrayList<>();
        }
        dependArgsSetter.accept(this.dependArgs);
        return this;
    }

    /**
     * **参数解释**：当前参数所依赖的其他参数信息列表
     * @return dependArgs
     */
    public List<DependArg> getDependArgs() {
        return dependArgs;
    }

    public void setDependArgs(List<DependArg> dependArgs) {
        this.dependArgs = dependArgs;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        OperatorArgument that = (OperatorArgument) obj;
        return Objects.equals(this.key, that.key) && Objects.equals(this.name, that.name)
            && Objects.equals(this.type, that.type) && Objects.equals(this.tips, that.tips)
            && Objects.equals(this.min, that.min) && Objects.equals(this.max, that.max)
            && Objects.equals(this.between, that.between) && Objects.equals(this.items, that.items)
            && Objects.equals(this.defaultValue, that.defaultValue) && Objects.equals(this.required, that.required)
            && Objects.equals(this.visible, that.visible) && Objects.equals(this.argDisplayType, that.argDisplayType)
            && Objects.equals(this.taskCategory, that.taskCategory)
            && Objects.equals(this.datasetCatalog, that.datasetCatalog)
            && Objects.equals(this.assetTypes, that.assetTypes) && Objects.equals(this.assetCodes, that.assetCodes)
            && Objects.equals(this.subAssetType, that.subAssetType) && Objects.equals(this.dependArgs, that.dependArgs);
    }

    @Override
    public int hashCode() {
        return Objects.hash(key,
            name,
            type,
            tips,
            min,
            max,
            between,
            items,
            defaultValue,
            required,
            visible,
            argDisplayType,
            taskCategory,
            datasetCatalog,
            assetTypes,
            assetCodes,
            subAssetType,
            dependArgs);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class OperatorArgument {\n");
        sb.append("    key: ").append(toIndentedString(key)).append("\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    type: ").append(toIndentedString(type)).append("\n");
        sb.append("    tips: ").append(toIndentedString(tips)).append("\n");
        sb.append("    min: ").append(toIndentedString(min)).append("\n");
        sb.append("    max: ").append(toIndentedString(max)).append("\n");
        sb.append("    between: ").append(toIndentedString(between)).append("\n");
        sb.append("    items: ").append(toIndentedString(items)).append("\n");
        sb.append("    defaultValue: ").append(toIndentedString(defaultValue)).append("\n");
        sb.append("    required: ").append(toIndentedString(required)).append("\n");
        sb.append("    visible: ").append(toIndentedString(visible)).append("\n");
        sb.append("    argDisplayType: ").append(toIndentedString(argDisplayType)).append("\n");
        sb.append("    taskCategory: ").append(toIndentedString(taskCategory)).append("\n");
        sb.append("    datasetCatalog: ").append(toIndentedString(datasetCatalog)).append("\n");
        sb.append("    assetTypes: ").append(toIndentedString(assetTypes)).append("\n");
        sb.append("    assetCodes: ").append(toIndentedString(assetCodes)).append("\n");
        sb.append("    subAssetType: ").append(toIndentedString(subAssetType)).append("\n");
        sb.append("    dependArgs: ").append(toIndentedString(dependArgs)).append("\n");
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
