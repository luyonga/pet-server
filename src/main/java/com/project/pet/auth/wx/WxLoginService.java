package com.project.pet.auth.wx;

import cn.binarywang.wx.miniapp.api.WxMaService;
import cn.binarywang.wx.miniapp.api.WxMaUserService;
import cn.binarywang.wx.miniapp.bean.WxMaJscode2SessionResult;
import cn.binarywang.wx.miniapp.bean.WxMaUserInfo;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.project.pet.auth.config.JwtUtil;
import com.project.pet.auth.wx.domain.*;
import lombok.extern.slf4j.Slf4j;
import me.chanjar.weixin.common.error.WxErrorException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Service
@Slf4j
public class WxLoginService {

    @Autowired
    private WxMaService wxMaService;

    @Autowired
    private RedisTemplate<String, Serializable> redisTemplate;

    @Autowired
    private JwtUtil jwtUtil;

    private static final long SESSION_EXPIRE = 24 * 60 * 60; // 24小时，与JWT过期时间一致

    /**
     * 小程序登录
     */
    public LoginResult login(String code) {
        try {
            WxMaJscode2SessionResult session = wxMaService.getUserService().getSessionInfo(code);

            String openid = session.getOpenid();
            String sessionKey = session.getSessionKey();
            String unionid = session.getUnionid();

            // 生成JWT token
            String jwtToken = jwtUtil.generateMiniProgramToken(openid);

            // 存储session信息到Redis
            saveSessionToRedis(jwtToken, openid, sessionKey, unionid);

            log.info("小程序用户登录成功, openid: {}", openid);
            return new LoginResult(jwtToken, openid, SESSION_EXPIRE);

        } catch (WxErrorException e) {
            log.error("微信登录失败: {}", e.getError().getErrorMsg(), e);
            throw new BusinessException("WX_LOGIN_FAILED", "微信登录失败: " + e.getError().getErrorMsg());
        }
    }

    /**
     * 检查Redis中是否存在session
     */
    public boolean hasSessionInRedis(String token) {
        return redisTemplate.hasKey(buildSessionKey(token));
    }

    /**
     * 从Redis中获取openid
     */
    public String getOpenidFromRedis(String token) {
        WxSessionInfo sessionInfo = getSessionInfo(token);
        return sessionInfo != null ? sessionInfo.getOpenid() : null;
    }

    /**
     * 获取session信息
     */
    public WxSessionInfo getSessionInfo(String token) {
        if (StringUtils.isBlank(token)) {
            return null;
        }

        String sessionKey = buildSessionKey(token);
        Map<Object, Object> sessionMap = redisTemplate.opsForHash().entries(sessionKey);

        if (sessionMap.isEmpty()) {
            return null;
        }

        WxSessionInfo sessionInfo = WxSessionInfo.fromMap(sessionMap);
        redisTemplate.expire(sessionKey, SESSION_EXPIRE, TimeUnit.SECONDS);

        return sessionInfo;
    }

    private void saveSessionToRedis(String token, String openid, String sessionKey, String unionid) {
        WxSessionInfo sessionInfo = new WxSessionInfo();
        sessionInfo.setOpenid(openid);
        sessionInfo.setSessionKey(sessionKey);
        sessionInfo.setUnionid(unionid);
        sessionInfo.setToken(token);
        sessionInfo.setCreateTime(System.currentTimeMillis());
        sessionInfo.setLoginType("miniprogram");

        String sessionKeyRedis = buildSessionKey(token);
        redisTemplate.opsForHash().putAll(sessionKeyRedis, sessionInfo.toMap());
        redisTemplate.expire(sessionKeyRedis, SESSION_EXPIRE, TimeUnit.SECONDS);
    }

    private String buildSessionKey(String token) {
        return "wx:session:" + token;
    }

    /**
     * 验证token有效性 - 同时验证JWT和Redis
     */
    public TokenValidResult verifyToken(String token) {
        if (StringUtils.isBlank(token)) {
            return new TokenValidResult(false);
        }

        try {
            // 1. 验证JWT token是否有效
            if (!jwtUtil.isTokenValid(token)) {
                return new TokenValidResult(false);
            }

            // 2. 验证Redis中是否存在session
            boolean redisExists = redisTemplate.hasKey(buildSessionKey(token));

            // 3. 如果是小程序token，还需要验证Redis session
            boolean isMiniProgramToken = jwtUtil.isMiniProgramToken(token);
            if (isMiniProgramToken && !redisExists) {
                log.warn("JWT token有效但Redis session不存在, token: {}", token);
                return new TokenValidResult(false);
            }

            return new TokenValidResult(redisExists || !isMiniProgramToken);

        } catch (Exception e) {
            log.error("验证token异常, token: {}", token, e);
            return new TokenValidResult(false);
        }
    }


    /**
     * 解密用户信息
     */
    public WxMaUserInfo decryptUserInfo(String encryptedData, String iv) {
        String token = "";
        WxSessionInfo sessionInfo = getSessionInfo(token);
        if (sessionInfo == null) {
            throw new BusinessException("INVALID_TOKEN", "登录态无效或已过期");
        }

        try {
            WxMaUserService userService = wxMaService.getUserService();
            WxMaUserInfo userInfo = userService.getUserInfo(sessionInfo.getSessionKey(), encryptedData, iv);
            log.info("解密用户信息成功, openid: {}", sessionInfo.getOpenid());
            return userInfo;
        } catch (Exception e) {
            log.error("解密用户信息失败, openid: {}", sessionInfo.getOpenid(), e);
            throw new BusinessException("DECRYPT_USER_INFO_FAILED", "解密用户信息失败");
        }
    }



    private String buildUserSessionKey(String openid) {
        return "wx:user:sessions:" + openid;
    }

    /**
     * 刷新token
     */
    public TokenRefreshResult refreshToken(String oldToken) {
        WxSessionInfo sessionInfo = getSessionInfo(oldToken);
        if (sessionInfo == null) {
            throw new RuntimeException("token无效");
        }
        // 生成新token
        String newToken = jwtUtil.refreshToken(oldToken);
        sessionInfo.setToken(newToken);
        // 更新Redis
        redisTemplate.delete(buildSessionKey(oldToken));
        redisTemplate.opsForValue().set(
                buildSessionKey(newToken),
                sessionInfo,
                SESSION_EXPIRE,
                TimeUnit.SECONDS
        );

        return new TokenRefreshResult(newToken,SESSION_EXPIRE);
    }
}