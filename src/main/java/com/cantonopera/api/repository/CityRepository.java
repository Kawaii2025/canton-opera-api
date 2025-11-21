package com.cantonopera.api.repository;

import com.cantonopera.api.entity.City;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 城市数据访问接口
 */
@Repository
public interface CityRepository extends JpaRepository<City, Integer> {

    /**
     * 根据城市名称查找
     */
    Optional<City> findByName(String name);

    /**
     * 查询所有启用的城市
     */
    List<City> findByIsActiveTrue();

    /**
     * 根据省份查询城市
     */
    List<City> findByProvince(String province);

    /**
     * 模糊搜索城市名称
     */
    List<City> findByNameContaining(String keyword);

    /**
     * 检查城市名称是否存在
     */
    boolean existsByName(String name);
}