package com.huaweicloud.sdk.ces.v2.model;

import java.util.Objects;

/**
 * **参数解释**： 关联ID，为告警规则ID或者告警策略ID。 - 告警规则ID，通过[[查询告警规则列表（推荐）](https://support.huaweicloud.com/api-ces/ListAlarmRules.html)](tag:hc)[[查询告警规则列表（推荐）](https://support.huaweicloud.com/intl/zh-cn/api-ces/ListAlarmRules.html)](tag:hk)[[查询告警规则列表（推荐）](https://support.huaweicloud.com/eu/api-ces/ListAlarmRules.html)](tag:hws_eu)[[查询告警规则列表（推荐）](ListAlarmRules.xml)](tag:ax,cmcc,ctc,dt,dt_test,hcso_dt,fcs,fcs_vm,mix,g42,hk_g42,hk_sbc,hk_tm,hk_vdf,hws_ocb,ocb,sbc,srg)接口获取告警规则ID。 - 告警策略ID，通过[[查询一键告警关联告警规则列表](https://support.huaweicloud.com/api-ces/ListOneClickAlarmRules.html)](tag:hc)[[查询一键告警关联告警规则列表](https://support.huaweicloud.com/intl/zh-cn/api-ces/ListOneClickAlarmRules.html)](tag:hk)[[查询一键告警关联告警规则列表](https://support.huaweicloud.com/eu/api-ces/ListOneClickAlarmRules.html)](tag:hws_eu)[[查询一键告警关联告警规则列表](ListOneClickAlarmRules.xml)](tag:ax,cmcc,ctc,dt,dt_test,hcso_dt,fcs,fcs_vm,mix,g42,hk_g42,hk_sbc,hk_tm,hk_vdf,hws_ocb,ocb,sbc,srg)接口获取告警策略ID。 **约束限制**： 不涉及。 **取值范围**： 只能包含字母、数字、“-”，长度为1到64个字符。 **默认取值**： 不涉及。 
 */
public class RelationID {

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
        sb.append("class RelationID {\n");
        sb.append("}");
        return sb.toString();
    }

}
