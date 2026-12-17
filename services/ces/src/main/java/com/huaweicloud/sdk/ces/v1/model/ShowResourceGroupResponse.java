package com.huaweicloud.sdk.ces.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.huaweicloud.sdk.core.SdkResponse;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Response Object
 */
public class ShowResourceGroupResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "group_name")

    private String groupName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "group_id")

    private String groupId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "type")

    private String type;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "resources")

    private List<ResourceGroup> resources = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "status")

    private StatusSchemaResp status;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "create_time")

    private Long createTime;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "meta_data")

    private MetaData metaData;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enterprise_project_id")

    private String enterpriseProjectId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "relation_ids")

    private List<String> relationIds = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags")

    private List<ResourceGroupTagRelationResp> tags = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "providers")

    private String providers;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "resource_level")

    private String resourceLevel;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "product_names")

    private String productNames;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "product_resources")

    private String productResources;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "comb_relation")

    private Object combRelation;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "notification_enabled")

    private Boolean notificationEnabled;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "notification_manner")

    private String notificationManner;

    public ShowResourceGroupResponse withGroupName(String groupName) {
        this.groupName = groupName;
        return this;
    }

    /**
     * **参数解释**： 资源分组的名称。 **取值范围**： 只能为字母、数字、汉字、-或_，长度为1~128个字符。 
     * @return groupName
     */
    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public ShowResourceGroupResponse withGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }

    /**
     * **参数解释**： 资源分组ID 。 **取值范围**： 以rg开头，后跟22位由字母或数字组成的字符串。长度为2~24个字符。 
     * @return groupId
     */
    public String getGroupId() {
        return groupId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public ShowResourceGroupResponse withType(String type) {
        this.type = type;
        return this;
    }

    /**
     * **参数解释**： 资源分组添加资源方式。 **取值范围**： 取值只能为EPS（同步企业项目），TAG（标签动态匹配），不传为手动添加。 
     * @return type
     */
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public ShowResourceGroupResponse withResources(List<ResourceGroup> resources) {
        this.resources = resources;
        return this;
    }

    public ShowResourceGroupResponse addResourcesItem(ResourceGroup resourcesItem) {
        if (this.resources == null) {
            this.resources = new ArrayList<>();
        }
        this.resources.add(resourcesItem);
        return this;
    }

    public ShowResourceGroupResponse withResources(Consumer<List<ResourceGroup>> resourcesSetter) {
        if (this.resources == null) {
            this.resources = new ArrayList<>();
        }
        resourcesSetter.accept(this.resources);
        return this;
    }

    /**
     * **参数解释**： 资源分组中的资源列表，包含namespace、dimensions、status等字段。 
     * @return resources
     */
    public List<ResourceGroup> getResources() {
        return resources;
    }

    public void setResources(List<ResourceGroup> resources) {
        this.resources = resources;
    }

    public ShowResourceGroupResponse withStatus(StatusSchemaResp status) {
        this.status = status;
        return this;
    }

    /**
     * Get status
     * @return status
     */
    public StatusSchemaResp getStatus() {
        return status;
    }

    public void setStatus(StatusSchemaResp status) {
        this.status = status;
    }

    public ShowResourceGroupResponse withCreateTime(Long createTime) {
        this.createTime = createTime;
        return this;
    }

    /**
     * **参数解释**： 资源分组的创建时间，UNIX时间戳，单位毫秒；如：1603819753000。  **取值范围**： 在[1,9223372036854775807]区间内。 
     * minimum: 1
     * maximum: 9223372036854775807
     * @return createTime
     */
    public Long getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Long createTime) {
        this.createTime = createTime;
    }

    public ShowResourceGroupResponse withMetaData(MetaData metaData) {
        this.metaData = metaData;
        return this;
    }

    public ShowResourceGroupResponse withMetaData(Consumer<MetaData> metaDataSetter) {
        if (this.metaData == null) {
            this.metaData = new MetaData();
            metaDataSetter.accept(this.metaData);
        }

        return this;
    }

    /**
     * Get metaData
     * @return metaData
     */
    public MetaData getMetaData() {
        return metaData;
    }

    public void setMetaData(MetaData metaData) {
        this.metaData = metaData;
    }

    public ShowResourceGroupResponse withEnterpriseProjectId(String enterpriseProjectId) {
        this.enterpriseProjectId = enterpriseProjectId;
        return this;
    }

    /**
     * **参数解释**： 创建资源分组时关联的企业项目。 **取值范围**： 默认值为0，表示默认企业项目ID（default）；用户自定义时，ID由数字、字母和-组成。 
     * @return enterpriseProjectId
     */
    public String getEnterpriseProjectId() {
        return enterpriseProjectId;
    }

    public void setEnterpriseProjectId(String enterpriseProjectId) {
        this.enterpriseProjectId = enterpriseProjectId;
    }

    public ShowResourceGroupResponse withRelationIds(List<String> relationIds) {
        this.relationIds = relationIds;
        return this;
    }

    public ShowResourceGroupResponse addRelationIdsItem(String relationIdsItem) {
        if (this.relationIds == null) {
            this.relationIds = new ArrayList<>();
        }
        this.relationIds.add(relationIdsItem);
        return this;
    }

    public ShowResourceGroupResponse withRelationIds(Consumer<List<String>> relationIdsSetter) {
        if (this.relationIds == null) {
            this.relationIds = new ArrayList<>();
        }
        relationIdsSetter.accept(this.relationIds);
        return this;
    }

    /**
     * **参数解释**： 该资源分组内包含的资源来源的企业项目ID。 
     * @return relationIds
     */
    public List<String> getRelationIds() {
        return relationIds;
    }

    public void setRelationIds(List<String> relationIds) {
        this.relationIds = relationIds;
    }

    public ShowResourceGroupResponse withTags(List<ResourceGroupTagRelationResp> tags) {
        this.tags = tags;
        return this;
    }

    public ShowResourceGroupResponse addTagsItem(ResourceGroupTagRelationResp tagsItem) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        this.tags.add(tagsItem);
        return this;
    }

    public ShowResourceGroupResponse withTags(Consumer<List<ResourceGroupTagRelationResp>> tagsSetter) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        tagsSetter.accept(this.tags);
        return this;
    }

    /**
     * **参数解释**： 标签动态匹配时的关联标签。 
     * @return tags
     */
    public List<ResourceGroupTagRelationResp> getTags() {
        return tags;
    }

    public void setTags(List<ResourceGroupTagRelationResp> tags) {
        this.tags = tags;
    }

    public ShowResourceGroupResponse withProviders(String providers) {
        this.providers = providers;
        return this;
    }

    /**
     * **参数解释**： 云服务名称。已废弃。 
     * @return providers
     */
    public String getProviders() {
        return providers;
    }

    public void setProviders(String providers) {
        this.providers = providers;
    }

    public ShowResourceGroupResponse withResourceLevel(String resourceLevel) {
        this.resourceLevel = resourceLevel;
        return this;
    }

    /**
     * **参数解释**： 资源层级。已废弃。 
     * @return resourceLevel
     */
    public String getResourceLevel() {
        return resourceLevel;
    }

    public void setResourceLevel(String resourceLevel) {
        this.resourceLevel = resourceLevel;
    }

    public ShowResourceGroupResponse withProductNames(String productNames) {
        this.productNames = productNames;
        return this;
    }

    /**
     * **参数解释**： 资源层级为云产品时的云产品名称。已废弃。 
     * @return productNames
     */
    public String getProductNames() {
        return productNames;
    }

    public void setProductNames(String productNames) {
        this.productNames = productNames;
    }

    public ShowResourceGroupResponse withProductResources(String productResources) {
        this.productResources = productResources;
        return this;
    }

    /**
     * **参数解释**： 选择资源层级为云产品时的资源详情。已废弃。 
     * @return productResources
     */
    public String getProductResources() {
        return productResources;
    }

    public void setProductResources(String productResources) {
        this.productResources = productResources;
    }

    public ShowResourceGroupResponse withCombRelation(Object combRelation) {
        this.combRelation = combRelation;
        return this;
    }

    /**
     * **参数解释**： 组合匹配参数。已废弃。 
     * @return combRelation
     */
    public Object getCombRelation() {
        return combRelation;
    }

    public void setCombRelation(Object combRelation) {
        this.combRelation = combRelation;
    }

    public ShowResourceGroupResponse withNotificationEnabled(Boolean notificationEnabled) {
        this.notificationEnabled = notificationEnabled;
        return this;
    }

    /**
     * **参数解释**： 是否开启告警通知。已废弃。 
     * @return notificationEnabled
     */
    public Boolean getNotificationEnabled() {
        return notificationEnabled;
    }

    public void setNotificationEnabled(Boolean notificationEnabled) {
        this.notificationEnabled = notificationEnabled;
    }

    public ShowResourceGroupResponse withNotificationManner(String notificationManner) {
        this.notificationManner = notificationManner;
        return this;
    }

    /**
     * **参数解释**： 通知方式。已废弃。 
     * @return notificationManner
     */
    public String getNotificationManner() {
        return notificationManner;
    }

    public void setNotificationManner(String notificationManner) {
        this.notificationManner = notificationManner;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ShowResourceGroupResponse that = (ShowResourceGroupResponse) obj;
        return Objects.equals(this.groupName, that.groupName) && Objects.equals(this.groupId, that.groupId)
            && Objects.equals(this.type, that.type) && Objects.equals(this.resources, that.resources)
            && Objects.equals(this.status, that.status) && Objects.equals(this.createTime, that.createTime)
            && Objects.equals(this.metaData, that.metaData)
            && Objects.equals(this.enterpriseProjectId, that.enterpriseProjectId)
            && Objects.equals(this.relationIds, that.relationIds) && Objects.equals(this.tags, that.tags)
            && Objects.equals(this.providers, that.providers) && Objects.equals(this.resourceLevel, that.resourceLevel)
            && Objects.equals(this.productNames, that.productNames)
            && Objects.equals(this.productResources, that.productResources)
            && Objects.equals(this.combRelation, that.combRelation)
            && Objects.equals(this.notificationEnabled, that.notificationEnabled)
            && Objects.equals(this.notificationManner, that.notificationManner);
    }

    @Override
    public int hashCode() {
        return Objects.hash(groupName,
            groupId,
            type,
            resources,
            status,
            createTime,
            metaData,
            enterpriseProjectId,
            relationIds,
            tags,
            providers,
            resourceLevel,
            productNames,
            productResources,
            combRelation,
            notificationEnabled,
            notificationManner);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ShowResourceGroupResponse {\n");
        sb.append("    groupName: ").append(toIndentedString(groupName)).append("\n");
        sb.append("    groupId: ").append(toIndentedString(groupId)).append("\n");
        sb.append("    type: ").append(toIndentedString(type)).append("\n");
        sb.append("    resources: ").append(toIndentedString(resources)).append("\n");
        sb.append("    status: ").append(toIndentedString(status)).append("\n");
        sb.append("    createTime: ").append(toIndentedString(createTime)).append("\n");
        sb.append("    metaData: ").append(toIndentedString(metaData)).append("\n");
        sb.append("    enterpriseProjectId: ").append(toIndentedString(enterpriseProjectId)).append("\n");
        sb.append("    relationIds: ").append(toIndentedString(relationIds)).append("\n");
        sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
        sb.append("    providers: ").append(toIndentedString(providers)).append("\n");
        sb.append("    resourceLevel: ").append(toIndentedString(resourceLevel)).append("\n");
        sb.append("    productNames: ").append(toIndentedString(productNames)).append("\n");
        sb.append("    productResources: ").append(toIndentedString(productResources)).append("\n");
        sb.append("    combRelation: ").append(toIndentedString(combRelation)).append("\n");
        sb.append("    notificationEnabled: ").append(toIndentedString(notificationEnabled)).append("\n");
        sb.append("    notificationManner: ").append(toIndentedString(notificationManner)).append("\n");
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
