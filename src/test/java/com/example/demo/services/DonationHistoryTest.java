package com.example.demo.services;

import com.example.demo.dto.response.DonationResponseDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class DonationHistoryTest {

    @Autowired
    private DonationService donationService;

    @Test
    void getMyDonationsTest() {
        List<DonationResponseDto> donations = donationService.getMyDonations();

        Assertions.assertNotNull(donations);

        for(DonationResponseDto d : donations){
            Assertions.assertNotNull(d.getId());
            Assertions.assertNotNull(d.getAmount());
            Assertions.assertNotNull(d.getCharityBoxTitle());
        }
    }
}
