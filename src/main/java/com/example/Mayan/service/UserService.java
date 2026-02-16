package com.example.Mayan.service;


import com.example.Mayan.dto.UserRegisterDTO;
import com.example.Mayan.dto.UserResponseDTO;
import com.example.Mayan.entity.User;
import com.example.Mayan.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder encoder;

    public UserResponseDTO register(UserRegisterDTO dto) {
        User user = User.builder()
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .passwordHash(encoder.encode(dto.getPassword()))
                .firstName(dto.getFirstName())
                .build();

        User saved = userRepository.save(user);

        UserResponseDTO res = new UserResponseDTO();
        res.setUserId(saved.getUserId());
        res.setEmail(saved.getEmail());
        res.setVerified(saved.getIsVerified());
        return res;
    }
}

