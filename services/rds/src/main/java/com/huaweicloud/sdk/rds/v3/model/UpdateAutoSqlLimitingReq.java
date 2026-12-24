package com.huaweicloud.sdk.rds.v3.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 设置自治限流请求体。
 */
public class UpdateAutoSqlLimitingReq {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "cpu_usage")

    private Integer cpuUsage;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "active_sessions")

    private Integer activeSessions;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "condition")

    private String condition;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "duration")

    private Integer duration;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "start_time")

    private String startTime;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "end_time")

    private String endTime;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "session_allow")

    private Integer sessionAllow;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "user")

    private List<String> user = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "db")

    private List<String> db = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "clear_time")

    private Integer clearTime;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "is_keyword")

    private Boolean isKeyword;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "max_concurrency")

    private Integer maxConcurrency;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "retain_sql_rule")

    private Boolean retainSqlRule;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "kill_session_switch")

    private Boolean killSessionSwitch;

    public UpdateAutoSqlLimitingReq withCpuUsage(Integer cpuUsage) {
        this.cpuUsage = cpuUsage;
        return this;
    }

    /**
     * **参数解释**：  CPU使用率阈值。  **约束限制**：  condition参数为空时，cpu_usage与active_sessions参数只能填入一个。  **取值范围**：  70-100。  **默认取值**：  不涉及。
     * @return cpuUsage
     */
    public Integer getCpuUsage() {
        return cpuUsage;
    }

    public void setCpuUsage(Integer cpuUsage) {
        this.cpuUsage = cpuUsage;
    }

    public UpdateAutoSqlLimitingReq withActiveSessions(Integer activeSessions) {
        this.activeSessions = activeSessions;
        return this;
    }

    /**
     * **参数解释**：  活跃会话数阈值。  **约束限制**：  condition参数为空时，cpu_usage与active_sessions参数只能填入一个。  **取值范围**：  1-5000。  **默认取值**：  不涉及。
     * @return activeSessions
     */
    public Integer getActiveSessions() {
        return activeSessions;
    }

    public void setActiveSessions(Integer activeSessions) {
        this.activeSessions = activeSessions;
    }

    public UpdateAutoSqlLimitingReq withCondition(String condition) {
        this.condition = condition;
        return this;
    }

    /**
     * **参数解释**：  进行CPU、活跃会话的复合判断条件。  **约束限制**：  不涉及。  **取值范围**：  - or：cpu_usage和active_sessions条件满足任意一种，进行自治限流。 - and：cpu_usage和active_sessions条件均满足时，进行自治限流。 - 空：只使用cpu_usage和active_sessions中的一种条件进行限流检测。  **默认取值**：  空。
     * @return condition
     */
    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public UpdateAutoSqlLimitingReq withDuration(Integer duration) {
        this.duration = duration;
        return this;
    }

    /**
     * **参数解释**：  触发限流的异常事件持续时长（分钟）。  **约束限制**：  不涉及。  **取值范围**：  2-60。  **默认取值**：  不涉及。
     * @return duration
     */
    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public UpdateAutoSqlLimitingReq withStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }

    /**
     * **参数解释**：  限流时间窗起始时间。  **约束限制**：  不涉及。  **取值范围**：  00:00-23:59。  **默认取值**：  不涉及。
     * @return startTime
     */
    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public UpdateAutoSqlLimitingReq withEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

    /**
     * **参数解释**：  限流时间窗结束时间。  **约束限制**：  不涉及。  **取值范围**：  00:00-23:59。  **默认取值**：  不涉及。
     * @return endTime
     */
    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public UpdateAutoSqlLimitingReq withSessionAllow(Integer sessionAllow) {
        this.sessionAllow = sessionAllow;
        return this;
    }

    /**
     * **参数解释**：  限流期间，允许执行的SQL数量。  **约束限制**：  仅当is_keyword不为true时，该参数生效。  **取值范围**：  0-5000。  **默认取值**：  不涉及。
     * @return sessionAllow
     */
    public Integer getSessionAllow() {
        return sessionAllow;
    }

    public void setSessionAllow(Integer sessionAllow) {
        this.sessionAllow = sessionAllow;
    }

    public UpdateAutoSqlLimitingReq withUser(List<String> user) {
        this.user = user;
        return this;
    }

    public UpdateAutoSqlLimitingReq addUserItem(String userItem) {
        if (this.user == null) {
            this.user = new ArrayList<>();
        }
        this.user.add(userItem);
        return this;
    }

    public UpdateAutoSqlLimitingReq withUser(Consumer<List<String>> userSetter) {
        if (this.user == null) {
            this.user = new ArrayList<>();
        }
        userSetter.accept(this.user);
        return this;
    }

    /**
     * **参数解释**：  限流的用户列表。  **约束限制**：  仅当is_keyword不为true时，该参数生效。  **取值范围**：  不涉及。  **默认取值**：  不涉及。
     * @return user
     */
    public List<String> getUser() {
        return user;
    }

    public void setUser(List<String> user) {
        this.user = user;
    }

    public UpdateAutoSqlLimitingReq withDb(List<String> db) {
        this.db = db;
        return this;
    }

    public UpdateAutoSqlLimitingReq addDbItem(String dbItem) {
        if (this.db == null) {
            this.db = new ArrayList<>();
        }
        this.db.add(dbItem);
        return this;
    }

    public UpdateAutoSqlLimitingReq withDb(Consumer<List<String>> dbSetter) {
        if (this.db == null) {
            this.db = new ArrayList<>();
        }
        dbSetter.accept(this.db);
        return this;
    }

    /**
     * **参数解释**：  限流的数据库库名列表。  **约束限制**：  仅当is_keyword不为true时，该参数生效。  **取值范围**：  不涉及。  **默认取值**：  不涉及。
     * @return db
     */
    public List<String> getDb() {
        return db;
    }

    public void setDb(List<String> db) {
        this.db = db;
    }

    public UpdateAutoSqlLimitingReq withClearTime(Integer clearTime) {
        this.clearTime = clearTime;
        return this;
    }

    /**
     * **参数解释**：  每次限流的最大时长（分钟）。  **约束限制**：  不涉及。  **取值范围**：  1-1440。  **默认取值**：  不涉及。
     * @return clearTime
     */
    public Integer getClearTime() {
        return clearTime;
    }

    public void setClearTime(Integer clearTime) {
        this.clearTime = clearTime;
    }

    public UpdateAutoSqlLimitingReq withIsKeyword(Boolean isKeyword) {
        this.isKeyword = isKeyword;
        return this;
    }

    /**
     * **参数解释**：  自治限流是否使用关键字限流。  **约束限制**：  该功能为白名单功能，如果需要使用，请提交工单申请。  **取值范围**：  - true：自治限流使用关键字限流。 - false：自治限流使用非关键字限流。  **默认取值**：  false。
     * @return isKeyword
     */
    public Boolean getIsKeyword() {
        return isKeyword;
    }

    public void setIsKeyword(Boolean isKeyword) {
        this.isKeyword = isKeyword;
    }

    public UpdateAutoSqlLimitingReq withMaxConcurrency(Integer maxConcurrency) {
        this.maxConcurrency = maxConcurrency;
        return this;
    }

    /**
     * **参数解释**：  触发自治限流关键字限流时，单条限流规则限制的SQL并发数。  **约束限制**：  仅当is_keyword为true时，该参数生效。  **取值范围**：  0-10000000。  **默认取值**：  不涉及。
     * @return maxConcurrency
     */
    public Integer getMaxConcurrency() {
        return maxConcurrency;
    }

    public void setMaxConcurrency(Integer maxConcurrency) {
        this.maxConcurrency = maxConcurrency;
    }

    public UpdateAutoSqlLimitingReq withRetainSqlRule(Boolean retainSqlRule) {
        this.retainSqlRule = retainSqlRule;
        return this;
    }

    /**
     * **参数解释**：  是否保留已有SQL限流规则。  使用关键字方式限流会开启SQL限流开关，如果当前SQL限流开关状态为关闭，SQL限流规则将被清理。  **约束限制**：  仅当is_keyword为true时，该参数生效。  **取值范围**：  - true：保留存量限流规则。 - false：不保留存量限流规则。  **默认取值**：  false。
     * @return retainSqlRule
     */
    public Boolean getRetainSqlRule() {
        return retainSqlRule;
    }

    public void setRetainSqlRule(Boolean retainSqlRule) {
        this.retainSqlRule = retainSqlRule;
    }

    public UpdateAutoSqlLimitingReq withKillSessionSwitch(Boolean killSessionSwitch) {
        this.killSessionSwitch = killSessionSwitch;
        return this;
    }

    /**
     * **参数解释**：  使用关键字自治限流，触发限流时是否kill满足规则的已有会话。  **约束限制**：  仅当is_keyword为true时，该参数生效。  **取值范围**：  - true：触发限流时kill满足规则的已有会话。 - false：触发限流时不kill满足规则的已有会话。  **默认取值**：  false。
     * @return killSessionSwitch
     */
    public Boolean getKillSessionSwitch() {
        return killSessionSwitch;
    }

    public void setKillSessionSwitch(Boolean killSessionSwitch) {
        this.killSessionSwitch = killSessionSwitch;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UpdateAutoSqlLimitingReq that = (UpdateAutoSqlLimitingReq) obj;
        return Objects.equals(this.cpuUsage, that.cpuUsage) && Objects.equals(this.activeSessions, that.activeSessions)
            && Objects.equals(this.condition, that.condition) && Objects.equals(this.duration, that.duration)
            && Objects.equals(this.startTime, that.startTime) && Objects.equals(this.endTime, that.endTime)
            && Objects.equals(this.sessionAllow, that.sessionAllow) && Objects.equals(this.user, that.user)
            && Objects.equals(this.db, that.db) && Objects.equals(this.clearTime, that.clearTime)
            && Objects.equals(this.isKeyword, that.isKeyword)
            && Objects.equals(this.maxConcurrency, that.maxConcurrency)
            && Objects.equals(this.retainSqlRule, that.retainSqlRule)
            && Objects.equals(this.killSessionSwitch, that.killSessionSwitch);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cpuUsage,
            activeSessions,
            condition,
            duration,
            startTime,
            endTime,
            sessionAllow,
            user,
            db,
            clearTime,
            isKeyword,
            maxConcurrency,
            retainSqlRule,
            killSessionSwitch);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UpdateAutoSqlLimitingReq {\n");
        sb.append("    cpuUsage: ").append(toIndentedString(cpuUsage)).append("\n");
        sb.append("    activeSessions: ").append(toIndentedString(activeSessions)).append("\n");
        sb.append("    condition: ").append(toIndentedString(condition)).append("\n");
        sb.append("    duration: ").append(toIndentedString(duration)).append("\n");
        sb.append("    startTime: ").append(toIndentedString(startTime)).append("\n");
        sb.append("    endTime: ").append(toIndentedString(endTime)).append("\n");
        sb.append("    sessionAllow: ").append(toIndentedString(sessionAllow)).append("\n");
        sb.append("    user: ").append(toIndentedString(user)).append("\n");
        sb.append("    db: ").append(toIndentedString(db)).append("\n");
        sb.append("    clearTime: ").append(toIndentedString(clearTime)).append("\n");
        sb.append("    isKeyword: ").append(toIndentedString(isKeyword)).append("\n");
        sb.append("    maxConcurrency: ").append(toIndentedString(maxConcurrency)).append("\n");
        sb.append("    retainSqlRule: ").append(toIndentedString(retainSqlRule)).append("\n");
        sb.append("    killSessionSwitch: ").append(toIndentedString(killSessionSwitch)).append("\n");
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
