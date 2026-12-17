package com.huaweicloud.sdk.cloudtable.v3;

import com.huaweicloud.sdk.cloudtable.v3.model.AddClusterDiskRequest;
import com.huaweicloud.sdk.cloudtable.v3.model.AddClusterDiskRequestBody;
import com.huaweicloud.sdk.cloudtable.v3.model.AddClusterDiskResponse;
import com.huaweicloud.sdk.cloudtable.v3.model.CancelBackupRestoreTaskRequest;
import com.huaweicloud.sdk.cloudtable.v3.model.CancelBackupRestoreTaskResponse;
import com.huaweicloud.sdk.cloudtable.v3.model.CreateBackupJobRequest;
import com.huaweicloud.sdk.cloudtable.v3.model.CreateBackupJobRequestBody;
import com.huaweicloud.sdk.cloudtable.v3.model.CreateBackupJobResponse;
import com.huaweicloud.sdk.cloudtable.v3.model.CreateClusterRequest;
import com.huaweicloud.sdk.cloudtable.v3.model.CreateClusterRequestBody;
import com.huaweicloud.sdk.cloudtable.v3.model.CreateClusterResponse;
import com.huaweicloud.sdk.cloudtable.v3.model.DeleteBackupJobRequest;
import com.huaweicloud.sdk.cloudtable.v3.model.DeleteBackupJobResponse;
import com.huaweicloud.sdk.cloudtable.v3.model.DeleteBackupRequest;
import com.huaweicloud.sdk.cloudtable.v3.model.DeleteBackupResponse;
import com.huaweicloud.sdk.cloudtable.v3.model.DeleteClusterRequest;
import com.huaweicloud.sdk.cloudtable.v3.model.DeleteClusterResponse;
import com.huaweicloud.sdk.cloudtable.v3.model.ExpandClusterDiskRequest;
import com.huaweicloud.sdk.cloudtable.v3.model.ExpandClusterDiskRequestBody;
import com.huaweicloud.sdk.cloudtable.v3.model.ExpandClusterDiskResponse;
import com.huaweicloud.sdk.cloudtable.v3.model.ExpandClusterNodesRequest;
import com.huaweicloud.sdk.cloudtable.v3.model.ExpandClusterNodesRequestBody;
import com.huaweicloud.sdk.cloudtable.v3.model.ExpandClusterNodesResponse;
import com.huaweicloud.sdk.cloudtable.v3.model.ListBackupJobsRequest;
import com.huaweicloud.sdk.cloudtable.v3.model.ListBackupJobsResponse;
import com.huaweicloud.sdk.cloudtable.v3.model.ListBackupRestoreTasksRequest;
import com.huaweicloud.sdk.cloudtable.v3.model.ListBackupRestoreTasksResponse;
import com.huaweicloud.sdk.cloudtable.v3.model.ListBackupsRequest;
import com.huaweicloud.sdk.cloudtable.v3.model.ListBackupsResponse;
import com.huaweicloud.sdk.cloudtable.v3.model.ListClickHouseShardsRequest;
import com.huaweicloud.sdk.cloudtable.v3.model.ListClickHouseShardsResponse;
import com.huaweicloud.sdk.cloudtable.v3.model.ListClusterInstancesRequest;
import com.huaweicloud.sdk.cloudtable.v3.model.ListClusterInstancesResponse;
import com.huaweicloud.sdk.cloudtable.v3.model.ListClustersRequest;
import com.huaweicloud.sdk.cloudtable.v3.model.ListClustersResponse;
import com.huaweicloud.sdk.cloudtable.v3.model.ListFlavorsRequest;
import com.huaweicloud.sdk.cloudtable.v3.model.ListFlavorsResponse;
import com.huaweicloud.sdk.cloudtable.v3.model.RestartClusterRequest;
import com.huaweicloud.sdk.cloudtable.v3.model.RestartClusterRequestBody;
import com.huaweicloud.sdk.cloudtable.v3.model.RestartClusterResponse;
import com.huaweicloud.sdk.cloudtable.v3.model.RestartInstanceRequest;
import com.huaweicloud.sdk.cloudtable.v3.model.RestartInstanceRequestBody;
import com.huaweicloud.sdk.cloudtable.v3.model.RestartInstanceResponse;
import com.huaweicloud.sdk.cloudtable.v3.model.RestoreBackupRequest;
import com.huaweicloud.sdk.cloudtable.v3.model.RestoreBackupRequestBody;
import com.huaweicloud.sdk.cloudtable.v3.model.RestoreBackupResponse;
import com.huaweicloud.sdk.cloudtable.v3.model.ShowBackupJobRequest;
import com.huaweicloud.sdk.cloudtable.v3.model.ShowBackupJobResponse;
import com.huaweicloud.sdk.cloudtable.v3.model.ShowBackupRequest;
import com.huaweicloud.sdk.cloudtable.v3.model.ShowBackupResponse;
import com.huaweicloud.sdk.cloudtable.v3.model.ShowBackupRestoreTaskRequest;
import com.huaweicloud.sdk.cloudtable.v3.model.ShowBackupRestoreTaskResponse;
import com.huaweicloud.sdk.cloudtable.v3.model.ShowClusterDetailRequest;
import com.huaweicloud.sdk.cloudtable.v3.model.ShowClusterDetailResponse;
import com.huaweicloud.sdk.cloudtable.v3.model.ShowClusterJobRequest;
import com.huaweicloud.sdk.cloudtable.v3.model.ShowClusterJobResponse;
import com.huaweicloud.sdk.cloudtable.v3.model.ShrinkClusterNodesRequest;
import com.huaweicloud.sdk.cloudtable.v3.model.ShrinkClusterNodesRequestBody;
import com.huaweicloud.sdk.cloudtable.v3.model.ShrinkClusterNodesResponse;
import com.huaweicloud.sdk.cloudtable.v3.model.UpdateBackupJobRequest;
import com.huaweicloud.sdk.cloudtable.v3.model.UpdateBackupJobRequestBody;
import com.huaweicloud.sdk.cloudtable.v3.model.UpdateBackupJobResponse;
import com.huaweicloud.sdk.cloudtable.v3.model.UpdateClusterFlavorRequest;
import com.huaweicloud.sdk.cloudtable.v3.model.UpdateClusterFlavorRequestBody;
import com.huaweicloud.sdk.cloudtable.v3.model.UpdateClusterFlavorResponse;
import com.huaweicloud.sdk.cloudtable.v3.model.UpdateClusterInfoRequest;
import com.huaweicloud.sdk.cloudtable.v3.model.UpdateClusterInfoRequestBody;
import com.huaweicloud.sdk.cloudtable.v3.model.UpdateClusterInfoResponse;
import com.huaweicloud.sdk.core.TypeCasts;
import com.huaweicloud.sdk.core.http.FieldExistence;
import com.huaweicloud.sdk.core.http.HttpMethod;
import com.huaweicloud.sdk.core.http.HttpRequestDef;
import com.huaweicloud.sdk.core.http.LocationType;

