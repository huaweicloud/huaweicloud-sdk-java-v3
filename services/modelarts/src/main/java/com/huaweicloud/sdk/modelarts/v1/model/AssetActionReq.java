package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * **参数解释**：资产可执行操作详情配置。 **约束限制**：不涉及。
 */
public class AssetActionReq {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "action_type")

    private String actionType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "action_dir")

    private String actionDir;

    public AssetActionReq withActionType(String actionType) {
        this.actionType = actionType;
        return this;
    }

    /**
     * **参数解释**：资产action类型。 **约束限制**：0-32位字符。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return actionType
     */
    public String getActionType() {
        return actionType;
    }

    public void setActionType(String actionType) {
        this.actionType = actionType;
    }

    public AssetActionReq withActionDir(String actionDir) {
        this.actionDir = actionDir;
        return this;
    }

    /**
     * **参数解释**：资产action配置文件地址。 **约束限制**：0-32位字符。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return actionDir
     */
    public String getActionDir() {
        return actionDir;
    }

    public void setActionDir(String actionDir) {
        this.actionDir = actionDir;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AssetActionReq that = (AssetActionReq) obj;
        return Objects.equals(this.actionType, that.actionType) && Objects.equals(this.actionDir, that.actionDir);
    }

    @Override
    public int hashCode() {
        return Objects.hash(actionType, actionDir);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class AssetActionReq {\n");
        sb.append("    actionType: ").append(toIndentedString(actionType)).append("\n");
        sb.append("    actionDir: ").append(toIndentedString(actionDir)).append("\n");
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
