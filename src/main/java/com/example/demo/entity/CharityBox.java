package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_charity_boxes")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CharityBox extends BaseEntity {

    private String title;
    private String description;
    private Double goalAmount;
    private Double currentAmount;
    private String status;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    @ManyToOne
    @JoinColumn(name = "creator_id")
    private User creator;
}
