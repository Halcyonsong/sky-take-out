package com.sky.interceptor;

import com.sky.properties.JwtProperties;
import com.sky.utils.JwtUtil;
import com.sky.utils.ThreadLocalUtil;
import com.sky.utils.context.UserContext;
import com.sky.utils.rediskey.TokenCacheKey;
import jakarta.annotation.Nonnull;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Map;

import static com.sky.constant.GlobalConstant.JwtClaims.EMP_ID;
import static com.sky.constant.GlobalConstant.Message.TOKEN_ERROR;


@Component
@Slf4j
@RequiredArgsConstructor
public class JwtTokenAdminInterceptor implements HandlerInterceptor {

    private final JwtProperties jwtProperties;
    private final JwtUtil jwtUtil;
    private final StringRedisTemplate stringRedisTemplate;
    private final TokenCacheKey tokenCacheKey;


    @Override
    public boolean preHandle(@NonNull HttpServletRequest request,
                             @NonNull HttpServletResponse response,
                             @NonNull Object handler) {
        // 判断当前拦截到的是Controller的方法还是其他资源
        if (!(handler instanceof HandlerMethod)) {
            // 当前拦截到的不是动态方法，直接放行
            return true;
        }

        String token = request.getHeader(jwtProperties.getAdminTokenName());
        Boolean hasKey = stringRedisTemplate.hasKey(tokenCacheKey.getKey(token));
        if (!hasKey) {
            // Redis 里没有！说明可能被注销了、踢下线了，或者过期了
            throw new RuntimeException(TOKEN_ERROR);
        }
        try {
            log.info("jwt校验:{}", token);
            Map<String, Object> claims = jwtUtil.parseToken(token);

            // 获取员工 ID (注意 Auth0 解析出来的数字类型通常是 Integer 或 Double，需要安全转换)
            Object empIdObj = claims.get(EMP_ID);
            Long empId = Long.valueOf(empIdObj.toString());

            log.info("当前员工id：{}", empId);

            UserContext userContext = new UserContext();
            userContext.setUserId(empId);
            ThreadLocalUtil.set(userContext);

            // 放行
            return true;
        } catch (Exception ex) {
            log.error("jwt校验失败: {}", ex.getMessage());
            response.setStatus(401);
            return false;
        }
    }

    @Override
    public void afterCompletion(@Nonnull HttpServletRequest request,
                                @Nonnull HttpServletResponse response,
                                @Nonnull Object handler, Exception ex) {
        ThreadLocalUtil.remove();
    }
}