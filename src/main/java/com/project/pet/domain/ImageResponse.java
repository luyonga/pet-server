package com.project.pet.domain;

import com.project.pet.domain.vo.ImageVo;

import lombok.Data;

@Data
public class ImageResponse {
    private int errno;
    private String message;
    private ImageVo data;
    private String url;
}
