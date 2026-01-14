package com.ariabagas.newwallet.service;

import com.ariabagas.newwallet.dto.request.LoginRequest;
import com.ariabagas.newwallet.dto.response.JwtResponse;
import com.ariabagas.newwallet.entity.User;
import com.ariabagas.newwallet.entity.Wallet;
import com.ariabagas.newwallet.repository.UserRepository;
import com.ariabagas.newwallet.repository.WalletRepository;
import com.ariabagas.newwallet.security.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final WalletRepository walletRepository;
    private final PasswordEncoder encoder;
    private final JwtUtils jwtUtils;

    @Transactional
    public void register(LoginRequest request) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("Username is already taken!");
        }

        User user = User.builder()
                .username(request.getUsername())
                .password(encoder.encode(request.getPassword()))
                .role("ROLE_USER")
                .build();

        userRepository.save(user);
        walletRepository.save(Wallet.builder().balance(0.0).user(user).build());
    }

    public JwtResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

        String jwt = jwtUtils.generateToken(authentication);
        return new JwtResponse(jwt, request.getUsername());
    }
}