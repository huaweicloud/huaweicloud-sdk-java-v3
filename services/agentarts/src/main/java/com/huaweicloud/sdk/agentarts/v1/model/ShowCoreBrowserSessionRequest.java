package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.UUID;

/**
 * Request Object
 */
public class ShowCoreBrowserSessionRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "browser_id")

    private String browserId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "session_id")

    private UUID sessionId;

    public ShowCoreBrowserSessionRequest withBrowserId(String browserId) {
        this.browserId = browserId;
        return this;
    }

    /**
     * **参数解释：** 浏览器标识符，用于路由和 WebSocket 路径。 **取值范围：** 不涉及。
     * @return browserId
     */
    public String getBrowserId() {
        return browserId;
    }

    public void setBrowserId(String browserId) {
        this.browserId = browserId;
    }

    public ShowCoreBrowserSessionRequest withSessionId(UUID sessionId) {
        this.sessionId = sessionId;
        return this;
    }

    /**
     * **参数解释：** 会话ID，可通过查询浏览器会话列表接口获取。 **约束限制：** 符合正则：^[a-zA-Z0-9_-]+$ , 长度1~128 **取值范围：** 不涉及。 **默认取值：** 不涉及。
     * @return sessionId
     */
    public UUID getSessionId() {
        return sessionId;
    }

    public void setSessionId(UUID sessionId) {
        this.sessionId = sessionId;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ShowCoreBrowserSessionRequest that = (ShowCoreBrowserSessionRequest) obj;
        return Objects.equals(this.browserId, that.browserId) && Objects.equals(this.sessionId, that.sessionId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(browserId, sessionId);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ShowCoreBrowserSessionRequest {\n");
        sb.append("    browserId: ").append(toIndentedString(browserId)).append("\n");
        sb.append("    sessionId: ").append(toIndentedString(sessionId)).append("\n");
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
