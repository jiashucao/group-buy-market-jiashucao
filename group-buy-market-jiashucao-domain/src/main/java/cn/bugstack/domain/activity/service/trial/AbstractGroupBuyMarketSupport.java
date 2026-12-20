package cn.bugstack.domain.activity.service.trial;

import cn.bugstack.domain.activity.adapter.repository.IActivityRepository;
import cn.bugstack.types.design.framework.tree.AbstractMultiThreadStrategyRouter;
import cn.bugstack.types.design.framework.tree.AbstractStrategyRouter;

import javax.annotation.Resource;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

/**
 * File Name   : null.java
 * Project Name: group-buy-market-jiashucao
 * Created Time: 2026-12-02 11:35:13
 * Author      : Jiashu Cao
 * Description : TODO
 */
public abstract class AbstractGroupBuyMarketSupport
        <MarketProductEntity,DefaultActivityStrategyFactory,TrialBalanceEntity>
        extends AbstractMultiThreadStrategyRouter<MarketProductEntity,DefaultActivityStrategyFactory,TrialBalanceEntity> {


    protected long timeout = 500;

    @Resource
    protected IActivityRepository repository;

    @Override
    protected void mutiThread(MarketProductEntity requestParameter, DefaultActivityStrategyFactory dynamicContext) throws ExecutionException, InterruptedException, TimeoutException {

    }
}
