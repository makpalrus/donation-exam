package com.example.demo.mapper;
import com.example.demo.dto.request.UserRequestDto;
import com.example.demo.dto.response.UserResponseDto;
import com.example.demo.entity.Permission;
import com.example.demo.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "roleNames", expression = "java(mapRoles(user.getRoles()))")
    UserResponseDto toDto(User user);

    List<UserResponseDto> toDtoList(List<User> users);

    @Mapping(target = "password", ignore = true)
    User toEntity(UserRequestDto dto);

    default List<String> mapRoles(List<Permission> roles) {
        if (roles == null) return null;
        return roles.stream().map(Permission::getPermission).collect(Collectors.toList());
    }
}
