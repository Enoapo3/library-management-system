package com.turkcell.intro.web.controller;

import com.turkcell.intro.web.dto.auth.request.LoginRequest;
import com.turkcell.intro.web.dto.auth.response.LoginResponse;
import com.turkcell.intro.web.entity.Member;
import com.turkcell.intro.web.repository.MemberRepository;
import com.turkcell.intro.web.core.jwt.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    
    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;
    
    public AuthController(
            MemberRepository memberRepository, 
            PasswordEncoder passwordEncoder,
            JwtUtil jwtUtil,
            AuthenticationManager authenticationManager) {
        this.memberRepository = memberRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
        this.authenticationManager = authenticationManager;
    }
    
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        try {
            // Spring Security ile kimlik doğrulama
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                    loginRequest.getEmail(),
                    loginRequest.getPassword()
                )
            );
            
            // Kimlik doğrulama başarılıysa güvenlik bağlamına ayarla
            SecurityContextHolder.getContext().setAuthentication(authentication);
            
            // Üye bilgilerini al
            Member member = memberRepository.findByEmail(loginRequest.getEmail())
                    .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı"));
            
            // JWT token oluştur
            String token = jwtUtil.generateToken(member.getEmail());
            
            // Başarılı yanıt döner
            LoginResponse response = new LoginResponse(
                    token,
                    member.getId(),
                    member.getFirstName(),
                    member.getLastName(),
                    member.getEmail()
            );
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new LoginResponse("Geçersiz e-posta veya şifre", 0, "", "", ""));
        }
    }
    
    @PostMapping("/logout")
    public ResponseEntity<String> logout() {
        // JWT tabanlı sistemde token geçersiz kılınması gerekir
        // Gerçek uygulamada token blacklist'e eklenebilir
        return ResponseEntity.ok("Çıkış başarılı");
    }
}