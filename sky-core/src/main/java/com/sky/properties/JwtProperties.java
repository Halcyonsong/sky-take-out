package com.sky.properties;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "sky.jwt")
@AllArgsConstructor
@Getter
public class JwtProperties {

    /**
     * 管理端员工生成jwt令牌相关配置
     */
    private final String adminSecretKey;
    private final long adminTtl;
    private final String adminTokenName;

    /**
     * 用户端微信用户生成jwt令牌相关配置
     */
    private final String userSecretKey;
    private final long userTtl;
    private final String userTokenName;

}
