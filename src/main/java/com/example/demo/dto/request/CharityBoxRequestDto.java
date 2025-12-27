package com.example.demo.dto.request;
import lombok.Data;

@Data
public class CharityBoxRequestDto {
    private String title;
    private String description;
    private Double goalAmount;
    private Long categoryId;
}
