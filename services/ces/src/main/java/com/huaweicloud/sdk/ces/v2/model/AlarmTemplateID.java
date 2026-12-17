package com.huaweicloud.sdk.ces.v2.model;

import java.util.Objects;

/**
 * **参数解释**： 告警规则关联告警模板ID，通过[[查询告警模板列表](https://support.huaweicloud.com/api-ces/ListAlarmTemplates.html)](tag:hc)[[查询告警模板列表](https://support.huaweicloud.com/intl/zh-cn/api-ces/ListAlarmTemplates.html)](tag:hk)[[查询告警模板列表](https://support.huaweicloud.com/eu/api-ces/ListAlarmTemplates.html)](tag:hws_eu)[[查询告警模板列表](ListAlarmTemplates.xml)](tag:ax,cmcc,ctc,dt,dt_test,hcso_dt,fcs,fcs_vm,mix,g42,hk_g42,hk_sbc,hk_tm,hk_vdf,hws_ocb,ocb,sbc,srg)接口获取告警模板ID。 **约束限制**： 如果传了，告警规则关联的策略会和告警模板策略联动变化。 **取值范围**： 以at开头，只包含字母、数字，长度为2到64个字符。          **默认取值**： 不涉及。 
 */
public class AlarmTemplateID {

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
        sb.append("class AlarmTemplateID {\n");
        sb.append("}");
        return sb.toString();
    }

}
