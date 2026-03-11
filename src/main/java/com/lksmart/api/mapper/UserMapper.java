package com.lksmart.api.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.lksmart.api.dto.user.UserResponseDTO;
import com.lksmart.api.entity.User;


@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(source = "role.name", target = "role")
    UserResponseDTO toDTO(User user);

}