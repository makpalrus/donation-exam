package com.example.demo.mapper;
import com.example.demo.dto.request.CategoryRequestDto;
import com.example.demo.dto.response.CategoryResponseDto;
import com.example.demo.entity.Category;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    CategoryResponseDto toDto(Category entity);
    List<CategoryResponseDto> toDtoList(List<Category> list);
    Category toEntity(CategoryRequestDto dto);
}