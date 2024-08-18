package com.project.pet.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.project.pet.domain.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * UserMapper
 *
 * @Author 邹强
 * @Date 2024/7/7
 * @Version 1.0.0
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {
}
