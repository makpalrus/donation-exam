package com.example.demo.services;

import com.example.demo.dto.request.CharityBoxRequestDto;
import com.example.demo.dto.response.CharityBoxResponseDto;
import com.example.demo.services.CategoryService;
import com.example.demo.services.CharityBoxService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@SpringBootTest
@Transactional
class CharityBoxServiceTest {

    @Autowired
    private CharityBoxService charityBoxService;

    @Autowired
    private CategoryService categoryService;

    @Test
    @WithMockUser(roles = "ADMIN")
    void getAllActiveBoxesTest() {

        createCharityBoxTest();

        List<CharityBoxResponseDto> boxes = charityBoxService.getAllActiveBoxes();

        Assertions.assertNotNull(boxes);
        Assertions.assertNotEquals(0, boxes.size());

        for (CharityBoxResponseDto b : boxes) {
            Assertions.assertNotNull(b.getId());
            Assertions.assertEquals("ACTIVE", b.getStatus());
        }
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void createCharityBoxTest() {
        Long categoryId = categoryService.getAllCategories().get(0).getId();

        CharityBoxRequestDto dto = new CharityBoxRequestDto();
        dto.setTitle("JUnit Test Box");
        dto.setDescription("Test Description");
        dto.setGoalAmount(50000.0);
        dto.setCategoryId(categoryId);

        CharityBoxResponseDto box = charityBoxService.createBox(dto);

        Assertions.assertNotNull(box);
        Assertions.assertNotNull(box.getId());
        Assertions.assertEquals("JUnit Test Box", box.getTitle());
        Assertions.assertEquals("ACTIVE", box.getStatus());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void updateCharityBoxTest() {
        Long categoryId = categoryService.getAllCategories().get(0).getId();
        CharityBoxRequestDto createDto = new CharityBoxRequestDto();
        createDto.setTitle("Original Title");
        createDto.setGoalAmount(10000.0);
        createDto.setCategoryId(categoryId);

        CharityBoxResponseDto createdBox = charityBoxService.createBox(createDto);
        Long boxId = createdBox.getId();

        CharityBoxRequestDto updateDto = new CharityBoxRequestDto();
        updateDto.setTitle("Updated Title");
        updateDto.setGoalAmount(99999.0);

        CharityBoxResponseDto updated = charityBoxService.updateBox(boxId, updateDto);

        Assertions.assertNotNull(updated);
        Assertions.assertEquals("Updated Title", updated.getTitle());
        Assertions.assertEquals(99999.0, updated.getGoalAmount());
    }
}