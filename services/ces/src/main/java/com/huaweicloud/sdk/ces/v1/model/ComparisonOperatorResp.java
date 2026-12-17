package com.huaweicloud.sdk.ces.v1.model;

import java.util.Objects;

/**
 * **参数解释**： 阈值符号。     **取值范围**： - \\&gt; 大于 - &lt; 小于 - \\&gt;&#x3D; 大于等于 - &lt;&#x3D; 小于等于 - &#x3D; 等于 - !&#x3D; 不等于 - cycle_decrease 环比下降 - cycle_increase 环比上升 - cycle_wave 环比波动 
 */
public class ComparisonOperatorResp {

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
        sb.append("class ComparisonOperatorResp {\n");
        sb.append("}");
        return sb.toString();
    }

}
