package com.project.pet.service;

import cn.hutool.core.io.FileTypeUtil;

import com.project.pet.domain.ImageResponse;
import com.project.pet.domain.Response;
import com.project.pet.domain.ResponseFactory;
import com.project.pet.domain.vo.ImageVo;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.util.UUID;

/**
 * 图片服务
 *
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@Service
@Slf4j
public class ImageService {

    @Value("${upload.path}")
    private String uploadPath;

    /**
     * 图片
     *
     * @param file
     * @return
     */
    public ImageResponse uploadImage(MultipartFile file) {
        ImageResponse response = new ImageResponse();
        response.setErrno(0);
        try {
            ImageVo imageVo = new ImageVo();
            String filePath = null;
            String fileName = UUID.randomUUID() + "." + FileTypeUtil.getType(file.getInputStream());
            filePath = this.uploadPath + fileName;
            file.transferTo(new File(filePath));
            imageVo.setUrl(filePath);
            response.setUrl(filePath);
            response.setData(imageVo);
        } catch (Exception e) {
            log.error(e.getMessage());
            response.setErrno(-1);
        }
        return response;
    }


    /**
     * 图片删除
     *
     * @param fileName
     * @return
     */
    public Response<String> removeImage(String fileName) {
        Response<String> response = ResponseFactory.success();
        try {
            String filePath = null;
            filePath = this.uploadPath + fileName;
            File file = new File(filePath);
            Boolean deleted = file.delete();
            if (!deleted) {
                response = ResponseFactory.error();
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error();
        }

        return response;
    }
}
