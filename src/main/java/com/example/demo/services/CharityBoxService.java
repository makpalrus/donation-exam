package com.example.demo.services;

import com.example.demo.dto.request.CharityBoxRequestDto;
import com.example.demo.dto.response.CharityBoxResponseDto;

import java.util.List;

public interface CharityBoxService {
    List<CharityBoxResponseDto> getAllActiveBoxes();
    CharityBoxResponseDto createBox(CharityBoxRequestDto dto);
    CharityBoxResponseDto updateBox(Long id, CharityBoxRequestDto dto);
    void deleteBox(Long id);
}
