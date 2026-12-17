package com.huaweicloud.sdk.ces.v2.model;

import java.util.Objects;

/**
 * **参数解释**： 资源分组的名称。  **约束限制**： 不涉及 **取值范围**： 只能为字母、数字、汉字、-或_，长度为1到128个字符。 **默认取值**： 不涉及 
 */
public class ResourceGroupName {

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
        sb.append("class ResourceGroupName {\n");
        sb.append("}");
        return sb.toString();
    }

}
