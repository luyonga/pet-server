package com.project.pet.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.project.pet.domain.Message;
import org.apache.ibatis.annotations.Mapper;

/**
 * MessageMapper
 *
 * @Author 邹强
 * @Date 2025/3/1
 * @Version 1.0.0
 */
@Mapper
public interface MessageMapper extends BaseMapper<Message> {
}
