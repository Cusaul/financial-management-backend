package com.kira.developdatamodel.util;

import com.kira.developdatamodel.exception.jwtexception.JwtException;
import io.jsonwebtoken.*;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


import java.util.Date;
import java.util.HashMap;
import java.util.Map;


@Component
public class JwtUtil {

    // 从配置文件注入JWT过期时间（小时）
    @Value("${spring.jwt.expiration.hours}")
    private long expirationHours;

    // 从配置文件注入JWT密钥
    @Value("${spring.jwt.secret.key}")
    private String secretKey;

    /**
     * 生成JWT令牌
     * @param userId 用户ID
     * @return JWT令牌
     */
    public String generateToken(Long userId) {
        // 设置过期时间
        Date expiryDate = new Date(System.currentTimeMillis() + expirationHours * 60 * 60 * 1000);

        // 设置JWT的payload
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", userId);

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(String.valueOf(userId))
                .setIssuedAt(new Date())
                .setExpiration(expiryDate)
                .signWith(SignatureAlgorithm.HS512, secretKey)
                .compact();
    }

    /**
     * 解析JWT令牌
     * @param token JWT令牌
     * @return 包含的信息
     * @throws JwtException JWT异常
     */
    public Claims parseToken(String token) throws JwtException {
        if (StringUtils.isEmpty(token)) {
            throw new JwtException("Token为空");
        }

        try {
            return Jwts.parser()
                    .setSigningKey(secretKey)
                    .parseClaimsJws(token)
                    .getBody();
        } catch (ExpiredJwtException e) {
            throw new JwtException("Token已过期");
        } catch (UnsupportedJwtException e) {
            throw new JwtException("不支持的Token格式");
        } catch (MalformedJwtException e) {
            throw new JwtException("Token格式错误");
        } catch (IllegalArgumentException e) {
            throw new JwtException("Token参数错误");
        } catch (JwtException e) {
            // 捕获所有JWT相关异常
            if (e.getMessage().contains("signature")) {
                throw new JwtException("Token签名错误");
            }
            throw new JwtException("Token解析失败: " + e.getMessage());
        }
    }

    /**
     * 从Token中获取用户ID
     * @param token JWT令牌
     * @return 用户ID
     */
    public Long getUserIdFromToken(String token) {
        Claims claims = parseToken(token);
        return Long.parseLong(claims.getSubject());
    }

    /**
     * 验证Token是否有效
     * @param token JWT令牌
     * @return 是否有效
     */
    public boolean validateToken(String token) {
        try {
            parseToken(token);
            return true;
        } catch (JwtException e) {
            return false;
        }
    }
}