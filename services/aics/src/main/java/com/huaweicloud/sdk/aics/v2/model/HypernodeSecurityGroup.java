package com.huaweicloud.sdk.aics.v2.model;

import java.util.Objects;

/**
 * **参数解释**: 安全组ID。 **约束限制**: 不涉及。 **取值范围**: UUID格式。可通过VPC安全组控制台获取。 **默认取值**: 不涉及。 
 */
public class HypernodeSecurityGroup {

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
        sb.append("class HypernodeSecurityGroup {\n");
        sb.append("}");
        return sb.toString();
    }

}
