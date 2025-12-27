package com.example.demo.services;


import com.example.demo.dto.request.DonationRequestDto;
import com.example.demo.dto.response.DonationResponseDto;
import com.example.demo.services.DonationService;
import com.example.demo.services.CharityBoxService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DonationServiceTest {

    @Autowired
    private DonationService donationService;

    @Autowired
    private CharityBoxService charityBoxService;

    @Test
    void makeDonationTest() {

        DonationRequestDto dto = new DonationRequestDto();
        dto.setAmount(100.0);

        Long boxId = charityBoxService
                .getAllActiveBoxes()
                .get(0)
                .getId();

        dto.setCharityBoxId(boxId);

        DonationResponseDto donation = donationService.makeDonation(dto);

        Assertions.assertNotNull(donation);
        Assertions.assertNotNull(donation.getId());
        Assertions.assertEquals(100.0, donation.getAmount());
        Assertions.assertNotNull(donation.getCharityBoxTitle());
    }
}
