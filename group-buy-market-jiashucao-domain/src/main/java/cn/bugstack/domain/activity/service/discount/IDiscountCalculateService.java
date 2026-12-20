package cn.bugstack.domain.activity.service.discount;

import cn.bugstack.domain.activity.model.valobj.GroupBuyActivityDiscountVO;

import java.math.BigDecimal;

/**
 * File Name   : null.java
 * Project Name: group-buy-market-jiashucao
 * Created Time: 2026-12-20 16:15:31
 * Author      : Jiashu Cao
 * Description : TODO
 */
public interface IDiscountCalculateService {

    BigDecimal calculate(String userId, BigDecimal  originalPrice,
                         GroupBuyActivityDiscountVO.GroupBuyDiscount groupBuyDiscount);







}
