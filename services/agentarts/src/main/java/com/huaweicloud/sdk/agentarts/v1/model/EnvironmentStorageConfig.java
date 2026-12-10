package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释**： 环境存储配置，控制SFSTurbo挂载、Session存储和OBS挂载。 **约束限制**： 不涉及。 **取值范围**： 不涉及。 **默认取值**： 不涉及。
 */
public class EnvironmentStorageConfig {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "sfs_turbo")

    private List<EnvironmentStorageConfigSfsTurbo> sfsTurbo = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "session_storage")

    private EnvironmentStorageConfigSessionStorage sessionStorage;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "obs_bucket")

    private List<EnvironmentStorageConfigObsBucket> obsBucket = null;

    public EnvironmentStorageConfig withSfsTurbo(List<EnvironmentStorageConfigSfsTurbo> sfsTurbo) {
        this.sfsTurbo = sfsTurbo;
        return this;
    }

    public EnvironmentStorageConfig addSfsTurboItem(EnvironmentStorageConfigSfsTurbo sfsTurboItem) {
        if (this.sfsTurbo == null) {
            this.sfsTurbo = new ArrayList<>();
        }
        this.sfsTurbo.add(sfsTurboItem);
        return this;
    }

    public EnvironmentStorageConfig withSfsTurbo(Consumer<List<EnvironmentStorageConfigSfsTurbo>> sfsTurboSetter) {
        if (this.sfsTurbo == null) {
            this.sfsTurbo = new ArrayList<>();
        }
        sfsTurboSetter.accept(this.sfsTurbo);
        return this;
    }

    /**
     * **参数解释**： SFSTurbo存储挂载配置列表。 **约束限制**： 最多支持5个SFSTurbo挂载点。 **取值范围**： 不涉及。 **默认取值**： 不涉及。
     * @return sfsTurbo
     */
    public List<EnvironmentStorageConfigSfsTurbo> getSfsTurbo() {
        return sfsTurbo;
    }

    public void setSfsTurbo(List<EnvironmentStorageConfigSfsTurbo> sfsTurbo) {
        this.sfsTurbo = sfsTurbo;
    }

    public EnvironmentStorageConfig withSessionStorage(EnvironmentStorageConfigSessionStorage sessionStorage) {
        this.sessionStorage = sessionStorage;
        return this;
    }

    public EnvironmentStorageConfig withSessionStorage(
        Consumer<EnvironmentStorageConfigSessionStorage> sessionStorageSetter) {
        if (this.sessionStorage == null) {
            this.sessionStorage = new EnvironmentStorageConfigSessionStorage();
            sessionStorageSetter.accept(this.sessionStorage);
        }

        return this;
    }

    /**
     * Get sessionStorage
     * @return sessionStorage
     */
    public EnvironmentStorageConfigSessionStorage getSessionStorage() {
        return sessionStorage;
    }

    public void setSessionStorage(EnvironmentStorageConfigSessionStorage sessionStorage) {
        this.sessionStorage = sessionStorage;
    }

    public EnvironmentStorageConfig withObsBucket(List<EnvironmentStorageConfigObsBucket> obsBucket) {
        this.obsBucket = obsBucket;
        return this;
    }

    public EnvironmentStorageConfig addObsBucketItem(EnvironmentStorageConfigObsBucket obsBucketItem) {
        if (this.obsBucket == null) {
            this.obsBucket = new ArrayList<>();
        }
        this.obsBucket.add(obsBucketItem);
        return this;
    }

    public EnvironmentStorageConfig withObsBucket(Consumer<List<EnvironmentStorageConfigObsBucket>> obsBucketSetter) {
        if (this.obsBucket == null) {
            this.obsBucket = new ArrayList<>();
        }
        obsBucketSetter.accept(this.obsBucket);
        return this;
    }

    /**
     * **参数解释**： OBS桶存储挂载配置列表。 **约束限制**： 最多支持5个OBS桶，10个挂载配置（每个桶可挂载多次）。 **取值范围**： 不涉及。 **默认取值**： 不涉及。
     * @return obsBucket
     */
    public List<EnvironmentStorageConfigObsBucket> getObsBucket() {
        return obsBucket;
    }

    public void setObsBucket(List<EnvironmentStorageConfigObsBucket> obsBucket) {
        this.obsBucket = obsBucket;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        EnvironmentStorageConfig that = (EnvironmentStorageConfig) obj;
        return Objects.equals(this.sfsTurbo, that.sfsTurbo) && Objects.equals(this.sessionStorage, that.sessionStorage)
            && Objects.equals(this.obsBucket, that.obsBucket);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sfsTurbo, sessionStorage, obsBucket);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class EnvironmentStorageConfig {\n");
        sb.append("    sfsTurbo: ").append(toIndentedString(sfsTurbo)).append("\n");
        sb.append("    sessionStorage: ").append(toIndentedString(sessionStorage)).append("\n");
        sb.append("    obsBucket: ").append(toIndentedString(obsBucket)).append("\n");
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
