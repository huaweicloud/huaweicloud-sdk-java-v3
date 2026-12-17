package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * 已下发作业的工作负载资源量统计
 */
public class RunningResource {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "infer")

    private Value infer;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "notebook")

    private Value notebook;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "train")

    private Value train;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "warmUpTask")

    private Value warmUpTask;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "x-infer")

    private Value xInfer;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "rl")

    private Value rl;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "sum")

    private Value sum;

    public RunningResource withInfer(Value infer) {
        this.infer = infer;
        return this;
    }

    public RunningResource withInfer(Consumer<Value> inferSetter) {
        if (this.infer == null) {
            this.infer = new Value();
            inferSetter.accept(this.infer);
        }

        return this;
    }

    /**
     * Get infer
     * @return infer
     */
    public Value getInfer() {
        return infer;
    }

    public void setInfer(Value infer) {
        this.infer = infer;
    }

    public RunningResource withNotebook(Value notebook) {
        this.notebook = notebook;
        return this;
    }

    public RunningResource withNotebook(Consumer<Value> notebookSetter) {
        if (this.notebook == null) {
            this.notebook = new Value();
            notebookSetter.accept(this.notebook);
        }

        return this;
    }

    /**
     * Get notebook
     * @return notebook
     */
    public Value getNotebook() {
        return notebook;
    }

    public void setNotebook(Value notebook) {
        this.notebook = notebook;
    }

    public RunningResource withTrain(Value train) {
        this.train = train;
        return this;
    }

    public RunningResource withTrain(Consumer<Value> trainSetter) {
        if (this.train == null) {
            this.train = new Value();
            trainSetter.accept(this.train);
        }

        return this;
    }

    /**
     * Get train
     * @return train
     */
    public Value getTrain() {
        return train;
    }

    public void setTrain(Value train) {
        this.train = train;
    }

    public RunningResource withWarmUpTask(Value warmUpTask) {
        this.warmUpTask = warmUpTask;
        return this;
    }

    public RunningResource withWarmUpTask(Consumer<Value> warmUpTaskSetter) {
        if (this.warmUpTask == null) {
            this.warmUpTask = new Value();
            warmUpTaskSetter.accept(this.warmUpTask);
        }

        return this;
    }

    /**
     * Get warmUpTask
     * @return warmUpTask
     */
    public Value getWarmUpTask() {
        return warmUpTask;
    }

    public void setWarmUpTask(Value warmUpTask) {
        this.warmUpTask = warmUpTask;
    }

    public RunningResource withXInfer(Value xInfer) {
        this.xInfer = xInfer;
        return this;
    }

    public RunningResource withXInfer(Consumer<Value> xInferSetter) {
        if (this.xInfer == null) {
            this.xInfer = new Value();
            xInferSetter.accept(this.xInfer);
        }

        return this;
    }

    /**
     * Get xInfer
     * @return xInfer
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "x-infer")
    public Value getXInfer() {
        return xInfer;
    }

    public void setXInfer(Value xInfer) {
        this.xInfer = xInfer;
    }

    public RunningResource withRl(Value rl) {
        this.rl = rl;
        return this;
    }

    public RunningResource withRl(Consumer<Value> rlSetter) {
        if (this.rl == null) {
            this.rl = new Value();
            rlSetter.accept(this.rl);
        }

        return this;
    }

    /**
     * Get rl
     * @return rl
     */
    public Value getRl() {
        return rl;
    }

    public void setRl(Value rl) {
        this.rl = rl;
    }

    public RunningResource withSum(Value sum) {
        this.sum = sum;
        return this;
    }

    public RunningResource withSum(Consumer<Value> sumSetter) {
        if (this.sum == null) {
            this.sum = new Value();
            sumSetter.accept(this.sum);
        }

        return this;
    }

    /**
     * Get sum
     * @return sum
     */
    public Value getSum() {
        return sum;
    }

    public void setSum(Value sum) {
        this.sum = sum;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RunningResource that = (RunningResource) obj;
        return Objects.equals(this.infer, that.infer) && Objects.equals(this.notebook, that.notebook)
            && Objects.equals(this.train, that.train) && Objects.equals(this.warmUpTask, that.warmUpTask)
            && Objects.equals(this.xInfer, that.xInfer) && Objects.equals(this.rl, that.rl)
            && Objects.equals(this.sum, that.sum);
    }

    @Override
    public int hashCode() {
        return Objects.hash(infer, notebook, train, warmUpTask, xInfer, rl, sum);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class RunningResource {\n");
        sb.append("    infer: ").append(toIndentedString(infer)).append("\n");
        sb.append("    notebook: ").append(toIndentedString(notebook)).append("\n");
        sb.append("    train: ").append(toIndentedString(train)).append("\n");
        sb.append("    warmUpTask: ").append(toIndentedString(warmUpTask)).append("\n");
        sb.append("    xInfer: ").append(toIndentedString(xInfer)).append("\n");
        sb.append("    rl: ").append(toIndentedString(rl)).append("\n");
        sb.append("    sum: ").append(toIndentedString(sum)).append("\n");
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
