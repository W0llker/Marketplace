package ru.petproect.marketplace.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import ru.petproect.marketplace.dto.user.UserRequest;
import ru.petproect.marketplace.service.EmailService;
import ru.petproect.marketplace.service.UserService;

import java.util.UUID;

@RestController("/marketplace")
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

        var cheakUser = userService.findByEmail(request.getEmail());

        if (cheakUser != null) {
            if (cheakUser.isVerified()) {
                return ResponseEntity.badRequest().body("Уже создан пользователь с таким email");
            } else {
                String verificationToken = "12345678";
                request.setId(cheakUser.getId());
                request.setLogin(cheakUser.getLogin());
                request.setPassword(cheakUser.getPassword());
                request.setRegion(cheakUser.getRegion());
                request.setVerificationCode(verificationToken);
                userService.update(request);
                emailService.sendVerificationEmail(request.getEmail(), verificationToken);
                //send email
                return ResponseEntity.ok("Повторно отправили письмо на ваш email для подтверждения");
            }
        }
        request.setPassword(passwordEncoder.encode(request.getPassword()));
        String verificationToken = "12345678";
        request.setVerificationCode(verificationToken);
        userService.save(request);
        emailService.sendVerificationEmail(request.getEmail(), verificationToken);
        return ResponseEntity.ok("Регистрация отправлена. Проверьте почту для подтверждения");
    }
}
