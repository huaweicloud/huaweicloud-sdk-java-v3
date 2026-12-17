package com.huaweicloud.sdk.ces.v2.model;

import java.util.Objects;

/**
 * **参数解释**： 聚合维度。 **约束限制**： 当rollup_enable为true时必填。 **取值范围**： 长度为1到32个字符，可以聚合到指标所属维度及指标所属维度的上层维度，当指标所在维度是一维时，可以聚合到用户维度。 **默认取值**： 不涉及。 
 */
public class RollupDimension {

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
        sb.append("class RollupDimension {\n");
        sb.append("}");
        return sb.toString();
    }

}
