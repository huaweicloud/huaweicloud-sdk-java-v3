package com.huaweicloud.sdk.dns.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释：** 创建自定义线路请求，包含自定义线路名称及IP地址段。 **约束限制：** 不涉及。
 */
public class CreateCustomLineRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "name")

    private String name;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "ip_segments")

    private List<String> ipSegments = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "description")

    private String description;

    public CreateCustomLineRequestBody withName(String name) {
        this.name = name;
        return this;
    }

    /**
     * **参数解释：** 解析线路名称。 **约束限制：** 租户内，解析线路名称是唯一的。 **取值范围：** 长度限制为1~80个字符，只允许包含中文、字母、数字、'-'、'_'、'.'字符。 **默认取值：** 不涉及。
     * @return name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CreateCustomLineRequestBody withIpSegments(List<String> ipSegments) {
        this.ipSegments = ipSegments;
        return this;
    }

    public CreateCustomLineRequestBody addIpSegmentsItem(String ipSegmentsItem) {
        if (this.ipSegments == null) {
            this.ipSegments = new ArrayList<>();
        }
        this.ipSegments.add(ipSegmentsItem);
        return this;
    }

    public CreateCustomLineRequestBody withIpSegments(Consumer<List<String>> ipSegmentsSetter) {
        if (this.ipSegments == null) {
            this.ipSegments = new ArrayList<>();
        }
        ipSegmentsSetter.accept(this.ipSegments);
        return this;
    }

    /**
     * **参数解释：** IP地址段。 该字段为字符串数组，每个元素为一个IP地址段，用于自定义线路的IP解析范围。 **约束限制：** - 以“-”分隔，小IP地址在前，大IP地址在后。 - IP段之间不能有交叉。 - 当只有一个IP时，填写IP1-IP1。 - 目前只支持IPv4。 - 最多支持50个。
     * @return ipSegments
     */
    public List<String> getIpSegments() {
        return ipSegments;
    }

    public void setIpSegments(List<String> ipSegments) {
        this.ipSegments = ipSegments;
    }

    public CreateCustomLineRequestBody withDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * **参数解释：** 自定义线路的描述信息。 **约束限制：** 不涉及。 **取值范围：** 长度不超过255个字符。 **默认取值：** 空。
     * @return description
     */
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CreateCustomLineRequestBody that = (CreateCustomLineRequestBody) obj;
        return Objects.equals(this.name, that.name) && Objects.equals(this.ipSegments, that.ipSegments)
            && Objects.equals(this.description, that.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, ipSegments, description);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CreateCustomLineRequestBody {\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    ipSegments: ").append(toIndentedString(ipSegments)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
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
