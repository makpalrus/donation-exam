package com.example.demo.dto.request;

import lombok.Data;
@Data
public class DonationRequestDto {
    private Double amount;
    private Long charityBoxId;
}