package com.huaweicloud.sdk.aics.v2;

import com.huaweicloud.sdk.aics.v2.model.AcceptScheduledEventRequest;
import com.huaweicloud.sdk.aics.v2.model.AcceptScheduledEventResponse;
import com.huaweicloud.sdk.aics.v2.model.AttachNodeInterfaceRequest;
import com.huaweicloud.sdk.aics.v2.model.AttachNodeInterfaceResponse;
import com.huaweicloud.sdk.aics.v2.model.AttachNodeVolumeRequest;
import com.huaweicloud.sdk.aics.v2.model.AttachNodeVolumeResponse;
import com.huaweicloud.sdk.aics.v2.model.BatchCreateNodesRequest;
import com.huaweicloud.sdk.aics.v2.model.BatchCreateNodesResponse;
import com.huaweicloud.sdk.aics.v2.model.BatchDeleteNodesRequest;
import com.huaweicloud.sdk.aics.v2.model.BatchDeleteNodesResponse;
import com.huaweicloud.sdk.aics.v2.model.BatchRebootNodesRequest;
import com.huaweicloud.sdk.aics.v2.model.BatchRebootNodesResponse;
import com.huaweicloud.sdk.aics.v2.model.BatchReimageNodesRequest;
import com.huaweicloud.sdk.aics.v2.model.BatchReimageNodesResponse;
import com.huaweicloud.sdk.aics.v2.model.BatchReinstallNodesRequest;
import com.huaweicloud.sdk.aics.v2.model.BatchReinstallNodesResponse;
import com.huaweicloud.sdk.aics.v2.model.BatchStartNodesRequest;
import com.huaweicloud.sdk.aics.v2.model.BatchStartNodesResponse;
import com.huaweicloud.sdk.aics.v2.model.BatchStopNodesRequest;
import com.huaweicloud.sdk.aics.v2.model.BatchStopNodesResponse;
import com.huaweicloud.sdk.aics.v2.model.BindNodePublicipRequest;
import com.huaweicloud.sdk.aics.v2.model.BindNodePublicipResponse;
import com.huaweicloud.sdk.aics.v2.model.CountHypernodesByTagRequest;
import com.huaweicloud.sdk.aics.v2.model.CountHypernodesByTagResponse;
import com.huaweicloud.sdk.aics.v2.model.CountNodesByTagRequest;
import com.huaweicloud.sdk.aics.v2.model.CountNodesByTagResponse;
import com.huaweicloud.sdk.aics.v2.model.CreateClusterRequest;
import com.huaweicloud.sdk.aics.v2.model.CreateClusterResponse;
import com.huaweicloud.sdk.aics.v2.model.CreateHyperGroupRequest;
import com.huaweicloud.sdk.aics.v2.model.CreateHyperGroupResponse;
import com.huaweicloud.sdk.aics.v2.model.CreateHypernodeRequest;
import com.huaweicloud.sdk.aics.v2.model.CreateHypernodeResponse;
import com.huaweicloud.sdk.aics.v2.model.CreateHypernodeTagsRequest;
import com.huaweicloud.sdk.aics.v2.model.CreateHypernodeTagsResponse;
import com.huaweicloud.sdk.aics.v2.model.CreateNodeTagsRequest;
import com.huaweicloud.sdk.aics.v2.model.CreateNodeTagsResponse;
import com.huaweicloud.sdk.aics.v2.model.DeleteClusterRequest;
import com.huaweicloud.sdk.aics.v2.model.DeleteClusterResponse;
import com.huaweicloud.sdk.aics.v2.model.DeleteHyperGroupRequest;
import com.huaweicloud.sdk.aics.v2.model.DeleteHyperGroupResponse;
import com.huaweicloud.sdk.aics.v2.model.DeleteHypernodeMetadataRequest;
import com.huaweicloud.sdk.aics.v2.model.DeleteHypernodeMetadataResponse;
import com.huaweicloud.sdk.aics.v2.model.DeleteHypernodeRequest;
import com.huaweicloud.sdk.aics.v2.model.DeleteHypernodeResponse;
import com.huaweicloud.sdk.aics.v2.model.DeleteHypernodeTagsRequest;
import com.huaweicloud.sdk.aics.v2.model.DeleteHypernodeTagsResponse;
import com.huaweicloud.sdk.aics.v2.model.DeleteNodeMetadataRequest;
import com.huaweicloud.sdk.aics.v2.model.DeleteNodeMetadataResponse;
import com.huaweicloud.sdk.aics.v2.model.DeleteNodeTagsRequest;
import com.huaweicloud.sdk.aics.v2.model.DeleteNodeTagsResponse;
import com.huaweicloud.sdk.aics.v2.model.DetachNodeInterfaceRequest;
import com.huaweicloud.sdk.aics.v2.model.DetachNodeInterfaceResponse;
import com.huaweicloud.sdk.aics.v2.model.DetachNodeVolumeRequest;
import com.huaweicloud.sdk.aics.v2.model.DetachNodeVolumeResponse;
import com.huaweicloud.sdk.aics.v2.model.ListCapacityEvaluationRequest;
import com.huaweicloud.sdk.aics.v2.model.ListCapacityEvaluationResponse;
import com.huaweicloud.sdk.aics.v2.model.ListClusterCapacityEvaluationRequest;
import com.huaweicloud.sdk.aics.v2.model.ListClusterCapacityEvaluationResponse;
import com.huaweicloud.sdk.aics.v2.model.ListClusterStatisticsRequest;
import com.huaweicloud.sdk.aics.v2.model.ListClusterStatisticsResponse;
import com.huaweicloud.sdk.aics.v2.model.ListClustersRequest;
import com.huaweicloud.sdk.aics.v2.model.ListClustersResponse;
import com.huaweicloud.sdk.aics.v2.model.ListFeatureConfigsRequest;
import com.huaweicloud.sdk.aics.v2.model.ListFeatureConfigsResponse;
import com.huaweicloud.sdk.aics.v2.model.ListHyperGroupCapacityEvaluationRequest;
import com.huaweicloud.sdk.aics.v2.model.ListHyperGroupCapacityEvaluationResponse;
import com.huaweicloud.sdk.aics.v2.model.ListHyperGroupsRequest;
import com.huaweicloud.sdk.aics.v2.model.ListHyperGroupsResponse;
import com.huaweicloud.sdk.aics.v2.model.ListHypernodeTagsRequest;
import com.huaweicloud.sdk.aics.v2.model.ListHypernodeTagsResponse;
import com.huaweicloud.sdk.aics.v2.model.ListHypernodeTypesRequest;
import com.huaweicloud.sdk.aics.v2.model.ListHypernodeTypesResponse;
import com.huaweicloud.sdk.aics.v2.model.ListHypernodesByTagRequest;
import com.huaweicloud.sdk.aics.v2.model.ListHypernodesByTagResponse;
import com.huaweicloud.sdk.aics.v2.model.ListHypernodesRequest;
import com.huaweicloud.sdk.aics.v2.model.ListHypernodesResponse;
import com.huaweicloud.sdk.aics.v2.model.ListImageHypernodeTypeFamiliesRequest;
import com.huaweicloud.sdk.aics.v2.model.ListImageHypernodeTypeFamiliesResponse;
import com.huaweicloud.sdk.aics.v2.model.ListImageNodeTypesRequest;
import com.huaweicloud.sdk.aics.v2.model.ListImageNodeTypesResponse;
import com.huaweicloud.sdk.aics.v2.model.ListImagesRequest;
import com.huaweicloud.sdk.aics.v2.model.ListImagesResponse;
import com.huaweicloud.sdk.aics.v2.model.ListNodeHealthRequest;
import com.huaweicloud.sdk.aics.v2.model.ListNodeHealthResponse;
import com.huaweicloud.sdk.aics.v2.model.ListNodeTagsRequest;
import com.huaweicloud.sdk.aics.v2.model.ListNodeTagsResponse;
import com.huaweicloud.sdk.aics.v2.model.ListNodeTypesRequest;
import com.huaweicloud.sdk.aics.v2.model.ListNodeTypesResponse;
import com.huaweicloud.sdk.aics.v2.model.ListNodesByTagRequest;
import com.huaweicloud.sdk.aics.v2.model.ListNodesByTagResponse;
import com.huaweicloud.sdk.aics.v2.model.ListNodesRequest;
import com.huaweicloud.sdk.aics.v2.model.ListNodesResponse;
import com.huaweicloud.sdk.aics.v2.model.ListOperationsRequest;
import com.huaweicloud.sdk.aics.v2.model.ListOperationsResponse;
import com.huaweicloud.sdk.aics.v2.model.ListProjectHypernodeTagsRequest;
import com.huaweicloud.sdk.aics.v2.model.ListProjectHypernodeTagsResponse;
import com.huaweicloud.sdk.aics.v2.model.ListProjectNodeTagsRequest;
import com.huaweicloud.sdk.aics.v2.model.ListProjectNodeTagsResponse;
import com.huaweicloud.sdk.aics.v2.model.ListScheduledEventsRequest;
import com.huaweicloud.sdk.aics.v2.model.ListScheduledEventsResponse;
import com.huaweicloud.sdk.aics.v2.model.ListSoftwareRequest;
import com.huaweicloud.sdk.aics.v2.model.ListSoftwareResponse;
import com.huaweicloud.sdk.aics.v2.model.ShowClusterRequest;
import com.huaweicloud.sdk.aics.v2.model.ShowClusterResponse;
import com.huaweicloud.sdk.aics.v2.model.ShowHyperGroupRequest;
import com.huaweicloud.sdk.aics.v2.model.ShowHyperGroupResponse;
import com.huaweicloud.sdk.aics.v2.model.ShowHypernodeRequest;
import com.huaweicloud.sdk.aics.v2.model.ShowHypernodeResponse;
import com.huaweicloud.sdk.aics.v2.model.ShowHypernodeTypeRequest;
import com.huaweicloud.sdk.aics.v2.model.ShowHypernodeTypeResponse;
import com.huaweicloud.sdk.aics.v2.model.ShowNodeHealthSummaryRequest;
import com.huaweicloud.sdk.aics.v2.model.ShowNodeHealthSummaryResponse;
import com.huaweicloud.sdk.aics.v2.model.ShowNodeRequest;
import com.huaweicloud.sdk.aics.v2.model.ShowNodeResponse;
import com.huaweicloud.sdk.aics.v2.model.ShowNodeTypeRequest;
import com.huaweicloud.sdk.aics.v2.model.ShowNodeTypeResponse;
import com.huaweicloud.sdk.aics.v2.model.ShowOperationRequest;
import com.huaweicloud.sdk.aics.v2.model.ShowOperationResponse;
import com.huaweicloud.sdk.aics.v2.model.UnbindNodePublicipRequest;
import com.huaweicloud.sdk.aics.v2.model.UnbindNodePublicipResponse;
import com.huaweicloud.sdk.aics.v2.model.UpdateClusterRequest;
import com.huaweicloud.sdk.aics.v2.model.UpdateClusterResponse;
import com.huaweicloud.sdk.aics.v2.model.UpdateHypernodeMetadataRequest;
import com.huaweicloud.sdk.aics.v2.model.UpdateHypernodeMetadataResponse;
import com.huaweicloud.sdk.aics.v2.model.UpdateNodeMetadataRequest;
import com.huaweicloud.sdk.aics.v2.model.UpdateNodeMetadataResponse;
import com.huaweicloud.sdk.core.ClientBuilder;
import com.huaweicloud.sdk.core.HcClient;
import com.huaweicloud.sdk.core.invoker.SyncInvoker;

