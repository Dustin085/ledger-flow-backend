package org.example.ledgerflow.controller;

import jakarta.validation.Valid;
import org.example.ledgerflow.dto.ErrorResponse;
import org.example.ledgerflow.dto.auth.LoginRequest;
import org.example.ledgerflow.dto.auth.MemberResponse;
import org.example.ledgerflow.dto.auth.RegisterRequest;
import org.example.ledgerflow.model.Member;
import org.example.ledgerflow.service.MemberService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

// 告訴 Spring 這是一個 API controller，所有方法回傳的資料都會自動轉成 JSON
@RestController
// 為這個類別裡的所有 API 設定統一的路由前綴
@RequestMapping("/api/auth")
// 允許跨域請求，Next 專案預設是使用 port 3000
@CrossOrigin(origins = "http://localhost:3000")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    /*
     *  註冊會員 API 接口，利用 @Valid 驗證 前端傳送過來的 DTO
     * */
    @PostMapping("/register")
    // 利用 DTO 加上驗證，安全方便
    public ResponseEntity<?> registerMember(@Valid @RequestBody RegisterRequest request) {
        try {
            // 回傳 MemberResponse 防止 password 被外洩
            MemberResponse response = memberService.register(
                    request.email(),
                    request.password(),
                    request.name()
            );
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    /*
     *  登入 API 接口
     * */
    @PostMapping("/login")
    public ResponseEntity<?> loginMember(@Valid @RequestBody LoginRequest request) {
        try {
            String token = memberService.login(request.email(), request.password());

            Map<String, String> response = new HashMap<>();
            response.put("token", token);
            response.put("message", "登入成功");

            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(401).body(new ErrorResponse(e.getMessage()));
        }
    }
}
