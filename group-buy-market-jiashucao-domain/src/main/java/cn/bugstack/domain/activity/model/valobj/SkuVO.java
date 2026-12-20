package cn.bugstack.domain.activity.model.valobj;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * File Name   : null.java
 * Project Name: group-buy-market-jiashucao
 * Created Time: 2026-12-20 13:53:46
 * Author      : Jiashu Cao
 * Description : TODO
 */
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SkuVO {


    private String goodsId;

    private String goodsName;

    private BigDecimal originalPrice;
}
