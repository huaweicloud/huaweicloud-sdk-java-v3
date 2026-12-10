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
import com.huaweicloud.sdk.core.invoker.AsyncInvoker;

import java.util.concurrent.CompletableFuture;

public class AicsAsyncClient {

    protected HcClient hcClient;

    public AicsAsyncClient(HcClient hcClient) {
        this.hcClient = hcClient;
    }

    public static ClientBuilder<AicsAsyncClient> newBuilder() {
        ClientBuilder<AicsAsyncClient> clientBuilder = new ClientBuilder<>(AicsAsyncClient::new);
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
     * @return CompletableFuture<ListCapacityEvaluationResponse>
     */
    public CompletableFuture<ListCapacityEvaluationResponse> listCapacityEvaluationAsync(
        ListCapacityEvaluationRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.listCapacityEvaluation);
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
     * @return AsyncInvoker<ListCapacityEvaluationRequest, ListCapacityEvaluationResponse>
     */
    public AsyncInvoker<ListCapacityEvaluationRequest, ListCapacityEvaluationResponse> listCapacityEvaluationAsyncInvoker(
        ListCapacityEvaluationRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.listCapacityEvaluation, hcClient);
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
     * @return CompletableFuture<ListClusterCapacityEvaluationResponse>
     */
    public CompletableFuture<ListClusterCapacityEvaluationResponse> listClusterCapacityEvaluationAsync(
        ListClusterCapacityEvaluationRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.listClusterCapacityEvaluation);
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
     * @return AsyncInvoker<ListClusterCapacityEvaluationRequest, ListClusterCapacityEvaluationResponse>
     */
    public AsyncInvoker<ListClusterCapacityEvaluationRequest, ListClusterCapacityEvaluationResponse> listClusterCapacityEvaluationAsyncInvoker(
        ListClusterCapacityEvaluationRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.listClusterCapacityEvaluation, hcClient);
    }

