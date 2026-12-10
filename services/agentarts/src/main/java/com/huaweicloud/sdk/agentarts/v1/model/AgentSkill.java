package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.UUID;

/**
 * 技能引用配置。智能体引用已创建的Skill资源，来源于我的资产。 **约束限制**： - 每个智能体最多50个skill。 - Skill来源于我的资产，通过skill_id唯一引用。
 */
public class AgentSkill {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "skill_id")

    private UUID skillId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "skill_name")

    private String skillName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "description")

    private String description;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "version")

    private Integer version;

    public AgentSkill withSkillId(UUID skillId) {
        this.skillId = skillId;
        return this;
    }

    /**
     * **参数解释**： 引用已创建的Skill资源的唯一标识ID。来源于我的资产。 **约束限制**： Skill资源需提前创建。 **取值范围**： 匹配标准的UUID格式（8-4-4-4-12的十六进制数字串，由连字符分隔），例如0451ff49-3c47-4049-851c-51c23fe7fe69。 **默认取值**： 不涉及。
     * @return skillId
     */
    public UUID getSkillId() {
        return skillId;
    }

    public void setSkillId(UUID skillId) {
        this.skillId = skillId;
    }

    public AgentSkill withSkillName(String skillName) {
        this.skillName = skillName;
        return this;
    }

    /**
     * **参数解释**： 引用已创建的Skill资源名称。来源于我的资产。 **约束限制**： Skill资源需提前创建。 **取值范围**： 长度为1-128个字符。 **默认取值**： 不涉及。
     * @return skillName
     */
    public String getSkillName() {
        return skillName;
    }

    public void setSkillName(String skillName) {
        this.skillName = skillName;
    }

    public AgentSkill withDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * **参数解释**： 技能在当前智能体中的用途说明，便于理解该技能在此智能体场景下的作用。 **约束限制**： 不涉及。 **取值范围**： 长度为0-4096个字符。 **默认取值**： 不涉及。
     * @return description
     */
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public AgentSkill withVersion(Integer version) {
        this.version = version;
        return this;
    }

    /**
     * **参数解释**： 引用的Skill资源版本号。 **约束限制**： 未指定时使用Skill资源的最新版本。 **取值范围**： 1-10000。 **默认取值**： 不涉及。
     * minimum: 1
     * maximum: 10000
     * @return version
     */
    public Integer getVersion() {
        return version;
    }

    public void setVersion(Integer version) {
        this.version = version;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AgentSkill that = (AgentSkill) obj;
        return Objects.equals(this.skillId, that.skillId) && Objects.equals(this.skillName, that.skillName)
            && Objects.equals(this.description, that.description) && Objects.equals(this.version, that.version);
    }

    @Override
    public int hashCode() {
        return Objects.hash(skillId, skillName, description, version);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class AgentSkill {\n");
        sb.append("    skillId: ").append(toIndentedString(skillId)).append("\n");
        sb.append("    skillName: ").append(toIndentedString(skillName)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
        sb.append("    version: ").append(toIndentedString(version)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces
     * (except the first line).
     */
    private String toIndentedString(java.lang.Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }

}
