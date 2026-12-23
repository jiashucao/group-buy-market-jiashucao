package cn.bugstack.api;

import cn.bugstack.api.response.Response;

/**
 * File Name   : null.java
 * Project Name: group-buy-market-jiashucao
 * Created Time: 2026-12-23 22:06:39
 * Author      : Jiashu Cao
 * Description : TODO
 */
public interface IDCCService {

    Response<Boolean> updateConfig(String key,String value);
}