    /**
     * 查询超节点组可售情况--ListHyperGroupCapacityEvaluation
     *
     * 在超节点组中需要进行超节点扩容时，通过指定超节点组ID和规格列表查询对应超节点是否还有容量可供创建。注意如果超节点组内没有超节点，请使用capacity-evaluation查询。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListHyperGroupCapacityEvaluationRequest 请求对象
     * @return CompletableFuture<ListHyperGroupCapacityEvaluationResponse>
     */
    public CompletableFuture<ListHyperGroupCapacityEvaluationResponse> listHyperGroupCapacityEvaluationAsync(
        ListHyperGroupCapacityEvaluationRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.listHyperGroupCapacityEvaluation);
    }

    /**
     * 查询超节点组可售情况--ListHyperGroupCapacityEvaluation
     *
     * 在超节点组中需要进行超节点扩容时，通过指定超节点组ID和规格列表查询对应超节点是否还有容量可供创建。注意如果超节点组内没有超节点，请使用capacity-evaluation查询。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListHyperGroupCapacityEvaluationRequest 请求对象
     * @return AsyncInvoker<ListHyperGroupCapacityEvaluationRequest, ListHyperGroupCapacityEvaluationResponse>
     */
    public AsyncInvoker<ListHyperGroupCapacityEvaluationRequest, ListHyperGroupCapacityEvaluationResponse> listHyperGroupCapacityEvaluationAsyncInvoker(
        ListHyperGroupCapacityEvaluationRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.listHyperGroupCapacityEvaluation, hcClient);
    }

    /**
     * 创建集群-CreateCluster
     *
     * 在系统中创建一个集群。适用于以下场景：当用户需要创建超节点时可以通过此接口创建集群。接口返回集群ID，可以作为创建超节点的参数之一。创建同名集群时接口将返回相应错误信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateClusterRequest 请求对象
     * @return CompletableFuture<CreateClusterResponse>
     */
    public CompletableFuture<CreateClusterResponse> createClusterAsync(CreateClusterRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.createCluster);
    }

    /**
     * 创建集群-CreateCluster
     *
     * 在系统中创建一个集群。适用于以下场景：当用户需要创建超节点时可以通过此接口创建集群。接口返回集群ID，可以作为创建超节点的参数之一。创建同名集群时接口将返回相应错误信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateClusterRequest 请求对象
     * @return AsyncInvoker<CreateClusterRequest, CreateClusterResponse>
     */
    public AsyncInvoker<CreateClusterRequest, CreateClusterResponse> createClusterAsyncInvoker(
        CreateClusterRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.createCluster, hcClient);
    }

    /**
     * 删除集群-DeleteCluster
     *
     * 通过集群ID删除用户的集群。适用于以下场景：用户删除超节点资源后，如果不继续使用该集群，可以调用此接口删除。删除前需保证集群下没有任何其他关联资源。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteClusterRequest 请求对象
     * @return CompletableFuture<DeleteClusterResponse>
     */
    public CompletableFuture<DeleteClusterResponse> deleteClusterAsync(DeleteClusterRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.deleteCluster);
    }

    /**
     * 删除集群-DeleteCluster
     *
     * 通过集群ID删除用户的集群。适用于以下场景：用户删除超节点资源后，如果不继续使用该集群，可以调用此接口删除。删除前需保证集群下没有任何其他关联资源。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteClusterRequest 请求对象
     * @return AsyncInvoker<DeleteClusterRequest, DeleteClusterResponse>
     */
    public AsyncInvoker<DeleteClusterRequest, DeleteClusterResponse> deleteClusterAsyncInvoker(
        DeleteClusterRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.deleteCluster, hcClient);
    }

    /**
     * 查询集群资源统计-ListClusterStatistics
     *
     * 批量查询指定集群下的资源统计信息，包括超节点数量、超节点子节点数量、单计算节点数量及故障数量。支持通过集群ID列表进行批量查询。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListClusterStatisticsRequest 请求对象
     * @return CompletableFuture<ListClusterStatisticsResponse>
     */
    public CompletableFuture<ListClusterStatisticsResponse> listClusterStatisticsAsync(
        ListClusterStatisticsRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.listClusterStatistics);
    }

    /**
     * 查询集群资源统计-ListClusterStatistics
     *
     * 批量查询指定集群下的资源统计信息，包括超节点数量、超节点子节点数量、单计算节点数量及故障数量。支持通过集群ID列表进行批量查询。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListClusterStatisticsRequest 请求对象
     * @return AsyncInvoker<ListClusterStatisticsRequest, ListClusterStatisticsResponse>
     */
    public AsyncInvoker<ListClusterStatisticsRequest, ListClusterStatisticsResponse> listClusterStatisticsAsyncInvoker(
        ListClusterStatisticsRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.listClusterStatistics, hcClient);
    }

    /**
     * 列举集群信息-ListClusters
     *
     * 获取该用户项目下所有的集群信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListClustersRequest 请求对象
     * @return CompletableFuture<ListClustersResponse>
     */
    public CompletableFuture<ListClustersResponse> listClustersAsync(ListClustersRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.listClusters);
    }

    /**
     * 列举集群信息-ListClusters
     *
     * 获取该用户项目下所有的集群信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListClustersRequest 请求对象
     * @return AsyncInvoker<ListClustersRequest, ListClustersResponse>
     */
    public AsyncInvoker<ListClustersRequest, ListClustersResponse> listClustersAsyncInvoker(
        ListClustersRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.listClusters, hcClient);
    }

    /**
     * 获取集群详情-ShowCluster
     *
     * 通过集群ID获取用户的集群详情。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowClusterRequest 请求对象
     * @return CompletableFuture<ShowClusterResponse>
     */
    public CompletableFuture<ShowClusterResponse> showClusterAsync(ShowClusterRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.showCluster);
    }

    /**
     * 获取集群详情-ShowCluster
     *
     * 通过集群ID获取用户的集群详情。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowClusterRequest 请求对象
     * @return AsyncInvoker<ShowClusterRequest, ShowClusterResponse>
     */
    public AsyncInvoker<ShowClusterRequest, ShowClusterResponse> showClusterAsyncInvoker(ShowClusterRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.showCluster, hcClient);
    }

    /**
     * 更新集群-UpdateCluster
     *
     * 更新集群名称或描述。支持部分更新，name 和 description 至少传一个。修改名称时校验同 project 下名称不重复。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateClusterRequest 请求对象
     * @return CompletableFuture<UpdateClusterResponse>
     */
    public CompletableFuture<UpdateClusterResponse> updateClusterAsync(UpdateClusterRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.updateCluster);
    }

    /**
     * 更新集群-UpdateCluster
     *
     * 更新集群名称或描述。支持部分更新，name 和 description 至少传一个。修改名称时校验同 project 下名称不重复。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateClusterRequest 请求对象
     * @return AsyncInvoker<UpdateClusterRequest, UpdateClusterResponse>
     */
    public AsyncInvoker<UpdateClusterRequest, UpdateClusterResponse> updateClusterAsyncInvoker(
        UpdateClusterRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.updateCluster, hcClient);
    }

    /**
     * 查询特性配置列表-ListFeatureConfigs
     *
     * 此接口主要功能是查询特性配置列表，可以与Console配合加载不同的功能。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListFeatureConfigsRequest 请求对象
     * @return CompletableFuture<ListFeatureConfigsResponse>
     */
    public CompletableFuture<ListFeatureConfigsResponse> listFeatureConfigsAsync(ListFeatureConfigsRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.listFeatureConfigs);
    }

    /**
     * 查询特性配置列表-ListFeatureConfigs
     *
     * 此接口主要功能是查询特性配置列表，可以与Console配合加载不同的功能。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListFeatureConfigsRequest 请求对象
     * @return AsyncInvoker<ListFeatureConfigsRequest, ListFeatureConfigsResponse>
     */
    public AsyncInvoker<ListFeatureConfigsRequest, ListFeatureConfigsResponse> listFeatureConfigsAsyncInvoker(
        ListFeatureConfigsRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.listFeatureConfigs, hcClient);
    }

    /**
     * 创建超节点组-CreateHyperGroup
     *
     * 在指定集群下创建一个超节点组。适用场景：用户需要预先规划多个超节点的通信域。创建同名组（同租户）时返回 409。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateHyperGroupRequest 请求对象
     * @return CompletableFuture<CreateHyperGroupResponse>
     */
    public CompletableFuture<CreateHyperGroupResponse> createHyperGroupAsync(CreateHyperGroupRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.createHyperGroup);
    }

    /**
     * 创建超节点组-CreateHyperGroup
     *
     * 在指定集群下创建一个超节点组。适用场景：用户需要预先规划多个超节点的通信域。创建同名组（同租户）时返回 409。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateHyperGroupRequest 请求对象
     * @return AsyncInvoker<CreateHyperGroupRequest, CreateHyperGroupResponse>
     */
    public AsyncInvoker<CreateHyperGroupRequest, CreateHyperGroupResponse> createHyperGroupAsyncInvoker(
        CreateHyperGroupRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.createHyperGroup, hcClient);
    }

    /**
     * 删除超节点组-DeleteHyperGroup
     *
     * 通过超节点组ID删除超节点组。组内仍包含超节点时返回 403 Forbidden。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteHyperGroupRequest 请求对象
     * @return CompletableFuture<DeleteHyperGroupResponse>
     */
    public CompletableFuture<DeleteHyperGroupResponse> deleteHyperGroupAsync(DeleteHyperGroupRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.deleteHyperGroup);
    }

    /**
     * 删除超节点组-DeleteHyperGroup
     *
     * 通过超节点组ID删除超节点组。组内仍包含超节点时返回 403 Forbidden。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteHyperGroupRequest 请求对象
     * @return AsyncInvoker<DeleteHyperGroupRequest, DeleteHyperGroupResponse>
     */
    public AsyncInvoker<DeleteHyperGroupRequest, DeleteHyperGroupResponse> deleteHyperGroupAsyncInvoker(
        DeleteHyperGroupRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.deleteHyperGroup, hcClient);
    }

    /**
     * 查询超节点组列表-ListHyperGroups
     *
     * 查询指定项目下的超节点组列表，支持通过id和cluster_id筛选，支持分页。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListHyperGroupsRequest 请求对象
     * @return CompletableFuture<ListHyperGroupsResponse>
     */
    public CompletableFuture<ListHyperGroupsResponse> listHyperGroupsAsync(ListHyperGroupsRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.listHyperGroups);
    }

    /**
     * 查询超节点组列表-ListHyperGroups
     *
     * 查询指定项目下的超节点组列表，支持通过id和cluster_id筛选，支持分页。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListHyperGroupsRequest 请求对象
     * @return AsyncInvoker<ListHyperGroupsRequest, ListHyperGroupsResponse>
     */
    public AsyncInvoker<ListHyperGroupsRequest, ListHyperGroupsResponse> listHyperGroupsAsyncInvoker(
        ListHyperGroupsRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.listHyperGroups, hcClient);
    }

    /**
     * 获取超节点组详情-ShowHyperGroup
     *
     * 通过超节点组ID获取超节点组详情。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowHyperGroupRequest 请求对象
     * @return CompletableFuture<ShowHyperGroupResponse>
     */
    public CompletableFuture<ShowHyperGroupResponse> showHyperGroupAsync(ShowHyperGroupRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.showHyperGroup);
    }

    /**
     * 获取超节点组详情-ShowHyperGroup
     *
     * 通过超节点组ID获取超节点组详情。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowHyperGroupRequest 请求对象
     * @return AsyncInvoker<ShowHyperGroupRequest, ShowHyperGroupResponse>
     */
    public AsyncInvoker<ShowHyperGroupRequest, ShowHyperGroupResponse> showHyperGroupAsyncInvoker(
        ShowHyperGroupRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.showHyperGroup, hcClient);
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
     * @return CompletableFuture<CreateHypernodeResponse>
     */
    public CompletableFuture<CreateHypernodeResponse> createHypernodeAsync(CreateHypernodeRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.createHypernode);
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
     * @return AsyncInvoker<CreateHypernodeRequest, CreateHypernodeResponse>
     */
    public AsyncInvoker<CreateHypernodeRequest, CreateHypernodeResponse> createHypernodeAsyncInvoker(
        CreateHypernodeRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.createHypernode, hcClient);
    }

    /**
     * 删除按需超节点-DeleteHypernode
     *
     * 删除按需超节点。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteHypernodeRequest 请求对象
     * @return CompletableFuture<DeleteHypernodeResponse>
     */
    public CompletableFuture<DeleteHypernodeResponse> deleteHypernodeAsync(DeleteHypernodeRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.deleteHypernode);
    }

    /**
     * 删除按需超节点-DeleteHypernode
     *
     * 删除按需超节点。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteHypernodeRequest 请求对象
     * @return AsyncInvoker<DeleteHypernodeRequest, DeleteHypernodeResponse>
     */
    public AsyncInvoker<DeleteHypernodeRequest, DeleteHypernodeResponse> deleteHypernodeAsyncInvoker(
        DeleteHypernodeRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.deleteHypernode, hcClient);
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
     * @return CompletableFuture<DeleteHypernodeMetadataResponse>
     */
    public CompletableFuture<DeleteHypernodeMetadataResponse> deleteHypernodeMetadataAsync(
        DeleteHypernodeMetadataRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.deleteHypernodeMetadata);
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
     * @return AsyncInvoker<DeleteHypernodeMetadataRequest, DeleteHypernodeMetadataResponse>
     */
    public AsyncInvoker<DeleteHypernodeMetadataRequest, DeleteHypernodeMetadataResponse> deleteHypernodeMetadataAsyncInvoker(
        DeleteHypernodeMetadataRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.deleteHypernodeMetadata, hcClient);
    }

    /**
     * 列举超节点信息-ListHypernodes
     *
     * 获取该用户项目下所有的超节点信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListHypernodesRequest 请求对象
     * @return CompletableFuture<ListHypernodesResponse>
     */
    public CompletableFuture<ListHypernodesResponse> listHypernodesAsync(ListHypernodesRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.listHypernodes);
    }

    /**
     * 列举超节点信息-ListHypernodes
     *
     * 获取该用户项目下所有的超节点信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListHypernodesRequest 请求对象
     * @return AsyncInvoker<ListHypernodesRequest, ListHypernodesResponse>
     */
    public AsyncInvoker<ListHypernodesRequest, ListHypernodesResponse> listHypernodesAsyncInvoker(
        ListHypernodesRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.listHypernodes, hcClient);
    }

    /**
     * 查询超节点详情-ShowHypernode
     *
     * 通过超节点ID获取超节点详情。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowHypernodeRequest 请求对象
     * @return CompletableFuture<ShowHypernodeResponse>
     */
    public CompletableFuture<ShowHypernodeResponse> showHypernodeAsync(ShowHypernodeRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.showHypernode);
    }

    /**
     * 查询超节点详情-ShowHypernode
     *
     * 通过超节点ID获取超节点详情。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowHypernodeRequest 请求对象
     * @return AsyncInvoker<ShowHypernodeRequest, ShowHypernodeResponse>
     */
    public AsyncInvoker<ShowHypernodeRequest, ShowHypernodeResponse> showHypernodeAsyncInvoker(
        ShowHypernodeRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.showHypernode, hcClient);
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
     * @return CompletableFuture<UpdateHypernodeMetadataResponse>
     */
    public CompletableFuture<UpdateHypernodeMetadataResponse> updateHypernodeMetadataAsync(
        UpdateHypernodeMetadataRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.updateHypernodeMetadata);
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
     * @return AsyncInvoker<UpdateHypernodeMetadataRequest, UpdateHypernodeMetadataResponse>
     */
    public AsyncInvoker<UpdateHypernodeMetadataRequest, UpdateHypernodeMetadataResponse> updateHypernodeMetadataAsyncInvoker(
        UpdateHypernodeMetadataRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.updateHypernodeMetadata, hcClient);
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
     * @return CompletableFuture<CountHypernodesByTagResponse>
     */
    public CompletableFuture<CountHypernodesByTagResponse> countHypernodesByTagAsync(
        CountHypernodesByTagRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.countHypernodesByTag);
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
     * @return AsyncInvoker<CountHypernodesByTagRequest, CountHypernodesByTagResponse>
     */
    public AsyncInvoker<CountHypernodesByTagRequest, CountHypernodesByTagResponse> countHypernodesByTagAsyncInvoker(
        CountHypernodesByTagRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.countHypernodesByTag, hcClient);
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
     * @return CompletableFuture<CreateHypernodeTagsResponse>
     */
    public CompletableFuture<CreateHypernodeTagsResponse> createHypernodeTagsAsync(CreateHypernodeTagsRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.createHypernodeTags);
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
     * @return AsyncInvoker<CreateHypernodeTagsRequest, CreateHypernodeTagsResponse>
     */
    public AsyncInvoker<CreateHypernodeTagsRequest, CreateHypernodeTagsResponse> createHypernodeTagsAsyncInvoker(
        CreateHypernodeTagsRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.createHypernodeTags, hcClient);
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
     * @return CompletableFuture<DeleteHypernodeTagsResponse>
     */
    public CompletableFuture<DeleteHypernodeTagsResponse> deleteHypernodeTagsAsync(DeleteHypernodeTagsRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.deleteHypernodeTags);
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
     * @return AsyncInvoker<DeleteHypernodeTagsRequest, DeleteHypernodeTagsResponse>
     */
    public AsyncInvoker<DeleteHypernodeTagsRequest, DeleteHypernodeTagsResponse> deleteHypernodeTagsAsyncInvoker(
        DeleteHypernodeTagsRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.deleteHypernodeTags, hcClient);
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
     * @return CompletableFuture<ListHypernodeTagsResponse>
     */
    public CompletableFuture<ListHypernodeTagsResponse> listHypernodeTagsAsync(ListHypernodeTagsRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.listHypernodeTags);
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
     * @return AsyncInvoker<ListHypernodeTagsRequest, ListHypernodeTagsResponse>
     */
    public AsyncInvoker<ListHypernodeTagsRequest, ListHypernodeTagsResponse> listHypernodeTagsAsyncInvoker(
        ListHypernodeTagsRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.listHypernodeTags, hcClient);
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
     * @return CompletableFuture<ListHypernodesByTagResponse>
     */
    public CompletableFuture<ListHypernodesByTagResponse> listHypernodesByTagAsync(ListHypernodesByTagRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.listHypernodesByTag);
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
     * @return AsyncInvoker<ListHypernodesByTagRequest, ListHypernodesByTagResponse>
     */
    public AsyncInvoker<ListHypernodesByTagRequest, ListHypernodesByTagResponse> listHypernodesByTagAsyncInvoker(
        ListHypernodesByTagRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.listHypernodesByTag, hcClient);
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
     * @return CompletableFuture<ListProjectHypernodeTagsResponse>
     */
    public CompletableFuture<ListProjectHypernodeTagsResponse> listProjectHypernodeTagsAsync(
        ListProjectHypernodeTagsRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.listProjectHypernodeTags);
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
     * @return AsyncInvoker<ListProjectHypernodeTagsRequest, ListProjectHypernodeTagsResponse>
     */
    public AsyncInvoker<ListProjectHypernodeTagsRequest, ListProjectHypernodeTagsResponse> listProjectHypernodeTagsAsyncInvoker(
        ListProjectHypernodeTagsRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.listProjectHypernodeTags, hcClient);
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
     * @return CompletableFuture<ListHypernodeTypesResponse>
     */
    public CompletableFuture<ListHypernodeTypesResponse> listHypernodeTypesAsync(ListHypernodeTypesRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.listHypernodeTypes);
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
     * @return AsyncInvoker<ListHypernodeTypesRequest, ListHypernodeTypesResponse>
     */
    public AsyncInvoker<ListHypernodeTypesRequest, ListHypernodeTypesResponse> listHypernodeTypesAsyncInvoker(
        ListHypernodeTypesRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.listHypernodeTypes, hcClient);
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
     * @return CompletableFuture<ShowHypernodeTypeResponse>
     */
    public CompletableFuture<ShowHypernodeTypeResponse> showHypernodeTypeAsync(ShowHypernodeTypeRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.showHypernodeType);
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
     * @return AsyncInvoker<ShowHypernodeTypeRequest, ShowHypernodeTypeResponse>
     */
    public AsyncInvoker<ShowHypernodeTypeRequest, ShowHypernodeTypeResponse> showHypernodeTypeAsyncInvoker(
        ShowHypernodeTypeRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.showHypernodeType, hcClient);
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
     * @return CompletableFuture<ListImageHypernodeTypeFamiliesResponse>
     */
    public CompletableFuture<ListImageHypernodeTypeFamiliesResponse> listImageHypernodeTypeFamiliesAsync(
        ListImageHypernodeTypeFamiliesRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.listImageHypernodeTypeFamilies);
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
     * @return AsyncInvoker<ListImageHypernodeTypeFamiliesRequest, ListImageHypernodeTypeFamiliesResponse>
     */
    public AsyncInvoker<ListImageHypernodeTypeFamiliesRequest, ListImageHypernodeTypeFamiliesResponse> listImageHypernodeTypeFamiliesAsyncInvoker(
        ListImageHypernodeTypeFamiliesRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.listImageHypernodeTypeFamilies, hcClient);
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
     * @return CompletableFuture<ListImageNodeTypesResponse>
     */
    public CompletableFuture<ListImageNodeTypesResponse> listImageNodeTypesAsync(ListImageNodeTypesRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.listImageNodeTypes);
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
     * @return AsyncInvoker<ListImageNodeTypesRequest, ListImageNodeTypesResponse>
     */
    public AsyncInvoker<ListImageNodeTypesRequest, ListImageNodeTypesResponse> listImageNodeTypesAsyncInvoker(
        ListImageNodeTypesRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.listImageNodeTypes, hcClient);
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
     * @return CompletableFuture<ListImagesResponse>
     */
    public CompletableFuture<ListImagesResponse> listImagesAsync(ListImagesRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.listImages);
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
     * @return AsyncInvoker<ListImagesRequest, ListImagesResponse>
     */
    public AsyncInvoker<ListImagesRequest, ListImagesResponse> listImagesAsyncInvoker(ListImagesRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.listImages, hcClient);
    }

    /**
     * 节点绑定VPC网卡-AttachNodeInterface
     *
     * 节点绑定VPC网卡
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AttachNodeInterfaceRequest 请求对象
     * @return CompletableFuture<AttachNodeInterfaceResponse>
     */
    public CompletableFuture<AttachNodeInterfaceResponse> attachNodeInterfaceAsync(AttachNodeInterfaceRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.attachNodeInterface);
    }

    /**
     * 节点绑定VPC网卡-AttachNodeInterface
     *
     * 节点绑定VPC网卡
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AttachNodeInterfaceRequest 请求对象
     * @return AsyncInvoker<AttachNodeInterfaceRequest, AttachNodeInterfaceResponse>
     */
    public AsyncInvoker<AttachNodeInterfaceRequest, AttachNodeInterfaceResponse> attachNodeInterfaceAsyncInvoker(
        AttachNodeInterfaceRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.attachNodeInterface, hcClient);
    }

    /**
     * 节点绑定磁盘-AttachNodeVolume
     *
     * 节点绑定磁盘
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AttachNodeVolumeRequest 请求对象
     * @return CompletableFuture<AttachNodeVolumeResponse>
     */
    public CompletableFuture<AttachNodeVolumeResponse> attachNodeVolumeAsync(AttachNodeVolumeRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.attachNodeVolume);
    }

    /**
     * 节点绑定磁盘-AttachNodeVolume
     *
     * 节点绑定磁盘
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AttachNodeVolumeRequest 请求对象
     * @return AsyncInvoker<AttachNodeVolumeRequest, AttachNodeVolumeResponse>
     */
    public AsyncInvoker<AttachNodeVolumeRequest, AttachNodeVolumeResponse> attachNodeVolumeAsyncInvoker(
        AttachNodeVolumeRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.attachNodeVolume, hcClient);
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
     * @return CompletableFuture<BatchCreateNodesResponse>
     */
    public CompletableFuture<BatchCreateNodesResponse> batchCreateNodesAsync(BatchCreateNodesRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.batchCreateNodes);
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
     * @return AsyncInvoker<BatchCreateNodesRequest, BatchCreateNodesResponse>
     */
    public AsyncInvoker<BatchCreateNodesRequest, BatchCreateNodesResponse> batchCreateNodesAsyncInvoker(
        BatchCreateNodesRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.batchCreateNodes, hcClient);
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
     * @return CompletableFuture<BatchDeleteNodesResponse>
     */
    public CompletableFuture<BatchDeleteNodesResponse> batchDeleteNodesAsync(BatchDeleteNodesRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.batchDeleteNodes);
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
     * @return AsyncInvoker<BatchDeleteNodesRequest, BatchDeleteNodesResponse>
     */
    public AsyncInvoker<BatchDeleteNodesRequest, BatchDeleteNodesResponse> batchDeleteNodesAsyncInvoker(
        BatchDeleteNodesRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.batchDeleteNodes, hcClient);
    }

    /**
     * 节点批量重启-BatchRebootNodes
     *
     * 节点批量重启
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchRebootNodesRequest 请求对象
     * @return CompletableFuture<BatchRebootNodesResponse>
     */
    public CompletableFuture<BatchRebootNodesResponse> batchRebootNodesAsync(BatchRebootNodesRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.batchRebootNodes);
    }

    /**
     * 节点批量重启-BatchRebootNodes
     *
     * 节点批量重启
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchRebootNodesRequest 请求对象
     * @return AsyncInvoker<BatchRebootNodesRequest, BatchRebootNodesResponse>
     */
    public AsyncInvoker<BatchRebootNodesRequest, BatchRebootNodesResponse> batchRebootNodesAsyncInvoker(
        BatchRebootNodesRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.batchRebootNodes, hcClient);
    }

    /**
     * 节点批量切换操作系统-BatchReimageNodes
     *
     * 节点批量切换操作系统
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchReimageNodesRequest 请求对象
     * @return CompletableFuture<BatchReimageNodesResponse>
     */
    public CompletableFuture<BatchReimageNodesResponse> batchReimageNodesAsync(BatchReimageNodesRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.batchReimageNodes);
    }

    /**
     * 节点批量切换操作系统-BatchReimageNodes
     *
     * 节点批量切换操作系统
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchReimageNodesRequest 请求对象
     * @return AsyncInvoker<BatchReimageNodesRequest, BatchReimageNodesResponse>
     */
    public AsyncInvoker<BatchReimageNodesRequest, BatchReimageNodesResponse> batchReimageNodesAsyncInvoker(
        BatchReimageNodesRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.batchReimageNodes, hcClient);
    }

    /**
     * 节点批量重装操作系统-BatchReinstallNodes
     *
     * 节点批量重装操作系统
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchReinstallNodesRequest 请求对象
     * @return CompletableFuture<BatchReinstallNodesResponse>
     */
    public CompletableFuture<BatchReinstallNodesResponse> batchReinstallNodesAsync(BatchReinstallNodesRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.batchReinstallNodes);
    }

    /**
     * 节点批量重装操作系统-BatchReinstallNodes
     *
     * 节点批量重装操作系统
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchReinstallNodesRequest 请求对象
     * @return AsyncInvoker<BatchReinstallNodesRequest, BatchReinstallNodesResponse>
     */
    public AsyncInvoker<BatchReinstallNodesRequest, BatchReinstallNodesResponse> batchReinstallNodesAsyncInvoker(
        BatchReinstallNodesRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.batchReinstallNodes, hcClient);
    }

    /**
     * 节点批量开机--BatchStartNodes
     *
     * 节点批量开机
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchStartNodesRequest 请求对象
     * @return CompletableFuture<BatchStartNodesResponse>
     */
    public CompletableFuture<BatchStartNodesResponse> batchStartNodesAsync(BatchStartNodesRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.batchStartNodes);
    }

    /**
     * 节点批量开机--BatchStartNodes
     *
     * 节点批量开机
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchStartNodesRequest 请求对象
     * @return AsyncInvoker<BatchStartNodesRequest, BatchStartNodesResponse>
     */
    public AsyncInvoker<BatchStartNodesRequest, BatchStartNodesResponse> batchStartNodesAsyncInvoker(
        BatchStartNodesRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.batchStartNodes, hcClient);
    }

    /**
     * 节点批量关机-BatchStopNodes
     *
     * 节点批量关机接口
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchStopNodesRequest 请求对象
     * @return CompletableFuture<BatchStopNodesResponse>
     */
    public CompletableFuture<BatchStopNodesResponse> batchStopNodesAsync(BatchStopNodesRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.batchStopNodes);
    }

    /**
     * 节点批量关机-BatchStopNodes
     *
     * 节点批量关机接口
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchStopNodesRequest 请求对象
     * @return AsyncInvoker<BatchStopNodesRequest, BatchStopNodesResponse>
     */
    public AsyncInvoker<BatchStopNodesRequest, BatchStopNodesResponse> batchStopNodesAsyncInvoker(
        BatchStopNodesRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.batchStopNodes, hcClient);
    }

    /**
     * 节点绑定EIP-BindNodePublicip
     *
     * 节点绑定弹性公网IP
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BindNodePublicipRequest 请求对象
     * @return CompletableFuture<BindNodePublicipResponse>
     */
    public CompletableFuture<BindNodePublicipResponse> bindNodePublicipAsync(BindNodePublicipRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.bindNodePublicip);
    }

    /**
     * 节点绑定EIP-BindNodePublicip
     *
     * 节点绑定弹性公网IP
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BindNodePublicipRequest 请求对象
     * @return AsyncInvoker<BindNodePublicipRequest, BindNodePublicipResponse>
     */
    public AsyncInvoker<BindNodePublicipRequest, BindNodePublicipResponse> bindNodePublicipAsyncInvoker(
        BindNodePublicipRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.bindNodePublicip, hcClient);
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
     * @return CompletableFuture<DeleteNodeMetadataResponse>
     */
    public CompletableFuture<DeleteNodeMetadataResponse> deleteNodeMetadataAsync(DeleteNodeMetadataRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.deleteNodeMetadata);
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
     * @return AsyncInvoker<DeleteNodeMetadataRequest, DeleteNodeMetadataResponse>
     */
    public AsyncInvoker<DeleteNodeMetadataRequest, DeleteNodeMetadataResponse> deleteNodeMetadataAsyncInvoker(
        DeleteNodeMetadataRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.deleteNodeMetadata, hcClient);
    }

    /**
     * 节点解绑VPC网卡-DetachNodeInterface
     *
     * 节点解绑VPC网卡
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DetachNodeInterfaceRequest 请求对象
     * @return CompletableFuture<DetachNodeInterfaceResponse>
     */
    public CompletableFuture<DetachNodeInterfaceResponse> detachNodeInterfaceAsync(DetachNodeInterfaceRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.detachNodeInterface);
    }

    /**
     * 节点解绑VPC网卡-DetachNodeInterface
     *
     * 节点解绑VPC网卡
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DetachNodeInterfaceRequest 请求对象
     * @return AsyncInvoker<DetachNodeInterfaceRequest, DetachNodeInterfaceResponse>
     */
    public AsyncInvoker<DetachNodeInterfaceRequest, DetachNodeInterfaceResponse> detachNodeInterfaceAsyncInvoker(
        DetachNodeInterfaceRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.detachNodeInterface, hcClient);
    }

    /**
     * 节点解绑磁盘-DetachNodeVolume
     *
     * 节点解绑磁盘
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DetachNodeVolumeRequest 请求对象
     * @return CompletableFuture<DetachNodeVolumeResponse>
     */
    public CompletableFuture<DetachNodeVolumeResponse> detachNodeVolumeAsync(DetachNodeVolumeRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.detachNodeVolume);
    }

    /**
     * 节点解绑磁盘-DetachNodeVolume
     *
     * 节点解绑磁盘
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DetachNodeVolumeRequest 请求对象
     * @return AsyncInvoker<DetachNodeVolumeRequest, DetachNodeVolumeResponse>
     */
    public AsyncInvoker<DetachNodeVolumeRequest, DetachNodeVolumeResponse> detachNodeVolumeAsyncInvoker(
        DetachNodeVolumeRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.detachNodeVolume, hcClient);
    }

    /**
     * 查询用户节点列表--ListNodes
     *
     * 分页查询用户节点列表，注意：如果节点status_reason不为空，说明节点对应操作失败
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListNodesRequest 请求对象
     * @return CompletableFuture<ListNodesResponse>
     */
    public CompletableFuture<ListNodesResponse> listNodesAsync(ListNodesRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.listNodes);
    }

    /**
     * 查询用户节点列表--ListNodes
     *
     * 分页查询用户节点列表，注意：如果节点status_reason不为空，说明节点对应操作失败
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListNodesRequest 请求对象
     * @return AsyncInvoker<ListNodesRequest, ListNodesResponse>
     */
    public AsyncInvoker<ListNodesRequest, ListNodesResponse> listNodesAsyncInvoker(ListNodesRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.listNodes, hcClient);
    }

    /**
     * 查询节点服务器-ShowNode
     *
     * 根据节点ID查询节点服务器详情，注意：如果节点status_reason不为空，说明节点对应操作失败
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowNodeRequest 请求对象
     * @return CompletableFuture<ShowNodeResponse>
     */
    public CompletableFuture<ShowNodeResponse> showNodeAsync(ShowNodeRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.showNode);
    }

    /**
     * 查询节点服务器-ShowNode
     *
     * 根据节点ID查询节点服务器详情，注意：如果节点status_reason不为空，说明节点对应操作失败
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowNodeRequest 请求对象
     * @return AsyncInvoker<ShowNodeRequest, ShowNodeResponse>
     */
    public AsyncInvoker<ShowNodeRequest, ShowNodeResponse> showNodeAsyncInvoker(ShowNodeRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.showNode, hcClient);
    }

    /**
     * 节点解绑EIP-UnbindNodePublicip
     *
     * 节点解绑弹性公网IP
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UnbindNodePublicipRequest 请求对象
     * @return CompletableFuture<UnbindNodePublicipResponse>
     */
    public CompletableFuture<UnbindNodePublicipResponse> unbindNodePublicipAsync(UnbindNodePublicipRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.unbindNodePublicip);
    }

    /**
     * 节点解绑EIP-UnbindNodePublicip
     *
     * 节点解绑弹性公网IP
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UnbindNodePublicipRequest 请求对象
     * @return AsyncInvoker<UnbindNodePublicipRequest, UnbindNodePublicipResponse>
     */
    public AsyncInvoker<UnbindNodePublicipRequest, UnbindNodePublicipResponse> unbindNodePublicipAsyncInvoker(
        UnbindNodePublicipRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.unbindNodePublicip, hcClient);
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
     * @return CompletableFuture<UpdateNodeMetadataResponse>
     */
    public CompletableFuture<UpdateNodeMetadataResponse> updateNodeMetadataAsync(UpdateNodeMetadataRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.updateNodeMetadata);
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
     * @return AsyncInvoker<UpdateNodeMetadataRequest, UpdateNodeMetadataResponse>
     */
    public AsyncInvoker<UpdateNodeMetadataRequest, UpdateNodeMetadataResponse> updateNodeMetadataAsyncInvoker(
        UpdateNodeMetadataRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.updateNodeMetadata, hcClient);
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
     * @return CompletableFuture<ListNodeHealthResponse>
     */
    public CompletableFuture<ListNodeHealthResponse> listNodeHealthAsync(ListNodeHealthRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.listNodeHealth);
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
     * @return AsyncInvoker<ListNodeHealthRequest, ListNodeHealthResponse>
     */
    public AsyncInvoker<ListNodeHealthRequest, ListNodeHealthResponse> listNodeHealthAsyncInvoker(
        ListNodeHealthRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.listNodeHealth, hcClient);
    }

    /**
     * 查询节点健康状态统计-ShowNodeHealthSummary
     *
     * 查询节点健康状态统计，按健康状态分组返回节点数量。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowNodeHealthSummaryRequest 请求对象
     * @return CompletableFuture<ShowNodeHealthSummaryResponse>
     */
    public CompletableFuture<ShowNodeHealthSummaryResponse> showNodeHealthSummaryAsync(
        ShowNodeHealthSummaryRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.showNodeHealthSummary);
    }

    /**
     * 查询节点健康状态统计-ShowNodeHealthSummary
     *
     * 查询节点健康状态统计，按健康状态分组返回节点数量。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowNodeHealthSummaryRequest 请求对象
     * @return AsyncInvoker<ShowNodeHealthSummaryRequest, ShowNodeHealthSummaryResponse>
     */
    public AsyncInvoker<ShowNodeHealthSummaryRequest, ShowNodeHealthSummaryResponse> showNodeHealthSummaryAsyncInvoker(
        ShowNodeHealthSummaryRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.showNodeHealthSummary, hcClient);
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
     * @return CompletableFuture<CountNodesByTagResponse>
     */
    public CompletableFuture<CountNodesByTagResponse> countNodesByTagAsync(CountNodesByTagRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.countNodesByTag);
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
     * @return AsyncInvoker<CountNodesByTagRequest, CountNodesByTagResponse>
     */
    public AsyncInvoker<CountNodesByTagRequest, CountNodesByTagResponse> countNodesByTagAsyncInvoker(
        CountNodesByTagRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.countNodesByTag, hcClient);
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
     * @return CompletableFuture<CreateNodeTagsResponse>
     */
    public CompletableFuture<CreateNodeTagsResponse> createNodeTagsAsync(CreateNodeTagsRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.createNodeTags);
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
     * @return AsyncInvoker<CreateNodeTagsRequest, CreateNodeTagsResponse>
     */
    public AsyncInvoker<CreateNodeTagsRequest, CreateNodeTagsResponse> createNodeTagsAsyncInvoker(
        CreateNodeTagsRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.createNodeTags, hcClient);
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
     * @return CompletableFuture<DeleteNodeTagsResponse>
     */
    public CompletableFuture<DeleteNodeTagsResponse> deleteNodeTagsAsync(DeleteNodeTagsRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.deleteNodeTags);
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
     * @return AsyncInvoker<DeleteNodeTagsRequest, DeleteNodeTagsResponse>
     */
    public AsyncInvoker<DeleteNodeTagsRequest, DeleteNodeTagsResponse> deleteNodeTagsAsyncInvoker(
        DeleteNodeTagsRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.deleteNodeTags, hcClient);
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
     * @return CompletableFuture<ListNodeTagsResponse>
     */
    public CompletableFuture<ListNodeTagsResponse> listNodeTagsAsync(ListNodeTagsRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.listNodeTags);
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
     * @return AsyncInvoker<ListNodeTagsRequest, ListNodeTagsResponse>
     */
    public AsyncInvoker<ListNodeTagsRequest, ListNodeTagsResponse> listNodeTagsAsyncInvoker(
        ListNodeTagsRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.listNodeTags, hcClient);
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
     * @return CompletableFuture<ListNodesByTagResponse>
     */
    public CompletableFuture<ListNodesByTagResponse> listNodesByTagAsync(ListNodesByTagRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.listNodesByTag);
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
     * @return AsyncInvoker<ListNodesByTagRequest, ListNodesByTagResponse>
     */
    public AsyncInvoker<ListNodesByTagRequest, ListNodesByTagResponse> listNodesByTagAsyncInvoker(
        ListNodesByTagRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.listNodesByTag, hcClient);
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
     * @return CompletableFuture<ListProjectNodeTagsResponse>
     */
    public CompletableFuture<ListProjectNodeTagsResponse> listProjectNodeTagsAsync(ListProjectNodeTagsRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.listProjectNodeTags);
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
     * @return AsyncInvoker<ListProjectNodeTagsRequest, ListProjectNodeTagsResponse>
     */
    public AsyncInvoker<ListProjectNodeTagsRequest, ListProjectNodeTagsResponse> listProjectNodeTagsAsyncInvoker(
        ListProjectNodeTagsRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.listProjectNodeTags, hcClient);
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
     * @return CompletableFuture<ListNodeTypesResponse>
     */
    public CompletableFuture<ListNodeTypesResponse> listNodeTypesAsync(ListNodeTypesRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.listNodeTypes);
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
     * @return AsyncInvoker<ListNodeTypesRequest, ListNodeTypesResponse>
     */
    public AsyncInvoker<ListNodeTypesRequest, ListNodeTypesResponse> listNodeTypesAsyncInvoker(
        ListNodeTypesRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.listNodeTypes, hcClient);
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
     * @return CompletableFuture<ShowNodeTypeResponse>
     */
    public CompletableFuture<ShowNodeTypeResponse> showNodeTypeAsync(ShowNodeTypeRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.showNodeType);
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
     * @return AsyncInvoker<ShowNodeTypeRequest, ShowNodeTypeResponse>
     */
    public AsyncInvoker<ShowNodeTypeRequest, ShowNodeTypeResponse> showNodeTypeAsyncInvoker(
        ShowNodeTypeRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.showNodeType, hcClient);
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
     * @return CompletableFuture<ListOperationsResponse>
     */
    public CompletableFuture<ListOperationsResponse> listOperationsAsync(ListOperationsRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.listOperations);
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
     * @return AsyncInvoker<ListOperationsRequest, ListOperationsResponse>
     */
    public AsyncInvoker<ListOperationsRequest, ListOperationsResponse> listOperationsAsyncInvoker(
        ListOperationsRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.listOperations, hcClient);
    }

    /**
     * 查询operation详情-ShowOperation
     *
     * 查询operation详情接口，用于获取指定操作记录的详细信息，包括操作类型、状态、创建时间、更新时间及关联的超节点/节点ID等。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowOperationRequest 请求对象
     * @return CompletableFuture<ShowOperationResponse>
     */
    public CompletableFuture<ShowOperationResponse> showOperationAsync(ShowOperationRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.showOperation);
    }

    /**
     * 查询operation详情-ShowOperation
     *
     * 查询operation详情接口，用于获取指定操作记录的详细信息，包括操作类型、状态、创建时间、更新时间及关联的超节点/节点ID等。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowOperationRequest 请求对象
     * @return AsyncInvoker<ShowOperationRequest, ShowOperationResponse>
     */
    public AsyncInvoker<ShowOperationRequest, ShowOperationResponse> showOperationAsyncInvoker(
        ShowOperationRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.showOperation, hcClient);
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
     * @return CompletableFuture<AcceptScheduledEventResponse>
     */
    public CompletableFuture<AcceptScheduledEventResponse> acceptScheduledEventAsync(
        AcceptScheduledEventRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.acceptScheduledEvent);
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
     * @return AsyncInvoker<AcceptScheduledEventRequest, AcceptScheduledEventResponse>
     */
    public AsyncInvoker<AcceptScheduledEventRequest, AcceptScheduledEventResponse> acceptScheduledEventAsyncInvoker(
        AcceptScheduledEventRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.acceptScheduledEvent, hcClient);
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
     * @return CompletableFuture<ListScheduledEventsResponse>
     */
    public CompletableFuture<ListScheduledEventsResponse> listScheduledEventsAsync(ListScheduledEventsRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.listScheduledEvents);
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
     * @return AsyncInvoker<ListScheduledEventsRequest, ListScheduledEventsResponse>
     */
    public AsyncInvoker<ListScheduledEventsRequest, ListScheduledEventsResponse> listScheduledEventsAsyncInvoker(
        ListScheduledEventsRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.listScheduledEvents, hcClient);
    }

    /**
     * 列举软件-ListSoftware
     *
     * 列举软件接口提供用户根据超节点类型族、软件类型和软件状态过滤获取软件信息的能力。适用于以下场景：用户需要升级昇腾软件配套时，可以根据自己的超节点类型族来获取可升级的软件版本信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSoftwareRequest 请求对象
     * @return CompletableFuture<ListSoftwareResponse>
     */
    public CompletableFuture<ListSoftwareResponse> listSoftwareAsync(ListSoftwareRequest request) {
        return hcClient.asyncInvokeHttp(request, AicsMeta.listSoftware);
    }

    /**
     * 列举软件-ListSoftware
     *
     * 列举软件接口提供用户根据超节点类型族、软件类型和软件状态过滤获取软件信息的能力。适用于以下场景：用户需要升级昇腾软件配套时，可以根据自己的超节点类型族来获取可升级的软件版本信息。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSoftwareRequest 请求对象
     * @return AsyncInvoker<ListSoftwareRequest, ListSoftwareResponse>
     */
    public AsyncInvoker<ListSoftwareRequest, ListSoftwareResponse> listSoftwareAsyncInvoker(
        ListSoftwareRequest request) {
        return new AsyncInvoker<>(request, AicsMeta.listSoftware, hcClient);
    }

}
