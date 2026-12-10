package com.huaweicloud.sdk.swr.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * Reference
 */
public class Reference {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "parent_id")

    private Long parentId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "child_id")

    private Long childId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "child_digest")

    private String childDigest;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "platform")

    private Platform platform;

    public Reference withParentId(Long parentId) {
        this.parentId = parentId;
        return this;
    }

    /**
     * 父制品的ID。
     * @return parentId
     */
    public Long getParentId() {
        return parentId;
    }

    public void setParentId(Long parentId) {
        this.parentId = parentId;
    }

    public Reference withChildId(Long childId) {
        this.childId = childId;
        return this;
    }

    /**
     * 子制品的ID。
     * @return childId
     */
    public Long getChildId() {
        return childId;
    }

    public void setChildId(Long childId) {
        this.childId = childId;
    }

    public Reference withChildDigest(String childDigest) {
        this.childDigest = childDigest;
        return this;
    }

    /**
     * 子制品的digest。
     * @return childDigest
     */
    public String getChildDigest() {
        return childDigest;
    }

    public void setChildDigest(String childDigest) {
        this.childDigest = childDigest;
    }

    public Reference withPlatform(Platform platform) {
        this.platform = platform;
        return this;
    }

    public Reference withPlatform(Consumer<Platform> platformSetter) {
        if (this.platform == null) {
            this.platform = new Platform();
            platformSetter.accept(this.platform);
        }

        return this;
    }

    /**
     * Get platform
     * @return platform
     */
    public Platform getPlatform() {
        return platform;
    }

    public void setPlatform(Platform platform) {
        this.platform = platform;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Reference that = (Reference) obj;
        return Objects.equals(this.parentId, that.parentId) && Objects.equals(this.childId, that.childId)
            && Objects.equals(this.childDigest, that.childDigest) && Objects.equals(this.platform, that.platform);
    }

    @Override
    public int hashCode() {
        return Objects.hash(parentId, childId, childDigest, platform);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class Reference {\n");
        sb.append("    parentId: ").append(toIndentedString(parentId)).append("\n");
        sb.append("    childId: ").append(toIndentedString(childId)).append("\n");
        sb.append("    childDigest: ").append(toIndentedString(childDigest)).append("\n");
        sb.append("    platform: ").append(toIndentedString(platform)).append("\n");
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
