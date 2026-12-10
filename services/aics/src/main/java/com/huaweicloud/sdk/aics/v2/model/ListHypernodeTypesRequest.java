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
public class ListHypernodeTypesRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "family")

    private String family;

    /**
     * **参数解释**: 规格售卖状态，用于按状态过滤查询结果。 **约束限制**: 不涉及。 **取值范围**:  - obt: 公测，规格处于公测阶段。 - normal: 正常，规格对所有用户开放购买。 - sellout: 售罄，规格资源已售完，暂不可购买。 - abandon: 废弃，规格已废弃，不可购买。  **默认取值**: 不涉及。 
     */
    public static final class StatusEnum {

        /**
         * Enum OBT for value: "obt"
         */
        public static final StatusEnum OBT = new StatusEnum("obt");

        /**
         * Enum NORMAL for value: "normal"
         */
        public static final StatusEnum NORMAL = new StatusEnum("normal");

        /**
         * Enum SELLOUT for value: "sellout"
         */
        public static final StatusEnum SELLOUT = new StatusEnum("sellout");

        /**
         * Enum ABANDON for value: "abandon"
         */
        public static final StatusEnum ABANDON = new StatusEnum("abandon");

        private static final Map<String, StatusEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, StatusEnum> createStaticFields() {
            Map<String, StatusEnum> map = new HashMap<>();
            map.put("obt", OBT);
            map.put("normal", NORMAL);
            map.put("sellout", SELLOUT);
            map.put("abandon", ABANDON);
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

    /**
     * **参数解释**: CPU架构，按指定架构过滤资源。 **约束限制**: 不涉及。 **取值范围**: cpu架构类型枚举值：ARM。 **默认取值**: 不涉及。 
     */
    public static final class ArchEnum {

        /**
         * Enum ARM for value: "ARM"
         */
        public static final ArchEnum ARM = new ArchEnum("ARM");

        private static final Map<String, ArchEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, ArchEnum> createStaticFields() {
            Map<String, ArchEnum> map = new HashMap<>();
            map.put("ARM", ARM);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        ArchEnum(String value) {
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
        public static ArchEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new ArchEnum(value));
        }

        public static ArchEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof ArchEnum) {
                return this.value.equals(((ArchEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "arch")

    private ArchEnum arch;

    /**
     * **参数解释**: 规格代次，按指定代次过滤资源。 **约束限制**: 不涉及。 **取值范围**: 规格（芯片）代次枚举值：A5（Ascend5）。 **默认取值**: 不涉及。 
     */
    public static final class GenerationEnum {

        /**
         * Enum A5 for value: "A5"
         */
        public static final GenerationEnum A5 = new GenerationEnum("A5");

        private static final Map<String, GenerationEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, GenerationEnum> createStaticFields() {
            Map<String, GenerationEnum> map = new HashMap<>();
            map.put("A5", A5);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        GenerationEnum(String value) {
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
        public static GenerationEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new GenerationEnum(value));
        }

        public static GenerationEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof GenerationEnum) {
                return this.value.equals(((GenerationEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "generation")

    private GenerationEnum generation;

    /**
     * **参数解释**: 超节点规格形态，用于按规格形态过滤查询结果，区分PC16和A5-1D-POD。 **约束限制**: 不涉及。 **取值范围**:  - superpod: A5-1D-POD形态 - basepod: PC16形态  **默认取值**: 不涉及。 
     */
    public static final class HypernodeFormEnum {

        /**
         * Enum SUPERPOD for value: "superpod"
         */
        public static final HypernodeFormEnum SUPERPOD = new HypernodeFormEnum("superpod");

        /**
         * Enum BASEPOD for value: "basepod"
         */
        public static final HypernodeFormEnum BASEPOD = new HypernodeFormEnum("basepod");

        private static final Map<String, HypernodeFormEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, HypernodeFormEnum> createStaticFields() {
            Map<String, HypernodeFormEnum> map = new HashMap<>();
            map.put("superpod", SUPERPOD);
            map.put("basepod", BASEPOD);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        HypernodeFormEnum(String value) {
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
        public static HypernodeFormEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new HypernodeFormEnum(value));
        }

        public static HypernodeFormEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof HypernodeFormEnum) {
                return this.value.equals(((HypernodeFormEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "hypernode_form")

    private HypernodeFormEnum hypernodeForm;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "marker")

    private String marker;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "limit")

    private Integer limit;

    public ListHypernodeTypesRequest withFamily(String family) {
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

    public ListHypernodeTypesRequest withStatus(StatusEnum status) {
        this.status = status;
        return this;
    }

    /**
     * **参数解释**: 规格售卖状态，用于按状态过滤查询结果。 **约束限制**: 不涉及。 **取值范围**:  - obt: 公测，规格处于公测阶段。 - normal: 正常，规格对所有用户开放购买。 - sellout: 售罄，规格资源已售完，暂不可购买。 - abandon: 废弃，规格已废弃，不可购买。  **默认取值**: 不涉及。 
     * @return status
     */
    public StatusEnum getStatus() {
        return status;
    }

    public void setStatus(StatusEnum status) {
        this.status = status;
    }

    public ListHypernodeTypesRequest withArch(ArchEnum arch) {
        this.arch = arch;
        return this;
    }

    /**
     * **参数解释**: CPU架构，按指定架构过滤资源。 **约束限制**: 不涉及。 **取值范围**: cpu架构类型枚举值：ARM。 **默认取值**: 不涉及。 
     * @return arch
     */
    public ArchEnum getArch() {
        return arch;
    }

    public void setArch(ArchEnum arch) {
        this.arch = arch;
    }

    public ListHypernodeTypesRequest withGeneration(GenerationEnum generation) {
        this.generation = generation;
        return this;
    }

    /**
     * **参数解释**: 规格代次，按指定代次过滤资源。 **约束限制**: 不涉及。 **取值范围**: 规格（芯片）代次枚举值：A5（Ascend5）。 **默认取值**: 不涉及。 
     * @return generation
     */
    public GenerationEnum getGeneration() {
        return generation;
    }

    public void setGeneration(GenerationEnum generation) {
        this.generation = generation;
    }

    public ListHypernodeTypesRequest withHypernodeForm(HypernodeFormEnum hypernodeForm) {
        this.hypernodeForm = hypernodeForm;
        return this;
    }

    /**
     * **参数解释**: 超节点规格形态，用于按规格形态过滤查询结果，区分PC16和A5-1D-POD。 **约束限制**: 不涉及。 **取值范围**:  - superpod: A5-1D-POD形态 - basepod: PC16形态  **默认取值**: 不涉及。 
     * @return hypernodeForm
     */
    public HypernodeFormEnum getHypernodeForm() {
        return hypernodeForm;
    }

    public void setHypernodeForm(HypernodeFormEnum hypernodeForm) {
        this.hypernodeForm = hypernodeForm;
    }

    public ListHypernodeTypesRequest withMarker(String marker) {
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

    public ListHypernodeTypesRequest withLimit(Integer limit) {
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

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListHypernodeTypesRequest that = (ListHypernodeTypesRequest) obj;
        return Objects.equals(this.family, that.family) && Objects.equals(this.status, that.status)
            && Objects.equals(this.arch, that.arch) && Objects.equals(this.generation, that.generation)
            && Objects.equals(this.hypernodeForm, that.hypernodeForm) && Objects.equals(this.marker, that.marker)
            && Objects.equals(this.limit, that.limit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(family, status, arch, generation, hypernodeForm, marker, limit);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListHypernodeTypesRequest {\n");
        sb.append("    family: ").append(toIndentedString(family)).append("\n");
        sb.append("    status: ").append(toIndentedString(status)).append("\n");
        sb.append("    arch: ").append(toIndentedString(arch)).append("\n");
        sb.append("    generation: ").append(toIndentedString(generation)).append("\n");
        sb.append("    hypernodeForm: ").append(toIndentedString(hypernodeForm)).append("\n");
        sb.append("    marker: ").append(toIndentedString(marker)).append("\n");
        sb.append("    limit: ").append(toIndentedString(limit)).append("\n");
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
