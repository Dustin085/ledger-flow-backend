package org.example.ledgerflow.controller;

import jakarta.validation.Valid;
import org.example.ledgerflow.dto.LoginRequest;
import org.example.ledgerflow.dto.RegisterRequest;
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
     *  註冊 API 接口，利用 @Valid 驗證 前端傳送過來的 DTO
     * */
    @PostMapping("/register")
    public ResponseEntity<?> registerMember(@Valid @RequestBody RegisterRequest request) {
        try{
            // 利用 DTO 加上驗證，安全方便
            Member registerMember = memberService.register(
                    request.getEmail(),
                    request.getPassword(),
                    request.getName()
            );
            return ResponseEntity.ok(registerMember);
        }catch (RuntimeException e){
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    /*
     *  登入 API 接口
     * */
//    @PostMapping("/login")
//    public ResponseEntity<?> loginMember(@Valid @RequestBody LoginRequest request){
//        try{
//
//        } catch (RuntimeException e) {
//
//        }
//    }
}
