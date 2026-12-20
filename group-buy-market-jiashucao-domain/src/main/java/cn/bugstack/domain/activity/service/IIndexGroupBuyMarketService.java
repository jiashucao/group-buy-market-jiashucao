package cn.bugstack.domain.activity.service;

import cn.bugstack.domain.activity.model.entity.MarketProductEntity;
import cn.bugstack.domain.activity.model.entity.TrialBalanceEntity;

/**
 * File Name   : null.java
 * Project Name: group-buy-market-jiashucao
 * Created Time: 2026-12-02 11:51:16
 * Author      : Jiashu Cao
 * Description : TODO
 */
public interface IIndexGroupBuyMarketService {

    TrialBalanceEntity indexMarketTrial(MarketProductEntity marketProductEntity) throws Exception;
}
