package com.cantonopera.api.repository;

import com.cantonopera.api.entity.UserFavorite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 用户收藏数据访问接口
 */
@Repository
public interface UserFavoriteRepository extends JpaRepository<UserFavorite, Integer> {

    /**
     * 查询用户的所有收藏
     */
    List<UserFavorite> findByUserId(Integer userId);

    /**
     * 查询演出被收藏的记录
     */
    List<UserFavorite> findByPerformanceId(Integer performanceId);

    /**
     * 查询用户是否收藏了某个演出
     */
    Optional<UserFavorite> findByUserIdAndPerformanceId(Integer userId, Integer performanceId);

    /**
     * 检查用户是否收藏了某个演出
     */
    boolean existsByUserIdAndPerformanceId(Integer userId, Integer performanceId);

    /**
     * 删除用户的某个收藏
     */
    void deleteByUserIdAndPerformanceId(Integer userId, Integer performanceId);

    /**
     * 统计用户的收藏数量
     */
    long countByUserId(Integer userId);

    /**
     * 统计演出被收藏的次数
     */
    long countByPerformanceId(Integer performanceId);

    /**
     * 查询用户收藏的演出（立即加载演出详情）
     */
    @Query("SELECT uf FROM UserFavorite uf " +
            "LEFT JOIN FETCH uf.performance p " +
            "LEFT JOIN FETCH p.city " +
            "LEFT JOIN FETCH p.venue " +
            "LEFT JOIN FETCH p.troupe " +
            "LEFT JOIN FETCH p.production " +
            "WHERE uf.user.id = :userId " +
            "ORDER BY uf.createdAt DESC")
    List<UserFavorite> findByUserIdWithPerformanceDetails(@Param("userId") Integer userId);
}