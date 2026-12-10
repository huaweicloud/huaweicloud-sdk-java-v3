package com.huaweicloud.sdk.lakeformation.v1.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import com.huaweicloud.sdk.core.SdkResponse;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Response Object
 */
public class CreateDatabaseResponse extends SdkResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "catalog_name")

    private String catalogName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "database_name")

    private String databaseName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "owner")

    private String owner;

    /**
     * 所有者类型,USER-用户,GROUP-组,ROLE-角色
     */
    public static final class OwnerTypeEnum {

        /**
         * Enum USER for value: "USER"
         */
        public static final OwnerTypeEnum USER = new OwnerTypeEnum("USER");

        /**
         * Enum GROUP for value: "GROUP"
         */
        public static final OwnerTypeEnum GROUP = new OwnerTypeEnum("GROUP");

        /**
         * Enum ROLE for value: "ROLE"
         */
        public static final OwnerTypeEnum ROLE = new OwnerTypeEnum("ROLE");

        private static final Map<String, OwnerTypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, OwnerTypeEnum> createStaticFields() {
            Map<String, OwnerTypeEnum> map = new HashMap<>();
            map.put("USER", USER);
            map.put("GROUP", GROUP);
            map.put("ROLE", ROLE);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        OwnerTypeEnum(String value) {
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
        public static OwnerTypeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new OwnerTypeEnum(value));
        }

        public static OwnerTypeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof OwnerTypeEnum) {
                return this.value.equals(((OwnerTypeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "owner_type")

    private OwnerTypeEnum ownerType;

    /**
     * 所有者授权来源类型,IAM-云用户,SAML-联邦,LDAP-ld用户,LOCAL-本地用户,AGENTTENANT-委托,OTHER-其它。LakeFormation服务分为一期和二期，一期响应Body无该参数。
     */
    public static final class OwnerAuthSourceTypeEnum {

        /**
         * Enum IAM for value: "IAM"
         */
        public static final OwnerAuthSourceTypeEnum IAM = new OwnerAuthSourceTypeEnum("IAM");

        /**
         * Enum SAML for value: "SAML"
         */
        public static final OwnerAuthSourceTypeEnum SAML = new OwnerAuthSourceTypeEnum("SAML");

        /**
         * Enum LDAP for value: "LDAP"
         */
        public static final OwnerAuthSourceTypeEnum LDAP = new OwnerAuthSourceTypeEnum("LDAP");

        /**
         * Enum LOCAL for value: "LOCAL"
         */
        public static final OwnerAuthSourceTypeEnum LOCAL = new OwnerAuthSourceTypeEnum("LOCAL");

        /**
         * Enum AGENTTENANT for value: "AGENTTENANT"
         */
        public static final OwnerAuthSourceTypeEnum AGENTTENANT = new OwnerAuthSourceTypeEnum("AGENTTENANT");

        /**
         * Enum OTHER for value: "OTHER"
         */
        public static final OwnerAuthSourceTypeEnum OTHER = new OwnerAuthSourceTypeEnum("OTHER");

        private static final Map<String, OwnerAuthSourceTypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, OwnerAuthSourceTypeEnum> createStaticFields() {
            Map<String, OwnerAuthSourceTypeEnum> map = new HashMap<>();
            map.put("IAM", IAM);
            map.put("SAML", SAML);
            map.put("LDAP", LDAP);
            map.put("LOCAL", LOCAL);
            map.put("AGENTTENANT", AGENTTENANT);
            map.put("OTHER", OTHER);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        OwnerAuthSourceTypeEnum(String value) {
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
        public static OwnerAuthSourceTypeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new OwnerAuthSourceTypeEnum(value));
        }

        public static OwnerAuthSourceTypeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof OwnerAuthSourceTypeEnum) {
                return this.value.equals(((OwnerAuthSourceTypeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "owner_auth_source_type")

    private OwnerAuthSourceTypeEnum ownerAuthSourceType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "description")

    private String description;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "location")

    private String location;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "parameters")

    private Map<String, String> parameters = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "table_location_list")

    private List<String> tableLocationList = null;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "function_location_list")

    private List<String> functionLocationList = null;

    /**
     * 权限策略来源。可选值为：lakeformation、ranger、hive。
     */
    public static final class AccessPolicySourceEnum {

        /**
         * Enum LAKEFORMATION for value: "lakeformation"
         */
        public static final AccessPolicySourceEnum LAKEFORMATION = new AccessPolicySourceEnum("lakeformation");

        /**
         * Enum RANGER for value: "ranger"
         */
        public static final AccessPolicySourceEnum RANGER = new AccessPolicySourceEnum("ranger");

        /**
         * Enum HIVE for value: "hive"
         */
        public static final AccessPolicySourceEnum HIVE = new AccessPolicySourceEnum("hive");

        private static final Map<String, AccessPolicySourceEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, AccessPolicySourceEnum> createStaticFields() {
            Map<String, AccessPolicySourceEnum> map = new HashMap<>();
            map.put("lakeformation", LAKEFORMATION);
            map.put("ranger", RANGER);
            map.put("hive", HIVE);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        AccessPolicySourceEnum(String value) {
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
        public static AccessPolicySourceEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new AccessPolicySourceEnum(value));
        }

        public static AccessPolicySourceEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof AccessPolicySourceEnum) {
                return this.value.equals(((AccessPolicySourceEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "access_policy_source")

    private AccessPolicySourceEnum accessPolicySource;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "catalog_id")

    private String catalogId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "connection_name")

    private String connectionName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "data_statistic_enable")

    private Boolean dataStatisticEnable;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "database_id")

    private String databaseId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "database_status")

    private Integer databaseStatus;

    /**
     * 数据库类型：MANAGED_DATABASE内置数据库、FOREIGN_DATABASE外置数据库。
     */
    public static final class DatabaseTypeEnum {

        /**
         * Enum MANAGED_DATABASE for value: "MANAGED_DATABASE"
         */
        public static final DatabaseTypeEnum MANAGED_DATABASE = new DatabaseTypeEnum("MANAGED_DATABASE");

        /**
         * Enum FOREIGN_DATABASE for value: "FOREIGN_DATABASE"
         */
        public static final DatabaseTypeEnum FOREIGN_DATABASE = new DatabaseTypeEnum("FOREIGN_DATABASE");

        private static final Map<String, DatabaseTypeEnum> STATIC_FIELDS = createStaticFields();

        private static Map<String, DatabaseTypeEnum> createStaticFields() {
            Map<String, DatabaseTypeEnum> map = new HashMap<>();
            map.put("MANAGED_DATABASE", MANAGED_DATABASE);
            map.put("FOREIGN_DATABASE", FOREIGN_DATABASE);
            return Collections.unmodifiableMap(map);
        }

        private String value;

        DatabaseTypeEnum(String value) {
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
        public static DatabaseTypeEnum fromValue(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value)).orElse(new DatabaseTypeEnum(value));
        }

        public static DatabaseTypeEnum valueOf(String value) {
            if (value == null) {
                return null;
            }
            return java.util.Optional.ofNullable(STATIC_FIELDS.get(value))
                .orElseThrow(() -> new IllegalArgumentException("Unexpected value '" + value + "'"));
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof DatabaseTypeEnum) {
                return this.value.equals(((DatabaseTypeEnum) obj).value);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "database_type")

    private DatabaseTypeEnum databaseType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "external_database_id")

    private String externalDatabaseId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "permission_connection_name")

    private String permissionConnectionName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "update_time")

    private OffsetDateTime updateTime;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty(value = "version_id")

    private String versionId;

    public CreateDatabaseResponse withCatalogName(String catalogName) {
        this.catalogName = catalogName;
        return this;
    }

    /**
     * catalog名称
     * @return catalogName
     */
    public String getCatalogName() {
        return catalogName;
    }

    public void setCatalogName(String catalogName) {
        this.catalogName = catalogName;
    }

    public CreateDatabaseResponse withDatabaseName(String databaseName) {
        this.databaseName = databaseName;
        return this;
    }

    /**
     * 数据库名称
     * @return databaseName
     */
    public String getDatabaseName() {
        return databaseName;
    }

    public void setDatabaseName(String databaseName) {
        this.databaseName = databaseName;
    }

    public CreateDatabaseResponse withOwner(String owner) {
        this.owner = owner;
        return this;
    }

    /**
     * 数据库所有者
     * @return owner
     */
    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public CreateDatabaseResponse withOwnerType(OwnerTypeEnum ownerType) {
        this.ownerType = ownerType;
        return this;
    }

    /**
     * 所有者类型,USER-用户,GROUP-组,ROLE-角色
     * @return ownerType
     */
    public OwnerTypeEnum getOwnerType() {
        return ownerType;
    }

    public void setOwnerType(OwnerTypeEnum ownerType) {
        this.ownerType = ownerType;
    }

    public CreateDatabaseResponse withOwnerAuthSourceType(OwnerAuthSourceTypeEnum ownerAuthSourceType) {
        this.ownerAuthSourceType = ownerAuthSourceType;
        return this;
    }

    /**
     * 所有者授权来源类型,IAM-云用户,SAML-联邦,LDAP-ld用户,LOCAL-本地用户,AGENTTENANT-委托,OTHER-其它。LakeFormation服务分为一期和二期，一期响应Body无该参数。
     * @return ownerAuthSourceType
     */
    public OwnerAuthSourceTypeEnum getOwnerAuthSourceType() {
        return ownerAuthSourceType;
    }

    public void setOwnerAuthSourceType(OwnerAuthSourceTypeEnum ownerAuthSourceType) {
        this.ownerAuthSourceType = ownerAuthSourceType;
    }

    public CreateDatabaseResponse withDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * 数据库描述信息
     * @return description
     */
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public CreateDatabaseResponse withLocation(String location) {
        this.location = location;
        return this;
    }

    /**
     * 数据库路径地址。例如obs://location/uri/
     * @return location
     */
    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public CreateDatabaseResponse withParameters(Map<String, String> parameters) {
        this.parameters = parameters;
        return this;
    }

    public CreateDatabaseResponse putParametersItem(String key, String parametersItem) {
        if (this.parameters == null) {
            this.parameters = new HashMap<>();
        }
        this.parameters.put(key, parametersItem);
        return this;
    }

    public CreateDatabaseResponse withParameters(Consumer<Map<String, String>> parametersSetter) {
        if (this.parameters == null) {
            this.parameters = new HashMap<>();
        }
        parametersSetter.accept(this.parameters);
        return this;
    }

    /**
     * 参数信息
     * @return parameters
     */
    public Map<String, String> getParameters() {
        return parameters;
    }

    public void setParameters(Map<String, String> parameters) {
        this.parameters = parameters;
    }

    public CreateDatabaseResponse withTableLocationList(List<String> tableLocationList) {
        this.tableLocationList = tableLocationList;
        return this;
    }

    public CreateDatabaseResponse addTableLocationListItem(String tableLocationListItem) {
        if (this.tableLocationList == null) {
            this.tableLocationList = new ArrayList<>();
        }
        this.tableLocationList.add(tableLocationListItem);
        return this;
    }

    public CreateDatabaseResponse withTableLocationList(Consumer<List<String>> tableLocationListSetter) {
        if (this.tableLocationList == null) {
            this.tableLocationList = new ArrayList<>();
        }
        tableLocationListSetter.accept(this.tableLocationList);
        return this;
    }

    /**
     * 表路径列表。LakeFormation服务分为一期和二期，一期响应Body无该参数，二期默认为null。当值为null时，响应Body无该参数。
     * @return tableLocationList
     */
    public List<String> getTableLocationList() {
        return tableLocationList;
    }

    public void setTableLocationList(List<String> tableLocationList) {
        this.tableLocationList = tableLocationList;
    }

    public CreateDatabaseResponse withFunctionLocationList(List<String> functionLocationList) {
        this.functionLocationList = functionLocationList;
        return this;
    }

    public CreateDatabaseResponse addFunctionLocationListItem(String functionLocationListItem) {
        if (this.functionLocationList == null) {
            this.functionLocationList = new ArrayList<>();
        }
        this.functionLocationList.add(functionLocationListItem);
        return this;
    }

    public CreateDatabaseResponse withFunctionLocationList(Consumer<List<String>> functionLocationListSetter) {
        if (this.functionLocationList == null) {
            this.functionLocationList = new ArrayList<>();
        }
        functionLocationListSetter.accept(this.functionLocationList);
        return this;
    }

    /**
     * 函数路径列表。默认为null，当值为null时，响应Body无该参数。
     * @return functionLocationList
     */
    public List<String> getFunctionLocationList() {
        return functionLocationList;
    }

    public void setFunctionLocationList(List<String> functionLocationList) {
        this.functionLocationList = functionLocationList;
    }

    public CreateDatabaseResponse withAccessPolicySource(AccessPolicySourceEnum accessPolicySource) {
        this.accessPolicySource = accessPolicySource;
        return this;
    }

    /**
     * 权限策略来源。可选值为：lakeformation、ranger、hive。
     * @return accessPolicySource
     */
    public AccessPolicySourceEnum getAccessPolicySource() {
        return accessPolicySource;
    }

    public void setAccessPolicySource(AccessPolicySourceEnum accessPolicySource) {
        this.accessPolicySource = accessPolicySource;
    }

    public CreateDatabaseResponse withCatalogId(String catalogId) {
        this.catalogId = catalogId;
        return this;
    }

    /**
     * catalogID。
     * @return catalogId
     */
    public String getCatalogId() {
        return catalogId;
    }

    public void setCatalogId(String catalogId) {
        this.catalogId = catalogId;
    }

    public CreateDatabaseResponse withConnectionName(String connectionName) {
        this.connectionName = connectionName;
        return this;
    }

    /**
     * 连接名称。
     * @return connectionName
     */
    public String getConnectionName() {
        return connectionName;
    }

    public void setConnectionName(String connectionName) {
        this.connectionName = connectionName;
    }

    public CreateDatabaseResponse withDataStatisticEnable(Boolean dataStatisticEnable) {
        this.dataStatisticEnable = dataStatisticEnable;
        return this;
    }

    /**
     * 数据概况统计开关。默认状态为关，若要开启database下table的数据概况统计，需要先打开database的数据概况开关。database此开关开启后，database下所有table都会默认开启此开关
     * @return dataStatisticEnable
     */
    public Boolean getDataStatisticEnable() {
        return dataStatisticEnable;
    }

    public void setDataStatisticEnable(Boolean dataStatisticEnable) {
        this.dataStatisticEnable = dataStatisticEnable;
    }

    public CreateDatabaseResponse withDatabaseId(String databaseId) {
        this.databaseId = databaseId;
        return this;
    }

    /**
     * 数据库ID。
     * @return databaseId
     */
    public String getDatabaseId() {
        return databaseId;
    }

    public void setDatabaseId(String databaseId) {
        this.databaseId = databaseId;
    }

    public CreateDatabaseResponse withDatabaseStatus(Integer databaseStatus) {
        this.databaseStatus = databaseStatus;
        return this;
    }

    /**
     * 数据库状态：0表示正常，1表示删除中，2表示已删除，3表示恢复中，4表示清除中。
     * minimum: 0
     * maximum: 3
     * @return databaseStatus
     */
    public Integer getDatabaseStatus() {
        return databaseStatus;
    }

    public void setDatabaseStatus(Integer databaseStatus) {
        this.databaseStatus = databaseStatus;
    }

    public CreateDatabaseResponse withDatabaseType(DatabaseTypeEnum databaseType) {
        this.databaseType = databaseType;
        return this;
    }

    /**
     * 数据库类型：MANAGED_DATABASE内置数据库、FOREIGN_DATABASE外置数据库。
     * @return databaseType
     */
    public DatabaseTypeEnum getDatabaseType() {
        return databaseType;
    }

    public void setDatabaseType(DatabaseTypeEnum databaseType) {
        this.databaseType = databaseType;
    }

    public CreateDatabaseResponse withExternalDatabaseId(String externalDatabaseId) {
        this.externalDatabaseId = externalDatabaseId;
        return this;
    }

    /**
     * 用户端数据库id，创建时指定，不可修改。
     * @return externalDatabaseId
     */
    public String getExternalDatabaseId() {
        return externalDatabaseId;
    }

    public void setExternalDatabaseId(String externalDatabaseId) {
        this.externalDatabaseId = externalDatabaseId;
    }

    public CreateDatabaseResponse withPermissionConnectionName(String permissionConnectionName) {
        this.permissionConnectionName = permissionConnectionName;
        return this;
    }

    /**
     * 权限连接名称。绑定后由该权限连接代理鉴权。为空时保留原权限连接。
     * @return permissionConnectionName
     */
    public String getPermissionConnectionName() {
        return permissionConnectionName;
    }

    public void setPermissionConnectionName(String permissionConnectionName) {
        this.permissionConnectionName = permissionConnectionName;
    }

    public CreateDatabaseResponse withUpdateTime(OffsetDateTime updateTime) {
        this.updateTime = updateTime;
        return this;
    }

    /**
     * 数据库元数据最后一次修改时间。
     * @return updateTime
     */
    public OffsetDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(OffsetDateTime updateTime) {
        this.updateTime = updateTime;
    }

    public CreateDatabaseResponse withVersionId(String versionId) {
        this.versionId = versionId;
        return this;
    }

    /**
     * 版本ID
     * @return versionId
     */
    public String getVersionId() {
        return versionId;
    }

    public void setVersionId(String versionId) {
        this.versionId = versionId;
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CreateDatabaseResponse that = (CreateDatabaseResponse) obj;
        return Objects.equals(this.catalogName, that.catalogName)
            && Objects.equals(this.databaseName, that.databaseName) && Objects.equals(this.owner, that.owner)
            && Objects.equals(this.ownerType, that.ownerType)
            && Objects.equals(this.ownerAuthSourceType, that.ownerAuthSourceType)
            && Objects.equals(this.description, that.description) && Objects.equals(this.location, that.location)
            && Objects.equals(this.parameters, that.parameters)
            && Objects.equals(this.tableLocationList, that.tableLocationList)
            && Objects.equals(this.functionLocationList, that.functionLocationList)
            && Objects.equals(this.accessPolicySource, that.accessPolicySource)
            && Objects.equals(this.catalogId, that.catalogId)
            && Objects.equals(this.connectionName, that.connectionName)
            && Objects.equals(this.dataStatisticEnable, that.dataStatisticEnable)
            && Objects.equals(this.databaseId, that.databaseId)
            && Objects.equals(this.databaseStatus, that.databaseStatus)
            && Objects.equals(this.databaseType, that.databaseType)
            && Objects.equals(this.externalDatabaseId, that.externalDatabaseId)
            && Objects.equals(this.permissionConnectionName, that.permissionConnectionName)
            && Objects.equals(this.updateTime, that.updateTime) && Objects.equals(this.versionId, that.versionId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(catalogName,
            databaseName,
            owner,
            ownerType,
            ownerAuthSourceType,
            description,
            location,
            parameters,
            tableLocationList,
            functionLocationList,
            accessPolicySource,
            catalogId,
            connectionName,
            dataStatisticEnable,
            databaseId,
            databaseStatus,
            databaseType,
            externalDatabaseId,
            permissionConnectionName,
            updateTime,
            versionId);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CreateDatabaseResponse {\n");
        sb.append("    catalogName: ").append(toIndentedString(catalogName)).append("\n");
        sb.append("    databaseName: ").append(toIndentedString(databaseName)).append("\n");
        sb.append("    owner: ").append(toIndentedString(owner)).append("\n");
        sb.append("    ownerType: ").append(toIndentedString(ownerType)).append("\n");
        sb.append("    ownerAuthSourceType: ").append(toIndentedString(ownerAuthSourceType)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
        sb.append("    location: ").append(toIndentedString(location)).append("\n");
        sb.append("    parameters: ").append(toIndentedString(parameters)).append("\n");
        sb.append("    tableLocationList: ").append(toIndentedString(tableLocationList)).append("\n");
        sb.append("    functionLocationList: ").append(toIndentedString(functionLocationList)).append("\n");
        sb.append("    accessPolicySource: ").append(toIndentedString(accessPolicySource)).append("\n");
        sb.append("    catalogId: ").append(toIndentedString(catalogId)).append("\n");
        sb.append("    connectionName: ").append(toIndentedString(connectionName)).append("\n");
        sb.append("    dataStatisticEnable: ").append(toIndentedString(dataStatisticEnable)).append("\n");
        sb.append("    databaseId: ").append(toIndentedString(databaseId)).append("\n");
        sb.append("    databaseStatus: ").append(toIndentedString(databaseStatus)).append("\n");
        sb.append("    databaseType: ").append(toIndentedString(databaseType)).append("\n");
        sb.append("    externalDatabaseId: ").append(toIndentedString(externalDatabaseId)).append("\n");
        sb.append("    permissionConnectionName: ").append(toIndentedString(permissionConnectionName)).append("\n");
        sb.append("    updateTime: ").append(toIndentedString(updateTime)).append("\n");
        sb.append("    versionId: ").append(toIndentedString(versionId)).append("\n");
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
