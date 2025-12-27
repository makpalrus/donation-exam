package com.example.demo.controllers;


import com.example.demo.dto.request.CharityBoxRequestDto;
import com.example.demo.dto.response.CharityBoxResponseDto;
import com.example.demo.mapper.CharityBoxMapper;
import com.example.demo.services.CharityBoxService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/charity-boxes")
@RequiredArgsConstructor
public class CharityBoxController {

    private final CharityBoxService charityBoxService;
    private final CharityBoxMapper charityBoxMapper;

    @GetMapping
    public List<CharityBoxResponseDto> getAll() {
        return charityBoxService.getAllActiveBoxes();
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ROLE_MANAGER', 'ROLE_ADMIN')")
    public CharityBoxResponseDto create(@RequestBody CharityBoxRequestDto dto) {
        return charityBoxService.createBox(dto);
    }
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ROLE_MANAGER','ROLE_ADMIN','ROLE_USER')")
    public CharityBoxResponseDto update(
            @PathVariable Long id,
            @RequestBody CharityBoxRequestDto dto
    ) {
        return charityBoxService.updateBox(id, dto);
    }

}