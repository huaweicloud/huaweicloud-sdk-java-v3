package com.huaweicloud.sdk.cloudtable.v3.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 创建集群发起的请求的请求体对象。
 */
public class CreateClusterRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cluster_name")

    private String clusterName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "datastore")

    private Datastore datastore;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "availability_zone")

    private String availabilityZone;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "nics")

    private List<Nics> nics = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cluster_info")

    private ClusterInfoBody clusterInfo;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "enterprise_project_id")

    private String enterpriseProjectId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "vpc_id")

    private String vpcId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "dbuserpwd")

    private String dbuserpwd;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags")

    private List<ResourceTag> tags = null;

    public CreateClusterRequestBody withClusterName(String clusterName) {
        this.clusterName = clusterName;
        return this;
    }

    /**
     * **参数解释**：集群名称。 **约束限制**：必选，不允许空白；创建后不可修改；名称会用作主机名，因此不允许包含下划线。 **取值范围**：长度 4-64 个字符，以字母开头，只允许字母、数字和连字符。 **默认取值**：不涉及。
     * @return clusterName
     */
    public String getClusterName() {
        return clusterName;
    }

    public void setClusterName(String clusterName) {
        this.clusterName = clusterName;
    }

    public CreateClusterRequestBody withDatastore(Datastore datastore) {
        this.datastore = datastore;
        return this;
    }

    public CreateClusterRequestBody withDatastore(Consumer<Datastore> datastoreSetter) {
        if (this.datastore == null) {
            this.datastore = new Datastore();
            datastoreSetter.accept(this.datastore);
        }

        return this;
    }

    /**
     * Get datastore
     * @return datastore
     */
    public Datastore getDatastore() {
        return datastore;
    }

    public void setDatastore(Datastore datastore) {
        this.datastore = datastore;
    }

    public CreateClusterRequestBody withAvailabilityZone(String availabilityZone) {
        this.availabilityZone = availabilityZone;
        return this;
    }

    /**
     * **参数解释**：集群所在可用区，多可用区部署时用逗号分隔多个可用区编码。 **约束限制**：必选，不允许空白；取值必须是当前 region 下已纳管的可用区。 本接口不支持指定节点级可用区，多可用区部署时节点落位由控制台编排，开放 API 侧按控制台使用的可用区编码传入。 **取值范围**：单个可用区编码，或多个以逗号分隔的可用区编码；编码以字母开头，只含字母、数字、点、下划线和连字符。 **默认取值**：不涉及。
     * @return availabilityZone
     */
    public String getAvailabilityZone() {
        return availabilityZone;
    }

    public void setAvailabilityZone(String availabilityZone) {
        this.availabilityZone = availabilityZone;
    }

    public CreateClusterRequestBody withNics(List<Nics> nics) {
        this.nics = nics;
        return this;
    }

    public CreateClusterRequestBody addNicsItem(Nics nicsItem) {
        if (this.nics == null) {
            this.nics = new ArrayList<>();
        }
        this.nics.add(nicsItem);
        return this;
    }

    public CreateClusterRequestBody withNics(Consumer<List<Nics>> nicsSetter) {
        if (this.nics == null) {
            this.nics = new ArrayList<>();
        }
        nicsSetter.accept(this.nics);
        return this;
    }

    /**
     * 网络信息列表。
     * @return nics
     */
    public List<Nics> getNics() {
        return nics;
    }

    public void setNics(List<Nics> nics) {
        this.nics = nics;
    }

    public CreateClusterRequestBody withClusterInfo(ClusterInfoBody clusterInfo) {
        this.clusterInfo = clusterInfo;
        return this;
    }

    public CreateClusterRequestBody withClusterInfo(Consumer<ClusterInfoBody> clusterInfoSetter) {
        if (this.clusterInfo == null) {
            this.clusterInfo = new ClusterInfoBody();
            clusterInfoSetter.accept(this.clusterInfo);
        }

        return this;
    }

    /**
     * Get clusterInfo
     * @return clusterInfo
     */
    public ClusterInfoBody getClusterInfo() {
        return clusterInfo;
    }

    public void setClusterInfo(ClusterInfoBody clusterInfo) {
        this.clusterInfo = clusterInfo;
    }

    public CreateClusterRequestBody withEnterpriseProjectId(String enterpriseProjectId) {
        this.enterpriseProjectId = enterpriseProjectId;
        return this;
    }

    /**
     * **参数解释**：企业项目ID。 **约束限制**：可选。个人账号无企业项目时无需传入；取值须为已存在的企业项目ID。 **取值范围**：长度 0-255，匹配 ^[a-zA-Z0-9_-]{0,255}$；取 0 表示 default 企业项目。 **默认取值**：0，即 default 企业项目。
     * @return enterpriseProjectId
     */
    public String getEnterpriseProjectId() {
        return enterpriseProjectId;
    }

    public void setEnterpriseProjectId(String enterpriseProjectId) {
        this.enterpriseProjectId = enterpriseProjectId;
    }

    public CreateClusterRequestBody withVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }

    /**
     * **参数解释**：虚拟私有云ID。 **约束限制**：必选，不允许空白；须为 UUID 且在当前账号下真实存在，否则返回 VPC 不存在。 **取值范围**：UUID 字符串。 **默认取值**：不涉及。
     * @return vpcId
     */
    public String getVpcId() {
        return vpcId;
    }

    public void setVpcId(String vpcId) {
        this.vpcId = vpcId;
    }

    public CreateClusterRequestBody withDbuserpwd(String dbuserpwd) {
        this.dbuserpwd = dbuserpwd;
        return this;
    }

    /**
     * **参数解释**：数据库管理员账号 admin 的初始密码，由调用方在创建集群时设置。 **约束限制**：doris、starrocks、clickhouse 必选，必须同时包含大写字母、小写字母、数字， 以及 $ @ ! % * ? & . _ { } ( ) + = ^ < > 中的至少一个特殊字符； hbase 引擎无需传入。 **取值范围**：长度 8-16 个字符。 **默认取值**：不涉及。
     * @return dbuserpwd
     */
    public String getDbuserpwd() {
        return dbuserpwd;
    }

    public void setDbuserpwd(String dbuserpwd) {
        this.dbuserpwd = dbuserpwd;
    }

    public CreateClusterRequestBody withTags(List<ResourceTag> tags) {
        this.tags = tags;
        return this;
    }

    public CreateClusterRequestBody addTagsItem(ResourceTag tagsItem) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        this.tags.add(tagsItem);
        return this;
    }

    public CreateClusterRequestBody withTags(Consumer<List<ResourceTag>> tagsSetter) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        tagsSetter.accept(this.tags);
        return this;
    }

    /**
     * 标签列表。创建集群时最多 20 个，创建接口会校验数量、键是否重复以及键值的长度与字符集。 键名不能以 _sys_ 开头。
     * @return tags
     */
    public List<ResourceTag> getTags() {
        return tags;
    }

    public void setTags(List<ResourceTag> tags) {
        this.tags = tags;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CreateClusterRequestBody that = (CreateClusterRequestBody) obj;
        return Objects.equals(this.clusterName, that.clusterName) && Objects.equals(this.datastore, that.datastore)
            && Objects.equals(this.availabilityZone, that.availabilityZone) && Objects.equals(this.nics, that.nics)
            && Objects.equals(this.clusterInfo, that.clusterInfo)
            && Objects.equals(this.enterpriseProjectId, that.enterpriseProjectId)
            && Objects.equals(this.vpcId, that.vpcId) && Objects.equals(this.dbuserpwd, that.dbuserpwd)
            && Objects.equals(this.tags, that.tags);
    }

    @Override
    public int hashCode() {
        return Objects.hash(clusterName,
            datastore,
            availabilityZone,
            nics,
            clusterInfo,
            enterpriseProjectId,
            vpcId,
            dbuserpwd,
            tags);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CreateClusterRequestBody {\n");
        sb.append("    clusterName: ").append(toIndentedString(clusterName)).append("\n");
        sb.append("    datastore: ").append(toIndentedString(datastore)).append("\n");
        sb.append("    availabilityZone: ").append(toIndentedString(availabilityZone)).append("\n");
        sb.append("    nics: ").append(toIndentedString(nics)).append("\n");
        sb.append("    clusterInfo: ").append(toIndentedString(clusterInfo)).append("\n");
        sb.append("    enterpriseProjectId: ").append(toIndentedString(enterpriseProjectId)).append("\n");
        sb.append("    vpcId: ").append(toIndentedString(vpcId)).append("\n");
        sb.append("    dbuserpwd: ").append(toIndentedString(dbuserpwd)).append("\n");
        sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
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
