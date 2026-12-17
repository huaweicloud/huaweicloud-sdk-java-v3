package com.huaweicloud.sdk.aad.v2;

import com.huaweicloud.sdk.aad.v2.model.AddFrequencyControlRuleRequest;
import com.huaweicloud.sdk.aad.v2.model.AddFrequencyControlRuleResponse;
import com.huaweicloud.sdk.aad.v2.model.AddWafWhiteIpRuleRequest;
import com.huaweicloud.sdk.aad.v2.model.AddWafWhiteIpRuleResponse;
import com.huaweicloud.sdk.aad.v2.model.BatchDeleteAdvancedAlarmConfigRequest;
import com.huaweicloud.sdk.aad.v2.model.BatchDeleteAdvancedAlarmConfigResponse;
import com.huaweicloud.sdk.aad.v2.model.BatchDeleteCnadAdvancedAlarmConfigRequest;
import com.huaweicloud.sdk.aad.v2.model.BatchDeleteCnadAdvancedAlarmConfigResponse;
import com.huaweicloud.sdk.aad.v2.model.CreateAdvancedAlarmConfigRequest;
import com.huaweicloud.sdk.aad.v2.model.CreateAdvancedAlarmConfigResponse;
import com.huaweicloud.sdk.aad.v2.model.CreateCnadAdvancedAlarmConfigRequest;
import com.huaweicloud.sdk.aad.v2.model.CreateCnadAdvancedAlarmConfigResponse;
import com.huaweicloud.sdk.aad.v2.model.CreateDomainRequest;
import com.huaweicloud.sdk.aad.v2.model.CreateDomainResponse;
import com.huaweicloud.sdk.aad.v2.model.CreateInstanceRequest;
import com.huaweicloud.sdk.aad.v2.model.CreateInstanceResponse;
import com.huaweicloud.sdk.aad.v2.model.DeleteDomainRequest;
import com.huaweicloud.sdk.aad.v2.model.DeleteDomainResponse;
import com.huaweicloud.sdk.aad.v2.model.DeleteFrequencyControlRuleRequest;
import com.huaweicloud.sdk.aad.v2.model.DeleteFrequencyControlRuleResponse;
import com.huaweicloud.sdk.aad.v2.model.DeleteWafWhiteIpRuleRequest;
import com.huaweicloud.sdk.aad.v2.model.DeleteWafWhiteIpRuleResponse;
import com.huaweicloud.sdk.aad.v2.model.ListDDoSAttackEventRequest;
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
import com.huaweicloud.sdk.aad.v2.model.UpdateAdvancedAlarmConfigResponse;
import com.huaweicloud.sdk.aad.v2.model.UpdateCnadAdvancedAlarmConfigRequest;
import com.huaweicloud.sdk.aad.v2.model.UpdateCnadAdvancedAlarmConfigResponse;
import com.huaweicloud.sdk.aad.v2.model.UpdateDomainConfigRequest;
import com.huaweicloud.sdk.aad.v2.model.UpdateDomainConfigResponse;
import com.huaweicloud.sdk.aad.v2.model.UpdateForwardRuleRequest;
import com.huaweicloud.sdk.aad.v2.model.UpdateForwardRuleResponse;
import com.huaweicloud.sdk.aad.v2.model.UpdateFrequencyControlRuleRequest;
import com.huaweicloud.sdk.aad.v2.model.UpdateFrequencyControlRuleResponse;
import com.huaweicloud.sdk.aad.v2.model.UpdateInstanceNameRequest;
import com.huaweicloud.sdk.aad.v2.model.UpdateInstanceNameResponse;
import com.huaweicloud.sdk.aad.v2.model.UpgradeInstanceSpecRequest;
import com.huaweicloud.sdk.aad.v2.model.UpgradeInstanceSpecResponse;
import com.huaweicloud.sdk.core.ClientBuilder;
import com.huaweicloud.sdk.core.HcClient;
import com.huaweicloud.sdk.core.invoker.SyncInvoker;

public class AadClient {

    protected HcClient hcClient;

    public AadClient(HcClient hcClient) {
        this.hcClient = hcClient;
    }

    public static ClientBuilder<AadClient> newBuilder() {
        ClientBuilder<AadClient> clientBuilder = new ClientBuilder<>(AadClient::new, "GlobalCredentials");
        return clientBuilder;
    }

