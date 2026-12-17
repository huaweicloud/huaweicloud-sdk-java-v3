package com.huaweicloud.sdk.optverse.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.huaweicloud.sdk.core.http.FormDataPart;
import com.huaweicloud.sdk.core.http.SdkFormDataBody;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * ShowTaskRunningLogRequestBody
 */
public class ShowTaskRunningLogRequestBody implements SdkFormDataBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "start_byte")

    private BigDecimal startByte;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "end_byte")

    private BigDecimal endByte;

    public ShowTaskRunningLogRequestBody withStartByte(BigDecimal startByte) {
        this.startByte = startByte;
        return this;
    }

    /**
     * **参数解释**： 算法的启动时间。 **约束限制**： 不涉及 **取值范围**： 不涉及 **默认取值**： 不涉及 
     * minimum: 0
     * maximum: 9999999999999
     * @return startByte
     */
    public BigDecimal getStartByte() {
        return startByte;
    }

    public void setStartByte(BigDecimal startByte) {
        this.startByte = startByte;
    }

    public ShowTaskRunningLogRequestBody withEndByte(BigDecimal endByte) {
        this.endByte = endByte;
        return this;
    }

    /**
     * **参数解释**： 算法的最后更新时间。 **约束限制**： 不涉及 **取值范围**： 不涉及 **默认取值**： 不涉及 
     * minimum: 0
     * maximum: 9999999999999
     * @return endByte
     */
    public BigDecimal getEndByte() {
        return endByte;
    }

    public void setEndByte(BigDecimal endByte) {
        this.endByte = endByte;
    }

    @Override
    public Map<String, FormDataPart<?>> buildFormData() {
        return new LinkedHashMap<String, FormDataPart<?>>() {

            private static final long serialVersionUID = 1L;
            {
                if (startByte != null) {
                    put("start_byte", new FormDataPart<>(startByte));
                }
                if (endByte != null) {
                    put("end_byte", new FormDataPart<>(endByte));
                }
            }
        };
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ShowTaskRunningLogRequestBody that = (ShowTaskRunningLogRequestBody) obj;
        return Objects.equals(this.startByte, that.startByte) && Objects.equals(this.endByte, that.endByte);
    }

    @Override
    public int hashCode() {
        return Objects.hash(startByte, endByte);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ShowTaskRunningLogRequestBody {\n");
        sb.append("    startByte: ").append(toIndentedString(startByte)).append("\n");
        sb.append("    endByte: ").append(toIndentedString(endByte)).append("\n");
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
