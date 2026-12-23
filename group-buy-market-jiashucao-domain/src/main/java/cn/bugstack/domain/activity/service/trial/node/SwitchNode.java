package cn.bugstack.domain.activity.service.trial.node;

import cn.bugstack.domain.activity.adapter.repository.IActivityRepository;
import cn.bugstack.domain.activity.model.entity.MarketProductEntity;
import cn.bugstack.domain.activity.model.entity.TrialBalanceEntity;
import cn.bugstack.domain.activity.service.trial.AbstractGroupBuyMarketSupport;
import cn.bugstack.domain.activity.service.trial.fatory.DefaultActivityStrategyFactory;
import cn.bugstack.types.design.framework.tree.AbstractMultiThreadStrategyRouter;
import cn.bugstack.types.design.framework.tree.AbstractStrategyRouter;
import cn.bugstack.types.design.framework.tree.StrategyHandler;
import cn.bugstack.types.enums.ResponseCode;
import cn.bugstack.types.exception.AppException;
import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * File Name   : null.java
 * Project Name: group-buy-market-jiashucao
 * Created Time: 2026-12-02 11:43:33
 * Author      : Jiashu Cao
 * Description : TODO
 */
@Service
@Slf4j
public class SwitchNode extends AbstractGroupBuyMarketSupport
        <MarketProductEntity, DefaultActivityStrategyFactory.DynamicContext, TrialBalanceEntity> {

    @Resource
    private IActivityRepository repository;

    @Resource
    private MarketNode marketNode;
    @Override
    protected TrialBalanceEntity doApply(MarketProductEntity requestParameter, DefaultActivityStrategyFactory.DynamicContext dynamicContext) throws Exception {
        log.info("拼团商品查询试算服务-SwitchNode userId:{} requestParameter:{}",
                requestParameter.getUserId(),
                JSON.toJSONString(requestParameter));

        String userId = requestParameter.getUserId();

        if(repository.downgradeSwitch()){
            log.info("拼团活动降级拦截 {}", userId);
            throw new AppException(
                    ResponseCode.E0003.getCode(),
                    ResponseCode.E0003.getInfo());
        }

        if(!repository.cutRange(userId)){
            log.info("拼团活动切量拦截 {}", userId);
            throw new AppException(
                    ResponseCode.E0004.getCode(),
                    ResponseCode.E0004.getInfo());
        }


        return router(requestParameter,dynamicContext);


    }

    @Override
    public StrategyHandler<MarketProductEntity, DefaultActivityStrategyFactory.DynamicContext, TrialBalanceEntity> get(MarketProductEntity requestParameter, DefaultActivityStrategyFactory.DynamicContext dynamicContext) {
        return marketNode;
    }
}
