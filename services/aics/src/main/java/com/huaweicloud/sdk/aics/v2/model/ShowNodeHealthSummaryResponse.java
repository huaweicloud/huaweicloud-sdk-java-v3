package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.huaweicloud.sdk.core.SdkResponse;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * Response Object
 */
public class ShowNodeHealthSummaryResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "health_summary")

    private ShowNodeHealthSummaryResponseBodyHealthSummary healthSummary;

    public ShowNodeHealthSummaryResponse withHealthSummary(
        ShowNodeHealthSummaryResponseBodyHealthSummary healthSummary) {
        this.healthSummary = healthSummary;
        return this;
    }

    public ShowNodeHealthSummaryResponse withHealthSummary(
        Consumer<ShowNodeHealthSummaryResponseBodyHealthSummary> healthSummarySetter) {
        if (this.healthSummary == null) {
            this.healthSummary = new ShowNodeHealthSummaryResponseBodyHealthSummary();
            healthSummarySetter.accept(this.healthSummary);
        }

        return this;
    }

    /**
     * Get healthSummary
     * @return healthSummary
     */
    public ShowNodeHealthSummaryResponseBodyHealthSummary getHealthSummary() {
        return healthSummary;
    }

    public void setHealthSummary(ShowNodeHealthSummaryResponseBodyHealthSummary healthSummary) {
        this.healthSummary = healthSummary;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ShowNodeHealthSummaryResponse that = (ShowNodeHealthSummaryResponse) obj;
        return Objects.equals(this.healthSummary, that.healthSummary);
    }

    @Override
    public int hashCode() {
        return Objects.hash(healthSummary);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ShowNodeHealthSummaryResponse {\n");
        sb.append("    healthSummary: ").append(toIndentedString(healthSummary)).append("\n");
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
