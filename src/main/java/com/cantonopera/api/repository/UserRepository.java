package com.cantonopera.api.repository;

import com.cantonopera.api.entity.User;
import com.cantonopera.api.entity.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 用户数据访问接口
 */
@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    /**
     * 根据用户名查找用户
     */
    Optional<User> findByUsername(String username);

    /**
     * 根据邮箱查找用户
     */
    Optional<User> findByEmail(String email);

    /**
     * 根据用户名或邮箱查找用户
     */
    Optional<User> findByUsernameOrEmail(String username, String email);

    /**
     * 检查用户名是否存在
     */
    boolean existsByUsername(String username);

    /**
     * 检查邮箱是否存在
     */
    boolean existsByEmail(String email);

    /**
     * 根据角色查询用户
     */
    List<User> findByRole(UserRole role);

    /**
     * 查询启用的用户
     */
    List<User> findByIsActiveTrue();

    /**
     * 根据城市ID查询用户
     */
    List<User> findByCityId(Integer cityId);

    /**
     * 根据角色和城市查询用户
     */
    List<User> findByRoleAndCityId(UserRole role, Integer cityId);

    /**
     * 查询用户详情（立即加载城市信息）
     */
    @Query("SELECT u FROM User u LEFT JOIN FETCH u.city WHERE u.id = :id")
    Optional<User> findByIdWithCity(@Param("id") Integer id);
}