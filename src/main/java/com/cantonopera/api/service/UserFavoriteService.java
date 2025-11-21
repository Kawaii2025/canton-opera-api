package com.cantonopera.api.service;

import com.cantonopera.api.entity.Performance;
import com.cantonopera.api.entity.User;
import com.cantonopera.api.entity.UserFavorite;
import com.cantonopera.api.repository.PerformanceRepository;
import com.cantonopera.api.repository.UserFavoriteRepository;
import com.cantonopera.api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserFavoriteService {

    private final UserFavoriteRepository favoriteRepository;
    private final UserRepository userRepository;
    private final PerformanceRepository performanceRepository;

    @Transactional(readOnly = true)
    public List<UserFavorite> listByUser(Integer userId) {
        return favoriteRepository.findByUserIdWithPerformanceDetails(userId);
    }

    @Transactional
    public UserFavorite addFavorite(Integer userId, Integer performanceId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("用户不存在"));
        Performance p = performanceRepository.findById(performanceId).orElseThrow(() -> new RuntimeException("演出不存在"));
        if (favoriteRepository.existsByUserIdAndPerformanceId(userId, performanceId)) {
            throw new RuntimeException("已经收藏过该演出");
        }
        UserFavorite fav = UserFavorite.builder().user(user).performance(p).build();
        return favoriteRepository.save(fav);
    }

    @Transactional
    public void removeFavorite(Integer userId, Integer performanceId) {
        if (!favoriteRepository.existsByUserIdAndPerformanceId(userId, performanceId)) {
            throw new RuntimeException("收藏不存在");
        }
        favoriteRepository.deleteByUserIdAndPerformanceId(userId, performanceId);
    }
}
