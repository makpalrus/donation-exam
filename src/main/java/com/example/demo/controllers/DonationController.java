package com.example.demo.controllers;
import com.example.demo.dto.request.DonationRequestDto;
import com.example.demo.dto.response.DonationResponseDto;
import com.example.demo.services.DonationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/donations")
@RequiredArgsConstructor
public class DonationController {

    private final DonationService donationService;

    @PostMapping
    public DonationResponseDto donate(@RequestBody DonationRequestDto dto) {
        return donationService.makeDonation(dto);
    }

    @GetMapping("/my")
    public List<DonationResponseDto> getMyHistory() {
        return donationService.getMyDonations();
    }
}