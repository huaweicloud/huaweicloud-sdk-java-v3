package com.huaweicloud.sdk.ces.v1.model;

import java.util.Objects;

/**
 * **参数解释**： TMS标签值，与标签键配合使用，遵循TMS标签值规范。 **约束限制**： 不涉及 **取值范围**： 长度为0~43个字符，由中文字符、英文字母、数字、下划线线（_）、连字符（-）组成。 **默认取值**： 不涉及 
 */
public class TMSValue {

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        return Objects.hash();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class TMSValue {\n");
        sb.append("}");
        return sb.toString();
    }

}
