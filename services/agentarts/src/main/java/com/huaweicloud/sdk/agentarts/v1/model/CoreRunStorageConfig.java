package com.huaweicloud.sdk.agentarts.v1.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * **参数解释**: 运行时存储配置，支持挂载SFS Turbo存储类型。
 */
public class CoreRunStorageConfig {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "sfs_turbo")

    private List<CoreRunSfsTurboStorageConfig> sfsTurbo = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "obs_bucket")

    private List<CoreRunObsBucketStorageConfig> obsBucket = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "session_storage")

    private CoreRunSessionStorageConfig sessionStorage;

    public CoreRunStorageConfig withSfsTurbo(List<CoreRunSfsTurboStorageConfig> sfsTurbo) {
        this.sfsTurbo = sfsTurbo;
        return this;
    }

    public CoreRunStorageConfig addSfsTurboItem(CoreRunSfsTurboStorageConfig sfsTurboItem) {
        if (this.sfsTurbo == null) {
            this.sfsTurbo = new ArrayList<>();
        }
        this.sfsTurbo.add(sfsTurboItem);
        return this;
    }

    public CoreRunStorageConfig withSfsTurbo(Consumer<List<CoreRunSfsTurboStorageConfig>> sfsTurboSetter) {
        if (this.sfsTurbo == null) {
            this.sfsTurbo = new ArrayList<>();
        }
        sfsTurboSetter.accept(this.sfsTurbo);
        return this;
    }

    /**
     * **参数解释**: SFS Turbo存储挂载配置列表。
     * @return sfsTurbo
     */
    public List<CoreRunSfsTurboStorageConfig> getSfsTurbo() {
        return sfsTurbo;
    }

    public void setSfsTurbo(List<CoreRunSfsTurboStorageConfig> sfsTurbo) {
        this.sfsTurbo = sfsTurbo;
    }

    public CoreRunStorageConfig withObsBucket(List<CoreRunObsBucketStorageConfig> obsBucket) {
        this.obsBucket = obsBucket;
        return this;
    }

    public CoreRunStorageConfig addObsBucketItem(CoreRunObsBucketStorageConfig obsBucketItem) {
        if (this.obsBucket == null) {
            this.obsBucket = new ArrayList<>();
        }
        this.obsBucket.add(obsBucketItem);
        return this;
    }

    public CoreRunStorageConfig withObsBucket(Consumer<List<CoreRunObsBucketStorageConfig>> obsBucketSetter) {
        if (this.obsBucket == null) {
            this.obsBucket = new ArrayList<>();
        }
        obsBucketSetter.accept(this.obsBucket);
        return this;
    }

    /**
     * **参数解释**: OBS桶存储挂载配置列表。 **约束限制**: 最多支持5个OBS桶，10个挂载配置（每个桶可挂载多次）。 **取值范围**: 不涉及。 **默认取值**: 不涉及。
     * @return obsBucket
     */
    public List<CoreRunObsBucketStorageConfig> getObsBucket() {
        return obsBucket;
    }

    public void setObsBucket(List<CoreRunObsBucketStorageConfig> obsBucket) {
        this.obsBucket = obsBucket;
    }

    public CoreRunStorageConfig withSessionStorage(CoreRunSessionStorageConfig sessionStorage) {
        this.sessionStorage = sessionStorage;
        return this;
    }

    public CoreRunStorageConfig withSessionStorage(Consumer<CoreRunSessionStorageConfig> sessionStorageSetter) {
        if (this.sessionStorage == null) {
            this.sessionStorage = new CoreRunSessionStorageConfig();
            sessionStorageSetter.accept(this.sessionStorage);
        }

        return this;
    }

    /**
     * Get sessionStorage
     * @return sessionStorage
     */
    public CoreRunSessionStorageConfig getSessionStorage() {
        return sessionStorage;
    }

    public void setSessionStorage(CoreRunSessionStorageConfig sessionStorage) {
        this.sessionStorage = sessionStorage;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CoreRunStorageConfig that = (CoreRunStorageConfig) obj;
        return Objects.equals(this.sfsTurbo, that.sfsTurbo) && Objects.equals(this.obsBucket, that.obsBucket)
            && Objects.equals(this.sessionStorage, that.sessionStorage);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sfsTurbo, obsBucket, sessionStorage);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CoreRunStorageConfig {\n");
        sb.append("    sfsTurbo: ").append(toIndentedString(sfsTurbo)).append("\n");
        sb.append("    obsBucket: ").append(toIndentedString(obsBucket)).append("\n");
        sb.append("    sessionStorage: ").append(toIndentedString(sessionStorage)).append("\n");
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
