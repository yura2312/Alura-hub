package com.forumhub.api.security;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class AuthController {

    private final AuthenticationManager manager;
    private final UserService userService;
    private final TokenService tokenService;


    public AuthController(AuthenticationManager manager, UserService userService, TokenService tokenService) {
        this.manager = manager;
        this.userService = userService;
        this.tokenService = tokenService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserModel> register(@RequestBody RegisterRequest request) {
        userService.save(UserMapper.toUser(request));
        return ResponseEntity.ok().build();
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest loginRequest) {
        var authToken = new UsernamePasswordAuthenticationToken(loginRequest.username(), loginRequest.password());
        var auth = manager.authenticate(authToken);
        System.out.println(loginRequest.username());
        var userDetails = (UserDetailsImp) auth.getPrincipal();
        System.out.println(userDetails.getUser().getId());
        var jwt = tokenService.generateJWT(userDetails.getUser());

        return ResponseEntity.ok(jwt);
    }
}
