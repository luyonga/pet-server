package com.project.pet.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.project.pet.domain.Question;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * QuestionMapper
 *
 * @Author AI Assistant
 * @Date 2024
 * @Version 1.0.0
 */
@Mapper
public interface QuestionMapper extends BaseMapper<Question> {
    
    /**
     * 根据code查询最新版本的题目
     * @param code 题目编码
     * @return 最新版本的题目
     */
    Question selectLatestByCode(@Param("code") Long code);
    
    /**
     * 根据code查询所有版本的题目
     * @param code 题目编码
     * @return 该题目的所有版本列表
     */
    List<Question> selectAllVersionsByCode(@Param("code") Long code);
    
    /**
     * 更新指定code的所有题目为非最新版本
     * @param code 题目编码
     * @return 更新的记录数
     */
    int updateAllToNonLatestByCode(@Param("code") Long code);
    
    /**
     * 查询最大版本号
     * @param code 题目编码
     * @return 最大版本号
     */
    Integer selectMaxVersionByCode(@Param("code") Long code);
}
