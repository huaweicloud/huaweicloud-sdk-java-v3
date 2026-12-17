package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Jupyter、Code-Server、本地IDE（如VS Code）或通过SSH远程接入Notebook实例时需要的相关配置。
 */
public class EndpointsRes {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "dev_service")

    private String devService;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "key_pair_names")

    private List<String> keyPairNames = null;

    /**
     * **参数解释**：访问Notebook的途径。 **取值范围**：枚举类型，取值如下： - SSH：可以通过SSH协议远程连接Notebook。 - NOTEBOOK：可以通过Jupyter方式接入Notebook。（创建接口不返回） - CODE_SERVER：可以通过Code-Server方式接入Notebook。（创建接口不返回）
     */
    public static final class ServiceEnum {

        /**
         * Enum NOTEBOOK for value: "NOTEBOOK"
         */
        public static final ServiceEnum NOTEBOOK = new ServiceEnum("NOTEBOOK");

        /**
         * Enum SSH for value: "SSH"
         */
        public static final ServiceEnum SSH = new ServiceEnum("SSH");

        /**
         * Enum CODE_SERVER for value: "CODE_SERVER"
         */
        public static final ServiceEnum CODE_SERVER = new ServiceEnum("CODE_SERVER");

        private static final Map<String, ServiceEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, ServiceEnum> createStaticFields() {
            Map<String, ServiceEnum> map = new HashMap<>();
            map.put("NOTEBOOK", NOTEBOOK);
            map.put("SSH", SSH);
            map.put("CODE_SERVER", CODE_SERVER);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        ServiceEnum(String value) {
            this.value = value;
        }

        @JsonValue
        public String getValue() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        @JsonCreator
        public static ServiceEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new ServiceEnum(value));
        }

        public static ServiceEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof ServiceEnum) {
                return this.value.equals(((ServiceEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "service")

    private ServiceEnum service;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "uri")

    private String uri;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "version")

    private String version;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "extensions")

    private Map<String, String> extensions = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "allowed_access_ips")

    private List<String> allowedAccessIps = null;

    public EndpointsRes withDevService(String devService) {
        this.devService = devService;
        return this;
    }

    /**
     * **参数解释**：访问Notebook的途径。 **取值范围**：枚举类型，取值如下： - NOTEBOOK：可以通过https协议访问Notebook。 - SSH：可以通过SSH协议远程连接Notebook。
     * @return devService
     */
    public String getDevService() {
        return devService;
    }

    public void setDevService(String devService) {
        this.devService = devService;
    }

    public EndpointsRes withKeyPairNames(List<String> keyPairNames) {
        this.keyPairNames = keyPairNames;
        return this;
    }

    public EndpointsRes addKeyPairNamesItem(String keyPairNamesItem) {
        if (this.keyPairNames == null) {
            this.keyPairNames = new ArrayList<>();
        }
        this.keyPairNames.add(keyPairNamesItem);
        return this;
    }

    public EndpointsRes withKeyPairNames(Consumer<List<String>> keyPairNamesSetter) {
        if (this.keyPairNames == null) {
            this.keyPairNames = new ArrayList<>();
        }
        keyPairNamesSetter.accept(this.keyPairNames);
        return this;
    }

    /**
     * **参数解释**：SSH密钥对名称列表，允许设置多个密钥对实现同时对SSH实例的访问。 **取值范围**：不涉及。
     * @return keyPairNames
     */
    public List<String> getKeyPairNames() {
        return keyPairNames;
    }

    public void setKeyPairNames(List<String> keyPairNames) {
        this.keyPairNames = keyPairNames;
    }

    public EndpointsRes withService(ServiceEnum service) {
        this.service = service;
        return this;
    }

    /**
     * **参数解释**：访问Notebook的途径。 **取值范围**：枚举类型，取值如下： - SSH：可以通过SSH协议远程连接Notebook。 - NOTEBOOK：可以通过Jupyter方式接入Notebook。（创建接口不返回） - CODE_SERVER：可以通过Code-Server方式接入Notebook。（创建接口不返回）
     * @return service
     */
    public ServiceEnum getService() {
        return service;
    }

    public void setService(ServiceEnum service) {
        this.service = service;
    }

    public EndpointsRes withUri(String uri) {
        this.uri = uri;
        return this;
    }

    /**
     * **参数解释**：实例私有IP地址。 **取值范围**：不涉及。
     * @return uri
     */
    public String getUri() {
        return uri;
    }

    public void setUri(String uri) {
        this.uri = uri;
    }

    public EndpointsRes withVersion(String version) {
        this.version = version;
        return this;
    }

    /**
     * **参数解释**：返回Jupyter或Code-Server使用的版本号 **取值范围**：不涉及。
     * @return version
     */
    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public EndpointsRes withExtensions(Map<String, String> extensions) {
        this.extensions = extensions;
        return this;
    }

    public EndpointsRes putExtensionsItem(String key, String extensionsItem) {
        if (this.extensions == null) {
            this.extensions = new HashMap<>();
        }
        this.extensions.put(key, extensionsItem);
        return this;
    }

    public EndpointsRes withExtensions(Consumer<Map<String, String>> extensionsSetter) {
        if (this.extensions == null) {
            this.extensions = new HashMap<>();
        }
        extensionsSetter.accept(this.extensions);
        return this;
    }

    /**
     * **参数解释**：通过应用专属URL直接打开应用进入远程开发模式 **取值范围**：不涉及。
     * @return extensions
     */
    public Map<String, String> getExtensions() {
        return extensions;
    }

    public void setExtensions(Map<String, String> extensions) {
        this.extensions = extensions;
    }

    public EndpointsRes withAllowedAccessIps(List<String> allowedAccessIps) {
        this.allowedAccessIps = allowedAccessIps;
        return this;
    }

    public EndpointsRes addAllowedAccessIpsItem(String allowedAccessIpsItem) {
        if (this.allowedAccessIps == null) {
            this.allowedAccessIps = new ArrayList<>();
        }
        this.allowedAccessIps.add(allowedAccessIpsItem);
        return this;
    }

    public EndpointsRes withAllowedAccessIps(Consumer<List<String>> allowedAccessIpsSetter) {
        if (this.allowedAccessIps == null) {
            this.allowedAccessIps = new ArrayList<>();
        }
        allowedAccessIpsSetter.accept(this.allowedAccessIps);
        return this;
    }

    /**
     * **参数解释**：允许通过SSH协议访问Notebook的公网IP地址白名单列表，默认都可以访问。当配置指定IP后，则仅允许IP所在的客户端实现对Notebook的访问。 **取值范围**：不涉及。
     * @return allowedAccessIps
     */
    public List<String> getAllowedAccessIps() {
        return allowedAccessIps;
    }

    public void setAllowedAccessIps(List<String> allowedAccessIps) {
        this.allowedAccessIps = allowedAccessIps;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        EndpointsRes that = (EndpointsRes) obj;
        return Objects.equals(this.devService, that.devService) && Objects.equals(this.keyPairNames, that.keyPairNames)
            && Objects.equals(this.service, that.service) && Objects.equals(this.uri, that.uri)
            && Objects.equals(this.version, that.version) && Objects.equals(this.extensions, that.extensions)
            && Objects.equals(this.allowedAccessIps, that.allowedAccessIps);
    }

    @Override
    public int hashCode() {
        return Objects.hash(devService, keyPairNames, service, uri, version, extensions, allowedAccessIps);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class EndpointsRes {\n");
        sb.append("    devService: ").append(toIndentedString(devService)).append("\n");
        sb.append("    keyPairNames: ").append(toIndentedString(keyPairNames)).append("\n");
        sb.append("    service: ").append(toIndentedString(service)).append("\n");
        sb.append("    uri: ").append(toIndentedString(uri)).append("\n");
        sb.append("    version: ").append(toIndentedString(version)).append("\n");
        sb.append("    extensions: ").append(toIndentedString(extensions)).append("\n");
        sb.append("    allowedAccessIps: ").append(toIndentedString(allowedAccessIps)).append("\n");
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
