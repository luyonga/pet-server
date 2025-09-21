package com.project.pet.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.pet.config.DifyConfig;
import com.project.pet.domain.vo.dify.CreateDocumentRequestData;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DifyService {

    private final RestTemplate restTemplate;
    private final DifyConfig difyConfig;

    private String getDifyUrl(String path) {
        return difyConfig.getBaseUrl() + "/datasets/" + difyConfig.getKnowledgeBaseId()  + path;
    }

    private HttpHeaders getHttpHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + difyConfig.getApiKey());
        return headers;
    }


    public ResponseEntity<?> uploadDocument(MultipartFile file, CreateDocumentRequestData data) {
        String url = getDifyUrl("/document/create-by-file");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
        headers.set("Authorization", "Bearer " + difyConfig.getApiKey());

        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();

        // 添加文件
        body.add("file", file.getResource());

        try {
            // 将元数据对象转换为 JSON 字符串
            ObjectMapper objectMapper = new ObjectMapper();
            String dataJson = objectMapper.writeValueAsString(data);
            body.add("data", dataJson);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize metadata", e);
        }

        HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);

        return restTemplate.postForEntity(url, requestEntity, Object.class);
    }

    public ResponseEntity<?> listDocuments(Integer page, Integer limit, String keyword) {
        String url = getDifyUrl("/documents/");

        // 构建查询参数
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(url)
                .queryParamIfPresent("page", Optional.ofNullable(page))
                .queryParamIfPresent("limit", Optional.ofNullable(limit))
                .queryParamIfPresent("keyword", Optional.ofNullable(keyword));

        HttpHeaders headers = getHttpHeaders();

        HttpEntity<String> entity = new HttpEntity<>(headers);
        return restTemplate.exchange(
                builder.toUriString(),
                HttpMethod.GET,
                entity,
                Object.class
        );
    }

    public ResponseEntity<?> getDocumentDetails(String documentId) {
        String url = getDifyUrl("/documents/" + documentId);

        HttpHeaders headers = getHttpHeaders();

        HttpEntity<String> entity = new HttpEntity<>(headers);
        return restTemplate.exchange(url, HttpMethod.GET, entity, Object.class);
    }

    public ResponseEntity<?> deleteDocument(String documentId) {
        String url = getDifyUrl("/documents/" + documentId);

        HttpHeaders headers = getHttpHeaders();

        HttpEntity<String> entity = new HttpEntity<>(headers);
        return restTemplate.exchange(url, HttpMethod.DELETE, entity, Object.class);
    }


}