@SuppressWarnings("unchecked")
public class CloudTableMeta {

    public static final HttpRequestDef<AddClusterDiskRequest, AddClusterDiskResponse> addClusterDisk =
        genForAddClusterDisk();

    private static HttpRequestDef<AddClusterDiskRequest, AddClusterDiskResponse> genForAddClusterDisk() {
        // basic
        HttpRequestDef.Builder<AddClusterDiskRequest, AddClusterDiskResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, AddClusterDiskRequest.class, AddClusterDiskResponse.class)
                .withName("AddClusterDisk")
                .withUri("/v3/{project_id}/clusters/{cluster_id}/disks")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("cluster_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(AddClusterDiskRequest::getClusterId, AddClusterDiskRequest::setClusterId));
        builder.<AddClusterDiskRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(AddClusterDiskRequest.XLanguageEnum.class),
            f -> f.withMarshaller(AddClusterDiskRequest::getXLanguage, AddClusterDiskRequest::setXLanguage));
        builder.<AddClusterDiskRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(AddClusterDiskRequestBody.class),
            f -> f.withMarshaller(AddClusterDiskRequest::getBody, AddClusterDiskRequest::setBody));

        // response

        builder.<String>withResponseField("X-Request-Id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(AddClusterDiskResponse::getXRequestId, AddClusterDiskResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<CancelBackupRestoreTaskRequest, CancelBackupRestoreTaskResponse> cancelBackupRestoreTask =
        genForCancelBackupRestoreTask();

    private static HttpRequestDef<CancelBackupRestoreTaskRequest, CancelBackupRestoreTaskResponse> genForCancelBackupRestoreTask() {
        // basic
        HttpRequestDef.Builder<CancelBackupRestoreTaskRequest, CancelBackupRestoreTaskResponse> builder = HttpRequestDef
            .builder(HttpMethod.POST, CancelBackupRestoreTaskRequest.class, CancelBackupRestoreTaskResponse.class)
            .withName("CancelBackupRestoreTask")
            .withUri("/v3/{project_id}/clusters/{cluster_id}/backup-restore-tasks/{task_id}/cancel")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("cluster_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CancelBackupRestoreTaskRequest::getClusterId,
                CancelBackupRestoreTaskRequest::setClusterId));
        builder.<String>withRequestField("task_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CancelBackupRestoreTaskRequest::getTaskId,
                CancelBackupRestoreTaskRequest::setTaskId));
        builder.<CancelBackupRestoreTaskRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(CancelBackupRestoreTaskRequest.XLanguageEnum.class),
            f -> f.withMarshaller(CancelBackupRestoreTaskRequest::getXLanguage,
                CancelBackupRestoreTaskRequest::setXLanguage));

        // response

        builder.<String>withResponseField("X-Request-Id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(CancelBackupRestoreTaskResponse::getXRequestId,
                CancelBackupRestoreTaskResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<CreateBackupJobRequest, CreateBackupJobResponse> createBackupJob =
        genForCreateBackupJob();

    private static HttpRequestDef<CreateBackupJobRequest, CreateBackupJobResponse> genForCreateBackupJob() {
        // basic
        HttpRequestDef.Builder<CreateBackupJobRequest, CreateBackupJobResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, CreateBackupJobRequest.class, CreateBackupJobResponse.class)
                .withName("CreateBackupJob")
                .withUri("/v3/{project_id}/clusters/{cluster_id}/backup-jobs")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("cluster_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(CreateBackupJobRequest::getClusterId, CreateBackupJobRequest::setClusterId));
        builder.<CreateBackupJobRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(CreateBackupJobRequest.XLanguageEnum.class),
            f -> f.withMarshaller(CreateBackupJobRequest::getXLanguage, CreateBackupJobRequest::setXLanguage));
        builder.<CreateBackupJobRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(CreateBackupJobRequestBody.class),
            f -> f.withMarshaller(CreateBackupJobRequest::getBody, CreateBackupJobRequest::setBody));

        // response

        builder.<String>withResponseField("X-Request-Id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(CreateBackupJobResponse::getXRequestId, CreateBackupJobResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<CreateClusterRequest, CreateClusterResponse> createCluster =
        genForCreateCluster();

    private static HttpRequestDef<CreateClusterRequest, CreateClusterResponse> genForCreateCluster() {
        // basic
        HttpRequestDef.Builder<CreateClusterRequest, CreateClusterResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, CreateClusterRequest.class, CreateClusterResponse.class)
                .withName("CreateCluster")
                .withUri("/v3/{project_id}/clusters")
                .withContentType("application/json");

        // requests
        builder.<CreateClusterRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(CreateClusterRequest.XLanguageEnum.class),
            f -> f.withMarshaller(CreateClusterRequest::getXLanguage, CreateClusterRequest::setXLanguage));
        builder.<CreateClusterRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(CreateClusterRequestBody.class),
            f -> f.withMarshaller(CreateClusterRequest::getBody, CreateClusterRequest::setBody));

        // response

        builder.<String>withResponseField("X-Request-Id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(CreateClusterResponse::getXRequestId, CreateClusterResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<DeleteBackupRequest, DeleteBackupResponse> deleteBackup = genForDeleteBackup();

    private static HttpRequestDef<DeleteBackupRequest, DeleteBackupResponse> genForDeleteBackup() {
        // basic
        HttpRequestDef.Builder<DeleteBackupRequest, DeleteBackupResponse> builder =
            HttpRequestDef.builder(HttpMethod.DELETE, DeleteBackupRequest.class, DeleteBackupResponse.class)
                .withName("DeleteBackup")
                .withUri("/v3/{project_id}/clusters/{cluster_id}/backups/{backup_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("cluster_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteBackupRequest::getClusterId, DeleteBackupRequest::setClusterId));
        builder.<String>withRequestField("backup_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteBackupRequest::getBackupId, DeleteBackupRequest::setBackupId));
        builder.<DeleteBackupRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(DeleteBackupRequest.XLanguageEnum.class),
            f -> f.withMarshaller(DeleteBackupRequest::getXLanguage, DeleteBackupRequest::setXLanguage));

        // response

        builder.<String>withResponseField("X-Request-Id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(DeleteBackupResponse::getXRequestId, DeleteBackupResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<DeleteBackupJobRequest, DeleteBackupJobResponse> deleteBackupJob =
        genForDeleteBackupJob();

    private static HttpRequestDef<DeleteBackupJobRequest, DeleteBackupJobResponse> genForDeleteBackupJob() {
        // basic
        HttpRequestDef.Builder<DeleteBackupJobRequest, DeleteBackupJobResponse> builder =
            HttpRequestDef.builder(HttpMethod.DELETE, DeleteBackupJobRequest.class, DeleteBackupJobResponse.class)
                .withName("DeleteBackupJob")
                .withUri("/v3/{project_id}/clusters/{cluster_id}/backup-jobs/{job_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("cluster_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteBackupJobRequest::getClusterId, DeleteBackupJobRequest::setClusterId));
        builder.<String>withRequestField("job_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteBackupJobRequest::getJobId, DeleteBackupJobRequest::setJobId));
        builder.<Boolean>withRequestField("is_delete_backups",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Boolean.class),
            f -> f.withMarshaller(DeleteBackupJobRequest::getIsDeleteBackups,
                DeleteBackupJobRequest::setIsDeleteBackups));
        builder.<DeleteBackupJobRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(DeleteBackupJobRequest.XLanguageEnum.class),
            f -> f.withMarshaller(DeleteBackupJobRequest::getXLanguage, DeleteBackupJobRequest::setXLanguage));

        // response

        builder.<String>withResponseField("X-Request-Id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(DeleteBackupJobResponse::getXRequestId, DeleteBackupJobResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<DeleteClusterRequest, DeleteClusterResponse> deleteCluster =
        genForDeleteCluster();

    private static HttpRequestDef<DeleteClusterRequest, DeleteClusterResponse> genForDeleteCluster() {
        // basic
        HttpRequestDef.Builder<DeleteClusterRequest, DeleteClusterResponse> builder =
            HttpRequestDef.builder(HttpMethod.DELETE, DeleteClusterRequest.class, DeleteClusterResponse.class)
                .withName("DeleteCluster")
                .withUri("/v3/{project_id}/clusters/{cluster_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("cluster_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteClusterRequest::getClusterId, DeleteClusterRequest::setClusterId));
        builder.<DeleteClusterRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(DeleteClusterRequest.XLanguageEnum.class),
            f -> f.withMarshaller(DeleteClusterRequest::getXLanguage, DeleteClusterRequest::setXLanguage));

        // response

        builder.<String>withResponseField("X-Request-Id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(DeleteClusterResponse::getXRequestId, DeleteClusterResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<ExpandClusterDiskRequest, ExpandClusterDiskResponse> expandClusterDisk =
        genForExpandClusterDisk();

    private static HttpRequestDef<ExpandClusterDiskRequest, ExpandClusterDiskResponse> genForExpandClusterDisk() {
        // basic
        HttpRequestDef.Builder<ExpandClusterDiskRequest, ExpandClusterDiskResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, ExpandClusterDiskRequest.class, ExpandClusterDiskResponse.class)
                .withName("ExpandClusterDisk")
                .withUri("/v3/{project_id}/clusters/{cluster_id}/disks/expand")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("cluster_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ExpandClusterDiskRequest::getClusterId, ExpandClusterDiskRequest::setClusterId));
        builder.<ExpandClusterDiskRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ExpandClusterDiskRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ExpandClusterDiskRequest::getXLanguage, ExpandClusterDiskRequest::setXLanguage));
        builder.<ExpandClusterDiskRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ExpandClusterDiskRequestBody.class),
            f -> f.withMarshaller(ExpandClusterDiskRequest::getBody, ExpandClusterDiskRequest::setBody));

        // response

        builder.<String>withResponseField("X-Request-Id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(ExpandClusterDiskResponse::getXRequestId, ExpandClusterDiskResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<ExpandClusterNodesRequest, ExpandClusterNodesResponse> expandClusterNodes =
        genForExpandClusterNodes();

    private static HttpRequestDef<ExpandClusterNodesRequest, ExpandClusterNodesResponse> genForExpandClusterNodes() {
        // basic
        HttpRequestDef.Builder<ExpandClusterNodesRequest, ExpandClusterNodesResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, ExpandClusterNodesRequest.class, ExpandClusterNodesResponse.class)
                .withName("ExpandClusterNodes")
                .withUri("/v3/{project_id}/clusters/{cluster_id}/nodes")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("cluster_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ExpandClusterNodesRequest::getClusterId, ExpandClusterNodesRequest::setClusterId));
        builder.<ExpandClusterNodesRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ExpandClusterNodesRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ExpandClusterNodesRequest::getXLanguage, ExpandClusterNodesRequest::setXLanguage));
        builder.<ExpandClusterNodesRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ExpandClusterNodesRequestBody.class),
            f -> f.withMarshaller(ExpandClusterNodesRequest::getBody, ExpandClusterNodesRequest::setBody));

        // response

        builder.<String>withResponseField("X-Request-Id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(ExpandClusterNodesResponse::getXRequestId,
                ExpandClusterNodesResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<ListBackupJobsRequest, ListBackupJobsResponse> listBackupJobs =
        genForListBackupJobs();

    private static HttpRequestDef<ListBackupJobsRequest, ListBackupJobsResponse> genForListBackupJobs() {
        // basic
        HttpRequestDef.Builder<ListBackupJobsRequest, ListBackupJobsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListBackupJobsRequest.class, ListBackupJobsResponse.class)
                .withName("ListBackupJobs")
                .withUri("/v3/{project_id}/clusters/{cluster_id}/backup-jobs")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("cluster_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListBackupJobsRequest::getClusterId, ListBackupJobsRequest::setClusterId));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListBackupJobsRequest::getLimit, ListBackupJobsRequest::setLimit));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListBackupJobsRequest::getOffset, ListBackupJobsRequest::setOffset));
        builder.<String>withRequestField("job_type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListBackupJobsRequest::getJobType, ListBackupJobsRequest::setJobType));
        builder.<String>withRequestField("keyword",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListBackupJobsRequest::getKeyword, ListBackupJobsRequest::setKeyword));
        builder.<ListBackupJobsRequest.SortKeyEnum>withRequestField("sort_key",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListBackupJobsRequest.SortKeyEnum.class),
            f -> f.withMarshaller(ListBackupJobsRequest::getSortKey, ListBackupJobsRequest::setSortKey));
        builder.<ListBackupJobsRequest.SortDirEnum>withRequestField("sort_dir",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListBackupJobsRequest.SortDirEnum.class),
            f -> f.withMarshaller(ListBackupJobsRequest::getSortDir, ListBackupJobsRequest::setSortDir));
        builder.<ListBackupJobsRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListBackupJobsRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ListBackupJobsRequest::getXLanguage, ListBackupJobsRequest::setXLanguage));

        // response

        builder.<String>withResponseField("X-Request-Id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(ListBackupJobsResponse::getXRequestId, ListBackupJobsResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<ListBackupRestoreTasksRequest, ListBackupRestoreTasksResponse> listBackupRestoreTasks =
        genForListBackupRestoreTasks();

    private static HttpRequestDef<ListBackupRestoreTasksRequest, ListBackupRestoreTasksResponse> genForListBackupRestoreTasks() {
        // basic
        HttpRequestDef.Builder<ListBackupRestoreTasksRequest, ListBackupRestoreTasksResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListBackupRestoreTasksRequest.class, ListBackupRestoreTasksResponse.class)
            .withName("ListBackupRestoreTasks")
            .withUri("/v3/{project_id}/clusters/{cluster_id}/backup-restore-tasks")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("cluster_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListBackupRestoreTasksRequest::getClusterId,
                ListBackupRestoreTasksRequest::setClusterId));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListBackupRestoreTasksRequest::getLimit, ListBackupRestoreTasksRequest::setLimit));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListBackupRestoreTasksRequest::getOffset, ListBackupRestoreTasksRequest::setOffset));
        builder.<String>withRequestField("task_type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListBackupRestoreTasksRequest::getTaskType,
                ListBackupRestoreTasksRequest::setTaskType));
        builder.<String>withRequestField("task_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListBackupRestoreTasksRequest::getTaskId, ListBackupRestoreTasksRequest::setTaskId));
        builder.<ListBackupRestoreTasksRequest.SortKeyEnum>withRequestField("sort_key",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListBackupRestoreTasksRequest.SortKeyEnum.class),
            f -> f.withMarshaller(ListBackupRestoreTasksRequest::getSortKey,
                ListBackupRestoreTasksRequest::setSortKey));
        builder.<ListBackupRestoreTasksRequest.SortDirEnum>withRequestField("sort_dir",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListBackupRestoreTasksRequest.SortDirEnum.class),
            f -> f.withMarshaller(ListBackupRestoreTasksRequest::getSortDir,
                ListBackupRestoreTasksRequest::setSortDir));
        builder.<ListBackupRestoreTasksRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListBackupRestoreTasksRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ListBackupRestoreTasksRequest::getXLanguage,
                ListBackupRestoreTasksRequest::setXLanguage));

        // response

        builder.<String>withResponseField("X-Request-Id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(ListBackupRestoreTasksResponse::getXRequestId,
                ListBackupRestoreTasksResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<ListBackupsRequest, ListBackupsResponse> listBackups = genForListBackups();

    private static HttpRequestDef<ListBackupsRequest, ListBackupsResponse> genForListBackups() {
        // basic
        HttpRequestDef.Builder<ListBackupsRequest, ListBackupsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListBackupsRequest.class, ListBackupsResponse.class)
                .withName("ListBackups")
                .withUri("/v3/{project_id}/clusters/{cluster_id}/backups")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("cluster_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListBackupsRequest::getClusterId, ListBackupsRequest::setClusterId));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListBackupsRequest::getLimit, ListBackupsRequest::setLimit));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListBackupsRequest::getOffset, ListBackupsRequest::setOffset));
        builder.<String>withRequestField("backup_source",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListBackupsRequest::getBackupSource, ListBackupsRequest::setBackupSource));
        builder.<String>withRequestField("keyword",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListBackupsRequest::getKeyword, ListBackupsRequest::setKeyword));
        builder.<ListBackupsRequest.SortKeyEnum>withRequestField("sort_key",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListBackupsRequest.SortKeyEnum.class),
            f -> f.withMarshaller(ListBackupsRequest::getSortKey, ListBackupsRequest::setSortKey));
        builder.<ListBackupsRequest.SortDirEnum>withRequestField("sort_dir",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListBackupsRequest.SortDirEnum.class),
            f -> f.withMarshaller(ListBackupsRequest::getSortDir, ListBackupsRequest::setSortDir));
        builder.<ListBackupsRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListBackupsRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ListBackupsRequest::getXLanguage, ListBackupsRequest::setXLanguage));

        // response

        builder.<String>withResponseField("X-Request-Id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(ListBackupsResponse::getXRequestId, ListBackupsResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<ListClickHouseShardsRequest, ListClickHouseShardsResponse> listClickHouseShards =
        genForListClickHouseShards();

    private static HttpRequestDef<ListClickHouseShardsRequest, ListClickHouseShardsResponse> genForListClickHouseShards() {
        // basic
        HttpRequestDef.Builder<ListClickHouseShardsRequest, ListClickHouseShardsResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListClickHouseShardsRequest.class, ListClickHouseShardsResponse.class)
            .withName("ListClickHouseShards")
            .withUri("/v3/{project_id}/clusters/{cluster_id}/shard-info")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("cluster_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListClickHouseShardsRequest::getClusterId,
                ListClickHouseShardsRequest::setClusterId));
        builder.<ListClickHouseShardsRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListClickHouseShardsRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ListClickHouseShardsRequest::getXLanguage,
                ListClickHouseShardsRequest::setXLanguage));

        // response

        builder.<String>withResponseField("X-Request-Id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(ListClickHouseShardsResponse::getXRequestId,
                ListClickHouseShardsResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<ListClusterInstancesRequest, ListClusterInstancesResponse> listClusterInstances =
        genForListClusterInstances();

    private static HttpRequestDef<ListClusterInstancesRequest, ListClusterInstancesResponse> genForListClusterInstances() {
        // basic
        HttpRequestDef.Builder<ListClusterInstancesRequest, ListClusterInstancesResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListClusterInstancesRequest.class, ListClusterInstancesResponse.class)
            .withName("ListClusterInstances")
            .withUri("/v3/{project_id}/clusters/{cluster_id}/instances")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("cluster_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListClusterInstancesRequest::getClusterId,
                ListClusterInstancesRequest::setClusterId));
        builder.<ListClusterInstancesRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListClusterInstancesRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ListClusterInstancesRequest::getXLanguage,
                ListClusterInstancesRequest::setXLanguage));

        // response

        builder.<String>withResponseField("X-Request-Id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(ListClusterInstancesResponse::getXRequestId,
                ListClusterInstancesResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<ListClustersRequest, ListClustersResponse> listClusters = genForListClusters();

    private static HttpRequestDef<ListClustersRequest, ListClustersResponse> genForListClusters() {
        // basic
        HttpRequestDef.Builder<ListClustersRequest, ListClustersResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListClustersRequest.class, ListClustersResponse.class)
                .withName("ListClusters")
                .withUri("/v3/{project_id}/clusters")
                .withContentType("application/json");

        // requests
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListClustersRequest::getOffset, ListClustersRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListClustersRequest::getLimit, ListClustersRequest::setLimit));
        builder.<String>withRequestField("enterprise_project_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListClustersRequest::getEnterpriseProjectId,
                ListClustersRequest::setEnterpriseProjectId));
        builder.<String>withRequestField("cluster_id",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListClustersRequest::getClusterId, ListClustersRequest::setClusterId));
        builder.<String>withRequestField("cluster_name",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListClustersRequest::getClusterName, ListClustersRequest::setClusterName));
        builder.<ListClustersRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListClustersRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ListClustersRequest::getXLanguage, ListClustersRequest::setXLanguage));

        // response

        builder.<String>withResponseField("X-Request-Id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(ListClustersResponse::getXRequestId, ListClustersResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<ListFlavorsRequest, ListFlavorsResponse> listFlavors = genForListFlavors();

    private static HttpRequestDef<ListFlavorsRequest, ListFlavorsResponse> genForListFlavors() {
        // basic
        HttpRequestDef.Builder<ListFlavorsRequest, ListFlavorsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListFlavorsRequest.class, ListFlavorsResponse.class)
                .withName("ListFlavors")
                .withUri("/v3/{project_id}/flavors")
                .withContentType("application/json");

        // requests
        builder.<ListFlavorsRequest.DatastoreTypeEnum>withRequestField("datastore_type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListFlavorsRequest.DatastoreTypeEnum.class),
            f -> f.withMarshaller(ListFlavorsRequest::getDatastoreType, ListFlavorsRequest::setDatastoreType));
        builder.<String>withRequestField("datastore_version",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListFlavorsRequest::getDatastoreVersion, ListFlavorsRequest::setDatastoreVersion));
        builder.<ListFlavorsRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListFlavorsRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ListFlavorsRequest::getXLanguage, ListFlavorsRequest::setXLanguage));

        // response

        builder.<String>withResponseField("X-Request-Id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(ListFlavorsResponse::getXRequestId, ListFlavorsResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<RestartClusterRequest, RestartClusterResponse> restartCluster =
        genForRestartCluster();

    private static HttpRequestDef<RestartClusterRequest, RestartClusterResponse> genForRestartCluster() {
        // basic
        HttpRequestDef.Builder<RestartClusterRequest, RestartClusterResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, RestartClusterRequest.class, RestartClusterResponse.class)
                .withName("RestartCluster")
                .withUri("/v3/{project_id}/clusters/{cluster_id}/restart")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("cluster_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(RestartClusterRequest::getClusterId, RestartClusterRequest::setClusterId));
        builder.<RestartClusterRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(RestartClusterRequest.XLanguageEnum.class),
            f -> f.withMarshaller(RestartClusterRequest::getXLanguage, RestartClusterRequest::setXLanguage));
        builder.<RestartClusterRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(RestartClusterRequestBody.class),
            f -> f.withMarshaller(RestartClusterRequest::getBody, RestartClusterRequest::setBody));

        // response

        builder.<String>withResponseField("X-Request-Id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(RestartClusterResponse::getXRequestId, RestartClusterResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<RestartInstanceRequest, RestartInstanceResponse> restartInstance =
        genForRestartInstance();

    private static HttpRequestDef<RestartInstanceRequest, RestartInstanceResponse> genForRestartInstance() {
        // basic
        HttpRequestDef.Builder<RestartInstanceRequest, RestartInstanceResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, RestartInstanceRequest.class, RestartInstanceResponse.class)
                .withName("RestartInstance")
                .withUri("/v3/{project_id}/clusters/{cluster_id}/restart-instance")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("cluster_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(RestartInstanceRequest::getClusterId, RestartInstanceRequest::setClusterId));
        builder.<RestartInstanceRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(RestartInstanceRequest.XLanguageEnum.class),
            f -> f.withMarshaller(RestartInstanceRequest::getXLanguage, RestartInstanceRequest::setXLanguage));
        builder.<RestartInstanceRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(RestartInstanceRequestBody.class),
            f -> f.withMarshaller(RestartInstanceRequest::getBody, RestartInstanceRequest::setBody));

        // response

        builder.<String>withResponseField("X-Request-Id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(RestartInstanceResponse::getXRequestId, RestartInstanceResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<RestoreBackupRequest, RestoreBackupResponse> restoreBackup =
        genForRestoreBackup();

    private static HttpRequestDef<RestoreBackupRequest, RestoreBackupResponse> genForRestoreBackup() {
        // basic
        HttpRequestDef.Builder<RestoreBackupRequest, RestoreBackupResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, RestoreBackupRequest.class, RestoreBackupResponse.class)
                .withName("RestoreBackup")
                .withUri("/v3/{project_id}/clusters/{cluster_id}/backups/{backup_id}/restore")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("cluster_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(RestoreBackupRequest::getClusterId, RestoreBackupRequest::setClusterId));
        builder.<String>withRequestField("backup_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(RestoreBackupRequest::getBackupId, RestoreBackupRequest::setBackupId));
        builder.<RestoreBackupRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(RestoreBackupRequest.XLanguageEnum.class),
            f -> f.withMarshaller(RestoreBackupRequest::getXLanguage, RestoreBackupRequest::setXLanguage));
        builder.<RestoreBackupRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(RestoreBackupRequestBody.class),
            f -> f.withMarshaller(RestoreBackupRequest::getBody, RestoreBackupRequest::setBody));

        // response

        builder.<String>withResponseField("X-Request-Id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(RestoreBackupResponse::getXRequestId, RestoreBackupResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<ShowBackupRequest, ShowBackupResponse> showBackup = genForShowBackup();

    private static HttpRequestDef<ShowBackupRequest, ShowBackupResponse> genForShowBackup() {
        // basic
        HttpRequestDef.Builder<ShowBackupRequest, ShowBackupResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowBackupRequest.class, ShowBackupResponse.class)
                .withName("ShowBackup")
                .withUri("/v3/{project_id}/clusters/{cluster_id}/backups/{backup_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("cluster_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowBackupRequest::getClusterId, ShowBackupRequest::setClusterId));
        builder.<String>withRequestField("backup_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowBackupRequest::getBackupId, ShowBackupRequest::setBackupId));
        builder.<ShowBackupRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ShowBackupRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ShowBackupRequest::getXLanguage, ShowBackupRequest::setXLanguage));

        // response

        builder.<String>withResponseField("X-Request-Id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(ShowBackupResponse::getXRequestId, ShowBackupResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<ShowBackupJobRequest, ShowBackupJobResponse> showBackupJob =
        genForShowBackupJob();

    private static HttpRequestDef<ShowBackupJobRequest, ShowBackupJobResponse> genForShowBackupJob() {
        // basic
        HttpRequestDef.Builder<ShowBackupJobRequest, ShowBackupJobResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowBackupJobRequest.class, ShowBackupJobResponse.class)
                .withName("ShowBackupJob")
                .withUri("/v3/{project_id}/clusters/{cluster_id}/backup-jobs/{job_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("cluster_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowBackupJobRequest::getClusterId, ShowBackupJobRequest::setClusterId));
        builder.<String>withRequestField("job_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowBackupJobRequest::getJobId, ShowBackupJobRequest::setJobId));
        builder.<ShowBackupJobRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ShowBackupJobRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ShowBackupJobRequest::getXLanguage, ShowBackupJobRequest::setXLanguage));

        // response

        builder.<String>withResponseField("X-Request-Id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(ShowBackupJobResponse::getXRequestId, ShowBackupJobResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<ShowBackupRestoreTaskRequest, ShowBackupRestoreTaskResponse> showBackupRestoreTask =
        genForShowBackupRestoreTask();

    private static HttpRequestDef<ShowBackupRestoreTaskRequest, ShowBackupRestoreTaskResponse> genForShowBackupRestoreTask() {
        // basic
        HttpRequestDef.Builder<ShowBackupRestoreTaskRequest, ShowBackupRestoreTaskResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ShowBackupRestoreTaskRequest.class, ShowBackupRestoreTaskResponse.class)
            .withName("ShowBackupRestoreTask")
            .withUri("/v3/{project_id}/clusters/{cluster_id}/backup-restore-tasks/{task_id}")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("cluster_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowBackupRestoreTaskRequest::getClusterId,
                ShowBackupRestoreTaskRequest::setClusterId));
        builder.<String>withRequestField("task_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowBackupRestoreTaskRequest::getTaskId, ShowBackupRestoreTaskRequest::setTaskId));
        builder.<ShowBackupRestoreTaskRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ShowBackupRestoreTaskRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ShowBackupRestoreTaskRequest::getXLanguage,
                ShowBackupRestoreTaskRequest::setXLanguage));

        // response

        builder.<String>withResponseField("X-Request-Id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(ShowBackupRestoreTaskResponse::getXRequestId,
                ShowBackupRestoreTaskResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<ShowClusterDetailRequest, ShowClusterDetailResponse> showClusterDetail =
        genForShowClusterDetail();

    private static HttpRequestDef<ShowClusterDetailRequest, ShowClusterDetailResponse> genForShowClusterDetail() {
        // basic
        HttpRequestDef.Builder<ShowClusterDetailRequest, ShowClusterDetailResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowClusterDetailRequest.class, ShowClusterDetailResponse.class)
                .withName("ShowClusterDetail")
                .withUri("/v3/{project_id}/clusters/{cluster_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("cluster_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowClusterDetailRequest::getClusterId, ShowClusterDetailRequest::setClusterId));
        builder.<ShowClusterDetailRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ShowClusterDetailRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ShowClusterDetailRequest::getXLanguage, ShowClusterDetailRequest::setXLanguage));

        // response

        builder.<String>withResponseField("X-Request-Id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(ShowClusterDetailResponse::getXRequestId, ShowClusterDetailResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<ShowClusterJobRequest, ShowClusterJobResponse> showClusterJob =
        genForShowClusterJob();

    private static HttpRequestDef<ShowClusterJobRequest, ShowClusterJobResponse> genForShowClusterJob() {
        // basic
        HttpRequestDef.Builder<ShowClusterJobRequest, ShowClusterJobResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowClusterJobRequest.class, ShowClusterJobResponse.class)
                .withName("ShowClusterJob")
                .withUri("/v3/{project_id}/jobs/{job_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("job_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowClusterJobRequest::getJobId, ShowClusterJobRequest::setJobId));
        builder.<ShowClusterJobRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ShowClusterJobRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ShowClusterJobRequest::getXLanguage, ShowClusterJobRequest::setXLanguage));

        // response

        builder.<String>withResponseField("X-Request-Id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(ShowClusterJobResponse::getXRequestId, ShowClusterJobResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<ShrinkClusterNodesRequest, ShrinkClusterNodesResponse> shrinkClusterNodes =
        genForShrinkClusterNodes();

    private static HttpRequestDef<ShrinkClusterNodesRequest, ShrinkClusterNodesResponse> genForShrinkClusterNodes() {
        // basic
        HttpRequestDef.Builder<ShrinkClusterNodesRequest, ShrinkClusterNodesResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, ShrinkClusterNodesRequest.class, ShrinkClusterNodesResponse.class)
                .withName("ShrinkClusterNodes")
                .withUri("/v3/{project_id}/clusters/{cluster_id}/scale-in")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("cluster_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShrinkClusterNodesRequest::getClusterId, ShrinkClusterNodesRequest::setClusterId));
        builder.<ShrinkClusterNodesRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ShrinkClusterNodesRequest.XLanguageEnum.class),
            f -> f.withMarshaller(ShrinkClusterNodesRequest::getXLanguage, ShrinkClusterNodesRequest::setXLanguage));
        builder.<ShrinkClusterNodesRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ShrinkClusterNodesRequestBody.class),
            f -> f.withMarshaller(ShrinkClusterNodesRequest::getBody, ShrinkClusterNodesRequest::setBody));

        // response

        builder.<String>withResponseField("X-Request-Id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(ShrinkClusterNodesResponse::getXRequestId,
                ShrinkClusterNodesResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<UpdateBackupJobRequest, UpdateBackupJobResponse> updateBackupJob =
        genForUpdateBackupJob();

    private static HttpRequestDef<UpdateBackupJobRequest, UpdateBackupJobResponse> genForUpdateBackupJob() {
        // basic
        HttpRequestDef.Builder<UpdateBackupJobRequest, UpdateBackupJobResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, UpdateBackupJobRequest.class, UpdateBackupJobResponse.class)
                .withName("UpdateBackupJob")
                .withUri("/v3/{project_id}/clusters/{cluster_id}/backup-jobs/{job_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("cluster_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateBackupJobRequest::getClusterId, UpdateBackupJobRequest::setClusterId));
        builder.<String>withRequestField("job_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateBackupJobRequest::getJobId, UpdateBackupJobRequest::setJobId));
        builder.<UpdateBackupJobRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(UpdateBackupJobRequest.XLanguageEnum.class),
            f -> f.withMarshaller(UpdateBackupJobRequest::getXLanguage, UpdateBackupJobRequest::setXLanguage));
        builder.<UpdateBackupJobRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpdateBackupJobRequestBody.class),
            f -> f.withMarshaller(UpdateBackupJobRequest::getBody, UpdateBackupJobRequest::setBody));

        // response

        builder.<String>withResponseField("X-Request-Id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(UpdateBackupJobResponse::getXRequestId, UpdateBackupJobResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<UpdateClusterFlavorRequest, UpdateClusterFlavorResponse> updateClusterFlavor =
        genForUpdateClusterFlavor();

    private static HttpRequestDef<UpdateClusterFlavorRequest, UpdateClusterFlavorResponse> genForUpdateClusterFlavor() {
        // basic
        HttpRequestDef.Builder<UpdateClusterFlavorRequest, UpdateClusterFlavorResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, UpdateClusterFlavorRequest.class, UpdateClusterFlavorResponse.class)
                .withName("UpdateClusterFlavor")
                .withUri("/v3/{project_id}/clusters/{cluster_id}/flavor/{instance_type}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("cluster_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateClusterFlavorRequest::getClusterId, UpdateClusterFlavorRequest::setClusterId));
        builder.<UpdateClusterFlavorRequest.InstanceTypeEnum>withRequestField("instance_type",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpdateClusterFlavorRequest.InstanceTypeEnum.class),
            f -> f.withMarshaller(UpdateClusterFlavorRequest::getInstanceType,
                UpdateClusterFlavorRequest::setInstanceType));
        builder.<UpdateClusterFlavorRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(UpdateClusterFlavorRequest.XLanguageEnum.class),
            f -> f.withMarshaller(UpdateClusterFlavorRequest::getXLanguage, UpdateClusterFlavorRequest::setXLanguage));
        builder.<UpdateClusterFlavorRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpdateClusterFlavorRequestBody.class),
            f -> f.withMarshaller(UpdateClusterFlavorRequest::getBody, UpdateClusterFlavorRequest::setBody));

        // response

        builder.<String>withResponseField("X-Request-Id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(UpdateClusterFlavorResponse::getXRequestId,
                UpdateClusterFlavorResponse::setXRequestId));
        return builder.build();
    }

    public static final HttpRequestDef<UpdateClusterInfoRequest, UpdateClusterInfoResponse> updateClusterInfo =
        genForUpdateClusterInfo();

    private static HttpRequestDef<UpdateClusterInfoRequest, UpdateClusterInfoResponse> genForUpdateClusterInfo() {
        // basic
        HttpRequestDef.Builder<UpdateClusterInfoRequest, UpdateClusterInfoResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, UpdateClusterInfoRequest.class, UpdateClusterInfoResponse.class)
                .withName("UpdateClusterInfo")
                .withUri("/v3/{project_id}/clusters/{cluster_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("cluster_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateClusterInfoRequest::getClusterId, UpdateClusterInfoRequest::setClusterId));
        builder.<UpdateClusterInfoRequest.XLanguageEnum>withRequestField("X-Language",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(UpdateClusterInfoRequest.XLanguageEnum.class),
            f -> f.withMarshaller(UpdateClusterInfoRequest::getXLanguage, UpdateClusterInfoRequest::setXLanguage));
        builder.<UpdateClusterInfoRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpdateClusterInfoRequestBody.class),
            f -> f.withMarshaller(UpdateClusterInfoRequest::getBody, UpdateClusterInfoRequest::setBody));

        // response

        builder.<String>withResponseField("X-Request-Id",
            LocationType.Header,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(UpdateClusterInfoResponse::getXRequestId, UpdateClusterInfoResponse::setXRequestId));
        return builder.build();
    }

}
