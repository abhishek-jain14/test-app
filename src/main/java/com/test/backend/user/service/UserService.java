package com.test.backend.user.service;

import com.test.backend.exception.BadRequestException;
import com.test.backend.exception.ResourceNotFoundException;
import com.test.backend.user.dto.UserRequest;
import com.test.backend.user.entity.User;
import com.test.backend.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("User", id));
    }

    @Transactional
    public User create(UserRequest req) {
        userRepository.findByEmail(req.email()).ifPresent(u -> {
            throw new BadRequestException("Email already registered: " + req.email());
        });
        User user = new User();
        user.setEmail(req.email());
        user.setFullName(req.fullName());
        // NOTE: plug in a real password encoder (e.g. BCryptPasswordEncoder) before production use.
        user.setPasswordHash(req.password());
        return userRepository.save(user);
    }

    @Transactional
    public void delete(Long id) {
        if (!userRepository.existsById(id)) {
            throw ResourceNotFoundException.of("User", id);
        }
        userRepository.deleteById(id);
    }
}
