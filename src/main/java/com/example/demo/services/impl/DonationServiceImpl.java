package com.example.demo.services.impl;

import com.example.demo.dto.request.DonationRequestDto;
import com.example.demo.dto.response.DonationResponseDto;
import com.example.demo.entity.CharityBox;
import com.example.demo.entity.Donation;
import com.example.demo.mapper.DonationMapper;
import com.example.demo.repositories.CharityBoxRepository;
import com.example.demo.repositories.DonationRepository;
import com.example.demo.services.DonationService;
import com.example.demo.services.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DonationServiceImpl implements DonationService {

    private final DonationRepository donationRepository;
    private final CharityBoxRepository charityBoxRepository;
    private final DonationMapper donationMapper;
    private final UserService userService;

    @Override
    @Transactional
    public DonationResponseDto makeDonation(DonationRequestDto dto) {

        if(!userService.getCurrentUser().isEnabled()){
            throw new RuntimeException("User is blocked");
        }

        CharityBox box = charityBoxRepository.findById(dto.getCharityBoxId()).orElseThrow();
        if (box.getStatus().equals("COMPLETED")) {
            throw new RuntimeException("This charity box is already completed");
        }
        if(!userService.getCurrentUser().isEnabled()){
            throw new RuntimeException("User is blocked");
        }
        if (dto.getAmount() == null || dto.getAmount() <= 0) {
            throw new RuntimeException("Invalid donation amount");
        }

        Donation donation = new Donation();
        donation.setAmount(dto.getAmount());
        donation.setDonatedAt(LocalDateTime.now());
        donation.setCharityBox(box);
        donation.setUser(userService.getCurrentUser());


        box.setCurrentAmount(box.getCurrentAmount() + dto.getAmount());
        if (box.getCurrentAmount() >= box.getGoalAmount()) {
            box.setStatus("COMPLETED");
        }

        charityBoxRepository.save(box);
        return donationMapper.toDto(donationRepository.save(donation));
    }


    @Override
    public List<DonationResponseDto> getMyDonations() {
        return donationMapper.toDtoList(donationRepository.findAllByUserId(userService.getCurrentUser().getId()));
    }



}