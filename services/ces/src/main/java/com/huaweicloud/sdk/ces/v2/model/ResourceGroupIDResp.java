package com.huaweicloud.sdk.ces.v2.model;

import java.util.Objects;

/**
 * **参数解释**： 资源分组ID。 **取值范围**： 以rg开头，后跟0到22位由字母或数字组成的字符串。总长度为2到24个字符。 
 */
public class ResourceGroupIDResp {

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
        sb.append("class ResourceGroupIDResp {\n");
        sb.append("}");
        return sb.toString();
    }

}
