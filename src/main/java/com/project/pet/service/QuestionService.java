package com.project.pet.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.pet.domain.Question;
import com.project.pet.domain.vo.PageData;
import com.project.pet.domain.vo.QuestionVO;
import com.project.pet.mapper.QuestionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 问题服务实现类
 *
 * @Author AI Assistant
 * @Date 2024
 * @Version 1.0.0
 */
@Service
public class QuestionService extends ServiceImpl<QuestionMapper, Question> {
    
    @Autowired
    private QuestionMapper questionMapper;
    
    /**
     * 分页查询题目列表
     * @param questionVO 查询条件
     * @return 题目分页列表
     */
    public PageData<Question> list(QuestionVO questionVO) {
        // 创建查询条件
        LambdaQueryChainWrapper<Question> query = new LambdaQueryChainWrapper<>(questionMapper)
                .eq(Question::getIsLatest, true);
        
        // 添加筛选条件
        if (questionVO.getTitle() != null && !questionVO.getTitle().isEmpty()) {
            query.like(Question::getTitle, questionVO.getTitle());
        }
        if (questionVO.getType() != null && !questionVO.getType().isEmpty()) {
            query.eq(Question::getType, questionVO.getType());
        }
        if (questionVO.getCode() != null) {
            query.eq(Question::getCode, questionVO.getCode());
        }
        
        // 按code降序排序，确保code在列表中正确显示
        Page<Question> page = query.orderByDesc(Question::getCode).page(questionVO.toPage());

        return PageData.of(page);
    }
    
    /**
     * 根据ID查询题目
     * @param id 题目ID
     * @return 题目信息
     */
    public Question getById(Long id) {
        return questionMapper.selectById(id);
    }
    
    /**
     * 根据code查询最新版本的题目
     * @param code 题目编码
     * @return 最新版本的题目
     */
    public Question getLatestByCode(Long code) {
        return new LambdaQueryChainWrapper< Question>(this.getBaseMapper())
                .eq(Question::getCode, code)
                .eq(Question::getIsLatest, true)
                .orderByDesc(Question::getVersion)
                .last("limit 1")
                .one();
    }
    
    /**
     * 查询题目的所有版本
     * @param code 题目编码
     * @return 所有版本的题目列表
     */
    public List<Question> getAllVersionsByCode(Long code) {
        return questionMapper.selectAllVersionsByCode(code);
    }
    
    /**
     * 新增题目
     * @param question 题目信息
     * @return 新增后的题目信息
     */
    @Transactional
    public Question create(Question question) {
        // 设置为最新版本
        question.setIsLatest(true);
        // 设置版本号为1
        question.setVersion(1);
        // 保存题目
        questionMapper.insert(question);
        // 设置code为id的值
        question.setCode(question.getId());
        questionMapper.updateById(question);
        return question;
    }
    
    /**
     * 编辑题目（创建新版本）
     * @param question 题目信息
     * @return 编辑后的题目信息
     */
    @Transactional
    public Question update(Question question) {
        // 获取最新版本的题目，保留原题型
        Question latestQuestion = getLatestByCode(question.getCode());

        // 将该题目的所有版本设置为非最新
        questionMapper.updateAllToNonLatestByCode(question.getCode());
        
        // 获取当前最大版本号
        Integer maxVersion = questionMapper.selectMaxVersionByCode(question.getCode());

        // 创建新版本，确保题型不变
        Question newQuestion = new Question();
        newQuestion.setCode(question.getCode());
        newQuestion.setTitle(question.getTitle());
        newQuestion.setType(latestQuestion.getType()); // 使用原题型，不允许修改
        newQuestion.setQuestionType(question.getQuestionType());
        newQuestion.setOptions(question.getOptions());
        newQuestion.setCorrectAnswer(question.getCorrectAnswer());
        newQuestion.setVersion(maxVersion + 1);
        newQuestion.setIsLatest(true);
        
        // 保存新版本
        questionMapper.insert(newQuestion);
        return newQuestion;
    }
    
    /**
     * 删除题目
     * @param ids 题目ID列表
     * @return 删除结果
     */
    @Transactional
    public Boolean deleteByIds(List<Long> ids) {
        for (Long id : ids) {
            Question question = questionMapper.selectById(id);
            // 将该题目的所有版本设置为非最新
            questionMapper.updateAllToNonLatestByCode(question.getCode());
        }
        return true;
    }
}
