package com.huaweicloud.sdk.ces.v2.model;

import java.util.Objects;

/**
 * **参数解释**： 多个指标名称。 **约束限制**： 当view为table时，才能传该参数。 **取值范围**： 长度为1到1080个字符，只能选择同维度下多个指标，多个指标名称之间用逗号隔开。 **默认取值**： 不涉及。 
 */
public class MultiMetricName {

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
        sb.append("class MultiMetricName {\n");
        sb.append("}");
        return sb.toString();
    }

}
