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
 * **参数解释**：增加磁盘数量请求体。 **约束限制**：instance_type 与 disk_num 必填；不支持 disk_size。 **取值范围**：见各属性说明。 **默认取值**：不涉及。
 */
public class AddClusterDiskRequestBody {

    /**
     * **参数解释**：增加磁盘的节点类型。 **约束限制**：必填；当前仅 StarRocks 集群支持增加磁盘，只能指定 backend。 **取值范围**：backend。 **默认取值**：不涉及。
     */
    public static final class InstanceTypeEnum {

        /**
         * Enum BACKEND for value: "backend"
         */
        public static final InstanceTypeEnum BACKEND = new InstanceTypeEnum("backend");

        private static final Map<String, InstanceTypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, InstanceTypeEnum> createStaticFields() {
            Map<String, InstanceTypeEnum> map = new HashMap<>();
            map.put("backend", BACKEND);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        InstanceTypeEnum(String value) {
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
        public static InstanceTypeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new InstanceTypeEnum(value));
        }

        public static InstanceTypeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof InstanceTypeEnum) {
                return this.value.equals(((InstanceTypeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "instance_type")

    private InstanceTypeEnum instanceType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "disk_num")

    private Integer diskNum;

    public AddClusterDiskRequestBody withInstanceType(InstanceTypeEnum instanceType) {
        this.instanceType = instanceType;
        return this;
    }

    /**
     * **参数解释**：增加磁盘的节点类型。 **约束限制**：必填；当前仅 StarRocks 集群支持增加磁盘，只能指定 backend。 **取值范围**：backend。 **默认取值**：不涉及。
     * @return instanceType
     */
    public InstanceTypeEnum getInstanceType() {
        return instanceType;
    }

    public void setInstanceType(InstanceTypeEnum instanceType) {
        this.instanceType = instanceType;
    }

    public AddClusterDiskRequestBody withDiskNum(Integer diskNum) {
        this.diskNum = diskNum;
        return this;
    }

    /**
     * **参数解释**：增加后的磁盘总数。 **约束限制**：必填，必须大于当前磁盘数；单节点磁盘总数不超过 10 块，且新增磁盘数量不能超过账号云硬盘配额的可用量。 **取值范围**：1-10，实际取值受当前磁盘数与云硬盘配额约束。 **默认取值**：不涉及。
     * minimum: 1
     * maximum: 10
     * @return diskNum
     */
    public Integer getDiskNum() {
        return diskNum;
    }

    public void setDiskNum(Integer diskNum) {
        this.diskNum = diskNum;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AddClusterDiskRequestBody that = (AddClusterDiskRequestBody) obj;
        return Objects.equals(this.instanceType, that.instanceType) && Objects.equals(this.diskNum, that.diskNum);
    }

    @Override
    public int hashCode() {
        return Objects.hash(instanceType, diskNum);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class AddClusterDiskRequestBody {\n");
        sb.append("    instanceType: ").append(toIndentedString(instanceType)).append("\n");
        sb.append("    diskNum: ").append(toIndentedString(diskNum)).append("\n");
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
