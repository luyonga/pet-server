package com.project.pet.domain.vo;

import lombok.Data;

/**
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@Data
public class PageQry {
    private Integer pageIndex = 0;
    private Integer pageSize = 50;
}
