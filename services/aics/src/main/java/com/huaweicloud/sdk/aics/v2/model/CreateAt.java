package com.huaweicloud.sdk.aics.v2.model;

import java.util.Objects;

/**
 * **参数解释**: 资源或操作的创建时间。 **取值范围**: 格式为yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSSXXX。例如：2026-05-22T06:30:45.123Z。 
 */
public class CreateAt {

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
        sb.append("class CreateAt {\n");
        sb.append("}");
        return sb.toString();
    }

}
