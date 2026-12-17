package com.huaweicloud.sdk.ces.v2.model;

import java.util.Objects;

/**
 * **参数解释**： 一键告警的描述信息。 **取值范围**： 字符长度在0到256之间。 
 */
public class OneClickAlarmDescriptionResp {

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
        sb.append("class OneClickAlarmDescriptionResp {\n");
        sb.append("}");
        return sb.toString();
    }

}
