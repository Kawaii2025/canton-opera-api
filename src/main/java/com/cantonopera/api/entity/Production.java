package com.cantonopera.api.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * 演出作品/剧目实体
 */
@Entity
@Table(name = "productions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Production extends BaseEntity {

    @Column(nullable = false, length = 255)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(length = 100)
    private String genre;

    @Column
    private Integer duration;

    @Column(name = "cast_info", columnDefinition = "TEXT")
    private String castInfo;

    @Column(length = 100)
    private String director;
}