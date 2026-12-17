package com.huaweicloud.sdk.aad.v2.model;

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
public class ListFrequencyControlRuleRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "domain_name")

    private String domainName;

    /**
     * 防护区域，默认0。 - 0：大陆。 - 1：海外。
     */
    public static final class OverseasTypeEnum {

        /**
         * Enum NUMBER_1 for value: 1
         */
        public static final OverseasTypeEnum NUMBER_1 = new OverseasTypeEnum(1);

        /**
         * Enum NUMBER_0 for value: 0
         */
        public static final OverseasTypeEnum NUMBER_0 = new OverseasTypeEnum(0);

        private static final Map<Integer, OverseasTypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<Integer, OverseasTypeEnum> createStaticFields() {
            Map<Integer, OverseasTypeEnum> map = new HashMap<>();
            map.put(1, NUMBER_1);
            map.put(0, NUMBER_0);
            return Collections.unmodifiableMap(map);
        }

        private Integer value;

        OverseasTypeEnum(Integer value) {
            this.value = value;
        }

        @JsonValue
        public Integer getValue() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        @JsonCreator
        public static OverseasTypeEnum fromValue(Integer value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new OverseasTypeEnum(value));
        }

        public static OverseasTypeEnum valueOf(Integer value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof OverseasTypeEnum) {
                return this.value.equals(((OverseasTypeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "overseas_type")

    private OverseasTypeEnum overseasType;

    public ListFrequencyControlRuleRequest withDomainName(String domainName) {
        this.domainName = domainName;
        return this;
    }

    /**
     * 域名
     * @return domainName
     */
    public String getDomainName() {
        return domainName;
    }

    public void setDomainName(String domainName) {
        this.domainName = domainName;
    }

    public ListFrequencyControlRuleRequest withOverseasType(OverseasTypeEnum overseasType) {
        this.overseasType = overseasType;
        return this;
    }

    /**
     * 防护区域，默认0。 - 0：大陆。 - 1：海外。
     * minimum: 1
     * maximum: 1
     * @return overseasType
     */
    public OverseasTypeEnum getOverseasType() {
        return overseasType;
    }

    public void setOverseasType(OverseasTypeEnum overseasType) {
        this.overseasType = overseasType;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListFrequencyControlRuleRequest that = (ListFrequencyControlRuleRequest) obj;
        return Objects.equals(this.domainName, that.domainName) && Objects.equals(this.overseasType, that.overseasType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(domainName, overseasType);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListFrequencyControlRuleRequest {\n");
        sb.append("    domainName: ").append(toIndentedString(domainName)).append("\n");
        sb.append("    overseasType: ").append(toIndentedString(overseasType)).append("\n");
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
