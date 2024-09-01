package com.project.pet.service;

import cn.hutool.core.io.FileTypeUtil;
import com.project.pet.domain.Response;
import com.project.pet.domain.ResponseFactory;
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
    public Response<String> uploadImage(MultipartFile file) {
        Response<String> response = ResponseFactory.success();
        try {
            String filePath = null;
            String fileName = UUID.randomUUID() + "." + FileTypeUtil.getType(file.getInputStream());
            filePath = this.uploadPath + fileName;
            file.transferTo(new File(filePath));
            response.setData(filePath);
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error();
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
