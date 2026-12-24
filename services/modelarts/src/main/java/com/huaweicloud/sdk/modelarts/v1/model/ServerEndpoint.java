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
 * 通过SSH远程接入Lite Server实例时需要的相关配置。
 */
public class ServerEndpoint {

    /**
     * **参数解释**：访问Lite Server的途径。 **取值范围**：枚举类型，取值如下： - SSH：可以通过SSH协议远程连接Lite Server。
     */
    public static final class ServiceEnum {

        /**
         * Enum SSH for value: "SSH"
         */
        public static final ServiceEnum SSH = new ServiceEnum("SSH");

        private static final Map<String, ServiceEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, ServiceEnum> createStaticFields() {
            Map<String, ServiceEnum> map = new HashMap<>();
            map.put("SSH", SSH);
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
    @JsonProperty(value = "key_pair_names")

    private List<String> keyPairNames = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "extensions")

    private Map<String, String> extensions = null;

    public ServerEndpoint withService(ServiceEnum service) {
        this.service = service;
        return this;
    }

    /**
     * **参数解释**：访问Lite Server的途径。 **取值范围**：枚举类型，取值如下： - SSH：可以通过SSH协议远程连接Lite Server。
     * @return service
     */
    public ServiceEnum getService() {
        return service;
    }

    public void setService(ServiceEnum service) {
        this.service = service;
    }

    public ServerEndpoint withUri(String uri) {
        this.uri = uri;
        return this;
    }

    /**
     * **参数解释**：实例的访问URI，格式为私有IP地址。 **取值范围**：不涉及。
     * @return uri
     */
    public String getUri() {
        return uri;
    }

    public void setUri(String uri) {
        this.uri = uri;
    }

    public ServerEndpoint withKeyPairNames(List<String> keyPairNames) {
        this.keyPairNames = keyPairNames;
        return this;
    }

    public ServerEndpoint addKeyPairNamesItem(String keyPairNamesItem) {
        if (this.keyPairNames == null) {
            this.keyPairNames = new ArrayList<>();
        }
        this.keyPairNames.add(keyPairNamesItem);
        return this;
    }

    public ServerEndpoint withKeyPairNames(Consumer<List<String>> keyPairNamesSetter) {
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

    public ServerEndpoint withExtensions(Map<String, String> extensions) {
        this.extensions = extensions;
        return this;
    }

    public ServerEndpoint putExtensionsItem(String key, String extensionsItem) {
        if (this.extensions == null) {
            this.extensions = new HashMap<>();
        }
        this.extensions.put(key, extensionsItem);
        return this;
    }

    public ServerEndpoint withExtensions(Consumer<Map<String, String>> extensionsSetter) {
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

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ServerEndpoint that = (ServerEndpoint) obj;
        return Objects.equals(this.service, that.service) && Objects.equals(this.uri, that.uri)
            && Objects.equals(this.keyPairNames, that.keyPairNames) && Objects.equals(this.extensions, that.extensions);
    }

    @Override
    public int hashCode() {
        return Objects.hash(service, uri, keyPairNames, extensions);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ServerEndpoint {\n");
        sb.append("    service: ").append(toIndentedString(service)).append("\n");
        sb.append("    uri: ").append(toIndentedString(uri)).append("\n");
        sb.append("    keyPairNames: ").append(toIndentedString(keyPairNames)).append("\n");
        sb.append("    extensions: ").append(toIndentedString(extensions)).append("\n");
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
