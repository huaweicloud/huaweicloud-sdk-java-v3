package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释**：故障节点维修预授权。节点空闲判定默认配置参数。
 */
public class IdleAutoRecoveryDefaults {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "namespaceBlackList")

    private List<String> namespaceBlackList = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "podBlackList")

    private List<String> podBlackList = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "excludeDaemonSet")

    private Boolean excludeDaemonSet;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "maxBlackListItems")

    private Integer maxBlackListItems;

    public IdleAutoRecoveryDefaults withNamespaceBlackList(List<String> namespaceBlackList) {
        this.namespaceBlackList = namespaceBlackList;
        return this;
    }

    public IdleAutoRecoveryDefaults addNamespaceBlackListItem(String namespaceBlackListItem) {
        if (this.namespaceBlackList == null) {
            this.namespaceBlackList = new ArrayList<>();
        }
        this.namespaceBlackList.add(namespaceBlackListItem);
        return this;
    }

    public IdleAutoRecoveryDefaults withNamespaceBlackList(Consumer<List<String>> namespaceBlackListSetter) {
        if (this.namespaceBlackList == null) {
            this.namespaceBlackList = new ArrayList<>();
        }
        namespaceBlackListSetter.accept(this.namespaceBlackList);
        return this;
    }

    /**
     * **参数解释**：命名空间黑名单列表，黑名单内命名空间的 Pod 不参与空闲判定。
     * @return namespaceBlackList
     */
    public List<String> getNamespaceBlackList() {
        return namespaceBlackList;
    }

    public void setNamespaceBlackList(List<String> namespaceBlackList) {
        this.namespaceBlackList = namespaceBlackList;
    }

    public IdleAutoRecoveryDefaults withPodBlackList(List<String> podBlackList) {
        this.podBlackList = podBlackList;
        return this;
    }

    public IdleAutoRecoveryDefaults addPodBlackListItem(String podBlackListItem) {
        if (this.podBlackList == null) {
            this.podBlackList = new ArrayList<>();
        }
        this.podBlackList.add(podBlackListItem);
        return this;
    }

    public IdleAutoRecoveryDefaults withPodBlackList(Consumer<List<String>> podBlackListSetter) {
        if (this.podBlackList == null) {
            this.podBlackList = new ArrayList<>();
        }
        podBlackListSetter.accept(this.podBlackList);
        return this;
    }

    /**
     * **参数解释**：Pod 名称黑名单列表，名称包含此处字段的 Pod 不参与空闲判定。
     * @return podBlackList
     */
    public List<String> getPodBlackList() {
        return podBlackList;
    }

    public void setPodBlackList(List<String> podBlackList) {
        this.podBlackList = podBlackList;
    }

    public IdleAutoRecoveryDefaults withExcludeDaemonSet(Boolean excludeDaemonSet) {
        this.excludeDaemonSet = excludeDaemonSet;
        return this;
    }

    /**
     * **参数解释**：是否排除 DaemonSet Pod（不参与空闲判定）。 **取值范围**：可选值如下：  - true：排除，DaemonSet Pod 作为系统Pod，不参与空闲判定。  - false：不排除，DaemonSet Pod 作为业务Pod，参与空闲判定。
     * @return excludeDaemonSet
     */
    public Boolean getExcludeDaemonSet() {
        return excludeDaemonSet;
    }

    public void setExcludeDaemonSet(Boolean excludeDaemonSet) {
        this.excludeDaemonSet = excludeDaemonSet;
    }

    public IdleAutoRecoveryDefaults withMaxBlackListItems(Integer maxBlackListItems) {
        this.maxBlackListItems = maxBlackListItems;
        return this;
    }

    /**
     * **参数解释**：用户新增配置的黑名单最大条目数。默认为10项。
     * @return maxBlackListItems
     */
    public Integer getMaxBlackListItems() {
        return maxBlackListItems;
    }

    public void setMaxBlackListItems(Integer maxBlackListItems) {
        this.maxBlackListItems = maxBlackListItems;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        IdleAutoRecoveryDefaults that = (IdleAutoRecoveryDefaults) obj;
        return Objects.equals(this.namespaceBlackList, that.namespaceBlackList)
            && Objects.equals(this.podBlackList, that.podBlackList)
            && Objects.equals(this.excludeDaemonSet, that.excludeDaemonSet)
            && Objects.equals(this.maxBlackListItems, that.maxBlackListItems);
    }

    @Override
    public int hashCode() {
        return Objects.hash(namespaceBlackList, podBlackList, excludeDaemonSet, maxBlackListItems);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class IdleAutoRecoveryDefaults {\n");
        sb.append("    namespaceBlackList: ").append(toIndentedString(namespaceBlackList)).append("\n");
        sb.append("    podBlackList: ").append(toIndentedString(podBlackList)).append("\n");
        sb.append("    excludeDaemonSet: ").append(toIndentedString(excludeDaemonSet)).append("\n");
        sb.append("    maxBlackListItems: ").append(toIndentedString(maxBlackListItems)).append("\n");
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
