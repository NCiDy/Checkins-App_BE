package com.example.checkins.service;
import java.util.Optional;
import com.example.checkins.config.JwtProperties;
import com.example.checkins.dto.request.LoginRequest;
import com.example.checkins.dto.response.LoginResponse;
import com.example.checkins.entity.user.UserAuth;
import com.example.checkins.repository.UserAuthRepository;
import com.example.checkins.repository.UserRoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.example.checkins.repository.UserRepository;
import com.example.checkins.dto.request.RegisterRequest;
import com.example.checkins.entity.user.User;
import com.example.checkins.entity.user.UserAuth;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;



import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final UserAuthRepository userAuthRepository;
    private final JwtService jwtService;
    private final JwtProperties jwtProperties;
    private final UserRoleRepository userRoleRepository;
    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    /**
     * Login user and generate JWT token.
     *
     * @param request login request
     * @return LoginResponse
     */
    public LoginResponse login(LoginRequest request) {

        UserAuth auth = userAuthRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new RuntimeException("Invalid email or password"));

        boolean matched = passwordEncoder.matches(
                request.getPassword(),
                auth.getPassword()
        );

        if (!matched) {
            throw new RuntimeException("Invalid email or password");
        }

        List<String> roles = userRoleRepository.findRoleCodesByUserId(auth.getUserId());

        String token = jwtService.generateToken(
                auth.getUserId(),
                auth.getEmail(),
                roles
        );

        return LoginResponse.builder()
                .accessToken(token)
                .tokenType("Bearer")
                .expiresIn(jwtProperties.getExpireSeconds() * 1000)
                .build();
    }

    @Transactional
    public void register(RegisterRequest request) {

        System.out.println("STEP 1"); //debug

        Optional<UserAuth> exists =
                userAuthRepository.findByEmail(request.getEmail());

        if (exists.isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Email already exists"
            );
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setFull_name(request.getFull_name());
        user.setAvatar_url(request.getAvatar_url());
        user.setBio(request.getBio());

        int userId = userRepository.insertUser(user);

        System.out.println("STEP 3");

        userAuthRepository.insertAuth(
                userId,
                request.getEmail(),
                passwordEncoder.encode(request.getPassword())
        );

        System.out.println("DONE");
    }

}
