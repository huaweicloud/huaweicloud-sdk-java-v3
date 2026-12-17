package com.huaweicloud.sdk.dns.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * NameServersResp
 */
public class NameServersResp {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "type")

    private String type;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "region")

    private String region;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "ns_records")

    private List<NsRecords> nsRecords = null;

    public NameServersResp withType(String type) {
        this.type = type;
        return this;
    }

    /**
     * **参数解释：** 待查询名称服务器的类型。如果为空，表示查询所有类型的名称服务器。 **取值范围：** - public：表示查询公网的名称服务器。 - private：表示查询内网的名称服务器。
     * @return type
     */
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public NameServersResp withRegion(String region) {
        this.region = region;
        return this;
    }

    /**
     * **参数解释：** 待查询的region ID。当查询公网的名称服务器时，此处不填。 **取值范围：** 不涉及。
     * @return region
     */
    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public NameServersResp withNsRecords(List<NsRecords> nsRecords) {
        this.nsRecords = nsRecords;
        return this;
    }

    public NameServersResp addNsRecordsItem(NsRecords nsRecordsItem) {
        if (this.nsRecords == null) {
            this.nsRecords = new ArrayList<>();
        }
        this.nsRecords.add(nsRecordsItem);
        return this;
    }

    public NameServersResp withNsRecords(Consumer<List<NsRecords>> nsRecordsSetter) {
        if (this.nsRecords == null) {
            this.nsRecords = new ArrayList<>();
        }
        nsRecordsSetter.accept(this.nsRecords);
        return this;
    }

    /**
     * **参数解释：** 名称服务器列表。 该字段为数组，每个元素包含主机记录与DNS名称服务器地址，用于子域名委派解析。
     * @return nsRecords
     */
    public List<NsRecords> getNsRecords() {
        return nsRecords;
    }

    public void setNsRecords(List<NsRecords> nsRecords) {
        this.nsRecords = nsRecords;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NameServersResp that = (NameServersResp) obj;
        return Objects.equals(this.type, that.type) && Objects.equals(this.region, that.region)
            && Objects.equals(this.nsRecords, that.nsRecords);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, region, nsRecords);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class NameServersResp {\n");
        sb.append("    type: ").append(toIndentedString(type)).append("\n");
        sb.append("    region: ").append(toIndentedString(region)).append("\n");
        sb.append("    nsRecords: ").append(toIndentedString(nsRecords)).append("\n");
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
