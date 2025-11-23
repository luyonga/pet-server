package com.project.pet.domain.vo;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;


@Data
public class PageData<T> {
    protected List<T> records;
    protected long total;

    public PageData() {
    }

    public PageData(IPage<T> page) {
        this.setRecords(page.getRecords());
        this.setTotal(page.getTotal());
    }


    public static <T> PageData<T> of(IPage<T> page) {
        return new PageData<>(page);
    }

}
