package org.example.ledgerflow.security;

import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Optional;

@Component
public class JwtAuthFilter implements Filter {

    private final JwtProvider jwtProvider;

    public JwtAuthFilter(JwtProvider jwtProvider) {
        this.jwtProvider = jwtProvider;
    }

    // 在每個 Request 到達 Controller 之前，先檢查 JWT 是否合法，如果合法就把登入者的資訊放進 Request。
    // 流程： Client -> http request -> JwtAuthFilter -> Controller
    @Override
    public void doFilter(
            ServletRequest request,
            ServletResponse response,
            FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        String path = httpRequest.getRequestURI();

        // 白名單防線：註冊與登入 API 不需要 Token，直接放行！
        if (path.startsWith("/api/auth/")
                || path.equals("/api/members/register")
                || path.equals("/api/members/login")) {

            // chain.doFilter 代表可以交給下一個 filter/controller
            chain.doFilter(request, response);
            return;
        }

        // 從 Header 拔出 Authorization 欄位
        String authHeader = httpRequest.getHeader("Authorization");

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7); // 去除 "Bearer " 字段

            // 驗證 Token 合法性
            Optional<Claims> claimsOptional = jwtProvider.parseClaims(token);

            if (claimsOptional.isPresent()) {
                Claims claims = claimsOptional.get();
                Integer memberId = Integer.parseInt(claims.getSubject());

                // 核心：將解析出來的 memberId 注入 Request 屬性中！
                // 後續的 Controller 就能直接從 attribute 拔出來用
                httpRequest.setAttribute("currentMemberId", memberId);

                chain.doFilter(request, response);
                return;
            }
        }

        // 沒帶 Token 或 Token 壞掉，直接 401 Unauthorized，拒絕進入後端
        httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        httpResponse.setContentType("application/json;charset=UTF-8");
        httpResponse.getWriter().write("{\"error\": \"未經授權的請求，請先登入。\"}");
        // 因為沒有 doFilter 所以不會再傳到下一個 filter/contorller 而是直接回傳 response
    }
}
