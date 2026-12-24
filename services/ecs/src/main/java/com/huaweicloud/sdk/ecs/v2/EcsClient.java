package com.huaweicloud.sdk.ecs.v2;

import com.huaweicloud.sdk.core.ClientBuilder;
import com.huaweicloud.sdk.core.HcClient;
import com.huaweicloud.sdk.core.invoker.SyncInvoker;
import com.huaweicloud.sdk.ecs.v2.model.AcceptScheduledEventRequest;
import com.huaweicloud.sdk.ecs.v2.model.AcceptScheduledEventResponse;
import com.huaweicloud.sdk.ecs.v2.model.AddServerGroupMemberRequest;
import com.huaweicloud.sdk.ecs.v2.model.AddServerGroupMemberResponse;
import com.huaweicloud.sdk.ecs.v2.model.AssociateServerVirtualIpRequest;
import com.huaweicloud.sdk.ecs.v2.model.AssociateServerVirtualIpResponse;
import com.huaweicloud.sdk.ecs.v2.model.AttachServerVolumeRequest;
import com.huaweicloud.sdk.ecs.v2.model.AttachServerVolumeResponse;
import com.huaweicloud.sdk.ecs.v2.model.BatchAddServerGroupMemberRequest;
import com.huaweicloud.sdk.ecs.v2.model.BatchAddServerGroupMemberResponse;
import com.huaweicloud.sdk.ecs.v2.model.BatchAddServerNicsRequest;
import com.huaweicloud.sdk.ecs.v2.model.BatchAddServerNicsResponse;
import com.huaweicloud.sdk.ecs.v2.model.BatchAttachSharableVolumesRequest;
import com.huaweicloud.sdk.ecs.v2.model.BatchAttachSharableVolumesResponse;
import com.huaweicloud.sdk.ecs.v2.model.BatchCreateServerTagsRequest;
import com.huaweicloud.sdk.ecs.v2.model.BatchCreateServerTagsResponse;
import com.huaweicloud.sdk.ecs.v2.model.BatchDeleteServerGroupMemberRequest;
import com.huaweicloud.sdk.ecs.v2.model.BatchDeleteServerGroupMemberResponse;
import com.huaweicloud.sdk.ecs.v2.model.BatchDeleteServerNicsRequest;
import com.huaweicloud.sdk.ecs.v2.model.BatchDeleteServerNicsResponse;
import com.huaweicloud.sdk.ecs.v2.model.BatchDeleteServerTagsRequest;
import com.huaweicloud.sdk.ecs.v2.model.BatchDeleteServerTagsResponse;
import com.huaweicloud.sdk.ecs.v2.model.BatchDetachVolumesRequest;
import com.huaweicloud.sdk.ecs.v2.model.BatchDetachVolumesResponse;
import com.huaweicloud.sdk.ecs.v2.model.BatchRebootServersRequest;
import com.huaweicloud.sdk.ecs.v2.model.BatchRebootServersResponse;
import com.huaweicloud.sdk.ecs.v2.model.BatchResetServersPasswordRequest;
import com.huaweicloud.sdk.ecs.v2.model.BatchResetServersPasswordResponse;
import com.huaweicloud.sdk.ecs.v2.model.BatchResizeServersRequest;
import com.huaweicloud.sdk.ecs.v2.model.BatchResizeServersResponse;
import com.huaweicloud.sdk.ecs.v2.model.BatchStartServersRequest;
import com.huaweicloud.sdk.ecs.v2.model.BatchStartServersResponse;
import com.huaweicloud.sdk.ecs.v2.model.BatchStopServersRequest;
import com.huaweicloud.sdk.ecs.v2.model.BatchStopServersResponse;
import com.huaweicloud.sdk.ecs.v2.model.BatchUpdateServersNameRequest;
import com.huaweicloud.sdk.ecs.v2.model.BatchUpdateServersNameResponse;
import com.huaweicloud.sdk.ecs.v2.model.CancelScheduledEventRequest;
import com.huaweicloud.sdk.ecs.v2.model.CancelScheduledEventResponse;
import com.huaweicloud.sdk.ecs.v2.model.ChangeServerChargeModeRequest;
import com.huaweicloud.sdk.ecs.v2.model.ChangeServerChargeModeResponse;
import com.huaweicloud.sdk.ecs.v2.model.ChangeServerNetworkInterfaceRequest;
import com.huaweicloud.sdk.ecs.v2.model.ChangeServerNetworkInterfaceResponse;
import com.huaweicloud.sdk.ecs.v2.model.ChangeServerOsWithCloudInitRequest;
import com.huaweicloud.sdk.ecs.v2.model.ChangeServerOsWithCloudInitResponse;
import com.huaweicloud.sdk.ecs.v2.model.ChangeServerOsWithoutCloudInitRequest;
import com.huaweicloud.sdk.ecs.v2.model.ChangeServerOsWithoutCloudInitResponse;
import com.huaweicloud.sdk.ecs.v2.model.ChangeVpcRequest;
import com.huaweicloud.sdk.ecs.v2.model.ChangeVpcResponse;
import com.huaweicloud.sdk.ecs.v2.model.CreateLaunchTemplateRequest;
import com.huaweicloud.sdk.ecs.v2.model.CreateLaunchTemplateResponse;
import com.huaweicloud.sdk.ecs.v2.model.CreateLaunchTemplateVersionRequest;
import com.huaweicloud.sdk.ecs.v2.model.CreateLaunchTemplateVersionResponse;
import com.huaweicloud.sdk.ecs.v2.model.CreatePostPaidServersRequest;
import com.huaweicloud.sdk.ecs.v2.model.CreatePostPaidServersResponse;
import com.huaweicloud.sdk.ecs.v2.model.CreateScheduledEventRequest;
import com.huaweicloud.sdk.ecs.v2.model.CreateScheduledEventResponse;
import com.huaweicloud.sdk.ecs.v2.model.CreateServerGroupRequest;
import com.huaweicloud.sdk.ecs.v2.model.CreateServerGroupResponse;
import com.huaweicloud.sdk.ecs.v2.model.CreateServersRequest;
import com.huaweicloud.sdk.ecs.v2.model.CreateServersResponse;
import com.huaweicloud.sdk.ecs.v2.model.DeleteLaunchTemplateVersionsRequest;
import com.huaweicloud.sdk.ecs.v2.model.DeleteLaunchTemplateVersionsResponse;
import com.huaweicloud.sdk.ecs.v2.model.DeleteLaunchTemplatesRequest;
import com.huaweicloud.sdk.ecs.v2.model.DeleteLaunchTemplatesResponse;
import com.huaweicloud.sdk.ecs.v2.model.DeleteRecycleBinServerRequest;
import com.huaweicloud.sdk.ecs.v2.model.DeleteRecycleBinServerResponse;
import com.huaweicloud.sdk.ecs.v2.model.DeleteServerGroupMemberRequest;
import com.huaweicloud.sdk.ecs.v2.model.DeleteServerGroupMemberResponse;
import com.huaweicloud.sdk.ecs.v2.model.DeleteServerGroupRequest;
import com.huaweicloud.sdk.ecs.v2.model.DeleteServerGroupResponse;
import com.huaweicloud.sdk.ecs.v2.model.DeleteServerMetadataRequest;
import com.huaweicloud.sdk.ecs.v2.model.DeleteServerMetadataResponse;
import com.huaweicloud.sdk.ecs.v2.model.DeleteServerPasswordRequest;
import com.huaweicloud.sdk.ecs.v2.model.DeleteServerPasswordResponse;
import com.huaweicloud.sdk.ecs.v2.model.DeleteServersRequest;
import com.huaweicloud.sdk.ecs.v2.model.DeleteServersResponse;
import com.huaweicloud.sdk.ecs.v2.model.DetachServerVolumeRequest;
import com.huaweicloud.sdk.ecs.v2.model.DetachServerVolumeResponse;
import com.huaweicloud.sdk.ecs.v2.model.DisassociateServerVirtualIpRequest;
import com.huaweicloud.sdk.ecs.v2.model.DisassociateServerVirtualIpResponse;
import com.huaweicloud.sdk.ecs.v2.model.ExecuteServerDumpRequest;
import com.huaweicloud.sdk.ecs.v2.model.ExecuteServerDumpResponse;
import com.huaweicloud.sdk.ecs.v2.model.ExecuteServerRedeployRequest;
import com.huaweicloud.sdk.ecs.v2.model.ExecuteServerRedeployResponse;
import com.huaweicloud.sdk.ecs.v2.model.ListCloudServersRequest;
import com.huaweicloud.sdk.ecs.v2.model.ListCloudServersResponse;
import com.huaweicloud.sdk.ecs.v2.model.ListFlavorSellPoliciesRequest;
import com.huaweicloud.sdk.ecs.v2.model.ListFlavorSellPoliciesResponse;
import com.huaweicloud.sdk.ecs.v2.model.ListFlavorsRequest;
import com.huaweicloud.sdk.ecs.v2.model.ListFlavorsResponse;
import com.huaweicloud.sdk.ecs.v2.model.ListLaunchTemplateVersionsRequest;
import com.huaweicloud.sdk.ecs.v2.model.ListLaunchTemplateVersionsResponse;
import com.huaweicloud.sdk.ecs.v2.model.ListRecycleBinServersRequest;
import com.huaweicloud.sdk.ecs.v2.model.ListRecycleBinServersResponse;
import com.huaweicloud.sdk.ecs.v2.model.ListResizeFlavorsRequest;
import com.huaweicloud.sdk.ecs.v2.model.ListResizeFlavorsResponse;
import com.huaweicloud.sdk.ecs.v2.model.ListScheduledEventsRequest;
import com.huaweicloud.sdk.ecs.v2.model.ListScheduledEventsResponse;
import com.huaweicloud.sdk.ecs.v2.model.ListServerAzInfoRequest;
import com.huaweicloud.sdk.ecs.v2.model.ListServerAzInfoResponse;
import com.huaweicloud.sdk.ecs.v2.model.ListServerBlockDevicesRequest;
import com.huaweicloud.sdk.ecs.v2.model.ListServerBlockDevicesResponse;
import com.huaweicloud.sdk.ecs.v2.model.ListServerGroupsRequest;
import com.huaweicloud.sdk.ecs.v2.model.ListServerGroupsResponse;
import com.huaweicloud.sdk.ecs.v2.model.ListServerInterfacesRequest;
import com.huaweicloud.sdk.ecs.v2.model.ListServerInterfacesResponse;
import com.huaweicloud.sdk.ecs.v2.model.ListServerTagsRequest;
import com.huaweicloud.sdk.ecs.v2.model.ListServerTagsResponse;
import com.huaweicloud.sdk.ecs.v2.model.ListServerVolumeAttachmentsRequest;
import com.huaweicloud.sdk.ecs.v2.model.ListServerVolumeAttachmentsResponse;
import com.huaweicloud.sdk.ecs.v2.model.ListServersByTagRequest;
import com.huaweicloud.sdk.ecs.v2.model.ListServersByTagResponse;
import com.huaweicloud.sdk.ecs.v2.model.ListServersDetailsRequest;
import com.huaweicloud.sdk.ecs.v2.model.ListServersDetailsResponse;
import com.huaweicloud.sdk.ecs.v2.model.ListTemplatesRequest;
import com.huaweicloud.sdk.ecs.v2.model.ListTemplatesResponse;
import com.huaweicloud.sdk.ecs.v2.model.MigrateServerRequest;
import com.huaweicloud.sdk.ecs.v2.model.MigrateServerResponse;
import com.huaweicloud.sdk.ecs.v2.model.NovaAssociateSecurityGroupRequest;
import com.huaweicloud.sdk.ecs.v2.model.NovaAssociateSecurityGroupResponse;
import com.huaweicloud.sdk.ecs.v2.model.NovaAttachInterfaceRequest;
import com.huaweicloud.sdk.ecs.v2.model.NovaAttachInterfaceResponse;
import com.huaweicloud.sdk.ecs.v2.model.NovaCreateKeypairRequest;
import com.huaweicloud.sdk.ecs.v2.model.NovaCreateKeypairResponse;
import com.huaweicloud.sdk.ecs.v2.model.NovaCreateServersRequest;
import com.huaweicloud.sdk.ecs.v2.model.NovaCreateServersResponse;
import com.huaweicloud.sdk.ecs.v2.model.NovaDeleteKeypairRequest;
import com.huaweicloud.sdk.ecs.v2.model.NovaDeleteKeypairResponse;
import com.huaweicloud.sdk.ecs.v2.model.NovaDeleteServerRequest;
import com.huaweicloud.sdk.ecs.v2.model.NovaDeleteServerResponse;
import com.huaweicloud.sdk.ecs.v2.model.NovaDisassociateSecurityGroupRequest;
import com.huaweicloud.sdk.ecs.v2.model.NovaDisassociateSecurityGroupResponse;
import com.huaweicloud.sdk.ecs.v2.model.NovaListAvailabilityZonesRequest;
import com.huaweicloud.sdk.ecs.v2.model.NovaListAvailabilityZonesResponse;
import com.huaweicloud.sdk.ecs.v2.model.NovaListKeypairsRequest;
import com.huaweicloud.sdk.ecs.v2.model.NovaListKeypairsResponse;
import com.huaweicloud.sdk.ecs.v2.model.NovaListServerSecurityGroupsRequest;
import com.huaweicloud.sdk.ecs.v2.model.NovaListServerSecurityGroupsResponse;
import com.huaweicloud.sdk.ecs.v2.model.NovaListServersDetailsRequest;
import com.huaweicloud.sdk.ecs.v2.model.NovaListServersDetailsResponse;
import com.huaweicloud.sdk.ecs.v2.model.NovaListServersRequest;
import com.huaweicloud.sdk.ecs.v2.model.NovaListServersResponse;
import com.huaweicloud.sdk.ecs.v2.model.NovaListVersionsRequest;
import com.huaweicloud.sdk.ecs.v2.model.NovaListVersionsResponse;
import com.huaweicloud.sdk.ecs.v2.model.NovaShowFlavorExtraSpecsRequest;
import com.huaweicloud.sdk.ecs.v2.model.NovaShowFlavorExtraSpecsResponse;
import com.huaweicloud.sdk.ecs.v2.model.NovaShowKeypairRequest;
import com.huaweicloud.sdk.ecs.v2.model.NovaShowKeypairResponse;
import com.huaweicloud.sdk.ecs.v2.model.NovaShowServerInterfaceRequest;
import com.huaweicloud.sdk.ecs.v2.model.NovaShowServerInterfaceResponse;
import com.huaweicloud.sdk.ecs.v2.model.NovaShowServerRequest;
import com.huaweicloud.sdk.ecs.v2.model.NovaShowServerResponse;
import com.huaweicloud.sdk.ecs.v2.model.NovaShowVersionRequest;
import com.huaweicloud.sdk.ecs.v2.model.NovaShowVersionResponse;
import com.huaweicloud.sdk.ecs.v2.model.RegisterServerMonitorRequest;
import com.huaweicloud.sdk.ecs.v2.model.RegisterServerMonitorResponse;
import com.huaweicloud.sdk.ecs.v2.model.ReinstallServerWithCloudInitRequest;
import com.huaweicloud.sdk.ecs.v2.model.ReinstallServerWithCloudInitResponse;
import com.huaweicloud.sdk.ecs.v2.model.ReinstallServerWithoutCloudInitRequest;
import com.huaweicloud.sdk.ecs.v2.model.ReinstallServerWithoutCloudInitResponse;
import com.huaweicloud.sdk.ecs.v2.model.ResetServerPasswordRequest;
import com.huaweicloud.sdk.ecs.v2.model.ResetServerPasswordResponse;
import com.huaweicloud.sdk.ecs.v2.model.ResizePostPaidServerRequest;
import com.huaweicloud.sdk.ecs.v2.model.ResizePostPaidServerResponse;
import com.huaweicloud.sdk.ecs.v2.model.ResizeServerRequest;
import com.huaweicloud.sdk.ecs.v2.model.ResizeServerResponse;
import com.huaweicloud.sdk.ecs.v2.model.RevertRecycleBinServerRequest;
import com.huaweicloud.sdk.ecs.v2.model.RevertRecycleBinServerResponse;
import com.huaweicloud.sdk.ecs.v2.model.ShowAppendableVolumeQuotaRequest;
import com.huaweicloud.sdk.ecs.v2.model.ShowAppendableVolumeQuotaResponse;
import com.huaweicloud.sdk.ecs.v2.model.ShowFlavorCapacityRequest;
import com.huaweicloud.sdk.ecs.v2.model.ShowFlavorCapacityResponse;
import com.huaweicloud.sdk.ecs.v2.model.ShowJobRequest;
import com.huaweicloud.sdk.ecs.v2.model.ShowJobResponse;
import com.huaweicloud.sdk.ecs.v2.model.ShowMetadataOptionsRequest;
import com.huaweicloud.sdk.ecs.v2.model.ShowMetadataOptionsResponse;
import com.huaweicloud.sdk.ecs.v2.model.ShowRecycleBinRequest;
import com.huaweicloud.sdk.ecs.v2.model.ShowRecycleBinResponse;
import com.huaweicloud.sdk.ecs.v2.model.ShowResetPasswordFlagRequest;
import com.huaweicloud.sdk.ecs.v2.model.ShowResetPasswordFlagResponse;
import com.huaweicloud.sdk.ecs.v2.model.ShowSerialConsoleActionsRequest;
import com.huaweicloud.sdk.ecs.v2.model.ShowSerialConsoleActionsResponse;
import com.huaweicloud.sdk.ecs.v2.model.ShowServerAttachableNicNumRequest;
import com.huaweicloud.sdk.ecs.v2.model.ShowServerAttachableNicNumResponse;
import com.huaweicloud.sdk.ecs.v2.model.ShowServerBlockDeviceRequest;
import com.huaweicloud.sdk.ecs.v2.model.ShowServerBlockDeviceResponse;
import com.huaweicloud.sdk.ecs.v2.model.ShowServerConsoleOutputRequest;
import com.huaweicloud.sdk.ecs.v2.model.ShowServerConsoleOutputResponse;
import com.huaweicloud.sdk.ecs.v2.model.ShowServerGroupRequest;
import com.huaweicloud.sdk.ecs.v2.model.ShowServerGroupResponse;
import com.huaweicloud.sdk.ecs.v2.model.ShowServerLimitsRequest;
import com.huaweicloud.sdk.ecs.v2.model.ShowServerLimitsResponse;
import com.huaweicloud.sdk.ecs.v2.model.ShowServerPasswordRequest;
import com.huaweicloud.sdk.ecs.v2.model.ShowServerPasswordResponse;
import com.huaweicloud.sdk.ecs.v2.model.ShowServerRemoteConsoleRequest;
import com.huaweicloud.sdk.ecs.v2.model.ShowServerRemoteConsoleResponse;
import com.huaweicloud.sdk.ecs.v2.model.ShowServerRequest;
import com.huaweicloud.sdk.ecs.v2.model.ShowServerResponse;
import com.huaweicloud.sdk.ecs.v2.model.ShowServerTagsRequest;
import com.huaweicloud.sdk.ecs.v2.model.ShowServerTagsResponse;
import com.huaweicloud.sdk.ecs.v2.model.UpdateLaunchTemplateDefaultVersionRequest;
import com.huaweicloud.sdk.ecs.v2.model.UpdateLaunchTemplateDefaultVersionResponse;
import com.huaweicloud.sdk.ecs.v2.model.UpdateMetadataOptionsRequest;
import com.huaweicloud.sdk.ecs.v2.model.UpdateMetadataOptionsResponse;
import com.huaweicloud.sdk.ecs.v2.model.UpdateRecycleBinPolicyRequest;
import com.huaweicloud.sdk.ecs.v2.model.UpdateRecycleBinPolicyResponse;
import com.huaweicloud.sdk.ecs.v2.model.UpdateRecycleBinRequest;
import com.huaweicloud.sdk.ecs.v2.model.UpdateRecycleBinResponse;
import com.huaweicloud.sdk.ecs.v2.model.UpdateScheduledEventRequest;
import com.huaweicloud.sdk.ecs.v2.model.UpdateScheduledEventResponse;
import com.huaweicloud.sdk.ecs.v2.model.UpdateSerialConsoleOptionsRequest;
import com.huaweicloud.sdk.ecs.v2.model.UpdateSerialConsoleOptionsResponse;
import com.huaweicloud.sdk.ecs.v2.model.UpdateServerAutoTerminateTimeRequest;
import com.huaweicloud.sdk.ecs.v2.model.UpdateServerAutoTerminateTimeResponse;
import com.huaweicloud.sdk.ecs.v2.model.UpdateServerBlockDeviceRequest;
import com.huaweicloud.sdk.ecs.v2.model.UpdateServerBlockDeviceResponse;
import com.huaweicloud.sdk.ecs.v2.model.UpdateServerInterfaceRequest;
import com.huaweicloud.sdk.ecs.v2.model.UpdateServerInterfaceResponse;
import com.huaweicloud.sdk.ecs.v2.model.UpdateServerMetadataRequest;
import com.huaweicloud.sdk.ecs.v2.model.UpdateServerMetadataResponse;
import com.huaweicloud.sdk.ecs.v2.model.UpdateServerRequest;
import com.huaweicloud.sdk.ecs.v2.model.UpdateServerResponse;

