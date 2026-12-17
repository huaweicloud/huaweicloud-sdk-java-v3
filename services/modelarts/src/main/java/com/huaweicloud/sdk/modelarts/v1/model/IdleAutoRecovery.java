package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 故障节点维修预授权配置。 **参数解释**：故障节点维修预授权配置。开启后，将在故障节点无业务时按配置的 action 自动授权事件，无需人工授权。 **约束限制**：主要用于资源池 PoolResource 及节点池配置。
 */
public class IdleAutoRecovery {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "actions")

    private List<String> actions = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "mode")

    private String mode;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "podBlackList")

    private List<String> podBlackList = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "namespaceBlackList")

    private List<String> namespaceBlackList = null;

    public IdleAutoRecovery withActions(List<String> actions) {
        this.actions = actions;
        return this;
    }

    public IdleAutoRecovery addActionsItem(String actionsItem) {
        if (this.actions == null) {
            this.actions = new ArrayList<>();
        }
        this.actions.add(actionsItem);
        return this;
    }

    public IdleAutoRecovery withActions(Consumer<List<String>> actionsSetter) {
        if (this.actions == null) {
            this.actions = new ArrayList<>();
        }
        actionsSetter.accept(this.actions);
        return this;
    }

    /**
     * **参数解释**：自动授权的维修动作列表。节点故障产生计划事件时，若计划事件类型在列表中则自动授权。 **取值范围**：可选值如下：   - node_reboot：节点重启   - system_maintenance：系统维修   - localdisk_recovery：本地盘恢复
     * @return actions
     */
    public List<String> getActions() {
        return actions;
    }

    public void setActions(List<String> actions) {
        this.actions = actions;
    }

    public IdleAutoRecovery withMode(String mode) {
        this.mode = mode;
        return this;
    }

    /**
     * **参数解释**：自动授权触发模式。 **取值范围**：可选值如下：  - idle：空闲时自动授权，节点无业务负载时才触发
     * @return mode
     */
    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public IdleAutoRecovery withPodBlackList(List<String> podBlackList) {
        this.podBlackList = podBlackList;
        return this;
    }

    public IdleAutoRecovery addPodBlackListItem(String podBlackListItem) {
        if (this.podBlackList == null) {
            this.podBlackList = new ArrayList<>();
        }
        this.podBlackList.add(podBlackListItem);
        return this;
    }

    public IdleAutoRecovery withPodBlackList(Consumer<List<String>> podBlackListSetter) {
        if (this.podBlackList == null) {
            this.podBlackList = new ArrayList<>();
        }
        podBlackListSetter.accept(this.podBlackList);
        return this;
    }

    /**
     * **参数解释**：用户自定义 Pod 名称黑名单列表。名称包含此处字符串的 Pod 不纳入无业务判定范围。 **取值范围**：Pod 名称仅支持小写字母、数字、中划线和点号，以字母或数字开头和结尾，最长 253 个字符 **约束限制**：用户自定义黑名单字段最多可配置 maxBlackListItems 项，默认10项。
     * @return podBlackList
     */
    public List<String> getPodBlackList() {
        return podBlackList;
    }

    public void setPodBlackList(List<String> podBlackList) {
        this.podBlackList = podBlackList;
    }

    public IdleAutoRecovery withNamespaceBlackList(List<String> namespaceBlackList) {
        this.namespaceBlackList = namespaceBlackList;
        return this;
    }

    public IdleAutoRecovery addNamespaceBlackListItem(String namespaceBlackListItem) {
        if (this.namespaceBlackList == null) {
            this.namespaceBlackList = new ArrayList<>();
        }
        this.namespaceBlackList.add(namespaceBlackListItem);
        return this;
    }

    public IdleAutoRecovery withNamespaceBlackList(Consumer<List<String>> namespaceBlackListSetter) {
        if (this.namespaceBlackList == null) {
            this.namespaceBlackList = new ArrayList<>();
        }
        namespaceBlackListSetter.accept(this.namespaceBlackList);
        return this;
    }

    /**
     * **参数解释**：用户自定义命名空间黑名单列表。黑名单内命名空间的 Pod 不参与空闲判定。 **取值范围**：命名空间仅支持小写字母、数字和中划线，以字母或数字开头和结尾，最长 63 个字符 **约束限制**：用户自定义黑名单字段最多可配置 maxBlackListItems 项。默认10项。
     * @return namespaceBlackList
     */
    public List<String> getNamespaceBlackList() {
        return namespaceBlackList;
    }

    public void setNamespaceBlackList(List<String> namespaceBlackList) {
        this.namespaceBlackList = namespaceBlackList;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        IdleAutoRecovery that = (IdleAutoRecovery) obj;
        return Objects.equals(this.actions, that.actions) && Objects.equals(this.mode, that.mode)
            && Objects.equals(this.podBlackList, that.podBlackList)
            && Objects.equals(this.namespaceBlackList, that.namespaceBlackList);
    }

    @Override
    public int hashCode() {
        return Objects.hash(actions, mode, podBlackList, namespaceBlackList);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class IdleAutoRecovery {\n");
        sb.append("    actions: ").append(toIndentedString(actions)).append("\n");
        sb.append("    mode: ").append(toIndentedString(mode)).append("\n");
        sb.append("    podBlackList: ").append(toIndentedString(podBlackList)).append("\n");
        sb.append("    namespaceBlackList: ").append(toIndentedString(namespaceBlackList)).append("\n");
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
