package cn.bugstack.test.trigger;

import cn.bugstack.api.IDCCService;
import cn.bugstack.domain.activity.model.entity.MarketProductEntity;
import cn.bugstack.domain.activity.model.entity.TrialBalanceEntity;
import cn.bugstack.domain.activity.service.IIndexGroupBuyMarketService;
import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;

/**
 * File Name   : null.java
 * Project Name: group-buy-market-jiashucao
 * Created Time: 2026-12-23 22:54:38
 * Author      : Jiashu Cao
 * Description : TODO
 */

@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest
public class DCCControllerTest {

    @Resource
    private IDCCService dccService;

    @Resource
    private IIndexGroupBuyMarketService indexGroupBuyMarketService;


    @Test
    public void test_updateConfig2indexMarketTrial() throws Exception{
        dccService.updateConfig("downgradeSwitch", "0");
        dccService.updateConfig("cutRange", "100");


        Thread.sleep(100);

        MarketProductEntity request = new MarketProductEntity();
        request.setUserId("xiaofuge");
        request.setSource("s01");
        request.setChannel("c01");
        request.setGoodsId("9890001");

        TrialBalanceEntity result =
                indexGroupBuyMarketService.indexMarketTrial(request);

        log.info("请求参数:{}", JSON.toJSONString(request));
        log.info("返回结果:{}", JSON.toJSONString(result));
    }
}
