package com.example.demo.services.impl;
import com.example.demo.dto.request.CharityBoxRequestDto;
import com.example.demo.dto.response.CharityBoxResponseDto;
import com.example.demo.entity.CharityBox;
import com.example.demo.entity.User;
import com.example.demo.mapper.CharityBoxMapper;
import com.example.demo.repositories.CategoryRepository;
import com.example.demo.repositories.CharityBoxRepository;
import com.example.demo.services.CharityBoxService;
import com.example.demo.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CharityBoxServiceImpl implements CharityBoxService {

    private final CharityBoxRepository charityBoxRepository;
    private final CategoryRepository categoryRepository;
    private final CharityBoxMapper charityBoxMapper;
    private final UserService userService;

    @Override
    public List<CharityBoxResponseDto> getAllActiveBoxes() {
        return charityBoxMapper.toDtoList(charityBoxRepository.findAllByStatus("ACTIVE"));
    }

    @Override
    public CharityBoxResponseDto createBox(CharityBoxRequestDto dto) {
        CharityBox box = charityBoxMapper.toEntity(dto);
        box.setCategory(categoryRepository.findById(dto.getCategoryId()).orElse(null));
        box.setCreator(userService.getCurrentUser());
        box.setCurrentAmount(0.0);
        box.setStatus("ACTIVE");
        return charityBoxMapper.toDto(charityBoxRepository.save(box));
    }
    @Override
    public CharityBoxResponseDto updateBox(Long id, CharityBoxRequestDto dto) {

        CharityBox box = charityBoxRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Charity box not found"));


        User current = userService.getCurrentUser();
        boolean isAdmin = current.getRoles().stream()
                .anyMatch(r -> r.getPermission().equals("ROLE_ADMIN"));
        boolean isManager = current.getRoles().stream()
                .anyMatch(r -> r.getPermission().equals("ROLE_MANAGER"));

        if (!isAdmin && !isManager && !box.getCreator().getId().equals(current.getId())) {
            throw new RuntimeException("Access denied");
        }

        if (dto.getTitle() != null)
            box.setTitle(dto.getTitle());

        if (dto.getDescription() != null)
            box.setDescription(dto.getDescription());

        if (dto.getGoalAmount() != null) {
            box.setGoalAmount(dto.getGoalAmount());

            if (box.getCurrentAmount() >= box.getGoalAmount()) {
                box.setStatus("COMPLETED");
            } else {
                box.setStatus("ACTIVE");
            }
        }

        if (dto.getCategoryId() != null) {
            box.setCategory(categoryRepository.findById(dto.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("Category not found")));
        }

        return charityBoxMapper.toDto(charityBoxRepository.save(box));
    }

    @Override public void deleteBox(Long id) { charityBoxRepository.deleteById(id); }
}

