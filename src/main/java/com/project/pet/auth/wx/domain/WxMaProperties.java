package com.project.pet.auth.wx.domain;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "wx.miniapp")
public class WxMaProperties {
    private String appid;
    private String secret;
    private String token;
    private String aesKey;
    private String msgDataFormat;
}