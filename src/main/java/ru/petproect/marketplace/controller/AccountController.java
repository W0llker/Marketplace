package ru.petproect.marketplace.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;
import ru.petproect.marketplace.dto.user.login.LoginRequest;
import ru.petproect.marketplace.dto.user.login.LoginResponse;
import ru.petproect.marketplace.dto.user.registration.AccountRequest;
import ru.petproect.marketplace.service.EmailService;
import ru.petproect.marketplace.service.AccountService;
import ru.petproect.marketplace.utils.JwtTokenUtil;

@RestController
@RequestMapping("/marketplace")
public class AccountController {
    @Autowired
    private AccountService accountService;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;
    @Autowired
    private EmailService emailService;
    @Autowired
    private JwtTokenUtil jwtTokenUtil;
    @Autowired
    private AuthenticationManager authenticationManager;

    //todo добавить проверку уникального логина
    @PostMapping("/registration")
    public ResponseEntity<String> registration(@RequestBody AccountRequest request) {

        var checkUser = accountService.findByEmail(request.getEmail());

        if (checkUser != null) {
            if (checkUser.isVerified()) {
                return ResponseEntity.badRequest().body("Уже создан пользователь с таким email");
            } else {
                String verificationToken = JwtTokenUtil.generateToken(request.getEmail());
                accountService.updateVerificationToken(checkUser.getId(), verificationToken);
                emailService.sendVerificationEmail(request.getEmail(), verificationToken);
                return ResponseEntity.ok("Повторно отправили письмо на ваш email для подтверждения");
            }
        }
        request.setPassword(passwordEncoder.encode(request.getPassword()));
        String verificationToken = JwtTokenUtil.generateToken(request.getEmail());
        request.setVerificationToken(verificationToken);
        accountService.save(request);
        emailService.sendVerificationEmail(request.getEmail(), verificationToken);
        return ResponseEntity.ok("Регистрация отправлена. Проверьте почту для подтверждения");
    }

    @GetMapping("/verify")
    public ResponseEntity<?> verifyUser(@RequestParam("token") String token) {
        var emailString = jwtTokenUtil.extractEmail(token);
        var userEmail = accountService.findByEmail(emailString);

        if (userEmail == null || userEmail.getVerificationToken() == null)
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("TOKEN EXPIRED");
        else if (!jwtTokenUtil.validateToken(token) || userEmail.getVerificationToken().equals(token))
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("TOKEN EXPIRED");
        accountService.updateAccountVerified(userEmail.getId());

        return ResponseEntity.ok("VERIFIED ACCOUNT");
    }

    @GetMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.email(), loginRequest.password()));
        String token = JwtTokenUtil.generateToken(loginRequest.email());

        return ResponseEntity.ok(new LoginResponse(token));
    }
}
