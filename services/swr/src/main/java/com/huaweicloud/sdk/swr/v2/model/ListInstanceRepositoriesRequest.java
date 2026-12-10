package com.huaweicloud.sdk.swr.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Request Object
 */
public class ListInstanceRepositoriesRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "instance_id")

    private String instanceId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "offset")

    private Integer offset;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "limit")

    private Integer limit;

    /**
     * 排序字段，支持created_at、updated_at，默认为created_at
     */
    public static final class OrderColumnEnum {

        /**
         * Enum CREATED_AT for value: "created_at"
         */
        public static final OrderColumnEnum CREATED_AT = new OrderColumnEnum("created_at");

        /**
         * Enum UPDATED_AT for value: "updated_at"
         */
        public static final OrderColumnEnum UPDATED_AT = new OrderColumnEnum("updated_at");

        private static final Map<String, OrderColumnEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, OrderColumnEnum> createStaticFields() {
            Map<String, OrderColumnEnum> map = new HashMap<>();
            map.put("created_at", CREATED_AT);
            map.put("updated_at", UPDATED_AT);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        OrderColumnEnum(String value) {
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
        public static OrderColumnEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new OrderColumnEnum(value));
        }

        public static OrderColumnEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof OrderColumnEnum) {
                return this.value.equals(((OrderColumnEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "order_column")

    private OrderColumnEnum orderColumn;

    /**
     * 排序方式，支持desc、asc，默认desc
     */
    public static final class OrderTypeEnum {

        /**
         * Enum DESC for value: "desc"
         */
        public static final OrderTypeEnum DESC = new OrderTypeEnum("desc");

        /**
         * Enum ASC for value: "asc"
         */
        public static final OrderTypeEnum ASC = new OrderTypeEnum("asc");

        private static final Map<String, OrderTypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, OrderTypeEnum> createStaticFields() {
            Map<String, OrderTypeEnum> map = new HashMap<>();
            map.put("desc", DESC);
            map.put("asc", ASC);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        OrderTypeEnum(String value) {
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
        public static OrderTypeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new OrderTypeEnum(value));
        }

        public static OrderTypeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof OrderTypeEnum) {
                return this.value.equals(((OrderTypeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "order_type")

    private OrderTypeEnum orderType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "namespace_id")

    private Integer namespaceId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "name")

    private String name;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "with_tag")

    private Boolean withTag;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "tags")

    private String tags;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "namespace_ids")

    private String namespaceIds;

    public ListInstanceRepositoriesRequest withInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    /**
     * 企业仓库实例ID
     * @return instanceId
     */
    public String getInstanceId() {
        return instanceId;
    }

    public void setInstanceId(String instanceId) {
        this.instanceId = instanceId;
    }

    public ListInstanceRepositoriesRequest withOffset(Integer offset) {
        this.offset = offset;
        return this;
    }

    /**
     * 起始索引，默认值为0。**注意：offset和limit参数需要配套使用，offset必须为0或者为limit的倍数。**
     * @return offset
     */
    public Integer getOffset() {
        return offset;
    }

    public void setOffset(Integer offset) {
        this.offset = offset;
    }

    public ListInstanceRepositoriesRequest withLimit(Integer limit) {
        this.limit = limit;
        return this;
    }

    /**
     * 返回条数，默认为10，最大值为100。**注意：offset和limit参数需要配套使用，offset必须为0或者为limit的倍数。**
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

    public ListInstanceRepositoriesRequest withOrderColumn(OrderColumnEnum orderColumn) {
        this.orderColumn = orderColumn;
        return this;
    }

    /**
     * 排序字段，支持created_at、updated_at，默认为created_at
     * @return orderColumn
     */
    public OrderColumnEnum getOrderColumn() {
        return orderColumn;
    }

    public void setOrderColumn(OrderColumnEnum orderColumn) {
        this.orderColumn = orderColumn;
    }

    public ListInstanceRepositoriesRequest withOrderType(OrderTypeEnum orderType) {
        this.orderType = orderType;
        return this;
    }

    /**
     * 排序方式，支持desc、asc，默认desc
     * @return orderType
     */
    public OrderTypeEnum getOrderType() {
        return orderType;
    }

    public void setOrderType(OrderTypeEnum orderType) {
        this.orderType = orderType;
    }

    public ListInstanceRepositoriesRequest withNamespaceId(Integer namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    /**
     * 所属命名空间ID
     * @return namespaceId
     */
    public Integer getNamespaceId() {
        return namespaceId;
    }

    public void setNamespaceId(Integer namespaceId) {
        this.namespaceId = namespaceId;
    }

    public ListInstanceRepositoriesRequest withName(String name) {
        this.name = name;
        return this;
    }

    /**
     * 根据仓库名称或命名空间名称进行模糊查询
     * @return name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ListInstanceRepositoriesRequest withWithTag(Boolean withTag) {
        this.withTag = withTag;
        return this;
    }

    /**
     * 是否返回仓库的标签
     * @return withTag
     */
    public Boolean getWithTag() {
        return withTag;
    }

    public void setWithTag(Boolean withTag) {
        this.withTag = withTag;
    }

    public ListInstanceRepositoriesRequest withTags(String tags) {
        this.tags = tags;
        return this;
    }

    /**
     * 根据标签过滤，多个标签以英文逗号隔开，最多支持20个标签同时过滤查询。格式为key1=value1,key2=value2。如果标签的key/value值中有特殊字符=，请先把 = 替换成 %3D 再进行请求。注意：使用curl命令请求，需要把 = 替换成 %253D(即 %3D 的 %25 被编码为 %25)再次请求。
     * @return tags
     */
    public String getTags() {
        return tags;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }

    public ListInstanceRepositoriesRequest withNamespaceIds(String namespaceIds) {
        this.namespaceIds = namespaceIds;
        return this;
    }

    /**
     * 支持按多个所属命名空间ID过滤，多个ID之间用英文逗号分隔。注意：namespace_id与namespace_ids不支持同时传参。
     * @return namespaceIds
     */
    public String getNamespaceIds() {
        return namespaceIds;
    }

    public void setNamespaceIds(String namespaceIds) {
        this.namespaceIds = namespaceIds;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ListInstanceRepositoriesRequest that = (ListInstanceRepositoriesRequest) obj;
        return Objects.equals(this.instanceId, that.instanceId) && Objects.equals(this.offset, that.offset)
            && Objects.equals(this.limit, that.limit) && Objects.equals(this.orderColumn, that.orderColumn)
            && Objects.equals(this.orderType, that.orderType) && Objects.equals(this.namespaceId, that.namespaceId)
            && Objects.equals(this.name, that.name) && Objects.equals(this.withTag, that.withTag)
            && Objects.equals(this.tags, that.tags) && Objects.equals(this.namespaceIds, that.namespaceIds);
    }

    @Override
    public int hashCode() {
        return Objects
            .hash(instanceId, offset, limit, orderColumn, orderType, namespaceId, name, withTag, tags, namespaceIds);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ListInstanceRepositoriesRequest {\n");
        sb.append("    instanceId: ").append(toIndentedString(instanceId)).append("\n");
        sb.append("    offset: ").append(toIndentedString(offset)).append("\n");
        sb.append("    limit: ").append(toIndentedString(limit)).append("\n");
        sb.append("    orderColumn: ").append(toIndentedString(orderColumn)).append("\n");
        sb.append("    orderType: ").append(toIndentedString(orderType)).append("\n");
        sb.append("    namespaceId: ").append(toIndentedString(namespaceId)).append("\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    withTag: ").append(toIndentedString(withTag)).append("\n");
        sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
        sb.append("    namespaceIds: ").append(toIndentedString(namespaceIds)).append("\n");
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
