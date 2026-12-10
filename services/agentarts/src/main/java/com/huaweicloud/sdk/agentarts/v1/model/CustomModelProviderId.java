package com.huaweicloud.sdk.agentarts.v1.model;

import java.util.Objects;

/**
 * **参数解释：** 模型提供商ID。 获取方式： 1. 进入AgentArts平台，在左侧导航栏选择“托管与运行 &gt; 模型”，单击“模型”，进入详情界面。 2. 在模型提供商详情页面的“基本信息”页签中的“ID”处复制ID即可。 **约束限制：** 不涉及。 **取值范围：** 匹配标准的UUID格式（8-4-4-4-12的十六进制数字串，由连字符分隔），符合正则条件^[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}$。 **默认取值：** 不涉及。 
 */
public class CustomModelProviderId {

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
        sb.append("class CustomModelProviderId {\n");
        sb.append("}");
        return sb.toString();
    }

}
