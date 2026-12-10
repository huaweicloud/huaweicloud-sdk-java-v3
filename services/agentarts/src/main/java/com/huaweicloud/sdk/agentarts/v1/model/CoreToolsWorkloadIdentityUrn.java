package com.huaweicloud.sdk.agentarts.v1.model;

import java.util.Objects;

/**
 * **参数解释：** 工作负载身份的URN，格式为 agentarts:{region}:{project_id}:codeInterpreter:{resource_id}。 **取值范围：** 最小长度1，最大长度1024个字符。
 */
public class CoreToolsWorkloadIdentityUrn {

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
        sb.append("class CoreToolsWorkloadIdentityUrn {\n");
        sb.append("}");
        return sb.toString();
    }

}
