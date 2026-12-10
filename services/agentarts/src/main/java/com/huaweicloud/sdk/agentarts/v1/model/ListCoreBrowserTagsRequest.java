package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * Request Object
 */
public class ListCoreBrowserTagsRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "browser_id")

    private String browserId;

    public ListCoreBrowserTagsRequest withBrowserId(String browserId) {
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

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListCoreBrowserTagsRequest that = (ListCoreBrowserTagsRequest) obj;
        return Objects.equals(this.browserId, that.browserId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(browserId);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListCoreBrowserTagsRequest {\n");
        sb.append("    browserId: ").append(toIndentedString(browserId)).append("\n");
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
