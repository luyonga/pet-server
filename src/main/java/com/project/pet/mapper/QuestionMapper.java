package com.project.pet.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.project.pet.domain.Question;
import org.apache.ibatis.annotations.Mapper;

/**
 * @Author 邹强
 * @Date 2024/7/7
 * @Version 1.0.0
 */
@Mapper
public interface QuestionMapper extends BaseMapper<Question> {
}
