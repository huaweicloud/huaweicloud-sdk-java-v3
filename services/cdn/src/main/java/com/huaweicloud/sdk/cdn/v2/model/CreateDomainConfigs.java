package com.huaweicloud.sdk.cdn.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释：** 创建域名时同步配置的配置项，创建域名后可通过\&quot;修改域名全量配置\&quot;接口再次调整 **约束限制：** 不涉及
 */
public class CreateDomainConfigs {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "error_code_cache")

    private List<ErrorCodeCache> errorCodeCache = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "ip_filter")

    private IpFilter ipFilter;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "flow_limit_strategy")

    private List<FlowLimitStrategy> flowLimitStrategy = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "bandwidth_alarm_strategy")

    private BandwidthAlarmStrategy bandwidthAlarmStrategy;

    public CreateDomainConfigs withErrorCodeCache(List<ErrorCodeCache> errorCodeCache) {
        this.errorCodeCache = errorCodeCache;
        return this;
    }

    public CreateDomainConfigs addErrorCodeCacheItem(ErrorCodeCache errorCodeCacheItem) {
        if (this.errorCodeCache == null) {
            this.errorCodeCache = new ArrayList<>();
        }
        this.errorCodeCache.add(errorCodeCacheItem);
        return this;
    }

    public CreateDomainConfigs withErrorCodeCache(Consumer<List<ErrorCodeCache>> errorCodeCacheSetter) {
        if (this.errorCodeCache == null) {
            this.errorCodeCache = new ArrayList<>();
        }
        errorCodeCacheSetter.accept(this.errorCodeCache);
        return this;
    }

    /**
     * **参数解释：** 将源站返回的错误状态码缓存到CDN节点，用户再次请求时由CDN直接响应给用户错误码 **约束限制：** 不涉及
     * @return errorCodeCache
     */
    public List<ErrorCodeCache> getErrorCodeCache() {
        return errorCodeCache;
    }

    public void setErrorCodeCache(List<ErrorCodeCache> errorCodeCache) {
        this.errorCodeCache = errorCodeCache;
    }

    public CreateDomainConfigs withIpFilter(IpFilter ipFilter) {
        this.ipFilter = ipFilter;
        return this;
    }

    public CreateDomainConfigs withIpFilter(Consumer<IpFilter> ipFilterSetter) {
        if (this.ipFilter == null) {
            this.ipFilter = new IpFilter();
            ipFilterSetter.accept(this.ipFilter);
        }

        return this;
    }

    /**
     * Get ipFilter
     * @return ipFilter
     */
    public IpFilter getIpFilter() {
        return ipFilter;
    }

    public void setIpFilter(IpFilter ipFilter) {
        this.ipFilter = ipFilter;
    }

    public CreateDomainConfigs withFlowLimitStrategy(List<FlowLimitStrategy> flowLimitStrategy) {
        this.flowLimitStrategy = flowLimitStrategy;
        return this;
    }

    public CreateDomainConfigs addFlowLimitStrategyItem(FlowLimitStrategy flowLimitStrategyItem) {
        if (this.flowLimitStrategy == null) {
            this.flowLimitStrategy = new ArrayList<>();
        }
        this.flowLimitStrategy.add(flowLimitStrategyItem);
        return this;
    }

    public CreateDomainConfigs withFlowLimitStrategy(Consumer<List<FlowLimitStrategy>> flowLimitStrategySetter) {
        if (this.flowLimitStrategy == null) {
            this.flowLimitStrategy = new ArrayList<>();
        }
        flowLimitStrategySetter.accept(this.flowLimitStrategy);
        return this;
    }

    /**
     * **参数解释：** 设置用量封顶阈值，当实际用量大于阈值时停用域名，有效预防流量盗刷或恶意攻击带来的高额账单。  > 由于监控数据存在时延，域名将在用量达到阈值后的10分钟左右被停用  **约束限制：** 不涉及
     * @return flowLimitStrategy
     */
    public List<FlowLimitStrategy> getFlowLimitStrategy() {
        return flowLimitStrategy;
    }

    public void setFlowLimitStrategy(List<FlowLimitStrategy> flowLimitStrategy) {
        this.flowLimitStrategy = flowLimitStrategy;
    }

    public CreateDomainConfigs withBandwidthAlarmStrategy(BandwidthAlarmStrategy bandwidthAlarmStrategy) {
        this.bandwidthAlarmStrategy = bandwidthAlarmStrategy;
        return this;
    }

    public CreateDomainConfigs withBandwidthAlarmStrategy(
        Consumer<BandwidthAlarmStrategy> bandwidthAlarmStrategySetter) {
        if (this.bandwidthAlarmStrategy == null) {
            this.bandwidthAlarmStrategy = new BandwidthAlarmStrategy();
            bandwidthAlarmStrategySetter.accept(this.bandwidthAlarmStrategy);
        }

        return this;
    }

    /**
     * Get bandwidthAlarmStrategy
     * @return bandwidthAlarmStrategy
     */
    public BandwidthAlarmStrategy getBandwidthAlarmStrategy() {
        return bandwidthAlarmStrategy;
    }

    public void setBandwidthAlarmStrategy(BandwidthAlarmStrategy bandwidthAlarmStrategy) {
        this.bandwidthAlarmStrategy = bandwidthAlarmStrategy;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CreateDomainConfigs that = (CreateDomainConfigs) obj;
        return Objects.equals(this.errorCodeCache, that.errorCodeCache) && Objects.equals(this.ipFilter, that.ipFilter)
            && Objects.equals(this.flowLimitStrategy, that.flowLimitStrategy)
            && Objects.equals(this.bandwidthAlarmStrategy, that.bandwidthAlarmStrategy);
    }

    @Override
    public int hashCode() {
        return Objects.hash(errorCodeCache, ipFilter, flowLimitStrategy, bandwidthAlarmStrategy);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CreateDomainConfigs {\n");
        sb.append("    errorCodeCache: ").append(toIndentedString(errorCodeCache)).append("\n");
        sb.append("    ipFilter: ").append(toIndentedString(ipFilter)).append("\n");
        sb.append("    flowLimitStrategy: ").append(toIndentedString(flowLimitStrategy)).append("\n");
        sb.append("    bandwidthAlarmStrategy: ").append(toIndentedString(bandwidthAlarmStrategy)).append("\n");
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
