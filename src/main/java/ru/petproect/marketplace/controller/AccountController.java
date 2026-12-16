package ru.petproect.marketplace.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.petproect.marketplace.dto.user.UserRequest;
import ru.petproect.marketplace.service.EmailService;
import ru.petproect.marketplace.service.UserService;
import ru.petproect.marketplace.utils.JwtTokenUtil;

@RestController
@RequestMapping("/marketplace")
public class AccountController {
    @Autowired
    private UserService userService;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;
    @Autowired
    private EmailService emailService;

    //todo добавить проверку уникального логина
    @PostMapping("/registration")
    public ResponseEntity<String> registration(@RequestBody UserRequest request) {

        var checkUser = userService.findByEmail(request.getEmail());

        if (checkUser != null) {
            if (checkUser.isVerified()) {
                return ResponseEntity.badRequest().body("Уже создан пользователь с таким email");
            } else {
                String verificationToken = JwtTokenUtil.generateToken(request.getEmail());
                userService.updateVerificationToken(checkUser.getId(), verificationToken);
                emailService.sendVerificationEmail(request.getEmail(), verificationToken);
                return ResponseEntity.ok("Повторно отправили письмо на ваш email для подтверждения");
            }
        }
        request.setPassword(passwordEncoder.encode(request.getPassword()));
        String verificationToken = JwtTokenUtil.generateToken(request.getEmail());
        request.setVerificationToken(verificationToken);
        userService.save(request);
        emailService.sendVerificationEmail(request.getEmail(), verificationToken);
        return ResponseEntity.ok("Регистрация отправлена. Проверьте почту для подтверждения");
    }
}
