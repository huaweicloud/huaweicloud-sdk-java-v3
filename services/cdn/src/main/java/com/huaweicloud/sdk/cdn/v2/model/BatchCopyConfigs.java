package com.huaweicloud.sdk.cdn.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释：** 需要复制的原域名配置 **约束限制：** 不涉及
 */
public class BatchCopyConfigs {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "target_domain")

    private String targetDomain;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "source_domain")

    private String sourceDomain;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "config_list")

    private List<String> configList = null;

    public BatchCopyConfigs withTargetDomain(String targetDomain) {
        this.targetDomain = targetDomain;
        return this;
    }

    /**
     * **参数解释：** 目标域名，即需要复制配置的域名，支持配置多个域名 **约束限制：** - 多个域名以“,”分隔 - 最多配置10个域名 - 域名状态为已开启、已停用、审核未通过且未被封禁和未被锁定时，才可以使用复制配置功能  **取值范围：** 不涉及 **默认取值：** 不涉及
     * @return targetDomain
     */
    public String getTargetDomain() {
        return targetDomain;
    }

    public void setTargetDomain(String targetDomain) {
        this.targetDomain = targetDomain;
    }

    public BatchCopyConfigs withSourceDomain(String sourceDomain) {
        this.sourceDomain = sourceDomain;
        return this;
    }

    /**
     * **参数解释：** 原域名，将该域名的配置复制给目标域名 **约束限制：** 域名状态为已开启、已停用、审核未通过且未被封禁时，才可以使用复制配置功能 **取值范围：** 不涉及 **默认取值：** 不涉及
     * @return sourceDomain
     */
    public String getSourceDomain() {
        return sourceDomain;
    }

    public void setSourceDomain(String sourceDomain) {
        this.sourceDomain = sourceDomain;
    }

    public BatchCopyConfigs withConfigList(List<String> configList) {
        this.configList = configList;
        return this;
    }

    public BatchCopyConfigs addConfigListItem(String configListItem) {
        if (this.configList == null) {
            this.configList = new ArrayList<>();
        }
        this.configList.add(configListItem);
        return this;
    }

    public BatchCopyConfigs withConfigList(Consumer<List<String>> configListSetter) {
        if (this.configList == null) {
            this.configList = new ArrayList<>();
        }
        configListSetter.accept(this.configList);
        return this;
    }

    /**
     * **参数解释：** 需要复制的域名配置项 **约束限制：** 多个配置项以“,”分隔 **取值范围：** - origin_request_header: 回源请求头 - http_response_header: HTTP header配置 - url_auth: URL鉴权配置 - user_agent_black_and_white_list: User-Agent黑白名单 - ipv6_accelerate: IPv6开关 - range_status: Range回源 - cache_rules: 缓存规则 - follow_302_status: 回源跟随 - sources: 源站配置 - compress: 智能压缩 - referer: 防盗链 - ip_black_and_white_list: IP黑白名单 - browser_cacheRules: 浏览器缓存过期时间 - cache_valid_error_code: 状态码缓存时间 - access_area_filter: 区域访问控制 - http2_status: HTTP/2 - ocsp_stapling_status: OCSP Stapling - force_redirect: 强制跳转 - https_tls_version: TLS版本与加密套件配置 - rules: 规则引擎 - error_code_redirect_rules: 自定义错误页面配置  **默认取值：** 不涉及
     * @return configList
     */
    public List<String> getConfigList() {
        return configList;
    }

    public void setConfigList(List<String> configList) {
        this.configList = configList;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BatchCopyConfigs that = (BatchCopyConfigs) obj;
        return Objects.equals(this.targetDomain, that.targetDomain)
            && Objects.equals(this.sourceDomain, that.sourceDomain) && Objects.equals(this.configList, that.configList);
    }

    @Override
    public int hashCode() {
        return Objects.hash(targetDomain, sourceDomain, configList);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class BatchCopyConfigs {\n");
        sb.append("    targetDomain: ").append(toIndentedString(targetDomain)).append("\n");
        sb.append("    sourceDomain: ").append(toIndentedString(sourceDomain)).append("\n");
        sb.append("    configList: ").append(toIndentedString(configList)).append("\n");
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
