package com.huaweicloud.sdk.workspace.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * 查询技能安装事件流水请求。
 */
public class QuerySkillInstallationEventsReq {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "instance_id")

    private String instanceId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "skill_id")

    private String skillId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "package_id")

    private String packageId;

    /**
     * 操作类型过滤。枚举值：INSTALL-安装，UNINSTALL-卸载，UPGRADE-升级，ROLLBACK-回滚
     */
    public static final class ActionEnum {

        /**
         * Enum INSTALL for value: "INSTALL"
         */
        public static final ActionEnum INSTALL = new ActionEnum("INSTALL");

        /**
         * Enum UNINSTALL for value: "UNINSTALL"
         */
        public static final ActionEnum UNINSTALL = new ActionEnum("UNINSTALL");

        /**
         * Enum UPGRADE for value: "UPGRADE"
         */
        public static final ActionEnum UPGRADE = new ActionEnum("UPGRADE");

        /**
         * Enum ROLLBACK for value: "ROLLBACK"
         */
        public static final ActionEnum ROLLBACK = new ActionEnum("ROLLBACK");

        private static final Map<String, ActionEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, ActionEnum> createStaticFields() {
            Map<String, ActionEnum> map = new HashMap<>();
            map.put("INSTALL", INSTALL);
            map.put("UNINSTALL", UNINSTALL);
            map.put("UPGRADE", UPGRADE);
            map.put("ROLLBACK", ROLLBACK);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        ActionEnum(String value) {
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
        public static ActionEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new ActionEnum(value));
        }

        public static ActionEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof ActionEnum) {
                return this.value.equals(((ActionEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "action")

    private ActionEnum action;

    /**
     * 操作结果过滤。枚举值：SUCCESS-成功，FAILED-失败
     */
    public static final class ResultEnum {

        /**
         * Enum SUCCESS for value: "SUCCESS"
         */
        public static final ResultEnum SUCCESS = new ResultEnum("SUCCESS");

        /**
         * Enum FAILED for value: "FAILED"
         */
        public static final ResultEnum FAILED = new ResultEnum("FAILED");

        private static final Map<String, ResultEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, ResultEnum> createStaticFields() {
            Map<String, ResultEnum> map = new HashMap<>();
            map.put("SUCCESS", SUCCESS);
            map.put("FAILED", FAILED);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        ResultEnum(String value) {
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
        public static ResultEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new ResultEnum(value));
        }

        public static ResultEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof ResultEnum) {
                return this.value.equals(((ResultEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "result")

    private ResultEnum result;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "start_time")

    private String startTime;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "end_time")

    private String endTime;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "offset")

    private Integer offset;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "limit")

    private Integer limit;

    public QuerySkillInstallationEventsReq withInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    /**
     * 实例ID，查询该实例上所有技能的安装事件。
     * @return instanceId
     */
    public String getInstanceId() {
        return instanceId;
    }

    public void setInstanceId(String instanceId) {
        this.instanceId = instanceId;
    }

    public QuerySkillInstallationEventsReq withSkillId(String skillId) {
        this.skillId = skillId;
        return this;
    }

    /**
     * 技能ID，查询该技能在所有实例上的安装事件。
     * @return skillId
     */
    public String getSkillId() {
        return skillId;
    }

    public void setSkillId(String skillId) {
        this.skillId = skillId;
    }

    public QuerySkillInstallationEventsReq withPackageId(String packageId) {
        this.packageId = packageId;
        return this;
    }

    /**
     * 技能包ID，同时匹配 from_package_id 和 to_package_id。
     * @return packageId
     */
    public String getPackageId() {
        return packageId;
    }

    public void setPackageId(String packageId) {
        this.packageId = packageId;
    }

    public QuerySkillInstallationEventsReq withAction(ActionEnum action) {
        this.action = action;
        return this;
    }

    /**
     * 操作类型过滤。枚举值：INSTALL-安装，UNINSTALL-卸载，UPGRADE-升级，ROLLBACK-回滚
     * @return action
     */
    public ActionEnum getAction() {
        return action;
    }

    public void setAction(ActionEnum action) {
        this.action = action;
    }

    public QuerySkillInstallationEventsReq withResult(ResultEnum result) {
        this.result = result;
        return this;
    }

    /**
     * 操作结果过滤。枚举值：SUCCESS-成功，FAILED-失败
     * @return result
     */
    public ResultEnum getResult() {
        return result;
    }

    public void setResult(ResultEnum result) {
        this.result = result;
    }

    public QuerySkillInstallationEventsReq withStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }

    /**
     * 操作发起时间起始（ISO8601格式，UTC时区）。
     * @return startTime
     */
    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public QuerySkillInstallationEventsReq withEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

    /**
     * 操作发起时间截止（ISO8601格式，UTC时区）。
     * @return endTime
     */
    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public QuerySkillInstallationEventsReq withOffset(Integer offset) {
        this.offset = offset;
        return this;
    }

    /**
     * 偏移量，默认0。
     * minimum: 0
     * maximum: 2147483647
     * @return offset
     */
    public Integer getOffset() {
        return offset;
    }

    public void setOffset(Integer offset) {
        this.offset = offset;
    }

    public QuerySkillInstallationEventsReq withLimit(Integer limit) {
        this.limit = limit;
        return this;
    }

    /**
     * 分页大小，默认20，最大100。
     * minimum: 1
     * maximum: 100
     * @return limit
     */
    public Integer getLimit() {
        return limit;
    }

    public void setLimit(Integer limit) {
        this.limit = limit;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        QuerySkillInstallationEventsReq that = (QuerySkillInstallationEventsReq) obj;
        return Objects.equals(this.instanceId, that.instanceId) && Objects.equals(this.skillId, that.skillId)
            && Objects.equals(this.packageId, that.packageId) && Objects.equals(this.action, that.action)
            && Objects.equals(this.result, that.result) && Objects.equals(this.startTime, that.startTime)
            && Objects.equals(this.endTime, that.endTime) && Objects.equals(this.offset, that.offset)
            && Objects.equals(this.limit, that.limit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(instanceId, skillId, packageId, action, result, startTime, endTime, offset, limit);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class QuerySkillInstallationEventsReq {\n");
        sb.append("    instanceId: ").append(toIndentedString(instanceId)).append("\n");
        sb.append("    skillId: ").append(toIndentedString(skillId)).append("\n");
        sb.append("    packageId: ").append(toIndentedString(packageId)).append("\n");
        sb.append("    action: ").append(toIndentedString(action)).append("\n");
        sb.append("    result: ").append(toIndentedString(result)).append("\n");
        sb.append("    startTime: ").append(toIndentedString(startTime)).append("\n");
        sb.append("    endTime: ").append(toIndentedString(endTime)).append("\n");
        sb.append("    offset: ").append(toIndentedString(offset)).append("\n");
        sb.append("    limit: ").append(toIndentedString(limit)).append("\n");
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
