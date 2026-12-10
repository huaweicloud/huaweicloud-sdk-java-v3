package com.huaweicloud.sdk.aics.v2;

import com.huaweicloud.sdk.aics.v2.model.AcceptScheduledEventRequest;
import com.huaweicloud.sdk.aics.v2.model.AcceptScheduledEventResponse;
import com.huaweicloud.sdk.aics.v2.model.AttachNodeInterfaceRequest;
import com.huaweicloud.sdk.aics.v2.model.AttachNodeInterfaceResponse;
import com.huaweicloud.sdk.aics.v2.model.AttachNodeVolumeRequest;
import com.huaweicloud.sdk.aics.v2.model.AttachNodeVolumeRequestBody;
import com.huaweicloud.sdk.aics.v2.model.AttachNodeVolumeResponse;
import com.huaweicloud.sdk.aics.v2.model.BatchCreateNodesRequest;
import com.huaweicloud.sdk.aics.v2.model.BatchCreateNodesResponse;
import com.huaweicloud.sdk.aics.v2.model.BatchDeleteNodesRequest;
import com.huaweicloud.sdk.aics.v2.model.BatchDeleteNodesRequestBody;
import com.huaweicloud.sdk.aics.v2.model.BatchDeleteNodesResponse;
import com.huaweicloud.sdk.aics.v2.model.BatchOperateNodesRequestBody;
import com.huaweicloud.sdk.aics.v2.model.BatchRebootNodesRequest;
import com.huaweicloud.sdk.aics.v2.model.BatchRebootNodesResponse;
import com.huaweicloud.sdk.aics.v2.model.BatchReimageNodesRequest;
import com.huaweicloud.sdk.aics.v2.model.BatchReimageNodesResponse;
import com.huaweicloud.sdk.aics.v2.model.BatchReimageRequestBody;
import com.huaweicloud.sdk.aics.v2.model.BatchReinstallNodesRequest;
import com.huaweicloud.sdk.aics.v2.model.BatchReinstallNodesResponse;
import com.huaweicloud.sdk.aics.v2.model.BatchReinstallRequestBody;
import com.huaweicloud.sdk.aics.v2.model.BatchStartNodesRequest;
import com.huaweicloud.sdk.aics.v2.model.BatchStartNodesResponse;
import com.huaweicloud.sdk.aics.v2.model.BatchStopNodesRequest;
import com.huaweicloud.sdk.aics.v2.model.BatchStopNodesResponse;
import com.huaweicloud.sdk.aics.v2.model.BindNodePublicipRequest;
import com.huaweicloud.sdk.aics.v2.model.BindNodePublicipRequestBody;
import com.huaweicloud.sdk.aics.v2.model.BindNodePublicipResponse;
import com.huaweicloud.sdk.aics.v2.model.CountHypernodesByTagRequest;
import com.huaweicloud.sdk.aics.v2.model.CountHypernodesByTagResponse;
import com.huaweicloud.sdk.aics.v2.model.CountNodesByTagRequest;
import com.huaweicloud.sdk.aics.v2.model.CountNodesByTagResponse;
import com.huaweicloud.sdk.aics.v2.model.CreateClusterRequest;
import com.huaweicloud.sdk.aics.v2.model.CreateClusterRequestBody;
import com.huaweicloud.sdk.aics.v2.model.CreateClusterResponse;
import com.huaweicloud.sdk.aics.v2.model.CreateHyperGroupRequest;
import com.huaweicloud.sdk.aics.v2.model.CreateHyperGroupRequestBody;
import com.huaweicloud.sdk.aics.v2.model.CreateHyperGroupResponse;
import com.huaweicloud.sdk.aics.v2.model.CreateHypernodeRequest;
import com.huaweicloud.sdk.aics.v2.model.CreateHypernodeRequestBody;
import com.huaweicloud.sdk.aics.v2.model.CreateHypernodeResponse;
import com.huaweicloud.sdk.aics.v2.model.CreateHypernodeTagsRequest;
import com.huaweicloud.sdk.aics.v2.model.CreateHypernodeTagsResponse;
import com.huaweicloud.sdk.aics.v2.model.CreateNodeTagsRequest;
import com.huaweicloud.sdk.aics.v2.model.CreateNodeTagsResponse;
import com.huaweicloud.sdk.aics.v2.model.CreateNodesRequestBody;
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
import com.huaweicloud.sdk.aics.v2.model.InterfaceAttachRequestBody;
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
import com.huaweicloud.sdk.aics.v2.model.ResourceInstanceListQueryRequestBody;
import com.huaweicloud.sdk.aics.v2.model.ResourceTagBatchActionRequestBody;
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
import com.huaweicloud.sdk.aics.v2.model.UpdateClusterRequestBody;
import com.huaweicloud.sdk.aics.v2.model.UpdateClusterResponse;
import com.huaweicloud.sdk.aics.v2.model.UpdateHypernodeMetadataRequest;
import com.huaweicloud.sdk.aics.v2.model.UpdateHypernodeMetadataRequestBody;
import com.huaweicloud.sdk.aics.v2.model.UpdateHypernodeMetadataResponse;
import com.huaweicloud.sdk.aics.v2.model.UpdateNodeMetadataRequest;
import com.huaweicloud.sdk.aics.v2.model.UpdateNodeMetadataRequestBody;
import com.huaweicloud.sdk.aics.v2.model.UpdateNodeMetadataResponse;
import com.huaweicloud.sdk.core.TypeCasts;
import com.huaweicloud.sdk.core.http.FieldExistence;
import com.huaweicloud.sdk.core.http.HttpMethod;
import com.huaweicloud.sdk.core.http.HttpRequestDef;
import com.huaweicloud.sdk.core.http.LocationType;

import java.util.List;

@SuppressWarnings("unchecked")
public class AicsMeta {

    public static final HttpRequestDef<ListCapacityEvaluationRequest, ListCapacityEvaluationResponse> listCapacityEvaluation =
        genForListCapacityEvaluation();

