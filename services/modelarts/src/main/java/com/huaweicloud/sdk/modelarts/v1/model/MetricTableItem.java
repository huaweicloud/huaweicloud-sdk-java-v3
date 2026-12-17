package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * MetricTableItem
 */
public class MetricTableItem {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "allocated")

    private Allocated allocated;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "capacity")

    private Capacity capacity;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "available")

    private Available available;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "workload")

    private WorkloadInfo workload;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "remainingAvailable")

    private RemainingAvailable remainingAvailable;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "parentRemainingAvailable")

    private ParentRemainingAvailable parentRemainingAvailable;

    public MetricTableItem withAllocated(Allocated allocated) {
        this.allocated = allocated;
        return this;
    }

    public MetricTableItem withAllocated(Consumer<Allocated> allocatedSetter) {
        if (this.allocated == null) {
            this.allocated = new Allocated();
            allocatedSetter.accept(this.allocated);
        }

        return this;
    }

    /**
     * Get allocated
     * @return allocated
     */
    public Allocated getAllocated() {
        return allocated;
    }

    public void setAllocated(Allocated allocated) {
        this.allocated = allocated;
    }

    public MetricTableItem withCapacity(Capacity capacity) {
        this.capacity = capacity;
        return this;
    }

    public MetricTableItem withCapacity(Consumer<Capacity> capacitySetter) {
        if (this.capacity == null) {
            this.capacity = new Capacity();
            capacitySetter.accept(this.capacity);
        }

        return this;
    }

    /**
     * Get capacity
     * @return capacity
     */
    public Capacity getCapacity() {
        return capacity;
    }

    public void setCapacity(Capacity capacity) {
        this.capacity = capacity;
    }

    public MetricTableItem withAvailable(Available available) {
        this.available = available;
        return this;
    }

    public MetricTableItem withAvailable(Consumer<Available> availableSetter) {
        if (this.available == null) {
            this.available = new Available();
            availableSetter.accept(this.available);
        }

        return this;
    }

    /**
     * Get available
     * @return available
     */
    public Available getAvailable() {
        return available;
    }

    public void setAvailable(Available available) {
        this.available = available;
    }

    public MetricTableItem withWorkload(WorkloadInfo workload) {
        this.workload = workload;
        return this;
    }

    public MetricTableItem withWorkload(Consumer<WorkloadInfo> workloadSetter) {
        if (this.workload == null) {
            this.workload = new WorkloadInfo();
            workloadSetter.accept(this.workload);
        }

        return this;
    }

    /**
     * Get workload
     * @return workload
     */
    public WorkloadInfo getWorkload() {
        return workload;
    }

    public void setWorkload(WorkloadInfo workload) {
        this.workload = workload;
    }

    public MetricTableItem withRemainingAvailable(RemainingAvailable remainingAvailable) {
        this.remainingAvailable = remainingAvailable;
        return this;
    }

    public MetricTableItem withRemainingAvailable(Consumer<RemainingAvailable> remainingAvailableSetter) {
        if (this.remainingAvailable == null) {
            this.remainingAvailable = new RemainingAvailable();
            remainingAvailableSetter.accept(this.remainingAvailable);
        }

        return this;
    }

    /**
     * Get remainingAvailable
     * @return remainingAvailable
     */
    public RemainingAvailable getRemainingAvailable() {
        return remainingAvailable;
    }

    public void setRemainingAvailable(RemainingAvailable remainingAvailable) {
        this.remainingAvailable = remainingAvailable;
    }

    public MetricTableItem withParentRemainingAvailable(ParentRemainingAvailable parentRemainingAvailable) {
        this.parentRemainingAvailable = parentRemainingAvailable;
        return this;
    }

    public MetricTableItem withParentRemainingAvailable(
        Consumer<ParentRemainingAvailable> parentRemainingAvailableSetter) {
        if (this.parentRemainingAvailable == null) {
            this.parentRemainingAvailable = new ParentRemainingAvailable();
            parentRemainingAvailableSetter.accept(this.parentRemainingAvailable);
        }

        return this;
    }

    /**
     * Get parentRemainingAvailable
     * @return parentRemainingAvailable
     */
    public ParentRemainingAvailable getParentRemainingAvailable() {
        return parentRemainingAvailable;
    }

    public void setParentRemainingAvailable(ParentRemainingAvailable parentRemainingAvailable) {
        this.parentRemainingAvailable = parentRemainingAvailable;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MetricTableItem that = (MetricTableItem) obj;
        return Objects.equals(this.allocated, that.allocated) && Objects.equals(this.capacity, that.capacity)
            && Objects.equals(this.available, that.available) && Objects.equals(this.workload, that.workload)
            && Objects.equals(this.remainingAvailable, that.remainingAvailable)
            && Objects.equals(this.parentRemainingAvailable, that.parentRemainingAvailable);
    }

    @Override
    public int hashCode() {
        return Objects.hash(allocated, capacity, available, workload, remainingAvailable, parentRemainingAvailable);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class MetricTableItem {\n");
        sb.append("    allocated: ").append(toIndentedString(allocated)).append("\n");
        sb.append("    capacity: ").append(toIndentedString(capacity)).append("\n");
        sb.append("    available: ").append(toIndentedString(available)).append("\n");
        sb.append("    workload: ").append(toIndentedString(workload)).append("\n");
        sb.append("    remainingAvailable: ").append(toIndentedString(remainingAvailable)).append("\n");
        sb.append("    parentRemainingAvailable: ").append(toIndentedString(parentRemainingAvailable)).append("\n");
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
