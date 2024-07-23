package com.project.pet.domain;

import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 问题模板
 *
 * @Author 邹强
 * @Date 2024/7/24
 * @Version 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public class QuestionTemplate extends Model {
    private String id;
    private String code;
    private String category;
    private String type;
    private String outline;
    private Integer questionNum;
}
