package org.example.ledgerflow.service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import org.example.ledgerflow.dto.auth.MemberResponse;
import org.example.ledgerflow.model.Member;
import org.example.ledgerflow.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;

@Service
public class MemberService {

    private final MemberRepository memberRepository;

    // JWT 密鑰，透過 @Value 讀取 application.yml 裡面的配置
    @Value("${app.jwt.secret}")
    private String JWT_SECRET;

    // 建構子注入 memberRepository
    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    /*
     *  取得 Member Entity => 內部使用
     * */
    public Member getMemberEntity(Integer id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("找不到使用者"));
    }

    /*
     *  會員註冊邏輯
     * */
    public MemberResponse register(String email, String password, String name) {
        // 檢查使用者是否已經存在
        Optional<Member> existingMember = memberRepository.findByEmail(email);
        if (existingMember.isPresent()) {
            throw new RuntimeException("該 Email 已經被註冊過了");
        }

        // 加密密碼，密碼絕對不明文存進資料庫！！
        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());

        // 建立新使用者(Member Object)
        Member newMember = Member.builder()
                .email(email)
                .passwordHash(hashedPassword)
                .name(name)
                .build();

        // 存入資料庫並回傳 newMember ， JPA 自動加上 created_at 和 id
        Member savedMember = memberRepository.save((newMember));

        return convertToResponse(savedMember);
    }

    /*
     *  會員登入邏輯 (成功時簽發 JWT)
     * */
    public String login(String email, String password) {
        // 確認使用者是否存在
        Member member = memberRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("帳號或密碼錯誤"));

        // 比對前端傳送的明文密碼與資料庫內的 hash 密碼
        if (!BCrypt.checkpw(password, member.getPasswordHash())) {
            throw new RuntimeException("帳號或密碼錯誤");
        }

        // 密碼驗證通過後，簽發一張 JWT
        return JWT.create()
                .withSubject(member.getEmail()) // 把 email 塞進 Token 的 Payload 中
                .withClaim("memberId", member.getId()) // 順便把 memberId 塞進去，方便前端撈取
                .withExpiresAt(new Date(System.currentTimeMillis() + 86400000)) // 1天後過期
                .sign(Algorithm.HMAC256(JWT_SECRET)); // 用密鑰進行簽章
    }

    private MemberResponse convertToResponse(Member member) {
        return new MemberResponse(
                member.getId(),
                member.getEmail(),
                member.getAvatarUrl(),
                member.getName(),
                member.getCreatedAt()
        );
    }
}
