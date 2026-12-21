package cn.bugstack.domain.tag.service;

import cn.bugstack.domain.tag.adapter.repository.ITagRepository;
import cn.bugstack.domain.tag.model.entity.CrowdTagsJobEntity;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * File Name   : null.java
 * Project Name: group-buy-market-jiashucao
 * Created Time: 2026-12-21 18:10:48
 * Author      : Jiashu Cao
 * Description : TODO
 */
@Service
public class TagService implements ITagService{


    @Resource
    private ITagRepository repository;

    @Override
    public void execTagBatchJob(String tagId, String batchId) {
        //1.
        CrowdTagsJobEntity crowdTagsJobEntity = repository.queryCrowdTagsJobEntity(tagId,batchId);

        //2.采集用户数据
        List<String> userIdList = new ArrayList<String>(){{
            add("jiashucao");
            add("liergou");
        }};

        for(String userId : userIdList){
            repository.addCrowdTagsUserId(tagId,userId);
        }


        repository.updateCrowdTagsStatistics(tagId,userIdList.size());




    }
}
