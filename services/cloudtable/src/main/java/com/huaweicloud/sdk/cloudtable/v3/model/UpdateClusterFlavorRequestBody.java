package com.huaweicloud.sdk.cloudtable.v3.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * 变更后的规格
 */
public class UpdateClusterFlavorRequestBody {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "target_flavor")

    private String targetFlavor;

    /**
     * **参数解释**：规格变更完成后的重启方式。 **约束限制**：可选，不传等价于 full_restart。 各引擎支持情况：clickhouse 仅支持 full_restart，传 rolling_restart 返回 CloudTable.0001， 错误信息中会指明当前引擎不支持滚动规格变更，建议改用 full_restart 或省略本字段； doris、hbase、starrocks 支持 rolling_restart。 使用 rolling_restart 时还受以下限制：存算分离模式（compute_storage_mode 为 cloud）不支持，返回 CloudTable.0001， 错误信息中会指明存算分离模式不支持滚动规格变更； starrocks 需项目级滚动规格变更开关已开启，节点数不满足滚动要求时返回 CloudTable.4439；hbase 的 hmaster 备节点不参与规格变更。 **取值范围**：full_restart（一次性重启集群全部节点）、rolling_restart（逐节点重启，重启期间其余节点继续对外提供服务）。 **默认取值**：full_restart。
     */
    public static final class RestartModeEnum {

        /**
         * Enum ROLLING_RESTART for value: "rolling_restart"
         */
        public static final RestartModeEnum ROLLING_RESTART = new RestartModeEnum("rolling_restart");

        /**
         * Enum FULL_RESTART for value: "full_restart"
         */
        public static final RestartModeEnum FULL_RESTART = new RestartModeEnum("full_restart");

        private static final Map<String, RestartModeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, RestartModeEnum> createStaticFields() {
            Map<String, RestartModeEnum> map = new HashMap<>();
            map.put("rolling_restart", ROLLING_RESTART);
            map.put("full_restart", FULL_RESTART);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        RestartModeEnum(String value) {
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
        public static RestartModeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new RestartModeEnum(value));
        }

        public static RestartModeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof RestartModeEnum) {
                return this.value.equals(((RestartModeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "restart_mode")

    private RestartModeEnum restartMode;

    public UpdateClusterFlavorRequestBody withTargetFlavor(String targetFlavor) {
        this.targetFlavor = targetFlavor;
        return this;
    }

    /**
     * **参数解释**：变更后的节点规格，例如 8U32G。 **约束限制**：必填，不允许空白；须为当前引擎支持的规格，非法取值返回错误。 **取值范围**：长度 1-255，只允许字母和数字。 **默认取值**：不涉及。
     * @return targetFlavor
     */
    public String getTargetFlavor() {
        return targetFlavor;
    }

    public void setTargetFlavor(String targetFlavor) {
        this.targetFlavor = targetFlavor;
    }

    public UpdateClusterFlavorRequestBody withRestartMode(RestartModeEnum restartMode) {
        this.restartMode = restartMode;
        return this;
    }

    /**
     * **参数解释**：规格变更完成后的重启方式。 **约束限制**：可选，不传等价于 full_restart。 各引擎支持情况：clickhouse 仅支持 full_restart，传 rolling_restart 返回 CloudTable.0001， 错误信息中会指明当前引擎不支持滚动规格变更，建议改用 full_restart 或省略本字段； doris、hbase、starrocks 支持 rolling_restart。 使用 rolling_restart 时还受以下限制：存算分离模式（compute_storage_mode 为 cloud）不支持，返回 CloudTable.0001， 错误信息中会指明存算分离模式不支持滚动规格变更； starrocks 需项目级滚动规格变更开关已开启，节点数不满足滚动要求时返回 CloudTable.4439；hbase 的 hmaster 备节点不参与规格变更。 **取值范围**：full_restart（一次性重启集群全部节点）、rolling_restart（逐节点重启，重启期间其余节点继续对外提供服务）。 **默认取值**：full_restart。
     * @return restartMode
     */
    public RestartModeEnum getRestartMode() {
        return restartMode;
    }

    public void setRestartMode(RestartModeEnum restartMode) {
        this.restartMode = restartMode;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UpdateClusterFlavorRequestBody that = (UpdateClusterFlavorRequestBody) obj;
        return Objects.equals(this.targetFlavor, that.targetFlavor)
            && Objects.equals(this.restartMode, that.restartMode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(targetFlavor, restartMode);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UpdateClusterFlavorRequestBody {\n");
        sb.append("    targetFlavor: ").append(toIndentedString(targetFlavor)).append("\n");
        sb.append("    restartMode: ").append(toIndentedString(restartMode)).append("\n");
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
