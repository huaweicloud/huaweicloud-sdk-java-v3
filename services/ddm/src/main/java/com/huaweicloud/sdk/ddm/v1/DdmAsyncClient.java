package com.huaweicloud.sdk.ddm.v1;

import com.huaweicloud.sdk.core.ClientBuilder;
import com.huaweicloud.sdk.core.HcClient;
import com.huaweicloud.sdk.core.invoker.AsyncInvoker;
import com.huaweicloud.sdk.ddm.v1.model.BatchDeleteNodesRequest;
import com.huaweicloud.sdk.ddm.v1.model.BatchDeleteNodesResponse;
import com.huaweicloud.sdk.ddm.v1.model.BatchModifyReadWriteStrategyRequest;
import com.huaweicloud.sdk.ddm.v1.model.BatchModifyReadWriteStrategyResponse;
import com.huaweicloud.sdk.ddm.v1.model.BindEipRequest;
import com.huaweicloud.sdk.ddm.v1.model.BindEipResponse;
import com.huaweicloud.sdk.ddm.v1.model.CancelMigrationRequest;
import com.huaweicloud.sdk.ddm.v1.model.CancelMigrationResponse;
import com.huaweicloud.sdk.ddm.v1.model.ChangeDatabaseVersionRequest;
import com.huaweicloud.sdk.ddm.v1.model.ChangeDatabaseVersionResponse;
import com.huaweicloud.sdk.ddm.v1.model.ChangeRelatedDnsRequest;
import com.huaweicloud.sdk.ddm.v1.model.ChangeRelatedDnsResponse;
import com.huaweicloud.sdk.ddm.v1.model.ChangeStrategyRequest;
import com.huaweicloud.sdk.ddm.v1.model.ChangeStrategyResponse;
import com.huaweicloud.sdk.ddm.v1.model.CheckDataNodeConnectionRequest;
import com.huaweicloud.sdk.ddm.v1.model.CheckDataNodeConnectionResponse;
import com.huaweicloud.sdk.ddm.v1.model.CheckMigrateLogicDbRequest;
import com.huaweicloud.sdk.ddm.v1.model.CheckMigrateLogicDbResponse;
import com.huaweicloud.sdk.ddm.v1.model.CheckPreliminaryResultsRequest;
import com.huaweicloud.sdk.ddm.v1.model.CheckPreliminaryResultsResponse;
import com.huaweicloud.sdk.ddm.v1.model.CleanMigrationRequest;
import com.huaweicloud.sdk.ddm.v1.model.CleanMigrationResponse;
import com.huaweicloud.sdk.ddm.v1.model.CompareParameterGroupsRequest;
import com.huaweicloud.sdk.ddm.v1.model.CompareParameterGroupsResponse;
import com.huaweicloud.sdk.ddm.v1.model.CopyConfigurationRequest;
import com.huaweicloud.sdk.ddm.v1.model.CopyConfigurationResponse;
import com.huaweicloud.sdk.ddm.v1.model.CreateDatabaseRequest;
import com.huaweicloud.sdk.ddm.v1.model.CreateDatabaseResponse;
import com.huaweicloud.sdk.ddm.v1.model.CreateDdmConfigurationsRequest;
import com.huaweicloud.sdk.ddm.v1.model.CreateDdmConfigurationsResponse;
import com.huaweicloud.sdk.ddm.v1.model.CreateDdmDatabaseRequest;
import com.huaweicloud.sdk.ddm.v1.model.CreateDdmDatabaseResponse;
import com.huaweicloud.sdk.ddm.v1.model.CreateDdmInstanceRequest;
import com.huaweicloud.sdk.ddm.v1.model.CreateDdmInstanceResponse;
import com.huaweicloud.sdk.ddm.v1.model.CreateDdmUserRequest;
import com.huaweicloud.sdk.ddm.v1.model.CreateDdmUserResponse;
import com.huaweicloud.sdk.ddm.v1.model.CreateGroupRequest;
import com.huaweicloud.sdk.ddm.v1.model.CreateGroupResponse;
import com.huaweicloud.sdk.ddm.v1.model.CreateInstanceRequest;
import com.huaweicloud.sdk.ddm.v1.model.CreateInstanceResponse;
import com.huaweicloud.sdk.ddm.v1.model.CreateUsersRequest;
import com.huaweicloud.sdk.ddm.v1.model.CreateUsersResponse;
import com.huaweicloud.sdk.ddm.v1.model.DeleteBackupRequest;
import com.huaweicloud.sdk.ddm.v1.model.DeleteBackupResponse;
import com.huaweicloud.sdk.ddm.v1.model.DeleteConfigurationRequest;
import com.huaweicloud.sdk.ddm.v1.model.DeleteConfigurationResponse;
import com.huaweicloud.sdk.ddm.v1.model.DeleteDatabaseRequest;
import com.huaweicloud.sdk.ddm.v1.model.DeleteDatabaseResponse;
import com.huaweicloud.sdk.ddm.v1.model.DeleteDdmDatabaseRequest;
import com.huaweicloud.sdk.ddm.v1.model.DeleteDdmDatabaseResponse;
import com.huaweicloud.sdk.ddm.v1.model.DeleteDdmInstanceRequest;
import com.huaweicloud.sdk.ddm.v1.model.DeleteDdmInstanceResponse;
import com.huaweicloud.sdk.ddm.v1.model.DeleteDdmUserRequest;
import com.huaweicloud.sdk.ddm.v1.model.DeleteDdmUserResponse;
import com.huaweicloud.sdk.ddm.v1.model.DeleteGroupRequest;
import com.huaweicloud.sdk.ddm.v1.model.DeleteGroupResponse;
import com.huaweicloud.sdk.ddm.v1.model.DeleteInstanceRequest;
import com.huaweicloud.sdk.ddm.v1.model.DeleteInstanceResponse;
import com.huaweicloud.sdk.ddm.v1.model.DeleteNodesRequest;
import com.huaweicloud.sdk.ddm.v1.model.DeleteNodesResponse;
import com.huaweicloud.sdk.ddm.v1.model.DeleteUserRequest;
import com.huaweicloud.sdk.ddm.v1.model.DeleteUserResponse;
import com.huaweicloud.sdk.ddm.v1.model.DownloadSchemaMetadataRequest;
import com.huaweicloud.sdk.ddm.v1.model.DownloadSchemaMetadataResponse;
import com.huaweicloud.sdk.ddm.v1.model.ExecuteKillLogicalProcessesRequest;
import com.huaweicloud.sdk.ddm.v1.model.ExecuteKillLogicalProcessesResponse;
import com.huaweicloud.sdk.ddm.v1.model.ExecuteKillPhysicalProcessesRequest;
import com.huaweicloud.sdk.ddm.v1.model.ExecuteKillPhysicalProcessesResponse;
import com.huaweicloud.sdk.ddm.v1.model.ExpandDdmInstanceNodesRequest;
import com.huaweicloud.sdk.ddm.v1.model.ExpandDdmInstanceNodesResponse;
import com.huaweicloud.sdk.ddm.v1.model.ExpandInstanceNodesRequest;
import com.huaweicloud.sdk.ddm.v1.model.ExpandInstanceNodesResponse;
import com.huaweicloud.sdk.ddm.v1.model.ListApiVersionRequest;
import com.huaweicloud.sdk.ddm.v1.model.ListApiVersionResponse;
import com.huaweicloud.sdk.ddm.v1.model.ListAvailableRdsForMigrateRequest;
import com.huaweicloud.sdk.ddm.v1.model.ListAvailableRdsForMigrateResponse;
import com.huaweicloud.sdk.ddm.v1.model.ListAvailableRdsListRequest;
import com.huaweicloud.sdk.ddm.v1.model.ListAvailableRdsListResponse;
import com.huaweicloud.sdk.ddm.v1.model.ListAvailableRdsRequest;
import com.huaweicloud.sdk.ddm.v1.model.ListAvailableRdsResponse;
import com.huaweicloud.sdk.ddm.v1.model.ListBackupsRequest;
import com.huaweicloud.sdk.ddm.v1.model.ListBackupsResponse;
import com.huaweicloud.sdk.ddm.v1.model.ListConfigurationApplyHistoriesRequest;
import com.huaweicloud.sdk.ddm.v1.model.ListConfigurationApplyHistoriesResponse;
import com.huaweicloud.sdk.ddm.v1.model.ListDatabaseAvailableVersionsRequest;
import com.huaweicloud.sdk.ddm.v1.model.ListDatabaseAvailableVersionsResponse;
import com.huaweicloud.sdk.ddm.v1.model.ListDatabasesRequest;
import com.huaweicloud.sdk.ddm.v1.model.ListDatabasesResponse;
import com.huaweicloud.sdk.ddm.v1.model.ListDdmConfigurationsRequest;
import com.huaweicloud.sdk.ddm.v1.model.ListDdmConfigurationsResponse;
import com.huaweicloud.sdk.ddm.v1.model.ListDdmEnginesRequest;
import com.huaweicloud.sdk.ddm.v1.model.ListDdmEnginesResponse;
import com.huaweicloud.sdk.ddm.v1.model.ListDdmFlavorsRequest;
import com.huaweicloud.sdk.ddm.v1.model.ListDdmFlavorsResponse;
import com.huaweicloud.sdk.ddm.v1.model.ListDdmUsersRequest;
import com.huaweicloud.sdk.ddm.v1.model.ListDdmUsersResponse;
import com.huaweicloud.sdk.ddm.v1.model.ListDdmsRequest;
import com.huaweicloud.sdk.ddm.v1.model.ListDdmsResponse;
import com.huaweicloud.sdk.ddm.v1.model.ListEnginesRequest;
import com.huaweicloud.sdk.ddm.v1.model.ListEnginesResponse;
import com.huaweicloud.sdk.ddm.v1.model.ListFlavorsRequest;
import com.huaweicloud.sdk.ddm.v1.model.ListFlavorsResponse;
import com.huaweicloud.sdk.ddm.v1.model.ListGroupRequest;
import com.huaweicloud.sdk.ddm.v1.model.ListGroupResponse;
import com.huaweicloud.sdk.ddm.v1.model.ListInstancesConfigurationsRequest;
import com.huaweicloud.sdk.ddm.v1.model.ListInstancesConfigurationsResponse;
import com.huaweicloud.sdk.ddm.v1.model.ListInstancesRequest;
import com.huaweicloud.sdk.ddm.v1.model.ListInstancesResponse;
import com.huaweicloud.sdk.ddm.v1.model.ListNodesRequest;
import com.huaweicloud.sdk.ddm.v1.model.ListNodesResponse;
import com.huaweicloud.sdk.ddm.v1.model.ListReadWriteRatioRequest;
import com.huaweicloud.sdk.ddm.v1.model.ListReadWriteRatioResponse;
import com.huaweicloud.sdk.ddm.v1.model.ListSlowLogAnalysisRequest;
import com.huaweicloud.sdk.ddm.v1.model.ListSlowLogAnalysisResponse;
import com.huaweicloud.sdk.ddm.v1.model.ListSlowLogRequest;
import com.huaweicloud.sdk.ddm.v1.model.ListSlowLogResponse;
import com.huaweicloud.sdk.ddm.v1.model.ListSlowLogsRequest;
import com.huaweicloud.sdk.ddm.v1.model.ListSlowLogsResponse;
import com.huaweicloud.sdk.ddm.v1.model.ListSqlBlackRequest;
import com.huaweicloud.sdk.ddm.v1.model.ListSqlBlackResponse;
import com.huaweicloud.sdk.ddm.v1.model.ListTasksRequest;
import com.huaweicloud.sdk.ddm.v1.model.ListTasksResponse;
import com.huaweicloud.sdk.ddm.v1.model.ListUsersRequest;
import com.huaweicloud.sdk.ddm.v1.model.ListUsersResponse;
import com.huaweicloud.sdk.ddm.v1.model.MigrateLogicDbRequest;
import com.huaweicloud.sdk.ddm.v1.model.MigrateLogicDbResponse;
import com.huaweicloud.sdk.ddm.v1.model.MigrateResultsRequest;
import com.huaweicloud.sdk.ddm.v1.model.MigrateResultsResponse;
import com.huaweicloud.sdk.ddm.v1.model.ModifyConfigurationRequest;
import com.huaweicloud.sdk.ddm.v1.model.ModifyConfigurationResponse;
import com.huaweicloud.sdk.ddm.v1.model.ModifyEipRequest;
import com.huaweicloud.sdk.ddm.v1.model.ModifyEipResponse;
import com.huaweicloud.sdk.ddm.v1.model.ModifySqlBlackListRequest;
import com.huaweicloud.sdk.ddm.v1.model.ModifySqlBlackListResponse;
import com.huaweicloud.sdk.ddm.v1.model.MoveTmlogFilesRequest;
import com.huaweicloud.sdk.ddm.v1.model.MoveTmlogFilesResponse;
import com.huaweicloud.sdk.ddm.v1.model.RebuildConfigRequest;
import com.huaweicloud.sdk.ddm.v1.model.RebuildConfigResponse;
import com.huaweicloud.sdk.ddm.v1.model.RebuildDdmConfigRequest;
import com.huaweicloud.sdk.ddm.v1.model.RebuildDdmConfigResponse;
import com.huaweicloud.sdk.ddm.v1.model.ResetAdministratorRequest;
import com.huaweicloud.sdk.ddm.v1.model.ResetAdministratorResponse;
import com.huaweicloud.sdk.ddm.v1.model.ResetDdmUserPasswordRequest;
import com.huaweicloud.sdk.ddm.v1.model.ResetDdmUserPasswordResponse;
import com.huaweicloud.sdk.ddm.v1.model.ResetParameterGroupRequest;
import com.huaweicloud.sdk.ddm.v1.model.ResetParameterGroupResponse;
import com.huaweicloud.sdk.ddm.v1.model.ResetUserPasswordRequest;
import com.huaweicloud.sdk.ddm.v1.model.ResetUserPasswordResponse;
import com.huaweicloud.sdk.ddm.v1.model.ResizeFlavorRequest;
import com.huaweicloud.sdk.ddm.v1.model.ResizeFlavorResponse;
import com.huaweicloud.sdk.ddm.v1.model.RestartDdmInstanceRequest;
import com.huaweicloud.sdk.ddm.v1.model.RestartDdmInstanceResponse;
import com.huaweicloud.sdk.ddm.v1.model.RestartInstanceRequest;
import com.huaweicloud.sdk.ddm.v1.model.RestartInstanceResponse;
import com.huaweicloud.sdk.ddm.v1.model.RestartNodeRequest;
import com.huaweicloud.sdk.ddm.v1.model.RestartNodeResponse;
import com.huaweicloud.sdk.ddm.v1.model.Restore2ExistRequest;
import com.huaweicloud.sdk.ddm.v1.model.Restore2ExistResponse;
import com.huaweicloud.sdk.ddm.v1.model.RestoreMetadataRequest;
import com.huaweicloud.sdk.ddm.v1.model.RestoreMetadataResponse;
import com.huaweicloud.sdk.ddm.v1.model.RetryMigrationRequest;
import com.huaweicloud.sdk.ddm.v1.model.RetryMigrationResponse;
import com.huaweicloud.sdk.ddm.v1.model.RollBackDatabaseVersionRequest;
import com.huaweicloud.sdk.ddm.v1.model.RollBackDatabaseVersionResponse;
import com.huaweicloud.sdk.ddm.v1.model.RollbackMigrationRequest;
import com.huaweicloud.sdk.ddm.v1.model.RollbackMigrationResponse;
import com.huaweicloud.sdk.ddm.v1.model.SetReadOnlyStatusRequest;
import com.huaweicloud.sdk.ddm.v1.model.SetReadOnlyStatusResponse;
import com.huaweicloud.sdk.ddm.v1.model.ShowAvalibleDdmsRequest;
import com.huaweicloud.sdk.ddm.v1.model.ShowAvalibleDdmsResponse;
import com.huaweicloud.sdk.ddm.v1.model.ShowAvalibleRdsRequest;
import com.huaweicloud.sdk.ddm.v1.model.ShowAvalibleRdsResponse;
import com.huaweicloud.sdk.ddm.v1.model.ShowAvalibleTimeRequest;
import com.huaweicloud.sdk.ddm.v1.model.ShowAvalibleTimeResponse;
import com.huaweicloud.sdk.ddm.v1.model.ShowBackupRequest;
import com.huaweicloud.sdk.ddm.v1.model.ShowBackupResponse;
import com.huaweicloud.sdk.ddm.v1.model.ShowConfigurationRequest;
import com.huaweicloud.sdk.ddm.v1.model.ShowConfigurationResponse;
import com.huaweicloud.sdk.ddm.v1.model.ShowDatabaseRequest;
import com.huaweicloud.sdk.ddm.v1.model.ShowDatabaseResponse;
import com.huaweicloud.sdk.ddm.v1.model.ShowDdmDetailRequest;
import com.huaweicloud.sdk.ddm.v1.model.ShowDdmDetailResponse;
import com.huaweicloud.sdk.ddm.v1.model.ShowDdmJobResultRequest;
import com.huaweicloud.sdk.ddm.v1.model.ShowDdmJobResultResponse;
import com.huaweicloud.sdk.ddm.v1.model.ShowDdmNodeDetailRequest;
import com.huaweicloud.sdk.ddm.v1.model.ShowDdmNodeDetailResponse;
import com.huaweicloud.sdk.ddm.v1.model.ShowInstanceDatabaseRequest;
import com.huaweicloud.sdk.ddm.v1.model.ShowInstanceDatabaseResponse;
import com.huaweicloud.sdk.ddm.v1.model.ShowInstanceParamRequest;
import com.huaweicloud.sdk.ddm.v1.model.ShowInstanceParamResponse;
import com.huaweicloud.sdk.ddm.v1.model.ShowInstanceRequest;
import com.huaweicloud.sdk.ddm.v1.model.ShowInstanceResponse;
import com.huaweicloud.sdk.ddm.v1.model.ShowIpGroupRequest;
import com.huaweicloud.sdk.ddm.v1.model.ShowIpGroupResponse;
import com.huaweicloud.sdk.ddm.v1.model.ShowLogicalProcessesRequest;
import com.huaweicloud.sdk.ddm.v1.model.ShowLogicalProcessesResponse;
import com.huaweicloud.sdk.ddm.v1.model.ShowMigrationLogRequest;
import com.huaweicloud.sdk.ddm.v1.model.ShowMigrationLogResponse;
import com.huaweicloud.sdk.ddm.v1.model.ShowNodeRequest;
import com.huaweicloud.sdk.ddm.v1.model.ShowNodeResponse;
import com.huaweicloud.sdk.ddm.v1.model.ShowPhysicalProcessesRequest;
import com.huaweicloud.sdk.ddm.v1.model.ShowPhysicalProcessesResponse;
import com.huaweicloud.sdk.ddm.v1.model.ShowProcessesAuditLogRequest;
import com.huaweicloud.sdk.ddm.v1.model.ShowProcessesAuditLogResponse;
import com.huaweicloud.sdk.ddm.v1.model.ShowPublicIpRequest;
import com.huaweicloud.sdk.ddm.v1.model.ShowPublicIpResponse;
import com.huaweicloud.sdk.ddm.v1.model.ShowRelatedDnsRequest;
import com.huaweicloud.sdk.ddm.v1.model.ShowRelatedDnsResponse;
import com.huaweicloud.sdk.ddm.v1.model.ShowRiskInfoRequest;
import com.huaweicloud.sdk.ddm.v1.model.ShowRiskInfoResponse;
import com.huaweicloud.sdk.ddm.v1.model.ShowTmlogInfosRequest;
import com.huaweicloud.sdk.ddm.v1.model.ShowTmlogInfosResponse;
import com.huaweicloud.sdk.ddm.v1.model.ShrinkInstanceNodesRequest;
import com.huaweicloud.sdk.ddm.v1.model.ShrinkInstanceNodesResponse;
import com.huaweicloud.sdk.ddm.v1.model.SwitchIpGroupRequest;
import com.huaweicloud.sdk.ddm.v1.model.SwitchIpGroupResponse;
import com.huaweicloud.sdk.ddm.v1.model.SwitchRouteRequest;
import com.huaweicloud.sdk.ddm.v1.model.SwitchRouteResponse;
import com.huaweicloud.sdk.ddm.v1.model.SwitchSslRequest;
import com.huaweicloud.sdk.ddm.v1.model.SwitchSslResponse;
import com.huaweicloud.sdk.ddm.v1.model.SyncDnInformationRequest;
import com.huaweicloud.sdk.ddm.v1.model.SyncDnInformationResponse;
import com.huaweicloud.sdk.ddm.v1.model.UnbindEipRequest;
import com.huaweicloud.sdk.ddm.v1.model.UnbindEipResponse;
import com.huaweicloud.sdk.ddm.v1.model.UnbindLogicDbRequest;
import com.huaweicloud.sdk.ddm.v1.model.UnbindLogicDbResponse;
import com.huaweicloud.sdk.ddm.v1.model.UpdateDatabaseInfoRequest;
import com.huaweicloud.sdk.ddm.v1.model.UpdateDatabaseInfoResponse;
import com.huaweicloud.sdk.ddm.v1.model.UpdateDdmInstanceNameRequest;
import com.huaweicloud.sdk.ddm.v1.model.UpdateDdmInstanceNameResponse;
import com.huaweicloud.sdk.ddm.v1.model.UpdateDdmInstanceSecurityGroupRequest;
import com.huaweicloud.sdk.ddm.v1.model.UpdateDdmInstanceSecurityGroupResponse;
import com.huaweicloud.sdk.ddm.v1.model.UpdateDdmUserRequest;
import com.huaweicloud.sdk.ddm.v1.model.UpdateDdmUserResponse;
import com.huaweicloud.sdk.ddm.v1.model.UpdateInstanceNameRequest;
import com.huaweicloud.sdk.ddm.v1.model.UpdateInstanceNameResponse;
import com.huaweicloud.sdk.ddm.v1.model.UpdateInstanceParamRequest;
import com.huaweicloud.sdk.ddm.v1.model.UpdateInstanceParamResponse;
import com.huaweicloud.sdk.ddm.v1.model.UpdateInstancePortRequest;
import com.huaweicloud.sdk.ddm.v1.model.UpdateInstancePortResponse;
import com.huaweicloud.sdk.ddm.v1.model.UpdateInstanceSecurityGroupRequest;
import com.huaweicloud.sdk.ddm.v1.model.UpdateInstanceSecurityGroupResponse;
import com.huaweicloud.sdk.ddm.v1.model.UpdateReadAndWriteStrategyRequest;
import com.huaweicloud.sdk.ddm.v1.model.UpdateReadAndWriteStrategyResponse;
import com.huaweicloud.sdk.ddm.v1.model.UpdateUserRequest;
import com.huaweicloud.sdk.ddm.v1.model.UpdateUserResponse;
import com.huaweicloud.sdk.ddm.v1.model.UploadSchemaMetadataRequest;
import com.huaweicloud.sdk.ddm.v1.model.UploadSchemaMetadataResponse;
import com.huaweicloud.sdk.ddm.v1.model.ValidateWeakPasswordRequest;
import com.huaweicloud.sdk.ddm.v1.model.ValidateWeakPasswordResponse;

