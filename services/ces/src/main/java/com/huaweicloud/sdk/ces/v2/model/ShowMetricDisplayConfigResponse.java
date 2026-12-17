package com.huaweicloud.sdk.ces.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import com.huaweicloud.sdk.core.SdkResponse;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Response Object
 */
public class ShowMetricDisplayConfigResponse extends SdkResponse {

    /**
     * **参数解释** 指标数据是否存储在当前区域。 **取值范围** - local：指标数据存储在当前区域。 - remote：指标数据存储不在当前区域[，请前往新加坡查看指标数据](tag:hk)。 - none：未对接CES,无相关数据。 
     */
    public static final class StorageRegionEnum {

        /**
         * Enum LOCAL for value: "local"
         */
        public static final StorageRegionEnum LOCAL = new StorageRegionEnum("local");

        /**
         * Enum REMOTE for value: "remote"
         */
        public static final StorageRegionEnum REMOTE = new StorageRegionEnum("remote");

        /**
         * Enum NONE for value: "none"
         */
        public static final StorageRegionEnum NONE = new StorageRegionEnum("none");

        private static final Map<String, StorageRegionEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, StorageRegionEnum> createStaticFields() {
            Map<String, StorageRegionEnum> map = new HashMap<>();
            map.put("local", LOCAL);
            map.put("remote", REMOTE);
            map.put("none", NONE);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        StorageRegionEnum(String value) {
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
        public static StorageRegionEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new StorageRegionEnum(value));
        }

        public static StorageRegionEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof StorageRegionEnum) {
                return this.value.equals(((StorageRegionEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "storage_region")

    private StorageRegionEnum storageRegion;

    public ShowMetricDisplayConfigResponse withStorageRegion(StorageRegionEnum storageRegion) {
        this.storageRegion = storageRegion;
        return this;
    }

    /**
     * **参数解释** 指标数据是否存储在当前区域。 **取值范围** - local：指标数据存储在当前区域。 - remote：指标数据存储不在当前区域[，请前往新加坡查看指标数据](tag:hk)。 - none：未对接CES,无相关数据。 
     * @return storageRegion
     */
    public StorageRegionEnum getStorageRegion() {
        return storageRegion;
    }

    public void setStorageRegion(StorageRegionEnum storageRegion) {
        this.storageRegion = storageRegion;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ShowMetricDisplayConfigResponse that = (ShowMetricDisplayConfigResponse) obj;
        return Objects.equals(this.storageRegion, that.storageRegion);
    }

    @Override
    public int hashCode() {
        return Objects.hash(storageRegion);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ShowMetricDisplayConfigResponse {\n");
        sb.append("    storageRegion: ").append(toIndentedString(storageRegion)).append("\n");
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