    /**
     * 添加频率控制规则
     *
     * 添加频率控制规则。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AddFrequencyControlRuleRequest 请求对象
     * @return AddFrequencyControlRuleResponse
     */
    public AddFrequencyControlRuleResponse addFrequencyControlRule(AddFrequencyControlRuleRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.addFrequencyControlRule);
    }

    /**
     * 添加频率控制规则
     *
     * 添加频率控制规则。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AddFrequencyControlRuleRequest 请求对象
     * @return SyncInvoker<AddFrequencyControlRuleRequest, AddFrequencyControlRuleResponse>
     */
    public SyncInvoker<AddFrequencyControlRuleRequest, AddFrequencyControlRuleResponse> addFrequencyControlRuleInvoker(
        AddFrequencyControlRuleRequest request) {
        return new SyncInvoker<>(request, AadMeta.addFrequencyControlRule, hcClient);
    }

    /**
     * 防护策略web-cc黑白名单-创建黑白名单规则
     *
     * 防护策略web-cc黑白名单-创建黑白名单规则
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AddWafWhiteIpRuleRequest 请求对象
     * @return AddWafWhiteIpRuleResponse
     */
    public AddWafWhiteIpRuleResponse addWafWhiteIpRule(AddWafWhiteIpRuleRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.addWafWhiteIpRule);
    }

    /**
     * 防护策略web-cc黑白名单-创建黑白名单规则
     *
     * 防护策略web-cc黑白名单-创建黑白名单规则
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request AddWafWhiteIpRuleRequest 请求对象
     * @return SyncInvoker<AddWafWhiteIpRuleRequest, AddWafWhiteIpRuleResponse>
     */
    public SyncInvoker<AddWafWhiteIpRuleRequest, AddWafWhiteIpRuleResponse> addWafWhiteIpRuleInvoker(
        AddWafWhiteIpRuleRequest request) {
        return new SyncInvoker<>(request, AadMeta.addWafWhiteIpRule, hcClient);
    }

    /**
     * 批量删除高级告警通知配置
     *
     * 批量删除高级告警通知配置。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchDeleteAdvancedAlarmConfigRequest 请求对象
     * @return BatchDeleteAdvancedAlarmConfigResponse
     */
    public BatchDeleteAdvancedAlarmConfigResponse batchDeleteAdvancedAlarmConfig(
        BatchDeleteAdvancedAlarmConfigRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.batchDeleteAdvancedAlarmConfig);
    }

    /**
     * 批量删除高级告警通知配置
     *
     * 批量删除高级告警通知配置。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchDeleteAdvancedAlarmConfigRequest 请求对象
     * @return SyncInvoker<BatchDeleteAdvancedAlarmConfigRequest, BatchDeleteAdvancedAlarmConfigResponse>
     */
    public SyncInvoker<BatchDeleteAdvancedAlarmConfigRequest, BatchDeleteAdvancedAlarmConfigResponse> batchDeleteAdvancedAlarmConfigInvoker(
        BatchDeleteAdvancedAlarmConfigRequest request) {
        return new SyncInvoker<>(request, AadMeta.batchDeleteAdvancedAlarmConfig, hcClient);
    }

    /**
     * 批量删除高级高警配置
     *
     * 批量删除高级高警配置。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchDeleteCnadAdvancedAlarmConfigRequest 请求对象
     * @return BatchDeleteCnadAdvancedAlarmConfigResponse
     */
    public BatchDeleteCnadAdvancedAlarmConfigResponse batchDeleteCnadAdvancedAlarmConfig(
        BatchDeleteCnadAdvancedAlarmConfigRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.batchDeleteCnadAdvancedAlarmConfig);
    }

    /**
     * 批量删除高级高警配置
     *
     * 批量删除高级高警配置。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request BatchDeleteCnadAdvancedAlarmConfigRequest 请求对象
     * @return SyncInvoker<BatchDeleteCnadAdvancedAlarmConfigRequest, BatchDeleteCnadAdvancedAlarmConfigResponse>
     */
    public SyncInvoker<BatchDeleteCnadAdvancedAlarmConfigRequest, BatchDeleteCnadAdvancedAlarmConfigResponse> batchDeleteCnadAdvancedAlarmConfigInvoker(
        BatchDeleteCnadAdvancedAlarmConfigRequest request) {
        return new SyncInvoker<>(request, AadMeta.batchDeleteCnadAdvancedAlarmConfig, hcClient);
    }

    /**
     * 创建高级告警通知配置
     *
     * 创建高级告警通知配置。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateAdvancedAlarmConfigRequest 请求对象
     * @return CreateAdvancedAlarmConfigResponse
     */
    public CreateAdvancedAlarmConfigResponse createAdvancedAlarmConfig(CreateAdvancedAlarmConfigRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.createAdvancedAlarmConfig);
    }

    /**
     * 创建高级告警通知配置
     *
     * 创建高级告警通知配置。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateAdvancedAlarmConfigRequest 请求对象
     * @return SyncInvoker<CreateAdvancedAlarmConfigRequest, CreateAdvancedAlarmConfigResponse>
     */
    public SyncInvoker<CreateAdvancedAlarmConfigRequest, CreateAdvancedAlarmConfigResponse> createAdvancedAlarmConfigInvoker(
        CreateAdvancedAlarmConfigRequest request) {
        return new SyncInvoker<>(request, AadMeta.createAdvancedAlarmConfig, hcClient);
    }

    /**
     * 设置高级告警配置
     *
     * 设置告警配置。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateCnadAdvancedAlarmConfigRequest 请求对象
     * @return CreateCnadAdvancedAlarmConfigResponse
     */
    public CreateCnadAdvancedAlarmConfigResponse createCnadAdvancedAlarmConfig(
        CreateCnadAdvancedAlarmConfigRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.createCnadAdvancedAlarmConfig);
    }

    /**
     * 设置高级告警配置
     *
     * 设置告警配置。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateCnadAdvancedAlarmConfigRequest 请求对象
     * @return SyncInvoker<CreateCnadAdvancedAlarmConfigRequest, CreateCnadAdvancedAlarmConfigResponse>
     */
    public SyncInvoker<CreateCnadAdvancedAlarmConfigRequest, CreateCnadAdvancedAlarmConfigResponse> createCnadAdvancedAlarmConfigInvoker(
        CreateCnadAdvancedAlarmConfigRequest request) {
        return new SyncInvoker<>(request, AadMeta.createCnadAdvancedAlarmConfig, hcClient);
    }

    /**
     * 创建防护域名
     *
     * 创建防护域名
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateDomainRequest 请求对象
     * @return CreateDomainResponse
     */
    public CreateDomainResponse createDomain(CreateDomainRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.createDomain);
    }

    /**
     * 创建防护域名
     *
     * 创建防护域名
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateDomainRequest 请求对象
     * @return SyncInvoker<CreateDomainRequest, CreateDomainResponse>
     */
    public SyncInvoker<CreateDomainRequest, CreateDomainResponse> createDomainInvoker(CreateDomainRequest request) {
        return new SyncInvoker<>(request, AadMeta.createDomain, hcClient);
    }

    /**
     * 创建实例
     *
     * 创建实例
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateInstanceRequest 请求对象
     * @return CreateInstanceResponse
     */
    public CreateInstanceResponse createInstance(CreateInstanceRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.createInstance);
    }

    /**
     * 创建实例
     *
     * 创建实例
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request CreateInstanceRequest 请求对象
     * @return SyncInvoker<CreateInstanceRequest, CreateInstanceResponse>
     */
    public SyncInvoker<CreateInstanceRequest, CreateInstanceResponse> createInstanceInvoker(
        CreateInstanceRequest request) {
        return new SyncInvoker<>(request, AadMeta.createInstance, hcClient);
    }

    /**
     * 删除防护域名
     *
     * 删除防护域名
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteDomainRequest 请求对象
     * @return DeleteDomainResponse
     */
    public DeleteDomainResponse deleteDomain(DeleteDomainRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.deleteDomain);
    }

    /**
     * 删除防护域名
     *
     * 删除防护域名
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteDomainRequest 请求对象
     * @return SyncInvoker<DeleteDomainRequest, DeleteDomainResponse>
     */
    public SyncInvoker<DeleteDomainRequest, DeleteDomainResponse> deleteDomainInvoker(DeleteDomainRequest request) {
        return new SyncInvoker<>(request, AadMeta.deleteDomain, hcClient);
    }

    /**
     * 删除频率控制规则
     *
     * 删除频率控制规则。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteFrequencyControlRuleRequest 请求对象
     * @return DeleteFrequencyControlRuleResponse
     */
    public DeleteFrequencyControlRuleResponse deleteFrequencyControlRule(DeleteFrequencyControlRuleRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.deleteFrequencyControlRule);
    }

    /**
     * 删除频率控制规则
     *
     * 删除频率控制规则。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteFrequencyControlRuleRequest 请求对象
     * @return SyncInvoker<DeleteFrequencyControlRuleRequest, DeleteFrequencyControlRuleResponse>
     */
    public SyncInvoker<DeleteFrequencyControlRuleRequest, DeleteFrequencyControlRuleResponse> deleteFrequencyControlRuleInvoker(
        DeleteFrequencyControlRuleRequest request) {
        return new SyncInvoker<>(request, AadMeta.deleteFrequencyControlRule, hcClient);
    }

    /**
     * 防护策略web-cc黑白名单-删除黑白名单规则
     *
     * 防护策略web-cc黑白名单-删除黑白名单规则
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteWafWhiteIpRuleRequest 请求对象
     * @return DeleteWafWhiteIpRuleResponse
     */
    public DeleteWafWhiteIpRuleResponse deleteWafWhiteIpRule(DeleteWafWhiteIpRuleRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.deleteWafWhiteIpRule);
    }

    /**
     * 防护策略web-cc黑白名单-删除黑白名单规则
     *
     * 防护策略web-cc黑白名单-删除黑白名单规则
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request DeleteWafWhiteIpRuleRequest 请求对象
     * @return SyncInvoker<DeleteWafWhiteIpRuleRequest, DeleteWafWhiteIpRuleResponse>
     */
    public SyncInvoker<DeleteWafWhiteIpRuleRequest, DeleteWafWhiteIpRuleResponse> deleteWafWhiteIpRuleInvoker(
        DeleteWafWhiteIpRuleRequest request) {
        return new SyncInvoker<>(request, AadMeta.deleteWafWhiteIpRule, hcClient);
    }

    /**
     * 查询DDoS攻击事件列表
     *
     * 查询DDoS攻击事件列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDDoSAttackEventRequest 请求对象
     * @return ListDDoSAttackEventResponse
     */
    public ListDDoSAttackEventResponse listDDoSAttackEvent(ListDDoSAttackEventRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.listDDoSAttackEvent);
    }

    /**
     * 查询DDoS攻击事件列表
     *
     * 查询DDoS攻击事件列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDDoSAttackEventRequest 请求对象
     * @return SyncInvoker<ListDDoSAttackEventRequest, ListDDoSAttackEventResponse>
     */
    public SyncInvoker<ListDDoSAttackEventRequest, ListDDoSAttackEventResponse> listDDoSAttackEventInvoker(
        ListDDoSAttackEventRequest request) {
        return new SyncInvoker<>(request, AadMeta.listDDoSAttackEvent, hcClient);
    }

    /**
     * 黑洞事件列表
     *
     * 黑洞事件列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDDoSBlackHoleEventRequest 请求对象
     * @return ListDDoSBlackHoleEventResponse
     */
    public ListDDoSBlackHoleEventResponse listDDoSBlackHoleEvent(ListDDoSBlackHoleEventRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.listDDoSBlackHoleEvent);
    }

    /**
     * 黑洞事件列表
     *
     * 黑洞事件列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDDoSBlackHoleEventRequest 请求对象
     * @return SyncInvoker<ListDDoSBlackHoleEventRequest, ListDDoSBlackHoleEventResponse>
     */
    public SyncInvoker<ListDDoSBlackHoleEventRequest, ListDDoSBlackHoleEventResponse> listDDoSBlackHoleEventInvoker(
        ListDDoSBlackHoleEventRequest request) {
        return new SyncInvoker<>(request, AadMeta.listDDoSBlackHoleEvent, hcClient);
    }

    /**
     * 查询新建连接数和并发连接数
     *
     * 查询新建连接数和并发连接数
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDDoSConnectionNumberRequest 请求对象
     * @return ListDDoSConnectionNumberResponse
     */
    public ListDDoSConnectionNumberResponse listDDoSConnectionNumber(ListDDoSConnectionNumberRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.listDDoSConnectionNumber);
    }

    /**
     * 查询新建连接数和并发连接数
     *
     * 查询新建连接数和并发连接数
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDDoSConnectionNumberRequest 请求对象
     * @return SyncInvoker<ListDDoSConnectionNumberRequest, ListDDoSConnectionNumberResponse>
     */
    public SyncInvoker<ListDDoSConnectionNumberRequest, ListDDoSConnectionNumberResponse> listDDoSConnectionNumberInvoker(
        ListDDoSConnectionNumberRequest request) {
        return new SyncInvoker<>(request, AadMeta.listDDoSConnectionNumber, hcClient);
    }

    /**
     * 查询DDoS攻击防护BPS/PPS流量
     *
     * 查询DDoS攻击防护BPS/PPS流量
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDDoSFlowRequest 请求对象
     * @return ListDDoSFlowResponse
     */
    public ListDDoSFlowResponse listDDoSFlow(ListDDoSFlowRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.listDDoSFlow);
    }

    /**
     * 查询DDoS攻击防护BPS/PPS流量
     *
     * 查询DDoS攻击防护BPS/PPS流量
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListDDoSFlowRequest 请求对象
     * @return SyncInvoker<ListDDoSFlowRequest, ListDDoSFlowResponse>
     */
    public SyncInvoker<ListDDoSFlowRequest, ListDDoSFlowResponse> listDDoSFlowInvoker(ListDDoSFlowRequest request) {
        return new SyncInvoker<>(request, AadMeta.listDDoSFlow, hcClient);
    }

    /**
     * 查询频率控制规则列表
     *
     * 查询频率控制规则列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListFrequencyControlRuleRequest 请求对象
     * @return ListFrequencyControlRuleResponse
     */
    public ListFrequencyControlRuleResponse listFrequencyControlRule(ListFrequencyControlRuleRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.listFrequencyControlRule);
    }

    /**
     * 查询频率控制规则列表
     *
     * 查询频率控制规则列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListFrequencyControlRuleRequest 请求对象
     * @return SyncInvoker<ListFrequencyControlRuleRequest, ListFrequencyControlRuleResponse>
     */
    public SyncInvoker<ListFrequencyControlRuleRequest, ListFrequencyControlRuleResponse> listFrequencyControlRuleInvoker(
        ListFrequencyControlRuleRequest request) {
        return new SyncInvoker<>(request, AadMeta.listFrequencyControlRule, hcClient);
    }

    /**
     * 查询控制台WAF全局配置
     *
     * 查询控制台WAF全局配置
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListGlobalConfigRequest 请求对象
     * @return ListGlobalConfigResponse
     */
    public ListGlobalConfigResponse listGlobalConfig(ListGlobalConfigRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.listGlobalConfig);
    }

    /**
     * 查询控制台WAF全局配置
     *
     * 查询控制台WAF全局配置
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListGlobalConfigRequest 请求对象
     * @return SyncInvoker<ListGlobalConfigRequest, ListGlobalConfigResponse>
     */
    public SyncInvoker<ListGlobalConfigRequest, ListGlobalConfigResponse> listGlobalConfigInvoker(
        ListGlobalConfigRequest request) {
        return new SyncInvoker<>(request, AadMeta.listGlobalConfig, hcClient);
    }

    /**
     * 查询实例关联的域名信息
     *
     * 查询实例关联的域名信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListInstanceDomainsRequest 请求对象
     * @return ListInstanceDomainsResponse
     */
    public ListInstanceDomainsResponse listInstanceDomains(ListInstanceDomainsRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.listInstanceDomains);
    }

    /**
     * 查询实例关联的域名信息
     *
     * 查询实例关联的域名信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListInstanceDomainsRequest 请求对象
     * @return SyncInvoker<ListInstanceDomainsRequest, ListInstanceDomainsResponse>
     */
    public SyncInvoker<ListInstanceDomainsRequest, ListInstanceDomainsResponse> listInstanceDomainsInvoker(
        ListInstanceDomainsRequest request) {
        return new SyncInvoker<>(request, AadMeta.listInstanceDomains, hcClient);
    }

    /**
     * 查询回源ip列表
     *
     * 查询回源ip列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSourceIpRequest 请求对象
     * @return ListSourceIpResponse
     */
    public ListSourceIpResponse listSourceIp(ListSourceIpRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.listSourceIp);
    }

    /**
     * 查询回源ip列表
     *
     * 查询回源ip列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListSourceIpRequest 请求对象
     * @return SyncInvoker<ListSourceIpRequest, ListSourceIpResponse>
     */
    public SyncInvoker<ListSourceIpRequest, ListSourceIpResponse> listSourceIpInvoker(ListSourceIpRequest request) {
        return new SyncInvoker<>(request, AadMeta.listSourceIp, hcClient);
    }

    /**
     * 查询攻击事件列表
     *
     * 查询攻击事件列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListWafAttackEventRequest 请求对象
     * @return ListWafAttackEventResponse
     */
    public ListWafAttackEventResponse listWafAttackEvent(ListWafAttackEventRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.listWafAttackEvent);
    }

    /**
     * 查询攻击事件列表
     *
     * 查询攻击事件列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListWafAttackEventRequest 请求对象
     * @return SyncInvoker<ListWafAttackEventRequest, ListWafAttackEventResponse>
     */
    public SyncInvoker<ListWafAttackEventRequest, ListWafAttackEventResponse> listWafAttackEventInvoker(
        ListWafAttackEventRequest request) {
        return new SyncInvoker<>(request, AadMeta.listWafAttackEvent, hcClient);
    }

    /**
     * 带宽曲线
     *
     * 带宽曲线
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListWafBandwidthRequest 请求对象
     * @return ListWafBandwidthResponse
     */
    public ListWafBandwidthResponse listWafBandwidth(ListWafBandwidthRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.listWafBandwidth);
    }

    /**
     * 带宽曲线
     *
     * 带宽曲线
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListWafBandwidthRequest 请求对象
     * @return SyncInvoker<ListWafBandwidthRequest, ListWafBandwidthResponse>
     */
    public SyncInvoker<ListWafBandwidthRequest, ListWafBandwidthResponse> listWafBandwidthInvoker(
        ListWafBandwidthRequest request) {
        return new SyncInvoker<>(request, AadMeta.listWafBandwidth, hcClient);
    }

    /**
     * 查询精准防护规则
     *
     * 查询精准防护规则
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListWafCustomRuleRequest 请求对象
     * @return ListWafCustomRuleResponse
     */
    public ListWafCustomRuleResponse listWafCustomRule(ListWafCustomRuleRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.listWafCustomRule);
    }

    /**
     * 查询精准防护规则
     *
     * 查询精准防护规则
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListWafCustomRuleRequest 请求对象
     * @return SyncInvoker<ListWafCustomRuleRequest, ListWafCustomRuleResponse>
     */
    public SyncInvoker<ListWafCustomRuleRequest, ListWafCustomRuleResponse> listWafCustomRuleInvoker(
        ListWafCustomRuleRequest request) {
        return new SyncInvoker<>(request, AadMeta.listWafCustomRule, hcClient);
    }

    /**
     * 查询区域封禁规则
     *
     * 查询区域封禁规则
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListWafGeoIpRuleRequest 请求对象
     * @return ListWafGeoIpRuleResponse
     */
    public ListWafGeoIpRuleResponse listWafGeoIpRule(ListWafGeoIpRuleRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.listWafGeoIpRule);
    }

    /**
     * 查询区域封禁规则
     *
     * 查询区域封禁规则
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListWafGeoIpRuleRequest 请求对象
     * @return SyncInvoker<ListWafGeoIpRuleRequest, ListWafGeoIpRuleResponse>
     */
    public SyncInvoker<ListWafGeoIpRuleRequest, ListWafGeoIpRuleResponse> listWafGeoIpRuleInvoker(
        ListWafGeoIpRuleRequest request) {
        return new SyncInvoker<>(request, AadMeta.listWafGeoIpRule, hcClient);
    }

    /**
     * 查询请求QPS
     *
     * 查询请求QPS
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListWafQpsRequest 请求对象
     * @return ListWafQpsResponse
     */
    public ListWafQpsResponse listWafQps(ListWafQpsRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.listWafQps);
    }

    /**
     * 查询请求QPS
     *
     * 查询请求QPS
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListWafQpsRequest 请求对象
     * @return SyncInvoker<ListWafQpsRequest, ListWafQpsResponse>
     */
    public SyncInvoker<ListWafQpsRequest, ListWafQpsResponse> listWafQpsInvoker(ListWafQpsRequest request) {
        return new SyncInvoker<>(request, AadMeta.listWafQps, hcClient);
    }

    /**
     * 防护策略web-cc黑白名单-查询黑白名单规则
     *
     * 防护策略web-cc黑白名单-查询黑白名单规则
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListWafWhiteIpRuleRequest 请求对象
     * @return ListWafWhiteIpRuleResponse
     */
    public ListWafWhiteIpRuleResponse listWafWhiteIpRule(ListWafWhiteIpRuleRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.listWafWhiteIpRule);
    }

    /**
     * 防护策略web-cc黑白名单-查询黑白名单规则
     *
     * 防护策略web-cc黑白名单-查询黑白名单规则
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListWafWhiteIpRuleRequest 请求对象
     * @return SyncInvoker<ListWafWhiteIpRuleRequest, ListWafWhiteIpRuleResponse>
     */
    public SyncInvoker<ListWafWhiteIpRuleRequest, ListWafWhiteIpRuleResponse> listWafWhiteIpRuleInvoker(
        ListWafWhiteIpRuleRequest request) {
        return new SyncInvoker<>(request, AadMeta.listWafWhiteIpRule, hcClient);
    }

    /**
     * 查询DDoS攻击防护的黑白名单列表
     *
     * 查询DDoS攻击防护的黑白名单列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListWhiteBlackIpRuleRequest 请求对象
     * @return ListWhiteBlackIpRuleResponse
     */
    public ListWhiteBlackIpRuleResponse listWhiteBlackIpRule(ListWhiteBlackIpRuleRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.listWhiteBlackIpRule);
    }

    /**
     * 查询DDoS攻击防护的黑白名单列表
     *
     * 查询DDoS攻击防护的黑白名单列表
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ListWhiteBlackIpRuleRequest 请求对象
     * @return SyncInvoker<ListWhiteBlackIpRuleRequest, ListWhiteBlackIpRuleResponse>
     */
    public SyncInvoker<ListWhiteBlackIpRuleRequest, ListWhiteBlackIpRuleResponse> listWhiteBlackIpRuleInvoker(
        ListWhiteBlackIpRuleRequest request) {
        return new SyncInvoker<>(request, AadMeta.listWhiteBlackIpRule, hcClient);
    }

    /**
     * 查询高级告警通知配置
     *
     * 查询高级告警通知配置。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowAdvancedAlarmConfigRequest 请求对象
     * @return ShowAdvancedAlarmConfigResponse
     */
    public ShowAdvancedAlarmConfigResponse showAdvancedAlarmConfig(ShowAdvancedAlarmConfigRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.showAdvancedAlarmConfig);
    }

    /**
     * 查询高级告警通知配置
     *
     * 查询高级告警通知配置。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowAdvancedAlarmConfigRequest 请求对象
     * @return SyncInvoker<ShowAdvancedAlarmConfigRequest, ShowAdvancedAlarmConfigResponse>
     */
    public SyncInvoker<ShowAdvancedAlarmConfigRequest, ShowAdvancedAlarmConfigResponse> showAdvancedAlarmConfigInvoker(
        ShowAdvancedAlarmConfigRequest request) {
        return new SyncInvoker<>(request, AadMeta.showAdvancedAlarmConfig, hcClient);
    }

    /**
     * 查询告警设置
     *
     * 查询告警设置
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowAlarmConfigRequest 请求对象
     * @return ShowAlarmConfigResponse
     */
    public ShowAlarmConfigResponse showAlarmConfig(ShowAlarmConfigRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.showAlarmConfig);
    }

    /**
     * 查询告警设置
     *
     * 查询告警设置
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowAlarmConfigRequest 请求对象
     * @return SyncInvoker<ShowAlarmConfigRequest, ShowAlarmConfigResponse>
     */
    public SyncInvoker<ShowAlarmConfigRequest, ShowAlarmConfigResponse> showAlarmConfigInvoker(
        ShowAlarmConfigRequest request) {
        return new SyncInvoker<>(request, AadMeta.showAlarmConfig, hcClient);
    }

    /**
     * 查询高防入流量峰值、攻击流量峰值、DDoS攻击次数
     *
     * 查询高防入流量峰值、攻击流量峰值、DDoS攻击次数
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowDDoSPeakRequest 请求对象
     * @return ShowDDoSPeakResponse
     */
    public ShowDDoSPeakResponse showDDoSPeak(ShowDDoSPeakRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.showDDoSPeak);
    }

    /**
     * 查询高防入流量峰值、攻击流量峰值、DDoS攻击次数
     *
     * 查询高防入流量峰值、攻击流量峰值、DDoS攻击次数
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowDDoSPeakRequest 请求对象
     * @return SyncInvoker<ShowDDoSPeakRequest, ShowDDoSPeakResponse>
     */
    public SyncInvoker<ShowDDoSPeakRequest, ShowDDoSPeakResponse> showDDoSPeakInvoker(ShowDDoSPeakRequest request) {
        return new SyncInvoker<>(request, AadMeta.showDDoSPeak, hcClient);
    }

    /**
     * 查询域名关联的证书信息
     *
     * 查询域名关联的证书信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowDomainCertificateRequest 请求对象
     * @return ShowDomainCertificateResponse
     */
    public ShowDomainCertificateResponse showDomainCertificate(ShowDomainCertificateRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.showDomainCertificate);
    }

    /**
     * 查询域名关联的证书信息
     *
     * 查询域名关联的证书信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowDomainCertificateRequest 请求对象
     * @return SyncInvoker<ShowDomainCertificateRequest, ShowDomainCertificateResponse>
     */
    public SyncInvoker<ShowDomainCertificateRequest, ShowDomainCertificateResponse> showDomainCertificateInvoker(
        ShowDomainCertificateRequest request) {
        return new SyncInvoker<>(request, AadMeta.showDomainCertificate, hcClient);
    }

    /**
     * 查询域名详情
     *
     * 查询域名详情
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowDomainDetailRequest 请求对象
     * @return ShowDomainDetailResponse
     */
    public ShowDomainDetailResponse showDomainDetail(ShowDomainDetailRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.showDomainDetail);
    }

    /**
     * 查询域名详情
     *
     * 查询域名详情
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowDomainDetailRequest 请求对象
     * @return SyncInvoker<ShowDomainDetailRequest, ShowDomainDetailResponse>
     */
    public SyncInvoker<ShowDomainDetailRequest, ShowDomainDetailResponse> showDomainDetailInvoker(
        ShowDomainDetailRequest request) {
        return new SyncInvoker<>(request, AadMeta.showDomainDetail, hcClient);
    }

    /**
     * 查看域名配置
     *
     * 查看域名配置
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowDomainNameConfigRequest 请求对象
     * @return ShowDomainNameConfigResponse
     */
    public ShowDomainNameConfigResponse showDomainNameConfig(ShowDomainNameConfigRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.showDomainNameConfig);
    }

    /**
     * 查看域名配置
     *
     * 查看域名配置
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowDomainNameConfigRequest 请求对象
     * @return SyncInvoker<ShowDomainNameConfigRequest, ShowDomainNameConfigResponse>
     */
    public SyncInvoker<ShowDomainNameConfigRequest, ShowDomainNameConfigResponse> showDomainNameConfigInvoker(
        ShowDomainNameConfigRequest request) {
        return new SyncInvoker<>(request, AadMeta.showDomainNameConfig, hcClient);
    }

    /**
     * 查询流量封禁信息
     *
     * 查询流量封禁信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowFlowBlockRequest 请求对象
     * @return ShowFlowBlockResponse
     */
    public ShowFlowBlockResponse showFlowBlock(ShowFlowBlockRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.showFlowBlock);
    }

    /**
     * 查询流量封禁信息
     *
     * 查询流量封禁信息
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowFlowBlockRequest 请求对象
     * @return SyncInvoker<ShowFlowBlockRequest, ShowFlowBlockResponse>
     */
    public SyncInvoker<ShowFlowBlockRequest, ShowFlowBlockResponse> showFlowBlockInvoker(ShowFlowBlockRequest request) {
        return new SyncInvoker<>(request, AadMeta.showFlowBlock, hcClient);
    }

    /**
     * 查询实例详情
     *
     * 查询实例详情
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowInstanceByInstanceIdRequest 请求对象
     * @return ShowInstanceByInstanceIdResponse
     */
    public ShowInstanceByInstanceIdResponse showInstanceByInstanceId(ShowInstanceByInstanceIdRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.showInstanceByInstanceId);
    }

    /**
     * 查询实例详情
     *
     * 查询实例详情
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowInstanceByInstanceIdRequest 请求对象
     * @return SyncInvoker<ShowInstanceByInstanceIdRequest, ShowInstanceByInstanceIdResponse>
     */
    public SyncInvoker<ShowInstanceByInstanceIdRequest, ShowInstanceByInstanceIdResponse> showInstanceByInstanceIdInvoker(
        ShowInstanceByInstanceIdRequest request) {
        return new SyncInvoker<>(request, AadMeta.showInstanceByInstanceId, hcClient);
    }

    /**
     * 查询WEB防护策略配置
     *
     * 查询WEB防护策略配置
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowWafPolicyRequest 请求对象
     * @return ShowWafPolicyResponse
     */
    public ShowWafPolicyResponse showWafPolicy(ShowWafPolicyRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.showWafPolicy);
    }

    /**
     * 查询WEB防护策略配置
     *
     * 查询WEB防护策略配置
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowWafPolicyRequest 请求对象
     * @return SyncInvoker<ShowWafPolicyRequest, ShowWafPolicyResponse>
     */
    public SyncInvoker<ShowWafPolicyRequest, ShowWafPolicyResponse> showWafPolicyInvoker(ShowWafPolicyRequest request) {
        return new SyncInvoker<>(request, AadMeta.showWafPolicy, hcClient);
    }

    /**
     * 查询CC攻击防护请求QPS
     *
     * 查询CC攻击防护请求QPS
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowWafQpsRequest 请求对象
     * @return ShowWafQpsResponse
     */
    public ShowWafQpsResponse showWafQps(ShowWafQpsRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.showWafQps);
    }

    /**
     * 查询CC攻击防护请求QPS
     *
     * 查询CC攻击防护请求QPS
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request ShowWafQpsRequest 请求对象
     * @return SyncInvoker<ShowWafQpsRequest, ShowWafQpsResponse>
     */
    public SyncInvoker<ShowWafQpsRequest, ShowWafQpsResponse> showWafQpsInvoker(ShowWafQpsRequest request) {
        return new SyncInvoker<>(request, AadMeta.showWafQps, hcClient);
    }

    /**
     * 更新高级告警通知配置
     *
     * 更新高级告警通知配置。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateAdvancedAlarmConfigRequest 请求对象
     * @return UpdateAdvancedAlarmConfigResponse
     */
    public UpdateAdvancedAlarmConfigResponse updateAdvancedAlarmConfig(UpdateAdvancedAlarmConfigRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.updateAdvancedAlarmConfig);
    }

    /**
     * 更新高级告警通知配置
     *
     * 更新高级告警通知配置。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateAdvancedAlarmConfigRequest 请求对象
     * @return SyncInvoker<UpdateAdvancedAlarmConfigRequest, UpdateAdvancedAlarmConfigResponse>
     */
    public SyncInvoker<UpdateAdvancedAlarmConfigRequest, UpdateAdvancedAlarmConfigResponse> updateAdvancedAlarmConfigInvoker(
        UpdateAdvancedAlarmConfigRequest request) {
        return new SyncInvoker<>(request, AadMeta.updateAdvancedAlarmConfig, hcClient);
    }

    /**
     * 更新高级告警配置
     *
     * 更新高级告警配置。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateCnadAdvancedAlarmConfigRequest 请求对象
     * @return UpdateCnadAdvancedAlarmConfigResponse
     */
    public UpdateCnadAdvancedAlarmConfigResponse updateCnadAdvancedAlarmConfig(
        UpdateCnadAdvancedAlarmConfigRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.updateCnadAdvancedAlarmConfig);
    }

    /**
     * 更新高级告警配置
     *
     * 更新高级告警配置。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateCnadAdvancedAlarmConfigRequest 请求对象
     * @return SyncInvoker<UpdateCnadAdvancedAlarmConfigRequest, UpdateCnadAdvancedAlarmConfigResponse>
     */
    public SyncInvoker<UpdateCnadAdvancedAlarmConfigRequest, UpdateCnadAdvancedAlarmConfigResponse> updateCnadAdvancedAlarmConfigInvoker(
        UpdateCnadAdvancedAlarmConfigRequest request) {
        return new SyncInvoker<>(request, AadMeta.updateCnadAdvancedAlarmConfig, hcClient);
    }

    /**
     * 修改域名配置
     *
     * 修改域名配置
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateDomainConfigRequest 请求对象
     * @return UpdateDomainConfigResponse
     */
    public UpdateDomainConfigResponse updateDomainConfig(UpdateDomainConfigRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.updateDomainConfig);
    }

    /**
     * 修改域名配置
     *
     * 修改域名配置
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateDomainConfigRequest 请求对象
     * @return SyncInvoker<UpdateDomainConfigRequest, UpdateDomainConfigResponse>
     */
    public SyncInvoker<UpdateDomainConfigRequest, UpdateDomainConfigResponse> updateDomainConfigInvoker(
        UpdateDomainConfigRequest request) {
        return new SyncInvoker<>(request, AadMeta.updateDomainConfig, hcClient);
    }

    /**
     * 修改转发规则中的源站IP
     *
     * 修改转发规则中的源站IP
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateForwardRuleRequest 请求对象
     * @return UpdateForwardRuleResponse
     */
    public UpdateForwardRuleResponse updateForwardRule(UpdateForwardRuleRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.updateForwardRule);
    }

    /**
     * 修改转发规则中的源站IP
     *
     * 修改转发规则中的源站IP
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateForwardRuleRequest 请求对象
     * @return SyncInvoker<UpdateForwardRuleRequest, UpdateForwardRuleResponse>
     */
    public SyncInvoker<UpdateForwardRuleRequest, UpdateForwardRuleResponse> updateForwardRuleInvoker(
        UpdateForwardRuleRequest request) {
        return new SyncInvoker<>(request, AadMeta.updateForwardRule, hcClient);
    }

    /**
     * 修改频率控制规则
     *
     * 修改频率控制规则。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateFrequencyControlRuleRequest 请求对象
     * @return UpdateFrequencyControlRuleResponse
     */
    public UpdateFrequencyControlRuleResponse updateFrequencyControlRule(UpdateFrequencyControlRuleRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.updateFrequencyControlRule);
    }

    /**
     * 修改频率控制规则
     *
     * 修改频率控制规则。
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateFrequencyControlRuleRequest 请求对象
     * @return SyncInvoker<UpdateFrequencyControlRuleRequest, UpdateFrequencyControlRuleResponse>
     */
    public SyncInvoker<UpdateFrequencyControlRuleRequest, UpdateFrequencyControlRuleResponse> updateFrequencyControlRuleInvoker(
        UpdateFrequencyControlRuleRequest request) {
        return new SyncInvoker<>(request, AadMeta.updateFrequencyControlRule, hcClient);
    }

    /**
     * 修改实例名称
     *
     * 修改实例名称
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateInstanceNameRequest 请求对象
     * @return UpdateInstanceNameResponse
     */
    public UpdateInstanceNameResponse updateInstanceName(UpdateInstanceNameRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.updateInstanceName);
    }

    /**
     * 修改实例名称
     *
     * 修改实例名称
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpdateInstanceNameRequest 请求对象
     * @return SyncInvoker<UpdateInstanceNameRequest, UpdateInstanceNameResponse>
     */
    public SyncInvoker<UpdateInstanceNameRequest, UpdateInstanceNameResponse> updateInstanceNameInvoker(
        UpdateInstanceNameRequest request) {
        return new SyncInvoker<>(request, AadMeta.updateInstanceName, hcClient);
    }

    /**
     * 修改实例规格
     *
     * 修改实例规格
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpgradeInstanceSpecRequest 请求对象
     * @return UpgradeInstanceSpecResponse
     */
    public UpgradeInstanceSpecResponse upgradeInstanceSpec(UpgradeInstanceSpecRequest request) {
        return hcClient.syncInvokeHttp(request, AadMeta.upgradeInstanceSpec);
    }

    /**
     * 修改实例规格
     *
     * 修改实例规格
     * 
     * Please refer to HUAWEI cloud API Explorer for details.
     *
     * @param request UpgradeInstanceSpecRequest 请求对象
     * @return SyncInvoker<UpgradeInstanceSpecRequest, UpgradeInstanceSpecResponse>
     */
    public SyncInvoker<UpgradeInstanceSpecRequest, UpgradeInstanceSpecResponse> upgradeInstanceSpecInvoker(
        UpgradeInstanceSpecRequest request) {
        return new SyncInvoker<>(request, AadMeta.upgradeInstanceSpec, hcClient);
    }

}
