package org.example.ledgerflow.service;

import org.example.ledgerflow.dto.auth.MemberResponse;
import org.example.ledgerflow.model.Member;
import org.example.ledgerflow.repository.MemberRepository;
import org.example.ledgerflow.security.JwtProvider;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class MemberService {

    private final MemberRepository memberRepository;
    private final JwtProvider jwtProvider;

    // 建構子注入 memberRepository
    public MemberService(
            MemberRepository memberRepository,
            JwtProvider jwtProvider
    ) {
        this.memberRepository = memberRepository;
        this.jwtProvider = jwtProvider;
    }

    /*
     *  取得 Member Entity => 內部使用
     * */
    // @Transactional，會將函式內的 資料庫 操作整合，不是全部成功、就是全部失敗，保證資料一致性
    // readOnly = true，最佳化用途，告訴 Hibernate 這裡只會查詢不會修改刪除，不需要花力氣追蹤 Entity 是否被修改
    @Transactional(readOnly = true)
    public Member getMemberEntity(Integer id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("找不到使用者"));
    }

    /*
     *  會員註冊邏輯
     * */
    @Transactional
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
    @Transactional(readOnly = true)
    public String login(String email, String password) {
        // 確認使用者是否存在
        Member member = memberRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("帳號或密碼錯誤"));

        // 比對前端傳送的明文密碼與資料庫內的 hash 密碼
        if (!BCrypt.checkpw(password, member.getPasswordHash())) {
            throw new RuntimeException("帳號或密碼錯誤");
        }

        // 密碼驗證通過後，簽發一張 JWT
        return jwtProvider.generateToken(member.getId(), member.getEmail());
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
