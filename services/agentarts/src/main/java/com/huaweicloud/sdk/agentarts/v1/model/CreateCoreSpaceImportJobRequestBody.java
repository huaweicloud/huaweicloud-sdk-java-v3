package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * CreateCoreSpaceImportJobRequestBody
 */
public class CreateCoreSpaceImportJobRequestBody {

    /**
     * **参数解释：** 导入来源格式，当前仅支持 jsonl（AgentArts-Memory 平台导出的 JSONL 格式），默认值为 jsonl。 **约束限制：** 不涉及。 **取值范围：** - jsonl: AgentArts-Memory JSONL 格式。 **默认取值：** jsonl。 
     */
    public static final class FormatEnum {

        /**
         * Enum JSONL for value: "jsonl"
         */
        public static final FormatEnum JSONL = new FormatEnum("jsonl");

        private static final Map<String, FormatEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, FormatEnum> createStaticFields() {
            Map<String, FormatEnum> map = new HashMap<>();
            map.put("jsonl", JSONL);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        FormatEnum(String value) {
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
        public static FormatEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new FormatEnum(value));
        }

        public static FormatEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof FormatEnum) {
                return this.value.equals(((FormatEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "format")

    private FormatEnum format;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "bucket")

    private String bucket;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "file_path")

    private String filePath;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "agency_name")

    private String agencyName;

    public CreateCoreSpaceImportJobRequestBody withFormat(FormatEnum format) {
        this.format = format;
        return this;
    }

    /**
     * **参数解释：** 导入来源格式，当前仅支持 jsonl（AgentArts-Memory 平台导出的 JSONL 格式），默认值为 jsonl。 **约束限制：** 不涉及。 **取值范围：** - jsonl: AgentArts-Memory JSONL 格式。 **默认取值：** jsonl。 
     * @return format
     */
    public FormatEnum getFormat() {
        return format;
    }

    public void setFormat(FormatEnum format) {
        this.format = format;
    }

    public CreateCoreSpaceImportJobRequestBody withBucket(String bucket) {
        this.bucket = bucket;
        return this;
    }

    /**
     * **参数解释：** 用户自建的 OBS 桶名，导入文件从此桶中读取。 **约束限制：** 需符合 OBS 桶命名规范。用户需先在 OBS 页面上传待导入的文件到此桶。 **取值范围：** 长度 3-63 字符。 **默认取值：** 不涉及。 
     * @return bucket
     */
    public String getBucket() {
        return bucket;
    }

    public void setBucket(String bucket) {
        this.bucket = bucket;
    }

    public CreateCoreSpaceImportJobRequestBody withFilePath(String filePath) {
        this.filePath = filePath;
        return this;
    }

    /**
     * **参数解释：** 导入文件在桶中的完整文件路径（file_path）。 **约束限制：** 不涉及。 **取值范围：** 长度 1-1024 字符。 **默认取值：** 不涉及。 
     * @return filePath
     */
    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public CreateCoreSpaceImportJobRequestBody withAgencyName(String agencyName) {
        this.agencyName = agencyName;
        return this;
    }

    /**
     * **参数解释：** IAM 委托名称（必选），用于获取访问用户 OBS 桶的临时凭证。 **约束限制：** 必须是有效的 IAM 委托名称。 **取值范围：** 长度 1-64 字符。 **默认取值：** AgentArtsMemoryImportExportAgency。 
     * @return agencyName
     */
    public String getAgencyName() {
        return agencyName;
    }

    public void setAgencyName(String agencyName) {
        this.agencyName = agencyName;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CreateCoreSpaceImportJobRequestBody that = (CreateCoreSpaceImportJobRequestBody) obj;
        return Objects.equals(this.format, that.format) && Objects.equals(this.bucket, that.bucket)
            && Objects.equals(this.filePath, that.filePath) && Objects.equals(this.agencyName, that.agencyName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(format, bucket, filePath, agencyName);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CreateCoreSpaceImportJobRequestBody {\n");
        sb.append("    format: ").append(toIndentedString(format)).append("\n");
        sb.append("    bucket: ").append(toIndentedString(bucket)).append("\n");
        sb.append("    filePath: ").append(toIndentedString(filePath)).append("\n");
        sb.append("    agencyName: ").append(toIndentedString(agencyName)).append("\n");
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