public class EcsClient {

    protected HcClient hcClient;

    public EcsClient(HcClient hcClient) {
        this.hcClient = hcClient;
    }

    public static ClientBuilder<EcsClient> newBuilder() {
        ClientBuilder<EcsClient> clientBuilder = new ClientBuilder<>(EcsClient::new);
        return clientBuilder;
    }

    /**
     * 接受并授权执行计划事件操作
     *
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AcceptScheduledEventRequest 请求对象
     * @return AcceptScheduledEventResponse
     */
    public AcceptScheduledEventResponse acceptScheduledEvent(AcceptScheduledEventRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.acceptScheduledEvent);
    }

    /**
     * 接受并授权执行计划事件操作
     *
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AcceptScheduledEventRequest 请求对象
     * @return SyncInvoker<AcceptScheduledEventRequest, AcceptScheduledEventResponse>
     */
    public SyncInvoker<AcceptScheduledEventRequest, AcceptScheduledEventResponse> acceptScheduledEventInvoker(
        AcceptScheduledEventRequest request) {
        return new SyncInvoker<>(request, EcsMeta.acceptScheduledEvent, hcClient);
    }

    /**
     * 添加云服务器组成员
     *
     * 将云服务器加入云服务器组。添加成功后，如果该云服务器组是反亲和性策略的，则该云服务器与云服务器组中的其他成员尽量分散地创建在不同主机上。如果该云服务器时故障域类型的，则该云服务器会拥有故障域属性。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AddServerGroupMemberRequest 请求对象
     * @return AddServerGroupMemberResponse
     */
    public AddServerGroupMemberResponse addServerGroupMember(AddServerGroupMemberRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.addServerGroupMember);
    }

    /**
     * 添加云服务器组成员
     *
     * 将云服务器加入云服务器组。添加成功后，如果该云服务器组是反亲和性策略的，则该云服务器与云服务器组中的其他成员尽量分散地创建在不同主机上。如果该云服务器时故障域类型的，则该云服务器会拥有故障域属性。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AddServerGroupMemberRequest 请求对象
     * @return SyncInvoker<AddServerGroupMemberRequest, AddServerGroupMemberResponse>
     */
    public SyncInvoker<AddServerGroupMemberRequest, AddServerGroupMemberResponse> addServerGroupMemberInvoker(
        AddServerGroupMemberRequest request) {
        return new SyncInvoker<>(request, EcsMeta.addServerGroupMember, hcClient);
    }

    /**
     * 云服务器网卡配置虚拟IP地址
     *
     * 虚拟IP地址用于为网卡提供第二个IP地址，同时支持与多个弹性云服务器的网卡绑定，从而实现多个弹性云服务器之间的高可用性。
     * 
     * 该接口用于给云服务器网卡配置虚拟IP地址：
     * 
     * - 当指定的IP地址是一个不存在的虚拟IP地址时，系统会创建该虚拟IP，并绑定至对应网卡。
     * 
     * - 当指定的IP地址是一个已经创建好的私有IP时，系统会将指定的网卡和虚拟IP绑定。如果该IP的device_owner为空，则仅支持VPC内二三层通信；如果该IP的device_owner为neutron:VIP_PORT，则支持VPC内二三层通信、VPC之间对等连接访问，以及弹性公网IP、VPN、云专线等Internet接入。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AssociateServerVirtualIpRequest 请求对象
     * @return AssociateServerVirtualIpResponse
     */
    @Deprecated
    public AssociateServerVirtualIpResponse associateServerVirtualIp(AssociateServerVirtualIpRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.associateServerVirtualIp);
    }

    /**
     * 云服务器网卡配置虚拟IP地址
     *
     * 虚拟IP地址用于为网卡提供第二个IP地址，同时支持与多个弹性云服务器的网卡绑定，从而实现多个弹性云服务器之间的高可用性。
     * 
     * 该接口用于给云服务器网卡配置虚拟IP地址：
     * 
     * - 当指定的IP地址是一个不存在的虚拟IP地址时，系统会创建该虚拟IP，并绑定至对应网卡。
     * 
     * - 当指定的IP地址是一个已经创建好的私有IP时，系统会将指定的网卡和虚拟IP绑定。如果该IP的device_owner为空，则仅支持VPC内二三层通信；如果该IP的device_owner为neutron:VIP_PORT，则支持VPC内二三层通信、VPC之间对等连接访问，以及弹性公网IP、VPN、云专线等Internet接入。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AssociateServerVirtualIpRequest 请求对象
     * @return SyncInvoker<AssociateServerVirtualIpRequest, AssociateServerVirtualIpResponse>
     */
    @Deprecated
    public SyncInvoker<AssociateServerVirtualIpRequest, AssociateServerVirtualIpResponse> associateServerVirtualIpInvoker(
        AssociateServerVirtualIpRequest request) {
        return new SyncInvoker<>(request, EcsMeta.associateServerVirtualIp, hcClient);
    }

    /**
     * 弹性云服务器挂载磁盘
     *
     * 把磁盘挂载到弹性云服务器上。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AttachServerVolumeRequest 请求对象
     * @return AttachServerVolumeResponse
     */
    public AttachServerVolumeResponse attachServerVolume(AttachServerVolumeRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.attachServerVolume);
    }

    /**
     * 弹性云服务器挂载磁盘
     *
     * 把磁盘挂载到弹性云服务器上。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AttachServerVolumeRequest 请求对象
     * @return SyncInvoker<AttachServerVolumeRequest, AttachServerVolumeResponse>
     */
    public SyncInvoker<AttachServerVolumeRequest, AttachServerVolumeResponse> attachServerVolumeInvoker(
        AttachServerVolumeRequest request) {
        return new SyncInvoker<>(request, EcsMeta.attachServerVolume, hcClient);
    }

    /**
     * 云服务器组批量添加成员
     *
     * 将云服务器加入云服务器组。添加成功后，该云服务器与云服务器组中的其他成员尽量分散地创建在不同主机上。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchAddServerGroupMemberRequest 请求对象
     * @return BatchAddServerGroupMemberResponse
     */
    @Deprecated
    public BatchAddServerGroupMemberResponse batchAddServerGroupMember(BatchAddServerGroupMemberRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.batchAddServerGroupMember);
    }

    /**
     * 云服务器组批量添加成员
     *
     * 将云服务器加入云服务器组。添加成功后，该云服务器与云服务器组中的其他成员尽量分散地创建在不同主机上。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchAddServerGroupMemberRequest 请求对象
     * @return SyncInvoker<BatchAddServerGroupMemberRequest, BatchAddServerGroupMemberResponse>
     */
    @Deprecated
    public SyncInvoker<BatchAddServerGroupMemberRequest, BatchAddServerGroupMemberResponse> batchAddServerGroupMemberInvoker(
        BatchAddServerGroupMemberRequest request) {
        return new SyncInvoker<>(request, EcsMeta.batchAddServerGroupMember, hcClient);
    }

    /**
     * 批量添加云服务器网卡
     *
     * 给云服务器添加一张或多张网卡。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchAddServerNicsRequest 请求对象
     * @return BatchAddServerNicsResponse
     */
    public BatchAddServerNicsResponse batchAddServerNics(BatchAddServerNicsRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.batchAddServerNics);
    }

    /**
     * 批量添加云服务器网卡
     *
     * 给云服务器添加一张或多张网卡。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchAddServerNicsRequest 请求对象
     * @return SyncInvoker<BatchAddServerNicsRequest, BatchAddServerNicsResponse>
     */
    public SyncInvoker<BatchAddServerNicsRequest, BatchAddServerNicsResponse> batchAddServerNicsInvoker(
        BatchAddServerNicsRequest request) {
        return new SyncInvoker<>(request, EcsMeta.batchAddServerNics, hcClient);
    }

    /**
     * 批量挂载指定共享盘
     *
     * 将指定的共享磁盘一次性挂载到多个弹性云服务器，实现批量挂载。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchAttachSharableVolumesRequest 请求对象
     * @return BatchAttachSharableVolumesResponse
     */
    public BatchAttachSharableVolumesResponse batchAttachSharableVolumes(BatchAttachSharableVolumesRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.batchAttachSharableVolumes);
    }

    /**
     * 批量挂载指定共享盘
     *
     * 将指定的共享磁盘一次性挂载到多个弹性云服务器，实现批量挂载。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchAttachSharableVolumesRequest 请求对象
     * @return SyncInvoker<BatchAttachSharableVolumesRequest, BatchAttachSharableVolumesResponse>
     */
    public SyncInvoker<BatchAttachSharableVolumesRequest, BatchAttachSharableVolumesResponse> batchAttachSharableVolumesInvoker(
        BatchAttachSharableVolumesRequest request) {
        return new SyncInvoker<>(request, EcsMeta.batchAttachSharableVolumes, hcClient);
    }

    /**
     * 批量添加云服务器标签
     *
     * - 为指定云服务器批量添加标签。
     * 
     * - 标签管理服务TMS使用该接口批量管理云服务器的标签。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchCreateServerTagsRequest 请求对象
     * @return BatchCreateServerTagsResponse
     */
    public BatchCreateServerTagsResponse batchCreateServerTags(BatchCreateServerTagsRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.batchCreateServerTags);
    }

    /**
     * 批量添加云服务器标签
     *
     * - 为指定云服务器批量添加标签。
     * 
     * - 标签管理服务TMS使用该接口批量管理云服务器的标签。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchCreateServerTagsRequest 请求对象
     * @return SyncInvoker<BatchCreateServerTagsRequest, BatchCreateServerTagsResponse>
     */
    public SyncInvoker<BatchCreateServerTagsRequest, BatchCreateServerTagsResponse> batchCreateServerTagsInvoker(
        BatchCreateServerTagsRequest request) {
        return new SyncInvoker<>(request, EcsMeta.batchCreateServerTags, hcClient);
    }

    /**
     * 云服务器组批量删除成员
     *
     * 将弹性云服务器移出云服务器组。移出后，该云服务器与云服务器组中的成员不再遵从反亲和策略。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchDeleteServerGroupMemberRequest 请求对象
     * @return BatchDeleteServerGroupMemberResponse
     */
    @Deprecated
    public BatchDeleteServerGroupMemberResponse batchDeleteServerGroupMember(
        BatchDeleteServerGroupMemberRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.batchDeleteServerGroupMember);
    }

    /**
     * 云服务器组批量删除成员
     *
     * 将弹性云服务器移出云服务器组。移出后，该云服务器与云服务器组中的成员不再遵从反亲和策略。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchDeleteServerGroupMemberRequest 请求对象
     * @return SyncInvoker<BatchDeleteServerGroupMemberRequest, BatchDeleteServerGroupMemberResponse>
     */
    @Deprecated
    public SyncInvoker<BatchDeleteServerGroupMemberRequest, BatchDeleteServerGroupMemberResponse> batchDeleteServerGroupMemberInvoker(
        BatchDeleteServerGroupMemberRequest request) {
        return new SyncInvoker<>(request, EcsMeta.batchDeleteServerGroupMember, hcClient);
    }

    /**
     * 批量删除云服务器网卡
     *
     * 卸载并删除云服务器中的一张或多张网卡。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchDeleteServerNicsRequest 请求对象
     * @return BatchDeleteServerNicsResponse
     */
    public BatchDeleteServerNicsResponse batchDeleteServerNics(BatchDeleteServerNicsRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.batchDeleteServerNics);
    }

    /**
     * 批量删除云服务器网卡
     *
     * 卸载并删除云服务器中的一张或多张网卡。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchDeleteServerNicsRequest 请求对象
     * @return SyncInvoker<BatchDeleteServerNicsRequest, BatchDeleteServerNicsResponse>
     */
    public SyncInvoker<BatchDeleteServerNicsRequest, BatchDeleteServerNicsResponse> batchDeleteServerNicsInvoker(
        BatchDeleteServerNicsRequest request) {
        return new SyncInvoker<>(request, EcsMeta.batchDeleteServerNics, hcClient);
    }

    /**
     * 批量删除云服务器标签
     *
     * - 为指定云服务器批量删除标签。
     * 
     * - 标签管理服务TMS使用该接口批量管理云服务器的标签。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchDeleteServerTagsRequest 请求对象
     * @return BatchDeleteServerTagsResponse
     */
    public BatchDeleteServerTagsResponse batchDeleteServerTags(BatchDeleteServerTagsRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.batchDeleteServerTags);
    }

    /**
     * 批量删除云服务器标签
     *
     * - 为指定云服务器批量删除标签。
     * 
     * - 标签管理服务TMS使用该接口批量管理云服务器的标签。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchDeleteServerTagsRequest 请求对象
     * @return SyncInvoker<BatchDeleteServerTagsRequest, BatchDeleteServerTagsResponse>
     */
    public SyncInvoker<BatchDeleteServerTagsRequest, BatchDeleteServerTagsResponse> batchDeleteServerTagsInvoker(
        BatchDeleteServerTagsRequest request) {
        return new SyncInvoker<>(request, EcsMeta.batchDeleteServerTags, hcClient);
    }

    /**
     * 批量卸载指定共享盘
     *
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchDetachVolumesRequest 请求对象
     * @return BatchDetachVolumesResponse
     */
    public BatchDetachVolumesResponse batchDetachVolumes(BatchDetachVolumesRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.batchDetachVolumes);
    }

    /**
     * 批量卸载指定共享盘
     *
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchDetachVolumesRequest 请求对象
     * @return SyncInvoker<BatchDetachVolumesRequest, BatchDetachVolumesResponse>
     */
    public SyncInvoker<BatchDetachVolumesRequest, BatchDetachVolumesResponse> batchDetachVolumesInvoker(
        BatchDetachVolumesRequest request) {
        return new SyncInvoker<>(request, EcsMeta.batchDetachVolumes, hcClient);
    }

    /**
     * 批量重启云服务器
     *
     * 根据给定的云服务器ID列表，批量重启云服务器，一次最多可以重启1000台。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchRebootServersRequest 请求对象
     * @return BatchRebootServersResponse
     */
    public BatchRebootServersResponse batchRebootServers(BatchRebootServersRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.batchRebootServers);
    }

    /**
     * 批量重启云服务器
     *
     * 根据给定的云服务器ID列表，批量重启云服务器，一次最多可以重启1000台。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchRebootServersRequest 请求对象
     * @return SyncInvoker<BatchRebootServersRequest, BatchRebootServersResponse>
     */
    public SyncInvoker<BatchRebootServersRequest, BatchRebootServersResponse> batchRebootServersInvoker(
        BatchRebootServersRequest request) {
        return new SyncInvoker<>(request, EcsMeta.batchRebootServers, hcClient);
    }

    /**
     * 批量重置弹性云服务器密码
     *
     * 批量重置弹性云服务器管理帐号（root用户或Administrator用户）的密码。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchResetServersPasswordRequest 请求对象
     * @return BatchResetServersPasswordResponse
     */
    public BatchResetServersPasswordResponse batchResetServersPassword(BatchResetServersPasswordRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.batchResetServersPassword);
    }

    /**
     * 批量重置弹性云服务器密码
     *
     * 批量重置弹性云服务器管理帐号（root用户或Administrator用户）的密码。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchResetServersPasswordRequest 请求对象
     * @return SyncInvoker<BatchResetServersPasswordRequest, BatchResetServersPasswordResponse>
     */
    public SyncInvoker<BatchResetServersPasswordRequest, BatchResetServersPasswordResponse> batchResetServersPasswordInvoker(
        BatchResetServersPasswordRequest request) {
        return new SyncInvoker<>(request, EcsMeta.batchResetServersPassword, hcClient);
    }

    /**
     * 批量变更云服务器规格
     *
     * 批量变更云服务器规格
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchResizeServersRequest 请求对象
     * @return BatchResizeServersResponse
     */
    public BatchResizeServersResponse batchResizeServers(BatchResizeServersRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.batchResizeServers);
    }

    /**
     * 批量变更云服务器规格
     *
     * 批量变更云服务器规格
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchResizeServersRequest 请求对象
     * @return SyncInvoker<BatchResizeServersRequest, BatchResizeServersResponse>
     */
    public SyncInvoker<BatchResizeServersRequest, BatchResizeServersResponse> batchResizeServersInvoker(
        BatchResizeServersRequest request) {
        return new SyncInvoker<>(request, EcsMeta.batchResizeServers, hcClient);
    }

    /**
     * 批量启动云服务器
     *
     * 根据给定的云服务器ID列表，批量启动云服务器，一次最多可以启动1000台。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchStartServersRequest 请求对象
     * @return BatchStartServersResponse
     */
    public BatchStartServersResponse batchStartServers(BatchStartServersRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.batchStartServers);
    }

    /**
     * 批量启动云服务器
     *
     * 根据给定的云服务器ID列表，批量启动云服务器，一次最多可以启动1000台。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchStartServersRequest 请求对象
     * @return SyncInvoker<BatchStartServersRequest, BatchStartServersResponse>
     */
    public SyncInvoker<BatchStartServersRequest, BatchStartServersResponse> batchStartServersInvoker(
        BatchStartServersRequest request) {
        return new SyncInvoker<>(request, EcsMeta.batchStartServers, hcClient);
    }

    /**
     * 批量关闭云服务器
     *
     * 根据给定的云服务器ID列表，批量关闭云服务器，一次最多可以关闭1000台。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchStopServersRequest 请求对象
     * @return BatchStopServersResponse
     */
    public BatchStopServersResponse batchStopServers(BatchStopServersRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.batchStopServers);
    }

    /**
     * 批量关闭云服务器
     *
     * 根据给定的云服务器ID列表，批量关闭云服务器，一次最多可以关闭1000台。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchStopServersRequest 请求对象
     * @return SyncInvoker<BatchStopServersRequest, BatchStopServersResponse>
     */
    public SyncInvoker<BatchStopServersRequest, BatchStopServersResponse> batchStopServersInvoker(
        BatchStopServersRequest request) {
        return new SyncInvoker<>(request, EcsMeta.batchStopServers, hcClient);
    }

    /**
     * 批量修改弹性云服务器
     *
     * 批量修改弹性云服务器信息。
     * 当前仅支持批量修改云服务器名称，一次最多可以修改1000台。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchUpdateServersNameRequest 请求对象
     * @return BatchUpdateServersNameResponse
     */
    public BatchUpdateServersNameResponse batchUpdateServersName(BatchUpdateServersNameRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.batchUpdateServersName);
    }

    /**
     * 批量修改弹性云服务器
     *
     * 批量修改弹性云服务器信息。
     * 当前仅支持批量修改云服务器名称，一次最多可以修改1000台。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchUpdateServersNameRequest 请求对象
     * @return SyncInvoker<BatchUpdateServersNameRequest, BatchUpdateServersNameResponse>
     */
    public SyncInvoker<BatchUpdateServersNameRequest, BatchUpdateServersNameResponse> batchUpdateServersNameInvoker(
        BatchUpdateServersNameRequest request) {
        return new SyncInvoker<>(request, EcsMeta.batchUpdateServersName, hcClient);
    }

    /**
     * 取消计划事件操作
     *
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CancelScheduledEventRequest 请求对象
     * @return CancelScheduledEventResponse
     */
    public CancelScheduledEventResponse cancelScheduledEvent(CancelScheduledEventRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.cancelScheduledEvent);
    }

    /**
     * 取消计划事件操作
     *
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CancelScheduledEventRequest 请求对象
     * @return SyncInvoker<CancelScheduledEventRequest, CancelScheduledEventResponse>
     */
    public SyncInvoker<CancelScheduledEventRequest, CancelScheduledEventResponse> cancelScheduledEventInvoker(
        CancelScheduledEventRequest request) {
        return new SyncInvoker<>(request, EcsMeta.cancelScheduledEvent, hcClient);
    }

    /**
     * 更换云服务器计费模式
     *
     * 更换云服务器的计费模式
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ChangeServerChargeModeRequest 请求对象
     * @return ChangeServerChargeModeResponse
     */
    public ChangeServerChargeModeResponse changeServerChargeMode(ChangeServerChargeModeRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.changeServerChargeMode);
    }

    /**
     * 更换云服务器计费模式
     *
     * 更换云服务器的计费模式
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ChangeServerChargeModeRequest 请求对象
     * @return SyncInvoker<ChangeServerChargeModeRequest, ChangeServerChargeModeResponse>
     */
    public SyncInvoker<ChangeServerChargeModeRequest, ChangeServerChargeModeResponse> changeServerChargeModeInvoker(
        ChangeServerChargeModeRequest request) {
        return new SyncInvoker<>(request, EcsMeta.changeServerChargeMode, hcClient);
    }

    /**
     * 更新云服务器指定网卡属性
     *
     * 更新云服务器指定网卡属性，当前仅支持更新网卡IP。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ChangeServerNetworkInterfaceRequest 请求对象
     * @return ChangeServerNetworkInterfaceResponse
     */
    public ChangeServerNetworkInterfaceResponse changeServerNetworkInterface(
        ChangeServerNetworkInterfaceRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.changeServerNetworkInterface);
    }

    /**
     * 更新云服务器指定网卡属性
     *
     * 更新云服务器指定网卡属性，当前仅支持更新网卡IP。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ChangeServerNetworkInterfaceRequest 请求对象
     * @return SyncInvoker<ChangeServerNetworkInterfaceRequest, ChangeServerNetworkInterfaceResponse>
     */
    public SyncInvoker<ChangeServerNetworkInterfaceRequest, ChangeServerNetworkInterfaceResponse> changeServerNetworkInterfaceInvoker(
        ChangeServerNetworkInterfaceRequest request) {
        return new SyncInvoker<>(request, EcsMeta.changeServerNetworkInterface, hcClient);
    }

    /**
     * 切换弹性云服务器操作系统(安装Cloud init)
     *
     * 切换弹性云服务器操作系统。支持弹性云服务器数据盘不变的情况下，使用新镜像重装系统盘。
     * 
     * 调用该接口后，系统将卸载系统盘，然后使用新镜像重新创建系统盘，并挂载至弹性云服务器，实现切换操作系统功能。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ChangeServerOsWithCloudInitRequest 请求对象
     * @return ChangeServerOsWithCloudInitResponse
     */
    public ChangeServerOsWithCloudInitResponse changeServerOsWithCloudInit(ChangeServerOsWithCloudInitRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.changeServerOsWithCloudInit);
    }

    /**
     * 切换弹性云服务器操作系统(安装Cloud init)
     *
     * 切换弹性云服务器操作系统。支持弹性云服务器数据盘不变的情况下，使用新镜像重装系统盘。
     * 
     * 调用该接口后，系统将卸载系统盘，然后使用新镜像重新创建系统盘，并挂载至弹性云服务器，实现切换操作系统功能。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ChangeServerOsWithCloudInitRequest 请求对象
     * @return SyncInvoker<ChangeServerOsWithCloudInitRequest, ChangeServerOsWithCloudInitResponse>
     */
    public SyncInvoker<ChangeServerOsWithCloudInitRequest, ChangeServerOsWithCloudInitResponse> changeServerOsWithCloudInitInvoker(
        ChangeServerOsWithCloudInitRequest request) {
        return new SyncInvoker<>(request, EcsMeta.changeServerOsWithCloudInit, hcClient);
    }

    /**
     * 切换弹性云服务器操作系统(未安装Cloud init)
     *
     * 切换弹性云服务器操作系统。
     * 
     * 该接口支持未安装Cloud-init或Cloudbase-init的镜像使用。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ChangeServerOsWithoutCloudInitRequest 请求对象
     * @return ChangeServerOsWithoutCloudInitResponse
     */
    public ChangeServerOsWithoutCloudInitResponse changeServerOsWithoutCloudInit(
        ChangeServerOsWithoutCloudInitRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.changeServerOsWithoutCloudInit);
    }

    /**
     * 切换弹性云服务器操作系统(未安装Cloud init)
     *
     * 切换弹性云服务器操作系统。
     * 
     * 该接口支持未安装Cloud-init或Cloudbase-init的镜像使用。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ChangeServerOsWithoutCloudInitRequest 请求对象
     * @return SyncInvoker<ChangeServerOsWithoutCloudInitRequest, ChangeServerOsWithoutCloudInitResponse>
     */
    public SyncInvoker<ChangeServerOsWithoutCloudInitRequest, ChangeServerOsWithoutCloudInitResponse> changeServerOsWithoutCloudInitInvoker(
        ChangeServerOsWithoutCloudInitRequest request) {
        return new SyncInvoker<>(request, EcsMeta.changeServerOsWithoutCloudInit, hcClient);
    }

    /**
     * 云服务器切换虚拟私有云
     *
     * 云服务器切换虚拟私有云。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ChangeVpcRequest 请求对象
     * @return ChangeVpcResponse
     */
    public ChangeVpcResponse changeVpc(ChangeVpcRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.changeVpc);
    }

    /**
     * 云服务器切换虚拟私有云
     *
     * 云服务器切换虚拟私有云。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ChangeVpcRequest 请求对象
     * @return SyncInvoker<ChangeVpcRequest, ChangeVpcResponse>
     */
    public SyncInvoker<ChangeVpcRequest, ChangeVpcResponse> changeVpcInvoker(ChangeVpcRequest request) {
        return new SyncInvoker<>(request, EcsMeta.changeVpc, hcClient);
    }

    /**
     * 创建模板
     *
     * 创建启动模板。将创建一个全新的模板，并自动生成版本号为1的作为默认版本。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateLaunchTemplateRequest 请求对象
     * @return CreateLaunchTemplateResponse
     */
    public CreateLaunchTemplateResponse createLaunchTemplate(CreateLaunchTemplateRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.createLaunchTemplate);
    }

    /**
     * 创建模板
     *
     * 创建启动模板。将创建一个全新的模板，并自动生成版本号为1的作为默认版本。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateLaunchTemplateRequest 请求对象
     * @return SyncInvoker<CreateLaunchTemplateRequest, CreateLaunchTemplateResponse>
     */
    public SyncInvoker<CreateLaunchTemplateRequest, CreateLaunchTemplateResponse> createLaunchTemplateInvoker(
        CreateLaunchTemplateRequest request) {
        return new SyncInvoker<>(request, EcsMeta.createLaunchTemplate, hcClient);
    }

    /**
     * 创建模板版本
     *
     * 创建启动模板版本。将在指定的一个模板下创建一个全新的版本，版本号自动递增。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateLaunchTemplateVersionRequest 请求对象
     * @return CreateLaunchTemplateVersionResponse
     */
    public CreateLaunchTemplateVersionResponse createLaunchTemplateVersion(CreateLaunchTemplateVersionRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.createLaunchTemplateVersion);
    }

    /**
     * 创建模板版本
     *
     * 创建启动模板版本。将在指定的一个模板下创建一个全新的版本，版本号自动递增。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateLaunchTemplateVersionRequest 请求对象
     * @return SyncInvoker<CreateLaunchTemplateVersionRequest, CreateLaunchTemplateVersionResponse>
     */
    public SyncInvoker<CreateLaunchTemplateVersionRequest, CreateLaunchTemplateVersionResponse> createLaunchTemplateVersionInvoker(
        CreateLaunchTemplateVersionRequest request) {
        return new SyncInvoker<>(request, EcsMeta.createLaunchTemplateVersion, hcClient);
    }

    /**
     * 创建云服务器(按需)
     *
     * 创建一台或多台[按需付费](https://support.huaweicloud.com/productdesc-ecs/ecs_01_0065.html)方式的云服务器。
     * 
     * 弹性云服务器的登录鉴权方式包括两种：密钥对、密码。为安全起见，推荐使用密钥对方式。
     * 
     * - 密钥对
     * 密钥对指使用密钥对作为弹性云服务器的鉴权方式。
     * 接口调用方法：使用key_name字段，指定弹性云服务器登录时使用的密钥文件。
     * 
     * - 密码
     * 密码指使用设置初始密码方式作为弹性云服务器的鉴权方式，此时，您可以通过用户名密码方式登录弹性云服务器，Linux操作系统时为root用户的初始密码，Windows操作系统时为Administrator用户的初始密码。
     * 
     * 接口调用方法：使用adminPass字段，指定管理员帐号的初始登录密码。对于镜像已安装Cloud-init的Linux云服务器，如果需要使用密文密码，可以使用user_data字段进行密码注入。
     * 
     * &gt; 对于安装Cloud-init镜像的Linux云服务器云主机，若指定user_data字段，则adminPass字段无效。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreatePostPaidServersRequest 请求对象
     * @return CreatePostPaidServersResponse
     */
    public CreatePostPaidServersResponse createPostPaidServers(CreatePostPaidServersRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.createPostPaidServers);
    }

    /**
     * 创建云服务器(按需)
     *
     * 创建一台或多台[按需付费](https://support.huaweicloud.com/productdesc-ecs/ecs_01_0065.html)方式的云服务器。
     * 
     * 弹性云服务器的登录鉴权方式包括两种：密钥对、密码。为安全起见，推荐使用密钥对方式。
     * 
     * - 密钥对
     * 密钥对指使用密钥对作为弹性云服务器的鉴权方式。
     * 接口调用方法：使用key_name字段，指定弹性云服务器登录时使用的密钥文件。
     * 
     * - 密码
     * 密码指使用设置初始密码方式作为弹性云服务器的鉴权方式，此时，您可以通过用户名密码方式登录弹性云服务器，Linux操作系统时为root用户的初始密码，Windows操作系统时为Administrator用户的初始密码。
     * 
     * 接口调用方法：使用adminPass字段，指定管理员帐号的初始登录密码。对于镜像已安装Cloud-init的Linux云服务器，如果需要使用密文密码，可以使用user_data字段进行密码注入。
     * 
     * &gt; 对于安装Cloud-init镜像的Linux云服务器云主机，若指定user_data字段，则adminPass字段无效。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreatePostPaidServersRequest 请求对象
     * @return SyncInvoker<CreatePostPaidServersRequest, CreatePostPaidServersResponse>
     */
    public SyncInvoker<CreatePostPaidServersRequest, CreatePostPaidServersResponse> createPostPaidServersInvoker(
        CreatePostPaidServersRequest request) {
        return new SyncInvoker<>(request, EcsMeta.createPostPaidServers, hcClient);
    }

    /**
     * 创建计划事件
     *
     * 创建计划事件
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateScheduledEventRequest 请求对象
     * @return CreateScheduledEventResponse
     */
    public CreateScheduledEventResponse createScheduledEvent(CreateScheduledEventRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.createScheduledEvent);
    }

    /**
     * 创建计划事件
     *
     * 创建计划事件
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateScheduledEventRequest 请求对象
     * @return SyncInvoker<CreateScheduledEventRequest, CreateScheduledEventResponse>
     */
    public SyncInvoker<CreateScheduledEventRequest, CreateScheduledEventResponse> createScheduledEventInvoker(
        CreateScheduledEventRequest request) {
        return new SyncInvoker<>(request, EcsMeta.createScheduledEvent, hcClient);
    }

    /**
     * 创建云服务器组
     *
     * 创建弹性云服务器组。
     * 
     * 与原生的创建云服务器组接口不同之处在于该接口支持企业项目细粒度权限的校验。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateServerGroupRequest 请求对象
     * @return CreateServerGroupResponse
     */
    public CreateServerGroupResponse createServerGroup(CreateServerGroupRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.createServerGroup);
    }

    /**
     * 创建云服务器组
     *
     * 创建弹性云服务器组。
     * 
     * 与原生的创建云服务器组接口不同之处在于该接口支持企业项目细粒度权限的校验。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateServerGroupRequest 请求对象
     * @return SyncInvoker<CreateServerGroupRequest, CreateServerGroupResponse>
     */
    public SyncInvoker<CreateServerGroupRequest, CreateServerGroupResponse> createServerGroupInvoker(
        CreateServerGroupRequest request) {
        return new SyncInvoker<>(request, EcsMeta.createServerGroup, hcClient);
    }

    /**
     * 创建云服务器
     *
     * 创建一台或多台云服务器。
     * 
     * 指该接口兼容《弹性云服务器接口参考》创建云服务器v1的功能，同时合入新功能，支持创建[包年/包月](https://support.huaweicloud.com/productdesc-ecs/ecs_01_0065.html)的弹性云服务器。
     * 
     * 弹性云服务器的登录鉴权方式包括两种：密钥对、密码。为安全起见，推荐使用密钥对方式。
     * 
     * - 密钥对
     * 
     * 指使用密钥对作为弹性云服务器的鉴权方式。
     * 
     * 接口调用方法：使用key_name字段，指定弹性云服务器登录时使用的密钥文件。
     * 
     * - 密码
     * 
     * 指使用设置初始密码方式作为弹性云服务器的鉴权方式，此时，您可以通过用户名密码方式登录弹性云服务器，Linux操作系统时为root用户的初始密码，Windows操作系统时为Administrator用户的初始密码。
     * 
     * 接口调用方法：使用adminPass字段，指定管理员帐号的初始登录密码。对于镜像已安装Cloud-init的Linux云服务器，如果需要使用密文密码，可以使用user_data字段进行密码注入。
     * 
     * &gt; 对于安装Cloud-init镜像的Linux云服务器云主机，若指定user_data字段，则adminPass字段无效。
     * 
     * 购买操作示例：
     * - [使用API购买ECS过程中常见问题及处理方法](https://support.huaweicloud.com/api-ecs/ecs_04_0007.html)
     * - [获取Token并检验Token的有效期 ](https://support.huaweicloud.com/api-ecs/ecs_04_0008.html)
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateServersRequest 请求对象
     * @return CreateServersResponse
     */
    public CreateServersResponse createServers(CreateServersRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.createServers);
    }

    /**
     * 创建云服务器
     *
     * 创建一台或多台云服务器。
     * 
     * 指该接口兼容《弹性云服务器接口参考》创建云服务器v1的功能，同时合入新功能，支持创建[包年/包月](https://support.huaweicloud.com/productdesc-ecs/ecs_01_0065.html)的弹性云服务器。
     * 
     * 弹性云服务器的登录鉴权方式包括两种：密钥对、密码。为安全起见，推荐使用密钥对方式。
     * 
     * - 密钥对
     * 
     * 指使用密钥对作为弹性云服务器的鉴权方式。
     * 
     * 接口调用方法：使用key_name字段，指定弹性云服务器登录时使用的密钥文件。
     * 
     * - 密码
     * 
     * 指使用设置初始密码方式作为弹性云服务器的鉴权方式，此时，您可以通过用户名密码方式登录弹性云服务器，Linux操作系统时为root用户的初始密码，Windows操作系统时为Administrator用户的初始密码。
     * 
     * 接口调用方法：使用adminPass字段，指定管理员帐号的初始登录密码。对于镜像已安装Cloud-init的Linux云服务器，如果需要使用密文密码，可以使用user_data字段进行密码注入。
     * 
     * &gt; 对于安装Cloud-init镜像的Linux云服务器云主机，若指定user_data字段，则adminPass字段无效。
     * 
     * 购买操作示例：
     * - [使用API购买ECS过程中常见问题及处理方法](https://support.huaweicloud.com/api-ecs/ecs_04_0007.html)
     * - [获取Token并检验Token的有效期 ](https://support.huaweicloud.com/api-ecs/ecs_04_0008.html)
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateServersRequest 请求对象
     * @return SyncInvoker<CreateServersRequest, CreateServersResponse>
     */
    public SyncInvoker<CreateServersRequest, CreateServersResponse> createServersInvoker(CreateServersRequest request) {
        return new SyncInvoker<>(request, EcsMeta.createServers, hcClient);
    }

    /**
     * 删除模板版本
     *
     * 删除一个指定的启动模板下的一个指定版本。不能删除默认版本
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteLaunchTemplateVersionsRequest 请求对象
     * @return DeleteLaunchTemplateVersionsResponse
     */
    public DeleteLaunchTemplateVersionsResponse deleteLaunchTemplateVersions(
        DeleteLaunchTemplateVersionsRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.deleteLaunchTemplateVersions);
    }

    /**
     * 删除模板版本
     *
     * 删除一个指定的启动模板下的一个指定版本。不能删除默认版本
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteLaunchTemplateVersionsRequest 请求对象
     * @return SyncInvoker<DeleteLaunchTemplateVersionsRequest, DeleteLaunchTemplateVersionsResponse>
     */
    public SyncInvoker<DeleteLaunchTemplateVersionsRequest, DeleteLaunchTemplateVersionsResponse> deleteLaunchTemplateVersionsInvoker(
        DeleteLaunchTemplateVersionsRequest request) {
        return new SyncInvoker<>(request, EcsMeta.deleteLaunchTemplateVersions, hcClient);
    }

    /**
     * 删除模板
     *
     * 删除启动模板。删除一个启动模板。并同时删除模板下所有的版本。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteLaunchTemplatesRequest 请求对象
     * @return DeleteLaunchTemplatesResponse
     */
    public DeleteLaunchTemplatesResponse deleteLaunchTemplates(DeleteLaunchTemplatesRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.deleteLaunchTemplates);
    }

    /**
     * 删除模板
     *
     * 删除启动模板。删除一个启动模板。并同时删除模板下所有的版本。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteLaunchTemplatesRequest 请求对象
     * @return SyncInvoker<DeleteLaunchTemplatesRequest, DeleteLaunchTemplatesResponse>
     */
    public SyncInvoker<DeleteLaunchTemplatesRequest, DeleteLaunchTemplatesResponse> deleteLaunchTemplatesInvoker(
        DeleteLaunchTemplatesRequest request) {
        return new SyncInvoker<>(request, EcsMeta.deleteLaunchTemplates, hcClient);
    }

    /**
     * 删除回收站中虚拟机
     *
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteRecycleBinServerRequest 请求对象
     * @return DeleteRecycleBinServerResponse
     */
    public DeleteRecycleBinServerResponse deleteRecycleBinServer(DeleteRecycleBinServerRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.deleteRecycleBinServer);
    }

    /**
     * 删除回收站中虚拟机
     *
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteRecycleBinServerRequest 请求对象
     * @return SyncInvoker<DeleteRecycleBinServerRequest, DeleteRecycleBinServerResponse>
     */
    public SyncInvoker<DeleteRecycleBinServerRequest, DeleteRecycleBinServerResponse> deleteRecycleBinServerInvoker(
        DeleteRecycleBinServerRequest request) {
        return new SyncInvoker<>(request, EcsMeta.deleteRecycleBinServer, hcClient);
    }

    /**
     * 删除云服务器组
     *
     * 删除云服务器组。
     * 
     * 与原生的删除云服务器组接口不同之处在于该接口支持企业项目细粒度权限的校验。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteServerGroupRequest 请求对象
     * @return DeleteServerGroupResponse
     */
    public DeleteServerGroupResponse deleteServerGroup(DeleteServerGroupRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.deleteServerGroup);
    }

    /**
     * 删除云服务器组
     *
     * 删除云服务器组。
     * 
     * 与原生的删除云服务器组接口不同之处在于该接口支持企业项目细粒度权限的校验。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteServerGroupRequest 请求对象
     * @return SyncInvoker<DeleteServerGroupRequest, DeleteServerGroupResponse>
     */
    public SyncInvoker<DeleteServerGroupRequest, DeleteServerGroupResponse> deleteServerGroupInvoker(
        DeleteServerGroupRequest request) {
        return new SyncInvoker<>(request, EcsMeta.deleteServerGroup, hcClient);
    }

    /**
     * 删除云服务器组成员
     *
     * 将弹性云服务器移出云服务器组。移出后，该云服务器与云服务器组中的成员不再遵从反亲和策略。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteServerGroupMemberRequest 请求对象
     * @return DeleteServerGroupMemberResponse
     */
    public DeleteServerGroupMemberResponse deleteServerGroupMember(DeleteServerGroupMemberRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.deleteServerGroupMember);
    }

    /**
     * 删除云服务器组成员
     *
     * 将弹性云服务器移出云服务器组。移出后，该云服务器与云服务器组中的成员不再遵从反亲和策略。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteServerGroupMemberRequest 请求对象
     * @return SyncInvoker<DeleteServerGroupMemberRequest, DeleteServerGroupMemberResponse>
     */
    public SyncInvoker<DeleteServerGroupMemberRequest, DeleteServerGroupMemberResponse> deleteServerGroupMemberInvoker(
        DeleteServerGroupMemberRequest request) {
        return new SyncInvoker<>(request, EcsMeta.deleteServerGroupMember, hcClient);
    }

    /**
     * 删除云服务器指定元数据
     *
     * 删除云服务器指定元数据。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteServerMetadataRequest 请求对象
     * @return DeleteServerMetadataResponse
     */
    public DeleteServerMetadataResponse deleteServerMetadata(DeleteServerMetadataRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.deleteServerMetadata);
    }

    /**
     * 删除云服务器指定元数据
     *
     * 删除云服务器指定元数据。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteServerMetadataRequest 请求对象
     * @return SyncInvoker<DeleteServerMetadataRequest, DeleteServerMetadataResponse>
     */
    public SyncInvoker<DeleteServerMetadataRequest, DeleteServerMetadataResponse> deleteServerMetadataInvoker(
        DeleteServerMetadataRequest request) {
        return new SyncInvoker<>(request, EcsMeta.deleteServerMetadata, hcClient);
    }

    /**
     * 云服务器清除密码(企业项目)
     *
     * 清除Windows云服务器初始安装时系统生成的密码记录。清除密码后，不影响云服务器密码登录功能，但不能再使用获取密码功能来查询该云服务器密码。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteServerPasswordRequest 请求对象
     * @return DeleteServerPasswordResponse
     */
    public DeleteServerPasswordResponse deleteServerPassword(DeleteServerPasswordRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.deleteServerPassword);
    }

    /**
     * 云服务器清除密码(企业项目)
     *
     * 清除Windows云服务器初始安装时系统生成的密码记录。清除密码后，不影响云服务器密码登录功能，但不能再使用获取密码功能来查询该云服务器密码。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteServerPasswordRequest 请求对象
     * @return SyncInvoker<DeleteServerPasswordRequest, DeleteServerPasswordResponse>
     */
    public SyncInvoker<DeleteServerPasswordRequest, DeleteServerPasswordResponse> deleteServerPasswordInvoker(
        DeleteServerPasswordRequest request) {
        return new SyncInvoker<>(request, EcsMeta.deleteServerPassword, hcClient);
    }

    /**
     * 删除云服务器
     *
     * 根据指定的云服务器ID列表，删除云服务器。
     * 
     * 系统支持删除单台云服务器和批量删除多台云服务器操作，批量删除云服务器时，一次最多可以删除1000台。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteServersRequest 请求对象
     * @return DeleteServersResponse
     */
    public DeleteServersResponse deleteServers(DeleteServersRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.deleteServers);
    }

    /**
     * 删除云服务器
     *
     * 根据指定的云服务器ID列表，删除云服务器。
     * 
     * 系统支持删除单台云服务器和批量删除多台云服务器操作，批量删除云服务器时，一次最多可以删除1000台。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteServersRequest 请求对象
     * @return SyncInvoker<DeleteServersRequest, DeleteServersResponse>
     */
    public SyncInvoker<DeleteServersRequest, DeleteServersResponse> deleteServersInvoker(DeleteServersRequest request) {
        return new SyncInvoker<>(request, EcsMeta.deleteServers, hcClient);
    }

    /**
     * 弹性云服务器卸载磁盘
     *
     * 从弹性云服务器中卸载磁盘。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DetachServerVolumeRequest 请求对象
     * @return DetachServerVolumeResponse
     */
    public DetachServerVolumeResponse detachServerVolume(DetachServerVolumeRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.detachServerVolume);
    }

    /**
     * 弹性云服务器卸载磁盘
     *
     * 从弹性云服务器中卸载磁盘。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DetachServerVolumeRequest 请求对象
     * @return SyncInvoker<DetachServerVolumeRequest, DetachServerVolumeResponse>
     */
    public SyncInvoker<DetachServerVolumeRequest, DetachServerVolumeResponse> detachServerVolumeInvoker(
        DetachServerVolumeRequest request) {
        return new SyncInvoker<>(request, EcsMeta.detachServerVolume, hcClient);
    }

    /**
     * 云服务器网卡解绑虚拟IP地址
     *
     * 虚拟IP地址用于为网卡提供第二个IP地址，同时支持与多个弹性云服务器的网卡绑定，从而实现多个弹性云服务器之间的高可用性。
     * 
     * 该接口用于解绑定弹性云服务器网卡的虚拟IP地址。解绑后，网卡不会被删除。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DisassociateServerVirtualIpRequest 请求对象
     * @return DisassociateServerVirtualIpResponse
     */
    @Deprecated
    public DisassociateServerVirtualIpResponse disassociateServerVirtualIp(DisassociateServerVirtualIpRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.disassociateServerVirtualIp);
    }

    /**
     * 云服务器网卡解绑虚拟IP地址
     *
     * 虚拟IP地址用于为网卡提供第二个IP地址，同时支持与多个弹性云服务器的网卡绑定，从而实现多个弹性云服务器之间的高可用性。
     * 
     * 该接口用于解绑定弹性云服务器网卡的虚拟IP地址。解绑后，网卡不会被删除。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DisassociateServerVirtualIpRequest 请求对象
     * @return SyncInvoker<DisassociateServerVirtualIpRequest, DisassociateServerVirtualIpResponse>
     */
    @Deprecated
    public SyncInvoker<DisassociateServerVirtualIpRequest, DisassociateServerVirtualIpResponse> disassociateServerVirtualIpInvoker(
        DisassociateServerVirtualIpRequest request) {
        return new SyncInvoker<>(request, EcsMeta.disassociateServerVirtualIp, hcClient);
    }

    /**
     * 触发云服务器内核dump
     *
     * 触发云服务器内核dump
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ExecuteServerDumpRequest 请求对象
     * @return ExecuteServerDumpResponse
     */
    public ExecuteServerDumpResponse executeServerDump(ExecuteServerDumpRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.executeServerDump);
    }

    /**
     * 触发云服务器内核dump
     *
     * 触发云服务器内核dump
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ExecuteServerDumpRequest 请求对象
     * @return SyncInvoker<ExecuteServerDumpRequest, ExecuteServerDumpResponse>
     */
    public SyncInvoker<ExecuteServerDumpRequest, ExecuteServerDumpResponse> executeServerDumpInvoker(
        ExecuteServerDumpRequest request) {
        return new SyncInvoker<>(request, EcsMeta.executeServerDump, hcClient);
    }

    /**
     * 重部署云服务器
     *
     * 重部署云服务器
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ExecuteServerRedeployRequest 请求对象
     * @return ExecuteServerRedeployResponse
     */
    public ExecuteServerRedeployResponse executeServerRedeploy(ExecuteServerRedeployRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.executeServerRedeploy);
    }

    /**
     * 重部署云服务器
     *
     * 重部署云服务器
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ExecuteServerRedeployRequest 请求对象
     * @return SyncInvoker<ExecuteServerRedeployRequest, ExecuteServerRedeployResponse>
     */
    public SyncInvoker<ExecuteServerRedeployRequest, ExecuteServerRedeployResponse> executeServerRedeployInvoker(
        ExecuteServerRedeployRequest request) {
        return new SyncInvoker<>(request, EcsMeta.executeServerRedeploy, hcClient);
    }

    /**
     * 查询云服务器列表接口
     *
     * 查询云服务器列表接口。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListCloudServersRequest 请求对象
     * @return ListCloudServersResponse
     */
    public ListCloudServersResponse listCloudServers(ListCloudServersRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.listCloudServers);
    }

    /**
     * 查询云服务器列表接口
     *
     * 查询云服务器列表接口。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListCloudServersRequest 请求对象
     * @return SyncInvoker<ListCloudServersRequest, ListCloudServersResponse>
     */
    public SyncInvoker<ListCloudServersRequest, ListCloudServersResponse> listCloudServersInvoker(
        ListCloudServersRequest request) {
        return new SyncInvoker<>(request, EcsMeta.listCloudServers, hcClient);
    }

    /**
     * 查询规格销售策略
     *
     * 查询规格销售策略。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListFlavorSellPoliciesRequest 请求对象
     * @return ListFlavorSellPoliciesResponse
     */
    public ListFlavorSellPoliciesResponse listFlavorSellPolicies(ListFlavorSellPoliciesRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.listFlavorSellPolicies);
    }

    /**
     * 查询规格销售策略
     *
     * 查询规格销售策略。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListFlavorSellPoliciesRequest 请求对象
     * @return SyncInvoker<ListFlavorSellPoliciesRequest, ListFlavorSellPoliciesResponse>
     */
    public SyncInvoker<ListFlavorSellPoliciesRequest, ListFlavorSellPoliciesResponse> listFlavorSellPoliciesInvoker(
        ListFlavorSellPoliciesRequest request) {
        return new SyncInvoker<>(request, EcsMeta.listFlavorSellPolicies, hcClient);
    }

    /**
     * 查询规格详情和规格扩展信息列表
     *
     * 查询云服务器规格详情信息和规格扩展信息列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListFlavorsRequest 请求对象
     * @return ListFlavorsResponse
     */
    public ListFlavorsResponse listFlavors(ListFlavorsRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.listFlavors);
    }

    /**
     * 查询规格详情和规格扩展信息列表
     *
     * 查询云服务器规格详情信息和规格扩展信息列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListFlavorsRequest 请求对象
     * @return SyncInvoker<ListFlavorsRequest, ListFlavorsResponse>
     */
    public SyncInvoker<ListFlavorsRequest, ListFlavorsResponse> listFlavorsInvoker(ListFlavorsRequest request) {
        return new SyncInvoker<>(request, EcsMeta.listFlavors, hcClient);
    }

    /**
     * 查询模板版本列表
     *
     * 根据用户请求条件从数据库筛选、查询启动模板的版本相关信息，支持按照image_id和flavor_id进行过滤。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListLaunchTemplateVersionsRequest 请求对象
     * @return ListLaunchTemplateVersionsResponse
     */
    public ListLaunchTemplateVersionsResponse listLaunchTemplateVersions(ListLaunchTemplateVersionsRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.listLaunchTemplateVersions);
    }

    /**
     * 查询模板版本列表
     *
     * 根据用户请求条件从数据库筛选、查询启动模板的版本相关信息，支持按照image_id和flavor_id进行过滤。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListLaunchTemplateVersionsRequest 请求对象
     * @return SyncInvoker<ListLaunchTemplateVersionsRequest, ListLaunchTemplateVersionsResponse>
     */
    public SyncInvoker<ListLaunchTemplateVersionsRequest, ListLaunchTemplateVersionsResponse> listLaunchTemplateVersionsInvoker(
        ListLaunchTemplateVersionsRequest request) {
        return new SyncInvoker<>(request, EcsMeta.listLaunchTemplateVersions, hcClient);
    }

    /**
     * 查询回收站中虚拟机列表
     *
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListRecycleBinServersRequest 请求对象
     * @return ListRecycleBinServersResponse
     */
    public ListRecycleBinServersResponse listRecycleBinServers(ListRecycleBinServersRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.listRecycleBinServers);
    }

    /**
     * 查询回收站中虚拟机列表
     *
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListRecycleBinServersRequest 请求对象
     * @return SyncInvoker<ListRecycleBinServersRequest, ListRecycleBinServersResponse>
     */
    public SyncInvoker<ListRecycleBinServersRequest, ListRecycleBinServersResponse> listRecycleBinServersInvoker(
        ListRecycleBinServersRequest request) {
        return new SyncInvoker<>(request, EcsMeta.listRecycleBinServers, hcClient);
    }

    /**
     * 查询云服务器规格变更支持列表
     *
     * 变更规格时，部分规格的云服务器之间不能互相变更。您可以通过本接口，通过指定弹性云服务器规格，查询该规格可以变更的规格列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListResizeFlavorsRequest 请求对象
     * @return ListResizeFlavorsResponse
     */
    public ListResizeFlavorsResponse listResizeFlavors(ListResizeFlavorsRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.listResizeFlavors);
    }

    /**
     * 查询云服务器规格变更支持列表
     *
     * 变更规格时，部分规格的云服务器之间不能互相变更。您可以通过本接口，通过指定弹性云服务器规格，查询该规格可以变更的规格列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListResizeFlavorsRequest 请求对象
     * @return SyncInvoker<ListResizeFlavorsRequest, ListResizeFlavorsResponse>
     */
    public SyncInvoker<ListResizeFlavorsRequest, ListResizeFlavorsResponse> listResizeFlavorsInvoker(
        ListResizeFlavorsRequest request) {
        return new SyncInvoker<>(request, EcsMeta.listResizeFlavors, hcClient);
    }

    /**
     * 查询计划事件列表
     *
     * 查询计划事件列表
     * 支持查看过去7天内计划事件
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListScheduledEventsRequest 请求对象
     * @return ListScheduledEventsResponse
     */
    public ListScheduledEventsResponse listScheduledEvents(ListScheduledEventsRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.listScheduledEvents);
    }

    /**
     * 查询计划事件列表
     *
     * 查询计划事件列表
     * 支持查看过去7天内计划事件
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListScheduledEventsRequest 请求对象
     * @return SyncInvoker<ListScheduledEventsRequest, ListScheduledEventsResponse>
     */
    public SyncInvoker<ListScheduledEventsRequest, ListScheduledEventsResponse> listScheduledEventsInvoker(
        ListScheduledEventsRequest request) {
        return new SyncInvoker<>(request, EcsMeta.listScheduledEvents, hcClient);
    }

    /**
     * 查询可用区列表
     *
     * 查询可用区列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListServerAzInfoRequest 请求对象
     * @return ListServerAzInfoResponse
     */
    public ListServerAzInfoResponse listServerAzInfo(ListServerAzInfoRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.listServerAzInfo);
    }

    /**
     * 查询可用区列表
     *
     * 查询可用区列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListServerAzInfoRequest 请求对象
     * @return SyncInvoker<ListServerAzInfoRequest, ListServerAzInfoResponse>
     */
    public SyncInvoker<ListServerAzInfoRequest, ListServerAzInfoResponse> listServerAzInfoInvoker(
        ListServerAzInfoRequest request) {
        return new SyncInvoker<>(request, EcsMeta.listServerAzInfo, hcClient);
    }

    /**
     * 查询弹性云服务器挂载磁盘列表详情信息
     *
     * 查询弹性云服务器挂载的磁盘信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListServerBlockDevicesRequest 请求对象
     * @return ListServerBlockDevicesResponse
     */
    public ListServerBlockDevicesResponse listServerBlockDevices(ListServerBlockDevicesRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.listServerBlockDevices);
    }

    /**
     * 查询弹性云服务器挂载磁盘列表详情信息
     *
     * 查询弹性云服务器挂载的磁盘信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListServerBlockDevicesRequest 请求对象
     * @return SyncInvoker<ListServerBlockDevicesRequest, ListServerBlockDevicesResponse>
     */
    public SyncInvoker<ListServerBlockDevicesRequest, ListServerBlockDevicesResponse> listServerBlockDevicesInvoker(
        ListServerBlockDevicesRequest request) {
        return new SyncInvoker<>(request, EcsMeta.listServerBlockDevices, hcClient);
    }

    /**
     * 查询云服务器组列表
     *
     * 查询弹性云服务器组。
     * 
     * 与原生的创建云服务器组接口不同之处在于该接口支持企业项目细粒度权限的校验。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListServerGroupsRequest 请求对象
     * @return ListServerGroupsResponse
     */
    public ListServerGroupsResponse listServerGroups(ListServerGroupsRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.listServerGroups);
    }

    /**
     * 查询云服务器组列表
     *
     * 查询弹性云服务器组。
     * 
     * 与原生的创建云服务器组接口不同之处在于该接口支持企业项目细粒度权限的校验。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListServerGroupsRequest 请求对象
     * @return SyncInvoker<ListServerGroupsRequest, ListServerGroupsResponse>
     */
    public SyncInvoker<ListServerGroupsRequest, ListServerGroupsResponse> listServerGroupsInvoker(
        ListServerGroupsRequest request) {
        return new SyncInvoker<>(request, EcsMeta.listServerGroups, hcClient);
    }

    /**
     * 查询云服务器网卡信息
     *
     * 查询云服务器网卡信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListServerInterfacesRequest 请求对象
     * @return ListServerInterfacesResponse
     */
    public ListServerInterfacesResponse listServerInterfaces(ListServerInterfacesRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.listServerInterfaces);
    }

    /**
     * 查询云服务器网卡信息
     *
     * 查询云服务器网卡信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListServerInterfacesRequest 请求对象
     * @return SyncInvoker<ListServerInterfacesRequest, ListServerInterfacesResponse>
     */
    public SyncInvoker<ListServerInterfacesRequest, ListServerInterfacesResponse> listServerInterfacesInvoker(
        ListServerInterfacesRequest request) {
        return new SyncInvoker<>(request, EcsMeta.listServerInterfaces, hcClient);
    }

    /**
     * 查询项目标签
     *
     * 项目（Project）用于将OpenStack的资源（计算资源、存储资源和网络资源）进行分组和隔离。项目可以是一个部门或者一个项目组。一个帐户中可以创建多个项目。
     * 
     * 该接口用于查询用户在指定项目所使用的全部标签。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListServerTagsRequest 请求对象
     * @return ListServerTagsResponse
     */
    public ListServerTagsResponse listServerTags(ListServerTagsRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.listServerTags);
    }

    /**
     * 查询项目标签
     *
     * 项目（Project）用于将OpenStack的资源（计算资源、存储资源和网络资源）进行分组和隔离。项目可以是一个部门或者一个项目组。一个帐户中可以创建多个项目。
     * 
     * 该接口用于查询用户在指定项目所使用的全部标签。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListServerTagsRequest 请求对象
     * @return SyncInvoker<ListServerTagsRequest, ListServerTagsResponse>
     */
    public SyncInvoker<ListServerTagsRequest, ListServerTagsResponse> listServerTagsInvoker(
        ListServerTagsRequest request) {
        return new SyncInvoker<>(request, EcsMeta.listServerTags, hcClient);
    }

    /**
     * 查询弹性云服务器挂载磁盘列表信息
     *
     * 查询弹性云服务器挂载的磁盘信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListServerVolumeAttachmentsRequest 请求对象
     * @return ListServerVolumeAttachmentsResponse
     */
    public ListServerVolumeAttachmentsResponse listServerVolumeAttachments(ListServerVolumeAttachmentsRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.listServerVolumeAttachments);
    }

    /**
     * 查询弹性云服务器挂载磁盘列表信息
     *
     * 查询弹性云服务器挂载的磁盘信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListServerVolumeAttachmentsRequest 请求对象
     * @return SyncInvoker<ListServerVolumeAttachmentsRequest, ListServerVolumeAttachmentsResponse>
     */
    public SyncInvoker<ListServerVolumeAttachmentsRequest, ListServerVolumeAttachmentsResponse> listServerVolumeAttachmentsInvoker(
        ListServerVolumeAttachmentsRequest request) {
        return new SyncInvoker<>(request, EcsMeta.listServerVolumeAttachments, hcClient);
    }

    /**
     * 按标签查询云服务器列表
     *
     * 使用标签过滤弹性云服务器，并返回云服务器使用的所有标签和资源列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListServersByTagRequest 请求对象
     * @return ListServersByTagResponse
     */
    @Deprecated
    public ListServersByTagResponse listServersByTag(ListServersByTagRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.listServersByTag);
    }

    /**
     * 按标签查询云服务器列表
     *
     * 使用标签过滤弹性云服务器，并返回云服务器使用的所有标签和资源列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListServersByTagRequest 请求对象
     * @return SyncInvoker<ListServersByTagRequest, ListServersByTagResponse>
     */
    @Deprecated
    public SyncInvoker<ListServersByTagRequest, ListServersByTagResponse> listServersByTagInvoker(
        ListServersByTagRequest request) {
        return new SyncInvoker<>(request, EcsMeta.listServersByTag, hcClient);
    }

    /**
     * 查询云服务器详情列表
     *
     * 根据用户请求条件从数据库筛选、查询所有的弹性云服务器，并关联相关表获取到弹性云服务器的详细信息。
     * 
     * 该接口支持查询弹性云服务器计费方式，以及是否被冻结。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListServersDetailsRequest 请求对象
     * @return ListServersDetailsResponse
     */
    public ListServersDetailsResponse listServersDetails(ListServersDetailsRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.listServersDetails);
    }

    /**
     * 查询云服务器详情列表
     *
     * 根据用户请求条件从数据库筛选、查询所有的弹性云服务器，并关联相关表获取到弹性云服务器的详细信息。
     * 
     * 该接口支持查询弹性云服务器计费方式，以及是否被冻结。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListServersDetailsRequest 请求对象
     * @return SyncInvoker<ListServersDetailsRequest, ListServersDetailsResponse>
     */
    public SyncInvoker<ListServersDetailsRequest, ListServersDetailsResponse> listServersDetailsInvoker(
        ListServersDetailsRequest request) {
        return new SyncInvoker<>(request, EcsMeta.listServersDetails, hcClient);
    }

    /**
     * 查询模板列表
     *
     * 根据用户请求条件从数据库筛选、查询启动模板相关信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListTemplatesRequest 请求对象
     * @return ListTemplatesResponse
     */
    public ListTemplatesResponse listTemplates(ListTemplatesRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.listTemplates);
    }

    /**
     * 查询模板列表
     *
     * 根据用户请求条件从数据库筛选、查询启动模板相关信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListTemplatesRequest 请求对象
     * @return SyncInvoker<ListTemplatesRequest, ListTemplatesResponse>
     */
    public SyncInvoker<ListTemplatesRequest, ListTemplatesResponse> listTemplatesInvoker(ListTemplatesRequest request) {
        return new SyncInvoker<>(request, EcsMeta.listTemplates, hcClient);
    }

    /**
     * 冷迁移云服务器
     *
     * - 将部署在专属主机上的弹性云服务器迁移至其他专属主机。
     * - 将部署在专属主机上的弹性云服务器迁移至公共资源池，即不再部署在专属主机上。
     * - 将公共资源池的弹性云服务器迁移至专属主机上，成为专属主机上部署的弹性云服务器。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request MigrateServerRequest 请求对象
     * @return MigrateServerResponse
     */
    public MigrateServerResponse migrateServer(MigrateServerRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.migrateServer);
    }

    /**
     * 冷迁移云服务器
     *
     * - 将部署在专属主机上的弹性云服务器迁移至其他专属主机。
     * - 将部署在专属主机上的弹性云服务器迁移至公共资源池，即不再部署在专属主机上。
     * - 将公共资源池的弹性云服务器迁移至专属主机上，成为专属主机上部署的弹性云服务器。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request MigrateServerRequest 请求对象
     * @return SyncInvoker<MigrateServerRequest, MigrateServerResponse>
     */
    public SyncInvoker<MigrateServerRequest, MigrateServerResponse> migrateServerInvoker(MigrateServerRequest request) {
        return new SyncInvoker<>(request, EcsMeta.migrateServer, hcClient);
    }

    /**
     * 添加安全组
     *
     * 为弹性云服务器添加一个安全组。
     * 
     * 添加多个安全组时，建议最多为弹性云服务器添加5个安全组。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaAssociateSecurityGroupRequest 请求对象
     * @return NovaAssociateSecurityGroupResponse
     */
    @Deprecated
    public NovaAssociateSecurityGroupResponse novaAssociateSecurityGroup(NovaAssociateSecurityGroupRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.novaAssociateSecurityGroup);
    }

    /**
     * 添加安全组
     *
     * 为弹性云服务器添加一个安全组。
     * 
     * 添加多个安全组时，建议最多为弹性云服务器添加5个安全组。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaAssociateSecurityGroupRequest 请求对象
     * @return SyncInvoker<NovaAssociateSecurityGroupRequest, NovaAssociateSecurityGroupResponse>
     */
    @Deprecated
    public SyncInvoker<NovaAssociateSecurityGroupRequest, NovaAssociateSecurityGroupResponse> novaAssociateSecurityGroupInvoker(
        NovaAssociateSecurityGroupRequest request) {
        return new SyncInvoker<>(request, EcsMeta.novaAssociateSecurityGroup, hcClient);
    }

    /**
     * 添加云服务器网卡
     *
     * 给云服务器添加一张网卡。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaAttachInterfaceRequest 请求对象
     * @return NovaAttachInterfaceResponse
     */
    @Deprecated
    public NovaAttachInterfaceResponse novaAttachInterface(NovaAttachInterfaceRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.novaAttachInterface);
    }

    /**
     * 添加云服务器网卡
     *
     * 给云服务器添加一张网卡。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaAttachInterfaceRequest 请求对象
     * @return SyncInvoker<NovaAttachInterfaceRequest, NovaAttachInterfaceResponse>
     */
    @Deprecated
    public SyncInvoker<NovaAttachInterfaceRequest, NovaAttachInterfaceResponse> novaAttachInterfaceInvoker(
        NovaAttachInterfaceRequest request) {
        return new SyncInvoker<>(request, EcsMeta.novaAttachInterface, hcClient);
    }

    /**
     * 创建和导入SSH密钥
     *
     * 创建SSH密钥，或把公钥导入系统，生成密钥对。
     * 
     * 创建SSH密钥成功后，请把响应数据中的私钥内容保存到本地文件，用户使用该私钥登录云服务器云主机。为保证云服务器云主机器安全，私钥数据只能读取一次，请妥善保管。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaCreateKeypairRequest 请求对象
     * @return NovaCreateKeypairResponse
     */
    @Deprecated
    public NovaCreateKeypairResponse novaCreateKeypair(NovaCreateKeypairRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.novaCreateKeypair);
    }

    /**
     * 创建和导入SSH密钥
     *
     * 创建SSH密钥，或把公钥导入系统，生成密钥对。
     * 
     * 创建SSH密钥成功后，请把响应数据中的私钥内容保存到本地文件，用户使用该私钥登录云服务器云主机。为保证云服务器云主机器安全，私钥数据只能读取一次，请妥善保管。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaCreateKeypairRequest 请求对象
     * @return SyncInvoker<NovaCreateKeypairRequest, NovaCreateKeypairResponse>
     */
    @Deprecated
    public SyncInvoker<NovaCreateKeypairRequest, NovaCreateKeypairResponse> novaCreateKeypairInvoker(
        NovaCreateKeypairRequest request) {
        return new SyncInvoker<>(request, EcsMeta.novaCreateKeypair, hcClient);
    }

    /**
     * 创建云服务器
     *
     * 创建一台弹性云服务器。
     * 
     * 弹性云服务器创建完成后，如需开启自动恢复功能，可以调用配置云服务器自动恢复的接口，具体使用请参见管理云服务器自动恢复动作。
     * 
     * 该接口在云服务器创建失败后不支持自动回滚。若需要自动回滚能力，可以调用POST /v1/{project_id}/cloudservers接口，具体使用请参见创建云服务器（按需）。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaCreateServersRequest 请求对象
     * @return NovaCreateServersResponse
     */
    @Deprecated
    public NovaCreateServersResponse novaCreateServers(NovaCreateServersRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.novaCreateServers);
    }

    /**
     * 创建云服务器
     *
     * 创建一台弹性云服务器。
     * 
     * 弹性云服务器创建完成后，如需开启自动恢复功能，可以调用配置云服务器自动恢复的接口，具体使用请参见管理云服务器自动恢复动作。
     * 
     * 该接口在云服务器创建失败后不支持自动回滚。若需要自动回滚能力，可以调用POST /v1/{project_id}/cloudservers接口，具体使用请参见创建云服务器（按需）。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaCreateServersRequest 请求对象
     * @return SyncInvoker<NovaCreateServersRequest, NovaCreateServersResponse>
     */
    @Deprecated
    public SyncInvoker<NovaCreateServersRequest, NovaCreateServersResponse> novaCreateServersInvoker(
        NovaCreateServersRequest request) {
        return new SyncInvoker<>(request, EcsMeta.novaCreateServers, hcClient);
    }

    /**
     * 删除SSH密钥
     *
     * 根据SSH密钥的名称，删除指定SSH密钥。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaDeleteKeypairRequest 请求对象
     * @return NovaDeleteKeypairResponse
     */
    @Deprecated
    public NovaDeleteKeypairResponse novaDeleteKeypair(NovaDeleteKeypairRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.novaDeleteKeypair);
    }

    /**
     * 删除SSH密钥
     *
     * 根据SSH密钥的名称，删除指定SSH密钥。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaDeleteKeypairRequest 请求对象
     * @return SyncInvoker<NovaDeleteKeypairRequest, NovaDeleteKeypairResponse>
     */
    @Deprecated
    public SyncInvoker<NovaDeleteKeypairRequest, NovaDeleteKeypairResponse> novaDeleteKeypairInvoker(
        NovaDeleteKeypairRequest request) {
        return new SyncInvoker<>(request, EcsMeta.novaDeleteKeypair, hcClient);
    }

    /**
     * 删除云服务器
     *
     * 删除一台云服务器。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaDeleteServerRequest 请求对象
     * @return NovaDeleteServerResponse
     */
    @Deprecated
    public NovaDeleteServerResponse novaDeleteServer(NovaDeleteServerRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.novaDeleteServer);
    }

    /**
     * 删除云服务器
     *
     * 删除一台云服务器。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaDeleteServerRequest 请求对象
     * @return SyncInvoker<NovaDeleteServerRequest, NovaDeleteServerResponse>
     */
    @Deprecated
    public SyncInvoker<NovaDeleteServerRequest, NovaDeleteServerResponse> novaDeleteServerInvoker(
        NovaDeleteServerRequest request) {
        return new SyncInvoker<>(request, EcsMeta.novaDeleteServer, hcClient);
    }

    /**
     * 移除安全组
     *
     * 移除弹性云服务器中的安全组。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaDisassociateSecurityGroupRequest 请求对象
     * @return NovaDisassociateSecurityGroupResponse
     */
    @Deprecated
    public NovaDisassociateSecurityGroupResponse novaDisassociateSecurityGroup(
        NovaDisassociateSecurityGroupRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.novaDisassociateSecurityGroup);
    }

    /**
     * 移除安全组
     *
     * 移除弹性云服务器中的安全组。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaDisassociateSecurityGroupRequest 请求对象
     * @return SyncInvoker<NovaDisassociateSecurityGroupRequest, NovaDisassociateSecurityGroupResponse>
     */
    @Deprecated
    public SyncInvoker<NovaDisassociateSecurityGroupRequest, NovaDisassociateSecurityGroupResponse> novaDisassociateSecurityGroupInvoker(
        NovaDisassociateSecurityGroupRequest request) {
        return new SyncInvoker<>(request, EcsMeta.novaDisassociateSecurityGroup, hcClient);
    }

    /**
     * 查询可用区列表
     *
     * 查询可用域列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaListAvailabilityZonesRequest 请求对象
     * @return NovaListAvailabilityZonesResponse
     */
    @Deprecated
    public NovaListAvailabilityZonesResponse novaListAvailabilityZones(NovaListAvailabilityZonesRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.novaListAvailabilityZones);
    }

    /**
     * 查询可用区列表
     *
     * 查询可用域列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaListAvailabilityZonesRequest 请求对象
     * @return SyncInvoker<NovaListAvailabilityZonesRequest, NovaListAvailabilityZonesResponse>
     */
    @Deprecated
    public SyncInvoker<NovaListAvailabilityZonesRequest, NovaListAvailabilityZonesResponse> novaListAvailabilityZonesInvoker(
        NovaListAvailabilityZonesRequest request) {
        return new SyncInvoker<>(request, EcsMeta.novaListAvailabilityZones, hcClient);
    }

    /**
     * 查询SSH密钥列表
     *
     * 查询SSH密钥信息列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaListKeypairsRequest 请求对象
     * @return NovaListKeypairsResponse
     */
    @Deprecated
    public NovaListKeypairsResponse novaListKeypairs(NovaListKeypairsRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.novaListKeypairs);
    }

    /**
     * 查询SSH密钥列表
     *
     * 查询SSH密钥信息列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaListKeypairsRequest 请求对象
     * @return SyncInvoker<NovaListKeypairsRequest, NovaListKeypairsResponse>
     */
    @Deprecated
    public SyncInvoker<NovaListKeypairsRequest, NovaListKeypairsResponse> novaListKeypairsInvoker(
        NovaListKeypairsRequest request) {
        return new SyncInvoker<>(request, EcsMeta.novaListKeypairs, hcClient);
    }

    /**
     * 查询指定云服务器安全组列表
     *
     * 查询指定弹性云服务器的安全组。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaListServerSecurityGroupsRequest 请求对象
     * @return NovaListServerSecurityGroupsResponse
     */
    @Deprecated
    public NovaListServerSecurityGroupsResponse novaListServerSecurityGroups(
        NovaListServerSecurityGroupsRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.novaListServerSecurityGroups);
    }

    /**
     * 查询指定云服务器安全组列表
     *
     * 查询指定弹性云服务器的安全组。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaListServerSecurityGroupsRequest 请求对象
     * @return SyncInvoker<NovaListServerSecurityGroupsRequest, NovaListServerSecurityGroupsResponse>
     */
    @Deprecated
    public SyncInvoker<NovaListServerSecurityGroupsRequest, NovaListServerSecurityGroupsResponse> novaListServerSecurityGroupsInvoker(
        NovaListServerSecurityGroupsRequest request) {
        return new SyncInvoker<>(request, EcsMeta.novaListServerSecurityGroups, hcClient);
    }

    /**
     * 查询云服务器列表
     *
     * 查询云服务器信息列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaListServersRequest 请求对象
     * @return NovaListServersResponse
     */
    @Deprecated
    public NovaListServersResponse novaListServers(NovaListServersRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.novaListServers);
    }

    /**
     * 查询云服务器列表
     *
     * 查询云服务器信息列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaListServersRequest 请求对象
     * @return SyncInvoker<NovaListServersRequest, NovaListServersResponse>
     */
    @Deprecated
    public SyncInvoker<NovaListServersRequest, NovaListServersResponse> novaListServersInvoker(
        NovaListServersRequest request) {
        return new SyncInvoker<>(request, EcsMeta.novaListServers, hcClient);
    }

    /**
     * 查询云服务器详情列表
     *
     * 查询云服务器详情信息列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaListServersDetailsRequest 请求对象
     * @return NovaListServersDetailsResponse
     */
    @Deprecated
    public NovaListServersDetailsResponse novaListServersDetails(NovaListServersDetailsRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.novaListServersDetails);
    }

    /**
     * 查询云服务器详情列表
     *
     * 查询云服务器详情信息列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaListServersDetailsRequest 请求对象
     * @return SyncInvoker<NovaListServersDetailsRequest, NovaListServersDetailsResponse>
     */
    @Deprecated
    public SyncInvoker<NovaListServersDetailsRequest, NovaListServersDetailsResponse> novaListServersDetailsInvoker(
        NovaListServersDetailsRequest request) {
        return new SyncInvoker<>(request, EcsMeta.novaListServersDetails, hcClient);
    }

    /**
     * 查询云服务器规格extra_specs的详情
     *
     * 查询指定的规格的详细信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaShowFlavorExtraSpecsRequest 请求对象
     * @return NovaShowFlavorExtraSpecsResponse
     */
    @Deprecated
    public NovaShowFlavorExtraSpecsResponse novaShowFlavorExtraSpecs(NovaShowFlavorExtraSpecsRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.novaShowFlavorExtraSpecs);
    }

    /**
     * 查询云服务器规格extra_specs的详情
     *
     * 查询指定的规格的详细信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaShowFlavorExtraSpecsRequest 请求对象
     * @return SyncInvoker<NovaShowFlavorExtraSpecsRequest, NovaShowFlavorExtraSpecsResponse>
     */
    @Deprecated
    public SyncInvoker<NovaShowFlavorExtraSpecsRequest, NovaShowFlavorExtraSpecsResponse> novaShowFlavorExtraSpecsInvoker(
        NovaShowFlavorExtraSpecsRequest request) {
        return new SyncInvoker<>(request, EcsMeta.novaShowFlavorExtraSpecs, hcClient);
    }

    /**
     * 查询SSH密钥详情
     *
     * 根据SSH密钥名称查询指定SSH密钥。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaShowKeypairRequest 请求对象
     * @return NovaShowKeypairResponse
     */
    @Deprecated
    public NovaShowKeypairResponse novaShowKeypair(NovaShowKeypairRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.novaShowKeypair);
    }

    /**
     * 查询SSH密钥详情
     *
     * 根据SSH密钥名称查询指定SSH密钥。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaShowKeypairRequest 请求对象
     * @return SyncInvoker<NovaShowKeypairRequest, NovaShowKeypairResponse>
     */
    @Deprecated
    public SyncInvoker<NovaShowKeypairRequest, NovaShowKeypairResponse> novaShowKeypairInvoker(
        NovaShowKeypairRequest request) {
        return new SyncInvoker<>(request, EcsMeta.novaShowKeypair, hcClient);
    }

    /**
     * 查询云服务器详情
     *
     * 根据云服务器ID，查询云服务器的详细信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaShowServerRequest 请求对象
     * @return NovaShowServerResponse
     */
    @Deprecated
    public NovaShowServerResponse novaShowServer(NovaShowServerRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.novaShowServer);
    }

    /**
     * 查询云服务器详情
     *
     * 根据云服务器ID，查询云服务器的详细信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaShowServerRequest 请求对象
     * @return SyncInvoker<NovaShowServerRequest, NovaShowServerResponse>
     */
    @Deprecated
    public SyncInvoker<NovaShowServerRequest, NovaShowServerResponse> novaShowServerInvoker(
        NovaShowServerRequest request) {
        return new SyncInvoker<>(request, EcsMeta.novaShowServer, hcClient);
    }

    /**
     * 查询指定云服务器网卡信息
     *
     * 根据网卡ID，查询云服务器网卡信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaShowServerInterfaceRequest 请求对象
     * @return NovaShowServerInterfaceResponse
     */
    @Deprecated
    public NovaShowServerInterfaceResponse novaShowServerInterface(NovaShowServerInterfaceRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.novaShowServerInterface);
    }

    /**
     * 查询指定云服务器网卡信息
     *
     * 根据网卡ID，查询云服务器网卡信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaShowServerInterfaceRequest 请求对象
     * @return SyncInvoker<NovaShowServerInterfaceRequest, NovaShowServerInterfaceResponse>
     */
    @Deprecated
    public SyncInvoker<NovaShowServerInterfaceRequest, NovaShowServerInterfaceResponse> novaShowServerInterfaceInvoker(
        NovaShowServerInterfaceRequest request) {
        return new SyncInvoker<>(request, EcsMeta.novaShowServerInterface, hcClient);
    }

    /**
     * 注册云服务器监控
     *
     * 将云服务器添加到监控表中。
     * 
     * 注册到监控表中的云服务会被ceilometer周期性采集监控数据，包括平台的版本、cpu信息、内存、网卡、磁盘、硬件平台等信息，这些数据上报给云监控。例如SAP云服务器内部的插件会周期性从云监控中查询监控数据，以报表形式呈现给SAP。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RegisterServerMonitorRequest 请求对象
     * @return RegisterServerMonitorResponse
     */
    @Deprecated
    public RegisterServerMonitorResponse registerServerMonitor(RegisterServerMonitorRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.registerServerMonitor);
    }

    /**
     * 注册云服务器监控
     *
     * 将云服务器添加到监控表中。
     * 
     * 注册到监控表中的云服务会被ceilometer周期性采集监控数据，包括平台的版本、cpu信息、内存、网卡、磁盘、硬件平台等信息，这些数据上报给云监控。例如SAP云服务器内部的插件会周期性从云监控中查询监控数据，以报表形式呈现给SAP。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RegisterServerMonitorRequest 请求对象
     * @return SyncInvoker<RegisterServerMonitorRequest, RegisterServerMonitorResponse>
     */
    @Deprecated
    public SyncInvoker<RegisterServerMonitorRequest, RegisterServerMonitorResponse> registerServerMonitorInvoker(
        RegisterServerMonitorRequest request) {
        return new SyncInvoker<>(request, EcsMeta.registerServerMonitor, hcClient);
    }

    /**
     * 重装弹性云服务器操作系统(安装Cloud-init)
     *
     * 重装弹性云服务器的操作系统。支持弹性云服务器数据盘不变的情况下，使用原镜像重装系统盘。
     * 
     * 调用该接口后，系统将卸载系统盘，然后使用原镜像重新创建系统盘，并挂载至弹性云服务器，实现重装操作系统功能。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ReinstallServerWithCloudInitRequest 请求对象
     * @return ReinstallServerWithCloudInitResponse
     */
    public ReinstallServerWithCloudInitResponse reinstallServerWithCloudInit(
        ReinstallServerWithCloudInitRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.reinstallServerWithCloudInit);
    }

    /**
     * 重装弹性云服务器操作系统(安装Cloud-init)
     *
     * 重装弹性云服务器的操作系统。支持弹性云服务器数据盘不变的情况下，使用原镜像重装系统盘。
     * 
     * 调用该接口后，系统将卸载系统盘，然后使用原镜像重新创建系统盘，并挂载至弹性云服务器，实现重装操作系统功能。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ReinstallServerWithCloudInitRequest 请求对象
     * @return SyncInvoker<ReinstallServerWithCloudInitRequest, ReinstallServerWithCloudInitResponse>
     */
    public SyncInvoker<ReinstallServerWithCloudInitRequest, ReinstallServerWithCloudInitResponse> reinstallServerWithCloudInitInvoker(
        ReinstallServerWithCloudInitRequest request) {
        return new SyncInvoker<>(request, EcsMeta.reinstallServerWithCloudInit, hcClient);
    }

    /**
     * 重装弹性云服务器操作系统(未安装Cloud init)
     *
     * 重装弹性云服务器的操作系统。
     * 
     * 该接口支持未安装Cloud-init或Cloudbase-init的镜像。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ReinstallServerWithoutCloudInitRequest 请求对象
     * @return ReinstallServerWithoutCloudInitResponse
     */
    public ReinstallServerWithoutCloudInitResponse reinstallServerWithoutCloudInit(
        ReinstallServerWithoutCloudInitRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.reinstallServerWithoutCloudInit);
    }

    /**
     * 重装弹性云服务器操作系统(未安装Cloud init)
     *
     * 重装弹性云服务器的操作系统。
     * 
     * 该接口支持未安装Cloud-init或Cloudbase-init的镜像。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ReinstallServerWithoutCloudInitRequest 请求对象
     * @return SyncInvoker<ReinstallServerWithoutCloudInitRequest, ReinstallServerWithoutCloudInitResponse>
     */
    public SyncInvoker<ReinstallServerWithoutCloudInitRequest, ReinstallServerWithoutCloudInitResponse> reinstallServerWithoutCloudInitInvoker(
        ReinstallServerWithoutCloudInitRequest request) {
        return new SyncInvoker<>(request, EcsMeta.reinstallServerWithoutCloudInit, hcClient);
    }

    /**
     * 一键重置弹性云服务器密码(企业项目)
     *
     * 重置弹性云服务器管理帐号（root用户或Administrator用户）的密码。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ResetServerPasswordRequest 请求对象
     * @return ResetServerPasswordResponse
     */
    public ResetServerPasswordResponse resetServerPassword(ResetServerPasswordRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.resetServerPassword);
    }

    /**
     * 一键重置弹性云服务器密码(企业项目)
     *
     * 重置弹性云服务器管理帐号（root用户或Administrator用户）的密码。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ResetServerPasswordRequest 请求对象
     * @return SyncInvoker<ResetServerPasswordRequest, ResetServerPasswordResponse>
     */
    public SyncInvoker<ResetServerPasswordRequest, ResetServerPasswordResponse> resetServerPasswordInvoker(
        ResetServerPasswordRequest request) {
        return new SyncInvoker<>(request, EcsMeta.resetServerPassword, hcClient);
    }

    /**
     * 变更云服务器规格(按需)
     *
     * 当您创建的弹性云服务器规格无法满足业务需要时，可以变更云服务器规格，升级vCPU、内存。具体接口的使用，请参见本节内容。
     * 
     * 变更规格时，部分规格的云服务器之间不能互相变更。
     * 
     * 您可以通过接口“/v1/{project_id}/cloudservers/resize_flavors?{instance_uuid,source_flavor_id,source_flavor_name}”查询支持列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ResizePostPaidServerRequest 请求对象
     * @return ResizePostPaidServerResponse
     */
    public ResizePostPaidServerResponse resizePostPaidServer(ResizePostPaidServerRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.resizePostPaidServer);
    }

    /**
     * 变更云服务器规格(按需)
     *
     * 当您创建的弹性云服务器规格无法满足业务需要时，可以变更云服务器规格，升级vCPU、内存。具体接口的使用，请参见本节内容。
     * 
     * 变更规格时，部分规格的云服务器之间不能互相变更。
     * 
     * 您可以通过接口“/v1/{project_id}/cloudservers/resize_flavors?{instance_uuid,source_flavor_id,source_flavor_name}”查询支持列表。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ResizePostPaidServerRequest 请求对象
     * @return SyncInvoker<ResizePostPaidServerRequest, ResizePostPaidServerResponse>
     */
    public SyncInvoker<ResizePostPaidServerRequest, ResizePostPaidServerResponse> resizePostPaidServerInvoker(
        ResizePostPaidServerRequest request) {
        return new SyncInvoker<>(request, EcsMeta.resizePostPaidServer, hcClient);
    }

    /**
     * 变更云服务器规格
     *
     * 变更云服务器规格。
     * 
     * v1.1版本：指该接口兼容v1接口的功能，同时合入新功能，支持变更包年/包月弹性云服务器的规格。
     * 
     * 注意事项：
     * 
     * - 该接口可以使用合作伙伴自身的AK/SK或者token调用，也可以用合作伙伴子客户的AK/SK或者token来调用。
     * - 如果使用AK/SK认证方式，示例代码中region请参考[地区和终端节点](https://developer.huaweicloud.com/endpoint)中“弹性云服务 ECS”下“区域”的内容，，serviceName（英文服务名称缩写）请指定为ECS。
     * - Endpoint请参考[地区和终端节点](https://developer.huaweicloud.com/endpoint)中“弹性云服务 ECS”下“终端节点（Endpoint）”的内容。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ResizeServerRequest 请求对象
     * @return ResizeServerResponse
     */
    public ResizeServerResponse resizeServer(ResizeServerRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.resizeServer);
    }

    /**
     * 变更云服务器规格
     *
     * 变更云服务器规格。
     * 
     * v1.1版本：指该接口兼容v1接口的功能，同时合入新功能，支持变更包年/包月弹性云服务器的规格。
     * 
     * 注意事项：
     * 
     * - 该接口可以使用合作伙伴自身的AK/SK或者token调用，也可以用合作伙伴子客户的AK/SK或者token来调用。
     * - 如果使用AK/SK认证方式，示例代码中region请参考[地区和终端节点](https://developer.huaweicloud.com/endpoint)中“弹性云服务 ECS”下“区域”的内容，，serviceName（英文服务名称缩写）请指定为ECS。
     * - Endpoint请参考[地区和终端节点](https://developer.huaweicloud.com/endpoint)中“弹性云服务 ECS”下“终端节点（Endpoint）”的内容。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ResizeServerRequest 请求对象
     * @return SyncInvoker<ResizeServerRequest, ResizeServerResponse>
     */
    public SyncInvoker<ResizeServerRequest, ResizeServerResponse> resizeServerInvoker(ResizeServerRequest request) {
        return new SyncInvoker<>(request, EcsMeta.resizeServer, hcClient);
    }

    /**
     * 恢复回收站中虚拟机
     *
     * 回收站中的虚拟机从回收站中恢复
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RevertRecycleBinServerRequest 请求对象
     * @return RevertRecycleBinServerResponse
     */
    public RevertRecycleBinServerResponse revertRecycleBinServer(RevertRecycleBinServerRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.revertRecycleBinServer);
    }

    /**
     * 恢复回收站中虚拟机
     *
     * 回收站中的虚拟机从回收站中恢复
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request RevertRecycleBinServerRequest 请求对象
     * @return SyncInvoker<RevertRecycleBinServerRequest, RevertRecycleBinServerResponse>
     */
    public SyncInvoker<RevertRecycleBinServerRequest, RevertRecycleBinServerResponse> revertRecycleBinServerInvoker(
        RevertRecycleBinServerRequest request) {
        return new SyncInvoker<>(request, EcsMeta.revertRecycleBinServer, hcClient);
    }

    /**
     * 查询包周期虚拟机可以追加卷数量
     *
     * 查询包周期虚拟机可以追加卷数量
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowAppendableVolumeQuotaRequest 请求对象
     * @return ShowAppendableVolumeQuotaResponse
     */
    public ShowAppendableVolumeQuotaResponse showAppendableVolumeQuota(ShowAppendableVolumeQuotaRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.showAppendableVolumeQuota);
    }

    /**
     * 查询包周期虚拟机可以追加卷数量
     *
     * 查询包周期虚拟机可以追加卷数量
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowAppendableVolumeQuotaRequest 请求对象
     * @return SyncInvoker<ShowAppendableVolumeQuotaRequest, ShowAppendableVolumeQuotaResponse>
     */
    public SyncInvoker<ShowAppendableVolumeQuotaRequest, ShowAppendableVolumeQuotaResponse> showAppendableVolumeQuotaInvoker(
        ShowAppendableVolumeQuotaRequest request) {
        return new SyncInvoker<>(request, EcsMeta.showAppendableVolumeQuota, hcClient);
    }

    /**
     * 查询规格的容量
     *
     * 查询规格的容量
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowFlavorCapacityRequest 请求对象
     * @return ShowFlavorCapacityResponse
     */
    public ShowFlavorCapacityResponse showFlavorCapacity(ShowFlavorCapacityRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.showFlavorCapacity);
    }

    /**
     * 查询规格的容量
     *
     * 查询规格的容量
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowFlavorCapacityRequest 请求对象
     * @return SyncInvoker<ShowFlavorCapacityRequest, ShowFlavorCapacityResponse>
     */
    public SyncInvoker<ShowFlavorCapacityRequest, ShowFlavorCapacityResponse> showFlavorCapacityInvoker(
        ShowFlavorCapacityRequest request) {
        return new SyncInvoker<>(request, EcsMeta.showFlavorCapacity, hcClient);
    }

    /**
     * 查询云服务器元数据配置
     *
     * 查询云服务器元数据配置，通过本接口，您可以查询指定云服务器的元数据配置。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowMetadataOptionsRequest 请求对象
     * @return ShowMetadataOptionsResponse
     */
    public ShowMetadataOptionsResponse showMetadataOptions(ShowMetadataOptionsRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.showMetadataOptions);
    }

    /**
     * 查询云服务器元数据配置
     *
     * 查询云服务器元数据配置，通过本接口，您可以查询指定云服务器的元数据配置。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowMetadataOptionsRequest 请求对象
     * @return SyncInvoker<ShowMetadataOptionsRequest, ShowMetadataOptionsResponse>
     */
    public SyncInvoker<ShowMetadataOptionsRequest, ShowMetadataOptionsResponse> showMetadataOptionsInvoker(
        ShowMetadataOptionsRequest request) {
        return new SyncInvoker<>(request, EcsMeta.showMetadataOptions, hcClient);
    }

    /**
     * 查询回收站配置
     *
     * 查询回收站配置
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowRecycleBinRequest 请求对象
     * @return ShowRecycleBinResponse
     */
    public ShowRecycleBinResponse showRecycleBin(ShowRecycleBinRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.showRecycleBin);
    }

    /**
     * 查询回收站配置
     *
     * 查询回收站配置
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowRecycleBinRequest 请求对象
     * @return SyncInvoker<ShowRecycleBinRequest, ShowRecycleBinResponse>
     */
    public SyncInvoker<ShowRecycleBinRequest, ShowRecycleBinResponse> showRecycleBinInvoker(
        ShowRecycleBinRequest request) {
        return new SyncInvoker<>(request, EcsMeta.showRecycleBin, hcClient);
    }

    /**
     * 查询是否支持一键重置密码
     *
     * 查询弹性云服务器是否支持一键重置密码。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowResetPasswordFlagRequest 请求对象
     * @return ShowResetPasswordFlagResponse
     */
    public ShowResetPasswordFlagResponse showResetPasswordFlag(ShowResetPasswordFlagRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.showResetPasswordFlag);
    }

    /**
     * 查询是否支持一键重置密码
     *
     * 查询弹性云服务器是否支持一键重置密码。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowResetPasswordFlagRequest 请求对象
     * @return SyncInvoker<ShowResetPasswordFlagRequest, ShowResetPasswordFlagResponse>
     */
    public SyncInvoker<ShowResetPasswordFlagRequest, ShowResetPasswordFlagResponse> showResetPasswordFlagInvoker(
        ShowResetPasswordFlagRequest request) {
        return new SyncInvoker<>(request, EcsMeta.showResetPasswordFlag, hcClient);
    }

    /**
     * 获取串口登录地址
     *
     * 获取云服务器云主机串口登录地址。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowSerialConsoleActionsRequest 请求对象
     * @return ShowSerialConsoleActionsResponse
     */
    public ShowSerialConsoleActionsResponse showSerialConsoleActions(ShowSerialConsoleActionsRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.showSerialConsoleActions);
    }

    /**
     * 获取串口登录地址
     *
     * 获取云服务器云主机串口登录地址。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowSerialConsoleActionsRequest 请求对象
     * @return SyncInvoker<ShowSerialConsoleActionsRequest, ShowSerialConsoleActionsResponse>
     */
    public SyncInvoker<ShowSerialConsoleActionsRequest, ShowSerialConsoleActionsResponse> showSerialConsoleActionsInvoker(
        ShowSerialConsoleActionsRequest request) {
        return new SyncInvoker<>(request, EcsMeta.showSerialConsoleActions, hcClient);
    }

    /**
     * 查询云服务器详情
     *
     * 查询弹性云服务器的详细信息。
     * 
     * 该接口支持查询弹性云服务器的计费方式，以及是否被冻结。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowServerRequest 请求对象
     * @return ShowServerResponse
     */
    public ShowServerResponse showServer(ShowServerRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.showServer);
    }

    /**
     * 查询云服务器详情
     *
     * 查询弹性云服务器的详细信息。
     * 
     * 该接口支持查询弹性云服务器的计费方式，以及是否被冻结。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowServerRequest 请求对象
     * @return SyncInvoker<ShowServerRequest, ShowServerResponse>
     */
    public SyncInvoker<ShowServerRequest, ShowServerResponse> showServerInvoker(ShowServerRequest request) {
        return new SyncInvoker<>(request, EcsMeta.showServer, hcClient);
    }

    /**
     * 查询虚拟机可挂载网卡
     *
     * 查询虚拟机可挂载网卡
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowServerAttachableNicNumRequest 请求对象
     * @return ShowServerAttachableNicNumResponse
     */
    public ShowServerAttachableNicNumResponse showServerAttachableNicNum(ShowServerAttachableNicNumRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.showServerAttachableNicNum);
    }

    /**
     * 查询虚拟机可挂载网卡
     *
     * 查询虚拟机可挂载网卡
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowServerAttachableNicNumRequest 请求对象
     * @return SyncInvoker<ShowServerAttachableNicNumRequest, ShowServerAttachableNicNumResponse>
     */
    public SyncInvoker<ShowServerAttachableNicNumRequest, ShowServerAttachableNicNumResponse> showServerAttachableNicNumInvoker(
        ShowServerAttachableNicNumRequest request) {
        return new SyncInvoker<>(request, EcsMeta.showServerAttachableNicNum, hcClient);
    }

    /**
     * 查询弹性云服务器单个磁盘信息
     *
     * 查询弹性云服务器挂载的单个磁盘信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowServerBlockDeviceRequest 请求对象
     * @return ShowServerBlockDeviceResponse
     */
    public ShowServerBlockDeviceResponse showServerBlockDevice(ShowServerBlockDeviceRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.showServerBlockDevice);
    }

    /**
     * 查询弹性云服务器单个磁盘信息
     *
     * 查询弹性云服务器挂载的单个磁盘信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowServerBlockDeviceRequest 请求对象
     * @return SyncInvoker<ShowServerBlockDeviceRequest, ShowServerBlockDeviceResponse>
     */
    public SyncInvoker<ShowServerBlockDeviceRequest, ShowServerBlockDeviceResponse> showServerBlockDeviceInvoker(
        ShowServerBlockDeviceRequest request) {
        return new SyncInvoker<>(request, EcsMeta.showServerBlockDevice, hcClient);
    }

    /**
     * 获取弹性云服务器的控制台日志
     *
     * 获取弹性云服务器云主机的控制台日志。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowServerConsoleOutputRequest 请求对象
     * @return ShowServerConsoleOutputResponse
     */
    public ShowServerConsoleOutputResponse showServerConsoleOutput(ShowServerConsoleOutputRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.showServerConsoleOutput);
    }

    /**
     * 获取弹性云服务器的控制台日志
     *
     * 获取弹性云服务器云主机的控制台日志。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowServerConsoleOutputRequest 请求对象
     * @return SyncInvoker<ShowServerConsoleOutputRequest, ShowServerConsoleOutputResponse>
     */
    public SyncInvoker<ShowServerConsoleOutputRequest, ShowServerConsoleOutputResponse> showServerConsoleOutputInvoker(
        ShowServerConsoleOutputRequest request) {
        return new SyncInvoker<>(request, EcsMeta.showServerConsoleOutput, hcClient);
    }

    /**
     * 查询云服务器组详情
     *
     * 查询弹性云服务器组详情。
     * 
     * 与原生的创建云服务器组接口不同之处在于该接口支持企业项目细粒度权限的校验。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowServerGroupRequest 请求对象
     * @return ShowServerGroupResponse
     */
    public ShowServerGroupResponse showServerGroup(ShowServerGroupRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.showServerGroup);
    }

    /**
     * 查询云服务器组详情
     *
     * 查询弹性云服务器组详情。
     * 
     * 与原生的创建云服务器组接口不同之处在于该接口支持企业项目细粒度权限的校验。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowServerGroupRequest 请求对象
     * @return SyncInvoker<ShowServerGroupRequest, ShowServerGroupResponse>
     */
    public SyncInvoker<ShowServerGroupRequest, ShowServerGroupResponse> showServerGroupInvoker(
        ShowServerGroupRequest request) {
        return new SyncInvoker<>(request, EcsMeta.showServerGroup, hcClient);
    }

    /**
     * 查询租户配额
     *
     * 查询租户配额信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowServerLimitsRequest 请求对象
     * @return ShowServerLimitsResponse
     */
    public ShowServerLimitsResponse showServerLimits(ShowServerLimitsRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.showServerLimits);
    }

    /**
     * 查询租户配额
     *
     * 查询租户配额信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowServerLimitsRequest 请求对象
     * @return SyncInvoker<ShowServerLimitsRequest, ShowServerLimitsResponse>
     */
    public SyncInvoker<ShowServerLimitsRequest, ShowServerLimitsResponse> showServerLimitsInvoker(
        ShowServerLimitsRequest request) {
        return new SyncInvoker<>(request, EcsMeta.showServerLimits, hcClient);
    }

    /**
     * 云服务器获取密码(企业项目)
     *
     * 当通过支持Cloudbase-init功能的镜像创建Windows云服务器时，获取云服务器初始安装时系统生成的管理员帐户（Administrator帐户或Cloudbase-init设置的帐户）随机密码。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowServerPasswordRequest 请求对象
     * @return ShowServerPasswordResponse
     */
    public ShowServerPasswordResponse showServerPassword(ShowServerPasswordRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.showServerPassword);
    }

    /**
     * 云服务器获取密码(企业项目)
     *
     * 当通过支持Cloudbase-init功能的镜像创建Windows云服务器时，获取云服务器初始安装时系统生成的管理员帐户（Administrator帐户或Cloudbase-init设置的帐户）随机密码。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowServerPasswordRequest 请求对象
     * @return SyncInvoker<ShowServerPasswordRequest, ShowServerPasswordResponse>
     */
    public SyncInvoker<ShowServerPasswordRequest, ShowServerPasswordResponse> showServerPasswordInvoker(
        ShowServerPasswordRequest request) {
        return new SyncInvoker<>(request, EcsMeta.showServerPassword, hcClient);
    }

    /**
     * 获取VNC远程登录地址
     *
     * 获取弹性云服务器VNC远程登录地址。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowServerRemoteConsoleRequest 请求对象
     * @return ShowServerRemoteConsoleResponse
     */
    public ShowServerRemoteConsoleResponse showServerRemoteConsole(ShowServerRemoteConsoleRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.showServerRemoteConsole);
    }

    /**
     * 获取VNC远程登录地址
     *
     * 获取弹性云服务器VNC远程登录地址。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowServerRemoteConsoleRequest 请求对象
     * @return SyncInvoker<ShowServerRemoteConsoleRequest, ShowServerRemoteConsoleResponse>
     */
    public SyncInvoker<ShowServerRemoteConsoleRequest, ShowServerRemoteConsoleResponse> showServerRemoteConsoleInvoker(
        ShowServerRemoteConsoleRequest request) {
        return new SyncInvoker<>(request, EcsMeta.showServerRemoteConsole, hcClient);
    }

    /**
     * 查询云服务器标签
     *
     * - 查询指定云服务器的标签信息。
     * 
     * - 标签管理服务TMS使用该接口查询指定云服务器的全部标签数据。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowServerTagsRequest 请求对象
     * @return ShowServerTagsResponse
     */
    public ShowServerTagsResponse showServerTags(ShowServerTagsRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.showServerTags);
    }

    /**
     * 查询云服务器标签
     *
     * - 查询指定云服务器的标签信息。
     * 
     * - 标签管理服务TMS使用该接口查询指定云服务器的全部标签数据。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowServerTagsRequest 请求对象
     * @return SyncInvoker<ShowServerTagsRequest, ShowServerTagsResponse>
     */
    public SyncInvoker<ShowServerTagsRequest, ShowServerTagsResponse> showServerTagsInvoker(
        ShowServerTagsRequest request) {
        return new SyncInvoker<>(request, EcsMeta.showServerTags, hcClient);
    }

    /**
     * 修改模板默认版本
     *
     * 修改启动模板默认版本。通过该接口，可以将指定模板下的某个版本指定为默认版本。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateLaunchTemplateDefaultVersionRequest 请求对象
     * @return UpdateLaunchTemplateDefaultVersionResponse
     */
    public UpdateLaunchTemplateDefaultVersionResponse updateLaunchTemplateDefaultVersion(
        UpdateLaunchTemplateDefaultVersionRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.updateLaunchTemplateDefaultVersion);
    }

    /**
     * 修改模板默认版本
     *
     * 修改启动模板默认版本。通过该接口，可以将指定模板下的某个版本指定为默认版本。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateLaunchTemplateDefaultVersionRequest 请求对象
     * @return SyncInvoker<UpdateLaunchTemplateDefaultVersionRequest, UpdateLaunchTemplateDefaultVersionResponse>
     */
    public SyncInvoker<UpdateLaunchTemplateDefaultVersionRequest, UpdateLaunchTemplateDefaultVersionResponse> updateLaunchTemplateDefaultVersionInvoker(
        UpdateLaunchTemplateDefaultVersionRequest request) {
        return new SyncInvoker<>(request, EcsMeta.updateLaunchTemplateDefaultVersion, hcClient);
    }

    /**
     * 更新云服务器元数据配置
     *
     * 更新云服务器元数据配置，通过本接口，您可以选择启用或关闭IMDS服务，也可以选择IMDS服务的版本。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateMetadataOptionsRequest 请求对象
     * @return UpdateMetadataOptionsResponse
     */
    public UpdateMetadataOptionsResponse updateMetadataOptions(UpdateMetadataOptionsRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.updateMetadataOptions);
    }

    /**
     * 更新云服务器元数据配置
     *
     * 更新云服务器元数据配置，通过本接口，您可以选择启用或关闭IMDS服务，也可以选择IMDS服务的版本。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateMetadataOptionsRequest 请求对象
     * @return SyncInvoker<UpdateMetadataOptionsRequest, UpdateMetadataOptionsResponse>
     */
    public SyncInvoker<UpdateMetadataOptionsRequest, UpdateMetadataOptionsResponse> updateMetadataOptionsInvoker(
        UpdateMetadataOptionsRequest request) {
        return new SyncInvoker<>(request, EcsMeta.updateMetadataOptions, hcClient);
    }

    /**
     * 更新回收站配置
     *
     * 更新回收站属性信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateRecycleBinRequest 请求对象
     * @return UpdateRecycleBinResponse
     */
    public UpdateRecycleBinResponse updateRecycleBin(UpdateRecycleBinRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.updateRecycleBin);
    }

    /**
     * 更新回收站配置
     *
     * 更新回收站属性信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateRecycleBinRequest 请求对象
     * @return SyncInvoker<UpdateRecycleBinRequest, UpdateRecycleBinResponse>
     */
    public SyncInvoker<UpdateRecycleBinRequest, UpdateRecycleBinResponse> updateRecycleBinInvoker(
        UpdateRecycleBinRequest request) {
        return new SyncInvoker<>(request, EcsMeta.updateRecycleBin, hcClient);
    }

    /**
     * 更新回收站策略
     *
     * 更新回收站策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateRecycleBinPolicyRequest 请求对象
     * @return UpdateRecycleBinPolicyResponse
     */
    public UpdateRecycleBinPolicyResponse updateRecycleBinPolicy(UpdateRecycleBinPolicyRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.updateRecycleBinPolicy);
    }

    /**
     * 更新回收站策略
     *
     * 更新回收站策略
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateRecycleBinPolicyRequest 请求对象
     * @return SyncInvoker<UpdateRecycleBinPolicyRequest, UpdateRecycleBinPolicyResponse>
     */
    public SyncInvoker<UpdateRecycleBinPolicyRequest, UpdateRecycleBinPolicyResponse> updateRecycleBinPolicyInvoker(
        UpdateRecycleBinPolicyRequest request) {
        return new SyncInvoker<>(request, EcsMeta.updateRecycleBinPolicy, hcClient);
    }

    /**
     * 更新计划事件
     *
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateScheduledEventRequest 请求对象
     * @return UpdateScheduledEventResponse
     */
    public UpdateScheduledEventResponse updateScheduledEvent(UpdateScheduledEventRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.updateScheduledEvent);
    }

    /**
     * 更新计划事件
     *
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateScheduledEventRequest 请求对象
     * @return SyncInvoker<UpdateScheduledEventRequest, UpdateScheduledEventResponse>
     */
    public SyncInvoker<UpdateScheduledEventRequest, UpdateScheduledEventResponse> updateScheduledEventInvoker(
        UpdateScheduledEventRequest request) {
        return new SyncInvoker<>(request, EcsMeta.updateScheduledEvent, hcClient);
    }

    /**
     * 设置云服务器云主机串口登录
     *
     * 设置云服务器云主机串口登录。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateSerialConsoleOptionsRequest 请求对象
     * @return UpdateSerialConsoleOptionsResponse
     */
    public UpdateSerialConsoleOptionsResponse updateSerialConsoleOptions(UpdateSerialConsoleOptionsRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.updateSerialConsoleOptions);
    }

    /**
     * 设置云服务器云主机串口登录
     *
     * 设置云服务器云主机串口登录。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateSerialConsoleOptionsRequest 请求对象
     * @return SyncInvoker<UpdateSerialConsoleOptionsRequest, UpdateSerialConsoleOptionsResponse>
     */
    public SyncInvoker<UpdateSerialConsoleOptionsRequest, UpdateSerialConsoleOptionsResponse> updateSerialConsoleOptionsInvoker(
        UpdateSerialConsoleOptionsRequest request) {
        return new SyncInvoker<>(request, EcsMeta.updateSerialConsoleOptions, hcClient);
    }

    /**
     * 修改云服务器
     *
     * 修改云服务器信息，目前支持修改云服务器名称及描述和hostname。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateServerRequest 请求对象
     * @return UpdateServerResponse
     */
    public UpdateServerResponse updateServer(UpdateServerRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.updateServer);
    }

    /**
     * 修改云服务器
     *
     * 修改云服务器信息，目前支持修改云服务器名称及描述和hostname。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateServerRequest 请求对象
     * @return SyncInvoker<UpdateServerRequest, UpdateServerResponse>
     */
    public SyncInvoker<UpdateServerRequest, UpdateServerResponse> updateServerInvoker(UpdateServerRequest request) {
        return new SyncInvoker<>(request, EcsMeta.updateServer, hcClient);
    }

    /**
     * 修改云服务器定时删除时间
     *
     * 修改按需服务器，设置定时删除时间。如果设置的定时删除时间为空字符串，表示取消定时删除。
     * 
     * 该接口支持企业项目细粒度权限的校验，具体细粒度请参见 ecs:cloudServers:put。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateServerAutoTerminateTimeRequest 请求对象
     * @return UpdateServerAutoTerminateTimeResponse
     */
    public UpdateServerAutoTerminateTimeResponse updateServerAutoTerminateTime(
        UpdateServerAutoTerminateTimeRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.updateServerAutoTerminateTime);
    }

    /**
     * 修改云服务器定时删除时间
     *
     * 修改按需服务器，设置定时删除时间。如果设置的定时删除时间为空字符串，表示取消定时删除。
     * 
     * 该接口支持企业项目细粒度权限的校验，具体细粒度请参见 ecs:cloudServers:put。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateServerAutoTerminateTimeRequest 请求对象
     * @return SyncInvoker<UpdateServerAutoTerminateTimeRequest, UpdateServerAutoTerminateTimeResponse>
     */
    public SyncInvoker<UpdateServerAutoTerminateTimeRequest, UpdateServerAutoTerminateTimeResponse> updateServerAutoTerminateTimeInvoker(
        UpdateServerAutoTerminateTimeRequest request) {
        return new SyncInvoker<>(request, EcsMeta.updateServerAutoTerminateTime, hcClient);
    }

    /**
     * 修改云服务器挂载的单个磁盘信息
     *
     * 修改云服务器云主机挂载的单个磁盘信息。&#39;当前仅支持修改delete_on_termination字段。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateServerBlockDeviceRequest 请求对象
     * @return UpdateServerBlockDeviceResponse
     */
    public UpdateServerBlockDeviceResponse updateServerBlockDevice(UpdateServerBlockDeviceRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.updateServerBlockDevice);
    }

    /**
     * 修改云服务器挂载的单个磁盘信息
     *
     * 修改云服务器云主机挂载的单个磁盘信息。&#39;当前仅支持修改delete_on_termination字段。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateServerBlockDeviceRequest 请求对象
     * @return SyncInvoker<UpdateServerBlockDeviceRequest, UpdateServerBlockDeviceResponse>
     */
    public SyncInvoker<UpdateServerBlockDeviceRequest, UpdateServerBlockDeviceResponse> updateServerBlockDeviceInvoker(
        UpdateServerBlockDeviceRequest request) {
        return new SyncInvoker<>(request, EcsMeta.updateServerBlockDevice, hcClient);
    }

    /**
     * 更新云服务器网卡挂载信息
     *
     * 更新云服务器网卡挂载信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateServerInterfaceRequest 请求对象
     * @return UpdateServerInterfaceResponse
     */
    public UpdateServerInterfaceResponse updateServerInterface(UpdateServerInterfaceRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.updateServerInterface);
    }

    /**
     * 更新云服务器网卡挂载信息
     *
     * 更新云服务器网卡挂载信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateServerInterfaceRequest 请求对象
     * @return SyncInvoker<UpdateServerInterfaceRequest, UpdateServerInterfaceResponse>
     */
    public SyncInvoker<UpdateServerInterfaceRequest, UpdateServerInterfaceResponse> updateServerInterfaceInvoker(
        UpdateServerInterfaceRequest request) {
        return new SyncInvoker<>(request, EcsMeta.updateServerInterface, hcClient);
    }

    /**
     * 更新云服务器元数据
     *
     * 更新云服务器元数据。
     * 
     * - 如果元数据中没有待更新字段，则自动添加该字段。
     * 
     * - 如果元数据中已存在待更新字段，则直接更新字段值。
     * 
     * - 如果元数据中的字段不再请求参数中，则保持不变
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateServerMetadataRequest 请求对象
     * @return UpdateServerMetadataResponse
     */
    public UpdateServerMetadataResponse updateServerMetadata(UpdateServerMetadataRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.updateServerMetadata);
    }

    /**
     * 更新云服务器元数据
     *
     * 更新云服务器元数据。
     * 
     * - 如果元数据中没有待更新字段，则自动添加该字段。
     * 
     * - 如果元数据中已存在待更新字段，则直接更新字段值。
     * 
     * - 如果元数据中的字段不再请求参数中，则保持不变
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateServerMetadataRequest 请求对象
     * @return SyncInvoker<UpdateServerMetadataRequest, UpdateServerMetadataResponse>
     */
    public SyncInvoker<UpdateServerMetadataRequest, UpdateServerMetadataResponse> updateServerMetadataInvoker(
        UpdateServerMetadataRequest request) {
        return new SyncInvoker<>(request, EcsMeta.updateServerMetadata, hcClient);
    }

    /**
     * 查询API版本信息列表
     *
     * 返回Nova当前所有可用的版本。
     * 
     * 为了支持功能不断扩展，Nova API支持版本号区分。Nova中有两种形式的版本号：
     * 
     * - \&quot;主版本号\&quot;: 具有独立的url。
     * - \&quot;微版本号\&quot;: 通过Http请求头X-OpenStack-Nova-API-Version来使用，从2.27版本后更改为OpenStack-API-Version。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaListVersionsRequest 请求对象
     * @return NovaListVersionsResponse
     */
    public NovaListVersionsResponse novaListVersions(NovaListVersionsRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.novaListVersions);
    }

    /**
     * 查询API版本信息列表
     *
     * 返回Nova当前所有可用的版本。
     * 
     * 为了支持功能不断扩展，Nova API支持版本号区分。Nova中有两种形式的版本号：
     * 
     * - \&quot;主版本号\&quot;: 具有独立的url。
     * - \&quot;微版本号\&quot;: 通过Http请求头X-OpenStack-Nova-API-Version来使用，从2.27版本后更改为OpenStack-API-Version。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaListVersionsRequest 请求对象
     * @return SyncInvoker<NovaListVersionsRequest, NovaListVersionsResponse>
     */
    public SyncInvoker<NovaListVersionsRequest, NovaListVersionsResponse> novaListVersionsInvoker(
        NovaListVersionsRequest request) {
        return new SyncInvoker<>(request, EcsMeta.novaListVersions, hcClient);
    }

    /**
     * 查询指定API版本信息
     *
     * 返回指定版本的信息。
     * 为了支持功能不断扩展，Nova API支持版本号区分。Nova中有两种形式的版本号：
     * 
     * - \&quot;主版本号\&quot;: 具有独立的url。
     * - \&quot;微版本号\&quot;: 通过Http请求头X-OpenStack-Nova-API-Version来使用，从2.27版本后更改为OpenStack-API-Version。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaShowVersionRequest 请求对象
     * @return NovaShowVersionResponse
     */
    public NovaShowVersionResponse novaShowVersion(NovaShowVersionRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.novaShowVersion);
    }

    /**
     * 查询指定API版本信息
     *
     * 返回指定版本的信息。
     * 为了支持功能不断扩展，Nova API支持版本号区分。Nova中有两种形式的版本号：
     * 
     * - \&quot;主版本号\&quot;: 具有独立的url。
     * - \&quot;微版本号\&quot;: 通过Http请求头X-OpenStack-Nova-API-Version来使用，从2.27版本后更改为OpenStack-API-Version。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request NovaShowVersionRequest 请求对象
     * @return SyncInvoker<NovaShowVersionRequest, NovaShowVersionResponse>
     */
    public SyncInvoker<NovaShowVersionRequest, NovaShowVersionResponse> novaShowVersionInvoker(
        NovaShowVersionRequest request) {
        return new SyncInvoker<>(request, EcsMeta.novaShowVersion, hcClient);
    }

    /**
     * 查询任务的执行状态
     *
     * 查询Job的执行状态。
     * 
     * 对于创建云服务器、删除云服务器、云服务器批量操作和网卡操作等异步API，命令下发后，会返回job_id，通过job_id可以查询任务的执行状态。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowJobRequest 请求对象
     * @return ShowJobResponse
     */
    public ShowJobResponse showJob(ShowJobRequest request) {
        return hcClient.syncInvokeHttp(request, EcsMeta.showJob);
    }

    /**
     * 查询任务的执行状态
     *
     * 查询Job的执行状态。
     * 
     * 对于创建云服务器、删除云服务器、云服务器批量操作和网卡操作等异步API，命令下发后，会返回job_id，通过job_id可以查询任务的执行状态。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowJobRequest 请求对象
     * @return SyncInvoker<ShowJobRequest, ShowJobResponse>
     */
    public SyncInvoker<ShowJobRequest, ShowJobResponse> showJobInvoker(ShowJobRequest request) {
        return new SyncInvoker<>(request, EcsMeta.showJob, hcClient);
    }

}
