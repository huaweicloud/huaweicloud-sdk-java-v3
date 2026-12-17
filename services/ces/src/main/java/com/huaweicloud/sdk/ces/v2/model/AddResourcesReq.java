package com.huaweicloud.sdk.ces.v2.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * AddResourcesReq
 */
public class AddResourcesReq {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "resources")

    private List<Resource> resources = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "product_resources")

    private List<ProductResource> productResources = null;

    public AddResourcesReq withResources(List<Resource> resources) {
        this.resources = resources;
        return this;
    }

    public AddResourcesReq addResourcesItem(Resource resourcesItem) {
        if (this.resources == null) {
            this.resources = new ArrayList<>();
        }
        this.resources.add(resourcesItem);
        return this;
    }

    public AddResourcesReq withResources(Consumer<List<Resource>> resourcesSetter) {
        if (this.resources == null) {
            this.resources = new ArrayList<>();
        }
        resourcesSetter.accept(this.resources);
        return this;
    }

    /**
     * **参数解释**： 当资源添加方式为手动创建、资源层级为子维度时，资源分组新增资源时只需传递新增的资源信息。 当资源分组的资源层级为子维度时，不能为空。 **约束限制**： 包含的资源数量为1到1000。 
     * @return resources
     */
    public List<Resource> getResources() {
        return resources;
    }

    public void setResources(List<Resource> resources) {
        this.resources = resources;
    }

    public AddResourcesReq withProductResources(List<ProductResource> productResources) {
        this.productResources = productResources;
        return this;
    }

    public AddResourcesReq addProductResourcesItem(ProductResource productResourcesItem) {
        if (this.productResources == null) {
            this.productResources = new ArrayList<>();
        }
        this.productResources.add(productResourcesItem);
        return this;
    }

    public AddResourcesReq withProductResources(Consumer<List<ProductResource>> productResourcesSetter) {
        if (this.productResources == null) {
            this.productResources = new ArrayList<>();
        }
        productResourcesSetter.accept(this.productResources);
        return this;
    }

    /**
     * **参数解释**： [天翼云、移动云不支持该字段。](tag:ctc,cmcc)当资源添加方式为手动创建、资源层级为云产品时，资源分组新增资源时需要将已有资源信息和新增的资源信息一起传递。 当资源分组的资源层级为云产品时，不能为空。 **约束限制**： 包含的资源数量为1到50。 
     * @return productResources
     */
    public List<ProductResource> getProductResources() {
        return productResources;
    }

    public void setProductResources(List<ProductResource> productResources) {
        this.productResources = productResources;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AddResourcesReq that = (AddResourcesReq) obj;
        return Objects.equals(this.resources, that.resources)
            && Objects.equals(this.productResources, that.productResources);
    }

    @Override
    public int hashCode() {
        return Objects.hash(resources, productResources);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class AddResourcesReq {\n");
        sb.append("    resources: ").append(toIndentedString(resources)).append("\n");
        sb.append("    productResources: ").append(toIndentedString(productResources)).append("\n");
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
