package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.huaweicloud.sdk.core.SdkResponse;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Consumer;

/**
 * Response Object
 */
public class CreateCoreBrowserProfileResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "id")

    private UUID id;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "name")

    private String name;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "description")

    private String description;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "last_saved_browser_id")

    private String lastSavedBrowserId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "last_saved_browser_name")

    private String lastSavedBrowserName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "last_saved_browser_session_id")

    private String lastSavedBrowserSessionId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "last_saved_browser_session_name")

    private String lastSavedBrowserSessionName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "last_saved_at")

    private OffsetDateTime lastSavedAt;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags")

    private List<CoreToolsTag> tags = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "created_at")

    private OffsetDateTime createdAt;

    public CreateCoreBrowserProfileResponse withId(UUID id) {
        this.id = id;
        return this;
    }

    /**
     * **参数解释：** 浏览器配置ID。 **取值范围：** 符合UUID规则^[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}$的36位字符串。
     * @return id
     */
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public CreateCoreBrowserProfileResponse withName(String name) {
        this.name = name;
        return this;
    }

    /**
     * **参数解释：** 浏览器配置的名称。 **取值范围：** 符合正则^[a-z][a-z0-9-]{0,38}[a-z0-9]$，即必须以小写字母开头，小写字母或数字结尾，中间可包含数字、小写字母、中划线，字符长度必须在2-40个字符之间。
     * @return name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CreateCoreBrowserProfileResponse withDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * **参数解释：** 浏览器配置的描述。 **取值范围：** 任意字符，长度不能超过4096个字符
     * @return description
     */
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public CreateCoreBrowserProfileResponse withLastSavedBrowserId(String lastSavedBrowserId) {
        this.lastSavedBrowserId = lastSavedBrowserId;
        return this;
    }

    /**
     * **参数解释：** 最近保存的浏览器ID。 **取值范围：** 长度36到36个字符。
     * @return lastSavedBrowserId
     */
    public String getLastSavedBrowserId() {
        return lastSavedBrowserId;
    }

    public void setLastSavedBrowserId(String lastSavedBrowserId) {
        this.lastSavedBrowserId = lastSavedBrowserId;
    }

    public CreateCoreBrowserProfileResponse withLastSavedBrowserName(String lastSavedBrowserName) {
        this.lastSavedBrowserName = lastSavedBrowserName;
        return this;
    }

    /**
     * **参数解释：** 最近保存的浏览器名称。 **取值范围：** 长度1到64个字符。
     * @return lastSavedBrowserName
     */
    public String getLastSavedBrowserName() {
        return lastSavedBrowserName;
    }

    public void setLastSavedBrowserName(String lastSavedBrowserName) {
        this.lastSavedBrowserName = lastSavedBrowserName;
    }

    public CreateCoreBrowserProfileResponse withLastSavedBrowserSessionId(String lastSavedBrowserSessionId) {
        this.lastSavedBrowserSessionId = lastSavedBrowserSessionId;
        return this;
    }

    /**
     * **参数解释：** 最近保存的浏览器会话ID。 **取值范围：** 长度36到36个字符。
     * @return lastSavedBrowserSessionId
     */
    public String getLastSavedBrowserSessionId() {
        return lastSavedBrowserSessionId;
    }

    public void setLastSavedBrowserSessionId(String lastSavedBrowserSessionId) {
        this.lastSavedBrowserSessionId = lastSavedBrowserSessionId;
    }

    public CreateCoreBrowserProfileResponse withLastSavedBrowserSessionName(String lastSavedBrowserSessionName) {
        this.lastSavedBrowserSessionName = lastSavedBrowserSessionName;
        return this;
    }

    /**
     * **参数解释：** 最近保存的浏览器会话名称。 **取值范围：** 长度1到128个字符。
     * @return lastSavedBrowserSessionName
     */
    public String getLastSavedBrowserSessionName() {
        return lastSavedBrowserSessionName;
    }

    public void setLastSavedBrowserSessionName(String lastSavedBrowserSessionName) {
        this.lastSavedBrowserSessionName = lastSavedBrowserSessionName;
    }

    public CreateCoreBrowserProfileResponse withLastSavedAt(OffsetDateTime lastSavedAt) {
        this.lastSavedAt = lastSavedAt;
        return this;
    }

    /**
     * **参数解释：** 最近保存时间。 **取值范围：** ISO 8601日期时间格式字符串。
     * @return lastSavedAt
     */
    public OffsetDateTime getLastSavedAt() {
        return lastSavedAt;
    }

    public void setLastSavedAt(OffsetDateTime lastSavedAt) {
        this.lastSavedAt = lastSavedAt;
    }

    public CreateCoreBrowserProfileResponse withTags(List<CoreToolsTag> tags) {
        this.tags = tags;
        return this;
    }

    public CreateCoreBrowserProfileResponse addTagsItem(CoreToolsTag tagsItem) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        this.tags.add(tagsItem);
        return this;
    }

    public CreateCoreBrowserProfileResponse withTags(Consumer<List<CoreToolsTag>> tagsSetter) {
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
        tagsSetter.accept(this.tags);
        return this;
    }

    /**
     * **参数解释：** 资源标签。 **取值范围：** 数组长度0到20个元素。
     * @return tags
     */
    public List<CoreToolsTag> getTags() {
        return tags;
    }

    public void setTags(List<CoreToolsTag> tags) {
        this.tags = tags;
    }

    public CreateCoreBrowserProfileResponse withCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    /**
     * **参数解释：** 创建时间。 **取值范围：** ISO 8601日期时间格式字符串。
     * @return createdAt
     */
    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CreateCoreBrowserProfileResponse that = (CreateCoreBrowserProfileResponse) obj;
        return Objects.equals(this.id, that.id) && Objects.equals(this.name, that.name)
            && Objects.equals(this.description, that.description)
            && Objects.equals(this.lastSavedBrowserId, that.lastSavedBrowserId)
            && Objects.equals(this.lastSavedBrowserName, that.lastSavedBrowserName)
            && Objects.equals(this.lastSavedBrowserSessionId, that.lastSavedBrowserSessionId)
            && Objects.equals(this.lastSavedBrowserSessionName, that.lastSavedBrowserSessionName)
            && Objects.equals(this.lastSavedAt, that.lastSavedAt) && Objects.equals(this.tags, that.tags)
            && Objects.equals(this.createdAt, that.createdAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id,
            name,
            description,
            lastSavedBrowserId,
            lastSavedBrowserName,
            lastSavedBrowserSessionId,
            lastSavedBrowserSessionName,
            lastSavedAt,
            tags,
            createdAt);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CreateCoreBrowserProfileResponse {\n");
        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
        sb.append("    lastSavedBrowserId: ").append(toIndentedString(lastSavedBrowserId)).append("\n");
        sb.append("    lastSavedBrowserName: ").append(toIndentedString(lastSavedBrowserName)).append("\n");
        sb.append("    lastSavedBrowserSessionId: ").append(toIndentedString(lastSavedBrowserSessionId)).append("\n");
        sb.append("    lastSavedBrowserSessionName: ")
            .append(toIndentedString(lastSavedBrowserSessionName))
            .append("\n");
        sb.append("    lastSavedAt: ").append(toIndentedString(lastSavedAt)).append("\n");
        sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
        sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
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
