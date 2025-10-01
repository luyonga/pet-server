package com.project.pet.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.pet.domain.vo.dify.CreateDocumentRequestData;
import com.project.pet.service.DifyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

/**
 * dify知识库接口
 */
@RestController
@RequestMapping("/dify/datasets")
@RequiredArgsConstructor
public class DifyDocumentController {

    private final DifyService difyService;

    /**
     * 从文件创建文档
     */
    @PostMapping("/document/create-by-file")
    public ResponseEntity<?> uploadDocument(
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "data", required = false) String dataJson) {

        CreateDocumentRequestData data = null;

        // 解析 data 参数
        if (dataJson != null && !dataJson.isEmpty()) {
            try {
                ObjectMapper objectMapper = new ObjectMapper();
                data = objectMapper.readValue(dataJson, CreateDocumentRequestData.class);
            } catch (JsonProcessingException e) {
                return ResponseEntity.badRequest()
                        .body(Map.of("error", "Invalid data parameter format"));
            }
        }
        return difyService.uploadDocument(file, data);
    }

    /**
     * 获取知识库的文档列表
     */
    @GetMapping("/documents")
    public ResponseEntity<?> listDocuments(
            @RequestParam(value = "page", required = false, defaultValue = "1") Integer page,
            @RequestParam(value = "limit", required = false, defaultValue = "20") Integer limit,
            @RequestParam(value = "keyword", required = false) String keyword) {
        return difyService.listDocuments(page, limit, keyword);
    }

    /**
     * 获取文档详情
     */
    @GetMapping("/documents/{document_id}")
    public ResponseEntity<?> getDocumentDetails(@PathVariable("document_id") String documentId) {
        return difyService.getDocumentDetails(documentId);
    }

    /**
     * 删除文档
     */
    @DeleteMapping("/documents/{document_id}")
    public ResponseEntity<?> deleteDocument(@PathVariable("document_id") String documentId) {
        return difyService.deleteDocument(documentId);
    }

}