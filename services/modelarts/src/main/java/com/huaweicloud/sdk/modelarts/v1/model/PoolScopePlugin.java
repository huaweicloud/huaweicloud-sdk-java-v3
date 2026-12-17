package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释**：资源池作业类型的配置信息。
 */
public class PoolScopePlugin {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "scope")

    private String scope;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "plugins")

    private List<String> plugins = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "externalDependency")

    private Boolean externalDependency;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "supportRetry")

    private Boolean supportRetry;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "reservedNetworkCidr")

    private List<String> reservedNetworkCidr = null;

    public PoolScopePlugin withScope(String scope) {
        this.scope = scope;
        return this;
    }

    /**
     * **参数解释**：作业类型。 **取值范围**：可选值如下：   - Train：训练作业   - Infer：推理作业   - [Notebook：Notebook作业](tag:hc)   - [X-Infer：Kubeinfer作业](tag:hc)   - [X-Infer2.0: 推理2.0 X-In作业](tag:hcs)
     * @return scope
     */
    public String getScope() {
        return scope;
    }

    public void setScope(String scope) {
        this.scope = scope;
    }

    public PoolScopePlugin withPlugins(List<String> plugins) {
        this.plugins = plugins;
        return this;
    }

    public PoolScopePlugin addPluginsItem(String pluginsItem) {
        if (this.plugins == null) {
            this.plugins = new ArrayList<>();
        }
        this.plugins.add(pluginsItem);
        return this;
    }

    public PoolScopePlugin withPlugins(Consumer<List<String>> pluginsSetter) {
        if (this.plugins == null) {
            this.plugins = new ArrayList<>();
        }
        pluginsSetter.accept(this.plugins);
        return this;
    }

    /**
     * **参数解释**：插件列表。
     * @return plugins
     */
    public List<String> getPlugins() {
        return plugins;
    }

    public void setPlugins(List<String> plugins) {
        this.plugins = plugins;
    }

    public PoolScopePlugin withExternalDependency(Boolean externalDependency) {
        this.externalDependency = externalDependency;
        return this;
    }

    /**
     * **参数解释**：是否有外部依赖。 **取值范围**：可选值如下：   - false： 启用该作业类型没有外部依赖。   - true：启用该作业类型有外部依赖。
     * @return externalDependency
     */
    public Boolean getExternalDependency() {
        return externalDependency;
    }

    public void setExternalDependency(Boolean externalDependency) {
        this.externalDependency = externalDependency;
    }

    public PoolScopePlugin withSupportRetry(Boolean supportRetry) {
        this.supportRetry = supportRetry;
        return this;
    }

    /**
     * **参数解释**：是否支持失败重试。 **取值范围**：可选值如下：   - false：不支持。   - true：支持。
     * @return supportRetry
     */
    public Boolean getSupportRetry() {
        return supportRetry;
    }

    public void setSupportRetry(Boolean supportRetry) {
        this.supportRetry = supportRetry;
    }

    public PoolScopePlugin withReservedNetworkCidr(List<String> reservedNetworkCidr) {
        this.reservedNetworkCidr = reservedNetworkCidr;
        return this;
    }

    public PoolScopePlugin addReservedNetworkCidrItem(String reservedNetworkCidrItem) {
        if (this.reservedNetworkCidr == null) {
            this.reservedNetworkCidr = new ArrayList<>();
        }
        this.reservedNetworkCidr.add(reservedNetworkCidrItem);
        return this;
    }

    public PoolScopePlugin withReservedNetworkCidr(Consumer<List<String>> reservedNetworkCidrSetter) {
        if (this.reservedNetworkCidr == null) {
            this.reservedNetworkCidr = new ArrayList<>();
        }
        reservedNetworkCidrSetter.accept(this.reservedNetworkCidr);
        return this;
    }

    /**
     * **参数解释**：保留网段。
     * @return reservedNetworkCidr
     */
    public List<String> getReservedNetworkCidr() {
        return reservedNetworkCidr;
    }

    public void setReservedNetworkCidr(List<String> reservedNetworkCidr) {
        this.reservedNetworkCidr = reservedNetworkCidr;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PoolScopePlugin that = (PoolScopePlugin) obj;
        return Objects.equals(this.scope, that.scope) && Objects.equals(this.plugins, that.plugins)
            && Objects.equals(this.externalDependency, that.externalDependency)
            && Objects.equals(this.supportRetry, that.supportRetry)
            && Objects.equals(this.reservedNetworkCidr, that.reservedNetworkCidr);
    }

    @Override
    public int hashCode() {
        return Objects.hash(scope, plugins, externalDependency, supportRetry, reservedNetworkCidr);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class PoolScopePlugin {\n");
        sb.append("    scope: ").append(toIndentedString(scope)).append("\n");
        sb.append("    plugins: ").append(toIndentedString(plugins)).append("\n");
        sb.append("    externalDependency: ").append(toIndentedString(externalDependency)).append("\n");
        sb.append("    supportRetry: ").append(toIndentedString(supportRetry)).append("\n");
        sb.append("    reservedNetworkCidr: ").append(toIndentedString(reservedNetworkCidr)).append("\n");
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
