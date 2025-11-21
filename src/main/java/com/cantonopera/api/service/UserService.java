package com.cantonopera.api.service;

import com.cantonopera.api.entity.City;
import com.cantonopera.api.entity.User;
import com.cantonopera.api.repository.CityRepository;
import com.cantonopera.api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final CityRepository cityRepository;

    @Transactional(readOnly = true)
    public List<User> listAll() {
        return userRepository.findAll();
    }

    @Transactional(readOnly = true)
    public User getById(Integer id) {
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("用户不存在"));
    }

    @Transactional
    public User create(User user) {
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new RuntimeException("用户名已存在");
        }
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("邮箱已存在");
        }
        if (user.getCity() != null && user.getCity().getId() != null) {
            City city = cityRepository.findById(user.getCity().getId()).orElseThrow(() -> new RuntimeException("城市不存在"));
            user.setCity(city);
        }
        return userRepository.save(user);
    }

    @Transactional
    public User update(Integer id, User update) {
        User existing = getById(id);
        if (update.getUsername() != null) existing.setUsername(update.getUsername());
        if (update.getEmail() != null) existing.setEmail(update.getEmail());
        if (update.getRole() != null) existing.setRole(update.getRole());
        if (update.getIsActive() != null) existing.setIsActive(update.getIsActive());
        if (update.getCity() != null && update.getCity().getId() != null) {
            City city = cityRepository.findById(update.getCity().getId()).orElseThrow(() -> new RuntimeException("城市不存在"));
            existing.setCity(city);
        }
        return userRepository.save(existing);
    }

    @Transactional
    public void delete(Integer id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("用户不存在");
        }
        userRepository.deleteById(id);
    }
}
