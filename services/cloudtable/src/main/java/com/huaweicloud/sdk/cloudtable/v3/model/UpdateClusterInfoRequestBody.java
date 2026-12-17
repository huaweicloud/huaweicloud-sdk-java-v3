package com.huaweicloud.sdk.cloudtable.v3.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 修改集群信息请求参数
 */
public class UpdateClusterInfoRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "sg_id_list")

    private List<String> sgIdList = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cluster_alias")

    private String clusterAlias;

    public UpdateClusterInfoRequestBody withSgIdList(List<String> sgIdList) {
        this.sgIdList = sgIdList;
        return this;
    }

    public UpdateClusterInfoRequestBody addSgIdListItem(String sgIdListItem) {
        if (this.sgIdList == null) {
            this.sgIdList = new ArrayList<>();
        }
        this.sgIdList.add(sgIdListItem);
        return this;
    }

    public UpdateClusterInfoRequestBody withSgIdList(Consumer<List<String>> sgIdListSetter) {
        if (this.sgIdList == null) {
            this.sgIdList = new ArrayList<>();
        }
        sgIdListSetter.accept(this.sgIdList);
        return this;
    }

    /**
     * **参数解释**：安全组ID列表。 **约束限制**：可选，修改集群信息时用于替换集群绑定的安全组。 **取值范围**：数组元素个数 0-5，每个元素为安全组ID字符串。 **默认取值**：不涉及，未传则不修改安全组。
     * @return sgIdList
     */
    public List<String> getSgIdList() {
        return sgIdList;
    }

    public void setSgIdList(List<String> sgIdList) {
        this.sgIdList = sgIdList;
    }

    public UpdateClusterInfoRequestBody withClusterAlias(String clusterAlias) {
        this.clusterAlias = clusterAlias;
        return this;
    }

    /**
     * **参数解释**：集群别名。 **约束限制**：可选，用于替换集群展示名。 **取值范围**：长度 4-32 个字符，以字母开头，只允许字母、数字与连字符。 **默认取值**：不涉及。
     * @return clusterAlias
     */
    public String getClusterAlias() {
        return clusterAlias;
    }

    public void setClusterAlias(String clusterAlias) {
        this.clusterAlias = clusterAlias;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UpdateClusterInfoRequestBody that = (UpdateClusterInfoRequestBody) obj;
        return Objects.equals(this.sgIdList, that.sgIdList) && Objects.equals(this.clusterAlias, that.clusterAlias);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sgIdList, clusterAlias);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UpdateClusterInfoRequestBody {\n");
        sb.append("    sgIdList: ").append(toIndentedString(sgIdList)).append("\n");
        sb.append("    clusterAlias: ").append(toIndentedString(clusterAlias)).append("\n");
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
