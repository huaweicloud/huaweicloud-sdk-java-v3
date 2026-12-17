package com.huaweicloud.sdk.aad.v2;

import com.huaweicloud.sdk.aad.v2.model.AddFrequencyControlRuleRequest;
import com.huaweicloud.sdk.aad.v2.model.AddFrequencyControlRuleRequestBody;
import com.huaweicloud.sdk.aad.v2.model.AddFrequencyControlRuleResponse;
import com.huaweicloud.sdk.aad.v2.model.AddWafWhiteIpRuleRequest;
import com.huaweicloud.sdk.aad.v2.model.AddWafWhiteIpRuleResponse;
import com.huaweicloud.sdk.aad.v2.model.AddWafWhiteIpRuleV2RequestBody;
import com.huaweicloud.sdk.aad.v2.model.BatchDeleteAdvancedAlarmConfigRequest;
import com.huaweicloud.sdk.aad.v2.model.BatchDeleteAdvancedAlarmConfigRequestBody;
import com.huaweicloud.sdk.aad.v2.model.BatchDeleteAdvancedAlarmConfigResponse;
import com.huaweicloud.sdk.aad.v2.model.BatchDeleteCnadAdvancedAlarmConfigRequest;
import com.huaweicloud.sdk.aad.v2.model.BatchDeleteCnadAdvancedAlarmConfigResponse;
import com.huaweicloud.sdk.aad.v2.model.CreateAadDomainRequestBody;
import com.huaweicloud.sdk.aad.v2.model.CreateAdvancedAlarmConfigRequest;
import com.huaweicloud.sdk.aad.v2.model.CreateAdvancedAlarmConfigRequestBody;
import com.huaweicloud.sdk.aad.v2.model.CreateAdvancedAlarmConfigResponse;
import com.huaweicloud.sdk.aad.v2.model.CreateCnadAdvancedAlarmConfigRequest;
import com.huaweicloud.sdk.aad.v2.model.CreateCnadAdvancedAlarmConfigResponse;
import com.huaweicloud.sdk.aad.v2.model.CreateDomainRequest;
import com.huaweicloud.sdk.aad.v2.model.CreateDomainResponse;
import com.huaweicloud.sdk.aad.v2.model.CreateInstanceRequest;
import com.huaweicloud.sdk.aad.v2.model.CreateInstanceRequestBody;
import com.huaweicloud.sdk.aad.v2.model.CreateInstanceResponse;
import com.huaweicloud.sdk.aad.v2.model.DeleteDomainRequest;
import com.huaweicloud.sdk.aad.v2.model.DeleteDomainResponse;
import com.huaweicloud.sdk.aad.v2.model.DeleteDomainV2RequestBody;
import com.huaweicloud.sdk.aad.v2.model.DeleteFrequencyControlRuleRequest;
import com.huaweicloud.sdk.aad.v2.model.DeleteFrequencyControlRuleResponse;
import com.huaweicloud.sdk.aad.v2.model.DeleteWafWhiteIpRuleRequest;
import com.huaweicloud.sdk.aad.v2.model.DeleteWafWhiteIpRuleResponse;
import com.huaweicloud.sdk.aad.v2.model.DeleteWafWhiteIpRuleV2RequestBody;
import com.huaweicloud.sdk.aad.v2.model.ListDDoSAttackEventRequest;
import com.huaweicloud.sdk.aad.v2.model.ListDDoSAttackEventRequestBody;
import com.huaweicloud.sdk.aad.v2.model.ListDDoSAttackEventResponse;
import com.huaweicloud.sdk.aad.v2.model.ListDDoSBlackHoleEventRequest;
import com.huaweicloud.sdk.aad.v2.model.ListDDoSBlackHoleEventResponse;
import com.huaweicloud.sdk.aad.v2.model.ListDDoSConnectionNumberRequest;
import com.huaweicloud.sdk.aad.v2.model.ListDDoSConnectionNumberResponse;
import com.huaweicloud.sdk.aad.v2.model.ListDDoSFlowRequest;
import com.huaweicloud.sdk.aad.v2.model.ListDDoSFlowResponse;
import com.huaweicloud.sdk.aad.v2.model.ListFrequencyControlRuleRequest;
import com.huaweicloud.sdk.aad.v2.model.ListFrequencyControlRuleResponse;
import com.huaweicloud.sdk.aad.v2.model.ListGlobalConfigRequest;
import com.huaweicloud.sdk.aad.v2.model.ListGlobalConfigResponse;
import com.huaweicloud.sdk.aad.v2.model.ListInstanceDomainsRequest;
import com.huaweicloud.sdk.aad.v2.model.ListInstanceDomainsResponse;
import com.huaweicloud.sdk.aad.v2.model.ListSourceIpRequest;
import com.huaweicloud.sdk.aad.v2.model.ListSourceIpResponse;
import com.huaweicloud.sdk.aad.v2.model.ListWafAttackEventRequest;
import com.huaweicloud.sdk.aad.v2.model.ListWafAttackEventResponse;
import com.huaweicloud.sdk.aad.v2.model.ListWafBandwidthRequest;
import com.huaweicloud.sdk.aad.v2.model.ListWafBandwidthResponse;
import com.huaweicloud.sdk.aad.v2.model.ListWafCustomRuleRequest;
import com.huaweicloud.sdk.aad.v2.model.ListWafCustomRuleResponse;
import com.huaweicloud.sdk.aad.v2.model.ListWafGeoIpRuleRequest;
import com.huaweicloud.sdk.aad.v2.model.ListWafGeoIpRuleResponse;
import com.huaweicloud.sdk.aad.v2.model.ListWafQpsRequest;
import com.huaweicloud.sdk.aad.v2.model.ListWafQpsResponse;
import com.huaweicloud.sdk.aad.v2.model.ListWafWhiteIpRuleRequest;
import com.huaweicloud.sdk.aad.v2.model.ListWafWhiteIpRuleResponse;
import com.huaweicloud.sdk.aad.v2.model.ListWhiteBlackIpRuleRequest;
import com.huaweicloud.sdk.aad.v2.model.ListWhiteBlackIpRuleResponse;
import com.huaweicloud.sdk.aad.v2.model.ShowAdvancedAlarmConfigRequest;
import com.huaweicloud.sdk.aad.v2.model.ShowAdvancedAlarmConfigResponse;
import com.huaweicloud.sdk.aad.v2.model.ShowAlarmConfigRequest;
import com.huaweicloud.sdk.aad.v2.model.ShowAlarmConfigResponse;
import com.huaweicloud.sdk.aad.v2.model.ShowDDoSPeakRequest;
import com.huaweicloud.sdk.aad.v2.model.ShowDDoSPeakResponse;
import com.huaweicloud.sdk.aad.v2.model.ShowDomainCertificateRequest;
import com.huaweicloud.sdk.aad.v2.model.ShowDomainCertificateResponse;
import com.huaweicloud.sdk.aad.v2.model.ShowDomainDetailRequest;
import com.huaweicloud.sdk.aad.v2.model.ShowDomainDetailResponse;
import com.huaweicloud.sdk.aad.v2.model.ShowDomainNameConfigRequest;
import com.huaweicloud.sdk.aad.v2.model.ShowDomainNameConfigResponse;
import com.huaweicloud.sdk.aad.v2.model.ShowFlowBlockRequest;
import com.huaweicloud.sdk.aad.v2.model.ShowFlowBlockResponse;
import com.huaweicloud.sdk.aad.v2.model.ShowInstanceByInstanceIdRequest;
import com.huaweicloud.sdk.aad.v2.model.ShowInstanceByInstanceIdResponse;
import com.huaweicloud.sdk.aad.v2.model.ShowWafPolicyRequest;
import com.huaweicloud.sdk.aad.v2.model.ShowWafPolicyResponse;
import com.huaweicloud.sdk.aad.v2.model.ShowWafQpsRequest;
import com.huaweicloud.sdk.aad.v2.model.ShowWafQpsResponse;
import com.huaweicloud.sdk.aad.v2.model.UpdateAdvancedAlarmConfigRequest;
import com.huaweicloud.sdk.aad.v2.model.UpdateAdvancedAlarmConfigRequestBody;
import com.huaweicloud.sdk.aad.v2.model.UpdateAdvancedAlarmConfigResponse;
import com.huaweicloud.sdk.aad.v2.model.UpdateCnadAdvancedAlarmConfigRequest;
import com.huaweicloud.sdk.aad.v2.model.UpdateCnadAdvancedAlarmConfigResponse;
import com.huaweicloud.sdk.aad.v2.model.UpdateDomainConfigRequest;
import com.huaweicloud.sdk.aad.v2.model.UpdateDomainConfigRequestBody;
import com.huaweicloud.sdk.aad.v2.model.UpdateDomainConfigResponse;
import com.huaweicloud.sdk.aad.v2.model.UpdateForwardRuleRequest;
import com.huaweicloud.sdk.aad.v2.model.UpdateForwardRuleRequestBody;
import com.huaweicloud.sdk.aad.v2.model.UpdateForwardRuleResponse;
import com.huaweicloud.sdk.aad.v2.model.UpdateFrequencyControlRuleRequest;
import com.huaweicloud.sdk.aad.v2.model.UpdateFrequencyControlRuleRequestBody;
import com.huaweicloud.sdk.aad.v2.model.UpdateFrequencyControlRuleResponse;
import com.huaweicloud.sdk.aad.v2.model.UpdateInstanceNameRequest;
import com.huaweicloud.sdk.aad.v2.model.UpdateInstanceNameRequestBody;
import com.huaweicloud.sdk.aad.v2.model.UpdateInstanceNameResponse;
import com.huaweicloud.sdk.aad.v2.model.UpgradeInstanceSpecRequest;
import com.huaweicloud.sdk.aad.v2.model.UpgradeInstanceSpecResponse;
import com.huaweicloud.sdk.aad.v2.model.UpgradeInstanceSpecV2RequestBody;
import com.huaweicloud.sdk.core.TypeCasts;
import com.huaweicloud.sdk.core.http.FieldExistence;
import com.huaweicloud.sdk.core.http.HttpMethod;
import com.huaweicloud.sdk.core.http.HttpRequestDef;
import com.huaweicloud.sdk.core.http.LocationType;

