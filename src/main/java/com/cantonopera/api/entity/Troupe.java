package com.cantonopera.api.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * 演出团体实体
 */
@Entity
@Table(name = "troupes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = {"city"})  // 排除关联对象
public class Troupe extends BaseEntity {

    @Column(nullable = false, unique = true, length = 255)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "city_id")
    private City city;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "contact_phone", length = 20)
    private String contactPhone;

    @Column(name = "contact_email", length = 100)
    private String contactEmail;

    @Column(name = "established_year")
    private Integer establishedYear;

    @Column(name = "is_active")
    private Boolean isActive = true;
}