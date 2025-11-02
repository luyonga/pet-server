package com.project.pet.auth.config;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTDecodeException;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * JWT工具类
 */
@Component
public class JwtUtil {
    private final String secret = "pet";
    private final Long expiration = 24 * 60 * 60 * 1000L;

    /**
     * 生成用户名密码登录的token
     */
    public String generateToken(String username) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expiration);

        Algorithm algorithm = Algorithm.HMAC256(secret);

        return JWT.create()
                .withSubject(username)
                .withIssuedAt(now)
                .withExpiresAt(expiryDate)
                .withClaim("loginType", "password") // 标记登录类型
                .sign(algorithm);
    }

    /**
     * 生成小程序登录的token
     */
    public String generateMiniProgramToken(String openid) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expiration);

        Algorithm algorithm = Algorithm.HMAC256(secret);

        return JWT.create()
                .withSubject(openid)
                .withIssuedAt(now)
                .withExpiresAt(expiryDate)
                .withClaim("openid", openid)
                .withClaim("loginType", "miniprogram")
                .sign(algorithm);
    }

    /**
     * 根据token解析用户名
     */
    public String getUsernameFromToken(String token) {
        try {
            DecodedJWT jwt = JWT.decode(token);
            return jwt.getSubject();
        } catch (JWTDecodeException e) {
            return null;
        }
    }

    /**
     * 从token中获取openid
     */
    public String getOpenidFromToken(String token) {
        try {
            DecodedJWT jwt = JWT.decode(token);
            return jwt.getClaim("openid").asString();
        } catch (JWTDecodeException e) {
            return null;
        }
    }

    /**
     * 从token中获取sessionKey
     */
    public String getSessionKeyFromToken(String token) {
        try {
            DecodedJWT jwt = JWT.decode(token);
            return jwt.getClaim("sessionKey").asString();
        } catch (JWTDecodeException e) {
            return null;
        }
    }

    /**
     * 获取登录类型
     */
    public String getLoginTypeFromToken(String token) {
        try {
            DecodedJWT jwt = JWT.decode(token);
            return jwt.getClaim("loginType").asString();
        } catch (JWTDecodeException e) {
            return null;
        }
    }

    /**
     * 验证是否为小程序登录的token
     */
    public boolean isMiniProgramToken(String token) {
        try {
            String loginType = getLoginTypeFromToken(token);
            return "miniprogram".equals(loginType);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * 判断token是否有效
     */
    public boolean isTokenValid(String token) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(secret);
            JWT.require(algorithm).build().verify(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * 刷新token
     */
    public String refreshToken(String token) {
        try {
            DecodedJWT jwt = JWT.decode(token);
            String subject = jwt.getSubject();
            String loginType = getLoginTypeFromToken(token);

            Algorithm algorithm = Algorithm.HMAC256(secret);
            Date now = new Date();
            Date expiryDate = new Date(now.getTime() + expiration);

            if ("miniprogram".equals(loginType)) {
                // 刷新小程序token - 不包含sessionKey
                String openid = jwt.getClaim("openid").asString();

                return JWT.create()
                        .withSubject(openid)
                        .withIssuedAt(now)
                        .withExpiresAt(expiryDate)
                        .withClaim("openid", openid)
                        .withClaim("loginType", "miniprogram")
                        .sign(algorithm);
            } else {
                // 刷新用户名密码token
                return JWT.create()
                        .withSubject(subject)
                        .withIssuedAt(now)
                        .withExpiresAt(expiryDate)
                        .withClaim("loginType", "password")
                        .sign(algorithm);
            }
        } catch (JWTDecodeException e) {
            return null;
        }
    }

    /**
     * 获取token中的所有claims
     */
    public Map<String, Object> getClaimsFromToken(String token) {
        try {
            DecodedJWT jwt = JWT.decode(token);
            Map<String, Object> claims = new HashMap<>();
            claims.put("subject", jwt.getSubject());
            claims.put("issuedAt", jwt.getIssuedAt());
            claims.put("expiresAt", jwt.getExpiresAt());
            claims.put("loginType", jwt.getClaim("loginType").asString());

            if (jwt.getClaim("openid") != null) {
                claims.put("openid", jwt.getClaim("openid").asString());
            }
            if (jwt.getClaim("sessionKey") != null) {
                claims.put("sessionKey", jwt.getClaim("sessionKey").asString());
            }

            return claims;
        } catch (JWTDecodeException e) {
            return new HashMap<>();
        }
    }
}