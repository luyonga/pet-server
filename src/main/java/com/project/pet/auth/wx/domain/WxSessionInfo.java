package com.project.pet.auth.wx.domain;

import lombok.Data;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

@Data
public class WxSessionInfo implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String openid;
    private String sessionKey;
    private String unionid;
    private String token; // 现在存储的是JWT token
    private Long createTime;
    private String loginType = "miniprogram";
    
    public Map<String, Object> toMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("openid", openid);
        map.put("sessionKey", sessionKey);
        map.put("unionid", unionid);
        map.put("token", token);
        map.put("createTime", String.valueOf(createTime));
        map.put("loginType", loginType);
        return map;
    }
    
    public static WxSessionInfo fromMap(Map<Object, Object> map) {
        WxSessionInfo sessionInfo = new WxSessionInfo();
        sessionInfo.setOpenid((String) map.get("openid"));
        sessionInfo.setSessionKey((String) map.get("sessionKey"));
        sessionInfo.setUnionid((String) map.get("unionid"));
        sessionInfo.setToken((String) map.get("token"));
        sessionInfo.setLoginType((String) map.get("loginType"));
        
        String createTimeStr = (String) map.get("createTime");
        if (createTimeStr != null) {
            sessionInfo.setCreateTime(Long.parseLong(createTimeStr));
        }
        
        return sessionInfo;
    }
}