package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释：** 更新自定义记忆策略（请求体）。所有字段可选，仅更新传入字段。 步骤列表采用全量替换语义：传入的 steps 将完全替代现有步骤。 **约束限制：** 不涉及。 **取值范围：** 不涉及。 **默认取值：** 不涉及。 
 */
public class UpdateCoreSpaceMemoryStrategyRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "name")

    private String name;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "steps")

    private List<CoreSpaceMemoryStrategyStepRequestBody> steps = null;

    public UpdateCoreSpaceMemoryStrategyRequestBody withName(String name) {
        this.name = name;
        return this;
    }

    /**
     * **参数解释：** 策略名称，用于标识和区分不同的记忆策略。 **约束限制：** 不涉及。 **取值范围：** 只能由字母、数字和中划线组成，长度1-48字符。 **默认取值：** 不涉及。 
     * @return name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public UpdateCoreSpaceMemoryStrategyRequestBody withSteps(List<CoreSpaceMemoryStrategyStepRequestBody> steps) {
        this.steps = steps;
        return this;
    }

    public UpdateCoreSpaceMemoryStrategyRequestBody addStepsItem(CoreSpaceMemoryStrategyStepRequestBody stepsItem) {
        if (this.steps == null) {
            this.steps = new ArrayList<>();
        }
        this.steps.add(stepsItem);
        return this;
    }

    public UpdateCoreSpaceMemoryStrategyRequestBody withSteps(
        Consumer<List<CoreSpaceMemoryStrategyStepRequestBody>> stepsSetter) {
        if (this.steps == null) {
            this.steps = new ArrayList<>();
        }
        stepsSetter.accept(this.steps);
        return this;
    }

    /**
     * **参数解释：** 记忆策略步骤列表，用于定义策略的执行流程。每个步骤为CoreSpaceMemoryStrategyStepRequestBody对象，包含步骤执行顺序、步骤类型和执行指令等信息。更新时采用全量替换语义，传入的steps将完全替代现有步骤。 **约束限制：** 数组长度0-20个。 **取值范围：** 不涉及。 **默认取值：** 不涉及。 
     * @return steps
     */
    public List<CoreSpaceMemoryStrategyStepRequestBody> getSteps() {
        return steps;
    }

    public void setSteps(List<CoreSpaceMemoryStrategyStepRequestBody> steps) {
        this.steps = steps;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UpdateCoreSpaceMemoryStrategyRequestBody that = (UpdateCoreSpaceMemoryStrategyRequestBody) obj;
        return Objects.equals(this.name, that.name) && Objects.equals(this.steps, that.steps);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, steps);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UpdateCoreSpaceMemoryStrategyRequestBody {\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    steps: ").append(toIndentedString(steps)).append("\n");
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
