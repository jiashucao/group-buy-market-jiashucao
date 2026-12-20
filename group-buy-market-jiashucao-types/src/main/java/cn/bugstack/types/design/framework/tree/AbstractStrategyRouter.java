package cn.bugstack.types.design.framework.tree;

import lombok.Getter;
import lombok.Setter;

/**
 * File Name   : null.java
 * Project Name: group-buy-market-jiashucao
 * Created Time: 2026-12-02 11:01:40
 * Author      : Jiashu Cao
 * Description : TODO
 */
public abstract class AbstractStrategyRouter<T,D,R>
        implements StrategyMapper<T,D,R>,StrategyHandler<T,D,R>{


    @Getter
    @Setter
    protected StrategyHandler<T,D,R> defaultStrategyHandler = StrategyHandler.DEFAULT;

    public R router(T requestParameter,D dynamicContext) throws Exception{
        StrategyHandler<T, D, R> strategyHandler = get(requestParameter, dynamicContext);
        if(null != strategyHandler) return strategyHandler.apply(requestParameter,dynamicContext);
        return defaultStrategyHandler.apply(requestParameter,dynamicContext);
    }


    // 多线程 异步加载数据



}