    private static HttpRequestDef<ListCapacityEvaluationRequest, ListCapacityEvaluationResponse> genForListCapacityEvaluation() {
        // basic
        HttpRequestDef.Builder<ListCapacityEvaluationRequest, ListCapacityEvaluationResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListCapacityEvaluationRequest.class, ListCapacityEvaluationResponse.class)
            .withName("ListCapacityEvaluation")
            .withUri("/v2/{project_id}/capacity-evaluation")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("marker",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListCapacityEvaluationRequest::getMarker, ListCapacityEvaluationRequest::setMarker));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListCapacityEvaluationRequest::getLimit, ListCapacityEvaluationRequest::setLimit));
        builder.<List<String>>withRequestField("hypernode_types",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(List.class),
            f -> f.withMarshaller(ListCapacityEvaluationRequest::getHypernodeTypes,
                ListCapacityEvaluationRequest::setHypernodeTypes));
        builder.<List<String>>withRequestField("node_types",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(List.class),
            f -> f.withMarshaller(ListCapacityEvaluationRequest::getNodeTypes,
                ListCapacityEvaluationRequest::setNodeTypes));
        builder.<String>withRequestField("availability_zone_id",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListCapacityEvaluationRequest::getAvailabilityZoneId,
                ListCapacityEvaluationRequest::setAvailabilityZoneId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListClusterCapacityEvaluationRequest, ListClusterCapacityEvaluationResponse> listClusterCapacityEvaluation =
        genForListClusterCapacityEvaluation();

    private static HttpRequestDef<ListClusterCapacityEvaluationRequest, ListClusterCapacityEvaluationResponse> genForListClusterCapacityEvaluation() {
        // basic
        HttpRequestDef.Builder<ListClusterCapacityEvaluationRequest, ListClusterCapacityEvaluationResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ListClusterCapacityEvaluationRequest.class,
                    ListClusterCapacityEvaluationResponse.class)
                .withName("ListClusterCapacityEvaluation")
                .withUri("/v2/{project_id}/cluster-capacity-evaluation")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("marker",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListClusterCapacityEvaluationRequest::getMarker,
                ListClusterCapacityEvaluationRequest::setMarker));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListClusterCapacityEvaluationRequest::getLimit,
                ListClusterCapacityEvaluationRequest::setLimit));
        builder.<List<String>>withRequestField("hypernode_types",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(List.class),
            f -> f.withMarshaller(ListClusterCapacityEvaluationRequest::getHypernodeTypes,
                ListClusterCapacityEvaluationRequest::setHypernodeTypes));
        builder.<List<String>>withRequestField("node_types",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(List.class),
            f -> f.withMarshaller(ListClusterCapacityEvaluationRequest::getNodeTypes,
                ListClusterCapacityEvaluationRequest::setNodeTypes));
        builder.<String>withRequestField("cluster_id",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListClusterCapacityEvaluationRequest::getClusterId,
                ListClusterCapacityEvaluationRequest::setClusterId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListHyperGroupCapacityEvaluationRequest, ListHyperGroupCapacityEvaluationResponse> listHyperGroupCapacityEvaluation =
        genForListHyperGroupCapacityEvaluation();

    private static HttpRequestDef<ListHyperGroupCapacityEvaluationRequest, ListHyperGroupCapacityEvaluationResponse> genForListHyperGroupCapacityEvaluation() {
        // basic
        HttpRequestDef.Builder<ListHyperGroupCapacityEvaluationRequest, ListHyperGroupCapacityEvaluationResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ListHyperGroupCapacityEvaluationRequest.class,
                    ListHyperGroupCapacityEvaluationResponse.class)
                .withName("ListHyperGroupCapacityEvaluation")
                .withUri("/v2/{project_id}/hyper-group-capacity-evaluation")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("marker",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListHyperGroupCapacityEvaluationRequest::getMarker,
                ListHyperGroupCapacityEvaluationRequest::setMarker));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListHyperGroupCapacityEvaluationRequest::getLimit,
                ListHyperGroupCapacityEvaluationRequest::setLimit));
        builder.<List<String>>withRequestField("hypernode_types",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(List.class),
            f -> f.withMarshaller(ListHyperGroupCapacityEvaluationRequest::getHypernodeTypes,
                ListHyperGroupCapacityEvaluationRequest::setHypernodeTypes));
        builder.<String>withRequestField("hyper_group_id",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListHyperGroupCapacityEvaluationRequest::getHyperGroupId,
                ListHyperGroupCapacityEvaluationRequest::setHyperGroupId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreateClusterRequest, CreateClusterResponse> createCluster =
        genForCreateCluster();

    private static HttpRequestDef<CreateClusterRequest, CreateClusterResponse> genForCreateCluster() {
        // basic
        HttpRequestDef.Builder<CreateClusterRequest, CreateClusterResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, CreateClusterRequest.class, CreateClusterResponse.class)
                .withName("CreateCluster")
                .withUri("/v2/{project_id}/clusters")
                .withContentType("application/json");

        // requests
        builder.<CreateClusterRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(CreateClusterRequestBody.class),
            f -> f.withMarshaller(CreateClusterRequest::getBody, CreateClusterRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeleteClusterRequest, DeleteClusterResponse> deleteCluster =
        genForDeleteCluster();

    private static HttpRequestDef<DeleteClusterRequest, DeleteClusterResponse> genForDeleteCluster() {
        // basic
        HttpRequestDef.Builder<DeleteClusterRequest, DeleteClusterResponse> builder =
            HttpRequestDef.builder(HttpMethod.DELETE, DeleteClusterRequest.class, DeleteClusterResponse.class)
                .withName("DeleteCluster")
                .withUri("/v2/{project_id}/clusters/{cluster_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("cluster_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteClusterRequest::getClusterId, DeleteClusterRequest::setClusterId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListClusterStatisticsRequest, ListClusterStatisticsResponse> listClusterStatistics =
        genForListClusterStatistics();

    private static HttpRequestDef<ListClusterStatisticsRequest, ListClusterStatisticsResponse> genForListClusterStatistics() {
        // basic
        HttpRequestDef.Builder<ListClusterStatisticsRequest, ListClusterStatisticsResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListClusterStatisticsRequest.class, ListClusterStatisticsResponse.class)
            .withName("ListClusterStatistics")
            .withUri("/v2/{project_id}/clusters/statistics")
            .withContentType("application/json");

        // requests
        builder.<List<String>>withRequestField("cluster_ids",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(List.class),
            f -> f.withMarshaller(ListClusterStatisticsRequest::getClusterIds,
                ListClusterStatisticsRequest::setClusterIds));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListClusterStatisticsRequest::getLimit, ListClusterStatisticsRequest::setLimit));
        builder.<String>withRequestField("marker",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListClusterStatisticsRequest::getMarker, ListClusterStatisticsRequest::setMarker));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListClustersRequest, ListClustersResponse> listClusters = genForListClusters();

    private static HttpRequestDef<ListClustersRequest, ListClustersResponse> genForListClusters() {
        // basic
        HttpRequestDef.Builder<ListClustersRequest, ListClustersResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListClustersRequest.class, ListClustersResponse.class)
                .withName("ListClusters")
                .withUri("/v2/{project_id}/clusters")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("availability_zone_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListClustersRequest::getAvailabilityZoneId,
                ListClustersRequest::setAvailabilityZoneId));
        builder.<String>withRequestField("cluster_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListClustersRequest::getClusterId, ListClustersRequest::setClusterId));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListClustersRequest::getLimit, ListClustersRequest::setLimit));
        builder.<String>withRequestField("marker",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListClustersRequest::getMarker, ListClustersRequest::setMarker));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowClusterRequest, ShowClusterResponse> showCluster = genForShowCluster();

    private static HttpRequestDef<ShowClusterRequest, ShowClusterResponse> genForShowCluster() {
        // basic
        HttpRequestDef.Builder<ShowClusterRequest, ShowClusterResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowClusterRequest.class, ShowClusterResponse.class)
                .withName("ShowCluster")
                .withUri("/v2/{project_id}/clusters/{cluster_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("cluster_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowClusterRequest::getClusterId, ShowClusterRequest::setClusterId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdateClusterRequest, UpdateClusterResponse> updateCluster =
        genForUpdateCluster();

    private static HttpRequestDef<UpdateClusterRequest, UpdateClusterResponse> genForUpdateCluster() {
        // basic
        HttpRequestDef.Builder<UpdateClusterRequest, UpdateClusterResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, UpdateClusterRequest.class, UpdateClusterResponse.class)
                .withName("UpdateCluster")
                .withUri("/v2/{project_id}/clusters/{cluster_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("cluster_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateClusterRequest::getClusterId, UpdateClusterRequest::setClusterId));
        builder.<UpdateClusterRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpdateClusterRequestBody.class),
            f -> f.withMarshaller(UpdateClusterRequest::getBody, UpdateClusterRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListFeatureConfigsRequest, ListFeatureConfigsResponse> listFeatureConfigs =
        genForListFeatureConfigs();

    private static HttpRequestDef<ListFeatureConfigsRequest, ListFeatureConfigsResponse> genForListFeatureConfigs() {
        // basic
        HttpRequestDef.Builder<ListFeatureConfigsRequest, ListFeatureConfigsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListFeatureConfigsRequest.class, ListFeatureConfigsResponse.class)
                .withName("ListFeatureConfigs")
                .withUri("/v2/{project_id}/feature-configs")
                .withContentType("application/json");

        // requests

        // response

        builder.<String>withResponseField("X-Request-Id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(ListFeatureConfigsResponse::getXRequestId,
                ListFeatureConfigsResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<CreateHyperGroupRequest, CreateHyperGroupResponse> createHyperGroup =
        genForCreateHyperGroup();

    private static HttpRequestDef<CreateHyperGroupRequest, CreateHyperGroupResponse> genForCreateHyperGroup() {
        // basic
        HttpRequestDef.Builder<CreateHyperGroupRequest, CreateHyperGroupResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, CreateHyperGroupRequest.class, CreateHyperGroupResponse.class)
                .withName("CreateHyperGroup")
                .withUri("/v2/{project_id}/hyper-groups")
                .withContentType("application/json");

        // requests
        builder.<CreateHyperGroupRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(CreateHyperGroupRequestBody.class),
            f -> f.withMarshaller(CreateHyperGroupRequest::getBody, CreateHyperGroupRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeleteHyperGroupRequest, DeleteHyperGroupResponse> deleteHyperGroup =
        genForDeleteHyperGroup();

    private static HttpRequestDef<DeleteHyperGroupRequest, DeleteHyperGroupResponse> genForDeleteHyperGroup() {
        // basic
        HttpRequestDef.Builder<DeleteHyperGroupRequest, DeleteHyperGroupResponse> builder =
            HttpRequestDef.builder(HttpMethod.DELETE, DeleteHyperGroupRequest.class, DeleteHyperGroupResponse.class)
                .withName("DeleteHyperGroup")
                .withUri("/v2/{project_id}/hyper-groups/{hyper_group_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("hyper_group_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteHyperGroupRequest::getHyperGroupId, DeleteHyperGroupRequest::setHyperGroupId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListHyperGroupsRequest, ListHyperGroupsResponse> listHyperGroups =
        genForListHyperGroups();

    private static HttpRequestDef<ListHyperGroupsRequest, ListHyperGroupsResponse> genForListHyperGroups() {
        // basic
        HttpRequestDef.Builder<ListHyperGroupsRequest, ListHyperGroupsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListHyperGroupsRequest.class, ListHyperGroupsResponse.class)
                .withName("ListHyperGroups")
                .withUri("/v2/{project_id}/hyper-groups")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListHyperGroupsRequest::getId, ListHyperGroupsRequest::setId));
        builder.<String>withRequestField("cluster_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListHyperGroupsRequest::getClusterId, ListHyperGroupsRequest::setClusterId));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListHyperGroupsRequest::getLimit, ListHyperGroupsRequest::setLimit));
        builder.<String>withRequestField("marker",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListHyperGroupsRequest::getMarker, ListHyperGroupsRequest::setMarker));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowHyperGroupRequest, ShowHyperGroupResponse> showHyperGroup =
        genForShowHyperGroup();

    private static HttpRequestDef<ShowHyperGroupRequest, ShowHyperGroupResponse> genForShowHyperGroup() {
        // basic
        HttpRequestDef.Builder<ShowHyperGroupRequest, ShowHyperGroupResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowHyperGroupRequest.class, ShowHyperGroupResponse.class)
                .withName("ShowHyperGroup")
                .withUri("/v2/{project_id}/hyper-groups/{hyper_group_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("hyper_group_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowHyperGroupRequest::getHyperGroupId, ShowHyperGroupRequest::setHyperGroupId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreateHypernodeRequest, CreateHypernodeResponse> createHypernode =
        genForCreateHypernode();

    private static HttpRequestDef<CreateHypernodeRequest, CreateHypernodeResponse> genForCreateHypernode() {
        // basic
        HttpRequestDef.Builder<CreateHypernodeRequest, CreateHypernodeResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, CreateHypernodeRequest.class, CreateHypernodeResponse.class)
                .withName("CreateHypernode")
                .withUri("/v2/{project_id}/hypernodes")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("X-Client-Token",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreateHypernodeRequest::getXClientToken, CreateHypernodeRequest::setXClientToken));
        builder.<CreateHypernodeRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(CreateHypernodeRequestBody.class),
            f -> f.withMarshaller(CreateHypernodeRequest::getBody, CreateHypernodeRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeleteHypernodeRequest, DeleteHypernodeResponse> deleteHypernode =
        genForDeleteHypernode();

    private static HttpRequestDef<DeleteHypernodeRequest, DeleteHypernodeResponse> genForDeleteHypernode() {
        // basic
        HttpRequestDef.Builder<DeleteHypernodeRequest, DeleteHypernodeResponse> builder =
            HttpRequestDef.builder(HttpMethod.DELETE, DeleteHypernodeRequest.class, DeleteHypernodeResponse.class)
                .withName("DeleteHypernode")
                .withUri("/v2/{project_id}/hypernodes/{hypernode_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("hypernode_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteHypernodeRequest::getHypernodeId, DeleteHypernodeRequest::setHypernodeId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeleteHypernodeMetadataRequest, DeleteHypernodeMetadataResponse> deleteHypernodeMetadata =
        genForDeleteHypernodeMetadata();

    private static HttpRequestDef<DeleteHypernodeMetadataRequest, DeleteHypernodeMetadataResponse> genForDeleteHypernodeMetadata() {
        // basic
        HttpRequestDef.Builder<DeleteHypernodeMetadataRequest, DeleteHypernodeMetadataResponse> builder = HttpRequestDef
            .builder(HttpMethod.DELETE, DeleteHypernodeMetadataRequest.class, DeleteHypernodeMetadataResponse.class)
            .withName("DeleteHypernodeMetadata")
            .withUri("/v2/{project_id}/hypernodes/{hypernode_id}/metadata/{key}")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("hypernode_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteHypernodeMetadataRequest::getHypernodeId,
                DeleteHypernodeMetadataRequest::setHypernodeId));
        builder.<String>withRequestField("key",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteHypernodeMetadataRequest::getKey, DeleteHypernodeMetadataRequest::setKey));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListHypernodesRequest, ListHypernodesResponse> listHypernodes =
        genForListHypernodes();

    private static HttpRequestDef<ListHypernodesRequest, ListHypernodesResponse> genForListHypernodes() {
        // basic
        HttpRequestDef.Builder<ListHypernodesRequest, ListHypernodesResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListHypernodesRequest.class, ListHypernodesResponse.class)
                .withName("ListHypernodes")
                .withUri("/v2/{project_id}/hypernodes")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("cluster_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListHypernodesRequest::getClusterId, ListHypernodesRequest::setClusterId));
        builder.<String>withRequestField("hyper_group_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListHypernodesRequest::getHyperGroupId, ListHypernodesRequest::setHyperGroupId));
        builder.<List<String>>withRequestField("hypernode_ids",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(List.class),
            f -> f.withMarshaller(ListHypernodesRequest::getHypernodeIds, ListHypernodesRequest::setHypernodeIds));
        builder.<String>withRequestField("hypernode_type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListHypernodesRequest::getHypernodeType, ListHypernodesRequest::setHypernodeType));
        builder.<String>withRequestField("name",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListHypernodesRequest::getName, ListHypernodesRequest::setName));
        builder.<ListHypernodesRequest.ArchEnum>withRequestField("arch",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListHypernodesRequest.ArchEnum.class),
            f -> f.withMarshaller(ListHypernodesRequest::getArch, ListHypernodesRequest::setArch));
        builder.<ListHypernodesRequest.GenerationEnum>withRequestField("generation",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListHypernodesRequest.GenerationEnum.class),
            f -> f.withMarshaller(ListHypernodesRequest::getGeneration, ListHypernodesRequest::setGeneration));
        builder.<ListHypernodesRequest.StatusEnum>withRequestField("status",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListHypernodesRequest.StatusEnum.class),
            f -> f.withMarshaller(ListHypernodesRequest::getStatus, ListHypernodesRequest::setStatus));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListHypernodesRequest::getLimit, ListHypernodesRequest::setLimit));
        builder.<String>withRequestField("marker",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListHypernodesRequest::getMarker, ListHypernodesRequest::setMarker));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowHypernodeRequest, ShowHypernodeResponse> showHypernode =
        genForShowHypernode();

    private static HttpRequestDef<ShowHypernodeRequest, ShowHypernodeResponse> genForShowHypernode() {
        // basic
        HttpRequestDef.Builder<ShowHypernodeRequest, ShowHypernodeResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowHypernodeRequest.class, ShowHypernodeResponse.class)
                .withName("ShowHypernode")
                .withUri("/v2/{project_id}/hypernodes/{hypernode_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("hypernode_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowHypernodeRequest::getHypernodeId, ShowHypernodeRequest::setHypernodeId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdateHypernodeMetadataRequest, UpdateHypernodeMetadataResponse> updateHypernodeMetadata =
        genForUpdateHypernodeMetadata();

    private static HttpRequestDef<UpdateHypernodeMetadataRequest, UpdateHypernodeMetadataResponse> genForUpdateHypernodeMetadata() {
        // basic
        HttpRequestDef.Builder<UpdateHypernodeMetadataRequest, UpdateHypernodeMetadataResponse> builder = HttpRequestDef
            .builder(HttpMethod.POST, UpdateHypernodeMetadataRequest.class, UpdateHypernodeMetadataResponse.class)
            .withName("UpdateHypernodeMetadata")
            .withUri("/v2/{project_id}/hypernodes/{hypernode_id}/metadata")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("hypernode_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateHypernodeMetadataRequest::getHypernodeId,
                UpdateHypernodeMetadataRequest::setHypernodeId));
        builder.<UpdateHypernodeMetadataRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpdateHypernodeMetadataRequestBody.class),
            f -> f.withMarshaller(UpdateHypernodeMetadataRequest::getBody, UpdateHypernodeMetadataRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CountHypernodesByTagRequest, CountHypernodesByTagResponse> countHypernodesByTag =
        genForCountHypernodesByTag();

    private static HttpRequestDef<CountHypernodesByTagRequest, CountHypernodesByTagResponse> genForCountHypernodesByTag() {
        // basic
        HttpRequestDef.Builder<CountHypernodesByTagRequest, CountHypernodesByTagResponse> builder = HttpRequestDef
            .builder(HttpMethod.POST, CountHypernodesByTagRequest.class, CountHypernodesByTagResponse.class)
            .withName("CountHypernodesByTag")
            .withUri("/v2/{project_id}/hypernodes/resource-instances/count")
            .withContentType("application/json");

        // requests
        builder.<ResourceInstanceListQueryRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ResourceInstanceListQueryRequestBody.class),
            f -> f.withMarshaller(CountHypernodesByTagRequest::getBody, CountHypernodesByTagRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreateHypernodeTagsRequest, CreateHypernodeTagsResponse> createHypernodeTags =
        genForCreateHypernodeTags();

    private static HttpRequestDef<CreateHypernodeTagsRequest, CreateHypernodeTagsResponse> genForCreateHypernodeTags() {
        // basic
        HttpRequestDef.Builder<CreateHypernodeTagsRequest, CreateHypernodeTagsResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, CreateHypernodeTagsRequest.class, CreateHypernodeTagsResponse.class)
                .withName("CreateHypernodeTags")
                .withUri("/v2/{project_id}/hypernodes/{hypernode_id}/tags/create")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("hypernode_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreateHypernodeTagsRequest::getHypernodeId,
                CreateHypernodeTagsRequest::setHypernodeId));
        builder.<ResourceTagBatchActionRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ResourceTagBatchActionRequestBody.class),
            f -> f.withMarshaller(CreateHypernodeTagsRequest::getBody, CreateHypernodeTagsRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeleteHypernodeTagsRequest, DeleteHypernodeTagsResponse> deleteHypernodeTags =
        genForDeleteHypernodeTags();

    private static HttpRequestDef<DeleteHypernodeTagsRequest, DeleteHypernodeTagsResponse> genForDeleteHypernodeTags() {
        // basic
        HttpRequestDef.Builder<DeleteHypernodeTagsRequest, DeleteHypernodeTagsResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, DeleteHypernodeTagsRequest.class, DeleteHypernodeTagsResponse.class)
                .withName("DeleteHypernodeTags")
                .withUri("/v2/{project_id}/hypernodes/{hypernode_id}/tags/delete")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("hypernode_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteHypernodeTagsRequest::getHypernodeId,
                DeleteHypernodeTagsRequest::setHypernodeId));
        builder.<ResourceTagBatchActionRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ResourceTagBatchActionRequestBody.class),
            f -> f.withMarshaller(DeleteHypernodeTagsRequest::getBody, DeleteHypernodeTagsRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListHypernodeTagsRequest, ListHypernodeTagsResponse> listHypernodeTags =
        genForListHypernodeTags();

    private static HttpRequestDef<ListHypernodeTagsRequest, ListHypernodeTagsResponse> genForListHypernodeTags() {
        // basic
        HttpRequestDef.Builder<ListHypernodeTagsRequest, ListHypernodeTagsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListHypernodeTagsRequest.class, ListHypernodeTagsResponse.class)
                .withName("ListHypernodeTags")
                .withUri("/v2/{project_id}/hypernodes/{hypernode_id}/tags")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("hypernode_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListHypernodeTagsRequest::getHypernodeId, ListHypernodeTagsRequest::setHypernodeId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListHypernodesByTagRequest, ListHypernodesByTagResponse> listHypernodesByTag =
        genForListHypernodesByTag();

    private static HttpRequestDef<ListHypernodesByTagRequest, ListHypernodesByTagResponse> genForListHypernodesByTag() {
        // basic
        HttpRequestDef.Builder<ListHypernodesByTagRequest, ListHypernodesByTagResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, ListHypernodesByTagRequest.class, ListHypernodesByTagResponse.class)
                .withName("ListHypernodesByTag")
                .withUri("/v2/{project_id}/hypernodes/resource-instances/filter")
                .withContentType("application/json");

        // requests
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListHypernodesByTagRequest::getLimit, ListHypernodesByTagRequest::setLimit));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListHypernodesByTagRequest::getOffset, ListHypernodesByTagRequest::setOffset));
        builder.<ResourceInstanceListQueryRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ResourceInstanceListQueryRequestBody.class),
            f -> f.withMarshaller(ListHypernodesByTagRequest::getBody, ListHypernodesByTagRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListProjectHypernodeTagsRequest, ListProjectHypernodeTagsResponse> listProjectHypernodeTags =
        genForListProjectHypernodeTags();

    private static HttpRequestDef<ListProjectHypernodeTagsRequest, ListProjectHypernodeTagsResponse> genForListProjectHypernodeTags() {
        // basic
        HttpRequestDef.Builder<ListProjectHypernodeTagsRequest, ListProjectHypernodeTagsResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET, ListProjectHypernodeTagsRequest.class, ListProjectHypernodeTagsResponse.class)
                .withName("ListProjectHypernodeTags")
                .withUri("/v2/{project_id}/hypernodes/tags")
                .withContentType("application/json");

        // requests
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListProjectHypernodeTagsRequest::getLimit,
                ListProjectHypernodeTagsRequest::setLimit));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListProjectHypernodeTagsRequest::getOffset,
                ListProjectHypernodeTagsRequest::setOffset));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListHypernodeTypesRequest, ListHypernodeTypesResponse> listHypernodeTypes =
        genForListHypernodeTypes();

    private static HttpRequestDef<ListHypernodeTypesRequest, ListHypernodeTypesResponse> genForListHypernodeTypes() {
        // basic
        HttpRequestDef.Builder<ListHypernodeTypesRequest, ListHypernodeTypesResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListHypernodeTypesRequest.class, ListHypernodeTypesResponse.class)
                .withName("ListHypernodeTypes")
                .withUri("/v2/{project_id}/hypernode-types")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("family",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListHypernodeTypesRequest::getFamily, ListHypernodeTypesRequest::setFamily));
        builder.<ListHypernodeTypesRequest.StatusEnum>withRequestField("status",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListHypernodeTypesRequest.StatusEnum.class),
            f -> f.withMarshaller(ListHypernodeTypesRequest::getStatus, ListHypernodeTypesRequest::setStatus));
        builder.<ListHypernodeTypesRequest.ArchEnum>withRequestField("arch",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListHypernodeTypesRequest.ArchEnum.class),
            f -> f.withMarshaller(ListHypernodeTypesRequest::getArch, ListHypernodeTypesRequest::setArch));
        builder.<ListHypernodeTypesRequest.GenerationEnum>withRequestField("generation",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListHypernodeTypesRequest.GenerationEnum.class),
            f -> f.withMarshaller(ListHypernodeTypesRequest::getGeneration, ListHypernodeTypesRequest::setGeneration));
        builder.<ListHypernodeTypesRequest.HypernodeFormEnum>withRequestField("hypernode_form",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListHypernodeTypesRequest.HypernodeFormEnum.class),
            f -> f.withMarshaller(ListHypernodeTypesRequest::getHypernodeForm,
                ListHypernodeTypesRequest::setHypernodeForm));
        builder.<String>withRequestField("marker",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListHypernodeTypesRequest::getMarker, ListHypernodeTypesRequest::setMarker));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListHypernodeTypesRequest::getLimit, ListHypernodeTypesRequest::setLimit));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowHypernodeTypeRequest, ShowHypernodeTypeResponse> showHypernodeType =
        genForShowHypernodeType();

    private static HttpRequestDef<ShowHypernodeTypeRequest, ShowHypernodeTypeResponse> genForShowHypernodeType() {
        // basic
        HttpRequestDef.Builder<ShowHypernodeTypeRequest, ShowHypernodeTypeResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowHypernodeTypeRequest.class, ShowHypernodeTypeResponse.class)
                .withName("ShowHypernodeType")
                .withUri("/v2/{project_id}/hypernode-types/{hypernode_type_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("hypernode_type_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowHypernodeTypeRequest::getHypernodeTypeId,
                ShowHypernodeTypeRequest::setHypernodeTypeId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListImageHypernodeTypeFamiliesRequest, ListImageHypernodeTypeFamiliesResponse> listImageHypernodeTypeFamilies =
        genForListImageHypernodeTypeFamilies();

    private static HttpRequestDef<ListImageHypernodeTypeFamiliesRequest, ListImageHypernodeTypeFamiliesResponse> genForListImageHypernodeTypeFamilies() {
        // basic
        HttpRequestDef.Builder<ListImageHypernodeTypeFamiliesRequest, ListImageHypernodeTypeFamiliesResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET,
                    ListImageHypernodeTypeFamiliesRequest.class,
                    ListImageHypernodeTypeFamiliesResponse.class)
                .withName("ListImageHypernodeTypeFamilies")
                .withUri("/v2/{project_id}/images/{image_id}/hypernode-type-families")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("image_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListImageHypernodeTypeFamiliesRequest::getImageId,
                ListImageHypernodeTypeFamiliesRequest::setImageId));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListImageHypernodeTypeFamiliesRequest::getLimit,
                ListImageHypernodeTypeFamiliesRequest::setLimit));
        builder.<String>withRequestField("marker",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListImageHypernodeTypeFamiliesRequest::getMarker,
                ListImageHypernodeTypeFamiliesRequest::setMarker));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListImageNodeTypesRequest, ListImageNodeTypesResponse> listImageNodeTypes =
        genForListImageNodeTypes();

    private static HttpRequestDef<ListImageNodeTypesRequest, ListImageNodeTypesResponse> genForListImageNodeTypes() {
        // basic
        HttpRequestDef.Builder<ListImageNodeTypesRequest, ListImageNodeTypesResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListImageNodeTypesRequest.class, ListImageNodeTypesResponse.class)
                .withName("ListImageNodeTypes")
                .withUri("/v2/{project_id}/images/{image_id}/node-types")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("image_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListImageNodeTypesRequest::getImageId, ListImageNodeTypesRequest::setImageId));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListImageNodeTypesRequest::getLimit, ListImageNodeTypesRequest::setLimit));
        builder.<String>withRequestField("marker",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListImageNodeTypesRequest::getMarker, ListImageNodeTypesRequest::setMarker));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListImagesRequest, ListImagesResponse> listImages = genForListImages();

    private static HttpRequestDef<ListImagesRequest, ListImagesResponse> genForListImages() {
        // basic
        HttpRequestDef.Builder<ListImagesRequest, ListImagesResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListImagesRequest.class, ListImagesResponse.class)
                .withName("ListImages")
                .withUri("/v2/{project_id}/images")
                .withContentType("application/json");

        // requests
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListImagesRequest::getLimit, ListImagesRequest::setLimit));
        builder.<String>withRequestField("marker",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListImagesRequest::getMarker, ListImagesRequest::setMarker));
        builder.<List<String>>withRequestField("image_ids",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(List.class),
            f -> f.withMarshaller(ListImagesRequest::getImageIds, ListImagesRequest::setImageIds));
        builder.<String>withRequestField("name",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListImagesRequest::getName, ListImagesRequest::setName));
        builder.<ListImagesRequest.ArchEnum>withRequestField("arch",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListImagesRequest.ArchEnum.class),
            f -> f.withMarshaller(ListImagesRequest::getArch, ListImagesRequest::setArch));
        builder.<String>withRequestField("hypernode_type_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListImagesRequest::getHypernodeTypeId, ListImagesRequest::setHypernodeTypeId));
        builder.<String>withRequestField("node_type_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListImagesRequest::getNodeTypeId, ListImagesRequest::setNodeTypeId));
        builder.<ListImagesRequest.StatusEnum>withRequestField("status",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListImagesRequest.StatusEnum.class),
            f -> f.withMarshaller(ListImagesRequest::getStatus, ListImagesRequest::setStatus));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<AttachNodeInterfaceRequest, AttachNodeInterfaceResponse> attachNodeInterface =
        genForAttachNodeInterface();

    private static HttpRequestDef<AttachNodeInterfaceRequest, AttachNodeInterfaceResponse> genForAttachNodeInterface() {
        // basic
        HttpRequestDef.Builder<AttachNodeInterfaceRequest, AttachNodeInterfaceResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, AttachNodeInterfaceRequest.class, AttachNodeInterfaceResponse.class)
                .withName("AttachNodeInterface")
                .withUri("/v2/{project_id}/nodes/{node_id}/interface-attachments")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("node_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(AttachNodeInterfaceRequest::getNodeId, AttachNodeInterfaceRequest::setNodeId));
        builder.<InterfaceAttachRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(InterfaceAttachRequestBody.class),
            f -> f.withMarshaller(AttachNodeInterfaceRequest::getBody, AttachNodeInterfaceRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<AttachNodeVolumeRequest, AttachNodeVolumeResponse> attachNodeVolume =
        genForAttachNodeVolume();

    private static HttpRequestDef<AttachNodeVolumeRequest, AttachNodeVolumeResponse> genForAttachNodeVolume() {
        // basic
        HttpRequestDef.Builder<AttachNodeVolumeRequest, AttachNodeVolumeResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, AttachNodeVolumeRequest.class, AttachNodeVolumeResponse.class)
                .withName("AttachNodeVolume")
                .withUri("/v2/{project_id}/nodes/{node_id}/volume-attachments")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("node_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(AttachNodeVolumeRequest::getNodeId, AttachNodeVolumeRequest::setNodeId));
        builder.<AttachNodeVolumeRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(AttachNodeVolumeRequestBody.class),
            f -> f.withMarshaller(AttachNodeVolumeRequest::getBody, AttachNodeVolumeRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<BatchCreateNodesRequest, BatchCreateNodesResponse> batchCreateNodes =
        genForBatchCreateNodes();

    private static HttpRequestDef<BatchCreateNodesRequest, BatchCreateNodesResponse> genForBatchCreateNodes() {
        // basic
        HttpRequestDef.Builder<BatchCreateNodesRequest, BatchCreateNodesResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, BatchCreateNodesRequest.class, BatchCreateNodesResponse.class)
                .withName("BatchCreateNodes")
                .withUri("/v2/{project_id}/nodes")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("X-Client-Token",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(BatchCreateNodesRequest::getXClientToken, BatchCreateNodesRequest::setXClientToken));
        builder.<CreateNodesRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(CreateNodesRequestBody.class),
            f -> f.withMarshaller(BatchCreateNodesRequest::getBody, BatchCreateNodesRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<BatchDeleteNodesRequest, BatchDeleteNodesResponse> batchDeleteNodes =
        genForBatchDeleteNodes();

    private static HttpRequestDef<BatchDeleteNodesRequest, BatchDeleteNodesResponse> genForBatchDeleteNodes() {
        // basic
        HttpRequestDef.Builder<BatchDeleteNodesRequest, BatchDeleteNodesResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, BatchDeleteNodesRequest.class, BatchDeleteNodesResponse.class)
                .withName("BatchDeleteNodes")
                .withUri("/v2/{project_id}/nodes/batch-delete")
                .withContentType("application/json");

        // requests
        builder.<BatchDeleteNodesRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(BatchDeleteNodesRequestBody.class),
            f -> f.withMarshaller(BatchDeleteNodesRequest::getBody, BatchDeleteNodesRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<BatchRebootNodesRequest, BatchRebootNodesResponse> batchRebootNodes =
        genForBatchRebootNodes();

    private static HttpRequestDef<BatchRebootNodesRequest, BatchRebootNodesResponse> genForBatchRebootNodes() {
        // basic
        HttpRequestDef.Builder<BatchRebootNodesRequest, BatchRebootNodesResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, BatchRebootNodesRequest.class, BatchRebootNodesResponse.class)
                .withName("BatchRebootNodes")
                .withUri("/v2/{project_id}/nodes/batch-reboot")
                .withContentType("application/json");

        // requests
        builder.<BatchOperateNodesRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(BatchOperateNodesRequestBody.class),
            f -> f.withMarshaller(BatchRebootNodesRequest::getBody, BatchRebootNodesRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<BatchReimageNodesRequest, BatchReimageNodesResponse> batchReimageNodes =
        genForBatchReimageNodes();

    private static HttpRequestDef<BatchReimageNodesRequest, BatchReimageNodesResponse> genForBatchReimageNodes() {
        // basic
        HttpRequestDef.Builder<BatchReimageNodesRequest, BatchReimageNodesResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, BatchReimageNodesRequest.class, BatchReimageNodesResponse.class)
                .withName("BatchReimageNodes")
                .withUri("/v2/{project_id}/nodes/batch-reimage")
                .withContentType("application/json");

        // requests
        builder.<BatchReimageRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(BatchReimageRequestBody.class),
            f -> f.withMarshaller(BatchReimageNodesRequest::getBody, BatchReimageNodesRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<BatchReinstallNodesRequest, BatchReinstallNodesResponse> batchReinstallNodes =
        genForBatchReinstallNodes();

    private static HttpRequestDef<BatchReinstallNodesRequest, BatchReinstallNodesResponse> genForBatchReinstallNodes() {
        // basic
        HttpRequestDef.Builder<BatchReinstallNodesRequest, BatchReinstallNodesResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, BatchReinstallNodesRequest.class, BatchReinstallNodesResponse.class)
                .withName("BatchReinstallNodes")
                .withUri("/v2/{project_id}/nodes/batch-reinstall")
                .withContentType("application/json");

        // requests
        builder.<BatchReinstallRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(BatchReinstallRequestBody.class),
            f -> f.withMarshaller(BatchReinstallNodesRequest::getBody, BatchReinstallNodesRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<BatchStartNodesRequest, BatchStartNodesResponse> batchStartNodes =
        genForBatchStartNodes();

    private static HttpRequestDef<BatchStartNodesRequest, BatchStartNodesResponse> genForBatchStartNodes() {
        // basic
        HttpRequestDef.Builder<BatchStartNodesRequest, BatchStartNodesResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, BatchStartNodesRequest.class, BatchStartNodesResponse.class)
                .withName("BatchStartNodes")
                .withUri("/v2/{project_id}/nodes/batch-start")
                .withContentType("application/json");

        // requests
        builder.<BatchOperateNodesRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(BatchOperateNodesRequestBody.class),
            f -> f.withMarshaller(BatchStartNodesRequest::getBody, BatchStartNodesRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<BatchStopNodesRequest, BatchStopNodesResponse> batchStopNodes =
        genForBatchStopNodes();

    private static HttpRequestDef<BatchStopNodesRequest, BatchStopNodesResponse> genForBatchStopNodes() {
        // basic
        HttpRequestDef.Builder<BatchStopNodesRequest, BatchStopNodesResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, BatchStopNodesRequest.class, BatchStopNodesResponse.class)
                .withName("BatchStopNodes")
                .withUri("/v2/{project_id}/nodes/batch-stop")
                .withContentType("application/json");

        // requests
        builder.<BatchOperateNodesRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(BatchOperateNodesRequestBody.class),
            f -> f.withMarshaller(BatchStopNodesRequest::getBody, BatchStopNodesRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<BindNodePublicipRequest, BindNodePublicipResponse> bindNodePublicip =
        genForBindNodePublicip();

    private static HttpRequestDef<BindNodePublicipRequest, BindNodePublicipResponse> genForBindNodePublicip() {
        // basic
        HttpRequestDef.Builder<BindNodePublicipRequest, BindNodePublicipResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, BindNodePublicipRequest.class, BindNodePublicipResponse.class)
                .withName("BindNodePublicip")
                .withUri("/v2/{project_id}/nodes/{node_id}/publicips")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("node_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(BindNodePublicipRequest::getNodeId, BindNodePublicipRequest::setNodeId));
        builder.<BindNodePublicipRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(BindNodePublicipRequestBody.class),
            f -> f.withMarshaller(BindNodePublicipRequest::getBody, BindNodePublicipRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeleteNodeMetadataRequest, DeleteNodeMetadataResponse> deleteNodeMetadata =
        genForDeleteNodeMetadata();

    private static HttpRequestDef<DeleteNodeMetadataRequest, DeleteNodeMetadataResponse> genForDeleteNodeMetadata() {
        // basic
        HttpRequestDef.Builder<DeleteNodeMetadataRequest, DeleteNodeMetadataResponse> builder =
            HttpRequestDef.builder(HttpMethod.DELETE, DeleteNodeMetadataRequest.class, DeleteNodeMetadataResponse.class)
                .withName("DeleteNodeMetadata")
                .withUri("/v2/{project_id}/nodes/{node_id}/metadata/{key}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("node_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteNodeMetadataRequest::getNodeId, DeleteNodeMetadataRequest::setNodeId));
        builder.<String>withRequestField("key",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteNodeMetadataRequest::getKey, DeleteNodeMetadataRequest::setKey));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DetachNodeInterfaceRequest, DetachNodeInterfaceResponse> detachNodeInterface =
        genForDetachNodeInterface();

    private static HttpRequestDef<DetachNodeInterfaceRequest, DetachNodeInterfaceResponse> genForDetachNodeInterface() {
        // basic
        HttpRequestDef.Builder<DetachNodeInterfaceRequest, DetachNodeInterfaceResponse> builder = HttpRequestDef
            .builder(HttpMethod.DELETE, DetachNodeInterfaceRequest.class, DetachNodeInterfaceResponse.class)
            .withName("DetachNodeInterface")
            .withUri("/v2/{project_id}/nodes/{node_id}/interface-attachments/{port_id}")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("node_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DetachNodeInterfaceRequest::getNodeId, DetachNodeInterfaceRequest::setNodeId));
        builder.<String>withRequestField("port_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DetachNodeInterfaceRequest::getPortId, DetachNodeInterfaceRequest::setPortId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DetachNodeVolumeRequest, DetachNodeVolumeResponse> detachNodeVolume =
        genForDetachNodeVolume();

    private static HttpRequestDef<DetachNodeVolumeRequest, DetachNodeVolumeResponse> genForDetachNodeVolume() {
        // basic
        HttpRequestDef.Builder<DetachNodeVolumeRequest, DetachNodeVolumeResponse> builder =
            HttpRequestDef.builder(HttpMethod.DELETE, DetachNodeVolumeRequest.class, DetachNodeVolumeResponse.class)
                .withName("DetachNodeVolume")
                .withUri("/v2/{project_id}/nodes/{node_id}/volume-attachments/{volume_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("node_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DetachNodeVolumeRequest::getNodeId, DetachNodeVolumeRequest::setNodeId));
        builder.<String>withRequestField("volume_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DetachNodeVolumeRequest::getVolumeId, DetachNodeVolumeRequest::setVolumeId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListNodesRequest, ListNodesResponse> listNodes = genForListNodes();

    private static HttpRequestDef<ListNodesRequest, ListNodesResponse> genForListNodes() {
        // basic
        HttpRequestDef.Builder<ListNodesRequest, ListNodesResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListNodesRequest.class, ListNodesResponse.class)
                .withName("ListNodes")
                .withUri("/v2/{project_id}/nodes")
                .withContentType("application/json");

        // requests
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListNodesRequest::getLimit, ListNodesRequest::setLimit));
        builder.<String>withRequestField("marker",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListNodesRequest::getMarker, ListNodesRequest::setMarker));
        builder.<String>withRequestField("cluster_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListNodesRequest::getClusterId, ListNodesRequest::setClusterId));
        builder.<String>withRequestField("hyper_group_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListNodesRequest::getHyperGroupId, ListNodesRequest::setHyperGroupId));
        builder.<String>withRequestField("hypernode_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListNodesRequest::getHypernodeId, ListNodesRequest::setHypernodeId));
        builder.<List<String>>withRequestField("hypernode_ids",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(List.class),
            f -> f.withMarshaller(ListNodesRequest::getHypernodeIds, ListNodesRequest::setHypernodeIds));
        builder.<List<String>>withRequestField("node_ids",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(List.class),
            f -> f.withMarshaller(ListNodesRequest::getNodeIds, ListNodesRequest::setNodeIds));
        builder.<String>withRequestField("node_type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListNodesRequest::getNodeType, ListNodesRequest::setNodeType));
        builder.<String>withRequestField("name",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListNodesRequest::getName, ListNodesRequest::setName));
        builder.<String>withRequestField("availability_zone_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListNodesRequest::getAvailabilityZoneId, ListNodesRequest::setAvailabilityZoneId));
        builder.<ListNodesRequest.StatusEnum>withRequestField("status",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListNodesRequest.StatusEnum.class),
            f -> f.withMarshaller(ListNodesRequest::getStatus, ListNodesRequest::setStatus));
        builder.<List<String>>withRequestField("tags",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(List.class),
            f -> f.withMarshaller(ListNodesRequest::getTags, ListNodesRequest::setTags));
        builder.<ListNodesRequest.ArchEnum>withRequestField("arch",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListNodesRequest.ArchEnum.class),
            f -> f.withMarshaller(ListNodesRequest::getArch, ListNodesRequest::setArch));
        builder.<ListNodesRequest.GenerationEnum>withRequestField("generation",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListNodesRequest.GenerationEnum.class),
            f -> f.withMarshaller(ListNodesRequest::getGeneration, ListNodesRequest::setGeneration));
        builder.<ListNodesRequest.NodeCategoryEnum>withRequestField("node_category",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListNodesRequest.NodeCategoryEnum.class),
            f -> f.withMarshaller(ListNodesRequest::getNodeCategory, ListNodesRequest::setNodeCategory));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowNodeRequest, ShowNodeResponse> showNode = genForShowNode();

    private static HttpRequestDef<ShowNodeRequest, ShowNodeResponse> genForShowNode() {
        // basic
        HttpRequestDef.Builder<ShowNodeRequest, ShowNodeResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowNodeRequest.class, ShowNodeResponse.class)
                .withName("ShowNode")
                .withUri("/v2/{project_id}/nodes/{node_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("node_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowNodeRequest::getNodeId, ShowNodeRequest::setNodeId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UnbindNodePublicipRequest, UnbindNodePublicipResponse> unbindNodePublicip =
        genForUnbindNodePublicip();

    private static HttpRequestDef<UnbindNodePublicipRequest, UnbindNodePublicipResponse> genForUnbindNodePublicip() {
        // basic
        HttpRequestDef.Builder<UnbindNodePublicipRequest, UnbindNodePublicipResponse> builder =
            HttpRequestDef.builder(HttpMethod.DELETE, UnbindNodePublicipRequest.class, UnbindNodePublicipResponse.class)
                .withName("UnbindNodePublicip")
                .withUri("/v2/{project_id}/nodes/{node_id}/publicips/{publicip_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("node_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UnbindNodePublicipRequest::getNodeId, UnbindNodePublicipRequest::setNodeId));
        builder.<String>withRequestField("publicip_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UnbindNodePublicipRequest::getPublicipId, UnbindNodePublicipRequest::setPublicipId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdateNodeMetadataRequest, UpdateNodeMetadataResponse> updateNodeMetadata =
        genForUpdateNodeMetadata();

    private static HttpRequestDef<UpdateNodeMetadataRequest, UpdateNodeMetadataResponse> genForUpdateNodeMetadata() {
        // basic
        HttpRequestDef.Builder<UpdateNodeMetadataRequest, UpdateNodeMetadataResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, UpdateNodeMetadataRequest.class, UpdateNodeMetadataResponse.class)
                .withName("UpdateNodeMetadata")
                .withUri("/v2/{project_id}/nodes/{node_id}/metadata")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("node_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateNodeMetadataRequest::getNodeId, UpdateNodeMetadataRequest::setNodeId));
        builder.<UpdateNodeMetadataRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpdateNodeMetadataRequestBody.class),
            f -> f.withMarshaller(UpdateNodeMetadataRequest::getBody, UpdateNodeMetadataRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListNodeHealthRequest, ListNodeHealthResponse> listNodeHealth =
        genForListNodeHealth();

    private static HttpRequestDef<ListNodeHealthRequest, ListNodeHealthResponse> genForListNodeHealth() {
        // basic
        HttpRequestDef.Builder<ListNodeHealthRequest, ListNodeHealthResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListNodeHealthRequest.class, ListNodeHealthResponse.class)
                .withName("ListNodeHealth")
                .withUri("/v2/{project_id}/node-health/{cluster_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("cluster_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListNodeHealthRequest::getClusterId, ListNodeHealthRequest::setClusterId));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListNodeHealthRequest::getLimit, ListNodeHealthRequest::setLimit));
        builder.<String>withRequestField("marker",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListNodeHealthRequest::getMarker, ListNodeHealthRequest::setMarker));
        builder.<ListNodeHealthRequest.NodeCategoryEnum>withRequestField("node_category",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListNodeHealthRequest.NodeCategoryEnum.class),
            f -> f.withMarshaller(ListNodeHealthRequest::getNodeCategory, ListNodeHealthRequest::setNodeCategory));
        builder.<String>withRequestField("hypernode_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListNodeHealthRequest::getHypernodeId, ListNodeHealthRequest::setHypernodeId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowNodeHealthSummaryRequest, ShowNodeHealthSummaryResponse> showNodeHealthSummary =
        genForShowNodeHealthSummary();

    private static HttpRequestDef<ShowNodeHealthSummaryRequest, ShowNodeHealthSummaryResponse> genForShowNodeHealthSummary() {
        // basic
        HttpRequestDef.Builder<ShowNodeHealthSummaryRequest, ShowNodeHealthSummaryResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ShowNodeHealthSummaryRequest.class, ShowNodeHealthSummaryResponse.class)
            .withName("ShowNodeHealthSummary")
            .withUri("/v2/{project_id}/node-health/{cluster_id}/summary")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("cluster_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowNodeHealthSummaryRequest::getClusterId,
                ShowNodeHealthSummaryRequest::setClusterId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CountNodesByTagRequest, CountNodesByTagResponse> countNodesByTag =
        genForCountNodesByTag();

    private static HttpRequestDef<CountNodesByTagRequest, CountNodesByTagResponse> genForCountNodesByTag() {
        // basic
        HttpRequestDef.Builder<CountNodesByTagRequest, CountNodesByTagResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, CountNodesByTagRequest.class, CountNodesByTagResponse.class)
                .withName("CountNodesByTag")
                .withUri("/v2/{project_id}/nodes/resource-instances/count")
                .withContentType("application/json");

        // requests
        builder.<ResourceInstanceListQueryRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ResourceInstanceListQueryRequestBody.class),
            f -> f.withMarshaller(CountNodesByTagRequest::getBody, CountNodesByTagRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreateNodeTagsRequest, CreateNodeTagsResponse> createNodeTags =
        genForCreateNodeTags();

    private static HttpRequestDef<CreateNodeTagsRequest, CreateNodeTagsResponse> genForCreateNodeTags() {
        // basic
        HttpRequestDef.Builder<CreateNodeTagsRequest, CreateNodeTagsResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, CreateNodeTagsRequest.class, CreateNodeTagsResponse.class)
                .withName("CreateNodeTags")
                .withUri("/v2/{project_id}/nodes/{node_id}/tags/create")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("node_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreateNodeTagsRequest::getNodeId, CreateNodeTagsRequest::setNodeId));
        builder.<ResourceTagBatchActionRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ResourceTagBatchActionRequestBody.class),
            f -> f.withMarshaller(CreateNodeTagsRequest::getBody, CreateNodeTagsRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeleteNodeTagsRequest, DeleteNodeTagsResponse> deleteNodeTags =
        genForDeleteNodeTags();

    private static HttpRequestDef<DeleteNodeTagsRequest, DeleteNodeTagsResponse> genForDeleteNodeTags() {
        // basic
        HttpRequestDef.Builder<DeleteNodeTagsRequest, DeleteNodeTagsResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, DeleteNodeTagsRequest.class, DeleteNodeTagsResponse.class)
                .withName("DeleteNodeTags")
                .withUri("/v2/{project_id}/nodes/{node_id}/tags/delete")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("node_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteNodeTagsRequest::getNodeId, DeleteNodeTagsRequest::setNodeId));
        builder.<ResourceTagBatchActionRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ResourceTagBatchActionRequestBody.class),
            f -> f.withMarshaller(DeleteNodeTagsRequest::getBody, DeleteNodeTagsRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListNodeTagsRequest, ListNodeTagsResponse> listNodeTags = genForListNodeTags();

    private static HttpRequestDef<ListNodeTagsRequest, ListNodeTagsResponse> genForListNodeTags() {
        // basic
        HttpRequestDef.Builder<ListNodeTagsRequest, ListNodeTagsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListNodeTagsRequest.class, ListNodeTagsResponse.class)
                .withName("ListNodeTags")
                .withUri("/v2/{project_id}/nodes/{node_id}/tags")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("node_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListNodeTagsRequest::getNodeId, ListNodeTagsRequest::setNodeId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListNodesByTagRequest, ListNodesByTagResponse> listNodesByTag =
        genForListNodesByTag();

    private static HttpRequestDef<ListNodesByTagRequest, ListNodesByTagResponse> genForListNodesByTag() {
        // basic
        HttpRequestDef.Builder<ListNodesByTagRequest, ListNodesByTagResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, ListNodesByTagRequest.class, ListNodesByTagResponse.class)
                .withName("ListNodesByTag")
                .withUri("/v2/{project_id}/nodes/resource-instances/filter")
                .withContentType("application/json");

        // requests
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListNodesByTagRequest::getLimit, ListNodesByTagRequest::setLimit));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListNodesByTagRequest::getOffset, ListNodesByTagRequest::setOffset));
        builder.<ResourceInstanceListQueryRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ResourceInstanceListQueryRequestBody.class),
            f -> f.withMarshaller(ListNodesByTagRequest::getBody, ListNodesByTagRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListProjectNodeTagsRequest, ListProjectNodeTagsResponse> listProjectNodeTags =
        genForListProjectNodeTags();

    private static HttpRequestDef<ListProjectNodeTagsRequest, ListProjectNodeTagsResponse> genForListProjectNodeTags() {
        // basic
        HttpRequestDef.Builder<ListProjectNodeTagsRequest, ListProjectNodeTagsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListProjectNodeTagsRequest.class, ListProjectNodeTagsResponse.class)
                .withName("ListProjectNodeTags")
                .withUri("/v2/{project_id}/nodes/tags")
                .withContentType("application/json");

        // requests
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListProjectNodeTagsRequest::getLimit, ListProjectNodeTagsRequest::setLimit));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListProjectNodeTagsRequest::getOffset, ListProjectNodeTagsRequest::setOffset));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListNodeTypesRequest, ListNodeTypesResponse> listNodeTypes =
        genForListNodeTypes();

    private static HttpRequestDef<ListNodeTypesRequest, ListNodeTypesResponse> genForListNodeTypes() {
        // basic
        HttpRequestDef.Builder<ListNodeTypesRequest, ListNodeTypesResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListNodeTypesRequest.class, ListNodeTypesResponse.class)
                .withName("ListNodeTypes")
                .withUri("/v2/{project_id}/node-types")
                .withContentType("application/json");

        // requests
        builder.<ListNodeTypesRequest.StatusEnum>withRequestField("status",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListNodeTypesRequest.StatusEnum.class),
            f -> f.withMarshaller(ListNodeTypesRequest::getStatus, ListNodeTypesRequest::setStatus));
        builder.<ListNodeTypesRequest.ArchEnum>withRequestField("arch",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListNodeTypesRequest.ArchEnum.class),
            f -> f.withMarshaller(ListNodeTypesRequest::getArch, ListNodeTypesRequest::setArch));
        builder.<ListNodeTypesRequest.GenerationEnum>withRequestField("generation",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListNodeTypesRequest.GenerationEnum.class),
            f -> f.withMarshaller(ListNodeTypesRequest::getGeneration, ListNodeTypesRequest::setGeneration));
        builder.<String>withRequestField("marker",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListNodeTypesRequest::getMarker, ListNodeTypesRequest::setMarker));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListNodeTypesRequest::getLimit, ListNodeTypesRequest::setLimit));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowNodeTypeRequest, ShowNodeTypeResponse> showNodeType = genForShowNodeType();

    private static HttpRequestDef<ShowNodeTypeRequest, ShowNodeTypeResponse> genForShowNodeType() {
        // basic
        HttpRequestDef.Builder<ShowNodeTypeRequest, ShowNodeTypeResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowNodeTypeRequest.class, ShowNodeTypeResponse.class)
                .withName("ShowNodeType")
                .withUri("/v2/{project_id}/node-types/{node_type_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("node_type_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowNodeTypeRequest::getNodeTypeId, ShowNodeTypeRequest::setNodeTypeId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListOperationsRequest, ListOperationsResponse> listOperations =
        genForListOperations();

    private static HttpRequestDef<ListOperationsRequest, ListOperationsResponse> genForListOperations() {
        // basic
        HttpRequestDef.Builder<ListOperationsRequest, ListOperationsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListOperationsRequest.class, ListOperationsResponse.class)
                .withName("ListOperations")
                .withUri("/v2/{project_id}/operations")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("batch_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListOperationsRequest::getBatchId, ListOperationsRequest::setBatchId));
        builder.<List<String>>withRequestField("operation_ids",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(List.class),
            f -> f.withMarshaller(ListOperationsRequest::getOperationIds, ListOperationsRequest::setOperationIds));
        builder.<List<ListOperationsRequest.TypesEnum>>withRequestField("types",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(List.class),
            f -> f.withMarshaller(ListOperationsRequest::getTypes, ListOperationsRequest::setTypes));
        builder.<List<ListOperationsRequest.StatusEnum>>withRequestField("status",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(List.class),
            f -> f.withMarshaller(ListOperationsRequest::getStatus, ListOperationsRequest::setStatus));
        builder.<String>withRequestField("cluster_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListOperationsRequest::getClusterId, ListOperationsRequest::setClusterId));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListOperationsRequest::getLimit, ListOperationsRequest::setLimit));
        builder.<String>withRequestField("marker",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListOperationsRequest::getMarker, ListOperationsRequest::setMarker));
        builder.<List<String>>withRequestField("node_ids",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(List.class),
            f -> f.withMarshaller(ListOperationsRequest::getNodeIds, ListOperationsRequest::setNodeIds));
        builder.<List<String>>withRequestField("hypernode_ids",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(List.class),
            f -> f.withMarshaller(ListOperationsRequest::getHypernodeIds, ListOperationsRequest::setHypernodeIds));
        builder.<ListOperationsRequest.ResourceScopeEnum>withRequestField("resource_scope",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListOperationsRequest.ResourceScopeEnum.class),
            f -> f.withMarshaller(ListOperationsRequest::getResourceScope, ListOperationsRequest::setResourceScope));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowOperationRequest, ShowOperationResponse> showOperation =
        genForShowOperation();

    private static HttpRequestDef<ShowOperationRequest, ShowOperationResponse> genForShowOperation() {
        // basic
        HttpRequestDef.Builder<ShowOperationRequest, ShowOperationResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowOperationRequest.class, ShowOperationResponse.class)
                .withName("ShowOperation")
                .withUri("/v2/{project_id}/operations/{operation_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("operation_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowOperationRequest::getOperationId, ShowOperationRequest::setOperationId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<AcceptScheduledEventRequest, AcceptScheduledEventResponse> acceptScheduledEvent =
        genForAcceptScheduledEvent();

    private static HttpRequestDef<AcceptScheduledEventRequest, AcceptScheduledEventResponse> genForAcceptScheduledEvent() {
        // basic
        HttpRequestDef.Builder<AcceptScheduledEventRequest, AcceptScheduledEventResponse> builder = HttpRequestDef
            .builder(HttpMethod.POST, AcceptScheduledEventRequest.class, AcceptScheduledEventResponse.class)
            .withName("AcceptScheduledEvent")
            .withUri("/v2/{project_id}/scheduled-events/{scheduled_event_id}/accept")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("scheduled_event_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(AcceptScheduledEventRequest::getScheduledEventId,
                AcceptScheduledEventRequest::setScheduledEventId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListScheduledEventsRequest, ListScheduledEventsResponse> listScheduledEvents =
        genForListScheduledEvents();

    private static HttpRequestDef<ListScheduledEventsRequest, ListScheduledEventsResponse> genForListScheduledEvents() {
        // basic
        HttpRequestDef.Builder<ListScheduledEventsRequest, ListScheduledEventsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListScheduledEventsRequest.class, ListScheduledEventsResponse.class)
                .withName("ListScheduledEvents")
                .withUri("/v2/{project_id}/scheduled-events")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListScheduledEventsRequest::getId, ListScheduledEventsRequest::setId));
        builder.<List<ListScheduledEventsRequest.TypeEnum>>withRequestField("type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(List.class),
            f -> f.withMarshaller(ListScheduledEventsRequest::getType, ListScheduledEventsRequest::setType));
        builder.<List<ListScheduledEventsRequest.StatusEnum>>withRequestField("status",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(List.class),
            f -> f.withMarshaller(ListScheduledEventsRequest::getStatus, ListScheduledEventsRequest::setStatus));
        builder.<String>withRequestField("cluster_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListScheduledEventsRequest::getClusterId, ListScheduledEventsRequest::setClusterId));
        builder.<List<String>>withRequestField("hypernode_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(List.class),
            f -> f.withMarshaller(ListScheduledEventsRequest::getHypernodeId,
                ListScheduledEventsRequest::setHypernodeId));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListScheduledEventsRequest::getLimit, ListScheduledEventsRequest::setLimit));
        builder.<String>withRequestField("marker",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListScheduledEventsRequest::getMarker, ListScheduledEventsRequest::setMarker));
        builder.<List<String>>withRequestField("node_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(List.class),
            f -> f.withMarshaller(ListScheduledEventsRequest::getNodeId, ListScheduledEventsRequest::setNodeId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListSoftwareRequest, ListSoftwareResponse> listSoftware = genForListSoftware();

    private static HttpRequestDef<ListSoftwareRequest, ListSoftwareResponse> genForListSoftware() {
        // basic
        HttpRequestDef.Builder<ListSoftwareRequest, ListSoftwareResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListSoftwareRequest.class, ListSoftwareResponse.class)
                .withName("ListSoftware")
                .withUri("/v2/{project_id}/software")
                .withContentType("application/json");

        // requests
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListSoftwareRequest::getLimit, ListSoftwareRequest::setLimit));
        builder.<String>withRequestField("marker",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSoftwareRequest::getMarker, ListSoftwareRequest::setMarker));
        builder.<ListSoftwareRequest.SoftwareTypeEnum>withRequestField("software_type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListSoftwareRequest.SoftwareTypeEnum.class),
            f -> f.withMarshaller(ListSoftwareRequest::getSoftwareType, ListSoftwareRequest::setSoftwareType));
        builder.<String>withRequestField("family",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSoftwareRequest::getFamily, ListSoftwareRequest::setFamily));
        builder.<ListSoftwareRequest.StatusEnum>withRequestField("status",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListSoftwareRequest.StatusEnum.class),
            f -> f.withMarshaller(ListSoftwareRequest::getStatus, ListSoftwareRequest::setStatus));
        builder.<String>withRequestField("version",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListSoftwareRequest::getVersion, ListSoftwareRequest::setVersion));

        // response

        return builder.build();
    }

}
