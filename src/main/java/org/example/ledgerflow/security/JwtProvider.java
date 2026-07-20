package org.example.ledgerflow.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Optional;

@Component
public class JwtProvider {

    // 新版 JJWT 已經不希望直接使用 String，而是使用 SecretKey
    private final SecretKey key;

    // JWT 密鑰，透過 @Value 讀取 application.yml 裡面的配置
    public JwtProvider(@Value("${app.jwt.secret}") String JWT_SECRET) {
        // getBytes 會將字串變成位元組(byte array)
        // Keys.hmacShaKeyFor 會將 byte[] 變成 SecretKey
        this.key = Keys.hmacShaKeyFor(JWT_SECRET.getBytes(StandardCharsets.UTF_8));
    }

    // Token 有效期限設定為 7 天
    private final long EXPIRATION_TIME = 1000 * 60 * 60 * 24 * 7;

    /*
     *  把已經驗證過的使用者資訊，依照 JWT 格式包裝成一個 Token (供 Member 登入成功時呼叫)
     * */
    public String generateToken(Integer memberId, String email) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + EXPIRATION_TIME);

        return Jwts.builder()
                // subject 通常放 User ID, Member ID, Account ID
                .subject(String.valueOf(memberId)) // 把 Member ID 塞到 Subject
                // 自訂 claim，可以放除了標準欄位之外的資料，例如 claim("role", "ADMIN"), claim("groupId", 5)等等
                .claim("email", email)
                // 發行時間
                .issuedAt(now)
                // 過期時間
                .expiration(expiryDate)
                // 利用 SecretKey 簽名
                .signWith(key)
                // 產生 JWT 字串
                .compact();
    }

    /*
     *  解析 Token 並回傳 Optional<Claims>
     * */
    public Optional<Claims> parseClaims(String token) {
        try {
            Claims claims = Jwts.parser()
                    // 使用哪個 key 來解析
                    .verifyWith(key)
                    // 建立 parser (解析器)
                    .build()
                    // 開始解析
                    .parseSignedClaims(token)
                    // 取得 claims
                    .getPayload();

            return Optional.of(claims);
        } catch (Exception e) {
            // 包含 ExpiredJwtException, MalformedJwtException 等
            return Optional.empty();
        }
    }
}
