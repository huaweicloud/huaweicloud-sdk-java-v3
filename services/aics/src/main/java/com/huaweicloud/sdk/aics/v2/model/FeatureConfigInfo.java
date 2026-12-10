package com.huaweicloud.sdk.aics.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * 特性配置信息
 */
public class FeatureConfigInfo {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "id")

    private String id;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "service")

    private String service;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "domain_id")

    private String domainId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "feature")

    private String feature;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "switch")

    private Boolean _switch;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "type")

    private String type;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "value")

    private String value;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "description")

    private String description;

    public FeatureConfigInfo withId(String id) {
        this.id = id;
        return this;
    }

    /**
     * **参数解释**: 特性配置ID。 **取值范围**: 不涉及 
     * @return id
     */
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public FeatureConfigInfo withService(String service) {
        this.service = service;
        return this;
    }

    /**
     * **参数解释**: 服务名称。 **取值范围**:  - AICS 
     * @return service
     */
    public String getService() {
        return service;
    }

    public void setService(String service) {
        this.service = service;
    }

    public FeatureConfigInfo withDomainId(String domainId) {
        this.domainId = domainId;
        return this;
    }

    /**
     * **参数解释**: 租户Domain ID。 **取值范围**: 不涉及 
     * @return domainId
     */
    public String getDomainId() {
        return domainId;
    }

    public void setDomainId(String domainId) {
        this.domainId = domainId;
    }

    public FeatureConfigInfo withFeature(String feature) {
        this.feature = feature;
        return this;
    }

    /**
     * **参数解释**: 特性配置名称。 **取值范围**: 不涉及 
     * @return feature
     */
    public String getFeature() {
        return feature;
    }

    public void setFeature(String feature) {
        this.feature = feature;
    }

    public FeatureConfigInfo withSwitch(Boolean _switch) {
        this._switch = _switch;
        return this;
    }

    /**
     * **参数解释**: 特性配置的开关。 **取值范围**:  - true - false 
     * @return _switch
     */
    public Boolean getSwitch() {
        return _switch;
    }

    public void setSwitch(Boolean _switch) {
        this._switch = _switch;
    }

    public FeatureConfigInfo withType(String type) {
        this.type = type;
        return this;
    }

    /**
     * **参数解释**:  特性配置取值类型。 **取值范围**:    - BOOL  - INT  - LIST  - VARCHAR 
     * @return type
     */
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public FeatureConfigInfo withValue(String value) {
        this.value = value;
        return this;
    }

    /**
     * **参数解释**:  特性配置取值。 **取值范围**: 不涉及 
     * @return value
     */
    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public FeatureConfigInfo withDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * **参数解释**:  特性配置描述。 **取值范围**: 不涉及 
     * @return description
     */
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        FeatureConfigInfo that = (FeatureConfigInfo) obj;
        return Objects.equals(this.id, that.id) && Objects.equals(this.service, that.service)
            && Objects.equals(this.domainId, that.domainId) && Objects.equals(this.feature, that.feature)
            && Objects.equals(this._switch, that._switch) && Objects.equals(this.type, that.type)
            && Objects.equals(this.value, that.value) && Objects.equals(this.description, that.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, service, domainId, feature, _switch, type, value, description);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class FeatureConfigInfo {\n");
        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    service: ").append(toIndentedString(service)).append("\n");
        sb.append("    domainId: ").append(toIndentedString(domainId)).append("\n");
        sb.append("    feature: ").append(toIndentedString(feature)).append("\n");
        sb.append("    _switch: ").append(toIndentedString(_switch)).append("\n");
        sb.append("    type: ").append(toIndentedString(type)).append("\n");
        sb.append("    value: ").append(toIndentedString(value)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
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
