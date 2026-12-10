package com.huaweicloud.sdk.swr.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Platform
 */
public class Platform {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "architecture")

    private String architecture;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "os")

    private String os;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "os.version")

    private String osVersion;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "os.features")

    private List<String> osFeatures = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "variant")

    private String variant;

    public Platform withArchitecture(String architecture) {
        this.architecture = architecture;
        return this;
    }

    /**
     * 制品适用的CPU架构。
     * @return architecture
     */
    public String getArchitecture() {
        return architecture;
    }

    public void setArchitecture(String architecture) {
        this.architecture = architecture;
    }

    public Platform withOs(String os) {
        this.os = os;
        return this;
    }

    /**
     * 制品适用的操作系统。
     * @return os
     */
    public String getOs() {
        return os;
    }

    public void setOs(String os) {
        this.os = os;
    }

    public Platform withOsVersion(String osVersion) {
        this.osVersion = osVersion;
        return this;
    }

    /**
     * 制品适用的操作系统版本。
     * @return osVersion
     */
    public String getOsVersion() {
        return osVersion;
    }

    public void setOsVersion(String osVersion) {
        this.osVersion = osVersion;
    }

    public Platform withOsFeatures(List<String> osFeatures) {
        this.osFeatures = osFeatures;
        return this;
    }

    public Platform addOsFeaturesItem(String osFeaturesItem) {
        if (this.osFeatures == null) {
            this.osFeatures = new ArrayList<>();
        }
        this.osFeatures.add(osFeaturesItem);
        return this;
    }

    public Platform withOsFeatures(Consumer<List<String>> osFeaturesSetter) {
        if (this.osFeatures == null) {
            this.osFeatures = new ArrayList<>();
        }
        osFeaturesSetter.accept(this.osFeatures);
        return this;
    }

    /**
     * 制品适用的操作系统特性。
     * @return osFeatures
     */
    public List<String> getOsFeatures() {
        return osFeatures;
    }

    public void setOsFeatures(List<String> osFeatures) {
        this.osFeatures = osFeatures;
    }

    public Platform withVariant(String variant) {
        this.variant = variant;
        return this;
    }

    /**
     * 同一系列 CPU 下的细分型号，例如 Intel i5-13400、i5-13600 属于同代不同 variant。
     * @return variant
     */
    public String getVariant() {
        return variant;
    }

    public void setVariant(String variant) {
        this.variant = variant;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Platform that = (Platform) obj;
        return Objects.equals(this.architecture, that.architecture) && Objects.equals(this.os, that.os)
            && Objects.equals(this.osVersion, that.osVersion) && Objects.equals(this.osFeatures, that.osFeatures)
            && Objects.equals(this.variant, that.variant);
    }

    @Override
    public int hashCode() {
        return Objects.hash(architecture, os, osVersion, osFeatures, variant);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class Platform {\n");
        sb.append("    architecture: ").append(toIndentedString(architecture)).append("\n");
        sb.append("    os: ").append(toIndentedString(os)).append("\n");
        sb.append("    osVersion: ").append(toIndentedString(osVersion)).append("\n");
        sb.append("    osFeatures: ").append(toIndentedString(osFeatures)).append("\n");
        sb.append("    variant: ").append(toIndentedString(variant)).append("\n");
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
