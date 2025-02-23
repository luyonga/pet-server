package com.project.pet.base.redis.lock;

import com.project.pet.base.redis.service.RedissonLockService;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.redisson.api.RLock;

/**
 * 自动关闭锁
 *
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@AllArgsConstructor
public class VLock implements AutoCloseable {

    @Getter
    private final RLock lock;

    private final RedissonLockService redissonLockService;

    @Override
    public void close() throws Exception {
        if (redissonLockService != null) {
            redissonLockService.unlock(lock);
        }
    }
}