@SuppressWarnings("unchecked")
public class AadMeta {

    public static final HttpRequestDef<AddFrequencyControlRuleRequest, AddFrequencyControlRuleResponse> addFrequencyControlRule =
        genForAddFrequencyControlRule();

    private static HttpRequestDef<AddFrequencyControlRuleRequest, AddFrequencyControlRuleResponse> genForAddFrequencyControlRule() {
        // basic
        HttpRequestDef.Builder<AddFrequencyControlRuleRequest, AddFrequencyControlRuleResponse> builder = HttpRequestDef
            .builder(HttpMethod.POST, AddFrequencyControlRuleRequest.class, AddFrequencyControlRuleResponse.class)
            .withName("AddFrequencyControlRule")
            .withUri("/v2/aad/policies/waf/frequency-control-rule")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("domain_name",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(AddFrequencyControlRuleRequest::getDomainName,
                AddFrequencyControlRuleRequest::setDomainName));
        builder.<AddFrequencyControlRuleRequest.OverseasTypeEnum>withRequestField("overseas_type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(AddFrequencyControlRuleRequest.OverseasTypeEnum.class),
            f -> f.withMarshaller(AddFrequencyControlRuleRequest::getOverseasType,
                AddFrequencyControlRuleRequest::setOverseasType));
        builder.<AddFrequencyControlRuleRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(AddFrequencyControlRuleRequestBody.class),
            f -> f.withMarshaller(AddFrequencyControlRuleRequest::getBody, AddFrequencyControlRuleRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<AddWafWhiteIpRuleRequest, AddWafWhiteIpRuleResponse> addWafWhiteIpRule =
        genForAddWafWhiteIpRule();

    private static HttpRequestDef<AddWafWhiteIpRuleRequest, AddWafWhiteIpRuleResponse> genForAddWafWhiteIpRule() {
        // basic
        HttpRequestDef.Builder<AddWafWhiteIpRuleRequest, AddWafWhiteIpRuleResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, AddWafWhiteIpRuleRequest.class, AddWafWhiteIpRuleResponse.class)
                .withName("AddWafWhiteIpRule")
                .withUri("/v2/aad/policies/waf/blackwhite-list")
                .withContentType("application/json");

        // requests
        builder.<AddWafWhiteIpRuleV2RequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(AddWafWhiteIpRuleV2RequestBody.class),
            f -> f.withMarshaller(AddWafWhiteIpRuleRequest::getBody, AddWafWhiteIpRuleRequest::setBody));

        // response
        builder.<String>withResponseField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(AddWafWhiteIpRuleResponse::getBody, AddWafWhiteIpRuleResponse::setBody));

