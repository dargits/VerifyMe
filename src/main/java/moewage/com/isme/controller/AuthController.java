package moewage.com.isme.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import moewage.com.isme.dto.request.UserRequest;
import moewage.com.isme.dto.response.BaseResponse;
import moewage.com.isme.service.impl.UserServiceImpl;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final UserServiceImpl userService;

    public AuthController(UserServiceImpl userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<BaseResponse<String>> register(@RequestBody UserRequest user) {
        BaseResponse<String> response = userService.register(user);
        if (!"Success".equals(response.getData())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
        return ResponseEntity.ok().body(response);
    }
    
    @PostMapping("/login")
    public ResponseEntity<BaseResponse<String>> login(@RequestBody UserRequest user) {
        BaseResponse<String> response = userService.login(user);
        if (!"Success".equals(response.getData())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
        return ResponseEntity.ok().body(response);
    }
}
