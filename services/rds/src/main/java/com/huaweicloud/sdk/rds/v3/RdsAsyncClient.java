package com.huaweicloud.sdk.rds.v3;

import com.huaweicloud.sdk.core.ClientBuilder;
import com.huaweicloud.sdk.core.HcClient;
import com.huaweicloud.sdk.core.invoker.AsyncInvoker;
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
import com.huaweicloud.sdk.rds.v3.model.AttachEipRequest;
import com.huaweicloud.sdk.rds.v3.model.AttachEipResponse;
import com.huaweicloud.sdk.rds.v3.model.BatchAddMsdtcsRequest;
import com.huaweicloud.sdk.rds.v3.model.BatchAddMsdtcsResponse;
import com.huaweicloud.sdk.rds.v3.model.BatchDeleteInstanceRequest;
import com.huaweicloud.sdk.rds.v3.model.BatchDeleteInstanceResponse;
import com.huaweicloud.sdk.rds.v3.model.BatchDeleteManualBackupRequest;
import com.huaweicloud.sdk.rds.v3.model.BatchDeleteManualBackupResponse;
import com.huaweicloud.sdk.rds.v3.model.BatchExecuteEventsRequest;
import com.huaweicloud.sdk.rds.v3.model.BatchExecuteEventsResponse;
import com.huaweicloud.sdk.rds.v3.model.BatchModifyPublicationRequest;
import com.huaweicloud.sdk.rds.v3.model.BatchModifyPublicationResponse;
import com.huaweicloud.sdk.rds.v3.model.BatchModifySubscriptionRequest;
import com.huaweicloud.sdk.rds.v3.model.BatchModifySubscriptionResponse;
import com.huaweicloud.sdk.rds.v3.model.BatchResizeFlavorRequest;
import com.huaweicloud.sdk.rds.v3.model.BatchResizeFlavorResponse;
import com.huaweicloud.sdk.rds.v3.model.BatchRestoreDatabaseRequest;
import com.huaweicloud.sdk.rds.v3.model.BatchRestoreDatabaseResponse;
import com.huaweicloud.sdk.rds.v3.model.BatchRestorePostgreSqlTablesRequest;
import com.huaweicloud.sdk.rds.v3.model.BatchRestorePostgreSqlTablesResponse;
import com.huaweicloud.sdk.rds.v3.model.BatchStopInstanceRequest;
import com.huaweicloud.sdk.rds.v3.model.BatchStopInstanceResponse;
import com.huaweicloud.sdk.rds.v3.model.BatchTagAddActionRequest;
import com.huaweicloud.sdk.rds.v3.model.BatchTagAddActionResponse;
import com.huaweicloud.sdk.rds.v3.model.BatchTagDelActionRequest;
import com.huaweicloud.sdk.rds.v3.model.BatchTagDelActionResponse;
import com.huaweicloud.sdk.rds.v3.model.BatchUpgradeInstancesRequest;
import com.huaweicloud.sdk.rds.v3.model.BatchUpgradeInstancesResponse;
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
import com.huaweicloud.sdk.rds.v3.model.CheckInstanceForUpgradeRequest;
import com.huaweicloud.sdk.rds.v3.model.CheckInstanceForUpgradeResponse;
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
import com.huaweicloud.sdk.rds.v3.model.CompareConfigurationResponse;
import com.huaweicloud.sdk.rds.v3.model.CopyConfigurationRequest;
import com.huaweicloud.sdk.rds.v3.model.CopyConfigurationResponse;
import com.huaweicloud.sdk.rds.v3.model.CopyDatabaseRequest;
import com.huaweicloud.sdk.rds.v3.model.CopyDatabaseResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateBinlogMergeRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateBinlogMergeResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateConfigurationRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateConfigurationResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateDatabaseRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateDatabaseResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateDbUserRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateDbUserResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateDiskSpaceDiagnosisRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateDiskSpaceDiagnosisResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateDistributionRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateDistributionResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateDnsNameRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateDnsNameResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateDrsJobTaskRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateDrsJobTaskResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateInstanceIam5Request;
import com.huaweicloud.sdk.rds.v3.model.CreateInstanceIam5Response;
import com.huaweicloud.sdk.rds.v3.model.CreateInstanceRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateInstanceResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateIntelligentKillSessionRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateIntelligentKillSessionResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateJobScheduleRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateJobScheduleResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateManualBackupRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateManualBackupResponse;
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
import com.huaweicloud.sdk.rds.v3.model.CreateRdSforMySqlProxyRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateRdSforMySqlProxyResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateRebuildSlaveRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateRebuildSlaveResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateRestoreInstanceRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateRestoreInstanceResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateSqlLimitRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateSqlLimitResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateSqlserverDatabaseRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateSqlserverDatabaseResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateSqlserverDbUserRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateSqlserverDbUserResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateSubscriptionRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateSubscriptionResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateSupabaseApplicationRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateSupabaseApplicationResponse;
import com.huaweicloud.sdk.rds.v3.model.CreateXelLogDownloadRequest;
import com.huaweicloud.sdk.rds.v3.model.CreateXelLogDownloadResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteBackupSelectionRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteBackupSelectionResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteBinlogMergeRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteBinlogMergeResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteConfigurationRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteConfigurationResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteDatabaseRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteDatabaseResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteDbUserRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteDbUserResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteDisasterRecoveryRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteDisasterRecoveryResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteDistributionRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteDistributionResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteInstanceRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteInstanceResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteJobRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteJobResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteJobScheduleRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteJobScheduleResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteLogLtsConfigsRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteLogLtsConfigsResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteManualBackupRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteManualBackupResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteMsdtcLocalHostRequest;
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
import com.huaweicloud.sdk.rds.v3.model.DeletePublicationResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteRdSforMySqlProxyRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteRdSforMySqlProxyResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteSqlLimitRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteSqlLimitResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteSqlserverDatabaseExRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteSqlserverDatabaseExResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteSqlserverDatabaseRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteSqlserverDatabaseResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteSqlserverDbUserRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteSqlserverDbUserResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteSubscriptionRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteSubscriptionResponse;
import com.huaweicloud.sdk.rds.v3.model.DeleteSupabaseApplicationRequest;
import com.huaweicloud.sdk.rds.v3.model.DeleteSupabaseApplicationResponse;
import com.huaweicloud.sdk.rds.v3.model.DownloadErrorlogRequest;
import com.huaweicloud.sdk.rds.v3.model.DownloadErrorlogResponse;
import com.huaweicloud.sdk.rds.v3.model.DownloadSlowlogRequest;
import com.huaweicloud.sdk.rds.v3.model.DownloadSlowlogResponse;
import com.huaweicloud.sdk.rds.v3.model.EnableConfigurationRequest;
import com.huaweicloud.sdk.rds.v3.model.EnableConfigurationResponse;
import com.huaweicloud.sdk.rds.v3.model.ExecuteOptimizeTableSpaceRequest;
import com.huaweicloud.sdk.rds.v3.model.ExecuteOptimizeTableSpaceResponse;
import com.huaweicloud.sdk.rds.v3.model.ExecutePrivilegeDatabaseUserRoleRequest;
import com.huaweicloud.sdk.rds.v3.model.ExecutePrivilegeDatabaseUserRoleResponse;
import com.huaweicloud.sdk.rds.v3.model.ExecuteRevokeDatabaseUserRoleRequest;
import com.huaweicloud.sdk.rds.v3.model.ExecuteRevokeDatabaseUserRoleResponse;
import com.huaweicloud.sdk.rds.v3.model.GetAvailableVpcsRequest;
import com.huaweicloud.sdk.rds.v3.model.GetAvailableVpcsResponse;
import com.huaweicloud.sdk.rds.v3.model.GetInstancesNoIndexTablesRequest;
import com.huaweicloud.sdk.rds.v3.model.GetInstancesNoIndexTablesResponse;
import com.huaweicloud.sdk.rds.v3.model.GetInstancesOpsMetricNamesRequest;
import com.huaweicloud.sdk.rds.v3.model.GetInstancesOpsMetricNamesResponse;
import com.huaweicloud.sdk.rds.v3.model.GetInstancesOpsResourceUsageRequest;
import com.huaweicloud.sdk.rds.v3.model.GetInstancesOpsResourceUsageResponse;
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
import com.huaweicloud.sdk.rds.v3.model.MigrateFollowerRequest;
import com.huaweicloud.sdk.rds.v3.model.MigrateFollowerResponse;
import com.huaweicloud.sdk.rds.v3.model.ModifyCollationRequest;
import com.huaweicloud.sdk.rds.v3.model.ModifyCollationResponse;
import com.huaweicloud.sdk.rds.v3.model.ModifyDbAgentJobRequest;
import com.huaweicloud.sdk.rds.v3.model.ModifyDbAgentJobResponse;
import com.huaweicloud.sdk.rds.v3.model.ModifyJobScheduleRequest;
import com.huaweicloud.sdk.rds.v3.model.ModifyJobScheduleResponse;
import com.huaweicloud.sdk.rds.v3.model.ModifyNewBackupEncryptRequest;
import com.huaweicloud.sdk.rds.v3.model.ModifyNewBackupEncryptResponse;
import com.huaweicloud.sdk.rds.v3.model.ModifyPostgresqlHbaConfRequest;
import com.huaweicloud.sdk.rds.v3.model.ModifyPostgresqlHbaConfResponse;
import com.huaweicloud.sdk.rds.v3.model.ModifyPublicationRequest;
import com.huaweicloud.sdk.rds.v3.model.ModifyPublicationResponse;
import com.huaweicloud.sdk.rds.v3.model.ModifyRdSforMySqlProxyRouteModeRequest;
import com.huaweicloud.sdk.rds.v3.model.ModifyRdSforMySqlProxyRouteModeResponse;
import com.huaweicloud.sdk.rds.v3.model.ModifySupabaseApplicationAuthConfigRequest;
import com.huaweicloud.sdk.rds.v3.model.ModifySupabaseApplicationAuthConfigResponse;
import com.huaweicloud.sdk.rds.v3.model.ModifySupabaseApplicationPasswordRequest;
import com.huaweicloud.sdk.rds.v3.model.ModifySupabaseApplicationPasswordResponse;
import com.huaweicloud.sdk.rds.v3.model.ModifySupabaseApplicationStorageRequest;
import com.huaweicloud.sdk.rds.v3.model.ModifySupabaseApplicationStorageResponse;
import com.huaweicloud.sdk.rds.v3.model.NotifyReplaceNodeRequest;
import com.huaweicloud.sdk.rds.v3.model.NotifyReplaceNodeResponse;
import com.huaweicloud.sdk.rds.v3.model.OpenAutoSqlLimitingRequest;
import com.huaweicloud.sdk.rds.v3.model.OpenAutoSqlLimitingResponse;
import com.huaweicloud.sdk.rds.v3.model.QueryAutoSqlLimitingRequest;
import com.huaweicloud.sdk.rds.v3.model.QueryAutoSqlLimitingResponse;
import com.huaweicloud.sdk.rds.v3.model.QueryNewBackupEncryptionRequest;
import com.huaweicloud.sdk.rds.v3.model.QueryNewBackupEncryptionResponse;
import com.huaweicloud.sdk.rds.v3.model.RefreshPublicationSnapshotRequest;
import com.huaweicloud.sdk.rds.v3.model.RefreshPublicationSnapshotResponse;
import com.huaweicloud.sdk.rds.v3.model.RefreshSubscriptionRequest;
import com.huaweicloud.sdk.rds.v3.model.RefreshSubscriptionResponse;
import com.huaweicloud.sdk.rds.v3.model.ResetConfigurationRequest;
import com.huaweicloud.sdk.rds.v3.model.ResetConfigurationResponse;
import com.huaweicloud.sdk.rds.v3.model.ResetPwdRequest;
import com.huaweicloud.sdk.rds.v3.model.ResetPwdResponse;
import com.huaweicloud.sdk.rds.v3.model.ResetSupabaseApplicationApiKeyRequest;
import com.huaweicloud.sdk.rds.v3.model.ResetSupabaseApplicationApiKeyResponse;
import com.huaweicloud.sdk.rds.v3.model.ResetViewSqlStatisticsRequest;
import com.huaweicloud.sdk.rds.v3.model.ResetViewSqlStatisticsResponse;
import com.huaweicloud.sdk.rds.v3.model.RestartDbAgentJobRequest;
import com.huaweicloud.sdk.rds.v3.model.RestartDbAgentJobResponse;
import com.huaweicloud.sdk.rds.v3.model.RestartSupabaseApplicationRequest;
import com.huaweicloud.sdk.rds.v3.model.RestartSupabaseApplicationResponse;
import com.huaweicloud.sdk.rds.v3.model.RestoreExistInstanceRequest;
import com.huaweicloud.sdk.rds.v3.model.RestoreExistInstanceResponse;
import com.huaweicloud.sdk.rds.v3.model.RestoreLogReplayDatabaseRequest;
import com.huaweicloud.sdk.rds.v3.model.RestoreLogReplayDatabaseResponse;
import com.huaweicloud.sdk.rds.v3.model.RestoreTablesNewRequest;
import com.huaweicloud.sdk.rds.v3.model.RestoreTablesNewResponse;
import com.huaweicloud.sdk.rds.v3.model.RestoreTablesRequest;
import com.huaweicloud.sdk.rds.v3.model.RestoreTablesResponse;
import com.huaweicloud.sdk.rds.v3.model.RestoreToExistingInstanceRequest;
import com.huaweicloud.sdk.rds.v3.model.RestoreToExistingInstanceResponse;
import com.huaweicloud.sdk.rds.v3.model.RevokePostgresqlDbPrivilegeRequest;
import com.huaweicloud.sdk.rds.v3.model.RevokePostgresqlDbPrivilegeResponse;
import com.huaweicloud.sdk.rds.v3.model.RevokeRequest;
import com.huaweicloud.sdk.rds.v3.model.RevokeResponse;
import com.huaweicloud.sdk.rds.v3.model.RevokeSqlserverDbUserPrivilegeRequest;
import com.huaweicloud.sdk.rds.v3.model.RevokeSqlserverDbUserPrivilegeResponse;
import com.huaweicloud.sdk.rds.v3.model.RotateAuditLogRequest;
import com.huaweicloud.sdk.rds.v3.model.RotateAuditLogResponse;
import com.huaweicloud.sdk.rds.v3.model.SearchQueryScaleComputeFlavorsRequest;
import com.huaweicloud.sdk.rds.v3.model.SearchQueryScaleComputeFlavorsResponse;
import com.huaweicloud.sdk.rds.v3.model.SearchQueryScaleFlavorsRequest;
import com.huaweicloud.sdk.rds.v3.model.SearchQueryScaleFlavorsResponse;
import com.huaweicloud.sdk.rds.v3.model.SetAuditlogPolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.SetAuditlogPolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.SetAutoEnlargePolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.SetAutoEnlargePolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.SetAutoScalingPolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.SetAutoScalingPolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.SetAutoUpgradePolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.SetAutoUpgradePolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.SetBackupPolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.SetBackupPolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.SetBackupRetainPolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.SetBackupRetainPolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.SetBinlogClearPolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.SetBinlogClearPolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.SetDatabaseUserPrivilegeRequest;
import com.huaweicloud.sdk.rds.v3.model.SetDatabaseUserPrivilegeResponse;
import com.huaweicloud.sdk.rds.v3.model.SetDbUserPwdRequest;
import com.huaweicloud.sdk.rds.v3.model.SetDbUserPwdResponse;
import com.huaweicloud.sdk.rds.v3.model.SetInstancesDbShrinkRequest;
import com.huaweicloud.sdk.rds.v3.model.SetInstancesDbShrinkResponse;
import com.huaweicloud.sdk.rds.v3.model.SetInstancesNewDbShrinkRequest;
import com.huaweicloud.sdk.rds.v3.model.SetInstancesNewDbShrinkResponse;
import com.huaweicloud.sdk.rds.v3.model.SetInstancesProxyRestartRequest;
import com.huaweicloud.sdk.rds.v3.model.SetInstancesProxyRestartResponse;
import com.huaweicloud.sdk.rds.v3.model.SetLogLtsConfigsRequest;
import com.huaweicloud.sdk.rds.v3.model.SetLogLtsConfigsResponse;
import com.huaweicloud.sdk.rds.v3.model.SetOffSiteBackupPolicyRequest;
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
import com.huaweicloud.sdk.rds.v3.model.SwitchLogReplayResponse;
import com.huaweicloud.sdk.rds.v3.model.SwitchMySqlProxyEipRequest;
import com.huaweicloud.sdk.rds.v3.model.SwitchMySqlProxyEipResponse;
import com.huaweicloud.sdk.rds.v3.model.SwitchMySqlProxySlowLogRequest;
import com.huaweicloud.sdk.rds.v3.model.SwitchMySqlProxySlowLogResponse;
import com.huaweicloud.sdk.rds.v3.model.SwitchSqlLimitRequest;
import com.huaweicloud.sdk.rds.v3.model.SwitchSqlLimitResponse;
import com.huaweicloud.sdk.rds.v3.model.SwitchSslRequest;
import com.huaweicloud.sdk.rds.v3.model.SwitchSslResponse;
import com.huaweicloud.sdk.rds.v3.model.SwitchSupabaseApplicationEipBindRequest;
import com.huaweicloud.sdk.rds.v3.model.SwitchSupabaseApplicationEipBindResponse;
import com.huaweicloud.sdk.rds.v3.model.SwitchSupabaseApplicationSslRequest;
import com.huaweicloud.sdk.rds.v3.model.SwitchSupabaseApplicationSslResponse;
import com.huaweicloud.sdk.rds.v3.model.SyncReplicationMetadataRequest;
import com.huaweicloud.sdk.rds.v3.model.SyncReplicationMetadataResponse;
import com.huaweicloud.sdk.rds.v3.model.TransferBackupRequest;
import com.huaweicloud.sdk.rds.v3.model.TransferBackupResponse;
import com.huaweicloud.sdk.rds.v3.model.UnlockNodeReadonlyStatusRequest;
import com.huaweicloud.sdk.rds.v3.model.UnlockNodeReadonlyStatusResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateBackupUsageAlarmConfigRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateBackupUsageAlarmConfigResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateConfigurationRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateConfigurationResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateDataIpRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateDataIpResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateDatabaseOwnerRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateDatabaseOwnerResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateDatabaseRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateDatabaseResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateDbUserCommentRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateDbUserCommentResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateDbUserPrivilegeRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateDbUserPrivilegeResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateDnsNameRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateDnsNameResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateHostPrivilegeRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateHostPrivilegeResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateIncreBackupPolicy1Request;
import com.huaweicloud.sdk.rds.v3.model.UpdateIncreBackupPolicy1Response;
import com.huaweicloud.sdk.rds.v3.model.UpdateInstanceAliasRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateInstanceAliasResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateInstanceBackupMethodRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateInstanceBackupMethodResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateInstanceConfigurationAsyncRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateInstanceConfigurationAsyncResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateInstanceConfigurationRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateInstanceConfigurationResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateInstanceNameRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateInstanceNameResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateInstancesProxyPortRequest;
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
import com.huaweicloud.sdk.rds.v3.model.UpdateReadWeightRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateReadWeightResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateSparseBackupPolicyRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateSparseBackupPolicyResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateSqlLimitRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateSqlLimitResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateStatisticsRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateStatisticsResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateTdeStatusRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateTdeStatusResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateTimeZoneRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateTimeZoneResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateToPeriodRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateToPeriodResponse;
import com.huaweicloud.sdk.rds.v3.model.UpdateVectorStorageConfigRequest;
import com.huaweicloud.sdk.rds.v3.model.UpdateVectorStorageConfigResponse;
import com.huaweicloud.sdk.rds.v3.model.UpgradeDbMajorVersionPreCheckRequest;
import com.huaweicloud.sdk.rds.v3.model.UpgradeDbMajorVersionPreCheckResponse;
import com.huaweicloud.sdk.rds.v3.model.UpgradeDbMajorVersionRequest;
import com.huaweicloud.sdk.rds.v3.model.UpgradeDbMajorVersionResponse;
import com.huaweicloud.sdk.rds.v3.model.UpgradeDbVersionFinalConfirmRequest;
import com.huaweicloud.sdk.rds.v3.model.UpgradeDbVersionFinalConfirmResponse;
import com.huaweicloud.sdk.rds.v3.model.UpgradeDbVersionNewRequest;
import com.huaweicloud.sdk.rds.v3.model.UpgradeDbVersionNewResponse;
import com.huaweicloud.sdk.rds.v3.model.UpgradeDbVersionRequest;
import com.huaweicloud.sdk.rds.v3.model.UpgradeDbVersionResponse;
import com.huaweicloud.sdk.rds.v3.model.UpgradeLargeVersionRequest;
import com.huaweicloud.sdk.rds.v3.model.UpgradeLargeVersionResponse;
import com.huaweicloud.sdk.rds.v3.model.UploadHistorySessionAnalyaseRequest;
import com.huaweicloud.sdk.rds.v3.model.UploadHistorySessionAnalyaseResponse;
import com.huaweicloud.sdk.rds.v3.model.ValidateInstanceConnectionRequest;
import com.huaweicloud.sdk.rds.v3.model.ValidateInstanceConnectionResponse;

import java.util.concurrent.CompletableFuture;

public class RdsAsyncClient {

    protected HcClient hcClient;

    public RdsAsyncClient(HcClient hcClient) {
        this.hcClient = hcClient;
    }

    public static ClientBuilder<RdsAsyncClient> newBuilder() {
        ClientBuilder<RdsAsyncClient> clientBuilder = new ClientBuilder<>(RdsAsyncClient::new);
        return clientBuilder;
    }

    /**
     * 在pg_hba.conf文件最后新增单个或多个配置
     *
     * 以传入配置全量覆盖当前pg_hba.conf文件内容，入参为空时用默认配置覆盖当前文件内容
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AddPostgresqlHbaConfRequest 请求对象
     * @return CompletableFuture<AddPostgresqlHbaConfResponse>
     */
    public CompletableFuture<AddPostgresqlHbaConfResponse> addPostgresqlHbaConfAsync(
        AddPostgresqlHbaConfRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.addPostgresqlHbaConf);
    }

    /**
     * 在pg_hba.conf文件最后新增单个或多个配置
     *
     * 以传入配置全量覆盖当前pg_hba.conf文件内容，入参为空时用默认配置覆盖当前文件内容
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AddPostgresqlHbaConfRequest 请求对象
     * @return AsyncInvoker<AddPostgresqlHbaConfRequest, AddPostgresqlHbaConfResponse>
     */
    public AsyncInvoker<AddPostgresqlHbaConfRequest, AddPostgresqlHbaConfResponse> addPostgresqlHbaConfAsyncInvoker(
        AddPostgresqlHbaConfRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.addPostgresqlHbaConf, hcClient);
    }

    /**
     * 应用参数模板
     *
     * 应用参数模板。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ApplyConfigurationAsyncRequest 请求对象
     * @return CompletableFuture<ApplyConfigurationAsyncResponse>
     */
    public CompletableFuture<ApplyConfigurationAsyncResponse> applyConfigurationAsyncAsync(
        ApplyConfigurationAsyncRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.applyConfigurationAsync);
    }

    /**
     * 应用参数模板
     *
     * 应用参数模板。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ApplyConfigurationAsyncRequest 请求对象
     * @return AsyncInvoker<ApplyConfigurationAsyncRequest, ApplyConfigurationAsyncResponse>
     */
    public AsyncInvoker<ApplyConfigurationAsyncRequest, ApplyConfigurationAsyncResponse> applyConfigurationAsyncAsyncInvoker(
        ApplyConfigurationAsyncRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.applyConfigurationAsync, hcClient);
    }

    /**
     * 绑定和解绑弹性公网IP
     *
     * 绑定和解绑弹性公网IP。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AttachEipRequest 请求对象
     * @return CompletableFuture<AttachEipResponse>
     */
    public CompletableFuture<AttachEipResponse> attachEipAsync(AttachEipRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.attachEip);
    }

    /**
     * 绑定和解绑弹性公网IP
     *
     * 绑定和解绑弹性公网IP。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AttachEipRequest 请求对象
     * @return AsyncInvoker<AttachEipRequest, AttachEipResponse>
     */
    public AsyncInvoker<AttachEipRequest, AttachEipResponse> attachEipAsyncInvoker(AttachEipRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.attachEip, hcClient);
    }

    /**
     * 批量删除实例
     *
     * 批量删除数据库实例
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchDeleteInstanceRequest 请求对象
     * @return CompletableFuture<BatchDeleteInstanceResponse>
     */
    public CompletableFuture<BatchDeleteInstanceResponse> batchDeleteInstanceAsync(BatchDeleteInstanceRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.batchDeleteInstance);
    }

    /**
     * 批量删除实例
     *
     * 批量删除数据库实例
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchDeleteInstanceRequest 请求对象
     * @return AsyncInvoker<BatchDeleteInstanceRequest, BatchDeleteInstanceResponse>
     */
    public AsyncInvoker<BatchDeleteInstanceRequest, BatchDeleteInstanceResponse> batchDeleteInstanceAsyncInvoker(
        BatchDeleteInstanceRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.batchDeleteInstance, hcClient);
    }

    /**
     * 批量删除手动备份
     *
     * 批量删除手动备份。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchDeleteManualBackupRequest 请求对象
     * @return CompletableFuture<BatchDeleteManualBackupResponse>
     */
    public CompletableFuture<BatchDeleteManualBackupResponse> batchDeleteManualBackupAsync(
        BatchDeleteManualBackupRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.batchDeleteManualBackup);
    }

    /**
     * 批量删除手动备份
     *
     * 批量删除手动备份。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchDeleteManualBackupRequest 请求对象
     * @return AsyncInvoker<BatchDeleteManualBackupRequest, BatchDeleteManualBackupResponse>
     */
    public AsyncInvoker<BatchDeleteManualBackupRequest, BatchDeleteManualBackupResponse> batchDeleteManualBackupAsyncInvoker(
        BatchDeleteManualBackupRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.batchDeleteManualBackup, hcClient);
    }

    /**
     * 操作EG事件中心通知的事件
     *
     * 操作EG事件中心通知的事件
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchExecuteEventsRequest 请求对象
     * @return CompletableFuture<BatchExecuteEventsResponse>
     */
    public CompletableFuture<BatchExecuteEventsResponse> batchExecuteEventsAsync(BatchExecuteEventsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.batchExecuteEvents);
    }

    /**
     * 操作EG事件中心通知的事件
     *
     * 操作EG事件中心通知的事件
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchExecuteEventsRequest 请求对象
     * @return AsyncInvoker<BatchExecuteEventsRequest, BatchExecuteEventsResponse>
     */
    public AsyncInvoker<BatchExecuteEventsRequest, BatchExecuteEventsResponse> batchExecuteEventsAsyncInvoker(
        BatchExecuteEventsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.batchExecuteEvents, hcClient);
    }

    /**
     * 批量变更实例规格
     *
     * 批量变更实例规格
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchResizeFlavorRequest 请求对象
     * @return CompletableFuture<BatchResizeFlavorResponse>
     */
    public CompletableFuture<BatchResizeFlavorResponse> batchResizeFlavorAsync(BatchResizeFlavorRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.batchResizeFlavor);
    }

    /**
     * 批量变更实例规格
     *
     * 批量变更实例规格
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchResizeFlavorRequest 请求对象
     * @return AsyncInvoker<BatchResizeFlavorRequest, BatchResizeFlavorResponse>
     */
    public AsyncInvoker<BatchResizeFlavorRequest, BatchResizeFlavorResponse> batchResizeFlavorAsyncInvoker(
        BatchResizeFlavorRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.batchResizeFlavor, hcClient);
    }

    /**
     * 库级时间点恢复
     *
     * 库级时间点恢复
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchRestoreDatabaseRequest 请求对象
     * @return CompletableFuture<BatchRestoreDatabaseResponse>
     */
    public CompletableFuture<BatchRestoreDatabaseResponse> batchRestoreDatabaseAsync(
        BatchRestoreDatabaseRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.batchRestoreDatabase);
    }

    /**
     * 库级时间点恢复
     *
     * 库级时间点恢复
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchRestoreDatabaseRequest 请求对象
     * @return AsyncInvoker<BatchRestoreDatabaseRequest, BatchRestoreDatabaseResponse>
     */
    public AsyncInvoker<BatchRestoreDatabaseRequest, BatchRestoreDatabaseResponse> batchRestoreDatabaseAsyncInvoker(
        BatchRestoreDatabaseRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.batchRestoreDatabase, hcClient);
    }

    /**
     * 表级时间点恢复（PostgreSQL）
     *
     * 表级时间点恢复（PostgreSQL）
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchRestorePostgreSqlTablesRequest 请求对象
     * @return CompletableFuture<BatchRestorePostgreSqlTablesResponse>
     */
    public CompletableFuture<BatchRestorePostgreSqlTablesResponse> batchRestorePostgreSqlTablesAsync(
        BatchRestorePostgreSqlTablesRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.batchRestorePostgreSqlTables);
    }

    /**
     * 表级时间点恢复（PostgreSQL）
     *
     * 表级时间点恢复（PostgreSQL）
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchRestorePostgreSqlTablesRequest 请求对象
     * @return AsyncInvoker<BatchRestorePostgreSqlTablesRequest, BatchRestorePostgreSqlTablesResponse>
     */
    public AsyncInvoker<BatchRestorePostgreSqlTablesRequest, BatchRestorePostgreSqlTablesResponse> batchRestorePostgreSqlTablesAsyncInvoker(
        BatchRestorePostgreSqlTablesRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.batchRestorePostgreSqlTables, hcClient);
    }

    /**
     * 批量停止实例
     *
     * 批量停止实例
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchStopInstanceRequest 请求对象
     * @return CompletableFuture<BatchStopInstanceResponse>
     */
    public CompletableFuture<BatchStopInstanceResponse> batchStopInstanceAsync(BatchStopInstanceRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.batchStopInstance);
    }

    /**
     * 批量停止实例
     *
     * 批量停止实例
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchStopInstanceRequest 请求对象
     * @return AsyncInvoker<BatchStopInstanceRequest, BatchStopInstanceResponse>
     */
    public AsyncInvoker<BatchStopInstanceRequest, BatchStopInstanceResponse> batchStopInstanceAsyncInvoker(
        BatchStopInstanceRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.batchStopInstance, hcClient);
    }

    /**
     * 批量添加标签
     *
     * 批量添加标签。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchTagAddActionRequest 请求对象
     * @return CompletableFuture<BatchTagAddActionResponse>
     */
    public CompletableFuture<BatchTagAddActionResponse> batchTagAddActionAsync(BatchTagAddActionRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.batchTagAddAction);
    }

    /**
     * 批量添加标签
     *
     * 批量添加标签。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchTagAddActionRequest 请求对象
     * @return AsyncInvoker<BatchTagAddActionRequest, BatchTagAddActionResponse>
     */
    public AsyncInvoker<BatchTagAddActionRequest, BatchTagAddActionResponse> batchTagAddActionAsyncInvoker(
        BatchTagAddActionRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.batchTagAddAction, hcClient);
    }

    /**
     * 批量删除标签
     *
     * 批量删除标签。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchTagDelActionRequest 请求对象
     * @return CompletableFuture<BatchTagDelActionResponse>
     */
    public CompletableFuture<BatchTagDelActionResponse> batchTagDelActionAsync(BatchTagDelActionRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.batchTagDelAction);
    }

    /**
     * 批量删除标签
     *
     * 批量删除标签。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchTagDelActionRequest 请求对象
     * @return AsyncInvoker<BatchTagDelActionRequest, BatchTagDelActionResponse>
     */
    public AsyncInvoker<BatchTagDelActionRequest, BatchTagDelActionResponse> batchTagDelActionAsyncInvoker(
        BatchTagDelActionRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.batchTagDelAction, hcClient);
    }

    /**
     * 批量小版本升级
     *
     * 批量升级实例的小版本。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchUpgradeInstancesRequest 请求对象
     * @return CompletableFuture<BatchUpgradeInstancesResponse>
     */
    public CompletableFuture<BatchUpgradeInstancesResponse> batchUpgradeInstancesAsync(
        BatchUpgradeInstancesRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.batchUpgradeInstances);
    }

    /**
     * 批量小版本升级
     *
     * 批量升级实例的小版本。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchUpgradeInstancesRequest 请求对象
     * @return AsyncInvoker<BatchUpgradeInstancesRequest, BatchUpgradeInstancesResponse>
     */
    public AsyncInvoker<BatchUpgradeInstancesRequest, BatchUpgradeInstancesResponse> batchUpgradeInstancesAsyncInvoker(
        BatchUpgradeInstancesRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.batchUpgradeInstances, hcClient);
    }

    /**
     * 切换实例备份方式（PostgreSQL）
     *
     * 备份管理通用配置接口，目前支持切换备份方式
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ChangeBackupConfigRequest 请求对象
     * @return CompletableFuture<ChangeBackupConfigResponse>
     */
    public CompletableFuture<ChangeBackupConfigResponse> changeBackupConfigAsync(ChangeBackupConfigRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.changeBackupConfig);
    }

    /**
     * 切换实例备份方式（PostgreSQL）
     *
     * 备份管理通用配置接口，目前支持切换备份方式
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ChangeBackupConfigRequest 请求对象
     * @return AsyncInvoker<ChangeBackupConfigRequest, ChangeBackupConfigResponse>
     */
    public AsyncInvoker<ChangeBackupConfigRequest, ChangeBackupConfigResponse> changeBackupConfigAsyncInvoker(
        ChangeBackupConfigRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.changeBackupConfig, hcClient);
    }

    /**
     * 更改主备实例的数据同步方式
     *
     * 更改主备实例的数据同步方式。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ChangeFailoverModeRequest 请求对象
     * @return CompletableFuture<ChangeFailoverModeResponse>
     */
    public CompletableFuture<ChangeFailoverModeResponse> changeFailoverModeAsync(ChangeFailoverModeRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.changeFailoverMode);
    }

    /**
     * 更改主备实例的数据同步方式
     *
     * 更改主备实例的数据同步方式。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ChangeFailoverModeRequest 请求对象
     * @return AsyncInvoker<ChangeFailoverModeRequest, ChangeFailoverModeResponse>
     */
    public AsyncInvoker<ChangeFailoverModeRequest, ChangeFailoverModeResponse> changeFailoverModeAsyncInvoker(
        ChangeFailoverModeRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.changeFailoverMode, hcClient);
    }

    /**
     * 切换主备实例的倒换策略
     *
     * 切换主备实例的倒换策略.
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ChangeFailoverStrategyRequest 请求对象
     * @return CompletableFuture<ChangeFailoverStrategyResponse>
     */
    public CompletableFuture<ChangeFailoverStrategyResponse> changeFailoverStrategyAsync(
        ChangeFailoverStrategyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.changeFailoverStrategy);
    }

    /**
     * 切换主备实例的倒换策略
     *
     * 切换主备实例的倒换策略.
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ChangeFailoverStrategyRequest 请求对象
     * @return AsyncInvoker<ChangeFailoverStrategyRequest, ChangeFailoverStrategyResponse>
     */
    public AsyncInvoker<ChangeFailoverStrategyRequest, ChangeFailoverStrategyResponse> changeFailoverStrategyAsyncInvoker(
        ChangeFailoverStrategyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.changeFailoverStrategy, hcClient);
    }

    /**
     * 设置可维护时间段
     *
     * 设置可维护时间段
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ChangeOpsWindowRequest 请求对象
     * @return CompletableFuture<ChangeOpsWindowResponse>
     */
    public CompletableFuture<ChangeOpsWindowResponse> changeOpsWindowAsync(ChangeOpsWindowRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.changeOpsWindow);
    }

    /**
     * 设置可维护时间段
     *
     * 设置可维护时间段
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ChangeOpsWindowRequest 请求对象
     * @return AsyncInvoker<ChangeOpsWindowRequest, ChangeOpsWindowResponse>
     */
    public AsyncInvoker<ChangeOpsWindowRequest, ChangeOpsWindowResponse> changeOpsWindowAsyncInvoker(
        ChangeOpsWindowRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.changeOpsWindow, hcClient);
    }

    /**
     * 大版本升级预检查
     *
     * 提供mysql5.7升级mysql8.0预检查接口
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CheckInstanceForUpgradeRequest 请求对象
     * @return CompletableFuture<CheckInstanceForUpgradeResponse>
     */
    public CompletableFuture<CheckInstanceForUpgradeResponse> checkInstanceForUpgradeAsync(
        CheckInstanceForUpgradeRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.checkInstanceForUpgrade);
    }

    /**
     * 大版本升级预检查
     *
     * 提供mysql5.7升级mysql8.0预检查接口
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CheckInstanceForUpgradeRequest 请求对象
     * @return AsyncInvoker<CheckInstanceForUpgradeRequest, CheckInstanceForUpgradeResponse>
     */
    public AsyncInvoker<CheckInstanceForUpgradeRequest, CheckInstanceForUpgradeResponse> checkInstanceForUpgradeAsyncInvoker(
        CheckInstanceForUpgradeRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.checkInstanceForUpgrade, hcClient);
    }

    /**
     * 弱密码校验
     *
     * 弱密码校验。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CheckWeakpwdRequest 请求对象
     * @return CompletableFuture<CheckWeakpwdResponse>
     */
    public CompletableFuture<CheckWeakpwdResponse> checkWeakpwdAsync(CheckWeakpwdRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.checkWeakpwd);
    }

    /**
     * 弱密码校验
     *
     * 弱密码校验。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CheckWeakpwdRequest 请求对象
     * @return AsyncInvoker<CheckWeakpwdRequest, CheckWeakpwdResponse>
     */
    public AsyncInvoker<CheckWeakpwdRequest, CheckWeakpwdResponse> checkWeakpwdAsyncInvoker(
        CheckWeakpwdRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.checkWeakpwd, hcClient);
    }

    /**
     * 总览页面实例统计
     *
     * 总览页面实例统计
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CollectInstanceStatisticRequest 请求对象
     * @return CompletableFuture<CollectInstanceStatisticResponse>
     */
    public CompletableFuture<CollectInstanceStatisticResponse> collectInstanceStatisticAsync(
        CollectInstanceStatisticRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.collectInstanceStatistic);
    }

    /**
     * 总览页面实例统计
     *
     * 总览页面实例统计
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CollectInstanceStatisticRequest 请求对象
     * @return AsyncInvoker<CollectInstanceStatisticRequest, CollectInstanceStatisticResponse>
     */
    public AsyncInvoker<CollectInstanceStatisticRequest, CollectInstanceStatisticResponse> collectInstanceStatisticAsyncInvoker(
        CollectInstanceStatisticRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.collectInstanceStatistic, hcClient);
    }

    /**
     * 比较参数模板
     *
     * 比较参数模板
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CompareConfigurationRequest 请求对象
     * @return CompletableFuture<CompareConfigurationResponse>
     */
    public CompletableFuture<CompareConfigurationResponse> compareConfigurationAsync(
        CompareConfigurationRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.compareConfiguration);
    }

    /**
     * 比较参数模板
     *
     * 比较参数模板
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CompareConfigurationRequest 请求对象
     * @return AsyncInvoker<CompareConfigurationRequest, CompareConfigurationResponse>
     */
    public AsyncInvoker<CompareConfigurationRequest, CompareConfigurationResponse> compareConfigurationAsyncInvoker(
        CompareConfigurationRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.compareConfiguration, hcClient);
    }

    /**
     * 复制参数模板
     *
     * 复制参数模板
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CopyConfigurationRequest 请求对象
     * @return CompletableFuture<CopyConfigurationResponse>
     */
    public CompletableFuture<CopyConfigurationResponse> copyConfigurationAsync(CopyConfigurationRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.copyConfiguration);
    }

    /**
     * 复制参数模板
     *
     * 复制参数模板
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CopyConfigurationRequest 请求对象
     * @return AsyncInvoker<CopyConfigurationRequest, CopyConfigurationResponse>
     */
    public AsyncInvoker<CopyConfigurationRequest, CopyConfigurationResponse> copyConfigurationAsyncInvoker(
        CopyConfigurationRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.copyConfiguration, hcClient);
    }

    /**
     * 合并Binlog
     *
     * 合并Binlog
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateBinlogMergeRequest 请求对象
     * @return CompletableFuture<CreateBinlogMergeResponse>
     */
    public CompletableFuture<CreateBinlogMergeResponse> createBinlogMergeAsync(CreateBinlogMergeRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.createBinlogMerge);
    }

    /**
     * 合并Binlog
     *
     * 合并Binlog
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateBinlogMergeRequest 请求对象
     * @return AsyncInvoker<CreateBinlogMergeRequest, CreateBinlogMergeResponse>
     */
    public AsyncInvoker<CreateBinlogMergeRequest, CreateBinlogMergeResponse> createBinlogMergeAsyncInvoker(
        CreateBinlogMergeRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.createBinlogMerge, hcClient);
    }

    /**
     * 创建参数模板
     *
     * 创建参数模板。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateConfigurationRequest 请求对象
     * @return CompletableFuture<CreateConfigurationResponse>
     */
    public CompletableFuture<CreateConfigurationResponse> createConfigurationAsync(CreateConfigurationRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.createConfiguration);
    }

    /**
     * 创建参数模板
     *
     * 创建参数模板。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateConfigurationRequest 请求对象
     * @return AsyncInvoker<CreateConfigurationRequest, CreateConfigurationResponse>
     */
    public AsyncInvoker<CreateConfigurationRequest, CreateConfigurationResponse> createConfigurationAsyncInvoker(
        CreateConfigurationRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.createConfiguration, hcClient);
    }

    /**
     * 磁盘容量趋势诊断
     *
     * 磁盘容量趋势诊断
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateDiskSpaceDiagnosisRequest 请求对象
     * @return CompletableFuture<CreateDiskSpaceDiagnosisResponse>
     */
    public CompletableFuture<CreateDiskSpaceDiagnosisResponse> createDiskSpaceDiagnosisAsync(
        CreateDiskSpaceDiagnosisRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.createDiskSpaceDiagnosis);
    }

    /**
     * 磁盘容量趋势诊断
     *
     * 磁盘容量趋势诊断
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateDiskSpaceDiagnosisRequest 请求对象
     * @return AsyncInvoker<CreateDiskSpaceDiagnosisRequest, CreateDiskSpaceDiagnosisResponse>
     */
    public AsyncInvoker<CreateDiskSpaceDiagnosisRequest, CreateDiskSpaceDiagnosisResponse> createDiskSpaceDiagnosisAsyncInvoker(
        CreateDiskSpaceDiagnosisRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.createDiskSpaceDiagnosis, hcClient);
    }

    /**
     * 申请域名
     *
     * 申请域名
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateDnsNameRequest 请求对象
     * @return CompletableFuture<CreateDnsNameResponse>
     */
    public CompletableFuture<CreateDnsNameResponse> createDnsNameAsync(CreateDnsNameRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.createDnsName);
    }

    /**
     * 申请域名
     *
     * 申请域名
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateDnsNameRequest 请求对象
     * @return AsyncInvoker<CreateDnsNameRequest, CreateDnsNameResponse>
     */
    public AsyncInvoker<CreateDnsNameRequest, CreateDnsNameResponse> createDnsNameAsyncInvoker(
        CreateDnsNameRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.createDnsName, hcClient);
    }

    /**
     * 创建drs同步任务
     *
     * 创建drs同步任务
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateDrsJobTaskRequest 请求对象
     * @return CompletableFuture<CreateDrsJobTaskResponse>
     */
    public CompletableFuture<CreateDrsJobTaskResponse> createDrsJobTaskAsync(CreateDrsJobTaskRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.createDrsJobTask);
    }

    /**
     * 创建drs同步任务
     *
     * 创建drs同步任务
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateDrsJobTaskRequest 请求对象
     * @return AsyncInvoker<CreateDrsJobTaskRequest, CreateDrsJobTaskResponse>
     */
    public AsyncInvoker<CreateDrsJobTaskRequest, CreateDrsJobTaskResponse> createDrsJobTaskAsyncInvoker(
        CreateDrsJobTaskRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.createDrsJobTask, hcClient);
    }

    /**
     * 创建数据库实例
     *
     * 创建数据库实例。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateInstanceRequest 请求对象
     * @return CompletableFuture<CreateInstanceResponse>
     */
    public CompletableFuture<CreateInstanceResponse> createInstanceAsync(CreateInstanceRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.createInstance);
    }

    /**
     * 创建数据库实例
     *
     * 创建数据库实例。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateInstanceRequest 请求对象
     * @return AsyncInvoker<CreateInstanceRequest, CreateInstanceResponse>
     */
    public AsyncInvoker<CreateInstanceRequest, CreateInstanceResponse> createInstanceAsyncInvoker(
        CreateInstanceRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.createInstance, hcClient);
    }

    /**
     * 创建数据库实例V5接口，仅支持IAM5的新平面认证方式（AK/SK认证方式）
     *
     * 创建数据库实例V5接口，仅支持IAM5的新平面认证方式（AK/SK认证方式）
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateInstanceIam5Request 请求对象
     * @return CompletableFuture<CreateInstanceIam5Response>
     */
    public CompletableFuture<CreateInstanceIam5Response> createInstanceIam5Async(CreateInstanceIam5Request request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.createInstanceIam5);
    }

    /**
     * 创建数据库实例V5接口，仅支持IAM5的新平面认证方式（AK/SK认证方式）
     *
     * 创建数据库实例V5接口，仅支持IAM5的新平面认证方式（AK/SK认证方式）
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateInstanceIam5Request 请求对象
     * @return AsyncInvoker<CreateInstanceIam5Request, CreateInstanceIam5Response>
     */
    public AsyncInvoker<CreateInstanceIam5Request, CreateInstanceIam5Response> createInstanceIam5AsyncInvoker(
        CreateInstanceIam5Request request) {
        return new AsyncInvoker<>(request, RdsMeta.createInstanceIam5, hcClient);
    }

    /**
     * 创建手动备份
     *
     * 创建手动备份。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateManualBackupRequest 请求对象
     * @return CompletableFuture<CreateManualBackupResponse>
     */
    public CompletableFuture<CreateManualBackupResponse> createManualBackupAsync(CreateManualBackupRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.createManualBackup);
    }

    /**
     * 创建手动备份
     *
     * 创建手动备份。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateManualBackupRequest 请求对象
     * @return AsyncInvoker<CreateManualBackupRequest, CreateManualBackupResponse>
     */
    public AsyncInvoker<CreateManualBackupRequest, CreateManualBackupResponse> createManualBackupAsyncInvoker(
        CreateManualBackupRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.createManualBackup, hcClient);
    }

    /**
     * 开启数据库代理
     *
     * 开启数据库代理。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateRdSforMySqlProxyRequest 请求对象
     * @return CompletableFuture<CreateRdSforMySqlProxyResponse>
     */
    public CompletableFuture<CreateRdSforMySqlProxyResponse> createRdSforMySqlProxyAsync(
        CreateRdSforMySqlProxyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.createRdSforMySqlProxy);
    }

    /**
     * 开启数据库代理
     *
     * 开启数据库代理。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateRdSforMySqlProxyRequest 请求对象
     * @return AsyncInvoker<CreateRdSforMySqlProxyRequest, CreateRdSforMySqlProxyResponse>
     */
    public AsyncInvoker<CreateRdSforMySqlProxyRequest, CreateRdSforMySqlProxyResponse> createRdSforMySqlProxyAsyncInvoker(
        CreateRdSforMySqlProxyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.createRdSforMySqlProxy, hcClient);
    }

    /**
     * 重建从机
     *
     * 重建从机，消除复制延迟
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateRebuildSlaveRequest 请求对象
     * @return CompletableFuture<CreateRebuildSlaveResponse>
     */
    public CompletableFuture<CreateRebuildSlaveResponse> createRebuildSlaveAsync(CreateRebuildSlaveRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.createRebuildSlave);
    }

    /**
     * 重建从机
     *
     * 重建从机，消除复制延迟
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateRebuildSlaveRequest 请求对象
     * @return AsyncInvoker<CreateRebuildSlaveRequest, CreateRebuildSlaveResponse>
     */
    public AsyncInvoker<CreateRebuildSlaveRequest, CreateRebuildSlaveResponse> createRebuildSlaveAsyncInvoker(
        CreateRebuildSlaveRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.createRebuildSlave, hcClient);
    }

    /**
     * 恢复到新实例
     *
     * 恢复到新实例。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateRestoreInstanceRequest 请求对象
     * @return CompletableFuture<CreateRestoreInstanceResponse>
     */
    public CompletableFuture<CreateRestoreInstanceResponse> createRestoreInstanceAsync(
        CreateRestoreInstanceRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.createRestoreInstance);
    }

    /**
     * 恢复到新实例
     *
     * 恢复到新实例。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateRestoreInstanceRequest 请求对象
     * @return AsyncInvoker<CreateRestoreInstanceRequest, CreateRestoreInstanceResponse>
     */
    public AsyncInvoker<CreateRestoreInstanceRequest, CreateRestoreInstanceResponse> createRestoreInstanceAsyncInvoker(
        CreateRestoreInstanceRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.createRestoreInstance, hcClient);
    }

    /**
     * 新增SQL限流
     *
     * 新增SQL限流
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateSqlLimitRequest 请求对象
     * @return CompletableFuture<CreateSqlLimitResponse>
     */
    public CompletableFuture<CreateSqlLimitResponse> createSqlLimitAsync(CreateSqlLimitRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.createSqlLimit);
    }

    /**
     * 新增SQL限流
     *
     * 新增SQL限流
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateSqlLimitRequest 请求对象
     * @return AsyncInvoker<CreateSqlLimitRequest, CreateSqlLimitResponse>
     */
    public AsyncInvoker<CreateSqlLimitRequest, CreateSqlLimitResponse> createSqlLimitAsyncInvoker(
        CreateSqlLimitRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.createSqlLimit, hcClient);
    }

    /**
     * 获取扩展日志下载信息
     *
     * 获取扩展日志下载信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateXelLogDownloadRequest 请求对象
     * @return CompletableFuture<CreateXelLogDownloadResponse>
     */
    public CompletableFuture<CreateXelLogDownloadResponse> createXelLogDownloadAsync(
        CreateXelLogDownloadRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.createXelLogDownload);
    }

    /**
     * 获取扩展日志下载信息
     *
     * 获取扩展日志下载信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateXelLogDownloadRequest 请求对象
     * @return AsyncInvoker<CreateXelLogDownloadRequest, CreateXelLogDownloadResponse>
     */
    public AsyncInvoker<CreateXelLogDownloadRequest, CreateXelLogDownloadResponse> createXelLogDownloadAsyncInvoker(
        CreateXelLogDownloadRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.createXelLogDownload, hcClient);
    }

    /**
     * 删除实例选择是否保留自动备份
     *
     * 删除实例时选择是否删除或保留自动备份。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteBackupSelectionRequest 请求对象
     * @return CompletableFuture<DeleteBackupSelectionResponse>
     */
    public CompletableFuture<DeleteBackupSelectionResponse> deleteBackupSelectionAsync(
        DeleteBackupSelectionRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.deleteBackupSelection);
    }

    /**
     * 删除实例选择是否保留自动备份
     *
     * 删除实例时选择是否删除或保留自动备份。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteBackupSelectionRequest 请求对象
     * @return AsyncInvoker<DeleteBackupSelectionRequest, DeleteBackupSelectionResponse>
     */
    public AsyncInvoker<DeleteBackupSelectionRequest, DeleteBackupSelectionResponse> deleteBackupSelectionAsyncInvoker(
        DeleteBackupSelectionRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.deleteBackupSelection, hcClient);
    }

    /**
     * 删除Binlog合并记录
     *
     * 删除Binlog合并记录
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteBinlogMergeRequest 请求对象
     * @return CompletableFuture<DeleteBinlogMergeResponse>
     */
    public CompletableFuture<DeleteBinlogMergeResponse> deleteBinlogMergeAsync(DeleteBinlogMergeRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.deleteBinlogMerge);
    }

    /**
     * 删除Binlog合并记录
     *
     * 删除Binlog合并记录
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteBinlogMergeRequest 请求对象
     * @return AsyncInvoker<DeleteBinlogMergeRequest, DeleteBinlogMergeResponse>
     */
    public AsyncInvoker<DeleteBinlogMergeRequest, DeleteBinlogMergeResponse> deleteBinlogMergeAsyncInvoker(
        DeleteBinlogMergeRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.deleteBinlogMerge, hcClient);
    }

    /**
     * 删除参数模板
     *
     * 删除参数模板。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteConfigurationRequest 请求对象
     * @return CompletableFuture<DeleteConfigurationResponse>
     */
    public CompletableFuture<DeleteConfigurationResponse> deleteConfigurationAsync(DeleteConfigurationRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.deleteConfiguration);
    }

    /**
     * 删除参数模板
     *
     * 删除参数模板。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteConfigurationRequest 请求对象
     * @return AsyncInvoker<DeleteConfigurationRequest, DeleteConfigurationResponse>
     */
    public AsyncInvoker<DeleteConfigurationRequest, DeleteConfigurationResponse> deleteConfigurationAsyncInvoker(
        DeleteConfigurationRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.deleteConfiguration, hcClient);
    }

    /**
     * 解除实例容灾关系接口
     *
     * 解除实例容灾关系接口
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteDisasterRecoveryRequest 请求对象
     * @return CompletableFuture<DeleteDisasterRecoveryResponse>
     */
    public CompletableFuture<DeleteDisasterRecoveryResponse> deleteDisasterRecoveryAsync(
        DeleteDisasterRecoveryRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.deleteDisasterRecovery);
    }

    /**
     * 解除实例容灾关系接口
     *
     * 解除实例容灾关系接口
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteDisasterRecoveryRequest 请求对象
     * @return AsyncInvoker<DeleteDisasterRecoveryRequest, DeleteDisasterRecoveryResponse>
     */
    public AsyncInvoker<DeleteDisasterRecoveryRequest, DeleteDisasterRecoveryResponse> deleteDisasterRecoveryAsyncInvoker(
        DeleteDisasterRecoveryRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.deleteDisasterRecovery, hcClient);
    }

    /**
     * 删除数据库实例
     *
     * 删除数据库实例。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteInstanceRequest 请求对象
     * @return CompletableFuture<DeleteInstanceResponse>
     */
    public CompletableFuture<DeleteInstanceResponse> deleteInstanceAsync(DeleteInstanceRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.deleteInstance);
    }

    /**
     * 删除数据库实例
     *
     * 删除数据库实例。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteInstanceRequest 请求对象
     * @return AsyncInvoker<DeleteInstanceRequest, DeleteInstanceResponse>
     */
    public AsyncInvoker<DeleteInstanceRequest, DeleteInstanceResponse> deleteInstanceAsyncInvoker(
        DeleteInstanceRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.deleteInstance, hcClient);
    }

    /**
     * 删除即时任务
     *
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteJobRequest 请求对象
     * @return CompletableFuture<DeleteJobResponse>
     */
    public CompletableFuture<DeleteJobResponse> deleteJobAsync(DeleteJobRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.deleteJob);
    }

    /**
     * 删除即时任务
     *
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteJobRequest 请求对象
     * @return AsyncInvoker<DeleteJobRequest, DeleteJobResponse>
     */
    public AsyncInvoker<DeleteJobRequest, DeleteJobResponse> deleteJobAsyncInvoker(DeleteJobRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.deleteJob, hcClient);
    }

    /**
     * 解除LTS配置信息
     *
     * 解除LTS配置信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteLogLtsConfigsRequest 请求对象
     * @return CompletableFuture<DeleteLogLtsConfigsResponse>
     */
    public CompletableFuture<DeleteLogLtsConfigsResponse> deleteLogLtsConfigsAsync(DeleteLogLtsConfigsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.deleteLogLtsConfigs);
    }

    /**
     * 解除LTS配置信息
     *
     * 解除LTS配置信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteLogLtsConfigsRequest 请求对象
     * @return AsyncInvoker<DeleteLogLtsConfigsRequest, DeleteLogLtsConfigsResponse>
     */
    public AsyncInvoker<DeleteLogLtsConfigsRequest, DeleteLogLtsConfigsResponse> deleteLogLtsConfigsAsyncInvoker(
        DeleteLogLtsConfigsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.deleteLogLtsConfigs, hcClient);
    }

    /**
     * 删除手动备份
     *
     * 删除手动备份。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteManualBackupRequest 请求对象
     * @return CompletableFuture<DeleteManualBackupResponse>
     */
    public CompletableFuture<DeleteManualBackupResponse> deleteManualBackupAsync(DeleteManualBackupRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.deleteManualBackup);
    }

    /**
     * 删除手动备份
     *
     * 删除手动备份。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteManualBackupRequest 请求对象
     * @return AsyncInvoker<DeleteManualBackupRequest, DeleteManualBackupResponse>
     */
    public AsyncInvoker<DeleteManualBackupRequest, DeleteManualBackupResponse> deleteManualBackupAsyncInvoker(
        DeleteManualBackupRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.deleteManualBackup, hcClient);
    }

    /**
     * 删除pg_hba.conf文件的单个或多个配置
     *
     * 删除pg_hba.conf文件的单个或多个配置，以priority做唯一标识
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeletePostgresqlHbaConfRequest 请求对象
     * @return CompletableFuture<DeletePostgresqlHbaConfResponse>
     */
    public CompletableFuture<DeletePostgresqlHbaConfResponse> deletePostgresqlHbaConfAsync(
        DeletePostgresqlHbaConfRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.deletePostgresqlHbaConf);
    }

    /**
     * 删除pg_hba.conf文件的单个或多个配置
     *
     * 删除pg_hba.conf文件的单个或多个配置，以priority做唯一标识
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeletePostgresqlHbaConfRequest 请求对象
     * @return AsyncInvoker<DeletePostgresqlHbaConfRequest, DeletePostgresqlHbaConfResponse>
     */
    public AsyncInvoker<DeletePostgresqlHbaConfRequest, DeletePostgresqlHbaConfResponse> deletePostgresqlHbaConfAsyncInvoker(
        DeletePostgresqlHbaConfRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.deletePostgresqlHbaConf, hcClient);
    }

    /**
     * 关闭数据库代理
     *
     * 关闭数据库代理。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteRdSforMySqlProxyRequest 请求对象
     * @return CompletableFuture<DeleteRdSforMySqlProxyResponse>
     */
    public CompletableFuture<DeleteRdSforMySqlProxyResponse> deleteRdSforMySqlProxyAsync(
        DeleteRdSforMySqlProxyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.deleteRdSforMySqlProxy);
    }

    /**
     * 关闭数据库代理
     *
     * 关闭数据库代理。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteRdSforMySqlProxyRequest 请求对象
     * @return AsyncInvoker<DeleteRdSforMySqlProxyRequest, DeleteRdSforMySqlProxyResponse>
     */
    public AsyncInvoker<DeleteRdSforMySqlProxyRequest, DeleteRdSforMySqlProxyResponse> deleteRdSforMySqlProxyAsyncInvoker(
        DeleteRdSforMySqlProxyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.deleteRdSforMySqlProxy, hcClient);
    }

    /**
     * 删除SQL限流
     *
     * 删除SQL限流
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteSqlLimitRequest 请求对象
     * @return CompletableFuture<DeleteSqlLimitResponse>
     */
    public CompletableFuture<DeleteSqlLimitResponse> deleteSqlLimitAsync(DeleteSqlLimitRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.deleteSqlLimit);
    }

    /**
     * 删除SQL限流
     *
     * 删除SQL限流
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteSqlLimitRequest 请求对象
     * @return AsyncInvoker<DeleteSqlLimitRequest, DeleteSqlLimitResponse>
     */
    public AsyncInvoker<DeleteSqlLimitRequest, DeleteSqlLimitResponse> deleteSqlLimitAsyncInvoker(
        DeleteSqlLimitRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.deleteSqlLimit, hcClient);
    }

    /**
     * 获取错误日志下载链接
     *
     * 获取错误日志下载链接。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DownloadErrorlogRequest 请求对象
     * @return CompletableFuture<DownloadErrorlogResponse>
     */
    public CompletableFuture<DownloadErrorlogResponse> downloadErrorlogAsync(DownloadErrorlogRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.downloadErrorlog);
    }

    /**
     * 获取错误日志下载链接
     *
     * 获取错误日志下载链接。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DownloadErrorlogRequest 请求对象
     * @return AsyncInvoker<DownloadErrorlogRequest, DownloadErrorlogResponse>
     */
    public AsyncInvoker<DownloadErrorlogRequest, DownloadErrorlogResponse> downloadErrorlogAsyncInvoker(
        DownloadErrorlogRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.downloadErrorlog, hcClient);
    }

    /**
     * 获取慢日志下载链接
     *
     * 获取慢日志下载链接。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DownloadSlowlogRequest 请求对象
     * @return CompletableFuture<DownloadSlowlogResponse>
     */
    public CompletableFuture<DownloadSlowlogResponse> downloadSlowlogAsync(DownloadSlowlogRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.downloadSlowlog);
    }

    /**
     * 获取慢日志下载链接
     *
     * 获取慢日志下载链接。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DownloadSlowlogRequest 请求对象
     * @return AsyncInvoker<DownloadSlowlogRequest, DownloadSlowlogResponse>
     */
    public AsyncInvoker<DownloadSlowlogRequest, DownloadSlowlogResponse> downloadSlowlogAsyncInvoker(
        DownloadSlowlogRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.downloadSlowlog, hcClient);
    }

    /**
     * 应用参数模板
     *
     * 应用参数模板。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request EnableConfigurationRequest 请求对象
     * @return CompletableFuture<EnableConfigurationResponse>
     */
    public CompletableFuture<EnableConfigurationResponse> enableConfigurationAsync(EnableConfigurationRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.enableConfiguration);
    }

    /**
     * 应用参数模板
     *
     * 应用参数模板。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request EnableConfigurationRequest 请求对象
     * @return AsyncInvoker<EnableConfigurationRequest, EnableConfigurationResponse>
     */
    public AsyncInvoker<EnableConfigurationRequest, EnableConfigurationResponse> enableConfigurationAsyncInvoker(
        EnableConfigurationRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.enableConfiguration, hcClient);
    }

    /**
     * 清理表碎片空间
     *
     * 清理表碎片空间
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ExecuteOptimizeTableSpaceRequest 请求对象
     * @return CompletableFuture<ExecuteOptimizeTableSpaceResponse>
     */
    public CompletableFuture<ExecuteOptimizeTableSpaceResponse> executeOptimizeTableSpaceAsync(
        ExecuteOptimizeTableSpaceRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.executeOptimizeTableSpace);
    }

    /**
     * 清理表碎片空间
     *
     * 清理表碎片空间
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ExecuteOptimizeTableSpaceRequest 请求对象
     * @return AsyncInvoker<ExecuteOptimizeTableSpaceRequest, ExecuteOptimizeTableSpaceResponse>
     */
    public AsyncInvoker<ExecuteOptimizeTableSpaceRequest, ExecuteOptimizeTableSpaceResponse> executeOptimizeTableSpaceAsyncInvoker(
        ExecuteOptimizeTableSpaceRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.executeOptimizeTableSpace, hcClient);
    }

    /**
     * 查询实例CES监控指标名称列表
     *
     * 查询实例CES监控指标名称列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request GetInstancesOpsMetricNamesRequest 请求对象
     * @return CompletableFuture<GetInstancesOpsMetricNamesResponse>
     */
    public CompletableFuture<GetInstancesOpsMetricNamesResponse> getInstancesOpsMetricNamesAsync(
        GetInstancesOpsMetricNamesRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.getInstancesOpsMetricNames);
    }

    /**
     * 查询实例CES监控指标名称列表
     *
     * 查询实例CES监控指标名称列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request GetInstancesOpsMetricNamesRequest 请求对象
     * @return AsyncInvoker<GetInstancesOpsMetricNamesRequest, GetInstancesOpsMetricNamesResponse>
     */
    public AsyncInvoker<GetInstancesOpsMetricNamesRequest, GetInstancesOpsMetricNamesResponse> getInstancesOpsMetricNamesAsyncInvoker(
        GetInstancesOpsMetricNamesRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.getInstancesOpsMetricNames, hcClient);
    }

    /**
     * 获取审计日志列表
     *
     * 获取审计日志列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListAuditlogsRequest 请求对象
     * @return CompletableFuture<ListAuditlogsResponse>
     */
    public CompletableFuture<ListAuditlogsResponse> listAuditlogsAsync(ListAuditlogsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listAuditlogs);
    }

    /**
     * 获取审计日志列表
     *
     * 获取审计日志列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListAuditlogsRequest 请求对象
     * @return AsyncInvoker<ListAuditlogsRequest, ListAuditlogsResponse>
     */
    public AsyncInvoker<ListAuditlogsRequest, ListAuditlogsResponse> listAuditlogsAsyncInvoker(
        ListAuditlogsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listAuditlogs, hcClient);
    }

    /**
     * 查询自动变配历史
     *
     * 查询自动变配历史。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListAutoScalingHistoryRequest 请求对象
     * @return CompletableFuture<ListAutoScalingHistoryResponse>
     */
    public CompletableFuture<ListAutoScalingHistoryResponse> listAutoScalingHistoryAsync(
        ListAutoScalingHistoryRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listAutoScalingHistory);
    }

    /**
     * 查询自动变配历史
     *
     * 查询自动变配历史。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListAutoScalingHistoryRequest 请求对象
     * @return AsyncInvoker<ListAutoScalingHistoryRequest, ListAutoScalingHistoryResponse>
     */
    public AsyncInvoker<ListAutoScalingHistoryRequest, ListAutoScalingHistoryResponse> listAutoScalingHistoryAsyncInvoker(
        ListAutoScalingHistoryRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listAutoScalingHistory, hcClient);
    }

    /**
     * 查询自动变配策略
     *
     * 查询自动变配策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListAutoScalingPolicyRequest 请求对象
     * @return CompletableFuture<ListAutoScalingPolicyResponse>
     */
    public CompletableFuture<ListAutoScalingPolicyResponse> listAutoScalingPolicyAsync(
        ListAutoScalingPolicyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listAutoScalingPolicy);
    }

    /**
     * 查询自动变配策略
     *
     * 查询自动变配策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListAutoScalingPolicyRequest 请求对象
     * @return AsyncInvoker<ListAutoScalingPolicyRequest, ListAutoScalingPolicyResponse>
     */
    public AsyncInvoker<ListAutoScalingPolicyRequest, ListAutoScalingPolicyResponse> listAutoScalingPolicyAsyncInvoker(
        ListAutoScalingPolicyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listAutoScalingPolicy, hcClient);
    }

    /**
     * 查询可用管理IP网段
     *
     * 查询可用管理IP网段
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListAvailableManagementIpCidrRequest 请求对象
     * @return CompletableFuture<ListAvailableManagementIpCidrResponse>
     */
    public CompletableFuture<ListAvailableManagementIpCidrResponse> listAvailableManagementIpCidrAsync(
        ListAvailableManagementIpCidrRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listAvailableManagementIpCidr);
    }

    /**
     * 查询可用管理IP网段
     *
     * 查询可用管理IP网段
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListAvailableManagementIpCidrRequest 请求对象
     * @return AsyncInvoker<ListAvailableManagementIpCidrRequest, ListAvailableManagementIpCidrResponse>
     */
    public AsyncInvoker<ListAvailableManagementIpCidrRequest, ListAvailableManagementIpCidrResponse> listAvailableManagementIpCidrAsyncInvoker(
        ListAvailableManagementIpCidrRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listAvailableManagementIpCidr, hcClient);
    }

    /**
     * 查询转储任务列表
     *
     * 查询转储任务列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListBackupTransfersRequest 请求对象
     * @return CompletableFuture<ListBackupTransfersResponse>
     */
    public CompletableFuture<ListBackupTransfersResponse> listBackupTransfersAsync(ListBackupTransfersRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listBackupTransfers);
    }

    /**
     * 查询转储任务列表
     *
     * 查询转储任务列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListBackupTransfersRequest 请求对象
     * @return AsyncInvoker<ListBackupTransfersRequest, ListBackupTransfersResponse>
     */
    public AsyncInvoker<ListBackupTransfersRequest, ListBackupTransfersResponse> listBackupTransfersAsyncInvoker(
        ListBackupTransfersRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listBackupTransfers, hcClient);
    }

    /**
     * 获取备份列表
     *
     * 获取备份列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListBackupsRequest 请求对象
     * @return CompletableFuture<ListBackupsResponse>
     */
    public CompletableFuture<ListBackupsResponse> listBackupsAsync(ListBackupsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listBackups);
    }

    /**
     * 获取备份列表
     *
     * 获取备份列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListBackupsRequest 请求对象
     * @return AsyncInvoker<ListBackupsRequest, ListBackupsResponse>
     */
    public AsyncInvoker<ListBackupsRequest, ListBackupsResponse> listBackupsAsyncInvoker(ListBackupsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listBackups, hcClient);
    }

    /**
     * 查询SQLServer可用字符集
     *
     * 查询SQLServer可用字符集
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListCollationsRequest 请求对象
     * @return CompletableFuture<ListCollationsResponse>
     */
    public CompletableFuture<ListCollationsResponse> listCollationsAsync(ListCollationsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listCollations);
    }

    /**
     * 查询SQLServer可用字符集
     *
     * 查询SQLServer可用字符集
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListCollationsRequest 请求对象
     * @return AsyncInvoker<ListCollationsRequest, ListCollationsResponse>
     */
    public AsyncInvoker<ListCollationsRequest, ListCollationsResponse> listCollationsAsyncInvoker(
        ListCollationsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listCollations, hcClient);
    }

    /**
     * 获取资源包详情
     *
     * 获取资源包详情
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListComputeResourceRequest 请求对象
     * @return CompletableFuture<ListComputeResourceResponse>
     */
    public CompletableFuture<ListComputeResourceResponse> listComputeResourceAsync(ListComputeResourceRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listComputeResource);
    }

    /**
     * 获取资源包详情
     *
     * 获取资源包详情
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListComputeResourceRequest 请求对象
     * @return AsyncInvoker<ListComputeResourceRequest, ListComputeResourceResponse>
     */
    public AsyncInvoker<ListComputeResourceRequest, ListComputeResourceResponse> listComputeResourceAsyncInvoker(
        ListComputeResourceRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listComputeResource, hcClient);
    }

    /**
     * 查询参数组应用历史
     *
     * 查询参数组应用历史
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListConfigurationApplyHistoriesRequest 请求对象
     * @return CompletableFuture<ListConfigurationApplyHistoriesResponse>
     */
    public CompletableFuture<ListConfigurationApplyHistoriesResponse> listConfigurationApplyHistoriesAsync(
        ListConfigurationApplyHistoriesRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listConfigurationApplyHistories);
    }

    /**
     * 查询参数组应用历史
     *
     * 查询参数组应用历史
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListConfigurationApplyHistoriesRequest 请求对象
     * @return AsyncInvoker<ListConfigurationApplyHistoriesRequest, ListConfigurationApplyHistoriesResponse>
     */
    public AsyncInvoker<ListConfigurationApplyHistoriesRequest, ListConfigurationApplyHistoriesResponse> listConfigurationApplyHistoriesAsyncInvoker(
        ListConfigurationApplyHistoriesRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listConfigurationApplyHistories, hcClient);
    }

    /**
     * 获取参数模板列表
     *
     * 获取参数模板列表，包括所有数据库的默认参数模板和用户创建的参数模板。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListConfigurationsRequest 请求对象
     * @return CompletableFuture<ListConfigurationsResponse>
     */
    public CompletableFuture<ListConfigurationsResponse> listConfigurationsAsync(ListConfigurationsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listConfigurations);
    }

    /**
     * 获取参数模板列表
     *
     * 获取参数模板列表，包括所有数据库的默认参数模板和用户创建的参数模板。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListConfigurationsRequest 请求对象
     * @return AsyncInvoker<ListConfigurationsRequest, ListConfigurationsResponse>
     */
    public AsyncInvoker<ListConfigurationsRequest, ListConfigurationsResponse> listConfigurationsAsyncInvoker(
        ListConfigurationsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listConfigurations, hcClient);
    }

    /**
     * 查询数据库引擎的版本
     *
     * 查询数据库引擎的版本。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDatastoresRequest 请求对象
     * @return CompletableFuture<ListDatastoresResponse>
     */
    public CompletableFuture<ListDatastoresResponse> listDatastoresAsync(ListDatastoresRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listDatastores);
    }

    /**
     * 查询数据库引擎的版本
     *
     * 查询数据库引擎的版本。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDatastoresRequest 请求对象
     * @return AsyncInvoker<ListDatastoresRequest, ListDatastoresResponse>
     */
    public AsyncInvoker<ListDatastoresRequest, ListDatastoresResponse> listDatastoresAsyncInvoker(
        ListDatastoresRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listDatastores, hcClient);
    }

    /**
     * 查询容灾管理列表
     *
     * 查询容灾管理列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDrInfosRequest 请求对象
     * @return CompletableFuture<ListDrInfosResponse>
     */
    public CompletableFuture<ListDrInfosResponse> listDrInfosAsync(ListDrInfosRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listDrInfos);
    }

    /**
     * 查询容灾管理列表
     *
     * 查询容灾管理列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDrInfosRequest 请求对象
     * @return AsyncInvoker<ListDrInfosRequest, ListDrInfosResponse>
     */
    public AsyncInvoker<ListDrInfosRequest, ListDrInfosResponse> listDrInfosAsyncInvoker(ListDrInfosRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listDrInfos, hcClient);
    }

    /**
     * 批量查询容灾实例信息
     *
     * 批量查询容灾实例信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDrRelationsRequest 请求对象
     * @return CompletableFuture<ListDrRelationsResponse>
     */
    public CompletableFuture<ListDrRelationsResponse> listDrRelationsAsync(ListDrRelationsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listDrRelations);
    }

    /**
     * 批量查询容灾实例信息
     *
     * 批量查询容灾实例信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDrRelationsRequest 请求对象
     * @return AsyncInvoker<ListDrRelationsRequest, ListDrRelationsResponse>
     */
    public AsyncInvoker<ListDrRelationsRequest, ListDrRelationsResponse> listDrRelationsAsyncInvoker(
        ListDrRelationsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listDrRelations, hcClient);
    }

    /**
     * 查询实例可变更规格
     *
     * 查询实例可变更规格
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListEngineFlavorsRequest 请求对象
     * @return CompletableFuture<ListEngineFlavorsResponse>
     */
    public CompletableFuture<ListEngineFlavorsResponse> listEngineFlavorsAsync(ListEngineFlavorsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listEngineFlavors);
    }

    /**
     * 查询实例可变更规格
     *
     * 查询实例可变更规格
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListEngineFlavorsRequest 请求对象
     * @return AsyncInvoker<ListEngineFlavorsRequest, ListEngineFlavorsResponse>
     */
    public AsyncInvoker<ListEngineFlavorsRequest, ListEngineFlavorsResponse> listEngineFlavorsAsyncInvoker(
        ListEngineFlavorsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listEngineFlavors, hcClient);
    }

    /**
     * 查询数据库错误日志
     *
     * 查询数据库错误日志。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListErrorLogsRequest 请求对象
     * @return CompletableFuture<ListErrorLogsResponse>
     */
    public CompletableFuture<ListErrorLogsResponse> listErrorLogsAsync(ListErrorLogsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listErrorLogs);
    }

    /**
     * 查询数据库错误日志
     *
     * 查询数据库错误日志。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListErrorLogsRequest 请求对象
     * @return AsyncInvoker<ListErrorLogsRequest, ListErrorLogsResponse>
     */
    public AsyncInvoker<ListErrorLogsRequest, ListErrorLogsResponse> listErrorLogsAsyncInvoker(
        ListErrorLogsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listErrorLogs, hcClient);
    }

    /**
     * 查询数据库错误日志
     *
     * 查询数据库错误日志。(与原v3接口相比修改offset,符合华为云服务开放 API遵从性规范3.0)
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListErrorLogsNewRequest 请求对象
     * @return CompletableFuture<ListErrorLogsNewResponse>
     */
    public CompletableFuture<ListErrorLogsNewResponse> listErrorLogsNewAsync(ListErrorLogsNewRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listErrorLogsNew);
    }

    /**
     * 查询数据库错误日志
     *
     * 查询数据库错误日志。(与原v3接口相比修改offset,符合华为云服务开放 API遵从性规范3.0)
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListErrorLogsNewRequest 请求对象
     * @return AsyncInvoker<ListErrorLogsNewRequest, ListErrorLogsNewResponse>
     */
    public AsyncInvoker<ListErrorLogsNewRequest, ListErrorLogsNewResponse> listErrorLogsNewAsyncInvoker(
        ListErrorLogsNewRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listErrorLogsNew, hcClient);
    }

    /**
     * 查询实例的错误日志数据
     *
     * 查询实例的错误日志数据。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListErrorlogForLtsRequest 请求对象
     * @return CompletableFuture<ListErrorlogForLtsResponse>
     */
    public CompletableFuture<ListErrorlogForLtsResponse> listErrorlogForLtsAsync(ListErrorlogForLtsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listErrorlogForLts);
    }

    /**
     * 查询实例的错误日志数据
     *
     * 查询实例的错误日志数据。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListErrorlogForLtsRequest 请求对象
     * @return AsyncInvoker<ListErrorlogForLtsRequest, ListErrorlogForLtsResponse>
     */
    public AsyncInvoker<ListErrorlogForLtsRequest, ListErrorlogForLtsResponse> listErrorlogForLtsAsyncInvoker(
        ListErrorlogForLtsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listErrorlogForLts, hcClient);
    }

    /**
     * 查询数据库规格
     *
     * 查询数据库规格。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListFlavorsRequest 请求对象
     * @return CompletableFuture<ListFlavorsResponse>
     */
    public CompletableFuture<ListFlavorsResponse> listFlavorsAsync(ListFlavorsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listFlavors);
    }

    /**
     * 查询数据库规格
     *
     * 查询数据库规格。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListFlavorsRequest 请求对象
     * @return AsyncInvoker<ListFlavorsRequest, ListFlavorsResponse>
     */
    public AsyncInvoker<ListFlavorsRequest, ListFlavorsResponse> listFlavorsAsyncInvoker(ListFlavorsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listFlavors, hcClient);
    }

    /**
     * 查询数据库可变更规格接口
     *
     * 查询数据库可变更规格接口
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListFlavorsResizeRequest 请求对象
     * @return CompletableFuture<ListFlavorsResizeResponse>
     */
    public CompletableFuture<ListFlavorsResizeResponse> listFlavorsResizeAsync(ListFlavorsResizeRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listFlavorsResize);
    }

    /**
     * 查询数据库可变更规格接口
     *
     * 查询数据库可变更规格接口
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListFlavorsResizeRequest 请求对象
     * @return AsyncInvoker<ListFlavorsResizeRequest, ListFlavorsResizeResponse>
     */
    public AsyncInvoker<ListFlavorsResizeRequest, ListFlavorsResizeResponse> listFlavorsResizeAsyncInvoker(
        ListFlavorsResizeRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listFlavorsResize, hcClient);
    }

    /**
     * 查询指定时间点可恢复的库
     *
     * 查询指定时间点可恢复的库
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListHistoryDatabaseRequest 请求对象
     * @return CompletableFuture<ListHistoryDatabaseResponse>
     */
    public CompletableFuture<ListHistoryDatabaseResponse> listHistoryDatabaseAsync(ListHistoryDatabaseRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listHistoryDatabase);
    }

    /**
     * 查询指定时间点可恢复的库
     *
     * 查询指定时间点可恢复的库
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListHistoryDatabaseRequest 请求对象
     * @return AsyncInvoker<ListHistoryDatabaseRequest, ListHistoryDatabaseResponse>
     */
    public AsyncInvoker<ListHistoryDatabaseRequest, ListHistoryDatabaseResponse> listHistoryDatabaseAsyncInvoker(
        ListHistoryDatabaseRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listHistoryDatabase, hcClient);
    }

    /**
     * 查询历史会话
     *
     * 查询历史会话
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListHistorySessionsRequest 请求对象
     * @return CompletableFuture<ListHistorySessionsResponse>
     */
    public CompletableFuture<ListHistorySessionsResponse> listHistorySessionsAsync(ListHistorySessionsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listHistorySessions);
    }

    /**
     * 查询历史会话
     *
     * 查询历史会话
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListHistorySessionsRequest 请求对象
     * @return AsyncInvoker<ListHistorySessionsRequest, ListHistorySessionsResponse>
     */
    public AsyncInvoker<ListHistorySessionsRequest, ListHistorySessionsResponse> listHistorySessionsAsyncInvoker(
        ListHistorySessionsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listHistorySessions, hcClient);
    }

    /**
     * 查询历史TOP SQL（瞬时）
     *
     * 查询历史TOP SQL（瞬时）
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListHistoryTopSqlsRequest 请求对象
     * @return CompletableFuture<ListHistoryTopSqlsResponse>
     */
    public CompletableFuture<ListHistoryTopSqlsResponse> listHistoryTopSqlsAsync(ListHistoryTopSqlsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listHistoryTopSqls);
    }

    /**
     * 查询历史TOP SQL（瞬时）
     *
     * 查询历史TOP SQL（瞬时）
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListHistoryTopSqlsRequest 请求对象
     * @return AsyncInvoker<ListHistoryTopSqlsRequest, ListHistoryTopSqlsResponse>
     */
    public AsyncInvoker<ListHistoryTopSqlsRequest, ListHistoryTopSqlsResponse> listHistoryTopSqlsAsyncInvoker(
        ListHistoryTopSqlsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listHistoryTopSqls, hcClient);
    }

    /**
     * 查询历史等待事件
     *
     * 查询历史等待事件
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListHistoryWaitEventsRequest 请求对象
     * @return CompletableFuture<ListHistoryWaitEventsResponse>
     */
    public CompletableFuture<ListHistoryWaitEventsResponse> listHistoryWaitEventsAsync(
        ListHistoryWaitEventsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listHistoryWaitEvents);
    }

    /**
     * 查询历史等待事件
     *
     * 查询历史等待事件
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListHistoryWaitEventsRequest 请求对象
     * @return AsyncInvoker<ListHistoryWaitEventsRequest, ListHistoryWaitEventsResponse>
     */
    public AsyncInvoker<ListHistoryWaitEventsRequest, ListHistoryWaitEventsResponse> listHistoryWaitEventsAsyncInvoker(
        ListHistoryWaitEventsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listHistoryWaitEvents, hcClient);
    }

    /**
     * 查询实例大版本升级检查历史
     *
     * 查询实例大版本升级检查历史。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListInspectionHistoriesRequest 请求对象
     * @return CompletableFuture<ListInspectionHistoriesResponse>
     */
    public CompletableFuture<ListInspectionHistoriesResponse> listInspectionHistoriesAsync(
        ListInspectionHistoriesRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listInspectionHistories);
    }

    /**
     * 查询实例大版本升级检查历史
     *
     * 查询实例大版本升级检查历史。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListInspectionHistoriesRequest 请求对象
     * @return AsyncInvoker<ListInspectionHistoriesRequest, ListInspectionHistoriesResponse>
     */
    public AsyncInvoker<ListInspectionHistoriesRequest, ListInspectionHistoriesResponse> listInspectionHistoriesAsyncInvoker(
        ListInspectionHistoriesRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listInspectionHistories, hcClient);
    }

    /**
     * 获取实例备份概览列表
     *
     * 获取实例备份概览列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListInstanceBackupSummaryRequest 请求对象
     * @return CompletableFuture<ListInstanceBackupSummaryResponse>
     */
    public CompletableFuture<ListInstanceBackupSummaryResponse> listInstanceBackupSummaryAsync(
        ListInstanceBackupSummaryRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listInstanceBackupSummary);
    }

    /**
     * 获取实例备份概览列表
     *
     * 获取实例备份概览列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListInstanceBackupSummaryRequest 请求对象
     * @return AsyncInvoker<ListInstanceBackupSummaryRequest, ListInstanceBackupSummaryResponse>
     */
    public AsyncInvoker<ListInstanceBackupSummaryRequest, ListInstanceBackupSummaryResponse> listInstanceBackupSummaryAsyncInvoker(
        ListInstanceBackupSummaryRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listInstanceBackupSummary, hcClient);
    }

    /**
     * 获取诊断后的实例数量
     *
     * 获取诊断后的实例数量
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListInstanceDiagnosisRequest 请求对象
     * @return CompletableFuture<ListInstanceDiagnosisResponse>
     */
    public CompletableFuture<ListInstanceDiagnosisResponse> listInstanceDiagnosisAsync(
        ListInstanceDiagnosisRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listInstanceDiagnosis);
    }

    /**
     * 获取诊断后的实例数量
     *
     * 获取诊断后的实例数量
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListInstanceDiagnosisRequest 请求对象
     * @return AsyncInvoker<ListInstanceDiagnosisRequest, ListInstanceDiagnosisResponse>
     */
    public AsyncInvoker<ListInstanceDiagnosisRequest, ListInstanceDiagnosisResponse> listInstanceDiagnosisAsyncInvoker(
        ListInstanceDiagnosisRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listInstanceDiagnosis, hcClient);
    }

    /**
     * 查询实例参数修改历史
     *
     * 实例参数修改历史。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListInstanceParamHistoriesRequest 请求对象
     * @return CompletableFuture<ListInstanceParamHistoriesResponse>
     */
    public CompletableFuture<ListInstanceParamHistoriesResponse> listInstanceParamHistoriesAsync(
        ListInstanceParamHistoriesRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listInstanceParamHistories);
    }

    /**
     * 查询实例参数修改历史
     *
     * 实例参数修改历史。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListInstanceParamHistoriesRequest 请求对象
     * @return AsyncInvoker<ListInstanceParamHistoriesRequest, ListInstanceParamHistoriesResponse>
     */
    public AsyncInvoker<ListInstanceParamHistoriesRequest, ListInstanceParamHistoriesResponse> listInstanceParamHistoriesAsyncInvoker(
        ListInstanceParamHistoriesRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listInstanceParamHistories, hcClient);
    }

    /**
     * 查询实例标签
     *
     * 查询实例标签。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListInstanceTagsRequest 请求对象
     * @return CompletableFuture<ListInstanceTagsResponse>
     */
    public CompletableFuture<ListInstanceTagsResponse> listInstanceTagsAsync(ListInstanceTagsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listInstanceTags);
    }

    /**
     * 查询实例标签
     *
     * 查询实例标签。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListInstanceTagsRequest 请求对象
     * @return AsyncInvoker<ListInstanceTagsRequest, ListInstanceTagsResponse>
     */
    public AsyncInvoker<ListInstanceTagsRequest, ListInstanceTagsResponse> listInstanceTagsAsyncInvoker(
        ListInstanceTagsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listInstanceTags, hcClient);
    }

    /**
     * 查询数据库实例列表
     *
     * 查询数据库实例列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListInstancesRequest 请求对象
     * @return CompletableFuture<ListInstancesResponse>
     */
    public CompletableFuture<ListInstancesResponse> listInstancesAsync(ListInstancesRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listInstances);
    }

    /**
     * 查询数据库实例列表
     *
     * 查询数据库实例列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListInstancesRequest 请求对象
     * @return AsyncInvoker<ListInstancesRequest, ListInstancesResponse>
     */
    public AsyncInvoker<ListInstancesRequest, ListInstancesResponse> listInstancesAsyncInvoker(
        ListInstancesRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listInstances, hcClient);
    }

    /**
     * 查询应用参数模版的实例列表
     *
     * 查询应用参数模版的实例列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListInstancesConfigurationsRequest 请求对象
     * @return CompletableFuture<ListInstancesConfigurationsResponse>
     */
    public CompletableFuture<ListInstancesConfigurationsResponse> listInstancesConfigurationsAsync(
        ListInstancesConfigurationsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listInstancesConfigurations);
    }

    /**
     * 查询应用参数模版的实例列表
     *
     * 查询应用参数模版的实例列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListInstancesConfigurationsRequest 请求对象
     * @return AsyncInvoker<ListInstancesConfigurationsRequest, ListInstancesConfigurationsResponse>
     */
    public AsyncInvoker<ListInstancesConfigurationsRequest, ListInstancesConfigurationsResponse> listInstancesConfigurationsAsyncInvoker(
        ListInstancesConfigurationsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listInstancesConfigurations, hcClient);
    }

    /**
     * 获取指定诊断项的诊断结果
     *
     * 获取指定诊断项的诊断结果
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListInstancesInfoDiagnosisRequest 请求对象
     * @return CompletableFuture<ListInstancesInfoDiagnosisResponse>
     */
    public CompletableFuture<ListInstancesInfoDiagnosisResponse> listInstancesInfoDiagnosisAsync(
        ListInstancesInfoDiagnosisRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listInstancesInfoDiagnosis);
    }

    /**
     * 获取指定诊断项的诊断结果
     *
     * 获取指定诊断项的诊断结果
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListInstancesInfoDiagnosisRequest 请求对象
     * @return AsyncInvoker<ListInstancesInfoDiagnosisRequest, ListInstancesInfoDiagnosisResponse>
     */
    public AsyncInvoker<ListInstancesInfoDiagnosisRequest, ListInstancesInfoDiagnosisResponse> listInstancesInfoDiagnosisAsyncInvoker(
        ListInstancesInfoDiagnosisRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listInstancesInfoDiagnosis, hcClient);
    }

    /**
     * 查询监控大盘列表
     *
     * 查询监控大盘列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListInstancesResourceMetricsRequest 请求对象
     * @return CompletableFuture<ListInstancesResourceMetricsResponse>
     */
    public CompletableFuture<ListInstancesResourceMetricsResponse> listInstancesResourceMetricsAsync(
        ListInstancesResourceMetricsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listInstancesResourceMetrics);
    }

    /**
     * 查询监控大盘列表
     *
     * 查询监控大盘列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListInstancesResourceMetricsRequest 请求对象
     * @return AsyncInvoker<ListInstancesResourceMetricsRequest, ListInstancesResourceMetricsResponse>
     */
    public AsyncInvoker<ListInstancesResourceMetricsRequest, ListInstancesResourceMetricsResponse> listInstancesResourceMetricsAsyncInvoker(
        ListInstancesResourceMetricsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listInstancesResourceMetrics, hcClient);
    }

    /**
     * 获取实例是否能使用极速恢复
     *
     * 批量获取实例是否能在库表恢复时使用极速恢复。
     * 
     * - 调用接口前，您需要了解API 认证鉴权。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListInstancesSupportFastRestoreRequest 请求对象
     * @return CompletableFuture<ListInstancesSupportFastRestoreResponse>
     */
    public CompletableFuture<ListInstancesSupportFastRestoreResponse> listInstancesSupportFastRestoreAsync(
        ListInstancesSupportFastRestoreRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listInstancesSupportFastRestore);
    }

    /**
     * 获取实例是否能使用极速恢复
     *
     * 批量获取实例是否能在库表恢复时使用极速恢复。
     * 
     * - 调用接口前，您需要了解API 认证鉴权。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListInstancesSupportFastRestoreRequest 请求对象
     * @return AsyncInvoker<ListInstancesSupportFastRestoreRequest, ListInstancesSupportFastRestoreResponse>
     */
    public AsyncInvoker<ListInstancesSupportFastRestoreRequest, ListInstancesSupportFastRestoreResponse> listInstancesSupportFastRestoreAsyncInvoker(
        ListInstancesSupportFastRestoreRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listInstancesSupportFastRestore, hcClient);
    }

    /**
     * 获取指定ID的任务信息
     *
     * 获取指定ID的任务信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListJobInfoRequest 请求对象
     * @return CompletableFuture<ListJobInfoResponse>
     */
    public CompletableFuture<ListJobInfoResponse> listJobInfoAsync(ListJobInfoRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listJobInfo);
    }

    /**
     * 获取指定ID的任务信息
     *
     * 获取指定ID的任务信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListJobInfoRequest 请求对象
     * @return AsyncInvoker<ListJobInfoRequest, ListJobInfoResponse>
     */
    public AsyncInvoker<ListJobInfoRequest, ListJobInfoResponse> listJobInfoAsyncInvoker(ListJobInfoRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listJobInfo, hcClient);
    }

    /**
     * 获取指定实例和时间范围的任务信息（SQL Server）
     *
     * 获取指定实例和时间范围的任务信息（SQL Server）。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListJobInfoDetailRequest 请求对象
     * @return CompletableFuture<ListJobInfoDetailResponse>
     */
    public CompletableFuture<ListJobInfoDetailResponse> listJobInfoDetailAsync(ListJobInfoDetailRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listJobInfoDetail);
    }

    /**
     * 获取指定实例和时间范围的任务信息（SQL Server）
     *
     * 获取指定实例和时间范围的任务信息（SQL Server）。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListJobInfoDetailRequest 请求对象
     * @return AsyncInvoker<ListJobInfoDetailRequest, ListJobInfoDetailResponse>
     */
    public AsyncInvoker<ListJobInfoDetailRequest, ListJobInfoDetailResponse> listJobInfoDetailAsyncInvoker(
        ListJobInfoDetailRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listJobInfoDetail, hcClient);
    }

    /**
     * 获取LTS配置信息
     *
     * 获取LTS配置信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListLogLtsConfigsRequest 请求对象
     * @return CompletableFuture<ListLogLtsConfigsResponse>
     */
    public CompletableFuture<ListLogLtsConfigsResponse> listLogLtsConfigsAsync(ListLogLtsConfigsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listLogLtsConfigs);
    }

    /**
     * 获取LTS配置信息
     *
     * 获取LTS配置信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListLogLtsConfigsRequest 请求对象
     * @return AsyncInvoker<ListLogLtsConfigsRequest, ListLogLtsConfigsResponse>
     */
    public AsyncInvoker<ListLogLtsConfigsRequest, ListLogLtsConfigsResponse> listLogLtsConfigsAsyncInvoker(
        ListLogLtsConfigsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listLogLtsConfigs, hcClient);
    }

    /**
     * 查询版本支持特性
     *
     * 查询版本支持特性。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListMajorVersionFeatureRequest 请求对象
     * @return CompletableFuture<ListMajorVersionFeatureResponse>
     */
    public CompletableFuture<ListMajorVersionFeatureResponse> listMajorVersionFeatureAsync(
        ListMajorVersionFeatureRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listMajorVersionFeature);
    }

    /**
     * 查询版本支持特性
     *
     * 查询版本支持特性。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListMajorVersionFeatureRequest 请求对象
     * @return AsyncInvoker<ListMajorVersionFeatureRequest, ListMajorVersionFeatureResponse>
     */
    public AsyncInvoker<ListMajorVersionFeatureRequest, ListMajorVersionFeatureResponse> listMajorVersionFeatureAsyncInvoker(
        ListMajorVersionFeatureRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listMajorVersionFeature, hcClient);
    }

    /**
     * 查询跨区域备份列表
     *
     * 查询跨区域备份列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListOffSiteBackupsRequest 请求对象
     * @return CompletableFuture<ListOffSiteBackupsResponse>
     */
    public CompletableFuture<ListOffSiteBackupsResponse> listOffSiteBackupsAsync(ListOffSiteBackupsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listOffSiteBackups);
    }

    /**
     * 查询跨区域备份列表
     *
     * 查询跨区域备份列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListOffSiteBackupsRequest 请求对象
     * @return AsyncInvoker<ListOffSiteBackupsRequest, ListOffSiteBackupsResponse>
     */
    public AsyncInvoker<ListOffSiteBackupsRequest, ListOffSiteBackupsResponse> listOffSiteBackupsAsyncInvoker(
        ListOffSiteBackupsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listOffSiteBackups, hcClient);
    }

    /**
     * 查询跨区域备份实例列表
     *
     * 查询跨区域备份实例列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListOffSiteInstancesRequest 请求对象
     * @return CompletableFuture<ListOffSiteInstancesResponse>
     */
    public CompletableFuture<ListOffSiteInstancesResponse> listOffSiteInstancesAsync(
        ListOffSiteInstancesRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listOffSiteInstances);
    }

    /**
     * 查询跨区域备份实例列表
     *
     * 查询跨区域备份实例列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListOffSiteInstancesRequest 请求对象
     * @return AsyncInvoker<ListOffSiteInstancesRequest, ListOffSiteInstancesResponse>
     */
    public AsyncInvoker<ListOffSiteInstancesRequest, ListOffSiteInstancesResponse> listOffSiteInstancesAsyncInvoker(
        ListOffSiteInstancesRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listOffSiteInstances, hcClient);
    }

    /**
     * 查询跨区域备份可恢复时间段
     *
     * 查询跨区域备份可恢复时间段。
     * 如果您备份策略中的保存天数设置较长，建议您传入查询日期“date”。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListOffSiteRestoreTimesRequest 请求对象
     * @return CompletableFuture<ListOffSiteRestoreTimesResponse>
     */
    public CompletableFuture<ListOffSiteRestoreTimesResponse> listOffSiteRestoreTimesAsync(
        ListOffSiteRestoreTimesRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listOffSiteRestoreTimes);
    }

    /**
     * 查询跨区域备份可恢复时间段
     *
     * 查询跨区域备份可恢复时间段。
     * 如果您备份策略中的保存天数设置较长，建议您传入查询日期“date”。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListOffSiteRestoreTimesRequest 请求对象
     * @return AsyncInvoker<ListOffSiteRestoreTimesRequest, ListOffSiteRestoreTimesResponse>
     */
    public AsyncInvoker<ListOffSiteRestoreTimesRequest, ListOffSiteRestoreTimesResponse> listOffSiteRestoreTimesAsyncInvoker(
        ListOffSiteRestoreTimesRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listOffSiteRestoreTimes, hcClient);
    }

    /**
     * 查询指定实例的操作记录
     *
     * 查询指定实例的操作记录
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListOperateRecordRequest 请求对象
     * @return CompletableFuture<ListOperateRecordResponse>
     */
    public CompletableFuture<ListOperateRecordResponse> listOperateRecordAsync(ListOperateRecordRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listOperateRecord);
    }

    /**
     * 查询指定实例的操作记录
     *
     * 查询指定实例的操作记录
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListOperateRecordRequest 请求对象
     * @return AsyncInvoker<ListOperateRecordRequest, ListOperateRecordResponse>
     */
    public AsyncInvoker<ListOperateRecordRequest, ListOperateRecordResponse> listOperateRecordAsyncInvoker(
        ListOperateRecordRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listOperateRecord, hcClient);
    }

    /**
     * 查询binlog合并下载文件
     *
     * 查询binlog合并下载文件
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListPackLogInfosRequest 请求对象
     * @return CompletableFuture<ListPackLogInfosResponse>
     */
    public CompletableFuture<ListPackLogInfosResponse> listPackLogInfosAsync(ListPackLogInfosRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listPackLogInfos);
    }

    /**
     * 查询binlog合并下载文件
     *
     * 查询binlog合并下载文件
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListPackLogInfosRequest 请求对象
     * @return AsyncInvoker<ListPackLogInfosRequest, ListPackLogInfosResponse>
     */
    public AsyncInvoker<ListPackLogInfosRequest, ListPackLogInfosResponse> listPackLogInfosAsyncInvoker(
        ListPackLogInfosRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listPackLogInfos, hcClient);
    }

    /**
     * 查询实例的pg_hba.conf文件配置
     *
     * 查询实例的pg_hba.conf文件配置
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListPostgresqlHbaInfoRequest 请求对象
     * @return CompletableFuture<ListPostgresqlHbaInfoResponse>
     */
    public CompletableFuture<ListPostgresqlHbaInfoResponse> listPostgresqlHbaInfoAsync(
        ListPostgresqlHbaInfoRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listPostgresqlHbaInfo);
    }

    /**
     * 查询实例的pg_hba.conf文件配置
     *
     * 查询实例的pg_hba.conf文件配置
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListPostgresqlHbaInfoRequest 请求对象
     * @return AsyncInvoker<ListPostgresqlHbaInfoRequest, ListPostgresqlHbaInfoResponse>
     */
    public AsyncInvoker<ListPostgresqlHbaInfoRequest, ListPostgresqlHbaInfoResponse> listPostgresqlHbaInfoAsyncInvoker(
        ListPostgresqlHbaInfoRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listPostgresqlHbaInfo, hcClient);
    }

    /**
     * 查询实例的pg_hba.conf文件修改历史
     *
     * 查询实例的pg_hba.conf文件修改历史
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListPostgresqlHbaInfoHistoryRequest 请求对象
     * @return CompletableFuture<ListPostgresqlHbaInfoHistoryResponse>
     */
    public CompletableFuture<ListPostgresqlHbaInfoHistoryResponse> listPostgresqlHbaInfoHistoryAsync(
        ListPostgresqlHbaInfoHistoryRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listPostgresqlHbaInfoHistory);
    }

    /**
     * 查询实例的pg_hba.conf文件修改历史
     *
     * 查询实例的pg_hba.conf文件修改历史
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListPostgresqlHbaInfoHistoryRequest 请求对象
     * @return AsyncInvoker<ListPostgresqlHbaInfoHistoryRequest, ListPostgresqlHbaInfoHistoryResponse>
     */
    public AsyncInvoker<ListPostgresqlHbaInfoHistoryRequest, ListPostgresqlHbaInfoHistoryResponse> listPostgresqlHbaInfoHistoryAsyncInvoker(
        ListPostgresqlHbaInfoHistoryRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listPostgresqlHbaInfoHistory, hcClient);
    }

    /**
     * 查询指定时间点可恢复的表(PostgreSQL)
     *
     * 查询指定时间点可恢复的表(PostgreSQL)
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListPostgresqlListHistoryTablesRequest 请求对象
     * @return CompletableFuture<ListPostgresqlListHistoryTablesResponse>
     */
    public CompletableFuture<ListPostgresqlListHistoryTablesResponse> listPostgresqlListHistoryTablesAsync(
        ListPostgresqlListHistoryTablesRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listPostgresqlListHistoryTables);
    }

    /**
     * 查询指定时间点可恢复的表(PostgreSQL)
     *
     * 查询指定时间点可恢复的表(PostgreSQL)
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListPostgresqlListHistoryTablesRequest 请求对象
     * @return AsyncInvoker<ListPostgresqlListHistoryTablesRequest, ListPostgresqlListHistoryTablesResponse>
     */
    public AsyncInvoker<ListPostgresqlListHistoryTablesRequest, ListPostgresqlListHistoryTablesResponse> listPostgresqlListHistoryTablesAsyncInvoker(
        ListPostgresqlListHistoryTablesRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listPostgresqlListHistoryTables, hcClient);
    }

    /**
     * 查询预定义标签
     *
     * 查询预定义标签
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListPredefinedTagRequest 请求对象
     * @return CompletableFuture<ListPredefinedTagResponse>
     */
    public CompletableFuture<ListPredefinedTagResponse> listPredefinedTagAsync(ListPredefinedTagRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listPredefinedTag);
    }

    /**
     * 查询预定义标签
     *
     * 查询预定义标签
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListPredefinedTagRequest 请求对象
     * @return AsyncInvoker<ListPredefinedTagRequest, ListPredefinedTagResponse>
     */
    public AsyncInvoker<ListPredefinedTagRequest, ListPredefinedTagResponse> listPredefinedTagAsyncInvoker(
        ListPredefinedTagRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listPredefinedTag, hcClient);
    }

    /**
     * 查询项目标签
     *
     * 查询项目标签。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListProjectTagsRequest 请求对象
     * @return CompletableFuture<ListProjectTagsResponse>
     */
    public CompletableFuture<ListProjectTagsResponse> listProjectTagsAsync(ListProjectTagsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listProjectTags);
    }

    /**
     * 查询项目标签
     *
     * 查询项目标签。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListProjectTagsRequest 请求对象
     * @return AsyncInvoker<ListProjectTagsRequest, ListProjectTagsResponse>
     */
    public AsyncInvoker<ListProjectTagsRequest, ListProjectTagsResponse> listProjectTagsAsyncInvoker(
        ListProjectTagsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listProjectTags, hcClient);
    }

    /**
     * 查询数据库代理信息列表
     *
     * 查询数据库代理信息列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListRdSforMySqlProxyRequest 请求对象
     * @return CompletableFuture<ListRdSforMySqlProxyResponse>
     */
    public CompletableFuture<ListRdSforMySqlProxyResponse> listRdSforMySqlProxyAsync(
        ListRdSforMySqlProxyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listRdSforMySqlProxy);
    }

    /**
     * 查询数据库代理信息列表
     *
     * 查询数据库代理信息列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListRdSforMySqlProxyRequest 请求对象
     * @return AsyncInvoker<ListRdSforMySqlProxyRequest, ListRdSforMySqlProxyResponse>
     */
    public AsyncInvoker<ListRdSforMySqlProxyRequest, ListRdSforMySqlProxyResponse> listRdSforMySqlProxyAsyncInvoker(
        ListRdSforMySqlProxyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listRdSforMySqlProxy, hcClient);
    }

    /**
     * 查询数据库代理规格信息
     *
     * 查询数据库代理规格信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListRdSforMysqlProxyFlavorsRequest 请求对象
     * @return CompletableFuture<ListRdSforMysqlProxyFlavorsResponse>
     */
    public CompletableFuture<ListRdSforMysqlProxyFlavorsResponse> listRdSforMysqlProxyFlavorsAsync(
        ListRdSforMysqlProxyFlavorsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listRdSforMysqlProxyFlavors);
    }

    /**
     * 查询数据库代理规格信息
     *
     * 查询数据库代理规格信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListRdSforMysqlProxyFlavorsRequest 请求对象
     * @return AsyncInvoker<ListRdSforMysqlProxyFlavorsRequest, ListRdSforMysqlProxyFlavorsResponse>
     */
    public AsyncInvoker<ListRdSforMysqlProxyFlavorsRequest, ListRdSforMysqlProxyFlavorsResponse> listRdSforMysqlProxyFlavorsAsyncInvoker(
        ListRdSforMysqlProxyFlavorsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listRdSforMysqlProxyFlavors, hcClient);
    }

    /**
     * 查询只读实例可恢复到主实例的库
     *
     * 查询只读实例可恢复到主实例的库
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListReadOnlyReplayDatabaseRequest 请求对象
     * @return CompletableFuture<ListReadOnlyReplayDatabaseResponse>
     */
    public CompletableFuture<ListReadOnlyReplayDatabaseResponse> listReadOnlyReplayDatabaseAsync(
        ListReadOnlyReplayDatabaseRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listReadOnlyReplayDatabase);
    }

    /**
     * 查询只读实例可恢复到主实例的库
     *
     * 查询只读实例可恢复到主实例的库
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListReadOnlyReplayDatabaseRequest 请求对象
     * @return AsyncInvoker<ListReadOnlyReplayDatabaseRequest, ListReadOnlyReplayDatabaseResponse>
     */
    public AsyncInvoker<ListReadOnlyReplayDatabaseRequest, ListReadOnlyReplayDatabaseResponse> listReadOnlyReplayDatabaseAsyncInvoker(
        ListReadOnlyReplayDatabaseRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listReadOnlyReplayDatabase, hcClient);
    }

    /**
     * 查询回收站
     *
     * 查询回收站实例信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListRecycleInstancesRequest 请求对象
     * @return CompletableFuture<ListRecycleInstancesResponse>
     */
    public CompletableFuture<ListRecycleInstancesResponse> listRecycleInstancesAsync(
        ListRecycleInstancesRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listRecycleInstances);
    }

    /**
     * 查询回收站
     *
     * 查询回收站实例信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListRecycleInstancesRequest 请求对象
     * @return AsyncInvoker<ListRecycleInstancesRequest, ListRecycleInstancesResponse>
     */
    public AsyncInvoker<ListRecycleInstancesRequest, ListRecycleInstancesResponse> listRecycleInstancesAsyncInvoker(
        ListRecycleInstancesRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listRecycleInstances, hcClient);
    }

    /**
     * 查询可恢复时间段
     *
     * 查询可恢复时间段。
     * 如果您备份策略中的保存天数设置较长，建议您传入查询日期“date”。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListRestoreTimesRequest 请求对象
     * @return CompletableFuture<ListRestoreTimesResponse>
     */
    public CompletableFuture<ListRestoreTimesResponse> listRestoreTimesAsync(ListRestoreTimesRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listRestoreTimes);
    }

    /**
     * 查询可恢复时间段
     *
     * 查询可恢复时间段。
     * 如果您备份策略中的保存天数设置较长，建议您传入查询日期“date”。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListRestoreTimesRequest 请求对象
     * @return AsyncInvoker<ListRestoreTimesRequest, ListRestoreTimesResponse>
     */
    public AsyncInvoker<ListRestoreTimesRequest, ListRestoreTimesResponse> listRestoreTimesAsyncInvoker(
        ListRestoreTimesRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listRestoreTimes, hcClient);
    }

    /**
     * 查询被删除实例保留的备份
     *
     * 查询被删除实例保留的备份
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListRetainBackupsRequest 请求对象
     * @return CompletableFuture<ListRetainBackupsResponse>
     */
    public CompletableFuture<ListRetainBackupsResponse> listRetainBackupsAsync(ListRetainBackupsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listRetainBackups);
    }

    /**
     * 查询被删除实例保留的备份
     *
     * 查询被删除实例保留的备份
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListRetainBackupsRequest 请求对象
     * @return AsyncInvoker<ListRetainBackupsRequest, ListRetainBackupsResponse>
     */
    public AsyncInvoker<ListRetainBackupsRequest, ListRetainBackupsResponse> listRetainBackupsAsyncInvoker(
        ListRetainBackupsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listRetainBackups, hcClient);
    }

    /**
     * 查询事件列表
     *
     * 查询事件列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListScheduleEventsRequest 请求对象
     * @return CompletableFuture<ListScheduleEventsResponse>
     */
    public CompletableFuture<ListScheduleEventsResponse> listScheduleEventsAsync(ListScheduleEventsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listScheduleEvents);
    }

    /**
     * 查询事件列表
     *
     * 查询事件列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListScheduleEventsRequest 请求对象
     * @return AsyncInvoker<ListScheduleEventsRequest, ListScheduleEventsResponse>
     */
    public AsyncInvoker<ListScheduleEventsRequest, ListScheduleEventsResponse> listScheduleEventsAsyncInvoker(
        ListScheduleEventsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listScheduleEvents, hcClient);
    }

    /**
     * 查询定时任务列表
     *
     * 查询定时任务列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListScheduleTasksRequest 请求对象
     * @return CompletableFuture<ListScheduleTasksResponse>
     */
    public CompletableFuture<ListScheduleTasksResponse> listScheduleTasksAsync(ListScheduleTasksRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listScheduleTasks);
    }

    /**
     * 查询定时任务列表
     *
     * 查询定时任务列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListScheduleTasksRequest 请求对象
     * @return AsyncInvoker<ListScheduleTasksRequest, ListScheduleTasksResponse>
     */
    public AsyncInvoker<ListScheduleTasksRequest, ListScheduleTasksResponse> listScheduleTasksAsyncInvoker(
        ListScheduleTasksRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listScheduleTasks, hcClient);
    }

    /**
     * 查询共享备份列表
     *
     * 查询共享备份列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListShareBackupsRequest 请求对象
     * @return CompletableFuture<ListShareBackupsResponse>
     */
    public CompletableFuture<ListShareBackupsResponse> listShareBackupsAsync(ListShareBackupsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listShareBackups);
    }

    /**
     * 查询共享备份列表
     *
     * 查询共享备份列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListShareBackupsRequest 请求对象
     * @return AsyncInvoker<ListShareBackupsRequest, ListShareBackupsResponse>
     */
    public AsyncInvoker<ListShareBackupsRequest, ListShareBackupsResponse> listShareBackupsAsyncInvoker(
        ListShareBackupsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listShareBackups, hcClient);
    }

    /**
     * 获取指定实例详情
     *
     * 获取指定实例详情
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSimplifiedInstancesRequest 请求对象
     * @return CompletableFuture<ListSimplifiedInstancesResponse>
     */
    public CompletableFuture<ListSimplifiedInstancesResponse> listSimplifiedInstancesAsync(
        ListSimplifiedInstancesRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listSimplifiedInstances);
    }

    /**
     * 获取指定实例详情
     *
     * 获取指定实例详情
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSimplifiedInstancesRequest 请求对象
     * @return AsyncInvoker<ListSimplifiedInstancesRequest, ListSimplifiedInstancesResponse>
     */
    public AsyncInvoker<ListSimplifiedInstancesRequest, ListSimplifiedInstancesResponse> listSimplifiedInstancesAsyncInvoker(
        ListSimplifiedInstancesRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listSimplifiedInstances, hcClient);
    }

    /**
     * 查询慢日志文件列表
     *
     * 查询慢日志文件列表。
     * 调用该接口取到慢日志文件名后，可以调用接口/v3/{project_id}/instances/{instance_id}/slowlog-download 获取慢日志文件下载链接
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSlowLogFileRequest 请求对象
     * @return CompletableFuture<ListSlowLogFileResponse>
     */
    public CompletableFuture<ListSlowLogFileResponse> listSlowLogFileAsync(ListSlowLogFileRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listSlowLogFile);
    }

    /**
     * 查询慢日志文件列表
     *
     * 查询慢日志文件列表。
     * 调用该接口取到慢日志文件名后，可以调用接口/v3/{project_id}/instances/{instance_id}/slowlog-download 获取慢日志文件下载链接
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSlowLogFileRequest 请求对象
     * @return AsyncInvoker<ListSlowLogFileRequest, ListSlowLogFileResponse>
     */
    public AsyncInvoker<ListSlowLogFileRequest, ListSlowLogFileResponse> listSlowLogFileAsyncInvoker(
        ListSlowLogFileRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listSlowLogFile, hcClient);
    }

    /**
     * 查询实例慢日志的统计数据
     *
     * 查询实例慢日志的统计数据。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSlowLogStatisticsForLtsRequest 请求对象
     * @return CompletableFuture<ListSlowLogStatisticsForLtsResponse>
     */
    public CompletableFuture<ListSlowLogStatisticsForLtsResponse> listSlowLogStatisticsForLtsAsync(
        ListSlowLogStatisticsForLtsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listSlowLogStatisticsForLts);
    }

    /**
     * 查询实例慢日志的统计数据
     *
     * 查询实例慢日志的统计数据。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSlowLogStatisticsForLtsRequest 请求对象
     * @return AsyncInvoker<ListSlowLogStatisticsForLtsRequest, ListSlowLogStatisticsForLtsResponse>
     */
    public AsyncInvoker<ListSlowLogStatisticsForLtsRequest, ListSlowLogStatisticsForLtsResponse> listSlowLogStatisticsForLtsAsyncInvoker(
        ListSlowLogStatisticsForLtsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listSlowLogStatisticsForLts, hcClient);
    }

    /**
     * 查询数据库慢日志
     *
     * 查询数据库慢日志。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSlowLogsRequest 请求对象
     * @return CompletableFuture<ListSlowLogsResponse>
     */
    public CompletableFuture<ListSlowLogsResponse> listSlowLogsAsync(ListSlowLogsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listSlowLogs);
    }

    /**
     * 查询数据库慢日志
     *
     * 查询数据库慢日志。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSlowLogsRequest 请求对象
     * @return AsyncInvoker<ListSlowLogsRequest, ListSlowLogsResponse>
     */
    public AsyncInvoker<ListSlowLogsRequest, ListSlowLogsResponse> listSlowLogsAsyncInvoker(
        ListSlowLogsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listSlowLogs, hcClient);
    }

    /**
     * 查询数据库慢日志
     *
     * 查询数据库慢日志。(与原v3接口相比修改offset,符合华为云服务开放 API遵从性规范3.0)
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSlowLogsNewRequest 请求对象
     * @return CompletableFuture<ListSlowLogsNewResponse>
     */
    public CompletableFuture<ListSlowLogsNewResponse> listSlowLogsNewAsync(ListSlowLogsNewRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listSlowLogsNew);
    }

    /**
     * 查询数据库慢日志
     *
     * 查询数据库慢日志。(与原v3接口相比修改offset,符合华为云服务开放 API遵从性规范3.0)
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSlowLogsNewRequest 请求对象
     * @return AsyncInvoker<ListSlowLogsNewRequest, ListSlowLogsNewResponse>
     */
    public AsyncInvoker<ListSlowLogsNewRequest, ListSlowLogsNewResponse> listSlowLogsNewAsyncInvoker(
        ListSlowLogsNewRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listSlowLogsNew, hcClient);
    }

    /**
     * 查询实例的慢日志数据
     *
     * 查询实例的慢日志数据。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSlowlogForLtsRequest 请求对象
     * @return CompletableFuture<ListSlowlogForLtsResponse>
     */
    public CompletableFuture<ListSlowlogForLtsResponse> listSlowlogForLtsAsync(ListSlowlogForLtsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listSlowlogForLts);
    }

    /**
     * 查询实例的慢日志数据
     *
     * 查询实例的慢日志数据。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSlowlogForLtsRequest 请求对象
     * @return AsyncInvoker<ListSlowlogForLtsRequest, ListSlowlogForLtsResponse>
     */
    public AsyncInvoker<ListSlowlogForLtsRequest, ListSlowlogForLtsResponse> listSlowlogForLtsAsyncInvoker(
        ListSlowlogForLtsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listSlowlogForLts, hcClient);
    }

    /**
     * 获取慢日志统计信息
     *
     * 获取慢日志统计信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSlowlogStatisticsRequest 请求对象
     * @return CompletableFuture<ListSlowlogStatisticsResponse>
     */
    public CompletableFuture<ListSlowlogStatisticsResponse> listSlowlogStatisticsAsync(
        ListSlowlogStatisticsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listSlowlogStatistics);
    }

    /**
     * 获取慢日志统计信息
     *
     * 获取慢日志统计信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSlowlogStatisticsRequest 请求对象
     * @return AsyncInvoker<ListSlowlogStatisticsRequest, ListSlowlogStatisticsResponse>
     */
    public AsyncInvoker<ListSlowlogStatisticsRequest, ListSlowlogStatisticsResponse> listSlowlogStatisticsAsyncInvoker(
        ListSlowlogStatisticsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listSlowlogStatistics, hcClient);
    }

    /**
     * 查询小版本号
     *
     * 查询小版本号
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSmallVersionRequest 请求对象
     * @return CompletableFuture<ListSmallVersionResponse>
     */
    public CompletableFuture<ListSmallVersionResponse> listSmallVersionAsync(ListSmallVersionRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listSmallVersion);
    }

    /**
     * 查询小版本号
     *
     * 查询小版本号
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSmallVersionRequest 请求对象
     * @return AsyncInvoker<ListSmallVersionRequest, ListSmallVersionResponse>
     */
    public AsyncInvoker<ListSmallVersionRequest, ListSmallVersionResponse> listSmallVersionAsyncInvoker(
        ListSmallVersionRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listSmallVersion, hcClient);
    }

    /**
     * 查询稀疏备份策略
     *
     * 查询稀疏备份策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSparseBackupPolicyRequest 请求对象
     * @return CompletableFuture<ListSparseBackupPolicyResponse>
     */
    public CompletableFuture<ListSparseBackupPolicyResponse> listSparseBackupPolicyAsync(
        ListSparseBackupPolicyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listSparseBackupPolicy);
    }

    /**
     * 查询稀疏备份策略
     *
     * 查询稀疏备份策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSparseBackupPolicyRequest 请求对象
     * @return AsyncInvoker<ListSparseBackupPolicyRequest, ListSparseBackupPolicyResponse>
     */
    public AsyncInvoker<ListSparseBackupPolicyRequest, ListSparseBackupPolicyResponse> listSparseBackupPolicyAsyncInvoker(
        ListSparseBackupPolicyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listSparseBackupPolicy, hcClient);
    }

    /**
     * 查询SQL限流列表
     *
     * 查询SQL限流列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSqlLimitRequest 请求对象
     * @return CompletableFuture<ListSqlLimitResponse>
     */
    public CompletableFuture<ListSqlLimitResponse> listSqlLimitAsync(ListSqlLimitRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listSqlLimit);
    }

    /**
     * 查询SQL限流列表
     *
     * 查询SQL限流列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSqlLimitRequest 请求对象
     * @return AsyncInvoker<ListSqlLimitRequest, ListSqlLimitResponse>
     */
    public AsyncInvoker<ListSqlLimitRequest, ListSqlLimitResponse> listSqlLimitAsyncInvoker(
        ListSqlLimitRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listSqlLimit, hcClient);
    }

    /**
     * 获取SSL证书下载地址
     *
     * 获取SSL证书下载地址
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSslCertDownloadLinkRequest 请求对象
     * @return CompletableFuture<ListSslCertDownloadLinkResponse>
     */
    public CompletableFuture<ListSslCertDownloadLinkResponse> listSslCertDownloadLinkAsync(
        ListSslCertDownloadLinkRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listSslCertDownloadLink);
    }

    /**
     * 获取SSL证书下载地址
     *
     * 获取SSL证书下载地址
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSslCertDownloadLinkRequest 请求对象
     * @return AsyncInvoker<ListSslCertDownloadLinkRequest, ListSslCertDownloadLinkResponse>
     */
    public AsyncInvoker<ListSslCertDownloadLinkRequest, ListSslCertDownloadLinkResponse> listSslCertDownloadLinkAsyncInvoker(
        ListSslCertDownloadLinkRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listSslCertDownloadLink, hcClient);
    }

    /**
     * 查询数据库磁盘类型
     *
     * 查询数据库磁盘类型。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListStorageTypesRequest 请求对象
     * @return CompletableFuture<ListStorageTypesResponse>
     */
    public CompletableFuture<ListStorageTypesResponse> listStorageTypesAsync(ListStorageTypesRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listStorageTypes);
    }

    /**
     * 查询数据库磁盘类型
     *
     * 查询数据库磁盘类型。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListStorageTypesRequest 请求对象
     * @return AsyncInvoker<ListStorageTypesRequest, ListStorageTypesResponse>
     */
    public AsyncInvoker<ListStorageTypesRequest, ListStorageTypesResponse> listStorageTypesAsyncInvoker(
        ListStorageTypesRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listStorageTypes, hcClient);
    }

    /**
     * 查询即时任务列表
     *
     * 查询即时任务列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListTasksRequest 请求对象
     * @return CompletableFuture<ListTasksResponse>
     */
    public CompletableFuture<ListTasksResponse> listTasksAsync(ListTasksRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listTasks);
    }

    /**
     * 查询即时任务列表
     *
     * 查询即时任务列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListTasksRequest 请求对象
     * @return AsyncInvoker<ListTasksRequest, ListTasksResponse>
     */
    public AsyncInvoker<ListTasksRequest, ListTasksResponse> listTasksAsyncInvoker(ListTasksRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listTasks, hcClient);
    }

    /**
     * 查询TOP SQL相关信息
     *
     * 查询TOP SQL相关信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListTopSqlsRequest 请求对象
     * @return CompletableFuture<ListTopSqlsResponse>
     */
    public CompletableFuture<ListTopSqlsResponse> listTopSqlsAsync(ListTopSqlsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listTopSqls);
    }

    /**
     * 查询TOP SQL相关信息
     *
     * 查询TOP SQL相关信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListTopSqlsRequest 请求对象
     * @return AsyncInvoker<ListTopSqlsRequest, ListTopSqlsResponse>
     */
    public AsyncInvoker<ListTopSqlsRequest, ListTopSqlsResponse> listTopSqlsAsyncInvoker(ListTopSqlsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listTopSqls, hcClient);
    }

    /**
     * 查询高级备份策略
     *
     * 查询高级备份策略，可查看自定义稀疏备份等
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListUpdateBackupEnhancePolicyRequest 请求对象
     * @return CompletableFuture<ListUpdateBackupEnhancePolicyResponse>
     */
    public CompletableFuture<ListUpdateBackupEnhancePolicyResponse> listUpdateBackupEnhancePolicyAsync(
        ListUpdateBackupEnhancePolicyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listUpdateBackupEnhancePolicy);
    }

    /**
     * 查询高级备份策略
     *
     * 查询高级备份策略，可查看自定义稀疏备份等
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListUpdateBackupEnhancePolicyRequest 请求对象
     * @return AsyncInvoker<ListUpdateBackupEnhancePolicyRequest, ListUpdateBackupEnhancePolicyResponse>
     */
    public AsyncInvoker<ListUpdateBackupEnhancePolicyRequest, ListUpdateBackupEnhancePolicyResponse> listUpdateBackupEnhancePolicyAsyncInvoker(
        ListUpdateBackupEnhancePolicyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listUpdateBackupEnhancePolicy, hcClient);
    }

    /**
     * 查询实例大版本升级历史信息
     *
     * 查询实例大版本升级历史信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListUpgradeHistoriesRequest 请求对象
     * @return CompletableFuture<ListUpgradeHistoriesResponse>
     */
    public CompletableFuture<ListUpgradeHistoriesResponse> listUpgradeHistoriesAsync(
        ListUpgradeHistoriesRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listUpgradeHistories);
    }

    /**
     * 查询实例大版本升级历史信息
     *
     * 查询实例大版本升级历史信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListUpgradeHistoriesRequest 请求对象
     * @return AsyncInvoker<ListUpgradeHistoriesRequest, ListUpgradeHistoriesResponse>
     */
    public AsyncInvoker<ListUpgradeHistoriesRequest, ListUpgradeHistoriesResponse> listUpgradeHistoriesAsyncInvoker(
        ListUpgradeHistoriesRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listUpgradeHistories, hcClient);
    }

    /**
     * 查询实例的磁盘信息
     *
     * 查询实例的磁盘信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListVolumeInfoRequest 请求对象
     * @return CompletableFuture<ListVolumeInfoResponse>
     */
    public CompletableFuture<ListVolumeInfoResponse> listVolumeInfoAsync(ListVolumeInfoRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listVolumeInfo);
    }

    /**
     * 查询实例的磁盘信息
     *
     * 查询实例的磁盘信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListVolumeInfoRequest 请求对象
     * @return AsyncInvoker<ListVolumeInfoRequest, ListVolumeInfoResponse>
     */
    public AsyncInvoker<ListVolumeInfoRequest, ListVolumeInfoResponse> listVolumeInfoAsyncInvoker(
        ListVolumeInfoRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listVolumeInfo, hcClient);
    }

    /**
     * 查询扩展日志文件列表
     *
     * 查询扩展日志文件列表。
     * 查询扩展日志文件列表，可以调用接口/v3/{project_id}/instances/{instance_id}/xellog-download 获取扩展日志下载链接
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListXellogFilesRequest 请求对象
     * @return CompletableFuture<ListXellogFilesResponse>
     */
    public CompletableFuture<ListXellogFilesResponse> listXellogFilesAsync(ListXellogFilesRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listXellogFiles);
    }

    /**
     * 查询扩展日志文件列表
     *
     * 查询扩展日志文件列表。
     * 查询扩展日志文件列表，可以调用接口/v3/{project_id}/instances/{instance_id}/xellog-download 获取扩展日志下载链接
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListXellogFilesRequest 请求对象
     * @return AsyncInvoker<ListXellogFilesRequest, ListXellogFilesResponse>
     */
    public AsyncInvoker<ListXellogFilesRequest, ListXellogFilesResponse> listXellogFilesAsyncInvoker(
        ListXellogFilesRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listXellogFiles, hcClient);
    }

    /**
     * 迁移主备实例的备机
     *
     * 迁移主备实例的备机
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request MigrateFollowerRequest 请求对象
     * @return CompletableFuture<MigrateFollowerResponse>
     */
    public CompletableFuture<MigrateFollowerResponse> migrateFollowerAsync(MigrateFollowerRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.migrateFollower);
    }

    /**
     * 迁移主备实例的备机
     *
     * 迁移主备实例的备机
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request MigrateFollowerRequest 请求对象
     * @return AsyncInvoker<MigrateFollowerRequest, MigrateFollowerResponse>
     */
    public AsyncInvoker<MigrateFollowerRequest, MigrateFollowerResponse> migrateFollowerAsyncInvoker(
        MigrateFollowerRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.migrateFollower, hcClient);
    }

    /**
     * 设置备份加密开关
     *
     * 设置备份加密开关
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ModifyNewBackupEncryptRequest 请求对象
     * @return CompletableFuture<ModifyNewBackupEncryptResponse>
     */
    public CompletableFuture<ModifyNewBackupEncryptResponse> modifyNewBackupEncryptAsync(
        ModifyNewBackupEncryptRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.modifyNewBackupEncrypt);
    }

    /**
     * 设置备份加密开关
     *
     * 设置备份加密开关
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ModifyNewBackupEncryptRequest 请求对象
     * @return AsyncInvoker<ModifyNewBackupEncryptRequest, ModifyNewBackupEncryptResponse>
     */
    public AsyncInvoker<ModifyNewBackupEncryptRequest, ModifyNewBackupEncryptResponse> modifyNewBackupEncryptAsyncInvoker(
        ModifyNewBackupEncryptRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.modifyNewBackupEncrypt, hcClient);
    }

    /**
     * 修改pg_hba.conf文件的单个或多个配置
     *
     * 修改/新增pg_hba.conf文件的单个或多个配置，以priority做唯一标识，priority不存在的新增，存在的修改
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ModifyPostgresqlHbaConfRequest 请求对象
     * @return CompletableFuture<ModifyPostgresqlHbaConfResponse>
     */
    public CompletableFuture<ModifyPostgresqlHbaConfResponse> modifyPostgresqlHbaConfAsync(
        ModifyPostgresqlHbaConfRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.modifyPostgresqlHbaConf);
    }

    /**
     * 修改pg_hba.conf文件的单个或多个配置
     *
     * 修改/新增pg_hba.conf文件的单个或多个配置，以priority做唯一标识，priority不存在的新增，存在的修改
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ModifyPostgresqlHbaConfRequest 请求对象
     * @return AsyncInvoker<ModifyPostgresqlHbaConfRequest, ModifyPostgresqlHbaConfResponse>
     */
    public AsyncInvoker<ModifyPostgresqlHbaConfRequest, ModifyPostgresqlHbaConfResponse> modifyPostgresqlHbaConfAsyncInvoker(
        ModifyPostgresqlHbaConfRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.modifyPostgresqlHbaConf, hcClient);
    }

    /**
     * 设置读写分离路由模式
     *
     * 设置读写分离路由模式。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ModifyRdSforMySqlProxyRouteModeRequest 请求对象
     * @return CompletableFuture<ModifyRdSforMySqlProxyRouteModeResponse>
     */
    public CompletableFuture<ModifyRdSforMySqlProxyRouteModeResponse> modifyRdSforMySqlProxyRouteModeAsync(
        ModifyRdSforMySqlProxyRouteModeRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.modifyRdSforMySqlProxyRouteMode);
    }

    /**
     * 设置读写分离路由模式
     *
     * 设置读写分离路由模式。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ModifyRdSforMySqlProxyRouteModeRequest 请求对象
     * @return AsyncInvoker<ModifyRdSforMySqlProxyRouteModeRequest, ModifyRdSforMySqlProxyRouteModeResponse>
     */
    public AsyncInvoker<ModifyRdSforMySqlProxyRouteModeRequest, ModifyRdSforMySqlProxyRouteModeResponse> modifyRdSforMySqlProxyRouteModeAsyncInvoker(
        ModifyRdSforMySqlProxyRouteModeRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.modifyRdSforMySqlProxyRouteMode, hcClient);
    }

    /**
     * 备机顶替只读节点
     *
     * 备机顶替只读节点。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NotifyReplaceNodeRequest 请求对象
     * @return CompletableFuture<NotifyReplaceNodeResponse>
     */
    public CompletableFuture<NotifyReplaceNodeResponse> notifyReplaceNodeAsync(NotifyReplaceNodeRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.notifyReplaceNode);
    }

    /**
     * 备机顶替只读节点
     *
     * 备机顶替只读节点。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NotifyReplaceNodeRequest 请求对象
     * @return AsyncInvoker<NotifyReplaceNodeRequest, NotifyReplaceNodeResponse>
     */
    public AsyncInvoker<NotifyReplaceNodeRequest, NotifyReplaceNodeResponse> notifyReplaceNodeAsyncInvoker(
        NotifyReplaceNodeRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.notifyReplaceNode, hcClient);
    }

    /**
     * 查询未加密实例是否打开备份加密开关
     *
     * 查询未加密实例是否打开备份加密开关
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request QueryNewBackupEncryptionRequest 请求对象
     * @return CompletableFuture<QueryNewBackupEncryptionResponse>
     */
    public CompletableFuture<QueryNewBackupEncryptionResponse> queryNewBackupEncryptionAsync(
        QueryNewBackupEncryptionRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.queryNewBackupEncryption);
    }

    /**
     * 查询未加密实例是否打开备份加密开关
     *
     * 查询未加密实例是否打开备份加密开关
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request QueryNewBackupEncryptionRequest 请求对象
     * @return AsyncInvoker<QueryNewBackupEncryptionRequest, QueryNewBackupEncryptionResponse>
     */
    public AsyncInvoker<QueryNewBackupEncryptionRequest, QueryNewBackupEncryptionResponse> queryNewBackupEncryptionAsyncInvoker(
        QueryNewBackupEncryptionRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.queryNewBackupEncryption, hcClient);
    }

    /**
     * 重置自定义参数模板
     *
     * 重置自定义参数模板
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ResetConfigurationRequest 请求对象
     * @return CompletableFuture<ResetConfigurationResponse>
     */
    public CompletableFuture<ResetConfigurationResponse> resetConfigurationAsync(ResetConfigurationRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.resetConfiguration);
    }

    /**
     * 重置自定义参数模板
     *
     * 重置自定义参数模板
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ResetConfigurationRequest 请求对象
     * @return AsyncInvoker<ResetConfigurationRequest, ResetConfigurationResponse>
     */
    public AsyncInvoker<ResetConfigurationRequest, ResetConfigurationResponse> resetConfigurationAsyncInvoker(
        ResetConfigurationRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.resetConfiguration, hcClient);
    }

    /**
     * 恢复到已有实例
     *
     * 恢复到已有实例。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RestoreExistInstanceRequest 请求对象
     * @return CompletableFuture<RestoreExistInstanceResponse>
     */
    public CompletableFuture<RestoreExistInstanceResponse> restoreExistInstanceAsync(
        RestoreExistInstanceRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.restoreExistInstance);
    }

    /**
     * 恢复到已有实例
     *
     * 恢复到已有实例。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RestoreExistInstanceRequest 请求对象
     * @return AsyncInvoker<RestoreExistInstanceRequest, RestoreExistInstanceResponse>
     */
    public AsyncInvoker<RestoreExistInstanceRequest, RestoreExistInstanceResponse> restoreExistInstanceAsyncInvoker(
        RestoreExistInstanceRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.restoreExistInstance, hcClient);
    }

    /**
     * 延迟库只读，恢复库到主实例
     *
     * 延迟库只读，恢复库到主实例
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RestoreLogReplayDatabaseRequest 请求对象
     * @return CompletableFuture<RestoreLogReplayDatabaseResponse>
     */
    public CompletableFuture<RestoreLogReplayDatabaseResponse> restoreLogReplayDatabaseAsync(
        RestoreLogReplayDatabaseRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.restoreLogReplayDatabase);
    }

    /**
     * 延迟库只读，恢复库到主实例
     *
     * 延迟库只读，恢复库到主实例
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RestoreLogReplayDatabaseRequest 请求对象
     * @return AsyncInvoker<RestoreLogReplayDatabaseRequest, RestoreLogReplayDatabaseResponse>
     */
    public AsyncInvoker<RestoreLogReplayDatabaseRequest, RestoreLogReplayDatabaseResponse> restoreLogReplayDatabaseAsyncInvoker(
        RestoreLogReplayDatabaseRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.restoreLogReplayDatabase, hcClient);
    }

    /**
     * 表级时间点恢复(MySQL)
     *
     * 表级时间点恢复(MySQL)。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RestoreTablesRequest 请求对象
     * @return CompletableFuture<RestoreTablesResponse>
     */
    public CompletableFuture<RestoreTablesResponse> restoreTablesAsync(RestoreTablesRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.restoreTables);
    }

    /**
     * 表级时间点恢复(MySQL)
     *
     * 表级时间点恢复(MySQL)。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RestoreTablesRequest 请求对象
     * @return AsyncInvoker<RestoreTablesRequest, RestoreTablesResponse>
     */
    public AsyncInvoker<RestoreTablesRequest, RestoreTablesResponse> restoreTablesAsyncInvoker(
        RestoreTablesRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.restoreTables, hcClient);
    }

    /**
     * 表级时间点恢复(MySQL)
     *
     * 表级时间点恢复(MySQL)。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RestoreTablesNewRequest 请求对象
     * @return CompletableFuture<RestoreTablesNewResponse>
     */
    public CompletableFuture<RestoreTablesNewResponse> restoreTablesNewAsync(RestoreTablesNewRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.restoreTablesNew);
    }

    /**
     * 表级时间点恢复(MySQL)
     *
     * 表级时间点恢复(MySQL)。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RestoreTablesNewRequest 请求对象
     * @return AsyncInvoker<RestoreTablesNewRequest, RestoreTablesNewResponse>
     */
    public AsyncInvoker<RestoreTablesNewRequest, RestoreTablesNewResponse> restoreTablesNewAsyncInvoker(
        RestoreTablesNewRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.restoreTablesNew, hcClient);
    }

    /**
     * 恢复到已有实例
     *
     * 恢复到已有实例。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RestoreToExistingInstanceRequest 请求对象
     * @return CompletableFuture<RestoreToExistingInstanceResponse>
     */
    public CompletableFuture<RestoreToExistingInstanceResponse> restoreToExistingInstanceAsync(
        RestoreToExistingInstanceRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.restoreToExistingInstance);
    }

    /**
     * 恢复到已有实例
     *
     * 恢复到已有实例。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RestoreToExistingInstanceRequest 请求对象
     * @return AsyncInvoker<RestoreToExistingInstanceRequest, RestoreToExistingInstanceResponse>
     */
    public AsyncInvoker<RestoreToExistingInstanceRequest, RestoreToExistingInstanceResponse> restoreToExistingInstanceAsyncInvoker(
        RestoreToExistingInstanceRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.restoreToExistingInstance, hcClient);
    }

    /**
     * 设置审计日志策略
     *
     * 设置审计日志策略。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetAuditlogPolicyRequest 请求对象
     * @return CompletableFuture<SetAuditlogPolicyResponse>
     */
    public CompletableFuture<SetAuditlogPolicyResponse> setAuditlogPolicyAsync(SetAuditlogPolicyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.setAuditlogPolicy);
    }

    /**
     * 设置审计日志策略
     *
     * 设置审计日志策略。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetAuditlogPolicyRequest 请求对象
     * @return AsyncInvoker<SetAuditlogPolicyRequest, SetAuditlogPolicyResponse>
     */
    public AsyncInvoker<SetAuditlogPolicyRequest, SetAuditlogPolicyResponse> setAuditlogPolicyAsyncInvoker(
        SetAuditlogPolicyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.setAuditlogPolicy, hcClient);
    }

    /**
     * 设置自动扩容策略
     *
     * 设置实例存储空间自动扩容策略，按扩容量扣除存储费用。
     * 可用存储空间小于设置值或者10GB时，自动扩容当前存储空间的15%（非10倍数向上取整，账户余额不足，会导致自动扩容失败）。
     * 设置只读实例自动扩容与主实例自动扩容互不影响，对只读实例设置自动扩容时，可选择大于或等于主实例的存储空间。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetAutoEnlargePolicyRequest 请求对象
     * @return CompletableFuture<SetAutoEnlargePolicyResponse>
     */
    public CompletableFuture<SetAutoEnlargePolicyResponse> setAutoEnlargePolicyAsync(
        SetAutoEnlargePolicyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.setAutoEnlargePolicy);
    }

    /**
     * 设置自动扩容策略
     *
     * 设置实例存储空间自动扩容策略，按扩容量扣除存储费用。
     * 可用存储空间小于设置值或者10GB时，自动扩容当前存储空间的15%（非10倍数向上取整，账户余额不足，会导致自动扩容失败）。
     * 设置只读实例自动扩容与主实例自动扩容互不影响，对只读实例设置自动扩容时，可选择大于或等于主实例的存储空间。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetAutoEnlargePolicyRequest 请求对象
     * @return AsyncInvoker<SetAutoEnlargePolicyRequest, SetAutoEnlargePolicyResponse>
     */
    public AsyncInvoker<SetAutoEnlargePolicyRequest, SetAutoEnlargePolicyResponse> setAutoEnlargePolicyAsyncInvoker(
        SetAutoEnlargePolicyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.setAutoEnlargePolicy, hcClient);
    }

    /**
     * 修改自动变配策略
     *
     * 修改自动变配的策略，包括自动升配和降配。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetAutoScalingPolicyRequest 请求对象
     * @return CompletableFuture<SetAutoScalingPolicyResponse>
     */
    public CompletableFuture<SetAutoScalingPolicyResponse> setAutoScalingPolicyAsync(
        SetAutoScalingPolicyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.setAutoScalingPolicy);
    }

    /**
     * 修改自动变配策略
     *
     * 修改自动变配的策略，包括自动升配和降配。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetAutoScalingPolicyRequest 请求对象
     * @return AsyncInvoker<SetAutoScalingPolicyRequest, SetAutoScalingPolicyResponse>
     */
    public AsyncInvoker<SetAutoScalingPolicyRequest, SetAutoScalingPolicyResponse> setAutoScalingPolicyAsyncInvoker(
        SetAutoScalingPolicyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.setAutoScalingPolicy, hcClient);
    }

    /**
     * 设置实例内核小版本自动升级策略
     *
     * 设置实例内核小版本自动升级策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetAutoUpgradePolicyRequest 请求对象
     * @return CompletableFuture<SetAutoUpgradePolicyResponse>
     */
    public CompletableFuture<SetAutoUpgradePolicyResponse> setAutoUpgradePolicyAsync(
        SetAutoUpgradePolicyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.setAutoUpgradePolicy);
    }

    /**
     * 设置实例内核小版本自动升级策略
     *
     * 设置实例内核小版本自动升级策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetAutoUpgradePolicyRequest 请求对象
     * @return AsyncInvoker<SetAutoUpgradePolicyRequest, SetAutoUpgradePolicyResponse>
     */
    public AsyncInvoker<SetAutoUpgradePolicyRequest, SetAutoUpgradePolicyResponse> setAutoUpgradePolicyAsyncInvoker(
        SetAutoUpgradePolicyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.setAutoUpgradePolicy, hcClient);
    }

    /**
     * 设置自动备份策略
     *
     * 设置自动备份策略。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetBackupPolicyRequest 请求对象
     * @return CompletableFuture<SetBackupPolicyResponse>
     */
    public CompletableFuture<SetBackupPolicyResponse> setBackupPolicyAsync(SetBackupPolicyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.setBackupPolicy);
    }

    /**
     * 设置自动备份策略
     *
     * 设置自动备份策略。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetBackupPolicyRequest 请求对象
     * @return AsyncInvoker<SetBackupPolicyRequest, SetBackupPolicyResponse>
     */
    public AsyncInvoker<SetBackupPolicyRequest, SetBackupPolicyResponse> setBackupPolicyAsyncInvoker(
        SetBackupPolicyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.setBackupPolicy, hcClient);
    }

    /**
     * 设置备份保留策略
     *
     * 设置备份保留策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetBackupRetainPolicyRequest 请求对象
     * @return CompletableFuture<SetBackupRetainPolicyResponse>
     */
    public CompletableFuture<SetBackupRetainPolicyResponse> setBackupRetainPolicyAsync(
        SetBackupRetainPolicyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.setBackupRetainPolicy);
    }

    /**
     * 设置备份保留策略
     *
     * 设置备份保留策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetBackupRetainPolicyRequest 请求对象
     * @return AsyncInvoker<SetBackupRetainPolicyRequest, SetBackupRetainPolicyResponse>
     */
    public AsyncInvoker<SetBackupRetainPolicyRequest, SetBackupRetainPolicyResponse> setBackupRetainPolicyAsyncInvoker(
        SetBackupRetainPolicyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.setBackupRetainPolicy, hcClient);
    }

    /**
     * 设置binlog本地保留时长
     *
     * 修改指定实例的binlog本地保留时长。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetBinlogClearPolicyRequest 请求对象
     * @return CompletableFuture<SetBinlogClearPolicyResponse>
     */
    public CompletableFuture<SetBinlogClearPolicyResponse> setBinlogClearPolicyAsync(
        SetBinlogClearPolicyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.setBinlogClearPolicy);
    }

    /**
     * 设置binlog本地保留时长
     *
     * 修改指定实例的binlog本地保留时长。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetBinlogClearPolicyRequest 请求对象
     * @return AsyncInvoker<SetBinlogClearPolicyRequest, SetBinlogClearPolicyResponse>
     */
    public AsyncInvoker<SetBinlogClearPolicyRequest, SetBinlogClearPolicyResponse> setBinlogClearPolicyAsyncInvoker(
        SetBinlogClearPolicyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.setBinlogClearPolicy, hcClient);
    }

    /**
     * 重启数据库代理
     *
     * 重启数据库代理。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetInstancesProxyRestartRequest 请求对象
     * @return CompletableFuture<SetInstancesProxyRestartResponse>
     */
    public CompletableFuture<SetInstancesProxyRestartResponse> setInstancesProxyRestartAsync(
        SetInstancesProxyRestartRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.setInstancesProxyRestart);
    }

    /**
     * 重启数据库代理
     *
     * 重启数据库代理。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetInstancesProxyRestartRequest 请求对象
     * @return AsyncInvoker<SetInstancesProxyRestartRequest, SetInstancesProxyRestartResponse>
     */
    public AsyncInvoker<SetInstancesProxyRestartRequest, SetInstancesProxyRestartResponse> setInstancesProxyRestartAsyncInvoker(
        SetInstancesProxyRestartRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.setInstancesProxyRestart, hcClient);
    }

    /**
     * 关联LTS配置信息
     *
     * 关联LTS配置信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetLogLtsConfigsRequest 请求对象
     * @return CompletableFuture<SetLogLtsConfigsResponse>
     */
    public CompletableFuture<SetLogLtsConfigsResponse> setLogLtsConfigsAsync(SetLogLtsConfigsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.setLogLtsConfigs);
    }

    /**
     * 关联LTS配置信息
     *
     * 关联LTS配置信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetLogLtsConfigsRequest 请求对象
     * @return AsyncInvoker<SetLogLtsConfigsRequest, SetLogLtsConfigsResponse>
     */
    public AsyncInvoker<SetLogLtsConfigsRequest, SetLogLtsConfigsResponse> setLogLtsConfigsAsyncInvoker(
        SetLogLtsConfigsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.setLogLtsConfigs, hcClient);
    }

    /**
     * 设置跨区域备份策略
     *
     * 设置跨区域备份策略。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetOffSiteBackupPolicyRequest 请求对象
     * @return CompletableFuture<SetOffSiteBackupPolicyResponse>
     */
    public CompletableFuture<SetOffSiteBackupPolicyResponse> setOffSiteBackupPolicyAsync(
        SetOffSiteBackupPolicyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.setOffSiteBackupPolicy);
    }

    /**
     * 设置跨区域备份策略
     *
     * 设置跨区域备份策略。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetOffSiteBackupPolicyRequest 请求对象
     * @return AsyncInvoker<SetOffSiteBackupPolicyRequest, SetOffSiteBackupPolicyResponse>
     */
    public AsyncInvoker<SetOffSiteBackupPolicyRequest, SetOffSiteBackupPolicyResponse> setOffSiteBackupPolicyAsyncInvoker(
        SetOffSiteBackupPolicyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.setOffSiteBackupPolicy, hcClient);
    }

    /**
     * 设置内核故障的处理策略
     *
     * 设置内核故障的处理策略：优先切换或优先修复。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetRdsDBFaultPolicyRequest 请求对象
     * @return CompletableFuture<SetRdsDBFaultPolicyResponse>
     */
    public CompletableFuture<SetRdsDBFaultPolicyResponse> setRdsDBFaultPolicyAsync(SetRdsDBFaultPolicyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.setRdsDBFaultPolicy);
    }

    /**
     * 设置内核故障的处理策略
     *
     * 设置内核故障的处理策略：优先切换或优先修复。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetRdsDBFaultPolicyRequest 请求对象
     * @return AsyncInvoker<SetRdsDBFaultPolicyRequest, SetRdsDBFaultPolicyResponse>
     */
    public AsyncInvoker<SetRdsDBFaultPolicyRequest, SetRdsDBFaultPolicyResponse> setRdsDBFaultPolicyAsyncInvoker(
        SetRdsDBFaultPolicyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.setRdsDBFaultPolicy, hcClient);
    }

    /**
     * 设置秒级监控策略
     *
     * 设置实例秒级监控策略，约五分钟后生效，对于1秒监控和5秒监控，计费方式为按需付费（每小时扣费一次）。
     * 设置只读实例秒级监控与主实例互不影响。
     * 规格变更到4U以下的实例，秒级监控功能会自动关闭。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetSecondLevelMonitorRequest 请求对象
     * @return CompletableFuture<SetSecondLevelMonitorResponse>
     */
    public CompletableFuture<SetSecondLevelMonitorResponse> setSecondLevelMonitorAsync(
        SetSecondLevelMonitorRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.setSecondLevelMonitor);
    }

    /**
     * 设置秒级监控策略
     *
     * 设置实例秒级监控策略，约五分钟后生效，对于1秒监控和5秒监控，计费方式为按需付费（每小时扣费一次）。
     * 设置只读实例秒级监控与主实例互不影响。
     * 规格变更到4U以下的实例，秒级监控功能会自动关闭。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetSecondLevelMonitorRequest 请求对象
     * @return AsyncInvoker<SetSecondLevelMonitorRequest, SetSecondLevelMonitorResponse>
     */
    public AsyncInvoker<SetSecondLevelMonitorRequest, SetSecondLevelMonitorResponse> setSecondLevelMonitorAsyncInvoker(
        SetSecondLevelMonitorRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.setSecondLevelMonitor, hcClient);
    }

    /**
     * 修改安全组
     *
     * 修改安全组
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetSecurityGroupRequest 请求对象
     * @return CompletableFuture<SetSecurityGroupResponse>
     */
    public CompletableFuture<SetSecurityGroupResponse> setSecurityGroupAsync(SetSecurityGroupRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.setSecurityGroup);
    }

    /**
     * 修改安全组
     *
     * 修改安全组
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetSecurityGroupRequest 请求对象
     * @return AsyncInvoker<SetSecurityGroupRequest, SetSecurityGroupResponse>
     */
    public AsyncInvoker<SetSecurityGroupRequest, SetSecurityGroupResponse> setSecurityGroupAsyncInvoker(
        SetSecurityGroupRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.setSecurityGroup, hcClient);
    }

    /**
     * 慢日志敏感信息的开关
     *
     * V3慢日志敏感信息的开关
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetSensitiveSlowLogRequest 请求对象
     * @return CompletableFuture<SetSensitiveSlowLogResponse>
     */
    public CompletableFuture<SetSensitiveSlowLogResponse> setSensitiveSlowLogAsync(SetSensitiveSlowLogRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.setSensitiveSlowLog);
    }

    /**
     * 慢日志敏感信息的开关
     *
     * V3慢日志敏感信息的开关
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetSensitiveSlowLogRequest 请求对象
     * @return AsyncInvoker<SetSensitiveSlowLogRequest, SetSensitiveSlowLogResponse>
     */
    public AsyncInvoker<SetSensitiveSlowLogRequest, SetSensitiveSlowLogResponse> setSensitiveSlowLogAsyncInvoker(
        SetSensitiveSlowLogRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.setSensitiveSlowLog, hcClient);
    }

    /**
     * 设置自动转储策略
     *
     * 设置自动转储策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetTransferPolicyRequest 请求对象
     * @return CompletableFuture<SetTransferPolicyResponse>
     */
    public CompletableFuture<SetTransferPolicyResponse> setTransferPolicyAsync(SetTransferPolicyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.setTransferPolicy);
    }

    /**
     * 设置自动转储策略
     *
     * 设置自动转储策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetTransferPolicyRequest 请求对象
     * @return AsyncInvoker<SetTransferPolicyRequest, SetTransferPolicyResponse>
     */
    public AsyncInvoker<SetTransferPolicyRequest, SetTransferPolicyResponse> setTransferPolicyAsyncInvoker(
        SetTransferPolicyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.setTransferPolicy, hcClient);
    }

    /**
     * 生成审计日志下载链接
     *
     * 生成审计日志下载链接。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowAuditlogDownloadLinkRequest 请求对象
     * @return CompletableFuture<ShowAuditlogDownloadLinkResponse>
     */
    public CompletableFuture<ShowAuditlogDownloadLinkResponse> showAuditlogDownloadLinkAsync(
        ShowAuditlogDownloadLinkRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showAuditlogDownloadLink);
    }

    /**
     * 生成审计日志下载链接
     *
     * 生成审计日志下载链接。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowAuditlogDownloadLinkRequest 请求对象
     * @return AsyncInvoker<ShowAuditlogDownloadLinkRequest, ShowAuditlogDownloadLinkResponse>
     */
    public AsyncInvoker<ShowAuditlogDownloadLinkRequest, ShowAuditlogDownloadLinkResponse> showAuditlogDownloadLinkAsyncInvoker(
        ShowAuditlogDownloadLinkRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showAuditlogDownloadLink, hcClient);
    }

    /**
     * 查询审计日志策略
     *
     * 查询审计日志策略。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowAuditlogPolicyRequest 请求对象
     * @return CompletableFuture<ShowAuditlogPolicyResponse>
     */
    public CompletableFuture<ShowAuditlogPolicyResponse> showAuditlogPolicyAsync(ShowAuditlogPolicyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showAuditlogPolicy);
    }

    /**
     * 查询审计日志策略
     *
     * 查询审计日志策略。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowAuditlogPolicyRequest 请求对象
     * @return AsyncInvoker<ShowAuditlogPolicyRequest, ShowAuditlogPolicyResponse>
     */
    public AsyncInvoker<ShowAuditlogPolicyRequest, ShowAuditlogPolicyResponse> showAuditlogPolicyAsyncInvoker(
        ShowAuditlogPolicyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showAuditlogPolicy, hcClient);
    }

    /**
     * 查询自动扩容策略
     *
     * 查询实例存储空间自动扩容策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowAutoEnlargePolicyRequest 请求对象
     * @return CompletableFuture<ShowAutoEnlargePolicyResponse>
     */
    public CompletableFuture<ShowAutoEnlargePolicyResponse> showAutoEnlargePolicyAsync(
        ShowAutoEnlargePolicyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showAutoEnlargePolicy);
    }

    /**
     * 查询自动扩容策略
     *
     * 查询实例存储空间自动扩容策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowAutoEnlargePolicyRequest 请求对象
     * @return AsyncInvoker<ShowAutoEnlargePolicyRequest, ShowAutoEnlargePolicyResponse>
     */
    public AsyncInvoker<ShowAutoEnlargePolicyRequest, ShowAutoEnlargePolicyResponse> showAutoEnlargePolicyAsyncInvoker(
        ShowAutoEnlargePolicyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showAutoEnlargePolicy, hcClient);
    }

    /**
     * 查询实例内核小版本自动升级策略
     *
     * 查询实例内核小版本自动升级策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowAutoUpgradePolicyRequest 请求对象
     * @return CompletableFuture<ShowAutoUpgradePolicyResponse>
     */
    public CompletableFuture<ShowAutoUpgradePolicyResponse> showAutoUpgradePolicyAsync(
        ShowAutoUpgradePolicyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showAutoUpgradePolicy);
    }

    /**
     * 查询实例内核小版本自动升级策略
     *
     * 查询实例内核小版本自动升级策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowAutoUpgradePolicyRequest 请求对象
     * @return AsyncInvoker<ShowAutoUpgradePolicyRequest, ShowAutoUpgradePolicyResponse>
     */
    public AsyncInvoker<ShowAutoUpgradePolicyRequest, ShowAutoUpgradePolicyResponse> showAutoUpgradePolicyAsyncInvoker(
        ShowAutoUpgradePolicyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showAutoUpgradePolicy, hcClient);
    }

    /**
     * 查询可用于搭建容灾的主实例或灾备实例
     *
     * 查询可用于搭建容灾的主实例或灾备实例。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowAvailableBuildDrInstanceRequest 请求对象
     * @return CompletableFuture<ShowAvailableBuildDrInstanceResponse>
     */
    public CompletableFuture<ShowAvailableBuildDrInstanceResponse> showAvailableBuildDrInstanceAsync(
        ShowAvailableBuildDrInstanceRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showAvailableBuildDrInstance);
    }

    /**
     * 查询可用于搭建容灾的主实例或灾备实例
     *
     * 查询可用于搭建容灾的主实例或灾备实例。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowAvailableBuildDrInstanceRequest 请求对象
     * @return AsyncInvoker<ShowAvailableBuildDrInstanceRequest, ShowAvailableBuildDrInstanceResponse>
     */
    public AsyncInvoker<ShowAvailableBuildDrInstanceRequest, ShowAvailableBuildDrInstanceResponse> showAvailableBuildDrInstanceAsyncInvoker(
        ShowAvailableBuildDrInstanceRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showAvailableBuildDrInstance, hcClient);
    }

    /**
     * 查询云耀实例的VPC服务信息
     *
     * 查询云耀实例的VPC服务信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowAvailableCorsVpcsRequest 请求对象
     * @return CompletableFuture<ShowAvailableCorsVpcsResponse>
     */
    public CompletableFuture<ShowAvailableCorsVpcsResponse> showAvailableCorsVpcsAsync(
        ShowAvailableCorsVpcsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showAvailableCorsVpcs);
    }

    /**
     * 查询云耀实例的VPC服务信息
     *
     * 查询云耀实例的VPC服务信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowAvailableCorsVpcsRequest 请求对象
     * @return AsyncInvoker<ShowAvailableCorsVpcsRequest, ShowAvailableCorsVpcsResponse>
     */
    public AsyncInvoker<ShowAvailableCorsVpcsRequest, ShowAvailableCorsVpcsResponse> showAvailableCorsVpcsAsyncInvoker(
        ShowAvailableCorsVpcsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showAvailableCorsVpcs, hcClient);
    }

    /**
     * 查询实例可升级的目标版本
     *
     * 查询实例可升级的目标版本
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowAvailableVersionRequest 请求对象
     * @return CompletableFuture<ShowAvailableVersionResponse>
     */
    public CompletableFuture<ShowAvailableVersionResponse> showAvailableVersionAsync(
        ShowAvailableVersionRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showAvailableVersion);
    }

    /**
     * 查询实例可升级的目标版本
     *
     * 查询实例可升级的目标版本
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowAvailableVersionRequest 请求对象
     * @return AsyncInvoker<ShowAvailableVersionRequest, ShowAvailableVersionResponse>
     */
    public AsyncInvoker<ShowAvailableVersionRequest, ShowAvailableVersionResponse> showAvailableVersionAsyncInvoker(
        ShowAvailableVersionRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showAvailableVersion, hcClient);
    }

    /**
     * 查询实例备份方式（PostgreSQL）
     *
     * 查询备份管理配置接口。目前支持查询备份方式。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowBackupConfigRequest 请求对象
     * @return CompletableFuture<ShowBackupConfigResponse>
     */
    public CompletableFuture<ShowBackupConfigResponse> showBackupConfigAsync(ShowBackupConfigRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showBackupConfig);
    }

    /**
     * 查询实例备份方式（PostgreSQL）
     *
     * 查询备份管理配置接口。目前支持查询备份方式。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowBackupConfigRequest 请求对象
     * @return AsyncInvoker<ShowBackupConfigRequest, ShowBackupConfigResponse>
     */
    public AsyncInvoker<ShowBackupConfigRequest, ShowBackupConfigResponse> showBackupConfigAsyncInvoker(
        ShowBackupConfigRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showBackupConfig, hcClient);
    }

    /**
     * 获取备份下载链接
     *
     * 获取备份下载链接。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowBackupDownloadLinkRequest 请求对象
     * @return CompletableFuture<ShowBackupDownloadLinkResponse>
     */
    public CompletableFuture<ShowBackupDownloadLinkResponse> showBackupDownloadLinkAsync(
        ShowBackupDownloadLinkRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showBackupDownloadLink);
    }

    /**
     * 获取备份下载链接
     *
     * 获取备份下载链接。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowBackupDownloadLinkRequest 请求对象
     * @return AsyncInvoker<ShowBackupDownloadLinkRequest, ShowBackupDownloadLinkResponse>
     */
    public AsyncInvoker<ShowBackupDownloadLinkRequest, ShowBackupDownloadLinkResponse> showBackupDownloadLinkAsyncInvoker(
        ShowBackupDownloadLinkRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showBackupDownloadLink, hcClient);
    }

    /**
     * 查询自动备份策略
     *
     * 查询自动备份策略。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowBackupPolicyRequest 请求对象
     * @return CompletableFuture<ShowBackupPolicyResponse>
     */
    public CompletableFuture<ShowBackupPolicyResponse> showBackupPolicyAsync(ShowBackupPolicyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showBackupPolicy);
    }

    /**
     * 查询自动备份策略
     *
     * 查询自动备份策略。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowBackupPolicyRequest 请求对象
     * @return AsyncInvoker<ShowBackupPolicyRequest, ShowBackupPolicyResponse>
     */
    public AsyncInvoker<ShowBackupPolicyRequest, ShowBackupPolicyResponse> showBackupPolicyAsyncInvoker(
        ShowBackupPolicyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showBackupPolicy, hcClient);
    }

    /**
     * 查询备份保留策略
     *
     * 查询备份保留策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowBackupRetainPolicyRequest 请求对象
     * @return CompletableFuture<ShowBackupRetainPolicyResponse>
     */
    public CompletableFuture<ShowBackupRetainPolicyResponse> showBackupRetainPolicyAsync(
        ShowBackupRetainPolicyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showBackupRetainPolicy);
    }

    /**
     * 查询备份保留策略
     *
     * 查询备份保留策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowBackupRetainPolicyRequest 请求对象
     * @return AsyncInvoker<ShowBackupRetainPolicyRequest, ShowBackupRetainPolicyResponse>
     */
    public AsyncInvoker<ShowBackupRetainPolicyRequest, ShowBackupRetainPolicyResponse> showBackupRetainPolicyAsyncInvoker(
        ShowBackupRetainPolicyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showBackupRetainPolicy, hcClient);
    }

    /**
     * 查询备份用量总览
     *
     * 查询备份用量总览
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowBackupUsageRequest 请求对象
     * @return CompletableFuture<ShowBackupUsageResponse>
     */
    public CompletableFuture<ShowBackupUsageResponse> showBackupUsageAsync(ShowBackupUsageRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showBackupUsage);
    }

    /**
     * 查询备份用量总览
     *
     * 查询备份用量总览
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowBackupUsageRequest 请求对象
     * @return AsyncInvoker<ShowBackupUsageRequest, ShowBackupUsageResponse>
     */
    public AsyncInvoker<ShowBackupUsageRequest, ShowBackupUsageResponse> showBackupUsageAsyncInvoker(
        ShowBackupUsageRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showBackupUsage, hcClient);
    }

    /**
     * 查询备份空间告警配置
     *
     * 查询备份空间告警配置，未配置时返回默认值。告警关闭时仅返回alarm_enabled字段。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowBackupUsageAlarmConfigRequest 请求对象
     * @return CompletableFuture<ShowBackupUsageAlarmConfigResponse>
     */
    public CompletableFuture<ShowBackupUsageAlarmConfigResponse> showBackupUsageAlarmConfigAsync(
        ShowBackupUsageAlarmConfigRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showBackupUsageAlarmConfig);
    }

    /**
     * 查询备份空间告警配置
     *
     * 查询备份空间告警配置，未配置时返回默认值。告警关闭时仅返回alarm_enabled字段。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowBackupUsageAlarmConfigRequest 请求对象
     * @return AsyncInvoker<ShowBackupUsageAlarmConfigRequest, ShowBackupUsageAlarmConfigResponse>
     */
    public AsyncInvoker<ShowBackupUsageAlarmConfigRequest, ShowBackupUsageAlarmConfigResponse> showBackupUsageAlarmConfigAsyncInvoker(
        ShowBackupUsageAlarmConfigRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showBackupUsageAlarmConfig, hcClient);
    }

    /**
     * 查询备份空间超阈值实例列表
     *
     * 查询当前项目和账号下备份空间使用量超过告警阈值的实例列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowBackupUsageExceededInstancesRequest 请求对象
     * @return CompletableFuture<ShowBackupUsageExceededInstancesResponse>
     */
    public CompletableFuture<ShowBackupUsageExceededInstancesResponse> showBackupUsageExceededInstancesAsync(
        ShowBackupUsageExceededInstancesRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showBackupUsageExceededInstances);
    }

    /**
     * 查询备份空间超阈值实例列表
     *
     * 查询当前项目和账号下备份空间使用量超过告警阈值的实例列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowBackupUsageExceededInstancesRequest 请求对象
     * @return AsyncInvoker<ShowBackupUsageExceededInstancesRequest, ShowBackupUsageExceededInstancesResponse>
     */
    public AsyncInvoker<ShowBackupUsageExceededInstancesRequest, ShowBackupUsageExceededInstancesResponse> showBackupUsageExceededInstancesAsyncInvoker(
        ShowBackupUsageExceededInstancesRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showBackupUsageExceededInstances, hcClient);
    }

    /**
     * 获取binlog本地保留时长
     *
     * 查寻指定实例的binlog本地保留时长。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowBinlogClearPolicyRequest 请求对象
     * @return CompletableFuture<ShowBinlogClearPolicyResponse>
     */
    public CompletableFuture<ShowBinlogClearPolicyResponse> showBinlogClearPolicyAsync(
        ShowBinlogClearPolicyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showBinlogClearPolicy);
    }

    /**
     * 获取binlog本地保留时长
     *
     * 查寻指定实例的binlog本地保留时长。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowBinlogClearPolicyRequest 请求对象
     * @return AsyncInvoker<ShowBinlogClearPolicyRequest, ShowBinlogClearPolicyResponse>
     */
    public AsyncInvoker<ShowBinlogClearPolicyRequest, ShowBinlogClearPolicyResponse> showBinlogClearPolicyAsyncInvoker(
        ShowBinlogClearPolicyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showBinlogClearPolicy, hcClient);
    }

    /**
     * 获取指定参数模板的参数
     *
     * 获取指定参数模板的参数。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowConfigurationRequest 请求对象
     * @return CompletableFuture<ShowConfigurationResponse>
     */
    public CompletableFuture<ShowConfigurationResponse> showConfigurationAsync(ShowConfigurationRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showConfiguration);
    }

    /**
     * 获取指定参数模板的参数
     *
     * 获取指定参数模板的参数。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowConfigurationRequest 请求对象
     * @return AsyncInvoker<ShowConfigurationRequest, ShowConfigurationResponse>
     */
    public AsyncInvoker<ShowConfigurationRequest, ShowConfigurationResponse> showConfigurationAsyncInvoker(
        ShowConfigurationRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showConfiguration, hcClient);
    }

    /**
     * 查询库级备份包含的库
     *
     * 查询库级备份包含的库
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowDatabaseLevelDatabaseRequest 请求对象
     * @return CompletableFuture<ShowDatabaseLevelDatabaseResponse>
     */
    public CompletableFuture<ShowDatabaseLevelDatabaseResponse> showDatabaseLevelDatabaseAsync(
        ShowDatabaseLevelDatabaseRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showDatabaseLevelDatabase);
    }

    /**
     * 查询库级备份包含的库
     *
     * 查询库级备份包含的库
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowDatabaseLevelDatabaseRequest 请求对象
     * @return AsyncInvoker<ShowDatabaseLevelDatabaseRequest, ShowDatabaseLevelDatabaseResponse>
     */
    public AsyncInvoker<ShowDatabaseLevelDatabaseRequest, ShowDatabaseLevelDatabaseResponse> showDatabaseLevelDatabaseAsyncInvoker(
        ShowDatabaseLevelDatabaseRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showDatabaseLevelDatabase, hcClient);
    }

    /**
     * 查询实例ipv6域名。
     *
     * 查询实例ipv6域名。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowDnsNameRequest 请求对象
     * @return CompletableFuture<ShowDnsNameResponse>
     */
    public CompletableFuture<ShowDnsNameResponse> showDnsNameAsync(ShowDnsNameRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showDnsName);
    }

    /**
     * 查询实例ipv6域名。
     *
     * 查询实例ipv6域名。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowDnsNameRequest 请求对象
     * @return AsyncInvoker<ShowDnsNameRequest, ShowDnsNameResponse>
     */
    public AsyncInvoker<ShowDnsNameRequest, ShowDnsNameResponse> showDnsNameAsyncInvoker(ShowDnsNameRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showDnsName, hcClient);
    }

    /**
     * 查询实例ipv4域名
     *
     * 查询实例ipv4域名
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowDomainNameRequest 请求对象
     * @return CompletableFuture<ShowDomainNameResponse>
     */
    public CompletableFuture<ShowDomainNameResponse> showDomainNameAsync(ShowDomainNameRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showDomainName);
    }

    /**
     * 查询实例ipv4域名
     *
     * 查询实例ipv4域名
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowDomainNameRequest 请求对象
     * @return AsyncInvoker<ShowDomainNameRequest, ShowDomainNameResponse>
     */
    public AsyncInvoker<ShowDomainNameRequest, ShowDomainNameResponse> showDomainNameAsyncInvoker(
        ShowDomainNameRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showDomainName, hcClient);
    }

    /**
     * 查询跨云容灾复制状态
     *
     * 建立跨云容灾关系后，查询主实例和灾备实例间的复制状态及延迟。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowDrReplicaStatusRequest 请求对象
     * @return CompletableFuture<ShowDrReplicaStatusResponse>
     */
    public CompletableFuture<ShowDrReplicaStatusResponse> showDrReplicaStatusAsync(ShowDrReplicaStatusRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showDrReplicaStatus);
    }

    /**
     * 查询跨云容灾复制状态
     *
     * 建立跨云容灾关系后，查询主实例和灾备实例间的复制状态及延迟。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowDrReplicaStatusRequest 请求对象
     * @return AsyncInvoker<ShowDrReplicaStatusRequest, ShowDrReplicaStatusResponse>
     */
    public AsyncInvoker<ShowDrReplicaStatusRequest, ShowDrReplicaStatusResponse> showDrReplicaStatusAsyncInvoker(
        ShowDrReplicaStatusRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showDrReplicaStatus, hcClient);
    }

    /**
     * 查询实例的drs任务名称
     *
     * 查询实例的drs任务名称
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowDrsJobNameRequest 请求对象
     * @return CompletableFuture<ShowDrsJobNameResponse>
     */
    public CompletableFuture<ShowDrsJobNameResponse> showDrsJobNameAsync(ShowDrsJobNameRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showDrsJobName);
    }

    /**
     * 查询实例的drs任务名称
     *
     * 查询实例的drs任务名称
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowDrsJobNameRequest 请求对象
     * @return AsyncInvoker<ShowDrsJobNameRequest, ShowDrsJobNameResponse>
     */
    public AsyncInvoker<ShowDrsJobNameRequest, ShowDrsJobNameResponse> showDrsJobNameAsyncInvoker(
        ShowDrsJobNameRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showDrsJobName, hcClient);
    }

    /**
     * 查询历史会话分析的下载信息
     *
     * 查询历史会话分析的下载信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowHistorySessionAnalyseDownloadInfoRequest 请求对象
     * @return CompletableFuture<ShowHistorySessionAnalyseDownloadInfoResponse>
     */
    public CompletableFuture<ShowHistorySessionAnalyseDownloadInfoResponse> showHistorySessionAnalyseDownloadInfoAsync(
        ShowHistorySessionAnalyseDownloadInfoRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showHistorySessionAnalyseDownloadInfo);
    }

    /**
     * 查询历史会话分析的下载信息
     *
     * 查询历史会话分析的下载信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowHistorySessionAnalyseDownloadInfoRequest 请求对象
     * @return AsyncInvoker<ShowHistorySessionAnalyseDownloadInfoRequest, ShowHistorySessionAnalyseDownloadInfoResponse>
     */
    public AsyncInvoker<ShowHistorySessionAnalyseDownloadInfoRequest, ShowHistorySessionAnalyseDownloadInfoResponse> showHistorySessionAnalyseDownloadInfoAsyncInvoker(
        ShowHistorySessionAnalyseDownloadInfoRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showHistorySessionAnalyseDownloadInfo, hcClient);
    }

    /**
     * 查询冷热分离是否开启
     *
     * 查询冷热分离是否开启
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowHotClodSeparationStatusRequest 请求对象
     * @return CompletableFuture<ShowHotClodSeparationStatusResponse>
     */
    public CompletableFuture<ShowHotClodSeparationStatusResponse> showHotClodSeparationStatusAsync(
        ShowHotClodSeparationStatusRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showHotClodSeparationStatus);
    }

    /**
     * 查询冷热分离是否开启
     *
     * 查询冷热分离是否开启
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowHotClodSeparationStatusRequest 请求对象
     * @return AsyncInvoker<ShowHotClodSeparationStatusRequest, ShowHotClodSeparationStatusResponse>
     */
    public AsyncInvoker<ShowHotClodSeparationStatusRequest, ShowHotClodSeparationStatusResponse> showHotClodSeparationStatusAsyncInvoker(
        ShowHotClodSeparationStatusRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showHotClodSeparationStatus, hcClient);
    }

    /**
     * 获取增备策略
     *
     * 获取增备策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowIncreBackupPolicy1Request 请求对象
     * @return CompletableFuture<ShowIncreBackupPolicy1Response>
     */
    public CompletableFuture<ShowIncreBackupPolicy1Response> showIncreBackupPolicy1Async(
        ShowIncreBackupPolicy1Request request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showIncreBackupPolicy1);
    }

    /**
     * 获取增备策略
     *
     * 获取增备策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowIncreBackupPolicy1Request 请求对象
     * @return AsyncInvoker<ShowIncreBackupPolicy1Request, ShowIncreBackupPolicy1Response>
     */
    public AsyncInvoker<ShowIncreBackupPolicy1Request, ShowIncreBackupPolicy1Response> showIncreBackupPolicy1AsyncInvoker(
        ShowIncreBackupPolicy1Request request) {
        return new AsyncInvoker<>(request, RdsMeta.showIncreBackupPolicy1, hcClient);
    }

    /**
     * 获取指定实例的参数模板
     *
     * 获取指定实例的参数模板。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowInstanceConfigurationRequest 请求对象
     * @return CompletableFuture<ShowInstanceConfigurationResponse>
     */
    public CompletableFuture<ShowInstanceConfigurationResponse> showInstanceConfigurationAsync(
        ShowInstanceConfigurationRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showInstanceConfiguration);
    }

    /**
     * 获取指定实例的参数模板
     *
     * 获取指定实例的参数模板。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowInstanceConfigurationRequest 请求对象
     * @return AsyncInvoker<ShowInstanceConfigurationRequest, ShowInstanceConfigurationResponse>
     */
    public AsyncInvoker<ShowInstanceConfigurationRequest, ShowInstanceConfigurationResponse> showInstanceConfigurationAsyncInvoker(
        ShowInstanceConfigurationRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showInstanceConfiguration, hcClient);
    }

    /**
     * 查询跨区域备份策略
     *
     * 查询跨区域备份策略。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowOffSiteBackupPolicyRequest 请求对象
     * @return CompletableFuture<ShowOffSiteBackupPolicyResponse>
     */
    public CompletableFuture<ShowOffSiteBackupPolicyResponse> showOffSiteBackupPolicyAsync(
        ShowOffSiteBackupPolicyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showOffSiteBackupPolicy);
    }

    /**
     * 查询跨区域备份策略
     *
     * 查询跨区域备份策略。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowOffSiteBackupPolicyRequest 请求对象
     * @return AsyncInvoker<ShowOffSiteBackupPolicyRequest, ShowOffSiteBackupPolicyResponse>
     */
    public AsyncInvoker<ShowOffSiteBackupPolicyRequest, ShowOffSiteBackupPolicyResponse> showOffSiteBackupPolicyAsyncInvoker(
        ShowOffSiteBackupPolicyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showOffSiteBackupPolicy, hcClient);
    }

    /**
     * 获取mysql5.7升级mysql8.0预检查结果
     *
     * 获取mysql5.7升级mysql8.0预检查结果
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowPrecheckResultRequest 请求对象
     * @return CompletableFuture<ShowPrecheckResultResponse>
     */
    public CompletableFuture<ShowPrecheckResultResponse> showPrecheckResultAsync(ShowPrecheckResultRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showPrecheckResult);
    }

    /**
     * 获取mysql5.7升级mysql8.0预检查结果
     *
     * 获取mysql5.7升级mysql8.0预检查结果
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowPrecheckResultRequest 请求对象
     * @return AsyncInvoker<ShowPrecheckResultRequest, ShowPrecheckResultResponse>
     */
    public AsyncInvoker<ShowPrecheckResultRequest, ShowPrecheckResultResponse> showPrecheckResultAsyncInvoker(
        ShowPrecheckResultRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showPrecheckResult, hcClient);
    }

    /**
     * 查询配额
     *
     * 查询当前项目下资源配额情况。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowQuotasRequest 请求对象
     * @return CompletableFuture<ShowQuotasResponse>
     */
    public CompletableFuture<ShowQuotasResponse> showQuotasAsync(ShowQuotasRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showQuotas);
    }

    /**
     * 查询配额
     *
     * 查询当前项目下资源配额情况。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowQuotasRequest 请求对象
     * @return AsyncInvoker<ShowQuotasRequest, ShowQuotasResponse>
     */
    public AsyncInvoker<ShowQuotasRequest, ShowQuotasResponse> showQuotasAsyncInvoker(ShowQuotasRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showQuotas, hcClient);
    }

    /**
     * 查询重建从机状态
     *
     * 查询重建从机的状态
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowRebuildSlaveStatusRequest 请求对象
     * @return CompletableFuture<ShowRebuildSlaveStatusResponse>
     */
    public CompletableFuture<ShowRebuildSlaveStatusResponse> showRebuildSlaveStatusAsync(
        ShowRebuildSlaveStatusRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showRebuildSlaveStatus);
    }

    /**
     * 查询重建从机状态
     *
     * 查询重建从机的状态
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowRebuildSlaveStatusRequest 请求对象
     * @return AsyncInvoker<ShowRebuildSlaveStatusRequest, ShowRebuildSlaveStatusResponse>
     */
    public AsyncInvoker<ShowRebuildSlaveStatusRequest, ShowRebuildSlaveStatusResponse> showRebuildSlaveStatusAsyncInvoker(
        ShowRebuildSlaveStatusRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showRebuildSlaveStatus, hcClient);
    }

    /**
     * 查询回收站的回收策略。
     *
     * 查询回收站的回收策略。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowRecyclePolicyRequest 请求对象
     * @return CompletableFuture<ShowRecyclePolicyResponse>
     */
    public CompletableFuture<ShowRecyclePolicyResponse> showRecyclePolicyAsync(ShowRecyclePolicyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showRecyclePolicy);
    }

    /**
     * 查询回收站的回收策略。
     *
     * 查询回收站的回收策略。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowRecyclePolicyRequest 请求对象
     * @return AsyncInvoker<ShowRecyclePolicyRequest, ShowRecyclePolicyResponse>
     */
    public AsyncInvoker<ShowRecyclePolicyRequest, ShowRecyclePolicyResponse> showRecyclePolicyAsyncInvoker(
        ShowRecyclePolicyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showRecyclePolicy, hcClient);
    }

    /**
     * 获取实例的复制状态。
     *
     * 获取实例的复制状态。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowReplicationStatusRequest 请求对象
     * @return CompletableFuture<ShowReplicationStatusResponse>
     */
    public CompletableFuture<ShowReplicationStatusResponse> showReplicationStatusAsync(
        ShowReplicationStatusRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showReplicationStatus);
    }

    /**
     * 获取实例的复制状态。
     *
     * 获取实例的复制状态。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowReplicationStatusRequest 请求对象
     * @return AsyncInvoker<ShowReplicationStatusRequest, ShowReplicationStatusResponse>
     */
    public AsyncInvoker<ShowReplicationStatusRequest, ShowReplicationStatusResponse> showReplicationStatusAsyncInvoker(
        ShowReplicationStatusRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showReplicationStatus, hcClient);
    }

    /**
     * 查询实例重启策略
     *
     * 查询实例重启策略。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowRestartPolicyRequest 请求对象
     * @return CompletableFuture<ShowRestartPolicyResponse>
     */
    public CompletableFuture<ShowRestartPolicyResponse> showRestartPolicyAsync(ShowRestartPolicyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showRestartPolicy);
    }

    /**
     * 查询实例重启策略
     *
     * 查询实例重启策略。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowRestartPolicyRequest 请求对象
     * @return AsyncInvoker<ShowRestartPolicyRequest, ShowRestartPolicyResponse>
     */
    public AsyncInvoker<ShowRestartPolicyRequest, ShowRestartPolicyResponse> showRestartPolicyAsyncInvoker(
        ShowRestartPolicyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showRestartPolicy, hcClient);
    }

    /**
     * 获取已恢复库表信息
     *
     * 获取已恢复库表信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowRestoreTablesRequest 请求对象
     * @return CompletableFuture<ShowRestoreTablesResponse>
     */
    public CompletableFuture<ShowRestoreTablesResponse> showRestoreTablesAsync(ShowRestoreTablesRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showRestoreTables);
    }

    /**
     * 获取已恢复库表信息
     *
     * 获取已恢复库表信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowRestoreTablesRequest 请求对象
     * @return AsyncInvoker<ShowRestoreTablesRequest, ShowRestoreTablesResponse>
     */
    public AsyncInvoker<ShowRestoreTablesRequest, ShowRestoreTablesResponse> showRestoreTablesAsyncInvoker(
        ShowRestoreTablesRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showRestoreTables, hcClient);
    }

    /**
     * 查询指定实例的风险版本信息
     *
     * 查询指定实例的风险版本信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowRiskInfoRequest 请求对象
     * @return CompletableFuture<ShowRiskInfoResponse>
     */
    public CompletableFuture<ShowRiskInfoResponse> showRiskInfoAsync(ShowRiskInfoRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showRiskInfo);
    }

    /**
     * 查询指定实例的风险版本信息
     *
     * 查询指定实例的风险版本信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowRiskInfoRequest 请求对象
     * @return AsyncInvoker<ShowRiskInfoRequest, ShowRiskInfoResponse>
     */
    public AsyncInvoker<ShowRiskInfoRequest, ShowRiskInfoResponse> showRiskInfoAsyncInvoker(
        ShowRiskInfoRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showRiskInfo, hcClient);
    }

    /**
     * 查询秒级监控策略
     *
     * 查询实例秒级监控策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowSecondLevelMonitoringRequest 请求对象
     * @return CompletableFuture<ShowSecondLevelMonitoringResponse>
     */
    public CompletableFuture<ShowSecondLevelMonitoringResponse> showSecondLevelMonitoringAsync(
        ShowSecondLevelMonitoringRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showSecondLevelMonitoring);
    }

    /**
     * 查询秒级监控策略
     *
     * 查询实例秒级监控策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowSecondLevelMonitoringRequest 请求对象
     * @return AsyncInvoker<ShowSecondLevelMonitoringRequest, ShowSecondLevelMonitoringResponse>
     */
    public AsyncInvoker<ShowSecondLevelMonitoringRequest, ShowSecondLevelMonitoringResponse> showSecondLevelMonitoringAsyncInvoker(
        ShowSecondLevelMonitoringRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showSecondLevelMonitoring, hcClient);
    }

    /**
     * 查询实例磁盘空间使用量
     *
     * 查询实例磁盘空间使用量。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowStorageUsedSpaceRequest 请求对象
     * @return CompletableFuture<ShowStorageUsedSpaceResponse>
     */
    public CompletableFuture<ShowStorageUsedSpaceResponse> showStorageUsedSpaceAsync(
        ShowStorageUsedSpaceRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showStorageUsedSpace);
    }

    /**
     * 查询实例磁盘空间使用量
     *
     * 查询实例磁盘空间使用量。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowStorageUsedSpaceRequest 请求对象
     * @return AsyncInvoker<ShowStorageUsedSpaceRequest, ShowStorageUsedSpaceResponse>
     */
    public AsyncInvoker<ShowStorageUsedSpaceRequest, ShowStorageUsedSpaceResponse> showStorageUsedSpaceAsyncInvoker(
        ShowStorageUsedSpaceRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showStorageUsedSpace, hcClient);
    }

    /**
     * 获取任务信息
     *
     * 获取任务信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowTaskDetailRequest 请求对象
     * @return CompletableFuture<ShowTaskDetailResponse>
     */
    public CompletableFuture<ShowTaskDetailResponse> showTaskDetailAsync(ShowTaskDetailRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showTaskDetail);
    }

    /**
     * 获取任务信息
     *
     * 获取任务信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowTaskDetailRequest 请求对象
     * @return AsyncInvoker<ShowTaskDetailRequest, ShowTaskDetailResponse>
     */
    public AsyncInvoker<ShowTaskDetailRequest, ShowTaskDetailResponse> showTaskDetailAsyncInvoker(
        ShowTaskDetailRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showTaskDetail, hcClient);
    }

    /**
     * 根据实例id查询TDE状态
     *
     * 根据实例id查询TDE状态
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowTdeStatusRequest 请求对象
     * @return CompletableFuture<ShowTdeStatusResponse>
     */
    public CompletableFuture<ShowTdeStatusResponse> showTdeStatusAsync(ShowTdeStatusRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showTdeStatus);
    }

    /**
     * 根据实例id查询TDE状态
     *
     * 根据实例id查询TDE状态
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowTdeStatusRequest 请求对象
     * @return AsyncInvoker<ShowTdeStatusRequest, ShowTdeStatusResponse>
     */
    public AsyncInvoker<ShowTdeStatusRequest, ShowTdeStatusResponse> showTdeStatusAsyncInvoker(
        ShowTdeStatusRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showTdeStatus, hcClient);
    }

    /**
     * 查询top对象
     *
     * 查询top对象
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowTopObjectsRequest 请求对象
     * @return CompletableFuture<ShowTopObjectsResponse>
     */
    public CompletableFuture<ShowTopObjectsResponse> showTopObjectsAsync(ShowTopObjectsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showTopObjects);
    }

    /**
     * 查询top对象
     *
     * 查询top对象
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowTopObjectsRequest 请求对象
     * @return AsyncInvoker<ShowTopObjectsRequest, ShowTopObjectsResponse>
     */
    public AsyncInvoker<ShowTopObjectsRequest, ShowTopObjectsResponse> showTopObjectsAsyncInvoker(
        ShowTopObjectsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showTopObjects, hcClient);
    }

    /**
     * 查询自动转储策略
     *
     * 查询自动转储策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowTransferPolicyRequest 请求对象
     * @return CompletableFuture<ShowTransferPolicyResponse>
     */
    public CompletableFuture<ShowTransferPolicyResponse> showTransferPolicyAsync(ShowTransferPolicyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showTransferPolicy);
    }

    /**
     * 查询自动转储策略
     *
     * 查询自动转储策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowTransferPolicyRequest 请求对象
     * @return AsyncInvoker<ShowTransferPolicyRequest, ShowTransferPolicyResponse>
     */
    public AsyncInvoker<ShowTransferPolicyRequest, ShowTransferPolicyResponse> showTransferPolicyAsyncInvoker(
        ShowTransferPolicyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showTransferPolicy, hcClient);
    }

    /**
     * 查询大版本检查状态或升级状态
     *
     * 查询大版本检查状态或升级状态。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowUpgradeDbMajorVersionStatusRequest 请求对象
     * @return CompletableFuture<ShowUpgradeDbMajorVersionStatusResponse>
     */
    public CompletableFuture<ShowUpgradeDbMajorVersionStatusResponse> showUpgradeDbMajorVersionStatusAsync(
        ShowUpgradeDbMajorVersionStatusRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showUpgradeDbMajorVersionStatus);
    }

    /**
     * 查询大版本检查状态或升级状态
     *
     * 查询大版本检查状态或升级状态。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowUpgradeDbMajorVersionStatusRequest 请求对象
     * @return AsyncInvoker<ShowUpgradeDbMajorVersionStatusRequest, ShowUpgradeDbMajorVersionStatusResponse>
     */
    public AsyncInvoker<ShowUpgradeDbMajorVersionStatusRequest, ShowUpgradeDbMajorVersionStatusResponse> showUpgradeDbMajorVersionStatusAsyncInvoker(
        ShowUpgradeDbMajorVersionStatusRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showUpgradeDbMajorVersionStatus, hcClient);
    }

    /**
     * 查询实例的向量存储配置
     *
     * 查询实例的向量存储配置
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowVectorStorageConfigRequest 请求对象
     * @return CompletableFuture<ShowVectorStorageConfigResponse>
     */
    public CompletableFuture<ShowVectorStorageConfigResponse> showVectorStorageConfigAsync(
        ShowVectorStorageConfigRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showVectorStorageConfig);
    }

    /**
     * 查询实例的向量存储配置
     *
     * 查询实例的向量存储配置
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowVectorStorageConfigRequest 请求对象
     * @return AsyncInvoker<ShowVectorStorageConfigRequest, ShowVectorStorageConfigResponse>
     */
    public AsyncInvoker<ShowVectorStorageConfigRequest, ShowVectorStorageConfigResponse> showVectorStorageConfigAsyncInvoker(
        ShowVectorStorageConfigRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showVectorStorageConfig, hcClient);
    }

    /**
     * 手动倒换主备
     *
     * 手动倒换主备.
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request StartFailoverRequest 请求对象
     * @return CompletableFuture<StartFailoverResponse>
     */
    public CompletableFuture<StartFailoverResponse> startFailoverAsync(StartFailoverRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.startFailover);
    }

    /**
     * 手动倒换主备
     *
     * 手动倒换主备.
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request StartFailoverRequest 请求对象
     * @return AsyncInvoker<StartFailoverRequest, StartFailoverResponse>
     */
    public AsyncInvoker<StartFailoverRequest, StartFailoverResponse> startFailoverAsyncInvoker(
        StartFailoverRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.startFailover, hcClient);
    }

    /**
     * 扩容数据库实例的磁盘空间
     *
     * 扩容数据库实例的磁盘空间。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request StartInstanceEnlargeVolumeActionRequest 请求对象
     * @return CompletableFuture<StartInstanceEnlargeVolumeActionResponse>
     */
    public CompletableFuture<StartInstanceEnlargeVolumeActionResponse> startInstanceEnlargeVolumeActionAsync(
        StartInstanceEnlargeVolumeActionRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.startInstanceEnlargeVolumeAction);
    }

    /**
     * 扩容数据库实例的磁盘空间
     *
     * 扩容数据库实例的磁盘空间。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request StartInstanceEnlargeVolumeActionRequest 请求对象
     * @return AsyncInvoker<StartInstanceEnlargeVolumeActionRequest, StartInstanceEnlargeVolumeActionResponse>
     */
    public AsyncInvoker<StartInstanceEnlargeVolumeActionRequest, StartInstanceEnlargeVolumeActionResponse> startInstanceEnlargeVolumeActionAsyncInvoker(
        StartInstanceEnlargeVolumeActionRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.startInstanceEnlargeVolumeAction, hcClient);
    }

    /**
     * 数据库实例的磁盘空间缩容
     *
     * 数据库实例的磁盘空间缩容。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request StartInstanceReduceVolumeActionRequest 请求对象
     * @return CompletableFuture<StartInstanceReduceVolumeActionResponse>
     */
    public CompletableFuture<StartInstanceReduceVolumeActionResponse> startInstanceReduceVolumeActionAsync(
        StartInstanceReduceVolumeActionRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.startInstanceReduceVolumeAction);
    }

    /**
     * 数据库实例的磁盘空间缩容
     *
     * 数据库实例的磁盘空间缩容。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request StartInstanceReduceVolumeActionRequest 请求对象
     * @return AsyncInvoker<StartInstanceReduceVolumeActionRequest, StartInstanceReduceVolumeActionResponse>
     */
    public AsyncInvoker<StartInstanceReduceVolumeActionRequest, StartInstanceReduceVolumeActionResponse> startInstanceReduceVolumeActionAsyncInvoker(
        StartInstanceReduceVolumeActionRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.startInstanceReduceVolumeAction, hcClient);
    }

    /**
     * 重启数据库实例
     *
     * 重启数据库实例。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request StartInstanceRestartActionRequest 请求对象
     * @return CompletableFuture<StartInstanceRestartActionResponse>
     */
    public CompletableFuture<StartInstanceRestartActionResponse> startInstanceRestartActionAsync(
        StartInstanceRestartActionRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.startInstanceRestartAction);
    }

    /**
     * 重启数据库实例
     *
     * 重启数据库实例。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request StartInstanceRestartActionRequest 请求对象
     * @return AsyncInvoker<StartInstanceRestartActionRequest, StartInstanceRestartActionResponse>
     */
    public AsyncInvoker<StartInstanceRestartActionRequest, StartInstanceRestartActionResponse> startInstanceRestartActionAsyncInvoker(
        StartInstanceRestartActionRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.startInstanceRestartAction, hcClient);
    }

    /**
     * 单机转主备实例
     *
     * 单机转主备实例。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request StartInstanceSingleToHaActionRequest 请求对象
     * @return CompletableFuture<StartInstanceSingleToHaActionResponse>
     */
    public CompletableFuture<StartInstanceSingleToHaActionResponse> startInstanceSingleToHaActionAsync(
        StartInstanceSingleToHaActionRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.startInstanceSingleToHaAction);
    }

    /**
     * 单机转主备实例
     *
     * 单机转主备实例。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request StartInstanceSingleToHaActionRequest 请求对象
     * @return AsyncInvoker<StartInstanceSingleToHaActionRequest, StartInstanceSingleToHaActionResponse>
     */
    public AsyncInvoker<StartInstanceSingleToHaActionRequest, StartInstanceSingleToHaActionResponse> startInstanceSingleToHaActionAsyncInvoker(
        StartInstanceSingleToHaActionRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.startInstanceSingleToHaAction, hcClient);
    }

    /**
     * 设置回收站策略
     *
     * 设置回收站策略。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request StartRecyclePolicyRequest 请求对象
     * @return CompletableFuture<StartRecyclePolicyResponse>
     */
    public CompletableFuture<StartRecyclePolicyResponse> startRecyclePolicyAsync(StartRecyclePolicyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.startRecyclePolicy);
    }

    /**
     * 设置回收站策略
     *
     * 设置回收站策略。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request StartRecyclePolicyRequest 请求对象
     * @return AsyncInvoker<StartRecyclePolicyRequest, StartRecyclePolicyResponse>
     */
    public AsyncInvoker<StartRecyclePolicyRequest, StartRecyclePolicyResponse> startRecyclePolicyAsyncInvoker(
        StartRecyclePolicyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.startRecyclePolicy, hcClient);
    }

    /**
     * 变更数据库实例的规格
     *
     * 变更数据库实例的规格。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request StartResizeFlavorActionRequest 请求对象
     * @return CompletableFuture<StartResizeFlavorActionResponse>
     */
    public CompletableFuture<StartResizeFlavorActionResponse> startResizeFlavorActionAsync(
        StartResizeFlavorActionRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.startResizeFlavorAction);
    }

    /**
     * 变更数据库实例的规格
     *
     * 变更数据库实例的规格。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request StartResizeFlavorActionRequest 请求对象
     * @return AsyncInvoker<StartResizeFlavorActionRequest, StartResizeFlavorActionResponse>
     */
    public AsyncInvoker<StartResizeFlavorActionRequest, StartResizeFlavorActionResponse> startResizeFlavorActionAsyncInvoker(
        StartResizeFlavorActionRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.startResizeFlavorAction, hcClient);
    }

    /**
     * 开启实例
     *
     * 停止实例以节省费用，在停止数据库实例后，支持手动重新开启实例。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request StartupInstanceRequest 请求对象
     * @return CompletableFuture<StartupInstanceResponse>
     */
    public CompletableFuture<StartupInstanceResponse> startupInstanceAsync(StartupInstanceRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.startupInstance);
    }

    /**
     * 开启实例
     *
     * 停止实例以节省费用，在停止数据库实例后，支持手动重新开启实例。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request StartupInstanceRequest 请求对象
     * @return AsyncInvoker<StartupInstanceRequest, StartupInstanceResponse>
     */
    public AsyncInvoker<StartupInstanceRequest, StartupInstanceResponse> startupInstanceAsyncInvoker(
        StartupInstanceRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.startupInstance, hcClient);
    }

    /**
     * 停止备份
     *
     * 停止创建备份
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request StopBackupRequest 请求对象
     * @return CompletableFuture<StopBackupResponse>
     */
    public CompletableFuture<StopBackupResponse> stopBackupAsync(StopBackupRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.stopBackup);
    }

    /**
     * 停止备份
     *
     * 停止创建备份
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request StopBackupRequest 请求对象
     * @return AsyncInvoker<StopBackupRequest, StopBackupResponse>
     */
    public AsyncInvoker<StopBackupRequest, StopBackupResponse> stopBackupAsyncInvoker(StopBackupRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.stopBackup, hcClient);
    }

    /**
     * 停止实例
     *
     * 实例进行关机，通过暂时停止按需实例以节省费用，实例默认停止七天。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request StopInstanceRequest 请求对象
     * @return CompletableFuture<StopInstanceResponse>
     */
    public CompletableFuture<StopInstanceResponse> stopInstanceAsync(StopInstanceRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.stopInstance);
    }

    /**
     * 停止实例
     *
     * 实例进行关机，通过暂时停止按需实例以节省费用，实例默认停止七天。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request StopInstanceRequest 请求对象
     * @return AsyncInvoker<StopInstanceRequest, StopInstanceResponse>
     */
    public AsyncInvoker<StopInstanceRequest, StopInstanceResponse> stopInstanceAsyncInvoker(
        StopInstanceRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.stopInstance, hcClient);
    }

    /**
     * 开启/关闭/禁用所有SQL限流
     *
     * 开启/关闭/禁用所有SQL限流
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SwitchSqlLimitRequest 请求对象
     * @return CompletableFuture<SwitchSqlLimitResponse>
     */
    public CompletableFuture<SwitchSqlLimitResponse> switchSqlLimitAsync(SwitchSqlLimitRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.switchSqlLimit);
    }

    /**
     * 开启/关闭/禁用所有SQL限流
     *
     * 开启/关闭/禁用所有SQL限流
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SwitchSqlLimitRequest 请求对象
     * @return AsyncInvoker<SwitchSqlLimitRequest, SwitchSqlLimitResponse>
     */
    public AsyncInvoker<SwitchSqlLimitRequest, SwitchSqlLimitResponse> switchSqlLimitAsyncInvoker(
        SwitchSqlLimitRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.switchSqlLimit, hcClient);
    }

    /**
     * 设置SSL数据加密
     *
     * 设置SSL数据加密。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SwitchSslRequest 请求对象
     * @return CompletableFuture<SwitchSslResponse>
     */
    public CompletableFuture<SwitchSslResponse> switchSslAsync(SwitchSslRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.switchSsl);
    }

    /**
     * 设置SSL数据加密
     *
     * 设置SSL数据加密。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SwitchSslRequest 请求对象
     * @return AsyncInvoker<SwitchSslRequest, SwitchSslResponse>
     */
    public AsyncInvoker<SwitchSslRequest, SwitchSslResponse> switchSslAsyncInvoker(SwitchSslRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.switchSsl, hcClient);
    }

    /**
     * 手动转储备份
     *
     * 手动转储备份
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request TransferBackupRequest 请求对象
     * @return CompletableFuture<TransferBackupResponse>
     */
    public CompletableFuture<TransferBackupResponse> transferBackupAsync(TransferBackupRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.transferBackup);
    }

    /**
     * 手动转储备份
     *
     * 手动转储备份
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request TransferBackupRequest 请求对象
     * @return AsyncInvoker<TransferBackupRequest, TransferBackupResponse>
     */
    public AsyncInvoker<TransferBackupRequest, TransferBackupResponse> transferBackupAsyncInvoker(
        TransferBackupRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.transferBackup, hcClient);
    }

    /**
     * 解除节点只读状态接口
     *
     * 解除节点只读状态接口
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UnlockNodeReadonlyStatusRequest 请求对象
     * @return CompletableFuture<UnlockNodeReadonlyStatusResponse>
     */
    public CompletableFuture<UnlockNodeReadonlyStatusResponse> unlockNodeReadonlyStatusAsync(
        UnlockNodeReadonlyStatusRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.unlockNodeReadonlyStatus);
    }

    /**
     * 解除节点只读状态接口
     *
     * 解除节点只读状态接口
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UnlockNodeReadonlyStatusRequest 请求对象
     * @return AsyncInvoker<UnlockNodeReadonlyStatusRequest, UnlockNodeReadonlyStatusResponse>
     */
    public AsyncInvoker<UnlockNodeReadonlyStatusRequest, UnlockNodeReadonlyStatusResponse> unlockNodeReadonlyStatusAsyncInvoker(
        UnlockNodeReadonlyStatusRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.unlockNodeReadonlyStatus, hcClient);
    }

    /**
     * 修改备份空间告警配置
     *
     * 修改备份空间告警配置，包括告警开关、阈值百分比和增量百分比。关闭告警时不需要传阈值和增量参数。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateBackupUsageAlarmConfigRequest 请求对象
     * @return CompletableFuture<UpdateBackupUsageAlarmConfigResponse>
     */
    public CompletableFuture<UpdateBackupUsageAlarmConfigResponse> updateBackupUsageAlarmConfigAsync(
        UpdateBackupUsageAlarmConfigRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.updateBackupUsageAlarmConfig);
    }

    /**
     * 修改备份空间告警配置
     *
     * 修改备份空间告警配置，包括告警开关、阈值百分比和增量百分比。关闭告警时不需要传阈值和增量参数。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateBackupUsageAlarmConfigRequest 请求对象
     * @return AsyncInvoker<UpdateBackupUsageAlarmConfigRequest, UpdateBackupUsageAlarmConfigResponse>
     */
    public AsyncInvoker<UpdateBackupUsageAlarmConfigRequest, UpdateBackupUsageAlarmConfigResponse> updateBackupUsageAlarmConfigAsyncInvoker(
        UpdateBackupUsageAlarmConfigRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.updateBackupUsageAlarmConfig, hcClient);
    }

    /**
     * 修改参数模板参数
     *
     * 修改参数模板参数。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateConfigurationRequest 请求对象
     * @return CompletableFuture<UpdateConfigurationResponse>
     */
    public CompletableFuture<UpdateConfigurationResponse> updateConfigurationAsync(UpdateConfigurationRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.updateConfiguration);
    }

    /**
     * 修改参数模板参数
     *
     * 修改参数模板参数。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateConfigurationRequest 请求对象
     * @return AsyncInvoker<UpdateConfigurationRequest, UpdateConfigurationResponse>
     */
    public AsyncInvoker<UpdateConfigurationRequest, UpdateConfigurationResponse> updateConfigurationAsyncInvoker(
        UpdateConfigurationRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.updateConfiguration, hcClient);
    }

    /**
     * 修改内网地址
     *
     * 修改内网地址
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateDataIpRequest 请求对象
     * @return CompletableFuture<UpdateDataIpResponse>
     */
    public CompletableFuture<UpdateDataIpResponse> updateDataIpAsync(UpdateDataIpRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.updateDataIp);
    }

    /**
     * 修改内网地址
     *
     * 修改内网地址
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateDataIpRequest 请求对象
     * @return AsyncInvoker<UpdateDataIpRequest, UpdateDataIpResponse>
     */
    public AsyncInvoker<UpdateDataIpRequest, UpdateDataIpResponse> updateDataIpAsyncInvoker(
        UpdateDataIpRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.updateDataIp, hcClient);
    }

    /**
     * 修改域名
     *
     * 修改域名
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateDnsNameRequest 请求对象
     * @return CompletableFuture<UpdateDnsNameResponse>
     */
    public CompletableFuture<UpdateDnsNameResponse> updateDnsNameAsync(UpdateDnsNameRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.updateDnsName);
    }

    /**
     * 修改域名
     *
     * 修改域名
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateDnsNameRequest 请求对象
     * @return AsyncInvoker<UpdateDnsNameRequest, UpdateDnsNameResponse>
     */
    public AsyncInvoker<UpdateDnsNameRequest, UpdateDnsNameResponse> updateDnsNameAsyncInvoker(
        UpdateDnsNameRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.updateDnsName, hcClient);
    }

    /**
     * 修改增备策略
     *
     * 修改增备策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateIncreBackupPolicy1Request 请求对象
     * @return CompletableFuture<UpdateIncreBackupPolicy1Response>
     */
    public CompletableFuture<UpdateIncreBackupPolicy1Response> updateIncreBackupPolicy1Async(
        UpdateIncreBackupPolicy1Request request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.updateIncreBackupPolicy1);
    }

    /**
     * 修改增备策略
     *
     * 修改增备策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateIncreBackupPolicy1Request 请求对象
     * @return AsyncInvoker<UpdateIncreBackupPolicy1Request, UpdateIncreBackupPolicy1Response>
     */
    public AsyncInvoker<UpdateIncreBackupPolicy1Request, UpdateIncreBackupPolicy1Response> updateIncreBackupPolicy1AsyncInvoker(
        UpdateIncreBackupPolicy1Request request) {
        return new AsyncInvoker<>(request, RdsMeta.updateIncreBackupPolicy1, hcClient);
    }

    /**
     * 修改实例备注信息
     *
     * 修改指定数据库实例的备注信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateInstanceAliasRequest 请求对象
     * @return CompletableFuture<UpdateInstanceAliasResponse>
     */
    public CompletableFuture<UpdateInstanceAliasResponse> updateInstanceAliasAsync(UpdateInstanceAliasRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.updateInstanceAlias);
    }

    /**
     * 修改实例备注信息
     *
     * 修改指定数据库实例的备注信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateInstanceAliasRequest 请求对象
     * @return AsyncInvoker<UpdateInstanceAliasRequest, UpdateInstanceAliasResponse>
     */
    public AsyncInvoker<UpdateInstanceAliasRequest, UpdateInstanceAliasResponse> updateInstanceAliasAsyncInvoker(
        UpdateInstanceAliasRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.updateInstanceAlias, hcClient);
    }

    /**
     * 切换实例备份方式
     *
     * 切换实例备份方式
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateInstanceBackupMethodRequest 请求对象
     * @return CompletableFuture<UpdateInstanceBackupMethodResponse>
     */
    public CompletableFuture<UpdateInstanceBackupMethodResponse> updateInstanceBackupMethodAsync(
        UpdateInstanceBackupMethodRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.updateInstanceBackupMethod);
    }

    /**
     * 切换实例备份方式
     *
     * 切换实例备份方式
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateInstanceBackupMethodRequest 请求对象
     * @return AsyncInvoker<UpdateInstanceBackupMethodRequest, UpdateInstanceBackupMethodResponse>
     */
    public AsyncInvoker<UpdateInstanceBackupMethodRequest, UpdateInstanceBackupMethodResponse> updateInstanceBackupMethodAsyncInvoker(
        UpdateInstanceBackupMethodRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.updateInstanceBackupMethod, hcClient);
    }

    /**
     * 修改指定实例的参数
     *
     * 修改指定实例的参数。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateInstanceConfigurationRequest 请求对象
     * @return CompletableFuture<UpdateInstanceConfigurationResponse>
     */
    public CompletableFuture<UpdateInstanceConfigurationResponse> updateInstanceConfigurationAsync(
        UpdateInstanceConfigurationRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.updateInstanceConfiguration);
    }

    /**
     * 修改指定实例的参数
     *
     * 修改指定实例的参数。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateInstanceConfigurationRequest 请求对象
     * @return AsyncInvoker<UpdateInstanceConfigurationRequest, UpdateInstanceConfigurationResponse>
     */
    public AsyncInvoker<UpdateInstanceConfigurationRequest, UpdateInstanceConfigurationResponse> updateInstanceConfigurationAsyncInvoker(
        UpdateInstanceConfigurationRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.updateInstanceConfiguration, hcClient);
    }

    /**
     * 修改指定实例的参数
     *
     * 修改指定实例的参数。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateInstanceConfigurationAsyncRequest 请求对象
     * @return CompletableFuture<UpdateInstanceConfigurationAsyncResponse>
     */
    public CompletableFuture<UpdateInstanceConfigurationAsyncResponse> updateInstanceConfigurationAsyncAsync(
        UpdateInstanceConfigurationAsyncRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.updateInstanceConfigurationAsync);
    }

    /**
     * 修改指定实例的参数
     *
     * 修改指定实例的参数。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateInstanceConfigurationAsyncRequest 请求对象
     * @return AsyncInvoker<UpdateInstanceConfigurationAsyncRequest, UpdateInstanceConfigurationAsyncResponse>
     */
    public AsyncInvoker<UpdateInstanceConfigurationAsyncRequest, UpdateInstanceConfigurationAsyncResponse> updateInstanceConfigurationAsyncAsyncInvoker(
        UpdateInstanceConfigurationAsyncRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.updateInstanceConfigurationAsync, hcClient);
    }

    /**
     * 修改实例名称
     *
     * 修改实例名称。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateInstanceNameRequest 请求对象
     * @return CompletableFuture<UpdateInstanceNameResponse>
     */
    public CompletableFuture<UpdateInstanceNameResponse> updateInstanceNameAsync(UpdateInstanceNameRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.updateInstanceName);
    }

    /**
     * 修改实例名称
     *
     * 修改实例名称。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateInstanceNameRequest 请求对象
     * @return AsyncInvoker<UpdateInstanceNameRequest, UpdateInstanceNameResponse>
     */
    public AsyncInvoker<UpdateInstanceNameRequest, UpdateInstanceNameResponse> updateInstanceNameAsyncInvoker(
        UpdateInstanceNameRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.updateInstanceName, hcClient);
    }

    /**
     * 修改数据库端口
     *
     * 修改数据库端口
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdatePortRequest 请求对象
     * @return CompletableFuture<UpdatePortResponse>
     */
    public CompletableFuture<UpdatePortResponse> updatePortAsync(UpdatePortRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.updatePort);
    }

    /**
     * 修改数据库端口
     *
     * 修改数据库端口
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdatePortRequest 请求对象
     * @return AsyncInvoker<UpdatePortRequest, UpdatePortResponse>
     */
    public AsyncInvoker<UpdatePortRequest, UpdatePortResponse> updatePortAsyncInvoker(UpdatePortRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.updatePort, hcClient);
    }

    /**
     * 修改实例稀疏备份策略
     *
     * 修改实例稀疏备份策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateSparseBackupPolicyRequest 请求对象
     * @return CompletableFuture<UpdateSparseBackupPolicyResponse>
     */
    public CompletableFuture<UpdateSparseBackupPolicyResponse> updateSparseBackupPolicyAsync(
        UpdateSparseBackupPolicyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.updateSparseBackupPolicy);
    }

    /**
     * 修改实例稀疏备份策略
     *
     * 修改实例稀疏备份策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateSparseBackupPolicyRequest 请求对象
     * @return AsyncInvoker<UpdateSparseBackupPolicyRequest, UpdateSparseBackupPolicyResponse>
     */
    public AsyncInvoker<UpdateSparseBackupPolicyRequest, UpdateSparseBackupPolicyResponse> updateSparseBackupPolicyAsyncInvoker(
        UpdateSparseBackupPolicyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.updateSparseBackupPolicy, hcClient);
    }

    /**
     * 修改SQL限流
     *
     * 修改SQL限流
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateSqlLimitRequest 请求对象
     * @return CompletableFuture<UpdateSqlLimitResponse>
     */
    public CompletableFuture<UpdateSqlLimitResponse> updateSqlLimitAsync(UpdateSqlLimitRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.updateSqlLimit);
    }

    /**
     * 修改SQL限流
     *
     * 修改SQL限流
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateSqlLimitRequest 请求对象
     * @return AsyncInvoker<UpdateSqlLimitRequest, UpdateSqlLimitResponse>
     */
    public AsyncInvoker<UpdateSqlLimitRequest, UpdateSqlLimitResponse> updateSqlLimitAsyncInvoker(
        UpdateSqlLimitRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.updateSqlLimit, hcClient);
    }

    /**
     * TDE开关
     *
     * TDE开关。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateTdeStatusRequest 请求对象
     * @return CompletableFuture<UpdateTdeStatusResponse>
     */
    public CompletableFuture<UpdateTdeStatusResponse> updateTdeStatusAsync(UpdateTdeStatusRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.updateTdeStatus);
    }

    /**
     * TDE开关
     *
     * TDE开关。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateTdeStatusRequest 请求对象
     * @return AsyncInvoker<UpdateTdeStatusRequest, UpdateTdeStatusResponse>
     */
    public AsyncInvoker<UpdateTdeStatusRequest, UpdateTdeStatusResponse> updateTdeStatusAsyncInvoker(
        UpdateTdeStatusRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.updateTdeStatus, hcClient);
    }

    /**
     * 修改时区
     *
     * 修改时区
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateTimeZoneRequest 请求对象
     * @return CompletableFuture<UpdateTimeZoneResponse>
     */
    public CompletableFuture<UpdateTimeZoneResponse> updateTimeZoneAsync(UpdateTimeZoneRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.updateTimeZone);
    }

    /**
     * 修改时区
     *
     * 修改时区
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateTimeZoneRequest 请求对象
     * @return AsyncInvoker<UpdateTimeZoneRequest, UpdateTimeZoneResponse>
     */
    public AsyncInvoker<UpdateTimeZoneRequest, UpdateTimeZoneResponse> updateTimeZoneAsyncInvoker(
        UpdateTimeZoneRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.updateTimeZone, hcClient);
    }

    /**
     * RDS实例按需转包周期
     *
     * RDS实例按需转包周期
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateToPeriodRequest 请求对象
     * @return CompletableFuture<UpdateToPeriodResponse>
     */
    public CompletableFuture<UpdateToPeriodResponse> updateToPeriodAsync(UpdateToPeriodRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.updateToPeriod);
    }

    /**
     * RDS实例按需转包周期
     *
     * RDS实例按需转包周期
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateToPeriodRequest 请求对象
     * @return AsyncInvoker<UpdateToPeriodRequest, UpdateToPeriodResponse>
     */
    public AsyncInvoker<UpdateToPeriodRequest, UpdateToPeriodResponse> updateToPeriodAsyncInvoker(
        UpdateToPeriodRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.updateToPeriod, hcClient);
    }

    /**
     * 修改实例的向量存储配置
     *
     * 修改实例的向量存储配置，开启或关闭向量存储功能。该接口为异步接口，返回工作流ID。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateVectorStorageConfigRequest 请求对象
     * @return CompletableFuture<UpdateVectorStorageConfigResponse>
     */
    public CompletableFuture<UpdateVectorStorageConfigResponse> updateVectorStorageConfigAsync(
        UpdateVectorStorageConfigRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.updateVectorStorageConfig);
    }

    /**
     * 修改实例的向量存储配置
     *
     * 修改实例的向量存储配置，开启或关闭向量存储功能。该接口为异步接口，返回工作流ID。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateVectorStorageConfigRequest 请求对象
     * @return AsyncInvoker<UpdateVectorStorageConfigRequest, UpdateVectorStorageConfigResponse>
     */
    public AsyncInvoker<UpdateVectorStorageConfigRequest, UpdateVectorStorageConfigResponse> updateVectorStorageConfigAsyncInvoker(
        UpdateVectorStorageConfigRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.updateVectorStorageConfig, hcClient);
    }

    /**
     * PostgreSQL数据库升级大版本
     *
     * PostgreSQL数据库升级大版本。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpgradeDbMajorVersionRequest 请求对象
     * @return CompletableFuture<UpgradeDbMajorVersionResponse>
     */
    public CompletableFuture<UpgradeDbMajorVersionResponse> upgradeDbMajorVersionAsync(
        UpgradeDbMajorVersionRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.upgradeDbMajorVersion);
    }

    /**
     * PostgreSQL数据库升级大版本
     *
     * PostgreSQL数据库升级大版本。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpgradeDbMajorVersionRequest 请求对象
     * @return AsyncInvoker<UpgradeDbMajorVersionRequest, UpgradeDbMajorVersionResponse>
     */
    public AsyncInvoker<UpgradeDbMajorVersionRequest, UpgradeDbMajorVersionResponse> upgradeDbMajorVersionAsyncInvoker(
        UpgradeDbMajorVersionRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.upgradeDbMajorVersion, hcClient);
    }

    /**
     * 大版本升级前进行升级检查
     *
     * 大版本升级前进行升级检查。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpgradeDbMajorVersionPreCheckRequest 请求对象
     * @return CompletableFuture<UpgradeDbMajorVersionPreCheckResponse>
     */
    public CompletableFuture<UpgradeDbMajorVersionPreCheckResponse> upgradeDbMajorVersionPreCheckAsync(
        UpgradeDbMajorVersionPreCheckRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.upgradeDbMajorVersionPreCheck);
    }

    /**
     * 大版本升级前进行升级检查
     *
     * 大版本升级前进行升级检查。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpgradeDbMajorVersionPreCheckRequest 请求对象
     * @return AsyncInvoker<UpgradeDbMajorVersionPreCheckRequest, UpgradeDbMajorVersionPreCheckResponse>
     */
    public AsyncInvoker<UpgradeDbMajorVersionPreCheckRequest, UpgradeDbMajorVersionPreCheckResponse> upgradeDbMajorVersionPreCheckAsyncInvoker(
        UpgradeDbMajorVersionPreCheckRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.upgradeDbMajorVersionPreCheck, hcClient);
    }

    /**
     * 升级内核小版本
     *
     * 对实例进行小版本升级。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpgradeDbVersionRequest 请求对象
     * @return CompletableFuture<UpgradeDbVersionResponse>
     */
    public CompletableFuture<UpgradeDbVersionResponse> upgradeDbVersionAsync(UpgradeDbVersionRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.upgradeDbVersion);
    }

    /**
     * 升级内核小版本
     *
     * 对实例进行小版本升级。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpgradeDbVersionRequest 请求对象
     * @return AsyncInvoker<UpgradeDbVersionRequest, UpgradeDbVersionResponse>
     */
    public AsyncInvoker<UpgradeDbVersionRequest, UpgradeDbVersionResponse> upgradeDbVersionAsyncInvoker(
        UpgradeDbVersionRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.upgradeDbVersion, hcClient);
    }

    /**
     * 数据库小版本升级后最后确认操作
     *
     * 数据库小版本升级后最后确认操作
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpgradeDbVersionFinalConfirmRequest 请求对象
     * @return CompletableFuture<UpgradeDbVersionFinalConfirmResponse>
     */
    public CompletableFuture<UpgradeDbVersionFinalConfirmResponse> upgradeDbVersionFinalConfirmAsync(
        UpgradeDbVersionFinalConfirmRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.upgradeDbVersionFinalConfirm);
    }

    /**
     * 数据库小版本升级后最后确认操作
     *
     * 数据库小版本升级后最后确认操作
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpgradeDbVersionFinalConfirmRequest 请求对象
     * @return AsyncInvoker<UpgradeDbVersionFinalConfirmRequest, UpgradeDbVersionFinalConfirmResponse>
     */
    public AsyncInvoker<UpgradeDbVersionFinalConfirmRequest, UpgradeDbVersionFinalConfirmResponse> upgradeDbVersionFinalConfirmAsyncInvoker(
        UpgradeDbVersionFinalConfirmRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.upgradeDbVersionFinalConfirm, hcClient);
    }

    /**
     * 升级内核小版本
     *
     * 对实例进行小版本升级。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpgradeDbVersionNewRequest 请求对象
     * @return CompletableFuture<UpgradeDbVersionNewResponse>
     */
    public CompletableFuture<UpgradeDbVersionNewResponse> upgradeDbVersionNewAsync(UpgradeDbVersionNewRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.upgradeDbVersionNew);
    }

    /**
     * 升级内核小版本
     *
     * 对实例进行小版本升级。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpgradeDbVersionNewRequest 请求对象
     * @return AsyncInvoker<UpgradeDbVersionNewRequest, UpgradeDbVersionNewResponse>
     */
    public AsyncInvoker<UpgradeDbVersionNewRequest, UpgradeDbVersionNewResponse> upgradeDbVersionNewAsyncInvoker(
        UpgradeDbVersionNewRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.upgradeDbVersionNew, hcClient);
    }

    /**
     * MySQL大版本升级
     *
     * 提供mysql5.7升级mysql8.0的下发接口
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpgradeLargeVersionRequest 请求对象
     * @return CompletableFuture<UpgradeLargeVersionResponse>
     */
    public CompletableFuture<UpgradeLargeVersionResponse> upgradeLargeVersionAsync(UpgradeLargeVersionRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.upgradeLargeVersion);
    }

    /**
     * MySQL大版本升级
     *
     * 提供mysql5.7升级mysql8.0的下发接口
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpgradeLargeVersionRequest 请求对象
     * @return AsyncInvoker<UpgradeLargeVersionRequest, UpgradeLargeVersionResponse>
     */
    public AsyncInvoker<UpgradeLargeVersionRequest, UpgradeLargeVersionResponse> upgradeLargeVersionAsyncInvoker(
        UpgradeLargeVersionRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.upgradeLargeVersion, hcClient);
    }

    /**
     * 上传历史会话分析
     *
     * 上传历史会话分析
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UploadHistorySessionAnalyaseRequest 请求对象
     * @return CompletableFuture<UploadHistorySessionAnalyaseResponse>
     */
    public CompletableFuture<UploadHistorySessionAnalyaseResponse> uploadHistorySessionAnalyaseAsync(
        UploadHistorySessionAnalyaseRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.uploadHistorySessionAnalyase);
    }

    /**
     * 上传历史会话分析
     *
     * 上传历史会话分析
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UploadHistorySessionAnalyaseRequest 请求对象
     * @return AsyncInvoker<UploadHistorySessionAnalyaseRequest, UploadHistorySessionAnalyaseResponse>
     */
    public AsyncInvoker<UploadHistorySessionAnalyaseRequest, UploadHistorySessionAnalyaseResponse> uploadHistorySessionAnalyaseAsyncInvoker(
        UploadHistorySessionAnalyaseRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.uploadHistorySessionAnalyase, hcClient);
    }

    /**
     * 查询API版本列表
     *
     * 查询API版本列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListApiVersionRequest 请求对象
     * @return CompletableFuture<ListApiVersionResponse>
     */
    public CompletableFuture<ListApiVersionResponse> listApiVersionAsync(ListApiVersionRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listApiVersion);
    }

    /**
     * 查询API版本列表
     *
     * 查询API版本列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListApiVersionRequest 请求对象
     * @return AsyncInvoker<ListApiVersionRequest, ListApiVersionResponse>
     */
    public AsyncInvoker<ListApiVersionRequest, ListApiVersionResponse> listApiVersionAsyncInvoker(
        ListApiVersionRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listApiVersion, hcClient);
    }

    /**
     * 查询API版本列表
     *
     * 查询API版本列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListApiVersionNewRequest 请求对象
     * @return CompletableFuture<ListApiVersionNewResponse>
     */
    public CompletableFuture<ListApiVersionNewResponse> listApiVersionNewAsync(ListApiVersionNewRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listApiVersionNew);
    }

    /**
     * 查询API版本列表
     *
     * 查询API版本列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListApiVersionNewRequest 请求对象
     * @return AsyncInvoker<ListApiVersionNewRequest, ListApiVersionNewResponse>
     */
    public AsyncInvoker<ListApiVersionNewRequest, ListApiVersionNewResponse> listApiVersionNewAsyncInvoker(
        ListApiVersionNewRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listApiVersionNew, hcClient);
    }

    /**
     * 查询指定的API版本信息
     *
     * 查询指定的API版本信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowApiVersionRequest 请求对象
     * @return CompletableFuture<ShowApiVersionResponse>
     */
    public CompletableFuture<ShowApiVersionResponse> showApiVersionAsync(ShowApiVersionRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showApiVersion);
    }

    /**
     * 查询指定的API版本信息
     *
     * 查询指定的API版本信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowApiVersionRequest 请求对象
     * @return AsyncInvoker<ShowApiVersionRequest, ShowApiVersionResponse>
     */
    public AsyncInvoker<ShowApiVersionRequest, ShowApiVersionResponse> showApiVersionAsyncInvoker(
        ShowApiVersionRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showApiVersion, hcClient);
    }

    /**
     * 获取msdtc本机信息
     *
     * 获取msdtc本机信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowMsdtcLocalHostRequest 请求对象
     * @return CompletableFuture<ShowMsdtcLocalHostResponse>
     */
    public CompletableFuture<ShowMsdtcLocalHostResponse> showMsdtcLocalHostAsync(ShowMsdtcLocalHostRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showMsdtcLocalHost);
    }

    /**
     * 获取msdtc本机信息
     *
     * 获取msdtc本机信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowMsdtcLocalHostRequest 请求对象
     * @return AsyncInvoker<ShowMsdtcLocalHostRequest, ShowMsdtcLocalHostResponse>
     */
    public AsyncInvoker<ShowMsdtcLocalHostRequest, ShowMsdtcLocalHostResponse> showMsdtcLocalHostAsyncInvoker(
        ShowMsdtcLocalHostRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showMsdtcLocalHost, hcClient);
    }

    /**
     * 授权数据库帐号
     *
     * 授权数据库帐号。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AllowDbUserPrivilegeRequest 请求对象
     * @return CompletableFuture<AllowDbUserPrivilegeResponse>
     */
    public CompletableFuture<AllowDbUserPrivilegeResponse> allowDbUserPrivilegeAsync(
        AllowDbUserPrivilegeRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.allowDbUserPrivilege);
    }

    /**
     * 授权数据库帐号
     *
     * 授权数据库帐号。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AllowDbUserPrivilegeRequest 请求对象
     * @return AsyncInvoker<AllowDbUserPrivilegeRequest, AllowDbUserPrivilegeResponse>
     */
    public AsyncInvoker<AllowDbUserPrivilegeRequest, AllowDbUserPrivilegeResponse> allowDbUserPrivilegeAsyncInvoker(
        AllowDbUserPrivilegeRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.allowDbUserPrivilege, hcClient);
    }

    /**
     * 创建数据库
     *
     * 创建数据库。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateDatabaseRequest 请求对象
     * @return CompletableFuture<CreateDatabaseResponse>
     */
    public CompletableFuture<CreateDatabaseResponse> createDatabaseAsync(CreateDatabaseRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.createDatabase);
    }

    /**
     * 创建数据库
     *
     * 创建数据库。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateDatabaseRequest 请求对象
     * @return AsyncInvoker<CreateDatabaseRequest, CreateDatabaseResponse>
     */
    public AsyncInvoker<CreateDatabaseRequest, CreateDatabaseResponse> createDatabaseAsyncInvoker(
        CreateDatabaseRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.createDatabase, hcClient);
    }

    /**
     * 创建数据库用户
     *
     * 在指定实例中创建数据库帐号。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateDbUserRequest 请求对象
     * @return CompletableFuture<CreateDbUserResponse>
     */
    public CompletableFuture<CreateDbUserResponse> createDbUserAsync(CreateDbUserRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.createDbUser);
    }

    /**
     * 创建数据库用户
     *
     * 在指定实例中创建数据库帐号。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateDbUserRequest 请求对象
     * @return AsyncInvoker<CreateDbUserRequest, CreateDbUserResponse>
     */
    public AsyncInvoker<CreateDbUserRequest, CreateDbUserResponse> createDbUserAsyncInvoker(
        CreateDbUserRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.createDbUser, hcClient);
    }

    /**
     * 删除数据库
     *
     * 删除数据库。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteDatabaseRequest 请求对象
     * @return CompletableFuture<DeleteDatabaseResponse>
     */
    public CompletableFuture<DeleteDatabaseResponse> deleteDatabaseAsync(DeleteDatabaseRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.deleteDatabase);
    }

    /**
     * 删除数据库
     *
     * 删除数据库。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteDatabaseRequest 请求对象
     * @return AsyncInvoker<DeleteDatabaseRequest, DeleteDatabaseResponse>
     */
    public AsyncInvoker<DeleteDatabaseRequest, DeleteDatabaseResponse> deleteDatabaseAsyncInvoker(
        DeleteDatabaseRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.deleteDatabase, hcClient);
    }

    /**
     * 删除数据库用户
     *
     * 删除数据库用户。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteDbUserRequest 请求对象
     * @return CompletableFuture<DeleteDbUserResponse>
     */
    public CompletableFuture<DeleteDbUserResponse> deleteDbUserAsync(DeleteDbUserRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.deleteDbUser);
    }

    /**
     * 删除数据库用户
     *
     * 删除数据库用户。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteDbUserRequest 请求对象
     * @return AsyncInvoker<DeleteDbUserRequest, DeleteDbUserResponse>
     */
    public AsyncInvoker<DeleteDbUserRequest, DeleteDbUserResponse> deleteDbUserAsyncInvoker(
        DeleteDbUserRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.deleteDbUser, hcClient);
    }

    /**
     * 查询指定用户的已授权数据库
     *
     * 查询指定用户的已授权数据库。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListAuthorizedDatabasesRequest 请求对象
     * @return CompletableFuture<ListAuthorizedDatabasesResponse>
     */
    public CompletableFuture<ListAuthorizedDatabasesResponse> listAuthorizedDatabasesAsync(
        ListAuthorizedDatabasesRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listAuthorizedDatabases);
    }

    /**
     * 查询指定用户的已授权数据库
     *
     * 查询指定用户的已授权数据库。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListAuthorizedDatabasesRequest 请求对象
     * @return AsyncInvoker<ListAuthorizedDatabasesRequest, ListAuthorizedDatabasesResponse>
     */
    public AsyncInvoker<ListAuthorizedDatabasesRequest, ListAuthorizedDatabasesResponse> listAuthorizedDatabasesAsyncInvoker(
        ListAuthorizedDatabasesRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listAuthorizedDatabases, hcClient);
    }

    /**
     * 查询指定数据库的已授权用户
     *
     * 查询指定数据库的已授权用户。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListAuthorizedDbUsersRequest 请求对象
     * @return CompletableFuture<ListAuthorizedDbUsersResponse>
     */
    public CompletableFuture<ListAuthorizedDbUsersResponse> listAuthorizedDbUsersAsync(
        ListAuthorizedDbUsersRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listAuthorizedDbUsers);
    }

    /**
     * 查询指定数据库的已授权用户
     *
     * 查询指定数据库的已授权用户。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListAuthorizedDbUsersRequest 请求对象
     * @return AsyncInvoker<ListAuthorizedDbUsersRequest, ListAuthorizedDbUsersResponse>
     */
    public AsyncInvoker<ListAuthorizedDbUsersRequest, ListAuthorizedDbUsersResponse> listAuthorizedDbUsersAsyncInvoker(
        ListAuthorizedDbUsersRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listAuthorizedDbUsers, hcClient);
    }

    /**
     * 查询数据库列表
     *
     * 查询数据库列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDatabasesRequest 请求对象
     * @return CompletableFuture<ListDatabasesResponse>
     */
    public CompletableFuture<ListDatabasesResponse> listDatabasesAsync(ListDatabasesRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listDatabases);
    }

    /**
     * 查询数据库列表
     *
     * 查询数据库列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDatabasesRequest 请求对象
     * @return AsyncInvoker<ListDatabasesRequest, ListDatabasesResponse>
     */
    public AsyncInvoker<ListDatabasesRequest, ListDatabasesResponse> listDatabasesAsyncInvoker(
        ListDatabasesRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listDatabases, hcClient);
    }

    /**
     * 查询数据库用户列表
     *
     * 查询数据库用户列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDbUsersRequest 请求对象
     * @return CompletableFuture<ListDbUsersResponse>
     */
    public CompletableFuture<ListDbUsersResponse> listDbUsersAsync(ListDbUsersRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listDbUsers);
    }

    /**
     * 查询数据库用户列表
     *
     * 查询数据库用户列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDbUsersRequest 请求对象
     * @return AsyncInvoker<ListDbUsersRequest, ListDbUsersResponse>
     */
    public AsyncInvoker<ListDbUsersRequest, ListDbUsersResponse> listDbUsersAsyncInvoker(ListDbUsersRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listDbUsers, hcClient);
    }

    /**
     * 查询实例代理节点的引擎版本信息
     *
     * 获取某个实例下代理节点的引擎版本信息，用于版本升级判断。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListInstanceAllProxyVersionRequest 请求对象
     * @return CompletableFuture<ListInstanceAllProxyVersionResponse>
     */
    public CompletableFuture<ListInstanceAllProxyVersionResponse> listInstanceAllProxyVersionAsync(
        ListInstanceAllProxyVersionRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listInstanceAllProxyVersion);
    }

    /**
     * 查询实例代理节点的引擎版本信息
     *
     * 获取某个实例下代理节点的引擎版本信息，用于版本升级判断。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListInstanceAllProxyVersionRequest 请求对象
     * @return AsyncInvoker<ListInstanceAllProxyVersionRequest, ListInstanceAllProxyVersionResponse>
     */
    public AsyncInvoker<ListInstanceAllProxyVersionRequest, ListInstanceAllProxyVersionResponse> listInstanceAllProxyVersionAsyncInvoker(
        ListInstanceAllProxyVersionRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listInstanceAllProxyVersion, hcClient);
    }

    /**
     * 重置数据库密码
     *
     * 重置数据库密码.
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ResetPwdRequest 请求对象
     * @return CompletableFuture<ResetPwdResponse>
     */
    public CompletableFuture<ResetPwdResponse> resetPwdAsync(ResetPwdRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.resetPwd);
    }

    /**
     * 重置数据库密码
     *
     * 重置数据库密码.
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ResetPwdRequest 请求对象
     * @return AsyncInvoker<ResetPwdRequest, ResetPwdResponse>
     */
    public AsyncInvoker<ResetPwdRequest, ResetPwdResponse> resetPwdAsyncInvoker(ResetPwdRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.resetPwd, hcClient);
    }

    /**
     * 解除数据库帐号权限
     *
     * 解除数据库帐号权限。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RevokeRequest 请求对象
     * @return CompletableFuture<RevokeResponse>
     */
    public CompletableFuture<RevokeResponse> revokeAsync(RevokeRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.revoke);
    }

    /**
     * 解除数据库帐号权限
     *
     * 解除数据库帐号权限。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RevokeRequest 请求对象
     * @return AsyncInvoker<RevokeRequest, RevokeResponse>
     */
    public AsyncInvoker<RevokeRequest, RevokeResponse> revokeAsyncInvoker(RevokeRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.revoke, hcClient);
    }

    /**
     * 设置数据库账号密码
     *
     * 设置数据库账号密码
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetDbUserPwdRequest 请求对象
     * @return CompletableFuture<SetDbUserPwdResponse>
     */
    public CompletableFuture<SetDbUserPwdResponse> setDbUserPwdAsync(SetDbUserPwdRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.setDbUserPwd);
    }

    /**
     * 设置数据库账号密码
     *
     * 设置数据库账号密码
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetDbUserPwdRequest 请求对象
     * @return AsyncInvoker<SetDbUserPwdRequest, SetDbUserPwdResponse>
     */
    public AsyncInvoker<SetDbUserPwdRequest, SetDbUserPwdResponse> setDbUserPwdAsyncInvoker(
        SetDbUserPwdRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.setDbUserPwd, hcClient);
    }

    /**
     * 设置数据库用户只读参数
     *
     * 根据业务需求，设置数据库用户只读
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetReadOnlySwitchRequest 请求对象
     * @return CompletableFuture<SetReadOnlySwitchResponse>
     */
    public CompletableFuture<SetReadOnlySwitchResponse> setReadOnlySwitchAsync(SetReadOnlySwitchRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.setReadOnlySwitch);
    }

    /**
     * 设置数据库用户只读参数
     *
     * 根据业务需求，设置数据库用户只读
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetReadOnlySwitchRequest 请求对象
     * @return AsyncInvoker<SetReadOnlySwitchRequest, SetReadOnlySwitchResponse>
     */
    public AsyncInvoker<SetReadOnlySwitchRequest, SetReadOnlySwitchResponse> setReadOnlySwitchAsyncInvoker(
        SetReadOnlySwitchRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.setReadOnlySwitch, hcClient);
    }

    /**
     * 查询数据库代理慢日志信息列表
     *
     * 查询数据库代理慢日志信息列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowMySqlProxySlowLogListRequest 请求对象
     * @return CompletableFuture<ShowMySqlProxySlowLogListResponse>
     */
    public CompletableFuture<ShowMySqlProxySlowLogListResponse> showMySqlProxySlowLogListAsync(
        ShowMySqlProxySlowLogListRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showMySqlProxySlowLogList);
    }

    /**
     * 查询数据库代理慢日志信息列表
     *
     * 查询数据库代理慢日志信息列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowMySqlProxySlowLogListRequest 请求对象
     * @return AsyncInvoker<ShowMySqlProxySlowLogListRequest, ShowMySqlProxySlowLogListResponse>
     */
    public AsyncInvoker<ShowMySqlProxySlowLogListRequest, ShowMySqlProxySlowLogListResponse> showMySqlProxySlowLogListAsyncInvoker(
        ShowMySqlProxySlowLogListRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showMySqlProxySlowLogList, hcClient);
    }

    /**
     * 数据库代理绑定解绑弹性公网IP
     *
     * 数据库代理绑定解绑弹性公网IP。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SwitchMySqlProxyEipRequest 请求对象
     * @return CompletableFuture<SwitchMySqlProxyEipResponse>
     */
    public CompletableFuture<SwitchMySqlProxyEipResponse> switchMySqlProxyEipAsync(SwitchMySqlProxyEipRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.switchMySqlProxyEip);
    }

    /**
     * 数据库代理绑定解绑弹性公网IP
     *
     * 数据库代理绑定解绑弹性公网IP。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SwitchMySqlProxyEipRequest 请求对象
     * @return AsyncInvoker<SwitchMySqlProxyEipRequest, SwitchMySqlProxyEipResponse>
     */
    public AsyncInvoker<SwitchMySqlProxyEipRequest, SwitchMySqlProxyEipResponse> switchMySqlProxyEipAsyncInvoker(
        SwitchMySqlProxyEipRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.switchMySqlProxyEip, hcClient);
    }

    /**
     * 更改数据库代理慢日志上报开关
     *
     * 更改数据库代理慢日志上报开关。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SwitchMySqlProxySlowLogRequest 请求对象
     * @return CompletableFuture<SwitchMySqlProxySlowLogResponse>
     */
    public CompletableFuture<SwitchMySqlProxySlowLogResponse> switchMySqlProxySlowLogAsync(
        SwitchMySqlProxySlowLogRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.switchMySqlProxySlowLog);
    }

    /**
     * 更改数据库代理慢日志上报开关
     *
     * 更改数据库代理慢日志上报开关。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SwitchMySqlProxySlowLogRequest 请求对象
     * @return AsyncInvoker<SwitchMySqlProxySlowLogRequest, SwitchMySqlProxySlowLogResponse>
     */
    public AsyncInvoker<SwitchMySqlProxySlowLogRequest, SwitchMySqlProxySlowLogResponse> switchMySqlProxySlowLogAsyncInvoker(
        SwitchMySqlProxySlowLogRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.switchMySqlProxySlowLog, hcClient);
    }

    /**
     * 修改指定实例的数据库备注
     *
     * 修改指定实例中的数据库备注。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateDatabaseRequest 请求对象
     * @return CompletableFuture<UpdateDatabaseResponse>
     */
    public CompletableFuture<UpdateDatabaseResponse> updateDatabaseAsync(UpdateDatabaseRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.updateDatabase);
    }

    /**
     * 修改指定实例的数据库备注
     *
     * 修改指定实例中的数据库备注。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateDatabaseRequest 请求对象
     * @return AsyncInvoker<UpdateDatabaseRequest, UpdateDatabaseResponse>
     */
    public AsyncInvoker<UpdateDatabaseRequest, UpdateDatabaseResponse> updateDatabaseAsyncInvoker(
        UpdateDatabaseRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.updateDatabase, hcClient);
    }

    /**
     * 修改数据库用户名备注
     *
     * 修改数据库用户名备注
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateDbUserCommentRequest 请求对象
     * @return CompletableFuture<UpdateDbUserCommentResponse>
     */
    public CompletableFuture<UpdateDbUserCommentResponse> updateDbUserCommentAsync(UpdateDbUserCommentRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.updateDbUserComment);
    }

    /**
     * 修改数据库用户名备注
     *
     * 修改数据库用户名备注
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateDbUserCommentRequest 请求对象
     * @return AsyncInvoker<UpdateDbUserCommentRequest, UpdateDbUserCommentResponse>
     */
    public AsyncInvoker<UpdateDbUserCommentRequest, UpdateDbUserCommentResponse> updateDbUserCommentAsyncInvoker(
        UpdateDbUserCommentRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.updateDbUserComment, hcClient);
    }

    /**
     * 修改实例下用户host信息
     *
     * 修改实例下用户host信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateHostPrivilegeRequest 请求对象
     * @return CompletableFuture<UpdateHostPrivilegeResponse>
     */
    public CompletableFuture<UpdateHostPrivilegeResponse> updateHostPrivilegeAsync(UpdateHostPrivilegeRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.updateHostPrivilege);
    }

    /**
     * 修改实例下用户host信息
     *
     * 修改实例下用户host信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateHostPrivilegeRequest 请求对象
     * @return AsyncInvoker<UpdateHostPrivilegeRequest, UpdateHostPrivilegeResponse>
     */
    public AsyncInvoker<UpdateHostPrivilegeRequest, UpdateHostPrivilegeResponse> updateHostPrivilegeAsyncInvoker(
        UpdateHostPrivilegeRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.updateHostPrivilege, hcClient);
    }

    /**
     * 修改数据库代理端口号
     *
     * 修改数据库代理端口号。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateInstancesProxyPortRequest 请求对象
     * @return CompletableFuture<UpdateInstancesProxyPortResponse>
     */
    public CompletableFuture<UpdateInstancesProxyPortResponse> updateInstancesProxyPortAsync(
        UpdateInstancesProxyPortRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.updateInstancesProxyPort);
    }

    /**
     * 修改数据库代理端口号
     *
     * 修改数据库代理端口号。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateInstancesProxyPortRequest 请求对象
     * @return AsyncInvoker<UpdateInstancesProxyPortRequest, UpdateInstancesProxyPortResponse>
     */
    public AsyncInvoker<UpdateInstancesProxyPortRequest, UpdateInstancesProxyPortResponse> updateInstancesProxyPortAsyncInvoker(
        UpdateInstancesProxyPortRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.updateInstancesProxyPort, hcClient);
    }

    /**
     * 授权数据库帐号
     *
     * 在指定实例的数据库中, 设置帐号的权限。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AllowDbPrivilegeRequest 请求对象
     * @return CompletableFuture<AllowDbPrivilegeResponse>
     */
    public CompletableFuture<AllowDbPrivilegeResponse> allowDbPrivilegeAsync(AllowDbPrivilegeRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.allowDbPrivilege);
    }

    /**
     * 授权数据库帐号
     *
     * 在指定实例的数据库中, 设置帐号的权限。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AllowDbPrivilegeRequest 请求对象
     * @return AsyncInvoker<AllowDbPrivilegeRequest, AllowDbPrivilegeResponse>
     */
    public AsyncInvoker<AllowDbPrivilegeRequest, AllowDbPrivilegeResponse> allowDbPrivilegeAsyncInvoker(
        AllowDbPrivilegeRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.allowDbPrivilege, hcClient);
    }

    /**
     * 数据库代理规格变更
     *
     * 数据库代理实例进行规格变更。
     * 
     * - 调用接口前，您需要了解API 认证鉴权。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ChangeProxyScaleRequest 请求对象
     * @return CompletableFuture<ChangeProxyScaleResponse>
     */
    public CompletableFuture<ChangeProxyScaleResponse> changeProxyScaleAsync(ChangeProxyScaleRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.changeProxyScale);
    }

    /**
     * 数据库代理规格变更
     *
     * 数据库代理实例进行规格变更。
     * 
     * - 调用接口前，您需要了解API 认证鉴权。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ChangeProxyScaleRequest 请求对象
     * @return AsyncInvoker<ChangeProxyScaleRequest, ChangeProxyScaleResponse>
     */
    public AsyncInvoker<ChangeProxyScaleRequest, ChangeProxyScaleResponse> changeProxyScaleAsyncInvoker(
        ChangeProxyScaleRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.changeProxyScale, hcClient);
    }

    /**
     * 修改读写分离阈值
     *
     * 修改指定实例的读写分离延时阈值。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ChangeTheDelayThresholdRequest 请求对象
     * @return CompletableFuture<ChangeTheDelayThresholdResponse>
     */
    public CompletableFuture<ChangeTheDelayThresholdResponse> changeTheDelayThresholdAsync(
        ChangeTheDelayThresholdRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.changeTheDelayThreshold);
    }

    /**
     * 修改读写分离阈值
     *
     * 修改指定实例的读写分离延时阈值。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ChangeTheDelayThresholdRequest 请求对象
     * @return AsyncInvoker<ChangeTheDelayThresholdRequest, ChangeTheDelayThresholdResponse>
     */
    public AsyncInvoker<ChangeTheDelayThresholdRequest, ChangeTheDelayThresholdResponse> changeTheDelayThresholdAsyncInvoker(
        ChangeTheDelayThresholdRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.changeTheDelayThreshold, hcClient);
    }

    /**
     * 创建数据库
     *
     * 在指定实例中创建数据库。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreatePostgresqlDatabaseRequest 请求对象
     * @return CompletableFuture<CreatePostgresqlDatabaseResponse>
     */
    public CompletableFuture<CreatePostgresqlDatabaseResponse> createPostgresqlDatabaseAsync(
        CreatePostgresqlDatabaseRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.createPostgresqlDatabase);
    }

    /**
     * 创建数据库
     *
     * 在指定实例中创建数据库。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreatePostgresqlDatabaseRequest 请求对象
     * @return AsyncInvoker<CreatePostgresqlDatabaseRequest, CreatePostgresqlDatabaseResponse>
     */
    public AsyncInvoker<CreatePostgresqlDatabaseRequest, CreatePostgresqlDatabaseResponse> createPostgresqlDatabaseAsyncInvoker(
        CreatePostgresqlDatabaseRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.createPostgresqlDatabase, hcClient);
    }

    /**
     * 创建数据库SCHEMA
     *
     * 在指定实例的数据库中, 创建数据库schema。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreatePostgresqlDatabaseSchemaRequest 请求对象
     * @return CompletableFuture<CreatePostgresqlDatabaseSchemaResponse>
     */
    public CompletableFuture<CreatePostgresqlDatabaseSchemaResponse> createPostgresqlDatabaseSchemaAsync(
        CreatePostgresqlDatabaseSchemaRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.createPostgresqlDatabaseSchema);
    }

    /**
     * 创建数据库SCHEMA
     *
     * 在指定实例的数据库中, 创建数据库schema。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreatePostgresqlDatabaseSchemaRequest 请求对象
     * @return AsyncInvoker<CreatePostgresqlDatabaseSchemaRequest, CreatePostgresqlDatabaseSchemaResponse>
     */
    public AsyncInvoker<CreatePostgresqlDatabaseSchemaRequest, CreatePostgresqlDatabaseSchemaResponse> createPostgresqlDatabaseSchemaAsyncInvoker(
        CreatePostgresqlDatabaseSchemaRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.createPostgresqlDatabaseSchema, hcClient);
    }

    /**
     * 创建数据库用户
     *
     * 在指定实例中创建数据库用户。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreatePostgresqlDbUserRequest 请求对象
     * @return CompletableFuture<CreatePostgresqlDbUserResponse>
     */
    public CompletableFuture<CreatePostgresqlDbUserResponse> createPostgresqlDbUserAsync(
        CreatePostgresqlDbUserRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.createPostgresqlDbUser);
    }

    /**
     * 创建数据库用户
     *
     * 在指定实例中创建数据库用户。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreatePostgresqlDbUserRequest 请求对象
     * @return AsyncInvoker<CreatePostgresqlDbUserRequest, CreatePostgresqlDbUserResponse>
     */
    public AsyncInvoker<CreatePostgresqlDbUserRequest, CreatePostgresqlDbUserResponse> createPostgresqlDbUserAsyncInvoker(
        CreatePostgresqlDbUserRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.createPostgresqlDbUser, hcClient);
    }

    /**
     * 创建插件
     *
     * 在指定数据库上创建插件。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreatePostgresqlExtensionRequest 请求对象
     * @return CompletableFuture<CreatePostgresqlExtensionResponse>
     */
    public CompletableFuture<CreatePostgresqlExtensionResponse> createPostgresqlExtensionAsync(
        CreatePostgresqlExtensionRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.createPostgresqlExtension);
    }

    /**
     * 创建插件
     *
     * 在指定数据库上创建插件。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreatePostgresqlExtensionRequest 请求对象
     * @return AsyncInvoker<CreatePostgresqlExtensionRequest, CreatePostgresqlExtensionResponse>
     */
    public AsyncInvoker<CreatePostgresqlExtensionRequest, CreatePostgresqlExtensionResponse> createPostgresqlExtensionAsyncInvoker(
        CreatePostgresqlExtensionRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.createPostgresqlExtension, hcClient);
    }

    /**
     * 删除数据库
     *
     * 删除数据库。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeletePostgresqlDatabaseRequest 请求对象
     * @return CompletableFuture<DeletePostgresqlDatabaseResponse>
     */
    public CompletableFuture<DeletePostgresqlDatabaseResponse> deletePostgresqlDatabaseAsync(
        DeletePostgresqlDatabaseRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.deletePostgresqlDatabase);
    }

    /**
     * 删除数据库
     *
     * 删除数据库。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeletePostgresqlDatabaseRequest 请求对象
     * @return AsyncInvoker<DeletePostgresqlDatabaseRequest, DeletePostgresqlDatabaseResponse>
     */
    public AsyncInvoker<DeletePostgresqlDatabaseRequest, DeletePostgresqlDatabaseResponse> deletePostgresqlDatabaseAsyncInvoker(
        DeletePostgresqlDatabaseRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.deletePostgresqlDatabase, hcClient);
    }

    /**
     * 删除数据库用户
     *
     * 删除数据库用户。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeletePostgresqlDbUserRequest 请求对象
     * @return CompletableFuture<DeletePostgresqlDbUserResponse>
     */
    public CompletableFuture<DeletePostgresqlDbUserResponse> deletePostgresqlDbUserAsync(
        DeletePostgresqlDbUserRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.deletePostgresqlDbUser);
    }

    /**
     * 删除数据库用户
     *
     * 删除数据库用户。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeletePostgresqlDbUserRequest 请求对象
     * @return AsyncInvoker<DeletePostgresqlDbUserRequest, DeletePostgresqlDbUserResponse>
     */
    public AsyncInvoker<DeletePostgresqlDbUserRequest, DeletePostgresqlDbUserResponse> deletePostgresqlDbUserAsyncInvoker(
        DeletePostgresqlDbUserRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.deletePostgresqlDbUser, hcClient);
    }

    /**
     * 删除插件
     *
     * 在指定数据库上删除插件。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeletePostgresqlExtensionRequest 请求对象
     * @return CompletableFuture<DeletePostgresqlExtensionResponse>
     */
    public CompletableFuture<DeletePostgresqlExtensionResponse> deletePostgresqlExtensionAsync(
        DeletePostgresqlExtensionRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.deletePostgresqlExtension);
    }

    /**
     * 删除插件
     *
     * 在指定数据库上删除插件。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeletePostgresqlExtensionRequest 请求对象
     * @return AsyncInvoker<DeletePostgresqlExtensionRequest, DeletePostgresqlExtensionResponse>
     */
    public AsyncInvoker<DeletePostgresqlExtensionRequest, DeletePostgresqlExtensionResponse> deletePostgresqlExtensionAsyncInvoker(
        DeletePostgresqlExtensionRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.deletePostgresqlExtension, hcClient);
    }

    /**
     * 授予用户角色
     *
     * 授予用户角色
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ExecutePrivilegeDatabaseUserRoleRequest 请求对象
     * @return CompletableFuture<ExecutePrivilegeDatabaseUserRoleResponse>
     */
    public CompletableFuture<ExecutePrivilegeDatabaseUserRoleResponse> executePrivilegeDatabaseUserRoleAsync(
        ExecutePrivilegeDatabaseUserRoleRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.executePrivilegeDatabaseUserRole);
    }

    /**
     * 授予用户角色
     *
     * 授予用户角色
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ExecutePrivilegeDatabaseUserRoleRequest 请求对象
     * @return AsyncInvoker<ExecutePrivilegeDatabaseUserRoleRequest, ExecutePrivilegeDatabaseUserRoleResponse>
     */
    public AsyncInvoker<ExecutePrivilegeDatabaseUserRoleRequest, ExecutePrivilegeDatabaseUserRoleResponse> executePrivilegeDatabaseUserRoleAsyncInvoker(
        ExecutePrivilegeDatabaseUserRoleRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.executePrivilegeDatabaseUserRole, hcClient);
    }

    /**
     * 撤回用户角色
     *
     * 撤回用户角色
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ExecuteRevokeDatabaseUserRoleRequest 请求对象
     * @return CompletableFuture<ExecuteRevokeDatabaseUserRoleResponse>
     */
    public CompletableFuture<ExecuteRevokeDatabaseUserRoleResponse> executeRevokeDatabaseUserRoleAsync(
        ExecuteRevokeDatabaseUserRoleRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.executeRevokeDatabaseUserRole);
    }

    /**
     * 撤回用户角色
     *
     * 撤回用户角色
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ExecuteRevokeDatabaseUserRoleRequest 请求对象
     * @return AsyncInvoker<ExecuteRevokeDatabaseUserRoleRequest, ExecuteRevokeDatabaseUserRoleResponse>
     */
    public AsyncInvoker<ExecuteRevokeDatabaseUserRoleRequest, ExecuteRevokeDatabaseUserRoleResponse> executeRevokeDatabaseUserRoleAsyncInvoker(
        ExecuteRevokeDatabaseUserRoleRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.executeRevokeDatabaseUserRole, hcClient);
    }

    /**
     * 查询数据库角色信息
     *
     * 查询数据库角色信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDatabaseUserRoleRequest 请求对象
     * @return CompletableFuture<ListDatabaseUserRoleResponse>
     */
    public CompletableFuture<ListDatabaseUserRoleResponse> listDatabaseUserRoleAsync(
        ListDatabaseUserRoleRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listDatabaseUserRole);
    }

    /**
     * 查询数据库角色信息
     *
     * 查询数据库角色信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDatabaseUserRoleRequest 请求对象
     * @return AsyncInvoker<ListDatabaseUserRoleRequest, ListDatabaseUserRoleResponse>
     */
    public AsyncInvoker<ListDatabaseUserRoleRequest, ListDatabaseUserRoleResponse> listDatabaseUserRoleAsyncInvoker(
        ListDatabaseUserRoleRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listDatabaseUserRole, hcClient);
    }

    /**
     * 查询数据库SCHEMA列表
     *
     * 查询指定实例的数据库SCHEMA列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListPostgresqlDatabaseSchemasRequest 请求对象
     * @return CompletableFuture<ListPostgresqlDatabaseSchemasResponse>
     */
    public CompletableFuture<ListPostgresqlDatabaseSchemasResponse> listPostgresqlDatabaseSchemasAsync(
        ListPostgresqlDatabaseSchemasRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listPostgresqlDatabaseSchemas);
    }

    /**
     * 查询数据库SCHEMA列表
     *
     * 查询指定实例的数据库SCHEMA列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListPostgresqlDatabaseSchemasRequest 请求对象
     * @return AsyncInvoker<ListPostgresqlDatabaseSchemasRequest, ListPostgresqlDatabaseSchemasResponse>
     */
    public AsyncInvoker<ListPostgresqlDatabaseSchemasRequest, ListPostgresqlDatabaseSchemasResponse> listPostgresqlDatabaseSchemasAsyncInvoker(
        ListPostgresqlDatabaseSchemasRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listPostgresqlDatabaseSchemas, hcClient);
    }

    /**
     * 查询数据库列表
     *
     * 查询指定实例中的数据库列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListPostgresqlDatabasesRequest 请求对象
     * @return CompletableFuture<ListPostgresqlDatabasesResponse>
     */
    public CompletableFuture<ListPostgresqlDatabasesResponse> listPostgresqlDatabasesAsync(
        ListPostgresqlDatabasesRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listPostgresqlDatabases);
    }

    /**
     * 查询数据库列表
     *
     * 查询指定实例中的数据库列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListPostgresqlDatabasesRequest 请求对象
     * @return AsyncInvoker<ListPostgresqlDatabasesRequest, ListPostgresqlDatabasesResponse>
     */
    public AsyncInvoker<ListPostgresqlDatabasesRequest, ListPostgresqlDatabasesResponse> listPostgresqlDatabasesAsyncInvoker(
        ListPostgresqlDatabasesRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listPostgresqlDatabases, hcClient);
    }

    /**
     * 查询数据库用户列表
     *
     * 在指定实例中查询数据库用户列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListPostgresqlDbUserPaginatedRequest 请求对象
     * @return CompletableFuture<ListPostgresqlDbUserPaginatedResponse>
     */
    public CompletableFuture<ListPostgresqlDbUserPaginatedResponse> listPostgresqlDbUserPaginatedAsync(
        ListPostgresqlDbUserPaginatedRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listPostgresqlDbUserPaginated);
    }

    /**
     * 查询数据库用户列表
     *
     * 在指定实例中查询数据库用户列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListPostgresqlDbUserPaginatedRequest 请求对象
     * @return AsyncInvoker<ListPostgresqlDbUserPaginatedRequest, ListPostgresqlDbUserPaginatedResponse>
     */
    public AsyncInvoker<ListPostgresqlDbUserPaginatedRequest, ListPostgresqlDbUserPaginatedResponse> listPostgresqlDbUserPaginatedAsyncInvoker(
        ListPostgresqlDbUserPaginatedRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listPostgresqlDbUserPaginated, hcClient);
    }

    /**
     * 查询插件
     *
     * 获取指定数据库的插件信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListPostgresqlExtensionRequest 请求对象
     * @return CompletableFuture<ListPostgresqlExtensionResponse>
     */
    public CompletableFuture<ListPostgresqlExtensionResponse> listPostgresqlExtensionAsync(
        ListPostgresqlExtensionRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listPostgresqlExtension);
    }

    /**
     * 查询插件
     *
     * 获取指定数据库的插件信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListPostgresqlExtensionRequest 请求对象
     * @return AsyncInvoker<ListPostgresqlExtensionRequest, ListPostgresqlExtensionResponse>
     */
    public AsyncInvoker<ListPostgresqlExtensionRequest, ListPostgresqlExtensionResponse> listPostgresqlExtensionAsyncInvoker(
        ListPostgresqlExtensionRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listPostgresqlExtension, hcClient);
    }

    /**
     * 解除数据库帐号权限
     *
     * 解除数据库帐号权限
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RevokePostgresqlDbPrivilegeRequest 请求对象
     * @return CompletableFuture<RevokePostgresqlDbPrivilegeResponse>
     */
    public CompletableFuture<RevokePostgresqlDbPrivilegeResponse> revokePostgresqlDbPrivilegeAsync(
        RevokePostgresqlDbPrivilegeRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.revokePostgresqlDbPrivilege);
    }

    /**
     * 解除数据库帐号权限
     *
     * 解除数据库帐号权限
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RevokePostgresqlDbPrivilegeRequest 请求对象
     * @return AsyncInvoker<RevokePostgresqlDbPrivilegeRequest, RevokePostgresqlDbPrivilegeResponse>
     */
    public AsyncInvoker<RevokePostgresqlDbPrivilegeRequest, RevokePostgresqlDbPrivilegeResponse> revokePostgresqlDbPrivilegeAsyncInvoker(
        RevokePostgresqlDbPrivilegeRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.revokePostgresqlDbPrivilege, hcClient);
    }

    /**
     * 查询数据库代理可变更的规格
     *
     * 查询数据库代理可变更的规格信息。
     * 
     * - 调用接口前，您需要了解API 认证鉴权。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SearchQueryScaleComputeFlavorsRequest 请求对象
     * @return CompletableFuture<SearchQueryScaleComputeFlavorsResponse>
     */
    public CompletableFuture<SearchQueryScaleComputeFlavorsResponse> searchQueryScaleComputeFlavorsAsync(
        SearchQueryScaleComputeFlavorsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.searchQueryScaleComputeFlavors);
    }

    /**
     * 查询数据库代理可变更的规格
     *
     * 查询数据库代理可变更的规格信息。
     * 
     * - 调用接口前，您需要了解API 认证鉴权。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SearchQueryScaleComputeFlavorsRequest 请求对象
     * @return AsyncInvoker<SearchQueryScaleComputeFlavorsRequest, SearchQueryScaleComputeFlavorsResponse>
     */
    public AsyncInvoker<SearchQueryScaleComputeFlavorsRequest, SearchQueryScaleComputeFlavorsResponse> searchQueryScaleComputeFlavorsAsyncInvoker(
        SearchQueryScaleComputeFlavorsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.searchQueryScaleComputeFlavors, hcClient);
    }

    /**
     * 查询数据库代理可变更的规格
     *
     * 查询数据库代理可变更的规格信息。
     * 
     * - 调用接口前，您需要了解API 认证鉴权。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SearchQueryScaleFlavorsRequest 请求对象
     * @return CompletableFuture<SearchQueryScaleFlavorsResponse>
     */
    public CompletableFuture<SearchQueryScaleFlavorsResponse> searchQueryScaleFlavorsAsync(
        SearchQueryScaleFlavorsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.searchQueryScaleFlavors);
    }

    /**
     * 查询数据库代理可变更的规格
     *
     * 查询数据库代理可变更的规格信息。
     * 
     * - 调用接口前，您需要了解API 认证鉴权。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SearchQueryScaleFlavorsRequest 请求对象
     * @return AsyncInvoker<SearchQueryScaleFlavorsRequest, SearchQueryScaleFlavorsResponse>
     */
    public AsyncInvoker<SearchQueryScaleFlavorsRequest, SearchQueryScaleFlavorsResponse> searchQueryScaleFlavorsAsyncInvoker(
        SearchQueryScaleFlavorsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.searchQueryScaleFlavors, hcClient);
    }

    /**
     * 设置数据库用户权限
     *
     * 设置数据库用户权限：只读或可读写。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetDatabaseUserPrivilegeRequest 请求对象
     * @return CompletableFuture<SetDatabaseUserPrivilegeResponse>
     */
    public CompletableFuture<SetDatabaseUserPrivilegeResponse> setDatabaseUserPrivilegeAsync(
        SetDatabaseUserPrivilegeRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.setDatabaseUserPrivilege);
    }

    /**
     * 设置数据库用户权限
     *
     * 设置数据库用户权限：只读或可读写。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetDatabaseUserPrivilegeRequest 请求对象
     * @return AsyncInvoker<SetDatabaseUserPrivilegeRequest, SetDatabaseUserPrivilegeResponse>
     */
    public AsyncInvoker<SetDatabaseUserPrivilegeRequest, SetDatabaseUserPrivilegeResponse> setDatabaseUserPrivilegeAsyncInvoker(
        SetDatabaseUserPrivilegeRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.setDatabaseUserPrivilege, hcClient);
    }

    /**
     * 重置数据库帐号密码
     *
     * 重置指定数据库帐号的密码。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetPostgresqlDbUserPwdRequest 请求对象
     * @return CompletableFuture<SetPostgresqlDbUserPwdResponse>
     */
    public CompletableFuture<SetPostgresqlDbUserPwdResponse> setPostgresqlDbUserPwdAsync(
        SetPostgresqlDbUserPwdRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.setPostgresqlDbUserPwd);
    }

    /**
     * 重置数据库帐号密码
     *
     * 重置指定数据库帐号的密码。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetPostgresqlDbUserPwdRequest 请求对象
     * @return AsyncInvoker<SetPostgresqlDbUserPwdRequest, SetPostgresqlDbUserPwdResponse>
     */
    public AsyncInvoker<SetPostgresqlDbUserPwdRequest, SetPostgresqlDbUserPwdResponse> setPostgresqlDbUserPwdAsyncInvoker(
        SetPostgresqlDbUserPwdRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.setPostgresqlDbUserPwd, hcClient);
    }

    /**
     * 查询数据库代理信息
     *
     * 查询指定实例的数据库代理详细信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowInformationAboutDatabaseProxyRequest 请求对象
     * @return CompletableFuture<ShowInformationAboutDatabaseProxyResponse>
     */
    public CompletableFuture<ShowInformationAboutDatabaseProxyResponse> showInformationAboutDatabaseProxyAsync(
        ShowInformationAboutDatabaseProxyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showInformationAboutDatabaseProxy);
    }

    /**
     * 查询数据库代理信息
     *
     * 查询指定实例的数据库代理详细信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowInformationAboutDatabaseProxyRequest 请求对象
     * @return AsyncInvoker<ShowInformationAboutDatabaseProxyRequest, ShowInformationAboutDatabaseProxyResponse>
     */
    public AsyncInvoker<ShowInformationAboutDatabaseProxyRequest, ShowInformationAboutDatabaseProxyResponse> showInformationAboutDatabaseProxyAsyncInvoker(
        ShowInformationAboutDatabaseProxyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showInformationAboutDatabaseProxy, hcClient);
    }

    /**
     * 获取实例指定参数的值
     *
     * 获取实例指定参数的值。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowPostgresqlParamValueRequest 请求对象
     * @return CompletableFuture<ShowPostgresqlParamValueResponse>
     */
    public CompletableFuture<ShowPostgresqlParamValueResponse> showPostgresqlParamValueAsync(
        ShowPostgresqlParamValueRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showPostgresqlParamValue);
    }

    /**
     * 获取实例指定参数的值
     *
     * 获取实例指定参数的值。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowPostgresqlParamValueRequest 请求对象
     * @return AsyncInvoker<ShowPostgresqlParamValueRequest, ShowPostgresqlParamValueResponse>
     */
    public AsyncInvoker<ShowPostgresqlParamValueRequest, ShowPostgresqlParamValueResponse> showPostgresqlParamValueAsyncInvoker(
        ShowPostgresqlParamValueRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showPostgresqlParamValue, hcClient);
    }

    /**
     * 查询wal日志恢复时间窗
     *
     * 查询wal日志恢复时间窗
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowRecoveryTimeWindowRequest 请求对象
     * @return CompletableFuture<ShowRecoveryTimeWindowResponse>
     */
    public CompletableFuture<ShowRecoveryTimeWindowResponse> showRecoveryTimeWindowAsync(
        ShowRecoveryTimeWindowRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showRecoveryTimeWindow);
    }

    /**
     * 查询wal日志恢复时间窗
     *
     * 查询wal日志恢复时间窗
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowRecoveryTimeWindowRequest 请求对象
     * @return AsyncInvoker<ShowRecoveryTimeWindowRequest, ShowRecoveryTimeWindowResponse>
     */
    public AsyncInvoker<ShowRecoveryTimeWindowRequest, ShowRecoveryTimeWindowResponse> showRecoveryTimeWindowAsyncInvoker(
        ShowRecoveryTimeWindowRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showRecoveryTimeWindow, hcClient);
    }

    /**
     * 获取wal日志延迟回放状态
     *
     * 获取wal日志延迟回放状态
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowReplayDelayStatusRequest 请求对象
     * @return CompletableFuture<ShowReplayDelayStatusResponse>
     */
    public CompletableFuture<ShowReplayDelayStatusResponse> showReplayDelayStatusAsync(
        ShowReplayDelayStatusRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showReplayDelayStatus);
    }

    /**
     * 获取wal日志延迟回放状态
     *
     * 获取wal日志延迟回放状态
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowReplayDelayStatusRequest 请求对象
     * @return AsyncInvoker<ShowReplayDelayStatusRequest, ShowReplayDelayStatusResponse>
     */
    public AsyncInvoker<ShowReplayDelayStatusRequest, ShowReplayDelayStatusResponse> showReplayDelayStatusAsyncInvoker(
        ShowReplayDelayStatusRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showReplayDelayStatus, hcClient);
    }

    /**
     * 开启数据库代理
     *
     * 为指定实例开启数据库代理。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request StartDatabaseProxyRequest 请求对象
     * @return CompletableFuture<StartDatabaseProxyResponse>
     */
    public CompletableFuture<StartDatabaseProxyResponse> startDatabaseProxyAsync(StartDatabaseProxyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.startDatabaseProxy);
    }

    /**
     * 开启数据库代理
     *
     * 为指定实例开启数据库代理。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request StartDatabaseProxyRequest 请求对象
     * @return AsyncInvoker<StartDatabaseProxyRequest, StartDatabaseProxyResponse>
     */
    public AsyncInvoker<StartDatabaseProxyRequest, StartDatabaseProxyResponse> startDatabaseProxyAsyncInvoker(
        StartDatabaseProxyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.startDatabaseProxy, hcClient);
    }

    /**
     * 关闭数据库代理
     *
     * 为指定实例关闭数据库代理。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request StopDatabaseProxyRequest 请求对象
     * @return CompletableFuture<StopDatabaseProxyResponse>
     */
    public CompletableFuture<StopDatabaseProxyResponse> stopDatabaseProxyAsync(StopDatabaseProxyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.stopDatabaseProxy);
    }

    /**
     * 关闭数据库代理
     *
     * 为指定实例关闭数据库代理。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request StopDatabaseProxyRequest 请求对象
     * @return AsyncInvoker<StopDatabaseProxyRequest, StopDatabaseProxyResponse>
     */
    public AsyncInvoker<StopDatabaseProxyRequest, StopDatabaseProxyResponse> stopDatabaseProxyAsyncInvoker(
        StopDatabaseProxyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.stopDatabaseProxy, hcClient);
    }

    /**
     * 中止/恢复wal日志回放
     *
     * 中止/恢复wal日志回放
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SwitchLogReplayRequest 请求对象
     * @return CompletableFuture<SwitchLogReplayResponse>
     */
    public CompletableFuture<SwitchLogReplayResponse> switchLogReplayAsync(SwitchLogReplayRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.switchLogReplay);
    }

    /**
     * 中止/恢复wal日志回放
     *
     * 中止/恢复wal日志回放
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SwitchLogReplayRequest 请求对象
     * @return AsyncInvoker<SwitchLogReplayRequest, SwitchLogReplayResponse>
     */
    public AsyncInvoker<SwitchLogReplayRequest, SwitchLogReplayResponse> switchLogReplayAsyncInvoker(
        SwitchLogReplayRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.switchLogReplay, hcClient);
    }

    /**
     * 修改数据库owner
     *
     * 修改数据库owner
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateDatabaseOwnerRequest 请求对象
     * @return CompletableFuture<UpdateDatabaseOwnerResponse>
     */
    public CompletableFuture<UpdateDatabaseOwnerResponse> updateDatabaseOwnerAsync(UpdateDatabaseOwnerRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.updateDatabaseOwner);
    }

    /**
     * 修改数据库owner
     *
     * 修改数据库owner
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateDatabaseOwnerRequest 请求对象
     * @return AsyncInvoker<UpdateDatabaseOwnerRequest, UpdateDatabaseOwnerResponse>
     */
    public AsyncInvoker<UpdateDatabaseOwnerRequest, UpdateDatabaseOwnerResponse> updateDatabaseOwnerAsyncInvoker(
        UpdateDatabaseOwnerRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.updateDatabaseOwner, hcClient);
    }

    /**
     * 数据库帐号授权
     *
     * 数据库帐号授权。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateDbUserPrivilegeRequest 请求对象
     * @return CompletableFuture<UpdateDbUserPrivilegeResponse>
     */
    public CompletableFuture<UpdateDbUserPrivilegeResponse> updateDbUserPrivilegeAsync(
        UpdateDbUserPrivilegeRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.updateDbUserPrivilege);
    }

    /**
     * 数据库帐号授权
     *
     * 数据库帐号授权。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateDbUserPrivilegeRequest 请求对象
     * @return AsyncInvoker<UpdateDbUserPrivilegeRequest, UpdateDbUserPrivilegeResponse>
     */
    public AsyncInvoker<UpdateDbUserPrivilegeRequest, UpdateDbUserPrivilegeResponse> updateDbUserPrivilegeAsyncInvoker(
        UpdateDbUserPrivilegeRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.updateDbUserPrivilege, hcClient);
    }

    /**
     * 修改指定实例的数据库备注
     *
     * 修改指定实例中的数据库备注。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdatePostgresqlDatabaseRequest 请求对象
     * @return CompletableFuture<UpdatePostgresqlDatabaseResponse>
     */
    public CompletableFuture<UpdatePostgresqlDatabaseResponse> updatePostgresqlDatabaseAsync(
        UpdatePostgresqlDatabaseRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.updatePostgresqlDatabase);
    }

    /**
     * 修改指定实例的数据库备注
     *
     * 修改指定实例中的数据库备注。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdatePostgresqlDatabaseRequest 请求对象
     * @return AsyncInvoker<UpdatePostgresqlDatabaseRequest, UpdatePostgresqlDatabaseResponse>
     */
    public AsyncInvoker<UpdatePostgresqlDatabaseRequest, UpdatePostgresqlDatabaseResponse> updatePostgresqlDatabaseAsyncInvoker(
        UpdatePostgresqlDatabaseRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.updatePostgresqlDatabase, hcClient);
    }

    /**
     * 修改数据库用户名备注
     *
     * 修改数据库用户名备注
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdatePostgresqlDbUserCommentRequest 请求对象
     * @return CompletableFuture<UpdatePostgresqlDbUserCommentResponse>
     */
    public CompletableFuture<UpdatePostgresqlDbUserCommentResponse> updatePostgresqlDbUserCommentAsync(
        UpdatePostgresqlDbUserCommentRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.updatePostgresqlDbUserComment);
    }

    /**
     * 修改数据库用户名备注
     *
     * 修改数据库用户名备注
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdatePostgresqlDbUserCommentRequest 请求对象
     * @return AsyncInvoker<UpdatePostgresqlDbUserCommentRequest, UpdatePostgresqlDbUserCommentResponse>
     */
    public AsyncInvoker<UpdatePostgresqlDbUserCommentRequest, UpdatePostgresqlDbUserCommentResponse> updatePostgresqlDbUserCommentAsyncInvoker(
        UpdatePostgresqlDbUserCommentRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.updatePostgresqlDbUserComment, hcClient);
    }

    /**
     * 更新插件
     *
     * 在指定数据库上更新插件。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdatePostgresqlExtensionRequest 请求对象
     * @return CompletableFuture<UpdatePostgresqlExtensionResponse>
     */
    public CompletableFuture<UpdatePostgresqlExtensionResponse> updatePostgresqlExtensionAsync(
        UpdatePostgresqlExtensionRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.updatePostgresqlExtension);
    }

    /**
     * 更新插件
     *
     * 在指定数据库上更新插件。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdatePostgresqlExtensionRequest 请求对象
     * @return AsyncInvoker<UpdatePostgresqlExtensionRequest, UpdatePostgresqlExtensionResponse>
     */
    public AsyncInvoker<UpdatePostgresqlExtensionRequest, UpdatePostgresqlExtensionResponse> updatePostgresqlExtensionAsyncInvoker(
        UpdatePostgresqlExtensionRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.updatePostgresqlExtension, hcClient);
    }

    /**
     * 修改实例指定参数的值
     *
     * 修改实例指定参数的值。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdatePostgresqlParameterValueRequest 请求对象
     * @return CompletableFuture<UpdatePostgresqlParameterValueResponse>
     */
    public CompletableFuture<UpdatePostgresqlParameterValueResponse> updatePostgresqlParameterValueAsync(
        UpdatePostgresqlParameterValueRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.updatePostgresqlParameterValue);
    }

    /**
     * 修改实例指定参数的值
     *
     * 修改实例指定参数的值。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdatePostgresqlParameterValueRequest 请求对象
     * @return AsyncInvoker<UpdatePostgresqlParameterValueRequest, UpdatePostgresqlParameterValueResponse>
     */
    public AsyncInvoker<UpdatePostgresqlParameterValueRequest, UpdatePostgresqlParameterValueResponse> updatePostgresqlParameterValueAsyncInvoker(
        UpdatePostgresqlParameterValueRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.updatePostgresqlParameterValue, hcClient);
    }

    /**
     * 修改读写分离权重
     *
     * 修改指定实例的读写分离权重。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateReadWeightRequest 请求对象
     * @return CompletableFuture<UpdateReadWeightResponse>
     */
    public CompletableFuture<UpdateReadWeightResponse> updateReadWeightAsync(UpdateReadWeightRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.updateReadWeight);
    }

    /**
     * 修改读写分离权重
     *
     * 修改指定实例的读写分离权重。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateReadWeightRequest 请求对象
     * @return AsyncInvoker<UpdateReadWeightRequest, UpdateReadWeightResponse>
     */
    public AsyncInvoker<UpdateReadWeightRequest, UpdateReadWeightResponse> updateReadWeightAsyncInvoker(
        UpdateReadWeightRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.updateReadWeight, hcClient);
    }

    /**
     * 一键kill会话
     *
     * 一键kill会话
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateIntelligentKillSessionRequest 请求对象
     * @return CompletableFuture<CreateIntelligentKillSessionResponse>
     */
    public CompletableFuture<CreateIntelligentKillSessionResponse> createIntelligentKillSessionAsync(
        CreateIntelligentKillSessionRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.createIntelligentKillSession);
    }

    /**
     * 一键kill会话
     *
     * 一键kill会话
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateIntelligentKillSessionRequest 请求对象
     * @return AsyncInvoker<CreateIntelligentKillSessionRequest, CreateIntelligentKillSessionResponse>
     */
    public AsyncInvoker<CreateIntelligentKillSessionRequest, CreateIntelligentKillSessionResponse> createIntelligentKillSessionAsyncInvoker(
        CreateIntelligentKillSessionRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.createIntelligentKillSession, hcClient);
    }

    /**
     * 查询无索引表诊断数据
     *
     * 查询无索引表诊断数据
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request GetInstancesNoIndexTablesRequest 请求对象
     * @return CompletableFuture<GetInstancesNoIndexTablesResponse>
     */
    public CompletableFuture<GetInstancesNoIndexTablesResponse> getInstancesNoIndexTablesAsync(
        GetInstancesNoIndexTablesRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.getInstancesNoIndexTables);
    }

    /**
     * 查询无索引表诊断数据
     *
     * 查询无索引表诊断数据
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request GetInstancesNoIndexTablesRequest 请求对象
     * @return AsyncInvoker<GetInstancesNoIndexTablesRequest, GetInstancesNoIndexTablesResponse>
     */
    public AsyncInvoker<GetInstancesNoIndexTablesRequest, GetInstancesNoIndexTablesResponse> getInstancesNoIndexTablesAsyncInvoker(
        GetInstancesNoIndexTablesRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.getInstancesNoIndexTables, hcClient);
    }

    /**
     * 查询资源利用率
     *
     * 查询资源利用率
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request GetInstancesOpsResourceUsageRequest 请求对象
     * @return CompletableFuture<GetInstancesOpsResourceUsageResponse>
     */
    public CompletableFuture<GetInstancesOpsResourceUsageResponse> getInstancesOpsResourceUsageAsync(
        GetInstancesOpsResourceUsageRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.getInstancesOpsResourceUsage);
    }

    /**
     * 查询资源利用率
     *
     * 查询资源利用率
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request GetInstancesOpsResourceUsageRequest 请求对象
     * @return AsyncInvoker<GetInstancesOpsResourceUsageRequest, GetInstancesOpsResourceUsageResponse>
     */
    public AsyncInvoker<GetInstancesOpsResourceUsageRequest, GetInstancesOpsResourceUsageResponse> getInstancesOpsResourceUsageAsyncInvoker(
        GetInstancesOpsResourceUsageRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.getInstancesOpsResourceUsage, hcClient);
    }

    /**
     * 查询自治限流规则
     *
     * 查询自治限流规则
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request QueryAutoSqlLimitingRequest 请求对象
     * @return CompletableFuture<QueryAutoSqlLimitingResponse>
     */
    public CompletableFuture<QueryAutoSqlLimitingResponse> queryAutoSqlLimitingAsync(
        QueryAutoSqlLimitingRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.queryAutoSqlLimiting);
    }

    /**
     * 查询自治限流规则
     *
     * 查询自治限流规则
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request QueryAutoSqlLimitingRequest 请求对象
     * @return AsyncInvoker<QueryAutoSqlLimitingRequest, QueryAutoSqlLimitingResponse>
     */
    public AsyncInvoker<QueryAutoSqlLimitingRequest, QueryAutoSqlLimitingResponse> queryAutoSqlLimitingAsyncInvoker(
        QueryAutoSqlLimitingRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.queryAutoSqlLimiting, hcClient);
    }

    /**
     * 触发审计日志轮转
     *
     * 触发审计日志轮转
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RotateAuditLogRequest 请求对象
     * @return CompletableFuture<RotateAuditLogResponse>
     */
    public CompletableFuture<RotateAuditLogResponse> rotateAuditLogAsync(RotateAuditLogRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.rotateAuditLog);
    }

    /**
     * 触发审计日志轮转
     *
     * 触发审计日志轮转
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RotateAuditLogRequest 请求对象
     * @return AsyncInvoker<RotateAuditLogRequest, RotateAuditLogResponse>
     */
    public AsyncInvoker<RotateAuditLogRequest, RotateAuditLogResponse> rotateAuditLogAsyncInvoker(
        RotateAuditLogRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.rotateAuditLog, hcClient);
    }

    /**
     * 查询可收缩委托策略
     *
     * 查询可收缩委托策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowAgencyPolicyRequest 请求对象
     * @return CompletableFuture<ShowAgencyPolicyResponse>
     */
    public CompletableFuture<ShowAgencyPolicyResponse> showAgencyPolicyAsync(ShowAgencyPolicyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showAgencyPolicy);
    }

    /**
     * 查询可收缩委托策略
     *
     * 查询可收缩委托策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowAgencyPolicyRequest 请求对象
     * @return AsyncInvoker<ShowAgencyPolicyRequest, ShowAgencyPolicyResponse>
     */
    public AsyncInvoker<ShowAgencyPolicyRequest, ShowAgencyPolicyResponse> showAgencyPolicyAsyncInvoker(
        ShowAgencyPolicyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showAgencyPolicy, hcClient);
    }

    /**
     * 查询当前用户自动告警配置
     *
     * 查询当前用户自动告警配置
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowAutoCesAlarmRequest 请求对象
     * @return CompletableFuture<ShowAutoCesAlarmResponse>
     */
    public CompletableFuture<ShowAutoCesAlarmResponse> showAutoCesAlarmAsync(ShowAutoCesAlarmRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showAutoCesAlarm);
    }

    /**
     * 查询当前用户自动告警配置
     *
     * 查询当前用户自动告警配置
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowAutoCesAlarmRequest 请求对象
     * @return AsyncInvoker<ShowAutoCesAlarmRequest, ShowAutoCesAlarmResponse>
     */
    public AsyncInvoker<ShowAutoCesAlarmRequest, ShowAutoCesAlarmResponse> showAutoCesAlarmAsyncInvoker(
        ShowAutoCesAlarmRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showAutoCesAlarm, hcClient);
    }

    /**
     * 查询磁盘容量趋势诊断结果
     *
     * 查询磁盘容量趋势诊断结果
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowDiskSpaceDiagnosisRequest 请求对象
     * @return CompletableFuture<ShowDiskSpaceDiagnosisResponse>
     */
    public CompletableFuture<ShowDiskSpaceDiagnosisResponse> showDiskSpaceDiagnosisAsync(
        ShowDiskSpaceDiagnosisRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showDiskSpaceDiagnosis);
    }

    /**
     * 查询磁盘容量趋势诊断结果
     *
     * 查询磁盘容量趋势诊断结果
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowDiskSpaceDiagnosisRequest 请求对象
     * @return AsyncInvoker<ShowDiskSpaceDiagnosisRequest, ShowDiskSpaceDiagnosisResponse>
     */
    public AsyncInvoker<ShowDiskSpaceDiagnosisRequest, ShowDiskSpaceDiagnosisResponse> showDiskSpaceDiagnosisAsyncInvoker(
        ShowDiskSpaceDiagnosisRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showDiskSpaceDiagnosis, hcClient);
    }

    /**
     * 查询一键kill会话历史
     *
     * 查询一键kill会话历史
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowIntelligentKillSessionHistoryRequest 请求对象
     * @return CompletableFuture<ShowIntelligentKillSessionHistoryResponse>
     */
    public CompletableFuture<ShowIntelligentKillSessionHistoryResponse> showIntelligentKillSessionHistoryAsync(
        ShowIntelligentKillSessionHistoryRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showIntelligentKillSessionHistory);
    }

    /**
     * 查询一键kill会话历史
     *
     * 查询一键kill会话历史
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowIntelligentKillSessionHistoryRequest 请求对象
     * @return AsyncInvoker<ShowIntelligentKillSessionHistoryRequest, ShowIntelligentKillSessionHistoryResponse>
     */
    public AsyncInvoker<ShowIntelligentKillSessionHistoryRequest, ShowIntelligentKillSessionHistoryResponse> showIntelligentKillSessionHistoryAsyncInvoker(
        ShowIntelligentKillSessionHistoryRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showIntelligentKillSessionHistory, hcClient);
    }

    /**
     * 查询一键kill会话实时统计信息
     *
     * 查询一键kill会话实时统计信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowIntelligentKillSessionStatisticRequest 请求对象
     * @return CompletableFuture<ShowIntelligentKillSessionStatisticResponse>
     */
    public CompletableFuture<ShowIntelligentKillSessionStatisticResponse> showIntelligentKillSessionStatisticAsync(
        ShowIntelligentKillSessionStatisticRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showIntelligentKillSessionStatistic);
    }

    /**
     * 查询一键kill会话实时统计信息
     *
     * 查询一键kill会话实时统计信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowIntelligentKillSessionStatisticRequest 请求对象
     * @return AsyncInvoker<ShowIntelligentKillSessionStatisticRequest, ShowIntelligentKillSessionStatisticResponse>
     */
    public AsyncInvoker<ShowIntelligentKillSessionStatisticRequest, ShowIntelligentKillSessionStatisticResponse> showIntelligentKillSessionStatisticAsyncInvoker(
        ShowIntelligentKillSessionStatisticRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showIntelligentKillSessionStatistic, hcClient);
    }

    /**
     * 查询诊断项sql详情
     *
     * 查询诊断项sql详情
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowSqlDiagnosisRequest 请求对象
     * @return CompletableFuture<ShowSqlDiagnosisResponse>
     */
    public CompletableFuture<ShowSqlDiagnosisResponse> showSqlDiagnosisAsync(ShowSqlDiagnosisRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showSqlDiagnosis);
    }

    /**
     * 查询诊断项sql详情
     *
     * 查询诊断项sql详情
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowSqlDiagnosisRequest 请求对象
     * @return AsyncInvoker<ShowSqlDiagnosisRequest, ShowSqlDiagnosisResponse>
     */
    public AsyncInvoker<ShowSqlDiagnosisRequest, ShowSqlDiagnosisResponse> showSqlDiagnosisAsyncInvoker(
        ShowSqlDiagnosisRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showSqlDiagnosis, hcClient);
    }

    /**
     * 关闭自治限流
     *
     * 关闭指定实例的自治限流功能。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CloseAutoSqlLimitingRequest 请求对象
     * @return CompletableFuture<CloseAutoSqlLimitingResponse>
     */
    public CompletableFuture<CloseAutoSqlLimitingResponse> closeAutoSqlLimitingAsync(
        CloseAutoSqlLimitingRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.closeAutoSqlLimiting);
    }

    /**
     * 关闭自治限流
     *
     * 关闭指定实例的自治限流功能。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CloseAutoSqlLimitingRequest 请求对象
     * @return AsyncInvoker<CloseAutoSqlLimitingRequest, CloseAutoSqlLimitingResponse>
     */
    public AsyncInvoker<CloseAutoSqlLimitingRequest, CloseAutoSqlLimitingResponse> closeAutoSqlLimitingAsyncInvoker(
        CloseAutoSqlLimitingRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.closeAutoSqlLimiting, hcClient);
    }

    /**
     * 查询sql统计列表
     *
     * 查询sql统计列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSqlStatisticsRequest 请求对象
     * @return CompletableFuture<ListSqlStatisticsResponse>
     */
    public CompletableFuture<ListSqlStatisticsResponse> listSqlStatisticsAsync(ListSqlStatisticsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listSqlStatistics);
    }

    /**
     * 查询sql统计列表
     *
     * 查询sql统计列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSqlStatisticsRequest 请求对象
     * @return AsyncInvoker<ListSqlStatisticsRequest, ListSqlStatisticsResponse>
     */
    public AsyncInvoker<ListSqlStatisticsRequest, ListSqlStatisticsResponse> listSqlStatisticsAsyncInvoker(
        ListSqlStatisticsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listSqlStatistics, hcClient);
    }

    /**
     * 设置自治限流
     *
     * 设置指定实例的自治限流功能。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request OpenAutoSqlLimitingRequest 请求对象
     * @return CompletableFuture<OpenAutoSqlLimitingResponse>
     */
    public CompletableFuture<OpenAutoSqlLimitingResponse> openAutoSqlLimitingAsync(OpenAutoSqlLimitingRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.openAutoSqlLimiting);
    }

    /**
     * 设置自治限流
     *
     * 设置指定实例的自治限流功能。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request OpenAutoSqlLimitingRequest 请求对象
     * @return AsyncInvoker<OpenAutoSqlLimitingRequest, OpenAutoSqlLimitingResponse>
     */
    public AsyncInvoker<OpenAutoSqlLimitingRequest, OpenAutoSqlLimitingResponse> openAutoSqlLimitingAsyncInvoker(
        OpenAutoSqlLimitingRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.openAutoSqlLimiting, hcClient);
    }

    /**
     * sql统计视图重置
     *
     * sql统计视图重置
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ResetViewSqlStatisticsRequest 请求对象
     * @return CompletableFuture<ResetViewSqlStatisticsResponse>
     */
    public CompletableFuture<ResetViewSqlStatisticsResponse> resetViewSqlStatisticsAsync(
        ResetViewSqlStatisticsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.resetViewSqlStatistics);
    }

    /**
     * sql统计视图重置
     *
     * sql统计视图重置
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ResetViewSqlStatisticsRequest 请求对象
     * @return AsyncInvoker<ResetViewSqlStatisticsRequest, ResetViewSqlStatisticsResponse>
     */
    public AsyncInvoker<ResetViewSqlStatisticsRequest, ResetViewSqlStatisticsResponse> resetViewSqlStatisticsAsyncInvoker(
        ResetViewSqlStatisticsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.resetViewSqlStatistics, hcClient);
    }

    /**
     * 授权数据库帐号
     *
     * 授权数据库帐号。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AllowSqlserverDbUserPrivilegeRequest 请求对象
     * @return CompletableFuture<AllowSqlserverDbUserPrivilegeResponse>
     */
    public CompletableFuture<AllowSqlserverDbUserPrivilegeResponse> allowSqlserverDbUserPrivilegeAsync(
        AllowSqlserverDbUserPrivilegeRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.allowSqlserverDbUserPrivilege);
    }

    /**
     * 授权数据库帐号
     *
     * 授权数据库帐号。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AllowSqlserverDbUserPrivilegeRequest 请求对象
     * @return AsyncInvoker<AllowSqlserverDbUserPrivilegeRequest, AllowSqlserverDbUserPrivilegeResponse>
     */
    public AsyncInvoker<AllowSqlserverDbUserPrivilegeRequest, AllowSqlserverDbUserPrivilegeResponse> allowSqlserverDbUserPrivilegeAsyncInvoker(
        AllowSqlserverDbUserPrivilegeRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.allowSqlserverDbUserPrivilege, hcClient);
    }

    /**
     * 添加MSDTC
     *
     * 添加MSDTC相关主机host地址
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchAddMsdtcsRequest 请求对象
     * @return CompletableFuture<BatchAddMsdtcsResponse>
     */
    public CompletableFuture<BatchAddMsdtcsResponse> batchAddMsdtcsAsync(BatchAddMsdtcsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.batchAddMsdtcs);
    }

    /**
     * 添加MSDTC
     *
     * 添加MSDTC相关主机host地址
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchAddMsdtcsRequest 请求对象
     * @return AsyncInvoker<BatchAddMsdtcsRequest, BatchAddMsdtcsResponse>
     */
    public AsyncInvoker<BatchAddMsdtcsRequest, BatchAddMsdtcsResponse> batchAddMsdtcsAsyncInvoker(
        BatchAddMsdtcsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.batchAddMsdtcs, hcClient);
    }

    /**
     * 批量修改发布
     *
     * 批量修改发布。只支持批量修改快照策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchModifyPublicationRequest 请求对象
     * @return CompletableFuture<BatchModifyPublicationResponse>
     */
    public CompletableFuture<BatchModifyPublicationResponse> batchModifyPublicationAsync(
        BatchModifyPublicationRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.batchModifyPublication);
    }

    /**
     * 批量修改发布
     *
     * 批量修改发布。只支持批量修改快照策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchModifyPublicationRequest 请求对象
     * @return AsyncInvoker<BatchModifyPublicationRequest, BatchModifyPublicationResponse>
     */
    public AsyncInvoker<BatchModifyPublicationRequest, BatchModifyPublicationResponse> batchModifyPublicationAsyncInvoker(
        BatchModifyPublicationRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.batchModifyPublication, hcClient);
    }

    /**
     * 批量修改订阅
     *
     * 批量修改订阅
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchModifySubscriptionRequest 请求对象
     * @return CompletableFuture<BatchModifySubscriptionResponse>
     */
    public CompletableFuture<BatchModifySubscriptionResponse> batchModifySubscriptionAsync(
        BatchModifySubscriptionRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.batchModifySubscription);
    }

    /**
     * 批量修改订阅
     *
     * 批量修改订阅
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchModifySubscriptionRequest 请求对象
     * @return AsyncInvoker<BatchModifySubscriptionRequest, BatchModifySubscriptionResponse>
     */
    public AsyncInvoker<BatchModifySubscriptionRequest, BatchModifySubscriptionResponse> batchModifySubscriptionAsyncInvoker(
        BatchModifySubscriptionRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.batchModifySubscription, hcClient);
    }

    /**
     * 查询发布监控信息
     *
     * 查询发布监控信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CollectPublicationMonitorRequest 请求对象
     * @return CompletableFuture<CollectPublicationMonitorResponse>
     */
    public CompletableFuture<CollectPublicationMonitorResponse> collectPublicationMonitorAsync(
        CollectPublicationMonitorRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.collectPublicationMonitor);
    }

    /**
     * 查询发布监控信息
     *
     * 查询发布监控信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CollectPublicationMonitorRequest 请求对象
     * @return AsyncInvoker<CollectPublicationMonitorRequest, CollectPublicationMonitorResponse>
     */
    public AsyncInvoker<CollectPublicationMonitorRequest, CollectPublicationMonitorResponse> collectPublicationMonitorAsyncInvoker(
        CollectPublicationMonitorRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.collectPublicationMonitor, hcClient);
    }

    /**
     * 查询订阅监控信息
     *
     * 查询订阅监控信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CollectSubscriptionMonitorRequest 请求对象
     * @return CompletableFuture<CollectSubscriptionMonitorResponse>
     */
    public CompletableFuture<CollectSubscriptionMonitorResponse> collectSubscriptionMonitorAsync(
        CollectSubscriptionMonitorRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.collectSubscriptionMonitor);
    }

    /**
     * 查询订阅监控信息
     *
     * 查询订阅监控信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CollectSubscriptionMonitorRequest 请求对象
     * @return AsyncInvoker<CollectSubscriptionMonitorRequest, CollectSubscriptionMonitorResponse>
     */
    public AsyncInvoker<CollectSubscriptionMonitorRequest, CollectSubscriptionMonitorResponse> collectSubscriptionMonitorAsyncInvoker(
        CollectSubscriptionMonitorRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.collectSubscriptionMonitor, hcClient);
    }

    /**
     * 复制数据库
     *
     * 复制数据库
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CopyDatabaseRequest 请求对象
     * @return CompletableFuture<CopyDatabaseResponse>
     */
    public CompletableFuture<CopyDatabaseResponse> copyDatabaseAsync(CopyDatabaseRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.copyDatabase);
    }

    /**
     * 复制数据库
     *
     * 复制数据库
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CopyDatabaseRequest 请求对象
     * @return AsyncInvoker<CopyDatabaseRequest, CopyDatabaseResponse>
     */
    public AsyncInvoker<CopyDatabaseRequest, CopyDatabaseResponse> copyDatabaseAsyncInvoker(
        CopyDatabaseRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.copyDatabase, hcClient);
    }

    /**
     * 给当前实例配置分发服务器
     *
     * 给当前实例配置分发服务器
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateDistributionRequest 请求对象
     * @return CompletableFuture<CreateDistributionResponse>
     */
    public CompletableFuture<CreateDistributionResponse> createDistributionAsync(CreateDistributionRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.createDistribution);
    }

    /**
     * 给当前实例配置分发服务器
     *
     * 给当前实例配置分发服务器
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateDistributionRequest 请求对象
     * @return AsyncInvoker<CreateDistributionRequest, CreateDistributionResponse>
     */
    public AsyncInvoker<CreateDistributionRequest, CreateDistributionResponse> createDistributionAsyncInvoker(
        CreateDistributionRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.createDistribution, hcClient);
    }

    /**
     * 创建数据库定时任务策略
     *
     * 创建数据库定时任务策略。每个类型最多只能创建100个自定义策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateJobScheduleRequest 请求对象
     * @return CompletableFuture<CreateJobScheduleResponse>
     */
    public CompletableFuture<CreateJobScheduleResponse> createJobScheduleAsync(CreateJobScheduleRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.createJobSchedule);
    }

    /**
     * 创建数据库定时任务策略
     *
     * 创建数据库定时任务策略。每个类型最多只能创建100个自定义策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateJobScheduleRequest 请求对象
     * @return AsyncInvoker<CreateJobScheduleRequest, CreateJobScheduleResponse>
     */
    public AsyncInvoker<CreateJobScheduleRequest, CreateJobScheduleResponse> createJobScheduleAsyncInvoker(
        CreateJobScheduleRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.createJobSchedule, hcClient);
    }

    /**
     * 创建发布
     *
     * 创建发布
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreatePublicationRequest 请求对象
     * @return CompletableFuture<CreatePublicationResponse>
     */
    public CompletableFuture<CreatePublicationResponse> createPublicationAsync(CreatePublicationRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.createPublication);
    }

    /**
     * 创建发布
     *
     * 创建发布
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreatePublicationRequest 请求对象
     * @return AsyncInvoker<CreatePublicationRequest, CreatePublicationResponse>
     */
    public AsyncInvoker<CreatePublicationRequest, CreatePublicationResponse> createPublicationAsyncInvoker(
        CreatePublicationRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.createPublication, hcClient);
    }

    /**
     * 创建数据库
     *
     * 创建数据库。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateSqlserverDatabaseRequest 请求对象
     * @return CompletableFuture<CreateSqlserverDatabaseResponse>
     */
    public CompletableFuture<CreateSqlserverDatabaseResponse> createSqlserverDatabaseAsync(
        CreateSqlserverDatabaseRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.createSqlserverDatabase);
    }

    /**
     * 创建数据库
     *
     * 创建数据库。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateSqlserverDatabaseRequest 请求对象
     * @return AsyncInvoker<CreateSqlserverDatabaseRequest, CreateSqlserverDatabaseResponse>
     */
    public AsyncInvoker<CreateSqlserverDatabaseRequest, CreateSqlserverDatabaseResponse> createSqlserverDatabaseAsyncInvoker(
        CreateSqlserverDatabaseRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.createSqlserverDatabase, hcClient);
    }

    /**
     * 创建数据库用户
     *
     * 创建数据库用户。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateSqlserverDbUserRequest 请求对象
     * @return CompletableFuture<CreateSqlserverDbUserResponse>
     */
    public CompletableFuture<CreateSqlserverDbUserResponse> createSqlserverDbUserAsync(
        CreateSqlserverDbUserRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.createSqlserverDbUser);
    }

    /**
     * 创建数据库用户
     *
     * 创建数据库用户。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateSqlserverDbUserRequest 请求对象
     * @return AsyncInvoker<CreateSqlserverDbUserRequest, CreateSqlserverDbUserResponse>
     */
    public AsyncInvoker<CreateSqlserverDbUserRequest, CreateSqlserverDbUserResponse> createSqlserverDbUserAsyncInvoker(
        CreateSqlserverDbUserRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.createSqlserverDbUser, hcClient);
    }

    /**
     * 创建订阅
     *
     * 创建订阅
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateSubscriptionRequest 请求对象
     * @return CompletableFuture<CreateSubscriptionResponse>
     */
    public CompletableFuture<CreateSubscriptionResponse> createSubscriptionAsync(CreateSubscriptionRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.createSubscription);
    }

    /**
     * 创建订阅
     *
     * 创建订阅
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateSubscriptionRequest 请求对象
     * @return AsyncInvoker<CreateSubscriptionRequest, CreateSubscriptionResponse>
     */
    public AsyncInvoker<CreateSubscriptionRequest, CreateSubscriptionResponse> createSubscriptionAsyncInvoker(
        CreateSubscriptionRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.createSubscription, hcClient);
    }

    /**
     * 删除当前实例的分发服务器
     *
     * 删除当前实例的分发服务器
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteDistributionRequest 请求对象
     * @return CompletableFuture<DeleteDistributionResponse>
     */
    public CompletableFuture<DeleteDistributionResponse> deleteDistributionAsync(DeleteDistributionRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.deleteDistribution);
    }

    /**
     * 删除当前实例的分发服务器
     *
     * 删除当前实例的分发服务器
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteDistributionRequest 请求对象
     * @return AsyncInvoker<DeleteDistributionRequest, DeleteDistributionResponse>
     */
    public AsyncInvoker<DeleteDistributionRequest, DeleteDistributionResponse> deleteDistributionAsyncInvoker(
        DeleteDistributionRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.deleteDistribution, hcClient);
    }

    /**
     * 删除数据库定时任务策略
     *
     * 删除数据库定时任务策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteJobScheduleRequest 请求对象
     * @return CompletableFuture<DeleteJobScheduleResponse>
     */
    public CompletableFuture<DeleteJobScheduleResponse> deleteJobScheduleAsync(DeleteJobScheduleRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.deleteJobSchedule);
    }

    /**
     * 删除数据库定时任务策略
     *
     * 删除数据库定时任务策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteJobScheduleRequest 请求对象
     * @return AsyncInvoker<DeleteJobScheduleRequest, DeleteJobScheduleResponse>
     */
    public AsyncInvoker<DeleteJobScheduleRequest, DeleteJobScheduleResponse> deleteJobScheduleAsyncInvoker(
        DeleteJobScheduleRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.deleteJobSchedule, hcClient);
    }

    /**
     * 删除MSDTC
     *
     * 删除MSDTC相关主机host地址
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteMsdtcLocalHostRequest 请求对象
     * @return CompletableFuture<DeleteMsdtcLocalHostResponse>
     */
    public CompletableFuture<DeleteMsdtcLocalHostResponse> deleteMsdtcLocalHostAsync(
        DeleteMsdtcLocalHostRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.deleteMsdtcLocalHost);
    }

    /**
     * 删除MSDTC
     *
     * 删除MSDTC相关主机host地址
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteMsdtcLocalHostRequest 请求对象
     * @return AsyncInvoker<DeleteMsdtcLocalHostRequest, DeleteMsdtcLocalHostResponse>
     */
    public AsyncInvoker<DeleteMsdtcLocalHostRequest, DeleteMsdtcLocalHostResponse> deleteMsdtcLocalHostAsyncInvoker(
        DeleteMsdtcLocalHostRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.deleteMsdtcLocalHost, hcClient);
    }

    /**
     * 删除发布
     *
     * 删除发布
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeletePublicationRequest 请求对象
     * @return CompletableFuture<DeletePublicationResponse>
     */
    public CompletableFuture<DeletePublicationResponse> deletePublicationAsync(DeletePublicationRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.deletePublication);
    }

    /**
     * 删除发布
     *
     * 删除发布
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeletePublicationRequest 请求对象
     * @return AsyncInvoker<DeletePublicationRequest, DeletePublicationResponse>
     */
    public AsyncInvoker<DeletePublicationRequest, DeletePublicationResponse> deletePublicationAsyncInvoker(
        DeletePublicationRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.deletePublication, hcClient);
    }

    /**
     * 删除数据库
     *
     * 删除数据库。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteSqlserverDatabaseRequest 请求对象
     * @return CompletableFuture<DeleteSqlserverDatabaseResponse>
     */
    public CompletableFuture<DeleteSqlserverDatabaseResponse> deleteSqlserverDatabaseAsync(
        DeleteSqlserverDatabaseRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.deleteSqlserverDatabase);
    }

    /**
     * 删除数据库
     *
     * 删除数据库。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteSqlserverDatabaseRequest 请求对象
     * @return AsyncInvoker<DeleteSqlserverDatabaseRequest, DeleteSqlserverDatabaseResponse>
     */
    public AsyncInvoker<DeleteSqlserverDatabaseRequest, DeleteSqlserverDatabaseResponse> deleteSqlserverDatabaseAsyncInvoker(
        DeleteSqlserverDatabaseRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.deleteSqlserverDatabase, hcClient);
    }

    /**
     * 删除数据库
     *
     * 删除数据库。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteSqlserverDatabaseExRequest 请求对象
     * @return CompletableFuture<DeleteSqlserverDatabaseExResponse>
     */
    public CompletableFuture<DeleteSqlserverDatabaseExResponse> deleteSqlserverDatabaseExAsync(
        DeleteSqlserverDatabaseExRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.deleteSqlserverDatabaseEx);
    }

    /**
     * 删除数据库
     *
     * 删除数据库。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteSqlserverDatabaseExRequest 请求对象
     * @return AsyncInvoker<DeleteSqlserverDatabaseExRequest, DeleteSqlserverDatabaseExResponse>
     */
    public AsyncInvoker<DeleteSqlserverDatabaseExRequest, DeleteSqlserverDatabaseExResponse> deleteSqlserverDatabaseExAsyncInvoker(
        DeleteSqlserverDatabaseExRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.deleteSqlserverDatabaseEx, hcClient);
    }

    /**
     * 删除数据库用户
     *
     * 删除数据库用户。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteSqlserverDbUserRequest 请求对象
     * @return CompletableFuture<DeleteSqlserverDbUserResponse>
     */
    public CompletableFuture<DeleteSqlserverDbUserResponse> deleteSqlserverDbUserAsync(
        DeleteSqlserverDbUserRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.deleteSqlserverDbUser);
    }

    /**
     * 删除数据库用户
     *
     * 删除数据库用户。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteSqlserverDbUserRequest 请求对象
     * @return AsyncInvoker<DeleteSqlserverDbUserRequest, DeleteSqlserverDbUserResponse>
     */
    public AsyncInvoker<DeleteSqlserverDbUserRequest, DeleteSqlserverDbUserResponse> deleteSqlserverDbUserAsyncInvoker(
        DeleteSqlserverDbUserRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.deleteSqlserverDbUser, hcClient);
    }

    /**
     * 删除订阅
     *
     * 删除订阅
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteSubscriptionRequest 请求对象
     * @return CompletableFuture<DeleteSubscriptionResponse>
     */
    public CompletableFuture<DeleteSubscriptionResponse> deleteSubscriptionAsync(DeleteSubscriptionRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.deleteSubscription);
    }

    /**
     * 删除订阅
     *
     * 删除订阅
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteSubscriptionRequest 请求对象
     * @return AsyncInvoker<DeleteSubscriptionRequest, DeleteSubscriptionResponse>
     */
    public AsyncInvoker<DeleteSubscriptionRequest, DeleteSubscriptionResponse> deleteSubscriptionAsyncInvoker(
        DeleteSubscriptionRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.deleteSubscription, hcClient);
    }

    /**
     * 查询指定数据库的已授权用户
     *
     * 查询指定数据库的已授权用户。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListAuthorizedSqlserverDbUsersRequest 请求对象
     * @return CompletableFuture<ListAuthorizedSqlserverDbUsersResponse>
     */
    public CompletableFuture<ListAuthorizedSqlserverDbUsersResponse> listAuthorizedSqlserverDbUsersAsync(
        ListAuthorizedSqlserverDbUsersRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listAuthorizedSqlserverDbUsers);
    }

    /**
     * 查询指定数据库的已授权用户
     *
     * 查询指定数据库的已授权用户。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListAuthorizedSqlserverDbUsersRequest 请求对象
     * @return AsyncInvoker<ListAuthorizedSqlserverDbUsersRequest, ListAuthorizedSqlserverDbUsersResponse>
     */
    public AsyncInvoker<ListAuthorizedSqlserverDbUsersRequest, ListAuthorizedSqlserverDbUsersResponse> listAuthorizedSqlserverDbUsersAsyncInvoker(
        ListAuthorizedSqlserverDbUsersRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listAuthorizedSqlserverDbUsers, hcClient);
    }

    /**
     * 查询云市场服务商列表
     *
     * 查询云市场服务商列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListBusinessPartnersRequest 请求对象
     * @return CompletableFuture<ListBusinessPartnersResponse>
     */
    public CompletableFuture<ListBusinessPartnersResponse> listBusinessPartnersAsync(
        ListBusinessPartnersRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listBusinessPartners);
    }

    /**
     * 查询云市场服务商列表
     *
     * 查询云市场服务商列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListBusinessPartnersRequest 请求对象
     * @return AsyncInvoker<ListBusinessPartnersRequest, ListBusinessPartnersResponse>
     */
    public AsyncInvoker<ListBusinessPartnersRequest, ListBusinessPartnersResponse> listBusinessPartnersAsyncInvoker(
        ListBusinessPartnersRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listBusinessPartners, hcClient);
    }

    /**
     * 查询数据库代理作业执行历史步骤
     *
     * 查询数据库代理作业执行历史步骤。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDbAgentJobHistoryStepsRequest 请求对象
     * @return CompletableFuture<ListDbAgentJobHistoryStepsResponse>
     */
    public CompletableFuture<ListDbAgentJobHistoryStepsResponse> listDbAgentJobHistoryStepsAsync(
        ListDbAgentJobHistoryStepsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listDbAgentJobHistorySteps);
    }

    /**
     * 查询数据库代理作业执行历史步骤
     *
     * 查询数据库代理作业执行历史步骤。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDbAgentJobHistoryStepsRequest 请求对象
     * @return AsyncInvoker<ListDbAgentJobHistoryStepsRequest, ListDbAgentJobHistoryStepsResponse>
     */
    public AsyncInvoker<ListDbAgentJobHistoryStepsRequest, ListDbAgentJobHistoryStepsResponse> listDbAgentJobHistoryStepsAsyncInvoker(
        ListDbAgentJobHistoryStepsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listDbAgentJobHistorySteps, hcClient);
    }

    /**
     * 查询数据库代理作业执行历史
     *
     * 查询数据库代理作业执行历史。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDbAgentJobHistorysRequest 请求对象
     * @return CompletableFuture<ListDbAgentJobHistorysResponse>
     */
    public CompletableFuture<ListDbAgentJobHistorysResponse> listDbAgentJobHistorysAsync(
        ListDbAgentJobHistorysRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listDbAgentJobHistorys);
    }

    /**
     * 查询数据库代理作业执行历史
     *
     * 查询数据库代理作业执行历史。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDbAgentJobHistorysRequest 请求对象
     * @return AsyncInvoker<ListDbAgentJobHistorysRequest, ListDbAgentJobHistorysResponse>
     */
    public AsyncInvoker<ListDbAgentJobHistorysRequest, ListDbAgentJobHistorysResponse> listDbAgentJobHistorysAsyncInvoker(
        ListDbAgentJobHistorysRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listDbAgentJobHistorys, hcClient);
    }

    /**
     * 查询数据库代理作业列表
     *
     * 查询数据库代理作业列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDbAgentJobsRequest 请求对象
     * @return CompletableFuture<ListDbAgentJobsResponse>
     */
    public CompletableFuture<ListDbAgentJobsResponse> listDbAgentJobsAsync(ListDbAgentJobsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listDbAgentJobs);
    }

    /**
     * 查询数据库代理作业列表
     *
     * 查询数据库代理作业列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDbAgentJobsRequest 请求对象
     * @return AsyncInvoker<ListDbAgentJobsRequest, ListDbAgentJobsResponse>
     */
    public AsyncInvoker<ListDbAgentJobsRequest, ListDbAgentJobsResponse> listDbAgentJobsAsyncInvoker(
        ListDbAgentJobsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listDbAgentJobs, hcClient);
    }

    /**
     * 查询当前实例配置的分发服务器
     *
     * 查询当前实例配置的分发服务器
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDistributionRequest 请求对象
     * @return CompletableFuture<ListDistributionResponse>
     */
    public CompletableFuture<ListDistributionResponse> listDistributionAsync(ListDistributionRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listDistribution);
    }

    /**
     * 查询当前实例配置的分发服务器
     *
     * 查询当前实例配置的分发服务器
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDistributionRequest 请求对象
     * @return AsyncInvoker<ListDistributionRequest, ListDistributionResponse>
     */
    public AsyncInvoker<ListDistributionRequest, ListDistributionResponse> listDistributionAsyncInvoker(
        ListDistributionRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listDistribution, hcClient);
    }

    /**
     * 查询可配置为当前实例分发服务器的实例列表
     *
     * 查询可配置为当前实例分发服务器的实例列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDistributorInstancesRequest 请求对象
     * @return CompletableFuture<ListDistributorInstancesResponse>
     */
    public CompletableFuture<ListDistributorInstancesResponse> listDistributorInstancesAsync(
        ListDistributorInstancesRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listDistributorInstances);
    }

    /**
     * 查询可配置为当前实例分发服务器的实例列表
     *
     * 查询可配置为当前实例分发服务器的实例列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDistributorInstancesRequest 请求对象
     * @return AsyncInvoker<ListDistributorInstancesRequest, ListDistributorInstancesResponse>
     */
    public AsyncInvoker<ListDistributorInstancesRequest, ListDistributorInstancesResponse> listDistributorInstancesAsyncInvoker(
        ListDistributorInstancesRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listDistributorInstances, hcClient);
    }

    /**
     * 查询数据库定时任务策略
     *
     * 查询数据库定时任务策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListJobSchedulesRequest 请求对象
     * @return CompletableFuture<ListJobSchedulesResponse>
     */
    public CompletableFuture<ListJobSchedulesResponse> listJobSchedulesAsync(ListJobSchedulesRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listJobSchedules);
    }

    /**
     * 查询数据库定时任务策略
     *
     * 查询数据库定时任务策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListJobSchedulesRequest 请求对象
     * @return AsyncInvoker<ListJobSchedulesRequest, ListJobSchedulesResponse>
     */
    public AsyncInvoker<ListJobSchedulesRequest, ListJobSchedulesResponse> listJobSchedulesAsyncInvoker(
        ListJobSchedulesRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listJobSchedules, hcClient);
    }

    /**
     * 查询云市场引擎商品列表
     *
     * 查询云市场引擎商品列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListMarketplaceEngineProductsRequest 请求对象
     * @return CompletableFuture<ListMarketplaceEngineProductsResponse>
     */
    public CompletableFuture<ListMarketplaceEngineProductsResponse> listMarketplaceEngineProductsAsync(
        ListMarketplaceEngineProductsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listMarketplaceEngineProducts);
    }

    /**
     * 查询云市场引擎商品列表
     *
     * 查询云市场引擎商品列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListMarketplaceEngineProductsRequest 请求对象
     * @return AsyncInvoker<ListMarketplaceEngineProductsRequest, ListMarketplaceEngineProductsResponse>
     */
    public AsyncInvoker<ListMarketplaceEngineProductsRequest, ListMarketplaceEngineProductsResponse> listMarketplaceEngineProductsAsyncInvoker(
        ListMarketplaceEngineProductsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listMarketplaceEngineProducts, hcClient);
    }

    /**
     * 查询MSDTC的hosts信息
     *
     * 查询MSDTC的hosts信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListMsdtcHostsRequest 请求对象
     * @return CompletableFuture<ListMsdtcHostsResponse>
     */
    public CompletableFuture<ListMsdtcHostsResponse> listMsdtcHostsAsync(ListMsdtcHostsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listMsdtcHosts);
    }

    /**
     * 查询MSDTC的hosts信息
     *
     * 查询MSDTC的hosts信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListMsdtcHostsRequest 请求对象
     * @return AsyncInvoker<ListMsdtcHostsRequest, ListMsdtcHostsResponse>
     */
    public AsyncInvoker<ListMsdtcHostsRequest, ListMsdtcHostsResponse> listMsdtcHostsAsyncInvoker(
        ListMsdtcHostsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listMsdtcHosts, hcClient);
    }

    /**
     * 查询实例发布信息
     *
     * 查询实例发布信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListPublicationsRequest 请求对象
     * @return CompletableFuture<ListPublicationsResponse>
     */
    public CompletableFuture<ListPublicationsResponse> listPublicationsAsync(ListPublicationsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listPublications);
    }

    /**
     * 查询实例发布信息
     *
     * 查询实例发布信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListPublicationsRequest 请求对象
     * @return AsyncInvoker<ListPublicationsRequest, ListPublicationsResponse>
     */
    public AsyncInvoker<ListPublicationsRequest, ListPublicationsResponse> listPublicationsAsyncInvoker(
        ListPublicationsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listPublications, hcClient);
    }

    /**
     * 查询实例可选的发布
     *
     * 查询实例可选的RDS for SQL Server实例的发布
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListPublications4SubscriptionRequest 请求对象
     * @return CompletableFuture<ListPublications4SubscriptionResponse>
     */
    public CompletableFuture<ListPublications4SubscriptionResponse> listPublications4SubscriptionAsync(
        ListPublications4SubscriptionRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listPublications4Subscription);
    }

    /**
     * 查询实例可选的发布
     *
     * 查询实例可选的RDS for SQL Server实例的发布
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListPublications4SubscriptionRequest 请求对象
     * @return AsyncInvoker<ListPublications4SubscriptionRequest, ListPublications4SubscriptionResponse>
     */
    public AsyncInvoker<ListPublications4SubscriptionRequest, ListPublications4SubscriptionResponse> listPublications4SubscriptionAsyncInvoker(
        ListPublications4SubscriptionRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listPublications4Subscription, hcClient);
    }

    /**
     * 查询远程SQL Server数据库列表
     *
     * 查询远程SQL Server数据库列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListRemoteDbRequest 请求对象
     * @return CompletableFuture<ListRemoteDbResponse>
     */
    public CompletableFuture<ListRemoteDbResponse> listRemoteDbAsync(ListRemoteDbRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listRemoteDb);
    }

    /**
     * 查询远程SQL Server数据库列表
     *
     * 查询远程SQL Server数据库列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListRemoteDbRequest 请求对象
     * @return AsyncInvoker<ListRemoteDbRequest, ListRemoteDbResponse>
     */
    public AsyncInvoker<ListRemoteDbRequest, ListRemoteDbResponse> listRemoteDbAsyncInvoker(
        ListRemoteDbRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listRemoteDb, hcClient);
    }

    /**
     * 查询发布订阅报错列表
     *
     * 查询发布订阅报错列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListReplicationErrorsRequest 请求对象
     * @return CompletableFuture<ListReplicationErrorsResponse>
     */
    public CompletableFuture<ListReplicationErrorsResponse> listReplicationErrorsAsync(
        ListReplicationErrorsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listReplicationErrors);
    }

    /**
     * 查询发布订阅报错列表
     *
     * 查询发布订阅报错列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListReplicationErrorsRequest 请求对象
     * @return AsyncInvoker<ListReplicationErrorsRequest, ListReplicationErrorsResponse>
     */
    public AsyncInvoker<ListReplicationErrorsRequest, ListReplicationErrorsResponse> listReplicationErrorsAsyncInvoker(
        ListReplicationErrorsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listReplicationErrors, hcClient);
    }

    /**
     * 查询发布订阅配置文件列表
     *
     * 查询发布订阅配置文件列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListReplicationProfilesRequest 请求对象
     * @return CompletableFuture<ListReplicationProfilesResponse>
     */
    public CompletableFuture<ListReplicationProfilesResponse> listReplicationProfilesAsync(
        ListReplicationProfilesRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listReplicationProfiles);
    }

    /**
     * 查询发布订阅配置文件列表
     *
     * 查询发布订阅配置文件列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListReplicationProfilesRequest 请求对象
     * @return AsyncInvoker<ListReplicationProfilesRequest, ListReplicationProfilesResponse>
     */
    public AsyncInvoker<ListReplicationProfilesRequest, ListReplicationProfilesResponse> listReplicationProfilesAsyncInvoker(
        ListReplicationProfilesRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listReplicationProfiles, hcClient);
    }

    /**
     * 查询数据库列表
     *
     * 查询数据库列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSqlserverDatabasesRequest 请求对象
     * @return CompletableFuture<ListSqlserverDatabasesResponse>
     */
    public CompletableFuture<ListSqlserverDatabasesResponse> listSqlserverDatabasesAsync(
        ListSqlserverDatabasesRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listSqlserverDatabases);
    }

    /**
     * 查询数据库列表
     *
     * 查询数据库列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSqlserverDatabasesRequest 请求对象
     * @return AsyncInvoker<ListSqlserverDatabasesRequest, ListSqlserverDatabasesResponse>
     */
    public AsyncInvoker<ListSqlserverDatabasesRequest, ListSqlserverDatabasesResponse> listSqlserverDatabasesAsyncInvoker(
        ListSqlserverDatabasesRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listSqlserverDatabases, hcClient);
    }

    /**
     * 查询数据库用户列表
     *
     * 查询数据库用户列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSqlserverDbUsersRequest 请求对象
     * @return CompletableFuture<ListSqlserverDbUsersResponse>
     */
    public CompletableFuture<ListSqlserverDbUsersResponse> listSqlserverDbUsersAsync(
        ListSqlserverDbUsersRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listSqlserverDbUsers);
    }

    /**
     * 查询数据库用户列表
     *
     * 查询数据库用户列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSqlserverDbUsersRequest 请求对象
     * @return AsyncInvoker<ListSqlserverDbUsersRequest, ListSqlserverDbUsersResponse>
     */
    public AsyncInvoker<ListSqlserverDbUsersRequest, ListSqlserverDbUsersResponse> listSqlserverDbUsersAsyncInvoker(
        ListSqlserverDbUsersRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listSqlserverDbUsers, hcClient);
    }

    /**
     * 查询可配置为当前实例订阅服务器的实例列表
     *
     * 查询可配置为当前实例订阅服务器的实例列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSubscriberInstancesRequest 请求对象
     * @return CompletableFuture<ListSubscriberInstancesResponse>
     */
    public CompletableFuture<ListSubscriberInstancesResponse> listSubscriberInstancesAsync(
        ListSubscriberInstancesRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listSubscriberInstances);
    }

    /**
     * 查询可配置为当前实例订阅服务器的实例列表
     *
     * 查询可配置为当前实例订阅服务器的实例列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSubscriberInstancesRequest 请求对象
     * @return AsyncInvoker<ListSubscriberInstancesRequest, ListSubscriberInstancesResponse>
     */
    public AsyncInvoker<ListSubscriberInstancesRequest, ListSubscriberInstancesResponse> listSubscriberInstancesAsyncInvoker(
        ListSubscriberInstancesRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listSubscriberInstances, hcClient);
    }

    /**
     * 查询实例订阅信息
     *
     * 查询实例订阅信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSubscriptionsRequest 请求对象
     * @return CompletableFuture<ListSubscriptionsResponse>
     */
    public CompletableFuture<ListSubscriptionsResponse> listSubscriptionsAsync(ListSubscriptionsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listSubscriptions);
    }

    /**
     * 查询实例订阅信息
     *
     * 查询实例订阅信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSubscriptionsRequest 请求对象
     * @return AsyncInvoker<ListSubscriptionsRequest, ListSubscriptionsResponse>
     */
    public AsyncInvoker<ListSubscriptionsRequest, ListSubscriptionsResponse> listSubscriptionsAsyncInvoker(
        ListSubscriptionsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listSubscriptions, hcClient);
    }

    /**
     * 修改实例字符集
     *
     * 修改实例字符集。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ModifyCollationRequest 请求对象
     * @return CompletableFuture<ModifyCollationResponse>
     */
    public CompletableFuture<ModifyCollationResponse> modifyCollationAsync(ModifyCollationRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.modifyCollation);
    }

    /**
     * 修改实例字符集
     *
     * 修改实例字符集。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ModifyCollationRequest 请求对象
     * @return AsyncInvoker<ModifyCollationRequest, ModifyCollationResponse>
     */
    public AsyncInvoker<ModifyCollationRequest, ModifyCollationResponse> modifyCollationAsyncInvoker(
        ModifyCollationRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.modifyCollation, hcClient);
    }

    /**
     * 修改数据库代理作业
     *
     * 修改数据库代理作业。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ModifyDbAgentJobRequest 请求对象
     * @return CompletableFuture<ModifyDbAgentJobResponse>
     */
    public CompletableFuture<ModifyDbAgentJobResponse> modifyDbAgentJobAsync(ModifyDbAgentJobRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.modifyDbAgentJob);
    }

    /**
     * 修改数据库代理作业
     *
     * 修改数据库代理作业。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ModifyDbAgentJobRequest 请求对象
     * @return AsyncInvoker<ModifyDbAgentJobRequest, ModifyDbAgentJobResponse>
     */
    public AsyncInvoker<ModifyDbAgentJobRequest, ModifyDbAgentJobResponse> modifyDbAgentJobAsyncInvoker(
        ModifyDbAgentJobRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.modifyDbAgentJob, hcClient);
    }

    /**
     * 修改数据库定时任务策略
     *
     * 修改数据库定时任务策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ModifyJobScheduleRequest 请求对象
     * @return CompletableFuture<ModifyJobScheduleResponse>
     */
    public CompletableFuture<ModifyJobScheduleResponse> modifyJobScheduleAsync(ModifyJobScheduleRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.modifyJobSchedule);
    }

    /**
     * 修改数据库定时任务策略
     *
     * 修改数据库定时任务策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ModifyJobScheduleRequest 请求对象
     * @return AsyncInvoker<ModifyJobScheduleRequest, ModifyJobScheduleResponse>
     */
    public AsyncInvoker<ModifyJobScheduleRequest, ModifyJobScheduleResponse> modifyJobScheduleAsyncInvoker(
        ModifyJobScheduleRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.modifyJobSchedule, hcClient);
    }

    /**
     * 修改发布
     *
     * 修改发布
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ModifyPublicationRequest 请求对象
     * @return CompletableFuture<ModifyPublicationResponse>
     */
    public CompletableFuture<ModifyPublicationResponse> modifyPublicationAsync(ModifyPublicationRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.modifyPublication);
    }

    /**
     * 修改发布
     *
     * 修改发布
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ModifyPublicationRequest 请求对象
     * @return AsyncInvoker<ModifyPublicationRequest, ModifyPublicationResponse>
     */
    public AsyncInvoker<ModifyPublicationRequest, ModifyPublicationResponse> modifyPublicationAsyncInvoker(
        ModifyPublicationRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.modifyPublication, hcClient);
    }

    /**
     * 重新生成发布快照
     *
     * 重新生成发布快照。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RefreshPublicationSnapshotRequest 请求对象
     * @return CompletableFuture<RefreshPublicationSnapshotResponse>
     */
    public CompletableFuture<RefreshPublicationSnapshotResponse> refreshPublicationSnapshotAsync(
        RefreshPublicationSnapshotRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.refreshPublicationSnapshot);
    }

    /**
     * 重新生成发布快照
     *
     * 重新生成发布快照。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RefreshPublicationSnapshotRequest 请求对象
     * @return AsyncInvoker<RefreshPublicationSnapshotRequest, RefreshPublicationSnapshotResponse>
     */
    public AsyncInvoker<RefreshPublicationSnapshotRequest, RefreshPublicationSnapshotResponse> refreshPublicationSnapshotAsyncInvoker(
        RefreshPublicationSnapshotRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.refreshPublicationSnapshot, hcClient);
    }

    /**
     * 重新生成订阅
     *
     * 重新生成订阅。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RefreshSubscriptionRequest 请求对象
     * @return CompletableFuture<RefreshSubscriptionResponse>
     */
    public CompletableFuture<RefreshSubscriptionResponse> refreshSubscriptionAsync(RefreshSubscriptionRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.refreshSubscription);
    }

    /**
     * 重新生成订阅
     *
     * 重新生成订阅。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RefreshSubscriptionRequest 请求对象
     * @return AsyncInvoker<RefreshSubscriptionRequest, RefreshSubscriptionResponse>
     */
    public AsyncInvoker<RefreshSubscriptionRequest, RefreshSubscriptionResponse> refreshSubscriptionAsyncInvoker(
        RefreshSubscriptionRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.refreshSubscription, hcClient);
    }

    /**
     * 重启数据库代理作业
     *
     * 重启数据库代理作业。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RestartDbAgentJobRequest 请求对象
     * @return CompletableFuture<RestartDbAgentJobResponse>
     */
    public CompletableFuture<RestartDbAgentJobResponse> restartDbAgentJobAsync(RestartDbAgentJobRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.restartDbAgentJob);
    }

    /**
     * 重启数据库代理作业
     *
     * 重启数据库代理作业。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RestartDbAgentJobRequest 请求对象
     * @return AsyncInvoker<RestartDbAgentJobRequest, RestartDbAgentJobResponse>
     */
    public AsyncInvoker<RestartDbAgentJobRequest, RestartDbAgentJobResponse> restartDbAgentJobAsyncInvoker(
        RestartDbAgentJobRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.restartDbAgentJob, hcClient);
    }

    /**
     * 解除数据库帐号权限
     *
     * 解除数据库帐号权限。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RevokeSqlserverDbUserPrivilegeRequest 请求对象
     * @return CompletableFuture<RevokeSqlserverDbUserPrivilegeResponse>
     */
    public CompletableFuture<RevokeSqlserverDbUserPrivilegeResponse> revokeSqlserverDbUserPrivilegeAsync(
        RevokeSqlserverDbUserPrivilegeRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.revokeSqlserverDbUserPrivilege);
    }

    /**
     * 解除数据库帐号权限
     *
     * 解除数据库帐号权限。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RevokeSqlserverDbUserPrivilegeRequest 请求对象
     * @return AsyncInvoker<RevokeSqlserverDbUserPrivilegeRequest, RevokeSqlserverDbUserPrivilegeResponse>
     */
    public AsyncInvoker<RevokeSqlserverDbUserPrivilegeRequest, RevokeSqlserverDbUserPrivilegeResponse> revokeSqlserverDbUserPrivilegeAsyncInvoker(
        RevokeSqlserverDbUserPrivilegeRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.revokeSqlserverDbUserPrivilege, hcClient);
    }

    /**
     * 收缩数据库日志
     *
     * 收缩数据库日志
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetInstancesDbShrinkRequest 请求对象
     * @return CompletableFuture<SetInstancesDbShrinkResponse>
     */
    public CompletableFuture<SetInstancesDbShrinkResponse> setInstancesDbShrinkAsync(
        SetInstancesDbShrinkRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.setInstancesDbShrink);
    }

    /**
     * 收缩数据库日志
     *
     * 收缩数据库日志
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetInstancesDbShrinkRequest 请求对象
     * @return AsyncInvoker<SetInstancesDbShrinkRequest, SetInstancesDbShrinkResponse>
     */
    public AsyncInvoker<SetInstancesDbShrinkRequest, SetInstancesDbShrinkResponse> setInstancesDbShrinkAsyncInvoker(
        SetInstancesDbShrinkRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.setInstancesDbShrink, hcClient);
    }

    /**
     * 收缩数据库日志
     *
     * 收缩数据库日志
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetInstancesNewDbShrinkRequest 请求对象
     * @return CompletableFuture<SetInstancesNewDbShrinkResponse>
     */
    public CompletableFuture<SetInstancesNewDbShrinkResponse> setInstancesNewDbShrinkAsync(
        SetInstancesNewDbShrinkRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.setInstancesNewDbShrink);
    }

    /**
     * 收缩数据库日志
     *
     * 收缩数据库日志
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetInstancesNewDbShrinkRequest 请求对象
     * @return AsyncInvoker<SetInstancesNewDbShrinkRequest, SetInstancesNewDbShrinkResponse>
     */
    public AsyncInvoker<SetInstancesNewDbShrinkRequest, SetInstancesNewDbShrinkResponse> setInstancesNewDbShrinkAsyncInvoker(
        SetInstancesNewDbShrinkRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.setInstancesNewDbShrink, hcClient);
    }

    /**
     * 禁用启动切换数据库代理作业
     *
     * 禁用启动切换数据库代理作业。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SwitchDbAgentJobRequest 请求对象
     * @return CompletableFuture<SwitchDbAgentJobResponse>
     */
    public CompletableFuture<SwitchDbAgentJobResponse> switchDbAgentJobAsync(SwitchDbAgentJobRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.switchDbAgentJob);
    }

    /**
     * 禁用启动切换数据库代理作业
     *
     * 禁用启动切换数据库代理作业。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SwitchDbAgentJobRequest 请求对象
     * @return AsyncInvoker<SwitchDbAgentJobRequest, SwitchDbAgentJobResponse>
     */
    public AsyncInvoker<SwitchDbAgentJobRequest, SwitchDbAgentJobResponse> switchDbAgentJobAsyncInvoker(
        SwitchDbAgentJobRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.switchDbAgentJob, hcClient);
    }

    /**
     * 同步发布订阅元数据
     *
     * 同步发布订阅元数据。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SyncReplicationMetadataRequest 请求对象
     * @return CompletableFuture<SyncReplicationMetadataResponse>
     */
    public CompletableFuture<SyncReplicationMetadataResponse> syncReplicationMetadataAsync(
        SyncReplicationMetadataRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.syncReplicationMetadata);
    }

    /**
     * 同步发布订阅元数据
     *
     * 同步发布订阅元数据。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SyncReplicationMetadataRequest 请求对象
     * @return AsyncInvoker<SyncReplicationMetadataRequest, SyncReplicationMetadataResponse>
     */
    public AsyncInvoker<SyncReplicationMetadataRequest, SyncReplicationMetadataResponse> syncReplicationMetadataAsyncInvoker(
        SyncReplicationMetadataRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.syncReplicationMetadata, hcClient);
    }

    /**
     * 更新统计信息
     *
     * 更新统计信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateStatisticsRequest 请求对象
     * @return CompletableFuture<UpdateStatisticsResponse>
     */
    public CompletableFuture<UpdateStatisticsResponse> updateStatisticsAsync(UpdateStatisticsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.updateStatistics);
    }

    /**
     * 更新统计信息
     *
     * 更新统计信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateStatisticsRequest 请求对象
     * @return AsyncInvoker<UpdateStatisticsRequest, UpdateStatisticsResponse>
     */
    public AsyncInvoker<UpdateStatisticsRequest, UpdateStatisticsResponse> updateStatisticsAsyncInvoker(
        UpdateStatisticsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.updateStatistics, hcClient);
    }

    /**
     * 登录测试
     *
     * RDS for SQL Server实例间或与远程SQL Server数据库的连通性测试
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ValidateInstanceConnectionRequest 请求对象
     * @return CompletableFuture<ValidateInstanceConnectionResponse>
     */
    public CompletableFuture<ValidateInstanceConnectionResponse> validateInstanceConnectionAsync(
        ValidateInstanceConnectionRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.validateInstanceConnection);
    }

    /**
     * 登录测试
     *
     * RDS for SQL Server实例间或与远程SQL Server数据库的连通性测试
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ValidateInstanceConnectionRequest 请求对象
     * @return AsyncInvoker<ValidateInstanceConnectionRequest, ValidateInstanceConnectionResponse>
     */
    public AsyncInvoker<ValidateInstanceConnectionRequest, ValidateInstanceConnectionResponse> validateInstanceConnectionAsyncInvoker(
        ValidateInstanceConnectionRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.validateInstanceConnection, hcClient);
    }

    /**
     * 创建Supabase应用
     *
     * 创建Supabase应用。支持两类路径：
     * 1) 同时创建托管的PostgreSQL实例（manage_type&#x3D;newly_instance）；
     * 2) 关联已有PostgreSQL实例（manage_type&#x3D;existed_instance）。
     * 异步接口，返回job_id（按需）或order_id（包周期）。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateSupabaseApplicationRequest 请求对象
     * @return CompletableFuture<CreateSupabaseApplicationResponse>
     */
    public CompletableFuture<CreateSupabaseApplicationResponse> createSupabaseApplicationAsync(
        CreateSupabaseApplicationRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.createSupabaseApplication);
    }

    /**
     * 创建Supabase应用
     *
     * 创建Supabase应用。支持两类路径：
     * 1) 同时创建托管的PostgreSQL实例（manage_type&#x3D;newly_instance）；
     * 2) 关联已有PostgreSQL实例（manage_type&#x3D;existed_instance）。
     * 异步接口，返回job_id（按需）或order_id（包周期）。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateSupabaseApplicationRequest 请求对象
     * @return AsyncInvoker<CreateSupabaseApplicationRequest, CreateSupabaseApplicationResponse>
     */
    public AsyncInvoker<CreateSupabaseApplicationRequest, CreateSupabaseApplicationResponse> createSupabaseApplicationAsyncInvoker(
        CreateSupabaseApplicationRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.createSupabaseApplication, hcClient);
    }

    /**
     * 删除Supabase应用
     *
     * 删除Supabase应用。仅删除应用本身，保留底层PG实例及关联关系。
     * 注：HTTP无请求体，delete_instance字段不对外暴露，恒为仅删应用。
     * PG级联删除为反向触发（PG删→自动删关联Supabase）。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteSupabaseApplicationRequest 请求对象
     * @return CompletableFuture<DeleteSupabaseApplicationResponse>
     */
    public CompletableFuture<DeleteSupabaseApplicationResponse> deleteSupabaseApplicationAsync(
        DeleteSupabaseApplicationRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.deleteSupabaseApplication);
    }

    /**
     * 删除Supabase应用
     *
     * 删除Supabase应用。仅删除应用本身，保留底层PG实例及关联关系。
     * 注：HTTP无请求体，delete_instance字段不对外暴露，恒为仅删应用。
     * PG级联删除为反向触发（PG删→自动删关联Supabase）。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteSupabaseApplicationRequest 请求对象
     * @return AsyncInvoker<DeleteSupabaseApplicationRequest, DeleteSupabaseApplicationResponse>
     */
    public AsyncInvoker<DeleteSupabaseApplicationRequest, DeleteSupabaseApplicationResponse> deleteSupabaseApplicationAsyncInvoker(
        DeleteSupabaseApplicationRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.deleteSupabaseApplication, hcClient);
    }

    /**
     * 查询AI应用列表
     *
     * 查询AI应用列表，含应用状态和关联PG实例信息。删除应用前通常先调此接口定位目标。支持按type过滤Supabase应用。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListAiApplicationsRequest 请求对象
     * @return CompletableFuture<ListAiApplicationsResponse>
     */
    public CompletableFuture<ListAiApplicationsResponse> listAiApplicationsAsync(ListAiApplicationsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listAiApplications);
    }

    /**
     * 查询AI应用列表
     *
     * 查询AI应用列表，含应用状态和关联PG实例信息。删除应用前通常先调此接口定位目标。支持按type过滤Supabase应用。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListAiApplicationsRequest 请求对象
     * @return AsyncInvoker<ListAiApplicationsRequest, ListAiApplicationsResponse>
     */
    public AsyncInvoker<ListAiApplicationsRequest, ListAiApplicationsResponse> listAiApplicationsAsyncInvoker(
        ListAiApplicationsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listAiApplications, hcClient);
    }

    /**
     * 查询Supabase应用ApiKey列表
     *
     * 分页查询ApiKey元数据。列表不含明文。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSupabaseApplicationApiKeysRequest 请求对象
     * @return CompletableFuture<ListSupabaseApplicationApiKeysResponse>
     */
    public CompletableFuture<ListSupabaseApplicationApiKeysResponse> listSupabaseApplicationApiKeysAsync(
        ListSupabaseApplicationApiKeysRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listSupabaseApplicationApiKeys);
    }

    /**
     * 查询Supabase应用ApiKey列表
     *
     * 分页查询ApiKey元数据。列表不含明文。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSupabaseApplicationApiKeysRequest 请求对象
     * @return AsyncInvoker<ListSupabaseApplicationApiKeysRequest, ListSupabaseApplicationApiKeysResponse>
     */
    public AsyncInvoker<ListSupabaseApplicationApiKeysRequest, ListSupabaseApplicationApiKeysResponse> listSupabaseApplicationApiKeysAsyncInvoker(
        ListSupabaseApplicationApiKeysRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listSupabaseApplicationApiKeys, hcClient);
    }

    /**
     * 查询Supabase应用规格列表
     *
     * 查询可用规格，含每个AZ的可售状态和支持版本。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSupabaseApplicationFlavorsRequest 请求对象
     * @return CompletableFuture<ListSupabaseApplicationFlavorsResponse>
     */
    public CompletableFuture<ListSupabaseApplicationFlavorsResponse> listSupabaseApplicationFlavorsAsync(
        ListSupabaseApplicationFlavorsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.listSupabaseApplicationFlavors);
    }

    /**
     * 查询Supabase应用规格列表
     *
     * 查询可用规格，含每个AZ的可售状态和支持版本。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSupabaseApplicationFlavorsRequest 请求对象
     * @return AsyncInvoker<ListSupabaseApplicationFlavorsRequest, ListSupabaseApplicationFlavorsResponse>
     */
    public AsyncInvoker<ListSupabaseApplicationFlavorsRequest, ListSupabaseApplicationFlavorsResponse> listSupabaseApplicationFlavorsAsyncInvoker(
        ListSupabaseApplicationFlavorsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.listSupabaseApplicationFlavors, hcClient);
    }

    /**
     * 修改Supabase应用Auth配置
     *
     * 部分更新：仅更新传入的非空字段，省略字段保留原值（@JsonInclude NON_EMPTY）。
     * enable_github&#x3D;false时清空github子字段；enable_email_sign_up&#x3D;false时清空smtp_config子字段。
     * 秘密字段（smtp_pwd、oauth_client_secret）需通过受控方式输入，show不返回故不会回显覆盖。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ModifySupabaseApplicationAuthConfigRequest 请求对象
     * @return CompletableFuture<ModifySupabaseApplicationAuthConfigResponse>
     */
    public CompletableFuture<ModifySupabaseApplicationAuthConfigResponse> modifySupabaseApplicationAuthConfigAsync(
        ModifySupabaseApplicationAuthConfigRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.modifySupabaseApplicationAuthConfig);
    }

    /**
     * 修改Supabase应用Auth配置
     *
     * 部分更新：仅更新传入的非空字段，省略字段保留原值（@JsonInclude NON_EMPTY）。
     * enable_github&#x3D;false时清空github子字段；enable_email_sign_up&#x3D;false时清空smtp_config子字段。
     * 秘密字段（smtp_pwd、oauth_client_secret）需通过受控方式输入，show不返回故不会回显覆盖。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ModifySupabaseApplicationAuthConfigRequest 请求对象
     * @return AsyncInvoker<ModifySupabaseApplicationAuthConfigRequest, ModifySupabaseApplicationAuthConfigResponse>
     */
    public AsyncInvoker<ModifySupabaseApplicationAuthConfigRequest, ModifySupabaseApplicationAuthConfigResponse> modifySupabaseApplicationAuthConfigAsyncInvoker(
        ModifySupabaseApplicationAuthConfigRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.modifySupabaseApplicationAuthConfig, hcClient);
    }

    /**
     * 修改Supabase应用密码
     *
     * 可单独修改应用密码或实例密码，但不能同时为空。不修改底层PG其他账号。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ModifySupabaseApplicationPasswordRequest 请求对象
     * @return CompletableFuture<ModifySupabaseApplicationPasswordResponse>
     */
    public CompletableFuture<ModifySupabaseApplicationPasswordResponse> modifySupabaseApplicationPasswordAsync(
        ModifySupabaseApplicationPasswordRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.modifySupabaseApplicationPassword);
    }

    /**
     * 修改Supabase应用密码
     *
     * 可单独修改应用密码或实例密码，但不能同时为空。不修改底层PG其他账号。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ModifySupabaseApplicationPasswordRequest 请求对象
     * @return AsyncInvoker<ModifySupabaseApplicationPasswordRequest, ModifySupabaseApplicationPasswordResponse>
     */
    public AsyncInvoker<ModifySupabaseApplicationPasswordRequest, ModifySupabaseApplicationPasswordResponse> modifySupabaseApplicationPasswordAsyncInvoker(
        ModifySupabaseApplicationPasswordRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.modifySupabaseApplicationPassword, hcClient);
    }

    /**
     * 修改Supabase应用Storage配置
     *
     * enabled&#x3D;false时bucket_name/ak/sk必须全空；enabled&#x3D;true时全必填。
     * show不返回sk，故部分更新省略sk即保留。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ModifySupabaseApplicationStorageRequest 请求对象
     * @return CompletableFuture<ModifySupabaseApplicationStorageResponse>
     */
    public CompletableFuture<ModifySupabaseApplicationStorageResponse> modifySupabaseApplicationStorageAsync(
        ModifySupabaseApplicationStorageRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.modifySupabaseApplicationStorage);
    }

    /**
     * 修改Supabase应用Storage配置
     *
     * enabled&#x3D;false时bucket_name/ak/sk必须全空；enabled&#x3D;true时全必填。
     * show不返回sk，故部分更新省略sk即保留。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ModifySupabaseApplicationStorageRequest 请求对象
     * @return AsyncInvoker<ModifySupabaseApplicationStorageRequest, ModifySupabaseApplicationStorageResponse>
     */
    public AsyncInvoker<ModifySupabaseApplicationStorageRequest, ModifySupabaseApplicationStorageResponse> modifySupabaseApplicationStorageAsyncInvoker(
        ModifySupabaseApplicationStorageRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.modifySupabaseApplicationStorage, hcClient);
    }

    /**
     * 重置Supabase应用ApiKey
     *
     * 异步重置ApiKey。agent异步动作成功后，旧Key置deleted、新Key置normal，同事务原子切换。
     * 新Key不沿用旧Key ID。返回job_id，需轮询list_job_info。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ResetSupabaseApplicationApiKeyRequest 请求对象
     * @return CompletableFuture<ResetSupabaseApplicationApiKeyResponse>
     */
    public CompletableFuture<ResetSupabaseApplicationApiKeyResponse> resetSupabaseApplicationApiKeyAsync(
        ResetSupabaseApplicationApiKeyRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.resetSupabaseApplicationApiKey);
    }

    /**
     * 重置Supabase应用ApiKey
     *
     * 异步重置ApiKey。agent异步动作成功后，旧Key置deleted、新Key置normal，同事务原子切换。
     * 新Key不沿用旧Key ID。返回job_id，需轮询list_job_info。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ResetSupabaseApplicationApiKeyRequest 请求对象
     * @return AsyncInvoker<ResetSupabaseApplicationApiKeyRequest, ResetSupabaseApplicationApiKeyResponse>
     */
    public AsyncInvoker<ResetSupabaseApplicationApiKeyRequest, ResetSupabaseApplicationApiKeyResponse> resetSupabaseApplicationApiKeyAsyncInvoker(
        ResetSupabaseApplicationApiKeyRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.resetSupabaseApplicationApiKey, hcClient);
    }

    /**
     * 重启Supabase应用
     *
     * 异步重启Supabase应用。返回job_id，需轮询list_job_info。无requestBody。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RestartSupabaseApplicationRequest 请求对象
     * @return CompletableFuture<RestartSupabaseApplicationResponse>
     */
    public CompletableFuture<RestartSupabaseApplicationResponse> restartSupabaseApplicationAsync(
        RestartSupabaseApplicationRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.restartSupabaseApplication);
    }

    /**
     * 重启Supabase应用
     *
     * 异步重启Supabase应用。返回job_id，需轮询list_job_info。无requestBody。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RestartSupabaseApplicationRequest 请求对象
     * @return AsyncInvoker<RestartSupabaseApplicationRequest, RestartSupabaseApplicationResponse>
     */
    public AsyncInvoker<RestartSupabaseApplicationRequest, RestartSupabaseApplicationResponse> restartSupabaseApplicationAsyncInvoker(
        RestartSupabaseApplicationRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.restartSupabaseApplication, hcClient);
    }

    /**
     * 查询Supabase应用详情
     *
     * 查询Supabase应用详情，含运行状态、关联PG、SSL/EIP/Storage配置等。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowSupabaseApplicationRequest 请求对象
     * @return CompletableFuture<ShowSupabaseApplicationResponse>
     */
    public CompletableFuture<ShowSupabaseApplicationResponse> showSupabaseApplicationAsync(
        ShowSupabaseApplicationRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showSupabaseApplication);
    }

    /**
     * 查询Supabase应用详情
     *
     * 查询Supabase应用详情，含运行状态、关联PG、SSL/EIP/Storage配置等。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowSupabaseApplicationRequest 请求对象
     * @return AsyncInvoker<ShowSupabaseApplicationRequest, ShowSupabaseApplicationResponse>
     */
    public AsyncInvoker<ShowSupabaseApplicationRequest, ShowSupabaseApplicationResponse> showSupabaseApplicationAsyncInvoker(
        ShowSupabaseApplicationRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showSupabaseApplication, hcClient);
    }

    /**
     * 查询Supabase应用ApiKey明文值
     *
     * 受控查看指定ApiKey的明文值。敏感操作，需明确授权。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowSupabaseApplicationApiKeyValueRequest 请求对象
     * @return CompletableFuture<ShowSupabaseApplicationApiKeyValueResponse>
     */
    public CompletableFuture<ShowSupabaseApplicationApiKeyValueResponse> showSupabaseApplicationApiKeyValueAsync(
        ShowSupabaseApplicationApiKeyValueRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showSupabaseApplicationApiKeyValue);
    }

    /**
     * 查询Supabase应用ApiKey明文值
     *
     * 受控查看指定ApiKey的明文值。敏感操作，需明确授权。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowSupabaseApplicationApiKeyValueRequest 请求对象
     * @return AsyncInvoker<ShowSupabaseApplicationApiKeyValueRequest, ShowSupabaseApplicationApiKeyValueResponse>
     */
    public AsyncInvoker<ShowSupabaseApplicationApiKeyValueRequest, ShowSupabaseApplicationApiKeyValueResponse> showSupabaseApplicationApiKeyValueAsyncInvoker(
        ShowSupabaseApplicationApiKeyValueRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showSupabaseApplicationApiKeyValue, hcClient);
    }

    /**
     * 查询Supabase应用Auth配置
     *
     * 查询Auth配置。敏感秘密（smtp_pwd、oauth_client_secret）在响应中省略，非脱敏占位。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowSupabaseApplicationAuthConfigRequest 请求对象
     * @return CompletableFuture<ShowSupabaseApplicationAuthConfigResponse>
     */
    public CompletableFuture<ShowSupabaseApplicationAuthConfigResponse> showSupabaseApplicationAuthConfigAsync(
        ShowSupabaseApplicationAuthConfigRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.showSupabaseApplicationAuthConfig);
    }

    /**
     * 查询Supabase应用Auth配置
     *
     * 查询Auth配置。敏感秘密（smtp_pwd、oauth_client_secret）在响应中省略，非脱敏占位。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowSupabaseApplicationAuthConfigRequest 请求对象
     * @return AsyncInvoker<ShowSupabaseApplicationAuthConfigRequest, ShowSupabaseApplicationAuthConfigResponse>
     */
    public AsyncInvoker<ShowSupabaseApplicationAuthConfigRequest, ShowSupabaseApplicationAuthConfigResponse> showSupabaseApplicationAuthConfigAsyncInvoker(
        ShowSupabaseApplicationAuthConfigRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.showSupabaseApplicationAuthConfig, hcClient);
    }

    /**
     * 启动Supabase应用
     *
     * 异步启动Supabase应用。返回job_id，需轮询list_job_info。无requestBody。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request StartSupabaseApplicationRequest 请求对象
     * @return CompletableFuture<StartSupabaseApplicationResponse>
     */
    public CompletableFuture<StartSupabaseApplicationResponse> startSupabaseApplicationAsync(
        StartSupabaseApplicationRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.startSupabaseApplication);
    }

    /**
     * 启动Supabase应用
     *
     * 异步启动Supabase应用。返回job_id，需轮询list_job_info。无requestBody。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request StartSupabaseApplicationRequest 请求对象
     * @return AsyncInvoker<StartSupabaseApplicationRequest, StartSupabaseApplicationResponse>
     */
    public AsyncInvoker<StartSupabaseApplicationRequest, StartSupabaseApplicationResponse> startSupabaseApplicationAsyncInvoker(
        StartSupabaseApplicationRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.startSupabaseApplication, hcClient);
    }

    /**
     * 停止Supabase应用
     *
     * 异步停止Supabase应用。返回job_id，需轮询list_job_info。无requestBody。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request StopSupabaseApplicationRequest 请求对象
     * @return CompletableFuture<StopSupabaseApplicationResponse>
     */
    public CompletableFuture<StopSupabaseApplicationResponse> stopSupabaseApplicationAsync(
        StopSupabaseApplicationRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.stopSupabaseApplication);
    }

    /**
     * 停止Supabase应用
     *
     * 异步停止Supabase应用。返回job_id，需轮询list_job_info。无requestBody。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request StopSupabaseApplicationRequest 请求对象
     * @return AsyncInvoker<StopSupabaseApplicationRequest, StopSupabaseApplicationResponse>
     */
    public AsyncInvoker<StopSupabaseApplicationRequest, StopSupabaseApplicationResponse> stopSupabaseApplicationAsyncInvoker(
        StopSupabaseApplicationRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.stopSupabaseApplication, hcClient);
    }

    /**
     * 绑定或解绑Supabase应用EIP
     *
     * 异步绑定/解绑EIP。is_bind&#x3D;true时public_ip_id和public_ip_address必填。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SwitchSupabaseApplicationEipBindRequest 请求对象
     * @return CompletableFuture<SwitchSupabaseApplicationEipBindResponse>
     */
    public CompletableFuture<SwitchSupabaseApplicationEipBindResponse> switchSupabaseApplicationEipBindAsync(
        SwitchSupabaseApplicationEipBindRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.switchSupabaseApplicationEipBind);
    }

    /**
     * 绑定或解绑Supabase应用EIP
     *
     * 异步绑定/解绑EIP。is_bind&#x3D;true时public_ip_id和public_ip_address必填。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SwitchSupabaseApplicationEipBindRequest 请求对象
     * @return AsyncInvoker<SwitchSupabaseApplicationEipBindRequest, SwitchSupabaseApplicationEipBindResponse>
     */
    public AsyncInvoker<SwitchSupabaseApplicationEipBindRequest, SwitchSupabaseApplicationEipBindResponse> switchSupabaseApplicationEipBindAsyncInvoker(
        SwitchSupabaseApplicationEipBindRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.switchSupabaseApplicationEipBind, hcClient);
    }

    /**
     * 开启或关闭Supabase应用SSL
     *
     * 异步开关SSL。enable_ssl&#x3D;false时cert_id必须为空；enable_ssl&#x3D;true时cert_id必填。
     * SSL切换后需手动同步Auth相关URL协议（http&lt;-&gt;https），否则认证可能故障。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SwitchSupabaseApplicationSslRequest 请求对象
     * @return CompletableFuture<SwitchSupabaseApplicationSslResponse>
     */
    public CompletableFuture<SwitchSupabaseApplicationSslResponse> switchSupabaseApplicationSslAsync(
        SwitchSupabaseApplicationSslRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.switchSupabaseApplicationSsl);
    }

    /**
     * 开启或关闭Supabase应用SSL
     *
     * 异步开关SSL。enable_ssl&#x3D;false时cert_id必须为空；enable_ssl&#x3D;true时cert_id必填。
     * SSL切换后需手动同步Auth相关URL协议（http&lt;-&gt;https），否则认证可能故障。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SwitchSupabaseApplicationSslRequest 请求对象
     * @return AsyncInvoker<SwitchSupabaseApplicationSslRequest, SwitchSupabaseApplicationSslResponse>
     */
    public AsyncInvoker<SwitchSupabaseApplicationSslRequest, SwitchSupabaseApplicationSslResponse> switchSupabaseApplicationSslAsyncInvoker(
        SwitchSupabaseApplicationSslRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.switchSupabaseApplicationSsl, hcClient);
    }

    /**
     * 根据实例ID和管理网子网信息，返回可用的数据子网
     *
     * 根据实例ID和管理网子网信息，返回可用的数据子网。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request GetAvailableVpcsRequest 请求对象
     * @return CompletableFuture<GetAvailableVpcsResponse>
     */
    public CompletableFuture<GetAvailableVpcsResponse> getAvailableVpcsAsync(GetAvailableVpcsRequest request) {
        return hcClient.asyncInvokeHttp(request, RdsMeta.getAvailableVpcs);
    }

    /**
     * 根据实例ID和管理网子网信息，返回可用的数据子网
     *
     * 根据实例ID和管理网子网信息，返回可用的数据子网。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request GetAvailableVpcsRequest 请求对象
     * @return AsyncInvoker<GetAvailableVpcsRequest, GetAvailableVpcsResponse>
     */
    public AsyncInvoker<GetAvailableVpcsRequest, GetAvailableVpcsResponse> getAvailableVpcsAsyncInvoker(
        GetAvailableVpcsRequest request) {
        return new AsyncInvoker<>(request, RdsMeta.getAvailableVpcs, hcClient);
    }

}
