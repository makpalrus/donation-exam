package com.example.demo.dto.response;
import lombok.Data;

@Data
public class CharityBoxResponseDto {
    private Long id;
    private String title;
    private String description;
    private Double goalAmount;
    private Double currentAmount;
    private String status;
    private String categoryName;
    private String creatorFullName;
}