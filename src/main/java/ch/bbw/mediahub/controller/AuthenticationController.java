package ch.bbw.mediahub.controller;

import ch.bbw.mediahub.dto.AuthenticationDto;
import ch.bbw.mediahub.dto.RegisterDto;
import ch.bbw.mediahub.dto.TokenDto;
import ch.bbw.mediahub.service.AuthenticationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    @Autowired
    public AuthenticationController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @GetMapping("/register/confirm/{token}")
    public ResponseEntity<?> confirm(@PathVariable UUID token) {
        return ResponseEntity.status(authenticationService.confirmRegistration(token)).build();
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody @Valid RegisterDto registerDto) {
        return ResponseEntity.status(authenticationService.registrateUser(registerDto)).build();
    }

    @PostMapping("/login")
    public ResponseEntity<TokenDto> login(@RequestBody AuthenticationDto authDto) {
        return authenticationService.authenticateUser(authDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED).build());
    }

    @GetMapping("/protected")
    public ResponseEntity<String> protectedResource() {
        return ResponseEntity.ok("Juhuu Token is valid");
    }
}
