package com.huaweicloud.sdk.aad.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Request Object
 */
public class AddFrequencyControlRuleRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "domain_name")

    private String domainName;

    /**
     * 实例类型。 - 0：大陆。 - 1：海外。
     */
    public static final class OverseasTypeEnum {

        /**
         * Enum NUMBER_0 for value: 0
         */
        public static final OverseasTypeEnum NUMBER_0 = new OverseasTypeEnum(0);

        /**
         * Enum NUMBER_1 for value: 1
         */
        public static final OverseasTypeEnum NUMBER_1 = new OverseasTypeEnum(1);

        private static final Map<Integer, OverseasTypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<Integer, OverseasTypeEnum> createStaticFields() {
            Map<Integer, OverseasTypeEnum> map = new HashMap<>();
            map.put(0, NUMBER_0);
            map.put(1, NUMBER_1);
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

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "body")

    private AddFrequencyControlRuleRequestBody body;

    public AddFrequencyControlRuleRequest withDomainName(String domainName) {
        this.domainName = domainName;
        return this;
    }

    /**
     * 域名。
     * @return domainName
     */
    public String getDomainName() {
        return domainName;
    }

    public void setDomainName(String domainName) {
        this.domainName = domainName;
    }

    public AddFrequencyControlRuleRequest withOverseasType(OverseasTypeEnum overseasType) {
        this.overseasType = overseasType;
        return this;
    }

    /**
     * 实例类型。 - 0：大陆。 - 1：海外。
     * @return overseasType
     */
    public OverseasTypeEnum getOverseasType() {
        return overseasType;
    }

    public void setOverseasType(OverseasTypeEnum overseasType) {
        this.overseasType = overseasType;
    }

    public AddFrequencyControlRuleRequest withBody(AddFrequencyControlRuleRequestBody body) {
        this.body = body;
        return this;
    }

    public AddFrequencyControlRuleRequest withBody(Consumer<AddFrequencyControlRuleRequestBody> bodySetter) {
        if (this.body == null) {
            this.body = new AddFrequencyControlRuleRequestBody();
            bodySetter.accept(this.body);
        }

        return this;
    }

    /**
     * Get body
     * @return body
     */
    public AddFrequencyControlRuleRequestBody getBody() {
        return body;
    }

    public void setBody(AddFrequencyControlRuleRequestBody body) {
        this.body = body;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AddFrequencyControlRuleRequest that = (AddFrequencyControlRuleRequest) obj;
        return Objects.equals(this.domainName, that.domainName) && Objects.equals(this.overseasType, that.overseasType)
            && Objects.equals(this.body, that.body);
    }

    @Override
    public int hashCode() {
        return Objects.hash(domainName, overseasType, body);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class AddFrequencyControlRuleRequest {\n");
        sb.append("    domainName: ").append(toIndentedString(domainName)).append("\n");
        sb.append("    overseasType: ").append(toIndentedString(overseasType)).append("\n");
        sb.append("    body: ").append(toIndentedString(body)).append("\n");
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
