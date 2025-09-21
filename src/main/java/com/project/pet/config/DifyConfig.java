package com.project.pet.config;

import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "dify")
@Data
@Accessors(chain = true)
public class DifyConfig {
    private String baseUrl;
    private String apiKey;
    private String knowledgeBaseId;

}