package com.example.demo.mapper;
import com.example.demo.dto.request.CharityBoxRequestDto;
import com.example.demo.dto.response.CharityBoxResponseDto;
import com.example.demo.entity.CharityBox;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;

@Mapper(componentModel = "spring")
public interface CharityBoxMapper {

    @Mapping(target = "categoryName", source = "category.name")
    @Mapping(target = "creatorFullName", source = "creator.fullName")
    CharityBoxResponseDto toDto(CharityBox entity);

    List<CharityBoxResponseDto> toDtoList(List<CharityBox> list);

    @Mapping(target = "category", ignore = true)
    @Mapping(target = "creator", ignore = true)
    CharityBox toEntity(CharityBoxRequestDto dto);
}
