package dev.xin.demo_todo_app.modules.user;

import java.util.UUID;

import org.springframework.stereotype.Service;

import dev.xin.demo_todo_app.modules.user.dto.UserResponseDTO;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserResponseDTO getOrCreateUser(UUID id, String email) {
        User profile = userRepository.findById(id)
                .orElseGet(() -> {
                    User newUser = new User();
                    newUser.setId(id);
                    newUser.setEmail(email);
                    return userRepository.save(newUser);
                });

        return userMapper.toDto(profile);
    }
}
