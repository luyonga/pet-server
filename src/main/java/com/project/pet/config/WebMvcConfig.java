package com.project.pet.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * 知识库视频/课件静态访问（本地目录映射到 URL）
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Value("${pet.kb-media.base-path:data/kb-media}")
    private String kbMediaBasePath;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        Path base = Paths.get(kbMediaBasePath);
        if (!base.isAbsolute()) {
            base = Paths.get(System.getProperty("user.dir"), kbMediaBasePath).normalize();
        }
        String location = base.toUri().toString();
        if (!location.endsWith("/")) {
            location = location + "/";
        }
        registry.addResourceHandler("/pet/files/kb/**")
                .addResourceLocations(location)
                .setCachePeriod(3600);
    }
}
