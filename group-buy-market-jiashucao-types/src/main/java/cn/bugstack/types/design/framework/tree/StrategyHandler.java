package cn.bugstack.types.design.framework.tree;

/**
 * File Name   : null.java
 * Project Name: group-buy-market-jiashucao
 * Created Time: 2026-12-02 10:58:20
 * Author      : Jiashu Cao
 * Description : 策略处理器
 */
public interface StrategyHandler<T,D,R>{

    StrategyHandler DEFAULT = (T,D) -> null;

    R apply(T requestParameter,D dynamicContext) throws Exception;


}
