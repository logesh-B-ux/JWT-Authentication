package dev.loki.HelloWorld.controller;

import dev.loki.HelloWorld.Utils.Jwtutils;
import dev.loki.HelloWorld.models.Users;
import dev.loki.HelloWorld.repository.UserRepository;
import dev.loki.HelloWorld.services.UserService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@AllArgsConstructor
@RequestMapping("/auth")
public class AuthController {
    private UserRepository userRepository;
    private UserService userService;
    private PasswordEncoder passwordEncoder;
    private Jwtutils jwtutils;

    @PostMapping("/register")
    public ResponseEntity<String> registeruser(@RequestBody Map<String,String> body){
        String email=body.get("email");
        String password= body.get("password");

        if (userRepository.findByEmail(email).isPresent()){
            return new ResponseEntity<>("Email already exists", HttpStatus.CONFLICT);
        }
        userService.createuser(Users.builder().email(email).Password(password).build());
        return new ResponseEntity<>("Successfully Registered",HttpStatus.ACCEPTED);

    }

    @PostMapping("/login")
    public ResponseEntity<?> loginuser(@RequestBody Map<String,String> body){
        String email=body.get("email");
        String password=body.get("password");

        var Useroptional=userRepository.findByEmail(email);
        if (Useroptional.isEmpty()){
            return new ResponseEntity<>("User Not Found",HttpStatus.UNAUTHORIZED);
        }
        Users users=Useroptional.get();
        if (!passwordEncoder.matches(password,users.getPassword())){
            return new ResponseEntity<>("Invalid User",HttpStatus.UNAUTHORIZED);
        }
        String token = jwtutils.generateToken(email);
        return ResponseEntity.ok(Map.of("token",token));
    }
}
