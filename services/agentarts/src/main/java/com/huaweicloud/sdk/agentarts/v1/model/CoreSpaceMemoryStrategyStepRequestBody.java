package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * **参数解释：** 记忆策略执行步骤，定义策略中每个阶段的具体操作。 **约束限制：** 不涉及。 **取值范围：** 不涉及。 **默认取值：** 不涉及。 
 */
public class CoreSpaceMemoryStrategyStepRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "step_order")

    private Integer stepOrder;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "instruction")

    private String instruction;

    public CoreSpaceMemoryStrategyStepRequestBody withStepOrder(Integer stepOrder) {
        this.stepOrder = stepOrder;
        return this;
    }

    /**
     * **参数解释：** 步骤执行顺序，从 1 开始。 **约束限制：** - steps 数组长度必须与所选 strategy_type 的内置模板步数一致：   semantic: 2步, summary: 1步, user_preference: 2步, episodic: 3步, procedural: 2步 - step_order 不可重复，且顺序须与模板一致。 - 每个 step 仅可自定义 instruction，其余属性继承自内置模板 **取值范围：** 1-20 **默认取值：** 不涉及。 
     * minimum: 1
     * maximum: 20
     * @return stepOrder
     */
    public Integer getStepOrder() {
        return stepOrder;
    }

    public void setStepOrder(Integer stepOrder) {
        this.stepOrder = stepOrder;
    }

    public CoreSpaceMemoryStrategyStepRequestBody withInstruction(String instruction) {
        this.instruction = instruction;
        return this;
    }

    /**
     * **参数解释：** 步骤指令（Prompt 模板）。 **约束限制：** 不涉及。 **取值范围：** 支持中文字符、英文字母、数字及常用标点符号，长度0-50000字符。 **默认取值：** 不传使用默认模板，可通过获取内置记忆策略列表接口查看默认模板内容。 
     * @return instruction
     */
    public String getInstruction() {
        return instruction;
    }

    public void setInstruction(String instruction) {
        this.instruction = instruction;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CoreSpaceMemoryStrategyStepRequestBody that = (CoreSpaceMemoryStrategyStepRequestBody) obj;
        return Objects.equals(this.stepOrder, that.stepOrder) && Objects.equals(this.instruction, that.instruction);
    }

    @Override
    public int hashCode() {
        return Objects.hash(stepOrder, instruction);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CoreSpaceMemoryStrategyStepRequestBody {\n");
        sb.append("    stepOrder: ").append(toIndentedString(stepOrder)).append("\n");
        sb.append("    instruction: ").append(toIndentedString(instruction)).append("\n");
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