public class AicsClient {

    protected HcClient hcClient;

    public AicsClient(HcClient hcClient) {
        this.hcClient = hcClient;
    }

    public static ClientBuilder<AicsClient> newBuilder() {
        ClientBuilder<AicsClient> clientBuilder = new ClientBuilder<>(AicsClient::new);
        return clientBuilder;
    }

    /**
     * 查询规格容量评估-ListCapacityEvaluation
     *
     * 在未创建超节点并准备创建超节点时，用户通过指定可用区ID和规格列表查询对应超节点是否还有容量可供创建。
     * node_types和hypernode_types二选一，不可同时传或都不传。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListCapacityEvaluationRequest 请求对象
     * @return ListCapacityEvaluationResponse
     */
    public ListCapacityEvaluationResponse listCapacityEvaluation(ListCapacityEvaluationRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.listCapacityEvaluation);
    }

    /**
     * 查询规格容量评估-ListCapacityEvaluation
     *
     * 在未创建超节点并准备创建超节点时，用户通过指定可用区ID和规格列表查询对应超节点是否还有容量可供创建。
     * node_types和hypernode_types二选一，不可同时传或都不传。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListCapacityEvaluationRequest 请求对象
     * @return SyncInvoker<ListCapacityEvaluationRequest, ListCapacityEvaluationResponse>
     */
    public SyncInvoker<ListCapacityEvaluationRequest, ListCapacityEvaluationResponse> listCapacityEvaluationInvoker(
        ListCapacityEvaluationRequest request) {
        return new SyncInvoker<>(request, AicsMeta.listCapacityEvaluation, hcClient);
    }

    /**
     * 查询集群可售情况--ListClusterCapacityEvaluation
     *
     * 在集群中需要进行超节点扩容时，用户可通过指定集群ID和规格列表查询对应的超节点是否还有容量可供创建。注意如果集群内没有超节点，请使用capacity-evaluation查询。
     * node_types和hypernode_types二选一，不可同时传或都不传。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListClusterCapacityEvaluationRequest 请求对象
     * @return ListClusterCapacityEvaluationResponse
     */
    public ListClusterCapacityEvaluationResponse listClusterCapacityEvaluation(
        ListClusterCapacityEvaluationRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.listClusterCapacityEvaluation);
    }

    /**
     * 查询集群可售情况--ListClusterCapacityEvaluation
     *
     * 在集群中需要进行超节点扩容时，用户可通过指定集群ID和规格列表查询对应的超节点是否还有容量可供创建。注意如果集群内没有超节点，请使用capacity-evaluation查询。
     * node_types和hypernode_types二选一，不可同时传或都不传。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListClusterCapacityEvaluationRequest 请求对象
     * @return SyncInvoker<ListClusterCapacityEvaluationRequest, ListClusterCapacityEvaluationResponse>
     */
    public SyncInvoker<ListClusterCapacityEvaluationRequest, ListClusterCapacityEvaluationResponse> listClusterCapacityEvaluationInvoker(
        ListClusterCapacityEvaluationRequest request) {
        return new SyncInvoker<>(request, AicsMeta.listClusterCapacityEvaluation, hcClient);
    }

    /**
     * 查询超节点组可售情况--ListHyperGroupCapacityEvaluation
     *
     * 在超节点组中需要进行超节点扩容时，通过指定超节点组ID和规格列表查询对应超节点是否还有容量可供创建。注意如果超节点组内没有超节点，请使用capacity-evaluation查询。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListHyperGroupCapacityEvaluationRequest 请求对象
     * @return ListHyperGroupCapacityEvaluationResponse
     */
    public ListHyperGroupCapacityEvaluationResponse listHyperGroupCapacityEvaluation(
        ListHyperGroupCapacityEvaluationRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.listHyperGroupCapacityEvaluation);
    }

    /**
     * 查询超节点组可售情况--ListHyperGroupCapacityEvaluation
     *
     * 在超节点组中需要进行超节点扩容时，通过指定超节点组ID和规格列表查询对应超节点是否还有容量可供创建。注意如果超节点组内没有超节点，请使用capacity-evaluation查询。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListHyperGroupCapacityEvaluationRequest 请求对象
     * @return SyncInvoker<ListHyperGroupCapacityEvaluationRequest, ListHyperGroupCapacityEvaluationResponse>
     */
    public SyncInvoker<ListHyperGroupCapacityEvaluationRequest, ListHyperGroupCapacityEvaluationResponse> listHyperGroupCapacityEvaluationInvoker(
        ListHyperGroupCapacityEvaluationRequest request) {
        return new SyncInvoker<>(request, AicsMeta.listHyperGroupCapacityEvaluation, hcClient);
    }

    /**
     * 创建集群-CreateCluster
     *
     * 在系统中创建一个集群。适用于以下场景：当用户需要创建超节点时可以通过此接口创建集群。接口返回集群ID，可以作为创建超节点的参数之一。创建同名集群时接口将返回相应错误信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateClusterRequest 请求对象
     * @return CreateClusterResponse
     */
    public CreateClusterResponse createCluster(CreateClusterRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.createCluster);
    }

    /**
     * 创建集群-CreateCluster
     *
     * 在系统中创建一个集群。适用于以下场景：当用户需要创建超节点时可以通过此接口创建集群。接口返回集群ID，可以作为创建超节点的参数之一。创建同名集群时接口将返回相应错误信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateClusterRequest 请求对象
     * @return SyncInvoker<CreateClusterRequest, CreateClusterResponse>
     */
    public SyncInvoker<CreateClusterRequest, CreateClusterResponse> createClusterInvoker(CreateClusterRequest request) {
        return new SyncInvoker<>(request, AicsMeta.createCluster, hcClient);
    }

    /**
     * 删除集群-DeleteCluster
     *
     * 通过集群ID删除用户的集群。适用于以下场景：用户删除超节点资源后，如果不继续使用该集群，可以调用此接口删除。删除前需保证集群下没有任何其他关联资源。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteClusterRequest 请求对象
     * @return DeleteClusterResponse
     */
    public DeleteClusterResponse deleteCluster(DeleteClusterRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.deleteCluster);
    }

    /**
     * 删除集群-DeleteCluster
     *
     * 通过集群ID删除用户的集群。适用于以下场景：用户删除超节点资源后，如果不继续使用该集群，可以调用此接口删除。删除前需保证集群下没有任何其他关联资源。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteClusterRequest 请求对象
     * @return SyncInvoker<DeleteClusterRequest, DeleteClusterResponse>
     */
    public SyncInvoker<DeleteClusterRequest, DeleteClusterResponse> deleteClusterInvoker(DeleteClusterRequest request) {
        return new SyncInvoker<>(request, AicsMeta.deleteCluster, hcClient);
    }

    /**
     * 查询集群资源统计-ListClusterStatistics
     *
     * 批量查询指定集群下的资源统计信息，包括超节点数量、超节点子节点数量、单计算节点数量及故障数量。支持通过集群ID列表进行批量查询。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListClusterStatisticsRequest 请求对象
     * @return ListClusterStatisticsResponse
     */
    public ListClusterStatisticsResponse listClusterStatistics(ListClusterStatisticsRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.listClusterStatistics);
    }

    /**
     * 查询集群资源统计-ListClusterStatistics
     *
     * 批量查询指定集群下的资源统计信息，包括超节点数量、超节点子节点数量、单计算节点数量及故障数量。支持通过集群ID列表进行批量查询。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListClusterStatisticsRequest 请求对象
     * @return SyncInvoker<ListClusterStatisticsRequest, ListClusterStatisticsResponse>
     */
    public SyncInvoker<ListClusterStatisticsRequest, ListClusterStatisticsResponse> listClusterStatisticsInvoker(
        ListClusterStatisticsRequest request) {
        return new SyncInvoker<>(request, AicsMeta.listClusterStatistics, hcClient);
    }

    /**
     * 列举集群信息-ListClusters
     *
     * 获取该用户项目下所有的集群信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListClustersRequest 请求对象
     * @return ListClustersResponse
     */
    public ListClustersResponse listClusters(ListClustersRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.listClusters);
    }

    /**
     * 列举集群信息-ListClusters
     *
     * 获取该用户项目下所有的集群信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListClustersRequest 请求对象
     * @return SyncInvoker<ListClustersRequest, ListClustersResponse>
     */
    public SyncInvoker<ListClustersRequest, ListClustersResponse> listClustersInvoker(ListClustersRequest request) {
        return new SyncInvoker<>(request, AicsMeta.listClusters, hcClient);
    }

    /**
     * 获取集群详情-ShowCluster
     *
     * 通过集群ID获取用户的集群详情。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowClusterRequest 请求对象
     * @return ShowClusterResponse
     */
    public ShowClusterResponse showCluster(ShowClusterRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.showCluster);
    }

    /**
     * 获取集群详情-ShowCluster
     *
     * 通过集群ID获取用户的集群详情。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowClusterRequest 请求对象
     * @return SyncInvoker<ShowClusterRequest, ShowClusterResponse>
     */
    public SyncInvoker<ShowClusterRequest, ShowClusterResponse> showClusterInvoker(ShowClusterRequest request) {
        return new SyncInvoker<>(request, AicsMeta.showCluster, hcClient);
    }

    /**
     * 更新集群-UpdateCluster
     *
     * 更新集群名称或描述。支持部分更新，name 和 description 至少传一个。修改名称时校验同 project 下名称不重复。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateClusterRequest 请求对象
     * @return UpdateClusterResponse
     */
    public UpdateClusterResponse updateCluster(UpdateClusterRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.updateCluster);
    }

    /**
     * 更新集群-UpdateCluster
     *
     * 更新集群名称或描述。支持部分更新，name 和 description 至少传一个。修改名称时校验同 project 下名称不重复。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateClusterRequest 请求对象
     * @return SyncInvoker<UpdateClusterRequest, UpdateClusterResponse>
     */
    public SyncInvoker<UpdateClusterRequest, UpdateClusterResponse> updateClusterInvoker(UpdateClusterRequest request) {
        return new SyncInvoker<>(request, AicsMeta.updateCluster, hcClient);
    }

    /**
     * 查询特性配置列表-ListFeatureConfigs
     *
     * 此接口主要功能是查询特性配置列表，可以与Console配合加载不同的功能。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListFeatureConfigsRequest 请求对象
     * @return ListFeatureConfigsResponse
     */
    public ListFeatureConfigsResponse listFeatureConfigs(ListFeatureConfigsRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.listFeatureConfigs);
    }

    /**
     * 查询特性配置列表-ListFeatureConfigs
     *
     * 此接口主要功能是查询特性配置列表，可以与Console配合加载不同的功能。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListFeatureConfigsRequest 请求对象
     * @return SyncInvoker<ListFeatureConfigsRequest, ListFeatureConfigsResponse>
     */
    public SyncInvoker<ListFeatureConfigsRequest, ListFeatureConfigsResponse> listFeatureConfigsInvoker(
        ListFeatureConfigsRequest request) {
        return new SyncInvoker<>(request, AicsMeta.listFeatureConfigs, hcClient);
    }

    /**
     * 创建超节点组-CreateHyperGroup
     *
     * 在指定集群下创建一个超节点组。适用场景：用户需要预先规划多个超节点的通信域。创建同名组（同租户）时返回 409。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateHyperGroupRequest 请求对象
     * @return CreateHyperGroupResponse
     */
    public CreateHyperGroupResponse createHyperGroup(CreateHyperGroupRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.createHyperGroup);
    }

    /**
     * 创建超节点组-CreateHyperGroup
     *
     * 在指定集群下创建一个超节点组。适用场景：用户需要预先规划多个超节点的通信域。创建同名组（同租户）时返回 409。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateHyperGroupRequest 请求对象
     * @return SyncInvoker<CreateHyperGroupRequest, CreateHyperGroupResponse>
     */
    public SyncInvoker<CreateHyperGroupRequest, CreateHyperGroupResponse> createHyperGroupInvoker(
        CreateHyperGroupRequest request) {
        return new SyncInvoker<>(request, AicsMeta.createHyperGroup, hcClient);
    }

    /**
     * 删除超节点组-DeleteHyperGroup
     *
     * 通过超节点组ID删除超节点组。组内仍包含超节点时返回 403 Forbidden。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteHyperGroupRequest 请求对象
     * @return DeleteHyperGroupResponse
     */
    public DeleteHyperGroupResponse deleteHyperGroup(DeleteHyperGroupRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.deleteHyperGroup);
    }

    /**
     * 删除超节点组-DeleteHyperGroup
     *
     * 通过超节点组ID删除超节点组。组内仍包含超节点时返回 403 Forbidden。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteHyperGroupRequest 请求对象
     * @return SyncInvoker<DeleteHyperGroupRequest, DeleteHyperGroupResponse>
     */
    public SyncInvoker<DeleteHyperGroupRequest, DeleteHyperGroupResponse> deleteHyperGroupInvoker(
        DeleteHyperGroupRequest request) {
        return new SyncInvoker<>(request, AicsMeta.deleteHyperGroup, hcClient);
    }

    /**
     * 查询超节点组列表-ListHyperGroups
     *
     * 查询指定项目下的超节点组列表，支持通过id和cluster_id筛选，支持分页。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListHyperGroupsRequest 请求对象
     * @return ListHyperGroupsResponse
     */
    public ListHyperGroupsResponse listHyperGroups(ListHyperGroupsRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.listHyperGroups);
    }

    /**
     * 查询超节点组列表-ListHyperGroups
     *
     * 查询指定项目下的超节点组列表，支持通过id和cluster_id筛选，支持分页。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListHyperGroupsRequest 请求对象
     * @return SyncInvoker<ListHyperGroupsRequest, ListHyperGroupsResponse>
     */
    public SyncInvoker<ListHyperGroupsRequest, ListHyperGroupsResponse> listHyperGroupsInvoker(
        ListHyperGroupsRequest request) {
        return new SyncInvoker<>(request, AicsMeta.listHyperGroups, hcClient);
    }

    /**
     * 获取超节点组详情-ShowHyperGroup
     *
     * 通过超节点组ID获取超节点组详情。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowHyperGroupRequest 请求对象
     * @return ShowHyperGroupResponse
     */
    public ShowHyperGroupResponse showHyperGroup(ShowHyperGroupRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.showHyperGroup);
    }

    /**
     * 获取超节点组详情-ShowHyperGroup
     *
     * 通过超节点组ID获取超节点组详情。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowHyperGroupRequest 请求对象
     * @return SyncInvoker<ShowHyperGroupRequest, ShowHyperGroupResponse>
     */
    public SyncInvoker<ShowHyperGroupRequest, ShowHyperGroupResponse> showHyperGroupInvoker(
        ShowHyperGroupRequest request) {
        return new SyncInvoker<>(request, AicsMeta.showHyperGroup, hcClient);
    }

    /**
     * 创建超节点-CreateHypernode
     *
     * 创建超节点。适用于以下场景：用户需要一次性创建多台同规格超节点计算资源时，可通过此接口批量创建。创建前需确保已创建集群或超节点组。
     * 包周期创建返回订单ID，可通过订单ID在CBC控制台查看订单详情。按需创建无CBC订单号，响应不返回order_id，仅返回batch_id。
     * 当成功发放数量低于1时，整体失败并退款。
     * 超节点的登录鉴权方式包括两种：密钥对、密码。为安全起见，推荐使用密钥对方式。 - 密钥对 指使用密钥对作为超节点的鉴权方式。 接口调用方法：使用keypair_name字段，指定超节点登录时使用的密钥文件。 - 密码 指使用设置初始密码方式作为超节点的鉴权方式，此时，您可以通过用户名密码方式登录超节点，Linux操作系统时为root用户的初始密码。 接口调用方法：使用admin_password字段，指定管理员账号的初始登录密码。 对于镜像已安装Cloud-init的Linux云服务器，如果需要使用密文密码，可以使用user_data字段进行密码注入。 (user_data字段和admin_password字段互斥，不能同时传入。) - 镜像密码 使用Linux操作系统私有镜像创建云服务器，支持使用私有镜像的密码。 接口调用方法：使用预设密码的私有镜像，无需指定keypair_name、admin_password字段。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateHypernodeRequest 请求对象
     * @return CreateHypernodeResponse
     */
    public CreateHypernodeResponse createHypernode(CreateHypernodeRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.createHypernode);
    }

    /**
     * 创建超节点-CreateHypernode
     *
     * 创建超节点。适用于以下场景：用户需要一次性创建多台同规格超节点计算资源时，可通过此接口批量创建。创建前需确保已创建集群或超节点组。
     * 包周期创建返回订单ID，可通过订单ID在CBC控制台查看订单详情。按需创建无CBC订单号，响应不返回order_id，仅返回batch_id。
     * 当成功发放数量低于1时，整体失败并退款。
     * 超节点的登录鉴权方式包括两种：密钥对、密码。为安全起见，推荐使用密钥对方式。 - 密钥对 指使用密钥对作为超节点的鉴权方式。 接口调用方法：使用keypair_name字段，指定超节点登录时使用的密钥文件。 - 密码 指使用设置初始密码方式作为超节点的鉴权方式，此时，您可以通过用户名密码方式登录超节点，Linux操作系统时为root用户的初始密码。 接口调用方法：使用admin_password字段，指定管理员账号的初始登录密码。 对于镜像已安装Cloud-init的Linux云服务器，如果需要使用密文密码，可以使用user_data字段进行密码注入。 (user_data字段和admin_password字段互斥，不能同时传入。) - 镜像密码 使用Linux操作系统私有镜像创建云服务器，支持使用私有镜像的密码。 接口调用方法：使用预设密码的私有镜像，无需指定keypair_name、admin_password字段。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateHypernodeRequest 请求对象
     * @return SyncInvoker<CreateHypernodeRequest, CreateHypernodeResponse>
     */
    public SyncInvoker<CreateHypernodeRequest, CreateHypernodeResponse> createHypernodeInvoker(
        CreateHypernodeRequest request) {
        return new SyncInvoker<>(request, AicsMeta.createHypernode, hcClient);
    }

    /**
     * 删除按需超节点-DeleteHypernode
     *
     * 删除按需超节点。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteHypernodeRequest 请求对象
     * @return DeleteHypernodeResponse
     */
    public DeleteHypernodeResponse deleteHypernode(DeleteHypernodeRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.deleteHypernode);
    }

    /**
     * 删除按需超节点-DeleteHypernode
     *
     * 删除按需超节点。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteHypernodeRequest 请求对象
     * @return SyncInvoker<DeleteHypernodeRequest, DeleteHypernodeResponse>
     */
    public SyncInvoker<DeleteHypernodeRequest, DeleteHypernodeResponse> deleteHypernodeInvoker(
        DeleteHypernodeRequest request) {
        return new SyncInvoker<>(request, AicsMeta.deleteHypernode, hcClient);
    }

    /**
     * 删除超节点元数据-DeleteHypernodeMetadata
     *
     * 删除超节点的指定元数据key。超节点存在但key不存在时静默返回204。
     * 不允许删除黑名单中的key或以_sys_开头的key。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteHypernodeMetadataRequest 请求对象
     * @return DeleteHypernodeMetadataResponse
     */
    public DeleteHypernodeMetadataResponse deleteHypernodeMetadata(DeleteHypernodeMetadataRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.deleteHypernodeMetadata);
    }

    /**
     * 删除超节点元数据-DeleteHypernodeMetadata
     *
     * 删除超节点的指定元数据key。超节点存在但key不存在时静默返回204。
     * 不允许删除黑名单中的key或以_sys_开头的key。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteHypernodeMetadataRequest 请求对象
     * @return SyncInvoker<DeleteHypernodeMetadataRequest, DeleteHypernodeMetadataResponse>
     */
    public SyncInvoker<DeleteHypernodeMetadataRequest, DeleteHypernodeMetadataResponse> deleteHypernodeMetadataInvoker(
        DeleteHypernodeMetadataRequest request) {
        return new SyncInvoker<>(request, AicsMeta.deleteHypernodeMetadata, hcClient);
    }

    /**
     * 列举超节点信息-ListHypernodes
     *
     * 获取该用户项目下所有的超节点信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListHypernodesRequest 请求对象
     * @return ListHypernodesResponse
     */
    public ListHypernodesResponse listHypernodes(ListHypernodesRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.listHypernodes);
    }

    /**
     * 列举超节点信息-ListHypernodes
     *
     * 获取该用户项目下所有的超节点信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListHypernodesRequest 请求对象
     * @return SyncInvoker<ListHypernodesRequest, ListHypernodesResponse>
     */
    public SyncInvoker<ListHypernodesRequest, ListHypernodesResponse> listHypernodesInvoker(
        ListHypernodesRequest request) {
        return new SyncInvoker<>(request, AicsMeta.listHypernodes, hcClient);
    }

    /**
     * 查询超节点详情-ShowHypernode
     *
     * 通过超节点ID获取超节点详情。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowHypernodeRequest 请求对象
     * @return ShowHypernodeResponse
     */
    public ShowHypernodeResponse showHypernode(ShowHypernodeRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.showHypernode);
    }

    /**
     * 查询超节点详情-ShowHypernode
     *
     * 通过超节点ID获取超节点详情。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowHypernodeRequest 请求对象
     * @return SyncInvoker<ShowHypernodeRequest, ShowHypernodeResponse>
     */
    public SyncInvoker<ShowHypernodeRequest, ShowHypernodeResponse> showHypernodeInvoker(ShowHypernodeRequest request) {
        return new SyncInvoker<>(request, AicsMeta.showHypernode, hcClient);
    }

    /**
     * 更新超节点元数据-UpdateHypernodeMetadata
     *
     * 更新超节点元数据。已存在的key更新value，不存在的key新增（非全量替换）。
     * 单次请求最多10个键值对，更新后metadata总数不能超过80。
     * 不允许传入黑名单中的key或以_sys_开头的key。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateHypernodeMetadataRequest 请求对象
     * @return UpdateHypernodeMetadataResponse
     */
    public UpdateHypernodeMetadataResponse updateHypernodeMetadata(UpdateHypernodeMetadataRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.updateHypernodeMetadata);
    }

    /**
     * 更新超节点元数据-UpdateHypernodeMetadata
     *
     * 更新超节点元数据。已存在的key更新value，不存在的key新增（非全量替换）。
     * 单次请求最多10个键值对，更新后metadata总数不能超过80。
     * 不允许传入黑名单中的key或以_sys_开头的key。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateHypernodeMetadataRequest 请求对象
     * @return SyncInvoker<UpdateHypernodeMetadataRequest, UpdateHypernodeMetadataResponse>
     */
    public SyncInvoker<UpdateHypernodeMetadataRequest, UpdateHypernodeMetadataResponse> updateHypernodeMetadataInvoker(
        UpdateHypernodeMetadataRequest request) {
        return new SyncInvoker<>(request, AicsMeta.updateHypernodeMetadata, hcClient);
    }

    /**
     * 按标签条件统计超节点数量-CountHypernodesByTag
     *
     * 按标签条件统计超节点数量接口，用于根据标签、资源名称或资源 ID 等组合条件，统计指定项目下符合条件的超节点实例总数。
     * 该接口适用于以下场景：仅需获取匹配资源数量、无需分页列表时的快速统计。请求体过滤条件与按标签分页查询超节点列表接口相同。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CountHypernodesByTagRequest 请求对象
     * @return CountHypernodesByTagResponse
     */
    public CountHypernodesByTagResponse countHypernodesByTag(CountHypernodesByTagRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.countHypernodesByTag);
    }

    /**
     * 按标签条件统计超节点数量-CountHypernodesByTag
     *
     * 按标签条件统计超节点数量接口，用于根据标签、资源名称或资源 ID 等组合条件，统计指定项目下符合条件的超节点实例总数。
     * 该接口适用于以下场景：仅需获取匹配资源数量、无需分页列表时的快速统计。请求体过滤条件与按标签分页查询超节点列表接口相同。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CountHypernodesByTagRequest 请求对象
     * @return SyncInvoker<CountHypernodesByTagRequest, CountHypernodesByTagResponse>
     */
    public SyncInvoker<CountHypernodesByTagRequest, CountHypernodesByTagResponse> countHypernodesByTagInvoker(
        CountHypernodesByTagRequest request) {
        return new SyncInvoker<>(request, AicsMeta.countHypernodesByTag, hcClient);
    }

    /**
     * 创建或覆盖超节点标签-CreateHypernodeTags
     *
     * 创建或覆盖超节点标签接口，用于为指定超节点实例批量创建或覆盖用户标签。若标签键已存在则更新其取值，若不存在则新增标签。
     * 该接口适用于以下场景：为超节点打标签以便分类管理、批量更新已有标签取值等。单次请求中标签键不可重复，单资源用户标签数量上限为 20 个。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateHypernodeTagsRequest 请求对象
     * @return CreateHypernodeTagsResponse
     */
    public CreateHypernodeTagsResponse createHypernodeTags(CreateHypernodeTagsRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.createHypernodeTags);
    }

    /**
     * 创建或覆盖超节点标签-CreateHypernodeTags
     *
     * 创建或覆盖超节点标签接口，用于为指定超节点实例批量创建或覆盖用户标签。若标签键已存在则更新其取值，若不存在则新增标签。
     * 该接口适用于以下场景：为超节点打标签以便分类管理、批量更新已有标签取值等。单次请求中标签键不可重复，单资源用户标签数量上限为 20 个。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateHypernodeTagsRequest 请求对象
     * @return SyncInvoker<CreateHypernodeTagsRequest, CreateHypernodeTagsResponse>
     */
    public SyncInvoker<CreateHypernodeTagsRequest, CreateHypernodeTagsResponse> createHypernodeTagsInvoker(
        CreateHypernodeTagsRequest request) {
        return new SyncInvoker<>(request, AicsMeta.createHypernodeTags, hcClient);
    }

    /**
     * 删除超节点标签-DeleteHypernodeTags
     *
     * 删除超节点标签接口，用于为指定超节点实例批量删除用户标签，按请求体中的标签键删除对应标签。
     * 该接口适用于以下场景：清理不再使用的标签、批量解绑标签等。若待删除的标签不存在，接口仍返回成功（幂等）；删除场景仅校验标签键非空。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteHypernodeTagsRequest 请求对象
     * @return DeleteHypernodeTagsResponse
     */
    public DeleteHypernodeTagsResponse deleteHypernodeTags(DeleteHypernodeTagsRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.deleteHypernodeTags);
    }

    /**
     * 删除超节点标签-DeleteHypernodeTags
     *
     * 删除超节点标签接口，用于为指定超节点实例批量删除用户标签，按请求体中的标签键删除对应标签。
     * 该接口适用于以下场景：清理不再使用的标签、批量解绑标签等。若待删除的标签不存在，接口仍返回成功（幂等）；删除场景仅校验标签键非空。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteHypernodeTagsRequest 请求对象
     * @return SyncInvoker<DeleteHypernodeTagsRequest, DeleteHypernodeTagsResponse>
     */
    public SyncInvoker<DeleteHypernodeTagsRequest, DeleteHypernodeTagsResponse> deleteHypernodeTagsInvoker(
        DeleteHypernodeTagsRequest request) {
        return new SyncInvoker<>(request, AicsMeta.deleteHypernodeTags, hcClient);
    }

    /**
     * 查询超节点标签-ListHypernodeTags
     *
     * 查询超节点标签接口，用于获取指定超节点实例上已绑定的全部用户标签。
     * 该接口适用于以下场景：查看单个超节点的标签详情、标签变更前的核对等。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListHypernodeTagsRequest 请求对象
     * @return ListHypernodeTagsResponse
     */
    public ListHypernodeTagsResponse listHypernodeTags(ListHypernodeTagsRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.listHypernodeTags);
    }

    /**
     * 查询超节点标签-ListHypernodeTags
     *
     * 查询超节点标签接口，用于获取指定超节点实例上已绑定的全部用户标签。
     * 该接口适用于以下场景：查看单个超节点的标签详情、标签变更前的核对等。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListHypernodeTagsRequest 请求对象
     * @return SyncInvoker<ListHypernodeTagsRequest, ListHypernodeTagsResponse>
     */
    public SyncInvoker<ListHypernodeTagsRequest, ListHypernodeTagsResponse> listHypernodeTagsInvoker(
        ListHypernodeTagsRequest request) {
        return new SyncInvoker<>(request, AicsMeta.listHypernodeTags, hcClient);
    }

    /**
     * 按标签条件分页查询超节点列表-ListHypernodesByTag
     *
     * 按标签条件分页查询超节点列表接口，用于根据标签、资源名称或资源 ID 等组合条件，分页查询指定项目下符合条件的超节点实例列表。
     * 该接口适用于以下场景：控制台按标签筛选超节点、导出满足条件的资源清单等。请求体过滤条件与统计接口相同，分页通过 query 参数 limit、offset 控制。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListHypernodesByTagRequest 请求对象
     * @return ListHypernodesByTagResponse
     */
    public ListHypernodesByTagResponse listHypernodesByTag(ListHypernodesByTagRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.listHypernodesByTag);
    }

    /**
     * 按标签条件分页查询超节点列表-ListHypernodesByTag
     *
     * 按标签条件分页查询超节点列表接口，用于根据标签、资源名称或资源 ID 等组合条件，分页查询指定项目下符合条件的超节点实例列表。
     * 该接口适用于以下场景：控制台按标签筛选超节点、导出满足条件的资源清单等。请求体过滤条件与统计接口相同，分页通过 query 参数 limit、offset 控制。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListHypernodesByTagRequest 请求对象
     * @return SyncInvoker<ListHypernodesByTagRequest, ListHypernodesByTagResponse>
     */
    public SyncInvoker<ListHypernodesByTagRequest, ListHypernodesByTagResponse> listHypernodesByTagInvoker(
        ListHypernodesByTagRequest request) {
        return new SyncInvoker<>(request, AicsMeta.listHypernodesByTag, hcClient);
    }

    /**
     * 查询项目下超节点已使用的标签-ListProjectHypernodeTags
     *
     * 查询项目下超节点已使用标签接口，用于获取指定项目中所有超节点资源已绑定的标签，并按标签键聚合返回各键下出现过的取值集合。
     * 该接口适用于以下场景：控制台标签输入联想、查看项目内标签使用情况、配置标签策略前的标签盘点等。
     * 查询完成后，将返回标签键列表及每个键对应的取值去重集合。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListProjectHypernodeTagsRequest 请求对象
     * @return ListProjectHypernodeTagsResponse
     */
    public ListProjectHypernodeTagsResponse listProjectHypernodeTags(ListProjectHypernodeTagsRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.listProjectHypernodeTags);
    }

    /**
     * 查询项目下超节点已使用的标签-ListProjectHypernodeTags
     *
     * 查询项目下超节点已使用标签接口，用于获取指定项目中所有超节点资源已绑定的标签，并按标签键聚合返回各键下出现过的取值集合。
     * 该接口适用于以下场景：控制台标签输入联想、查看项目内标签使用情况、配置标签策略前的标签盘点等。
     * 查询完成后，将返回标签键列表及每个键对应的取值去重集合。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListProjectHypernodeTagsRequest 请求对象
     * @return SyncInvoker<ListProjectHypernodeTagsRequest, ListProjectHypernodeTagsResponse>
     */
    public SyncInvoker<ListProjectHypernodeTagsRequest, ListProjectHypernodeTagsResponse> listProjectHypernodeTagsInvoker(
        ListProjectHypernodeTagsRequest request) {
        return new SyncInvoker<>(request, AicsMeta.listProjectHypernodeTags, hcClient);
    }

    /**
     * 查询超节点规格列表-ListHypernodeTypes
     *
     * 查询指定项目下当前用户可见的超节点规格列表，仅返回有权限访问的规格。
     * 接口保障最终一致性。该接口为公开接口，需要用户Token鉴权。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListHypernodeTypesRequest 请求对象
     * @return ListHypernodeTypesResponse
     */
    public ListHypernodeTypesResponse listHypernodeTypes(ListHypernodeTypesRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.listHypernodeTypes);
    }

    /**
     * 查询超节点规格列表-ListHypernodeTypes
     *
     * 查询指定项目下当前用户可见的超节点规格列表，仅返回有权限访问的规格。
     * 接口保障最终一致性。该接口为公开接口，需要用户Token鉴权。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListHypernodeTypesRequest 请求对象
     * @return SyncInvoker<ListHypernodeTypesRequest, ListHypernodeTypesResponse>
     */
    public SyncInvoker<ListHypernodeTypesRequest, ListHypernodeTypesResponse> listHypernodeTypesInvoker(
        ListHypernodeTypesRequest request) {
        return new SyncInvoker<>(request, AicsMeta.listHypernodeTypes, hcClient);
    }

    /**
     * 查询超节点规格详情-ShowHypernodeType
     *
     * 查询指定超节点规格的详细信息，仅返回当前用户有权限访问的规格。
     * 接口保障强一致性。该接口为公开接口，需要用户Token鉴权。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowHypernodeTypeRequest 请求对象
     * @return ShowHypernodeTypeResponse
     */
    public ShowHypernodeTypeResponse showHypernodeType(ShowHypernodeTypeRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.showHypernodeType);
    }

    /**
     * 查询超节点规格详情-ShowHypernodeType
     *
     * 查询指定超节点规格的详细信息，仅返回当前用户有权限访问的规格。
     * 接口保障强一致性。该接口为公开接口，需要用户Token鉴权。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowHypernodeTypeRequest 请求对象
     * @return SyncInvoker<ShowHypernodeTypeRequest, ShowHypernodeTypeResponse>
     */
    public SyncInvoker<ShowHypernodeTypeRequest, ShowHypernodeTypeResponse> showHypernodeTypeInvoker(
        ShowHypernodeTypeRequest request) {
        return new SyncInvoker<>(request, AicsMeta.showHypernodeType, hcClient);
    }

    /**
     * 查询镜像规格族-ListImageHypernodeTypeFamilies
     *
     * 查询指定镜像支持的超节点规格族列表。
     * 该接口适用于以下场景：当用户需要了解某个镜像支持哪些超节点规格族时，可通过此接口查询。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListImageHypernodeTypeFamiliesRequest 请求对象
     * @return ListImageHypernodeTypeFamiliesResponse
     */
    public ListImageHypernodeTypeFamiliesResponse listImageHypernodeTypeFamilies(
        ListImageHypernodeTypeFamiliesRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.listImageHypernodeTypeFamilies);
    }

    /**
     * 查询镜像规格族-ListImageHypernodeTypeFamilies
     *
     * 查询指定镜像支持的超节点规格族列表。
     * 该接口适用于以下场景：当用户需要了解某个镜像支持哪些超节点规格族时，可通过此接口查询。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListImageHypernodeTypeFamiliesRequest 请求对象
     * @return SyncInvoker<ListImageHypernodeTypeFamiliesRequest, ListImageHypernodeTypeFamiliesResponse>
     */
    public SyncInvoker<ListImageHypernodeTypeFamiliesRequest, ListImageHypernodeTypeFamiliesResponse> listImageHypernodeTypeFamiliesInvoker(
        ListImageHypernodeTypeFamiliesRequest request) {
        return new SyncInvoker<>(request, AicsMeta.listImageHypernodeTypeFamilies, hcClient);
    }

    /**
     * 查询镜像节点规格-ListImageNodeTypes
     *
     * 查询指定镜像支持的节点规格列表。
     * 该接口适用于以下场景：当用户需要了解某个镜像支持哪些节点规格时，可通过此接口查询。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListImageNodeTypesRequest 请求对象
     * @return ListImageNodeTypesResponse
     */
    public ListImageNodeTypesResponse listImageNodeTypes(ListImageNodeTypesRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.listImageNodeTypes);
    }

    /**
     * 查询镜像节点规格-ListImageNodeTypes
     *
     * 查询指定镜像支持的节点规格列表。
     * 该接口适用于以下场景：当用户需要了解某个镜像支持哪些节点规格时，可通过此接口查询。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListImageNodeTypesRequest 请求对象
     * @return SyncInvoker<ListImageNodeTypesRequest, ListImageNodeTypesResponse>
     */
    public SyncInvoker<ListImageNodeTypesRequest, ListImageNodeTypesResponse> listImageNodeTypesInvoker(
        ListImageNodeTypesRequest request) {
        return new SyncInvoker<>(request, AicsMeta.listImageNodeTypes, hcClient);
    }

    /**
     * 查询镜像列表-ListImages
     *
     * 查询支持的镜像列表接口用于根据指定条件分页查询满足条件的所有镜像(不包含私有镜像)。
     * 该接口适用于以下场景：当用户需要查找特定镜像或选择合适的镜像版本进行部署时，可通过此接口获取符合条件的镜像列表。
     * 使用该接口的前提条件是镜像仓库已存在且用户具有访问权限。查询操作完成后，将返回满足条件的镜像列表，包括IMS镜像ID、名称、架构、状态等。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListImagesRequest 请求对象
     * @return ListImagesResponse
     */
    public ListImagesResponse listImages(ListImagesRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.listImages);
    }

    /**
     * 查询镜像列表-ListImages
     *
     * 查询支持的镜像列表接口用于根据指定条件分页查询满足条件的所有镜像(不包含私有镜像)。
     * 该接口适用于以下场景：当用户需要查找特定镜像或选择合适的镜像版本进行部署时，可通过此接口获取符合条件的镜像列表。
     * 使用该接口的前提条件是镜像仓库已存在且用户具有访问权限。查询操作完成后，将返回满足条件的镜像列表，包括IMS镜像ID、名称、架构、状态等。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListImagesRequest 请求对象
     * @return SyncInvoker<ListImagesRequest, ListImagesResponse>
     */
    public SyncInvoker<ListImagesRequest, ListImagesResponse> listImagesInvoker(ListImagesRequest request) {
        return new SyncInvoker<>(request, AicsMeta.listImages, hcClient);
    }

    /**
     * 节点绑定VPC网卡-AttachNodeInterface
     *
     * 节点绑定VPC网卡
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AttachNodeInterfaceRequest 请求对象
     * @return AttachNodeInterfaceResponse
     */
    public AttachNodeInterfaceResponse attachNodeInterface(AttachNodeInterfaceRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.attachNodeInterface);
    }

    /**
     * 节点绑定VPC网卡-AttachNodeInterface
     *
     * 节点绑定VPC网卡
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AttachNodeInterfaceRequest 请求对象
     * @return SyncInvoker<AttachNodeInterfaceRequest, AttachNodeInterfaceResponse>
     */
    public SyncInvoker<AttachNodeInterfaceRequest, AttachNodeInterfaceResponse> attachNodeInterfaceInvoker(
        AttachNodeInterfaceRequest request) {
        return new SyncInvoker<>(request, AicsMeta.attachNodeInterface, hcClient);
    }

    /**
     * 节点绑定磁盘-AttachNodeVolume
     *
     * 节点绑定磁盘
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AttachNodeVolumeRequest 请求对象
     * @return AttachNodeVolumeResponse
     */
    public AttachNodeVolumeResponse attachNodeVolume(AttachNodeVolumeRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.attachNodeVolume);
    }

    /**
     * 节点绑定磁盘-AttachNodeVolume
     *
     * 节点绑定磁盘
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AttachNodeVolumeRequest 请求对象
     * @return SyncInvoker<AttachNodeVolumeRequest, AttachNodeVolumeResponse>
     */
    public SyncInvoker<AttachNodeVolumeRequest, AttachNodeVolumeResponse> attachNodeVolumeInvoker(
        AttachNodeVolumeRequest request) {
        return new SyncInvoker<>(request, AicsMeta.attachNodeVolume, hcClient);
    }

    /**
     * 批量创建节点-BatchCreateNodes
     *
     * 批量创建节点。适用于以下场景：用户需要创建独立的节点时，可通过此接口创建。
     * 节点不隶属于任何超节点。
     * 支持批量创建。包周期创建返回订单ID，可通过订单ID在CBC控制台查看订单详情。按需创建无CBC订单号，响应不返回order_id，仅返回batch_id。
     * 节点的登录鉴权方式包括两种：密钥对、密码。为安全起见，推荐使用密钥对方式。 - 密钥对 指使用密钥对作为节点的鉴权方式。 接口调用方法：使用keypair_name字段，指定节点登录时使用的密钥文件。 - 密码 指使用设置初始密码方式作为节点的鉴权方式，此时，您可以通过用户名密码方式登录节点，Linux操作系统时为root用户的初始密码。 接口调用方法：使用admin_password字段，指定管理员账号的初始登录密码。 对于镜像已安装Cloud-init的Linux云服务器，如果需要使用密文密码，可以使用user_data字段进行密码注入。 (user_data字段和admin_password字段互斥，不能同时传入。) - 镜像密码 使用Linux操作系统私有镜像创建云服务器，支持使用私有镜像的密码。 接口调用方法：使用预设密码的私有镜像，无需指定keypair_name、admin_password字段。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchCreateNodesRequest 请求对象
     * @return BatchCreateNodesResponse
     */
    public BatchCreateNodesResponse batchCreateNodes(BatchCreateNodesRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.batchCreateNodes);
    }

    /**
     * 批量创建节点-BatchCreateNodes
     *
     * 批量创建节点。适用于以下场景：用户需要创建独立的节点时，可通过此接口创建。
     * 节点不隶属于任何超节点。
     * 支持批量创建。包周期创建返回订单ID，可通过订单ID在CBC控制台查看订单详情。按需创建无CBC订单号，响应不返回order_id，仅返回batch_id。
     * 节点的登录鉴权方式包括两种：密钥对、密码。为安全起见，推荐使用密钥对方式。 - 密钥对 指使用密钥对作为节点的鉴权方式。 接口调用方法：使用keypair_name字段，指定节点登录时使用的密钥文件。 - 密码 指使用设置初始密码方式作为节点的鉴权方式，此时，您可以通过用户名密码方式登录节点，Linux操作系统时为root用户的初始密码。 接口调用方法：使用admin_password字段，指定管理员账号的初始登录密码。 对于镜像已安装Cloud-init的Linux云服务器，如果需要使用密文密码，可以使用user_data字段进行密码注入。 (user_data字段和admin_password字段互斥，不能同时传入。) - 镜像密码 使用Linux操作系统私有镜像创建云服务器，支持使用私有镜像的密码。 接口调用方法：使用预设密码的私有镜像，无需指定keypair_name、admin_password字段。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchCreateNodesRequest 请求对象
     * @return SyncInvoker<BatchCreateNodesRequest, BatchCreateNodesResponse>
     */
    public SyncInvoker<BatchCreateNodesRequest, BatchCreateNodesResponse> batchCreateNodesInvoker(
        BatchCreateNodesRequest request) {
        return new SyncInvoker<>(request, AicsMeta.batchCreateNodes, hcClient);
    }

    /**
     * 批量删除按需节点-BatchDeleteNodes
     *
     * 批量删除按需（postPaid）独立节点，独立节点不隶属于任何超节点。
     * status为ERROR/STARTING/STOPPING/REBOOTING/RUNNING/STOPPED允许删除，status为REIMAGING/REINSTALLING/TERMINATING并且携带status_reason时允许删除，其余状态不可删除。
     * 单次最多删除50个节点。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchDeleteNodesRequest 请求对象
     * @return BatchDeleteNodesResponse
     */
    public BatchDeleteNodesResponse batchDeleteNodes(BatchDeleteNodesRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.batchDeleteNodes);
    }

    /**
     * 批量删除按需节点-BatchDeleteNodes
     *
     * 批量删除按需（postPaid）独立节点，独立节点不隶属于任何超节点。
     * status为ERROR/STARTING/STOPPING/REBOOTING/RUNNING/STOPPED允许删除，status为REIMAGING/REINSTALLING/TERMINATING并且携带status_reason时允许删除，其余状态不可删除。
     * 单次最多删除50个节点。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchDeleteNodesRequest 请求对象
     * @return SyncInvoker<BatchDeleteNodesRequest, BatchDeleteNodesResponse>
     */
    public SyncInvoker<BatchDeleteNodesRequest, BatchDeleteNodesResponse> batchDeleteNodesInvoker(
        BatchDeleteNodesRequest request) {
        return new SyncInvoker<>(request, AicsMeta.batchDeleteNodes, hcClient);
    }

    /**
     * 节点批量重启-BatchRebootNodes
     *
     * 节点批量重启
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchRebootNodesRequest 请求对象
     * @return BatchRebootNodesResponse
     */
    public BatchRebootNodesResponse batchRebootNodes(BatchRebootNodesRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.batchRebootNodes);
    }

    /**
     * 节点批量重启-BatchRebootNodes
     *
     * 节点批量重启
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchRebootNodesRequest 请求对象
     * @return SyncInvoker<BatchRebootNodesRequest, BatchRebootNodesResponse>
     */
    public SyncInvoker<BatchRebootNodesRequest, BatchRebootNodesResponse> batchRebootNodesInvoker(
        BatchRebootNodesRequest request) {
        return new SyncInvoker<>(request, AicsMeta.batchRebootNodes, hcClient);
    }

    /**
     * 节点批量切换操作系统-BatchReimageNodes
     *
     * 节点批量切换操作系统
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchReimageNodesRequest 请求对象
     * @return BatchReimageNodesResponse
     */
    public BatchReimageNodesResponse batchReimageNodes(BatchReimageNodesRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.batchReimageNodes);
    }

    /**
     * 节点批量切换操作系统-BatchReimageNodes
     *
     * 节点批量切换操作系统
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchReimageNodesRequest 请求对象
     * @return SyncInvoker<BatchReimageNodesRequest, BatchReimageNodesResponse>
     */
    public SyncInvoker<BatchReimageNodesRequest, BatchReimageNodesResponse> batchReimageNodesInvoker(
        BatchReimageNodesRequest request) {
        return new SyncInvoker<>(request, AicsMeta.batchReimageNodes, hcClient);
    }

    /**
     * 节点批量重装操作系统-BatchReinstallNodes
     *
     * 节点批量重装操作系统
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchReinstallNodesRequest 请求对象
     * @return BatchReinstallNodesResponse
     */
    public BatchReinstallNodesResponse batchReinstallNodes(BatchReinstallNodesRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.batchReinstallNodes);
    }

    /**
     * 节点批量重装操作系统-BatchReinstallNodes
     *
     * 节点批量重装操作系统
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchReinstallNodesRequest 请求对象
     * @return SyncInvoker<BatchReinstallNodesRequest, BatchReinstallNodesResponse>
     */
    public SyncInvoker<BatchReinstallNodesRequest, BatchReinstallNodesResponse> batchReinstallNodesInvoker(
        BatchReinstallNodesRequest request) {
        return new SyncInvoker<>(request, AicsMeta.batchReinstallNodes, hcClient);
    }

    /**
     * 节点批量开机--BatchStartNodes
     *
     * 节点批量开机
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchStartNodesRequest 请求对象
     * @return BatchStartNodesResponse
     */
    public BatchStartNodesResponse batchStartNodes(BatchStartNodesRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.batchStartNodes);
    }

    /**
     * 节点批量开机--BatchStartNodes
     *
     * 节点批量开机
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchStartNodesRequest 请求对象
     * @return SyncInvoker<BatchStartNodesRequest, BatchStartNodesResponse>
     */
    public SyncInvoker<BatchStartNodesRequest, BatchStartNodesResponse> batchStartNodesInvoker(
        BatchStartNodesRequest request) {
        return new SyncInvoker<>(request, AicsMeta.batchStartNodes, hcClient);
    }

    /**
     * 节点批量关机-BatchStopNodes
     *
     * 节点批量关机接口
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchStopNodesRequest 请求对象
     * @return BatchStopNodesResponse
     */
    public BatchStopNodesResponse batchStopNodes(BatchStopNodesRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.batchStopNodes);
    }

    /**
     * 节点批量关机-BatchStopNodes
     *
     * 节点批量关机接口
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchStopNodesRequest 请求对象
     * @return SyncInvoker<BatchStopNodesRequest, BatchStopNodesResponse>
     */
    public SyncInvoker<BatchStopNodesRequest, BatchStopNodesResponse> batchStopNodesInvoker(
        BatchStopNodesRequest request) {
        return new SyncInvoker<>(request, AicsMeta.batchStopNodes, hcClient);
    }

    /**
     * 节点绑定EIP-BindNodePublicip
     *
     * 节点绑定弹性公网IP
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BindNodePublicipRequest 请求对象
     * @return BindNodePublicipResponse
     */
    public BindNodePublicipResponse bindNodePublicip(BindNodePublicipRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.bindNodePublicip);
    }

    /**
     * 节点绑定EIP-BindNodePublicip
     *
     * 节点绑定弹性公网IP
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BindNodePublicipRequest 请求对象
     * @return SyncInvoker<BindNodePublicipRequest, BindNodePublicipResponse>
     */
    public SyncInvoker<BindNodePublicipRequest, BindNodePublicipResponse> bindNodePublicipInvoker(
        BindNodePublicipRequest request) {
        return new SyncInvoker<>(request, AicsMeta.bindNodePublicip, hcClient);
    }

    /**
     * 删除节点元数据-DeleteNodeMetadata
     *
     * 删除节点的指定元数据key。节点存在但key不存在时静默返回204。
     * 不允许删除系统保留key或以_sys_开头的key。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteNodeMetadataRequest 请求对象
     * @return DeleteNodeMetadataResponse
     */
    public DeleteNodeMetadataResponse deleteNodeMetadata(DeleteNodeMetadataRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.deleteNodeMetadata);
    }

    /**
     * 删除节点元数据-DeleteNodeMetadata
     *
     * 删除节点的指定元数据key。节点存在但key不存在时静默返回204。
     * 不允许删除系统保留key或以_sys_开头的key。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteNodeMetadataRequest 请求对象
     * @return SyncInvoker<DeleteNodeMetadataRequest, DeleteNodeMetadataResponse>
     */
    public SyncInvoker<DeleteNodeMetadataRequest, DeleteNodeMetadataResponse> deleteNodeMetadataInvoker(
        DeleteNodeMetadataRequest request) {
        return new SyncInvoker<>(request, AicsMeta.deleteNodeMetadata, hcClient);
    }

    /**
     * 节点解绑VPC网卡-DetachNodeInterface
     *
     * 节点解绑VPC网卡
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DetachNodeInterfaceRequest 请求对象
     * @return DetachNodeInterfaceResponse
     */
    public DetachNodeInterfaceResponse detachNodeInterface(DetachNodeInterfaceRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.detachNodeInterface);
    }

    /**
     * 节点解绑VPC网卡-DetachNodeInterface
     *
     * 节点解绑VPC网卡
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DetachNodeInterfaceRequest 请求对象
     * @return SyncInvoker<DetachNodeInterfaceRequest, DetachNodeInterfaceResponse>
     */
    public SyncInvoker<DetachNodeInterfaceRequest, DetachNodeInterfaceResponse> detachNodeInterfaceInvoker(
        DetachNodeInterfaceRequest request) {
        return new SyncInvoker<>(request, AicsMeta.detachNodeInterface, hcClient);
    }

    /**
     * 节点解绑磁盘-DetachNodeVolume
     *
     * 节点解绑磁盘
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DetachNodeVolumeRequest 请求对象
     * @return DetachNodeVolumeResponse
     */
    public DetachNodeVolumeResponse detachNodeVolume(DetachNodeVolumeRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.detachNodeVolume);
    }

    /**
     * 节点解绑磁盘-DetachNodeVolume
     *
     * 节点解绑磁盘
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DetachNodeVolumeRequest 请求对象
     * @return SyncInvoker<DetachNodeVolumeRequest, DetachNodeVolumeResponse>
     */
    public SyncInvoker<DetachNodeVolumeRequest, DetachNodeVolumeResponse> detachNodeVolumeInvoker(
        DetachNodeVolumeRequest request) {
        return new SyncInvoker<>(request, AicsMeta.detachNodeVolume, hcClient);
    }

    /**
     * 查询用户节点列表--ListNodes
     *
     * 分页查询用户节点列表，注意：如果节点status_reason不为空，说明节点对应操作失败
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListNodesRequest 请求对象
     * @return ListNodesResponse
     */
    public ListNodesResponse listNodes(ListNodesRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.listNodes);
    }

    /**
     * 查询用户节点列表--ListNodes
     *
     * 分页查询用户节点列表，注意：如果节点status_reason不为空，说明节点对应操作失败
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListNodesRequest 请求对象
     * @return SyncInvoker<ListNodesRequest, ListNodesResponse>
     */
    public SyncInvoker<ListNodesRequest, ListNodesResponse> listNodesInvoker(ListNodesRequest request) {
        return new SyncInvoker<>(request, AicsMeta.listNodes, hcClient);
    }

    /**
     * 查询节点服务器-ShowNode
     *
     * 根据节点ID查询节点服务器详情，注意：如果节点status_reason不为空，说明节点对应操作失败
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowNodeRequest 请求对象
     * @return ShowNodeResponse
     */
    public ShowNodeResponse showNode(ShowNodeRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.showNode);
    }

    /**
     * 查询节点服务器-ShowNode
     *
     * 根据节点ID查询节点服务器详情，注意：如果节点status_reason不为空，说明节点对应操作失败
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowNodeRequest 请求对象
     * @return SyncInvoker<ShowNodeRequest, ShowNodeResponse>
     */
    public SyncInvoker<ShowNodeRequest, ShowNodeResponse> showNodeInvoker(ShowNodeRequest request) {
        return new SyncInvoker<>(request, AicsMeta.showNode, hcClient);
    }

    /**
     * 节点解绑EIP-UnbindNodePublicip
     *
     * 节点解绑弹性公网IP
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UnbindNodePublicipRequest 请求对象
     * @return UnbindNodePublicipResponse
     */
    public UnbindNodePublicipResponse unbindNodePublicip(UnbindNodePublicipRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.unbindNodePublicip);
    }

    /**
     * 节点解绑EIP-UnbindNodePublicip
     *
     * 节点解绑弹性公网IP
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UnbindNodePublicipRequest 请求对象
     * @return SyncInvoker<UnbindNodePublicipRequest, UnbindNodePublicipResponse>
     */
    public SyncInvoker<UnbindNodePublicipRequest, UnbindNodePublicipResponse> unbindNodePublicipInvoker(
        UnbindNodePublicipRequest request) {
        return new SyncInvoker<>(request, AicsMeta.unbindNodePublicip, hcClient);
    }

    /**
     * 更新节点元数据-UpdateNodeMetadata
     *
     * 更新节点元数据。已存在的key更新value，不存在的key新增（非全量替换）。
     * 单次请求最多10个键值对，更新后metadata总数不能超过80。
     * 不允许使用系统保留key或以_sys_开头的key。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateNodeMetadataRequest 请求对象
     * @return UpdateNodeMetadataResponse
     */
    public UpdateNodeMetadataResponse updateNodeMetadata(UpdateNodeMetadataRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.updateNodeMetadata);
    }

    /**
     * 更新节点元数据-UpdateNodeMetadata
     *
     * 更新节点元数据。已存在的key更新value，不存在的key新增（非全量替换）。
     * 单次请求最多10个键值对，更新后metadata总数不能超过80。
     * 不允许使用系统保留key或以_sys_开头的key。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateNodeMetadataRequest 请求对象
     * @return SyncInvoker<UpdateNodeMetadataRequest, UpdateNodeMetadataResponse>
     */
    public SyncInvoker<UpdateNodeMetadataRequest, UpdateNodeMetadataResponse> updateNodeMetadataInvoker(
        UpdateNodeMetadataRequest request) {
        return new SyncInvoker<>(request, AicsMeta.updateNodeMetadata, hcClient);
    }

    /**
     * 查询节点健康状态列表-ListNodeHealth
     *
     * 分页查询指定集群下节点的健康状态列表。
     * 支持通过 hypernode_id 或 node_category 筛选节点。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListNodeHealthRequest 请求对象
     * @return ListNodeHealthResponse
     */
    public ListNodeHealthResponse listNodeHealth(ListNodeHealthRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.listNodeHealth);
    }

    /**
     * 查询节点健康状态列表-ListNodeHealth
     *
     * 分页查询指定集群下节点的健康状态列表。
     * 支持通过 hypernode_id 或 node_category 筛选节点。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListNodeHealthRequest 请求对象
     * @return SyncInvoker<ListNodeHealthRequest, ListNodeHealthResponse>
     */
    public SyncInvoker<ListNodeHealthRequest, ListNodeHealthResponse> listNodeHealthInvoker(
        ListNodeHealthRequest request) {
        return new SyncInvoker<>(request, AicsMeta.listNodeHealth, hcClient);
    }

    /**
     * 查询节点健康状态统计-ShowNodeHealthSummary
     *
     * 查询节点健康状态统计，按健康状态分组返回节点数量。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowNodeHealthSummaryRequest 请求对象
     * @return ShowNodeHealthSummaryResponse
     */
    public ShowNodeHealthSummaryResponse showNodeHealthSummary(ShowNodeHealthSummaryRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.showNodeHealthSummary);
    }

    /**
     * 查询节点健康状态统计-ShowNodeHealthSummary
     *
     * 查询节点健康状态统计，按健康状态分组返回节点数量。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowNodeHealthSummaryRequest 请求对象
     * @return SyncInvoker<ShowNodeHealthSummaryRequest, ShowNodeHealthSummaryResponse>
     */
    public SyncInvoker<ShowNodeHealthSummaryRequest, ShowNodeHealthSummaryResponse> showNodeHealthSummaryInvoker(
        ShowNodeHealthSummaryRequest request) {
        return new SyncInvoker<>(request, AicsMeta.showNodeHealthSummary, hcClient);
    }

    /**
     * 按标签条件统计节点数量-CountNodesByTag
     *
     * 按标签条件统计节点数量接口，用于根据标签、资源名称或资源 ID 等组合条件，统计指定项目下符合条件的节点实例总数。
     * 该接口适用于以下场景：仅需获取匹配资源数量、无需分页列表时的快速统计。请求体过滤条件与按标签分页查询节点列表接口相同。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CountNodesByTagRequest 请求对象
     * @return CountNodesByTagResponse
     */
    public CountNodesByTagResponse countNodesByTag(CountNodesByTagRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.countNodesByTag);
    }

    /**
     * 按标签条件统计节点数量-CountNodesByTag
     *
     * 按标签条件统计节点数量接口，用于根据标签、资源名称或资源 ID 等组合条件，统计指定项目下符合条件的节点实例总数。
     * 该接口适用于以下场景：仅需获取匹配资源数量、无需分页列表时的快速统计。请求体过滤条件与按标签分页查询节点列表接口相同。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CountNodesByTagRequest 请求对象
     * @return SyncInvoker<CountNodesByTagRequest, CountNodesByTagResponse>
     */
    public SyncInvoker<CountNodesByTagRequest, CountNodesByTagResponse> countNodesByTagInvoker(
        CountNodesByTagRequest request) {
        return new SyncInvoker<>(request, AicsMeta.countNodesByTag, hcClient);
    }

    /**
     * 创建或覆盖节点标签-CreateNodeTags
     *
     * 创建或覆盖节点标签接口，用于为指定节点实例批量创建或覆盖用户标签。若标签键已存在则更新其取值，若不存在则新增标签。
     * 该接口适用于以下场景：为节点打标签以便分类管理、批量更新已有标签取值等。单次请求中标签键不可重复，单资源用户标签数量上限为 20 个。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateNodeTagsRequest 请求对象
     * @return CreateNodeTagsResponse
     */
    public CreateNodeTagsResponse createNodeTags(CreateNodeTagsRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.createNodeTags);
    }

    /**
     * 创建或覆盖节点标签-CreateNodeTags
     *
     * 创建或覆盖节点标签接口，用于为指定节点实例批量创建或覆盖用户标签。若标签键已存在则更新其取值，若不存在则新增标签。
     * 该接口适用于以下场景：为节点打标签以便分类管理、批量更新已有标签取值等。单次请求中标签键不可重复，单资源用户标签数量上限为 20 个。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateNodeTagsRequest 请求对象
     * @return SyncInvoker<CreateNodeTagsRequest, CreateNodeTagsResponse>
     */
    public SyncInvoker<CreateNodeTagsRequest, CreateNodeTagsResponse> createNodeTagsInvoker(
        CreateNodeTagsRequest request) {
        return new SyncInvoker<>(request, AicsMeta.createNodeTags, hcClient);
    }

    /**
     * 删除节点标签-DeleteNodeTags
     *
     * 删除节点标签接口，用于为指定节点实例批量删除用户标签，按请求体中的标签键删除对应标签。
     * 该接口适用于以下场景：清理不再使用的标签、批量解绑标签等。若待删除的标签不存在，接口仍返回成功（幂等）；删除场景仅校验标签键非空。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteNodeTagsRequest 请求对象
     * @return DeleteNodeTagsResponse
     */
    public DeleteNodeTagsResponse deleteNodeTags(DeleteNodeTagsRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.deleteNodeTags);
    }

    /**
     * 删除节点标签-DeleteNodeTags
     *
     * 删除节点标签接口，用于为指定节点实例批量删除用户标签，按请求体中的标签键删除对应标签。
     * 该接口适用于以下场景：清理不再使用的标签、批量解绑标签等。若待删除的标签不存在，接口仍返回成功（幂等）；删除场景仅校验标签键非空。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteNodeTagsRequest 请求对象
     * @return SyncInvoker<DeleteNodeTagsRequest, DeleteNodeTagsResponse>
     */
    public SyncInvoker<DeleteNodeTagsRequest, DeleteNodeTagsResponse> deleteNodeTagsInvoker(
        DeleteNodeTagsRequest request) {
        return new SyncInvoker<>(request, AicsMeta.deleteNodeTags, hcClient);
    }

    /**
     * 查询节点标签-ListNodeTags
     *
     * 查询节点标签接口，用于获取指定节点实例上已绑定的全部用户标签。
     * 该接口适用于以下场景：查看单个节点的标签详情、标签变更前的核对等。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListNodeTagsRequest 请求对象
     * @return ListNodeTagsResponse
     */
    public ListNodeTagsResponse listNodeTags(ListNodeTagsRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.listNodeTags);
    }

    /**
     * 查询节点标签-ListNodeTags
     *
     * 查询节点标签接口，用于获取指定节点实例上已绑定的全部用户标签。
     * 该接口适用于以下场景：查看单个节点的标签详情、标签变更前的核对等。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListNodeTagsRequest 请求对象
     * @return SyncInvoker<ListNodeTagsRequest, ListNodeTagsResponse>
     */
    public SyncInvoker<ListNodeTagsRequest, ListNodeTagsResponse> listNodeTagsInvoker(ListNodeTagsRequest request) {
        return new SyncInvoker<>(request, AicsMeta.listNodeTags, hcClient);
    }

    /**
     * 按标签条件分页查询节点列表-ListNodesByTag
     *
     * 按标签条件分页查询节点列表接口，用于根据标签、资源名称或资源 ID 等组合条件，分页查询指定项目下符合条件的节点实例列表。
     * 该接口适用于以下场景：控制台按标签筛选节点、导出满足条件的资源清单等。请求体过滤条件与统计接口相同，分页通过 query 参数 limit、offset 控制。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListNodesByTagRequest 请求对象
     * @return ListNodesByTagResponse
     */
    public ListNodesByTagResponse listNodesByTag(ListNodesByTagRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.listNodesByTag);
    }

    /**
     * 按标签条件分页查询节点列表-ListNodesByTag
     *
     * 按标签条件分页查询节点列表接口，用于根据标签、资源名称或资源 ID 等组合条件，分页查询指定项目下符合条件的节点实例列表。
     * 该接口适用于以下场景：控制台按标签筛选节点、导出满足条件的资源清单等。请求体过滤条件与统计接口相同，分页通过 query 参数 limit、offset 控制。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListNodesByTagRequest 请求对象
     * @return SyncInvoker<ListNodesByTagRequest, ListNodesByTagResponse>
     */
    public SyncInvoker<ListNodesByTagRequest, ListNodesByTagResponse> listNodesByTagInvoker(
        ListNodesByTagRequest request) {
        return new SyncInvoker<>(request, AicsMeta.listNodesByTag, hcClient);
    }

    /**
     * 查询项目下节点已使用的标签-ListProjectNodeTags
     *
     * 查询项目下节点已使用标签接口，用于获取指定项目中所有节点资源已绑定的标签，并按标签键聚合返回各键下出现过的取值集合。
     * 该接口适用于以下场景：控制台标签输入联想、查看项目内标签使用情况、配置标签策略前的标签盘点等。
     * 查询完成后，将返回标签键列表及每个键对应的取值去重集合。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListProjectNodeTagsRequest 请求对象
     * @return ListProjectNodeTagsResponse
     */
    public ListProjectNodeTagsResponse listProjectNodeTags(ListProjectNodeTagsRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.listProjectNodeTags);
    }

    /**
     * 查询项目下节点已使用的标签-ListProjectNodeTags
     *
     * 查询项目下节点已使用标签接口，用于获取指定项目中所有节点资源已绑定的标签，并按标签键聚合返回各键下出现过的取值集合。
     * 该接口适用于以下场景：控制台标签输入联想、查看项目内标签使用情况、配置标签策略前的标签盘点等。
     * 查询完成后，将返回标签键列表及每个键对应的取值去重集合。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListProjectNodeTagsRequest 请求对象
     * @return SyncInvoker<ListProjectNodeTagsRequest, ListProjectNodeTagsResponse>
     */
    public SyncInvoker<ListProjectNodeTagsRequest, ListProjectNodeTagsResponse> listProjectNodeTagsInvoker(
        ListProjectNodeTagsRequest request) {
        return new SyncInvoker<>(request, AicsMeta.listProjectNodeTags, hcClient);
    }

    /**
     * 查询节点规格列表-ListNodeTypes
     *
     * 查询指定项目下当前用户可见的节点规格列表，仅返回公有规格或白名单授权的规格。
     * 接口保障最终一致性。该接口为公开接口，需要用户Token鉴权。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListNodeTypesRequest 请求对象
     * @return ListNodeTypesResponse
     */
    public ListNodeTypesResponse listNodeTypes(ListNodeTypesRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.listNodeTypes);
    }

    /**
     * 查询节点规格列表-ListNodeTypes
     *
     * 查询指定项目下当前用户可见的节点规格列表，仅返回公有规格或白名单授权的规格。
     * 接口保障最终一致性。该接口为公开接口，需要用户Token鉴权。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListNodeTypesRequest 请求对象
     * @return SyncInvoker<ListNodeTypesRequest, ListNodeTypesResponse>
     */
    public SyncInvoker<ListNodeTypesRequest, ListNodeTypesResponse> listNodeTypesInvoker(ListNodeTypesRequest request) {
        return new SyncInvoker<>(request, AicsMeta.listNodeTypes, hcClient);
    }

    /**
     * 查询节点规格详情-ShowNodeType
     *
     * 查询指定节点规格的详细信息，仅返回当前用户有权限访问的规格。
     * 接口保障强一致性。该接口为公开接口，需要用户Token鉴权。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowNodeTypeRequest 请求对象
     * @return ShowNodeTypeResponse
     */
    public ShowNodeTypeResponse showNodeType(ShowNodeTypeRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.showNodeType);
    }

    /**
     * 查询节点规格详情-ShowNodeType
     *
     * 查询指定节点规格的详细信息，仅返回当前用户有权限访问的规格。
     * 接口保障强一致性。该接口为公开接口，需要用户Token鉴权。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowNodeTypeRequest 请求对象
     * @return SyncInvoker<ShowNodeTypeRequest, ShowNodeTypeResponse>
     */
    public SyncInvoker<ShowNodeTypeRequest, ShowNodeTypeResponse> showNodeTypeInvoker(ShowNodeTypeRequest request) {
        return new SyncInvoker<>(request, AicsMeta.showNodeType, hcClient);
    }

    /**
     * 查询operation列表-ListOperations
     *
     * 查询operation列表接口，用于获取指定项目下所有操作记录的列表，支持按批量ID、操作类型、操作状态、资源ID等条件过滤。
     * 查询完成后，将返回满足条件的操作记录分页列表，每条记录包含操作类型、状态、时间及关联资源等信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListOperationsRequest 请求对象
     * @return ListOperationsResponse
     */
    public ListOperationsResponse listOperations(ListOperationsRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.listOperations);
    }

    /**
     * 查询operation列表-ListOperations
     *
     * 查询operation列表接口，用于获取指定项目下所有操作记录的列表，支持按批量ID、操作类型、操作状态、资源ID等条件过滤。
     * 查询完成后，将返回满足条件的操作记录分页列表，每条记录包含操作类型、状态、时间及关联资源等信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListOperationsRequest 请求对象
     * @return SyncInvoker<ListOperationsRequest, ListOperationsResponse>
     */
    public SyncInvoker<ListOperationsRequest, ListOperationsResponse> listOperationsInvoker(
        ListOperationsRequest request) {
        return new SyncInvoker<>(request, AicsMeta.listOperations, hcClient);
    }

    /**
     * 查询operation详情-ShowOperation
     *
     * 查询operation详情接口，用于获取指定操作记录的详细信息，包括操作类型、状态、创建时间、更新时间及关联的超节点/节点ID等。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowOperationRequest 请求对象
     * @return ShowOperationResponse
     */
    public ShowOperationResponse showOperation(ShowOperationRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.showOperation);
    }

    /**
     * 查询operation详情-ShowOperation
     *
     * 查询operation详情接口，用于获取指定操作记录的详细信息，包括操作类型、状态、创建时间、更新时间及关联的超节点/节点ID等。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowOperationRequest 请求对象
     * @return SyncInvoker<ShowOperationRequest, ShowOperationResponse>
     */
    public SyncInvoker<ShowOperationRequest, ShowOperationResponse> showOperationInvoker(ShowOperationRequest request) {
        return new SyncInvoker<>(request, AicsMeta.showOperation, hcClient);
    }

    /**
     * 接受并授权执行计划事件操作-AcceptScheduledEvent
     *
     * 接受并授权执行计划事件接口，用于租户对处于待授权（inquiring）状态的计划事件进行确认授权，授权后事件将进入待执行（scheduled）状态等待系统自动执行。
     * 该接口适用于以下场景：租户在控制台确认计划事件、授权系统执行维护或重部署操作等。
     * 授权成功后返回200状态码。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AcceptScheduledEventRequest 请求对象
     * @return AcceptScheduledEventResponse
     */
    public AcceptScheduledEventResponse acceptScheduledEvent(AcceptScheduledEventRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.acceptScheduledEvent);
    }

    /**
     * 接受并授权执行计划事件操作-AcceptScheduledEvent
     *
     * 接受并授权执行计划事件接口，用于租户对处于待授权（inquiring）状态的计划事件进行确认授权，授权后事件将进入待执行（scheduled）状态等待系统自动执行。
     * 该接口适用于以下场景：租户在控制台确认计划事件、授权系统执行维护或重部署操作等。
     * 授权成功后返回200状态码。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AcceptScheduledEventRequest 请求对象
     * @return SyncInvoker<AcceptScheduledEventRequest, AcceptScheduledEventResponse>
     */
    public SyncInvoker<AcceptScheduledEventRequest, AcceptScheduledEventResponse> acceptScheduledEventInvoker(
        AcceptScheduledEventRequest request) {
        return new SyncInvoker<>(request, AicsMeta.acceptScheduledEvent, hcClient);
    }

    /**
     * 查询计划事件列表-ListScheduledEvents
     *
     * 查询计划事件列表接口，用于获取当前项目下租户可见的计划事件，支持按事件类型、状态、集群、超节点、节点等条件过滤，仅返回最近7天内的计划事件。
     * 该接口适用于以下场景：控制台查看计划事件进度、按节点或超节点筛选相关事件、事件授权与执行状态跟踪等。
     * 查询完成后，将返回计划事件列表及分页信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListScheduledEventsRequest 请求对象
     * @return ListScheduledEventsResponse
     */
    public ListScheduledEventsResponse listScheduledEvents(ListScheduledEventsRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.listScheduledEvents);
    }

    /**
     * 查询计划事件列表-ListScheduledEvents
     *
     * 查询计划事件列表接口，用于获取当前项目下租户可见的计划事件，支持按事件类型、状态、集群、超节点、节点等条件过滤，仅返回最近7天内的计划事件。
     * 该接口适用于以下场景：控制台查看计划事件进度、按节点或超节点筛选相关事件、事件授权与执行状态跟踪等。
     * 查询完成后，将返回计划事件列表及分页信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListScheduledEventsRequest 请求对象
     * @return SyncInvoker<ListScheduledEventsRequest, ListScheduledEventsResponse>
     */
    public SyncInvoker<ListScheduledEventsRequest, ListScheduledEventsResponse> listScheduledEventsInvoker(
        ListScheduledEventsRequest request) {
        return new SyncInvoker<>(request, AicsMeta.listScheduledEvents, hcClient);
    }

    /**
     * 列举软件-ListSoftware
     *
     * 列举软件接口提供用户根据超节点类型族、软件类型和软件状态过滤获取软件信息的能力。适用于以下场景：用户需要升级昇腾软件配套时，可以根据自己的超节点类型族来获取可升级的软件版本信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSoftwareRequest 请求对象
     * @return ListSoftwareResponse
     */
    public ListSoftwareResponse listSoftware(ListSoftwareRequest request) {
        return hcClient.syncInvokeHttp(request, AicsMeta.listSoftware);
    }

    /**
     * 列举软件-ListSoftware
     *
     * 列举软件接口提供用户根据超节点类型族、软件类型和软件状态过滤获取软件信息的能力。适用于以下场景：用户需要升级昇腾软件配套时，可以根据自己的超节点类型族来获取可升级的软件版本信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSoftwareRequest 请求对象
     * @return SyncInvoker<ListSoftwareRequest, ListSoftwareResponse>
     */
    public SyncInvoker<ListSoftwareRequest, ListSoftwareResponse> listSoftwareInvoker(ListSoftwareRequest request) {
        return new SyncInvoker<>(request, AicsMeta.listSoftware, hcClient);
    }

}