        return builder.build();
    }

    public static final HttpRequestDef<BatchDeleteAdvancedAlarmConfigRequest, BatchDeleteAdvancedAlarmConfigResponse> batchDeleteAdvancedAlarmConfig =
        genForBatchDeleteAdvancedAlarmConfig();

    private static HttpRequestDef<BatchDeleteAdvancedAlarmConfigRequest, BatchDeleteAdvancedAlarmConfigResponse> genForBatchDeleteAdvancedAlarmConfig() {
        // basic
        HttpRequestDef.Builder<BatchDeleteAdvancedAlarmConfigRequest, BatchDeleteAdvancedAlarmConfigResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST,
                    BatchDeleteAdvancedAlarmConfigRequest.class,
                    BatchDeleteAdvancedAlarmConfigResponse.class)
                .withName("BatchDeleteAdvancedAlarmConfig")
                .withUri("/v3/aad/alarms/batch-delete")
                .withContentType("application/json");

        // requests
        builder.<BatchDeleteAdvancedAlarmConfigRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(BatchDeleteAdvancedAlarmConfigRequestBody.class),
            f -> f.withMarshaller(BatchDeleteAdvancedAlarmConfigRequest::getBody,
                BatchDeleteAdvancedAlarmConfigRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<BatchDeleteCnadAdvancedAlarmConfigRequest, BatchDeleteCnadAdvancedAlarmConfigResponse> batchDeleteCnadAdvancedAlarmConfig =
        genForBatchDeleteCnadAdvancedAlarmConfig();

    private static HttpRequestDef<BatchDeleteCnadAdvancedAlarmConfigRequest, BatchDeleteCnadAdvancedAlarmConfigResponse> genForBatchDeleteCnadAdvancedAlarmConfig() {
        // basic
        HttpRequestDef.Builder<BatchDeleteCnadAdvancedAlarmConfigRequest, BatchDeleteCnadAdvancedAlarmConfigResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST,
                    BatchDeleteCnadAdvancedAlarmConfigRequest.class,
                    BatchDeleteCnadAdvancedAlarmConfigResponse.class)
                .withName("BatchDeleteCnadAdvancedAlarmConfig")
                .withUri("/v2/cnad/alarms/batch-delete")
                .withContentType("application/json");

        // requests
        builder.<BatchDeleteAdvancedAlarmConfigRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(BatchDeleteAdvancedAlarmConfigRequestBody.class),
            f -> f.withMarshaller(BatchDeleteCnadAdvancedAlarmConfigRequest::getBody,
                BatchDeleteCnadAdvancedAlarmConfigRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreateAdvancedAlarmConfigRequest, CreateAdvancedAlarmConfigResponse> createAdvancedAlarmConfig =
        genForCreateAdvancedAlarmConfig();

    private static HttpRequestDef<CreateAdvancedAlarmConfigRequest, CreateAdvancedAlarmConfigResponse> genForCreateAdvancedAlarmConfig() {
        // basic
        HttpRequestDef.Builder<CreateAdvancedAlarmConfigRequest, CreateAdvancedAlarmConfigResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST,
                    CreateAdvancedAlarmConfigRequest.class,
                    CreateAdvancedAlarmConfigResponse.class)
                .withName("CreateAdvancedAlarmConfig")
                .withUri("/v3/aad/alarms")
                .withContentType("application/json");

        // requests
        builder.<CreateAdvancedAlarmConfigRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(CreateAdvancedAlarmConfigRequestBody.class),
            f -> f.withMarshaller(CreateAdvancedAlarmConfigRequest::getBody,
                CreateAdvancedAlarmConfigRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreateCnadAdvancedAlarmConfigRequest, CreateCnadAdvancedAlarmConfigResponse> createCnadAdvancedAlarmConfig =
        genForCreateCnadAdvancedAlarmConfig();

    private static HttpRequestDef<CreateCnadAdvancedAlarmConfigRequest, CreateCnadAdvancedAlarmConfigResponse> genForCreateCnadAdvancedAlarmConfig() {
        // basic
        HttpRequestDef.Builder<CreateCnadAdvancedAlarmConfigRequest, CreateCnadAdvancedAlarmConfigResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.POST,
                    CreateCnadAdvancedAlarmConfigRequest.class,
                    CreateCnadAdvancedAlarmConfigResponse.class)
                .withName("CreateCnadAdvancedAlarmConfig")
                .withUri("/v2/cnad/alarm-config")
                .withContentType("application/json");

        // requests
        builder.<CreateAdvancedAlarmConfigRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(CreateAdvancedAlarmConfigRequestBody.class),
            f -> f.withMarshaller(CreateCnadAdvancedAlarmConfigRequest::getBody,
                CreateCnadAdvancedAlarmConfigRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<CreateDomainRequest, CreateDomainResponse> createDomain = genForCreateDomain();

    private static HttpRequestDef<CreateDomainRequest, CreateDomainResponse> genForCreateDomain() {
        // basic
        HttpRequestDef.Builder<CreateDomainRequest, CreateDomainResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, CreateDomainRequest.class, CreateDomainResponse.class)
                .withName("CreateDomain")
                .withUri("/v2/aad/domains")
                .withContentType("application/json");

        // requests
        builder.<CreateAadDomainRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(CreateAadDomainRequestBody.class),
            f -> f.withMarshaller(CreateDomainRequest::getBody, CreateDomainRequest::setBody));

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
                .withUri("/v2/aad/instance")
                .withContentType("application/json");

        // requests
        builder.<CreateInstanceRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(CreateInstanceRequestBody.class),
            f -> f.withMarshaller(CreateInstanceRequest::getBody, CreateInstanceRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeleteDomainRequest, DeleteDomainResponse> deleteDomain = genForDeleteDomain();

    private static HttpRequestDef<DeleteDomainRequest, DeleteDomainResponse> genForDeleteDomain() {
        // basic
        HttpRequestDef.Builder<DeleteDomainRequest, DeleteDomainResponse> builder =
            HttpRequestDef.builder(HttpMethod.DELETE, DeleteDomainRequest.class, DeleteDomainResponse.class)
                .withName("DeleteDomain")
                .withUri("/v2/aad/domains")
                .withContentType("application/json");

        // requests
        builder.<DeleteDomainV2RequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(DeleteDomainV2RequestBody.class),
            f -> f.withMarshaller(DeleteDomainRequest::getBody, DeleteDomainRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeleteFrequencyControlRuleRequest, DeleteFrequencyControlRuleResponse> deleteFrequencyControlRule =
        genForDeleteFrequencyControlRule();

    private static HttpRequestDef<DeleteFrequencyControlRuleRequest, DeleteFrequencyControlRuleResponse> genForDeleteFrequencyControlRule() {
        // basic
        HttpRequestDef.Builder<DeleteFrequencyControlRuleRequest, DeleteFrequencyControlRuleResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.DELETE,
                    DeleteFrequencyControlRuleRequest.class,
                    DeleteFrequencyControlRuleResponse.class)
                .withName("DeleteFrequencyControlRule")
                .withUri("/v2/aad/policies/{policy_id}/waf/frequency-control-rule")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("policy_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteFrequencyControlRuleRequest::getPolicyId,
                DeleteFrequencyControlRuleRequest::setPolicyId));
        builder.<String>withRequestField("domain_name",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteFrequencyControlRuleRequest::getDomainName,
                DeleteFrequencyControlRuleRequest::setDomainName));
        builder.<String>withRequestField("overseas_type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(DeleteFrequencyControlRuleRequest::getOverseasType,
                DeleteFrequencyControlRuleRequest::setOverseasType));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<DeleteWafWhiteIpRuleRequest, DeleteWafWhiteIpRuleResponse> deleteWafWhiteIpRule =
        genForDeleteWafWhiteIpRule();

    private static HttpRequestDef<DeleteWafWhiteIpRuleRequest, DeleteWafWhiteIpRuleResponse> genForDeleteWafWhiteIpRule() {
        // basic
        HttpRequestDef.Builder<DeleteWafWhiteIpRuleRequest, DeleteWafWhiteIpRuleResponse> builder = HttpRequestDef
            .builder(HttpMethod.DELETE, DeleteWafWhiteIpRuleRequest.class, DeleteWafWhiteIpRuleResponse.class)
            .withName("DeleteWafWhiteIpRule")
            .withUri("/v2/aad/policies/waf/blackwhite-list")
            .withContentType("application/json");

        // requests
        builder.<DeleteWafWhiteIpRuleV2RequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(DeleteWafWhiteIpRuleV2RequestBody.class),
            f -> f.withMarshaller(DeleteWafWhiteIpRuleRequest::getBody, DeleteWafWhiteIpRuleRequest::setBody));

        // response
        builder.<String>withResponseField("body",
            LocationType.Body,
            FieldExistence.NULL_IGNORE,
            String.class,
            f -> f.withMarshaller(DeleteWafWhiteIpRuleResponse::getBody, DeleteWafWhiteIpRuleResponse::setBody));

        return builder.build();
    }

    public static final HttpRequestDef<ListDDoSAttackEventRequest, ListDDoSAttackEventResponse> listDDoSAttackEvent =
        genForListDDoSAttackEvent();

    private static HttpRequestDef<ListDDoSAttackEventRequest, ListDDoSAttackEventResponse> genForListDDoSAttackEvent() {
        // basic
        HttpRequestDef.Builder<ListDDoSAttackEventRequest, ListDDoSAttackEventResponse> builder =
            HttpRequestDef.builder(HttpMethod.POST, ListDDoSAttackEventRequest.class, ListDDoSAttackEventResponse.class)
                .withName("ListDDoSAttackEvent")
                .withUri("/v2/aad/instances/{instance_id}/ddos-info/attack/events")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDDoSAttackEventRequest::getInstanceId,
                ListDDoSAttackEventRequest::setInstanceId));
        builder.<ListDDoSAttackEventRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ListDDoSAttackEventRequestBody.class),
            f -> f.withMarshaller(ListDDoSAttackEventRequest::getBody, ListDDoSAttackEventRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListDDoSBlackHoleEventRequest, ListDDoSBlackHoleEventResponse> listDDoSBlackHoleEvent =
        genForListDDoSBlackHoleEvent();

    private static HttpRequestDef<ListDDoSBlackHoleEventRequest, ListDDoSBlackHoleEventResponse> genForListDDoSBlackHoleEvent() {
        // basic
        HttpRequestDef.Builder<ListDDoSBlackHoleEventRequest, ListDDoSBlackHoleEventResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListDDoSBlackHoleEventRequest.class, ListDDoSBlackHoleEventResponse.class)
            .withName("ListDDoSBlackHoleEvent")
            .withUri("/v2/aad/instances/ddos-info/attack/blackhole-event")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("start_time",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDDoSBlackHoleEventRequest::getStartTime,
                ListDDoSBlackHoleEventRequest::setStartTime));
        builder.<String>withRequestField("end_time",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDDoSBlackHoleEventRequest::getEndTime,
                ListDDoSBlackHoleEventRequest::setEndTime));
        builder.<String>withRequestField("ip",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDDoSBlackHoleEventRequest::getIp, ListDDoSBlackHoleEventRequest::setIp));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListDDoSConnectionNumberRequest, ListDDoSConnectionNumberResponse> listDDoSConnectionNumber =
        genForListDDoSConnectionNumber();

    private static HttpRequestDef<ListDDoSConnectionNumberRequest, ListDDoSConnectionNumberResponse> genForListDDoSConnectionNumber() {
        // basic
        HttpRequestDef.Builder<ListDDoSConnectionNumberRequest, ListDDoSConnectionNumberResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET, ListDDoSConnectionNumberRequest.class, ListDDoSConnectionNumberResponse.class)
                .withName("ListDDoSConnectionNumber")
                .withUri("/v2/aad/instances/{instance_id}/ddos-info/flow/connection-numbers")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDDoSConnectionNumberRequest::getInstanceId,
                ListDDoSConnectionNumberRequest::setInstanceId));
        builder.<String>withRequestField("start_time",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDDoSConnectionNumberRequest::getStartTime,
                ListDDoSConnectionNumberRequest::setStartTime));
        builder.<String>withRequestField("end_time",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDDoSConnectionNumberRequest::getEndTime,
                ListDDoSConnectionNumberRequest::setEndTime));
        builder.<String>withRequestField("ip",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDDoSConnectionNumberRequest::getIp, ListDDoSConnectionNumberRequest::setIp));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListDDoSConnectionNumberRequest::getLimit,
                ListDDoSConnectionNumberRequest::setLimit));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListDDoSConnectionNumberRequest::getOffset,
                ListDDoSConnectionNumberRequest::setOffset));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListDDoSFlowRequest, ListDDoSFlowResponse> listDDoSFlow = genForListDDoSFlow();

    private static HttpRequestDef<ListDDoSFlowRequest, ListDDoSFlowResponse> genForListDDoSFlow() {
        // basic
        HttpRequestDef.Builder<ListDDoSFlowRequest, ListDDoSFlowResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListDDoSFlowRequest.class, ListDDoSFlowResponse.class)
                .withName("ListDDoSFlow")
                .withUri("/v2/aad/instances/{instance_id}/ddos-info/flow")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDDoSFlowRequest::getInstanceId, ListDDoSFlowRequest::setInstanceId));
        builder.<String>withRequestField("ip",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDDoSFlowRequest::getIp, ListDDoSFlowRequest::setIp));
        builder.<String>withRequestField("type",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDDoSFlowRequest::getType, ListDDoSFlowRequest::setType));
        builder.<String>withRequestField("start_time",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDDoSFlowRequest::getStartTime, ListDDoSFlowRequest::setStartTime));
        builder.<String>withRequestField("end_time",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListDDoSFlowRequest::getEndTime, ListDDoSFlowRequest::setEndTime));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListFrequencyControlRuleRequest, ListFrequencyControlRuleResponse> listFrequencyControlRule =
        genForListFrequencyControlRule();

    private static HttpRequestDef<ListFrequencyControlRuleRequest, ListFrequencyControlRuleResponse> genForListFrequencyControlRule() {
        // basic
        HttpRequestDef.Builder<ListFrequencyControlRuleRequest, ListFrequencyControlRuleResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET, ListFrequencyControlRuleRequest.class, ListFrequencyControlRuleResponse.class)
                .withName("ListFrequencyControlRule")
                .withUri("/v2/aad/policies/waf/frequency-control-rule")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("domain_name",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListFrequencyControlRuleRequest::getDomainName,
                ListFrequencyControlRuleRequest::setDomainName));
        builder.<ListFrequencyControlRuleRequest.OverseasTypeEnum>withRequestField("overseas_type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(ListFrequencyControlRuleRequest.OverseasTypeEnum.class),
            f -> f.withMarshaller(ListFrequencyControlRuleRequest::getOverseasType,
                ListFrequencyControlRuleRequest::setOverseasType));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListGlobalConfigRequest, ListGlobalConfigResponse> listGlobalConfig =
        genForListGlobalConfig();

    private static HttpRequestDef<ListGlobalConfigRequest, ListGlobalConfigResponse> genForListGlobalConfig() {
        // basic
        HttpRequestDef.Builder<ListGlobalConfigRequest, ListGlobalConfigResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListGlobalConfigRequest.class, ListGlobalConfigResponse.class)
                .withName("ListGlobalConfig")
                .withUri("/v2/aad/domains/global-config")
                .withContentType("application/json");

        // requests

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListInstanceDomainsRequest, ListInstanceDomainsResponse> listInstanceDomains =
        genForListInstanceDomains();

    private static HttpRequestDef<ListInstanceDomainsRequest, ListInstanceDomainsResponse> genForListInstanceDomains() {
        // basic
        HttpRequestDef.Builder<ListInstanceDomainsRequest, ListInstanceDomainsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListInstanceDomainsRequest.class, ListInstanceDomainsResponse.class)
                .withName("ListInstanceDomains")
                .withUri("/v2/aad/instances/{instance_id}/domains")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListInstanceDomainsRequest::getInstanceId,
                ListInstanceDomainsRequest::setInstanceId));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListInstanceDomainsRequest::getLimit, ListInstanceDomainsRequest::setLimit));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListInstanceDomainsRequest::getOffset, ListInstanceDomainsRequest::setOffset));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListSourceIpRequest, ListSourceIpResponse> listSourceIp = genForListSourceIp();

    private static HttpRequestDef<ListSourceIpRequest, ListSourceIpResponse> genForListSourceIp() {
        // basic
        HttpRequestDef.Builder<ListSourceIpRequest, ListSourceIpResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListSourceIpRequest.class, ListSourceIpResponse.class)
                .withName("ListSourceIp")
                .withUri("/v2/aad/source-ip")
                .withContentType("application/json");

        // requests
        builder.<Integer>withRequestField("overseas_type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListSourceIpRequest::getOverseasType, ListSourceIpRequest::setOverseasType));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListWafAttackEventRequest, ListWafAttackEventResponse> listWafAttackEvent =
        genForListWafAttackEvent();

    private static HttpRequestDef<ListWafAttackEventRequest, ListWafAttackEventResponse> genForListWafAttackEvent() {
        // basic
        HttpRequestDef.Builder<ListWafAttackEventRequest, ListWafAttackEventResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListWafAttackEventRequest.class, ListWafAttackEventResponse.class)
                .withName("ListWafAttackEvent")
                .withUri("/v2/aad/domains/waf-info/attack/event")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("domains",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListWafAttackEventRequest::getDomains, ListWafAttackEventRequest::setDomains));
        builder.<String>withRequestField("start_time",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListWafAttackEventRequest::getStartTime, ListWafAttackEventRequest::setStartTime));
        builder.<String>withRequestField("end_time",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListWafAttackEventRequest::getEndTime, ListWafAttackEventRequest::setEndTime));
        builder.<String>withRequestField("recent",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListWafAttackEventRequest::getRecent, ListWafAttackEventRequest::setRecent));
        builder.<Integer>withRequestField("overseas_type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListWafAttackEventRequest::getOverseasType,
                ListWafAttackEventRequest::setOverseasType));
        builder.<String>withRequestField("sip",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListWafAttackEventRequest::getSip, ListWafAttackEventRequest::setSip));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListWafAttackEventRequest::getLimit, ListWafAttackEventRequest::setLimit));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListWafAttackEventRequest::getOffset, ListWafAttackEventRequest::setOffset));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListWafBandwidthRequest, ListWafBandwidthResponse> listWafBandwidth =
        genForListWafBandwidth();

    private static HttpRequestDef<ListWafBandwidthRequest, ListWafBandwidthResponse> genForListWafBandwidth() {
        // basic
        HttpRequestDef.Builder<ListWafBandwidthRequest, ListWafBandwidthResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListWafBandwidthRequest.class, ListWafBandwidthResponse.class)
                .withName("ListWafBandwidth")
                .withUri("/v2/aad/domains/waf-info/flow/bandwidth")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("domains",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListWafBandwidthRequest::getDomains, ListWafBandwidthRequest::setDomains));
        builder.<String>withRequestField("value_type",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListWafBandwidthRequest::getValueType, ListWafBandwidthRequest::setValueType));
        builder.<String>withRequestField("start_time",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListWafBandwidthRequest::getStartTime, ListWafBandwidthRequest::setStartTime));
        builder.<String>withRequestField("end_time",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListWafBandwidthRequest::getEndTime, ListWafBandwidthRequest::setEndTime));
        builder.<String>withRequestField("recent",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListWafBandwidthRequest::getRecent, ListWafBandwidthRequest::setRecent));
        builder.<Integer>withRequestField("overseas_type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListWafBandwidthRequest::getOverseasType, ListWafBandwidthRequest::setOverseasType));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListWafCustomRuleRequest, ListWafCustomRuleResponse> listWafCustomRule =
        genForListWafCustomRule();

    private static HttpRequestDef<ListWafCustomRuleRequest, ListWafCustomRuleResponse> genForListWafCustomRule() {
        // basic
        HttpRequestDef.Builder<ListWafCustomRuleRequest, ListWafCustomRuleResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListWafCustomRuleRequest.class, ListWafCustomRuleResponse.class)
                .withName("ListWafCustomRule")
                .withUri("/v2/aad/policies/waf/custom-rule")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("domain_name",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListWafCustomRuleRequest::getDomainName, ListWafCustomRuleRequest::setDomainName));
        builder.<Integer>withRequestField("overseas_type",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListWafCustomRuleRequest::getOverseasType,
                ListWafCustomRuleRequest::setOverseasType));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListWafGeoIpRuleRequest, ListWafGeoIpRuleResponse> listWafGeoIpRule =
        genForListWafGeoIpRule();

    private static HttpRequestDef<ListWafGeoIpRuleRequest, ListWafGeoIpRuleResponse> genForListWafGeoIpRule() {
        // basic
        HttpRequestDef.Builder<ListWafGeoIpRuleRequest, ListWafGeoIpRuleResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListWafGeoIpRuleRequest.class, ListWafGeoIpRuleResponse.class)
                .withName("ListWafGeoIpRule")
                .withUri("/v2/aad/policies/waf/geoip-rule")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("domain_name",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListWafGeoIpRuleRequest::getDomainName, ListWafGeoIpRuleRequest::setDomainName));
        builder.<Integer>withRequestField("overseas_type",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListWafGeoIpRuleRequest::getOverseasType, ListWafGeoIpRuleRequest::setOverseasType));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListWafQpsRequest, ListWafQpsResponse> listWafQps = genForListWafQps();

    private static HttpRequestDef<ListWafQpsRequest, ListWafQpsResponse> genForListWafQps() {
        // basic
        HttpRequestDef.Builder<ListWafQpsRequest, ListWafQpsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListWafQpsRequest.class, ListWafQpsResponse.class)
                .withName("ListWafQps")
                .withUri("/v2/aad/domains/waf-info/flow/qps")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("domains",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListWafQpsRequest::getDomains, ListWafQpsRequest::setDomains));
        builder.<String>withRequestField("value_type",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListWafQpsRequest::getValueType, ListWafQpsRequest::setValueType));
        builder.<String>withRequestField("start_time",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListWafQpsRequest::getStartTime, ListWafQpsRequest::setStartTime));
        builder.<String>withRequestField("end_time",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListWafQpsRequest::getEndTime, ListWafQpsRequest::setEndTime));
        builder.<String>withRequestField("recent",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListWafQpsRequest::getRecent, ListWafQpsRequest::setRecent));
        builder.<Integer>withRequestField("overseas_type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListWafQpsRequest::getOverseasType, ListWafQpsRequest::setOverseasType));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListWafQpsRequest::getLimit, ListWafQpsRequest::setLimit));
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListWafQpsRequest::getOffset, ListWafQpsRequest::setOffset));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListWafWhiteIpRuleRequest, ListWafWhiteIpRuleResponse> listWafWhiteIpRule =
        genForListWafWhiteIpRule();

    private static HttpRequestDef<ListWafWhiteIpRuleRequest, ListWafWhiteIpRuleResponse> genForListWafWhiteIpRule() {
        // basic
        HttpRequestDef.Builder<ListWafWhiteIpRuleRequest, ListWafWhiteIpRuleResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ListWafWhiteIpRuleRequest.class, ListWafWhiteIpRuleResponse.class)
                .withName("ListWafWhiteIpRule")
                .withUri("/v2/aad/policies/waf/blackwhite-list")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("domain_name",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListWafWhiteIpRuleRequest::getDomainName, ListWafWhiteIpRuleRequest::setDomainName));
        builder.<Integer>withRequestField("overseas_type",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ListWafWhiteIpRuleRequest::getOverseasType,
                ListWafWhiteIpRuleRequest::setOverseasType));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ListWhiteBlackIpRuleRequest, ListWhiteBlackIpRuleResponse> listWhiteBlackIpRule =
        genForListWhiteBlackIpRule();

    private static HttpRequestDef<ListWhiteBlackIpRuleRequest, ListWhiteBlackIpRuleResponse> genForListWhiteBlackIpRule() {
        // basic
        HttpRequestDef.Builder<ListWhiteBlackIpRuleRequest, ListWhiteBlackIpRuleResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ListWhiteBlackIpRuleRequest.class, ListWhiteBlackIpRuleResponse.class)
            .withName("ListWhiteBlackIpRule")
            .withUri("/v2/aad/policies/ddos/blackwhite-list")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("type",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListWhiteBlackIpRuleRequest::getType, ListWhiteBlackIpRuleRequest::setType));
        builder.<String>withRequestField("instance_id",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ListWhiteBlackIpRuleRequest::getInstanceId,
                ListWhiteBlackIpRuleRequest::setInstanceId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowAdvancedAlarmConfigRequest, ShowAdvancedAlarmConfigResponse> showAdvancedAlarmConfig =
        genForShowAdvancedAlarmConfig();

    private static HttpRequestDef<ShowAdvancedAlarmConfigRequest, ShowAdvancedAlarmConfigResponse> genForShowAdvancedAlarmConfig() {
        // basic
        HttpRequestDef.Builder<ShowAdvancedAlarmConfigRequest, ShowAdvancedAlarmConfigResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ShowAdvancedAlarmConfigRequest.class, ShowAdvancedAlarmConfigResponse.class)
            .withName("ShowAdvancedAlarmConfig")
            .withUri("/v3/aad/alarms")
            .withContentType("application/json");

        // requests
        builder.<Integer>withRequestField("offset",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ShowAdvancedAlarmConfigRequest::getOffset,
                ShowAdvancedAlarmConfigRequest::setOffset));
        builder.<Integer>withRequestField("limit",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ShowAdvancedAlarmConfigRequest::getLimit, ShowAdvancedAlarmConfigRequest::setLimit));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowAlarmConfigRequest, ShowAlarmConfigResponse> showAlarmConfig =
        genForShowAlarmConfig();

    private static HttpRequestDef<ShowAlarmConfigRequest, ShowAlarmConfigResponse> genForShowAlarmConfig() {
        // basic
        HttpRequestDef.Builder<ShowAlarmConfigRequest, ShowAlarmConfigResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowAlarmConfigRequest.class, ShowAlarmConfigResponse.class)
                .withName("ShowAlarmConfig")
                .withUri("/v2/aad/alarm")
                .withContentType("application/json");

        // requests

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowDDoSPeakRequest, ShowDDoSPeakResponse> showDDoSPeak = genForShowDDoSPeak();

    private static HttpRequestDef<ShowDDoSPeakRequest, ShowDDoSPeakResponse> genForShowDDoSPeak() {
        // basic
        HttpRequestDef.Builder<ShowDDoSPeakRequest, ShowDDoSPeakResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowDDoSPeakRequest.class, ShowDDoSPeakResponse.class)
                .withName("ShowDDoSPeak")
                .withUri("/v2/aad/instances/{instance_id}/ddos-info/flow/peak")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowDDoSPeakRequest::getInstanceId, ShowDDoSPeakRequest::setInstanceId));
        builder.<String>withRequestField("start_time",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowDDoSPeakRequest::getStartTime, ShowDDoSPeakRequest::setStartTime));
        builder.<String>withRequestField("end_time",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowDDoSPeakRequest::getEndTime, ShowDDoSPeakRequest::setEndTime));
        builder.<String>withRequestField("ip",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowDDoSPeakRequest::getIp, ShowDDoSPeakRequest::setIp));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowDomainCertificateRequest, ShowDomainCertificateResponse> showDomainCertificate =
        genForShowDomainCertificate();

    private static HttpRequestDef<ShowDomainCertificateRequest, ShowDomainCertificateResponse> genForShowDomainCertificate() {
        // basic
        HttpRequestDef.Builder<ShowDomainCertificateRequest, ShowDomainCertificateResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ShowDomainCertificateRequest.class, ShowDomainCertificateResponse.class)
            .withName("ShowDomainCertificate")
            .withUri("/v2/aad/domains/{domain_id}/certificate")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("domain_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowDomainCertificateRequest::getDomainId,
                ShowDomainCertificateRequest::setDomainId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowDomainDetailRequest, ShowDomainDetailResponse> showDomainDetail =
        genForShowDomainDetail();

    private static HttpRequestDef<ShowDomainDetailRequest, ShowDomainDetailResponse> genForShowDomainDetail() {
        // basic
        HttpRequestDef.Builder<ShowDomainDetailRequest, ShowDomainDetailResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowDomainDetailRequest.class, ShowDomainDetailResponse.class)
                .withName("ShowDomainDetail")
                .withUri("/v2/aad/domains/{domain_id}/detail")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("domain_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowDomainDetailRequest::getDomainId, ShowDomainDetailRequest::setDomainId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowDomainNameConfigRequest, ShowDomainNameConfigResponse> showDomainNameConfig =
        genForShowDomainNameConfig();

    private static HttpRequestDef<ShowDomainNameConfigRequest, ShowDomainNameConfigResponse> genForShowDomainNameConfig() {
        // basic
        HttpRequestDef.Builder<ShowDomainNameConfigRequest, ShowDomainNameConfigResponse> builder = HttpRequestDef
            .builder(HttpMethod.GET, ShowDomainNameConfigRequest.class, ShowDomainNameConfigResponse.class)
            .withName("ShowDomainNameConfig")
            .withUri("/v2/aad/domains/{domain_id}/config")
            .withContentType("application/json");

        // requests
        builder.<String>withRequestField("domain_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowDomainNameConfigRequest::getDomainId, ShowDomainNameConfigRequest::setDomainId));
        builder.<ShowDomainNameConfigRequest.TypeEnum>withRequestField("type",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(ShowDomainNameConfigRequest.TypeEnum.class),
            f -> f.withMarshaller(ShowDomainNameConfigRequest::getType, ShowDomainNameConfigRequest::setType));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowFlowBlockRequest, ShowFlowBlockResponse> showFlowBlock =
        genForShowFlowBlock();

    private static HttpRequestDef<ShowFlowBlockRequest, ShowFlowBlockResponse> genForShowFlowBlock() {
        // basic
        HttpRequestDef.Builder<ShowFlowBlockRequest, ShowFlowBlockResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowFlowBlockRequest.class, ShowFlowBlockResponse.class)
                .withName("ShowFlowBlock")
                .withUri("/v2/aad/policies/ddos/flow-block")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowFlowBlockRequest::getInstanceId, ShowFlowBlockRequest::setInstanceId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowInstanceByInstanceIdRequest, ShowInstanceByInstanceIdResponse> showInstanceByInstanceId =
        genForShowInstanceByInstanceId();

    private static HttpRequestDef<ShowInstanceByInstanceIdRequest, ShowInstanceByInstanceIdResponse> genForShowInstanceByInstanceId() {
        // basic
        HttpRequestDef.Builder<ShowInstanceByInstanceIdRequest, ShowInstanceByInstanceIdResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.GET, ShowInstanceByInstanceIdRequest.class, ShowInstanceByInstanceIdResponse.class)
                .withName("ShowInstanceByInstanceId")
                .withUri("/v2/aad/instances/{instance_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowInstanceByInstanceIdRequest::getInstanceId,
                ShowInstanceByInstanceIdRequest::setInstanceId));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowWafPolicyRequest, ShowWafPolicyResponse> showWafPolicy =
        genForShowWafPolicy();

    private static HttpRequestDef<ShowWafPolicyRequest, ShowWafPolicyResponse> genForShowWafPolicy() {
        // basic
        HttpRequestDef.Builder<ShowWafPolicyRequest, ShowWafPolicyResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowWafPolicyRequest.class, ShowWafPolicyResponse.class)
                .withName("ShowWafPolicy")
                .withUri("/v2/aad/policies/waf")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("domain_name",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowWafPolicyRequest::getDomainName, ShowWafPolicyRequest::setDomainName));
        builder.<Integer>withRequestField("overseas_type",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ShowWafPolicyRequest::getOverseasType, ShowWafPolicyRequest::setOverseasType));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<ShowWafQpsRequest, ShowWafQpsResponse> showWafQps = genForShowWafQps();

    private static HttpRequestDef<ShowWafQpsRequest, ShowWafQpsResponse> genForShowWafQps() {
        // basic
        HttpRequestDef.Builder<ShowWafQpsRequest, ShowWafQpsResponse> builder =
            HttpRequestDef.builder(HttpMethod.GET, ShowWafQpsRequest.class, ShowWafQpsResponse.class)
                .withName("ShowWafQps")
                .withUri("/v2/aad/domains/waf-info/flow/request/peak")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("recent",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowWafQpsRequest::getRecent, ShowWafQpsRequest::setRecent));
        builder.<String>withRequestField("domains",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowWafQpsRequest::getDomains, ShowWafQpsRequest::setDomains));
        builder.<String>withRequestField("start_time",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowWafQpsRequest::getStartTime, ShowWafQpsRequest::setStartTime));
        builder.<String>withRequestField("end_time",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(ShowWafQpsRequest::getEndTime, ShowWafQpsRequest::setEndTime));
        builder.<Integer>withRequestField("overseas_type",
            LocationType.Query,
            FieldExistence.NULL_IGNORE,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(ShowWafQpsRequest::getOverseasType, ShowWafQpsRequest::setOverseasType));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdateAdvancedAlarmConfigRequest, UpdateAdvancedAlarmConfigResponse> updateAdvancedAlarmConfig =
        genForUpdateAdvancedAlarmConfig();

    private static HttpRequestDef<UpdateAdvancedAlarmConfigRequest, UpdateAdvancedAlarmConfigResponse> genForUpdateAdvancedAlarmConfig() {
        // basic
        HttpRequestDef.Builder<UpdateAdvancedAlarmConfigRequest, UpdateAdvancedAlarmConfigResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.PUT,
                    UpdateAdvancedAlarmConfigRequest.class,
                    UpdateAdvancedAlarmConfigResponse.class)
                .withName("UpdateAdvancedAlarmConfig")
                .withUri("/v3/aad/alarms/{alarm_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("alarm_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateAdvancedAlarmConfigRequest::getAlarmId,
                UpdateAdvancedAlarmConfigRequest::setAlarmId));
        builder.<UpdateAdvancedAlarmConfigRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpdateAdvancedAlarmConfigRequestBody.class),
            f -> f.withMarshaller(UpdateAdvancedAlarmConfigRequest::getBody,
                UpdateAdvancedAlarmConfigRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdateCnadAdvancedAlarmConfigRequest, UpdateCnadAdvancedAlarmConfigResponse> updateCnadAdvancedAlarmConfig =
        genForUpdateCnadAdvancedAlarmConfig();

    private static HttpRequestDef<UpdateCnadAdvancedAlarmConfigRequest, UpdateCnadAdvancedAlarmConfigResponse> genForUpdateCnadAdvancedAlarmConfig() {
        // basic
        HttpRequestDef.Builder<UpdateCnadAdvancedAlarmConfigRequest, UpdateCnadAdvancedAlarmConfigResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.PUT,
                    UpdateCnadAdvancedAlarmConfigRequest.class,
                    UpdateCnadAdvancedAlarmConfigResponse.class)
                .withName("UpdateCnadAdvancedAlarmConfig")
                .withUri("/v2/cnad/alarms/{alarm_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("alarm_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateCnadAdvancedAlarmConfigRequest::getAlarmId,
                UpdateCnadAdvancedAlarmConfigRequest::setAlarmId));
        builder.<UpdateAdvancedAlarmConfigRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpdateAdvancedAlarmConfigRequestBody.class),
            f -> f.withMarshaller(UpdateCnadAdvancedAlarmConfigRequest::getBody,
                UpdateCnadAdvancedAlarmConfigRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdateDomainConfigRequest, UpdateDomainConfigResponse> updateDomainConfig =
        genForUpdateDomainConfig();

    private static HttpRequestDef<UpdateDomainConfigRequest, UpdateDomainConfigResponse> genForUpdateDomainConfig() {
        // basic
        HttpRequestDef.Builder<UpdateDomainConfigRequest, UpdateDomainConfigResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, UpdateDomainConfigRequest.class, UpdateDomainConfigResponse.class)
                .withName("UpdateDomainConfig")
                .withUri("/v2/aad/domains/{domain_id}/config")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("domain_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateDomainConfigRequest::getDomainId, UpdateDomainConfigRequest::setDomainId));
        builder.<UpdateDomainConfigRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpdateDomainConfigRequestBody.class),
            f -> f.withMarshaller(UpdateDomainConfigRequest::getBody, UpdateDomainConfigRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdateForwardRuleRequest, UpdateForwardRuleResponse> updateForwardRule =
        genForUpdateForwardRule();

    private static HttpRequestDef<UpdateForwardRuleRequest, UpdateForwardRuleResponse> genForUpdateForwardRule() {
        // basic
        HttpRequestDef.Builder<UpdateForwardRuleRequest, UpdateForwardRuleResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, UpdateForwardRuleRequest.class, UpdateForwardRuleResponse.class)
                .withName("UpdateForwardRule")
                .withUri("/v2/aad/forward-rules/{instance_id}/{ip}/{rule_id}")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateForwardRuleRequest::getInstanceId, UpdateForwardRuleRequest::setInstanceId));
        builder.<String>withRequestField("rule_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateForwardRuleRequest::getRuleId, UpdateForwardRuleRequest::setRuleId));
        builder.<String>withRequestField("ip",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateForwardRuleRequest::getIp, UpdateForwardRuleRequest::setIp));
        builder.<UpdateForwardRuleRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpdateForwardRuleRequestBody.class),
            f -> f.withMarshaller(UpdateForwardRuleRequest::getBody, UpdateForwardRuleRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpdateFrequencyControlRuleRequest, UpdateFrequencyControlRuleResponse> updateFrequencyControlRule =
        genForUpdateFrequencyControlRule();

    private static HttpRequestDef<UpdateFrequencyControlRuleRequest, UpdateFrequencyControlRuleResponse> genForUpdateFrequencyControlRule() {
        // basic
        HttpRequestDef.Builder<UpdateFrequencyControlRuleRequest, UpdateFrequencyControlRuleResponse> builder =
            HttpRequestDef
                .builder(HttpMethod.PUT,
                    UpdateFrequencyControlRuleRequest.class,
                    UpdateFrequencyControlRuleResponse.class)
                .withName("UpdateFrequencyControlRule")
                .withUri("/v2/aad/policies/{policy_id}/waf/frequency-control-rule")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("policy_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateFrequencyControlRuleRequest::getPolicyId,
                UpdateFrequencyControlRuleRequest::setPolicyId));
        builder.<String>withRequestField("domain_name",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateFrequencyControlRuleRequest::getDomainName,
                UpdateFrequencyControlRuleRequest::setDomainName));
        builder.<Integer>withRequestField("overseas_type",
            LocationType.Query,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(Integer.class),
            f -> f.withMarshaller(UpdateFrequencyControlRuleRequest::getOverseasType,
                UpdateFrequencyControlRuleRequest::setOverseasType));
        builder.<UpdateFrequencyControlRuleRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpdateFrequencyControlRuleRequestBody.class),
            f -> f.withMarshaller(UpdateFrequencyControlRuleRequest::getBody,
                UpdateFrequencyControlRuleRequest::setBody));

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
                .withUri("/v2/aad/instances/{instance_id}/name")
                .withContentType("application/json");

        // requests
        builder.<String>withRequestField("instance_id",
            LocationType.Path,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(String.class),
            f -> f.withMarshaller(UpdateInstanceNameRequest::getInstanceId, UpdateInstanceNameRequest::setInstanceId));
        builder.<UpdateInstanceNameRequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpdateInstanceNameRequestBody.class),
            f -> f.withMarshaller(UpdateInstanceNameRequest::getBody, UpdateInstanceNameRequest::setBody));

        // response

        return builder.build();
    }

    public static final HttpRequestDef<UpgradeInstanceSpecRequest, UpgradeInstanceSpecResponse> upgradeInstanceSpec =
        genForUpgradeInstanceSpec();

    private static HttpRequestDef<UpgradeInstanceSpecRequest, UpgradeInstanceSpecResponse> genForUpgradeInstanceSpec() {
        // basic
        HttpRequestDef.Builder<UpgradeInstanceSpecRequest, UpgradeInstanceSpecResponse> builder =
            HttpRequestDef.builder(HttpMethod.PUT, UpgradeInstanceSpecRequest.class, UpgradeInstanceSpecResponse.class)
                .withName("UpgradeInstanceSpec")
                .withUri("/v2/aad/instance")
                .withContentType("application/json");

        // requests
        builder.<UpgradeInstanceSpecV2RequestBody>withRequestField("body",
            LocationType.Body,
            FieldExistence.NON_NULL_NON_EMPTY,
            TypeCasts.uncheckedConversion(UpgradeInstanceSpecV2RequestBody.class),
            f -> f.withMarshaller(UpgradeInstanceSpecRequest::getBody, UpgradeInstanceSpecRequest::setBody));

        // response

        return builder.build();
    }

}
