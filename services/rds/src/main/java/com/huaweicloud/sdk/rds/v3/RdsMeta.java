package com.huaweicloud.sdk.rds.v3;

import com.huaweicloud.sdk.core.TypeCasts;
import com.huaweicloud.sdk.core.http.FieldExistence;
import com.huaweicloud.sdk.core.http.HttpMethod;
import com.huaweicloud.sdk.core.http.HttpRequestDef;
import com.huaweicloud.sdk.core.http.LocationType;
import com.huaweicloud.sdk.rds.v3.model.AddCopyDatabaseRequestBody;
import com.huaweicloud.sdk.rds.v3.model.AddLogConfigResponseBody;
import com.huaweicloud.sdk.rds.v3.model.AddMsdtcRequestBody;
import com.huaweicloud.sdk.rds.v3.model.AddPostgresqlHbaConfRequest;
import com.huaweicloud.sdk.rds.v3.model.AddPostgresqlHbaConfResponse;
import com.huaweicloud.sdk.rds.v3.model.AllowDbPrivilegeRequest;
import com.huaweicloud.sdk.rds.v3.model.AllowDbPrivilegeResponse;
import com.huaweicloud.sdk.rds.v3.model.AllowDbUserPrivilegeRequest;
import com.huaweicloud.sdk.rds.v3.model.AllowDbUserPrivilegeResponse;
import com.huaweicloud.sdk.rds.v3.model.AllowSqlserverDbUserPrivilegeRequest;
import com.huaweicloud.sdk.rds.v3.model.AllowSqlserverDbUserPrivilegeResponse;
import com.huaweicloud.sdk.rds.v3.model.ApplyConfigurationAsyncRequest;
import com.huaweicloud.sdk.rds.v3.model.ApplyConfigurationAsyncResponse;
import com.huaweicloud.sdk.rds.v3.model.ApplyConfigurationRequest;
import com.huaweicloud.sdk.rds.v3.model.AttachEipRequest;
import com.huaweicloud.sdk.rds.v3.model.AttachEipResponse;
import com.huaweicloud.sdk.rds.v3.model.BatchAddMsdtcsRequest;
import com.huaweicloud.sdk.rds.v3.model.BatchAddMsdtcsResponse;
import com.huaweicloud.sdk.rds.v3.model.BatchDeleteBackupRequestBody;
import com.huaweicloud.sdk.rds.v3.model.BatchDeleteInstanceRequest;
import com.huaweicloud.sdk.rds.v3.model.BatchDeleteInstanceResponse;
import com.huaweicloud.sdk.rds.v3.model.BatchDeleteManualBackupRequest;
import com.huaweicloud.sdk.rds.v3.model.BatchDeleteManualBackupResponse;
import com.huaweicloud.sdk.rds.v3.model.BatchExecuteEventsRequest;
import com.huaweicloud.sdk.rds.v3.model.BatchExecuteEventsResponse;
import com.huaweicloud.sdk.rds.v3.model.BatchModifyPublicationRequest;
import com.huaweicloud.sdk.rds.v3.model.BatchModifyPublicationResponse;
import com.huaweicloud.sdk.rds.v3.model.BatchModifyPublicationsRequestBody;
import com.huaweicloud.sdk.rds.v3.model.BatchModifySubscriptionRequest;
import com.huaweicloud.sdk.rds.v3.model.BatchModifySubscriptionResponse;
import com.huaweicloud.sdk.rds.v3.model.BatchResizeFlavorRequest;
import com.huaweicloud.sdk.rds.v3.model.BatchResizeFlavorRequestBody;
import com.huaweicloud.sdk.rds.v3.model.BatchResizeFlavorResponse;
import com.huaweicloud.sdk.rds.v3.model.BatchRestoreDatabaseRequest;
import com.huaweicloud.sdk.rds.v3.model.BatchRestoreDatabaseResponse;
import com.huaweicloud.sdk.rds.v3.model.BatchRestorePostgreSqlTablesRequest;
import com.huaweicloud.sdk.rds.v3.model.BatchRestorePostgreSqlTablesResponse;
import com.huaweicloud.sdk.rds.v3.model.BatchShutdownInsReq;
import com.huaweicloud.sdk.rds.v3.model.BatchStopInstanceRequest;
import com.huaweicloud.sdk.rds.v3.model.BatchStopInstanceResponse;
import com.huaweicloud.sdk.rds.v3.model.BatchTagActionAddRequestBody;
import com.huaweicloud.sdk.rds.v3.model.BatchTagActionDelRequestBody;
import com.huaweicloud.sdk.rds.v3.model.BatchTagAddActionRequest;
import com.huaweicloud.sdk.rds.v3.model.BatchTagAddActionResponse;
import com.huaweicloud.sdk.rds.v3.model.BatchTagDelActionRequest;
import com.huaweicloud.sdk.rds.v3.model.BatchTagDelActionResponse;
import com.huaweicloud.sdk.rds.v3.model.BatchUpgradeInstancesRequest;
import com.huaweicloud.sdk.rds.v3.model.BatchUpgradeInstancesResponse;
import com.huaweicloud.sdk.rds.v3.model.BatchUpgradeRequestBody;
import com.huaweicloud.sdk.rds.v3.model.BindEipRequest;
import com.huaweicloud.sdk.rds.v3.model.BinlogClearPolicyRequestBody;
import com.huaweicloud.sdk.rds.v3.model.ChangeBackupConfigRequest;
import com.huaweicloud.sdk.rds.v3.model.ChangeBackupConfigResponse;
import com.huaweicloud.sdk.rds.v3.model.ChangeFailoverModeRequest;
import com.huaweicloud.sdk.rds.v3.model.ChangeFailoverModeResponse;
import com.huaweicloud.sdk.rds.v3.model.ChangeFailoverStrategyRequest;
import com.huaweicloud.sdk.rds.v3.model.ChangeFailoverStrategyResponse;
import com.huaweicloud.sdk.rds.v3.model.ChangeOpsWindowRequest;
import com.huaweicloud.sdk.rds.v3.model.ChangeOpsWindowResponse;
import com.huaweicloud.sdk.rds.v3.model.ChangeProxyScaleRequest;
import com.huaweicloud.sdk.rds.v3.model.ChangeProxyScaleResponse;
import com.huaweicloud.sdk.rds.v3.model.ChangeTheDelayThresholdRequest;
import com.huaweicloud.sdk.rds.v3.model.ChangeTheDelayThresholdResponse;
import com.huaweicloud.sdk.rds.v3.model.ChangingTheDelayThresholdRequestBody;
import com.huaweicloud.sdk.rds.v3.model.CheckInstanceForUpgradeRequest;
import com.huaweicloud.sdk.rds.v3.model.CheckInstanceForUpgradeResponse;
import com.huaweicloud.sdk.rds.v3.model.CheckWeakPasswordRequest;
import com.huaweicloud.sdk.rds.v3.model.CheckWeakpwdRequest;
import com.huaweicloud.sdk.rds.v3.model.CheckWeakpwdResponse;
import com.huaweicloud.sdk.rds.v3.model.CloseAutoSqlLimitingRequest;
import com.huaweicloud.sdk.rds.v3.model.CloseAutoSqlLimitingResponse;
import com.huaweicloud.sdk.rds.v3.model.CollectInstanceStatisticRequest;
import com.huaweicloud.sdk.rds.v3.model.CollectInstanceStatisticResponse;
import com.huaweicloud.sdk.rds.v3.model.CollectPublicationMonitorRequest;
import com.huaweicloud.sdk.rds.v3.model.CollectPublicationMonitorResponse;
import com.huaweicloud.sdk.rds.v3.model.CollectSubscriptionMonitorRequest;
import com.huaweicloud.sdk.rds.v3.model.CollectSubscriptionMonitorResponse;
import com.huaweicloud.sdk.rds.v3.model.CompareConfigurationRequest;
import com.huaweicloud.sdk.rds.v3.model.CompareConfigurationRequestBody;
import com.huaweicloud.sdk.rds.v3.model.CompareConfigurationResponse;
import com.huaweicloud.sdk.rds.v3.model.ConfigurationCopyRequestBody;
import com.huaweicloud.sdk.rds.v3.model.ConfigurationForCreation;
import com.huaweicloud.sdk.rds.v3.model.ConfigurationForUpdate;
import com.huaweicloud.sdk.rds.v3.model.CopyConfigurationRequest;
import com.huaweicloud.sdk.rds.v3.model.CopyConfigurationResponse;
import com.huaweicloud.sdk.rds.v3.model.CopyDatabaseRequest;
import com.huaweicloud.sdk.rds.v3.model.CopyDatabaseResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateBinlogMergeRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateBinlogMergeRequestBody;
import com.huaweicloud.sdk.rds.v3.model.CreateBinlogMergeResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateConfigurationRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateConfigurationResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateDatabaseRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateDatabaseResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateDbUserRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateDbUserResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateDiskSpaceDiagnosisRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateDiskSpaceDiagnosisRequestBody;
import com.huaweicloud.sdk.rds.v3.model.CreateDiskSpaceDiagnosisResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateDistributionRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateDistributionRequestBody;
import com.huaweicloud.sdk.rds.v3.model.CreateDistributionResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateDnsNameRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateDnsNameRequestBody;
import com.huaweicloud.sdk.rds.v3.model.CreateDnsNameResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateDrsJobTaskRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateDrsJobTaskResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateDrsTaskReq;
import com.huaweicloud.sdk.rds.v3.model.CreateInstanceIam5Request;
import com.huaweicloud.sdk.rds.v3.model.CreateInstanceIam5Response;
import com.huaweicloud.sdk.rds.v3.model.CreateInstanceRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateInstanceResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateIntelligentKillSessionRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateIntelligentKillSessionResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateJobScheduleRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateJobScheduleRequestBody;
import com.huaweicloud.sdk.rds.v3.model.CreateJobScheduleResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateManualBackupRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateManualBackupRequestBody;
import com.huaweicloud.sdk.rds.v3.model.CreateManualBackupResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateMysqlMultiProxyRequest;
import com.huaweicloud.sdk.rds.v3.model.CreatePostgresqlDatabaseRequest;
import com.huaweicloud.sdk.rds.v3.model.CreatePostgresqlDatabaseResponse;
import com.huaweicloud.sdk.rds.v3.model.CreatePostgresqlDatabaseSchemaRequest;
import com.huaweicloud.sdk.rds.v3.model.CreatePostgresqlDatabaseSchemaResponse;
import com.huaweicloud.sdk.rds.v3.model.CreatePostgresqlDbUserRequest;
import com.huaweicloud.sdk.rds.v3.model.CreatePostgresqlDbUserResponse;
import com.huaweicloud.sdk.rds.v3.model.CreatePostgresqlExtensionRequest;
import com.huaweicloud.sdk.rds.v3.model.CreatePostgresqlExtensionResponse;
import com.huaweicloud.sdk.rds.v3.model.CreatePublicationRequest;
import com.huaweicloud.sdk.rds.v3.model.CreatePublicationResponse;
import com.huaweicloud.sdk.rds.v3.model.CreatePublicationsRequestBody;
import com.huaweicloud.sdk.rds.v3.model.CreateRdSforMySqlProxyRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateRdSforMySqlProxyResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateRebuildSlaveRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateRebuildSlaveResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateRestoreInstanceRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateRestoreInstanceRequestBody;
import com.huaweicloud.sdk.rds.v3.model.CreateRestoreInstanceResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateSqlLimitRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateSqlLimitResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateSqlLimitRuleReqV3;
import com.huaweicloud.sdk.rds.v3.model.CreateSqlserverDatabaseRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateSqlserverDatabaseResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateSqlserverDbUserRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateSqlserverDbUserResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateSubscriptionRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateSubscriptionRequestBody;
import com.huaweicloud.sdk.rds.v3.model.CreateSubscriptionResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateSupabaseApplicationRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateSupabaseApplicationRequestBody;
import com.huaweicloud.sdk.rds.v3.model.CreateSupabaseApplicationResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateXelLogDownloadRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateXelLogDownloadRequestBody;
import com.huaweicloud.sdk.rds.v3.model.CreateXelLogDownloadResponse;
import com.huaweicloud.sdk.rds.v3.model.CustomerCreateInstanceReq;
import com.huaweicloud.sdk.rds.v3.model.CustomerModifyAutoEnlargePolicyReq;
import com.huaweicloud.sdk.rds.v3.model.CustomerModifyAutoUpgradePolicyReq;
import com.huaweicloud.sdk.rds.v3.model.CustomerUpgradeDatabaseVersionReq;
import com.huaweicloud.sdk.rds.v3.model.CustomerUpgradeDatabaseVersionReqNew;
import com.huaweicloud.sdk.rds.v3.model.CustomerUpgradeMajorVersionReq;
import com.huaweicloud.sdk.rds.v3.model.DataIpRequest;
import com.huaweicloud.sdk.rds.v3.model.DatabaseForCreation;
import com.huaweicloud.sdk.rds.v3.model.DatabaseUserRoleRequest;
import com.huaweicloud.sdk.rds.v3.model.DbUserPrivilegeRequest;
import com.huaweicloud.sdk.rds.v3.model.DbUserPwdRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteBackupSelectionRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteBackupSelectionRequestBody;
import com.huaweicloud.sdk.rds.v3.model.DeleteBackupSelectionResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteBinlogMergeRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteBinlogMergeRequestBody;
import com.huaweicloud.sdk.rds.v3.model.DeleteBinlogMergeResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteConfigurationRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteConfigurationResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteDatabaseRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteDatabaseResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteDbUserRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteDbUserResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteDisasterRecoveryRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteDisasterRecoveryRequestBody;
import com.huaweicloud.sdk.rds.v3.model.DeleteDisasterRecoveryResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteDistributionRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteDistributionResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteInstanceRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteInstanceResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteJobRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteJobResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteJobScheduleRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteJobScheduleResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteLogConfigResponseBody;
import com.huaweicloud.sdk.rds.v3.model.DeleteLogLtsConfigsRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteLogLtsConfigsResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteManualBackupRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteManualBackupResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteMsdtcLocalHostRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteMsdtcLocalHostRequestBody;
import com.huaweicloud.sdk.rds.v3.model.DeleteMsdtcLocalHostResponse;
import com.huaweicloud.sdk.rds.v3.model.DeletePostgresqlDatabaseRequest;
import com.huaweicloud.sdk.rds.v3.model.DeletePostgresqlDatabaseResponse;
import com.huaweicloud.sdk.rds.v3.model.DeletePostgresqlDbUserRequest;
import com.huaweicloud.sdk.rds.v3.model.DeletePostgresqlDbUserResponse;
import com.huaweicloud.sdk.rds.v3.model.DeletePostgresqlExtensionRequest;
import com.huaweicloud.sdk.rds.v3.model.DeletePostgresqlExtensionResponse;
import com.huaweicloud.sdk.rds.v3.model.DeletePostgresqlHbaConfRequest;
import com.huaweicloud.sdk.rds.v3.model.DeletePostgresqlHbaConfResponse;
import com.huaweicloud.sdk.rds.v3.model.DeletePublicationRequest;
import com.huaweicloud.sdk.rds.v3.model.DeletePublicationRequestBody;
import com.huaweicloud.sdk.rds.v3.model.DeletePublicationResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteRdSforMySqlProxyRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteRdSforMySqlProxyResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteSqlLimitRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteSqlLimitResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteSqlLimitRuleReqV3;
import com.huaweicloud.sdk.rds.v3.model.DeleteSqlserverDatabaseExRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteSqlserverDatabaseExResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteSqlserverDatabaseRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteSqlserverDatabaseResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteSqlserverDbUserRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteSqlserverDbUserResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteSubscriptionRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteSubscriptionRequestBody;
import com.huaweicloud.sdk.rds.v3.model.DeleteSubscriptionResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteSupabaseApplicationRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteSupabaseApplicationResponse;
import com.huaweicloud.sdk.rds.v3.model.DownloadErrorlogRequest;
import com.huaweicloud.sdk.rds.v3.model.DownloadErrorlogResponse;
import com.huaweicloud.sdk.rds.v3.model.DownloadSlowlogRequest;
import com.huaweicloud.sdk.rds.v3.model.DownloadSlowlogResponse;
import com.huaweicloud.sdk.rds.v3.model.DropDatabaseV3Req;
import com.huaweicloud.sdk.rds.v3.model.EnableConfigurationRequest;
import com.huaweicloud.sdk.rds.v3.model.EnableConfigurationResponse;
import com.huaweicloud.sdk.rds.v3.model.EnlargeVolumeRequestBody;
import com.huaweicloud.sdk.rds.v3.model.ErrorlogForLtsRequest;
import com.huaweicloud.sdk.rds.v3.model.ExecuteOptimizeTableSpaceRequest;
import com.huaweicloud.sdk.rds.v3.model.ExecuteOptimizeTableSpaceRequestBody;
import com.huaweicloud.sdk.rds.v3.model.ExecuteOptimizeTableSpaceResponse;
import com.huaweicloud.sdk.rds.v3.model.ExecutePrivilegeDatabaseUserRoleRequest;
import com.huaweicloud.sdk.rds.v3.model.ExecutePrivilegeDatabaseUserRoleResponse;
import com.huaweicloud.sdk.rds.v3.model.ExecuteRevokeDatabaseUserRoleRequest;
import com.huaweicloud.sdk.rds.v3.model.ExecuteRevokeDatabaseUserRoleResponse;
import com.huaweicloud.sdk.rds.v3.model.ExtensionRequest;
import com.huaweicloud.sdk.rds.v3.model.FailoverModeRequest;
import com.huaweicloud.sdk.rds.v3.model.FailoverRequest;
import com.huaweicloud.sdk.rds.v3.model.FailoverStrategyRequest;
import com.huaweicloud.sdk.rds.v3.model.FollowerMigrateRequest;
import com.huaweicloud.sdk.rds.v3.model.GenerateAuditlogDownloadLinkRequest;
import com.huaweicloud.sdk.rds.v3.model.GetAvailableVpcsRequest;
import com.huaweicloud.sdk.rds.v3.model.GetAvailableVpcsResponse;
import com.huaweicloud.sdk.rds.v3.model.GetInstancesNoIndexTablesRequest;
import com.huaweicloud.sdk.rds.v3.model.GetInstancesNoIndexTablesResponse;
import com.huaweicloud.sdk.rds.v3.model.GetInstancesOpsMetricNamesRequest;
import com.huaweicloud.sdk.rds.v3.model.GetInstancesOpsMetricNamesResponse;
import com.huaweicloud.sdk.rds.v3.model.GetInstancesOpsResourceUsageRequest;
import com.huaweicloud.sdk.rds.v3.model.GetInstancesOpsResourceUsageResponse;
import com.huaweicloud.sdk.rds.v3.model.GrantRequest;
import com.huaweicloud.sdk.rds.v3.model.InstanceRequest;
import com.huaweicloud.sdk.rds.v3.model.InstanceRestartRequsetBody;
import com.huaweicloud.sdk.rds.v3.model.IntelligentKillSessionReq;
import com.huaweicloud.sdk.rds.v3.model.ListAiApplicationsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListAiApplicationsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListApiVersionNewRequest;
import com.huaweicloud.sdk.rds.v3.model.ListApiVersionNewResponse;
import com.huaweicloud.sdk.rds.v3.model.ListApiVersionRequest;
import com.huaweicloud.sdk.rds.v3.model.ListApiVersionResponse;
import com.huaweicloud.sdk.rds.v3.model.ListAuditlogsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListAuditlogsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListAuthorizedDatabasesRequest;
import com.huaweicloud.sdk.rds.v3.model.ListAuthorizedDatabasesResponse;
import com.huaweicloud.sdk.rds.v3.model.ListAuthorizedDbUsersRequest;
import com.huaweicloud.sdk.rds.v3.model.ListAuthorizedDbUsersResponse;
import com.huaweicloud.sdk.rds.v3.model.ListAuthorizedSqlserverDbUsersRequest;
import com.huaweicloud.sdk.rds.v3.model.ListAuthorizedSqlserverDbUsersResponse;
import com.huaweicloud.sdk.rds.v3.model.ListAutoScalingHistoryRequest;
import com.huaweicloud.sdk.rds.v3.model.ListAutoScalingHistoryResponse;
import com.huaweicloud.sdk.rds.v3.model.ListAutoScalingPolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.ListAutoScalingPolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.ListAvailableManagementIpCidrRequest;
import com.huaweicloud.sdk.rds.v3.model.ListAvailableManagementIpCidrResponse;
import com.huaweicloud.sdk.rds.v3.model.ListBackupTransfersRequest;
import com.huaweicloud.sdk.rds.v3.model.ListBackupTransfersResponse;
import com.huaweicloud.sdk.rds.v3.model.ListBackupsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListBackupsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListBusinessPartnersRequest;
import com.huaweicloud.sdk.rds.v3.model.ListBusinessPartnersResponse;
import com.huaweicloud.sdk.rds.v3.model.ListCollationsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListCollationsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListComputeResourceRequest;
import com.huaweicloud.sdk.rds.v3.model.ListComputeResourceResponse;
import com.huaweicloud.sdk.rds.v3.model.ListConfigurationApplyHistoriesRequest;
import com.huaweicloud.sdk.rds.v3.model.ListConfigurationApplyHistoriesResponse;
import com.huaweicloud.sdk.rds.v3.model.ListConfigurationsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListConfigurationsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListDatabaseUserRoleRequest;
import com.huaweicloud.sdk.rds.v3.model.ListDatabaseUserRoleResponse;
import com.huaweicloud.sdk.rds.v3.model.ListDatabasesRequest;
import com.huaweicloud.sdk.rds.v3.model.ListDatabasesResponse;
import com.huaweicloud.sdk.rds.v3.model.ListDatastoresRequest;
import com.huaweicloud.sdk.rds.v3.model.ListDatastoresResponse;
import com.huaweicloud.sdk.rds.v3.model.ListDbAgentJobHistoryStepsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListDbAgentJobHistoryStepsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListDbAgentJobHistorysRequest;
import com.huaweicloud.sdk.rds.v3.model.ListDbAgentJobHistorysResponse;
import com.huaweicloud.sdk.rds.v3.model.ListDbAgentJobsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListDbAgentJobsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListDbUsersRequest;
import com.huaweicloud.sdk.rds.v3.model.ListDbUsersResponse;
import com.huaweicloud.sdk.rds.v3.model.ListDistributionRequest;
import com.huaweicloud.sdk.rds.v3.model.ListDistributionResponse;
import com.huaweicloud.sdk.rds.v3.model.ListDistributorInstancesRequest;
import com.huaweicloud.sdk.rds.v3.model.ListDistributorInstancesResponse;
import com.huaweicloud.sdk.rds.v3.model.ListDrInfosRequest;
import com.huaweicloud.sdk.rds.v3.model.ListDrInfosResponse;
import com.huaweicloud.sdk.rds.v3.model.ListDrRelationsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListDrRelationsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListEngineFlavorsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListEngineFlavorsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListErrorLogsNewRequest;
import com.huaweicloud.sdk.rds.v3.model.ListErrorLogsNewResponse;
import com.huaweicloud.sdk.rds.v3.model.ListErrorLogsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListErrorLogsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListErrorlogForLtsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListErrorlogForLtsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListFlavorsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListFlavorsResizeRequest;
import com.huaweicloud.sdk.rds.v3.model.ListFlavorsResizeResponse;
import com.huaweicloud.sdk.rds.v3.model.ListFlavorsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListHistoryDatabaseRequest;
import com.huaweicloud.sdk.rds.v3.model.ListHistoryDatabaseResponse;
import com.huaweicloud.sdk.rds.v3.model.ListHistorySessionsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListHistorySessionsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListHistoryTopSqlsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListHistoryTopSqlsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListHistoryWaitEventsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListHistoryWaitEventsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListInspectionHistoriesRequest;
import com.huaweicloud.sdk.rds.v3.model.ListInspectionHistoriesResponse;
import com.huaweicloud.sdk.rds.v3.model.ListInstanceAllProxyVersionRequest;
import com.huaweicloud.sdk.rds.v3.model.ListInstanceAllProxyVersionResponse;
import com.huaweicloud.sdk.rds.v3.model.ListInstanceBackupSummaryRequest;
import com.huaweicloud.sdk.rds.v3.model.ListInstanceBackupSummaryResponse;
import com.huaweicloud.sdk.rds.v3.model.ListInstanceDiagnosisRequest;
import com.huaweicloud.sdk.rds.v3.model.ListInstanceDiagnosisResponse;
import com.huaweicloud.sdk.rds.v3.model.ListInstanceParamHistoriesRequest;
import com.huaweicloud.sdk.rds.v3.model.ListInstanceParamHistoriesResponse;
import com.huaweicloud.sdk.rds.v3.model.ListInstanceTagsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListInstanceTagsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListInstancesConfigurationsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListInstancesConfigurationsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListInstancesInfoDiagnosisRequest;
import com.huaweicloud.sdk.rds.v3.model.ListInstancesInfoDiagnosisResponse;
import com.huaweicloud.sdk.rds.v3.model.ListInstancesRequest;
import com.huaweicloud.sdk.rds.v3.model.ListInstancesResourceMetricsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListInstancesResourceMetricsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListInstancesResponse;
import com.huaweicloud.sdk.rds.v3.model.ListInstancesSupportFastRestoreRequest;
import com.huaweicloud.sdk.rds.v3.model.ListInstancesSupportFastRestoreRequestBody;
import com.huaweicloud.sdk.rds.v3.model.ListInstancesSupportFastRestoreResponse;
import com.huaweicloud.sdk.rds.v3.model.ListJobInfoDetailRequest;
import com.huaweicloud.sdk.rds.v3.model.ListJobInfoDetailResponse;
import com.huaweicloud.sdk.rds.v3.model.ListJobInfoRequest;
import com.huaweicloud.sdk.rds.v3.model.ListJobInfoResponse;
import com.huaweicloud.sdk.rds.v3.model.ListJobSchedulesRequest;
import com.huaweicloud.sdk.rds.v3.model.ListJobSchedulesResponse;
import com.huaweicloud.sdk.rds.v3.model.ListLogLtsConfigsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListLogLtsConfigsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListMajorVersionFeatureRequest;
import com.huaweicloud.sdk.rds.v3.model.ListMajorVersionFeatureResponse;
import com.huaweicloud.sdk.rds.v3.model.ListMarketplaceEngineProductsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListMarketplaceEngineProductsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListMsdtcHostsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListMsdtcHostsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListOffSiteBackupsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListOffSiteBackupsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListOffSiteInstancesRequest;
import com.huaweicloud.sdk.rds.v3.model.ListOffSiteInstancesResponse;
import com.huaweicloud.sdk.rds.v3.model.ListOffSiteRestoreTimesRequest;
import com.huaweicloud.sdk.rds.v3.model.ListOffSiteRestoreTimesResponse;
import com.huaweicloud.sdk.rds.v3.model.ListOperateRecordRequest;
import com.huaweicloud.sdk.rds.v3.model.ListOperateRecordRequestBody;
import com.huaweicloud.sdk.rds.v3.model.ListOperateRecordResponse;
import com.huaweicloud.sdk.rds.v3.model.ListPackLogInfosRequest;
import com.huaweicloud.sdk.rds.v3.model.ListPackLogInfosResponse;
import com.huaweicloud.sdk.rds.v3.model.ListPostgresqlDatabaseSchemasRequest;
import com.huaweicloud.sdk.rds.v3.model.ListPostgresqlDatabaseSchemasResponse;
import com.huaweicloud.sdk.rds.v3.model.ListPostgresqlDatabasesRequest;
import com.huaweicloud.sdk.rds.v3.model.ListPostgresqlDatabasesResponse;
import com.huaweicloud.sdk.rds.v3.model.ListPostgresqlDbUserPaginatedRequest;
import com.huaweicloud.sdk.rds.v3.model.ListPostgresqlDbUserPaginatedResponse;
import com.huaweicloud.sdk.rds.v3.model.ListPostgresqlExtensionRequest;
import com.huaweicloud.sdk.rds.v3.model.ListPostgresqlExtensionResponse;
import com.huaweicloud.sdk.rds.v3.model.ListPostgresqlHbaInfoHistoryRequest;
import com.huaweicloud.sdk.rds.v3.model.ListPostgresqlHbaInfoHistoryResponse;
import com.huaweicloud.sdk.rds.v3.model.ListPostgresqlHbaInfoRequest;
import com.huaweicloud.sdk.rds.v3.model.ListPostgresqlHbaInfoResponse;
import com.huaweicloud.sdk.rds.v3.model.ListPostgresqlListHistoryTablesRequest;
import com.huaweicloud.sdk.rds.v3.model.ListPostgresqlListHistoryTablesResponse;
import com.huaweicloud.sdk.rds.v3.model.ListPredefinedTagRequest;
import com.huaweicloud.sdk.rds.v3.model.ListPredefinedTagResponse;
import com.huaweicloud.sdk.rds.v3.model.ListProjectTagsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListProjectTagsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListPublications4SubscriptionRequest;
import com.huaweicloud.sdk.rds.v3.model.ListPublications4SubscriptionRequestBody;
import com.huaweicloud.sdk.rds.v3.model.ListPublications4SubscriptionResponse;
import com.huaweicloud.sdk.rds.v3.model.ListPublicationsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListPublicationsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListRdSforMySqlProxyRequest;
import com.huaweicloud.sdk.rds.v3.model.ListRdSforMySqlProxyResponse;
import com.huaweicloud.sdk.rds.v3.model.ListRdSforMysqlProxyFlavorsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListRdSforMysqlProxyFlavorsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListReadOnlyReplayDatabaseRequest;
import com.huaweicloud.sdk.rds.v3.model.ListReadOnlyReplayDatabaseResponse;
import com.huaweicloud.sdk.rds.v3.model.ListRecycleInstancesRequest;
import com.huaweicloud.sdk.rds.v3.model.ListRecycleInstancesResponse;
import com.huaweicloud.sdk.rds.v3.model.ListRemoteDbRequest;
import com.huaweicloud.sdk.rds.v3.model.ListRemoteDbRequestBody;
import com.huaweicloud.sdk.rds.v3.model.ListRemoteDbResponse;
import com.huaweicloud.sdk.rds.v3.model.ListReplicationErrorsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListReplicationErrorsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListReplicationProfilesRequest;
import com.huaweicloud.sdk.rds.v3.model.ListReplicationProfilesResponse;
import com.huaweicloud.sdk.rds.v3.model.ListRestoreTimesRequest;
import com.huaweicloud.sdk.rds.v3.model.ListRestoreTimesResponse;
import com.huaweicloud.sdk.rds.v3.model.ListRetainBackupsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListRetainBackupsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListScheduleEventsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListScheduleEventsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListScheduleTasksRequest;
import com.huaweicloud.sdk.rds.v3.model.ListScheduleTasksResponse;
import com.huaweicloud.sdk.rds.v3.model.ListShareBackupsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListShareBackupsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListSimplifiedInstancesRequest;
import com.huaweicloud.sdk.rds.v3.model.ListSimplifiedInstancesResponse;
import com.huaweicloud.sdk.rds.v3.model.ListSlowLogFileRequest;
import com.huaweicloud.sdk.rds.v3.model.ListSlowLogFileResponse;
import com.huaweicloud.sdk.rds.v3.model.ListSlowLogStatisticsForLtsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListSlowLogStatisticsForLtsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListSlowLogsNewRequest;
import com.huaweicloud.sdk.rds.v3.model.ListSlowLogsNewResponse;
import com.huaweicloud.sdk.rds.v3.model.ListSlowLogsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListSlowLogsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListSlowlogForLtsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListSlowlogForLtsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListSlowlogStatisticsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListSlowlogStatisticsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListSmallVersionRequest;
import com.huaweicloud.sdk.rds.v3.model.ListSmallVersionResponse;
import com.huaweicloud.sdk.rds.v3.model.ListSparseBackupPolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.ListSparseBackupPolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.ListSqlLimitRequest;
import com.huaweicloud.sdk.rds.v3.model.ListSqlLimitResponse;
import com.huaweicloud.sdk.rds.v3.model.ListSqlStatisticsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListSqlStatisticsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListSqlserverDatabasesRequest;
import com.huaweicloud.sdk.rds.v3.model.ListSqlserverDatabasesResponse;
import com.huaweicloud.sdk.rds.v3.model.ListSqlserverDbUsersRequest;
import com.huaweicloud.sdk.rds.v3.model.ListSqlserverDbUsersResponse;
import com.huaweicloud.sdk.rds.v3.model.ListSslCertDownloadLinkRequest;
import com.huaweicloud.sdk.rds.v3.model.ListSslCertDownloadLinkResponse;
import com.huaweicloud.sdk.rds.v3.model.ListStorageTypesRequest;
import com.huaweicloud.sdk.rds.v3.model.ListStorageTypesResponse;
import com.huaweicloud.sdk.rds.v3.model.ListSubscriberInstancesRequest;
import com.huaweicloud.sdk.rds.v3.model.ListSubscriberInstancesResponse;
import com.huaweicloud.sdk.rds.v3.model.ListSubscriptionsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListSubscriptionsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListSupabaseApplicationApiKeysRequest;
import com.huaweicloud.sdk.rds.v3.model.ListSupabaseApplicationApiKeysResponse;
import com.huaweicloud.sdk.rds.v3.model.ListSupabaseApplicationFlavorsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListSupabaseApplicationFlavorsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListTasksRequest;
import com.huaweicloud.sdk.rds.v3.model.ListTasksResponse;
import com.huaweicloud.sdk.rds.v3.model.ListTopSqlsRequest;
import com.huaweicloud.sdk.rds.v3.model.ListTopSqlsResponse;
import com.huaweicloud.sdk.rds.v3.model.ListUpdateBackupEnhancePolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.ListUpdateBackupEnhancePolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.ListUpgradeHistoriesRequest;
import com.huaweicloud.sdk.rds.v3.model.ListUpgradeHistoriesResponse;
import com.huaweicloud.sdk.rds.v3.model.ListVolumeInfoRequest;
import com.huaweicloud.sdk.rds.v3.model.ListVolumeInfoResponse;
import com.huaweicloud.sdk.rds.v3.model.ListXellogFilesRequest;
import com.huaweicloud.sdk.rds.v3.model.ListXellogFilesResponse;
import com.huaweicloud.sdk.rds.v3.model.LogReplayDatabaseReq;
import com.huaweicloud.sdk.rds.v3.model.MigrateFollowerRequest;
import com.huaweicloud.sdk.rds.v3.model.MigrateFollowerResponse;
import com.huaweicloud.sdk.rds.v3.model.ModifiyInstanceNameRequest;
import com.huaweicloud.sdk.rds.v3.model.ModifyCollationRequest;
import com.huaweicloud.sdk.rds.v3.model.ModifyCollationRequestBody;
import com.huaweicloud.sdk.rds.v3.model.ModifyCollationResponse;
import com.huaweicloud.sdk.rds.v3.model.ModifyDbAgentJobRequest;
import com.huaweicloud.sdk.rds.v3.model.ModifyDbAgentJobRequestBody;
import com.huaweicloud.sdk.rds.v3.model.ModifyDbAgentJobResponse;
import com.huaweicloud.sdk.rds.v3.model.ModifyDnsNameRequestBody;
import com.huaweicloud.sdk.rds.v3.model.ModifyJobScheduleRequest;
import com.huaweicloud.sdk.rds.v3.model.ModifyJobScheduleRequestBody;
import com.huaweicloud.sdk.rds.v3.model.ModifyJobScheduleResponse;
import com.huaweicloud.sdk.rds.v3.model.ModifyMySqlProxyRouteModeRequest;
import com.huaweicloud.sdk.rds.v3.model.ModifyNewBackupEncryptRequest;
import com.huaweicloud.sdk.rds.v3.model.ModifyNewBackupEncryptRequestBody;
import com.huaweicloud.sdk.rds.v3.model.ModifyNewBackupEncryptResponse;
import com.huaweicloud.sdk.rds.v3.model.ModifyParamRequest;
import com.huaweicloud.sdk.rds.v3.model.ModifyPostgresqlHbaConfRequest;
import com.huaweicloud.sdk.rds.v3.model.ModifyPostgresqlHbaConfResponse;
import com.huaweicloud.sdk.rds.v3.model.ModifyProxyWeightRequest;
import com.huaweicloud.sdk.rds.v3.model.ModifyPublicationRequest;
import com.huaweicloud.sdk.rds.v3.model.ModifyPublicationResponse;
import com.huaweicloud.sdk.rds.v3.model.ModifyPublicationsRequestBody;
import com.huaweicloud.sdk.rds.v3.model.ModifyRdSforMySqlProxyRouteModeRequest;
import com.huaweicloud.sdk.rds.v3.model.ModifyRdSforMySqlProxyRouteModeResponse;
import com.huaweicloud.sdk.rds.v3.model.ModifySubscriptionsRequestBody;
import com.huaweicloud.sdk.rds.v3.model.ModifySupabaseApplicationAuthConfigRequest;
import com.huaweicloud.sdk.rds.v3.model.ModifySupabaseApplicationAuthConfigRequestBody;
import com.huaweicloud.sdk.rds.v3.model.ModifySupabaseApplicationAuthConfigResponse;
import com.huaweicloud.sdk.rds.v3.model.ModifySupabaseApplicationPasswordRequest;
import com.huaweicloud.sdk.rds.v3.model.ModifySupabaseApplicationPasswordRequestBody;
import com.huaweicloud.sdk.rds.v3.model.ModifySupabaseApplicationPasswordResponse;
import com.huaweicloud.sdk.rds.v3.model.ModifySupabaseApplicationStorageRequest;
import com.huaweicloud.sdk.rds.v3.model.ModifySupabaseApplicationStorageRequestBody;
import com.huaweicloud.sdk.rds.v3.model.ModifySupabaseApplicationStorageResponse;
import com.huaweicloud.sdk.rds.v3.model.MultipleDeleteInsReq;
import com.huaweicloud.sdk.rds.v3.model.MysqlReadOnlySwitch;
import com.huaweicloud.sdk.rds.v3.model.NotifyReplaceNodeRequest;
import com.huaweicloud.sdk.rds.v3.model.NotifyReplaceNodeResponse;
import com.huaweicloud.sdk.rds.v3.model.OpenAutoSqlLimitingRequest;
import com.huaweicloud.sdk.rds.v3.model.OpenAutoSqlLimitingResponse;
import com.huaweicloud.sdk.rds.v3.model.OpenProxyRequest;
import com.huaweicloud.sdk.rds.v3.model.OperateEventReq;
import com.huaweicloud.sdk.rds.v3.model.OpsWindowRequest;
import com.huaweicloud.sdk.rds.v3.model.PostgreSQLHistoryDatabaseRequest;
import com.huaweicloud.sdk.rds.v3.model.PostgreSQLHistoryTableRequest;
import com.huaweicloud.sdk.rds.v3.model.PostgreSQLRestoreDatabaseRequest;
import com.huaweicloud.sdk.rds.v3.model.PostgreSQLRestoreTableRequest;
import com.huaweicloud.sdk.rds.v3.model.PostgresqlDatabaseForCreation;
import com.huaweicloud.sdk.rds.v3.model.PostgresqlDatabaseSchemaReq;
import com.huaweicloud.sdk.rds.v3.model.PostgresqlGrantRequest;
import com.huaweicloud.sdk.rds.v3.model.PostgresqlHbaConf;
import com.huaweicloud.sdk.rds.v3.model.PostgresqlHbaHistory;
import com.huaweicloud.sdk.rds.v3.model.PostgresqlPreCheckUpgradeMajorVersionReq;
import com.huaweicloud.sdk.rds.v3.model.PostgresqlUserForCreation;
import com.huaweicloud.sdk.rds.v3.model.PwdResetRequest;
import com.huaweicloud.sdk.rds.v3.model.QueryAutoSqlLimitingRequest;
import com.huaweicloud.sdk.rds.v3.model.QueryAutoSqlLimitingResponse;
import com.huaweicloud.sdk.rds.v3.model.QueryDRInfoRequest;
import com.huaweicloud.sdk.rds.v3.model.QueryNewBackupEncryptionRequest;
import com.huaweicloud.sdk.rds.v3.model.QueryNewBackupEncryptionResponse;
import com.huaweicloud.sdk.rds.v3.model.RdsDBFaultPolicyReq;
import com.huaweicloud.sdk.rds.v3.model.RdsUpgradePrecheckV3Req;
import com.huaweicloud.sdk.rds.v3.model.RecyclePolicyRequestBody;
import com.huaweicloud.sdk.rds.v3.model.ReduceVolumeRequestBody;
import com.huaweicloud.sdk.rds.v3.model.RefreshPublicationSnapshotRequest;
import com.huaweicloud.sdk.rds.v3.model.RefreshPublicationSnapshotResponse;
import com.huaweicloud.sdk.rds.v3.model.RefreshSubscriptionRequest;
import com.huaweicloud.sdk.rds.v3.model.RefreshSubscriptionResponse;
import com.huaweicloud.sdk.rds.v3.model.ReplaceNodeRequest;
import com.huaweicloud.sdk.rds.v3.model.ResetConfigurationRequest;
import com.huaweicloud.sdk.rds.v3.model.ResetConfigurationResponse;
import com.huaweicloud.sdk.rds.v3.model.ResetPwdRequest;
import com.huaweicloud.sdk.rds.v3.model.ResetPwdResponse;
import com.huaweicloud.sdk.rds.v3.model.ResetSupabaseApplicationApiKeyRequest;
import com.huaweicloud.sdk.rds.v3.model.ResetSupabaseApplicationApiKeyResponse;
import com.huaweicloud.sdk.rds.v3.model.ResetViewSqlStatisticsRequest;
import com.huaweicloud.sdk.rds.v3.model.ResetViewSqlStatisticsResponse;
import com.huaweicloud.sdk.rds.v3.model.ResizeFlavorRequest;
import com.huaweicloud.sdk.rds.v3.model.RestartDbAgentJobRequest;
import com.huaweicloud.sdk.rds.v3.model.RestartDbAgentJobResponse;
import com.huaweicloud.sdk.rds.v3.model.RestartSupabaseApplicationRequest;
import com.huaweicloud.sdk.rds.v3.model.RestartSupabaseApplicationResponse;
import com.huaweicloud.sdk.rds.v3.model.RestoreExistInstanceRequest;
import com.huaweicloud.sdk.rds.v3.model.RestoreExistInstanceResponse;
import com.huaweicloud.sdk.rds.v3.model.RestoreExistingInstanceRequestBody;
import com.huaweicloud.sdk.rds.v3.model.RestoreLogReplayDatabaseRequest;
import com.huaweicloud.sdk.rds.v3.model.RestoreLogReplayDatabaseResponse;
import com.huaweicloud.sdk.rds.v3.model.RestoreTablesNewRequest;
import com.huaweicloud.sdk.rds.v3.model.RestoreTablesNewRequestBody;
import com.huaweicloud.sdk.rds.v3.model.RestoreTablesNewResponse;
import com.huaweicloud.sdk.rds.v3.model.RestoreTablesRequest;
import com.huaweicloud.sdk.rds.v3.model.RestoreTablesRequestBody;
import com.huaweicloud.sdk.rds.v3.model.RestoreTablesResponse;
import com.huaweicloud.sdk.rds.v3.model.RestoreToExistingInstanceRequest;
import com.huaweicloud.sdk.rds.v3.model.RestoreToExistingInstanceRequestBody;
import com.huaweicloud.sdk.rds.v3.model.RestoreToExistingInstanceResponse;
import com.huaweicloud.sdk.rds.v3.model.RevokePostgresqlDbPrivilegeRequest;
import com.huaweicloud.sdk.rds.v3.model.RevokePostgresqlDbPrivilegeRequestBody;
import com.huaweicloud.sdk.rds.v3.model.RevokePostgresqlDbPrivilegeResponse;
import com.huaweicloud.sdk.rds.v3.model.RevokeRequest;
import com.huaweicloud.sdk.rds.v3.model.RevokeRequestBody;
import com.huaweicloud.sdk.rds.v3.model.RevokeResponse;
import com.huaweicloud.sdk.rds.v3.model.RevokeSqlserverDbUserPrivilegeRequest;
import com.huaweicloud.sdk.rds.v3.model.RevokeSqlserverDbUserPrivilegeResponse;
import com.huaweicloud.sdk.rds.v3.model.RotateAuditLogRequest;
import com.huaweicloud.sdk.rds.v3.model.RotateAuditLogRequestBody;
import com.huaweicloud.sdk.rds.v3.model.RotateAuditLogResponse;
import com.huaweicloud.sdk.rds.v3.model.ScaleProxyRequestBody;
import com.huaweicloud.sdk.rds.v3.model.SearchQueryScaleComputeFlavorsRequest;
import com.huaweicloud.sdk.rds.v3.model.SearchQueryScaleComputeFlavorsResponse;
import com.huaweicloud.sdk.rds.v3.model.SearchQueryScaleFlavorsRequest;
import com.huaweicloud.sdk.rds.v3.model.SearchQueryScaleFlavorsResponse;
import com.huaweicloud.sdk.rds.v3.model.SecondMonitor;
import com.huaweicloud.sdk.rds.v3.model.SecurityGroupRequest;
import com.huaweicloud.sdk.rds.v3.model.SetAuditlogPolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.SetAuditlogPolicyRequestBody;
import com.huaweicloud.sdk.rds.v3.model.SetAuditlogPolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.SetAutoEnlargePolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.SetAutoEnlargePolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.SetAutoScalingPolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.SetAutoScalingPolicyRequestBody;
import com.huaweicloud.sdk.rds.v3.model.SetAutoScalingPolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.SetAutoUpgradePolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.SetAutoUpgradePolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.SetBackupPolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.SetBackupPolicyRequestBody;
import com.huaweicloud.sdk.rds.v3.model.SetBackupPolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.SetBackupRetainPolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.SetBackupRetainPolicyRequestBody;
import com.huaweicloud.sdk.rds.v3.model.SetBackupRetainPolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.SetBinlogClearPolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.SetBinlogClearPolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.SetConfigurationRequestBody;
import com.huaweicloud.sdk.rds.v3.model.SetDatabaseUserPrivilegeReqV3;
import com.huaweicloud.sdk.rds.v3.model.SetDatabaseUserPrivilegeRequest;
import com.huaweicloud.sdk.rds.v3.model.SetDatabaseUserPrivilegeResponse;
import com.huaweicloud.sdk.rds.v3.model.SetDbUserPwdRequest;
import com.huaweicloud.sdk.rds.v3.model.SetDbUserPwdResponse;
import com.huaweicloud.sdk.rds.v3.model.SetHostPrivilegeRequestV3;
import com.huaweicloud.sdk.rds.v3.model.SetInstancesDbShrinkRequest;
import com.huaweicloud.sdk.rds.v3.model.SetInstancesDbShrinkResponse;
import com.huaweicloud.sdk.rds.v3.model.SetInstancesNewDbShrinkRequest;
import com.huaweicloud.sdk.rds.v3.model.SetInstancesNewDbShrinkResponse;
import com.huaweicloud.sdk.rds.v3.model.SetInstancesProxyRestartRequest;
import com.huaweicloud.sdk.rds.v3.model.SetInstancesProxyRestartResponse;
import com.huaweicloud.sdk.rds.v3.model.SetLogLtsConfigsRequest;
import com.huaweicloud.sdk.rds.v3.model.SetLogLtsConfigsResponse;
import com.huaweicloud.sdk.rds.v3.model.SetOffSiteBackupPolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.SetOffSiteBackupPolicyRequestBody;
import com.huaweicloud.sdk.rds.v3.model.SetOffSiteBackupPolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.SetPostgresqlDbUserPwdRequest;
import com.huaweicloud.sdk.rds.v3.model.SetPostgresqlDbUserPwdResponse;
import com.huaweicloud.sdk.rds.v3.model.SetRdsDBFaultPolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.SetRdsDBFaultPolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.SetReadOnlySwitchRequest;
import com.huaweicloud.sdk.rds.v3.model.SetReadOnlySwitchResponse;
import com.huaweicloud.sdk.rds.v3.model.SetSecondLevelMonitorRequest;
import com.huaweicloud.sdk.rds.v3.model.SetSecondLevelMonitorResponse;
import com.huaweicloud.sdk.rds.v3.model.SetSecurityGroupRequest;
import com.huaweicloud.sdk.rds.v3.model.SetSecurityGroupResponse;
import com.huaweicloud.sdk.rds.v3.model.SetSensitiveSlowLogRequest;
import com.huaweicloud.sdk.rds.v3.model.SetSensitiveSlowLogResponse;
import com.huaweicloud.sdk.rds.v3.model.SetTransferPolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.SetTransferPolicyRequestBody;
import com.huaweicloud.sdk.rds.v3.model.SetTransferPolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowAgencyPolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowAgencyPolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowApiVersionRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowApiVersionResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowAuditlogDownloadLinkRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowAuditlogDownloadLinkResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowAuditlogPolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowAuditlogPolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowAutoCesAlarmRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowAutoCesAlarmResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowAutoEnlargePolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowAutoEnlargePolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowAutoUpgradePolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowAutoUpgradePolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowAvailableBuildDrInstanceRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowAvailableBuildDrInstanceResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowAvailableCorsVpcsRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowAvailableCorsVpcsResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowAvailableVersionRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowAvailableVersionResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowBackupConfigRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowBackupConfigResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowBackupDownloadLinkRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowBackupDownloadLinkResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowBackupPolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowBackupPolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowBackupRetainPolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowBackupRetainPolicyRequestBody;
import com.huaweicloud.sdk.rds.v3.model.ShowBackupRetainPolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowBackupUsageAlarmConfigRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowBackupUsageAlarmConfigResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowBackupUsageExceededInstancesRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowBackupUsageExceededInstancesResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowBackupUsageRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowBackupUsageResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowBinlogClearPolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowBinlogClearPolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowConfigurationRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowConfigurationResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowDatabaseLevelDatabaseRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowDatabaseLevelDatabaseResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowDiskSpaceDiagnosisRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowDiskSpaceDiagnosisResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowDnsNameRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowDnsNameResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowDomainNameRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowDomainNameResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowDrReplicaStatusRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowDrReplicaStatusResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowDrsJobNameRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowDrsJobNameResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowHistorySessionAnalyseDownloadInfoRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowHistorySessionAnalyseDownloadInfoResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowHotClodSeparationStatusRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowHotClodSeparationStatusResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowIncreBackupPolicy1Request;
import com.huaweicloud.sdk.rds.v3.model.ShowIncreBackupPolicy1Response;
import com.huaweicloud.sdk.rds.v3.model.ShowInformationAboutDatabaseProxyRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowInformationAboutDatabaseProxyResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowInstanceConfigurationRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowInstanceConfigurationResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowIntelligentKillSessionHistoryRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowIntelligentKillSessionHistoryResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowIntelligentKillSessionStatisticRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowIntelligentKillSessionStatisticResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowMsdtcLocalHostRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowMsdtcLocalHostResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowMySqlProxySlowLogListRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowMySqlProxySlowLogListResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowOffSiteBackupPolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowOffSiteBackupPolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowPostgresqlParamValueRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowPostgresqlParamValueResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowPrecheckResultRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowPrecheckResultResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowQuotasRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowQuotasResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowRebuildSlaveStatusRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowRebuildSlaveStatusResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowRecoveryTimeWindowRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowRecoveryTimeWindowResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowRecyclePolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowRecyclePolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowReplayDelayStatusRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowReplayDelayStatusResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowReplicationStatusRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowReplicationStatusResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowRestartPolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowRestartPolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowRestoreTablesRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowRestoreTablesRequestBody;
import com.huaweicloud.sdk.rds.v3.model.ShowRestoreTablesResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowRiskInfoRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowRiskInfoResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowSecondLevelMonitoringRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowSecondLevelMonitoringResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowSqlDiagnosisRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowSqlDiagnosisResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowStorageUsedSpaceRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowStorageUsedSpaceResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowSupabaseApplicationApiKeyValueRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowSupabaseApplicationApiKeyValueResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowSupabaseApplicationAuthConfigRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowSupabaseApplicationAuthConfigResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowSupabaseApplicationRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowSupabaseApplicationResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowTaskDetailRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowTaskDetailResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowTdeStatusRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowTdeStatusResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowTopObjectsRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowTopObjectsResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowTransferPolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowTransferPolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowUpgradeDbMajorVersionStatusRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowUpgradeDbMajorVersionStatusResponse;
import com.huaweicloud.sdk.rds.v3.model.ShowVectorStorageConfigRequest;
import com.huaweicloud.sdk.rds.v3.model.ShowVectorStorageConfigResponse;
import com.huaweicloud.sdk.rds.v3.model.SimplifiedInstancesRequest;
import com.huaweicloud.sdk.rds.v3.model.Single2Ha;
import com.huaweicloud.sdk.rds.v3.model.SlowLogStatisticsForLtsRequest;
import com.huaweicloud.sdk.rds.v3.model.SlowlogDownloadRequest;
import com.huaweicloud.sdk.rds.v3.model.SlowlogForLtsRequest;
import com.huaweicloud.sdk.rds.v3.model.SqlserverDatabaseForCreation;
import com.huaweicloud.sdk.rds.v3.model.SqlserverGrantRequest;
import com.huaweicloud.sdk.rds.v3.model.SqlserverRevokeRequest;
import com.huaweicloud.sdk.rds.v3.model.SqlserverUserForCreation;
import com.huaweicloud.sdk.rds.v3.model.SslOptionRequest;
import com.huaweicloud.sdk.rds.v3.model.StartDatabaseProxyRequest;
import com.huaweicloud.sdk.rds.v3.model.StartDatabaseProxyResponse;
import com.huaweicloud.sdk.rds.v3.model.StartFailoverRequest;
import com.huaweicloud.sdk.rds.v3.model.StartFailoverResponse;
import com.huaweicloud.sdk.rds.v3.model.StartInstanceEnlargeVolumeActionRequest;
import com.huaweicloud.sdk.rds.v3.model.StartInstanceEnlargeVolumeActionResponse;
import com.huaweicloud.sdk.rds.v3.model.StartInstanceReduceVolumeActionRequest;
import com.huaweicloud.sdk.rds.v3.model.StartInstanceReduceVolumeActionResponse;
import com.huaweicloud.sdk.rds.v3.model.StartInstanceRestartActionRequest;
import com.huaweicloud.sdk.rds.v3.model.StartInstanceRestartActionResponse;
import com.huaweicloud.sdk.rds.v3.model.StartInstanceSingleToHaActionRequest;
import com.huaweicloud.sdk.rds.v3.model.StartInstanceSingleToHaActionResponse;
import com.huaweicloud.sdk.rds.v3.model.StartRecyclePolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.StartRecyclePolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.StartResizeFlavorActionRequest;
import com.huaweicloud.sdk.rds.v3.model.StartResizeFlavorActionResponse;
import com.huaweicloud.sdk.rds.v3.model.StartSupabaseApplicationRequest;
import com.huaweicloud.sdk.rds.v3.model.StartSupabaseApplicationResponse;
import com.huaweicloud.sdk.rds.v3.model.StartupInstanceRequest;
import com.huaweicloud.sdk.rds.v3.model.StartupInstanceResponse;
import com.huaweicloud.sdk.rds.v3.model.StopBackupRequest;
import com.huaweicloud.sdk.rds.v3.model.StopBackupResponse;
import com.huaweicloud.sdk.rds.v3.model.StopDatabaseProxyRequest;
import com.huaweicloud.sdk.rds.v3.model.StopDatabaseProxyResponse;
import com.huaweicloud.sdk.rds.v3.model.StopInstanceRequest;
import com.huaweicloud.sdk.rds.v3.model.StopInstanceResponse;
import com.huaweicloud.sdk.rds.v3.model.StopSupabaseApplicationRequest;
import com.huaweicloud.sdk.rds.v3.model.StopSupabaseApplicationResponse;
import com.huaweicloud.sdk.rds.v3.model.SwitchDbAgentJobRequest;
import com.huaweicloud.sdk.rds.v3.model.SwitchDbAgentJobResponse;
import com.huaweicloud.sdk.rds.v3.model.SwitchLogReplayRequest;
import com.huaweicloud.sdk.rds.v3.model.SwitchLogReplayRequestBody;
import com.huaweicloud.sdk.rds.v3.model.SwitchLogReplayResponse;
import com.huaweicloud.sdk.rds.v3.model.SwitchMySqlProxyEipRequest;
import com.huaweicloud.sdk.rds.v3.model.SwitchMySqlProxyEipRequestBody;
import com.huaweicloud.sdk.rds.v3.model.SwitchMySqlProxyEipResponse;
import com.huaweicloud.sdk.rds.v3.model.SwitchMySqlProxySlowLogRequest;
import com.huaweicloud.sdk.rds.v3.model.SwitchMySqlProxySlowLogRequestBody;
import com.huaweicloud.sdk.rds.v3.model.SwitchMySqlProxySlowLogResponse;
import com.huaweicloud.sdk.rds.v3.model.SwitchSqlLimitControlReqV3;
import com.huaweicloud.sdk.rds.v3.model.SwitchSqlLimitRequest;
import com.huaweicloud.sdk.rds.v3.model.SwitchSqlLimitResponse;
import com.huaweicloud.sdk.rds.v3.model.SwitchSslRequest;
import com.huaweicloud.sdk.rds.v3.model.SwitchSslResponse;
import com.huaweicloud.sdk.rds.v3.model.SwitchSupabaseApplicationEipBindRequest;
import com.huaweicloud.sdk.rds.v3.model.SwitchSupabaseApplicationEipBindRequestBody;
import com.huaweicloud.sdk.rds.v3.model.SwitchSupabaseApplicationEipBindResponse;
import com.huaweicloud.sdk.rds.v3.model.SwitchSupabaseApplicationSslRequest;
import com.huaweicloud.sdk.rds.v3.model.SwitchSupabaseApplicationSslRequestBody;
import com.huaweicloud.sdk.rds.v3.model.SwitchSupabaseApplicationSslResponse;
import com.huaweicloud.sdk.rds.v3.model.SyncReplicationMetadataRequest;
import com.huaweicloud.sdk.rds.v3.model.SyncReplicationMetadataResponse;
import com.huaweicloud.sdk.rds.v3.model.TaskDetailRequest;
import com.huaweicloud.sdk.rds.v3.model.ToPeriodReq;
import com.huaweicloud.sdk.rds.v3.model.TransferBackupRequest;
import com.huaweicloud.sdk.rds.v3.model.TransferBackupRequestBody;
import com.huaweicloud.sdk.rds.v3.model.TransferBackupResponse;
import com.huaweicloud.sdk.rds.v3.model.UnlockNodeReadonlyStatusRequest;
import com.huaweicloud.sdk.rds.v3.model.UnlockNodeReadonlyStatusRequestBody;
import com.huaweicloud.sdk.rds.v3.model.UnlockNodeReadonlyStatusResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateAutoSqlLimitingReq;
import com.huaweicloud.sdk.rds.v3.model.UpdateBackupUsageAlarmConfigRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateBackupUsageAlarmConfigRequestBody;
import com.huaweicloud.sdk.rds.v3.model.UpdateBackupUsageAlarmConfigResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateConfigurationRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateConfigurationResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateDBShrinkRequestBody;
import com.huaweicloud.sdk.rds.v3.model.UpdateDataIpRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateDataIpResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateDatabaseOwnerRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateDatabaseOwnerRequestBody;
import com.huaweicloud.sdk.rds.v3.model.UpdateDatabaseOwnerResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateDatabaseReq;
import com.huaweicloud.sdk.rds.v3.model.UpdateDatabaseRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateDatabaseResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateDbPortRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateDbUserCommentRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateDbUserCommentResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateDbUserPrivilegeRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateDbUserPrivilegeResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateDbUserReq;
import com.huaweicloud.sdk.rds.v3.model.UpdateDnsNameRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateDnsNameResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateHostPrivilegeRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateHostPrivilegeResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateIncreBackupPolicy1Request;
import com.huaweicloud.sdk.rds.v3.model.UpdateIncreBackupPolicy1RequestBody;
import com.huaweicloud.sdk.rds.v3.model.UpdateIncreBackupPolicy1Response;
import com.huaweicloud.sdk.rds.v3.model.UpdateInstanceAliasRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateInstanceAliasResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateInstanceBackupMethodRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateInstanceBackupMethodRequestBody;
import com.huaweicloud.sdk.rds.v3.model.UpdateInstanceBackupMethodResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateInstanceConfigurationAsyncRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateInstanceConfigurationAsyncResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateInstanceConfigurationRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateInstanceConfigurationRequestBody;
import com.huaweicloud.sdk.rds.v3.model.UpdateInstanceConfigurationResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateInstanceNameRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateInstanceNameResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateInstancesProxyPortRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateInstancesProxyPortRequestBody;
import com.huaweicloud.sdk.rds.v3.model.UpdateInstancesProxyPortResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdatePortRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdatePortResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdatePostgresqlDatabaseRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdatePostgresqlDatabaseResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdatePostgresqlDbUserCommentRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdatePostgresqlDbUserCommentResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdatePostgresqlExtensionRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdatePostgresqlExtensionResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdatePostgresqlParameterValueRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdatePostgresqlParameterValueResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateRdsInstanceAliasRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateReadWeightRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateReadWeightResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateSparseBackupPolicyReq;
import com.huaweicloud.sdk.rds.v3.model.UpdateSparseBackupPolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateSparseBackupPolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateSqlLimitRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateSqlLimitResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateSqlLimitRuleReqV3;
import com.huaweicloud.sdk.rds.v3.model.UpdateStatisticsRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateStatisticsRequestBody;
import com.huaweicloud.sdk.rds.v3.model.UpdateStatisticsResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateTdeStatusRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateTdeStatusRequestBody;
import com.huaweicloud.sdk.rds.v3.model.UpdateTdeStatusResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateTimeZoneRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateTimeZoneRequestBody;
import com.huaweicloud.sdk.rds.v3.model.UpdateTimeZoneResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateToPeriodRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateToPeriodResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateVectorStorageConfigReq;
import com.huaweicloud.sdk.rds.v3.model.UpdateVectorStorageConfigRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateVectorStorageConfigResponse;
import com.huaweicloud.sdk.rds.v3.model.UpgradeDbMajorVersionPreCheckRequest;
import com.huaweicloud.sdk.rds.v3.model.UpgradeDbMajorVersionPreCheckResponse;
import com.huaweicloud.sdk.rds.v3.model.UpgradeDbMajorVersionRequest;
import com.huaweicloud.sdk.rds.v3.model.UpgradeDbMajorVersionResponse;
import com.huaweicloud.sdk.rds.v3.model.UpgradeDbVersionFinalConfirmRequest;
import com.huaweicloud.sdk.rds.v3.model.UpgradeDbVersionFinalConfirmRequestBody;
import com.huaweicloud.sdk.rds.v3.model.UpgradeDbVersionFinalConfirmResponse;
import com.huaweicloud.sdk.rds.v3.model.UpgradeDbVersionNewRequest;
import com.huaweicloud.sdk.rds.v3.model.UpgradeDbVersionNewResponse;
import com.huaweicloud.sdk.rds.v3.model.UpgradeDbVersionRequest;
import com.huaweicloud.sdk.rds.v3.model.UpgradeDbVersionResponse;
import com.huaweicloud.sdk.rds.v3.model.UpgradeLargeVersionRequest;
import com.huaweicloud.sdk.rds.v3.model.UpgradeLargeVersionResponse;
import com.huaweicloud.sdk.rds.v3.model.UpgradePgMajorVersion;
import com.huaweicloud.sdk.rds.v3.model.UploadHistorySessionAnalyaseBody;
import com.huaweicloud.sdk.rds.v3.model.UploadHistorySessionAnalyaseRequest;
import com.huaweicloud.sdk.rds.v3.model.UploadHistorySessionAnalyaseResponse;
import com.huaweicloud.sdk.rds.v3.model.UserForCreation;
import com.huaweicloud.sdk.rds.v3.model.ValidateInstanceConnectionRequest;
import com.huaweicloud.sdk.rds.v3.model.ValidateInstanceConnectionRequestBody;
import com.huaweicloud.sdk.rds.v3.model.ValidateInstanceConnectionResponse;

import java.time.OffsetDateTime;
import java.util.List;

@SuppressWarnings("unchecked")
public class RdsMeta {

    public static final HttpRequestDef<AddPostgresqlHbaConfRequest, AddPostgresqlHbaConfResponse> addPostgresqlHbaConf =
        genForAddPostgresqlHbaConf();

    private static HttpRequestDef<AddPostgresqlHbaConfRequest, AddPostgresqlHbaConfResponse> genForAddPostgresqlHbaConf() {
        // basic
        HttpRequestDef.Builder<AddPostgresqlHbaConfRequest, AddPostgresqlHbaConfResponse> builder = HttpRequestDef
            .builder(HttpMethod.POST, AddPostgresqlHbaConfRequest.class, AddPostgresqlHbaConfResponse.class)
            .withName("AddPostgresqlHbaConf")
            .withUri("/v3/{project_id}/instances/{instance_id}/hba-info")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(AddPostgresqlHbaConfRequest::getInstanceId,
                AddPostgresqlHbaConfRequest::setInstanceId));
        builder.<List<PostgresqlHbaConf>>withRequestField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(List.class),
            f -> f.withMarshaller(AddPostgresqlHbaConfRequest::getBody, AddPostgresqlHbaConfRequest::setBody)
                .withInnerContainerType(PostgresqlHbaConf.class));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ApplyConfigurationAsyncRequest, ApplyConfigurationAsyncResponse> applyConfigurationAsync =
        genForApplyConfigurationAsync();

    private static HttpRequestDef<ApplyConfigurationAsyncRequest, ApplyConfigurationAsyncResponse> genForApplyConfigurationAsync() {
        // basic
        HttpRequestDef.Builder<ApplyConfigurationAsyncRequest, ApplyConfigurationAsyncResponse> builder = HttpRequestDef
            .builder(HttpMethod.PUT, ApplyConfigurationAsyncRequest.class, ApplyConfigurationAsyncResponse.class)
            .withName("ApplyConfigurationAsync")
            .withUri("/v3.1/{project_id}/configurations/{config_id}/apply")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("config_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ApplyConfigurationAsyncRequest::getConfigId,
                ApplyConfigurationAsyncRequest::setConfigId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ApplyConfigurationAsyncRequest::getXLanguage,
                ApplyConfigurationAsyncRequest::setXLanguage));
        builder.<ApplyConfigurationRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ApplyConfigurationRequest.class),
            f -> f.withMarshaller(ApplyConfigurationAsyncRequest::getBody, ApplyConfigurationAsyncRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<AttachEipRequest, AttachEipResponse> attachEip = genForAttachEip();

    private static HttpRequestDef<AttachEipRequest, AttachEipResponse> genForAttachEip() {
        // basic
        HttpRequestDef.Builder<AttachEipRequest, AttachEipResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, AttachEipRequest.class, AttachEipResponse.class)
                .withName("AttachEip")
                .withUri("/v3/{project_id}/instances/{instance_id}/public-ip")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(AttachEipRequest::getInstanceId, AttachEipRequest::setInstanceId));
        builder.<AttachEipRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(AttachEipRequest.XLanguageEnum.class),
            f -> f.withMarshaller(AttachEipRequest::getXLanguage, AttachEipRequest::setXLanguage));
        builder.<BindEipRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(BindEipRequest.class),
            f -> f.withMarshaller(AttachEipRequest::getBody, AttachEipRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<BatchDeleteInstanceRequest, BatchDeleteInstanceResponse> batchDeleteInstance =
        genForBatchDeleteInstance();

    private static HttpRequestDef<BatchDeleteInstanceRequest, BatchDeleteInstanceResponse> genForBatchDeleteInstance() {
        // basic
        HttpRequestDef.Builder<BatchDeleteInstanceRequest, BatchDeleteInstanceResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, BatchDeleteInstanceRequest.class, BatchDeleteInstanceResponse.class)
                .withName("BatchDeleteInstance")
                .withUri("/v3/{project_id}/instances/batch-delete")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(BatchDeleteInstanceRequest::getXLanguage, BatchDeleteInstanceRequest::setXLanguage));
        builder.<MultipleDeleteInsReq>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(MultipleDeleteInsReq.class),
            f -> f.withMarshaller(BatchDeleteInstanceRequest::getBody, BatchDeleteInstanceRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<BatchDeleteManualBackupRequest, BatchDeleteManualBackupResponse> batchDeleteManualBackup =
        genForBatchDeleteManualBackup();

    private static HttpRequestDef<BatchDeleteManualBackupRequest, BatchDeleteManualBackupResponse> genForBatchDeleteManualBackup() {
        // basic
        HttpRequestDef.Builder<BatchDeleteManualBackupRequest, BatchDeleteManualBackupResponse> builder = HttpRequestDef
            .builder(HttpMethod.POST, BatchDeleteManualBackupRequest.class, BatchDeleteManualBackupResponse.class)
            .withName("BatchDeleteManualBackup")
            .withUri("/v3/{project_id}/backups/batch-delete")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(BatchDeleteManualBackupRequest::getXLanguage,
                BatchDeleteManualBackupRequest::setXLanguage));
        builder.<BatchDeleteBackupRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(BatchDeleteBackupRequestBody.class),
            f -> f.withMarshaller(BatchDeleteManualBackupRequest::getBody, BatchDeleteManualBackupRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<BatchExecuteEventsRequest, BatchExecuteEventsResponse> batchExecuteEvents =
        genForBatchExecuteEvents();

    private static HttpRequestDef<BatchExecuteEventsRequest, BatchExecuteEventsResponse> genForBatchExecuteEvents() {
        // basic
        HttpRequestDef.Builder<BatchExecuteEventsRequest, BatchExecuteEventsResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, BatchExecuteEventsRequest.class, BatchExecuteEventsResponse.class)
                .withName("BatchExecuteEvents")
                .withUri("/v3/{project_id}/schedule-events")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(BatchExecuteEventsRequest::getXLanguage, BatchExecuteEventsRequest::setXLanguage));
        builder.<OperateEventReq>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(OperateEventReq.class),
            f -> f.withMarshaller(BatchExecuteEventsRequest::getBody, BatchExecuteEventsRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<BatchResizeFlavorRequest, BatchResizeFlavorResponse> batchResizeFlavor =
        genForBatchResizeFlavor();

    private static HttpRequestDef<BatchResizeFlavorRequest, BatchResizeFlavorResponse> genForBatchResizeFlavor() {
        // basic
        HttpRequestDef.Builder<BatchResizeFlavorRequest, BatchResizeFlavorResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, BatchResizeFlavorRequest.class, BatchResizeFlavorResponse.class)
                .withName("BatchResizeFlavor")
                .withUri("/v3/{project_id}/instances/batch/resize")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(BatchResizeFlavorRequest::getXLanguage, BatchResizeFlavorRequest::setXLanguage));
        builder.<BatchResizeFlavorRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(BatchResizeFlavorRequestBody.class),
            f -> f.withMarshaller(BatchResizeFlavorRequest::getBody, BatchResizeFlavorRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<BatchRestoreDatabaseRequest, BatchRestoreDatabaseResponse> batchRestoreDatabase =
        genForBatchRestoreDatabase();

    private static HttpRequestDef<BatchRestoreDatabaseRequest, BatchRestoreDatabaseResponse> genForBatchRestoreDatabase() {
        // basic
        HttpRequestDef.Builder<BatchRestoreDatabaseRequest, BatchRestoreDatabaseResponse> builder = HttpRequestDef
            .builder(HttpMethod.POST, BatchRestoreDatabaseRequest.class, BatchRestoreDatabaseResponse.class)
            .withName("BatchRestoreDatabase")
            .withUri("/v3/{project_id}/instances/batch/restore/databases")
            .withContentType("application/json");

        // requests
        builder.<PostgreSQLRestoreDatabaseRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(PostgreSQLRestoreDatabaseRequest.class),
            f -> f.withMarshaller(BatchRestoreDatabaseRequest::getBody, BatchRestoreDatabaseRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<BatchRestorePostgreSqlTablesRequest, BatchRestorePostgreSqlTablesResponse> batchRestorePostgreSqlTables =
        genForBatchRestorePostgreSqlTables();

    private static HttpRequestDef<BatchRestorePostgreSqlTablesRequest, BatchRestorePostgreSqlTablesResponse> genForBatchRestorePostgreSqlTables() {
        // basic
        HttpRequestDef.Builder<BatchRestorePostgreSqlTablesRequest, BatchRestorePostgreSqlTablesResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST,
                    BatchRestorePostgreSqlTablesRequest.class,
                    BatchRestorePostgreSqlTablesResponse.class)
                .withName("BatchRestorePostgreSqlTables")
                .withUri("/v3/{project_id}/instances/batch/restore/tables")
                .withContentType("application/json");

        // requests
        builder.<PostgreSQLRestoreTableRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(PostgreSQLRestoreTableRequest.class),
            f -> f.withMarshaller(BatchRestorePostgreSqlTablesRequest::getBody,
                BatchRestorePostgreSqlTablesRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<BatchStopInstanceRequest, BatchStopInstanceResponse> batchStopInstance =
        genForBatchStopInstance();

    private static HttpRequestDef<BatchStopInstanceRequest, BatchStopInstanceResponse> genForBatchStopInstance() {
        // basic
        HttpRequestDef.Builder<BatchStopInstanceRequest, BatchStopInstanceResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, BatchStopInstanceRequest.class, BatchStopInstanceResponse.class)
                .withName("BatchStopInstance")
                .withUri("/v3/{project_id}/instances/batch/action/shutdown")
                .withContentType("application/json");

        // requests
        builder.<BatchShutdownInsReq>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(BatchShutdownInsReq.class),
            f -> f.withMarshaller(BatchStopInstanceRequest::getBody, BatchStopInstanceRequest::setBody));

        // response

        builder.<String>withResponseField("X-request-id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(BatchStopInstanceResponse::getXRequestId, BatchStopInstanceResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<BatchTagAddActionRequest, BatchTagAddActionResponse> batchTagAddAction =
        genForBatchTagAddAction();

    private static HttpRequestDef<BatchTagAddActionRequest, BatchTagAddActionResponse> genForBatchTagAddAction() {
        // basic
        HttpRequestDef.Builder<BatchTagAddActionRequest, BatchTagAddActionResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, BatchTagAddActionRequest.class, BatchTagAddActionResponse.class)
                .withName("BatchTagAddAction")
                .withUri("/v3/{project_id}/instances/{instance_id}/tags/action")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(BatchTagAddActionRequest::getInstanceId, BatchTagAddActionRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(BatchTagAddActionRequest::getXLanguage, BatchTagAddActionRequest::setXLanguage));
        builder.<BatchTagActionAddRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(BatchTagActionAddRequestBody.class),
            f -> f.withMarshaller(BatchTagAddActionRequest::getBody, BatchTagAddActionRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<BatchTagDelActionRequest, BatchTagDelActionResponse> batchTagDelAction =
        genForBatchTagDelAction();

    private static HttpRequestDef<BatchTagDelActionRequest, BatchTagDelActionResponse> genForBatchTagDelAction() {
        // basic
        HttpRequestDef.Builder<BatchTagDelActionRequest, BatchTagDelActionResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, BatchTagDelActionRequest.class, BatchTagDelActionResponse.class)
                .withName("BatchTagDelAction")
                .withUri("/v3/{project_id}/instances/{instance_id}/tags/action")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(BatchTagDelActionRequest::getInstanceId, BatchTagDelActionRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(BatchTagDelActionRequest::getXLanguage, BatchTagDelActionRequest::setXLanguage));
        builder.<BatchTagActionDelRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(BatchTagActionDelRequestBody.class),
            f -> f.withMarshaller(BatchTagDelActionRequest::getBody, BatchTagDelActionRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<BatchUpgradeInstancesRequest, BatchUpgradeInstancesResponse> batchUpgradeInstances =
        genForBatchUpgradeInstances();

    private static HttpRequestDef<BatchUpgradeInstancesRequest, BatchUpgradeInstancesResponse> genForBatchUpgradeInstances() {
        // basic
        HttpRequestDef.Builder<BatchUpgradeInstancesRequest, BatchUpgradeInstancesResponse> builder = HttpRequestDef
            .builder(HttpMethod.POST, BatchUpgradeInstancesRequest.class, BatchUpgradeInstancesResponse.class)
            .withName("BatchUpgradeInstances")
            .withUri("/v3/{project_id}/instances/batch-upgrade")
            .withContentType("application/json");

        // requests
        builder.<BatchUpgradeInstancesRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(BatchUpgradeInstancesRequest.XLanguageEnum.class),
            f -> f.withMarshaller(BatchUpgradeInstancesRequest::getXLanguage,
                BatchUpgradeInstancesRequest::setXLanguage));
        builder.<BatchUpgradeRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(BatchUpgradeRequestBody.class),
            f -> f.withMarshaller(BatchUpgradeInstancesRequest::getBody, BatchUpgradeInstancesRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ChangeBackupConfigRequest, ChangeBackupConfigResponse> changeBackupConfig =
        genForChangeBackupConfig();

    private static HttpRequestDef<ChangeBackupConfigRequest, ChangeBackupConfigResponse> genForChangeBackupConfig() {
        // basic
        HttpRequestDef.Builder<ChangeBackupConfigRequest, ChangeBackupConfigResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, ChangeBackupConfigRequest.class, ChangeBackupConfigResponse.class)
                .withName("ChangeBackupConfig")
                .withUri("/v3/{project_id}/instances/{instance_id}/backups/config")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ChangeBackupConfigRequest::getInstanceId, ChangeBackupConfigRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ChangeBackupConfigRequest::getXLanguage, ChangeBackupConfigRequest::setXLanguage));
        builder.<SetConfigurationRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(SetConfigurationRequestBody.class),
            f -> f.withMarshaller(ChangeBackupConfigRequest::getBody, ChangeBackupConfigRequest::setBody));

        // response
        builder.<String>withResponseField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(ChangeBackupConfigResponse::getBody, ChangeBackupConfigResponse::setBody));

        return builder.build();
    }

    public static final HttpRequestDef<ChangeFailoverModeRequest, ChangeFailoverModeResponse> changeFailoverMode =
        genForChangeFailoverMode();

    private static HttpRequestDef<ChangeFailoverModeRequest, ChangeFailoverModeResponse> genForChangeFailoverMode() {
        // basic
        HttpRequestDef.Builder<ChangeFailoverModeRequest, ChangeFailoverModeResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, ChangeFailoverModeRequest.class, ChangeFailoverModeResponse.class)
                .withName("ChangeFailoverMode")
                .withUri("/v3/{project_id}/instances/{instance_id}/failover/mode")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ChangeFailoverModeRequest::getInstanceId, ChangeFailoverModeRequest::setInstanceId));
        builder.<ChangeFailoverModeRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ChangeFailoverModeRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ChangeFailoverModeRequest::getXLanguage, ChangeFailoverModeRequest::setXLanguage));
        builder.<FailoverModeRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(FailoverModeRequest.class),
            f -> f.withMarshaller(ChangeFailoverModeRequest::getBody, ChangeFailoverModeRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ChangeFailoverStrategyRequest, ChangeFailoverStrategyResponse> changeFailoverStrategy =
        genForChangeFailoverStrategy();

    private static HttpRequestDef<ChangeFailoverStrategyRequest, ChangeFailoverStrategyResponse> genForChangeFailoverStrategy() {
        // basic
        HttpRequestDef.Builder<ChangeFailoverStrategyRequest, ChangeFailoverStrategyResponse> builder = HttpRequestDef
            .builder(HttpMethod.PUT, ChangeFailoverStrategyRequest.class, ChangeFailoverStrategyResponse.class)
            .withName("ChangeFailoverStrategy")
            .withUri("/v3/{project_id}/instances/{instance_id}/failover/strategy")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ChangeFailoverStrategyRequest::getInstanceId,
                ChangeFailoverStrategyRequest::setInstanceId));
        builder.<ChangeFailoverStrategyRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ChangeFailoverStrategyRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ChangeFailoverStrategyRequest::getXLanguage,
                ChangeFailoverStrategyRequest::setXLanguage));
        builder.<FailoverStrategyRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(FailoverStrategyRequest.class),
            f -> f.withMarshaller(ChangeFailoverStrategyRequest::getBody, ChangeFailoverStrategyRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ChangeOpsWindowRequest, ChangeOpsWindowResponse> changeOpsWindow =
        genForChangeOpsWindow();

    private static HttpRequestDef<ChangeOpsWindowRequest, ChangeOpsWindowResponse> genForChangeOpsWindow() {
        // basic
        HttpRequestDef.Builder<ChangeOpsWindowRequest, ChangeOpsWindowResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, ChangeOpsWindowRequest.class, ChangeOpsWindowResponse.class)
                .withName("ChangeOpsWindow")
                .withUri("/v3/{project_id}/instances/{instance_id}/ops-window")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ChangeOpsWindowRequest::getInstanceId, ChangeOpsWindowRequest::setInstanceId));
        builder.<ChangeOpsWindowRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ChangeOpsWindowRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ChangeOpsWindowRequest::getXLanguage, ChangeOpsWindowRequest::setXLanguage));
        builder.<OpsWindowRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(OpsWindowRequest.class),
            f -> f.withMarshaller(ChangeOpsWindowRequest::getBody, ChangeOpsWindowRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CheckInstanceForUpgradeRequest, CheckInstanceForUpgradeResponse> checkInstanceForUpgrade =
        genForCheckInstanceForUpgrade();

    private static HttpRequestDef<CheckInstanceForUpgradeRequest, CheckInstanceForUpgradeResponse> genForCheckInstanceForUpgrade() {
        // basic
        HttpRequestDef.Builder<CheckInstanceForUpgradeRequest, CheckInstanceForUpgradeResponse> builder = HttpRequestDef
            .builder(HttpMethod.PUT, CheckInstanceForUpgradeRequest.class, CheckInstanceForUpgradeResponse.class)
            .withName("CheckInstanceForUpgrade")
            .withUri("/v3/{project_id}/instances/{instance_id}/upgrade-version/precheck")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CheckInstanceForUpgradeRequest::getInstanceId,
                CheckInstanceForUpgradeRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CheckInstanceForUpgradeRequest::getXLanguage,
                CheckInstanceForUpgradeRequest::setXLanguage));
        builder.<RdsUpgradePrecheckV3Req>withRequestField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(RdsUpgradePrecheckV3Req.class),
            f -> f.withMarshaller(CheckInstanceForUpgradeRequest::getBody, CheckInstanceForUpgradeRequest::setBody));

        // response

        builder.<String>withResponseField("X-request-id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(CheckInstanceForUpgradeResponse::getXRequestId,
                CheckInstanceForUpgradeResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<CheckWeakpwdRequest, CheckWeakpwdResponse> checkWeakpwd = genForCheckWeakpwd();

    private static HttpRequestDef<CheckWeakpwdRequest, CheckWeakpwdResponse> genForCheckWeakpwd() {
        // basic
        HttpRequestDef.Builder<CheckWeakpwdRequest, CheckWeakpwdResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, CheckWeakpwdRequest.class, CheckWeakpwdResponse.class)
                .withName("CheckWeakpwd")
                .withUri("/v3/{project_id}/weakpwd")
                .withContentType("application/json");

        // requests
        builder.<CheckWeakpwdRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(CheckWeakpwdRequest.XLanguageEnum.class),
            f -> f.withMarshaller(CheckWeakpwdRequest::getXLanguage, CheckWeakpwdRequest::setXLanguage));
        builder.<CheckWeakPasswordRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(CheckWeakPasswordRequest.class),
            f -> f.withMarshaller(CheckWeakpwdRequest::getBody, CheckWeakpwdRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CollectInstanceStatisticRequest, CollectInstanceStatisticResponse> collectInstanceStatistic =
        genForCollectInstanceStatistic();

    private static HttpRequestDef<CollectInstanceStatisticRequest, CollectInstanceStatisticResponse> genForCollectInstanceStatistic() {
        // basic
        HttpRequestDef.Builder<CollectInstanceStatisticRequest, CollectInstanceStatisticResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET, CollectInstanceStatisticRequest.class, CollectInstanceStatisticResponse.class)
                .withName("CollectInstanceStatistic")
                .withUri("/v3/{project_id}/instances/statistic")
                .withContentType("application/json");

        // requests
        builder.<CollectInstanceStatisticRequest.EngineEnum>withRequestField("engine",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(CollectInstanceStatisticRequest.EngineEnum.class),
            f -> f.withMarshaller(CollectInstanceStatisticRequest::getEngine,
                CollectInstanceStatisticRequest::setEngine));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CollectInstanceStatisticRequest::getXLanguage,
                CollectInstanceStatisticRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CompareConfigurationRequest, CompareConfigurationResponse> compareConfiguration =
        genForCompareConfiguration();

    private static HttpRequestDef<CompareConfigurationRequest, CompareConfigurationResponse> genForCompareConfiguration() {
        // basic
        HttpRequestDef.Builder<CompareConfigurationRequest, CompareConfigurationResponse> builder = HttpRequestDef
            .builder(HttpMethod.PUT, CompareConfigurationRequest.class, CompareConfigurationResponse.class)
            .withName("CompareConfiguration")
            .withUri("/v3/{project_id}/configurations/difference")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CompareConfigurationRequest::getXLanguage,
                CompareConfigurationRequest::setXLanguage));
        builder.<CompareConfigurationRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(CompareConfigurationRequestBody.class),
            f -> f.withMarshaller(CompareConfigurationRequest::getBody, CompareConfigurationRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CopyConfigurationRequest, CopyConfigurationResponse> copyConfiguration =
        genForCopyConfiguration();

    private static HttpRequestDef<CopyConfigurationRequest, CopyConfigurationResponse> genForCopyConfiguration() {
        // basic
        HttpRequestDef.Builder<CopyConfigurationRequest, CopyConfigurationResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, CopyConfigurationRequest.class, CopyConfigurationResponse.class)
                .withName("CopyConfiguration")
                .withUri("/v3/{project_id}/configurations/{config_id}/copy")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("config_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CopyConfigurationRequest::getConfigId, CopyConfigurationRequest::setConfigId));
        builder.<ConfigurationCopyRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ConfigurationCopyRequestBody.class),
            f -> f.withMarshaller(CopyConfigurationRequest::getBody, CopyConfigurationRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreateBinlogMergeRequest, CreateBinlogMergeResponse> createBinlogMerge =
        genForCreateBinlogMerge();

    private static HttpRequestDef<CreateBinlogMergeRequest, CreateBinlogMergeResponse> genForCreateBinlogMerge() {
        // basic
        HttpRequestDef.Builder<CreateBinlogMergeRequest, CreateBinlogMergeResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, CreateBinlogMergeRequest.class, CreateBinlogMergeResponse.class)
                .withName("CreateBinlogMerge")
                .withUri("/v3/{project_id}/instances/{instance_id}/packlog")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreateBinlogMergeRequest::getInstanceId, CreateBinlogMergeRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreateBinlogMergeRequest::getXLanguage, CreateBinlogMergeRequest::setXLanguage));
        builder.<CreateBinlogMergeRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(CreateBinlogMergeRequestBody.class),
            f -> f.withMarshaller(CreateBinlogMergeRequest::getBody, CreateBinlogMergeRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreateConfigurationRequest, CreateConfigurationResponse> createConfiguration =
        genForCreateConfiguration();

    private static HttpRequestDef<CreateConfigurationRequest, CreateConfigurationResponse> genForCreateConfiguration() {
        // basic
        HttpRequestDef.Builder<CreateConfigurationRequest, CreateConfigurationResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, CreateConfigurationRequest.class, CreateConfigurationResponse.class)
                .withName("CreateConfiguration")
                .withUri("/v3/{project_id}/configurations")
                .withContentType("application/json");

        // requests
        builder.<CreateConfigurationRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(CreateConfigurationRequest.XLanguageEnum.class),
            f -> f.withMarshaller(CreateConfigurationRequest::getXLanguage, CreateConfigurationRequest::setXLanguage));
        builder.<ConfigurationForCreation>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ConfigurationForCreation.class),
            f -> f.withMarshaller(CreateConfigurationRequest::getBody, CreateConfigurationRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreateDiskSpaceDiagnosisRequest, CreateDiskSpaceDiagnosisResponse> createDiskSpaceDiagnosis =
        genForCreateDiskSpaceDiagnosis();

    private static HttpRequestDef<CreateDiskSpaceDiagnosisRequest, CreateDiskSpaceDiagnosisResponse> genForCreateDiskSpaceDiagnosis() {
        // basic
        HttpRequestDef.Builder<CreateDiskSpaceDiagnosisRequest, CreateDiskSpaceDiagnosisResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST, CreateDiskSpaceDiagnosisRequest.class, CreateDiskSpaceDiagnosisResponse.class)
                .withName("CreateDiskSpaceDiagnosis")
                .withUri("/v3/{project_id}/instances/{instance_id}/diagnosis/disk")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreateDiskSpaceDiagnosisRequest::getInstanceId,
                CreateDiskSpaceDiagnosisRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreateDiskSpaceDiagnosisRequest::getXLanguage,
                CreateDiskSpaceDiagnosisRequest::setXLanguage));
        builder.<CreateDiskSpaceDiagnosisRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(CreateDiskSpaceDiagnosisRequestBody.class),
            f -> f.withMarshaller(CreateDiskSpaceDiagnosisRequest::getBody, CreateDiskSpaceDiagnosisRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreateDnsNameRequest, CreateDnsNameResponse> createDnsName =
        genForCreateDnsName();

    private static HttpRequestDef<CreateDnsNameRequest, CreateDnsNameResponse> genForCreateDnsName() {
        // basic
        HttpRequestDef.Builder<CreateDnsNameRequest, CreateDnsNameResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, CreateDnsNameRequest.class, CreateDnsNameResponse.class)
                .withName("CreateDnsName")
                .withUri("/v3/{project_id}/instances/{instance_id}/create-dns")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreateDnsNameRequest::getInstanceId, CreateDnsNameRequest::setInstanceId));
        builder.<CreateDnsNameRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(CreateDnsNameRequest.XLanguageEnum.class),
            f -> f.withMarshaller(CreateDnsNameRequest::getXLanguage, CreateDnsNameRequest::setXLanguage));
        builder.<CreateDnsNameRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(CreateDnsNameRequestBody.class),
            f -> f.withMarshaller(CreateDnsNameRequest::getBody, CreateDnsNameRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreateDrsJobTaskRequest, CreateDrsJobTaskResponse> createDrsJobTask =
        genForCreateDrsJobTask();

    private static HttpRequestDef<CreateDrsJobTaskRequest, CreateDrsJobTaskResponse> genForCreateDrsJobTask() {
        // basic
        HttpRequestDef.Builder<CreateDrsJobTaskRequest, CreateDrsJobTaskResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, CreateDrsJobTaskRequest.class, CreateDrsJobTaskResponse.class)
                .withName("CreateDrsJobTask")
                .withUri("/v3/{project_id}/instances/{instance_id}/drs-job/create")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreateDrsJobTaskRequest::getInstanceId, CreateDrsJobTaskRequest::setInstanceId));
        builder.<CreateDrsTaskReq>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(CreateDrsTaskReq.class),
            f -> f.withMarshaller(CreateDrsJobTaskRequest::getBody, CreateDrsJobTaskRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreateInstanceRequest, CreateInstanceResponse> createInstance =
        genForCreateInstance();

    private static HttpRequestDef<CreateInstanceRequest, CreateInstanceResponse> genForCreateInstance() {
        // basic
        HttpRequestDef.Builder<CreateInstanceRequest, CreateInstanceResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, CreateInstanceRequest.class, CreateInstanceResponse.class)
                .withName("CreateInstance")
                .withUri("/v3/{project_id}/instances")
                .withContentType("application/json");

        // requests
        builder.<CreateInstanceRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(CreateInstanceRequest.XLanguageEnum.class),
            f -> f.withMarshaller(CreateInstanceRequest::getXLanguage, CreateInstanceRequest::setXLanguage));
        builder.<String>withRequestField("X-Client-Token",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreateInstanceRequest::getXClientToken, CreateInstanceRequest::setXClientToken));
        builder.<InstanceRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(InstanceRequest.class),
            f -> f.withMarshaller(CreateInstanceRequest::getBody, CreateInstanceRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreateInstanceIam5Request, CreateInstanceIam5Response> createInstanceIam5 =
        genForCreateInstanceIam5();

    private static HttpRequestDef<CreateInstanceIam5Request, CreateInstanceIam5Response> genForCreateInstanceIam5() {
        // basic
        HttpRequestDef.Builder<CreateInstanceIam5Request, CreateInstanceIam5Response> builder =
            HttpRequestDef.builder(HttpMethod.POST, CreateInstanceIam5Request.class, CreateInstanceIam5Response.class)
                .withName("CreateInstanceIam5")
                .withUri("/v5/{project_id}/instances")
                .withContentType("application/json");

        // requests
        builder.<CreateInstanceIam5Request.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(CreateInstanceIam5Request.XLanguageEnum.class),
            f -> f.withMarshaller(CreateInstanceIam5Request::getXLanguage, CreateInstanceIam5Request::setXLanguage));
        builder.<String>withRequestField("X-Client-Token",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreateInstanceIam5Request::getXClientToken,
                CreateInstanceIam5Request::setXClientToken));
        builder.<CustomerCreateInstanceReq>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(CustomerCreateInstanceReq.class),
            f -> f.withMarshaller(CreateInstanceIam5Request::getBody, CreateInstanceIam5Request::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreateManualBackupRequest, CreateManualBackupResponse> createManualBackup =
        genForCreateManualBackup();

    private static HttpRequestDef<CreateManualBackupRequest, CreateManualBackupResponse> genForCreateManualBackup() {
        // basic
        HttpRequestDef.Builder<CreateManualBackupRequest, CreateManualBackupResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, CreateManualBackupRequest.class, CreateManualBackupResponse.class)
                .withName("CreateManualBackup")
                .withUri("/v3/{project_id}/backups")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreateManualBackupRequest::getXLanguage, CreateManualBackupRequest::setXLanguage));
        builder.<CreateManualBackupRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(CreateManualBackupRequestBody.class),
            f -> f.withMarshaller(CreateManualBackupRequest::getBody, CreateManualBackupRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreateRdSforMySqlProxyRequest, CreateRdSforMySqlProxyResponse> createRdSforMySqlProxy =
        genForCreateRdSforMySqlProxy();

    private static HttpRequestDef<CreateRdSforMySqlProxyRequest, CreateRdSforMySqlProxyResponse> genForCreateRdSforMySqlProxy() {
        // basic
        HttpRequestDef.Builder<CreateRdSforMySqlProxyRequest, CreateRdSforMySqlProxyResponse> builder = HttpRequestDef
            .builder(HttpMethod.POST, CreateRdSforMySqlProxyRequest.class, CreateRdSforMySqlProxyResponse.class)
            .withName("CreateRdSforMySqlProxy")
            .withUri("/v3/{project_id}/instances/{instance_id}/proxy/open")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreateRdSforMySqlProxyRequest::getInstanceId,
                CreateRdSforMySqlProxyRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreateRdSforMySqlProxyRequest::getXLanguage,
                CreateRdSforMySqlProxyRequest::setXLanguage));
        builder.<CreateMysqlMultiProxyRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(CreateMysqlMultiProxyRequest.class),
            f -> f.withMarshaller(CreateRdSforMySqlProxyRequest::getBody, CreateRdSforMySqlProxyRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreateRebuildSlaveRequest, CreateRebuildSlaveResponse> createRebuildSlave =
        genForCreateRebuildSlave();

    private static HttpRequestDef<CreateRebuildSlaveRequest, CreateRebuildSlaveResponse> genForCreateRebuildSlave() {
        // basic
        HttpRequestDef.Builder<CreateRebuildSlaveRequest, CreateRebuildSlaveResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, CreateRebuildSlaveRequest.class, CreateRebuildSlaveResponse.class)
                .withName("CreateRebuildSlave")
                .withUri("/v3/{project_id}/instances/{instance_id}/rebuild")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreateRebuildSlaveRequest::getInstanceId, CreateRebuildSlaveRequest::setInstanceId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreateRestoreInstanceRequest, CreateRestoreInstanceResponse> createRestoreInstance =
        genForCreateRestoreInstance();

    private static HttpRequestDef<CreateRestoreInstanceRequest, CreateRestoreInstanceResponse> genForCreateRestoreInstance() {
        // basic
        HttpRequestDef.Builder<CreateRestoreInstanceRequest, CreateRestoreInstanceResponse> builder = HttpRequestDef
            .builder(HttpMethod.POST, CreateRestoreInstanceRequest.class, CreateRestoreInstanceResponse.class)
            .withName("CreateRestoreInstance")
            .withUri("/v3/{project_id}/instances")
            .withContentType("application/json");

        // requests
        builder.<CreateRestoreInstanceRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(CreateRestoreInstanceRequest.XLanguageEnum.class),
            f -> f.withMarshaller(CreateRestoreInstanceRequest::getXLanguage,
                CreateRestoreInstanceRequest::setXLanguage));
        builder.<CreateRestoreInstanceRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(CreateRestoreInstanceRequestBody.class),
            f -> f.withMarshaller(CreateRestoreInstanceRequest::getBody, CreateRestoreInstanceRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreateSqlLimitRequest, CreateSqlLimitResponse> createSqlLimit =
        genForCreateSqlLimit();

    private static HttpRequestDef<CreateSqlLimitRequest, CreateSqlLimitResponse> genForCreateSqlLimit() {
        // basic
        HttpRequestDef.Builder<CreateSqlLimitRequest, CreateSqlLimitResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, CreateSqlLimitRequest.class, CreateSqlLimitResponse.class)
                .withName("CreateSqlLimit")
                .withUri("/v3/{project_id}/instances/{instance_id}/sql-limit")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreateSqlLimitRequest::getInstanceId, CreateSqlLimitRequest::setInstanceId));
        builder.<CreateSqlLimitRuleReqV3>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(CreateSqlLimitRuleReqV3.class),
            f -> f.withMarshaller(CreateSqlLimitRequest::getBody, CreateSqlLimitRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreateXelLogDownloadRequest, CreateXelLogDownloadResponse> createXelLogDownload =
        genForCreateXelLogDownload();

    private static HttpRequestDef<CreateXelLogDownloadRequest, CreateXelLogDownloadResponse> genForCreateXelLogDownload() {
        // basic
        HttpRequestDef.Builder<CreateXelLogDownloadRequest, CreateXelLogDownloadResponse> builder = HttpRequestDef
            .builder(HttpMethod.POST, CreateXelLogDownloadRequest.class, CreateXelLogDownloadResponse.class)
            .withName("CreateXelLogDownload")
            .withUri("/v3/{project_id}/instances/{instance_id}/xellog-download")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreateXelLogDownloadRequest::getInstanceId,
                CreateXelLogDownloadRequest::setInstanceId));
        builder.<CreateXelLogDownloadRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(CreateXelLogDownloadRequest.XLanguageEnum.class),
            f -> f.withMarshaller(CreateXelLogDownloadRequest::getXLanguage,
                CreateXelLogDownloadRequest::setXLanguage));
        builder.<CreateXelLogDownloadRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(CreateXelLogDownloadRequestBody.class),
            f -> f.withMarshaller(CreateXelLogDownloadRequest::getBody, CreateXelLogDownloadRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeleteBackupSelectionRequest, DeleteBackupSelectionResponse> deleteBackupSelection =
        genForDeleteBackupSelection();

    private static HttpRequestDef<DeleteBackupSelectionRequest, DeleteBackupSelectionResponse> genForDeleteBackupSelection() {
        // basic
        HttpRequestDef.Builder<DeleteBackupSelectionRequest, DeleteBackupSelectionResponse> builder = HttpRequestDef
            .builder(HttpMethod.POST, DeleteBackupSelectionRequest.class, DeleteBackupSelectionResponse.class)
            .withName("DeleteBackupSelection")
            .withUri("/v3/{project_id}/instances/{instance_id}/backups/delete-selection")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteBackupSelectionRequest::getInstanceId,
                DeleteBackupSelectionRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteBackupSelectionRequest::getXLanguage,
                DeleteBackupSelectionRequest::setXLanguage));
        builder.<DeleteBackupSelectionRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(DeleteBackupSelectionRequestBody.class),
            f -> f.withMarshaller(DeleteBackupSelectionRequest::getBody, DeleteBackupSelectionRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeleteBinlogMergeRequest, DeleteBinlogMergeResponse> deleteBinlogMerge =
        genForDeleteBinlogMerge();

    private static HttpRequestDef<DeleteBinlogMergeRequest, DeleteBinlogMergeResponse> genForDeleteBinlogMerge() {
        // basic
        HttpRequestDef.Builder<DeleteBinlogMergeRequest, DeleteBinlogMergeResponse> builder =
            HttpRequestDef.builder(HttpMethod.DELETE, DeleteBinlogMergeRequest.class, DeleteBinlogMergeResponse.class)
                .withName("DeleteBinlogMerge")
                .withUri("/v3/{project_id}/instances/{instance_id}/packlog")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteBinlogMergeRequest::getInstanceId, DeleteBinlogMergeRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteBinlogMergeRequest::getXLanguage, DeleteBinlogMergeRequest::setXLanguage));
        builder.<DeleteBinlogMergeRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(DeleteBinlogMergeRequestBody.class),
            f -> f.withMarshaller(DeleteBinlogMergeRequest::getBody, DeleteBinlogMergeRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeleteConfigurationRequest, DeleteConfigurationResponse> deleteConfiguration =
        genForDeleteConfiguration();

    private static HttpRequestDef<DeleteConfigurationRequest, DeleteConfigurationResponse> genForDeleteConfiguration() {
        // basic
        HttpRequestDef.Builder<DeleteConfigurationRequest, DeleteConfigurationResponse> builder = HttpRequestDef
            .builder(HttpMethod.DELETE, DeleteConfigurationRequest.class, DeleteConfigurationResponse.class)
            .withName("DeleteConfiguration")
            .withUri("/v3/{project_id}/configurations/{config_id}")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("config_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteConfigurationRequest::getConfigId, DeleteConfigurationRequest::setConfigId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteConfigurationRequest::getXLanguage, DeleteConfigurationRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeleteDisasterRecoveryRequest, DeleteDisasterRecoveryResponse> deleteDisasterRecovery =
        genForDeleteDisasterRecovery();

    private static HttpRequestDef<DeleteDisasterRecoveryRequest, DeleteDisasterRecoveryResponse> genForDeleteDisasterRecovery() {
        // basic
        HttpRequestDef.Builder<DeleteDisasterRecoveryRequest, DeleteDisasterRecoveryResponse> builder = HttpRequestDef
            .builder(HttpMethod.DELETE, DeleteDisasterRecoveryRequest.class, DeleteDisasterRecoveryResponse.class)
            .withName("DeleteDisasterRecovery")
            .withUri("/v3/{project_id}/instances/{instance_id}/delete-disaster-recovery")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteDisasterRecoveryRequest::getInstanceId,
                DeleteDisasterRecoveryRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteDisasterRecoveryRequest::getXLanguage,
                DeleteDisasterRecoveryRequest::setXLanguage));
        builder.<DeleteDisasterRecoveryRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(DeleteDisasterRecoveryRequestBody.class),
            f -> f.withMarshaller(DeleteDisasterRecoveryRequest::getBody, DeleteDisasterRecoveryRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeleteInstanceRequest, DeleteInstanceResponse> deleteInstance =
        genForDeleteInstance();

    private static HttpRequestDef<DeleteInstanceRequest, DeleteInstanceResponse> genForDeleteInstance() {
        // basic
        HttpRequestDef.Builder<DeleteInstanceRequest, DeleteInstanceResponse> builder =
            HttpRequestDef.builder(HttpMethod.DELETE, DeleteInstanceRequest.class, DeleteInstanceResponse.class)
                .withName("DeleteInstance")
                .withUri("/v3/{project_id}/instances/{instance_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteInstanceRequest::getInstanceId, DeleteInstanceRequest::setInstanceId));
        builder.<DeleteInstanceRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(DeleteInstanceRequest.XLanguageEnum.class),
            f -> f.withMarshaller(DeleteInstanceRequest::getXLanguage, DeleteInstanceRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeleteJobRequest, DeleteJobResponse> deleteJob = genForDeleteJob();

    private static HttpRequestDef<DeleteJobRequest, DeleteJobResponse> genForDeleteJob() {
        // basic
        HttpRequestDef.Builder<DeleteJobRequest, DeleteJobResponse> builder =
            HttpRequestDef.builder(HttpMethod.DELETE, DeleteJobRequest.class, DeleteJobResponse.class)
                .withName("DeleteJob")
                .withUri("/v3/{project_id}/jobs")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("id",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteJobRequest::getId, DeleteJobRequest::setId));

        // response
        builder.<String>withResponseField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(DeleteJobResponse::getBody, DeleteJobResponse::setBody));

        return builder.build();
    }

    public static final HttpRequestDef<DeleteLogLtsConfigsRequest, DeleteLogLtsConfigsResponse> deleteLogLtsConfigs =
        genForDeleteLogLtsConfigs();

    private static HttpRequestDef<DeleteLogLtsConfigsRequest, DeleteLogLtsConfigsResponse> genForDeleteLogLtsConfigs() {
        // basic
        HttpRequestDef.Builder<DeleteLogLtsConfigsRequest, DeleteLogLtsConfigsResponse> builder = HttpRequestDef
            .builder(HttpMethod.DELETE, DeleteLogLtsConfigsRequest.class, DeleteLogLtsConfigsResponse.class)
            .withName("DeleteLogLtsConfigs")
            .withUri("/v3/{project_id}/{engine}/instances/logs/lts-configs")
            .withContentType("application/json");

        // requests
        builder.<DeleteLogLtsConfigsRequest.EngineEnum>withRequestField("engine",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(DeleteLogLtsConfigsRequest.EngineEnum.class),
            f -> f.withMarshaller(DeleteLogLtsConfigsRequest::getEngine, DeleteLogLtsConfigsRequest::setEngine));
        builder.<DeleteLogLtsConfigsRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(DeleteLogLtsConfigsRequest.XLanguageEnum.class),
            f -> f.withMarshaller(DeleteLogLtsConfigsRequest::getXLanguage, DeleteLogLtsConfigsRequest::setXLanguage));
        builder.<DeleteLogConfigResponseBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(DeleteLogConfigResponseBody.class),
            f -> f.withMarshaller(DeleteLogLtsConfigsRequest::getBody, DeleteLogLtsConfigsRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeleteManualBackupRequest, DeleteManualBackupResponse> deleteManualBackup =
        genForDeleteManualBackup();

    private static HttpRequestDef<DeleteManualBackupRequest, DeleteManualBackupResponse> genForDeleteManualBackup() {
        // basic
        HttpRequestDef.Builder<DeleteManualBackupRequest, DeleteManualBackupResponse> builder =
            HttpRequestDef.builder(HttpMethod.DELETE, DeleteManualBackupRequest.class, DeleteManualBackupResponse.class)
                .withName("DeleteManualBackup")
                .withUri("/v3/{project_id}/backups/{backup_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("backup_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteManualBackupRequest::getBackupId, DeleteManualBackupRequest::setBackupId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteManualBackupRequest::getXLanguage, DeleteManualBackupRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeletePostgresqlHbaConfRequest, DeletePostgresqlHbaConfResponse> deletePostgresqlHbaConf =
        genForDeletePostgresqlHbaConf();

    private static HttpRequestDef<DeletePostgresqlHbaConfRequest, DeletePostgresqlHbaConfResponse> genForDeletePostgresqlHbaConf() {
        // basic
        HttpRequestDef.Builder<DeletePostgresqlHbaConfRequest, DeletePostgresqlHbaConfResponse> builder = HttpRequestDef
            .builder(HttpMethod.DELETE, DeletePostgresqlHbaConfRequest.class, DeletePostgresqlHbaConfResponse.class)
            .withName("DeletePostgresqlHbaConf")
            .withUri("/v3/{project_id}/instances/{instance_id}/hba-info")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeletePostgresqlHbaConfRequest::getInstanceId,
                DeletePostgresqlHbaConfRequest::setInstanceId));
        builder.<List<PostgresqlHbaConf>>withRequestField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(List.class),
            f -> f.withMarshaller(DeletePostgresqlHbaConfRequest::getBody, DeletePostgresqlHbaConfRequest::setBody)
                .withInnerContainerType(PostgresqlHbaConf.class));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeleteRdSforMySqlProxyRequest, DeleteRdSforMySqlProxyResponse> deleteRdSforMySqlProxy =
        genForDeleteRdSforMySqlProxy();

    private static HttpRequestDef<DeleteRdSforMySqlProxyRequest, DeleteRdSforMySqlProxyResponse> genForDeleteRdSforMySqlProxy() {
        // basic
        HttpRequestDef.Builder<DeleteRdSforMySqlProxyRequest, DeleteRdSforMySqlProxyResponse> builder = HttpRequestDef
            .builder(HttpMethod.DELETE, DeleteRdSforMySqlProxyRequest.class, DeleteRdSforMySqlProxyResponse.class)
            .withName("DeleteRdSforMySqlProxy")
            .withUri("/v3/{project_id}/instances/{instance_id}/proxy/{proxy_id}")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteRdSforMySqlProxyRequest::getInstanceId,
                DeleteRdSforMySqlProxyRequest::setInstanceId));
        builder.<String>withRequestField("proxy_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteRdSforMySqlProxyRequest::getProxyId,
                DeleteRdSforMySqlProxyRequest::setProxyId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteRdSforMySqlProxyRequest::getXLanguage,
                DeleteRdSforMySqlProxyRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeleteSqlLimitRequest, DeleteSqlLimitResponse> deleteSqlLimit =
        genForDeleteSqlLimit();

    private static HttpRequestDef<DeleteSqlLimitRequest, DeleteSqlLimitResponse> genForDeleteSqlLimit() {
        // basic
        HttpRequestDef.Builder<DeleteSqlLimitRequest, DeleteSqlLimitResponse> builder =
            HttpRequestDef.builder(HttpMethod.DELETE, DeleteSqlLimitRequest.class, DeleteSqlLimitResponse.class)
                .withName("DeleteSqlLimit")
                .withUri("/v3/{project_id}/instances/{instance_id}/sql-limit")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteSqlLimitRequest::getInstanceId, DeleteSqlLimitRequest::setInstanceId));
        builder.<DeleteSqlLimitRuleReqV3>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(DeleteSqlLimitRuleReqV3.class),
            f -> f.withMarshaller(DeleteSqlLimitRequest::getBody, DeleteSqlLimitRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DownloadErrorlogRequest, DownloadErrorlogResponse> downloadErrorlog =
        genForDownloadErrorlog();

    private static HttpRequestDef<DownloadErrorlogRequest, DownloadErrorlogResponse> genForDownloadErrorlog() {
        // basic
        HttpRequestDef.Builder<DownloadErrorlogRequest, DownloadErrorlogResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, DownloadErrorlogRequest.class, DownloadErrorlogResponse.class)
                .withName("DownloadErrorlog")
                .withUri("/v3/{project_id}/instances/{instance_id}/errorlog-download")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DownloadErrorlogRequest::getInstanceId, DownloadErrorlogRequest::setInstanceId));
        builder.<DownloadErrorlogRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(DownloadErrorlogRequest.XLanguageEnum.class),
            f -> f.withMarshaller(DownloadErrorlogRequest::getXLanguage, DownloadErrorlogRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DownloadSlowlogRequest, DownloadSlowlogResponse> downloadSlowlog =
        genForDownloadSlowlog();

    private static HttpRequestDef<DownloadSlowlogRequest, DownloadSlowlogResponse> genForDownloadSlowlog() {
        // basic
        HttpRequestDef.Builder<DownloadSlowlogRequest, DownloadSlowlogResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, DownloadSlowlogRequest.class, DownloadSlowlogResponse.class)
                .withName("DownloadSlowlog")
                .withUri("/v3/{project_id}/instances/{instance_id}/slowlog-download")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DownloadSlowlogRequest::getInstanceId, DownloadSlowlogRequest::setInstanceId));
        builder.<DownloadSlowlogRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(DownloadSlowlogRequest.XLanguageEnum.class),
            f -> f.withMarshaller(DownloadSlowlogRequest::getXLanguage, DownloadSlowlogRequest::setXLanguage));
        builder.<SlowlogDownloadRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(SlowlogDownloadRequest.class),
            f -> f.withMarshaller(DownloadSlowlogRequest::getBody, DownloadSlowlogRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<EnableConfigurationRequest, EnableConfigurationResponse> enableConfiguration =
        genForEnableConfiguration();

    private static HttpRequestDef<EnableConfigurationRequest, EnableConfigurationResponse> genForEnableConfiguration() {
        // basic
        HttpRequestDef.Builder<EnableConfigurationRequest, EnableConfigurationResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, EnableConfigurationRequest.class, EnableConfigurationResponse.class)
                .withName("EnableConfiguration")
                .withUri("/v3/{project_id}/configurations/{config_id}/apply")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("config_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(EnableConfigurationRequest::getConfigId, EnableConfigurationRequest::setConfigId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(EnableConfigurationRequest::getXLanguage, EnableConfigurationRequest::setXLanguage));
        builder.<ApplyConfigurationRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ApplyConfigurationRequest.class),
            f -> f.withMarshaller(EnableConfigurationRequest::getBody, EnableConfigurationRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ExecuteOptimizeTableSpaceRequest, ExecuteOptimizeTableSpaceResponse> executeOptimizeTableSpace =
        genForExecuteOptimizeTableSpace();

    private static HttpRequestDef<ExecuteOptimizeTableSpaceRequest, ExecuteOptimizeTableSpaceResponse> genForExecuteOptimizeTableSpace() {
        // basic
        HttpRequestDef.Builder<ExecuteOptimizeTableSpaceRequest, ExecuteOptimizeTableSpaceResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST,
                    ExecuteOptimizeTableSpaceRequest.class,
                    ExecuteOptimizeTableSpaceResponse.class)
                .withName("ExecuteOptimizeTableSpace")
                .withUri("/v3/{project_id}/instances/{instance_id}/optimize/table")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ExecuteOptimizeTableSpaceRequest::getInstanceId,
                ExecuteOptimizeTableSpaceRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ExecuteOptimizeTableSpaceRequest::getXLanguage,
                ExecuteOptimizeTableSpaceRequest::setXLanguage));
        builder.<ExecuteOptimizeTableSpaceRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ExecuteOptimizeTableSpaceRequestBody.class),
            f -> f.withMarshaller(ExecuteOptimizeTableSpaceRequest::getBody,
                ExecuteOptimizeTableSpaceRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<GetInstancesOpsMetricNamesRequest, GetInstancesOpsMetricNamesResponse> getInstancesOpsMetricNames =
        genForGetInstancesOpsMetricNames();

    private static HttpRequestDef<GetInstancesOpsMetricNamesRequest, GetInstancesOpsMetricNamesResponse> genForGetInstancesOpsMetricNames() {
        // basic
        HttpRequestDef.Builder<GetInstancesOpsMetricNamesRequest, GetInstancesOpsMetricNamesResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    GetInstancesOpsMetricNamesRequest.class,
                    GetInstancesOpsMetricNamesResponse.class)
                .withName("GetInstancesOpsMetricNames")
                .withUri("/v3/{project_id}/instances/{instance_id}/ops/metric-names")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(GetInstancesOpsMetricNamesRequest::getInstanceId,
                GetInstancesOpsMetricNamesRequest::setInstanceId));
        builder.<String>withRequestField("metric_group",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(GetInstancesOpsMetricNamesRequest::getMetricGroup,
                GetInstancesOpsMetricNamesRequest::setMetricGroup));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(GetInstancesOpsMetricNamesRequest::getXLanguage,
                GetInstancesOpsMetricNamesRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListAuditlogsRequest, ListAuditlogsResponse> listAuditlogs =
        genForListAuditlogs();

    private static HttpRequestDef<ListAuditlogsRequest, ListAuditlogsResponse> genForListAuditlogs() {
        // basic
        HttpRequestDef.Builder<ListAuditlogsRequest, ListAuditlogsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListAuditlogsRequest.class, ListAuditlogsResponse.class)
                .withName("ListAuditlogs")
                .withUri("/v3/{project_id}/instances/{instance_id}/auditlog")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListAuditlogsRequest::getInstanceId, ListAuditlogsRequest::setInstanceId));
        builder.<String>withRequestField("start_time",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListAuditlogsRequest::getStartTime, ListAuditlogsRequest::setStartTime));
        builder.<String>withRequestField("end_time",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListAuditlogsRequest::getEndTime, ListAuditlogsRequest::setEndTime));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListAuditlogsRequest::getOffset, ListAuditlogsRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListAuditlogsRequest::getLimit, ListAuditlogsRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListAuditlogsRequest::getXLanguage, ListAuditlogsRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListAutoScalingHistoryRequest, ListAutoScalingHistoryResponse> listAutoScalingHistory =
        genForListAutoScalingHistory();

    private static HttpRequestDef<ListAutoScalingHistoryRequest, ListAutoScalingHistoryResponse> genForListAutoScalingHistory() {
        // basic
        HttpRequestDef.Builder<ListAutoScalingHistoryRequest, ListAutoScalingHistoryResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListAutoScalingHistoryRequest.class, ListAutoScalingHistoryResponse.class)
            .withName("ListAutoScalingHistory")
            .withUri("/v3/{project_id}/instances/{instance_id}/auto-scaling/history")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListAutoScalingHistoryRequest::getInstanceId,
                ListAutoScalingHistoryRequest::setInstanceId));
        builder.<String>withRequestField("strategy_type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListAutoScalingHistoryRequest::getStrategyType,
                ListAutoScalingHistoryRequest::setStrategyType));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListAutoScalingHistoryRequest::getOffset, ListAutoScalingHistoryRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListAutoScalingHistoryRequest::getLimit, ListAutoScalingHistoryRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListAutoScalingHistoryRequest::getXLanguage,
                ListAutoScalingHistoryRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListAutoScalingPolicyRequest, ListAutoScalingPolicyResponse> listAutoScalingPolicy =
        genForListAutoScalingPolicy();

    private static HttpRequestDef<ListAutoScalingPolicyRequest, ListAutoScalingPolicyResponse> genForListAutoScalingPolicy() {
        // basic
        HttpRequestDef.Builder<ListAutoScalingPolicyRequest, ListAutoScalingPolicyResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListAutoScalingPolicyRequest.class, ListAutoScalingPolicyResponse.class)
            .withName("ListAutoScalingPolicy")
            .withUri("/v3/{project_id}/instances/{instance_id}/auto-scaling/policy")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListAutoScalingPolicyRequest::getInstanceId,
                ListAutoScalingPolicyRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListAutoScalingPolicyRequest::getXLanguage,
                ListAutoScalingPolicyRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListAvailableManagementIpCidrRequest, ListAvailableManagementIpCidrResponse> listAvailableManagementIpCidr =
        genForListAvailableManagementIpCidr();

    private static HttpRequestDef<ListAvailableManagementIpCidrRequest, ListAvailableManagementIpCidrResponse> genForListAvailableManagementIpCidr() {
        // basic
        HttpRequestDef.Builder<ListAvailableManagementIpCidrRequest, ListAvailableManagementIpCidrResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ListAvailableManagementIpCidrRequest.class,
                    ListAvailableManagementIpCidrResponse.class)
                .withName("ListAvailableManagementIpCidr")
                .withUri("/v3/{project_id}/available-management-ip-cidr")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("vpc_id",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListAvailableManagementIpCidrRequest::getVpcId,
                ListAvailableManagementIpCidrRequest::setVpcId));
        builder.<String>withRequestField("subnet_id",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListAvailableManagementIpCidrRequest::getSubnetId,
                ListAvailableManagementIpCidrRequest::setSubnetId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListAvailableManagementIpCidrRequest::getXLanguage,
                ListAvailableManagementIpCidrRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListBackupTransfersRequest, ListBackupTransfersResponse> listBackupTransfers =
        genForListBackupTransfers();

    private static HttpRequestDef<ListBackupTransfersRequest, ListBackupTransfersResponse> genForListBackupTransfers() {
        // basic
        HttpRequestDef.Builder<ListBackupTransfersRequest, ListBackupTransfersResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListBackupTransfersRequest.class, ListBackupTransfersResponse.class)
                .withName("ListBackupTransfers")
                .withUri("/v3/{project_id}/transfer-info")
                .withContentType("application/json");

        // requests
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListBackupTransfersRequest::getLimit, ListBackupTransfersRequest::setLimit));
        builder.<String>withRequestField("order_field",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListBackupTransfersRequest::getOrderField,
                ListBackupTransfersRequest::setOrderField));
        builder.<String>withRequestField("order_rule",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListBackupTransfersRequest::getOrderRule, ListBackupTransfersRequest::setOrderRule));
        builder.<String>withRequestField("filter_field",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListBackupTransfersRequest::getFilterField,
                ListBackupTransfersRequest::setFilterField));
        builder.<String>withRequestField("filter_content",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListBackupTransfersRequest::getFilterContent,
                ListBackupTransfersRequest::setFilterContent));
        builder.<Long>withRequestField("begin_time",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Long.class),
            f -> f.withMarshaller(ListBackupTransfersRequest::getBeginTime, ListBackupTransfersRequest::setBeginTime));
        builder.<Long>withRequestField("end_time",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Long.class),
            f -> f.withMarshaller(ListBackupTransfersRequest::getEndTime, ListBackupTransfersRequest::setEndTime));
        builder.<ListBackupTransfersRequest.TransferTypeEnum>withRequestField("transfer_type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListBackupTransfersRequest.TransferTypeEnum.class),
            f -> f.withMarshaller(ListBackupTransfersRequest::getTransferType,
                ListBackupTransfersRequest::setTransferType));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListBackupTransfersRequest::getOffset, ListBackupTransfersRequest::setOffset));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListBackupTransfersRequest::getXLanguage, ListBackupTransfersRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListBackupsRequest, ListBackupsResponse> listBackups = genForListBackups();

    private static HttpRequestDef<ListBackupsRequest, ListBackupsResponse> genForListBackups() {
        // basic
        HttpRequestDef.Builder<ListBackupsRequest, ListBackupsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListBackupsRequest.class, ListBackupsResponse.class)
                .withName("ListBackups")
                .withUri("/v3/{project_id}/backups")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListBackupsRequest::getInstanceId, ListBackupsRequest::setInstanceId));
        builder.<String>withRequestField("backup_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListBackupsRequest::getBackupId, ListBackupsRequest::setBackupId));
        builder.<ListBackupsRequest.BackupTypeEnum>withRequestField("backup_type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListBackupsRequest.BackupTypeEnum.class),
            f -> f.withMarshaller(ListBackupsRequest::getBackupType, ListBackupsRequest::setBackupType));
        builder.<ListBackupsRequest.StatusEnum>withRequestField("status",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListBackupsRequest.StatusEnum.class),
            f -> f.withMarshaller(ListBackupsRequest::getStatus, ListBackupsRequest::setStatus));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListBackupsRequest::getOffset, ListBackupsRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListBackupsRequest::getLimit, ListBackupsRequest::setLimit));
        builder.<String>withRequestField("begin_time",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListBackupsRequest::getBeginTime, ListBackupsRequest::setBeginTime));
        builder.<String>withRequestField("end_time",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListBackupsRequest::getEndTime, ListBackupsRequest::setEndTime));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListBackupsRequest::getXLanguage, ListBackupsRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListCollationsRequest, ListCollationsResponse> listCollations =
        genForListCollations();

    private static HttpRequestDef<ListCollationsRequest, ListCollationsResponse> genForListCollations() {
        // basic
        HttpRequestDef.Builder<ListCollationsRequest, ListCollationsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListCollationsRequest.class, ListCollationsResponse.class)
                .withName("ListCollations")
                .withUri("/v3/{project_id}/collations")
                .withContentType("application/json");

        // requests
        builder.<ListCollationsRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListCollationsRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ListCollationsRequest::getXLanguage, ListCollationsRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListComputeResourceRequest, ListComputeResourceResponse> listComputeResource =
        genForListComputeResource();

    private static HttpRequestDef<ListComputeResourceRequest, ListComputeResourceResponse> genForListComputeResource() {
        // basic
        HttpRequestDef.Builder<ListComputeResourceRequest, ListComputeResourceResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListComputeResourceRequest.class, ListComputeResourceResponse.class)
                .withName("ListComputeResource")
                .withUri("/v3/{project_id}/resource-package")
                .withContentType("application/json");

        // requests
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListComputeResourceRequest::getLimit, ListComputeResourceRequest::setLimit));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListComputeResourceRequest::getOffset, ListComputeResourceRequest::setOffset));
        builder.<String>withRequestField("engine",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListComputeResourceRequest::getEngine, ListComputeResourceRequest::setEngine));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListConfigurationApplyHistoriesRequest, ListConfigurationApplyHistoriesResponse> listConfigurationApplyHistories =
        genForListConfigurationApplyHistories();

    private static HttpRequestDef<ListConfigurationApplyHistoriesRequest, ListConfigurationApplyHistoriesResponse> genForListConfigurationApplyHistories() {
        // basic
        HttpRequestDef.Builder<ListConfigurationApplyHistoriesRequest, ListConfigurationApplyHistoriesResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ListConfigurationApplyHistoriesRequest.class,
                    ListConfigurationApplyHistoriesResponse.class)
                .withName("ListConfigurationApplyHistories")
                .withUri("/v3/{project_id}/configurations/{config_id}/apply-histories")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("config_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListConfigurationApplyHistoriesRequest::getConfigId,
                ListConfigurationApplyHistoriesRequest::setConfigId));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListConfigurationApplyHistoriesRequest::getOffset,
                ListConfigurationApplyHistoriesRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListConfigurationApplyHistoriesRequest::getLimit,
                ListConfigurationApplyHistoriesRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListConfigurationApplyHistoriesRequest::getXLanguage,
                ListConfigurationApplyHistoriesRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListConfigurationsRequest, ListConfigurationsResponse> listConfigurations =
        genForListConfigurations();

    private static HttpRequestDef<ListConfigurationsRequest, ListConfigurationsResponse> genForListConfigurations() {
        // basic
        HttpRequestDef.Builder<ListConfigurationsRequest, ListConfigurationsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListConfigurationsRequest.class, ListConfigurationsResponse.class)
                .withName("ListConfigurations")
                .withUri("/v3/{project_id}/configurations")
                .withContentType("application/json");

        // requests
        builder.<ListConfigurationsRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListConfigurationsRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ListConfigurationsRequest::getXLanguage, ListConfigurationsRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListDatastoresRequest, ListDatastoresResponse> listDatastores =
        genForListDatastores();

    private static HttpRequestDef<ListDatastoresRequest, ListDatastoresResponse> genForListDatastores() {
        // basic
        HttpRequestDef.Builder<ListDatastoresRequest, ListDatastoresResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListDatastoresRequest.class, ListDatastoresResponse.class)
                .withName("ListDatastores")
                .withUri("/v3/{project_id}/datastores/{database_name}")
                .withContentType("application/json");

        // requests
        builder.<ListDatastoresRequest.DatabaseNameEnum>withRequestField("database_name",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ListDatastoresRequest.DatabaseNameEnum.class),
            f -> f.withMarshaller(ListDatastoresRequest::getDatabaseName, ListDatastoresRequest::setDatabaseName));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDatastoresRequest::getXLanguage, ListDatastoresRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListDrInfosRequest, ListDrInfosResponse> listDrInfos = genForListDrInfos();

    private static HttpRequestDef<ListDrInfosRequest, ListDrInfosResponse> genForListDrInfos() {
        // basic
        HttpRequestDef.Builder<ListDrInfosRequest, ListDrInfosResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, ListDrInfosRequest.class, ListDrInfosResponse.class)
                .withName("ListDrInfos")
                .withUri("/v3/{project_id}/instances/disaster-recovery-infos")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDrInfosRequest::getXLanguage, ListDrInfosRequest::setXLanguage));
        builder.<QueryDRInfoRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(QueryDRInfoRequest.class),
            f -> f.withMarshaller(ListDrInfosRequest::getBody, ListDrInfosRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListDrRelationsRequest, ListDrRelationsResponse> listDrRelations =
        genForListDrRelations();

    private static HttpRequestDef<ListDrRelationsRequest, ListDrRelationsResponse> genForListDrRelations() {
        // basic
        HttpRequestDef.Builder<ListDrRelationsRequest, ListDrRelationsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListDrRelationsRequest.class, ListDrRelationsResponse.class)
                .withName("ListDrRelations")
                .withUri("/v3/{project_id}/instances/disaster-recovery-relation")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDrRelationsRequest::getXLanguage, ListDrRelationsRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListEngineFlavorsRequest, ListEngineFlavorsResponse> listEngineFlavors =
        genForListEngineFlavors();

    private static HttpRequestDef<ListEngineFlavorsRequest, ListEngineFlavorsResponse> genForListEngineFlavors() {
        // basic
        HttpRequestDef.Builder<ListEngineFlavorsRequest, ListEngineFlavorsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListEngineFlavorsRequest.class, ListEngineFlavorsResponse.class)
                .withName("ListEngineFlavors")
                .withUri("/v3/{project_id}/instances/{instance_id}/available-flavors")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListEngineFlavorsRequest::getInstanceId, ListEngineFlavorsRequest::setInstanceId));
        builder.<String>withRequestField("availability_zone_ids",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListEngineFlavorsRequest::getAvailabilityZoneIds,
                ListEngineFlavorsRequest::setAvailabilityZoneIds));
        builder.<String>withRequestField("ha_mode",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListEngineFlavorsRequest::getHaMode, ListEngineFlavorsRequest::setHaMode));
        builder.<String>withRequestField("spec_code_like",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListEngineFlavorsRequest::getSpecCodeLike,
                ListEngineFlavorsRequest::setSpecCodeLike));
        builder.<String>withRequestField("flavor_category_type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListEngineFlavorsRequest::getFlavorCategoryType,
                ListEngineFlavorsRequest::setFlavorCategoryType));
        builder.<Boolean>withRequestField("is_rha_flavor",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Boolean.class),
            f -> f.withMarshaller(ListEngineFlavorsRequest::getIsRhaFlavor, ListEngineFlavorsRequest::setIsRhaFlavor));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListEngineFlavorsRequest::getOffset, ListEngineFlavorsRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListEngineFlavorsRequest::getLimit, ListEngineFlavorsRequest::setLimit));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListErrorLogsRequest, ListErrorLogsResponse> listErrorLogs =
        genForListErrorLogs();

    private static HttpRequestDef<ListErrorLogsRequest, ListErrorLogsResponse> genForListErrorLogs() {
        // basic
        HttpRequestDef.Builder<ListErrorLogsRequest, ListErrorLogsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListErrorLogsRequest.class, ListErrorLogsResponse.class)
                .withName("ListErrorLogs")
                .withUri("/v3/{project_id}/instances/{instance_id}/errorlog")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListErrorLogsRequest::getInstanceId, ListErrorLogsRequest::setInstanceId));
        builder.<String>withRequestField("start_date",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListErrorLogsRequest::getStartDate, ListErrorLogsRequest::setStartDate));
        builder.<String>withRequestField("end_date",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListErrorLogsRequest::getEndDate, ListErrorLogsRequest::setEndDate));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListErrorLogsRequest::getOffset, ListErrorLogsRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListErrorLogsRequest::getLimit, ListErrorLogsRequest::setLimit));
        builder.<ListErrorLogsRequest.LevelEnum>withRequestField("level",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListErrorLogsRequest.LevelEnum.class),
            f -> f.withMarshaller(ListErrorLogsRequest::getLevel, ListErrorLogsRequest::setLevel));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListErrorLogsRequest::getXLanguage, ListErrorLogsRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListErrorLogsNewRequest, ListErrorLogsNewResponse> listErrorLogsNew =
        genForListErrorLogsNew();

    private static HttpRequestDef<ListErrorLogsNewRequest, ListErrorLogsNewResponse> genForListErrorLogsNew() {
        // basic
        HttpRequestDef.Builder<ListErrorLogsNewRequest, ListErrorLogsNewResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListErrorLogsNewRequest.class, ListErrorLogsNewResponse.class)
                .withName("ListErrorLogsNew")
                .withUri("/v3.1/{project_id}/instances/{instance_id}/errorlog")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListErrorLogsNewRequest::getInstanceId, ListErrorLogsNewRequest::setInstanceId));
        builder.<String>withRequestField("start_date",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListErrorLogsNewRequest::getStartDate, ListErrorLogsNewRequest::setStartDate));
        builder.<String>withRequestField("end_date",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListErrorLogsNewRequest::getEndDate, ListErrorLogsNewRequest::setEndDate));
        builder.<Long>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Long.class),
            f -> f.withMarshaller(ListErrorLogsNewRequest::getOffset, ListErrorLogsNewRequest::setOffset));
        builder.<Long>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Long.class),
            f -> f.withMarshaller(ListErrorLogsNewRequest::getLimit, ListErrorLogsNewRequest::setLimit));
        builder.<ListErrorLogsNewRequest.LevelEnum>withRequestField("level",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListErrorLogsNewRequest.LevelEnum.class),
            f -> f.withMarshaller(ListErrorLogsNewRequest::getLevel, ListErrorLogsNewRequest::setLevel));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListErrorLogsNewRequest::getXLanguage, ListErrorLogsNewRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListErrorlogForLtsRequest, ListErrorlogForLtsResponse> listErrorlogForLts =
        genForListErrorlogForLts();

    private static HttpRequestDef<ListErrorlogForLtsRequest, ListErrorlogForLtsResponse> genForListErrorlogForLts() {
        // basic
        HttpRequestDef.Builder<ListErrorlogForLtsRequest, ListErrorlogForLtsResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, ListErrorlogForLtsRequest.class, ListErrorlogForLtsResponse.class)
                .withName("ListErrorlogForLts")
                .withUri("/v3/{project_id}/instances/{instance_id}/error-logs")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListErrorlogForLtsRequest::getInstanceId, ListErrorlogForLtsRequest::setInstanceId));
        builder.<ListErrorlogForLtsRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListErrorlogForLtsRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ListErrorlogForLtsRequest::getXLanguage, ListErrorlogForLtsRequest::setXLanguage));
        builder.<ErrorlogForLtsRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ErrorlogForLtsRequest.class),
            f -> f.withMarshaller(ListErrorlogForLtsRequest::getBody, ListErrorlogForLtsRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListFlavorsRequest, ListFlavorsResponse> listFlavors = genForListFlavors();

    private static HttpRequestDef<ListFlavorsRequest, ListFlavorsResponse> genForListFlavors() {
        // basic
        HttpRequestDef.Builder<ListFlavorsRequest, ListFlavorsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListFlavorsRequest.class, ListFlavorsResponse.class)
                .withName("ListFlavors")
                .withUri("/v3/{project_id}/flavors/{database_name}")
                .withContentType("application/json");

        // requests
        builder.<ListFlavorsRequest.DatabaseNameEnum>withRequestField("database_name",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ListFlavorsRequest.DatabaseNameEnum.class),
            f -> f.withMarshaller(ListFlavorsRequest::getDatabaseName, ListFlavorsRequest::setDatabaseName));
        builder.<String>withRequestField("version_name",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListFlavorsRequest::getVersionName, ListFlavorsRequest::setVersionName));
        builder.<String>withRequestField("spec_code",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListFlavorsRequest::getSpecCode, ListFlavorsRequest::setSpecCode));
        builder.<String>withRequestField("is_serverless",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListFlavorsRequest::getIsServerless, ListFlavorsRequest::setIsServerless));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListFlavorsRequest::getXLanguage, ListFlavorsRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListFlavorsResizeRequest, ListFlavorsResizeResponse> listFlavorsResize =
        genForListFlavorsResize();

    private static HttpRequestDef<ListFlavorsResizeRequest, ListFlavorsResizeResponse> genForListFlavorsResize() {
        // basic
        HttpRequestDef.Builder<ListFlavorsResizeRequest, ListFlavorsResizeResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListFlavorsResizeRequest.class, ListFlavorsResizeResponse.class)
                .withName("ListFlavorsResize")
                .withUri("/v3/{project_id}/instances/{instance_id}/flavors-resize")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListFlavorsResizeRequest::getInstanceId, ListFlavorsResizeRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListFlavorsResizeRequest::getXLanguage, ListFlavorsResizeRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListHistoryDatabaseRequest, ListHistoryDatabaseResponse> listHistoryDatabase =
        genForListHistoryDatabase();

    private static HttpRequestDef<ListHistoryDatabaseRequest, ListHistoryDatabaseResponse> genForListHistoryDatabase() {
        // basic
        HttpRequestDef.Builder<ListHistoryDatabaseRequest, ListHistoryDatabaseResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, ListHistoryDatabaseRequest.class, ListHistoryDatabaseResponse.class)
                .withName("ListHistoryDatabase")
                .withUri("/v3/{project_id}/{engine}/instances/history/databases")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("engine",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListHistoryDatabaseRequest::getEngine, ListHistoryDatabaseRequest::setEngine));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListHistoryDatabaseRequest::getXLanguage, ListHistoryDatabaseRequest::setXLanguage));
        builder.<PostgreSQLHistoryDatabaseRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(PostgreSQLHistoryDatabaseRequest.class),
            f -> f.withMarshaller(ListHistoryDatabaseRequest::getBody, ListHistoryDatabaseRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListHistorySessionsRequest, ListHistorySessionsResponse> listHistorySessions =
        genForListHistorySessions();

    private static HttpRequestDef<ListHistorySessionsRequest, ListHistorySessionsResponse> genForListHistorySessions() {
        // basic
        HttpRequestDef.Builder<ListHistorySessionsRequest, ListHistorySessionsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListHistorySessionsRequest.class, ListHistorySessionsResponse.class)
                .withName("ListHistorySessions")
                .withUri("/v3/{project_id}/instances/{instance_id}/history-session")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListHistorySessionsRequest::getInstanceId,
                ListHistorySessionsRequest::setInstanceId));
        builder.<String>withRequestField("pid",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListHistorySessionsRequest::getPid, ListHistorySessionsRequest::setPid));
        builder.<String>withRequestField("user_name",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListHistorySessionsRequest::getUserName, ListHistorySessionsRequest::setUserName));
        builder.<String>withRequestField("database_name",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListHistorySessionsRequest::getDatabaseName,
                ListHistorySessionsRequest::setDatabaseName));
        builder.<Long>withRequestField("start_time",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Long.class),
            f -> f.withMarshaller(ListHistorySessionsRequest::getStartTime, ListHistorySessionsRequest::setStartTime));
        builder.<Long>withRequestField("end_time",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Long.class),
            f -> f.withMarshaller(ListHistorySessionsRequest::getEndTime, ListHistorySessionsRequest::setEndTime));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListHistorySessionsRequest::getOffset, ListHistorySessionsRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListHistorySessionsRequest::getLimit, ListHistorySessionsRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListHistorySessionsRequest::getXLanguage, ListHistorySessionsRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListHistoryTopSqlsRequest, ListHistoryTopSqlsResponse> listHistoryTopSqls =
        genForListHistoryTopSqls();

    private static HttpRequestDef<ListHistoryTopSqlsRequest, ListHistoryTopSqlsResponse> genForListHistoryTopSqls() {
        // basic
        HttpRequestDef.Builder<ListHistoryTopSqlsRequest, ListHistoryTopSqlsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListHistoryTopSqlsRequest.class, ListHistoryTopSqlsResponse.class)
                .withName("ListHistoryTopSqls")
                .withUri("/v3/{project_id}/instances/{instance_id}/history-top-sql")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListHistoryTopSqlsRequest::getInstanceId, ListHistoryTopSqlsRequest::setInstanceId));
        builder.<String>withRequestField("user_name",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListHistoryTopSqlsRequest::getUserName, ListHistoryTopSqlsRequest::setUserName));
        builder.<String>withRequestField("database_name",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListHistoryTopSqlsRequest::getDatabaseName,
                ListHistoryTopSqlsRequest::setDatabaseName));
        builder.<Long>withRequestField("start_time",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Long.class),
            f -> f.withMarshaller(ListHistoryTopSqlsRequest::getStartTime, ListHistoryTopSqlsRequest::setStartTime));
        builder.<Long>withRequestField("end_time",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Long.class),
            f -> f.withMarshaller(ListHistoryTopSqlsRequest::getEndTime, ListHistoryTopSqlsRequest::setEndTime));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListHistoryTopSqlsRequest::getOffset, ListHistoryTopSqlsRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListHistoryTopSqlsRequest::getLimit, ListHistoryTopSqlsRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListHistoryTopSqlsRequest::getXLanguage, ListHistoryTopSqlsRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListHistoryWaitEventsRequest, ListHistoryWaitEventsResponse> listHistoryWaitEvents =
        genForListHistoryWaitEvents();

    private static HttpRequestDef<ListHistoryWaitEventsRequest, ListHistoryWaitEventsResponse> genForListHistoryWaitEvents() {
        // basic
        HttpRequestDef.Builder<ListHistoryWaitEventsRequest, ListHistoryWaitEventsResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListHistoryWaitEventsRequest.class, ListHistoryWaitEventsResponse.class)
            .withName("ListHistoryWaitEvents")
            .withUri("/v3/{project_id}/instances/{instance_id}/history-wait-event")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListHistoryWaitEventsRequest::getInstanceId,
                ListHistoryWaitEventsRequest::setInstanceId));
        builder.<Long>withRequestField("start_time",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Long.class),
            f -> f.withMarshaller(ListHistoryWaitEventsRequest::getStartTime,
                ListHistoryWaitEventsRequest::setStartTime));
        builder.<Long>withRequestField("end_time",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Long.class),
            f -> f.withMarshaller(ListHistoryWaitEventsRequest::getEndTime, ListHistoryWaitEventsRequest::setEndTime));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListHistoryWaitEventsRequest::getOffset, ListHistoryWaitEventsRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListHistoryWaitEventsRequest::getLimit, ListHistoryWaitEventsRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListHistoryWaitEventsRequest::getXLanguage,
                ListHistoryWaitEventsRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListInspectionHistoriesRequest, ListInspectionHistoriesResponse> listInspectionHistories =
        genForListInspectionHistories();

    private static HttpRequestDef<ListInspectionHistoriesRequest, ListInspectionHistoriesResponse> genForListInspectionHistories() {
        // basic
        HttpRequestDef.Builder<ListInspectionHistoriesRequest, ListInspectionHistoriesResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListInspectionHistoriesRequest.class, ListInspectionHistoriesResponse.class)
            .withName("ListInspectionHistories")
            .withUri("/v3/{project_id}/instances/{instance_id}/major-version/inspection-histories")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInspectionHistoriesRequest::getInstanceId,
                ListInspectionHistoriesRequest::setInstanceId));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListInspectionHistoriesRequest::getOffset,
                ListInspectionHistoriesRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListInspectionHistoriesRequest::getLimit, ListInspectionHistoriesRequest::setLimit));
        builder.<String>withRequestField("order",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInspectionHistoriesRequest::getOrder, ListInspectionHistoriesRequest::setOrder));
        builder.<String>withRequestField("sort_field",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInspectionHistoriesRequest::getSortField,
                ListInspectionHistoriesRequest::setSortField));
        builder.<String>withRequestField("target_version",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInspectionHistoriesRequest::getTargetVersion,
                ListInspectionHistoriesRequest::setTargetVersion));
        builder.<Boolean>withRequestField("is_available",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Boolean.class),
            f -> f.withMarshaller(ListInspectionHistoriesRequest::getIsAvailable,
                ListInspectionHistoriesRequest::setIsAvailable));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInspectionHistoriesRequest::getXLanguage,
                ListInspectionHistoriesRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListInstanceBackupSummaryRequest, ListInstanceBackupSummaryResponse> listInstanceBackupSummary =
        genForListInstanceBackupSummary();

    private static HttpRequestDef<ListInstanceBackupSummaryRequest, ListInstanceBackupSummaryResponse> genForListInstanceBackupSummary() {
        // basic
        HttpRequestDef.Builder<ListInstanceBackupSummaryRequest, ListInstanceBackupSummaryResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ListInstanceBackupSummaryRequest.class,
                    ListInstanceBackupSummaryResponse.class)
                .withName("ListInstanceBackupSummary")
                .withUri("/v3/{project_id}/instances/backups/summary")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("engine",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInstanceBackupSummaryRequest::getEngine,
                ListInstanceBackupSummaryRequest::setEngine));
        builder.<String>withRequestField("order_field",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInstanceBackupSummaryRequest::getOrderField,
                ListInstanceBackupSummaryRequest::setOrderField));
        builder.<String>withRequestField("order_rule",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInstanceBackupSummaryRequest::getOrderRule,
                ListInstanceBackupSummaryRequest::setOrderRule));
        builder.<String>withRequestField("instance_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInstanceBackupSummaryRequest::getInstanceId,
                ListInstanceBackupSummaryRequest::setInstanceId));
        builder.<String>withRequestField("instance_name",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInstanceBackupSummaryRequest::getInstanceName,
                ListInstanceBackupSummaryRequest::setInstanceName));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListInstanceBackupSummaryRequest::getOffset,
                ListInstanceBackupSummaryRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListInstanceBackupSummaryRequest::getLimit,
                ListInstanceBackupSummaryRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInstanceBackupSummaryRequest::getXLanguage,
                ListInstanceBackupSummaryRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListInstanceDiagnosisRequest, ListInstanceDiagnosisResponse> listInstanceDiagnosis =
        genForListInstanceDiagnosis();

    private static HttpRequestDef<ListInstanceDiagnosisRequest, ListInstanceDiagnosisResponse> genForListInstanceDiagnosis() {
        // basic
        HttpRequestDef.Builder<ListInstanceDiagnosisRequest, ListInstanceDiagnosisResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListInstanceDiagnosisRequest.class, ListInstanceDiagnosisResponse.class)
            .withName("ListInstanceDiagnosis")
            .withUri("/v3/{project_id}/instances/diagnosis")
            .withContentType("application/json");

        // requests
        builder.<ListInstanceDiagnosisRequest.EngineEnum>withRequestField("engine",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ListInstanceDiagnosisRequest.EngineEnum.class),
            f -> f.withMarshaller(ListInstanceDiagnosisRequest::getEngine, ListInstanceDiagnosisRequest::setEngine));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListInstanceParamHistoriesRequest, ListInstanceParamHistoriesResponse> listInstanceParamHistories =
        genForListInstanceParamHistories();

    private static HttpRequestDef<ListInstanceParamHistoriesRequest, ListInstanceParamHistoriesResponse> genForListInstanceParamHistories() {
        // basic
        HttpRequestDef.Builder<ListInstanceParamHistoriesRequest, ListInstanceParamHistoriesResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ListInstanceParamHistoriesRequest.class,
                    ListInstanceParamHistoriesResponse.class)
                .withName("ListInstanceParamHistories")
                .withUri("/v3/{project_id}/instances/{instance_id}/configuration-histories")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInstanceParamHistoriesRequest::getInstanceId,
                ListInstanceParamHistoriesRequest::setInstanceId));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListInstanceParamHistoriesRequest::getOffset,
                ListInstanceParamHistoriesRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListInstanceParamHistoriesRequest::getLimit,
                ListInstanceParamHistoriesRequest::setLimit));
        builder.<String>withRequestField("start_time",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInstanceParamHistoriesRequest::getStartTime,
                ListInstanceParamHistoriesRequest::setStartTime));
        builder.<String>withRequestField("end_time",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInstanceParamHistoriesRequest::getEndTime,
                ListInstanceParamHistoriesRequest::setEndTime));
        builder.<String>withRequestField("param_name",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInstanceParamHistoriesRequest::getParamName,
                ListInstanceParamHistoriesRequest::setParamName));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListInstanceTagsRequest, ListInstanceTagsResponse> listInstanceTags =
        genForListInstanceTags();

    private static HttpRequestDef<ListInstanceTagsRequest, ListInstanceTagsResponse> genForListInstanceTags() {
        // basic
        HttpRequestDef.Builder<ListInstanceTagsRequest, ListInstanceTagsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListInstanceTagsRequest.class, ListInstanceTagsResponse.class)
                .withName("ListInstanceTags")
                .withUri("/v3/{project_id}/instances/{instance_id}/tags")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInstanceTagsRequest::getInstanceId, ListInstanceTagsRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInstanceTagsRequest::getXLanguage, ListInstanceTagsRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListInstancesRequest, ListInstancesResponse> listInstances =
        genForListInstances();

    private static HttpRequestDef<ListInstancesRequest, ListInstancesResponse> genForListInstances() {
        // basic
        HttpRequestDef.Builder<ListInstancesRequest, ListInstancesResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListInstancesRequest.class, ListInstancesResponse.class)
                .withName("ListInstances")
                .withUri("/v3/{project_id}/instances")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInstancesRequest::getId, ListInstancesRequest::setId));
        builder.<String>withRequestField("name",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInstancesRequest::getName, ListInstancesRequest::setName));
        builder.<ListInstancesRequest.TypeEnum>withRequestField("type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListInstancesRequest.TypeEnum.class),
            f -> f.withMarshaller(ListInstancesRequest::getType, ListInstancesRequest::setType));
        builder.<ListInstancesRequest.DatastoreTypeEnum>withRequestField("datastore_type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListInstancesRequest.DatastoreTypeEnum.class),
            f -> f.withMarshaller(ListInstancesRequest::getDatastoreType, ListInstancesRequest::setDatastoreType));
        builder.<String>withRequestField("eps_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInstancesRequest::getEpsId, ListInstancesRequest::setEpsId));
        builder.<String>withRequestField("vpc_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInstancesRequest::getVpcId, ListInstancesRequest::setVpcId));
        builder.<String>withRequestField("subnet_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInstancesRequest::getSubnetId, ListInstancesRequest::setSubnetId));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListInstancesRequest::getOffset, ListInstancesRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListInstancesRequest::getLimit, ListInstancesRequest::setLimit));
        builder.<String>withRequestField("tags",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInstancesRequest::getTags, ListInstancesRequest::setTags));
        builder.<String>withRequestField("group_type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInstancesRequest::getGroupType, ListInstancesRequest::setGroupType));
        builder.<ListInstancesRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListInstancesRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ListInstancesRequest::getXLanguage, ListInstancesRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListInstancesConfigurationsRequest, ListInstancesConfigurationsResponse> listInstancesConfigurations =
        genForListInstancesConfigurations();

    private static HttpRequestDef<ListInstancesConfigurationsRequest, ListInstancesConfigurationsResponse> genForListInstancesConfigurations() {
        // basic
        HttpRequestDef.Builder<ListInstancesConfigurationsRequest, ListInstancesConfigurationsResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ListInstancesConfigurationsRequest.class,
                    ListInstancesConfigurationsResponse.class)
                .withName("ListInstancesConfigurations")
                .withUri("/v3/{project_id}/configurations/{config_id}/query-instances")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("config_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInstancesConfigurationsRequest::getConfigId,
                ListInstancesConfigurationsRequest::setConfigId));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListInstancesConfigurationsRequest::getOffset,
                ListInstancesConfigurationsRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListInstancesConfigurationsRequest::getLimit,
                ListInstancesConfigurationsRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInstancesConfigurationsRequest::getXLanguage,
                ListInstancesConfigurationsRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListInstancesInfoDiagnosisRequest, ListInstancesInfoDiagnosisResponse> listInstancesInfoDiagnosis =
        genForListInstancesInfoDiagnosis();

    private static HttpRequestDef<ListInstancesInfoDiagnosisRequest, ListInstancesInfoDiagnosisResponse> genForListInstancesInfoDiagnosis() {
        // basic
        HttpRequestDef.Builder<ListInstancesInfoDiagnosisRequest, ListInstancesInfoDiagnosisResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ListInstancesInfoDiagnosisRequest.class,
                    ListInstancesInfoDiagnosisResponse.class)
                .withName("ListInstancesInfoDiagnosis")
                .withUri("/v3/{project_id}/instances/diagnosis/info")
                .withContentType("application/json");

        // requests
        builder.<ListInstancesInfoDiagnosisRequest.EngineEnum>withRequestField("engine",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ListInstancesInfoDiagnosisRequest.EngineEnum.class),
            f -> f.withMarshaller(ListInstancesInfoDiagnosisRequest::getEngine,
                ListInstancesInfoDiagnosisRequest::setEngine));
        builder.<ListInstancesInfoDiagnosisRequest.DiagnosisEnum>withRequestField("diagnosis",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ListInstancesInfoDiagnosisRequest.DiagnosisEnum.class),
            f -> f.withMarshaller(ListInstancesInfoDiagnosisRequest::getDiagnosis,
                ListInstancesInfoDiagnosisRequest::setDiagnosis));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListInstancesInfoDiagnosisRequest::getOffset,
                ListInstancesInfoDiagnosisRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListInstancesInfoDiagnosisRequest::getLimit,
                ListInstancesInfoDiagnosisRequest::setLimit));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListInstancesResourceMetricsRequest, ListInstancesResourceMetricsResponse> listInstancesResourceMetrics =
        genForListInstancesResourceMetrics();

    private static HttpRequestDef<ListInstancesResourceMetricsRequest, ListInstancesResourceMetricsResponse> genForListInstancesResourceMetrics() {
        // basic
        HttpRequestDef.Builder<ListInstancesResourceMetricsRequest, ListInstancesResourceMetricsResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ListInstancesResourceMetricsRequest.class,
                    ListInstancesResourceMetricsResponse.class)
                .withName("ListInstancesResourceMetrics")
                .withUri("/v3/{project_id}/instances/resource-monitoring")
                .withContentType("application/json");

        // requests
        builder.<ListInstancesResourceMetricsRequest.EngineEnum>withRequestField("engine",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ListInstancesResourceMetricsRequest.EngineEnum.class),
            f -> f.withMarshaller(ListInstancesResourceMetricsRequest::getEngine,
                ListInstancesResourceMetricsRequest::setEngine));
        builder.<String>withRequestField("search_field",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInstancesResourceMetricsRequest::getSearchField,
                ListInstancesResourceMetricsRequest::setSearchField));
        builder.<String>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInstancesResourceMetricsRequest::getOffset,
                ListInstancesResourceMetricsRequest::setOffset));
        builder.<String>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInstancesResourceMetricsRequest::getLimit,
                ListInstancesResourceMetricsRequest::setLimit));
        builder.<ListInstancesResourceMetricsRequest.OrderEnum>withRequestField("order",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListInstancesResourceMetricsRequest.OrderEnum.class),
            f -> f.withMarshaller(ListInstancesResourceMetricsRequest::getOrder,
                ListInstancesResourceMetricsRequest::setOrder));
        builder.<ListInstancesResourceMetricsRequest.SortFieldEnum>withRequestField("sort_field",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListInstancesResourceMetricsRequest.SortFieldEnum.class),
            f -> f.withMarshaller(ListInstancesResourceMetricsRequest::getSortField,
                ListInstancesResourceMetricsRequest::setSortField));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListInstancesSupportFastRestoreRequest, ListInstancesSupportFastRestoreResponse> listInstancesSupportFastRestore =
        genForListInstancesSupportFastRestore();

    private static HttpRequestDef<ListInstancesSupportFastRestoreRequest, ListInstancesSupportFastRestoreResponse> genForListInstancesSupportFastRestore() {
        // basic
        HttpRequestDef.Builder<ListInstancesSupportFastRestoreRequest, ListInstancesSupportFastRestoreResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST,
                    ListInstancesSupportFastRestoreRequest.class,
                    ListInstancesSupportFastRestoreResponse.class)
                .withName("ListInstancesSupportFastRestore")
                .withUri("/v3/{project_id}/instances/fast-restore")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInstancesSupportFastRestoreRequest::getXLanguage,
                ListInstancesSupportFastRestoreRequest::setXLanguage));
        builder.<ListInstancesSupportFastRestoreRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListInstancesSupportFastRestoreRequestBody.class),
            f -> f.withMarshaller(ListInstancesSupportFastRestoreRequest::getBody,
                ListInstancesSupportFastRestoreRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListJobInfoRequest, ListJobInfoResponse> listJobInfo = genForListJobInfo();

    private static HttpRequestDef<ListJobInfoRequest, ListJobInfoResponse> genForListJobInfo() {
        // basic
        HttpRequestDef.Builder<ListJobInfoRequest, ListJobInfoResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListJobInfoRequest.class, ListJobInfoResponse.class)
                .withName("ListJobInfo")
                .withUri("/v3/{project_id}/jobs")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("id",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListJobInfoRequest::getId, ListJobInfoRequest::setId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListJobInfoRequest::getXLanguage, ListJobInfoRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListJobInfoDetailRequest, ListJobInfoDetailResponse> listJobInfoDetail =
        genForListJobInfoDetail();

    private static HttpRequestDef<ListJobInfoDetailRequest, ListJobInfoDetailResponse> genForListJobInfoDetail() {
        // basic
        HttpRequestDef.Builder<ListJobInfoDetailRequest, ListJobInfoDetailResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListJobInfoDetailRequest.class, ListJobInfoDetailResponse.class)
                .withName("ListJobInfoDetail")
                .withUri("/v3/{project_id}/instances/{instance_id}/tasklist/detail")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListJobInfoDetailRequest::getInstanceId, ListJobInfoDetailRequest::setInstanceId));
        builder.<String>withRequestField("start_time",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListJobInfoDetailRequest::getStartTime, ListJobInfoDetailRequest::setStartTime));
        builder.<String>withRequestField("end_time",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListJobInfoDetailRequest::getEndTime, ListJobInfoDetailRequest::setEndTime));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListJobInfoDetailRequest::getXLanguage, ListJobInfoDetailRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListLogLtsConfigsRequest, ListLogLtsConfigsResponse> listLogLtsConfigs =
        genForListLogLtsConfigs();

    private static HttpRequestDef<ListLogLtsConfigsRequest, ListLogLtsConfigsResponse> genForListLogLtsConfigs() {
        // basic
        HttpRequestDef.Builder<ListLogLtsConfigsRequest, ListLogLtsConfigsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListLogLtsConfigsRequest.class, ListLogLtsConfigsResponse.class)
                .withName("ListLogLtsConfigs")
                .withUri("/v3/{project_id}/{engine}/instances/logs/lts-configs")
                .withContentType("application/json");

        // requests
        builder.<ListLogLtsConfigsRequest.EngineEnum>withRequestField("engine",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ListLogLtsConfigsRequest.EngineEnum.class),
            f -> f.withMarshaller(ListLogLtsConfigsRequest::getEngine, ListLogLtsConfigsRequest::setEngine));
        builder.<String>withRequestField("enterprise_project_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListLogLtsConfigsRequest::getEnterpriseProjectId,
                ListLogLtsConfigsRequest::setEnterpriseProjectId));
        builder.<String>withRequestField("instance_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListLogLtsConfigsRequest::getInstanceId, ListLogLtsConfigsRequest::setInstanceId));
        builder.<String>withRequestField("instance_name",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListLogLtsConfigsRequest::getInstanceName,
                ListLogLtsConfigsRequest::setInstanceName));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListLogLtsConfigsRequest::getLimit, ListLogLtsConfigsRequest::setLimit));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListLogLtsConfigsRequest::getOffset, ListLogLtsConfigsRequest::setOffset));
        builder.<String>withRequestField("sort",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListLogLtsConfigsRequest::getSort, ListLogLtsConfigsRequest::setSort));
        builder.<String>withRequestField("instance_status",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListLogLtsConfigsRequest::getInstanceStatus,
                ListLogLtsConfigsRequest::setInstanceStatus));
        builder.<ListLogLtsConfigsRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListLogLtsConfigsRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ListLogLtsConfigsRequest::getXLanguage, ListLogLtsConfigsRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListMajorVersionFeatureRequest, ListMajorVersionFeatureResponse> listMajorVersionFeature =
        genForListMajorVersionFeature();

    private static HttpRequestDef<ListMajorVersionFeatureRequest, ListMajorVersionFeatureResponse> genForListMajorVersionFeature() {
        // basic
        HttpRequestDef.Builder<ListMajorVersionFeatureRequest, ListMajorVersionFeatureResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListMajorVersionFeatureRequest.class, ListMajorVersionFeatureResponse.class)
            .withName("ListMajorVersionFeature")
            .withUri("/v3/{project_id}/major-version-feature")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("version",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListMajorVersionFeatureRequest::getVersion,
                ListMajorVersionFeatureRequest::setVersion));
        builder.<Boolean>withRequestField("single",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Boolean.class),
            f -> f.withMarshaller(ListMajorVersionFeatureRequest::getSingle,
                ListMajorVersionFeatureRequest::setSingle));
        builder.<ListMajorVersionFeatureRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListMajorVersionFeatureRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ListMajorVersionFeatureRequest::getXLanguage,
                ListMajorVersionFeatureRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListOffSiteBackupsRequest, ListOffSiteBackupsResponse> listOffSiteBackups =
        genForListOffSiteBackups();

    private static HttpRequestDef<ListOffSiteBackupsRequest, ListOffSiteBackupsResponse> genForListOffSiteBackups() {
        // basic
        HttpRequestDef.Builder<ListOffSiteBackupsRequest, ListOffSiteBackupsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListOffSiteBackupsRequest.class, ListOffSiteBackupsResponse.class)
                .withName("ListOffSiteBackups")
                .withUri("/v3/{project_id}/offsite-backups")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListOffSiteBackupsRequest::getInstanceId, ListOffSiteBackupsRequest::setInstanceId));
        builder.<String>withRequestField("backup_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListOffSiteBackupsRequest::getBackupId, ListOffSiteBackupsRequest::setBackupId));
        builder.<ListOffSiteBackupsRequest.BackupTypeEnum>withRequestField("backup_type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListOffSiteBackupsRequest.BackupTypeEnum.class),
            f -> f.withMarshaller(ListOffSiteBackupsRequest::getBackupType, ListOffSiteBackupsRequest::setBackupType));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListOffSiteBackupsRequest::getOffset, ListOffSiteBackupsRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListOffSiteBackupsRequest::getLimit, ListOffSiteBackupsRequest::setLimit));
        builder.<String>withRequestField("begin_time",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListOffSiteBackupsRequest::getBeginTime, ListOffSiteBackupsRequest::setBeginTime));
        builder.<String>withRequestField("end_time",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListOffSiteBackupsRequest::getEndTime, ListOffSiteBackupsRequest::setEndTime));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListOffSiteBackupsRequest::getXLanguage, ListOffSiteBackupsRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListOffSiteInstancesRequest, ListOffSiteInstancesResponse> listOffSiteInstances =
        genForListOffSiteInstances();

    private static HttpRequestDef<ListOffSiteInstancesRequest, ListOffSiteInstancesResponse> genForListOffSiteInstances() {
        // basic
        HttpRequestDef.Builder<ListOffSiteInstancesRequest, ListOffSiteInstancesResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListOffSiteInstancesRequest.class, ListOffSiteInstancesResponse.class)
            .withName("ListOffSiteInstances")
            .withUri("/v3/backups/offsite-backup-instance")
            .withContentType("application/json");

        // requests
        builder.<Object>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Object.class),
            f -> f.withMarshaller(ListOffSiteInstancesRequest::getOffset, ListOffSiteInstancesRequest::setOffset));
        builder.<Object>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Object.class),
            f -> f.withMarshaller(ListOffSiteInstancesRequest::getLimit, ListOffSiteInstancesRequest::setLimit));
        builder.<ListOffSiteInstancesRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListOffSiteInstancesRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ListOffSiteInstancesRequest::getXLanguage,
                ListOffSiteInstancesRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListOffSiteRestoreTimesRequest, ListOffSiteRestoreTimesResponse> listOffSiteRestoreTimes =
        genForListOffSiteRestoreTimes();

    private static HttpRequestDef<ListOffSiteRestoreTimesRequest, ListOffSiteRestoreTimesResponse> genForListOffSiteRestoreTimes() {
        // basic
        HttpRequestDef.Builder<ListOffSiteRestoreTimesRequest, ListOffSiteRestoreTimesResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListOffSiteRestoreTimesRequest.class, ListOffSiteRestoreTimesResponse.class)
            .withName("ListOffSiteRestoreTimes")
            .withUri("/v3/{project_id}/instances/{instance_id}/offsite-restore-time")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListOffSiteRestoreTimesRequest::getInstanceId,
                ListOffSiteRestoreTimesRequest::setInstanceId));
        builder.<String>withRequestField("date",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListOffSiteRestoreTimesRequest::getDate, ListOffSiteRestoreTimesRequest::setDate));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListOffSiteRestoreTimesRequest::getXLanguage,
                ListOffSiteRestoreTimesRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListOperateRecordRequest, ListOperateRecordResponse> listOperateRecord =
        genForListOperateRecord();

    private static HttpRequestDef<ListOperateRecordRequest, ListOperateRecordResponse> genForListOperateRecord() {
        // basic
        HttpRequestDef.Builder<ListOperateRecordRequest, ListOperateRecordResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, ListOperateRecordRequest.class, ListOperateRecordResponse.class)
                .withName("ListOperateRecord")
                .withUri("/v3/{project_id}/instances/{instance_id}/operate-record")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListOperateRecordRequest::getInstanceId, ListOperateRecordRequest::setInstanceId));
        builder.<ListOperateRecordRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ListOperateRecordRequestBody.class),
            f -> f.withMarshaller(ListOperateRecordRequest::getBody, ListOperateRecordRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListPackLogInfosRequest, ListPackLogInfosResponse> listPackLogInfos =
        genForListPackLogInfos();

    private static HttpRequestDef<ListPackLogInfosRequest, ListPackLogInfosResponse> genForListPackLogInfos() {
        // basic
        HttpRequestDef.Builder<ListPackLogInfosRequest, ListPackLogInfosResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListPackLogInfosRequest.class, ListPackLogInfosResponse.class)
                .withName("ListPackLogInfos")
                .withUri("/v3/{project_id}/instances/{instance_id}/packlog/infos")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListPackLogInfosRequest::getInstanceId, ListPackLogInfosRequest::setInstanceId));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListPackLogInfosRequest::getOffset, ListPackLogInfosRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListPackLogInfosRequest::getLimit, ListPackLogInfosRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListPackLogInfosRequest::getXLanguage, ListPackLogInfosRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListPostgresqlHbaInfoRequest, ListPostgresqlHbaInfoResponse> listPostgresqlHbaInfo =
        genForListPostgresqlHbaInfo();

    private static HttpRequestDef<ListPostgresqlHbaInfoRequest, ListPostgresqlHbaInfoResponse> genForListPostgresqlHbaInfo() {
        // basic
        HttpRequestDef.Builder<ListPostgresqlHbaInfoRequest, ListPostgresqlHbaInfoResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListPostgresqlHbaInfoRequest.class, ListPostgresqlHbaInfoResponse.class)
            .withName("ListPostgresqlHbaInfo")
            .withUri("/v3/{project_id}/instances/{instance_id}/hba-info")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListPostgresqlHbaInfoRequest::getInstanceId,
                ListPostgresqlHbaInfoRequest::setInstanceId));

        // response
        builder.<List<PostgresqlHbaConf>>withResponseField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(List.class),
            f -> f.withMarshaller(ListPostgresqlHbaInfoResponse::getBody, ListPostgresqlHbaInfoResponse::setBody)
                .withInnerContainerType(PostgresqlHbaConf.class));

        return builder.build();
    }

    public static final HttpRequestDef<ListPostgresqlHbaInfoHistoryRequest, ListPostgresqlHbaInfoHistoryResponse> listPostgresqlHbaInfoHistory =
        genForListPostgresqlHbaInfoHistory();

    private static HttpRequestDef<ListPostgresqlHbaInfoHistoryRequest, ListPostgresqlHbaInfoHistoryResponse> genForListPostgresqlHbaInfoHistory() {
        // basic
        HttpRequestDef.Builder<ListPostgresqlHbaInfoHistoryRequest, ListPostgresqlHbaInfoHistoryResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ListPostgresqlHbaInfoHistoryRequest.class,
                    ListPostgresqlHbaInfoHistoryResponse.class)
                .withName("ListPostgresqlHbaInfoHistory")
                .withUri("/v3/{project_id}/instances/{instance_id}/hba-info/history")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListPostgresqlHbaInfoHistoryRequest::getInstanceId,
                ListPostgresqlHbaInfoHistoryRequest::setInstanceId));
        builder.<OffsetDateTime>withRequestField("start_time",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(OffsetDateTime.class),
            f -> f.withMarshaller(ListPostgresqlHbaInfoHistoryRequest::getStartTime,
                ListPostgresqlHbaInfoHistoryRequest::setStartTime));
        builder.<OffsetDateTime>withRequestField("end_time",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(OffsetDateTime.class),
            f -> f.withMarshaller(ListPostgresqlHbaInfoHistoryRequest::getEndTime,
                ListPostgresqlHbaInfoHistoryRequest::setEndTime));

        // response
        builder.<List<PostgresqlHbaHistory>>withResponseField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(List.class),
            f -> f
                .withMarshaller(ListPostgresqlHbaInfoHistoryResponse::getBody,
                    ListPostgresqlHbaInfoHistoryResponse::setBody)
                .withInnerContainerType(PostgresqlHbaHistory.class));

        return builder.build();
    }

    public static final HttpRequestDef<ListPostgresqlListHistoryTablesRequest, ListPostgresqlListHistoryTablesResponse> listPostgresqlListHistoryTables =
        genForListPostgresqlListHistoryTables();

    private static HttpRequestDef<ListPostgresqlListHistoryTablesRequest, ListPostgresqlListHistoryTablesResponse> genForListPostgresqlListHistoryTables() {
        // basic
        HttpRequestDef.Builder<ListPostgresqlListHistoryTablesRequest, ListPostgresqlListHistoryTablesResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST,
                    ListPostgresqlListHistoryTablesRequest.class,
                    ListPostgresqlListHistoryTablesResponse.class)
                .withName("ListPostgresqlListHistoryTables")
                .withUri("/v3/{project_id}/{database_name}/instances/history/tables")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("database_name",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListPostgresqlListHistoryTablesRequest::getDatabaseName,
                ListPostgresqlListHistoryTablesRequest::setDatabaseName));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListPostgresqlListHistoryTablesRequest::getXLanguage,
                ListPostgresqlListHistoryTablesRequest::setXLanguage));
        builder.<PostgreSQLHistoryTableRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(PostgreSQLHistoryTableRequest.class),
            f -> f.withMarshaller(ListPostgresqlListHistoryTablesRequest::getBody,
                ListPostgresqlListHistoryTablesRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListPredefinedTagRequest, ListPredefinedTagResponse> listPredefinedTag =
        genForListPredefinedTag();

    private static HttpRequestDef<ListPredefinedTagRequest, ListPredefinedTagResponse> genForListPredefinedTag() {
        // basic
        HttpRequestDef.Builder<ListPredefinedTagRequest, ListPredefinedTagResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListPredefinedTagRequest.class, ListPredefinedTagResponse.class)
                .withName("ListPredefinedTag")
                .withUri("/v3/{project_id}/tags/predefined-tag")
                .withContentType("application/json");

        // requests
        builder.<ListPredefinedTagRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListPredefinedTagRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ListPredefinedTagRequest::getXLanguage, ListPredefinedTagRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListProjectTagsRequest, ListProjectTagsResponse> listProjectTags =
        genForListProjectTags();

    private static HttpRequestDef<ListProjectTagsRequest, ListProjectTagsResponse> genForListProjectTags() {
        // basic
        HttpRequestDef.Builder<ListProjectTagsRequest, ListProjectTagsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListProjectTagsRequest.class, ListProjectTagsResponse.class)
                .withName("ListProjectTags")
                .withUri("/v3/{project_id}/tags")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListProjectTagsRequest::getXLanguage, ListProjectTagsRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListRdSforMySqlProxyRequest, ListRdSforMySqlProxyResponse> listRdSforMySqlProxy =
        genForListRdSforMySqlProxy();

    private static HttpRequestDef<ListRdSforMySqlProxyRequest, ListRdSforMySqlProxyResponse> genForListRdSforMySqlProxy() {
        // basic
        HttpRequestDef.Builder<ListRdSforMySqlProxyRequest, ListRdSforMySqlProxyResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListRdSforMySqlProxyRequest.class, ListRdSforMySqlProxyResponse.class)
            .withName("ListRdSforMySqlProxy")
            .withUri("/v3/{project_id}/instances/{instance_id}/proxy-list")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListRdSforMySqlProxyRequest::getInstanceId,
                ListRdSforMySqlProxyRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListRdSforMySqlProxyRequest::getXLanguage,
                ListRdSforMySqlProxyRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListRdSforMysqlProxyFlavorsRequest, ListRdSforMysqlProxyFlavorsResponse> listRdSforMysqlProxyFlavors =
        genForListRdSforMysqlProxyFlavors();

    private static HttpRequestDef<ListRdSforMysqlProxyFlavorsRequest, ListRdSforMysqlProxyFlavorsResponse> genForListRdSforMysqlProxyFlavors() {
        // basic
        HttpRequestDef.Builder<ListRdSforMysqlProxyFlavorsRequest, ListRdSforMysqlProxyFlavorsResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ListRdSforMysqlProxyFlavorsRequest.class,
                    ListRdSforMysqlProxyFlavorsResponse.class)
                .withName("ListRdSforMysqlProxyFlavors")
                .withUri("/v3/{project_id}/instances/{instance_id}/proxy/flavors")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListRdSforMysqlProxyFlavorsRequest::getInstanceId,
                ListRdSforMysqlProxyFlavorsRequest::setInstanceId));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListRdSforMysqlProxyFlavorsRequest::getOffset,
                ListRdSforMysqlProxyFlavorsRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListRdSforMysqlProxyFlavorsRequest::getLimit,
                ListRdSforMysqlProxyFlavorsRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListRdSforMysqlProxyFlavorsRequest::getXLanguage,
                ListRdSforMysqlProxyFlavorsRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListReadOnlyReplayDatabaseRequest, ListReadOnlyReplayDatabaseResponse> listReadOnlyReplayDatabase =
        genForListReadOnlyReplayDatabase();

    private static HttpRequestDef<ListReadOnlyReplayDatabaseRequest, ListReadOnlyReplayDatabaseResponse> genForListReadOnlyReplayDatabase() {
        // basic
        HttpRequestDef.Builder<ListReadOnlyReplayDatabaseRequest, ListReadOnlyReplayDatabaseResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ListReadOnlyReplayDatabaseRequest.class,
                    ListReadOnlyReplayDatabaseResponse.class)
                .withName("ListReadOnlyReplayDatabase")
                .withUri("/v3/{project_id}/instances/{instance_id}/log-replay/database")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListReadOnlyReplayDatabaseRequest::getInstanceId,
                ListReadOnlyReplayDatabaseRequest::setInstanceId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListRecycleInstancesRequest, ListRecycleInstancesResponse> listRecycleInstances =
        genForListRecycleInstances();

    private static HttpRequestDef<ListRecycleInstancesRequest, ListRecycleInstancesResponse> genForListRecycleInstances() {
        // basic
        HttpRequestDef.Builder<ListRecycleInstancesRequest, ListRecycleInstancesResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListRecycleInstancesRequest.class, ListRecycleInstancesResponse.class)
            .withName("ListRecycleInstances")
            .withUri("/v3/{project_id}/recycle-instances")
            .withContentType("application/json");

        // requests
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListRecycleInstancesRequest::getOffset, ListRecycleInstancesRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListRecycleInstancesRequest::getLimit, ListRecycleInstancesRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListRecycleInstancesRequest::getXLanguage,
                ListRecycleInstancesRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListRestoreTimesRequest, ListRestoreTimesResponse> listRestoreTimes =
        genForListRestoreTimes();

    private static HttpRequestDef<ListRestoreTimesRequest, ListRestoreTimesResponse> genForListRestoreTimes() {
        // basic
        HttpRequestDef.Builder<ListRestoreTimesRequest, ListRestoreTimesResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListRestoreTimesRequest.class, ListRestoreTimesResponse.class)
                .withName("ListRestoreTimes")
                .withUri("/v3/{project_id}/instances/{instance_id}/restore-time")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListRestoreTimesRequest::getInstanceId, ListRestoreTimesRequest::setInstanceId));
        builder.<String>withRequestField("date",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListRestoreTimesRequest::getDate, ListRestoreTimesRequest::setDate));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListRestoreTimesRequest::getXLanguage, ListRestoreTimesRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListRetainBackupsRequest, ListRetainBackupsResponse> listRetainBackups =
        genForListRetainBackups();

    private static HttpRequestDef<ListRetainBackupsRequest, ListRetainBackupsResponse> genForListRetainBackups() {
        // basic
        HttpRequestDef.Builder<ListRetainBackupsRequest, ListRetainBackupsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListRetainBackupsRequest.class, ListRetainBackupsResponse.class)
                .withName("ListRetainBackups")
                .withUri("/v3/{project_id}/instances/{instance_id}/retain-backups")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListRetainBackupsRequest::getInstanceId, ListRetainBackupsRequest::setInstanceId));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListRetainBackupsRequest::getOffset, ListRetainBackupsRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListRetainBackupsRequest::getLimit, ListRetainBackupsRequest::setLimit));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListScheduleEventsRequest, ListScheduleEventsResponse> listScheduleEvents =
        genForListScheduleEvents();

    private static HttpRequestDef<ListScheduleEventsRequest, ListScheduleEventsResponse> genForListScheduleEvents() {
        // basic
        HttpRequestDef.Builder<ListScheduleEventsRequest, ListScheduleEventsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListScheduleEventsRequest.class, ListScheduleEventsResponse.class)
                .withName("ListScheduleEvents")
                .withUri("/v3/{project_id}/schedule-events")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListScheduleEventsRequest::getId, ListScheduleEventsRequest::setId));
        builder.<String>withRequestField("instance_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListScheduleEventsRequest::getInstanceId, ListScheduleEventsRequest::setInstanceId));
        builder.<String>withRequestField("status",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListScheduleEventsRequest::getStatus, ListScheduleEventsRequest::setStatus));
        builder.<String>withRequestField("type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListScheduleEventsRequest::getType, ListScheduleEventsRequest::setType));
        builder.<String>withRequestField("level",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListScheduleEventsRequest::getLevel, ListScheduleEventsRequest::setLevel));
        builder.<String>withRequestField("sort_field",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListScheduleEventsRequest::getSortField, ListScheduleEventsRequest::setSortField));
        builder.<String>withRequestField("order",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListScheduleEventsRequest::getOrder, ListScheduleEventsRequest::setOrder));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListScheduleEventsRequest::getOffset, ListScheduleEventsRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListScheduleEventsRequest::getLimit, ListScheduleEventsRequest::setLimit));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListScheduleTasksRequest, ListScheduleTasksResponse> listScheduleTasks =
        genForListScheduleTasks();

    private static HttpRequestDef<ListScheduleTasksRequest, ListScheduleTasksResponse> genForListScheduleTasks() {
        // basic
        HttpRequestDef.Builder<ListScheduleTasksRequest, ListScheduleTasksResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListScheduleTasksRequest.class, ListScheduleTasksResponse.class)
                .withName("ListScheduleTasks")
                .withUri("/v3/{project_id}/schedule-tasks")
                .withContentType("application/json");

        // requests
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListScheduleTasksRequest::getOffset, ListScheduleTasksRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListScheduleTasksRequest::getLimit, ListScheduleTasksRequest::setLimit));
        builder.<String>withRequestField("instance_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListScheduleTasksRequest::getInstanceId, ListScheduleTasksRequest::setInstanceId));
        builder.<String>withRequestField("instance_name",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListScheduleTasksRequest::getInstanceName,
                ListScheduleTasksRequest::setInstanceName));
        builder.<ListScheduleTasksRequest.StatusEnum>withRequestField("status",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListScheduleTasksRequest.StatusEnum.class),
            f -> f.withMarshaller(ListScheduleTasksRequest::getStatus, ListScheduleTasksRequest::setStatus));
        builder.<String>withRequestField("start_time",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListScheduleTasksRequest::getStartTime, ListScheduleTasksRequest::setStartTime));
        builder.<String>withRequestField("end_time",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListScheduleTasksRequest::getEndTime, ListScheduleTasksRequest::setEndTime));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListShareBackupsRequest, ListShareBackupsResponse> listShareBackups =
        genForListShareBackups();

    private static HttpRequestDef<ListShareBackupsRequest, ListShareBackupsResponse> genForListShareBackups() {
        // basic
        HttpRequestDef.Builder<ListShareBackupsRequest, ListShareBackupsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListShareBackupsRequest.class, ListShareBackupsResponse.class)
                .withName("ListShareBackups")
                .withUri("/v3/{project_id}/share-backups")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListShareBackupsRequest::getInstanceId, ListShareBackupsRequest::setInstanceId));
        builder.<String>withRequestField("instance_name",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListShareBackupsRequest::getInstanceName, ListShareBackupsRequest::setInstanceName));
        builder.<String>withRequestField("backup_name",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListShareBackupsRequest::getBackupName, ListShareBackupsRequest::setBackupName));
        builder.<String>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListShareBackupsRequest::getOffset, ListShareBackupsRequest::setOffset));
        builder.<String>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListShareBackupsRequest::getLimit, ListShareBackupsRequest::setLimit));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListSimplifiedInstancesRequest, ListSimplifiedInstancesResponse> listSimplifiedInstances =
        genForListSimplifiedInstances();

    private static HttpRequestDef<ListSimplifiedInstancesRequest, ListSimplifiedInstancesResponse> genForListSimplifiedInstances() {
        // basic
        HttpRequestDef.Builder<ListSimplifiedInstancesRequest, ListSimplifiedInstancesResponse> builder = HttpRequestDef
            .builder(HttpMethod.POST, ListSimplifiedInstancesRequest.class, ListSimplifiedInstancesResponse.class)
            .withName("ListSimplifiedInstances")
            .withUri("/v3/{project_id}/simplified-instances")
            .withContentType("application/json");

        // requests
        builder.<ListSimplifiedInstancesRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListSimplifiedInstancesRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ListSimplifiedInstancesRequest::getXLanguage,
                ListSimplifiedInstancesRequest::setXLanguage));
        builder.<SimplifiedInstancesRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(SimplifiedInstancesRequest.class),
            f -> f.withMarshaller(ListSimplifiedInstancesRequest::getBody, ListSimplifiedInstancesRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListSlowLogFileRequest, ListSlowLogFileResponse> listSlowLogFile =
        genForListSlowLogFile();

    private static HttpRequestDef<ListSlowLogFileRequest, ListSlowLogFileResponse> genForListSlowLogFile() {
        // basic
        HttpRequestDef.Builder<ListSlowLogFileRequest, ListSlowLogFileResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListSlowLogFileRequest.class, ListSlowLogFileResponse.class)
                .withName("ListSlowLogFile")
                .withUri("/v3/{project_id}/instances/{instance_id}/slowlog-files")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSlowLogFileRequest::getInstanceId, ListSlowLogFileRequest::setInstanceId));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListSlowLogFileRequest::getOffset, ListSlowLogFileRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListSlowLogFileRequest::getLimit, ListSlowLogFileRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSlowLogFileRequest::getXLanguage, ListSlowLogFileRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListSlowLogStatisticsForLtsRequest, ListSlowLogStatisticsForLtsResponse> listSlowLogStatisticsForLts =
        genForListSlowLogStatisticsForLts();

    private static HttpRequestDef<ListSlowLogStatisticsForLtsRequest, ListSlowLogStatisticsForLtsResponse> genForListSlowLogStatisticsForLts() {
        // basic
        HttpRequestDef.Builder<ListSlowLogStatisticsForLtsRequest, ListSlowLogStatisticsForLtsResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST,
                    ListSlowLogStatisticsForLtsRequest.class,
                    ListSlowLogStatisticsForLtsResponse.class)
                .withName("ListSlowLogStatisticsForLts")
                .withUri("/v3.1/{project_id}/instances/{instance_id}/slow-logs/statistics")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSlowLogStatisticsForLtsRequest::getInstanceId,
                ListSlowLogStatisticsForLtsRequest::setInstanceId));
        builder.<ListSlowLogStatisticsForLtsRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListSlowLogStatisticsForLtsRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ListSlowLogStatisticsForLtsRequest::getXLanguage,
                ListSlowLogStatisticsForLtsRequest::setXLanguage));
        builder.<SlowLogStatisticsForLtsRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(SlowLogStatisticsForLtsRequest.class),
            f -> f.withMarshaller(ListSlowLogStatisticsForLtsRequest::getBody,
                ListSlowLogStatisticsForLtsRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListSlowLogsRequest, ListSlowLogsResponse> listSlowLogs = genForListSlowLogs();

    private static HttpRequestDef<ListSlowLogsRequest, ListSlowLogsResponse> genForListSlowLogs() {
        // basic
        HttpRequestDef.Builder<ListSlowLogsRequest, ListSlowLogsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListSlowLogsRequest.class, ListSlowLogsResponse.class)
                .withName("ListSlowLogs")
                .withUri("/v3/{project_id}/instances/{instance_id}/slowlog")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSlowLogsRequest::getInstanceId, ListSlowLogsRequest::setInstanceId));
        builder.<String>withRequestField("start_date",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSlowLogsRequest::getStartDate, ListSlowLogsRequest::setStartDate));
        builder.<String>withRequestField("end_date",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSlowLogsRequest::getEndDate, ListSlowLogsRequest::setEndDate));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListSlowLogsRequest::getOffset, ListSlowLogsRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListSlowLogsRequest::getLimit, ListSlowLogsRequest::setLimit));
        builder.<ListSlowLogsRequest.TypeEnum>withRequestField("type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListSlowLogsRequest.TypeEnum.class),
            f -> f.withMarshaller(ListSlowLogsRequest::getType, ListSlowLogsRequest::setType));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSlowLogsRequest::getXLanguage, ListSlowLogsRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListSlowLogsNewRequest, ListSlowLogsNewResponse> listSlowLogsNew =
        genForListSlowLogsNew();

    private static HttpRequestDef<ListSlowLogsNewRequest, ListSlowLogsNewResponse> genForListSlowLogsNew() {
        // basic
        HttpRequestDef.Builder<ListSlowLogsNewRequest, ListSlowLogsNewResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListSlowLogsNewRequest.class, ListSlowLogsNewResponse.class)
                .withName("ListSlowLogsNew")
                .withUri("/v3.1/{project_id}/instances/{instance_id}/slowlog")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSlowLogsNewRequest::getInstanceId, ListSlowLogsNewRequest::setInstanceId));
        builder.<String>withRequestField("start_date",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSlowLogsNewRequest::getStartDate, ListSlowLogsNewRequest::setStartDate));
        builder.<String>withRequestField("end_date",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSlowLogsNewRequest::getEndDate, ListSlowLogsNewRequest::setEndDate));
        builder.<Long>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Long.class),
            f -> f.withMarshaller(ListSlowLogsNewRequest::getOffset, ListSlowLogsNewRequest::setOffset));
        builder.<Long>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Long.class),
            f -> f.withMarshaller(ListSlowLogsNewRequest::getLimit, ListSlowLogsNewRequest::setLimit));
        builder.<ListSlowLogsNewRequest.TypeEnum>withRequestField("type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListSlowLogsNewRequest.TypeEnum.class),
            f -> f.withMarshaller(ListSlowLogsNewRequest::getType, ListSlowLogsNewRequest::setType));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSlowLogsNewRequest::getXLanguage, ListSlowLogsNewRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListSlowlogForLtsRequest, ListSlowlogForLtsResponse> listSlowlogForLts =
        genForListSlowlogForLts();

    private static HttpRequestDef<ListSlowlogForLtsRequest, ListSlowlogForLtsResponse> genForListSlowlogForLts() {
        // basic
        HttpRequestDef.Builder<ListSlowlogForLtsRequest, ListSlowlogForLtsResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, ListSlowlogForLtsRequest.class, ListSlowlogForLtsResponse.class)
                .withName("ListSlowlogForLts")
                .withUri("/v3/{project_id}/instances/{instance_id}/slow-logs")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSlowlogForLtsRequest::getInstanceId, ListSlowlogForLtsRequest::setInstanceId));
        builder.<ListSlowlogForLtsRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListSlowlogForLtsRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ListSlowlogForLtsRequest::getXLanguage, ListSlowlogForLtsRequest::setXLanguage));
        builder.<SlowlogForLtsRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(SlowlogForLtsRequest.class),
            f -> f.withMarshaller(ListSlowlogForLtsRequest::getBody, ListSlowlogForLtsRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListSlowlogStatisticsRequest, ListSlowlogStatisticsResponse> listSlowlogStatistics =
        genForListSlowlogStatistics();

    private static HttpRequestDef<ListSlowlogStatisticsRequest, ListSlowlogStatisticsResponse> genForListSlowlogStatistics() {
        // basic
        HttpRequestDef.Builder<ListSlowlogStatisticsRequest, ListSlowlogStatisticsResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListSlowlogStatisticsRequest.class, ListSlowlogStatisticsResponse.class)
            .withName("ListSlowlogStatistics")
            .withUri("/v3/{project_id}/instances/{instance_id}/slowlog/statistics")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSlowlogStatisticsRequest::getInstanceId,
                ListSlowlogStatisticsRequest::setInstanceId));
        builder.<Integer>withRequestField("cur_page",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListSlowlogStatisticsRequest::getCurPage, ListSlowlogStatisticsRequest::setCurPage));
        builder.<Integer>withRequestField("per_page",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListSlowlogStatisticsRequest::getPerPage, ListSlowlogStatisticsRequest::setPerPage));
        builder.<String>withRequestField("start_date",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSlowlogStatisticsRequest::getStartDate,
                ListSlowlogStatisticsRequest::setStartDate));
        builder.<String>withRequestField("end_date",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSlowlogStatisticsRequest::getEndDate, ListSlowlogStatisticsRequest::setEndDate));
        builder.<ListSlowlogStatisticsRequest.TypeEnum>withRequestField("type",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ListSlowlogStatisticsRequest.TypeEnum.class),
            f -> f.withMarshaller(ListSlowlogStatisticsRequest::getType, ListSlowlogStatisticsRequest::setType));
        builder.<String>withRequestField("sort",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSlowlogStatisticsRequest::getSort, ListSlowlogStatisticsRequest::setSort));
        builder.<ListSlowlogStatisticsRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListSlowlogStatisticsRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ListSlowlogStatisticsRequest::getXLanguage,
                ListSlowlogStatisticsRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListSmallVersionRequest, ListSmallVersionResponse> listSmallVersion =
        genForListSmallVersion();

    private static HttpRequestDef<ListSmallVersionRequest, ListSmallVersionResponse> genForListSmallVersion() {
        // basic
        HttpRequestDef.Builder<ListSmallVersionRequest, ListSmallVersionResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListSmallVersionRequest.class, ListSmallVersionResponse.class)
                .withName("ListSmallVersion")
                .withUri("/v3/{project_id}/datastores/{database_name}/small-version")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("database_name",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSmallVersionRequest::getDatabaseName, ListSmallVersionRequest::setDatabaseName));
        builder.<String>withRequestField("version",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSmallVersionRequest::getVersion, ListSmallVersionRequest::setVersion));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListSmallVersionRequest::getOffset, ListSmallVersionRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListSmallVersionRequest::getLimit, ListSmallVersionRequest::setLimit));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListSparseBackupPolicyRequest, ListSparseBackupPolicyResponse> listSparseBackupPolicy =
        genForListSparseBackupPolicy();

    private static HttpRequestDef<ListSparseBackupPolicyRequest, ListSparseBackupPolicyResponse> genForListSparseBackupPolicy() {
        // basic
        HttpRequestDef.Builder<ListSparseBackupPolicyRequest, ListSparseBackupPolicyResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListSparseBackupPolicyRequest.class, ListSparseBackupPolicyResponse.class)
            .withName("ListSparseBackupPolicy")
            .withUri("/v3/{project_id}/instances/{instance_id}/backups/sparse-policy")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSparseBackupPolicyRequest::getInstanceId,
                ListSparseBackupPolicyRequest::setInstanceId));

        // response

        builder.<String>withResponseField("X-request-id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(ListSparseBackupPolicyResponse::getXRequestId,
                ListSparseBackupPolicyResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<ListSqlLimitRequest, ListSqlLimitResponse> listSqlLimit = genForListSqlLimit();

    private static HttpRequestDef<ListSqlLimitRequest, ListSqlLimitResponse> genForListSqlLimit() {
        // basic
        HttpRequestDef.Builder<ListSqlLimitRequest, ListSqlLimitResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListSqlLimitRequest.class, ListSqlLimitResponse.class)
                .withName("ListSqlLimit")
                .withUri("/v3/{project_id}/instances/{instance_id}/sql-limit")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSqlLimitRequest::getInstanceId, ListSqlLimitRequest::setInstanceId));
        builder.<String>withRequestField("db_name",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSqlLimitRequest::getDbName, ListSqlLimitRequest::setDbName));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListSqlLimitRequest::getOffset, ListSqlLimitRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListSqlLimitRequest::getLimit, ListSqlLimitRequest::setLimit));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListSslCertDownloadLinkRequest, ListSslCertDownloadLinkResponse> listSslCertDownloadLink =
        genForListSslCertDownloadLink();

    private static HttpRequestDef<ListSslCertDownloadLinkRequest, ListSslCertDownloadLinkResponse> genForListSslCertDownloadLink() {
        // basic
        HttpRequestDef.Builder<ListSslCertDownloadLinkRequest, ListSslCertDownloadLinkResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListSslCertDownloadLinkRequest.class, ListSslCertDownloadLinkResponse.class)
            .withName("ListSslCertDownloadLink")
            .withUri("/v3/{project_id}/instances/{instance_id}/ssl-cert/download-link")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSslCertDownloadLinkRequest::getInstanceId,
                ListSslCertDownloadLinkRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSslCertDownloadLinkRequest::getXLanguage,
                ListSslCertDownloadLinkRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListStorageTypesRequest, ListStorageTypesResponse> listStorageTypes =
        genForListStorageTypes();

    private static HttpRequestDef<ListStorageTypesRequest, ListStorageTypesResponse> genForListStorageTypes() {
        // basic
        HttpRequestDef.Builder<ListStorageTypesRequest, ListStorageTypesResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListStorageTypesRequest.class, ListStorageTypesResponse.class)
                .withName("ListStorageTypes")
                .withUri("/v3/{project_id}/storage-type/{database_name}")
                .withContentType("application/json");

        // requests
        builder.<ListStorageTypesRequest.DatabaseNameEnum>withRequestField("database_name",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ListStorageTypesRequest.DatabaseNameEnum.class),
            f -> f.withMarshaller(ListStorageTypesRequest::getDatabaseName, ListStorageTypesRequest::setDatabaseName));
        builder.<String>withRequestField("version_name",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListStorageTypesRequest::getVersionName, ListStorageTypesRequest::setVersionName));
        builder.<ListStorageTypesRequest.HaModeEnum>withRequestField("ha_mode",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListStorageTypesRequest.HaModeEnum.class),
            f -> f.withMarshaller(ListStorageTypesRequest::getHaMode, ListStorageTypesRequest::setHaMode));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListStorageTypesRequest::getXLanguage, ListStorageTypesRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListTasksRequest, ListTasksResponse> listTasks = genForListTasks();

    private static HttpRequestDef<ListTasksRequest, ListTasksResponse> genForListTasks() {
        // basic
        HttpRequestDef.Builder<ListTasksRequest, ListTasksResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListTasksRequest.class, ListTasksResponse.class)
                .withName("ListTasks")
                .withUri("/v3/{project_id}/tasklist")
                .withContentType("application/json");

        // requests
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListTasksRequest::getOffset, ListTasksRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListTasksRequest::getLimit, ListTasksRequest::setLimit));
        builder.<String>withRequestField("id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListTasksRequest::getId, ListTasksRequest::setId));
        builder.<String>withRequestField("instance_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListTasksRequest::getInstanceId, ListTasksRequest::setInstanceId));
        builder.<String>withRequestField("order_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListTasksRequest::getOrderId, ListTasksRequest::setOrderId));
        builder.<String>withRequestField("name",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListTasksRequest::getName, ListTasksRequest::setName));
        builder.<ListTasksRequest.StatusEnum>withRequestField("status",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListTasksRequest.StatusEnum.class),
            f -> f.withMarshaller(ListTasksRequest::getStatus, ListTasksRequest::setStatus));
        builder.<String>withRequestField("start_time",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListTasksRequest::getStartTime, ListTasksRequest::setStartTime));
        builder.<String>withRequestField("end_time",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListTasksRequest::getEndTime, ListTasksRequest::setEndTime));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListTopSqlsRequest, ListTopSqlsResponse> listTopSqls = genForListTopSqls();

    private static HttpRequestDef<ListTopSqlsRequest, ListTopSqlsResponse> genForListTopSqls() {
        // basic
        HttpRequestDef.Builder<ListTopSqlsRequest, ListTopSqlsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListTopSqlsRequest.class, ListTopSqlsResponse.class)
                .withName("ListTopSqls")
                .withUri("/v3/{project_id}/instances/{instance_id}/top-sqls")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListTopSqlsRequest::getInstanceId, ListTopSqlsRequest::setInstanceId));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListTopSqlsRequest::getOffset, ListTopSqlsRequest::setOffset));
        builder.<String>withRequestField("sort_key",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListTopSqlsRequest::getSortKey, ListTopSqlsRequest::setSortKey));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListTopSqlsRequest::getLimit, ListTopSqlsRequest::setLimit));
        builder.<String>withRequestField("statement",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListTopSqlsRequest::getStatement, ListTopSqlsRequest::setStatement));
        builder.<String>withRequestField("sort_dir",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListTopSqlsRequest::getSortDir, ListTopSqlsRequest::setSortDir));
        builder.<ListTopSqlsRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListTopSqlsRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ListTopSqlsRequest::getXLanguage, ListTopSqlsRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListUpdateBackupEnhancePolicyRequest, ListUpdateBackupEnhancePolicyResponse> listUpdateBackupEnhancePolicy =
        genForListUpdateBackupEnhancePolicy();

    private static HttpRequestDef<ListUpdateBackupEnhancePolicyRequest, ListUpdateBackupEnhancePolicyResponse> genForListUpdateBackupEnhancePolicy() {
        // basic
        HttpRequestDef.Builder<ListUpdateBackupEnhancePolicyRequest, ListUpdateBackupEnhancePolicyResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ListUpdateBackupEnhancePolicyRequest.class,
                    ListUpdateBackupEnhancePolicyResponse.class)
                .withName("ListUpdateBackupEnhancePolicy")
                .withUri("/v3/{project_id}/instances/{instance_id}/backups/enhance-policy")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListUpdateBackupEnhancePolicyRequest::getInstanceId,
                ListUpdateBackupEnhancePolicyRequest::setInstanceId));
        builder.<String>withRequestField("time_zone",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListUpdateBackupEnhancePolicyRequest::getTimeZone,
                ListUpdateBackupEnhancePolicyRequest::setTimeZone));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListUpgradeHistoriesRequest, ListUpgradeHistoriesResponse> listUpgradeHistories =
        genForListUpgradeHistories();

    private static HttpRequestDef<ListUpgradeHistoriesRequest, ListUpgradeHistoriesResponse> genForListUpgradeHistories() {
        // basic
        HttpRequestDef.Builder<ListUpgradeHistoriesRequest, ListUpgradeHistoriesResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListUpgradeHistoriesRequest.class, ListUpgradeHistoriesResponse.class)
            .withName("ListUpgradeHistories")
            .withUri("/v3/{project_id}/instances/{instance_id}/major-version/upgrade-histories")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListUpgradeHistoriesRequest::getInstanceId,
                ListUpgradeHistoriesRequest::setInstanceId));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListUpgradeHistoriesRequest::getOffset, ListUpgradeHistoriesRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListUpgradeHistoriesRequest::getLimit, ListUpgradeHistoriesRequest::setLimit));
        builder.<String>withRequestField("order",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListUpgradeHistoriesRequest::getOrder, ListUpgradeHistoriesRequest::setOrder));
        builder.<String>withRequestField("sort_field",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListUpgradeHistoriesRequest::getSortField,
                ListUpgradeHistoriesRequest::setSortField));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListUpgradeHistoriesRequest::getXLanguage,
                ListUpgradeHistoriesRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListVolumeInfoRequest, ListVolumeInfoResponse> listVolumeInfo =
        genForListVolumeInfo();

    private static HttpRequestDef<ListVolumeInfoRequest, ListVolumeInfoResponse> genForListVolumeInfo() {
        // basic
        HttpRequestDef.Builder<ListVolumeInfoRequest, ListVolumeInfoResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListVolumeInfoRequest.class, ListVolumeInfoResponse.class)
                .withName("ListVolumeInfo")
                .withUri("/v3/{project_id}/instances/{instance_id}/volumes")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListVolumeInfoRequest::getInstanceId, ListVolumeInfoRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListVolumeInfoRequest::getXLanguage, ListVolumeInfoRequest::setXLanguage));

        // response
        builder.<String>withResponseField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(ListVolumeInfoResponse::getBody, ListVolumeInfoResponse::setBody));

        return builder.build();
    }

    public static final HttpRequestDef<ListXellogFilesRequest, ListXellogFilesResponse> listXellogFiles =
        genForListXellogFiles();

    private static HttpRequestDef<ListXellogFilesRequest, ListXellogFilesResponse> genForListXellogFiles() {
        // basic
        HttpRequestDef.Builder<ListXellogFilesRequest, ListXellogFilesResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListXellogFilesRequest.class, ListXellogFilesResponse.class)
                .withName("ListXellogFiles")
                .withUri("/v3/{project_id}/instances/{instance_id}/xellog-files")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListXellogFilesRequest::getInstanceId, ListXellogFilesRequest::setInstanceId));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListXellogFilesRequest::getOffset, ListXellogFilesRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListXellogFilesRequest::getLimit, ListXellogFilesRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListXellogFilesRequest::getXLanguage, ListXellogFilesRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<MigrateFollowerRequest, MigrateFollowerResponse> migrateFollower =
        genForMigrateFollower();

    private static HttpRequestDef<MigrateFollowerRequest, MigrateFollowerResponse> genForMigrateFollower() {
        // basic
        HttpRequestDef.Builder<MigrateFollowerRequest, MigrateFollowerResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, MigrateFollowerRequest.class, MigrateFollowerResponse.class)
                .withName("MigrateFollower")
                .withUri("/v3/{project_id}/instances/{instance_id}/migrateslave")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(MigrateFollowerRequest::getInstanceId, MigrateFollowerRequest::setInstanceId));
        builder.<MigrateFollowerRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(MigrateFollowerRequest.XLanguageEnum.class),
            f -> f.withMarshaller(MigrateFollowerRequest::getXLanguage, MigrateFollowerRequest::setXLanguage));
        builder.<FollowerMigrateRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(FollowerMigrateRequest.class),
            f -> f.withMarshaller(MigrateFollowerRequest::getBody, MigrateFollowerRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ModifyNewBackupEncryptRequest, ModifyNewBackupEncryptResponse> modifyNewBackupEncrypt =
        genForModifyNewBackupEncrypt();

    private static HttpRequestDef<ModifyNewBackupEncryptRequest, ModifyNewBackupEncryptResponse> genForModifyNewBackupEncrypt() {
        // basic
        HttpRequestDef.Builder<ModifyNewBackupEncryptRequest, ModifyNewBackupEncryptResponse> builder = HttpRequestDef
            .builder(HttpMethod.POST, ModifyNewBackupEncryptRequest.class, ModifyNewBackupEncryptResponse.class)
            .withName("ModifyNewBackupEncrypt")
            .withUri("/v3/{project_id}/instances/{instance_id}/backups/encryption")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ModifyNewBackupEncryptRequest::getInstanceId,
                ModifyNewBackupEncryptRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ModifyNewBackupEncryptRequest::getXLanguage,
                ModifyNewBackupEncryptRequest::setXLanguage));
        builder.<ModifyNewBackupEncryptRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ModifyNewBackupEncryptRequestBody.class),
            f -> f.withMarshaller(ModifyNewBackupEncryptRequest::getBody, ModifyNewBackupEncryptRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ModifyPostgresqlHbaConfRequest, ModifyPostgresqlHbaConfResponse> modifyPostgresqlHbaConf =
        genForModifyPostgresqlHbaConf();

    private static HttpRequestDef<ModifyPostgresqlHbaConfRequest, ModifyPostgresqlHbaConfResponse> genForModifyPostgresqlHbaConf() {
        // basic
        HttpRequestDef.Builder<ModifyPostgresqlHbaConfRequest, ModifyPostgresqlHbaConfResponse> builder = HttpRequestDef
            .builder(HttpMethod.PUT, ModifyPostgresqlHbaConfRequest.class, ModifyPostgresqlHbaConfResponse.class)
            .withName("ModifyPostgresqlHbaConf")
            .withUri("/v3/{project_id}/instances/{instance_id}/hba-info")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ModifyPostgresqlHbaConfRequest::getInstanceId,
                ModifyPostgresqlHbaConfRequest::setInstanceId));
        builder.<List<PostgresqlHbaConf>>withRequestField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(List.class),
            f -> f.withMarshaller(ModifyPostgresqlHbaConfRequest::getBody, ModifyPostgresqlHbaConfRequest::setBody)
                .withInnerContainerType(PostgresqlHbaConf.class));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ModifyRdSforMySqlProxyRouteModeRequest, ModifyRdSforMySqlProxyRouteModeResponse> modifyRdSforMySqlProxyRouteMode =
        genForModifyRdSforMySqlProxyRouteMode();

    private static HttpRequestDef<ModifyRdSforMySqlProxyRouteModeRequest, ModifyRdSforMySqlProxyRouteModeResponse> genForModifyRdSforMySqlProxyRouteMode() {
        // basic
        HttpRequestDef.Builder<ModifyRdSforMySqlProxyRouteModeRequest, ModifyRdSforMySqlProxyRouteModeResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST,
                    ModifyRdSforMySqlProxyRouteModeRequest.class,
                    ModifyRdSforMySqlProxyRouteModeResponse.class)
                .withName("ModifyRdSforMySqlProxyRouteMode")
                .withUri("/v3/{project_id}/instances/{instance_id}/proxy/{proxy_id}/route-mode")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ModifyRdSforMySqlProxyRouteModeRequest::getInstanceId,
                ModifyRdSforMySqlProxyRouteModeRequest::setInstanceId));
        builder.<String>withRequestField("proxy_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ModifyRdSforMySqlProxyRouteModeRequest::getProxyId,
                ModifyRdSforMySqlProxyRouteModeRequest::setProxyId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ModifyRdSforMySqlProxyRouteModeRequest::getXLanguage,
                ModifyRdSforMySqlProxyRouteModeRequest::setXLanguage));
        builder.<ModifyMySqlProxyRouteModeRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ModifyMySqlProxyRouteModeRequest.class),
            f -> f.withMarshaller(ModifyRdSforMySqlProxyRouteModeRequest::getBody,
                ModifyRdSforMySqlProxyRouteModeRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<NotifyReplaceNodeRequest, NotifyReplaceNodeResponse> notifyReplaceNode =
        genForNotifyReplaceNode();

    private static HttpRequestDef<NotifyReplaceNodeRequest, NotifyReplaceNodeResponse> genForNotifyReplaceNode() {
        // basic
        HttpRequestDef.Builder<NotifyReplaceNodeRequest, NotifyReplaceNodeResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, NotifyReplaceNodeRequest.class, NotifyReplaceNodeResponse.class)
                .withName("NotifyReplaceNode")
                .withUri("/v3/{project_id}/instances/{instance_id}/replace-node")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(NotifyReplaceNodeRequest::getInstanceId, NotifyReplaceNodeRequest::setInstanceId));
        builder.<NotifyReplaceNodeRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(NotifyReplaceNodeRequest.XLanguageEnum.class),
            f -> f.withMarshaller(NotifyReplaceNodeRequest::getXLanguage, NotifyReplaceNodeRequest::setXLanguage));
        builder.<ReplaceNodeRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ReplaceNodeRequest.class),
            f -> f.withMarshaller(NotifyReplaceNodeRequest::getBody, NotifyReplaceNodeRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<QueryNewBackupEncryptionRequest, QueryNewBackupEncryptionResponse> queryNewBackupEncryption =
        genForQueryNewBackupEncryption();

    private static HttpRequestDef<QueryNewBackupEncryptionRequest, QueryNewBackupEncryptionResponse> genForQueryNewBackupEncryption() {
        // basic
        HttpRequestDef.Builder<QueryNewBackupEncryptionRequest, QueryNewBackupEncryptionResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET, QueryNewBackupEncryptionRequest.class, QueryNewBackupEncryptionResponse.class)
                .withName("QueryNewBackupEncryption")
                .withUri("/v3/{project_id}/instances/{instance_id}/backups/encryption")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(QueryNewBackupEncryptionRequest::getInstanceId,
                QueryNewBackupEncryptionRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(QueryNewBackupEncryptionRequest::getXLanguage,
                QueryNewBackupEncryptionRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ResetConfigurationRequest, ResetConfigurationResponse> resetConfiguration =
        genForResetConfiguration();

    private static HttpRequestDef<ResetConfigurationRequest, ResetConfigurationResponse> genForResetConfiguration() {
        // basic
        HttpRequestDef.Builder<ResetConfigurationRequest, ResetConfigurationResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, ResetConfigurationRequest.class, ResetConfigurationResponse.class)
                .withName("ResetConfiguration")
                .withUri("/v3/{project_id}/configurations/{config_id}/reset")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("config_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ResetConfigurationRequest::getConfigId, ResetConfigurationRequest::setConfigId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ResetConfigurationRequest::getXLanguage, ResetConfigurationRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<RestoreExistInstanceRequest, RestoreExistInstanceResponse> restoreExistInstance =
        genForRestoreExistInstance();

    private static HttpRequestDef<RestoreExistInstanceRequest, RestoreExistInstanceResponse> genForRestoreExistInstance() {
        // basic
        HttpRequestDef.Builder<RestoreExistInstanceRequest, RestoreExistInstanceResponse> builder = HttpRequestDef
            .builder(HttpMethod.POST, RestoreExistInstanceRequest.class, RestoreExistInstanceResponse.class)
            .withName("RestoreExistInstance")
            .withUri("/v3.1/{project_id}/instances/recovery")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(RestoreExistInstanceRequest::getXLanguage,
                RestoreExistInstanceRequest::setXLanguage));
        builder.<RestoreExistingInstanceRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(RestoreExistingInstanceRequestBody.class),
            f -> f.withMarshaller(RestoreExistInstanceRequest::getBody, RestoreExistInstanceRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<RestoreLogReplayDatabaseRequest, RestoreLogReplayDatabaseResponse> restoreLogReplayDatabase =
        genForRestoreLogReplayDatabase();

    private static HttpRequestDef<RestoreLogReplayDatabaseRequest, RestoreLogReplayDatabaseResponse> genForRestoreLogReplayDatabase() {
        // basic
        HttpRequestDef.Builder<RestoreLogReplayDatabaseRequest, RestoreLogReplayDatabaseResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST, RestoreLogReplayDatabaseRequest.class, RestoreLogReplayDatabaseResponse.class)
                .withName("RestoreLogReplayDatabase")
                .withUri("/v3/{project_id}/instances/{instance_id}/log-replay/database")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(RestoreLogReplayDatabaseRequest::getInstanceId,
                RestoreLogReplayDatabaseRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(RestoreLogReplayDatabaseRequest::getXLanguage,
                RestoreLogReplayDatabaseRequest::setXLanguage));
        builder.<LogReplayDatabaseReq>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(LogReplayDatabaseReq.class),
            f -> f.withMarshaller(RestoreLogReplayDatabaseRequest::getBody, RestoreLogReplayDatabaseRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<RestoreTablesRequest, RestoreTablesResponse> restoreTables =
        genForRestoreTables();

    private static HttpRequestDef<RestoreTablesRequest, RestoreTablesResponse> genForRestoreTables() {
        // basic
        HttpRequestDef.Builder<RestoreTablesRequest, RestoreTablesResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, RestoreTablesRequest.class, RestoreTablesResponse.class)
                .withName("RestoreTables")
                .withUri("/v3/{project_id}/instances/{instance_id}/restore/tables")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(RestoreTablesRequest::getInstanceId, RestoreTablesRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(RestoreTablesRequest::getXLanguage, RestoreTablesRequest::setXLanguage));
        builder.<RestoreTablesRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(RestoreTablesRequestBody.class),
            f -> f.withMarshaller(RestoreTablesRequest::getBody, RestoreTablesRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<RestoreTablesNewRequest, RestoreTablesNewResponse> restoreTablesNew =
        genForRestoreTablesNew();

    private static HttpRequestDef<RestoreTablesNewRequest, RestoreTablesNewResponse> genForRestoreTablesNew() {
        // basic
        HttpRequestDef.Builder<RestoreTablesNewRequest, RestoreTablesNewResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, RestoreTablesNewRequest.class, RestoreTablesNewResponse.class)
                .withName("RestoreTablesNew")
                .withUri("/v3.1/{project_id}/instances/{instance_id}/restore/tables")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(RestoreTablesNewRequest::getInstanceId, RestoreTablesNewRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(RestoreTablesNewRequest::getXLanguage, RestoreTablesNewRequest::setXLanguage));
        builder.<RestoreTablesNewRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(RestoreTablesNewRequestBody.class),
            f -> f.withMarshaller(RestoreTablesNewRequest::getBody, RestoreTablesNewRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<RestoreToExistingInstanceRequest, RestoreToExistingInstanceResponse> restoreToExistingInstance =
        genForRestoreToExistingInstance();

    private static HttpRequestDef<RestoreToExistingInstanceRequest, RestoreToExistingInstanceResponse> genForRestoreToExistingInstance() {
        // basic
        HttpRequestDef.Builder<RestoreToExistingInstanceRequest, RestoreToExistingInstanceResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST,
                    RestoreToExistingInstanceRequest.class,
                    RestoreToExistingInstanceResponse.class)
                .withName("RestoreToExistingInstance")
                .withUri("/v3/{project_id}/instances/recovery")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(RestoreToExistingInstanceRequest::getXLanguage,
                RestoreToExistingInstanceRequest::setXLanguage));
        builder.<RestoreToExistingInstanceRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(RestoreToExistingInstanceRequestBody.class),
            f -> f.withMarshaller(RestoreToExistingInstanceRequest::getBody,
                RestoreToExistingInstanceRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<SetAuditlogPolicyRequest, SetAuditlogPolicyResponse> setAuditlogPolicy =
        genForSetAuditlogPolicy();

    private static HttpRequestDef<SetAuditlogPolicyRequest, SetAuditlogPolicyResponse> genForSetAuditlogPolicy() {
        // basic
        HttpRequestDef.Builder<SetAuditlogPolicyRequest, SetAuditlogPolicyResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, SetAuditlogPolicyRequest.class, SetAuditlogPolicyResponse.class)
                .withName("SetAuditlogPolicy")
                .withUri("/v3/{project_id}/instances/{instance_id}/auditlog-policy")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetAuditlogPolicyRequest::getInstanceId, SetAuditlogPolicyRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetAuditlogPolicyRequest::getXLanguage, SetAuditlogPolicyRequest::setXLanguage));
        builder.<SetAuditlogPolicyRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(SetAuditlogPolicyRequestBody.class),
            f -> f.withMarshaller(SetAuditlogPolicyRequest::getBody, SetAuditlogPolicyRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<SetAutoEnlargePolicyRequest, SetAutoEnlargePolicyResponse> setAutoEnlargePolicy =
        genForSetAutoEnlargePolicy();

    private static HttpRequestDef<SetAutoEnlargePolicyRequest, SetAutoEnlargePolicyResponse> genForSetAutoEnlargePolicy() {
        // basic
        HttpRequestDef.Builder<SetAutoEnlargePolicyRequest, SetAutoEnlargePolicyResponse> builder = HttpRequestDef
            .builder(HttpMethod.PUT, SetAutoEnlargePolicyRequest.class, SetAutoEnlargePolicyResponse.class)
            .withName("SetAutoEnlargePolicy")
            .withUri("/v3/{project_id}/instances/{instance_id}/disk-auto-expansion")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetAutoEnlargePolicyRequest::getInstanceId,
                SetAutoEnlargePolicyRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetAutoEnlargePolicyRequest::getXLanguage,
                SetAutoEnlargePolicyRequest::setXLanguage));
        builder.<CustomerModifyAutoEnlargePolicyReq>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(CustomerModifyAutoEnlargePolicyReq.class),
            f -> f.withMarshaller(SetAutoEnlargePolicyRequest::getBody, SetAutoEnlargePolicyRequest::setBody));

        // response
        builder.<String>withResponseField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(SetAutoEnlargePolicyResponse::getBody, SetAutoEnlargePolicyResponse::setBody));

        return builder.build();
    }

    public static final HttpRequestDef<SetAutoScalingPolicyRequest, SetAutoScalingPolicyResponse> setAutoScalingPolicy =
        genForSetAutoScalingPolicy();

    private static HttpRequestDef<SetAutoScalingPolicyRequest, SetAutoScalingPolicyResponse> genForSetAutoScalingPolicy() {
        // basic
        HttpRequestDef.Builder<SetAutoScalingPolicyRequest, SetAutoScalingPolicyResponse> builder = HttpRequestDef
            .builder(HttpMethod.PUT, SetAutoScalingPolicyRequest.class, SetAutoScalingPolicyResponse.class)
            .withName("SetAutoScalingPolicy")
            .withUri("/v3/{project_id}/instances/{instance_id}/auto-scaling/policy")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetAutoScalingPolicyRequest::getInstanceId,
                SetAutoScalingPolicyRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetAutoScalingPolicyRequest::getXLanguage,
                SetAutoScalingPolicyRequest::setXLanguage));
        builder.<SetAutoScalingPolicyRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(SetAutoScalingPolicyRequestBody.class),
            f -> f.withMarshaller(SetAutoScalingPolicyRequest::getBody, SetAutoScalingPolicyRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<SetAutoUpgradePolicyRequest, SetAutoUpgradePolicyResponse> setAutoUpgradePolicy =
        genForSetAutoUpgradePolicy();

    private static HttpRequestDef<SetAutoUpgradePolicyRequest, SetAutoUpgradePolicyResponse> genForSetAutoUpgradePolicy() {
        // basic
        HttpRequestDef.Builder<SetAutoUpgradePolicyRequest, SetAutoUpgradePolicyResponse> builder = HttpRequestDef
            .builder(HttpMethod.PUT, SetAutoUpgradePolicyRequest.class, SetAutoUpgradePolicyResponse.class)
            .withName("SetAutoUpgradePolicy")
            .withUri("/v3/{project_id}/instances/{instance_id}/db-auto-upgrade")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetAutoUpgradePolicyRequest::getInstanceId,
                SetAutoUpgradePolicyRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetAutoUpgradePolicyRequest::getXLanguage,
                SetAutoUpgradePolicyRequest::setXLanguage));
        builder.<CustomerModifyAutoUpgradePolicyReq>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(CustomerModifyAutoUpgradePolicyReq.class),
            f -> f.withMarshaller(SetAutoUpgradePolicyRequest::getBody, SetAutoUpgradePolicyRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<SetBackupPolicyRequest, SetBackupPolicyResponse> setBackupPolicy =
        genForSetBackupPolicy();

    private static HttpRequestDef<SetBackupPolicyRequest, SetBackupPolicyResponse> genForSetBackupPolicy() {
        // basic
        HttpRequestDef.Builder<SetBackupPolicyRequest, SetBackupPolicyResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, SetBackupPolicyRequest.class, SetBackupPolicyResponse.class)
                .withName("SetBackupPolicy")
                .withUri("/v3/{project_id}/instances/{instance_id}/backups/policy")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetBackupPolicyRequest::getInstanceId, SetBackupPolicyRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetBackupPolicyRequest::getXLanguage, SetBackupPolicyRequest::setXLanguage));
        builder.<SetBackupPolicyRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(SetBackupPolicyRequestBody.class),
            f -> f.withMarshaller(SetBackupPolicyRequest::getBody, SetBackupPolicyRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<SetBackupRetainPolicyRequest, SetBackupRetainPolicyResponse> setBackupRetainPolicy =
        genForSetBackupRetainPolicy();

    private static HttpRequestDef<SetBackupRetainPolicyRequest, SetBackupRetainPolicyResponse> genForSetBackupRetainPolicy() {
        // basic
        HttpRequestDef.Builder<SetBackupRetainPolicyRequest, SetBackupRetainPolicyResponse> builder = HttpRequestDef
            .builder(HttpMethod.PUT, SetBackupRetainPolicyRequest.class, SetBackupRetainPolicyResponse.class)
            .withName("SetBackupRetainPolicy")
            .withUri("/v3/{project_id}/backup-retain-policy")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetBackupRetainPolicyRequest::getXLanguage,
                SetBackupRetainPolicyRequest::setXLanguage));
        builder.<SetBackupRetainPolicyRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(SetBackupRetainPolicyRequestBody.class),
            f -> f.withMarshaller(SetBackupRetainPolicyRequest::getBody, SetBackupRetainPolicyRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<SetBinlogClearPolicyRequest, SetBinlogClearPolicyResponse> setBinlogClearPolicy =
        genForSetBinlogClearPolicy();

    private static HttpRequestDef<SetBinlogClearPolicyRequest, SetBinlogClearPolicyResponse> genForSetBinlogClearPolicy() {
        // basic
        HttpRequestDef.Builder<SetBinlogClearPolicyRequest, SetBinlogClearPolicyResponse> builder = HttpRequestDef
            .builder(HttpMethod.PUT, SetBinlogClearPolicyRequest.class, SetBinlogClearPolicyResponse.class)
            .withName("SetBinlogClearPolicy")
            .withUri("/v3/{project_id}/instances/{instance_id}/binlog/clear-policy")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetBinlogClearPolicyRequest::getInstanceId,
                SetBinlogClearPolicyRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetBinlogClearPolicyRequest::getXLanguage,
                SetBinlogClearPolicyRequest::setXLanguage));
        builder.<BinlogClearPolicyRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(BinlogClearPolicyRequestBody.class),
            f -> f.withMarshaller(SetBinlogClearPolicyRequest::getBody, SetBinlogClearPolicyRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<SetInstancesProxyRestartRequest, SetInstancesProxyRestartResponse> setInstancesProxyRestart =
        genForSetInstancesProxyRestart();

    private static HttpRequestDef<SetInstancesProxyRestartRequest, SetInstancesProxyRestartResponse> genForSetInstancesProxyRestart() {
        // basic
        HttpRequestDef.Builder<SetInstancesProxyRestartRequest, SetInstancesProxyRestartResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST, SetInstancesProxyRestartRequest.class, SetInstancesProxyRestartResponse.class)
                .withName("SetInstancesProxyRestart")
                .withUri("/v3/{project_id}/instances/{instance_id}/proxy/{proxy_id}/restart")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetInstancesProxyRestartRequest::getInstanceId,
                SetInstancesProxyRestartRequest::setInstanceId));
        builder.<String>withRequestField("proxy_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetInstancesProxyRestartRequest::getProxyId,
                SetInstancesProxyRestartRequest::setProxyId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetInstancesProxyRestartRequest::getXLanguage,
                SetInstancesProxyRestartRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<SetLogLtsConfigsRequest, SetLogLtsConfigsResponse> setLogLtsConfigs =
        genForSetLogLtsConfigs();

    private static HttpRequestDef<SetLogLtsConfigsRequest, SetLogLtsConfigsResponse> genForSetLogLtsConfigs() {
        // basic
        HttpRequestDef.Builder<SetLogLtsConfigsRequest, SetLogLtsConfigsResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, SetLogLtsConfigsRequest.class, SetLogLtsConfigsResponse.class)
                .withName("SetLogLtsConfigs")
                .withUri("/v3/{project_id}/{engine}/instances/logs/lts-configs")
                .withContentType("application/json");

        // requests
        builder.<SetLogLtsConfigsRequest.EngineEnum>withRequestField("engine",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(SetLogLtsConfigsRequest.EngineEnum.class),
            f -> f.withMarshaller(SetLogLtsConfigsRequest::getEngine, SetLogLtsConfigsRequest::setEngine));
        builder.<SetLogLtsConfigsRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(SetLogLtsConfigsRequest.XLanguageEnum.class),
            f -> f.withMarshaller(SetLogLtsConfigsRequest::getXLanguage, SetLogLtsConfigsRequest::setXLanguage));
        builder.<AddLogConfigResponseBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(AddLogConfigResponseBody.class),
            f -> f.withMarshaller(SetLogLtsConfigsRequest::getBody, SetLogLtsConfigsRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<SetOffSiteBackupPolicyRequest, SetOffSiteBackupPolicyResponse> setOffSiteBackupPolicy =
        genForSetOffSiteBackupPolicy();

    private static HttpRequestDef<SetOffSiteBackupPolicyRequest, SetOffSiteBackupPolicyResponse> genForSetOffSiteBackupPolicy() {
        // basic
        HttpRequestDef.Builder<SetOffSiteBackupPolicyRequest, SetOffSiteBackupPolicyResponse> builder = HttpRequestDef
            .builder(HttpMethod.PUT, SetOffSiteBackupPolicyRequest.class, SetOffSiteBackupPolicyResponse.class)
            .withName("SetOffSiteBackupPolicy")
            .withUri("/v3/{project_id}/instances/{instance_id}/backups/offsite-policy")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetOffSiteBackupPolicyRequest::getInstanceId,
                SetOffSiteBackupPolicyRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetOffSiteBackupPolicyRequest::getXLanguage,
                SetOffSiteBackupPolicyRequest::setXLanguage));
        builder.<SetOffSiteBackupPolicyRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(SetOffSiteBackupPolicyRequestBody.class),
            f -> f.withMarshaller(SetOffSiteBackupPolicyRequest::getBody, SetOffSiteBackupPolicyRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<SetRdsDBFaultPolicyRequest, SetRdsDBFaultPolicyResponse> setRdsDBFaultPolicy =
        genForSetRdsDBFaultPolicy();

    private static HttpRequestDef<SetRdsDBFaultPolicyRequest, SetRdsDBFaultPolicyResponse> genForSetRdsDBFaultPolicy() {
        // basic
        HttpRequestDef.Builder<SetRdsDBFaultPolicyRequest, SetRdsDBFaultPolicyResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, SetRdsDBFaultPolicyRequest.class, SetRdsDBFaultPolicyResponse.class)
                .withName("SetRdsDBFaultPolicy")
                .withUri("/v3/{project_id}/instances/{instance_id}/failover/db-policy")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetRdsDBFaultPolicyRequest::getInstanceId,
                SetRdsDBFaultPolicyRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetRdsDBFaultPolicyRequest::getXLanguage, SetRdsDBFaultPolicyRequest::setXLanguage));
        builder.<RdsDBFaultPolicyReq>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(RdsDBFaultPolicyReq.class),
            f -> f.withMarshaller(SetRdsDBFaultPolicyRequest::getBody, SetRdsDBFaultPolicyRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<SetSecondLevelMonitorRequest, SetSecondLevelMonitorResponse> setSecondLevelMonitor =
        genForSetSecondLevelMonitor();

    private static HttpRequestDef<SetSecondLevelMonitorRequest, SetSecondLevelMonitorResponse> genForSetSecondLevelMonitor() {
        // basic
        HttpRequestDef.Builder<SetSecondLevelMonitorRequest, SetSecondLevelMonitorResponse> builder = HttpRequestDef
            .builder(HttpMethod.PUT, SetSecondLevelMonitorRequest.class, SetSecondLevelMonitorResponse.class)
            .withName("SetSecondLevelMonitor")
            .withUri("/v3/{project_id}/instances/{instance_id}/second-level-monitor")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetSecondLevelMonitorRequest::getInstanceId,
                SetSecondLevelMonitorRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetSecondLevelMonitorRequest::getXLanguage,
                SetSecondLevelMonitorRequest::setXLanguage));
        builder.<SecondMonitor>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(SecondMonitor.class),
            f -> f.withMarshaller(SetSecondLevelMonitorRequest::getBody, SetSecondLevelMonitorRequest::setBody));

        // response
        builder.<String>withResponseField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(SetSecondLevelMonitorResponse::getBody, SetSecondLevelMonitorResponse::setBody));

        return builder.build();
    }

    public static final HttpRequestDef<SetSecurityGroupRequest, SetSecurityGroupResponse> setSecurityGroup =
        genForSetSecurityGroup();

    private static HttpRequestDef<SetSecurityGroupRequest, SetSecurityGroupResponse> genForSetSecurityGroup() {
        // basic
        HttpRequestDef.Builder<SetSecurityGroupRequest, SetSecurityGroupResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, SetSecurityGroupRequest.class, SetSecurityGroupResponse.class)
                .withName("SetSecurityGroup")
                .withUri("/v3/{project_id}/instances/{instance_id}/security-group")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetSecurityGroupRequest::getInstanceId, SetSecurityGroupRequest::setInstanceId));
        builder.<SetSecurityGroupRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(SetSecurityGroupRequest.XLanguageEnum.class),
            f -> f.withMarshaller(SetSecurityGroupRequest::getXLanguage, SetSecurityGroupRequest::setXLanguage));
        builder.<SecurityGroupRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(SecurityGroupRequest.class),
            f -> f.withMarshaller(SetSecurityGroupRequest::getBody, SetSecurityGroupRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<SetSensitiveSlowLogRequest, SetSensitiveSlowLogResponse> setSensitiveSlowLog =
        genForSetSensitiveSlowLog();

    private static HttpRequestDef<SetSensitiveSlowLogRequest, SetSensitiveSlowLogResponse> genForSetSensitiveSlowLog() {
        // basic
        HttpRequestDef.Builder<SetSensitiveSlowLogRequest, SetSensitiveSlowLogResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, SetSensitiveSlowLogRequest.class, SetSensitiveSlowLogResponse.class)
                .withName("SetSensitiveSlowLog")
                .withUri("/v3/{project_id}/instances/{instance_id}/slowlog-sensitization/{status}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetSensitiveSlowLogRequest::getInstanceId,
                SetSensitiveSlowLogRequest::setInstanceId));
        builder.<String>withRequestField("status",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetSensitiveSlowLogRequest::getStatus, SetSensitiveSlowLogRequest::setStatus));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetSensitiveSlowLogRequest::getXLanguage, SetSensitiveSlowLogRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<SetTransferPolicyRequest, SetTransferPolicyResponse> setTransferPolicy =
        genForSetTransferPolicy();

    private static HttpRequestDef<SetTransferPolicyRequest, SetTransferPolicyResponse> genForSetTransferPolicy() {
        // basic
        HttpRequestDef.Builder<SetTransferPolicyRequest, SetTransferPolicyResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, SetTransferPolicyRequest.class, SetTransferPolicyResponse.class)
                .withName("SetTransferPolicy")
                .withUri("/v3/{project_id}/instances/{instance_id}/backups/transfer/policy")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetTransferPolicyRequest::getInstanceId, SetTransferPolicyRequest::setInstanceId));
        builder.<SetTransferPolicyRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(SetTransferPolicyRequestBody.class),
            f -> f.withMarshaller(SetTransferPolicyRequest::getBody, SetTransferPolicyRequest::setBody));

        // response
        builder.<String>withResponseField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(SetTransferPolicyResponse::getBody, SetTransferPolicyResponse::setBody));

        return builder.build();
    }

    public static final HttpRequestDef<ShowAuditlogDownloadLinkRequest, ShowAuditlogDownloadLinkResponse> showAuditlogDownloadLink =
        genForShowAuditlogDownloadLink();

    private static HttpRequestDef<ShowAuditlogDownloadLinkRequest, ShowAuditlogDownloadLinkResponse> genForShowAuditlogDownloadLink() {
        // basic
        HttpRequestDef.Builder<ShowAuditlogDownloadLinkRequest, ShowAuditlogDownloadLinkResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST, ShowAuditlogDownloadLinkRequest.class, ShowAuditlogDownloadLinkResponse.class)
                .withName("ShowAuditlogDownloadLink")
                .withUri("/v3/{project_id}/instances/{instance_id}/auditlog-links")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowAuditlogDownloadLinkRequest::getInstanceId,
                ShowAuditlogDownloadLinkRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowAuditlogDownloadLinkRequest::getXLanguage,
                ShowAuditlogDownloadLinkRequest::setXLanguage));
        builder.<GenerateAuditlogDownloadLinkRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(GenerateAuditlogDownloadLinkRequest.class),
            f -> f.withMarshaller(ShowAuditlogDownloadLinkRequest::getBody, ShowAuditlogDownloadLinkRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowAuditlogPolicyRequest, ShowAuditlogPolicyResponse> showAuditlogPolicy =
        genForShowAuditlogPolicy();

    private static HttpRequestDef<ShowAuditlogPolicyRequest, ShowAuditlogPolicyResponse> genForShowAuditlogPolicy() {
        // basic
        HttpRequestDef.Builder<ShowAuditlogPolicyRequest, ShowAuditlogPolicyResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowAuditlogPolicyRequest.class, ShowAuditlogPolicyResponse.class)
                .withName("ShowAuditlogPolicy")
                .withUri("/v3/{project_id}/instances/{instance_id}/auditlog-policy")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowAuditlogPolicyRequest::getInstanceId, ShowAuditlogPolicyRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowAuditlogPolicyRequest::getXLanguage, ShowAuditlogPolicyRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowAutoEnlargePolicyRequest, ShowAutoEnlargePolicyResponse> showAutoEnlargePolicy =
        genForShowAutoEnlargePolicy();

    private static HttpRequestDef<ShowAutoEnlargePolicyRequest, ShowAutoEnlargePolicyResponse> genForShowAutoEnlargePolicy() {
        // basic
        HttpRequestDef.Builder<ShowAutoEnlargePolicyRequest, ShowAutoEnlargePolicyResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ShowAutoEnlargePolicyRequest.class, ShowAutoEnlargePolicyResponse.class)
            .withName("ShowAutoEnlargePolicy")
            .withUri("/v3/{project_id}/instances/{instance_id}/disk-auto-expansion")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowAutoEnlargePolicyRequest::getInstanceId,
                ShowAutoEnlargePolicyRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowAutoEnlargePolicyRequest::getXLanguage,
                ShowAutoEnlargePolicyRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowAutoUpgradePolicyRequest, ShowAutoUpgradePolicyResponse> showAutoUpgradePolicy =
        genForShowAutoUpgradePolicy();

    private static HttpRequestDef<ShowAutoUpgradePolicyRequest, ShowAutoUpgradePolicyResponse> genForShowAutoUpgradePolicy() {
        // basic
        HttpRequestDef.Builder<ShowAutoUpgradePolicyRequest, ShowAutoUpgradePolicyResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ShowAutoUpgradePolicyRequest.class, ShowAutoUpgradePolicyResponse.class)
            .withName("ShowAutoUpgradePolicy")
            .withUri("/v3/{project_id}/instances/{instance_id}/db-auto-upgrade")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowAutoUpgradePolicyRequest::getInstanceId,
                ShowAutoUpgradePolicyRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowAutoUpgradePolicyRequest::getXLanguage,
                ShowAutoUpgradePolicyRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowAvailableBuildDrInstanceRequest, ShowAvailableBuildDrInstanceResponse> showAvailableBuildDrInstance =
        genForShowAvailableBuildDrInstance();

    private static HttpRequestDef<ShowAvailableBuildDrInstanceRequest, ShowAvailableBuildDrInstanceResponse> genForShowAvailableBuildDrInstance() {
        // basic
        HttpRequestDef.Builder<ShowAvailableBuildDrInstanceRequest, ShowAvailableBuildDrInstanceResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ShowAvailableBuildDrInstanceRequest.class,
                    ShowAvailableBuildDrInstanceResponse.class)
                .withName("ShowAvailableBuildDrInstance")
                .withUri("/v3/{project_id}/instances/disaster-recovery-instance")
                .withContentType("application/json");

        // requests
        builder.<ShowAvailableBuildDrInstanceRequest.TypeEnum>withRequestField("type",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ShowAvailableBuildDrInstanceRequest.TypeEnum.class),
            f -> f.withMarshaller(ShowAvailableBuildDrInstanceRequest::getType,
                ShowAvailableBuildDrInstanceRequest::setType));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowAvailableBuildDrInstanceRequest::getXLanguage,
                ShowAvailableBuildDrInstanceRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowAvailableCorsVpcsRequest, ShowAvailableCorsVpcsResponse> showAvailableCorsVpcs =
        genForShowAvailableCorsVpcs();

    private static HttpRequestDef<ShowAvailableCorsVpcsRequest, ShowAvailableCorsVpcsResponse> genForShowAvailableCorsVpcs() {
        // basic
        HttpRequestDef.Builder<ShowAvailableCorsVpcsRequest, ShowAvailableCorsVpcsResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ShowAvailableCorsVpcsRequest.class, ShowAvailableCorsVpcsResponse.class)
            .withName("ShowAvailableCorsVpcs")
            .withUri("/v3/{project_id}/instances/available-cors-vpcs")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowAvailableCorsVpcsRequest::getXLanguage,
                ShowAvailableCorsVpcsRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowAvailableVersionRequest, ShowAvailableVersionResponse> showAvailableVersion =
        genForShowAvailableVersion();

    private static HttpRequestDef<ShowAvailableVersionRequest, ShowAvailableVersionResponse> genForShowAvailableVersion() {
        // basic
        HttpRequestDef.Builder<ShowAvailableVersionRequest, ShowAvailableVersionResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ShowAvailableVersionRequest.class, ShowAvailableVersionResponse.class)
            .withName("ShowAvailableVersion")
            .withUri("/v3/{project_id}/instances/{instance_id}/major-version/available-version")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowAvailableVersionRequest::getInstanceId,
                ShowAvailableVersionRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowAvailableVersionRequest::getXLanguage,
                ShowAvailableVersionRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowBackupConfigRequest, ShowBackupConfigResponse> showBackupConfig =
        genForShowBackupConfig();

    private static HttpRequestDef<ShowBackupConfigRequest, ShowBackupConfigResponse> genForShowBackupConfig() {
        // basic
        HttpRequestDef.Builder<ShowBackupConfigRequest, ShowBackupConfigResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowBackupConfigRequest.class, ShowBackupConfigResponse.class)
                .withName("ShowBackupConfig")
                .withUri("/v3/{project_id}/instances/{instance_id}/backups/config")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowBackupConfigRequest::getInstanceId, ShowBackupConfigRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowBackupConfigRequest::getXLanguage, ShowBackupConfigRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowBackupDownloadLinkRequest, ShowBackupDownloadLinkResponse> showBackupDownloadLink =
        genForShowBackupDownloadLink();

    private static HttpRequestDef<ShowBackupDownloadLinkRequest, ShowBackupDownloadLinkResponse> genForShowBackupDownloadLink() {
        // basic
        HttpRequestDef.Builder<ShowBackupDownloadLinkRequest, ShowBackupDownloadLinkResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ShowBackupDownloadLinkRequest.class, ShowBackupDownloadLinkResponse.class)
            .withName("ShowBackupDownloadLink")
            .withUri("/v3/{project_id}/backup-files")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("backup_id",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowBackupDownloadLinkRequest::getBackupId,
                ShowBackupDownloadLinkRequest::setBackupId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowBackupDownloadLinkRequest::getXLanguage,
                ShowBackupDownloadLinkRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowBackupPolicyRequest, ShowBackupPolicyResponse> showBackupPolicy =
        genForShowBackupPolicy();

    private static HttpRequestDef<ShowBackupPolicyRequest, ShowBackupPolicyResponse> genForShowBackupPolicy() {
        // basic
        HttpRequestDef.Builder<ShowBackupPolicyRequest, ShowBackupPolicyResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowBackupPolicyRequest.class, ShowBackupPolicyResponse.class)
                .withName("ShowBackupPolicy")
                .withUri("/v3/{project_id}/instances/{instance_id}/backups/policy")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowBackupPolicyRequest::getInstanceId, ShowBackupPolicyRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowBackupPolicyRequest::getXLanguage, ShowBackupPolicyRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowBackupRetainPolicyRequest, ShowBackupRetainPolicyResponse> showBackupRetainPolicy =
        genForShowBackupRetainPolicy();

    private static HttpRequestDef<ShowBackupRetainPolicyRequest, ShowBackupRetainPolicyResponse> genForShowBackupRetainPolicy() {
        // basic
        HttpRequestDef.Builder<ShowBackupRetainPolicyRequest, ShowBackupRetainPolicyResponse> builder = HttpRequestDef
            .builder(HttpMethod.POST, ShowBackupRetainPolicyRequest.class, ShowBackupRetainPolicyResponse.class)
            .withName("ShowBackupRetainPolicy")
            .withUri("/v3/{project_id}/backup-retain-policy")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowBackupRetainPolicyRequest::getXLanguage,
                ShowBackupRetainPolicyRequest::setXLanguage));
        builder.<ShowBackupRetainPolicyRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ShowBackupRetainPolicyRequestBody.class),
            f -> f.withMarshaller(ShowBackupRetainPolicyRequest::getBody, ShowBackupRetainPolicyRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowBackupUsageRequest, ShowBackupUsageResponse> showBackupUsage =
        genForShowBackupUsage();

    private static HttpRequestDef<ShowBackupUsageRequest, ShowBackupUsageResponse> genForShowBackupUsage() {
        // basic
        HttpRequestDef.Builder<ShowBackupUsageRequest, ShowBackupUsageResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowBackupUsageRequest.class, ShowBackupUsageResponse.class)
                .withName("ShowBackupUsage")
                .withUri("/v3/{project_id}/backups/backup-usage")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("engine",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowBackupUsageRequest::getEngine, ShowBackupUsageRequest::setEngine));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowBackupUsageRequest::getXLanguage, ShowBackupUsageRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowBackupUsageAlarmConfigRequest, ShowBackupUsageAlarmConfigResponse> showBackupUsageAlarmConfig =
        genForShowBackupUsageAlarmConfig();

    private static HttpRequestDef<ShowBackupUsageAlarmConfigRequest, ShowBackupUsageAlarmConfigResponse> genForShowBackupUsageAlarmConfig() {
        // basic
        HttpRequestDef.Builder<ShowBackupUsageAlarmConfigRequest, ShowBackupUsageAlarmConfigResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ShowBackupUsageAlarmConfigRequest.class,
                    ShowBackupUsageAlarmConfigResponse.class)
                .withName("ShowBackupUsageAlarmConfig")
                .withUri("/v3/{project_id}/backups/usage-alarm-config")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowBackupUsageAlarmConfigRequest::getXLanguage,
                ShowBackupUsageAlarmConfigRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowBackupUsageExceededInstancesRequest, ShowBackupUsageExceededInstancesResponse> showBackupUsageExceededInstances =
        genForShowBackupUsageExceededInstances();

    private static HttpRequestDef<ShowBackupUsageExceededInstancesRequest, ShowBackupUsageExceededInstancesResponse> genForShowBackupUsageExceededInstances() {
        // basic
        HttpRequestDef.Builder<ShowBackupUsageExceededInstancesRequest, ShowBackupUsageExceededInstancesResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ShowBackupUsageExceededInstancesRequest.class,
                    ShowBackupUsageExceededInstancesResponse.class)
                .withName("ShowBackupUsageExceededInstances")
                .withUri("/v3/{project_id}/backups/usage-alarm/exceeded-instances")
                .withContentType("application/json");

        // requests
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ShowBackupUsageExceededInstancesRequest::getLimit,
                ShowBackupUsageExceededInstancesRequest::setLimit));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ShowBackupUsageExceededInstancesRequest::getOffset,
                ShowBackupUsageExceededInstancesRequest::setOffset));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowBackupUsageExceededInstancesRequest::getXLanguage,
                ShowBackupUsageExceededInstancesRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowBinlogClearPolicyRequest, ShowBinlogClearPolicyResponse> showBinlogClearPolicy =
        genForShowBinlogClearPolicy();

    private static HttpRequestDef<ShowBinlogClearPolicyRequest, ShowBinlogClearPolicyResponse> genForShowBinlogClearPolicy() {
        // basic
        HttpRequestDef.Builder<ShowBinlogClearPolicyRequest, ShowBinlogClearPolicyResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ShowBinlogClearPolicyRequest.class, ShowBinlogClearPolicyResponse.class)
            .withName("ShowBinlogClearPolicy")
            .withUri("/v3/{project_id}/instances/{instance_id}/binlog/clear-policy")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowBinlogClearPolicyRequest::getInstanceId,
                ShowBinlogClearPolicyRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowBinlogClearPolicyRequest::getXLanguage,
                ShowBinlogClearPolicyRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowConfigurationRequest, ShowConfigurationResponse> showConfiguration =
        genForShowConfiguration();

    private static HttpRequestDef<ShowConfigurationRequest, ShowConfigurationResponse> genForShowConfiguration() {
        // basic
        HttpRequestDef.Builder<ShowConfigurationRequest, ShowConfigurationResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowConfigurationRequest.class, ShowConfigurationResponse.class)
                .withName("ShowConfiguration")
                .withUri("/v3/{project_id}/configurations/{config_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("config_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowConfigurationRequest::getConfigId, ShowConfigurationRequest::setConfigId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowConfigurationRequest::getXLanguage, ShowConfigurationRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowDatabaseLevelDatabaseRequest, ShowDatabaseLevelDatabaseResponse> showDatabaseLevelDatabase =
        genForShowDatabaseLevelDatabase();

    private static HttpRequestDef<ShowDatabaseLevelDatabaseRequest, ShowDatabaseLevelDatabaseResponse> genForShowDatabaseLevelDatabase() {
        // basic
        HttpRequestDef.Builder<ShowDatabaseLevelDatabaseRequest, ShowDatabaseLevelDatabaseResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ShowDatabaseLevelDatabaseRequest.class,
                    ShowDatabaseLevelDatabaseResponse.class)
                .withName("ShowDatabaseLevelDatabase")
                .withUri("/v3/{project_id}/instances/{instance_id}/database/db-table-name")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowDatabaseLevelDatabaseRequest::getInstanceId,
                ShowDatabaseLevelDatabaseRequest::setInstanceId));
        builder.<String>withRequestField("backup_id",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowDatabaseLevelDatabaseRequest::getBackupId,
                ShowDatabaseLevelDatabaseRequest::setBackupId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowDatabaseLevelDatabaseRequest::getXLanguage,
                ShowDatabaseLevelDatabaseRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowDnsNameRequest, ShowDnsNameResponse> showDnsName = genForShowDnsName();

    private static HttpRequestDef<ShowDnsNameRequest, ShowDnsNameResponse> genForShowDnsName() {
        // basic
        HttpRequestDef.Builder<ShowDnsNameRequest, ShowDnsNameResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowDnsNameRequest.class, ShowDnsNameResponse.class)
                .withName("ShowDnsName")
                .withUri("/v3/{project_id}/instances/{instance_id}/dns-ipv6")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowDnsNameRequest::getInstanceId, ShowDnsNameRequest::setInstanceId));
        builder.<String>withRequestField("dns_type",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowDnsNameRequest::getDnsType, ShowDnsNameRequest::setDnsType));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowDnsNameRequest::getXLanguage, ShowDnsNameRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowDomainNameRequest, ShowDomainNameResponse> showDomainName =
        genForShowDomainName();

    private static HttpRequestDef<ShowDomainNameRequest, ShowDomainNameResponse> genForShowDomainName() {
        // basic
        HttpRequestDef.Builder<ShowDomainNameRequest, ShowDomainNameResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowDomainNameRequest.class, ShowDomainNameResponse.class)
                .withName("ShowDomainName")
                .withUri("/v3/{project_id}/instances/{instance_id}/dns")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowDomainNameRequest::getInstanceId, ShowDomainNameRequest::setInstanceId));
        builder.<String>withRequestField("dns_type",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowDomainNameRequest::getDnsType, ShowDomainNameRequest::setDnsType));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowDomainNameRequest::getXLanguage, ShowDomainNameRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowDrReplicaStatusRequest, ShowDrReplicaStatusResponse> showDrReplicaStatus =
        genForShowDrReplicaStatus();

    private static HttpRequestDef<ShowDrReplicaStatusRequest, ShowDrReplicaStatusResponse> genForShowDrReplicaStatus() {
        // basic
        HttpRequestDef.Builder<ShowDrReplicaStatusRequest, ShowDrReplicaStatusResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowDrReplicaStatusRequest.class, ShowDrReplicaStatusResponse.class)
                .withName("ShowDrReplicaStatus")
                .withUri("/v3/{project_id}/instances/{instance_id}/disaster-recovery")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowDrReplicaStatusRequest::getInstanceId,
                ShowDrReplicaStatusRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowDrReplicaStatusRequest::getXLanguage, ShowDrReplicaStatusRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowDrsJobNameRequest, ShowDrsJobNameResponse> showDrsJobName =
        genForShowDrsJobName();

    private static HttpRequestDef<ShowDrsJobNameRequest, ShowDrsJobNameResponse> genForShowDrsJobName() {
        // basic
        HttpRequestDef.Builder<ShowDrsJobNameRequest, ShowDrsJobNameResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowDrsJobNameRequest.class, ShowDrsJobNameResponse.class)
                .withName("ShowDrsJobName")
                .withUri("/v3/{project_id}/instances/{instance_id}/drs-job/name")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowDrsJobNameRequest::getInstanceId, ShowDrsJobNameRequest::setInstanceId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowHistorySessionAnalyseDownloadInfoRequest, ShowHistorySessionAnalyseDownloadInfoResponse> showHistorySessionAnalyseDownloadInfo =
        genForShowHistorySessionAnalyseDownloadInfo();

    private static HttpRequestDef<ShowHistorySessionAnalyseDownloadInfoRequest, ShowHistorySessionAnalyseDownloadInfoResponse> genForShowHistorySessionAnalyseDownloadInfo() {
        // basic
        HttpRequestDef.Builder<ShowHistorySessionAnalyseDownloadInfoRequest, ShowHistorySessionAnalyseDownloadInfoResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ShowHistorySessionAnalyseDownloadInfoRequest.class,
                    ShowHistorySessionAnalyseDownloadInfoResponse.class)
                .withName("ShowHistorySessionAnalyseDownloadInfo")
                .withUri("/v3/{project_id}/instances/{instance_id}/history-session-analyse-upload")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowHistorySessionAnalyseDownloadInfoRequest::getInstanceId,
                ShowHistorySessionAnalyseDownloadInfoRequest::setInstanceId));
        builder.<String>withRequestField("type",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowHistorySessionAnalyseDownloadInfoRequest::getType,
                ShowHistorySessionAnalyseDownloadInfoRequest::setType));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowHistorySessionAnalyseDownloadInfoRequest::getXLanguage,
                ShowHistorySessionAnalyseDownloadInfoRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowHotClodSeparationStatusRequest, ShowHotClodSeparationStatusResponse> showHotClodSeparationStatus =
        genForShowHotClodSeparationStatus();

    private static HttpRequestDef<ShowHotClodSeparationStatusRequest, ShowHotClodSeparationStatusResponse> genForShowHotClodSeparationStatus() {
        // basic
        HttpRequestDef.Builder<ShowHotClodSeparationStatusRequest, ShowHotClodSeparationStatusResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ShowHotClodSeparationStatusRequest.class,
                    ShowHotClodSeparationStatusResponse.class)
                .withName("ShowHotClodSeparationStatus")
                .withUri("/v3/{project_id}/instances/{instance_id}/hot-cold-separation/status")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowHotClodSeparationStatusRequest::getInstanceId,
                ShowHotClodSeparationStatusRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowHotClodSeparationStatusRequest::getXLanguage,
                ShowHotClodSeparationStatusRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowIncreBackupPolicy1Request, ShowIncreBackupPolicy1Response> showIncreBackupPolicy1 =
        genForShowIncreBackupPolicy1();

    private static HttpRequestDef<ShowIncreBackupPolicy1Request, ShowIncreBackupPolicy1Response> genForShowIncreBackupPolicy1() {
        // basic
        HttpRequestDef.Builder<ShowIncreBackupPolicy1Request, ShowIncreBackupPolicy1Response> builder = HttpRequestDef
            .builder(HttpMethod.GET, ShowIncreBackupPolicy1Request.class, ShowIncreBackupPolicy1Response.class)
            .withName("ShowIncreBackupPolicy1")
            .withUri("/v3/{project_id}/instances/{instance_id}/incre-backup/policy")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowIncreBackupPolicy1Request::getInstanceId,
                ShowIncreBackupPolicy1Request::setInstanceId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowInstanceConfigurationRequest, ShowInstanceConfigurationResponse> showInstanceConfiguration =
        genForShowInstanceConfiguration();

    private static HttpRequestDef<ShowInstanceConfigurationRequest, ShowInstanceConfigurationResponse> genForShowInstanceConfiguration() {
        // basic
        HttpRequestDef.Builder<ShowInstanceConfigurationRequest, ShowInstanceConfigurationResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ShowInstanceConfigurationRequest.class,
                    ShowInstanceConfigurationResponse.class)
                .withName("ShowInstanceConfiguration")
                .withUri("/v3/{project_id}/instances/{instance_id}/configurations")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowInstanceConfigurationRequest::getInstanceId,
                ShowInstanceConfigurationRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowInstanceConfigurationRequest::getXLanguage,
                ShowInstanceConfigurationRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowOffSiteBackupPolicyRequest, ShowOffSiteBackupPolicyResponse> showOffSiteBackupPolicy =
        genForShowOffSiteBackupPolicy();

    private static HttpRequestDef<ShowOffSiteBackupPolicyRequest, ShowOffSiteBackupPolicyResponse> genForShowOffSiteBackupPolicy() {
        // basic
        HttpRequestDef.Builder<ShowOffSiteBackupPolicyRequest, ShowOffSiteBackupPolicyResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ShowOffSiteBackupPolicyRequest.class, ShowOffSiteBackupPolicyResponse.class)
            .withName("ShowOffSiteBackupPolicy")
            .withUri("/v3/{project_id}/instances/{instance_id}/backups/offsite-policy")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowOffSiteBackupPolicyRequest::getInstanceId,
                ShowOffSiteBackupPolicyRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowOffSiteBackupPolicyRequest::getXLanguage,
                ShowOffSiteBackupPolicyRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowPrecheckResultRequest, ShowPrecheckResultResponse> showPrecheckResult =
        genForShowPrecheckResult();

    private static HttpRequestDef<ShowPrecheckResultRequest, ShowPrecheckResultResponse> genForShowPrecheckResult() {
        // basic
        HttpRequestDef.Builder<ShowPrecheckResultRequest, ShowPrecheckResultResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowPrecheckResultRequest.class, ShowPrecheckResultResponse.class)
                .withName("ShowPrecheckResult")
                .withUri("/v3/{project_id}/instances/{instance_id}/upgrade-version/precheck-result")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowPrecheckResultRequest::getInstanceId, ShowPrecheckResultRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowPrecheckResultRequest::getXLanguage, ShowPrecheckResultRequest::setXLanguage));

        // response

        builder.<String>withResponseField("X-request-id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(ShowPrecheckResultResponse::getXRequestId,
                ShowPrecheckResultResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<ShowQuotasRequest, ShowQuotasResponse> showQuotas = genForShowQuotas();

    private static HttpRequestDef<ShowQuotasRequest, ShowQuotasResponse> genForShowQuotas() {
        // basic
        HttpRequestDef.Builder<ShowQuotasRequest, ShowQuotasResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowQuotasRequest.class, ShowQuotasResponse.class)
                .withName("ShowQuotas")
                .withUri("/v3/{project_id}/quotas")
                .withContentType("application/json");

        // requests
        builder.<ShowQuotasRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ShowQuotasRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ShowQuotasRequest::getXLanguage, ShowQuotasRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowRebuildSlaveStatusRequest, ShowRebuildSlaveStatusResponse> showRebuildSlaveStatus =
        genForShowRebuildSlaveStatus();

    private static HttpRequestDef<ShowRebuildSlaveStatusRequest, ShowRebuildSlaveStatusResponse> genForShowRebuildSlaveStatus() {
        // basic
        HttpRequestDef.Builder<ShowRebuildSlaveStatusRequest, ShowRebuildSlaveStatusResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ShowRebuildSlaveStatusRequest.class, ShowRebuildSlaveStatusResponse.class)
            .withName("ShowRebuildSlaveStatus")
            .withUri("/v3/{project_id}/instances/{instance_id}/rebuild")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowRebuildSlaveStatusRequest::getInstanceId,
                ShowRebuildSlaveStatusRequest::setInstanceId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowRecyclePolicyRequest, ShowRecyclePolicyResponse> showRecyclePolicy =
        genForShowRecyclePolicy();

    private static HttpRequestDef<ShowRecyclePolicyRequest, ShowRecyclePolicyResponse> genForShowRecyclePolicy() {
        // basic
        HttpRequestDef.Builder<ShowRecyclePolicyRequest, ShowRecyclePolicyResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowRecyclePolicyRequest.class, ShowRecyclePolicyResponse.class)
                .withName("ShowRecyclePolicy")
                .withUri("/v3/{project_id}/instances/recycle-policy")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowRecyclePolicyRequest::getXLanguage, ShowRecyclePolicyRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowReplicationStatusRequest, ShowReplicationStatusResponse> showReplicationStatus =
        genForShowReplicationStatus();

    private static HttpRequestDef<ShowReplicationStatusRequest, ShowReplicationStatusResponse> genForShowReplicationStatus() {
        // basic
        HttpRequestDef.Builder<ShowReplicationStatusRequest, ShowReplicationStatusResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ShowReplicationStatusRequest.class, ShowReplicationStatusResponse.class)
            .withName("ShowReplicationStatus")
            .withUri("/v3/{project_id}/instances/{instance_id}/replication/status")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowReplicationStatusRequest::getInstanceId,
                ShowReplicationStatusRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowReplicationStatusRequest::getXLanguage,
                ShowReplicationStatusRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowRestartPolicyRequest, ShowRestartPolicyResponse> showRestartPolicy =
        genForShowRestartPolicy();

    private static HttpRequestDef<ShowRestartPolicyRequest, ShowRestartPolicyResponse> genForShowRestartPolicy() {
        // basic
        HttpRequestDef.Builder<ShowRestartPolicyRequest, ShowRestartPolicyResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowRestartPolicyRequest.class, ShowRestartPolicyResponse.class)
                .withName("ShowRestartPolicy")
                .withUri("/v3/{project_id}/instances/{instance_id}/restart-policy")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowRestartPolicyRequest::getInstanceId, ShowRestartPolicyRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowRestartPolicyRequest::getXLanguage, ShowRestartPolicyRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowRestoreTablesRequest, ShowRestoreTablesResponse> showRestoreTables =
        genForShowRestoreTables();

    private static HttpRequestDef<ShowRestoreTablesRequest, ShowRestoreTablesResponse> genForShowRestoreTables() {
        // basic
        HttpRequestDef.Builder<ShowRestoreTablesRequest, ShowRestoreTablesResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, ShowRestoreTablesRequest.class, ShowRestoreTablesResponse.class)
                .withName("ShowRestoreTables")
                .withUri("/v3/{project_id}/instances/{instance_id}/get-restore-tables")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowRestoreTablesRequest::getInstanceId, ShowRestoreTablesRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowRestoreTablesRequest::getXLanguage, ShowRestoreTablesRequest::setXLanguage));
        builder.<ShowRestoreTablesRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ShowRestoreTablesRequestBody.class),
            f -> f.withMarshaller(ShowRestoreTablesRequest::getBody, ShowRestoreTablesRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowRiskInfoRequest, ShowRiskInfoResponse> showRiskInfo = genForShowRiskInfo();

    private static HttpRequestDef<ShowRiskInfoRequest, ShowRiskInfoResponse> genForShowRiskInfo() {
        // basic
        HttpRequestDef.Builder<ShowRiskInfoRequest, ShowRiskInfoResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowRiskInfoRequest.class, ShowRiskInfoResponse.class)
                .withName("ShowRiskInfo")
                .withUri("/v3/{project_id}/instances/{instance_id}/show-risk-info")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowRiskInfoRequest::getInstanceId, ShowRiskInfoRequest::setInstanceId));

        // response

        builder.<String>withResponseField("X-request-id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(ShowRiskInfoResponse::getXRequestId, ShowRiskInfoResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<ShowSecondLevelMonitoringRequest, ShowSecondLevelMonitoringResponse> showSecondLevelMonitoring =
        genForShowSecondLevelMonitoring();

    private static HttpRequestDef<ShowSecondLevelMonitoringRequest, ShowSecondLevelMonitoringResponse> genForShowSecondLevelMonitoring() {
        // basic
        HttpRequestDef.Builder<ShowSecondLevelMonitoringRequest, ShowSecondLevelMonitoringResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ShowSecondLevelMonitoringRequest.class,
                    ShowSecondLevelMonitoringResponse.class)
                .withName("ShowSecondLevelMonitoring")
                .withUri("/v3/{project_id}/instances/{instance_id}/second-level-monitor")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowSecondLevelMonitoringRequest::getInstanceId,
                ShowSecondLevelMonitoringRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowSecondLevelMonitoringRequest::getXLanguage,
                ShowSecondLevelMonitoringRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowStorageUsedSpaceRequest, ShowStorageUsedSpaceResponse> showStorageUsedSpace =
        genForShowStorageUsedSpace();

    private static HttpRequestDef<ShowStorageUsedSpaceRequest, ShowStorageUsedSpaceResponse> genForShowStorageUsedSpace() {
        // basic
        HttpRequestDef.Builder<ShowStorageUsedSpaceRequest, ShowStorageUsedSpaceResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ShowStorageUsedSpaceRequest.class, ShowStorageUsedSpaceResponse.class)
            .withName("ShowStorageUsedSpace")
            .withUri("/v3/{project_id}/instances/{instance_id}/storage-used-space")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowStorageUsedSpaceRequest::getInstanceId,
                ShowStorageUsedSpaceRequest::setInstanceId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowTaskDetailRequest, ShowTaskDetailResponse> showTaskDetail =
        genForShowTaskDetail();

    private static HttpRequestDef<ShowTaskDetailRequest, ShowTaskDetailResponse> genForShowTaskDetail() {
        // basic
        HttpRequestDef.Builder<ShowTaskDetailRequest, ShowTaskDetailResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, ShowTaskDetailRequest.class, ShowTaskDetailResponse.class)
                .withName("ShowTaskDetail")
                .withUri("/v3/{project_id}/instances/{instance_id}/task-center-detail")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowTaskDetailRequest::getInstanceId, ShowTaskDetailRequest::setInstanceId));
        builder.<TaskDetailRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(TaskDetailRequest.class),
            f -> f.withMarshaller(ShowTaskDetailRequest::getBody, ShowTaskDetailRequest::setBody));

        // response

        builder.<String>withResponseField("X-request-id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(ShowTaskDetailResponse::getXRequestId, ShowTaskDetailResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<ShowTdeStatusRequest, ShowTdeStatusResponse> showTdeStatus =
        genForShowTdeStatus();

    private static HttpRequestDef<ShowTdeStatusRequest, ShowTdeStatusResponse> genForShowTdeStatus() {
        // basic
        HttpRequestDef.Builder<ShowTdeStatusRequest, ShowTdeStatusResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowTdeStatusRequest.class, ShowTdeStatusResponse.class)
                .withName("ShowTdeStatus")
                .withUri("/v3/{project_id}/instances/{instance_id}/tde-status")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowTdeStatusRequest::getInstanceId, ShowTdeStatusRequest::setInstanceId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowTopObjectsRequest, ShowTopObjectsResponse> showTopObjects =
        genForShowTopObjects();

    private static HttpRequestDef<ShowTopObjectsRequest, ShowTopObjectsResponse> genForShowTopObjects() {
        // basic
        HttpRequestDef.Builder<ShowTopObjectsRequest, ShowTopObjectsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowTopObjectsRequest.class, ShowTopObjectsResponse.class)
                .withName("ShowTopObjects")
                .withUri("/v3/{project_id}/instances/{instance_id}/ops/top/objects")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowTopObjectsRequest::getInstanceId, ShowTopObjectsRequest::setInstanceId));
        builder.<Integer>withRequestField("top",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ShowTopObjectsRequest::getTop, ShowTopObjectsRequest::setTop));
        builder.<String>withRequestField("database_name",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowTopObjectsRequest::getDatabaseName, ShowTopObjectsRequest::setDatabaseName));
        builder.<String>withRequestField("order",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowTopObjectsRequest::getOrder, ShowTopObjectsRequest::setOrder));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ShowTopObjectsRequest::getOffset, ShowTopObjectsRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ShowTopObjectsRequest::getLimit, ShowTopObjectsRequest::setLimit));
        builder.<ShowTopObjectsRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ShowTopObjectsRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ShowTopObjectsRequest::getXLanguage, ShowTopObjectsRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowTransferPolicyRequest, ShowTransferPolicyResponse> showTransferPolicy =
        genForShowTransferPolicy();

    private static HttpRequestDef<ShowTransferPolicyRequest, ShowTransferPolicyResponse> genForShowTransferPolicy() {
        // basic
        HttpRequestDef.Builder<ShowTransferPolicyRequest, ShowTransferPolicyResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowTransferPolicyRequest.class, ShowTransferPolicyResponse.class)
                .withName("ShowTransferPolicy")
                .withUri("/v3/{project_id}/instances/{instance_id}/transfer/policy")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowTransferPolicyRequest::getInstanceId, ShowTransferPolicyRequest::setInstanceId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowUpgradeDbMajorVersionStatusRequest, ShowUpgradeDbMajorVersionStatusResponse> showUpgradeDbMajorVersionStatus =
        genForShowUpgradeDbMajorVersionStatus();

    private static HttpRequestDef<ShowUpgradeDbMajorVersionStatusRequest, ShowUpgradeDbMajorVersionStatusResponse> genForShowUpgradeDbMajorVersionStatus() {
        // basic
        HttpRequestDef.Builder<ShowUpgradeDbMajorVersionStatusRequest, ShowUpgradeDbMajorVersionStatusResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ShowUpgradeDbMajorVersionStatusRequest.class,
                    ShowUpgradeDbMajorVersionStatusResponse.class)
                .withName("ShowUpgradeDbMajorVersionStatus")
                .withUri("/v3/{project_id}/instances/{instance_id}/major-version/status")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowUpgradeDbMajorVersionStatusRequest::getInstanceId,
                ShowUpgradeDbMajorVersionStatusRequest::setInstanceId));
        builder.<String>withRequestField("action",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowUpgradeDbMajorVersionStatusRequest::getAction,
                ShowUpgradeDbMajorVersionStatusRequest::setAction));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowUpgradeDbMajorVersionStatusRequest::getXLanguage,
                ShowUpgradeDbMajorVersionStatusRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowVectorStorageConfigRequest, ShowVectorStorageConfigResponse> showVectorStorageConfig =
        genForShowVectorStorageConfig();

    private static HttpRequestDef<ShowVectorStorageConfigRequest, ShowVectorStorageConfigResponse> genForShowVectorStorageConfig() {
        // basic
        HttpRequestDef.Builder<ShowVectorStorageConfigRequest, ShowVectorStorageConfigResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ShowVectorStorageConfigRequest.class, ShowVectorStorageConfigResponse.class)
            .withName("ShowVectorStorageConfig")
            .withUri("/v3/{project_id}/instances/{instance_id}/vector-storage")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowVectorStorageConfigRequest::getInstanceId,
                ShowVectorStorageConfigRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowVectorStorageConfigRequest::getXLanguage,
                ShowVectorStorageConfigRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<StartFailoverRequest, StartFailoverResponse> startFailover =
        genForStartFailover();

    private static HttpRequestDef<StartFailoverRequest, StartFailoverResponse> genForStartFailover() {
        // basic
        HttpRequestDef.Builder<StartFailoverRequest, StartFailoverResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, StartFailoverRequest.class, StartFailoverResponse.class)
                .withName("StartFailover")
                .withUri("/v3/{project_id}/instances/{instance_id}/failover")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(StartFailoverRequest::getInstanceId, StartFailoverRequest::setInstanceId));
        builder.<StartFailoverRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(StartFailoverRequest.XLanguageEnum.class),
            f -> f.withMarshaller(StartFailoverRequest::getXLanguage, StartFailoverRequest::setXLanguage));
        builder.<FailoverRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(FailoverRequest.class),
            f -> f.withMarshaller(StartFailoverRequest::getBody, StartFailoverRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<StartInstanceEnlargeVolumeActionRequest, StartInstanceEnlargeVolumeActionResponse> startInstanceEnlargeVolumeAction =
        genForStartInstanceEnlargeVolumeAction();

    private static HttpRequestDef<StartInstanceEnlargeVolumeActionRequest, StartInstanceEnlargeVolumeActionResponse> genForStartInstanceEnlargeVolumeAction() {
        // basic
        HttpRequestDef.Builder<StartInstanceEnlargeVolumeActionRequest, StartInstanceEnlargeVolumeActionResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST,
                    StartInstanceEnlargeVolumeActionRequest.class,
                    StartInstanceEnlargeVolumeActionResponse.class)
                .withName("StartInstanceEnlargeVolumeAction")
                .withUri("/v3/{project_id}/instances/{instance_id}/action")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(StartInstanceEnlargeVolumeActionRequest::getInstanceId,
                StartInstanceEnlargeVolumeActionRequest::setInstanceId));
        builder.<StartInstanceEnlargeVolumeActionRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(StartInstanceEnlargeVolumeActionRequest.XLanguageEnum.class),
            f -> f.withMarshaller(StartInstanceEnlargeVolumeActionRequest::getXLanguage,
                StartInstanceEnlargeVolumeActionRequest::setXLanguage));
        builder.<EnlargeVolumeRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(EnlargeVolumeRequestBody.class),
            f -> f.withMarshaller(StartInstanceEnlargeVolumeActionRequest::getBody,
                StartInstanceEnlargeVolumeActionRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<StartInstanceReduceVolumeActionRequest, StartInstanceReduceVolumeActionResponse> startInstanceReduceVolumeAction =
        genForStartInstanceReduceVolumeAction();

    private static HttpRequestDef<StartInstanceReduceVolumeActionRequest, StartInstanceReduceVolumeActionResponse> genForStartInstanceReduceVolumeAction() {
        // basic
        HttpRequestDef.Builder<StartInstanceReduceVolumeActionRequest, StartInstanceReduceVolumeActionResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST,
                    StartInstanceReduceVolumeActionRequest.class,
                    StartInstanceReduceVolumeActionResponse.class)
                .withName("StartInstanceReduceVolumeAction")
                .withUri("/v3/{project_id}/instances/{instance_id}/action")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(StartInstanceReduceVolumeActionRequest::getInstanceId,
                StartInstanceReduceVolumeActionRequest::setInstanceId));
        builder.<StartInstanceReduceVolumeActionRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(StartInstanceReduceVolumeActionRequest.XLanguageEnum.class),
            f -> f.withMarshaller(StartInstanceReduceVolumeActionRequest::getXLanguage,
                StartInstanceReduceVolumeActionRequest::setXLanguage));
        builder.<ReduceVolumeRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ReduceVolumeRequestBody.class),
            f -> f.withMarshaller(StartInstanceReduceVolumeActionRequest::getBody,
                StartInstanceReduceVolumeActionRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<StartInstanceRestartActionRequest, StartInstanceRestartActionResponse> startInstanceRestartAction =
        genForStartInstanceRestartAction();

    private static HttpRequestDef<StartInstanceRestartActionRequest, StartInstanceRestartActionResponse> genForStartInstanceRestartAction() {
        // basic
        HttpRequestDef.Builder<StartInstanceRestartActionRequest, StartInstanceRestartActionResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST,
                    StartInstanceRestartActionRequest.class,
                    StartInstanceRestartActionResponse.class)
                .withName("StartInstanceRestartAction")
                .withUri("/v3/{project_id}/instances/{instance_id}/action")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(StartInstanceRestartActionRequest::getInstanceId,
                StartInstanceRestartActionRequest::setInstanceId));
        builder.<StartInstanceRestartActionRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(StartInstanceRestartActionRequest.XLanguageEnum.class),
            f -> f.withMarshaller(StartInstanceRestartActionRequest::getXLanguage,
                StartInstanceRestartActionRequest::setXLanguage));
        builder.<InstanceRestartRequsetBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(InstanceRestartRequsetBody.class),
            f -> f.withMarshaller(StartInstanceRestartActionRequest::getBody,
                StartInstanceRestartActionRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<StartInstanceSingleToHaActionRequest, StartInstanceSingleToHaActionResponse> startInstanceSingleToHaAction =
        genForStartInstanceSingleToHaAction();

    private static HttpRequestDef<StartInstanceSingleToHaActionRequest, StartInstanceSingleToHaActionResponse> genForStartInstanceSingleToHaAction() {
        // basic
        HttpRequestDef.Builder<StartInstanceSingleToHaActionRequest, StartInstanceSingleToHaActionResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST,
                    StartInstanceSingleToHaActionRequest.class,
                    StartInstanceSingleToHaActionResponse.class)
                .withName("StartInstanceSingleToHaAction")
                .withUri("/v3/{project_id}/instances/{instance_id}/action")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(StartInstanceSingleToHaActionRequest::getInstanceId,
                StartInstanceSingleToHaActionRequest::setInstanceId));
        builder.<StartInstanceSingleToHaActionRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(StartInstanceSingleToHaActionRequest.XLanguageEnum.class),
            f -> f.withMarshaller(StartInstanceSingleToHaActionRequest::getXLanguage,
                StartInstanceSingleToHaActionRequest::setXLanguage));
        builder.<Single2Ha>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Single2Ha.class),
            f -> f.withMarshaller(StartInstanceSingleToHaActionRequest::getBody,
                StartInstanceSingleToHaActionRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<StartRecyclePolicyRequest, StartRecyclePolicyResponse> startRecyclePolicy =
        genForStartRecyclePolicy();

    private static HttpRequestDef<StartRecyclePolicyRequest, StartRecyclePolicyResponse> genForStartRecyclePolicy() {
        // basic
        HttpRequestDef.Builder<StartRecyclePolicyRequest, StartRecyclePolicyResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, StartRecyclePolicyRequest.class, StartRecyclePolicyResponse.class)
                .withName("StartRecyclePolicy")
                .withUri("/v3/{project_id}/instances/recycle-policy")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(StartRecyclePolicyRequest::getXLanguage, StartRecyclePolicyRequest::setXLanguage));
        builder.<RecyclePolicyRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(RecyclePolicyRequestBody.class),
            f -> f.withMarshaller(StartRecyclePolicyRequest::getBody, StartRecyclePolicyRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<StartResizeFlavorActionRequest, StartResizeFlavorActionResponse> startResizeFlavorAction =
        genForStartResizeFlavorAction();

    private static HttpRequestDef<StartResizeFlavorActionRequest, StartResizeFlavorActionResponse> genForStartResizeFlavorAction() {
        // basic
        HttpRequestDef.Builder<StartResizeFlavorActionRequest, StartResizeFlavorActionResponse> builder = HttpRequestDef
            .builder(HttpMethod.POST, StartResizeFlavorActionRequest.class, StartResizeFlavorActionResponse.class)
            .withName("StartResizeFlavorAction")
            .withUri("/v3/{project_id}/instances/{instance_id}/action")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(StartResizeFlavorActionRequest::getInstanceId,
                StartResizeFlavorActionRequest::setInstanceId));
        builder.<StartResizeFlavorActionRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(StartResizeFlavorActionRequest.XLanguageEnum.class),
            f -> f.withMarshaller(StartResizeFlavorActionRequest::getXLanguage,
                StartResizeFlavorActionRequest::setXLanguage));
        builder.<ResizeFlavorRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ResizeFlavorRequest.class),
            f -> f.withMarshaller(StartResizeFlavorActionRequest::getBody, StartResizeFlavorActionRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<StartupInstanceRequest, StartupInstanceResponse> startupInstance =
        genForStartupInstance();

    private static HttpRequestDef<StartupInstanceRequest, StartupInstanceResponse> genForStartupInstance() {
        // basic
        HttpRequestDef.Builder<StartupInstanceRequest, StartupInstanceResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, StartupInstanceRequest.class, StartupInstanceResponse.class)
                .withName("StartupInstance")
                .withUri("/v3/{project_id}/instances/{instance_id}/action/startup")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(StartupInstanceRequest::getInstanceId, StartupInstanceRequest::setInstanceId));
        builder.<StartupInstanceRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(StartupInstanceRequest.XLanguageEnum.class),
            f -> f.withMarshaller(StartupInstanceRequest::getXLanguage, StartupInstanceRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<StopBackupRequest, StopBackupResponse> stopBackup = genForStopBackup();

    private static HttpRequestDef<StopBackupRequest, StopBackupResponse> genForStopBackup() {
        // basic
        HttpRequestDef.Builder<StopBackupRequest, StopBackupResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, StopBackupRequest.class, StopBackupResponse.class)
                .withName("StopBackup")
                .withUri("/v3/{project_id}/instances/{instance_id}/backups/stop")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(StopBackupRequest::getInstanceId, StopBackupRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(StopBackupRequest::getXLanguage, StopBackupRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<StopInstanceRequest, StopInstanceResponse> stopInstance = genForStopInstance();

    private static HttpRequestDef<StopInstanceRequest, StopInstanceResponse> genForStopInstance() {
        // basic
        HttpRequestDef.Builder<StopInstanceRequest, StopInstanceResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, StopInstanceRequest.class, StopInstanceResponse.class)
                .withName("StopInstance")
                .withUri("/v3/{project_id}/instances/{instance_id}/action/shutdown")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(StopInstanceRequest::getInstanceId, StopInstanceRequest::setInstanceId));
        builder.<StopInstanceRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(StopInstanceRequest.XLanguageEnum.class),
            f -> f.withMarshaller(StopInstanceRequest::getXLanguage, StopInstanceRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<SwitchSqlLimitRequest, SwitchSqlLimitResponse> switchSqlLimit =
        genForSwitchSqlLimit();

    private static HttpRequestDef<SwitchSqlLimitRequest, SwitchSqlLimitResponse> genForSwitchSqlLimit() {
        // basic
        HttpRequestDef.Builder<SwitchSqlLimitRequest, SwitchSqlLimitResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, SwitchSqlLimitRequest.class, SwitchSqlLimitResponse.class)
                .withName("SwitchSqlLimit")
                .withUri("/v3/{project_id}/instances/{instance_id}/sql-limit/switch")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SwitchSqlLimitRequest::getInstanceId, SwitchSqlLimitRequest::setInstanceId));
        builder.<SwitchSqlLimitControlReqV3>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(SwitchSqlLimitControlReqV3.class),
            f -> f.withMarshaller(SwitchSqlLimitRequest::getBody, SwitchSqlLimitRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<SwitchSslRequest, SwitchSslResponse> switchSsl = genForSwitchSsl();

    private static HttpRequestDef<SwitchSslRequest, SwitchSslResponse> genForSwitchSsl() {
        // basic
        HttpRequestDef.Builder<SwitchSslRequest, SwitchSslResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, SwitchSslRequest.class, SwitchSslResponse.class)
                .withName("SwitchSsl")
                .withUri("/v3/{project_id}/instances/{instance_id}/ssl")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SwitchSslRequest::getInstanceId, SwitchSslRequest::setInstanceId));
        builder.<SwitchSslRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(SwitchSslRequest.XLanguageEnum.class),
            f -> f.withMarshaller(SwitchSslRequest::getXLanguage, SwitchSslRequest::setXLanguage));
        builder.<SslOptionRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(SslOptionRequest.class),
            f -> f.withMarshaller(SwitchSslRequest::getBody, SwitchSslRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<TransferBackupRequest, TransferBackupResponse> transferBackup =
        genForTransferBackup();

    private static HttpRequestDef<TransferBackupRequest, TransferBackupResponse> genForTransferBackup() {
        // basic
        HttpRequestDef.Builder<TransferBackupRequest, TransferBackupResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, TransferBackupRequest.class, TransferBackupResponse.class)
                .withName("TransferBackup")
                .withUri("/v3/{project_id}/instances/{instance_id}/backups/transfer")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(TransferBackupRequest::getInstanceId, TransferBackupRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(TransferBackupRequest::getXLanguage, TransferBackupRequest::setXLanguage));
        builder.<TransferBackupRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(TransferBackupRequestBody.class),
            f -> f.withMarshaller(TransferBackupRequest::getBody, TransferBackupRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UnlockNodeReadonlyStatusRequest, UnlockNodeReadonlyStatusResponse> unlockNodeReadonlyStatus =
        genForUnlockNodeReadonlyStatus();

    private static HttpRequestDef<UnlockNodeReadonlyStatusRequest, UnlockNodeReadonlyStatusResponse> genForUnlockNodeReadonlyStatus() {
        // basic
        HttpRequestDef.Builder<UnlockNodeReadonlyStatusRequest, UnlockNodeReadonlyStatusResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.PUT, UnlockNodeReadonlyStatusRequest.class, UnlockNodeReadonlyStatusResponse.class)
                .withName("UnlockNodeReadonlyStatus")
                .withUri("/v3/{project_id}/instances/{instance_id}/unlock-node-readonly-status")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UnlockNodeReadonlyStatusRequest::getInstanceId,
                UnlockNodeReadonlyStatusRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UnlockNodeReadonlyStatusRequest::getXLanguage,
                UnlockNodeReadonlyStatusRequest::setXLanguage));
        builder.<UnlockNodeReadonlyStatusRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UnlockNodeReadonlyStatusRequestBody.class),
            f -> f.withMarshaller(UnlockNodeReadonlyStatusRequest::getBody, UnlockNodeReadonlyStatusRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdateBackupUsageAlarmConfigRequest, UpdateBackupUsageAlarmConfigResponse> updateBackupUsageAlarmConfig =
        genForUpdateBackupUsageAlarmConfig();

    private static HttpRequestDef<UpdateBackupUsageAlarmConfigRequest, UpdateBackupUsageAlarmConfigResponse> genForUpdateBackupUsageAlarmConfig() {
        // basic
        HttpRequestDef.Builder<UpdateBackupUsageAlarmConfigRequest, UpdateBackupUsageAlarmConfigResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.PUT,
                    UpdateBackupUsageAlarmConfigRequest.class,
                    UpdateBackupUsageAlarmConfigResponse.class)
                .withName("UpdateBackupUsageAlarmConfig")
                .withUri("/v3/{project_id}/backups/usage-alarm-config")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateBackupUsageAlarmConfigRequest::getXLanguage,
                UpdateBackupUsageAlarmConfigRequest::setXLanguage));
        builder.<UpdateBackupUsageAlarmConfigRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpdateBackupUsageAlarmConfigRequestBody.class),
            f -> f.withMarshaller(UpdateBackupUsageAlarmConfigRequest::getBody,
                UpdateBackupUsageAlarmConfigRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdateConfigurationRequest, UpdateConfigurationResponse> updateConfiguration =
        genForUpdateConfiguration();

    private static HttpRequestDef<UpdateConfigurationRequest, UpdateConfigurationResponse> genForUpdateConfiguration() {
        // basic
        HttpRequestDef.Builder<UpdateConfigurationRequest, UpdateConfigurationResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, UpdateConfigurationRequest.class, UpdateConfigurationResponse.class)
                .withName("UpdateConfiguration")
                .withUri("/v3/{project_id}/configurations/{config_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("config_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateConfigurationRequest::getConfigId, UpdateConfigurationRequest::setConfigId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateConfigurationRequest::getXLanguage, UpdateConfigurationRequest::setXLanguage));
        builder.<ConfigurationForUpdate>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ConfigurationForUpdate.class),
            f -> f.withMarshaller(UpdateConfigurationRequest::getBody, UpdateConfigurationRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdateDataIpRequest, UpdateDataIpResponse> updateDataIp = genForUpdateDataIp();

    private static HttpRequestDef<UpdateDataIpRequest, UpdateDataIpResponse> genForUpdateDataIp() {
        // basic
        HttpRequestDef.Builder<UpdateDataIpRequest, UpdateDataIpResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, UpdateDataIpRequest.class, UpdateDataIpResponse.class)
                .withName("UpdateDataIp")
                .withUri("/v3/{project_id}/instances/{instance_id}/ip")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateDataIpRequest::getInstanceId, UpdateDataIpRequest::setInstanceId));
        builder.<UpdateDataIpRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(UpdateDataIpRequest.XLanguageEnum.class),
            f -> f.withMarshaller(UpdateDataIpRequest::getXLanguage, UpdateDataIpRequest::setXLanguage));
        builder.<DataIpRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(DataIpRequest.class),
            f -> f.withMarshaller(UpdateDataIpRequest::getBody, UpdateDataIpRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdateDnsNameRequest, UpdateDnsNameResponse> updateDnsName =
        genForUpdateDnsName();

    private static HttpRequestDef<UpdateDnsNameRequest, UpdateDnsNameResponse> genForUpdateDnsName() {
        // basic
        HttpRequestDef.Builder<UpdateDnsNameRequest, UpdateDnsNameResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, UpdateDnsNameRequest.class, UpdateDnsNameResponse.class)
                .withName("UpdateDnsName")
                .withUri("/v3/{project_id}/instances/{instance_id}/modify-dns")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateDnsNameRequest::getInstanceId, UpdateDnsNameRequest::setInstanceId));
        builder.<UpdateDnsNameRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(UpdateDnsNameRequest.XLanguageEnum.class),
            f -> f.withMarshaller(UpdateDnsNameRequest::getXLanguage, UpdateDnsNameRequest::setXLanguage));
        builder.<ModifyDnsNameRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ModifyDnsNameRequestBody.class),
            f -> f.withMarshaller(UpdateDnsNameRequest::getBody, UpdateDnsNameRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdateIncreBackupPolicy1Request, UpdateIncreBackupPolicy1Response> updateIncreBackupPolicy1 =
        genForUpdateIncreBackupPolicy1();

    private static HttpRequestDef<UpdateIncreBackupPolicy1Request, UpdateIncreBackupPolicy1Response> genForUpdateIncreBackupPolicy1() {
        // basic
        HttpRequestDef.Builder<UpdateIncreBackupPolicy1Request, UpdateIncreBackupPolicy1Response> builder =
            HttpRequestDef
                .builder(HttpMethod.PUT, UpdateIncreBackupPolicy1Request.class, UpdateIncreBackupPolicy1Response.class)
                .withName("UpdateIncreBackupPolicy1")
                .withUri("/v3/{project_id}/instances/{instance_id}/incre-backup/policy")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateIncreBackupPolicy1Request::getInstanceId,
                UpdateIncreBackupPolicy1Request::setInstanceId));
        builder.<UpdateIncreBackupPolicy1RequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpdateIncreBackupPolicy1RequestBody.class),
            f -> f.withMarshaller(UpdateIncreBackupPolicy1Request::getBody, UpdateIncreBackupPolicy1Request::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdateInstanceAliasRequest, UpdateInstanceAliasResponse> updateInstanceAlias =
        genForUpdateInstanceAlias();

    private static HttpRequestDef<UpdateInstanceAliasRequest, UpdateInstanceAliasResponse> genForUpdateInstanceAlias() {
        // basic
        HttpRequestDef.Builder<UpdateInstanceAliasRequest, UpdateInstanceAliasResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, UpdateInstanceAliasRequest.class, UpdateInstanceAliasResponse.class)
                .withName("UpdateInstanceAlias")
                .withUri("/v3/{project_id}/instances/{instance_id}/alias")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateInstanceAliasRequest::getInstanceId,
                UpdateInstanceAliasRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateInstanceAliasRequest::getXLanguage, UpdateInstanceAliasRequest::setXLanguage));
        builder.<UpdateRdsInstanceAliasRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpdateRdsInstanceAliasRequest.class),
            f -> f.withMarshaller(UpdateInstanceAliasRequest::getBody, UpdateInstanceAliasRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdateInstanceBackupMethodRequest, UpdateInstanceBackupMethodResponse> updateInstanceBackupMethod =
        genForUpdateInstanceBackupMethod();

    private static HttpRequestDef<UpdateInstanceBackupMethodRequest, UpdateInstanceBackupMethodResponse> genForUpdateInstanceBackupMethod() {
        // basic
        HttpRequestDef.Builder<UpdateInstanceBackupMethodRequest, UpdateInstanceBackupMethodResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.PUT,
                    UpdateInstanceBackupMethodRequest.class,
                    UpdateInstanceBackupMethodResponse.class)
                .withName("UpdateInstanceBackupMethod")
                .withUri("/v3/{project_id}/instances/{instance_id}/backups/method")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateInstanceBackupMethodRequest::getInstanceId,
                UpdateInstanceBackupMethodRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateInstanceBackupMethodRequest::getXLanguage,
                UpdateInstanceBackupMethodRequest::setXLanguage));
        builder.<UpdateInstanceBackupMethodRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(UpdateInstanceBackupMethodRequestBody.class),
            f -> f.withMarshaller(UpdateInstanceBackupMethodRequest::getBody,
                UpdateInstanceBackupMethodRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdateInstanceConfigurationRequest, UpdateInstanceConfigurationResponse> updateInstanceConfiguration =
        genForUpdateInstanceConfiguration();

    private static HttpRequestDef<UpdateInstanceConfigurationRequest, UpdateInstanceConfigurationResponse> genForUpdateInstanceConfiguration() {
        // basic
        HttpRequestDef.Builder<UpdateInstanceConfigurationRequest, UpdateInstanceConfigurationResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.PUT,
                    UpdateInstanceConfigurationRequest.class,
                    UpdateInstanceConfigurationResponse.class)
                .withName("UpdateInstanceConfiguration")
                .withUri("/v3/{project_id}/instances/{instance_id}/configurations")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateInstanceConfigurationRequest::getInstanceId,
                UpdateInstanceConfigurationRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateInstanceConfigurationRequest::getXLanguage,
                UpdateInstanceConfigurationRequest::setXLanguage));
        builder.<UpdateInstanceConfigurationRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpdateInstanceConfigurationRequestBody.class),
            f -> f.withMarshaller(UpdateInstanceConfigurationRequest::getBody,
                UpdateInstanceConfigurationRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdateInstanceConfigurationAsyncRequest, UpdateInstanceConfigurationAsyncResponse> updateInstanceConfigurationAsync =
        genForUpdateInstanceConfigurationAsync();

    private static HttpRequestDef<UpdateInstanceConfigurationAsyncRequest, UpdateInstanceConfigurationAsyncResponse> genForUpdateInstanceConfigurationAsync() {
        // basic
        HttpRequestDef.Builder<UpdateInstanceConfigurationAsyncRequest, UpdateInstanceConfigurationAsyncResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.PUT,
                    UpdateInstanceConfigurationAsyncRequest.class,
                    UpdateInstanceConfigurationAsyncResponse.class)
                .withName("UpdateInstanceConfigurationAsync")
                .withUri("/v3.1/{project_id}/instances/{instance_id}/configurations")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateInstanceConfigurationAsyncRequest::getInstanceId,
                UpdateInstanceConfigurationAsyncRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateInstanceConfigurationAsyncRequest::getXLanguage,
                UpdateInstanceConfigurationAsyncRequest::setXLanguage));
        builder.<UpdateInstanceConfigurationRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpdateInstanceConfigurationRequestBody.class),
            f -> f.withMarshaller(UpdateInstanceConfigurationAsyncRequest::getBody,
                UpdateInstanceConfigurationAsyncRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdateInstanceNameRequest, UpdateInstanceNameResponse> updateInstanceName =
        genForUpdateInstanceName();

    private static HttpRequestDef<UpdateInstanceNameRequest, UpdateInstanceNameResponse> genForUpdateInstanceName() {
        // basic
        HttpRequestDef.Builder<UpdateInstanceNameRequest, UpdateInstanceNameResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, UpdateInstanceNameRequest.class, UpdateInstanceNameResponse.class)
                .withName("UpdateInstanceName")
                .withUri("/v3/{project_id}/instances/{instance_id}/name")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateInstanceNameRequest::getInstanceId, UpdateInstanceNameRequest::setInstanceId));
        builder.<UpdateInstanceNameRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(UpdateInstanceNameRequest.XLanguageEnum.class),
            f -> f.withMarshaller(UpdateInstanceNameRequest::getXLanguage, UpdateInstanceNameRequest::setXLanguage));
        builder.<ModifiyInstanceNameRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ModifiyInstanceNameRequest.class),
            f -> f.withMarshaller(UpdateInstanceNameRequest::getBody, UpdateInstanceNameRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdatePortRequest, UpdatePortResponse> updatePort = genForUpdatePort();

    private static HttpRequestDef<UpdatePortRequest, UpdatePortResponse> genForUpdatePort() {
        // basic
        HttpRequestDef.Builder<UpdatePortRequest, UpdatePortResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, UpdatePortRequest.class, UpdatePortResponse.class)
                .withName("UpdatePort")
                .withUri("/v3/{project_id}/instances/{instance_id}/port")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdatePortRequest::getInstanceId, UpdatePortRequest::setInstanceId));
        builder.<UpdatePortRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(UpdatePortRequest.XLanguageEnum.class),
            f -> f.withMarshaller(UpdatePortRequest::getXLanguage, UpdatePortRequest::setXLanguage));
        builder.<UpdateDbPortRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpdateDbPortRequest.class),
            f -> f.withMarshaller(UpdatePortRequest::getBody, UpdatePortRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdateSparseBackupPolicyRequest, UpdateSparseBackupPolicyResponse> updateSparseBackupPolicy =
        genForUpdateSparseBackupPolicy();

    private static HttpRequestDef<UpdateSparseBackupPolicyRequest, UpdateSparseBackupPolicyResponse> genForUpdateSparseBackupPolicy() {
        // basic
        HttpRequestDef.Builder<UpdateSparseBackupPolicyRequest, UpdateSparseBackupPolicyResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST, UpdateSparseBackupPolicyRequest.class, UpdateSparseBackupPolicyResponse.class)
                .withName("UpdateSparseBackupPolicy")
                .withUri("/v3/{project_id}/instances/{instance_id}/backups/sparse-policy")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateSparseBackupPolicyRequest::getInstanceId,
                UpdateSparseBackupPolicyRequest::setInstanceId));
        builder.<UpdateSparseBackupPolicyReq>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpdateSparseBackupPolicyReq.class),
            f -> f.withMarshaller(UpdateSparseBackupPolicyRequest::getBody, UpdateSparseBackupPolicyRequest::setBody));

        // response
        builder.<Object>withResponseField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            Object.class,
            f -> f.withMarshaller(UpdateSparseBackupPolicyResponse::getBody,
                UpdateSparseBackupPolicyResponse::setBody));

        builder.<String>withResponseField("X-request-id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(UpdateSparseBackupPolicyResponse::getXRequestId,
                UpdateSparseBackupPolicyResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<UpdateSqlLimitRequest, UpdateSqlLimitResponse> updateSqlLimit =
        genForUpdateSqlLimit();

    private static HttpRequestDef<UpdateSqlLimitRequest, UpdateSqlLimitResponse> genForUpdateSqlLimit() {
        // basic
        HttpRequestDef.Builder<UpdateSqlLimitRequest, UpdateSqlLimitResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, UpdateSqlLimitRequest.class, UpdateSqlLimitResponse.class)
                .withName("UpdateSqlLimit")
                .withUri("/v3/{project_id}/instances/{instance_id}/sql-limit/update")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateSqlLimitRequest::getInstanceId, UpdateSqlLimitRequest::setInstanceId));
        builder.<UpdateSqlLimitRuleReqV3>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpdateSqlLimitRuleReqV3.class),
            f -> f.withMarshaller(UpdateSqlLimitRequest::getBody, UpdateSqlLimitRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdateTdeStatusRequest, UpdateTdeStatusResponse> updateTdeStatus =
        genForUpdateTdeStatus();

    private static HttpRequestDef<UpdateTdeStatusRequest, UpdateTdeStatusResponse> genForUpdateTdeStatus() {
        // basic
        HttpRequestDef.Builder<UpdateTdeStatusRequest, UpdateTdeStatusResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, UpdateTdeStatusRequest.class, UpdateTdeStatusResponse.class)
                .withName("UpdateTdeStatus")
                .withUri("/v3/{project_id}/instances/{instance_id}/tde")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateTdeStatusRequest::getInstanceId, UpdateTdeStatusRequest::setInstanceId));
        builder.<UpdateTdeStatusRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(UpdateTdeStatusRequestBody.class),
            f -> f.withMarshaller(UpdateTdeStatusRequest::getBody, UpdateTdeStatusRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdateTimeZoneRequest, UpdateTimeZoneResponse> updateTimeZone =
        genForUpdateTimeZone();

    private static HttpRequestDef<UpdateTimeZoneRequest, UpdateTimeZoneResponse> genForUpdateTimeZone() {
        // basic
        HttpRequestDef.Builder<UpdateTimeZoneRequest, UpdateTimeZoneResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, UpdateTimeZoneRequest.class, UpdateTimeZoneResponse.class)
                .withName("UpdateTimeZone")
                .withUri("/v3/{project_id}/instances/{instance_id}/timezone/modify")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateTimeZoneRequest::getInstanceId, UpdateTimeZoneRequest::setInstanceId));
        builder.<UpdateTimeZoneRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(UpdateTimeZoneRequest.XLanguageEnum.class),
            f -> f.withMarshaller(UpdateTimeZoneRequest::getXLanguage, UpdateTimeZoneRequest::setXLanguage));
        builder.<UpdateTimeZoneRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpdateTimeZoneRequestBody.class),
            f -> f.withMarshaller(UpdateTimeZoneRequest::getBody, UpdateTimeZoneRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdateToPeriodRequest, UpdateToPeriodResponse> updateToPeriod =
        genForUpdateToPeriod();

    private static HttpRequestDef<UpdateToPeriodRequest, UpdateToPeriodResponse> genForUpdateToPeriod() {
        // basic
        HttpRequestDef.Builder<UpdateToPeriodRequest, UpdateToPeriodResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, UpdateToPeriodRequest.class, UpdateToPeriodResponse.class)
                .withName("UpdateToPeriod")
                .withUri("/v3/{project_id}/instances/{instance_id}/to-period")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateToPeriodRequest::getInstanceId, UpdateToPeriodRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateToPeriodRequest::getXLanguage, UpdateToPeriodRequest::setXLanguage));
        builder.<ToPeriodReq>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ToPeriodReq.class),
            f -> f.withMarshaller(UpdateToPeriodRequest::getBody, UpdateToPeriodRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdateVectorStorageConfigRequest, UpdateVectorStorageConfigResponse> updateVectorStorageConfig =
        genForUpdateVectorStorageConfig();

    private static HttpRequestDef<UpdateVectorStorageConfigRequest, UpdateVectorStorageConfigResponse> genForUpdateVectorStorageConfig() {
        // basic
        HttpRequestDef.Builder<UpdateVectorStorageConfigRequest, UpdateVectorStorageConfigResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.PUT,
                    UpdateVectorStorageConfigRequest.class,
                    UpdateVectorStorageConfigResponse.class)
                .withName("UpdateVectorStorageConfig")
                .withUri("/v3/{project_id}/instances/{instance_id}/vector-storage")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateVectorStorageConfigRequest::getInstanceId,
                UpdateVectorStorageConfigRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateVectorStorageConfigRequest::getXLanguage,
                UpdateVectorStorageConfigRequest::setXLanguage));
        builder.<UpdateVectorStorageConfigReq>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpdateVectorStorageConfigReq.class),
            f -> f.withMarshaller(UpdateVectorStorageConfigRequest::getBody,
                UpdateVectorStorageConfigRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpgradeDbMajorVersionRequest, UpgradeDbMajorVersionResponse> upgradeDbMajorVersion =
        genForUpgradeDbMajorVersion();

    private static HttpRequestDef<UpgradeDbMajorVersionRequest, UpgradeDbMajorVersionResponse> genForUpgradeDbMajorVersion() {
        // basic
        HttpRequestDef.Builder<UpgradeDbMajorVersionRequest, UpgradeDbMajorVersionResponse> builder = HttpRequestDef
            .builder(HttpMethod.POST, UpgradeDbMajorVersionRequest.class, UpgradeDbMajorVersionResponse.class)
            .withName("UpgradeDbMajorVersion")
            .withUri("/v3/{project_id}/instances/{instance_id}/major-version/upgrade")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpgradeDbMajorVersionRequest::getInstanceId,
                UpgradeDbMajorVersionRequest::setInstanceId));
        builder.<UpgradePgMajorVersion>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpgradePgMajorVersion.class),
            f -> f.withMarshaller(UpgradeDbMajorVersionRequest::getBody, UpgradeDbMajorVersionRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpgradeDbMajorVersionPreCheckRequest, UpgradeDbMajorVersionPreCheckResponse> upgradeDbMajorVersionPreCheck =
        genForUpgradeDbMajorVersionPreCheck();

    private static HttpRequestDef<UpgradeDbMajorVersionPreCheckRequest, UpgradeDbMajorVersionPreCheckResponse> genForUpgradeDbMajorVersionPreCheck() {
        // basic
        HttpRequestDef.Builder<UpgradeDbMajorVersionPreCheckRequest, UpgradeDbMajorVersionPreCheckResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST,
                    UpgradeDbMajorVersionPreCheckRequest.class,
                    UpgradeDbMajorVersionPreCheckResponse.class)
                .withName("UpgradeDbMajorVersionPreCheck")
                .withUri("/v3/{project_id}/instances/{instance_id}/major-version/inspection")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpgradeDbMajorVersionPreCheckRequest::getInstanceId,
                UpgradeDbMajorVersionPreCheckRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpgradeDbMajorVersionPreCheckRequest::getXLanguage,
                UpgradeDbMajorVersionPreCheckRequest::setXLanguage));
        builder.<PostgresqlPreCheckUpgradeMajorVersionReq>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(PostgresqlPreCheckUpgradeMajorVersionReq.class),
            f -> f.withMarshaller(UpgradeDbMajorVersionPreCheckRequest::getBody,
                UpgradeDbMajorVersionPreCheckRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpgradeDbVersionRequest, UpgradeDbVersionResponse> upgradeDbVersion =
        genForUpgradeDbVersion();

    private static HttpRequestDef<UpgradeDbVersionRequest, UpgradeDbVersionResponse> genForUpgradeDbVersion() {
        // basic
        HttpRequestDef.Builder<UpgradeDbVersionRequest, UpgradeDbVersionResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, UpgradeDbVersionRequest.class, UpgradeDbVersionResponse.class)
                .withName("UpgradeDbVersion")
                .withUri("/v3/{project_id}/instances/{instance_id}/action/db-upgrade")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpgradeDbVersionRequest::getInstanceId, UpgradeDbVersionRequest::setInstanceId));
        builder.<UpgradeDbVersionRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(UpgradeDbVersionRequest.XLanguageEnum.class),
            f -> f.withMarshaller(UpgradeDbVersionRequest::getXLanguage, UpgradeDbVersionRequest::setXLanguage));
        builder.<CustomerUpgradeDatabaseVersionReq>withRequestField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(CustomerUpgradeDatabaseVersionReq.class),
            f -> f.withMarshaller(UpgradeDbVersionRequest::getBody, UpgradeDbVersionRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpgradeDbVersionFinalConfirmRequest, UpgradeDbVersionFinalConfirmResponse> upgradeDbVersionFinalConfirm =
        genForUpgradeDbVersionFinalConfirm();

    private static HttpRequestDef<UpgradeDbVersionFinalConfirmRequest, UpgradeDbVersionFinalConfirmResponse> genForUpgradeDbVersionFinalConfirm() {
        // basic
        HttpRequestDef.Builder<UpgradeDbVersionFinalConfirmRequest, UpgradeDbVersionFinalConfirmResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST,
                    UpgradeDbVersionFinalConfirmRequest.class,
                    UpgradeDbVersionFinalConfirmResponse.class)
                .withName("UpgradeDbVersionFinalConfirm")
                .withUri("/v3/{project_id}/instances/{instance_id}/db-upgrade/operation")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpgradeDbVersionFinalConfirmRequest::getInstanceId,
                UpgradeDbVersionFinalConfirmRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpgradeDbVersionFinalConfirmRequest::getXLanguage,
                UpgradeDbVersionFinalConfirmRequest::setXLanguage));
        builder.<UpgradeDbVersionFinalConfirmRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpgradeDbVersionFinalConfirmRequestBody.class),
            f -> f.withMarshaller(UpgradeDbVersionFinalConfirmRequest::getBody,
                UpgradeDbVersionFinalConfirmRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpgradeDbVersionNewRequest, UpgradeDbVersionNewResponse> upgradeDbVersionNew =
        genForUpgradeDbVersionNew();

    private static HttpRequestDef<UpgradeDbVersionNewRequest, UpgradeDbVersionNewResponse> genForUpgradeDbVersionNew() {
        // basic
        HttpRequestDef.Builder<UpgradeDbVersionNewRequest, UpgradeDbVersionNewResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, UpgradeDbVersionNewRequest.class, UpgradeDbVersionNewResponse.class)
                .withName("UpgradeDbVersionNew")
                .withUri("/v3/{project_id}/instances/{instance_id}/db-upgrade")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpgradeDbVersionNewRequest::getInstanceId,
                UpgradeDbVersionNewRequest::setInstanceId));
        builder.<UpgradeDbVersionNewRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(UpgradeDbVersionNewRequest.XLanguageEnum.class),
            f -> f.withMarshaller(UpgradeDbVersionNewRequest::getXLanguage, UpgradeDbVersionNewRequest::setXLanguage));
        builder.<CustomerUpgradeDatabaseVersionReqNew>withRequestField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(CustomerUpgradeDatabaseVersionReqNew.class),
            f -> f.withMarshaller(UpgradeDbVersionNewRequest::getBody, UpgradeDbVersionNewRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpgradeLargeVersionRequest, UpgradeLargeVersionResponse> upgradeLargeVersion =
        genForUpgradeLargeVersion();

    private static HttpRequestDef<UpgradeLargeVersionRequest, UpgradeLargeVersionResponse> genForUpgradeLargeVersion() {
        // basic
        HttpRequestDef.Builder<UpgradeLargeVersionRequest, UpgradeLargeVersionResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, UpgradeLargeVersionRequest.class, UpgradeLargeVersionResponse.class)
                .withName("UpgradeLargeVersion")
                .withUri("/v3/{project_id}/instances/{instance_id}/major-upgrade")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpgradeLargeVersionRequest::getInstanceId,
                UpgradeLargeVersionRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpgradeLargeVersionRequest::getXLanguage, UpgradeLargeVersionRequest::setXLanguage));
        builder.<CustomerUpgradeMajorVersionReq>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(CustomerUpgradeMajorVersionReq.class),
            f -> f.withMarshaller(UpgradeLargeVersionRequest::getBody, UpgradeLargeVersionRequest::setBody));

        // response

        builder.<String>withResponseField("X-request-id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(UpgradeLargeVersionResponse::getXRequestId,
                UpgradeLargeVersionResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<UploadHistorySessionAnalyaseRequest, UploadHistorySessionAnalyaseResponse> uploadHistorySessionAnalyase =
        genForUploadHistorySessionAnalyase();

    private static HttpRequestDef<UploadHistorySessionAnalyaseRequest, UploadHistorySessionAnalyaseResponse> genForUploadHistorySessionAnalyase() {
        // basic
        HttpRequestDef.Builder<UploadHistorySessionAnalyaseRequest, UploadHistorySessionAnalyaseResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST,
                    UploadHistorySessionAnalyaseRequest.class,
                    UploadHistorySessionAnalyaseResponse.class)
                .withName("UploadHistorySessionAnalyase")
                .withUri("/v3/{project_id}/instances/{instance_id}/history-session-analyse-upload")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UploadHistorySessionAnalyaseRequest::getInstanceId,
                UploadHistorySessionAnalyaseRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UploadHistorySessionAnalyaseRequest::getXLanguage,
                UploadHistorySessionAnalyaseRequest::setXLanguage));
        builder.<UploadHistorySessionAnalyaseBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UploadHistorySessionAnalyaseBody.class),
            f -> f.withMarshaller(UploadHistorySessionAnalyaseRequest::getBody,
                UploadHistorySessionAnalyaseRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListApiVersionRequest, ListApiVersionResponse> listApiVersion =
        genForListApiVersion();

    private static HttpRequestDef<ListApiVersionRequest, ListApiVersionResponse> genForListApiVersion() {
        // basic
        HttpRequestDef.Builder<ListApiVersionRequest, ListApiVersionResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListApiVersionRequest.class, ListApiVersionResponse.class)
                .withName("ListApiVersion")
                .withUri("/rds")
                .withContentType("application/json");

        // requests

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListApiVersionNewRequest, ListApiVersionNewResponse> listApiVersionNew =
        genForListApiVersionNew();

    private static HttpRequestDef<ListApiVersionNewRequest, ListApiVersionNewResponse> genForListApiVersionNew() {
        // basic
        HttpRequestDef.Builder<ListApiVersionNewRequest, ListApiVersionNewResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListApiVersionNewRequest.class, ListApiVersionNewResponse.class)
                .withName("ListApiVersionNew")
                .withUri("/")
                .withContentType("application/json");

        // requests

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowApiVersionRequest, ShowApiVersionResponse> showApiVersion =
        genForShowApiVersion();

    private static HttpRequestDef<ShowApiVersionRequest, ShowApiVersionResponse> genForShowApiVersion() {
        // basic
        HttpRequestDef.Builder<ShowApiVersionRequest, ShowApiVersionResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowApiVersionRequest.class, ShowApiVersionResponse.class)
                .withName("ShowApiVersion")
                .withUri("/rds/{version}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("version",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowApiVersionRequest::getVersion, ShowApiVersionRequest::setVersion));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowMsdtcLocalHostRequest, ShowMsdtcLocalHostResponse> showMsdtcLocalHost =
        genForShowMsdtcLocalHost();

    private static HttpRequestDef<ShowMsdtcLocalHostRequest, ShowMsdtcLocalHostResponse> genForShowMsdtcLocalHost() {
        // basic
        HttpRequestDef.Builder<ShowMsdtcLocalHostRequest, ShowMsdtcLocalHostResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowMsdtcLocalHostRequest.class, ShowMsdtcLocalHostResponse.class)
                .withName("ShowMsdtcLocalHost")
                .withUri("/v3/{project_id}/instances/{instance_id}/msdtc/local-host")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowMsdtcLocalHostRequest::getInstanceId, ShowMsdtcLocalHostRequest::setInstanceId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<AllowDbUserPrivilegeRequest, AllowDbUserPrivilegeResponse> allowDbUserPrivilege =
        genForAllowDbUserPrivilege();

    private static HttpRequestDef<AllowDbUserPrivilegeRequest, AllowDbUserPrivilegeResponse> genForAllowDbUserPrivilege() {
        // basic
        HttpRequestDef.Builder<AllowDbUserPrivilegeRequest, AllowDbUserPrivilegeResponse> builder = HttpRequestDef
            .builder(HttpMethod.POST, AllowDbUserPrivilegeRequest.class, AllowDbUserPrivilegeResponse.class)
            .withName("AllowDbUserPrivilege")
            .withUri("/v3/{project_id}/instances/{instance_id}/db_privilege")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(AllowDbUserPrivilegeRequest::getInstanceId,
                AllowDbUserPrivilegeRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(AllowDbUserPrivilegeRequest::getXLanguage,
                AllowDbUserPrivilegeRequest::setXLanguage));
        builder.<GrantRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(GrantRequest.class),
            f -> f.withMarshaller(AllowDbUserPrivilegeRequest::getBody, AllowDbUserPrivilegeRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreateDatabaseRequest, CreateDatabaseResponse> createDatabase =
        genForCreateDatabase();

    private static HttpRequestDef<CreateDatabaseRequest, CreateDatabaseResponse> genForCreateDatabase() {
        // basic
        HttpRequestDef.Builder<CreateDatabaseRequest, CreateDatabaseResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, CreateDatabaseRequest.class, CreateDatabaseResponse.class)
                .withName("CreateDatabase")
                .withUri("/v3/{project_id}/instances/{instance_id}/database")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreateDatabaseRequest::getInstanceId, CreateDatabaseRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreateDatabaseRequest::getXLanguage, CreateDatabaseRequest::setXLanguage));
        builder.<DatabaseForCreation>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(DatabaseForCreation.class),
            f -> f.withMarshaller(CreateDatabaseRequest::getBody, CreateDatabaseRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreateDbUserRequest, CreateDbUserResponse> createDbUser = genForCreateDbUser();

    private static HttpRequestDef<CreateDbUserRequest, CreateDbUserResponse> genForCreateDbUser() {
        // basic
        HttpRequestDef.Builder<CreateDbUserRequest, CreateDbUserResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, CreateDbUserRequest.class, CreateDbUserResponse.class)
                .withName("CreateDbUser")
                .withUri("/v3/{project_id}/instances/{instance_id}/db_user")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreateDbUserRequest::getInstanceId, CreateDbUserRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreateDbUserRequest::getXLanguage, CreateDbUserRequest::setXLanguage));
        builder.<UserForCreation>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UserForCreation.class),
            f -> f.withMarshaller(CreateDbUserRequest::getBody, CreateDbUserRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeleteDatabaseRequest, DeleteDatabaseResponse> deleteDatabase =
        genForDeleteDatabase();

    private static HttpRequestDef<DeleteDatabaseRequest, DeleteDatabaseResponse> genForDeleteDatabase() {
        // basic
        HttpRequestDef.Builder<DeleteDatabaseRequest, DeleteDatabaseResponse> builder =
            HttpRequestDef.builder(HttpMethod.DELETE, DeleteDatabaseRequest.class, DeleteDatabaseResponse.class)
                .withName("DeleteDatabase")
                .withUri("/v3/{project_id}/instances/{instance_id}/database/{db_name}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteDatabaseRequest::getInstanceId, DeleteDatabaseRequest::setInstanceId));
        builder.<String>withRequestField("db_name",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteDatabaseRequest::getDbName, DeleteDatabaseRequest::setDbName));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteDatabaseRequest::getXLanguage, DeleteDatabaseRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeleteDbUserRequest, DeleteDbUserResponse> deleteDbUser = genForDeleteDbUser();

    private static HttpRequestDef<DeleteDbUserRequest, DeleteDbUserResponse> genForDeleteDbUser() {
        // basic
        HttpRequestDef.Builder<DeleteDbUserRequest, DeleteDbUserResponse> builder =
            HttpRequestDef.builder(HttpMethod.DELETE, DeleteDbUserRequest.class, DeleteDbUserResponse.class)
                .withName("DeleteDbUser")
                .withUri("/v3/{project_id}/instances/{instance_id}/db_user/{user_name}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteDbUserRequest::getInstanceId, DeleteDbUserRequest::setInstanceId));
        builder.<String>withRequestField("user_name",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteDbUserRequest::getUserName, DeleteDbUserRequest::setUserName));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteDbUserRequest::getXLanguage, DeleteDbUserRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListAuthorizedDatabasesRequest, ListAuthorizedDatabasesResponse> listAuthorizedDatabases =
        genForListAuthorizedDatabases();

    private static HttpRequestDef<ListAuthorizedDatabasesRequest, ListAuthorizedDatabasesResponse> genForListAuthorizedDatabases() {
        // basic
        HttpRequestDef.Builder<ListAuthorizedDatabasesRequest, ListAuthorizedDatabasesResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListAuthorizedDatabasesRequest.class, ListAuthorizedDatabasesResponse.class)
            .withName("ListAuthorizedDatabases")
            .withUri("/v3/{project_id}/instances/{instance_id}/db_user/database")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListAuthorizedDatabasesRequest::getInstanceId,
                ListAuthorizedDatabasesRequest::setInstanceId));
        builder.<String>withRequestField("user-name",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListAuthorizedDatabasesRequest::getUserName,
                ListAuthorizedDatabasesRequest::setUserName));
        builder.<Integer>withRequestField("page",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListAuthorizedDatabasesRequest::getPage, ListAuthorizedDatabasesRequest::setPage));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListAuthorizedDatabasesRequest::getLimit, ListAuthorizedDatabasesRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListAuthorizedDatabasesRequest::getXLanguage,
                ListAuthorizedDatabasesRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListAuthorizedDbUsersRequest, ListAuthorizedDbUsersResponse> listAuthorizedDbUsers =
        genForListAuthorizedDbUsers();

    private static HttpRequestDef<ListAuthorizedDbUsersRequest, ListAuthorizedDbUsersResponse> genForListAuthorizedDbUsers() {
        // basic
        HttpRequestDef.Builder<ListAuthorizedDbUsersRequest, ListAuthorizedDbUsersResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListAuthorizedDbUsersRequest.class, ListAuthorizedDbUsersResponse.class)
            .withName("ListAuthorizedDbUsers")
            .withUri("/v3/{project_id}/instances/{instance_id}/database/db_user")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListAuthorizedDbUsersRequest::getInstanceId,
                ListAuthorizedDbUsersRequest::setInstanceId));
        builder.<String>withRequestField("db-name",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListAuthorizedDbUsersRequest::getDbName, ListAuthorizedDbUsersRequest::setDbName));
        builder.<Integer>withRequestField("page",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListAuthorizedDbUsersRequest::getPage, ListAuthorizedDbUsersRequest::setPage));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListAuthorizedDbUsersRequest::getLimit, ListAuthorizedDbUsersRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListAuthorizedDbUsersRequest::getXLanguage,
                ListAuthorizedDbUsersRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListDatabasesRequest, ListDatabasesResponse> listDatabases =
        genForListDatabases();

    private static HttpRequestDef<ListDatabasesRequest, ListDatabasesResponse> genForListDatabases() {
        // basic
        HttpRequestDef.Builder<ListDatabasesRequest, ListDatabasesResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListDatabasesRequest.class, ListDatabasesResponse.class)
                .withName("ListDatabases")
                .withUri("/v3/{project_id}/instances/{instance_id}/database/detail")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDatabasesRequest::getInstanceId, ListDatabasesRequest::setInstanceId));
        builder.<Integer>withRequestField("page",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListDatabasesRequest::getPage, ListDatabasesRequest::setPage));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListDatabasesRequest::getLimit, ListDatabasesRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDatabasesRequest::getXLanguage, ListDatabasesRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListDbUsersRequest, ListDbUsersResponse> listDbUsers = genForListDbUsers();

    private static HttpRequestDef<ListDbUsersRequest, ListDbUsersResponse> genForListDbUsers() {
        // basic
        HttpRequestDef.Builder<ListDbUsersRequest, ListDbUsersResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListDbUsersRequest.class, ListDbUsersResponse.class)
                .withName("ListDbUsers")
                .withUri("/v3/{project_id}/instances/{instance_id}/db_user/detail")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDbUsersRequest::getInstanceId, ListDbUsersRequest::setInstanceId));
        builder.<Integer>withRequestField("page",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListDbUsersRequest::getPage, ListDbUsersRequest::setPage));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListDbUsersRequest::getLimit, ListDbUsersRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDbUsersRequest::getXLanguage, ListDbUsersRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListInstanceAllProxyVersionRequest, ListInstanceAllProxyVersionResponse> listInstanceAllProxyVersion =
        genForListInstanceAllProxyVersion();

    private static HttpRequestDef<ListInstanceAllProxyVersionRequest, ListInstanceAllProxyVersionResponse> genForListInstanceAllProxyVersion() {
        // basic
        HttpRequestDef.Builder<ListInstanceAllProxyVersionRequest, ListInstanceAllProxyVersionResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ListInstanceAllProxyVersionRequest.class,
                    ListInstanceAllProxyVersionResponse.class)
                .withName("ListInstanceAllProxyVersion")
                .withUri("/v3/{project_id}/instances/{instance_id}/proxy/engine-version")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInstanceAllProxyVersionRequest::getInstanceId,
                ListInstanceAllProxyVersionRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInstanceAllProxyVersionRequest::getXLanguage,
                ListInstanceAllProxyVersionRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ResetPwdRequest, ResetPwdResponse> resetPwd = genForResetPwd();

    private static HttpRequestDef<ResetPwdRequest, ResetPwdResponse> genForResetPwd() {
        // basic
        HttpRequestDef.Builder<ResetPwdRequest, ResetPwdResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, ResetPwdRequest.class, ResetPwdResponse.class)
                .withName("ResetPwd")
                .withUri("/v3/{project_id}/instances/{instance_id}/password")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ResetPwdRequest::getInstanceId, ResetPwdRequest::setInstanceId));
        builder.<ResetPwdRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ResetPwdRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ResetPwdRequest::getXLanguage, ResetPwdRequest::setXLanguage));
        builder.<PwdResetRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(PwdResetRequest.class),
            f -> f.withMarshaller(ResetPwdRequest::getBody, ResetPwdRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<RevokeRequest, RevokeResponse> revoke = genForRevoke();

    private static HttpRequestDef<RevokeRequest, RevokeResponse> genForRevoke() {
        // basic
        HttpRequestDef.Builder<RevokeRequest, RevokeResponse> builder =
            HttpRequestDef.builder(HttpMethod.DELETE, RevokeRequest.class, RevokeResponse.class)
                .withName("Revoke")
                .withUri("/v3/{project_id}/instances/{instance_id}/db_privilege")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(RevokeRequest::getInstanceId, RevokeRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(RevokeRequest::getXLanguage, RevokeRequest::setXLanguage));
        builder.<RevokeRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(RevokeRequestBody.class),
            f -> f.withMarshaller(RevokeRequest::getBody, RevokeRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<SetDbUserPwdRequest, SetDbUserPwdResponse> setDbUserPwd = genForSetDbUserPwd();

    private static HttpRequestDef<SetDbUserPwdRequest, SetDbUserPwdResponse> genForSetDbUserPwd() {
        // basic
        HttpRequestDef.Builder<SetDbUserPwdRequest, SetDbUserPwdResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, SetDbUserPwdRequest.class, SetDbUserPwdResponse.class)
                .withName("SetDbUserPwd")
                .withUri("/v3/{project_id}/instances/{instance_id}/db_user/resetpwd")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetDbUserPwdRequest::getInstanceId, SetDbUserPwdRequest::setInstanceId));
        builder.<SetDbUserPwdRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(SetDbUserPwdRequest.XLanguageEnum.class),
            f -> f.withMarshaller(SetDbUserPwdRequest::getXLanguage, SetDbUserPwdRequest::setXLanguage));
        builder.<DbUserPwdRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(DbUserPwdRequest.class),
            f -> f.withMarshaller(SetDbUserPwdRequest::getBody, SetDbUserPwdRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<SetReadOnlySwitchRequest, SetReadOnlySwitchResponse> setReadOnlySwitch =
        genForSetReadOnlySwitch();

    private static HttpRequestDef<SetReadOnlySwitchRequest, SetReadOnlySwitchResponse> genForSetReadOnlySwitch() {
        // basic
        HttpRequestDef.Builder<SetReadOnlySwitchRequest, SetReadOnlySwitchResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, SetReadOnlySwitchRequest.class, SetReadOnlySwitchResponse.class)
                .withName("SetReadOnlySwitch")
                .withUri("/v3/{project_id}/instances/{instance_id}/readonly-status")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetReadOnlySwitchRequest::getInstanceId, SetReadOnlySwitchRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetReadOnlySwitchRequest::getXLanguage, SetReadOnlySwitchRequest::setXLanguage));
        builder.<MysqlReadOnlySwitch>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(MysqlReadOnlySwitch.class),
            f -> f.withMarshaller(SetReadOnlySwitchRequest::getBody, SetReadOnlySwitchRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowMySqlProxySlowLogListRequest, ShowMySqlProxySlowLogListResponse> showMySqlProxySlowLogList =
        genForShowMySqlProxySlowLogList();

    private static HttpRequestDef<ShowMySqlProxySlowLogListRequest, ShowMySqlProxySlowLogListResponse> genForShowMySqlProxySlowLogList() {
        // basic
        HttpRequestDef.Builder<ShowMySqlProxySlowLogListRequest, ShowMySqlProxySlowLogListResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ShowMySqlProxySlowLogListRequest.class,
                    ShowMySqlProxySlowLogListResponse.class)
                .withName("ShowMySqlProxySlowLogList")
                .withUri("/v3/{project_id}/instances/{instance_id}/proxy/{proxy_id}/slow-log")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowMySqlProxySlowLogListRequest::getInstanceId,
                ShowMySqlProxySlowLogListRequest::setInstanceId));
        builder.<String>withRequestField("proxy_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowMySqlProxySlowLogListRequest::getProxyId,
                ShowMySqlProxySlowLogListRequest::setProxyId));
        builder.<Long>withRequestField("start_time",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Long.class),
            f -> f.withMarshaller(ShowMySqlProxySlowLogListRequest::getStartTime,
                ShowMySqlProxySlowLogListRequest::setStartTime));
        builder.<Long>withRequestField("end_time",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Long.class),
            f -> f.withMarshaller(ShowMySqlProxySlowLogListRequest::getEndTime,
                ShowMySqlProxySlowLogListRequest::setEndTime));
        builder.<Integer>withRequestField("per_page",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ShowMySqlProxySlowLogListRequest::getPerPage,
                ShowMySqlProxySlowLogListRequest::setPerPage));
        builder.<String>withRequestField("line_num",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowMySqlProxySlowLogListRequest::getLineNum,
                ShowMySqlProxySlowLogListRequest::setLineNum));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowMySqlProxySlowLogListRequest::getXLanguage,
                ShowMySqlProxySlowLogListRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<SwitchMySqlProxyEipRequest, SwitchMySqlProxyEipResponse> switchMySqlProxyEip =
        genForSwitchMySqlProxyEip();

    private static HttpRequestDef<SwitchMySqlProxyEipRequest, SwitchMySqlProxyEipResponse> genForSwitchMySqlProxyEip() {
        // basic
        HttpRequestDef.Builder<SwitchMySqlProxyEipRequest, SwitchMySqlProxyEipResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, SwitchMySqlProxyEipRequest.class, SwitchMySqlProxyEipResponse.class)
                .withName("SwitchMySqlProxyEip")
                .withUri("/v3/{project_id}/instances/{instance_id}/proxy/{proxy_id}/bind")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SwitchMySqlProxyEipRequest::getInstanceId,
                SwitchMySqlProxyEipRequest::setInstanceId));
        builder.<String>withRequestField("proxy_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SwitchMySqlProxyEipRequest::getProxyId, SwitchMySqlProxyEipRequest::setProxyId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SwitchMySqlProxyEipRequest::getXLanguage, SwitchMySqlProxyEipRequest::setXLanguage));
        builder.<SwitchMySqlProxyEipRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(SwitchMySqlProxyEipRequestBody.class),
            f -> f.withMarshaller(SwitchMySqlProxyEipRequest::getBody, SwitchMySqlProxyEipRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<SwitchMySqlProxySlowLogRequest, SwitchMySqlProxySlowLogResponse> switchMySqlProxySlowLog =
        genForSwitchMySqlProxySlowLog();

    private static HttpRequestDef<SwitchMySqlProxySlowLogRequest, SwitchMySqlProxySlowLogResponse> genForSwitchMySqlProxySlowLog() {
        // basic
        HttpRequestDef.Builder<SwitchMySqlProxySlowLogRequest, SwitchMySqlProxySlowLogResponse> builder = HttpRequestDef
            .builder(HttpMethod.PUT, SwitchMySqlProxySlowLogRequest.class, SwitchMySqlProxySlowLogResponse.class)
            .withName("SwitchMySqlProxySlowLog")
            .withUri("/v3/{project_id}/instances/{instance_id}/proxy/{proxy_id}/slow-log")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SwitchMySqlProxySlowLogRequest::getInstanceId,
                SwitchMySqlProxySlowLogRequest::setInstanceId));
        builder.<String>withRequestField("proxy_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SwitchMySqlProxySlowLogRequest::getProxyId,
                SwitchMySqlProxySlowLogRequest::setProxyId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SwitchMySqlProxySlowLogRequest::getXLanguage,
                SwitchMySqlProxySlowLogRequest::setXLanguage));
        builder.<SwitchMySqlProxySlowLogRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(SwitchMySqlProxySlowLogRequestBody.class),
            f -> f.withMarshaller(SwitchMySqlProxySlowLogRequest::getBody, SwitchMySqlProxySlowLogRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdateDatabaseRequest, UpdateDatabaseResponse> updateDatabase =
        genForUpdateDatabase();

    private static HttpRequestDef<UpdateDatabaseRequest, UpdateDatabaseResponse> genForUpdateDatabase() {
        // basic
        HttpRequestDef.Builder<UpdateDatabaseRequest, UpdateDatabaseResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, UpdateDatabaseRequest.class, UpdateDatabaseResponse.class)
                .withName("UpdateDatabase")
                .withUri("/v3/{project_id}/instances/{instance_id}/database/update")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateDatabaseRequest::getInstanceId, UpdateDatabaseRequest::setInstanceId));
        builder.<UpdateDatabaseRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(UpdateDatabaseRequest.XLanguageEnum.class),
            f -> f.withMarshaller(UpdateDatabaseRequest::getXLanguage, UpdateDatabaseRequest::setXLanguage));
        builder.<UpdateDatabaseReq>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpdateDatabaseReq.class),
            f -> f.withMarshaller(UpdateDatabaseRequest::getBody, UpdateDatabaseRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdateDbUserCommentRequest, UpdateDbUserCommentResponse> updateDbUserComment =
        genForUpdateDbUserComment();

    private static HttpRequestDef<UpdateDbUserCommentRequest, UpdateDbUserCommentResponse> genForUpdateDbUserComment() {
        // basic
        HttpRequestDef.Builder<UpdateDbUserCommentRequest, UpdateDbUserCommentResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, UpdateDbUserCommentRequest.class, UpdateDbUserCommentResponse.class)
                .withName("UpdateDbUserComment")
                .withUri("/v3/{project_id}/instances/{instance_id}/db-users/{user_name}/comment")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateDbUserCommentRequest::getInstanceId,
                UpdateDbUserCommentRequest::setInstanceId));
        builder.<String>withRequestField("user_name",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateDbUserCommentRequest::getUserName, UpdateDbUserCommentRequest::setUserName));
        builder.<UpdateDbUserReq>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpdateDbUserReq.class),
            f -> f.withMarshaller(UpdateDbUserCommentRequest::getBody, UpdateDbUserCommentRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdateHostPrivilegeRequest, UpdateHostPrivilegeResponse> updateHostPrivilege =
        genForUpdateHostPrivilege();

    private static HttpRequestDef<UpdateHostPrivilegeRequest, UpdateHostPrivilegeResponse> genForUpdateHostPrivilege() {
        // basic
        HttpRequestDef.Builder<UpdateHostPrivilegeRequest, UpdateHostPrivilegeResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, UpdateHostPrivilegeRequest.class, UpdateHostPrivilegeResponse.class)
                .withName("UpdateHostPrivilege")
                .withUri("/v3/{project_id}/instances/{instance_id}/host-privilege")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateHostPrivilegeRequest::getInstanceId,
                UpdateHostPrivilegeRequest::setInstanceId));
        builder.<SetHostPrivilegeRequestV3>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(SetHostPrivilegeRequestV3.class),
            f -> f.withMarshaller(UpdateHostPrivilegeRequest::getBody, UpdateHostPrivilegeRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdateInstancesProxyPortRequest, UpdateInstancesProxyPortResponse> updateInstancesProxyPort =
        genForUpdateInstancesProxyPort();

    private static HttpRequestDef<UpdateInstancesProxyPortRequest, UpdateInstancesProxyPortResponse> genForUpdateInstancesProxyPort() {
        // basic
        HttpRequestDef.Builder<UpdateInstancesProxyPortRequest, UpdateInstancesProxyPortResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.PUT, UpdateInstancesProxyPortRequest.class, UpdateInstancesProxyPortResponse.class)
                .withName("UpdateInstancesProxyPort")
                .withUri("/v3/{project_id}/instances/{instance_id}/proxy/{proxy_id}/port")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateInstancesProxyPortRequest::getInstanceId,
                UpdateInstancesProxyPortRequest::setInstanceId));
        builder.<String>withRequestField("proxy_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateInstancesProxyPortRequest::getProxyId,
                UpdateInstancesProxyPortRequest::setProxyId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateInstancesProxyPortRequest::getXLanguage,
                UpdateInstancesProxyPortRequest::setXLanguage));
        builder.<UpdateInstancesProxyPortRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(UpdateInstancesProxyPortRequestBody.class),
            f -> f.withMarshaller(UpdateInstancesProxyPortRequest::getBody, UpdateInstancesProxyPortRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<AllowDbPrivilegeRequest, AllowDbPrivilegeResponse> allowDbPrivilege =
        genForAllowDbPrivilege();

    private static HttpRequestDef<AllowDbPrivilegeRequest, AllowDbPrivilegeResponse> genForAllowDbPrivilege() {
        // basic
        HttpRequestDef.Builder<AllowDbPrivilegeRequest, AllowDbPrivilegeResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, AllowDbPrivilegeRequest.class, AllowDbPrivilegeResponse.class)
                .withName("AllowDbPrivilege")
                .withUri("/v3/{project_id}/instances/{instance_id}/db_privilege")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(AllowDbPrivilegeRequest::getInstanceId, AllowDbPrivilegeRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(AllowDbPrivilegeRequest::getXLanguage, AllowDbPrivilegeRequest::setXLanguage));
        builder.<PostgresqlGrantRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(PostgresqlGrantRequest.class),
            f -> f.withMarshaller(AllowDbPrivilegeRequest::getBody, AllowDbPrivilegeRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ChangeProxyScaleRequest, ChangeProxyScaleResponse> changeProxyScale =
        genForChangeProxyScale();

    private static HttpRequestDef<ChangeProxyScaleRequest, ChangeProxyScaleResponse> genForChangeProxyScale() {
        // basic
        HttpRequestDef.Builder<ChangeProxyScaleRequest, ChangeProxyScaleResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, ChangeProxyScaleRequest.class, ChangeProxyScaleResponse.class)
                .withName("ChangeProxyScale")
                .withUri("/v3/{project_id}/instances/{instance_id}/proxy/scale")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ChangeProxyScaleRequest::getInstanceId, ChangeProxyScaleRequest::setInstanceId));
        builder.<ChangeProxyScaleRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ChangeProxyScaleRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ChangeProxyScaleRequest::getXLanguage, ChangeProxyScaleRequest::setXLanguage));
        builder.<ScaleProxyRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ScaleProxyRequestBody.class),
            f -> f.withMarshaller(ChangeProxyScaleRequest::getBody, ChangeProxyScaleRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ChangeTheDelayThresholdRequest, ChangeTheDelayThresholdResponse> changeTheDelayThreshold =
        genForChangeTheDelayThreshold();

    private static HttpRequestDef<ChangeTheDelayThresholdRequest, ChangeTheDelayThresholdResponse> genForChangeTheDelayThreshold() {
        // basic
        HttpRequestDef.Builder<ChangeTheDelayThresholdRequest, ChangeTheDelayThresholdResponse> builder = HttpRequestDef
            .builder(HttpMethod.PUT, ChangeTheDelayThresholdRequest.class, ChangeTheDelayThresholdResponse.class)
            .withName("ChangeTheDelayThreshold")
            .withUri("/v3/{project_id}/instances/{instance_id}/proxy/delay-threshold")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ChangeTheDelayThresholdRequest::getInstanceId,
                ChangeTheDelayThresholdRequest::setInstanceId));
        builder.<ChangeTheDelayThresholdRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ChangeTheDelayThresholdRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ChangeTheDelayThresholdRequest::getXLanguage,
                ChangeTheDelayThresholdRequest::setXLanguage));
        builder.<ChangingTheDelayThresholdRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ChangingTheDelayThresholdRequestBody.class),
            f -> f.withMarshaller(ChangeTheDelayThresholdRequest::getBody, ChangeTheDelayThresholdRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreatePostgresqlDatabaseRequest, CreatePostgresqlDatabaseResponse> createPostgresqlDatabase =
        genForCreatePostgresqlDatabase();

    private static HttpRequestDef<CreatePostgresqlDatabaseRequest, CreatePostgresqlDatabaseResponse> genForCreatePostgresqlDatabase() {
        // basic
        HttpRequestDef.Builder<CreatePostgresqlDatabaseRequest, CreatePostgresqlDatabaseResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST, CreatePostgresqlDatabaseRequest.class, CreatePostgresqlDatabaseResponse.class)
                .withName("CreatePostgresqlDatabase")
                .withUri("/v3/{project_id}/instances/{instance_id}/database")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreatePostgresqlDatabaseRequest::getInstanceId,
                CreatePostgresqlDatabaseRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreatePostgresqlDatabaseRequest::getXLanguage,
                CreatePostgresqlDatabaseRequest::setXLanguage));
        builder.<PostgresqlDatabaseForCreation>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(PostgresqlDatabaseForCreation.class),
            f -> f.withMarshaller(CreatePostgresqlDatabaseRequest::getBody, CreatePostgresqlDatabaseRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreatePostgresqlDatabaseSchemaRequest, CreatePostgresqlDatabaseSchemaResponse> createPostgresqlDatabaseSchema =
        genForCreatePostgresqlDatabaseSchema();

    private static HttpRequestDef<CreatePostgresqlDatabaseSchemaRequest, CreatePostgresqlDatabaseSchemaResponse> genForCreatePostgresqlDatabaseSchema() {
        // basic
        HttpRequestDef.Builder<CreatePostgresqlDatabaseSchemaRequest, CreatePostgresqlDatabaseSchemaResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST,
                    CreatePostgresqlDatabaseSchemaRequest.class,
                    CreatePostgresqlDatabaseSchemaResponse.class)
                .withName("CreatePostgresqlDatabaseSchema")
                .withUri("/v3/{project_id}/instances/{instance_id}/schema")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreatePostgresqlDatabaseSchemaRequest::getInstanceId,
                CreatePostgresqlDatabaseSchemaRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreatePostgresqlDatabaseSchemaRequest::getXLanguage,
                CreatePostgresqlDatabaseSchemaRequest::setXLanguage));
        builder.<PostgresqlDatabaseSchemaReq>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(PostgresqlDatabaseSchemaReq.class),
            f -> f.withMarshaller(CreatePostgresqlDatabaseSchemaRequest::getBody,
                CreatePostgresqlDatabaseSchemaRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreatePostgresqlDbUserRequest, CreatePostgresqlDbUserResponse> createPostgresqlDbUser =
        genForCreatePostgresqlDbUser();

    private static HttpRequestDef<CreatePostgresqlDbUserRequest, CreatePostgresqlDbUserResponse> genForCreatePostgresqlDbUser() {
        // basic
        HttpRequestDef.Builder<CreatePostgresqlDbUserRequest, CreatePostgresqlDbUserResponse> builder = HttpRequestDef
            .builder(HttpMethod.POST, CreatePostgresqlDbUserRequest.class, CreatePostgresqlDbUserResponse.class)
            .withName("CreatePostgresqlDbUser")
            .withUri("/v3/{project_id}/instances/{instance_id}/db_user")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreatePostgresqlDbUserRequest::getInstanceId,
                CreatePostgresqlDbUserRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreatePostgresqlDbUserRequest::getXLanguage,
                CreatePostgresqlDbUserRequest::setXLanguage));
        builder.<PostgresqlUserForCreation>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(PostgresqlUserForCreation.class),
            f -> f.withMarshaller(CreatePostgresqlDbUserRequest::getBody, CreatePostgresqlDbUserRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreatePostgresqlExtensionRequest, CreatePostgresqlExtensionResponse> createPostgresqlExtension =
        genForCreatePostgresqlExtension();

    private static HttpRequestDef<CreatePostgresqlExtensionRequest, CreatePostgresqlExtensionResponse> genForCreatePostgresqlExtension() {
        // basic
        HttpRequestDef.Builder<CreatePostgresqlExtensionRequest, CreatePostgresqlExtensionResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST,
                    CreatePostgresqlExtensionRequest.class,
                    CreatePostgresqlExtensionResponse.class)
                .withName("CreatePostgresqlExtension")
                .withUri("/v3/{project_id}/instances/{instance_id}/extensions")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreatePostgresqlExtensionRequest::getInstanceId,
                CreatePostgresqlExtensionRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreatePostgresqlExtensionRequest::getXLanguage,
                CreatePostgresqlExtensionRequest::setXLanguage));
        builder.<ExtensionRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ExtensionRequest.class),
            f -> f.withMarshaller(CreatePostgresqlExtensionRequest::getBody,
                CreatePostgresqlExtensionRequest::setBody));

        // response
        builder.<String>withResponseField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(CreatePostgresqlExtensionResponse::getBody,
                CreatePostgresqlExtensionResponse::setBody));

        return builder.build();
    }

    public static final HttpRequestDef<DeletePostgresqlDatabaseRequest, DeletePostgresqlDatabaseResponse> deletePostgresqlDatabase =
        genForDeletePostgresqlDatabase();

    private static HttpRequestDef<DeletePostgresqlDatabaseRequest, DeletePostgresqlDatabaseResponse> genForDeletePostgresqlDatabase() {
        // basic
        HttpRequestDef.Builder<DeletePostgresqlDatabaseRequest, DeletePostgresqlDatabaseResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.DELETE,
                    DeletePostgresqlDatabaseRequest.class,
                    DeletePostgresqlDatabaseResponse.class)
                .withName("DeletePostgresqlDatabase")
                .withUri("/v3/{project_id}/instances/{instance_id}/database/{db_name}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeletePostgresqlDatabaseRequest::getInstanceId,
                DeletePostgresqlDatabaseRequest::setInstanceId));
        builder.<String>withRequestField("db_name",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeletePostgresqlDatabaseRequest::getDbName,
                DeletePostgresqlDatabaseRequest::setDbName));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeletePostgresqlDatabaseRequest::getXLanguage,
                DeletePostgresqlDatabaseRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeletePostgresqlDbUserRequest, DeletePostgresqlDbUserResponse> deletePostgresqlDbUser =
        genForDeletePostgresqlDbUser();

    private static HttpRequestDef<DeletePostgresqlDbUserRequest, DeletePostgresqlDbUserResponse> genForDeletePostgresqlDbUser() {
        // basic
        HttpRequestDef.Builder<DeletePostgresqlDbUserRequest, DeletePostgresqlDbUserResponse> builder = HttpRequestDef
            .builder(HttpMethod.DELETE, DeletePostgresqlDbUserRequest.class, DeletePostgresqlDbUserResponse.class)
            .withName("DeletePostgresqlDbUser")
            .withUri("/v3/{project_id}/instances/{instance_id}/db_user/{user_name}")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeletePostgresqlDbUserRequest::getInstanceId,
                DeletePostgresqlDbUserRequest::setInstanceId));
        builder.<String>withRequestField("user_name",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeletePostgresqlDbUserRequest::getUserName,
                DeletePostgresqlDbUserRequest::setUserName));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeletePostgresqlDbUserRequest::getXLanguage,
                DeletePostgresqlDbUserRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeletePostgresqlExtensionRequest, DeletePostgresqlExtensionResponse> deletePostgresqlExtension =
        genForDeletePostgresqlExtension();

    private static HttpRequestDef<DeletePostgresqlExtensionRequest, DeletePostgresqlExtensionResponse> genForDeletePostgresqlExtension() {
        // basic
        HttpRequestDef.Builder<DeletePostgresqlExtensionRequest, DeletePostgresqlExtensionResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.DELETE,
                    DeletePostgresqlExtensionRequest.class,
                    DeletePostgresqlExtensionResponse.class)
                .withName("DeletePostgresqlExtension")
                .withUri("/v3/{project_id}/instances/{instance_id}/extensions")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeletePostgresqlExtensionRequest::getInstanceId,
                DeletePostgresqlExtensionRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeletePostgresqlExtensionRequest::getXLanguage,
                DeletePostgresqlExtensionRequest::setXLanguage));
        builder.<ExtensionRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ExtensionRequest.class),
            f -> f.withMarshaller(DeletePostgresqlExtensionRequest::getBody,
                DeletePostgresqlExtensionRequest::setBody));

        // response
        builder.<String>withResponseField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(DeletePostgresqlExtensionResponse::getBody,
                DeletePostgresqlExtensionResponse::setBody));

        return builder.build();
    }

    public static final HttpRequestDef<ExecutePrivilegeDatabaseUserRoleRequest, ExecutePrivilegeDatabaseUserRoleResponse> executePrivilegeDatabaseUserRole =
        genForExecutePrivilegeDatabaseUserRole();

    private static HttpRequestDef<ExecutePrivilegeDatabaseUserRoleRequest, ExecutePrivilegeDatabaseUserRoleResponse> genForExecutePrivilegeDatabaseUserRole() {
        // basic
        HttpRequestDef.Builder<ExecutePrivilegeDatabaseUserRoleRequest, ExecutePrivilegeDatabaseUserRoleResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST,
                    ExecutePrivilegeDatabaseUserRoleRequest.class,
                    ExecutePrivilegeDatabaseUserRoleResponse.class)
                .withName("ExecutePrivilegeDatabaseUserRole")
                .withUri("/v3/{project_id}/instances/{instance_id}/db-user-role")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ExecutePrivilegeDatabaseUserRoleRequest::getInstanceId,
                ExecutePrivilegeDatabaseUserRoleRequest::setInstanceId));
        builder.<DatabaseUserRoleRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(DatabaseUserRoleRequest.class),
            f -> f.withMarshaller(ExecutePrivilegeDatabaseUserRoleRequest::getBody,
                ExecutePrivilegeDatabaseUserRoleRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ExecuteRevokeDatabaseUserRoleRequest, ExecuteRevokeDatabaseUserRoleResponse> executeRevokeDatabaseUserRole =
        genForExecuteRevokeDatabaseUserRole();

    private static HttpRequestDef<ExecuteRevokeDatabaseUserRoleRequest, ExecuteRevokeDatabaseUserRoleResponse> genForExecuteRevokeDatabaseUserRole() {
        // basic
        HttpRequestDef.Builder<ExecuteRevokeDatabaseUserRoleRequest, ExecuteRevokeDatabaseUserRoleResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.DELETE,
                    ExecuteRevokeDatabaseUserRoleRequest.class,
                    ExecuteRevokeDatabaseUserRoleResponse.class)
                .withName("ExecuteRevokeDatabaseUserRole")
                .withUri("/v3/{project_id}/instances/{instance_id}/db-user-role")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ExecuteRevokeDatabaseUserRoleRequest::getInstanceId,
                ExecuteRevokeDatabaseUserRoleRequest::setInstanceId));
        builder.<DatabaseUserRoleRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(DatabaseUserRoleRequest.class),
            f -> f.withMarshaller(ExecuteRevokeDatabaseUserRoleRequest::getBody,
                ExecuteRevokeDatabaseUserRoleRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListDatabaseUserRoleRequest, ListDatabaseUserRoleResponse> listDatabaseUserRole =
        genForListDatabaseUserRole();

    private static HttpRequestDef<ListDatabaseUserRoleRequest, ListDatabaseUserRoleResponse> genForListDatabaseUserRole() {
        // basic
        HttpRequestDef.Builder<ListDatabaseUserRoleRequest, ListDatabaseUserRoleResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListDatabaseUserRoleRequest.class, ListDatabaseUserRoleResponse.class)
            .withName("ListDatabaseUserRole")
            .withUri("/v3/{project_id}/instances/{instance_id}/roles")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDatabaseUserRoleRequest::getInstanceId,
                ListDatabaseUserRoleRequest::setInstanceId));
        builder.<String>withRequestField("user_name",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDatabaseUserRoleRequest::getUserName, ListDatabaseUserRoleRequest::setUserName));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListPostgresqlDatabaseSchemasRequest, ListPostgresqlDatabaseSchemasResponse> listPostgresqlDatabaseSchemas =
        genForListPostgresqlDatabaseSchemas();

    private static HttpRequestDef<ListPostgresqlDatabaseSchemasRequest, ListPostgresqlDatabaseSchemasResponse> genForListPostgresqlDatabaseSchemas() {
        // basic
        HttpRequestDef.Builder<ListPostgresqlDatabaseSchemasRequest, ListPostgresqlDatabaseSchemasResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ListPostgresqlDatabaseSchemasRequest.class,
                    ListPostgresqlDatabaseSchemasResponse.class)
                .withName("ListPostgresqlDatabaseSchemas")
                .withUri("/v3/{project_id}/instances/{instance_id}/schema/detail")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListPostgresqlDatabaseSchemasRequest::getInstanceId,
                ListPostgresqlDatabaseSchemasRequest::setInstanceId));
        builder.<String>withRequestField("db_name",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListPostgresqlDatabaseSchemasRequest::getDbName,
                ListPostgresqlDatabaseSchemasRequest::setDbName));
        builder.<Integer>withRequestField("page",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListPostgresqlDatabaseSchemasRequest::getPage,
                ListPostgresqlDatabaseSchemasRequest::setPage));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListPostgresqlDatabaseSchemasRequest::getLimit,
                ListPostgresqlDatabaseSchemasRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListPostgresqlDatabaseSchemasRequest::getXLanguage,
                ListPostgresqlDatabaseSchemasRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListPostgresqlDatabasesRequest, ListPostgresqlDatabasesResponse> listPostgresqlDatabases =
        genForListPostgresqlDatabases();

    private static HttpRequestDef<ListPostgresqlDatabasesRequest, ListPostgresqlDatabasesResponse> genForListPostgresqlDatabases() {
        // basic
        HttpRequestDef.Builder<ListPostgresqlDatabasesRequest, ListPostgresqlDatabasesResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListPostgresqlDatabasesRequest.class, ListPostgresqlDatabasesResponse.class)
            .withName("ListPostgresqlDatabases")
            .withUri("/v3/{project_id}/instances/{instance_id}/database/detail")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListPostgresqlDatabasesRequest::getInstanceId,
                ListPostgresqlDatabasesRequest::setInstanceId));
        builder.<String>withRequestField("db",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListPostgresqlDatabasesRequest::getDb, ListPostgresqlDatabasesRequest::setDb));
        builder.<Integer>withRequestField("page",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListPostgresqlDatabasesRequest::getPage, ListPostgresqlDatabasesRequest::setPage));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListPostgresqlDatabasesRequest::getLimit, ListPostgresqlDatabasesRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListPostgresqlDatabasesRequest::getXLanguage,
                ListPostgresqlDatabasesRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListPostgresqlDbUserPaginatedRequest, ListPostgresqlDbUserPaginatedResponse> listPostgresqlDbUserPaginated =
        genForListPostgresqlDbUserPaginated();

    private static HttpRequestDef<ListPostgresqlDbUserPaginatedRequest, ListPostgresqlDbUserPaginatedResponse> genForListPostgresqlDbUserPaginated() {
        // basic
        HttpRequestDef.Builder<ListPostgresqlDbUserPaginatedRequest, ListPostgresqlDbUserPaginatedResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ListPostgresqlDbUserPaginatedRequest.class,
                    ListPostgresqlDbUserPaginatedResponse.class)
                .withName("ListPostgresqlDbUserPaginated")
                .withUri("/v3/{project_id}/instances/{instance_id}/db_user/detail")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListPostgresqlDbUserPaginatedRequest::getInstanceId,
                ListPostgresqlDbUserPaginatedRequest::setInstanceId));
        builder.<Integer>withRequestField("page",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListPostgresqlDbUserPaginatedRequest::getPage,
                ListPostgresqlDbUserPaginatedRequest::setPage));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListPostgresqlDbUserPaginatedRequest::getLimit,
                ListPostgresqlDbUserPaginatedRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListPostgresqlDbUserPaginatedRequest::getXLanguage,
                ListPostgresqlDbUserPaginatedRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListPostgresqlExtensionRequest, ListPostgresqlExtensionResponse> listPostgresqlExtension =
        genForListPostgresqlExtension();

    private static HttpRequestDef<ListPostgresqlExtensionRequest, ListPostgresqlExtensionResponse> genForListPostgresqlExtension() {
        // basic
        HttpRequestDef.Builder<ListPostgresqlExtensionRequest, ListPostgresqlExtensionResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListPostgresqlExtensionRequest.class, ListPostgresqlExtensionResponse.class)
            .withName("ListPostgresqlExtension")
            .withUri("/v3/{project_id}/instances/{instance_id}/extensions")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListPostgresqlExtensionRequest::getInstanceId,
                ListPostgresqlExtensionRequest::setInstanceId));
        builder.<String>withRequestField("database_name",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListPostgresqlExtensionRequest::getDatabaseName,
                ListPostgresqlExtensionRequest::setDatabaseName));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListPostgresqlExtensionRequest::getOffset,
                ListPostgresqlExtensionRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListPostgresqlExtensionRequest::getLimit, ListPostgresqlExtensionRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListPostgresqlExtensionRequest::getXLanguage,
                ListPostgresqlExtensionRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<RevokePostgresqlDbPrivilegeRequest, RevokePostgresqlDbPrivilegeResponse> revokePostgresqlDbPrivilege =
        genForRevokePostgresqlDbPrivilege();

    private static HttpRequestDef<RevokePostgresqlDbPrivilegeRequest, RevokePostgresqlDbPrivilegeResponse> genForRevokePostgresqlDbPrivilege() {
        // basic
        HttpRequestDef.Builder<RevokePostgresqlDbPrivilegeRequest, RevokePostgresqlDbPrivilegeResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.DELETE,
                    RevokePostgresqlDbPrivilegeRequest.class,
                    RevokePostgresqlDbPrivilegeResponse.class)
                .withName("RevokePostgresqlDbPrivilege")
                .withUri("/v3/{project_id}/instances/{instance_id}/db_privilege")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(RevokePostgresqlDbPrivilegeRequest::getInstanceId,
                RevokePostgresqlDbPrivilegeRequest::setInstanceId));
        builder.<RevokePostgresqlDbPrivilegeRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(RevokePostgresqlDbPrivilegeRequestBody.class),
            f -> f.withMarshaller(RevokePostgresqlDbPrivilegeRequest::getBody,
                RevokePostgresqlDbPrivilegeRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<SearchQueryScaleComputeFlavorsRequest, SearchQueryScaleComputeFlavorsResponse> searchQueryScaleComputeFlavors =
        genForSearchQueryScaleComputeFlavors();

    private static HttpRequestDef<SearchQueryScaleComputeFlavorsRequest, SearchQueryScaleComputeFlavorsResponse> genForSearchQueryScaleComputeFlavors() {
        // basic
        HttpRequestDef.Builder<SearchQueryScaleComputeFlavorsRequest, SearchQueryScaleComputeFlavorsResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    SearchQueryScaleComputeFlavorsRequest.class,
                    SearchQueryScaleComputeFlavorsResponse.class)
                .withName("SearchQueryScaleComputeFlavors")
                .withUri("/v3.1/{project_id}/instances/{instance_id}/proxy/scale/flavors")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SearchQueryScaleComputeFlavorsRequest::getInstanceId,
                SearchQueryScaleComputeFlavorsRequest::setInstanceId));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(SearchQueryScaleComputeFlavorsRequest::getOffset,
                SearchQueryScaleComputeFlavorsRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(SearchQueryScaleComputeFlavorsRequest::getLimit,
                SearchQueryScaleComputeFlavorsRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SearchQueryScaleComputeFlavorsRequest::getXLanguage,
                SearchQueryScaleComputeFlavorsRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<SearchQueryScaleFlavorsRequest, SearchQueryScaleFlavorsResponse> searchQueryScaleFlavors =
        genForSearchQueryScaleFlavors();

    private static HttpRequestDef<SearchQueryScaleFlavorsRequest, SearchQueryScaleFlavorsResponse> genForSearchQueryScaleFlavors() {
        // basic
        HttpRequestDef.Builder<SearchQueryScaleFlavorsRequest, SearchQueryScaleFlavorsResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, SearchQueryScaleFlavorsRequest.class, SearchQueryScaleFlavorsResponse.class)
            .withName("SearchQueryScaleFlavors")
            .withUri("/v3/{project_id}/instances/{instance_id}/proxy/scale/flavors")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SearchQueryScaleFlavorsRequest::getInstanceId,
                SearchQueryScaleFlavorsRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SearchQueryScaleFlavorsRequest::getXLanguage,
                SearchQueryScaleFlavorsRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<SetDatabaseUserPrivilegeRequest, SetDatabaseUserPrivilegeResponse> setDatabaseUserPrivilege =
        genForSetDatabaseUserPrivilege();

    private static HttpRequestDef<SetDatabaseUserPrivilegeRequest, SetDatabaseUserPrivilegeResponse> genForSetDatabaseUserPrivilege() {
        // basic
        HttpRequestDef.Builder<SetDatabaseUserPrivilegeRequest, SetDatabaseUserPrivilegeResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST, SetDatabaseUserPrivilegeRequest.class, SetDatabaseUserPrivilegeResponse.class)
                .withName("SetDatabaseUserPrivilege")
                .withUri("/v3/{project_id}/instances/{instance_id}/user-privilege")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetDatabaseUserPrivilegeRequest::getInstanceId,
                SetDatabaseUserPrivilegeRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetDatabaseUserPrivilegeRequest::getXLanguage,
                SetDatabaseUserPrivilegeRequest::setXLanguage));
        builder.<SetDatabaseUserPrivilegeReqV3>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(SetDatabaseUserPrivilegeReqV3.class),
            f -> f.withMarshaller(SetDatabaseUserPrivilegeRequest::getBody, SetDatabaseUserPrivilegeRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<SetPostgresqlDbUserPwdRequest, SetPostgresqlDbUserPwdResponse> setPostgresqlDbUserPwd =
        genForSetPostgresqlDbUserPwd();

    private static HttpRequestDef<SetPostgresqlDbUserPwdRequest, SetPostgresqlDbUserPwdResponse> genForSetPostgresqlDbUserPwd() {
        // basic
        HttpRequestDef.Builder<SetPostgresqlDbUserPwdRequest, SetPostgresqlDbUserPwdResponse> builder = HttpRequestDef
            .builder(HttpMethod.POST, SetPostgresqlDbUserPwdRequest.class, SetPostgresqlDbUserPwdResponse.class)
            .withName("SetPostgresqlDbUserPwd")
            .withUri("/v3/{project_id}/instances/{instance_id}/db_user/resetpwd")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetPostgresqlDbUserPwdRequest::getInstanceId,
                SetPostgresqlDbUserPwdRequest::setInstanceId));
        builder.<SetPostgresqlDbUserPwdRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(SetPostgresqlDbUserPwdRequest.XLanguageEnum.class),
            f -> f.withMarshaller(SetPostgresqlDbUserPwdRequest::getXLanguage,
                SetPostgresqlDbUserPwdRequest::setXLanguage));
        builder.<DbUserPwdRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(DbUserPwdRequest.class),
            f -> f.withMarshaller(SetPostgresqlDbUserPwdRequest::getBody, SetPostgresqlDbUserPwdRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowInformationAboutDatabaseProxyRequest, ShowInformationAboutDatabaseProxyResponse> showInformationAboutDatabaseProxy =
        genForShowInformationAboutDatabaseProxy();

    private static HttpRequestDef<ShowInformationAboutDatabaseProxyRequest, ShowInformationAboutDatabaseProxyResponse> genForShowInformationAboutDatabaseProxy() {
        // basic
        HttpRequestDef.Builder<ShowInformationAboutDatabaseProxyRequest, ShowInformationAboutDatabaseProxyResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ShowInformationAboutDatabaseProxyRequest.class,
                    ShowInformationAboutDatabaseProxyResponse.class)
                .withName("ShowInformationAboutDatabaseProxy")
                .withUri("/v3/{project_id}/instances/{instance_id}/proxy")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowInformationAboutDatabaseProxyRequest::getInstanceId,
                ShowInformationAboutDatabaseProxyRequest::setInstanceId));
        builder.<ShowInformationAboutDatabaseProxyRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ShowInformationAboutDatabaseProxyRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ShowInformationAboutDatabaseProxyRequest::getXLanguage,
                ShowInformationAboutDatabaseProxyRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowPostgresqlParamValueRequest, ShowPostgresqlParamValueResponse> showPostgresqlParamValue =
        genForShowPostgresqlParamValue();

    private static HttpRequestDef<ShowPostgresqlParamValueRequest, ShowPostgresqlParamValueResponse> genForShowPostgresqlParamValue() {
        // basic
        HttpRequestDef.Builder<ShowPostgresqlParamValueRequest, ShowPostgresqlParamValueResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET, ShowPostgresqlParamValueRequest.class, ShowPostgresqlParamValueResponse.class)
                .withName("ShowPostgresqlParamValue")
                .withUri("/v3/{project_id}/instances/{instance_id}/parameter/{name}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowPostgresqlParamValueRequest::getInstanceId,
                ShowPostgresqlParamValueRequest::setInstanceId));
        builder.<String>withRequestField("name",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowPostgresqlParamValueRequest::getName, ShowPostgresqlParamValueRequest::setName));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowPostgresqlParamValueRequest::getXLanguage,
                ShowPostgresqlParamValueRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowRecoveryTimeWindowRequest, ShowRecoveryTimeWindowResponse> showRecoveryTimeWindow =
        genForShowRecoveryTimeWindow();

    private static HttpRequestDef<ShowRecoveryTimeWindowRequest, ShowRecoveryTimeWindowResponse> genForShowRecoveryTimeWindow() {
        // basic
        HttpRequestDef.Builder<ShowRecoveryTimeWindowRequest, ShowRecoveryTimeWindowResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ShowRecoveryTimeWindowRequest.class, ShowRecoveryTimeWindowResponse.class)
            .withName("ShowRecoveryTimeWindow")
            .withUri("/v3/{project_id}/instances/{instance_id}/recovery-time")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowRecoveryTimeWindowRequest::getInstanceId,
                ShowRecoveryTimeWindowRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowRecoveryTimeWindowRequest::getXLanguage,
                ShowRecoveryTimeWindowRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowReplayDelayStatusRequest, ShowReplayDelayStatusResponse> showReplayDelayStatus =
        genForShowReplayDelayStatus();

    private static HttpRequestDef<ShowReplayDelayStatusRequest, ShowReplayDelayStatusResponse> genForShowReplayDelayStatus() {
        // basic
        HttpRequestDef.Builder<ShowReplayDelayStatusRequest, ShowReplayDelayStatusResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ShowReplayDelayStatusRequest.class, ShowReplayDelayStatusResponse.class)
            .withName("ShowReplayDelayStatus")
            .withUri("/v3/{project_id}/instances/{instance_id}/replay-delay/show")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowReplayDelayStatusRequest::getInstanceId,
                ShowReplayDelayStatusRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowReplayDelayStatusRequest::getXLanguage,
                ShowReplayDelayStatusRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<StartDatabaseProxyRequest, StartDatabaseProxyResponse> startDatabaseProxy =
        genForStartDatabaseProxy();

    private static HttpRequestDef<StartDatabaseProxyRequest, StartDatabaseProxyResponse> genForStartDatabaseProxy() {
        // basic
        HttpRequestDef.Builder<StartDatabaseProxyRequest, StartDatabaseProxyResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, StartDatabaseProxyRequest.class, StartDatabaseProxyResponse.class)
                .withName("StartDatabaseProxy")
                .withUri("/v3/{project_id}/instances/{instance_id}/proxy")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(StartDatabaseProxyRequest::getInstanceId, StartDatabaseProxyRequest::setInstanceId));
        builder.<StartDatabaseProxyRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(StartDatabaseProxyRequest.XLanguageEnum.class),
            f -> f.withMarshaller(StartDatabaseProxyRequest::getXLanguage, StartDatabaseProxyRequest::setXLanguage));
        builder.<OpenProxyRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(OpenProxyRequest.class),
            f -> f.withMarshaller(StartDatabaseProxyRequest::getBody, StartDatabaseProxyRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<StopDatabaseProxyRequest, StopDatabaseProxyResponse> stopDatabaseProxy =
        genForStopDatabaseProxy();

    private static HttpRequestDef<StopDatabaseProxyRequest, StopDatabaseProxyResponse> genForStopDatabaseProxy() {
        // basic
        HttpRequestDef.Builder<StopDatabaseProxyRequest, StopDatabaseProxyResponse> builder =
            HttpRequestDef.builder(HttpMethod.DELETE, StopDatabaseProxyRequest.class, StopDatabaseProxyResponse.class)
                .withName("StopDatabaseProxy")
                .withUri("/v3/{project_id}/instances/{instance_id}/proxy")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(StopDatabaseProxyRequest::getInstanceId, StopDatabaseProxyRequest::setInstanceId));
        builder.<StopDatabaseProxyRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(StopDatabaseProxyRequest.XLanguageEnum.class),
            f -> f.withMarshaller(StopDatabaseProxyRequest::getXLanguage, StopDatabaseProxyRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<SwitchLogReplayRequest, SwitchLogReplayResponse> switchLogReplay =
        genForSwitchLogReplay();

    private static HttpRequestDef<SwitchLogReplayRequest, SwitchLogReplayResponse> genForSwitchLogReplay() {
        // basic
        HttpRequestDef.Builder<SwitchLogReplayRequest, SwitchLogReplayResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, SwitchLogReplayRequest.class, SwitchLogReplayResponse.class)
                .withName("SwitchLogReplay")
                .withUri("/v3/{project_id}/instances/{instance_id}/log-replay/update")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SwitchLogReplayRequest::getInstanceId, SwitchLogReplayRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SwitchLogReplayRequest::getXLanguage, SwitchLogReplayRequest::setXLanguage));
        builder.<SwitchLogReplayRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(SwitchLogReplayRequestBody.class),
            f -> f.withMarshaller(SwitchLogReplayRequest::getBody, SwitchLogReplayRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdateDatabaseOwnerRequest, UpdateDatabaseOwnerResponse> updateDatabaseOwner =
        genForUpdateDatabaseOwner();

    private static HttpRequestDef<UpdateDatabaseOwnerRequest, UpdateDatabaseOwnerResponse> genForUpdateDatabaseOwner() {
        // basic
        HttpRequestDef.Builder<UpdateDatabaseOwnerRequest, UpdateDatabaseOwnerResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, UpdateDatabaseOwnerRequest.class, UpdateDatabaseOwnerResponse.class)
                .withName("UpdateDatabaseOwner")
                .withUri("/v3/{project_id}/instances/{instance_id}/database/owner")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateDatabaseOwnerRequest::getInstanceId,
                UpdateDatabaseOwnerRequest::setInstanceId));
        builder.<UpdateDatabaseOwnerRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(UpdateDatabaseOwnerRequestBody.class),
            f -> f.withMarshaller(UpdateDatabaseOwnerRequest::getBody, UpdateDatabaseOwnerRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdateDbUserPrivilegeRequest, UpdateDbUserPrivilegeResponse> updateDbUserPrivilege =
        genForUpdateDbUserPrivilege();

    private static HttpRequestDef<UpdateDbUserPrivilegeRequest, UpdateDbUserPrivilegeResponse> genForUpdateDbUserPrivilege() {
        // basic
        HttpRequestDef.Builder<UpdateDbUserPrivilegeRequest, UpdateDbUserPrivilegeResponse> builder = HttpRequestDef
            .builder(HttpMethod.POST, UpdateDbUserPrivilegeRequest.class, UpdateDbUserPrivilegeResponse.class)
            .withName("UpdateDbUserPrivilege")
            .withUri("/v3/{project_id}/instances/{instance_id}/db-user-privilege")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateDbUserPrivilegeRequest::getInstanceId,
                UpdateDbUserPrivilegeRequest::setInstanceId));
        builder.<DbUserPrivilegeRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(DbUserPrivilegeRequest.class),
            f -> f.withMarshaller(UpdateDbUserPrivilegeRequest::getBody, UpdateDbUserPrivilegeRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdatePostgresqlDatabaseRequest, UpdatePostgresqlDatabaseResponse> updatePostgresqlDatabase =
        genForUpdatePostgresqlDatabase();

    private static HttpRequestDef<UpdatePostgresqlDatabaseRequest, UpdatePostgresqlDatabaseResponse> genForUpdatePostgresqlDatabase() {
        // basic
        HttpRequestDef.Builder<UpdatePostgresqlDatabaseRequest, UpdatePostgresqlDatabaseResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST, UpdatePostgresqlDatabaseRequest.class, UpdatePostgresqlDatabaseResponse.class)
                .withName("UpdatePostgresqlDatabase")
                .withUri("/v3/{project_id}/instances/{instance_id}/database/update")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdatePostgresqlDatabaseRequest::getInstanceId,
                UpdatePostgresqlDatabaseRequest::setInstanceId));
        builder.<UpdatePostgresqlDatabaseRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(UpdatePostgresqlDatabaseRequest.XLanguageEnum.class),
            f -> f.withMarshaller(UpdatePostgresqlDatabaseRequest::getXLanguage,
                UpdatePostgresqlDatabaseRequest::setXLanguage));
        builder.<UpdateDatabaseReq>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpdateDatabaseReq.class),
            f -> f.withMarshaller(UpdatePostgresqlDatabaseRequest::getBody, UpdatePostgresqlDatabaseRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdatePostgresqlDbUserCommentRequest, UpdatePostgresqlDbUserCommentResponse> updatePostgresqlDbUserComment =
        genForUpdatePostgresqlDbUserComment();

    private static HttpRequestDef<UpdatePostgresqlDbUserCommentRequest, UpdatePostgresqlDbUserCommentResponse> genForUpdatePostgresqlDbUserComment() {
        // basic
        HttpRequestDef.Builder<UpdatePostgresqlDbUserCommentRequest, UpdatePostgresqlDbUserCommentResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.PUT,
                    UpdatePostgresqlDbUserCommentRequest.class,
                    UpdatePostgresqlDbUserCommentResponse.class)
                .withName("UpdatePostgresqlDbUserComment")
                .withUri("/v3/{project_id}/instances/{instance_id}/db-users/{user_name}/comment")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdatePostgresqlDbUserCommentRequest::getInstanceId,
                UpdatePostgresqlDbUserCommentRequest::setInstanceId));
        builder.<String>withRequestField("user_name",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdatePostgresqlDbUserCommentRequest::getUserName,
                UpdatePostgresqlDbUserCommentRequest::setUserName));
        builder.<UpdateDbUserReq>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpdateDbUserReq.class),
            f -> f.withMarshaller(UpdatePostgresqlDbUserCommentRequest::getBody,
                UpdatePostgresqlDbUserCommentRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdatePostgresqlExtensionRequest, UpdatePostgresqlExtensionResponse> updatePostgresqlExtension =
        genForUpdatePostgresqlExtension();

    private static HttpRequestDef<UpdatePostgresqlExtensionRequest, UpdatePostgresqlExtensionResponse> genForUpdatePostgresqlExtension() {
        // basic
        HttpRequestDef.Builder<UpdatePostgresqlExtensionRequest, UpdatePostgresqlExtensionResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.PUT,
                    UpdatePostgresqlExtensionRequest.class,
                    UpdatePostgresqlExtensionResponse.class)
                .withName("UpdatePostgresqlExtension")
                .withUri("/v3/{project_id}/instances/{instance_id}/extensions")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdatePostgresqlExtensionRequest::getInstanceId,
                UpdatePostgresqlExtensionRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdatePostgresqlExtensionRequest::getXLanguage,
                UpdatePostgresqlExtensionRequest::setXLanguage));
        builder.<ExtensionRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ExtensionRequest.class),
            f -> f.withMarshaller(UpdatePostgresqlExtensionRequest::getBody,
                UpdatePostgresqlExtensionRequest::setBody));

        // response
        builder.<String>withResponseField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(UpdatePostgresqlExtensionResponse::getBody,
                UpdatePostgresqlExtensionResponse::setBody));

        return builder.build();
    }

    public static final HttpRequestDef<UpdatePostgresqlParameterValueRequest, UpdatePostgresqlParameterValueResponse> updatePostgresqlParameterValue =
        genForUpdatePostgresqlParameterValue();

    private static HttpRequestDef<UpdatePostgresqlParameterValueRequest, UpdatePostgresqlParameterValueResponse> genForUpdatePostgresqlParameterValue() {
        // basic
        HttpRequestDef.Builder<UpdatePostgresqlParameterValueRequest, UpdatePostgresqlParameterValueResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.PUT,
                    UpdatePostgresqlParameterValueRequest.class,
                    UpdatePostgresqlParameterValueResponse.class)
                .withName("UpdatePostgresqlParameterValue")
                .withUri("/v3/{project_id}/instances/{instance_id}/parameter/{name}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdatePostgresqlParameterValueRequest::getInstanceId,
                UpdatePostgresqlParameterValueRequest::setInstanceId));
        builder.<String>withRequestField("name",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdatePostgresqlParameterValueRequest::getName,
                UpdatePostgresqlParameterValueRequest::setName));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdatePostgresqlParameterValueRequest::getXLanguage,
                UpdatePostgresqlParameterValueRequest::setXLanguage));
        builder.<ModifyParamRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ModifyParamRequest.class),
            f -> f.withMarshaller(UpdatePostgresqlParameterValueRequest::getBody,
                UpdatePostgresqlParameterValueRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdateReadWeightRequest, UpdateReadWeightResponse> updateReadWeight =
        genForUpdateReadWeight();

    private static HttpRequestDef<UpdateReadWeightRequest, UpdateReadWeightResponse> genForUpdateReadWeight() {
        // basic
        HttpRequestDef.Builder<UpdateReadWeightRequest, UpdateReadWeightResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, UpdateReadWeightRequest.class, UpdateReadWeightResponse.class)
                .withName("UpdateReadWeight")
                .withUri("/v3/{project_id}/instances/{instance_id}/proxy/weight")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateReadWeightRequest::getInstanceId, UpdateReadWeightRequest::setInstanceId));
        builder.<UpdateReadWeightRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(UpdateReadWeightRequest.XLanguageEnum.class),
            f -> f.withMarshaller(UpdateReadWeightRequest::getXLanguage, UpdateReadWeightRequest::setXLanguage));
        builder.<ModifyProxyWeightRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ModifyProxyWeightRequest.class),
            f -> f.withMarshaller(UpdateReadWeightRequest::getBody, UpdateReadWeightRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreateIntelligentKillSessionRequest, CreateIntelligentKillSessionResponse> createIntelligentKillSession =
        genForCreateIntelligentKillSession();

    private static HttpRequestDef<CreateIntelligentKillSessionRequest, CreateIntelligentKillSessionResponse> genForCreateIntelligentKillSession() {
        // basic
        HttpRequestDef.Builder<CreateIntelligentKillSessionRequest, CreateIntelligentKillSessionResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.PUT,
                    CreateIntelligentKillSessionRequest.class,
                    CreateIntelligentKillSessionResponse.class)
                .withName("CreateIntelligentKillSession")
                .withUri("/v3/{project_id}/instances/{instance_id}/ops/intelligent-kill-session")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreateIntelligentKillSessionRequest::getInstanceId,
                CreateIntelligentKillSessionRequest::setInstanceId));
        builder.<IntelligentKillSessionReq>withRequestField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(IntelligentKillSessionReq.class),
            f -> f.withMarshaller(CreateIntelligentKillSessionRequest::getBody,
                CreateIntelligentKillSessionRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<GetInstancesNoIndexTablesRequest, GetInstancesNoIndexTablesResponse> getInstancesNoIndexTables =
        genForGetInstancesNoIndexTables();

    private static HttpRequestDef<GetInstancesNoIndexTablesRequest, GetInstancesNoIndexTablesResponse> genForGetInstancesNoIndexTables() {
        // basic
        HttpRequestDef.Builder<GetInstancesNoIndexTablesRequest, GetInstancesNoIndexTablesResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    GetInstancesNoIndexTablesRequest.class,
                    GetInstancesNoIndexTablesResponse.class)
                .withName("GetInstancesNoIndexTables")
                .withUri("/v3/{project_id}/instances/{instance_id}/no-index-tables")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(GetInstancesNoIndexTablesRequest::getInstanceId,
                GetInstancesNoIndexTablesRequest::setInstanceId));
        builder.<Boolean>withRequestField("newest",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Boolean.class),
            f -> f.withMarshaller(GetInstancesNoIndexTablesRequest::getNewest,
                GetInstancesNoIndexTablesRequest::setNewest));
        builder.<String>withRequestField("table_type",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(GetInstancesNoIndexTablesRequest::getTableType,
                GetInstancesNoIndexTablesRequest::setTableType));
        builder.<String>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(GetInstancesNoIndexTablesRequest::getOffset,
                GetInstancesNoIndexTablesRequest::setOffset));
        builder.<String>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(GetInstancesNoIndexTablesRequest::getLimit,
                GetInstancesNoIndexTablesRequest::setLimit));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<GetInstancesOpsResourceUsageRequest, GetInstancesOpsResourceUsageResponse> getInstancesOpsResourceUsage =
        genForGetInstancesOpsResourceUsage();

    private static HttpRequestDef<GetInstancesOpsResourceUsageRequest, GetInstancesOpsResourceUsageResponse> genForGetInstancesOpsResourceUsage() {
        // basic
        HttpRequestDef.Builder<GetInstancesOpsResourceUsageRequest, GetInstancesOpsResourceUsageResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    GetInstancesOpsResourceUsageRequest.class,
                    GetInstancesOpsResourceUsageResponse.class)
                .withName("GetInstancesOpsResourceUsage")
                .withUri("/v3/{project_id}/instances/{instance_id}/ops/resource-usage")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(GetInstancesOpsResourceUsageRequest::getInstanceId,
                GetInstancesOpsResourceUsageRequest::setInstanceId));
        builder.<GetInstancesOpsResourceUsageRequest.ResourceTypeEnum>withRequestField("resource_type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(GetInstancesOpsResourceUsageRequest.ResourceTypeEnum.class),
            f -> f.withMarshaller(GetInstancesOpsResourceUsageRequest::getResourceType,
                GetInstancesOpsResourceUsageRequest::setResourceType));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(GetInstancesOpsResourceUsageRequest::getXLanguage,
                GetInstancesOpsResourceUsageRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<QueryAutoSqlLimitingRequest, QueryAutoSqlLimitingResponse> queryAutoSqlLimiting =
        genForQueryAutoSqlLimiting();

    private static HttpRequestDef<QueryAutoSqlLimitingRequest, QueryAutoSqlLimitingResponse> genForQueryAutoSqlLimiting() {
        // basic
        HttpRequestDef.Builder<QueryAutoSqlLimitingRequest, QueryAutoSqlLimitingResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, QueryAutoSqlLimitingRequest.class, QueryAutoSqlLimitingResponse.class)
            .withName("QueryAutoSqlLimiting")
            .withUri("/v3/{project_id}/instances/{instance_id}/ops/auto-sql-limiting")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(QueryAutoSqlLimitingRequest::getInstanceId,
                QueryAutoSqlLimitingRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(QueryAutoSqlLimitingRequest::getXLanguage,
                QueryAutoSqlLimitingRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<RotateAuditLogRequest, RotateAuditLogResponse> rotateAuditLog =
        genForRotateAuditLog();

    private static HttpRequestDef<RotateAuditLogRequest, RotateAuditLogResponse> genForRotateAuditLog() {
        // basic
        HttpRequestDef.Builder<RotateAuditLogRequest, RotateAuditLogResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, RotateAuditLogRequest.class, RotateAuditLogResponse.class)
                .withName("RotateAuditLog")
                .withUri("/v3/{project_id}/instances/{instance_id}/auditlog-rotate")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(RotateAuditLogRequest::getInstanceId, RotateAuditLogRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(RotateAuditLogRequest::getXLanguage, RotateAuditLogRequest::setXLanguage));
        builder.<RotateAuditLogRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(RotateAuditLogRequestBody.class),
            f -> f.withMarshaller(RotateAuditLogRequest::getBody, RotateAuditLogRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowAgencyPolicyRequest, ShowAgencyPolicyResponse> showAgencyPolicy =
        genForShowAgencyPolicy();

    private static HttpRequestDef<ShowAgencyPolicyRequest, ShowAgencyPolicyResponse> genForShowAgencyPolicy() {
        // basic
        HttpRequestDef.Builder<ShowAgencyPolicyRequest, ShowAgencyPolicyResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowAgencyPolicyRequest.class, ShowAgencyPolicyResponse.class)
                .withName("ShowAgencyPolicy")
                .withUri("/v3/{project_id}/agency/{agency_name}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("agency_name",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowAgencyPolicyRequest::getAgencyName, ShowAgencyPolicyRequest::setAgencyName));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowAgencyPolicyRequest::getXLanguage, ShowAgencyPolicyRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowAutoCesAlarmRequest, ShowAutoCesAlarmResponse> showAutoCesAlarm =
        genForShowAutoCesAlarm();

    private static HttpRequestDef<ShowAutoCesAlarmRequest, ShowAutoCesAlarmResponse> genForShowAutoCesAlarm() {
        // basic
        HttpRequestDef.Builder<ShowAutoCesAlarmRequest, ShowAutoCesAlarmResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowAutoCesAlarmRequest.class, ShowAutoCesAlarmResponse.class)
                .withName("ShowAutoCesAlarm")
                .withUri("/v3/{project_id}/auto-ces-alarm")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("engine",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowAutoCesAlarmRequest::getEngine, ShowAutoCesAlarmRequest::setEngine));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowAutoCesAlarmRequest::getXLanguage, ShowAutoCesAlarmRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowDiskSpaceDiagnosisRequest, ShowDiskSpaceDiagnosisResponse> showDiskSpaceDiagnosis =
        genForShowDiskSpaceDiagnosis();

    private static HttpRequestDef<ShowDiskSpaceDiagnosisRequest, ShowDiskSpaceDiagnosisResponse> genForShowDiskSpaceDiagnosis() {
        // basic
        HttpRequestDef.Builder<ShowDiskSpaceDiagnosisRequest, ShowDiskSpaceDiagnosisResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ShowDiskSpaceDiagnosisRequest.class, ShowDiskSpaceDiagnosisResponse.class)
            .withName("ShowDiskSpaceDiagnosis")
            .withUri("/v3/{project_id}/instances/{instance_id}/diagnosis/disk")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowDiskSpaceDiagnosisRequest::getInstanceId,
                ShowDiskSpaceDiagnosisRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowDiskSpaceDiagnosisRequest::getXLanguage,
                ShowDiskSpaceDiagnosisRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowIntelligentKillSessionHistoryRequest, ShowIntelligentKillSessionHistoryResponse> showIntelligentKillSessionHistory =
        genForShowIntelligentKillSessionHistory();

    private static HttpRequestDef<ShowIntelligentKillSessionHistoryRequest, ShowIntelligentKillSessionHistoryResponse> genForShowIntelligentKillSessionHistory() {
        // basic
        HttpRequestDef.Builder<ShowIntelligentKillSessionHistoryRequest, ShowIntelligentKillSessionHistoryResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ShowIntelligentKillSessionHistoryRequest.class,
                    ShowIntelligentKillSessionHistoryResponse.class)
                .withName("ShowIntelligentKillSessionHistory")
                .withUri("/v3/{project_id}/instances/{instance_id}/ops/intelligent-kill-session/history")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowIntelligentKillSessionHistoryRequest::getInstanceId,
                ShowIntelligentKillSessionHistoryRequest::setInstanceId));
        builder.<Long>withRequestField("start_time",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Long.class),
            f -> f.withMarshaller(ShowIntelligentKillSessionHistoryRequest::getStartTime,
                ShowIntelligentKillSessionHistoryRequest::setStartTime));
        builder.<Long>withRequestField("end_time",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Long.class),
            f -> f.withMarshaller(ShowIntelligentKillSessionHistoryRequest::getEndTime,
                ShowIntelligentKillSessionHistoryRequest::setEndTime));
        builder.<Integer>withRequestField("page_num",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ShowIntelligentKillSessionHistoryRequest::getPageNum,
                ShowIntelligentKillSessionHistoryRequest::setPageNum));
        builder.<Integer>withRequestField("page_size",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ShowIntelligentKillSessionHistoryRequest::getPageSize,
                ShowIntelligentKillSessionHistoryRequest::setPageSize));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowIntelligentKillSessionStatisticRequest, ShowIntelligentKillSessionStatisticResponse> showIntelligentKillSessionStatistic =
        genForShowIntelligentKillSessionStatistic();

    private static HttpRequestDef<ShowIntelligentKillSessionStatisticRequest, ShowIntelligentKillSessionStatisticResponse> genForShowIntelligentKillSessionStatistic() {
        // basic
        HttpRequestDef.Builder<ShowIntelligentKillSessionStatisticRequest, ShowIntelligentKillSessionStatisticResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ShowIntelligentKillSessionStatisticRequest.class,
                    ShowIntelligentKillSessionStatisticResponse.class)
                .withName("ShowIntelligentKillSessionStatistic")
                .withUri("/v3/{project_id}/instances/{instance_id}/ops/intelligent-kill-session/statistic")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowIntelligentKillSessionStatisticRequest::getInstanceId,
                ShowIntelligentKillSessionStatisticRequest::setInstanceId));
        builder.<String>withRequestField("node_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowIntelligentKillSessionStatisticRequest::getNodeId,
                ShowIntelligentKillSessionStatisticRequest::setNodeId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowIntelligentKillSessionStatisticRequest::getXLanguage,
                ShowIntelligentKillSessionStatisticRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowSqlDiagnosisRequest, ShowSqlDiagnosisResponse> showSqlDiagnosis =
        genForShowSqlDiagnosis();

    private static HttpRequestDef<ShowSqlDiagnosisRequest, ShowSqlDiagnosisResponse> genForShowSqlDiagnosis() {
        // basic
        HttpRequestDef.Builder<ShowSqlDiagnosisRequest, ShowSqlDiagnosisResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowSqlDiagnosisRequest.class, ShowSqlDiagnosisResponse.class)
                .withName("ShowSqlDiagnosis")
                .withUri("/v3/{project_id}/instances/{instance_id}/diagnosis/sql")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowSqlDiagnosisRequest::getInstanceId, ShowSqlDiagnosisRequest::setInstanceId));
        builder.<String>withRequestField("category",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowSqlDiagnosisRequest::getCategory, ShowSqlDiagnosisRequest::setCategory));
        builder.<String>withRequestField("subcategory",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowSqlDiagnosisRequest::getSubcategory, ShowSqlDiagnosisRequest::setSubcategory));
        builder.<String>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowSqlDiagnosisRequest::getOffset, ShowSqlDiagnosisRequest::setOffset));
        builder.<String>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowSqlDiagnosisRequest::getLimit, ShowSqlDiagnosisRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowSqlDiagnosisRequest::getXLanguage, ShowSqlDiagnosisRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CloseAutoSqlLimitingRequest, CloseAutoSqlLimitingResponse> closeAutoSqlLimiting =
        genForCloseAutoSqlLimiting();

    private static HttpRequestDef<CloseAutoSqlLimitingRequest, CloseAutoSqlLimitingResponse> genForCloseAutoSqlLimiting() {
        // basic
        HttpRequestDef.Builder<CloseAutoSqlLimitingRequest, CloseAutoSqlLimitingResponse> builder = HttpRequestDef
            .builder(HttpMethod.DELETE, CloseAutoSqlLimitingRequest.class, CloseAutoSqlLimitingResponse.class)
            .withName("CloseAutoSqlLimiting")
            .withUri("/v3/{project_id}/instances/{instance_id}/ops/auto-sql-limiting")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CloseAutoSqlLimitingRequest::getInstanceId,
                CloseAutoSqlLimitingRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CloseAutoSqlLimitingRequest::getXLanguage,
                CloseAutoSqlLimitingRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListSqlStatisticsRequest, ListSqlStatisticsResponse> listSqlStatistics =
        genForListSqlStatistics();

    private static HttpRequestDef<ListSqlStatisticsRequest, ListSqlStatisticsResponse> genForListSqlStatistics() {
        // basic
        HttpRequestDef.Builder<ListSqlStatisticsRequest, ListSqlStatisticsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListSqlStatisticsRequest.class, ListSqlStatisticsResponse.class)
                .withName("ListSqlStatistics")
                .withUri("/v3/{project_id}/instances/{instance_id}/sql-statistics")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSqlStatisticsRequest::getInstanceId, ListSqlStatisticsRequest::setInstanceId));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListSqlStatisticsRequest::getOffset, ListSqlStatisticsRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListSqlStatisticsRequest::getLimit, ListSqlStatisticsRequest::setLimit));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<OpenAutoSqlLimitingRequest, OpenAutoSqlLimitingResponse> openAutoSqlLimiting =
        genForOpenAutoSqlLimiting();

    private static HttpRequestDef<OpenAutoSqlLimitingRequest, OpenAutoSqlLimitingResponse> genForOpenAutoSqlLimiting() {
        // basic
        HttpRequestDef.Builder<OpenAutoSqlLimitingRequest, OpenAutoSqlLimitingResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, OpenAutoSqlLimitingRequest.class, OpenAutoSqlLimitingResponse.class)
                .withName("OpenAutoSqlLimiting")
                .withUri("/v3/{project_id}/instances/{instance_id}/ops/auto-sql-limiting")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(OpenAutoSqlLimitingRequest::getInstanceId,
                OpenAutoSqlLimitingRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(OpenAutoSqlLimitingRequest::getXLanguage, OpenAutoSqlLimitingRequest::setXLanguage));
        builder.<UpdateAutoSqlLimitingReq>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpdateAutoSqlLimitingReq.class),
            f -> f.withMarshaller(OpenAutoSqlLimitingRequest::getBody, OpenAutoSqlLimitingRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ResetViewSqlStatisticsRequest, ResetViewSqlStatisticsResponse> resetViewSqlStatistics =
        genForResetViewSqlStatistics();

    private static HttpRequestDef<ResetViewSqlStatisticsRequest, ResetViewSqlStatisticsResponse> genForResetViewSqlStatistics() {
        // basic
        HttpRequestDef.Builder<ResetViewSqlStatisticsRequest, ResetViewSqlStatisticsResponse> builder = HttpRequestDef
            .builder(HttpMethod.POST, ResetViewSqlStatisticsRequest.class, ResetViewSqlStatisticsResponse.class)
            .withName("ResetViewSqlStatistics")
            .withUri("/v3/{project_id}/instances/{instance_id}/sql-statistics/reset")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ResetViewSqlStatisticsRequest::getInstanceId,
                ResetViewSqlStatisticsRequest::setInstanceId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<AllowSqlserverDbUserPrivilegeRequest, AllowSqlserverDbUserPrivilegeResponse> allowSqlserverDbUserPrivilege =
        genForAllowSqlserverDbUserPrivilege();

    private static HttpRequestDef<AllowSqlserverDbUserPrivilegeRequest, AllowSqlserverDbUserPrivilegeResponse> genForAllowSqlserverDbUserPrivilege() {
        // basic
        HttpRequestDef.Builder<AllowSqlserverDbUserPrivilegeRequest, AllowSqlserverDbUserPrivilegeResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST,
                    AllowSqlserverDbUserPrivilegeRequest.class,
                    AllowSqlserverDbUserPrivilegeResponse.class)
                .withName("AllowSqlserverDbUserPrivilege")
                .withUri("/v3/{project_id}/instances/{instance_id}/db_privilege")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(AllowSqlserverDbUserPrivilegeRequest::getInstanceId,
                AllowSqlserverDbUserPrivilegeRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(AllowSqlserverDbUserPrivilegeRequest::getXLanguage,
                AllowSqlserverDbUserPrivilegeRequest::setXLanguage));
        builder.<SqlserverGrantRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(SqlserverGrantRequest.class),
            f -> f.withMarshaller(AllowSqlserverDbUserPrivilegeRequest::getBody,
                AllowSqlserverDbUserPrivilegeRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<BatchAddMsdtcsRequest, BatchAddMsdtcsResponse> batchAddMsdtcs =
        genForBatchAddMsdtcs();

    private static HttpRequestDef<BatchAddMsdtcsRequest, BatchAddMsdtcsResponse> genForBatchAddMsdtcs() {
        // basic
        HttpRequestDef.Builder<BatchAddMsdtcsRequest, BatchAddMsdtcsResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, BatchAddMsdtcsRequest.class, BatchAddMsdtcsResponse.class)
                .withName("BatchAddMsdtcs")
                .withUri("/v3/{project_id}/instances/{instance_id}/msdtc/host")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(BatchAddMsdtcsRequest::getInstanceId, BatchAddMsdtcsRequest::setInstanceId));
        builder.<AddMsdtcRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(AddMsdtcRequestBody.class),
            f -> f.withMarshaller(BatchAddMsdtcsRequest::getBody, BatchAddMsdtcsRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<BatchModifyPublicationRequest, BatchModifyPublicationResponse> batchModifyPublication =
        genForBatchModifyPublication();

    private static HttpRequestDef<BatchModifyPublicationRequest, BatchModifyPublicationResponse> genForBatchModifyPublication() {
        // basic
        HttpRequestDef.Builder<BatchModifyPublicationRequest, BatchModifyPublicationResponse> builder = HttpRequestDef
            .builder(HttpMethod.PUT, BatchModifyPublicationRequest.class, BatchModifyPublicationResponse.class)
            .withName("BatchModifyPublication")
            .withUri("/v3/{project_id}/instances/{instance_id}/replication/publications")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(BatchModifyPublicationRequest::getInstanceId,
                BatchModifyPublicationRequest::setInstanceId));
        builder.<BatchModifyPublicationsRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(BatchModifyPublicationsRequestBody.class),
            f -> f.withMarshaller(BatchModifyPublicationRequest::getBody, BatchModifyPublicationRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<BatchModifySubscriptionRequest, BatchModifySubscriptionResponse> batchModifySubscription =
        genForBatchModifySubscription();

    private static HttpRequestDef<BatchModifySubscriptionRequest, BatchModifySubscriptionResponse> genForBatchModifySubscription() {
        // basic
        HttpRequestDef.Builder<BatchModifySubscriptionRequest, BatchModifySubscriptionResponse> builder = HttpRequestDef
            .builder(HttpMethod.PUT, BatchModifySubscriptionRequest.class, BatchModifySubscriptionResponse.class)
            .withName("BatchModifySubscription")
            .withUri("/v3/{project_id}/instances/{instance_id}/replication/subscriptions")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(BatchModifySubscriptionRequest::getInstanceId,
                BatchModifySubscriptionRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(BatchModifySubscriptionRequest::getXLanguage,
                BatchModifySubscriptionRequest::setXLanguage));
        builder.<ModifySubscriptionsRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ModifySubscriptionsRequestBody.class),
            f -> f.withMarshaller(BatchModifySubscriptionRequest::getBody, BatchModifySubscriptionRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CollectPublicationMonitorRequest, CollectPublicationMonitorResponse> collectPublicationMonitor =
        genForCollectPublicationMonitor();

    private static HttpRequestDef<CollectPublicationMonitorRequest, CollectPublicationMonitorResponse> genForCollectPublicationMonitor() {
        // basic
        HttpRequestDef.Builder<CollectPublicationMonitorRequest, CollectPublicationMonitorResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    CollectPublicationMonitorRequest.class,
                    CollectPublicationMonitorResponse.class)
                .withName("CollectPublicationMonitor")
                .withUri("/v3/{project_id}/instances/{instance_id}/replication/publications/{publication_id}/monitor")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CollectPublicationMonitorRequest::getInstanceId,
                CollectPublicationMonitorRequest::setInstanceId));
        builder.<String>withRequestField("publication_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CollectPublicationMonitorRequest::getPublicationId,
                CollectPublicationMonitorRequest::setPublicationId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CollectPublicationMonitorRequest::getXLanguage,
                CollectPublicationMonitorRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CollectSubscriptionMonitorRequest, CollectSubscriptionMonitorResponse> collectSubscriptionMonitor =
        genForCollectSubscriptionMonitor();

    private static HttpRequestDef<CollectSubscriptionMonitorRequest, CollectSubscriptionMonitorResponse> genForCollectSubscriptionMonitor() {
        // basic
        HttpRequestDef.Builder<CollectSubscriptionMonitorRequest, CollectSubscriptionMonitorResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    CollectSubscriptionMonitorRequest.class,
                    CollectSubscriptionMonitorResponse.class)
                .withName("CollectSubscriptionMonitor")
                .withUri("/v3/{project_id}/instances/{instance_id}/replication/subscriptions/{subscription_id}/monitor")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CollectSubscriptionMonitorRequest::getInstanceId,
                CollectSubscriptionMonitorRequest::setInstanceId));
        builder.<String>withRequestField("subscription_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CollectSubscriptionMonitorRequest::getSubscriptionId,
                CollectSubscriptionMonitorRequest::setSubscriptionId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CollectSubscriptionMonitorRequest::getXLanguage,
                CollectSubscriptionMonitorRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CopyDatabaseRequest, CopyDatabaseResponse> copyDatabase = genForCopyDatabase();

    private static HttpRequestDef<CopyDatabaseRequest, CopyDatabaseResponse> genForCopyDatabase() {
        // basic
        HttpRequestDef.Builder<CopyDatabaseRequest, CopyDatabaseResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, CopyDatabaseRequest.class, CopyDatabaseResponse.class)
                .withName("CopyDatabase")
                .withUri("/v3/{project_id}/instances/{instance_id}/database/procedure")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CopyDatabaseRequest::getInstanceId, CopyDatabaseRequest::setInstanceId));
        builder.<AddCopyDatabaseRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(AddCopyDatabaseRequestBody.class),
            f -> f.withMarshaller(CopyDatabaseRequest::getBody, CopyDatabaseRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreateDistributionRequest, CreateDistributionResponse> createDistribution =
        genForCreateDistribution();

    private static HttpRequestDef<CreateDistributionRequest, CreateDistributionResponse> genForCreateDistribution() {
        // basic
        HttpRequestDef.Builder<CreateDistributionRequest, CreateDistributionResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, CreateDistributionRequest.class, CreateDistributionResponse.class)
                .withName("CreateDistribution")
                .withUri("/v3/{project_id}/instances/{instance_id}/replication/distribution")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreateDistributionRequest::getInstanceId, CreateDistributionRequest::setInstanceId));
        builder.<CreateDistributionRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(CreateDistributionRequestBody.class),
            f -> f.withMarshaller(CreateDistributionRequest::getBody, CreateDistributionRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreateJobScheduleRequest, CreateJobScheduleResponse> createJobSchedule =
        genForCreateJobSchedule();

    private static HttpRequestDef<CreateJobScheduleRequest, CreateJobScheduleResponse> genForCreateJobSchedule() {
        // basic
        HttpRequestDef.Builder<CreateJobScheduleRequest, CreateJobScheduleResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, CreateJobScheduleRequest.class, CreateJobScheduleResponse.class)
                .withName("CreateJobSchedule")
                .withUri("/v3/{project_id}/db-job/schedules")
                .withContentType("application/json");

        // requests
        builder.<CreateJobScheduleRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(CreateJobScheduleRequestBody.class),
            f -> f.withMarshaller(CreateJobScheduleRequest::getBody, CreateJobScheduleRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreatePublicationRequest, CreatePublicationResponse> createPublication =
        genForCreatePublication();

    private static HttpRequestDef<CreatePublicationRequest, CreatePublicationResponse> genForCreatePublication() {
        // basic
        HttpRequestDef.Builder<CreatePublicationRequest, CreatePublicationResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, CreatePublicationRequest.class, CreatePublicationResponse.class)
                .withName("CreatePublication")
                .withUri("/v3/{project_id}/instances/{instance_id}/replication/publications")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreatePublicationRequest::getInstanceId, CreatePublicationRequest::setInstanceId));
        builder.<CreatePublicationsRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(CreatePublicationsRequestBody.class),
            f -> f.withMarshaller(CreatePublicationRequest::getBody, CreatePublicationRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreateSqlserverDatabaseRequest, CreateSqlserverDatabaseResponse> createSqlserverDatabase =
        genForCreateSqlserverDatabase();

    private static HttpRequestDef<CreateSqlserverDatabaseRequest, CreateSqlserverDatabaseResponse> genForCreateSqlserverDatabase() {
        // basic
        HttpRequestDef.Builder<CreateSqlserverDatabaseRequest, CreateSqlserverDatabaseResponse> builder = HttpRequestDef
            .builder(HttpMethod.POST, CreateSqlserverDatabaseRequest.class, CreateSqlserverDatabaseResponse.class)
            .withName("CreateSqlserverDatabase")
            .withUri("/v3/{project_id}/instances/{instance_id}/database")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreateSqlserverDatabaseRequest::getInstanceId,
                CreateSqlserverDatabaseRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreateSqlserverDatabaseRequest::getXLanguage,
                CreateSqlserverDatabaseRequest::setXLanguage));
        builder.<SqlserverDatabaseForCreation>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(SqlserverDatabaseForCreation.class),
            f -> f.withMarshaller(CreateSqlserverDatabaseRequest::getBody, CreateSqlserverDatabaseRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreateSqlserverDbUserRequest, CreateSqlserverDbUserResponse> createSqlserverDbUser =
        genForCreateSqlserverDbUser();

    private static HttpRequestDef<CreateSqlserverDbUserRequest, CreateSqlserverDbUserResponse> genForCreateSqlserverDbUser() {
        // basic
        HttpRequestDef.Builder<CreateSqlserverDbUserRequest, CreateSqlserverDbUserResponse> builder = HttpRequestDef
            .builder(HttpMethod.POST, CreateSqlserverDbUserRequest.class, CreateSqlserverDbUserResponse.class)
            .withName("CreateSqlserverDbUser")
            .withUri("/v3/{project_id}/instances/{instance_id}/db_user")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreateSqlserverDbUserRequest::getInstanceId,
                CreateSqlserverDbUserRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreateSqlserverDbUserRequest::getXLanguage,
                CreateSqlserverDbUserRequest::setXLanguage));
        builder.<SqlserverUserForCreation>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(SqlserverUserForCreation.class),
            f -> f.withMarshaller(CreateSqlserverDbUserRequest::getBody, CreateSqlserverDbUserRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreateSubscriptionRequest, CreateSubscriptionResponse> createSubscription =
        genForCreateSubscription();

    private static HttpRequestDef<CreateSubscriptionRequest, CreateSubscriptionResponse> genForCreateSubscription() {
        // basic
        HttpRequestDef.Builder<CreateSubscriptionRequest, CreateSubscriptionResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, CreateSubscriptionRequest.class, CreateSubscriptionResponse.class)
                .withName("CreateSubscription")
                .withUri("/v3/{project_id}/instances/{instance_id}/replication/subscriptions")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreateSubscriptionRequest::getInstanceId, CreateSubscriptionRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreateSubscriptionRequest::getXLanguage, CreateSubscriptionRequest::setXLanguage));
        builder.<CreateSubscriptionRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(CreateSubscriptionRequestBody.class),
            f -> f.withMarshaller(CreateSubscriptionRequest::getBody, CreateSubscriptionRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeleteDistributionRequest, DeleteDistributionResponse> deleteDistribution =
        genForDeleteDistribution();

    private static HttpRequestDef<DeleteDistributionRequest, DeleteDistributionResponse> genForDeleteDistribution() {
        // basic
        HttpRequestDef.Builder<DeleteDistributionRequest, DeleteDistributionResponse> builder =
            HttpRequestDef.builder(HttpMethod.DELETE, DeleteDistributionRequest.class, DeleteDistributionResponse.class)
                .withName("DeleteDistribution")
                .withUri("/v3/{project_id}/instances/{instance_id}/replication/distribution")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteDistributionRequest::getInstanceId, DeleteDistributionRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteDistributionRequest::getXLanguage, DeleteDistributionRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeleteJobScheduleRequest, DeleteJobScheduleResponse> deleteJobSchedule =
        genForDeleteJobSchedule();

    private static HttpRequestDef<DeleteJobScheduleRequest, DeleteJobScheduleResponse> genForDeleteJobSchedule() {
        // basic
        HttpRequestDef.Builder<DeleteJobScheduleRequest, DeleteJobScheduleResponse> builder =
            HttpRequestDef.builder(HttpMethod.DELETE, DeleteJobScheduleRequest.class, DeleteJobScheduleResponse.class)
                .withName("DeleteJobSchedule")
                .withUri("/v3/{project_id}/db-job/schedules/{schedule_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("schedule_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteJobScheduleRequest::getScheduleId, DeleteJobScheduleRequest::setScheduleId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeleteMsdtcLocalHostRequest, DeleteMsdtcLocalHostResponse> deleteMsdtcLocalHost =
        genForDeleteMsdtcLocalHost();

    private static HttpRequestDef<DeleteMsdtcLocalHostRequest, DeleteMsdtcLocalHostResponse> genForDeleteMsdtcLocalHost() {
        // basic
        HttpRequestDef.Builder<DeleteMsdtcLocalHostRequest, DeleteMsdtcLocalHostResponse> builder = HttpRequestDef
            .builder(HttpMethod.DELETE, DeleteMsdtcLocalHostRequest.class, DeleteMsdtcLocalHostResponse.class)
            .withName("DeleteMsdtcLocalHost")
            .withUri("/v3/{project_id}/instances/{instance_id}/msdtc/host")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteMsdtcLocalHostRequest::getInstanceId,
                DeleteMsdtcLocalHostRequest::setInstanceId));
        builder.<DeleteMsdtcLocalHostRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(DeleteMsdtcLocalHostRequestBody.class),
            f -> f.withMarshaller(DeleteMsdtcLocalHostRequest::getBody, DeleteMsdtcLocalHostRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeletePublicationRequest, DeletePublicationResponse> deletePublication =
        genForDeletePublication();

    private static HttpRequestDef<DeletePublicationRequest, DeletePublicationResponse> genForDeletePublication() {
        // basic
        HttpRequestDef.Builder<DeletePublicationRequest, DeletePublicationResponse> builder =
            HttpRequestDef.builder(HttpMethod.DELETE, DeletePublicationRequest.class, DeletePublicationResponse.class)
                .withName("DeletePublication")
                .withUri("/v3/{project_id}/instances/{instance_id}/replication/publications")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeletePublicationRequest::getInstanceId, DeletePublicationRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeletePublicationRequest::getXLanguage, DeletePublicationRequest::setXLanguage));
        builder.<DeletePublicationRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(DeletePublicationRequestBody.class),
            f -> f.withMarshaller(DeletePublicationRequest::getBody, DeletePublicationRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeleteSqlserverDatabaseRequest, DeleteSqlserverDatabaseResponse> deleteSqlserverDatabase =
        genForDeleteSqlserverDatabase();

    private static HttpRequestDef<DeleteSqlserverDatabaseRequest, DeleteSqlserverDatabaseResponse> genForDeleteSqlserverDatabase() {
        // basic
        HttpRequestDef.Builder<DeleteSqlserverDatabaseRequest, DeleteSqlserverDatabaseResponse> builder = HttpRequestDef
            .builder(HttpMethod.DELETE, DeleteSqlserverDatabaseRequest.class, DeleteSqlserverDatabaseResponse.class)
            .withName("DeleteSqlserverDatabase")
            .withUri("/v3/{project_id}/instances/{instance_id}/database/{db_name}")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteSqlserverDatabaseRequest::getInstanceId,
                DeleteSqlserverDatabaseRequest::setInstanceId));
        builder.<String>withRequestField("db_name",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteSqlserverDatabaseRequest::getDbName,
                DeleteSqlserverDatabaseRequest::setDbName));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteSqlserverDatabaseRequest::getXLanguage,
                DeleteSqlserverDatabaseRequest::setXLanguage));
        builder.<DropDatabaseV3Req>withRequestField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(DropDatabaseV3Req.class),
            f -> f.withMarshaller(DeleteSqlserverDatabaseRequest::getBody, DeleteSqlserverDatabaseRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeleteSqlserverDatabaseExRequest, DeleteSqlserverDatabaseExResponse> deleteSqlserverDatabaseEx =
        genForDeleteSqlserverDatabaseEx();

    private static HttpRequestDef<DeleteSqlserverDatabaseExRequest, DeleteSqlserverDatabaseExResponse> genForDeleteSqlserverDatabaseEx() {
        // basic
        HttpRequestDef.Builder<DeleteSqlserverDatabaseExRequest, DeleteSqlserverDatabaseExResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.DELETE,
                    DeleteSqlserverDatabaseExRequest.class,
                    DeleteSqlserverDatabaseExResponse.class)
                .withName("DeleteSqlserverDatabaseEx")
                .withUri("/v3.1/{project_id}/instances/{instance_id}/database/{db_name}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteSqlserverDatabaseExRequest::getInstanceId,
                DeleteSqlserverDatabaseExRequest::setInstanceId));
        builder.<String>withRequestField("db_name",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteSqlserverDatabaseExRequest::getDbName,
                DeleteSqlserverDatabaseExRequest::setDbName));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteSqlserverDatabaseExRequest::getXLanguage,
                DeleteSqlserverDatabaseExRequest::setXLanguage));
        builder.<DropDatabaseV3Req>withRequestField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(DropDatabaseV3Req.class),
            f -> f.withMarshaller(DeleteSqlserverDatabaseExRequest::getBody,
                DeleteSqlserverDatabaseExRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeleteSqlserverDbUserRequest, DeleteSqlserverDbUserResponse> deleteSqlserverDbUser =
        genForDeleteSqlserverDbUser();

    private static HttpRequestDef<DeleteSqlserverDbUserRequest, DeleteSqlserverDbUserResponse> genForDeleteSqlserverDbUser() {
        // basic
        HttpRequestDef.Builder<DeleteSqlserverDbUserRequest, DeleteSqlserverDbUserResponse> builder = HttpRequestDef
            .builder(HttpMethod.DELETE, DeleteSqlserverDbUserRequest.class, DeleteSqlserverDbUserResponse.class)
            .withName("DeleteSqlserverDbUser")
            .withUri("/v3/{project_id}/instances/{instance_id}/db_user/{user_name}")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteSqlserverDbUserRequest::getInstanceId,
                DeleteSqlserverDbUserRequest::setInstanceId));
        builder.<String>withRequestField("user_name",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteSqlserverDbUserRequest::getUserName,
                DeleteSqlserverDbUserRequest::setUserName));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteSqlserverDbUserRequest::getXLanguage,
                DeleteSqlserverDbUserRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeleteSubscriptionRequest, DeleteSubscriptionResponse> deleteSubscription =
        genForDeleteSubscription();

    private static HttpRequestDef<DeleteSubscriptionRequest, DeleteSubscriptionResponse> genForDeleteSubscription() {
        // basic
        HttpRequestDef.Builder<DeleteSubscriptionRequest, DeleteSubscriptionResponse> builder =
            HttpRequestDef.builder(HttpMethod.DELETE, DeleteSubscriptionRequest.class, DeleteSubscriptionResponse.class)
                .withName("DeleteSubscription")
                .withUri("/v3/{project_id}/instances/{instance_id}/replication/subscriptions")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteSubscriptionRequest::getInstanceId, DeleteSubscriptionRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteSubscriptionRequest::getXLanguage, DeleteSubscriptionRequest::setXLanguage));
        builder.<DeleteSubscriptionRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(DeleteSubscriptionRequestBody.class),
            f -> f.withMarshaller(DeleteSubscriptionRequest::getBody, DeleteSubscriptionRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListAuthorizedSqlserverDbUsersRequest, ListAuthorizedSqlserverDbUsersResponse> listAuthorizedSqlserverDbUsers =
        genForListAuthorizedSqlserverDbUsers();

    private static HttpRequestDef<ListAuthorizedSqlserverDbUsersRequest, ListAuthorizedSqlserverDbUsersResponse> genForListAuthorizedSqlserverDbUsers() {
        // basic
        HttpRequestDef.Builder<ListAuthorizedSqlserverDbUsersRequest, ListAuthorizedSqlserverDbUsersResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ListAuthorizedSqlserverDbUsersRequest.class,
                    ListAuthorizedSqlserverDbUsersResponse.class)
                .withName("ListAuthorizedSqlserverDbUsers")
                .withUri("/v3/{project_id}/instances/{instance_id}/database/db_user")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListAuthorizedSqlserverDbUsersRequest::getInstanceId,
                ListAuthorizedSqlserverDbUsersRequest::setInstanceId));
        builder.<String>withRequestField("db-name",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListAuthorizedSqlserverDbUsersRequest::getDbName,
                ListAuthorizedSqlserverDbUsersRequest::setDbName));
        builder.<Integer>withRequestField("page",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListAuthorizedSqlserverDbUsersRequest::getPage,
                ListAuthorizedSqlserverDbUsersRequest::setPage));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListAuthorizedSqlserverDbUsersRequest::getLimit,
                ListAuthorizedSqlserverDbUsersRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListAuthorizedSqlserverDbUsersRequest::getXLanguage,
                ListAuthorizedSqlserverDbUsersRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListBusinessPartnersRequest, ListBusinessPartnersResponse> listBusinessPartners =
        genForListBusinessPartners();

    private static HttpRequestDef<ListBusinessPartnersRequest, ListBusinessPartnersResponse> genForListBusinessPartners() {
        // basic
        HttpRequestDef.Builder<ListBusinessPartnersRequest, ListBusinessPartnersResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListBusinessPartnersRequest.class, ListBusinessPartnersResponse.class)
            .withName("ListBusinessPartners")
            .withUri("/v3/{project_id}/business-partners")
            .withContentType("application/json");

        // requests
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListBusinessPartnersRequest::getOffset, ListBusinessPartnersRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListBusinessPartnersRequest::getLimit, ListBusinessPartnersRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListBusinessPartnersRequest::getXLanguage,
                ListBusinessPartnersRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListDbAgentJobHistoryStepsRequest, ListDbAgentJobHistoryStepsResponse> listDbAgentJobHistorySteps =
        genForListDbAgentJobHistorySteps();

    private static HttpRequestDef<ListDbAgentJobHistoryStepsRequest, ListDbAgentJobHistoryStepsResponse> genForListDbAgentJobHistorySteps() {
        // basic
        HttpRequestDef.Builder<ListDbAgentJobHistoryStepsRequest, ListDbAgentJobHistoryStepsResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ListDbAgentJobHistoryStepsRequest.class,
                    ListDbAgentJobHistoryStepsResponse.class)
                .withName("ListDbAgentJobHistorySteps")
                .withUri("/v3/{project_id}/instances/{instance_id}/db-jobs/histories/{history_id}/steps")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDbAgentJobHistoryStepsRequest::getInstanceId,
                ListDbAgentJobHistoryStepsRequest::setInstanceId));
        builder.<String>withRequestField("history_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDbAgentJobHistoryStepsRequest::getHistoryId,
                ListDbAgentJobHistoryStepsRequest::setHistoryId));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListDbAgentJobHistoryStepsRequest::getOffset,
                ListDbAgentJobHistoryStepsRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListDbAgentJobHistoryStepsRequest::getLimit,
                ListDbAgentJobHistoryStepsRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDbAgentJobHistoryStepsRequest::getXLanguage,
                ListDbAgentJobHistoryStepsRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListDbAgentJobHistorysRequest, ListDbAgentJobHistorysResponse> listDbAgentJobHistorys =
        genForListDbAgentJobHistorys();

    private static HttpRequestDef<ListDbAgentJobHistorysRequest, ListDbAgentJobHistorysResponse> genForListDbAgentJobHistorys() {
        // basic
        HttpRequestDef.Builder<ListDbAgentJobHistorysRequest, ListDbAgentJobHistorysResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListDbAgentJobHistorysRequest.class, ListDbAgentJobHistorysResponse.class)
            .withName("ListDbAgentJobHistorys")
            .withUri("/v3/{project_id}/instances/{instance_id}/db-jobs/{job_id}/histories")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDbAgentJobHistorysRequest::getInstanceId,
                ListDbAgentJobHistorysRequest::setInstanceId));
        builder.<String>withRequestField("job_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDbAgentJobHistorysRequest::getJobId, ListDbAgentJobHistorysRequest::setJobId));
        builder.<String>withRequestField("run_status",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDbAgentJobHistorysRequest::getRunStatus,
                ListDbAgentJobHistorysRequest::setRunStatus));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListDbAgentJobHistorysRequest::getOffset, ListDbAgentJobHistorysRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListDbAgentJobHistorysRequest::getLimit, ListDbAgentJobHistorysRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDbAgentJobHistorysRequest::getXLanguage,
                ListDbAgentJobHistorysRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListDbAgentJobsRequest, ListDbAgentJobsResponse> listDbAgentJobs =
        genForListDbAgentJobs();

    private static HttpRequestDef<ListDbAgentJobsRequest, ListDbAgentJobsResponse> genForListDbAgentJobs() {
        // basic
        HttpRequestDef.Builder<ListDbAgentJobsRequest, ListDbAgentJobsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListDbAgentJobsRequest.class, ListDbAgentJobsResponse.class)
                .withName("ListDbAgentJobs")
                .withUri("/v3/{project_id}/instances/{instance_id}/db-jobs")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDbAgentJobsRequest::getInstanceId, ListDbAgentJobsRequest::setInstanceId));
        builder.<String>withRequestField("job_type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDbAgentJobsRequest::getJobType, ListDbAgentJobsRequest::setJobType));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListDbAgentJobsRequest::getOffset, ListDbAgentJobsRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListDbAgentJobsRequest::getLimit, ListDbAgentJobsRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDbAgentJobsRequest::getXLanguage, ListDbAgentJobsRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListDistributionRequest, ListDistributionResponse> listDistribution =
        genForListDistribution();

    private static HttpRequestDef<ListDistributionRequest, ListDistributionResponse> genForListDistribution() {
        // basic
        HttpRequestDef.Builder<ListDistributionRequest, ListDistributionResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListDistributionRequest.class, ListDistributionResponse.class)
                .withName("ListDistribution")
                .withUri("/v3/{project_id}/instances/{instance_id}/replication/distribution")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDistributionRequest::getInstanceId, ListDistributionRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDistributionRequest::getXLanguage, ListDistributionRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListDistributorInstancesRequest, ListDistributorInstancesResponse> listDistributorInstances =
        genForListDistributorInstances();

    private static HttpRequestDef<ListDistributorInstancesRequest, ListDistributorInstancesResponse> genForListDistributorInstances() {
        // basic
        HttpRequestDef.Builder<ListDistributorInstancesRequest, ListDistributorInstancesResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET, ListDistributorInstancesRequest.class, ListDistributorInstancesResponse.class)
                .withName("ListDistributorInstances")
                .withUri("/v3/{project_id}/instances/{instance_id}/replication/distributors")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDistributorInstancesRequest::getInstanceId,
                ListDistributorInstancesRequest::setInstanceId));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListDistributorInstancesRequest::getOffset,
                ListDistributorInstancesRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListDistributorInstancesRequest::getLimit,
                ListDistributorInstancesRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDistributorInstancesRequest::getXLanguage,
                ListDistributorInstancesRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListJobSchedulesRequest, ListJobSchedulesResponse> listJobSchedules =
        genForListJobSchedules();

    private static HttpRequestDef<ListJobSchedulesRequest, ListJobSchedulesResponse> genForListJobSchedules() {
        // basic
        HttpRequestDef.Builder<ListJobSchedulesRequest, ListJobSchedulesResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListJobSchedulesRequest.class, ListJobSchedulesResponse.class)
                .withName("ListJobSchedules")
                .withUri("/v3/{project_id}/db-job/schedules")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("schedule_type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListJobSchedulesRequest::getScheduleType, ListJobSchedulesRequest::setScheduleType));
        builder.<String>withRequestField("schedule_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListJobSchedulesRequest::getScheduleId, ListJobSchedulesRequest::setScheduleId));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListJobSchedulesRequest::getOffset, ListJobSchedulesRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListJobSchedulesRequest::getLimit, ListJobSchedulesRequest::setLimit));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListMarketplaceEngineProductsRequest, ListMarketplaceEngineProductsResponse> listMarketplaceEngineProducts =
        genForListMarketplaceEngineProducts();

    private static HttpRequestDef<ListMarketplaceEngineProductsRequest, ListMarketplaceEngineProductsResponse> genForListMarketplaceEngineProducts() {
        // basic
        HttpRequestDef.Builder<ListMarketplaceEngineProductsRequest, ListMarketplaceEngineProductsResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ListMarketplaceEngineProductsRequest.class,
                    ListMarketplaceEngineProductsResponse.class)
                .withName("ListMarketplaceEngineProducts")
                .withUri("/v3/{project_id}/business-partner/{bp_domain_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("bp_domain_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListMarketplaceEngineProductsRequest::getBpDomainId,
                ListMarketplaceEngineProductsRequest::setBpDomainId));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListMarketplaceEngineProductsRequest::getOffset,
                ListMarketplaceEngineProductsRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListMarketplaceEngineProductsRequest::getLimit,
                ListMarketplaceEngineProductsRequest::setLimit));
        builder.<String>withRequestField("engine_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListMarketplaceEngineProductsRequest::getEngineId,
                ListMarketplaceEngineProductsRequest::setEngineId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListMarketplaceEngineProductsRequest::getXLanguage,
                ListMarketplaceEngineProductsRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListMsdtcHostsRequest, ListMsdtcHostsResponse> listMsdtcHosts =
        genForListMsdtcHosts();

    private static HttpRequestDef<ListMsdtcHostsRequest, ListMsdtcHostsResponse> genForListMsdtcHosts() {
        // basic
        HttpRequestDef.Builder<ListMsdtcHostsRequest, ListMsdtcHostsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListMsdtcHostsRequest.class, ListMsdtcHostsResponse.class)
                .withName("ListMsdtcHosts")
                .withUri("/v3/{project_id}/instances/{instance_id}/msdtc/hosts")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListMsdtcHostsRequest::getInstanceId, ListMsdtcHostsRequest::setInstanceId));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListMsdtcHostsRequest::getOffset, ListMsdtcHostsRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListMsdtcHostsRequest::getLimit, ListMsdtcHostsRequest::setLimit));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListPublicationsRequest, ListPublicationsResponse> listPublications =
        genForListPublications();

    private static HttpRequestDef<ListPublicationsRequest, ListPublicationsResponse> genForListPublications() {
        // basic
        HttpRequestDef.Builder<ListPublicationsRequest, ListPublicationsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListPublicationsRequest.class, ListPublicationsResponse.class)
                .withName("ListPublications")
                .withUri("/v3/{project_id}/instances/{instance_id}/replication/publications")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListPublicationsRequest::getInstanceId, ListPublicationsRequest::setInstanceId));
        builder.<String>withRequestField("publication_name",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListPublicationsRequest::getPublicationName,
                ListPublicationsRequest::setPublicationName));
        builder.<String>withRequestField("publication_db_name",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListPublicationsRequest::getPublicationDbName,
                ListPublicationsRequest::setPublicationDbName));
        builder.<String>withRequestField("subscriber_instance_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListPublicationsRequest::getSubscriberInstanceId,
                ListPublicationsRequest::setSubscriberInstanceId));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListPublicationsRequest::getOffset, ListPublicationsRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListPublicationsRequest::getLimit, ListPublicationsRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListPublicationsRequest::getXLanguage, ListPublicationsRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListPublications4SubscriptionRequest, ListPublications4SubscriptionResponse> listPublications4Subscription =
        genForListPublications4Subscription();

    private static HttpRequestDef<ListPublications4SubscriptionRequest, ListPublications4SubscriptionResponse> genForListPublications4Subscription() {
        // basic
        HttpRequestDef.Builder<ListPublications4SubscriptionRequest, ListPublications4SubscriptionResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST,
                    ListPublications4SubscriptionRequest.class,
                    ListPublications4SubscriptionResponse.class)
                .withName("ListPublications4Subscription")
                .withUri("/v3/{project_id}/instances/{instance_id}/replication/publication-candidates")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListPublications4SubscriptionRequest::getInstanceId,
                ListPublications4SubscriptionRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListPublications4SubscriptionRequest::getXLanguage,
                ListPublications4SubscriptionRequest::setXLanguage));
        builder.<ListPublications4SubscriptionRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ListPublications4SubscriptionRequestBody.class),
            f -> f.withMarshaller(ListPublications4SubscriptionRequest::getBody,
                ListPublications4SubscriptionRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListRemoteDbRequest, ListRemoteDbResponse> listRemoteDb = genForListRemoteDb();

    private static HttpRequestDef<ListRemoteDbRequest, ListRemoteDbResponse> genForListRemoteDb() {
        // basic
        HttpRequestDef.Builder<ListRemoteDbRequest, ListRemoteDbResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, ListRemoteDbRequest.class, ListRemoteDbResponse.class)
                .withName("ListRemoteDb")
                .withUri("/v3/{project_id}/instances/{instance_id}/replication/remote-databases")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListRemoteDbRequest::getInstanceId, ListRemoteDbRequest::setInstanceId));
        builder.<ListRemoteDbRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListRemoteDbRequestBody.class),
            f -> f.withMarshaller(ListRemoteDbRequest::getBody, ListRemoteDbRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListReplicationErrorsRequest, ListReplicationErrorsResponse> listReplicationErrors =
        genForListReplicationErrors();

    private static HttpRequestDef<ListReplicationErrorsRequest, ListReplicationErrorsResponse> genForListReplicationErrors() {
        // basic
        HttpRequestDef.Builder<ListReplicationErrorsRequest, ListReplicationErrorsResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListReplicationErrorsRequest.class, ListReplicationErrorsResponse.class)
            .withName("ListReplicationErrors")
            .withUri("/v3/{project_id}/instances/{instance_id}/replication/errors")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListReplicationErrorsRequest::getInstanceId,
                ListReplicationErrorsRequest::setInstanceId));
        builder.<String>withRequestField("subscription_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListReplicationErrorsRequest::getSubscriptionId,
                ListReplicationErrorsRequest::setSubscriptionId));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListReplicationErrorsRequest::getOffset, ListReplicationErrorsRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListReplicationErrorsRequest::getLimit, ListReplicationErrorsRequest::setLimit));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListReplicationProfilesRequest, ListReplicationProfilesResponse> listReplicationProfiles =
        genForListReplicationProfiles();

    private static HttpRequestDef<ListReplicationProfilesRequest, ListReplicationProfilesResponse> genForListReplicationProfiles() {
        // basic
        HttpRequestDef.Builder<ListReplicationProfilesRequest, ListReplicationProfilesResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListReplicationProfilesRequest.class, ListReplicationProfilesResponse.class)
            .withName("ListReplicationProfiles")
            .withUri("/v3/{project_id}/instances/{instance_id}/replication/profiles")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListReplicationProfilesRequest::getInstanceId,
                ListReplicationProfilesRequest::setInstanceId));
        builder.<String>withRequestField("agent_type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListReplicationProfilesRequest::getAgentType,
                ListReplicationProfilesRequest::setAgentType));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListReplicationProfilesRequest::getOffset,
                ListReplicationProfilesRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListReplicationProfilesRequest::getLimit, ListReplicationProfilesRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListReplicationProfilesRequest::getXLanguage,
                ListReplicationProfilesRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListSqlserverDatabasesRequest, ListSqlserverDatabasesResponse> listSqlserverDatabases =
        genForListSqlserverDatabases();

    private static HttpRequestDef<ListSqlserverDatabasesRequest, ListSqlserverDatabasesResponse> genForListSqlserverDatabases() {
        // basic
        HttpRequestDef.Builder<ListSqlserverDatabasesRequest, ListSqlserverDatabasesResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListSqlserverDatabasesRequest.class, ListSqlserverDatabasesResponse.class)
            .withName("ListSqlserverDatabases")
            .withUri("/v3/{project_id}/instances/{instance_id}/database/detail")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSqlserverDatabasesRequest::getInstanceId,
                ListSqlserverDatabasesRequest::setInstanceId));
        builder.<Integer>withRequestField("page",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListSqlserverDatabasesRequest::getPage, ListSqlserverDatabasesRequest::setPage));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListSqlserverDatabasesRequest::getLimit, ListSqlserverDatabasesRequest::setLimit));
        builder.<String>withRequestField("db-name",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSqlserverDatabasesRequest::getDbName, ListSqlserverDatabasesRequest::setDbName));
        builder.<String>withRequestField("recover_model",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSqlserverDatabasesRequest::getRecoverModel,
                ListSqlserverDatabasesRequest::setRecoverModel));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSqlserverDatabasesRequest::getXLanguage,
                ListSqlserverDatabasesRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListSqlserverDbUsersRequest, ListSqlserverDbUsersResponse> listSqlserverDbUsers =
        genForListSqlserverDbUsers();

    private static HttpRequestDef<ListSqlserverDbUsersRequest, ListSqlserverDbUsersResponse> genForListSqlserverDbUsers() {
        // basic
        HttpRequestDef.Builder<ListSqlserverDbUsersRequest, ListSqlserverDbUsersResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListSqlserverDbUsersRequest.class, ListSqlserverDbUsersResponse.class)
            .withName("ListSqlserverDbUsers")
            .withUri("/v3/{project_id}/instances/{instance_id}/db_user/detail")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSqlserverDbUsersRequest::getInstanceId,
                ListSqlserverDbUsersRequest::setInstanceId));
        builder.<Integer>withRequestField("page",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListSqlserverDbUsersRequest::getPage, ListSqlserverDbUsersRequest::setPage));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListSqlserverDbUsersRequest::getLimit, ListSqlserverDbUsersRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSqlserverDbUsersRequest::getXLanguage,
                ListSqlserverDbUsersRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListSubscriberInstancesRequest, ListSubscriberInstancesResponse> listSubscriberInstances =
        genForListSubscriberInstances();

    private static HttpRequestDef<ListSubscriberInstancesRequest, ListSubscriberInstancesResponse> genForListSubscriberInstances() {
        // basic
        HttpRequestDef.Builder<ListSubscriberInstancesRequest, ListSubscriberInstancesResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListSubscriberInstancesRequest.class, ListSubscriberInstancesResponse.class)
            .withName("ListSubscriberInstances")
            .withUri("/v3/{project_id}/instances/{instance_id}/replication/subscribers")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSubscriberInstancesRequest::getInstanceId,
                ListSubscriberInstancesRequest::setInstanceId));
        builder.<String>withRequestField("subscriber_instance_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSubscriberInstancesRequest::getSubscriberInstanceId,
                ListSubscriberInstancesRequest::setSubscriberInstanceId));
        builder.<String>withRequestField("subscriber_instance_name",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSubscriberInstancesRequest::getSubscriberInstanceName,
                ListSubscriberInstancesRequest::setSubscriberInstanceName));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListSubscriberInstancesRequest::getOffset,
                ListSubscriberInstancesRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListSubscriberInstancesRequest::getLimit, ListSubscriberInstancesRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSubscriberInstancesRequest::getXLanguage,
                ListSubscriberInstancesRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListSubscriptionsRequest, ListSubscriptionsResponse> listSubscriptions =
        genForListSubscriptions();

    private static HttpRequestDef<ListSubscriptionsRequest, ListSubscriptionsResponse> genForListSubscriptions() {
        // basic
        HttpRequestDef.Builder<ListSubscriptionsRequest, ListSubscriptionsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListSubscriptionsRequest.class, ListSubscriptionsResponse.class)
                .withName("ListSubscriptions")
                .withUri("/v3/{project_id}/instances/{instance_id}/replication/subscriptions")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSubscriptionsRequest::getInstanceId, ListSubscriptionsRequest::setInstanceId));
        builder.<String>withRequestField("publication_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSubscriptionsRequest::getPublicationId,
                ListSubscriptionsRequest::setPublicationId));
        builder.<Boolean>withRequestField("is_cloud",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Boolean.class),
            f -> f.withMarshaller(ListSubscriptionsRequest::getIsCloud, ListSubscriptionsRequest::setIsCloud));
        builder.<String>withRequestField("publication_name",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSubscriptionsRequest::getPublicationName,
                ListSubscriptionsRequest::setPublicationName));
        builder.<String>withRequestField("subscription_db_name",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSubscriptionsRequest::getSubscriptionDbName,
                ListSubscriptionsRequest::setSubscriptionDbName));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListSubscriptionsRequest::getOffset, ListSubscriptionsRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListSubscriptionsRequest::getLimit, ListSubscriptionsRequest::setLimit));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSubscriptionsRequest::getXLanguage, ListSubscriptionsRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ModifyCollationRequest, ModifyCollationResponse> modifyCollation =
        genForModifyCollation();

    private static HttpRequestDef<ModifyCollationRequest, ModifyCollationResponse> genForModifyCollation() {
        // basic
        HttpRequestDef.Builder<ModifyCollationRequest, ModifyCollationResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, ModifyCollationRequest.class, ModifyCollationResponse.class)
                .withName("ModifyCollation")
                .withUri("/v3/{project_id}/instances/{instance_id}/collations")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ModifyCollationRequest::getInstanceId, ModifyCollationRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ModifyCollationRequest::getXLanguage, ModifyCollationRequest::setXLanguage));
        builder.<ModifyCollationRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ModifyCollationRequestBody.class),
            f -> f.withMarshaller(ModifyCollationRequest::getBody, ModifyCollationRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ModifyDbAgentJobRequest, ModifyDbAgentJobResponse> modifyDbAgentJob =
        genForModifyDbAgentJob();

    private static HttpRequestDef<ModifyDbAgentJobRequest, ModifyDbAgentJobResponse> genForModifyDbAgentJob() {
        // basic
        HttpRequestDef.Builder<ModifyDbAgentJobRequest, ModifyDbAgentJobResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, ModifyDbAgentJobRequest.class, ModifyDbAgentJobResponse.class)
                .withName("ModifyDbAgentJob")
                .withUri("/v3/{project_id}/instances/{instance_id}/db-jobs/{job_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ModifyDbAgentJobRequest::getInstanceId, ModifyDbAgentJobRequest::setInstanceId));
        builder.<String>withRequestField("job_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ModifyDbAgentJobRequest::getJobId, ModifyDbAgentJobRequest::setJobId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ModifyDbAgentJobRequest::getXLanguage, ModifyDbAgentJobRequest::setXLanguage));
        builder.<ModifyDbAgentJobRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ModifyDbAgentJobRequestBody.class),
            f -> f.withMarshaller(ModifyDbAgentJobRequest::getBody, ModifyDbAgentJobRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ModifyJobScheduleRequest, ModifyJobScheduleResponse> modifyJobSchedule =
        genForModifyJobSchedule();

    private static HttpRequestDef<ModifyJobScheduleRequest, ModifyJobScheduleResponse> genForModifyJobSchedule() {
        // basic
        HttpRequestDef.Builder<ModifyJobScheduleRequest, ModifyJobScheduleResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, ModifyJobScheduleRequest.class, ModifyJobScheduleResponse.class)
                .withName("ModifyJobSchedule")
                .withUri("/v3/{project_id}/db-job/schedules/{schedule_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("schedule_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ModifyJobScheduleRequest::getScheduleId, ModifyJobScheduleRequest::setScheduleId));
        builder.<ModifyJobScheduleRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ModifyJobScheduleRequestBody.class),
            f -> f.withMarshaller(ModifyJobScheduleRequest::getBody, ModifyJobScheduleRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ModifyPublicationRequest, ModifyPublicationResponse> modifyPublication =
        genForModifyPublication();

    private static HttpRequestDef<ModifyPublicationRequest, ModifyPublicationResponse> genForModifyPublication() {
        // basic
        HttpRequestDef.Builder<ModifyPublicationRequest, ModifyPublicationResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, ModifyPublicationRequest.class, ModifyPublicationResponse.class)
                .withName("ModifyPublication")
                .withUri("/v3/{project_id}/instances/{instance_id}/replication/publications/{publication_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ModifyPublicationRequest::getInstanceId, ModifyPublicationRequest::setInstanceId));
        builder.<String>withRequestField("publication_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ModifyPublicationRequest::getPublicationId,
                ModifyPublicationRequest::setPublicationId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ModifyPublicationRequest::getXLanguage, ModifyPublicationRequest::setXLanguage));
        builder.<ModifyPublicationsRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ModifyPublicationsRequestBody.class),
            f -> f.withMarshaller(ModifyPublicationRequest::getBody, ModifyPublicationRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<RefreshPublicationSnapshotRequest, RefreshPublicationSnapshotResponse> refreshPublicationSnapshot =
        genForRefreshPublicationSnapshot();

    private static HttpRequestDef<RefreshPublicationSnapshotRequest, RefreshPublicationSnapshotResponse> genForRefreshPublicationSnapshot() {
        // basic
        HttpRequestDef.Builder<RefreshPublicationSnapshotRequest, RefreshPublicationSnapshotResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST,
                    RefreshPublicationSnapshotRequest.class,
                    RefreshPublicationSnapshotResponse.class)
                .withName("RefreshPublicationSnapshot")
                .withUri(
                    "/v3/{project_id}/instances/{instance_id}/replication/publications/{publication_id}/reinitialize")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(RefreshPublicationSnapshotRequest::getInstanceId,
                RefreshPublicationSnapshotRequest::setInstanceId));
        builder.<String>withRequestField("publication_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(RefreshPublicationSnapshotRequest::getPublicationId,
                RefreshPublicationSnapshotRequest::setPublicationId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(RefreshPublicationSnapshotRequest::getXLanguage,
                RefreshPublicationSnapshotRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<RefreshSubscriptionRequest, RefreshSubscriptionResponse> refreshSubscription =
        genForRefreshSubscription();

    private static HttpRequestDef<RefreshSubscriptionRequest, RefreshSubscriptionResponse> genForRefreshSubscription() {
        // basic
        HttpRequestDef.Builder<RefreshSubscriptionRequest, RefreshSubscriptionResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, RefreshSubscriptionRequest.class, RefreshSubscriptionResponse.class)
                .withName("RefreshSubscription")
                .withUri(
                    "/v3/{project_id}/instances/{instance_id}/replication/subscriptions/{subscription_id}/reinitialize")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(RefreshSubscriptionRequest::getInstanceId,
                RefreshSubscriptionRequest::setInstanceId));
        builder.<String>withRequestField("subscription_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(RefreshSubscriptionRequest::getSubscriptionId,
                RefreshSubscriptionRequest::setSubscriptionId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(RefreshSubscriptionRequest::getXLanguage, RefreshSubscriptionRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<RestartDbAgentJobRequest, RestartDbAgentJobResponse> restartDbAgentJob =
        genForRestartDbAgentJob();

    private static HttpRequestDef<RestartDbAgentJobRequest, RestartDbAgentJobResponse> genForRestartDbAgentJob() {
        // basic
        HttpRequestDef.Builder<RestartDbAgentJobRequest, RestartDbAgentJobResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, RestartDbAgentJobRequest.class, RestartDbAgentJobResponse.class)
                .withName("RestartDbAgentJob")
                .withUri("/v3/{project_id}/instances/{instance_id}/db-jobs/{job_id}/restart")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(RestartDbAgentJobRequest::getInstanceId, RestartDbAgentJobRequest::setInstanceId));
        builder.<String>withRequestField("job_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(RestartDbAgentJobRequest::getJobId, RestartDbAgentJobRequest::setJobId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(RestartDbAgentJobRequest::getXLanguage, RestartDbAgentJobRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<RevokeSqlserverDbUserPrivilegeRequest, RevokeSqlserverDbUserPrivilegeResponse> revokeSqlserverDbUserPrivilege =
        genForRevokeSqlserverDbUserPrivilege();

    private static HttpRequestDef<RevokeSqlserverDbUserPrivilegeRequest, RevokeSqlserverDbUserPrivilegeResponse> genForRevokeSqlserverDbUserPrivilege() {
        // basic
        HttpRequestDef.Builder<RevokeSqlserverDbUserPrivilegeRequest, RevokeSqlserverDbUserPrivilegeResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.DELETE,
                    RevokeSqlserverDbUserPrivilegeRequest.class,
                    RevokeSqlserverDbUserPrivilegeResponse.class)
                .withName("RevokeSqlserverDbUserPrivilege")
                .withUri("/v3/{project_id}/instances/{instance_id}/db_privilege")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(RevokeSqlserverDbUserPrivilegeRequest::getInstanceId,
                RevokeSqlserverDbUserPrivilegeRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(RevokeSqlserverDbUserPrivilegeRequest::getXLanguage,
                RevokeSqlserverDbUserPrivilegeRequest::setXLanguage));
        builder.<SqlserverRevokeRequest>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(SqlserverRevokeRequest.class),
            f -> f.withMarshaller(RevokeSqlserverDbUserPrivilegeRequest::getBody,
                RevokeSqlserverDbUserPrivilegeRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<SetInstancesDbShrinkRequest, SetInstancesDbShrinkResponse> setInstancesDbShrink =
        genForSetInstancesDbShrink();

    private static HttpRequestDef<SetInstancesDbShrinkRequest, SetInstancesDbShrinkResponse> genForSetInstancesDbShrink() {
        // basic
        HttpRequestDef.Builder<SetInstancesDbShrinkRequest, SetInstancesDbShrinkResponse> builder = HttpRequestDef
            .builder(HttpMethod.POST, SetInstancesDbShrinkRequest.class, SetInstancesDbShrinkResponse.class)
            .withName("SetInstancesDbShrink")
            .withUri("/v3/{project_id}/instances/{instance_id}/db_shrink")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetInstancesDbShrinkRequest::getInstanceId,
                SetInstancesDbShrinkRequest::setInstanceId));
        builder.<UpdateDBShrinkRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpdateDBShrinkRequestBody.class),
            f -> f.withMarshaller(SetInstancesDbShrinkRequest::getBody, SetInstancesDbShrinkRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<SetInstancesNewDbShrinkRequest, SetInstancesNewDbShrinkResponse> setInstancesNewDbShrink =
        genForSetInstancesNewDbShrink();

    private static HttpRequestDef<SetInstancesNewDbShrinkRequest, SetInstancesNewDbShrinkResponse> genForSetInstancesNewDbShrink() {
        // basic
        HttpRequestDef.Builder<SetInstancesNewDbShrinkRequest, SetInstancesNewDbShrinkResponse> builder = HttpRequestDef
            .builder(HttpMethod.POST, SetInstancesNewDbShrinkRequest.class, SetInstancesNewDbShrinkResponse.class)
            .withName("SetInstancesNewDbShrink")
            .withUri("/v3.1/{project_id}/instances/{instance_id}/db-shrink")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SetInstancesNewDbShrinkRequest::getInstanceId,
                SetInstancesNewDbShrinkRequest::setInstanceId));
        builder.<UpdateDBShrinkRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpdateDBShrinkRequestBody.class),
            f -> f.withMarshaller(SetInstancesNewDbShrinkRequest::getBody, SetInstancesNewDbShrinkRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<SwitchDbAgentJobRequest, SwitchDbAgentJobResponse> switchDbAgentJob =
        genForSwitchDbAgentJob();

    private static HttpRequestDef<SwitchDbAgentJobRequest, SwitchDbAgentJobResponse> genForSwitchDbAgentJob() {
        // basic
        HttpRequestDef.Builder<SwitchDbAgentJobRequest, SwitchDbAgentJobResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, SwitchDbAgentJobRequest.class, SwitchDbAgentJobResponse.class)
                .withName("SwitchDbAgentJob")
                .withUri("/v3/{project_id}/instances/{instance_id}/db-jobs/{job_id}/switch")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SwitchDbAgentJobRequest::getInstanceId, SwitchDbAgentJobRequest::setInstanceId));
        builder.<String>withRequestField("job_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SwitchDbAgentJobRequest::getJobId, SwitchDbAgentJobRequest::setJobId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SwitchDbAgentJobRequest::getXLanguage, SwitchDbAgentJobRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<SyncReplicationMetadataRequest, SyncReplicationMetadataResponse> syncReplicationMetadata =
        genForSyncReplicationMetadata();

    private static HttpRequestDef<SyncReplicationMetadataRequest, SyncReplicationMetadataResponse> genForSyncReplicationMetadata() {
        // basic
        HttpRequestDef.Builder<SyncReplicationMetadataRequest, SyncReplicationMetadataResponse> builder = HttpRequestDef
            .builder(HttpMethod.POST, SyncReplicationMetadataRequest.class, SyncReplicationMetadataResponse.class)
            .withName("SyncReplicationMetadata")
            .withUri("/v3/{project_id}/instances/{instance_id}/replication/metadata/sync")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SyncReplicationMetadataRequest::getInstanceId,
                SyncReplicationMetadataRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SyncReplicationMetadataRequest::getXLanguage,
                SyncReplicationMetadataRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdateStatisticsRequest, UpdateStatisticsResponse> updateStatistics =
        genForUpdateStatistics();

    private static HttpRequestDef<UpdateStatisticsRequest, UpdateStatisticsResponse> genForUpdateStatistics() {
        // basic
        HttpRequestDef.Builder<UpdateStatisticsRequest, UpdateStatisticsResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, UpdateStatisticsRequest.class, UpdateStatisticsResponse.class)
                .withName("UpdateStatistics")
                .withUri("/v3/{project_id}/instances/{instance_id}/db-statistics")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateStatisticsRequest::getInstanceId, UpdateStatisticsRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateStatisticsRequest::getXLanguage, UpdateStatisticsRequest::setXLanguage));
        builder.<UpdateStatisticsRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpdateStatisticsRequestBody.class),
            f -> f.withMarshaller(UpdateStatisticsRequest::getBody, UpdateStatisticsRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ValidateInstanceConnectionRequest, ValidateInstanceConnectionResponse> validateInstanceConnection =
        genForValidateInstanceConnection();

    private static HttpRequestDef<ValidateInstanceConnectionRequest, ValidateInstanceConnectionResponse> genForValidateInstanceConnection() {
        // basic
        HttpRequestDef.Builder<ValidateInstanceConnectionRequest, ValidateInstanceConnectionResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST,
                    ValidateInstanceConnectionRequest.class,
                    ValidateInstanceConnectionResponse.class)
                .withName("ValidateInstanceConnection")
                .withUri("/v3/{project_id}/instances/{instance_id}/replication/login-test")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ValidateInstanceConnectionRequest::getInstanceId,
                ValidateInstanceConnectionRequest::setInstanceId));
        builder.<String>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ValidateInstanceConnectionRequest::getXLanguage,
                ValidateInstanceConnectionRequest::setXLanguage));
        builder.<ValidateInstanceConnectionRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ValidateInstanceConnectionRequestBody.class),
            f -> f.withMarshaller(ValidateInstanceConnectionRequest::getBody,
                ValidateInstanceConnectionRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreateSupabaseApplicationRequest, CreateSupabaseApplicationResponse> createSupabaseApplication =
        genForCreateSupabaseApplication();

    private static HttpRequestDef<CreateSupabaseApplicationRequest, CreateSupabaseApplicationResponse> genForCreateSupabaseApplication() {
        // basic
        HttpRequestDef.Builder<CreateSupabaseApplicationRequest, CreateSupabaseApplicationResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST,
                    CreateSupabaseApplicationRequest.class,
                    CreateSupabaseApplicationResponse.class)
                .withName("CreateSupabaseApplication")
                .withUri("/v3/{project_id}/ai-application/supabases")
                .withContentType("application/json");

        // requests
        builder.<CreateSupabaseApplicationRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(CreateSupabaseApplicationRequest.XLanguageEnum.class),
            f -> f.withMarshaller(CreateSupabaseApplicationRequest::getXLanguage,
                CreateSupabaseApplicationRequest::setXLanguage));
        builder.<String>withRequestField("X-Client-Token",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreateSupabaseApplicationRequest::getXClientToken,
                CreateSupabaseApplicationRequest::setXClientToken));
        builder.<CreateSupabaseApplicationRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(CreateSupabaseApplicationRequestBody.class),
            f -> f.withMarshaller(CreateSupabaseApplicationRequest::getBody,
                CreateSupabaseApplicationRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeleteSupabaseApplicationRequest, DeleteSupabaseApplicationResponse> deleteSupabaseApplication =
        genForDeleteSupabaseApplication();

    private static HttpRequestDef<DeleteSupabaseApplicationRequest, DeleteSupabaseApplicationResponse> genForDeleteSupabaseApplication() {
        // basic
        HttpRequestDef.Builder<DeleteSupabaseApplicationRequest, DeleteSupabaseApplicationResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.DELETE,
                    DeleteSupabaseApplicationRequest.class,
                    DeleteSupabaseApplicationResponse.class)
                .withName("DeleteSupabaseApplication")
                .withUri("/v3/{project_id}/ai-application/{application_id}/supabase")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("application_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteSupabaseApplicationRequest::getApplicationId,
                DeleteSupabaseApplicationRequest::setApplicationId));
        builder.<DeleteSupabaseApplicationRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(DeleteSupabaseApplicationRequest.XLanguageEnum.class),
            f -> f.withMarshaller(DeleteSupabaseApplicationRequest::getXLanguage,
                DeleteSupabaseApplicationRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListAiApplicationsRequest, ListAiApplicationsResponse> listAiApplications =
        genForListAiApplications();

    private static HttpRequestDef<ListAiApplicationsRequest, ListAiApplicationsResponse> genForListAiApplications() {
        // basic
        HttpRequestDef.Builder<ListAiApplicationsRequest, ListAiApplicationsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListAiApplicationsRequest.class, ListAiApplicationsResponse.class)
                .withName("ListAiApplications")
                .withUri("/v3/{project_id}/ai-application/applications")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("name",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListAiApplicationsRequest::getName, ListAiApplicationsRequest::setName));
        builder.<String>withRequestField("id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListAiApplicationsRequest::getId, ListAiApplicationsRequest::setId));
        builder.<String>withRequestField("type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListAiApplicationsRequest::getType, ListAiApplicationsRequest::setType));
        builder.<String>withRequestField("mode",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListAiApplicationsRequest::getMode, ListAiApplicationsRequest::setMode));
        builder.<String>withRequestField("status",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListAiApplicationsRequest::getStatus, ListAiApplicationsRequest::setStatus));
        builder.<String>withRequestField("managed_instance_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListAiApplicationsRequest::getManagedInstanceId,
                ListAiApplicationsRequest::setManagedInstanceId));
        builder.<String>withRequestField("managed_instance_name",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListAiApplicationsRequest::getManagedInstanceName,
                ListAiApplicationsRequest::setManagedInstanceName));
        builder.<Boolean>withRequestField("enable_ssl",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Boolean.class),
            f -> f.withMarshaller(ListAiApplicationsRequest::getEnableSsl, ListAiApplicationsRequest::setEnableSsl));
        builder.<String>withRequestField("start_created_time",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListAiApplicationsRequest::getStartCreatedTime,
                ListAiApplicationsRequest::setStartCreatedTime));
        builder.<String>withRequestField("end_created_time",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListAiApplicationsRequest::getEndCreatedTime,
                ListAiApplicationsRequest::setEndCreatedTime));
        builder.<String>withRequestField("sort_key",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListAiApplicationsRequest::getSortKey, ListAiApplicationsRequest::setSortKey));
        builder.<ListAiApplicationsRequest.SortDirEnum>withRequestField("sort_dir",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListAiApplicationsRequest.SortDirEnum.class),
            f -> f.withMarshaller(ListAiApplicationsRequest::getSortDir, ListAiApplicationsRequest::setSortDir));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListAiApplicationsRequest::getOffset, ListAiApplicationsRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListAiApplicationsRequest::getLimit, ListAiApplicationsRequest::setLimit));
        builder.<ListAiApplicationsRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListAiApplicationsRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ListAiApplicationsRequest::getXLanguage, ListAiApplicationsRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListSupabaseApplicationApiKeysRequest, ListSupabaseApplicationApiKeysResponse> listSupabaseApplicationApiKeys =
        genForListSupabaseApplicationApiKeys();

    private static HttpRequestDef<ListSupabaseApplicationApiKeysRequest, ListSupabaseApplicationApiKeysResponse> genForListSupabaseApplicationApiKeys() {
        // basic
        HttpRequestDef.Builder<ListSupabaseApplicationApiKeysRequest, ListSupabaseApplicationApiKeysResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ListSupabaseApplicationApiKeysRequest.class,
                    ListSupabaseApplicationApiKeysResponse.class)
                .withName("ListSupabaseApplicationApiKeys")
                .withUri("/v3/{project_id}/ai-application/{application_id}/supabase/api-keys")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("application_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSupabaseApplicationApiKeysRequest::getApplicationId,
                ListSupabaseApplicationApiKeysRequest::setApplicationId));
        builder.<String>withRequestField("name",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSupabaseApplicationApiKeysRequest::getName,
                ListSupabaseApplicationApiKeysRequest::setName));
        builder.<String>withRequestField("id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSupabaseApplicationApiKeysRequest::getId,
                ListSupabaseApplicationApiKeysRequest::setId));
        builder.<ListSupabaseApplicationApiKeysRequest.StatusEnum>withRequestField("status",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListSupabaseApplicationApiKeysRequest.StatusEnum.class),
            f -> f.withMarshaller(ListSupabaseApplicationApiKeysRequest::getStatus,
                ListSupabaseApplicationApiKeysRequest::setStatus));
        builder.<ListSupabaseApplicationApiKeysRequest.TypeEnum>withRequestField("type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListSupabaseApplicationApiKeysRequest.TypeEnum.class),
            f -> f.withMarshaller(ListSupabaseApplicationApiKeysRequest::getType,
                ListSupabaseApplicationApiKeysRequest::setType));
        builder.<String>withRequestField("start_created_time",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSupabaseApplicationApiKeysRequest::getStartCreatedTime,
                ListSupabaseApplicationApiKeysRequest::setStartCreatedTime));
        builder.<String>withRequestField("end_created_time",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSupabaseApplicationApiKeysRequest::getEndCreatedTime,
                ListSupabaseApplicationApiKeysRequest::setEndCreatedTime));
        builder.<ListSupabaseApplicationApiKeysRequest.SortKeyEnum>withRequestField("sort_key",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListSupabaseApplicationApiKeysRequest.SortKeyEnum.class),
            f -> f.withMarshaller(ListSupabaseApplicationApiKeysRequest::getSortKey,
                ListSupabaseApplicationApiKeysRequest::setSortKey));
        builder.<ListSupabaseApplicationApiKeysRequest.SortDirEnum>withRequestField("sort_dir",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListSupabaseApplicationApiKeysRequest.SortDirEnum.class),
            f -> f.withMarshaller(ListSupabaseApplicationApiKeysRequest::getSortDir,
                ListSupabaseApplicationApiKeysRequest::setSortDir));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListSupabaseApplicationApiKeysRequest::getOffset,
                ListSupabaseApplicationApiKeysRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListSupabaseApplicationApiKeysRequest::getLimit,
                ListSupabaseApplicationApiKeysRequest::setLimit));
        builder.<ListSupabaseApplicationApiKeysRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListSupabaseApplicationApiKeysRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ListSupabaseApplicationApiKeysRequest::getXLanguage,
                ListSupabaseApplicationApiKeysRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListSupabaseApplicationFlavorsRequest, ListSupabaseApplicationFlavorsResponse> listSupabaseApplicationFlavors =
        genForListSupabaseApplicationFlavors();

    private static HttpRequestDef<ListSupabaseApplicationFlavorsRequest, ListSupabaseApplicationFlavorsResponse> genForListSupabaseApplicationFlavors() {
        // basic
        HttpRequestDef.Builder<ListSupabaseApplicationFlavorsRequest, ListSupabaseApplicationFlavorsResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ListSupabaseApplicationFlavorsRequest.class,
                    ListSupabaseApplicationFlavorsResponse.class)
                .withName("ListSupabaseApplicationFlavors")
                .withUri("/v3/{project_id}/ai-application/supabase/flavors")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("version",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSupabaseApplicationFlavorsRequest::getVersion,
                ListSupabaseApplicationFlavorsRequest::setVersion));
        builder.<String>withRequestField("spec_code",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSupabaseApplicationFlavorsRequest::getSpecCode,
                ListSupabaseApplicationFlavorsRequest::setSpecCode));
        builder.<String>withRequestField("az_code",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSupabaseApplicationFlavorsRequest::getAzCode,
                ListSupabaseApplicationFlavorsRequest::setAzCode));
        builder.<Boolean>withRequestField("is_free",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Boolean.class),
            f -> f.withMarshaller(ListSupabaseApplicationFlavorsRequest::getIsFree,
                ListSupabaseApplicationFlavorsRequest::setIsFree));
        builder.<ListSupabaseApplicationFlavorsRequest.ModeEnum>withRequestField("mode",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListSupabaseApplicationFlavorsRequest.ModeEnum.class),
            f -> f.withMarshaller(ListSupabaseApplicationFlavorsRequest::getMode,
                ListSupabaseApplicationFlavorsRequest::setMode));
        builder.<ListSupabaseApplicationFlavorsRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListSupabaseApplicationFlavorsRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ListSupabaseApplicationFlavorsRequest::getXLanguage,
                ListSupabaseApplicationFlavorsRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ModifySupabaseApplicationAuthConfigRequest, ModifySupabaseApplicationAuthConfigResponse> modifySupabaseApplicationAuthConfig =
        genForModifySupabaseApplicationAuthConfig();

    private static HttpRequestDef<ModifySupabaseApplicationAuthConfigRequest, ModifySupabaseApplicationAuthConfigResponse> genForModifySupabaseApplicationAuthConfig() {
        // basic
        HttpRequestDef.Builder<ModifySupabaseApplicationAuthConfigRequest, ModifySupabaseApplicationAuthConfigResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.PUT,
                    ModifySupabaseApplicationAuthConfigRequest.class,
                    ModifySupabaseApplicationAuthConfigResponse.class)
                .withName("ModifySupabaseApplicationAuthConfig")
                .withUri("/v3/{project_id}/ai-application/{application_id}/supabase/auth-config")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("application_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ModifySupabaseApplicationAuthConfigRequest::getApplicationId,
                ModifySupabaseApplicationAuthConfigRequest::setApplicationId));
        builder.<ModifySupabaseApplicationAuthConfigRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ModifySupabaseApplicationAuthConfigRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ModifySupabaseApplicationAuthConfigRequest::getXLanguage,
                ModifySupabaseApplicationAuthConfigRequest::setXLanguage));
        builder.<ModifySupabaseApplicationAuthConfigRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ModifySupabaseApplicationAuthConfigRequestBody.class),
            f -> f.withMarshaller(ModifySupabaseApplicationAuthConfigRequest::getBody,
                ModifySupabaseApplicationAuthConfigRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ModifySupabaseApplicationPasswordRequest, ModifySupabaseApplicationPasswordResponse> modifySupabaseApplicationPassword =
        genForModifySupabaseApplicationPassword();

    private static HttpRequestDef<ModifySupabaseApplicationPasswordRequest, ModifySupabaseApplicationPasswordResponse> genForModifySupabaseApplicationPassword() {
        // basic
        HttpRequestDef.Builder<ModifySupabaseApplicationPasswordRequest, ModifySupabaseApplicationPasswordResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.PUT,
                    ModifySupabaseApplicationPasswordRequest.class,
                    ModifySupabaseApplicationPasswordResponse.class)
                .withName("ModifySupabaseApplicationPassword")
                .withUri("/v3/{project_id}/ai-application/{application_id}/supabase/password")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("application_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ModifySupabaseApplicationPasswordRequest::getApplicationId,
                ModifySupabaseApplicationPasswordRequest::setApplicationId));
        builder.<ModifySupabaseApplicationPasswordRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ModifySupabaseApplicationPasswordRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ModifySupabaseApplicationPasswordRequest::getXLanguage,
                ModifySupabaseApplicationPasswordRequest::setXLanguage));
        builder.<ModifySupabaseApplicationPasswordRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ModifySupabaseApplicationPasswordRequestBody.class),
            f -> f.withMarshaller(ModifySupabaseApplicationPasswordRequest::getBody,
                ModifySupabaseApplicationPasswordRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ModifySupabaseApplicationStorageRequest, ModifySupabaseApplicationStorageResponse> modifySupabaseApplicationStorage =
        genForModifySupabaseApplicationStorage();

    private static HttpRequestDef<ModifySupabaseApplicationStorageRequest, ModifySupabaseApplicationStorageResponse> genForModifySupabaseApplicationStorage() {
        // basic
        HttpRequestDef.Builder<ModifySupabaseApplicationStorageRequest, ModifySupabaseApplicationStorageResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.PUT,
                    ModifySupabaseApplicationStorageRequest.class,
                    ModifySupabaseApplicationStorageResponse.class)
                .withName("ModifySupabaseApplicationStorage")
                .withUri("/v3/{project_id}/ai-application/{application_id}/supabase/storage")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("application_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ModifySupabaseApplicationStorageRequest::getApplicationId,
                ModifySupabaseApplicationStorageRequest::setApplicationId));
        builder.<ModifySupabaseApplicationStorageRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ModifySupabaseApplicationStorageRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ModifySupabaseApplicationStorageRequest::getXLanguage,
                ModifySupabaseApplicationStorageRequest::setXLanguage));
        builder.<ModifySupabaseApplicationStorageRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ModifySupabaseApplicationStorageRequestBody.class),
            f -> f.withMarshaller(ModifySupabaseApplicationStorageRequest::getBody,
                ModifySupabaseApplicationStorageRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ResetSupabaseApplicationApiKeyRequest, ResetSupabaseApplicationApiKeyResponse> resetSupabaseApplicationApiKey =
        genForResetSupabaseApplicationApiKey();

    private static HttpRequestDef<ResetSupabaseApplicationApiKeyRequest, ResetSupabaseApplicationApiKeyResponse> genForResetSupabaseApplicationApiKey() {
        // basic
        HttpRequestDef.Builder<ResetSupabaseApplicationApiKeyRequest, ResetSupabaseApplicationApiKeyResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.PUT,
                    ResetSupabaseApplicationApiKeyRequest.class,
                    ResetSupabaseApplicationApiKeyResponse.class)
                .withName("ResetSupabaseApplicationApiKey")
                .withUri("/v3/{project_id}/ai-application/{application_id}/supabase/api-key/{key_id}/reset")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("application_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ResetSupabaseApplicationApiKeyRequest::getApplicationId,
                ResetSupabaseApplicationApiKeyRequest::setApplicationId));
        builder.<String>withRequestField("key_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ResetSupabaseApplicationApiKeyRequest::getKeyId,
                ResetSupabaseApplicationApiKeyRequest::setKeyId));
        builder.<ResetSupabaseApplicationApiKeyRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ResetSupabaseApplicationApiKeyRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ResetSupabaseApplicationApiKeyRequest::getXLanguage,
                ResetSupabaseApplicationApiKeyRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<RestartSupabaseApplicationRequest, RestartSupabaseApplicationResponse> restartSupabaseApplication =
        genForRestartSupabaseApplication();

    private static HttpRequestDef<RestartSupabaseApplicationRequest, RestartSupabaseApplicationResponse> genForRestartSupabaseApplication() {
        // basic
        HttpRequestDef.Builder<RestartSupabaseApplicationRequest, RestartSupabaseApplicationResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST,
                    RestartSupabaseApplicationRequest.class,
                    RestartSupabaseApplicationResponse.class)
                .withName("RestartSupabaseApplication")
                .withUri("/v3/{project_id}/ai-application/{application_id}/restart")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("application_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(RestartSupabaseApplicationRequest::getApplicationId,
                RestartSupabaseApplicationRequest::setApplicationId));
        builder.<RestartSupabaseApplicationRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(RestartSupabaseApplicationRequest.XLanguageEnum.class),
            f -> f.withMarshaller(RestartSupabaseApplicationRequest::getXLanguage,
                RestartSupabaseApplicationRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowSupabaseApplicationRequest, ShowSupabaseApplicationResponse> showSupabaseApplication =
        genForShowSupabaseApplication();

    private static HttpRequestDef<ShowSupabaseApplicationRequest, ShowSupabaseApplicationResponse> genForShowSupabaseApplication() {
        // basic
        HttpRequestDef.Builder<ShowSupabaseApplicationRequest, ShowSupabaseApplicationResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ShowSupabaseApplicationRequest.class, ShowSupabaseApplicationResponse.class)
            .withName("ShowSupabaseApplication")
            .withUri("/v3/{project_id}/ai-application/{application_id}/supabase")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("application_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowSupabaseApplicationRequest::getApplicationId,
                ShowSupabaseApplicationRequest::setApplicationId));
        builder.<ShowSupabaseApplicationRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ShowSupabaseApplicationRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ShowSupabaseApplicationRequest::getXLanguage,
                ShowSupabaseApplicationRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowSupabaseApplicationApiKeyValueRequest, ShowSupabaseApplicationApiKeyValueResponse> showSupabaseApplicationApiKeyValue =
        genForShowSupabaseApplicationApiKeyValue();

    private static HttpRequestDef<ShowSupabaseApplicationApiKeyValueRequest, ShowSupabaseApplicationApiKeyValueResponse> genForShowSupabaseApplicationApiKeyValue() {
        // basic
        HttpRequestDef.Builder<ShowSupabaseApplicationApiKeyValueRequest, ShowSupabaseApplicationApiKeyValueResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ShowSupabaseApplicationApiKeyValueRequest.class,
                    ShowSupabaseApplicationApiKeyValueResponse.class)
                .withName("ShowSupabaseApplicationApiKeyValue")
                .withUri("/v3/{project_id}/ai-application/{application_id}/supabase/api-key/{key_id}/value")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("application_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowSupabaseApplicationApiKeyValueRequest::getApplicationId,
                ShowSupabaseApplicationApiKeyValueRequest::setApplicationId));
        builder.<String>withRequestField("key_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowSupabaseApplicationApiKeyValueRequest::getKeyId,
                ShowSupabaseApplicationApiKeyValueRequest::setKeyId));
        builder.<ShowSupabaseApplicationApiKeyValueRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ShowSupabaseApplicationApiKeyValueRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ShowSupabaseApplicationApiKeyValueRequest::getXLanguage,
                ShowSupabaseApplicationApiKeyValueRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowSupabaseApplicationAuthConfigRequest, ShowSupabaseApplicationAuthConfigResponse> showSupabaseApplicationAuthConfig =
        genForShowSupabaseApplicationAuthConfig();

    private static HttpRequestDef<ShowSupabaseApplicationAuthConfigRequest, ShowSupabaseApplicationAuthConfigResponse> genForShowSupabaseApplicationAuthConfig() {
        // basic
        HttpRequestDef.Builder<ShowSupabaseApplicationAuthConfigRequest, ShowSupabaseApplicationAuthConfigResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ShowSupabaseApplicationAuthConfigRequest.class,
                    ShowSupabaseApplicationAuthConfigResponse.class)
                .withName("ShowSupabaseApplicationAuthConfig")
                .withUri("/v3/{project_id}/ai-application/{application_id}/supabase/auth-config")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("application_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowSupabaseApplicationAuthConfigRequest::getApplicationId,
                ShowSupabaseApplicationAuthConfigRequest::setApplicationId));
        builder.<ShowSupabaseApplicationAuthConfigRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ShowSupabaseApplicationAuthConfigRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ShowSupabaseApplicationAuthConfigRequest::getXLanguage,
                ShowSupabaseApplicationAuthConfigRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<StartSupabaseApplicationRequest, StartSupabaseApplicationResponse> startSupabaseApplication =
        genForStartSupabaseApplication();

    private static HttpRequestDef<StartSupabaseApplicationRequest, StartSupabaseApplicationResponse> genForStartSupabaseApplication() {
        // basic
        HttpRequestDef.Builder<StartSupabaseApplicationRequest, StartSupabaseApplicationResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST, StartSupabaseApplicationRequest.class, StartSupabaseApplicationResponse.class)
                .withName("StartSupabaseApplication")
                .withUri("/v3/{project_id}/ai-application/{application_id}/start")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("application_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(StartSupabaseApplicationRequest::getApplicationId,
                StartSupabaseApplicationRequest::setApplicationId));
        builder.<StartSupabaseApplicationRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(StartSupabaseApplicationRequest.XLanguageEnum.class),
            f -> f.withMarshaller(StartSupabaseApplicationRequest::getXLanguage,
                StartSupabaseApplicationRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<StopSupabaseApplicationRequest, StopSupabaseApplicationResponse> stopSupabaseApplication =
        genForStopSupabaseApplication();

    private static HttpRequestDef<StopSupabaseApplicationRequest, StopSupabaseApplicationResponse> genForStopSupabaseApplication() {
        // basic
        HttpRequestDef.Builder<StopSupabaseApplicationRequest, StopSupabaseApplicationResponse> builder = HttpRequestDef
            .builder(HttpMethod.POST, StopSupabaseApplicationRequest.class, StopSupabaseApplicationResponse.class)
            .withName("StopSupabaseApplication")
            .withUri("/v3/{project_id}/ai-application/{application_id}/stop")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("application_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(StopSupabaseApplicationRequest::getApplicationId,
                StopSupabaseApplicationRequest::setApplicationId));
        builder.<StopSupabaseApplicationRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(StopSupabaseApplicationRequest.XLanguageEnum.class),
            f -> f.withMarshaller(StopSupabaseApplicationRequest::getXLanguage,
                StopSupabaseApplicationRequest::setXLanguage));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<SwitchSupabaseApplicationEipBindRequest, SwitchSupabaseApplicationEipBindResponse> switchSupabaseApplicationEipBind =
        genForSwitchSupabaseApplicationEipBind();

    private static HttpRequestDef<SwitchSupabaseApplicationEipBindRequest, SwitchSupabaseApplicationEipBindResponse> genForSwitchSupabaseApplicationEipBind() {
        // basic
        HttpRequestDef.Builder<SwitchSupabaseApplicationEipBindRequest, SwitchSupabaseApplicationEipBindResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.PUT,
                    SwitchSupabaseApplicationEipBindRequest.class,
                    SwitchSupabaseApplicationEipBindResponse.class)
                .withName("SwitchSupabaseApplicationEipBind")
                .withUri("/v3/{project_id}/ai-application/{application_id}/supabase/public-eip")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("application_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SwitchSupabaseApplicationEipBindRequest::getApplicationId,
                SwitchSupabaseApplicationEipBindRequest::setApplicationId));
        builder.<SwitchSupabaseApplicationEipBindRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(SwitchSupabaseApplicationEipBindRequest.XLanguageEnum.class),
            f -> f.withMarshaller(SwitchSupabaseApplicationEipBindRequest::getXLanguage,
                SwitchSupabaseApplicationEipBindRequest::setXLanguage));
        builder.<SwitchSupabaseApplicationEipBindRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(SwitchSupabaseApplicationEipBindRequestBody.class),
            f -> f.withMarshaller(SwitchSupabaseApplicationEipBindRequest::getBody,
                SwitchSupabaseApplicationEipBindRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<SwitchSupabaseApplicationSslRequest, SwitchSupabaseApplicationSslResponse> switchSupabaseApplicationSsl =
        genForSwitchSupabaseApplicationSsl();

    private static HttpRequestDef<SwitchSupabaseApplicationSslRequest, SwitchSupabaseApplicationSslResponse> genForSwitchSupabaseApplicationSsl() {
        // basic
        HttpRequestDef.Builder<SwitchSupabaseApplicationSslRequest, SwitchSupabaseApplicationSslResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST,
                    SwitchSupabaseApplicationSslRequest.class,
                    SwitchSupabaseApplicationSslResponse.class)
                .withName("SwitchSupabaseApplicationSsl")
                .withUri("/v3/{project_id}/ai-application/{application_id}/supabase/switch-ssl")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("application_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(SwitchSupabaseApplicationSslRequest::getApplicationId,
                SwitchSupabaseApplicationSslRequest::setApplicationId));
        builder.<SwitchSupabaseApplicationSslRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(SwitchSupabaseApplicationSslRequest.XLanguageEnum.class),
            f -> f.withMarshaller(SwitchSupabaseApplicationSslRequest::getXLanguage,
                SwitchSupabaseApplicationSslRequest::setXLanguage));
        builder.<SwitchSupabaseApplicationSslRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(SwitchSupabaseApplicationSslRequestBody.class),
            f -> f.withMarshaller(SwitchSupabaseApplicationSslRequest::getBody,
                SwitchSupabaseApplicationSslRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<GetAvailableVpcsRequest, GetAvailableVpcsResponse> getAvailableVpcs =
        genForGetAvailableVpcs();

    private static HttpRequestDef<GetAvailableVpcsRequest, GetAvailableVpcsResponse> genForGetAvailableVpcs() {
        // basic
        HttpRequestDef.Builder<GetAvailableVpcsRequest, GetAvailableVpcsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, GetAvailableVpcsRequest.class, GetAvailableVpcsResponse.class)
                .withName("GetAvailableVpcs")
                .withUri("/v3/{project_id}/instances/{instance_id}/available-vpcs")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(GetAvailableVpcsRequest::getInstanceId, GetAvailableVpcsRequest::setInstanceId));
        builder.<String>withRequestField("vpc_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(GetAvailableVpcsRequest::getVpcId, GetAvailableVpcsRequest::setVpcId));
        builder.<String>withRequestField("vpc_name",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(GetAvailableVpcsRequest::getVpcName, GetAvailableVpcsRequest::setVpcName));

        // response

        builder.<String>withResponseField("X-TRACE-ID",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(GetAvailableVpcsResponse::getXTraceId, GetAvailableVpcsResponse::setXTraceId));
        return builder.build();
    }

}
