package com.huaweicloud.sdk.cc.v3.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 更新云连接实例的详细信息。
 */
public class UpdateCloudConnection {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "name")

    private String name;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "description")

    private String description;

    /**
     * Gets or Sets syncTag
     */
    public static final class SyncTagEnum {

        /**
         * Enum GCB for value: "gcb"
         */
        public static final SyncTagEnum GCB = new SyncTagEnum("gcb");

        private static final Map<String, SyncTagEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, SyncTagEnum> createStaticFields() {
            Map<String, SyncTagEnum> map = new HashMap<>();
            map.put("gcb", GCB);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        SyncTagEnum(String value) {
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
        public static SyncTagEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new SyncTagEnum(value));
        }

        public static SyncTagEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof SyncTagEnum) {
                return this.value.equals(((SyncTagEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "sync_tag")

    private List<SyncTagEnum> syncTag = null;

    public UpdateCloudConnection withName(String name) {
        this.name = name;
        return this;
    }

    /**
     * 实例名称。
     * @return name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public UpdateCloudConnection withDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * 实例描述。不支持 <>。
     * @return description
     */
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public UpdateCloudConnection withSyncTag(List<SyncTagEnum> syncTag) {
        this.syncTag = syncTag;
        return this;
    }

    public UpdateCloudConnection addSyncTagItem(SyncTagEnum syncTagItem) {
        if (this.syncTag == null) {
            this.syncTag = new ArrayList<>();
        }
        this.syncTag.add(syncTagItem);
        return this;
    }

    public UpdateCloudConnection withSyncTag(Consumer<List<SyncTagEnum>> syncTagSetter) {
        if (this.syncTag == null) {
            this.syncTag = new ArrayList<>();
        }
        syncTagSetter.accept(this.syncTag);
        return this;
    }

    /**
     * - 参数解释：云连接实例的同步标签，用于标识需要同步的资源类型。 - 约束限制：不涉及。 - 取值范围：   - gcb: 同步全域互联带宽 - 默认取值：无。
     * @return syncTag
     */
    public List<SyncTagEnum> getSyncTag() {
        return syncTag;
    }

    public void setSyncTag(List<SyncTagEnum> syncTag) {
        this.syncTag = syncTag;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UpdateCloudConnection that = (UpdateCloudConnection) obj;
        return Objects.equals(this.name, that.name) && Objects.equals(this.description, that.description)
            && Objects.equals(this.syncTag, that.syncTag);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, description, syncTag);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UpdateCloudConnection {\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
        sb.append("    syncTag: ").append(toIndentedString(syncTag)).append("\n");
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
