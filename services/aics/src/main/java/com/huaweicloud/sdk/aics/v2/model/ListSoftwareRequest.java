package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Request Object
 */
public class ListSoftwareRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "limit")

    private Integer limit;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "marker")

    private String marker;

    /**
     * **参数解释**: 按软件类型规格筛选软件。 **约束限制**: 不涉及。 **取值范围**:  - ASCEND_HDK：昇腾HDK。  **默认取值**: 不涉及。 
     */
    public static final class SoftwareTypeEnum {

        /**
         * Enum ASCEND_HDK for value: "ASCEND_HDK"
         */
        public static final SoftwareTypeEnum ASCEND_HDK = new SoftwareTypeEnum("ASCEND_HDK");

        private static final Map<String, SoftwareTypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, SoftwareTypeEnum> createStaticFields() {
            Map<String, SoftwareTypeEnum> map = new HashMap<>();
            map.put("ASCEND_HDK", ASCEND_HDK);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        SoftwareTypeEnum(String value) {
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
        public static SoftwareTypeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new SoftwareTypeEnum(value));
        }

        public static SoftwareTypeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof SoftwareTypeEnum) {
                return this.value.equals(((SoftwareTypeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "software_type")

    private SoftwareTypeEnum softwareType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "family")

    private String family;

    /**
     * **参数解释**: 软件状态。 **约束限制**: 不涉及。 **取值范围**:  - ACTIVE：可用。 - INACTIVE：不可用。  **默认取值**: 不涉及。 
     */
    public static final class StatusEnum {

        /**
         * Enum ACTIVE for value: "ACTIVE"
         */
        public static final StatusEnum ACTIVE = new StatusEnum("ACTIVE");

        /**
         * Enum INACTIVE for value: "INACTIVE"
         */
        public static final StatusEnum INACTIVE = new StatusEnum("INACTIVE");

        private static final Map<String, StatusEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, StatusEnum> createStaticFields() {
            Map<String, StatusEnum> map = new HashMap<>();
            map.put("ACTIVE", ACTIVE);
            map.put("INACTIVE", INACTIVE);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        StatusEnum(String value) {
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
        public static StatusEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new StatusEnum(value));
        }

        public static StatusEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof StatusEnum) {
                return this.value.equals(((StatusEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "status")

    private StatusEnum status;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "version")

    private String version;

    public ListSoftwareRequest withLimit(Integer limit) {
        this.limit = limit;
        return this;
    }

    /**
     * **参数解释**: 分页查询单页记录数量。 **约束限制**: 不涉及。 **取值范围**: 1~100。 **默认取值**: 20。 
     * minimum: 1
     * maximum: 100
     * @return limit
     */
    public Integer getLimit() {
        return limit;
    }

    public void setLimit(Integer limit) {
        this.limit = limit;
    }

    public ListSoftwareRequest withMarker(String marker) {
        this.marker = marker;
        return this;
    }

    /**
     * **参数解释**: 分页标记，本次请求获取该标记后的资源，base64编码。 **约束限制**: 不涉及。 **取值范围**: 不涉及。 **默认取值**: 不涉及。 
     * @return marker
     */
    public String getMarker() {
        return marker;
    }

    public void setMarker(String marker) {
        this.marker = marker;
    }

    public ListSoftwareRequest withSoftwareType(SoftwareTypeEnum softwareType) {
        this.softwareType = softwareType;
        return this;
    }

    /**
     * **参数解释**: 按软件类型规格筛选软件。 **约束限制**: 不涉及。 **取值范围**:  - ASCEND_HDK：昇腾HDK。  **默认取值**: 不涉及。 
     * @return softwareType
     */
    public SoftwareTypeEnum getSoftwareType() {
        return softwareType;
    }

    public void setSoftwareType(SoftwareTypeEnum softwareType) {
        this.softwareType = softwareType;
    }

    public ListSoftwareRequest withFamily(String family) {
        this.family = family;
        return this;
    }

    /**
     * **参数解释**: 规格族名称，用于按规格族过滤查询结果。 **约束限制**: 不涉及。 **取值范围**: 长度1-64，只能由英文字母、数字及\"_\"、\"-\"、\".\"组成。 **默认取值**: 不涉及。 
     * @return family
     */
    public String getFamily() {
        return family;
    }

    public void setFamily(String family) {
        this.family = family;
    }

    public ListSoftwareRequest withStatus(StatusEnum status) {
        this.status = status;
        return this;
    }

    /**
     * **参数解释**: 软件状态。 **约束限制**: 不涉及。 **取值范围**:  - ACTIVE：可用。 - INACTIVE：不可用。  **默认取值**: 不涉及。 
     * @return status
     */
    public StatusEnum getStatus() {
        return status;
    }

    public void setStatus(StatusEnum status) {
        this.status = status;
    }

    public ListSoftwareRequest withVersion(String version) {
        this.version = version;
        return this;
    }

    /**
     * **参数解释**: 按软件版本号过滤。 **约束限制**: 不涉及。 **取值范围**: 长度1-64，只能由英文字母、数字及\"_\"、\"-\"、\".\"组成。 **默认取值**: 不涉及。 
     * @return version
     */
    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListSoftwareRequest that = (ListSoftwareRequest) obj;
        return Objects.equals(this.limit, that.limit) && Objects.equals(this.marker, that.marker)
            && Objects.equals(this.softwareType, that.softwareType) && Objects.equals(this.family, that.family)
            && Objects.equals(this.status, that.status) && Objects.equals(this.version, that.version);
    }

    @Override
    public int hashCode() {
        return Objects.hash(limit, marker, softwareType, family, status, version);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListSoftwareRequest {\n");
        sb.append("    limit: ").append(toIndentedString(limit)).append("\n");
        sb.append("    marker: ").append(toIndentedString(marker)).append("\n");
        sb.append("    softwareType: ").append(toIndentedString(softwareType)).append("\n");
        sb.append("    family: ").append(toIndentedString(family)).append("\n");
        sb.append("    status: ").append(toIndentedString(status)).append("\n");
        sb.append("    version: ").append(toIndentedString(version)).append("\n");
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
