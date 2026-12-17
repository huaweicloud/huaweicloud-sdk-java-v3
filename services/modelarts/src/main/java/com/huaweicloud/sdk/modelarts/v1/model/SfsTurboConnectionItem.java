package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 通过挂载网卡方式打通网络参数模型。
 */
public class SfsTurboConnectionItem {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "name")

    private String name;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "sfsId")

    private String sfsId;

    public SfsTurboConnectionItem withName(String name) {
        this.name = name;
        return this;
    }

    /**
     * **参数解释**：sfsTurbo实例的名称。 **取值范围**：不涉及。
     * @return name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public SfsTurboConnectionItem withSfsId(String sfsId) {
        this.sfsId = sfsId;
        return this;
    }

    /**
     * **参数解释**：sfsTurbo实例的ID。 **取值范围**：不涉及。
     * @return sfsId
     */
    public String getSfsId() {
        return sfsId;
    }

    public void setSfsId(String sfsId) {
        this.sfsId = sfsId;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SfsTurboConnectionItem that = (SfsTurboConnectionItem) obj;
        return Objects.equals(this.name, that.name) && Objects.equals(this.sfsId, that.sfsId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, sfsId);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class SfsTurboConnectionItem {\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    sfsId: ").append(toIndentedString(sfsId)).append("\n");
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
