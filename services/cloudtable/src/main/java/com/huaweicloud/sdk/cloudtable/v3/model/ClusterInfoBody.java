package com.huaweicloud.sdk.cloudtable.v3.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释**：集群节点与特性配置。 **约束限制**：必选。feature_map 决定引擎特性与存储类型，cluster_instance_info 决定各角色节点的数量、规格与磁盘。 **取值范围**：对象，包含 feature_map 与 cluster_instance_info 两个子结构。 **默认取值**：不涉及。
 */
public class ClusterInfoBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "feature_map")

    private Map<String, String> featureMap = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cluster_instance_info")

    private List<CreateClusterInstanceBody> clusterInstanceInfo = null;

    public ClusterInfoBody withFeatureMap(Map<String, String> featureMap) {
        this.featureMap = featureMap;
        return this;
    }

    public ClusterInfoBody putFeatureMapItem(String key, String featureMapItem) {
        if (this.featureMap == null) {
            this.featureMap = new HashMap<>();
        }
        this.featureMap.put(key, featureMapItem);
        return this;
    }

    public ClusterInfoBody withFeatureMap(Consumer<Map<String, String>> featureMapSetter) {
        if (this.featureMap == null) {
            this.featureMap = new HashMap<>();
        }
        featureMapSetter.accept(this.featureMap);
        return this;
    }

    /**
     * **参数解释**：集群特性开关集合，键为特性名，值为字符串。不同引擎允许的键不同，传入当前引擎不支持的键时请求会被拒绝。 **约束限制**：必选，不能为空对象。按键的必选性与支持的引擎见下表：必选表示创建时必须传；条件必选表示满足条件时必须传；可选表示不传时保持默认或关闭。 enable 开头的键只接受字符串 true 或 false。 **取值范围**：键值对个数 1-100，每个值长度 1-255。只被单个引擎支持的键归入引擎专属配置，被多个引擎共用的键归入通用配置，两者互不重叠。 **默认取值**：不涉及。  通用配置（多个引擎共用）：  | 键 | 必选性 | 支持的引擎 | 作用与取值 | | --- | --- | --- | --- | | flavor_disk_type | 必选 | hbase、doris、starrocks、clickhouse | 磁盘形态。固定取值 evs_type（云存储）；缺失或取其他值时请求会被拒绝 | | enable_broker | 可选 | doris、starrocks | 开启 Broker，用于访问 OBS 冷数据。取值 true、false | | enable_http_auth | 可选 | doris、starrocks | 开启 HTTP 认证。取值 true、false；doris 指 8040 端口 HTTP 认证，版本需在支持清单内，否则实际按 false 生效；starrocks 为通用 HTTP 认证开关 |  引擎专属配置（仅该引擎支持）：  | 引擎 | 键 | 必选性 | 作用与取值 | | --- | --- | --- | --- | | hbase | storage_io_type | 条件必选 | 磁盘 IO 类型。取值 COMMON、HIGH、NORMALHIGH、ULTRAHIGH、EXTREMEHIGH；hbase 引擎创建时必填，缺失时请求会被拒绝；取 COMMON（普通 IO）时 storage_size 由服务端置为上限值 | | hbase | storage_size | 可选 | 单节点存储容量。取值 800-10240，单位 GB；仅磁盘 IO 类型不为 COMMON 时有效，越界时取最小值；COMMON 场景下该字段不生效 | | hbase | thrift_enable | 可选 | 开启 Thrift Server。取值 true、false；安全模式下不允许开启 | | hbase | ssl_enable | 可选 | 开启安全通道，RPC 保护级别由 authentication 提升为 privacy。取值 true、false | | doris | compute_storage_mode | 可选 | 存算模式。取值 local（存算一体）、cloud（存算分离）；须与 datastore.version 匹配，不传时默认为 local；当 datastore.version 为存算分离版本时必须显式传 cloud，缺省按 local 处理会因版本与模式不匹配返回 CloudTable.4223 | | doris | enable_https | 可选 | 开启 HTTPS 访问并下发证书配置。取值 true、false | | clickhouse | ck_deploy_mode | 必选 | 部署模式。dual（双副本高可用）、singleReplica（单副本高可用）；缺失时请求会被拒绝| | clickhouse | ck_keeper_type | 必选 | 元数据组件类型，固定取 zookeeper；缺失时请求会被拒绝 | | clickhouse | ck_enable_ssl | 必选 | 是否开启通道加密。取值 true、false；缺失或非布尔值时请求会被拒绝 |
     * @return featureMap
     */
    public Map<String, String> getFeatureMap() {
        return featureMap;
    }

    public void setFeatureMap(Map<String, String> featureMap) {
        this.featureMap = featureMap;
    }

    public ClusterInfoBody withClusterInstanceInfo(List<CreateClusterInstanceBody> clusterInstanceInfo) {
        this.clusterInstanceInfo = clusterInstanceInfo;
        return this;
    }

    public ClusterInfoBody addClusterInstanceInfoItem(CreateClusterInstanceBody clusterInstanceInfoItem) {
        if (this.clusterInstanceInfo == null) {
            this.clusterInstanceInfo = new ArrayList<>();
        }
        this.clusterInstanceInfo.add(clusterInstanceInfoItem);
        return this;
    }

    public ClusterInfoBody withClusterInstanceInfo(
        Consumer<List<CreateClusterInstanceBody>> clusterInstanceInfoSetter) {
        if (this.clusterInstanceInfo == null) {
            this.clusterInstanceInfo = new ArrayList<>();
        }
        clusterInstanceInfoSetter.accept(this.clusterInstanceInfo);
        return this;
    }

    /**
     * **参数解释**：集群各角色节点的配置列表。 **约束限制**：必选，至少 1 个元素；同一引擎下各角色的规格与磁盘需分别给出，节点总数不能超过 300。 **取值范围**：数组元素个数 1-300。 **默认取值**：不涉及。
     * @return clusterInstanceInfo
     */
    public List<CreateClusterInstanceBody> getClusterInstanceInfo() {
        return clusterInstanceInfo;
    }

    public void setClusterInstanceInfo(List<CreateClusterInstanceBody> clusterInstanceInfo) {
        this.clusterInstanceInfo = clusterInstanceInfo;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ClusterInfoBody that = (ClusterInfoBody) obj;
        return Objects.equals(this.featureMap, that.featureMap)
            && Objects.equals(this.clusterInstanceInfo, that.clusterInstanceInfo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(featureMap, clusterInstanceInfo);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ClusterInfoBody {\n");
        sb.append("    featureMap: ").append(toIndentedString(featureMap)).append("\n");
        sb.append("    clusterInstanceInfo: ").append(toIndentedString(clusterInstanceInfo)).append("\n");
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
