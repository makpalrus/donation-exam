package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "t_donations")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Donation extends BaseEntity{

    private Double amount;
    private LocalDateTime donatedAt;

    @ManyToOne
    @JoinColumn(name = "charity_box_id")
    private CharityBox charityBox;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
