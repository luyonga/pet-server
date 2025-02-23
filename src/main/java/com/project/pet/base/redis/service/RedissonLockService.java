package com.project.pet.base.redis.service;

import com.project.pet.base.redis.lock.VLock;
import lombok.extern.slf4j.Slf4j;
import org.redisson.RedissonMultiLock;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.LockedException;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

/**
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@Service
@Slf4j
public class RedissonLockService {

    @Autowired
    private RedissonClient redissonClient;

    /**
     * 获取锁
     *
     * @param key
     * @return
     */
    public VLock tryLock(String key) {
        RLock rLock = redissonClient.getLock(key);

        try {
            if (rLock.tryLock(3, 600, TimeUnit.SECONDS)) {
                return new VLock(rLock, this);
            }
        } catch (InterruptedException e) {
            log.error(e.getMessage());
        }

        return null;
    }

    /**
     * 锁定
     *
     * @param key
     * @param expireTime
     * @return
     */
    public boolean lock(String key, long expireTime) {
        RLock lock = redissonClient.getLock(key);

        try {
            return lock.tryLock(expireTime, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            log.error(e.getMessage());
            return false;
        }
    }

    /**
     * 解锁
     *
     * @param lock
     */
    public void unlock(RLock lock) {
        if (lock != null) {
            if (lock instanceof RedissonMultiLock) {
                lock.unlock();
            } else if (lock.isLocked() && lock.isHeldByCurrentThread()) {
                lock.unlock();
            }

        } else {
            throw new LockedException("not support lock");
        }
    }
}
