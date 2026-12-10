package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import com.huaweicloud.sdk.core.SdkResponse;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Response Object
 */
public class ListCoreToolSupportedFeaturesResponse extends SdkResponse {

    /**
     * **参数解释：** 支持的特性内容 **取值范围：** - ts_language 支持typescript语言 - sse_rsp  支持sse流式
     */
    public static final class SupportedFeaturesEnum {

        /**
         * Enum TS_LANGUAGE for value: "ts_language"
         */
        public static final SupportedFeaturesEnum TS_LANGUAGE = new SupportedFeaturesEnum("ts_language");

        /**
         * Enum SSE_RSP for value: "sse_rsp"
         */
        public static final SupportedFeaturesEnum SSE_RSP = new SupportedFeaturesEnum("sse_rsp");

        private static final Map<String, SupportedFeaturesEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, SupportedFeaturesEnum> createStaticFields() {
            Map<String, SupportedFeaturesEnum> map = new HashMap<>();
            map.put("ts_language", TS_LANGUAGE);
            map.put("sse_rsp", SSE_RSP);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        SupportedFeaturesEnum(String value) {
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
        public static SupportedFeaturesEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new SupportedFeaturesEnum(value));
        }

        public static SupportedFeaturesEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof SupportedFeaturesEnum) {
                return this.value.equals(((SupportedFeaturesEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "supported_features")

    private List<SupportedFeaturesEnum> supportedFeatures = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "size")

    private Integer size;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "total")

    private Integer total;

    public ListCoreToolSupportedFeaturesResponse withSupportedFeatures(List<SupportedFeaturesEnum> supportedFeatures) {
        this.supportedFeatures = supportedFeatures;
        return this;
    }

    public ListCoreToolSupportedFeaturesResponse addSupportedFeaturesItem(SupportedFeaturesEnum supportedFeaturesItem) {
        if (this.supportedFeatures == null) {
            this.supportedFeatures = new ArrayList<>();
        }
        this.supportedFeatures.add(supportedFeaturesItem);
        return this;
    }

    public ListCoreToolSupportedFeaturesResponse withSupportedFeatures(
        Consumer<List<SupportedFeaturesEnum>> supportedFeaturesSetter) {
        if (this.supportedFeatures == null) {
            this.supportedFeatures = new ArrayList<>();
        }
        supportedFeaturesSetter.accept(this.supportedFeatures);
        return this;
    }

    /**
     * **参数解释：** 工具支持的特性列表。 **取值范围：** 数组长度为1-1000个。
     * @return supportedFeatures
     */
    public List<SupportedFeaturesEnum> getSupportedFeatures() {
        return supportedFeatures;
    }

    public void setSupportedFeatures(List<SupportedFeaturesEnum> supportedFeatures) {
        this.supportedFeatures = supportedFeatures;
    }

    public ListCoreToolSupportedFeaturesResponse withSize(Integer size) {
        this.size = size;
        return this;
    }

    /**
     * **参数解释：** 当前页返回的特性数量。 **取值范围：** 取值为 0-1000个。
     * minimum: 0
     * maximum: 1000
     * @return size
     */
    public Integer getSize() {
        return size;
    }

    public void setSize(Integer size) {
        this.size = size;
    }

    public ListCoreToolSupportedFeaturesResponse withTotal(Integer total) {
        this.total = total;
        return this;
    }

    /**
     * **参数解释：** 特性总数。 **取值范围：** 取值为 0-1000000个。
     * minimum: 0
     * maximum: 1000000
     * @return total
     */
    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListCoreToolSupportedFeaturesResponse that = (ListCoreToolSupportedFeaturesResponse) obj;
        return Objects.equals(this.supportedFeatures, that.supportedFeatures) && Objects.equals(this.size, that.size)
            && Objects.equals(this.total, that.total);
    }

    @Override
    public int hashCode() {
        return Objects.hash(supportedFeatures, size, total);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListCoreToolSupportedFeaturesResponse {\n");
        sb.append("    supportedFeatures: ").append(toIndentedString(supportedFeatures)).append("\n");
        sb.append("    size: ").append(toIndentedString(size)).append("\n");
        sb.append("    total: ").append(toIndentedString(total)).append("\n");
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