import java.util.concurrent.CompletableFuture;

public class DdmAsyncClient {

    protected HcClient hcClient;

    public DdmAsyncClient(HcClient hcClient) {
        this.hcClient = hcClient;
    }

    public static ClientBuilder<DdmAsyncClient> newBuilder() {
        ClientBuilder<DdmAsyncClient> clientBuilder = new ClientBuilder<>(DdmAsyncClient::new);
        return clientBuilder;
    }

    /**
     * 变更内核版本
     *
     * 变更内核版本
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ChangeDatabaseVersionRequest 请求对象
     * @return CompletableFuture<ChangeDatabaseVersionResponse>
     */
    public CompletableFuture<ChangeDatabaseVersionResponse> changeDatabaseVersionAsync(
        ChangeDatabaseVersionRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.changeDatabaseVersion);
    }

    /**
     * 变更内核版本
     *
     * 变更内核版本
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ChangeDatabaseVersionRequest 请求对象
     * @return AsyncInvoker<ChangeDatabaseVersionRequest, ChangeDatabaseVersionResponse>
     */
    public AsyncInvoker<ChangeDatabaseVersionRequest, ChangeDatabaseVersionResponse> changeDatabaseVersionAsyncInvoker(
        ChangeDatabaseVersionRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.changeDatabaseVersion, hcClient);
    }

    /**
     * 创建参数组
     *
     * 创建参数组
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateDdmConfigurationsRequest 请求对象
     * @return CompletableFuture<CreateDdmConfigurationsResponse>
     */
    public CompletableFuture<CreateDdmConfigurationsResponse> createDdmConfigurationsAsync(
        CreateDdmConfigurationsRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.createDdmConfigurations);
    }

    /**
     * 创建参数组
     *
     * 创建参数组
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateDdmConfigurationsRequest 请求对象
     * @return AsyncInvoker<CreateDdmConfigurationsRequest, CreateDdmConfigurationsResponse>
     */
    public AsyncInvoker<CreateDdmConfigurationsRequest, CreateDdmConfigurationsResponse> createDdmConfigurationsAsyncInvoker(
        CreateDdmConfigurationsRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.createDdmConfigurations, hcClient);
    }

    /**
     * 删除参数组
     *
     * 删除参数组
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteConfigurationRequest 请求对象
     * @return CompletableFuture<DeleteConfigurationResponse>
     */
    public CompletableFuture<DeleteConfigurationResponse> deleteConfigurationAsync(DeleteConfigurationRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.deleteConfiguration);
    }

    /**
     * 删除参数组
     *
     * 删除参数组
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteConfigurationRequest 请求对象
     * @return AsyncInvoker<DeleteConfigurationRequest, DeleteConfigurationResponse>
     */
    public AsyncInvoker<DeleteConfigurationRequest, DeleteConfigurationResponse> deleteConfigurationAsyncInvoker(
        DeleteConfigurationRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.deleteConfiguration, hcClient);
    }

    /**
     * 查询可变更内核版本
     *
     * 查询可变更内核版本
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDatabaseAvailableVersionsRequest 请求对象
     * @return CompletableFuture<ListDatabaseAvailableVersionsResponse>
     */
    public CompletableFuture<ListDatabaseAvailableVersionsResponse> listDatabaseAvailableVersionsAsync(
        ListDatabaseAvailableVersionsRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.listDatabaseAvailableVersions);
    }

    /**
     * 查询可变更内核版本
     *
     * 查询可变更内核版本
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDatabaseAvailableVersionsRequest 请求对象
     * @return AsyncInvoker<ListDatabaseAvailableVersionsRequest, ListDatabaseAvailableVersionsResponse>
     */
    public AsyncInvoker<ListDatabaseAvailableVersionsRequest, ListDatabaseAvailableVersionsResponse> listDatabaseAvailableVersionsAsyncInvoker(
        ListDatabaseAvailableVersionsRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.listDatabaseAvailableVersions, hcClient);
    }

    /**
     * 获取参数模板列表
     *
     * 获取参数模板列表，包括所有DDM的默认参数模板和用户创建的参数模板。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDdmConfigurationsRequest 请求对象
     * @return CompletableFuture<ListDdmConfigurationsResponse>
     */
    public CompletableFuture<ListDdmConfigurationsResponse> listDdmConfigurationsAsync(
        ListDdmConfigurationsRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.listDdmConfigurations);
    }

    /**
     * 获取参数模板列表
     *
     * 获取参数模板列表，包括所有DDM的默认参数模板和用户创建的参数模板。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDdmConfigurationsRequest 请求对象
     * @return AsyncInvoker<ListDdmConfigurationsRequest, ListDdmConfigurationsResponse>
     */
    public AsyncInvoker<ListDdmConfigurationsRequest, ListDdmConfigurationsResponse> listDdmConfigurationsAsyncInvoker(
        ListDdmConfigurationsRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.listDdmConfigurations, hcClient);
    }

    /**
     * 修改实例参数
     *
     * 修改实例参数
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ModifyConfigurationRequest 请求对象
     * @return CompletableFuture<ModifyConfigurationResponse>
     */
    public CompletableFuture<ModifyConfigurationResponse> modifyConfigurationAsync(ModifyConfigurationRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.modifyConfiguration);
    }

    /**
     * 修改实例参数
     *
     * 修改实例参数
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ModifyConfigurationRequest 请求对象
     * @return AsyncInvoker<ModifyConfigurationRequest, ModifyConfigurationResponse>
     */
    public AsyncInvoker<ModifyConfigurationRequest, ModifyConfigurationResponse> modifyConfigurationAsyncInvoker(
        ModifyConfigurationRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.modifyConfiguration, hcClient);
    }

    /**
     * 回滚内核版本
     *
     * 回滚内核版本
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RollBackDatabaseVersionRequest 请求对象
     * @return CompletableFuture<RollBackDatabaseVersionResponse>
     */
    public CompletableFuture<RollBackDatabaseVersionResponse> rollBackDatabaseVersionAsync(
        RollBackDatabaseVersionRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.rollBackDatabaseVersion);
    }

    /**
     * 回滚内核版本
     *
     * 回滚内核版本
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RollBackDatabaseVersionRequest 请求对象
     * @return AsyncInvoker<RollBackDatabaseVersionRequest, RollBackDatabaseVersionResponse>
     */
    public AsyncInvoker<RollBackDatabaseVersionRequest, RollBackDatabaseVersionResponse> rollBackDatabaseVersionAsyncInvoker(
        RollBackDatabaseVersionRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.rollBackDatabaseVersion, hcClient);
    }

    /**
     * 获取指定参数模板的参数
     *
     * 获取指定参数模板的参数
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowConfigurationRequest 请求对象
     * @return CompletableFuture<ShowConfigurationResponse>
     */
    public CompletableFuture<ShowConfigurationResponse> showConfigurationAsync(ShowConfigurationRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.showConfiguration);
    }

    /**
     * 获取指定参数模板的参数
     *
     * 获取指定参数模板的参数
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowConfigurationRequest 请求对象
     * @return AsyncInvoker<ShowConfigurationRequest, ShowConfigurationResponse>
     */
    public AsyncInvoker<ShowConfigurationRequest, ShowConfigurationResponse> showConfigurationAsyncInvoker(
        ShowConfigurationRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.showConfiguration, hcClient);
    }

    /**
     * 内核版本风险提醒
     *
     * 内核版本风险提醒
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowRiskInfoRequest 请求对象
     * @return CompletableFuture<ShowRiskInfoResponse>
     */
    public CompletableFuture<ShowRiskInfoResponse> showRiskInfoAsync(ShowRiskInfoRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.showRiskInfo);
    }

    /**
     * 内核版本风险提醒
     *
     * 内核版本风险提醒
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowRiskInfoRequest 请求对象
     * @return AsyncInvoker<ShowRiskInfoRequest, ShowRiskInfoResponse>
     */
    public AsyncInvoker<ShowRiskInfoRequest, ShowRiskInfoResponse> showRiskInfoAsyncInvoker(
        ShowRiskInfoRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.showRiskInfo, hcClient);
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
        return hcClient.asyncInvokeHttp(request, DdmMeta.listApiVersion);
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
        return new AsyncInvoker<>(request, DdmMeta.listApiVersion, hcClient);
    }

    /**
     * 批量删除实例的节点
     *
     * 批量删除实例的节点
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchDeleteNodesRequest 请求对象
     * @return CompletableFuture<BatchDeleteNodesResponse>
     */
    public CompletableFuture<BatchDeleteNodesResponse> batchDeleteNodesAsync(BatchDeleteNodesRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.batchDeleteNodes);
    }

    /**
     * 批量删除实例的节点
     *
     * 批量删除实例的节点
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchDeleteNodesRequest 请求对象
     * @return AsyncInvoker<BatchDeleteNodesRequest, BatchDeleteNodesResponse>
     */
    public AsyncInvoker<BatchDeleteNodesRequest, BatchDeleteNodesResponse> batchDeleteNodesAsyncInvoker(
        BatchDeleteNodesRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.batchDeleteNodes, hcClient);
    }

    /**
     * 绑定弹性公网IP
     *
     * 绑定弹性公网IP
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BindEipRequest 请求对象
     * @return CompletableFuture<BindEipResponse>
     */
    public CompletableFuture<BindEipResponse> bindEipAsync(BindEipRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.bindEip);
    }

    /**
     * 绑定弹性公网IP
     *
     * 绑定弹性公网IP
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BindEipRequest 请求对象
     * @return AsyncInvoker<BindEipRequest, BindEipResponse>
     */
    public AsyncInvoker<BindEipRequest, BindEipResponse> bindEipAsyncInvoker(BindEipRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.bindEip, hcClient);
    }

    /**
     * 取消分片变更
     *
     * 取消分片变更
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CancelMigrationRequest 请求对象
     * @return CompletableFuture<CancelMigrationResponse>
     */
    public CompletableFuture<CancelMigrationResponse> cancelMigrationAsync(CancelMigrationRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.cancelMigration);
    }

    /**
     * 取消分片变更
     *
     * 取消分片变更
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CancelMigrationRequest 请求对象
     * @return AsyncInvoker<CancelMigrationRequest, CancelMigrationResponse>
     */
    public AsyncInvoker<CancelMigrationRequest, CancelMigrationResponse> cancelMigrationAsyncInvoker(
        CancelMigrationRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.cancelMigration, hcClient);
    }

    /**
     * 修改切换路由策略
     *
     * 修改切换路由策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ChangeStrategyRequest 请求对象
     * @return CompletableFuture<ChangeStrategyResponse>
     */
    public CompletableFuture<ChangeStrategyResponse> changeStrategyAsync(ChangeStrategyRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.changeStrategy);
    }

    /**
     * 修改切换路由策略
     *
     * 修改切换路由策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ChangeStrategyRequest 请求对象
     * @return AsyncInvoker<ChangeStrategyRequest, ChangeStrategyResponse>
     */
    public AsyncInvoker<ChangeStrategyRequest, ChangeStrategyResponse> changeStrategyAsyncInvoker(
        ChangeStrategyRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.changeStrategy, hcClient);
    }

    /**
     * 分片变更预校验
     *
     * 分片变更预校验
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CheckMigrateLogicDbRequest 请求对象
     * @return CompletableFuture<CheckMigrateLogicDbResponse>
     */
    public CompletableFuture<CheckMigrateLogicDbResponse> checkMigrateLogicDbAsync(CheckMigrateLogicDbRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.checkMigrateLogicDb);
    }

    /**
     * 分片变更预校验
     *
     * 分片变更预校验
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CheckMigrateLogicDbRequest 请求对象
     * @return AsyncInvoker<CheckMigrateLogicDbRequest, CheckMigrateLogicDbResponse>
     */
    public AsyncInvoker<CheckMigrateLogicDbRequest, CheckMigrateLogicDbResponse> checkMigrateLogicDbAsyncInvoker(
        CheckMigrateLogicDbRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.checkMigrateLogicDb, hcClient);
    }

    /**
     * 查询分片变更预校验异步结果
     *
     * 查询分片变更预校验异步结果
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CheckPreliminaryResultsRequest 请求对象
     * @return CompletableFuture<CheckPreliminaryResultsResponse>
     */
    public CompletableFuture<CheckPreliminaryResultsResponse> checkPreliminaryResultsAsync(
        CheckPreliminaryResultsRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.checkPreliminaryResults);
    }

    /**
     * 查询分片变更预校验异步结果
     *
     * 查询分片变更预校验异步结果
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CheckPreliminaryResultsRequest 请求对象
     * @return AsyncInvoker<CheckPreliminaryResultsRequest, CheckPreliminaryResultsResponse>
     */
    public AsyncInvoker<CheckPreliminaryResultsRequest, CheckPreliminaryResultsResponse> checkPreliminaryResultsAsyncInvoker(
        CheckPreliminaryResultsRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.checkPreliminaryResults, hcClient);
    }

    /**
     * 清理分片变更
     *
     * 清理分片变更
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CleanMigrationRequest 请求对象
     * @return CompletableFuture<CleanMigrationResponse>
     */
    public CompletableFuture<CleanMigrationResponse> cleanMigrationAsync(CleanMigrationRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.cleanMigration);
    }

    /**
     * 清理分片变更
     *
     * 清理分片变更
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CleanMigrationRequest 请求对象
     * @return AsyncInvoker<CleanMigrationRequest, CleanMigrationResponse>
     */
    public AsyncInvoker<CleanMigrationRequest, CleanMigrationResponse> cleanMigrationAsyncInvoker(
        CleanMigrationRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.cleanMigration, hcClient);
    }

    /**
     * 创建DDM逻辑库
     *
     * 创建DDM逻辑库。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateDatabaseRequest 请求对象
     * @return CompletableFuture<CreateDatabaseResponse>
     */
    public CompletableFuture<CreateDatabaseResponse> createDatabaseAsync(CreateDatabaseRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.createDatabase);
    }

    /**
     * 创建DDM逻辑库
     *
     * 创建DDM逻辑库。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateDatabaseRequest 请求对象
     * @return AsyncInvoker<CreateDatabaseRequest, CreateDatabaseResponse>
     */
    public AsyncInvoker<CreateDatabaseRequest, CreateDatabaseResponse> createDatabaseAsyncInvoker(
        CreateDatabaseRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.createDatabase, hcClient);
    }

    /**
     * 创建DDM逻辑库
     *
     * 创建DDM逻辑库。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateDdmDatabaseRequest 请求对象
     * @return CompletableFuture<CreateDdmDatabaseResponse>
     */
    public CompletableFuture<CreateDdmDatabaseResponse> createDdmDatabaseAsync(CreateDdmDatabaseRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.createDdmDatabase);
    }

    /**
     * 创建DDM逻辑库
     *
     * 创建DDM逻辑库。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateDdmDatabaseRequest 请求对象
     * @return AsyncInvoker<CreateDdmDatabaseRequest, CreateDdmDatabaseResponse>
     */
    public AsyncInvoker<CreateDdmDatabaseRequest, CreateDdmDatabaseResponse> createDdmDatabaseAsyncInvoker(
        CreateDdmDatabaseRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.createDdmDatabase, hcClient);
    }

    /**
     * 购买创建DDM实例
     *
     * 购买创建DDM实例
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateDdmInstanceRequest 请求对象
     * @return CompletableFuture<CreateDdmInstanceResponse>
     */
    public CompletableFuture<CreateDdmInstanceResponse> createDdmInstanceAsync(CreateDdmInstanceRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.createDdmInstance);
    }

    /**
     * 购买创建DDM实例
     *
     * 购买创建DDM实例
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateDdmInstanceRequest 请求对象
     * @return AsyncInvoker<CreateDdmInstanceRequest, CreateDdmInstanceResponse>
     */
    public AsyncInvoker<CreateDdmInstanceRequest, CreateDdmInstanceResponse> createDdmInstanceAsyncInvoker(
        CreateDdmInstanceRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.createDdmInstance, hcClient);
    }

    /**
     * 创建账号
     *
     * 账号用于连接和管理逻辑库。一个DDM账号可以关联多个逻辑库。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateDdmUserRequest 请求对象
     * @return CompletableFuture<CreateDdmUserResponse>
     */
    public CompletableFuture<CreateDdmUserResponse> createDdmUserAsync(CreateDdmUserRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.createDdmUser);
    }

    /**
     * 创建账号
     *
     * 账号用于连接和管理逻辑库。一个DDM账号可以关联多个逻辑库。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateDdmUserRequest 请求对象
     * @return AsyncInvoker<CreateDdmUserRequest, CreateDdmUserResponse>
     */
    public AsyncInvoker<CreateDdmUserRequest, CreateDdmUserResponse> createDdmUserAsyncInvoker(
        CreateDdmUserRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.createDdmUser, hcClient);
    }

    /**
     * 创建组
     *
     * 创建组
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateGroupRequest 请求对象
     * @return CompletableFuture<CreateGroupResponse>
     */
    public CompletableFuture<CreateGroupResponse> createGroupAsync(CreateGroupRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.createGroup);
    }

    /**
     * 创建组
     *
     * 创建组
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateGroupRequest 请求对象
     * @return AsyncInvoker<CreateGroupRequest, CreateGroupResponse>
     */
    public AsyncInvoker<CreateGroupRequest, CreateGroupResponse> createGroupAsyncInvoker(CreateGroupRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.createGroup, hcClient);
    }

    /**
     * 购买DDM实例
     *
     * 创建一个DDM实例。
     * 
     * DDM运行于虚拟私有云。申请DDM实例前，需保证有可用的虚拟私有云，并且已配置好子网与安全组。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateInstanceRequest 请求对象
     * @return CompletableFuture<CreateInstanceResponse>
     */
    public CompletableFuture<CreateInstanceResponse> createInstanceAsync(CreateInstanceRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.createInstance);
    }

    /**
     * 购买DDM实例
     *
     * 创建一个DDM实例。
     * 
     * DDM运行于虚拟私有云。申请DDM实例前，需保证有可用的虚拟私有云，并且已配置好子网与安全组。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateInstanceRequest 请求对象
     * @return AsyncInvoker<CreateInstanceRequest, CreateInstanceResponse>
     */
    public AsyncInvoker<CreateInstanceRequest, CreateInstanceResponse> createInstanceAsyncInvoker(
        CreateInstanceRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.createInstance, hcClient);
    }

    /**
     * 创建DDM帐号
     *
     * DDM帐号用于连接和管理逻辑库。一个DDM实例最多能创建100个DDM帐号，一个DDM帐号可以关联多个逻辑库。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateUsersRequest 请求对象
     * @return CompletableFuture<CreateUsersResponse>
     */
    public CompletableFuture<CreateUsersResponse> createUsersAsync(CreateUsersRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.createUsers);
    }

    /**
     * 创建DDM帐号
     *
     * DDM帐号用于连接和管理逻辑库。一个DDM实例最多能创建100个DDM帐号，一个DDM帐号可以关联多个逻辑库。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateUsersRequest 请求对象
     * @return AsyncInvoker<CreateUsersRequest, CreateUsersResponse>
     */
    public AsyncInvoker<CreateUsersRequest, CreateUsersResponse> createUsersAsyncInvoker(CreateUsersRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.createUsers, hcClient);
    }

    /**
     * 删除备份
     *
     * 删除备份
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteBackupRequest 请求对象
     * @return CompletableFuture<DeleteBackupResponse>
     */
    public CompletableFuture<DeleteBackupResponse> deleteBackupAsync(DeleteBackupRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.deleteBackup);
    }

    /**
     * 删除备份
     *
     * 删除备份
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteBackupRequest 请求对象
     * @return AsyncInvoker<DeleteBackupRequest, DeleteBackupResponse>
     */
    public AsyncInvoker<DeleteBackupRequest, DeleteBackupResponse> deleteBackupAsyncInvoker(
        DeleteBackupRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.deleteBackup, hcClient);
    }

    /**
     * 删除DDM逻辑库
     *
     * 删除指定的逻辑库，释放该逻辑库的所有资源。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteDatabaseRequest 请求对象
     * @return CompletableFuture<DeleteDatabaseResponse>
     */
    public CompletableFuture<DeleteDatabaseResponse> deleteDatabaseAsync(DeleteDatabaseRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.deleteDatabase);
    }

    /**
     * 删除DDM逻辑库
     *
     * 删除指定的逻辑库，释放该逻辑库的所有资源。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteDatabaseRequest 请求对象
     * @return AsyncInvoker<DeleteDatabaseRequest, DeleteDatabaseResponse>
     */
    public AsyncInvoker<DeleteDatabaseRequest, DeleteDatabaseResponse> deleteDatabaseAsyncInvoker(
        DeleteDatabaseRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.deleteDatabase, hcClient);
    }

    /**
     * 删除逻辑库
     *
     * 删除指定的逻辑库。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteDdmDatabaseRequest 请求对象
     * @return CompletableFuture<DeleteDdmDatabaseResponse>
     */
    public CompletableFuture<DeleteDdmDatabaseResponse> deleteDdmDatabaseAsync(DeleteDdmDatabaseRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.deleteDdmDatabase);
    }

    /**
     * 删除逻辑库
     *
     * 删除指定的逻辑库。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteDdmDatabaseRequest 请求对象
     * @return AsyncInvoker<DeleteDdmDatabaseRequest, DeleteDdmDatabaseResponse>
     */
    public AsyncInvoker<DeleteDdmDatabaseRequest, DeleteDdmDatabaseResponse> deleteDdmDatabaseAsyncInvoker(
        DeleteDdmDatabaseRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.deleteDdmDatabase, hcClient);
    }

    /**
     * 删除DDM实例
     *
     * 删除指定的DDM实例，释放该实例的所有资源。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteDdmInstanceRequest 请求对象
     * @return CompletableFuture<DeleteDdmInstanceResponse>
     */
    public CompletableFuture<DeleteDdmInstanceResponse> deleteDdmInstanceAsync(DeleteDdmInstanceRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.deleteDdmInstance);
    }

    /**
     * 删除DDM实例
     *
     * 删除指定的DDM实例，释放该实例的所有资源。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteDdmInstanceRequest 请求对象
     * @return AsyncInvoker<DeleteDdmInstanceRequest, DeleteDdmInstanceResponse>
     */
    public AsyncInvoker<DeleteDdmInstanceRequest, DeleteDdmInstanceResponse> deleteDdmInstanceAsyncInvoker(
        DeleteDdmInstanceRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.deleteDdmInstance, hcClient);
    }

    /**
     * 删除账号
     *
     * 删除账号。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteDdmUserRequest 请求对象
     * @return CompletableFuture<DeleteDdmUserResponse>
     */
    public CompletableFuture<DeleteDdmUserResponse> deleteDdmUserAsync(DeleteDdmUserRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.deleteDdmUser);
    }

    /**
     * 删除账号
     *
     * 删除账号。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteDdmUserRequest 请求对象
     * @return AsyncInvoker<DeleteDdmUserRequest, DeleteDdmUserResponse>
     */
    public AsyncInvoker<DeleteDdmUserRequest, DeleteDdmUserResponse> deleteDdmUserAsyncInvoker(
        DeleteDdmUserRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.deleteDdmUser, hcClient);
    }

    /**
     * 删除实例组
     *
     * 删除实例组
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteGroupRequest 请求对象
     * @return CompletableFuture<DeleteGroupResponse>
     */
    public CompletableFuture<DeleteGroupResponse> deleteGroupAsync(DeleteGroupRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.deleteGroup);
    }

    /**
     * 删除实例组
     *
     * 删除实例组
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteGroupRequest 请求对象
     * @return AsyncInvoker<DeleteGroupRequest, DeleteGroupResponse>
     */
    public AsyncInvoker<DeleteGroupRequest, DeleteGroupResponse> deleteGroupAsyncInvoker(DeleteGroupRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.deleteGroup, hcClient);
    }

    /**
     * 删除DDM实例
     *
     * 删除指定的DDM实例，释放该实例的所有资源。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteInstanceRequest 请求对象
     * @return CompletableFuture<DeleteInstanceResponse>
     */
    public CompletableFuture<DeleteInstanceResponse> deleteInstanceAsync(DeleteInstanceRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.deleteInstance);
    }

    /**
     * 删除DDM实例
     *
     * 删除指定的DDM实例，释放该实例的所有资源。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteInstanceRequest 请求对象
     * @return AsyncInvoker<DeleteInstanceRequest, DeleteInstanceResponse>
     */
    public AsyncInvoker<DeleteInstanceRequest, DeleteInstanceResponse> deleteInstanceAsyncInvoker(
        DeleteInstanceRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.deleteInstance, hcClient);
    }

    /**
     * 删除实例的节点
     *
     * 删除实例的节点。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteNodesRequest 请求对象
     * @return CompletableFuture<DeleteNodesResponse>
     */
    public CompletableFuture<DeleteNodesResponse> deleteNodesAsync(DeleteNodesRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.deleteNodes);
    }

    /**
     * 删除实例的节点
     *
     * 删除实例的节点。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteNodesRequest 请求对象
     * @return AsyncInvoker<DeleteNodesRequest, DeleteNodesResponse>
     */
    public AsyncInvoker<DeleteNodesRequest, DeleteNodesResponse> deleteNodesAsyncInvoker(DeleteNodesRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.deleteNodes, hcClient);
    }

    /**
     * 删除DDM帐号
     *
     * 删除指定的DDM实例帐号，如果帐号关联了逻辑库，则对应的关联关系也会删除。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteUserRequest 请求对象
     * @return CompletableFuture<DeleteUserResponse>
     */
    public CompletableFuture<DeleteUserResponse> deleteUserAsync(DeleteUserRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.deleteUser);
    }

    /**
     * 删除DDM帐号
     *
     * 删除指定的DDM实例帐号，如果帐号关联了逻辑库，则对应的关联关系也会删除。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteUserRequest 请求对象
     * @return AsyncInvoker<DeleteUserRequest, DeleteUserResponse>
     */
    public AsyncInvoker<DeleteUserRequest, DeleteUserResponse> deleteUserAsyncInvoker(DeleteUserRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.deleteUser, hcClient);
    }

    /**
     * 导出逻辑库元数据
     *
     * 导出所有逻辑库物理分片在数据节点上的分布关系
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DownloadSchemaMetadataRequest 请求对象
     * @return CompletableFuture<DownloadSchemaMetadataResponse>
     */
    public CompletableFuture<DownloadSchemaMetadataResponse> downloadSchemaMetadataAsync(
        DownloadSchemaMetadataRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.downloadSchemaMetadata);
    }

    /**
     * 导出逻辑库元数据
     *
     * 导出所有逻辑库物理分片在数据节点上的分布关系
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DownloadSchemaMetadataRequest 请求对象
     * @return AsyncInvoker<DownloadSchemaMetadataRequest, DownloadSchemaMetadataResponse>
     */
    public AsyncInvoker<DownloadSchemaMetadataRequest, DownloadSchemaMetadataResponse> downloadSchemaMetadataAsyncInvoker(
        DownloadSchemaMetadataRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.downloadSchemaMetadata, hcClient);
    }

    /**
     * kill逻辑会话
     *
     * kill逻辑会话
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ExecuteKillLogicalProcessesRequest 请求对象
     * @return CompletableFuture<ExecuteKillLogicalProcessesResponse>
     */
    public CompletableFuture<ExecuteKillLogicalProcessesResponse> executeKillLogicalProcessesAsync(
        ExecuteKillLogicalProcessesRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.executeKillLogicalProcesses);
    }

    /**
     * kill逻辑会话
     *
     * kill逻辑会话
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ExecuteKillLogicalProcessesRequest 请求对象
     * @return AsyncInvoker<ExecuteKillLogicalProcessesRequest, ExecuteKillLogicalProcessesResponse>
     */
    public AsyncInvoker<ExecuteKillLogicalProcessesRequest, ExecuteKillLogicalProcessesResponse> executeKillLogicalProcessesAsyncInvoker(
        ExecuteKillLogicalProcessesRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.executeKillLogicalProcesses, hcClient);
    }

    /**
     * kill物理会话
     *
     * kill物理会话
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ExecuteKillPhysicalProcessesRequest 请求对象
     * @return CompletableFuture<ExecuteKillPhysicalProcessesResponse>
     */
    public CompletableFuture<ExecuteKillPhysicalProcessesResponse> executeKillPhysicalProcessesAsync(
        ExecuteKillPhysicalProcessesRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.executeKillPhysicalProcesses);
    }

    /**
     * kill物理会话
     *
     * kill物理会话
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ExecuteKillPhysicalProcessesRequest 请求对象
     * @return AsyncInvoker<ExecuteKillPhysicalProcessesRequest, ExecuteKillPhysicalProcessesResponse>
     */
    public AsyncInvoker<ExecuteKillPhysicalProcessesRequest, ExecuteKillPhysicalProcessesResponse> executeKillPhysicalProcessesAsyncInvoker(
        ExecuteKillPhysicalProcessesRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.executeKillPhysicalProcesses, hcClient);
    }

    /**
     * DDM实例节点扩容
     *
     * 对指定的DDM实例的节点个数进行扩容，支持按需实例与包周期实例。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ExpandDdmInstanceNodesRequest 请求对象
     * @return CompletableFuture<ExpandDdmInstanceNodesResponse>
     */
    public CompletableFuture<ExpandDdmInstanceNodesResponse> expandDdmInstanceNodesAsync(
        ExpandDdmInstanceNodesRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.expandDdmInstanceNodes);
    }

    /**
     * DDM实例节点扩容
     *
     * 对指定的DDM实例的节点个数进行扩容，支持按需实例与包周期实例。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ExpandDdmInstanceNodesRequest 请求对象
     * @return AsyncInvoker<ExpandDdmInstanceNodesRequest, ExpandDdmInstanceNodesResponse>
     */
    public AsyncInvoker<ExpandDdmInstanceNodesRequest, ExpandDdmInstanceNodesResponse> expandDdmInstanceNodesAsyncInvoker(
        ExpandDdmInstanceNodesRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.expandDdmInstanceNodes, hcClient);
    }

    /**
     * DDM实例节点扩容
     *
     * 对指定的DDM实例的节点个数进行扩容，支持按需实例与包周期实例。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ExpandInstanceNodesRequest 请求对象
     * @return CompletableFuture<ExpandInstanceNodesResponse>
     */
    public CompletableFuture<ExpandInstanceNodesResponse> expandInstanceNodesAsync(ExpandInstanceNodesRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.expandInstanceNodes);
    }

    /**
     * DDM实例节点扩容
     *
     * 对指定的DDM实例的节点个数进行扩容，支持按需实例与包周期实例。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ExpandInstanceNodesRequest 请求对象
     * @return AsyncInvoker<ExpandInstanceNodesRequest, ExpandInstanceNodesResponse>
     */
    public AsyncInvoker<ExpandInstanceNodesRequest, ExpandInstanceNodesResponse> expandInstanceNodesAsyncInvoker(
        ExpandInstanceNodesRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.expandInstanceNodes, hcClient);
    }

    /**
     * 查询创建逻辑库可选取的数据节点实例列表
     *
     * 查询创建逻辑库可选取的数据节点实例列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListAvailableRdsRequest 请求对象
     * @return CompletableFuture<ListAvailableRdsResponse>
     */
    public CompletableFuture<ListAvailableRdsResponse> listAvailableRdsAsync(ListAvailableRdsRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.listAvailableRds);
    }

    /**
     * 查询创建逻辑库可选取的数据节点实例列表
     *
     * 查询创建逻辑库可选取的数据节点实例列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListAvailableRdsRequest 请求对象
     * @return AsyncInvoker<ListAvailableRdsRequest, ListAvailableRdsResponse>
     */
    public AsyncInvoker<ListAvailableRdsRequest, ListAvailableRdsResponse> listAvailableRdsAsyncInvoker(
        ListAvailableRdsRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.listAvailableRds, hcClient);
    }

    /**
     * 查询分片变更可选取的数据节点实例列表
     *
     * 查询分片变更可选取的数据节点实例列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListAvailableRdsForMigrateRequest 请求对象
     * @return CompletableFuture<ListAvailableRdsForMigrateResponse>
     */
    public CompletableFuture<ListAvailableRdsForMigrateResponse> listAvailableRdsForMigrateAsync(
        ListAvailableRdsForMigrateRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.listAvailableRdsForMigrate);
    }

    /**
     * 查询分片变更可选取的数据节点实例列表
     *
     * 查询分片变更可选取的数据节点实例列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListAvailableRdsForMigrateRequest 请求对象
     * @return AsyncInvoker<ListAvailableRdsForMigrateRequest, ListAvailableRdsForMigrateResponse>
     */
    public AsyncInvoker<ListAvailableRdsForMigrateRequest, ListAvailableRdsForMigrateResponse> listAvailableRdsForMigrateAsyncInvoker(
        ListAvailableRdsForMigrateRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.listAvailableRdsForMigrate, hcClient);
    }

    /**
     * 查询创建逻辑库可选取的数据库实例列表
     *
     * 查询创建逻辑库可选取的数据库实例列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListAvailableRdsListRequest 请求对象
     * @return CompletableFuture<ListAvailableRdsListResponse>
     */
    public CompletableFuture<ListAvailableRdsListResponse> listAvailableRdsListAsync(
        ListAvailableRdsListRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.listAvailableRdsList);
    }

    /**
     * 查询创建逻辑库可选取的数据库实例列表
     *
     * 查询创建逻辑库可选取的数据库实例列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListAvailableRdsListRequest 请求对象
     * @return AsyncInvoker<ListAvailableRdsListRequest, ListAvailableRdsListResponse>
     */
    public AsyncInvoker<ListAvailableRdsListRequest, ListAvailableRdsListResponse> listAvailableRdsListAsyncInvoker(
        ListAvailableRdsListRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.listAvailableRdsList, hcClient);
    }

    /**
     * 获取备份列表
     *
     * 获取备份列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListBackupsRequest 请求对象
     * @return CompletableFuture<ListBackupsResponse>
     */
    public CompletableFuture<ListBackupsResponse> listBackupsAsync(ListBackupsRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.listBackups);
    }

    /**
     * 获取备份列表
     *
     * 获取备份列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListBackupsRequest 请求对象
     * @return AsyncInvoker<ListBackupsRequest, ListBackupsResponse>
     */
    public AsyncInvoker<ListBackupsRequest, ListBackupsResponse> listBackupsAsyncInvoker(ListBackupsRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.listBackups, hcClient);
    }

    /**
     * 查询DDM逻辑库列表
     *
     * 查询DDM逻辑库列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDatabasesRequest 请求对象
     * @return CompletableFuture<ListDatabasesResponse>
     */
    public CompletableFuture<ListDatabasesResponse> listDatabasesAsync(ListDatabasesRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.listDatabases);
    }

    /**
     * 查询DDM逻辑库列表
     *
     * 查询DDM逻辑库列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDatabasesRequest 请求对象
     * @return AsyncInvoker<ListDatabasesRequest, ListDatabasesResponse>
     */
    public AsyncInvoker<ListDatabasesRequest, ListDatabasesResponse> listDatabasesAsyncInvoker(
        ListDatabasesRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.listDatabases, hcClient);
    }

    /**
     * 查询DDM引擎信息
     *
     * 查询DDM引擎信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDdmEnginesRequest 请求对象
     * @return CompletableFuture<ListDdmEnginesResponse>
     */
    public CompletableFuture<ListDdmEnginesResponse> listDdmEnginesAsync(ListDdmEnginesRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.listDdmEngines);
    }

    /**
     * 查询DDM引擎信息
     *
     * 查询DDM引擎信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDdmEnginesRequest 请求对象
     * @return AsyncInvoker<ListDdmEnginesRequest, ListDdmEnginesResponse>
     */
    public AsyncInvoker<ListDdmEnginesRequest, ListDdmEnginesResponse> listDdmEnginesAsyncInvoker(
        ListDdmEnginesRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.listDdmEngines, hcClient);
    }

    /**
     * 查询DDM可用区规格信息
     *
     * 查询DDM可用区规格信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDdmFlavorsRequest 请求对象
     * @return CompletableFuture<ListDdmFlavorsResponse>
     */
    public CompletableFuture<ListDdmFlavorsResponse> listDdmFlavorsAsync(ListDdmFlavorsRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.listDdmFlavors);
    }

    /**
     * 查询DDM可用区规格信息
     *
     * 查询DDM可用区规格信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDdmFlavorsRequest 请求对象
     * @return AsyncInvoker<ListDdmFlavorsRequest, ListDdmFlavorsResponse>
     */
    public AsyncInvoker<ListDdmFlavorsRequest, ListDdmFlavorsResponse> listDdmFlavorsAsyncInvoker(
        ListDdmFlavorsRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.listDdmFlavors, hcClient);
    }

    /**
     * 查询账号列表
     *
     * 查询账号列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDdmUsersRequest 请求对象
     * @return CompletableFuture<ListDdmUsersResponse>
     */
    public CompletableFuture<ListDdmUsersResponse> listDdmUsersAsync(ListDdmUsersRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.listDdmUsers);
    }

    /**
     * 查询账号列表
     *
     * 查询账号列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDdmUsersRequest 请求对象
     * @return AsyncInvoker<ListDdmUsersRequest, ListDdmUsersResponse>
     */
    public AsyncInvoker<ListDdmUsersRequest, ListDdmUsersResponse> listDdmUsersAsyncInvoker(
        ListDdmUsersRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.listDdmUsers, hcClient);
    }

    /**
     * 查询实例列表
     *
     * 查询实例列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDdmsRequest 请求对象
     * @return CompletableFuture<ListDdmsResponse>
     */
    public CompletableFuture<ListDdmsResponse> listDdmsAsync(ListDdmsRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.listDdms);
    }

    /**
     * 查询实例列表
     *
     * 查询实例列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDdmsRequest 请求对象
     * @return AsyncInvoker<ListDdmsRequest, ListDdmsResponse>
     */
    public AsyncInvoker<ListDdmsRequest, ListDdmsResponse> listDdmsAsyncInvoker(ListDdmsRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.listDdms, hcClient);
    }

    /**
     * 查询DDM引擎信息
     *
     * 查询DDM引擎信息详情。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListEnginesRequest 请求对象
     * @return CompletableFuture<ListEnginesResponse>
     */
    public CompletableFuture<ListEnginesResponse> listEnginesAsync(ListEnginesRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.listEngines);
    }

    /**
     * 查询DDM引擎信息
     *
     * 查询DDM引擎信息详情。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListEnginesRequest 请求对象
     * @return AsyncInvoker<ListEnginesRequest, ListEnginesResponse>
     */
    public AsyncInvoker<ListEnginesRequest, ListEnginesResponse> listEnginesAsyncInvoker(ListEnginesRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.listEngines, hcClient);
    }

    /**
     * 查询DDM可用区规格信息
     *
     * 查询DDM可用区规格信息详情。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListFlavorsRequest 请求对象
     * @return CompletableFuture<ListFlavorsResponse>
     */
    public CompletableFuture<ListFlavorsResponse> listFlavorsAsync(ListFlavorsRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.listFlavors);
    }

    /**
     * 查询DDM可用区规格信息
     *
     * 查询DDM可用区规格信息详情。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListFlavorsRequest 请求对象
     * @return AsyncInvoker<ListFlavorsRequest, ListFlavorsResponse>
     */
    public AsyncInvoker<ListFlavorsRequest, ListFlavorsResponse> listFlavorsAsyncInvoker(ListFlavorsRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.listFlavors, hcClient);
    }

    /**
     * 获取实例组信息列表
     *
     * 获取实例组信息列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListGroupRequest 请求对象
     * @return CompletableFuture<ListGroupResponse>
     */
    public CompletableFuture<ListGroupResponse> listGroupAsync(ListGroupRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.listGroup);
    }

    /**
     * 获取实例组信息列表
     *
     * 获取实例组信息列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListGroupRequest 请求对象
     * @return AsyncInvoker<ListGroupRequest, ListGroupResponse>
     */
    public AsyncInvoker<ListGroupRequest, ListGroupResponse> listGroupAsyncInvoker(ListGroupRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.listGroup, hcClient);
    }

    /**
     * 查询DDM实例列表
     *
     * 查询DDM实例列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListInstancesRequest 请求对象
     * @return CompletableFuture<ListInstancesResponse>
     */
    public CompletableFuture<ListInstancesResponse> listInstancesAsync(ListInstancesRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.listInstances);
    }

    /**
     * 查询DDM实例列表
     *
     * 查询DDM实例列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListInstancesRequest 请求对象
     * @return AsyncInvoker<ListInstancesRequest, ListInstancesResponse>
     */
    public AsyncInvoker<ListInstancesRequest, ListInstancesResponse> listInstancesAsyncInvoker(
        ListInstancesRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.listInstances, hcClient);
    }

    /**
     * 查询DDM实例节点列表
     *
     * 查询DDM实例节点列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListNodesRequest 请求对象
     * @return CompletableFuture<ListNodesResponse>
     */
    public CompletableFuture<ListNodesResponse> listNodesAsync(ListNodesRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.listNodes);
    }

    /**
     * 查询DDM实例节点列表
     *
     * 查询DDM实例节点列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListNodesRequest 请求对象
     * @return AsyncInvoker<ListNodesRequest, ListNodesResponse>
     */
    public AsyncInvoker<ListNodesRequest, ListNodesResponse> listNodesAsyncInvoker(ListNodesRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.listNodes, hcClient);
    }

    /**
     * 读写比例监控
     *
     * 查询指定时间段内在DDM实例的读写次数。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListReadWriteRatioRequest 请求对象
     * @return CompletableFuture<ListReadWriteRatioResponse>
     */
    public CompletableFuture<ListReadWriteRatioResponse> listReadWriteRatioAsync(ListReadWriteRatioRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.listReadWriteRatio);
    }

    /**
     * 读写比例监控
     *
     * 查询指定时间段内在DDM实例的读写次数。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListReadWriteRatioRequest 请求对象
     * @return AsyncInvoker<ListReadWriteRatioRequest, ListReadWriteRatioResponse>
     */
    public AsyncInvoker<ListReadWriteRatioRequest, ListReadWriteRatioResponse> listReadWriteRatioAsyncInvoker(
        ListReadWriteRatioRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.listReadWriteRatio, hcClient);
    }

    /**
     * 慢日志监控
     *
     * 查询指定时间段内在DDM实例上执行过的慢sql相关信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSlowLogRequest 请求对象
     * @return CompletableFuture<ListSlowLogResponse>
     */
    public CompletableFuture<ListSlowLogResponse> listSlowLogAsync(ListSlowLogRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.listSlowLog);
    }

    /**
     * 慢日志监控
     *
     * 查询指定时间段内在DDM实例上执行过的慢sql相关信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSlowLogRequest 请求对象
     * @return AsyncInvoker<ListSlowLogRequest, ListSlowLogResponse>
     */
    public AsyncInvoker<ListSlowLogRequest, ListSlowLogResponse> listSlowLogAsyncInvoker(ListSlowLogRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.listSlowLog, hcClient);
    }

    /**
     * 查询慢日志
     *
     * 查询慢日志V3
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSlowLogAnalysisRequest 请求对象
     * @return CompletableFuture<ListSlowLogAnalysisResponse>
     */
    public CompletableFuture<ListSlowLogAnalysisResponse> listSlowLogAnalysisAsync(ListSlowLogAnalysisRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.listSlowLogAnalysis);
    }

    /**
     * 查询慢日志
     *
     * 查询慢日志V3
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSlowLogAnalysisRequest 请求对象
     * @return AsyncInvoker<ListSlowLogAnalysisRequest, ListSlowLogAnalysisResponse>
     */
    public AsyncInvoker<ListSlowLogAnalysisRequest, ListSlowLogAnalysisResponse> listSlowLogAnalysisAsyncInvoker(
        ListSlowLogAnalysisRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.listSlowLogAnalysis, hcClient);
    }

    /**
     * 慢日志监控
     *
     * 查询指定时间段内在DDM实例上执行过的慢sql相关信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSlowLogsRequest 请求对象
     * @return CompletableFuture<ListSlowLogsResponse>
     */
    public CompletableFuture<ListSlowLogsResponse> listSlowLogsAsync(ListSlowLogsRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.listSlowLogs);
    }

    /**
     * 慢日志监控
     *
     * 查询指定时间段内在DDM实例上执行过的慢sql相关信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSlowLogsRequest 请求对象
     * @return AsyncInvoker<ListSlowLogsRequest, ListSlowLogsResponse>
     */
    public AsyncInvoker<ListSlowLogsRequest, ListSlowLogsResponse> listSlowLogsAsyncInvoker(
        ListSlowLogsRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.listSlowLogs, hcClient);
    }

    /**
     * 查询任务列表
     *
     * 查询任务列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListTasksRequest 请求对象
     * @return CompletableFuture<ListTasksResponse>
     */
    public CompletableFuture<ListTasksResponse> listTasksAsync(ListTasksRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.listTasks);
    }

    /**
     * 查询任务列表
     *
     * 查询任务列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListTasksRequest 请求对象
     * @return AsyncInvoker<ListTasksRequest, ListTasksResponse>
     */
    public AsyncInvoker<ListTasksRequest, ListTasksResponse> listTasksAsyncInvoker(ListTasksRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.listTasks, hcClient);
    }

    /**
     * 查询DDM帐号列表
     *
     * 查询DDM帐号列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListUsersRequest 请求对象
     * @return CompletableFuture<ListUsersResponse>
     */
    public CompletableFuture<ListUsersResponse> listUsersAsync(ListUsersRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.listUsers);
    }

    /**
     * 查询DDM帐号列表
     *
     * 查询DDM帐号列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListUsersRequest 请求对象
     * @return AsyncInvoker<ListUsersRequest, ListUsersResponse>
     */
    public AsyncInvoker<ListUsersRequest, ListUsersResponse> listUsersAsyncInvoker(ListUsersRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.listUsers, hcClient);
    }

    /**
     * 分片变更
     *
     * 分片变更
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request MigrateLogicDbRequest 请求对象
     * @return CompletableFuture<MigrateLogicDbResponse>
     */
    public CompletableFuture<MigrateLogicDbResponse> migrateLogicDbAsync(MigrateLogicDbRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.migrateLogicDb);
    }

    /**
     * 分片变更
     *
     * 分片变更
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request MigrateLogicDbRequest 请求对象
     * @return AsyncInvoker<MigrateLogicDbRequest, MigrateLogicDbResponse>
     */
    public AsyncInvoker<MigrateLogicDbRequest, MigrateLogicDbResponse> migrateLogicDbAsyncInvoker(
        MigrateLogicDbRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.migrateLogicDb, hcClient);
    }

    /**
     * 查询分片变更任务详情
     *
     * 查询分片变更任务详情
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request MigrateResultsRequest 请求对象
     * @return CompletableFuture<MigrateResultsResponse>
     */
    public CompletableFuture<MigrateResultsResponse> migrateResultsAsync(MigrateResultsRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.migrateResults);
    }

    /**
     * 查询分片变更任务详情
     *
     * 查询分片变更任务详情
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request MigrateResultsRequest 请求对象
     * @return AsyncInvoker<MigrateResultsRequest, MigrateResultsResponse>
     */
    public AsyncInvoker<MigrateResultsRequest, MigrateResultsResponse> migrateResultsAsyncInvoker(
        MigrateResultsRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.migrateResults, hcClient);
    }

    /**
     * 修改实例的ELB IP
     *
     * 修改实例的ELB IP
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ModifyEipRequest 请求对象
     * @return CompletableFuture<ModifyEipResponse>
     */
    public CompletableFuture<ModifyEipResponse> modifyEipAsync(ModifyEipRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.modifyEip);
    }

    /**
     * 修改实例的ELB IP
     *
     * 修改实例的ELB IP
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ModifyEipRequest 请求对象
     * @return AsyncInvoker<ModifyEipRequest, ModifyEipResponse>
     */
    public AsyncInvoker<ModifyEipRequest, ModifyEipResponse> modifyEipAsyncInvoker(ModifyEipRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.modifyEip, hcClient);
    }

    /**
     * DDM表数据重载
     *
     * DDM实例跨region容灾场景下，针对目标DDM实例实现表数据reload，使数据同步。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RebuildConfigRequest 请求对象
     * @return CompletableFuture<RebuildConfigResponse>
     */
    public CompletableFuture<RebuildConfigResponse> rebuildConfigAsync(RebuildConfigRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.rebuildConfig);
    }

    /**
     * DDM表数据重载
     *
     * DDM实例跨region容灾场景下，针对目标DDM实例实现表数据reload，使数据同步。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RebuildConfigRequest 请求对象
     * @return AsyncInvoker<RebuildConfigRequest, RebuildConfigResponse>
     */
    public AsyncInvoker<RebuildConfigRequest, RebuildConfigResponse> rebuildConfigAsyncInvoker(
        RebuildConfigRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.rebuildConfig, hcClient);
    }

    /**
     * 表数据重载
     *
     * 表数据重载。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RebuildDdmConfigRequest 请求对象
     * @return CompletableFuture<RebuildDdmConfigResponse>
     */
    public CompletableFuture<RebuildDdmConfigResponse> rebuildDdmConfigAsync(RebuildDdmConfigRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.rebuildDdmConfig);
    }

    /**
     * 表数据重载
     *
     * 表数据重载。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RebuildDdmConfigRequest 请求对象
     * @return AsyncInvoker<RebuildDdmConfigRequest, RebuildDdmConfigResponse>
     */
    public AsyncInvoker<RebuildDdmConfigRequest, RebuildDdmConfigResponse> rebuildDdmConfigAsyncInvoker(
        RebuildDdmConfigRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.rebuildDdmConfig, hcClient);
    }

    /**
     * DDM管理员账号密码管理
     *
     * 首次调用时新建DDM管理员帐号并设置密码。后续调用时仅更新管理员密码。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ResetAdministratorRequest 请求对象
     * @return CompletableFuture<ResetAdministratorResponse>
     */
    public CompletableFuture<ResetAdministratorResponse> resetAdministratorAsync(ResetAdministratorRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.resetAdministrator);
    }

    /**
     * DDM管理员账号密码管理
     *
     * 首次调用时新建DDM管理员帐号并设置密码。后续调用时仅更新管理员密码。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ResetAdministratorRequest 请求对象
     * @return AsyncInvoker<ResetAdministratorRequest, ResetAdministratorResponse>
     */
    public AsyncInvoker<ResetAdministratorRequest, ResetAdministratorResponse> resetAdministratorAsyncInvoker(
        ResetAdministratorRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.resetAdministrator, hcClient);
    }

    /**
     * 重置账号密码
     *
     * 重置现有账号的密码。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ResetDdmUserPasswordRequest 请求对象
     * @return CompletableFuture<ResetDdmUserPasswordResponse>
     */
    public CompletableFuture<ResetDdmUserPasswordResponse> resetDdmUserPasswordAsync(
        ResetDdmUserPasswordRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.resetDdmUserPassword);
    }

    /**
     * 重置账号密码
     *
     * 重置现有账号的密码。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ResetDdmUserPasswordRequest 请求对象
     * @return AsyncInvoker<ResetDdmUserPasswordRequest, ResetDdmUserPasswordResponse>
     */
    public AsyncInvoker<ResetDdmUserPasswordRequest, ResetDdmUserPasswordResponse> resetDdmUserPasswordAsyncInvoker(
        ResetDdmUserPasswordRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.resetDdmUserPassword, hcClient);
    }

    /**
     * 重置DDM账号密码
     *
     * 重置现有DDM帐号的密码。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ResetUserPasswordRequest 请求对象
     * @return CompletableFuture<ResetUserPasswordResponse>
     */
    public CompletableFuture<ResetUserPasswordResponse> resetUserPasswordAsync(ResetUserPasswordRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.resetUserPassword);
    }

    /**
     * 重置DDM账号密码
     *
     * 重置现有DDM帐号的密码。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ResetUserPasswordRequest 请求对象
     * @return AsyncInvoker<ResetUserPasswordRequest, ResetUserPasswordResponse>
     */
    public AsyncInvoker<ResetUserPasswordRequest, ResetUserPasswordResponse> resetUserPasswordAsyncInvoker(
        ResetUserPasswordRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.resetUserPassword, hcClient);
    }

    /**
     * 变更DDM实例规格
     *
     * 变更DDM实例规格。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ResizeFlavorRequest 请求对象
     * @return CompletableFuture<ResizeFlavorResponse>
     */
    public CompletableFuture<ResizeFlavorResponse> resizeFlavorAsync(ResizeFlavorRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.resizeFlavor);
    }

    /**
     * 变更DDM实例规格
     *
     * 变更DDM实例规格。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ResizeFlavorRequest 请求对象
     * @return AsyncInvoker<ResizeFlavorRequest, ResizeFlavorResponse>
     */
    public AsyncInvoker<ResizeFlavorRequest, ResizeFlavorResponse> resizeFlavorAsyncInvoker(
        ResizeFlavorRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.resizeFlavor, hcClient);
    }

    /**
     * 重启DDM实例
     *
     * 重启DDM实例
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RestartDdmInstanceRequest 请求对象
     * @return CompletableFuture<RestartDdmInstanceResponse>
     */
    public CompletableFuture<RestartDdmInstanceResponse> restartDdmInstanceAsync(RestartDdmInstanceRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.restartDdmInstance);
    }

    /**
     * 重启DDM实例
     *
     * 重启DDM实例
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RestartDdmInstanceRequest 请求对象
     * @return AsyncInvoker<RestartDdmInstanceRequest, RestartDdmInstanceResponse>
     */
    public AsyncInvoker<RestartDdmInstanceRequest, RestartDdmInstanceResponse> restartDdmInstanceAsyncInvoker(
        RestartDdmInstanceRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.restartDdmInstance, hcClient);
    }

    /**
     * 重启DDM实例
     *
     * 重启指定的DDM实例。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RestartInstanceRequest 请求对象
     * @return CompletableFuture<RestartInstanceResponse>
     */
    public CompletableFuture<RestartInstanceResponse> restartInstanceAsync(RestartInstanceRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.restartInstance);
    }

    /**
     * 重启DDM实例
     *
     * 重启指定的DDM实例。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RestartInstanceRequest 请求对象
     * @return AsyncInvoker<RestartInstanceRequest, RestartInstanceResponse>
     */
    public AsyncInvoker<RestartInstanceRequest, RestartInstanceResponse> restartInstanceAsyncInvoker(
        RestartInstanceRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.restartInstance, hcClient);
    }

    /**
     * 重启DDM节点
     *
     * 重启DDM节点
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RestartNodeRequest 请求对象
     * @return CompletableFuture<RestartNodeResponse>
     */
    public CompletableFuture<RestartNodeResponse> restartNodeAsync(RestartNodeRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.restartNode);
    }

    /**
     * 重启DDM节点
     *
     * 重启DDM节点
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RestartNodeRequest 请求对象
     * @return AsyncInvoker<RestartNodeRequest, RestartNodeResponse>
     */
    public AsyncInvoker<RestartNodeRequest, RestartNodeResponse> restartNodeAsyncInvoker(RestartNodeRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.restartNode, hcClient);
    }

    /**
     * 恢复到新实例
     *
     * 恢复到新实例
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request Restore2ExistRequest 请求对象
     * @return CompletableFuture<Restore2ExistResponse>
     */
    public CompletableFuture<Restore2ExistResponse> restore2ExistAsync(Restore2ExistRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.restore2Exist);
    }

    /**
     * 恢复到新实例
     *
     * 恢复到新实例
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request Restore2ExistRequest 请求对象
     * @return AsyncInvoker<Restore2ExistRequest, Restore2ExistResponse>
     */
    public AsyncInvoker<Restore2ExistRequest, Restore2ExistResponse> restore2ExistAsyncInvoker(
        Restore2ExistRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.restore2Exist, hcClient);
    }

    /**
     * 元数据恢复
     *
     * 元数据恢复
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RestoreMetadataRequest 请求对象
     * @return CompletableFuture<RestoreMetadataResponse>
     */
    public CompletableFuture<RestoreMetadataResponse> restoreMetadataAsync(RestoreMetadataRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.restoreMetadata);
    }

    /**
     * 元数据恢复
     *
     * 元数据恢复
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RestoreMetadataRequest 请求对象
     * @return AsyncInvoker<RestoreMetadataRequest, RestoreMetadataResponse>
     */
    public AsyncInvoker<RestoreMetadataRequest, RestoreMetadataResponse> restoreMetadataAsyncInvoker(
        RestoreMetadataRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.restoreMetadata, hcClient);
    }

    /**
     * 重试分片变更
     *
     * 重试分片变更
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RetryMigrationRequest 请求对象
     * @return CompletableFuture<RetryMigrationResponse>
     */
    public CompletableFuture<RetryMigrationResponse> retryMigrationAsync(RetryMigrationRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.retryMigration);
    }

    /**
     * 重试分片变更
     *
     * 重试分片变更
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RetryMigrationRequest 请求对象
     * @return AsyncInvoker<RetryMigrationRequest, RetryMigrationResponse>
     */
    public AsyncInvoker<RetryMigrationRequest, RetryMigrationResponse> retryMigrationAsyncInvoker(
        RetryMigrationRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.retryMigration, hcClient);
    }

    /**
     * 回滚分片变更
     *
     * 回滚分片变更
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RollbackMigrationRequest 请求对象
     * @return CompletableFuture<RollbackMigrationResponse>
     */
    public CompletableFuture<RollbackMigrationResponse> rollbackMigrationAsync(RollbackMigrationRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.rollbackMigration);
    }

    /**
     * 回滚分片变更
     *
     * 回滚分片变更
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RollbackMigrationRequest 请求对象
     * @return AsyncInvoker<RollbackMigrationRequest, RollbackMigrationResponse>
     */
    public AsyncInvoker<RollbackMigrationRequest, RollbackMigrationResponse> rollbackMigrationAsyncInvoker(
        RollbackMigrationRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.rollbackMigration, hcClient);
    }

    /**
     * 查询可用于恢复的实例列表
     *
     * 查询可用于恢复的实例列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowAvalibleDdmsRequest 请求对象
     * @return CompletableFuture<ShowAvalibleDdmsResponse>
     */
    public CompletableFuture<ShowAvalibleDdmsResponse> showAvalibleDdmsAsync(ShowAvalibleDdmsRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.showAvalibleDdms);
    }

    /**
     * 查询可用于恢复的实例列表
     *
     * 查询可用于恢复的实例列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowAvalibleDdmsRequest 请求对象
     * @return AsyncInvoker<ShowAvalibleDdmsRequest, ShowAvalibleDdmsResponse>
     */
    public AsyncInvoker<ShowAvalibleDdmsRequest, ShowAvalibleDdmsResponse> showAvalibleDdmsAsyncInvoker(
        ShowAvalibleDdmsRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.showAvalibleDdms, hcClient);
    }

    /**
     * 查询可用于时间点恢复的数据节点列表
     *
     * 查询可用于时间点恢复的数据节点列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowAvalibleRdsRequest 请求对象
     * @return CompletableFuture<ShowAvalibleRdsResponse>
     */
    public CompletableFuture<ShowAvalibleRdsResponse> showAvalibleRdsAsync(ShowAvalibleRdsRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.showAvalibleRds);
    }

    /**
     * 查询可用于时间点恢复的数据节点列表
     *
     * 查询可用于时间点恢复的数据节点列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowAvalibleRdsRequest 请求对象
     * @return AsyncInvoker<ShowAvalibleRdsRequest, ShowAvalibleRdsResponse>
     */
    public AsyncInvoker<ShowAvalibleRdsRequest, ShowAvalibleRdsResponse> showAvalibleRdsAsyncInvoker(
        ShowAvalibleRdsRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.showAvalibleRds, hcClient);
    }

    /**
     * 查询可恢复时间段
     *
     * 查询可恢复时间段
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowAvalibleTimeRequest 请求对象
     * @return CompletableFuture<ShowAvalibleTimeResponse>
     */
    public CompletableFuture<ShowAvalibleTimeResponse> showAvalibleTimeAsync(ShowAvalibleTimeRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.showAvalibleTime);
    }

    /**
     * 查询可恢复时间段
     *
     * 查询可恢复时间段
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowAvalibleTimeRequest 请求对象
     * @return AsyncInvoker<ShowAvalibleTimeRequest, ShowAvalibleTimeResponse>
     */
    public AsyncInvoker<ShowAvalibleTimeRequest, ShowAvalibleTimeResponse> showAvalibleTimeAsyncInvoker(
        ShowAvalibleTimeRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.showAvalibleTime, hcClient);
    }

    /**
     * 查询备份详情
     *
     * 查询备份详情
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowBackupRequest 请求对象
     * @return CompletableFuture<ShowBackupResponse>
     */
    public CompletableFuture<ShowBackupResponse> showBackupAsync(ShowBackupRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.showBackup);
    }

    /**
     * 查询备份详情
     *
     * 查询备份详情
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowBackupRequest 请求对象
     * @return AsyncInvoker<ShowBackupRequest, ShowBackupResponse>
     */
    public AsyncInvoker<ShowBackupRequest, ShowBackupResponse> showBackupAsyncInvoker(ShowBackupRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.showBackup, hcClient);
    }

    /**
     * 查询DDM逻辑库详细信息
     *
     * 查询指定逻辑库的详细信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowDatabaseRequest 请求对象
     * @return CompletableFuture<ShowDatabaseResponse>
     */
    public CompletableFuture<ShowDatabaseResponse> showDatabaseAsync(ShowDatabaseRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.showDatabase);
    }

    /**
     * 查询DDM逻辑库详细信息
     *
     * 查询指定逻辑库的详细信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowDatabaseRequest 请求对象
     * @return AsyncInvoker<ShowDatabaseRequest, ShowDatabaseResponse>
     */
    public AsyncInvoker<ShowDatabaseRequest, ShowDatabaseResponse> showDatabaseAsyncInvoker(
        ShowDatabaseRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.showDatabase, hcClient);
    }

    /**
     * 获取指定ID的任务信息
     *
     * 获取指定ID的任务信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowDdmJobResultRequest 请求对象
     * @return CompletableFuture<ShowDdmJobResultResponse>
     */
    public CompletableFuture<ShowDdmJobResultResponse> showDdmJobResultAsync(ShowDdmJobResultRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.showDdmJobResult);
    }

    /**
     * 获取指定ID的任务信息
     *
     * 获取指定ID的任务信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowDdmJobResultRequest 请求对象
     * @return AsyncInvoker<ShowDdmJobResultRequest, ShowDdmJobResultResponse>
     */
    public AsyncInvoker<ShowDdmJobResultRequest, ShowDdmJobResultResponse> showDdmJobResultAsyncInvoker(
        ShowDdmJobResultRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.showDdmJobResult, hcClient);
    }

    /**
     * 查询DDM实例节点详情
     *
     * 查询DDM实例节点详情
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowDdmNodeDetailRequest 请求对象
     * @return CompletableFuture<ShowDdmNodeDetailResponse>
     */
    public CompletableFuture<ShowDdmNodeDetailResponse> showDdmNodeDetailAsync(ShowDdmNodeDetailRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.showDdmNodeDetail);
    }

    /**
     * 查询DDM实例节点详情
     *
     * 查询DDM实例节点详情
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowDdmNodeDetailRequest 请求对象
     * @return AsyncInvoker<ShowDdmNodeDetailRequest, ShowDdmNodeDetailResponse>
     */
    public AsyncInvoker<ShowDdmNodeDetailRequest, ShowDdmNodeDetailResponse> showDdmNodeDetailAsyncInvoker(
        ShowDdmNodeDetailRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.showDdmNodeDetail, hcClient);
    }

    /**
     * 查询DDM实例详情
     *
     * 查询指定DDM实例的详细信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowInstanceRequest 请求对象
     * @return CompletableFuture<ShowInstanceResponse>
     */
    public CompletableFuture<ShowInstanceResponse> showInstanceAsync(ShowInstanceRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.showInstance);
    }

    /**
     * 查询DDM实例详情
     *
     * 查询指定DDM实例的详细信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowInstanceRequest 请求对象
     * @return AsyncInvoker<ShowInstanceRequest, ShowInstanceResponse>
     */
    public AsyncInvoker<ShowInstanceRequest, ShowInstanceResponse> showInstanceAsyncInvoker(
        ShowInstanceRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.showInstance, hcClient);
    }

    /**
     * 查询逻辑库详情
     *
     * 查询逻辑库详情。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowInstanceDatabaseRequest 请求对象
     * @return CompletableFuture<ShowInstanceDatabaseResponse>
     */
    public CompletableFuture<ShowInstanceDatabaseResponse> showInstanceDatabaseAsync(
        ShowInstanceDatabaseRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.showInstanceDatabase);
    }

    /**
     * 查询逻辑库详情
     *
     * 查询逻辑库详情。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowInstanceDatabaseRequest 请求对象
     * @return AsyncInvoker<ShowInstanceDatabaseRequest, ShowInstanceDatabaseResponse>
     */
    public AsyncInvoker<ShowInstanceDatabaseRequest, ShowInstanceDatabaseResponse> showInstanceDatabaseAsyncInvoker(
        ShowInstanceDatabaseRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.showInstanceDatabase, hcClient);
    }

    /**
     * 查询DDM指定实例的参数详情
     *
     * 查询DDM指定实例的参数详情。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowInstanceParamRequest 请求对象
     * @return CompletableFuture<ShowInstanceParamResponse>
     */
    public CompletableFuture<ShowInstanceParamResponse> showInstanceParamAsync(ShowInstanceParamRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.showInstanceParam);
    }

    /**
     * 查询DDM指定实例的参数详情
     *
     * 查询DDM指定实例的参数详情。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowInstanceParamRequest 请求对象
     * @return AsyncInvoker<ShowInstanceParamRequest, ShowInstanceParamResponse>
     */
    public AsyncInvoker<ShowInstanceParamRequest, ShowInstanceParamResponse> showInstanceParamAsyncInvoker(
        ShowInstanceParamRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.showInstanceParam, hcClient);
    }

    /**
     * 查询访问控制组
     *
     * 查询访问控制组
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowIpGroupRequest 请求对象
     * @return CompletableFuture<ShowIpGroupResponse>
     */
    public CompletableFuture<ShowIpGroupResponse> showIpGroupAsync(ShowIpGroupRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.showIpGroup);
    }

    /**
     * 查询访问控制组
     *
     * 查询访问控制组
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowIpGroupRequest 请求对象
     * @return AsyncInvoker<ShowIpGroupRequest, ShowIpGroupResponse>
     */
    public AsyncInvoker<ShowIpGroupRequest, ShowIpGroupResponse> showIpGroupAsyncInvoker(ShowIpGroupRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.showIpGroup, hcClient);
    }

    /**
     * 查询逻辑会话列表
     *
     * 查询逻辑会话列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowLogicalProcessesRequest 请求对象
     * @return CompletableFuture<ShowLogicalProcessesResponse>
     */
    public CompletableFuture<ShowLogicalProcessesResponse> showLogicalProcessesAsync(
        ShowLogicalProcessesRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.showLogicalProcesses);
    }

    /**
     * 查询逻辑会话列表
     *
     * 查询逻辑会话列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowLogicalProcessesRequest 请求对象
     * @return AsyncInvoker<ShowLogicalProcessesRequest, ShowLogicalProcessesResponse>
     */
    public AsyncInvoker<ShowLogicalProcessesRequest, ShowLogicalProcessesResponse> showLogicalProcessesAsyncInvoker(
        ShowLogicalProcessesRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.showLogicalProcesses, hcClient);
    }

    /**
     * 查询分片变更的日志
     *
     * 查询分片变更的日志
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowMigrationLogRequest 请求对象
     * @return CompletableFuture<ShowMigrationLogResponse>
     */
    public CompletableFuture<ShowMigrationLogResponse> showMigrationLogAsync(ShowMigrationLogRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.showMigrationLog);
    }

    /**
     * 查询分片变更的日志
     *
     * 查询分片变更的日志
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowMigrationLogRequest 请求对象
     * @return AsyncInvoker<ShowMigrationLogRequest, ShowMigrationLogResponse>
     */
    public AsyncInvoker<ShowMigrationLogRequest, ShowMigrationLogResponse> showMigrationLogAsyncInvoker(
        ShowMigrationLogRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.showMigrationLog, hcClient);
    }

    /**
     * 查询DDM实例节点详情
     *
     * 查询DDM实例节点详情。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowNodeRequest 请求对象
     * @return CompletableFuture<ShowNodeResponse>
     */
    public CompletableFuture<ShowNodeResponse> showNodeAsync(ShowNodeRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.showNode);
    }

    /**
     * 查询DDM实例节点详情
     *
     * 查询DDM实例节点详情。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowNodeRequest 请求对象
     * @return AsyncInvoker<ShowNodeRequest, ShowNodeResponse>
     */
    public AsyncInvoker<ShowNodeRequest, ShowNodeResponse> showNodeAsyncInvoker(ShowNodeRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.showNode, hcClient);
    }

    /**
     * 查询物理会话列表
     *
     * 查询物理会话列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowPhysicalProcessesRequest 请求对象
     * @return CompletableFuture<ShowPhysicalProcessesResponse>
     */
    public CompletableFuture<ShowPhysicalProcessesResponse> showPhysicalProcessesAsync(
        ShowPhysicalProcessesRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.showPhysicalProcesses);
    }

    /**
     * 查询物理会话列表
     *
     * 查询物理会话列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowPhysicalProcessesRequest 请求对象
     * @return AsyncInvoker<ShowPhysicalProcessesRequest, ShowPhysicalProcessesResponse>
     */
    public AsyncInvoker<ShowPhysicalProcessesRequest, ShowPhysicalProcessesResponse> showPhysicalProcessesAsyncInvoker(
        ShowPhysicalProcessesRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.showPhysicalProcesses, hcClient);
    }

    /**
     * 查询kill会话审计日志
     *
     * 查询kill会话审计日志
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowProcessesAuditLogRequest 请求对象
     * @return CompletableFuture<ShowProcessesAuditLogResponse>
     */
    public CompletableFuture<ShowProcessesAuditLogResponse> showProcessesAuditLogAsync(
        ShowProcessesAuditLogRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.showProcessesAuditLog);
    }

    /**
     * 查询kill会话审计日志
     *
     * 查询kill会话审计日志
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowProcessesAuditLogRequest 请求对象
     * @return AsyncInvoker<ShowProcessesAuditLogRequest, ShowProcessesAuditLogResponse>
     */
    public AsyncInvoker<ShowProcessesAuditLogRequest, ShowProcessesAuditLogResponse> showProcessesAuditLogAsyncInvoker(
        ShowProcessesAuditLogRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.showProcessesAuditLog, hcClient);
    }

    /**
     * 获取DDM实例绑定的弹性公网IP信息
     *
     * 获取DDM实例绑定的弹性公网IP信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowPublicIpRequest 请求对象
     * @return CompletableFuture<ShowPublicIpResponse>
     */
    public CompletableFuture<ShowPublicIpResponse> showPublicIpAsync(ShowPublicIpRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.showPublicIp);
    }

    /**
     * 获取DDM实例绑定的弹性公网IP信息
     *
     * 获取DDM实例绑定的弹性公网IP信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowPublicIpRequest 请求对象
     * @return AsyncInvoker<ShowPublicIpRequest, ShowPublicIpResponse>
     */
    public AsyncInvoker<ShowPublicIpRequest, ShowPublicIpResponse> showPublicIpAsyncInvoker(
        ShowPublicIpRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.showPublicIp, hcClient);
    }

    /**
     * 查询实例在恢复时间点关联的数据节点
     *
     * 查询实例在恢复时间点关联的数据节点
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowRelatedDnsRequest 请求对象
     * @return CompletableFuture<ShowRelatedDnsResponse>
     */
    public CompletableFuture<ShowRelatedDnsResponse> showRelatedDnsAsync(ShowRelatedDnsRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.showRelatedDns);
    }

    /**
     * 查询实例在恢复时间点关联的数据节点
     *
     * 查询实例在恢复时间点关联的数据节点
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowRelatedDnsRequest 请求对象
     * @return AsyncInvoker<ShowRelatedDnsRequest, ShowRelatedDnsResponse>
     */
    public AsyncInvoker<ShowRelatedDnsRequest, ShowRelatedDnsResponse> showRelatedDnsAsyncInvoker(
        ShowRelatedDnsRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.showRelatedDns, hcClient);
    }

    /**
     * DDM实例节点缩容
     *
     * 对指定的DDM实例的节点个数进行缩容。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShrinkInstanceNodesRequest 请求对象
     * @return CompletableFuture<ShrinkInstanceNodesResponse>
     */
    public CompletableFuture<ShrinkInstanceNodesResponse> shrinkInstanceNodesAsync(ShrinkInstanceNodesRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.shrinkInstanceNodes);
    }

    /**
     * DDM实例节点缩容
     *
     * 对指定的DDM实例的节点个数进行缩容。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShrinkInstanceNodesRequest 请求对象
     * @return AsyncInvoker<ShrinkInstanceNodesRequest, ShrinkInstanceNodesResponse>
     */
    public AsyncInvoker<ShrinkInstanceNodesRequest, ShrinkInstanceNodesResponse> shrinkInstanceNodesAsyncInvoker(
        ShrinkInstanceNodesRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.shrinkInstanceNodes, hcClient);
    }

    /**
     * 创建访问控制组
     *
     * 创建访问控制组
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SwitchIpGroupRequest 请求对象
     * @return CompletableFuture<SwitchIpGroupResponse>
     */
    public CompletableFuture<SwitchIpGroupResponse> switchIpGroupAsync(SwitchIpGroupRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.switchIpGroup);
    }

    /**
     * 创建访问控制组
     *
     * 创建访问控制组
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SwitchIpGroupRequest 请求对象
     * @return AsyncInvoker<SwitchIpGroupRequest, SwitchIpGroupResponse>
     */
    public AsyncInvoker<SwitchIpGroupRequest, SwitchIpGroupResponse> switchIpGroupAsyncInvoker(
        SwitchIpGroupRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.switchIpGroup, hcClient);
    }

    /**
     * 切换路由
     *
     * 切换路由
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SwitchRouteRequest 请求对象
     * @return CompletableFuture<SwitchRouteResponse>
     */
    public CompletableFuture<SwitchRouteResponse> switchRouteAsync(SwitchRouteRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.switchRoute);
    }

    /**
     * 切换路由
     *
     * 切换路由
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SwitchRouteRequest 请求对象
     * @return AsyncInvoker<SwitchRouteRequest, SwitchRouteResponse>
     */
    public AsyncInvoker<SwitchRouteRequest, SwitchRouteResponse> switchRouteAsyncInvoker(SwitchRouteRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.switchRoute, hcClient);
    }

    /**
     * 为实例设置SSL数据加密
     *
     * 为实例设置SSL数据加密。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SwitchSslRequest 请求对象
     * @return CompletableFuture<SwitchSslResponse>
     */
    public CompletableFuture<SwitchSslResponse> switchSslAsync(SwitchSslRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.switchSsl);
    }

    /**
     * 为实例设置SSL数据加密
     *
     * 为实例设置SSL数据加密。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SwitchSslRequest 请求对象
     * @return AsyncInvoker<SwitchSslRequest, SwitchSslResponse>
     */
    public AsyncInvoker<SwitchSslRequest, SwitchSslResponse> switchSslAsyncInvoker(SwitchSslRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.switchSsl, hcClient);
    }

    /**
     * 同步数据节点
     *
     * 同步数据节点
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SyncDnInformationRequest 请求对象
     * @return CompletableFuture<SyncDnInformationResponse>
     */
    public CompletableFuture<SyncDnInformationResponse> syncDnInformationAsync(SyncDnInformationRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.syncDnInformation);
    }

    /**
     * 同步数据节点
     *
     * 同步数据节点
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SyncDnInformationRequest 请求对象
     * @return AsyncInvoker<SyncDnInformationRequest, SyncDnInformationResponse>
     */
    public AsyncInvoker<SyncDnInformationRequest, SyncDnInformationResponse> syncDnInformationAsyncInvoker(
        SyncDnInformationRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.syncDnInformation, hcClient);
    }

    /**
     * 解绑弹性公网IP
     *
     * 解绑弹性公网IP
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UnbindEipRequest 请求对象
     * @return CompletableFuture<UnbindEipResponse>
     */
    public CompletableFuture<UnbindEipResponse> unbindEipAsync(UnbindEipRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.unbindEip);
    }

    /**
     * 解绑弹性公网IP
     *
     * 解绑弹性公网IP
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UnbindEipRequest 请求对象
     * @return AsyncInvoker<UnbindEipRequest, UnbindEipResponse>
     */
    public AsyncInvoker<UnbindEipRequest, UnbindEipResponse> unbindEipAsyncInvoker(UnbindEipRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.unbindEip, hcClient);
    }

    /**
     * 逻辑库解绑
     *
     * 逻辑库解绑
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UnbindLogicDbRequest 请求对象
     * @return CompletableFuture<UnbindLogicDbResponse>
     */
    public CompletableFuture<UnbindLogicDbResponse> unbindLogicDbAsync(UnbindLogicDbRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.unbindLogicDb);
    }

    /**
     * 逻辑库解绑
     *
     * 逻辑库解绑
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UnbindLogicDbRequest 请求对象
     * @return AsyncInvoker<UnbindLogicDbRequest, UnbindLogicDbResponse>
     */
    public AsyncInvoker<UnbindLogicDbRequest, UnbindLogicDbResponse> unbindLogicDbAsyncInvoker(
        UnbindLogicDbRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.unbindLogicDb, hcClient);
    }

    /**
     * 同步DN信息
     *
     * 同步当前DDM实例已关联的所有DN实例配置信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateDatabaseInfoRequest 请求对象
     * @return CompletableFuture<UpdateDatabaseInfoResponse>
     */
    public CompletableFuture<UpdateDatabaseInfoResponse> updateDatabaseInfoAsync(UpdateDatabaseInfoRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.updateDatabaseInfo);
    }

    /**
     * 同步DN信息
     *
     * 同步当前DDM实例已关联的所有DN实例配置信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateDatabaseInfoRequest 请求对象
     * @return AsyncInvoker<UpdateDatabaseInfoRequest, UpdateDatabaseInfoResponse>
     */
    public AsyncInvoker<UpdateDatabaseInfoRequest, UpdateDatabaseInfoResponse> updateDatabaseInfoAsyncInvoker(
        UpdateDatabaseInfoRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.updateDatabaseInfo, hcClient);
    }

    /**
     * 修改实例名称
     *
     * 修改实例名称。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateDdmInstanceNameRequest 请求对象
     * @return CompletableFuture<UpdateDdmInstanceNameResponse>
     */
    public CompletableFuture<UpdateDdmInstanceNameResponse> updateDdmInstanceNameAsync(
        UpdateDdmInstanceNameRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.updateDdmInstanceName);
    }

    /**
     * 修改实例名称
     *
     * 修改实例名称。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateDdmInstanceNameRequest 请求对象
     * @return AsyncInvoker<UpdateDdmInstanceNameRequest, UpdateDdmInstanceNameResponse>
     */
    public AsyncInvoker<UpdateDdmInstanceNameRequest, UpdateDdmInstanceNameResponse> updateDdmInstanceNameAsyncInvoker(
        UpdateDdmInstanceNameRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.updateDdmInstanceName, hcClient);
    }

    /**
     * 修改实例安全组
     *
     * 修改实例安全组。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateDdmInstanceSecurityGroupRequest 请求对象
     * @return CompletableFuture<UpdateDdmInstanceSecurityGroupResponse>
     */
    public CompletableFuture<UpdateDdmInstanceSecurityGroupResponse> updateDdmInstanceSecurityGroupAsync(
        UpdateDdmInstanceSecurityGroupRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.updateDdmInstanceSecurityGroup);
    }

    /**
     * 修改实例安全组
     *
     * 修改实例安全组。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateDdmInstanceSecurityGroupRequest 请求对象
     * @return AsyncInvoker<UpdateDdmInstanceSecurityGroupRequest, UpdateDdmInstanceSecurityGroupResponse>
     */
    public AsyncInvoker<UpdateDdmInstanceSecurityGroupRequest, UpdateDdmInstanceSecurityGroupResponse> updateDdmInstanceSecurityGroupAsyncInvoker(
        UpdateDdmInstanceSecurityGroupRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.updateDdmInstanceSecurityGroup, hcClient);
    }

    /**
     * 修改账号
     *
     * 修改现有DDM账号的权限或者与逻辑库的关联关系。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateDdmUserRequest 请求对象
     * @return CompletableFuture<UpdateDdmUserResponse>
     */
    public CompletableFuture<UpdateDdmUserResponse> updateDdmUserAsync(UpdateDdmUserRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.updateDdmUser);
    }

    /**
     * 修改账号
     *
     * 修改现有DDM账号的权限或者与逻辑库的关联关系。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateDdmUserRequest 请求对象
     * @return AsyncInvoker<UpdateDdmUserRequest, UpdateDdmUserResponse>
     */
    public AsyncInvoker<UpdateDdmUserRequest, UpdateDdmUserResponse> updateDdmUserAsyncInvoker(
        UpdateDdmUserRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.updateDdmUser, hcClient);
    }

    /**
     * 修改DDM实例名称
     *
     * 修改DDM实例名称。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateInstanceNameRequest 请求对象
     * @return CompletableFuture<UpdateInstanceNameResponse>
     */
    public CompletableFuture<UpdateInstanceNameResponse> updateInstanceNameAsync(UpdateInstanceNameRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.updateInstanceName);
    }

    /**
     * 修改DDM实例名称
     *
     * 修改DDM实例名称。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateInstanceNameRequest 请求对象
     * @return AsyncInvoker<UpdateInstanceNameRequest, UpdateInstanceNameResponse>
     */
    public AsyncInvoker<UpdateInstanceNameRequest, UpdateInstanceNameResponse> updateInstanceNameAsyncInvoker(
        UpdateInstanceNameRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.updateInstanceName, hcClient);
    }

    /**
     * 修改DDM实例参数
     *
     * 修改DDM实例参数。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateInstanceParamRequest 请求对象
     * @return CompletableFuture<UpdateInstanceParamResponse>
     */
    public CompletableFuture<UpdateInstanceParamResponse> updateInstanceParamAsync(UpdateInstanceParamRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.updateInstanceParam);
    }

    /**
     * 修改DDM实例参数
     *
     * 修改DDM实例参数。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateInstanceParamRequest 请求对象
     * @return AsyncInvoker<UpdateInstanceParamRequest, UpdateInstanceParamResponse>
     */
    public AsyncInvoker<UpdateInstanceParamRequest, UpdateInstanceParamResponse> updateInstanceParamAsyncInvoker(
        UpdateInstanceParamRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.updateInstanceParam, hcClient);
    }

    /**
     * 修改实例端口
     *
     * 修改实例端口。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateInstancePortRequest 请求对象
     * @return CompletableFuture<UpdateInstancePortResponse>
     */
    public CompletableFuture<UpdateInstancePortResponse> updateInstancePortAsync(UpdateInstancePortRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.updateInstancePort);
    }

    /**
     * 修改实例端口
     *
     * 修改实例端口。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateInstancePortRequest 请求对象
     * @return AsyncInvoker<UpdateInstancePortRequest, UpdateInstancePortResponse>
     */
    public AsyncInvoker<UpdateInstancePortRequest, UpdateInstancePortResponse> updateInstancePortAsyncInvoker(
        UpdateInstancePortRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.updateInstancePort, hcClient);
    }

    /**
     * 修改DDM实例安全组
     *
     * 修改DDM实例安全组。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateInstanceSecurityGroupRequest 请求对象
     * @return CompletableFuture<UpdateInstanceSecurityGroupResponse>
     */
    public CompletableFuture<UpdateInstanceSecurityGroupResponse> updateInstanceSecurityGroupAsync(
        UpdateInstanceSecurityGroupRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.updateInstanceSecurityGroup);
    }

    /**
     * 修改DDM实例安全组
     *
     * 修改DDM实例安全组。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateInstanceSecurityGroupRequest 请求对象
     * @return AsyncInvoker<UpdateInstanceSecurityGroupRequest, UpdateInstanceSecurityGroupResponse>
     */
    public AsyncInvoker<UpdateInstanceSecurityGroupRequest, UpdateInstanceSecurityGroupResponse> updateInstanceSecurityGroupAsyncInvoker(
        UpdateInstanceSecurityGroupRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.updateInstanceSecurityGroup, hcClient);
    }

    /**
     * 修改DDM已关联的数据库实例的读策略
     *
     * 修改DDM已关联的数据库实例的读策略。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateReadAndWriteStrategyRequest 请求对象
     * @return CompletableFuture<UpdateReadAndWriteStrategyResponse>
     */
    public CompletableFuture<UpdateReadAndWriteStrategyResponse> updateReadAndWriteStrategyAsync(
        UpdateReadAndWriteStrategyRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.updateReadAndWriteStrategy);
    }

    /**
     * 修改DDM已关联的数据库实例的读策略
     *
     * 修改DDM已关联的数据库实例的读策略。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateReadAndWriteStrategyRequest 请求对象
     * @return AsyncInvoker<UpdateReadAndWriteStrategyRequest, UpdateReadAndWriteStrategyResponse>
     */
    public AsyncInvoker<UpdateReadAndWriteStrategyRequest, UpdateReadAndWriteStrategyResponse> updateReadAndWriteStrategyAsyncInvoker(
        UpdateReadAndWriteStrategyRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.updateReadAndWriteStrategy, hcClient);
    }

    /**
     * 修改DDM帐号
     *
     * 修改现有DDM帐号的权限或者与逻辑库的管理关系。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateUserRequest 请求对象
     * @return CompletableFuture<UpdateUserResponse>
     */
    public CompletableFuture<UpdateUserResponse> updateUserAsync(UpdateUserRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.updateUser);
    }

    /**
     * 修改DDM帐号
     *
     * 修改现有DDM帐号的权限或者与逻辑库的管理关系。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateUserRequest 请求对象
     * @return AsyncInvoker<UpdateUserRequest, UpdateUserResponse>
     */
    public AsyncInvoker<UpdateUserRequest, UpdateUserResponse> updateUserAsyncInvoker(UpdateUserRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.updateUser, hcClient);
    }

    /**
     * 导入逻辑库元数据
     *
     * 导入所有逻辑库物理分片分布关系，以此创建相同物理分片分布关系的逻辑库。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UploadSchemaMetadataRequest 请求对象
     * @return CompletableFuture<UploadSchemaMetadataResponse>
     */
    public CompletableFuture<UploadSchemaMetadataResponse> uploadSchemaMetadataAsync(
        UploadSchemaMetadataRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.uploadSchemaMetadata);
    }

    /**
     * 导入逻辑库元数据
     *
     * 导入所有逻辑库物理分片分布关系，以此创建相同物理分片分布关系的逻辑库。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UploadSchemaMetadataRequest 请求对象
     * @return AsyncInvoker<UploadSchemaMetadataRequest, UploadSchemaMetadataResponse>
     */
    public AsyncInvoker<UploadSchemaMetadataRequest, UploadSchemaMetadataResponse> uploadSchemaMetadataAsyncInvoker(
        UploadSchemaMetadataRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.uploadSchemaMetadata, hcClient);
    }

    /**
     * 弱密码校验
     *
     * 弱密码校验
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ValidateWeakPasswordRequest 请求对象
     * @return CompletableFuture<ValidateWeakPasswordResponse>
     */
    public CompletableFuture<ValidateWeakPasswordResponse> validateWeakPasswordAsync(
        ValidateWeakPasswordRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.validateWeakPassword);
    }

    /**
     * 弱密码校验
     *
     * 弱密码校验
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ValidateWeakPasswordRequest 请求对象
     * @return AsyncInvoker<ValidateWeakPasswordRequest, ValidateWeakPasswordResponse>
     */
    public AsyncInvoker<ValidateWeakPasswordRequest, ValidateWeakPasswordResponse> validateWeakPasswordAsyncInvoker(
        ValidateWeakPasswordRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.validateWeakPassword, hcClient);
    }

    /**
     * rds连通性检查V3
     *
     * rds连通性检查V3
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CheckDataNodeConnectionRequest 请求对象
     * @return CompletableFuture<CheckDataNodeConnectionResponse>
     */
    public CompletableFuture<CheckDataNodeConnectionResponse> checkDataNodeConnectionAsync(
        CheckDataNodeConnectionRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.checkDataNodeConnection);
    }

    /**
     * rds连通性检查V3
     *
     * rds连通性检查V3
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CheckDataNodeConnectionRequest 请求对象
     * @return AsyncInvoker<CheckDataNodeConnectionRequest, CheckDataNodeConnectionResponse>
     */
    public AsyncInvoker<CheckDataNodeConnectionRequest, CheckDataNodeConnectionResponse> checkDataNodeConnectionAsyncInvoker(
        CheckDataNodeConnectionRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.checkDataNodeConnection, hcClient);
    }

    /**
     * 比较参数组V3
     *
     * 比较参数组V3
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CompareParameterGroupsRequest 请求对象
     * @return CompletableFuture<CompareParameterGroupsResponse>
     */
    public CompletableFuture<CompareParameterGroupsResponse> compareParameterGroupsAsync(
        CompareParameterGroupsRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.compareParameterGroups);
    }

    /**
     * 比较参数组V3
     *
     * 比较参数组V3
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CompareParameterGroupsRequest 请求对象
     * @return AsyncInvoker<CompareParameterGroupsRequest, CompareParameterGroupsResponse>
     */
    public AsyncInvoker<CompareParameterGroupsRequest, CompareParameterGroupsResponse> compareParameterGroupsAsyncInvoker(
        CompareParameterGroupsRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.compareParameterGroups, hcClient);
    }

    /**
     * 复制参数组V3
     *
     * 复制参数组V3
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CopyConfigurationRequest 请求对象
     * @return CompletableFuture<CopyConfigurationResponse>
     */
    public CompletableFuture<CopyConfigurationResponse> copyConfigurationAsync(CopyConfigurationRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.copyConfiguration);
    }

    /**
     * 复制参数组V3
     *
     * 复制参数组V3
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CopyConfigurationRequest 请求对象
     * @return AsyncInvoker<CopyConfigurationRequest, CopyConfigurationResponse>
     */
    public AsyncInvoker<CopyConfigurationRequest, CopyConfigurationResponse> copyConfigurationAsyncInvoker(
        CopyConfigurationRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.copyConfiguration, hcClient);
    }

    /**
     * 参数组应用记录V3
     *
     * 参数组应用记录V3
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListConfigurationApplyHistoriesRequest 请求对象
     * @return CompletableFuture<ListConfigurationApplyHistoriesResponse>
     */
    public CompletableFuture<ListConfigurationApplyHistoriesResponse> listConfigurationApplyHistoriesAsync(
        ListConfigurationApplyHistoriesRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.listConfigurationApplyHistories);
    }

    /**
     * 参数组应用记录V3
     *
     * 参数组应用记录V3
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListConfigurationApplyHistoriesRequest 请求对象
     * @return AsyncInvoker<ListConfigurationApplyHistoriesRequest, ListConfigurationApplyHistoriesResponse>
     */
    public AsyncInvoker<ListConfigurationApplyHistoriesRequest, ListConfigurationApplyHistoriesResponse> listConfigurationApplyHistoriesAsyncInvoker(
        ListConfigurationApplyHistoriesRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.listConfigurationApplyHistories, hcClient);
    }

    /**
     * 查询可应用的实例列表V3
     *
     * 查询可应用的实例列表V3
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListInstancesConfigurationsRequest 请求对象
     * @return CompletableFuture<ListInstancesConfigurationsResponse>
     */
    public CompletableFuture<ListInstancesConfigurationsResponse> listInstancesConfigurationsAsync(
        ListInstancesConfigurationsRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.listInstancesConfigurations);
    }

    /**
     * 查询可应用的实例列表V3
     *
     * 查询可应用的实例列表V3
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListInstancesConfigurationsRequest 请求对象
     * @return AsyncInvoker<ListInstancesConfigurationsRequest, ListInstancesConfigurationsResponse>
     */
    public AsyncInvoker<ListInstancesConfigurationsRequest, ListInstancesConfigurationsResponse> listInstancesConfigurationsAsyncInvoker(
        ListInstancesConfigurationsRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.listInstancesConfigurations, hcClient);
    }

    /**
     * 移动TMLOG文件
     *
     * 移动TMLOG文件
     * 将当前的TMLOG文件压缩移动到备份目录下
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request MoveTmlogFilesRequest 请求对象
     * @return CompletableFuture<MoveTmlogFilesResponse>
     */
    public CompletableFuture<MoveTmlogFilesResponse> moveTmlogFilesAsync(MoveTmlogFilesRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.moveTmlogFiles);
    }

    /**
     * 移动TMLOG文件
     *
     * 移动TMLOG文件
     * 将当前的TMLOG文件压缩移动到备份目录下
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request MoveTmlogFilesRequest 请求对象
     * @return AsyncInvoker<MoveTmlogFilesRequest, MoveTmlogFilesResponse>
     */
    public AsyncInvoker<MoveTmlogFilesRequest, MoveTmlogFilesResponse> moveTmlogFilesAsyncInvoker(
        MoveTmlogFilesRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.moveTmlogFiles, hcClient);
    }

    /**
     * 更新参数组V3
     *
     * 更新参数组V3
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ResetParameterGroupRequest 请求对象
     * @return CompletableFuture<ResetParameterGroupResponse>
     */
    public CompletableFuture<ResetParameterGroupResponse> resetParameterGroupAsync(ResetParameterGroupRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.resetParameterGroup);
    }

    /**
     * 更新参数组V3
     *
     * 更新参数组V3
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ResetParameterGroupRequest 请求对象
     * @return AsyncInvoker<ResetParameterGroupRequest, ResetParameterGroupResponse>
     */
    public AsyncInvoker<ResetParameterGroupRequest, ResetParameterGroupResponse> resetParameterGroupAsyncInvoker(
        ResetParameterGroupRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.resetParameterGroup, hcClient);
    }

    /**
     * 设置实例只读状态V3
     *
     * 设置实例只读状态V3
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetReadOnlyStatusRequest 请求对象
     * @return CompletableFuture<SetReadOnlyStatusResponse>
     */
    public CompletableFuture<SetReadOnlyStatusResponse> setReadOnlyStatusAsync(SetReadOnlyStatusRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.setReadOnlyStatus);
    }

    /**
     * 设置实例只读状态V3
     *
     * 设置实例只读状态V3
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request SetReadOnlyStatusRequest 请求对象
     * @return AsyncInvoker<SetReadOnlyStatusRequest, SetReadOnlyStatusResponse>
     */
    public AsyncInvoker<SetReadOnlyStatusRequest, SetReadOnlyStatusResponse> setReadOnlyStatusAsyncInvoker(
        SetReadOnlyStatusRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.setReadOnlyStatus, hcClient);
    }

    /**
     * 查询实例详情V3
     *
     * 查询实例详情V3
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowDdmDetailRequest 请求对象
     * @return CompletableFuture<ShowDdmDetailResponse>
     */
    public CompletableFuture<ShowDdmDetailResponse> showDdmDetailAsync(ShowDdmDetailRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.showDdmDetail);
    }

    /**
     * 查询实例详情V3
     *
     * 查询实例详情V3
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowDdmDetailRequest 请求对象
     * @return AsyncInvoker<ShowDdmDetailRequest, ShowDdmDetailResponse>
     */
    public AsyncInvoker<ShowDdmDetailRequest, ShowDdmDetailResponse> showDdmDetailAsyncInvoker(
        ShowDdmDetailRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.showDdmDetail, hcClient);
    }

    /**
     * 查询TMLOG信息
     *
     * 查询TMLOG信息
     * TMLOG记录XA事务信息，用以支持事务恢复
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowTmlogInfosRequest 请求对象
     * @return CompletableFuture<ShowTmlogInfosResponse>
     */
    public CompletableFuture<ShowTmlogInfosResponse> showTmlogInfosAsync(ShowTmlogInfosRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.showTmlogInfos);
    }

    /**
     * 查询TMLOG信息
     *
     * 查询TMLOG信息
     * TMLOG记录XA事务信息，用以支持事务恢复
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowTmlogInfosRequest 请求对象
     * @return AsyncInvoker<ShowTmlogInfosRequest, ShowTmlogInfosResponse>
     */
    public AsyncInvoker<ShowTmlogInfosRequest, ShowTmlogInfosResponse> showTmlogInfosAsyncInvoker(
        ShowTmlogInfosRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.showTmlogInfos, hcClient);
    }

    /**
     * 批量设置读策略V3
     *
     * 批量设置读策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchModifyReadWriteStrategyRequest 请求对象
     * @return CompletableFuture<BatchModifyReadWriteStrategyResponse>
     */
    public CompletableFuture<BatchModifyReadWriteStrategyResponse> batchModifyReadWriteStrategyAsync(
        BatchModifyReadWriteStrategyRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.batchModifyReadWriteStrategy);
    }

    /**
     * 批量设置读策略V3
     *
     * 批量设置读策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchModifyReadWriteStrategyRequest 请求对象
     * @return AsyncInvoker<BatchModifyReadWriteStrategyRequest, BatchModifyReadWriteStrategyResponse>
     */
    public AsyncInvoker<BatchModifyReadWriteStrategyRequest, BatchModifyReadWriteStrategyResponse> batchModifyReadWriteStrategyAsyncInvoker(
        BatchModifyReadWriteStrategyRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.batchModifyReadWriteStrategy, hcClient);
    }

    /**
     * 更换关联数据节点V3
     *
     * 更换关联数据节点V3
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ChangeRelatedDnsRequest 请求对象
     * @return CompletableFuture<ChangeRelatedDnsResponse>
     */
    public CompletableFuture<ChangeRelatedDnsResponse> changeRelatedDnsAsync(ChangeRelatedDnsRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.changeRelatedDns);
    }

    /**
     * 更换关联数据节点V3
     *
     * 更换关联数据节点V3
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ChangeRelatedDnsRequest 请求对象
     * @return AsyncInvoker<ChangeRelatedDnsRequest, ChangeRelatedDnsResponse>
     */
    public AsyncInvoker<ChangeRelatedDnsRequest, ChangeRelatedDnsResponse> changeRelatedDnsAsyncInvoker(
        ChangeRelatedDnsRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.changeRelatedDns, hcClient);
    }

    /**
     * 修改sql黑名单
     *
     * 修改sql黑名单V3
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ModifySqlBlackListRequest 请求对象
     * @return CompletableFuture<ModifySqlBlackListResponse>
     */
    public CompletableFuture<ModifySqlBlackListResponse> modifySqlBlackListAsync(ModifySqlBlackListRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.modifySqlBlackList);
    }

    /**
     * 修改sql黑名单
     *
     * 修改sql黑名单V3
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ModifySqlBlackListRequest 请求对象
     * @return AsyncInvoker<ModifySqlBlackListRequest, ModifySqlBlackListResponse>
     */
    public AsyncInvoker<ModifySqlBlackListRequest, ModifySqlBlackListResponse> modifySqlBlackListAsyncInvoker(
        ModifySqlBlackListRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.modifySqlBlackList, hcClient);
    }

    /**
     * 查询sql黑名单V3
     *
     * 查询sql黑名单
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSqlBlackRequest 请求对象
     * @return CompletableFuture<ListSqlBlackResponse>
     */
    public CompletableFuture<ListSqlBlackResponse> listSqlBlackAsync(ListSqlBlackRequest request) {
        return hcClient.asyncInvokeHttp(request, DdmMeta.listSqlBlack);
    }

    /**
     * 查询sql黑名单V3
     *
     * 查询sql黑名单
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSqlBlackRequest 请求对象
     * @return AsyncInvoker<ListSqlBlackRequest, ListSqlBlackResponse>
     */
    public AsyncInvoker<ListSqlBlackRequest, ListSqlBlackResponse> listSqlBlackAsyncInvoker(
        ListSqlBlackRequest request) {
        return new AsyncInvoker<>(request, DdmMeta.listSqlBlack, hcClient);
    }

}
