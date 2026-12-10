package com.huaweicloud.sdk.cdn.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释：** 域名模板配置 **约束限制：** 不涉及
 */
public class TemplateConfigs {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "http_response_header")

    private List<HttpResponseHeader> httpResponseHeader = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cache_rules")

    private List<CacheRules> cacheRules = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "origin_follow302_status")

    private String originFollow302Status;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "compress")

    private Compress compress;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "origin_range_status")

    private String originRangeStatus;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "ip_filter")

    private IpFilter ipFilter;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "referer")

    private RefererConfig referer;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "user_agent_filter")

    private UserAgentFilter userAgentFilter;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "flow_limit_strategy")

    private List<FlowLimitStrategy> flowLimitStrategy = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "origin_request_header")

    private List<OriginRequestHeader> originRequestHeader = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "https")

    private HttpTemplateBody https;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "quic")

    private Quic quic;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "force_redirect")

    private ForceRedirectConfig forceRedirect;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "https_tls_version")

    private HttpsTlsVersion httpsTlsVersion;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "access_area_filter")

    private List<AccessAreaFilter> accessAreaFilter = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "url_auth")

    private UrlAuth urlAuth;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "rules")

    private List<RuleResponse> rules = null;

    public TemplateConfigs withHttpResponseHeader(List<HttpResponseHeader> httpResponseHeader) {
        this.httpResponseHeader = httpResponseHeader;
        return this;
    }

    public TemplateConfigs addHttpResponseHeaderItem(HttpResponseHeader httpResponseHeaderItem) {
        if (this.httpResponseHeader == null) {
            this.httpResponseHeader = new ArrayList<>();
        }
        this.httpResponseHeader.add(httpResponseHeaderItem);
        return this;
    }

    public TemplateConfigs withHttpResponseHeader(Consumer<List<HttpResponseHeader>> httpResponseHeaderSetter) {
        if (this.httpResponseHeader == null) {
            this.httpResponseHeader = new ArrayList<>();
        }
        httpResponseHeaderSetter.accept(this.httpResponseHeader);
        return this;
    }

    /**
     * **参数解释：** HTTP响应头，CDN节点响应客户端时，根据HTTP响应头配置操作响应的HTTP头部信息 **约束限制：** - 调用接口修改响应头时，将覆盖原先已配置的响应头，因此，在使用此接口时，请上传全量头部信息
     * @return httpResponseHeader
     */
    public List<HttpResponseHeader> getHttpResponseHeader() {
        return httpResponseHeader;
    }

    public void setHttpResponseHeader(List<HttpResponseHeader> httpResponseHeader) {
        this.httpResponseHeader = httpResponseHeader;
    }

    public TemplateConfigs withCacheRules(List<CacheRules> cacheRules) {
        this.cacheRules = cacheRules;
        return this;
    }

    public TemplateConfigs addCacheRulesItem(CacheRules cacheRulesItem) {
        if (this.cacheRules == null) {
            this.cacheRules = new ArrayList<>();
        }
        this.cacheRules.add(cacheRulesItem);
        return this;
    }

    public TemplateConfigs withCacheRules(Consumer<List<CacheRules>> cacheRulesSetter) {
        if (this.cacheRules == null) {
            this.cacheRules = new ArrayList<>();
        }
        cacheRulesSetter.accept(this.cacheRules);
        return this;
    }

    /**
     * **参数解释：** 设置源站资源在CDN节点的缓存时长 **约束限制：** 必须存在一条所有文件类型的规则
     * @return cacheRules
     */
    public List<CacheRules> getCacheRules() {
        return cacheRules;
    }

    public void setCacheRules(List<CacheRules> cacheRules) {
        this.cacheRules = cacheRules;
    }

    public TemplateConfigs withOriginFollow302Status(String originFollow302Status) {
        this.originFollow302Status = originFollow302Status;
        return this;
    }

    /**
     * **参数解释：** 开启回源跟随，当源站地址因业务需求做了301/302 重定向，CDN节点会先跳转到301/302对应地址获取资源，缓存后再返回给用户 **约束限制：** 不涉及 **取值范围：** - on: 开启 - off: 关闭  **默认取值：** 不涉及
     * @return originFollow302Status
     */
    public String getOriginFollow302Status() {
        return originFollow302Status;
    }

    public void setOriginFollow302Status(String originFollow302Status) {
        this.originFollow302Status = originFollow302Status;
    }

    public TemplateConfigs withCompress(Compress compress) {
        this.compress = compress;
        return this;
    }

    public TemplateConfigs withCompress(Consumer<Compress> compressSetter) {
        if (this.compress == null) {
            this.compress = new Compress();
            compressSetter.accept(this.compress);
        }

        return this;
    }

    /**
     * Get compress
     * @return compress
     */
    public Compress getCompress() {
        return compress;
    }

    public void setCompress(Compress compress) {
        this.compress = compress;
    }

    public TemplateConfigs withOriginRangeStatus(String originRangeStatus) {
        this.originRangeStatus = originRangeStatus;
        return this;
    }

    /**
     * **参数解释：** Range回源，开启后，源站在收到CDN节点回源请求时，根据HTTP请求头中的Range信息返回指定范围的数据给CDN节点 **约束限制：** 开启Range回源的前提是您的源站支持Range请求，即HTTP请求头中包含Range字段，否则可能导致回源失败 **取值范围：** - on: 开启 - off: 关闭  **默认取值：** 不涉及
     * @return originRangeStatus
     */
    public String getOriginRangeStatus() {
        return originRangeStatus;
    }

    public void setOriginRangeStatus(String originRangeStatus) {
        this.originRangeStatus = originRangeStatus;
    }

    public TemplateConfigs withIpFilter(IpFilter ipFilter) {
        this.ipFilter = ipFilter;
        return this;
    }

    public TemplateConfigs withIpFilter(Consumer<IpFilter> ipFilterSetter) {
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

    public TemplateConfigs withReferer(RefererConfig referer) {
        this.referer = referer;
        return this;
    }

    public TemplateConfigs withReferer(Consumer<RefererConfig> refererSetter) {
        if (this.referer == null) {
            this.referer = new RefererConfig();
            refererSetter.accept(this.referer);
        }

        return this;
    }

    /**
     * Get referer
     * @return referer
     */
    public RefererConfig getReferer() {
        return referer;
    }

    public void setReferer(RefererConfig referer) {
        this.referer = referer;
    }

    public TemplateConfigs withUserAgentFilter(UserAgentFilter userAgentFilter) {
        this.userAgentFilter = userAgentFilter;
        return this;
    }

    public TemplateConfigs withUserAgentFilter(Consumer<UserAgentFilter> userAgentFilterSetter) {
        if (this.userAgentFilter == null) {
            this.userAgentFilter = new UserAgentFilter();
            userAgentFilterSetter.accept(this.userAgentFilter);
        }

        return this;
    }

    /**
     * Get userAgentFilter
     * @return userAgentFilter
     */
    public UserAgentFilter getUserAgentFilter() {
        return userAgentFilter;
    }

    public void setUserAgentFilter(UserAgentFilter userAgentFilter) {
        this.userAgentFilter = userAgentFilter;
    }

    public TemplateConfigs withFlowLimitStrategy(List<FlowLimitStrategy> flowLimitStrategy) {
        this.flowLimitStrategy = flowLimitStrategy;
        return this;
    }

    public TemplateConfigs addFlowLimitStrategyItem(FlowLimitStrategy flowLimitStrategyItem) {
        if (this.flowLimitStrategy == null) {
            this.flowLimitStrategy = new ArrayList<>();
        }
        this.flowLimitStrategy.add(flowLimitStrategyItem);
        return this;
    }

    public TemplateConfigs withFlowLimitStrategy(Consumer<List<FlowLimitStrategy>> flowLimitStrategySetter) {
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

    public TemplateConfigs withOriginRequestHeader(List<OriginRequestHeader> originRequestHeader) {
        this.originRequestHeader = originRequestHeader;
        return this;
    }

    public TemplateConfigs addOriginRequestHeaderItem(OriginRequestHeader originRequestHeaderItem) {
        if (this.originRequestHeader == null) {
            this.originRequestHeader = new ArrayList<>();
        }
        this.originRequestHeader.add(originRequestHeaderItem);
        return this;
    }

    public TemplateConfigs withOriginRequestHeader(Consumer<List<OriginRequestHeader>> originRequestHeaderSetter) {
        if (this.originRequestHeader == null) {
            this.originRequestHeader = new ArrayList<>();
        }
        originRequestHeaderSetter.accept(this.originRequestHeader);
        return this;
    }

    /**
     * **参数解释：** 回源请求头，CDN节点回源时，在请求源站时添加指定的HTTP请求头信息 **约束限制：** - 调用接口修改回源请求头时，将覆盖原先已配置的回源请求头
     * @return originRequestHeader
     */
    public List<OriginRequestHeader> getOriginRequestHeader() {
        return originRequestHeader;
    }

    public void setOriginRequestHeader(List<OriginRequestHeader> originRequestHeader) {
        this.originRequestHeader = originRequestHeader;
    }

    public TemplateConfigs withHttps(HttpTemplateBody https) {
        this.https = https;
        return this;
    }

    public TemplateConfigs withHttps(Consumer<HttpTemplateBody> httpsSetter) {
        if (this.https == null) {
            this.https = new HttpTemplateBody();
            httpsSetter.accept(this.https);
        }

        return this;
    }

    /**
     * Get https
     * @return https
     */
    public HttpTemplateBody getHttps() {
        return https;
    }

    public void setHttps(HttpTemplateBody https) {
        this.https = https;
    }

    public TemplateConfigs withQuic(Quic quic) {
        this.quic = quic;
        return this;
    }

    public TemplateConfigs withQuic(Consumer<Quic> quicSetter) {
        if (this.quic == null) {
            this.quic = new Quic();
            quicSetter.accept(this.quic);
        }

        return this;
    }

    /**
     * Get quic
     * @return quic
     */
    public Quic getQuic() {
        return quic;
    }

    public void setQuic(Quic quic) {
        this.quic = quic;
    }

    public TemplateConfigs withForceRedirect(ForceRedirectConfig forceRedirect) {
        this.forceRedirect = forceRedirect;
        return this;
    }

    public TemplateConfigs withForceRedirect(Consumer<ForceRedirectConfig> forceRedirectSetter) {
        if (this.forceRedirect == null) {
            this.forceRedirect = new ForceRedirectConfig();
            forceRedirectSetter.accept(this.forceRedirect);
        }

        return this;
    }

    /**
     * Get forceRedirect
     * @return forceRedirect
     */
    public ForceRedirectConfig getForceRedirect() {
        return forceRedirect;
    }

    public void setForceRedirect(ForceRedirectConfig forceRedirect) {
        this.forceRedirect = forceRedirect;
    }

    public TemplateConfigs withHttpsTlsVersion(HttpsTlsVersion httpsTlsVersion) {
        this.httpsTlsVersion = httpsTlsVersion;
        return this;
    }

    public TemplateConfigs withHttpsTlsVersion(Consumer<HttpsTlsVersion> httpsTlsVersionSetter) {
        if (this.httpsTlsVersion == null) {
            this.httpsTlsVersion = new HttpsTlsVersion();
            httpsTlsVersionSetter.accept(this.httpsTlsVersion);
        }

        return this;
    }

    /**
     * Get httpsTlsVersion
     * @return httpsTlsVersion
     */
    public HttpsTlsVersion getHttpsTlsVersion() {
        return httpsTlsVersion;
    }

    public void setHttpsTlsVersion(HttpsTlsVersion httpsTlsVersion) {
        this.httpsTlsVersion = httpsTlsVersion;
    }

    public TemplateConfigs withAccessAreaFilter(List<AccessAreaFilter> accessAreaFilter) {
        this.accessAreaFilter = accessAreaFilter;
        return this;
    }

    public TemplateConfigs addAccessAreaFilterItem(AccessAreaFilter accessAreaFilterItem) {
        if (this.accessAreaFilter == null) {
            this.accessAreaFilter = new ArrayList<>();
        }
        this.accessAreaFilter.add(accessAreaFilterItem);
        return this;
    }

    public TemplateConfigs withAccessAreaFilter(Consumer<List<AccessAreaFilter>> accessAreaFilterSetter) {
        if (this.accessAreaFilter == null) {
            this.accessAreaFilter = new ArrayList<>();
        }
        accessAreaFilterSetter.accept(this.accessAreaFilter);
        return this;
    }

    /**
     * **参数解释：** 区域访问控制，通过配置访问控制规则限制客户端所在地区，实现只允许或只禁止特定地区的用户访问资源 **约束限制：** - 不涉及
     * @return accessAreaFilter
     */
    public List<AccessAreaFilter> getAccessAreaFilter() {
        return accessAreaFilter;
    }

    public void setAccessAreaFilter(List<AccessAreaFilter> accessAreaFilter) {
        this.accessAreaFilter = accessAreaFilter;
    }

    public TemplateConfigs withUrlAuth(UrlAuth urlAuth) {
        this.urlAuth = urlAuth;
        return this;
    }

    public TemplateConfigs withUrlAuth(Consumer<UrlAuth> urlAuthSetter) {
        if (this.urlAuth == null) {
            this.urlAuth = new UrlAuth();
            urlAuthSetter.accept(this.urlAuth);
        }

        return this;
    }

    /**
     * Get urlAuth
     * @return urlAuth
     */
    public UrlAuth getUrlAuth() {
        return urlAuth;
    }

    public void setUrlAuth(UrlAuth urlAuth) {
        this.urlAuth = urlAuth;
    }

    public TemplateConfigs withRules(List<RuleResponse> rules) {
        this.rules = rules;
        return this;
    }

    public TemplateConfigs addRulesItem(RuleResponse rulesItem) {
        if (this.rules == null) {
            this.rules = new ArrayList<>();
        }
        this.rules.add(rulesItem);
        return this;
    }

    public TemplateConfigs withRules(Consumer<List<RuleResponse>> rulesSetter) {
        if (this.rules == null) {
            this.rules = new ArrayList<>();
        }
        rulesSetter.accept(this.rules);
        return this;
    }

    /**
     * **参数解释：** 规则引擎，通过配置规则来对请求和响应进行自定义控制 **约束限制：** 不涉及
     * @return rules
     */
    public List<RuleResponse> getRules() {
        return rules;
    }

    public void setRules(List<RuleResponse> rules) {
        this.rules = rules;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TemplateConfigs that = (TemplateConfigs) obj;
        return Objects.equals(this.httpResponseHeader, that.httpResponseHeader)
            && Objects.equals(this.cacheRules, that.cacheRules)
            && Objects.equals(this.originFollow302Status, that.originFollow302Status)
            && Objects.equals(this.compress, that.compress)
            && Objects.equals(this.originRangeStatus, that.originRangeStatus)
            && Objects.equals(this.ipFilter, that.ipFilter) && Objects.equals(this.referer, that.referer)
            && Objects.equals(this.userAgentFilter, that.userAgentFilter)
            && Objects.equals(this.flowLimitStrategy, that.flowLimitStrategy)
            && Objects.equals(this.originRequestHeader, that.originRequestHeader)
            && Objects.equals(this.https, that.https) && Objects.equals(this.quic, that.quic)
            && Objects.equals(this.forceRedirect, that.forceRedirect)
            && Objects.equals(this.httpsTlsVersion, that.httpsTlsVersion)
            && Objects.equals(this.accessAreaFilter, that.accessAreaFilter)
            && Objects.equals(this.urlAuth, that.urlAuth) && Objects.equals(this.rules, that.rules);
    }

    @Override
    public int hashCode() {
        return Objects.hash(httpResponseHeader,
            cacheRules,
            originFollow302Status,
            compress,
            originRangeStatus,
            ipFilter,
            referer,
            userAgentFilter,
            flowLimitStrategy,
            originRequestHeader,
            https,
            quic,
            forceRedirect,
            httpsTlsVersion,
            accessAreaFilter,
            urlAuth,
            rules);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class TemplateConfigs {\n");
        sb.append("    httpResponseHeader: ").append(toIndentedString(httpResponseHeader)).append("\n");
        sb.append("    cacheRules: ").append(toIndentedString(cacheRules)).append("\n");
        sb.append("    originFollow302Status: ").append(toIndentedString(originFollow302Status)).append("\n");
        sb.append("    compress: ").append(toIndentedString(compress)).append("\n");
        sb.append("    originRangeStatus: ").append(toIndentedString(originRangeStatus)).append("\n");
        sb.append("    ipFilter: ").append(toIndentedString(ipFilter)).append("\n");
        sb.append("    referer: ").append(toIndentedString(referer)).append("\n");
        sb.append("    userAgentFilter: ").append(toIndentedString(userAgentFilter)).append("\n");
        sb.append("    flowLimitStrategy: ").append(toIndentedString(flowLimitStrategy)).append("\n");
        sb.append("    originRequestHeader: ").append(toIndentedString(originRequestHeader)).append("\n");
        sb.append("    https: ").append(toIndentedString(https)).append("\n");
        sb.append("    quic: ").append(toIndentedString(quic)).append("\n");
        sb.append("    forceRedirect: ").append(toIndentedString(forceRedirect)).append("\n");
        sb.append("    httpsTlsVersion: ").append(toIndentedString(httpsTlsVersion)).append("\n");
        sb.append("    accessAreaFilter: ").append(toIndentedString(accessAreaFilter)).append("\n");
        sb.append("    urlAuth: ").append(toIndentedString(urlAuth)).append("\n");
        sb.append("    rules: ").append(toIndentedString(rules)).append("\n");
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
