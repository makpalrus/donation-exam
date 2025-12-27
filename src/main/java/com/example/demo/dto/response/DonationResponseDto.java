package com.example.demo.dto.response;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class DonationResponseDto {
    private Long id;
    private Double amount;
    private LocalDateTime donatedAt;
    private String charityBoxTitle;
    private String userName;
}
