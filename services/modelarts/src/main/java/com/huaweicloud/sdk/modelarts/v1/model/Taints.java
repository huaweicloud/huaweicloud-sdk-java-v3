package com.huaweicloud.sdk.modelarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.OffsetDateTime;
import java.util.Objects;

/**
 * 污点。
 */
public class Taints {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "key")

    private String key;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "value")

    private String value;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "effect")

    private String effect;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "timeAdded")

    private OffsetDateTime timeAdded;

    public Taints withKey(String key) {
        this.key = key;
        return this;
    }

    /**
     * **参数解释**：键。 **取值范围**：不涉及。
     * @return key
     */
    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public Taints withValue(String value) {
        this.value = value;
        return this;
    }

    /**
     * **参数解释**：值。 **取值范围**：不涉及。
     * @return value
     */
    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public Taints withEffect(String effect) {
        this.effect = effect;
        return this;
    }

    /**
     * **参数解释**：作用效果。 **取值范围**：不涉及。
     * @return effect
     */
    public String getEffect() {
        return effect;
    }

    public void setEffect(String effect) {
        this.effect = effect;
    }

    public Taints withTimeAdded(OffsetDateTime timeAdded) {
        this.timeAdded = timeAdded;
        return this;
    }

    /**
     * **参数解释**：添加污点的时间。
     * @return timeAdded
     */
    public OffsetDateTime getTimeAdded() {
        return timeAdded;
    }

    public void setTimeAdded(OffsetDateTime timeAdded) {
        this.timeAdded = timeAdded;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Taints that = (Taints) obj;
        return Objects.equals(this.key, that.key) && Objects.equals(this.value, that.value)
            && Objects.equals(this.effect, that.effect) && Objects.equals(this.timeAdded, that.timeAdded);
    }

    @Override
    public int hashCode() {
        return Objects.hash(key, value, effect, timeAdded);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class Taints {\n");
        sb.append("    key: ").append(toIndentedString(key)).append("\n");
        sb.append("    value: ").append(toIndentedString(value)).append("\n");
        sb.append("    effect: ").append(toIndentedString(effect)).append("\n");
        sb.append("    timeAdded: ").append(toIndentedString(timeAdded)).append("\n");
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
