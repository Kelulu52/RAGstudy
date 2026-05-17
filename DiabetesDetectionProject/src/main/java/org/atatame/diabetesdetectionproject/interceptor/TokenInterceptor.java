package org.atatame.diabetesdetectionproject.interceptor;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.atatame.diabetesdetectionproject.result.Result;
import org.atatame.diabetesdetectionproject.result.ResultEnum;
import org.atatame.diabetesdetectionproject.utils.jwtUtil;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;
@Component
public class TokenInterceptor implements HandlerInterceptor {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 1. 获取 Token
        String token = request.getHeader("Authorization");

        // 2. 检查 Token 是否存在
        if (token == null || token.isEmpty()) {
            sendErrorResponse(response, Result.error(ResultEnum.TOKEN_EMPTY));
            return false;
        }

        // 3. 验证 Token 是否有效
        if (!jwtUtil.validateToken(token)) {
            sendErrorResponse(response, Result.error(ResultEnum.TOKEN_NOT_VALIDATE));
            return false;
        }

        // 4. 如果是管理员接口，检查权限
        if (request.getRequestURI().startsWith("/user/admin")) {
            int role = jwtUtil.getParam("role", token, Integer.class);
            if (role <= 0) {
                sendErrorResponse(response, Result.error(ResultEnum.LIMITED_AUTHORITY));
                return false;
            }
        }
        // 5. 放行请求
        return true;
    }

    /**
     * 发送错误响应
     */
    private void sendErrorResponse(HttpServletResponse response, Result<?> result) throws IOException {
        response.setContentType("application/json;charset=UTF-8");
        response.setStatus(HttpServletResponse.SC_OK);
        response.getWriter().write(objectMapper.writeValueAsString(result));
    }
}