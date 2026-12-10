package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * Extend
 */
public class Extend {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "field")

    private String field;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cn")

    private String cn;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "des_cn")

    private String desCn;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "en")

    private String en;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "des_en")

    private String desEn;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "unit")

    private String unit;

    public Extend withField(String field) {
        this.field = field;
        return this;
    }

    /**
     * **参数解释**：指标扩展字段。 **取值范围**：不涉及。
     * @return field
     */
    public String getField() {
        return field;
    }

    public void setField(String field) {
        this.field = field;
    }

    public Extend withCn(String cn) {
        this.cn = cn;
        return this;
    }

    /**
     * **参数解释**：指标扩展字段中文名称。 **取值范围**：不涉及。
     * @return cn
     */
    public String getCn() {
        return cn;
    }

    public void setCn(String cn) {
        this.cn = cn;
    }

    public Extend withDesCn(String desCn) {
        this.desCn = desCn;
        return this;
    }

    /**
     * **参数解释**：指标扩展字段中文描述。 **取值范围**：不涉及。
     * @return desCn
     */
    public String getDesCn() {
        return desCn;
    }

    public void setDesCn(String desCn) {
        this.desCn = desCn;
    }

    public Extend withEn(String en) {
        this.en = en;
        return this;
    }

    /**
     * **参数解释**：指标扩展字段英文名称。 **取值范围**：不涉及。
     * @return en
     */
    public String getEn() {
        return en;
    }

    public void setEn(String en) {
        this.en = en;
    }

    public Extend withDesEn(String desEn) {
        this.desEn = desEn;
        return this;
    }

    /**
     * **参数解释**：指标扩展字段英文描述。 **取值范围**：不涉及。
     * @return desEn
     */
    public String getDesEn() {
        return desEn;
    }

    public void setDesEn(String desEn) {
        this.desEn = desEn;
    }

    public Extend withUnit(String unit) {
        this.unit = unit;
        return this;
    }

    /**
     * **参数解释**：指标扩展字段单位。 **取值范围**：不涉及。
     * @return unit
     */
    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Extend that = (Extend) obj;
        return Objects.equals(this.field, that.field) && Objects.equals(this.cn, that.cn)
            && Objects.equals(this.desCn, that.desCn) && Objects.equals(this.en, that.en)
            && Objects.equals(this.desEn, that.desEn) && Objects.equals(this.unit, that.unit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(field, cn, desCn, en, desEn, unit);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class Extend {\n");
        sb.append("    field: ").append(toIndentedString(field)).append("\n");
        sb.append("    cn: ").append(toIndentedString(cn)).append("\n");
        sb.append("    desCn: ").append(toIndentedString(desCn)).append("\n");
        sb.append("    en: ").append(toIndentedString(en)).append("\n");
        sb.append("    desEn: ").append(toIndentedString(desEn)).append("\n");
        sb.append("    unit: ").append(toIndentedString(unit)).append("\n");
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
