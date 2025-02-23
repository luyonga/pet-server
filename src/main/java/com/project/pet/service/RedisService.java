package com.project.pet.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.concurrent.TimeUnit;

/**
 * Redis服务
 *
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@Service
public class RedisService {

    @Autowired
    private RedisTemplate<String, Serializable> redisTemplate;

    public void set(String key, String value) {
        redisTemplate.opsForValue().set(key, value);
    }

    public void setWithExpire(String key, String value, long expire) {
        redisTemplate.opsForValue().set(key, value, expire, TimeUnit.SECONDS);
    }

    public String get(String key) {
        return (String) redisTemplate.opsForValue().get(key);
    }

    /**
     * 获取锁 默认参数
     *
     * @param key
     * @return
     */
    public Boolean tryLock(String key) {
        return this.tryLock(key, "1", 5);
    }

    /**
     * 获取锁
     *
     * @param key
     * @param value
     * @param expire
     * @return
     */
    public Boolean tryLock(String key, String value, long expire) {
        return redisTemplate.opsForValue().setIfAbsent(key, value, expire, TimeUnit.SECONDS);
    }
}
