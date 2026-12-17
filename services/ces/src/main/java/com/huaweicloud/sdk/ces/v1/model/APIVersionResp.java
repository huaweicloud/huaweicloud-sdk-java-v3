package com.huaweicloud.sdk.ces.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释**： 描述 version 相关对象。 **取值范围**： 不涉及。 
 */
public class APIVersionResp {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "id")

    private String id;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "links")

    private List<LinkResp> links = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "version")

    private String version;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "status")

    private String status;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "updated")

    private OffsetDateTime updated;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "min_version")

    private String minVersion;

    public APIVersionResp withId(String id) {
        this.id = id;
        return this;
    }

    /**
     * **参数解释**： 版本ID（版本号），如V1.0。 **取值范围**： 长度为0到10的字符串。 
     * @return id
     */
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public APIVersionResp withLinks(List<LinkResp> links) {
        this.links = links;
        return this;
    }

    public APIVersionResp addLinksItem(LinkResp linksItem) {
        if (this.links == null) {
            this.links = new ArrayList<>();
        }
        this.links.add(linksItem);
        return this;
    }

    public APIVersionResp withLinks(Consumer<List<LinkResp>> linksSetter) {
        if (this.links == null) {
            this.links = new ArrayList<>();
        }
        linksSetter.accept(this.links);
        return this;
    }

    /**
     * **参数解释**： API的URL地址。 
     * @return links
     */
    public List<LinkResp> getLinks() {
        return links;
    }

    public void setLinks(List<LinkResp> links) {
        this.links = links;
    }

    public APIVersionResp withVersion(String version) {
        this.version = version;
        return this;
    }

    /**
     * **参数解释**： 若该版本API 支持微版本，该参数表示支持的最大微版本号，如果不支持微版本，则为空。 **取值范围**： 不涉及 
     * @return version
     */
    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public APIVersionResp withStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * **参数解释**： 版本状态。 **取值范围**： - CURRENT：表示该版本为主推版本。 - SUPPORTED：表示为老版本，但是现在还继续支持。 - DEPRECATED：表示为废弃版本，存在后续删除的可能。 
     * @return status
     */
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public APIVersionResp withUpdated(OffsetDateTime updated) {
        this.updated = updated;
        return this;
    }

    /**
     * **参数解释**： 版本发布时间，采用UTC时间表示。如V1.0发布的时间2014-06-28T12:20:21Z。 **取值范围**： 不涉及。 
     * @return updated
     */
    public OffsetDateTime getUpdated() {
        return updated;
    }

    public void setUpdated(OffsetDateTime updated) {
        this.updated = updated;
    }

    public APIVersionResp withMinVersion(String minVersion) {
        this.minVersion = minVersion;
        return this;
    }

    /**
     * **参数解释**： 若该版本API 支持微版本，该参数表示支持的最小微版本号，如果不支持微版本，则为空。 **取值范围**： 不涉及。 
     * @return minVersion
     */
    public String getMinVersion() {
        return minVersion;
    }

    public void setMinVersion(String minVersion) {
        this.minVersion = minVersion;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        APIVersionResp that = (APIVersionResp) obj;
        return Objects.equals(this.id, that.id) && Objects.equals(this.links, that.links)
            && Objects.equals(this.version, that.version) && Objects.equals(this.status, that.status)
            && Objects.equals(this.updated, that.updated) && Objects.equals(this.minVersion, that.minVersion);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, links, version, status, updated, minVersion);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class APIVersionResp {\n");
        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    links: ").append(toIndentedString(links)).append("\n");
        sb.append("    version: ").append(toIndentedString(version)).append("\n");
        sb.append("    status: ").append(toIndentedString(status)).append("\n");
        sb.append("    updated: ").append(toIndentedString(updated)).append("\n");
        sb.append("    minVersion: ").append(toIndentedString(minVersion)).append("\n");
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
