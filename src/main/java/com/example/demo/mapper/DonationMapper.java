package com.example.demo.mapper;
import com.example.demo.dto.response.DonationResponseDto;
import com.example.demo.entity.Donation;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;

@Mapper(componentModel = "spring")
public interface DonationMapper {

    @Mapping(target = "charityBoxTitle", source = "charityBox.title")
    @Mapping(target = "userName", source = "user.fullName")
    DonationResponseDto toDto(Donation entity);

    List<DonationResponseDto> toDtoList(List<Donation> list);
}