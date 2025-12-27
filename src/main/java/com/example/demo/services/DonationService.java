package com.example.demo.services;


import com.example.demo.dto.request.DonationRequestDto;
import com.example.demo.dto.response.DonationResponseDto;

import java.util.List;

public interface DonationService {
    DonationResponseDto makeDonation(DonationRequestDto dto);
    List<DonationResponseDto> getMyDonations();
}