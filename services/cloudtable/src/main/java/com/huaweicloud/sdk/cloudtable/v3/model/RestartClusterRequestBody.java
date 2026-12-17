package com.huaweicloud.sdk.cloudtable.v3.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * 重启集群请求体，可为空。
 */
public class RestartClusterRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "restart")

    private RestartClusterAction restart;

    public RestartClusterRequestBody withRestart(RestartClusterAction restart) {
        this.restart = restart;
        return this;
    }

    public RestartClusterRequestBody withRestart(Consumer<RestartClusterAction> restartSetter) {
        if (this.restart == null) {
            this.restart = new RestartClusterAction();
            restartSetter.accept(this.restart);
        }

        return this;
    }

    /**
     * Get restart
     * @return restart
     */
    public RestartClusterAction getRestart() {
        return restart;
    }

    public void setRestart(RestartClusterAction restart) {
        this.restart = restart;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RestartClusterRequestBody that = (RestartClusterRequestBody) obj;
        return Objects.equals(this.restart, that.restart);
    }

    @Override
    public int hashCode() {
        return Objects.hash(restart);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class RestartClusterRequestBody {\n");
        sb.append("    restart: ").append(toIndentedString(restart)).append("\n");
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
