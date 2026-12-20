package cn.bugstack.types.design.framework.tree;

/**
 * File Name   : null.java
 * Project Name: group-buy-market-jiashucao
 * Created Time: 2026-12-02 10:55:34
 * Author      : Jiashu Cao
 * Description : 策略映射器
 */
public interface StrategyMapper<T,D,R>{

    StrategyHandler<T,D,R> get(T requestParameter,D dynamicContext);


}
