package com.youssef.recommendationservice.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "recommendations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Recommendation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long recommendationId;

    @Column(nullable = false)
    private Long productId;

    @Column(nullable = false)
    private String author;

    @Column(nullable = false)
    private Integer rate;

    @Column(nullable = false, length = 1000)
    private String content;
}