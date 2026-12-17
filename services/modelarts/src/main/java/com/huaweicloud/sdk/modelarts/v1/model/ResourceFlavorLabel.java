package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 资源规格的标签信息。
 */
public class ResourceFlavorLabel {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "os.modelarts/scope")

    private String osModelartsScope;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "os.modelarts.flavor/baremetal")

    private String osModelartsFlavorBaremetal;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "os.modelarts.flavor/localdisk")

    private String osModelartsFlavorLocaldisk;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "os.modelarts/region")

    private String osModelartsRegion;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "os.modelarts.flavor/XParameterPlane")

    private String osModelartsFlavorXParameterPlane;

    public ResourceFlavorLabel withOsModelartsScope(String osModelartsScope) {
        this.osModelartsScope = osModelartsScope;
        return this;
    }

    /**
     * **参数解释**：资源规格支持作业类型，以“.”分割。 **约束限制**：不涉及。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return osModelartsScope
     */
    public String getOsModelartsScope() {
        return osModelartsScope;
    }

    public void setOsModelartsScope(String osModelartsScope) {
        this.osModelartsScope = osModelartsScope;
    }

    public ResourceFlavorLabel withOsModelartsFlavorBaremetal(String osModelartsFlavorBaremetal) {
        this.osModelartsFlavorBaremetal = osModelartsFlavorBaremetal;
        return this;
    }

    /**
     * **参数解释**：裸金属规格标志。true表示该规格是裸金属规格。 **约束限制**：不涉及。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return osModelartsFlavorBaremetal
     */
    public String getOsModelartsFlavorBaremetal() {
        return osModelartsFlavorBaremetal;
    }

    public void setOsModelartsFlavorBaremetal(String osModelartsFlavorBaremetal) {
        this.osModelartsFlavorBaremetal = osModelartsFlavorBaremetal;
    }

    public ResourceFlavorLabel withOsModelartsFlavorLocaldisk(String osModelartsFlavorLocaldisk) {
        this.osModelartsFlavorLocaldisk = osModelartsFlavorLocaldisk;
        return this;
    }

    /**
     * **参数解释**：是否含有本地盘标志。true表示该规格含有本地盘。 **约束限制**：不涉及。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return osModelartsFlavorLocaldisk
     */
    public String getOsModelartsFlavorLocaldisk() {
        return osModelartsFlavorLocaldisk;
    }

    public void setOsModelartsFlavorLocaldisk(String osModelartsFlavorLocaldisk) {
        this.osModelartsFlavorLocaldisk = osModelartsFlavorLocaldisk;
    }

    public ResourceFlavorLabel withOsModelartsRegion(String osModelartsRegion) {
        this.osModelartsRegion = osModelartsRegion;
        return this;
    }

    /**
     * **参数解释**：资源所属region。 **约束限制**：不涉及。 **取值范围**：不涉及。 **默认取值**：不涉及。
     * @return osModelartsRegion
     */
    public String getOsModelartsRegion() {
        return osModelartsRegion;
    }

    public void setOsModelartsRegion(String osModelartsRegion) {
        this.osModelartsRegion = osModelartsRegion;
    }

    public ResourceFlavorLabel withOsModelartsFlavorXParameterPlane(String osModelartsFlavorXParameterPlane) {
        this.osModelartsFlavorXParameterPlane = osModelartsFlavorXParameterPlane;
        return this;
    }

    /**
     * **参数解释**：该资源规格创建的节点间支持的跨参数面方案。 **约束限制**：不涉及。 **取值范围**：可选值如下： - tongtu：启用通途（SoftUB）协议实现跨物理集群之间的参数面数据传输。 **默认取值**：不涉及。
     * @return osModelartsFlavorXParameterPlane
     */
    public String getOsModelartsFlavorXParameterPlane() {
        return osModelartsFlavorXParameterPlane;
    }

    public void setOsModelartsFlavorXParameterPlane(String osModelartsFlavorXParameterPlane) {
        this.osModelartsFlavorXParameterPlane = osModelartsFlavorXParameterPlane;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ResourceFlavorLabel that = (ResourceFlavorLabel) obj;
        return Objects.equals(this.osModelartsScope, that.osModelartsScope)
            && Objects.equals(this.osModelartsFlavorBaremetal, that.osModelartsFlavorBaremetal)
            && Objects.equals(this.osModelartsFlavorLocaldisk, that.osModelartsFlavorLocaldisk)
            && Objects.equals(this.osModelartsRegion, that.osModelartsRegion)
            && Objects.equals(this.osModelartsFlavorXParameterPlane, that.osModelartsFlavorXParameterPlane);
    }

    @Override
    public int hashCode() {
        return Objects.hash(osModelartsScope,
            osModelartsFlavorBaremetal,
            osModelartsFlavorLocaldisk,
            osModelartsRegion,
            osModelartsFlavorXParameterPlane);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ResourceFlavorLabel {\n");
        sb.append("    osModelartsScope: ").append(toIndentedString(osModelartsScope)).append("\n");
        sb.append("    osModelartsFlavorBaremetal: ").append(toIndentedString(osModelartsFlavorBaremetal)).append("\n");
        sb.append("    osModelartsFlavorLocaldisk: ").append(toIndentedString(osModelartsFlavorLocaldisk)).append("\n");
        sb.append("    osModelartsRegion: ").append(toIndentedString(osModelartsRegion)).append("\n");
        sb.append("    osModelartsFlavorXParameterPlane: ")
            .append(toIndentedString(osModelartsFlavorXParameterPlane))
            .append("\n");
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
