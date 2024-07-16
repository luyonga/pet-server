package com.project.pet.domain;

import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 问题
 *
 * @Author 邹强
 * @Date 2024/7/7
 * @Version 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public class Question extends Model {
    private String id;
    private String code;
    private String name;
    private String title;
    private String type;
}
