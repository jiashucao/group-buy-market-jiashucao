package cn.bugstack.config;

import cn.bugstack.types.annotations.DCCValue;
import cn.bugstack.types.common.Constants;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.Nullable;
import org.redisson.api.RBucket;
import org.redisson.api.RTopic;
import org.redisson.api.RedissonClient;
import org.springframework.aop.framework.AopProxyUtils;
import org.springframework.aop.support.AopUtils;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Service;

import javax.swing.*;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * File Name   : null.java
 * Project Name: group-buy-market-jiashucao
 * Created Time: 2026-12-23 14:21:10
 * Author      : Jiashu Cao
 * Description : TODO
 */
@Slf4j
@Configuration
public class DCCValueBeanFactory implements BeanPostProcessor {

    private static final String BASE_CONFIG_PATH =
            "group_buy_market_dcc_";

    private final RedissonClient redissonClient;

    private final Map<String, Object> dccObjGroup = new HashMap<>();


    public DCCValueBeanFactory(RedissonClient redissonClient){
        this.redissonClient = redissonClient;
    }

    @Nullable
    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        Class<?> targetBeanClass = bean.getClass();
        // Spring 会把bean 挨个传进来 传一次调用一次
        Object targetBeanObject = bean;

        if(AopUtils.isAopProxy(bean)){
            targetBeanClass = AopUtils.getTargetClass(bean); // 获得代理对象背后的实际类
            targetBeanObject = AopProxyUtils.getSingletonTarget(bean); // 获得实际的对象
        }

        Field[] fields = targetBeanClass.getDeclaredFields();

        for (Field field : fields) {
            if (!field.isAnnotationPresent(DCCValue.class)) {
                continue;
            }

            DCCValue dccValue = field.getAnnotation(DCCValue.class);

            // 下一步：读取注解内容，查询 Redis 并赋值
            String value = dccValue.value();
            if(StringUtils.isBlank(value)){
                throw new RuntimeException(field.getName()
                        +" @DCCValue is not config value config case 「isSwitch/isSwitch:1」");
            }

            String[] splits = value.split(":");
            String key = BASE_CONFIG_PATH.concat(splits[0]);
            String defaultValue = splits.length == 2 ? splits[1]:null;

            String setValue = defaultValue;


            try{

                if (StringUtils.isBlank(defaultValue)) {
                    throw new RuntimeException(
                            "dcc config error " + key + " is not null - 请配置默认值！");
                }

                RBucket<Object> bucket = redissonClient.getBucket(key);

                boolean exists = bucket.isExists();
                if(!exists){
                    bucket.set(defaultValue);
                }else{
                    setValue = bucket.get().toString();
                }


                field.setAccessible(true);
                field.set(targetBeanObject,setValue);
                field.setAccessible(false);

            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }

            dccObjGroup.put(key,targetBeanObject);
        }

        return bean;

    }

    @Bean("dccTopic")
    public RTopic dccRedisTopicListener(RedissonClient redissonClient) {
        RTopic topic = redissonClient.getTopic("group_buy_market_dcc");

        topic.addListener(String.class, (charSequence, s) -> {
            String[] split = s.split(Constants.SPLIT);

            // 获取值
            String attribute = split[0];
            String key = BASE_CONFIG_PATH + attribute;
            String value = split[1];

            // 设置值
            RBucket<String> bucket = redissonClient.getBucket(key);
            boolean exists = bucket.isExists();
            if (!exists) return;

            bucket.set(value);

            Object objBean = dccObjGroup.get(key);
            if (null == objBean) return;

            Class<?> objBeanClass = objBean.getClass();

            if (AopUtils.isAopProxy(objBean)) {
                objBeanClass = AopUtils.getTargetClass(objBean);
            }

            try {
                Field field = objBeanClass.getDeclaredField(attribute);
                field.setAccessible(true);
                field.set(objBean, value);
                field.setAccessible(false);

                log.info("DCC 节点监听，动态设置值 {} {}", key, value);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }

        });

        return topic;
    }
}
