package cn.bugstack.domain.tag.adapter.repository;

import cn.bugstack.domain.tag.model.entity.CrowdTagsJobEntity;

/**
 * File Name   : null.java
 * Project Name: group-buy-market-jiashucao
 * Created Time: 2026-12-21 18:11:27
 * Author      : Jiashu Cao
 * Description : TODO
 */
public interface ITagRepository {


    public CrowdTagsJobEntity queryCrowdTagsJobEntity(String tagId, String batchId) ;

    public void addCrowdTagsUserId(String tagId, String userId) ;

    public void updateCrowdTagsStatistics(String tagId, int size) ;
}
